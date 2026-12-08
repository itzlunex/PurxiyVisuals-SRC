package dev.purxiy.features.glass;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricListener_W;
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

public final class GlassPlay implements dev.purxiy.ui.screen.ScreenListener_T {
   private static final float N = 34.0F;
   private static final float H = 24.0F;
   private static final long x;
   private static final float f = 0.9F;
   private static final float h = 0.25F;
   private static final float p = 0.55F;
   private static final Map<dev.purxiy.loader.fabric.module.FeatureModule, GlassPlay> j;
   @Nullable
   private static GlassPlay X;
   private static final List<GlassPlay.Inner_d> M;
   private static double q;
   private static long s;
   private final dev.purxiy.loader.fabric.module.FeatureModule I;
   private final GlassSounds w;
   private boolean d;
   private boolean G;
   private boolean O;
   private boolean P;
   private double i;
   private int k;
   private double E;
   private List<GlassSounds.v> U;
   private double e;
   private float V;
   private int K;
   private final double[] Z;
   private boolean D;
   private final GlassPlay.Inner_z t;
   private final GlassPlay.Inner_z W;
   private GlassPlay.Inner_z F;
   private GlassPlay.Inner_z S;
   private final List<GlassPlay.Inner_z> A;
   private final float[] o;
   private final float[] Q;
   private boolean r;
   private final AssetHelper_O b;
   private final AssetHelper_O c;
   private final AssetHelper_O z;
   private final AssetHelper_O L;
   private float y;
   private float R;
   private float C;
   private boolean m;
   private float n;
   private float Y;
   private long B;
   private boolean v;
   private final Object u;
   public static boolean J;
   private static final String[] a;
   private static final String[] g;
   private static final long[] l;
   private static final Integer[] T;

