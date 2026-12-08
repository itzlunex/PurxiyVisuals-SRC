package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_4587;

public final class MixinListener_U {
   private static final MixinListener_Y1.x<MixinListener_U.b> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_U.b handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void extract(class_1297 entity, class_10017 state) {
      listeners.invoke(handler -> {
         handler.extract(entity, state);
         return null;
      }, null);
   }

   public static boolean capture(class_10017 state, class_4587 pose) {
      return listeners.invoke(handler -> handler.capture(state, pose), false);
   }

   public static boolean showOwn(class_1309 entity) {
      return listeners.invoke(handler -> handler.showOwn(entity), false);
   }

   public static boolean bounds(class_1297 entity, float[] out) {
      return listeners.invoke(handler -> handler.bounds(entity, out), false);
   }

   public interface b {
      void extract(class_1297 var1, class_10017 var2);

      boolean capture(class_10017 var1, class_4587 var2);

      boolean showOwn(class_1309 var1);

      boolean bounds(class_1297 var1, float[] var2);
   }
}
