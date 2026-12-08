package com.vibevisual.mod.gui.component;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.vibevisual.mod.gui.util.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;

public class VibeIconButton extends Button {
    private final String iconSymbol;

    public VibeIconButton(int x, int y, int size, String iconSymbol, IPressable onPress) {
        super(x, y, size, size, StringTextComponent.EMPTY, onPress);
        this.iconSymbol = iconSymbol;
    }

    @Override
    public void renderButton(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        boolean hovered = isHovered();
        float radius = (width / 2.0f) + (hovered ? 2.0f : 0.0f);
        float cx = x + width / 2.0f;
        float cy = y + height / 2.0f;

        int color = hovered ? 0x75FFFFFF : 0x40FFFFFF;
        RenderUtils.drawFastCircle(matrixStack, cx, cy, radius, color);

        Minecraft mc = Minecraft.getInstance();
        int fontW = mc.font.width(iconSymbol);
        int fontY = (int) (cy - (mc.font.lineHeight / 2.0f));
        mc.font.drawShadow(matrixStack, iconSymbol, cx - fontW / 2.0f, fontY, 0xFFFFFF);
    }
}
