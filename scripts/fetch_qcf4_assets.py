#!/usr/bin/env python3
"""
Auto-fetches QCF4 Uthmanic Hafs font assets into app/src/main/assets/qcf4/
during GitHub Actions build so the APK works 100% offline.
"""
import os, urllib.request

OUT_DIR = "app/src/main/assets/qcf4"
os.makedirs(OUT_DIR, exist_ok=True)

# Primary Uthmanic Hafs KFGQPC font (lightweight, crisp vector calligraphy)
URLS = [
    ("UthmanicHafs.ttf", "https://github.com/thetruetruth/quran-data-kfgqpc/raw/main/hafs/font/hafs.18.ttf"),
    ("UthmanicHafs.ttf", "https://raw.githubusercontent.com/quran/quran.com-frontend-next/master/public/fonts/quran/hafs/uthmanic_hafs/UthmanicHafs1Ver18.ttf"),
]

dest = os.path.join(OUT_DIR, "UthmanicHafs.ttf")
if not os.path.exists(dest) or os.path.getsize(dest) < 50_000:
    for _, url in URLS:
        try:
            print(f"Downloading {url} ...")
            req = urllib.request.Request(url, headers={"User-Agent": "NurQunoot-CI/86"})
            with urllib.request.urlopen(req, timeout=25) as r, open(dest, "wb") as f:
                f.write(r.read())
            if os.path.getsize(dest) > 50_000:
                print(f"[OK] Saved {dest} ({os.path.getsize(dest)/1024:.1f} KB)")
                break
        except Exception as e:
            print(f"[WARN] Failed {url}: {e}")
else:
    print(f"[SKIP] {dest} already present.")
  
