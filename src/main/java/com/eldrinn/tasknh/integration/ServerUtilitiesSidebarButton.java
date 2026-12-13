package com.eldrinn.tasknh.integration;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;

import com.eldrinn.tasknh.TaskNHMod;
import com.eldrinn.tasknh.gui.TaskNHGui;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import serverutils.events.client.CustomClickEvent;

/**
 * Opens the TaskNH GUI from a ServerUtilities sidebar button.
 * References CustomClickEvent directly, so the caller checks that ServerUtilities is loaded first.
 */
@SideOnly(Side.CLIENT)
public final class ServerUtilitiesSidebarButton {

    private static final ResourceLocation BUTTON_ID = new ResourceLocation(TaskNHMod.MODID, "open_gui");

    private ServerUtilitiesSidebarButton() {}

    public static void registerClickEvent() {
        MinecraftForge.EVENT_BUS.register(new ServerUtilitiesSidebarButton());
    }

    @SubscribeEvent
    public void onCustomClick(CustomClickEvent event) {
        if (!BUTTON_ID.equals(event.getID())) return;

        event.setCanceled(true);

        TaskNHGui.open();
    }
}
