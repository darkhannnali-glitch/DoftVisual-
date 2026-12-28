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

        int centerX = width / 2;
        int centerY = height / 2;

        context.fill(
            centerX - 140, centerY - 110,
            centerX + 140, centerY + 110,
            0xEE100A1C
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("DOFTVISUAL"),
            centerX,
            centerY - 85,
            0xFFB46AFF
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("Visual Settings"),
            centerX,
            centerY - 55,
            0xFFFFFFFF
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            Text.literal("Menu is under development"),
            centerX,
            centerY + 10,
            0xFFAAAAAA
        );
    }
}
