package dev.purxiy.features.hand;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import java.util.Locale;
import net.minecraft.class_1041;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import javax.annotation.Nullable;

public final class HandHandStudio implements dev.purxiy.ui.screen.ScreenListener_T {
   private static final float o = 10.0F;
   private static final long B;
   private static final float F = 30.0F;
   private static final float x = 17.0F;
   private static final double y = 0.015;
   private static final double P = 2.5;
   private static boolean U;
   private final HandMovementModule i;
   private boolean e;
   private HandHandStudio.Inner_w O = HandHandStudio.Inner_w.m;
   @Nullable
   private class_5498 d;
   private boolean j;
   private final float[][] C = new float[][]{new float[512], new float[512]};
   private final int[] l = new int[2];
   private final float[] p = new float[512];
   private final AssetHelper_O[] H = new AssetHelper_O[]{dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F), dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F)};
   private final AssetHelper_O[] f = new AssetHelper_O[]{dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F), dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F)};
   private final Object[] n = new Object[]{new Object(), new Object()};
   private final AssetHelper_O t = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O E = dev.purxiy.core.asset.AssetHelper_O.bouncy(0.0F);
   private float G = 1.0F;
   private float k;
   private float Z;
   private float V;
   private float W;
   private float v;
   private float q;
   @Nullable
   private class_1268 Y;
   @Nullable
   private class_1268 N;
   private int J;
   private float s;
   private float a;
   private float b;
   private float w;
   private boolean g;
   private double M;
   private double Q;
   private boolean A;
   private boolean S;
   private long D;
   @Nullable
   private class_1268 c;
   private String R = "";
   private float T = -10.0F;
   private final AssetHelper_O u = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final AssetHelper_O wj = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final float[] r = new float[4];
   private final AssetHelper_O L = new AssetHelper_O(0.0F, 260.0F, 32.0F);
   private boolean h;
   private float z = -10.0F;
   private String K = "";
   private String X = "";
   private float m = -10.0F;
   private final AssetHelper_O I = new AssetHelper_O(0.0F, 420.0F, 41.0F);
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;

   HandHandStudio(HandMovementModule var1) {
      this.i = var1;
   }

   public static boolean measuring() {
      return U;
   }

   @Override
   public String title() {
      return "Hand Studio";
   }

   @Override
   public String subtitle() {
      return "Drag your hand into place and watch it move, live";
   }

   @Override
   public String icon() {
      return "hand-grab";
   }

   @Override
   public dev.purxiy.ui.screen.ScreenListener_T.q dock() {
      long var1 = 33154159603150L;
      long var3 = var1 ^ 60687315000126L;
      return z(var3, class_1268.field_5808) > 0 ? dev.purxiy.ui.screen.ScreenListener_T.q.TOP_LEFT : dev.purxiy.ui.screen.ScreenListener_T.q.TOP_RIGHT;
   }

   @Override
   public void setOpen(boolean var1) {
      this.N = null;
      this.Y = null;
      this.T = -10.0F;
      if (U != var1) {
         U = var1;
         class_310 var2 = class_310.method_1551();
         if (var1) {
            this.d = var2.field_1690.method_31044();
            this.j = var2.field_1690.field_1842;
            var2.field_1690.method_31043(class_5498.field_26664);
            var2.field_1690.field_1842 = false;
            dev.purxiy.features.hand.HandSmooth.setPreview(this.O.stack());
            this.h = false;
            this.t.snap(0.0F);
         } else {
            if (this.d != null) {
               var2.field_1690.method_31043(this.d);
               var2.field_1690.field_1842 = this.j;
               this.d = null;
            }

            dev.purxiy.features.hand.HandSmooth.setPreview(null);
            dev.purxiy.features.hand.HandSmooth.setDemoSwing(false);
            dev.purxiy.features.hand.HandSmooth.setDemoWalk(false);
            this.N = null;
            this.Y = null;
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.e;
      this.e = false;
      return var1;
   }

   @Override
   public void render(UiCanvas var1, float var2, float var3) {
      long var4 = 28297225104985L;
      long var6 = var4 ^ 3397955665761L;
      long var8 = var4 ^ 27117367022342L;
      long var10001 = var4 ^ 94531343020597L;
      int var10 = (int)((var4 ^ 94531343020597L) >>> 32);
      int var11 = (int)((var4 ^ 94531343020597L) << 32 >>> 40);
      int var12 = (int)(var10001 << 56 >>> 56);
      long var13 = var4 ^ 100480653171105L;
      long var15 = var4 ^ 24149376640454L;
      var10001 = var4 ^ 15366427911558L;
      int var17 = (int)((var4 ^ 15366427911558L) >>> 32);
      int var18 = (int)((var4 ^ 15366427911558L) << 32 >>> 56);
      int var19 = (int)(var10001 << 40 >>> 40);
      var10001 = var4 ^ 103982665244434L;
      int var20 = (int)((var4 ^ 103982665244434L) >>> 32);
      int var21 = (int)((var4 ^ 103982665244434L) << 32 >>> 48);
      int var22 = (int)(var10001 << 48 >>> 48);
      long var23 = (var4 ^ 104486149488328L) >>> 16;
      int var25 = (int)((var4 ^ 104486149488328L) << 48 >>> 48);
      long var26 = var4 ^ 78383280611392L;
      GfxAlphaDepth var28 = var1.canvas;
      float var29 = this.t.target(U ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      this.G = var28.pixelScale();
      this.k = var28.width();
      this.Z = var28.height();
      boolean var30 = this.dock().right();
      this.V = var30 ? 0.0F : var3 + 16.0F;
      this.W = var30 ? var3 - 16.0F : this.k;
      this.v = var1.mouseX;
      this.q = var1.mouseY;
      if (!(var29 <= 0.01F)) {
         this.P(var10, var11, (byte)var12);
         boolean var31 = W(var15, this.r, var1.mouseX, var1.mouseY);
         boolean var32 = !var1.masked() && this.f(var1.mouseX, var23, (short)var25);
         this.Y = this.N != null ? this.N : (var32 && !var31 ? this.w(var8, var1.mouseX, var1.mouseY) : null);
         if (this.Y != null) {
            var1.claim(this.n[j(var26, this.Y)], UiCanvas.e.MOVE);
         }

         var28.pushAlpha(var29);
         this.a(var1, var6, var28);
         this.q(var1, var28, var13);
         this.y(var17, (byte)var18, var19, var1, var28);
         this.r(var20, var1, var28, var21, (short)var22, var29);
         var28.popAlpha();
      }
   }
   private void P(int var1, int var2, byte var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56;
      long var6 = var4 ^ 20563439784565L;
      class_310 var9 = class_310.method_1551();
      class_276 var10 = var9.method_1522();
      Matrix4f var11 = new Matrix4f(dev.purxiy.features.hand.HandPipeline.projection()).mul(dev.purxiy.features.hand.HandPipeline.modelView());
      class_1268[] var12 = class_1268.values();
      int var13 = var12.length;
      boolean var8 = false;
      int var14 = 0;

      while (var14 < var13) {
         class_1268 var15 = var12[var14];
         int var16 = j(var6, var15);
         int var17 = dev.purxiy.features.hand.HandPipeline.geometry().hull(var15, var11, (float)var10.field_1482, (float)var10.field_1481, this.p);
         int var18 = 0;

         boolean var10000;
         label45:
         while (true) {
            if (var18 < var17 * 2) {
               this.C[var16][var18] = this.p[var18] / this.G;
               var10000 = var8;
               if (var3 <= 0) {
                  break;
               }

               if (var8) {
                  var10000 = var8;
                  break;
               }

               var18++;
               if (!var8) {
                  continue;
               }
            }

            while (var1 <= 0) {
               var10000 = var8;
               if (var3 <= 0) {
                  break label45;
               }

               if (var8) {
                  var10000 = var8;
                  break label45;
               }

               var18++;
               if (!var8) {
                  continue label45;
               }
            }

            this.l[var16] = var17;
            var14++;
            var10000 = var8;
            break;
         }

         if (var10000) {
            break;
         }
      }
   }
   private void a(UiCanvas var1, long var2, GfxAlphaDepth var4) {
      byte var36 = 0;
      byte var40 = 0;
      long var5 = var2 ^ 14131735826364L;
      long var7 = var2 ^ 75166799912737L;
      class_1268 var10 = this.c(var5);
      byte var11 = ((this.i.A.enabled()) ? (byte)1 : (byte)0);
      class_1268[] var12 = class_1268.values();
      byte var9 = 0;
      int var13 = var12.length;
      int var14 = 0;

      while (var14 < var13) {
         class_1268 var15;
         int var16;
         byte var32;
         label217: {
            label216: {
               label225: {
                  var15 = var12[var14];
                  var16 = j(var7, var15);
                  HandHandStudio var10000 = this;
                  if (var9 == 0) {
                     if (this.Y == null) {
                        break label225;
                     }

                     var10000 = this;
                  }

                  if (var10000.Y == var15) {
                     break label216;
                  }

                  var32 = var11;
                  if (var9 != 0) {
                     break label217;
                  }

                  if (var11 != 0) {
                     break label216;
                  }
               }

               var32 = 0;
               break label217;
            }

            var32 = 1;
         }

         byte var17 = (byte)var32;
         float var18 = this.H[var16].target(var17 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         float var19 = this.f[var16].target(var10 != var15 && var11 == 0 ? 0.0F : 1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         var32 = var9;
         int var20 = this.l[var16];
         if (var2 > 0L) {
            label99:
            if (var9 == 0) {
               label227: {
                  var32 = (byte)(var20);
                  if (var2 > 0L) {
                     if (var20 < 3) {
                        break label227;
                     }

                     float var45;
                     var32 = (byte)((var45 = var18 + var19 * 0.4F - 0.01F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1));
                  }

                  label186: {
                     if (var2 >= 1L) {
                        if (var32 > 0) {
                           break label186;
                        }

                        var32 = var9;
                     }

                     if (var32 == 0) {
                        break label227;
                     }
                  }

                  float[] var21;
                  label178: {
                     label177: {
                        label228: {
                           var21 = this.C[var16];
                           HandHandStudio var35 = this;
                           if (var9 == 0) {
                              if (this.N == null) {
                                 break label228;
                              }

                              var35 = this;
                           }

                           if (var35.N == var15) {
                              break label177;
                           }

                           var36 = var11;
                           if (var9 != 0) {
                              break label178;
                           }

                           if (var11 != 0) {
                              break label177;
                           }
                        }

                        var36 = 0;
                        break label178;
                     }

                     var36 = 1;
                  }

                  label163: {
                     byte var22 = var36;
                     var32 = var22;
                     if (var9 == 0) {
                        if (var22 != 0) {
                           var32 = (byte)(dev.purxiy.ui.theme.ThemePalette.MAGENTA);
                           break label163;
                        }

                        short var38 = 21203;
                        long var10001 = 5933335680569383547L ^ var2;
                        var32 = (byte)(-3558657);
                     }

                     var32 = (byte)(dev.purxiy.ui.theme.ThemeUniforms.tint(var32));
                  }

                  int var23 = var32;
                  float var24 = Math.max(var18, 0.32F * var19);
                  float var25 = 0.0F;
                  float var26 = 0.0F;
                  int var27 = 0;

                  label156: {
                     label155:
                     while (true) {
                        if (var27 < var20) {
                           var40 = var9;
                           if (var2 <= 0L) {
                              break label156;
                           }

                           if (var9 != 0) {
                              break;
                           }

                           var25 += var21[var27 * 2];
                           var26 += var21[var27 * 2 + 1];
                           var27++;
                           if (var9 == 0) {
                              continue;
                           }
                        }

                        do {
                           var25 /= (float)var20;
                           var26 /= (float)var20;
                           if (var2 > 0L) {
                              var27 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.07F * var18);
                              break label155;
                           }

                           var26 = 0.07F + var18;
                           var27++;
                        } while (dev.purxiy.ui.theme.ThemePalette.VIOLET == 0);
                     }

                     var40 = 0;
                  }

                  int var28 = var40;

                  label113: {
                     while (true) {
                        if (var28 < var20) {
                           var32 = (byte)(var28);
                           if (var2 >= 1L) {
                              var32 = (byte)(var28 + 1);
                              if (var9 != 0) {
                                 break;
                              }

                              var32 %= var20;
                           }

                           int var29 = var32;
                           byte var43 = var9;
                           if (var2 > 0L) {
                              if (var9 == 0) {
                                 if (var18 > 0.01F) {
                                    var4.triangle(var25, var26, var21[var28 * 2], var21[var28 * 2 + 1], var21[var29 * 2], var21[var29 * 2 + 1], var27);
                                 }

                                 var28++;
                              }

                              var43 = var9;
                           }

                           if (var43 == 0) {
                              continue;
                           }
                        }

                        if (var2 < 0L) {
                           break label113;
                        }

                        var32 = 0;
                        break;
                     }

                     var28 = var32;
                  }

                  label138:
                  while (true) {
                     if (var28 < var20) {
                        int var30 = (var28 + 1) % var20;
                        if (var2 >= 1L) {
                           float var44 = var21[var28 * 2];
                           float var10002 = var21[var28 * 2 + 1];
                           float var10003 = var21[var30 * 2];
                           float var10004 = var21[var30 * 2 + 1];
                           float var10007 = 0.1F * var24;
                           if (var9 == 0) {
                              var4.line(var44, var10002, var10003, var10004, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, var10007));
                              var28++;
                              if (var9 == 0) {
                                 continue;
                              }

                              if (var2 >= 1L) {
                                 var28 = 0;
                              }
                           } else {
                              var4.line(var44, var10002, var10003, var10004, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, var10007));
                              var28++;
                              if (var9 != 0) {
                                 break;
                              }
                           }
                        } else {
                           var28++;
                           if (var9 != 0) {
                              break;
                           }
                        }
                     } else if (var2 >= 1L) {
                        var28 = 0;
                     }

                     while (true) {
                        if (var28 >= var20) {
                           break label138;
                        }

                        int var31 = (var28 + 1) % var20;
                        if (var9 != 0) {
                           break label99;
                        }

                        var4.line(
                           var21[var28 * 2], var21[var28 * 2 + 1], var21[var31 * 2], var21[var31 * 2 + 1], 1.4F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var23, 0.85F * var24)
                        );
                        var28++;
                        if (var9 != 0) {
                           break label138;
                        }
                     }
                  }
               }

               if (var2 > 1L) {
                  var14++;
               }
            }

            var32 = var9;
         }

         if (var32 != 0) {
            break;
         }
      }
   }

   private void q(UiCanvas var1, GfxAlphaDepth var2, long var3) {
      long var10001 = var3 ^ 122621626137379L;
      int var5 = (int)((var3 ^ 122621626137379L) >>> 32);
      int var6 = (int)((var3 ^ 122621626137379L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var3 ^ 118507267342600L;
      long var10 = var3 ^ 93113033632124L;
      boolean var12 = false;
      boolean var13 = this.N != null && this.J == 0 && this.g;
      float var14 = this.wj.target(var13 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
      class_1268 var15 = this.N != null ? this.N : this.c(var10);
      if (!(var14 <= 0.01F)) {
         int var16 = z(var8, var15);
         float[] var17 = dev.purxiy.features.hand.HandSmooth.shown(var15);
         float[] var18 = this.g((float)var16 * 0.56F, var5, (short)var6, var7, -0.52F, -0.72F);
         float[] var19 = this.g((float)var16 * (0.56F + var17[0]), var5, (short)var6, var7, -0.52F + var17[1], -0.72F - var17[2]);
         if (var18 != null) {
            float[] var10000 = var19;
            if (true) {
               if (var19 == null) {
                  return;
               }

               var2.pushAlpha(var14);
               var10000 = var19;
            }

            float var20 = (float)Math.hypot((double)(var10000[0] - var18[0]), (double)(var19[1] - var18[1]));
            if (var20 > 8.0F) {
               int var21 = (int)(var20 / 9.0F);
               int var22 = 0;

               while (var22 < var21) {
                  float var23 = ((float)var22 + 0.2F) / (float)var21;
                  float var24 = ((float)var22 + 0.7F) / (float)var21;
                  float var10002 = A(var18[0], var19[0], var23);
                  float var10003 = A(var18[1], var19[1], var23);
                  float var10004 = A(var18[0], var19[0], var24);
                  float var10005 = A(var18[1], var19[1], var24);
                  short var10007 = 9355;
                  long var10008 = 2687114731080305385L ^ var3;
                  var2.line(var10002, var10003, var10004, var10005, 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1449985), 0.45F));
                  var22++;
                  if (false) {
                     break;
                  }
               }
            }

            boolean var25 = var20 < 3.0F;
            float var26 = var18[0];
            float var27 = var18[1];
            int var33;
            if (var25) {
               var33 = dev.purxiy.ui.theme.ThemePalette.MAGENTA;
            } else {
               short var34 = 29770;
               long var10006 = 9026297925178268198L ^ var3;
               var33 = dev.purxiy.ui.theme.ThemeUniforms.tint(-1449985);
            }

            var2.ring(var26, var27, 7.0F, 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var33, var25 ? 0.95F : 0.55F));
            int var28 = 1884393390 - (char)-16280;
            int var29 = -1884262320 + -((char)-2677);
            int var31 = (int)var3;
            float var30 = var18[0];
            float var32 = var18[1] + 16.0F;
            short var35 = 29770;
            long var36 = 9026297925178268198L ^ var3;
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               "VANILLA",
               var30,
               var32,
               7.5F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1449985), 0.6F),
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE,
               0.1F
            );
            var2.glowCircle(var19[0], var19[1], 3.2F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F));
            var2.circle(var19[0], var19[1], 3.2F, -1);
            var2.popAlpha();
         }
      }
   }

   @Nullable
   private float[] g(float var1, int var2, short var3, int var4, float var5, float var6) {
      Vector4f var10 = dev.purxiy.features.hand.HandPipeline.projection().transform(new Vector4f(var1, var5, var6, 1.0F));
      boolean var9 = false;
      float var12;
      int var10000 = (var12 = var10.w - 1.0E-4F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
      if (!var9) {
         if (var10000 <= 0) {
            return null;
         }

         var10000 = 2;
      }

      float[] var11 = new float[var10000];
      var11[0] = (var10.x / var10.w * 0.5F + 0.5F) * this.k;
      var11[1] = (0.5F - var10.y / var10.w * 0.5F) * this.Z;
      return var11;
   }
   private void y(int var1, byte var2, int var3, UiCanvas var4, GfxAlphaDepth var5) {
      String var37 = null;
      byte var10001 = 0;
      float var42 = 0.0F;
      long var6;
      long var8;
      long var10;
      long var12;
      byte var14;
      class_1268 var15;
      byte var35;
      label149: {
         label152: {
            var6 = (long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40;
            var8 = var6 ^ 2425290397019L;
            var10 = var6 ^ 82135912465862L;
            var12 = var6 ^ 84816059402124L;
            var15 = this.Y;
            var14 = 0;
            HandHandStudio var10000 = this;
            if (var14 == 0) {
               if (this.N == null) {
                  break label152;
               }

               var10000 = this;
            }

            var35 = ((var10000.g) ? (byte)1 : (byte)0);
            if (var14 != 0) {
               break label149;
            }

            if (var10000.g) {
               var35 = 1;
               break label149;
            }
         }

         var35 = 0;
      }

      byte var16;
      label138: {
         label137: {
            var16 = (byte)var35;
            var35 = var16;
            if (var14 == 0) {
               if (var16 != 0) {
                  break label137;
               }

               float var45;
               var35 = (byte)((var45 = var4.time - this.T - 1.2F) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1));
            }

            if (var35 >= 0) {
               var37 = var15 == null ? "" : this.U(var15, var12);
               break label138;
            }
         }

         var37 = this.R;
      }

      String var17;
      float var43;
      label129: {
         label128: {
            label127: {
               var17 = var37;
               if (var15 != null) {
                  var10001 = ((var17.isEmpty()) ? (byte)1 : (byte)0);
                  if (var14 != 0) {
                     break label127;
                  }

                  if (var10001 == 0) {
                     break label128;
                  }
               }

               var10001 = var16;
            }

            if (var10001 == 0) {
               var43 = 0.0F;
               break label129;
            }
         }

         var43 = 1.0F;
      }

      float var18 = this.u.target(var43).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var4.dt));
      float var46;
      var35 = (byte)((var46 = var18 - 0.01F) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1));
      if (var14 == 0) {
         if (var35 <= 0) {
            return;
         }

         var35 = ((var17.isEmpty()) ? (byte)1 : (byte)0);
      }

      if (var35 == 0) {
         class_1268 var39 = var15;
         if (var14 == 0) {
            var39 = var15 != null ? var15 : this.c(var8);
         }

         class_1268 var19 = var39;
         int var20 = this.l[j(var10, var19)];
         if (var20 >= 3) {
            float var34 = 0.0F;
            float[] var21 = this.C[j(var10, var19)];
            float var22 = Float.MAX_VALUE;
            float var23 = -Float.MAX_VALUE;
            float var24 = Float.MAX_VALUE;
            int var25 = 0;

            float var40 = 0.0F;
            label109:
            while (true) {
               if (var25 < var20) {
                  var40 = Math.min(var22, var21[var25 * 2]);
                  if (var14 != 0) {
                     break;
                  }

                  var22 = var40;
               } else if (var2 <= 0) {
                  var40 = this.E.update(var4.dt);
                  break;
               }

               do {
                  var23 = Math.max(var23, var21[var25 * 2]);
                  var24 = Math.min(var24, var21[var25 * 2 + 1]);
                  var25++;
                  if (var14 == 0) {
                     continue label109;
                  }
               } while (var2 > 0);

               var40 = this.E.update(var4.dt);
               break;
            }

            float var26;
            float var28;
            float var29;
            float var32;
            float var33;
            label95: {
               label94: {
                  label154: {
                     var34 = var40;
                     var35 = var14;
                     var26 = 9.5F;
                     float var27 = var5.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var17, var26);
                     var28 = var27 + 26.0F;
                     var29 = 22.0F;
                     float var30 = Math.max(this.V, 12.0F);
                     float var31 = Math.max(var30, Math.min(this.W, this.k - 12.0F) - var28);
                     var32 = Math.clamp((Math.max(var22, this.V) + Math.min(var23, this.W)) / 2.0F - var28 / 2.0F, var30, var31);
                     var33 = var24 - var29 - 12.0F;
                     if (var1 > 0) {
                        if (var14 != 0) {
                           break label95;
                        }

                        var42 = var33;
                        if (var3 <= 0) {
                           break label154;
                        }

                        float var47;
                        var35 = (byte)((var47 = var33 - 12.0F) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1));
                     }

                     if (var35 >= 0) {
                        break label94;
                     }

                     var32 = Math.clamp(this.v + 16.0F, var30, var31);
                     var42 = Math.clamp(this.q - var29 - 14.0F, 12.0F, this.Z - var29 - 12.0F);
                  }

                  var33 = var42;
               }

               var5.pushAlpha(var18);
               var5.push();
               var5.scaleAround(1.0F + 0.08F * var34, var32 + var28 / 2.0F, var33 + var29 / 2.0F);
               var5.shadow(var32, var33, var28, var29, var29 / 2.0F, 14.0F, 0.0F, 0.0F, 4.0F, a(29518, 9165461687265075460L ^ var6));
               var5.roundRect(var32, var33, var28, var29, var29 / 2.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(22645, 29295405440436787L ^ var6)));
            }

            float var10005;
            int var10007;
            int var10008;
            float var10009;
            label81: {
               var10005 = var29 / 2.0F;
               var10007 = a(8241, 8118481407849722472L ^ var6);
               var10008 = dev.purxiy.ui.theme.ThemePalette.MAGENTA;
               if (var1 >= 0) {
                  var10009 = 0.6F;
                  if (var14 != 0) {
                     break label81;
                  }

                  var10008 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.6F);
               }

               var10009 = var16 != 0 ? 1.0F : 0.0F;
            }

            var5.roundRectOutline(var32, var33, var28, var29, var10005, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(var10007, var10008, var10009));
            var43 = var32 + 11.0F;
            float var10002 = var33 + var29 / 2.0F;
            int var10004 = var16;
            if (var14 == 0) {
               var10004 = var16 != 0 ? dev.purxiy.ui.theme.ThemePalette.MAGENTA : dev.purxiy.ui.theme.ThemePalette.PURPLE;
            }

            var5.circle(var43, var10002, 2.5F, var10004);
            var5.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               var17,
               var32 + 18.0F,
               var33 + var29 / 2.0F,
               var26,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var5.pop();
            var5.popAlpha();
         }
      }
   }

   private void r(int var1, UiCanvas var2, GfxAlphaDepth var3, int var4, short var5, float var6) {
      boolean var58 = false;
      int var59 = 0;
      GfxAlphaDepth var61 = null;
      float var73 = 0.0F;
      byte var62 = 0;
      byte var67 = 0;
      long var7 = (long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      long var10001 = var7 ^ 111448299755772L;
      int var9 = (int)((var7 ^ 111448299755772L) >>> 32);
      int var10 = (int)((var7 ^ 111448299755772L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      long var12 = var7 ^ 82896875895508L;
      long var14 = var7 ^ 7655078009037L;
      long var16 = var7 ^ 62863313628014L;
      long var18 = var7 ^ 75460579251296L;
      var10001 = var7 ^ 35222102460960L;
      int var20 = (int)((var7 ^ 35222102460960L) >>> 48);
      int var21 = (int)((var7 ^ 35222102460960L) << 16 >>> 32);
      int var22 = (int)(var10001 << 48 >>> 48);
      GfxPurxiyHUD var24 = dev.purxiy.gfx.GfxPurxiyHUD.get();
      class_310 var25 = class_310.method_1551();
      byte var23 = 0;
      float var26 = var24.fromGui((double)(var25.method_22683().method_4502() - a(24150, 4226672548756043406L ^ var7))) - 10.0F;
      float var27 = Math.max(this.V, 16.0F);
      float var28 = Math.min(this.W, this.k - 16.0F);
      String var29 = a(-803196960 - -6653, -803196960 + -8993, (int)var7);
      float var30 = var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var29, 9.5F);
      float var31 = 0.0F;
      HandHandStudio.Inner_m[] var32 = HandHandStudio.Inner_m.values();
      int var33 = var32.length;
      int var34 = 0;

      float var10000;
      while (true) {
         if (var34 < var33) {
            HandHandStudio.Inner_m var35 = var32[var34];
            var10000 = var31;
            if (var23 != 0) {
               break;
            }

            float var71 = this.X(var3, var35, var9, (short)var10, (short)var11);
            int var10002 = ((A(var16, var35)) ? 1 : 0);
            if (var23 == 0) {
               var10002 = var10002 != 0 ? a(24266, 8032994854738376198L ^ var7) : 5;
            }

            var31 += var71 + (float)var10002;
            var34++;
            if (var23 == 0) {
               continue;
            }
         }

         var10000 = 30.0F + var30;
         if (var4 >= 0) {
            var10000 = var10000 + var31 + 8.0F;
         }
         break;
      }

      float var52 = var10000;
      float var53 = this.dock().right()
         ? Math.min(var28 - var52, (var27 + var28) / 2.0F - var52 / 2.0F)
         : Math.max(var27, (var27 + var28) / 2.0F - var52 / 2.0F);
      float var54 = var26 - 30.0F;
      HandHandStudio var56 = this;
      if (var23 == 0) {
         if (!this.h) {
            this.L.snap(var54 + 14.0F);
            this.h = true;
         }

         var56 = this;
      }

      float var55 = var56.L.target(var54).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var2.dt));
      this.r[0] = var53;
      this.r[1] = var55 - 17.0F - 6.0F;
      this.r[2] = var52;
      this.r[3] = 53.0F;
      this.U(var2, var3, var53 + var52 / 2.0F, var18, var55 - 6.0F - 17.0F);
      var3.shadow(var53, var55, var52, 30.0F, 15.0F, 20.0F, 0.0F, 0.0F, 6.0F, a(2786, 6527639109586870846L ^ var7));
      var3.roundRect(var53, var55, var52, 30.0F, 15.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(25657, 1594567046122736874L ^ var7)));
      var3.roundRectOutlineGradient(
         var53, var55, var52, 30.0F, 15.0F, 1.0F, 90.0F, a(28783, 2678754532115978404L ^ var7), a(24590, 2902312970990094555L ^ var7)
      );
      var3.icon(a(-803196960 - -6661, -803196960 + -8300, (int)var7), var53 + 12.0F + 6.0F, var55 + 15.0F, 12.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
      var3.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         var29,
         var53 + 12.0F + 12.0F + 6.0F,
         var55 + 15.0F,
         9.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      float var36 = var53 + 12.0F + 12.0F + 6.0F + var30;
      HandHandStudio.Inner_m[] var37 = HandHandStudio.Inner_m.values();
      int var38 = var37.length;
      int var39 = 0;

      while (var39 < var38) {
         Object var69 = null;
         boolean var65 = false;
         String var66 = null;
         HandHandStudio.Inner_m var40;
         label233: {
            var40 = var37[var39];
            float var41 = A(var16, var40) ? 14.0F : 5.0F;
            byte var57 = var23;
            if (var1 >= 0) {
               if (var23 != 0) {
                  break label233;
               }

               var57 = ((A(var16, var40)) ? (byte)1 : (byte)0);
            }

            if (var57 != 0) {
               var3.rect(var36 + var41 / 2.0F - 0.5F, var55 + 8.0F, 1.0F, 14.0F, a(30477, 7348753131307933659L ^ var7));
            }

            var36 += var41;
         }

         float var42;
         float var43;
         float var44;
         label208: {
            var42 = this.X(var3, var40, var9, (short)var10, (short)var11);
            var43 = 22.0F;
            var44 = var55 + (30.0F - var43) / 2.0F;
            var40.s[0] = var36;
            var40.s[1] = var44;
            var40.s[2] = var42;
            var40.s[3] = var43;
            label207:
            if (this.N == null) {
               var58 = var2.masked();
               byte var72 = var23;
               if (var4 > 0) {
                  if (var23 == 0) {
                     if (var58) {
                        break label207;
                     }

                     var58 = W(var12, var40.s, var2.mouseX, var2.mouseY);
                  }

                  var72 = var23;
               }

               if (var72 != 0) {
                  break label208;
               }

               if (var58) {
                  var58 = true;
                  break label208;
               }
            }

            var58 = false;
         }

         boolean var45 = var58;
         if (var45) {
            var2.claim(var40, UiCanvas.e.HAND);
         }

         float var46;
         byte var47;
         label191: {
            var46 = var40.T.target(var45 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt));
            var47 = ((this.q(var40, (char)var20, var21, (char)var22)) ? (byte)1 : (byte)0);
            if (var40 == HandHandStudio.Inner_m.y) {
               var59 = ((this.R(var14, var2.time)) ? 1 : 0);
               if (var23 != 0) {
                  break label191;
               }

               if (var59 != 0) {
                  var59 = 1;
                  break label191;
               }
            }

            var59 = 0;
         }

         byte var48;
         float var75;
         float var10003;
         float var10004;
         float var10005;
         float var10006;
         int var10007;
         int var10008;
         float var10009;
         label184: {
            label183: {
               label235: {
                  var48 = (byte)(var59);
                  byte var60 = var48;
                  if (var23 == 0) {
                     if (var48 != 0) {
                        var61 = var3;
                        var73 = var36;
                        var75 = var44;
                        var10003 = var42;
                        var10004 = var43;
                        var10005 = var43 / 2.0F;
                        var10006 = 0.0F;
                        var10007 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.85F + 0.15F * var46);
                        var10008 = dev.purxiy.ui.theme.ThemePalette.PINK;
                        var10009 = 0.85F + 0.15F * var46;
                        if (var4 <= 0) {
                           break label184;
                        }

                        var3.roundRectGradient(var36, var44, var42, var43, var10005, 0.0F, var10007, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, var10009));
                        if (var23 == 0) {
                           break label235;
                        }
                     }

                     var60 = var47;
                  }

                  if (var60 != 0) {
                     var61 = var3;
                     var73 = var36;
                     var75 = var44;
                     var10003 = var42;
                     var10004 = var43;
                     var10005 = var43 / 2.0F;
                     var10006 = 0.0F;
                     if (var4 <= 0) {
                        break label183;
                     }

                     var3.roundRectGradient(
                        var36,
                        var44,
                        var42,
                        var43,
                        var10005,
                        0.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.85F + 0.15F * var46),
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.85F + 0.15F * var46)
                     );
                     if (var23 == 0) {
                        break label235;
                     }
                  }

                  var3.roundRect(
                     var36,
                     var44,
                     var42,
                     var43,
                     var43 / 2.0F,
                     dev.purxiy.gfx.GfxHelper_L.lerp(a(31081, 3834899471363412414L ^ var7), a(25875, 8440835254156561885L ^ var7), var46)
                  );
               }

               var61 = var3;
               var73 = var36;
               var75 = var44;
               var10003 = var42;
               var10004 = var43;
               var10005 = var43 / 2.0F;
               var10006 = 1.0F;
            }

            var10007 = a(8515, 6995203570589059475L ^ var7);
            var10008 = a(17662, 1715524368942246966L ^ var7);
            var10009 = var46;
         }

         var61.roundRectOutline(var73, var75, var10003, var10004, var10005, var10006, dev.purxiy.gfx.GfxHelper_L.lerp(var10007, var10008, var10009));
         var62 = var47;
         label165:
         if (var23 == 0) {
            label162:
            if (var47 == 0) {
               int var63 = var48;
               int var74 = var23;
               if (var5 < 0) {
                  if (var23 == 0) {
                     if (var48 != 0) {
                        break label162;
                     }

                     var63 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
                  }

                  var74 = dev.purxiy.ui.theme.ThemePalette.TEXT;
               }

               var62 = (byte)(dev.purxiy.gfx.GfxHelper_L.lerp(var63, var74, var46));
               break label165;
            }

            var62 = (byte)(dev.purxiy.ui.theme.ThemePalette.TEXT);
         }

         int var49;
         label152: {
            label151: {
               var49 = var62;
               HandHandStudio.Inner_m var64 = var40;
               if (var23 == 0) {
                  if (var40 == HandHandStudio.Inner_m.u) {
                     var65 = dev.purxiy.features.hand.HandSmooth.demoSwing();
                     if (var1 <= 0) {
                        break label151;
                     }

                     if (var65) {
                        var65 = ((-803196960 - -6656) != 0);
                        break label151;
                     }
                  }

                  var64 = var40;
               }

               var66 = var64.W;
               break label152;
            }

            var66 = a(-803196960 - -6656, 803196960 - 7254, (int)var7);
         }

         label141: {
            label237: {
               String var50;
               label238: {
                  var50 = var66;
                  var67 = var23;
                  if (var4 > 0) {
                     if (var23 == 0) {
                        if (var40.b != null) {
                           break label238;
                        }

                        var3.icon(var50, var36 + var42 / 2.0F, var44 + var43 / 2.0F, 12.0F, var49);
                     }

                     var67 = var23;
                  }

                  if (var1 < 0) {
                     break label141;
                  }

                  if (var67 == 0) {
                     break label237;
                  }
               }

               label128: {
                  int var68 = var48;
                  if (var1 >= 0) {
                     var69 = null;
                     if (var48 == 0) {
                        var69 = var40.b;
                        break label128;
                     }

                     var68 = -803196960 - -6673;
                  }

                  var69 = a(var68, -803196960 + -5179, (int)var7);
               }

               String var51 = (String)var69;
               var3.icon(
                  var50,
                  var36 + 11.0F + 5.5F,
                  var44 + var43 / 2.0F,
                  11.0F,
                  var40 == HandHandStudio.Inner_m.r ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var46) : var49
               );
               var3.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  var51,
                  var36 + 11.0F + 11.0F + 5.0F,
                  var44 + var43 / 2.0F,
                  8.8F,
                  var49,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
            }

            var36 += var42;
            var67 = var23;
            var39++;
         }

         if (var67 != 0) {
            break;
         }
      }
   }

   private static boolean A(long var0, HandHandStudio.Inner_m var2) {
      boolean var3 = false;
      HandHandStudio.Inner_m var10000 = var2;
      boolean var10001 = false;
      if (var0 > 0L) {
         if (true) {
            if (var2 == HandHandStudio.Inner_m.u) {
               return true;
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000 == HandHandStudio.Inner_m.G) {
            return true;
         }

         var10000 = var2;
      }

      return var10000 == HandHandStudio.Inner_m.y;
   }

   private float X(GfxAlphaDepth var1, HandHandStudio.Inner_m var2, int var3, short var4, short var5) {
      int var10000 = 0;
      long var6 = (long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      long var8 = var6 ^ 109585057038385L;
      boolean var10 = false;
      if (var2.b == null) {
         return 26.0F;
      } else {
         String var12;
         label21: {
            label20: {
               if (var2 == HandHandStudio.Inner_m.y) {
                  var10000 = ((this.R(var8, dev.purxiy.gfx.GfxPurxiyHUD.get().time())) ? 1 : 0);
                  if (var4 > 0) {
                     break label20;
                  }

                  if (var10000 != 0) {
                     var10000 = 1148304270 - (char)-21897;
                     break label20;
                  }
               }

               var12 = var2.b;
               break label21;
            }

            var12 = a(var10000, -1148304270 - -((char)-29609), (int)var6);
         }

         String var11 = var12;
         return 27.0F + var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var11, 8.8F) + 11.0F;
      }
   }

   private boolean q(HandHandStudio.Inner_m var1, char var2, int var3, char var4) {
      boolean var7 = false;
      int var10000 = var1.ordinal();
      if (var3 >= 0) {
         switch (var10000) {
            case 0:
               var10000 = ((dev.purxiy.features.hand.HandSmooth.demoSwing()) ? 1 : 0);
               break;
            case 1:
               var10000 = ((dev.purxiy.features.hand.HandSmooth.demoWalk()) ? 1 : 0);
               break;
            default:
               var10000 = var1.shown() == this.O ? 1 : 0;
         }
      }

      return var10000 != 0;
   }

   private boolean R(long var1, float var3) {
      boolean var4 = false;
      return var3 - this.z < 2.5F;
   }

   private void U(UiCanvas var1, GfxAlphaDepth var2, float var3, long var4, float var6) {
      GfxAlphaDepth var18 = null;
      label46: {
         long var7 = var4 ^ 52614145429733L;
         boolean var9 = false;
         String var10 = this.N(var1.time, var7);
         if (true) {
            if (var10.equals(this.K)) {
               break label46;
            }

            this.X = this.K;
            this.K = var10;
         }

         this.m = var1.time;
      }

      float var16;
      label40: {
         float var11 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.K, 7.8F) + 22.0F;
         AssetHelper_O var10000 = this.I;
         if (var4 >= 1L) {
            if (!(this.I.value() <= 0.0F)) {
               var16 = this.I.target(var11).update(var1.dt);
               break label40;
            }

            var10000 = this.I.snap(var11);
         }

         var16 = var10000.value();
      }

      float var14;
      float var15;
      float var10001;
      label49: {
         float var12 = var16;
         int var17 = 0;
         float var13 = var3 - var12 / 2.0F;
         var14 = dev.purxiy.core.asset.AssetListener_U.STANDARD.apply(Math.max(0.0F, Math.min(1.0F, (var1.time - this.m) / 0.22F)));
         var15 = var6 + 8.5F;
         if (var4 >= 1L) {
            if (false) {
               return;
            }

            var18 = var2;
            var10001 = var13;
            if (var4 < 1L) {
               break label49;
            }

            var2.roundRect(var13, var6, var12, 17.0F, 8.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(31118, 942618653664625971L ^ var4)));
            var2.roundRectOutline(var13, var6, var12, 17.0F, 8.5F, 1.0F, a(20471, 4647469072451138398L ^ var4));
            var2.pushClip(var13, var6, var12, 17.0F, 8.5F);
            float var19;
            var17 = (var19 = var14 - 1.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
         }

         if (var17 < 0 && !this.X.isEmpty()) {
            var2.pushAlpha(1.0F - var14);
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.X, var3, var15 - 5.0F * var14, 7.8F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var2.popAlpha();
         }

         var18 = var2;
         var10001 = var14;
      }

      var18.pushAlpha(var10001);
      var2.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.K, var3, var15 + 5.0F * (1.0F - var14), 7.8F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      var2.popAlpha();
      var2.popClip();
   }

   private String N(float var1, long var2) {
      HandHandStudio var10000 = null;
      long var4 = var2 ^ 120456388746312L;
      long var6 = var2 ^ 63928831585098L;
      long var8 = var2 ^ 9903181584860L;
      long var10 = var2 ^ 128866178382237L;
      int var12 = (int)((var2 ^ 62534914052296L) >>> 32);
      int var13 = (int)((var2 ^ 62534914052296L) << 32 >>> 32);
      boolean var14 = false;
      if (this.R(var4, var1)) {
         return a(1985448360 + 17359, -1985448360 + -3637, (int)var2)
            + this.U(this.c(var6), var10).toLowerCase(Locale.ROOT)
            + a(1985448360 + 17365, -1985448360 + -18219, (int)var2);
      } else {
         int var15;
         label112: {
            boolean var10001;
            label93: {
               label92: {
                  if (this.N != null) {
                     var10000 = this;
                     var10001 = false;
                     if (var2 <= 1L) {
                        break label93;
                     }

                     if (false) {
                        break label92;
                     }

                     var15 = ((this.g) ? 1 : 0);
                     if (var2 <= 0L) {
                        break label112;
                     }

                     if (this.g) {
                        var15 = this.J;
                        break label112;
                     }
                  }

                  var10000 = this;
               }

               var10001 = false;
            }

            if (var2 > 0L) {
               if (!var10001) {
                  if (var10000.Y != null) {
                     return a(1985448360 + 17355, -1985448360 + -12483, (int)var2);
                  }

                  var10000 = this;
               }

               var10001 = false;
            }

            if (!var10001) {
               if (var10000.l[0] < 3) {
                  var15 = this.l[1];
                  if (var2 < 1L) {
                     return a(var15, -1985448360 + -3680, (int)var2);
                  }

                  if (var15 < 3) {
                     return a(1985448360 + 17351, -1985448360 + -3680, (int)var2);
                  }
               }

               var10000 = this;
            }

            var15 = ((var10000.i.switchedOn()) ? 1 : 0);
            if (var2 > 0L) {
               if (var15 == 0) {
                  return a(1985448360 + 17362, 1985448360 + 27168, (int)var2);
               }

               var15 = 1985448360 + 17366;
            }

            return a(var15, -1985448360 + -13173, (int)var2);
         }

         boolean var19 = false;
         if (var2 >= 0L) {
            if (true) {
               switch (var15) {
                  case 0:
                     return a(1985448360 + 17345, 1985448360 + 16703, (int)var2);
                  default:
                     var15 = ((c_bool(var8)) ? 1 : 0);
               }
            }

            var19 = false;
         }

         if (!var19) {
            if (var15 != 0) {
               return a(1985448360 + 17342, 1985448360 + 27058, (int)var2);
            }

            var15 = ((h(var12, var13)) ? 1 : 0);
         }

         return var15 != 0 ? a(1985448360 + 17349, 1985448360 + 8064, (int)var2) : a(1985448360 + 17367, -1985448360 + -12921, (int)var2);
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 129101307624825L;
      long var6 = var4 ^ 128088987861030L;
      long var8 = var4 ^ 122478540437771L;
      long var10 = var4 ^ 133180436543206L;
      long var12 = var4 ^ 66251604225196L;
      long var14 = (var4 ^ 56974222470632L) >>> 16;
      int var16 = (int)((var4 ^ 56974222470632L) << 48 >>> 48);
      int var17 = (int)((var4 ^ 107611469535359L) >>> 32);
      int var18 = (int)((var4 ^ 107611469535359L) << 32 >>> 32);
      if (!U) {
         return false;
      } else if (W(var10, this.r, var1, var2)) {
         if (var3 == 0) {
            this.n(var1, var2, var8);
         }

         return true;
      } else {
         class_1268 var19 = this.f(var1, var14, (short)var16) ? this.w(var6, var1, var2) : null;
         if (var19 != null && var3 <= 1) {
            if (!this.i.A.enabled()) {
               String var23;
               if (var19 == class_1268.field_5808) {
                  var23 = "Main hand";
               } else {
                  int var24 = 1114357140 - (char)-18505;
                  int var26 = -1114357140 - -27863;
                  int var28 = (int)var4;
                  var23 = "Off hand";
               }

               this.i.H.set(var23);
            }

            long var20 = System.currentTimeMillis();
            if (var3 == 0 && this.c == var19 && var20 - this.D < 320L) {
               this.c = null;
               this.V(var19, var12).reset();
               int var25 = 1114357140 - (char)-18507;
               int var27 = -1114357140 - -((char)-30877);
               int var29 = (int)var4;
               this.R = "Back where Minecraft holds it";
               this.T = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
               this.E.snap(0.0F).impulse(10.0F);
               dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.p, 1.0F, 0.7F);
               return true;
            } else {
               this.D = var20;
               this.c = var19;
               this.N = var19;
               this.J = var3;
               this.s = this.b = var1;
               this.a = this.w = var2;
               this.g = false;
               HandMovementModule.HandPlacement var22 = this.V(var19, var12);
               this.M = var3 == 0 ? var22.V.get() : (h(var17, var18) ? var22.Y.get() : var22.I.get());
               this.Q = var3 == 0 ? var22.t.get() : var22.r.get();
               this.A = this.S = false;
               dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.L, 1.05F, 0.8F);
               return true;
            }
         } else {
            return false;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      long var3 = 62113983525542L;
      long var5 = var3 ^ 19140954932310L;
      long var7 = var3 ^ 55879581552583L;
      long var9 = var3 ^ 124613429109619L;
      int var11 = (int)((var3 ^ 49252723234720L) >>> 32);
      int var12 = (int)((var3 ^ 49252723234720L) << 32 >>> 32);
      class_1268 var13 = this.N;
      if (var13 != null) {
         float var14 = var1 - this.s;
         float var15 = var2 - this.a;
         this.s = var1;
         this.a = var2;
         if (this.g || !(Math.hypot((double)(var1 - this.b), (double)(var2 - this.w)) < 2.0)) {
            this.g = true;
            HandMovementModule.HandPlacement var16 = this.V(var13, var9);
            int var17 = z(var5, var13);
            if (this.J == 0) {
               float[] var18 = dev.purxiy.features.hand.HandSmooth.shown(var13);
               float var19 = 0.72F + var18[2];
               double var20 = (double)var19 * Math.tan(Math.toRadians((double)dev.purxiy.features.hand.HandPipeline.fov()) / 2.0) / (double)(this.Z / 2.0F);
               this.M += (double)((float)var17 * var14) * var20;
               this.Q -= (double)var15 * var20;
               this.A = this.g(var16.V, this.M, 0.015, var7, this.A);
               this.S = this.g(var16.t, this.Q, 0.015, var7, this.S);
               String var10001 = var16.V.display();
               String var10002 = var16.t.display();
               this.R = "Sideways " + var10001 + "   Height " + var10002;
            } else if (h(var11, var12)) {
               this.M += (double)((float)var17 * var14) * 0.45;
               this.A = this.g(var16.Y, this.M, 2.5, var7, this.A);
               String var22 = var16.Y.display();
               int var24 = -166458900 + -16339;
               int var26 = 166458900 + 19727;
               int var29 = (int)var3;
               this.R = "Roll " + var22;
            } else {
               this.M += (double)((float)var17 * var14) * 0.45;
               this.Q += (double)var15 * 0.45;
               this.A = this.g(var16.I, this.M, 2.5, var7, this.A);
               this.S = this.g(var16.r, this.Q, 2.5, var7, this.S);
               String var23 = var16.I.display();
               String var25 = var16.r.display();
               int var27 = -166458900 + -16315;
               int var30 = -166458900 + -26374;
               int var33 = (int)var3;
               var30 = -166458900 + -16345;
               var33 = -166458900 + -26582;
               int var35 = (int)var3;
               this.R = "Turn " + var23 + "   Tilt " + var25;
            }

            this.T = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
         }
      }
   }

   private boolean g(NumberSetting var1, double var2, double var4, long var6, boolean var8) {
      long var9 = var6 ^ 52743158960499L;
      boolean var11 = false;
      boolean var12 = !c_bool(var9) && Math.abs(var2) < var4;
      var1.set(Double.valueOf(var12 ? 0.0 : var2));
      if (var12 && !var8) {
         dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.Y, 1.1F, 0.6F);
      }

      return var12;
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      if (this.N != null && this.g) {
         dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.V, 0.95F);
      }

      this.N = null;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      long var5 = 137983004370972L;
      long var7 = var5 ^ 136799489774915L;
      long var9 = var5 ^ 57541576145353L;
      long var11 = var5 ^ 117715206518424L;
      long var13 = (var5 ^ 65718606100621L) >>> 16;
      int var15 = (int)((var5 ^ 65718606100621L) << 48 >>> 48);
      int var16 = (int)((var5 ^ 116321287867674L) >>> 32);
      int var17 = (int)((var5 ^ 116321287867674L) << 32 >>> 32);
      if (U && var3 != 0.0 && this.f(var1, var13, (short)var15)) {
         class_1268 var18 = this.w(var7, var1, var2);
         if (var18 == null) {
            var18 = this.c(var11);
         }

         HandMovementModule.HandPlacement var19 = this.V(var18, var9);
         int var20 = var3 > 0.0 ? 1 : -1;
         NumberSetting var21 = h(var16, var17) ? var19.i : var19.f;
         double var22 = var21.get();
         var21.set(Double.valueOf(var22 + (h(var16, var17) ? -0.02 : 0.05) * (double)var20));
         if (var21.get() == var22) {
            dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.f, 1.0F, 0.6F);
            return true;
         } else {
            String var24;
            if (h(var16, var17)) {
               var24 = "Depth ";
            } else {
               int var25 = 1409919990 + (char)-23361;
               int var26 = 1409919990 + 28290;
               int var27 = (int)var5;
               var24 = "Size ";
            }

            this.R = var24 + var21.display();
            this.T = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
            this.E.snap(0.0F).impulse(12.0F);
            dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.m, 0.8F + 0.5F * (float)var21.normalized());
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 13951940845206L;
      long var4 = var2 ^ 41398657607782L;
      long var6 = var2 ^ 76534886633283L;
      long var8 = var2 ^ 29418086858770L;
      int var10 = (int)((var2 ^ 26413822688144L) >>> 32);
      int var11 = (int)((var2 ^ 26413822688144L) << 32 >>> 32);
      if (!U) {
         return false;
      } else {
         HandMovementModule.HandPlacement var12 = this.V(this.c(var8), var6);
         double var13 = h(var10, var11) ? 0.05 : 0.01;
         switch (var1) {
            case 32:
               dev.purxiy.features.hand.HandSmooth.hitOnce();
               return true;
            case 262:
               K(var12.V, var13 * (double)z(var4, this.c(var8)));
               break;
            case 263:
               K(var12.V, -var13 * (double)z(var4, this.c(var8)));
               break;
            case 264:
               K(var12.t, -var13);
               break;
            case 265:
               K(var12.t, var13);
               break;
            default:
               return false;
         }

         String var10001 = var12.V.display();
         String var10002 = var12.t.display();
         this.R = "Sideways " + var10001 + "   Height " + var10002;
         this.T = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
         return true;
      }
   }

   private static void K(NumberSetting var0, double var1) {
      var0.set(Double.valueOf(var0.get() + var1));
      dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.m, 0.8F + 0.5F * (float)var0.normalized(), 0.7F);
   }

   private void n(float var1, float var2, long var3) {
      boolean var22 = false;
      boolean var25 = false;
      long var5 = var3 ^ 24484492431341L;
      long var7 = var3 ^ 100974775168500L;
      long var9 = var3 ^ 91421175502247L;
      long var11 = var3 ^ 13741254367990L;
      HandHandStudio.Inner_m[] var14 = HandHandStudio.Inner_m.values();
      boolean var13 = false;
      int var15 = var14.length;
      int var16 = 0;

      while (var16 < var15) {
         HandHandStudio.Inner_m var17;
         label144: {
            var17 = var14[var16];
            boolean var10000 = W(var5, var17.s, var1, var2);
            if (var3 > 0L) {
               if (var10000) {
                  break label144;
               }

               var10000 = var13;
            }

            if (var3 >= 1L) {
               if (var10000) {
                  break label144;
               }

               var16++;
               var10000 = var13;
            }

            if (!var10000) {
               continue;
            }
            break;
         }

         float var18 = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
         HandHandStudio.Inner_m var20 = var17;
         if (!var13) {
            label118: {
               dev.purxiy.features.hand.HandMode var10001;
               label117: {
                  label155: {
                     label147: {
                        label114: {
                           label148: {
                              int var21 = var17.ordinal();
                              if (var3 >= 0L) {
                                 switch (var21) {
                                    case 0:
                                       var21 = ((dev.purxiy.features.hand.HandSmooth.demoSwing()) ? 1 : 0);
                                       break;
                                    case 1:
                                       break label148;
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    default:
                                       break label118;
                                    case 8:
                                       break label147;
                                    case 9:
                                       break label155;
                                 }
                              }

                              if (!var13) {
                                 var21 = var21 == 0 ? 1 : 0;
                              }

                              dev.purxiy.features.hand.HandSmooth.setDemoSwing((var21) != 0);
                              dev.purxiy.features.hand.HandScreen.play(
                                 dev.purxiy.features.hand.HandSmooth.demoSwing() ? dev.purxiy.features.hand.HandMode.E : dev.purxiy.features.hand.HandMode.F
                              );
                              var22 = var13;
                              if (var3 < 0L) {
                                 break label114;
                              }

                              if (!var13) {
                                 return;
                              }
                           }

                           var22 = dev.purxiy.features.hand.HandSmooth.demoWalk();
                        }

                        if (!var13) {
                           var22 = !var22;
                        }

                        dev.purxiy.features.hand.HandSmooth.setDemoWalk(var22);
                        dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandSmooth.demoWalk() ? dev.purxiy.features.hand.HandMode.E : dev.purxiy.features.hand.HandMode.F);
                        if (!var13) {
                           return;
                        }
                     }

                     HandHandStudio var23 = this;
                     if (!var13) {
                        label94: {
                           boolean var24 = this.R(var7, var18);
                           if (var3 > 1L) {
                              if (!var24) {
                                 break label94;
                              }

                              this.z = -10.0F;
                              var24 = var13;
                              this.V(this.c(var11), var9).reset();
                              dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.C);
                           }

                           if (!var24) {
                              return;
                           }
                        }

                        var23 = this;
                     }

                     var23.z = var18;
                     var25 = var13;
                     var10001 = dev.purxiy.features.hand.HandMode.V;
                     if (var3 <= 1L) {
                        break label117;
                     }

                     dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.V, 1.15F);
                     if (!var13) {
                        return;
                     }
                  }

                  this.e = true;
                  var25 = var13;
                  var10001 = dev.purxiy.features.hand.HandMode.L;
               }

               dev.purxiy.features.hand.HandScreen.play(var10001);
               if (!var25) {
                  return;
               }
            }

            var20 = var17;
         }

         HandHandStudio.Inner_w var19 = var20.shown();
         HandHandStudio.Inner_w var26 = var19;
         boolean var27 = var13;
         if (var3 >= 0L) {
            if (!var13) {
               if (var19 == null) {
                  return;
               }

               var26 = var19;
            }

            var27 = var13;
         }

         if (!var27) {
            if (var26 == this.O) {
               return;
            }

            this.O = var19;
            var26 = var19;
         }

         dev.purxiy.features.hand.HandSmooth.setPreview(var26.stack());
         dev.purxiy.features.hand.HandScreen.play(dev.purxiy.features.hand.HandMode.p, 1.1F, 0.7F);
         return;
      }
   }

   public void devDrag(float var1, float var2, int var3, boolean var4) {
      int var5 = this.l[0];
      if (var5 >= 3) {
         float var6 = 0.0F;
         float var7 = 0.0F;

         for (int var8 = 0; var8 < var5; var8++) {
            var6 += this.C[0][var8 * 2];
            var7 += this.C[0][var8 * 2 + 1];
         }

         var6 = Math.max(this.V + 4.0F, Math.min(var6 / (float)var5, this.W - 4.0F));
         var7 /= (float)var5;
         if (this.mouseDown(var6, var7, var3)) {
            for (int var11 = 1; var11 <= 10; var11++) {
               this.mouseDrag(var6 + var1 * (float)var11 / 10.0F, var7 + var2 * (float)var11 / 10.0F);
            }

            if (!var4) {
               this.mouseUp(var6 + var1, var7 + var2, var3);
            }
         }
      }
   }

   public void devScroll(int var1) {
      long var2 = 26141509730419L;
      long var4 = var2 ^ 69063533098627L;
      float var6 = z(var4, class_1268.field_5808) > 0 ? this.k - 60.0F : 60.0F;

      for (int var7 = 0; var7 < Math.abs(var1); var7++) {
         this.scroll(var6, this.Z - 120.0F, (double)Integer.signum(var1));
      }
   }

   public void devChip(String var1) {
      long var2 = 98285606769729L;
      long var4 = var2 ^ 74138028609587L;
      HandHandStudio.Inner_m var6 = HandHandStudio.Inner_m.valueOf(var1.toUpperCase(Locale.ROOT));
      if (var6.s[2] > 0.0F) {
         this.n(var6.s[0] + var6.s[2] / 2.0F, var6.s[1] + var6.s[3] / 2.0F, var4);
      }
   }

   private boolean f(float var1, long var2, short var4) {
      long var5 = var2 << 16 | (long)var4 << 48 >>> 48;
      boolean var7 = false;
      return var1 >= this.V && var1 <= this.W;
   }

   @Nullable
   private class_1268 w(long var1, float var3, float var4) {
      long var5 = var1 ^ 58083347410794L;
      long var7 = var1 ^ 105431894569798L;
      class_1268 var10 = null;
      float var11 = 10.0F;
      class_1268[] var12 = class_1268.values();
      boolean var9 = false;
      int var13 = var12.length;
      int var14 = 0;

      class_1268 var10000;
      while (true) {
         if (var14 < var13) {
            var10000 = var12[var14];
            if (var9) {
               break;
            }

            class_1268 var15 = var10000;
            boolean var18 = var9;
            int var16 = j(var7, var15);
            float var17 = y(this.C[var16], var5, this.l[var16], var3, var4);
            if (var1 >= 0L) {
               if (!var9) {
                  label27: {
                     float var19 = var17;
                     if (var1 >= 1L) {
                        if (!(var17 < var11)) {
                           break label27;
                        }

                        var19 = var17;
                     }

                     var11 = var19;
                     var10 = var15;
                  }

                  var14++;
               }

               var18 = var9;
            }

            if (!var18) {
               continue;
            }
         }

         var10000 = var10;
         break;
      }

      return var10000;
   }

   private static float y(float[] var0, long var1, int var3, float var4, float var5) {
      int var10000;
      label77: {
         boolean var6 = false;
         var10000 = var3;
         byte var10001 = 0;
         if (var1 > 1L) {
            if (false) {
               break label77;
            }

            var10001 = 3;
         }

         if (var3 < var10001) {
            return Float.MAX_VALUE;
         }

         var10000 = 1;
      }

      int var7 = var10000;
      float var8 = 0.0F;
      float var9 = Float.MAX_VALUE;
      int var10 = 0;

      while (true) {
         if (var10 < var3) {
            int var11 = (var10 + 1) % var3;
            float var12 = var0[var10 * 2];
            float var13 = var0[var10 * 2 + 1];
            float var14 = var0[var11 * 2];
            float var15 = var0[var11 * 2 + 1];
            if (false) {
               break;
            }

            float var16 = (var14 - var12) * (var5 - var13) - (var15 - var13) * (var4 - var12);
            float var20 = var16;
            float var24 = 0.0F;
            if (var1 >= 0L) {
               label59: {
                  label58:
                  if (var16 != 0.0F) {
                     label56: {
                        float var25;
                        var10000 = (var25 = var8 - 0.0F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
                        if (var1 >= 1L) {
                           if ((var10000) != 0) {
                              break label56;
                           }

                           var20 = var16;
                           if (var1 <= 1L) {
                              break label59;
                           }

                           var8 = Math.signum(var16);
                           var10000 = 0;
                        }

                        if ((var10000 == 0)) {
                           break label58;
                        }
                     }

                     float var26;
                     var10000 = (var26 = Math.signum(var16) - var8) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
                     if (var1 >= 1L) {
                        if (var10000 == 0) {
                           break label58;
                        }

                        var10000 = 0;
                     }

                     var7 = var10000;
                  }

                  var20 = var14;
               }

               var24 = var12;
            }

            float var17 = var20 - var24;
            float var18 = var15 - var13;
            float var19 = Math.clamp(((var4 - var12) * var17 + (var5 - var13) * var18) / Math.max(1.0E-6F, var17 * var17 + var18 * var18), 0.0F, 1.0F);
            var9 = Math.min(var9, (float)Math.hypot((double)(var4 - (var12 + var17 * var19)), (double)(var5 - (var13 + var18 * var19))));
            var10++;
            if (true) {
               continue;
            }
         }

         if (var1 > 0L && var7 != 0) {
            return 0.0F;
         }
         break;
      }

      return var9;
   }

   private HandMovementModule.HandPlacement V(class_1268 var1, long var2) {
      boolean var4 = false;
      if (var1 != class_1268.field_5808) {
         if (var2 <= 1L) {
            return this.i.p;
         }

         if (!this.i.A.enabled()) {
            return this.i.a;
         }
      }

      return this.i.p;
   }

   private class_1268 c(long var1) {
      boolean var3 = false;
      if (!this.i.A.enabled()) {
         if (!this.i.H.is("Main hand")) {
            return class_1268.field_5810;
         }
      }

      return class_1268.field_5808;
   }

   private String U(class_1268 var1, long var2) {
      int var10000 = ((this.i.A.enabled()) ? 1 : 0);
      if (var2 >= 1L) {
         if (var10000 == 0) {
            return var1 == class_1268.field_5808
               ? a(-2002880670 - -32131, -2002880670 - -30248, (int)var2)
               : a(-2002880670 - -32157, 2002880670 - 32154, (int)var2);
         }

         var10000 = -2002880670 - -32134;
      }

      return a(var10000, 2002880670 - 3432, (int)var2);
   }

   private static int z(long var0, class_1268 var2) {
      class_1306 var7;
      label24: {
         class_746 var4 = class_310.method_1551().field_1724;
         boolean var3 = false;
         class_746 var10000 = var4;
         if (!var3) {
            if (var4 == null) {
               var7 = class_1306.field_6183;
               break label24;
            }

            var10000 = var4;
         }

         var7 = var10000.method_6068();
      }

      class_1306 var5 = var7;
      class_1306 var6 = var2 == class_1268.field_5808 ? var5 : var5.method_5928();
      return var6 == class_1306.field_6183 ? 1 : -1;
   }

   private static int j(long var0, class_1268 var2) {
      return var2 == class_1268.field_5808 ? 0 : 1;
   }

   private static boolean h(int var0, int var1) {
      long var2 = (long)var0 << 32 | (long)var1 << 32 >>> 32;
      class_1041 var5 = class_310.method_1551().method_22683();
      boolean var4 = false;
      boolean var10000 = class_3675.method_15987(var5, a(1168, 5739967675364145175L ^ var2));
      if (!var4) {
         if (!var10000) {
            var10000 = class_3675.method_15987(var5, a(8854, 7484917228451388930L ^ var2));
            if (var4) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private static boolean c_bool(long var0) {
      class_1041 var3 = class_310.method_1551().method_22683();
      boolean var2 = false;
      short var10001 = 435;
      long var10002 = 501320739373036592L ^ var0;
      boolean var10000 = class_3675.method_15987(var3, 342);
      if (!var2) {
         if (!var10000) {
            var10001 = 12035;
            var10002 = 4175925139149920910L ^ var0;
            var10000 = class_3675.method_15987(var3, 346);
            if (var2) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private static boolean W(long var0, float[] var2, float var3, float var4) {
      boolean var5 = false;
      if (var2[2] > 0.0F) {
         float var10000 = var3;
         float[] var10001 = var2;
         byte var10002 = 0;
         boolean var10003 = false;
         if (var0 > 1L) {
            if (true) {
               if (!(var3 >= var2[0])) {
                  return false;
               }

               var10000 = var3;
               var10001 = var2;
               var10002 = 0;
            }

            var10003 = false;
         }

         label37: {
            label50: {
               if (!var10003) {
                  if (!(var10000 <= var10001[var10002] + var2[2])) {
                     return false;
                  }

                  var10000 = var4;
                  var10001 = var2;
                  var10002 = 0;
                  if (var0 < 0L) {
                     break label37;
                  }

                  if (false) {
                     break label50;
                  }

                  var10002 = 1;
               }

               if (!(var10000 >= var10001[var10002])) {
                  return false;
               }

               var10000 = var4;
               var10001 = var2;
            }

            var10002 = 1;
         }

         if (var10000 <= var10001[var10002] + var2[3]) {
            return true;
         }
      }

      return false;
   }

   private static float A(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }
   static {
      String[] var15 = new String[34];
      int var13 = 0;
      String var12 = "iJÃ!Ñ¼Ò¦Ø§Ý\tm\u008eá³r\u009e³¥C\bZ½\u008e\u0086¶A^\u00944õ[P\u0003£æ\u00873\u000br\u008cÊ\u000fb\u000f\u0007DÓà½4@\u0093\u0098»\u008cHã$\u0004Ð\u008b\u0092\u0085¡\u0017ßt\u0004\u0099\u001eÇ-ò\u0000k`*p}ôF\u001eÃ\u001dü¯\u0093ù»\u000e\u0097\u0017\u001fÔDo\u007fÐîà\u0099e²[ØáSðÛnr\u0081\t`~Æ§|XÍ\u009cû\u001eENÅ=ÇIc×Û¨>^\u00888Aý(EcÛ×6l\u0089\u0087Á#ËI\u008bC\u000e(3¨|µ¬\u009bä1\u0096/\u0001¦\t\u008dëÙØÐ~+L¯!\u0018Q2\f7¢÷\u001aP·\u008bý\u001câ\u00194¸Y¼§\\ÿ\u008eçü\u0084\u0084B¾\n\u0018hGÑ\u0081?®\u0014rtÂÞ\u0005ê$è+ö\u0007Þ>È¦øÛ#R\u001eD¯\u0092²\u008e¥vGD\u001fEXùå'\u001cÓä&\bFU\u0097\u0011QZÿÉ¨\"¢?ÿê\u009eÂ\u0081\u001d{÷\u0090Èn\u0088búú¬øy\u009f!y`¶d#Þ!\u0090gá(Às\u0012\u0088ËMb7¢\u0088\fyã¢!ÚÉ\u0018\tìs\u0001\u000e\u0095Jê\n7\nùý\u0080\u0014à¬áã\tm\u0007æÑX\u009fë\bì\u0013à\u0098\u009fÐö\u0016\u0001ü\u0010¼`ÙøÈ¸÷\u0087µ!\nA°í;ÖlÌÜz\u001fOè>:=\u0000Ïôx\u0095bïâ\u0093n.\u0011¿\r\u0087»Â\u0098\u000fÛFÃ#´Iâ2Ý<ü¶££\b£´ÅÇ¬¨ËCÿW®\u0004Í \u0094e\u009cò/ël!f\u0089?\u0096\t[\u007fÃäïA±\u008dëÍ\u0091Xê§\u001d\u0013qÊI\\{\u007fîä°Á¸V%\u0096x¨ e\u001e\u009e,\u0084M7\u0011\rî\u008c\t\u0018´\u009föFU\u0090éx\b\fZ\u0080\u0080øv¬\u009a#\u008eÂd÷.R^´|ÄÊÓ\u0012\u0083\u008e\u0085\u008dº0\u0099üìz\u0010^+ØWè½\u0006\u0000»«z\t(ÄIúg·\u0011\u0080\u00176j\u007f\u008b^ ¼éá\b~Á²\u007f\u009cÃyBû þ`ïÍ\u000f\u000brO»\u0089Dß¼\u009aÄ\fQ<xÍ\u0006\u0019\u0087\u00156\u0089Ì\u0012\\;|:\f =\u0007¢\u0092Ð÷ú\u0005Î\u0006d\u007fñ\u0013\u0002\u009b\tI\u0080ãxØ£Yãi\n;ð¢3?mñüÝ\u001b\bÝ\u0003º«¿\u0013D6\u0005>o\r\u009251\u009eX¿\u0011°óå P>\u001f¨Ë\u0084\u0087\r{Ð\u0089ã{IljäH\u0017û¶à\u0088\u0018Ö\u000eð\u0093\u000eãäÁô6\u0004N¨Mr\u001d×\u0005Èg\u009b\u008cL\u000e!5IRV¤QjÛÚõ(8\r";
      int var14 = "iJÃ!Ñ¼Ò¦Ø§Ý\tm\u008eá³r\u009e³¥C\bZ½\u008e\u0086¶A^\u00944õ[P\u0003£æ\u00873\u000br\u008cÊ\u000fb\u000f\u0007DÓà½4@\u0093\u0098»\u008cHã$\u0004Ð\u008b\u0092\u0085¡\u0017ßt\u0004\u0099\u001eÇ-ò\u0000k`*p}ôF\u001eÃ\u001dü¯\u0093ù»\u000e\u0097\u0017\u001fÔDo\u007fÐîà\u0099e²[ØáSðÛnr\u0081\t`~Æ§|XÍ\u009cû\u001eENÅ=ÇIc×Û¨>^\u00888Aý(EcÛ×6l\u0089\u0087Á#ËI\u008bC\u000e(3¨|µ¬\u009bä1\u0096/\u0001¦\t\u008dëÙØÐ~+L¯!\u0018Q2\f7¢÷\u001aP·\u008bý\u001câ\u00194¸Y¼§\\ÿ\u008eçü\u0084\u0084B¾\n\u0018hGÑ\u0081?®\u0014rtÂÞ\u0005ê$è+ö\u0007Þ>È¦øÛ#R\u001eD¯\u0092²\u008e¥vGD\u001fEXùå'\u001cÓä&\bFU\u0097\u0011QZÿÉ¨\"¢?ÿê\u009eÂ\u0081\u001d{÷\u0090Èn\u0088búú¬øy\u009f!y`¶d#Þ!\u0090gá(Às\u0012\u0088ËMb7¢\u0088\fyã¢!ÚÉ\u0018\tìs\u0001\u000e\u0095Jê\n7\nùý\u0080\u0014à¬áã\tm\u0007æÑX\u009fë\bì\u0013à\u0098\u009fÐö\u0016\u0001ü\u0010¼`ÙøÈ¸÷\u0087µ!\nA°í;ÖlÌÜz\u001fOè>:=\u0000Ïôx\u0095bïâ\u0093n.\u0011¿\r\u0087»Â\u0098\u000fÛFÃ#´Iâ2Ý<ü¶££\b£´ÅÇ¬¨ËCÿW®\u0004Í \u0094e\u009cò/ël!f\u0089?\u0096\t[\u007fÃäïA±\u008dëÍ\u0091Xê§\u001d\u0013qÊI\\{\u007fîä°Á¸V%\u0096x¨ e\u001e\u009e,\u0084M7\u0011\rî\u008c\t\u0018´\u009föFU\u0090éx\b\fZ\u0080\u0080øv¬\u009a#\u008eÂd÷.R^´|ÄÊÓ\u0012\u0083\u008e\u0085\u008dº0\u0099üìz\u0010^+ØWè½\u0006\u0000»«z\t(ÄIúg·\u0011\u0080\u00176j\u007f\u008b^ ¼éá\b~Á²\u007f\u009cÃyBû þ`ïÍ\u000f\u000brO»\u0089Dß¼\u009aÄ\fQ<xÍ\u0006\u0019\u0087\u00156\u0089Ì\u0012\\;|:\f =\u0007¢\u0092Ð÷ú\u0005Î\u0006d\u007fñ\u0013\u0002\u009b\tI\u0080ãxØ£Yãi\n;ð¢3?mñüÝ\u001b\bÝ\u0003º«¿\u0013D6\u0005>o\r\u009251\u009eX¿\u0011°óå P>\u001f¨Ë\u0084\u0087\r{Ð\u0089ã{IljäH\u0017û¶à\u0088\u0018Ö\u000eð\u0093\u000eãäÁô6\u0004N¨Mr\u001d×\u0005Èg\u009b\u008cL\u000e!5IRV¤QjÛÚõ(8\r"
         .length();
      char var11 = 11;
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var12.substring(++var19, var19 + var11);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var16 = 0;
               var36 = var23;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var23;
                  var10004 = var16;
               } else {
                  var36 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var16) {
                     break label65;
                  }

                  var47 = var23;
                  var10004 = var16;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var16 % 7) {
                     case 0 -> 21;
                     case 1 -> 18;
                     case 2 -> 99;
                     case 3 -> 3;
                     case 4 -> 70;
                     case 5 -> 67;
                     default -> 112;
                  });
                  var16++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var36;
                  } else {
                     if (_vf_len_1 <= var16) {
                        break;
                     }

                     var47 = var36;
                     var10004 = var16;
                  }
               }
            }

            String var54 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var15[var13++] = var54;
                  if ((var19 += var11) >= var14) {
                     ab = var15;
                     bb = new String[34];
                     long var2 = 63564004423380L;
                     long[] var8 = new long[23];
                     int var5 = 0;
                     String var6 = "Ñ²\u001fó\u0080G1#\u0017} \u008cØ\u0012L\u0088·e\u0006ð\u0083\fo +\\Þ\u0090\u008c¯\u008fh#¡Æ®\u0080çå¡GõmÄ\u000fz\u009bìÁ\u0010.{tr\u009c\u000fð\u001a\u0097àn¹DõÂ\u0083Þ\u0014DF1óð\u0001\u0011m½c\u0014:ý¥-/ýQ§\u001eØTq\nÖ\u0099\u0006UXÀ\u000e&\u0010vA\u0012À2mñ\u009e\u0018ð»\u0011ªe.\u000bag»º\u0018gYÝ4iÞ\u0012KVKÌ\u0093TV¯(\u007f\u009e\u0099Ò_^¨\u0016\u0083TOTj\u0091±d\u0014\u0087CúàÄ\u0017e\u0081Ìõ\u00001\u0097";
                     int var7 = "Ñ²\u001fó\u0080G1#\u0017} \u008cØ\u0012L\u0088·e\u0006ð\u0083\fo +\\Þ\u0090\u008c¯\u008fh#¡Æ®\u0080çå¡GõmÄ\u000fz\u009bìÁ\u0010.{tr\u009c\u000fð\u001a\u0097àn¹DõÂ\u0083Þ\u0014DF1óð\u0001\u0011m½c\u0014:ý¥-/ýQ§\u001eØTq\nÖ\u0099\u0006UXÀ\u000e&\u0010vA\u0012À2mñ\u009e\u0018ð»\u0011ªe.\u000bag»º\u0018gYÝ4iÞ\u0012KVKÌ\u0093TV¯(\u007f\u009e\u0099Ò_^¨\u0016\u0083TOTj\u0091±d\u0014\u0087CúàÄ\u0017e\u0081Ìõ\u00001\u0097"
                        .length();
                     int var4 = 0;

                     label44:
                     while (true) {
                        int var30 = var4;
                        var4 += 8;
                        byte[] var9 = var6.substring(var30, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var8;
                        var30 = var5++;
                        long var42 = ((long)var9[0] & 255L) << 56
                           | ((long)var9[1] & 255L) << 48
                           | ((long)var9[2] & 255L) << 40
                           | ((long)var9[3] & 255L) << 32
                           | ((long)var9[4] & 255L) << 24
                           | ((long)var9[5] & 255L) << 16
                           | ((long)var9[6] & 255L) << 8
                           | (long)var9[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var58 = var42 ^ var2;
                           switch (var55) {
                              case 0:
                                 var21[var30] = var58;
                                 if (var4 >= var7) {
                                    cb = var8;
                                    db = new Integer[23];
                                    long var44 = 63564004423572L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    B = var0;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "Ó\u0001b7\u009d\u0010°\u009c\u0096e\u0017Æ\u009d_õ½";
                                 var7 = "Ó\u0001b7\u009d\u0010°\u009c\u0096e\u0017Æ\u009d_õ½".length();
                                 var4 = 0;
                           }

                           int var32 = var4;
                           var4 += 8;
                           var9 = var6.substring(var32, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var8;
                           var30 = var5++;
                           var42 = ((long)var9[0] & 255L) << 56
                              | ((long)var9[1] & 255L) << 48
                              | ((long)var9[2] & 255L) << 40
                              | ((long)var9[3] & 255L) << 32
                              | ((long)var9[4] & 255L) << 24
                              | ((long)var9[5] & 255L) << 16
                              | ((long)var9[6] & 255L) << 8
                              | (long)var9[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var11 = var12.charAt(var19);
                  break;
               default:
                  var15[var13++] = var54;
                  if ((var19 += var11) < var14) {
                     var11 = var12.charAt(var19);
                     continue label70;
                  }

                  var12 = "ÅsÕ\u009a\u008c\u000b\"ûª\u0017üzw~l¼K";
                  var14 = "ÅsÕ\u009a\u008c\u000b\"ûª\u0017üzw~l¼K".length();
                  var11 = 5;
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -18249) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 177;
            case 1 -> 152;
            case 2 -> 230;
            case 3 -> 248;
            case 4 -> 205;
            case 5 -> 87;
            case 6 -> 114;
            case 7 -> 102;
            case 8 -> 197;
            case 9 -> 6;
            case 10 -> 75;
            case 11 -> 12;
            case 12 -> 155;
            case 13 -> 97;
            case 14 -> 236;
            case 15 -> 167;
            case 16 -> 201;
            case 17 -> 48;
            case 18 -> 79;
            case 19 -> 175;
            case 20 -> 192;
            case 21 -> 15;
            case 22 -> 60;
            case 23 -> 103;
            case 24 -> 41;
            case 25 -> 228;
            case 26 -> 21;
            case 27 -> 226;
            case 28 -> 246;
            case 29 -> 83;
            case 30 -> 223;
            case 31 -> 10;
            case 32 -> 85;
            case 33 -> 148;
            case 34 -> 84;
            case 35 -> 3;
            case 36 -> 173;
            case 37 -> 165;
            case 38 -> 7;
            case 39 -> 221;
            case 40 -> 224;
            case 41 -> 24;
            case 42 -> 74;
            case 43 -> 38;
            case 44 -> 86;
            case 45 -> 81;
            case 46 -> 113;
            case 47 -> 158;
            case 48 -> 153;
            case 49 -> 162;
            case 50 -> 115;
            case 51 -> 125;
            case 52 -> 52;
            case 53 -> 143;
            case 54 -> 34;
            case 55 -> 117;
            case 56 -> 56;
            case 57 -> 217;
            case 58 -> 14;
            case 59 -> 233;
            case 60 -> 42;
            case 61 -> 212;
            case 62 -> 249;
            case 63 -> 58;
            case 64 -> 37;
            case 65 -> 61;
            case 66 -> 4;
            case 67 -> 170;
            case 68 -> 111;
            case 69 -> 72;
            case 70 -> 127;
            case 71 -> 250;
            case 72 -> 88;
            case 73 -> 235;
            case 74 -> 95;
            case 75 -> 255;
            case 76 -> 176;
            case 77 -> 64;
            case 78 -> 39;
            case 79 -> 65;
            case 80 -> 13;
            case 81 -> 191;
            case 82 -> 123;
            case 83 -> 131;
            case 84 -> 43;
            case 85 -> 35;
            case 86 -> 139;
            case 87 -> 46;
            case 88 -> 146;
            case 89 -> 30;
            case 90 -> 186;
            case 91 -> 53;
            case 92 -> 11;
            case 93 -> 112;
            case 94 -> 98;
            case 95 -> 166;
            case 96 -> 147;
            case 97 -> 73;
            case 98 -> 49;
            case 99 -> 241;
            case 100 -> 141;
            case 101 -> 251;
            case 102 -> 222;
            case 103 -> 27;
            case 104 -> 25;
            case 105 -> 136;
            case 106 -> 128;
            case 107 -> 66;
            case 108 -> 194;
            case 109 -> 135;
            case 110 -> 17;
            case 111 -> 247;
            case 112 -> 252;
            case 113 -> 110;
            case 114 -> 5;
            case 115 -> 91;
            case 116 -> 189;
            case 117 -> 171;
            case 118 -> 82;
            case 119 -> 70;
            case 120 -> 164;
            case 121 -> 51;
            case 122 -> 76;
            case 123 -> 22;
            case 124 -> 89;
            case 125 -> 254;
            case 126 -> 132;
            case 127 -> 16;
            case 128 -> 44;
            case 129 -> 92;
            case 130 -> 174;
            case 131 -> 229;
            case 132 -> 178;
            case 133 -> 202;
            case 134 -> 122;
            case 135 -> 149;
            case 136 -> 169;
            case 137 -> 106;
            case 138 -> 172;
            case 139 -> 144;
            case 140 -> 209;
            case 141 -> 134;
            case 142 -> 133;
            case 143 -> 124;
            case 144 -> 200;
            case 145 -> 232;
            case 146 -> 159;
            case 147 -> 242;
            case 148 -> 45;
            case 149 -> 140;
            case 150 -> 206;
            case 151 -> 18;
            case 152 -> 47;
            case 153 -> 67;
            case 154 -> 59;
            case 155 -> 29;
            case 156 -> 210;
            case 157 -> 137;
            case 158 -> 90;
            case 159 -> 129;
            case 160 -> 239;
            case 161 -> 105;
            case 162 -> 193;
            case 163 -> 218;
            case 164 -> 211;
            case 165 -> 96;
            case 166 -> 36;
            case 167 -> 215;
            case 168 -> 227;
            case 169 -> 126;
            case 170 -> 104;
            case 171 -> 234;
            case 172 -> 244;
            case 173 -> 93;
            case 174 -> 26;
            case 175 -> 28;
            case 176 -> 207;
            case 177 -> 157;
            case 178 -> 145;
            case 179 -> 19;
            case 180 -> 195;
            case 181 -> 54;
            case 182 -> 2;
            case 183 -> 138;
            case 184 -> 199;
            case 185 -> 203;
            case 186 -> 32;
            case 187 -> 240;
            case 188 -> 163;
            case 189 -> 243;
            case 190 -> 101;
            case 191 -> 78;
            case 192 -> 180;
            case 193 -> 69;
            case 194 -> 120;
            case 195 -> 187;
            case 196 -> 119;
            case 197 -> 57;
            case 198 -> 77;
            case 199 -> 31;
            case 200 -> 208;
            case 201 -> 71;
            case 202 -> 184;
            case 203 -> 160;
            case 204 -> 99;
            case 205 -> 196;
            case 206 -> 198;
            case 207 -> 63;
            case 208 -> 188;
            case 209 -> 0;
            case 210 -> 213;
            case 211 -> 219;
            case 212 -> 179;
            case 213 -> 151;
            case 214 -> 237;
            case 215 -> 108;
            case 216 -> 150;
            case 217 -> 9;
            case 218 -> 182;
            case 219 -> 156;
            case 220 -> 225;
            case 221 -> 214;
            case 222 -> 8;
            case 223 -> 121;
            case 224 -> 94;
            case 225 -> 1;
            case 226 -> 253;
            case 227 -> 190;
            case 228 -> 130;
            case 229 -> 161;
            case 230 -> 204;
            case 231 -> 50;
            case 232 -> 238;
            case 233 -> 33;
            case 234 -> 100;
            case 235 -> 80;
            case 236 -> 183;
            case 237 -> 107;
            case 238 -> 231;
            case 239 -> 109;
            case 240 -> 181;
            case 241 -> 245;
            case 242 -> 220;
            case 243 -> 62;
            case 244 -> 168;
            case 245 -> 55;
            case 246 -> 23;
            case 247 -> 40;
            case 248 -> 142;
            case 249 -> 68;
            case 250 -> 154;
            case 251 -> 116;
            case 252 -> 20;
            case 253 -> 118;
            case 254 -> 185;
            default -> 216;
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

         bb[var3] = new String(var4).intern();
      }

      return bb[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6547;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static enum Inner_m {
      u("\u0006c\u00a9J\u001a8\u000f\u00fb\u00f6\u00d3\u00c2\u00fe\u0015U\u0083j\u00cb##]\u00ee9\u0096.4WN\u009e\u0099", "\u00ec\u00ef\u00e3\u0017\u00a6\u00ef\u0091\u00f6\u001b\u000e"),
      D("\u00cb,\u00ab\u00a5\u00be\u0098S", "\u007fm\u00e8]\u00e6\u00ff\u0099\u00f4\u001a\u001d\u00c2\u00f4<\u00ec\u00d6k!\u00f8f\u00bd\u0010\u00fa\u00dfl\u00084\u000c\u00cb\u009cV\u00bc\u00bf\u00dc\u0087|D.\u001b\u00ce@Z\u00f7\u0000$\u00ea\u00cfT\u001fKi(o\u00a3{"),
      G(null, "\u00e0I3\u0000\u00e5\u00a5\u00f7&\u0019\u0011\u008f\u008cL\u0012\u001a\u0015'\u00d0\u00a6\u00feDU\u0081\u00fb\u00b8\u00ca\u000b\u00931\u0016\u00b3\u0088\u00d4\u00c6\u00d1\u0002\u00cd\u0017\u0007\u00df]\u00b78\u00e0ch&i\u0000h\u00e6%"),
      n(null, "ul\u00a5\u00a4:\u001b\u00bd\u0089\u00e9"),
      P(null, "T\u00a2\u008e8\u0090/\u00bc\u00c9h|"),
      U(null, "\u009b\u00d0\u0007\u00f4h\u0011.\u00a1n\u00a7\u00c9\u0095Q\u00f3\u009b\u0097\u00ee\u00b9v\u00da\u008c\u00f9hs]m\u009b'\u00fd\u00afe\u0003\u00fd\u00e8\n"),
      F(null, "=\u00d6*\u00f9!\u00f4a\u0095\u0005"),
      K(null, "\u00f9ab\r\u00d3\t\u009a\u001f%"),
      y("\u00b7\u0080\u00b3\u00f4\u00bcF\u00be", "P\\\u00a6>\u0081\n\u0013\u00c2\u00c9\u00cb=\u0018\u00cbHT\u00efKF%\u0098\u00a7#~\u00ea\u0084\u0087`\u00bb\\\u0099"),
      r;

      @Nullable
      final String b;
      final String W;
      final float[] s = new float[4];
      final AssetHelper_O T = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      private static final long[] a;
      private static final Integer[] c;

      private Inner_m() {
         this(null, "");
      }

      private Inner_m(@Nullable String var3, String var4) {
         this.b = var3;
         this.W = var4;
      }

      @Nullable
      HandHandStudio.Inner_w shown() {
         return switch (this) {
            case G -> HandHandStudio.Inner_w.m;
            case n -> HandHandStudio.Inner_w.r;
            case P -> HandHandStudio.Inner_w.i;
            case U -> HandHandStudio.Inner_w.T;
            case F -> HandHandStudio.Inner_w.M;
            case K -> HandHandStudio.Inner_w.q;
            default -> null;
         };
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var13 = 79407195800467L;
         long var10001 = var13 ^ 125544107481296L;
         int var15 = (int)((var13 ^ 125544107481296L) >>> 32);
         int var16 = (int)((var13 ^ 125544107481296L) << 32 >>> 48);
         int var17 = (int)(var10001 << 48 >>> 48);
         String[] var6 = new String[24];
         int var10 = 0;
         String var9 = "x65b\u0004t\u0018\u0015C\u0005c 4tc\tX\u0016\u0015B\n\u000f\u007fQ\u0015\u0007`>8mf0H\u0005C\u0000\u0014TC\nB\u0018\u000fGS\r S\u0014\f\u0005c 2h`\u0004g67m\u0004g\u0016\u0017M\u0004t85c\u0004X\u0016\u0015B\u0004@\u001b\u001a_\u0003q/>\u0004x27b\u0007@\u001e\u0018MF\u0010h\u0005b2(cs\u0005c\u0000\u0012H@\u0005r;4el\u0005S\u001f\u001eEL\u0003Q\u000f\u001e\u0003R\u0018\u0003";
         int var11 = "x65b\u0004t\u0018\u0015C\u0005c 4tc\tX\u0016\u0015B\n\u000f\u007fQ\u0015\u0007`>8mf0H\u0005C\u0000\u0014TC\nB\u0018\u000fGS\r S\u0014\f\u0005c 2h`\u0004g67m\u0004g\u0016\u0017M\u0004t85c\u0004X\u0016\u0015B\u0004@\u001b\u001a_\u0003q/>\u0004x27b\u0007@\u001e\u0018MF\u0010h\u0005b2(cs\u0005c\u0000\u0012H@\u0005r;4el\u0005S\u001f\u001eEL\u0003Q\u000f\u001e\u0003R\u0018\u0003"
            .length();
         char var8 = 4;
         int var20 = -1;

         label70:
         while (true) {
            String var10000 = var9.substring(++var20, var20 + var8);
            byte var23 = -1;

            while (true) {
               char[] var37;
               label65: {
                  char[] var25 = var10000.toCharArray();
                  int var10003 = var25.length;
                  int var12 = 0;
                  var37 = var25;
                  int var28 = var10003;
                  char[] var47;
                  int var10004;
                  if (var10003 <= 1) {
                     var47 = var25;
                     var10004 = var12;
                  } else {
                     var37 = var25;
                     var28 = var10003;
                     if (var10003 <= var12) {
                        break label65;
                     }

                     var47 = var25;
                     var10004 = var12;
                  }

                  while (true) {
                     var47[var10004] = (char)(var47[var10004] ^ switch (var12 % 7) {
                        case 0 -> 48;
                        case 1 -> 119;
                        case 2 -> 123;
                        case 3 -> 38;
                        case 4 -> 39;
                        case 5 -> 104;
                        default -> 13;
                     });
                     var12++;
                     if (var28 == 0) {
                        var10004 = var28;
                        var47 = var37;
                     } else {
                        if (var28 <= var12) {
                           break;
                        }

                        var47 = var37;
                        var10004 = var12;
                     }
                  }
               }

               String var54 = new String(var37).intern();
               switch (var23) {
                  case 0:
                     var6[var10++] = var54;
                     if ((var20 += var8) >= var11) {
                        long[] var4 = new long[5];
                        int var1 = 0;
                        String var2 = "ÆÔ\u001dR\u0012\u009e¬n3ûî¤tË-Û¢G\u0092@Ýì\u0081×";
                        int var3 = "ÆÔ\u001dR\u0012\u009e¬n3ûî¤tË-Û¢G\u0092@Ýì\u0081×".length();
                        int var0 = 0;

                        label44:
                        while (true) {
                           int var32 = var0;
                           var0 += 8;
                           byte[] var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           long[] var22 = var4;
                           int var33 = var1++;
                           long var43 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           byte var55 = -1;

                           while (true) {
                              long var58 = var43 ^ var13;
                              switch (var55) {
                                 case 0:
                                    var22[var33] = var58;
                                    if (var0 >= var3) {
                                       a = var4;
                                       c = new Integer[5];










                                       break _vf_static;
                                    }
                                    break;
                                 default:
                                    var22[var33] = var58;
                                    if (var0 < var3) {
                                       continue label44;
                                    }

                                    var2 = "n\u0013t,¸\u0088Ý\no\u00ad\u009d\b±&n7";
                                    var3 = "n\u0013t,¸\u0088Ý\no\u00ad\u009d\b±&n7".length();
                                    var0 = 0;
                              }

                              int var34 = var0;
                              var0 += 8;
                              var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                              var22 = var4;
                              var33 = var1++;
                              var43 = ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L;
                              var55 = 0;
                           }
                        }
                     }

                     var8 = var9.charAt(var20);
                     break;
                  default:
                     var6[var10++] = var54;
                     if ((var20 += var8) < var11) {
                        var8 = var9.charAt(var20);
                        continue label70;
                     }

                     var9 = "V\u0018\u0014RW\u001ad^\u0003\b\u0005b\u0012\bCS";
                     var11 = "V\u0018\u0014RW\u001ad^\u0003\b\u0005b\u0012\bCS".length();
                     var8 = '\n';
                     var20 = -1;
               }

               var10000 = var9.substring(++var20, var20 + var8);
               var23 = 0;
            }
         }
      
         }
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 17301;
         if (c[var3] == null) {
            c[var3] = (int)(a[var3] ^ var1);
         }

         return c[var3];
      }
   }

   private static enum Inner_w {
      m("\u00e0I3\u0000\u00e5\u00a5\u00f7&\u0019\u0011\u008f\u008cL\u0012\u001a\u0015'\u00d0\u00a6\u00feDU\u0081\u00fb\u00b8\u00ca\u000b\u00931\u0016\u00b3\u0088\u00d4\u00c6\u00d1\u0002\u00cd\u0017\u0007\u00df]\u00b78\u00e0ch&i\u0000h\u00e6%", "P\\\u00a6>\u0081\n\u0013\u00c2\u00c9\u00cb=\u0018\u00cbHT\u00efKF%\u0098\u00a7#~\u00ea\u0084\u0087`\u00bb\\\u0099", null),
      r("\u00f3\u00c3;\u009c\u00adK\u009c", "\u0006c\u00a9J\u001a8\u000f\u00fb\u00f6\u00d3\u00c2\u00fe\u0015U\u0083j\u00cb##]\u00ee9\u0096.4WN\u009e\u0099", class_1802.field_8802),
      i("|X\u00a0\"\u0097\u00ff\u00a2\u00b3\u00ca\u00c4\u00de", "\u001b:P\u00ab:\u00f6\u00dc\u008e\u00f6R\u0095iB\u00d6\u001c\u009f\u0088\u00da\u009e\u0093\u000e>^\u00cc\"^\u0012B\u0019%\u00c1\u00f4\\\u0013\u00c7\u009e\u00ef\u007f\u00e1_w\u00c8L\u00ae\u00c4_\u00b9\u00cd\u0097\u00e9\u0096\u00e7A\u00f8Ih}U\u00b2\u0082y\u00eddgf\u00a1\u00dd", class_1802.field_8377),
      T("\u00fd,Y>F\u008c\u0084m\u0087\u0001\u00ec\u00a4\u00d0\u001e;\u0003\u00dc\u000e\u00c1\u00f8\u00b2\u008d\u001d\u00b8E\u0085`\u00c4\\\u00f0Q\u00dez\u00bf\u00c6\u00b6\u00b1k\u00a0\u00f2\u0086\u00b7\u00b9\u00ba\u00a8@\u00b9\u0014\u00de\u0011\u00dfC\u0097#\u00df\u0082:\u00f9\u000f\" \u00caO\u0083\u001b8|\u0085\u00a7\u009fT\u00a3\u00ee\u00e8\u008b\u00d2(\u00ff\u00b5", "\u00d6\u000f\u009f\u00ac\u00d5\u00ba\u00cb\u001b\u0085t\u001c\u0092\u0007\u001fj\u00c2\u008d\u00e3\u00df&\u00c2N\u00ca\u0082P\u00b6\u0098\u001eg\u0093", class_1802.field_8556),
      M("\u000bV\u00cc\u0091\u00f4\u00cd\u00d5cU'\u001c\u0003\u001b\u0089\u00f05\u007f\u00d0\u00a2exSG\u00f4\u0012\u0017\u0019\u008f\u00dc\u00baA\u00a1y\u00bc\u009a\u008b\u00d0\u00e2\u001e=\u00b4\u00e0\u00dd|\u00eba\u00bc\u00b9\u00dc\u00edk\u00fc\"?#\u00c6q1\u00bd\"\u00d6$\u0091=\u00d2\u0010\u0011\u00ce\u0088=w%\u00c1\u008bJ:\u0093\u00b73\u00b9\u00ca^", "O\u00af\u00ed\u0085\u00f0\u0002.\u0081", class_1802.field_27064),
      q;

      final String Y;
      final String A;
      @Nullable
      final class_1792 W;
      private static final long a;

      private Inner_w() {
         this("", "", null);
      }

      private Inner_w(String var3, String var4, @Nullable class_1792 var5) {
         this.Y = var3;
         this.A = var4;
         this.W = var5;
      }

      @Nullable
      class_1799 stack() {
         return this.W == null ? null : (this.W == class_1802.field_8162 ? class_1799.field_8037 : new class_1799(this.W));
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var7 = 59068310434903L;
         String[] var0 = new String[18];
         int var4 = 0;
         String var3 = "Gql\u001a\u0013\t\u0002\u0005UT@29\u0003uww\u0004_}c\u0015\u0003v`j\u0004_ya\u0015\t\u007fya\u0015_\u0016\u0015vz\u0007gql\u001a\u0013\t\u0002\u0007GQL:3)\"\u0005DO@#6\u0005Ut`\u0012\u0019\u0003V@J\u0004\u007fya\u0015\u0005Do`\u0003\u0016\u0004_YA5\u0004_]C5";
         int var5 = "Gql\u001a\u0013\t\u0002\u0005UT@29\u0003uww\u0004_}c\u0015\u0003v`j\u0004_ya\u0015\t\u007fya\u0015_\u0016\u0015vz\u0007gql\u001a\u0013\t\u0002\u0007GQL:3)\"\u0005DO@#6\u0005Ut`\u0012\u0019\u0003V@J\u0004\u007fya\u0015\u0005Do`\u0003\u0016\u0004_YA5\u0004_]C5"
            .length();
         char var2 = 7;
         int var12 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var12, var12 + var2);
            int var10001 = -1;

            while (true) {
               char[] var25;
               label48: {
                  char[] var15 = var10000.toCharArray();
                  int var10003 = var15.length;
                  int var6 = 0;
                  var25 = var15;
                  int _vf_len_2 = var10003;
                  char[] var34;
                  int var10004;
                  if (var10003 <= 1) {
                     var34 = var15;
                     var10004 = var6;
                  } else {
                     var25 = var15;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var34 = var15;
                     var10004 = var6;
                  }

                  while (true) {
                     var34[var10004] = (char)(var34[var10004] ^ switch (var6 % 7) {
                        case 0 -> 23;
                        case 1 -> 24;
                        case 2 -> 15;
                        case 3 -> 113;
                        case 4 -> 114;
                        case 5 -> 113;
                        default -> 103;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var34 = var25;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var34 = var25;
                        var10004 = var6;
                     }
                  }
               }

               String var41 = new String(var25).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var41;
                     if ((var12 += var2) >= var5) {
                        long var31 = -2973210451268520879L ^ var7;
                        byte var22 = -1;
                        a = var31;






                        break _vf_static;
                     }

                     var2 = var3.charAt(var12);
                     break;
                  default:
                     var0[var4++] = var41;
                     if ((var12 += var2) < var5) {
                        var2 = var3.charAt(var12);
                        continue label53;
                     }

                     var3 = "V`j\u0005do`\u0003\u0016";
                     var5 = "V`j\u0005do`\u0003\u0016".length();
                     var2 = 3;
                     var12 = -1;
               }

               var10000 = var3.substring(++var12, var12 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }
}
