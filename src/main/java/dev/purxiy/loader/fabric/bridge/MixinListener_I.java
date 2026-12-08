package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_332;
import net.minecraft.class_425;

public final class MixinListener_I {
   private static final MixinListener_Y1.x<MixinListener_I.k> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_I.k handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean takesOver() {
      return listeners.invoke(handler -> handler.takesOver(), false);
   }

   public static boolean render(
      class_425 overlay, class_332 graphics, int mouseX, int mouseY, float partialTick, boolean fadeIn, long fadeOutStart, float progress
   ) {
      return listeners.invoke(handler -> handler.render(overlay, graphics, mouseX, mouseY, partialTick, fadeIn, fadeOutStart, progress), false);
   }

   public interface k {
      boolean takesOver();

      boolean render(class_425 var1, class_332 var2, int var3, int var4, float var5, boolean var6, long var7, float var9);
   }
}
