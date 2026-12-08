package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_310;

public final class MixinListener_V {
   private static final MixinListener_Y1.x<MixinListener_V.i> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_V.i handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void tick(class_310 mc) {
      listeners.invoke(handler -> {
         handler.tick(mc);
         return null;
      }, null);
   }

   public static int nature(int original, String kind) {
      return listeners.invokeReadOnly(handler -> handler.nature(original, kind), original);
   }

   public interface i {
      void tick(class_310 var1);

      int nature(int var1, String var2);
   }
}
