package dev.purxiy.ui.widget;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.ui.canvas.CanvasNone;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode2;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public final class WidgetHelper_R {
   private static final float HEIGHT = 30.0F;
   private final IntSupplier key;
   private final IntConsumer setKey;
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O listen = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O width = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private boolean listening;
   private float x;
   private float y;
   private float w;

   public WidgetHelper_R(dev.purxiy.core.module.SettingGroup module) {
      this(module::key, module::setKey);
   }

   public WidgetHelper_R(IntSupplier key, IntConsumer setKey) {
      this.key = key;
      this.setKey = setKey;
   }

   public boolean listening() {
      return this.listening;
   }

   public void render(UiCanvas f, float right, float cy) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      String label = this.listening ? "Press a key…" : dev.purxiy.ui.canvas.CanvasNone.keyName(this.key.getAsInt());
      float target = Math.max(84.0F, c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, label, 12.0F) + 30.0F);
      if (this.width.value() == 0.0F) {
         this.width.snap(target);
      }

      this.w = this.width.target(target).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      this.x = right - this.w;
      this.y = cy - 15.0F;
      boolean hovered = f.hover(this, this.x, this.y, this.w, 30.0F, UiCanvas.e.HAND);
      float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float ls = this.listen.target(this.listening ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float pulse = 0.55F + 0.45F * (float)Math.sin((double)f.time * 6.0);
      if (ls > 0.01F) {
         c.glow(this.x, this.y, this.w, 30.0F, 10.0F, 16.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.35F * ls * pulse));
      }

      c.roundRect(this.x, this.y, this.w, 30.0F, 10.0F, GfxHelper_L.lerp(GfxHelper_L.lerp(318767103, 486539263, hv), GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.22F), ls));
      c.roundRectOutline(this.x, this.y, this.w, 30.0F, 10.0F, 1.0F, GfxHelper_L.lerp(GfxHelper_L.lerp(486539263, 872415231, hv), GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.5F + 0.5F * pulse), ls));
      int color = this.listening ? ThemePalette.TEXT : (this.key.getAsInt() == -1 ? ThemePalette.TEXT_3 : ThemePalette.TEXT);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, label, this.x + this.w / 2.0F, cy, 12.0F, color, FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   public boolean mouseDown(float mx, float my) {
      if (mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + 30.0F) {
         this.listening = !this.listening;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
         return true;
      } else {
         if (this.listening) {
            this.listening = false;
         }

         return false;
      }
   }

   public boolean keyPressed(int key) {
      if (!this.listening) {
         return false;
      } else {
         this.listening = false;
         if (key == 256) {
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
         } else if (key != 259 && key != 261) {
            this.setKey.accept(key);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.KEY_SET);
         } else {
            this.setKey.accept(-1);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         }

         return true;
      }
   }
}
