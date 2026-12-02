package com.ponyrpg.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** СГЕНЕРИРОВАНО tools/gen_assets.py — вручную не править. */
public final class PonyGeometry {
    private PonyGeometry() {}

    /** {имя части, имя пивота, группа цвета} */
    public static final String[][] LEAVES = {
        {"head_main", "head", "COAT"},
        {"muzzle", "head", "COAT"},
        {"ear_l", "head", "COAT"},
        {"ear_r", "head", "COAT"},
        {"sclera_l", "head", "NEUTRAL"},
        {"sclera_r", "head", "NEUTRAL"},
        {"iris_l", "head", "EYES"},
        {"iris_r", "head", "EYES"},
        {"pupil_l", "head", "NEUTRAL"},
        {"pupil_r", "head", "NEUTRAL"},
        {"lash_l", "head", "NEUTRAL"},
        {"lash_r", "head", "NEUTRAL"},
        {"lid_l", "head", "COAT"},
        {"lid_r", "head", "COAT"},
        {"mane_cap", "head", "MANE"},
        {"mane_fringe", "head", "MANE"},
        {"mane_back", "head", "MANE"},
        {"mane_side_l", "head", "MANE"},
        {"mane_side_r", "head", "MANE"},
        {"mane_lock_l", "head", "MANE"},
        {"mane_lock_tip_l", "head", "MANE"},
        {"mane_lock_r", "head", "MANE"},
        {"mane_lock_tip_r", "head", "MANE"},
        {"mane_spike_1", "head", "MANE"},
        {"mane_spike_2", "head", "MANE"},
        {"mane_spike_3", "head", "MANE"},
        {"mane_flow", "head", "MANE"},
        {"horn_base", "head", "HORN"},
        {"horn_tip", "head", "HORN"},
        {"horn_small", "head", "HORN"},
        {"beak_up", "head", "NEUTRAL"},
        {"beak_low", "head", "NEUTRAL"},
        {"hat_brim", "head", "NEUTRAL"},
        {"hat_crown", "head", "NEUTRAL"},
        {"bow_c", "head", "ACCENT"},
        {"bow_l", "head", "ACCENT"},
        {"bow_r", "head", "ACCENT"},
        {"body_main", "body", "COAT"},
        {"mark_1", "body", "NEUTRAL"},
        {"mark_2", "body", "NEUTRAL"},
        {"mark_3", "body", "NEUTRAL"},
        {"mark_4", "body", "NEUTRAL"},
        {"mark_5", "body", "NEUTRAL"},
        {"mark_6", "body", "NEUTRAL"},
        {"mark_7", "body", "NEUTRAL"},
        {"mark_8", "body", "NEUTRAL"},
        {"mark_9", "body", "NEUTRAL"},
        {"leg_fl_main", "leg_fl", "COAT"},
        {"leg_fr_main", "leg_fr", "COAT"},
        {"leg_bl_main", "leg_bl", "COAT"},
        {"leg_br_main", "leg_br", "COAT"},
        {"tail0_a", "tail", "MANE"},
        {"tail0_b", "tail", "MANE"},
        {"tail0_c", "tail", "MANE"},
        {"tail1", "tail", "MANE"},
        {"tail2", "tail", "MANE"},
        {"tail3_c", "tail", "MANE"},
        {"tail3_l", "tail", "MANE"},
        {"tail3_r", "tail", "MANE"},
        {"tail4_a", "tail", "MANE"},
        {"tail4_b", "tail", "MANE"},
        {"tail_lion_rope", "tail", "COAT"},
        {"tail_lion_tuft", "tail", "MANE"},
        {"wing_f1_l", "wing_l", "WING"},
        {"wing_f2_l", "wing_l", "WING"},
        {"wing_f1_r", "wing_r", "WING"},
        {"wing_f2_r", "wing_r", "WING"},
        {"wing_s1_l", "wing_l", "WING"},
        {"wing_s2_l", "wing_l", "WING"},
        {"wing_s1_r", "wing_r", "WING"},
        {"wing_s2_r", "wing_r", "WING"},
        {"bug_f_l", "wing_l", "BUG"},
        {"bug_f_r", "wing_r", "BUG"},
        {"bug_s_l", "wing_l", "BUG"},
        {"bug_s_r", "wing_r", "BUG"},
    };

