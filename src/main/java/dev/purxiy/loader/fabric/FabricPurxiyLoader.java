package dev.purxiy.loader.fabric;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_3675.class_307;

public final class FabricPurxiyLoader {
   private static class_304[] bindings;

   private FabricPurxiyLoader() {
   }

   public static void init() {
      if (bindings == null) {
         class_11900 category = class_11900.method_74698(class_2960.method_60655("purxiy_loader", "garage"));
         String[] names = new String[]{"action", "shift_up", "shift_down", "horn"};
         int[] keys = new int[]{71, 61, 45, 72};
         bindings = new class_304[4];

         for (int i = 0; i < 4; i++) {
            bindings[i] = KeyBindingHelper.registerKeyBinding(new class_304("key.purxiy.mount_" + names[i], class_307.field_1668, keys[i], category));
         }
      }
   }

   public static boolean consume(int index) {
      return bindings != null && bindings[index].method_1436();
   }

   public static String name(int index) {
      return bindings == null ? new String[]{"G", "=", "-", "H"}[index] : bindings[index].method_16007().getString();
   }
}
