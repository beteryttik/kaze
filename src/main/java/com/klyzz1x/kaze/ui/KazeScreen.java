package com.klyzz1x.kaze.ui;

import com.klyzz1x.kaze.KazeClient;
import com.klyzz1x.kaze.core.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

/** Главное меню Kaze Client в стиле Phaze:
 *  тёмная панель по центру, табы MODS/SETTINGS/COSMETICS/CONFIGS,
 *  карточки модулей с ENABLED/DISABLED, фильтры и поиск.
 *  Никаких ванильных виджетов — всё рисуется вручную. */
public class KazeScreen extends Screen {
    private static final int ACCENT = 0xFF3EE6E6;      // циан из фона меню
    private static final int PANEL = 0xF0101010;
    private static final int CARD = 0xFF1E1E1E;
    private static final int CARD_HOVER = 0xFF262626;
    private static final int GREEN = 0xFF22AA55;
    private static final int RED = 0xFFAA2244;
    private static final int TEXT = 0xFFEAEAEA;
    private static final int MUTED = 0xFF888888;
    private static final int BORDER = 0xFF2E3A44;

    private static final String[] TABS = {"MODS", "SETTINGS", "COSMETICS", "CONFIGS"};
    private static final String[] FILTERS = {"ALL", "HUD", "UTILITY", "OTHER"};

    private int tab = 0, filter = 0;
    private String search = "";
    private float openAnim = 0f;    // анимация открытия 0..1
    private float tabAnim = 1f;     // анимация смены таба
    private float scroll = 0f;
    private int cardIndex = -1;     // ховер-карточка

    public KazeScreen() { super(Text.literal("Kaze Client")); }

    @Override
    public boolean shouldPause() { return false; }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        var client = MinecraftClient.getInstance();
        int sw = ctx.getScaledWindowWidth(), sh = ctx.getScaledWindowHeight();

        // затемнение фона
        ctx.fill(0, 0, sw, sh, 0x88000000);

        // анимации открытия и смены таба
        openAnim = Math.min(1f, openAnim + delta * 5f);
        float ease = 1f - (1f - openAnim) * (1f - openAnim); // ease-out
        tabAnim = Math.min(1f, tabAnim + delta * 6f);

        int pw = 480, ph = 300;
        int px = (sw - pw) / 2, py = (sh - ph) / 2;
        // лёгкий "приезд" панели: смещение по Y + масштаб через смещение краёв
        int off = (int) ((1f - ease) * 14);
        int cx = px + pw / 2, cy = py + ph / 2;
        pw = (int) (pw * (0.94 + 0.06 * ease));
        ph = (int) (ph * (0.94 + 0.06 * ease));
        px = cx - pw / 2; py = cy - ph / 2 - off;

        // панель с "тенью"
        ctx.fill(px + 4, py + 6, px + pw + 4, py + ph + 6, 0x44000000);
        fillRounded(ctx, px, py, pw, ph, PANEL);

        // табы
        int tw = 90, gap = 8;
        int tx = px + (pw - (TABS.length * (tw + gap) - gap)) / 2, ty = py + 14;
        for (int i = 0; i < TABS.length; i++) {
            boolean active = i == tab;
            int c = active ? CARD_HOVER : CARD;
            int bc = active ? ACCENT : BORDER;
            fillRounded(ctx, tx + i * (tw + gap), ty, tw, 24, c);
            // рамка активного таба
            drawBorder(ctx, tx + i * (tw + gap), ty, tw, 24, bc);
            int w = client.textRenderer.getWidth(TABS[i]);
            ctx.drawTextWithShadow(client.textRenderer, TABS[i],
                tx + i * (tw + gap) + (tw - w) / 2, ty + 8, active ? ACCENT : MUTED);
        }

        int cy2 = ty + 40;
        if (tab == 0) renderMods(ctx, client, px, py, pw, ph, cy2, mouseX, mouseY, delta);
        else if (tab == 2) renderCosmetics(ctx, client, px, py, pw, ph, cy2, mouseX, mouseY);
        else renderPlaceholder(ctx, client, px, py, pw, ph, cy2, tab == 1 ? "SETTINGS" : "CONFIGS");

