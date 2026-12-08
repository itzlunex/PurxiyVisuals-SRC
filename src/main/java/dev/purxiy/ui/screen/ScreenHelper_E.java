package dev.purxiy.ui.screen;

import dev.purxiy.loader.fabric.FabricMenu;

public final class ScreenHelper_E {
   private ScreenHelper_E() {
   }

   public static int key() {
      return FabricMenu.menuKey();
   }

   public static void setKey(int key) {
      FabricMenu.setMenuKey(key);
   }
}
