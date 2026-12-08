package dev.purxiy.core.image;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import dev.purxiy.gfx.texture.TextureTexture;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import javax.imageio.ImageIO;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1011;
import net.minecraft.class_156;
import javax.annotation.Nullable;

public final class ImageLoader {
   private static final Set<String> READABLE = Set.of("png", "jpg", "jpeg", "jfif", "bmp", "gif", "tga");
   private static final Set<String> UNREADABLE = Set.of("webp", "heic", "heif", "avif", "tif", "tiff", "svg");
   private static final int SHORT_SIDE = 640;
   private static final long MAX_BYTES = 62914560L;
   private static final float MAX_ZOOM = 4.0F;
   private static final ExecutorService IO = Executors.newSingleThreadExecutor(runnable -> {
      Thread thread = new Thread(runnable, "Purxiy Photo");
      thread.setDaemon(true);
      thread.setPriority(4);
      return thread;
   });
   @Nullable
   private static TextureTexture texture;
   private static int width = 1;
   private static int height = 1;
   private static float changedAt = -100.0F;
   private static long lastScan;
   private static final AtomicReference<ImageLoader.y> READY = new AtomicReference<>();
   private static volatile boolean scanning;
   private static volatile boolean reading;
   @Nullable
   private static volatile String problem;
   private static final Set<String> FAILED = ConcurrentHashMap.newKeySet();
   private static String handed = "";
   private static boolean scannedOnce;

   private ImageLoader() {
   }

   public static Path folder() {
      return FabricLoader.getInstance().getGameDir().resolve("purxiy").resolve("photo");
   }

   public static void init() {
      IdentityConfig.load();
      requestScan();
   }

   public static void update() {
      ImageLoader.y result = READY.getAndSet(null);
      if (result != null) {
         apply(result);
      }

      if (!scanning && System.nanoTime() - lastScan > 1000000000L) {
         requestScan();
      }
   }

   public static boolean present() {
      update();
      return texture != null;
   }

   public static float changedAt() {
      return changedAt;
   }

   public static boolean busy() {
      return reading;
   }

   @Nullable
   public static String problem() {
      return problem;
   }

   public static float aspect() {
      return (float)width / (float)height;
   }

   private static void requestScan() {
      lastScan = System.nanoTime();
      scanning = true;
      IO.execute(() -> {
         try {
            scan();
         } catch (RuntimeException var4) {
            RenderBridge.LOGGER.error("Could not look for a profile photo", var4);
         } finally {
            scanning = false;
         }
      });
   }

   private static void apply(ImageLoader.y result) {
      if (texture != null) {
         texture.close();
         texture = null;
      }

      if (result.image() != null) {
         width = result.image().method_4307();
         height = result.image().method_4323();
         texture = TextureTexture.of("profile photo", result.image());
         if (result.fresh() || !IdentityConfig.framed) {
            resetFrame();
         }
      }

      changedAt = GfxPurxiyHUD.get().time();
      IdentityConfig.save();
   }

   private static void scan() {
      List<ImageLoader.m> pictures = list(folder());
      String current = IdentityConfig.photo;
      ImageLoader.m chosen = null;
      ImageLoader.m added = null;

      for (ImageLoader.m entry : pictures) {
         if (entry.key().equals(current)) {
            chosen = entry;
         }
      }

      for (ImageLoader.m entryx : pictures) {
         if (entryx != chosen && !FAILED.contains(entryx.key()) && (added == null || entryx.added() > added.added())) {
            added = entryx;
         }
      }

      if (added != null) {
         class_1011 image = read(added);
         if (image != null) {
            IdentityConfig.photo = added.key();
            handed = added.key();
            hand(new ImageLoader.y(added.key(), image, true));

            for (ImageLoader.m entryxx : pictures) {
               if (entryxx != added && READABLE.contains(entryxx.extension())) {
                  moveToPrevious(entryxx.path());
               }
            }

            scannedOnce = true;
            return;
         }
      }

      if (chosen == null) {
         IdentityConfig.photo = "";
         if (!handed.isEmpty() || !scannedOnce) {
            handed = "";
            hand(new ImageLoader.y("", null, false));
         }
      } else if (!chosen.key().equals(handed)) {
         class_1011 image = read(chosen);
         if (image != null) {
            handed = chosen.key();
            hand(new ImageLoader.y(chosen.key(), image, false));
         }
      }

      scannedOnce = true;
   }

