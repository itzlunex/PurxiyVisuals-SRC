package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_1268;

public final class MixinListener_B {
   private static final MixinListener_Y1.x<MixinListener_B.m> providers = MixinListener_Y1.x.create();

   private MixinListener_B() {
   }

   public static AutoCloseable install(MixinListener_B.m provider) {
      return providers.subscribe(0, provider);
   }

   public static String select(class_1268 hand, String original) {
      String result = providers.invoke(provider -> provider.select(hand, original), original);

      return switch (result) {
         case "VANILLA", "SMOOTH", "CHOP", "SLASH", "PUNCH" -> result;
         default -> original;
      };
   }

   @FunctionalInterface
   public interface m {
      String select(class_1268 var1, String var2);
   }
}
