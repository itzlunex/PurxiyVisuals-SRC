package dev.purxiy.config;

import java.util.List;
import javax.annotation.Nullable;

final class ConfigHelper_J {
   private static final float WIDTH = 206.0F;
   private static final float ROW = 34.0F;
   private static final float PAD = 6.0F;
   private final List<ConfigHelper_J.t> items;
   private final dev.purxiy.core.asset.AssetHelper_O open = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 32.0F);
   private final dev.purxiy.core.asset.AssetHelper_O highlight = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final Object[] keys;
   private final float born;
   private final float ax;
   private final float ay;
   private boolean closing;
   private boolean fromRight;
   private boolean fromBelow;
   private int hovered = -1;
   private float x;
   private float y;
   private float h;

   ConfigHelper_J(float anchorX, float anchorY, List<ConfigHelper_J.t> items, float time) {
      this.ax = anchorX;
      this.ay = anchorY;
      this.items = items;
      this.born = time;
      this.keys = new Object[items.size()];

      for (int i = 0; i < this.keys.length; i++) {
         this.keys[i] = new Object();
      }

      this.open.target(1.0F);
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND, 1.15F);
   }

   void close() {
      if (!this.closing) {
         this.closing = true;
         this.open.target(0.0F);
      }
   }

   boolean closing() {
      return this.closing;
   }

   boolean finished() {
      return this.closing && this.open.value() < 0.02F;
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float o = Math.max(0.0F, Math.min(1.0F, this.open.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt))));
      this.h = (float)this.items.size() * 34.0F + 12.0F;
      this.fromRight = this.ax + 206.0F > c.width() - 12.0F;
      this.fromBelow = this.ay + this.h > c.height() - 12.0F;
      this.x = this.fromRight ? this.ax - 206.0F : this.ax;
      this.y = this.fromBelow ? this.ay - this.h : this.ay;
      float pivotX = this.fromRight ? this.x + 206.0F : this.x;
      float pivotY = this.fromBelow ? this.y + this.h : this.y;
      c.push();
      c.scaleAround(0.9F + 0.1F * dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(o), pivotX, pivotY);
      c.pushAlpha(o);
      c.shadow(this.x, this.y, 206.0F, this.h, 14.0F, 26.0F, 0.0F, 0.0F, 8.0F, -2013265920);
      c.roundRect(this.x, this.y, 206.0F, this.h, 14.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-183234522));
      c.roundRectCorners(this.x, this.y, 206.0F, this.h, 14.0F, 251658239, 150994943, 16777215, 50331647);
      c.roundRectOutline(this.x, this.y, 206.0F, this.h, 14.0F, 1.0F, 620756991);
      int over = -1;

      for (int i = 0; i < this.items.size(); i++) {
         float ry = this.y + 6.0F + (float)i * 34.0F;
         if (!this.closing && o > 0.8F && f.hover(this.keys[i], this.x + 6.0F, ry, 194.0F, 34.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND)) {
            over = i;
         }
      }

      if (over != this.hovered && over >= 0 && this.hovered < 0) {
         this.highlight.snap((float)over * 34.0F);
      }

      this.hovered = over;
      if (this.hovered >= 0) {
         float hy = this.highlight.target((float)this.hovered * 34.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         ConfigHelper_J.t item = this.items.get(this.hovered);
         c.roundRect(this.x + 6.0F, this.y + 6.0F + hy, 194.0F, 34.0F, 9.0F, item.danger() ? dev.purxiy.gfx.GfxHelper_L.withAlpha(-29785, 0.12F) : 352321535);
      }

      for (int ix = 0; ix < this.items.size(); ix++) {
         ConfigHelper_J.t item = this.items.get(ix);
         float age = (f.time - this.born) * dev.purxiy.core.asset.AssetMode.CASCADE.speed() - (float)ix * 0.022F;
         float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, age / 0.28F)));
         float cy = this.y + 6.0F + (float)ix * 34.0F + 17.0F + (1.0F - in) * 5.0F;
         boolean lit = ix == this.hovered;
         int color = item.danger() ? -29785 : (lit ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         c.pushAlpha(in);
         c.icon(item.icon(), this.x + 6.0F + 18.0F, cy, 14.0F, item.danger() ? -29785 : (lit ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3));
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, item.label(), this.x + 6.0F + 36.0F, cy, 12.5F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         if (item.hint() != null) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               item.hint(),
               this.x + 206.0F - 6.0F - 12.0F,
               cy,
               10.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.RIGHT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         c.popAlpha();
      }

      c.popAlpha();
      c.pop();
   }

   boolean contains(float mx, float my) {
      return mx >= this.x && mx <= this.x + 206.0F && my >= this.y && my <= this.y + this.h;
   }

   void mouseDown(float mx, float my) {
      if (!this.closing) {
         if (this.contains(mx, my)) {
            int i = (int)((my - this.y - 6.0F) / 34.0F);
            if (i >= 0 && i < this.items.size()) {
               this.close();
               this.items.get(i).run().run();
            }
         } else {
            this.close();
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE, 1.1F);
         }
      }
   }

   static record t(String icon, String label, @Nullable String hint, boolean danger, Runnable run) {
      t(String icon, String label, Runnable run) {
         this(icon, label, null, false, run);
      }
   }
}
