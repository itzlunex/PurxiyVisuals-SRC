package dev.purxiy.stats;

import dev.purxiy.core.asset.AssetHelper_O;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class StatsOnFoot {
   private static final int[] SCALES = new int[]{5, 10, 20, 50, 100, 200, 500, 1000, 2000, 5000, 10000};
   private static final float OLD = 0.0F;
   private final AssetHelper_O hoverAlpha = AssetHelper_O.smooth(0.0F);
   private final Object mapKey = new Object();
   private final List<StatsOnFoot.t> pieces = new ArrayList<>();
   @Nullable
   private StatsStart cached;
   private int cachedPoints = -1;
   private float cachedW;
   private float cachedH;
   private float laidOutAt = -1.0F;
   private static final float RELAYOUT = 0.5F;
   private double centerX;
   private double centerZ;
   private float scale = 1.0F;
   @Nullable
   private String dimension;
   private float hoverX;
   private float hoverY;
   private float hoverTime;
   private boolean hoverFound;
   private static final String[] MODE_NAMES = new String[]{"On foot", "Sprinting", "Elytra", "Riding", "Swimming", "Flying"};
   private static final int[] MODE_COLORS = new int[]{-4611329, -6587393, -1733377, -34104, -8599041, -9610241};

   void render(dev.purxiy.ui.canvas.UiCanvas f, StatsHelper_Z s, float x, float y, float w, float h, float time, float age, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      StatsStart journey = StatsLive.journey();
      boolean live = StatsLive.journeyLive();
      dev.purxiy.stats.StatsHelper_T.card(c, x, y, w, h, 0.0F);
      String caption;
      if (journey == null) {
         caption = "Your route, seen from above";
      } else {
         LocalDateTime start = LocalDateTime.ofInstant(Instant.ofEpochMilli(journey.start), ZoneId.systemDefault());
         caption = (live ? "This session" : "Last session, " + StatsHelper_N.date(start.toLocalDate())) + (journey.place.isEmpty() ? "" : "  ·  " + journey.place);
      }

      dev.purxiy.stats.StatsHelper_T.title(c, "Journey", caption, x, y);
      float mapX = x + 16.0F;
      float mapY = y + 58.0F;
      float mapW = w - 32.0F;
      float mapH = h - 58.0F - 52.0F;
      c.roundRect(mapX, mapY, mapW, mapH, 12.0F, 855638016);
      c.roundRectOutline(mapX, mapY, mapW, mapH, 12.0F, 1.0F, 268435455);
      if (journey != null && journey.points() >= 2) {
         this.layout(journey, mapW, mapH, time);
         if (this.dimension != null) {
            this.pill(c, dimensionName(this.dimension), live, x + w - 20.0F, y + 30.0F, time);
         }

         c.pushClip(mapX, mapY, mapW, mapH, 12.0F);
         this.grid(c, mapX, mapY, mapW, mapH);
         this.dust(c, mapX, mapY, mapW, mapH, time);
         float draw = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - 0.2F) / 1.4F));
         c.push();
         c.translate(mapX, mapY);

         for (StatsOnFoot.t piece : this.pieces) {
            int n = Math.max(2, Math.round((float)piece.n * draw));
            if (piece.n >= 2) {
               n = Math.min(n, piece.n);
               StatsHelper_P.ribbon(
                  c,
                  piece.x,
                  piece.y,
                  piece.t,
                  n,
                  3.0F,
                  8.0F,
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.12F),
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.32F)
               );
               StatsHelper_P.ribbon(
                  c, piece.x, piece.y, piece.t, n, 2.1F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-7373864), 0.6F), dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489)
               );
            }
         }

         c.pop();
         this.marks(c, journey, mapX, mapY, draw);
         this.ends(c, journey, mapX, mapY, live, time, draw);
         this.scaleBar(c, mapX + 14.0F, mapY + mapH - 16.0F);
         this.compass(c, mapX + mapW - 18.0F, mapY + 18.0F);
         c.popClip();
         this.hover(f, c, journey, mapX, mapY, mapW, mapH, interactive);
         this.footer(c, s, journey, x, y + h - 30.0F, w, live);
      } else {
         this.empty(c, mapX, mapY, mapW, mapH, time);
         this.footer(c, s, null, x, y + h - 30.0F, w, live);
      }
   }

   private void layout(StatsStart journey, float mapW, float mapH, float time) {
      boolean same = journey == this.cached && mapW == this.cachedW && mapH == this.cachedH;
      if (!same || journey.points() != this.cachedPoints && (!(time - this.laidOutAt < 0.5F) || !(time >= this.laidOutAt))) {
         this.laidOutAt = time;
         this.cached = journey;
         this.cachedPoints = journey.points();
         this.cachedW = mapW;
         this.cachedH = mapH;
         this.pieces.clear();
         this.dimension = journey.mainDimension();
         double minX = Double.MAX_VALUE;
         double maxX = -Double.MAX_VALUE;
         double minZ = Double.MAX_VALUE;
         double maxZ = -Double.MAX_VALUE;
         int total = 0;

         for (StatsStart.y segment : journey.segments) {
            if (segment.dimension.equals(this.dimension)) {
               for (int i = 0; i < segment.size(); i++) {
                  minX = Math.min(minX, (double)segment.xs.getFloat(i));
                  maxX = Math.max(maxX, (double)segment.xs.getFloat(i));
                  minZ = Math.min(minZ, (double)segment.zs.getFloat(i));
                  maxZ = Math.max(maxZ, (double)segment.zs.getFloat(i));
               }

               total = Math.max(total, segment.times.isEmpty() ? 0 : segment.times.getInt(segment.size() - 1));
            }
         }

         if (!(minX > maxX)) {
            float pad = 26.0F;
            double spanX = Math.max(48.0, maxX - minX);
            double spanZ = Math.max(48.0, maxZ - minZ);
            this.scale = (float)Math.min((double)(mapW - pad * 2.0F) / spanX, (double)(mapH - pad * 2.0F) / spanZ);
            this.centerX = (minX + maxX) / 2.0;
            this.centerZ = (minZ + maxZ) / 2.0;
            int duration = Math.max(1, journey.duration());

            for (StatsStart.y segmentx : journey.segments) {
               if (segmentx.dimension.equals(this.dimension) && segmentx.size() >= 2) {
                  int n = segmentx.size();
                  float[] px = new float[n];
                  float[] py = new float[n];
                  float[] pt = new float[n];

                  for (int i = 0; i < n; i++) {
                     px[i] = this.mapX((double)segmentx.xs.getFloat(i), mapW);
                     py[i] = this.mapY((double)segmentx.zs.getFloat(i), mapH);
                     pt[i] = 0.0F + 1.0F * (float)Math.pow((double)segmentx.times.getInt(i) / (double)duration, 1.6);
                  }

                  int kept = StatsHelper_P.simplify(px, py, pt, n, 0.45F);
                  this.pieces.add(new StatsOnFoot.t(px, py, pt, kept));
               }
            }
         }
      }
   }

   private float mapX(double x, float mapW) {
      return (float)((double)(mapW / 2.0F) + (x - this.centerX) * (double)this.scale);
   }

   private float mapY(double z, float mapH) {
      return (float)((double)(mapH / 2.0F) + (z - this.centerZ) * (double)this.scale);
   }

   private void grid(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h) {
      float step = (float)niceScale(70.0F / this.scale) * this.scale;
      if (!(step < 12.0F)) {
         float ox = (float)((-this.centerX * (double)this.scale + (double)(w / 2.0F)) % (double)step);
         float oy = (float)((-this.centerZ * (double)this.scale + (double)(h / 2.0F)) % (double)step);

         for (float gx = x + (ox < 0.0F ? ox + step : ox); gx < x + w; gx += step) {
            c.rect(gx - 0.5F, y, 1.0F, h, 150994943);
         }

         for (float gy = y + (oy < 0.0F ? oy + step : oy); gy < y + h; gy += step) {
            c.rect(x, gy - 0.5F, w, 1.0F, 150994943);
         }
      }
   }

   private void dust(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float time) {
      for (int i = 0; i < 46; i++) {
         float sx = x + 6.0F + hash(i * 3) * (w - 12.0F);
         float sy = y + 6.0F + hash(i * 3 + 1) * (h - 12.0F);
         float twinkle = dev.purxiy.core.asset.AssetMode.reduced() ? 0.6F : 0.5F + 0.5F * (float)Math.sin((double)(time * (0.6F + hash(i * 3 + 2)) + (float)i));
         c.circle(sx, sy, 0.5F + hash(i * 5) * 0.7F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.04F + 0.12F * twinkle));
      }

      c.roundRectRadial(x, y, w, h, 12.0F, 0, 805306368);
   }

   private static float hash(int n) {
      double s = Math.sin((double)n * 12.9898 + 78.233) * 43758.5453;
      return (float)(s - Math.floor(s));
   }

   private void marks(dev.purxiy.gfx.GfxAlphaDepth c, StatsStart journey, float mapX, float mapY, float draw) {
      if (!(draw < 0.95F)) {
         for (StatsStart.b mark : journey.marks) {
            if (mark.dimension().equals(this.dimension)) {
               float px = mapX + this.mapX((double)mark.x(), this.cachedW);
               float py = mapY + this.mapY((double)mark.z(), this.cachedH);
               if ("death".equals(mark.type())) {
                  c.softCircle(px, py, 7.0F, 6.0F, -1728053248);
                  c.icon("skull", px, py, 12.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
               } else {
                  c.icon("swords", px, py, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), 0.75F));
               }
            }
         }
      }
   }

   private void ends(dev.purxiy.gfx.GfxAlphaDepth c, StatsStart journey, float mapX, float mapY, boolean live, float time, float draw) {
      StatsStart.y first = null;
      StatsStart.y last = null;

      for (StatsStart.y segment : journey.segments) {
         if (segment.dimension.equals(this.dimension) && segment.size() > 0) {
            if (first == null) {
               first = segment;
            }

            last = segment;
         }
      }

      if (first != null) {
         float sx = mapX + this.mapX((double)first.xs.getFloat(0), this.cachedW);
         float sy = mapY + this.mapY((double)first.zs.getFloat(0), this.cachedH);
         c.circle(sx, sy, 4.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-871692011));
         c.ring(sx, sy, 3.8F, 1.6F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         if (!(draw < 0.999F)) {
            int li = last.size() - 1;
            float ex = mapX + this.mapX((double)last.xs.getFloat(li), this.cachedW);
            float ey = mapY + this.mapY((double)last.zs.getFloat(li), this.cachedH);
            class_310 mc = class_310.method_1551();
            if (live && mc.field_1724 != null && !StatsLive.demo()) {
               ex = mapX + this.mapX(mc.field_1724.method_23317(), this.cachedW);
               ey = mapY + this.mapY(mc.field_1724.method_23321(), this.cachedH);
            }

            float pulse = dev.purxiy.core.asset.AssetMode.reduced() ? 0.5F : time * 0.7F % 1.0F;
            if (live) {
               float yaw = mc.field_1724 != null && !StatsLive.demo() ? mc.field_1724.method_36454() : 135.0F;
               double a = Math.toRadians((double)(yaw + 90.0F));
               float spread = 0.5F;
               float reach = 30.0F;
               int core = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.42F);
               int edge = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.0F);

               for (int k = 0; k < 4; k++) {
                  double a0 = a - (double)spread + (double)(spread * (float)k / 2.0F);
                  double a1 = a - (double)spread + (double)(spread * (float)(k + 1) / 2.0F);
                  c.triangle(
                     ex,
                     ey,
                     ex + (float)Math.cos(a0) * reach,
                     ey + (float)Math.sin(a0) * reach,
                     ex + (float)Math.cos(a1) * reach,
                     ey + (float)Math.sin(a1) * reach,
                     core,
                     edge,
                     edge
                  );
               }

               c.ring(ex, ey, 6.0F + pulse * 12.0F, 1.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.6F * (1.0F - pulse)));
            }

            c.glowCircle(ex, ey, 4.0F, 14.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.55F));
            c.circle(ex, ey, 5.0F, -1);
            c.circle(ex, ey, 3.2F, live ? dev.purxiy.ui.theme.ThemePalette.MAGENTA : dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489));
         }
      }
   }

   private void scaleBar(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y) {
      int blocks = niceScale(90.0F / this.scale);
      float length = (float)blocks * this.scale;
      c.rect(x, y - 0.5F, length, 1.2F, 1728053247);
      c.rect(x, y - 3.5F, 1.2F, 7.0F, 1728053247);
      c.rect(x + length - 1.2F, y - 3.5F, 1.2F, 7.0F, 1728053247);
      String text = blocks >= 1000 ? blocks / 1000 + " km" : blocks + " m";
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, x + length + 8.0F, y, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private void compass(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy) {
      c.circle(cx, cy, 10.0F, 1426063360);
      c.ring(cx, cy, 10.0F, 1.0F, 452984831);
      c.triangle(cx, cy - 7.0F, cx - 3.0F, cy + 1.0F, cx + 3.0F, cy + 1.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1012489));
      c.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, "N", cx, cy + 5.0F, 6.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private void pill(dev.purxiy.gfx.GfxAlphaDepth c, String text, boolean live, float right, float cy, float time) {
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, 10.5F);
      float bw = tw + (float)(live ? 30 : 20);
      float bh = 22.0F;
      float bx = right - bw;
      c.roundRect(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 318767103);
      c.roundRectOutline(bx, cy - bh / 2.0F, bw, bh, bh / 2.0F, 1.0F, 352321535);
      if (live) {
         float pulse = dev.purxiy.core.asset.AssetMode.reduced() ? 0.8F : 0.55F + 0.45F * (float)Math.sin((double)(time * 3.2F));
         c.glowCircle(bx + 12.0F, cy, 2.5F, 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.5F * pulse));
         c.circle(bx + 12.0F, cy, 2.5F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, pulse));
      }

      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, right - 10.0F, cy, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private void footer(dev.purxiy.gfx.GfxAlphaDepth c, StatsHelper_Z s, @Nullable StatsStart journey, float x, float cy, float w, boolean live) {
      StatsPlay totals = null;
      if (journey != null) {
         if (live && s.live != null) {
            totals = s.live.totals;
         } else {
            for (StatsVersion.w session : s.data.sessions) {
               if (session.start == journey.start) {
                  totals = session.totals;
               }
            }
         }
      }

      float fx = x + 20.0F;
      double length = journey == null ? 0.0 : journey.length();
      fx = this.stat(c, "route", StatsHelper_N.distance(totals != null ? totals.distance() : length), fx, cy);
      fx = this.stat(c, "clock", StatsHelper_N.duration(totals != null ? totals.play : (journey == null ? 0.0 : (double)journey.duration())), fx, cy);
      int deaths = 0;
      if (journey != null) {
         for (StatsStart.b mark : journey.marks) {
            if ("death".equals(mark.type())) {
               deaths++;
            }
         }
      }

      this.stat(c, "skull", Integer.toString(deaths), fx, cy);
      if (totals != null && totals.distance() > 1.0) {
         this.modes(c, totals, x + w - 20.0F - Math.min(210.0F, w * 0.4F), cy, Math.min(210.0F, w * 0.4F));
      }
   }

   private float stat(dev.purxiy.gfx.GfxAlphaDepth c, String icon, String text, float x, float cy) {
      c.icon(icon, x + 6.0F, cy, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text, x + 17.0F, cy, 12.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      return x + 17.0F + c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, text, 12.0F) + 18.0F;
   }

   private void modes(dev.purxiy.gfx.GfxAlphaDepth c, StatsPlay t, float x, float cy, float w) {
      double[] parts = new double[]{t.foot, t.sprint, t.glide, t.ride, t.swim, t.fly};
      double sum = t.distance();
      int lead = 0;

      for (int i = 1; i < parts.length; i++) {
         if (parts[i] > parts[lead]) {
            lead = i;
         }
      }

      String text = MODE_NAMES[lead] + "  " + Math.round(parts[lead] / sum * 100.0) + "%";
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, x + w, cy - 7.0F, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      float by = cy + 4.0F;
      float bh = 5.0F;
      c.roundRect(x, by, w, bh, bh / 2.0F, 318767103);
      c.pushClip(x, by, w, bh, bh / 2.0F);
      float px = x;

      for (int ix = 0; ix < parts.length; ix++) {
         float pw = (float)(parts[ix] / sum) * w;
         if (pw > 0.3F) {
            c.rect(px, by, pw + 0.5F, bh, dev.purxiy.ui.theme.ThemeUniforms.tint(MODE_COLORS[ix]));
            px += pw;
         }
      }

      c.popClip();
   }

   private void hover(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, StatsStart journey, float mapX, float mapY, float mapW, float mapH, boolean interactive) {
      boolean inside = interactive && f.hover(this.mapKey, mapX, mapY, mapW, mapH, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
      if (inside) {
         float best = 196.0F;
         this.hoverFound = false;

         for (StatsStart.y segment : journey.segments) {
            if (segment.dimension.equals(this.dimension)) {
               for (int i = 0; i < segment.size(); i++) {
                  float px = mapX + this.mapX((double)segment.xs.getFloat(i), mapW);
                  float py = mapY + this.mapY((double)segment.zs.getFloat(i), mapH);
                  float d = (px - f.mouseX) * (px - f.mouseX) + (py - f.mouseY) * (py - f.mouseY);
                  if (d < best) {
                     best = d;
                     this.hoverX = px;
                     this.hoverY = py;
                     this.hoverTime = (float)segment.times.getInt(i);
                     this.hoverFound = true;
                  }
               }
            }
         }
      }

      float a = this.hoverAlpha.target(inside && this.hoverFound ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      if (!(a <= 0.01F)) {
         c.pushAlpha(a);
         c.glowCircle(this.hoverX, this.hoverY, 3.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.6F));
         c.circle(this.hoverX, this.hoverY, 3.5F, -1);
         c.popAlpha();
         LocalDateTime at = LocalDateTime.ofInstant(Instant.ofEpochMilli(journey.start + (long)this.hoverTime * 1000L), ZoneId.systemDefault());
         String clock = String.format(Locale.ROOT, "%02d:%02d", at.getHour(), at.getMinute());
         dev.purxiy.stats.StatsHelper_T.tooltip(c, this.hoverX, this.hoverY - 4.0F, "You were here at " + clock, StatsHelper_N.duration((double)this.hoverTime) + " into the session", a);
      }
   }

   private void empty(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float time) {
      float cx = x + w / 2.0F;
      float cy = y + h / 2.0F;
      float drift = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : time * 18.0F;

      for (int i = 0; i < 14; i++) {
         float t = (float)i / 13.0F;
         float px = cx - 90.0F + t * 180.0F;
         float py = cy - 22.0F + (float)Math.sin((double)(t * 5.2F)) * 10.0F;
         float a = 0.12F + 0.3F * (float)Math.max(0.0, Math.sin((double)((t * 180.0F - drift) * 0.035F)));
         c.circle(px, py, 1.6F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329), a));
      }

      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         "Your route draws itself as you move",
         cx,
         cy + 10.0F,
         12.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         "Only its shape is kept, never a coordinate on screen",
         cx,
         cy + 28.0F,
         10.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private static int niceScale(float blocks) {
      for (int s : SCALES) {
         if ((float)s >= blocks) {
            return s;
         }
      }

      return SCALES[SCALES.length - 1];
   }

   static String dimensionName(String id) {
      return switch (id) {
         case "minecraft:overworld" -> "Overworld";
         case "minecraft:the_nether" -> "The Nether";
         case "minecraft:the_end" -> "The End";
         default -> {
            String path = id.substring(id.indexOf(58) + 1).replace('_', ' ');
            yield path.isEmpty() ? id : Character.toUpperCase(path.charAt(0)) + path.substring(1);
         }
      };
   }

   private static final class t {
      final float[] x;
      final float[] y;
      final float[] t;
      final int n;

      t(float[] x, float[] y, float[] t, int n) {
         this.x = x;
         this.y = y;
         this.t = t;
         this.n = n;
      }
   }
}
