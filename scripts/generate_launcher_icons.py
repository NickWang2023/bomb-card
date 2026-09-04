#!/usr/bin/env python3
"""生成“炸弹卡片”启动图标 PNG（兼容 minSdk 24 的 API 24/25 机型回退用）。

设计语言与 res/drawable/ic_launcher_foreground.xml 一致：
深橘底 (#E65100) + 白色炸弹圆环 + 引信折线。
用法：
    python3 scripts/generate_launcher_icons.py
输出：
    app/src/main/res/mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/ic_launcher.png
    app/src/main/res/mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/ic_launcher_round.png
依赖：Pillow (pip install pillow)
"""
import math
import os
from PIL import Image, ImageDraw

ORANGE_TOP = (230, 81, 0)      # #E65100（与主题 DeepOrange 一致）
ORANGE_BOTTOM = (191, 54, 12)  # #BF360C（深一号，模拟渐变）
WHITE = (255, 255, 255, 255)

BASE = os.path.join(os.path.dirname(__file__), "..", "app", "src", "main", "res")
DENSITIES = {  # 目录名 -> 边长 px
    "mdpi": 48,
    "hdpi": 72,
    "xhdpi": 96,
    "xxhdpi": 144,
    "xxxhdpi": 192,
}


def rounded_rect_gradient(size: int, radius_ratio: float = 0.20) -> Image.Image:
    """深橘圆角矩形底，带自上而下的轻微渐变。"""
    img = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    radius = int(size * radius_ratio)
    # 分多行水平填充近似垂直渐变
    for y in range(size):
        t = y / (size - 1)
        color = tuple(
            int(ORANGE_TOP[i] + (ORANGE_BOTTOM[i] - ORANGE_TOP[i]) * t)
            for i in range(3)
        ) + (255,)
        d.line([(0, y), (size, y)], fill=color)
    # 圆角裁剪：用全透明圆角掩膜
    mask = Image.new("L", (size, size), 0)
    md = ImageDraw.Draw(mask)
    md.rounded_rectangle([0, 0, size - 1, size - 1], radius=radius, fill=255)
    img.putalpha(mask)
    return img


def draw_glyph(img: Image.Image, outer_ratio: float = 0.205,
               inner_ratio: float = 0.155, fuse_width_ratio: float = 0.065):
    """绘制白色炸弹圆环 + 引信折线（居中安全区内）。"""
    size = img.size[0]
    d = ImageDraw.Draw(img)
    cx, cy = size * 0.5, size * 0.54  # 圆环略下移，顶部给引信留白
    outer = size * outer_ratio
    inner = size * inner_ratio

    # 圆环
    bbox_outer = [cx - outer, cy - outer, cx + outer, cy + outer]
    d.ellipse(bbox_outer, fill=WHITE)
    bbox_inner = [cx - inner, cy - inner, cx + inner, cy + inner]
    # 掏空内圆：把 alpha 通道在圆内清零（与 vector 的 ring 造型一致，露出背景）
    alpha = img.split()[3]
    ImageDraw.Draw(alpha).ellipse(bbox_inner, fill=0)
    img.putalpha(alpha)

    # 引信折线：从环上方竖直向下到圆心，再向右下斜出（与 vector 走向一致）
    pts = [
        (size * 0.50, size * 0.36),
        (cx, cy),
        (size * 0.585, size * 0.585),
    ]
    width = max(3, int(size * fuse_width_ratio))
    d.line(pts, fill=WHITE, width=width, joint="curve")


def build(size: int) -> Image.Image:
    img = rounded_rect_gradient(size)
    draw_glyph(img)
    return img


def round_crop(img: Image.Image) -> Image.Image:
    """圆形裁剪（round icon 用）。"""
    size = img.size[0]
    mask = Image.new("L", (size, size), 0)
    ImageDraw.Draw(mask).ellipse([0, 0, size - 1, size - 1], fill=255)
    out = Image.new("RGBA", (size, size), (0, 0, 0, 0))
    out.paste(img, (0, 0), mask)
    return out


def main():
    generated = []
    for folder, size in DENSITIES.items():
        out_dir = os.path.join(BASE, f"mipmap-{folder}")
        os.makedirs(out_dir, exist_ok=True)
        square = build(size)
        square.save(os.path.join(out_dir, "ic_launcher.png"))
        round_crop(square).save(os.path.join(out_dir, "ic_launcher_round.png"))
        generated.append(folder)
    print("generated:", ", ".join(generated))


if __name__ == "__main__":
    main()
