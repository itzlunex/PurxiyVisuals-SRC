package dev.purxiy.features.creamykeys;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreamykeysSoundStyle {
   private static final float r = 14.0F;
   private static final float k = 210.0F;
   private static final float L = 250.0F;
   private static final float J = 268.0F;
   private static final float x = 82.0F;
   private static final float Z = 10.0F;
   public static final float W = 360.0F;
   private static final int B = 0;
   private static final int i = 1;
   private static final int v;
   private static final CreamyKeySounds.Style[] G;
   private static final long g;
   private static final long n;
   private static final long a;
   private static final CreamykeysSoundStyle.Inner_t[] u;
   private static final CreamykeysSoundStyle.Inner_x[][] m;
   private static final int t;
   private final CreamyKeysModule V;
   private final AssetHelper_O[] d;
   private final AssetHelper_O[] C;
   private final long[] c;
   private final long[] N;
   private final float[] D;
   private final float[] j;
   private final float[] P;
   private final float[] F;
   private final AssetHelper_O[] H;
   private final AssetHelper_O[] e;
   private final long[] S;
   private final long[] I;
   private final AssetHelper_O[] U;
   private final long[] Q;
   private final AssetHelper_O y;
   private final AssetHelper_O E;
   private final List<CreamykeysSoundStyle.Inner_v> f;
   private int K;
   private int s;
   private long p;
   private float R;
   private float z;
   private float l;
   private float T;
   private float o;
   private float w;
   private float A;
   private float q;
   private boolean X;
   private static final String[] b;
   private static final String[] h;
   private static final long[] M;
   private static final Integer[] O;
   private static final long[] Y;
   private static final Long[] ab;

   public CreamykeysSoundStyle(CreamyKeysModule var1) {
      this.d = new AssetHelper_O[t];
      this.C = new AssetHelper_O[t];
      this.c = new long[t];
      this.N = new long[t];
      this.D = new float[t];
      this.j = new float[t];
      this.P = new float[t];
      this.F = new float[t];
      this.H = new AssetHelper_O[3];
      this.e = new AssetHelper_O[3];
      this.S = new long[3];
      this.I = new long[3];
      this.U = new AssetHelper_O[4];
      this.Q = new long[4];
      this.y = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      this.E = new AssetHelper_O(0.0F, 160.0F, 18.0F);
      this.f = new ArrayList<>();
      this.s = -1;
      this.V = var1;

      for (int var2 = 0; var2 < t; var2++) {
         this.d[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
         this.C[var2] = new AssetHelper_O(0.0F, 520.0F, 30.0F);
      }

      for (int var3 = 0; var3 < 3; var3++) {
         this.H[var3] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
         this.e[var3] = new AssetHelper_O(0.0F, 520.0F, 30.0F);
      }

      for (int var4 = 0; var4 < 4; var4++) {
         this.U[var4] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 21702218412346L;
      long var8 = var6 ^ 17904672265050L;
      long var10 = (var6 ^ 4191240259626L) >>> 32;
      int var12 = (int)((var6 ^ 4191240259626L) << 32 >>> 32);
      int var13 = (int)((var6 ^ 91225094827642L) >>> 32);
      long var14 = (var6 ^ 91225094827642L) << 32 >>> 32;
      long var10001 = var6 ^ 124049117256097L;
      int var16 = (int)((var6 ^ 124049117256097L) >>> 32);
      int var17 = (int)((var6 ^ 124049117256097L) << 32 >>> 48);
      int var18 = (int)(var10001 << 48 >>> 48);
      this.R = var2;
      this.z = var3;
      this.l = var4;
      this.X = var5 && !var1.masked();
      if (var5) {
         this.V.audition();
      }

      GfxAlphaDepth var19 = var1.canvas;
      long var20 = System.nanoTime();
      int var22 = this.V.style().ordinal();
      if (this.s != var22) {
         this.K = this.s < 0 ? var22 : this.s;
         this.s = var22;
         this.y.snap(this.K == var22 ? 1.0F : 0.0F).target(1.0F);
      }

      float var23 = Math.clamp(this.y.update(dev.purxiy.core.asset.AssetMode.PANEL.dt(var1.dt)), 0.0F, 1.0F);
      CreamykeysSoundStyle.Inner_t var24 = u[this.K].mix(u[this.s], var23);
      float var26 = var3 + 14.0F;
      float var28 = 210.0F;
      this.t(var10, var19, var12, var2, var26, var4, var28, var24, var22);
      var19.pushClip(var2 + 1.0F, var26 + 1.0F, var4 - 2.0F, var28 - 2.0F, 15.0F);
      this.a(var1, var19, var2, var26, var8, var4, var28, var24, var20);
      this.G(var16, (short)var17, var19, var20, var18);
      var19.popClip();
      int var10002 = -251392260 - -((char)-31116);
      var19.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Sound style", var2, var3 + 250.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var10002 = G.length;
      var19.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         var10002 + " recordings",
         var2 + var4,
         var3 + 250.0F,
         10.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.RIGHT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      this.t(var13, var1, var19, var14, var22, var20);
   }

   private void t(long var1, GfxAlphaDepth var3, int var4, float var5, float var6, float var7, float var8, CreamykeysSoundStyle.Inner_t var9, int var10) {
      long var11 = var1 << 32 | (long)var4 << 32 >>> 32;
      var3.roundRectGradient(
         var5,
         var6,
         var7,
         var8,
         16.0F,
         90.0F,
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(6937, 2105444672890945863L ^ var11)),
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(25708, 1261566773015395856L ^ var11))
      );
      var3.pushClip(var5 + 1.0F, var6 + 1.0F, var7 - 2.0F, var8 - 2.0F, 15.0F);
      var3.glowCircle(var5 + var7 / 2.0F, var6 + var8 * 0.3F, var7 * 0.2F, 150.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var9.W, 0.11F));
      var3.glowCircle(var5 + var7 / 2.0F, var6 - 10.0F, var7 * 0.12F, 90.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.05F));
      var3.popClip();
      var3.roundRectOutlineGradient(
         var5,
         var6,
         var7,
         var8,
         16.0F,
         1.0F,
         90.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(24864, 5836723494615300958L ^ var11)), 0.24F),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(18139, 5150442651862375587L ^ var11)), 0.08F)
      );
      var3.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         "0" + (var10 + 1) + a(677894040 - 14911, 677894040 - 12160, (int)var11) + G[var10].F.toUpperCase(Locale.ROOT),
         var5 + 16.0F,
         var6 + 18.0F,
         8.6F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE,
         0.06F
      );
      String var13 = a(677894040 - 14932, -677894040 - -17473, (int)var11);
      float var14 = var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 9.5F) + 36.0F;
      float var15 = var5 + var7 - 14.0F - var14;
      float var16 = var6 + 8.0F;
      var3.roundRect(var15, var16, var14, 22.0F, 7.0F, a(23156, 938798053381767184L ^ var11));
      var3.roundRectOutline(var15, var16, var14, 22.0F, 7.0F, 1.0F, a(9446, 7568335130682556090L ^ var11));
      var3.icon(
         a(677894040 - 14908, -677894040 - -11545, (int)var11), var15 + 14.0F, var16 + 11.0F, 11.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, var9.W, 0.55F)
      );
      var3.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var15 + 26.0F, var16 + 11.0F, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      if (this.V.Z.floatValue() <= 0.001F) {
         String var17 = a(677894040 - 14921, 677894040 - 4903, (int)var11);
         float var18 = var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var17, 9.5F) + 34.0F;
         float var19 = var5 + var7 / 2.0F - var18 / 2.0F;
         float var20 = var6 + var8 - 30.0F;
         var3.roundRect(var19, var20, var18, 22.0F, 11.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(6410, 2387904810990388070L ^ var11)), 0.8F));
         var3.roundRectOutline(var19, var20, var18, 22.0F, 11.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(28017, 5750367538483672862L ^ var11), 0.35F));
         var3.icon(a(677894040 - 14930, -677894040 + -1574, (int)var11), var19 + 14.0F, var20 + 11.0F, 11.0F, a(16090, 3085305072024118415L ^ var11));
         var3.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var17, var19 + 25.0F, var20 + 11.0F, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }
   }

   private void a(UiCanvas var1, GfxAlphaDepth var2, float var3, float var4, long var5, float var7, float var8, CreamykeysSoundStyle.Inner_t var9, long var10) {
      long var10001 = var5 ^ 122966183628465L;
      int var12 = (int)((var5 ^ 122966183628465L) >>> 32);
      int var13 = (int)((var5 ^ 122966183628465L) << 32 >>> 56);
      int var14 = (int)(var10001 << 40 >>> 40);
      long var15 = var5 ^ 36693256826297L;
      float var17 = Math.min((var7 - 52.0F) / 18.85F, 31.0F);
      this.q = var17;
      float var18 = 15.9F * var17;
      float var19 = 4.9F * var17;
      float var20 = var18 + 0.95F * var17 + 2.0F * var17;
      float var21 = var3 + (var7 - var20) / 2.0F;
      float var22 = var4 + 38.0F + (var8 - 38.0F - 22.0F - var19) / 2.0F;
      this.D(var1, var2, var21, var22, var18, var19, var17, var9, var12, (byte)var13, var10, var14);
      this.w = 2.0F * var17;
      this.A = 3.55F * var17;
      this.T = var21 + var18 + 0.95F * var17;
      this.o = var22 + (var19 - this.A) / 2.0F + 0.25F * var17;
      this.d(var1, var2, this.T, this.o, this.w, this.A, var17, var15, var9, var10);
   }

   private void D(UiCanvas var1, GfxAlphaDepth var2, float var3, float var4, float var5, float var6, float var7, CreamykeysSoundStyle.Inner_t var8, int var9, byte var10, long var11, int var13) {
      boolean var46 = false;
      long var47 = 0L;
      long[] var55 = null;
      long var14 = (long)var9 << 32 | (long)var10 << 56 >>> 32 | (long)var13 << 40 >>> 40;
      long var16 = var14 ^ 68813893350534L;
      long var18 = var14 ^ 16101013455274L;
      long var10001 = var14 ^ 20324082087920L;
      int var20 = (int)((var14 ^ 20324082087920L) >>> 32);
      int var21 = (int)((var14 ^ 20324082087920L) << 32 >>> 48);
      int var22 = (int)(var10001 << 48 >>> 48);
      float var24 = 0.42F * var7;
      float var25 = 0.2F * var7;
      var2.push();
      var2.translate(var3 + var5 / 2.0F, var4 + var6 + var25 * 0.6F);
      var2.scale(1.0F, 0.16F);
      var2.softCircle(0.0F, 0.0F, var5 * 0.5F, 60.0F, a(32251, 4684951534945546840L ^ var14));
      var2.pop();
      byte var23 = 0;
      var2.shadow(var3, var4, var5, var6 + var25, var24, 28.0F, 0.0F, 0.0F, 12.0F, a(12675, 4367771383416421932L ^ var14));
      var2.roundRect(var3, var4 + var25, var5, var6, var24, dev.purxiy.gfx.GfxHelper_L.shade(var8.u, -0.34F));
      var2.roundRectGradient(var3, var4, var5, var6, var24, 90.0F, dev.purxiy.gfx.GfxHelper_L.shade(var8.u, 0.07F), dev.purxiy.gfx.GfxHelper_L.shade(var8.u, -0.09F));
      var2.roundRectOutlineGradient(var3, var4, var5, var6, var24, 1.0F, 90.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.42F), dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.02F));
      float var26 = 0.45F * var7;
      var2.roundRect(
         var3 + var26 - 0.13F * var7,
         var4 + var26 - 0.13F * var7,
         var5 - var26 * 2.0F + 0.26F * var7,
         var6 - var26 * 2.0F + 0.26F * var7,
         0.2F * var7,
         dev.purxiy.gfx.GfxHelper_L.shade(var8.u, -0.22F)
      );
      float var27 = 0.085F * var7;
      int var28 = 0;
      int var29 = 0;

      while (var29 < m.length) {
         float var30 = var3 + var26;
         float var31 = var4 + var26 + (float)var29 * var7;
         CreamykeysSoundStyle.Inner_x[] var32 = m[var29];
         int var33 = var32.length;
         int var34 = 0;

         int var10000;
         label164: {
            while (true) {
               if (var34 < var33) {
                  CreamykeysSoundStyle.Inner_x var35 = var32[var34];
                  var10000 = var23;
                  if (var13 < 0) {
                     break label164;
                  }

                  if (var23 != 0) {
                     break;
                  }

                  float var36;
                  label158: {
                     label173: {
                        var36 = var35.units() * var7;
                        this.D[var28] = var30 + var27 / 2.0F;
                        this.j[var28] = var31 + var27 / 2.0F;
                        this.P[var28] = var36 - var27;
                        this.F[var28] = var7 - var27;
                        var46 = this.X;
                        byte var54 = var23;
                        if (var9 >= 0) {
                           if (var23 == 0) {
                              if (!this.X) {
                                 break label173;
                              }

                              var46 = var1.hover(this.d[var28], this.D[var28], this.j[var28], this.P[var28], this.F[var28], UiCanvas.e.HAND);
                           }

                           var54 = var23;
                        }

                        if (var54 != 0) {
                           break label158;
                        }

                        if (var46) {
                           var46 = true;
                           break label158;
                        }
                     }

                     var46 = false;
                  }

                  float var38;
                  int var10002;
                  label144: {
                     boolean var37 = var46;
                     var38 = this.d[var28].target(var37 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
                     long var39 = this.V.lastPress(var35.key());
                     var47 = var39;
                     if (var23 == 0) {
                        if (var39 != 0L) {
                           var47 = var39;
                           var55 = this.N;
                           var10002 = var28;
                           if (var23 != 0) {
                              break label144;
                           }

                           if (var39 != this.N[var28]) {
                              label139: {
                                 CreamykeysSoundStyle var48 = this;
                                 int var56 = var23;
                                 if (var13 > 0) {
                                    if (var23 == 0) {
                                       label134: {
                                          long var49 = this.N[var28];
                                          var10001 = 0L;
                                          if (var10 > 0) {
                                             if (var49 != 0L) {
                                                break label134;
                                             }

                                             var49 = var11 - var39;
                                             var10001 = b(20429, 8989433282630441111L ^ var14);
                                          }

                                          if (var49 >= var10001) {
                                             break label139;
                                          }
                                       }

                                       var48 = this;
                                    }

                                    var56 = var28;
                                 }

                                 var48.T(var56, var35, var20, (char)var21, (char)var22, var8, var39);
                              }

                              this.N[var28] = var39;
                           }
                        }

                        var47 = var11;
                     }

                     var55 = this.c;
                     var10002 = var28;
                  }

                  long var60;
                  var10000 = (var60 = var47 - var55[var10002]) == 0L ? 0 : (var60 < 0L ? -1 : 1);
                  label116:
                  if (var23 == 0) {
                     if (var10000 >= 0) {
                        var10000 = ((this.V.physicallyDown(var35.key())) ? 1 : 0);
                        if (var23 != 0) {
                           break label116;
                        }

                        if (var10000 == 0) {
                           var10000 = 0;
                           break label116;
                        }
                     }

                     var10000 = 1;
                  }

                  float var42;
                  label177: {
                     int var41 = var10000;
                     var42 = this.C[var28].target(var41 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
                     CreamykeysSoundStyle.Inner_x var51 = var35;
                     if (var23 == 0) {
                        var10000 = var35.role();
                        if (var13 < 0) {
                           break label177;
                        }

                        if (var10000 == 2) {
                           var10000 = var8.b;
                           break label177;
                        }

                        var51 = var35;
                     }

                     var10000 = var51.role();
                     byte var58 = var23;
                     if (var13 > 0) {
                        if (var23 != 0) {
                           break label177;
                        }

                        var58 = 1;
                     }

                     var10000 = var10000 == var58 ? var8.i : var8.B;
                  }

                  int var43;
                  label95: {
                     var43 = var10000;
                     var10000 = var35.role();
                     byte var59 = var23;
                     if (var13 >= 0) {
                        if (var23 != 0) {
                           break label95;
                        }

                        var59 = 2;
                     }

                     var10000 = var10000 == var59 ? var8.h : var8.e;
                  }

                  int var44 = var10000;
                  float var45 = Math.max(0.0F, 1.0F - (float)(var11 - this.K(var18, var28)) / 2.6E8F);
                  n(var2, this.D[var28], this.j[var28], this.P[var28], var16, this.F[var28], var7, var35, var43, var44, var38, var42, var45, var8.W);
                  var30 += var36;
                  var28++;
                  var34++;
                  if (var23 == 0) {
                     continue;
                  }
               }

               if (var9 >= 0) {
                  var29++;
               }
               break;
            }

            var10000 = var23;
         }

         if (var10000 != 0) {
            break;
         }
      }
   }

   private long K(long var1, int var3) {
      return Math.max(this.N[var3], this.c[var3] - b(3935, 2828866910909110698L ^ var1));
   }

   private static void n(
      GfxAlphaDepth var0,
      float var1,
      float var2,
      float var3,
      long var4,
      float var6,
      float var7,
      CreamykeysSoundStyle.Inner_x var8,
      int var9,
      int var10,
      float var11,
      float var12,
      float var13,
      int var14
   ) {
      byte var15;
      float var21;
      float var22;
      float var23;
      float var24;
      CreamykeysSoundStyle.Inner_x var26;
      label45: {
         float var16 = Math.clamp(var12, 0.0F, 1.2F) * 0.075F * var7;
         float var17 = 0.17F * var7;
         var0.shadow(var1, var2 + 0.06F * var7, var3, var6, var17, 0.3F * var7, 0.0F, 0.0F, 0.05F * var7, a(1741, 2106445415443168727L ^ var4));
         var0.roundRectGradient(
            var1, var2 + var16 * 0.45F, var3, var6 - var16 * 0.45F, var17, 90.0F, dev.purxiy.gfx.GfxHelper_L.shade(var9, -0.15F), dev.purxiy.gfx.GfxHelper_L.shade(var9, -0.34F)
         );
         float var18 = 0.105F * var7;
         float var19 = 0.05F * var7;
         float var20 = 0.2F * var7;
         var21 = var1 + var18;
         var22 = var2 + var19 + var16;
         var23 = var3 - var18 * 2.0F;
         var24 = var6 - var19 - var20;
         var0.roundRectGradient(
            var21,
            var22,
            var23,
            var24,
            var17 * 0.78F,
            90.0F,
            dev.purxiy.gfx.GfxHelper_L.shade(var9, 0.12F + var11 * 0.06F),
            dev.purxiy.gfx.GfxHelper_L.shade(var9, -0.035F + var11 * 0.05F)
         );
         var15 = 0;
         var0.roundRectOutlineGradient(
            var21, var22, var23, var24, var17 * 0.78F, 0.8F, 90.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.38F), dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.0F)
         );
         float var28;
         int var10000 = (var28 = var13 - 0.01F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
         int var10001 = var15;
         if (var4 > 1L) {
            if (var15 == 0) {
               if (var10000 > 0) {
                  var0.glow(var21, var22, var23, var24, var17, 0.5F * var7, dev.purxiy.gfx.GfxHelper_L.withAlpha(var14, 0.5F * var13));
               }

               var26 = var8;
               if (var15 != 0) {
                  break label45;
               }

               var10000 = var8.key();
            }

            var10001 = a(9352, 5601538386150449066L ^ var4);
         }

         if (var10000 == var10001) {
            var0.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               a(-2134999230 - -((char)-17208), 2134999230 - (char)-8092, (int)var4),
               var21 + var23 / 2.0F,
               var22 + var24 / 2.0F,
               0.25F * var7,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(var10, 0.42F),
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE,
               0.18F
            );
            if (var15 == 0) {
               return;
            }
         }

         var26 = var8;
      }

      String var27 = var26.label();
      if (var15 == 0) {
         if (var27.isEmpty()) {
            return;
         }

         var27 = var8.label();
      }

      float var25 = var27.length() > 1 ? 0.25F * var7 : 0.32F * var7;
      var0.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var8.label(), var21 + var23 / 2.0F, var22 + var24 / 2.0F, var25, var10, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }
   private void d(UiCanvas var1, GfxAlphaDepth var2, float var3, float var4, float var5, float var6, float var7, long var8, CreamykeysSoundStyle.Inner_t var10, long var11) {
      boolean var46 = false;
      long[] var49 = null;
      long var50 = 0L;
      CreamykeysSoundStyle var53 = null;
      float var54 = 0.0F;
      float var55 = 0.0F;
      byte var57 = 0;
      byte var58 = 0;
      long var13 = var8 ^ 82166396273078L;
      long var15 = var8 ^ 48536969032747L;
      float var18 = var6 * 0.42F;
      float[] var19 = new float[3];
      byte var17 = 0;
      int var20 = 0;

      float[] var10000;
      while (true) {
         if (var20 < 3) {
            var10000 = this.q(var20, var15);
            if (var17 != 0) {
               break;
            }

            float[] var21;
            label255: {
               label265: {
                  var21 = var10000;
                  var46 = this.X;
                  byte var10001 = var17;
                  if (var8 > 0L) {
                     if (var17 == 0) {
                        if (!this.X) {
                           break label265;
                        }

                        var46 = var1.hover(this.H[var20], var21[0], var21[1], var21[2], var21[3], UiCanvas.e.HAND);
                     }

                     var10001 = var17;
                  }

                  if (var10001 != 0) {
                     break label255;
                  }

                  if (var46) {
                     var46 = true;
                     break label255;
                  }
               }

               var46 = false;
            }

            boolean var22 = var46;
            var19[var20] = this.H[var20].target(var22 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            byte var47 = var17;
            long var23 = this.V.lastClick(var20);
            if (var8 > 0L) {
               if (var17 == 0) {
                  label267: {
                     long var48 = var23;
                     if (var8 > 0L) {
                        if (var23 == 0L) {
                           break label267;
                        }

                        var48 = var23;
                     }

                     int var60;
                     label235: {
                        label268: {
                           if (var17 == 0) {
                              if (var48 == this.I[var20]) {
                                 break label267;
                              }

                              var49 = this.I;
                              var60 = var17;
                              if (var8 < 0L) {
                                 break label235;
                              }

                              if (var17 != 0) {
                                 break label268;
                              }

                              var48 = this.I[var20];
                           }

                           if (var48 != 0L) {
                              this.o(var21[0] + var21[2] / 2.0F, var21[1] + var21[3] / 2.0F, var13, var7 * 1.4F, var10.W, var23);
                           }

                           var49 = this.I;
                        }

                        var60 = var20;
                     }

                     var49[var60] = var23;
                  }

                  var20++;
               }

               var47 = var17;
            }

            if (var47 == 0) {
               continue;
            }
         }

         var10000 = new float[3];
         break;
      }

      float[] var37 = var10000;
      int var38 = 0;

      label213:
      while (true) {
         int var51;
         if (var38 < 3) {
            var50 = var11;
            if (var17 != 0) {
               break;
            }

            long var63;
            var51 = (var63 = var11 - this.S[var38]) == 0L ? 0 : (var63 < 0L ? -1 : 1);
            if (var17 == 0) {
               if (var51 >= 0) {
                  var51 = ((this.V.buttonDown(var38)) ? 1 : 0);
                  if (var17 == 0) {
                     var51 = var51 != 0 ? 1 : 0;
                  }
               } else {
                  var51 = 1;
               }
            }
         } else {
            if (var8 > 0L) {
               var50 = this.V.lastScroll();
               break;
            }

            var51 = 1;
         }

         while (true) {
            int var40 = var51;
            var37[var38] = this.e[var38].target(var40 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
            var38++;
            if (var17 == 0) {
               break;
            }

            if (var8 > 0L) {
               var50 = this.V.lastScroll();
               break label213;
            }

            var51 = 1;
         }
      }

      label271: {
         long var39 = var50;
         long var52 = var39;
         byte var61 = var17;
         if (var8 > 1L) {
            if (var17 == 0) {
               if (var39 == 0L) {
                  break label271;
               }

               var52 = var39;
            }

            var61 = var17;
         }

         label272: {
            if (var61 == 0) {
               if (var52 == this.p) {
                  break label271;
               }

               var53 = this;
               if (var17 != 0) {
                  break label272;
               }

               var52 = this.p;
            }

            if (var52 != 0L) {
               this.E.target(this.E.target() - (float)this.V.scrollDirection() * 0.34F);
            }

            var53 = this;
         }

         var53.p = var39;
      }

      float var41 = this.E.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
      float var24 = var5 / 2.0F;
      float var25 = 0.16F * var7;
      int var26 = var10.B;
      var2.push();
      var2.translate(var3 + var5 / 2.0F, var4 + var6 + var25 * 0.7F);
      var2.scale(1.0F, 0.2F);
      float var10003 = var5 * 0.62F;
      short var10005 = 11160;
      long var10006 = 4602580215765518090L ^ var8;
      var2.softCircle(0.0F, 0.0F, var10003, 30.0F, -1610612736);
      var2.pop();
      float var10004 = var6 + var25;
      short var10010 = 20607;
      long var10011 = 7021062684040805580L ^ var8;
      var2.shadow(var3, var4, var5, var10004, var24, 22.0F, 0.0F, 0.0F, 10.0F, Integer.MIN_VALUE);
      var2.roundRect(var3, var4 + var25, var5, var6, var24, dev.purxiy.gfx.GfxHelper_L.shade(var10.u, -0.34F));
      var2.roundRectGradient(var3, var4, var5, var6, var24, 90.0F, dev.purxiy.gfx.GfxHelper_L.shade(var26, 0.08F), dev.purxiy.gfx.GfxHelper_L.shade(var26, -0.12F));
      var2.pushClip(var3, var4, var5, var6, var24);
      int var27 = dev.purxiy.gfx.GfxHelper_L.shade(var26, -0.42F);
      int var28 = 0;

      label171: {
         float var62;
         label170:
         while (true) {
            if (var28 < 2) {
               var54 = var37[var28];
               if (var8 < 0L) {
                  break label171;
               }

               var55 = Math.clamp(var54, 0.0F, 1.0F);
               var62 = 0.34F;
               if (var17 != 0) {
                  break;
               }

               float var29 = var55 * 0.34F + var19[var28] * 0.06F;
               byte var56 = var17;
               if (var8 > 1L) {
                  if (var17 == 0) {
                     if (var29 > 0.005F) {
                        var2.rect(var3 + (float)var28 * var5 / 2.0F, var4, var5 / 2.0F, var18, dev.purxiy.gfx.GfxHelper_L.withAlpha(var27, var29));
                     }

                     var28++;
                  }

                  var56 = var17;
               }

               if (var56 == 0) {
                  continue;
               }
            }

            do {
               var2.popClip();
               var28 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.shade(var26, -0.45F), 0.8F);
               var2.line(var3 + var5 / 2.0F, var4 + 1.0F, var3 + var5 / 2.0F, var4 + var18, 0.9F, var28);
               var2.line(var3 + var5 * 0.07F, var4 + var18, var3 + var5 * 0.93F, var4 + var18, 0.9F, var28);
               var55 = var5;
               if (var8 > 1L) {
                  var62 = 0.17F;
                  break label170;
               }

               var62 = 0.34F;
               if (var17 != 0) {
                  break label170;
               }

               float var42 = var5 * 0.34F + var19[var28] * 0.06F;
               var57 = var17;
               if (var8 > 1L) {
                  if (var17 == 0) {
                     if (var42 > 0.005F) {
                        var2.rect(var3 + (float)var28 * var5 / 2.0F, var4, var5 / 2.0F, var18, dev.purxiy.gfx.GfxHelper_L.withAlpha(var27, var42));
                     }

                     var28++;
                  }

                  var57 = var17;
               }
            } while (var57 == 0);
         }

         var54 = var55 * var62;
      }

      float var43 = var54;
      float var30 = var18 * 0.42F;
      float var31 = var3 + var5 / 2.0F - var43 / 2.0F;
      float var32 = var4 + var18 * 0.22F + Math.clamp(var37[2], 0.0F, 1.0F) * 0.04F * var7;
      var2.roundRect(var31 - 1.6F, var32 - 1.6F, var43 + 3.2F, var30 + 3.2F, var43 / 2.0F + 1.6F, dev.purxiy.gfx.GfxHelper_L.shade(var26, -0.5F));
      var2.roundRectGradient(
         var31, var32, var43, var30, var43 / 2.0F, 90.0F, dev.purxiy.gfx.GfxHelper_L.shade(var10.b, 0.18F + var19[2] * 0.1F), dev.purxiy.gfx.GfxHelper_L.shade(var10.b, -0.2F)
      );
      var2.pushClip(var31, var32, var43, var30, var43 / 2.0F);
      float var33 = var30 / 3.2F;
      float var34 = (var41 * var30 % var33 + var33) % var33;
      int var35 = -1;

      label136: {
         while (true) {
            if (var35 < 5) {
               float var36 = var32 + (float)var35 * var33 + var34;
               var58 = var17;
               if (var8 < 0L) {
                  break label136;
               }

               if (var17 != 0) {
                  break;
               }

               var2.line(var31 + 1.0F, var36, var31 + var43 - 1.0F, var36, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.shade(var10.b, -0.45F), 0.55F));
               var35++;
               if (var17 == 0) {
                  continue;
               }
            }

            var2.popClip();
            if (var8 > 0L) {
               var2.roundRectOutlineGradient(
                  var3, var4, var5, var6, var24, 1.0F, 90.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.45F), dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.02F)
               );
            }
            break;
         }

         var58 = 0;
      }

      var35 = var58;

      while (var35 < 2) {
         float var45 = Math.max(0.0F, 1.0F - (float)(var11 - Math.max(this.I[var35], this.S[var35] - b(30663, 2912178192351937431L ^ var8))) / 2.6E8F);
         byte var59 = var17;
         if (var8 >= 1L) {
            if (var17 == 0) {
               if (var45 > 0.01F) {
                  var2.pushClip(var3, var4, var5, var6, var24);
                  var2.glow(
                     var3 + (float)var35 * var5 / 2.0F + 2.0F,
                     var4 + 2.0F,
                     var5 / 2.0F - 4.0F,
                     var18 - 4.0F,
                     6.0F,
                     0.5F * var7,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(var10.W, 0.35F * var45)
                  );
                  var2.popClip();
               }

               var35++;
            }

            var59 = var17;
         }

         if (var59 != 0) {
            break;
         }
      }
   }

   private float[] q(int var1, long var2) {
      float var5;
      int var10000;
      label19: {
         var5 = this.A * 0.42F;
         byte var4 = 0;
         var10000 = var1;
         byte var10001 = var4;
         if (var2 > 1L) {
            if (var4 != 0) {
               break label19;
            }

            var10001 = 2;
         }

         if (var1 == var10001) {
            float var6 = this.w * 0.34F;
            return new float[]{this.T + this.w / 2.0F - var6 / 2.0F, this.o + var5 * 0.12F, var6, var5 * 0.62F};
         }

         var10000 = 4;
      }

      float[] var7 = new float[var10000];
      var7[0] = this.T + (float)var1 * this.w / 2.0F;
      var7[1] = this.o;
      var7[2] = this.w / 2.0F;
      var7[3] = var5;
      return var7;
   }

   private void t(int var1, UiCanvas var2, GfxAlphaDepth var3, long var4, int var6, long var7) {
      boolean var27 = false;
      long var9 = (long)var1 << 32 | var4 << 32 >>> 32;
      long var11 = var9 ^ 70745118695366L;
      float var17 = (this.l - 30.0F) / 4.0F;
      byte var16 = 0;
      int var18 = 0;

      while (var18 < 4) {
         float var19;
         float var20;
         CreamykeysSoundStyle.Inner_t var21;
         int var10000;
         label125: {
            var19 = this.R + (float)var18 * (var17 + 10.0F);
            var20 = this.z + 268.0F;
            var21 = u[var18];
            var10000 = var18;
            int var10001 = var16;
            if (var4 > 1L) {
               if (var16 != 0) {
                  break label125;
               }

               var10001 = var6;
            }

            var10000 = var18 == var10001 ? 1 : 0;
         }

         int var22;
         label119: {
            label133: {
               var22 = var10000;
               var27 = this.X;
               byte var29 = var16;
               if (var1 >= 0) {
                  if (var16 == 0) {
                     if (!this.X) {
                        break label133;
                     }

                     var27 = var2.hover(this.U[var18], var19, var20, var17, 82.0F, UiCanvas.e.HAND);
                  }

                  var29 = var16;
               }

               if (var29 != 0) {
                  break label119;
               }

               if (var27) {
                  var27 = true;
                  break label119;
               }
            }

            var27 = false;
         }

         float var24;
         int var25;
         label105: {
            boolean var23 = var27;
            var24 = this.U[var18].target(var23 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt));
            var25 = var21.W;
            var3.roundRect(
               var19,
               var20,
               var17,
               82.0F,
               12.0F,
               dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(a(19469, 4958523222769872956L ^ var9)), var25, (var22 != 0 ? 0.1F : 0.025F) + var24 * 0.04F)
            );
            var3.roundRectOutline(
               var19, var20, var17, 82.0F, 12.0F, var22 != 0 ? 1.3F : 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var25, var22 != 0 ? 0.72F : 0.12F + var24 * 0.2F)
            );
            GfxAlphaDepth var28 = var3;
            float var30 = var19 + 14.0F;
            float var10002 = var20;
            float var10003 = 13.0F;
            if (var1 > 0) {
               q(var3, var30, var20 + 13.0F, var21.B, var21.e);
               var28 = var3;
               var30 = var19 + 30.0F;
               var10002 = var20;
               if (var16 == 0) {
                  var10003 = 13.0F;
                  if (var1 >= 0) {
                     q(var3, var30, var20 + 13.0F, var21.b, var21.h);
                     if (var22 == 0) {
                        break label105;
                     }

                     var28 = var3;
                     var30 = var19 + var17 - 15.0F;
                     var10002 = var20;
                     var10003 = 20.0F;
                  }

                  var10002 += var10003;
               }

               var10003 = 6.0F;
            }

            var28.circle(var30, var10002, var10003, var25);
            var3.icon(a(240906660 - 13961, -240906660 - -27420, (int)var9), var19 + var17 - 15.0F, var20 + 20.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.BG_1);
         }

         float var26 = Math.clamp((float)(var7 - this.Q[var18]) / 7.0E8F, 0.0F, 1.0F);
         float var31 = var19 + 52.0F;
         float var33 = var20 + 20.0F;
         float var10004 = var17 - 52.0F;
         int var10005 = var22;
         if (var16 == 0) {
            var10005 = var22 != 0 ? a(32211, 3545675022515700192L ^ var9) : a(26745, 8240988171733832768L ^ var9);
         }

         int var39;
         label92: {
            var10004 -= (float)var10005;
            float var10007 = var22 != 0 ? 0.85F : 0.45F + var24 * 0.25F;
            float var13 = this.Q[var18] == 0L ? 1.0F : var26;
            float var14 = var10007;
            z(var3, var18, var31, var33, var10004, 7.0F, var11, var25, var14, var13);
            var33 = var19 + 14.0F;
            var10004 = var20 + 48.0F;
            var39 = var22;
            int var41 = var16;
            if (var1 >= 0) {
               if (var16 == 0) {
                  if (var22 != 0) {
                     var39 = dev.purxiy.ui.theme.ThemePalette.TEXT;
                     break label92;
                  }

                  var39 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
               }

               var41 = dev.purxiy.ui.theme.ThemePalette.TEXT;
            }

            var39 = dev.purxiy.gfx.GfxHelper_L.lerp(var39, var41, var24);
         }

         var3.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, G[var18].F, var33, var10004, 12.5F, var39, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var33 = var19 + 14.0F;
         var10004 = var20 + 66.0F;
         float var40 = var17 - 24.0F;
         int var42 = var22;
         if (var16 == 0) {
            var42 = var22 != 0 ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, var25, 0.35F) : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
         }

         var3.textEllipsized(dev.purxiy.gfx.font.FontInterRegular.REGULAR, G[var18].p, var33, var10004, 10.5F, var40, var42, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var18++;
         if (var16 != 0) {
            break;
         }
      }
   }

   private static void q(GfxAlphaDepth var0, float var1, float var2, int var3, int var4) {
      var0.roundRect(var1, var2 + 2.0F, 14.0F, 14.0F, 4.0F, dev.purxiy.gfx.GfxHelper_L.shade(var3, -0.35F));
      var0.roundRectGradient(var1, var2, 14.0F, 13.0F, 4.0F, 90.0F, dev.purxiy.gfx.GfxHelper_L.shade(var3, 0.1F), dev.purxiy.gfx.GfxHelper_L.shade(var3, -0.05F));
      var0.roundRectOutline(var1, var2, 14.0F, 13.0F, 4.0F, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.25F));
      var0.circle(var1 + 7.0F, var2 + 6.5F, 1.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var4, 0.7F));
   }

   private static void z(GfxAlphaDepth var0, int var1, float var2, float var3, float var4, float var5, long var6, int var8, float var9, float var10) {
      int var11 = (int)((var6 ^ 86698966127168L) >>> 32);
      int var12 = (int)((var6 ^ 86698966127168L) << 32 >>> 32);
      boolean var13 = false;
      if (!(var4 <= 10.0F)) {
         int var14 = a(10296, 1296635794428988361L ^ var6);
         float var15 = 1.0F + 0.45F * (1.0F - var10) * (float)(var10 < 1.0F ? 1 : 0);
         float var16 = var2;
         float var17 = var3;
         int var18 = 0;

         while (var18 <= var14) {
            float var19 = (float)var18 / (float)var14;
            boolean var10000 = false;
            float var20 = var2 + var4 * var19;
            float var21 = var3 - V(var1, var11, var19, var12) * var5 * var15;
            if (var6 > 0L) {
               if (true) {
                  if (var18 > 0) {
                     boolean var22 = var10 < 1.0F && var19 <= var10;
                     var0.line(var16, var17, var20, var21, var22 ? 1.6F : 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var8, var22 ? Math.min(1.0F, var9 + 0.3F) : var9));
                  }

                  var16 = var20;
                  var17 = var21;
                  var18++;
               }

               var10000 = false;
            }

            if (var10000) {
               break;
            }
         }
      }
   }

   private static float V(int var0, int var1, float var2, int var3) {
      float var7 = Math.clamp(var2 / 0.06F, 0.0F, 1.0F);
      boolean var6 = false;
      double var8 = Math.PI * 2;

      return var7
         * switch (var0) {
            case 0 -> (float)(Math.sin(var8 * 3.4 * (double)var2) * Math.exp(-4.2 * (double)var2));
            case 1 -> {
               double var10;
               double var10002;
               var10 = Math.sin(var8 * 9.0 * (double)var2) * Math.exp((double)(-10.0F * var2));
               var10002 = (double)var2;
               label22:
               if (!var6) {
                  double var10003 = 0.46;
                  if (var1 > 0) {
                     if (!(var10002 > 0.46)) {
                        var10002 = 0.0;
                        break label22;
                     }

                     var10002 = 0.62 * Math.sin(var8 * 9.0 * ((double)var2 - 0.46));
                     var10003 = Math.exp(-11.0 * ((double)var2 - 0.46));
                  }

                  var10002 *= var10003;
               }

               yield (float)(var10 + var10002);
            }
            case 2 -> (float)(Math.sin(var8 * 1.9 * (double)var2) * Math.exp(-2.5 * (double)var2));
            default -> (float)(
            0.8 * Math.sin(var8 * 2.7 * (double)var2) * Math.exp(-3.2 * (double)var2)
               + 0.28 * Math.sin(var8 * 5.4 * (double)var2) * Math.exp((double)(-5.0F * var2))
         );
         };
   }

   private void T(int var1, CreamykeysSoundStyle.Inner_x var2, int var3, char var4, char var5, CreamykeysSoundStyle.Inner_t var6, long var7) {
      long var9 = (long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      long var11 = var9 ^ 24532053497166L;
      boolean var13 = false;
      this.o(this.D[var1] + this.P[var1] / 2.0F, this.j[var1] + this.F[var1] / 2.0F, var11, this.q * (var2.units() > 2.0F ? 1.9F : 1.35F), var6.W, var7);
      this.Q[this.V.style().ordinal()] = var7;
   }

   private void o(float var1, float var2, long var3, float var5, int var6, long var7) {
      boolean var9 = false;
      if (var3 > 1L) {
         if (var3 >= 1L) {
            int var10000 = this.f.size();
            short var10001 = 5655;
            long var10002 = 2589556727493442335L ^ var3;
            if (var10000 >= 24) {
               this.f.removeFirst();
            }
         }

         this.f.add(new CreamykeysSoundStyle.Inner_v(var1, var2, var5, var6, var7));
      }
   }

   private void G(int var1, short var2, GfxAlphaDepth var3, long var4, int var6) {
      long var7 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long var9 = var7 ^ 27112858802145L;
      this.f.removeIf(var4x -> {
         boolean var5 = false;
         return var4 - var4x.born() > b(495, 79719378956240152L ^ var9);
      });
      byte var11 = 0;

      for (CreamykeysSoundStyle.Inner_v var13 : this.f) {
         int var17;
         label29: {
            label28: {
               float var14 = Math.clamp((float)(var4 - var13.born()) / 6.2E8F, 0.0F, 1.0F);
               float var15 = 1.0F - (1.0F - var14) * (1.0F - var14) * (1.0F - var14);
               float var16 = (1.0F - var14) * (1.0F - var14);
               GfxAlphaDepth var10000 = var3;
               float var10001 = var13.x();
               float var10002 = var13.y();
               float var10003 = var13.size() * (0.35F + 0.9F * var15);
               float var10004 = 1.6F - var14;
               int var10005 = var11;
               if (var6 >= 0) {
                  if (var11 == 0) {
                     var3.ring(var10001, var10002, var10003, var10004, dev.purxiy.gfx.GfxHelper_L.withAlpha(var13.color(), 0.55F * var16));
                     float var18;
                     var17 = (var18 = var14 - 0.4F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
                     if (var1 < 0) {
                        break label29;
                     }

                     if (var17 >= 0) {
                        break label28;
                     }

                     var10000 = var3;
                     var10001 = var13.x();
                     var10002 = var13.y();
                     var10003 = var13.size() * 0.25F;
                     var10004 = var13.size() * 0.6F;
                  }

                  var10005 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var13.color(), 0.22F * (1.0F - var14 / 0.4F));
               }

               var10000.glowCircle(var10001, var10002, var10003, var10004, var10005);
            }

            var17 = var11;
         }

         if (var17 != 0) {
            break;
         }
      }
   }
   private int b(float var1, float var2, long var3) {
      long var5 = var3 ^ 62122599181863L;
      long var7 = var3 ^ 138147905624621L;
      boolean var9 = ((false));
      int var10000 = ((this.X) ? 1 : 0);
      if (var3 > 0L) {
         if (this.X) {
            float var10 = (this.l - 30.0F) / 4.0F;

            int var11;
            for (var11 = 0; var11 < 4; var11++) {
               float var10002 = this.R;
               if (var3 >= 1L) {
                  var10002 = this.R + (float)var11 * (var10 + 10.0F);
               }

               if (c(var1, var2, var10002, this.z + 268.0F, var10, var7, 82.0F)) {
                  return var11;
               }
            }

            if (var3 > 0L) {
               var11 = 0;
            }

            while (true) {
               if (var11 < t) {
                  var10000 = ((c(var1, var2, this.D[var11], this.j[var11], this.P[var11], var7, this.F[var11])) ? 1 : 0);
                  boolean var24 = false;
                  if (var3 >= 1L) {
                     if (false) {
                        break;
                     }

                     var24 = false;
                  }

                  if (!var24) {
                     if (var10000 == 0) {
                        var11++;
                        continue;
                     }

                     short var19 = 5863;
                     long var25 = 7286481198704205897L ^ var3;
                     var10000 = 10 + var11;
                  }

                  return var10000;
               } else if (var3 >= 1L) {
                  var10000 = 3;
                  break;
               }
            }

            int[] var20 = new int[var10000];
            var20[0] = 2;
            var20[1] = 0;
            var20[2] = 1;
            int[] var16 = var20;
            int var12 = var16.length;
            int var13 = 0;

            label66:
            while (true) {
               if (var13 < var12) {
                  var10000 = var16[var13];
               } else {
                  var10000 = 13625;
                  if (var3 >= 1L) {
                     long var27 = 2361434566719374244L ^ var3;
                     return Integer.MIN_VALUE;
                  }
               }

               do {
                  int var14 = var10000;
                  byte var22 = 0;
                  float[] var15 = this.q(var14, var5);
                  if (var3 > 0L) {
                     if (true) {
                        var22 = ((c(var1, var2, var15[0], var15[1], var15[2], var7, var15[3])) ? (byte)1 : (byte)0);
                        if (var3 < 1L) {
                           return var22;
                        }

                        if (var22 != 0) {
                           return -1 - var14;
                        }

                        var13++;
                     }

                     var22 = 0;
                  }

                  if ((var22 == 0)) {
                     continue label66;
                  }

                  var10000 = 13625;
               } while (var3 < 1L);

               long var26 = 2361434566719374244L ^ var3;
               return Integer.MIN_VALUE;
            }
         }

         short var17 = 13625;
         long var10001 = 2361434566719374244L ^ var3;
         var10000 = Integer.MIN_VALUE;
      }

      return var10000;
   }

   public boolean contains(float var1, float var2) {
      long var3 = 473484199753L;
      long var5 = var3 ^ 59793231254172L;
      return this.b(var1, var2, var5) != Integer.MIN_VALUE;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 59198030212831L;
      long var6 = var4 ^ 186859002616L;
      long var8 = var4 ^ 4228699093770L;
      long var10 = var4 ^ 103107795050672L;
      long var12 = var4 ^ 65251717387565L;
      long var14 = var4 ^ 56917320082831L;
      long var10001 = var4 ^ 83053781906942L;
      int var16 = (int)((var4 ^ 83053781906942L) >>> 32);
      int var17 = (int)((var4 ^ 83053781906942L) << 32 >>> 48);
      int var18 = (int)(var10001 << 48 >>> 48);
      int var19 = this.b(var1, var2, var8);
      if (var3 == 0 && var19 != Integer.MIN_VALUE) {
         long var20 = System.nanoTime();
         if (var19 < 0) {
            int var25 = -1 - var19;
            this.V.previewMouse(var25);
            this.S[var25] = var20 + 140000000L;
            float[] var26 = this.q(var25, var12);
            this.o(var26[0] + var26[2] / 2.0F, var26[1] + var26[3] / 2.0F, var10, this.q * 1.4F, u[this.V.style().ordinal()].W, var20);
            if (var25 == 2) {
               this.E.target(this.E.target() + 0.34F);
            }

            return true;
         } else {
            if (var19 < 10) {
               this.V.C.set(G[var19].F);
               var19 = 10 + this.m(var6, 65);
            }

            int var23 = var19 - 10;
            CreamykeysSoundStyle.Inner_x var24 = this.I(var23, var14);
            CreamykeysSoundStyle.Inner_t var22 = u[this.V.style().ordinal()];
            this.V.preview(this.V.style(), var24.key());
            this.c[var23] = var20 + 140000000L;
            this.T(var23, var24, var16, (char)var17, (char)var18, var22, var20);
            return true;
         }
      } else {
         return false;
      }
   }

   private CreamykeysSoundStyle.Inner_x I(int var1, long var2) {
      CreamykeysSoundStyle.Inner_x[][] var5 = m;
      int var6 = var5.length;
      byte var4 = 0;
      int var7 = 0;

      CreamykeysSoundStyle.Inner_x[][] var10000;
      while (true) {
         if (var7 < var6) {
            var10000 = var5;
            if (var2 < 1L) {
               return var5[var4][0];
            }

            if (var4 != 0) {
               break;
            }

            CreamykeysSoundStyle.Inner_x[] var8 = var5[var7];
            if (var2 >= 1L) {
               int var9 = var1;
               if (var4 == 0) {
                  CreamykeysSoundStyle.Inner_x[] var10 = var8;
                  if (var2 >= 0L) {
                     if (var1 < var8.length) {
                        return var8[var1];
                     }

                     var9 = var1;
                     var10 = var8;
                  }

                  var9 -= var10.length;
               }

               var1 = var9;
            }

            var7++;
            if (var4 == 0) {
               continue;
            }
         }

         var10000 = m;
         break;
      }

      return var10000[0][0];
   }

   private int m(long var1, int var3) {
      int var5 = 0;
      byte var4 = 0;
      CreamykeysSoundStyle.Inner_x[][] var6 = m;
      int var7 = var6.length;
      int var8 = 0;

      label54:
      while (true) {
         int var10000 = var8;

         label51:
         while (var10000 < var7) {
            CreamykeysSoundStyle.Inner_x[] var9 = var6[var8];
            CreamykeysSoundStyle.Inner_x[] var10 = var9;
            var10000 = var9.length;
            int var10001 = var4;

            label48:
            while (true) {
               if (var10001 != 0) {
                  return var10000;
               }

               int var11 = var10000;
               int var12 = 0;

               while (true) {
                  if (var12 >= var11) {
                     break label48;
                  }

                  CreamykeysSoundStyle.Inner_x var13 = var10[var12];
                  byte var14 = var4;
                  if (var1 > 0L) {
                     if (var4 == 0) {
                        var10000 = var13.key();
                        if (var4 != 0) {
                           continue label51;
                        }

                        var10001 = var3;
                        if (var1 <= 0L) {
                           break;
                        }

                        if (var10000 == var3) {
                           return var5;
                        }

                        var5++;
                        var12++;
                     }

                     var14 = var4;
                  }

                  if (var14 != 0) {
                     break label48;
                  }
               }
            }

            var8++;
            if (var1 > 1L && var4 == 0) {
               continue label54;
            }
            break;
         }

         return 0;
      }
   }

   private static boolean c(float var0, float var1, float var2, float var3, float var4, long var5, float var7) {
      boolean var8 = false;
      float var10000 = var0;
      boolean var10001 = false;
      if (var5 > 1L) {
         if (true) {
            if (!(var0 >= var2)) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (!(var10000 < var2 + var4)) {
            return false;
         }

         var10000 = var1;
      }

      return var10000 >= var3 && var1 < var3 + var7;
   }

   private static CreamykeysSoundStyle.Inner_x[][] P(long var0) {
      long var2 = var0 ^ 134600088688046L;
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      int var40 = 16856;
      long var10006 = 205378427297408776L ^ var0;
      var4.add(new CreamykeysSoundStyle.Inner_x("Tab", 1.5F, 258, 1));

      for (char var11 : "QWERTYUIOP".toCharArray()) {
         var4.add(n(var2, var11));
         if (var0 < 0L) {
            break;
         }
      }

      var40 = (short)9476;
      var10006 = 1766880941943243722L ^ var0;
      var4.add(new CreamykeysSoundStyle.Inner_x("[", 1.0F, 91, 0));
      var40 = (short)2127;
      var10006 = 3417369176906460829L ^ var0;
      var4.add(new CreamykeysSoundStyle.Inner_x("]", 1.0F, 93, 0));
      var40 = (short)31673;
      var10006 = 7019963050207550844L ^ var0;
      var4.add(new CreamykeysSoundStyle.Inner_x("\\", 1.5F, 92, 1));
      var40 = (int)var0;
      int var45 = 3618;
      var10006 = 6957649057676847356L ^ var0;
      var5.add(new CreamykeysSoundStyle.Inner_x("Caps", 1.75F, 280, 1));
      char[] var12 = "ASDFGHJKL".toCharArray();
      int var13 = var12.length;
      int var14 = 0;

      while (true) {
         if (var14 >= var13) {
            var45 = (short)29441;
            var10006 = 3638166773743523316L ^ var0;
            var5.add(new CreamykeysSoundStyle.Inner_x(";", 1.0F, 59, 0));
            var45 = (short)28892;
            var10006 = 3356369052460127765L ^ var0;
            var5.add(new CreamykeysSoundStyle.Inner_x("'", 1.0F, 39, 0));
            var45 = (int)var0;
            int var49 = 2949;
            var10006 = 5082160849092734294L ^ var0;
            var5.add(new CreamykeysSoundStyle.Inner_x("Enter", 2.25F, 257, 2));
            var49 = (int)var0;
            short var51 = 12414;
            var10006 = 8110249030397744772L ^ var0;
            var6.add(new CreamykeysSoundStyle.Inner_x("Shift", 2.25F, 340, 1));
            var12 = "ZXCVBNM".toCharArray();
            var13 = var12.length;
            break;
         }

         char var16 = var12[var14];
         var5.add(n(var2, var16));
         if (var0 < 1L) {
            break;
         }

         var14++;
      }

      var14 = 0;

      while (var14 < var13) {
         char var17 = var12[var14];
         var6.add(n(var2, var17));
         var14++;
         if (var0 < 0L) {
            break;
         }
      }

      int var52 = 31081;
      var10006 = 8528885211369971640L ^ var0;
      var6.add(new CreamykeysSoundStyle.Inner_x(",", 1.0F, 44, 0));
      var52 = (short)25700;
      var10006 = 1770411609696305841L ^ var0;
      var6.add(new CreamykeysSoundStyle.Inner_x(".", 1.0F, 46, 0));
      var52 = (short)28697;
      var10006 = 7233827879644567246L ^ var0;
      var6.add(new CreamykeysSoundStyle.Inner_x("/", 1.0F, 47, 0));
      var52 = (int)var0;
      int var56 = 17156;
      var10006 = 2694914029574530526L ^ var0;
      var6.add(new CreamykeysSoundStyle.Inner_x("Shift", 2.75F, 344, 1));
      var56 = (int)var0;
      int var58 = 11636;
      var10006 = 5122545653985463208L ^ var0;
      var7.add(new CreamykeysSoundStyle.Inner_x("Ctrl", 1.5F, 341, 1));
      var58 = (int)var0;
      int var60 = 4778;
      var10006 = 4216942880505853042L ^ var0;
      var7.add(new CreamykeysSoundStyle.Inner_x("Alt", 1.5F, 342, 1));
      var60 = (short)30347;
      var10006 = 389647023898660936L ^ var0;
      var7.add(new CreamykeysSoundStyle.Inner_x("", 9.0F, 32, 0));
      var60 = (int)var0;
      int var63 = 25929;
      var10006 = 5506192543848268725L ^ var0;
      var7.add(new CreamykeysSoundStyle.Inner_x("Alt", 1.5F, 346, 1));
      var63 = (int)var0;
      short var65 = 24062;
      var10006 = 5741903685821086474L ^ var0;
      var7.add(new CreamykeysSoundStyle.Inner_x("Ctrl", 1.5F, 345, 1));
      return new CreamykeysSoundStyle.Inner_x[][]{(CreamykeysSoundStyle.Inner_x[])var4.toArray(new CreamykeysSoundStyle.Inner_x[0]), (CreamykeysSoundStyle.Inner_x[])var5.toArray(new CreamykeysSoundStyle.Inner_x[0]), (CreamykeysSoundStyle.Inner_x[])var6.toArray(new CreamykeysSoundStyle.Inner_x[0]), (CreamykeysSoundStyle.Inner_x[])var7.toArray(new CreamykeysSoundStyle.Inner_x[0])};
   }

   private static CreamykeysSoundStyle.Inner_x n(long var0, char var2) {
      String var10002 = String.valueOf(var2);
      short var10004 = 721;
      long var10005 = 3105738559374651817L ^ var0;
      short var10006 = 4408;
      long var10007 = 3531310584483177053L ^ var0;
      return new CreamykeysSoundStyle.Inner_x(var10002, 1.0F, 65 + (var2 - 'A'), 0);
   }

   private static int M(long var0) {
      int var2 = 0;
      CreamykeysSoundStyle.Inner_x[][] var3 = m;
      int var4 = var3.length;
      int var5 = 0;

      int var10000;
      while (true) {
         if (var5 < var4) {
            CreamykeysSoundStyle.Inner_x[] var6 = var3[var5];
            var10000 = var2;
            if (var0 <= 1L) {
               break;
            }

            var2 += var6.length;
            var5++;
            if (var0 >= 0L) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }
   static {
      long var19 = 129711328032572L;
      long var21 = var19 ^ 110173335073423L;
      long var23 = var19 ^ 95668628098733L;
      String[] var17 = new String[21];
      int var15 = 0;
      String var14 = "\u0001uU\u001et\u0003ëÞE\u000bM;Í\u008bñ@-Á´>õ\u00058\u0005H\u0015E\u0005\u001dKÖÙ\u0004\u0006eO\u0085ù\u000b}\u0003D*\u0011)÷§Kù\u0019\u009a\u001e\\PÏïRä\u0081!\u009a\u0083¡ÅÓt©é9\u0092WUËÁb£\u001f'äËî£j÷Û&\u0003ýÑ\u0087\u0004R©6\u0010\u0004\u001e\u001d¿\u0086\t£\u0011|îêWM|q\u0017ßÚpÛ¾\u0091t\fFì\u001dñÀäö@!U\u0087t5j¥\u0005RÃö\r¸\bÈ\u0002è\u0004\u007fr÷c\u0004ÁÍF4\u0007,±ò\u0080Ù\u008e\u0089\u0003\u0087\u0005Ñ\u000bæcµ3ç©\u0092ù¡\u008c´";
      int var16 = "\u0001uU\u001et\u0003ëÞE\u000bM;Í\u008bñ@-Á´>õ\u00058\u0005H\u0015E\u0005\u001dKÖÙ\u0004\u0006eO\u0085ù\u000b}\u0003D*\u0011)÷§Kù\u0019\u009a\u001e\\PÏïRä\u0081!\u009a\u0083¡ÅÓt©é9\u0092WUËÁb£\u001f'äËî£j÷Û&\u0003ýÑ\u0087\u0004R©6\u0010\u0004\u001e\u001d¿\u0086\t£\u0011|îêWM|q\u0017ßÚpÛ¾\u0091t\fFì\u001dñÀäö@!U\u0087t5j¥\u0005RÃö\r¸\bÈ\u0002è\u0004\u007fr÷c\u0004ÁÍF4\u0007,±ò\u0080Ù\u008e\u0089\u0003\u0087\u0005Ñ\u000bæcµ3ç©\u0092ù¡\u008c´"
         .length();
      char var13 = 5;
      int var28 = -1;

      label88:
      while (true) {
         String var10000 = var14.substring(++var28, var28 + var13);
         int var10001 = -1;

         while (true) {
            char[] var50;
            label83: {
               char[] var34 = var10000.toCharArray();
               int var10003 = var34.length;
               int var18 = 0;
               var50 = var34;
               int _vf_len_1 = var10003;
               char[] var62;
               int var10004;
               if (var10003 <= 1) {
                  var62 = var34;
                  var10004 = var18;
               } else {
                  var50 = var34;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label83;
                  }

                  var62 = var34;
                  var10004 = var18;
               }

               while (true) {
                  var62[var10004] = (char)(var62[var10004] ^ switch (var18 % 7) {
                     case 0 -> 81;
                     case 1 -> 21;
                     case 2 -> 15;
                     case 3 -> 17;
                     case 4 -> 15;
                     case 5 -> 110;
                     default -> 20;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var62 = var50;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var62 = var50;
                     var10004 = var18;
                  }
               }
            }

            String var69 = new String(var50).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var69;
                  if ((var28 += var13) >= var16) {
                     b = var17;
                     h = new String[21];
                     long[] var10 = new long[43];
                     int var7 = 0;
                     String var8 = ")Sè\u0017y\u0006xrZw\u0018\u0014\u0006»¨\u0087Ã9FðÐ(Ûk\\x«iÔÉ9(\u0091×\u0000§¤)Ç«Ñ9=jù\u008d\u0084)l¼©v£\u0081\u0096\tAòP\u008a®D\u000fzZbË/Ü©ÂTl\u0085^!$\u00ad0\u0010Gù?Çp;VÉC\u000bÿ\u0011ö\b$n\u008aóæ-Ñ\u0017\u0014\u0085m9\u0011HÓJ-\u001bB\u0013£}µ`ÜO\u00ad$\fm\u001f\u0011ÞØ\u009e\nÛö)uûHãDþ\u0090¼\u0013åÁ£îà:Boq\u001e¨h?i2JÄ^8³\u0087U=fBª³¼ 2i\u0080$½)ûÏ\u007f\u0095\u009e¼2ô&\u0018ìïKE=;åÛ\u008bó®ü[ùq\u0001\u0010Ý}/¯ §\u009bX£(pá_±u\u0082ø\u009fqÃ\u009d¸\u00888eü©\u0082\\4VKPì©µ¨×XI³S\u0096Y\u007f¤á&åÄ¢çëõ\u0089|ª{0`Ø¦\u0096\u0091O=Ú[µáN\u0086ã#R¼ØvÓÂ,H\u000fia\u0093Ò=\u001f|ÿï\u0014|aTUÍ[Ìo²y[JPe_\u00ad »Ý×\u0096áM\u008c\r\u0091¾M_\bÜ";
                     int var9 = ")Sè\u0017y\u0006xrZw\u0018\u0014\u0006»¨\u0087Ã9FðÐ(Ûk\\x«iÔÉ9(\u0091×\u0000§¤)Ç«Ñ9=jù\u008d\u0084)l¼©v£\u0081\u0096\tAòP\u008a®D\u000fzZbË/Ü©ÂTl\u0085^!$\u00ad0\u0010Gù?Çp;VÉC\u000bÿ\u0011ö\b$n\u008aóæ-Ñ\u0017\u0014\u0085m9\u0011HÓJ-\u001bB\u0013£}µ`ÜO\u00ad$\fm\u001f\u0011ÞØ\u009e\nÛö)uûHãDþ\u0090¼\u0013åÁ£îà:Boq\u001e¨h?i2JÄ^8³\u0087U=fBª³¼ 2i\u0080$½)ûÏ\u007f\u0095\u009e¼2ô&\u0018ìïKE=;åÛ\u008bó®ü[ùq\u0001\u0010Ý}/¯ §\u009bX£(pá_±u\u0082ø\u009fqÃ\u009d¸\u00888eü©\u0082\\4VKPì©µ¨×XI³S\u0096Y\u007f¤á&åÄ¢çëõ\u0089|ª{0`Ø¦\u0096\u0091O=Ú[µáN\u0086ã#R¼ØvÓÂ,H\u000fia\u0093Ò=\u001f|ÿï\u0014|aTUÍ[Ìo²y[JPe_\u00ad »Ý×\u0096áM\u008c\r\u0091¾M_\bÜ"
                        .length();
                     int var6 = 0;

                     label62:
                     while (true) {
                        int var41 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var41, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var30 = var10;
                        var41 = var7++;
                        long var56 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var70 = -1;

                        while (true) {
                           long var75 = var56 ^ var19;
                           switch (var70) {
                              case 0:
                                 var30[var41] = var75;
                                 if (var6 >= var9) {
                                    M = var10;
                                    O = new Integer[43];
                                    short var31 = 4024;
                                    v = 2;
                                    long[] var4 = new long[7];
                                    int var1 = 0;
                                    String var2 = "\u0018FÌE\u0018.ja'B0\tÔE8í\u0001\u001b6d\u009b÷þ^\u0013|¾\u001934¥+|Àø+î Gz";
                                    int var3 = "\u0018FÌE\u0018.ja'B0\tÔE8í\u0001\u001b6d\u009b÷þ^\u0013|¾\u001934¥+|Àø+î Gz".length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var45 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var45, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var32 = var4;
                                       var45 = var1++;
                                       long var58 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var72 = -1;

                                       while (true) {
                                          var75 = var58 ^ var19;
                                          switch (var72) {
                                             case 0:
                                                var32[var45] = var75;
                                                if (var0 >= var3) {
                                                   Y = var4;
                                                   ab = new Long[7];
                                                   g = b(23072, var19 ^ 2759584730752177814L);
                                                   a = b(3739, var19 ^ 1404206198861693483L);
                                                   n = b(5586, var19 ^ 1749310103025752417L);
                                                   G = CreamyKeySounds.Style.values();
                                                   u = new CreamykeysSoundStyle.Inner_t[]{
                                                      new CreamykeysSoundStyle.Inner_t(-527877, -2306572, -5338891, -10663045, -1, -1779214, -3692801),
                                                      new CreamykeysSoundStyle.Inner_t(-788484, -3483412, -9128974, -13746857, -1, -2629138, -7351809),
                                                      new CreamykeysSoundStyle.Inner_t(-12503206, -13686971, -5207304, -1647361, -14937040, -14673361, -5735425),
                                                      new CreamykeysSoundStyle.Inner_t(-199709, -928348, -1858484, -9745627, -1, -1122106, -867718)
                                                   };
                                                   m = P(var21);
                                                   t = M(var23);
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var32[var45] = var75;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "&L\u0003±\u001cKm\u0096(juñX\u0013Àr";
                                                var3 = "&L\u0003±\u001cKm\u0096(juñX\u0013Àr".length();
                                                var0 = 0;
                                          }

                                          int var47 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var47, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var32 = var4;
                                          var45 = var1++;
                                          var58 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var72 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var30[var41] = var75;
                                 if (var6 < var9) {
                                    continue label62;
                                 }

                                 var8 = ",g^m\u001c\u001c§@Í=\u0095°Û\u0081(Ù";
                                 var9 = ",g^m\u001c\u001c§@Í=\u0095°Û\u0081(Ù".length();
                                 var6 = 0;
                           }

                           int var43 = var6;
                           var6 += 8;
                           var11 = var8.substring(var43, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var30 = var10;
                           var41 = var7++;
                           var56 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var70 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var28);
                  break;
               default:
                  var17[var15++] = var69;
                  if ((var28 += var13) < var16) {
                     var13 = var14.charAt(var28);
                     continue label88;
                  }

                  var14 = "&ëß!¬)ë\u0082ZE\bÕzàWËé|\u0088";
                  var16 = "&ëß!¬)ë\u0082ZE\bÕzàWËé|\u0088".length();
                  var13 = '\n';
                  var28 = -1;
            }

            var10000 = var14.substring(++var28, var28 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 25688) & 65535;
      if (h[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 211;
            case 1 -> 174;
            case 2 -> 95;
            case 3 -> 57;
            case 4 -> 113;
            case 5 -> 43;
            case 6 -> 159;
            case 7 -> 107;
            case 8 -> 156;
            case 9 -> 245;
            case 10 -> 76;
            case 11 -> 120;
            case 12 -> 189;
            case 13 -> 242;
            case 14 -> 24;
            case 15 -> 93;
            case 16 -> 72;
            case 17 -> 32;
            case 18 -> 88;
            case 19 -> 2;
            case 20 -> 190;
            case 21 -> 192;
            case 22 -> 69;
            case 23 -> 74;
            case 24 -> 10;
            case 25 -> 232;
            case 26 -> 229;
            case 27 -> 27;
            case 28 -> 178;
            case 29 -> 106;
            case 30 -> 109;
            case 31 -> 42;
            case 32 -> 78;
            case 33 -> 205;
            case 34 -> 35;
            case 35 -> 115;
            case 36 -> 91;
            case 37 -> 82;
            case 38 -> 202;
            case 39 -> 173;
            case 40 -> 12;
            case 41 -> 129;
            case 42 -> 175;
            case 43 -> 13;
            case 44 -> 123;
            case 45 -> 86;
            case 46 -> 240;
            case 47 -> 50;
            case 48 -> 94;
            case 49 -> 171;
            case 50 -> 104;
            case 51 -> 226;
            case 52 -> 201;
            case 53 -> 39;
            case 54 -> 67;
            case 55 -> 246;
            case 56 -> 254;
            case 57 -> 208;
            case 58 -> 49;
            case 59 -> 52;
            case 60 -> 130;
            case 61 -> 3;
            case 62 -> 184;
            case 63 -> 7;
            case 64 -> 163;
            case 65 -> 119;
            case 66 -> 147;
            case 67 -> 31;
            case 68 -> 157;
            case 69 -> 136;
            case 70 -> 151;
            case 71 -> 167;
            case 72 -> 60;
            case 73 -> 141;
            case 74 -> 177;
            case 75 -> 158;
            case 76 -> 252;
            case 77 -> 217;
            case 78 -> 84;
            case 79 -> 45;
            case 80 -> 182;
            case 81 -> 19;
            case 82 -> 140;
            case 83 -> 243;
            case 84 -> 238;
            case 85 -> 112;
            case 86 -> 148;
            case 87 -> 121;
            case 88 -> 227;
            case 89 -> 14;
            case 90 -> 143;
            case 91 -> 127;
            case 92 -> 215;
            case 93 -> 71;
            case 94 -> 77;
            case 95 -> 75;
            case 96 -> 15;
            case 97 -> 197;
            case 98 -> 111;
            case 99 -> 4;
            case 100 -> 89;
            case 101 -> 6;
            case 102 -> 144;
            case 103 -> 62;
            case 104 -> 58;
            case 105 -> 46;
            case 106 -> 28;
            case 107 -> 196;
            case 108 -> 65;
            case 109 -> 64;
            case 110 -> 213;
            case 111 -> 128;
            case 112 -> 116;
            case 113 -> 59;
            case 114 -> 164;
            case 115 -> 114;
            case 116 -> 210;
            case 117 -> 97;
            case 118 -> 187;
            case 119 -> 54;
            case 120 -> 100;
            case 121 -> 101;
            case 122 -> 241;
            case 123 -> 133;
            case 124 -> 56;
            case 125 -> 186;
            case 126 -> 235;
            case 127 -> 126;
            case 128 -> 207;
            case 129 -> 149;
            case 130 -> 138;
            case 131 -> 195;
            case 132 -> 162;
            case 133 -> 194;
            case 134 -> 193;
            case 135 -> 0;
            case 136 -> 1;
            case 137 -> 108;
            case 138 -> 25;
            case 139 -> 20;
            case 140 -> 150;
            case 141 -> 206;
            case 142 -> 223;
            case 143 -> 166;
            case 144 -> 249;
            case 145 -> 236;
            case 146 -> 139;
            case 147 -> 172;
            case 148 -> 80;
            case 149 -> 176;
            case 150 -> 225;
            case 151 -> 105;
            case 152 -> 83;
            case 153 -> 99;
            case 154 -> 153;
            case 155 -> 145;
            case 156 -> 221;
            case 157 -> 38;
            case 158 -> 142;
            case 159 -> 55;
            case 160 -> 17;
            case 161 -> 185;
            case 162 -> 90;
            case 163 -> 234;
            case 164 -> 191;
            case 165 -> 198;
            case 166 -> 118;
            case 167 -> 248;
            case 168 -> 92;
            case 169 -> 125;
            case 170 -> 247;
            case 171 -> 34;
            case 172 -> 8;
            case 173 -> 110;
            case 174 -> 16;
            case 175 -> 251;
            case 176 -> 237;
            case 177 -> 36;
            case 178 -> 179;
            case 179 -> 37;
            case 180 -> 5;
            case 181 -> 214;
            case 182 -> 209;
            case 183 -> 219;
            case 184 -> 169;
            case 185 -> 124;
            case 186 -> 188;
            case 187 -> 161;
            case 188 -> 137;
            case 189 -> 132;
            case 190 -> 230;
            case 191 -> 68;
            case 192 -> 73;
            case 193 -> 11;
            case 194 -> 21;
            case 195 -> 131;
            case 196 -> 228;
            case 197 -> 81;
            case 198 -> 224;
            case 199 -> 203;
            case 200 -> 200;
            case 201 -> 30;
            case 202 -> 154;
            case 203 -> 155;
            case 204 -> 48;
            case 205 -> 66;
            case 206 -> 47;
            case 207 -> 134;
            case 208 -> 250;
            case 209 -> 180;
            case 210 -> 212;
            case 211 -> 23;
            case 212 -> 9;
            case 213 -> 160;
            case 214 -> 18;
            case 215 -> 244;
            case 216 -> 40;
            case 217 -> 102;
            case 218 -> 70;
            case 219 -> 218;
            case 220 -> 22;
            case 221 -> 220;
            case 222 -> 53;
            case 223 -> 96;
            case 224 -> 183;
            case 225 -> 222;
            case 226 -> 199;
            case 227 -> 79;
            case 228 -> 239;
            case 229 -> 204;
            case 230 -> 61;
            case 231 -> 85;
            case 232 -> 26;
            case 233 -> 103;
            case 234 -> 152;
            case 235 -> 44;
            case 236 -> 165;
            case 237 -> 146;
            case 238 -> 255;
            case 239 -> 181;
            case 240 -> 87;
            case 241 -> 117;
            case 242 -> 135;
            case 243 -> 168;
            case 244 -> 33;
            case 245 -> 41;
            case 246 -> 216;
            case 247 -> 233;
            case 248 -> 170;
            case 249 -> 63;
            case 250 -> 253;
            case 251 -> 122;
            case 252 -> 51;
            case 253 -> 29;
            case 254 -> 231;
            default -> 98;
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

         h[var3] = new String(var4).intern();
      }

      return h[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9071;
      if (O[var3] == null) {
         O[var3] = (int)(M[var3] ^ var1);
      }

      return O[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 31631) & 32767;
      if (ab[var3] == null) {
         ab[var3] = Y[var3] ^ var1;
      }

      return ab[var3];
   }

   private static record Inner_t(int B, int i, int b, int e, int h, int u, int W) {
      CreamykeysSoundStyle.Inner_t mix(CreamykeysSoundStyle.Inner_t var1, float var2) {
         return new CreamykeysSoundStyle.Inner_t(
            dev.purxiy.gfx.GfxHelper_L.lerp(this.B, var1.B, var2),
            dev.purxiy.gfx.GfxHelper_L.lerp(this.i, var1.i, var2),
            dev.purxiy.gfx.GfxHelper_L.lerp(this.b, var1.b, var2),
            dev.purxiy.gfx.GfxHelper_L.lerp(this.e, var1.e, var2),
            dev.purxiy.gfx.GfxHelper_L.lerp(this.h, var1.h, var2),
            dev.purxiy.gfx.GfxHelper_L.lerp(this.u, var1.u, var2),
            dev.purxiy.gfx.GfxHelper_L.lerp(this.W, var1.W, var2)
         );
      }

      public int alpha() {
         return this.B;
      }

      public int mod() {
         return this.i;
      }

      public int accent() {
         return this.b;
      }

      public int legend() {
         return this.e;
      }

      public int accentLegend() {
         return this.h;
      }

      public int shell() {
         return this.u;
      }

      public int glow() {
         return this.W;
      }
   }

   private static record Inner_v(float k, float V, float c, int I, long N) {
      public float x() {
         return this.k;
      }

      public float y() {
         return this.V;
      }

      public float size() {
         return this.c;
      }

      public int color() {
         return this.I;
      }

      public long born() {
         return this.N;
      }
   }

   private static record Inner_x(String c, float Z, int C, int l) {
      public String label() {
         return this.c;
      }

      public float units() {
         return this.Z;
      }

      public int key() {
         return this.C;
      }

      public int role() {
         return this.l;
      }
   }
}
