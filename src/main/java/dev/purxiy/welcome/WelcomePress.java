package dev.purxiy.welcome;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.texture.TextureTexture;
import javax.annotation.Nullable;

final class WelcomePress extends WelcomeContinue {
   private static final float CARD_W = 420.0F;
   private static final float CARD_H = 168.0F;
   private static final int SPARKS = 30;
   private static final float TILT = -0.12F;
   @Nullable
   private static TextureTexture mark;
   private final WelcomeArrowLeft play = new WelcomeArrowLeft();
   private final WelcomeArrowLeft open = new WelcomeArrowLeft();
   private final boolean fromMenu;

   WelcomePress(WelcomeScreen screen, boolean fromMenu) {
      super(screen, "", "You're all set", "Everything is saved. You can change all of it later in Client and Profile.");
      this.fromMenu = fromMenu;
   }

   @Override
   boolean full() {
      return true;
   }

   @Override
   String title() {
      return "You're all set, " + dev.purxiy.core.module.ModuleRegistry.PROFILE.displayName() + "!";
   }

   @Override
   void render(UiCanvas f, float x0, float y0, float w0, boolean interactive) {
      GfxAlphaDepth c = f.canvas;
      if (mark == null) {
         mark = TextureTexture.load("textures/brand/mark.png");
      }

      float w = c.width();
      float h = c.height();
      float t = f.time;
      float cx = w / 2.0F;
      float top = Math.max(70.0F, h * 0.5F - 250.0F);
      float a0 = this.in(t, 0);
      c.pushAlpha(a0);
      String name = dev.purxiy.core.module.ModuleRegistry.PROFILE.displayName();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.BOLD,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.BOLD, this.title(), 36.0F, w - 80.0F, 0.0F),
         cx,
         top + (1.0F - a0) * 12.0F,
         36.0F,
         ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         FontMode.MIDDLE,
         -0.015F
      );
      c.popAlpha();
      float a1 = this.in(t, 1);
      c.pushAlpha(a1);
      float para = Math.min(520.0F, w - 64.0F);
      c.paragraph(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR, this.subtitle, cx - para / 2.0F, top + 30.0F + (1.0F - a1) * 10.0F, 14.0F, para, 1.45F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER
      );
      c.popAlpha();
      float a2 = this.in(t, 2);
      float cardX = cx - 210.0F;
      float cardY = top + 92.0F + (1.0F - a2) * 16.0F;
      c.pushAlpha(a2);
      this.card(c, t, cardX, cardY, name);
      c.popAlpha();
      this.sparks(c, t, cardX + 30.0F + 46.0F, cardY + 84.0F + 12.0F);
      float a3 = this.in(t, 3);
      c.pushAlpha(a3);
      float ky = cardY + 168.0F + 42.0F + (1.0F - a3) * 8.0F;
      String key = dev.purxiy.ui.canvas.CanvasNone.keyName(WelcomeTheEssentials.menuKey());
      String before = dev.purxiy.core.i18n.I18n.shown("Press");
      String after = dev.purxiy.core.i18n.I18n.shown("to open Purxiy any time");
      dev.purxiy.core.i18n.I18n.pause();
      float gap = after.startsWith(",") ? 2.0F : 10.0F;
      float bw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, before, 13.0F);
      float aw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, after, 13.0F);
      float kw = Math.max(21.0F, c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, key, 11.0F) + 12.0F);
      float total = bw + 10.0F + kw + gap + aw;
      float kx = cx - total / 2.0F;
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, before, kx, ky, 13.0F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      c.glow(kx + bw + 10.0F, ky - 10.5F, kw, 21.0F, 6.0F, 12.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.3F));
      dev.purxiy.ui.canvas.CanvasNone.keyCap(c, key, kx + bw + 10.0F, ky, 11.0F, ThemePalette.TEXT);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, after, kx + bw + 10.0F + kw + gap, ky, 13.0F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      dev.purxiy.core.i18n.I18n.resume();
      c.popAlpha();
      float a4 = this.in(t, 4);
      c.pushAlpha(a4);
      float by = ky + 62.0F + (1.0F - a4) * 10.0F;
      float bh = 46.0F;
      boolean live = interactive && a4 > 0.7F;
      if (this.fromMenu) {
         float ow = WelcomeArrowLeft.width(c, "Back to Purxiy", null, "arrow-right", bh);
         this.open.render(f, cx - ow / 2.0F, by, bh, "Back to Purxiy", null, "arrow-right", WelcomeArrowLeft.s.PRIMARY, true, live);
      } else {
         float pw = WelcomeArrowLeft.width(c, "Start playing", "play", null, bh);
         float ow = WelcomeArrowLeft.width(c, "Open Purxiy", null, "arrow-right", bh);
         float bx = cx - (pw + 12.0F + ow) / 2.0F;
         this.play.render(f, bx, by, bh, "Start playing", "play", null, WelcomeArrowLeft.s.GLASS, true, live);
         this.open.render(f, bx + pw + 12.0F, by, bh, "Open Purxiy", null, "arrow-right", WelcomeArrowLeft.s.PRIMARY, true, live);
      }

      c.popAlpha();
   }

   private void card(GfxAlphaDepth c, float t, float x, float y, String name) {
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, 420.0F, 168.0F, 22.0F, 0.45F, 0.5F);
      c.glowCircle(x + 105.0F, y + 100.8F, 40.0F, 120.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.14F));
      float markH = 15.0F;
      float markW = markH * mark.aspect();
      c.logo(mark, x + 24.0F, y + 26.0F - markH / 2.0F, markW, markH, GfxHelper_L.withAlpha(-1, 0.85F));
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "PURXIY ID", x + 24.0F + markW + 8.0F, y + 26.0F, 9.5F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, 0.12F);
      float d = 92.0F;
      float pcx = x + 30.0F + d / 2.0F;
      float pcy = y + 84.0F + 12.0F;
      float rx = d * 0.74F;
      float ry = rx * 0.24F;
      float ringY = pcy + d * 0.08F;
      c.glowCircle(pcx, pcy, d / 2.0F, 26.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.3F));
      WelcomeHelper_T.ring(c, pcx, ringY, rx, ry, -0.12F, 0.9F, false, 1.0F);
      WelcomeHelper_T.moons(c, pcx, ringY, rx, ry, -0.12F, t, 0.9F, false, 2);
      dev.purxiy.core.image.ImageLoader.drawOrInitial(c, pcx, pcy, d, name);
      c.arc(pcx, pcy, d / 2.0F + 0.5F, 1.5F, -90.0F, 360.0F, GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.9F), GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.5F), false);
      WelcomeHelper_T.ring(c, pcx, ringY, rx, ry, -0.12F, 0.9F, true, 1.0F);
      WelcomeHelper_T.moons(c, pcx, ringY, rx, ry, -0.12F, t, 0.9F, true, 2);
      float tx = pcx + d / 2.0F + 34.0F;
      float room = x + 420.0F - 24.0F - tx;
      dev.purxiy.core.i18n.I18n.pause();
      c.textGradient(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, name, 24.0F, room, 0.0F),
         tx,
         pcy - 14.0F,
         24.0F,
         ThemePalette.TEXT,
         dev.purxiy.ui.theme.ThemeUniforms.tint(-1780481),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE,
         -0.01F
      );
      dev.purxiy.core.i18n.I18n.resume();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, dev.purxiy.stats.StatsOverview.orbitLine(), 12.0F, room, 0.0F),
         tx,
         pcy + 16.0F,
         12.0F,
         ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE
      );
      double scale = dev.purxiy.core.module.ModuleRegistry.INTERFACE.scale.get();
      String[][] chips = new String[][]{
         {"globe", dev.purxiy.core.i18n.I18n.russian() ? "Русский" : "English"},
         {"scaling", scale < 0.95 ? "Small" : (scale > 1.1 ? "Large" : "Default")},
         {"venetian-mask", dev.purxiy.core.module.ModuleRegistry.NICK_HIDER.enabled() ? "Streamer mode" : null}
      };
      float chipX = tx;
      float chipY = pcy + 46.0F;

      for (String[] chip : chips) {
         if (chip[1] != null) {
            boolean own = chip[0].equals("globe");
            if (own) {
               dev.purxiy.core.i18n.I18n.pause();
            }

            float cw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, chip[1], 11.0F) + 36.0F;
            if (chipX + cw > x + 420.0F - 20.0F) {
               if (own) {
                  dev.purxiy.core.i18n.I18n.resume();
               }
               break;
            }

            c.roundRect(chipX, chipY - 12.0F, cw, 24.0F, 12.0F, 285212671);
            c.roundRectOutline(chipX, chipY - 12.0F, cw, 24.0F, 12.0F, 1.0F, 486539263);
            c.icon(chip[0], chipX + 14.0F, chipY, 11.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-3561729));
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, chip[1], chipX + 25.0F, chipY, 11.0F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
            if (own) {
               dev.purxiy.core.i18n.I18n.resume();
            }

            chipX += cw + 6.0F;
         }
      }
   }

   private void sparks(GfxAlphaDepth c, float t, float cx, float cy) {
      float age = t - this.enteredAt - 0.25F;
      if (!(age <= 0.0F) && !(age > 1.8F) && !dev.purxiy.core.asset.AssetMode.reduced()) {
         float k = age / 1.8F;
         c.ring(cx, cy, 48.0F + dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(Math.min(1.0F, age / 0.9F)) * 60.0F, 2.2F * (1.0F - k), GfxHelper_L.withAlpha(ThemePalette.PINK, 0.55F * (1.0F - k)));

         for (int i = 0; i < 30; i++) {
            float angle = WelcomeHelper_T.hash(i * 3 + 101) * (float) (Math.PI * 2);
            float speed = 70.0F + 150.0F * WelcomeHelper_T.hash(i * 3 + 102);
            float travel = dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(Math.min(1.0F, age / 1.3F)) * speed;
            float px = cx + (float)Math.cos((double)angle) * travel;
            float py = cy + (float)Math.sin((double)angle) * travel * 0.8F + age * age * 14.0F;
            float r = 1.2F + 1.6F * WelcomeHelper_T.hash(i * 3 + 103);
            float a = (1.0F - k) * (1.0F - k);
            int color = i % 3 == 0 ? ThemePalette.PINK : (i % 3 == 1 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-3561729) : -1);
            c.glowCircle(px, py, r, r * 5.0F, GfxHelper_L.withAlpha(color, 0.4F * a));
            c.circle(px, py, r, GfxHelper_L.withAlpha(color, a));
         }
      }
   }

   @Override
   boolean mouseDown(float mx, float my, int button) {
      if (this.open.hit(mx, my)) {
         this.screen.finish(!this.fromMenu);
         return true;
      } else if (!this.fromMenu && this.play.hit(mx, my)) {
         this.screen.finish(false);
         return true;
      } else {
         return false;
      }
   }
}
