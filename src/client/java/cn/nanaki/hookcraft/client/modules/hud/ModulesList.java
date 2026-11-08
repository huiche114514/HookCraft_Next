package cn.nanaki.hookcraft.client.modules.hud;

import cn.nanaki.hookcraft.client.modules.Manager;
import cn.nanaki.hookcraft.client.modules.Modules;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.List;

public class ModulesList extends Modules {
    public ModulesList() {
        super(Category.HUD, "ModulesList", true);
    }

    @Override
    public void render(GuiGraphicsExtractor guiGraphicsExtractor) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.level == null) return;

        Font font = client.font;

        List<Modules> modules = Manager.getModules().stream()
                .filter(Modules::getState)
                .sorted((m1, m2) -> Integer.compare(font.width(m2.getName()), font.width(m1.getName())))
                .toList();

        if (modules.isEmpty()) return;

        int rightMargin = 10;
        int currentY = 10;
        int rowHeight = font.lineHeight + 4;
        int paddingX = 5;

        int screenWidth = client.getWindow().getGuiScaledWidth();

        for (Modules m : modules) {
            int textWidth = font.width(m.getName());
            int bgWidth = textWidth + (paddingX * 2);
            int bgX = screenWidth - bgWidth - rightMargin;

            guiGraphicsExtractor.fill(bgX, currentY, screenWidth - rightMargin, currentY + rowHeight, 0x6CFFFFFF);

            int textX = bgX + paddingX;
            int textY = currentY + (rowHeight / 2 - font.lineHeight / 2);
            guiGraphicsExtractor.text(font, m.getName(), textX, textY, 0xFFFFFFFF, false);

            currentY += rowHeight;
        }
    }
}