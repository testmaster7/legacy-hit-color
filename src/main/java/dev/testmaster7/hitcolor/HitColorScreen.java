package dev.testmaster7.hitcolor;

import java.awt.Color;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class HitColorScreen extends Screen {
    private static final int TEXT = 0xFFE2CCFF;
    private static final int ACCENT = 0xFFBC99FF;
    private static final int LINE = 0x808F8DA3;
    private final Settings settings = Settings.INSTANCE;
    private int left, top, panelWidth, panelHeight, squareX, squareY, side, hueX, controlsX, hexWidth;
    private float hue, saturation, brightness;
    private EditBox hex;
    private OpacitySlider opacity;
    private boolean updatingHex;
    private enum Drag { NONE, SQUARE, HUE }
    private Drag drag = Drag.NONE;

    public HitColorScreen() {
        super(Component.literal(net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.816ccc56", "Hit Color")));
    }

    @Override
    protected void init() {
        drag = Drag.NONE;
        panelWidth = Math.min(392, width - 8);
        side = Math.max(32, Math.min(152, Math.min(panelWidth - 165, height - 77)));
        panelHeight = Math.max(157, side + 62);
        top = (height - panelHeight) / 2;
        left = (width - panelWidth) / 2;
        squareX = left + (panelWidth - side - 18) / 2;
        squareY = top + 43;
        hueX = squareX + side + 5;
        controlsX = hueX + 18 + Math.max(2, (panelWidth - side - 165) / 5);
        hexWidth = Math.min(68, left + panelWidth - 5 - controlsX);
        int profileX = left + 61;
        int rowWidth = panelWidth - 67;
        for (int index = 0; index < 7; index++) {
            int id = index;
            int start = profileX + rowWidth * index / 7;
            int end = profileX + rowWidth * (index + 1) / 7;
            addRenderableWidget(new Tile(start, top + 16, end - start, 15, Integer.toString(index + 1),
                    button -> {
                        settings.profile = id;
                        syncFromProfile();
                        settings.save();
                    }, () -> settings.profile == id, true, false));
        }
        int targetX = left + (squareX - left - 60) / 2;
        int firstY = controlsY() + 17;
        for (Settings.Target target : Settings.Target.values()) {
            String label = switch (target) {
                case PLAYER -> net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.8ea38701", "Player");
                case ARMOR -> net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.3c9711f", "Armor");
                case BOTH -> net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.1fafa1", "Both");
            };
            addRenderableWidget(new Tile(targetX, firstY, 60, 16, label, button -> {
                settings.target = target;
                settings.save();
            }, () -> settings.target == target, false, false));
            firstY += 20;
        }
        addRenderableWidget(new Tile(controlsX, controlsY() + 17, Math.min(55, hexWidth), 16,
                settings.enabled ? net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.9df", "ON") : net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.1314f", "OFF"), button -> {
                    settings.enabled = !settings.enabled;
                    button.setMessage(Component.literal(settings.enabled ? net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.9df", "ON") : net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.1314f", "OFF")));
                    settings.save();
                }, () -> settings.enabled, false, true));
        hex = new EditBox(font, controlsX + 4, controlsY() + 63, hexWidth - 8, 12, Component.literal(net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.b743f5fe", "Hex color")));
        hex.setBordered(false);
        hex.setTextColor(TEXT);
        hex.setMaxLength(7);
        hex.setFilter(value -> value.matches("#?[0-9a-fA-F]{0,6}"));
        hex.setResponder(value -> {
            String digits = value.startsWith("#") ? value.substring(1) : value;
            if (!updatingHex && digits.length() == 6) {
                settings.setRgb(Integer.parseInt(digits, 16));
                readColor();
                settings.save();
            }
        });
        addRenderableWidget(hex);
        opacity = addRenderableWidget(new OpacitySlider(controlsX, controlsY() + 95, hexWidth));
        syncFromProfile();
    }

    private int controlsY() {
        return squareY + Math.max(0, (side - 110) / 2);
    }

    private void readColor() {
        int rgb = settings.rgb();
        float[] hsv = Color.RGBtoHSB((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255, null);
        if (hsv[1] > 0) hue = hsv[0];
        saturation = hsv[1];
        brightness = hsv[2];
    }

    private void syncFromProfile() {
        readColor();
        updateHex();
        opacity.syncFromProfile();
    }

    private void updateHex() {
        updatingHex = true;
        hex.setValue(String.format(Locale.ROOT, "#%06X", settings.rgb() & 0xFFFFFF));
        updatingHex = false;
    }

    @Override
    public void renderBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // The current world remains visible through the panel.
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(left, top, left + panelWidth, top + panelHeight, 0x4021242E);
        g.renderOutline(left, top, panelWidth, panelHeight, 0x487F8094);
        g.drawCenteredString(font, title, width / 2, top + 3, TEXT);
        g.drawString(font, net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.c81d100a", "Profiles"), left + 8, top + 20, TEXT);
        g.drawCenteredString(font, net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.94e35db1", "Target"), left + (squareX - left) / 2, controlsY(), TEXT);
        g.drawString(font, net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.816ccc56", "Hit Color"), controlsX + 2, controlsY(), TEXT);
        g.drawString(font, "Hex", controlsX + 2, controlsY() + 48, TEXT);
        g.drawString(font, net.minecraft.locale.Language.getInstance().getOrDefault("legacy_hit_color.ui.17b08feb", "Opacity"), controlsX + 2, controlsY() + 83, TEXT);
        g.fill(controlsX, controlsY() + 59, controlsX + hexWidth, controlsY() + 76, 0x5521262C);
        g.renderOutline(controlsX, controlsY() + 59, hexWidth, 17, hex.isFocused() ? ACCENT : LINE);
        for (int x = 0; x < side; x++) {
            int color = Color.HSBtoRGB(hue, x / (float) (side - 1), 1);
            g.fillGradient(squareX + x, squareY, squareX + x + 1, squareY + side, color, 0xFF000000);
        }
        for (int y = 0; y < side; y++) {
            g.fill(hueX, squareY + y, hueX + 11, squareY + y + 1,
                    Color.HSBtoRGB(y / (float) (side - 1), 1, 1));
        }
        g.renderOutline(squareX - 1, squareY - 1, side + 2, side + 2, LINE);
        g.renderOutline(hueX - 1, squareY - 1, 13, side + 2, LINE);
        int x = squareX + Math.round(saturation * (side - 1));
        int y = squareY + Math.round((1 - brightness) * (side - 1));
        g.renderOutline(x - 3, y - 3, 7, 7, 0xFF292331);
        g.renderOutline(x - 2, y - 2, 5, 5, 0xFFF7EBFF);
        int marker = squareY + Math.round(hue * (side - 1));
        g.fill(hueX - 2, marker - 1, hueX + 13, marker + 2, 0xFF322D39);
        g.fill(hueX - 1, marker, hueX + 12, marker + 1, TEXT);
        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0 && event.y() >= squareY && event.y() < squareY + side) {
            if (event.x() >= squareX && event.x() < squareX + side) drag = Drag.SQUARE;
            else if (event.x() >= hueX && event.x() < hueX + 11) drag = Drag.HUE;
            if (drag != Drag.NONE) {
                setFocused(null);
                sample(event);
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double deltaX, double deltaY) {
        if (drag == Drag.NONE || event.button() != 0) return super.mouseDragged(event, deltaX, deltaY);
        sample(event);
        return true;
    }

    private void sample(MouseButtonEvent event) {
        float vertical = Math.clamp((float) (event.y() - squareY) / (side - 1), 0f, 1f);
        if (drag == Drag.HUE) hue = vertical;
        else {
            saturation = Math.clamp((float) (event.x() - squareX) / (side - 1), 0f, 1f);
            brightness = 1 - vertical;
        }
        settings.setRgb(Color.HSBtoRGB(hue, saturation, brightness) & 0xFFFFFF);
        updateHex();
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (drag == Drag.NONE || event.button() != 0) return super.mouseReleased(event);
        drag = Drag.NONE;
        settings.save();
        return true;
    }

    @Override
    public void removed() {
        settings.save();
        super.removed();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private final class OpacitySlider extends AbstractSliderButton {
        OpacitySlider(int x, int y, int width) {
            super(x, y, width, 14, Component.empty(), 0);
        }

        void syncFromProfile() {
            value = settings.opacity() / 100.0;
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            setMessage(Component.literal(settings.opacity() + "%"));
        }

        @Override
        protected void applyValue() {
            settings.setOpacity((int) Math.round(value * 100));
            updateMessage();
        }

        @Override
        public void onRelease(MouseButtonEvent event) {
            super.onRelease(event);
            settings.save();
        }

        @Override
        public void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
            int x = getX(), y = getY(), width = getWidth();
            g.fill(x, y, x + width, y + 14, 0x6321262C);
            g.renderOutline(x, y, width, 14, isHoveredOrFocused() ? ACCENT : LINE);
            int fill = (int) Math.round((width - 2) * value);
            g.fill(x + 1, y + 1, x + 1 + fill, y + 13, 0x625C437D);
            int handle = x + 2 + (int) Math.round((width - 5) * value);
            g.fill(handle, y + 10, handle + 1, y + 13, ACCENT);
            g.drawCenteredString(font, getMessage(), x + width / 2, y + 2, TEXT);
        }
    }

    private final class Tile extends Button {
        private final BooleanSupplier selected;
        private final boolean underline;
        private final boolean toggle;

        Tile(int x, int y, int width, int height, String label, OnPress action,
             BooleanSupplier selected, boolean underline, boolean toggle) {
            super(x, y, width, height, Component.literal(label), action, DEFAULT_NARRATION);
            this.selected = selected;
            this.underline = underline;
            this.toggle = toggle;
        }

        @Override
        protected void renderContents(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
            int x = getX(), y = getY(), w = getWidth(), h = getHeight();
            boolean activeChoice = selected.getAsBoolean();
            g.fill(x, y, x + w, y + h, isHoveredOrFocused() ? 0x80564B66 : 0x51252A30);
            g.renderOutline(x, y, w, h, isHoveredOrFocused() || (activeChoice && !underline && !toggle) ? ACCENT : LINE);
            if (underline && activeChoice) g.fill(x + 4, y + h - 3, x + w - 4, y + h - 2, ACCENT);
            if (toggle) {
                g.drawString(font, getMessage(), x + 4, y + 4, TEXT);
                int track = x + w - 25;
                g.fill(track, y + 5, track + 20, y + 11, activeChoice ? 0xFFA587E5 : 0xFF64606A);
                int knob = activeChoice ? track + 13 : track;
                g.fill(knob, y + 4, knob + 7, y + 12, TEXT);
            } else {
                g.drawCenteredString(font, getMessage(), x + w / 2, y + (h - 8) / 2, TEXT);
            }
        }
    }
}
