package dev.purxiy.config;

import javax.annotation.Nullable;

final class ConfigLayers {
   static final float HEIGHT = 68.0F;
   private static final float THUMB = 44.0F;
   private final ConfigHelper_N.t look = new ConfigHelper_N.t();
   private final ConfigLike.c save = new ConfigLike.c();
   private final ConfigLike.c revert = new ConfigLike.c();
   private final ConfigLike.c saveAsNew = new ConfigLike.c();
   private final dev.purxiy.core.asset.AssetHelper_O changed = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O morph = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
   private final Object key = new Object();
   @Nullable
   private ConfigHelper_L from;
   @Nullable
   private ConfigHelper_L to;
   private boolean overName;
   private float x;
   private float y;
   private float w;
   private float savedAt = -100.0F;

   void saved(float time) {
      this.savedAt = time;
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float appear, boolean interactive) {
      this.x = x;
      this.y = y;
      this.w = w;
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      ConfigHelper_L active = ConfigMyConfig.active();
      int unsaved = active == null ? 0 : ConfigMyConfig.unsavedChanges();
      if (appear < 0.5F) {
         this.changed.snap(unsaved > 0 ? 1.0F : 0.0F);
      }

      float ch = this.changed.target(unsaved > 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      if (this.to != active) {
         this.from = this.to;
         this.to = active;
         this.morph.snap(0.0F).target(1.0F);
      }

      float mix = this.morph.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(f.dt));
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, w, 68.0F, 20.0F, 0.25F, 0.12F + 0.38F * ch);
      float cy = y + 34.0F;
      float tx = x + 12.0F;
      this.overName = interactive && active != null && f.hover(this.key, x, y, Math.min(w * 0.5F, 420.0F), 68.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      float hv = this.hover.target(this.overName ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      if (active != null) {
         this.thumb(f, c, active, tx, cy - 22.0F, hv);
      } else {
         c.roundRect(tx, cy - 22.0F, 44.0F, 44.0F, 13.0F, 285212671);
         c.roundRectOutline(tx, cy - 22.0F, 44.0F, 44.0F, 13.0F, 1.0F, 486539263);
         c.icon("layers", tx + 22.0F, cy, 19.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      }

      float nx = tx + 44.0F + 14.0F;
      float nameW = Math.min(w * 0.42F, 380.0F);
      float nm = Math.min(1.0F, mix * 1.4F);
      if (this.from != this.to && nm < 1.0F) {
         this.name(c, this.from, nx, cy - 9.0F - nm * 6.0F, nameW, 1.0F - nm);
      }

      this.name(c, active, nx, cy - 9.0F + (1.0F - nm) * 6.0F, nameW, nm);
      String status;
      if (active == null) {
         status = "Not saved as a config yet";
      } else if (unsaved > 0) {
         status = dev.purxiy.core.i18n.I18n.tr("In use") + "  ·  " + dev.purxiy.core.i18n.I18n.tr(unsaved + (unsaved == 1 ? " change not saved" : " changes not saved"));
      } else {
         status = dev.purxiy.core.i18n.I18n.tr("In use") + "  ·  " + dev.purxiy.core.i18n.I18n.tr(ConfigLike.modules(active.moduleCount()));
      }

      float sy = cy + 11.0F;
      if (active != null && unsaved > 0) {
         c.circle(nx + 3.0F, sy, 2.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), ch));
         nx += 12.0F * ch;
      }

      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, status, 11.5F, nameW, 0.0F),
         nx,
         sy,
         11.5F,
         dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.7F), ch),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      float right = x + w - 14.0F;
      if (active == null) {
         this.revert.shown = false;
         this.saveAsNew.shown = false;
         float bw = ConfigLike.c.width(c, "save", "Save as config", 36.0F);
         this.save.render(f, right - bw, cy, 36.0F, "save", "Save as config", ConfigLike.i.PRIMARY, interactive);
      } else {
         if (ch < 0.99F) {
            c.pushAlpha(1.0F - ch);
            boolean just = f.time - this.savedAt < 2.2F;
            String word = just ? "Saved" : "Everything saved";
            float ww = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, word, 12.0F);
            c.icon("circle-check", right - ww - 12.0F, cy, 14.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.9F));
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               word,
               right,
               cy,
               12.0F,
               dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), just ? 1.0F : 0.55F),
               dev.purxiy.gfx.font.FontMode2.RIGHT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            c.popAlpha();
         }

         if (ch > 0.01F) {
            c.pushAlpha(ch);
            c.push();
            c.translate((1.0F - ch) * 10.0F, 0.0F);
            boolean live = interactive && ch > 0.6F;
            float bw = ConfigLike.c.width(c, "save", "Save", 36.0F);
            float bx = right - bw;
            this.save.render(f, bx, cy, 36.0F, "save", "Save", ConfigLike.i.PRIMARY, live);
            float rw = ConfigLike.c.width(c, "rotate-ccw", "Undo changes", 36.0F);
            bx -= 8.0F + rw;
            this.revert.render(f, bx, cy, 36.0F, "rotate-ccw", "Undo changes", ConfigLike.i.QUIET, live);
            float nw = ConfigLike.c.width(c, "copy-plus", "Save as new", 36.0F);
            bx -= 4.0F + nw;
            if (bx > x + 14.0F + 44.0F + 14.0F + nameW * 0.6F) {
               this.saveAsNew.render(f, bx, cy, 36.0F, "copy-plus", "Save as new", ConfigLike.i.TEXT, live);
            } else {
               this.saveAsNew.shown = false;
            }

            c.pop();
            c.popAlpha();
         } else {
            this.save.shown = false;
            this.revert.shown = false;
            this.saveAsNew.shown = false;
         }
      }
   }

   private void name(dev.purxiy.gfx.GfxAlphaDepth c, @Nullable ConfigHelper_L entry, float x, float cy, float w, float alpha) {
      if (!(alpha <= 0.01F)) {
         int color = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, alpha);
         if (entry == null) {
            c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Your setup", x, cy, 15.0F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         } else {
            dev.purxiy.core.i18n.I18n.pause();
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, entry.name, 15.0F, w, 0.0F),
               x,
               cy,
               15.0F,
               color,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            dev.purxiy.core.i18n.I18n.resume();
         }
      }
   }

   private void thumb(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_L entry, float x, float y, float hv) {
      float r = 13.0F;
      c.glow(x, y, 44.0F, 44.0F, r, 10.0F + 8.0F * hv, dev.purxiy.gfx.GfxHelper_L.withAlpha(entry.accent(), 0.18F + 0.18F * hv));
      c.pushClip(x, y, 44.0F, 44.0F, r);
      float photo = dev.purxiy.config.ConfigJpeg.appear(entry, false);
      if (photo < 1.0F) {
         this.look.time = f.time;
         this.look.fill = true;
         this.look.hover = 0.3F + 0.4F * hv;
         this.look.starScale = 0.62F;
         ConfigHelper_N.draw(c, entry, x, y, 44.0F, 44.0F, this.look);
      }

      if (photo > 0.0F) {
         dev.purxiy.config.ConfigJpeg.draw(c, entry, x, y, 44.0F, 44.0F, r, 1.04F + 0.04F * hv, 0.0F, 0.0F, false, ConfigJpeg.y.NONE, 0.0F);
      }

      c.popClip();
      c.roundRectOutline(x, y, 44.0F, 44.0F, r, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(entry.accent(), -1, 0.35F), 0.35F + 0.3F * hv));
   }

   float[] thumbRect() {
      return new float[]{this.x + 12.0F, this.y + 34.0F - 22.0F, 44.0F, 44.0F};
   }

   float[] saveButton() {
      return new float[]{this.save.x, this.save.y, this.save.w, this.save.h};
   }

   ConfigLayers.e mouseDown(float mx, float my) {
      if (mx < this.x || mx > this.x + this.w || my < this.y || my > this.y + 68.0F) {
         return ConfigLayers.e.NONE;
      } else if (this.save.hit(mx, my)) {
         this.save.press();
         return ConfigMyConfig.active() == null ? ConfigLayers.e.SAVE_AS_NEW : ConfigLayers.e.SAVE;
      } else if (this.revert.hit(mx, my)) {
         this.revert.press();
         return ConfigLayers.e.REVERT;
      } else if (this.saveAsNew.hit(mx, my)) {
         this.saveAsNew.press();
         return ConfigLayers.e.SAVE_AS_NEW;
      } else {
         return this.overName ? ConfigLayers.e.OPEN : ConfigLayers.e.NONE;
      }
   }

   static enum e {
      NONE,
      SAVE,
      REVERT,
      SAVE_AS_NEW,
      OPEN;
   }
}
