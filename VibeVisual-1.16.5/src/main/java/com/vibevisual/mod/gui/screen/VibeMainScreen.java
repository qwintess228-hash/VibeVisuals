package com.vibevisual.mod.gui.screen;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.vibevisual.mod.gui.component.VibeIconButton;
import com.vibevisual.mod.gui.util.RenderUtils;
import net.minecraft.client.gui.screen.MultiplayerScreen;
import net.minecraft.client.gui.screen.OptionsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.text.StringTextComponent;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class VibeMainScreen extends Screen {
    private final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, d MMMM", new Locale("ru"));

    public VibeMainScreen() {
        super(new StringTextComponent("VibeMainScreen"));
    }

    @Override
    protected void init() {
        super.init();
        buttons.clear();
        children.clear();

        int buttonSize = 28;
        int spacing = 12;
        int totalWidth = (buttonSize * 4) + (spacing * 3);
        int startX = (this.width - totalWidth) / 2;
        int btnY = (int) (this.height * 0.72f);

        // 1. Singleplayer
        this.addButton(new VibeIconButton(startX, btnY, buttonSize, "↺", b -> {
            this.minecraft.setScreen(new VibeSingleplayerScreen(this));
        }));

        // 2. Multiplayer
        this.addButton(new VibeIconButton(startX + (buttonSize + spacing), btnY, buttonSize, "♿", b -> {
            this.minecraft.setScreen(new MultiplayerScreen(this));
        }));

        // 3. Settings
        this.addButton(new VibeIconButton(startX + (buttonSize + spacing) * 2, btnY, buttonSize, "⚙", b -> {
            this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options));
        }));

        // 4. Quit
        this.addButton(new VibeIconButton(startX + (buttonSize + spacing) * 3, btnY, buttonSize, "⏻", b -> {
            this.minecraft.stop();
        }));
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        RenderUtils.drawSunsetSky(matrixStack, this.width, this.height);

        Date now = new Date();
        String timeStr = timeFormat.format(now);
        String dateStr = dateFormat.format(now);
        if (dateStr.length() > 0) {
            dateStr = dateStr.substring(0, 1).toUpperCase() + dateStr.substring(1);
        }

        String username = this.minecraft.getUser().getName();
        String greeting = "Здравствуйте, " + username;
        int greetingY = (int) (this.height * 0.42f);
        drawCenteredString(matrixStack, this.font, greeting, this.width / 2, greetingY, 0xFFE0C0);

        int dateY = (int) (this.height * 0.52f);
        drawCenteredString(matrixStack, this.font, dateStr, this.width / 2, dateY, 0xDDDDDD);

        matrixStack.pushPose();
        float clockScale = 2.4f;
        int clockY = (int) (this.height * 0.56f);
        matrixStack.translate(this.width / 2.0f, clockY, 0);
        matrixStack.scale(clockScale, clockScale, 1.0f);
        int clockW = this.font.width(timeStr);
        this.font.drawShadow(matrixStack, timeStr, -clockW / 2.0f, 0, 0xFFFFFF);
        matrixStack.popPose();

        String unlockText = "Нажмите значок для продолжения";
        drawCenteredString(matrixStack, this.font, unlockText, this.width / 2, (int) (this.height * 0.84f), 0x99FFFFFF);

        super.render(matrixStack, mouseX, mouseY, partialTicks);
    }
}
