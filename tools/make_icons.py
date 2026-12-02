#!/usr/bin/env python3
"""Вырезает круглые иконки характеристик из tools/source/stat_icons_source.jpg
в src/main/resources/assets/ponyrpg/textures/gui/stat_*.png (128x128, прозрачные углы)."""
import colorsys, os
from PIL import Image, ImageDraw, ImageFilter

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), '..'))
SRC = os.path.join(ROOT, 'tools/source/stat_icons_source.jpg')
OUT = os.path.join(ROOT, 'src/main/resources/assets/ponyrpg/textures/gui')
NAMES = ['strength', 'agility', 'magic', 'charisma']
SIZE = 128

def ring_boxes(im):
    """Находит по яркому насыщенному кольцу столбцы и строки каждой иконки."""
    W, H = im.size
    px = im.load()
    def bright(x, y):
        r, g, b = px[x, y]
        h, s, v = colorsys.rgb_to_hsv(r / 255, g / 255, b / 255)
        return v > 0.55 and s > 0.45
    y0, y1 = int(H * 0.10), int(H * 0.58)
    step = 3
    segs, inside, start = [], False, 0
    for x in range(0, W, step):
        c = sum(1 for y in range(y0, y1, step) if bright(x, y))
        if c > 3 and not inside:
            start, inside = x, True
        elif c <= 3 and inside:
            inside = False
            if x - start > 150:
                segs.append((start, x))
    boxes = []
    for (xa, xb) in segs:
        ys = [y for y in range(y0, y1, step) if any(bright(x, y) for x in range(xa, xb, step))]
        boxes.append((xa, min(ys), xb, max(ys)))
    return boxes

def main():
    im = Image.open(SRC).convert('RGB')
    boxes = ring_boxes(im)
    assert len(boxes) == 4, boxes
    os.makedirs(OUT, exist_ok=True)
    for name, (xa, ya, xb, yb) in zip(NAMES, boxes):
        cx, cy = (xa + xb) / 2, (ya + yb) / 2
        r = max(xb - xa, yb - ya) / 2 + 2
        crop = im.crop((int(cx - r), int(cy - r), int(cx + r), int(cy + r))).resize((SIZE * 4, SIZE * 4), Image.LANCZOS)
        mask = Image.new('L', crop.size, 0)
        ImageDraw.Draw(mask).ellipse([2, 2, crop.size[0] - 3, crop.size[1] - 3], fill=255)
        mask = mask.filter(ImageFilter.GaussianBlur(1.2))
        out = crop.convert('RGBA')
        out.putalpha(mask)
        out = out.resize((SIZE, SIZE), Image.LANCZOS)
        out.save(os.path.join(OUT, 'stat_%s.png' % name))
        print(name, (xa, ya, xb, yb))
    print('OK')

if __name__ == '__main__':
    main()
