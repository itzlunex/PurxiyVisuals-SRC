package dev.purxiy.ui.theme;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.nio.ByteBuffer;
import java.util.Arrays;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class ThemeUniforms {
   public static final int DESIGN = -4944641;
   private static final float GREY = 0.02F;
   private static final double DESIGN_L;
   private static final double DESIGN_C;
   private static final double DESIGN_H;
   private static final ThemeUniforms.v ACCENT = new ThemeUniforms.v();
   private static final ThemeUniforms.v LOGO = new ThemeUniforms.v();
   private static boolean started;
   private static final int[] CACHE_KEYS = new int[2048];
   private static final int[] CACHE_VALUES = new int[2048];
   private static int generation;
   private static int logoGeneration;
   @Nullable
   private static GpuBuffer uniforms;
   @Nullable
   private static ByteBuffer uniformsStaging;
   private static int uniformsFor = Integer.MIN_VALUE;

   private ThemeUniforms() {
   }

   public static int accent() {
      return ACCENT.shown;
   }

   public static int generation() {
      return generation;
   }

   public static int tint(int argb) {
      if (ACCENT.turn.identity) {
         return argb;
      } else {
         int rgb = argb & 16777215;
         int key = rgb | 16777216;
         int mask = CACHE_KEYS.length - 1;
         int slot = rgb * -1640531535 >>> 21 & mask;

         for (int probe = 0; probe < 8; slot = slot + 1 & mask) {
            if (CACHE_KEYS[slot] == key) {
               return argb & 0xFF000000 | CACHE_VALUES[slot];
            }

            if (CACHE_KEYS[slot] == 0) {
               int moved = ACCENT.turn.carry(rgb);
               CACHE_VALUES[slot] = moved;
               CACHE_KEYS[slot] = key;
               return argb & 0xFF000000 | moved;
            }

            probe++;
         }

         return argb & 0xFF000000 | ACCENT.turn.carry(rgb);
      }
   }

   public static int logoTint(int argb) {
      return LOGO.turn.identity ? argb : argb & 0xFF000000 | LOGO.turn.carry(argb & 16777215);
   }

   static int logoGeneration() {
      return logoGeneration;
   }

   static boolean logoMoving() {
      return LOGO.moving;
   }

   static ThemeUniforms.c logoTurn() {
      return LOGO.turn.copy();
   }

   public static void writeLogo(ByteBuffer buffer, int offset) {
      LOGO.turn.write(buffer, offset);
   }

   public static GpuBuffer uniforms() {
      if (uniforms == null) {
         uniforms = RenderSystem.getDevice().createBuffer(() -> "Purxiy theme", 136, 32L);
         uniformsStaging = MemoryUtil.memAlloc(32);
      }

      if (uniformsFor != generation) {
         uniformsFor = generation;
         ACCENT.turn.write(uniformsStaging.clear(), 0);
         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(uniforms.slice(), uniformsStaging.position(0).limit(32));
      }

      return uniforms;
   }

   public static int follow(int designed) {
      return (designed & 16777215) == 11832575 ? designed & 0xFF000000 | ACCENT.shown & 16777215 : tint(designed);
   }

   public static void frame(float dt) {
      if (!started) {
         snap();
      } else {
         if (ACCENT.frame(RenderBridge.accent() | 0xFF000000, dt)) {
            Arrays.fill(CACHE_KEYS, 0);
            generation++;
            ThemePalette.follow();
         }

         if (LOGO.frame(logoTarget(), dt)) {
            logoGeneration++;
         }
      }
   }

   public static void snap() {
      started = true;
      ACCENT.snap(RenderBridge.accent() | 0xFF000000);
      LOGO.snap(logoTarget());
      Arrays.fill(CACHE_KEYS, 0);
      generation++;
      logoGeneration++;
      ThemePalette.follow();
   }

   private static int logoTarget() {
      return RenderBridge.logo();
   }

   private static double yellow(double hue) {
      hue = (hue % 360.0 + 360.0) % 360.0;
      return smoothstep(50.0, 80.0, hue) * (1.0 - smoothstep(105.0, 125.0, hue));
   }

   static double[] lch(int rgb) {
      double r = linear(rgb >> 16 & 0xFF);
      double g = linear(rgb >> 8 & 0xFF);
      double b = linear(rgb & 0xFF);
      double l = Math.cbrt(0.4122214708 * r + 0.5363325363 * g + 0.0514459929 * b);
      double m = Math.cbrt(0.2119034982 * r + 0.6806995451 * g + 0.1073969566 * b);
      double s = Math.cbrt(0.0883024619 * r + 0.2817188376 * g + 0.6299787005 * b);
      double lightness = 0.2104542553 * l + 0.793617785 * m - 0.0040720468 * s;
      double a = 1.9779984951 * l - 2.428592205 * m + 0.4505937099 * s;
      double bb = 0.0259040371 * l + 0.7827717662 * m - 0.808675766 * s;
      double hue = Math.toDegrees(Math.atan2(bb, a));
      return new double[]{lightness, Math.hypot(a, bb), hue < 0.0 ? hue + 360.0 : hue};
   }

   static int fromLch(double lightness, double chroma, double hue) {
      lightness = clamp(lightness, 0.0, 1.0);
      double cos = Math.cos(Math.toRadians(hue));
      double sin = Math.sin(Math.toRadians(hue));
      double[] out = new double[3];
      if (!linear(lightness, chroma * cos, chroma * sin, out)) {
         double low = 0.0;
         double high = chroma;

         for (int i = 0; i < 16; i++) {
            double mid = (low + high) / 2.0;
            if (linear(lightness, mid * cos, mid * sin, out)) {
               low = mid;
            } else {
               high = mid;
            }
         }

         linear(lightness, low * cos, low * sin, out);
      }

      return 0xFF000000 | encode(out[0]) << 16 | encode(out[1]) << 8 | encode(out[2]);
   }

   private static boolean linear(double lightness, double a, double b, double[] out) {
      double l = lightness + 0.3963377774 * a + 0.2158037573 * b;
      double m = lightness - 0.1055613458 * a - 0.0638541728 * b;
      double s = lightness - 0.0894841775 * a - 1.291485548 * b;
      l = l * l * l;
      m = m * m * m;
      s = s * s * s;
      out[0] = 4.0767416621 * l - 3.3077115913 * m + 0.2309699292 * s;
      out[1] = -1.2684380046 * l + 2.6097574011 * m - 0.3413193965 * s;
      out[2] = -0.0041960863 * l - 0.7034186147 * m + 1.707614701 * s;
      double e = 1.0E-4;
      return out[0] >= -e && out[0] <= 1.0 + e && out[1] >= -e && out[1] <= 1.0 + e && out[2] >= -e && out[2] <= 1.0 + e;
   }

   private static double linear(int channel) {
      double c = (double)channel / 255.0;
      return c <= 0.04045 ? c / 12.92 : Math.pow((c + 0.055) / 1.055, 2.4);
   }

   private static int encode(double linear) {
      double c = clamp(linear, 0.0, 1.0);
      c = c <= 0.0031308 ? 12.92 * c : 1.055 * Math.pow(c, 0.4166666666666667) - 0.055;
      return (int)Math.round(clamp(c, 0.0, 1.0) * 255.0);
   }

   private static double wrap(double degrees) {
      return (degrees % 360.0 + 540.0) % 360.0 - 180.0;
   }

   private static double smoothstep(double from, double to, double x) {
      double t = clamp((x - from) / (to - from), 0.0, 1.0);
      return t * t * (3.0 - 2.0 * t);
   }

   private static double clamp(double v, double min, double max) {
      return v < min ? min : Math.min(v, max);
   }

   static {
      double[] lch = lch(-4944641);
      DESIGN_L = lch[0];
      DESIGN_C = lch[1];
      DESIGN_H = lch[2];
   }

   static final class c {
      boolean identity = true;
      double chromaScale = 1.0;
      double hueTurn;
      double lightShift;
      double spread = 1.0;
      double yellowAccent;

      void toward(double l, double c, double h, int colour) {
         this.chromaScale = Math.min(c / ThemeUniforms.DESIGN_C, 1.8);
         this.hueTurn = c < 1.0E-4 ? 0.0 : ThemeUniforms.wrap(h - ThemeUniforms.DESIGN_H);
         this.lightShift = ThemeUniforms.clamp(l - ThemeUniforms.DESIGN_L, -0.12, 0.06);
         this.spread = 1.0 - 0.6 * ThemeUniforms.smoothstep(15.0, 75.0, Math.abs(this.hueTurn));
         this.yellowAccent = ThemeUniforms.yellow(h);
         this.identity = (colour & 16777215) == 11832575;
      }

      ThemeUniforms.c copy() {
         ThemeUniforms.c t = new ThemeUniforms.c();
         t.identity = this.identity;
         t.chromaScale = this.chromaScale;
         t.hueTurn = this.hueTurn;
         t.lightShift = this.lightShift;
         t.spread = this.spread;
         t.yellowAccent = this.yellowAccent;
         return t;
      }

      void write(ByteBuffer buffer, int offset) {
         Std140Builder.intoBuffer(buffer.position(offset))
            .putVec4((float)Math.toRadians(this.hueTurn), (float)this.chromaScale, (float)this.lightShift, (float)this.spread)
            .putVec4((float)this.yellowAccent, this.identity ? 1.0F : 0.0F, (float)Math.toRadians(ThemeUniforms.DESIGN_H), 0.0F);
      }

      int carry(int rgb) {
         double[] lch = ThemeUniforms.lch(rgb);
         double l = lch[0];
         double c = lch[1];
         double h = lch[2];
         if (c < 0.002) {
            return rgb;
         } else {
            double colourful = ThemeUniforms.smoothstep(0.06, 0.12, c);
            double scale = Math.min(this.chromaScale, 1.15) + (this.chromaScale - Math.min(this.chromaScale, 1.15)) * colourful;
            double offset = ThemeUniforms.wrap(h - ThemeUniforms.DESIGN_H) * this.spread;
            if (offset > 0.0) {
               offset *= 1.0 - 0.75 * this.yellowAccent;
            }

            double hue = ThemeUniforms.DESIGN_H + this.hueTurn + offset;
            double weight = ThemeUniforms.smoothstep(0.3, 0.45, l) * (1.0 - ThemeUniforms.smoothstep(0.8, 0.93, l)) * colourful;
            double light = l + this.lightShift * weight;
            hue = (hue % 360.0 + 360.0) % 360.0;
            hue -= 30.0 * ThemeUniforms.yellow(hue) * (1.0 - ThemeUniforms.smoothstep(0.55, 0.85, light));
            return ThemeUniforms.fromLch(light, c * scale, hue) & 16777215;
         }
      }
   }

   private static final class v {
      private final dev.purxiy.core.asset.AssetHelper_O l = new dev.purxiy.core.asset.AssetHelper_O((float)ThemeUniforms.DESIGN_L, 120.0F, 22.0F);
      private final dev.purxiy.core.asset.AssetHelper_O c = new dev.purxiy.core.asset.AssetHelper_O((float)ThemeUniforms.DESIGN_C, 120.0F, 22.0F);
      private final dev.purxiy.core.asset.AssetHelper_O h = new dev.purxiy.core.asset.AssetHelper_O((float)ThemeUniforms.DESIGN_H, 120.0F, 22.0F);
      final ThemeUniforms.c turn = new ThemeUniforms.c();
      int picked = -4944641;
      int shown = -4944641;
      boolean moving;

      boolean frame(int target, float dt) {
         if (target != this.picked) {
            this.picked = target;
            double[] to = ThemeUniforms.lch(target);
            float hue = this.h.value();
            float toHue;
            if (to[1] < 0.02F) {
               toHue = hue;
            } else if (this.c.value() < 0.02F) {
               toHue = (float)to[2];
               this.h.snap(toHue);
            } else {
               toHue = hue + (float)ThemeUniforms.wrap(to[2] - (double)hue);
            }

            this.l.target((float)to[0]);
            this.c.target((float)to[1]);
            this.h.target(toHue);
            this.moving = true;
         }

         if (!this.moving) {
            return false;
         } else {
            this.l.update(dt);
            this.c.update(dt);
            this.h.update(dt);
            boolean arrived = Math.abs(this.l.value() - this.l.target()) < 5.0E-4F
               && Math.abs(this.c.value() - this.c.target()) < 5.0E-4F
               && Math.abs(this.h.value() - this.h.target()) < 0.05F;
            if (arrived) {
               this.snap(this.picked);
            } else {
               this.shown = ThemeUniforms.fromLch((double)this.l.value(), (double)this.c.value(), (double)this.h.value());
               this.turn.toward((double)this.l.value(), (double)this.c.value(), (double)this.h.value(), this.shown);
            }

            return true;
         }
      }

      void snap(int colour) {
         this.picked = colour;
         double[] lch = ThemeUniforms.lch(colour);
         this.l.snap((float)lch[0]);
         this.c.snap((float)lch[1]);
         this.h.snap((float)lch[2]);
         this.moving = false;
         this.shown = colour;
         this.turn.toward(lch[0], lch[1], lch[2], colour);
      }
   }
}
