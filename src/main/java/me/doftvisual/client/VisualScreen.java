package me.doftvisual.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.client.gui.Click;

public class VisualScreen extends Screen {

    

    public VisualScreen() {
        super(Text.literal("DoftVisual"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);

        int x = width / 2;
        int y = height / 2;

        context.fill(
                x - 150, y - 110,
                x + 150, y + 110,
                0xEE100A1C
        );

        context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("DOFTVISUAL"),
                x, y - 85,
                0xFFB46AFF
        );

        context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("NO FOG: " + (DoftVisual.noFogEnabled ? "ON" : "OFF")),
                x, y - 30,
                DoftVisual.noFogEnabled ? 0xFF55FF99 : 0xFFFF7777
        );

        context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("Click to toggle"),
                x, y + 10,
                0xFFFFFFFF
        );
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();

        int x = width / 2;
        int y = height / 2;

        if (mouseX >= x - 110 && mouseX <= x + 110
                && mouseY >= y - 45 && mouseY <= y + 25) {

            DoftVisual.noFogEnabled = !DoftVisual.noFogEnabled;
            return true;
        }

        return super.mouseClicked(click, doubled);
    }
}
