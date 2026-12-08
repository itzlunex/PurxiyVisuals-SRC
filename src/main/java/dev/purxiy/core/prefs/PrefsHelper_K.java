package dev.purxiy.core.prefs;

import dev.purxiy.loader.fabric.FabricInterface;

public final class PrefsHelper_K {
   private PrefsHelper_K() {
   }

   public static boolean allows() {
      return FabricInterface.authorized();
   }
}
