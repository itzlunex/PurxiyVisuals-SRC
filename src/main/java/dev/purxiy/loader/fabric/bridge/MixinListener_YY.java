package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_572;

public final class MixinListener_YY {
   private static final MixinListener_Y1.x<MixinListener_YY.j> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YY.j handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean active() {
      return listeners.invoke(handler -> handler.active(), false);
   }

   public static void submit(class_572<class_10055> model, class_10055 state, class_4587 poses, class_11659 collector, int light, int outline) {
      listeners.invoke(handler -> {
         handler.submit(model, state, poses, collector, light, outline);
         return null;
      }, null);
   }

   public interface j {
      boolean active();

      void submit(class_572<class_10055> var1, class_10055 var2, class_4587 var3, class_11659 var4, int var5, int var6);
   }
}
