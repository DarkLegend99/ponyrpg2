#!/usr/bin/env python3
"""Генерирует текстуры пони (pony.png + pony_b.png) и PonyGeometry.java.
Иконки характеристик делает tools/make_icons.py.
Запуск из корня проекта:  python3 tools/gen_assets.py   (нужен Pillow)
"""
import os
from PIL import Image

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), '..'))
RES = os.path.join(ROOT, 'src/main/resources/assets/ponyrpg')
JAVA = os.path.join(ROOT, 'src/main/java/com/ponyrpg/client/PonyGeometry.java')
TW = TH = 256

# ---- пивоты (пустые части, которые анимируются) ----
PIVOTS = [
    ('head', (0, 8, -6.5)), ('body', (0, 11, 0)),
    ('leg_fl', (2, 14, -4.5)), ('leg_fr', (-2, 14, -4.5)),
    ('leg_bl', (2, 14, 4.5)), ('leg_br', (-2, 14, 4.5)),
    ('tail', (0, 8.5, 5.5)),
    ('wing_l', (3, 8.5, -2)), ('wing_r', (-3, 8.5, -2)),
]

def pose(off=(0, 0, 0), rot=(0, 0, 0)):
    return (off, rot)

HORN_POSE = pose((0, -5, -3), (0.3, 0, 0))
HORN_SMALL_POSE = pose((0, -5.5, -3), (0.3, 0, 0))

# name, pivot, group, origin, size, paint, share_uv_with, pose
L = []
def leaf(name, pivot, group, origin, size, paint, share=None, ps=None):
    L.append((name, pivot, group, origin, size, paint, share, ps))

# ----- голова -----
leaf('head_main', 'head', 'COAT', (-4, -4, -4), (8, 8, 8), 'head')
leaf('muzzle', 'head', 'COAT', (-2, 0.5, -7), (4, 3, 3), 'muzzle')
leaf('ear_l', 'head', 'COAT', (-1, -2.5, -0.5), (2, 3, 1), 'ear', None, pose((2.8, -3.8, -1.5), (0, 0, 0.35)))
leaf('ear_r', 'head', 'COAT', (-1, -2.5, -0.5), (2, 3, 1), 'ear', 'ear_l', pose((-2.8, -3.8, -1.5), (0, 0, -0.35)))
# глаза
leaf('sclera_l', 'head', 'NEUTRAL', (0.6, -1.2, -4.4), (3, 4, 1), 'sclera')
leaf('sclera_r', 'head', 'NEUTRAL', (-3.6, -1.2, -4.4), (3, 4, 1), 'sclera', 'sclera_l')
leaf('iris_l', 'head', 'EYES', (1.1, -0.7, -4.5), (2, 3, 1), 'iris')
leaf('iris_r', 'head', 'EYES', (-3.1, -0.7, -4.5), (2, 3, 1), 'iris', 'iris_l')
leaf('pupil_l', 'head', 'NEUTRAL', (1.6, -0.2, -4.6), (1, 2, 1), 'pupil')
leaf('pupil_r', 'head', 'NEUTRAL', (-2.6, -0.2, -4.6), (1, 2, 1), 'pupil', 'pupil_l')
leaf('lash_l', 'head', 'NEUTRAL', (0.4, -2.1, -4.7), (4, 1, 1), 'lash')
leaf('lash_r', 'head', 'NEUTRAL', (-4.4, -2.1, -4.7), (4, 1, 1), 'lash', 'lash_l')
leaf('lid_l', 'head', 'COAT', (0.5, -1.3, -4.6), (3, 2, 1), 'lid')
leaf('lid_r', 'head', 'COAT', (-3.5, -1.3, -4.6), (3, 2, 1), 'lid', 'lid_l')
# грива (объёмная)
leaf('mane_cap', 'head', 'MANE', (-5, -6.5, -5.5), (10, 3, 10), 'mane')
leaf('mane_fringe', 'head', 'MANE', (-5, -4, -5.5), (10, 2, 2), 'mane')
leaf('mane_back', 'head', 'MANE', (-3.5, -4.5, 3.5), (7, 10, 3), 'mane')
leaf('mane_side_l', 'head', 'MANE', (4, -4, -3), (1, 7, 7), 'mane')
leaf('mane_side_r', 'head', 'MANE', (-5, -4, -3), (1, 7, 7), 'mane', 'mane_side_l')
leaf('mane_lock_l', 'head', 'MANE', (3.8, -3, -4.5), (2, 11, 3), 'mane')
leaf('mane_lock_tip_l', 'head', 'MANE', (3.8, 8, -6.5), (2, 2, 4), 'mane')
leaf('mane_lock_r', 'head', 'MANE', (-5.8, -3, -4.5), (2, 11, 3), 'mane', 'mane_lock_l')
leaf('mane_lock_tip_r', 'head', 'MANE', (-5.8, 8, -6.5), (2, 2, 4), 'mane', 'mane_lock_tip_l')
leaf('mane_spike_1', 'head', 'MANE', (-1, -9.5, -4), (2, 3, 3), 'mane')
leaf('mane_spike_2', 'head', 'MANE', (-1, -9, -0.5), (2, 3, 3), 'mane', 'mane_spike_1')
leaf('mane_spike_3', 'head', 'MANE', (-1, -8.5, 3), (2, 3, 3), 'mane', 'mane_spike_1')
leaf('mane_flow', 'head', 'MANE', (-2.5, -2.5, 3.5), (5, 3, 10), 'mane')
# рог / клюв
leaf('horn_base', 'head', 'HORN', (-1, -2, -1), (2, 2, 2), 'horn', None, pose((0, -5, -3), (0.3, 0, 0)))
leaf('horn_tip', 'head', 'HORN', (-0.5, -5, -0.5), (1, 3, 1), 'horn', None, pose((0, -5, -3), (0.3, 0, 0)))
leaf('horn_small', 'head', 'HORN', (-0.5, -3, -0.5), (1, 3, 1), 'horn', 'horn_tip', HORN_SMALL_POSE)
leaf('beak_up', 'head', 'NEUTRAL', (-1.5, -0.5, -7), (3, 2, 3), 'beak_up')
leaf('beak_low', 'head', 'NEUTRAL', (-1, 1.5, -6.5), (2, 1, 2), 'beak_low')
# аксессуары
leaf('hat_brim', 'head', 'NEUTRAL', (-7, -7, -7.5), (14, 1, 14), 'hat_brim')
leaf('hat_crown', 'head', 'NEUTRAL', (-4.5, -11, -4), (9, 4, 8), 'hat_crown')
leaf('bow_c', 'head', 'ACCENT', (-1, -5, 3.8), (2, 2, 2), 'bow')
leaf('bow_l', 'head', 'ACCENT', (-4.2, -5.5, 4.3), (3, 3, 1), 'bow', 'bow_c')
leaf('bow_r', 'head', 'ACCENT', (1.2, -5.5, 4.3), (3, 3, 1), 'bow', 'bow_c')
# ----- тело, метки, ноги -----
leaf('body_main', 'body', 'COAT', (-3, -3.5, -5.5), (6, 7, 11), 'body')
for k in range(1, 10):
    leaf('mark_%d' % k, 'body', 'NEUTRAL', (-4, -2, 0.5), (8, 5, 5), 'mark_%d' % k)
