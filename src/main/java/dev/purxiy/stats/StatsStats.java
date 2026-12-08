package dev.purxiy.stats;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_1747;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import javax.annotation.Nullable;

final class StatsStats {
   private StatsStats() {
   }

   static StatsStats.k scan(Path saves, UUID uuid) {
      StatsPlay totals = new StatsPlay();
      int worlds = 0;
      if (!Files.isDirectory(saves)) {
         return new StatsStats.k(totals, 0);
      } else {
         try (DirectoryStream<Path> dirs = Files.newDirectoryStream(saves, x$0 -> Files.isDirectory(x$0))) {
            for (Path dir : dirs) {
               Path file = dir.resolve("stats").resolve(uuid + ".json");
               if (Files.isRegularFile(file) && read(file, totals)) {
                  worlds++;
               }
            }
         } catch (Exception var10) {
            RenderBridge.LOGGER.warn("Profile: could not look through {} for statistics", saves, var10);
         }

         return new StatsStats.k(totals, worlds);
      }
   }

   private static boolean read(Path file, StatsPlay total) {
      try {
         try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            JsonObject stats = JsonParser.parseReader(reader).getAsJsonObject().getAsJsonObject("stats");
            if (stats == null) {
               boolean var14 = false;
               return false;
            }

            StatsPlay into = new StatsPlay();
            JsonObject custom = object(stats, "minecraft:custom");
            if (custom != null) {
               into.play = into.play + get(custom, "play_time") / 20.0;
               into.foot = into.foot
                  + (
                        get(custom, "walk_one_cm")
                           + get(custom, "crouch_one_cm")
                           + get(custom, "walk_on_water_one_cm")
                           + get(custom, "walk_under_water_one_cm")
                           + get(custom, "climb_one_cm")
                     )
                     / 100.0;
               into.sprint = into.sprint + get(custom, "sprint_one_cm") / 100.0;
               into.swim = into.swim + get(custom, "swim_one_cm") / 100.0;
               into.glide = into.glide + get(custom, "aviate_one_cm") / 100.0;
               into.ride = into.ride
                  + (
                        get(custom, "boat_one_cm")
                           + get(custom, "horse_one_cm")
                           + get(custom, "minecart_one_cm")
                           + get(custom, "pig_one_cm")
                           + get(custom, "strider_one_cm")
                           + get(custom, "happy_ghast_one_cm")
                           + get(custom, "nautilus_one_cm")
                     )
                     / 100.0;
               into.fly = into.fly + get(custom, "fly_one_cm") / 100.0;
               into.mobKills = into.mobKills + (int)get(custom, "mob_kills");
               into.kills = into.kills + (int)get(custom, "player_kills");
               into.deaths = into.deaths + (int)get(custom, "deaths");
            }

            JsonObject mined = object(stats, "minecraft:mined");
            if (mined != null) {
               for (Entry<String, JsonElement> entry : mined.entrySet()) {
                  into.broken = into.broken + entry.getValue().getAsInt();
               }
            }

            JsonObject used = object(stats, "minecraft:used");
            if (used != null) {
               for (Entry<String, JsonElement> entry : used.entrySet()) {
                  class_2960 id = class_2960.method_12829(entry.getKey());
                  if (id != null && class_7923.field_41178.method_63535(id) instanceof class_1747) {
                     into.placed = into.placed + entry.getValue().getAsInt();
                  }
               }
            }

            total.add(into);
            boolean var17 = true;
         }

         return true;
      } catch (Exception var13) {
         RenderBridge.LOGGER.warn("Profile: skipping unreadable statistics {} ({})", file, var13.getMessage());
         return false;
      }
   }

   @Nullable
   private static JsonObject object(JsonObject o, String key) {
      JsonElement e = o.get(key);
      return e != null && e.isJsonObject() ? e.getAsJsonObject() : null;
   }

   private static double get(JsonObject custom, String key) {
      JsonElement e = custom.get("minecraft:" + key);
      return e != null && e.isJsonPrimitive() ? Math.max(0.0, e.getAsDouble()) : 0.0;
   }

   static record k(StatsPlay totals, int worlds) {
   }
}
