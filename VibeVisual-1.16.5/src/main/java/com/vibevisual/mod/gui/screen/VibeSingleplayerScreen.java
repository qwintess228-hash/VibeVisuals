package com.vibevisual.mod.gui.screen;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.vibevisual.mod.gui.component.WorldCardButton;
import com.vibevisual.mod.gui.util.RenderUtils;
import net.minecraft.client.gui.screen.CreateWorldScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.storage.SaveFormat;
import net.minecraft.world.storage.WorldSummary;

import java.util.ArrayList;
import java.util.List;

public class VibeSingleplayerScreen extends Screen {
    private final Screen parentScreen;
    private final List<WorldSummary> worldList = new ArrayList<>();
    private int scrollOffset = 0;

    public VibeSingleplayerScreen(Screen parentScreen) {
        super(new StringTextComponent("Одиночная игра"));
        this.parentScreen = parentScreen;
    }

    @Override
    protected void init() {
        super.init();
        buttons.clear();
        children.clear();
        loadWorlds();

        int cardW = 100;
        int cardH = 110;
        int spacing = 16;
        int totalCards = worldList.size() + 1;
        int totalRowW = totalCards * cardW + (totalCards - 1) * spacing;

        int startX = Math.max(30, (this.width - totalRowW) / 2) + scrollOffset;
        int startY = (this.height - cardH) / 2;

        for (int i = 0; i < worldList.size(); i++) {
            final WorldSummary summary = worldList.get(i);
            int cx = startX + i * (cardW + spacing);
            this.addButton(new WorldCardButton(cx, startY, cardW, cardH, summary, false, b -> {
                if (this.minecraft != null && summary != null) {
                    this.minecraft.loadLevel(summary.getLevelId());
                }
            }));
        }

        // Add World card
        int addX = startX + worldList.size() * (cardW + spacing);
        this.addButton(new WorldCardButton(addX, startY, cardW, cardH, null, true, b -> {
            if (this.minecraft != null) {
                this.minecraft.setScreen(CreateWorldScreen.create(this));
            }
        }));

        this.addButton(new Button(this.width / 2 - 40, this.height - 35, 80, 20, new StringTextComponent("Назад"), b -> {
            if (this.minecraft != null) {
                this.minecraft.setScreen(this.parentScreen);
            }
        }));
    }

    private void loadWorlds() {
        worldList.clear();
        try {
            SaveFormat saveLoader = this.minecraft.getLevelSource();
            worldList.addAll(saveLoader.getLevelList());
        } catch (Exception ignored) {}
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
        scrollOffset += (int) (delta * 25);
        if (scrollOffset > 0) scrollOffset = 0;
        init();
        return true;
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        RenderUtils.drawSunsetSky(matrixStack, this.width, this.height);
        drawCenteredString(matrixStack, this.font, "Одиночная игра", this.width / 2, 40, 0xFFFFFF);
        drawCenteredString(matrixStack, this.font, "Выберите мир или создайте новый", this.width / 2, 54, 0xBBBBBB);
        super.render(matrixStack, mouseX, mouseY, partialTicks);
    }
}
