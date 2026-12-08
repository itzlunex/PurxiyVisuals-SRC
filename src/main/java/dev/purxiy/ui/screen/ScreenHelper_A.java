package dev.purxiy.ui.screen;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.module.ModuleCategory;
import dev.purxiy.core.module.ModuleRegistry;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.stats.StatsOverview;
import dev.purxiy.stats.StatsHelper_Y;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.texture.TextureTexture;
import dev.purxiy.core.sound.SoundHelper_V;
import java.util.Arrays;

final class ScreenHelper_A {
   private static final ModuleCategory[] CATS = ModuleRegistry.shownCategories().toArray(new ModuleCategory[0]);
   private static final int N = CATS.length;
   private static final float TAB_SIZE = 34.0F;
   private static final float TAB_GAP = 8.0F;
   private static final float TILT = -0.16F;
   private static final float STAGGER = 0.035F;
   private final AssetHelper_O pos;
   private final AssetHelper_O[] hover = new AssetHelper_O[N];
   private final AssetHelper_O[] tabActive = new AssetHelper_O[N];
   private final AssetHelper_O homeHover = AssetHelper_O.smooth(0.0F);
   private final Object[] keys = new Object[N];
   private final Object homeKey = new Object();
   private final TextureTexture mark;
   private final TextureTexture wordmark;
   private int lastFront;
   private boolean dragging;
   private boolean dragMoved;
   private float dragStartX;
   private float dragStartPos;
   private float dragLastX;
   private long dragLastTime;
   private float dragVelocity;
   private final float[] gx = new float[N];
   private final float[] gy = new float[N];
   private final float[] gw = new float[N];
   private final float[] gh = new float[N];
   private final float[] gDepth = new float[N];
   private float homeX;
   private float homeY;
   private float homeW;
   private float homeH;
   private float spacing = 200.0F;
   private float view;
   private ModuleCategory hitCategory;

   ScreenHelper_A(ModuleCategory initial, TextureTexture mark, TextureTexture wordmark) {
      this.mark = mark;
      this.wordmark = wordmark;
      int index = index(initial);
      this.pos = new AssetHelper_O((float)index - 0.8F, 150.0F, 21.0F);
      this.pos.target((float)index);
      this.lastFront = index;

      for (int i = 0; i < N; i++) {
         this.hover[i] = AssetHelper_O.smooth(0.0F);
         this.tabActive[i] = AssetHelper_O.snappy(0.0F);
         this.keys[i] = new Object();
      }
   }

   ModuleCategory front() {
      return CATS[Math.floorMod(Math.round(this.pos.target()), N)];
   }

   private static int index(ModuleCategory category) {
      for (int i = 0; i < N; i++) {
         if (CATS[i] == category) {
            return i;
         }
      }

      return 0;
   }

   static ModuleCategory next(ModuleCategory category, int step) {
      return CATS[Math.floorMod(index(category) + step, N)];
   }

   void rotate(int steps) {
      this.pos.target((float)(Math.round(this.pos.target()) + steps));
   }

   void focus(ModuleCategory category) {
      int base = Math.round(this.pos.target());
      int diff = Math.floorMod(index(category) - Math.floorMod(base, N), N);
      if (diff > N / 2) {
         diff -= N;
      }

      this.pos.target((float)(base + diff));
   }

   boolean dragging() {
      return this.dragging;
   }

   void snapTo(ModuleCategory category) {
      this.pos.snap((float)index(category));
      this.lastFront = index(category);
   }

   boolean settled() {
      return !this.dragging && Math.abs(this.pos.value() - this.pos.target()) < 0.12F;
   }

   void render(UiCanvas f, float open, float view, ModuleCategory selected) {
      this.view = view;
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float w = c.width();
      float h = c.height();
      float t = f.time;
      boolean calm = dev.purxiy.core.asset.AssetMode.reduced();
      float value = this.dragging ? this.pos.value() : this.pos.update(dev.purxiy.core.asset.AssetMode.ORBIT.dt(f.dt));
      int front = Math.floorMod(Math.round(value), N);
      if (front != this.lastFront) {
         this.lastFront = front;
         if (view < 0.5F && open > 0.9F) {
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.ORBIT_TICK);
         }
      }

