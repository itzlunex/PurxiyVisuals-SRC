package dev.purxiy.loader.fabric;

import dev.purxiy.loader.api.HudLayer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_408;

final class FabricHelper_I {
   private FabricHelper_I() {
   }

   static void install() {
      guard(HudLayer.SCOREBOARD, VanillaHudElements.SCOREBOARD);
      guard(HudLayer.TITLES, VanillaHudElements.TITLE_AND_SUBTITLE);
      guard(HudLayer.ACTION_BAR, VanillaHudElements.OVERLAY_MESSAGE);
      guard(HudLayer.BOSS_BARS, VanillaHudElements.BOSS_BAR);
      guard(HudLayer.PLAYER_LIST, VanillaHudElements.PLAYER_LIST);
      guard(HudLayer.HOTBAR, VanillaHudElements.HOTBAR, VanillaHudElements.SPECTATOR_MENU);
      guard(HudLayer.HEALTH, VanillaHudElements.HEALTH_BAR);
      guard(HudLayer.ARMOR, VanillaHudElements.ARMOR_BAR);
      guard(HudLayer.HUNGER, VanillaHudElements.FOOD_BAR);
      guard(HudLayer.AIR, VanillaHudElements.AIR_BAR);
      guard(HudLayer.MOUNT_HEALTH, VanillaHudElements.MOUNT_HEALTH);
      guard(HudLayer.INFO_BAR, VanillaHudElements.INFO_BAR, VanillaHudElements.EXPERIENCE_LEVEL);
      guard(HudLayer.ITEM_NAME, VanillaHudElements.HELD_ITEM_TOOLTIP, VanillaHudElements.SPECTATOR_TOOLTIP);
      guard(HudLayer.CROSSHAIR, VanillaHudElements.CROSSHAIR);
      guard(HudLayer.STATUS_EFFECTS, VanillaHudElements.STATUS_EFFECTS);
      guard(HudLayer.CHAT, VanillaHudElements.CHAT);
      guard(HudLayer.SOUND_SUBTITLES, VanillaHudElements.SUBTITLES);
   }

   private static void guard(HudLayer layer, class_2960... elements) {
      for (class_2960 element : elements) {
         HudElementRegistry.replaceElement(element, original -> (graphics, delta) -> {
               LoaderHost hooks = LoaderHost.active;
               class_310 client = class_310.method_1551();
               if (hooks == null || !hooks.router.hidesHud(layer) || layer == HudLayer.CHAT && client.field_1755 instanceof class_408) {
                  if (!dev.purxiy.loader.fabric.module.ModuleListener_T.extractHud(layer)) {
                     original.render(graphics, delta);
                  }
               } else if (layer == HudLayer.PLAYER_LIST) {
                  client.field_1705.method_1750().method_1921(false);
               }
            });
      }
   }
}
