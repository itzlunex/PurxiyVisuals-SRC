package dev.purxiy.loader.fabric;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.minecraft.class_310;
import net.minecraft.class_437;

public final class ModuleBridge {
   private static final Map<String, ModuleBridge.p> pages = new HashMap<>();
   private static long revision;
   private static String pendingOpen;
   private static int pendingTicks;
   private static long pendingGeneration = -1L;
   private static class_437 pendingFrom;
   private static final Map<String, ModuleBridge.n> changes = new LinkedHashMap<>();

   private ModuleBridge() {
   }

   public static class_437 menu() {
      check();
      FabricProfile.refresh();
      return new dev.purxiy.ui.screen.ClickGuiScreen(null);
   }

   public static boolean hasEditor(String id) {
      check();
      return pages.containsKey(id);
   }

   public static boolean supportsEditor(String id) {
      return pages.containsKey(id)
         || Set.of(
               "skins_3d",
               "cape",
               "wings",
               "halo",
               "knives",
               "spotify_player",
               "custom_crosshair",
               "creamy_keys",
               "shockwave",
               "jump_circles",
               "aura",
               "hit_splash",
               "afterglow",
               "glass",
               "ripple",
               "hand_movement",
               "keybinds"
            )
            .contains(id);
   }

   private static JsonObject entry(String id) {
      check();
      return ModuleCatalog.catalog
         .asList()
         .stream()
         .map(value -> value.getAsJsonObject())
         .filter(value -> value.get("id").getAsString().equals(id))
         .findFirst()
         .orElseThrow(() -> new IllegalArgumentException("Unknown module page settings"));
   }

   public static void settings(String id) {
      entry(id);
      FabricProfile.refresh();
      class_310.method_1551().method_1507(new dev.purxiy.ui.screen.ClickGuiScreen(class_310.method_1551().field_1755, dev.purxiy.core.module.ModuleRegistry.byId(id)));
   }

   public static void storeSettings(String id, Map<String, String> values) throws IOException {
      JsonObject metadata = entry(id);
      if (!metadata.has("settingDefinitions")) {
         throw new IllegalArgumentException("Module settings absent");
      } else {
         Set<String> declared = metadata.getAsJsonArray("settingDefinitions")
            .asList()
            .stream()
            .map(value -> value.getAsJsonObject().get("id").getAsString())
            .collect(Collectors.toSet());
         if (!declared.containsAll(values.keySet())) {
            throw new IllegalArgumentException("Undeclared page setting");
         } else {
            FabricSettingDefinitions.save(metadata, Map.copyOf(values));
         }
      }
   }

   public static Map<String, String> readSettings(String id) {
      return Map.copyOf(FabricSettingDefinitions.read(entry(id)));
   }

   public static void mergeSettings(String id, Map<String, String> values, boolean reload) throws IOException {
      Map<String, String> current = readSettings(id);
      LinkedHashMap<String, String> merged = new LinkedHashMap<>(current);
      merged.putAll(values);
      if (!merged.equals(current)) {
         storeSettings(id, merged);
         if (reload) {
            ModuleBridge.n previous = changes.get(id);
            changes.put(id, new ModuleBridge.n(previous == null ? null : previous.enabled, true));
         }
      }
   }

   public static boolean enabled(String id) {
      entry(id);
      ModuleBridge.n pending = changes.get(id);
      return pending != null && pending.enabled != null ? pending.enabled : ModuleCatalog.requested(id);
   }

   public static void requestEnabled(String id, boolean enabled) {
      entry(id);
      if (changes.size() >= 128 && !changes.containsKey(id)) {
         throw new IllegalStateException("Pending module action limit");
      } else {
         ModuleBridge.n previous = changes.get(id);
         changes.put(id, new ModuleBridge.n(enabled, previous != null && previous.reload));
      }
   }

