package dev.purxiy.ui.widget;

import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.core.sound.SoundHelper_V;

public final class WidgetHelper_P {
   private static final float HIT_SLOP = 10.0F;
   private final NumberSetting setting;
   private final dev.purxiy.core.asset.AssetHelper_O knob;
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O active = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private boolean dragging;
   private float trackX;
   private float trackW;
   private float trackY;

   public WidgetHelper_P(NumberSetting setting) {
      this.setting = setting;
      this.knob = dev.purxiy.core.asset.AssetHelper_O.snappy((float)setting.normalized());
   }

   public boolean dragging() {
      return this.dragging;
   }

   public void render(UiCanvas f, float x, float cy, float w) {
      this.trackX = x;
      this.trackW = w;
      this.trackY = cy;
      boolean hovered = f.hover(this, x - 10.0F, cy - 10.0F, w + 20.0F, 20.0F, UiCanvas.e.HAND) || this.dragging;
      float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float act = this.active.target(this.dragging ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float target = (float)this.setting.normalized();
      if (this.dragging) {
         this.knob.snap(target);
      } else {
         this.knob.target(target).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      }

      float k = Math.max(0.0F, Math.min(1.0F, this.knob.value()));
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      float th = 6.0F;
      c.roundRect(x, cy - th / 2.0F, w, th, th / 2.0F, GfxHelper_L.lerp(452984831, 620756991, hv));
      float kx = x + w * k;
      float zero = this.setting.min() < 0.0 && this.setting.max() > 0.0 ? (float)(-this.setting.min() / (this.setting.max() - this.setting.min())) : 0.0F;
      float from = x + w * zero;
      float fillX = Math.min(from, kx);
      float fillW = Math.max(th, Math.abs(kx - from) + (zero > 0.0F ? th / 2.0F : 0.0F));
      if (zero > 0.0F) {
         fillX = Math.max(x, Math.min(fillX, x + w - fillW));
         c.rect(from - 0.75F, cy - th / 2.0F - 4.0F, 1.5F, th + 8.0F, GfxHelper_L.withAlpha(-1, 0.22F + 0.18F * hv));
      }

      if (act > 0.01F) {
         c.glow(fillX, cy - th / 2.0F, fillW, th, th / 2.0F, 12.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.45F * act));
      }

      c.roundRectGradient(fillX, cy - th / 2.0F, fillW, th, th / 2.0F, 0.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
      float r = 7.5F + hv * 1.5F + act * 1.5F;
      if (act > 0.01F) {
         c.glowCircle(kx, cy, r, 16.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.35F * act));
      }

      c.shadow(kx - r, cy - r, r * 2.0F, r * 2.0F, r, 8.0F, 0.0F, 0.0F, 2.0F, 1879048192);
      c.circle(kx, cy, r, -1);
      c.circle(kx, cy, r * 0.32F * act, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, act));
   }

   public boolean mouseDown(float mx, float my) {
      if (mx >= this.trackX - 10.0F && mx <= this.trackX + this.trackW + 10.0F && Math.abs(my - this.trackY) <= 10.0F) {
         this.dragging = true;
         this.apply(mx, false);
         return true;
      } else {
         return false;
      }
   }

   public void mouseDrag(float mx) {
      if (this.dragging) {
         this.apply(mx, true);
      }
   }

   public void mouseUp() {
      this.dragging = false;
   }

   private void apply(float mx, boolean drag) {
      double before = this.setting.get();
      this.setting.setNormalized((double)((mx - this.trackX) / this.trackW));
      if (this.setting.get() != before) {
         float pitch = 0.85F + 0.45F * (float)this.setting.normalized();
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SLIDER_TICK, pitch, drag ? 1.0F : 0.8F);
      }
   }
}
