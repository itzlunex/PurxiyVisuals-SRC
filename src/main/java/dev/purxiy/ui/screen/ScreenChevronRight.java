package dev.purxiy.ui.screen;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.widget.WidgetHelper_X;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.ui.canvas.CanvasNone;
import dev.purxiy.gfx.GfxHelper_L;

final class ScreenChevronRight {
   static final float HEIGHT = 112.0F;
   static final float RADIUS = 18.0F;
   private static final float PAD = 18.0F;
   private static final float SWITCH_W = 40.0F;
   private static final float SWITCH_H = 22.0F;
   private static final float BUTTON = 28.0F;
   final SettingGroup module;
   final Object key = new Object();
   final Object settingsKey = new Object();
   private final AssetHelper_O hover = AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O press = AssetHelper_O.snappy(0.0F);
   private final AssetHelper_O active;
   private final AssetHelper_O buttonHover = AssetHelper_O.smooth(0.0F);
   private final WidgetHelper_X toggle;
   private float rippleStart = -10.0F;
   private float rippleX;
   private float rippleY;
   float x;
   float y;
   float w;
   float h;
   boolean pressed;

   ScreenChevronRight(SettingGroup module) {
      this.module = module;
      this.active = AssetHelper_O.snappy(module.switchedOn() ? 1.0F : 0.0F);
      this.toggle = new WidgetHelper_X(module.switchedOn());
   }

   boolean hasSettingsButton() {
      return this.module.toggleable() && !this.module.settings().isEmpty();
   }

   boolean overSettingsButton(float mx, float my) {
      if (!this.hasSettingsButton()) {
         return false;
      } else {
         float bx = this.x + this.w - 18.0F - 40.0F - 10.0F - 28.0F;
         float by = this.y + 19.0F;
         return mx >= bx && mx <= bx + 28.0F && my >= by && my <= by + 28.0F;
      }
   }

   boolean overSwitch(float mx, float my) {
      float sx = this.x + this.w - 18.0F - 40.0F;
      float sy = this.y + 22.0F;
      return this.module.toggleable() && mx >= sx - 6.0F && mx <= sx + 40.0F + 6.0F && my >= sy - 6.0F && my <= sy + 22.0F + 6.0F;
   }

   void ripple(float time, float mx, float my) {
      this.rippleStart = time;
      this.rippleX = mx;
      this.rippleY = my;
   }

   void render(UiCanvas f, float x, float y, float w, float appear, float shiftX, boolean interactive) {
      this.x = x;
      this.y = y;
      this.w = w;
      this.h = 112.0F;
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float dt = f.dt;
      boolean hovered = interactive && f.hover(this.key, x, y, w, 112.0F, UiCanvas.e.HAND);
      boolean overButton = hovered && this.overSettingsButton(f.mouseX, f.mouseY);
      if (overButton) {
         f.claim(this.settingsKey, UiCanvas.e.HAND);
      }

      float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
      float pr = this.press.target(this.pressed && hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(dt));
      float act = this.active.target(this.module.switchedOn() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(dt));
      float bh = this.buttonHover.target(overButton ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
      float on = Math.max(0.0F, Math.min(1.0F, act));
      c.push();
      c.translate(shiftX * (1.0F - appear), (1.0F - appear) * 18.0F - hv * 2.5F);
      c.scaleAround((0.97F + 0.03F * appear) * (1.0F - pr * 0.018F), x + w / 2.0F, y + 56.0F);
      c.pushAlpha(appear);
      dev.purxiy.ui.canvas.CanvasNone.surface(c, x, y, w, 112.0F, 18.0F, 0.25F + hv * 0.55F, Math.max(on * 0.5F, hv * 0.3F));
      this.drawRipple(c, f.time);
      dev.purxiy.ui.canvas.CanvasNone.iconTile(c, x + 18.0F, y + 18.0F, 40.0F, 12.0F, this.module.icon(), on, hv);
      if (this.module.toggleable()) {
         this.toggle.render(f, x + w - 18.0F - 40.0F, y + 22.0F, 40.0F, 22.0F, this.module.switchedOn(), hovered, this.pressed && hovered);
      } else {
         c.icon("chevron-right", x + w - 18.0F - 8.0F, y + 33.0F, 16.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
      }

      if (this.hasSettingsButton()) {
         float bx = x + w - 18.0F - 40.0F - 10.0F - 28.0F;
         float by = y + 19.0F;
         c.circle(bx + 14.0F, by + 14.0F, 14.0F, GfxHelper_L.withAlpha(-1, 0.04F + 0.08F * bh + 0.03F * hv));
         c.icon("sliders-horizontal", bx + 14.0F, by + 14.0F, 14.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT, Math.max(bh, hv * 0.5F)));
      }

      float textW = w - 36.0F;
      float keyW = 0.0F;
      if (this.module.key() != -1) {
         String keyLabel = dev.purxiy.ui.canvas.CanvasNone.keyName(this.module.key());
         keyW = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, keyLabel, 10.0F) + 12.0F;
         dev.purxiy.ui.canvas.CanvasNone.keyCap(c, keyLabel, x + w - 18.0F - keyW, y + 112.0F - 26.0F, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         keyW += 10.0F;
      }

      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, this.module.name(), x + 18.0F, y + 66.0F, 14.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, this.module.description(), 11.5F, textW - keyW, 0.0F),
         x + 18.0F,
         y + 86.0F,
         11.5F,
         GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, ThemeUniforms.tint(-3159830), hv * 0.5F)
      );
      c.popAlpha();
      c.pop();
   }

   private void drawRipple(dev.purxiy.gfx.GfxAlphaDepth c, float time) {
      float age = (time - this.rippleStart) * dev.purxiy.core.asset.AssetMode.TOGGLE.speed();
      if (!(age < 0.0F) && !(age > 0.7F)) {
         float p = age / 0.7F;
         float eased = 1.0F - (1.0F - p) * (1.0F - p) * (1.0F - p);
         float radius = 20.0F + eased * Math.max(this.w, 112.0F) * 1.1F;
         int color = this.module.switchedOn() ? dev.purxiy.ui.theme.ThemePalette.MAGENTA : dev.purxiy.ui.theme.ThemePalette.INDIGO;
         c.pushClip(this.x, this.y, this.w, 112.0F, 18.0F);
         c.glowCircle(this.rippleX, this.rippleY, radius * 0.5F, radius, GfxHelper_L.withAlpha(color, 0.3F * (1.0F - p) * (1.0F - p)));
         c.popClip();
      }
   }
}
