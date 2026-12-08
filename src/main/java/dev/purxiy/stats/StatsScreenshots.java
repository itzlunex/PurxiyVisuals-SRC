package dev.purxiy.stats;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import net.minecraft.class_1011;
import net.minecraft.class_156;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class StatsScreenshots {
   private static final DateTimeFormatter NAME = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH.mm.ss");
   @Nullable
   private static volatile Path saved;
   private static volatile boolean failed;

   private StatsScreenshots() {
   }

   static void capture(float x, float y, float w, float h, float radius, float pixelScale) {
      saved = null;
      failed = false;
      int px = Math.round(x * pixelScale);
      int py = Math.round(y * pixelScale);
      int pw = Math.round(w * pixelScale);
      int ph = Math.round(h * pixelScale);
      float r = radius * pixelScale;
      dev.purxiy.gfx.GfxPurxiyHUD.get().requestScreenshot(frame -> class_156.method_27958().execute(() -> {
            try {
               class_1011 e = frame;

               try {
                  class_1011 card = new class_1011(pw, ph, false);

                  try {
                     int sx = Math.max(0, px);
                     int sy = Math.max(0, py);
                     int cw = Math.min(pw, frame.method_4307() - sx);
                     int ch = Math.min(ph, frame.method_4323() - sy);
                     frame.method_47594(card, sx, sy, 0, 0, cw, ch, false, false);

                     for (int j = 0; j < ph; j++) {
                        for (int i = 0; i < pw; i++) {
                           float cover = coverage((float)i + 0.5F, (float)j + 0.5F, (float)pw, (float)ph, r);
                           int argb = card.method_61940(i, j);
                           int alpha = Math.round((float)(argb >>> 24 & 0xFF) * cover);
                           card.method_61941(i, j, alpha << 24 | argb & 16777215);
                        }
                     }

                     Path dir = class_310.method_1551().field_1697.toPath().resolve("screenshots");
                     Files.createDirectories(dir);
                     Path file = dir.resolve("purxiy-card_" + LocalDateTime.now().format(NAME) + ".png");
                     card.method_4314(file);
                     saved = file;
                     RenderBridge.LOGGER.info("Saved your Purxiy card as {}", file);
                  } catch (Throwable var19) {
                     try {
                        card.close();
                     } catch (Throwable var18) {
                        var19.addSuppressed(var18);
                     }

                     throw var19;
                  }

                  card.close();
               } catch (Throwable var20) {
                  if (frame != null) {
                     try {
                        e.close();
                     } catch (Throwable var17) {
                        var20.addSuppressed(var17);
                     }
                  }

                  throw var20;
               }

               if (frame != null) {
                  frame.close();
               }
            } catch (Exception var21) {
               failed = true;
               RenderBridge.LOGGER.error("Could not save the Purxiy card", var21);
            }
         }));
   }

   @Nullable
   static Path takeSaved() {
      Path path = saved;
      saved = null;
      return path;
   }

   static boolean takeFailed() {
      boolean f = failed;
      failed = false;
      return f;
   }

   static float coverage(float x, float y, float w, float h, float r) {
      float qx = Math.abs(x - w / 2.0F) - (w / 2.0F - r);
      float qy = Math.abs(y - h / 2.0F) - (h / 2.0F - r);
      float outside = (float)Math.hypot((double)Math.max(qx, 0.0F), (double)Math.max(qy, 0.0F)) + Math.min(Math.max(qx, qy), 0.0F) - r;
      return Math.max(0.0F, Math.min(1.0F, 0.5F - outside));
   }
}
