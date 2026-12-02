#!/usr/bin/env python3
"""Грубый предпросмотр геометрии пони (без игры): python3 tools/preview_model.py -> /tmp/pony_preview.png"""
import math, sys, importlib.util, os
from PIL import Image, ImageDraw
spec = importlib.util.spec_from_file_location('gen', os.path.join(os.path.dirname(__file__), 'gen_assets.py'))
gen = importlib.util.module_from_spec(spec); spec.loader.exec_module(gen)

def rot(v, rx, ry, rz):
    x, y, z = v
    # X, потом Y, потом Z (как JOML rotationZYX)
    c, s = math.cos(rx), math.sin(rx); y, z = y * c - z * s, y * s + z * c
    c, s = math.cos(ry), math.sin(ry); x, z = x * c + z * s, -x * s + z * c
    c, s = math.cos(rz), math.sin(rz); x, y = x * c - y * s, x * s + y * c
    return (x, y, z)

COL = {'COAT': (235, 170, 80), 'MANE': (150, 70, 190), 'EYES': (60, 160, 70), 'NEUTRAL': (245, 245, 245),
       'HORN': (240, 225, 170), 'WING': (235, 170, 80), 'BUG': (80, 220, 210), 'ACCENT': (240, 90, 140)}

def visible(n, cfg):
    mane, tail, wings, race = cfg['mane'], cfg['tail'], cfg['wings'], cfg['race']
    t = {
        'muzzle': race != 'griffon', 'beak_up': race == 'griffon', 'beak_low': race == 'griffon',
        'horn_base': race in ('unicorn',), 'horn_tip': race in ('unicorn',), 'horn_small': race == 'kirin',
        'lash_l': cfg['female'], 'lash_r': cfg['female'], 'lid_l': cfg['eye'] == 2, 'lid_r': cfg['eye'] == 2,
        'sclera_l': cfg['eye'] != 1, 'sclera_r': cfg['eye'] != 1,
        'mane_fringe': mane != 4, 'mane_side_l': mane == 1, 'mane_side_r': mane == 1,
        'mane_lock_l': mane in (2, 3), 'mane_lock_r': mane == 3, 'mane_lock_tip_l': mane == 3, 'mane_lock_tip_r': mane == 3,
        'mane_spike_1': mane == 4, 'mane_spike_2': mane == 4, 'mane_spike_3': mane == 4, 'mane_flow': mane == 5,
        'hat_brim': cfg['acc'] == 1, 'hat_crown': cfg['acc'] == 1, 'bow_c': cfg['acc'] == 2, 'bow_l': cfg['acc'] == 2, 'bow_r': cfg['acc'] == 2,
        'tail0_a': tail == 0 and race != 'griffon', 'tail0_b': tail == 0 and race != 'griffon', 'tail0_c': tail == 0 and race != 'griffon',
        'tail1': tail == 1 and race != 'griffon', 'tail2': tail == 2 and race != 'griffon',
        'tail3_c': tail == 3 and race != 'griffon', 'tail3_l': tail == 3 and race != 'griffon', 'tail3_r': tail == 3 and race != 'griffon',
        'tail4_a': tail == 4 and race != 'griffon', 'tail4_b': tail == 4 and race != 'griffon',
        'tail_lion_rope': race == 'griffon', 'tail_lion_tuft': race == 'griffon',
        'wing_f1_l': race in ('pegasus', 'griffon') and not wings, 'wing_f2_l': race in ('pegasus', 'griffon') and not wings,
        'wing_f1_r': race in ('pegasus', 'griffon') and not wings, 'wing_f2_r': race in ('pegasus', 'griffon') and not wings,
        'wing_s1_l': race in ('pegasus', 'griffon') and wings, 'wing_s2_l': race in ('pegasus', 'griffon') and wings,
        'wing_s1_r': race in ('pegasus', 'griffon') and wings, 'wing_s2_r': race in ('pegasus', 'griffon') and wings,
    }
    if n.startswith('mark_'): return int(n[5:]) == cfg['mark']
    if n.startswith('bug_'): return False
    return t.get(n, True)

