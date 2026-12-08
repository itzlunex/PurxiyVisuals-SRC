package dev.purxiy.gfx;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10366;
import net.minecraft.class_10444;
import net.minecraft.class_11278;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_7923;
import net.minecraft.class_811;
import net.minecraft.class_308.class_11274;
import org.joml.Matrix4fStack;
import javax.annotation.Nullable;

public final class GfxPurxiyItemPictures {
   private static final int CELL = 64;
   private static final int SIZE = 1024;
   private static final int PER_ROW = 16;
   private static final int CELLS = 256;
   private static final int PER_FRAME = 16;
   private static final Map<String, GfxPurxiyItemPictures.k> SLOTS = new HashMap<>();
   private static final String[] OWNERS = new String[256];
   private static final class_10444 STATE = new class_10444();
   @Nullable
   private static GpuTexture color;
   @Nullable
   private static GpuTexture depth;
   @Nullable
   private static GpuTextureView colorView;
   @Nullable
   private static GpuTextureView depthView;
   @Nullable
   private static class_11278 projection;
   @Nullable
   private static Object models;
   private static long frame = -1L;
   private static int rendered;
   private static int next;
   private static boolean failed;

   private GfxPurxiyItemPictures() {
   }

   public static boolean draw(GfxAlphaDepth c, class_1799 stack, float x, float y, float size) {
      if (!stack.method_7960() && !failed) {
         GfxPurxiyItemPictures.k slot = slot(stack);
         if (slot == null) {
            return false;
         } else {
            int cx = slot.cell % 16 * 64;
            int cy = slot.cell / 16 * 64;
            c.image(
               colorView,
               RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
               true,
               x,
               y,
               size,
               size,
               (float)cx / 1024.0F,
               (float)(1024 - cy) / 1024.0F,
               (float)(cx + 64) / 1024.0F,
               (float)(1024 - cy - 64) / 1024.0F,
               0.0F,
               -1
            );
            return true;
         }
      } else {
         return false;
      }
   }

   private static String key(class_1799 stack) {
      return class_7923.field_41178.method_10221(stack.method_7909()).toString();
   }

   @Nullable
   private static GfxPurxiyItemPictures.k slot(class_1799 stack) {
      long now = GfxPurxiyHUD.get().frame();
      if (now != frame) {
         frame = now;
         rendered = 0;
         checkModels();
      }

      String key = key(stack);
      GfxPurxiyItemPictures.k slot = SLOTS.get(key);
      if (slot != null) {
         slot.used = now;
         return slot;
      } else if (rendered >= 16) {
         return null;
      } else {
         try {
            ensureAtlas();
            int cell = freeCell(now);
            if (cell < 0) {
               return null;
            } else {
               render(stack, cell);
               rendered++;
               slot = new GfxPurxiyItemPictures.k(cell);
               slot.used = now;
               SLOTS.put(key, slot);
               OWNERS[cell] = key;
               return slot;
            }
         } catch (Throwable var6) {
            failed = true;
            RenderBridge.LOGGER.error("Purxiy could not render item pictures for its menu", var6);
            return null;
         }
      }
   }

   private static int freeCell(long now) {
      if (next < 256) {
         return next++;
      } else {
         int oldest = -1;
         long oldestUse = now;

         for (int cell = 0; cell < 256; cell++) {
            GfxPurxiyItemPictures.k slot = OWNERS[cell] == null ? null : SLOTS.get(OWNERS[cell]);
            long used = slot == null ? Long.MIN_VALUE : slot.used;
            if (used < oldestUse) {
               oldestUse = used;
               oldest = cell;
            }
         }

         if (oldest >= 0 && OWNERS[oldest] != null) {
            SLOTS.remove(OWNERS[oldest]);
            OWNERS[oldest] = null;
         }

         return oldest;
      }
   }

   private static void checkModels() {
      Object current = class_310.method_1551().method_1554().method_4743().method_3335(class_2246.field_10340.method_9564());
      if (current != models) {
         models = current;
         SLOTS.clear();
         Arrays.fill(OWNERS, null);
         next = 0;
      }
   }

   private static void ensureAtlas() {
      if (color == null) {
         GpuDevice device = RenderSystem.getDevice();
         int usage = 13;
         color = device.createTexture(() -> "Purxiy item pictures", usage, TextureFormat.RGBA8, 1024, 1024, 1, 1);
         depth = device.createTexture(() -> "Purxiy item pictures depth", 9, TextureFormat.DEPTH32, 1024, 1024, 1, 1);
         colorView = device.createTextureView(color);
         depthView = device.createTextureView(depth);
         device.createCommandEncoder().clearColorAndDepthTextures(color, 0, depth, 1.0);
         projection = new class_11278("Purxiy item pictures", -1000.0F, 1000.0F, true);
      }
   }

   private static void render(class_1799 stack, int cell) {
      class_310 mc = class_310.method_1551();
      int x = cell % 16 * 64;
      int y = cell / 16 * 64;
      CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
      encoder.clearColorAndDepthTextures(color, 0, depth, 1.0, x, 1024 - y - 64, 64, 64);
      class_10444 state = STATE;
      mc.method_65386().method_65598(state, stack, class_811.field_4317, mc.field_1687, null, 0);
      GpuTextureView colorBefore = RenderSystem.outputColorTextureOverride;
      GpuTextureView depthBefore = RenderSystem.outputDepthTextureOverride;
      RenderSystem.outputColorTextureOverride = colorView;
      RenderSystem.outputDepthTextureOverride = depthView;
      RenderSystem.backupProjectionMatrix();
      RenderSystem.setProjectionMatrix(projection.method_71092(1024.0F, 1024.0F), class_10366.field_54954);
      Matrix4fStack modelView = RenderSystem.getModelViewStack();
      modelView.pushMatrix();
      modelView.identity();

      try {
         mc.field_1773.method_71114().method_71034(state.method_65608() ? class_11274.field_60027 : class_11274.field_60026);
         class_4587 pose = new class_4587();
         pose.method_46416((float)x + 32.0F, (float)y + 32.0F, 0.0F);
         pose.method_22905(64.0F, -64.0F, 64.0F);
         RenderSystem.enableScissorForRenderTypeDraws(x, 1024 - y - 64, 64, 64);
         state.method_65604(pose, mc.field_1773.method_72910(), 15728880, class_4608.field_21444, 0);
         mc.field_1773.method_72911().method_73002();
         mc.method_22940().method_23000().method_22993();
      } finally {
         RenderSystem.disableScissorForRenderTypeDraws();
         modelView.popMatrix();
         RenderSystem.restoreProjectionMatrix();
         RenderSystem.outputColorTextureOverride = colorBefore;
         RenderSystem.outputDepthTextureOverride = depthBefore;
      }
   }

   private static final class k {
      final int cell;
      long used;

      k(int cell) {
         this.cell = cell;
      }
   }
}
