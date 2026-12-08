package dev.purxiy.loader.fabric;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;

public final class FabricCategory {
   private FabricCategory() {
   }

   public static List<String> names(boolean includeHud) {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Module labels require owner thread");
      } else {
         LoaderHost hooks = LoaderHost.active;
         if (hooks == null) {
            return List.of();
         } else {
            ArrayList<String> names = new ArrayList<>();

            for (JsonElement value : ModuleCatalog.catalog) {
               JsonObject entry = value.getAsJsonObject();
               String category = entry.has("category") ? entry.get("category").getAsString() : "";
               if (!category.equals("CLIENT")
                  && (!category.equals("HUD") || includeHud)
                  && (!entry.has("toggleable") || entry.get("toggleable").getAsBoolean())
                  && hooks.runtime.isActive(entry.get("id").getAsString())) {
                  names.add(dev.purxiy.core.i18n.I18n.tr(FabricScreen5.name(entry)));
               }
            }

            return List.copyOf(names);
         }
      }
   }
}
