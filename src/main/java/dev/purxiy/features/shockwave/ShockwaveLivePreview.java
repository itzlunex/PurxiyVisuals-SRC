package dev.purxiy.features.shockwave;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.gfx.font.FontResource;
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

public final class ShockwaveLivePreview implements ScreenListener_T {
   private static final float u = 34.0F;
   private static final float E = 24.0F;
   private static final long X;
   private static final float G = 0.9F;
   private static final float W = 0.25F;
   private static final float F = 0.55F;
   private static final Map<dev.purxiy.loader.fabric.module.FeatureModule, ShockwaveLivePreview> f;
   @Nullable
   private static ShockwaveLivePreview j;
   private static final List<ShockwaveLivePreview.Inner_i> s;
   private static double y;
   private static long O;
   private final dev.purxiy.loader.fabric.module.FeatureModule U;
   private final ShockwaveSounds x;
   private boolean l;
   private boolean w;
   private boolean o;
   private boolean g;
   private double n;
   private int p;
   private double P;
   private List<ShockwaveSounds.Inner_w> b;
   private double V;
   private float v;
   private int Q;
   private final double[] Z;
   private boolean J;
   private final ShockwaveLivePreview.f t;
   private final ShockwaveLivePreview.f Y;
   private ShockwaveLivePreview.f k;
   private ShockwaveLivePreview.f r;
   private final List<ShockwaveLivePreview.f> I;
   private final float[] A;
   private final float[] M;
   private boolean C;
   private final AssetHelper_O d;
   private final AssetHelper_O D;
   private final AssetHelper_O m;
   private final AssetHelper_O N;
   private float a;
   private float L;
   private float z;
   private boolean q;
   private float i;
   private float h;
   private long R;
   private boolean H;
   private final Object c;
   public static int B;
   private static final String[] e;
   private static final String[] K;
   private static final long[] S;
   private static final Integer[] T;

