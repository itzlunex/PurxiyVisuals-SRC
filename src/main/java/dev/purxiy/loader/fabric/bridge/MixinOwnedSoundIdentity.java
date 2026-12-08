package dev.purxiy.loader.fabric.bridge;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.OwnedSoundAccess;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1110;
import net.minecraft.class_1111;
import net.minecraft.class_1115;
import net.minecraft.class_1144;
import net.minecraft.class_1146;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_1111.class_1112;

public final class MixinOwnedSoundIdentity {
   private static final Map<Long, Map<class_2960, MixinOwnedSoundIdentity.s>> owners = new LinkedHashMap<>();
   private static final Gson GSON = new GsonBuilder().registerTypeAdapter(class_1110.class, new class_1115()).create();
   private static long sequence;

   private MixinOwnedSoundIdentity() {
   }

   private static void owner() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Sound registry owner thread");
      }
   }

   public static int owners() {
      owner();
      return owners.size();
   }

   public static AutoCloseable install(ModuleContext context, String descriptor) throws IOException {
      owner();

      JsonObject json;
      try (
         InputStream stream = context.resource(descriptor);
         InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
      ) {
         json = JsonParser.parseReader(reader).getAsJsonObject();
      }

      if (!json.isEmpty() && json.size() <= 256 && owners.size() < 128) {
         LinkedHashMap<class_2960, MixinOwnedSoundIdentity.s> prepared = new LinkedHashMap<>();

         for (Entry<String, JsonElement> row : json.entrySet()) {
            if (!row.getKey().matches("[a-z0-9_.-]{1,96}")) {
               throw new IllegalArgumentException("Owned sound identity");
            }

            class_2960 id = RenderBridge.id(row.getKey());

            for (Map<class_2960, MixinOwnedSoundIdentity.s> existing : owners.values()) {
               if (existing.containsKey(id)) {
                  throw new IllegalStateException("Sound event already owned");
               }
            }

            class_1110 registration = (class_1110)GSON.fromJson(row.getValue(), class_1110.class);
            if (registration.method_4761().isEmpty() || registration.method_4761().size() > 64) {
               throw new IllegalArgumentException("Owned sound file count");
            }

            class_1146 event = new class_1146(id, registration.method_4762());

            for (class_1111 sound : registration.method_4761()) {
               if (sound.method_4768() != class_1112.field_5474
                  || !sound.method_4767().method_12836().equals("purxiy")
                  || MixinVisualAssetSizeLimit.resource(sound.method_4766()).isEmpty()) {
                  throw new IllegalArgumentException("Sound must refer to its admitted private file");
               }

               event.method_4885(sound);
            }

            prepared.put(id, new MixinOwnedSoundIdentity.s(event, List.copyOf(registration.method_4761())));
         }

         OwnedSoundAccess access = (OwnedSoundAccess)class_310.method_1551().method_1483();
         if (prepared.keySet().stream().anyMatch(access.purxiy$events()::containsKey)) {
            throw new IllegalStateException("An existing sound event cannot be replaced by a payload");
         } else {
            long identity = ++sequence;
            owners.put(identity, Map.copyOf(prepared));
            bind(prepared);
            return () -> {
               owner();
               Map<class_2960, MixinOwnedSoundIdentity.s> removed = owners.remove(identity);
               if (removed != null) {
                  class_1144 sounds = class_310.method_1551().method_1483();
                  OwnedSoundAccess current = (OwnedSoundAccess)sounds;
                  removed.forEach((idx, registration) -> {
                     sounds.method_4875(idx, null);
                     current.purxiy$events().remove(idx, registration.event());

                     for (class_1111 file : registration.files()) {
                        current.purxiy$files().remove(file.method_4766());
                     }
                  });
               }
            };
         }
      } else {
         throw new IllegalArgumentException("Owned sound catalog limit");
      }
   }

   private static void bind(Map<class_2960, MixinOwnedSoundIdentity.s> registrations) {
      OwnedSoundAccess access = (OwnedSoundAccess)class_310.method_1551().method_1483();
      registrations.forEach((id, registration) -> {
         access.purxiy$events().put(id, registration.event());

         for (class_1111 file : registration.files()) {
            access.purxiy$files().put(file.method_4766(), MixinVisualAssetSizeLimit.resource(file.method_4766()).orElseThrow());
         }
      });
   }

   public static void reload() {
      owner();

      for (Map<class_2960, MixinOwnedSoundIdentity.s> registration : owners.values()) {
         bind(registration);
      }
   }

   private static record s(class_1146 event, List<class_1111> files) {
   }
}
