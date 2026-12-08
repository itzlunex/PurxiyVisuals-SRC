package dev.purxiy.config;

import javax.annotation.Nullable;

final class ConfigConfigName {
   static final float COVER = 128.0F;
   static final float BODY = 66.0F;
   static final float HEIGHT = 194.0F;
   static final float RADIUS = 18.0F;
   private static final float PAD = 16.0F;
   private static final float ROUND = 28.0F;
   final ConfigHelper_L entry;
   final dev.purxiy.core.asset.AssetHelper_O lx = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   final dev.purxiy.core.asset.AssetHelper_O ly = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   boolean placed;
   private final Object key = new Object();
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O press = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O actions = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O use;
   private final dev.purxiy.core.asset.AssetHelper_O renameShown = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final ConfigHelper_N.t look = new ConfigHelper_N.t();
   private final ConfigLike.c main = new ConfigLike.c();
   private final dev.purxiy.core.asset.AssetHelper_O loadShown = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   final ConfigLike.w export = new ConfigLike.w();
   final ConfigLike.w like = new ConfigLike.w();
   final ConfigLike.w more = new ConfigLike.w();
   float bornAt = -100.0F;
   float entered = 1.0F;
   float loadedAt = -100.0F;
   float x;
   float y;
   float w;
   boolean shown;
   boolean pressed;
   @Nullable
   private dev.purxiy.ui.widget.WidgetListener_T field;
   private String draft = "";

   ConfigConfigName(ConfigHelper_L entry) {
      this.entry = entry;
      this.use = dev.purxiy.core.asset.AssetHelper_O.snappy(ConfigMyConfig.isActive(entry) ? 1.0F : 0.0F);
   }

   float[] cover() {
      return new float[]{this.x, this.y, this.w, 128.0F};
   }

   boolean renaming() {
      return this.field != null;
   }

   void startRename() {
      this.draft = this.entry.name;
      this.field = new dev.purxiy.ui.widget.WidgetListener_T(new dev.purxiy.ui.widget.WidgetListener_T.z() {
         @Override
         public String get() {
            return ConfigConfigName.this.draft;
         }

         @Override
         public void set(String value) {
            ConfigConfigName.this.draft = value.replace('\n', ' ');
         }

         @Override
         public int maxLength() {
            return 32;
         }

         @Override
         public String placeholder() {
            return "Config name";
         }
      });
      this.field.focus();
      this.field.selectAll();
   }

   void endRename(boolean cancel) {
      if (this.field != null) {
         if (!cancel) {
            ConfigMyConfig.rename(this.entry, this.draft);
         }

         this.field = null;
      }
   }

