package cn.nanaki.hookcraft.client.modules;

import cn.nanaki.hookcraft.client.modules.combat.Critical;
import cn.nanaki.hookcraft.client.modules.combat.KillAura;
import cn.nanaki.hookcraft.client.modules.hud.ModulesList;
import cn.nanaki.hookcraft.client.modules.movement.AutoSprint;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import java.util.ArrayList;
import java.util.List;

public class Manager {
    private static final List<Modules> modules = new ArrayList<>();

    public static void init() {
        modules.add(new Critical());
        modules.add(new KillAura());

        modules.add(new AutoSprint());

        modules.add(new ModulesList());
    }

    public static List<Modules> getModules() {
        return modules;
    }

    public static Modules getModuleByName(String name) {
        for (Modules m : getModules()) {
            if (m.getName().equalsIgnoreCase(name)) return m;
        }
        return null;
    }

    public static void onClientGeneral() {
        for (Modules m : getModules()) {
            if (m.getState()) m.general();
        }
    }

    public static void onClientTick() {
        for (Modules m : getModules()) {
            if (m.getState()) m.tick();
        }
    }

    public static void onClientRender(GuiGraphicsExtractor guiGraphicsExtractor) {
        for (Modules m : getModules()) {
            if (m.getState()) m.render(guiGraphicsExtractor);
        }
    }
}