   private static void hand(ImageLoader.y result) {
      ImageLoader.y previous = READY.getAndSet(result);
      if (previous != null && previous.image() != null) {
         previous.image().close();
      }
   }

   @Nullable
   private static class_1011 read(ImageLoader.m entry) {
      if (!READABLE.contains(entry.extension())) {
         FAILED.add(entry.key());
         problem = "This kind of picture is not supported. Use a PNG or a JPG.";
         return null;
      } else {
         reading = true;

         Object e;
         try {
            if (Files.size(entry.path()) <= 62914560L) {
               ImageHelper_N.v pixels = ImageHelper_N.decode(Files.readAllBytes(entry.path()), 640);
               class_1011 image = new class_1011(pixels.width(), pixels.height(), false);
               int[] argb = pixels.argb();

               for (int y = 0; y < pixels.height(); y++) {
                  for (int x = 0; x < pixels.width(); x++) {
                     image.method_61941(x, y, argb[y * pixels.width() + x]);
                  }
               }

               problem = null;
               return image;
            }

            FAILED.add(entry.key());
            problem = "That picture is too large. Use one under 60 MB.";
            e = null;
         } catch (RuntimeException | IOException var9) {
            FAILED.add(entry.key());
            problem = "That picture could not be read. Try another PNG or JPG.";
            RenderBridge.LOGGER.warn("Could not read the picture {}: {}", entry.path(), var9.getMessage());
            return null;
         } finally {
            reading = false;
         }

         return (class_1011)e;
      }
   }

   private static List<ImageLoader.m> list(Path dir) {
      List<ImageLoader.m> pictures = new ArrayList<>();
      if (!Files.isDirectory(dir)) {
         return pictures;
      } else {
         try (Stream<Path> files = Files.list(dir)) {
            for (Path path : (Iterable<Path>) files::iterator) {
               String name = path.getFileName().toString();
               if (!name.startsWith(".") && !name.startsWith("~$")) {
                  try {
                     BasicFileAttributes attributes = Files.readAttributes(path, BasicFileAttributes.class);
                     if (attributes.isRegularFile() && attributes.size() != 0L) {
                        ImageLoader.m entry = new ImageLoader.m(
                           path,
                           name,
                           name + "|" + attributes.size() + "|" + attributes.lastModifiedTime().toMillis(),
                           Math.max(attributes.creationTime().toMillis(), attributes.lastModifiedTime().toMillis())
                        );
                        if (READABLE.contains(entry.extension()) || UNREADABLE.contains(entry.extension())) {
                           pictures.add(entry);
                        }
                     }
                  } catch (IOException var9) {
                  }
               }
            }
         } catch (IOException var11) {
            RenderBridge.LOGGER.warn("Could not look into {}: {}", dir, var11.getMessage());
         }

         return pictures;
      }
   }

   private static void moveToPrevious(Path path) {
      try {
         Path previous = Files.createDirectories(path.resolveSibling("previous"));
         Files.move(path, unique(previous, path.getFileName().toString()));
      } catch (IOException var2) {
         RenderBridge.LOGGER.warn("Could not move {} to previous: {}", path, var2.getMessage());
      }
   }

   private static Path unique(Path dir, String name) {
      Path target = dir.resolve(name);
      int dot = name.lastIndexOf(46);
      String stem = dot < 0 ? name : name.substring(0, dot);
      String extension = dot < 0 ? "" : name.substring(dot);

      for (int n = 2; Files.exists(target); n++) {
         target = dir.resolve(stem + " (" + n + ")" + extension);
      }

      return target;
   }

   public static void openFolder() {
      Path dir = folder();

      try {
         Files.createDirectories(dir);
      } catch (IOException var2) {
         RenderBridge.LOGGER.warn("Could not make {}: {}", dir, var2.getMessage());
      }

      class_156.method_668().method_60932(dir);
      lastScan = 0L;
   }

