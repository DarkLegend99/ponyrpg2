package com.ponyrpg.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.ponyrpg.PonyRpgMod;
import com.ponyrpg.data.PlayerRpgData;
import com.ponyrpg.data.Race;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;

/** Модель пони: пустые «пивоты» анимируются, части с кубами рисуются группами по цветам. */
public class PonyModel {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation(PonyRpgMod.MODID, "pony"), "main");
    public static final ResourceLocation TEXTURE = new ResourceLocation(PonyRpgMod.MODID, "textures/entity/pony.png");
    /** Вторая текстура с той же раскладкой: полосы второго цвета гривы и хвоста. */
    public static final ResourceLocation TEXTURE_B = new ResourceLocation(PonyRpgMod.MODID, "textures/entity/pony_b.png");

    private static PonyModel instance;

    public static PonyModel instance() {
        if (instance == null) {
            instance = new PonyModel(Minecraft.getInstance().getEntityModels().bakeLayer(LAYER));
        }
        return instance;
    }

    private record Leaf(String name, ModelPart pivot, ModelPart part, String group) {}

    public final ModelPart head, body, legFL, legFR, legBL, legBR, tail, wingL, wingR;
    private final List<Leaf> leaves = new ArrayList<>();

    public PonyModel(ModelPart root) {
        head = root.getChild("head");
        body = root.getChild("body");
        legFL = root.getChild("leg_fl");
        legFR = root.getChild("leg_fr");
        legBL = root.getChild("leg_bl");
        legBR = root.getChild("leg_br");
        tail = root.getChild("tail");
        wingL = root.getChild("wing_l");
        wingR = root.getChild("wing_r");
        for (String[] l : PonyGeometry.LEAVES) {
            ModelPart pivot = root.getChild(l[1]);
            leaves.add(new Leaf(l[0], pivot, pivot.getChild(l[0]), l[2]));
        }
    }

    // ------------------------------------------------------------------ анимация
    public void setupAnim(float limbSwing, float limbAmount, float age, float headYawDeg, float pitchDeg,
                          boolean flying, boolean wingsOut) {
        final float deg = (float) (Math.PI / 180.0);
        head.xRot = Mth.clamp(pitchDeg, -60f, 60f) * deg;
        head.yRot = headYawDeg * deg;
        head.zRot = 0;

        if (flying) {
            float flap = Mth.sin(age * 0.5f) * 0.12f;
            legFL.xRot = -0.7f + flap;
            legFR.xRot = -0.7f - flap;
            legBL.xRot = 0.9f + flap;
            legBR.xRot = 0.9f - flap;
        } else {
            float a = Mth.cos(limbSwing * 0.6662f) * 1.25f * limbAmount;
            legFL.xRot = a;
            legBR.xRot = a;
            legFR.xRot = -a;
            legBL.xRot = -a;
        }
        legFL.yRot = legFR.yRot = legBL.yRot = legBR.yRot = 0;

        tail.xRot = (flying ? 0.35f : 0f) + limbAmount * 0.1f;
        tail.yRot = Mth.sin(age * 0.08f) * 0.12f + Mth.cos(limbSwing * 0.33f) * 0.25f * limbAmount;

        if (wingsOut) {
            float flap = Mth.sin(age * 0.9f) * 0.65f;
            wingL.zRot = -0.15f - flap;
            wingR.zRot = 0.15f + flap;
        } else {
            wingL.zRot = 0f;
            wingR.zRot = 0f;
        }
    }

    // ------------------------------------------------------------------ рисование
    public static int hornColor(Race r) {
        return switch (r) {
            case KIRIN -> 0x8A6A4A;
            case CHANGELING -> 0x2A2A30;
            default -> 0xF0E0A8;
        };
    }

    private static boolean visible(String name, PlayerRpgData d, boolean wingsOut) {
        Race r = d.race;
        boolean griffon = r == Race.GRIFFON;
        boolean winged = r == Race.PEGASUS || griffon;
        int ms = d.maneStyle, ts = d.tailStyle;
        if (name.startsWith("mark_")) return d.mark == Integer.parseInt(name.substring(5));
        return switch (name) {
            case "muzzle" -> !griffon;
            case "beak_up", "beak_low" -> griffon;
            case "horn_base", "horn_tip" -> r == Race.UNICORN || r == Race.CHANGELING;
            case "horn_small" -> r == Race.KIRIN;
            case "lash_l", "lash_r" -> d.gender == 1;
            case "sclera_l", "sclera_r" -> d.eyeStyle != 1;
            case "lid_l", "lid_r" -> d.eyeStyle == 2;
            case "mane_fringe" -> ms != 4;
            case "mane_side_l", "mane_side_r" -> ms == 1;
            case "mane_lock_l" -> ms == 2 || ms == 3;
            case "mane_lock_r", "mane_lock_tip_l", "mane_lock_tip_r" -> ms == 3;
            case "mane_spike_1", "mane_spike_2", "mane_spike_3" -> ms == 4;
            case "mane_flow" -> ms == 5;
            case "hat_brim", "hat_crown" -> d.accessory == 1;
            case "bow_c", "bow_l", "bow_r" -> d.accessory == 2;
            case "tail0_a", "tail0_b", "tail0_c" -> ts == 0 && !griffon;
            case "tail1" -> ts == 1 && !griffon;
            case "tail2" -> ts == 2 && !griffon;
            case "tail3_c", "tail3_l", "tail3_r" -> ts == 3 && !griffon;
            case "tail4_a", "tail4_b" -> ts == 4 && !griffon;
            case "tail_lion_rope", "tail_lion_tuft" -> griffon;
            case "wing_f1_l", "wing_f2_l", "wing_f1_r", "wing_f2_r" -> winged && !wingsOut;
            case "wing_s1_l", "wing_s2_l", "wing_s1_r", "wing_s2_r" -> winged && wingsOut;
            case "bug_f_l", "bug_f_r" -> r == Race.CHANGELING && !wingsOut;
            case "bug_s_l", "bug_s_r" -> r == Race.CHANGELING && wingsOut;
            default -> true;
        };
    }

    private static float[] rgb(int c) {
        return new float[]{((c >> 16) & 255) / 255f, ((c >> 8) & 255) / 255f, (c & 255) / 255f};
    }

    public void render(PoseStack ps, MultiBufferSource buf, int light, int overlay, PlayerRpgData d, boolean wingsOut) {
        float[] coat = rgb(d.coat), mane = rgb(d.mane), accent = rgb(d.maneAccent), eyes = rgb(d.eyes);
        float[] horn = rgb(hornColor(d.race)), white = new float[]{1f, 1f, 1f};

        // 1) основной проход
        VertexConsumer solid = buf.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        for (Leaf l : leaves) {
            if (l.group.equals("BUG") || !visible(l.name, d, wingsOut)) continue;
            float[] c = switch (l.group) {
                case "COAT" -> coat;
                case "MANE" -> mane;
                case "EYES" -> eyes;
                case "HORN" -> horn;
                case "ACCENT" -> accent;
                case "WING" -> d.race == Race.PEGASUS ? coat : mane;
                default -> white;
            };
            draw(ps, solid, light, overlay, l, c[0], c[1], c[2], 1f);
        }
        // 2) полосы гривы и хвоста вторым цветом (текстура B заполняет «дырки» текстуры A)
        VertexConsumer stripes = buf.getBuffer(RenderType.entityCutoutNoCull(TEXTURE_B));
        for (Leaf l : leaves) {
            if (l.group.equals("MANE") && visible(l.name, d, wingsOut)) {
                draw(ps, stripes, light, overlay, l, accent[0], accent[1], accent[2], 1f);
            }
        }
        // 3) полупрозрачные крылья чейнджлинга
        if (d.race == Race.CHANGELING) {
            VertexConsumer trans = buf.getBuffer(RenderType.entityTranslucent(TEXTURE));
            for (Leaf l : leaves) {
                if (l.group.equals("BUG") && visible(l.name, d, wingsOut)) {
                    draw(ps, trans, light, overlay, l, mane[0], mane[1], mane[2], 0.7f);
                }
            }
        }
    }

    private void draw(PoseStack ps, VertexConsumer vc, int light, int overlay, Leaf l, float r, float g, float b, float a) {
        ps.pushPose();
        l.pivot.translateAndRotate(ps);
        l.part.render(ps, vc, light, overlay, r, g, b, a);
        ps.popPose();
    }
}
