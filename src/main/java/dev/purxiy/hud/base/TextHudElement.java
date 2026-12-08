package dev.purxiy.hud.base;

import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontInterRegular;
import javax.annotation.Nullable;

public abstract class TextHudElement extends HudElement {
   protected static final float HEIGHT = 20.0F;
   protected static final float PAD = 7.0F;
   protected static final float ICON = 10.0F;
   protected static final float VALUE = 10.0F;
   protected static final float LABEL = 8.5F;
   private String value = "";
   @Nullable
   private String label;

   protected TextHudElement(String id, String name, String description, String icon, double x, double y) {
      super(id, name, description, icon, x, y);
   }

   protected abstract String value(HudHelper_W var1);

   protected String sample() {
      return "0";
   }

   @Nullable
   protected String label(HudHelper_W ctx) {
      return null;
   }

   protected int valueColor(HudHelper_W ctx) {
      return ThemePalette.TEXT;
   }

   protected float extraWidth(HudHelper_W ctx) {
      return 0.0F;
   }

   protected void renderExtra(dev.purxiy.gfx.GfxAlphaDepth c, HudHelper_W ctx, float x, float height) {
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected float cornerRadius() {
      return 10.0F;
   }

   @Override
   protected void measure(HudHelper_W ctx, float[] out) {
      this.value = ctx.live() ? this.value(ctx) : this.sample();
      this.label = this.label(ctx);
      float w = 22.0F + FontInterRegular.SEMIBOLD.width(stable(this.value), 10.0F);
      if (this.label != null) {
         w += 3.5F + FontInterRegular.MEDIUM.width(this.label, 8.5F);
      }

      float extra = this.extraWidth(ctx);
      if (extra > 0.0F) {
         w += 7.0F + extra;
      }

      out[0] = w + 7.0F;
      out[1] = 20.0F;
   }

   @Override
   protected void render(dev.purxiy.gfx.GfxAlphaDepth c, HudHelper_W ctx) {
      float w = this.contentWidth();
      this.panel(c, 0.0F, 0.0F, w, 20.0F, 10.0F);
      float cy = 10.0F;
      this.icon(c, this.icon(), 12.0F, cy, 10.0F, accent());
      float x = 22.0F;
      x += this.text(c, FontInterRegular.SEMIBOLD, this.value, x, cy, 10.0F, this.valueColor(ctx), dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      float stableW = FontInterRegular.SEMIBOLD.width(stable(this.value), 10.0F);
      x = 22.0F + stableW;
      if (this.label != null) {
         x += 3.5F;
         x += this.text(c, FontInterRegular.MEDIUM, this.label, x, cy + 0.3F, 8.5F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      }

      if (this.extraWidth(ctx) > 0.0F) {
         this.renderExtra(c, ctx, x + 7.0F, 20.0F);
      }
   }

   public static String stable(String s) {
      StringBuilder b = new StringBuilder(s.length());

      for (int i = 0; i < s.length(); i++) {
         char ch = s.charAt(i);
         b.append(Character.isDigit(ch) ? '0' : ch);
      }

      return b.toString();
   }
}
