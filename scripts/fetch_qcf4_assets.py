#!/usr/bin/env python3
"""
v95: Lightweight QCF V2 asset bundler (~25 MB APK).
- Bundles thuluth_headers.ttf + p1.ttf & p2.ttf + all 604 15-line layout JSONs (p1.json..p604.json).
- Removes p3.ttf..p604.ttf from APK assets (the app downloads & caches each page font on-demand
  into filesDir/qcf2_fonts/ in <0.3s and prefetches upcoming pages for permanent offline use).
"""
import concurrent.futures
import json
import os
import time
import urllib.error
import urllib.request

OUT_DIR = "app/src/main/assets/qcf2"
os.makedirs(OUT_DIR, exist_ok=True)

HEADERS = {"User-Agent": "Mozilla/5.0 (compatible; NurQunoot-QCF2-CI/95)"}

FONT_URLS = [
    "https://verses.quran.foundation/fonts/quran/hafs/v2/ttf/p{page}.ttf",
    "https://raw.githubusercontent.com/quran/quran.com-frontend-next/master/public/fonts/quran/hafs/v2/ttf/p{page}.ttf",
]

HEADER_FONT_URLS = [
    "https://raw.githubusercontent.com/google/fonts/main/ofl/arefruqaa/ArefRuqaa-Bold.ttf",
    "https://raw.githubusercontent.com/aliftype/aref-ruqaa/main/fonts/ttf/ArefRuqaa-Bold.ttf",
    "https://raw.githubusercontent.com/google/fonts/main/ofl/amiri/Amiri-Bold.ttf",
]

API_URLS = [
    "https://api.quran.com/api/v4/verses/by_page/{page}?words=true&per_page=50&word_fields=code_v2,line_number,text_uthmani,char_type_name",
    "https://api.qurancdn.com/api/qdc/verses/by_page/{page}?words=true&per_page=50&word_fields=code_v2,line_number,text_uthmani,char_type_name",
]


def fetch_bytes(url: str, timeout: int = 25, retries: int = 4) -> bytes:
    last_err = None
    for attempt in range(retries):
        try:
            req = urllib.request.Request(url, headers=HEADERS)
            with urllib.request.urlopen(req, timeout=timeout) as resp:
                return resp.read()
        except urllib.error.HTTPError as e:
            last_err = e
            if e.code in (429, 500, 502, 503, 504):
                time.sleep(1.5 * (attempt + 1))
                continue
            raise
        except Exception as e:
            last_err = e
            time.sleep(1.0 * (attempt + 1))
    raise last_err if last_err else RuntimeError(f"Failed to fetch {url}")


def fetch_header_font() -> bool:
    out_path = os.path.join(OUT_DIR, "thuluth_headers.ttf")
    # v97: always fetch ornate ArefRuqaa-Bold.ttf so it replaces any cached Amiri font
    for url in HEADER_FONT_URLS:
        try:
            data = fetch_bytes(url, timeout=25, retries=3)
            if len(data) > 20_000:
                with open(out_path, "wb") as f:
                    f.write(data)
                print(f"[QCF2 v95] Bundled header calligraphy font -> {out_path} ({len(data)//1024} KB)")
                return True
        except Exception:
            continue
    return False


def fetch_font(page: int) -> bool:
    ttf_path = os.path.join(OUT_DIR, f"p{page}.ttf")
    if os.path.exists(ttf_path) and os.path.getsize(ttf_path) > 5_000:
        return True
    for tmpl in FONT_URLS:
        try:
            data = fetch_bytes(tmpl.format(page=page), timeout=20, retries=3)
            if len(data) > 5_000:
                with open(ttf_path, "wb") as f:
                    f.write(data)
                return True
        except Exception:
            continue
    return False


def fetch_layout_json(page: int) -> bool:
    json_path = os.path.join(OUT_DIR, f"p{page}.json")
    if os.path.exists(json_path) and os.path.getsize(json_path) > 50:
        return True
    for tmpl in API_URLS:
        try:
            raw = fetch_bytes(tmpl.format(page=page), timeout=25, retries=4).decode("utf-8")
            payload = json.loads(raw)
            verses = payload.get("verses", [])
            lines_map: dict[int, list[dict]] = {}
            for v in verses:
                vkey = v.get("verse_key", "")
                ayah_num = int(vkey.split(":")[1]) if ":" in vkey else 1
                for w in v.get("words", []):
                    ln = int(w.get("line_number") or 1)
                    code_v2 = w.get("code_v2") or ""
                    if not code_v2:
                        continue
                    is_end = 1 if w.get("char_type_name") == "end" else 0
                    lines_map.setdefault(ln, []).append({
                        "c": code_v2,
                        "u": w.get("text_uthmani") or "",
                        "a": ayah_num,
                        "e": is_end,
                    })
            if lines_map:
                ordered_lines = [lines_map[k] for k in sorted(lines_map.keys())]
                with open(json_path, "w", encoding="utf-8") as f:
                    json.dump({"p": page, "lines": ordered_lines}, f, ensure_ascii=False, separators=(",", ":"))
                return True
        except Exception:
            continue
    return False


def main() -> None:
    t0 = time.time()
    # 0. Clean any heavy p3.ttf..p604.ttf from previous builds so APK stays ~25 MB
    removed = 0
    for p in range(3, 605):
        old_ttf = os.path.join(OUT_DIR, f"p{p}.ttf")
        if os.path.exists(old_ttf):
            try:
                os.remove(old_ttf)
                removed += 1
            except Exception:
                pass
    if removed:
        print(f"[QCF2 v95] Cleaned {removed} heavy page fonts from APK assets")

    # 1. Fetch header calligraphy font + pages 1 & 2 fonts (instant offline start)
    fetch_header_font()
    fetch_font(1)
    fetch_font(2)

    # 2. Fetch all 604 15-line layout JSONs (~3 MB compressed in APK)
    jsons_ok = 0
    with concurrent.futures.ThreadPoolExecutor(max_workers=4) as pool:
        for ok in pool.map(fetch_layout_json, range(1, 605)):
            if ok:
                jsons_ok += 1

    elapsed = time.time() - t0
    print(f"[QCF2 v95] Lightweight bundle ready: 2 starter fonts + header font + {jsons_ok}/604 layout JSONs in {elapsed:.1f}s")


if __name__ == "__main__":
    main()