        // подпись клиента
        String brand = "Kaze Client 1.21.11";
        ctx.drawTextWithShadow(client.textRenderer, brand, px + 8, py + ph - 14, ACCENT);
    }

    // ---------- вкладка MODS ----------
    private void renderMods(DrawContext ctx, MinecraftClient client,
                            int px, int py, int pw, int ph, int top, int mx, int my, float delta) {
        // сайдбар
        fillRounded(ctx, px + 10, top, 110, ph - 60, 0xFF181818);
        fillRounded(ctx, px + 16, top + 6, 98, 18, 0xFF202020);
        ctx.drawTextWithShadow(client.textRenderer, "default", px + 24, top + 10, TEXT);
        fillRounded(ctx, px + 16, py + ph - 52, 98, 16, 0xFF202020);
        ctx.drawTextWithShadow(client.textRenderer, "NEW CONFIG", px + 40, py + ph - 48, MUTED);
        fillRounded(ctx, px + 16, py + ph - 32, 98, 16, ACCENT);
        ctx.drawTextWithShadow(client.textRenderer, "EDIT HUD", px + 44, py + ph - 28, 0xFF101010);

        // фильтры
        int fx = px + 132;
        for (int i = 0; i < FILTERS.length; i++) {
            boolean active = i == filter;
            fillRounded(ctx, fx, top, 52, 18, active ? 0xFF2A3A46 : CARD);
            drawBorder(ctx, fx, top, 52, 18, active ? ACCENT : BORDER);
            int w = client.textRenderer.getWidth(FILTERS[i]);
            ctx.drawTextWithShadow(client.textRenderer, FILTERS[i], fx + (52 - w) / 2, top + 5, active ? ACCENT : MUTED);
            fx += 60;
        }

        // поиск
        int sw2 = pw - (fx - px) - 14;
        fillRounded(ctx, fx, top, sw2, 18, 0xFF181818);
        drawBorder(ctx, fx, top, sw2, 18, search.isEmpty() ? BORDER : ACCENT);
        String shown = search.isEmpty() ? "Search" : search + "_";
        ctx.drawTextWithShadow(client.textRenderer, shown, fx + 8, top + 5, search.isEmpty() ? MUTED : TEXT);

        // сетка карточек
        List<Module> list = new ArrayList<>();
        for (Module m : KazeClient.modules.all) {
            if (m.category.name().equalsIgnoreCase(FILTERS[filter]) || filter == 0) {
                if (search.isEmpty() || m.name.toLowerCase().contains(search.toLowerCase())) list.add(m);
            }
        }

        int cardsX = px + 132, cardsY = top + 26;
        int areaW = px + pw - cardsX - 10;
        int cardW = (areaW - 16) / 3, cardH = 72;
        int perRow = 3;

        cardIndex = -1;
        int idx = 0;
        for (int row = 0; ; row++) {
            for (int col = 0; col < perRow; col++, idx++) {
                if (idx >= list.size()) return;
                int cx2 = cardsX + col * (cardW + 8);
                int cy3 = cardsY + row * (cardH + 8);
                if (cy3 > py + ph - 30) return; // прокрутка — TODO (колёсико мыши)
                Module m = list.get(idx);
                boolean hover = mx >= cx2 && mx <= cx2 + cardW && my >= cy3 && my <= cy3 + cardH;
                if (hover) cardIndex = idx;
                fillRounded(ctx, cx2, cy3, cardW, cardH, hover ? CARD_HOVER : CARD);
                drawBorder(ctx, cx2, cy3, cardW, cardH, m.enabled ? ACCENT : BORDER);
                // иконка-заглушка: маленький квадрат + имя
                ctx.fill(cx2 + cardW / 2 - 6, cy3 + 8, cx2 + cardW / 2 + 6, cy3 + 20, m.enabled ? ACCENT : MUTED);
                int w2 = client.textRenderer.getWidth(m.name);
                if (w2 > cardW - 8) {
                    ctx.drawTextWithShadow(client.textRenderer, m.name.substring(0, Math.max(1, (cardW - 10) / 6)) + "…",
                        cx2 + 4, cy3 + 26, TEXT);
                } else {
                    ctx.drawTextWithShadow(client.textRenderer, m.name, cx2 + (cardW - w2) / 2, cy3 + 26, TEXT);
                }
                // полоса OPTIONS
                fillRounded(ctx, cx2 + 4, cy3 + 40, cardW - 8, 12, 0xFF161616);
                ctx.drawTextWithShadow(client.textRenderer, "OPTIONS" + (m.isImplemented() ? "" : " (TODO)"),
                    cx2 + 8, cy3 + 43, MUTED);
                // статус
                fillRounded(ctx, cx2 + 4, cy3 + 55, cardW - 8, 13, m.enabled ? GREEN : RED);
                String st = m.enabled ? "ENABLED" : "DISABLED";
                int w3 = client.textRenderer.getWidth(st);
                ctx.drawTextWithShadow(client.textRenderer, st, cx2 + (cardW - w3) / 2, cy3 + 58, 0xFFFFFFFF);
            }
        }
    }

    // ---------- вкладка COSMETICS ----------
    private void renderCosmetics(DrawContext ctx, MinecraftClient client,
                                 int px, int py, int pw, int ph, int top, int mx, int my) {
        fillRounded(ctx, px + 10, top, pw - 20, ph - 60, 0xFF181818);
        ctx.drawTextWithShadow(client.textRenderer, "COSMETICS", px + 18, top + 8, TEXT);
        ctx.drawTextWithShadow(client.textRenderer, "34 косметики: крылья, плащи, шляпы, петы, орбиты",
            px + 18, top + 20, MUTED);
        var cos = KazeClient.cosmetics.all;
        int i = 0;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 3; col++, i++) {
                if (i >= cos.size()) break;
                int cx2 = px + 20 + col * 118, cy3 = top + 34 + row * 40;
                var c = cos.get(i);
                boolean hover = mx >= cx2 && mx <= cx2 + 110 && my >= cy3 && my <= cy3 + 34;
                fillRounded(ctx, cx2, cy3, 110, 34, hover ? CARD_HOVER : CARD);
                drawBorder(ctx, cx2, cy3, 110, 34, c.equipped ? ACCENT : BORDER);
                ctx.drawTextWithShadow(client.textRenderer, c.name, cx2 + 6, cy3 + 6, TEXT);
                if (c.equipped) ctx.drawTextWithShadow(client.textRenderer, "EQUIPPED", cx2 + 6, cy3 + 20, ACCENT);
                else ctx.drawTextWithShadow(client.textRenderer, c.type, cx2 + 6, cy3 + 20, MUTED);
            }
        }
    }

    private void renderPlaceholder(DrawContext ctx, MinecraftClient client,
                                   int px, int py, int pw, int ph, int top, String label) {
        fillRounded(ctx, px + 10, top, pw - 20, ph - 60, 0xFF181818);
        int w = client.textRenderer.getWidth(label);
        ctx.drawTextWithShadow(client.textRenderer, label, px + (pw - w) / 2, top + 30, ACCENT);
        ctx.drawTextWithShadow(client.textRenderer, "раздел готовится — структура уже в проекте",
            px + 30, top + 48, MUTED);
    }

    // ---------- ввод ----------
    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        var client = MinecraftClient.getInstance();
        int sw = client.getWindow().getScaledWidth(), sh = client.getWindow().getScaledHeight();
        int pw = 480, ph = 300;
        int px = (sw - pw) / 2, py = (sh - ph) / 2;

        // табы
        int tw = 90, gap = 8;
        int tx = px + (pw - (TABS.length * (tw + gap) - gap)) / 2, ty = py + 14;
        for (int i = 0; i < TABS.length; i++) {
            if (mx >= tx + i * (tw + gap) && mx <= tx + i * (tw + gap) + tw && my >= ty && my <= ty + 24) {
                if (tab != i) { tab = i; tabAnim = 0f; }
                return true;
            }
        }
        // карточки — клик переключает модуль
        if (tab == 0 && cardIndex >= 0) {
            List<Module> list = new ArrayList<>();
            for (Module m : KazeClient.modules.all) {
                if (m.category.name().equalsIgnoreCase(FILTERS[filter]) || filter == 0) {
                    if (search.isEmpty() || m.name.toLowerCase().contains(search.toLowerCase())) list.add(m);
                }
            }
            if (cardIndex < list.size()) {
                Module m = list.get(cardIndex);
                m.toggle();
                KazeClient.config.save();
                return true;
            }
        }
        // косметика
        if (tab == 2) {
            var cos = KazeClient.cosmetics.all;
            int i = 0;
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 3; col++, i++) {
                    if (i >= cos.size()) break;
                    int cx2 = px + 20 + col * 118, cy3 = py + 54 + row * 40;
                    if (mx >= cx2 && mx <= cx2 + 110 && my >= cy3 && my <= cy3 + 34) {
                        var c = cos.get(i);
                        c.equipped = !c.equipped;
                        KazeClient.config.save();
                        return true;
                    }
                }
            }
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (tab == 0) { search += chr; return true; }
        return super.charTyped(chr, modifiers);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE) { close(); return true; }
        if (tab == 0 && keyCode == org.lwjgl.glfw.GLFW.GLFW_KEY_BACKSPACE && !search.isEmpty()) {
            search = search.substring(0, search.length() - 1);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    // ---------- хелперы отрисовки ----------
    private void fillRounded(DrawContext ctx, int x, int y, int w, int h, int color) {
        int r = 4;
        ctx.fill(x + r, y, x + w - r, y + h, color);
        ctx.fill(x, y + r, x + r, y + h - r, color);
        ctx.fill(x + w - r, y + r, x + w, y + h - r, color);
    }

    private void drawBorder(DrawContext ctx, int x, int y, int w, int h, int color) {
        int r = 4;
        ctx.fill(x + r, y, x + w - r, y + 1, color);
        ctx.fill(x + r, y + h - 1, x + w - r, y + h, color);
        ctx.fill(x, y + r, x + 1, y + h - r, color);
        ctx.fill(x + w - 1, y + r, x + w, y + h - r, color);
    }
}
