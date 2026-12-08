package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.shaders.ShaderType;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.ShaderPreprocessorAccess;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3262;
import net.minecraft.class_3298;
import net.minecraft.class_3300;

public final class MixinSHA256 {
   private static final Map<Long, MixinSHA256.i> owners = new LinkedHashMap<>();
   private static final Map<class_2960, String> published = new HashMap<>();
   private static long sequence;

   private MixinSHA256() {
   }

   private static void check() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Shader source owner thread");
      }
   }

   public static int owners() {
      check();
      return owners.size();
   }

   public static int cachedOwnedShaders() {
      check();
      return MixinPipeline.cachedShaders(published.keySet());
   }

   public static AutoCloseable install(ModuleContext context, List<String> paths) throws Exception {
      check();
      if (owners.size() < 128 && !paths.isEmpty() && paths.size() <= 256) {
         LinkedHashSet<class_2960> ids = new LinkedHashSet<>();
         HashMap<class_2960, String> hashes = new HashMap<>();

         for (String path : paths) {
            if (!path.matches("shaders/(core|include)/[a-z0-9_./-]+\\.(vsh|fsh|glsl)") || path.contains("..") || path.contains("//")) {
               throw new IllegalArgumentException("Unsafe shader resource path");
            }

            class_2960 id = RenderBridge.id(path);
            if (!ids.add(id)) {
               throw new IllegalArgumentException("Duplicate shader resource");
            }

            byte[] bytes = read(context, path);

            try {
               hashes.put(id, HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)));
            } finally {
               Arrays.fill(bytes, (byte)0);
            }

            if (published.containsKey(id) && !published.get(id).equals(hashes.get(id))) {
               throw new IllegalStateException("Changed shader requires a client restart");
            }
         }

         if ((long)published.size() + hashes.keySet().stream().filter(idx -> !published.containsKey(idx)).count() > 2048L) {
            throw new IllegalStateException("Shader catalog limit");
         } else {
            long identity = ++sequence;
            published.putAll(hashes);
            owners.put(identity, new MixinSHA256.i(context, Set.copyOf(ids), new HashMap<>()));
            return () -> {
               check();
               MixinSHA256.i old = owners.remove(identity);
               if (old != null) {
                  old.compiled().clear();
                  HashSet<class_2960> retained = new HashSet<>();

                  for (MixinSHA256.i active : owners.values()) {
                     retained.addAll(active.paths());
                  }

                  MixinPipeline.releaseShaders(old.paths(), retained);
               }
            };
         }
      } else {
         throw new IllegalArgumentException("Shader resource limits");
      }
   }

   private static byte[] read(ModuleContext context, String path) throws IOException {
      byte[] var4;
      try (InputStream input = context.resource("assets/purxiy/" + path)) {
         if (input == null) {
            throw new FileNotFoundException("Missing owned shader resource");
         }

         byte[] bytes = input.readNBytes(262145);
         if (bytes.length > 262144) {
            Arrays.fill(bytes, (byte)0);
            throw new IOException("Shader size limit");
         }

         var4 = bytes;
      }

      return var4;
   }

   private static InputStream open(long identity, String path) throws IOException {
      check();
      MixinSHA256.i owner = owners.get(identity);
      if (owner == null) {
         throw new IOException("Shader owner closed");
      } else {
         return new ByteArrayInputStream(read(owner.context(), path));
      }
   }

   public static String shader(class_2960 name, ShaderType type) {
      check();
      if (!name.method_12836().equals("purxiy")) {
         return null;
      } else {
         String extension = type == ShaderType.VERTEX ? ".vsh" : ".fsh";
         class_2960 file = RenderBridge.id("shaders/" + name.method_12832() + extension);
         MixinSHA256.i selected = null;

         for (MixinSHA256.i owner : owners.values()) {
            if (owner.paths().contains(file)) {
               selected = owner;
               break;
            }
         }

         if (selected == null) {
            return null;
         } else {
            String key = name + ":" + type;
            if (selected.compiled().containsKey(key)) {
               return selected.compiled().get(key);
            } else {
               try {
                  class_3300 manager = class_310.method_1551().method_1478();
                  HashMap<class_2960, class_3298> resources = new HashMap<>(manager.method_14488("shaders/include", id -> id.method_12832().endsWith(".glsl")));
                  class_3262 source = ((class_3298)manager.method_14486(RenderBridge.id("shaders/include/frame.glsl")).orElseThrow()).method_45304();

                  for (Entry<Long, MixinSHA256.i> row : owners.entrySet()) {
                     long identity = row.getKey();

                     for (class_2960 path : row.getValue().paths()) {
                        resources.put(path, new class_3298(source, () -> open(identity, path.method_12832())));
                     }
                  }

                  byte[] bytes = read(selected.context(), file.method_12832());

                  String value;
                  try {
                     value = String.join(
                        "", ShaderPreprocessorAccess.purxiy$preprocessor(resources, file).method_34229(new String(bytes, StandardCharsets.UTF_8))
                     );
                  } finally {
                     Arrays.fill(bytes, (byte)0);
                  }

                  selected.compiled().put(key, value);
                  return value;
               } catch (Exception var19) {
                  throw new IllegalStateException("Owned shader preprocessing failed", var19);
               }
            }
         }
      }
   }

   private static record i(ModuleContext context, Set<class_2960> paths, Map<String, String> compiled) {
   }
}
