package dev.purxiy.loader.fabric.bridge;

import java.util.Objects;
import net.minecraft.class_310;

public final class MixinListener_Q {
   private static MixinListener_Q.v source;
   private static long generation;

   private MixinListener_Q() {
   }

   public static boolean available() {
      return source != null;
   }

   public static long revision() {
      return generation;
   }

   public static AutoCloseable install(MixinListener_Q.v value) {
      if (source != null) {
         throw new IllegalStateException("Profile already owned");
      } else {
         source = Objects.requireNonNull(value);
         long owner = ++generation;
         return () -> {
            if (owner == generation) {
               source = null;
               generation++;
            }
         };
      }
   }

   public static String snapshot() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Profile snapshot thread");
      } else {
         return source == null ? "{}" : source.snapshot();
      }
   }

   public interface v {
      String snapshot();
   }
}
