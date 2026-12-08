package dev.purxiy.features.cape;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import java.util.Locale;
import net.minecraft.class_8685;
import javax.annotation.Nullable;

public final class CapeWardrobe {
   private static final int S;
   private static final float Q = 36.0F;
   private static final float q = 220.0F;
   private static final float f = 12.0F;
   private static final float V = 80.0F;
   private static final float X = 8.0F;
   private static final float B = 34.0F;
   private static final int t;
   private static final int w;
   public static final float x;
   private static final float g = 3.5615928F;
   private final CapeModule m;
   private final AssetHelper_O[] E = new AssetHelper_O[CapeDesign.values().length + 1];
   private final CapePipeline.Inner_k s = new CapePipeline.Inner_k();
   private float N;
   private float A;
   private float M;
   private float W;
   private boolean Y;
   private boolean z;
   private float j = 3.5615928F;
   private float n;
   private float G;
   private float c;
   @Nullable
   private CapeDesign o;
   private static final String[] a;
   private static final String[] b;
   private static final long[] d;
   private static final Integer[] e;

   public CapeWardrobe(CapeModule var1) {
      this.m = var1;

      for (int var2 = 0; var2 < this.E.length; var2++) {
         this.E[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 53507037854572L;
      long var8 = var6 ^ 39274924540320L;
      this.N = var2;
      this.A = var3;
      this.M = var4;
      this.Y = var5 && !var1.masked();
      float var10 = Math.min(var1.dt, 0.1F);
      this.W += var10;
      GfxAlphaDepth var11 = var1.canvas;
      CapeDesign[] var12 = CapeDesign.values();
      CapeDesign var13 = this.m.selected();
      CapeDesign var14 = this.o != null ? this.o : var13;
      dev.purxiy.features.cape.CapePipeline2.preview(this.o);
      int var10002 = -335277060 - -18902;
      var11.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var10002 = var12.length;
      var11.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, var10002 + " capes", var2 + var4, var3 + 12.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.TOP);
      this.F(var8, var1, var11, var2, var3 + 36.0F, var4, var14, var10);
      float var15 = (var4 - 16.0F) / 3.0F;
      float var16 = var3 + 36.0F + 220.0F + 12.0F;
      GpuTextureView var17 = dev.purxiy.features.cape.CapePipeline2.swatches();
      CapeDesign var18 = null;

      for (int var19 = 0; var19 < var12.length; var19++) {
         CapeDesign var20 = var12[var19];
         float var21 = var2 + (float)(var19 % 3) * (var15 + 8.0F);
         float var22 = var16 + (float)(var19 / 3) * 88.0F;
         boolean var23 = this.Y && var1.hover(this.E[var19], var21, var22, var15, 80.0F, UiCanvas.e.HAND);
         float var24 = this.E[var19].target(var23 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         if (var23) {
            var18 = var20;
         }

         boolean var25 = var20 == var13;
         var11.roundRect(
            var21, var22, var15, 80.0F, 10.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031), dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), (var25 ? 0.1F : 0.025F) + var24 * 0.04F)
         );
         var11.roundRectOutline(
            var21, var22, var15, 80.0F, 10.0F, var25 ? 1.3F : 1.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var25 ? 0.72F : 0.12F + var24 * 0.2F)
         );
         float var26 = 40.0F;
         float var27 = 64.0F;
         float var28 = var24 * 1.5F;
         float var29 = var21 + 8.0F;
         float var30 = var22 + (80.0F - var27) / 2.0F - var28;
         var11.glowCircle(
            var29 + var26 / 2.0F, var30 + var27 / 2.0F, var26 * 0.4F, var26 * 0.9F, GfxHelper_L.withAlpha(var20.o, 0.1F + 0.14F * var24 + (var25 ? 0.08F : 0.0F))
         );
         if (var17 != null) {
            float var31 = (float)var19 / (float)var12.length;
            float var32 = (float)(var19 + 1) / (float)var12.length;
            var11.image(var17, dev.purxiy.features.cape.CapePipeline2.swatchSampler(), false, var29, var30, var26, var27, var31, 0.0F, var32, 1.0F, 4.0F, -1);
         } else {
            var11.roundRectGradient(var29, var30, var26, var27, 4.0F, 90.0F, GfxHelper_L.lerp(var20.o, -16777216, 0.35F), GfxHelper_L.lerp(var20.o, -16777216, 0.75F));
         }

