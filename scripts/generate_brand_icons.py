#!/usr/bin/env python3
"""从原始品牌 PNG 生成无白边的深浅主题图标。

原始图标只作为几何和颜色参考。浅色主题交换近黑背景与暖白波形，
圆点保持原来的橙色；不对三块耳机形状重新手绘或重新定位。
"""

from __future__ import annotations

from pathlib import Path

import numpy as np
from PIL import Image


ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "docs/brand/nexaudio-icon-primary.png"

# These are sampled from the original PNG's dominant opaque colors.
DARK = np.array([18, 17, 16], dtype=np.float32)
WARM_WHITE = np.array([249, 241, 230], dtype=np.float32)
ORANGE = np.array([200, 127, 82], dtype=np.float32)

# Centers and radius are taken from the two orange connected components in the
# original 1024px PNG. They are intentionally shared by SVG and PNG assets.
DOTS = ((218.0, 520.0, 45.0), (851.0, 520.0, 45.0))

# Contours fitted from the original PNG after a 2px smoothing pass. Each path
# is one disconnected warm white region in the original mark.
WAVE_PATHS = (
    "M 380.0,313.5 Q 380.0,313.5 392.5,314.0 Q 405.0,314.5 421.0,319.5 Q 437.0,324.5 461.0,340.5 Q 485.0,356.5 513.8,388.2 Q 542.5,420.0 570.0,458.5 Q 597.5,497.0 605.0,504.5 Q 612.5,512.0 614.5,517.0 Q 616.5,522.0 629.2,535.8 Q 642.0,549.5 652.5,557.5 Q 663.0,565.5 672.0,569.0 Q 681.0,572.5 687.5,577.0 Q 694.0,581.5 704.5,580.0 Q 715.0,578.5 726.5,579.5 Q 738.0,580.5 751.5,576.5 Q 765.0,572.5 779.0,566.0 Q 793.0,559.5 799.2,566.2 Q 805.5,573.0 805.5,578.5 Q 805.5,584.0 804.0,586.0 Q 802.5,588.0 805.0,590.0 Q 807.5,592.0 807.5,604.5 Q 807.5,617.0 806.0,619.0 Q 804.5,621.0 804.0,629.0 Q 803.5,637.0 796.5,651.5 Q 789.5,666.0 780.5,676.0 Q 771.5,686.0 765.2,691.2 Q 759.0,696.5 748.0,701.5 Q 737.0,706.5 720.0,708.5 Q 703.0,710.5 697.0,710.5 Q 691.0,710.5 677.0,706.5 Q 663.0,702.5 649.5,695.5 Q 636.0,688.5 623.0,678.0 Q 610.0,667.5 592.2,647.8 Q 574.5,628.0 527.5,563.5 Q 480.5,499.0 464.8,483.8 Q 449.0,468.5 435.5,460.5 Q 422.0,452.5 409.0,449.5 Q 396.0,446.5 379.0,446.0 Q 362.0,445.5 348.0,450.0 Q 334.0,454.5 315.0,465.5 Q 296.0,476.5 291.5,477.5 Q 287.0,478.5 284.2,466.2 Q 281.5,454.0 281.5,434.5 Q 281.5,415.0 284.0,401.5 Q 286.5,388.0 290.0,379.0 Q 293.5,370.0 301.5,358.0 Q 309.5,346.0 321.2,336.8 Q 333.0,327.5 347.0,322.0 Q 361.0,316.5 370.5,315.0 Q 380.0,313.5 380.0,313.5 Z",
    "M 375.0,506.5 Q 375.0,506.5 379.5,506.5 Q 384.0,506.5 392.0,510.0 Q 400.0,513.5 402.8,516.2 Q 405.5,519.0 408.5,530.5 Q 411.5,542.0 411.5,601.0 Q 411.5,660.0 409.5,662.5 Q 407.5,665.0 408.0,672.0 Q 408.5,679.0 402.0,694.0 Q 395.5,709.0 386.8,716.8 Q 378.0,724.5 370.5,727.5 Q 363.0,730.5 345.0,731.5 Q 327.0,732.5 312.5,726.5 Q 298.0,720.5 288.2,704.8 Q 278.5,689.0 278.0,622.5 Q 277.5,556.0 286.8,547.8 Q 296.0,539.5 309.0,531.5 Q 322.0,523.5 334.0,518.0 Q 346.0,512.5 360.5,509.5 Q 375.0,506.5 375.0,506.5 Z",
    "M 736.0,294.5 Q 736.0,294.5 754.0,294.5 Q 772.0,294.5 779.0,297.0 Q 786.0,299.5 790.0,301.5 Q 794.0,303.5 803.8,313.8 Q 813.5,324.0 813.5,329.5 Q 813.5,335.0 815.5,336.0 Q 817.5,337.0 818.5,344.0 Q 819.5,351.0 819.5,395.5 Q 819.5,440.0 821.0,444.5 Q 822.5,449.0 821.5,453.5 Q 820.5,458.0 809.5,466.5 Q 798.5,475.0 790.8,488.2 Q 783.0,501.5 777.0,503.0 Q 771.0,504.5 761.5,510.0 Q 752.0,515.5 730.0,517.5 Q 708.0,519.5 703.8,517.8 Q 699.5,516.0 698.5,511.0 Q 697.5,506.0 694.5,503.5 Q 691.5,501.0 690.5,494.5 Q 689.5,488.0 689.5,416.5 Q 689.5,345.0 696.5,329.5 Q 703.5,314.0 707.8,310.2 Q 712.0,306.5 724.0,300.5 Q 736.0,294.5 736.0,294.5 Z",
)


