package dev.purxiy.loader.fabric;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.CodeSource;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;

public final class SupportedRuntime {
   private static final Set<String> REQUIRED = Set.of(
      "net.jpountz.lz4.LZ4Factory",
      "com.google.common.collect.ImmutableList",
      "io.netty.buffer.ByteBuf",
      "io.netty.util.Version",
      "io.netty.handler.codec.ByteToMessageDecoder",
      "io.netty.handler.codec.compression.ZlibDecoder",
      "io.netty.handler.codec.http.HttpObjectDecoder",
      "io.netty.handler.ssl.SslHandler",
      "io.netty.resolver.AddressResolver",
      "io.netty.channel.Channel",
      "io.netty.channel.epoll.Epoll",
      "io.netty.channel.kqueue.KQueue",
      "io.netty.channel.unix.Unix",
      "org.apache.logging.log4j.LogManager",
      "org.apache.logging.log4j.core.LoggerContext",
      "org.apache.logging.slf4j.Log4jLoggerFactory"
   );

   private SupportedRuntime() {
   }

   public static void require(JsonObject policy) {
      try {
         Map<String, String> expected = parse(policy);
         HashMap<Path, String> checked = new HashMap<>();

         for (Entry<String, String> item : expected.entrySet()) {
            Class<?> type = Class.forName(item.getKey(), false, SupportedRuntime.class.getClassLoader());
            CodeSource location = type.getProtectionDomain().getCodeSource();
            if (location == null || !location.getLocation().getProtocol().equals("file")) {
               throw new IOException("Unpinned library origin");
            }

            Path file = Path.of(location.getLocation().toURI()).toRealPath();
            String actual = checked.get(file);
            if (actual == null) {
               actual = hash(file);
               checked.put(file, actual);
            }

            if (!actual.equals(item.getValue())) {
               throw new IOException("Unsupported loaded library: " + item.getKey());
            }
         }
      } catch (LinkageError | Exception var9) {
         throw new SupportedRuntime.Refused(var9);
      }
   }

   static Map<String, String> parse(JsonObject policy) throws IOException {
      if (policy != null
         && policy.has("format")
         && policy.get("format").getAsInt() == 1
         && policy.has("id")
         && policy.get("id").getAsString().equals("purxiy-secure-20261114")
         && policy.has("libraries")
         && policy.get("libraries").isJsonObject()) {
         JsonObject libraries = policy.getAsJsonObject("libraries");
         if (!libraries.keySet().equals(REQUIRED)) {
            throw new IOException("Incomplete or unexpected runtime policy");
         } else {
            TreeMap<String, String> result = new TreeMap<>();

            for (String name : REQUIRED) {
               JsonElement value = libraries.get(name);
               if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString() || !value.getAsString().matches("[a-f0-9]{64}")) {
                  throw new IOException("Invalid runtime library digest");
               }

               result.put(name, value.getAsString());
            }

            return Map.copyOf(result);
         }
      } else {
         throw new IOException("Missing secure runtime policy");
      }
   }

   private static String hash(Path path) throws Exception {
      BasicFileAttributes before = Files.readAttributes(path, BasicFileAttributes.class);
      if (before.isRegularFile() && before.size() >= 1L && before.size() <= 33554432L) {
         MessageDigest digest = MessageDigest.getInstance("SHA-256");

         try (InputStream stream = Files.newInputStream(path)) {
            byte[] buffer = new byte[65536];

            int count;
            while ((count = stream.read(buffer)) != -1) {
               digest.update(buffer, 0, count);
            }
         }

         BasicFileAttributes after = Files.readAttributes(path, BasicFileAttributes.class);
         if (before.size() == after.size() && before.lastModifiedTime().equals(after.lastModifiedTime()) && Objects.equals(before.fileKey(), after.fileKey())) {
            return HexFormat.of().formatHex(digest.digest());
         } else {
            throw new IOException("Library changed while checking");
         }
      } else {
         throw new IOException("Library dimensions");
      }
   }

   public static final class Refused extends IllegalStateException {
      private Refused(Throwable cause) {
         super("Purxiy requires the secure Fabric startup configuration. Install the supported Purxiy runtime before starting this build.", cause);
      }
   }
}
