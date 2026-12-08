package dev.purxiy.ui.widget;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode2;
import java.util.List;

public final class WidgetChevronLeft {
   private static final float HEIGHT = 30.0F;
   private static final float PAD = 3.0F;
   private static final float TEXT = 12.0F;
   private static final float ARROW = 26.0F;
   private static final float TRAVEL = 18.0F;
   private final dev.purxiy.core.setting.ModeSetting setting;
   private final dev.purxiy.core.asset.AssetHelper_O slide = dev.purxiy.core.asset.AssetHelper_O.snappy(1.0F);
   private final dev.purxiy.core.asset.AssetHelper_O dot;
   private final dev.purxiy.core.asset.AssetHelper_O hoverLeft = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O hoverRight = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final Object leftKey = new Object();
   private final Object rightKey = new Object();
   private int shown;
   private int previous = -1;
   private int direction = 1;
   private float x;
   private float y;
   private float w;

   public WidgetChevronLeft(dev.purxiy.core.setting.ModeSetting setting) {
      this.setting = setting;
      this.shown = setting.index();
      this.dot = dev.purxiy.core.asset.AssetHelper_O.snappy((float)this.shown);
   }

   public float width() {
      float widest = 0.0F;

      for (String mode : this.setting.modes()) {
         widest = Math.max(widest, dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(mode, 12.0F));
      }

      return 52.0F + widest + 30.0F;
   }

   public void render(UiCanvas f, float right, float cy) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      List<String> modes = this.setting.modes();
      this.w = this.width();
      this.x = right - this.w;
      this.y = cy - 15.0F;
      int index = this.setting.index();
      if (index != this.shown) {
         this.step(index, Math.floorMod(index - this.shown, modes.size()) <= modes.size() / 2 ? 1 : -1);
      }

      float p = this.slide.target(1.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float d = this.dot.target((float)this.shown).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      boolean left = f.hover(this.leftKey, this.x, this.y, 26.0F, 30.0F, UiCanvas.e.HAND);
      boolean rest = !left && f.hover(this.rightKey, this.x + 26.0F, this.y, this.w - 26.0F, 30.0F, UiCanvas.e.HAND);
      float hl = this.hoverLeft.target(left ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float hr = this.hoverRight.target(rest ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      c.roundRect(this.x, this.y, this.w, 30.0F, 15.0F, 318767103);
      c.roundRectOutline(this.x, this.y, this.w, 30.0F, 15.0F, 1.0F, 352321535);
      c.circle(this.x + 13.0F + 3.0F, cy, 10.0F, GfxHelper_L.withAlpha(-1, 0.07F * hl));
      c.circle(this.x + this.w - 13.0F - 3.0F, cy, 10.0F, GfxHelper_L.withAlpha(-1, 0.07F * hr));
      c.icon("chevron-left", this.x + 13.0F + 3.0F, cy, 14.0F, GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hl));
      c.icon("chevron-right", this.x + this.w - 13.0F - 3.0F, cy, 14.0F, GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hr));
      float px = this.x + 26.0F + 3.0F;
      float pw = this.w - 58.0F;
      float ph = 24.0F;
      float py = this.y + 3.0F;
      c.glow(px, py, pw, ph, ph / 2.0F, 12.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.3F));
      c.roundRectGradient(px, py, pw, ph, ph / 2.0F, 0.0F, ThemePalette.INDIGO, ThemePalette.PURPLE);
      c.roundRectCorners(px, py, pw, ph, ph / 2.0F, 721420287, 721420287, 16777215, 16777215);
      c.pushClip(px, py, pw, ph, ph / 2.0F);
      float mid = px + pw / 2.0F;
      float ty = cy - 1.5F;
      if (this.previous >= 0 && p < 1.0F) {
         c.pushAlpha(1.0F - Math.max(0.0F, p));
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM, modes.get(this.previous), mid - (float)this.direction * 18.0F * p, ty, 12.0F, ThemePalette.TEXT, FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         c.popAlpha();
      }

      c.pushAlpha(Math.min(1.0F, Math.max(0.0F, p)));
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM, modes.get(this.shown), mid + (float)this.direction * 18.0F * (1.0F - p), ty, 12.0F, ThemePalette.TEXT, FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      c.popAlpha();
      c.popClip();
      float spacing = 4.5F;
      float dy = py + ph - 4.5F;
      float dx = mid - (float)(modes.size() - 1) * spacing / 2.0F;

      for (int i = 0; i < modes.size(); i++) {
         c.circle(dx + (float)i * spacing, dy, 0.9F, 1509949439);
      }

      c.roundRect(dx + d * spacing - 2.6F, dy - 0.9F, 5.2F, 1.8F, 0.9F, -1);
   }

   public boolean mouseDown(float mx, float my) {
      if (!(mx < this.x) && !(mx > this.x + this.w) && !(my < this.y) && !(my > this.y + 30.0F)) {
         int direction = mx < this.x + 26.0F + 3.0F ? -1 : 1;
         this.setting.select(this.setting.index() + direction);
         this.step(this.setting.index(), direction);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
         return true;
      } else {
         return false;
      }
   }

   private void step(int index, int direction) {
      this.previous = this.shown;
      this.shown = index;
      this.direction = direction;
      this.slide.snap(0.0F).target(1.0F);
   }
}
