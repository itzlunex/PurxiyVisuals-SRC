package dev.purxiy.config;

import java.util.function.BiConsumer;
import javax.annotation.Nullable;

final class ConfigSparkles extends ConfigHelper_G {
   private static final float TILE = 96.0F;
   private static final String[] ICONS = new String[]{"sparkles", "copy"};
   private static final String[] TITLES = new String[]{"Blank", "Current setup"};
   private static final String[] LINES = new String[]{"Purxiy as new, nothing set up", "Everything you have on now"};
   private final dev.purxiy.ui.widget.WidgetListener_T name;
   private final BiConsumer<String, Boolean> create;
   private final ConfigLike.c cancel = new ConfigLike.c();
   private final ConfigLike.c make = new ConfigLike.c();
   private final Object[] tileKeys = new Object[]{new Object(), new Object()};
   private final dev.purxiy.core.asset.AssetHelper_O[] tileHover = new dev.purxiy.core.asset.AssetHelper_O[]{dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F), dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F)};
   private final dev.purxiy.core.asset.AssetHelper_O chosen;
   private final float[] tileX = new float[2];
   private float tileY;
   private float tileW;
   private String draft;
   private int start;

   ConfigSparkles(float[] origin, boolean blank, BiConsumer<String, Boolean> create) {
      super(origin);
      this.create = create;
      this.start = blank ? 0 : 1;
      this.chosen = dev.purxiy.core.asset.AssetHelper_O.snappy((float)this.start);
      this.draft = ConfigMyConfig.newName();
      this.name = new dev.purxiy.ui.widget.WidgetListener_T(new dev.purxiy.ui.widget.WidgetListener_T.z() {
         @Override
         public String get() {
            return ConfigSparkles.this.draft;
         }

         @Override
         public void set(String value) {
            ConfigSparkles.this.draft = value.replace('\n', ' ');
         }

         @Override
         public int maxLength() {
            return 32;
         }

         @Override
         public String placeholder() {
            return "Config name";
         }
      }).onSubmit(this::submit);
      this.name.focus();
      this.name.selectAll();
   }

   @Override
   float width() {
      return 470.0F;
   }

   @Override
   String title() {
      return "New config";
   }

   @Nullable
   @Override
   String subtitle() {
      return "A config keeps your whole setup: modules, settings, HUD and keys.";
   }

   @Override
   float bodyHeight(dev.purxiy.gfx.GfxAlphaDepth c, float w) {
      return 198.0F;
   }

   @Override
   void body(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, boolean interactive) {
      this.name.render(f, x, y + 16.0F, w, interactive);
      float labelY = y + 32.0F + 26.0F;
      ConfigLike.label(c, "START FROM", x, labelY, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT);
      this.tileY = labelY + 14.0F;
      this.tileW = (w - 12.0F) / 2.0F;
      float glide = this.chosen.target((float)this.start).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));

      for (int i = 0; i < 2; i++) {
         this.tileX[i] = x + (float)i * (this.tileW + 12.0F);
         float picked = Math.max(0.0F, 1.0F - Math.abs(glide - (float)i));
         this.tile(f, c, i, this.tileX[i], this.tileY, this.tileW, picked, interactive);
      }

      String note = this.start == 0 ? "Your keybinds and menu settings stay as they are." : "It is in use right away: change things, then press Save.";
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, note, 11.5F, w, 0.0F),
         x,
         this.tileY + 96.0F + 20.0F,
         11.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private void tile(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, int i, float x, float y, float w, float picked, boolean interactive) {
      boolean hovered = interactive && f.hover(this.tileKeys[i], x, y, w, 96.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      float hv = this.tileHover[i].target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float r = 16.0F;
      if (picked > 0.01F) {
         c.glow(x, y, w, 96.0F, r, 20.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.16F * picked));
      }

      c.roundRect(
         x, y, w, 96.0F, r, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(184549375, 318767103, hv), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.11F), picked)
      );
      c.roundRectOutline(
         x,
         y,
         w,
         96.0F,
         r,
         1.0F,
         dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(385875967, 721420287, hv), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.6F), picked)
      );
      ConfigHelper_G.iconTile(c, x + 14.0F, y + 14.0F + 16.0F, 32.0F, ICONS[i], dev.purxiy.ui.theme.ThemePalette.MAGENTA, picked);
      float mx = x + w - 14.0F - 8.0F;
      float my = y + 14.0F + 8.0F;
      c.roundRectOutline(
         mx - 8.0F, my - 8.0F, 16.0F, 16.0F, 8.0F, 1.2F, dev.purxiy.gfx.GfxHelper_L.lerp(1090519039, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.9F), picked)
      );
      if (picked > 0.01F) {
         c.circle(mx, my, 4.5F * picked, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), picked));
      }

      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         TITLES[i],
         x + 14.0F,
         y + 96.0F - 34.0F,
         13.5F,
         dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, Math.max(picked, hv)),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, LINES[i], 11.5F, w - 28.0F, 0.0F),
         x + 14.0F,
         y + 96.0F - 16.0F,
         11.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   @Override
   void footer(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float left, float right, float cy, boolean interactive) {
      float mw = ConfigLike.c.width(c, "plus", "Create config", 34.0F);
      this.make.render(f, right - mw, cy, 34.0F, "plus", "Create config", ConfigLike.i.PRIMARY, interactive);
      float cw = ConfigLike.c.width(c, null, "Cancel", 34.0F);
      this.cancel.render(f, right - mw - 8.0F - cw, cy, 34.0F, null, "Cancel", ConfigLike.i.TEXT, interactive);
   }

   @Override
   boolean press(float mx, float my) {
      if (this.name.mouseDown(mx, my)) {
         return true;
      } else {
         for (int i = 0; i < 2; i++) {
            if (mx >= this.tileX[i] && mx <= this.tileX[i] + this.tileW && my >= this.tileY && my <= this.tileY + 96.0F) {
               if (this.start != i) {
                  this.start = i;
                  dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
               }

               return true;
            }
         }

         if (this.cancel.hit(mx, my)) {
            this.cancel.press();
            this.close();
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
            return true;
         } else if (this.make.hit(mx, my)) {
            this.make.press();
            this.submit();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   void submit() {
      if (!this.closing()) {
         this.close();
         this.create.accept(this.draft, this.start == 0);
      }
   }

   @Override
   boolean key(int key, boolean control) {
      if (key == 256) {
         return false;
      } else if (this.name.focused()) {
         this.name.keyPressed(key);
         return true;
      } else if (key != 263 && key != 262) {
         return false;
      } else {
         this.start = key == 263 ? 0 : 1;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
         return true;
      }
   }

   @Override
   void typed(int codepoint) {
      if (!this.name.focused()) {
         this.name.focus();
      }

      this.name.charTyped(codepoint);
   }

   @Override
   void mouseDrag(float mx, float my) {
      this.name.mouseDrag(mx, my);
   }

   @Override
   void mouseUp() {
      this.name.mouseUp();
   }

   void dev(int start, @Nullable String name) {
      this.start = start;
      if (name != null) {
         this.draft = name;
      }
   }
}