def model_faces(cfg, scale=1.0):
    piv = dict(gen.PIVOTS); faces = []
    legs = {'leg_fl': 0, 'leg_fr': 0, 'leg_bl': 0, 'leg_br': 0}
    for (name, pv, grp, o, s, kind, share, ps) in gen.LEAVES:
        if not visible(name, cfg): continue
        ox, oy, oz = o; sx, sy, sz = s
        pts = [(ox + dx * sx, oy + dy * sy, oz + dz * sz) for dx in (0, 1) for dy in (0, 1) for dz in (0, 1)]
        out = []
        for p in pts:
            if ps:
                off, r = ps; p = rot(p, *r); p = (p[0] + off[0], p[1] + off[1], p[2] + off[2])
            px, py, pz = piv[pv]
            out.append((p[0] + px, p[1] + py, p[2] + pz))
        col = COL[grp]
        if grp == 'COAT' or grp == 'WING': col = cfg['coat']
        if grp == 'MANE': col = cfg['mane_c']
        idx = {(dx, dy, dz): i for i, (dx, dy, dz) in enumerate([(a, b, c) for a in (0, 1) for b in (0, 1) for c in (0, 1)])}
        quads = [((0, 0, 0), (0, 1, 0), (0, 1, 1), (0, 0, 1), (-1, 0, 0)), ((1, 0, 0), (1, 1, 0), (1, 1, 1), (1, 0, 1), (1, 0, 0)),
                 ((0, 0, 0), (1, 0, 0), (1, 0, 1), (0, 0, 1), (0, -1, 0)), ((0, 1, 0), (1, 1, 0), (1, 1, 1), (0, 1, 1), (0, 1, 0)),
                 ((0, 0, 0), (1, 0, 0), (1, 1, 0), (0, 1, 0), (0, 0, -1)), ((0, 0, 1), (1, 0, 1), (1, 1, 1), (0, 1, 1), (0, 0, 1))]
        for q in quads:
            vs = [out[idx[c]] for c in q[:4]]
            faces.append((vs, q[4], col, name))
    return faces

def render(cfg, size=(420, 420), yaw=-35, pitch=22):
    img = Image.new('RGB', size, (255, 255, 255)); d = ImageDraw.Draw(img)
    ya, pa = math.radians(yaw), math.radians(pitch)
    def proj(v):
        x, y, z = v[0], -(v[1] - 24), v[2]     # y вверх, земля y=0
        x, z = x * math.cos(ya) + z * math.sin(ya), -x * math.sin(ya) + z * math.cos(ya)
        y, z = y * math.cos(pa) - z * math.sin(pa), y * math.sin(pa) + z * math.cos(pa)
        return (size[0] / 2 + x * 11, size[1] * 0.80 - y * 11, z)
    polys = []
    for vs, n, col, name in model_faces(cfg):
        pv = [proj(v) for v in vs]
        depth = sum(p[2] for p in pv) / 4
        # нормаль -> освещение
        nx, ny, nz = n; nny = -ny
        nx, nz = nx * math.cos(ya) + nz * math.sin(ya), -nx * math.sin(ya) + nz * math.cos(ya)
        light = 0.62 + 0.38 * max(0, (-nz * 0.5 + nny * 0.7 + nx * 0.2))
        polys.append((depth, [(p[0], p[1]) for p in pv], tuple(int(c * min(1, light)) for c in col)))
    for depth, pts, col in sorted(polys, key=lambda t: -t[0]):
        d.polygon(pts, fill=col, outline=(40, 30, 40))
    return img

base = dict(race='earth', female=False, mane=0, tail=0, wings=False, eye=0, acc=0, mark=1, coat=(235, 160, 70), mane_c=(250, 205, 70))
cfgs = [
    dict(base, race='earth', acc=1, mane=0, tail=0, mark=1),
    dict(base, race='pegasus', coat=(110, 190, 240), mane_c=(250, 235, 120), female=True, mane=2, tail=0, mark=5),
    dict(base, race='unicorn', coat=(240, 240, 240), mane_c=(120, 40, 170), female=True, mane=3, tail=3, mark=3),
    dict(base, race='pegasus', coat=(110, 190, 240), mane_c=(130, 80, 220), mane=1, tail=4, wings=True, mark=0),
    dict(base, race='griffon', coat=(200, 160, 100), mane_c=(245, 245, 245), mane=5, tail=1, acc=2, mark=0),
    dict(base, race='kirin', coat=(230, 160, 80), mane_c=(160, 40, 40), mane=4, tail=2, mark=9),
]
sheet = Image.new('RGB', (420 * 3, 420 * 2), (255, 255, 255))
for i, c in enumerate(cfgs):
    sheet.paste(render(c), ((i % 3) * 420, (i // 3) * 420))
sheet.save('/tmp/pony_preview.png'); print('ok')
