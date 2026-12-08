package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_12076;

public final class MixinListener_N {
   private static final MixinListener_Y1.x<MixinListener_N.s> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_N.s handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean hidesClouds() {
      return listeners.invoke(handler -> handler.hidesClouds(), false);
   }

   public static void sky(class_12076 state) {
      listeners.invoke(handler -> {
         handler.sky(state);
         return null;
      }, null);
   }

   public interface s {
      boolean hidesClouds();

      void sky(class_12076 var1);
   }
}