   public static boolean importFiles(List<Path> paths) {
      Path picture = null;

      for (Path path : paths) {
         String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
         int dot = name.lastIndexOf(46);
         String extension = dot < 0 ? "" : name.substring(dot + 1);
         if (Files.isRegularFile(path) && (READABLE.contains(extension) || UNREADABLE.contains(extension))) {
            picture = path;
            break;
         }
      }

      if (picture == null) {
         problem = "That is not a picture. Use a PNG or a JPG.";
         return false;
      } else {
         Path source = picture;
         scanning = true;
         IO.execute(() -> {
            try {
               Path dir = Files.createDirectories(folder());
               Path target = unique(dir, source.getFileName().toString());
               Files.copy(source, target);
               Files.setLastModifiedTime(target, FileTime.from(Instant.now()));
               scan();
            } catch (RuntimeException | IOException var6x) {
               problem = "That picture could not be copied.";
               RenderBridge.LOGGER.warn("Could not copy {} to the photo folder: {}", source, var6x.getMessage());
            } finally {
               scanning = false;
               lastScan = System.nanoTime();
            }
         });
         return true;
      }
   }

   public static void remove() {
      String key = IdentityConfig.photo;
      ImageLoader.y pending = READY.getAndSet(null);
      if (pending != null && pending.image() != null) {
         pending.image().close();
      }

      if (texture != null) {
         texture.close();
         texture = null;
      }

      changedAt = GfxPurxiyHUD.get().time();
      problem = null;
      IO.execute(() -> {
         for (ImageLoader.m entry : list(folder())) {
            if (entry.key().equals(key)) {
               moveToPrevious(entry.path());
            }
         }

         IdentityConfig.photo = "";
         handed = "";
         IdentityConfig.save();
      });
   }

   private static float[] window() {
      float side = (float)Math.min(width, height) / IdentityConfig.zoom;
      float hu = side / 2.0F / (float)width;
      float hv = side / 2.0F / (float)height;
      float cx = clamp(IdentityConfig.centreX, hu, 1.0F - hu);
      float cy = clamp(IdentityConfig.centreY, hv, 1.0F - hv);
      return new float[]{cx - hu, cy - hv, cx + hu, cy + hv};
   }

   public static void pan(float dx, float dy) {
      float side = (float)Math.min(width, height) / IdentityConfig.zoom;
      IdentityConfig.centreX = IdentityConfig.centreX - dx * side / (float)width;
      IdentityConfig.centreY = IdentityConfig.centreY - dy * side / (float)height;
      IdentityConfig.framed = true;
      keepInside();
   }

   public static void zoom(float factor, float fx, float fy) {
      float side = (float)Math.min(width, height) / IdentityConfig.zoom;
      float px = IdentityConfig.centreX + fx * side / (float)width;
      float py = IdentityConfig.centreY + fy * side / (float)height;
      IdentityConfig.zoom = clamp(IdentityConfig.zoom * factor, 1.0F, 4.0F);
      float next = (float)Math.min(width, height) / IdentityConfig.zoom;
      IdentityConfig.centreX = px - fx * next / (float)width;
      IdentityConfig.centreY = py - fy * next / (float)height;
      IdentityConfig.framed = true;
      keepInside();
   }

   public static float zoomLevel() {
      return IdentityConfig.zoom;
   }

   public static void resetFrame() {
      IdentityConfig.zoom = 1.0F;
      IdentityConfig.centreX = 0.5F;
      IdentityConfig.centreY = (float)height > (float)width * 1.05F ? 0.42F : 0.5F;
      IdentityConfig.framed = false;
      keepInside();
   }

   public static boolean framedByHand() {
      return IdentityConfig.framed;
   }

   public static void saveFrame() {
      IdentityConfig.save();
   }

   public static CompletableFuture<String> websitePortrait() {
      String key = IdentityConfig.photo;
      float centerX = IdentityConfig.centreX;
      float centerY = IdentityConfig.centreY;
      float zoom = IdentityConfig.zoom;
      return CompletableFuture.supplyAsync(() -> {
         if (key.isEmpty()) {
            return "";
         } else {
            try {
               for (ImageLoader.m entry : list(folder())) {
                  if (entry.key().equals(key)) {
                     return croppedJpeg(entry, centerX, centerY, zoom);
                  }
               }

               return "";
            } catch (RuntimeException | IOException var6) {
               return null;
            }
         }
      }, IO);
   }

