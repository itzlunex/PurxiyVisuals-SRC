package dev.purxiy.features.halo;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.gfx.GfxHelper_L;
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

public final class HaloLivePreview implements ScreenListener_T {
   private static final float k = 34.0F;
   private static final float a = 24.0F;
   private static final long Y;
   private static final float M = 0.9F;
   private static final float t = 0.25F;
   private static final float n = 0.55F;
   private static final Map<dev.purxiy.loader.fabric.module.FeatureModule, HaloLivePreview> e;
   @Nullable
   private static HaloLivePreview j;
   private static final List<HaloLivePreview.Inner_i> s;
   private static double i;
   private static long l;
   private final dev.purxiy.loader.fabric.module.FeatureModule b;
   private final HaloSounds m;
   private boolean q;
   private boolean p;
   private boolean S;
   private boolean C;
   private double L;
   private int O;
   private double G;
   private List<HaloSounds.Inner_b> P;
   private double Q;
   private float Z;
   private int I;
   private final double[] T;
   private boolean g;
   private final HaloLivePreview.Inner_r V;
   private final HaloLivePreview.Inner_r y;
   private HaloLivePreview.Inner_r v;
   private HaloLivePreview.Inner_r N;
   private final List<HaloLivePreview.Inner_r> o;
   private final float[] H;
   private final float[] u;
   private boolean U;
   private final dev.purxiy.core.asset.AssetHelper_O f;
   private final dev.purxiy.core.asset.AssetHelper_O r;
   private final dev.purxiy.core.asset.AssetHelper_O w;
   private final dev.purxiy.core.asset.AssetHelper_O J;
   private float X;
   private float W;
   private float R;
   private boolean F;
   private float D;
   private float d;
   private long h;
   private boolean z;
   private final Object A;
   private static final String[] c;
   private static final String[] x;
   private static final long[] B;
   private static final Integer[] E;

