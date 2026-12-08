package dev.purxiy.loader.fabric.bridge;

public final class MixinListener_Y0 {
   private static final MixinListener_Y1.x<MixinListener_Y0.l> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_Y0.l handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean active() {
      return listeners.invoke(handler -> handler.active(), false);
   }

   public interface l {
      boolean active();
   }
}
