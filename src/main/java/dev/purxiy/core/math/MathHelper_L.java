package dev.purxiy.core.math;

import dev.purxiy.loader.fabric.FabricProfile;
import dev.purxiy.config.ConfigMyConfig;

public final class MathHelper_L {
   public static dev.purxiy.core.module.ModuleCategory lastCategory = dev.purxiy.core.module.ModuleCategory.RENDER;
   private static boolean saving;

   private MathHelper_L() {
   }

   public static void save() {
      if (!saving) {
         saving = true;

         try {
            FabricProfile.flush();
            ConfigMyConfig.liveSaved();
         } finally {
            saving = false;
         }
      }
   }
}
