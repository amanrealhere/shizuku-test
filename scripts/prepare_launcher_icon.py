#!/usr/bin/env python3
"""Generate Android launcher icon resources from app/src/main/assets/launcher-icon.webp."""
from pathlib import Path
from PIL import Image, ImageOps

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "app/src/main/assets/launcher-icon.webp"
if not SOURCE.is_file():
    raise SystemExit(
        "Missing launcher icon: app/src/main/assets/launcher-icon.webp\n"
        "Copy your Pixel Camera WebP there before building."
    )

with Image.open(SOURCE) as opened:
    if opened.format != "WEBP":
        raise SystemExit(f"Expected a WebP launcher icon, got {opened.format!r}.")
    if opened.width != opened.height:
        raise SystemExit(f"Launcher icon must be square; got {opened.width}x{opened.height}.")
    icon = opened.convert("RGBA")

# Android density multipliers. Adaptive foreground uses a 108dp canvas and
# keeps artwork inside the central 66dp safe zone.
densities = {
    "mdpi": 1,
    "hdpi": 1.5,
    "xhdpi": 2,
    "xxhdpi": 3,
    "xxxhdpi": 4,
}

for density, scale in densities.items():
    px = int(48 * scale)
    legacy_dir = ROOT / f"app/src/main/res/mipmap-{density}"
    legacy_dir.mkdir(parents=True, exist_ok=True)
    legacy_canvas = Image.new("RGBA", (px, px), (0, 0, 0, 0))
    legacy_art = ImageOps.contain(icon, (int(44 * scale), int(44 * scale)), Image.Resampling.LANCZOS)
    legacy_canvas.alpha_composite(legacy_art, ((px - legacy_art.width) // 2, (px - legacy_art.height) // 2))
    legacy_canvas.save(legacy_dir / "ic_launcher.png", optimize=True)

    adaptive_px = int(108 * scale)
    safe_px = int(66 * scale)
    foreground_dir = ROOT / f"app/src/main/res/drawable-{density}"
    foreground_dir.mkdir(parents=True, exist_ok=True)
    foreground_canvas = Image.new("RGBA", (adaptive_px, adaptive_px), (0, 0, 0, 0))
    foreground_art = ImageOps.contain(icon, (safe_px, safe_px), Image.Resampling.LANCZOS)
    foreground_canvas.alpha_composite(
        foreground_art,
        ((adaptive_px - foreground_art.width) // 2, (adaptive_px - foreground_art.height) // 2),
    )
    foreground_canvas.save(foreground_dir / "ic_launcher_foreground.png", optimize=True)

    # The themed-icon layer uses the artwork's alpha as its tintable mask.
    alpha = foreground_canvas.getchannel("A")
    monochrome = Image.new("RGBA", foreground_canvas.size, (255, 255, 255, 0))
    monochrome.putalpha(alpha)
    monochrome.save(foreground_dir / "ic_launcher_monochrome.png", optimize=True)

print("Generated legacy, adaptive, and monochrome launcher icons for all Android densities.")
