package dev.purxiy.ui.widget;

import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode2;
import net.minecraft.class_3532;

public final class WidgetAuto {
   public static final float CELL = 22.0F;
   private static final float MIN_CELL = 14.0F;
   private static final float GAP = 4.0F;
   private static final float HOTBAR_GAP = 7.0F;
   private static final float AUTO_W = 44.0F;
   private static final float AUTO_GAP = 8.0F;
   private static final float RADIUS = 6.0F;
   private static final int GOLD = -11654;
   private final NumberSetting setting;
   private final boolean auto;
   private final boolean inventory;
   private final int count;
   private final dev.purxiy.core.asset.AssetHelper_O highlightX = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O highlightY = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O highlightW = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O[] hover;
   private final float[] cellX;
   private final float[] cellY;
   private final float[] cellW;
   private float cell = 22.0F;
   private boolean first = true;

   public WidgetAuto(NumberSetting setting) {
      this.setting = setting;
      this.auto = setting.min() < 1.0;
      this.inventory = setting.slots() == NumberSetting.o.INVENTORY;
      this.count = this.inventory ? 36 : 9;
      this.hover = new dev.purxiy.core.asset.AssetHelper_O[this.count + 1];

      for (int i = 0; i < this.hover.length; i++) {
         this.hover[i] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }

      this.cellX = new float[this.count + 1];
      this.cellY = new float[this.count + 1];
      this.cellW = new float[this.count + 1];
   }

   public float fit(float room) {
      float fixed = (this.auto ? 52.0F : 0.0F) + 32.0F;
      return class_3532.method_15363((room - fixed) / 9.0F, 14.0F, 22.0F);
   }

   public float width(float cell) {
      return (this.auto ? 52.0F : 0.0F) + cell * 9.0F + 32.0F;
   }

   public float height(float cell) {
      return this.inventory ? cell * 4.0F + 8.0F + 7.0F : cell;
   }

   public void render(UiCanvas f, float right, float top, float cell, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      this.cell = cell;
      float gridLeft = right - (cell * 9.0F + 32.0F);
      float hotbarY = this.inventory ? top + cell * 3.0F + 8.0F + 7.0F : top;
      this.cellX[0] = gridLeft - 8.0F - 44.0F;
      this.cellY[0] = hotbarY;
      this.cellW[0] = 44.0F;

      for (int value = 1; value <= this.count; value++) {
         int column = value <= 9 ? value - 1 : (value - 10) % 9;
         this.cellX[value] = gridLeft + (float)column * (cell + 4.0F);
         this.cellY[value] = value <= 9 ? hotbarY : top + (float)((value - 10) / 9) * (cell + 4.0F);
         this.cellW[value] = cell;
      }

      int selected = this.selected();
      if (this.first) {
         this.highlightX.snap(this.cellX[selected]);
         this.highlightY.snap(this.cellY[selected]);
         this.highlightW.snap(this.cellW[selected]);
         this.first = false;
      }

      float hx = this.highlightX.target(this.cellX[selected]).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float hy = this.highlightY.target(this.cellY[selected]).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float hw = this.highlightW.target(this.cellW[selected]).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float[] hovered = new float[this.count + 1];

      for (int value = this.auto ? 0 : 1; value <= this.count; value++) {
         float x = this.cellX[value];
         float y = this.cellY[value];
         float w = this.cellW[value];
         boolean over = interactive && f.hover(this.hover[value], x, y, w, cell, UiCanvas.e.HAND);
         float hv = this.hover[value].target(over && value != selected ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         hovered[value] = hv;
         float r = value == 0 ? cell / 2.0F : 6.0F;
         c.roundRect(x, y, w, cell, r, GfxHelper_L.lerp(318767103, 620756991, hv));
         c.roundRectOutline(x, y, w, cell, r, 1.0F, GfxHelper_L.lerp(352321535, GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.55F), hv));
      }

      float r = selected == 0 ? cell / 2.0F : 6.0F;
      c.glow(hx, hy, hw, cell, r, 12.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.3F));
      c.roundRectGradient(hx, hy, hw, cell, r, 0.0F, ThemePalette.INDIGO, ThemePalette.PURPLE);
      c.roundRectCorners(hx, hy, hw, cell, r, 721420287, 721420287, 16777215, 16777215);

      for (int value = this.auto ? 0 : 1; value <= this.count; value++) {
         float x = this.cellX[value];
         float y = this.cellY[value];
         float w = this.cellW[value];
         if (value == 0) {
            int color = selected == 0 ? ThemePalette.TEXT : GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hovered[0]);
            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Auto", x + w / 2.0F, y + cell / 2.0F, 11.5F, color, FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
         } else {
            if (value <= 9) {
               int color = value == selected ? ThemePalette.TEXT : GfxHelper_L.lerp(ThemePalette.TEXT_3, ThemePalette.TEXT_2, hovered[value]);
               c.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  Integer.toString(value),
                  x + w / 2.0F,
                  y + cell / 2.0F,
                  Math.min(10.5F, cell * 0.5F),
                  color,
                  FontMode2.CENTER,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
            }

            if (this.setting.marked(value - 1)) {
               c.circle(x + w - 4.5F, y + 4.5F, Math.min(2.2F, cell * 0.1F), -11654);
            }
         }
      }
   }

   public boolean mouseDown(float mx, float my) {
      for (int value = this.auto ? 0 : 1; value <= this.count; value++) {
         if (mx >= this.cellX[value] && mx < this.cellX[value] + this.cellW[value] && my >= this.cellY[value] && my < this.cellY[value] + this.cell) {
            if (value != this.selected()) {
               this.setting.set(Double.valueOf((double)value));
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
            }

            return true;
         }
      }

      return false;
   }

   private int selected() {
      return class_3532.method_15340(this.setting.intValue(), this.auto ? 0 : 1, this.count);
   }
}
