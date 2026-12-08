package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10017;
import net.minecraft.class_4597;
import net.minecraft.class_4587.class_4665;
import org.joml.Quaternionf;

public final class MixinListener_YC {
   private static final MixinListener_Y1.x<MixinListener_YC.b> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YC.b handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean replacesOverlay() {
      return listeners.invoke(handler -> handler.replacesOverlay(), false);
   }

   public static float vanillaDrop() {
      return listeners.invoke(handler -> handler.vanillaDrop(), 0.0F);
   }

   public static void render(boolean sleeping) {
      listeners.invoke(handler -> {
         handler.render(sleeping);
         return null;
      }, null);
   }

   public static boolean renderEntityFlame(class_4665 pose, class_4597 buffers, class_10017 state, Quaternionf rotation) {
      return listeners.invoke(handler -> handler.renderEntityFlame(pose, buffers, state, rotation), false);
   }

   public interface b {
      boolean replacesOverlay();

      float vanillaDrop();

      void render(boolean var1);

      boolean renderEntityFlame(class_4665 var1, class_4597 var2, class_10017 var3, Quaternionf var4);
   }
}
