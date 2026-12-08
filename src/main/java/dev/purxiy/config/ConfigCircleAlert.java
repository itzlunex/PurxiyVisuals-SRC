package dev.purxiy.config;

import javax.annotation.Nullable;

final class ConfigCircleAlert {
   private static final float HEIGHT = 40.0F;
   @Nullable
   private ConfigCircleAlert.z current;
   @Nullable
   private ConfigCircleAlert.z leaving;
   private float leftAt = -100.0F;
   private final ConfigLike.c button = new ConfigLike.c();

   void show(String icon, String text, float time) {
      this.show(icon, text, null, null, false, time);
   }

   void warn(String text, float time) {
      this.show("circle-alert", text, null, null, true, time);
   }

   void show(String icon, String text, @Nullable String action, @Nullable Runnable run, boolean warn, float time) {
      if (this.current != null) {
         this.leaving = this.current;
         this.leftAt = time;
      }

      this.current = new ConfigCircleAlert.z(icon, text, action, run, warn, time, action != null ? 5.5F : 2.8F);
   }

   void dismiss(float time) {
      if (this.current != null) {
         this.leaving = this.current;
         this.leftAt = time;
         this.current = null;
      }
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, float cx, float bottom, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float time = f.time;
      if (this.leaving != null) {
         float p = (time - this.leftAt) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.16F;
         if (p >= 1.0F) {
            this.leaving = null;
         } else {
            this.draw(f, c, this.leaving, cx, bottom + p * 10.0F, (1.0F - p) * (1.0F - p), false);
         }
      }

      ConfigCircleAlert.z toast = this.current;
      if (toast != null) {
         float age = (time - toast.born()) * dev.purxiy.core.asset.AssetMode.MENU.speed();
         if (age > toast.life()) {
            this.dismiss(time);
         } else {
            float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.min(1.0F, age / 0.4F));
            this.draw(f, c, toast, cx, bottom + (1.0F - in) * 14.0F, in, interactive);
         }
      }
   }

   private void draw(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, ConfigCircleAlert.z toast, float cx, float bottom, float alpha, boolean interactive) {
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, toast.text(), 12.5F);
      float aw = toast.action() != null ? ConfigLike.c.width(c, null, toast.action(), 28.0F) + 10.0F : 0.0F;
      float w = 50.0F + tw + 18.0F + aw;
      float x = cx - w / 2.0F;
      float y = bottom - 40.0F;
      c.pushAlpha(alpha);
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, w, 40.0F, 20.0F, 0.9F, toast.warn() ? 0.0F : 0.35F);
      float cy = y + 20.0F;
      int tint = toast.warn() ? -29785 : dev.purxiy.ui.theme.ThemePalette.MAGENTA;
      c.circle(x + 14.0F + 13.0F, cy, 13.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(tint, 0.16F));
      c.icon(toast.icon(), x + 14.0F + 13.0F, cy, 13.5F, toast.warn() ? -29785 : dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297));
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, toast.text(), x + 14.0F + 26.0F + 10.0F, cy, 12.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      if (toast.action() != null) {
         this.button.render(f, x + w - 8.0F - (aw - 10.0F), cy, 28.0F, null, toast.action(), ConfigLike.i.QUIET, interactive && alpha > 0.9F);
      }

      float life = Math.min(1.0F, (f.time - toast.born()) * dev.purxiy.core.asset.AssetMode.MENU.speed() / toast.life());
      float lw = (w - 40.0F) * (1.0F - life);
      if (lw > 1.0F) {
         c.roundRect(x + 20.0F, y + 40.0F - 2.5F, lw, 1.5F, 0.75F, dev.purxiy.gfx.GfxHelper_L.withAlpha(tint, 0.45F));
      }

      c.popAlpha();
   }

   void act(float time) {
      ConfigCircleAlert.z toast = this.current;
      if (toast != null && toast.run() != null) {
         toast.run().run();
         this.dismiss(time);
      }
   }

   boolean mouseDown(float mx, float my, float time) {
      ConfigCircleAlert.z toast = this.current;
      if (toast != null && toast.run() != null && this.button.hit(mx, my)) {
         this.button.press();
         toast.run().run();
         this.dismiss(time);
         return true;
      } else {
         return false;
      }
   }

   private static record z(String icon, String text, @Nullable String action, @Nullable Runnable run, boolean warn, float born, float life) {
   }
}
