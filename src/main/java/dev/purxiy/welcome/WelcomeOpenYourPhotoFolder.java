package dev.purxiy.welcome;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;

final class WelcomeOpenYourPhotoFolder extends WelcomeContinue {
   private static final float HEIGHT = 226.0F;
   private static final float DIAMETER = 178.0F;
   private static final float TILT = -0.12F;
   private static final String[] HOW = new String[]{"Open your photo folder", "Put a picture of yourself in it", "It shows up here: drag to frame it"};
   private final boolean alone;
   private final WelcomeArrowLeft folder = new WelcomeArrowLeft();
   private final WelcomeArrowLeft remove = new WelcomeArrowLeft();
   private final WelcomeArrowLeft reset = new WelcomeArrowLeft();
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O[] done = new dev.purxiy.core.asset.AssetHelper_O[]{dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F), dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F), dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F)};
   private final Object photoKey = new Object();
   private float pcx;
   private float pcy;
   private float diameter;
   private boolean dragging;
   private boolean dragged;
   private float lastX;
   private float lastY;
   private boolean openedFolder;

   WelcomeOpenYourPhotoFolder(WelcomeScreen screen, boolean alone) {
      super(
         screen,
         "Profile photo",
         alone ? "Your profile photo" : "Put a face to your profile",
         alone
            ? "Put a picture in your photo folder and it shows up here. Drag to move it, scroll to zoom."
            : "Your profile shows this photo instead of your skin. Click the button, put a picture in the folder that opens, and it appears here."
      );
      this.alone = alone;
   }

   @Override
   String nextLabel() {
      return this.alone ? "Done" : (dev.purxiy.core.image.ImageLoader.present() ? "Continue" : "Skip for now");
   }

   @Override
   float height(float w) {
      return 226.0F;
   }

   @Override
   void render(UiCanvas f, float x, float y, float w, boolean interactive) {
      GfxAlphaDepth c = f.canvas;
      float t = f.time;
      boolean present = dev.purxiy.core.image.ImageLoader.present();
      float a = this.in(t, 3);
      this.diameter = 178.0F;
      this.pcx = x + 20.0F + 89.0F;
      this.pcy = y + 113.0F;
      c.push();
      c.translate(0.0F, (1.0F - a) * 14.0F);
      c.pushAlpha(a);
      this.photo(f, c, present, interactive && a > 0.8F);
      c.popAlpha();
      c.pop();
      float right = this.pcx + 89.0F + 60.0F;
      float rw = x + w - right;
      boolean[] steps = new boolean[]{this.openedFolder || present, present, present};

      for (int i = 0; i < 3; i++) {
         float b = this.in(t, 4 + i);
         float ly = y + 26.0F + (float)(i * 40) + (1.0F - b) * 8.0F;
         float d = this.done[i].target(steps[i] ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         c.pushAlpha(b);
         this.badge(c, i, right + 11.0F, ly, d);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, HOW[i], 13.5F, rw - 34.0F, 0.0F),
            right + 34.0F,
            ly,
            13.5F,
            GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, d),
            dev.purxiy.gfx.font.FontMode2.LEFT,
            FontMode.MIDDLE
         );
         c.popAlpha();
      }

      float b = this.in(t, 7);
      c.pushAlpha(b);
      float by = y + 26.0F + 120.0F + 20.0F + (1.0F - b) * 8.0F;
      float var20 = right + this.folder.render(f, right, by, 40.0F, "Open photo folder", "folder-open", null, WelcomeArrowLeft.s.ACCENT, true, interactive && b > 0.8F) + 8.0F;
      if (present) {
         this.remove.render(f, var20, by, 40.0F, "", "trash-2", null, WelcomeArrowLeft.s.GLASS, true, interactive && b > 0.8F);
         tooltip(c, "Remove photo", var20 + 20.0F, by - 30.0F, this.remove.hover());
         var20 += 46.0F;
         if (dev.purxiy.core.image.ImageLoader.framedByHand()) {
            this.reset.render(f, var20, by, 40.0F, "", "rotate-ccw", null, WelcomeArrowLeft.s.GLASS, true, interactive && b > 0.8F);
            tooltip(c, "Reset framing", var20 + 20.0F, by - 30.0F, this.reset.hover());
         }
      }

      String problem = dev.purxiy.core.image.ImageLoader.problem();
      String line = problem != null ? problem : (present ? "Drag the photo to move it  ·  Scroll to zoom" : "PNG or JPG  ·  or drop a picture on this window");
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, line, 11.5F, rw + 20.0F, 0.0F),
         right,
         by + 38.0F,
         11.5F,
         problem != null ? ThemePalette.PINK : ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE
      );
      c.popAlpha();
   }

   private void photo(UiCanvas f, GfxAlphaDepth c, boolean present, boolean interactive) {
      float t = f.time;
      float d = this.diameter;
      float r = d / 2.0F;
      float cx = this.pcx;
      float cy = this.pcy;
      boolean inside = interactive && f.insideCircle(cx, cy, r);
      if (inside || this.dragging) {
         f.claim(this.photoKey, present ? UiCanvas.e.MOVE : UiCanvas.e.HAND);
      }

      float hv = this.hover.target(!inside && !this.dragging ? 0.0F : 1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float since = t - dev.purxiy.core.image.ImageLoader.changedAt();
      float pop = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(WelcomeHelper_T.clamp01(since / 0.6F));
      float rx = r * 1.42F;
      float ry = rx * 0.24F;
      float ringY = cy + r * 0.16F;
      c.softCircle(cx, cy + r * 0.16F, r * 0.92F, 34.0F, 1509949440);
      c.glowCircle(cx, cy, r, 30.0F + 10.0F * hv, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.24F + 0.12F * hv));
      WelcomeHelper_T.ring(c, cx, ringY, rx, ry, -0.12F, 0.85F, false, 1.0F);
      WelcomeHelper_T.moons(c, cx, ringY, rx, ry, -0.12F, t, 0.85F, false, 3);
      if (present) {
         float s = (0.9F + 0.1F * pop) * (1.0F + 0.015F * hv);
         float ds = d * s;
         dev.purxiy.core.image.ImageLoader.draw(c, cx - ds / 2.0F, cy - ds / 2.0F, ds, ds / 2.0F, GfxHelper_L.withAlpha(-1, pop));
         c.pushClip(cx - ds / 2.0F, cy - ds / 2.0F, ds, ds, ds / 2.0F);
         c.circleRadial(cx - ds * 0.2F, cy - ds * 0.26F, ds * 0.55F, 452984831, 16777215);
         c.popClip();
         c.arc(cx, cy, ds / 2.0F + 0.5F, 1.6F, -90.0F, 360.0F, GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.8F + 0.2F * hv), GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.55F), false);
         if (since < 0.9F) {
            float k = since / 0.9F;
            c.ring(cx, cy, r + 4.0F + k * 34.0F, 2.0F * (1.0F - k), GfxHelper_L.withAlpha(ThemePalette.PINK, 0.5F * (1.0F - k)));
         }
      } else {
         c.circle(cx, cy, r, dev.purxiy.ui.theme.ThemeUniforms.tint(-15593948));
         c.circle(cx, cy, r, GfxHelper_L.lerp(234881023, 385875967, hv));
         c.circleRadial(cx, cy - r * 0.2F, r, dev.purxiy.ui.theme.ThemeUniforms.tint(347414516), 0);
         float turn = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : t * 12.0F;
         int dash = GfxHelper_L.withAlpha(ThemePalette.TEXT_2, 0.35F + 0.35F * hv);

         for (int k = 0; k < 18; k++) {
            c.arc(cx, cy, r - 1.0F, 1.4F, turn + (float)(k * 20), 11.0F, dash);
         }

         c.icon("image-plus", cx, cy - 10.0F, 30.0F, GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hv));
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "No photo yet", cx, cy + 22.0F, 11.5F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
      }

      if (dev.purxiy.core.image.ImageLoader.busy()) {
         float spin = t * 5.0F;
         c.arc(cx, cy, r + 7.0F, 2.2F, (float)Math.toDegrees((double)spin), 100.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.0F), ThemePalette.MAGENTA, true);
      }

      WelcomeHelper_T.ring(c, cx, ringY, rx, ry, -0.12F, 0.85F, true, 1.0F);
      WelcomeHelper_T.moons(c, cx, ringY, rx, ry, -0.12F, t, 0.85F, true, 3);
      String name = dev.purxiy.core.module.ModuleRegistry.PROFILE.displayName();
      dev.purxiy.core.i18n.I18n.pause();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, name, 13.0F, d + 40.0F, 0.0F),
         cx,
         cy + r + 30.0F,
         13.0F,
         ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         FontMode.MIDDLE
      );
      dev.purxiy.core.i18n.I18n.resume();
   }

   private static void tooltip(GfxAlphaDepth c, String text, float cx, float cy, float alpha) {
      if (!(alpha <= 0.01F)) {
         float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, 11.0F);
         float w = tw + 18.0F;
         float h = 24.0F;
         c.pushAlpha(alpha);
         c.shadow(cx - w / 2.0F, cy - h / 2.0F + 3.0F * (1.0F - alpha), w, h, 8.0F, 14.0F, 0.0F, 0.0F, 4.0F, 1711276032);
         c.roundRect(cx - w / 2.0F, cy - h / 2.0F + 3.0F * (1.0F - alpha), w, h, 8.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-233434583));
         c.roundRectOutline(cx - w / 2.0F, cy - h / 2.0F + 3.0F * (1.0F - alpha), w, h, 8.0F, 1.0F, 620756991);
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, cx, cy + 3.0F * (1.0F - alpha), 11.0F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
         c.popAlpha();
      }
   }

   private void badge(GfxAlphaDepth c, int i, float cx, float cy, float done) {
      c.ring(cx, cy, 11.0F, 1.4F, GfxHelper_L.lerp(872415231, 16777215, done));
      if (done < 0.999F) {
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, String.valueOf(i + 1), cx, cy + 0.5F, 11.0F, GfxHelper_L.withAlpha(ThemePalette.TEXT_2, 1.0F - done), dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
      }

      if (done > 0.01F) {
         float s = 0.55F + 0.45F * done;
         c.pushAlpha(done);
         c.glowCircle(cx, cy, 11.0F * s, 14.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.3F));
         c.roundRectGradient(cx - 11.0F * s, cy - 11.0F * s, 22.0F * s, 22.0F * s, 11.0F * s, 135.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
         c.icon("check", cx, cy + 0.5F, 12.0F * s, ThemePalette.TEXT);
         c.popAlpha();
      }
   }

   private boolean onPhoto(float mx, float my) {
      float dx = mx - this.pcx;
      float dy = my - this.pcy;
      return dx * dx + dy * dy <= this.diameter * this.diameter / 4.0F;
   }

   void openFolder() {
      dev.purxiy.core.image.ImageLoader.openFolder();
      this.openedFolder = true;
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
   }

   @Override
   boolean mouseDown(float mx, float my, int button) {
      if (this.folder.hit(mx, my)) {
         this.openFolder();
         return true;
      } else if (this.remove.hit(mx, my)) {
         dev.purxiy.core.image.ImageLoader.remove();
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         return true;
      } else if (this.reset.hit(mx, my) && dev.purxiy.core.image.ImageLoader.framedByHand()) {
         dev.purxiy.core.image.ImageLoader.resetFrame();
         dev.purxiy.core.image.ImageLoader.saveFrame();
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
         return true;
      } else if (button == 0 && this.onPhoto(mx, my)) {
         if (dev.purxiy.core.image.ImageLoader.present()) {
            this.dragging = true;
            this.dragged = false;
            this.lastX = mx;
            this.lastY = my;
         } else {
            this.openFolder();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   void mouseDrag(float mx, float my) {
      if (this.dragging) {
         dev.purxiy.core.image.ImageLoader.pan((mx - this.lastX) / this.diameter, (my - this.lastY) / this.diameter);
         this.dragged = this.dragged | Math.abs(mx - this.lastX) + Math.abs(my - this.lastY) > 0.5F;
         this.lastX = mx;
         this.lastY = my;
      }
   }

   @Override
   void mouseUp(float mx, float my) {
      if (this.dragging) {
         this.dragging = false;
         if (this.dragged) {
            dev.purxiy.core.image.ImageLoader.saveFrame();
         }
      }
   }

   @Override
   boolean scroll(float mx, float my, double amount) {
      if (dev.purxiy.core.image.ImageLoader.present() && this.onPhoto(mx, my)) {
         dev.purxiy.core.image.ImageLoader.zoom((float)Math.pow(1.12, amount), (mx - this.pcx) / this.diameter, (my - this.pcy) / this.diameter);
         dev.purxiy.core.image.ImageLoader.saveFrame();
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SLIDER_TICK, 0.9F + 0.1F * dev.purxiy.core.image.ImageLoader.zoomLevel() / 4.0F);
         return true;
      } else {
         return false;
      }
   }

   @Override
   void leave() {
      this.dragging = false;
   }
}