leaf('leg_fl_main', 'leg_fl', 'COAT', (-1, 0, -1), (2, 10, 2), 'leg')
leaf('leg_fr_main', 'leg_fr', 'COAT', (-1, 0, -1), (2, 10, 2), 'leg', 'leg_fl_main')
leaf('leg_bl_main', 'leg_bl', 'COAT', (-1, 0, -1), (2, 10, 2), 'leg', 'leg_fl_main')
leaf('leg_br_main', 'leg_br', 'COAT', (-1, 0, -1), (2, 10, 2), 'leg', 'leg_fl_main')
# ----- хвосты -----
# 0: дуга из трёх блоков
leaf('tail0_a', 'tail', 'MANE', (-2, -6, -2), (4, 6, 4), 'mane', None, pose((0, 0, 0), (-0.9, 0, 0)))
leaf('tail0_b', 'tail', 'MANE', (-2, -2, 0), (4, 4, 5), 'mane', None, pose((0, -3.7, 3.4), (0, 0, 0)))
leaf('tail0_c', 'tail', 'MANE', (-2, -1, -1), (4, 9, 3), 'mane', None, pose((0, -3.2, 8.4), (0.25, 0, 0)))
# 1: длинный водопад, 2: короткий, 3: веер, 4: волна
leaf('tail1', 'tail', 'MANE', (-2.5, -1, -1.5), (5, 16, 4), 'mane', None, pose((0, 0, 0), (0.2, 0, 0)))
leaf('tail2', 'tail', 'MANE', (-2, -1, -1), (4, 6, 3), 'mane', None, pose((0, 0, 0), (0.3, 0, 0)))
leaf('tail3_c', 'tail', 'MANE', (-2, -1, -1), (4, 12, 3), 'mane', None, pose((0, 0, 0), (0.25, 0, 0)))
leaf('tail3_l', 'tail', 'MANE', (-1.5, -1, -1), (3, 11, 3), 'mane', None, pose((1.5, 0, 0), (0.25, 0, -0.35)))
leaf('tail3_r', 'tail', 'MANE', (-1.5, -1, -1), (3, 11, 3), 'mane', 'tail3_l', pose((-1.5, 0, 0), (0.25, 0, 0.35)))
leaf('tail4_a', 'tail', 'MANE', (-2, -1, -1), (4, 7, 4), 'mane', None, pose((0, 0, 0), (0.6, 0, 0)))
leaf('tail4_b', 'tail', 'MANE', (-2, -1, -1), (4, 8, 4), 'mane', None, pose((0, 4.8, 3.4), (-0.3, 0, 0)))
# львиный хвост грифона
leaf('tail_lion_rope', 'tail', 'COAT', (-0.5, -0.5, -0.5), (1, 9, 1), 'body', None, pose((0, 0, 0), (0.25, 0, 0)))
leaf('tail_lion_tuft', 'tail', 'MANE', (-1.5, 8, -1.5), (3, 4, 3), 'mane', None, pose((0, 0, 0), (0.25, 0, 0)))
# ----- крылья -----
# сложенные (два слоя)
leaf('wing_f1_l', 'wing_l', 'WING', (0, -2, 0), (1, 4, 8), 'wing_f')
leaf('wing_f2_l', 'wing_l', 'WING', (0.3, 0, 1.5), (1, 3, 7), 'wing_f')
leaf('wing_f1_r', 'wing_r', 'WING', (-1, -2, 0), (1, 4, 8), 'wing_f', 'wing_f1_l')
leaf('wing_f2_r', 'wing_r', 'WING', (-1.3, 0, 1.5), (1, 3, 7), 'wing_f', 'wing_f2_l')
# раскрытые (в полёте)
leaf('wing_s1_l', 'wing_l', 'WING', (0, -0.5, -1), (10, 1, 7), 'wing_s')
leaf('wing_s2_l', 'wing_l', 'WING', (10, -0.5, 0), (6, 1, 5), 'wing_s')
leaf('wing_s1_r', 'wing_r', 'WING', (-10, -0.5, -1), (10, 1, 7), 'wing_s', 'wing_s1_l')
leaf('wing_s2_r', 'wing_r', 'WING', (-16, -0.5, 0), (6, 1, 5), 'wing_s', 'wing_s2_l')
# крылья чейнджлинга (полупрозрачные)
leaf('bug_f_l', 'wing_l', 'BUG', (0, -1, 0), (1, 5, 7), 'bug')
leaf('bug_f_r', 'wing_r', 'BUG', (-1, -1, 0), (1, 5, 7), 'bug', 'bug_f_l')
leaf('bug_s_l', 'wing_l', 'BUG', (0, -0.5, -1), (12, 1, 5), 'bug')
leaf('bug_s_r', 'wing_r', 'BUG', (-12, -0.5, -1), (12, 1, 5), 'bug', 'bug_s_l')

