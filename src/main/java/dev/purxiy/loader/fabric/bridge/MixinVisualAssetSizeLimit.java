package dev.purxiy.loader.fabric.bridge;

import dev.purxiy.loader.api.ModuleContext;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3262;
import net.minecraft.class_3298;

public final class MixinVisualAssetSizeLimit {
   private static final Map<class_2960, List<MixinVisualAssetSizeLimit.s>> entries = new HashMap<>();
   private static long sequence;

   private MixinVisualAssetSizeLimit() {
   }

   public static synchronized int owners() {
      return (int)entries.values().stream().flatMap(Collection::stream).map(MixinVisualAssetSizeLimit.s::owner).distinct().count();
   }

   public static AutoCloseable install(ModuleContext context, List<String> paths) throws Exception {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Asset admission requires owner thread");
      } else if (!paths.isEmpty() && paths.size() <= 2048) {
         class_3262 source = ((class_3298)class_310.method_1551().method_1478().method_14486(RenderBridge.id("textures/brand/mark.png")).orElseThrow()).method_45304();
         LinkedHashMap<class_2960, byte[]> pending = new LinkedHashMap<>();
         long expanded = 0L;

         try {
            for (String path : paths) {
               if (path.matches("assets/purxiy/[a-zA-Z0-9_./-]+")
                  && !path.contains("..")
                  && !path.contains("//")
                  && path.matches(".*\\.(png|ogg|json|glsl|vsh|fsh|glb|gltf|bin|obj|mtl|txt|md|vxm|pgv|mcmeta)$")) {
                  class_2960 id = RenderBridge.id(path.substring("assets/purxiy/".length()));
                  if (pending.containsKey(id)) {
                     throw new IllegalArgumentException("Duplicate visual resource");
                  }

                  byte[] bytes;
                  try (InputStream input = context.resource(path)) {
                     bytes = input.readNBytes(8388609);
                  }

                  if (bytes.length <= 8388608 && (expanded += (long)bytes.length) <= 67108864L) {
                     pending.put(id, bytes);
                     continue;
                  }

                  Arrays.fill(bytes, (byte)0);
                  throw new IllegalArgumentException("Visual asset size limit");
               }

               throw new IllegalArgumentException("Unsafe visual resource");
            }

            long identity;
            synchronized (MixinVisualAssetSizeLimit.class) {
               HashMap<class_2960, String> hashes = new HashMap<>();

               for (Entry<class_2960, byte[]> row : pending.entrySet()) {
                  String digest = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(row.getValue()));
                  hashes.put(row.getKey(), digest);

                  for (MixinVisualAssetSizeLimit.s existing : entries.getOrDefault(row.getKey(), List.of())) {
                     if (!existing.digest().equals(digest)) {
                        throw new IllegalStateException("Two active modules supplied conflicting visual assets");
                     }
                  }
               }

               identity = ++sequence;
               pending.forEach((idx, bytesx) -> {
                  ArrayList<MixinVisualAssetSizeLimit.s> next = new ArrayList<>(entries.getOrDefault(idx, List.of()));
                  next.add(new MixinVisualAssetSizeLimit.s(identity, bytesx, hashes.get(idx), source));
                  entries.put(idx, List.copyOf(next));
               });
            }

            pending.clear();
            return () -> {
               if (!class_310.method_1551().method_18854()) {
                  throw new IllegalStateException("Visual resource disposal owner thread");
               } else {
                  synchronized (MixinVisualAssetSizeLimit.class) {
                     Iterator<Entry<class_2960, List<MixinVisualAssetSizeLimit.s>>> iterator = entries.entrySet().iterator();

                     while (iterator.hasNext()) {
                        Entry<class_2960, List<MixinVisualAssetSizeLimit.s>> rowx = iterator.next();
                        ArrayList<MixinVisualAssetSizeLimit.s> keep = new ArrayList<>();

                        for (MixinVisualAssetSizeLimit.s entry : rowx.getValue()) {
                           if (entry.owner() == identity) {
                              Arrays.fill(entry.bytes(), (byte)0);
                           } else {
                              keep.add(entry);
                           }
                        }

                        if (keep.isEmpty()) {
                           iterator.remove();
                        } else {
                           rowx.setValue(List.copyOf(keep));
                        }
                     }
                  }
               }
            };
         } finally {
            pending.values().forEach(bytesx -> Arrays.fill(bytesx, (byte)0));
         }
      } else {
         throw new IllegalArgumentException("Visual asset entry limit");
      }
   }

   private static synchronized InputStream open(class_2960 id, long identity) throws IOException {
      for (MixinVisualAssetSizeLimit.s entry : entries.getOrDefault(id, List.of())) {
         if (entry.owner() == identity) {
            return new ByteArrayInputStream((byte[])entry.bytes().clone());
         }
      }

      throw new IOException("Visual resource owner closed");
   }

   public static synchronized Optional<class_3298> resource(class_2960 id) {
      List<MixinVisualAssetSizeLimit.s> owners = entries.get(id);
      if (owners != null && !owners.isEmpty()) {
         MixinVisualAssetSizeLimit.s entry = owners.getFirst();
         long identity = entry.owner();
         return Optional.of(new class_3298(entry.source(), () -> open(id, identity)));
      } else {
         return Optional.empty();
      }
   }

   private static record s(long owner, byte[] bytes, String digest, class_3262 source) {
   }
}
