#!/usr/bin/env python3
"""
v93: Rock-solid QCF V2 15-line Madinah Mushaf asset bundler for GitHub Actions.
- Fetches all 604 official QCF V2 page fonts (p1.ttf..p604.ttf) with retries & mirror fallback.
- Fetches all 604 15-line layout JSONs (p1.json..p604.json) with polite concurrency (4 workers),
  exponential backoff on HTTP 429/5xx, and dual-API fallback (api.quran.com + api.qurancdn.com).
"""
import concurrent.futures
import json
import os
import time
import urllib.error
import urllib.request

OUT_DIR = "app/src/main/assets/qcf2"
os.makedirs(OUT_DIR, exist_ok=True)

HEADERS = {"User-Agent": "Mozilla/5.0 (compatible; NurQunoot-QCF2-CI/93)"}

FONT_URLS = [
    "https://verses.quran.foundation/fonts/quran/hafs/v2/ttf/p{page}.ttf",
    "https://raw.githubusercontent.com/quran/quran.com-frontend-next/master/public/fonts/quran/hafs/v2/ttf/p{page}.ttf",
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



HEADER_FONT_URLS = [
    "https://raw.githubusercontent.com/google/fonts/main/ofl/amiri/Amiri-Bold.ttf",
    "https://raw.githubusercontent.com/aliftype/amiri/main/Amiri-Bold.ttf",
    "https://raw.githubusercontent.com/google/fonts/main/ofl/scheherazadenew/ScheherazadeNew-Bold.ttf",
]


def fetch_header_font() -> bool:
    out_path = os.path.join(OUT_DIR, "thuluth_headers.ttf")
    if os.path.exists(out_path) and os.path.getsize(out_path) > 20_000:
        return True
    for url in HEADER_FONT_URLS:
        try:
            data = fetch_bytes(url, timeout=25, retries=3)
            if len(data) > 20_000:
                with open(out_path, "wb") as f:
                    f.write(data)
                print(f"[QCF2 v94] Bundled header calligraphy font -> {out_path} ({len(data)//1024} KB)")
                return True
        except Exception:
            continue
    return False


def main() -> None:
    t0 = time.time()
    fetch_header_font()
    # 1. Fetch all 604 fonts in parallel (CDN handles 12 workers easily)
    fonts_ok = 0
    with concurrent.futures.ThreadPoolExecutor(max_workers=12) as pool:
        for ok in pool.map(fetch_font, range(1, 605)):
            if ok:
                fonts_ok += 1

    # 2. Fetch all 604 layout JSONs with polite concurrency (4 workers) to avoid 429 rate-limits
    jsons_ok = 0
    with concurrent.futures.ThreadPoolExecutor(max_workers=4) as pool:
        for ok in pool.map(fetch_layout_json, range(1, 605)):
            if ok:
                jsons_ok += 1

    elapsed = time.time() - t0
    print(f"[QCF2 v93] Bundled {fonts_ok}/604 page fonts and {jsons_ok}/604 line-layout JSONs in {elapsed:.1f}s")
    if fonts_ok < 600 or jsons_ok < 600:
        print("[QCF2 WARNING] Some pages were missed; retrying missing pages sequentially...")
        for p in range(1, 605):
            if not os.path.exists(os.path.join(OUT_DIR, f"p{p}.ttf")):
                if fetch_font(p):
                    fonts_ok += 1
            if not os.path.exists(os.path.join(OUT_DIR, f"p{p}.json")):
                if fetch_layout_json(p):
                    jsons_ok += 1
        print(f"[QCF2 v93 FINAL] {fonts_ok}/604 fonts, {jsons_ok}/604 JSONs")


if __name__ == "__main__":
    main()
