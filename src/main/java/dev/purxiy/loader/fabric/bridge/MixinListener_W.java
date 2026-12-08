package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_1309;

public final class MixinListener_W {
   private static final MixinListener_Y1.x<MixinListener_W.s> rows = MixinListener_Y1.x.create();

   private MixinListener_W() {
   }

   public static AutoCloseable install(MixinListener_W.s facts) {
      if (rows.subscribers() != 0) {
         throw new IllegalStateException("Target facts already owned");
      } else {
         return rows.subscribe(0, facts);
      }
   }

   public static class_1309 target() {
      return rows.invoke(MixinListener_W.s::target, null);
   }

   public static float fightAt() {
      return rows.invoke(MixinListener_W.s::fightAt, Float.NEGATIVE_INFINITY);
   }

   public interface s {
      class_1309 target();

      float fightAt();
   }
}
