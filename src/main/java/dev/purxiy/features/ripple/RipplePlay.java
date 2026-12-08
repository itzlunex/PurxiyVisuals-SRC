package dev.purxiy.features.ripple;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontInterRegular;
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

public final class RipplePlay implements ScreenListener_T {
   private static final float Y = 34.0F;
   private static final float o = 24.0F;
   private static final long r;
   private static final float N = 0.9F;
   private static final float q = 0.25F;
   private static final float G = 0.55F;
   private static final Map<FeatureModule, RipplePlay> A;
   @Nullable
   private static RipplePlay L;
   private static final List<RipplePlay.Inner_u> j;
   private static double C;
   private static long Z;
   private final FeatureModule x;
   private final RippleSounds X;
   private boolean Q;
   private boolean p;
   private boolean F;
   private boolean T;
   private double e;
   private int t;
   private double R;
   private List<RippleSounds.j> y;
   private double g;
   private float h;
   private int d;
   private final double[] W;
   private boolean f;
   private final RipplePlay.Inner_v l;
   private final RipplePlay.Inner_v B;
   private RipplePlay.Inner_v b;
   private RipplePlay.Inner_v u;
   private final List<RipplePlay.Inner_v> s;
   private final float[] a;
   private final float[] E;
   private boolean c;
   private final AssetHelper_O n;
   private final AssetHelper_O P;
   private final AssetHelper_O K;
   private final AssetHelper_O i;
   private float k;
   private float J;
   private float D;
   private boolean S;
   private float M;
   private float m;
   private long O;
   private boolean U;
   private final Object V;
   public static boolean I;
   private static final String[] v;
   private static final String[] w;
   private static final long[] z;
   private static final Integer[] H;

   private RipplePlay(long var1, FeatureModule var3, RippleSounds var4) {
      super();

      long var5 = var1 ^ 48025264131663L;
      long var10001 = var1 ^ 1350490620394L;
      int var7 = (int)((var1 ^ 1350490620394L) >>> 32);
      int var8 = (int)((var1 ^ 1350490620394L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var1 ^ 61157544860587L;
      long var12 = var1 ^ 114580274314360L;
      long var14 = var1 ^ 30880407669847L;

      this.e = -1.0;
      this.R = -1.0;
      this.y = List.of();
      this.g = -1.0;
      boolean var16 = false;
      this.h = 1.0F;
      short var19 = 13032;
      long var10002 = 9072740742279242493L ^ var1;
      this.W = new double[16];
      this.s = new ArrayList<>();
      this.a = new float[4];
      this.E = new float[4];
      this.n = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.P = new AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.K = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.i = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.V = new Object();
      this.x = var3;
      this.X = var4;
      this.l = new RipplePlay.Inner_v("Play", "play", () -> this.t(var7, (short)var8, (short)var9));
      this.B = new RipplePlay.Inner_v("Loop", "repeat", () -> {
         int var3x;
         int var4x;
         int var5x;
         String var7x;
         label44: {
            long var10001x = var5 ^ 46830969458597L;
            var3x = (int)((var5 ^ 46830969458597L) >>> 32);
            var4x = (int)((var5 ^ 46830969458597L) << 32 >>> 48);
            var5x = (int)(var10001x << 48 >>> 48);
            boolean var6 = false;
            this.f = !this.f;
            int var10000 = ((this.f) ? 1 : 0);
            if (var5 > 1L) {
               if (this.f) {
                  var7x = a(-236581350 - -((char)-17821), -236581350 - -((char)-26625), (int)var5);
                  break label44;
               }

               var10000 = -236581350 - -((char)-17845);
            }

            var7x = a(var10000, 236581350 - (char)-16764, (int)var5);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var7x);
         RipplePlay var8x = this;
         int var9x = 0;
         if (var5 >= 1L) {
            if (true) {
               if (!this.f) {
                  return;
               }

               var8x = this;
            }

            var9x = 0;
         }

         if (var5 >= 0L) {
            if (var9x == 0) {
               if (!(var8x.g < 0.0)) {
                  return;
               }

               var8x = this;
            }

            var9x = var3x;
         }

         var8x.t(var9x, (short)var4x, (short)var5x);
      });
      Iterator var17 = var4.b.iterator();

      while (true) {
         if (var17.hasNext()) {
            RippleSounds.h var18 = (RippleSounds.h)var17.next();
            if (var16) {
               break;
            }

            this.s.add(new RipplePlay.Inner_v(var18.label(), var18.icon(), () -> {
               long var4x = var10 ^ 61404585488617L;
               this.U(var18, var4x);
            }));
            if (!var16) {
               continue;
            }
         }

         this.b = new RipplePlay.Inner_v("", "rotate-ccw", () -> {
            int var10000 = -39452070 + -18454;
            dev.purxiy.features.ripple.RippleHelper_C.resetView();
            int var10001x = 39452070 + 30045;
            int var10002x = (int)var12;
            dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
         });
         this.u = new RipplePlay.Inner_v("Done", "check", () -> {
            int var10000 = -695064210 - -((char)-7929);
            this.F = true;
            dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000, 695064210 - (char)-512, (int)var14));
         });
         break;
      }
   }

   @Nullable
   public static RipplePlay of(FeatureModule var0) {
      long var1 = 126349213167932L;
      long var3 = var1 ^ 22064205508870L;
      RipplePlay var5 = A.get(var0);
      if (var5 == null) {
         RippleSounds var6 = dev.purxiy.features.ripple.RippleSounds.of(var0);
         if (var6 == null) {
            return null;
         }

         var5 = new RipplePlay(var3, var0, var6);
         A.put(var0, var5);
      }

      return var5;
   }

   static boolean showing(FeatureModule var0) {
      RipplePlay var1 = L;
      return var1 != null && var1.x == var0 && var1.p;
   }

   static void later(float var0, Consumer<class_746> var1) {
      j.add(new RipplePlay.Inner_u(C + (double)var0, var1));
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
         && (L == null || L == this || !L.p);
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
      long var2 = 137876466356640L;
      long var4 = var2 ^ 108008852518559L;
      long var6 = var2 ^ 112438268365798L;
      class_310 var8 = class_310.method_1551();
      if (var1 != this.Q) {
         this.Q = var1;
         this.S = false;
         if (var1) {
            if (L != null && L != this) {
               L.e(true, var4);
            }

            L = this;
            if (!this.p) {
               this.p = true;
            }

            dev.purxiy.features.ripple.RippleHelper_C.open();
            this.T = false;
            this.e = -1.0;
            this.t = this.U(var6);
            this.R = -1.0;
            this.U = false;
            this.n.snap(0.0F);
            this.K.snap(0.0F);
            this.W();
         } else {
            this.W();
            j.clear();
            this.f = false;
            dev.purxiy.features.ripple.RippleHelper_C.close(ModuleBridge.currentOwner() == null);
            if (var8.field_1724 != null) {
               this.X.closed(var8.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.F;
      this.F = false;
      return var1;
   }

   private void e(boolean var1, long var2) {
      RipplePlay var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.Q) {
               var10000 = var1;
               var10001 = false;
               if (var2 <= 0L) {
                  break label61;
               }

               if (false) {
                  break label60;
               }

               if (!var1) {
                  return;
               }
            }

            var10000 = var1;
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
                     if (var2 <= 1L) {
                        break label48;
                     }

                     if (false) {
                        break label47;
                     }

                     if (this.Q) {
                        this.Q = false;
                        this.W();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.X.closed(var5.field_1724);
                        }

                        dev.purxiy.features.ripple.RippleHelper_C.reset();
                     }
                  }

                  var6 = this;
               }

               var10001 = false;
            }