   @Nullable
   dev.purxiy.ui.widget.WidgetListener_T field() {
      return this.field;
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float appear, boolean interactive) {
      this.x = x;
      this.y = y;
      this.w = w;
      this.shown = appear > 0.5F;
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float time = f.time;
      ConfigHelper_L e = this.entry;
      boolean community = !e.mine();
      boolean hovered = interactive && f.hover(this.key, x, y, w, 194.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float pr = this.press.target(this.pressed && hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float act = this.actions.target(hovered && !this.renaming() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float inUse = this.use.target(ConfigMyConfig.isActive(e) ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float rn = this.renameShown.target(this.renaming() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float born = Math.max(0.0F, (time - this.bornAt) * dev.purxiy.core.asset.AssetMode.CASCADE.speed());
      float arrive = born < 1.6F ? dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.min(1.0F, born / 0.55F)) : 1.0F;
      float a = appear * arrive;
      if (!(a <= 0.005F)) {
         c.push();
         c.translate(0.0F, (1.0F - a) * 18.0F - hv * 3.0F);
         c.scaleAround((0.96F + 0.04F * a) * (1.0F - pr * 0.016F), x + w / 2.0F, y + 97.0F);
         c.pushAlpha(a);
         float elevation = 0.25F + hv * 0.6F;
         float accent = Math.max(inUse * 0.85F, hv * 0.3F);
         c.shadow(
            x,
            y,
            w,
            194.0F,
            18.0F,
            22.0F + elevation * 22.0F,
            0.0F,
            0.0F,
            6.0F + elevation * 10.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.3F + elevation * 0.14F)
         );
         if (accent > 0.005F) {
            c.glow(x, y, w, 194.0F, 18.0F, 28.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.VIOLET, e.accent(), 0.5F), 0.2F * accent));
         }

         c.glass(x, y, w, 194.0F, 18.0F, dev.purxiy.ui.theme.ThemePalette.GLASS_TINT);
         if (born < 1.6F) {
            float p = born / 1.6F;
            c.glow(x, y, w, 194.0F, 18.0F, 22.0F + 30.0F * p, dev.purxiy.gfx.GfxHelper_L.withAlpha(e.accent(), 0.55F * (1.0F - p) * (1.0F - p)));
         }

         this.cover(f, c, x, y, w, hv, time, born);
         c.roundRectOutlineGradient(
            x,
            y,
            w,
            194.0F,
            18.0F,
            1.0F,
            90.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(721420287, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, e.accent(), 0.4F), 0.9F), accent),
            dev.purxiy.gfx.GfxHelper_L.lerp(150994943, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.4F), accent)
         );
         boolean live = interactive && act > 0.5F;
         float bx = x + w - 12.0F - 14.0F;
         float by = y + 12.0F + 14.0F;
         this.more.render(f, bx, by - (1.0F - stagger(act, 0)) * 4.0F, 28.0F, "ellipsis", false, 0, stagger(act, 0), live);
         bx -= 34.0F;
         if (community) {
            this.export.shown = false;
            float likeShown = e.own ? 0.0F : Math.max(stagger(act, 1), e.liked ? 1.0F : 0.0F);
            this.like.render(f, bx, by - (1.0F - likeShown) * 4.0F, 28.0F, "heart", e.liked, dev.purxiy.ui.theme.ThemePalette.PINK, likeShown, interactive && likeShown > 0.5F);
         } else {
            this.like.shown = false;
            boolean shared = ConfigMyConfig.isShared(e);
            this.export.render(f, bx, by - (1.0F - stagger(act, 1)) * 4.0F, 28.0F, "share", false, 0, stagger(act, 1), live);
            if (shared) {
               float gx = x + 12.0F + 11.0F;
               float gy = y + 12.0F + 11.0F;
               ConfigPurxiyConfigs.g status = ConfigPurxiyConfigs.status(e);
               c.circle(gx, gy, 11.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1340994014));
               c.roundRectOutline(gx - 11.0F, gy - 11.0F, 22.0F, 22.0F, 11.0F, 1.0F, 654311423);
               if (status == ConfigPurxiyConfigs.g.SENDING) {
                  float spin = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : time * 300.0F;
                  c.arc(
                     gx,
                     gy,
                     9.5F,
                     1.4F,
                     spin,
                     110.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.0F),
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.9F),
                     true
                  );
               }

               boolean waiting = status == ConfigPurxiyConfigs.g.WAITING || status == ConfigPurxiyConfigs.g.REFUSED;
               c.icon(
                  waiting ? "cloud-off" : "globe",
                  gx,
                  gy,
                  11.5F,
                  waiting ? dev.purxiy.ui.theme.ThemePalette.TEXT_3 : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.4F)
               );
            }
         }

         if (community) {
            float sy = y + 128.0F - 15.0F;
            float sx = x + 16.0F;
            c.icon("heart", sx + 5.0F, sy, 11.0F, e.liked ? dev.purxiy.ui.theme.ThemePalette.PINK : dev.purxiy.ui.theme.ThemePalette.TEXT_2);
            sx += 13.0F
               + c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ConfigLike.count(e.likes), sx + 13.0F, sy, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            c.icon("download", sx + 14.0F, sy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ConfigLike.count(e.downloads), sx + 22.0F, sy, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         if (live) {
            if (community) {
               this.tip(c, this.like, e.liked ? "Unlike" : "Like");
            } else {
               this.tip(c, this.export, "Export");
            }

            this.tip(c, this.more, "More");
         }

         float cy = y + 128.0F + 33.0F;
         float mainShown = 1.0F;
         boolean active = !community && ConfigMyConfig.isActive(e);
         String label;
         String icon;
         ConfigLike.i style;
         if (community && e.own) {
            label = "Yours";
            icon = "globe";
            style = ConfigLike.i.DONE;
         } else if (community) {
            boolean added = e.added;
            label = added ? "Added" : "Get";
            icon = added ? "check" : "download";
            style = added ? ConfigLike.i.DONE : ConfigLike.i.QUIET;
         } else if (active) {
            label = "In use";
            icon = "check";
            style = ConfigLike.i.DONE;
         } else {
            label = "Load";
            icon = null;
            style = ConfigLike.i.PRIMARY;
            mainShown = this.loadShown.target(hovered && !this.renaming() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         }

         float bw = ConfigLike.c.width(c, icon, label, 28.0F);
         float textW = w - 32.0F - bw - 10.0F;
         if (rn < 0.99F) {
            c.pushAlpha(1.0F - rn);
            if (!(mainShown > 0.01F)) {
               this.main.shown = false;
            } else {
               c.pushAlpha(mainShown);
               c.push();
               c.translate((1.0F - mainShown) * 6.0F, 0.0F);
               this.main.render(f, x + w - 16.0F - bw, cy, 28.0F, icon, label, style, interactive && !this.renaming() && mainShown > 0.5F);
               c.pop();
               c.popAlpha();
            }

            dev.purxiy.core.i18n.I18n.pause();
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, e.name, 14.5F, textW, 0.0F),
               x + 16.0F,
               cy - 10.0F,
               14.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            dev.purxiy.core.i18n.I18n.resume();
            if (community) {
               ConfigLike.face(c, e.author, x + 16.0F, cy + 4.0F, 15.0F);
               dev.purxiy.core.i18n.I18n.pause();
               c.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, e.author, 11.5F, textW - 21.0F, 0.0F),
                  x + 16.0F + 21.0F,
                  cy + 11.5F,
                  11.5F,
                  dev.purxiy.ui.theme.ThemePalette.TEXT_2,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
               dev.purxiy.core.i18n.I18n.resume();
            } else {
               String meta = ConfigLike.modules(e.moduleCount()) + "  ·  saved " + ConfigLike.ago(e.edited);
               if (c.textWidth(dev.purxiy.gfx.font.FontInterRegular.REGULAR, meta, 11.5F) > textW) {
                  meta = ConfigLike.modules(e.moduleCount());
               }

               c.text(
                  dev.purxiy.gfx.font.FontInterRegular.REGULAR,
                  dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, meta, 11.5F, textW, 0.0F),
                  x + 16.0F,
                  cy + 11.0F,
                  11.5F,
                  dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemeUniforms.tint(-3159830), hv * 0.5F),
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
            }

            c.popAlpha();
         }

         if (this.field != null) {
            c.pushAlpha(rn);
            this.field.render(f, x + 16.0F - 6.0F, cy, w - 32.0F + 12.0F, interactive);
            c.popAlpha();
         }

         c.popAlpha();
         c.pop();
      }
   }

   private void cover(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float hv, float time, float born) {
      ConfigHelper_N.t look = this.look;
      look.time = time;
      look.hover = hv;
      look.fadeBottom = 0.3F;
      look.zoom = 1.16F;
      look.drawn = Math.min(this.entered, born < 3.0F ? Math.min(1.0F, born / 1.25F) : 1.0F);
      float loaded = (time - this.loadedAt) * dev.purxiy.core.asset.AssetMode.TOGGLE.speed();
      if (loaded >= 0.0F && loaded < 1.0F) {
         look.hover = Math.max(hv, 1.0F - loaded);
      }

      look.pointerX = hv > 0.01F ? Math.max(-1.0F, Math.min(1.0F, (f.mouseX - (x + w / 2.0F)) / (w / 2.0F))) : 0.0F;
      look.pointerY = hv > 0.01F ? Math.max(-1.0F, Math.min(1.0F, (f.mouseY - (y + 64.0F)) / 64.0F)) : 0.0F;
      c.pushClip(x, y, w, 128.0F, 18.0F);
      ConfigHelper_L e = this.entry;
      float photo = dev.purxiy.config.ConfigJpeg.appear(e, false);
      if (photo < 1.0F) {
         ConfigHelper_N.draw(c, e, x, y, w, 128.0F, look);
      }

      if (photo > 0.0F) {
         float zoom = 1.03F + 0.04F * hv;
         dev.purxiy.config.ConfigJpeg.draw(c, e, x, y, w, 128.0F, 18.0F, zoom, look.pointerX * 0.6F, look.pointerY * 0.6F, false, ConfigJpeg.y.BOTTOM, 0.4F);
      }

      if (dev.purxiy.config.ConfigJpeg.importing(e)) {
         ConfigLike.reading(c, x, y, w, 128.0F, time);
      }

      if (loaded >= 0.0F && loaded < 1.0F) {
         float p = dev.purxiy.core.asset.AssetListener_U.CUBIC_IN_OUT.apply(loaded);
         float band = 70.0F;
         float bx = x - band * 2.0F + (w + band * 3.0F) * p;
         c.push();
         c.rotateAround(0.32F, bx + band / 2.0F, y + 64.0F);
         int light = dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.16F * (1.0F - loaded));
         c.roundRectGradient(bx - band / 2.0F, y - 60.0F, band / 2.0F, 248.0F, 0.0F, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(light, 0.0F), light);
         c.roundRectGradient(bx, y - 60.0F, band / 2.0F, 248.0F, 0.0F, 0.0F, light, dev.purxiy.gfx.GfxHelper_L.withAlpha(light, 0.0F));
         c.pop();
      }

      c.popClip();
   }

   private void tip(dev.purxiy.gfx.GfxAlphaDepth c, ConfigLike.w round, String label) {
      float a = (round.hover.value() - 0.55F) / 0.45F;
      if (a > 0.01F) {
         ConfigLike.tooltip(c, round.x + round.d / 2.0F, round.y + round.d, dev.purxiy.core.i18n.I18n.shown(label), null, Math.min(1.0F, a), true);
      }
   }

   private static float stagger(float v, int i) {
      return Math.max(0.0F, Math.min(1.0F, v * 1.3F - (float)i * 0.15F));
   }

   ConfigConfigName.HitKind hit(float mx, float my) {
      if (!this.shown) {
         return ConfigConfigName.HitKind.NONE;
      } else if (this.field != null && this.field.contains(mx, my)) {
         return ConfigConfigName.HitKind.FIELD;
      } else if (this.more.hit(mx, my)) {
         return ConfigConfigName.HitKind.MORE;
      } else if (this.entry.mine() ? !this.export.hit(mx, my) : !this.like.hit(mx, my)) {
         if (this.main.hit(mx, my)) {
            return this.entry.mine() ? ConfigConfigName.HitKind.LOAD : (this.entry.own ? ConfigConfigName.HitKind.OPEN : ConfigConfigName.HitKind.GET);
         } else {
            return mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + 194.0F ? ConfigConfigName.HitKind.OPEN : ConfigConfigName.HitKind.NONE;
         }
      } else {
         return this.entry.mine() ? ConfigConfigName.HitKind.EXPORT : ConfigConfigName.HitKind.LIKE;
      }
   }

   boolean contains(float mx, float my) {
      return this.shown && mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + 194.0F;
   }

   void pressMain() {
      this.main.press();
   }

   static enum HitKind {
      NONE,
      OPEN,
      LOAD,
      GET,
      EXPORT,
      LIKE,
      MORE,
      FIELD;
   }
}
