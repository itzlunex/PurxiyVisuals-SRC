package dev.purxiy.config;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileTime;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_1011;
import net.minecraft.class_12137;
import net.minecraft.class_310;
import javax.annotation.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.stb.STBIWriteCallback;
import org.lwjgl.stb.STBImageResize;
import org.lwjgl.stb.STBImageWrite;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

final class ConfigJpeg {
   static final Set<String> READABLE = Set.of("png", "jpg", "jpeg", "jfif", "bmp", "gif", "tga");
   private static final Set<String> UNREADABLE = Set.of("webp", "heic", "heif", "avif", "tif", "tiff", "svg");
   private static final int LONG_SIDE = 1280;
   private static final int QUALITY = 88;
   private static final long MAX_BYTES = 62914560L;
   private static final int CARD_SHORT = 300;
   private static final int MAX_TEXTURES = 24;
   private static final float IDLE_SECONDS = 20.0F;
   private static final int BACKDROP = 1183266;
   private static final ExecutorService IO = Executors.newSingleThreadExecutor(runnable -> {
      Thread thread = new Thread(runnable, "Purxiy Config Photos");
      thread.setDaemon(true);
      thread.setPriority(4);
      return thread;
   });
   private static final Map<String, ConfigJpeg.q> SHOWN = new HashMap<>();
   private static final Set<String> LOADING = new HashSet<>();
   private static final Set<String> FAILED = new HashSet<>();
   private static final Set<String> IMPORTING = new HashSet<>();
   private static boolean picking;
   private static float now;

   private ConfigJpeg() {
   }

   @Nullable
   private static String key(ConfigHelper_L e) {
      if (e.photo == null) {
         return null;
      } else {
         return e.mine() ? "mine/" + e.photo : "discover/" + e.code + "-" + e.photo + ".jpg";
      }
   }

   private static Path file(String key) {
      return ConfigLibrary.folder().resolve(key.startsWith("mine/") ? "photos/" + key.substring(5) : key);
   }

   @Nullable
   static byte[] read(ConfigHelper_L entry) {
      String key = key(entry);
      if (key != null && entry.mine()) {
         try {
            return Files.readAllBytes(file(key));
         } catch (IOException var3) {
            return null;
         }
      } else {
         return null;
      }
   }

   static void tick(float time) {
      now = time;

      for (ConfigJpeg.q shown : SHOWN.values()) {
         if (!shown.uploaded && shown.texture != null && time - shown.usedAt < 1.0F) {
            shown.texture.view();
            shown.uploaded = true;
            break;
         }
      }

      if (SHOWN.size() > 0) {
         List<Entry<String, ConfigJpeg.q>> idle = new ArrayList<>();

         for (Entry<String, ConfigJpeg.q> entry : SHOWN.entrySet()) {
            idle.add(entry);
         }

         idle.sort((a, b) -> Float.compare(a.getValue().usedAt, b.getValue().usedAt));
         int over = SHOWN.size() - 24;

         for (Entry<String, ConfigJpeg.q> entry : idle) {
            ConfigJpeg.q shownx = entry.getValue();
            if (over > 0 || time - shownx.usedAt > 20.0F) {
               close(shownx);
               SHOWN.remove(entry.getKey());
               over--;
            }
         }
      }
   }

   private static void close(ConfigJpeg.q shown) {
      if (shown.texture != null) {
         shown.texture.close();
         shown.texture = null;
      }
   }

   @Nullable
   static ConfigJpeg.q get(ConfigHelper_L e, boolean big) {
      String file = key(e);
      if (file == null) {
         return null;
      } else {
         String key = file + (big ? "|big" : "|card");
         ConfigJpeg.q shown = SHOWN.get(key);
         if (shown != null) {
            shown.usedAt = now;
            if (!shown.uploaded) {
               return null;
            } else {
               if (Float.isNaN(shown.readyAt)) {
                  shown.readyAt = now;
               }

               return shown;
            }
         } else {
            if (!LOADING.contains(key) && !FAILED.contains(file)) {
               load(key, file, big, e.mine() ? null : "/api/configs/" + e.code + "/photo?v=" + e.photo);
            }

            return null;
         }
      }
   }

   static boolean has(ConfigHelper_L e) {
      String key = key(e);
      return key != null && !FAILED.contains(key);
   }

   static boolean importing(ConfigHelper_L e) {
      return IMPORTING.contains(e.id);
   }

