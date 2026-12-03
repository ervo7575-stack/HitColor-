
package com.ervo.hitcolor;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.text.LiteralText;

public class HitColorScreen extends Screen {

    public HitColorScreen() {
        super(new LiteralText("HITCOLOR"));
    }

    @Override
    protected void init() {
        int center = width / 2;

        addDrawableChild(new ButtonWidget(
            center - 100, height / 2 - 65,
            200, 25,
            new LiteralText("HitColor: " +
                (HitColorClient.enabled ? "ON" : "OFF")),
            button -> {
                HitColorClient.enabled = !HitColorClient.enabled;
                button.setMessage(new LiteralText(
                    "HitColor: " +
                    (HitColorClient.enabled ? "ON" : "OFF")
                ));
            }
        ));

        int[] colors = {
            0xFF3030, 0xA855F7,
            0x318AFF, 0x23D5AB,
            0xFFD43B, 0xFFFFFF
        };

        String[] names = {
            "RED", "PURPLE", "BLUE",
            "GREEN", "YELLOW", "WHITE"
        };

        for (int i = 0; i < colors.length; i++) {
            final int color = colors[i];

            addDrawableChild(new ButtonWidget(
                center - 100 + (i % 3) * 68,
                height / 2 - 20 + (i / 3) * 35,
                64, 25,
                new LiteralText(names[i]),
                button -> HitColorClient.hitColor = color
            ));
        }

        addDrawableChild(new ButtonWidget(
            center - 100, height / 2 + 65,
            200, 25,
            new LiteralText("CLOSE"),
            button -> close()
        ));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX,
                       int mouseY, float delta) {

        renderBackground(matrices);

        drawCenteredText(
            matrices, textRenderer,
            "HITCOLOR CLIENT",
            width / 2, height / 2 - 105,
            0xC5A3FF
        );

        super.render(matrices, mouseX, mouseY, delta);
    }
}
