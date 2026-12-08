package dev.purxiy.config;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1044;
import net.minecraft.class_1068;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class ConfigLike {
   static final float RADIUS = 18.0F;
   static final int DONE = -1783297;
   static final int DANGER = -29785;
   private static final Map<String, class_2960> FACES = new HashMap<>();

   private ConfigLike() {
   }

   static void label(dev.purxiy.gfx.GfxAlphaDepth c, String text, float x, float cy, int color, dev.purxiy.gfx.font.FontMode2 align) {
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text, x, cy, 9.5F, color, align, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.12F);
   }

   static void tooltip(dev.purxiy.gfx.GfxAlphaDepth c, float anchorX, float anchorY, String title, @Nullable String value, float alpha) {
      tooltip(c, anchorX, anchorY, title, value, alpha, false);
   }

   static void tooltip(dev.purxiy.gfx.GfxAlphaDepth c, float anchorX, float anchorY, String title, @Nullable String value, float alpha, boolean below) {
      if (!(alpha <= 0.01F)) {
         dev.purxiy.core.i18n.I18n.pause();
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, title, 12.0F);
         dev.purxiy.core.i18n.I18n.resume();
         if (value != null) {
            tw = Math.max(tw, c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, value, 10.5F));
         }

         float w = tw + 22.0F;
         float h = value == null ? 28.0F : 44.0F;
         float x = Math.max(8.0F, Math.min(c.width() - w - 8.0F, anchorX - w / 2.0F));
         float y = below ? anchorY + 8.0F - (1.0F - alpha) * 4.0F : anchorY - h - 10.0F + (1.0F - alpha) * 4.0F;
         c.pushAlpha(alpha);
         c.shadow(x, y, w, h, 10.0F, 18.0F, 0.0F, 0.0F, 5.0F, 1996488704);
         c.roundRect(x, y, w, h, 10.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-233434583));
         c.roundRectOutline(x, y, w, h, 10.0F, 1.0F, 620756991);
         dev.purxiy.core.i18n.I18n.pause();
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, title, x + 11.0F, y + 14.0F, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         dev.purxiy.core.i18n.I18n.resume();
         if (value != null) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, value, x + 11.0F, y + 30.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         c.popAlpha();
      }
   }

   static String count(int n) {
      return n < 1000 ? Integer.toString(n) : dev.purxiy.stats.StatsHelper_N.countShort((long)n);
   }

   static String modules(int n) {
      return n + (n == 1 ? " module" : " modules");
   }

   static String reach(ConfigHelper_L entry) {
      return dev.purxiy.core.i18n.I18n.tr(count(entry.likes))
         + " "
         + dev.purxiy.core.i18n.I18n.plural((double)entry.likes, "like", "likes")
         + "  ·  "
         + dev.purxiy.core.i18n.I18n.tr(count(entry.downloads))
         + " "
         + dev.purxiy.core.i18n.I18n.plural((double)entry.downloads, "download", "downloads");
   }

   static String ago(long millis) {
      LocalDate day = LocalDate.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault());
      long days = ChronoUnit.DAYS.between(day, LocalDate.now());
      if (days <= 0L) {
         return "today";
      } else if (days == 1L) {
         return "yesterday";
      } else {
         return days < 14L ? days + " days ago" : dev.purxiy.stats.StatsHelper_N.date(day);
      }
   }

   static void reading(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float time) {
      c.rect(x, y, w, h, 805306368);
      float p = dev.purxiy.core.asset.AssetMode.reduced() ? 0.5F : time * 0.8F % 1.0F;
      float band = Math.max(60.0F, w * 0.3F);
      float bx = x - band + (w + band * 2.0F) * p;
      c.push();
      c.rotateAround(0.32F, bx, y + h / 2.0F);
      int light = 788529151;
      c.roundRectGradient(bx - band / 2.0F, y - h, band / 2.0F, h * 3.0F, 0.0F, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(light, 0.0F), light);
      c.roundRectGradient(bx, y - h, band / 2.0F, h * 3.0F, 0.0F, 0.0F, light, dev.purxiy.gfx.GfxHelper_L.withAlpha(light, 0.0F));
      c.pop();
   }

   static void face(dev.purxiy.gfx.GfxAlphaDepth c, String author, float x, float y, float size) {
      float r = size * 0.3F;
      if (!author.equals(ConfigMyConfig.you()) || !dev.purxiy.stats.StatsHelper_Y.face(c, x, y, size, r, -1)) {
         class_2960 skin = FACES.computeIfAbsent(
            author, name -> class_1068.method_4648(UUID.nameUUIDFromBytes(("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8))).comp_1626().comp_3627()
         );

         GpuTextureView view;
         try {
            class_1044 texture = class_310.method_1551().method_1531().method_4619(skin);
            view = texture.method_71659();
         } catch (IllegalStateException var9) {
            view = null;
         }

         if (view == null) {
            c.roundRect(x, y, size, size, r, 587202559);
         } else {
            class_12137 sampler = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            c.image(view, sampler, false, x, y, size, size, 0.125F, 0.125F, 0.25F, 0.25F, r, -1);
            c.image(view, sampler, false, x, y, size, size, 0.625F, 0.125F, 0.75F, 0.25F, r, -1);
            c.roundRectOutline(x, y, size, size, r, 1.0F, 536870911);
         }
      }
   }

   static void dashed(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float r, float dash, float gap, float width, int color, float phase) {
      r = Math.min(r, Math.min(w, h) / 2.0F);
      float sw = w - 2.0F * r;
      float sh = h - 2.0F * r;
      float arc = (float)(Math.PI * (double)r / 2.0);
      float[] lengths = new float[]{sw, arc, sh, arc, sw, arc, sh, arc};
      float total = 0.0F;

      for (float length : lengths) {
         total += length;
      }

      float period = dash + gap;
      int count = Math.max(4, Math.round(total / period));
      float scale = total / ((float)count * period);
      float d = dash * scale;
      float p = period * scale;
      float start = (phase % p + p) % p;

      for (int i = 0; i < count; i++) {
         float s = start + (float)i * p;
         float e = s + d;
         dashPart(c, x, y, w, h, r, lengths, s, Math.min(total, e), width, color);
         if (e > total) {
            dashPart(c, x, y, w, h, r, lengths, 0.0F, e - total, width, color);
         }
      }
   }

   private static void dashPart(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float r, float[] lengths, float a, float b, float width, int color) {
      float at = 0.0F;

      for (int seg = 0; seg < 8; seg++) {
         float len = lengths[seg];
         float from = Math.max(a, at);
         float to = Math.min(b, at + len);
         if (to > from && len > 0.0F) {
            float u0 = (from - at) / len;
            float u1 = (to - at) / len;
            switch (seg) {
               case 0:
                  c.line(x + r + u0 * len, y + width / 2.0F, x + r + u1 * len, y + width / 2.0F, width, color);
                  break;
               case 1:
               case 3:
               case 5:
               default:
                  float cx = seg != 1 && seg != 3 ? x + r : x + w - r;
                  float cy = seg != 1 && seg != 7 ? y + h - r : y + r;

                  float base = switch (seg) {
                     case 1 -> -90.0F;
                     default -> 180.0F;
                     case 3 -> 0.0F;
                     case 5 -> 90.0F;
                  };
                  c.arc(cx, cy, r - width / 2.0F, width, base + u0 * 90.0F, (u1 - u0) * 90.0F, color);
                  break;
               case 2:
                  c.line(x + w - width / 2.0F, y + r + u0 * len, x + w - width / 2.0F, y + r + u1 * len, width, color);
                  break;
               case 4:
                  c.line(x + w - r - u0 * len, y + h - width / 2.0F, x + w - r - u1 * len, y + h - width / 2.0F, width, color);
                  break;
               case 6:
                  c.line(x + width / 2.0F, y + h - r - u0 * len, x + width / 2.0F, y + h - r - u1 * len, width, color);
            }
         }

         at += len;
      }
   }

   static final class c {
      final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      private final dev.purxiy.core.asset.AssetHelper_O bump = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      float x;
      float y;
      float w;
      float h;
      boolean shown;

      static float width(dev.purxiy.gfx.GfxAlphaDepth c, @Nullable String icon, String label, float h) {
         float size = textSize(h);
         float tw = label.isEmpty() ? 0.0F : c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, label, size);
         float iw = icon == null ? 0.0F : (label.isEmpty() ? 0.0F : size + 6.0F);
         return label.isEmpty() ? h : (float)Math.round(tw + iw + h * 0.9F);
      }

      private static float textSize(float h) {
         return h >= 34.0F ? 12.5F : (h >= 30.0F ? 12.0F : 11.5F);
      }

      float render(dev.purxiy.ui.canvas.UiCanvas f, float x, float cy, float h, @Nullable String icon, String label, ConfigLike.i style, boolean interactive) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float w = width(c, icon, label, h);
         return this.render(f, x, cy, w, h, icon, label, style, interactive);
      }

      float render(dev.purxiy.ui.canvas.UiCanvas f, float x, float cy, float w, float h, @Nullable String icon, String label, ConfigLike.i style, boolean interactive) {
         label76: {
            dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
            this.x = x;
            this.y = cy - h / 2.0F;
            this.w = w;
            this.h = h;
            this.shown = interactive && style != ConfigLike.i.DONE;
            boolean hovered = this.shown && f.hover(this, x, this.y, w, h, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            float b = this.bump.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
            float r = h / 2.0F;
            c.push();
            c.scaleAround(1.0F - 0.06F * b, x + w / 2.0F, cy);
            int text;

            text = switch (style) {
               case PRIMARY -> {
                  if (hv > 0.01F) {
                     c.glow(x, this.y, w, h, r, 16.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.36F * hv));
                  }

                  c.roundRectGradient(
                     x,
                     this.y,
                     w,
                     h,
                     r,
                     0.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.78F + 0.22F * hv),
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.78F + 0.22F * hv)
                  );
                  c.roundRectCorners(x, this.y, w, h, r, 654311423, 654311423, 16777215, 16777215);
                  c.roundRectOutline(x, this.y, w, h, r, 1.0F, 872415231);
                  yield dev.purxiy.ui.theme.ThemePalette.TEXT;
               }
               case QUIET -> {
                  c.roundRect(x, this.y, w, h, r, dev.purxiy.gfx.GfxHelper_L.lerp(285212671, 520093695, hv));
                  c.roundRectOutline(x, this.y, w, h, r, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(419430399, 922746879, hv));
                  yield dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, Math.max(hv, 0.35F));
               }
               case DONE -> {
                  c.roundRectOutline(x, this.y, w, h, r, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.22F));
                  yield dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297);
               }
               default -> dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv);
               case DANGER -> dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.withAlpha(-29785, 0.8F), -29785, hv);
            };
         }
         return 0;
      }

      boolean hit(float mx, float my) {
         return this.shown && mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + this.h;
      }

      void press() {
         this.bump.snap(1.0F).target(0.0F);
      }
   }

   static enum i {
      PRIMARY,
      QUIET,
      DONE,
      TEXT,
      DANGER;
   }

   static final class w {
      final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      private final dev.purxiy.core.asset.AssetHelper_O bump = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      float x;
      float y;
      float d;
      boolean shown;

      void render(dev.purxiy.ui.canvas.UiCanvas f, float cx, float cy, float d, String icon, boolean on, int onColor, float alpha, boolean interactive) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         this.x = cx - d / 2.0F;
         this.y = cy - d / 2.0F;
         this.d = d;
         this.shown = interactive && alpha > 0.5F;
         boolean hovered = this.shown && f.hover(this, this.x, this.y, d, d, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         float b = this.bump.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         if (!(alpha <= 0.01F)) {
            c.pushAlpha(alpha);
            c.push();
            c.scaleAround(1.0F + 0.22F * b + 0.06F * hv, cx, cy);
            c.shadow(this.x, this.y, d, d, d / 2.0F, 10.0F, 0.0F, 0.0F, 2.0F, 1426063360);
            c.circle(cx, cy, d / 2.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-1206776286), dev.purxiy.ui.theme.ThemeUniforms.tint(-669116362), hv));
            c.roundRectOutline(this.x, this.y, d, d, d / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(620756991, 1157627903, hv));
            c.icon(
               icon,
               cx,
               cy + (icon.equals("heart") ? 0.5F : 0.0F),
               d * 0.46F,
               on ? onColor : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv)
            );
            c.pop();
            c.popAlpha();
         }
      }

      boolean hit(float mx, float my) {
         float r = this.d / 2.0F;
         float dx = mx - (this.x + r);
         float dy = my - (this.y + r);
         return this.shown && dx * dx + dy * dy <= r * r;
      }

      void press() {
         this.bump.snap(1.0F).target(0.0F);
      }
   }
}
