package dev.purxiy.loader.fabric;

import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.class_310;

public final class FabricListener_W {
   private static FabricListener_W.f listener;
   private static long generation;

   private FabricListener_W() {
   }

   public static boolean active() {
      check();
      return listener != null;
   }

   public static void play(String event) {
      play(event, 1.0F, 1.0F);
   }

   public static void play(String event, float pitch) {
      play(event, pitch, 1.0F);
   }

   public static void play(String event, float pitch, float volume) {
      check();
      if (event != null
         && event.matches("[A-Z][A-Z0-9_]{0,63}")
         && Float.isFinite(pitch)
         && !(pitch < 0.5F)
         && !(pitch > 2.0F)
         && Float.isFinite(volume)
         && !(volume < 0.0F)
         && !(volume > 1.0F)) {
         FabricListener_W.f current = listener;
         if (current != null) {
            current.play(event, pitch, volume);
         }
      } else {
         return;
      }
   }

   public static AutoCloseable subscribe(Consumer<String> value) {
      return subscribeDetailed((event, pitch, volume) -> value.accept(event));
   }

   public static AutoCloseable subscribeDetailed(FabricListener_W.f value) {
      check();
      Objects.requireNonNull(value);
      if (listener != null) {
         throw new IllegalStateException("UI sound policy already has an owner");
      } else {
         listener = value;
         long owner = ++generation;
         return () -> {
            check();
            if (owner == generation) {
               listener = null;
               generation++;
            }
         };
      }
   }

   private static void check() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("UI audio requires owner thread");
      }
   }

   @FunctionalInterface
   public interface f {
      void play(String var1, float var2, float var3);
   }
}
