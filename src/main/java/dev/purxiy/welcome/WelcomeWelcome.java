package dev.purxiy.welcome;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.texture.TextureTexture;
import javax.annotation.Nullable;

final class WelcomeWelcome extends WelcomeContinue {
   private static final String[] GREETINGS = new String[]{"Welcome", "Добро пожаловать"};
   private static final float TILT = -0.1F;
   @Nullable
   private static TextureTexture mark;
   private final WelcomeArrowLeft start = new WelcomeArrowLeft();

   WelcomeWelcome(WelcomeScreen screen) {
      super(screen, "", "Welcome to Purxiy", "A few quick questions and Purxiy is all yours. It takes about a minute.");
   }

   @Override
   boolean full() {
      return true;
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
      boolean calm = dev.purxiy.core.asset.AssetMode.reduced();
      float cx = w / 2.0F;
      float markH = Math.max(80.0F, Math.min(120.0F, h * 0.15F));
      float markW = markH * mark.aspect();
      float bob = calm ? 0.0F : (float)Math.sin((double)(t * 1.1F)) * 3.5F;
      float markCy = h * 0.335F + bob;
      float a0 = this.in(t, 0);
      float ring = dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(WelcomeHelper_T.clamp01((t - this.enteredAt - 0.15F) / 1.1F));
      float breathe = calm ? 0.9F : 0.84F + 0.16F * (float)Math.sin((double)(t * 1.3F));
      float flare = calm ? 0.0F : Math.max(0.0F, 1.0F - Math.abs((t - this.enteredAt - 0.45F) / 0.45F));
      c.glowCircle(
         cx, markCy, markH * 0.5F, markH * (1.4F + 0.6F * flare), GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(-3069451), (0.22F * breathe + 0.2F * flare) * a0)
      );
      c.glowCircle(cx, markCy, markH * 0.28F, markH * 0.8F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.logoTint(-7860231), 0.2F * a0));
      float rx = markH * 1.55F;
      float ry = rx * 0.22F;
      float ringY = markCy + markH * 0.12F;
      WelcomeHelper_T.ring(c, cx, ringY, rx, ry, -0.1F, a0, false, ring);
      WelcomeHelper_T.moons(c, cx, ringY, rx, ry, -0.1F, t, a0 * ring, false, 3);
      float s = 0.84F + 0.16F * a0;
      c.push();
      c.scaleAround(s, cx, markCy);
      c.logo(mark, cx - markW / 2.0F, markCy - markH / 2.0F, markW, markH, GfxHelper_L.withAlpha(-1, a0));
      c.pop();
      WelcomeHelper_T.ring(c, cx, ringY, rx, ry, -0.1F, a0, true, ring);
      WelcomeHelper_T.moons(c, cx, ringY, rx, ry, -0.1F, t, a0 * ring, true, 3);
      float y = markCy - bob + markH / 2.0F + ry + 44.0F;
      float cycle = 3.4F;
      float phase = calm ? 0.5F / cycle : (Math.max(0.0F, t - this.enteredAt - 1.4F) + 0.5F) / cycle;
      int which = (int)Math.floor((double)phase) % GREETINGS.length;
      float within = (phase - (float)Math.floor((double)phase)) * cycle;
      float swap = within > cycle - 0.45F ? 1.0F - (within - (cycle - 0.45F)) / 0.45F : Math.min(1.0F, within / 0.45F);
      dev.purxiy.core.i18n.I18n.pause();
      WelcomeHelper_T.eyebrow(c, GREETINGS[which], cx, y + (1.0F - this.in(t, 1)) * 8.0F, this.in(t, 1) * dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(swap));
      dev.purxiy.core.i18n.I18n.resume();
      float a2 = this.in(t, 2);
      c.pushAlpha(a2);
      c.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, this.title, cx, y + 40.0F + (1.0F - a2) * 12.0F, 40.0F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE, -0.015F);
      c.popAlpha();
      float a3 = this.in(t, 3);
      c.pushAlpha(a3);
      float para = Math.min(520.0F, w - 64.0F);
      c.paragraph(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR, this.subtitle, cx - para / 2.0F, y + 72.0F + (1.0F - a3) * 10.0F, 14.5F, para, 1.45F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER
      );
      c.popAlpha();
      float a4 = this.in(t, 4);
      float bh = 48.0F;
      String label = "Get started";
      float bw = WelcomeArrowLeft.width(c, label, null, "arrow-right", bh);
      float by = y + 150.0F + (1.0F - a4) * 12.0F;
      c.pushAlpha(a4);
      this.start.render(f, cx - bw / 2.0F, by, bh, label, null, "arrow-right", WelcomeArrowLeft.s.PRIMARY, true, interactive && a4 > 0.6F);
      c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "or press Enter", cx, by + bh / 2.0F + 22.0F, 11.5F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE);
      c.popAlpha();
   }

   @Override
   boolean mouseDown(float mx, float my, int button) {
      if (button == 0 && this.start.hit(mx, my)) {
         this.screen.next();
         return true;
      } else {
         return false;
      }
   }

   @Override
   boolean keyPressed(int key) {
      return key == 32 && this.screen.next();
   }
}
