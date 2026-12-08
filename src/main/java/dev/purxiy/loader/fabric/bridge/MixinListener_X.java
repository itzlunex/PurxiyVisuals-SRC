package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10055;

public final class MixinListener_X {
   private static final MixinListener_Y1.x<MixinListener_X.d> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_X.d handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean wears(class_10055 state) {
      return listeners.invoke(handler -> handler.wears(state), false);
   }

   public static boolean hidesElytra(class_10055 state) {
      return listeners.invoke(handler -> handler.hidesElytra(state), false);
   }

   public interface d {
      boolean wears(class_10055 var1);

      boolean hidesElytra(class_10055 var1);
   }
}
