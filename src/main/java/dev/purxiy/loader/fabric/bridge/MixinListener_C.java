package dev.purxiy.loader.fabric.bridge;

public final class MixinListener_C {
   private static final MixinListener_Y1.x<MixinListener_C.i> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_C.i handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean hideVanillaClouds() {
      return listeners.invoke(handler -> handler.hideVanillaClouds(), false);
   }

   public interface i {
      boolean hideVanillaClouds();
   }
}