      float cx = w / 2.0F;
      float cy = h * 0.44F;
      float a = Math.min(w * 0.31F, h * 0.62F);
      float b = a * 0.3F;
      float grow = 0.84F + 0.16F * open;
      this.spacing = a * (float)Math.sin((Math.PI * 2) / (double)N);
      float cosT = (float)Math.cos(-0.16F);
      float sinT = (float)Math.sin(-0.16F);
      float tabY = 40.0F;
      float[] tabW = new float[N];
      float total = 8.0F * (float)(N - 1);

      for (int i = 0; i < N; i++) {
         float act = this.tabActive[i].target(CATS[i] == selected && view > 0.5F ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         float label = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(CATS[i].displayName, 13.0F);
         tabW[i] = 34.0F + (label + 26.0F) * act;
         total += tabW[i];
      }

      float tabX = w / 2.0F - total / 2.0F;
      int chosen = index(selected);
      Integer[] order = new Integer[N];
      float[] focus = new float[N];
      float[] alpha = new float[N];
      float[] ox = new float[N];
      float[] oy = new float[N];
      float[] or = new float[N];
      float[] depth = new float[N];
      float[] tx = new float[N];

      for (int i = 0; i < N; i++) {
         order[i] = i;
         float rel = wrap((float)i - value);
         double theta = (Math.PI / 2) + (double)(rel * 2.0F) * Math.PI / (double)N;
         float lx = (float)Math.cos(theta) * a * grow;
         float ly = (float)Math.sin(theta) * b * grow;
         ox[i] = cx + lx * cosT - ly * sinT;
         oy[i] = cy + lx * sinT + ly * cosT;
         depth[i] = (float)(Math.sin(theta) + 1.0) / 2.0F;
         focus[i] = Math.max(0.0F, 1.0F - Math.abs(rel) / 0.55F);
         or[i] = 31.0F * (0.56F + 0.44F * depth[i]) + focus[i] * 3.0F + this.hover[i].value() * 2.5F;
         tx[i] = tabX + tabW[i] / 2.0F;
         tabX += tabW[i] + 8.0F;
         float appear = smooth(open * 1.25F - Math.abs(rel) * 0.06F);
         alpha[i] = (0.3F + 0.7F * depth[i] * depth[i]) * appear;
         boolean tabs = view > 0.5F;
         this.gx[i] = tabs ? tx[i] : ox[i];
         this.gy[i] = tabs ? tabY : oy[i];
         this.gw[i] = tabs ? tabW[i] : or[i] * 2.0F;
         this.gh[i] = tabs ? 34.0F : or[i] * 2.0F;
         this.gDepth[i] = tabs ? 1.0F : depth[i];
      }

      Arrays.sort(order, (p, q) -> Float.compare(depth[p], depth[q]));
      int hovered = -1;
      if (view < 0.05F || view > 0.95F) {
         for (int k = N - 1; k >= 0; k--) {
            int i = order[k];
            if ((view > 0.5F || alpha[i] > 0.2F) && this.hitPlanet(i, f.mouseX, f.mouseY) && !f.masked()) {
               hovered = i;
               break;
            }
         }
      }

      if (hovered >= 0 && !this.dragging) {
         f.claim(this.keys[hovered], UiCanvas.e.HAND);
      }

      for (int i = 0; i < N; i++) {
         this.hover[i].target(i == hovered && !this.dragging ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      }

      float e = smooth(view);
      float leave = smooth(view / 0.55F);
      float ringAlpha = (1.0F - e) * (1.0F - e) * open;
      this.ring(c, cx, cy, a * grow, b * grow, ringAlpha, false);

      for (int kx = 0; kx < N; kx++) {
         int i = order[kx];
         if (depth[i] < 0.5F && (i != chosen || view <= 0.001F)) {
            this.orbitPlanet(c, i, ox[i], oy[i], or[i], focus[i], alpha[i] * (1.0F - leave), leave, cx, cy, depth[i]);
         }
      }

      this.core(f, c, cx, cy, e, open, t, calm, tabY);
      this.ring(c, cx, cy, a * grow, b * grow, ringAlpha, true);

      for (int kxx = 0; kxx < N; kxx++) {
         int i = order[kxx];
         if (depth[i] >= 0.5F && (i != chosen || view <= 0.001F)) {
            this.orbitPlanet(c, i, ox[i], oy[i], or[i], focus[i], alpha[i] * (1.0F - leave), leave, cx, cy, depth[i]);
         }
      }

      if (view > 0.001F) {
         for (int i = 0; i < N; i++) {
            if (i != chosen) {
               float et = smooth((view - 0.3F - (float)Math.abs(i - chosen) * 0.045F) / 0.45F);
               if (et > 0.005F) {
                  float s = 0.6F + 0.4F * et;
                  this.planet(c, i, tx[i], tabY - (1.0F - et) * 8.0F, tabW[i] * s, 34.0F * s, 0.0F, open * et, 1.0F);
               }
            }
         }

         float x = lerp(ox[chosen], tx[chosen], e);
         float y = lerp(oy[chosen], tabY, e);
         this.planet(
            c,
            chosen,
            x,
            y,
            lerp(or[chosen] * 2.0F, tabW[chosen], e),
            lerp(or[chosen] * 2.0F, 34.0F, e),
            lerp(focus[chosen], 0.0F, e),
            lerp(alpha[chosen], open, e),
            e
         );
      }

      float info = (1.0F - smooth(view / 0.4F)) * open;
      if (info > 0.01F) {
         this.info(c, cx, cy + b * grow + 64.0F, value, info);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            "Scroll or drag to turn  ·  Enter to open  ·  Type to search",
            cx,
            h - 26.0F,
            10.5F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, info),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            FontMode.MIDDLE
         );
      }
   }

   void renderTooltips(UiCanvas f, float open, ModuleCategory selected) {
      if (!(this.view < 0.9F)) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;

         for (int i = 0; i < N; i++) {
            float hv = this.hover[i].value();
            if (CATS[i] != selected && !(hv < 0.02F)) {
               String name = CATS[i].displayName;
               float bw = dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(name, 11.5F) + 20.0F;
               float bh = 24.0F;
               float bx = this.gx[i] - bw / 2.0F;
               float by = this.gy[i] + 17.0F + 9.0F - (1.0F - hv) * 4.0F;
               c.pushAlpha(Math.min(1.0F, hv) * open);
               c.shadow(bx, by, bw, bh, 8.0F, 14.0F, 0.0F, 0.0F, 4.0F, 1711276032);
               c.roundRect(bx, by, bw, bh, 8.0F, ThemeUniforms.tint(-233434583));
               c.roundRectOutline(bx, by, bw, bh, 8.0F, 1.0F, 536870911);
               c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, name, this.gx[i], by + bh / 2.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
               c.popAlpha();
            }
         }
      }
   }

   private void ring(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float a, float b, float alpha, boolean front) {
      if (!(alpha <= 0.01F)) {
         c.push();
         c.translate(cx, cy);
         c.rotate(-0.16F);
         c.scale(1.0F, b / a);
         int from = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, (front ? 0.75F : 0.22F) * alpha);
         int to = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, (front ? 0.45F : 0.14F) * alpha);
         if (front) {
            c.arc(0.0F, 0.0F, a, 2.2F, 0.0F, 180.0F, from, to, false);
            c.arc(
               0.0F,
               0.0F,
               a,
               9.0F,
               20.0F,
               140.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.07F * alpha),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.0F),
               false
            );
         } else {
            c.arc(0.0F, 0.0F, a, 2.0F, 180.0F, 180.0F, to, from, false);
         }

         c.pop();
      }
   }

   private void orbitPlanet(dev.purxiy.gfx.GfxAlphaDepth c, int i, float x, float y, float r, float focus, float alpha, float leave, float cx, float cy, float depth) {
      if (!(alpha <= 0.01F)) {
         float px = x + (cx - x) * 0.18F * leave;
         float py = y + (40.0F - y) * 0.12F * leave;
         float s = 1.0F - 0.3F * leave;
         this.planet(c, i, px, py, r * 2.0F * s, r * 2.0F * s, focus, alpha, 0.0F);
         float tag = (1.0F - focus) * Math.max(0.0F, depth * 2.0F - 1.0F) * (1.0F - leave);
         if (tag > 0.01F) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               CATS[i].displayName,
               px,
               py + r * s + 14.0F,
               11.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_2, alpha * tag * (0.55F + 0.45F * this.hover[i].value())),
               dev.purxiy.gfx.font.FontMode2.CENTER,
               FontMode.MIDDLE
            );
         }
      }
   }

   private void planet(dev.purxiy.gfx.GfxAlphaDepth c, int i, float x, float y, float w, float h, float focus, float alpha, float e) {
      if (!(alpha <= 0.01F)) {
         ModuleCategory cat = CATS[i];
         float r = h / 2.0F;
         float hv = this.hover[i].value();
         float act = this.tabActive[i].value();
         float accent = lerp(focus, act, e);
         c.pushAlpha(alpha);
         if (accent > 0.01F) {
            c.glow(x - w / 2.0F, y - h / 2.0F, w, h, r, lerp(34.0F, 16.0F, e), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.38F * accent));
         }

         if (e < 0.999F) {
            c.pushAlpha(1.0F - e);
            c.circleRadial(x - w / 2.0F + r, y, r, ThemeUniforms.tint(-13884592), ThemeUniforms.tint(-15593946));
            c.popAlpha();
         }

         if (e > 0.001F) {
            c.pushAlpha(e);
            c.roundRect(x - w / 2.0F, y - h / 2.0F, w, h, r, dev.purxiy.gfx.GfxHelper_L.lerp(318767103, 520093695, hv));
            c.popAlpha();
         }

         if (accent > 0.01F) {
            c.pushAlpha(accent);
            c.roundRectGradient(x - w / 2.0F, y - h / 2.0F, w, h, r, 135.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.MAGENTA);
            c.popAlpha();
         }

         c.roundRectCorners(x - w / 2.0F, y - h / 2.0F, w, h, r, 620756991, 285212671, 16777215, 83886079);
         c.roundRectOutline(x - w / 2.0F, y - h / 2.0F, w, h, r, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(486539263, 1308622847, Math.max(hv, accent * 0.6F)));
         float iconSize = lerp(h * 0.4F, 16.0F, e);
         float iconX = x + (-w / 2.0F + 17.0F) * act * e;
         int iconColor = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv), dev.purxiy.ui.theme.ThemePalette.TEXT, accent);
         float face = lerp(h * 0.7F, 20.0F, e);
         if (cat == ModuleCategory.PROFILE && StatsHelper_Y.face(c, iconX - face / 2.0F, y - face / 2.0F, face, face / 2.0F, -1)) {
            c.ring(iconX, y, face / 2.0F, 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.2F + 0.3F * Math.max(hv, accent)));
         } else {
            c.icon(cat.icon, iconX, y, iconSize, iconColor);
         }

         if (act * e > 0.01F) {
            c.pushClip(x - w / 2.0F, y - h / 2.0F, w, h, r);
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               cat.displayName,
               x - w / 2.0F + 34.0F - 2.0F,
               y,
               13.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, act * e),
               dev.purxiy.gfx.font.FontMode2.LEFT,
               FontMode.MIDDLE
            );
            c.popClip();
         }

         c.popAlpha();
      }
   }

   private void core(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float e, float open, float t, boolean calm, float tabY) {
      float bob = calm ? 0.0F : (float)Math.sin((double)t * 1.15) * 4.0F * (1.0F - e);
      float orbitH = 150.0F * (0.9F + 0.1F * open);
      float markH = lerp(orbitH, 30.0F, e);
      float markW = markH * this.mark.aspect();
      float mx = lerp(cx, 36.0F + 30.0F * this.mark.aspect() / 2.0F, e);
      float my = lerp(cy - 8.0F + bob, tabY, e);
      this.homeX = mx - markW / 2.0F;
      this.homeY = my - markH / 2.0F;
      this.homeW = markW;
      this.homeH = markH;
      boolean hovered = e > 0.9F && f.hover(this.homeKey, this.homeX - 6.0F, this.homeY - 6.0F, markW + 12.0F, markH + 12.0F, UiCanvas.e.HAND);
      float hv = this.homeHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float pulse = calm ? 0.85F : 0.78F + 0.22F * (float)Math.sin((double)t * 1.8);
      c.pushAlpha(open);
      c.glowCircle(mx, my + markH * 0.05F, markH * 0.36F, markH * 1.05F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.logoTint(-3069451), (0.2F + 0.12F * hv) * pulse));
      c.glowCircle(mx, my, markH * 0.2F, markH * 0.6F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.logoTint(-7860231), 0.16F * pulse));
      c.push();
      c.scaleAround(1.0F + hv * 0.06F, mx, my);
      c.logo(this.mark, mx - markW / 2.0F, my - markH / 2.0F, markW, markH, -1);
      c.pop();
      float wordTop = (1.0F - smooth(e / 0.35F)) * open;
      if (wordTop > 0.01F) {
         float wh = 13.0F;
         float ww = wh * this.wordmark.aspect();
         c.image(this.wordmark, cx - ww / 2.0F, 30.0F, ww, wh, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.92F * wordTop));
      }

      float wordHome = smooth((e - 0.6F) / 0.4F);
      if (wordHome > 0.01F) {
         float wh = 10.5F;
         float ww = wh * this.wordmark.aspect();
         c.image(
            this.wordmark, this.homeX + markW + 12.0F - (1.0F - wordHome) * 8.0F, tabY - wh / 2.0F, ww, wh, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.9F * wordHome)
         );
      }

      c.popAlpha();
   }

   private void info(dev.purxiy.gfx.GfxAlphaDepth c, float cx, float y, float value, float alpha) {
      int nearest = Math.round(value);
      float closeness = 1.0F - Math.min(1.0F, Math.abs(value - (float)nearest) * 2.2F);
      ModuleCategory cat = CATS[Math.floorMod(nearest, N)];
      float a = alpha * closeness * closeness;
      if (!(a <= 0.01F)) {
         float lift = (1.0F - closeness) * 6.0F;
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.BOLD,
            cat.displayName,
            cx,
            y + lift,
            32.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, a),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            FontMode.TOP,
            -0.01F
         );
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR,
            cat.tagline,
            cx,
            y + 44.0F + lift,
            13.5F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_2, a),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            FontMode.TOP
         );
         if (cat == ModuleCategory.PROFILE || cat == ModuleCategory.CONFIGS) {
            boolean profile = cat == ModuleCategory.PROFILE;
            int active = profile ? (dev.purxiy.stats.StatsLive.live() != null ? 1 : 0) : dev.purxiy.config.ConfigLibrary2.inUse();
            String chip = profile ? StatsOverview.orbitLine() : dev.purxiy.config.ConfigLibrary2.orbitLine();
            float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, chip, 11.5F);
            float chipW = tw + 30.0F;
            float chipH = 26.0F;
            float chipY = y + 74.0F + lift;
            c.pushAlpha(a);
            c.roundRect(cx - chipW / 2.0F, chipY, chipW, chipH, chipH / 2.0F, 352321535);
            c.roundRectOutline(cx - chipW / 2.0F, chipY, chipW, chipH, chipH / 2.0F, 1.0F, 486539263);
            c.circle(cx - chipW / 2.0F + 13.0F, chipY + chipH / 2.0F, 2.6F, active > 0 ? dev.purxiy.ui.theme.ThemePalette.MAGENTA : dev.purxiy.ui.theme.ThemePalette.TEXT_3);
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, chip, cx + 5.0F, chipY + chipH / 2.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
            c.popAlpha();
         }
      }
   }

   ModuleCategory hitCategory() {
      return this.hitCategory;
   }

   ScreenHelper_A.u mouseDown(float mx, float my) {
      if (this.view > 0.5F
         && mx >= this.homeX - 6.0F
         && mx <= this.homeX + this.homeW + 6.0F
         && my >= this.homeY - 6.0F
         && my <= this.homeY + this.homeH + 6.0F) {
         return ScreenHelper_A.u.HOME;
      } else {
         int hit = -1;
         float best = -1.0F;

         for (int i = 0; i < N; i++) {
            if (this.hitPlanet(i, mx, my) && this.gDepth[i] > best) {
               best = this.gDepth[i];
               hit = i;
            }
         }

         if (hit >= 0) {
            this.hitCategory = CATS[hit];
            if (this.view > 0.5F) {
               return ScreenHelper_A.u.TAB;
            } else {
               return CATS[hit] == this.front() && Math.abs(this.pos.value() - this.pos.target()) < 0.35F ? ScreenHelper_A.u.OPEN_FRONT : ScreenHelper_A.u.FOCUS;
            }
         } else if (this.view < 0.5F) {
            this.dragging = true;
            this.dragMoved = false;
            this.dragStartX = mx;
            this.dragLastX = mx;
            this.dragStartPos = this.pos.value();
            this.dragLastTime = System.nanoTime();
            this.dragVelocity = 0.0F;
            return ScreenHelper_A.u.DRAG;
         } else {
            return ScreenHelper_A.u.NONE;
         }
      }
   }

   void mouseDrag(float mx) {
      if (this.dragging) {
         if (Math.abs(mx - this.dragStartX) > 4.0F) {
            this.dragMoved = true;
         }

         float value = this.dragStartPos - (mx - this.dragStartX) / this.spacing;
         long now = System.nanoTime();
         float dt = Math.max(0.001F, (float)(now - this.dragLastTime) / 1.0E9F);
         float instant = -(mx - this.dragLastX) / this.spacing / dt;
         this.dragVelocity = this.dragVelocity * 0.6F + instant * 0.4F;
         this.dragLastX = mx;
         this.dragLastTime = now;
         this.pos.snap(value);
      }
   }

   boolean mouseUp() {
      if (!this.dragging) {
         return false;
      } else {
         this.dragging = false;
         float value = this.pos.value();
         float fling = Math.max(-2.5F, Math.min(2.5F, this.dragVelocity * 0.18F));
         this.pos.snap(value).impulse(this.dragVelocity * 0.5F).target((float)Math.round(value + fling));
         return this.dragMoved;
      }
   }

   private boolean hitPlanet(int i, float mx, float my) {
      float w = this.gw[i];
      float h = this.gh[i];
      if (this.view < 0.5F) {
         float r = h / 2.0F + 5.0F;
         float dx = mx - this.gx[i];
         float dy = my - this.gy[i];
         return dx * dx + dy * dy <= r * r;
      } else {
         return mx >= this.gx[i] - w / 2.0F && mx <= this.gx[i] + w / 2.0F && my >= this.gy[i] - h / 2.0F && my <= this.gy[i] + h / 2.0F;
      }
   }

   private static float wrap(float rel) {
      float r = rel % (float)N;
      if (r > (float)N / 2.0F) {
         r -= (float)N;
      } else if (r < (float)(-N) / 2.0F) {
         r += (float)N;
      }

      return r;
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   private static float lerp(float a, float b, float t) {
      return a + (b - a) * t;
   }

   static enum u {
      NONE,
      OPEN_FRONT,
      FOCUS,
      TAB,
      HOME,
      DRAG;
   }
}
