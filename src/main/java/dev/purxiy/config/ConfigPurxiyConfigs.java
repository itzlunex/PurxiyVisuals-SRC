package dev.purxiy.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class ConfigPurxiyConfigs {
   private static final long REFRESH_MS = 30000L;
   private static final long[] BACKOFF = new long[]{3000L, 8000L, 20000L, 45000L, 90000L};
   private static final ScheduledExecutorService TIMER = Executors.newSingleThreadScheduledExecutor(runnable -> {
      Thread thread = new Thread(runnable, "Purxiy Configs");
      thread.setDaemon(true);
      return thread;
   });
   private static final List<ConfigHelper_L> COMMUNITY = new ArrayList<>();
   private static final Map<String, ConfigHelper_L> BY_CODE = new HashMap<>();
   private static ConfigPurxiyConfigs.b state = ConfigPurxiyConfigs.b.IDLE;
   private static boolean listing;
   private static long listedAt;
   private static boolean busy;
   @Nullable
   private static String working;
   private static boolean reconciled;
   private static int failures;
   private static long retryAt;
   private static boolean timerSet;
   private static final Map<String, String> REFUSED = new HashMap<>();
   private static final Deque<String[]> NOTICES = new ArrayDeque<>();

   private ConfigPurxiyConfigs() {
   }

   private static void main(Runnable task) {
      class_310.method_1551().execute(task);
   }

   @Nullable
   static String[] notice() {
      return NOTICES.poll();
   }

   private static void tell(String icon, String text) {
      if (NOTICES.size() < 6) {
         NOTICES.add(new String[]{icon, text});
      }
   }

   static ConfigPurxiyConfigs.g status(ConfigHelper_L entry) {
      if (REFUSED.containsKey(entry.id) && REFUSED.get(entry.id).equals(signature(entry))) {
         return ConfigPurxiyConfigs.g.REFUSED;
      } else if (!entry.unsynced()) {
         return ConfigPurxiyConfigs.g.ONLINE;
      } else if (busy && entry.id.equals(working)) {
         return ConfigPurxiyConfigs.g.SENDING;
      } else {
         return failures > 0 ? ConfigPurxiyConfigs.g.WAITING : ConfigPurxiyConfigs.g.SENDING;
      }
   }

   static boolean unreachable() {
      return failures > 0 || state == ConfigPurxiyConfigs.b.OFFLINE;
   }

   private static String signature(ConfigHelper_L entry) {
      return entry.edited + "|" + entry.photo;
   }

   static void kick() {
      if (!busy) {
         long now = System.currentTimeMillis();
         if (now < retryAt) {
            later(retryAt - now);
         } else {
            List<ConfigHelper_L> shared = ConfigMyConfig.shared();
            String unpublish = ConfigMyConfig.nextUnpublish();
            boolean pending = unpublish != null;

            for (ConfigHelper_L entry : shared) {
               pending |= entry.unsynced() && !refused(entry);
            }

            if (!pending) {
               long due = ConfigMyConfig.unpublishDue();
               if (due != Long.MAX_VALUE) {
                  later(due - now);
               }
            } else if (!reconciled) {
               reconcile();
            } else if (unpublish != null) {
               unpublish(unpublish);
            } else {
               for (ConfigHelper_L entry : shared) {
                  if (entry.unsynced() && !refused(entry)) {
                     push(entry);
                     return;
                  }
               }
            }
         }
      }
   }

   private static boolean refused(ConfigHelper_L entry) {
      return signature(entry).equals(REFUSED.get(entry.id));
   }

   private static void later(long delay) {
      if (!timerSet) {
         timerSet = true;
         TIMER.schedule(() -> main(() -> {
               timerSet = false;
               kick();
            }), Math.max(50L, delay), TimeUnit.MILLISECONDS);
      }
   }

   private static void run(@Nullable String id, CompletableFuture<JsonObject> call, BiConsumer<JsonObject, Throwable> done) {
      busy = true;
      working = id;
      call.whenComplete((json, error) -> main(() -> {
            busy = false;
            working = null;
            if (error != null && ConfigUnknown.unreachable(error)) {
               failures++;
               retryAt = System.currentTimeMillis() + BACKOFF[Math.min(BACKOFF.length - 1, failures - 1)];
               later(retryAt - System.currentTimeMillis());
            } else {
               failures = 0;
               retryAt = 0L;

               try {
                  done.accept(json, error);
               } catch (RuntimeException var4) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Configs: could not take in the server's answer", var4);
               }

               kick();
            }
         }));
   }

   private static void reconcile() {
      run(null, ConfigUnknown.call("GET", "/api/configs/mine", null, ConfigLibrary.token()), (json, error) -> {
         if (error != null) {
            reconciled = true;
         } else {
            reconciled = true;
            Set<String> online = new HashSet<>();

            for (JsonElement view : array(json, "configs")) {
               online.add(view.getAsJsonObject().get("code").getAsString());
            }

            Set<String> known = new HashSet<>();

            for (ConfigHelper_L entry : ConfigMyConfig.mine()) {
               if (entry.code != null) {
                  known.add(entry.code);
               }
            }

            for (ConfigHelper_L entryx : new ArrayList<>(ConfigMyConfig.shared())) {
               if (entryx.code != null && entryx.synced > 0L && !online.contains(entryx.code)) {
                  ConfigMyConfig.lost(entryx);
                  tell("cloud-off", "“" + entryx.name + "” is no longer online");
               }
            }

            for (String code : online) {
               if (!known.contains(code)) {
                  ConfigMyConfig.forget(code);
               }
            }
         }
      });
   }

   private static void unpublish(String code) {
      run(null, ConfigUnknown.call("DELETE", "/api/configs/" + code, null, ConfigLibrary.token()), (json, error) -> ConfigMyConfig.unpublished(code));
   }

   private static void push(ConfigHelper_L entry) {
      long edited = entry.edited;
      String photo = entry.photo;
      String token = ConfigLibrary.token();
      if (entry.code == null) {
         run(entry.id, ConfigUnknown.call("POST", "/api/configs", payload(entry), token), (json, error) -> {
            if (error != null) {
               refusedBy(entry, error);
            } else {
               JsonObject view = json.getAsJsonObject("config");
               entry.code = view.get("code").getAsString();
               entry.synced = edited;
               entry.syncedPhoto = null;
               entry.likes = view.get("likes").getAsInt();
               entry.downloads = view.get("downloads").getAsInt();
               ConfigMyConfig.persist();
            }
         });
      } else if (entry.synced != edited) {
         run(entry.id, ConfigUnknown.call("PUT", "/api/configs/" + entry.code, payload(entry), token), (json, error) -> {
            if (error != null) {
               refusedBy(entry, error);
            } else {
               entry.synced = edited;
               ConfigMyConfig.persist();
            }
         });
      } else if (photo != null) {
         byte[] jpeg = ConfigJpeg.read(entry);
         if (jpeg == null) {
            entry.photo = null;
            ConfigMyConfig.changed(entry);
            return;
         }

         run(entry.id, ConfigUnknown.photo(entry.code, jpeg, token), (json, error) -> {
            if (error != null) {
               refusedBy(entry, error);
            } else {
               entry.syncedPhoto = photo;
               ConfigMyConfig.persist();
            }
         });
      } else {
         run(entry.id, ConfigUnknown.call("DELETE", "/api/configs/" + entry.code + "/photo", null, token), (json, error) -> {
            if (error != null) {
               refusedBy(entry, error);
            } else {
               entry.syncedPhoto = null;
               ConfigMyConfig.persist();
            }
         });
      }
   }

   private static void refusedBy(ConfigHelper_L entry, Throwable error) {
      String code = ConfigUnknown.refusal(error);
      if ("not_found".equals(code) && entry.code != null) {
         ConfigMyConfig.lost(entry);
         tell("cloud-off", "“" + entry.name + "” is no longer online");
      } else if ("slots_full".equals(code)) {
         if (reconciled) {
            reconciled = false;
            REFUSED.put(entry.id, signature(entry));
            ConfigMyConfig.unshare(entry);
            tell("circle-alert", "All your online slots are taken: “" + entry.name + "” stays offline");
         }
      } else {
         REFUSED.put(entry.id, signature(entry));
         String var4 = code == null ? "" : code;

         String why = switch (var4) {
            case "too_large" -> "too large to share";
            case "not_jpeg", "photo_size" -> "its photo could not be sent";
            default -> "the server would not take it";
         };
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Configs: the server refused {} ({})", entry.name, code);
         tell("circle-alert", "“" + entry.name + "” is not online: " + why);
      }
   }

   private static JsonObject payload(ConfigHelper_L entry) {
      JsonObject json = ConfigMyConfig.body(entry);
      json.remove("v");
      JsonArray tags = new JsonArray();

      for (String tag : ConfigAmbience.of(entry.modules)) {
         tags.add(tag);
      }

      json.add("tags", tags);
      if (!json.has("settings")) {
         json.add("settings", new JsonObject());
      }

      return json;
   }

   static ConfigPurxiyConfigs.b state() {
      return state;
   }

   static List<ConfigHelper_L> community() {
      return Collections.unmodifiableList(COMMUNITY);
   }

   static void refresh(boolean force) {
      long now = System.currentTimeMillis();
      if (!listing && (force || now - listedAt >= 30000L)) {
         if (!force || now - listedAt >= 1500L) {
            listing = true;
            listedAt = now;
            if (COMMUNITY.isEmpty()) {
               state = ConfigPurxiyConfigs.b.LOADING;
            }

            ConfigUnknown.call("GET", "/api/configs", null, ConfigLibrary.token()).whenComplete((json, error) -> main(() -> {
                  listing = false;
                  listedAt = System.currentTimeMillis();
                  if (error == null) {
                     take(json);
                     state = ConfigPurxiyConfigs.b.READY;
                     failures = 0;
                     retryAt = 0L;
                     kick();
                  } else {
                     if (COMMUNITY.isEmpty() || ConfigUnknown.unreachable(error)) {
                        state = ConfigPurxiyConfigs.b.OFFLINE;
                     }
                  }
               }));
         }
      }
   }

   private static void take(JsonObject json) {
      Set<String> featured = new HashSet<>();

      for (JsonElement code : array(json, "featured")) {
         featured.add(code.getAsString());
      }

      List<ConfigHelper_L> list = new ArrayList<>();
      Set<String> seen = new LinkedHashSet<>();

      for (JsonElement element : array(json, "configs")) {
         JsonObject view = element.getAsJsonObject();
         String code = view.get("code").getAsString();
         if (seen.add(code)) {
            ConfigHelper_L entry = BY_CODE.computeIfAbsent(code, c -> fresh(view));
            update(entry, view);
            entry.featured = featured.contains(code);
            list.add(entry);
         }
      }

      BY_CODE.keySet().retainAll(seen);
      COMMUNITY.clear();
      COMMUNITY.addAll(list);

      for (ConfigHelper_L mine : ConfigMyConfig.mine()) {
         ConfigHelper_L online = mine.code == null ? null : BY_CODE.get(mine.code);
         if (online != null && online.own) {
            mine.likes = online.likes;
            mine.downloads = online.downloads;
         }
      }
   }

   private static ConfigHelper_L fresh(JsonObject view) {
      return new ConfigHelper_L(
         view.get("code").getAsString(),
         "",
         "",
         "",
         List.of(),
         new String[0],
         ConfigHelper_L.t.COMMUNITY,
         view.has("createdAt") ? view.get("createdAt").getAsLong() : System.currentTimeMillis(),
         0.5F
      );
   }

   private static void update(ConfigHelper_L e, JsonObject v) {
      e.code = v.get("code").getAsString();
      e.name = ConfigMyConfig.clean(text(v, "name"));
      e.author = text(v, "author");
      e.description = text(v, "description");
      e.hue = v.has("hue") ? Math.max(0.0F, Math.min(1.0F, v.get("hue").getAsFloat())) : 0.5F;
      Set<String> modules = new LinkedHashSet<>();

      for (JsonElement id : array(v, "modules")) {
         modules.add(id.getAsString());
      }

      if (!modules.equals(e.modules)) {
         e.modules.clear();
         e.modules.addAll(modules);
         e.modulesChanged();
      }

      List<String> tags = new ArrayList<>();

      for (JsonElement tag : array(v, "tags")) {
         tags.add(tag.getAsString());
      }

      e.tags = tags.toArray(String[]::new);
      e.photo = v.get("photo") instanceof JsonObject photo ? photo.get("hash").getAsString() : null;
      e.likes = v.has("likes") ? v.get("likes").getAsInt() : 0;
      e.downloads = v.has("downloads") ? v.get("downloads").getAsInt() : 0;
      e.liked = v.has("liked") && v.get("liked").getAsBoolean();
      e.own = v.has("mine") && v.get("mine").getAsBoolean();
      e.added = v.has("added") && v.get("added").getAsBoolean() || ConfigMyConfig.addedFrom(e.code);
      e.edited = v.has("updatedAt") ? v.get("updatedAt").getAsLong() : e.created;
      if (v.get("settings") instanceof JsonObject settings) {
         e.settings = settings;
      }
   }

   static void get(String code, ConfigHelper_L.t source, BiConsumer<ConfigHelper_L, String> done) {
      ConfigUnknown.call("POST", "/api/configs/" + code.toUpperCase(Locale.ROOT) + "/get", null, ConfigLibrary.token()).whenComplete((json, error) -> main(() -> {
            if (error != null) {
               done.accept(null, ConfigUnknown.unreachable(error) ? "offline" : Objects.requireNonNullElse(ConfigUnknown.refusal(error), "error"));
            } else {
               JsonObject view = json.getAsJsonObject("config");
               ConfigHelper_L online = BY_CODE.get(view.get("code").getAsString());
               if (online == null) {
                  online = fresh(view);
               }

               update(online, view);
               online.added = true;
               done.accept(ConfigMyConfig.adopt(online, source), null);
            }
         }));
   }

   static void like(ConfigHelper_L entry, Consumer<String> refused) {
      if (entry.code != null) {
         boolean liked = !entry.liked;
         entry.liked = liked;
         entry.likes = Math.max(0, entry.likes + (liked ? 1 : -1));
         JsonObject body = new JsonObject();
         body.addProperty("liked", liked);
         ConfigUnknown.call("POST", "/api/configs/" + entry.code + "/like", body, ConfigLibrary.token()).whenComplete((json, error) -> main(() -> {
               if (error != null) {
                  if (entry.liked == liked) {
                     entry.liked = !liked;
                     entry.likes = Math.max(0, entry.likes + (liked ? -1 : 1));
                  }

                  String code = ConfigUnknown.refusal(error);
                  if (code != null) {
                     refused.accept(code);
                  }
               } else {
                  JsonObject view = json.getAsJsonObject("config");
                  entry.likes = view.get("likes").getAsInt();
                  entry.liked = view.get("liked").getAsBoolean();
               }
            }));
      }
   }

   static void report(ConfigHelper_L entry, BiConsumer<Boolean, String> done) {
      if (entry.code != null) {
         ConfigUnknown.call("POST", "/api/configs/" + entry.code + "/report", null, ConfigLibrary.token())
            .whenComplete((json, error) -> main(() -> done.accept(error == null, error == null ? null : ConfigUnknown.refusal(error))));
      }
   }

   private static JsonArray array(JsonObject json, String key) {
      return json.get(key) instanceof JsonArray array ? array : new JsonArray();
   }

   private static String text(JsonObject json, String key) {
      JsonElement value = json.get(key);
      return value != null && value.isJsonPrimitive() ? value.getAsString() : "";
   }

   public static void deleteOwn(ConfigHelper_L entry, BiConsumer<Boolean, String> done) {
      if (entry.own && entry.code != null && entry.code.matches("PRX-[A-Z2-9]{4}-[A-Z2-9]{4}")) {
         String code = entry.code;
         ConfigUnknown.call("DELETE", "/api/configs/" + code, null, ConfigLibrary.token()).whenComplete((json, error) -> main(() -> {
               if (error != null && !"not_found".equals(ConfigUnknown.refusal(error))) {
                  done.accept(false, ConfigUnknown.unreachable(error) ? "offline" : ConfigUnknown.refusal(error));
               } else {
                  COMMUNITY.removeIf(e -> code.equals(e.code));
                  BY_CODE.remove(code);

                  for (ConfigHelper_L local : new ArrayList<>(ConfigMyConfig.mine())) {
                     if (code.equals(local.code)) {
                        ConfigMyConfig.lost(local);
                     }
                  }

                  done.accept(true, null);
               }
            }));
      } else {
         done.accept(false, "not_owner");
      }
   }

   static enum b {
      IDLE,
      LOADING,
      READY,
      OFFLINE;
   }

   static enum g {
      ONLINE,
      SENDING,
      WAITING,
      REFUSED;
   }
}
