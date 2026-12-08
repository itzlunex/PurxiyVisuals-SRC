package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_2561;
import net.minecraft.class_442;

public final class MixinListener_L {
   private static final MixinListener_Y1.x<MixinListener_L.q> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_L.q handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void render(class_442 screen, class_2561 splash) {
      listeners.invoke(handler -> {
         handler.render(screen, splash);
         return null;
      }, null);
   }

   public static boolean mouseClicked(double mx, double my, int button) {
      return listeners.invoke(handler -> handler.mouseClicked(mx, my, button), false);
   }

   public static int maskPointer(int coordinate) {
      return listeners.invoke(handler -> handler.maskPointer(coordinate), coordinate);
   }

   public static boolean allowKey(int key) {
      return listeners.invoke(handler -> handler.allowKey(key), true);
   }

   public interface q {
      void render(class_442 var1, class_2561 var2);

      boolean mouseClicked(double var1, double var3, int var5);

      int maskPointer(int var1);

      boolean allowKey(int var1);
   }
}
