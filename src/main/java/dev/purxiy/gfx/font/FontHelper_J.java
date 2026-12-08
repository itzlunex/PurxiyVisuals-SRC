package dev.purxiy.gfx.font;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.Map.Entry;

public final class FontHelper_J {
   private static final Object2IntOpenHashMap<String> CODEPOINTS = new Object2IntOpenHashMap();

   private FontHelper_J() {
   }

   static void load() {
      try (Reader reader = new InputStreamReader(dev.purxiy.core.iris.IrisHelper_A.open("assets/purxiy/fonts/lucide-codepoints.json"), StandardCharsets.UTF_8)) {
         JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

         for (Entry<String, JsonElement> entry : json.entrySet()) {
            CODEPOINTS.put(entry.getKey(), entry.getValue().getAsInt());
         }
      } catch (Exception var6) {
         RenderBridge.LOGGER.error("Failed to load icon codepoints", var6);
      }

      CODEPOINTS.defaultReturnValue(-1);
   }

   public static int codepoint(String name) {
      return CODEPOINTS.getInt(name);
   }

   public static boolean exists(String name) {
      return CODEPOINTS.containsKey(name);
   }
}
