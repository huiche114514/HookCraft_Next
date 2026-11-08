package cn.nanaki.hookcraft.client;

import cn.nanaki.hookcraft.client.misc.CommandToggle;
import cn.nanaki.hookcraft.client.modules.Manager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.resources.Identifier;

public class HookCraftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Manager.init();
        Manager.onClientGeneral();
        ClientCommandRegistrationCallback.EVENT.register(
                (commandDispatcher, _) -> CommandToggle.commands(commandDispatcher)
        );
        ClientTickEvents.END_CLIENT_TICK.register(_ -> Manager.onClientTick());
        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT,
                Identifier.fromNamespaceAndPath("hookcraft", "hud"),
                (guiGraphicsExtractor, _) -> Manager.onClientRender(guiGraphicsExtractor)
        );
    }
}