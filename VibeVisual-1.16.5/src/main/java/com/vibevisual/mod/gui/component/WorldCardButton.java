package com.vibevisual.mod.gui.component;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.vibevisual.mod.gui.util.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.storage.WorldSummary;

public class WorldCardButton extends Button {
    private final WorldSummary summary;
    private final boolean isAddCard;

    public WorldCardButton(int x, int y, int width, int height, WorldSummary summary, boolean isAddCard, IPressable onPress) {
        super(x, y, width, height, StringTextComponent.EMPTY, onPress);
        this.summary = summary;
        this.isAddCard = isAddCard;
    }

    @Override
    public void renderButton(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        boolean hovered = isHovered();
        int bg = hovered ? 0x651E1E28 : 0x401E1E28;
        int border = hovered ? 0xAAFFFFFF : 0x60FFFFFF;

        RenderUtils.drawFastRect(matrixStack, this.x - 1, this.y - 1, this.width + 2, this.height + 2, border);
        RenderUtils.drawFastRect(matrixStack, this.x, this.y, this.width, this.height, bg);

        Minecraft mc = Minecraft.getInstance();

        if (isAddCard) {
            int plusY = (int) (this.y + this.height / 2.0f - 16);
            mc.font.drawShadow(matrixStack, "+", this.x + this.width / 2.0f - mc.font.width("+") / 2.0f, plusY, 0xFFFFFF);
            String title = "Создать";
            mc.font.drawShadow(matrixStack, title, this.x + this.width / 2.0f - mc.font.width(title) / 2.0f, this.y + this.height - 22, 0xEEEEEE);
        } else {
            RenderUtils.drawFastRect(matrixStack, this.x + 6, this.y + 6, this.width - 12, this.height - 36, 0x55222233);

            String worldName = summary != null ? summary.getLevelName() : "Мир";
            if (worldName.length() > 12) worldName = worldName.substring(0, 10) + "...";
            mc.font.drawShadow(matrixStack, worldName, this.x + 8, this.y + this.height - 26, 0xFFFFFF);

            String mode = summary != null && summary.getGameMode() != null ? summary.getGameMode().getName() : "Выживание";
            mc.font.drawShadow(matrixStack, mode, this.x + 8, this.y + this.height - 14, 0xAAAAAA);
        }
    }
}
