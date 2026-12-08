package dev.purxiy.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class ConfigHelper_N {
   static final float WIDTH = 2.0F;
   private static final float EDGE = 0.075F;
   private static final float GOLDEN = 2.3999631F;
   private static final float STEP = 0.16F;
   private static ConfigHelper_N.w[] stars = new ConfigHelper_N.w[0];
   private static ConfigHelper_N.z[] clusters = new ConfigHelper_N.z[0];
   private static final Map<String, Integer> INDEX = new HashMap<>();
   private static boolean built;
   private static final float[] POINT = new float[2];

   private ConfigHelper_N() {
   }

   static ConfigHelper_N.w[] stars() {
      build();
      return stars;
   }

   static int indexOf(String moduleId) {
      build();
      Integer index = INDEX.get(moduleId);
      return index == null ? -1 : index;
   }

   private static void build() {
      if (!built && !dev.purxiy.core.module.ModuleRegistry.all().isEmpty()) {
         built = true;
         List<ConfigHelper_N.w> list = new ArrayList<>();
         List<ConfigHelper_N.z> groups = new ArrayList<>();
         List<List<dev.purxiy.core.module.SettingGroup>> members = new ArrayList<>();

         for (dev.purxiy.core.module.ModuleCategory category : dev.purxiy.core.module.ModuleCategory.values()) {
            List<dev.purxiy.core.module.SettingGroup> in = new ArrayList<>();

            for (dev.purxiy.core.module.SettingGroup module : dev.purxiy.core.module.ModuleRegistry.of(category)) {
               if (module.toggleable()) {
                  in.add(module);
               }
            }

            if (!in.isEmpty()) {
               groups.add(new ConfigHelper_N.z(category, 0, in.size()));
               members.add(in);
            }
         }

         int n = groups.size();
         float[] hx = new float[n];
         float[] hy = new float[n];

         for (int i = 0; i < n; i++) {
            ConfigHelper_N.z cl = groups.get(i);
            cl.r = 0.038F * (float)Math.sqrt((double)cl.count) + 0.04F;
            float t = n == 1 ? 0.5F : (float)i / (float)(n - 1);
            hx[i] = 0.275F + t * 1.45F;
            hy[i] = (i % 2 == 0 ? 0.34F : 0.66F) + (hash(i * 31 + 7) - 0.5F) * 0.08F;
            cl.x = hx[i];
            cl.y = hy[i];
         }

         for (int it = 0; it < 160; it++) {
            for (int i = 0; i < n; i++) {
               for (int j = i + 1; j < n; j++) {
                  ConfigHelper_N.z a = groups.get(i);
                  ConfigHelper_N.z b = groups.get(j);
                  float dx = b.x - a.x;
                  float dy = (b.y - a.y) * 1.15F;
                  float d = (float)Math.sqrt((double)(dx * dx + dy * dy));
                  float min = (a.r + b.r) * 0.94F;
                  if (d < min && d > 1.0E-4F) {
                     float push = (min - d) * 0.5F / d;
                     a.x -= dx * push;
                     a.y -= dy * push * 0.6F;
                     b.x += dx * push;
                     b.y += dy * push * 0.6F;
                  }
               }
            }

            for (int i = 0; i < n; i++) {
               ConfigHelper_N.z cl = groups.get(i);
               cl.x = cl.x + (hx[i] - cl.x) * 0.02F;
               cl.y = cl.y + (hy[i] - cl.y) * 0.02F;
               cl.x = clamp(cl.x, 0.075F + cl.r, 1.925F - cl.r);
               cl.y = clamp(cl.y, 0.075F + cl.r * 0.82F, 0.925F - cl.r * 0.82F);
            }
         }

         ConfigHelper_N.z[] done = new ConfigHelper_N.z[n];

         for (int i = 0; i < n; i++) {
            ConfigHelper_N.z cl = groups.get(i);
            List<dev.purxiy.core.module.SettingGroup> in = members.get(i);
            ConfigHelper_N.z placed = new ConfigHelper_N.z(cl.category, list.size(), in.size());
            placed.x = cl.x;
            placed.y = cl.y;
            placed.r = cl.r;
            done[i] = placed;
            float spin = hash(cl.category.ordinal() * 977 + 3) * (float) (Math.PI * 2);

            for (int jx = 0; jx < in.size(); jx++) {
               dev.purxiy.core.module.SettingGroup modulex = in.get(jx);
               int seed = modulex.id().hashCode();
               float r = cl.r * (float)Math.sqrt((double)(((float)jx + 0.6F) / (float)in.size())) * 0.9F;
               float a = spin + (float)jx * 2.3999631F + (hash(seed) - 0.5F) * 0.7F;
               float jitter = cl.r / (float)Math.sqrt((double)in.size()) * 0.22F;
               float sx = cl.x + (float)Math.cos((double)a) * r + (hash(seed * 3 + 1) - 0.5F) * jitter;
               float sy = cl.y + (float)Math.sin((double)a) * r * 0.82F + (hash(seed * 5 + 2) - 0.5F) * jitter;
               float size = hash(seed * 7 + 3);
               size = jx == 0 ? 0.75F + size * 0.25F : size * size * 0.8F;
               INDEX.put(modulex.id(), list.size());
               list.add(new ConfigHelper_N.w(modulex, i, sx, sy, size, hash(seed * 11 + 5), 0.45F + 0.55F * hash(seed * 13 + 7)));
            }
         }

         stars = list.toArray(new ConfigHelper_N.w[0]);
         clusters = done;
      }
   }

   static ConfigHelper_N.a figure(Collection<String> modules) {
      build();
      int n = stars.length;
      boolean[] lit = new boolean[n];

      for (String id : modules) {
         Integer index = INDEX.get(id);
         if (index != null) {
            lit[index] = true;
         }
      }

      float[] at = new float[n];
      Arrays.fill(at, 2.0F);
      List<Integer> pairs = new ArrayList<>();
      List<Float> from = new ArrayList<>();
      List<Float> to = new ArrayList<>();
      Integer[] order = new Integer[clusters.length];

      for (int i = 0; i < order.length; i++) {
         order[i] = i;
      }

      Arrays.sort(order, (p, q) -> Float.compare(clusters[p].x, clusters[q].x));
      int count = 0;

      for (boolean b : lit) {
         count += b ? 1 : 0;
      }

      int rank = 0;
      int lead = -1;
      float leadSize = -1.0F;
      float span = (float)Math.max(1, count - 1);
      Integer[] lines = order;
      int lineFrom = order.length;

      for (int lineTo = 0; lineTo < lineFrom; lineTo++) {
         int k = lines[lineTo];
         ConfigHelper_N.z cl = clusters[k];
         int[] members = new int[cl.count];
         int m = 0;

         for (int i = cl.first; i < cl.first + cl.count; i++) {
            if (lit[i]) {
               members[m++] = i;
               if (stars[i].size > leadSize) {
                  leadSize = stars[i].size;
                  lead = i;
               }
            }
         }

         if (m != 0) {
            int start = 0;

            for (int ix = 1; ix < m; ix++) {
               if (stars[members[ix]].x < stars[members[start]].x) {
                  start = ix;
               }
            }

            boolean[] in = new boolean[m];
            int[] parent = new int[m];
            float[] best = new float[m];
            Arrays.fill(best, Float.MAX_VALUE);
            Arrays.fill(parent, -1);
            best[start] = 0.0F;
            float total = 0.0F;
            int edges = 0;

            for (int step = 0; step < m; step++) {
               int next = -1;

               for (int ixx = 0; ixx < m; ixx++) {
                  if (!in[ixx] && (next < 0 || best[ixx] < best[next])) {
                     next = ixx;
                  }
               }

               in[next] = true;
               int star = members[next];
               at[star] = 0.85F * (float)(rank++) / span;
               if (parent[next] >= 0) {
                  int p = members[parent[next]];
                  pairs.add(p);
                  pairs.add(star);
                  from.add(at[p]);
                  to.add(at[star]);
                  total += best[next];
                  edges++;
               }

               for (int ixxx = 0; ixxx < m; ixxx++) {
                  if (!in[ixxx]) {
                     float d = distance(stars[star], stars[members[ixxx]]);
                     if (d < best[ixxx]) {
                        best[ixxx] = d;
                        parent[ixxx] = next;
                     }
                  }
               }
            }

            if (m >= 5) {
               float shortest = Float.MAX_VALUE;
               int la = -1;
               int lb = -1;

               for (int ixxxx = 0; ixxxx < m; ixxxx++) {
                  for (int j = ixxxx + 1; j < m; j++) {
                     if (parent[ixxxx] != j && parent[j] != ixxxx) {
                        float d = distance(stars[members[ixxxx]], stars[members[j]]);
                        if (d < shortest) {
                           shortest = d;
                           la = members[ixxxx];
                           lb = members[j];
                        }
                     }
                  }
               }

               if (la >= 0 && shortest < total / (float)Math.max(1, edges) * 1.35F) {
                  pairs.add(la);
                  pairs.add(lb);
                  float last = Math.max(at[la], at[lb]);
                  from.add(last);
                  to.add(last + 0.16F);
               }
            }
         }
      }

      int[] linesx = new int[pairs.size()];
      float[] lineFromx = new float[from.size()];
      float[] lineTo = new float[to.size()];

      for (int ixxxx = 0; ixxxx < linesx.length; ixxxx++) {
         linesx[ixxxx] = pairs.get(ixxxx);
      }

      for (int ixxxx = 0; ixxxx < lineFromx.length; ixxxx++) {
         lineFromx[ixxxx] = from.get(ixxxx);
         lineTo[ixxxx] = Math.max(to.get(ixxxx), from.get(ixxxx) + 0.08F);
      }

      return new ConfigHelper_N.a(lit, at, linesx, lineFromx, lineTo, count, lead);
   }

   static void draw(dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_L entry, float x, float y, float w, float h, ConfigHelper_N.t look) {
      draw(c, entry, entry, 1.0F, x, y, w, h, look);
   }

   static void draw(dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_L from, ConfigHelper_L to, float mix, float x, float y, float w, float h, ConfigHelper_N.t look) {
      build();
      mix = clamp(mix, 0.0F, 1.0F);
      boolean calm = dev.purxiy.core.asset.AssetMode.reduced();
      float t = look.time;
      int accent = dev.purxiy.gfx.GfxHelper_L.lerp(from.accent(), to.accent(), mix);
      int deep = dev.purxiy.gfx.GfxHelper_L.lerp(from.accentDeep(), to.accentDeep(), mix);
      if (look.night) {
         night(c, from, to, mix, x, y, w, h, look, accent, deep);
      }

      if (mix < 1.0F && from != to) {
         dust(c, from, x, y, w, h, look, 1.0F - mix, calm);
      }

      dust(c, to, x, y, w, h, look, from == to ? 1.0F : mix, calm);
      float s = scale(w, h, look);
      float scale = clamp(s / 116.0F, 0.8F, 1.7F) * look.starScale;
      ConfigHelper_N.a a = from.figure();
      ConfigHelper_N.a b = to.figure();
      int line = dev.purxiy.gfx.GfxHelper_L.lerp(accent, -1, 0.38F);
      if (look.unlit > 0.005F) {
         for (int i = 0; i < stars.length; i++) {
            if (!a.lit[i] && !b.lit[i]) {
               point(i, x, y, w, h, look);
               c.circle(
                  POINT[0],
                  POINT[1],
                  (0.55F + 0.45F * stars[i].size) * scale * 0.8F,
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-2501899), look.unlit * (0.45F + 0.4F * stars[i].size) * fadeLeft(POINT[0], x, look))
               );
            }
         }
      }

      float lineAlpha = 0.42F + 0.26F * look.hover;
      if (a == b) {
         lines(c, a, a, 1.0F, true, x, y, w, h, look, line, lineAlpha, scale);
      } else {
         lines(c, a, b, 1.0F - mix, true, x, y, w, h, look, line, lineAlpha, scale);
         lines(c, b, a, mix, false, x, y, w, h, look, line, lineAlpha, scale);
      }

      int core = dev.purxiy.gfx.GfxHelper_L.lerp(-1, accent, 0.16F);

      for (int ix = 0; ix < stars.length; ix++) {
         float on = (a.lit[ix] ? 1.0F - mix : 0.0F) + (b.lit[ix] ? mix : 0.0F);
         if (!(on <= 0.005F)) {
            ConfigHelper_N.a fig = b.lit[ix] ? b : a;
            float appear = clamp((look.drawn - fig.at[ix]) / 0.16F, 0.0F, 1.0F);
            if (!(appear <= 0.0F)) {
               ConfigHelper_N.w star = stars[ix];
               point(ix, x, y, w, h, look);
               float px = POINT[0];
               float py = POINT[1];
               float fade = fadeLeft(px, x, look);
               float twinkle = calm ? 1.0F : 0.86F + 0.14F * (float)Math.sin((double)(t * (1.1F + star.phase * 1.4F) + star.phase * (float) (Math.PI * 2)));
               float ignite = a.lit[ix] != b.lit[ix] ? 4.0F * mix * (1.0F - mix) * (float)(b.lit[ix] ? 1 : 0) : 0.0F;
               float pop = 1.0F + (1.0F - appear) * (1.0F - appear) * 1.6F * (float)(appear > 0.0F ? 1 : 0);
               float r = (1.05F + 0.85F * star.size) * scale * pop * (1.0F + ignite * 0.9F);
               boolean lead = ix == fig.lead && fig.count > 2;
               if (lead) {
                  r *= 1.3F;
               }

               float alpha = on * Math.min(1.0F, appear * 1.6F) * fade;
               float halo = !(star.size > 0.5F) && !lead ? 4.2F : 7.0F;
               c.glowCircle(
                  px,
                  py,
                  r * 0.6F,
                  r * (halo + 2.0F * look.hover),
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(accent, (0.26F + 0.16F * look.hover + ignite * 0.5F) * alpha * twinkle)
               );
               c.circle(px, py, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(core, alpha * twinkle));
               if (lead && on > 0.5F) {
                  float len = r * (5.5F + 1.5F * look.hover);
                  int spike = dev.purxiy.gfx.GfxHelper_L.withAlpha(core, 0.55F * alpha * twinkle);
                  int clear = dev.purxiy.gfx.GfxHelper_L.withAlpha(core, 0.0F);
                  float sw = Math.max(0.55F, 0.42F * scale);
                  c.line(px - len, py, px, py, sw, clear, spike);
                  c.line(px, py, px + len, py, sw, spike, clear);
                  c.line(px, py - len, px, py, sw, clear, spike);
                  c.line(px, py, px, py + len, sw, spike, clear);
               }
            }
         }
      }

      if (look.highlight >= 0 && look.highlight < stars.length) {
         point(look.highlight, x, y, w, h, look);
         float pulse = calm ? 0.5F : 0.5F + 0.5F * (float)Math.sin((double)(t * 4.2F));
         float rr = (5.5F + pulse * 1.5F) * scale;
         c.glowCircle(POINT[0], POINT[1], rr * 0.6F, rr * 2.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.35F));
         c.ring(POINT[0], POINT[1], rr, 1.3F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.9F));
      }
   }

   private static void night(dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_L from, ConfigHelper_L to, float mix, float x, float y, float w, float h, ConfigHelper_N.t look, int accent, int deep) {
      int top = dev.purxiy.gfx.GfxHelper_L.lerp(from.night(), to.night(), mix);
      int bottom = dev.purxiy.gfx.GfxHelper_L.shade(top, 0.05F);
      float solid = h * (1.0F - look.fadeBottom);
      if (look.fadeLeft > 0.0F) {
         float fl = Math.min(look.fadeLeft, w);
         c.roundRectCorners(x, y, fl, h, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(top, 0.0F), top, bottom, dev.purxiy.gfx.GfxHelper_L.withAlpha(bottom, 0.0F));
         c.roundRectCorners(x + fl, y, w - fl, h, 0.0F, top, top, bottom, bottom);
      } else if (look.fadeBottom <= 0.0F) {
         c.roundRectCorners(x, y, w, h, 0.0F, top, top, bottom, bottom);
      } else {
         float ps = c.pixelScale();
         float[] at = new float[]{0.0F, 1.0F - look.fadeBottom, 1.0F - look.fadeBottom * 0.55F, 1.0F - look.fadeBottom * 0.22F, 1.0F};
         float[] alpha = new float[]{1.0F, 1.0F, 0.42F, 0.1F, 0.0F};

         for (int i = 0; i < 4; i++) {
            float y0 = (float)Math.round((y + h * at[i]) * ps) / ps;
            float y1 = (float)Math.round((y + h * at[i + 1]) * ps) / ps;
            int c0 = i == 0 ? top : dev.purxiy.gfx.GfxHelper_L.fade(bottom, alpha[i]);
            int c1 = dev.purxiy.gfx.GfxHelper_L.fade(bottom, alpha[i + 1]);
            c.roundRectCorners(x, y0, w, y1 - y0, 0.0F, c0, c0, c1, c1);
         }
      }

      float n1x = lerp(nebula(from, 0), nebula(to, 0), mix);
      float n1y = lerp(nebula(from, 1), nebula(to, 1), mix);
      float n2x = lerp(nebula(from, 2), nebula(to, 2), mix);
      float n2y = lerp(nebula(from, 3), nebula(to, 3), mix);
      float drift = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : (float)Math.sin((double)(look.time * 0.21F)) * 0.03F;
      float k = look.fadeLeft > 0.0F ? 0.7F : 1.0F;
      c.glowCircle(x + w * (n1x + drift), y + h * n1y, h * 0.3F, h * 1.05F, dev.purxiy.gfx.GfxHelper_L.withAlpha(accent, 0.3F * k));
      c.glowCircle(x + w * (n2x - drift), y + h * n2y, h * 0.26F, h * 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(deep, 0.26F * k));
      float horizon = y + h * (1.0F - look.fadeBottom * 0.85F);
      c.glowCircle(x + w * 0.5F, horizon + h * 0.2F, w * 0.32F, h * 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(deep, 0.16F * k));
   }

   private static float nebula(ConfigHelper_L entry, int which) {
      int seed = entry.id.hashCode();

      return switch (which) {
         case 0 -> 0.18F + 0.3F * hash(seed + 11);
         case 1 -> 0.3F + 0.4F * hash(seed + 13);
         case 2 -> 0.55F + 0.3F * hash(seed + 17);
         default -> 0.35F + 0.45F * hash(seed + 19);
      };
   }

   private static void dust(dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_L entry, float x, float y, float w, float h, ConfigHelper_N.t look, float alpha, boolean calm) {
      if (!(alpha <= 0.01F)) {
         int seed = entry.id.hashCode() * 73244475;
         int count = (int)clamp(w * h / 620.0F, 12.0F, 110.0F);
         float px = look.pointerX * look.hover * 1.6F;
         float py = look.pointerY * look.hover * 1.2F;

         for (int i = 0; i < count; i++) {
            float dx = x + hash(seed + i * 4) * w + px;
            float dy = y + hash(seed + i * 4 + 1) * h * (1.0F - look.fadeBottom * 0.5F) + py;
            float size = hash(seed + i * 4 + 2);
            float phase = hash(seed + i * 4 + 3) * (float) (Math.PI * 2);
            float tw = calm ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(look.time * (0.6F + size * 1.7F) + phase));
            float a = (0.1F + 0.34F * size * size) * tw * alpha * fadeLeft(dx, x, look);
            if (a > 0.01F) {
               c.circle(dx, dy, 0.32F + 0.42F * size, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, a));
            }
         }
      }
   }

   private static void lines(
      dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_N.a fig, ConfigHelper_N.a other, float weight, boolean owner, float x, float y, float w, float h, ConfigHelper_N.t look, int color, float alpha, float scale
   ) {
      float width = Math.max(0.7F, 0.95F * scale);
      int i = 0;

      for (int l = 0; i < fig.lines.length; l++) {
         label30: {
            int a = fig.lines[i];
            int b = fig.lines[i + 1];
            float wgt = weight;
            if (fig != other && other.hasLine(a, b)) {
               if (!owner) {
                  break label30;
               }

               wgt = 1.0F;
            }

            if (!(wgt <= 0.01F)) {
               float p = clamp((look.drawn - fig.lineFrom[l]) / (fig.lineTo[l] - fig.lineFrom[l]), 0.0F, 1.0F);
               if (!(p <= 0.0F)) {
                  point(a, x, y, w, h, look);
                  float ax = POINT[0];
                  float ay = POINT[1];
                  point(b, x, y, w, h, look);
                  float bx = POINT[0];
                  float by = POINT[1];
                  float dx = bx - ax;
                  float dy = by - ay;
                  float len = (float)Math.sqrt((double)(dx * dx + dy * dy));
                  if (!(len < 6.0F)) {
                     float gap = Math.min(len * 0.25F, 3.2F * scale);
                     float ux = dx / len;
                     float uy = dy / len;
                     float sx = ax + ux * gap;
                     float sy = ay + uy * gap;
                     float ex = ax + ux * (gap + (len - gap * 2.0F) * p);
                     float ey = ay + uy * (gap + (len - gap * 2.0F) * p);
                     float fade = Math.min(fadeLeft(sx, x, look), fadeLeft(ex, x, look));
                     c.line(sx, sy, ex, ey, width * 3.6F, dev.purxiy.gfx.GfxHelper_L.withAlpha(color, alpha * wgt * fade * 0.16F));
                     c.line(sx, sy, ex, ey, width, dev.purxiy.gfx.GfxHelper_L.withAlpha(color, alpha * wgt * fade));
                  }
               }
            }
         }

         i += 2;
      }
   }

   private static float scale(float w, float h, ConfigHelper_N.t look) {
      return (look.fill ? Math.max(w / 2.0F, h) : Math.min(w / 2.0F, h)) * look.zoom;
   }

   private static void point(int star, float x, float y, float w, float h, ConfigHelper_N.t look) {
      float s = scale(w, h, look);
      float ox = x + w / 2.0F - 2.0F * s / 2.0F;
      float oy = y + h / 2.0F - s / 2.0F;
      ConfigHelper_N.w st = stars[star];
      float drift = st.depth * look.hover * 3.2F;
      POINT[0] = ox + st.x * s + look.pointerX * drift;
      POINT[1] = oy + st.y * s + look.pointerY * drift * 0.8F;
   }

   static int starAt(ConfigHelper_L entry, float x, float y, float w, float h, ConfigHelper_N.t look, float mx, float my, float reach) {
      build();
      ConfigHelper_N.a fig = entry.figure();
      int best = -1;
      float bestD = reach * reach;

      for (int i = 0; i < stars.length; i++) {
         if (fig.lit[i] || !(look.unlit <= 0.005F)) {
            point(i, x, y, w, h, look);
            float dx = POINT[0] - mx;
            float dy = POINT[1] - my;
            float d = dx * dx + dy * dy;
            if (d < bestD) {
               bestD = d;
               best = i;
            }
         }
      }

      return best;
   }

   static float[] position(int star, float x, float y, float w, float h, ConfigHelper_N.t look) {
      build();
      point(star, x, y, w, h, look);
      return new float[]{POINT[0], POINT[1]};
   }

   private static float fadeLeft(float px, float x, ConfigHelper_N.t look) {
      return look.fadeLeft <= 0.0F ? 1.0F : smooth((px - x) / look.fadeLeft);
   }

   private static float distance(ConfigHelper_N.w a, ConfigHelper_N.w b) {
      float dx = a.x - b.x;
      float dy = a.y - b.y;
      return (float)Math.sqrt((double)(dx * dx + dy * dy));
   }

   static float hash(int n) {
      n = n ^ 61 ^ n >>> 16;
      n *= 9;
      n ^= n >>> 4;
      n *= 668265261;
      n ^= n >>> 15;
      return (float)(n & 16777215) / 1.6777216E7F;
   }

   static float clamp(float v, float lo, float hi) {
      return v < lo ? lo : Math.min(v, hi);
   }

   private static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   private static float smooth(float t) {
      t = clamp(t, 0.0F, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   static final class a {
      final boolean[] lit;
      final float[] at;
      final int[] lines;
      final float[] lineFrom;
      final float[] lineTo;
      final int count;
      final int lead;

      a(boolean[] lit, float[] at, int[] lines, float[] lineFrom, float[] lineTo, int count, int lead) {
         this.lit = lit;
         this.at = at;
         this.lines = lines;
         this.lineFrom = lineFrom;
         this.lineTo = lineTo;
         this.count = count;
         this.lead = lead;
      }

      boolean hasLine(int a, int b) {
         for (int i = 0; i < this.lines.length; i += 2) {
            if (this.lines[i] == a && this.lines[i + 1] == b || this.lines[i] == b && this.lines[i + 1] == a) {
               return true;
            }
         }

         return false;
      }
   }

   static final class t {
      float time;
      float drawn = 1.0F;
      float hover;
      float pointerX;
      float pointerY;
      float unlit;
      boolean fill;
      boolean night = true;
      float fadeBottom;
      float fadeLeft;
      int highlight = -1;
      float starScale = 1.0F;
      float zoom = 1.0F;
   }

   static final class w {
      final dev.purxiy.core.module.SettingGroup module;
      final int cluster;
      final float x;
      final float y;
      final float size;
      final float phase;
      final float depth;

      w(dev.purxiy.core.module.SettingGroup module, int cluster, float x, float y, float size, float phase, float depth) {
         this.module = module;
         this.cluster = cluster;
         this.x = x;
         this.y = y;
         this.size = size;
         this.phase = phase;
         this.depth = depth;
      }
   }

   static final class z {
      final dev.purxiy.core.module.ModuleCategory category;
      final int first;
      final int count;
      float x;
      float y;
      float r;

      z(dev.purxiy.core.module.ModuleCategory category, int first, int count) {
         this.category = category;
         this.first = first;
         this.count = count;
      }
   }
}