   private HaloLivePreview(dev.purxiy.loader.fabric.module.FeatureModule var1, int var2, int var3, HaloSounds var4) {
      super();
      long var5 = (long)var2 << 32 | (long)var3 << 32 >>> 32;
      long var9 = var5 ^ 107619174063062L;
      long var11 = var5 ^ 93947385699005L;
      long var13 = var5 ^ 97328446598561L;
      long var15 = var5 ^ 93625791251462L;
      this.L = -1.0;
      this.G = -1.0;
      this.P = List.of();
      this.Q = -1.0;
      this.Z = 1.0F;
      this.T = new double[a(6779, 958507652545884371L ^ var5)];
      this.o = new ArrayList<>();
      this.H = new float[4];
      boolean var17 = false;
      this.u = new float[4];
      this.f = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.r = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.w = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.J = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.A = new Object();
      this.b = var1;
      this.m = var4;
      this.V = new HaloLivePreview.Inner_r(a(-1218819930 - -11805, -1218819930 - -11585, (int)var5), a(-1218819930 - -11829, 1218819930 - 10343, (int)var5), () -> this.i(2L));
      this.y = new HaloLivePreview.Inner_r(a(-1218819930 - -11811, -1218819930 - -12803, (int)var5), a(-1218819930 - -11809, -1218819930 - -4583, (int)var5), () -> {
         long var3x;
         String var6;
         label40: {
            var3x = var13 ^ 113389950445002L;
            boolean var5x = false;
            this.g = !this.g;
            int var10000 = ((this.g) ? 1 : 0);
            if (var13 > 1L) {
               if (this.g) {
                  var6 = a(-1138342950 + -10352, -1138342950 - -5164, (int)var13);
                  break label40;
               }

               var10000 = -1138342950 + -10345;
            }

            var6 = a(var10000, 1138342950 + 10364, (int)var13);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var6);
         HaloLivePreview var7x = this;
         boolean var10001 = false;
         if (var13 > 0L) {
            if (true) {
               if (!this.g) {
                  return;
               }

               var7x = this;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (!(var7x.Q < 0.0)) {
               return;
            }

            var7x = this;
         }

         var7x.i(var3x);
      });
      Iterator var18 = var4.K.iterator();

      while (true) {
         if (var18.hasNext()) {
            HaloSounds.f var19 = (HaloSounds.f)var18.next();
            if (var3 <= 0) {
               if (var17) {
                  break;
               }

               this.o.add(new HaloLivePreview.Inner_r(var19.label(), var19.icon(), () -> {
                  long var10001 = var9 ^ 63263586239661L;
                  int var4x = (int)((var9 ^ 63263586239661L) >>> 48);
                  int var5x = (int)((var9 ^ 63263586239661L) << 16 >>> 32);
                  int var6 = (int)(var10001 << 48 >>> 48);
                  this.L((char)var4x, var5x, var19, (char)var6);
               }));
            }

            if (!var17) {
               continue;
            }
         }

         if (var2 >= 0) {
            this.v = new HaloLivePreview.Inner_r("", a(-1218819930 - -11821, -1218819930 - -1751, (int)var5), () -> {
               int var10000 = 1130216610 + 13884;
               dev.purxiy.features.halo.HaloHelper_Y.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000, -1130216610 + -11673, (int)var15), 1.1F);
            });
            this.N = new HaloLivePreview.Inner_r(a(-1218819930 - -11832, -1218819930 + -5578, (int)var5), a(-1218819930 - -11827, 1218819930 + 5308, (int)var5), () -> {
               int var10000 = 1675074600 - 28588;
               this.S = true;
               dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000, -1675074600 - -((char)-32503), (int)var11));
            });
         }
         break;
      }
   }

   @Nullable
   public static HaloLivePreview of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 53014991737354L;
      int var3 = (int)((var1 ^ 61891361244772L) >>> 32);
      int var4 = (int)((var1 ^ 61891361244772L) << 32 >>> 32);
      HaloLivePreview var5 = e.get(var0);
      if (var5 == null) {
         HaloSounds var6 = dev.purxiy.features.halo.HaloSounds.of(var0);
         if (var6 == null) {
            return null;
         }

         var5 = new HaloLivePreview(var0, var3, var4, var6);
         e.put(var0, var5);
      }

      return var5;
   }

   static boolean showing(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      HaloLivePreview var1 = j;
      return var1 != null && var1.b == var0 && var1.p;
   }

   static void later(float var0, Consumer<class_746> var1) {
      s.add(new HaloLivePreview.Inner_i(i + (double)var0, var1));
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
         && (j == null || j == this || !j.p);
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
      long var2 = 127336339001441L;
      long var4 = var2 ^ 100839660002338L;
      long var6 = var2 ^ 136142777301080L;
      class_310 var8 = class_310.method_1551();
      if (var1 != this.q) {
         this.q = var1;
         this.F = false;
         if (var1) {
            if (j != null && j != this) {
               j.e(true, var6);
            }

            j = this;
            if (!this.p) {
               this.p = true;
            }

            dev.purxiy.features.halo.HaloHelper_Y.open();
            this.C = false;
            this.L = -1.0;
            this.O = this.o(var4);
            this.G = -1.0;
            this.z = false;
            this.f.snap(0.0F);
            this.w.snap(0.0F);
            this.r();
         } else {
            this.r();
            s.clear();
            this.g = false;
            dev.purxiy.features.halo.HaloHelper_Y.close(ModuleBridge.currentOwner() == null);
            if (var8.field_1724 != null) {
               this.m.closed(var8.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.S;
      this.S = false;
      return var1;
   }

   private void e(boolean var1, long var2) {
      HaloLivePreview var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.q) {
               var10000 = var1;
               var10001 = false;
               if (var2 <= 1L) {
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

                     if (this.q) {
                        this.q = false;
                        this.r();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.m.closed(var5.field_1724);
                        }

                        dev.purxiy.features.halo.HaloHelper_Y.reset();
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

         var6 = j;
      }

      if (var6 == this) {
         j = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 79196214000311L;
      long var3 = var1 ^ 70483476353678L;
      HaloLivePreview var5 = j;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.q && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.q && dev.purxiy.features.halo.HaloHelper_Y.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.halo.HaloHelper_Y.hurry();
            }

            if (!var5.q && !dev.purxiy.features.halo.HaloHelper_Y.active()) {
               var5.e(false, var3);
            }
         } else {
            var5.e(true, var3);
         }
      }
   }

   private void i(long var1) {
      boolean var3 = false;
      class_310 var4 = class_310.method_1551();
      if (true) {
         if (var4.field_1724 != null && this.m.note() == null) {
            this.P = this.m.timeline();
            this.Z = Math.max(0.5F, this.m.length());
            this.Q = i;
            this.I = 0;
            int var5 = 462546030 - 9663;
            int var6 = 462546030 - 11647;
            int var7 = (int)var1;
            dev.purxiy.loader.fabric.FabricListener_W.play("SELECT", 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play("DENY");
      }
   }

   private void L(char var1, int var2, HaloSounds.f var3, char var4) {
      long var5 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      boolean var7 = false;
      class_310 var8 = class_310.method_1551();
      if (true) {
         if (var8.field_1724 != null && this.m.note() == null) {
            var3.action().accept(var8.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(a(241955220 - 18410, -241955220 - -15182, (int)var5));
      }
   }

   private int o(long var1) {
      int var4 = 1;
      boolean var3 = false;
      Iterator var5 = this.b.settings().iterator();

      int var9;
      while (true) {
         if (var5.hasNext()) {
            dev.purxiy.core.setting.Setting var6 = (dev.purxiy.core.setting.Setting)var5.next();

            try {
               var9 = var4;
               if (var1 >= 0L) {
                  short var10 = 11715;
                  long var11 = 5677610504741019466L ^ var1;
                  var9 = var4 * 31;
                  if (var3) {
                     break;
                  }

                  var9 += var6.save().hashCode();
               }

               var4 = var9;
            } catch (RuntimeException var8) {
               short var10001 = 32592;
               long var10002 = 5465143690492022210L ^ var1;
               var4 *= 31;
            }

            if (!var3) {
               continue;
            }
         }

         var9 = var4;
         break;
      }

      return var9;
   }

   private void r() {
      this.Q = -1.0;
      this.I = 0;
      this.P = List.of();
   }
   private void j(long var1) {
      Object var17 = null;
      int var20 = 0;
      HaloLivePreview var24 = null;
      HaloLivePreview var28 = null;
      double var30 = 0.0;
      double var36 = 0.0;
      HaloLivePreview var31 = null;
      byte var37 = 0;
      long var3 = var1 ^ 65299918576078L;
      long var5 = var1 ^ 40418137819528L;
      long var8 = System.nanoTime();
      byte var7 = 0;
      float var10 = l == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - l) / 1.0E9F);
      l = var8;
      i += (double)var10;
      class_746 var11 = class_310.method_1551().field_1724;
      if (var11 != null) {
         label320: {
            double var10000 = this.Q;
            if (var7 == 0) {
               double var10001 = 0.0;
               if (var1 > 1L) {
                  if (!(this.Q >= 0.0)) {
                     break label320;
                  }

                  var10000 = i;
                  var10001 = this.Q;
               }

               var10000 -= var10001;
            }

            double var12 = var10000;

            byte var32;
            label307: {
               label306: {
                  label321: {
                     while (true) {
                        if (this.I < this.P.size()) {
                           var17 = this;
                           if (var1 > 0L) {
                              if (var7 != 0) {
                                 break label321;
                              }

                              var17 = this.P.get(this.I);
                           }

                           var10000 = (double)((HaloSounds.Inner_b)(Object)var17).at();
                           if (var7 != 0) {
                              break;
                           }

                           if (var10000 <= var12) {
                              Object var19 = this;
                              if (var7 == 0) {
                                 if (this.I < this.T.length) {
                                    this.T[this.I] = i;
                                 }

                                 var19 = this.P.get(this.I++);
                              }

                              ((HaloSounds.Inner_b)var19).action().accept(var11);
                              if (var7 == 0) {
                                 continue;
                              }
                           }
                        }

                        if (var1 < 0L) {
                           break label320;
                        }

                        var10000 = var12;
                        break;
                     }

                     double var38;
                     var20 = (var38 = var10000 - (double)(this.Z + (this.g ? 0.9F : 0.0F))) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                     var32 = var7;
                     if (var1 <= 0L) {
                        break label307;
                     }

                     if (var7 != 0) {
                        break label306;
                     }

                     if (var20 < 0) {
                        break label320;
                     }

                     var17 = this;
                  }

                  var20 = ((((HaloLivePreview)var17).g) ? 1 : 0);
               }

               var32 = var7;
            }

            label277:
            if (var32 == 0) {
               if (var20 != 0) {
                  var20 = ((this.q) ? 1 : 0);
                  if (var7 != 0) {
                     break label277;
                  }

                  if (this.q) {
                     this.i(var3);
                     if (var7 == 0) {
                        break label320;
                     }
                  }
               }

               double var39;
               var20 = (var39 = var12 - ((double)this.Z + 1.2)) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
            }

            if (var20 >= 0) {
               this.r();
            }
         }

         Iterator var14 = s.iterator();

         int var22;
         label266:
         while (true) {
            Object var21;
            if (var14.hasNext()) {
               var21 = var14.next();
            } else {
               var21 = this;
               if (var1 > 1L) {
                  var22 = this.o(var5);
                  break;
               }
            }

            do {
               HaloLivePreview.Inner_i var13 = (HaloLivePreview.Inner_i)var21;
               var22 = var7;
               if (var1 > 1L) {
                  if (var7 == 0) {
                     double var40;
                     var22 = (var40 = var13.k - i) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label266;
                     }

                     if (var22 <= 0) {
                        var14.remove();
                        var13.z.accept(var11);
                        if (var7 == 0) {
                           continue label266;
                        }
                     } else if (var7 == 0) {
                        continue label266;
                     }
                  } else {
                     var13.z.accept(var11);
                     if (var7 == 0) {
                        continue label266;
                     }
                  }
               } else {
                  if (var7 != 0) {
                     break label266;
                  }

                  if (var7 <= 0) {
                     var14.remove();
                     var13.z.accept(var11);
                     if (var7 == 0) {
                        continue label266;
                     }
                  } else if (var7 == 0) {
                     continue label266;
                  }
               }

               var21 = this;
            } while (var1 <= 1L);

            var22 = this.o(var5);
            break;
         }

         int var35;
         label227: {
            label226: {
               label327: {
                  label328: {
                     int var15 = var22;
                     var22 = var15;
                     var35 = var7;
                     if (var1 >= 1L) {
                        if (var7 != 0) {
                           break label328;
                        }

                        var35 = this.O;
                     }

                     if (var15 != var35) {
                        this.O = var15;
                        this.G = i;
                     }

                     var24 = this;
                     if (var7 != 0) {
                        break label327;
                     }

                     double var41;
                     var22 = (var41 = this.G - 0.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                  }

                  if (var22 >= 0) {
                     double var42;
                     var22 = (var42 = i - this.G - 0.55F) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label226;
                     }

                     if (var22 >= 0) {
                        label210: {
                           label330: {
                              this.G = -1.0;
                              double var26 = this.Q;
                              double var34 = 0.0;
                              if (var7 == 0) {
                                 if (!(this.Q >= 0.0)) {
                                    break label330;
                                 }

                                 var26 = i - this.Q;
                                 var34 = (double)this.Z;
                              }

                              double var43;
                              var22 = (var43 = var26 - var34) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                              if (var7 != 0) {
                                 break label210;
                              }

                              if (var22 < 0) {
                                 var22 = 1;
                                 break label210;
                              }
                           }

                           var22 = 0;
                        }

                        int var16 = var22;
                        var24 = this;
                        if (var7 != 0) {
                           break label327;
                        }

                        label199:
                        if (this.q) {
                           var24 = this;
                           if (var7 != 0) {
                              break label327;
                           }

                           var22 = ((this.C) ? 1 : 0);
                           if (var1 >= 1L) {
                              if (!this.C) {
                                 break label199;
                              }

                              var22 = var16;
                           }

                           var35 = var7;
                           if (var1 < 0L) {
                              break label227;
                           }

                           if (var7 != 0) {
                              break label226;
                           }

                           if (var22 == 0) {
                              var24 = this;
                              if (var7 != 0) {
                                 break label327;
                              }

                              if (this.m.note() == null) {
                                 this.i(var3);
                              }
                           }
                        }
                     }
                  }

                  var24 = this;
               }

               var22 = ((var24.q) ? 1 : 0);
            }

            var35 = var7;
         }

         if (var1 > 0L) {
            if (var35 == 0) {
               if (var22 == 0) {
                  return;
               }

               var22 = ((dev.purxiy.features.halo.HaloHelper_Y.settled()) ? 1 : 0);
            }

            var35 = var7;
         }

         label333: {
            if (var35 == 0) {
               if (var22 == 0) {
                  return;
               }

               var28 = this;
               if (var7 != 0) {
                  break label333;
               }

               double var44;
               var22 = (var44 = this.L - 0.0) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
            }

            if (var22 < 0) {
               this.L = i;
            }

            var28 = this;
         }

         label161: {
            label335: {
               label159: {
                  label336: {
                     var22 = ((var28.C) ? 1 : 0);
                     if (var7 == 0) {
                        if (var28.C) {
                           return;
                        }

                        var30 = i;
                        var36 = this.L;
                        if (var1 < 1L) {
                           break label159;
                        }

                        var30 = i - this.L;
                        if (var7 != 0) {
                           break label336;
                        }

                        double var45;
                        var22 = (var45 = var30 - 0.25) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                     }

                     if (var22 < 0) {
                        return;
                     }

                     var31 = this;
                     var37 = var7;
                     if (var1 <= 0L) {
                        break label161;
                     }

                     if (var7 != 0) {
                        break label335;
                     }

                     this.C = true;
                     var30 = this.Q;
                  }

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
            if (var31.m.note() != null) {
               return;
            }

            var31 = this;
         }

         var31.i(var3);
      }
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3) {
      long var4 = 89791259112357L;
      long var10001 = var4 ^ 97681101170405L;
      int var6 = (int)((var4 ^ 97681101170405L) >>> 32);
      int var7 = (int)((var4 ^ 97681101170405L) << 32 >>> 56);
      int var8 = (int)(var10001 << 40 >>> 40);
      long var9 = var4 ^ 77435452056396L;
      var10001 = var4 ^ 113894401568055L;
      int var11 = (int)((var4 ^ 113894401568055L) >>> 32);
      int var12 = (int)((var4 ^ 113894401568055L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var4 ^ 102331387016814L;
      long var16 = var4 ^ 118647919096411L;
      this.j(var14);
      dev.purxiy.gfx.GfxAlphaDepth var18 = var1.canvas;
      this.X = var3;
      this.W = var18.width();
      this.R = var18.height();
      float var19 = 16.0F;
      float var20 = Math.max(var19 + 200.0F, var3 - 16.0F);
      float var21 = (var19 + var20) / 2.0F;
      float var22 = 110.0F;
      dev.purxiy.features.halo.HaloHelper_Y.frame(var21 / this.W * 2.0F - 1.0F, 1.0F - (this.R - var22) / this.R);
      float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(r((dev.purxiy.features.halo.HaloHelper_Y.progress() - 0.62F) / 0.38F, var16));
      float var24 = this.f.target(this.q ? var23 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.F) {
         var1.claim(this.A, dev.purxiy.ui.canvas.UiCanvas.e.MOVE);
      }

      if (var24 <= 0.01F) {
         this.H[2] = 0.0F;
      } else {
         var18.pushAlpha(var24);
         float var25 = (1.0F - var24) * 18.0F;
         this.Y(var1, var18, var6, var19, (byte)var7, var20, var25, var8);
         this.D(var11, var1, (char)var12, var18, var25, (char)var13);
         this.u(var1, var18, var9, var19, var24);
         var18.popAlpha();
      }
   }

   private void Y(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, int var3, float var4, byte var5, float var6, float var7, int var8) {
      dev.purxiy.gfx.GfxAlphaDepth var52 = null;
      boolean var37 = false;
      int var56 = 0;
      byte var57 = 0;
      boolean var58 = false;
      dev.purxiy.gfx.GfxAlphaDepth var60 = null;
      byte var62 = 0;
      byte var65 = 0;
      long var9 = (long)var3 << 32 | (long)var5 << 56 >>> 32 | (long)var8 << 40 >>> 40;
      long var11 = var9 ^ 120164528171960L;
      long var13 = var9 ^ 77046418395253L;
      long var15 = var9 ^ 17443198560936L;
      long var17 = var9 ^ 86043467054811L;
      long var19 = var9 ^ 56349841167550L;
      String var22 = a(256635060 + 18226, 256635060 + 23924, (int)var9);
      float var23 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var22, 9.5F);
      List var24 = this.I();
      byte var21 = 0;
      this.U = false;
      float var25 = this.h(var2, var15, var24);
      float var74;
      int var10000 = (var74 = 32.0F + var23 + var25 + 10.0F - (var6 - var4)) == 0.0F ? 0 : (var74 < 0.0F ? -1 : 1);
      if (var21 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var26;
      var26 = var10000;
      var10000 = var26;
      label339:
      if (var21 == 0) {
         if (var26 != 0) {
            float var75;
            var10000 = (var75 = 26.0F + var25 + 10.0F - (var6 - var4)) == 0.0F ? 0 : (var75 < 0.0F ? -1 : 1);
            if (var21 != 0) {
               break label339;
            }

            if (var10000 > 0) {
               this.U = true;
               var25 = this.h(var2, var15, var24);
            }
         }

         var10000 = var26;
      }

      float var27;
      float var29;
      float var30;
      label331: {
         float var31;
         label343: {
            var27 = var10000 != 0 ? 26.0F : 32.0F + var23;
            float var28 = var27 + var25 + 10.0F;
            var29 = Math.max(var4, (var4 + var6) / 2.0F - var28 / 2.0F);
            var30 = this.R - 22.0F - 34.0F + var7;
            this.H[0] = var29;
            this.H[1] = var30 - 24.0F - 8.0F;
            this.H[2] = var28;
            this.H[3] = 66.0F;
            var2.shadow(var29, var30, var28, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, a(19002, 7026567804664521137L ^ var9));
            var2.roundRect(var29, var30, var28, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(22904, 1343155275952993012L ^ var9)));
            var2.roundRectOutlineGradient(
               var29, var30, var28, 34.0F, 17.0F, 1.0F, 90.0F, a(25495, 7265895371920640024L ^ var9), a(3415, 6518680242255980243L ^ var9)
            );
            var31 = var30 + 17.0F;
            float var32 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var1.time * 3.2F));
            if (var3 > 0) {
               var52 = var2;
               if (var21 != 0) {
                  break label343;
               }

               var2.glowCircle(var29 + 12.0F + 6.0F, var31, 3.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F * var32));
               var2.circle(var29 + 12.0F + 6.0F, var31, 3.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, var32));
            }

            if (var26 != 0) {
               break label331;
            }

            var52 = var2;
         }

         var52.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var22, var29 + 12.0F + 14.0F + 6.0F, var31, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      float var33;
      label321: {
         label344: {
            var33 = var29 + var27;
            double var53 = this.Q;
            double var10001 = 0.0;
            if (var21 == 0) {
               if (!(this.Q >= 0.0)) {
                  break label344;
               }

               var53 = i - this.Q;
               var10001 = (double)this.Z;
            }

            double var76;
            var10000 = (var76 = var53 - var10001) == 0.0 ? 0 : (var76 < 0.0 ? -1 : 1);
            if (var21 != 0) {
               break label321;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label321;
            }
         }

         var10000 = 0;
      }

      int var34 = var10000;
      float var35 = this.J.target(var34 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));

      for (HaloLivePreview.Inner_r _f_var37 : (List<Inner_r>)var24) {
         Object var69 = null;
         label346: {
            float var38 = this.Q(_f_var37, var11) ? 14.0F : 5.0F;
            byte var55 = var21;
            if (var3 > 0) {
               if (var21 != 0) {
                  break label346;
               }

               var55 = ((this.Q(_f_var37, var11)) ? (byte)1 : (byte)0);
            }

            if (var55 != 0) {
               var2.rect(var33 + var38 / 2.0F - 0.5F, var30 + 9.0F, 1.0F, 16.0F, a(24393, 6132903712593917132L ^ var9));
            }

            var33 += var38;
         }

         float var39;
         float var40;
         float var41;
         label300: {
            var39 = this.q(var2, var13, _f_var37);
            var40 = 24.0F;
            var41 = var30 + (34.0F - var40) / 2.0F;
            _f_var37.f[0] = var33;
            _f_var37.f[1] = var41;
            _f_var37.f[2] = var39;
            _f_var37.f[3] = var40;
            if (_f_var37 == this.v) {
               var56 = ((dev.purxiy.features.halo.HaloHelper_Y.moved()) ? 1 : 0);
               if (var21 != 0) {
                  break label300;
               }

               if (var56 == 0) {
                  var56 = 0;
                  break label300;
               }
            }

            var56 = 1;
         }

         byte var42;
         label293: {
            label347: {
               var42 = (byte)(var56);
               var57 = var42;
               byte var70 = var21;
               if (var3 >= 0) {
                  if (var21 == 0) {
                     if (var42 == 0) {
                        break label347;
                     }

                     var57 = ((this.F) ? (byte)1 : (byte)0);
                  }

                  var70 = var21;
               }

               if (var3 >= 0) {
                  if (var70 == 0) {
                     if (var57 != 0) {
                        break label347;
                     }

                     var57 = ((var1.masked()) ? (byte)1 : (byte)0);
                  }

                  var70 = var21;
               }

               if (var3 >= 0) {
                  if (var70 == 0) {
                     if (var57 != 0) {
                        break label347;
                     }

                     var57 = ((X(_f_var37.f, var1.mouseX, var1.mouseY, var17)) ? (byte)1 : (byte)0);
                  }

                  var70 = var21;
               }

               if (var70 != 0) {
                  break label293;
               }

               if (var57 != 0) {
                  var57 = 1;
                  break label293;
               }
            }

            var57 = 0;
         }

         byte var43 = var57;
         if (var43 != 0) {
            var1.claim(_f_var37, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float var44;
         label263: {
            var44 = _f_var37.h.target(var43 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            float var45 = _f_var37.l.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
            var2.push();
            var2.scaleAround(1.0F - 0.05F * var45, var33 + var39 / 2.0F, var41 + var40 / 2.0F);
            if (_f_var37 == this.y) {
               var58 = this.g;
               if (var21 != 0) {
                  break label263;
               }

               if (this.g) {
                  var58 = ((1) != 0);
                  break label263;
               }
            }

            var58 = ((0) != 0);
         }

         byte var46;
         label256: {
            float var71;
            float var10002;
            float var10003;
            float var10004;
            float var10005;
            float var10006;
            int var10007;
            label255: {
               label254: {
                  label348: {
                     label252: {
                        label349: {
                           var46 = ((var58) ? (byte)1 : (byte)0);
                           var10000 = var21;
                           if (var5 > 0) {
                              if (var21 == 0) {
                                 if (_f_var37 != this.V) {
                                    break label349;
                                 }

                                 var2.glow(
                                    var33,
                                    var41,
                                    var39,
                                    var40,
                                    var40 / 2.0F,
                                    12.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var44 + 0.15F * var35)
                                 );
                                 if (var5 <= 0) {
                                    break label256;
                                 }

                                 var60 = var2;
                                 var71 = var33;
                                 var10002 = var41;
                                 var10003 = var39;
                                 var10004 = var40;
                                 var10005 = var40 / 2.0F;
                                 var10006 = 0.0F;
                                 var10007 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.88F + 0.12F * var44);
                                 if (var21 != 0) {
                                    break label255;
                                 }

                                 var2.roundRectGradient(
                                    var33,
                                    var41,
                                    var39,
                                    var40,
                                    var10005,
                                    0.0F,
                                    var10007,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.88F + 0.12F * var44)
                                 );
                              }

                              float var77;
                              var10000 = (var77 = var35 - 0.01F) == 0.0F ? 0 : (var77 < 0.0F ? -1 : 1);
                           }

                           if (var10000 <= 0) {
                              break label348;
                           }

                           double var61 = this.Q;
                           if (var21 == 0) {
                              double var72 = 0.0;
                              if (var5 > 0) {
                                 if (!(this.Q >= 0.0)) {
                                    break label348;
                                 }

                                 var61 = i - this.Q;
                                 var72 = (double)this.Z;
                              }

                              var61 /= var72;
                           }

                           float var47 = r((float)var61, var19);
                           var62 = var21;
                           var2.pushClip(var33, var41, var39, var40, var40 / 2.0F);
                           if (var5 < 0) {
                              break label252;
                           }

                           var2.rect(var33, var41, var39 * var47, var40, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.13F * var35));
                           var2.popClip();
                           if (var21 == 0) {
                              break label348;
                           }
                        }

                        var62 = var46;
                     }

                     label230: {
                        if (var3 >= 0) {
                           if (var62 == 0) {
                              break label230;
                           }

                           var60 = var2;
                           var71 = var33;
                           var10002 = var41;
                           var10003 = var39;
                           if (var8 < 0) {
                              break label254;
                           }

                           var2.roundRectGradient(
                              var33,
                              var41,
                              var39,
                              var40,
                              var40 / 2.0F,
                              0.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.7F + 0.2F * var44),
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.7F + 0.2F * var44)
                           );
                           var62 = var21;
                        }

                        if (var62 == 0) {
                           break label348;
                        }
                     }

                     var2.roundRect(
                        var33,
                        var41,
                        var39,
                        var40,
                        var40 / 2.0F,
                        dev.purxiy.gfx.GfxHelper_L.lerp(a(12662, 9122746547304979190L ^ var9), a(1494, 6163164102944255576L ^ var9), var44)
                     );
                  }

                  var60 = var2;
                  var71 = var33;
                  var10002 = var41;
                  var10003 = var39;
               }

               var10004 = var40;
               var10005 = var40 / 2.0F;
               var10006 = 1.0F;
               var10007 = dev.purxiy.gfx.GfxHelper_L.lerp(a(15961, 333686682809652681L ^ var9), a(2863, 5481641486156226732L ^ var9), var44);
            }

            var60.roundRectOutline(var71, var10002, var10003, var10004, var10005, var10006, var10007);
         }

         label360: {
            label211:
            if (_f_var37 != this.V) {
               var10000 = var46;
               byte var73 = var21;
               if (var8 >= 0) {
                  if (var21 == 0) {
                     if (var46 != 0) {
                        break label211;
                     }

                     var10000 = var42;
                  }

                  var73 = var21;
               }

               if (var73 == 0) {
                  if (var10000 != 0) {
                     var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var44);
                     break label360;
                  }

                  var10000 = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var10000 = dev.purxiy.gfx.GfxHelper_L.withAlpha(var10000, 0.6F);
               break label360;
            }

            var10000 = dev.purxiy.ui.theme.ThemePalette.TEXT;
         }

         label196: {
            label353: {
               int var50;
               label354: {
                  var50 = var10000;
                  var65 = var21;
                  if (var8 >= 0) {
                     if (var21 == 0) {
                        if (!_f_var37.c.isEmpty()) {
                           HaloLivePreview var66 = this;
                           if (var21 == 0) {
                              if (!this.U) {
                                 break label354;
                              }

                              var66 = this;
                           }

                           if (!var66.o.contains(_f_var37)) {
                              break label354;
                           }
                        }

                        var2.icon(_f_var37.I, var33 + var39 / 2.0F, var41 + var40 / 2.0F, 12.0F, var50);
                     }

                     var65 = var21;
                  }

                  if (var8 < 0) {
                     break label196;
                  }

                  if (var65 == 0) {
                     break label353;
                  }
               }

               label178: {
                  label177: {
                     HaloLivePreview.Inner_r var67 = _f_var37;
                     if (var21 == 0) {
                        if (_f_var37 == this.V) {
                           float var78;
                           var10000 = (var78 = var35 - 0.5F) == 0.0F ? 0 : (var78 < 0.0F ? -1 : 1);
                           if (var3 < 0) {
                              break label177;
                           }

                           if (var10000 > 0) {
                              var10000 = 256635060 + 18238;
                              break label177;
                           }
                        }

                        var67 = _f_var37;
                     }

                     var69 = var67.I;
                     break label178;
                  }

                  var69 = a(var10000, 256635060 + 11775, (int)var9);
               }

               String var48 = (String)var69;
               int var49 = _f_var37 == this.N ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var44) : var50;
               var2.icon(var48, var33 + 11.0F + 5.5F, var41 + var40 / 2.0F, 11.0F, var49);
               var2.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  _f_var37.c,
                  var33 + 11.0F + 11.0F + 5.0F,
                  var41 + var40 / 2.0F,
                  9.0F,
                  var50,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
            }

            var2.pop();
            var65 = var21;
            var33 += var39;
         }

         if (var65 != 0) {
            break;
         }
      }
   }

   private List<HaloLivePreview.Inner_r> I() {
      ArrayList var1 = new ArrayList();
      var1.add(this.V);
      var1.add(this.y);
      var1.addAll(this.o);
      var1.add(this.v);
      var1.add(this.N);
      return var1;
   }

   private boolean Q(HaloLivePreview.Inner_r var1, long var2) {
      boolean var4 = false;
      return var1 == this.V || var1 == this.v || !this.o.isEmpty() && var1 == this.o.getFirst();
   }

   private float h(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, List var4) {
      long var5 = var2 ^ 81155751754461L;
      long var7 = var2 ^ 108390808502544L;
      float var10 = 0.0F;
      boolean var9 = false;
      Iterator var11 = var4.iterator();

      float var10000;
      while (true) {
         if (var11.hasNext()) {
            HaloLivePreview.Inner_r var12 = (HaloLivePreview.Inner_r)var11.next();
            var10000 = var10;
            if (var9) {
               break;
            }

            float var10001 = this.q(var1, var5, var12);
            int var10002 = ((this.Q(var12, var7)) ? 1 : 0);
            if (!var9) {
               var10002 = var10002 != 0 ? a(18481, 5542128758589868312L ^ var2) : 5;
            }

            var10 += var10001 + (float)var10002;
            if (!var9) {
               continue;
            }
         }

         var10000 = var10;
         break;
      }

      return var10000;
   }

   private float q(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, HaloLivePreview.Inner_r var4) {
      boolean var5 = false;
      return !var4.c.isEmpty() && (!this.U || !this.o.contains(var4)) ? 27.0F + var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var4.c, 9.0F) + 12.0F : 28.0F;
   }
   private void D(int var1, dev.purxiy.ui.canvas.UiCanvas var2, char var3, dev.purxiy.gfx.GfxAlphaDepth var4, float var5, char var6) {
      float var44 = 0.0F;
      dev.purxiy.core.asset.AssetHelper_O var46 = null;
      double var48 = 0.0;
      float var51 = 0.0F;
      float var53 = 0.0F;
      long var7 = (long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long var9 = var7 ^ 17184401434140L;
      long var11 = var7 ^ 13738598653804L;
      float var14 = this.H[0] + this.H[2] / 2.0F;
      float var15 = this.R - 22.0F - 34.0F - 8.0F - 24.0F + var5;
      String var16 = this.m.note();
      byte var13 = 0;
      if (var16 != null) {
         float var39 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var16, 8.5F);
         float var40 = var39 + 40.0F;
         float var41 = var14 - var40 / 2.0F;
         this.c(var4, var9, var41, var15, var40);
         var4.icon(a(860081340 - (char)-12149, -859950270 + -((char)-9470), (int)var7), var41 + 16.0F, var15 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var16, var41 + 28.0F, var15 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var43;
         label169: {
            HaloLivePreview var10000 = this;
            if (var13 == 0) {
               if (this.Q >= 0.0) {
                  var43 = this.P;
                  break label169;
               }

               var10000 = this;
            }

            var43 = var10000.m.timeline();
         }

         List var17 = var43;
         int var18 = var17.size();
         if (var18 != 0) {
            float var47 = 0.0F;
            float var19 = 18.0F;
            float[] var20 = new float[var18];
            float var21 = 0.0F;
            int var22 = 0;

            label162:
            while (true) {
               if (var22 < var18) {
                  var20[var22] = 12.0F + var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((HaloSounds.Inner_b)var17.get(var22)).label(), 8.5F);
                  var44 = var21;
               } else {
                  var44 = var21;
                  if (var1 >= 0) {
                     var44 = var21 + 28.0F;
                     break;
                  }
               }

               do {
                  if (var13 != 0) {
                     break label162;
                  }

                  var21 = var44 + var20[var22] + (var22 > 0 ? var19 : 0.0F);
                  var22++;
                  if (var13 == 0) {
                     continue label162;
                  }

                  var44 = var21;
               } while (var1 < 0);

               var44 = var21 + 28.0F;
               break;
            }

            label147: {
               label146: {
                  float var42 = var44;
                  HaloLivePreview var45 = this;
                  if (var13 == 0) {
                     var46 = this.r;
                     if (var1 < 0) {
                        break label146;
                     }

                     if (this.r.value() <= 0.0F) {
                        var46 = this.r.snap(var42);
                        break label146;
                     }

                     var45 = this;
                  }

                  var47 = var45.r.target(var42).update(var2.dt);
                  break label147;
               }

               var47 = var46.value();
            }

            float var25;
            float var23 = var47;
            float var24 = var14 - var23 / 2.0F;
            this.u[0] = var24;
            this.u[1] = var15;
            this.u[2] = var23;
            this.u[3] = 24.0F;
            this.c(var4, var9, var24, var15, var23);
            var25 = var15 + 12.0F;
            var48 = this.Q;
            label137:
            if (var13 == 0) {
               double var10001 = 0.0;
               if (var3 > 0) {
                  if (!(this.Q >= 0.0)) {
                     var48 = -1.0;
                     break label137;
                  }

                  var48 = i;
                  var10001 = this.Q;
               }

               var48 -= var10001;
            }

            double var26 = var48;
            float var28 = var14 - var21 / 2.0F;
            int var29 = 0;

            while (var29 < var18) {
               HaloSounds.Inner_b var30 = (HaloSounds.Inner_b)var17.get(var29);
               double var60;
               int var49 = (var60 = var26 - (double)var30.at()) == 0.0 ? 0 : (var60 < 0.0 ? -1 : 1);
               if (var13 == 0) {
                  var49 = var49 >= 0 ? 1 : 0;
               }

               int var31;
               label126: {
                  label125: {
                     var31 = var49;
                     int var50 = var31;
                     int var55 = var13;
                     if (var1 >= 0) {
                        if (var13 == 0) {
                           if (var31 == 0) {
                              break label125;
                           }

                           var50 = var29;
                        }

                        var55 = this.T.length;
                     }

                     if (var50 < var55) {
                        var51 = (float)(i - this.T[var29]);
                        break label126;
                     }
                  }

                  var51 = 99.0F;
               }

               float var32 = var51;
               float var33 = var31 != 0 ? (float)Math.exp((double)(-var32 / 0.18F)) : 0.0F;
               float var34 = var28 + 3.5F;
               int var52 = var29;
               if (var13 == 0) {
                  float var56;
                  label112: {
                     label111: {
                        label110:
                        if (var29 > 0) {
                           HaloSounds.Inner_b var35 = (HaloSounds.Inner_b)var17.get(var29 - 1);
                           var53 = var28;
                           var56 = var19;
                           if (var3 <= 0) {
                              break label112;
                           }

                           float var36 = var28 - var19 + 3.0F;
                           var53 = var28;
                           if (var13 != 0) {
                              break label111;
                           }

                           float var37 = var28 - 3.0F;
                           var4.rect(var36, var25 - 0.5F, var37 - var36, 1.0F, a(12906, 544539060513411632L ^ var7));
                           double var54 = var26;
                           HaloSounds.Inner_b var57 = var35;
                           if (var6 > 0) {
                              if (!(var26 >= (double)var35.at())) {
                                 break label110;
                              }

                              var54 = var26;
                              var57 = var35;
                           }

                           float var38 = r((float)((var54 - (double)var57.at()) / (double)Math.max(0.05F, var30.at() - var35.at())), var11);
                           var4.rect(var36, var25 - 0.75F, (var37 - var36) * var38, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.85F));
                        }

                        var53 = var33;
                     }

                     var56 = 0.01F;
                  }

                  float var61;
                  var52 = (var61 = var53 - var56) == 0.0F ? 0 : (var61 < 0.0F ? -1 : 1);
               }

               if (var52 > 0) {
                  var4.glowCircle(var34, var25, 3.5F + 3.0F * var33, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F * var33));
               }

               float var10003 = 3.0F + 1.2F * var33;
               int var10004 = var31;
               if (var13 == 0) {
                  var10004 = var31 != 0 ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, -1, 0.5F * var33) : a(14538, 4743573195684747423L ^ var7);
               }

               var4.circle(var34, var25, var10003, var10004);
               dev.purxiy.gfx.font.FontResource var58 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               String var10002 = var30.label();
               var10003 = var28 + 7.0F + 5.0F;
               int var10006 = var31;
               if (var13 == 0) {
                  var10006 = var31 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var4.text(var58, var10002, var10003, var25, 8.5F, var10006, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               var28 += var20[var29] + var19;
               var29++;
               if (var13 != 0) {
                  break;
               }
            }
         }
      }
   }

   private void c(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, float var4, float var5, float var6) {
      short var10010 = 2352;
      long var10011 = 1393480641117097843L ^ var2;
      var1.shadow(var4, var5, var6, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1342177280);
      short var10006 = 14467;
      long var10007 = 8428912282599308996L ^ var2;
      var1.roundRect(var4, var5, var6, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-703525600));
      short var7 = 11415;
      long var10008 = 7951450702962305755L ^ var2;
      var1.roundRectOutline(var4, var5, var6, 24.0F, 12.0F, 1.0F, 452984831);
   }

   private void u(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, long var3, float var5, float var6) {
      long var7;
      int var10000;
      label49: {
         var7 = var3 ^ 50965388503143L;
         boolean var9 = false;
         label39:
         if (this.q && !this.z) {
            var10000 = ((dev.purxiy.features.halo.HaloHelper_Y.settled()) ? 1 : 0);
            if (true) {
               if (var10000 == 0) {
                  break label39;
               }

               double var17;
               var10000 = (var17 = this.L - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            }

            if (false) {
               break label49;
            }

            if (var10000 < 0 || i - this.L < 9.0) {
               var10000 = 1;
               break label49;
            }
         }

         var10000 = 0;
      }

      int var10 = var10000;
      float var11 = this.w.target(var10 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt) * 0.6F);
      if (!(var11 <= 0.01F)) {
         String var12 = a(1887932280 - (char)-25295, 1887932280 - (char)-3798, (int)var3);
         float var13 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, 8.5F);
         float var14 = var13 + 40.0F;
         float var15 = 22.0F - (1.0F - var11) * 6.0F;
         float var16 = Math.max(var5, (var5 + this.X - 16.0F) / 2.0F - var14 / 2.0F);
         var2.pushAlpha(var11 / Math.max(var6, 0.01F) * var6);
         this.c(var2, var7, var16, var15, var14);
         var2.icon("mouse", var16 + 16.0F, var15 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, var16 + 28.0F, var15 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var2.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 65589094995016L;
      long var6 = var4 ^ 137007975170003L;
      if (!this.q) {
         return false;
      } else if (this.H[2] > 0.0F && X(this.H, var1, var2, var6)) {
         if (var3 == 0) {
            for (HaloLivePreview.Inner_r var9 : this.I()) {
               if (X(var9.f, var1, var2, var6) && (var9 != this.v || dev.purxiy.features.halo.HaloHelper_Y.moved())) {
                  var9.l.snap(1.0F).target(0.0F);
                  var9.V.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var8 = System.currentTimeMillis();
         if (var3 == 0 && var8 - this.h < 320L) {
            this.h = 0L;
            if (dev.purxiy.features.halo.HaloHelper_Y.moved()) {
               dev.purxiy.features.halo.HaloHelper_Y.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.h = var8;
            this.F = true;
            this.D = var1;
            this.d = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.F) {
         float var3 = var1 - this.D;
         float var4 = var2 - this.d;
         this.D = var1;
         this.d = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.halo.HaloHelper_Y.drag(var3, var4);
            this.z = true;
            this.h = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.F = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.q && var3 != 0.0) {
         dev.purxiy.features.halo.HaloHelper_Y.zoom(var3);
         this.z = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 112071331353426L;
      long var4 = var2 ^ 90390681407319L;
      if (!this.q) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.V.l.snap(1.0F).target(0.0F);
               this.i(var4);
               return true;
            case 76:
               this.y.V.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static HaloLivePreview current() {
      return j;
   }

   String describe() {
      long var1 = 42521478959595L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.b.id(), this.q, this.p, null, null, null, null};
      String var10005;
      if (this.Q >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", i - this.Q);
      } else {
         int var4 = 1302704730 + (char)-16143;
         int var5 = -1302704730 + -25006;
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.g;
      var3[5] = i;
      var3[6] = dev.purxiy.features.halo.HaloHelper_Y.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean X(float[] var0, float var1, float var2, long var3) {
      boolean var5 = false;
      return var0[2] > 0.0F && var1 >= var0[0] && var1 <= var0[0] + var0[2] && var2 >= var0[1] && var2 <= var0[1] + var0[3];
   }

   private static float r(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static void closeOwned() {
      long var0 = 48239081235727L;
      long var2 = var0 ^ 39318041972022L;
      if (j != null) {
         j.e(true, var2);
      }

      dev.purxiy.features.halo.HaloHelper_Y.reset();
      e.clear();
      s.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "¨P¦ \fß_Q\u0092`ª\u0093\u008f\u0087Huè\tÎ\u000fYX\u001a \u0010wG\b_à\u008e%c#T\t\u0004\u009e÷èj\f·î\\¤Ál§W\u0001S¥\u008b<ä\u0083$Z\u0002í\u0099\u0095\nü¸<\u0017Á\u009e\u0004\u0015\u008fÑÝ»eP\u0091jÃ\u008f\u001fgý\u0084¬Ì&ò^¶sðô?ÕÏ*Ã\u0017\u0019.²\u008e#\u008d^K8\bÀÓYu\u00022X\u0005H½ri·@\\\u0081?3XØ\u0089\u0000`RÚq¸\u0080\u0080\u008d@\u0005eb\u00ad\u001e\u000e»îâ×õkïµ0/\u009dÔ9\u007fÑ\u0015\bpÌ®F\u0087)ÂÓÚwN\u0013÷2\u0090 ¡à÷´m\u0098È»\u0004#\u0015Fb-Ñþ\u007f\rÔñ\u0002\t\u0004\u00ad\u009aÅÁ:Ú\bê\u0000þî××\u000fÊ:\u0014C¦\u0087ùÆkZH\b\u0080¡\u0091\u0001Ù+P~þõ\u0007BÛni¿±\r\u00064Ðêê\t¥\u0006÷9«Ó¸\u0086\u0005\u001eao\u0085\u0081\u0005\u0007\u009e\u0093\u008d\u0002\u0003É\u0086¼\u0004¥Î²\u0019\u0004ß\u000b`\u008d\u0004Ô×0/\n)îtfÒ¥DßÜ\u009a\u0003l_\b\u0004~³tÉ\u0004¢\u008cÏ}";
      int var14 = "¨P¦ \fß_Q\u0092`ª\u0093\u008f\u0087Huè\tÎ\u000fYX\u001a \u0010wG\b_à\u008e%c#T\t\u0004\u009e÷èj\f·î\\¤Ál§W\u0001S¥\u008b<ä\u0083$Z\u0002í\u0099\u0095\nü¸<\u0017Á\u009e\u0004\u0015\u008fÑÝ»eP\u0091jÃ\u008f\u001fgý\u0084¬Ì&ò^¶sðô?ÕÏ*Ã\u0017\u0019.²\u008e#\u008d^K8\bÀÓYu\u00022X\u0005H½ri·@\\\u0081?3XØ\u0089\u0000`RÚq¸\u0080\u0080\u008d@\u0005eb\u00ad\u001e\u000e»îâ×õkïµ0/\u009dÔ9\u007fÑ\u0015\bpÌ®F\u0087)ÂÓÚwN\u0013÷2\u0090 ¡à÷´m\u0098È»\u0004#\u0015Fb-Ñþ\u007f\rÔñ\u0002\t\u0004\u00ad\u009aÅÁ:Ú\bê\u0000þî××\u000fÊ:\u0014C¦\u0087ùÆkZH\b\u0080¡\u0091\u0001Ù+P~þõ\u0007BÛni¿±\r\u00064Ðêê\t¥\u0006÷9«Ó¸\u0086\u0005\u001eao\u0085\u0081\u0005\u0007\u009e\u0093\u008d\u0002\u0003É\u0086¼\u0004¥Î²\u0019\u0004ß\u000b`\u008d\u0004Ô×0/\n)îtfÒ¥DßÜ\u009a\u0003l_\b\u0004~³tÉ\u0004¢\u008cÏ}"
         .length();
      char var11 = 4;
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
                     case 0 -> 33;
                     case 1 -> 83;
                     case 2 -> 61;
                     case 3 -> 50;
                     case 4 -> 117;
                     case 5 -> 7;
                     default -> 103;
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
                     c = var15;
                     x = new String[27];
                     long var2 = 94282823580520L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "t¡^g½çÍ\u0096Þ]ÄIu\u008eK!=L\u0002Ý#äq{¸9,zîµÖÂ\u008dV\u0085|#S%\u001bô \u0090;\u007f\u0080÷\u0004\"ârBÃRÂ\u009a\u0016Aúré\u0012\u009fÅÜ\u009d¦\u008c\n\u00000\u0002Þ\u0015}Þ\u000b²H5\u001aE ¨2@Ï\u0099\u0090ißS\u008fu¨~±\u0091ã×\u0014x\f\u00950¤¢áb6ÑüëÏ¤\u0004åú\u0099Ïñã£hÏèÿ\u008f";
                     int var7 = "t¡^g½çÍ\u0096Þ]ÄIu\u008eK!=L\u0002Ý#äq{¸9,zîµÖÂ\u008dV\u0085|#S%\u001bô \u0090;\u007f\u0080÷\u0004\"ârBÃRÂ\u009a\u0016Aúré\u0012\u009fÅÜ\u009d¦\u008c\n\u00000\u0002Þ\u0015}Þ\u000b²H5\u001aE ¨2@Ï\u0099\u0090ißS\u008fu¨~±\u0091ã×\u0014x\f\u00950¤¢áb6ÑüëÏ¤\u0004åú\u0099Ïñã£hÏèÿ\u008f"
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
                                    B = var8;
                                    E = new Integer[18];
                                    long var44 = 94282823580200L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    Y = var0;
                                    e = new IdentityHashMap<>();
                                    s = new ArrayList<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = ":\u001f\u009f¥\u00adVzö%OC°Ø£D\u001e";
                                 var7 = ":\u001f\u009f¥\u00adVzö%OC°Ø£D\u001e".length();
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

                  var12 = "Lu\t\u0017\u0010IQJg°\n±\u0016gy°F\b£U\u0015";
                  var14 = "Lu\t\u0017\u0010IQJg°\n±\u0016gy°F\b£U\u0015".length();
                  var11 = '\n';
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 25255) & 65535;
      if (x[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 181;
            case 1 -> 81;
            case 2 -> 55;
            case 3 -> 130;
            case 4 -> 227;
            case 5 -> 74;
            case 6 -> 5;
            case 7 -> 189;
            case 8 -> 121;
            case 9 -> 77;
            case 10 -> 114;
            case 11 -> 89;
            case 12 -> 117;
            case 13 -> 123;
            case 14 -> 73;
            case 15 -> 240;
            case 16 -> 206;
            case 17 -> 219;
            case 18 -> 60;
            case 19 -> 150;
            case 20 -> 45;
            case 21 -> 164;
            case 22 -> 19;
            case 23 -> 6;
            case 24 -> 40;
            case 25 -> 149;
            case 26 -> 173;
            case 27 -> 202;
            case 28 -> 155;
            case 29 -> 243;
            case 30 -> 249;
            case 31 -> 68;
            case 32 -> 0;
            case 33 -> 37;
            case 34 -> 245;
            case 35 -> 64;
            case 36 -> 236;
            case 37 -> 28;
            case 38 -> 51;
            case 39 -> 253;
            case 40 -> 200;
            case 41 -> 250;
            case 42 -> 135;
            case 43 -> 197;
            case 44 -> 79;
            case 45 -> 215;
            case 46 -> 69;
            case 47 -> 17;
            case 48 -> 142;
            case 49 -> 141;
            case 50 -> 238;
            case 51 -> 50;
            case 52 -> 78;
            case 53 -> 222;
            case 54 -> 242;
            case 55 -> 41;
            case 56 -> 57;
            case 57 -> 71;
            case 58 -> 214;
            case 59 -> 56;
            case 60 -> 100;
            case 61 -> 46;
            case 62 -> 86;
            case 63 -> 44;
            case 64 -> 148;
            case 65 -> 137;
            case 66 -> 65;
            case 67 -> 216;
            case 68 -> 29;
            case 69 -> 218;
            case 70 -> 108;
            case 71 -> 111;
            case 72 -> 83;
            case 73 -> 72;
            case 74 -> 66;
            case 75 -> 226;
            case 76 -> 53;
            case 77 -> 166;
            case 78 -> 91;
            case 79 -> 58;
            case 80 -> 20;
            case 81 -> 255;
            case 82 -> 254;
            case 83 -> 247;
            case 84 -> 246;
            case 85 -> 208;
            case 86 -> 15;
            case 87 -> 125;
            case 88 -> 109;
            case 89 -> 156;
            case 90 -> 143;
            case 91 -> 76;
            case 92 -> 235;
            case 93 -> 31;
            case 94 -> 196;
            case 95 -> 151;
            case 96 -> 158;
            case 97 -> 251;
            case 98 -> 126;
            case 99 -> 9;
            case 100 -> 186;
            case 101 -> 146;
            case 102 -> 4;
            case 103 -> 132;
            case 104 -> 220;
            case 105 -> 8;
            case 106 -> 22;
            case 107 -> 175;
            case 108 -> 25;
            case 109 -> 52;
            case 110 -> 43;
            case 111 -> 133;
            case 112 -> 195;
            case 113 -> 99;
            case 114 -> 162;
            case 115 -> 85;
            case 116 -> 16;
            case 117 -> 11;
            case 118 -> 115;
            case 119 -> 84;
            case 120 -> 134;
            case 121 -> 194;
            case 122 -> 231;
            case 123 -> 165;
            case 124 -> 80;
            case 125 -> 110;
            case 126 -> 105;
            case 127 -> 171;
            case 128 -> 33;
            case 129 -> 18;
            case 130 -> 54;
            case 131 -> 232;
            case 132 -> 169;
            case 133 -> 191;
            case 134 -> 36;
            case 135 -> 47;
            case 136 -> 26;
            case 137 -> 2;
            case 138 -> 107;
            case 139 -> 34;
            case 140 -> 201;
            case 141 -> 152;
            case 142 -> 62;
            case 143 -> 61;
            case 144 -> 49;
            case 145 -> 112;
            case 146 -> 97;
            case 147 -> 193;
            case 148 -> 178;
            case 149 -> 124;
            case 150 -> 177;
            case 151 -> 127;
            case 152 -> 223;
            case 153 -> 161;
            case 154 -> 21;
            case 155 -> 203;
            case 156 -> 224;
            case 157 -> 23;
            case 158 -> 70;
            case 159 -> 106;
            case 160 -> 187;
            case 161 -> 119;
            case 162 -> 192;
            case 163 -> 32;
            case 164 -> 42;
            case 165 -> 113;
            case 166 -> 92;
            case 167 -> 183;
            case 168 -> 204;
            case 169 -> 207;
            case 170 -> 7;
            case 171 -> 185;
            case 172 -> 229;
            case 173 -> 248;
            case 174 -> 230;
            case 175 -> 82;
            case 176 -> 154;
            case 177 -> 122;
            case 178 -> 1;
            case 179 -> 184;
            case 180 -> 75;
            case 181 -> 94;
            case 182 -> 179;
            case 183 -> 90;
            case 184 -> 210;
            case 185 -> 138;
            case 186 -> 128;
            case 187 -> 188;
            case 188 -> 13;
            case 189 -> 237;
            case 190 -> 88;
            case 191 -> 252;
            case 192 -> 96;
            case 193 -> 174;
            case 194 -> 101;
            case 195 -> 95;
            case 196 -> 35;
            case 197 -> 190;
            case 198 -> 221;
            case 199 -> 145;
            case 200 -> 67;
            case 201 -> 211;
            case 202 -> 233;
            case 203 -> 93;
            case 204 -> 213;
            case 205 -> 159;
            case 206 -> 217;
            case 207 -> 225;
            case 208 -> 140;
            case 209 -> 234;
            case 210 -> 136;
            case 211 -> 172;
            case 212 -> 209;
            case 213 -> 198;
            case 214 -> 63;
            case 215 -> 160;
            case 216 -> 129;
            case 217 -> 116;
            case 218 -> 39;
            case 219 -> 239;
            case 220 -> 59;
            case 221 -> 139;
            case 222 -> 98;
            case 223 -> 153;
            case 224 -> 228;
            case 225 -> 24;
            case 226 -> 170;
            case 227 -> 120;
            case 228 -> 12;
            case 229 -> 157;
            case 230 -> 199;
            case 231 -> 104;
            case 232 -> 241;
            case 233 -> 38;
            case 234 -> 102;
            case 235 -> 10;
            case 236 -> 147;
            case 237 -> 118;
            case 238 -> 176;
            case 239 -> 14;
            case 240 -> 163;
            case 241 -> 244;
            case 242 -> 131;
            case 243 -> 205;
            case 244 -> 30;
            case 245 -> 87;
            case 246 -> 180;
            case 247 -> 27;
            case 248 -> 103;
            case 249 -> 212;
            case 250 -> 167;
            case 251 -> 144;
            case 252 -> 48;
            case 253 -> 168;
            case 254 -> 182;
            default -> 3;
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

         x[var3] = new String(var4).intern();
      }

      return x[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16065;
      if (E[var3] == null) {
         E[var3] = (int)(B[var3] ^ var1);
      }

      return E[var3];
   }

   private static record Inner_i(double k, Consumer<class_746> z) {
      public double at() {
         return this.k;
      }

      public Consumer<class_746> action() {
         return this.z;
      }
   }

   private static final class Inner_r {
      final String c;
      final String I;
      final Runnable V;
      final float[] f = new float[4];
      final dev.purxiy.core.asset.AssetHelper_O h = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O l = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      Inner_r(String var1, String var2, Runnable var3) {
         this.c = var1;
         this.I = var2;
         this.V = var3;
      }
   }
}