   static void tickChanges() {
      if (pendingOpen != null) {
         if (!ModuleCatalog.authorized || !ModuleCatalog.menuAllowed() || class_310.method_1551().field_1755 != pendingFrom || ++pendingTicks > 600) {
            pendingOpen = null;
            pendingFrom = null;
         } else if (pages.containsKey(pendingOpen) && pages.get(pendingOpen).generation != pendingGeneration && !changes.containsKey(pendingOpen)) {
            String id = pendingOpen;
            pendingOpen = null;
            pendingFrom = null;
            pendingGeneration = -1L;
            open(id);
         }
      }

      check();
      if (ModuleCatalog.authorized && ModuleCatalog.menuAllowed()) {
         ArrayList<Entry<String, ModuleBridge.n>> pending = new ArrayList<>(changes.entrySet());
         pending.sort(Comparator.comparingInt(value -> Boolean.FALSE.equals(value.getValue().enabled) ? 0 : 1));

         for (Entry<String, ModuleBridge.n> change : pending) {
            JsonObject metadata = entry(change.getKey());
            ModuleBridge.n action = change.getValue();
            boolean requested = ModuleCatalog.requested(change.getKey());
            boolean enabling = Boolean.TRUE.equals(action.enabled) && !requested;
            boolean reloading = action.reload && requested && !Boolean.FALSE.equals(action.enabled);
            if (!enabling && !reloading || ModuleCatalog.canLoad()) {
               changes.remove(change.getKey(), action);
               if (action.enabled != null && requested != action.enabled) {
                  ModuleCatalog.toggle(metadata);
               } else if (reloading) {
                  ModuleCatalog.reconfigure(metadata);
               }
            }
         }
      } else {
         changes.clear();
      }
   }

   public static long revision() {
      check();
      return revision;
   }

   public static boolean available(String id) {
      check();
      return pages.containsKey(id);
   }

   public static String currentOwner() {
      check();
      class_437 screen = class_310.method_1551().field_1755;
      if (screen == null) {
         return null;
      } else {
         ClassLoader owner = screen.getClass().getClassLoader();

         for (Entry<String, ModuleBridge.p> entry : pages.entrySet()) {
            if (entry.getValue().owner == owner) {
               return entry.getKey();
            }
         }

         return null;
      }
   }

   public static void open(String id) {
      check();
      if (FabricProfile.allowed()) {
         FabricProfile.flush();
         ModuleBridge.p page = pages.get(id);
         ModuleBridge.n pending = changes.get(id);
         if (page == null || pending != null && pending.reload) {
            if (supportsEditor(id)) {
               pendingOpen = id;
               pendingFrom = class_310.method_1551().field_1755;
               pendingTicks = 0;
               pendingGeneration = page == null ? -1L : page.generation;
               requestEnabled(id, true);
            }
         } else {
            FabricListener_W.play("OPEN");
            class_310.method_1551().method_1507(Objects.requireNonNull(page.create.get()));
         }
      }
   }

   public static AutoCloseable register(String id, ClassLoader owner, Supplier<class_437> factory) {
      check();
      if (!id.matches("[a-z][a-z0-9_-]{0,63}")) {
         throw new IllegalArgumentException("Invalid page identity");
      } else {
         ModuleBridge.p page = new ModuleBridge.p(Objects.requireNonNull(owner), Objects.requireNonNull(factory), revision + 1L);
         if (pages.putIfAbsent(id, page) != null) {
            throw new IllegalStateException("Module page already owned");
         } else {
            revision++;
            return () -> {
               check();
               if (pages.remove(id, page)) {
                  revision++;
                  class_310 client = class_310.method_1551();
                  if (client.field_1755 != null && client.field_1755.getClass().getClassLoader() == owner) {
                     client.method_1507(menu());
                  }
               }
            };
         }
      }
   }

   private static void check() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Module pages require owner thread");
      }
   }

   private static record n(Boolean enabled, boolean reload) {
   }

   private static record p(ClassLoader owner, Supplier<class_437> create, long generation) {
   }
}