def body_mask(source: np.ndarray) -> np.ndarray:
    """Find the dark rounded square and discard its opaque white matte."""

    rgb = source[..., :3].astype(np.float32)
    alpha = source[..., 3] > 0
    dark_pixels = alpha & (rgb.mean(axis=2) < 120)
    result = np.zeros(dark_pixels.shape, dtype=bool)
    for y in range(result.shape[0]):
        xs = np.flatnonzero(dark_pixels[y])
        if xs.size:
            # The dark background is the widest span in every occupied row.
            result[y, xs[0] : xs[-1] + 1] = True
    return result


def dot_mask(height: int, width: int) -> np.ndarray:
    yy, xx = np.mgrid[0:height, 0:width]
    result = np.zeros((height, width), dtype=bool)
    for cx, cy, radius in DOTS:
        result |= (xx - cx) ** 2 + (yy - cy) ** 2 <= radius**2
    return result


def project_coverage(rgb: np.ndarray, base: np.ndarray, foreground: np.ndarray) -> np.ndarray:
    delta = foreground - base
    values = (rgb - base) / np.where(delta == 0, 1, delta)
    return np.clip(values.mean(axis=2), 0.0, 1.0)


def make_assets() -> tuple[Image.Image, Image.Image]:
    source_image = Image.open(SOURCE).convert("RGBA")
    source = np.asarray(source_image).astype(np.float32)
    shape = body_mask(source)
    rgb = source[..., :3]
    height, width = shape.shape
    dots = dot_mask(height, width)

    # Remove the old opaque white edge and use the original geometry as the
    # coverage map. The published dark asset is now transparent outside the
    # rounded square and contains no white matte.
    dark = np.zeros_like(source, dtype=np.uint8)
    dark[..., :3] = np.where(shape[..., None], np.rint(rgb), 0).astype(np.uint8)
    dark[..., 3] = np.where(shape, 255, 0).astype(np.uint8)

    # Swap only the two original neutral tones. The orange nodes use their own
    # coverage projection, so their hue remains unchanged in light mode.
    light_rgb = np.empty_like(rgb)
    light_coverage = project_coverage(rgb, DARK, WARM_WHITE)
    light_rgb[:] = WARM_WHITE + (DARK - WARM_WHITE) * light_coverage[..., None]
    dot_coverage = project_coverage(rgb, DARK, ORANGE)
    light_rgb[dots] = WARM_WHITE + (ORANGE - WARM_WHITE) * dot_coverage[dots, None]
    light = np.zeros_like(source, dtype=np.uint8)
    light[..., :3] = np.where(shape[..., None], np.rint(np.clip(light_rgb, 0, 255)), 0).astype(np.uint8)
    light[..., 3] = np.where(shape, 255, 0).astype(np.uint8)

    return Image.fromarray(dark, "RGBA"), Image.fromarray(light, "RGBA")


