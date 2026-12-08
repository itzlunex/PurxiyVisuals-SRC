package dev.purxiy.features.wings;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode;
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

public final class WingsPlay implements ScreenListener_T {
   private static final float N = 34.0F;
   private static final float G = 24.0F;
   private static final long Q;
   private static final float W = 0.9F;
   private static final float J = 0.25F;
   private static final float h = 0.55F;
   private static final Map<dev.purxiy.loader.fabric.module.FeatureModule, WingsPlay> F;
   @Nullable
   private static WingsPlay Z;
   private static final List<WingsPlay.Inner_b> b;
   private static double Y;
   private static long X;
   private final dev.purxiy.loader.fabric.module.FeatureModule A;
   private final WingsSounds d;
   private boolean a;
   private boolean o;
   private boolean z;
   private boolean D;
   private double K;
   private int l;
   private double w;
   private List<WingsSounds.x> p;
   private double g;
   private float n;
   private int j;
   private final double[] M;
   private boolean V;
   private final WingsPlay.Inner_z e;
   private final WingsPlay.Inner_z y;
   private WingsPlay.Inner_z c;
   private WingsPlay.Inner_z x;
   private final List<WingsPlay.Inner_z> R;
   private final float[] I;
   private final float[] U;
   private boolean k;
   private final AssetHelper_O H;
   private final AssetHelper_O t;
   private final AssetHelper_O L;
   private final AssetHelper_O r;
   private float s;
   private float f;
   private float P;
   private boolean S;
   private float E;
   private float B;
   private long v;
   private boolean C;
   private final Object T;
   private static final String[] i;
   private static final String[] m;
   private static final long[] q;
   private static final Integer[] u;

   private WingsPlay(long var1, dev.purxiy.loader.fabric.module.FeatureModule var3, WingsSounds var4) {
      super();

            int var1x = 0;
long var10001 = var1 ^ 111122580921093L;
      int var5 = (int)((var1 ^ 111122580921093L) >>> 32);
      int var6 = (int)((var1 ^ 111122580921093L) << 32 >>> 56);
      int var7 = (int)(var10001 << 40 >>> 40);
      var10001 = var1 ^ 30606010350715L;
      int var8 = (int)((var1 ^ 30606010350715L) >>> 48);
      int var9 = (int)((var1 ^ 30606010350715L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var1 ^ 71219882480402L;
      int var13 = (int)((var1 ^ 114721569633762L) >>> 48);
      long var14 = (var1 ^ 114721569633762L) << 16 >>> 16;
      long var16 = var1 ^ 70718373583127L;

      boolean var18 = false;
      this.K = -1.0;
      this.w = -1.0;
      this.p = List.of();
      this.g = -1.0;
      this.n = 1.0F;
      short var22 = 11223;
      long var10002 = 2098035419882945667L ^ var1;
      this.M = new double[16];
      this.R = new ArrayList<>();
      this.I = new float[4];
      this.U = new float[4];
      this.H = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.t = new AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.L = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.r = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.T = new Object();
      this.A = var3;
      this.d = var4;
      this.e = new WingsPlay.Inner_z("Play", "play", () -> this.L((short)var13, var14));
      this.y = new WingsPlay.Inner_z("Loop", "repeat", () -> {
         int var3x = 0;
         int var6x;
         long var7x;
         String var10x;
         label44: {
            long var4x = (long)var1x << 48 | (long)var9 << 32 >>> 16 | (long)var3x << 48 >>> 48;
            var6x = (int)((var4x ^ 126996650133913L) >>> 48);
            var7x = (var4x ^ 126996650133913L) << 16 >>> 16;
            boolean var9x = false;
            this.V = ((!this.V));
            int var10000 = ((this.V) ? 1 : 0);
            if (var3x > 0) {
               if (this.V) {
                  var10x = a(-762958470 - -((char)-214), 762827400 + (char)-5845, (int)var4x);
                  break label44;
               }

               var10000 = -762958470 - -((char)-217);
            }

            var10x = a(var10000, 762827400 + (char)-12692, (int)var4x);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var10x);
         WingsPlay var11x = this;
         short var10001x = 0;
         if (var9 > 0) {
            if (true) {
               if (!this.V) {
                  return;
               }

               var11x = this;
            }

            var10001x = 0;
         }

         if (var1x >= 0) {
            if (var10001x == 0) {
               if (!(var11x.g < 0.0)) {
                  return;
               }

               var11x = this;
            }

            var10001x = (short)var6x;
         }

         var11x.L(var10001x, var7x);
      });
      Iterator var19 = var4.g.iterator();

      while (true) {
         if (var19.hasNext()) {
            WingsSounds.o var20 = (WingsSounds.o)var19.next();
            this.R.add(new WingsPlay.Inner_z(var20.label(), var20.icon(), () -> {
               long var10001x = var11 ^ 108275067610161L;
               int var4x = (int)((var11 ^ 108275067610161L) >>> 48);
               int var5x = (int)((var11 ^ 108275067610161L) << 16 >>> 32);
               int var6x = (int)(var10001x << 48 >>> 48);
               this.M(var20, (short)var4x, var5x, (short)var6x);
            }));
            if (var18) {
               break;
            }

            if (!var18) {
               continue;
            }
         }

         this.c = new WingsPlay.Inner_z("", "rotate-ccw", () -> {
            long var3x = (long)var5 << 32 | (long)var1x << 56 >>> 32 | (long)var7 << 40 >>> 40;
            dev.purxiy.features.wings.WingsHelper_H.resetView();
            dev.purxiy.loader.fabric.FabricListener_W.play(a(1798149330 + (char)-2319, 1798280400 - (char)-8163, (int)var3x), 1.1F);
         });
         this.x = new WingsPlay.Inner_z("Done", "check", () -> {
            int var10000 = -1320005970 + -((char)-15148);
            this.z = true;
            dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000, -1320005970 + -((char)-16395), (int)var16));
         });
         break;
      }
   }

   @Nullable
   public static WingsPlay of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 73226286772224L;
      long var3 = var1 ^ 74657337659975L;
      WingsPlay var5 = F.get(var0);
      if (var5 == null) {
         WingsSounds var6 = dev.purxiy.features.wings.WingsSounds.of(var0);
         if (var6 == null) {
            return null;
         }

         var5 = new WingsPlay(var3, var0, var6);
         F.put(var0, var5);
      }