   private ShockwaveLivePreview(dev.purxiy.loader.fabric.module.FeatureModule var1, ShockwaveSounds var2, long var3, int var5) {
      super();

            int var2x = 0;
long var6 = var3 << 32 | (long)var5 << 32 >>> 32;
      long var8 = var6 ^ 20581333086857L;
      long var12 = var6 ^ 43234813127732L;
      long var10001 = var6 ^ 123452836568996L;
      int var14 = (int)((var6 ^ 123452836568996L) >>> 32);
      int var15 = (int)((var6 ^ 123452836568996L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      long var17 = var6 ^ 83018165396645L;

      this.n = -1.0;
      this.P = -1.0;
      this.b = List.of();
      this.V = -1.0;
      this.v = 1.0F;
      this.Z = new double[a(16065, 3390200281982011994L ^ var6)];
      this.I = new ArrayList<>();
      boolean var19 = false;
      this.A = new float[4];
      this.M = new float[4];
      this.d = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.D = new AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.m = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.N = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.c = new Object();
      this.U = var1;
      this.x = var2;
      this.t = new ShockwaveLivePreview.f(b(1278063570 + 29505, -1278063570 + -25505, (int)var6), b(1278063570 + 29497, -1278063570 + -((char)-27377), (int)var6), () -> this.k(2L));
      this.Y = new ShockwaveLivePreview.f(b(1278063570 + 29489, 1278063570 + (char)-28888, (int)var6), b(1278063570 + 29498, -1278063570 + -((char)-14468), (int)var6), () -> {
         long var3x;
         String var6x;
         label40: {
            var3x = var12 ^ 45113350631307L;
            boolean var5x = false;
            this.J = ((!this.J));
            int var10000 = ((this.J) ? 1 : 0);
            if (var12 >= 1L) {
               if (this.J) {
                  var6x = b(797167740 - 17735, 797167740 - 15725, (int)var12);
                  break label40;
               }

               var10000 = 797167740 - 17756;
            }

            var6x = b(var10000, -797167740 - -18699, (int)var12);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var6x);
         ShockwaveLivePreview var7 = this;
         boolean var10001x = false;
         if (var12 > 0L) {
            if (true) {
               if (!this.J) {
                  return;
               }

               var7 = this;
            }

            var10001x = false;
         }

         if (!var10001x) {
            if (!(var7.V < 0.0)) {
               return;
            }

            var7 = this;
         }

         var7.k(var3x);
      });
      Iterator var20 = var2.w.iterator();

      while (true) {
         if (var20.hasNext()) {
            ShockwaveSounds.Inner_c var21 = (ShockwaveSounds.Inner_c)var20.next();
            if (var5 > 0) {
               if (var19) {
                  break;
               }

               this.I.add(new ShockwaveLivePreview.f(var21.label(), var21.icon(), () -> {
                  long var5x = (long)var14 << 32 | (long)var2x << 48 >>> 32 | (long)var16 << 48 >>> 48;
                  long var7 = var5x ^ 76958829588561L;
                  this.S(var21, var7);
               }));
            }

            if (!var19) {
               continue;
            }
         }

         if (var5 >= 0) {
            this.k = new ShockwaveLivePreview.f("", b(1278063570 + 29507, -1278063570 + -((char)-18557), (int)var6), () -> {
               int var10000 = 1617665940 + 25635;
               dev.purxiy.features.shockwave.ShockwaveHelper_P.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play(b(var10000, -1617665940 + -28128, (int)var17), 1.1F);
            });
            this.r = new ShockwaveLivePreview.f(b(1278063570 + 29503, -1278063570 + -23396, (int)var6), b(1278063570 + 29508, 1278063570 + 31354, (int)var6), () -> {
               int var10000 = -1155382050 + -12096;
               this.o = true;
               dev.purxiy.loader.fabric.FabricListener_W.play(b(var10000, 1155382050 + 2225, (int)var8));
            });
         }
         break;
      }
   }

   @Nullable
   public static ShockwaveLivePreview of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 5855170955175L;
      long var3 = (var1 ^ 32311295652638L) >>> 32;
      int var5 = (int)((var1 ^ 32311295652638L) << 32 >>> 32);
      ShockwaveLivePreview var6 = f.get(var0);
      if (var6 == null) {
         ShockwaveSounds var7 = dev.purxiy.features.shockwave.ShockwaveSounds.of(var0);
         if (var7 == null) {
            return null;
         }

         var6 = new ShockwaveLivePreview(var0, var7, var3, var5);
         f.put(var0, var6);
      }

      return var6;
   }

   static boolean showing(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      ShockwaveLivePreview var1 = j;
      return var1 != null && var1.U == var0 && var1.w;
   }

   static void later(float var0, Consumer<class_746> var1) {
      s.add(new ShockwaveLivePreview.Inner_i(y + (double)var0, var1));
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
         && (j == null || j == this || !j.w);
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
      long var2 = 36245301445039L;
      long var4 = var2 ^ 88317480584601L;
      long var6 = var2 ^ 83680630829095L;
      class_310 var8 = class_310.method_1551();
      if (var1 != this.l) {
         this.l = var1;
         this.q = false;
         if (var1) {
            if (j != null && j != this) {
               j.Z(var4, true);
            }

            j = this;
            if (!this.w) {
               this.w = true;
            }

            dev.purxiy.features.shockwave.ShockwaveHelper_P.open();
            this.g = false;
            this.n = -1.0;
            this.p = this.h(var6);
            this.P = -1.0;
            this.H = false;
            this.d.snap(0.0F);
            this.m.snap(0.0F);
            this.o();
         } else {
            this.o();
            s.clear();
            this.J = false;
            dev.purxiy.features.shockwave.ShockwaveHelper_P.close(ModuleBridge.currentOwner() == null);
            if (var8.field_1724 != null) {
               this.x.closed(var8.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.o;
      this.o = false;
      return var1;
   }

   private void Z(long var1, boolean var3) {
      ShockwaveLivePreview var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.l) {
               var10000 = var3;
               var10001 = false;
               if (var1 < 1L) {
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
                     if (var1 < 0L) {
                        break label48;
                     }

                     if (false) {
                        break label47;
                     }

                     if (this.l) {
                        this.l = false;
                        this.o();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.x.closed(var5.field_1724);
                        }

                        dev.purxiy.features.shockwave.ShockwaveHelper_P.reset();
                     }
                  }

                  var6 = this;
               }

               var10001 = false;
            }

            if (var10001) {
               break label65;
            }

            var10000 = var6.w;
         }

         if (var10000) {
            this.w = false;
         }

         var6 = j;
      }

      if (var6 == this) {
         j = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 105975413583703L;
      long var3 = var1 ^ 18443977763681L;
      ShockwaveLivePreview var5 = j;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.l && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.l && dev.purxiy.features.shockwave.ShockwaveHelper_P.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.shockwave.ShockwaveHelper_P.hurry();
            }

            if (!var5.l && !dev.purxiy.features.shockwave.ShockwaveHelper_P.active()) {
               var5.Z(var3, false);
            }
         } else {
            var5.Z(var3, true);
         }
      }
   }

   private void k(long var1) {
      boolean var3 = false;
      class_310 var4 = class_310.method_1551();
      if (true) {
         if (var4.field_1724 != null && this.x.note() == null) {
            this.b = this.x.timeline();
            this.v = Math.max(0.5F, this.x.length());
            this.V = y;
            this.Q = 0;
            int var5 = -356641470 - -((char)-28810);
            int var6 = -356641470 - -((char)-20995);
            int var7 = (int)var1;
            dev.purxiy.loader.fabric.FabricListener_W.play("SELECT", 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play("DENY");
      }
   }

   private void S(ShockwaveSounds.Inner_c var1, long var2) {
      boolean var4 = false;
      class_310 var5 = class_310.method_1551();
      if (true) {
         if (var5.field_1724 != null && this.x.note() == null) {
            var1.action().accept(var5.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(b(-1981516260 - -((char)-11563), 1981516260 - (char)-15633, (int)var2));
      }
   }

   private int h(long var1) {
      int var4 = 1;
      boolean var3 = false;
      Iterator var5 = this.U.settings().iterator();

      int var10000;
      while (true) {
         if (var5.hasNext()) {
            dev.purxiy.core.setting.Setting var6 = (dev.purxiy.core.setting.Setting)var5.next();

            try {
               var10000 = var4;
               if (var1 >= 0L) {
                  if (var3) {
                     break;
                  }

                  short var9 = 29020;
                  long var10 = 7551412388159078642L ^ var1;
                  var10000 = var4 * 31 + var6.save().hashCode();
               }

               var4 = var10000;
            } catch (RuntimeException var8) {
               short var10001 = 22684;
               long var10002 = 9196679521712957759L ^ var1;
               var4 *= 31;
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

   private void o() {
      this.V = -1.0;
      this.Q = 0;
      this.b = List.of();
   }
   private void a(int var1, int var2, int var3) {
      Object var20 = null;
      int var23 = 0;
      ShockwaveLivePreview var27 = null;
      ShockwaveLivePreview var31 = null;
      double var33 = 0.0;
      ShockwaveLivePreview var34 = null;
      byte var39 = 0;
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 90882099474430L;
      long var8 = var4 ^ 44125016090992L;
      long var11 = System.nanoTime();
      byte var10 = 0;
      float var13 = O == 0L ? 0.0F : Math.min(0.1F, (float)(var11 - O) / 1.0E9F);
      O = var11;
      y += (double)var13;
      class_746 var14 = class_310.method_1551().field_1724;
      if (var14 != null) {
         label313: {
            double var10000 = this.V;
            if (var10 == 0) {
               double var10001 = 0.0;
               if (var1 > 0) {
                  if (!(this.V >= 0.0)) {
                     break label313;
                  }

                  var10000 = y;
                  var10001 = this.V;
               }

               var10000 -= var10001;
            }

            double var15 = var10000;

            byte var35;
            label300: {
               label299: {
                  label314: {
                     while (true) {
                        if (this.Q < this.b.size()) {
                           var20 = this;
                           if (var2 > 0) {
                              if (var10 != 0) {
                                 break label314;
                              }

                              var20 = this.b.get(this.Q);
                           }

                           var10000 = (double)((ShockwaveSounds.Inner_w)(Object)var20).at();
                           if (var10 != 0) {
                              break;
                           }

                           if (var10000 <= var15) {
                              Object var22 = this;
                              if (var10 == 0) {
                                 if (this.Q < this.Z.length) {
                                    this.Z[this.Q] = y;
                                 }

                                 var22 = this.b.get(this.Q++);
                              }

                              ((ShockwaveSounds.Inner_w)var22).action().accept(var14);
                              if (var10 == 0) {
                                 continue;
                              }
                           }
                        }

                        if (var3 < 0) {
                           break label313;
                        }

                        var10000 = var15;
                        break;
                     }

                     double var40;
                     var23 = (var40 = var10000 - (double)(this.v + (this.J ? 0.9F : 0.0F))) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                     var35 = var10;
                     if (var1 < 0) {
                        break label300;
                     }

                     if (var10 != 0) {
                        break label299;
                     }

                     if (var23 < 0) {
                        break label313;
                     }

                     var20 = this;
                  }

                  var23 = ((((ShockwaveLivePreview)var20).J) ? 1 : 0);
               }

               var35 = var10;
            }

            label270:
            if (var35 == 0) {
               if (var23 != 0) {
                  var23 = ((this.l) ? 1 : 0);
                  if (var10 != 0) {
                     break label270;
                  }

                  if (this.l) {
                     this.k(var6);
                     if (var10 == 0) {
                        break label313;
                     }
                  }
               }

               double var41;
               var23 = (var41 = var15 - ((double)this.v + 1.2)) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
            }

            if (var23 >= 0) {
               this.o();
            }
         }

         Iterator var17 = s.iterator();

         int var25;
         label259:
         while (true) {
            Object var24;
            if (var17.hasNext()) {
               var24 = var17.next();
            } else {
               var24 = this;
               if (var3 > 0) {
                  var25 = this.h(var8);
                  break;
               }
            }

            do {
               label255: {
                  ShockwaveLivePreview.Inner_i var16 = (ShockwaveLivePreview.Inner_i)var24;
                  var25 = var10;
                  if (var3 >= 0) {
                     if (var10 != 0) {
                        var16.U.accept(var14);
                        if (var10 == 0) {
                           continue label259;
                        }
                        break label255;
                     }

                     double var42;
                     var25 = (var42 = var16.X - y) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                     if (var10 != 0) {
                        break label259;
                     }
                  } else if (var10 != 0) {
                     break label259;
                  }

                  if (var25 <= 0) {
                     var17.remove();
                     var16.U.accept(var14);
                     if (var10 == 0) {
                        continue label259;
                     }
                  } else if (var10 == 0) {
                     continue label259;
                  }
               }

               var24 = this;
            } while (var3 <= 0);

            var25 = this.h(var8);
            break;
         }

         int var38;
         label229: {
            label228: {
               label319: {
                  label320: {
                     int var18 = var25;
                     var25 = var18;
                     var38 = var10;
                     if (var3 >= 0) {
                        if (var10 != 0) {
                           break label320;
                        }

                        var38 = this.p;
                     }

                     if (var18 != var38) {
                        this.p = var18;
                        this.P = y;
                     }

                     var27 = this;
                     if (var10 != 0) {
                        break label319;
                     }

                     double var43;
                     var25 = (var43 = this.P - 0.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                  }

                  if (var25 >= 0) {
                     double var44;
                     var25 = (var44 = y - this.P - 0.55F) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                     if (var10 != 0) {
                        break label228;
                     }

                     if (var25 >= 0) {
                        label212: {
                           label322: {
                              this.P = -1.0;
                              double var29 = this.V;
                              if (var10 == 0) {
                                 double var37 = 0.0;
                                 if (var1 >= 0) {
                                    if (!(this.V >= 0.0)) {
                                       break label322;
                                    }

                                    var29 = y;
                                    var37 = this.V;
                                 }

                                 var29 -= var37;
                              }

                              double var45;
                              var25 = (var45 = var29 - (double)this.v) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                              if (var10 != 0) {
                                 break label212;
                              }

                              if (var25 < 0) {
                                 var25 = 1;
                                 break label212;
                              }
                           }

                           var25 = 0;
                        }

                        int var19 = var25;
                        var27 = this;
                        if (var10 != 0) {
                           break label319;
                        }

                        label199:
                        if (this.l) {
                           var27 = this;
                           if (var10 != 0) {
                              break label319;
                           }

                           var25 = ((this.g) ? 1 : 0);
                           if (var3 >= 0) {
                              if (!this.g) {
                                 break label199;
                              }

                              var25 = var19;
                           }

                           var38 = var10;
                           if (var2 < 0) {
                              break label229;
                           }

                           if (var10 != 0) {
                              break label228;
                           }

                           if (var25 == 0) {
                              var27 = this;
                              if (var10 != 0) {
                                 break label319;
                              }

                              if (this.x.note() == null) {
                                 this.k(var6);
                              }
                           }
                        }
                     }
                  }

                  var27 = this;
               }

               var25 = ((var27.l) ? 1 : 0);
            }

            var38 = var10;
         }

         if (var1 > 0) {
            if (var38 == 0) {
               if (var25 == 0) {
                  return;
               }

               var25 = ((dev.purxiy.features.shockwave.ShockwaveHelper_P.settled()) ? 1 : 0);
            }

            var38 = var10;
         }

         label325: {
            if (var38 == 0) {
               if (var25 == 0) {
                  return;
               }

               var31 = this;
               if (var10 != 0) {
                  break label325;
               }

               double var46;
               var25 = (var46 = this.n - 0.0) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1);
            }

            if (var25 < 0) {
               this.n = y;
            }

            var31 = this;
         }

         label161: {
            label327: {
               label328: {
                  var25 = ((var31.g) ? 1 : 0);
                  if (var10 == 0) {
                     if (var31.g) {
                        return;
                     }

                     var33 = y;
                     if (var2 >= 0) {
                        if (var10 != 0) {
                           break label328;
                        }

                        var33 = y - this.n;
                     }

                     double var47;
                     var25 = (var47 = var33 - 0.25) == 0.0 ? 0 : (var47 < 0.0 ? -1 : 1);
                  }

                  if (var25 < 0) {
                     return;
                  }

                  var34 = this;
                  var39 = var10;
                  if (var3 <= 0) {
                     break label161;
                  }

                  if (var10 != 0) {
                     break label327;
                  }

                  this.g = true;
                  var33 = this.V;
               }

               if (!(var33 < 0.0)) {
                  return;
               }

               var34 = this;
            }

            var39 = var10;
         }

         if (var39 == 0) {
            if (var34.x.note() != null) {
               return;
            }

            var34 = this;
         }

         var34.k(var6);
      }
   }

   @Override
   public void render(UiCanvas var1, float var2, float var3) {
      long var4 = 103533223925385L;
      long var10001 = var4 ^ 90735520836873L;
      int var6 = (int)((var4 ^ 90735520836873L) >>> 48);
      int var7 = (int)((var4 ^ 90735520836873L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var4 ^ 80305236313416L;
      long var11 = var4 ^ 9520707766462L;
      var10001 = var4 ^ 29568651431537L;
      int var13 = (int)((var4 ^ 29568651431537L) >>> 32);
      int var14 = (int)((var4 ^ 29568651431537L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      long var16 = var4 ^ 64973117499492L;
      this.a(var13, var14, var15);
      dev.purxiy.gfx.GfxAlphaDepth var18 = var1.canvas;
      this.a = var3;
      this.L = var18.width();
      this.z = var18.height();
      float var19 = 16.0F;
      float var20 = Math.max(var19 + 200.0F, var3 - 16.0F);
      float var21 = (var19 + var20) / 2.0F;
      float var22 = 110.0F;
      dev.purxiy.features.shockwave.ShockwaveHelper_P.frame(var21 / this.L * 2.0F - 1.0F, 1.0F - (this.z - var22) / this.z);
      float var23 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(U((dev.purxiy.features.shockwave.ShockwaveHelper_P.progress() - 0.62F) / 0.38F, var9));
      float var24 = this.d.target(this.l ? var23 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.q) {
         var1.claim(this.c, UiCanvas.e.MOVE);
      }

      if (var24 <= 0.01F) {
         this.A[2] = 0.0F;
      } else {
         var18.pushAlpha(var24);
         float var25 = (1.0F - var24) * 18.0F;
         this.e((short)var6, var1, var18, var19, var20, var7, (short)var8, var25);
         this.S(var1, var18, var16, var25);
         this.e(var1, var11, var18, var19, var24);
         var18.popAlpha();
      }
   }

   private void e(short var1, UiCanvas var2, dev.purxiy.gfx.GfxAlphaDepth var3, float var4, float var5, int var6, short var7, float var8) {
      dev.purxiy.gfx.GfxAlphaDepth var54 = null;
      boolean var39 = false;
      int var58 = 0;
      byte var59 = 0;
      boolean var60 = false;
      dev.purxiy.gfx.GfxAlphaDepth var62 = null;
      float var74 = 0.0F;
      byte var64 = 0;
      byte var67 = 0;
      long var9 = (long)var1 << 48 | (long)var6 << 32 >>> 16 | (long)var7 << 48 >>> 48;
      long var11 = var9 ^ 56179041700620L;
      long var13 = var9 ^ 138277430682446L;
      long var15 = var9 ^ 30303266105409L;
      long var17 = (var9 ^ 388871802666L) >>> 8;
      int var19 = (int)((var9 ^ 388871802666L) << 56 >>> 56);
      long var10001 = var9 ^ 41211654178207L;
      int var20 = (int)((var9 ^ 41211654178207L) >>> 48);
      int var21 = (int)((var9 ^ 41211654178207L) << 16 >>> 32);
      int var22 = (int)(var10001 << 48 >>> 48);
      String var24 = b(-1217116020 + -8283, 1217116020 - 1352, (int)var9);
      byte var23 = 0;
      float var25 = var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var24, 9.5F);
      List var26 = this.J();
      this.C = false;
      float var27 = this.k(var3, var11, var26);
      float var77;
      int var10000 = (var77 = 32.0F + var25 + var27 + 10.0F - (var5 - var4)) == 0.0F ? 0 : (var77 < 0.0F ? -1 : 1);
      if (var23 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var28;
      var28 = var10000;
      var10000 = var28;
      label343:
      if (var23 == 0) {
         if (var28 != 0) {
            float var78;
            var10000 = (var78 = 26.0F + var27 + 10.0F - (var5 - var4)) == 0.0F ? 0 : (var78 < 0.0F ? -1 : 1);
            if (var23 != 0) {
               break label343;
            }

            if (var10000 > 0) {
               this.C = true;
               var27 = this.k(var3, var11, var26);
            }
         }

         var10000 = var28;
      }

      float var29;
      float var31;
      float var32;
      label335: {
         float var33;
         label347: {
            var29 = var10000 != 0 ? 26.0F : 32.0F + var25;
            float var30 = var29 + var27 + 10.0F;
            var31 = Math.max(var4, (var4 + var5) / 2.0F - var30 / 2.0F);
            var32 = this.z - 22.0F - 34.0F + var8;
            this.A[0] = var31;
            this.A[1] = var32 - 24.0F - 8.0F;
            this.A[2] = var30;
            this.A[3] = 66.0F;
            var3.shadow(var31, var32, var30, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, a(20212, 9014461390922610014L ^ var9));
            var3.roundRect(var31, var32, var30, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(9068, 8243950659307280580L ^ var9)));
            var3.roundRectOutlineGradient(
               var31, var32, var30, 34.0F, 17.0F, 1.0F, 90.0F, a(25438, 2277929757400750320L ^ var9), a(531, 4583469744868800956L ^ var9)
            );
            var33 = var32 + 17.0F;
            float var34 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var2.time * 3.2F));
            if (var1 >= 0) {
               var54 = var3;
               if (var23 != 0) {
                  break label347;
               }

               var3.glowCircle(var31 + 12.0F + 6.0F, var33, 3.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F * var34));
               var3.circle(var31 + 12.0F + 6.0F, var33, 3.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, var34));
            }

            if (var28 != 0) {
               break label335;
            }

            var54 = var3;
         }

         var54.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var24, var31 + 12.0F + 14.0F + 6.0F, var33, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      float var35;
      label325: {
         label348: {
            var35 = var31 + var29;
            double var55 = this.V;
            if (var23 == 0) {
               double var72 = 0.0;
               if (var6 >= 0) {
                  if (!(this.V >= 0.0)) {
                     break label348;
                  }

                  var55 = y;
                  var72 = this.V;
               }

               var55 -= var72;
            }

            double var79;
            var10000 = (var79 = var55 - (double)this.v) == 0.0 ? 0 : (var79 < 0.0 ? -1 : 1);
            if (var23 != 0) {
               break label325;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label325;
            }
         }

         var10000 = 0;
      }

      int var36 = var10000;
      float var37 = this.N.target(var36 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt));

      for (ShockwaveLivePreview.f _f_var39 : (List<ShockwaveLivePreview.f>)var26) {
         Object var71 = null;
         label350: {
            float var40 = this.r(_f_var39, var13) ? 14.0F : 5.0F;
            byte var57 = var23;
            if (var6 >= 0) {
               if (var23 != 0) {
                  break label350;
               }

               var57 = ((this.r(_f_var39, var13)) ? (byte)1 : (byte)0);
            }

            if (var57 != 0) {
               var3.rect(var35 + var40 / 2.0F - 0.5F, var32 + 9.0F, 1.0F, 16.0F, a(30438, 8484662881456278863L ^ var9));
            }

            var35 += var40;
         }

         float var41;
         float var42;
         float var43;
         label302: {
            var41 = this.m(var17, var3, (byte)var19, _f_var39);
            var42 = 24.0F;
            var43 = var32 + (34.0F - var42) / 2.0F;
            _f_var39.e[0] = var35;
            _f_var39.e[1] = var43;
            _f_var39.e[2] = var41;
            _f_var39.e[3] = var42;
            if (_f_var39 == this.k) {
               var58 = ((dev.purxiy.features.shockwave.ShockwaveHelper_P.moved()) ? 1 : 0);
               if (var23 != 0) {
                  break label302;
               }

               if (var58 == 0) {
                  var58 = 0;
                  break label302;
               }
            }

            var58 = 1;
         }

         byte var44;
         label295: {
            label351: {
               var44 = (byte)(var58);
               var59 = var44;
               byte var73 = var23;
               if (var6 >= 0) {
                  if (var23 == 0) {
                     if (var44 == 0) {
                        break label351;
                     }

                     var59 = ((this.q) ? (byte)1 : (byte)0);
                  }

                  var73 = var23;
               }

               if (var6 >= 0) {
                  if (var73 == 0) {
                     if (var59 != 0) {
                        break label351;
                     }

                     var59 = ((var2.masked()) ? (byte)1 : (byte)0);
                  }

                  var73 = var23;
               }

               if (var1 >= 0) {
                  if (var73 == 0) {
                     if (var59 != 0) {
                        break label351;
                     }

                     var59 = ((g(_f_var39.e, (char)var20, var21, var2.mouseX, var2.mouseY, (char)var22)) ? (byte)1 : (byte)0);
                  }

                  var73 = var23;
               }

               if (var73 != 0) {
                  break label295;
               }

               if (var59 != 0) {
                  var59 = 1;
                  break label295;
               }
            }

            var59 = 0;
         }

         byte var45 = var59;
         if (var45 != 0) {
            var2.claim(_f_var39, UiCanvas.e.HAND);
         }

         float var46;
         label265: {
            var46 = _f_var39.y.target(var45 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt));
            float var47 = _f_var39.Y.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var2.dt));
            var3.push();
            var3.scaleAround(1.0F - 0.05F * var47, var35 + var41 / 2.0F, var43 + var42 / 2.0F);
            if (_f_var39 == this.Y) {
               var60 = this.J;
               if (var23 != 0) {
                  break label265;
               }

               if (this.J) {
                  var60 = ((1) != 0);
                  break label265;
               }
            }

            var60 = ((0) != 0);
         }

         byte var48;
         float var10002;
         float var10003;
         float var10004;
         float var10005;
         float var10006;
         label258: {
            label257: {
               label256: {
                  label352: {
                     label254: {
                        label353: {
                           var48 = ((var60) ? (byte)1 : (byte)0);
                           var10000 = var23;
                           if (var6 > 0) {
                              if (var23 == 0) {
                                 if (_f_var39 != this.t) {
                                    break label353;
                                 }

                                 var62 = var3;
                                 var74 = var35;
                                 var10002 = var43;
                                 var10003 = var41;
                                 var10004 = var42;
                                 var10005 = var42;
                                 var10006 = 2.0F;
                                 if (var6 <= 0) {
                                    break label258;
                                 }

                                 var3.glow(
                                    var35,
                                    var43,
                                    var41,
                                    var42,
                                    var42 / 2.0F,
                                    12.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var46 + 0.15F * var37)
                                 );
                                 var62 = var3;
                                 var74 = var35;
                                 var10002 = var43;
                                 if (var23 != 0) {
                                    break label257;
                                 }

                                 var3.roundRectGradient(
                                    var35,
                                    var43,
                                    var41,
                                    var42,
                                    var42 / 2.0F,
                                    0.0F,
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.88F + 0.12F * var46),
                                    dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.88F + 0.12F * var46)
                                 );
                              }

                              float var80;
                              var10000 = (var80 = var37 - 0.01F) == 0.0F ? 0 : (var80 < 0.0F ? -1 : 1);
                           }

                           if (var10000 <= 0) {
                              break label352;
                           }

                           double var63 = this.V;
                           if (var23 == 0) {
                              double var75 = 0.0;
                              if (var7 >= 0) {
                                 if (!(this.V >= 0.0)) {
                                    break label352;
                                 }

                                 var63 = y - this.V;
                                 var75 = (double)this.v;
                              }

                              var63 /= var75;
                           }

                           float var49 = U((float)var63, var15);
                           var64 = var23;
                           var3.pushClip(var35, var43, var41, var42, var42 / 2.0F);
                           if (var6 < 0) {
                              break label254;
                           }

                           var3.rect(var35, var43, var41 * var49, var42, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.13F * var37));
                           var3.popClip();
                           if (var23 == 0) {
                              break label352;
                           }
                        }

                        var64 = var48;
                     }

                     label232: {
                        if (var1 >= 0) {
                           if (var64 == 0) {
                              break label232;
                           }

                           var62 = var3;
                           if (var1 < 0) {
                              break label256;
                           }

                           var3.roundRectGradient(
                              var35,
                              var43,
                              var41,
                              var42,
                              var42 / 2.0F,
                              0.0F,
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.7F + 0.2F * var46),
                              dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.7F + 0.2F * var46)
                           );
                           var64 = var23;
                        }

                        if (var64 == 0) {
                           break label352;
                        }
                     }

                     var3.roundRect(
                        var35,
                        var43,
                        var41,
                        var42,
                        var42 / 2.0F,
                        dev.purxiy.gfx.GfxHelper_L.lerp(a(32714, 8276968210539070571L ^ var9), a(19264, 8560590100344959205L ^ var9), var46)
                     );
                  }

                  var62 = var3;
               }

               var74 = var35;
               var10002 = var43;
            }

            var10003 = var41;
            var10004 = var42;
            var10005 = var42 / 2.0F;
            var10006 = 1.0F;
         }

         label364: {
            var62.roundRectOutline(
               var74,
               var10002,
               var10003,
               var10004,
               var10005,
               var10006,
               dev.purxiy.gfx.GfxHelper_L.lerp(a(29629, 9064323640335026202L ^ var9), a(6782, 7732292803945275870L ^ var9), var46)
            );
            label213:
            if (_f_var39 != this.t) {
               var10000 = var48;
               byte var76 = var23;
               if (var7 > 0) {
                  if (var23 == 0) {
                     if (var48 != 0) {
                        break label213;
                     }

                     var10000 = var44;
                  }

                  var76 = var23;
               }

               if (var76 == 0) {
                  if (var10000 != 0) {
                     var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var46);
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
               int var52;
               label358: {
                  var52 = var10000;
                  var67 = var23;
                  if (var7 > 0) {
                     if (var23 == 0) {
                        if (!_f_var39.R.isEmpty()) {
                           ShockwaveLivePreview var68 = this;
                           if (var23 == 0) {
                              if (!this.C) {
                                 break label358;
                              }

                              var68 = this;
                           }

                           if (!var68.I.contains(_f_var39)) {
                              break label358;
                           }
                        }

                        var3.icon(_f_var39.b, var35 + var41 / 2.0F, var43 + var42 / 2.0F, 12.0F, var52);
                     }

                     var67 = var23;
                  }

                  if (var1 < 0) {
                     break label198;
                  }

                  if (var67 == 0) {
                     break label357;
                  }
               }

               label180: {
                  label179: {
                     ShockwaveLivePreview.f var69 = _f_var39;
                     if (var23 == 0) {
                        if (_f_var39 == this.t) {
                           float var81;
                           var10000 = (var81 = var37 - 0.5F) == 0.0F ? 0 : (var81 < 0.0F ? -1 : 1);
                           if (var6 <= 0) {
                              break label179;
                           }

                           if (var10000 > 0) {
                              var10000 = -1217116020 + -8300;
                              break label179;
                           }
                        }

                        var69 = _f_var39;
                     }

                     var71 = var69.b;
                     break label180;
                  }

                  var71 = b(var10000, 1217116020 + 16677, (int)var9);
               }

               String var50 = (String)var71;
               int var51 = _f_var39 == this.r ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var46) : var52;
               var3.icon(var50, var35 + 11.0F + 5.5F, var43 + var42 / 2.0F, 11.0F, var51);
               var3.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  _f_var39.R,
                  var35 + 11.0F + 11.0F + 5.0F,
                  var43 + var42 / 2.0F,
                  9.0F,
                  var52,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
            }

            var3.pop();
            var67 = var23;
            var35 += var41;
         }

         if (var67 != 0) {
            break;
         }
      }
   }

   private List<ShockwaveLivePreview.f> J() {
      ArrayList var1 = new ArrayList();
      var1.add(this.t);
      var1.add(this.Y);
      var1.addAll(this.I);
      var1.add(this.k);
      var1.add(this.r);
      return var1;
   }

   private boolean r(ShockwaveLivePreview.f var1, long var2) {
      boolean var4 = false;
      return var1 == this.t || var1 == this.k || !this.I.isEmpty() && var1 == this.I.getFirst();
   }

   private float k(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, List var4) {
      long var5 = var2 ^ 86702688430146L;
      long var7 = (var2 ^ 56361669084198L) >>> 8;
      int var9 = (int)((var2 ^ 56361669084198L) << 56 >>> 56);
      float var11 = 0.0F;
      boolean var10 = false;
      Iterator var12 = var4.iterator();

      float var10000;
      while (true) {
         if (var12.hasNext()) {
            ShockwaveLivePreview.f var13 = (ShockwaveLivePreview.f)var12.next();
            var10000 = var11;
            if (var10) {
               break;
            }

            float var10001 = this.m(var7, var1, (byte)var9, var13);
            int var10002 = ((this.r(var13, var5)) ? 1 : 0);
            if (!var10) {
               var10002 = var10002 != 0 ? a(24278, 4648729047666814583L ^ var2) : 5;
            }

            var11 += var10001 + (float)var10002;
            if (!var10) {
               continue;
            }
         }

         var10000 = var11;
         break;
      }

      return var10000;
   }

   private float m(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, byte var4, ShockwaveLivePreview.f var5) {
      long var6 = var1 << 8 | (long)var4 << 56 >>> 56;
      boolean var8 = false;
      return !var5.R.isEmpty() && (!this.C || !this.I.contains(var5)) ? 27.0F + var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var5.R, 9.0F) + 12.0F : 28.0F;
   }

   private void S(UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, long var3, float var5) {
      float var41 = 0.0F;
      float var47 = 0.0F;
      float var49 = 0.0F;
      long var6 = var3 ^ 125474223369516L;
      int var8 = (int)((var3 ^ 51830226474511L) >>> 32);
      int var9 = (int)((var3 ^ 51830226474511L) << 32 >>> 32);
      float var11 = this.A[0] + this.A[2] / 2.0F;
      float var12 = this.z - 22.0F - 34.0F - 8.0F - 24.0F + var5;
      String var13 = this.x.note();
      boolean var10 = false;
      if (var13 != null) {
         float var36 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 8.5F);
         float var37 = var36 + 40.0F;
         float var38 = var11 - var37 / 2.0F;
         this.Y(var8, var9, var2, var38, var12, var37);
         int var50 = 245231970 + 31737;
         int var52 = 245231970 + 5243;
         int var55 = (int)var3;
         var2.icon("info", var38 + 16.0F, var12 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var38 + 28.0F, var12 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var40;
         label133: {
            ShockwaveLivePreview var10000 = this;
            if (!var10) {
               if (this.V >= 0.0) {
                  var40 = this.b;
                  break label133;
               }

               var10000 = this;
            }

            var40 = var10000.x.timeline();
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
                  var17[var19] = 12.0F + var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((ShockwaveSounds.Inner_w)var14.get(var19)).label(), 8.5F);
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
               ShockwaveLivePreview var42 = this;
               if (!var10) {
                  if (this.D.value() <= 0.0F) {
                     var43 = this.D.snap(var39).value();
                     break label117;
                  }

                  var42 = this;
               }

               var43 = var42.D.target(var39).update(var1.dt);
            }

            float var20 = var43;
            float var21 = var11 - var20 / 2.0F;
            this.M[0] = var21;
            this.M[1] = var12;
            this.M[2] = var20;
            this.M[3] = 24.0F;
            this.Y(var8, var9, var2, var21, var12, var20);
            float var22 = var12 + 12.0F;
            double var44 = this.V;
            if (!var10) {
               var44 = this.V >= 0.0 ? y - this.V : -1.0;
            }

            double var23 = var44;
            float var25 = var11 - var18 / 2.0F;
            int var26 = 0;

            while (var26 < var15) {
               ShockwaveSounds.Inner_w var27 = (ShockwaveSounds.Inner_w)var14.get(var26);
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

                     if (var46 < this.Z.length) {
                        var47 = (float)(y - this.Z[var26]);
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
                        ShockwaveSounds.Inner_w var32 = (ShockwaveSounds.Inner_w)var14.get(var26 - 1);
                        float var33 = var25 - var16 + 3.0F;
                        var49 = var25 - 3.0F;
                        if (var10) {
                           break label95;
                        }

                        float var34 = var49;
                        float var10002 = var22 - 0.5F;
                        float var10003 = var34 - var33;
                        short var10005 = 4185;
                        long var10006 = 6554079656014769808L ^ var3;
                        var2.rect(var33, var10002, var10003, 1.0F, 587202559);
                        if (var23 >= (double)var32.at()) {
                           float var35 = U((float)((var23 - (double)var32.at()) / (double)Math.max(0.05F, var27.at() - var32.at())), var6);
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
                     short var56 = 1387;
                     long var57 = 875185920446266282L ^ var3;
                     var10004 = 1090519039;
                  }
               }

               var2.circle(var31, var22, var53, var10004);
               FontResource var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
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

   private void Y(int var1, int var2, dev.purxiy.gfx.GfxAlphaDepth var3, float var4, float var5, float var6) {
      long var7 = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      var3.shadow(var4, var5, var6, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, a(15653, 5922119364394063332L ^ var7));
      var3.roundRect(var4, var5, var6, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(12654, 1576464912020412863L ^ var7)));
      var3.roundRectOutline(var4, var5, var6, 24.0F, 12.0F, 1.0F, a(6932, 8184838993407423428L ^ var7));
   }

   private void e(UiCanvas var1, long var2, dev.purxiy.gfx.GfxAlphaDepth var4, float var5, float var6) {
      int var7;
      int var8;
      int var10000;
      label49: {
         var7 = (int)((var2 ^ 31459155769045L) >>> 32);
         var8 = (int)((var2 ^ 31459155769045L) << 32 >>> 32);
         boolean var9 = false;
         label39:
         if (this.l && !this.H) {
            var10000 = ((dev.purxiy.features.shockwave.ShockwaveHelper_P.settled()) ? 1 : 0);
            if (true) {
               if (var10000 == 0) {
                  break label39;
               }

               double var17;
               var10000 = (var17 = this.n - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            }

            if (false) {
               break label49;
            }

            if (var10000 < 0 || y - this.n < 9.0) {
               var10000 = 1;
               break label49;
            }
         }

         var10000 = 0;
      }

      int var10 = var10000;
      float var11 = this.m.target(var10 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt) * 0.6F);
      if (!(var11 <= 0.01F)) {
         String var12 = b(57670800 - (char)-20724, 57670800 - (char)-18911, (int)var2);
         float var13 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, 8.5F);
         float var14 = var13 + 40.0F;
         float var15 = 22.0F - (1.0F - var11) * 6.0F;
         float var16 = Math.max(var5, (var5 + this.a - 16.0F) / 2.0F - var14 / 2.0F);
         var4.pushAlpha(var11 / Math.max(var6, 0.01F) * var6);
         this.Y(var7, var8, var4, var16, var15, var14);
         var4.icon("mouse", var16 + 16.0F, var15 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, var16 + 28.0F, var15 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var4.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 127262004092037L;
      long var10001 = var4 ^ 99413997003418L;
      int var6 = (int)((var4 ^ 99413997003418L) >>> 48);
      int var7 = (int)((var4 ^ 99413997003418L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      if (!this.l) {
         return false;
      } else if (this.A[2] > 0.0F && g(this.A, (char)var6, var7, var1, var2, (char)var8)) {
         if (var3 == 0) {
            for (ShockwaveLivePreview.f var10 : this.J()) {
               if (g(var10.e, (char)var6, var7, var1, var2, (char)var8) && (var10 != this.k || dev.purxiy.features.shockwave.ShockwaveHelper_P.moved())) {
                  var10.Y.snap(1.0F).target(0.0F);
                  var10.U.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var9 = System.currentTimeMillis();
         if (var3 == 0 && var9 - this.R < 320L) {
            this.R = 0L;
            if (dev.purxiy.features.shockwave.ShockwaveHelper_P.moved()) {
               dev.purxiy.features.shockwave.ShockwaveHelper_P.resetView();
               int var12 = 2123071860 + (char)-28039;
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.R = var9;
            this.q = true;
            this.i = var1;
            this.h = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.q) {
         float var3 = var1 - this.i;
         float var4 = var2 - this.h;
         this.i = var1;
         this.h = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.shockwave.ShockwaveHelper_P.drag(var3, var4);
            this.H = true;
            this.R = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.q = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.l && var3 != 0.0) {
         dev.purxiy.features.shockwave.ShockwaveHelper_P.zoom(var3);
         this.H = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 73024856355970L;
      long var4 = var2 ^ 92425651602308L;
      if (!this.l) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.t.Y.snap(1.0F).target(0.0F);
               this.k(var4);
               return true;
            case 76:
               this.Y.U.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static ShockwaveLivePreview current() {
      return j;
   }

   String describe() {
      long var1 = 68674560787957L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.U.id(), this.l, this.w, null, null, null, null};
      String var10005;
      if (this.V >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", y - this.V);
      } else {
         int var4 = -1966312140 - -((char)-24299);
         int var5 = -1966312140 - -((char)-5018);
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.J;
      var3[5] = y;
      var3[6] = dev.purxiy.features.shockwave.ShockwaveHelper_P.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean g(float[] var0, char var1, int var2, float var3, float var4, char var5) {
      boolean var8 = false;
      return var0[2] > 0.0F && var3 >= var0[0] && var3 <= var0[0] + var0[2] && var4 >= var0[1] && var4 <= var0[1] + var0[3];
   }

   private static float U(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static void closeOwned() {
      long var0 = 18585492282430L;
      long var2 = var0 ^ 105842052814856L;
      if (j != null) {
         j.Z(var2, true);
      }

      dev.purxiy.features.shockwave.ShockwaveHelper_P.reset();
      f.clear();
      s.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "Ö\u001aS^ àØAê\u00036\u001aJ\u0004°\u0002¬N<{\u0003Þî¦û\u0092ißj¦\u0015T{ÈçÖWRFT(\u00191ç,¾}\u007f\u0005\u008e\u0017vÑ:\u009e\u001bbá-\u009dq¥\n\u0087·jºC\"©\u0011«#\u0006\u009a95o\r\u00029\u0019\u0004'\\vÃ\u0006[\\\u000eßn\u0083\u0007¯âÚêÒA?\u0004\u0010h\u0090E\f\u0012\fá\\\u008dó±\u009awãÏf\u0004)\b*e@6\u001e{d+²xsê5/f\u0086ýy\u0096vÂX\u001a\u0095/½\u0094<ü\r©\u000eÐ\u0010s`u¢\u001a\u0005¼þ^\u008d\u0099/X¾N\u001e¿ÞÄzlÕ&T½\u0007÷*ò-Ð_\u008c\u0004+\u009bÆ\u0002\u0006Zö\u0017\u008eÔ\u00ad\u0004<°µ&\b\u0094|þ\u0012\u0096Euû\u0004>\u009auH\ft\u0087--\u0014Ý\u0082_\u0011[\u0003q\u0004Â\bse\u0003ÏÖu\n\u0085Pè\u0015ºKÖ<:ï\nÔs\u0013s¨EÙõÂN\u0005.a·Vô\u0005lf÷6u\nNû\u0091`\u0095å3é\u0086U";
      int var14 = "Ö\u001aS^ àØAê\u00036\u001aJ\u0004°\u0002¬N<{\u0003Þî¦û\u0092ißj¦\u0015T{ÈçÖWRFT(\u00191ç,¾}\u007f\u0005\u008e\u0017vÑ:\u009e\u001bbá-\u009dq¥\n\u0087·jºC\"©\u0011«#\u0006\u009a95o\r\u00029\u0019\u0004'\\vÃ\u0006[\\\u000eßn\u0083\u0007¯âÚêÒA?\u0004\u0010h\u0090E\f\u0012\fá\\\u008dó±\u009awãÏf\u0004)\b*e@6\u001e{d+²xsê5/f\u0086ýy\u0096vÂX\u001a\u0095/½\u0094<ü\r©\u000eÐ\u0010s`u¢\u001a\u0005¼þ^\u008d\u0099/X¾N\u001e¿ÞÄzlÕ&T½\u0007÷*ò-Ð_\u008c\u0004+\u009bÆ\u0002\u0006Zö\u0017\u008eÔ\u00ad\u0004<°µ&\b\u0094|þ\u0012\u0096Euû\u0004>\u009auH\ft\u0087--\u0014Ý\u0082_\u0011[\u0003q\u0004Â\bse\u0003ÏÖu\n\u0085Pè\u0015ºKÖ<:ï\nÔs\u0013s¨EÙõÂN\u0005.a·Vô\u0005lf÷6u\nNû\u0091`\u0095å3é\u0086U"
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
                     case 0 -> 18;
                     case 1 -> 76;
                     case 2 -> 82;
                     case 3 -> 117;
                     case 4 -> 99;
                     case 5 -> 111;
                     default -> 58;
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
                     e = var15;
                     K = new String[27];
                     long var2 = 9531474173354L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "5öë\u0017¤¨à¬\u008a°\nä°øcYkâz\u0097mËÝ¾\u0011ê\u0017\u0019»Ý¸\u000b[\u0091ä³âòQÏ\u0099X!ç\u0082\u0082,Ï\u0017\u001e3õ·ci0H5ÏÂÊ\u001f²(\u0098O\u0005úÒù\u0085\u0002(æ\u001bÓ(?\u0093tI)ôös\u008eÔ\u009aöø¿\u0003 \u009fsÎíR½öX\r i¦J?Ó<\u0083Á%\u00187\u008bdë¾\u0083_\u0083!bÈZß'\u0012";
                     int var7 = "5öë\u0017¤¨à¬\u008a°\nä°øcYkâz\u0097mËÝ¾\u0011ê\u0017\u0019»Ý¸\u000b[\u0091ä³âòQÏ\u0099X!ç\u0082\u0082,Ï\u0017\u001e3õ·ci0H5ÏÂÊ\u001f²(\u0098O\u0005úÒù\u0085\u0002(æ\u001bÓ(?\u0093tI)ôös\u008eÔ\u009aöø¿\u0003 \u009fsÎíR½öX\r i¦J?Ó<\u0083Á%\u00187\u008bdë¾\u0083_\u0083!bÈZß'\u0012"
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
                                    S = var8;
                                    T = new Integer[18];
                                    long var44 = 9531474173162L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    X = var0;
                                    f = new IdentityHashMap<>();
                                    s = new ArrayList<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "M\u0012Í\u0086cJa×ycBá\u008f¬9s";
                                 var7 = "M\u0012Í\u0086cJa×ycBá\u008f¬9s".length();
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

                  var12 = "ñÉrO\u008e9Ö.*@û\u0083mmqV\u0096o\u008a\u0083ÆD\u0099±L\u0080\r«pì1m_\b7¶ò^ÏÛr\u008fk±^\u0005\u008cr4C\u0011";
                  var14 = "ñÉrO\u008e9Ö.*@û\u0083mmqV\u0096o\u008a\u0083ÆD\u0099±L\u0080\r«pì1m_\b7¶ò^ÏÛr\u008fk±^\u0005\u008cr4C\u0011".length();
                  var11 = '-';
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String b(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 5048) & 65535;
      if (K[var3] == null) {
         char[] var4 = e[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 96;
            case 1 -> 187;
            case 2 -> 43;
            case 3 -> 202;
            case 4 -> 116;
            case 5 -> 84;
            case 6 -> 155;
            case 7 -> 238;
            case 8 -> 29;
            case 9 -> 147;
            case 10 -> 59;
            case 11 -> 138;
            case 12 -> 185;
            case 13 -> 156;
            case 14 -> 205;
            case 15 -> 217;
            case 16 -> 133;
            case 17 -> 109;
            case 18 -> 49;
            case 19 -> 188;
            case 20 -> 170;
            case 21 -> 114;
            case 22 -> 214;
            case 23 -> 101;
            case 24 -> 231;
            case 25 -> 19;
            case 26 -> 221;
            case 27 -> 134;
            case 28 -> 244;
            case 29 -> 177;
            case 30 -> 58;
            case 31 -> 20;
            case 32 -> 53;
            case 33 -> 208;
            case 34 -> 130;
            case 35 -> 34;
            case 36 -> 248;
            case 37 -> 245;
            case 38 -> 241;
            case 39 -> 204;
            case 40 -> 173;
            case 41 -> 93;
            case 42 -> 191;
            case 43 -> 42;
            case 44 -> 11;
            case 45 -> 111;
            case 46 -> 233;
            case 47 -> 184;
            case 48 -> 126;
            case 49 -> 243;
            case 50 -> 73;
            case 51 -> 82;
            case 52 -> 213;
            case 53 -> 72;
            case 54 -> 99;
            case 55 -> 220;
            case 56 -> 250;
            case 57 -> 158;
            case 58 -> 71;
            case 59 -> 91;
            case 60 -> 100;
            case 61 -> 232;
            case 62 -> 1;
            case 63 -> 193;
            case 64 -> 118;
            case 65 -> 8;
            case 66 -> 249;
            case 67 -> 145;
            case 68 -> 90;
            case 69 -> 210;
            case 70 -> 190;
            case 71 -> 240;
            case 72 -> 209;
            case 73 -> 31;
            case 74 -> 108;
            case 75 -> 189;
            case 76 -> 132;
            case 77 -> 18;
            case 78 -> 4;
            case 79 -> 39;
            case 80 -> 194;
            case 81 -> 0;
            case 82 -> 103;
            case 83 -> 88;
            case 84 -> 113;
            case 85 -> 38;
            case 86 -> 127;
            case 87 -> 13;
            case 88 -> 69;
            case 89 -> 106;
            case 90 -> 148;
            case 91 -> 122;
            case 92 -> 235;
            case 93 -> 174;
            case 94 -> 139;
            case 95 -> 37;
            case 96 -> 167;
            case 97 -> 142;
            case 98 -> 41;
            case 99 -> 75;
            case 100 -> 230;
            case 101 -> 63;
            case 102 -> 17;
            case 103 -> 226;
            case 104 -> 143;
            case 105 -> 207;
            case 106 -> 229;
            case 107 -> 141;
            case 108 -> 5;
            case 109 -> 16;
            case 110 -> 104;
            case 111 -> 198;
            case 112 -> 171;
            case 113 -> 10;
            case 114 -> 68;
            case 115 -> 105;
            case 116 -> 115;
            case 117 -> 3;
            case 118 -> 224;
            case 119 -> 35;
            case 120 -> 154;
            case 121 -> 151;
            case 122 -> 55;
            case 123 -> 176;
            case 124 -> 117;
            case 125 -> 201;
            case 126 -> 216;
            case 127 -> 169;
            case 128 -> 175;
            case 129 -> 157;
            case 130 -> 51;
            case 131 -> 228;
            case 132 -> 120;
            case 133 -> 62;
            case 134 -> 239;
            case 135 -> 225;
            case 136 -> 212;
            case 137 -> 159;
            case 138 -> 78;
            case 139 -> 94;
            case 140 -> 27;
            case 141 -> 218;
            case 142 -> 161;
            case 143 -> 56;
            case 144 -> 50;
            case 145 -> 124;
            case 146 -> 163;
            case 147 -> 125;
            case 148 -> 222;
            case 149 -> 153;
            case 150 -> 47;
            case 151 -> 45;
            case 152 -> 246;
            case 153 -> 79;
            case 154 -> 236;
            case 155 -> 92;
            case 156 -> 135;
            case 157 -> 14;
            case 158 -> 146;
            case 159 -> 52;
            case 160 -> 165;
            case 161 -> 77;
            case 162 -> 85;
            case 163 -> 251;
            case 164 -> 182;
            case 165 -> 36;
            case 166 -> 247;
            case 167 -> 87;
            case 168 -> 136;
            case 169 -> 22;
            case 170 -> 196;
            case 171 -> 54;
            case 172 -> 178;
            case 173 -> 199;
            case 174 -> 179;
            case 175 -> 206;
            case 176 -> 25;
            case 177 -> 110;
            case 178 -> 197;
            case 179 -> 255;
            case 180 -> 149;
            case 181 -> 107;
            case 182 -> 6;
            case 183 -> 76;
            case 184 -> 24;
            case 185 -> 254;
            case 186 -> 253;
            case 187 -> 98;
            case 188 -> 237;
            case 189 -> 21;
            case 190 -> 66;
            case 191 -> 211;
            case 192 -> 131;
            case 193 -> 129;
            case 194 -> 203;
            case 195 -> 23;
            case 196 -> 242;
            case 197 -> 140;
            case 198 -> 112;
            case 199 -> 252;
            case 200 -> 181;
            case 201 -> 86;
            case 202 -> 33;
            case 203 -> 168;
            case 204 -> 102;
            case 205 -> 15;
            case 206 -> 65;
            case 207 -> 44;
            case 208 -> 180;
            case 209 -> 152;
            case 210 -> 64;
            case 211 -> 9;
            case 212 -> 164;
            case 213 -> 195;
            case 214 -> 192;
            case 215 -> 61;
            case 216 -> 200;
            case 217 -> 123;
            case 218 -> 32;
            case 219 -> 166;
            case 220 -> 67;
            case 221 -> 7;
            case 222 -> 215;
            case 223 -> 128;
            case 224 -> 81;
            case 225 -> 80;
            case 226 -> 119;
            case 227 -> 160;
            case 228 -> 227;
            case 229 -> 28;
            case 230 -> 172;
            case 231 -> 83;
            case 232 -> 150;
            case 233 -> 223;
            case 234 -> 137;
            case 235 -> 234;
            case 236 -> 74;
            case 237 -> 144;
            case 238 -> 121;
            case 239 -> 60;
            case 240 -> 95;
            case 241 -> 12;
            case 242 -> 186;
            case 243 -> 26;
            case 244 -> 70;
            case 245 -> 48;
            case 246 -> 46;
            case 247 -> 162;
            case 248 -> 89;
            case 249 -> 97;
            case 250 -> 2;
            case 251 -> 183;
            case 252 -> 40;
            case 253 -> 30;
            case 254 -> 219;
            default -> 57;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 35;
      if (T[var3] == null) {
         T[var3] = (int)(S[var3] ^ var1);
      }

      return T[var3];
   }

   private static final class f {
      final String R;
      final String b;
      final Runnable U;
      final float[] e = new float[4];
      final AssetHelper_O y = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final AssetHelper_O Y = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      f(String var1, String var2, Runnable var3) {
         this.R = var1;
         this.b = var2;
         this.U = var3;
      }
   }

   private static record Inner_i(double X, Consumer<class_746> U) {
      public double at() {
         return this.X;
      }

      public Consumer<class_746> action() {
         return this.U;
      }
   }
}
