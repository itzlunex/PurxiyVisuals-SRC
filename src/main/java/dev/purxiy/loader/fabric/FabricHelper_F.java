package dev.purxiy.loader.fabric;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_310;
import net.minecraft.class_3675;

final class FabricHelper_F {
   private static final Map<String, FabricHelper_F.n> previous = new HashMap<>();

   private FabricHelper_F() {
   }

   static void tick(class_310 client) {
      boolean usable = client.field_1687 != null && client.field_1755 == null && client.method_1569() && ModuleCatalog.authorized && ModuleCatalog.menuAllowed();

      for (JsonElement item : ModuleCatalog.catalog) {
         JsonObject entry = item.getAsJsonObject();
         if (ModulePrefs.keyToggles(entry)) {
            int key = ModulePrefs.key(entry);
            boolean down = key > 0 && class_3675.method_15987(client.method_22683(), key);
            if (pressed(entry, key, down, usable)) {
               ModuleCatalog.toggle(entry);
            }
         }
      }
   }

   static boolean pressed(JsonObject entry, int key, boolean down, boolean usable) {
      FabricHelper_F.n old = previous.put(entry.get("id").getAsString(), new FabricHelper_F.n(key, down));
      return usable && key > 0 && down && old != null && old.key == key && !old.down;
   }

   private static record n(int key, boolean down) {
   }
}
