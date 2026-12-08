package dev.purxiy.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class ConfigTags {
   private static final Pattern CODE = Pattern.compile("^\\s*(\\d{5})\\s*$");
   private static final Map<String, ConfigTags.b> MADE = new HashMap<>();

   private ConfigTags() {
   }

   @Nullable
   static String code(@Nullable String text) {
      if (text == null) {
         return null;
      } else {
         Matcher m = CODE.matcher(text);
         return m.matches() ? m.group(1) : null;
      }
   }

   @Nullable
   static ConfigTags.b known(ConfigHelper_L entry) {
      ConfigTags.b code = MADE.get(entry.id);
      return code != null && code.edited() == entry.edited && code.expiresAt() > System.currentTimeMillis() + 60000L ? code : null;
   }

   static void create(ConfigHelper_L entry, BiConsumer<ConfigTags.b, String> done) {
      long edited = entry.edited;
      JsonObject body = ConfigMyConfig.body(entry);
      body.remove("v");
      JsonArray tags = new JsonArray();

      for (String tag : ConfigAmbience.of(entry.modules)) {
         tags.add(tag);
      }

      body.add("tags", tags);
      if (!body.has("settings")) {
         body.add("settings", new JsonObject());
      }

      ConfigUnknown.call("POST", "/api/share", body, ConfigLibrary.token()).whenComplete((json, error) -> main(() -> {
            if (error != null) {
               done.accept(null, problem(error));
            } else {
               try {
                  ConfigTags.b code = new ConfigTags.b(json.get("code").getAsString(), json.get("expiresAt").getAsLong(), edited);
                  MADE.put(entry.id, code);
                  done.accept(code, null);
               } catch (RuntimeException var7x) {
                  done.accept(null, "error");
               }
            }
         }));
   }

   static void fetch(String code, BiConsumer<ConfigHelper_L, String> done) {
      ConfigUnknown.call("GET", "/api/share/" + code, null, null).whenComplete((json, error) -> main(() -> {
            if (error != null) {
               done.accept(null, problem(error));
            } else {
               ConfigHelper_L entry = json.get("config") instanceof JsonObject config ? ConfigMyConfig.decode(config.toString(), ConfigHelper_L.t.PASTED, dev.purxiy.core.i18n.I18n.tr("Shared config")) : null;
               done.accept(entry, entry == null ? "error" : null);
            }
         }));
   }

   private static String problem(Throwable error) {
      return ConfigUnknown.unreachable(error) ? "offline" : Objects.requireNonNullElse(ConfigUnknown.refusal(error), "error");
   }

   private static void main(Runnable task) {
      class_310.method_1551().execute(task);
   }

   static record b(String code, long expiresAt, long edited) {
   }
}