def write_svg(path: Path, *, background: str, wave: str) -> None:
    mode = "light" if background == "#F9F1E6" else "dark"
    dots = "\n".join(
        f'  <circle cx="{cx:.1f}" cy="{cy:.1f}" r="45" fill="#C87F52"/>'
        for cx, cy, _ in DOTS
    )
    waves = "\n".join(f'  <path d="{d}" fill="{wave}"/>' for d in WAVE_PATHS)
    path.write_text(
        f'''<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1024 1024" role="img" aria-labelledby="title desc">
  <title id="title">NexAudio {mode} mark</title>
  <desc id="desc">A fitted NexAudio earbud mark traced from the original PNG geometry; the two orange nodes stay unchanged.</desc>
  <rect x="13" y="12" width="998" height="1001" rx="257" fill="{background}"/>
{waves}
{dots}
</svg>
''',
        encoding="utf-8",
    )


def resize_premultiplied(image: Image.Image, size: int) -> Image.Image:
    """缩放透明 PNG，避免透明像素的黑色 RGB 渗入浅色边缘。"""

    rgba = np.asarray(image.convert("RGBA")).astype(np.float32)
    alpha = rgba[..., 3:4] / 255.0
    premultiplied = np.rint(rgba[..., :3] * alpha).astype(np.uint8)
    premultiplied_image = Image.fromarray(
        np.concatenate([premultiplied, rgba[..., 3:4].astype(np.uint8)], axis=2),
        "RGBA",
    )
    resized = np.asarray(
        premultiplied_image.resize((size, size), Image.Resampling.LANCZOS),
    ).astype(np.float32)
    resized_alpha = resized[..., 3:4] / 255.0
    rgb = np.divide(
        resized[..., :3],
        np.maximum(resized_alpha, 1 / 255),
        out=np.zeros_like(resized[..., :3]),
        where=resized_alpha > 0,
    )
    result = np.concatenate([np.clip(np.rint(rgb), 0, 255), resized[..., 3:4]], axis=2)
    result[resized[..., 3] == 0, :3] = 0
    return Image.fromarray(result.astype(np.uint8), "RGBA")


def main() -> None:
    dark, light = make_assets()
    # Keep nexaudio-icon-primary.png as the checked-in source reference. The
    # cleaned dark/light files are derived assets and never overwrite it.
    dark.save(ROOT / "docs/brand/nexaudio-icon-dark.png", optimize=True)
    light.save(ROOT / "docs/brand/nexaudio-icon-light.png", optimize=True)

    for size, name in ((192, "icon"), (64, "favicon")):
        resize_premultiplied(dark, size).save(ROOT / f"docs/{name}-dark.png", optimize=True)
        resize_premultiplied(light, size).save(ROOT / f"docs/{name}-light.png", optimize=True)
        resize_premultiplied(dark, size).save(ROOT / f"docs/{name}.png", optimize=True)

    for size, density in ((48, "mdpi"), (72, "hdpi"), (96, "xhdpi"), (144, "xxhdpi"), (192, "xxxhdpi")):
        icon = resize_premultiplied(dark, size)
        icon.save(ROOT / f"app/src/main/res/mipmap-{density}/ic_launcher.png", optimize=True)
        icon.save(ROOT / f"generated_icons/ic_launcher_{density}.png", optimize=True)

    write_svg(ROOT / "docs/brand/nexaudio-mark.svg", background="#121110", wave="#F9F1E6")
    write_svg(ROOT / "docs/brand/nexaudio-mark-dark.svg", background="#121110", wave="#F9F1E6")
    write_svg(ROOT / "docs/brand/nexaudio-mark-light.svg", background="#F9F1E6", wave="#121110")


if __name__ == "__main__":
    main()
