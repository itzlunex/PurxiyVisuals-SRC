package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10055;

public final class MixinListener_YX {
   private static final MixinListener_Y1.x<MixinListener_YX.w> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YX.w handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean inClosedCabin(class_10055 state) {
      return listeners.invoke(handler -> handler.inClosedCabin(state), false);
   }

   public interface w {
      boolean inClosedCabin(class_10055 var1);
   }
}