   static float appear(ConfigHelper_L e, boolean big) {
      ConfigJpeg.q shown = get(e, big);
      if (shown != null && shown.texture != null) {
         float t = Math.min(1.0F, Math.max(0.0F, (now - shown.readyAt) / 0.45F));
         return t * t * (3.0F - 2.0F * t);
      } else {
         return 0.0F;
      }
   }

   static float draw(
      dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_L e, float x, float y, float w, float h, float radius, float zoom, float px, float py, boolean big, ConfigJpeg.y fade, float share
   ) {
      ConfigJpeg.q shown = get(e, big);
      if (shown != null && shown.texture != null && !(w <= 0.0F) && !(h <= 0.0F)) {
         float appear = appear(e, big);
         float box = w / h;
         float uw = 1.0F;
         float vh = 1.0F;
         if (shown.aspect > box) {
            uw = box / shown.aspect;
         } else {
            vh = shown.aspect / box;
         }

         uw /= zoom;
         vh /= zoom;
         float cu = 0.5F + px * (1.0F - uw) * 0.5F;
         float cv = 0.5F + py * (1.0F - vh) * 0.5F;
         float u0 = cu - uw / 2.0F;
         float v0 = cv - vh / 2.0F;
         float u1 = cu + uw / 2.0F;
         float v1 = cv + vh / 2.0F;
         GpuTextureView view = shown.texture.view();
         class_12137 sampler = shown.texture.sampler();
         int white = -1;
         int clear = 16777215;
         c.pushAlpha(appear);
         switch (fade) {
            case BOTTOM: {
               float solid = h * (1.0F - share);
               float vs = v0 + (v1 - v0) * (1.0F - share);
               float over = Math.min(2.0F, h * share);
               c.imageCorners(
                  view, sampler, true, x, y, w, solid + over, u0, v0, u1, vs + (v1 - v0) * over / h, radius, radius, 0.0F, 0.0F, white, white, white, white
               );
               c.imageCorners(view, sampler, true, x, y + solid, w, h - solid, u0, vs, u1, v1, 0.0F, 0.0F, radius, radius, white, white, clear, clear);
               break;
            }
            case LEFT: {
               float melt = w * share;
               float us = u0 + (u1 - u0) * share;
               float over = Math.min(2.0F, melt);
               c.imageCorners(view, sampler, true, x, y, melt, h, u0, v0, us, v1, radius, 0.0F, 0.0F, radius, clear, white, white, clear);
               c.imageCorners(
                  view,
                  sampler,
                  true,
                  x + melt - over,
                  y,
                  w - melt + over,
                  h,
                  us - (u1 - u0) * over / w,
                  v0,
                  u1,
                  v1,
                  0.0F,
                  radius,
                  radius,
                  0.0F,
                  white,
                  white,
                  white,
                  white
               );
               break;
            }
            default:
               c.image(view, sampler, true, x, y, w, h, u0, v0, u1, v1, radius, white);
         }

         c.popAlpha();
         return appear;
      } else {
         return 0.0F;
      }
   }