      return var5;
   }

   static boolean showing(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      WingsPlay var1 = Z;
      return var1 != null && var1.A == var0 && var1.o;
   }

   static void later(float var0, Consumer<class_746> var1) {
      b.add(new WingsPlay.Inner_b(Y + (double)var0, var1));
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
         && (Z == null || Z == this || !Z.o);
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
      long var2 = 118760509481894L;
      long var4 = var2 ^ 60800959763422L;
      long var10001 = var2 ^ 77114041706245L;
      int var6 = (int)((var2 ^ 77114041706245L) >>> 32);
      int var7 = (int)((var2 ^ 77114041706245L) << 32 >>> 56);
      int var8 = (int)(var10001 << 40 >>> 40);
      class_310 var9 = class_310.method_1551();
      if (var1 != this.a) {
         this.a = var1;
         this.S = false;
         if (var1) {
            if (Z != null && Z != this) {
               Z.Y(var4, true);
            }

            Z = this;
            if (!this.o) {
               this.o = true;
            }

            dev.purxiy.features.wings.WingsHelper_H.open();
            this.D = false;
            this.K = -1.0;
            this.l = this.o(var6, (byte)var7, var8);
            this.w = -1.0;
            this.C = false;
            this.H.snap(0.0F);
            this.L.snap(0.0F);
            this.T();
         } else {
            this.T();
            b.clear();
            this.V = false;
            dev.purxiy.features.wings.WingsHelper_H.close(ModuleBridge.currentOwner() == null);
            if (var9.field_1724 != null) {
               this.d.closed(var9.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.z;
      this.z = false;
      return var1;
   }

   private void Y(long var1, boolean var3) {
      WingsPlay var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.a) {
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

                     if (this.a) {
                        this.a = false;
                        this.T();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.d.closed(var5.field_1724);
                        }

                        dev.purxiy.features.wings.WingsHelper_H.reset();
                     }
                  }

                  var6 = this;
               }

               var10001 = false;
            }

            if (var10001) {
               break label65;
            }

            var10000 = var6.o;
         }

         if (var10000) {
            this.o = false;
         }

         var6 = Z;
      }

      if (var6 == this) {
         Z = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 131529311440270L;
      long var3 = var1 ^ 49406275632630L;
      WingsPlay var5 = Z;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.a && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.a && dev.purxiy.features.wings.WingsHelper_H.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.wings.WingsHelper_H.hurry();
            }

            if (!var5.a && !dev.purxiy.features.wings.WingsHelper_H.active()) {
               var5.Y(var3, false);
            }
         } else {
            var5.Y(var3, true);
         }
      }
   }

   private void L(short var1, long var2) {
      WingsPlay var10000 = null;
      long var4 = (long)var1 << 48 | var2 << 16 >>> 16;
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
                  if (var1 < 0) {
                     break label43;
                  }

                  if (true) {
                     var8 = this.d.note();
                     if (var2 < 1L) {
                        break label33;
                     }

                     if (var8 != null) {
                        break label30;
                     }

                     this.p = this.d.timeline();
                     this.n = Math.max(0.5F, this.d.length());
                     this.g = Y;
                     var10000 = this;
                  }

                  var10001 = 0;
                  break label43;
               }

               var8 = a(1690278720 - 30223, 1690278720 - 31328, (int)var4);
               break label33;
            }

            var10000.j = var10001;
            dev.purxiy.loader.fabric.FabricListener_W.play(a(1690278720 - 30234, 1690278720 - 19762, (int)var4), 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var8);
      }
   }

   private void M(WingsSounds.o var1, short var2, int var3, short var4) {
      long var5 = (long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      boolean var7 = false;
      class_310 var8 = class_310.method_1551();
      if (true) {
         if (var8.field_1724 != null && this.d.note() == null) {
            var1.action().accept(var8.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(a(1038205470 + (char)-23092, 1038205470 + (char)-26383, (int)var5));
      }
   }

   private int o(int var1, byte var2, int var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40;
      int var7 = 1;
      boolean var6 = false;
      Iterator var8 = this.A.settings().iterator();

      int var10000;
      while (true) {
         if (var8.hasNext()) {
            dev.purxiy.core.setting.Setting var9 = (dev.purxiy.core.setting.Setting)var8.next();

            try {
               var10000 = var7;
               int var10001 = a(31709, 7289805323773463141L ^ var4);
               if (var3 > 0) {
                  var10000 = var7 * var10001;
                  if (var6) {
                     break;
                  }

                  var10001 = var9.save().hashCode();
               }

               var7 = var10000 + var10001;
            } catch (RuntimeException var11) {
               var7 *= a(30394, 354234389138425614L ^ var4);
            }

            if (!var6) {
               continue;
            }
         }

         var10000 = var7;
         break;
      }

      return var10000;
   }

   private void T() {
      this.g = -1.0;
      this.j = 0;
      this.p = List.of();
   }
   private void H(int var1, byte var2, int var3) {
      double var37 = 0.0;
      WingsPlay var28 = null;
      byte var41 = 0;
      WingsPlay var32 = null;
      double var34 = 0.0;
      double var42 = 0.0;
      WingsPlay var35 = null;
      short var43 = 0;
      long var4 = (long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40;
      int var6 = (int)((var4 ^ 48259197997834L) >>> 48);
      long var7 = (var4 ^ 48259197997834L) << 16 >>> 16;
      long var10001 = var4 ^ 115366211518476L;
      int var9 = (int)((var4 ^ 115366211518476L) >>> 32);
      int var10 = (int)((var4 ^ 115366211518476L) << 32 >>> 56);
      int var11 = (int)(var10001 << 40 >>> 40);
      long var13 = System.nanoTime();
      byte var12 = 0;
      float var15 = X == 0L ? 0.0F : Math.min(0.1F, (float)(var13 - X) / 1.0E9F);
      X = var13;
      Y += (double)var15;
      class_746 var16 = class_310.method_1551().field_1724;
      if (var16 != null) {
         label315: {
            double var10000 = this.g;
            if (var12 == 0) {
               double var36 = 0.0;
               if (var3 > 0) {
                  if (!(this.g >= 0.0)) {
                     break label315;
                  }

                  var10000 = Y;
                  var36 = this.g;
               }

               var10000 -= var36;
            }

            double var17 = var10000;

            label316: {
               while (true) {
                  if (this.j < this.p.size()) {
                     var10000 = (double)this.p.get(this.j).at();
                     if (var12 != 0) {
                        break;
                     }

                     var37 = var17;
                     if (var12 != 0) {
                        break label316;
                     }

                     if (var10000 <= var17) {
                        Object var23 = this;
                        if (var12 == 0) {
                           if (this.j < this.M.length) {
                              this.M[this.j] = Y;
                           }

                           var23 = this.p.get(this.j++);
                        }

                        ((WingsSounds.x)var23).action().accept(var16);
                        if (var12 == 0) {
                           continue;
                        }
                     }
                  }

                  if (var1 < 0) {
                     break label315;
                  }

                  var10000 = var17;
                  break;
               }

               var37 = (double)(this.n + (this.V ? 0.9F : 0.0F));
            }

            double var44;
            int var24 = (var44 = var10000 - var37) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
            byte var38 = var12;
            if (var2 >= 0) {
               if (var12 == 0) {
                  if (var24 < 0) {
                     break label315;
                  }

                  var24 = ((this.V) ? 1 : 0);
               }

               var38 = var12;
            }

            label278:
            if (var38 == 0) {
               if (var24 != 0) {
                  var24 = ((this.a) ? 1 : 0);
                  if (var12 != 0) {
                     break label278;
                  }

                  if (this.a) {
                     this.L((short)var6, var7);
                     if (var12 == 0) {
                        break label315;
                     }
                  }
               }

               double var45;
               var24 = (var45 = var17 - ((double)this.n + 1.2)) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
            }

            if (var24 >= 0) {
               this.T();
            }
         }

         Iterator var19 = b.iterator();

         int var26;
         label267:
         while (true) {
            Object var25;
            if (var19.hasNext()) {
               var25 = var19.next();
            } else {
               var25 = this;
               if (var3 >= 0) {
                  var26 = this.o(var9, (byte)var10, var11);
                  break;
               }
            }

            do {
               WingsPlay.Inner_b var18 = (WingsPlay.Inner_b)var25;
               var26 = var12;
               if (var2 >= 0) {
                  if (var12 == 0) {
                     double var46;
                     var26 = (var46 = var18.w - Y) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
                     if (var12 != 0) {
                        break label267;
                     }

                     if (var26 <= 0) {
                        var19.remove();
                        var18.O.accept(var16);
                        if (var12 == 0) {
                           continue label267;
                        }
                     } else if (var12 == 0) {
                        continue label267;
                     }
                  } else {
                     var18.O.accept(var16);
                     if (var12 == 0) {
                        continue label267;
                     }
                  }
               } else {
                  if (var12 != 0) {
                     break label267;
                  }

                  if (var12 <= 0) {
                     var19.remove();
                     var18.O.accept(var16);
                     if (var12 == 0) {
                        continue label267;
                     }
                  } else if (var12 == 0) {
                     continue label267;
                  }
               }

               var25 = this;
            } while (var3 < 0);

            var26 = this.o(var9, (byte)var10, var11);
            break;
         }

         label228: {
            label227: {
               label322: {
                  label323: {
                     int var20 = var26;
                     var26 = var20;
                     int var39 = var12;
                     if (var3 > 0) {
                        if (var12 != 0) {
                           break label323;
                        }

                        var39 = this.l;
                     }

                     if (var20 != var39) {
                        this.l = var20;
                        this.w = Y;
                     }

                     var28 = this;
                     if (var12 != 0) {
                        break label322;
                     }

                     double var47;
                     var26 = (var47 = this.w - 0.0) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
                  }

                  if (var26 >= 0) {
                     double var48;
                     var26 = (var48 = Y - this.w - 0.55F) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
                     if (var12 != 0) {
                        break label227;
                     }

                     if (var26 >= 0) {
                        label211: {
                           label325: {
                              this.w = -1.0;
                              double var30 = this.g;
                              double var40 = 0.0;
                              if (var12 == 0) {
                                 if (!(this.g >= 0.0)) {
                                    break label325;
                                 }

                                 var30 = Y - this.g;
                                 var40 = (double)this.n;
                              }

                              double var49;
                              var26 = (var49 = var30 - var40) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
                              if (var12 != 0) {
                                 break label211;
                              }

                              if (var26 < 0) {
                                 var26 = 1;
                                 break label211;
                              }
                           }

                           var26 = 0;
                        }

                        int var21 = var26;
                        var28 = this;
                        if (var12 != 0) {
                           break label322;
                        }

                        label200:
                        if (this.a) {
                           var28 = this;
                           if (var12 != 0) {
                              break label322;
                           }

                           var26 = ((this.D) ? 1 : 0);
                           if (var1 > 0) {
                              if (!this.D) {
                                 break label200;
                              }

                              var26 = var21;
                           }

                           var41 = var12;
                           if (var3 < 0) {
                              break label228;
                           }

                           if (var12 != 0) {
                              break label227;
                           }

                           if (var26 == 0) {
                              var28 = this;
                              if (var12 != 0) {
                                 break label322;
                              }

                              if (this.d.note() == null) {
                                 this.L((short)var6, var7);
                              }
                           }
                        }
                     }
                  }

                  var28 = this;
               }

               var26 = ((var28.a) ? 1 : 0);
            }

            var41 = var12;
         }

         if (var3 >= 0) {
            if (var41 == 0) {
               if (var26 == 0) {
                  return;
               }

               var26 = ((dev.purxiy.features.wings.WingsHelper_H.settled()) ? 1 : 0);
            }

            var41 = var12;
         }

         label328: {
            if (var41 == 0) {
               if (var26 == 0) {
                  return;
               }

               var32 = this;
               if (var12 != 0) {
                  break label328;
               }

               double var50;
               var26 = (var50 = this.K - 0.0) == 0.0 ? 0 : (var50 < 0.0 ? -1 : 1);
            }

            if (var26 < 0) {
               this.K = Y;
            }

            var32 = this;
         }

         label162: {
            label330: {
               label331: {
                  var26 = ((var32.D) ? 1 : 0);
                  if (var12 == 0) {
                     if (var32.D) {
                        return;
                     }

                     var34 = Y;
                     if (var1 > 0) {
                        var42 = this.K;
                        if (var12 != 0) {
                           break label331;
                        }

                        var34 = Y - this.K;
                     }

                     double var51;
                     var26 = (var51 = var34 - 0.25) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
                  }

                  if (var26 < 0) {
                     return;
                  }

                  var35 = this;
                  var43 = var12;
                  if (var2 <= 0) {
                     break label162;
                  }

                  if (var12 != 0) {
                     break label330;
                  }

                  this.D = true;
                  var34 = this.g;
                  var42 = 0.0;
               }

               if (!(var34 < var42)) {
                  return;
               }

               var35 = this;
            }

            var43 = var12;
         }

         if (var1 > 0) {
            if (var43 == 0) {
               if (var35.d.note() != null) {
                  return;
               }

               var35 = this;
            }

            var43 = (short)var6;
         }

         var35.L(var43, var7);
      }
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3) {
      long var4 = 72375384010566L;
      long var6 = var4 ^ 63649234658824L;
      long var8 = var4 ^ 22183154880624L;
      long var10 = var4 ^ 30260796436359L;
      long var10001 = var4 ^ 3429160741865L;
      int var12 = (int)((var4 ^ 3429160741865L) >>> 32);
      int var13 = (int)((var4 ^ 3429160741865L) << 32 >>> 56);
      int var14 = (int)(var10001 << 40 >>> 40);
      long var15 = var4 ^ 45197570668339L;
      this.H(var12, (byte)var13, var14);
      dev.purxiy.gfx.GfxAlphaDepth var17 = var1.canvas;
      this.s = var3;
      this.f = var17.width();
      this.P = var17.height();
      float var18 = 16.0F;
      float var19 = Math.max(var18 + 200.0F, var3 - 16.0F);
      float var20 = (var18 + var19) / 2.0F;
      float var21 = 110.0F;
      dev.purxiy.features.wings.WingsHelper_H.frame(var20 / this.f * 2.0F - 1.0F, 1.0F - (this.P - var21) / this.P);
      float var22 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(T((dev.purxiy.features.wings.WingsHelper_H.progress() - 0.62F) / 0.38F, var6));
      float var23 = this.H.target(this.a ? var22 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.S) {
         var1.claim(this.T, dev.purxiy.ui.canvas.UiCanvas.e.MOVE);
      }

      if (var23 <= 0.01F) {
         this.I[2] = 0.0F;
      } else {
         var17.pushAlpha(var23);
         float var24 = (1.0F - var23) * 18.0F;
         this.K(var1, var17, var18, var19, var15, var24);
         this.d(var1, var17, var24, var10);
         this.I(var1, var17, var8, var18, var23);
         var17.popAlpha();
      }
   }

   private void K(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, float var4, long var5, float var7) {
      boolean var36 = false;
      int var55 = 0;
      byte var56 = 0;
      boolean var57 = false;
      dev.purxiy.gfx.GfxAlphaDepth var58 = null;
      float var67 = 0.0F;
      float var69 = 0.0F;
      long var8 = var5 ^ 18657860211003L;
      long var10 = var5 ^ 87205543480940L;
      long var12 = var5 ^ 95151660654206L;
      long var10001 = var5 ^ 22097459126868L;
      int var14 = (int)((var5 ^ 22097459126868L) >>> 48);
      int var15 = (int)((var5 ^ 22097459126868L) << 16 >>> 32);
      int var16 = (int)(var10001 << 48 >>> 48);
      long var17 = (var5 ^ 72598400493650L) >>> 16;
      int var19 = (int)((var5 ^ 72598400493650L) << 48 >>> 48);
      int var10000 = 1412017110 - (char)-32546;
      int var65 = -1412017110 - -18836;
      String var21 = "Live preview";
      float var22 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var21, 9.5F);
      List var23 = this.j();
      this.k = false;
      boolean var20 = false;
      float var24 = this.n(var12, var2, var23);
      float var83;
      var10000 = (var83 = 32.0F + var22 + var24 + 10.0F - (var4 - var3)) == 0.0F ? 0 : (var83 < 0.0F ? -1 : 1);
      if (!var20) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var25;
      var25 = var10000;
      var10000 = var25;
      label263:
      if (!var20) {
         if (var25 != 0) {
            float var84;
            var10000 = (var84 = 26.0F + var24 + 10.0F - (var4 - var3)) == 0.0F ? 0 : (var84 < 0.0F ? -1 : 1);
            if (var20) {
               break label263;
            }

            if (var10000 > 0) {
               this.k = true;
               var24 = this.n(var12, var2, var23);
            }
         }

         var10000 = var25;
      }

      float var26;
      float var28;
      float var29;
      label255: {
         var26 = var10000 != 0 ? 26.0F : 32.0F + var22;
         float var27 = var26 + var24 + 10.0F;
         var28 = Math.max(var3, (var3 + var4) / 2.0F - var27 / 2.0F);
         var29 = this.P - 22.0F - 34.0F + var7;
         this.I[0] = var28;
         this.I[1] = var29 - 24.0F - 8.0F;
         this.I[2] = var27;
         this.I[3] = 66.0F;
         short var10010 = 19798;
         long var10011 = 513667631712460851L ^ var5;
         var2.shadow(var28, var29, var27, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, 1879048192);
         short var10006 = 13169;
         long var10007 = 6107530179484950037L ^ var5;
         var2.roundRect(var28, var29, var27, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-300872416));
         short var10008 = 8560;
         long var10009 = 174878021111516177L ^ var5;
         short var80 = 30541;
         long var82 = 3919656606800140833L ^ var5;
         var2.roundRectOutlineGradient(var28, var29, var27, 34.0F, 17.0F, 1.0F, 90.0F, 788529151, 184549375);
         float var30 = var29 + 17.0F;
         float var31 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var1.time * 3.2F));
         dev.purxiy.gfx.GfxAlphaDepth var52 = var2;
         if (!var20) {
            var2.glowCircle(var28 + 12.0F + 6.0F, var30, 3.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F * var31));
            var2.circle(var28 + 12.0F + 6.0F, var30, 3.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, var31));
            if (var25 != 0) {
               break label255;
            }

            var52 = var2;
         }

         var52.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var21, var28 + 12.0F + 14.0F + 6.0F, var30, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      float var32;
      label249: {
         label267: {
            var32 = var28 + var26;
            double var53 = this.g;
            if (!var20) {
               if (!(this.g >= 0.0)) {
                  break label267;
               }

               var53 = Y - this.g;
            }

            double var85;
            var10000 = (var85 = var53 - (double)this.n) == 0.0 ? 0 : (var85 < 0.0 ? -1 : 1);
            if (var20) {
               break label249;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label249;
            }
         }

         var10000 = 0;
      }

      int var33 = var10000;
      float var34 = this.r.target(var33 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));

      for (WingsPlay.Inner_z _f_var36 : (List<Inner_z>)var23) {
         Object var64 = null;
         float var37 = this.u(_f_var36, var10) ? 14.0F : 5.0F;
         if (!var20) {
            if (this.u(_f_var36, var10)) {
               float var66 = var32 + var37 / 2.0F - 0.5F;
               float var68 = var29 + 9.0F;
               short var10005 = 21526;
               long var72 = 6360908998675134845L ^ var5;
               var2.rect(var66, var68, 1.0F, 16.0F, 486539263);
            }

            var32 += var37;
         }

         float var38;
         float var39;
         float var40;
         label234: {
            var38 = this.u(var2, (char)var14, _f_var36, var15, (short)var16);
            var39 = 24.0F;
            var40 = var29 + (34.0F - var39) / 2.0F;
            _f_var36.G[0] = var32;
            _f_var36.G[1] = var40;
            _f_var36.G[2] = var38;
            _f_var36.G[3] = var39;
            if (_f_var36 == this.c) {
               var55 = ((dev.purxiy.features.wings.WingsHelper_H.moved()) ? 1 : 0);
               if (var20) {
                  break label234;
               }

               if (var55 == 0) {
                  var55 = 0;
                  break label234;
               }
            }

            var55 = 1;
         }

         byte var41;
         label227: {
            label269: {
               var41 = (byte)(var55);
               var56 = var41;
               if (!var20) {
                  if (var41 == 0) {
                     break label269;
                  }

                  var56 = ((this.S) ? (byte)1 : (byte)0);
               }

               if (!var20) {
                  if (var56 != 0) {
                     break label269;
                  }

                  var56 = ((var1.masked()) ? (byte)1 : (byte)0);
               }

               if (!var20) {
                  if (var56 != 0) {
                     break label269;
                  }

                  var56 = ((G(_f_var36.G, var17, (char)var19, var1.mouseX, var1.mouseY)) ? (byte)1 : (byte)0);
               }

               if (var20) {
                  break label227;
               }

               if (var56 != 0) {
                  var56 = 1;
                  break label227;
               }
            }

            var56 = 0;
         }

         byte var42 = var56;
         if (var42 != 0) {
            var1.claim(_f_var36, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float var43;
         label203: {
            var43 = _f_var36.p.target(var42 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            float var44 = _f_var36.n.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
            var2.push();
            var2.scaleAround(1.0F - 0.05F * var44, var32 + var38 / 2.0F, var40 + var39 / 2.0F);
            if (_f_var36 == this.y) {
               var57 = this.V;
               if (var20) {
                  break label203;
               }

               if (this.V) {
                  var57 = ((1) != 0);
                  break label203;
               }
            }

            var57 = ((0) != 0);
         }

         byte var45;
         float var10003;
         float var10004;
         label196: {
            label270: {
               label271: {
                  var45 = ((var57) ? (byte)1 : (byte)0);
                  if (!var20) {
                     if (_f_var36 != this.e) {
                        break label271;
                     }

                     var58 = var2;
                     var67 = var32;
                     var69 = var40;
                     var10003 = var38;
                     var10004 = var39;
                     if (var20) {
                        break label196;
                     }

                     var2.glow(
                        var32, var40, var38, var39, var39 / 2.0F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var43 + 0.15F * var34)
                     );
                     var2.roundRectGradient(
                        var32,
                        var40,
                        var38,
                        var39,
                        var39 / 2.0F,
                        0.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.88F + 0.12F * var43),
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.88F + 0.12F * var43)
                     );
                  }

                  if (!(var34 > 0.01F)) {
                     break label270;
                  }

                  double var59 = this.g;
                  if (!var20) {
                     if (!(this.g >= 0.0)) {
                        break label270;
                     }

                     var59 = (Y - this.g) / (double)this.n;
                  }

                  float var46 = T((float)var59, var8);
                  var2.pushClip(var32, var40, var38, var39, var39 / 2.0F);
                  var2.rect(var32, var40, var38 * var46, var39, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.13F * var34));
                  var2.popClip();
                  if (!var20) {
                     break label270;
                  }
               }

               if (var45 != 0) {
                  var2.roundRectGradient(
                     var32,
                     var40,
                     var38,
                     var39,
                     var39 / 2.0F,
                     0.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.7F + 0.2F * var43),
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.7F + 0.2F * var43)
                  );
                  if (!var20) {
                     break label270;
                  }
               }

               float var70 = var39 / 2.0F;
               short var73 = 29069;
               long var74 = 4896965948735020260L ^ var5;
               short var75 = 4042;
               long var77 = 1398802931015492263L ^ var5;
               var2.roundRect(var32, var40, var38, var39, var70, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 654311423, var43));
            }

            var58 = var2;
            var67 = var32;
            var69 = var40;
            var10003 = var38;
            var10004 = var39;
         }

         label280: {
            float var71 = var39 / 2.0F;
            short var76 = 1590;
            long var78 = 657488523102169920L ^ var5;
            short var79 = 30206;
            long var81 = 5738656111339264157L ^ var5;
            var58.roundRectOutline(var67, var69, var10003, var10004, var71, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(452984831, 1124073471, var43));
            label171:
            if (_f_var36 != this.e) {
               var10000 = var45;
               if (!var20) {
                  if (var45 != 0) {
                     break label171;
                  }

                  var10000 = var41;
               }

               if (!var20) {
                  if (var10000 != 0) {
                     var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var43);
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
            int var49;
            label157: {
               var49 = var10000;
               if (!var20) {
                  if (!_f_var36.o.isEmpty()) {
                     WingsPlay var62 = this;
                     if (!var20) {
                        if (!this.k) {
                           break label157;
                        }

                        var62 = this;
                     }

                     if (!var62.R.contains(_f_var36)) {
                        break label157;
                     }
                  }

                  var2.icon(_f_var36.E, var32 + var38 / 2.0F, var40 + var39 / 2.0F, 12.0F, var49);
               }

               if (!var20) {
                  break label274;
               }
            }

            label144: {
               WingsPlay.Inner_z var63 = _f_var36;
               if (!var20) {
                  if (_f_var36 == this.e && var34 > 0.5F) {
                     var64 = a(1412017110 - (char)-32543, 1412017110 - 14226, (int)var5);
                     break label144;
                  }

                  var63 = _f_var36;
               }

               var64 = var63.E;
            }

            String var47 = (String)var64;
            int var48 = _f_var36 == this.x ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var43) : var49;
            var2.icon(var47, var32 + 11.0F + 5.5F, var40 + var39 / 2.0F, 11.0F, var48);
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               _f_var36.o,
               var32 + 11.0F + 11.0F + 5.0F,
               var40 + var39 / 2.0F,
               9.0F,
               var49,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         var2.pop();
         var32 += var38;
         if (var20) {
            break;
         }
      }
   }

   private List<WingsPlay.Inner_z> j() {
      ArrayList var1 = new ArrayList();
      var1.add(this.e);
      var1.add(this.y);
      var1.addAll(this.R);
      var1.add(this.c);
      var1.add(this.x);
      return var1;
   }

   private boolean u(WingsPlay.Inner_z var1, long var2) {
      boolean var4 = false;
      return var1 == this.e || var1 == this.c || !this.R.isEmpty() && var1 == this.R.getFirst();
   }

   private float n(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, List var4) {
      long var5 = var1 ^ 28424758349842L;
      long var10001 = var1 ^ 73198320057386L;
      int var7 = (int)((var1 ^ 73198320057386L) >>> 48);
      int var8 = (int)((var1 ^ 73198320057386L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      float var11 = 0.0F;
      Iterator var12 = var4.iterator();
      boolean var10 = false;

      float var10000;
      while (true) {
         if (var12.hasNext()) {
            WingsPlay.Inner_z var13 = (WingsPlay.Inner_z)var12.next();
            var10000 = var11;
            if (var10) {
               break;
            }

            float var14 = this.u(var3, (char)var7, var13, var8, (short)var9);
            short var10002 = ((this.u(var13, var5)) ? (short)1 : (short)0);
            if (!var10) {
               if (var10002 != 0) {
                  var10002 = 28937;
                  long var10003 = 9203738994886246935L ^ var1;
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

   private float u(dev.purxiy.gfx.GfxAlphaDepth var1, char var2, WingsPlay.Inner_z var3, int var4, short var5) {
      boolean var8 = false;
      return !var3.o.isEmpty() && (!this.k || !this.R.contains(var3)) ? 27.0F + var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var3.o, 9.0F) + 12.0F : 28.0F;
   }

   private void d(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, long var4) {
      float var41 = 0.0F;
      float var47 = 0.0F;
      float var49 = 0.0F;
      long var6 = var4 ^ 37825139444111L;
      long var8 = var4 ^ 78774983326669L;
      float var11 = this.I[0] + this.I[2] / 2.0F;
      boolean var10 = false;
      float var12 = this.P - 22.0F - 34.0F - 8.0F - 24.0F + var3;
      String var13 = this.d.note();
      if (var13 != null) {
         float var36 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 8.5F);
         float var37 = var36 + 40.0F;
         float var38 = var11 - var37 / 2.0F;
         this.i(var2, var38, var8, var12, var37);
         int var51 = -1861718280 - -849;
         int var53 = 1861718280 + 19528;
         int var56 = (int)var4;
         var2.icon("info", var38 + 16.0F, var12 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var38 + 28.0F, var12 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var40;
         label133: {
            WingsPlay var10000 = this;
            if (!var10) {
               if (this.g >= 0.0) {
                  var40 = this.p;
                  break label133;
               }

               var10000 = this;
            }

            var40 = var10000.d.timeline();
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
                  var17[var19] = 12.0F + var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((WingsSounds.x)var14.get(var19)).label(), 8.5F);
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
               WingsPlay var42 = this;
               if (!var10) {
                  if (this.t.value() <= 0.0F) {
                     var43 = this.t.snap(var39).value();
                     break label117;
                  }

                  var42 = this;
               }

               var43 = var42.t.target(var39).update(var1.dt);
            }

            float var20 = var43;
            float var21 = var11 - var20 / 2.0F;
            this.U[0] = var21;
            this.U[1] = var12;
            this.U[2] = var20;
            this.U[3] = 24.0F;
            this.i(var2, var21, var8, var12, var20);
            float var22 = var12 + 12.0F;
            double var44 = this.g;
            if (!var10) {
               var44 = this.g >= 0.0 ? Y - this.g : -1.0;
            }

            double var23 = var44;
            float var25 = var11 - var18 / 2.0F;
            int var26 = 0;

            while (var26 < var15) {
               WingsSounds.x var27 = (WingsSounds.x)var14.get(var26);
               double var60;
               int var45 = (var60 = var23 - (double)var27.at()) == 0.0 ? 0 : (var60 < 0.0 ? -1 : 1);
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

                     if (var46 < this.M.length) {
                        var47 = (float)(Y - this.M[var26]);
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
                  float var10001;
                  label95: {
                     if (var26 > 0) {
                        WingsSounds.x var32 = (WingsSounds.x)var14.get(var26 - 1);
                        var49 = var25;
                        var10001 = var16;
                        if (var10) {
                           break label95;
                        }

                        float var33 = var25 - var16 + 3.0F;
                        float var34 = var25 - 3.0F;
                        float var10002 = var22 - 0.5F;
                        float var10003 = var34 - var33;
                        short var10005 = 20706;
                        long var10006 = 6928707615269725502L ^ var4;
                        var2.rect(var33, var10002, var10003, 1.0F, 587202559);
                        if (var23 >= (double)var32.at()) {
                           float var35 = T((float)((var23 - (double)var32.at()) / (double)Math.max(0.05F, var27.at() - var32.at())), var6);
                           var2.rect(var33, var22 - 0.75F, (var34 - var33) * var35, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.85F));
                        }
                     }

                     var49 = var30;
                     var10001 = 0.01F;
                  }

                  float var61;
                  var48 = (var61 = var49 - var10001) == 0.0F ? 0 : (var61 < 0.0F ? -1 : 1);
               }

               if (var48 > 0) {
                  var2.glowCircle(var31, var22, 3.5F + 3.0F * var30, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F * var30));
               }

               float var54 = 3.0F + 1.2F * var30;
               int var10004 = var28;
               if (!var10) {
                  if (var28 != 0) {
                     var10004 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, -1, 0.5F * var30);
                  } else {
                     short var57 = 13820;
                     long var58 = 1946485955060056103L ^ var4;
                     var10004 = 1090519039;
                  }
               }

               var2.circle(var31, var22, var54, var10004);
               dev.purxiy.gfx.font.FontResource var50 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               String var52 = var27.label();
               var54 = var25 + 7.0F + 5.0F;
               int var59 = var28;
               if (!var10) {
                  var59 = var28 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var2.text(var50, var52, var54, var22, 8.5F, var59, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               var25 += var17[var26] + var16;
               var26++;
               if (var10) {
                  break;
               }
            }
         }
      }
   }

   private void i(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, long var3, float var5, float var6) {
      short var10010 = 21789;
      long var10011 = 8646239995858344707L ^ var3;
      var1.shadow(var2, var5, var6, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1342177280);
      short var10006 = 10608;
      long var10007 = 5834727850013140835L ^ var3;
      var1.roundRect(var2, var5, var6, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-703525600));
      short var7 = 24690;
      long var10008 = 3906909605156155004L ^ var3;
      var1.roundRectOutline(var2, var5, var6, 24.0F, 12.0F, 1.0F, 452984831);
   }

   private void I(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, long var3, float var5, float var6) {
      long var7;
      int var10000;
      label49: {
         var7 = var3 ^ 79218355553338L;
         boolean var9 = false;
         label39:
         if (this.a && !this.C) {
            var10000 = ((dev.purxiy.features.wings.WingsHelper_H.settled()) ? 1 : 0);
            if (true) {
               if (var10000 == 0) {
                  break label39;
               }

               double var17;
               var10000 = (var17 = this.K - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            }

            if (false) {
               break label49;
            }

            if (var10000 < 0 || Y - this.K < 9.0) {
               var10000 = 1;
               break label49;
            }
         }

         var10000 = 0;
      }

      int var10 = var10000;
      float var11 = this.L.target(var10 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt) * 0.6F);
      if (!(var11 <= 0.01F)) {
         String var12 = a(-568581660 - -((char)-21569), -568581660 - -((char)-21723), (int)var3);
         float var13 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, 8.5F);
         float var14 = var13 + 40.0F;
         float var15 = 22.0F - (1.0F - var11) * 6.0F;
         float var16 = Math.max(var5, (var5 + this.s - 16.0F) / 2.0F - var14 / 2.0F);
         var2.pushAlpha(var11 / Math.max(var6, 0.01F) * var6);
         this.i(var2, var16, var7, var15, var14);
         var2.icon("mouse", var16 + 16.0F, var15 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, var16 + 28.0F, var15 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var2.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 30588837145925L;
      long var6 = (var4 ^ 54002523037026L) >>> 16;
      int var8 = (int)((var4 ^ 54002523037026L) << 48 >>> 48);
      if (!this.a) {
         return false;
      } else if (this.I[2] > 0.0F && G(this.I, var6, (char)var8, var1, var2)) {
         if (var3 == 0) {
            for (WingsPlay.Inner_z var10 : this.j()) {
               if (G(var10.G, var6, (char)var8, var1, var2) && (var10 != this.c || dev.purxiy.features.wings.WingsHelper_H.moved())) {
                  var10.n.snap(1.0F).target(0.0F);
                  var10.e.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var9 = System.currentTimeMillis();
         if (var3 == 0 && var9 - this.v < 320L) {
            this.v = 0L;
            if (dev.purxiy.features.wings.WingsHelper_H.moved()) {
               dev.purxiy.features.wings.WingsHelper_H.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.v = var9;
            this.S = true;
            this.E = var1;
            this.B = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.S) {
         float var3 = var1 - this.E;
         float var4 = var2 - this.B;
         this.E = var1;
         this.B = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.wings.WingsHelper_H.drag(var3, var4);
            this.C = true;
            this.v = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.S = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.a && var3 != 0.0) {
         dev.purxiy.features.wings.WingsHelper_H.zoom(var3);
         this.C = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 12849195505878L;
      int var4 = (int)((var2 ^ 108331071229811L) >>> 48);
      long var5 = (var2 ^ 108331071229811L) << 16 >>> 16;
      if (!this.a) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.e.n.snap(1.0F).target(0.0F);
               this.L((short)var4, var5);
               return true;
            case 76:
               this.y.e.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static WingsPlay current() {
      return Z;
   }

   String describe() {
      long var1 = 34540637561174L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.A.id(), this.a, this.o, null, null, null, null};
      String var10005;
      if (this.g >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", Y - this.g);
      } else {
         int var4 = 510517650 + (char)-19903;
         int var5 = 510517650 + (char)-12119;
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.V;
      var3[5] = Y;
      var3[6] = dev.purxiy.features.wings.WingsHelper_H.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean G(float[] var0, long var1, char var3, float var4, float var5) {
      long var6 = var1 << 16 | (long)var3 << 48 >>> 48;
      boolean var8 = false;
      if (var0[2] > 0.0F) {
         float var10000 = var4;
         float[] var10001 = var0;
         byte var10002 = 0;
         if (var3 > 0) {
            if (true) {
               if (!(var4 >= var0[0])) {
                  return false;
               }

               var10000 = var4;
               var10001 = var0;
            }

            var10002 = 0;
         }

         if (var10000 <= var10001[var10002] + var0[2] && var5 >= var0[1] && var5 <= var0[1] + var0[3]) {
            return true;
         }
      }

      return false;
   }

   private static float T(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static void closeOwned() {
      long var0 = 102914870879222L;
      long var2 = var0 ^ 7520390402958L;
      if (Z != null) {
         Z.Y(var2, true);
      }

      dev.purxiy.features.wings.WingsHelper_H.reset();
      F.clear();
      b.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "ì\u0089\u008c\u0013\u009cÓ£Ùæã6:µmÀ4ýw*áå¢\u009f0Ø}þ#¤\u009föWj.¦Ø¢Î\u0091\u0004ØC\u0094Jü\f\u000bÜ\u009f\u0012\u008f[Æ%ûI\nþ\u0004ÒJ\u0095U\u0004ì\u001ar\f\u0004âí3Ù\u0005©\b\u0012¯\u0004\u0005ã\u0014S¬¥\u0004 #úA<¨\nù\u009b\u008f4\u0080:ÿ]ö>?)\u000fÏs\u0006+\rLëx\u0014\u009fEÐg\u0018$?g\u008d¾rÙp×ØVÛ)Çc\u0096Î\u0085ô\u0089A\u0092 \u0098È\u0001Ðs\u001e{<\u0002\u0097D\u0005\u0017\u0099\u001aj\u0019\u0004|@ù8\nVºÏ\u001c\u0093\u000bÄ\u009e\u001aæ\u0003\u0080\u0085Á\u0004A-Ïÿ\u0006Ó_Bë*d\u0006\u0014¹\u00833\u008b{\níôi×*°¾áL\u0091\fñðÀ\u0097dë»3T\u008bÿ¦\u0007×)\u0088ÇU\u0085ø\t\u0019\u0018÷Jù\u0003Ä\u0097\u000b\b'ÉÕð>xWö\u0003?\u00936\u0004cP>:\u0004êÑ\u0092&";
      int var14 = "ì\u0089\u008c\u0013\u009cÓ£Ùæã6:µmÀ4ýw*áå¢\u009f0Ø}þ#¤\u009föWj.¦Ø¢Î\u0091\u0004ØC\u0094Jü\f\u000bÜ\u009f\u0012\u008f[Æ%ûI\nþ\u0004ÒJ\u0095U\u0004ì\u001ar\f\u0004âí3Ù\u0005©\b\u0012¯\u0004\u0005ã\u0014S¬¥\u0004 #úA<¨\nù\u009b\u008f4\u0080:ÿ]ö>?)\u000fÏs\u0006+\rLëx\u0014\u009fEÐg\u0018$?g\u008d¾rÙp×ØVÛ)Çc\u0096Î\u0085ô\u0089A\u0092 \u0098È\u0001Ðs\u001e{<\u0002\u0097D\u0005\u0017\u0099\u001aj\u0019\u0004|@ù8\nVºÏ\u001c\u0093\u000bÄ\u009e\u001aæ\u0003\u0080\u0085Á\u0004A-Ïÿ\u0006Ó_Bë*d\u0006\u0014¹\u00833\u008b{\níôi×*°¾áL\u0091\fñðÀ\u0097dë»3T\u008bÿ¦\u0007×)\u0088ÇU\u0085ø\t\u0019\u0018÷Jù\u0003Ä\u0097\u000b\b'ÉÕð>xWö\u0003?\u00936\u0004cP>:\u0004êÑ\u0092&"
         .length();
      char var11 = '-';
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
                     case 0 -> 81;
                     case 1 -> 101;
                     case 2 -> 103;
                     case 3 -> 4;
                     case 4 -> 8;
                     case 5 -> 32;
                     default -> 96;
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
                     i = var15;
                     m = new String[27];
                     long var2 = 29144892883042L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "\u0084¿ dBø m\u0096È/ã<k^¶cª5\u0097¦\u0003¸$¾¿¦û»éK\"[¬\u001f\u001dØª\u007fu^ñp?\u0097Å\u0003Ð$-·\u0093\u009fJ+ùÌ\u001fw²\u008d \u0004pN\"³}Ä¯?{ÿåÑ²áS\u000e»\u00ado©leÞ\u0005O\u000bVØ?%ÿýÉ\rìÍgø·Þ\u0095¿\u0017Þ÷r\u001cÑ-\u0090Iì§Y¢û\f¢\t\u0089±¡¹Zb";
                     int var7 = "\u0084¿ dBø m\u0096È/ã<k^¶cª5\u0097¦\u0003¸$¾¿¦û»éK\"[¬\u001f\u001dØª\u007fu^ñp?\u0097Å\u0003Ð$-·\u0093\u009fJ+ùÌ\u001fw²\u008d \u0004pN\"³}Ä¯?{ÿåÑ²áS\u000e»\u00ado©leÞ\u0005O\u000bVØ?%ÿýÉ\rìÍgø·Þ\u0095¿\u0017Þ÷r\u001cÑ-\u0090Iì§Y¢û\f¢\t\u0089±¡¹Zb"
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
                                    q = var8;
                                    u = new Integer[18];
                                    long var44 = 29144892883234L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    Q = var0;
                                    F = new IdentityHashMap<>();
                                    b = new ArrayList<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "u!Ø\u0002s\njí\u001fnr\u0089\u009bL\u008c¨";
                                 var7 = "u!Ø\u0002s\njí\u001fnr\u0089\u009bL\u008c¨".length();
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

                  var12 = "\u0093n\u0092>Û\u0098Q\u009c\u00ad\u0095\u0093¿pñ\ru¥êï~T\tç\r#\u0002\u008fAô¯\u0012Èíc$r·ìü\u0099¬V¡Ã2iB:bÞ\u008fr?(hK*KÒ1ÿÉ2\u0005\n]ú®\u0014¿\nA¾ªâ";
                  var14 = "\u0093n\u0092>Û\u0098Q\u009c\u00ad\u0095\u0093¿pñ\ru¥êï~T\tç\r#\u0002\u008fAô¯\u0012Èíc$r·ìü\u0099¬V¡Ã2iB:bÞ\u008fr?(hK*KÒ1ÿÉ2\u0005\n]ú®\u0014¿\nA¾ªâ"
                     .length();
                  var11 = '@';
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 12940) & 65535;
      if (m[var3] == null) {
         char[] var4 = i[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 168;
            case 1 -> 19;
            case 2 -> 227;
            case 3 -> 92;
            case 4 -> 50;
            case 5 -> 143;
            case 6 -> 9;
            case 7 -> 188;
            case 8 -> 169;
            case 9 -> 172;
            case 10 -> 148;
            case 11 -> 253;
            case 12 -> 176;
            case 13 -> 134;
            case 14 -> 244;
            case 15 -> 154;
            case 16 -> 105;
            case 17 -> 109;
            case 18 -> 46;
            case 19 -> 11;
            case 20 -> 47;
            case 21 -> 10;
            case 22 -> 234;
            case 23 -> 120;
            case 24 -> 231;
            case 25 -> 255;
            case 26 -> 199;
            case 27 -> 171;
            case 28 -> 200;
            case 29 -> 20;
            case 30 -> 6;
            case 31 -> 73;
            case 32 -> 15;
            case 33 -> 204;
            case 34 -> 145;
            case 35 -> 58;
            case 36 -> 12;
            case 37 -> 69;
            case 38 -> 129;
            case 39 -> 56;
            case 40 -> 250;
            case 41 -> 156;
            case 42 -> 68;
            case 43 -> 226;
            case 44 -> 149;
            case 45 -> 158;
            case 46 -> 90;
            case 47 -> 175;
            case 48 -> 27;
            case 49 -> 74;
            case 50 -> 246;
            case 51 -> 205;
            case 52 -> 95;
            case 53 -> 34;
            case 54 -> 7;
            case 55 -> 238;
            case 56 -> 97;
            case 57 -> 80;
            case 58 -> 140;
            case 59 -> 113;
            case 60 -> 219;
            case 61 -> 214;
            case 62 -> 31;
            case 63 -> 241;
            case 64 -> 8;
            case 65 -> 196;
            case 66 -> 178;
            case 67 -> 222;
            case 68 -> 114;
            case 69 -> 192;
            case 70 -> 112;
            case 71 -> 184;
            case 72 -> 115;
            case 73 -> 132;
            case 74 -> 198;
            case 75 -> 235;
            case 76 -> 173;
            case 77 -> 233;
            case 78 -> 98;
            case 79 -> 102;
            case 80 -> 121;
            case 81 -> 91;
            case 82 -> 106;
            case 83 -> 16;
            case 84 -> 150;
            case 85 -> 57;
            case 86 -> 48;
            case 87 -> 60;
            case 88 -> 75;
            case 89 -> 94;
            case 90 -> 181;
            case 91 -> 67;
            case 92 -> 33;
            case 93 -> 203;
            case 94 -> 151;
            case 95 -> 213;
            case 96 -> 193;
            case 97 -> 104;
            case 98 -> 44;
            case 99 -> 40;
            case 100 -> 247;
            case 101 -> 157;
            case 102 -> 160;
            case 103 -> 51;
            case 104 -> 13;
            case 105 -> 180;
            case 106 -> 153;
            case 107 -> 144;
            case 108 -> 177;
            case 109 -> 86;
            case 110 -> 103;
            case 111 -> 76;
            case 112 -> 3;
            case 113 -> 32;
            case 114 -> 206;
            case 115 -> 194;
            case 116 -> 14;
            case 117 -> 37;
            case 118 -> 26;
            case 119 -> 55;
            case 120 -> 49;
            case 121 -> 225;
            case 122 -> 209;
            case 123 -> 79;
            case 124 -> 66;
            case 125 -> 228;
            case 126 -> 239;
            case 127 -> 220;
            case 128 -> 127;
            case 129 -> 42;
            case 130 -> 218;
            case 131 -> 164;
            case 132 -> 208;
            case 133 -> 221;
            case 134 -> 252;
            case 135 -> 162;
            case 136 -> 18;
            case 137 -> 38;
            case 138 -> 41;
            case 139 -> 62;
            case 140 -> 212;
            case 141 -> 230;
            case 142 -> 54;
            case 143 -> 174;
            case 144 -> 242;
            case 145 -> 186;
            case 146 -> 36;
            case 147 -> 64;
            case 148 -> 147;
            case 149 -> 201;
            case 150 -> 4;
            case 151 -> 139;
            case 152 -> 1;
            case 153 -> 191;
            case 154 -> 240;
            case 155 -> 22;
            case 156 -> 210;
            case 157 -> 84;
            case 158 -> 100;
            case 159 -> 24;
            case 160 -> 182;
            case 161 -> 159;
            case 162 -> 107;
            case 163 -> 211;
            case 164 -> 126;
            case 165 -> 89;
            case 166 -> 61;
            case 167 -> 223;
            case 168 -> 138;
            case 169 -> 85;
            case 170 -> 101;
            case 171 -> 217;
            case 172 -> 245;
            case 173 -> 25;
            case 174 -> 251;
            case 175 -> 111;
            case 176 -> 123;
            case 177 -> 131;
            case 178 -> 248;
            case 179 -> 183;
            case 180 -> 77;
            case 181 -> 141;
            case 182 -> 165;
            case 183 -> 23;
            case 184 -> 30;
            case 185 -> 130;
            case 186 -> 53;
            case 187 -> 70;
            case 188 -> 224;
            case 189 -> 136;
            case 190 -> 232;
            case 191 -> 72;
            case 192 -> 65;
            case 193 -> 82;
            case 194 -> 185;
            case 195 -> 35;
            case 196 -> 167;
            case 197 -> 63;
            case 198 -> 197;
            case 199 -> 2;
            case 200 -> 17;
            case 201 -> 161;
            case 202 -> 43;
            case 203 -> 187;
            case 204 -> 96;
            case 205 -> 155;
            case 206 -> 71;
            case 207 -> 87;
            case 208 -> 59;
            case 209 -> 108;
            case 210 -> 195;
            case 211 -> 135;
            case 212 -> 21;
            case 213 -> 249;
            case 214 -> 117;
            case 215 -> 163;
            case 216 -> 179;
            case 217 -> 119;
            case 218 -> 229;
            case 219 -> 207;
            case 220 -> 202;
            case 221 -> 93;
            case 222 -> 0;
            case 223 -> 128;
            case 224 -> 78;
            case 225 -> 28;
            case 226 -> 81;
            case 227 -> 124;
            case 228 -> 39;
            case 229 -> 88;
            case 230 -> 170;
            case 231 -> 133;
            case 232 -> 110;
            case 233 -> 236;
            case 234 -> 254;
            case 235 -> 125;
            case 236 -> 29;
            case 237 -> 146;
            case 238 -> 118;
            case 239 -> 243;
            case 240 -> 45;
            case 241 -> 99;
            case 242 -> 216;
            case 243 -> 122;
            case 244 -> 189;
            case 245 -> 166;
            case 246 -> 52;
            case 247 -> 190;
            case 248 -> 5;
            case 249 -> 137;
            case 250 -> 83;
            case 251 -> 215;
            case 252 -> 116;
            case 253 -> 142;
            case 254 -> 152;
            default -> 237;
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

         m[var3] = new String(var4).intern();
      }

      return m[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13586;
      if (u[var3] == null) {
         u[var3] = (int)(q[var3] ^ var1);
      }

      return u[var3];
   }

   private static record Inner_b(double w, Consumer<class_746> O) {
      public double at() {
         return this.w;
      }

      public Consumer<class_746> action() {
         return this.O;
      }
   }

   private static final class Inner_z {
      final String o;
      final String E;
      final Runnable e;
      final float[] G = new float[4];
      final AssetHelper_O p = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final AssetHelper_O n = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      Inner_z(String var1, String var2, Runnable var3) {
         this.o = var1;
         this.E = var2;
         this.e = var3;
      }
   }
}
