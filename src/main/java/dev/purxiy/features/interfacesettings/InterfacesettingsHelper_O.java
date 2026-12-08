package dev.purxiy.features.interfacesettings;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;

final class InterfacesettingsHelper_O {
   private static final int h;
   private final float[] b = new float[150];
   private final float[] M = new float[150];
   private final float[] s = new float[150];
   private final float[] N = new float[150];
   private final InterfaceModule G;
   public static boolean J;

   InterfacesettingsHelper_O(InterfaceModule var1) {
      this.G = var1;

      for (int var2 = 0; var2 < 150; var2++) {
         this.b[var2] = b(var2 * 4);
         this.M[var2] = b(var2 * 4 + 1);
         this.s[var2] = 0.2F + 0.8F * b(var2 * 4 + 2) * b(var2 * 4 + 2);
         this.N[var2] = b(var2 * 4 + 3) * (float) (Math.PI * 2);
      }
   }

   void render(UiCanvas var1, float var2) {
      GfxAlphaDepth var3 = var1.canvas;
      float var4 = var3.width();
      float var5 = var3.height();
      InterfaceModule var6 = this.G;
      boolean var7 = dev.purxiy.core.asset.AssetMode.reduced();
      float var8 = var6.S.floatValue();
      var3.blurStrength(var6.M.enabled() ? var2 : 0.0F);
      if (var6.M.enabled()) {
         var3.glass(0.0F, 0.0F, var4, var5, 0.0F, GfxHelper_L.withAlpha(ThemeUniforms.tint(-16448498), var8), var2, 1.15F, 0.012F);
      } else {
         var3.rect(0.0F, 0.0F, var4, var5, GfxHelper_L.withAlpha(ThemeUniforms.tint(-16448498), var8 * var2));
      }

      float var9 = var1.time;
      float var10 = var7 ? 0.0F : var1.mouseX / var4 - 0.5F;
      float var11 = var7 ? 0.0F : var1.mouseY / var5 - 0.5F;
      float var12 = var7 ? 0.0F : 1.0F;
      var3.glowCircle(
         var4 * 0.16F + (float)Math.sin((double)var9 * 0.11) * 40.0F * var12 - var10 * 20.0F,
         var5 * 0.24F + (float)Math.cos((double)var9 * 0.09) * 26.0F * var12 - var11 * 12.0F,
         var5 * 0.26F,
         var5 * 0.42F,
         GfxHelper_L.withAlpha(ThemePalette.INDIGO, 0.34F * var2)
      );
      var3.glowCircle(
         var4 * 0.86F + (float)Math.cos((double)var9 * 0.08) * 46.0F * var12 - var10 * 28.0F,
         var5 * 0.84F + (float)Math.sin((double)var9 * 0.1) * 30.0F * var12 - var11 * 16.0F,
         var5 * 0.28F,
         var5 * 0.45F,
         GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.18F * var2)
      );
      var3.glowCircle(
         var4 * 0.55F + (float)Math.sin((double)var9 * 0.06) * 60.0F * var12 - var10 * 10.0F,
         var5 * 0.5F - var11 * 8.0F,
         var5 * 0.3F,
         var5 * 0.5F,
         GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.1F * var2)
      );
      if (var6.B.enabled()) {
         for (int var13 = 0; var13 < 150; var13++) {
            float var14 = this.s[var13];
            float var15 = var7 ? 0.7F : 0.5F + 0.5F * (float)Math.sin((double)(var9 * (0.5F + var14 * 1.6F) + this.N[var13]));
            float var16 = (0.08F + 0.55F * var15 * var14) * var2;
            var3.circle(
               this.b[var13] * var4 - var10 * var14 * 18.0F, this.M[var13] * var5 - var11 * var14 * 12.0F, 0.4F + var14 * 0.95F, GfxHelper_L.withAlpha(-1, var16)
            );
         }
      }

      var3.roundRectRadial(-var4 * 0.15F, -var5 * 0.15F, var4 * 1.3F, var5 * 1.3F, 0.0F, 0, GfxHelper_L.withAlpha(-16777216, 0.42F * var2));
   }

   private static float b(int var0) {
      double var1 = Math.sin((double)var0 * 12.9898 + 78.233) * 43758.5453;
      return (float)(var1 - Math.floor(var1));
   }

   static {
      long var2 = 10252103988391L;
      long var10002 = 5711895187564016689L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      h = (int)var0;
   }
}