   private static void load(String key, String file, boolean big, @Nullable String url) {
      LOADING.add(key);
      Path path = file(file);
      Runnable decode = () -> {
         class_1011 image = null;

         try {
            Files.setLastModifiedTime(path, FileTime.fromMillis(System.currentTimeMillis()));
            dev.purxiy.core.image.ImageHelper_N.v pixels = dev.purxiy.core.image.ImageHelper_N.decode(Files.readAllBytes(path), big ? 4096 : 300);
            image = new class_1011(pixels.width(), pixels.height(), false);
            int[] argb = pixels.argb();

            for (int y = 0; y < pixels.height(); y++) {
               for (int x = 0; x < pixels.width(); x++) {
                  image.method_61941(x, y, argb[y * pixels.width() + x]);
               }
            }
         } catch (RuntimeException | IOException var9) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not show the config photo {}: {}", path, var9.toString());
         }

         class_1011 ready = image;
         class_310.method_1551().execute(() -> {
            LOADING.remove(key);
            if (ready == null) {
               FAILED.add(file);
            } else {
               ConfigJpeg.q shown = new ConfigJpeg.q();
               shown.aspect = (float)ready.method_4307() / (float)ready.method_4323();
               shown.texture = dev.purxiy.gfx.texture.TextureTexture.of("config photo", ready);
               shown.usedAt = now;
               ConfigJpeg.q old = SHOWN.put(key, shown);
               if (old != null) {
                  close(old);
               }
            }
         });
      };
      if (url != null && !Files.isRegularFile(path)) {
         ConfigUnknown.bytes(url).whenCompleteAsync((bytes, error) -> {
            if (error == null && bytes != null) {
               try {
                  Files.createDirectories(path.getParent());
                  Path temp = path.resolveSibling(path.getFileName() + ".part");
                  Files.write(temp, bytes);
                  Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
               } catch (IOException var7) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not keep the config photo {}: {}", path, var7.toString());
               }

               decode.run();
            } else {
               class_310.method_1551().execute(() -> {
                  LOADING.remove(key);
                  if (error != null && !ConfigUnknown.unreachable(error)) {
                     FAILED.add(file);
                  }
               });
            }
         }, IO);
      } else {
         IO.execute(decode);
      }
   }

   static void choose(Consumer<Path> done) {
      if (!picking) {
         picking = true;
         Thread thread = new Thread(
            () -> {
               String picked = null;

               try {
                  MemoryStack stack = MemoryStack.stackPush();

                  try {
                     String[] patterns = new String[]{"*.png", "*.jpg", "*.jpeg", "*.jfif", "*.bmp", "*.gif", "*.tga"};
                     PointerBuffer filters = stack.mallocPointer(patterns.length);

                     for (String pattern : patterns) {
                        filters.put(stack.UTF8(pattern));
                     }

                     filters.flip();
                     Path pictures = Path.of(System.getProperty("user.home"), "Pictures");
                     String start = Files.isDirectory(pictures) ? pictures + File.separator : "";
                     picked = TinyFileDialogs.tinyfd_openFileDialog(
                        dev.purxiy.core.i18n.I18n.tr("Choose a photo for this config"), start, filters, dev.purxiy.core.i18n.I18n.tr("Pictures (PNG, JPG)"), false
                     );
                  } catch (Throwable var10) {
                     if (stack != null) {
                        try {
                           stack.close();
                        } catch (Throwable var9) {
                           var10.addSuppressed(var9);
                        }
                     }

                     throw var10;
                  }

                  if (stack != null) {
                     stack.close();
                  }
               } catch (Throwable var11) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not open the file picker", var11);
               }

               String chosen = picked;
               class_310.method_1551().execute(() -> {
                  picking = false;
                  done.accept(chosen != null && !chosen.isBlank() ? Path.of(chosen) : null);
               });
            },
            "Purxiy Photo Picker"
         );
         thread.setDaemon(true);
         thread.start();
      }
   }

   static boolean picture(Path path) {
      String extension = extension(path);
      return READABLE.contains(extension) || UNREADABLE.contains(extension);
   }

   private static String extension(Path path) {
      String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
      int dot = name.lastIndexOf(46);
      return dot < 0 ? "" : name.substring(dot + 1);
   }

   static void importPicture(ConfigHelper_L entry, Path source, BiConsumer<String, String> done) {
      if (!READABLE.contains(extension(source))) {
         done.accept(null, "This kind of picture is not supported. Use a PNG or a JPG.");
      } else {
         IMPORTING.add(entry.id);
         IO.execute(() -> {
            try {
               if (Files.size(source) > 62914560L) {
                  finish(entry, null, "That picture is too large. Use one under 60 MB.", done);
                  return;
               }

               encode(entry, Files.readAllBytes(source), done);
            } catch (IOException var4) {
               finish(entry, null, "That picture could not be read. Try another PNG or JPG.", done);
            }
         });
      }
   }

   static void importBytes(ConfigHelper_L entry, byte[] bytes, BiConsumer<String, String> done) {
      IMPORTING.add(entry.id);
      IO.execute(() -> encode(entry, bytes, done));
   }

   private static void encode(ConfigHelper_L entry, byte[] bytes, BiConsumer<String, String> done) {
      try {
         dev.purxiy.core.image.ImageHelper_N.v pixels = dev.purxiy.core.image.ImageHelper_N.decode(bytes, 960);
         int w = pixels.width();
         int h = pixels.height();
         if (Math.min(w, h) < 16) {
            finish(entry, null, "That picture is too small for a photo.", done);
            return;
         }

         float scale = Math.min(1.0F, 1280.0F / (float)Math.max(w, h));
         int ow = Math.max(16, Math.round((float)w * scale));
         int oh = Math.max(16, Math.round((float)h * scale));
         ByteBuffer rgb = MemoryUtil.memAlloc(w * h * 3);
         ByteBuffer out = MemoryUtil.memAlloc(ow * oh * 3);

         byte[] jpeg;
         try {
            int[] argb = pixels.argb();

            for (int c : argb) {
               int a = c >>> 24;
               rgb.put((byte)blend(c >> 16 & 0xFF, 18, a));
               rgb.put((byte)blend(c >> 8 & 0xFF, 14, a));
               rgb.put((byte)blend(c & 0xFF, 34, a));
            }

            rgb.flip();
            if (ow == w && oh == h) {
               MemoryUtil.memCopy(rgb, out);
            } else if (!STBImageResize.stbir_resize_uint8(rgb, w, h, 0, out, ow, oh, 0, 3)) {
               throw new IOException("resize failed");
            }

            ByteArrayOutputStream written = new ByteArrayOutputStream(262144);
            STBIWriteCallback sink = STBIWriteCallback.create((context, data, size) -> {
               ByteBuffer chunk = STBIWriteCallback.getData(data, size);
               byte[] part = new byte[size];
               chunk.get(part);
               written.write(part, 0, size);
            });

            try {
               if (STBImageWrite.stbi_write_jpg_to_func(sink, 0L, ow, oh, 3, out, 88) == 0) {
                  throw new IOException("JPEG encoding failed");
               }
            } catch (Throwable var24) {
               if (sink != null) {
                  try {
                     sink.close();
                  } catch (Throwable var23) {
                     var24.addSuppressed(var23);
                  }
               }

               throw var24;
            }

            if (sink != null) {
               sink.close();
            }

            jpeg = written.toByteArray();
         } finally {
            MemoryUtil.memFree(rgb);
            MemoryUtil.memFree(out);
         }

         String var27 = entry.id.substring(0, Math.min(8, entry.id.length())) + "-" + hash(jpeg).substring(0, 12) + ".jpg";
         Path target = ConfigLibrary.photos().resolve(var27);
         Files.createDirectories(target.getParent());
         Path temp = target.resolveSibling(var27 + ".tmp");
         Files.write(temp, jpeg);
         Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
         finish(entry, var27, null, done);
      } catch (RuntimeException | IOException var26) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not read a picture for config {}: {}", entry.name, var26.toString());
         finish(entry, null, "That picture could not be read. Try another PNG or JPG.", done);
      }
   }

   private static int blend(int c, int under, int alpha) {
      return (c * alpha + under * (255 - alpha) + 127) / 255;
   }

   private static void finish(ConfigHelper_L entry, @Nullable String file, @Nullable String problem, BiConsumer<String, String> done) {
      class_310.method_1551().execute(() -> {
         IMPORTING.remove(entry.id);
         done.accept(file, problem);
      });
   }

   static void adopt(ConfigHelper_L online, ConfigHelper_L copy) {
      String key = key(online);
      if (key != null) {
         Path cached = file(key);
         String url = "/api/configs/" + online.code + "/photo?v=" + online.photo;
         IMPORTING.add(copy.id);
         IO.execute(() -> {
            try {
               byte[] bytes = Files.isRegularFile(cached) ? Files.readAllBytes(cached) : ConfigUnknown.bytes(url).join();
               encode(copy, bytes, (file, problem) -> {
                  if (file != null) {
                     copy.photo = file;
                     ConfigMyConfig.persist();
                  }
               });
            } catch (RuntimeException | IOException var5) {
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not bring the photo of {} along: {}", online.name, var5.toString());
               finish(copy, null, null, (file, problem) -> {
               });
            }
         });
      }
   }

   private static String hash(byte[] bytes) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   static void tidy(List<ConfigHelper_L> library) {
      Set<String> used = new HashSet<>();

      for (ConfigHelper_L entry : library) {
         if (entry.photo != null) {
            used.add(entry.photo);
         }
      }

      IO.execute(() -> {
         long day = 86400000L;
         long now = System.currentTimeMillis();
         sweep(ConfigLibrary.photos(), name -> !used.contains(name), now - day);
         sweep(ConfigLibrary.discover(), name -> true, now - 14L * day);
      });
   }

   private static void sweep(Path dir, Predicate<String> unused, long before) {
      if (Files.isDirectory(dir)) {
         try (Stream<Path> files = Files.list(dir)) {
            Iterator<Path> it = files.iterator();

            while (it.hasNext()) {
               Path path = it.next();
               String name = path.getFileName().toString();

               try {
                  if (Files.isRegularFile(path) && unused.test(name) && Files.getLastModifiedTime(path).toMillis() < before) {
                     Files.delete(path);
                  }
               } catch (IOException var10) {
               }
            }
         } catch (IOException var12) {
         }
      }
   }

   static final class q {
      @Nullable
      private dev.purxiy.gfx.texture.TextureTexture texture;
      float aspect = 1.0F;
      float readyAt = Float.NaN;
      float usedAt;
      boolean uploaded;
   }

   static enum y {
      NONE,
      BOTTOM,
      LEFT;
   }
}
