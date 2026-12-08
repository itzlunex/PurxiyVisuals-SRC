package dev.purxiy.core.sound;

import dev.purxiy.loader.fabric.FabricListener_W;

public final class SoundHelper_V {
   private SoundHelper_V() {
   }

   public static void play(SoundMode sound) {
      play(sound, 1.0F, 1.0F);
   }

   public static void play(SoundMode sound, float pitch) {
      play(sound, pitch, 1.0F);
   }

   public static void play(SoundMode sound, float pitch, float volume) {
      FabricListener_W.play(sound.name(), pitch, volume);
   }
}
