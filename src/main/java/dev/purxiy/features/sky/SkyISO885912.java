package dev.purxiy.features.sky;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;

public final class SkyISO885912 {
   private static final int U;
   private static final float d = 9.0F;
   private static final float n = 38.0F;
   private static final float F = 82.0F;
   private static final int[] D;
   private static final int j;
   public static final float k;
   private static final String[] s;
   private final SkyModule H;
   private final dev.purxiy.core.asset.AssetHelper_O[] m;
   private final SkyISO88591[] Z;
   private float S;
   private float t;
   private float q;
   private float G;
   private boolean I;
   private boolean J;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] e;

   public SkyISO885912(SkyModule var1) {
      this.m = new dev.purxiy.core.asset.AssetHelper_O[D.length];
      this.Z = new SkyISO88591[D.length];
      this.H = var1;

      for (int var2 = 0; var2 < this.m.length; var2++) {
         this.m[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }

      for (int var3 = 0; var3 < this.Z.length; var3++) {
         this.Z[var3] = new SkyISO88591();
      }
   }

   static int accent(int var0) {
      return D[var0];
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 17331956451481L;
      this.S = var2;
      this.t = var3;
      this.q = var4;
      this.I = var5 && this.H.S.visible();
      this.G = this.G + dev.purxiy.core.asset.AssetMode.HOVER.dt(Math.min(var1.dt, 0.1F)) * 0.42F * this.H.v.floatValue();
      float var8 = this.J ? 1.0F - (float)Math.exp((double)(-Math.min(var1.dt, 0.1F) * 7.0F)) : 1.0F;
      this.J = true;

      for (int var9 = 0; var9 < this.Z.length; var9++) {
         this.Z[var9].followPicture(this.H, dev.purxiy.features.sky.SkyMode.values()[var9], var8);
      }

      GfxAlphaDepth var19 = var1.canvas;
      var19.text(FontInterRegular.MEDIUM, a(-1763415780 + -14021, 1763415780 - 1037, (int)var6), var2, var3 + 13.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var19.text(
         FontInterRegular.REGULAR,
         this.m.length + a(-1763415780 + -14016, 1763415780 - 4760, (int)var6),
         var2 + var4,
         var3 + 15.0F,
         10.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         FontMode2.RIGHT,
         dev.purxiy.gfx.font.FontMode.TOP
      );
      float var10 = this.C();
      int var11 = this.H.S.index();

      for (int var12 = 0; var12 < this.m.length; var12++) {
         float var13 = this.d(var12);
         float var14 = this.e(var12);
         int var15 = this.Z[var12].carry(D[var12]);
         boolean var16 = this.I && var1.hover(this.m[var12], var13, var14, var10, 82.0F, UiCanvas.e.HAND);
         float var17 = this.m[var12].target(var16 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         boolean var18 = var12 == var11;
         var19.roundRect(var13, var14, var10, 82.0F, 11.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031), var15, (var18 ? 0.1F : 0.025F) + var17 * 0.04F));
         var19.pushClip(var13 + 3.0F, var14 + 3.0F, var10 - 6.0F, 50.0F, 8.0F);
         paint(var19, var12, var13 + 3.0F, var14 + 3.0F, var10 - 6.0F, 50.0F, this.G, this.Z[var12]);
         var19.popClip();
         var19.roundRectOutline(var13, var14, var10, 82.0F, 11.0F, var18 ? 1.3F : 1.0F, GfxHelper_L.withAlpha(var15, var18 ? 0.76F : 0.12F + var17 * 0.21F));
         if (var18) {
            var19.circle(var13 + var10 - 13.0F, var14 + 13.0F, 6.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-552595943));
            var19.icon(a(-1763415780 + -14013, 1763415780 + 18652, (int)var6), var13 + var10 - 13.0F, var14 + 13.0F, 9.0F, var15);
         }

         var19.text(
            FontInterRegular.SEMIBOLD,
            this.H.S.modes().get(var12),
            var13 + var10 / 2.0F,
            var14 + 66.0F,
            11.5F,
            var18 ? var15 : dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      var19.circle(var2 + 3.0F, var3 + k - 19.0F, 2.5F, this.Z[var11].carry(D[var11]));
      var19.textEllipsized(FontInterRegular.REGULAR, s[var11], var2 + 14.0F, var3 + k - 19.0F, 10.5F, var4 - 14.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   static void paint(GfxAlphaDepth var0, int var1, float var2, float var3, float var4, float var5, float var6, SkyISO88591 var7) {
      long var8 = 132874430116203L;
      long var10 = var8 ^ 62602243552241L;
      long var12 = var8 ^ 9273971731444L;
      long var14 = var8 ^ 50164290291499L;
      long var16 = var8 ^ 120486059701847L;
      long var10001 = var8 ^ 116821596899048L;
      int var18 = (int)((var8 ^ 116821596899048L) >>> 56);
      int var19 = (int)((var8 ^ 116821596899048L) << 8 >>> 32);
      int var20 = (int)(var10001 << 40 >>> 40);
      long var21 = var8 ^ 18916738449709L;
      long var23 = var8 ^ 139659188583031L;
      long var25 = var8 ^ 102115867287492L;
      switch (var1) {
         case 0:
            l(var14, var0, var2, var3, var4, var5, var6, var7);
            break;
         case 1:
            G(var0, var12, var2, var3, var4, var5, var6, var7);
            break;
         case 2:
            U(var0, var23, var2, var3, var4, var5, var6, var7);
            break;
         case 3:
            f(var0, var2, var3, var4, var5, var6, var16, var7);
            break;
         case 4:
            t((byte)var18, var0, var2, var19, var3, var20, var4, var5, var6, var7);
            break;
         case 5:
            J(var0, var2, var3, var4, var5, var6, var7, var10);
            break;
         case 6:
            m(var0, var2, var3, var4, var5, var6, var21, var7);
            break;
         case 7:
            R(var0, var2, var3, var4, var5, var6, var25, var7);
      }
   }
   private static void l(long var0, GfxAlphaDepth var2, float var3, float var4, float var5, float var6, float var7, SkyISO88591 var8) {
      var2.roundRectGradient(
         var3, var4, var5, var6, 0.0F, 125.0F, var8.carry(a(16771, 500559304093132483L ^ var0)), var8.carry(a(23833, 5282002855821146679L ^ var0))
      );
      int var10 = 0;
      boolean var9 = false;

      int var10000;
      while (true) {
         if (var10 < 5) {
            var10000 = var10;
            if (var0 <= 1L) {
               break;
            }

            float var11 = (float)var10 / 4.0F;
            if (var9) {
               var10000 = var10;
               break;
            }

            float var10001;
            float var10002;
            float var10003;
            float var10004;
            int var10005;
            label55: {
               var10001 = var3 + var5 * var11;
               var10002 = var4 + var6 * (0.72F - 0.46F * var11 + 0.08F * z(var7 + (float)var10));
               var10003 = var6 * 0.2F;
               var10004 = var6 * 0.58F;
               var10005 = var10;
               if (var0 >= 1L) {
                  if (var9) {
                     break label55;
                  }

                  var10005 = var10 % 2;
               }

               var10005 = var10005 == 0 ? var8.carry(a(22153, 3892486599561310619L ^ var0)) : var8.carry(a(28373, 6411609107027544525L ^ var0));
            }

            var2.softCircle(var10001, var10002, var10003, var10004, var10005);
            var10++;
            if (!var9) {
               continue;
            }
         }

         if (var0 >= 0L) {
            var10 = 0;
         }

         var10000 = var10;
         break;
      }

      label46:
      for (; var10000 < a(6804, 8648342193246223769L ^ var0) || var0 < 0L; var10000 = var10) {
         do {
            float var13 = var3
               + var5
                  * (float)((var10 * a(9681, 491758726834717411L ^ var0) + a(15901, 7768480998986488076L ^ var0)) % a(15543, 850347792968686490L ^ var0))
                  / 101.0F;
            float var12 = var4
               + var6
                  * (float)((var10 * a(722, 2674360495373297043L ^ var0) + a(14981, 2610626905151643017L ^ var0)) % a(3830, 9079839617842948600L ^ var0))
                  / 97.0F;
            var2.circle(
               var13,
               var12,
               var10 % a(28444, 1623224279350036512L ^ var0) == 0 ? 0.8F : 0.45F,
               GfxHelper_L.withAlpha(var8.carry(a(4866, 2343064509249893421L ^ var0)), 0.36F + 0.24F * z(var7 * 2.0F + (float)var10))
            );
            var10++;
            if (!var9) {
               continue label46;
            }
         } while (var0 < 0L);

         return;
      }
   }

   private static void G(GfxAlphaDepth var0, long var1, float var3, float var4, float var5, float var6, float var7, SkyISO88591 var8) {
      var0.roundRectGradient(
         var3, var4, var5, var6, 0.0F, 70.0F, var8.carry(a(13315, 5487164339267698668L ^ var1)), var8.carry(a(4418, 3585533880439757498L ^ var1))
      );
      byte var9 = 0;
      int var10 = 0;

      while (var10 < 5) {
         float var11 = var3;
         float var12 = var4;
         int var13 = 0;

         int var10000;
         label44: {
            while (true) {
               if (var13 <= a(5302, 3580584911057116962L ^ var1)) {
                  var10000 = var13;
                  if (var1 <= 1L) {
                     break label44;
                  }

                  float var14 = (float)var13 / 18.0F;
                  float var15 = var3 + var5 * var14;
                  float var16 = var4
                     + var6
                        * (
                           0.12F
                              + (float)var10 * 0.18F
                              + 0.18F * z(var14 * 7.0F + (float)var10 * 1.8F + var7)
                              + 0.05F * z(var14 * 15.0F - (float)var10 + var7 * 0.7F)
                        );
                  if (var9 != 0) {
                     break;
                  }

                  byte var17 = var9;
                  if (var1 > 1L) {
                     if (var9 == 0) {
                        if (var13 > 0) {
                           var0.line(var11, var12, var15, var16, 5.0F, var8.carry(a(15376, 7071105293104347010L ^ var1)));
                           var0.line(var11, var12, var15, var16, 1.8F, var8.carry(a(14464, 1917267081316365150L ^ var1)));
                           var0.line(var11, var12, var15, var16, 0.55F, var8.carry(a(25822, 1774360170679283506L ^ var1)));
                        }

                        var11 = var15;
                        var12 = var16;
                        var13++;
                     }

                     var17 = var9;
                  }

                  if (var17 == 0) {
                     continue;
                  }
               }

               if (var1 >= 0L) {
                  var10++;
               }
               break;
            }

            var10000 = var9;
         }

         if (var10000 != 0) {
            break;
         }
      }
   }

   private static void U(GfxAlphaDepth var0, long var1, float var3, float var4, float var5, float var6, float var7, SkyISO88591 var8) {
      var0.roundRectGradient(
         var3, var4, var5, var6, 0.0F, 90.0F, var8.carry(a(32018, 3145518126813374210L ^ var1)), var8.carry(a(3845, 4812335986418521468L ^ var1))
      );
      byte var9 = 0;
      int var10 = 0;

      while (true) {
         if (var10 < 2) {
            int var10000 = var9;
            if (var1 > 0L) {
               if (var9 != 0) {
                  break;
               }

               var10000 = 0;
            }

            int var11 = var10000;

            label53: {
               while (true) {
                  if (var11 < a(2860, 3061148353415418234L ^ var1)) {
                     var10000 = var11;
                     if (var1 < 1L) {
                        break label53;
                     }

                     float var12 = (float)var11 / 5.0F;
                     if (var9 != 0) {
                        break;
                     }

                     float var10001;
                     float var10002;
                     float var10003;
                     float var10004;
                     int var10005;
                     label47: {
                        var10001 = var3 + var5 * var12;
                        var10002 = var4;
                        if (var1 > 0L) {
                           var10003 = var6;
                           var10004 = 0.12F;
                           var10005 = var10;
                           if (var9 != 0) {
                              break label47;
                           }

                           var10002 = var4 + var6 * (0.12F + (float)var10 * 0.78F + 0.16F * z(var12 * 5.0F + var7 + (float)(var10 * 3)));
                        }

                        var10003 = var6 * 0.22F;
                        var10004 = var6 * 0.58F;
                        var10005 = var10 == 0 ? var8.carry(a(11811, 3235561905577538672L ^ var1)) : var8.carry(a(3941, 7547752413574665511L ^ var1));
                     }

                     var0.softCircle(var10001, var10002, var10003, var10004, var10005);
                     var11++;
                     if (var9 == 0) {
                        continue;
                     }
                  }

                  if (var1 > 0L) {
                     var10++;
                  }
                  break;
               }

               var10000 = var9;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         if (var1 > 0L) {
            var0.softCircle(var3 + var5 * 0.55F, var4 + var6 * 0.4F, var6 * 0.5F, var6 * 0.75F, var8.carry(a(32530, 7092545142657049927L ^ var1)));
         }
         break;
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void f(GfxAlphaDepth var0, float var1, float var2, float var3, float var4, float var5, long var6, SkyISO88591 var8) {
      var0.roundRectGradient(
         var1, var2, var3, var4, 0.0F, 90.0F, var8.carry(a(15437, 3704387797281041022L ^ var6)), var8.carry(a(9474, 6134911236596200302L ^ var6))
      );
      int var10 = 0;
      byte var9 = 0;

      label98:
      while (true) {
         int var10000 = var10;

         label95:
         while (true) {
            if (var10000 >= 3 && var6 > 0L) {
               var10 = 0;
               var10000 = var10;
               break;
            }

            do {
               var10000 = var9;
               if (var6 <= 0L) {
                  break label95;
               }

               if (var9 != 0) {
                  var10000 = var10;
                  break label95;
               }

               int var11 = 0;

               while (var11 <= a(4181, 8749174722899265070L ^ var6)) {
                  float var12 = (float)var11 / 36.0F;
                  float var13 = var1 + var3 * var12;
                  float var14 = var2
                     + var4
                        * (
                           0.42F
                              + (float)var10 * 0.19F
                              + 0.12F * z(var12 * 5.0F + (float)(var10 * 2) + var5 * 0.7F)
                              + 0.035F * z(var12 * 14.0F - var5 + (float)var10)
                        );
                  float var15 = var4 * (0.16F + 0.13F * (0.5F + 0.5F * z(var12 * 27.0F + (float)(var10 * 4) - var5 * 2.0F)));
                  var10000 = var8.carry(a(8038, 8296974687893408025L ^ var6));
                  if (var9 != 0) {
                     continue label95;
                  }

                  int var16 = GfxHelper_L.lerp(var10000, var8.carry(a(745, 8939272764281705619L ^ var6)), 0.5F + 0.5F * z(var12 * 6.0F - var5 + (float)var10));
                  if (var6 < 1L) {
                     var10000 = var10;
                     break label95;
                  }

                  var0.line(var13, var14 - var15, var13, var14, var3 * 0.035F, GfxHelper_L.withAlpha(var16, 0.045F));
                  var0.line(var13, var14 - var15 * 0.65F, var13, var14, var3 * 0.013F, GfxHelper_L.withAlpha(var16, 0.13F));
                  var0.softCircle(var13, var14, 0.4F, 2.2F, GfxHelper_L.withAlpha(var16, 0.27F));
                  var11++;
                  if (var9 != 0) {
                     break;
                  }
               }

               var10++;
               if (var6 < 1L) {
                  var10 = 0;
                  var10000 = var10;
                  break label95;
               }

               if (var9 == 0) {
                  continue label98;
               }
            } while (var6 <= 0L);

            var10 = 0;
            var10000 = var10;
            break;
         }

         while (true) {
            int var10001 = 12906;
            if (var6 >= 0L) {
               if (var10000 >= a(12906, 3538455273539986475L ^ var6) && var6 > 0L) {
                  return;
               }

               var10000 = var10 * a(4779, 1278360359715587326L ^ var6) + a(1672, 4620856109651579056L ^ var6);
               var10001 = a(6734, 8219612669182200857L ^ var6);
            }

            while (true) {
               float var17 = (float)(var10000 % var10001) / 101.0F;
               float var18 = (float)((var10 * a(4774, 2564130035454166244L ^ var6) + 3) % a(17637, 2558818444060758717L ^ var6)) / 97.0F;
               float var20 = var1;
               float var10002;
               float var10003;
               if (var6 >= 1L) {
                  var10002 = var3;
                  var10003 = var17;
                  if (var9 == 0) {
                     var20 = var1 + var3 * var17;
                     var10002 = var2 + var4 * var18;
                     var10003 = var10 % 5 == 0 ? 0.65F : 0.4F;
                  }
               } else {
                  var10002 = var2 + var4 * var18;
                  var10003 = var10 % 5 == 0 ? 0.65F : 0.4F;
               }

               var0.circle(
                  var20,
                  var10002,
                  var10003,
                  GfxHelper_L.withAlpha(var8.carry(a(18447, 6179238360476360303L ^ var6)), 0.42F + 0.2F * z(var5 * 2.0F + (float)var10 * 1.7F))
               );
               var10++;
               if (var9 == 0) {
                  var10000 = var10;
                  break;
               }

               if (var6 > 0L) {
                  return;
               }

               var10000 = var10 * a(4779, 1278360359715587326L ^ var6) + a(1672, 4620856109651579056L ^ var6);
               var10001 = a(6734, 8219612669182200857L ^ var6);
            }
         }
      }
   }

   private static void t(byte var0, GfxAlphaDepth var1, float var2, int var3, float var4, int var5, float var6, float var7, float var8, SkyISO88591 var9) {
      long var10 = (long)var0 << 56 | (long)var3 << 32 >>> 8 | (long)var5 << 40 >>> 40;
      var1.roundRectGradient(
         var2, var4, var6, var7, 0.0F, 25.0F, var9.carry(a(20609, 5730909702350993002L ^ var10)), var9.carry(a(30068, 5354356962690913174L ^ var10))
      );
      byte var12 = 0;
      int var13 = 0;

      while (var13 < a(28444, 1623158720610421219L ^ var10)) {
         float var14;
         float var15;
         int var10000;
         label58: {
            var14 = var2;
            var15 = var4;
            var10000 = var13;
            if (var5 > 0) {
               if (var12 != 0) {
                  break label58;
               }

               var10000 = var13 % 2;
            }

            var10000 = var10000 == 0 ? var9.carry(a(22777, 4847235086084537912L ^ var10)) : var9.carry(a(25407, 1131506993117283785L ^ var10));
         }

         int var16 = var10000;
         int var17 = 0;

         label51: {
            while (true) {
               if (var17 <= a(29563, 4832235723656287616L ^ var10)) {
                  var10000 = var17;
                  if (var5 < 0) {
                     break label51;
                  }

                  float var18 = (float)var17 / 12.0F;
                  float var19 = var2 + var6 * (-0.05F + (float)var13 * 0.18F + 0.09F * z(var18 * 3.5F + (float)var13 * 0.55F + var8));
                  if (var12 != 0) {
                     break;
                  }

                  float var20 = var4 + var7 * var18;
                  byte var22 = var12;
                  if (var3 >= 0) {
                     if (var12 == 0) {
                        if (var17 > 0) {
                           var1.line(var14, var15, var19, var20, var6 * 0.085F, GfxHelper_L.withAlpha(var16, 0.05F));
                           var1.line(var14, var15, var19, var20, var6 * 0.034F, GfxHelper_L.withAlpha(var16, 0.11F));
                           var1.line(var14, var15, var19, var20, 0.8F, GfxHelper_L.withAlpha(var16, 0.26F));
                        }

                        var14 = var19;
                        var15 = var20;
                        var17++;
                     }

                     var22 = var12;
                  }

                  if (var22 == 0) {
                     continue;
                  }
               }

               if (var0 >= 0) {
                  var13++;
               }
               break;
            }

            var10000 = var12;
         }

         if (var10000 != 0) {
            break;
         }
      }
   }
   private static void J(GfxAlphaDepth var0, float var1, float var2, float var3, float var4, float var5, SkyISO88591 var6, long var7) {
      int var18 = 0;
      var0.roundRectGradient(
         var1, var2, var3, var4, 0.0F, 90.0F, var6.carry(a(19366, 1634731444860737608L ^ var7)), var6.carry(a(27653, 4777426416495984613L ^ var7))
      );
      var0.softCircle(var1 + var3 * 0.58F, var2 + var4 * 0.95F, var3 * 0.28F, var3 * 0.4F, var6.carry(a(20359, 4276809072613416006L ^ var7)));
      int var10 = 0;
      byte var9 = 0;

      float var10000;
      label203: {
         label202:
         while (true) {
            if (var10 >= 3) {
               if (var7 > 1L) {
                  var10 = 0;
               }

               var18 = var10;
               break;
            }

            if (var7 < 0L) {
               long var19 = 8649457875328647978L ^ var7;
               if (var7 >= 0L) {
                  if (var9 >= a(20665, var19) && var7 >= 1L) {
                     return;
                  }

                  var10000 = (float)(
                        (var10 * a(9681, 491743950817179193L ^ var7) + a(20062, 9141870639755156923L ^ var7)) % a(15543, 850370812117954368L ^ var7)
                     )
                     / 101.0F;
               } else {
                  var10000 = (float)(var9 % a(20665, var19)) / 101.0F;
               }
               break label203;
            }

            if (var9 != 0) {
               long var10002 = 8649457875328647978L ^ var7;
               if (var7 >= 0L) {
                  if (var10 >= a(20665, var10002) && var7 >= 1L) {
                     return;
                  }

                  var10000 = (float)(
                        (var10 * a(9681, 491743950817179193L ^ var7) + a(20062, 9141870639755156923L ^ var7)) % a(15543, 850370812117954368L ^ var7)
                     )
                     / 101.0F;
               } else {
                  var10000 = (float)(var10 % a(20665, var10002)) / 101.0F;
               }
               break label203;
            }

            int var11 = 0;

            while (var11 < a(19301, 1202611921185626282L ^ var7)) {
               var10000 = (float)var11 / 5.0F;
               if (var7 < 1L) {
                  break label203;
               }

               float var12 = var10000;
               if (var9 != 0) {
                  var10000 = var2 / var4;
                  break label203;
               }

               float var13 = var2 + var4 * (0.05F + (float)var10 * 0.19F + 0.08F * z(var12 * 7.0F + (float)(var10 * 2) + var5 * 0.5F));
               float var10001 = var1 + var3 * var12;
               float var10003 = var4 * 0.19F;
               float var10004 = var4 * 0.4F;
               int var10005 = var10;
               if (var7 > 0L) {
                  if (var9 == 0) {
                     if (var10 == 0) {
                        var10005 = var6.carry(a(317, 1291580492285940478L ^ var7));
                     } else {
                        var10005 = var10;
                        if (var7 >= 0L) {
                           if (var9 == 0) {
                              var10005 = var10 == 1 ? var6.carry(a(2080, 4421540009399229438L ^ var7)) : var6.carry(a(19334, 7890458892964943937L ^ var7));
                           }
                        } else {
                           var10005 = var10 == var9 ? var6.carry(a(2080, 4421540009399229438L ^ var7)) : var6.carry(a(19334, 7890458892964943937L ^ var7));
                        }
                     }
                  } else if (var7 >= 0L) {
                     if (var9 == 0) {
                        var10005 = var10 == 1 ? var6.carry(a(2080, 4421540009399229438L ^ var7)) : var6.carry(a(19334, 7890458892964943937L ^ var7));
                     }
                  } else {
                     var10005 = var10 == var9 ? var6.carry(a(2080, 4421540009399229438L ^ var7)) : var6.carry(a(19334, 7890458892964943937L ^ var7));
                  }
               } else if (var7 >= 0L) {
                  if (var9 == 0) {
                     var10005 = var10 == 1 ? var6.carry(a(2080, 4421540009399229438L ^ var7)) : var6.carry(a(19334, 7890458892964943937L ^ var7));
                  }
               } else {
                  var10005 = var10 == var9 ? var6.carry(a(2080, 4421540009399229438L ^ var7)) : var6.carry(a(19334, 7890458892964943937L ^ var7));
               }

               var0.softCircle(var10001, var13, var10003, var10004, var10005);
               var11++;
               if (var9 != 0) {
                  var10++;
                  if (var7 >= 1L) {
                     if (var9 == 0) {
                        continue label202;
                     }

                     if (var7 > 1L) {
                        var10 = 0;
                     }

                     var18 = var10;
                  } else {
                     var18 = var10;
                  }
                  break label202;
               }
            }

            var10++;
            if (var7 >= 1L) {
               if (var9 != 0) {
                  if (var7 > 1L) {
                     var10 = 0;
                  }

                  var18 = var10;
                  break;
               }
            } else {
               var18 = var10;
               break;
            }
         }

         long var20 = 8649457875328647978L ^ var7;
         if (var7 >= 0L) {
            if (var18 >= a(20665, var20) && var7 >= 1L) {
               return;
            }

            var10000 = (float)((var10 * a(9681, 491743950817179193L ^ var7) + a(20062, 9141870639755156923L ^ var7)) % a(15543, 850370812117954368L ^ var7))
               / 101.0F;
         } else {
            var10000 = (float)(var18 % a(20665, var20)) / 101.0F;
         }
      }

      while (true) {
         float var15 = var10000;
         float var16 = (
               (float)((var10 * a(17648, 8655650112126343016L ^ var7) + a(32561, 2748226587603004581L ^ var7)) % a(3830, 9079828002384452898L ^ var7)) / 97.0F
                  + var5 * 0.3F
            )
            % 1.0F;
         float var17 = var1 + var3 * var15;
         float var14 = var2 + var4 * (0.3F + var16 * 0.7F);
         var0.line(var17, var14, var17 - 1.4F, var14 + 5.0F, 0.55F, var6.carry(a(22857, 5082030010937232007L ^ var7)));
         var10++;
         if (var9 != 0) {
            if (var7 >= 1L) {
               return;
            }

            var10000 = (float)((var10 * a(9681, 491743950817179193L ^ var7) + a(20062, 9141870639755156923L ^ var7)) % a(15543, 850370812117954368L ^ var7))
               / 101.0F;
         } else {
            long var21 = 8649457875328647978L ^ var7;
            if (var7 >= 0L) {
               if (var10 >= a(20665, var21) && var7 >= 1L) {
                  return;
               }

               var10000 = (float)((var10 * a(9681, 491743950817179193L ^ var7) + a(20062, 9141870639755156923L ^ var7)) % a(15543, 850370812117954368L ^ var7))
                  / 101.0F;
            } else {
               var10000 = (float)(var10 % a(20665, var21)) / 101.0F;
            }
         }
      }
   }
   private static void m(GfxAlphaDepth var0, float var1, float var2, float var3, float var4, float var5, long var6, SkyISO88591 var8) {
      int var26 = 0;
      var0.roundRectGradient(
         var1, var2, var3, var4, 0.0F, 90.0F, var8.carry(a(11920, 5381806744959963027L ^ var6)), var8.carry(a(19439, 3292981334824495824L ^ var6))
      );
      byte var9 = 0;
      var0.softCircle(var1 + var3 * 0.7F, var2 + var4 * 0.3F, var4 * 0.08F, var4 * 0.38F, var8.carry(a(30511, 2130950118864983593L ^ var6)));
      int var10 = 0;

      GfxAlphaDepth var27;
      float var32;
      float var33;
      float var10002;
      label276: {
         label270:
         while (true) {
            if (var10 >= 3) {
               if (var6 >= 0L) {
                  var10 = 0;
               }

               var26 = var10;
               break;
            }

            if (var6 < 0L) {
               float var29;
               if (var6 > 0L) {
                  if (var9 >= a(27942, 3478105011242667071L ^ var6) && var6 > 1L) {
                     return;
                  }

                  var29 = (float)(
                           (var10 * a(29548, 6670171989064979014L ^ var6) + a(12433, 2283951248930591157L ^ var6)) % a(15543, 850395709288111516L ^ var6)
                        )
                        / 101.0F
                     + 0.012F * z(var5 + (float)var10);
               } else {
                  var29 = (float)(var9 % a(27942, 3478105011242667071L)) / 101.0F + 0.012F * z(var5 + (float)var10);
               }

               float var16 = var29;
               float var22 = ((float)((var10 * a(31252, 5990973643752217349L ^ var6) + 5) % a(3830, 9079871122832486398L ^ var6)) / 97.0F + var5 * 0.13F)
                  % 1.0F;
               var27 = var0;
               var32 = var1;
               var10002 = var3 * var16;
               if (var6 > 0L) {
                  var32 = var1 + var10002;
                  var10002 = var2;
                  var33 = var4;
                  if (var9 == 0) {
                     var10002 = var2 + var4 * var22;
                     var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
                  }
               } else {
                  var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
               }
               break label276;
            }

            if (var9 != 0) {
               float var28;
               if (var6 > 0L) {
                  if (var10 >= a(27942, 3478105011242667071L ^ var6) && var6 > 1L) {
                     return;
                  }

                  var28 = (float)(
                           (var10 * a(29548, 6670171989064979014L ^ var6) + a(12433, 2283951248930591157L ^ var6)) % a(15543, 850395709288111516L ^ var6)
                        )
                        / 101.0F
                     + 0.012F * z(var5 + (float)var10);
               } else {
                  var28 = (float)(var10 % a(27942, 3478105011242667071L)) / 101.0F + 0.012F * z(var5 + (float)var10);
               }

               float var15 = var28;
               float var21 = ((float)((var10 * a(31252, 5990973643752217349L ^ var6) + 5) % a(3830, 9079871122832486398L ^ var6)) / 97.0F + var5 * 0.13F)
                  % 1.0F;
               var27 = var0;
               var32 = var1;
               var10002 = var3 * var15;
               if (var6 > 0L) {
                  var32 = var1 + var10002;
                  var10002 = var2;
                  var33 = var4;
                  if (var9 == 0) {
                     var10002 = var2 + var4 * var21;
                     var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
                  }
               } else {
                  var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
               }
               break label276;
            }

            int var11 = 0;

            while (var11 < 5) {
               float var12 = (float)var11 / 4.0F;
               float var10000 = var2 + var4 * (0.13F + (float)var10 * 0.33F + 0.09F * z(var12 * 6.0F + (float)var10 + var5 * 0.35F));
               if (var9 != 0) {
                  float var14 = var10000;
                  var12 = ((float)((var10 * a(31252, 5990973643752217349L ^ var6) + 5) % a(3830, 9079871122832486398L ^ var6)) / 97.0F + var5 * 0.13F) % 1.0F;
                  var27 = var0;
                  var32 = var1;
                  var10002 = var3 * var14;
                  if (var6 > 0L) {
                     var32 = var1 + var10002;
                     var10002 = var2;
                     var33 = var4;
                     if (var9 == 0) {
                        var10002 = var2 + var4 * var12;
                        var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
                     }
                  } else {
                     var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
                  }
                  break label276;
               }

               float var13 = var10000;
               var32 = var1 + var3 * var12;
               var33 = var4 * 0.22F;
               float var10004 = var4 * 0.45F;
               int var10005 = var10;
               if (var6 >= 1L) {
                  if (var9 == 0) {
                     if (var10 == 0) {
                        var10005 = var8.carry(a(26131, 1201183045252450063L ^ var6));
                     } else {
                        var10005 = var10;
                        if (var6 > 1L) {
                           if (var9 == 0) {
                              var10005 = var10 == 1 ? var8.carry(a(19016, 7707174106937830261L ^ var6)) : var8.carry(a(19470, 7228207442463534336L ^ var6));
                           }
                        } else {
                           var10005 = var10 == var9 ? var8.carry(a(19016, 7707174106937830261L ^ var6)) : var8.carry(a(19470, 7228207442463534336L ^ var6));
                        }
                     }
                  } else if (var6 > 1L) {
                     if (var9 == 0) {
                        var10005 = var10 == 1 ? var8.carry(a(19016, 7707174106937830261L ^ var6)) : var8.carry(a(19470, 7228207442463534336L ^ var6));
                     }
                  } else {
                     var10005 = var10 == var9 ? var8.carry(a(19016, 7707174106937830261L ^ var6)) : var8.carry(a(19470, 7228207442463534336L ^ var6));
                  }
               } else if (var6 > 1L) {
                  if (var9 == 0) {
                     var10005 = var10 == 1 ? var8.carry(a(19016, 7707174106937830261L ^ var6)) : var8.carry(a(19470, 7228207442463534336L ^ var6));
                  }
               } else {
                  var10005 = var10 == var9 ? var8.carry(a(19016, 7707174106937830261L ^ var6)) : var8.carry(a(19470, 7228207442463534336L ^ var6));
               }

               var0.softCircle(var32, var13, var33, var10004, var10005);
               var11++;
               if (var9 != 0) {
                  var10++;
                  if (var6 > 0L) {
                     if (var9 == 0) {
                        continue label270;
                     }

                     if (var6 >= 0L) {
                        var10 = 0;
                     }

                     var26 = var10;
                  } else {
                     var26 = var10;
                  }
                  break label270;
               }
            }

            var10++;
            if (var6 > 0L) {
               if (var9 != 0) {
                  if (var6 >= 0L) {
                     var10 = 0;
                  }

                  var26 = var10;
                  break;
               }
            } else {
               var26 = var10;
               break;
            }
         }

         float var30;
         if (var6 > 0L) {
            if (var26 >= a(27942, 3478105011242667071L ^ var6) && var6 > 1L) {
               return;
            }

            var30 = (float)((var10 * a(29548, 6670171989064979014L ^ var6) + a(12433, 2283951248930591157L ^ var6)) % a(15543, 850395709288111516L ^ var6))
                  / 101.0F
               + 0.012F * z(var5 + (float)var10);
         } else {
            var30 = (float)(var26 % a(27942, 3478105011242667071L)) / 101.0F + 0.012F * z(var5 + (float)var10);
         }

         float var17 = var30;
         float var23 = ((float)((var10 * a(31252, 5990973643752217349L ^ var6) + 5) % a(3830, 9079871122832486398L ^ var6)) / 97.0F + var5 * 0.13F) % 1.0F;
         var27 = var0;
         var32 = var1;
         var10002 = var3 * var17;
         if (var6 > 0L) {
            var32 = var1 + var10002;
            var10002 = var2;
            var33 = var4;
            if (var9 == 0) {
               var10002 = var2 + var4 * var23;
               var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
            }
         } else {
            var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
         }
      }

      while (true) {
         var27.circle(var32, var10002, var33, var8.carry(a(20042, 7247552596032597831L ^ var6)));
         var10++;
         if (var9 != 0) {
            if (var6 > 1L) {
               return;
            }

            float var19 = (float)(
                     (var10 * a(29548, 6670171989064979014L ^ var6) + a(12433, 2283951248930591157L ^ var6)) % a(15543, 850395709288111516L ^ var6)
                  )
                  / 101.0F
               + 0.012F * z(var5 + (float)var10);
            float var25 = ((float)((var10 * a(31252, 5990973643752217349L ^ var6) + 5) % a(3830, 9079871122832486398L ^ var6)) / 97.0F + var5 * 0.13F) % 1.0F;
            var27 = var0;
            var32 = var1;
            var10002 = var3 * var19;
            if (var6 > 0L) {
               var32 = var1 + var10002;
               var10002 = var2;
               var33 = var4;
               if (var9 == 0) {
                  var10002 = var2 + var4 * var25;
                  var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
               }
            } else {
               var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
            }
         } else {
            float var31;
            if (var6 > 0L) {
               if (var10 >= a(27942, 3478105011242667071L ^ var6) && var6 > 1L) {
                  return;
               }

               var31 = (float)((var10 * a(29548, 6670171989064979014L ^ var6) + a(12433, 2283951248930591157L ^ var6)) % a(15543, 850395709288111516L ^ var6))
                     / 101.0F
                  + 0.012F * z(var5 + (float)var10);
            } else {
               var31 = (float)(var10 % a(27942, 3478105011242667071L)) / 101.0F + 0.012F * z(var5 + (float)var10);
            }

            float var18 = var31;
            float var24 = ((float)((var10 * a(31252, 5990973643752217349L ^ var6) + 5) % a(3830, 9079871122832486398L ^ var6)) / 97.0F + var5 * 0.13F) % 1.0F;
            var27 = var0;
            var32 = var1;
            var10002 = var3 * var18;
            if (var6 > 0L) {
               var32 = var1 + var10002;
               var10002 = var2;
               var33 = var4;
               if (var9 == 0) {
                  var10002 = var2 + var4 * var24;
                  var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
               }
            } else {
               var33 = var10 % 4 == 0 ? 1.1F : 0.6F;
            }
         }
      }
   }
   private static void R(GfxAlphaDepth var0, float var1, float var2, float var3, float var4, float var5, long var6, SkyISO88591 var8) {
      boolean var21 = false;
      var0.roundRectGradient(
         var1, var2, var3, var4, 0.0F, 90.0F, var8.carry(a(13488, 6368536202226518805L ^ var6)), var8.carry(a(20649, 2287739378863583061L ^ var6))
      );
      var0.softCircle(var1 + var3 * 0.5F, var2 + var4, var3 * 0.3F, var3 * 0.5F, var8.carry(a(19505, 7623705697276212200L ^ var6)));
      int var10 = 0;
      boolean var9 = false;

      float var10000;
      while (true) {
         if (var10 < a(2860, 3061112863020348617L ^ var6)) {
            var10000 = (float)var10;
            if (var6 <= 1L) {
               break;
            }

            if (var9) {
               var10000 /= 5.0F;
               break;
            }

            float var10001;
            float var10002;
            float var10003;
            float var10004;
            int var10005;
            label60: {
               float var11 = var10000 / 5.0F;
               var10001 = var1 + var3 * var11;
               var10002 = var2 + var4 * (0.1F + 0.1F * z((float)(var10 * 2) + var5 * 0.5F));
               var10003 = var4 * 0.18F;
               var10004 = var4 * 0.38F;
               var10005 = var10;
               if (var6 >= 0L) {
                  if (var9) {
                     break label60;
                  }

                  var10005 = var10 % 2;
               }

               var10005 = var10005 == 0 ? var8.carry(a(11323, 7244428873413612435L ^ var6)) : var8.carry(a(19275, 5824783700323185799L ^ var6));
            }

            var0.softCircle(var10001, var10002, var10003, var10004, var10005);
            var10++;
            if (!var9) {
               continue;
            }
         }

         if (var6 > 1L) {
            var10 = 0;

            while (true) {
               if (var10 >= a(28444, 1623170128281080015L ^ var6)) {
                  if (var6 >= 0L) {
                     var10 = 0;
                  }
                  break;
               }

               float var18 = var1;
               if (var9) {
                  var0.circle(
                     var1 + var3 * (var1 + 0.015F * z(var5 + (float)var10)),
                     var2 + var4 * (1.0F - var2),
                     0.6F,
                     GfxHelper_L.withAlpha(var8.carry(a(5812, 1077732180950641009L ^ var6)), 0.42F + 0.18F * z(var5 * 2.0F + (float)var10))
                  );
                  var10++;
                  if (var9) {
                     return;
                  }
                  break;
               }

               float var12 = var2;
               int var13 = 0;

               while (true) {
                  if (var13 > a(5795, 5322550061732227332L ^ var6)) {
                     if (var6 >= 0L) {
                        var10++;
                     }

                     var21 = var9;
                     break;
                  }

                  var21 = var9;
                  if (var6 <= 1L) {
                     break;
                  }

                  if (var9) {
                     var21 = var9;
                     break;
                  }

                  float var14 = (float)var13 / 10.0F;
                  boolean var22 = var9;
                  float var15 = var1 + var3 * (0.03F + (float)var10 * 0.16F + 0.06F * z(var14 * 5.0F + (float)var10 * 1.7F + var5));
                  float var16 = var2 + var4 * (1.15F - var14 * (0.6F + 0.22F * z((float)(var10 * 2) + 0.5F)));
                  if (var6 >= 0L) {
                     if (!var9) {
                        if (var13 > 0) {
                           float var17 = 1.0F - var14 * 0.78F;
                           var0.line(var18, var12, var15, var16, var3 * 0.11F * var17, var8.carry(a(10480, 4919596673635833646L ^ var6)));
                           var0.line(var18, var12, var15, var16, var3 * 0.045F * var17, var8.carry(a(22377, 3062735524941670577L ^ var6)));
                           var0.line(var18, var12, var15, var16, var3 * 0.012F * var17, var8.carry(a(22530, 6234844117211719592L ^ var6)));
                        }

                        var18 = var15;
                        var12 = var16;
                        var13++;
                     }

                     var22 = var9;
                  }

                  if (var22) {
                     if (var6 >= 0L) {
                        var10++;
                     }

                     var21 = var9;
                     break;
                  }
               }

               if (var21) {
                  if (var6 >= 0L) {
                     var10 = 0;
                  }
                  break;
               }
            }
         }

         if (var10 >= a(19477, 6527395781929350124L ^ var6)) {
            return;
         }

         var10000 = (float)((var10 * a(23009, 1556127965074957896L ^ var6) + a(14780, 1575515422939629173L ^ var6)) % a(15543, 850471761104683893L ^ var6))
            / 101.0F;
         break;
      }

      while (true) {
         float var19 = var10000;
         float var20 = (
               (float)((var10 * a(722, 2674379464017378684L ^ var6) + a(14981, 2610607939235267942L ^ var6)) % a(3830, 9079928951102959895L ^ var6)) / 97.0F
                  + var5 * 0.18F
            )
            % 1.0F;
         var0.circle(
            var1 + var3 * (var19 + 0.015F * z(var5 + (float)var10)),
            var2 + var4 * (1.0F - var20),
            0.6F,
            GfxHelper_L.withAlpha(var8.carry(a(5812, 1077732180950641009L ^ var6)), 0.42F + 0.18F * z(var5 * 2.0F + (float)var10))
         );
         if (var9 || ++var10 >= a(19477, 6527395781929350124L ^ var6)) {
            return;
         }

         var10000 = (float)((var10 * a(23009, 1556127965074957896L ^ var6) + a(14780, 1575515422939629173L ^ var6)) % a(15543, 850471761104683893L ^ var6))
            / 101.0F;
      }
   }

   private float C() {
      return (this.q - 18.0F) / 3.0F;
   }

   private float d(int var1) {
      int var2 = var1 / 3 * 3;
      int var3 = Math.min(3, this.m.length - var2);
      float var4 = (float)(var1 % 3) + (float)(3 - var3) * 0.5F;
      return this.S + var4 * (this.C() + 9.0F);
   }

   private float e(int var1) {
      return this.t + 38.0F + (float)(var1 / 3) * 91.0F;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 125670479991819L;
      if (this.I && this.H.S.visible() && var3 == 0) {
         for (int var6 = 0; var6 < this.m.length; var6++) {
            float var7 = this.d(var6);
            float var8 = this.e(var6);
            if (var1 >= var7 && var1 < var7 + this.C() && var2 >= var8 && var2 < var8 + 82.0F) {
               if (this.H.S.index() != var6) {
                  this.H.S.select(var6);
                  FabricListener_W.play(a(263057490 + 15984, 263057490 + 9649, (int)var4));
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static float z(float var0) {
      return (float)Math.sin((double)var0);
   }
   static {
      long var13 = 71060394342810L;
      String[] var11 = new String[12];
      int var9 = 0;
      String var8 = "T\u009a\u00adño\u0081\u0004-Wvâë\u0010û\u0088<\u0089µ]ö\u0001Äû¾\u0088½MÆ!éïRæ\u0088³\u008a¶ôgj8ZMÂµ¹\t\u0093\t\u0010ôqÃ\rØ\u00932'\u00915é\u0017¥L\u0014Å&gm¤só\u0012óì»³\u0007Ã\u009d\u0010i×¯õ!3/0\u0001«5`$Æ!øfz\u0086Ø\u009fmô;vb.LØ\u008bW\u0013\u007f\u0001\u009ct\u0092\u0019Äf¿n\u0010G9Ìx9óÏ\u0001\u000eV\u0081>6¢>\u0082Ü,î7\u0016-e¸¶»¦]\u00adô,-:¼\u000fàµÉ*@\u0006F\u0015Y®Û2Ë}]àNì\u008d(j\u0085í1\u0011Î]`Ô\u0082E#»nE1ø\u000f\u0011\u0083.nâº\u009d\u0085t\u001eç\u0087¤=mÞsÚ@\u0002³ÓíÖ|ø.\u0006Ôò½'Gûg-Ï®¡Ã8Ø?øÍ»÷1%\u0006·y¡tä:9\u009eÂ³ú\u0017ýÖ+\u001b\u000fð#õ\u008b@\f`[Ùé7ì\u0001;UØb\u0011¢\u0002fZ_\u000b&vãD\u008bÿ1/=2¦6o\u008eiØ\u0011%ó·å\u0099E.>òº[\u008bê{¼FR®õA±~£\u000b/óÕôÚ\u001e#\u0000ñ\u0099Z\u0086µ¾Í\u008býÓ:Ðt¥Gü\u0002ìÛ\u0099\u009a\u0005`;D\u0092|";
      int var10 = "T\u009a\u00adño\u0081\u0004-Wvâë\u0010û\u0088<\u0089µ]ö\u0001Äû¾\u0088½MÆ!éïRæ\u0088³\u008a¶ôgj8ZMÂµ¹\t\u0093\t\u0010ôqÃ\rØ\u00932'\u00915é\u0017¥L\u0014Å&gm¤só\u0012óì»³\u0007Ã\u009d\u0010i×¯õ!3/0\u0001«5`$Æ!øfz\u0086Ø\u009fmô;vb.LØ\u008bW\u0013\u007f\u0001\u009ct\u0092\u0019Äf¿n\u0010G9Ìx9óÏ\u0001\u000eV\u0081>6¢>\u0082Ü,î7\u0016-e¸¶»¦]\u00adô,-:¼\u000fàµÉ*@\u0006F\u0015Y®Û2Ë}]àNì\u008d(j\u0085í1\u0011Î]`Ô\u0082E#»nE1ø\u000f\u0011\u0083.nâº\u009d\u0085t\u001eç\u0087¤=mÞsÚ@\u0002³ÓíÖ|ø.\u0006Ôò½'Gûg-Ï®¡Ã8Ø?øÍ»÷1%\u0006·y¡tä:9\u009eÂ³ú\u0017ýÖ+\u001b\u000fð#õ\u008b@\f`[Ùé7ì\u0001;UØb\u0011¢\u0002fZ_\u000b&vãD\u008bÿ1/=2¦6o\u008eiØ\u0011%ó·å\u0099E.>òº[\u008bê{¼FR®õA±~£\u000b/óÕôÚ\u001e#\u0000ñ\u0099Z\u0086µ¾Í\u008býÓ:Ðt¥Gü\u0002ìÛ\u0099\u009a\u0005`;D\u0092|"
         .length();
      char var7 = '.';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var12;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var12 % 7) {
                     case 0 -> 90;
                     case 1 -> 4;
                     case 2 -> 105;
                     case 3 -> 115;
                     case 4 -> 123;
                     case 5 -> 99;
                     default -> 40;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var12;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var50;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[12];
                     long[] var4 = new long[79];
                     int var1 = 0;
                     String var2 = "JÍ¢\u0005V«\u0012X\u009fkÜò\u0098y²V/SñÎ\u0083\u0003&Cý\u0094C°O1V\u008bN à!Ûâ\u009b#Ç±N/Û\u0083ÆÝ\u009a\u008aäE¶ñ#ú\u0085/ÝaUF\u0099dI1p¶u\u0094j«]\u0006\u0083gÝJº\u0084\u0087V_þ\u0092Öµâqz\u001c9ÀN8¬\u0090\u0016Eü+; \u0002È4)\u009eÍÀò´ \u0003®©fUDÌmºÏ+å¡ÇE<dCçÑ866i\u0017 tÎl\u00040áøêéÓ4t'©û@Q'bÅì3HA\u0086»C\u0003\u0082²Ì4\u009a\u0006]\u0000Ì]Bq\u009fQt\u009d\u000e&\u0005\u0094\u0005×öóØ93.äiÃ,cëY`8 -c¬£@{\u008dÍ\räÓòÒ§¥ÇVÒ\u009ar©fÕê\u008a\u009c\u0088(\u000e¿÷Èù\u0016Çl\fé7\u001a\u0083ËÎI¤\u001aTot\u008cF\u0097ÿÿv/8[±r!ÏN\u000b`\u0094%dú`\u0017°Ù\u007fõ\u0091ï\\\\ÌHÙ\b\u0017þç·Ö*XF\u0014\u0015%c³»:}\u0019pÅï\u0018+îÄü\u0089)>µ\u00952Ú0\u0098óæ¾\u0087lzgþ¼+\t·)â\u0084á\u0084ô\u00852\u0091Wd8ºé±Á)ª\u0002zû¨æC¡\u008d¼È\u0094\u008f\u0097¾í´Ïúâ¸\r\u0013\u0098zC\u009f\u0090ø>Lv\u0096Íqü¶=}ÇýPp2|\f\u0087\u009a\u009cG\u0087KD}U:\u007f 1\u0083aÍëæ¶ðp6¯B\u000e[\u0095\b\u0018µÑ\u0014\u0006\u0097ù\u008c)>\u0080ü\u009aáKóX.µö4\u000fX÷Ù\u0080<ñõ×w\u0090ç*7ï}\u00960\u008a°øÊ®ÿX\u0090\u0005\u0010\u001dú\u0092¤]º¨%ê\fzoºÂþ\u0082ê¡Èûi3¯Pj\u001f\u0018!\u008d\u001c9\u0098\u0001Li^*Ù1õè\u0085,¼G\u009aw¹M#ÀwöhöpP\u000fÀ\u009aW¢\u001f!\u0007£<@\u0092Áhä\u009cuG\u008d¾;¥u\u0005\\Òmx:\u009dD\u0083\u001b`\u009d\u008c\u0001\u0003IÌk\bß¼5<Ç\u0080CÑ\u008b.\u001d\u0094á¥¡ßì\u0092=®¹\u0098¨0\u001dñT\u0084£P@«I$\u0096#ðô\u008cöoû/";
                     int var3 = "JÍ¢\u0005V«\u0012X\u009fkÜò\u0098y²V/SñÎ\u0083\u0003&Cý\u0094C°O1V\u008bN à!Ûâ\u009b#Ç±N/Û\u0083ÆÝ\u009a\u008aäE¶ñ#ú\u0085/ÝaUF\u0099dI1p¶u\u0094j«]\u0006\u0083gÝJº\u0084\u0087V_þ\u0092Öµâqz\u001c9ÀN8¬\u0090\u0016Eü+; \u0002È4)\u009eÍÀò´ \u0003®©fUDÌmºÏ+å¡ÇE<dCçÑ866i\u0017 tÎl\u00040áøêéÓ4t'©û@Q'bÅì3HA\u0086»C\u0003\u0082²Ì4\u009a\u0006]\u0000Ì]Bq\u009fQt\u009d\u000e&\u0005\u0094\u0005×öóØ93.äiÃ,cëY`8 -c¬£@{\u008dÍ\räÓòÒ§¥ÇVÒ\u009ar©fÕê\u008a\u009c\u0088(\u000e¿÷Èù\u0016Çl\fé7\u001a\u0083ËÎI¤\u001aTot\u008cF\u0097ÿÿv/8[±r!ÏN\u000b`\u0094%dú`\u0017°Ù\u007fõ\u0091ï\\\\ÌHÙ\b\u0017þç·Ö*XF\u0014\u0015%c³»:}\u0019pÅï\u0018+îÄü\u0089)>µ\u00952Ú0\u0098óæ¾\u0087lzgþ¼+\t·)â\u0084á\u0084ô\u00852\u0091Wd8ºé±Á)ª\u0002zû¨æC¡\u008d¼È\u0094\u008f\u0097¾í´Ïúâ¸\r\u0013\u0098zC\u009f\u0090ø>Lv\u0096Íqü¶=}ÇýPp2|\f\u0087\u009a\u009cG\u0087KD}U:\u007f 1\u0083aÍëæ¶ðp6¯B\u000e[\u0095\b\u0018µÑ\u0014\u0006\u0097ù\u008c)>\u0080ü\u009aáKóX.µö4\u000fX÷Ù\u0080<ñõ×w\u0090ç*7ï}\u00960\u008a°øÊ®ÿX\u0090\u0005\u0010\u001dú\u0092¤]º¨%ê\fzoºÂþ\u0082ê¡Èûi3¯Pj\u001f\u0018!\u008d\u001c9\u0098\u0001Li^*Ù1õè\u0085,¼G\u009aw¹M#ÀwöhöpP\u000fÀ\u009aW¢\u001f!\u0007£<@\u0092Áhä\u009cuG\u008d¾;¥u\u0005\\Òmx:\u009dD\u0083\u001b`\u009d\u008c\u0001\u0003IÌk\bß¼5<Ç\u0080CÑ\u008b.\u001d\u0094á¥¡ßì\u0092=®¹\u0098¨0\u001dñT\u0084£P@«I$\u0096#ðô\u008cöoû/"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var28 = var1++;
                        long var39 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var13;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var0 >= var3) {
                                    c = var4;
                                    e = new Integer[79];
                                    U = a(2420, var13 ^ 806979828560667022L);
                                    D = new int[]{-3431681, -1906705, -3756065, -4089105, -4856599, -5520687, -1379336, -18584};
                                    j = (D.length + 3 - 1) / 3;
                                    k = 38.0F + (float)j * 82.0F + (float)(j - 1) * 9.0F + 33.0F;
                                    s = new String[]{
                                       a(-160429680 - -14789, -160429680 - -26157, (int)var13),
                                       a(-160429680 - -14784, -160429680 - -21072, (int)var13),
                                       a(-160429680 - -14797, 160429680 - 13102, (int)var13),
                                       a(-160429680 - -14791, -160429680 - -3316, (int)var13),
                                       a(-160429680 - -14785, -160429680 - -715, (int)var13),
                                       a(-160429680 - -14790, -160429680 - -27934, (int)var13),
                                       a(-160429680 - -14798, 160429680 - 7717, (int)var13),
                                       a(-160429680 - -14786, -160429680 - -8105, (int)var13)
                                    };
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u001b%]Æ|\u001f*t# \u007fEU\u009alS";
                                 var3 = "\u001b%]Æ|\u001f*t# \u007fEU\u009alS".length();
                                 var0 = 0;
                           }

                           int var30 = var0;
                           var0 += 8;
                           var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var28 = var1++;
                           var39 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var50;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "®|¸\b\";2SÁ\u0017=>'Í%\u0088@j·\u001fùµªr\u000eÐ¸\u0017E!\u008eöÖ_/sÏ\u009aûòOÃ\u0095\u000bDig\u0001çæìß´\u0017ÔÁ\u0084";
                  var10 = "®|¸\b\";2SÁ\u0017=>'Í%\u0088@j·\u001fùµªr\u000eÐ¸\u0017E!\u008eöÖ_/sÏ\u009aûòOÃ\u0095\u000bDig\u0001çæìß´\u0017ÔÁ\u0084".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -17713) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 16;
            case 1 -> 181;
            case 2 -> 109;
            case 3 -> 39;
            case 4 -> 44;
            case 5 -> 238;
            case 6 -> 134;
            case 7 -> 254;
            case 8 -> 62;
            case 9 -> 119;
            case 10 -> 104;
            case 11 -> 103;
            case 12 -> 59;
            case 13 -> 70;
            case 14 -> 216;
            case 15 -> 191;
            case 16 -> 251;
            case 17 -> 215;
            case 18 -> 80;
            case 19 -> 9;
            case 20 -> 117;
            case 21 -> 187;
            case 22 -> 214;
            case 23 -> 234;
            case 24 -> 66;
            case 25 -> 193;
            case 26 -> 52;
            case 27 -> 68;
            case 28 -> 127;
            case 29 -> 42;
            case 30 -> 162;
            case 31 -> 10;
            case 32 -> 63;
            case 33 -> 186;
            case 34 -> 98;
            case 35 -> 211;
            case 36 -> 26;
            case 37 -> 87;
            case 38 -> 123;
            case 39 -> 247;
            case 40 -> 43;
            case 41 -> 15;
            case 42 -> 7;
            case 43 -> 183;
            case 44 -> 65;
            case 45 -> 225;
            case 46 -> 88;
            case 47 -> 92;
            case 48 -> 114;
            case 49 -> 255;
            case 50 -> 90;
            case 51 -> 141;
            case 52 -> 19;
            case 53 -> 170;
            case 54 -> 194;
            case 55 -> 171;
            case 56 -> 150;
            case 57 -> 228;
            case 58 -> 0;
            case 59 -> 95;
            case 60 -> 178;
            case 61 -> 203;
            case 62 -> 49;
            case 63 -> 121;
            case 64 -> 106;
            case 65 -> 144;
            case 66 -> 196;
            case 67 -> 58;
            case 68 -> 143;
            case 69 -> 100;
            case 70 -> 169;
            case 71 -> 45;
            case 72 -> 81;
            case 73 -> 252;
            case 74 -> 244;
            case 75 -> 142;
            case 76 -> 17;
            case 77 -> 174;
            case 78 -> 93;
            case 79 -> 163;
            case 80 -> 199;
            case 81 -> 41;
            case 82 -> 201;
            case 83 -> 182;
            case 84 -> 250;
            case 85 -> 75;
            case 86 -> 185;
            case 87 -> 253;
            case 88 -> 23;
            case 89 -> 96;
            case 90 -> 168;
            case 91 -> 72;
            case 92 -> 97;
            case 93 -> 89;
            case 94 -> 57;
            case 95 -> 165;
            case 96 -> 195;
            case 97 -> 224;
            case 98 -> 207;
            case 99 -> 11;
            case 100 -> 161;
            case 101 -> 101;
            case 102 -> 38;
            case 103 -> 175;
            case 104 -> 248;
            case 105 -> 227;
            case 106 -> 5;
            case 107 -> 35;
            case 108 -> 217;
            case 109 -> 164;
            case 110 -> 83;
            case 111 -> 53;
            case 112 -> 153;
            case 113 -> 126;
            case 114 -> 111;
            case 115 -> 77;
            case 116 -> 46;
            case 117 -> 47;
            case 118 -> 138;
            case 119 -> 154;
            case 120 -> 107;
            case 121 -> 128;
            case 122 -> 33;
            case 123 -> 242;
            case 124 -> 145;
            case 125 -> 243;
            case 126 -> 129;
            case 127 -> 167;
            case 128 -> 115;
            case 129 -> 51;
            case 130 -> 172;
            case 131 -> 48;
            case 132 -> 218;
            case 133 -> 67;
            case 134 -> 237;
            case 135 -> 166;
            case 136 -> 124;
            case 137 -> 14;
            case 138 -> 130;
            case 139 -> 221;
            case 140 -> 108;
            case 141 -> 105;
            case 142 -> 54;
            case 143 -> 4;
            case 144 -> 73;
            case 145 -> 226;
            case 146 -> 235;
            case 147 -> 206;
            case 148 -> 12;
            case 149 -> 69;
            case 150 -> 249;
            case 151 -> 61;
            case 152 -> 189;
            case 153 -> 13;
            case 154 -> 213;
            case 155 -> 122;
            case 156 -> 200;
            case 157 -> 157;
            case 158 -> 179;
            case 159 -> 148;
            case 160 -> 120;
            case 161 -> 236;
            case 162 -> 112;
            case 163 -> 223;
            case 164 -> 198;
            case 165 -> 36;
            case 166 -> 232;
            case 167 -> 208;
            case 168 -> 21;
            case 169 -> 156;
            case 170 -> 205;
            case 171 -> 177;
            case 172 -> 190;
            case 173 -> 20;
            case 174 -> 99;
            case 175 -> 18;
            case 176 -> 146;
            case 177 -> 210;
            case 178 -> 30;
            case 179 -> 133;
            case 180 -> 219;
            case 181 -> 192;
            case 182 -> 222;
            case 183 -> 151;
            case 184 -> 102;
            case 185 -> 113;
            case 186 -> 91;
            case 187 -> 56;
            case 188 -> 152;
            case 189 -> 212;
            case 190 -> 173;
            case 191 -> 55;
            case 192 -> 209;
            case 193 -> 6;
            case 194 -> 118;
            case 195 -> 40;
            case 196 -> 28;
            case 197 -> 94;
            case 198 -> 158;
            case 199 -> 159;
            case 200 -> 233;
            case 201 -> 180;
            case 202 -> 231;
            case 203 -> 31;
            case 204 -> 8;
            case 205 -> 137;
            case 206 -> 25;
            case 207 -> 220;
            case 208 -> 116;
            case 209 -> 131;
            case 210 -> 147;
            case 211 -> 24;
            case 212 -> 34;
            case 213 -> 155;
            case 214 -> 204;
            case 215 -> 37;
            case 216 -> 2;
            case 217 -> 27;
            case 218 -> 176;
            case 219 -> 239;
            case 220 -> 135;
            case 221 -> 64;
            case 222 -> 197;
            case 223 -> 188;
            case 224 -> 32;
            case 225 -> 125;
            case 226 -> 246;
            case 227 -> 71;
            case 228 -> 82;
            case 229 -> 50;
            case 230 -> 241;
            case 231 -> 245;
            case 232 -> 86;
            case 233 -> 202;
            case 234 -> 136;
            case 235 -> 60;
            case 236 -> 29;
            case 237 -> 74;
            case 238 -> 3;
            case 239 -> 230;
            case 240 -> 229;
            case 241 -> 132;
            case 242 -> 22;
            case 243 -> 160;
            case 244 -> 1;
            case 245 -> 85;
            case 246 -> 79;
            case 247 -> 110;
            case 248 -> 139;
            case 249 -> 149;
            case 250 -> 78;
            case 251 -> 76;
            case 252 -> 240;
            case 253 -> 140;
            case 254 -> 84;
            default -> 184;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20812;
      if (e[var3] == null) {
         e[var3] = (int)(c[var3] ^ var1);
      }

      return e[var3];
   }
}
