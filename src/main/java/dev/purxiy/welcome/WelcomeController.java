package dev.purxiy.welcome;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_310;
import net.minecraft.class_442;

public final class WelcomeController {
   private static boolean shown;
   private static int inWorld;

   private WelcomeController() {
   }

   public static void init() {
      dev.purxiy.core.image.ImageLoader.init();
      ClientTickEvents.END_CLIENT_TICK.register(WelcomeController::tick);
   }

   private static void tick(class_310 mc) {
      if (dev.purxiy.loader.fabric.FabricInterface.ready() && !shown && mc.method_53466() && mc.method_18506() == null) {
         boolean world = mc.field_1687 != null && mc.field_1724 != null && mc.field_1755 == null;
         inWorld = world ? inWorld + 1 : 0;
         if (mc.field_1755 instanceof class_442 || inWorld >= 50) {
            shown = true;
            if (!dev.purxiy.core.image.IdentityConfig.welcomeDone() && !scripted()) {
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("First start of Purxiy: showing the welcome");
               mc.method_1507(new WelcomeScreen(mc.field_1755));
            }
         }
      }
   }

   private static boolean scripted() {
      return false;
   }

   static void markDone() {
      dev.purxiy.core.image.IdentityConfig.setWelcomeDone(true);
   }

   public static void replay() {
      class_310 mc = class_310.method_1551();
      mc.method_1507(new WelcomeScreen(mc.field_1755));
   }

   public static void dev(class_310 mc, String argument) {
      String[] parts = argument.split(";", 2);
      String var3 = parts[0];
      switch (var3) {
         case "open":
            mc.method_1507(new WelcomeScreen(mc.field_1755));
            break;
         case "photo":
            mc.method_1507(WelcomeScreen.photo(mc.field_1755));
            break;
         case "reset":
            dev.purxiy.core.image.IdentityConfig.setWelcomeDone(false);
            break;
         default:
            if (mc.field_1755 instanceof WelcomeScreen welcome) {
               welcome.devAction(parts[0], parts.length > 1 ? parts[1] : "");
            } else {
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("welcome={} needs an open welcome", argument);
            }
      }
   }
}
