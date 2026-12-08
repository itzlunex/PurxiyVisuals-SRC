package dev.purxiy.features.spotify;

import java.util.Iterator;
import java.util.List;
import net.minecraft.class_156;
import net.minecraft.class_156.class_158;
import javax.annotation.Nullable;

public final class SpotifyChooseALayout {
   public static final float D = 348.0F;
   private static final String[] K;
   private static final float X = 60.0F;
   private static final float A = 54.0F;
   private static final float m = 156.0F;
   private static final float I = 184.0F;
   private final SpotifyModule G;
   private final SpotifyPause B = new SpotifyPause();
   private final SpotifyPause.Inner_d a = new SpotifyPause.Inner_d();
   private final SpotifyISO885913 l = new SpotifyISO885913();
   private final SpotifyISO885913.Inner_h z = new SpotifyISO885913.Inner_h();
   private final SpotifyISO885913 Z = new SpotifyISO885913();
   private final SpotifyISO885913.Inner_h R = new SpotifyISO885913.Inner_h();
   private final SpotifyInstrumental<SpotifyChooseALayout.Inner_i> F = new SpotifyInstrumental<>();
   private final SpotifyHelper_GY<SpotifyChooseALayout.Inner_i> e = new SpotifyHelper_GY<>();
   private final SpotifyChooseALayout.Inner_r j = new SpotifyChooseALayout.Inner_r();
   private boolean v;
   private final SpotifyISO88591.Inner_o x = new SpotifyISO88591.Inner_o();
   private final SpotifyChooseALayout.Inner_y k = new SpotifyChooseALayout.Inner_y();
   private float b;
   private boolean J;
   private final dev.purxiy.core.asset.AssetHelper_O[] V;
   private final dev.purxiy.core.asset.AssetHelper_O S;
   private final Object[] C;
   private float s;
   private float q;
   private float E;
   private float Y;
   private float r;
   private boolean n;
   private boolean W;
   @Nullable
   private SpotifyHelper_A P;
   private final float[] Q;
   private float p;
   private static final float f = 0.42F;
   private static final float y = 1.6F;
   private static final float T = 0.3F;
   private static final float t = 12.0F;
   private static final float o = 0.3F;
   private static final float h = 0.12F;
   private static final String[] c;
   private static final String[] d;
   private static final long[] g;
   private static final Integer[] i;

