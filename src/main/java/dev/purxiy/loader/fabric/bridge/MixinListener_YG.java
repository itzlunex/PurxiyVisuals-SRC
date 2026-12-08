package dev.purxiy.loader.fabric.bridge;

public final class MixinListener_YG {
   private static final MixinListener_Y1.x<MixinListener_YG.d> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YG.d handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void frame() {
      listeners.invoke(handler -> {
         handler.frame();
         return null;
      }, null);
   }

   public interface d {
      void frame();
   }
}