         var11.roundRectOutline(var29, var30, var26, var27, 4.0F, 1.0F, GfxHelper_L.withAlpha(-1, 0.08F + 0.1F * var24));
         float var34 = var29 + var26 + 11.0F;
         float var35 = var21 + var15 - var34 - (float)(var25 ? 22 : 8);
         var11.textEllipsized(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            var20.E,
            var34,
            var22 + 40.0F - 8.0F,
            12.0F,
            var35,
            var25 ? dev.purxiy.ui.theme.ThemePalette.TEXT : GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var24),
            FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         var11.textEllipsized(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            var20.g.toUpperCase(Locale.ROOT),
            var34,
            var22 + 40.0F + 9.0F,
            7.4F,
            var21 + var15 - var34 - 8.0F,
            GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, var20.o, 0.35F + 0.4F * Math.max(var24, var25 ? 1.0F : 0.0F)),
            FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         if (var25) {
            var11.circle(var21 + var15 - 14.0F, var22 + 14.0F, 5.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
            var10002 = 335277060 - 20486;
            var11.icon("check", var21 + var15 - 14.0F, var22 + 14.0F, 8.0F, dev.purxiy.ui.theme.ThemePalette.BG_1);
         }
      }

      this.o = var18;
      float var33 = var3 + x - 17.0F;
      var11.circle(var2 + 3.0F, var33, 2.5F, var14.o);
      var11.textEllipsized(dev.purxiy.gfx.font.FontInterRegular.REGULAR, var14.L, var2 + 14.0F, var33, 10.5F, var4 - 14.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private void F(long var1, UiCanvas var3, GfxAlphaDepth var4, float var5, float var6, float var7, CapeDesign var8, float var9) {
      dev.purxiy.gfx.font.FontResource var49 = null;
      boolean var40 = false;
      AssetHelper_O var41 = null;
      float var46 = 0.0F;
      boolean var42 = false;
      GfxAlphaDepth var43 = null;
      String var53 = null;
      int var10 = (int)((var1 ^ 47107182335922L) >>> 48);
      long var11 = (var1 ^ 47107182335922L) << 16 >>> 16;
      long var10001 = var1 ^ 78919581144613L;
      int var13 = (int)((var1 ^ 78919581144613L) >>> 32);
      int var14 = (int)((var1 ^ 78919581144613L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      int var10007 = 4813;
      long var10008 = 7302019112410040404L ^ var1;
      var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(-14870991);
      short var76 = 487;
      long var10009 = 4006034939533319030L ^ var1;
      var4.roundRectGradient(var5, var6, var7, 220.0F, 12.0F, 90.0F, var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(-16053995));
      short var72 = 12724;
      var10008 = 4273362235614948130L ^ var1;
      var4.roundRectOutline(var5, var6, var7, 220.0F, 12.0F, 1.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(633708021));
      var4.pushClip(var5 + 1.0F, var6 + 1.0F, var7 - 2.0F, 218.0F, 11.0F);
      boolean var16 = false;
      float var17 = var5 + var7 / 2.0F;
      float var18 = 193.6F;
      float var19 = var18 / 32.5F;
      float var20 = 18.0F;
      float var21 = var6 + 220.0F - var20;
      float var22 = 0.85F + 0.15F * (float)Math.sin((double)(this.W * 0.9F));
      var4.glowCircle(var17, var21 - var18 * 0.5F, var18 * 0.24F, var18 * 0.62F, GfxHelper_L.withAlpha(var8.o, 0.16F * var22));
      int var23 = 0;

      float var10000;
      while (true) {
         short var44 = 22146;
         long var10002 = 5316898114599750679L ^ var1;
         if (var23 < 14) {
            var10000 = var5;
            if (var16) {
               break;
            }

            float var24 = var5 + 14.0F + H(var23 * 3, var13, (short)var14, (short)var15) * (var7 - 28.0F);
            float var25 = var6 + 8.0F + H(var23 * 3 + 1, var13, (short)var14, (short)var15) * 165.0F;
            float var26 = 0.5F + 0.5F * (float)Math.sin((double)(this.W * (0.7F + H(var23 * 3 + 2, var13, (short)var14, (short)var15)) + (float)var23));
            short var10006 = 7290;
            long var73 = 117171719733069541L ^ var1;
            var4.circle(var24, var25, 0.6F + H(var23 * 7, var13, (short)var14, (short)var15) * 0.7F, GfxHelper_L.withAlpha(-1, 0.08F + 0.25F * var26));
            var23++;
            if (!var16) {
               continue;
            }
         }

         var10000 = Math.min(var7 * 0.3F, var18 * 0.42F);
         break;
      }

      float var31 = var10000;
      var4.push();
      var4.translate(var17, var21);
      var4.scale(1.0F, 0.24F);
      float var10003 = var31 * 0.55F;
      float var10004 = var31 * 0.5F;
      int var10005 = 22812;
      long var66 = 2918437294397621127L ^ var1;
      var4.softCircle(0.0F, 0.0F, var10003, var10004, -1341979384);
      var10005 = (short)25486;
      var66 = 2602006770733136153L ^ var1;
      var4.ring(0.0F, 0.0F, var31, 0.8F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.22F));
      float var32 = ((float)Math.toDegrees((double)(-this.j)) * 1.0F % 360.0F + 360.0F) % 360.0F;
      var4.arc(0.0F, 0.0F, var31, 1.3F, var32, 60.0F, GfxHelper_L.withAlpha(var8.o, 0.7F));
      var4.pop();
      this.c = Math.max(0.0F, this.c - var9);
      float var33 = this.j;
      CapeWardrobe var37 = this;
      if (!var16) {
         if (!this.z) {
            float var34;
            label106: {
               var34 = 3.5615928F + 0.38F * (float)Math.sin((double)(this.W * 0.32F));
               var10000 = this.c;
               if (!var16) {
                  if (this.c > 0.0F) {
                     var10000 = 0.0F;
                     break label106;
                  }

                  var10000 = 1.0F;
               }

               var10000 -= (float)Math.exp((double)(-var9 * 1.6F));
            }

            float var27 = var10000;
            this.j = this.j + j((char)var10, var34 - this.j, var11) * var27;
         }

         var37 = this;
      }

      float var50 = var9;
      if (!var16) {
         var50 = var9 > 0.0F ? (this.j - var33) / var9 : 0.0F;
      }

      class_8685 var36;
      label97: {
         label123: {
            var37.n = var37.n + (var50 - this.n) * Math.min(1.0F, var9 * 6.0F);
            this.s.d = this.j;
            this.s.q = this.W;
            this.s.Y = 0.18F * (float)Math.sin((double)(this.W * 0.45F));
            this.s.y = 0.05F;
            float var35 = 3.5F * (float)Math.sin((double)(this.W * 1.15F)) + 1.5F * (float)Math.sin((double)(this.W * 2.6F + 1.0F));
            this.s.G = 9.0F + var35 + Math.min(28.0F, Math.abs(this.n) * 9.0F);
            var36 = dev.purxiy.loader.fabric.bridge.MixinListener_P.skin();
            var40 = this.Y;
            if (!var16) {
               if (!this.Y) {
                  break label123;
               }

               var40 = var3.hover(this.E[this.E.length - 1], var5, var6, var7, 220.0F, UiCanvas.e.HAND);
            }

            if (var16) {
               break label97;
            }

            if (var40) {
               var40 = true;
               break label97;
            }
         }

         var40 = false;
      }

      label86: {
         label85: {
            boolean var28 = var40;
            var41 = this.E[this.E.length - 1];
            boolean var45 = var28;
            if (!var16) {
               if (var28) {
                  break label85;
               }

               var45 = this.z;
            }

            if (!var45) {
               var46 = 0.0F;
               break label86;
            }
         }

         var46 = 1.0F;
      }

      float var29;
      label77: {
         var29 = var41.target(var46).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var3.dt));
         if (var36 != null) {
            var42 = dev.purxiy.features.cape.CapePipeline.draw(
               var4, dev.purxiy.features.cape.CapePipeline2.wear(var36), this.s, var5, var6, var7, 220.0F, var19, var20, 1.0F, var29 * 0.6F, this.W
            );
            if (var16) {
               break label77;
            }

            if (var42) {
               var42 = true;
               break label77;
            }
         }

         var42 = false;
      }

      label70: {
         boolean var30 = var42;
         if (!var16) {
            if (!var30) {
               float var47 = var17 - 4.0F * var19;
               var50 = var21 - 32.0F * var19;
               var10003 = 8.0F * var19;
               var10004 = 8.0F * var19;
               short var68 = 29077;
               long var74 = 5990896942941055753L ^ var1;
               var4.roundRect(var47, var50, var10003, var10004, 3.0F, 587202559);
               float var48 = var17 - 4.0F * var19;
               var50 = var21 - 24.0F * var19;
               var10003 = 8.0F * var19;
               var10004 = 24.0F * var19;
               short var69 = 20994;
               long var75 = 6844331352638130330L ^ var1;
               var4.roundRect(var48, var50, var10003, var10004, 3.0F, 385875967);
            }

            var43 = var4;
            var49 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
            int var57 = -1947700200 - -((char)-6056);
            int var61 = 1947569130 + (char)-2832;
            var10005 = (int)var1;
            var53 = String.format(Locale.ROOT, "%02d / %s", var8.ordinal() + 1, I18n.tr(var8.E).toUpperCase(Locale.ROOT));
            if (var16) {
               break label70;
            }

            var4.text(var49, var53, var5 + 14.0F, var6 + 17.0F, 8.6F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.TOP, 0.06F);
         }

         var43 = var4;
         var49 = dev.purxiy.gfx.font.FontInterRegular.REGULAR;
         if (this.z) {
            int var54 = -1947700200 - -((char)-6050);
            int var58 = 1947569130 + (char)-271;
            int var62 = (int)var1;
            var53 = "Every angle";
         } else {
            var53 = a(-1947700200 - -((char)-6053), 1947569130 + (char)-2762, (int)var1);
         }
      }

      var10004 = var6 + 220.0F - 9.0F;
      float var78;
      int var70 = (var78 = var29 - 0.5F) == 0.0F ? 0 : (var78 < 0.0F ? -1 : 1);
      if (!var16) {
         var70 = var70 > 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
      }

      var43.text(var49, var53, var17, var10004, 9.0F, var70, FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var4.popClip();
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.Y && var3 == 0 && !(var1 < this.N) && !(var1 >= this.N + this.M)) {
         float var6 = var2 - this.A;
         if (var6 >= 36.0F && var6 < 256.0F) {
            this.z = true;
            this.G = var1;
            return true;
         } else {
            float var7 = 268.0F;
            float var8 = (this.M - 16.0F) / 3.0F;
            int var9 = (int)((var1 - this.N) / (var8 + 8.0F));
            int var10 = (int)((var6 - var7) / 88.0F);
            if (!(var6 < var7)
               && var9 < 3
               && var10 < w
               && !(var1 - this.N - (float)var9 * (var8 + 8.0F) > var8)
               && !(var6 - var7 - (float)var10 * 88.0F > 80.0F)) {
               int var11 = var10 * 3 + var9;
               CapeDesign[] var12 = CapeDesign.values();
               if (var11 >= var12.length) {
                  return false;
               } else {
                  if (this.m.selected() != var12[var11]) {
                     this.m.h.set(var12[var11].E);
                  }

                  dev.purxiy.loader.fabric.FabricListener_W.play("SELECT");
                  return true;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.z) {
         this.j = this.j + (var1 - this.G) * 0.012F;
         this.G = var1;
         this.c = 4.0F;
      }
   }

   public void mouseUp() {
      this.z = false;
   }

   private static float j(char var0, float var1, long var2) {
      float var10000;
      float var10001;
      label33: {
         float var7 = (float) (Math.PI * 2);
         boolean var6 = false;
         var10000 = var1;
         if (!var6) {
            var10001 = var7;
            if (var0 < 0) {
               break label33;
            }

            var1 %= var7;
            if ((double)var1 > Math.PI) {
               var10000 = var1;
               var10001 = var7;
               break label33;
            }

            var10000 = var1;
         }

         if (!var6) {
            var10000 = (double)var10000 < -Math.PI ? var1 + var7 : var1;
         }

         return var10000;
      }

      var10000 -= var10001;
      return var10000;
   }

   private static float H(int var0, int var1, short var2, short var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      int var6 = var0 * a(31569, 5041636873639639018L ^ var4);
      var6 ^= var6 >>> a(8380, 7684057371794664451L ^ var4);
      var6 *= a(23172, 687525359929202227L ^ var4);
      var6 ^= var6 >>> a(31159, 7928217057656059151L ^ var4);
      return (float)(var6 & a(5913, 5868655509752372140L ^ var4)) / 65535.0F;
   }
   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "ò*(dE¿ \u0012\u0006È2\u0081\b\nwU½Éü$G\u0006R\u0002ä\u00927'\tÜ\u001aók\u0007f§\u001cG\u0006ÄR\u0006OÅ(";
      int var12 = "ò*(dE¿ \u0012\u0006È2\u0081\b\nwU½Éü$G\u0006R\u0002ä\u00927'\tÜ\u001aók\u0007f§\u001cG\u0006ÄR\u0006OÅ(".length();
      char var9 = '\f';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var37;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var14 = 0;
               var37 = var23;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var23;
                  var10004 = var14;
               } else {
                  var37 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var47 = var23;
                  var10004 = var14;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var14 % 7) {
                     case 0 -> 95;
                     case 1 -> 32;
                     case 2 -> 48;
                     case 3 -> 126;
                     case 4 -> 43;
                     case 5 -> 3;
                     default -> 38;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var37;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var47 = var37;
                     var10004 = var14;
                  }
               }
            }

