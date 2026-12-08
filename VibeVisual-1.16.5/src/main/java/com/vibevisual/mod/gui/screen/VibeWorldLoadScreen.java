package com.vibevisual.mod.gui.screen;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.vibevisual.mod.gui.util.RenderUtils;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.text.StringTextComponent;

public class VibeWorldLoadScreen extends Screen {
    private final String statusStage;

    private static final String[] LEFT_HAND = {
        "                        .:-=======:   :--===. ",
        "                     .------------.    -====: ",
        "                 .----------------:    -====- ",
        "       .:-====================:---:    -====- ",
        "   .-==============================:   -====- ",
        " .-=================================:. :====: ",
        ":======================================--====. ",
        ":==========================================:  ",
        " .========================================:   "
    };

    private static final String[] RIGHT_HAND = {
        " .===--:   :=======-:.                        ",
        " :====-    .------------.                     ",
        " -====-    :----------------.                 ",
        " -====-    :---:====================-:.       ",
        " -====-   :==============================-.   ",
        " :====: .::=================================-.",
        " .====--=====================================:",
        "  :==========================================:",
        "   :========================================. "
    };

    public VibeWorldLoadScreen(String statusStage) {
        super(new StringTextComponent("LoadingWorld"));
        this.statusStage = statusStage != null ? statusStage : "Загрузка мира...";
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        fill(matrixStack, 0, 0, this.width, this.height, 0xFF0E0E12);

        String title = "Загрузка территории...";
        drawCenteredString(matrixStack, this.font, title, this.width / 2, (int) (this.height * 0.22f), 0xFFFFFF);

        int centerY = (int) (this.height * 0.38f);
        int leftX = (this.width / 2) - 170;
        int rightX = (this.width / 2) + 20;

        for (int i = 0; i < LEFT_HAND.length; i++) {
            this.font.draw(matrixStack, LEFT_HAND[i], leftX, centerY + (i * 10), 0xDDDDDD);
        }
        for (int i = 0; i < RIGHT_HAND.length; i++) {
            this.font.draw(matrixStack, RIGHT_HAND[i], rightX, centerY + (i * 10), 0xDDDDDD);
        }

        // Pill status at the bottom
        int pillW = 140;
        int pillH = 22;
        int pillX = (this.width - pillW) / 2;
        int pillY = (int) (this.height * 0.78f);

        RenderUtils.drawFastRect(matrixStack, pillX, pillY, pillW, pillH, 0xCC1C1C24);

        long time = System.currentTimeMillis();
        float pulse = (float) (Math.sin(time / 200.0) * 0.5 + 0.5);
        int dotAlpha = (int) (150 + pulse * 105);
        int dotColor = (dotAlpha << 24) | 0x66FF88;

        RenderUtils.drawFastCircle(matrixStack, pillX + 16, pillY + 11, 3.0f, dotColor);
        this.font.draw(matrixStack, this.statusStage, pillX + 26, pillY + 7, 0xEEEEEE);
    }
}