LEAVES = L

# ---------------- рисование ----------------
def faces(dx, dy, dz):
    return {'top': (dz, 0, dx, dz), 'bottom': (dz + dx, 0, dx, dz), 'right': (0, dz, dz, dy),
            'front': (dz, dz, dx, dy), 'left': (dz + dx, dz, dz, dy), 'back': (2 * dz + dx, dz, dx, dy)}

def g(v, a=255):
    return (v, v, v, a)

class Painter:
    def __init__(self, img, u, v, dx, dy, dz):
        self.img, self.u, self.v, self.f = img, u, v, faces(dx, dy, dz)
        self.dx, self.dy, self.dz = dx, dy, dz
        self.w, self.h = 2 * (dx + dz), dz + dy
    def fill(self, c):
        for y in range(self.h):
            for x in range(self.w):
                self.img.putpixel((self.u + x, self.v + y), c)
    def face(self, name, c):
        fx, fy, fw, fh = self.f[name]
        for y in range(fh):
            for x in range(fw):
                self.img.putpixel((self.u + fx + x, self.v + fy + y), c)
    def px(self, name, x, y, c):
        fx, fy, fw, fh = self.f[name]
        if 0 <= x < fw and 0 <= y < fh:
            self.img.putpixel((self.u + fx + x, self.v + fy + y), c)
    def all_px(self, fn):
        for y in range(self.h):
            for x in range(self.w):
                c = fn(x, y)
                if c is not None:
                    self.img.putpixel((self.u + x, self.v + y), c)