    public static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, 8.0F, -6.5F));
        PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 11.0F, 0.0F));
        PartDefinition p_leg_fl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create(), PartPose.offset(2.0F, 14.0F, -4.5F));
        PartDefinition p_leg_fr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create(), PartPose.offset(-2.0F, 14.0F, -4.5F));
        PartDefinition p_leg_bl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create(), PartPose.offset(2.0F, 14.0F, 4.5F));
        PartDefinition p_leg_br = root.addOrReplaceChild("leg_br", CubeListBuilder.create(), PartPose.offset(-2.0F, 14.0F, 4.5F));
        PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, 8.5F, 5.5F));
        PartDefinition p_wing_l = root.addOrReplaceChild("wing_l", CubeListBuilder.create(), PartPose.offset(3.0F, 8.5F, -2.0F));
        PartDefinition p_wing_r = root.addOrReplaceChild("wing_r", CubeListBuilder.create(), PartPose.offset(-3.0F, 8.5F, -2.0F));
        p_head.addOrReplaceChild("head_main", CubeListBuilder.create().texOffs(52, 0).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("muzzle", CubeListBuilder.create().texOffs(0, 43).addBox(-2.0F, 0.5F, -7.0F, 4.0F, 3.0F, 3.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(112, 43).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(2.8F, -3.8F, -1.5F, 0.0F, 0.0F, 0.35F));
        p_head.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(112, 43).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(-2.8F, -3.8F, -1.5F, 0.0F, 0.0F, -0.35F));
        p_head.addOrReplaceChild("sclera_l", CubeListBuilder.create().texOffs(92, 43).addBox(0.6F, -1.2F, -4.4F, 3.0F, 4.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("sclera_r", CubeListBuilder.create().texOffs(92, 43).addBox(-3.6F, -1.2F, -4.4F, 3.0F, 4.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("iris_l", CubeListBuilder.create().texOffs(118, 43).addBox(1.1F, -0.7F, -4.5F, 2.0F, 3.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("iris_r", CubeListBuilder.create().texOffs(118, 43).addBox(-3.1F, -0.7F, -4.5F, 2.0F, 3.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("pupil_l", CubeListBuilder.create().texOffs(168, 43).addBox(1.6F, -0.2F, -4.6F, 1.0F, 2.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("pupil_r", CubeListBuilder.create().texOffs(168, 43).addBox(-2.6F, -0.2F, -4.6F, 1.0F, 2.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("lash_l", CubeListBuilder.create().texOffs(188, 43).addBox(0.4F, -2.1F, -4.7F, 4.0F, 1.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("lash_r", CubeListBuilder.create().texOffs(188, 43).addBox(-4.4F, -2.1F, -4.7F, 4.0F, 1.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("lid_l", CubeListBuilder.create().texOffs(172, 43).addBox(0.5F, -1.3F, -4.6F, 3.0F, 2.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("lid_r", CubeListBuilder.create().texOffs(172, 43).addBox(-3.5F, -1.3F, -4.6F, 3.0F, 2.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_cap", CubeListBuilder.create().texOffs(192, 0).addBox(-5.0F, -6.5F, -5.5F, 10.0F, 3.0F, 10.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_fringe", CubeListBuilder.create().texOffs(124, 43).addBox(-5.0F, -4.0F, -5.5F, 10.0F, 2.0F, 2.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_back", CubeListBuilder.create().texOffs(232, 0).addBox(-3.5F, -4.5F, 3.5F, 7.0F, 10.0F, 3.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_side_l", CubeListBuilder.create().texOffs(154, 0).addBox(4.0F, -4.0F, -3.0F, 1.0F, 7.0F, 7.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_side_r", CubeListBuilder.create().texOffs(154, 0).addBox(-5.0F, -4.0F, -3.0F, 1.0F, 7.0F, 7.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_lock_l", CubeListBuilder.create().texOffs(170, 0).addBox(3.8F, -3.0F, -4.5F, 2.0F, 11.0F, 3.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_lock_tip_l", CubeListBuilder.create().texOffs(14, 43).addBox(3.8F, 8.0F, -6.5F, 2.0F, 2.0F, 4.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_lock_r", CubeListBuilder.create().texOffs(170, 0).addBox(-5.8F, -3.0F, -4.5F, 2.0F, 11.0F, 3.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_lock_tip_r", CubeListBuilder.create().texOffs(14, 43).addBox(-5.8F, 8.0F, -6.5F, 2.0F, 2.0F, 4.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_spike_1", CubeListBuilder.create().texOffs(26, 43).addBox(-1.0F, -9.5F, -4.0F, 2.0F, 3.0F, 3.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_spike_2", CubeListBuilder.create().texOffs(26, 43).addBox(-1.0F, -9.0F, -0.5F, 2.0F, 3.0F, 3.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_spike_3", CubeListBuilder.create().texOffs(26, 43).addBox(-1.0F, -8.5F, 3.0F, 2.0F, 3.0F, 3.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("mane_flow", CubeListBuilder.create().texOffs(0, 20).addBox(-2.5F, -2.5F, 3.5F, 5.0F, 3.0F, 10.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("horn_base", CubeListBuilder.create().texOffs(148, 43).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -5.0F, -3.0F, 0.3F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("horn_tip", CubeListBuilder.create().texOffs(156, 43).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(0.0F, -5.0F, -3.0F, 0.3F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("horn_small", CubeListBuilder.create().texOffs(156, 43).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F), PartPose.offsetAndRotation(0.0F, -5.5F, -3.0F, 0.3F, 0.0F, 0.0F));
        p_head.addOrReplaceChild("beak_up", CubeListBuilder.create().texOffs(100, 43).addBox(-1.5F, -0.5F, -7.0F, 3.0F, 2.0F, 3.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("beak_low", CubeListBuilder.create().texOffs(180, 43).addBox(-1.0F, 1.5F, -6.5F, 2.0F, 1.0F, 2.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("hat_brim", CubeListBuilder.create().texOffs(84, 0).addBox(-7.0F, -7.0F, -7.5F, 14.0F, 1.0F, 14.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("hat_crown", CubeListBuilder.create().texOffs(30, 20).addBox(-4.5F, -11.0F, -4.0F, 9.0F, 4.0F, 8.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("bow_c", CubeListBuilder.create().texOffs(160, 43).addBox(-1.0F, -5.0F, 3.8F, 2.0F, 2.0F, 2.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("bow_l", CubeListBuilder.create().texOffs(160, 43).addBox(-4.2F, -5.5F, 4.3F, 3.0F, 3.0F, 1.0F), PartPose.ZERO);
        p_head.addOrReplaceChild("bow_r", CubeListBuilder.create().texOffs(160, 43).addBox(1.2F, -5.5F, 4.3F, 3.0F, 3.0F, 1.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("body_main", CubeListBuilder.create().texOffs(18, 0).addBox(-3.0F, -3.5F, -5.5F, 6.0F, 7.0F, 11.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_1", CubeListBuilder.create().texOffs(152, 20).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_2", CubeListBuilder.create().texOffs(178, 20).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_3", CubeListBuilder.create().texOffs(204, 20).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_4", CubeListBuilder.create().texOffs(230, 20).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_5", CubeListBuilder.create().texOffs(0, 33).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_6", CubeListBuilder.create().texOffs(26, 33).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_7", CubeListBuilder.create().texOffs(52, 33).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_8", CubeListBuilder.create().texOffs(78, 33).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_body.addOrReplaceChild("mark_9", CubeListBuilder.create().texOffs(104, 33).addBox(-4.0F, -2.0F, 0.5F, 8.0F, 5.0F, 5.0F), PartPose.ZERO);
        p_leg_fl.addOrReplaceChild("leg_fl_main", CubeListBuilder.create().texOffs(64, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F), PartPose.ZERO);
        p_leg_fr.addOrReplaceChild("leg_fr_main", CubeListBuilder.create().texOffs(64, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F), PartPose.ZERO);
        p_leg_bl.addOrReplaceChild("leg_bl_main", CubeListBuilder.create().texOffs(64, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F), PartPose.ZERO);
        p_leg_br.addOrReplaceChild("leg_br_main", CubeListBuilder.create().texOffs(64, 20).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F), PartPose.ZERO);
        p_tail.addOrReplaceChild("tail0_a", CubeListBuilder.create().texOffs(130, 33).addBox(-2.0F, -6.0F, -2.0F, 4.0F, 6.0F, 4.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.9F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail0_b", CubeListBuilder.create().texOffs(166, 33).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 5.0F), PartPose.offsetAndRotation(0.0F, -3.7F, 3.4F, 0.0F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail0_c", CubeListBuilder.create().texOffs(72, 20).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 9.0F, 3.0F), PartPose.offsetAndRotation(0.0F, -3.2F, 8.4F, 0.25F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -1.0F, -1.5F, 5.0F, 16.0F, 4.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.2F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(184, 33).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 6.0F, 3.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail3_c", CubeListBuilder.create().texOffs(140, 0).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 12.0F, 3.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.25F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail3_l", CubeListBuilder.create().texOffs(180, 0).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 11.0F, 3.0F), PartPose.offsetAndRotation(1.5F, 0.0F, 0.0F, 0.25F, 0.0F, -0.35F));
        p_tail.addOrReplaceChild("tail3_r", CubeListBuilder.create().texOffs(180, 0).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 11.0F, 3.0F), PartPose.offsetAndRotation(-1.5F, 0.0F, 0.0F, 0.25F, 0.0F, 0.35F));
        p_tail.addOrReplaceChild("tail4_a", CubeListBuilder.create().texOffs(136, 20).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 7.0F, 4.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.6F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail4_b", CubeListBuilder.create().texOffs(86, 20).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 8.0F, 4.0F), PartPose.offsetAndRotation(0.0F, 4.8F, 3.4F, -0.3F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail_lion_rope", CubeListBuilder.create().texOffs(146, 33).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 9.0F, 1.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.25F, 0.0F, 0.0F));
        p_tail.addOrReplaceChild("tail_lion_tuft", CubeListBuilder.create().texOffs(232, 33).addBox(-1.5F, 8.0F, -1.5F, 3.0F, 4.0F, 3.0F), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.25F, 0.0F, 0.0F));
        p_wing_l.addOrReplaceChild("wing_f1_l", CubeListBuilder.create().texOffs(102, 20).addBox(0.0F, -2.0F, 0.0F, 1.0F, 4.0F, 8.0F), PartPose.ZERO);
        p_wing_l.addOrReplaceChild("wing_f2_l", CubeListBuilder.create().texOffs(150, 33).addBox(0.3F, 0.0F, 1.5F, 1.0F, 3.0F, 7.0F), PartPose.ZERO);
        p_wing_r.addOrReplaceChild("wing_f1_r", CubeListBuilder.create().texOffs(102, 20).addBox(-1.0F, -2.0F, 0.0F, 1.0F, 4.0F, 8.0F), PartPose.ZERO);
        p_wing_r.addOrReplaceChild("wing_f2_r", CubeListBuilder.create().texOffs(150, 33).addBox(-1.3F, 0.0F, 1.5F, 1.0F, 3.0F, 7.0F), PartPose.ZERO);
        p_wing_l.addOrReplaceChild("wing_s1_l", CubeListBuilder.create().texOffs(198, 33).addBox(0.0F, -0.5F, -1.0F, 10.0F, 1.0F, 7.0F), PartPose.ZERO);
        p_wing_l.addOrReplaceChild("wing_s2_l", CubeListBuilder.create().texOffs(36, 43).addBox(10.0F, -0.5F, 0.0F, 6.0F, 1.0F, 5.0F), PartPose.ZERO);
        p_wing_r.addOrReplaceChild("wing_s1_r", CubeListBuilder.create().texOffs(198, 33).addBox(-10.0F, -0.5F, -1.0F, 10.0F, 1.0F, 7.0F), PartPose.ZERO);
        p_wing_r.addOrReplaceChild("wing_s2_r", CubeListBuilder.create().texOffs(36, 43).addBox(-16.0F, -0.5F, 0.0F, 6.0F, 1.0F, 5.0F), PartPose.ZERO);
        p_wing_l.addOrReplaceChild("bug_f_l", CubeListBuilder.create().texOffs(120, 20).addBox(0.0F, -1.0F, 0.0F, 1.0F, 5.0F, 7.0F), PartPose.ZERO);
        p_wing_r.addOrReplaceChild("bug_f_r", CubeListBuilder.create().texOffs(120, 20).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 5.0F, 7.0F), PartPose.ZERO);
        p_wing_l.addOrReplaceChild("bug_s_l", CubeListBuilder.create().texOffs(58, 43).addBox(0.0F, -0.5F, -1.0F, 12.0F, 1.0F, 5.0F), PartPose.ZERO);
        p_wing_r.addOrReplaceChild("bug_s_r", CubeListBuilder.create().texOffs(58, 43).addBox(-12.0F, -0.5F, -1.0F, 12.0F, 1.0F, 5.0F), PartPose.ZERO);
        return LayerDefinition.create(mesh, 256, 256);
    }
}
