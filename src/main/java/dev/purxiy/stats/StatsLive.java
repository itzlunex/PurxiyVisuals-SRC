package dev.purxiy.stats;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.time.LocalDate;
import net.minecraft.class_310;

public final class StatsLive {
   private static long next;
   private static long revision = -1L;
   private static StatsVersion cached = new StatsVersion();
   private static StatsVersion.w live;

   private StatsLive() {
   }

   public static boolean available() {
      return dev.purxiy.loader.fabric.bridge.MixinListener_Q.available();
   }

   public static StatsVersion data() {
      long now = System.nanoTime();
      long owner = dev.purxiy.loader.fabric.bridge.MixinListener_Q.revision();
      if (owner != revision || now - next >= 0L) {
         JsonObject root = JsonParser.parseString(dev.purxiy.loader.fabric.bridge.MixinListener_Q.snapshot()).getAsJsonObject();
         cached = StatsVersion.load(root);
         JsonObject current = root.getAsJsonObject("live");
         live = current == null ? null : new StatsVersion.w(current.get("start").getAsLong(), current.get("place").getAsString(), StatsPlay.load(current));
         next = now + 250000000L;
         revision = owner;
      }

      return cached;
   }

   public static StatsVersion.w live() {
      data();
      return live;
   }

   public static StatsStart journey() {
      return data().journey;
   }

   public static boolean journeyLive() {
      return class_310.method_1551().field_1687 != null && journey() != null;
   }

   public static LocalDate today() {
      return LocalDate.now();
   }

   public static boolean demo() {
      return false;
   }

   public static void setDemo(boolean on) {
      if (on) {
         throw new IllegalArgumentException("Sample profiles are unavailable in release builds");
      }
   }
}
