package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_437;

public final class MixinListener_D {
   private static final MixinListener_Y1.x<MixinListener_D.f> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_D.f handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean drawBackground(class_437 screen) {
      return listeners.invoke(handler -> handler.drawBackground(screen), false);
   }

   public static boolean drawnThisFrame() {
      return listeners.invoke(handler -> handler.drawnThisFrame(), false);
   }

   public static boolean plant(double guiX, double guiY) {
      return listeners.invoke(handler -> handler.plant(guiX, guiY), false);
   }

   public interface f {
      boolean drawBackground(class_437 var1);

      boolean drawnThisFrame();

      boolean plant(double var1, double var3);
   }
}
