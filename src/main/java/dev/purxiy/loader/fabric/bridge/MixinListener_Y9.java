package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10042;
import net.minecraft.class_2960;
import net.minecraft.class_583;

public final class MixinListener_Y9 {
   private static final MixinListener_Y1.x<MixinListener_Y9.l> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_Y9.l handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean applies(class_10042 state) {
      return listeners.invoke(handler -> handler.applies(state), false);
   }

   public static class_2960 texture(class_2960 original, class_10042 state, class_583<?> model) {
      return listeners.invoke(handler -> handler.texture(original, state, model), original);
   }

   public static void clear() {
      listeners.invoke(handler -> {
         handler.clear();
         return null;
      }, null);
   }

   public interface l {
      boolean applies(class_10042 var1);

      class_2960 texture(class_2960 var1, class_10042 var2, class_583<?> var3);

      void clear();
   }
}
