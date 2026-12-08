package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10055;

public final class MixinListener_E {
   private static final MixinListener_Y1.x<MixinListener_E.s> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_E.s handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void liftName(Object avatar, class_10055 state) {
      listeners.invoke(handler -> {
         handler.liftName(avatar, state);
         return null;
      }, null);
   }

   public interface s {
      void liftName(Object var1, class_10055 var2);
   }
}
