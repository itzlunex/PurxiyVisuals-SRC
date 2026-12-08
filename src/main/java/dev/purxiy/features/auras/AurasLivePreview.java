package dev.purxiy.features.auras;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.Setting;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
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

public final class AurasLivePreview implements dev.purxiy.ui.screen.ScreenListener_T {
   private static final float s = 34.0F;
   private static final float W = 24.0F;
   private static final long p;
   private static final float t = 0.9F;
   private static final float k = 0.25F;
   private static final float o = 0.55F;
   private static final Map<FeatureModule, AurasLivePreview> E;
   @Nullable
   private static AurasLivePreview O;
   private static final List<AurasLivePreview.Inner_r> v;
   private static double y;
   private static long N;
   private final FeatureModule L;
   private final AurasSounds M;
   private boolean e;
   private boolean U;
   private boolean X;
   private boolean f;
   private double G;
   private int R;
   private double r;
   private List<AurasSounds.f> l;
   private double c;
   private float i;
   private int D;
   private final double[] J;
   private boolean d;
   private final AurasLivePreview.Inner_j u;
   private final AurasLivePreview.Inner_j V;
   private AurasLivePreview.Inner_j Q;
   private AurasLivePreview.Inner_j Y;
   private final List<AurasLivePreview.Inner_j> S;
   private final float[] x;
   private final float[] T;
   private boolean w;
   private final dev.purxiy.core.asset.AssetHelper_O z;
   private final dev.purxiy.core.asset.AssetHelper_O b;
   private final dev.purxiy.core.asset.AssetHelper_O B;
   private final dev.purxiy.core.asset.AssetHelper_O H;
   private float P;
   private float F;
   private float Z;
   private boolean n;
   private float g;
   private float I;
   private long C;
   private boolean A;
   private final Object h;
   public static int q;
   private static final String[] a;
   private static final String[] j;
   private static final long[] m;
   private static final Integer[] K;
   private AurasLivePreview(int var1, FeatureModule var2, short var3, short var4, AurasSounds var5) {
      super();

            int var0 = 0;
long var6 = (long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long var8 = var6 ^ 37996489544175L;
      long var10001 = var6 ^ 38874439680793L;
      int var10 = (int)((var6 ^ 38874439680793L) >>> 56);
      int var11 = (int)((var6 ^ 38874439680793L) << 8 >>> 32);
      int var12 = (int)(var10001 << 40 >>> 40);
      long var13 = var6 ^ 27771010697920L;
      long var15 = var6 ^ 7959426787292L;

      this.G = -1.0;
      this.r = -1.0;
      this.l = List.of();
      boolean var19 = false;
      this.c = -1.0;
      this.i = 1.0F;
      this.J = new double[a(8862, 6554818327494401990L ^ var6)];
      this.S = new ArrayList<>();
      this.x = new float[4];
      this.T = new float[4];
      this.z = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.b = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.B = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.H = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.h = new Object();
      this.L = var2;
      this.M = var5;
      this.u = new AurasLivePreview.Inner_j(a(1233368700 + 30477, 1233368700 + 21787, (int)var6), a(1233368700 + 30478, -1233368700 + -19346, (int)var6), () -> this.Y(2L));
      this.V = new AurasLivePreview.Inner_j(a(1233368700 + 30471, 1233368700 + (char)-26607, (int)var6), a(1233368700 + 30490, -1233368700 + -((char)-23294), (int)var6), () -> {
         long var3x;
         String var6x;
         label40: {
            var3x = var13 ^ 47832454001043L;
            boolean var5x = false;
            this.d = !this.d;
            int var10000 = ((this.d) ? 1 : 0);
            if (var13 > 0L) {
               if (this.d) {
                  var6x = a(-1195489470 - -8210, 1195489470 - 9693, (int)var13);
                  break label40;
               }

               var10000 = -1195489470 - -8207;
            }

            var6x = a(var10000, -1195489470 - -11438, (int)var13);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var6x);
         AurasLivePreview var7 = this;
         boolean var10001x = false;
         if (var13 > 1L) {
            if (true) {
               if (!this.d) {
                  return;
               }

               var7 = this;
            }

            var10001x = false;
         }

         if (!var10001x) {
            if (!(var7.c < 0.0)) {
               return;
            }

            var7 = this;
         }

         var7.Y(var3x);
      });
      Iterator var20 = var5.H.iterator();

      while (true) {
         if (var20.hasNext()) {
            AurasSounds.c var21 = (AurasSounds.c)var20.next();
            if (var3 >= 0) {
               if (var19) {
                  return;
               }

               this.S.add(new AurasLivePreview.Inner_j(var21.label(), var21.icon(), () -> {
                  Object var22 = null;
                  long var4x = var8 ^ 94122184880481L;
                  this.S((AurasSounds.c)var22, var4x);
               }));
            }

            if (!var19) {
               continue;
            }
         }

         do {
            this.Q = new AurasLivePreview.Inner_j("", a(1233368700 + 30479, 1233368700 + (char)-32554, (int)var6), () -> {
               long var3x = (long)var0 << 56 | (long)var11 << 32 >>> 8 | (long)var12 << 40 >>> 40;
               dev.purxiy.features.auras.AurasHelper_H.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play(a(1622122320 - 28874, 1622122320 - 32196, (int)var3x), 1.1F);
            });
            if (var1 > 0) {
               this.Y = new AurasLivePreview.Inner_j(
                  a(1233368700 + 30489, -1233368700 + -((char)-28704), (int)var6), a(1233368700 + 30481, 1233368700 + (char)-20283, (int)var6), () -> {
                     int var10000 = 2068415670 + (char)-14952;
                     this.X = true;
                     dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000, -2068415670 + -((char)-4190), (int)var15));
                  }
               );
               return;
            }

            AurasSounds.c var22 = (AurasSounds.c)(Object)this;
            if (var3 >= 0) {
               if (var19) {
                  return;
               }

               this.S.add(new AurasLivePreview.Inner_j(var22.label(), var22.icon(), () -> {
                  long var4x = var8 ^ 94122184880481L;
                  this.S((AurasSounds.c)var22, var4x);
               }));
            }
         } while (!var19);
      }
   }

   @Nullable
   public static AurasLivePreview of(FeatureModule var0) {
      long var1 = 101768069493254L;
      long var10001 = var1 ^ 137808054688932L;
      int var3 = (int)((var1 ^ 137808054688932L) >>> 32);
      int var4 = (int)((var1 ^ 137808054688932L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      AurasLivePreview var6 = E.get(var0);
      if (var6 == null) {
         AurasSounds var7 = dev.purxiy.features.auras.AurasSounds.of(var0);
         if (var7 == null) {
            return null;
         }

         var6 = new AurasLivePreview(var3, var0, (short)var4, (short)var5, var7);
         E.put(var0, var6);
      }

      return var6;
   }

   static boolean showing(FeatureModule var0) {
      AurasLivePreview var1 = O;
      return var1 != null && var1.L == var0 && var1.U;
   }

   static void later(float var0, Consumer<class_746> var1) {
      v.add(new AurasLivePreview.Inner_r(y + (double)var0, var1));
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
         && (O == null || O == this || !O.U);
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
      long var2 = 71174639822158L;
      long var4 = var2 ^ 38441089018154L;
      long var6 = var2 ^ 65120008411573L;
      class_310 var8 = class_310.method_1551();
      if (var1 != this.e) {
         this.e = var1;
         this.n = false;
         if (var1) {
            if (O != null && O != this) {
               O.E(var6, true);
            }

            O = this;
            if (!this.U) {
               this.U = true;
            }

            dev.purxiy.features.auras.AurasHelper_H.open();
            this.f = false;
            this.G = -1.0;
            this.R = this.M(var4);
            this.r = -1.0;
            this.A = false;
            this.z.snap(0.0F);
            this.B.snap(0.0F);
            this.Q();
         } else {
            this.Q();
            v.clear();
            this.d = false;
            dev.purxiy.features.auras.AurasHelper_H.close(ModuleBridge.currentOwner() == null);
            if (var8.field_1724 != null) {
               this.M.closed(var8.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.X;
      this.X = false;
      return var1;
   }

   private void E(long var1, boolean var3) {
      AurasLivePreview var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.e) {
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

                     if (this.e) {
                        this.e = false;
                        this.Q();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.M.closed(var5.field_1724);
                        }

                        dev.purxiy.features.auras.AurasHelper_H.reset();
                     }
                  }

                  var6 = this;
               }

               var10001 = false;
            }

            if (var10001) {
               break label65;
            }

            var10000 = var6.U;
         }

         if (var10000) {
            this.U = false;
         }

         var6 = O;
      }

      if (var6 == this) {
         O = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 115981754236283L;
      long var3 = var1 ^ 20883584663936L;
      AurasLivePreview var5 = O;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.e && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.e && dev.purxiy.features.auras.AurasHelper_H.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.auras.AurasHelper_H.hurry();
            }

            if (!var5.e && !dev.purxiy.features.auras.AurasHelper_H.active()) {
               var5.E(var3, false);
            }
         } else {
            var5.E(var3, true);
         }
      }
   }

   private void Y(long var1) {
      boolean var3 = false;
      class_310 var4 = class_310.method_1551();
      if (true) {
         if (var4.field_1724 != null && this.M.note() == null) {
            this.l = this.M.timeline();
            this.i = Math.max(0.5F, this.M.length());
            this.c = y;
            this.D = 0;
            int var5 = 1691589420 - 1122;
            int var6 = 1691589420 + 5297;
            int var7 = (int)var1;
            dev.purxiy.loader.fabric.FabricListener_W.play("SELECT", 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play("DENY");
      }
   }

   private void S(AurasSounds.c var1, long var2) {
      boolean var4 = false;
      class_310 var5 = class_310.method_1551();
      if (true) {
         if (var5.field_1724 != null && this.M.note() == null) {
            var1.action().accept(var5.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(a(1906413150 + 32443, -1906413150 + -((char)-19377), (int)var2));
      }
   }

   private int M(long var1) {
      int var4 = 1;
      Iterator var5 = this.L.settings().iterator();
      boolean var3 = false;

      int var10000;
      while (true) {
         if (var5.hasNext()) {
            Setting var6 = (Setting)var5.next();
            if (var1 > 1L) {
               try {
                  var10000 = var4;
                  if (var3) {
                     break;
                  }

                  short var9 = 5283;
                  long var10 = 3257658330811435835L ^ var1;
                  var4 = var4 * 31 + var6.save().hashCode();
               } catch (RuntimeException var8) {
                  short var10001 = 27489;
                  long var10002 = 1880807127855690982L ^ var1;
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

   private void Q() {
      this.c = -1.0;
      this.D = 0;
      this.l = List.of();
   }
   private void g(long var1) {
      Object var17 = null;
      int var20 = 0;
      AurasLivePreview var24 = null;
      AurasLivePreview var28 = null;
      double var30 = 0.0;
      double var36 = 0.0;
      AurasLivePreview var31 = null;
      byte var37 = 0;
      long var3 = var1 ^ 78193708582540L;
      long var5 = var1 ^ 59693074603801L;
      long var8 = System.nanoTime();
      byte var7 = 0;
      float var10 = N == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - N) / 1.0E9F);
      N = var8;
      y += (double)var10;
      class_746 var11 = class_310.method_1551().field_1724;
      if (var11 != null) {
         label314: {
            double var10000 = this.c;
            if (var7 == 0) {
               double var10001 = 0.0;
               if (var1 > 1L) {
                  if (!(this.c >= 0.0)) {
                     break label314;
                  }

                  var10000 = y;
                  var10001 = this.c;
               }

               var10000 -= var10001;
            }

            double var12 = var10000;

            byte var32;
            label301: {
               label300: {
                  label315: {
                     while (true) {
                        if (this.D < this.l.size()) {
                           var17 = this;
                           if (var1 >= 0L) {
                              if (var7 != 0) {
                                 break label315;
                              }

                              var17 = this.l.get(this.D);
                           }

                           var10000 = (double)((AurasSounds.f)(Object)var17).at();
                           if (var7 != 0) {
                              break;
                           }

                           if (var10000 <= var12) {
                              Object var19 = this;
                              if (var7 == 0) {
                                 if (this.D < this.J.length) {
                                    this.J[this.D] = y;
                                 }

                                 var19 = this.l.get(this.D++);
                              }

                              ((AurasSounds.f)var19).action().accept(var11);
                              if (var7 == 0) {
                                 continue;
                              }
                           }
                        }

                        if (var1 < 1L) {
                           break label314;
                        }

                        var10000 = var12;
                        break;
                     }

                     double var38;
                     var20 = (var38 = var10000 - (double)(this.i + (this.d ? 0.9F : 0.0F))) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                     var32 = var7;
                     if (var1 < 1L) {
                        break label301;
                     }

                     if (var7 != 0) {
                        break label300;
                     }

                     if (var20 < 0) {
                        break label314;
                     }

                     var17 = this;
                  }

                  var20 = ((((AurasLivePreview)var17).d) ? 1 : 0);
               }

               var32 = var7;
            }

            label271:
            if (var32 == 0) {
               if (var20 != 0) {
                  var20 = ((this.e) ? 1 : 0);
                  if (var7 != 0) {
                     break label271;
                  }

                  if (this.e) {
                     this.Y(var5);
                     if (var7 == 0) {
                        break label314;
                     }
                  }
               }

               double var39;
               var20 = (var39 = var12 - ((double)this.i + 1.2)) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
            }

            if (var20 >= 0) {
               this.Q();
            }
         }

         Iterator var14 = v.iterator();

         int var22;
         label260:
         while (true) {
            Object var21;
            if (var14.hasNext()) {
               var21 = var14.next();
            } else {
               var21 = this;
               if (var1 > 0L) {
                  var22 = this.M(var3);
                  break;
               }
            }

            do {
               AurasLivePreview.Inner_r var13 = (AurasLivePreview.Inner_r)var21;
               var22 = var7;
               if (var1 >= 1L) {
                  if (var7 == 0) {
                     double var40;
                     var22 = (var40 = var13.I - y) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label260;
                     }

                     if (var22 <= 0) {
                        var14.remove();
                        var13.L.accept(var11);
                        if (var7 == 0) {
                           continue label260;
                        }
                     } else if (var7 == 0) {
                        continue label260;
                     }
                  } else {
                     var13.L.accept(var11);
                     if (var7 == 0) {
                        continue label260;
                     }
                  }
               } else {
                  if (var7 != 0) {
                     break label260;
                  }

                  if (var7 <= 0) {
                     var14.remove();
                     var13.L.accept(var11);
                     if (var7 == 0) {
                        continue label260;
                     }
                  } else if (var7 == 0) {
                     continue label260;
                  }
               }

               var21 = this;
            } while (var1 <= 0L);

            var22 = this.M(var3);
            break;
         }

         int var35;
         label221: {
            label220: {
               label321: {
                  label322: {
                     int var15 = var22;
                     var22 = var15;
                     var35 = var7;
                     if (var1 >= 0L) {
                        if (var7 != 0) {
                           break label322;
                        }

                        var35 = this.R;
                     }

                     if (var15 != var35) {
                        this.R = var15;
                        this.r = y;
                     }

                     var24 = this;
                     if (var7 != 0) {
                        break label321;
                     }

                     double var41;
                     var22 = (var41 = this.r - 0.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                  }

                  if (var22 >= 0) {
                     double var42;
                     var22 = (var42 = y - this.r - 0.55F) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label220;
                     }

                     if (var22 >= 0) {
                        label204: {
                           label324: {
                              this.r = -1.0;
                              double var26 = this.c;
                              double var34 = 0.0;
                              if (var7 == 0) {
                                 if (!(this.c >= 0.0)) {
                                    break label324;
                                 }

                                 var26 = y - this.c;
                                 var34 = (double)this.i;
                              }

                              double var43;
                              var22 = (var43 = var26 - var34) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                              if (var7 != 0) {
                                 break label204;
                              }

                              if (var22 < 0) {
                                 var22 = 1;
                                 break label204;
                              }
                           }

                           var22 = 0;
                        }

                        int var16 = var22;
                        var24 = this;
                        if (var7 != 0) {
                           break label321;
                        }

                        label193:
                        if (this.e) {
                           var24 = this;
                           if (var7 != 0) {
                              break label321;
                           }

                           var22 = ((this.f) ? 1 : 0);
                           if (var1 >= 0L) {
                              if (!this.f) {
                                 break label193;
                              }

                              var22 = var16;
                           }

                           var35 = var7;
                           if (var1 <= 0L) {
                              break label221;
                           }

                           if (var7 != 0) {
                              break label220;
                           }

                           if (var22 == 0) {
                              var24 = this;
                              if (var7 != 0) {
                                 break label321;
                              }

                              if (this.M.note() == null) {
                                 this.Y(var5);
                              }
                           }
                        }
                     }
                  }

                  var24 = this;
               }

               var22 = ((var24.e) ? 1 : 0);
            }

            var35 = var7;
         }

         if (var1 > 0L) {
            if (var35 == 0) {
               if (var22 == 0) {
                  return;
               }

               var22 = ((dev.purxiy.features.auras.AurasHelper_H.settled()) ? 1 : 0);
            }

            var35 = var7;
         }

         label327: {
            if (var35 == 0) {
               if (var22 == 0) {
                  return;
               }

               var28 = this;
               if (var7 != 0) {
                  break label327;
               }

               double var44;
               var22 = (var44 = this.G - 0.0) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
            }

            if (var22 < 0) {
               this.G = y;
            }

            var28 = this;
         }

         label155: {
            label329: {
               label330: {
                  var22 = ((var28.f) ? 1 : 0);
                  if (var7 == 0) {
                     if (var28.f) {
                        return;
                     }

                     var30 = y - this.G;
                     var36 = 0.25;
                     if (var7 != 0) {
                        break label330;
                     }

                     double var45;
                     var22 = (var45 = var30 - 0.25) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                  }

                  if (var22 < 0) {
                     return;
                  }

                  var31 = this;
                  var37 = var7;
                  if (var1 < 0L) {
                     break label155;
                  }

                  if (var7 != 0) {
                     break label329;
                  }

                  this.f = true;
                  var30 = this.c;
                  var36 = 0.0;
               }

               if (!(var30 < var36)) {
                  return;
               }

               var31 = this;
            }

            var37 = var7;
         }

         if (var37 == 0) {
            if (var31.M.note() != null) {
               return;
            }

            var31 = this;
         }

         var31.Y(var5);
      }
   }

   @Override
   public void render(UiCanvas var1, float var2, float var3) {
      long var4 = 58039516408871L;
      long var6 = var4 ^ 118140395776315L;
      long var8 = var4 ^ 45774943214253L;
      long var10 = var4 ^ 94515033299919L;
      long var12 = var4 ^ 19350514853583L;
      long var14 = var4 ^ 137032917713867L;
      this.g(var12);
      GfxAlphaDepth var16 = var1.canvas;
      this.P = var3;
      this.F = var16.width();
      this.Z = var16.height();
      float var17 = 16.0F;
      float var18 = Math.max(var17 + 200.0F, var3 - 16.0F);
      float var19 = (var17 + var18) / 2.0F;
      float var20 = 110.0F;
      dev.purxiy.features.auras.AurasHelper_H.frame(var19 / this.F * 2.0F - 1.0F, 1.0F - (this.Z - var20) / this.Z);
      float var21 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(p(var8, (dev.purxiy.features.auras.AurasHelper_H.progress() - 0.62F) / 0.38F));
      float var22 = this.z.target(this.e ? var21 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.n) {
         var1.claim(this.h, UiCanvas.e.MOVE);
      }

      if (var22 <= 0.01F) {
         this.x[2] = 0.0F;
      } else {
         var16.pushAlpha(var22);
         float var23 = (1.0F - var22) * 18.0F;
         this.f(var1, var16, var17, var18, var6, var23);
         this.N(var1, var10, var16, var23);
         this.v(var1, var16, var17, var22, var14);
         var16.popAlpha();
      }
   }

   private void f(UiCanvas var1, GfxAlphaDepth var2, float var3, float var4, long var5, float var7) {
      boolean var35 = false;
      int var53 = 0;
      byte var54 = 0;
      boolean var55 = false;
      GfxAlphaDepth var56 = null;
      float var66 = 0.0F;
      float var68 = 0.0F;
      float var69 = 0.0F;
      long var8 = var5 ^ 11697720140409L;
      long var10 = var5 ^ 7406614880030L;
      long var12 = var5 ^ 73476075959190L;
      long var14 = var5 ^ 120028108934979L;
      long var10001 = var5 ^ 106309802028983L;
      int var16 = (int)((var5 ^ 106309802028983L) >>> 32);
      int var17 = (int)((var5 ^ 106309802028983L) << 32 >>> 56);
      int var18 = (int)(var10001 << 40 >>> 40);
      int var63 = -728749200 - -((char)-25914);
      String var20 = "Live preview";
      boolean var19 = false;
      float var21 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var20, 9.5F);
      List var22 = this.s();
      this.w = false;
      float var23 = this.P(var14, var2, var22);
      float var84;
      int var10000 = (var84 = 32.0F + var21 + var23 + 10.0F - (var4 - var3)) == 0.0F ? 0 : (var84 < 0.0F ? -1 : 1);
      if (!var19) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var24;
      var24 = var10000;
      var10000 = var24;
      label263:
      if (!var19) {
         if (var24 != 0) {
            float var85;
            var10000 = (var85 = 26.0F + var23 + 10.0F - (var4 - var3)) == 0.0F ? 0 : (var85 < 0.0F ? -1 : 1);
            if (var19) {
               break label263;
            }

            if (var10000 > 0) {
               this.w = true;
               var23 = this.P(var14, var2, var22);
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
         var27 = Math.max(var3, (var3 + var4) / 2.0F - var26 / 2.0F);
         var28 = this.Z - 22.0F - 34.0F + var7;
         this.x[0] = var27;
         this.x[1] = var28 - 24.0F - 8.0F;
         this.x[2] = var26;
         this.x[3] = 66.0F;
         short var10010 = 2674;
         long var10011 = 7906692752466533525L ^ var5;
         var2.shadow(var27, var28, var26, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, 1879048192);
         short var10006 = 456;
         long var10007 = 696911508535400246L ^ var5;
         var2.roundRect(var27, var28, var26, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-300872416));
         short var10008 = 7459;
         long var10009 = 5314872131556723649L ^ var5;
         short var81 = 22768;
         long var83 = 7119233075004411421L ^ var5;
         var2.roundRectOutlineGradient(var27, var28, var26, 34.0F, 17.0F, 1.0F, 90.0F, 788529151, 184549375);
         float var29 = var28 + 17.0F;
         float var30 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var1.time * 3.2F));
         GfxAlphaDepth var50 = var2;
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
            double var51 = this.c;
            double var64 = 0.0;
            if (!var19) {
               if (!(this.c >= 0.0)) {
                  break label267;
               }

               var51 = y - this.c;
               var64 = (double)this.i;
            }

            double var86;
            var10000 = (var86 = var51 - var64) == 0.0 ? 0 : (var86 < 0.0 ? -1 : 1);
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
      float var33 = this.H.target(var32 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));

      for (AurasLivePreview.Inner_j _f_var35 : (List<Inner_j>)var22) {
         Object var62 = null;
         float var36 = this.u(_f_var35, var16, (byte)var17, var18) ? 14.0F : 5.0F;
         if (!var19) {
            if (this.u(_f_var35, var16, (byte)var17, var18)) {
               float var65 = var31 + var36 / 2.0F - 0.5F;
               float var67 = var28 + 9.0F;
               short var10005 = 28645;
               long var72 = 130450544850417934L ^ var5;
               var2.rect(var65, var67, 1.0F, 16.0F, 486539263);
            }

            var31 += var36;
         }

         float var37;
         float var38;
         float var39;
         label234: {
            var37 = this.B(var2, _f_var35, var10);
            var38 = 24.0F;
            var39 = var28 + (34.0F - var38) / 2.0F;
            _f_var35.E[0] = var31;
            _f_var35.E[1] = var39;
            _f_var35.E[2] = var37;
            _f_var35.E[3] = var38;
            if (_f_var35 == this.Q) {
               var53 = ((dev.purxiy.features.auras.AurasHelper_H.moved()) ? 1 : 0);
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

                  var54 = ((this.n) ? (byte)1 : (byte)0);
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

                  var54 = ((a(_f_var35.E, var1.mouseX, var1.mouseY, var8)) ? (byte)1 : (byte)0);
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
            var1.claim(_f_var35, UiCanvas.e.HAND);
         }

         float var42;
         label203: {
            var42 = _f_var35.t.target(var41 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            float var43 = _f_var35.X.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
            var2.push();
            var2.scaleAround(1.0F - 0.05F * var43, var31 + var37 / 2.0F, var39 + var38 / 2.0F);
            if (_f_var35 == this.V) {
               var55 = this.d;
               if (var19) {
                  break label203;
               }

               if (this.d) {
                  var55 = ((1) != 0);
                  break label203;
               }
            }

            var55 = ((0) != 0);
         }

         byte var44;
         float var70;
         float var73;
         float var10004;
         label196: {
            label270: {
               label271: {
                  var44 = ((var55) ? (byte)1 : (byte)0);
                  if (!var19) {
                     if (_f_var35 != this.u) {
                        break label271;
                     }

                     var2.glow(
                        var31, var39, var37, var38, var38 / 2.0F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var42 + 0.15F * var33)
                     );
                     var56 = var2;
                     var66 = var31;
                     var68 = var39;
                     var69 = var37;
                     var10004 = var38;
                     var70 = var38;
                     var73 = 2.0F;
                     if (var19) {
                        break label196;
                     }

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

                  double var57 = this.c;
                  if (!var19) {
                     if (!(this.c >= 0.0)) {
                        break label270;
                     }

                     var57 = (y - this.c) / (double)this.i;
                  }

                  float var45 = p(var12, (float)var57);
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
               short var74 = 6523;
               long var75 = 821866006584709016L ^ var5;
               short var76 = 25972;
               long var78 = 5249455943355118490L ^ var5;
               var2.roundRect(var31, var39, var37, var38, var70, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 654311423, var42));
            }

            var56 = var2;
            var66 = var31;
            var68 = var39;
            var69 = var37;
            var10004 = var38;
            var70 = var38 / 2.0F;
            var73 = 1.0F;
         }

         label280: {
            short var77 = 7757;
            long var79 = 87045033361131687L ^ var5;
            short var80 = 17941;
            long var82 = 5682335869750055164L ^ var5;
            var56.roundRectOutline(var66, var68, var69, var10004, var70, var73, dev.purxiy.gfx.GfxHelper_L.lerp(452984831, 1124073471, var42));
            label171:
            if (_f_var35 != this.u) {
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
                  if (!_f_var35.T.isEmpty()) {
                     AurasLivePreview var60 = this;
                     if (!var19) {
                        if (!this.w) {
                           break label157;
                        }

                        var60 = this;
                     }

                     if (!var60.S.contains(_f_var35)) {
                        break label157;
                     }
                  }

                  var2.icon(_f_var35.p, var31 + var37 / 2.0F, var39 + var38 / 2.0F, 12.0F, var48);
               }

               if (!var19) {
                  break label274;
               }
            }

            label144: {
               AurasLivePreview.Inner_j var61 = _f_var35;
               if (!var19) {
                  if (_f_var35 == this.u && var33 > 0.5F) {
                     var62 = a(-728749200 - -((char)-25934), 728749200 - 29644, (int)var5);
                     break label144;
                  }

                  var61 = _f_var35;
               }

               var62 = var61.p;
            }

            String var46 = (String)var62;
            int var47 = _f_var35 == this.Y ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var42) : var48;
            var2.icon(var46, var31 + 11.0F + 5.5F, var39 + var38 / 2.0F, 11.0F, var47);
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               _f_var35.T,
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

   private List<AurasLivePreview.Inner_j> s() {
      ArrayList var1 = new ArrayList();
      var1.add(this.u);
      var1.add(this.V);
      var1.addAll(this.S);
      var1.add(this.Q);
      var1.add(this.Y);
      return var1;
   }

   private boolean u(AurasLivePreview.Inner_j var1, int var2, byte var3, int var4) {
      boolean var7 = false;
      return var1 == this.u || var1 == this.Q || !this.S.isEmpty() && var1 == this.S.getFirst();
   }

   private float P(long var1, GfxAlphaDepth var3, List var4) {
      long var5 = var1 ^ 118293137313885L;
      long var10001 = var1 ^ 14955432091892L;
      int var7 = (int)((var1 ^ 14955432091892L) >>> 32);
      int var8 = (int)((var1 ^ 14955432091892L) << 32 >>> 56);
      int var9 = (int)(var10001 << 40 >>> 40);
      float var11 = 0.0F;
      Iterator var12 = var4.iterator();
      boolean var10 = false;

      float var10000;
      while (true) {
         if (var12.hasNext()) {
            AurasLivePreview.Inner_j var13 = (AurasLivePreview.Inner_j)var12.next();
            var10000 = var11;
            if (var10) {
               break;
            }

            float var14 = this.B(var3, var13, var5);
            short var10002 = ((this.u(var13, var7, (byte)var8, var9)) ? (short)1 : (short)0);
            if (!var10) {
               if (var10002 != 0) {
                  var10002 = 21957;
                  long var10003 = 6359235128124492905L ^ var1;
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

   private float B(GfxAlphaDepth var1, AurasLivePreview.Inner_j var2, long var3) {
      boolean var5 = false;
      return !var2.T.isEmpty() && (!this.w || !this.S.contains(var2)) ? 27.0F + var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var2.T, 9.0F) + 12.0F : 28.0F;
   }

   private void N(UiCanvas var1, long var2, GfxAlphaDepth var4, float var5) {
      float var42 = 0.0F;
      float var48 = 0.0F;
      float var50 = 0.0F;
      long var10001 = var2 ^ 90504722817658L;
      int var6 = (int)((var2 ^ 90504722817658L) >>> 32);
      int var7 = (int)((var2 ^ 90504722817658L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var2 ^ 136701054189922L;
      float var12 = this.x[0] + this.x[2] / 2.0F;
      float var13 = this.Z - 22.0F - 34.0F - 8.0F - 24.0F + var5;
      String var14 = this.M.note();
      boolean var11 = false;
      if (var14 != null) {
         float var37 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var14, 8.5F);
         float var38 = var37 + 40.0F;
         float var39 = var12 - var38 / 2.0F;
         this.j(var6, var4, var39, (char)var7, var13, var38, var8);
         int var52 = -1640078910 - -4880;
         int var54 = -1640078910 + -21558;
         int var57 = (int)var2;
         var4.icon("info", var39 + 16.0F, var13 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var14, var39 + 28.0F, var13 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var41;
         label133: {
            AurasLivePreview var10000 = this;
            if (!var11) {
               if (this.c >= 0.0) {
                  var41 = this.l;
                  break label133;
               }

               var10000 = this;
            }

            var41 = var10000.M.timeline();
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
                  var18[var20] = 12.0F + var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((AurasSounds.f)var15.get(var20)).label(), 8.5F);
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
               AurasLivePreview var43 = this;
               if (!var11) {
                  if (this.b.value() <= 0.0F) {
                     var44 = this.b.snap(var40).value();
                     break label117;
                  }

                  var43 = this;
               }

               var44 = var43.b.target(var40).update(var1.dt);
            }

            float var21 = var44;
            float var22 = var12 - var21 / 2.0F;
            this.T[0] = var22;
            this.T[1] = var13;
            this.T[2] = var21;
            this.T[3] = 24.0F;
            this.j(var6, var4, var22, (char)var7, var13, var21, var8);
            float var23 = var13 + 12.0F;
            double var45 = this.c;
            if (!var11) {
               var45 = this.c >= 0.0 ? y - this.c : -1.0;
            }

            double var24 = var45;
            float var26 = var12 - var19 / 2.0F;
            int var27 = 0;

            while (var27 < var16) {
               AurasSounds.f var28 = (AurasSounds.f)var15.get(var27);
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

                     if (var47 < this.J.length) {
                        var48 = (float)(y - this.J[var27]);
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
                        AurasSounds.f var33 = (AurasSounds.f)var15.get(var27 - 1);
                        float var34 = var26 - var17 + 3.0F;
                        var50 = var26;
                        if (var11) {
                           break label95;
                        }

                        float var35 = var26 - 3.0F;
                        float var10002 = var23 - 0.5F;
                        float var10003 = var35 - var34;
                        short var10005 = 21174;
                        long var10006 = 6427751713086191274L ^ var2;
                        var4.rect(var34, var10002, var10003, 1.0F, 587202559);
                        if (var24 >= (double)var33.at()) {
                           float var36 = p(var9, (float)((var24 - (double)var33.at()) / (double)Math.max(0.05F, var28.at() - var33.at())));
                           var4.rect(var34, var23 - 0.75F, (var35 - var34) * var36, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.85F));
                        }
                     }

                     var50 = var31;
                  }

                  float var62;
                  var49 = (var62 = var50 - 0.01F) == 0.0F ? 0 : (var62 < 0.0F ? -1 : 1);
               }

               if (var49 > 0) {
                  var4.glowCircle(var32, var23, 3.5F + 3.0F * var31, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F * var31));
               }

               float var55 = 3.0F + 1.2F * var31;
               int var10004 = var29;
               if (!var11) {
                  if (var29 != 0) {
                     var10004 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, -1, 0.5F * var31);
                  } else {
                     short var58 = 23532;
                     long var59 = 7563044412592209913L ^ var2;
                     var10004 = 1090519039;
                  }
               }

               var4.circle(var32, var23, var55, var10004);
               dev.purxiy.gfx.font.FontResource var51 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               String var53 = var28.label();
               var55 = var26 + 7.0F + 5.0F;
               int var60 = var29;
               if (!var11) {
                  var60 = var29 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var4.text(var51, var53, var55, var23, 8.5F, var60, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               var26 += var18[var27] + var17;
               var27++;
               if (var11) {
                  break;
               }
            }
         }
      }
   }

   private void j(int var1, GfxAlphaDepth var2, float var3, char var4, float var5, float var6, int var7) {
      long var8 = (long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var7 << 48 >>> 48;
      var2.shadow(var3, var5, var6, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, a(21234, 2953457488057439376L ^ var8));
      var2.roundRect(var3, var5, var6, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(1432, 6870749213864379378L ^ var8)));
      var2.roundRectOutline(var3, var5, var6, 24.0F, 12.0F, 1.0F, a(32711, 2152468220805921196L ^ var8));
   }

   private void v(UiCanvas var1, GfxAlphaDepth var2, float var3, float var4, long var5) {
      int var7;
      int var8;
      int var9;
      int var10000;
      label49: {
         long var10001 = var5 ^ 135260553935486L;
         var7 = (int)((var5 ^ 135260553935486L) >>> 32);
         var8 = (int)((var5 ^ 135260553935486L) << 32 >>> 48);
         var9 = (int)(var10001 << 48 >>> 48);
         boolean var10 = false;
         label39:
         if (this.e && !this.A) {
            var10000 = ((dev.purxiy.features.auras.AurasHelper_H.settled()) ? 1 : 0);
            if (true) {
               if (var10000 == 0) {
                  break label39;
               }

               double var19;
               var10000 = (var19 = this.G - 0.0) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
            }

            if (false) {
               break label49;
            }

            if (var10000 < 0 || y - this.G < 9.0) {
               var10000 = 1;
               break label49;
            }
         }

         var10000 = 0;
      }

      int var11 = var10000;
      float var12 = this.B.target(var11 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt) * 0.6F);
      if (!(var12 <= 0.01F)) {
         String var13 = a(379578720 + 17269, -379578720 + -23857, (int)var5);
         float var14 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 8.5F);
         float var15 = var14 + 40.0F;
         float var16 = 22.0F - (1.0F - var12) * 6.0F;
         float var17 = Math.max(var3, (var3 + this.P - 16.0F) / 2.0F - var15 / 2.0F);
         var2.pushAlpha(var12 / Math.max(var4, 0.01F) * var4);
         this.j(var7, var2, var17, (char)var8, var16, var15, var9);
         int var18 = 379578720 + 17277;
         var2.icon("mouse", var17 + 16.0F, var16 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var17 + 28.0F, var16 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var2.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 59274778847399L;
      long var6 = var4 ^ 106587109183426L;
      if (!this.e) {
         return false;
      } else if (this.x[2] > 0.0F && a(this.x, var1, var2, var6)) {
         if (var3 == 0) {
            for (AurasLivePreview.Inner_j var9 : this.s()) {
               if (a(var9.E, var1, var2, var6) && (var9 != this.Q || dev.purxiy.features.auras.AurasHelper_H.moved())) {
                  var9.X.snap(1.0F).target(0.0F);
                  var9.k.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var8 = System.currentTimeMillis();
         if (var3 == 0 && var8 - this.C < 320L) {
            this.C = 0L;
            if (dev.purxiy.features.auras.AurasHelper_H.moved()) {
               dev.purxiy.features.auras.AurasHelper_H.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.C = var8;
            this.n = true;
            this.g = var1;
            this.I = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.n) {
         float var3 = var1 - this.g;
         float var4 = var2 - this.I;
         this.g = var1;
         this.I = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.auras.AurasHelper_H.drag(var3, var4);
            this.A = true;
            this.C = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.n = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.e && var3 != 0.0) {
         dev.purxiy.features.auras.AurasHelper_H.zoom(var3);
         this.A = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 33544843214946L;
      long var4 = var2 ^ 14947033896339L;
      if (!this.e) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.u.X.snap(1.0F).target(0.0F);
               this.Y(var4);
               return true;
            case 76:
               this.V.k.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static AurasLivePreview current() {
      return O;
   }

   String describe() {
      long var1 = 81802532061640L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.L.id(), this.e, this.U, null, null, null, null};
      String var10005;
      if (this.c >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", y - this.c);
      } else {
         int var4 = 584965410 - 23100;
         int var5 = 584965410 - 9876;
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.d;
      var3[5] = y;
      var3[6] = dev.purxiy.features.auras.AurasHelper_H.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean a(float[] var0, float var1, float var2, long var3) {
      boolean var5 = false;
      return var0[2] > 0.0F && var1 >= var0[0] && var1 <= var0[0] + var0[2] && var2 >= var0[1] && var2 <= var0[1] + var0[3];
   }

   private static float p(long var0, float var2) {
      boolean var3 = false;
      return var2 < 0.0F ? 0.0F : Math.min(var2, 1.0F);
   }

   static void closeOwned() {
      long var0 = 98657039126622L;
      long var2 = var0 ^ 37624653950117L;
      if (O != null) {
         O.E(var2, true);
      }

      dev.purxiy.features.auras.AurasHelper_H.reset();
      E.clear();
      v.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "\u0087ê¢\u0013\u008d¸k@\u001c4CÙ|Ã-\u0091ñ\u0014´\u00123Ì\u0003\u0001DÈN\u009dè\u0013£n\u0007ó¬÷öªrÄ|E\u009eÐ3\u0098À\u008a\u008c¼ÃM^\u0014R2è¹\r¾Ã,PCK\u0099ÞÇã°9L\u0004\u000b3.®\u0006T½\u0092\u001b\u00adÝ\bõ%¯Áìù\u0085 \u0003QfÛ\n°\u00993Ô\u0091µ\f/Ðð-\u001dy\u0092¡Â\"à\u0081]ÈíÂiú=\u0015bÿDW \u0012ä\u0006\u001b&!À90e\u000e\u0085¢Ó/ß\u0010\u0092B\u001f\u0003\n\u0091\u000f\u0005\u008d\u009f¾q\u0085\u0005\u001aW\u009b\u001f´\u0003\u008bß\u0080\ngò\u0018»\u0099\u009a@Â@Õ\u0006Ç/ÙM]\u0013\u0004¨üú/\t\u0092\u0013¦\u0087N\u001dº2\u0017\u0004\u0012¡\u008d×\u00040¢tÈ\nÀí=ZPd4\u0015×·\fÛæ¥ùU\u0081\u0015\u0018RÎ\u0093\u0093\u0004\u000e\u000b\u0097ý\f-\u001d{\u0086\u008ennå=q~d<ÿ}3ÙKÛ\u0090¡.\u000e`ÉJ_ÇÒJ\t\u0091K\u0093EPá6fB\u008b,j\u0099\u0002ÄµÓÞ\u0097\u0017\u0088Óv\u0011\u0014·ÌøS\u0095Û\u000b\u000bI\u0007xUN\u009f\u001eÆ\u0090\u0002\u0085\u009e\u00055\u0089¡3ï\u0004Ö\u009d5\u0003";
      int var14 = "\u0087ê¢\u0013\u008d¸k@\u001c4CÙ|Ã-\u0091ñ\u0014´\u00123Ì\u0003\u0001DÈN\u009dè\u0013£n\u0007ó¬÷öªrÄ|E\u009eÐ3\u0098À\u008a\u008c¼ÃM^\u0014R2è¹\r¾Ã,PCK\u0099ÞÇã°9L\u0004\u000b3.®\u0006T½\u0092\u001b\u00adÝ\bõ%¯Áìù\u0085 \u0003QfÛ\n°\u00993Ô\u0091µ\f/Ðð-\u001dy\u0092¡Â\"à\u0081]ÈíÂiú=\u0015bÿDW \u0012ä\u0006\u001b&!À90e\u000e\u0085¢Ó/ß\u0010\u0092B\u001f\u0003\n\u0091\u000f\u0005\u008d\u009f¾q\u0085\u0005\u001aW\u009b\u001f´\u0003\u008bß\u0080\ngò\u0018»\u0099\u009a@Â@Õ\u0006Ç/ÙM]\u0013\u0004¨üú/\t\u0092\u0013¦\u0087N\u001dº2\u0017\u0004\u0012¡\u008d×\u00040¢tÈ\nÀí=ZPd4\u0015×·\fÛæ¥ùU\u0081\u0015\u0018RÎ\u0093\u0093\u0004\u000e\u000b\u0097ý\f-\u001d{\u0086\u008ennå=q~d<ÿ}3ÙKÛ\u0090¡.\u000e`ÉJ_ÇÒJ\t\u0091K\u0093EPá6fB\u008b,j\u0099\u0002ÄµÓÞ\u0097\u0017\u0088Óv\u0011\u0014·ÌøS\u0095Û\u000b\u000bI\u0007xUN\u009f\u001eÆ\u0090\u0002\u0085\u009e\u00055\u0089¡3ï\u0004Ö\u009d5\u0003"
         .length();
      char var11 = 7;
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
                     case 0 -> 122;
                     case 1 -> 115;
                     case 2 -> 34;
                     case 3 -> 106;
                     case 4 -> 61;
                     case 5 -> 74;
                     default -> 78;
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
                     j = new String[27];
                     long var2 = 99853865321858L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "\u0096¤\u0017;á|Ãº\u008b3)òçý\u008cûå\u0013\u0010àø\u009a±|q\u009bAÿs)D\u0080MýxJ\u0090Ó\u0086oÖ8¦âà°÷Æ\u007f\u007fu°\u009eª¯\u009dìàu,,\u0004»?¶¤TF\u0014P\u009c\u000b \u0006ÿkz.4öóTSF\u0080C\u0016C:Ø#¹Þ÷\u009eÂQªá\u001a\u00850pù6\u009dq½¤Lô z\u009bÜ»Eâ2lÐæoï\u001dÜ\u0082Â";
                     int var7 = "\u0096¤\u0017;á|Ãº\u008b3)òçý\u008cûå\u0013\u0010àø\u009a±|q\u009bAÿs)D\u0080MýxJ\u0090Ó\u0086oÖ8¦âà°÷Æ\u007f\u007fu°\u009eª¯\u009dìàu,,\u0004»?¶¤TF\u0014P\u009c\u000b \u0006ÿkz.4öóTSF\u0080C\u0016C:Ø#¹Þ÷\u009eÂQªá\u001a\u00850pù6\u009dq½¤Lô z\u009bÜ»Eâ2lÐæoï\u001dÜ\u0082Â"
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
                                    m = var8;
                                    K = new Integer[18];
                                    long var44 = 99853865321666L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    p = var0;
                                    E = new IdentityHashMap<>();
                                    v = new ArrayList<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "$ßf×À\u009b}\u001fáÌ\u001e\u0092*\u008f\u009a\u0088";
                                 var7 = "$ßf×À\u009b}\u001fáÌ\u001e\u0092*\u008f\u009a\u0088".length();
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

                  var12 = "b\u0099\u008bÅ\u0004TÛTò";
                  var14 = "b\u0099\u008bÅ\u0004TÛTò".length();
                  var11 = 4;
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 824) & 65535;
      if (j[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 236;
            case 1 -> 6;
            case 2 -> 37;
            case 3 -> 165;
            case 4 -> 252;
            case 5 -> 188;
            case 6 -> 8;
            case 7 -> 235;
            case 8 -> 111;
            case 9 -> 25;
            case 10 -> 248;
            case 11 -> 87;
            case 12 -> 206;
            case 13 -> 179;
            case 14 -> 16;
            case 15 -> 115;
            case 16 -> 223;
            case 17 -> 221;
            case 18 -> 132;
            case 19 -> 240;
            case 20 -> 214;
            case 21 -> 63;
            case 22 -> 85;
            case 23 -> 28;
            case 24 -> 219;
            case 25 -> 217;
            case 26 -> 228;
            case 27 -> 149;
            case 28 -> 45;
            case 29 -> 73;
            case 30 -> 224;
            case 31 -> 57;
            case 32 -> 2;
            case 33 -> 167;
            case 34 -> 172;
            case 35 -> 65;
            case 36 -> 225;
            case 37 -> 29;
            case 38 -> 67;
            case 39 -> 166;
            case 40 -> 232;
            case 41 -> 222;
            case 42 -> 177;
            case 43 -> 184;
            case 44 -> 112;
            case 45 -> 159;
            case 46 -> 175;
            case 47 -> 243;
            case 48 -> 216;
            case 49 -> 201;
            case 50 -> 156;
            case 51 -> 62;
            case 52 -> 74;
            case 53 -> 77;
            case 54 -> 147;
            case 55 -> 203;
            case 56 -> 238;
            case 57 -> 71;
            case 58 -> 187;
            case 59 -> 220;
            case 60 -> 244;
            case 61 -> 38;
            case 62 -> 129;
            case 63 -> 99;
            case 64 -> 92;
            case 65 -> 78;
            case 66 -> 145;
            case 67 -> 13;
            case 68 -> 118;
            case 69 -> 143;
            case 70 -> 164;
            case 71 -> 133;
            case 72 -> 72;
            case 73 -> 193;
            case 74 -> 22;
            case 75 -> 141;
            case 76 -> 23;
            case 77 -> 142;
            case 78 -> 254;
            case 79 -> 183;
            case 80 -> 27;
            case 81 -> 227;
            case 82 -> 108;
            case 83 -> 124;
            case 84 -> 182;
            case 85 -> 80;
            case 86 -> 91;
            case 87 -> 100;
            case 88 -> 117;
            case 89 -> 168;
            case 90 -> 35;
            case 91 -> 215;
            case 92 -> 103;
            case 93 -> 146;
            case 94 -> 185;
            case 95 -> 208;
            case 96 -> 189;
            case 97 -> 161;
            case 98 -> 104;
            case 99 -> 131;
            case 100 -> 241;
            case 101 -> 197;
            case 102 -> 97;
            case 103 -> 123;
            case 104 -> 218;
            case 105 -> 84;
            case 106 -> 102;
            case 107 -> 56;
            case 108 -> 250;
            case 109 -> 169;
            case 110 -> 66;
            case 111 -> 126;
            case 112 -> 33;
            case 113 -> 76;
            case 114 -> 121;
            case 115 -> 237;
            case 116 -> 17;
            case 117 -> 11;
            case 118 -> 50;
            case 119 -> 151;
            case 120 -> 36;
            case 121 -> 148;
            case 122 -> 30;
            case 123 -> 140;
            case 124 -> 249;
            case 125 -> 207;
            case 126 -> 93;
            case 127 -> 155;
            case 128 -> 158;
            case 129 -> 15;
            case 130 -> 52;
            case 131 -> 157;
            case 132 -> 170;
            case 133 -> 127;
            case 134 -> 54;
            case 135 -> 226;
            case 136 -> 42;
            case 137 -> 173;
            case 138 -> 137;
            case 139 -> 242;
            case 140 -> 1;
            case 141 -> 152;
            case 142 -> 58;
            case 143 -> 106;
            case 144 -> 196;
            case 145 -> 41;
            case 146 -> 211;
            case 147 -> 44;
            case 148 -> 89;
            case 149 -> 48;
            case 150 -> 20;
            case 151 -> 130;
            case 152 -> 251;
            case 153 -> 31;
            case 154 -> 234;
            case 155 -> 0;
            case 156 -> 198;
            case 157 -> 24;
            case 158 -> 122;
            case 159 -> 231;
            case 160 -> 75;
            case 161 -> 255;
            case 162 -> 68;
            case 163 -> 194;
            case 164 -> 200;
            case 165 -> 209;
            case 166 -> 95;
            case 167 -> 163;
            case 168 -> 192;
            case 169 -> 96;
            case 170 -> 82;
            case 171 -> 5;
            case 172 -> 90;
            case 173 -> 86;
            case 174 -> 239;
            case 175 -> 162;
            case 176 -> 18;
            case 177 -> 70;
            case 178 -> 125;
            case 179 -> 43;
            case 180 -> 136;
            case 181 -> 4;
            case 182 -> 51;
            case 183 -> 210;
            case 184 -> 60;
            case 185 -> 39;
            case 186 -> 40;
            case 187 -> 205;
            case 188 -> 10;
            case 189 -> 81;
            case 190 -> 116;
            case 191 -> 191;
            case 192 -> 212;
            case 193 -> 230;
            case 194 -> 195;
            case 195 -> 14;
            case 196 -> 120;
            case 197 -> 83;
            case 198 -> 190;
            case 199 -> 144;
            case 200 -> 19;
            case 201 -> 213;
            case 202 -> 32;
            case 203 -> 109;
            case 204 -> 204;
            case 205 -> 253;
            case 206 -> 202;
            case 207 -> 107;
            case 208 -> 128;
            case 209 -> 247;
            case 210 -> 233;
            case 211 -> 229;
            case 212 -> 53;
            case 213 -> 7;
            case 214 -> 178;
            case 215 -> 245;
            case 216 -> 61;
            case 217 -> 21;
            case 218 -> 59;
            case 219 -> 171;
            case 220 -> 94;
            case 221 -> 101;
            case 222 -> 9;
            case 223 -> 113;
            case 224 -> 139;
            case 225 -> 150;
            case 226 -> 246;
            case 227 -> 47;
            case 228 -> 180;
            case 229 -> 160;
            case 230 -> 55;
            case 231 -> 46;
            case 232 -> 199;
            case 233 -> 134;
            case 234 -> 79;
            case 235 -> 88;
            case 236 -> 114;
            case 237 -> 154;
            case 238 -> 135;
            case 239 -> 119;
            case 240 -> 138;
            case 241 -> 26;
            case 242 -> 176;
            case 243 -> 110;
            case 244 -> 98;
            case 245 -> 12;
            case 246 -> 49;
            case 247 -> 34;
            case 248 -> 153;
            case 249 -> 186;
            case 250 -> 64;
            case 251 -> 174;
            case 252 -> 69;
            case 253 -> 3;
            case 254 -> 105;
            default -> 181;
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

         j[var3] = new String(var4).intern();
      }

      return j[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5107;
      if (K[var3] == null) {
         K[var3] = (int)(m[var3] ^ var1);
      }

      return K[var3];
   }

   private static final class Inner_j {
      final String T;
      final String p;
      final Runnable k;
      final float[] E = new float[4];
      final dev.purxiy.core.asset.AssetHelper_O t = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O X = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      Inner_j(String var1, String var2, Runnable var3) {
         this.T = var1;
         this.p = var2;
         this.k = var3;
      }
   }

   private static record Inner_r(double I, Consumer<class_746> L) {
      public double at() {
         return this.I;
      }

      public Consumer<class_746> action() {
         return this.L;
      }
   }
}
