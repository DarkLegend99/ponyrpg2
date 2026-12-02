package com.ponyrpg.client.gui;

import com.ponyrpg.client.ClientHooks;
import com.ponyrpg.client.ClientSetup;
import com.ponyrpg.client.RpgCapabilityHelper;
import com.ponyrpg.data.FormRegistry;
import com.ponyrpg.data.FormRegistry.FormEntry;
import com.ponyrpg.data.PlayerRpgData;
import com.ponyrpg.net.Net;
import com.ponyrpg.net.Packets;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Таблица обликов чейнджлинга (клавиша M). */
public class FormsScreen extends Screen {
    private List<FormEntry> all = new ArrayList<>();
    private final List<FormEntry> filtered = new ArrayList<>();
    private final List<Button> entryButtons = new ArrayList<>();
    private EditBox search;
    private Button prev, next;
    private int page = 0;
    private int perPage = 8;
    private int unlockedCount = 0;

    public FormsScreen() {
        super(Component.translatable("screen.ponyrpg.forms.title"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    protected void init() {
        Minecraft mc = Minecraft.getInstance();
        PlayerRpgData d = RpgCapabilityHelper.get(mc.player);
        all = FormRegistry.listForms(ClientHooks.seenPlayers, mc.player.getUUID());
        unlockedCount = 0;
        if (d != null) {
            for (FormEntry f : all) {
                if (FormRegistry.unlocked(d, f.req())) unlockedCount++;
            }
        }
        perPage = Math.max(3, (height - 56 - 36) / 22);

        search = new EditBox(font, width / 2 - 110, 28, 220, 18, Component.translatable("screen.ponyrpg.forms.search"));
        search.setHint(Component.translatable("screen.ponyrpg.forms.search"));
        search.setResponder(s -> {
            page = 0;
            applyFilter();
            rebuild();
        });
        addRenderableWidget(search);

        int ny = height - 26;
        prev = addRenderableWidget(Button.builder(Component.literal("<"), b -> { page--; rebuild(); }).bounds(width / 2 - 110, ny, 30, 20).build());
        next = addRenderableWidget(Button.builder(Component.literal(">"), b -> { page++; rebuild(); }).bounds(width / 2 - 76, ny, 30, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("screen.ponyrpg.forms.revert"), b -> {
            Net.sendToServer(new Packets.ChangeForm(""));
            onClose();
        }).bounds(width / 2 - 40, ny, 100, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("screen.ponyrpg.close"), b -> onClose())
                .bounds(width / 2 + 64, ny, 46, 20).build());

        applyFilter();
        rebuild();
    }

    private void applyFilter() {
        filtered.clear();
        String q = search == null ? "" : search.getValue().toLowerCase(Locale.ROOT).trim();
        for (FormEntry f : all) {
            if (q.isEmpty() || f.name().getString().toLowerCase(Locale.ROOT).contains(q)) filtered.add(f);
        }
    }

    private void rebuild() {
        for (Button b : entryButtons) removeWidget(b);
        entryButtons.clear();
        int pages = Math.max(1, (filtered.size() + perPage - 1) / perPage);
        page = Math.max(0, Math.min(page, pages - 1));
        prev.active = page > 0;
        next.active = page < pages - 1;

        Minecraft mc = Minecraft.getInstance();
        PlayerRpgData d = RpgCapabilityHelper.get(mc.player);
        int from = page * perPage;
        for (int i = 0; i < perPage && from + i < filtered.size(); i++) {
            FormEntry f = filtered.get(from + i);
            boolean unlocked = d != null && FormRegistry.unlocked(d, f.req());
            boolean current = d != null && f.id().equals(d.form);
            MutableComponent label = Component.empty();
            if (current) label.append(Component.literal("\u2714 ").withStyle(ChatFormatting.GREEN));
            label.append(f.name().copy().withStyle(unlocked ? ChatFormatting.WHITE : ChatFormatting.DARK_GRAY));
            label.append(Component.literal("  [").withStyle(ChatFormatting.GRAY));
            label.append(f.req().stat().displayName().copy().withStyle(s -> s.withColor(f.req().stat().color)));
            label.append(Component.literal(" " + f.req().level() + "]").withStyle(ChatFormatting.GRAY));
            Button b = Button.builder(label, btn -> {
                Net.sendToServer(new Packets.ChangeForm(f.id()));
                onClose();
            }).bounds(width / 2 - 110, 52 + i * 22, 220, 20).build();
            b.active = unlocked;
            entryButtons.add(addRenderableWidget(b));
        }
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (!search.isFocused() && ClientSetup.KEY_FORMS.matches(keyCode, scanCode)) {
            onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        renderBackground(g);
        g.drawCenteredString(font, title, width / 2, 8, 0xFFFFFF);
        g.drawCenteredString(font, Component.translatable("screen.ponyrpg.forms.count", unlockedCount, all.size()), width / 2, 18, 0xB0B0C8);
        super.render(g, mx, my, pt);
        int pages = Math.max(1, (filtered.size() + perPage - 1) / perPage);
        g.drawString(font, (page + 1) + "/" + pages, width / 2 + 116, height - 20, 0xB0B0C8, false);
    }
}
