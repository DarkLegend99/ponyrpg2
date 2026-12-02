package com.ponyrpg.client.gui;

import com.ponyrpg.PonyRpgMod;
import com.ponyrpg.client.ClientSetup;
import com.ponyrpg.client.RpgCapabilityHelper;
import com.ponyrpg.data.Balance;
import com.ponyrpg.data.PlayerRpgData;
import com.ponyrpg.data.Stat;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

/** Табличка прокачки (клавиша P): четыре круглые иконки, под каждой — название и уровень. */
public class StatsScreen extends Screen {
    private static final ResourceLocation[] ICONS = {
            new ResourceLocation(PonyRpgMod.MODID, "textures/gui/stat_strength.png"),
            new ResourceLocation(PonyRpgMod.MODID, "textures/gui/stat_agility.png"),
            new ResourceLocation(PonyRpgMod.MODID, "textures/gui/stat_magic.png"),
            new ResourceLocation(PonyRpgMod.MODID, "textures/gui/stat_charisma.png"),
    };

    private static final int PW = 348, PH = 172, COL = PW / 4, ICON = 60;
    private int left, top;

    public StatsScreen() {
        super(Component.translatable("screen.ponyrpg.stats.title"));
    }

    @Override
    protected void init() {
        left = (width - PW) / 2;
        top = Math.max(2, (height - PH) / 2);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (ClientSetup.KEY_STATS.matches(keyCode, scanCode)) {
            onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        renderBackground(g);
        PlayerRpgData d = RpgCapabilityHelper.get(Minecraft.getInstance().player);
        if (d == null) return;

        g.fill(left - 2, top - 2, left + PW + 2, top + PH + 2, 0xFF120D24);
        g.fill(left, top, left + PW, top + PH, 0xF01E1838);
        g.fill(left, top, left + PW, top + 22, 0xFF3A2B63);
        MutableComponent head = Component.empty().append(title).append(Component.literal(" — ")).append(d.race.displayName());
        g.drawCenteredString(font, head, left + PW / 2, top + 7, 0xFFFFFF);

        for (int i = 0; i < 4; i++) {
            Stat s = Stat.byIndex(i);
            int cx = left + i * COL + COL / 2;
            int lvl = d.level(s);
            int cap = d.race.cap(s);

            g.blit(ICONS[i], cx - ICON / 2, top + 32, ICON, ICON, 0, 0, 128, 128, 128, 128);

            g.drawCenteredString(font, s.displayName().copy().withStyle(st -> st.withColor(s.color).withBold(true)), cx, top + 100, 0xFFFFFF);
            g.drawCenteredString(font, Component.translatable("screen.ponyrpg.stats.level_word", lvl), cx, top + 114, 0xFFFFFF);

            // шкала до следующего уровня
            int bw = 66, bx = cx - bw / 2, by = top + 128;
            float frac = lvl >= cap ? 1f : d.xp(s) / (float) Balance.xpToNext(lvl);
            g.fill(bx - 1, by - 1, bx + bw + 1, by + 6, 0xFF000000);
            g.fill(bx, by, bx + bw, by + 5, 0xFF2A2A3A);
            g.fill(bx, by, bx + (int) (bw * frac), by + 5, 0xFF000000 | s.color);

            if (d.race.isCapped(s)) {
                g.drawCenteredString(font, Component.translatable("screen.ponyrpg.stats.cap", cap).withStyle(ChatFormatting.RED), cx, top + 139, 0xFFFFFF);
            } else if (lvl >= cap) {
                g.drawCenteredString(font, Component.translatable("screen.ponyrpg.stats.maxed").withStyle(ChatFormatting.GOLD), cx, top + 139, 0xFFFFFF);
            }
        }
        super.render(g, mx, my, pt);
    }
}
