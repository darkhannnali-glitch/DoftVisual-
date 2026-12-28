
package me.doftvisual.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;

public class VisualScreen extends Screen {

    private int selectedTab = 0;

    public VisualScreen() {
        super(Text.literal("By Alarijus"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        int x = width / 2 - 210;
        int y = height / 2 - 125;

        // Main background
        context.fill(x, y, x + 420, y + 250, 0xEE17171B);

        // Header
        context.fill(x, y, x + 420, y + 35, 0xFF202024);

        context.drawTextWithShadow(
                textRenderer,
                Text.literal("By Alarijus"),
                x + 14, y + 13,
                0xFFEDEBF2
        );

        context.drawTextWithShadow(
                textRenderer,
                Text.literal("1.21.11"),
                x + 365, y + 13,
                0xFF9B82B8
        );

        // Sidebar
        context.fill(x, y + 35, x + 110, y + 250, 0xFF1C1C21);

        String[] tabs = {
                "Visuals",
                "HUD",
                "Animations",
                "Settings"
        };

        for (int i = 0; i < tabs.length; i++) {
            int tabY = y + 50 + i * 35;

            if (selectedTab == i) {
                context.fill(
                        x + 7, tabY - 5,
                        x + 103, tabY + 20,
                        0xFF493653
                );
            }

            context.drawTextWithShadow(
                    textRenderer,
                    Text.literal(tabs[i]),
                    x + 17, tabY + 3,
                    selectedTab == i ? 0xFFFFFFFF : 0xFFAAA6B0
            );
        }

        // Main content
        context.drawTextWithShadow(
                textRenderer,
                Text.literal(tabs[selectedTab]),
                x + 130, y + 53,
                0xFFF4F0F8
        );

        if (selectedTab == 0) {
            context.fill(
                    x + 125, y + 80,
                    x + 405, y + 120,
                    0xFF29282D
            );

            context.drawTextWithShadow(
                    textRenderer,
                    Text.literal("No Fog"),
                    x + 140, y + 95,
                    0xFFFFFFFF
            );

            context.fill(
                    x + 350, y + 88,
                    x + 390, y + 112,
                    DoftVisual.noFogEnabled ? 0xFF7954A6 : 0xFF444149
            );

            context.drawCenteredTextWithShadow(
                    textRenderer,
                    Text.literal(DoftVisual.noFogEnabled ? "ON" : "OFF"),
                    x + 370, y + 96,
                    0xFFFFFFFF
            );
        }

        // Footer
        context.drawTextWithShadow(
                textRenderer,
                Text.literal("By Alarijus | Fabric"),
                x + 130, y + 225,
                0xFF77727F
        );
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();

        int x = width / 2 - 210;
        int y = height / 2 - 125;

        // Sidebar clicks
        for (int i = 0; i < 4; i++) {
            int tabY = y + 45 + i * 35;

            if (mouseX >= x + 7 && mouseX <= x + 103
                    && mouseY >= tabY && mouseY <= tabY + 30) {
                selectedTab = i;
                return true;
            }
        }

        // No Fog toggle
        if (selectedTab == 0
                && mouseX >= x + 125 && mouseX <= x + 405
                && mouseY >= y + 80 && mouseY <= y + 120) {

            DoftVisual.noFogEnabled = !DoftVisual.noFogEnabled;
            return true;
        }

        return super.mouseClicked(click, doubled);
    }
}
