package dev.purxiy.features.spotify;

import java.util.Locale;
import javax.annotation.Nullable;

final class SpotifyPause {
   static final float N = 216.0F;
   static final float I = 9.0F;
   static final float o = 46.0F;
   static final float E = 25.0F;
   private static final float a = 65.0F;
   private static final float y = 11.5F;
   private static final float J = 27.0F;
   private static final float q = 49.0F;
   private static final float b = 72.5F;
   private static final float h = 30.0F;
   private static final float z = 56.0F;
   private static final float G = 83.0F;
   private static final float u = 110.0F;
   private static final float c = 136.0F;
   private static final float K = 157.0F;
   private static final float g = 167.0F;
   private static final float m = 205.0F;
   private static final float A = 10.5F;
   @Nullable
   private static dev.purxiy.gfx.texture.TextureTexture d;
   private final dev.purxiy.core.asset.AssetHelper_O[] W = new dev.purxiy.core.asset.AssetHelper_O[SpotifyPause.x.values().length];
   private final dev.purxiy.core.asset.AssetHelper_O[] f = new dev.purxiy.core.asset.AssetHelper_O[SpotifyPause.x.values().length];
   private final dev.purxiy.core.asset.AssetHelper_O l = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O Z = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O w = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private int t = Integer.MIN_VALUE;
   private int j = 1;
   private boolean i;
   private boolean D;
   private double H = -1.0;
   private float r = -1.0F;
   private float M = 89.0F;
   private float X = 100.0F;
   private static final String[] e;
   private static final String[] k;
   private static final long[] n;
   private static final Integer[] p;

   SpotifyPause() {
      for (int var1 = 0; var1 < this.W.length; var1++) {
         this.W[var1] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
         this.f[var1] = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      }
   }

   static float height(float var0) {
      return 64.0F + 25.0F * var0;
   }

   void render(dev.purxiy.gfx.GfxAlphaDepth var1, SpotifyHelper_A var2, SpotifyPause.Inner_d var3, float var4, float var5, float var6, float var7, float var8) {
      boolean var27 = false;
      long var9 = 15301446172476L;
      long var11 = var9 ^ 132816270583844L;
      long var13 = var9 ^ 122857810368160L;
      long var15 = var9 ^ 9451690516136L;
      long var17 = var9 ^ 44021703454944L;
      long var19 = var9 ^ 10085341317113L;
      SpotifyHelper_A.Inner_u var21 = var2.track();
      if (var21 != null) {
         float var22 = dev.purxiy.core.asset.AssetMode.HOVER.dt(var7);
         SpotifyPause.x var23 = Float.isNaN(var5) ? SpotifyPause.x.O : this.hitAt(var5, var6, var4, var2, var3);

         for (SpotifyPause.x _f_var27 : SpotifyPause.x.values()) {
            boolean var28 = _f_var27 == var23 || _f_var27 == SpotifyPause.x.F && this.i || _f_var27 == SpotifyPause.x.L && this.D;
            this.W[_f_var27.ordinal()].target(var28 ? 1.0F : 0.0F).update(var22);
            this.f[_f_var27.ordinal()].update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var7));
         }

         float var30 = this.Z.target(var2.playing() ? 0.0F : 1.0F).update(var22);
         if (var2.skips() != this.t) {
            if (this.t != Integer.MIN_VALUE) {
               this.w.snap(1.0F).target(0.0F);
               this.j = var2.skipDirection();
            }

            this.t = var2.skips();
         }

         float var31 = this.w.update(dev.purxiy.core.asset.AssetMode.MENU.dt(var7) * 0.9F);
         int var32 = var3.g ? var2.accent() : dev.purxiy.ui.theme.ThemePalette.PURPLE;
         int var33 = var3.g ? dev.purxiy.gfx.GfxHelper_L.shade(var32, -0.3F) : dev.purxiy.ui.theme.ThemePalette.INDIGO;
         int var34 = var3.g ? dev.purxiy.gfx.GfxHelper_L.shade(var32, 0.12F) : dev.purxiy.ui.theme.ThemePalette.MAGENTA;
         float var29 = var3.y ? 65.0F : 11.0F;
         if (var3.y) {
            this.h(var15, var1, var2, var32, var30, var31);
         }

         var1.pushAlpha(1.0F - 0.85F * var31);
         var1.push();
         var1.translate(var31 * 9.0F * (float)this.j, 0.0F);
         this.X(var1, var11, var2, var3, var29, var8);
         var1.pop();
         var1.popAlpha();
         if (var3.V) {
            this.q(var1, var2, var33, var17, var34);
         }

