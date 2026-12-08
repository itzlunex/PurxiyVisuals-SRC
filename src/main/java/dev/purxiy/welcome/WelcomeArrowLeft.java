package dev.purxiy.welcome;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import javax.annotation.Nullable;

final class WelcomeArrowLeft {
   private static final float SIZE = 13.0F;
   private final dev.purxiy.core.asset.AssetHelper_O hover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O enabled = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
   private float x;
   private float y;
   private float w;
   private float h;
   private boolean active;
   private long drawn = -1L;

   static float width(GfxAlphaDepth c, String label, @Nullable String lead, @Nullable String trail, float height) {
      if (label.isEmpty()) {
         return height;
      } else {
         float pad = height * 0.5F;
         return pad * 2.0F + c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, label, 13.0F) + (float)(lead != null ? 22 : 0) + (float)(trail != null ? 20 : 0);
      }
   }

   float render(
      UiCanvas f, float x, float cy, float height, String label, @Nullable String lead, @Nullable String trail, WelcomeArrowLeft.s style, boolean usable, boolean interactive
   ) {
      GfxAlphaDepth c = f.canvas;
      this.w = width(c, label, lead, trail, height);
      this.h = height;
      this.x = x;
      this.y = cy - height / 2.0F;
      this.active = interactive && usable;
      this.drawn = GfxPurxiyHUD.get().frame();
      boolean hovered = this.active && f.hover(this, this.x, this.y, this.w, this.h, UiCanvas.e.HAND);
      float hv = this.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float en = this.enabled.target(usable ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      float r = height / 2.0F;
      c.pushAlpha(0.4F + 0.6F * en);
      switch (style) {
         case PRIMARY:
            c.glow(this.x, this.y, this.w, this.h, r, 18.0F + 6.0F * hv, GfxHelper_L.withAlpha(ThemePalette.VIOLET, (0.26F + 0.22F * hv) * en));
            c.roundRectGradient(
               this.x, this.y, this.w, this.h, r, 0.0F, GfxHelper_L.lerp(ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemeUniforms.tint(-8770571), hv), GfxHelper_L.lerp(ThemePalette.PURPLE, ThemePalette.MAGENTA, hv * 0.7F)
            );
            c.roundRectCorners(this.x, this.y, this.w, this.h, r, 872415231, 654311423, 16777215, 16777215);
            c.roundRectOutline(this.x, this.y, this.w, this.h, r, 1.0F, 956301311);
            break;
         case ACCENT:
            if (hv > 0.01F) {
               c.glow(this.x, this.y, this.w, this.h, r, 16.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.22F * hv));
            }

            c.roundRectGradient(
               this.x,
               this.y,
               this.w,
               this.h,
               r,
               0.0F,
               GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(707468114), dev.purxiy.ui.theme.ThemeUniforms.tint(1077157994), hv),
               GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(572133424), dev.purxiy.ui.theme.ThemeUniforms.tint(874911568), hv)
            );
            c.roundRectOutlineGradient(
               this.x, this.y, this.w, this.h, r, 1.0F, 0.0F, GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.55F + 0.35F * hv), GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.35F + 0.45F * hv)
            );
            break;
         case GLASS:
            c.roundRect(this.x, this.y, this.w, this.h, r, GfxHelper_L.lerp(285212671, 486539263, hv));
            c.roundRectOutline(this.x, this.y, this.w, this.h, r, 1.0F, GfxHelper_L.lerp(486539263, 922746879, hv));
            break;
         case GHOST:
            if (hv > 0.01F) {
               c.roundRect(this.x, this.y, this.w, this.h, r, GfxHelper_L.withAlpha(-1, 0.07F * hv));
            }
      }

      int color = style == WelcomeArrowLeft.s.GHOST ? GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, hv) : ThemePalette.TEXT;
      float tx = this.x + height * 0.5F;
      if (label.isEmpty() && lead != null) {
         c.icon(lead, this.x + this.w / 2.0F, cy, 15.0F, color);
         c.popAlpha();
         return this.w;
      } else {
         if (lead != null) {
            c.icon(lead, tx + 7.0F, cy, 14.0F, color);
            tx += 22.0F;
         }

         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, label, tx, cy, 13.0F, color, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         if (trail != null) {
            float nudge = !trail.startsWith("arrow-left") && !trail.startsWith("chevron-left") ? 2.5F * hv : -2.5F * hv;
            c.icon(trail, this.x + this.w - height * 0.5F - 7.0F + nudge, cy, 14.0F, color);
         }

         c.popAlpha();
         return this.w;
      }
   }

   float hover() {
      return this.hover.value();
   }

   float width() {
      return this.w;
   }

   boolean hit(float mx, float my) {
      return this.active && this.drawn == GfxPurxiyHUD.get().frame() && mx >= this.x && mx <= this.x + this.w && my >= this.y && my <= this.y + this.h;
   }

   static enum s {
      PRIMARY,
      ACCENT,
      GLASS,
      GHOST;
   }
}
