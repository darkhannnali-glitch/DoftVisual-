package me.doftvisual.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class VisualScreen extends Screen {

    public VisualScreen() {
        super(Text.literal("DoftVisual"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        int x = width / 2;
        int y = height / 2;

        context.fill(x - 150, y - 100, x + 150, y + 100, 0xEE100A1C);

        context.drawCenteredTextWithShadow(
                textRenderer, Text.literal("DOFTVISUAL"),
                x, y - 70, 0xFFB46AFF
        );

        context.drawCenteredTextWithShadow(
                textRenderer, Text.literal("VISUAL MENU"),
                x, y - 35, 0xFFFFFFFF
        );

        context.drawCenteredTextWithShadow(
                textRenderer, Text.literal("Coming soon..."),
                x, y + 10, 0xFFAAAAAA
        );
    }
}