            String var54 = new String(var37).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var54;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[7];
                     long var0 = 9426905036371L;
                     long[] var6 = new long[16];
                     int var3 = 0;
                     String var4 = ">Ö\u0091eèì\u0000\u0086\u0004¬VÖ\u0083ü$.\u0012\u0096çÝlOºq¯ri«låúH\u00042º<,á^üï\u0005¹wù1>é\u0085´§b28.ô\ts%äv`0ä0h\u0087nÁ\u0014/¹2ÛÛbÀCØiÔ\"\u009c4G,Ê}üY¶ä2ÅÆ}oóg\u0085¾\bÒúU\\³»\u008aªûú";
                     int var5 = ">Ö\u0091eèì\u0000\u0086\u0004¬VÖ\u0083ü$.\u0012\u0096çÝlOºq¯ri«låúH\u00042º<,á^üï\u0005¹wù1>é\u0085´§b28.ô\ts%äv`0ä0h\u0087nÁ\u0014/¹2ÛÛbÀCØiÔ\"\u009c4G,Ê}üY¶ä2ÅÆ}oóg\u0085¾\bÒúU\\³»\u008aªûú"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var30 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var30 = var3++;
                        long var43 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var58 = var43 ^ var0;
                           switch (var55) {
                              case 0:
                                 var19[var30] = var58;
                                 if (var2 >= var5) {
                                    d = var6;
                                    e = new Integer[16];
                                    short var20 = 30479;
                                    S = -4222985;
                                    short var21 = 29222;
                                    t = 3;
                                    w = (CapeDesign.values().length + 3 - 1) / 3;
                                    x = 268.0F + (float)w * 80.0F + (float)(w - 1) * 8.0F + 34.0F;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var58;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "¬p%²¬\u0094\n\u00104\u000b8pñVö¶";
                                 var5 = "¬p%²¬\u0094\n\u00104\u000b8pñVö¶".length();
                                 var2 = 0;
                           }

                           int var32 = var2;
                           var2 += 8;
                           var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var30 = var3++;
                           var43 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var54;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "'À·¨kÅ\u0019Íí\u00ad)\u0005Â\u0084éì²";
                  var12 = "'À·¨kÅ\u0019Íí\u00ad)\u0005Â\u0084éì²".length();
                  var9 = 11;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -22849) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 238;
            case 1 -> 102;
            case 2 -> 197;
            case 3 -> 176;
            case 4 -> 39;
            case 5 -> 8;
            case 6 -> 254;
            case 7 -> 133;
            case 8 -> 118;
            case 9 -> 116;
            case 10 -> 83;
            case 11 -> 214;
            case 12 -> 4;
            case 13 -> 215;
            case 14 -> 196;
            case 15 -> 105;
            case 16 -> 55;
            case 17 -> 51;
            case 18 -> 110;
            case 19 -> 235;
            case 20 -> 217;
            case 21 -> 28;
            case 22 -> 244;
            case 23 -> 103;
            case 24 -> 78;
            case 25 -> 64;
            case 26 -> 219;
            case 27 -> 24;
            case 28 -> 210;
            case 29 -> 68;
            case 30 -> 207;
            case 31 -> 206;
            case 32 -> 172;
            case 33 -> 131;
            case 34 -> 195;
            case 35 -> 10;
            case 36 -> 125;
            case 37 -> 36;
            case 38 -> 124;
            case 39 -> 113;
            case 40 -> 192;
            case 41 -> 21;
            case 42 -> 173;
            case 43 -> 169;
            case 44 -> 201;
            case 45 -> 33;
            case 46 -> 7;
            case 47 -> 56;
            case 48 -> 119;
            case 49 -> 216;
            case 50 -> 71;
            case 51 -> 126;
            case 52 -> 203;
            case 53 -> 185;
            case 54 -> 136;
            case 55 -> 188;
            case 56 -> 222;
            case 57 -> 49;
            case 58 -> 175;
            case 59 -> 177;
            case 60 -> 77;
            case 61 -> 234;
            case 62 -> 221;
            case 63 -> 183;
            case 64 -> 90;
            case 65 -> 132;
            case 66 -> 200;
            case 67 -> 43;
            case 68 -> 163;
            case 69 -> 32;
            case 70 -> 62;
            case 71 -> 143;
            case 72 -> 14;
            case 73 -> 154;
            case 74 -> 70;
            case 75 -> 194;
            case 76 -> 153;
            case 77 -> 224;
            case 78 -> 96;
            case 79 -> 117;
            case 80 -> 100;
            case 81 -> 46;
            case 82 -> 87;
            case 83 -> 127;
            case 84 -> 159;
            case 85 -> 9;
            case 86 -> 180;
            case 87 -> 6;
            case 88 -> 226;
            case 89 -> 18;
            case 90 -> 144;
            case 91 -> 44;
            case 92 -> 101;
            case 93 -> 23;
            case 94 -> 243;
            case 95 -> 58;
            case 96 -> 230;
            case 97 -> 66;
            case 98 -> 81;
            case 99 -> 146;
            case 100 -> 86;
            case 101 -> 167;
            case 102 -> 251;
            case 103 -> 20;
            case 104 -> 190;
            case 105 -> 199;
            case 106 -> 54;
            case 107 -> 93;
            case 108 -> 89;
            case 109 -> 205;
            case 110 -> 247;
            case 111 -> 191;
            case 112 -> 41;
            case 113 -> 246;
            case 114 -> 134;
            case 115 -> 198;
            case 116 -> 1;
            case 117 -> 12;
            case 118 -> 22;
            case 119 -> 182;
            case 120 -> 218;
            case 121 -> 17;
            case 122 -> 73;
            case 123 -> 72;
            case 124 -> 233;
            case 125 -> 237;
            case 126 -> 129;
            case 127 -> 84;
            case 128 -> 26;
            case 129 -> 91;
            case 130 -> 137;
            case 131 -> 112;
            case 132 -> 107;
            case 133 -> 60;
            case 134 -> 213;
            case 135 -> 178;
            case 136 -> 165;
            case 137 -> 50;
            case 138 -> 29;
            case 139 -> 139;
            case 140 -> 128;
            case 141 -> 231;
            case 142 -> 67;
            case 143 -> 98;
            case 144 -> 65;
            case 145 -> 156;
            case 146 -> 184;
            case 147 -> 150;
            case 148 -> 241;
            case 149 -> 208;
            case 150 -> 155;
            case 151 -> 212;
            case 152 -> 115;
            case 153 -> 158;
            case 154 -> 220;
            case 155 -> 202;
            case 156 -> 160;
            case 157 -> 148;
            case 158 -> 227;
            case 159 -> 242;
            case 160 -> 130;
            case 161 -> 204;
            case 162 -> 16;
            case 163 -> 123;
            case 164 -> 189;
            case 165 -> 106;
            case 166 -> 75;
            case 167 -> 239;
            case 168 -> 157;
            case 169 -> 111;
            case 170 -> 121;
            case 171 -> 170;
            case 172 -> 142;
            case 173 -> 3;
            case 174 -> 193;
            case 175 -> 13;
            case 176 -> 122;
            case 177 -> 30;
            case 178 -> 57;
            case 179 -> 181;
            case 180 -> 225;
            case 181 -> 211;
            case 182 -> 223;
            case 183 -> 135;
            case 184 -> 179;
            case 185 -> 187;
            case 186 -> 19;
            case 187 -> 145;
            case 188 -> 92;
            case 189 -> 236;
            case 190 -> 5;
            case 191 -> 48;
            case 192 -> 162;
            case 193 -> 171;
            case 194 -> 59;
            case 195 -> 45;
            case 196 -> 255;
            case 197 -> 120;
            case 198 -> 53;
            case 199 -> 61;
            case 200 -> 35;
            case 201 -> 240;
            case 202 -> 141;
            case 203 -> 74;
            case 204 -> 149;
            case 205 -> 85;
            case 206 -> 104;
            case 207 -> 40;
            case 208 -> 63;
            case 209 -> 147;
            case 210 -> 2;
            case 211 -> 151;
            case 212 -> 99;
            case 213 -> 109;
            case 214 -> 15;
            case 215 -> 253;
            case 216 -> 229;
            case 217 -> 108;
            case 218 -> 249;
            case 219 -> 252;
            case 220 -> 79;
            case 221 -> 168;
            case 222 -> 95;
            case 223 -> 88;
            case 224 -> 250;
            case 225 -> 209;
            case 226 -> 97;
            case 227 -> 37;
            case 228 -> 174;
            case 229 -> 11;
            case 230 -> 76;
            case 231 -> 152;
            case 232 -> 94;
            case 233 -> 138;
            case 234 -> 228;
            case 235 -> 164;
            case 236 -> 166;
            case 237 -> 248;
            case 238 -> 47;
            case 239 -> 232;
            case 240 -> 27;
            case 241 -> 245;
            case 242 -> 186;
            case 243 -> 161;
            case 244 -> 52;
            case 245 -> 140;
            case 246 -> 42;
            case 247 -> 38;
            case 248 -> 34;
            case 249 -> 31;
            case 250 -> 69;
            case 251 -> 80;
            case 252 -> 114;
            case 253 -> 25;
            case 254 -> 82;
            default -> 0;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8281;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }
}