   private static String croppedJpeg(ImageLoader.m entry, float centerX, float centerY, float zoom) throws IOException {
      byte[] bytes;
      try (InputStream input = Files.newInputStream(entry.path())) {
         bytes = input.readNBytes(62914561);
      }

      if ((long)bytes.length > 62914560L) {
         return null;
      } else {
         ImageHelper_N.v pixels = ImageHelper_N.decode(bytes, 640);
         int w = pixels.width();
         int h = pixels.height();
         int side = Math.max(1, Math.round((float)Math.min(w, h) / Math.max(1.0F, zoom)));
         int x = Math.clamp((long)Math.round(centerX * (float)w - (float)side / 2.0F), 0, w - side);
         int y = Math.clamp((long)Math.round(centerY * (float)h - (float)side / 2.0F), 0, h - side);
         BufferedImage crop = new BufferedImage(side, side, 2);
         crop.setRGB(0, 0, side, side, pixels.argb(), y * w + x, w);
         int size = 160;
         BufferedImage thumbnail = new BufferedImage(size, size, 1);
         Graphics2D graphics = thumbnail.createGraphics();

         try {
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            graphics.drawImage(crop, 0, 0, size, size, null);
         } finally {
            graphics.dispose();
         }

         ByteArrayOutputStream jpeg = new ByteArrayOutputStream();
         return ImageIO.write(thumbnail, "jpeg", jpeg) && jpeg.size() <= 32768 ? Base64.getEncoder().encodeToString(jpeg.toByteArray()) : null;
      }
   }

   private static void keepInside() {
      float side = (float)Math.min(width, height) / IdentityConfig.zoom;
      float hu = side / 2.0F / (float)width;
      float hv = side / 2.0F / (float)height;
      IdentityConfig.centreX = clamp(IdentityConfig.centreX, hu, 1.0F - hu);
      IdentityConfig.centreY = clamp(IdentityConfig.centreY, hv, 1.0F - hv);
   }

   public static boolean draw(GfxAlphaDepth c, float x, float y, float size, float radius, int tint) {
      update();
      if (texture == null) {
         return false;
      } else {
         float[] uv = window();
         c.image(texture.view(), texture.sampler(), true, x, y, size, size, uv[0], uv[1], uv[2], uv[3], radius, tint);
         return true;
      }
   }

   public static void drawOrInitial(GfxAlphaDepth c, float cx, float cy, float size, String name) {
      if (!draw(c, cx - size / 2.0F, cy - size / 2.0F, size, size / 2.0F, -1)) {
         initial(c, cx, cy, size, name);
      }
   }

   public static void initial(GfxAlphaDepth c, float cx, float cy, float size, String name) {
      float r = size / 2.0F;
      c.roundRectGradient(cx - r, cy - r, size, size, r, 135.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
      c.roundRectCorners(cx - r, cy - r, size, size, r, 822083583, 352321535, 16777215, 16777215);
      String letter = initialOf(name);
      if (letter.isEmpty()) {
         c.icon("user-round", cx, cy, size * 0.44F, GfxHelper_L.withAlpha(ThemePalette.TEXT, 0.92F));
      } else {
         dev.purxiy.core.i18n.I18n.pause();
         c.text(FontInterRegular.SEMIBOLD, letter, cx, cy + size * 0.02F, size * 0.44F, ThemePalette.TEXT, FontMode2.CENTER, FontMode.MIDDLE);
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   public static String initialOf(String name) {
      int i = 0;

      while (i < name.length()) {
         int cp = name.codePointAt(i);
         if (Character.isLetterOrDigit(cp)) {
            return new String(Character.toChars(cp)).toUpperCase(Locale.ROOT);
         }

         i += Character.charCount(cp);
      }

      return "";
   }

   private static float clamp(float v, float min, float max) {
      return max < min ? (min + max) / 2.0F : (v < min ? min : Math.min(v, max));
   }

   private static record m(Path path, String name, String key, long added) {
      String extension() {
         int dot = this.name.lastIndexOf(46);
         return dot < 0 ? "" : this.name.substring(dot + 1).toLowerCase(Locale.ROOT);
      }
   }

   private static record y(String key, @Nullable class_1011 image, boolean fresh) {
   }
}