   public SpotifyChooseALayout(SpotifyModule var1) {
      this.V = new dev.purxiy.core.asset.AssetHelper_O[K.length];
      this.S = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.C = new Object[K.length + 2];
      this.Q = new float[4];
      this.p = 1.0F;
      this.G = var1;

      for (int var2 = 0; var2 < this.V.length; var2++) {
         this.V[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }

      for (int var3 = 0; var3 < this.C.length; var3++) {
         this.C[var3] = new Object();
      }
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 62066059192587L;
      long var8 = var6 ^ 16620558096229L;
      long var10 = var6 ^ 104294490233986L;
      long var12 = var6 ^ 75175477735283L;
      this.s = var2;
      this.q = var3;
      this.E = var4;
      this.n = var5;
      dev.purxiy.gfx.GfxAlphaDepth var20 = var1.canvas;
      SpotifySample var21 = dev.purxiy.features.spotify.SpotifySample.get();
      var21.keepAlive(this.G.w.enabled());
      var21.frame();
      SpotifyHelper_A var22 = var21.pick(true);
      this.P = var22;
      var20.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Choose a layout", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var20.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, "Open the chat to move both parts, or to press play right there.", var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      int var23 = this.f(var12);
      float var24 = (var4 - 32.0F) / 5.0F;

      for (int var25 = 0; var25 < K.length; var25++) {
         float var26 = var2 + (float)var25 * (var24 + 8.0F);
         float var27 = var3 + 54.0F;
         boolean var28 = var5 && var1.hover(this.C[var25], var26, var27, var24, 80.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float var29 = this.V[var25].target(var28 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         boolean var30 = var25 == var23;
         if (var30) {
            var20.glow(var26, var27, var24, 60.0F, 9.0F, 16.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.3F));
         }

         var20.roundRectGradient(
            var26,
            var27,
            var24,
            60.0F,
            9.0F,
            90.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15068109), dev.purxiy.ui.theme.ThemeUniforms.tint(-14476478), var29),
            dev.purxiy.ui.theme.ThemeUniforms.tint(-16053995)
         );
         var20.roundRectOutline(
            var26,
            var27,
            var24,
            60.0F,
            9.0F,
            1.0F,
            var30 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985) : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(482713077), dev.purxiy.ui.theme.ThemeUniforms.tint(1086692853), var29)
         );
         float var14 = var30 ? 1.0F : 0.55F + 0.3F * var29;
         float var15 = 60.0F;
         this.P(var20, var8, var25, var26, var27, var24, var15, var14);
         var20.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            K[var25],
            var26 + var24 / 2.0F,
            var27 + 60.0F + 11.0F,
            10.5F,
            var30 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var29),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      this.P(var1, var20, var22, var2, var3 + 156.0F, var4, var10, 184.0F);
   }

   private void P(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, int var4, float var5, float var6, float var7, float var8, float var9) {
      long var10;
      long var12;
      boolean var21;
      int var22;
      int var23;
      byte var24;
      int var10000;
      var10 = var2 ^ 27245136674859L;
      var12 = var2 ^ 134610858196209L;
      var22 = dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.9F * var9);
      var23 = dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.38F * var9);
      var24 = ((this.G.E.is("In the world")) ? (byte)1 : (byte)0);
      var21 = false;
      var10000 = var4;
      label148:
      if (!var21) {
         if (var4 != 0) {
            var10000 = var4;
            if (var21) {
               break label148;
            }

            if (var4 != 3) {
               var10000 = 0;
               break label148;
            }
         }

         var10000 = 1;
      }

      int var25 = var10000;
      var10000 = var4;
      if (!var21) {
         var10000 = var4 == 1 ? 1 : 0;
      }

      label139: {
         label151: {
            int var26;
            var26 = var10000;
            var10000 = var24;
            label137:
            if (!var21) {
               if (var24 != 0) {
                  var10000 = var4;
                  if (var21) {
                     break label137;
                  }

                  if (var4 != 4) {
                     var10000 = ((this.G.inSky()) ? 1 : 0);
                     if (var21) {
                        break label137;
                     }

                     if (var10000 != 0) {
                        float var27 = var6 + var8 * 0.72F;
                        float var35 = var5 + 3.0F;
                        float var41 = var7 - 6.0F;
                        short var10006 = 22186;
                        long var10007 = 7940594900348586434L ^ var2;
                        var1.rect(var35, var27, var41, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-3826187), 0.22F * var9));
                        var1.glowCircle(
                           var5 + var7 * 0.38F, var6 + var8 * 0.3F, var7 * 0.14F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.2F * var9)
                        );
                        var1.roundRect(var5 + var7 * 0.2F, var6 + var8 * 0.27F, var7 * 0.36F, 3.4F, 1.7F, var22);
                        var1.roundRect(var5 + var7 * 0.4F, var6 + var8 * 0.5F, var7 * 0.26F, 3.0F, 1.5F, var23);
                        if (!var21) {
                           break label151;
                        }
                     }
                  }
               }

               var10000 = var24;
            }

            label124:
            if (!var21) {
               if (var10000 != 0) {
                  var10000 = var4;
                  if (var21) {
                     break label124;
                  }

                  if (var4 != 4) {
                     label118: {
                        float var28 = var6 + var8 * 0.36F;
                        float var10001 = var5 + 3.0F;
                        float var38 = var7 - 6.0F;
                        short var10005 = 18097;
                        long var45 = 8694558094582503892L ^ var2;
                        var1.rect(var10001, var28, var38, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-3826187), 0.22F * var9));
                        dev.purxiy.gfx.GfxAlphaDepth var32 = var1;
                        var10001 = var5 + var7 * 0.32F;
                        float var36 = var6 + var8 * 0.6F;
                        float var39 = var7;
                        float var42 = 0.12F;
                        if (!var21) {
                           var1.glowCircle(var10001, var36, var7 * 0.12F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.2F * var9));
                           this.W(var1, var5 + var7 * 0.33F, var6 + var8 * 0.66F, var7 * 0.24F, 4.0F, var9, var10, var22);
                           this.W(var1, var5 + var7 * 0.66F, var6 + var8 * 0.66F, var7 * 0.17F, 4.0F, var9, var10, var23);
                           if (!this.G.groundAndSky()) {
                              break label118;
                           }

                           var32 = var1;
                           var10001 = var5 + var7 * 0.46F;
                           var36 = var6 + var8 * 0.15F;
                           var39 = var7 * 0.3F;
                           var42 = 2.6F;
                        }

                        var32.roundRect(var10001, var36, var39, var42, 1.3F, var23);
                     }

                     if (!var21) {
                        break label151;
                     }
                  }
               }

               var10000 = var25;
            }

            if (!var21) {
               if (var10000 == 0) {
                  var10000 = var26;
                  if (var21) {
                     break label139;
                  }

                  if (var26 == 0) {
                     break label151;
                  }
               }

               var10000 = var25;
            }

            float var29 = var10000 != 0 ? var6 + 9.0F : var6 + var8 - 19.0F;
            var1.roundRect(var5 + var7 * 0.27F, var29, var7 * 0.46F, 3.2F, 1.6F, var22);
            var1.roundRect(var5 + var7 * 0.34F, var29 + 6.0F, var7 * 0.32F, 2.4F, 1.2F, var23);
         }

         var10000 = var4;
      }

      label98: {
         label97: {
            label153: {
               if (!var21) {
                  if (var10000 == 0) {
                     break label153;
                  }

                  var10000 = var4;
               }

               if (var21) {
                  break label98;
               }

               if (var10000 != 4) {
                  break label97;
               }
            }

            this.w(var12, var1, var5 + var7 - 34.0F, var6 + var8 - 17.0F, 29.0F, 12.0F, var9, false);
            if (!var21) {
               return;
            }
         }

         var10000 = var4;
      }

      if (!var21) {
         if (var10000 == 1) {
            this.w(var12, var1, var5 + var7 - 34.0F, var6 + var8 * 0.36F, 29.0F, 12.0F, var9, false);
            if (!var21) {
               return;
            }
         }

         var10000 = var4;
      }

      if (var10000 == 2) {
         float var37 = var5 + var7 - 38.0F;
         float var40 = var6;
         float var43 = var8;
         float var44 = 0.3F;
         if (!var21) {
            var40 = var6 + var8 * 0.3F;
            var43 = 33.0F;
            var44 = var24 != 0 ? 12.0F : 25.0F;
         }

         int var46 = var24;
         if (!var21) {
            var46 = var24 == 0 ? 1 : 0;
         }

         int var14 = var46;
         float var16 = var44;
         float var17 = var43;
         float var18 = var40;
         float var19 = var37;
         this.w(var12, var1, var19, var18, var17, var16, var9, (var14 != 0));
      }
   }

   private void W(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, float var5, float var6, long var7, int var9) {
      float var10001 = var2 - var4 / 2.0F - 1.0F;
      float var10002 = var3 - 0.4F;
      float var10003 = var4 + 2.0F;
      short var10006 = 14845;
      long var10007 = 1454654784835364525L ^ var7;
      var1.roundRect(var10001, var10002, var10003, 1.6F, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16317425), 0.5F * var6));
      var1.roundRect(var2 - var4 / 2.0F, var3 - var5 - 1.2F, var4, var5, var5 / 2.0F, var9);
   }

   private void w(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, float var4, float var5, float var6, float var7, float var8, boolean var9) {
      short var10007 = 26420;
      long var10008 = 2100814048267945110L ^ var1;
      var3.roundRect(var4, var5, var6, var7, 3.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-13950384), 0.95F * var8));
      short var12 = 4321;
      long var10009 = 521597844226388842L ^ var1;
      var3.roundRectOutline(var4, var5, var6, var7, 3.0F, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.45F * var8));
      boolean var10 = false;
      var3.roundRectGradient(
         var4 + 2.0F,
         var5 + 2.0F,
         8.0F,
         8.0F,
         1.6F,
         135.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, var8),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, var8)
      );
      dev.purxiy.gfx.GfxAlphaDepth var10000 = var3;
      float var10001 = var4 + 12.0F;
      float var10002 = var5;
      float var10003 = 3.0F;
      if (var1 >= 1L) {
         var3.roundRect(var10001, var5 + 3.0F, var6 - 15.0F, 1.6F, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.8F * var8));
         var10000 = var3;
         var10001 = var4 + 12.0F;
         var10002 = var5 + 6.5F;
         if (!var10) {
            var10003 = (var6 - 15.0F) * 0.6F;
            if (var1 > 1L) {
               var3.roundRect(var10001, var10002, var10003, 1.4F, 0.7F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.35F * var8));
               if (!var9) {
                  return;
               }

               var3.rect(var4 + 2.0F, var5 + 12.5F, var6 - 4.0F, 0.6F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.12F * var8));
               var3.roundRect(var4 + 3.0F, var5 + 15.0F, var6 - 9.0F, 2.2F, 1.1F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.85F * var8));
               var10000 = var3;
               var10001 = var4 + 3.0F;
               var10002 = var5;
               var10003 = 19.5F;
            }

            var10002 += var10003;
         }

         var10003 = (var6 - 9.0F) * 0.7F;
      }

      var10000.roundRect(var10001, var10002, var10003, 1.8F, 0.9F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.35F * var8));
   }

   private void P(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, SpotifyHelper_A var3, float var4, float var5, float var6, long var7, float var9) {
      int var10;
      int var11;
      int var12;
      long var13;
      long var15;
      boolean var20;
      label106: {
         long var10001 = var7 ^ 26667295768975L;
         var10 = (int)((var7 ^ 26667295768975L) >>> 32);
         var11 = (int)((var7 ^ 26667295768975L) << 32 >>> 48);
         var12 = (int)(var10001 << 48 >>> 48);
         var13 = var7 ^ 87551466791266L;
         var15 = var7 ^ 39379116289069L;
         long var17 = var7 ^ 10567116083461L;
         boolean var19 = false;
         var20 = this.G.inWorld();
         if (true) {
            if (var20) {
               this.x(var2, var4, var5, var6, var9, var1.dt, var17, var1.time);
               if (true) {
                  break label106;
               }
            }

            int var10007 = 17626;
            long var10008 = 580965250749468764L ^ var7;
            var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(-15265236);
            short var86 = 4747;
            long var10009 = 8834903475153159701L ^ var7;
            var2.roundRectGradient(var4, var5, var6, var9, 12.0F, 90.0F, var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(-16119788));
         }

         var2.glowCircle(var4 + var6 * 0.3F, var5 + 26.0F, 70.0F, 90.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.07F));
      }

      short var83 = 10719;
      long var87 = 763144371996196187L ^ var7;
      var2.roundRectOutline(var4, var5, var6, var9, 12.0F, 1.0F, 385875967);
      boolean var21 = !var3.sample();
      String var46;
      if (var21) {
         int var48 = 358869660 - 17805;
         var46 = "NOW PLAYING";
      } else {
         var46 = a(-358869660 - -20882, 358869660 - 20182, (int)var7);
      }

      String var22 = var46;
      var2.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var22, var4 + 14.0F, var5 + 16.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.12F
      );
      if (var21) {
         float var49 = var4 + 14.0F + var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var22, 8.5F, 0.12F) + 7.0F;
         float var58 = var5 + 16.0F;
         int var74;
         if (var3.playing()) {
            short var10004 = 17662;
            long var10005 = 1097780604197015661L ^ var7;
            var74 = -7670328;
         } else {
            short var75 = 17549;
            long var79 = 5563147472742518784L ^ var7;
            var74 = dev.purxiy.ui.theme.ThemeUniforms.tint(-8620647);
         }

         var2.circle(var49, var58, 2.2F, var74);
      } else {
         this.h(var15, var1, var2, var4 + var6 - 14.0F, var5 + 16.0F);
      }

      String var23 = this.G.J.get();
      this.a.y = this.G.d.enabled();
      this.a.V = this.G.w.enabled();
      int var59 = -358869660 - -20877;
      int var76 = (int)var7;
      this.a.g = this.G.G.is("Album");
      this.a.T = false;
      int var24 = this.a.g ? var3.accent() : dev.purxiy.ui.theme.ThemePalette.PURPLE;
      int var50 = -358869660 - -20876;
      var59 = 358869660 - 21275;
      float var25 = this.G.m.is("Hidden") ? 0.0F : 1.0F;
      float var26 = var5 + 30.0F;
      float var27 = var5 + var9 - 12.0F;
      this.Y = Float.NaN;
      if (var20) {
         var50 = -358869660 - -20887;
         var59 = -358869660 + -2830;
         boolean var37 = !var23.equals("Lyrics only");
         float var39 = SpotifyPause.height(var25);
         float var41 = var37 ? var6 - 216.0F - 24.0F : var6;
         this.x(var2, var3, var10, var4, var5, (short)var11, var6, var9, var41, var24, var1.dt, var1.time, (short)var12);
         if (var37) {
            this.J(var1, var2, var3, var4 + var6 - 216.0F - 16.0F, var26 + Math.max(0.0F, (var27 - var26 - var39) / 2.0F), var13, 216.0F, var39, var25);
         }
      } else {
         var50 = -358869660 - -20861;
         var59 = -358869660 - -12835;
         if (var23.equals("Combined")) {
            SpotifyISO885913.Inner_h var36 = this.R;
            var36.r = 198.0F;
            var36.u = Math.min(3, this.G.p.intValue());
            var36.O = 13.5F;
            var36.h = 10.5F;
            var36.T = 4.0F;
            var36.o = dev.purxiy.gfx.font.FontMode2.LEFT;
            var36.I = this.G.g.enabled();
            var36.x = this.G.e.enabled();
            var36.l = var24;
            float var38 = SpotifyPause.height(var25) + 9.0F + dev.purxiy.features.spotify.SpotifyISO885913.reservedHeight(var36) + 2.0F;
            float var40 = var4 + (var6 - 216.0F) / 2.0F;
            float var43 = var26 + Math.max(0.0F, (var27 - var26 - var38) / 2.0F);
            this.J(var1, var2, var3, var40, var43, var13, 216.0F, var38, var25);
            float var45 = var43 + SpotifyPause.height(var25) + 4.5F - 2.0F;
            float var56 = var40 + 9.0F;
            short var80 = 26680;
            long var81 = 8574210198411721919L ^ var7;
            var2.rect(var56, var45, 198.0F, 1.0F, 352321535);
            this.Z.render(var2, var40 + 9.0F, var45 + 4.5F + 1.0F, var36, var3, var1.dt, var1.time);
         } else {
            var50 = -358869660 - -20886;
            var59 = 358869660 - 1424;
            boolean var28 = !var23.equals("Player only");
            var50 = -358869660 - -20887;
            var59 = -358869660 + -2830;
            boolean var29 = !var23.equals("Lyrics only");
            float var30 = SpotifyPause.height(var25);
            if (var28) {
               SpotifyISO885913.Inner_h var31 = this.z;
               var31.r = var29 ? Math.min(330.0F, var6 - 216.0F - 64.0F) : Math.min(420.0F, var6 - 60.0F);
               var31.u = Math.min(3, this.G.p.intValue());
               var31.O = 15.0F;
               var31.h = 11.5F;
               var31.T = 4.5F;
               var31.o = dev.purxiy.gfx.font.FontMode2.CENTER;
               var31.I = this.G.g.enabled();
               var31.x = this.G.e.enabled();
               var31.l = var24;
               var31.z = false;
               float var32 = var29 ? var4 + 20.0F : var4 + (var6 - var31.r) / 2.0F;
               float var33 = dev.purxiy.features.spotify.SpotifyISO885913.reservedHeight(var31);
               float var34 = var26 + Math.max(0.0F, (var27 - var26 - var33) / 2.0F);
               float var35 = this.l.contentHeight(var31);
               float var54 = var32 - 12.0F;
               float var64 = var34 - 7.0F;
               float var71 = var31.r + 24.0F;
               float var77 = var35 + 14.0F;
               short var10006 = 28054;
               long var84 = 2556964622294464792L ^ var7;
               var2.roundRect(var54, var64, var71, var77, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1727132900));
               float var55 = var32 - 12.0F;
               float var65 = var34 - 7.0F;
               float var72 = var31.r + 24.0F;
               float var78 = var35 + 14.0F;
               var83 = 6574;
               var87 = 2835759548895972638L ^ var7;
               var2.roundRectOutline(var55, var65, var72, var78, 12.0F, 1.0F, 318767103);
               this.l.render(var2, var32, var34, var31, var3, var1.dt, var1.time);
            }

            boolean var47 = var29;
            if (true) {
               if (!var29) {
                  return;
               }

               var47 = var28;
            }

            float var42 = var47 ? var4 + var6 - 216.0F - 16.0F : var4 + (var6 - 216.0F) / 2.0F;
            float var44 = var26 + Math.max(0.0F, (var27 - var26 - var30) / 2.0F);
            this.J(var1, var2, var3, var42, var44, var13, 216.0F, var30, var25);
         }
      }
   }

   private void J(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, SpotifyHelper_A var3, float var4, float var5, long var6, float var8, float var9, float var10) {
      float var12;
      float var13;
      SpotifyChooseALayout var14;
      label46: {
         short var10011 = 28564;
         long var10012 = 8708180074263501376L ^ var6;
         var2.shadow(var4, var5, var8, var9, 11.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1426063360);
         boolean var11 = false;
         short var10006 = 7233;
         long var10007 = 7072862723440617872L ^ var6;
         var2.roundRect(var4, var5, var8, var9, 11.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-535819234));
         boolean var10000 = var11;
         short var17 = 32738;
         long var10008 = 2716801577988934147L ^ var6;
         short var18 = 729;
         long var10009 = 7628753464760809271L ^ var6;
         short var19 = 20006;
         long var10010 = 8881596952587336668L ^ var6;
         short var21 = 1118;
         long var24 = 5446622297494630829L ^ var6;
         var2.roundRectCorners(var4, var5, var8, var9, 11.0F, 318767103, 150994943, 16777215, 16777215);
         short var20 = 21142;
         var10010 = 7900754263001818979L ^ var6;
         short var23 = 13437;
         long var25 = 3279630915287646603L ^ var6;
         var2.roundRectOutlineGradient(var4, var5, var8, var9, 11.0F, 1.0F, 90.0F, 654311423, 150994943);
         this.Y = var4;
         this.r = var5;
         this.p = var10;
         var12 = Float.NaN;
         var13 = Float.NaN;
         if (var6 > 0L) {
            if (var11) {
               return;
            }

            var14 = this;
            if (var6 <= 0L) {
               break label46;
            }

            var10000 = this.n;
         }

         label36:
         if (var10000) {
            dev.purxiy.ui.canvas.UiCanvas var15 = var1;
            if (!var11) {
               boolean var16 = var1.inside(var4, var5, var8, var9);
               if (var6 >= 0L) {
                  if (!var16) {
                     break label36;
                  }

                  var12 = var1.mouseX - var4;
                  var16 = var11;
               }

               if (var16) {
                  return;
               }

               var15 = var1;
            }

            var13 = var15.mouseY - var5;
            var14 = this;
            if (var6 < 1L) {
               break label46;
            }

            if (this.B.hitAt(var12, var13, var10, var3, this.a) != SpotifyPause.x.O) {
               var1.claim(this.C[K.length], dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            }
         }

         var2.push();
         var2.translate(var4, var5);
         var14 = this;
      }

      var14.B.render(var2, var3, this.a, var10, var12, var13, var1.dt, var1.time);
      var2.pop();
   }

   private void x(dev.purxiy.gfx.GfxAlphaDepth param1, float param2, float param3, float param4, float param5, float param6, long param7, float param9) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:45 from source 42_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 000: lload 7
      // 002: dup2
      // 003: ldc2_w 30764558518774
      // 006: lxor
      // 007: lstore 10
      // 009: pop2
      // 00a: bipush 0
      // 00b: aload 0
      // 00c: fload 9
      // 00e: f2d
      // 00f: ldc2_w 0.42
      // 012: dmul
      // 013: invokestatic java/lang/Math.sin (D)D
      // 016: ldc2_w 20.0
      // 019: dmul
      // 01a: fload 9
      // 01c: f2d
      // 01d: ldc2_w 0.17
      // 020: dmul
      // 021: ldc2_w 1.3
      // 024: dadd
      // 025: invokestatic java/lang/Math.sin (D)D
      // 028: ldc2_w 8.0
      // 02b: dmul
      // 02c: dadd
      // 02d: d2f
      // 02e: putfield dev/purxiy/features/spotify/g7.b F
      // 031: istore 12
      // 033: fload 3
      // 034: fload 5
      // 036: ldc 0.42
      // 038: fmul
      // 039: fadd
      // 03a: fstore 13
      // 03c: aload 1
      // 03d: fload 2
      // 03e: fload 3
      // 03f: fload 4
      // 041: fload 5
      // 043: ldc 12.0
      // 045: invokevirtual dev/purxiy/x/p.pushClip (FFFFF)V
      // 048: aload 1
      // 049: fload 2
      // 04a: fload 3
      // 04b: fload 4
      // 04d: fload 13
      // 04f: fload 3
      // 050: fsub
      // 051: fconst_1
      // 052: fadd
      // 053: fconst_0
      // 054: ldc_w 90.0
      // 057: sipush 3713
      // 05a: ldc2_w 744312835395291917
      // 05d: lload 7
      // 05f: lxor
      // 060: pop2
      // 061: pop
      // 062: ldc_w -15593942
      // 065: invokestatic dev/purxiy/l/g.tint (I)I
      // 068: sipush 29287
      // 06b: ldc2_w 2452258148277876728
      // 06e: lload 7
      // 070: lxor
      // 071: pop2
      // 072: pop
      // 073: ldc_w -12175236
      // 076: invokestatic dev/purxiy/l/g.tint (I)I
      // 079: invokevirtual dev/purxiy/x/p.roundRectGradient (FFFFFFII)V
      // 07c: bipush 0
      // 07d: istore 14
      // 07f: iload 14
      // 081: sipush 11967
      // 084: ldc2_w 6070513250972904225
      // 087: lload 7
      // 089: lxor
      // 08a: pop2
      // 08b: pop
      // 08c: ldc_w 18
      // 08f: if_icmpge 159
      // 092: fload 2
      // 093: iload 14
      // 095: invokestatic dev/purxiy/features/spotify/g7.h (I)F
      // 098: lload 7
      // 09a: lconst_1
      // 09b: lcmp
      // 09c: iflt 170
      // 09f: fload 4
      // 0a1: fmul
      // 0a2: aload 0
      // 0a3: getfield dev/purxiy/features/spotify/g7.b F
      // 0a6: ldc 0.12
      // 0a8: fmul
      // 0a9: iload 12
      // 0ab: ifne 16f
      // 0ae: fsub
      // 0af: fload 4
      // 0b1: invokestatic dev/purxiy/features/spotify/g7.U (FF)F
      // 0b4: fadd
      // 0b5: fstore 15
      // 0b7: iload 12
      // 0b9: fload 3
      // 0ba: ldc_w 8.0
      // 0bd: fadd
      // 0be: iload 14
      // 0c0: sipush 3238
      // 0c3: ldc2_w 4918118246071470354
      // 0c6: lload 7
      // 0c8: lxor
      // 0c9: pop2
      // 0ca: pop
      // 0cb: ldc_w 40
      // 0ce: iadd
      // 0cf: invokestatic dev/purxiy/features/spotify/g7.h (I)F
      // 0d2: fload 13
      // 0d4: fload 3
      // 0d5: fsub
      // 0d6: fmul
      // 0d7: ldc_w 0.62
      // 0da: fmul
      // 0db: fadd
      // 0dc: fstore 16
      // 0de: ldc_w 0.18
      // 0e1: ldc_w 0.32
      // 0e4: ldc_w 0.5
      // 0e7: ldc_w 0.5
      // 0ea: fload 9
      // 0ec: f2d
      // 0ed: ldc2_w 1.1
      // 0f0: iload 14
      // 0f2: sipush 9820
      // 0f5: ldc2_w 4940048832021504969
      // 0f8: lload 7
      // 0fa: lxor
      // 0fb: pop2
      // 0fc: pop
      // 0fd: ldc_w 80
      // 100: iadd
      // 101: invokestatic dev/purxiy/features/spotify/g7.h (I)F
      // 104: f2d
      // 105: dadd
      // 106: dmul
      // 107: iload 14
      // 109: i2d
      // 10a: ldc2_w 2.1
      // 10d: dmul
      // 10e: dadd
      // 10f: invokestatic java/lang/Math.sin (D)D
      // 112: d2f
      // 113: fmul
      // 114: fadd
      // 115: fmul
      // 116: fadd
      // 117: fstore 17
      // 119: aload 1
      // 11a: fload 15
      // 11c: fload 16
      // 11e: ldc_w 0.6
      // 121: iload 14
      // 123: sipush 10346
      // 126: ldc2_w 9014549143988645341
      // 129: lload 7
      // 12b: lxor
      // 12c: pop2
      // 12d: pop
      // 12e: ldc_w 120
      // 131: iadd
      // 132: invokestatic dev/purxiy/features/spotify/g7.h (I)F
      // 135: ldc_w 0.6
      // 138: fmul
      // 139: fadd
      // 13a: sipush 16337
      // 13d: ldc2_w 1310480877298334274
      // 140: lload 7
      // 142: lxor
      // 143: pop2
      // 144: pop
      // 145: ldc_w -923137
      // 148: invokestatic dev/purxiy/l/g.tint (I)I
      // 14b: fload 17
      // 14d: invokestatic dev/purxiy/x/l.withAlpha (IF)I
      // 150: invokevirtual dev/purxiy/x/p.circle (FFFI)V
      // 153: iinc 14 1
      // 156: ifeq 07f
      // 159: fload 2
      // 15a: fload 4
      // 15c: ldc_w 0.24
      // 15f: fmul
      // 160: lload 7
      // 162: lconst_0
      // 163: lcmp
      // 164: iflt 0a2
      // 167: fadd
      // 168: aload 0
      // 169: getfield dev/purxiy/features/spotify/g7.b F
      // 16c: ldc_w 0.15
      // 16f: fmul
      // 170: fsub
      // 171: fstore 14
      // 173: aload 1
      // 174: fload 14
      // 176: fload 13
      // 178: ldc_w 40.0
      // 17b: ldc_w 120.0
      // 17e: sipush 27333
      // 181: ldc2_w 2961946082972593989
      // 184: lload 7
      // 186: lxor
      // 187: pop2
      // 188: pop
      // 189: ldc_w 952470783
      // 18c: invokestatic dev/purxiy/l/g.tint (I)I
      // 18f: invokevirtual dev/purxiy/x/p.glowCircle (FFFFI)V
      // 192: aload 1
      // 193: fload 14
      // 195: fload 13
      // 197: ldc_w 6.0
      // 19a: fsub
      // 19b: ldc 12.0
      // 19d: ldc_w 40.0
      // 1a0: sipush 7944
      // 1a3: ldc2_w 3063872487265933959
      // 1a6: lload 7
      // 1a8: lxor
      // 1a9: pop2
      // 1aa: pop
      // 1ab: ldc_w 822073074
      // 1ae: invokestatic dev/purxiy/l/g.tint (I)I
      // 1b1: invokevirtual dev/purxiy/x/p.glowCircle (FFFFI)V
      // 1b4: aload 0
      // 1b5: aload 1
      // 1b6: fload 2
      // 1b7: lload 10
      // 1b9: fload 4
      // 1bb: fload 13
      // 1bd: ldc_w 6.0
      // 1c0: aload 0
      // 1c1: getfield dev/purxiy/features/spotify/g7.b F
      // 1c4: ldc_w 0.45
      // 1c7: fmul
      // 1c8: sipush 4806
      // 1cb: ldc2_w 1278241266171385725
      // 1ce: lload 7
      // 1d0: lxor
      // 1d1: pop2
      // 1d2: pop
      // 1d3: ldc_w -14016176
      // 1d6: invokestatic dev/purxiy/l/g.tint (I)I
      // 1d9: fconst_0
      // 1da: ldc_w 1.4
      // 1dd: invokevirtual dev/purxiy/features/spotify/g7.B (Ldev/purxiy/x/p;FJFFFFIFF)V
      // 1e0: aload 0
      // 1e1: aload 1
      // 1e2: fload 2
      // 1e3: lload 10
      // 1e5: fload 4
      // 1e7: fload 13
      // 1e9: ldc_w 9.0
      // 1ec: aload 0
      // 1ed: getfield dev/purxiy/features/spotify/g7.b F
      // 1f0: ldc_w 0.8
      // 1f3: fmul
      // 1f4: sipush 465
      // 1f7: ldc2_w 4173421917460628577
      // 1fa: lload 7
      // 1fc: lxor
      // 1fd: pop2
      // 1fe: pop
      // 1ff: ldc_w -15068109
      // 202: invokestatic dev/purxiy/l/g.tint (I)I
      // 205: ldc_w 3.0
      // 208: ldc_w 0.9
      // 20b: invokevirtual dev/purxiy/features/spotify/g7.B (Ldev/purxiy/x/p;FJFFFFIFF)V
      // 20e: aload 1
      // 20f: fload 2
      // 210: fload 13
      // 212: fload 4
      // 214: fload 3
      // 215: fload 5
      // 217: fadd
      // 218: fload 13
      // 21a: fsub
      // 21b: fconst_0
      // 21c: ldc_w 90.0
      // 21f: sipush 1129
      // 222: ldc2_w 7968615237750948345
      // 225: lload 7
      // 227: lxor
      // 228: pop2
      // 229: pop
      // 22a: ldc_w -15002060
      // 22d: invokestatic dev/purxiy/l/g.tint (I)I
      // 230: sipush 13808
      // 233: ldc2_w 1482912653751496807
      // 236: lload 7
      // 238: lxor
      // 239: pop2
      // 23a: pop
      // 23b: ldc_w -15988200
      // 23e: invokestatic dev/purxiy/l/g.tint (I)I
      // 241: invokevirtual dev/purxiy/x/p.roundRectGradient (FFFFFFII)V
      // 244: fload 2
      // 245: fload 4
      // 247: fconst_2
      // 248: fdiv
      // 249: fadd
      // 24a: fstore 15
      // 24c: aload 0
      // 24d: getfield dev/purxiy/features/spotify/g7.b F
      // 250: ldc 1.6
      // 252: fmul
      // 253: ldc_w 36.0
      // 256: invokestatic dev/purxiy/features/spotify/g7.U (FF)F
      // 259: fstore 16
      // 25b: fload 2
      // 25c: ldc_w 400.0
      // 25f: fsub
      // 260: fload 16
      // 262: fsub
      // 263: fstore 17
      // 265: fload 17
      // 267: fload 2
      // 268: fload 4
      // 26a: fadd
      // 26b: ldc_w 400.0
      // 26e: fadd
      // 26f: fcmpg
      // 270: ifge 2a1
      // 273: aload 1
      // 274: fload 15
      // 276: fload 13
      // 278: fload 17
      // 27a: fload 3
      // 27b: fload 5
      // 27d: fadd
      // 27e: fconst_2
      // 27f: fadd
      // 280: ldc_w 0.7
      // 283: sipush 9201
      // 286: ldc2_w 4861498909522896511
      // 289: lload 7
      // 28b: lxor
      // 28c: pop2
      // 28d: pop
      // 28e: ldc_w 218103807
      // 291: invokevirtual dev/purxiy/x/p.line (FFFFFI)V
      // 294: iload 12
      // 296: fload 17
      // 298: ldc_w 36.0
      // 29b: fadd
      // 29c: fstore 17
      // 29e: ifeq 265
      // 2a1: lload 7
      // 2a3: lconst_1
      // 2a4: lcmp
      // 2a5: iflt 294
      // 2a8: bipush 1
      // 2a9: istore 17
      // 2ab: iload 17
      // 2ad: sipush 2381
      // 2b0: ldc2_w 5964070556931591423
      // 2b3: lload 7
      // 2b5: lxor
      // 2b6: pop2
      // 2b7: pop
      // 2b8: ldc_w 6
      // 2bb: if_icmpgt 303
      // 2be: iload 12
      // 2c0: lload 7
      // 2c2: lconst_0
      // 2c3: lcmp
      // 2c4: iflt 2cc
      // 2c7: ifne 30e
      // 2ca: iload 17
      // 2cc: i2f
      // 2cd: ldc_w 6.0
      // 2d0: fdiv
      // 2d1: fstore 18
      // 2d3: iload 12
      // 2d5: aload 1
      // 2d6: fload 2
      // 2d7: fload 13
      // 2d9: fload 3
      // 2da: fload 5
      // 2dc: fadd
      // 2dd: fload 13
      // 2df: fsub
      // 2e0: fload 18
      // 2e2: fmul
      // 2e3: fload 18
      // 2e5: fmul
      // 2e6: fadd
      // 2e7: fload 4
      // 2e9: ldc_w 0.7
      // 2ec: bipush -1
      // 2ed: ldc_w 0.025
      // 2f0: ldc_w 0.03
      // 2f3: fload 18
      // 2f5: fmul
      // 2f6: fadd
      // 2f7: invokestatic dev/purxiy/x/l.withAlpha (IF)I
      // 2fa: invokevirtual dev/purxiy/x/p.rect (FFFFI)V
      // 2fd: iinc 17 1
      // 300: ifeq 2ab
      // 303: lload 7
      // 305: lconst_0
      // 306: lcmp
      // 307: ifle 30e
      // 30a: aload 1
      // 30b: invokevirtual dev/purxiy/x/p.popClip ()V
      // 30e: return
   }

   private void B(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, long var3, float var5, float var6, float var7, float var8, int var9, float var10, float var11) {
      int var13 = (int)Math.floor((double)(var8 / var7)) - 1;
      int var14 = (int)(var5 / var7) + 3;
      int var15 = var13;
      boolean var12 = false;

      while (var15 < var13 + var14) {
         double var16 = Math.sin((double)var15 * 0.37 + (double)var10)
            + 0.55 * Math.sin((double)var15 * 0.91 + (double)var10 * 2.3)
            + 0.3 * Math.sin((double)var15 * 2.1 + (double)var10);
         int var18 = Math.max(1, (int)Math.round((1.6 + var16) * (double)var11));
         float var19 = var2 + (float)var15 * var7 - var8;
         var1.rect(var19, var6 - (float)var18 * var7, var7 + 0.5F, (float)var18 * var7 + 1.0F, var9);
         var15++;
         if (var12) {
            break;
         }
      }
   }
   private void x(
      dev.purxiy.gfx.GfxAlphaDepth var1,
      SpotifyHelper_A var2,
      int var3,
      float var4,
      float var5,
      short var6,
      float var7,
      float var8,
      float var9,
      int var10,
      float var11,
      float var12,
      short var13
   ) {
      Iterator var46 = null;
      Iterator var48 = null;
      Iterator var54 = null;
      SpotifyChooseALayout.Inner_i var57 = null;
      dev.purxiy.gfx.GfxAlphaDepth var61 = null;
      long var14;
      boolean var16;
      SpotifyModule var17;
      SpotifyChooseALayout.Inner_y var18;
      boolean var19;
      boolean var20;
      int var10000;
      var14 = (long)var3 << 32 | (long)var6 << 48 >>> 32 | (long)var13 << 48 >>> 48;
      var17 = this.G;
      var18 = this.k;
      var18.G = var4 + 16.0F;
      var16 = false;
      var18.o = var4 + var9 - 12.0F;
      var18.L = (var18.G + var18.o) / 2.0F;
      var18.W = var4 + var7 / 2.0F;
      var18.s = var5 + var8 * 0.42F;
      var18.r = var5 + 36.0F;
      var18.X = var5 + var8;
      var18.U = 20.0F * Math.min(1.25F, var17.X.floatValue());
      var18.A = 22.0F * Math.min(1.25F, var17.X.floatValue());
      var19 = var17.inSky();
      var20 = var17.F.is(a(472769490 - 31849, -472769490 - -((char)-24193), (int)var14));
      String var22 = var17.c.get();
      byte var23 = -1;
      var10000 = var22.hashCode();
      label304:
      if (!var16) {
         label307: {
            switch (var10000) {
               case -1968802693:
                  var10000 = ((var22.equals(a(472769490 - 31869, 472769490 - 27794, (int)var14))) ? 1 : 0);
                  if (var16) {
                     break label304;
                  }

                  if (var10000 == 0) {
                     break label307;
                  }

                  var10000 = 0;
                  if (var3 < 0) {
                     break;
                  }

                  var23 = 0;
                  if (!var16) {
                     break label307;
                  }
               case 2695923:
                  var10000 = ((var22.equals(a(472769490 - 31848, 472769490 - (char)-21888, (int)var14))) ? 1 : 0);
                  break;
               default:
                  break label307;
            }

            if (var16) {
               break label304;
            }

            if (var10000 != 0) {
               var23 = 1;
            }
         }

         var10000 = var23;
      }
      float var34;
      boolean var10001;
      label285: {
         label309: {
            var34 = switch (var10000) {
               case 0 -> 9.5F;
               case 1 -> 16.0F;
               default -> 12.5F;
            };
            var34 = Math.min(var34, var19 ? (var18.o - var18.G - 40.0F) / var18.A : ((var18.o - var18.G) / 2.0F - 12.0F - 6.0F) / var18.em(var18.preferred()));
            var10001 = var19;
            boolean var10002 = var16;
            if (var3 >= 0) {
               if (!var16) {
                  if (var19) {
                     break label309;
                  }

                  var10001 = var20;
               }

               var10002 = var16;
            }

            if (var10002) {
               break label285;
            }

            if (!var10001) {
               var10001 = true;
               break label285;
            }
         }

         var10001 = false;
      }

      SpotifyISO88591.Inner_o var24;
      double var25;
      label310: {
         this.v = var10001;
         boolean var45 = var16;
         this.F.update(var2, true, dev.purxiy.core.asset.AssetMode.MENU.dt(var11), Math.min(3, var17.p.intValue()), var20, var34, var18);
         this.e.update(this.F, var2.lyricsTime(), this.v, this.j);
         float var35 = var18.L;
         float var36 = var5 + var8 * 0.5F;
         var1.rect(var35 - 5.0F, var36 - 0.6F, 10.0F, 1.2F, a(24293, 3440179461554047989L ^ var14));
         var1.rect(var35 - 0.6F, var36 - 5.0F, 1.2F, 10.0F, a(1308, 7319217917170307082L ^ var14));
         var24 = this.x;
         var24.B = var20;
         var24.J = var17.e.enabled();
         var24.g = var10;
         var24.o = 1.0F;
         var24.k = 0.7F;
         var24.L = 0.5F;
         var24.r = var2.level();
         var24.p = var12;
         var25 = var2.lyricsTime();
         if (var6 < 0) {
            if (var16) {
               break label310;
            }

            var45 = var19;
         }

         if (var45 != this.J) {
            this.J = var19;
            this.F.update(var2, false, 0.0F, 1, var20, var34, var18);
         }

         var1.pushClip(var4, var5, var7, var8, 12.0F);
      }

      float var27 = this.F.clock();
      Iterator var28 = this.e.h.iterator();

      label311: {
         label263:
         while (true) {
            Object var47;
            if (var28.hasNext()) {
               var46 = var28;
               if (var13 >= 0) {
                  break;
               }

               var47 = var28.next();
            } else {
               var47 = this;
               if (var13 < 0) {
                  var28 = this.F.X.iterator();
                  var46 = var28;
                  break;
               }
            }

            do {
               SpotifyHelper_GY.Inner_h var29 = (SpotifyHelper_GY.Inner_h)var47;
               if (var16) {
                  var46 = var28;
                  break label263;
               }

               if (var29.Y != null) {
                  this.L(var1, (SpotifyChooseALayout.Inner_i)var29.Y, var29.width(), dev.purxiy.features.spotify.SpotifyISO88591.presence(var29, var27), var24);
               }

               if (!var16) {
                  continue label263;
               }

               var47 = this;
            } while (var13 >= 0);

            var28 = this.F.X.iterator();
            var46 = var28;
            break;
         }

         label247:
         while (true) {
            SpotifyInstrumental.Inner_m var39;
            if (var13 < 0) {
               if (var46.hasNext()) {
                  var48 = var28;
                  if (var6 > 0) {
                     break label311;
                  }

                  var39 = (SpotifyInstrumental.Inner_m)var28.next();
                  if (var16) {
                     break;
                  }
               } else {
                  if (var3 > 0) {
                     var24.Y = false;
                     break;
                  }

                  var39 = (SpotifyInstrumental.Inner_m)(Object)var24;
                  if (var16) {
                     break;
                  }
               }
            } else {
               var39 = (SpotifyInstrumental.Inner_m)(Object)var46;
               if (var16) {
                  break;
               }
            }

            while (true) {
               label242: {
                  Object var49 = var39;
                  var10001 = var16;
                  if (var13 < 0) {
                     if (!var16) {
                        if (var39.Z == null) {
                           if (!var16) {
                              break;
                           }
                           break label242;
                        }

                        var49 = var39.Z;
                        var10001 = var16;
                     } else {
                        var10001 = var16;
                     }
                  }

                  if (!var10001) {
                     if (var3 >= 0) {
                        if (!((SpotifyChooseALayout.Inner_i)var49).A) {
                           boolean var51 = ((SpotifyChooseALayout.Inner_i)var39.Z).b;
                           if (var3 > 0) {
                              if (!((SpotifyChooseALayout.Inner_i)var39.Z).b) {
                                 this.L(var1, (SpotifyChooseALayout.Inner_i)var39.Z, var39.t.c * 64.0F, dev.purxiy.features.spotify.SpotifyISO88591.presence(var39, var25, var27, var24), var24);
                              }

                              var51 = var16;
                           }

                           if (!var51) {
                              break;
                           }
                        } else if (!var16) {
                           break;
                        }
                     } else if (!((SpotifyChooseALayout.Inner_i)var49).A) {
                        break;
                     }
                  } else {
                     boolean var52 = ((SpotifyChooseALayout.Inner_i)var49).b;
                     if (var3 > 0) {
                        if (!((SpotifyChooseALayout.Inner_i)var49).b) {
                           this.L(var1, (SpotifyChooseALayout.Inner_i)var39.Z, var39.t.c * 64.0F, dev.purxiy.features.spotify.SpotifyISO88591.presence(var39, var25, var27, var24), var24);
                        }

                        var52 = var16;
                     }

                     if (!var52) {
                        break;
                     }
                  }
               }

               if (var3 > 0) {
                  var24.Y = false;
                  break label247;
               }

               var39 = (SpotifyInstrumental.Inner_m)(Object)var24;
               if (var16) {
                  break label247;
               }
            }

            var46 = var28;
         }

         var48 = this.e.h.iterator();
      }

      var28 = var48;

      label178:
      while (true) {
         boolean var53 = var28.hasNext();

         label175:
         while (true) {
            Object var55;
            if (var53) {
               var54 = var28;
               if (var6 > 0) {
                  break label178;
               }

               var55 = var28.next();
            } else {
               var55 = var1;
               if (var6 < 0) {
                  var1.popClip();
                  break;
               }
            }

            do {
               SpotifyHelper_GY.Inner_h var40 = (SpotifyHelper_GY.Inner_h)var55;
               if (var16) {
                  break label175;
               }

               SpotifyChooseALayout.Inner_i var30 = (SpotifyChooseALayout.Inner_i)var40.Y;
               if (var30 == null) {
                  var53 = var16;
                  if (var13 >= 0) {
                     continue label175;
                  }

                  if (!var16) {
                     continue label178;
                  }
               }

               float var31 = var18.em(var30.E) / 64.0F;
               var1.push();
               var1.translate(this.O(var30), this.Z(var30));
               var1.scale(var31);
               dev.purxiy.features.spotify.SpotifyISO88591.stand(var1, var40, var27, var24);
               var1.pop();
               if (!var16) {
                  continue label178;
               }

               var55 = var1;
            } while (var6 >= 0);

            var1.popClip();
            break;
         }

         var54 = this.F.X.iterator();
         break;
      }

      var28 = var54;

      while (true) {
         label151:
         while (true) {
            boolean var56 = var28.hasNext();

            SpotifyInstrumental.Inner_m var41;
            SpotifyChooseALayout.Inner_i var42;
            while (true) {
               if (!var56) {
                  break label151;
               }

               var41 = (SpotifyInstrumental.Inner_m)var28.next();
               var42 = (SpotifyChooseALayout.Inner_i)var41.Z;
               var57 = var42;
               var10001 = var16;
               if (var13 <= 0) {
                  if (!var16) {
                     if (var42 == null) {
                        continue label151;
                     }

                     var57 = var42;
                  }

                  var10001 = var16;
               }

               if (var10001) {
                  break;
               }

               label322: {
                  var56 = var57.A;
                  if (var6 < 0) {
                     if (!var57.A) {
                        break label322;
                     }

                     var56 = var16;
                  }

                  if (var6 > 0) {
                     continue;
                  }

                  if (!var56) {
                     continue label151;
                  }
               }

               var57 = var42;
               break;
            }

            float var43;
            float var62;
            float var10003;
            float var10004;
            label134: {
               var56 = var57.b;
               if (var6 < 0) {
                  if (var57.b) {
                     var43 = var18.s - (var18.s - var18.r) * var42.t;
                     var56 = var16;
                     float var32 = var18.W + var42.I - this.b * 0.3F;
                     float var33 = var18.A / 64.0F;
                     var24.Y = true;
                     var61 = var1;
                     var62 = var4;
                     var10003 = var5;
                     var10004 = var7;
                     if (var13 >= 0) {
                        break label134;
                     }

                     var1.pushClip(var4, var5, var7, var18.s - var5 + 2.0F, 12.0F);
                     var1.push();
                     var1.translate(var32, var43);
                     var1.scale(var33);
                     dev.purxiy.features.spotify.SpotifyISO88591.draw(var1, var41, var25, this.F.clock(), var24);
                     var1.pop();
                     var1.popClip();
                     if (!var16) {
                        continue;
                     }
                  }

                  var24.Y = false;
                  var56 = var16;
                  var1.pushClip(var4, var5, var7, var8, 12.0F);
               }

               var43 = var18.em(var42.E) / 64.0F;
               var1.push();
               var61 = var1;
               var62 = this.O(var42);
               var10003 = this.Z(var42);
               var10004 = (0.12F + var41.t.C / 2.0F) * var18.em(var42.E);
            }

            var61.translate(var62, var10003 - var10004);
            var1.scale(var43);
            dev.purxiy.features.spotify.SpotifyISO88591.draw(var1, var41, var25, var27, var24);
            var1.pop();
            var1.popClip();
            if (var56) {
               break;
            }
         }

         if (var6 <= 0) {
            return;
         }
      }
   }

   private float O(SpotifyChooseALayout.Inner_i var1) {
      return this.k.W + (var1.I - this.b * 1.6F) * var1.E;
   }

   private float Z(SpotifyChooseALayout.Inner_i var1) {
      SpotifyChooseALayout.Inner_y var2 = this.k;
      return var2.s + (var2.X - var2.s) * var1.E;
   }

   private void L(dev.purxiy.gfx.GfxAlphaDepth var1, SpotifyChooseALayout.Inner_i var2, float var3, float var4, SpotifyISO88591.Inner_o var5) {
      float var6 = this.k.em(var2.E) / 64.0F;
      var1.push();
      var1.translate(this.O(var2), this.Z(var2));
      var1.scale(var6, var6 * 0.3F);
      dev.purxiy.features.spotify.SpotifyISO88591.shadow(var1, var3, var4, var5);
      var1.pop();
   }

   private static float h(int var0) {
      double var1 = Math.sin((double)var0 * 12.9898 + 78.233) * 43758.5453;
      return (float)(var1 - Math.floor(var1));
   }

   private static float U(float var0, float var1) {
      return var0 - (float)Math.floor((double)(var0 / var1)) * var1;
   }

   private void h(long var1, dev.purxiy.ui.canvas.UiCanvas var3, dev.purxiy.gfx.GfxAlphaDepth var4, float var5, float var6) {
      boolean var7 = false;
      if (dev.purxiy.features.spotify.SpotifyWindows.get().supported()) {
         String var8;
         float var9;
         float var10;
         float var11;
         float var12;
         boolean var10000;
         label24: {
            var8 = a(1084211040 + (char)-13441, -1084211040 + -((char)-13436), (int)var1);
            var9 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var8, 10.0F) + 30.0F;
            var10 = 20.0F;
            var11 = var5 - var9;
            var12 = var6 - var10 / 2.0F;
            if (this.n) {
               var10000 = var3.hover(this.C[K.length + 1], var11, var12, var9, var10, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
               if (false) {
                  break label24;
               }

               if (var10000) {
                  var10000 = true;
                  break label24;
               }
            }

            var10000 = false;
         }

         boolean var13 = var10000;
         float var14 = this.S.target(var13 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var3.dt));
         short var10006 = 24827;
         long var10007 = 4500156054330038359L ^ var1;
         short var15 = 32297;
         long var10008 = 4465821633636288140L ^ var1;
         var4.roundRect(var11, var12, var9, var10, 10.0F, dev.purxiy.gfx.GfxHelper_L.lerp(452984831, 788529151, var14));
         short var16 = 16286;
         var10008 = 3337505210776848179L ^ var1;
         var4.roundRectOutline(
            var11, var12, var9, var10, 10.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(587202559, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.7F), var14)
         );
         var4.icon("music", var11 + 12.0F, var6, 10.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var14));
         var4.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            var8,
            var11 + 21.0F,
            var6,
            10.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var14),
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         this.Q[0] = var11;
         this.Q[1] = var12;
         this.Q[2] = var9;
         this.Q[3] = var10;
      }
   }

   private int f(long var1) {
      SpotifyChooseALayout var6 = null;
      boolean var3;
      int var10000;
      String var4 = this.G.J.get();
      byte var5 = -1;
      var3 = false;
      var10000 = var4.hashCode();
      label67:
      if (!var3) {
         switch (var10000) {
            case -547811547:
               var10000 = ((var4.equals("Combined")) ? 1 : 0);
               if (var3) {
                  break label67;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 0;
               if (!var3) {
                  break;
               }
            case -2018662344:
               int var8 = 959694540 + 3641;
               int var11 = -959694540 - -11461;
               int var14 = (int)var1;
               var10000 = ((var4.equals("Lyrics only")) ? 1 : 0);
               if (var3) {
                  break label67;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 1;
               if (!var3) {
                  break;
               }
            case -2128297621:
               int var9 = 959694540 + 3664;
               int var12 = -959694540 - -10372;
               int var15 = (int)var1;
               var10000 = ((var4.equals("Player only")) ? 1 : 0);
               if (var3) {
                  break label67;
               }

               if (var10000 != 0) {
                  var5 = 2;
               }
         }

         var10000 = var5;
      }

      label73: {
         if (!var3) {
            switch (var10000) {
               case 0:
                  return 2;
               case 1:
                  return 3;
               case 2:
                  return 4;
            }

            var6 = this;
            if (var3) {
               break label73;
            }

            int var10 = 959694540 + 3666;
            int var13 = -959694540 - -12254;
            int var16 = (int)var1;
            double var17;
            var10000 = (var17 = this.M("lyrics_y").get() - 0.5) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
         }

         if (var10000 <= 0) {
            return 0;
         }

         var6 = this;
      }

      byte var7 = ((var6.H(a(959694540 + 3677, 959694540 + 2307, (int)var1)).enabled()) ? (byte)1 : (byte)0);
      if (var3) {
         return var7;
      } else {
         return var7 != 0 ? 1 : 0;
      }
   }

   private void R(int var1, long var2) {
      long var4 = var2 ^ 102473213019462L;
      long var10001 = var2 ^ 27153649416328L;
      int var6 = (int)((var2 ^ 27153649416328L) >>> 32);
      int var7 = (int)((var2 ^ 27153649416328L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      boolean var9 = false;
      SpotifyModule var10 = this.G;
      if (true) {
         switch (var1) {
            case 0:
               int var11 = -798609510 - -24790;
               var10.J.set("Split");
               this.n("lyrics_", var4);
               this.n("player_", var4);
               if (true) {
                  return;
               }
            case 1:
               int var12 = -798609510 - -24778;
               int var18 = 798609510 - 25571;
               int var25 = (int)var2;
               var10.J.set("Split");
               char var31 = (char)var8;
               this.t(var6, var7, var31, "lyrics_", 0.5, 0.8);
               var31 = (char)var8;
               this.t(var6, var7, var31, "player_", 1.0, 0.42);
               if (true) {
                  return;
               }
            case 2:
               var10.J.set(a(-798609510 - -24787, -798609510 - -((char)-32399), (int)var2));
               int var19 = -798609510 - -24781;
               int var26 = -798609510 - -((char)-12229);
               int var33 = (int)var2;
               this.n("player_", var4);
               if (true) {
                  return;
               }
            case 3:
               int var13 = -798609510 - -24797;
               int var20 = -798609510 - -((char)-12992);
               int var27 = (int)var2;
               var10.J.set("Lyrics only");
               this.n(a(-798609510 - -24794, -798609510 - -((char)-17980), (int)var2), var4);
               if (true) {
                  return;
               }
            default:
               int var14 = -798609510 - -24796;
               int var21 = 798609510 - (char)-17178;
               int var28 = (int)var2;
               var10.J.set("Player only");
         }
      }

      int var15 = -798609510 - -24781;
      int var22 = -798609510 - -((char)-12229);
      int var29 = (int)var2;
      this.n("player_", var4);
   }

   private void n(String var1, long var2) {
      this.M(var1 + "x").reset();
      this.M(var1 + "y").reset();
      this.H(var1 + "placed").reset();
   }

   private void t(int var1, int var2, char var3, String var4, double var5, double var7) {
      long var9 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      this.M(var4 + "x").set(Double.valueOf(var5));
      this.M(var4 + "y").set(Double.valueOf(var7));
      this.H(var4 + a(-473555910 - -3241, 473555910 + 2935, (int)var9)).set(Boolean.valueOf(true));
   }

   private dev.purxiy.core.setting.NumberSetting M(String var1) {
      return (dev.purxiy.core.setting.NumberSetting)this.G.setting(var1);
   }

   private dev.purxiy.core.setting.BooleanSetting H(String var1) {
      return (dev.purxiy.core.setting.BooleanSetting)this.G.setting(var1);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 139807513466184L;
      long var6 = var4 ^ 3344703755056L;
      long var8 = var4 ^ 28807800313421L;
      if (this.n && var3 == 0) {
         float var10 = (this.E - 32.0F) / 5.0F;
         if (var2 >= this.q + 54.0F && var2 < this.q + 54.0F + 60.0F + 20.0F) {
            float var11 = var10 + 8.0F;
            int var12 = (int)((var1 - this.s) / var11);
            if (var12 >= 0 && var12 < K.length && var1 - this.s - (float)var12 * var11 < var10) {
               if (var12 != this.f(var6)) {
                  this.R(var12, var8);
                  int var15 = -2033026770 - -19701;
                  int var17 = 2033026770 - 4485;
                  int var19 = (int)var4;
                  dev.purxiy.loader.fabric.FabricListener_W.play("SELECT");
               }

               return true;
            }
         }

         SpotifyHelper_A var13 = this.P;
         if (var13 != null && !Float.isNaN(this.Y) && this.B.down(var1 - this.Y, var2 - this.r, this.p, var13, this.a)) {
            this.W = true;
            return true;
         } else if (this.Q[2] > 0.0F && var1 >= this.Q[0] && var1 <= this.Q[0] + this.Q[2] && var2 >= this.Q[1] && var2 <= this.Q[1] + this.Q[3]) {
            dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
            class_158 var14 = class_156.method_668();
            var14.method_670("spotify:");
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.W && this.P != null) {
         this.B.drag(var1 - this.Y, var2 - this.r, this.P);
      }
   }

   public void mouseUp() {
      if (this.W && this.P != null) {
         this.B.up(Float.NaN, Float.NaN, this.P);
      }

      this.W = false;
   }
   static {
      long var13 = 1323834487783L;
      String[] var11 = new String[36];
      int var9 = 0;
      String var8 = "\u008dédªä\u001e\u0007f×=mÏæ\u0006\u000b½ýb($N\u0004å\u00830\u0002\u000bµ\u0017ïÒâ\u0002\u001aM@%z? Ùµ\u0083hÛîºÑ\u009fÞª¶\u0097\u0006ðxYsá&ú&v6\u0013`Ø\u0017^¹,ÖÄ³\u0090\u009d8Pê\u0084¤Õ\u0092bÇ\u0016Ìr_j\u00ad¨ÙEk³ªXb+\u009cØ\u0005½°\u0080©²\bb\u001a\u0097\f:\\wÂ\u0007²a+\u001czÛv\u0005×c\u0093P\u0006\u0006ói9¥\u009dN\u0006Z\u007f\u0012ß]£\fé\u009f\u009cKMåR´\t\u001f\u0015é\u000fðó8ÜÁ\u0000ªö\u0018\u009dî\u001c\u0083\u000fØ\u000b âÑËR2ÊjZÁ9\u0007\u0012\\³\u001c\u001eÈ<\u0007ë\u001f\u0000\u0005\u0093\u0005ê\u0005qÐ.4Ù\u0005\nÅv\u0007l\u0007\u009cÁî\bÂYa\b\u0090z\u0002í\u009c]\u0001e\u000bS\u00913\u0002y\u0018i\u000e.M·\u0005\b\u0005ÐºS\b\u00adhD\u009aà\u0018ã9\f\u009a\u0005qßU\u0018@ã\nõ\u0007Ñ\b\u001f\u009aÇ\u001bf_Br\u000b\u0088j£c®xaÍEç'\bÈd=Ä9¤©\r\u0006~\u0096ØÒª\u009f\u0004Ç\u0017Ck\u0006\u009e;®MÊ¾\u0006\u0012ÿ?Õø\u00ad\nr>þf\u000fqë=»ä\u0007\u0090³ ò`\u0004D\r¼nfZ¤\u0000k3ü\u001bµ|¡";
      int var10 = "\u008dédªä\u001e\u0007f×=mÏæ\u0006\u000b½ýb($N\u0004å\u00830\u0002\u000bµ\u0017ïÒâ\u0002\u001aM@%z? Ùµ\u0083hÛîºÑ\u009fÞª¶\u0097\u0006ðxYsá&ú&v6\u0013`Ø\u0017^¹,ÖÄ³\u0090\u009d8Pê\u0084¤Õ\u0092bÇ\u0016Ìr_j\u00ad¨ÙEk³ªXb+\u009cØ\u0005½°\u0080©²\bb\u001a\u0097\f:\\wÂ\u0007²a+\u001czÛv\u0005×c\u0093P\u0006\u0006ói9¥\u009dN\u0006Z\u007f\u0012ß]£\fé\u009f\u009cKMåR´\t\u001f\u0015é\u000fðó8ÜÁ\u0000ªö\u0018\u009dî\u001c\u0083\u000fØ\u000b âÑËR2ÊjZÁ9\u0007\u0012\\³\u001c\u001eÈ<\u0007ë\u001f\u0000\u0005\u0093\u0005ê\u0005qÐ.4Ù\u0005\nÅv\u0007l\u0007\u009cÁî\bÂYa\b\u0090z\u0002í\u009c]\u0001e\u000bS\u00913\u0002y\u0018i\u000e.M·\u0005\b\u0005ÐºS\b\u00adhD\u009aà\u0018ã9\f\u009a\u0005qßU\u0018@ã\nõ\u0007Ñ\b\u001f\u009aÇ\u001bf_Br\u000b\u0088j£c®xaÍEç'\bÈd=Ä9¤©\r\u0006~\u0096ØÒª\u009f\u0004Ç\u0017Ck\u0006\u009e;®MÊ¾\u0006\u0012ÿ?Õø\u00ad\nr>þf\u000fqë=»ä\u0007\u0090³ ò`\u0004D\r¼nfZ¤\u0000k3ü\u001bµ|¡"
         .length();
      char var7 = 6;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var12 = 0;
               var34 = var22;
               int _vf_len_1 = var10003;
               char[] var44;
               int var10004;
               if (var10003 <= 1) {
                  var44 = var22;
                  var10004 = var12;
               } else {
                  var34 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var44 = var22;
                  var10004 = var12;
               }

               while (true) {
                  var44[var10004] = (char)(var44[var10004] ^ switch (var12 % 7) {
                     case 0 -> 81;
                     case 1 -> 68;
                     case 2 -> 72;
                     case 3 -> 32;
                     case 4 -> 62;
                     case 5 -> 120;
                     default -> 104;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var44 = var34;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var44 = var34;
                     var10004 = var12;
                  }
               }
            }

            String var51 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var51;
                  if ((var17 += var7) >= var10) {
                     c = var11;
                     d = new String[36];
                     long[] var4 = new long[41];
                     int var1 = 0;
                     String var2 = "\u000eR@ø¡ADÖ\u0000ûßRÄÀ¿\u0090r\u0098=õy<Ùx\u0004\u008fAÂ\\\r\u0080¦Øÿ\u001eW.9\u00ad\u0014û%¥òz<#Ë¨\u008f}fKF4ò\u0098´sñÆÃi^\u000b)\fEm\u0098\u0088o\u008b{Üé\u0018\u00043ë]iÕ\u0005ºé¯\u0000Ý\u0096ø²¦Ô\rå(Ug«\u0098\u0011Xï\u007f\u001e\u0010Aþu<X\u009ah4å \b#/\u0087t\u009eÁû\u001eh\u0014\u0080\u009bÏù\u0095\u001fD\u001eVWæÚjï\u0085.\u0005\u0090Þàl\u0018ÄÊ\u001a5\u0083\u0016¹JôÑpA_\u0097\u0090ãÉ¨\u0018ÇB4\u0082`\u0092ð\u008d\u009ayÉËQR\u008fv\u009c\u0012»3%\u008dëëM1\u0091yØôjfÛ×&FûÙ¾(µ[0÷9ïÄÊÎÍ\u008a\u0001^£÷\u0011Ú§\u009f\u000e\u0094[\u001e¯ÉßÁ@\u000fÎëàéõéÌ*\u00930\u0094\u0006\u009f\u0084\u0002m\u0092LÍ{\u0094bnC}Lí·\u0006«ç¹\u009b\u0092s·\u0010\u007fdÐ×¾\u00ad´ë²Á÷\u00879Á°~Q\u0007A:Î¹·ÀÁ:\b\u0082\u0082A¢ûý9nô\u008f";
                     int var3 = "\u000eR@ø¡ADÖ\u0000ûßRÄÀ¿\u0090r\u0098=õy<Ùx\u0004\u008fAÂ\\\r\u0080¦Øÿ\u001eW.9\u00ad\u0014û%¥òz<#Ë¨\u008f}fKF4ò\u0098´sñÆÃi^\u000b)\fEm\u0098\u0088o\u008b{Üé\u0018\u00043ë]iÕ\u0005ºé¯\u0000Ý\u0096ø²¦Ô\rå(Ug«\u0098\u0011Xï\u007f\u001e\u0010Aþu<X\u009ah4å \b#/\u0087t\u009eÁû\u001eh\u0014\u0080\u009bÏù\u0095\u001fD\u001eVWæÚjï\u0085.\u0005\u0090Þàl\u0018ÄÊ\u001a5\u0083\u0016¹JôÑpA_\u0097\u0090ãÉ¨\u0018ÇB4\u0082`\u0092ð\u008d\u009ayÉËQR\u008fv\u009c\u0012»3%\u008dëëM1\u0091yØôjfÛ×&FûÙ¾(µ[0÷9ïÄÊÎÍ\u008a\u0001^£÷\u0011Ú§\u009f\u000e\u0094[\u001e¯ÉßÁ@\u000fÎëàéõéÌ*\u00930\u0094\u0006\u009f\u0084\u0002m\u0092LÍ{\u0094bnC}Lí·\u0006«ç¹\u009b\u0092s·\u0010\u007fdÐ×¾\u00ad´ë²Á÷\u00879Á°~Q\u0007A:Î¹·ÀÁ:\b\u0082\u0082A¢ûý9nô\u008f"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var29 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var29, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var29 = var1++;
                        long var40 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var60 = var40 ^ var13;
                           switch (var52) {
                              case 0:
                                 var19[var29] = var60;
                                 if (var0 >= var3) {
                                    g = var4;
                                    i = new Integer[41];
                                    String[] var20 = new String[5];
                                    int var54 = -984597840 - -26117;
                                    int var61 = -984597840 - -25829;
                                    int var66 = (int)var13;
                                    var20[0] = "Top";
                                    int var55 = -984597840 - -26119;
                                    int var62 = -984597840 - -23245;
                                    var66 = (int)var13;
                                    var20[1] = "Karaoke";
                                    int var56 = -984597840 - -26081;
                                    int var63 = -984597840 - -18256;
                                    var66 = (int)var13;
                                    var20[2] = "Together";
                                    int var57 = -984597840 - -26087;
                                    int var64 = -984597840 - -22281;
                                    var66 = (int)var13;
                                    var20[3] = "Lyrics";
                                    int var58 = -984597840 - -26093;
                                    int var65 = -984597840 - -26819;
                                    var66 = (int)var13;
                                    var20[4] = "Player";
                                    K = var20;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var60;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "A³wÐº\u008a\u009eQÑ\u0001à\u00046±¡F";
                                 var3 = "A³wÐº\u008a\u009eQÑ\u0001à\u00046±¡F".length();
                                 var0 = 0;
                           }

                           int var31 = var0;
                           var0 += 8;
                           var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var29 = var1++;
                           var40 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var51;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "«Ã¹\u0006|\u0085\u0018'gÓ";
                  var10 = "«Ã¹\u0006|\u0085\u0018'gÓ".length();
                  var7 = 3;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -27792) & 65535;
      if (d[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 98;
            case 1 -> 47;
            case 2 -> 110;
            case 3 -> 213;
            case 4 -> 61;
            case 5 -> 201;
            case 6 -> 120;
            case 7 -> 155;
            case 8 -> 96;
            case 9 -> 115;
            case 10 -> 160;
            case 11 -> 57;
            case 12 -> 165;
            case 13 -> 119;
            case 14 -> 42;
            case 15 -> 234;
            case 16 -> 27;
            case 17 -> 113;
            case 18 -> 99;
            case 19 -> 25;
            case 20 -> 156;
            case 21 -> 69;
            case 22 -> 172;
            case 23 -> 188;
            case 24 -> 9;
            case 25 -> 92;
            case 26 -> 22;
            case 27 -> 50;
            case 28 -> 127;
            case 29 -> 67;
            case 30 -> 232;
            case 31 -> 204;
            case 32 -> 15;
            case 33 -> 87;
            case 34 -> 199;
            case 35 -> 55;
            case 36 -> 161;
            case 37 -> 23;
            case 38 -> 10;
            case 39 -> 37;
            case 40 -> 136;
            case 41 -> 31;
            case 42 -> 169;
            case 43 -> 150;
            case 44 -> 212;
            case 45 -> 227;
            case 46 -> 21;
            case 47 -> 137;
            case 48 -> 152;
            case 49 -> 49;
            case 50 -> 3;
            case 51 -> 128;
            case 52 -> 58;
            case 53 -> 255;
            case 54 -> 175;
            case 55 -> 0;
            case 56 -> 154;
            case 57 -> 4;
            case 58 -> 85;
            case 59 -> 245;
            case 60 -> 89;
            case 61 -> 189;
            case 62 -> 248;
            case 63 -> 105;
            case 64 -> 86;
            case 65 -> 233;
            case 66 -> 24;
            case 67 -> 125;
            case 68 -> 73;
            case 69 -> 222;
            case 70 -> 51;
            case 71 -> 177;
            case 72 -> 35;
            case 73 -> 7;
            case 74 -> 14;
            case 75 -> 221;
            case 76 -> 143;
            case 77 -> 207;
            case 78 -> 1;
            case 79 -> 41;
            case 80 -> 8;
            case 81 -> 203;
            case 82 -> 167;
            case 83 -> 129;
            case 84 -> 52;
            case 85 -> 244;
            case 86 -> 132;
            case 87 -> 225;
            case 88 -> 75;
            case 89 -> 114;
            case 90 -> 200;
            case 91 -> 126;
            case 92 -> 112;
            case 93 -> 228;
            case 94 -> 76;
            case 95 -> 197;
            case 96 -> 231;
            case 97 -> 62;
            case 98 -> 108;
            case 99 -> 238;
            case 100 -> 219;
            case 101 -> 216;
            case 102 -> 117;
            case 103 -> 158;
            case 104 -> 211;
            case 105 -> 240;
            case 106 -> 164;
            case 107 -> 91;
            case 108 -> 36;
            case 109 -> 70;
            case 110 -> 82;
            case 111 -> 74;
            case 112 -> 84;
            case 113 -> 68;
            case 114 -> 251;
            case 115 -> 254;
            case 116 -> 181;
            case 117 -> 229;
            case 118 -> 194;
            case 119 -> 178;
            case 120 -> 65;
            case 121 -> 243;
            case 122 -> 153;
            case 123 -> 59;
            case 124 -> 149;
            case 125 -> 237;
            case 126 -> 60;
            case 127 -> 223;
            case 128 -> 252;
            case 129 -> 220;
            case 130 -> 182;
            case 131 -> 32;
            case 132 -> 180;
            case 133 -> 56;
            case 134 -> 123;
            case 135 -> 163;
            case 136 -> 88;
            case 137 -> 118;
            case 138 -> 111;
            case 139 -> 40;
            case 140 -> 162;
            case 141 -> 224;
            case 142 -> 11;
            case 143 -> 66;
            case 144 -> 104;
            case 145 -> 174;
            case 146 -> 230;
            case 147 -> 103;
            case 148 -> 187;
            case 149 -> 121;
            case 150 -> 147;
            case 151 -> 241;
            case 152 -> 29;
            case 153 -> 176;
            case 154 -> 95;
            case 155 -> 79;
            case 156 -> 20;
            case 157 -> 246;
            case 158 -> 151;
            case 159 -> 33;
            case 160 -> 135;
            case 161 -> 71;
            case 162 -> 30;
            case 163 -> 170;
            case 164 -> 157;
            case 165 -> 185;
            case 166 -> 168;
            case 167 -> 90;
            case 168 -> 106;
            case 169 -> 97;
            case 170 -> 38;
            case 171 -> 77;
            case 172 -> 214;
            case 173 -> 145;
            case 174 -> 190;
            case 175 -> 192;
            case 176 -> 184;
            case 177 -> 53;
            case 178 -> 13;
            case 179 -> 83;
            case 180 -> 80;
            case 181 -> 44;
            case 182 -> 148;
            case 183 -> 142;
            case 184 -> 193;
            case 185 -> 250;
            case 186 -> 101;
            case 187 -> 12;
            case 188 -> 48;
            case 189 -> 205;
            case 190 -> 166;
            case 191 -> 39;
            case 192 -> 130;
            case 193 -> 16;
            case 194 -> 146;
            case 195 -> 124;
            case 196 -> 210;
            case 197 -> 43;
            case 198 -> 116;
            case 199 -> 6;
            case 200 -> 191;
            case 201 -> 26;
            case 202 -> 144;
            case 203 -> 17;
            case 204 -> 247;
            case 205 -> 19;
            case 206 -> 46;
            case 207 -> 122;
            case 208 -> 173;
            case 209 -> 64;
            case 210 -> 215;
            case 211 -> 171;
            case 212 -> 217;
            case 213 -> 242;
            case 214 -> 131;
            case 215 -> 72;
            case 216 -> 18;
            case 217 -> 239;
            case 218 -> 134;
            case 219 -> 249;
            case 220 -> 206;
            case 221 -> 179;
            case 222 -> 109;
            case 223 -> 102;
            case 224 -> 5;
            case 225 -> 253;
            case 226 -> 139;
            case 227 -> 107;
            case 228 -> 209;
            case 229 -> 94;
            case 230 -> 236;
            case 231 -> 183;
            case 232 -> 226;
            case 233 -> 195;
            case 234 -> 186;
            case 235 -> 28;
            case 236 -> 63;
            case 237 -> 54;
            case 238 -> 159;
            case 239 -> 140;
            case 240 -> 202;
            case 241 -> 208;
            case 242 -> 78;
            case 243 -> 198;
            case 244 -> 2;
            case 245 -> 45;
            case 246 -> 100;
            case 247 -> 34;
            case 248 -> 93;
            case 249 -> 235;
            case 250 -> 196;
            case 251 -> 81;
            case 252 -> 218;
            case 253 -> 141;
            case 254 -> 138;
            default -> 133;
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

         d[var3] = new String(var4).intern();
      }

      return d[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8479;
      if (i[var3] == null) {
         i[var3] = (int)(g[var3] ^ var1);
      }

      return i[var3];
   }

   private static final class Inner_i {
      boolean b;
      boolean A;
      float I;
      float E;
      float t;
   }

   private final class Inner_r implements SpotifyHelper_GY.Inner_i<SpotifyChooseALayout.Inner_i> {
      public SpotifyChooseALayout.Inner_i place(SpotifyHelper_GY.Inner_h<SpotifyChooseALayout.Inner_i> var1, List<SpotifyHelper_GY.Inner_h<SpotifyChooseALayout.Inner_i>> var2) {
         SpotifyChooseALayout.Inner_y var3 = SpotifyChooseALayout.this.k;
         float var4 = var3.preferred();
         float var5 = var3.L + (float)var1.M * (12.0F + var1.width() * var3.em(var4) / 64.0F / 2.0F);
         SpotifyChooseALayout.Inner_i var6 = new SpotifyChooseALayout.Inner_i();
         var6.E = var4;
         var6.I = (var5 - var3.W) / var4 + SpotifyChooseALayout.this.b * 1.6F;
         return var6;
      }

      @Override
      public boolean keeps(SpotifyHelper_GY.Inner_h<SpotifyChooseALayout.Inner_i> var1) {
         return true;
      }
   }

   private final class Inner_y implements SpotifyInstrumental.k<SpotifyChooseALayout.Inner_i> {
      float G;
      float o;
      float L;
      float x = Float.NaN;
      float W;
      float s;
      float r;
      float X;
      float U;
      float A;
      private int V = 1;
      private static final long a;

      public SpotifyChooseALayout.Inner_i place(SpotifyInstrumental.Inner_m<SpotifyChooseALayout.Inner_i> var1, List<SpotifyInstrumental.Inner_m<SpotifyChooseALayout.Inner_i>> var2) {
         long var3 = 124059889826772L;
         long var5 = var3 ^ 65494519735502L;
         var1.C = SpotifyChooseALayout.this.v && var1.t.k == SpotifyInstrumental.Inner_a.G;
         if (var1.C) {
            SpotifyChooseALayout.Inner_i var14 = new SpotifyChooseALayout.Inner_i();
            var14.A = true;
            return var14;
         } else {
            long var7 = (long)var1.t.x * 7919L + (long)(SpotifyChooseALayout.this.F.clock() * 10.0F);
            if (SpotifyChooseALayout.this.G.inSky()) {
               return this.l(var5, var1, (List<SpotifyInstrumental.Inner_m>)(Object)var2, var7);
            } else {
               int var9 = 0;
               if (var1.t.k == SpotifyInstrumental.Inner_a.G) {
                  this.V = -this.V;
                  var9 = this.V;
               }

               float var10 = this.preferred();
               float var11 = var1.t.c * this.em(var10);
               float var12 = var9 == 0 ? this.L : this.L + (float)var9 * (12.0F + var11 / 2.0F);
               var12 = Math.clamp(var12, this.G + var11 / 2.0F, Math.max(this.G + var11 / 2.0F, this.o - var11 / 2.0F));
               SpotifyChooseALayout.Inner_i var13 = new SpotifyChooseALayout.Inner_i();
               var13.E = var10;
               var13.I = (var12 - this.W) / var10 + SpotifyChooseALayout.this.b * 1.6F;
               return var13;
            }
         }
      }

      float preferred() {
         return Math.clamp(0.7F - (SpotifyChooseALayout.this.G.L.floatValue() - 3.0F) * 0.03F, 0.4F, 0.75F);
      }

      private SpotifyChooseALayout.Inner_i l(long var1, SpotifyInstrumental.Inner_m var3, List<SpotifyInstrumental.Inner_m> var4, long var5) {
         SpotifyChooseALayout.Inner_i var8 = new SpotifyChooseALayout.Inner_i();
         var8.b = true;
         byte var7 = 0;
         float var9 = Float.NEGATIVE_INFINITY;
         float[] var10 = new float[]{0.32F, 0.52F, 0.72F};
         float var11 = var3.t.c * this.A / 2.0F + 12.0F;
         float var12 = this.o - this.G - 2.0F * var11;
         int var13 = 0;

         while (true) {
            if (var13 < var10.length) {
               int var10000 = var7;
               if (var1 >= 1L) {
                  if (var7 != 0) {
                     break;
                  }

                  var10000 = 0;
               }

               int var14 = var10000;

               label147: {
                  while (true) {
                     if (var14 < 5) {
                        var10000 = var7;
                        if (var1 < 1L) {
                           break label147;
                        }

                        if (var7 != 0) {
                           break;
                        }

                        float var20 = var12;

                        label141: {
                           label140:
                           while (true) {
                              float var21 = 0.0F;
                              label91: {
                                 if (var7 == 0) {
                                    float var10001 = 0.0F;
                                    if (var1 > 1L) {
                                       if (var20 < 0.0F) {
                                          var21 = (this.G + this.o) / 2.0F;
                                          break label91;
                                       }

                                       var20 = this.G;
                                       var10001 = var11;
                                    }

                                    var20 += var10001;
                                 }

                                 var21 = var20 + var12 * (float)var14 / 4.0F;
                              }

                              float var15;
                              float var16;
                              label96: {
                                 var15 = var21;
                                 var16 = (dev.purxiy.features.spotify.SpotifyISO885912.hash(var5 + (long)var13 * a + (long)var14) - 0.5F) * 0.3F
                                    - Math.abs(var10[var13] - 0.52F) * 0.4F;
                                 float var22 = this.x;
                                 if (var7 == 0) {
                                    if (Float.isNaN(this.x)) {
                                       break label96;
                                    }

                                    var22 = var16 + Math.min(1.0F, Math.abs(var15 - this.x) / Math.max(1.0F, (this.o - this.G) * 0.4F));
                                 }

                                 var16 = var22;
                              }

                              for (SpotifyInstrumental.Inner_m var18 : var4) {
                                 float var26 = 0.0F;
                                 var10000 = var7;
                                 if (var1 <= 0L) {
                                    break label141;
                                 }

                                 if (var7 != 0) {
                                    break label140;
                                 }

                                 label134: {
                                    label160: {
                                       Object var24 = var18;
                                       byte var27 = var7;
                                       if (var1 >= 1L) {
                                          if (var7 == 0) {
                                             if (var18.Z == null) {
                                                break label160;
                                             }

                                             var24 = var18;
                                          }

                                          var27 = var7;
                                       }

                                       if (var27 == 0) {
                                          var10000 = ((((SpotifyInstrumental.Inner_m)var24).leaving()) ? 1 : 0);
                                          if (var1 < 1L) {
                                             break label134;
                                          }

                                          if (var10000 != 0) {
                                             break label160;
                                          }

                                          var24 = var18.Z;
                                       }

                                       label162: {
                                          var26 = ((SpotifyChooseALayout.Inner_i)var24).t;
                                          if (var1 >= 1L) {
                                             if (var7 != 0) {
                                                break label162;
                                             }

                                             var26 = Math.abs(((SpotifyChooseALayout.Inner_i)var24).t - var10[var13]);
                                          }

                                          float var28;
                                          var10000 = (var28 = var26 - 0.18F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
                                          if (var1 <= 1L) {
                                             break label134;
                                          }

                                          if (var10000 >= 0) {
                                             break label160;
                                          }

                                          var26 = var16 - 0.6F;
                                       }

                                       var16 = var26;
                                    }

                                    var10000 = var7;
                                 }

                                 if (var10000 != 0) {
                                    break;
                                 }
                              }

                              var20 = var16;
                              if (var1 >= 1L) {
                                 label83: {
                                    if (var7 == 0) {
                                       if (!(var16 > var9)) {
                                          break label83;
                                       }

                                       var20 = var16;
                                    }

                                    var9 = var20;
                                    var8.t = var10[var13];
                                    var8.I = var15 - this.W + SpotifyChooseALayout.this.b * 0.3F;
                                 }

                                 var14++;
                                 break;
                              }
                           }

                           var10000 = var7;
                        }

                        if (var10000 == 0) {
                           continue;
                        }
                     }

                     if (var1 > 1L) {
                        var13++;
                     }
                     break;
                  }

                  var10000 = var7;
               }

               if (var10000 == 0) {
                  continue;
               }
            }

            if (var1 >= 1L) {
               this.x = this.W + var8.I - SpotifyChooseALayout.this.b * 0.3F;
            }
            break;
         }

         return var8;
      }

      @Override
      public boolean keeps(SpotifyInstrumental.Inner_m<SpotifyChooseALayout.Inner_i> var1, float var2) {
         return true;
      }

      float em(float var1) {
         return this.U * (0.55F + 0.45F * var1 / 0.63F);
      }

      static {
         long var0 = 115006966782359L;
         long var10002 = 115006966782354L ^ var0;
         byte var10001 = -1;
         a = var10002;
      }
   }
}