         this.f(var1, var2, var13, var3, var29, var33, var34, var30);
         if (var4 > 0.01F) {
            var1.pushAlpha(Math.min(1.0F, var4 * 1.25F));
            this.l(var1, var19, var2, var4, var32, var33, var34);
            var1.popAlpha();
         }
      }
   }

   private void h(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, SpotifyHelper_A var4, int var5, float var6, float var7) {
      int var8;
      int var9;
      int var10;
      boolean var17;
      float var18;
      float var19;
      float var20;
      float var21;
      int var22;
      dev.purxiy.gfx.texture.TextureTexture var23;
      dev.purxiy.gfx.texture.TextureTexture var24;
      float var25;
      int var26;
      label89: {
         long var10001 = var1 ^ 126929416558926L;
         var8 = (int)((var1 ^ 126929416558926L) >>> 48);
         var9 = (int)((var1 ^ 126929416558926L) << 16 >>> 32);
         var10 = (int)(var10001 << 48 >>> 48);
         var18 = 46.0F * (1.0F - 0.05F * var7);
         var19 = 9.0F + (46.0F - var18) / 2.0F;
         var17 = false;
         var20 = 9.0F + (46.0F - var18) / 2.0F;
         var21 = 8.0F;
         var3.glow(var19, var20, var18, var18, var21, 16.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var5, 0.26F * (1.0F - 0.6F * var6)));
         short var10010 = 23565;
         long var10011 = 8771360030890839224L ^ var1;
         var3.shadow(var19, var20, var18, var18, var21, 10.0F, 0.0F, 0.0F, 3.0F, 1426063360);
         short var32 = 17775;
         long var10002 = 3984881529916970455L ^ var1;
         var22 = dev.purxiy.gfx.GfxHelper_L.lerp(-1, dev.purxiy.ui.theme.ThemeUniforms.tint(-4344116), var6);
         var23 = var4.art();
         var24 = var4.previousArt();
         var25 = var4.artFade();
         var26 = 0;
         dev.purxiy.gfx.texture.TextureTexture var10000 = var24;
         if (!var17) {
            label82:
            if (var24 != null) {
               float var38;
               int var29 = (var38 = var25 - 1.0F) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
               if (!var17) {
                  if (var29 >= 0) {
                     break label82;
                  }

                  var3.image(var24, var19, var20, var18, var18, var21, var22);
                  var29 = 1;
               }

               var26 = var29;
               if (!var17) {
                  break label89;
               }
            }

            var10000 = var23;
         }

         if (var10000 == null || var25 < 1.0F) {
            float var36;
            label69: {
               label68:
               if (var25 < 1.0F) {
                  dev.purxiy.gfx.texture.TextureTexture var10007 = var24;
                  if (!var17) {
                     if (var24 != null) {
                        break label68;
                     }

                     var10007 = var23;
                  }

                  if (var10007 != null) {
                     var36 = 1.0F;
                     break label69;
                  }
               }

               var36 = 1.0F;
            }

            float var11 = var36;
            this.V(var3, (char)var8, var4, var19, var9, var20, var18, var21, var11, (char)var10);
            var26 = 1;
         }
      }

      float var31;
      label91: {
         float var33;
         label92: {
            label56: {
               dev.purxiy.gfx.texture.TextureTexture var30 = var23;
               if (!var17) {
                  if (var23 != null) {
                     var3.pushAlpha(var26 != 0 ? var25 : 1.0F);
                     var3.image(var23, var19, var20, var18, var18, var21, var22);
                     var3.popAlpha();
                     if (!var17) {
                        break label56;
                     }
                  }

                  var30 = var24;
               }

               if (var30 != null) {
                  var31 = var25;
                  var33 = 1.0F;
                  if (var17) {
                     break label92;
                  }

                  if (var25 < 1.0F) {
                     var3.pushAlpha(var25);
                     this.V(var3, (char)var8, var4, var19, var9, var20, var18, var21, 1.0F, (char)var10);
                     var3.popAlpha();
                  }
               }
            }

            short var37 = 10038;
            long var10008 = 6614409241057146776L ^ var1;
            var3.roundRectOutline(var19, var20, var18, var18, var21, 1.0F, 486539263);
            var31 = var6;
            if (var17) {
               break label91;
            }

            var33 = 0.01F;
         }

         if (!(var31 > var33)) {
            return;
         }

         var31 = var19 + var18 / 2.0F;
      }

      float var27 = var31;
      float var28 = var20 + var18 / 2.0F;
      short var10004 = 26599;
      long var10005 = 2391732271929194315L ^ var1;
      var3.circle(var27, var28, 11.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-16053995), 0.55F * var6));
      int var34 = 31718940 + (char)-8192;
      int var35 = -31718940 + -((char)-8814);
      var3.icon("pause", var27, var28, 11.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.9F * var6));
   }

   private void V(dev.purxiy.gfx.GfxAlphaDepth var1, char var2, SpotifyHelper_A var3, float var4, int var5, float var6, float var7, float var8, float var9, char var10) {
      label32: {
         long var11 = (long)var2 << 48 | (long)var5 << 32 >>> 16 | (long)var10 << 48 >>> 48;
         var1.pushAlpha(var9);
         boolean var13 = false;
         dev.purxiy.gfx.GfxAlphaDepth var10000 = var1;
         if (!var13) {
            var1.roundRectGradient(
               var4,
               var6,
               var7,
               var7,
               var8,
               135.0F,
               dev.purxiy.ui.theme.ThemeUniforms.tint(a(3492, 3655832560271328350L ^ var11)),
               dev.purxiy.ui.theme.ThemeUniforms.tint(a(10978, 4515064498981118728L ^ var11))
            );
            var1.roundRectRadial(
               var4,
               var6,
               var7,
               var7,
               var8,
               dev.purxiy.ui.theme.ThemeUniforms.tint(a(2474, 2292460646191005771L ^ var11)),
               dev.purxiy.ui.theme.ThemeUniforms.tint(a(11727, 1195406128262358077L ^ var11))
            );
            if (var3.sample()) {
               label27: {
                  dev.purxiy.gfx.texture.TextureTexture var16 = d;
                  if (!var13) {
                     if (d != null) {
                        break label27;
                     }

                     var16 = dev.purxiy.gfx.texture.TextureTexture.load(a(254669010 - 10619, 254669010 - 20507, (int)var11));
                  }

                  d = var16;
               }

               float var14 = var7 * 0.62F;
               if (var5 < 0) {
                  return;
               }

               float var15 = var14 / d.aspect();
               var1.logo(d, var4 + (var7 - var14) / 2.0F, var6 + (var7 - var15) / 2.0F, var14, var15, -1);
               if (!var13) {
                  break label32;
               }
            }

            var10000 = var1;
         }

         var10000.icon(
            a(254669010 - 10613, -254669010 - -8080, (int)var11), var4 + var7 / 2.0F, var6 + var7 / 2.0F, var7 * 0.42F, a(19879, 1572556896755074114L ^ var11)
         );
      }

      var1.popAlpha();
   }

   private void X(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, SpotifyHelper_A var4, SpotifyPause.Inner_d var5, float var6, float var7) {
      long var10001 = var2 ^ 88353989482887L;
      int var8 = (int)((var2 ^ 88353989482887L) >>> 48);
      int var9 = (int)((var2 ^ 88353989482887L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      dev.purxiy.core.i18n.I18n.pause();

      try {
         this.Y(var1, (short)var8, var4, var5, (short)var9, var6, var10, var7);
      } finally {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   private void Y(dev.purxiy.gfx.GfxAlphaDepth var1, short var2, SpotifyHelper_A var3, SpotifyPause.Inner_d var4, short var5, float var6, int var7, float var8) {
      float var27 = 0.0F;
      float var35 = 0.0F;
      float var36 = 0.0F;
      dev.purxiy.gfx.GfxAlphaDepth var30 = null;
      long var9;
      byte var11;
      SpotifySample var13;
      String var14;
      String var32;
      label152: {
         var9 = (long)var2 << 48 | (long)var5 << 48 >>> 16 | (long)var7 << 32 >>> 32;
         SpotifyHelper_A.Inner_u var12 = var3.track();
         var13 = dev.purxiy.features.spotify.SpotifySample.get();
         var11 = 0;
         var14 = var13.shown(var12.title());
         SpotifyHelper_A.Inner_u var10001 = var12;
         if (var11 == 0) {
            var32 = var12.artist();
            if (var5 < 0) {
               break label152;
            }

            if (var32.isEmpty()) {
               var32 = var12.album();
               break label152;
            }

            var10001 = var12;
         }

         var32 = var10001.artist();
      }

      String var15 = var13.shown(var32);
      int var33 = ((var4.V) ? 1 : 0);
      if (var11 == 0) {
         var33 = var4.V ? a(23130, 3869946461014959602L ^ var9) : 0;
      }

      float var16 = 207.0F - (float)var33;
      int var10000 = var11;
      float var17 = var16 - var6;
      float var18 = 11.5F;
      float var19 = var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var14, var18);
      float var20 = 0.0F;
      if (var5 >= 0) {
         label98:
         if (var11 == 0) {
            label157: {
               float var26 = var19;
               if (var2 >= 0) {
                  if (!(var19 > var17)) {
                     break label157;
                  }

                  var26 = var19 - var17 + 10.0F;
               }

               float var21;
               float var22;
               float var24;
               label158: {
                  var21 = var26;
                  var22 = Math.max(1.2F, var21 / 20.0F);
                  float var23 = 2.6F + var22 + 1.8F + var22;
                  var24 = var8 % var23;
                  var27 = var24;
                  float var34 = 2.6F;
                  if (var11 == 0) {
                     label130: {
                        float var37;
                        var10000 = (var37 = var24 - 2.6F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
                        if (var5 >= 0) {
                           if (var10000 >= 0) {
                              break label130;
                           }

                           var20 = 0.0F;
                           if (var5 < 0) {
                              break label98;
                           }

                           var10000 = var11;
                        }

                        if (var10000 == 0) {
                           break label157;
                        }
                     }

                     var27 = var24;
                     if (var11 != 0) {
                        break label158;
                     }

                     var34 = 2.6F + var22;
                  }

                  label121: {
                     float var38;
                     var10000 = (var38 = var27 - var34) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
                     if (var7 <= 0) {
                        if (var10000 >= 0) {
                           break label121;
                        }

                        var20 = var21 * B((var24 - 2.6F) / var22);
                        if (var5 < 0) {
                           break label98;
                        }

                        var10000 = var11;
                     }

                     if (var10000 == 0) {
                        break label157;
                     }
                  }

                  var27 = var24;
               }

               label112: {
                  label162: {
                     var35 = 2.6F;
                     if (var2 >= 0) {
                        if (var11 != 0) {
                           break label112;
                        }

                        var36 = 2.6F + var22;
                        if (var5 < 0) {
                           break label162;
                        }

                        var35 = var36 + 1.8F;
                     }

                     if (var27 < var35) {
                        var20 = var21;
                        if (var5 <= 0) {
                           break label98;
                        }

                        if (var11 == 0) {
                           break label157;
                        }
                     }

                     var27 = var21;
                     var36 = 1.0F;
                  }

                  var35 = var36 - B((var24 - 2.6F - var22 - 1.8F) / var22);
               }

               var20 = var27 * var35;
            }

            var1.pushClip(var6, 7.0F, var17, 18.0F);
         }

         var10000 = ((var4.T) ? 1 : 0);
      }

      label167: {
         label164: {
            if (var11 == 0) {
               if (var10000 != 0) {
                  var1.textGlow(
                     dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
                     var14,
                     var6 - var20,
                     12.3F,
                     var18,
                     a(29659, 2259068906499673199L ^ var9),
                     dev.purxiy.gfx.font.FontMode2.LEFT,
                     dev.purxiy.gfx.font.FontMode.TOP,
                     0.0F,
                     0.6F,
                     1.8F
                  );
               }

               if (var11 != 0) {
                  break label164;
               }

               float var39;
               var10000 = (var39 = var19 - var17) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
            }

            if (var10000 > 0) {
               var30 = var1;
               if (var5 <= 0) {
                  break label167;
               }

               var1.textSweep(
                  dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
                  var14,
                  var6 - var20,
                  11.5F,
                  var18,
                  dev.purxiy.ui.theme.ThemePalette.TEXT,
                  dev.purxiy.ui.theme.ThemeUniforms.tint(a(2084, 3338941581160183693L ^ var9)),
                  var6 + var17 - 6.0F,
                  12.0F,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.TOP,
                  0.0F
               );
               if (var11 == 0) {
                  break label164;
               }
            }

            var1.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var14, var6, 11.5F, var18, dev.purxiy.ui.theme.ThemePalette.TEXT);
         }

         var30 = var1;
      }

      var30.popClip();
      byte var31 = var11;
      String var25 = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var15, 9.5F, 207.0F - var6, 0.0F);
      if (var5 > 0) {
         if (var11 != 0) {
            return;
         }

         var31 = ((var4.T) ? (byte)1 : (byte)0);
      }

      if (var31 != 0) {
         var1.textGlow(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            var25,
            var6,
            27.8F,
            9.5F,
            a(14703, 5459294029699368644L ^ var9),
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.TOP,
            0.0F,
            0.6F,
            1.8F
         );
      }

      var1.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var25, var6, 27.0F, 9.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(23339, 3187181136171017353L ^ var9)));
   }

   private void q(dev.purxiy.gfx.GfxAlphaDepth var1, SpotifyHelper_A var2, int var3, long var4, int var6) {
      float var8 = 2.2F;
      float var9 = 1.8F;
      float var10 = 12.5F;
      float var11 = 207.0F - (var8 * 4.0F + var9 * 3.0F);
      float var12 = 23.5F;
      int var13 = 0;
      boolean var7 = false;

      while (var13 < 4) {
         float var14 = Math.max(var8, var10 * var2.bar(var13));
         float var15 = var11 + (float)var13 * (var8 + var9);
         var1.roundRectGradient(var15, var12 - var14, var8, var14, var8 / 2.0F, 90.0F, dev.purxiy.gfx.GfxHelper_L.lerp(var6, -1, 0.25F), var3);
         var13++;
         if (var7) {
            break;
         }
      }
   }

   private void f(dev.purxiy.gfx.GfxAlphaDepth var1, SpotifyHelper_A var2, long var3, SpotifyPause.Inner_d var5, float var6, int var7, int var8, float var9) {
      String var34 = null;
      float var38 = 0.0F;
      boolean var10;
      double var11;
      double var31;
      label80: {
         var11 = (double)var2.duration();
         var10 = false;
         SpotifyPause var10000 = this;
         if (!var10) {
            if (!this.i) {
               var31 = var2.position();
               break label80;
            }

            var10000 = this;
         }

         var31 = var10000.H;
      }

      double var13;
      float var15;
      String var16;
      label86: {
         var13 = var31;
         var15 = 7.5F;
         var16 = time(var13);
         var31 = var11;
         label72:
         if (!var10) {
            double var45;
            int var33 = (var45 = var11 - 0.0) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
            if (var3 >= 1L) {
               if (var33 > 0) {
                  var31 = var11;
                  break label72;
               }

               var33 = -1251587430 + -13462;
            }

            var34 = a(var33, 1251587430 - 911, (int)var3);
            break label86;
         }

         var34 = time(var31);
      }

      String var17 = var34;
      short var35 = 3085;
      float var18 = var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var16, var15);
      long var10001 = 3145458664077153467L ^ var3;
      float var19 = var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var17, var15);
      int var20 = dev.purxiy.ui.theme.ThemeUniforms.tint(-7502420);
      var1.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var16, var6, 49.0F, var15, var20, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var1.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var17, 207.0F, 49.0F, var15, var20, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      float var21 = var6 + var18 + 6.0F;
      float var22 = 207.0F - var19 - 6.0F;
      float var23 = Math.max(1.0F, var22 - var21);
      dev.purxiy.core.asset.AssetHelper_O var36 = this.l;
      float var40 = this.W[SpotifyPause.x.F.ordinal()].target();
      if (!var10) {
         var40 = var40 > 0.5F ? 1.0F : 0.0F;
      }

      float var24;
      float var25;
      float var26;
      label63: {
         var24 = var36.target(var40).update(0.016F);
         var25 = 3.0F + 1.5F * var24;
         var26 = 49.0F - var25 / 2.0F;
         var31 = var11;
         if (!var10) {
            double var41 = 0.0;
            if (var3 > 1L) {
               if (!(var11 > 0.0)) {
                  var38 = 0.0F;
                  break label63;
               }

               var31 = 0.0;
               var41 = Math.min(1.0, var13 / var11);
            }

            var31 = Math.max(var31, var41);
         }

         var38 = (float)var31;
      }

      float var27 = var38;
      float var10005 = var25 / 2.0F;
      short var10006 = 26864;
      long var10007 = 3042571187741798475L ^ var3;
      var1.roundRect(var21, var26, var23, var25, var10005, 620756991);
      float var28 = Math.max(var25, var23 * var27);
      float var39 = var27;
      boolean var42 = var10;
      if (var3 >= 1L) {
         if (!var10) {
            if (var27 > 0.0F) {
               var1.glow(var21, var26, var28, var25, var25 / 2.0F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var8, 0.35F * (1.0F - var9 * 0.7F)));
               var1.roundRectGradient(var21, var26, var28, var25, var25 / 2.0F, 0.0F, var7, var8);
            }

            var39 = var24;
         }

         var42 = var10;
      }

      label54: {
         if (!var42) {
            float var43 = 0.01F;
            if (var3 >= 1L) {
               if (!(var39 > 0.01F)) {
                  break label54;
               }

               var39 = var21;
               var43 = var23 * var27;
            }

            var39 += var43;
         }

         float var29 = var39;
         float var30 = 3.8F * var24;
         float var44 = var29 - var30;
         float var10002 = 49.0F - var30;
         float var10003 = var30 * 2.0F;
         float var10004 = var30 * 2.0F;
         short var10010 = 16073;
         long var10011 = 6797202563310610027L ^ var3;
         var1.shadow(var44, var10002, var10003, var10004, var30, 6.0F, 0.0F, 0.0F, 1.0F, 1711276032);
         var1.circle(var29, 49.0F, var30, -1);
      }

      this.M = var21;
      this.X = var23;
   }

   private void l(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, SpotifyHelper_A var4, float var5, int var6, int var7, int var8) {
      Object var67 = null;
      boolean var73 = false;
      boolean var28 = false;
      String var33 = null;
      float var31 = 0.0F;
      long var9;
      boolean var11;
      float var12;
      String var59;
      int var70;
      SpotifyPause var10000;
      dev.purxiy.gfx.GfxAlphaDepth var10001;
      SpotifyPause.x var10002;
      float var10003;
      float var10004;
      var9 = var2 ^ 68120569626824L;
      var12 = 60.0F + 12.5F * var5;
      var11 = false;
      var10000 = this;
      var10001 = var1;
      var10002 = SpotifyPause.x.S;
      var10003 = 30.0F;
      var10004 = var12;
      var70 = -2006157420 - -12731;
      var59 = "shuffle";
      int var80 = 1971;
      long var10008 = 8519965981880225371L ^ var2;
      var70 = ((var4.can(32)) ? 1 : 0);
      label139:
      if (!var11) {
         this.v(var1, var10002, 30.0F, var12, "shuffle", (var70 != 0), var9, var4.shuffle(), var6);
         var10000 = this;
         var10001 = var1;
         var10002 = SpotifyPause.x.H;
         var10003 = 56.0F;
         var10004 = var12;
         int var60 = -2006157420 - -20405;
         var70 = 2006157420 - 25564;
         var80 = (int)var2;
         var59 = "skip-back";
         short var82 = 19927;
         var10008 = 3995225304251941943L ^ var2;
         if (!var4.can(8)) {
            var70 = ((var4.sample()) ? 1 : 0);
            if (var11) {
               break label139;
            }

            if ((var70 == 0)) {
               var70 = 0;
               break label139;
            }
         }

         var70 = 1;
      }

      var10000.v(var10001, var10002, var10003, var10004, var59, (var70 != 0), var9, false, var6);
      var10002 = SpotifyPause.x.I;
      int var61 = -2006157420 - -20402;
      var70 = 2006157420 - 23088;
      var80 = (int)var2;
      var73 = var4.can(4);
      label131:
      if (!var11) {
         if (!var73) {
            var73 = var4.sample();
            if (var11) {
               break label131;
            }

            if (!var73) {
               var73 = false;
               break label131;
            }
         }

         var73 = true;
      }

      label123: {
         label122: {
            this.v(var1, var10002, 110.0F, var12, "skip-forward", var73, var9, false, var6);
            SpotifyISO885916.d var27 = var4.repeat();
            if (!var11) {
               if (var27 == SpotifyISO885916.d.H) {
                  break label122;
               }

               var27 = var4.repeat();
            }

            if (var27 != SpotifyISO885916.d.r) {
               var28 = false;
               break label123;
            }
         }

         var28 = true;
      }

      boolean var13 = var28;
      var10002 = SpotifyPause.x.p;
      if (var4.repeat() == SpotifyISO885916.d.r) {
         int var62 = -2006157420 - -20407;
         var70 = -2006157420 - -8022;
         var80 = (int)var2;
         var59 = "repeat-1";
      } else {
         int var64 = -2006157420 - -20411;
         var70 = 2006157420 - 7540;
         var80 = (int)var2;
         var59 = "repeat";
      }

      short var86 = 15935;
      var10008 = 5731423007898679260L ^ var2;
      this.v(var1, var10002, 136.0F, var12, var59, var4.can(64), var9, var13, var6);
      float var14 = this.W[SpotifyPause.x.f.ordinal()].value();
      float var15 = this.f[SpotifyPause.x.f.ordinal()].value();
      float var16 = 10.5F * (1.0F + 0.08F * var14 - 0.1F * var15);
      var1.glowCircle(83.0F, var12, var16, 10.0F + 6.0F * var14, dev.purxiy.gfx.GfxHelper_L.withAlpha(var8, 0.3F + 0.25F * var14));
      float var38 = 83.0F - var16;
      float var47 = var12 - var16;
      var10003 = var16 * 2.0F;
      var10004 = var16 * 2.0F;
      byte var10010 = 55;
      long var10011 = 6450659687881411036L ^ var2;
      var1.shadow(var38, var47, var10003, var10004, var16, 6.0F, 0.0F, 0.0F, 1.5F, 1426063360);
      var1.roundRectGradient(83.0F - var16, var12 - var16, var16 * 2.0F, var16 * 2.0F, var16, 135.0F, var7, var8);
      float var39 = 83.0F - var16;
      float var48 = var12 - var16;
      var10003 = var16 * 2.0F;
      var10004 = var16 * 2.0F;
      short var76 = 14901;
      long var87 = 5305921255908881364L ^ var2;
      var86 = 5976;
      var10008 = 8216837451881848495L ^ var2;
      short var93 = 1366;
      long var10009 = 3517634547889933500L ^ var2;
      short var94 = 29169;
      long var95 = 8368570516361639943L ^ var2;
      var1.roundRectCorners(var39, var48, var10003, var10004, var16, 872415231, 285212671, 16777215, 16777215);
      String var41;
      if (var4.playing()) {
         int var40 = -2006157420 - -20427;
         int var49 = 2006157420 - 13958;
         int var56 = (int)var2;
         var41 = "pause";
      } else {
         var41 = a(-2006157420 - -20421, 2006157420 - 3062, (int)var2);
      }

      var1.icon(var41, 83.0F + (var4.playing() ? 0.0F : 0.7F), var12, 10.5F * (1.0F - 0.08F * var15), -1);
      float var17 = var4.volume();
      float var96;
      int var29 = (var96 = var17 - 0.0F) == 0.0F ? 0 : (var96 < 0.0F ? -1 : 1);
      if (!var11) {
         var29 = var29 >= 0 ? 1 : 0;
      }

      int var18;
      float var19;
      label142: {
         var18 = var29;
         var19 = this.W[SpotifyPause.x.X.ordinal()].value();
         int var30 = var18;
         if (!var11) {
            if (var18 == 0) {
               int var35 = -2006157420 - -20410;
               int var44 = 2006157420 - 15854;
               int var52 = (int)var2;
               var33 = "volume-2";
               break label142;
            }

            var30 = ((var4.muted()) ? 1 : 0);
         }

         label107: {
            label143: {
               if (!var11) {
                  if (var30 != 0) {
                     break label107;
                  }

                  var31 = var17;
                  if (var11) {
                     break label143;
                  }

                  float var97;
                  var30 = (var97 = var17 - 0.001F) == 0.0F ? 0 : (var97 < 0.0F ? -1 : 1);
               }

               if (var30 <= 0) {
                  break label107;
               }

               var31 = var17;
            }

            if (var31 < 0.5F) {
               int var32 = -2006157420 - -20406;
               int var42 = -2006157420 - -21588;
               int var50 = (int)var2;
               var33 = "volume-1";
            } else {
               var33 = a(-2006157420 - -20397, -2006157420 - -15094, (int)var2);
            }
            break label142;
         }

         int var34 = -2006157420 - -20400;
         int var43 = -2006157420 - -19471;
         int var51 = (int)var2;
         var33 = "volume-x";
      }

      String var20;
      label94: {
         var20 = var33;
         int var65 = var18;
         if (!var11) {
            if (var18 != 0) {
               short var68 = 3959;
               long var78 = 4721139934900586126L ^ var2;
               var67 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-4936494), -1, var19);
               break label94;
            }

            short var66 = 9925;
            long var77 = 5329631116370161461L ^ var2;
            var65 = 1719432601;
         }

         var67 = dev.purxiy.ui.theme.ThemeUniforms.tint(var65);
      }

      var1.icon(var20, 157.0F, var12, 11.0F, ((Integer)var67).intValue());
      float var21 = this.W[SpotifyPause.x.L.ordinal()].value();
      float var22 = 3.0F + 1.2F * var21;
      float var23 = 38.0F;
      float var53 = var12 - var22 / 2.0F;
      float var69 = var22 / 2.0F;
      var76 = 24925;
      long var89 = 3970625715474950305L ^ var2;
      var1.roundRect(167.0F, var53, var23, var22, var69, 620756991);
      int var36 = var18;
      if (!var11) {
         if (var18 == 0) {
            return;
         }

         var36 = ((var4.muted()) ? 1 : 0);
      }

      float var24 = var36 != 0 ? 0.0F : var17;
      float var25 = Math.max(var22, var23 * var24);
      var1.roundRectGradient(167.0F, var12 - var22 / 2.0F, var25, var22, var22 / 2.0F, 0.0F, var7, var8);
      float var37 = var21;
      if (!var11) {
         if (!(var21 > 0.01F)) {
            return;
         }

         var37 = 3.4F * var21;
      }

      float var26 = var37;
      var1.circle(167.0F + var23 * var24, var12, var26, -1);
   }

   private void v(dev.purxiy.gfx.GfxAlphaDepth var1, SpotifyPause.x var2, float var3, float var4, String var5, boolean var6, long var7, boolean var9, int var10) {
      boolean var11 = false;
      float var12 = var6 ? this.W[var2.ordinal()].value() : 0.0F;
      float var13 = this.f[var2.ordinal()].value();
      float var14 = 11.5F * (1.0F + 0.1F * var12 - 0.12F * var13);
      float var21;
      int var10000 = (var21 = var12 - 0.01F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
      byte var10001 = 0;
      if (var7 > 0L) {
         if (true) {
            if (var10000 > 0) {
               var1.circle(var3, var4, 9.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F * var12));
            }

            var10000 = ((var6) ? 1 : 0);
         }

         var10001 = 0;
      }

      label57: {
         if (var7 > 0L) {
            if (var10001 == 0) {
               if (var10000 == 0) {
                  short var18 = 29677;
                  long var20 = 3902891809568602825L ^ var7;
                  var10000 = dev.purxiy.ui.theme.ThemeUniforms.tint(1434219929);
                  break label57;
               }

               var10000 = ((var9) ? 1 : 0);
            }

            var10001 = 0;
         }

         if (var7 >= 0L) {
            if (var10001 == 0) {
               if (var10000 != 0) {
                  var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(var10, -1, 0.2F + 0.3F * var12);
                  break label57;
               }

               short var16 = 12497;
               long var19 = 7389104239068838381L ^ var7;
               var10000 = dev.purxiy.ui.theme.ThemeUniforms.tint(-4936494);
            }

            var10001 = -1;
         }

         var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(var10000, var10001, var12);
      }

      int var15 = var10000;
      var1.icon(var5, var3, var4, var14, var15);
      if (var9 && var6) {
         var1.circle(var3, var4 + 8.5F, 1.2F, var10);
      }
   }

   SpotifyPause.x hitAt(float var1, float var2, float var3, SpotifyHelper_A var4, SpotifyPause.Inner_d var5) {
      if (!(var1 < 0.0F) && !(var1 > 216.0F) && !(var2 < 0.0F) && !(var2 > height(var3))) {
         if (var3 > 0.6F) {
            float var6 = 60.0F + 12.5F * var3;
            if (Math.abs(var2 - var6) <= 11.0F) {
               if (Math.abs(var1 - 83.0F) <= 12.5F) {
                  return SpotifyPause.x.f;
               }

               for (Object[] var10 : new Object[][]{{SpotifyPause.x.S, 30.0F}, {SpotifyPause.x.H, 56.0F}, {SpotifyPause.x.I, 110.0F}, {SpotifyPause.x.p, 136.0F}, {SpotifyPause.x.X, 157.0F}}) {
                  if (Math.abs(var1 - (Float)var10[1]) <= 10.0F) {
                     return (SpotifyPause.x)var10[0];
                  }
               }

               if (var1 >= 163.0F && var1 <= 209.0F) {
                  return SpotifyPause.x.L;
               }
            }
         }

         if (Math.abs(var2 - 49.0F) <= 6.0F && var1 >= this.M - 5.0F && var1 <= this.M + this.X + 5.0F && var4.can(16)) {
            return SpotifyPause.x.F;
         } else {
            return var5.y && var1 >= 9.0F && var1 <= 55.0F && var2 >= 9.0F && var2 <= 55.0F ? SpotifyPause.x.y : SpotifyPause.x.O;
         }
      } else {
         return SpotifyPause.x.O;
      }
   }

   boolean down(float var1, float var2, float var3, SpotifyHelper_A var4, SpotifyPause.Inner_d var5) {
      long var6 = 27132175859952L;
      long var8 = var6 ^ 91595506889355L;
      SpotifyPause.x var10 = this.hitAt(var1, var2, var3, var4, var5);
      switch (var10) {
         case O:
            return false;
         case y:
         case f:
            var4.togglePlay();
            break;
         case S:
            if (!var4.can(32)) {
               return true;
            }

            var4.toggleShuffle();
            break;
         case H:
            var4.previous();
            break;
         case I:
            var4.next();
            break;
         case p:
            if (!var4.can(64)) {
               return true;
            }

            var4.cycleRepeat();
            break;
         case X:
            if (var4.volume() < 0.0F) {
               return true;
            }

            var4.toggleMute();
            break;
         case L:
            if (var4.volume() < 0.0F) {
               return true;
            }

            this.D = true;
            this.X(var1, var8, var4);
            return true;
         case F:
            this.i = true;
            this.H = this.J(var1, var4);
            dev.purxiy.loader.fabric.FabricListener_W.play("CLICK", 1.1F, 0.6F);
            return true;
      }

      this.f[var10.ordinal()].impulse(14.0F);
      int var11 = 867421260 + 29475;
      int var12 = 867421260 + (char)-29058;
      int var13 = (int)var6;
      dev.purxiy.loader.fabric.FabricListener_W.play("CLICK", var10 != SpotifyPause.x.f && var10 != SpotifyPause.x.y ? 1.12F : 1.0F, 0.75F);
      return true;
   }

   void drag(float var1, float var2, SpotifyHelper_A var3) {
      long var4 = 110025856630187L;
      long var6 = var4 ^ 52718207717328L;
      if (this.i) {
         this.H = this.J(var1, var3);
      } else if (this.D) {
         this.X(var1, var6, var3);
      }
   }

   void up(float var1, float var2, SpotifyHelper_A var3) {
      if (this.i) {
         if (!Float.isNaN(var1)) {
            this.H = this.J(var1, var3);
         }

         var3.seek(this.H);
         dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.05F, 0.7F);
      }

      this.i = false;
      this.D = false;
      this.H = -1.0;
   }

   boolean scroll(float var1, float var2, double var3, float var5, SpotifyHelper_A var6, SpotifyPause.Inner_d var7, float var8) {
      long var9 = 100558949887385L;
      long var11 = var9 ^ 102091074468763L;
      SpotifyPause.x var13 = this.hitAt(var1, var2, var5, var6, var7);
      if ((var13 == SpotifyPause.x.L || var13 == SpotifyPause.x.X) && var6.volume() >= 0.0F) {
         var6.setVolume(var6.volume() + (float)Math.signum(var3) * var8);
         this.t(var11, var6);
         return true;
      } else if (var13 == SpotifyPause.x.F) {
         var6.seek(var6.position() + Math.signum(var3) * 5000.0);
         dev.purxiy.loader.fabric.FabricListener_W.play("SLIDER_TICK", 1.0F, 0.6F);
         return true;
      } else {
         return false;
      }
   }

   boolean busy() {
      return this.i || this.D;
   }

   @Nullable
   String hint(float var1, float var2, float var3, SpotifyHelper_A var4, SpotifyPause.Inner_d var5) {
      long var6 = 119375147760028L;

      return switch (this.hitAt(var1, var2, var3, var4, var5)) {
         case O -> null;
         default -> {
            int var10 = 826658490 + (char)-18590;
            int var12 = 826789560 - (char)-1028;
            int var14 = (int)var6;
            yield "Click to control your music  ·  Drag the card to move it";
         }
         case X, L -> {
            int var9 = 826658490 + (char)-18617;
            int var11 = 826658490 + (char)-2784;
            int var13 = (int)var6;
            yield "Drag or scroll to change the volume  ·  Click the speaker to mute";
         }
         case F -> {
            yield "Click or drag to jump  ·  Scroll to skip 5 seconds";
         }
      };
   }

   private double J(float var1, SpotifyHelper_A var2) {
      float var3 = (var1 - this.M) / Math.max(1.0F, this.X);
      return (double)(Math.max(0.0F, Math.min(1.0F, var3)) * (float)var2.duration());
   }

   private void X(float var1, long var2, SpotifyHelper_A var4) {
      long var5 = var2 ^ 83905748411513L;
      float var7 = Math.max(0.0F, Math.min(1.0F, (var1 - 167.0F) / 38.0F));
      var7 = (float)Math.round(var7 * 100.0F) / 100.0F;
      var4.setVolume(var7);
      this.t(var5, var4);
   }

   private void t(long var1, SpotifyHelper_A var3) {
      boolean var4 = false;
      int var10000 = 0;
      float var5 = (float)Math.round(var3.volume() * 20.0F) / 20.0F;
      if (var1 >= 1L) {
         if (true) {
            if (var5 == this.r) {
               return;
            }

            this.r = var5;
         }

         var10000 = -632937030 - -((char)-31791);
      }

      dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000, 632937030 - (char)-12827, (int)var1), 0.85F + 0.45F * var5, 0.8F);
   }

   static String time(double var0) {
      long var2 = 87290009483232L;
      long var4 = Math.max(0L, (long)(var0 / 1000.0));
      String var10000;
      if (var4 >= 3600L) {
         var10000 = String.format(Locale.ROOT, "%d:%02d:%02d", var4 / 3600L, var4 / 60L % 60L, var4 % 60L);
      } else {
         int var6 = -905824770 + -((char)-21117);
         int var7 = 905824770 + (char)-20045;
         int var8 = (int)var2;
         var10000 = String.format(Locale.ROOT, "%d:%02d", var4 / 60L, var4 % 60L);
      }

      return var10000;
   }

   private static float B(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }
   static {
      String[] var13 = new String[25];
      int var11 = 0;
      String var10 = "¹U|ä(û\bMaz9{C ù\u0005\u0084º\u009c\u008b\u0095\u000b½uÀÍ\u0085ý \u0099+©¬\b\tsj êc\u009fÍ\bÑüé\u008a\t5n4\t0\u009du'\u007f\"¤cp\u0017Hâ\u008c\u0003+2yc\u000b\u0014;uï%\u001bãÏ,gM8FÜ\u0005é\u000bX\u0005\u0098\f\\ÏømÎo\u009c_¤±\u009d§8ùµzÖØ/ËÄa~\u0085\u0016\u009c±l¤(îö$\u008c\u0015\u0002ô\u0011\u0094\u0086T\u0095Û±øî\u0093ÒCõ\u0090\u00105\u009d®\u009cj½³\u0093ç\nyÈ\u009e\u001cóù\u008c\bà¼Ï\u0082Í4ö]\u000bºø |\u0099Ë#_[q¢\u0005HL½Ùq\b5\ru´\u009aò\u001cÏ\fô1\"\t±HÆ-×ï«\u0017\u0005µ\u0094ºNQ\u0007/9Y\bÞh+\u0005ÞÍnþ%2\u001aÿ\u0006\u009fW\u0006!üDÀ<)\u0006êUÔw\u0090\u0007\u0082éÚ¡ÏÒ ÷áß\u009e¬ßì´t&½\u008c!_\u009a\u0002=báÐ\"¡\u0000\u008e\u0007\nø.þÀÃu\u0005HÉl]\u001e\u0004OLñó";
      int var12 = "¹U|ä(û\bMaz9{C ù\u0005\u0084º\u009c\u008b\u0095\u000b½uÀÍ\u0085ý \u0099+©¬\b\tsj êc\u009fÍ\bÑüé\u008a\t5n4\t0\u009du'\u007f\"¤cp\u0017Hâ\u008c\u0003+2yc\u000b\u0014;uï%\u001bãÏ,gM8FÜ\u0005é\u000bX\u0005\u0098\f\\ÏømÎo\u009c_¤±\u009d§8ùµzÖØ/ËÄa~\u0085\u0016\u009c±l¤(îö$\u008c\u0015\u0002ô\u0011\u0094\u0086T\u0095Û±øî\u0093ÒCõ\u0090\u00105\u009d®\u009cj½³\u0093ç\nyÈ\u009e\u001cóù\u008c\bà¼Ï\u0082Í4ö]\u000bºø |\u0099Ë#_[q¢\u0005HL½Ùq\b5\ru´\u009aò\u001cÏ\fô1\"\t±HÆ-×ï«\u0017\u0005µ\u0094ºNQ\u0007/9Y\bÞh+\u0005ÞÍnþ%2\u001aÿ\u0006\u009fW\u0006!üDÀ<)\u0006êUÔw\u0090\u0007\u0082éÚ¡ÏÒ ÷áß\u009e¬ßì´t&½\u008c!_\u009a\u0002=báÐ\"¡\u0000\u008e\u0007\nø.þÀÃu\u0005HÉl]\u001e\u0004OLñó"
         .length();
      char var9 = 6;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 9;
                     case 1 -> 103;
                     case 2 -> 38;
                     case 3 -> 14;
                     case 4 -> 124;
                     case 5 -> 27;
                     default -> 45;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     e = var13;
                     k = new String[25];
                     long var0 = 63747357804308L;
                     long[] var6 = new long[30];
                     int var3 = 0;
                     String var4 = "\u0098ç\u00adDZ ÝÔ;Ê\u0013êóï\u0015\u008d4ó9côa\u0004s\u007fl|²Yx\u0088ã#*6Sðç(\u008f\"Oó¼ú\\ØÞÇu\rëÔ\u008bÄ`G/p-·Àîç$<\\Mû\u0092e}Koñ\u009d\u0099ñ\u008fOØ\u0097bÍ©Ælm\bv\u009b$³vMùms\u0090\u0088\u00ad\u001b*&Lº\u0089ÿÉv\u0087v\u0095%\u0003s\u0017\u0087¸)Þª´fv\u0086^\u0081\u001b§\u009co¦\u0090±ªÖ\u008fº*ÖpE\u009b9ö'¶2\u0092L\u0092H\u0007\u008bÇ\u0094è6\rî½±×'Ê0I^kñ\u0016\u001c+à\u0016¸\u0014@sÓ^Åäb\u0080\u007f¬K\u008b¿\u009f¢¨·&ÿd{îË=\u009cÌÝ©óúØm\u0081ºÆ7¡< S÷\f%¿\u0088M";
                     int var5 = "\u0098ç\u00adDZ ÝÔ;Ê\u0013êóï\u0015\u008d4ó9côa\u0004s\u007fl|²Yx\u0088ã#*6Sðç(\u008f\"Oó¼ú\\ØÞÇu\rëÔ\u008bÄ`G/p-·Àîç$<\\Mû\u0092e}Koñ\u009d\u0099ñ\u008fOØ\u0097bÍ©Ælm\bv\u009b$³vMùms\u0090\u0088\u00ad\u001b*&Lº\u0089ÿÉv\u0087v\u0095%\u0003s\u0017\u0087¸)Þª´fv\u0086^\u0081\u001b§\u009co¦\u0090±ªÖ\u008fº*ÖpE\u009b9ö'¶2\u0092L\u0092H\u0007\u008bÇ\u0094è6\rî½±×'Ê0I^kñ\u0016\u001c+à\u0016¸\u0014@sÓ^Åäb\u0080\u007f¬K\u008b¿\u009f¢¨·&ÿd{îË=\u009cÌÝ©óúØm\u0081ºÆ7¡< S÷\f%¿\u0088M"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    n = var6;
                                    p = new Integer[30];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "ÒH\u0010ú´4j8µ\u00adóß¿Þ+ð";
                                 var5 = "ÒH\u0010ú´4j8µ\u00adóß¿Þ+ð".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "$H.°\u0010(öÍSùççv°eAà\u0010E\u0094dód¿Åò.cê\u0011\u0011\u0014mÔ±\u0010\u001d\u0096E\u000b\u0015\u008b\u008a1yëåë\u0081RH\u0019\u0093\u0084\n\u001a_h¤¤ö¡-êÙ\u0003¡ë¯";
                  var12 = "$H.°\u0010(öÍSùççv°eAà\u0010E\u0094dód¿Åò.cê\u0011\u0011\u0014mÔ±\u0010\u001d\u0096E\u000b\u0015\u008b\u008a1yëåë\u0081RH\u0019\u0093\u0084\n\u001a_h¤¤ö¡-êÙ\u0003¡ë¯"
                     .length();
                  var9 = 'A';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 32650) & 65535;
      if (k[var3] == null) {
         char[] var4 = e[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 189;
            case 1 -> 244;
            case 2 -> 204;
            case 3 -> 26;
            case 4 -> 54;
            case 5 -> 117;
            case 6 -> 37;
            case 7 -> 16;
            case 8 -> 144;
            case 9 -> 178;
            case 10 -> 17;
            case 11 -> 120;
            case 12 -> 86;
            case 13 -> 206;
            case 14 -> 61;
            case 15 -> 105;
            case 16 -> 6;
            case 17 -> 69;
            case 18 -> 10;
            case 19 -> 119;
            case 20 -> 48;
            case 21 -> 241;
            case 22 -> 70;
            case 23 -> 52;
            case 24 -> 150;
            case 25 -> 207;
            case 26 -> 27;
            case 27 -> 245;
            case 28 -> 110;
            case 29 -> 185;
            case 30 -> 146;
            case 31 -> 57;
            case 32 -> 233;
            case 33 -> 171;
            case 34 -> 136;
            case 35 -> 64;
            case 36 -> 255;
            case 37 -> 88;
            case 38 -> 82;
            case 39 -> 160;
            case 40 -> 104;
            case 41 -> 216;
            case 42 -> 4;
            case 43 -> 213;
            case 44 -> 93;
            case 45 -> 221;
            case 46 -> 98;
            case 47 -> 159;
            case 48 -> 129;
            case 49 -> 22;
            case 50 -> 23;
            case 51 -> 89;
            case 52 -> 242;
            case 53 -> 33;
            case 54 -> 71;
            case 55 -> 215;
            case 56 -> 243;
            case 57 -> 11;
            case 58 -> 161;
            case 59 -> 240;
            case 60 -> 5;
            case 61 -> 34;
            case 62 -> 99;
            case 63 -> 80;
            case 64 -> 158;
            case 65 -> 56;
            case 66 -> 151;
            case 67 -> 53;
            case 68 -> 137;
            case 69 -> 96;
            case 70 -> 125;
            case 71 -> 181;
            case 72 -> 191;
            case 73 -> 140;
            case 74 -> 122;
            case 75 -> 239;
            case 76 -> 3;
            case 77 -> 210;
            case 78 -> 234;
            case 79 -> 49;
            case 80 -> 247;
            case 81 -> 76;
            case 82 -> 251;
            case 83 -> 72;
            case 84 -> 67;
            case 85 -> 211;
            case 86 -> 246;
            case 87 -> 141;
            case 88 -> 157;
            case 89 -> 59;
            case 90 -> 173;
            case 91 -> 62;
            case 92 -> 14;
            case 93 -> 192;
            case 94 -> 126;
            case 95 -> 134;
            case 96 -> 250;
            case 97 -> 193;
            case 98 -> 38;
            case 99 -> 91;
            case 100 -> 83;
            case 101 -> 65;
            case 102 -> 225;
            case 103 -> 108;
            case 104 -> 223;
            case 105 -> 217;
            case 106 -> 188;
            case 107 -> 220;
            case 108 -> 101;
            case 109 -> 32;
            case 110 -> 133;
            case 111 -> 203;
            case 112 -> 42;
            case 113 -> 94;
            case 114 -> 253;
            case 115 -> 106;
            case 116 -> 148;
            case 117 -> 218;
            case 118 -> 114;
            case 119 -> 187;
            case 120 -> 20;
            case 121 -> 174;
            case 122 -> 107;
            case 123 -> 9;
            case 124 -> 92;
            case 125 -> 35;
            case 126 -> 149;
            case 127 -> 226;
            case 128 -> 130;
            case 129 -> 172;
            case 130 -> 156;
            case 131 -> 228;
            case 132 -> 168;
            case 133 -> 63;
            case 134 -> 222;
            case 135 -> 224;
            case 136 -> 175;
            case 137 -> 73;
            case 138 -> 36;
            case 139 -> 197;
            case 140 -> 66;
            case 141 -> 201;
            case 142 -> 78;
            case 143 -> 200;
            case 144 -> 90;
            case 145 -> 145;
            case 146 -> 0;
            case 147 -> 177;
            case 148 -> 58;
            case 149 -> 30;
            case 150 -> 176;
            case 151 -> 7;
            case 152 -> 190;
            case 153 -> 12;
            case 154 -> 116;
            case 155 -> 183;
            case 156 -> 55;
            case 157 -> 46;
            case 158 -> 166;
            case 159 -> 79;
            case 160 -> 113;
            case 161 -> 236;
            case 162 -> 227;
            case 163 -> 209;
            case 164 -> 112;
            case 165 -> 194;
            case 166 -> 138;
            case 167 -> 84;
            case 168 -> 154;
            case 169 -> 249;
            case 170 -> 13;
            case 171 -> 152;
            case 172 -> 235;
            case 173 -> 47;
            case 174 -> 60;
            case 175 -> 169;
            case 176 -> 123;
            case 177 -> 163;
            case 178 -> 219;
            case 179 -> 68;
            case 180 -> 124;
            case 181 -> 97;
            case 182 -> 102;
            case 183 -> 164;
            case 184 -> 45;
            case 185 -> 254;
            case 186 -> 2;
            case 187 -> 15;
            case 188 -> 87;
            case 189 -> 208;
            case 190 -> 142;
            case 191 -> 25;
            case 192 -> 19;
            case 193 -> 103;
            case 194 -> 121;
            case 195 -> 184;
            case 196 -> 41;
            case 197 -> 8;
            case 198 -> 31;
            case 199 -> 40;
            case 200 -> 95;
            case 201 -> 28;
            case 202 -> 170;
            case 203 -> 143;
            case 204 -> 214;
            case 205 -> 118;
            case 206 -> 50;
            case 207 -> 252;
            case 208 -> 248;
            case 209 -> 43;
            case 210 -> 165;
            case 211 -> 237;
            case 212 -> 195;
            case 213 -> 128;
            case 214 -> 39;
            case 215 -> 81;
            case 216 -> 127;
            case 217 -> 202;
            case 218 -> 74;
            case 219 -> 153;
            case 220 -> 111;
            case 221 -> 139;
            case 222 -> 186;
            case 223 -> 155;
            case 224 -> 44;
            case 225 -> 205;
            case 226 -> 1;
            case 227 -> 196;
            case 228 -> 230;
            case 229 -> 147;
            case 230 -> 75;
            case 231 -> 115;
            case 232 -> 238;
            case 233 -> 199;
            case 234 -> 162;
            case 235 -> 18;
            case 236 -> 51;
            case 237 -> 77;
            case 238 -> 135;
            case 239 -> 100;
            case 240 -> 109;
            case 241 -> 198;
            case 242 -> 131;
            case 243 -> 21;
            case 244 -> 179;
            case 245 -> 182;
            case 246 -> 167;
            case 247 -> 132;
            case 248 -> 24;
            case 249 -> 232;
            case 250 -> 231;
            case 251 -> 29;
            case 252 -> 85;
            case 253 -> 229;
            case 254 -> 180;
            default -> 212;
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

         k[var3] = new String(var4).intern();
      }

      return k[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12605;
      if (p[var3] == null) {
         p[var3] = (int)(n[var3] ^ var1);
      }

      return p[var3];
   }

   static final class Inner_d {
      boolean y = true;
      boolean V = true;
      boolean g;
      boolean T;
   }

   static enum x {
      O(),
      y(),
      S(),
      H(),
      f(),
      I(),
      p(),
      X(),
      L(),
      F;

      private static final long[] a;
      private static final Integer[] b;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var13 = 66071726792270L;
         String[] var6 = new String[10];
         int var10 = 0;
         String var9 = " g?\u001a\u00068m+\u001bVP\u0004 m)\u000b\u0006<g7\u000bZA\b>p(\tIPW=\u0004#w3\u000b\b>p\"\u0018RZQ=\u0004>n&\u0017";
         int var11 = " g?\u001a\u00068m+\u001bVP\u0004 m)\u000b\u0006<g7\u000bZA\b>p(\tIPW=\u0004#w3\u000b\b>p\"\u0018RZQ=\u0004>n&\u0017".length();
         char var8 = 4;
         int var19 = -1;

         label70:
         while (true) {
            String var10000 = var9.substring(++var19, var19 + var8);
            int var10001 = -1;

            while (true) {
               char[] var35;
               label65: {
                  char[] var23 = var10000.toCharArray();
                  int var10003 = var23.length;
                  int var12 = 0;
                  var35 = var23;
                  int _vf_len_2 = var10003;
                  char[] var45;
                  int var10004;
                  if (var10003 <= 1) {
                     var45 = var23;
                     var10004 = var12;
                  } else {
                     var35 = var23;
                     _vf_len_2 = var10003;
                     if (var10003 <= var12) {
                        break label65;
                     }

                     var45 = var23;
                     var10004 = var12;
                  }

                  while (true) {
                     var45[var10004] = (char)(var45[var10004] ^ switch (var12 % 7) {
                        case 0 -> 110;
                        case 1 -> 34;
                        case 2 -> 103;
                        case 3 -> 78;
                        case 4 -> 27;
                        case 5 -> 21;
                        default -> 4;
                     });
                     var12++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var45 = var35;
                     } else {
                        if (_vf_len_2 <= var12) {
                           break;
                        }

                        var45 = var35;
                        var10004 = var12;
                     }
                  }
               }

               String var52 = new String(var35).intern();
               switch (var10001) {
                  case 0:
                     var6[var10++] = var52;
                     if ((var19 += var8) >= var11) {
                        long[] var4 = new long[5];
                        int var1 = 0;
                        String var2 = "QoW\u0018\u008d>\t#6\u0099±èjà\u001bb®HÊåÇ\u0095\u0000\t";
                        int var3 = "QoW\u0018\u008d>\t#6\u0099±èjà\u001bb®HÊåÇ\u0095\u0000\t".length();
                        int var0 = 0;

                        label44:
                        while (true) {
                           int var30 = var0;
                           var0 += 8;
                           byte[] var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           long[] var21 = var4;
                           var30 = var1++;
                           long var41 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           byte var53 = -1;

                           while (true) {
                              long var56 = var41 ^ var13;
                              switch (var53) {
                                 case 0:
                                    var21[var30] = var56;
                                    if (var0 >= var3) {
                                       a = var4;
                                       b = new Integer[5];










                                       break _vf_static;
                                    }
                                    break;
                                 default:
                                    var21[var30] = var56;
                                    if (var0 < var3) {
                                       continue label44;
                                    }

                                    var2 = "\u0006ÌÊè7òÂu\u0082ª<Ö@{\u009cÁ";
                                    var3 = "\u0006ÌÊè7òÂu\u0082ª<Ö@{\u009cÁ".length();
                                    var0 = 0;
                              }

                              int var32 = var0;
                              var0 += 8;
                              var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                              var21 = var4;
                              var30 = var1++;
                              var41 = ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L;
                              var53 = 0;
                           }
                        }
                     }

                     var8 = var9.charAt(var19);
                     break;
                  default:
                     var6[var10++] = var52;
                     if ((var19 += var8) < var11) {
                        var8 = var9.charAt(var19);
                        continue label70;
                     }

                     var9 = "=j2\b]YA\u0003/p3";
                     var11 = "=j2\b]YA\u0003/p3".length();
                     var8 = 7;
                     var19 = -1;
               }

               var10000 = var9.substring(++var19, var19 + var8);
               var10001 = 0;
            }
         }
      
         }
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 20973;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }
}