MARKS = {
    1: (['..g..', '.rrr.', 'rrrrr', 'rrrrr', '.r.r.'], {'g': (60, 160, 60, 255), 'r': (220, 40, 40, 255)}),               # яблоко
    2: (['.bbb.', 'bbbbb', 'bbbbb', '.bbb.', '..s..'], {'b': (60, 160, 240, 255), 's': (230, 230, 230, 255)}),             # шарик
    3: (['..d..', '.ddd.', 'ddddd', '.ddd.', '..d..'], {'d': (70, 130, 235, 255)}),                                       # ромб
    4: (['..y..', 'yyyyy', '.yyy.', '.y.y.', 'y...y'], {'y': (255, 215, 60, 255)}),                                       # звезда
    5: (['..yy.', '.yy..', 'yyyyy', '..yy.', '.yy..'], {'y': (255, 200, 40, 255)}),                                       # молния
    6: (['.r.r.', 'rrrrr', 'rrrrr', '.rrr.', '..r..'], {'r': (235, 60, 110, 255)}),                                       # сердце
    7: (['.ww..', 'wwwww', 'wwwww', '.www.', '.....'], {'w': (235, 245, 255, 255)}),                                       # облако
    8: (['.p.p.', 'ppypp', '.ppp.', '..g..', '.g.g.'], {'p': (255, 130, 200, 255), 'y': (255, 230, 60, 255), 'g': (60, 170, 70, 255)}),  # цветок
    9: (['y.y.y', '.yyy.', 'yyyyy', '.yyy.', 'y.y.y'], {'y': (255, 190, 30, 255)}),                                        # солнце
}