            if (var10001) {
               break label65;
            }

            var10000 = var6.p;
         }

         if (var10000) {
            this.p = false;
         }

         var6 = L;
      }

      if (var6 == this) {
         L = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 73044045234627L;
      long var3 = var1 ^ 102464982034172L;
      RipplePlay var5 = L;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.Q && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.Q && dev.purxiy.features.ripple.RippleHelper_C.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.ripple.RippleHelper_C.hurry();
            }

            if (!var5.Q && !dev.purxiy.features.ripple.RippleHelper_C.active()) {
               var5.e(false, var3);
            }
         } else {
            var5.e(true, var3);
         }
      }
   }

   private void t(int var1, short var2, short var3) {
      RipplePlay var10000 = null;
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      boolean var6 = false;
      class_310 var7 = class_310.method_1551();
      if (true) {
         String var8;
         label33: {
            byte var10001;
            label43: {
               label30:
               if (var7.field_1724 != null) {
                  var10000 = this;
                  var10001 = 0;
                  if (var2 >= 0) {
                     break label43;
                  }

                  if (true) {
                     var8 = this.X.note();
                     if (var2 >= 0) {
                        break label33;
                     }

                     if (var8 != null) {
                        break label30;
                     }

                     this.y = this.X.timeline();
                     this.h = Math.max(0.5F, this.X.length());
                     this.g = C;
                     var10000 = this;
                  }

                  var10001 = 0;
                  break label43;
               }

               var8 = a(1588175190 + (char)-22916, 1588175190 + (char)-30943, (int)var4);
               break label33;
            }

            var10000.d = var10001;
            dev.purxiy.loader.fabric.FabricListener_W.play(a(1588175190 + (char)-22907, -1588175190 + -((char)-20130), (int)var4), 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var8);
      }
   }

   private void U(RippleSounds.h var1, long var2) {
      boolean var4 = false;
      class_310 var5 = class_310.method_1551();
      if (true) {
         if (var5.field_1724 != null && this.X.note() == null) {
            var1.action().accept(var5.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(a(-1240184340 + -7304, 1240184340 - 11275, (int)var2));
      }
   }

   private int U(long var1) {
      int var4 = 1;
      boolean var3 = false;
      Iterator var5 = this.x.settings().iterator();

      int var10000;
      while (true) {
         if (var5.hasNext()) {
            dev.purxiy.core.setting.Setting var6 = (dev.purxiy.core.setting.Setting)var5.next();
            if (var1 > 1L) {
               try {
                  short var9 = 15143;
                  long var10 = 8895121033296032064L ^ var1;
                  var10000 = var4 * 31;
                  if (var3) {
                     break;
                  }

                  var4 = var10000 + var6.save().hashCode();
               } catch (RuntimeException var8) {
                  short var10001 = 23949;
                  long var10002 = 9199899094581565415L ^ var1;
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

   private void W() {
      this.g = -1.0;
      this.d = 0;
      this.y = List.of();
   }
   private void O(long var1) {
      double var33 = 0.0;
      RipplePlay var24 = null;
      byte var37 = 0;
      RipplePlay var28 = null;
      double var30 = 0.0;
      double var38 = 0.0;
      RipplePlay var31 = null;
      byte var39 = 0;
      long var10001 = var1 ^ 34146112777960L;
      int var3 = (int)((var1 ^ 34146112777960L) >>> 32);
      int var4 = (int)((var1 ^ 34146112777960L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      long var6 = var1 ^ 109857436775806L;
      long var9 = System.nanoTime();
      byte var8 = 0;
      float var11 = Z == 0L ? 0.0F : Math.min(0.1F, (float)(var9 - Z) / 1.0E9F);
      Z = var9;
      C += (double)var11;
      class_746 var12 = class_310.method_1551().field_1724;
      if (var12 != null) {
         label315: {
            double var10000 = this.g;
            if (var8 == 0) {
               double var32 = 0.0;
               if (var1 > 0L) {
                  if (!(this.g >= 0.0)) {
                     break label315;
                  }

                  var10000 = C;
                  var32 = this.g;
               }

               var10000 -= var32;
            }

            double var13 = var10000;

            label316: {
               while (true) {
                  if (this.d < this.y.size()) {
                     var10000 = (double)this.y.get(this.d).at();
                     if (var8 != 0) {
                        break;
                     }

                     var33 = var13;
                     if (var8 != 0) {
                        break label316;
                     }

                     if (var10000 <= var13) {
                        Object var19 = this;
                        if (var8 == 0) {
                           if (this.d < this.W.length) {
                              this.W[this.d] = C;
                           }

                           var19 = this.y.get(this.d++);
                        }

                        ((RippleSounds.j)var19).action().accept(var12);
                        if (var8 == 0) {
                           continue;
                        }
                     }
                  }

                  if (var1 <= 1L) {
                     break label315;
                  }

                  var10000 = var13;
                  break;
               }

               var33 = (double)(this.h + (this.f ? 0.9F : 0.0F));
            }

            double var40;
            int var20 = (var40 = var10000 - var33) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
            byte var34 = var8;
            if (var1 > 0L) {
               if (var8 == 0) {
                  if (var20 < 0) {
                     break label315;
                  }

                  var20 = ((this.f) ? 1 : 0);
               }

               var34 = var8;
            }

            label278:
            if (var34 == 0) {
               if (var20 != 0) {
                  var20 = ((this.Q) ? 1 : 0);
                  if (var8 != 0) {
                     break label278;
                  }

                  if (this.Q) {
                     this.t(var3, (short)var4, (short)var5);
                     if (var8 == 0) {
                        break label315;
                     }
                  }
               }

               double var41;
               var20 = (var41 = var13 - ((double)this.h + 1.2)) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
            }

            if (var20 >= 0) {
               this.W();
            }
         }

         Iterator var15 = j.iterator();

         int var22;
         label267:
         while (true) {
            Object var21;
            if (var15.hasNext()) {
               var21 = var15.next();
            } else {
               var21 = this;
               if (var1 >= 1L) {
                  var22 = this.U(var6);
                  break;
               }
            }

            do {
               RipplePlay.Inner_u var14 = (RipplePlay.Inner_u)var21;
               var22 = var8;
               if (var1 > 1L) {
                  if (var8 == 0) {
                     double var42;
                     var22 = (var42 = var14.F - C) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                     if (var8 != 0) {
                        break label267;
                     }

                     if (var22 <= 0) {
                        var15.remove();
                        var14.r.accept(var12);
                        if (var8 == 0) {
                           continue label267;
                        }
                     } else if (var8 == 0) {
                        continue label267;
                     }
                  } else {
                     var14.r.accept(var12);
                     if (var8 == 0) {
                        continue label267;
                     }
                  }
               } else {
                  if (var8 != 0) {
                     break label267;
                  }

                  if (var8 <= 0) {
                     var15.remove();
                     var14.r.accept(var12);
                     if (var8 == 0) {
                        continue label267;
                     }
                  } else if (var8 == 0) {
                     continue label267;
                  }
               }

               var21 = this;
            } while (var1 < 1L);

            var22 = this.U(var6);
            break;
         }

         label228: {
            label227: {
               label322: {
                  label323: {
                     int var16 = var22;
                     var22 = var16;
                     int var35 = var8;
                     if (var1 >= 1L) {
                        if (var8 != 0) {
                           break label323;
                        }

                        var35 = this.t;
                     }

                     if (var16 != var35) {
                        this.t = var16;
                        this.R = C;
                     }

                     var24 = this;
                     if (var8 != 0) {
                        break label322;
                     }

                     double var43;
                     var22 = (var43 = this.R - 0.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                  }

                  if (var22 >= 0) {
                     double var44;
                     var22 = (var44 = C - this.R - 0.55F) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                     if (var8 != 0) {
                        break label227;
                     }

                     if (var22 >= 0) {
                        label211: {
                           label325: {
                              this.R = -1.0;
                              double var26 = this.g;
                              if (var8 == 0) {
                                 double var36 = 0.0;
                                 if (var1 >= 1L) {
                                    if (!(this.g >= 0.0)) {
                                       break label325;
                                    }

                                    var26 = C;
                                    var36 = this.g;
                                 }

                                 var26 -= var36;
                              }

                              double var45;
                              var22 = (var45 = var26 - (double)this.h) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                              if (var8 != 0) {
                                 break label211;
                              }

                              if (var22 < 0) {
                                 var22 = 1;
                                 break label211;
                              }
                           }

                           var22 = 0;
                        }

                        int var17 = var22;
                        var24 = this;
                        if (var8 != 0) {
                           break label322;
                        }

                        label198:
                        if (this.Q) {
                           var24 = this;
                           if (var8 != 0) {
                              break label322;
                           }

                           var22 = ((this.T) ? 1 : 0);
                           if (var1 >= 1L) {
                              if (!this.T) {
                                 break label198;
                              }

                              var22 = var17;
                           }

                           var37 = var8;
                           if (var1 <= 0L) {
                              break label228;
                           }

                           if (var8 != 0) {
                              break label227;
                           }

                           if (var22 == 0) {
                              var24 = this;
                              if (var8 != 0) {
                                 break label322;
                              }

                              if (this.X.note() == null) {
                                 this.t(var3, (short)var4, (short)var5);
                              }
                           }
                        }
                     }
                  }

                  var24 = this;
               }

               var22 = ((var24.Q) ? 1 : 0);
            }

            var37 = var8;
         }

         if (var1 >= 0L) {
            if (var37 == 0) {
               if (var22 == 0) {
                  return;
               }

               var22 = ((dev.purxiy.features.ripple.RippleHelper_C.settled()) ? 1 : 0);
            }

            var37 = var8;
         }

         label328: {
            if (var37 == 0) {
               if (var22 == 0) {
                  return;
               }

               var28 = this;
               if (var8 != 0) {
                  break label328;
               }

               double var46;
               var22 = (var46 = this.e - 0.0) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
            }

            if (var22 < 0) {
               this.e = C;
            }

            var28 = this;
         }

         label160: {
            label330: {
               label331: {
                  var22 = ((var28.T) ? 1 : 0);
                  if (var8 == 0) {
                     if (var28.T) {
                        return;
                     }

                     var30 = C - this.e;
                     var38 = 0.25;
                     if (var8 != 0) {
                        break label331;
                     }

                     double var47;
                     var22 = (var47 = var30 - 0.25) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
                  }

                  if (var22 < 0) {
                     return;
                  }

                  var31 = this;
                  var39 = var8;
                  if (var1 < 1L) {
                     break label160;
                  }

                  if (var8 != 0) {
                     break label330;
                  }

                  this.T = true;
                  var30 = this.g;
                  var38 = 0.0;
               }

               if (!(var30 < var38)) {
                  return;
               }

               var31 = this;
            }

            var39 = var8;
         }

         if (var1 > 1L) {
            if (var39 == 0) {
               if (var31.X.note() != null) {
                  return;
               }

               var31 = this;
            }

            var39 = (byte)(var3);
         }

         var31.t(var39, (short)var4, (short)var5);
      }
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3) {
      long var4 = 140596550189533L;
      long var6 = var4 ^ 55039320247938L;
      long var8 = var4 ^ 46505960397695L;
      long var10 = var4 ^ 15539742373961L;
      long var10001 = var4 ^ 134268859285709L;
      int var12 = (int)((var4 ^ 134268859285709L) >>> 48);
      int var13 = (int)((var4 ^ 134268859285709L) << 16 >>> 32);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var4 ^ 7781622460133L;
      this.O(var15);
      dev.purxiy.gfx.GfxAlphaDepth var17 = var1.canvas;
      this.k = var3;
      this.J = var17.width();
      this.D = var17.height();
      float var18 = 16.0F;
      float var19 = Math.max(var18 + 200.0F, var3 - 16.0F);
      float var20 = (var18 + var19) / 2.0F;
      float var21 = 110.0F;
      dev.purxiy.features.ripple.RippleHelper_C.frame(var20 / this.J * 2.0F - 1.0F, 1.0F - (this.D - var21) / this.D);
      float var22 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(K((dev.purxiy.features.ripple.RippleHelper_C.progress() - 0.62F) / 0.38F, var8));
      float var23 = this.n.target(this.Q ? var22 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.S) {
         var1.claim(this.V, dev.purxiy.ui.canvas.UiCanvas.e.MOVE);
      }

      if (var23 <= 0.01F) {
         this.a[2] = 0.0F;
      } else {
         var17.pushAlpha(var23);
         float var24 = (1.0F - var23) * 18.0F;
         this.X(var1, var17, var18, var10, var19, var24);
         this.X(var6, var1, var17, var24);
         this.Z((char)var12, var1, var17, var18, var13, var23, (char)var14);
         var17.popAlpha();
      }
   }

   private void X(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, long var4, float var6, float var7) {
      boolean var35 = false;
      int var53 = 0;
      byte var54 = 0;
      boolean var55 = false;
      dev.purxiy.gfx.GfxAlphaDepth var56 = null;
      float var65 = 0.0F;
      float var67 = 0.0F;
      long var8 = var4 ^ 66874954528972L;
      long var10 = var4 ^ 40055467746102L;
      long var10001 = var4 ^ 134509712579957L;
      int var12 = (int)((var4 ^ 134509712579957L) >>> 32);
      int var13 = (int)((var4 ^ 134509712579957L) << 32 >>> 40);
      int var14 = (int)(var10001 << 56 >>> 56);
      long var15 = var4 ^ 58499583130185L;
      long var17 = var4 ^ 56452299922417L;
      int var63 = -263974980 + -((char)-12252);
      String var20 = "Live preview";
      float var21 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var20, 9.5F);
      List var22 = this.N();
      boolean var19 = false;
      this.c = false;
      float var23 = this.x(var2, var22, var8);
      float var81;
      int var10000 = (var81 = 32.0F + var21 + var23 + 10.0F - (var6 - var3)) == 0.0F ? 0 : (var81 < 0.0F ? -1 : 1);
      if (!var19) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var24;
      var24 = var10000;
      var10000 = var24;
      label263:
      if (!var19) {
         if (var24 != 0) {
            float var82;
            var10000 = (var82 = 26.0F + var23 + 10.0F - (var6 - var3)) == 0.0F ? 0 : (var82 < 0.0F ? -1 : 1);
            if (var19) {
               break label263;
            }

            if (var10000 > 0) {
               this.c = true;
               var23 = this.x(var2, var22, var8);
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
         var28 = this.D - 22.0F - 34.0F + var7;
         this.a[0] = var27;
         this.a[1] = var28 - 24.0F - 8.0F;
         this.a[2] = var26;
         this.a[3] = 66.0F;
         short var10010 = 21612;
         long var10011 = 7365401739088182736L ^ var4;
         var2.shadow(var27, var28, var26, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, 1879048192);
         short var10006 = 11368;
         long var10007 = 7992584748650120662L ^ var4;
         var2.roundRect(var27, var28, var26, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-300872416));
         short var10008 = 17252;
         long var10009 = 5650121241096563415L ^ var4;
         short var78 = 10491;
         long var80 = 8274536322693251405L ^ var4;
         var2.roundRectOutlineGradient(var27, var28, var26, 34.0F, 17.0F, 1.0F, 90.0F, 788529151, 184549375);
         float var29 = var28 + 17.0F;
         float var30 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var1.time * 3.2F));
         dev.purxiy.gfx.GfxAlphaDepth var50 = var2;
         if (!var19) {
            var2.glowCircle(var27 + 12.0F + 6.0F, var29, 3.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F * var30));
            var2.circle(var27 + 12.0F + 6.0F, var29, 3.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, var30));
            if (var24 != 0) {
               break label255;
            }

            var50 = var2;
         }

         var50.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var20, var27 + 12.0F + 14.0F + 6.0F, var29, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      float var31;
      label249: {
         label267: {
            var31 = var27 + var25;
            double var51 = this.g;
            if (!var19) {
               if (!(this.g >= 0.0)) {
                  break label267;
               }

               var51 = C - this.g;
            }

            double var83;
            var10000 = (var83 = var51 - (double)this.h) == 0.0 ? 0 : (var83 < 0.0 ? -1 : 1);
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
      float var33 = this.i.target(var32 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));

      for (RipplePlay.Inner_v _f_var35 : (List<Inner_v>)var22) {
         Object var62 = null;
         float var36 = this.H(var12, var13, _f_var35, (byte)var14) ? 14.0F : 5.0F;
         if (!var19) {
            if (this.H(var12, var13, _f_var35, (byte)var14)) {
               float var64 = var31 + var36 / 2.0F - 0.5F;
               float var66 = var28 + 9.0F;
               short var10005 = 26556;
               long var70 = 1663622567872663041L ^ var4;
               var2.rect(var64, var66, 1.0F, 16.0F, 486539263);
            }

            var31 += var36;
         }

         float var37;
         float var38;
         float var39;
         label234: {
            var37 = this.W(var2, var15, _f_var35);
            var38 = 24.0F;
            var39 = var28 + (34.0F - var38) / 2.0F;
            _f_var35.W[0] = var31;
            _f_var35.W[1] = var39;
            _f_var35.W[2] = var37;
            _f_var35.W[3] = var38;
            if (_f_var35 == this.b) {
               var53 = ((dev.purxiy.features.ripple.RippleHelper_C.moved()) ? 1 : 0);
               if (var19) {
                  break label234;
               }

               if (var53 == 0) {
                  var53 = 0;
                  break label234;
               }
            }

            var53 = 1;
         }

         byte var40;
         label227: {
            label269: {
               var40 = (byte)(var53);
               var54 = var40;
               if (!var19) {
                  if (var40 == 0) {
                     break label269;
                  }

                  var54 = ((this.S) ? (byte)1 : (byte)0);
               }

               if (!var19) {
                  if (var54 != 0) {
                     break label269;
                  }

                  var54 = ((var1.masked()) ? (byte)1 : (byte)0);
               }

               if (!var19) {
                  if (var54 != 0) {
                     break label269;
                  }

                  var54 = ((f(var17, _f_var35.W, var1.mouseX, var1.mouseY)) ? (byte)1 : (byte)0);
               }

               if (var19) {
                  break label227;
               }

               if (var54 != 0) {
                  var54 = 1;
                  break label227;
               }
            }

            var54 = 0;
         }

         byte var41 = var54;
         if (var41 != 0) {
            var1.claim(_f_var35, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float var42;
         label203: {
            var42 = _f_var35.C.target(var41 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            float var43 = _f_var35.l.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
            var2.push();
            var2.scaleAround(1.0F - 0.05F * var43, var31 + var37 / 2.0F, var39 + var38 / 2.0F);
            if (_f_var35 == this.B) {
               var55 = this.f;
               if (var19) {
                  break label203;
               }

               if (this.f) {
                  var55 = ((1) != 0);
                  break label203;
               }
            }

            var55 = ((0) != 0);
         }

         byte var44;
         label196: {
            label270: {
               label271: {
                  var44 = ((var55) ? (byte)1 : (byte)0);
                  if (!var19) {
                     if (_f_var35 != this.l) {
                        break label271;
                     }

                     var56 = var2;
                     var65 = var31;
                     var67 = var39;
                     if (var19) {
                        break label196;
                     }

                     var2.glow(
                        var31, var39, var37, var38, var38 / 2.0F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var42 + 0.15F * var33)
                     );
                     var2.roundRectGradient(
                        var31,
                        var39,
                        var37,
                        var38,
                        var38 / 2.0F,
                        0.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.88F + 0.12F * var42),
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.88F + 0.12F * var42)
                     );
                  }

                  if (!(var33 > 0.01F)) {
                     break label270;
                  }

                  double var57 = this.g;
                  if (!var19) {
                     if (!(this.g >= 0.0)) {
                        break label270;
                     }

                     var57 = (C - this.g) / (double)this.h;
                  }

                  float var45 = K((float)var57, var10);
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

               float var68 = var38 / 2.0F;
               short var71 = 1846;
               long var72 = 6603616343893831311L ^ var4;
               short var73 = 12645;
               long var75 = 1191559048871893215L ^ var4;
               var2.roundRect(var31, var39, var37, var38, var68, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 654311423, var42));
            }

            var56 = var2;
            var65 = var31;
            var67 = var39;
         }

         label280: {
            float var69 = var38 / 2.0F;
            byte var74 = 75;
            long var76 = 2137745514162940415L ^ var4;
            short var77 = 13774;
            long var79 = 6665083833970875516L ^ var4;
            var56.roundRectOutline(var65, var67, var37, var38, var69, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(452984831, 1124073471, var42));
            label171:
            if (_f_var35 != this.l) {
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
                  if (!_f_var35.F.isEmpty()) {
                     RipplePlay var60 = this;
                     if (!var19) {
                        if (!this.c) {
                           break label157;
                        }

                        var60 = this;
                     }

                     if (!var60.s.contains(_f_var35)) {
                        break label157;
                     }
                  }

                  var2.icon(_f_var35.X, var31 + var37 / 2.0F, var39 + var38 / 2.0F, 12.0F, var48);
               }

               if (!var19) {
                  break label274;
               }
            }

            label144: {
               RipplePlay.Inner_v var61 = _f_var35;
               if (!var19) {
                  if (_f_var35 == this.l && var33 > 0.5F) {
                     var62 = a(-263974980 + -((char)-12242), 263974980 + (char)-8128, (int)var4);
                     break label144;
                  }

                  var61 = _f_var35;
               }

               var62 = var61.X;
            }

            String var46 = (String)var62;
            int var47 = _f_var35 == this.u ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var42) : var48;
            var2.icon(var46, var31 + 11.0F + 5.5F, var39 + var38 / 2.0F, 11.0F, var47);
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               _f_var35.F,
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

   private List<RipplePlay.Inner_v> N() {
      ArrayList var1 = new ArrayList();
      var1.add(this.l);
      var1.add(this.B);
      var1.addAll(this.s);
      var1.add(this.b);
      var1.add(this.u);
      return var1;
   }

   private boolean H(int var1, int var2, RipplePlay.Inner_v var3, byte var4) {
      boolean var7 = false;
      return var3 == this.l || var3 == this.b || !this.s.isEmpty() && var3 == this.s.getFirst();
   }

   private float x(dev.purxiy.gfx.GfxAlphaDepth var1, List var2, long var3) {
      long var10001 = var3 ^ 77547552089529L;
      int var5 = (int)((var3 ^ 77547552089529L) >>> 32);
      int var6 = (int)((var3 ^ 77547552089529L) << 32 >>> 40);
      int var7 = (int)(var10001 << 56 >>> 56);
      long var8 = var3 ^ 10887594738309L;
      float var11 = 0.0F;
      Iterator var12 = var2.iterator();
      boolean var10 = false;

      float var10000;
      while (true) {
         if (var12.hasNext()) {
            RipplePlay.Inner_v var13 = (RipplePlay.Inner_v)var12.next();
            var10000 = var11;
            if (var10) {
               break;
            }

            float var14 = this.W(var1, var8, var13);
            short var10002 = ((this.H(var5, var6, var13, (byte)var7)) ? (short)1 : (short)0);
            if (!var10) {
               if (var10002 != 0) {
                  var10002 = 17514;
                  long var10003 = 5696567395286193431L ^ var3;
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

   private float W(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, RipplePlay.Inner_v var4) {
      boolean var5 = false;
      return !var4.F.isEmpty() && (!this.c || !this.s.contains(var4)) ? 27.0F + var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var4.F, 9.0F) + 12.0F : 28.0F;
   }

   private void X(long var1, dev.purxiy.ui.canvas.UiCanvas var3, dev.purxiy.gfx.GfxAlphaDepth var4, float var5) {
      float var41 = 0.0F;
      float var47 = 0.0F;
      float var49 = 0.0F;
      long var6 = var1 ^ 26675305649661L;
      long var8 = var1 ^ 43224292025620L;
      float var11 = this.a[0] + this.a[2] / 2.0F;
      boolean var10 = false;
      float var12 = this.D - 22.0F - 34.0F - 8.0F - 24.0F + var5;
      String var13 = this.X.note();
      if (var13 != null) {
         float var36 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 8.5F);
         float var37 = var36 + 40.0F;
         float var38 = var11 - var37 / 2.0F;
         this.v(var4, var38, var12, var37, var8);
         int var50 = 128972880 + 4349;
         int var52 = -128972880 + -3997;
         int var55 = (int)var1;
         var4.icon("info", var38 + 16.0F, var12 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var38 + 28.0F, var12 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var40;
         label133: {
            RipplePlay var10000 = this;
            if (!var10) {
               if (this.g >= 0.0) {
                  var40 = this.y;
                  break label133;
               }

               var10000 = this;
            }

            var40 = var10000.X.timeline();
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
                  var17[var19] = 12.0F + var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((RippleSounds.j)var14.get(var19)).label(), 8.5F);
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
               RipplePlay var42 = this;
               if (!var10) {
                  if (this.P.value() <= 0.0F) {
                     var43 = this.P.snap(var39).value();
                     break label117;
                  }

                  var42 = this;
               }

               var43 = var42.P.target(var39).update(var3.dt);
            }

            float var20 = var43;
            float var21 = var11 - var20 / 2.0F;
            this.E[0] = var21;
            this.E[1] = var12;
            this.E[2] = var20;
            this.E[3] = 24.0F;
            this.v(var4, var21, var12, var20, var8);
            float var22 = var12 + 12.0F;
            double var44 = this.g;
            if (!var10) {
               var44 = this.g >= 0.0 ? C - this.g : -1.0;
            }

            double var23 = var44;
            float var25 = var11 - var18 / 2.0F;
            int var26 = 0;

            while (var26 < var15) {
               RippleSounds.j var27 = (RippleSounds.j)var14.get(var26);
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

                     if (var46 < this.W.length) {
                        var47 = (float)(C - this.W[var26]);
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
                        RippleSounds.j var32 = (RippleSounds.j)var14.get(var26 - 1);
                        float var33 = var25 - var16 + 3.0F;
                        var49 = var25;
                        if (var10) {
                           break label95;
                        }

                        float var34 = var25 - 3.0F;
                        float var10002 = var22 - 0.5F;
                        float var10003 = var34 - var33;
                        short var10005 = 1937;
                        long var10006 = 6903683356887603429L ^ var1;
                        var4.rect(var33, var10002, var10003, 1.0F, 587202559);
                        if (var23 >= (double)var32.at()) {
                           float var35 = K((float)((var23 - (double)var32.at()) / (double)Math.max(0.05F, var27.at() - var32.at())), var6);
                           var4.rect(var33, var22 - 0.75F, (var34 - var33) * var35, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.85F));
                        }
                     }

                     var49 = var30;
                  }

                  float var60;
                  var48 = (var60 = var49 - 0.01F) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1);
               }

               if (var48 > 0) {
                  var4.glowCircle(var31, var22, 3.5F + 3.0F * var30, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F * var30));
               }

               float var53 = 3.0F + 1.2F * var30;
               int var10004 = var28;
               if (!var10) {
                  if (var28 != 0) {
                     var10004 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, -1, 0.5F * var30);
                  } else {
                     short var56 = 22733;
                     long var57 = 4548439849974335396L ^ var1;
                     var10004 = 1090519039;
                  }
               }

               var4.circle(var31, var22, var53, var10004);
               FontResource var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               String var51 = var27.label();
               var53 = var25 + 7.0F + 5.0F;
               int var58 = var28;
               if (!var10) {
                  var58 = var28 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var4.text(var10001, var51, var53, var22, 8.5F, var58, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               var25 += var17[var26] + var16;
               var26++;
               if (var10) {
                  break;
               }
            }
         }
      }
   }

   private void v(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, long var5) {
      short var10010 = 16748;
      long var10011 = 3650457437642750724L ^ var5;
      var1.shadow(var2, var3, var4, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1342177280);
      short var10006 = 7965;
      long var10007 = 8582853885621380449L ^ var5;
      var1.roundRect(var2, var3, var4, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-703525600));
      short var7 = 6584;
      long var10008 = 8252198306510676951L ^ var5;
      var1.roundRectOutline(var2, var3, var4, 24.0F, 12.0F, 1.0F, 452984831);
   }

   private void Z(char var1, dev.purxiy.ui.canvas.UiCanvas var2, dev.purxiy.gfx.GfxAlphaDepth var3, float var4, int var5, float var6, char var7) {
      long var8;
      long var10;
      int var10000;
      label64: {
         var8 = (long)var1 << 48 | (long)var5 << 32 >>> 16 | (long)var7 << 48 >>> 48;
         var10 = var8 ^ 122444150614875L;
         boolean var12 = ((false));
         label55:
         if (this.Q) {
            var10000 = ((this.U) ? 1 : 0);
            boolean var10001 = false;
            if (var1 >= 0) {
               if (true) {
                  if (this.U) {
                     break label55;
                  }

                  var10000 = ((dev.purxiy.features.ripple.RippleHelper_C.settled()) ? 1 : 0);
               }

               var10001 = false;
            }

            if (var1 >= 0) {
               if (!var10001) {
                  if (var10000 == 0) {
                     break label55;
                  }

                  double var21;
                  var10000 = (var21 = this.e - 0.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
               }

               var10001 = false;
            }

            if (var10001) {
               break label64;
            }

            if (var10000 < 0 || C - this.e < 9.0) {
               var10000 = 1;
               break label64;
            }
         }

         var10000 = 0;
      }

      int var13 = var10000;
      float var14 = this.K.target(var13 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt) * 0.6F);
      float var22;
      var10000 = (var22 = var14 - 0.01F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
      if (var1 >= 0) {
         if (var10000 <= 0) {
            return;
         }

         var10000 = 926402760 + 32331;
      }

      String var15 = a(var10000, -926402760 + -26484, (int)var8);
      float var16 = var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var15, 8.5F);
      float var17 = var16 + 40.0F;
      float var18 = 22.0F - (1.0F - var14) * 6.0F;
      float var19 = Math.max(var4, (var4 + this.k - 16.0F) / 2.0F - var17 / 2.0F);
      var3.pushAlpha(var14 / Math.max(var6, 0.01F) * var6);
      this.v(var3, var19, var18, var17, var10);
      var3.icon(a(926402760 + 32328, 926402760 + (char)-26305, (int)var8), var19 + 16.0F, var18 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
      var3.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var15, var19 + 28.0F, var18 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var3.popAlpha();
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 3415839266275L;
      long var6 = var4 ^ 72230932772742L;
      if (!this.Q) {
         return false;
      } else if (this.a[2] > 0.0F && f(var6, this.a, var1, var2)) {
         if (var3 == 0) {
            for (RipplePlay.Inner_v var9 : this.N()) {
               if (f(var6, var9.W, var1, var2) && (var9 != this.b || dev.purxiy.features.ripple.RippleHelper_C.moved())) {
                  var9.l.snap(1.0F).target(0.0F);
                  var9.L.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var8 = System.currentTimeMillis();
         if (var3 == 0 && var8 - this.O < 320L) {
            this.O = 0L;
            if (dev.purxiy.features.ripple.RippleHelper_C.moved()) {
               dev.purxiy.features.ripple.RippleHelper_C.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.O = var8;
            this.S = true;
            this.M = var1;
            this.m = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.S) {
         float var3 = var1 - this.M;
         float var4 = var2 - this.m;
         this.M = var1;
         this.m = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.ripple.RippleHelper_C.drag(var3, var4);
            this.U = true;
            this.O = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.S = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.Q && var3 != 0.0) {
         dev.purxiy.features.ripple.RippleHelper_C.zoom(var3);
         this.U = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 94925238039621L;
      long var10001 = var2 ^ 54525151032725L;
      int var4 = (int)((var2 ^ 54525151032725L) >>> 32);
      int var5 = (int)((var2 ^ 54525151032725L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      if (!this.Q) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.l.l.snap(1.0F).target(0.0F);
               this.t(var4, (short)var5, (short)var6);
               return true;
            case 76:
               this.B.L.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static RipplePlay current() {
      return L;
   }

   String describe() {
      long var1 = 55419396545315L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.x.id(), this.Q, this.p, null, null, null, null};
      String var10005;
      if (this.g >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", C - this.g);
      } else {
         int var4 = -1433512590 - -1968;
         int var5 = -1433512590 + -7299;
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.f;
      var3[5] = C;
      var3[6] = dev.purxiy.features.ripple.RippleHelper_C.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean f(long var0, float[] var2, float var3, float var4) {
      boolean var5 = false;
      if (var2[2] > 0.0F) {
         float var10000 = var3;
         float[] var10001 = var2;
         byte var10002 = 0;
         boolean var10003 = false;
         if (var0 >= 0L) {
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

         if (!var10003) {
            if (!(var10000 <= var10001[var10002] + var2[2])) {
               return false;
            }

            var10000 = var4;
            var10001 = var2;
            var10002 = 1;
         }

         if (var10000 >= var10001[var10002] && var4 <= var2[1] + var2[3]) {
            return true;
         }
      }

      return false;
   }

   private static float K(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static void closeOwned() {
      long var0 = 18972681772424L;
      long var2 = var0 ^ 15528243542711L;
      if (L != null) {
         L.e(true, var2);
      }

      dev.purxiy.features.ripple.RippleHelper_C.reset();
      A.clear();
      j.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "ï\u001d\u0084\u001a3gÍÇ,\u0004t\u009eU\u0013\u0004\u0015n]\r\u0006»\u0090ââ\u009a+\f´vÅ·`\u0081k¢H\u0014\u008cñ\u0007q\u0092ñ@Þ\u001bÙ\u0005ç_vµ,<}\u0012îhÉ$\u0018äê+¤T\u001b4WjÕB[ë\u0012ëµ¹ÖT\u0097\u0015,l\u0014\u009eLï\u001a/{¤I\u009c\u0087 \u0090DÑÚÉ\u0018P\u0000¯¥ÏÜ\u0085\u0002?B_G\u0005+È0°ø\u0002\u0092\u0017\u0004\u0081/R\t@Ò×\u0017ùÏ\u000e\u0083\u0092ñùè\u0096q\u0084ñÝ\u0097\u000f\r¬X\u008f`p#\tápå\u008f\u009d<¸\u0093Þ°î\u0019'\u0083¹Eß§P\u0015ªÛ/> Ã:º¦I/\rß\tú Âô\u0004\u008fÚ»ñ\u0004\u0019hpØ\u0003\u000eD½\u0004×å¸\u0003\u0005Çòz\u0080$-_PWØCÄ\bç\u0095\u0089¨Ó\b\u0000«\u009f=ò\u0096?\"¥a}÷puÒ\t§î Í¾\u0002\u00160º3.âV\u000fî\"\n\u0001È\u0088¢ß²\u001du'6\f\u0016\u0003\u0091\u0019êT:\u0018bCÉ\u001b\u0004hôor\u0006=\u001f\u000b\u0017>\u0091\n\u0093\u008cÚ*\u0095£TW\u000er\u0003Ðmf\n\u001e\u0092ºëôY5\u0000;\u0000";
      int var14 = "ï\u001d\u0084\u001a3gÍÇ,\u0004t\u009eU\u0013\u0004\u0015n]\r\u0006»\u0090ââ\u009a+\f´vÅ·`\u0081k¢H\u0014\u008cñ\u0007q\u0092ñ@Þ\u001bÙ\u0005ç_vµ,<}\u0012îhÉ$\u0018äê+¤T\u001b4WjÕB[ë\u0012ëµ¹ÖT\u0097\u0015,l\u0014\u009eLï\u001a/{¤I\u009c\u0087 \u0090DÑÚÉ\u0018P\u0000¯¥ÏÜ\u0085\u0002?B_G\u0005+È0°ø\u0002\u0092\u0017\u0004\u0081/R\t@Ò×\u0017ùÏ\u000e\u0083\u0092ñùè\u0096q\u0084ñÝ\u0097\u000f\r¬X\u008f`p#\tápå\u008f\u009d<¸\u0093Þ°î\u0019'\u0083¹Eß§P\u0015ªÛ/> Ã:º¦I/\rß\tú Âô\u0004\u008fÚ»ñ\u0004\u0019hpØ\u0003\u000eD½\u0004×å¸\u0003\u0005Çòz\u0080$-_PWØCÄ\bç\u0095\u0089¨Ó\b\u0000«\u009f=ò\u0096?\"¥a}÷puÒ\t§î Í¾\u0002\u00160º3.âV\u000fî\"\n\u0001È\u0088¢ß²\u001du'6\f\u0016\u0003\u0091\u0019êT:\u0018bCÉ\u001b\u0004hôor\u0006=\u001f\u000b\u0017>\u0091\n\u0093\u008cÚ*\u0095£TW\u000er\u0003Ðmf\n\u001e\u0092ºëôY5\u0000;\u0000"
         .length();
      char var11 = '\t';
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
                     case 0 -> 5;
                     case 1 -> 104;
                     case 2 -> 64;
                     case 3 -> 85;
                     case 4 -> 72;
                     case 5 -> 100;
                     default -> 56;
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
                     v = var15;
                     w = new String[27];
                     long var2 = 55348445649016L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "éêÌo\u008f:\u0002ov\u001dÍÐ¸AtÄ¢äÓ7\u0081õ.\u001br\t÷b\u0015>\f9:÷&\u0017&\u0000\u009f^ïä?l^Ì\t7\"nZÅÂï·ì³©\u008b\u0012\u0091\u0001sa\u0089sVHµÛ\u0006Ì¡ò7\u001d¤cú¯ L\u000bZ£N\u0095Æ?$î|\u0001ó0\u009c\u0002¿À¾M¢i\u001a\u009d\u0082\u0007Ó\u009bÎ°=4\u0017³i\u0001¨\u009c<h\u001b/Ê\u0085mÐ\u0012";
                     int var7 = "éêÌo\u008f:\u0002ov\u001dÍÐ¸AtÄ¢äÓ7\u0081õ.\u001br\t÷b\u0015>\f9:÷&\u0017&\u0000\u009f^ïä?l^Ì\t7\"nZÅÂï·ì³©\u008b\u0012\u0091\u0001sa\u0089sVHµÛ\u0006Ì¡ò7\u001d¤cú¯ L\u000bZ£N\u0095Æ?$î|\u0001ó0\u009c\u0002¿À¾M¢i\u001a\u009d\u0082\u0007Ó\u009bÎ°=4\u0017³i\u0001¨\u009c<h\u001b/Ê\u0085mÐ\u0012"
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
                                    z = var8;
                                    H = new Integer[18];
                                    long var44 = 55348445649208L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    r = var0;
                                    A = new IdentityHashMap<>();
                                    j = new ArrayList<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "·x\u0004n\u008b2ï|\u0088\u000fN\u0000\u009d6Úr";
                                 var7 = "·x\u0004n\u008b2ï|\u0088\u000fN\u0000\u009d6Úr".length();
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

                  var12 = "NÉU\u0000\u008a\b\u0091$\u0004h)Ï±";
                  var14 = "NÉU\u0000\u008a\b\u0091$\u0004h)Ï±".length();
                  var11 = '\b';
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -31224) & 65535;
      if (w[var3] == null) {
         char[] var4 = v[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 54;
            case 1 -> 129;
            case 2 -> 109;
            case 3 -> 173;
            case 4 -> 154;
            case 5 -> 124;
            case 6 -> 191;
            case 7 -> 70;
            case 8 -> 222;
            case 9 -> 86;
            case 10 -> 170;
            case 11 -> 226;
            case 12 -> 19;
            case 13 -> 144;
            case 14 -> 133;
            case 15 -> 47;
            case 16 -> 64;
            case 17 -> 2;
            case 18 -> 106;
            case 19 -> 9;
            case 20 -> 111;
            case 21 -> 112;
            case 22 -> 4;
            case 23 -> 96;
            case 24 -> 171;
            case 25 -> 14;
            case 26 -> 248;
            case 27 -> 200;
            case 28 -> 219;
            case 29 -> 215;
            case 30 -> 151;
            case 31 -> 183;
            case 32 -> 199;
            case 33 -> 218;
            case 34 -> 192;
            case 35 -> 185;
            case 36 -> 8;
            case 37 -> 229;
            case 38 -> 78;
            case 39 -> 161;
            case 40 -> 71;
            case 41 -> 46;
            case 42 -> 145;
            case 43 -> 163;
            case 44 -> 17;
            case 45 -> 107;
            case 46 -> 212;
            case 47 -> 243;
            case 48 -> 172;
            case 49 -> 143;
            case 50 -> 236;
            case 51 -> 95;
            case 52 -> 237;
            case 53 -> 98;
            case 54 -> 241;
            case 55 -> 73;
            case 56 -> 223;
            case 57 -> 116;
            case 58 -> 207;
            case 59 -> 204;
            case 60 -> 127;
            case 61 -> 203;
            case 62 -> 90;
            case 63 -> 119;
            case 64 -> 35;
            case 65 -> 16;
            case 66 -> 120;
            case 67 -> 228;
            case 68 -> 254;
            case 69 -> 214;
            case 70 -> 43;
            case 71 -> 117;
            case 72 -> 22;
            case 73 -> 3;
            case 74 -> 1;
            case 75 -> 167;
            case 76 -> 5;
            case 77 -> 196;
            case 78 -> 24;
            case 79 -> 38;
            case 80 -> 159;
            case 81 -> 80;
            case 82 -> 193;
            case 83 -> 94;
            case 84 -> 251;
            case 85 -> 121;
            case 86 -> 75;
            case 87 -> 208;
            case 88 -> 56;
            case 89 -> 164;
            case 90 -> 166;
            case 91 -> 165;
            case 92 -> 92;
            case 93 -> 105;
            case 94 -> 48;
            case 95 -> 93;
            case 96 -> 58;
            case 97 -> 44;
            case 98 -> 29;
            case 99 -> 253;
            case 100 -> 83;
            case 101 -> 67;
            case 102 -> 216;
            case 103 -> 76;
            case 104 -> 74;
            case 105 -> 102;
            case 106 -> 97;
            case 107 -> 51;
            case 108 -> 6;
            case 109 -> 72;
            case 110 -> 41;
            case 111 -> 125;
            case 112 -> 252;
            case 113 -> 220;
            case 114 -> 147;
            case 115 -> 62;
            case 116 -> 15;
            case 117 -> 157;
            case 118 -> 240;
            case 119 -> 84;
            case 120 -> 33;
            case 121 -> 242;
            case 122 -> 132;
            case 123 -> 235;
            case 124 -> 169;
            case 125 -> 134;
            case 126 -> 178;
            case 127 -> 217;
            case 128 -> 138;
            case 129 -> 153;
            case 130 -> 255;
            case 131 -> 135;
            case 132 -> 231;
            case 133 -> 162;
            case 134 -> 244;
            case 135 -> 160;
            case 136 -> 7;
            case 137 -> 210;
            case 138 -> 50;
            case 139 -> 213;
            case 140 -> 181;
            case 141 -> 20;
            case 142 -> 180;
            case 143 -> 190;
            case 144 -> 195;
            case 145 -> 146;
            case 146 -> 232;
            case 147 -> 103;
            case 148 -> 55;
            case 149 -> 182;
            case 150 -> 227;
            case 151 -> 211;
            case 152 -> 91;
            case 153 -> 115;
            case 154 -> 36;
            case 155 -> 221;
            case 156 -> 23;
            case 157 -> 139;
            case 158 -> 89;
            case 159 -> 39;
            case 160 -> 59;
            case 161 -> 61;
            case 162 -> 158;
            case 163 -> 87;
            case 164 -> 234;
            case 165 -> 140;
            case 166 -> 69;
            case 167 -> 189;
            case 168 -> 230;
            case 169 -> 26;
            case 170 -> 32;
            case 171 -> 77;
            case 172 -> 206;
            case 173 -> 136;
            case 174 -> 99;
            case 175 -> 123;
            case 176 -> 0;
            case 177 -> 198;
            case 178 -> 184;
            case 179 -> 27;
            case 180 -> 40;
            case 181 -> 37;
            case 182 -> 141;
            case 183 -> 152;
            case 184 -> 57;
            case 185 -> 197;
            case 186 -> 205;
            case 187 -> 155;
            case 188 -> 11;
            case 189 -> 201;
            case 190 -> 175;
            case 191 -> 137;
            case 192 -> 249;
            case 193 -> 45;
            case 194 -> 126;
            case 195 -> 31;
            case 196 -> 209;
            case 197 -> 239;
            case 198 -> 12;
            case 199 -> 18;
            case 200 -> 187;
            case 201 -> 88;
            case 202 -> 52;
            case 203 -> 25;
            case 204 -> 177;
            case 205 -> 149;
            case 206 -> 225;
            case 207 -> 128;
            case 208 -> 168;
            case 209 -> 79;
            case 210 -> 142;
            case 211 -> 42;
            case 212 -> 188;
            case 213 -> 10;
            case 214 -> 247;
            case 215 -> 65;
            case 216 -> 233;
            case 217 -> 63;
            case 218 -> 194;
            case 219 -> 186;
            case 220 -> 250;
            case 221 -> 114;
            case 222 -> 118;
            case 223 -> 179;
            case 224 -> 176;
            case 225 -> 202;
            case 226 -> 13;
            case 227 -> 131;
            case 228 -> 28;
            case 229 -> 104;
            case 230 -> 101;
            case 231 -> 130;
            case 232 -> 66;
            case 233 -> 110;
            case 234 -> 174;
            case 235 -> 82;
            case 236 -> 21;
            case 237 -> 30;
            case 238 -> 224;
            case 239 -> 108;
            case 240 -> 246;
            case 241 -> 34;
            case 242 -> 81;
            case 243 -> 60;
            case 244 -> 148;
            case 245 -> 245;
            case 246 -> 53;
            case 247 -> 100;
            case 248 -> 113;
            case 249 -> 238;
            case 250 -> 85;
            case 251 -> 68;
            case 252 -> 156;
            case 253 -> 150;
            case 254 -> 49;
            default -> 122;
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

         w[var3] = new String(var4).intern();
      }

      return w[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20518;
      if (H[var3] == null) {
         H[var3] = (int)(z[var3] ^ var1);
      }

      return H[var3];
   }

   private static record Inner_u(double F, Consumer<class_746> r) {
      public double at() {
         return this.F;
      }

      public Consumer<class_746> action() {
         return this.r;
      }
   }

   private static final class Inner_v {
      final String F;
      final String X;
      final Runnable L;
      final float[] W = new float[4];
      final AssetHelper_O C = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final AssetHelper_O l = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      Inner_v(String var1, String var2, Runnable var3) {
         this.F = var1;
         this.X = var2;
         this.L = var3;
      }
   }
}
