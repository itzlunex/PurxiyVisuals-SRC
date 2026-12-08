package dev.purxiy.core.iris;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.class_3298;
import org.lwjgl.system.MemoryUtil;

public final class IrisHelper_A {
   private IrisHelper_A() {
   }

   public static InputStream open(String name) throws IOException {
      if (name.startsWith("assets/purxiy/") && !name.contains("..") && !name.contains("\\")) {
         String relative = name.substring("assets/purxiy/".length());
         if (relative.matches("[a-z0-9_./-]+")) {
            Optional<class_3298> owned = MixinVisualAssetSizeLimit.resource(RenderBridge.id(relative));
            if (owned.isPresent()) {
               return owned.get().method_14482();
            }
         }

         InputStream stream = IrisHelper_A.class.getResourceAsStream("/" + name);
         if (stream == null) {
            throw new IOException("Missing renderer resource: " + name);
         } else {
            return stream;
         }
      } else {
         throw new IOException("Invalid renderer resource");
      }
   }

   public static byte[] bytes(String name) throws IOException {
      byte[] var3;
      try (InputStream stream = open(name)) {
         byte[] bytes = stream.readNBytes(8388609);
         if (bytes.length > 8388608) {
            throw new IOException("Renderer resource exceeds size limit");
         }

         var3 = bytes;
      }

      return var3;
   }

   public static ByteBuffer direct(String name) throws IOException {
      byte[] bytes = bytes(name);
      return MemoryUtil.memAlloc(bytes.length).put(bytes).flip();
   }
}
