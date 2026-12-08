package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.class_12137;
import net.minecraft.class_1799;
import net.minecraft.class_8685;

public final class MixinListener_YR {
   private static final MixinListener_Y1.x<MixinListener_YR.q> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YR.q handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static class_8685 dress(class_8685 skin) {
      return listeners.invoke(handler -> handler.dress(skin), skin);
   }

   public static class_8685 wear(class_8685 skin) {
      return listeners.invoke(handler -> handler.wear(skin), skin);
   }

   public static boolean wears(class_8685 skin) {
      return listeners.invoke(handler -> handler.wears(skin), false);
   }

   public static void chest(class_1799 chest) {
      listeners.invoke(handler -> {
         handler.chest(chest);
         return null;
      }, null);
   }

   public static class_12137 sampler() {
      return listeners.invoke(handler -> handler.sampler(), RenderSystem.getSamplerCache().method_76520(FilterMode.LINEAR, true));
   }

   public interface q {
      class_8685 dress(class_8685 var1);

      class_8685 wear(class_8685 var1);

      boolean wears(class_8685 var1);

      void chest(class_1799 var1);

      class_12137 sampler();
   }
}
