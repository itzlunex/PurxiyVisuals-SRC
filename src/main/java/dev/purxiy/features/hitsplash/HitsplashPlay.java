package dev.purxiy.features.hitsplash;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.setting.Setting;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.class_310;
import net.minecraft.class_746;
import javax.annotation.Nullable;

public final class HitsplashPlay implements ScreenListener_T {
   private static final float g = 34.0F;
   private static final float f = 24.0F;
   private static final long t;
   private static final float M = 0.9F;
   private static final float d = 0.25F;
   private static final float z = 0.55F;
   private static final Map<FeatureModule, HitsplashPlay> m;
   @Nullable
   private static HitsplashPlay B;
   private static final List<HitsplashPlay.Inner_x> U;
   private static double I;
   private static long Z;
   private final FeatureModule u;
   private final HitsplashSounds i;
   private boolean s;
   private boolean l;
   private boolean A;
   private boolean D;
   private double p;
   private int X;
   private double q;
   private List<HitsplashSounds.j> Q;
   private double y;
   private float C;
   private int e;
   private final double[] Y;
   private boolean R;
   private final HitsplashPlay.Inner_g a;
   private final HitsplashPlay.Inner_g o;
   private HitsplashPlay.Inner_g c;
   private HitsplashPlay.Inner_g H;
   private final List<HitsplashPlay.Inner_g> E;
   private final float[] O;
   private final float[] b;
   private boolean h;
   private final AssetHelper_O F;
   private final AssetHelper_O N;
   private final AssetHelper_O w;
   private final AssetHelper_O T;
   private float L;
   private float n;
   private float W;
   private boolean v;
   private float J;
   private float j;
   private long k;
   private boolean G;
   private final Object S;
   public static int x;
   private static final String[] r;
   private static final String[] K;
   private static final long[] P;
   private static final Integer[] V;