   private GlassPlay(dev.purxiy.loader.fabric.module.FeatureModule var1, long var2, GlassSounds var4) {
      super();

            int var1x = 0;
      int var2x = 0;
long var5 = var2 ^ 38864790276766L;
      long var10001 = var2 ^ 44170523161978L;
      int var7 = (int)((var2 ^ 44170523161978L) >>> 56);
      int var8 = (int)((var2 ^ 44170523161978L) << 8 >>> 32);
      int var9 = (int)(var10001 << 40 >>> 40);
      var10001 = var2 ^ 81814043997246L;
      int var10 = (int)((var2 ^ 81814043997246L) >>> 32);
      int var11 = (int)((var2 ^ 81814043997246L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var2 ^ 63520376623500L;

      this.i = -1.0;
      this.E = -1.0;
      this.U = List.of();
      this.e = -1.0;
      this.V = 1.0F;
      short var10002 = 9905;
      long var10003 = 917281325264880545L ^ var2;
      this.Z = new double[16];
      this.A = new ArrayList<>();
      this.o = new float[4];
      this.Q = new float[4];
      this.b = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.c = new AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.z = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.L = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.u = new Object();
      this.I = var1;
      this.w = var4;
      this.t = new GlassPlay.Inner_z("Play", "play", () -> this.u(2L));
      this.W = new GlassPlay.Inner_z("Loop", "repeat", () -> {
         long var3;
         String var6;
         label40: {
            var3 = var5 ^ 5397765235149L;
            boolean var5x = ((false));
            this.D = !this.D;
            int var10000 = ((this.D) ? 1 : 0);
            if (var5 >= 1L) {
               if (this.D) {
                  var6 = a(105642420 - 19395, 105642420 - 9284, (int)var5);
                  break label40;
               }

               var10000 = 105642420 - 19390;
            }

            var6 = a(var10000, 105642420 - 3142, (int)var5);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var6);
         GlassPlay var7x = this;
         boolean var10001x = false;
         if (var5 > 0L) {
            if (true) {
               if (!this.D) {
                  return;
               }

               var7x = this;
            }

            var10001x = false;
         }

         if (!var10001x) {
            if (!(var7x.e < 0.0)) {
               return;
            }

            var7x = this;
         }

         var7x.u(var3);
      });
      Iterator var18 = var4.b.iterator();
      boolean var17 = false;

      while (true) {
         if (var18.hasNext()) {
            GlassSounds.Inner_j var19 = (GlassSounds.Inner_j)var18.next();
            this.A.add(new GlassPlay.Inner_z(var19.label(), var19.icon(), () -> {
               long var5x = (long)var1x << 56 | (long)var8 << 32 >>> 8 | (long)var9 << 40 >>> 40;
               long var7x = var5x ^ 50807351872119L;
               this.f(var19, var7x);
            }));
            if (var17) {
               break;
            }

            if (!var17) {
               continue;
            }
         }

         this.F = new GlassPlay.Inner_z("", "rotate-ccw", () -> {
            int var10000 = -1858834740 + -((char)-2095);
            dev.purxiy.features.glass.GlassHelper_H.resetView();
            int var10001x = -1858834740 + -((char)-1076);
            int var10002x = (int)var13;
            dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
         });
         int var21 = -330296400 + -((char)-21443);
         this.S = new GlassPlay.Inner_z("Done", "check", () -> {
            int var3 = 0;
            long var4x = (long)var10 << 32 | (long)var2x << 48 >>> 32 | (long)var3 << 48 >>> 48;
            this.O = true;
            dev.purxiy.loader.fabric.FabricListener_W.play(a(1028244150 - (char)-4249, 1028113080 + (char)-16802, (int)var4x));
         });
         break;
      }
   }

   @Nullable
   public static GlassPlay of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 39044240693629L;
      long var3 = var1 ^ 12968089073998L;
      GlassPlay var5 = j.get(var0);
      if (var5 == null) {
         GlassSounds var6 = dev.purxiy.features.glass.GlassSounds.of(var0);
         if (var6 == null) {
            return null;
         }

         var5 = new GlassPlay(var0, var3, var6);
         j.put(var0, var5);
      }

      return var5;
   }

   static boolean showing(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      GlassPlay var1 = X;
      return var1 != null && var1.I == var0 && var1.G;
   }

   static void later(float var0, Consumer<class_746> var1) {
      M.add(new GlassPlay.Inner_d(q + (double)var0, var1));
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
         && (X == null || X == this || !X.G);
   }

   @Override
   public dev.purxiy.ui.screen.ScreenListener_T.q dock() {
      return dev.purxiy.ui.screen.ScreenListener_T.q.RIGHT;
   }

   @Override
   public boolean keepsWorldRunning() {
      return true;
   }

   @Override
   public void setOpen(boolean var1) {
      long var2 = 133806112620411L;
      long var4 = var2 ^ 134214332257774L;
      long var10001 = var2 ^ 133958332452541L;
      int var6 = (int)((var2 ^ 133958332452541L) >>> 32);
      int var7 = (int)((var2 ^ 133958332452541L) << 32 >>> 40);
      int var8 = (int)(var10001 << 56 >>> 56);
      class_310 var9 = class_310.method_1551();
      if (var1 != this.d) {
         this.d = var1;
         this.m = false;
         if (var1) {
            if (X != null && X != this) {
               X.y(var4, true);
            }

            X = this;
            if (!this.G) {
               this.G = true;
            }

            dev.purxiy.features.glass.GlassHelper_H.open();
            this.P = false;
            this.i = -1.0;
            this.k = this.k(var6, var7, (byte)var8);
            this.E = -1.0;
            this.v = false;
            this.b.snap(0.0F);
            this.z.snap(0.0F);
            this.n();
         } else {
            this.n();
            M.clear();
            this.D = false;
            dev.purxiy.features.glass.GlassHelper_H.close(ModuleBridge.currentOwner() == null);
            if (var9.field_1724 != null) {
               this.w.closed(var9.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.O;
      this.O = false;
      return var1;
   }

   private void y(long var1, boolean var3) {
      GlassPlay var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.d) {
               var10000 = var3;
               var10001 = false;
               if (var1 < 0L) {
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

                     if (this.d) {
                        this.d = false;
                        this.n();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.w.closed(var5.field_1724);
                        }

                        dev.purxiy.features.glass.GlassHelper_H.reset();
                     }
                  }

                  var6 = this;
               }

               var10001 = false;
            }

            if (var10001) {
               break label65;
            }

            var10000 = var6.G;
         }

         if (var10000) {
            this.G = false;
         }

         var6 = X;
      }

      if (var6 == this) {
         X = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 77382189569085L;
      long var3 = var1 ^ 76707809558184L;
      GlassPlay var5 = X;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.d && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.d && dev.purxiy.features.glass.GlassHelper_H.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.glass.GlassHelper_H.hurry();
            }

            if (!var5.d && !dev.purxiy.features.glass.GlassHelper_H.active()) {
               var5.y(var3, false);
            }
         } else {
            var5.y(var3, true);
         }
      }
   }

   private void u(long var1) {
      boolean var3 = false;
      class_310 var4 = class_310.method_1551();
      if (true) {
         if (var4.field_1724 != null && this.w.note() == null) {
            this.U = this.w.timeline();
            this.V = Math.max(0.5F, this.w.length());
            this.e = q;
            this.K = 0;
            int var5 = -978699690 - -20952;
            int var6 = -978699690 - -27027;
            int var7 = (int)var1;
            dev.purxiy.loader.fabric.FabricListener_W.play("SELECT", 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play("DENY");
      }
   }

   private void f(GlassSounds.Inner_j var1, long var2) {
      boolean var4 = false;
      class_310 var5 = class_310.method_1551();
      if (true) {
         if (var5.field_1724 != null && this.w.note() == null) {
            var1.action().accept(var5.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(a(775016910 + 1692, -775016910 + -116, (int)var2));
      }
   }

   private int k(int var1, int var2, byte var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56;
      int var7 = 1;
      boolean var6 = false;
      Iterator var8 = this.I.settings().iterator();

      int var12;
      while (true) {
         if (var8.hasNext()) {
            dev.purxiy.core.setting.Setting var9 = (dev.purxiy.core.setting.Setting)var8.next();

            try {
               var12 = var7;
               if (var3 <= 0) {
                  var12 = var7 * a(3445, 4484310663307966871L ^ var4);
                  if (var6) {
                     break;
                  }

                  var12 += var9.save().hashCode();
               }

               var7 = var12;
            } catch (RuntimeException var11) {
               var7 *= a(19564, 559711828290631821L ^ var4);
            }

            if (!var6) {
               continue;
            }
         }

         var12 = var7;
         break;
      }

      return var12;
   }

   private void n() {
      this.e = -1.0;
      this.K = 0;
      this.U = List.of();
   }
   private void Y(long var1) {
      double var33 = 0.0;
      GlassPlay var24 = null;
      byte var37 = 0;
      GlassPlay var28 = null;
      double var30 = 0.0;
      double var38 = 0.0;
      GlassPlay var31 = null;
      byte var39 = 0;
      long var10001 = var1 ^ 48839569799340L;
      int var3 = (int)((var1 ^ 48839569799340L) >>> 32);
      int var4 = (int)((var1 ^ 48839569799340L) << 32 >>> 40);
      int var5 = (int)(var10001 << 56 >>> 56);
      long var6 = var1 ^ 39535971025418L;
      long var9 = System.nanoTime();
      byte var8 = 0;
      float var11 = s == 0L ? 0.0F : Math.min(0.1F, (float)(var9 - s) / 1.0E9F);
      s = var9;
      q += (double)var11;
      class_746 var12 = class_310.method_1551().field_1724;
      if (var12 != null) {
         label317: {
            double var10000 = this.e;
            if (var8 == 0) {
               double var32 = 0.0;
               if (var1 >= 1L) {
                  if (!(this.e >= 0.0)) {
                     break label317;
                  }

                  var10000 = q;
                  var32 = this.e;
               }

               var10000 -= var32;
            }

            double var13 = var10000;

            label318: {
               while (true) {
                  if (this.K < this.U.size()) {
                     var10000 = (double)this.U.get(this.K).at();
                     if (var8 != 0) {
                        break;
                     }

                     var33 = var13;
                     if (var8 != 0) {
                        break label318;
                     }

                     if (var10000 <= var13) {
                        Object var19 = this;
                        if (var8 == 0) {
                           if (this.K < this.Z.length) {
                              this.Z[this.K] = q;
                           }

                           var19 = this.U.get(this.K++);
                        }

                        ((GlassSounds.v)var19).action().accept(var12);
                        if (var8 == 0) {
                           continue;
                        }
                     }
                  }

                  if (var1 < 0L) {
                     break label317;
                  }

                  var10000 = var13;
                  break;
               }

               var33 = (double)(this.V + (this.D ? 0.9F : 0.0F));
            }

            double var40;
            int var20 = (var40 = var10000 - var33) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
            byte var34 = var8;
            if (var1 > 1L) {
               if (var8 == 0) {
                  if (var20 < 0) {
                     break label317;
                  }

                  var20 = ((this.D) ? 1 : 0);
               }

               var34 = var8;
            }

            label280:
            if (var34 == 0) {
               if (var20 != 0) {
                  var20 = ((this.d) ? 1 : 0);
                  if (var8 != 0) {
                     break label280;
                  }

                  if (this.d) {
                     this.u(var6);
                     if (var8 == 0) {
                        break label317;
                     }
                  }
               }

               double var41;
               var20 = (var41 = var13 - ((double)this.V + 1.2)) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
            }

            if (var20 >= 0) {
               this.n();
            }
         }

         Iterator var15 = M.iterator();

         int var22;
         label269:
         while (true) {
            Object var21;
            if (var15.hasNext()) {
               var21 = var15.next();
            } else {
               var21 = this;
               if (var1 > 0L) {
                  var22 = this.k(var3, var4, (byte)var5);
                  break;
               }
            }

            do {
               GlassPlay.Inner_d var14 = (GlassPlay.Inner_d)var21;
               var22 = var8;
               if (var1 >= 1L) {
                  if (var8 == 0) {
                     double var42;
                     var22 = (var42 = var14.O - q) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                     if (var8 != 0) {
                        break label269;
                     }

                     if (var22 <= 0) {
                        var15.remove();
                        var14.L.accept(var12);
                        if (var8 == 0) {
                           continue label269;
                        }
                     } else if (var8 == 0) {
                        continue label269;
                     }
                  } else {
                     var14.L.accept(var12);
                     if (var8 == 0) {
                        continue label269;
                     }
                  }
               } else {
                  if (var8 != 0) {
                     break label269;
                  }

                  if (var8 <= 0) {
                     var15.remove();
                     var14.L.accept(var12);
                     if (var8 == 0) {
                        continue label269;
                     }
                  } else if (var8 == 0) {
                     continue label269;
                  }
               }

               var21 = this;
            } while (var1 <= 0L);

            var22 = this.k(var3, var4, (byte)var5);
            break;
         }

         label230: {
            label229: {
               label324: {
                  label325: {
                     int var16 = var22;
                     var22 = var16;
                     int var35 = var8;
                     if (var1 > 0L) {
                        if (var8 != 0) {
                           break label325;
                        }

                        var35 = this.k;
                     }

                     if (var16 != var35) {
                        this.k = var16;
                        this.E = q;
                     }

                     var24 = this;
                     if (var8 != 0) {
                        break label324;
                     }

                     double var43;
                     var22 = (var43 = this.E - 0.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                  }

                  if (var22 >= 0) {
                     double var44;
                     var22 = (var44 = q - this.E - 0.55F) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                     if (var8 != 0) {
                        break label229;
                     }

                     if (var22 >= 0) {
                        label213: {
                           label327: {
                              this.E = -1.0;
                              double var26 = this.e;
                              if (var8 == 0) {
                                 double var36 = 0.0;
                                 if (var1 >= 1L) {
                                    if (!(this.e >= 0.0)) {
                                       break label327;
                                    }

                                    var26 = q;
                                    var36 = this.e;
                                 }

                                 var26 -= var36;
                              }

                              double var45;
                              var22 = (var45 = var26 - (double)this.V) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                              if (var8 != 0) {
                                 break label213;
                              }

                              if (var22 < 0) {
                                 var22 = 1;
                                 break label213;
                              }
                           }

                           var22 = 0;
                        }

                        int var17 = var22;
                        var24 = this;
                        if (var8 != 0) {
                           break label324;
                        }

                        label200:
                        if (this.d) {
                           var24 = this;
                           if (var8 != 0) {
                              break label324;
                           }

                           var22 = ((this.P) ? 1 : 0);
                           if (var1 > 0L) {
                              if (!this.P) {
                                 break label200;
                              }

                              var22 = var17;
                           }

                           var37 = var8;
                           if (var1 < 1L) {
                              break label230;
                           }

                           if (var8 != 0) {
                              break label229;
                           }

                           if (var22 == 0) {
                              var24 = this;
                              if (var8 != 0) {
                                 break label324;
                              }

                              if (this.w.note() == null) {
                                 this.u(var6);
                              }
                           }
                        }
                     }
                  }

                  var24 = this;
               }

               var22 = ((var24.d) ? 1 : 0);
            }

            var37 = var8;
         }

         if (var1 > 0L) {
            if (var37 == 0) {
               if (var22 == 0) {
                  return;
               }

               var22 = ((dev.purxiy.features.glass.GlassHelper_H.settled()) ? 1 : 0);
            }

            var37 = var8;
         }

         label330: {
            if (var37 == 0) {
               if (var22 == 0) {
                  return;
               }

               var28 = this;
               if (var8 != 0) {
                  break label330;
               }

               double var46;
               var22 = (var46 = this.i - 0.0) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
            }

            if (var22 < 0) {
               this.i = q;
            }

            var28 = this;
         }

         label162: {
            label332: {
               label160: {
                  label333: {
                     var22 = ((var28.P) ? 1 : 0);
                     if (var8 == 0) {
                        if (var28.P) {
                           return;
                        }

                        var30 = q;
                        var38 = this.i;
                        if (var1 <= 1L) {
                           break label160;
                        }

                        var30 = q - this.i;
                        if (var8 != 0) {
                           break label333;
                        }

                        double var47;
                        var22 = (var47 = var30 - 0.25) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
                     }

                     if (var22 < 0) {
                        return;
                     }

                     var31 = this;
                     var39 = var8;
                     if (var1 < 0L) {
                        break label162;
                     }

                     if (var8 != 0) {
                        break label332;
                     }

                     this.P = true;
                     var30 = this.e;
                  }

                  var38 = 0.0;
               }

               if (!(var30 < var38)) {
                  return;
               }

               var31 = this;
            }

            var39 = var8;
         }

         if (var39 == 0) {
            if (var31.w.note() != null) {
               return;
            }

            var31 = this;
         }

         var31.u(var6);
      }
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3) {
      long var4 = 8070768397309L;
      long var6 = var4 ^ 47673958744727L;
      long var8 = var4 ^ 56969904364345L;
      long var10 = var4 ^ 65513422618957L;
      long var10001 = var4 ^ 40449227183142L;
      int var12 = (int)((var4 ^ 40449227183142L) >>> 32);
      int var13 = (int)((var4 ^ 40449227183142L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var4 ^ 76098572966201L;
      this.Y(var6);
      GfxAlphaDepth var17 = var1.canvas;
      this.y = var3;
      this.R = var17.width();
      this.C = var17.height();
      float var18 = 16.0F;
      float var19 = Math.max(var18 + 200.0F, var3 - 16.0F);
      float var20 = (var18 + var19) / 2.0F;
      float var21 = 110.0F;
      dev.purxiy.features.glass.GlassHelper_H.frame(var20 / this.R * 2.0F - 1.0F, 1.0F - (this.C - var21) / this.C);
      float var22 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(R((dev.purxiy.features.glass.GlassHelper_H.progress() - 0.62F) / 0.38F, var10));
      float var23 = this.b.target(this.d ? var22 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.m) {
         var1.claim(this.u, dev.purxiy.ui.canvas.UiCanvas.e.MOVE);
      }

      if (var23 <= 0.01F) {
         this.o[2] = 0.0F;
      } else {
         var17.pushAlpha(var23);
         float var24 = (1.0F - var23) * 18.0F;
         this.J(var12, var1, var13, var17, var18, var19, var14, var24);
         this.S(var1, var17, var24, var8);
         this.k(var1, var17, var15, var18, var23);
         var17.popAlpha();
      }
   }

   private void J(int var1, dev.purxiy.ui.canvas.UiCanvas var2, int var3, GfxAlphaDepth var4, float var5, float var6, int var7, float var8) {
      GfxAlphaDepth var53 = null;
      boolean var38 = false;
      int var57 = 0;
      byte var58 = 0;
      boolean var59 = false;
      GfxAlphaDepth var61 = null;
      float var73 = 0.0F;
      byte var63 = 0;
      byte var66 = 0;
      long var9 = (long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var7 << 48 >>> 48;
      long var11 = var9 ^ 47970692598888L;
      long var13 = var9 ^ 1758469515800L;
      long var15 = var9 ^ 34481500706155L;
      long var10001 = var9 ^ 113745220218569L;
      int var17 = (int)((var9 ^ 113745220218569L) >>> 32);
      int var18 = (int)((var9 ^ 113745220218569L) << 32 >>> 48);
      int var19 = (int)(var10001 << 48 >>> 48);
      long var20 = var9 ^ 90433729190758L;
      String var23 = a(-828755610 + -22732, 828755610 + 31593, (int)var9);
      float var24 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var23, 9.5F);
      byte var22 = 0;
      List var25 = this.q();
      this.r = false;
      float var26 = this.l(var11, var4, var25);
      float var76;
      int var10000 = (var76 = 32.0F + var24 + var26 + 10.0F - (var6 - var5)) == 0.0F ? 0 : (var76 < 0.0F ? -1 : 1);
      if (var22 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var27;
      var27 = var10000;
      var10000 = var27;
      label343:
      if (var22 == 0) {
         if (var27 != 0) {
            float var77;
            var10000 = (var77 = 26.0F + var26 + 10.0F - (var6 - var5)) == 0.0F ? 0 : (var77 < 0.0F ? -1 : 1);
            if (var22 != 0) {
               break label343;
            }

            if (var10000 > 0) {
               this.r = true;
               var26 = this.l(var11, var4, var25);
            }
         }

         var10000 = var27;
      }

      float var28;
      float var30;
      float var31;
      label335: {
         float var32;
         label347: {
            var28 = var10000 != 0 ? 26.0F : 32.0F + var24;
            float var29 = var28 + var26 + 10.0F;
            var30 = Math.max(var5, (var5 + var6) / 2.0F - var29 / 2.0F);
            var31 = this.C - 22.0F - 34.0F + var8;
            this.o[0] = var30;
            this.o[1] = var31 - 24.0F - 8.0F;
            this.o[2] = var29;
            this.o[3] = 66.0F;
            var4.shadow(var30, var31, var29, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, a(1541, 1865417889819679984L ^ var9));
            var4.roundRect(var30, var31, var29, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(9653, 2163140656305667918L ^ var9)));
            var4.roundRectOutlineGradient(
               var30, var31, var29, 34.0F, 17.0F, 1.0F, 90.0F, a(11439, 862756984803653211L ^ var9), a(21113, 2889977431393110158L ^ var9)
            );
            var32 = var31 + 17.0F;
            float var33 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var2.time * 3.2F));
            if (var3 > 0) {
               var53 = var4;
               if (var22 != 0) {
                  break label347;
               }

               var4.glowCircle(var30 + 12.0F + 6.0F, var32, 3.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F * var33));
               var4.circle(var30 + 12.0F + 6.0F, var32, 3.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, var33));
            }

            if (var27 != 0) {
               break label335;
            }

            var53 = var4;
         }

         var53.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var23, var30 + 12.0F + 14.0F + 6.0F, var32, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      float var34;
      label325: {
         label348: {
            var34 = var30 + var28;
            double var54 = this.e;
            if (var22 == 0) {
               double var71 = 0.0;
               if (var3 >= 0) {
                  if (!(this.e >= 0.0)) {
                     break label348;
                  }

                  var54 = q;
                  var71 = this.e;
               }

               var54 -= var71;
            }

            double var78;
            var10000 = (var78 = var54 - (double)this.V) == 0.0 ? 0 : (var78 < 0.0 ? -1 : 1);
            if (var22 != 0) {
               break label325;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label325;
            }
         }

         var10000 = 0;
      }

      int var35 = var10000;
      float var36 = this.L.target(var35 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt));

      for (GlassPlay.Inner_z _f_var38 : (List<Inner_z>)var25) {
         Object var70 = null;
         label350: {
            float var39 = this.g(var17, _f_var38, var18, var19) ? 14.0F : 5.0F;
            byte var56 = var22;
            if (var3 > 0) {
               if (var22 != 0) {
                  break label350;
               }

               var56 = ((this.g(var17, _f_var38, var18, var19)) ? (byte)1 : (byte)0);
            }

            if (var56 != 0) {
               var4.rect(var34 + var39 / 2.0F - 0.5F, var31 + 9.0F, 1.0F, 16.0F, a(2824, 5505104102833115628L ^ var9));
            }

            var34 += var39;
         }

         float var40;
         float var41;
         float var42;
         label302: {
            var40 = this.T(var20, var4, _f_var38);
            var41 = 24.0F;
            var42 = var31 + (34.0F - var41) / 2.0F;
            _f_var38.S[0] = var34;
            _f_var38.S[1] = var42;
            _f_var38.S[2] = var40;
            _f_var38.S[3] = var41;
            if (_f_var38 == this.F) {
               var57 = ((dev.purxiy.features.glass.GlassHelper_H.moved()) ? 1 : 0);
               if (var22 != 0) {
                  break label302;
               }

               if (var57 == 0) {
                  var57 = 0;
                  break label302;
               }
            }

            var57 = 1;
         }

         byte var43;
         label295: {
            label351: {
               var43 = (byte)(var57);
               var58 = var43;
               byte var72 = var22;
               if (var7 > 0) {
                  if (var22 == 0) {
                     if (var43 == 0) {
                        break label351;
                     }

                     var58 = ((this.m) ? (byte)1 : (byte)0);
                  }

                  var72 = var22;
               }

               if (var3 >= 0) {
                  if (var72 == 0) {
                     if (var58 != 0) {
                        break label351;
                     }

                     var58 = ((var2.masked()) ? (byte)1 : (byte)0);
                  }

                  var72 = var22;
               }

               if (var7 > 0) {
                  if (var72 == 0) {
                     if (var58 != 0) {
                        break label351;
                     }

                     var58 = ((B(_f_var38.S, var2.mouseX, var2.mouseY, var13)) ? (byte)1 : (byte)0);
                  }

                  var72 = var22;
               }

               if (var72 != 0) {
                  break label295;
               }

               if (var58 != 0) {
                  var58 = 1;
                  break label295;
               }
            }

            var58 = 0;
         }

         byte var44 = var58;
         if (var44 != 0) {
            var2.claim(_f_var38, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float var45;
         label265: {
            var45 = _f_var38.w.target(var44 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt));
            float var46 = _f_var38.j.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var2.dt));
            var4.push();
            var4.scaleAround(1.0F - 0.05F * var46, var34 + var40 / 2.0F, var42 + var41 / 2.0F);
            if (_f_var38 == this.W) {
               var59 = this.D;
               if (var22 != 0) {
                  break label265;
               }

               if (this.D) {
                  var59 = ((1) != 0);
                  break label265;
               }
            }

            var59 = ((0) != 0);
         }

         byte var47;
         float var10002;
         float var10003;
         float var10004;
         label258: {
            label257: {
               label256: {
                  label352: {
                     label254: {
                        label353: {
                           var47 = ((var59) ? (byte)1 : (byte)0);
                           var10000 = var22;
                           if (var3 > 0) {
                              if (var22 == 0) {
                                 if (_f_var38 != this.t) {
                                    break label353;
                                 }

                                 var61 = var4;
                                 var73 = var34;
                                 var10002 = var42;
                                 var10003 = var40;
                                 var10004 = var41;
                                 if (var3 < 0) {
                                    break label258;
                                 }

                                 var4.glow(
                                    var34,
                                    var42,
                                    var40,
                                    var41,
                                    var41 / 2.0F,
                                    12.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var45 + 0.15F * var36)
                                 );
                                 var61 = var4;
                                 var73 = var34;
                                 if (var22 != 0) {
                                    break label257;
                                 }

                                 var4.roundRectGradient(
                                    var34,
                                    var42,
                                    var40,
                                    var41,
                                    var41 / 2.0F,
                                    0.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.88F + 0.12F * var45),
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.88F + 0.12F * var45)
                                 );
                              }

                              float var79;
                              var10000 = (var79 = var36 - 0.01F) == 0.0F ? 0 : (var79 < 0.0F ? -1 : 1);
                           }

                           if (var10000 <= 0) {
                              break label352;
                           }

                           double var62 = this.e;
                           if (var22 == 0) {
                              double var74 = 0.0;
                              if (var7 >= 0) {
                                 if (!(this.e >= 0.0)) {
                                    break label352;
                                 }

                                 var62 = q - this.e;
                                 var74 = (double)this.V;
                              }

                              var62 /= var74;
                           }

                           float var48 = R((float)var62, var15);
                           var63 = var22;
                           if (var3 <= 0) {
                              break label254;
                           }

                           var4.pushClip(var34, var42, var40, var41, var41 / 2.0F);
                           var4.rect(var34, var42, var40 * var48, var41, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.13F * var36));
                           var4.popClip();
                           if (var22 == 0) {
                              break label352;
                           }
                        }

                        var63 = var47;
                     }

                     label232: {
                        if (var7 > 0) {
                           if (var63 == 0) {
                              break label232;
                           }

                           var61 = var4;
                           if (var3 <= 0) {
                              break label256;
                           }

                           var4.roundRectGradient(
                              var34,
                              var42,
                              var40,
                              var41,
                              var41 / 2.0F,
                              0.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.7F + 0.2F * var45),
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.7F + 0.2F * var45)
                           );
                           var63 = var22;
                        }

                        if (var63 == 0) {
                           break label352;
                        }
                     }

                     var4.roundRect(
                        var34,
                        var42,
                        var40,
                        var41,
                        var41 / 2.0F,
                        dev.purxiy.gfx.GfxHelper_L.lerp(a(8299, 3690209685342419606L ^ var9), a(13840, 275670420279717102L ^ var9), var45)
                     );
                  }

                  var61 = var4;
               }

               var73 = var34;
            }

            var10002 = var42;
            var10003 = var40;
            var10004 = var41;
         }

         label364: {
            var61.roundRectOutline(
               var73,
               var10002,
               var10003,
               var10004,
               var41 / 2.0F,
               1.0F,
               dev.purxiy.gfx.GfxHelper_L.lerp(a(21053, 5052658362844121284L ^ var9), a(4034, 1355246605783749936L ^ var9), var45)
            );
            label213:
            if (_f_var38 != this.t) {
               var10000 = var47;
               byte var75 = var22;
               if (var3 > 0) {
                  if (var22 == 0) {
                     if (var47 != 0) {
                        break label213;
                     }

                     var10000 = var43;
                  }

                  var75 = var22;
               }

               if (var75 == 0) {
                  if (var10000 != 0) {
                     var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var45);
                     break label364;
                  }

                  var10000 = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var10000 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var10000, 0.6F);
               break label364;
            }

            var10000 = dev.purxiy.ui.theme.ThemePalette.TEXT;
         }

         label198: {
            label357: {
               int var51;
               label358: {
                  var51 = var10000;
                  var66 = var22;
                  if (var7 >= 0) {
                     if (var22 == 0) {
                        if (!_f_var38.H.isEmpty()) {
                           GlassPlay var67 = this;
                           if (var22 == 0) {
                              if (!this.r) {
                                 break label358;
                              }

                              var67 = this;
                           }

                           if (!var67.A.contains(_f_var38)) {
                              break label358;
                           }
                        }

                        var4.icon(_f_var38.e, var34 + var40 / 2.0F, var42 + var41 / 2.0F, 12.0F, var51);
                     }

                     var66 = var22;
                  }

                  if (var1 <= 0) {
                     break label198;
                  }

                  if (var66 == 0) {
                     break label357;
                  }
               }

               label180: {
                  label179: {
                     GlassPlay.Inner_z var68 = _f_var38;
                     if (var22 == 0) {
                        if (_f_var38 == this.t) {
                           float var80;
                           var10000 = (var80 = var36 - 0.5F) == 0.0F ? 0 : (var80 < 0.0F ? -1 : 1);
                           if (var7 < 0) {
                              break label179;
                           }

                           if (var10000 > 0) {
                              var10000 = -828755610 + -22757;
                              break label179;
                           }
                        }

                        var68 = _f_var38;
                     }

                     var70 = var68.e;
                     break label180;
                  }

                  var70 = a(var10000, -828755610 + -17365, (int)var9);
               }

               String var49 = (String)var70;
               int var50 = _f_var38 == this.S ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var45) : var51;
               var4.icon(var49, var34 + 11.0F + 5.5F, var42 + var41 / 2.0F, 11.0F, var50);
               var4.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  _f_var38.H,
                  var34 + 11.0F + 11.0F + 5.0F,
                  var42 + var41 / 2.0F,
                  9.0F,
                  var51,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
            }

            var4.pop();
            var66 = var22;
            var34 += var40;
         }

         if (var66 != 0) {
            break;
         }
      }
   }

   private List<GlassPlay.Inner_z> q() {
      ArrayList var1 = new ArrayList();
      var1.add(this.t);
      var1.add(this.W);
      var1.addAll(this.A);
      var1.add(this.F);
      var1.add(this.S);
      return var1;
   }

   private boolean g(int var1, GlassPlay.Inner_z var2, int var3, int var4) {
      boolean var7 = false;
      return var2 == this.t || var2 == this.F || !this.A.isEmpty() && var2 == this.A.getFirst();
   }

   private float l(long var1, GfxAlphaDepth var3, List var4) {
      long var10001 = var1 ^ 84466226012833L;
      int var5 = (int)((var1 ^ 84466226012833L) >>> 32);
      int var6 = (int)((var1 ^ 84466226012833L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 133722504058638L;
      float var11 = 0.0F;
      Iterator var12 = var4.iterator();
      boolean var10 = false;

      float var10000;
      while (true) {
         if (var12.hasNext()) {
            GlassPlay.Inner_z var13 = (GlassPlay.Inner_z)var12.next();
            var10000 = var11;
            if (var10) {
               break;
            }

            float var14 = this.T(var8, var3, var13);
            int var10002 = ((this.g(var5, var13, var6, var7)) ? 1 : 0);
            if (!var10) {
               var10002 = var10002 != 0 ? a(7905, 1517946551558850675L ^ var1) : 5;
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

   private float T(long var1, GfxAlphaDepth var3, GlassPlay.Inner_z var4) {
      boolean var5 = false;
      return !var4.H.isEmpty() && (!this.r || !this.A.contains(var4)) ? 27.0F + var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var4.H, 9.0F) + 12.0F : 28.0F;
   }

   private void S(dev.purxiy.ui.canvas.UiCanvas var1, GfxAlphaDepth var2, float var3, long var4) {
      float var42 = 0.0F;
      float var48 = 0.0F;
      float var50 = 0.0F;
      long var10001 = var4 ^ 139830837764774L;
      int var6 = (int)((var4 ^ 139830837764774L) >>> 48);
      int var7 = (int)((var4 ^ 139830837764774L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      long var9 = var4 ^ 9096180865652L;
      float var12 = this.o[0] + this.o[2] / 2.0F;
      boolean var11 = false;
      float var13 = this.C - 22.0F - 34.0F - 8.0F - 24.0F + var3;
      String var14 = this.w.note();
      if (var14 != null) {
         float var37 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var14, 8.5F);
         float var38 = var37 + 40.0F;
         float var39 = var12 - var38 / 2.0F;
         this.Q((char)var6, var2, var39, var13, var38, (short)var7, var8);
         int var52 = 1235334750 - (char)-24883;
         int var54 = -1235334750 - -((char)-31285);
         int var57 = (int)var4;
         var2.icon("info", var39 + 16.0F, var13 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var14, var39 + 28.0F, var13 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var41;
         label133: {
            GlassPlay var10000 = this;
            if (!var11) {
               if (this.e >= 0.0) {
                  var41 = this.U;
                  break label133;
               }

               var10000 = this;
            }

            var41 = var10000.w.timeline();
         }

         List var15 = var41;
         int var16 = var15.size();
         if (var16 != 0) {
            float var44 = 0.0F;
            float var17 = 18.0F;
            float[] var18 = new float[var16];
            float var19 = 0.0F;
            int var20 = 0;

            while (true) {
               if (var20 < var16) {
                  var18[var20] = 12.0F + var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((GlassSounds.v)var15.get(var20)).label(), 8.5F);
                  var42 = var19;
                  if (var11) {
                     break;
                  }

                  var19 += var18[var20] + (var20 > 0 ? var17 : 0.0F);
                  var20++;
                  if (!var11) {
                     continue;
                  }
               }

               var42 = var19 + 28.0F;
               break;
            }

            label117: {
               float var40 = var42;
               GlassPlay var43 = this;
               if (!var11) {
                  var44 = 0.0F;
                  if (this.c.value() <= 0.0F) {
                     var44 = this.c.snap(var40).value();
                     break label117;
                  }

                  var43 = this;
               }

               var44 = var43.c.target(var40).update(var1.dt);
            }

            float var21 = var44;
            float var22 = var12 - var21 / 2.0F;
            this.Q[0] = var22;
            this.Q[1] = var13;
            this.Q[2] = var21;
            this.Q[3] = 24.0F;
            this.Q((char)var6, var2, var22, var13, var21, (short)var7, var8);
            float var23 = var13 + 12.0F;
            double var45 = this.e;
            if (!var11) {
               var45 = this.e >= 0.0 ? q - this.e : -1.0;
            }

            double var24 = var45;
            float var26 = var12 - var19 / 2.0F;
            int var27 = 0;

            while (var27 < var16) {
               GlassSounds.v var28 = (GlassSounds.v)var15.get(var27);
               double var61;
               int var46 = (var61 = var24 - (double)var28.at()) == 0.0 ? 0 : (var61 < 0.0 ? -1 : 1);
               if (!var11) {
                  var46 = var46 >= 0 ? 1 : 0;
               }

               int var29;
               label107: {
                  label106: {
                     var29 = var46;
                     int var47 = var29;
                     if (!var11) {
                        if (var29 == 0) {
                           break label106;
                        }

                        var47 = var27;
                     }

                     if (var47 < this.Z.length) {
                        var48 = (float)(q - this.Z[var27]);
                        break label107;
                     }
                  }

                  var48 = 99.0F;
               }

               float var30 = var48;
               float var31 = var29 != 0 ? (float)Math.exp((double)(-var30 / 0.18F)) : 0.0F;
               float var32 = var26 + 3.5F;
               int var49 = var27;
               if (!var11) {
                  label95: {
                     if (var27 > 0) {
                        GlassSounds.v var33 = (GlassSounds.v)var15.get(var27 - 1);
                        var50 = var26 - var17 + 3.0F;
                        if (var11) {
                           break label95;
                        }

                        float var34 = var50;
                        float var35 = var26 - 3.0F;
                        float var10002 = var23 - 0.5F;
                        float var10003 = var35 - var34;
                        short var10005 = 5395;
                        long var10006 = 4381100249763184892L ^ var4;
                        var2.rect(var34, var10002, var10003, 1.0F, 587202559);
                        if (var24 >= (double)var33.at()) {
                           float var36 = R((float)((var24 - (double)var33.at()) / (double)Math.max(0.05F, var28.at() - var33.at())), var9);
                           var2.rect(var34, var23 - 0.75F, (var35 - var34) * var36, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.85F));
                        }
                     }

                     var50 = var31;
                  }

                  float var62;
                  var49 = (var62 = var50 - 0.01F) == 0.0F ? 0 : (var62 < 0.0F ? -1 : 1);
               }

               if (var49 > 0) {
                  var2.glowCircle(var32, var23, 3.5F + 3.0F * var31, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F * var31));
               }

               float var55 = 3.0F + 1.2F * var31;
               int var10004 = var29;
               if (!var11) {
                  if (var29 != 0) {
                     var10004 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, -1, 0.5F * var31);
                  } else {
                     short var58 = 3207;
                     long var59 = 662891773120158062L ^ var4;
                     var10004 = 1090519039;
                  }
               }

               var2.circle(var32, var23, var55, var10004);
               dev.purxiy.gfx.font.FontResource var51 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               String var53 = var28.label();
               var55 = var26 + 7.0F + 5.0F;
               int var60 = var29;
               if (!var11) {
                  var60 = var29 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var2.text(var51, var53, var55, var23, 8.5F, var60, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               var26 += var18[var27] + var17;
               var27++;
               if (var11) {
                  break;
               }
            }
         }
      }
   }

   private void Q(char var1, GfxAlphaDepth var2, float var3, float var4, float var5, short var6, int var7) {
      long var8 = (long)var1 << 48 | (long)var6 << 48 >>> 16 | (long)var7 << 32 >>> 32;
      var2.shadow(var3, var4, var5, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, a(18631, 2894433169800839053L ^ var8));
      var2.roundRect(var3, var4, var5, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(18583, 5210316708948361183L ^ var8)));
      var2.roundRectOutline(var3, var4, var5, 24.0F, 12.0F, 1.0F, a(10682, 8018680367373672166L ^ var8));
   }

   private void k(dev.purxiy.ui.canvas.UiCanvas var1, GfxAlphaDepth var2, long var3, float var5, float var6) {
      int var7;
      int var8;
      int var9;
      int var10000;
      label49: {
         long var10001 = var3 ^ 10765971529894L;
         var7 = (int)((var3 ^ 10765971529894L) >>> 48);
         var8 = (int)((var3 ^ 10765971529894L) << 16 >>> 48);
         var9 = (int)(var10001 << 32 >>> 32);
         boolean var10 = false;
         label39:
         if (this.d && !this.v) {
            var10000 = ((dev.purxiy.features.glass.GlassHelper_H.settled()) ? 1 : 0);
            if (true) {
               if (var10000 == 0) {
                  break label39;
               }

               double var19;
               var10000 = (var19 = this.i - 0.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
            }

            if (false) {
               break label49;
            }

            if (var10000 < 0 || q - this.i < 9.0) {
               var10000 = 1;
               break label49;
            }
         }

         var10000 = 0;
      }

      int var11 = var10000;
      float var12 = this.z.target(var11 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt) * 0.6F);
      if (!(var12 <= 0.01F)) {
         String var13 = a(186643680 + 24748, -186643680 + -5004, (int)var3);
         float var14 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 8.5F);
         float var15 = var14 + 40.0F;
         float var16 = 22.0F - (1.0F - var12) * 6.0F;
         float var17 = Math.max(var5, (var5 + this.y - 16.0F) / 2.0F - var15 / 2.0F);
         var2.pushAlpha(var12 / Math.max(var6, 0.01F) * var6);
         this.Q((char)var7, var2, var17, var16, var15, (short)var8, var9);
         int var18 = 186643680 + 24765;
         var2.icon("mouse", var17 + 16.0F, var16 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var17 + 28.0F, var16 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var2.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 133133122968727L;
      long var6 = var4 ^ 100136540318036L;
      if (!this.d) {
         return false;
      } else if (this.o[2] > 0.0F && B(this.o, var1, var2, var6)) {
         if (var3 == 0) {
            for (GlassPlay.Inner_z var9 : this.q()) {
               if (B(var9.S, var1, var2, var6) && (var9 != this.F || dev.purxiy.features.glass.GlassHelper_H.moved())) {
                  var9.j.snap(1.0F).target(0.0F);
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
         if (var3 == 0 && var8 - this.B < 320L) {
            this.B = 0L;
            if (dev.purxiy.features.glass.GlassHelper_H.moved()) {
               dev.purxiy.features.glass.GlassHelper_H.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.B = var8;
            this.m = true;
            this.n = var1;
            this.Y = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.m) {
         float var3 = var1 - this.n;
         float var4 = var2 - this.Y;
         this.n = var1;
         this.Y = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.glass.GlassHelper_H.drag(var3, var4);
            this.v = true;
            this.B = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.m = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.d && var3 != 0.0) {
         dev.purxiy.features.glass.GlassHelper_H.zoom(var3);
         this.v = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 114866901404709L;
      long var4 = var2 ^ 113805047646021L;
      if (!this.d) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.t.j.snap(1.0F).target(0.0F);
               this.u(var4);
               return true;
            case 76:
               this.W.L.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static GlassPlay current() {
      return X;
   }

   String describe() {
      long var1 = 49854109961786L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.I.id(), this.d, this.G, null, null, null, null};
      String var10005;
      if (this.e >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", q - this.e);
      } else {
         int var4 = -1870368900 + -((char)-23017);
         int var5 = -1870368900 + -((char)-5921);
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.D;
      var3[5] = q;
      var3[6] = dev.purxiy.features.glass.GlassHelper_H.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean B(float[] var0, float var1, float var2, long var3) {
      boolean var7 = false;
      boolean var5 = false;
      float var10000 = var0[2];
      float var10001 = 0.0F;
      boolean var10002 = false;
      if (var3 > 0L) {
         if (true) {
            if (!(var10000 > 0.0F)) {
               return false;
            }

            var10000 = var1;
            var10001 = var0[0];
         }

         var10002 = false;
      }

      label44: {
         label56: {
            if (!var10002) {
               if (!(var10000 >= var10001)) {
                  return false;
               }

               var10000 = var1;
               var7 = false;
               if (var3 <= 1L) {
                  break label44;
               }

               if (false) {
                  break label56;
               }

               var10001 = var0[0] + var0[2];
            }

            if (!(var10000 <= var10001)) {
               return false;
            }

            var10000 = var2;
         }

         var7 = false;
      }

      if (!var7) {
         if (!(var10000 >= var0[1])) {
            return false;
         }

         var10000 = var2;
      }

      return var10000 <= var0[1] + var0[3];
   }

   private static float R(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static void closeOwned() {
      long var0 = 57682445570043L;
      long var2 = var0 ^ 61388537668974L;
      if (X != null) {
         X.y(var2, true);
      }

      dev.purxiy.features.glass.GlassHelper_H.reset();
      j.clear();
      M.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "ÐiÓJ\u0084\u0088+µå\u0089\bêfy<ª0\u0017\r©BgÖ ÷\u009d[¶qq7pÂÚQM{`\u0004îÆô|·Äé\u0081\u0096Ã\u0015´\u008fás¨m^Æû\u009a\u0007ö\u008f\u0089®;.ÿ\u0003Ù\u0090Ï\u0006lØ\u0090¦>K\u0005\u009f\fñ\u00926@â:\u0099\tôø~\u0088'2\u007f\u0005klv©ïÌè<~YÍ\"Û©\u0016þß7Rf«0&\u0000\u0098\u0087¤º!ø\by\"\u0083\u000eá!½\u0088;bOEm\u0097à@ùãV{î\u0006\u0087/Ô\\/\u0010-\u0016Bö×\u009dÍI\u0002Ô½Í¿L\u0017ç\u0014<Î\\Pá\u008cpÐ\u0098/p£màê\u0005§âÕY£Û\fèí\u0014*Ï\u000e\b\u009f°çb6¬\u009ct\u0003 uð\u0004Ò\u009e-^\u0004h\u0015ÏE\f\bëÚIi¶Ð\u0080VØ\u0002\u0082\u0004Ñ¨ðç\u0004Éuâ6\u00053ul=\f\n\bö!(\u0000\u000b|\u0086bÀ\t\u0091kÃ\u00991ÿ\u0017\u0010\u001e\u0002]ø\f©\u0015î\u0096ïM\u0000ÿL7A\u007f\u0005xµÒRN\u0004@t[\u0003\ncÇ\u009d\fúMnF9@\n\u009bmS[NeµK[y\u0004y«e¬";
      int var14 = "ÐiÓJ\u0084\u0088+µå\u0089\bêfy<ª0\u0017\r©BgÖ ÷\u009d[¶qq7pÂÚQM{`\u0004îÆô|·Äé\u0081\u0096Ã\u0015´\u008fás¨m^Æû\u009a\u0007ö\u008f\u0089®;.ÿ\u0003Ù\u0090Ï\u0006lØ\u0090¦>K\u0005\u009f\fñ\u00926@â:\u0099\tôø~\u0088'2\u007f\u0005klv©ïÌè<~YÍ\"Û©\u0016þß7Rf«0&\u0000\u0098\u0087¤º!ø\by\"\u0083\u000eá!½\u0088;bOEm\u0097à@ùãV{î\u0006\u0087/Ô\\/\u0010-\u0016Bö×\u009dÍI\u0002Ô½Í¿L\u0017ç\u0014<Î\\Pá\u008cpÐ\u0098/p£màê\u0005§âÕY£Û\fèí\u0014*Ï\u000e\b\u009f°çb6¬\u009ct\u0003 uð\u0004Ò\u009e-^\u0004h\u0015ÏE\f\bëÚIi¶Ð\u0080VØ\u0002\u0082\u0004Ñ¨ðç\u0004Éuâ6\u00053ul=\f\n\bö!(\u0000\u000b|\u0086bÀ\t\u0091kÃ\u00991ÿ\u0017\u0010\u001e\u0002]ø\f©\u0015î\u0096ïM\u0000ÿL7A\u007f\u0005xµÒRN\u0004@t[\u0003\ncÇ\u009d\fúMnF9@\n\u009bmS[NeµK[y\u0004y«e¬"
         .length();
      char var11 = '<';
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
                     case 0 -> 104;
                     case 1 -> 107;
                     case 2 -> 101;
                     case 3 -> 120;
                     case 4 -> 6;
                     case 5 -> 41;
                     default -> 107;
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
                     a = var15;
                     g = new String[27];
                     long var2 = 318564531566L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "J`òRm)~E!N\u0012æÝ?«\u0011|#\u0011\u0088\u0090\u009fÕÄAÒ§Ï\u0017é\u000b;Òy\u008eÕ¯\u0013=ótahÝP0\u0092©\u001c\u0007üÁ%20\u00818ó`Æ/A\u0088zQÍä\u008b°\u0000§Üä©ú ¥)´:`ê·T\u008c\u0006õ CAD¦ P1¤Î\u00ad\u0000´71Õ\u008eê\u007fóh\u0098 Þìµç\u0018èY)ÐÛÛ§x\u0085HÓf ";
                     int var7 = "J`òRm)~E!N\u0012æÝ?«\u0011|#\u0011\u0088\u0090\u009fÕÄAÒ§Ï\u0017é\u000b;Òy\u008eÕ¯\u0013=ótahÝP0\u0092©\u001c\u0007üÁ%20\u00818ó`Æ/A\u0088zQÍä\u008b°\u0000§Üä©ú ¥)´:`ê·T\u008c\u0006õ CAD¦ P1¤Î\u00ad\u0000´71Õ\u008eê\u007fóh\u0098 Þìµç\u0018èY)ÐÛÛ§x\u0085HÓf "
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
                                    l = var8;
                                    T = new Integer[18];
                                    long var44 = 318564531246L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    x = var0;
                                    j = new IdentityHashMap<>();
                                    M = new ArrayList<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "\u009c\u001cÎi¯o.\u0015çLÖ\u0085]c\f¦";
                                 var7 = "\u009c\u001cÎi¯o.\u0015çLÖ\u0085]c\f¦".length();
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

                  var12 = "\u009b\u0007\u0099A\u0004eùF\u009e";
                  var14 = "\u009b\u0007\u0099A\u0004eùF\u009e".length();
                  var11 = 4;
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 1869) & 65535;
      if (g[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 71;
            case 1 -> 33;
            case 2 -> 31;
            case 3 -> 240;
            case 4 -> 50;
            case 5 -> 67;
            case 6 -> 198;
            case 7 -> 44;
            case 8 -> 199;
            case 9 -> 253;
            case 10 -> 179;
            case 11 -> 100;
            case 12 -> 72;
            case 13 -> 38;
            case 14 -> 208;
            case 15 -> 225;
            case 16 -> 178;
            case 17 -> 49;
            case 18 -> 212;
            case 19 -> 226;
            case 20 -> 60;
            case 21 -> 127;
            case 22 -> 174;
            case 23 -> 138;
            case 24 -> 40;
            case 25 -> 101;
            case 26 -> 117;
            case 27 -> 18;
            case 28 -> 66;
            case 29 -> 128;
            case 30 -> 45;
            case 31 -> 6;
            case 32 -> 99;
            case 33 -> 85;
            case 34 -> 137;
            case 35 -> 206;
            case 36 -> 168;
            case 37 -> 16;
            case 38 -> 52;
            case 39 -> 143;
            case 40 -> 252;
            case 41 -> 116;
            case 42 -> 114;
            case 43 -> 192;
            case 44 -> 79;
            case 45 -> 2;
            case 46 -> 144;
            case 47 -> 42;
            case 48 -> 102;
            case 49 -> 92;
            case 50 -> 22;
            case 51 -> 119;
            case 52 -> 183;
            case 53 -> 76;
            case 54 -> 62;
            case 55 -> 122;
            case 56 -> 219;
            case 57 -> 28;
            case 58 -> 13;
            case 59 -> 43;
            case 60 -> 108;
            case 61 -> 142;
            case 62 -> 131;
            case 63 -> 229;
            case 64 -> 14;
            case 65 -> 152;
            case 66 -> 17;
            case 67 -> 1;
            case 68 -> 80;
            case 69 -> 12;
            case 70 -> 224;
            case 71 -> 65;
            case 72 -> 163;
            case 73 -> 96;
            case 74 -> 186;
            case 75 -> 140;
            case 76 -> 180;
            case 77 -> 162;
            case 78 -> 74;
            case 79 -> 189;
            case 80 -> 70;
            case 81 -> 26;
            case 82 -> 20;
            case 83 -> 107;
            case 84 -> 111;
            case 85 -> 214;
            case 86 -> 36;
            case 87 -> 170;
            case 88 -> 218;
            case 89 -> 109;
            case 90 -> 5;
            case 91 -> 3;
            case 92 -> 223;
            case 93 -> 215;
            case 94 -> 221;
            case 95 -> 148;
            case 96 -> 172;
            case 97 -> 238;
            case 98 -> 94;
            case 99 -> 124;
            case 100 -> 164;
            case 101 -> 125;
            case 102 -> 9;
            case 103 -> 184;
            case 104 -> 132;
            case 105 -> 239;
            case 106 -> 220;
            case 107 -> 196;
            case 108 -> 139;
            case 109 -> 89;
            case 110 -> 251;
            case 111 -> 155;
            case 112 -> 195;
            case 113 -> 39;
            case 114 -> 200;
            case 115 -> 157;
            case 116 -> 233;
            case 117 -> 244;
            case 118 -> 185;
            case 119 -> 154;
            case 120 -> 255;
            case 121 -> 193;
            case 122 -> 175;
            case 123 -> 169;
            case 124 -> 78;
            case 125 -> 54;
            case 126 -> 242;
            case 127 -> 95;
            case 128 -> 133;
            case 129 -> 106;
            case 130 -> 136;
            case 131 -> 232;
            case 132 -> 166;
            case 133 -> 46;
            case 134 -> 210;
            case 135 -> 56;
            case 136 -> 21;
            case 137 -> 211;
            case 138 -> 130;
            case 139 -> 151;
            case 140 -> 150;
            case 141 -> 191;
            case 142 -> 177;
            case 143 -> 241;
            case 144 -> 32;
            case 145 -> 135;
            case 146 -> 23;
            case 147 -> 205;
            case 148 -> 246;
            case 149 -> 121;
            case 150 -> 159;
            case 151 -> 75;
            case 152 -> 88;
            case 153 -> 228;
            case 154 -> 141;
            case 155 -> 35;
            case 156 -> 149;
            case 157 -> 236;
            case 158 -> 248;
            case 159 -> 254;
            case 160 -> 64;
            case 161 -> 123;
            case 162 -> 194;
            case 163 -> 118;
            case 164 -> 55;
            case 165 -> 161;
            case 166 -> 34;
            case 167 -> 243;
            case 168 -> 126;
            case 169 -> 83;
            case 170 -> 153;
            case 171 -> 61;
            case 172 -> 147;
            case 173 -> 230;
            case 174 -> 204;
            case 175 -> 15;
            case 176 -> 51;
            case 177 -> 103;
            case 178 -> 53;
            case 179 -> 203;
            case 180 -> 217;
            case 181 -> 86;
            case 182 -> 97;
            case 183 -> 90;
            case 184 -> 176;
            case 185 -> 47;
            case 186 -> 156;
            case 187 -> 129;
            case 188 -> 222;
            case 189 -> 112;
            case 190 -> 167;
            case 191 -> 11;
            case 192 -> 7;
            case 193 -> 63;
            case 194 -> 181;
            case 195 -> 110;
            case 196 -> 19;
            case 197 -> 231;
            case 198 -> 197;
            case 199 -> 158;
            case 200 -> 30;
            case 201 -> 59;
            case 202 -> 84;
            case 203 -> 227;
            case 204 -> 58;
            case 205 -> 216;
            case 206 -> 8;
            case 207 -> 209;
            case 208 -> 146;
            case 209 -> 41;
            case 210 -> 115;
            case 211 -> 73;
            case 212 -> 247;
            case 213 -> 25;
            case 214 -> 250;
            case 215 -> 105;
            case 216 -> 0;
            case 217 -> 234;
            case 218 -> 81;
            case 219 -> 10;
            case 220 -> 187;
            case 221 -> 69;
            case 222 -> 145;
            case 223 -> 24;
            case 224 -> 160;
            case 225 -> 91;
            case 226 -> 82;
            case 227 -> 104;
            case 228 -> 4;
            case 229 -> 171;
            case 230 -> 113;
            case 231 -> 173;
            case 232 -> 77;
            case 233 -> 213;
            case 234 -> 202;
            case 235 -> 87;
            case 236 -> 245;
            case 237 -> 188;
            case 238 -> 190;
            case 239 -> 57;
            case 240 -> 249;
            case 241 -> 27;
            case 242 -> 120;
            case 243 -> 201;
            case 244 -> 134;
            case 245 -> 68;
            case 246 -> 37;
            case 247 -> 235;
            case 248 -> 165;
            case 249 -> 48;
            case 250 -> 237;
            case 251 -> 93;
            case 252 -> 182;
            case 253 -> 207;
            case 254 -> 29;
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

         g[var3] = new String(var4).intern();
      }

      return g[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1326;
      if (T[var3] == null) {
         T[var3] = (int)(l[var3] ^ var1);
      }

      return T[var3];
   }

   private static record Inner_d(double O, Consumer<class_746> L) {
      public double at() {
         return this.O;
      }

      public Consumer<class_746> action() {
         return this.L;
      }
   }

   private static final class Inner_z {
      final String H;
      final String e;
      final Runnable L;
      final float[] S = new float[4];
      final AssetHelper_O w = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final AssetHelper_O j = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      Inner_z(String var1, String var2, Runnable var3) {
         this.H = var1;
         this.e = var2;
         this.L = var3;
      }
   }
}
