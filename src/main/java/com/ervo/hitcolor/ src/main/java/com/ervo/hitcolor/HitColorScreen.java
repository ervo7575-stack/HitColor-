
package com.ervo.hitcolor;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.LiteralText;

public class HitColorScreen extends Screen {

    private int selectedCategory = 0;

    private final String[] categories = {
        "General", "Colors", "Effects", "Config"
    };

    private final String[] colorNames = {
        "RED", "PURPLE", "BLUE",
        "GREEN", "YELLOW", "WHITE"
    };

    private final int[] colors = {
        0xFF3030, 0xA855F7, 0x318AFF,
        0x23D5AB, 0xFFD43B, 0xFFFFFF
    };

    public HitColorScreen() {
        super(new LiteralText("HitColor"));
    }

    @Override
    public void render(MatrixStack matrices, int mouseX,
                       int mouseY, float delta) {

        renderBackground(matrices);

        int x = (width - 360) / 2;
        int y = (height - 230) / 2;

        fill(matrices, x, y, x + 360, y + 230, 0xF0101016);
        fill(matrices, x, y, x + 360, y + 27, 0xFF17171F);
        fill(matrices, x, y, x + 360, y + 2, 0xFFFF4D9D);

        textRenderer.drawWithShadow(
            matrices, "HitColor", x + 12, y + 9, 0xFFFFFFFF
        );

        textRenderer.drawWithShadow(
            matrices, "x_x", x + 325, y + 9, 0xFFFF4D9D
        );

        fill(matrices, x + 5, y + 32, x + 112, y + 225, 0xFF14141B);

        for (int i = 0; i < categories.length; i++) {
            int cy = y + 42 + i * 31;

            if (selectedCategory == i) {
                fill(matrices, x + 7, cy - 5,
                     x + 110, cy + 19, 0xFF29202E);

                fill(matrices, x + 7, cy - 5,
                     x + 10, cy + 19, 0xFFFF4D9D);
            }

            textRenderer.drawWithShadow(
                matrices, categories[i],
                x + 19, cy + 2,
                selectedCategory == i ? 0xFFFF80B5 : 0xFFAAAAAA
            );
        }

        int cx = x + 127;
        int cy = y + 43;

        if (selectedCategory == 0) {
            textRenderer.drawWithShadow(
                matrices, "GENERAL SETTINGS",
                cx, cy, 0xFFFF80B5
            );

            drawToggle(matrices, cx, cy + 35,
                "HitColor", HitColorClient.enabled);

            textRenderer.drawWithShadow(
                matrices, "Right Shift: Open Menu",
                cx, cy + 75, 0xFF999999
            );
        }

        if (selectedCategory == 1) {
            textRenderer.drawWithShadow(
                matrices, "SELECT HIT COLOR",
                cx, cy, 0xFFFF80B5
            );

            for (int i = 0; i < colors.length; i++) {
                int bx = cx + (i % 3) * 68;
                int by = cy + 35 + (i / 3) * 65;

                if (HitColorClient.hitColor == colors[i]) {
                    fill(matrices, bx - 3, by - 3,
                         bx + 56, by + 42, 0xFFFF4D9D);
                }

                fill(matrices, bx, by,
                     bx + 50, by + 36, 0xFF25252D);

                fill(matrices, bx + 4, by + 4,
                     bx + 46, by + 19, 0xFF000000 | colors[i]);

                textRenderer.drawWithShadow(
                    matrices, colorNames[i],
                    bx + 3, by + 24, 0xFFFFFFFF
                );
            }
        }

        if (selectedCategory == 2) {
            textRenderer.drawWithShadow(
                matrices, "HIT EFFECTS",
                cx, cy, 0xFFFF80B5
            );

            textRenderer.drawWithShadow(
                matrices, "Selected color is used on hit",
                cx, cy + 35, 0xFFBBBBBB
            );
        }

        if (selectedCategory == 3) {
            textRenderer.drawWithShadow(
                matrices, "CONFIGURATION",
                cx, cy, 0xFFFF80B5
            );

            textRenderer.drawWithShadow(
                matrices, "HitColor Client",
                cx, cy + 35, 0xFFBBBBBB
            );

            textRenderer.drawWithShadow(
                matrices, "Version 1.0.0",
                cx, cy + 55, 0xFF888888
            );
        }

        super.render(matrices, mouseX, mouseY, delta);
    }

    private void drawToggle(
        MatrixStack matrices, int x, int y,
        String name, boolean enabled
    ) {
        fill(matrices, x, y, x + 12, y + 12,
             enabled ? 0xFFFF4D9D : 0xFF555555);

        textRenderer.drawWithShadow(
            matrices, name, x + 22, y + 2, 0xFFFFFFFF
        );

        textRenderer.drawWithShadow(
            matrices, enabled ? "ON" : "OFF",
            x + 180, y + 2,
            enabled ? 0xFFFF80B5 : 0xFF888888
        );
    }

    @Override
    public boolean mouseClicked(
        double mouseX, double mouseY, int button
    ) {
        if (button != 0) {
            return super.mouseClicked(mouseX, mouseY, button);
        }

        int x = (width - 360) / 2;
        int y = (height - 230) / 2;

        for (int i = 0; i < categories.length; i++) {
            int cy = y + 37 + i * 31;

            if (mouseX >= x + 7 && mouseX <= x + 112
                && mouseY >= cy && mouseY <= cy + 24) {
                selectedCategory = i;
                return true;
            }
        }

        if (selectedCategory == 0) {
            int cx = x + 127;
            int cy = y + 43 + 35;

            if (mouseX >= cx && mouseX <= cx + 220
                && mouseY >= cy && mouseY <= cy + 22) {
                HitColorClient.enabled = !HitColorClient.enabled;
                return true;
            }
        }

        if (selectedCategory == 1) {
            int cx = x + 127;
            int cy = y + 43;

            for (int i = 0; i < colors.length; i++) {
                int bx = cx + (i % 3) * 68;
                int by = cy + 35 + (i / 3) * 65;

                if (mouseX >= bx - 3 && mouseX <= bx + 56
                    && mouseY >= by - 3 && mouseY <= by + 42) {
                    HitColorClient.hitColor = colors[i];
                    return true;
                }
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }
}
