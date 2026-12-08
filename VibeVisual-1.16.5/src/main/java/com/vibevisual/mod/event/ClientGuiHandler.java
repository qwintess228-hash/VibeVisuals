package com.vibevisual.mod.event;

import com.vibevisual.mod.gui.screen.VibeMainScreen;
import com.vibevisual.mod.gui.screen.VibeWorldLoadScreen;
import net.minecraft.client.gui.screen.DirtMessageScreen;
import net.minecraft.client.gui.screen.DownloadTerrainScreen;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.gui.screen.WorkingScreen;
import net.minecraft.client.gui.screen.WorldLoadProgressScreen;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ClientGuiHandler {

    @SubscribeEvent
    public void onGuiOpen(GuiOpenEvent event) {
        if (event.getGui() == null) return;

        // 1. Intercept Main Menu
        if (event.getGui() instanceof MainMenuScreen && !(event.getGui() instanceof VibeMainScreen)) {
            event.setGui(new VibeMainScreen());
        }
        // 2. Intercept World Load Progress Screen (during world creation / world loading)
        else if (event.getGui() instanceof WorldLoadProgressScreen && !(event.getGui() instanceof VibeWorldLoadScreen)) {
            event.setGui(new VibeWorldLoadScreen("Загрузка мира..."));
        }
        // 3. Intercept Dirt Message Screen (initial world generation / saving)
        else if (event.getGui() instanceof DirtMessageScreen && !(event.getGui() instanceof VibeWorldLoadScreen)) {
            event.setGui(new VibeWorldLoadScreen("Подготовка ресурсов..."));
        }
        // 4. Intercept Download Terrain Screen (server / integrated server connecting)
        else if (event.getGui() instanceof DownloadTerrainScreen && !(event.getGui() instanceof VibeWorldLoadScreen)) {
            event.setGui(new VibeWorldLoadScreen("Загрузка территории..."));
        }
        // 5. Intercept Working Screen (datapack loading / world converting)
        else if (event.getGui() instanceof WorkingScreen && !(event.getGui() instanceof VibeWorldLoadScreen)) {
            event.setGui(new VibeWorldLoadScreen("Генерация чанков..."));
        }
    }
}