def paint(kind, P, PB):
    if kind == 'head':
        P.fill(g(240))
    elif kind == 'muzzle':
        P.fill(g(255))
        P.px('front', 1, 0, (70, 55, 55, 255)); P.px('front', 2, 0, (70, 55, 55, 255))
        for x in (1, 2): P.px('front', x, 2, (205, 190, 190, 255))
    elif kind == 'ear':
        P.fill(g(240))
        P.px('front', 0, 1, (205, 165, 175, 255)); P.px('front', 1, 1, (205, 165, 175, 255))
        P.px('front', 0, 2, (205, 165, 175, 255)); P.px('front', 1, 2, (205, 165, 175, 255))
    elif kind == 'sclera':
        P.fill(g(255))
    elif kind == 'iris':
        P.fill(g(210)); P.px('front', 0, 0, g(255)); P.px('front', 1, 2, g(170))
    elif kind == 'pupil':
        P.fill((15, 15, 20, 255)); P.px('front', 0, 0, (255, 255, 255, 255))
    elif kind == 'lash':
        P.fill((30, 22, 32, 255))
    elif kind == 'lid':
        P.fill(g(240))
    elif kind == 'mane':
        def a(x, y):
            v = 255 if (x * 5 + y * 3) % 7 else 218
            return (v, v, v, 255) if (y // 2) % 2 == 0 else (0, 0, 0, 0)
        def b(x, y):
            v = 255 if (x * 5 + y * 3) % 7 else 218
            return (v, v, v, 255) if (y // 2) % 2 == 1 else (0, 0, 0, 0)
        P.all_px(a)
        PB.all_px(b)
    elif kind == 'horn':
        P.all_px(lambda x, y: g(255) if (x + y) % 3 else g(200))
    elif kind == 'beak_up':
        P.fill((255, 196, 60, 255)); P.face('front', (235, 170, 40, 255))
    elif kind == 'beak_low':
        P.fill((235, 168, 40, 255))
    elif kind == 'hat_brim':
        P.fill((125, 85, 40, 255)); P.face('top', (100, 66, 30, 255))
    elif kind == 'hat_crown':
        P.fill((140, 96, 50, 255)); P.face('top', (115, 78, 40, 255))
        for name in ('front', 'back', 'left', 'right'):
            fx, fy, fw, fh = P.f[name]
            for x in range(fw): P.px(name, x, fh - 1, (70, 45, 25, 255))
    elif kind == 'bow':
        P.fill(g(255))
    elif kind == 'body':
        P.fill(g(240)); P.face('bottom', g(255))
    elif kind == 'leg':
        P.fill(g(240))
        for name in ('front', 'right', 'left', 'back'):
            fx, fy, fw, fh = P.f[name]
            for y in range(8, fh):
                for x in range(fw): P.px(name, x, y, g(125))
        P.face('bottom', g(90))
    elif kind in ('wing_f', 'wing_s'):
        P.all_px(lambda x, y: g(245) if (x + y) % 2 else g(205))
    elif kind == 'bug':
        P.all_px(lambda x, y: (255, 255, 255, 215) if (x % 3 == 0 or y % 3 == 0) else (255, 255, 255, 140))
    elif kind.startswith('mark_'):
        art, pal = MARKS[int(kind[5:])]
        for face in ('right', 'left'):
            for yy, row in enumerate(art):
                for xx, ch in enumerate(row):
                    if ch in pal:
                        P.px(face, xx, yy, pal[ch])
    else:
        P.fill(g(255))

def build_textures():
    A = Image.new('RGBA', (TW, TH), (0, 0, 0, 0))
    B = Image.new('RGBA', (TW, TH), (0, 0, 0, 0))
    uv = {}
    items = []
    for lf in LEAVES:
        if lf[6]:
            continue
        dx, dy, dz = lf[4]
        items.append((lf[0], 2 * (dx + dz), dz + dy, lf))
    items.sort(key=lambda t: -t[2])
    x = y = shelf = 0
    for name, w, h, lf in items:
        if x + w > TW:
            x, y, shelf = 0, y + shelf, 0
        if y + h > TH:
            raise SystemExit('Текстура переполнена')
        uv[name] = (x, y)
        dx, dy, dz = lf[4]
        paint(lf[5], Painter(A, x, y, dx, dy, dz), Painter(B, x, y, dx, dy, dz))
        x += w
        shelf = max(shelf, h)
    for lf in LEAVES:
        if lf[6]:
            uv[lf[0]] = uv[lf[6]]
    A.save(os.path.join(RES, 'textures/entity/pony.png'))
    B.save(os.path.join(RES, 'textures/entity/pony_b.png'))
    print('использовано по высоте: %d из %d' % (y + shelf, TH))
    return uv

def fl(v):
    return repr(float(v)) + 'F'

def build_java(uv):
    S = []
    S.append('package com.ponyrpg.client;\n')
    S.append('import net.minecraft.client.model.geom.PartPose;')
    S.append('import net.minecraft.client.model.geom.builders.CubeListBuilder;')
    S.append('import net.minecraft.client.model.geom.builders.LayerDefinition;')
    S.append('import net.minecraft.client.model.geom.builders.MeshDefinition;')
    S.append('import net.minecraft.client.model.geom.builders.PartDefinition;\n')
    S.append('/** СГЕНЕРИРОВАНО tools/gen_assets.py — вручную не править. */')
    S.append('public final class PonyGeometry {')
    S.append('    private PonyGeometry() {}\n')
    S.append('    /** {имя части, имя пивота, группа цвета} */')
    S.append('    public static final String[][] LEAVES = {')
    for lf in LEAVES:
        S.append('        {"%s", "%s", "%s"},' % (lf[0], lf[1], lf[2]))
    S.append('    };\n')
    S.append('    public static LayerDefinition create() {')
    S.append('        MeshDefinition mesh = new MeshDefinition();')
    S.append('        PartDefinition root = mesh.getRoot();')
    for name, (x, y, z) in PIVOTS:
        S.append('        PartDefinition p_%s = root.addOrReplaceChild("%s", CubeListBuilder.create(), PartPose.offset(%s, %s, %s));' % (name, name, fl(x), fl(y), fl(z)))
    for lf in LEAVES:
        name, pivot, group, o, s, kind, share, ps = lf
        u, v = uv[name]
        if ps:
            (px, py, pz), (rx, ry, rz) = ps
            pp = 'PartPose.offsetAndRotation(%s, %s, %s, %s, %s, %s)' % (fl(px), fl(py), fl(pz), fl(rx), fl(ry), fl(rz))
        else:
            pp = 'PartPose.ZERO'
        S.append('        p_%s.addOrReplaceChild("%s", CubeListBuilder.create().texOffs(%d, %d).addBox(%s, %s, %s, %s, %s, %s), %s);' % (
            pivot, name, u, v, fl(o[0]), fl(o[1]), fl(o[2]), fl(s[0]), fl(s[1]), fl(s[2]), pp))
    S.append('        return LayerDefinition.create(mesh, %d, %d);' % (TW, TH))
    S.append('    }')
    S.append('}')
    with open(JAVA, 'w', encoding='utf-8') as f:
        f.write('\n'.join(S) + '\n')

if __name__ == '__main__':
    os.makedirs(os.path.join(RES, 'textures/entity'), exist_ok=True)
    uv = build_textures()
    build_java(uv)
    print('OK: %d частей, текстуры и PonyGeometry.java сгенерированы' % len(LEAVES))