   private HitsplashPlay(long var1, FeatureModule var3, HitsplashSounds var4) {
      super();
      long var7 = var1 ^ 22447900291890L;
      long var9 = var1 ^ 4229950366561L;
      long var11 = var1 ^ 128188538848375L;
      long var13 = var1 ^ 2419945499888L;
      this.p = -1.0;
      this.q = -1.0;
      this.Q = List.of();
      this.y = -1.0;
      this.C = 1.0F;
      short var10001 = 32516;
      long var10002 = 4105769340627138990L ^ var1;
      this.Y = new double[16];
      this.E = new ArrayList<>();
      this.O = new float[4];
      this.b = new float[4];
      this.F = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.N = new AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.w = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.T = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.S = new Object();
      this.u = var3;
      this.i = var4;
      this.a = new HitsplashPlay.Inner_g("Play", "play", () -> this.V(2L));
      this.o = new HitsplashPlay.Inner_g("Loop", "repeat", () -> {
         long var3x;
         String var6;
         label40: {
            var3x = var13 ^ 18389963047793L;
            boolean var5x = false;
            this.R = !this.R;
            int var10000 = ((this.R) ? 1 : 0);
            if (var13 > 0L) {
               if (this.R) {
                  var6 = a(1958447940 - (char)-4651, -1958447940 - -((char)-28771), (int)var13);
                  break label40;
               }

               var10000 = 1958447940 - (char)-4654;
            }

            var6 = a(var10000, -1958447940 - -((char)-25322), (int)var13);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var6);
         HitsplashPlay var7x = this;
         boolean var10001x = false;
         if (var13 > 1L) {
            if (true) {
               if (!this.R) {
                  return;
               }

               var7x = this;
            }

            var10001x = false;
         }

         if (!var10001x) {
            if (!(var7x.y < 0.0)) {
               return;
            }

            var7x = this;
         }

         var7x.V(var3x);
      });
      boolean var15 = false;
      Iterator var16 = var4.a.iterator();

      while (true) {
         if (var16.hasNext()) {
            HitsplashSounds.x var17 = (HitsplashSounds.x)var16.next();
            this.E.add(new HitsplashPlay.Inner_g(var17.label(), var17.icon(), () -> {
               long var4x = var11 ^ 25409035003236L;
               this.B(var17, var4x);
            }));
            if (var15) {
               break;
            }

            if (!var15) {
               continue;
            }
         }

         this.c = new HitsplashPlay.Inner_g("", "rotate-ccw", () -> {
            int var10000 = -940165110 - -((char)-9514);
            dev.purxiy.features.hitsplash.HitsplashHelper_C.resetView();
            int var10001x = -940034040 + -((char)-2875);
            int var10002x = (int)var9;
            dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
         });
         this.H = new HitsplashPlay.Inner_g("Done", "check", () -> {
            int var10000 = -1806144600 + -26876;
            this.A = true;
            dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000, 1806144600 + 7061, (int)var7));
         });
         break;
      }
   }

   @Nullable
   public static HitsplashPlay of(FeatureModule var0) {
      long var1 = 95207692727627L;
      long var3 = var1 ^ 95414308264018L;
      HitsplashPlay var5 = m.get(var0);
      if (var5 == null) {
         HitsplashSounds var6 = dev.purxiy.features.hitsplash.HitsplashSounds.of(var0);
         if (var6 == null) {
            return null;
         }

         var5 = new HitsplashPlay(var3, var0, var6);
         m.put(var0, var5);
      }

      return var5;
   }

   static boolean showing(FeatureModule var0) {
      HitsplashPlay var1 = B;
      return var1 != null && var1.u == var0 && var1.l;
   }

   static void later(float var0, Consumer<class_746> var1) {
      U.add(new HitsplashPlay.Inner_x(I + (double)var0, var1));
   }

   @Override
   public String title() {
      return "Live preview";
   }

   @Override
   public String subtitle() {
      return "Step out of yourself and watch it play on you";
   }

   @Override
   public String icon() {
      return "scan-eye";
   }

   @Override
   public String action() {
      return "Preview";
   }

   @Override
   public boolean available() {
      class_310 var1 = class_310.method_1551();
      return var1.field_1687 != null
         && var1.field_1724 != null
         && var1.field_1724.method_5805()
         && !var1.field_1724.method_7325()
         && (B == null || B == this || !B.l);
   }

   @Override
   public ScreenListener_T.q dock() {
      return ScreenListener_T.q.RIGHT;
   }

   @Override
   public boolean keepsWorldRunning() {
      return true;
   }

   @Override
   public void setOpen(boolean var1) {
      long var2 = 12147428020248L;
      long var4 = var2 ^ 20293980449219L;
      long var6 = var2 ^ 11948561293476L;
      class_310 var8 = class_310.method_1551();
      if (var1 != this.s) {
         this.s = var1;
         this.v = false;
         if (var1) {
            if (B != null && B != this) {
               B.w(var4, true);
            }

            B = this;
            if (!this.l) {
               this.l = true;
            }

            dev.purxiy.features.hitsplash.HitsplashHelper_C.open();
            this.D = false;
            this.p = -1.0;
            this.X = this.x(var6);
            this.q = -1.0;
            this.G = false;
            this.F.snap(0.0F);
            this.w.snap(0.0F);
            this.M();
         } else {
            this.M();
            U.clear();
            this.R = false;
            dev.purxiy.features.hitsplash.HitsplashHelper_C.close(ModuleBridge.currentOwner() == null);
            if (var8.field_1724 != null) {
               this.i.closed(var8.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.A;
      this.A = false;
      return var1;
   }

   private void w(long var1, boolean var3) {
      HitsplashPlay var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.s) {
               var10000 = var3;
               var10001 = false;
               if (var1 <= 1L) {
                  break label61;
               }

               if (false) {
                  break label60;
               }

               if (!var3) {
                  return;
               }
            }

            var10000 = var3;
         }

         var10001 = false;
      }

      label65: {
         if (!var10001) {
            label48: {
               label47: {
                  if (var10000) {
                     var6 = this;
                     var10001 = false;
                     if (var1 <= 0L) {
                        break label48;
                     }

                     if (false) {
                        break label47;
                     }

                     if (this.s) {
                        this.s = false;
                        this.M();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.i.closed(var5.field_1724);
                        }

                        dev.purxiy.features.hitsplash.HitsplashHelper_C.reset();
                     }
                  }

                  var6 = this;
               }

               var10001 = false;
            }

            if (var10001) {
               break label65;
            }

            var10000 = var6.l;
         }

         if (var10000) {
            this.l = false;
         }

         var6 = B;
      }

      if (var6 == this) {
         B = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 24001738417774L;
      long var3 = var1 ^ 13937492402101L;
      HitsplashPlay var5 = B;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.s && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.s && dev.purxiy.features.hitsplash.HitsplashHelper_C.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.hitsplash.HitsplashHelper_C.hurry();
            }

            if (!var5.s && !dev.purxiy.features.hitsplash.HitsplashHelper_C.active()) {
               var5.w(var3, false);
            }
         } else {
            var5.w(var3, true);
         }
      }
   }

   private void V(long var1) {
      boolean var3 = false;
      class_310 var4 = class_310.method_1551();
      if (true) {
         if (var4.field_1724 != null && this.i.note() == null) {
            this.Q = this.i.timeline();
            this.C = Math.max(0.5F, this.i.length());
            this.y = I;
            this.e = 0;
            int var5 = -879872910 + -((char)-27036);
            int var6 = 879872910 + 31583;
            int var7 = (int)var1;
            dev.purxiy.loader.fabric.FabricListener_W.play("SELECT", 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play("DENY");
      }
   }

   private void B(HitsplashSounds.x var1, long var2) {
      boolean var4 = false;
      class_310 var5 = class_310.method_1551();
      if (true) {
         if (var5.field_1724 != null && this.i.note() == null) {
            var1.action().accept(var5.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(a(596892780 + (char)-19410, -597023850 - -((char)-6437), (int)var2));
      }
   }

   private int x(long var1) {
      int var4 = 1;
      Iterator var5 = this.u.settings().iterator();
      boolean var3 = false;

      int var10000;
      while (true) {
         if (var5.hasNext()) {
            Setting var6 = (Setting)var5.next();
            if (var1 >= 1L) {
               try {
                  short var9 = 20434;
                  long var10 = 1302160912657192143L ^ var1;
                  var10000 = var4 * 31;
                  if (var3) {
                     break;
                  }

                  var4 = var10000 + var6.save().hashCode();
               } catch (RuntimeException var8) {
                  short var10001 = 15142;
                  long var10002 = 9033662013595869245L ^ var1;
                  var4 *= 31;
               }
            }

            if (!var3) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   private void M() {
      this.y = -1.0;
      this.e = 0;
      this.Q = List.of();
   }
   private void L(long var1) {
      HitsplashPlay var23 = null;
      HitsplashPlay var27 = null;
      double var29 = 0.0;
      double var36 = 0.0;
      HitsplashPlay var30 = null;
      byte var37 = 0;
      long var3 = var1 ^ 120282626061716L;
      long var5 = var1 ^ 139011018360752L;
      long var8 = System.nanoTime();
      byte var7 = 0;
      float var10 = Z == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - Z) / 1.0E9F);
      Z = var8;
      I += (double)var10;
      class_746 var11 = class_310.method_1551().field_1724;
      if (var11 != null) {
         label313: {
            double var10000 = this.y;
            if (var7 == 0) {
               double var10001 = 0.0;
               if (var1 > 1L) {
                  if (!(this.y >= 0.0)) {
                     break label313;
                  }

                  var10000 = I;
                  var10001 = this.y;
               }

               var10000 -= var10001;
            }

            double var12 = var10000;

            double var31;
            label314: {
               while (true) {
                  if (this.e < this.Q.size()) {
                     var10000 = (double)this.Q.get(this.e).at();
                     if (var7 != 0) {
                        break;
                     }

                     var31 = var12;
                     if (var7 != 0) {
                        break label314;
                     }

                     if (var10000 <= var12) {
                        Object var18 = this;
                        if (var7 == 0) {
                           if (this.e < this.Y.length) {
                              this.Y[this.e] = I;
                           }

                           var18 = this.Q.get(this.e++);
                        }

                        ((HitsplashSounds.j)var18).action().accept(var11);
                        if (var7 == 0) {
                           continue;
                        }
                     }
                  }

                  if (var1 <= 0L) {
                     break label313;
                  }

                  var10000 = var12;
                  break;
               }

               var31 = (double)(this.C + (this.R ? 0.9F : 0.0F));
            }

            double var38;
            int var19 = (var38 = var10000 - var31) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
            byte var32 = var7;
            if (var1 > 0L) {
               if (var7 == 0) {
                  if (var19 < 0) {
                     break label313;
                  }

                  var19 = ((this.R) ? 1 : 0);
               }

               var32 = var7;
            }

            label276:
            if (var32 == 0) {
               if (var19 != 0) {
                  var19 = ((this.s) ? 1 : 0);
                  if (var7 != 0) {
                     break label276;
                  }

                  if (this.s) {
                     this.V(var3);
                     if (var7 == 0) {
                        break label313;
                     }
                  }
               }

               double var39;
               var19 = (var39 = var12 - ((double)this.C + 1.2)) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
            }

            if (var19 >= 0) {
               this.M();
            }
         }

         Iterator var14 = U.iterator();

         int var21;
         label265:
         while (true) {
            Object var20;
            if (var14.hasNext()) {
               var20 = var14.next();
            } else {
               var20 = this;
               if (var1 > 1L) {
                  var21 = this.x(var5);
                  break;
               }
            }

            do {
               HitsplashPlay.Inner_x var13 = (HitsplashPlay.Inner_x)var20;
               var21 = var7;
               if (var1 > 1L) {
                  if (var7 == 0) {
                     double var40;
                     var21 = (var40 = var13.m - I) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label265;
                     }

                     if (var21 <= 0) {
                        var14.remove();
                        var13.c.accept(var11);
                        if (var7 == 0) {
                           continue label265;
                        }
                     } else if (var7 == 0) {
                        continue label265;
                     }
                  } else {
                     var13.c.accept(var11);
                     if (var7 == 0) {
                        continue label265;
                     }
                  }
               } else {
                  if (var7 != 0) {
                     break label265;
                  }

                  if (var7 <= 0) {
                     var14.remove();
                     var13.c.accept(var11);
                     if (var7 == 0) {
                        continue label265;
                     }
                  } else if (var7 == 0) {
                     continue label265;
                  }
               }

               var20 = this;
            } while (var1 <= 1L);

            var21 = this.x(var5);
            break;
         }

         int var35;
         label226: {
            label225: {
               label320: {
                  label321: {
                     int var15 = var21;
                     var21 = var15;
                     var35 = var7;
                     if (var1 > 1L) {
                        if (var7 != 0) {
                           break label321;
                        }

                        var35 = this.X;
                     }

                     if (var15 != var35) {
                        this.X = var15;
                        this.q = I;
                     }

                     var23 = this;
                     if (var7 != 0) {
                        break label320;
                     }

                     double var41;
                     var21 = (var41 = this.q - 0.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                  }

                  if (var21 >= 0) {
                     double var42;
                     var21 = (var42 = I - this.q - 0.55F) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label225;
                     }

                     if (var21 >= 0) {
                        label209: {
                           label323: {
                              this.q = -1.0;
                              double var25 = this.y;
                              double var34 = 0.0;
                              if (var7 == 0) {
                                 if (!(this.y >= 0.0)) {
                                    break label323;
                                 }

                                 var25 = I - this.y;
                                 var34 = (double)this.C;
                              }

                              double var43;
                              var21 = (var43 = var25 - var34) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                              if (var7 != 0) {
                                 break label209;
                              }

                              if (var21 < 0) {
                                 var21 = 1;
                                 break label209;
                              }
                           }

                           var21 = 0;
                        }

                        int var16 = var21;
                        var23 = this;
                        if (var7 != 0) {
                           break label320;
                        }

                        label198:
                        if (this.s) {
                           var23 = this;
                           if (var7 != 0) {
                              break label320;
                           }

                           var21 = ((this.D) ? 1 : 0);
                           if (var1 > 0L) {
                              if (!this.D) {
                                 break label198;
                              }

                              var21 = var16;
                           }

                           var35 = var7;
                           if (var1 < 0L) {
                              break label226;
                           }

                           if (var7 != 0) {
                              break label225;
                           }

                           if (var21 == 0) {
                              var23 = this;
                              if (var7 != 0) {
                                 break label320;
                              }

                              if (this.i.note() == null) {
                                 this.V(var3);
                              }
                           }
                        }
                     }
                  }

                  var23 = this;
               }

               var21 = ((var23.s) ? 1 : 0);
            }

            var35 = var7;
         }

         if (var1 >= 0L) {
            if (var35 == 0) {
               if (var21 == 0) {
                  return;
               }

               var21 = ((dev.purxiy.features.hitsplash.HitsplashHelper_C.settled()) ? 1 : 0);
            }

            var35 = var7;
         }

         label326: {
            if (var35 == 0) {
               if (var21 == 0) {
                  return;
               }

               var27 = this;
               if (var7 != 0) {
                  break label326;
               }

               double var44;
               var21 = (var44 = this.p - 0.0) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
            }

            if (var21 < 0) {
               this.p = I;
            }

            var27 = this;
         }

         label160: {
            label328: {
               label158: {
                  label329: {
                     var21 = ((var27.D) ? 1 : 0);
                     if (var7 == 0) {
                        if (var27.D) {
                           return;
                        }

                        var29 = I;
                        var36 = this.p;
                        if (var1 <= 1L) {
                           break label158;
                        }

                        var29 = I - this.p;
                        if (var7 != 0) {
                           break label329;
                        }

                        double var45;
                        var21 = (var45 = var29 - 0.25) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                     }

                     if (var21 < 0) {
                        return;
                     }

                     var30 = this;
                     var37 = var7;
                     if (var1 <= 1L) {
                        break label160;
                     }

                     if (var7 != 0) {
                        break label328;
                     }

                     this.D = true;
                     var29 = this.y;
                  }

                  var36 = 0.0;
               }

               if (!(var29 < var36)) {
                  return;
               }

               var30 = this;
            }

            var37 = var7;
         }

         if (var37 == 0) {
            if (var30.i.note() != null) {
               return;
            }

            var30 = this;
         }

         var30.V(var3);
      }
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3) {
      long var4 = 5821624030603L;
      long var6 = var4 ^ 113688548108878L;
      long var8 = var4 ^ 68406817359548L;
      long var10 = var4 ^ 84982109415063L;
      long var12 = var4 ^ 135191669121671L;
      long var14 = var4 ^ 127173707766884L;
      this.L(var12);
      GfxAlphaDepth var16 = var1.canvas;
      this.L = var3;
      this.n = var16.width();
      this.W = var16.height();
      float var17 = 16.0F;
      float var18 = Math.max(var17 + 200.0F, var3 - 16.0F);
      float var19 = (var17 + var18) / 2.0F;
      float var20 = 110.0F;
      dev.purxiy.features.hitsplash.HitsplashHelper_C.frame(var19 / this.n * 2.0F - 1.0F, 1.0F - (this.W - var20) / this.W);
      float var21 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Z((dev.purxiy.features.hitsplash.HitsplashHelper_C.progress() - 0.62F) / 0.38F, var6));
      float var22 = this.F.target(this.s ? var21 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.v) {
         var1.claim(this.S, dev.purxiy.ui.canvas.UiCanvas.e.MOVE);
      }

      if (var22 <= 0.01F) {
         this.O[2] = 0.0F;
      } else {
         var16.pushAlpha(var22);
         float var23 = (1.0F - var22) * 18.0F;
         this.B(var1, var16, var17, var14, var18, var23);
         this.Q(var1, var16, var23, var8);
         this.s(var10, var1, var16, var17, var22);
         var16.popAlpha();
      }
   }

   private void B(dev.purxiy.ui.canvas.UiCanvas var1, GfxAlphaDepth var2, float var3, long var4, float var6, float var7) {
      boolean var35 = false;
      int var54 = 0;
      byte var55 = 0;
      boolean var56 = false;
      GfxAlphaDepth var57 = null;
      float var67 = 0.0F;
      float var69 = 0.0F;
      long var10001 = var4 ^ 134511767499173L;
      int var8 = (int)((var4 ^ 134511767499173L) >>> 48);
      int var9 = (int)((var4 ^ 134511767499173L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      long var11 = var4 ^ 22882548413994L;
      long var13 = var4 ^ 76869977191091L;
      int var15 = (int)((var4 ^ 49638744643124L) >>> 32);
      int var16 = (int)((var4 ^ 49638744643124L) << 32 >>> 32);
      long var17 = var4 ^ 17911045387661L;
      int var10000 = -1669831800 + -3613;
      int var64 = -1669831800 + -16821;
      String var20 = "Live preview";
      float var21 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var20, 9.5F);
      List var22 = this.B();
      this.h = false;
      boolean var19 = false;
      float var23 = this.s(var2, var22, var17);
      float var86;
      var10000 = (var86 = 32.0F + var21 + var23 + 10.0F - (var6 - var3)) == 0.0F ? 0 : (var86 < 0.0F ? -1 : 1);
      if (!var19) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var24;
      var24 = var10000;
      var10000 = var24;
      label263:
      if (!var19) {
         if (var24 != 0) {
            float var87;
            var10000 = (var87 = 26.0F + var23 + 10.0F - (var6 - var3)) == 0.0F ? 0 : (var87 < 0.0F ? -1 : 1);
            if (var19) {
               break label263;
            }

            if (var10000 > 0) {
               this.h = true;
               var23 = this.s(var2, var22, var17);
            }
         }

         var10000 = var24;
      }

      float var25;
      float var27;
      float var28;
      label255: {
         var25 = var10000 != 0 ? 26.0F : 32.0F + var21;
         float var26 = var25 + var23 + 10.0F;
         var27 = Math.max(var3, (var3 + var6) / 2.0F - var26 / 2.0F);
         var28 = this.W - 22.0F - 34.0F + var7;
         this.O[0] = var27;
         this.O[1] = var28 - 24.0F - 8.0F;
         this.O[2] = var26;
         this.O[3] = 66.0F;
         short var10010 = 18063;
         long var10011 = 348694009899721929L ^ var4;
         var2.shadow(var27, var28, var26, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, 1879048192);
         short var10006 = 20775;
         long var10007 = 3282956916638331752L ^ var4;
         var2.roundRect(var27, var28, var26, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-300872416));
         short var10008 = 32286;
         long var10009 = 7478478967127350365L ^ var4;
         short var83 = 15379;
         long var85 = 8790715282376023636L ^ var4;
         var2.roundRectOutlineGradient(var27, var28, var26, 34.0F, 17.0F, 1.0F, 90.0F, 788529151, 184549375);
         float var29 = var28 + 17.0F;
         float var30 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var1.time * 3.2F));
         GfxAlphaDepth var51 = var2;
         if (!var19) {
            var2.glowCircle(var27 + 12.0F + 6.0F, var29, 3.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F * var30));
            var2.circle(var27 + 12.0F + 6.0F, var29, 3.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, var30));
            if (var24 != 0) {
               break label255;
            }

            var51 = var2;
         }

         var51.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var20, var27 + 12.0F + 14.0F + 6.0F, var29, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      float var31;
      label249: {
         label267: {
            var31 = var27 + var25;
            double var52 = this.y;
            double var65 = 0.0;
            if (!var19) {
               if (!(this.y >= 0.0)) {
                  break label267;
               }

               var52 = I - this.y;
               var65 = (double)this.C;
            }

            double var88;
            var10000 = (var88 = var52 - var65) == 0.0 ? 0 : (var88 < 0.0 ? -1 : 1);
            if (var19) {
               break label249;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label249;
            }
         }

         var10000 = 0;
      }

      int var32 = var10000;
      float var33 = this.T.target(var32 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));

      for (HitsplashPlay.Inner_g _f_var35 : (List<Inner_g>)var22) {
         Object var63 = null;
         float var36 = this.z(_f_var35, var15, var16) ? 14.0F : 5.0F;
         if (!var19) {
            if (this.z(_f_var35, var15, var16)) {
               float var66 = var31 + var36 / 2.0F - 0.5F;
               float var68 = var28 + 9.0F;
               short var10005 = 19368;
               long var72 = 721402364882168300L ^ var4;
               var2.rect(var66, var68, 1.0F, 16.0F, 486539263);
            }

            var31 += var36;
         }

         float var37;
         float var38;
         float var39;
         label234: {
            var37 = this.y((short)var8, (char)var9, var2, var10, _f_var35);
            var38 = 24.0F;
            var39 = var28 + (34.0F - var38) / 2.0F;
            _f_var35.l[0] = var31;
            _f_var35.l[1] = var39;
            _f_var35.l[2] = var37;
            _f_var35.l[3] = var38;
            if (_f_var35 == this.c) {
               var54 = ((dev.purxiy.features.hitsplash.HitsplashHelper_C.moved()) ? 1 : 0);
               if (var19) {
                  break label234;
               }

               if (var54 == 0) {
                  var54 = 0;
                  break label234;
               }
            }

            var54 = 1;
         }

         byte var40;
         label227: {
            label269: {
               var40 = (byte)(var54);
               var55 = var40;
               if (!var19) {
                  if (var40 == 0) {
                     break label269;
                  }

                  var55 = ((this.v) ? (byte)1 : (byte)0);
               }

               if (!var19) {
                  if (var55 != 0) {
                     break label269;
                  }

                  var55 = ((var1.masked()) ? (byte)1 : (byte)0);
               }

               if (!var19) {
                  if (var55 != 0) {
                     break label269;
                  }

                  var55 = ((K(var13, _f_var35.l, var1.mouseX, var1.mouseY)) ? (byte)1 : (byte)0);
               }

               if (var19) {
                  break label227;
               }

               if (var55 != 0) {
                  var55 = 1;
                  break label227;
               }
            }

            var55 = 0;
         }

         byte var41 = var55;
         if (var41 != 0) {
            var1.claim(_f_var35, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float var42;
         label203: {
            var42 = _f_var35.H.target(var41 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            float var43 = _f_var35.M.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
            var2.push();
            var2.scaleAround(1.0F - 0.05F * var43, var31 + var37 / 2.0F, var39 + var38 / 2.0F);
            if (_f_var35 == this.o) {
               var56 = this.R;
               if (var19) {
                  break label203;
               }

               if (this.R) {
                  var56 = ((1) != 0);
                  break label203;
               }
            }

            var56 = ((0) != 0);
         }

         byte var44;
         float var70;
         float var73;
         int var75;
         int var79;
         float var10003;
         float var10004;
         label196: {
            label270: {
               label271: {
                  var44 = ((var56) ? (byte)1 : (byte)0);
                  if (!var19) {
                     if (_f_var35 != this.a) {
                        break label271;
                     }

                     var2.glow(
                        var31, var39, var37, var38, var38 / 2.0F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var42 + 0.15F * var33)
                     );
                     var57 = var2;
                     var67 = var31;
                     var69 = var39;
                     var10003 = var37;
                     var10004 = var38;
                     var70 = var38 / 2.0F;
                     var73 = 0.0F;
                     var75 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.88F + 0.12F * var42);
                     var79 = dev.purxiy.ui.theme.ThemePalette.PURPLE;
                     if (var19) {
                        break label196;
                     }

                     var2.roundRectGradient(
                        var31, var39, var37, var38, var70, 0.0F, var75, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.88F + 0.12F * var42)
                     );
                  }

                  if (!(var33 > 0.01F)) {
                     break label270;
                  }

                  double var58 = this.y;
                  if (!var19) {
                     if (!(this.y >= 0.0)) {
                        break label270;
                     }

                     var58 = (I - this.y) / (double)this.C;
                  }

                  float var45 = Z((float)var58, var11);
                  var2.pushClip(var31, var39, var37, var38, var38 / 2.0F);
                  var2.rect(var31, var39, var37 * var45, var38, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.13F * var33));
                  var2.popClip();
                  if (!var19) {
                     break label270;
                  }
               }

               if (var44 != 0) {
                  var2.roundRectGradient(
                     var31,
                     var39,
                     var37,
                     var38,
                     var38 / 2.0F,
                     0.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.7F + 0.2F * var42),
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.7F + 0.2F * var42)
                  );
                  if (!var19) {
                     break label270;
                  }
               }

               var70 = var38 / 2.0F;
               short var74 = 2983;
               long var76 = 7199380109486942699L ^ var4;
               short var77 = 31448;
               long var80 = 6924405782934001813L ^ var4;
               var2.roundRect(var31, var39, var37, var38, var70, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 654311423, var42));
            }

            var57 = var2;
            var67 = var31;
            var69 = var39;
            var10003 = var37;
            var10004 = var38;
            var70 = var38 / 2.0F;
            var73 = 1.0F;
            short var78 = 18293;
            long var81 = 2473344665132115248L ^ var4;
            var75 = 452984831;
            short var82 = 10690;
            long var84 = 7040416335659715465L ^ var4;
            var79 = 1124073471;
         }

         label280: {
            var57.roundRectOutline(var67, var69, var10003, var10004, var70, var73, dev.purxiy.gfx.GfxHelper_L.lerp(var75, var79, var42));
            label171:
            if (_f_var35 != this.a) {
               var10000 = var44;
               if (!var19) {
                  if (var44 != 0) {
                     break label171;
                  }

                  var10000 = var40;
               }

               if (!var19) {
                  if (var10000 != 0) {
                     var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var42);
                     break label280;
                  }

                  var10000 = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var10000 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var10000, 0.6F);
               break label280;
            }

            var10000 = dev.purxiy.ui.theme.ThemePalette.TEXT;
         }

         label274: {
            int var48;
            label157: {
               var48 = var10000;
               if (!var19) {
                  if (!_f_var35.y.isEmpty()) {
                     HitsplashPlay var61 = this;
                     if (!var19) {
                        if (!this.h) {
                           break label157;
                        }

                        var61 = this;
                     }

                     if (!var61.E.contains(_f_var35)) {
                        break label157;
                     }
                  }

                  var2.icon(_f_var35.f, var31 + var37 / 2.0F, var39 + var38 / 2.0F, 12.0F, var48);
               }

               if (!var19) {
                  break label274;
               }
            }

            label144: {
               HitsplashPlay.Inner_g var62 = _f_var35;
               if (!var19) {
                  if (_f_var35 == this.a && var33 > 0.5F) {
                     var63 = a(-1669831800 + -3611, 1669831800 + 16670, (int)var4);
                     break label144;
                  }

                  var62 = _f_var35;
               }

               var63 = var62.f;
            }

            String var46 = (String)var63;
            int var47 = _f_var35 == this.H ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var42) : var48;
            var2.icon(var46, var31 + 11.0F + 5.5F, var39 + var38 / 2.0F, 11.0F, var47);
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               _f_var35.y,
               var31 + 11.0F + 11.0F + 5.0F,
               var39 + var38 / 2.0F,
               9.0F,
               var48,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         var2.pop();
         var31 += var37;
         if (var19) {
            break;
         }
      }
   }

   private List<HitsplashPlay.Inner_g> B() {
      ArrayList var1 = new ArrayList();
      var1.add(this.a);
      var1.add(this.o);
      var1.addAll(this.E);
      var1.add(this.c);
      var1.add(this.H);
      return var1;
   }

   private boolean z(HitsplashPlay.Inner_g var1, int var2, int var3) {
      boolean var6 = false;
      return var1 == this.a || var1 == this.c || !this.E.isEmpty() && var1 == this.E.getFirst();
   }

   private float s(GfxAlphaDepth var1, List var2, long var3) {
      long var10001 = var3 ^ 116669756326952L;
      int var5 = (int)((var3 ^ 116669756326952L) >>> 48);
      int var6 = (int)((var3 ^ 116669756326952L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      int var8 = (int)((var3 ^ 67548406260665L) >>> 32);
      int var9 = (int)((var3 ^ 67548406260665L) << 32 >>> 32);
      float var11 = 0.0F;
      boolean var10 = false;
      Iterator var12 = var2.iterator();

      float var10000;
      while (true) {
         if (var12.hasNext()) {
            HitsplashPlay.Inner_g var13 = (HitsplashPlay.Inner_g)var12.next();
            var10000 = var11;
            if (var10) {
               break;
            }

            float var14 = this.y((short)var5, (char)var6, var1, var7, var13);
            short var10002 = ((this.z(var13, var8, var9)) ? (short)1 : (short)0);
            if (!var10) {
               if (var10002 != 0) {
                  var10002 = 7851;
                  long var10003 = 8901100656495102308L ^ var3;
                  var10002 = 14;
               } else {
                  var10002 = 5;
               }
            }

            var11 += var14 + (float)var10002;
            if (!var10) {
               continue;
            }
         }

         var10000 = var11;
         break;
      }

      return var10000;
   }

   private float y(short var1, char var2, GfxAlphaDepth var3, int var4, HitsplashPlay.Inner_g var5) {
      boolean var8 = false;
      return !var5.y.isEmpty() && (!this.h || !this.E.contains(var5)) ? 27.0F + var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var5.y, 9.0F) + 12.0F : 28.0F;
   }

   private void Q(dev.purxiy.ui.canvas.UiCanvas var1, GfxAlphaDepth var2, float var3, long var4) {
      float var41 = 0.0F;
      float var47 = 0.0F;
      float var49 = 0.0F;
      long var6 = var4 ^ 98204855758066L;
      long var8 = var4 ^ 138078043634505L;
      float var11 = this.O[0] + this.O[2] / 2.0F;
      float var12 = this.W - 22.0F - 34.0F - 8.0F - 24.0F + var3;
      String var13 = this.i.note();
      boolean var10 = false;
      if (var13 != null) {
         float var36 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 8.5F);
         float var37 = var36 + 40.0F;
         float var38 = var11 - var37 / 2.0F;
         this.S(var2, var38, var12, var37, var8);
         int var50 = 1205450790 + 6021;
         int var52 = -1205450790 - -9964;
         int var55 = (int)var4;
         var2.icon("info", var38 + 16.0F, var12 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var38 + 28.0F, var12 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var40;
         label133: {
            HitsplashPlay var10000 = this;
            if (!var10) {
               if (this.y >= 0.0) {
                  var40 = this.Q;
                  break label133;
               }

               var10000 = this;
            }

            var40 = var10000.i.timeline();
         }

         List var14 = var40;
         int var15 = var14.size();
         if (var15 != 0) {
            float var43 = 0.0F;
            float var16 = 18.0F;
            float[] var17 = new float[var15];
            float var18 = 0.0F;
            int var19 = 0;

            while (true) {
               if (var19 < var15) {
                  var17[var19] = 12.0F + var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((HitsplashSounds.j)var14.get(var19)).label(), 8.5F);
                  var41 = var18;
                  if (var10) {
                     break;
                  }

                  var18 += var17[var19] + (var19 > 0 ? var16 : 0.0F);
                  var19++;
                  if (!var10) {
                     continue;
                  }
               }

               var41 = var18 + 28.0F;
               break;
            }

            label117: {
               float var39 = var41;
               HitsplashPlay var42 = this;
               if (!var10) {
                  if (this.N.value() <= 0.0F) {
                     var43 = this.N.snap(var39).value();
                     break label117;
                  }

                  var42 = this;
               }

               var43 = var42.N.target(var39).update(var1.dt);
            }

            float var20 = var43;
            float var21 = var11 - var20 / 2.0F;
            this.b[0] = var21;
            this.b[1] = var12;
            this.b[2] = var20;
            this.b[3] = 24.0F;
            this.S(var2, var21, var12, var20, var8);
            float var22 = var12 + 12.0F;
            double var44 = this.y;
            if (!var10) {
               var44 = this.y >= 0.0 ? I - this.y : -1.0;
            }

            double var23 = var44;
            float var25 = var11 - var18 / 2.0F;
            int var26 = 0;

            while (var26 < var15) {
               HitsplashSounds.j var27 = (HitsplashSounds.j)var14.get(var26);
               double var59;
               int var45 = (var59 = var23 - (double)var27.at()) == 0.0 ? 0 : (var59 < 0.0 ? -1 : 1);
               if (!var10) {
                  var45 = var45 >= 0 ? 1 : 0;
               }

               int var28;
               label107: {
                  label106: {
                     var28 = var45;
                     int var46 = var28;
                     if (!var10) {
                        if (var28 == 0) {
                           break label106;
                        }

                        var46 = var26;
                     }

                     if (var46 < this.Y.length) {
                        var47 = (float)(I - this.Y[var26]);
                        break label107;
                     }
                  }

                  var47 = 99.0F;
               }

               float var29 = var47;
               float var30 = var28 != 0 ? (float)Math.exp((double)(-var29 / 0.18F)) : 0.0F;
               float var31 = var25 + 3.5F;
               int var48 = var26;
               if (!var10) {
                  label95: {
                     if (var26 > 0) {
                        HitsplashSounds.j var32 = (HitsplashSounds.j)var14.get(var26 - 1);
                        var49 = var25 - var16;
                        if (var10) {
                           break label95;
                        }

                        float var33 = var49 + 3.0F;
                        float var34 = var25 - 3.0F;
                        float var10002 = var22 - 0.5F;
                        float var10003 = var34 - var33;
                        short var10005 = 20937;
                        long var10006 = 676139393935124812L ^ var4;
                        var2.rect(var33, var10002, var10003, 1.0F, 587202559);
                        if (var23 >= (double)var32.at()) {
                           float var35 = Z((float)((var23 - (double)var32.at()) / (double)Math.max(0.05F, var27.at() - var32.at())), var6);
                           var2.rect(var33, var22 - 0.75F, (var34 - var33) * var35, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.85F));
                        }
                     }

                     var49 = var30;
                  }

                  float var60;
                  var48 = (var60 = var49 - 0.01F) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1);
               }

               if (var48 > 0) {
                  var2.glowCircle(var31, var22, 3.5F + 3.0F * var30, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F * var30));
               }

               float var53 = 3.0F + 1.2F * var30;
               int var10004 = var28;
               if (!var10) {
                  if (var28 != 0) {
                     var10004 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, -1, 0.5F * var30);
                  } else {
                     short var56 = 17828;
                     long var57 = 8818850951313374524L ^ var4;
                     var10004 = 1090519039;
                  }
               }

               var2.circle(var31, var22, var53, var10004);
               dev.purxiy.gfx.font.FontResource var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               String var51 = var27.label();
               var53 = var25 + 7.0F + 5.0F;
               int var58 = var28;
               if (!var10) {
                  var58 = var28 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var2.text(var10001, var51, var53, var22, 8.5F, var58, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               var25 += var17[var26] + var16;
               var26++;
               if (var10) {
                  break;
               }
            }
         }
      }
   }

   private void S(GfxAlphaDepth var1, float var2, float var3, float var4, long var5) {
      short var10010 = 6791;
      long var10011 = 5598169285398665567L ^ var5;
      var1.shadow(var2, var3, var4, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1342177280);
      short var10006 = 29665;
      long var10007 = 6026430048686436410L ^ var5;
      var1.roundRect(var2, var3, var4, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-703525600));
      short var7 = 23220;
      long var10008 = 7147717114125605220L ^ var5;
      var1.roundRectOutline(var2, var3, var4, 24.0F, 12.0F, 1.0F, 452984831);
   }

   private void s(long var1, dev.purxiy.ui.canvas.UiCanvas var3, GfxAlphaDepth var4, float var5, float var6) {
      long var7;
      int var10000;
      label49: {
         var7 = var1 ^ 16396184509282L;
         boolean var9 = ((false));
         label39:
         if (this.s && !this.G) {
            var10000 = ((dev.purxiy.features.hitsplash.HitsplashHelper_C.settled()) ? 1 : 0);
            if (true) {
               if (var10000 == 0) {
                  break label39;
               }

               double var17;
               var10000 = (var17 = this.p - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            }

            if (false) {
               break label49;
            }

            if (var10000 < 0 || I - this.p < 9.0) {
               var10000 = 1;
               break label49;
            }
         }

         var10000 = 0;
      }

      int var10 = var10000;
      float var11 = this.w.target(var10 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var3.dt) * 0.6F);
      if (!(var11 <= 0.01F)) {
         String var12 = a(61078620 + (char)-3264, 61078620 + (char)-8013, (int)var1);
         float var13 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, 8.5F);
         float var14 = var13 + 40.0F;
         float var15 = 22.0F - (1.0F - var11) * 6.0F;
         float var16 = Math.max(var5, (var5 + this.L - 16.0F) / 2.0F - var14 / 2.0F);
         var4.pushAlpha(var11 / Math.max(var6, 0.01F) * var6);
         this.S(var4, var16, var15, var14, var7);
         var4.icon("mouse", var16 + 16.0F, var15 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, var16 + 28.0F, var15 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var4.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 44917452601406L;
      long var6 = var4 ^ 30584916755298L;
      if (!this.s) {
         return false;
      } else if (this.O[2] > 0.0F && K(var6, this.O, var1, var2)) {
         if (var3 == 0) {
            for (HitsplashPlay.Inner_g var9 : this.B()) {
               if (K(var6, var9.l, var1, var2) && (var9 != this.c || dev.purxiy.features.hitsplash.HitsplashHelper_C.moved())) {
                  var9.M.snap(1.0F).target(0.0F);
                  var9.z.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var8 = System.currentTimeMillis();
         if (var3 == 0 && var8 - this.k < 320L) {
            this.k = 0L;
            if (dev.purxiy.features.hitsplash.HitsplashHelper_C.moved()) {
               dev.purxiy.features.hitsplash.HitsplashHelper_C.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.k = var8;
            this.v = true;
            this.J = var1;
            this.j = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.v) {
         float var3 = var1 - this.J;
         float var4 = var2 - this.j;
         this.J = var1;
         this.j = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.hitsplash.HitsplashHelper_C.drag(var3, var4);
            this.G = true;
            this.k = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.v = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.s && var3 != 0.0) {
         dev.purxiy.features.hitsplash.HitsplashHelper_C.zoom(var3);
         this.G = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 44785271894347L;
      long var4 = var2 ^ 64191133463507L;
      if (!this.s) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.a.M.snap(1.0F).target(0.0F);
               this.V(var4);
               return true;
            case 76:
               this.o.z.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static HitsplashPlay current() {
      return B;
   }

   String describe() {
      long var1 = 74796964217532L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.u.id(), this.s, this.l, null, null, null, null};
      String var10005;
      if (this.y >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", I - this.y);
      } else {
         int var4 = 108788100 - 7009;
         int var5 = 108788100 - 17424;
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.R;
      var3[5] = I;
      var3[6] = dev.purxiy.features.hitsplash.HitsplashHelper_C.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean K(long var0, float[] var2, float var3, float var4) {
      boolean var5 = false;
      float var10000 = var2[2];
      boolean var10001 = false;
      if (var0 > 0L) {
         if (true) {
            if (!(var10000 > 0.0F)) {
               return false;
            }

            var10000 = var3;
         }

         var10001 = false;
      }

      if (var0 >= 1L) {
         if (!var10001) {
            if (!(var10000 >= var2[0])) {
               return false;
            }

            var10000 = var3;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (!(var10000 <= var2[0] + var2[2])) {
            return false;
         }

         var10000 = var4;
      }

      return var10000 >= var2[1] && var4 <= var2[1] + var2[3];
   }

   private static float Z(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static void closeOwned() {
      long var0 = 36408664510191L;
      long var2 = var0 ^ 62003387103028L;
      if (B != null) {
         B.w(var2, true);
      }

      dev.purxiy.features.hitsplash.HitsplashHelper_C.reset();
      m.clear();
      U.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "¡M\\=_\u0003%\u008eå\u0006]s\u0003£\u008cD\n\u0002¼Õ\u0011^\u0083%¼\u00902\u0004h\u0091Rã\u0004\u0095SÍè\u0004ð\u001dÜ^\u0005U\b\u001dbk\u0004\u0092\u0096\u00ad{\u0004xvé3\fGE\u0086ì\"\u00ad+Èðd¦Õ\u00022\u0097\u0003\t\u001d`\u0004°ûaè\u0006/kt¤û \nàyX«\u0082\u0016ó\u0006Sý\f}{Á+ÊU6×S\u0087Ò©\u0007LÑk\u0015§öþ\t´µÒ2Ó%Ù`\u001e\u0005p\u009d±Pw@\u0010¾réIK[ÕZ, \u0006?\u009e×.nL\u0018\u0083ò\u0085\u0085\f¢¬\u0096Ìä¨\u0080å1ïçÐy(è\u008f\u0007Ìç&j\u0018Ç=\u008a\r$\u0098\u0087ûViÞ¹Ü¢°\u0092\u0083]-P®\u008b:òß6kâ%{l5ÿãÐ\t&:â¿ñbÊª¬\u0099A{e\u009dÅ\u0089U\u0082\u0084\u0090Õ\u001aé\u0080¦¬@k\nØ)\u008e£5ÕHv=k\u0004ÍÅ×P\bÁÔ\u0099\u009e9\u009cïY";
      int var14 = "¡M\\=_\u0003%\u008eå\u0006]s\u0003£\u008cD\n\u0002¼Õ\u0011^\u0083%¼\u00902\u0004h\u0091Rã\u0004\u0095SÍè\u0004ð\u001dÜ^\u0005U\b\u001dbk\u0004\u0092\u0096\u00ad{\u0004xvé3\fGE\u0086ì\"\u00ad+Èðd¦Õ\u00022\u0097\u0003\t\u001d`\u0004°ûaè\u0006/kt¤û \nàyX«\u0082\u0016ó\u0006Sý\f}{Á+ÊU6×S\u0087Ò©\u0007LÑk\u0015§öþ\t´µÒ2Ó%Ù`\u001e\u0005p\u009d±Pw@\u0010¾réIK[ÕZ, \u0006?\u009e×.nL\u0018\u0083ò\u0085\u0085\f¢¬\u0096Ìä¨\u0080å1ïçÐy(è\u008f\u0007Ìç&j\u0018Ç=\u008a\r$\u0098\u0087ûViÞ¹Ü¢°\u0092\u0083]-P®\u008b:òß6kâ%{l5ÿãÐ\t&:â¿ñbÊª¬\u0099A{e\u009dÅ\u0089U\u0082\u0084\u0090Õ\u001aé\u0080¦¬@k\nØ)\u008e£5ÕHv=k\u0004ÍÅ×P\bÁÔ\u0099\u009e9\u009cïY"
         .length();
      char var11 = 5;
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
                     case 0 -> 110;
                     case 1 -> 89;
                     case 2 -> 16;
                     case 3 -> 78;
                     case 4 -> 104;
                     case 5 -> 64;
                     default -> 52;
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
                     break label70;
                  }

                  var11 = var12.charAt(var19);
                  break;
               default:
                  if (var13 >= var15.length) {
                     break label70;
                  }
                  var15[var13++] = var54;
                  if ((var19 += var11) < var14) {
                     var11 = var12.charAt(var19);
                     continue label70;
                  }

                  var12 = "æM\u0083x<á}@¸6yï ¤\u009ePÈÂ¯\u0083©r\u0007\u0085\u0004Áù\u007fÆ²\u0091\\¥ºÊûw\u009b\u0095è\u008f\u0095\u008d©\u0093ÜÉ\u0014É|VVÎ«5`>\u000b\u0085Z!+\u0096àà";
                  var14 = "æM\u0083x<á}@¸6yï ¤\u009ePÈÂ¯\u0083©r\u0007\u0085\u0004Áù\u007fÆ²\u0091\\¥ºÊûw\u009b\u0095è\u008f\u0095\u008d©\u0093ÜÉ\u0014É|VVÎ«5`>\u000b\u0085Z!+\u0096àà"
                     .length();
                  var11 = 4;
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }

                     r = var15;
                     K = new String[27];
                     long var2 = 97168326630595L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "â\u0082Õ\u0083\u0087ë\u00038\u0019!Ã\u0007%arFxØ°\u0007\u001a\"¸¯\u0000V[üLÝ+dtp\u009f\u0092X$L]@ºÜ \u0018Cmâòyí\u0001µS\t§\rÉu·\u0018Ê¡Z0jná±ýÃ?°\u0018êú\u0019^Ïã\u008d¥D\u0084ì\u008e±åÇ\u0084þL\n\u008e´\u0087ýR\u009fG\u008c\u0097Í7P\u001eÊ?\u0004cÒ&æ\f¾\u009dvóéË)N¯¢\u0006Ëv\u008e";
                     int var7 = "â\u0082Õ\u0083\u0087ë\u00038\u0019!Ã\u0007%arFxØ°\u0007\u001a\"¸¯\u0000V[üLÝ+dtp\u009f\u0092X$L]@ºÜ \u0018Cmâòyí\u0001µS\t§\rÉu·\u0018Ê¡Z0jná±ýÃ?°\u0018êú\u0019^Ïã\u008d¥D\u0084ì\u008e±åÇ\u0084þL\n\u008e´\u0087ýR\u009fG\u008c\u0097Í7P\u001eÊ?\u0004cÒ&æ\f¾\u009dvóéË)N¯¢\u0006Ëv\u008e"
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
                                    P = var8;
                                    V = new Integer[18];
                                    long var44 = 97168326630787L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    t = var0;
                                    m = new IdentityHashMap<>();
                                    U = new ArrayList<>();
                                    break label44;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "u\u008a(\u0096\u009d\u0015\u0088d9\b·\u0099ì\u0097YG";
                                 var7 = "u\u008a(\u0096\u009d\u0015\u0088d9\b·\u0099ì\u0097YG".length();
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

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 23700) & 65535;
      if (K[var3] == null) {
         char[] var4 = r[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 47;
            case 1 -> 189;
            case 2 -> 136;
            case 3 -> 44;
            case 4 -> 246;
            case 5 -> 239;
            case 6 -> 57;
            case 7 -> 183;
            case 8 -> 155;
            case 9 -> 0;
            case 10 -> 126;
            case 11 -> 15;
            case 12 -> 174;
            case 13 -> 32;
            case 14 -> 226;
            case 15 -> 196;
            case 16 -> 215;
            case 17 -> 75;
            case 18 -> 14;
            case 19 -> 221;
            case 20 -> 80;
            case 21 -> 147;
            case 22 -> 23;
            case 23 -> 128;
            case 24 -> 206;
            case 25 -> 55;
            case 26 -> 74;
            case 27 -> 40;
            case 28 -> 118;
            case 29 -> 250;
            case 30 -> 105;
            case 31 -> 33;
            case 32 -> 49;
            case 33 -> 108;
            case 34 -> 84;
            case 35 -> 60;
            case 36 -> 68;
            case 37 -> 63;
            case 38 -> 28;
            case 39 -> 22;
            case 40 -> 35;
            case 41 -> 184;
            case 42 -> 171;
            case 43 -> 41;
            case 44 -> 186;
            case 45 -> 76;
            case 46 -> 17;
            case 47 -> 7;
            case 48 -> 211;
            case 49 -> 207;
            case 50 -> 103;
            case 51 -> 21;
            case 52 -> 140;
            case 53 -> 134;
            case 54 -> 112;
            case 55 -> 172;
            case 56 -> 12;
            case 57 -> 203;
            case 58 -> 127;
            case 59 -> 26;
            case 60 -> 198;
            case 61 -> 248;
            case 62 -> 213;
            case 63 -> 205;
            case 64 -> 216;
            case 65 -> 114;
            case 66 -> 225;
            case 67 -> 154;
            case 68 -> 237;
            case 69 -> 179;
            case 70 -> 160;
            case 71 -> 1;
            case 72 -> 36;
            case 73 -> 45;
            case 74 -> 148;
            case 75 -> 3;
            case 76 -> 70;
            case 77 -> 77;
            case 78 -> 59;
            case 79 -> 175;
            case 80 -> 133;
            case 81 -> 138;
            case 82 -> 78;
            case 83 -> 158;
            case 84 -> 111;
            case 85 -> 122;
            case 86 -> 153;
            case 87 -> 53;
            case 88 -> 54;
            case 89 -> 142;
            case 90 -> 170;
            case 91 -> 117;
            case 92 -> 150;
            case 93 -> 107;
            case 94 -> 37;
            case 95 -> 13;
            case 96 -> 220;
            case 97 -> 209;
            case 98 -> 204;
            case 99 -> 201;
            case 100 -> 176;
            case 101 -> 20;
            case 102 -> 191;
            case 103 -> 8;
            case 104 -> 251;
            case 105 -> 192;
            case 106 -> 83;
            case 107 -> 240;
            case 108 -> 135;
            case 109 -> 255;
            case 110 -> 87;
            case 111 -> 245;
            case 112 -> 100;
            case 113 -> 31;
            case 114 -> 110;
            case 115 -> 177;
            case 116 -> 149;
            case 117 -> 81;
            case 118 -> 129;
            case 119 -> 67;
            case 120 -> 197;
            case 121 -> 52;
            case 122 -> 19;
            case 123 -> 121;
            case 124 -> 233;
            case 125 -> 214;
            case 126 -> 217;
            case 127 -> 94;
            case 128 -> 43;
            case 129 -> 30;
            case 130 -> 89;
            case 131 -> 71;
            case 132 -> 95;
            case 133 -> 194;
            case 134 -> 241;
            case 135 -> 16;
            case 136 -> 151;
            case 137 -> 169;
            case 138 -> 64;
            case 139 -> 18;
            case 140 -> 99;
            case 141 -> 24;
            case 142 -> 97;
            case 143 -> 219;
            case 144 -> 218;
            case 145 -> 234;
            case 146 -> 104;
            case 147 -> 27;
            case 148 -> 69;
            case 149 -> 200;
            case 150 -> 39;
            case 151 -> 98;
            case 152 -> 244;
            case 153 -> 253;
            case 154 -> 159;
            case 155 -> 156;
            case 156 -> 254;
            case 157 -> 25;
            case 158 -> 164;
            case 159 -> 82;
            case 160 -> 51;
            case 161 -> 145;
            case 162 -> 115;
            case 163 -> 231;
            case 164 -> 227;
            case 165 -> 56;
            case 166 -> 242;
            case 167 -> 187;
            case 168 -> 73;
            case 169 -> 247;
            case 170 -> 116;
            case 171 -> 212;
            case 172 -> 91;
            case 173 -> 88;
            case 174 -> 146;
            case 175 -> 9;
            case 176 -> 72;
            case 177 -> 180;
            case 178 -> 167;
            case 179 -> 130;
            case 180 -> 65;
            case 181 -> 228;
            case 182 -> 181;
            case 183 -> 61;
            case 184 -> 113;
            case 185 -> 232;
            case 186 -> 66;
            case 187 -> 193;
            case 188 -> 131;
            case 189 -> 4;
            case 190 -> 229;
            case 191 -> 101;
            case 192 -> 223;
            case 193 -> 139;
            case 194 -> 230;
            case 195 -> 109;
            case 196 -> 5;
            case 197 -> 11;
            case 198 -> 42;
            case 199 -> 235;
            case 200 -> 62;
            case 201 -> 79;
            case 202 -> 161;
            case 203 -> 102;
            case 204 -> 141;
            case 205 -> 185;
            case 206 -> 90;
            case 207 -> 152;
            case 208 -> 86;
            case 209 -> 252;
            case 210 -> 188;
            case 211 -> 96;
            case 212 -> 243;
            case 213 -> 58;
            case 214 -> 166;
            case 215 -> 132;
            case 216 -> 143;
            case 217 -> 50;
            case 218 -> 34;
            case 219 -> 85;
            case 220 -> 144;
            case 221 -> 222;
            case 222 -> 10;
            case 223 -> 2;
            case 224 -> 38;
            case 225 -> 236;
            case 226 -> 163;
            case 227 -> 48;
            case 228 -> 162;
            case 229 -> 125;
            case 230 -> 6;
            case 231 -> 168;
            case 232 -> 93;
            case 233 -> 199;
            case 234 -> 123;
            case 235 -> 249;
            case 236 -> 238;
            case 237 -> 165;
            case 238 -> 208;
            case 239 -> 119;
            case 240 -> 124;
            case 241 -> 46;
            case 242 -> 137;
            case 243 -> 210;
            case 244 -> 202;
            case 245 -> 182;
            case 246 -> 120;
            case 247 -> 190;
            case 248 -> 106;
            case 249 -> 157;
            case 250 -> 224;
            case 251 -> 195;
            case 252 -> 92;
            case 253 -> 173;
            case 254 -> 29;
            default -> 178;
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

         K[var3] = new String(var4).intern();
      }

      return K[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27555;
      if (V[var3] == null) {
         V[var3] = (int)(P[var3] ^ var1);
      }

      return V[var3];
   }

   private static final class Inner_g {
      final String y;
      final String f;
      final Runnable z;
      final float[] l = new float[4];
      final AssetHelper_O H = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final AssetHelper_O M = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      Inner_g(String var1, String var2, Runnable var3) {
         this.y = var1;
         this.f = var2;
         this.z = var3;
      }
   }

   private static record Inner_x(double m, Consumer<class_746> c) {
      public double at() {
         return this.m;
      }

      public Consumer<class_746> action() {
         return this.c;
      }
   }
}
