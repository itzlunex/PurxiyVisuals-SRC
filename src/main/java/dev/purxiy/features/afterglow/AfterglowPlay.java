package dev.purxiy.features.afterglow;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.gfx.GfxHelper_L;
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

public final class AfterglowPlay implements ScreenListener_T {
   private static final float S = 34.0F;
   private static final float i = 24.0F;
   private static final long U;
   private static final float F = 0.9F;
   private static final float l = 0.25F;
   private static final float j = 0.55F;
   private static final Map<dev.purxiy.loader.fabric.module.FeatureModule, AfterglowPlay> N;
   @Nullable
   private static AfterglowPlay X;
   private static final List<AfterglowPlay.Inner_a> E;
   private static double w;
   private static long e;
   private final dev.purxiy.loader.fabric.module.FeatureModule g;
   private final AfterglowSounds R;
   private boolean P;
   private boolean k;
   private boolean D;
   private boolean x;
   private double z;
   private int t;
   private double J;
   private List<AfterglowSounds.v> Q;
   private double M;
   private float s;
   private int u;
   private final double[] T;
   private boolean y;
   private final AfterglowPlay.Inner_w f;
   private final AfterglowPlay.Inner_w O;
   private AfterglowPlay.Inner_w K;
   private AfterglowPlay.Inner_w A;
   private final List<AfterglowPlay.Inner_w> V;
   private final float[] c;
   private final float[] W;
   private boolean q;
   private final AssetHelper_O L;
   private final AssetHelper_O Z;
   private final AssetHelper_O p;
   private final AssetHelper_O n;
   private float I;
   private float H;
   private float h;
   private boolean B;
   private float C;
   private float b;
   private long v;
   private boolean d;
   private final Object G;
   public static boolean o;
   private static final String[] a;
   private static final String[] m;
   private static final long[] r;
   private static final Integer[] Y;

   private AfterglowPlay(dev.purxiy.loader.fabric.module.FeatureModule var1, long var2, AfterglowSounds var4) {
      super();
      long var5 = var2 ^ 123708238617838L;
      long var7 = var2 ^ 72786097739121L;
      long var9 = var2 ^ 128657689558323L;
      long var13 = var2 ^ 118519550883033L;
      this.z = -1.0;
      this.J = -1.0;
      this.Q = List.of();
      this.M = -1.0;
      this.s = 1.0F;
      short var10002 = 3245;
      long var10003 = 6887560920781963942L ^ var2;
      this.T = new double[16];
      this.V = new ArrayList<>();
      this.c = new float[4];
      this.W = new float[4];
      this.L = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.Z = new AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.p = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.n = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.G = new Object();
      this.g = var1;
      boolean var15 = false;
      this.R = var4;
      int var18 = 619567890 - (char)-8854;
      this.f = new AfterglowPlay.Inner_w("Play", "play", () -> this.y(var9));
      int var19 = 619567890 - (char)-8875;
      this.O = new AfterglowPlay.Inner_w("Loop", "repeat", () -> {
         long var3;
         String var6;
         label40: {
            var3 = var13 ^ 2743543129826L;
            boolean var5x = false;
            this.y = !this.y;
            int var10000x = ((this.y) ? 1 : 0);
            if (var13 >= 0L) {
               if (this.y) {
                  var6 = a(-548003670 - -10428, 548003670 + 3111, (int)var13);
                  break label40;
               }

               var10000x = -548003670 - -10430;
            }

            var6 = a(var10000x, 548003670 - 4653, (int)var13);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var6);
         AfterglowPlay var7x = this;
         boolean var10001 = false;
         if (var13 > 1L) {
            if (true) {
               if (!this.y) {
                  return;
               }

               var7x = this;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (!(var7x.M < 0.0)) {
               return;
            }

            var7x = this;
         }

         var7x.y(var3);
      });
      Iterator var16 = var4.Y.iterator();

      AfterglowPlay var10000;
      while (true) {
         if (var16.hasNext()) {
            AfterglowSounds.x var17 = (AfterglowSounds.x)var16.next();
            var10000 = this;
            if (var15) {
               break;
            }

            this.V.add(new AfterglowPlay.Inner_w(var17.label(), var17.icon(), () -> {
               long var4x = var7 ^ 77288880509975L;
               this.B(var17, var4x);
            }));
            if (!var15) {
               continue;
            }
         }

         this.K = new AfterglowPlay.Inner_w("", "rotate-ccw", () -> {
            int var10000x = 896649870 + (char)-10564;
            dev.purxiy.features.afterglow.AfterglowHelper_Y.resetView();
            int var10001 = -896649870 + -((char)-14739);
            int var10002x = (int)var5;
            dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
         });
         var10000 = this;
         break;
      }

      int var20 = 619567890 - (char)-8848;
      var10000.A = new AfterglowPlay.Inner_w("Done", "check", () -> {
         int var10000x = 1460644080 - (char)-6032;
         this.D = true;
         dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000x, -1460644080 - -((char)-16737), (int)var9));
      });
   }

   @Nullable
   public static AfterglowPlay of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 60973055219996L;
      long var3 = var1 ^ 56937280387668L;
      AfterglowPlay var5 = N.get(var0);
      if (var5 == null) {
         AfterglowSounds var6 = dev.purxiy.features.afterglow.AfterglowSounds.of(var0);
         if (var6 == null) {
            return null;
         }

         var5 = new AfterglowPlay(var0, var3, var6);
         N.put(var0, var5);
      }

      return var5;
   }

   static boolean showing(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      AfterglowPlay var1 = X;
      return var1 != null && var1.g == var0 && var1.k;
   }

   static void later(float var0, Consumer<class_746> var1) {
      E.add(new AfterglowPlay.Inner_a(w + (double)var0, var1));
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
         && (X == null || X == this || !X.k);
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
      long var2 = 5999236004155L;
      long var4 = var2 ^ 71101596336229L;
      long var6 = var2 ^ 100212734616753L;
      class_310 var8 = class_310.method_1551();
      if (var1 != this.P) {
         this.P = var1;
         this.B = false;
         if (var1) {
            if (X != null && X != this) {
               X.W(var4, true);
            }

            X = this;
            if (!this.k) {
               this.k = true;
            }

            dev.purxiy.features.afterglow.AfterglowHelper_Y.open();
            this.x = false;
            this.z = -1.0;
            this.t = this.g(var6);
            this.J = -1.0;
            this.d = false;
            this.L.snap(0.0F);
            this.p.snap(0.0F);
            this.w();
         } else {
            this.w();
            E.clear();
            this.y = false;
            dev.purxiy.features.afterglow.AfterglowHelper_Y.close(ModuleBridge.currentOwner() == null);
            if (var8.field_1724 != null) {
               this.R.closed(var8.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.D;
      this.D = false;
      return var1;
   }

   private void W(long var1, boolean var3) {
      AfterglowPlay var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.P) {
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
                     if (var1 <= 1L) {
                        break label48;
                     }

                     if (false) {
                        break label47;
                     }

                     if (this.P) {
                        this.P = false;
                        this.w();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.R.closed(var5.field_1724);
                        }

                        dev.purxiy.features.afterglow.AfterglowHelper_Y.reset();
                     }
                  }

                  var6 = this;
               }

               var10001 = false;
            }

            if (var10001) {
               break label65;
            }

            var10000 = var6.k;
         }

         if (var10000) {
            this.k = false;
         }

         var6 = X;
      }

      if (var6 == this) {
         X = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 129929843226656L;
      long var3 = var1 ^ 57130733699454L;
      AfterglowPlay var5 = X;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.P && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.P && dev.purxiy.features.afterglow.AfterglowHelper_Y.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.afterglow.AfterglowHelper_Y.hurry();
            }

            if (!var5.P && !dev.purxiy.features.afterglow.AfterglowHelper_Y.active()) {
               var5.W(var3, false);
            }
         } else {
            var5.W(var3, true);
         }
      }
   }

   private void y(long var1) {
      boolean var3 = false;
      class_310 var4 = class_310.method_1551();
      if (true) {
         if (var4.field_1724 != null && this.R.note() == null) {
            this.Q = this.R.timeline();
            this.s = Math.max(0.5F, this.R.length());
            this.M = w;
            this.u = 0;
            int var5 = 415229760 - 14246;
            int var6 = 415229760 - 5677;
            int var7 = (int)var1;
            dev.purxiy.loader.fabric.FabricListener_W.play("SELECT", 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play("DENY");
      }
   }

   private void B(AfterglowSounds.x var1, long var2) {
      boolean var4 = false;
      class_310 var5 = class_310.method_1551();
      if (true) {
         if (var5.field_1724 != null && this.R.note() == null) {
            var1.action().accept(var5.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(a(-920111400 - -17922, -920111400 + -7577, (int)var2));
      }
   }

   private int g(long var1) {
      int var4 = 1;
      Iterator var5 = this.g.settings().iterator();
      boolean var3 = false;

      int var10000;
      while (true) {
         if (var5.hasNext()) {
            dev.purxiy.core.setting.Setting var6 = (dev.purxiy.core.setting.Setting)var5.next();

            try {
               var10000 = var4;
               int var9 = 17383;
               long var11 = 1289344270870344485L ^ var1;
               var9 = 31;
               if (var1 >= 0L) {
                  var10000 = var4 * 31;
                  if (var3) {
                     break;
                  }

                  var9 = var6.save().hashCode();
               }

               var4 = var10000 + var9;
            } catch (RuntimeException var8) {
               short var10001 = 2840;
               long var10002 = 8824546089991388100L ^ var1;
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

   private void w() {
      this.M = -1.0;
      this.u = 0;
      this.Q = List.of();
   }
   private void s(long var1) {
      AfterglowPlay var23 = null;
      AfterglowPlay var27 = null;
      double var29 = 0.0;
      double var36 = 0.0;
      AfterglowPlay var30 = null;
      byte var37 = 0;
      long var3 = var1 ^ 58233752670431L;
      long var5 = var1 ^ 8444631481382L;
      long var8 = System.nanoTime();
      byte var7 = 0;
      float var10 = e == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - e) / 1.0E9F);
      e = var8;
      w += (double)var10;
      class_746 var11 = class_310.method_1551().field_1724;
      if (var11 != null) {
         label318: {
            double var10000 = this.M;
            if (var7 == 0) {
               double var10001 = 0.0;
               if (var1 >= 1L) {
                  if (!(this.M >= 0.0)) {
                     break label318;
                  }

                  var10000 = w;
                  var10001 = this.M;
               }

               var10000 -= var10001;
            }

            double var12 = var10000;

            while (true) {
               if (this.u < this.Q.size()) {
                  var10000 = (double)this.Q.get(this.u).at();
                  byte var31 = var7;
                  if (var1 >= 0L) {
                     if (var7 != 0) {
                        break;
                     }

                     var31 = var7;
                  }

                  if (var31 != 0) {
                     break;
                  }

                  if (var10000 <= var12) {
                     Object var18 = this;
                     if (var7 == 0) {
                        if (this.u < this.T.length) {
                           this.T[this.u] = w;
                        }

                        var18 = this.Q.get(this.u++);
                     }

                     ((AfterglowSounds.v)var18).action().accept(var11);
                     if (var7 == 0) {
                        continue;
                     }
                  }
               }

               if (var1 <= 1L) {
                  break label318;
               }

               var10000 = var12;
               break;
            }

            double var38;
            int var19 = (var38 = var10000 - (double)(this.s + (this.y ? 0.9F : 0.0F))) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
            byte var32 = var7;
            if (var1 >= 0L) {
               if (var7 == 0) {
                  if (var19 < 0) {
                     break label318;
                  }

                  var19 = ((this.y) ? 1 : 0);
               }

               var32 = var7;
            }

            label280:
            if (var32 == 0) {
               if (var19 != 0) {
                  var19 = ((this.P) ? 1 : 0);
                  if (var7 != 0) {
                     break label280;
                  }

                  if (this.P) {
                     this.y(var3);
                     if (var7 == 0) {
                        break label318;
                     }
                  }
               }

               double var39;
               var19 = (var39 = var12 - ((double)this.s + 1.2)) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
            }

            if (var19 >= 0) {
               this.w();
            }
         }

         Iterator var14 = E.iterator();

         int var21;
         label269:
         while (true) {
            Object var20;
            if (var14.hasNext()) {
               var20 = var14.next();
            } else {
               var20 = this;
               if (var1 > 1L) {
                  var21 = this.g(var5);
                  break;
               }
            }

            do {
               AfterglowPlay.Inner_a var13 = (AfterglowPlay.Inner_a)var20;
               var21 = var7;
               if (var1 > 0L) {
                  if (var7 == 0) {
                     double var40;
                     var21 = (var40 = var13.J - w) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label269;
                     }

                     if (var21 <= 0) {
                        var14.remove();
                        var13.h.accept(var11);
                        if (var7 == 0) {
                           continue label269;
                        }
                     } else if (var7 == 0) {
                        continue label269;
                     }
                  } else {
                     var13.h.accept(var11);
                     if (var7 == 0) {
                        continue label269;
                     }
                  }
               } else {
                  if (var7 != 0) {
                     break label269;
                  }

                  if (var7 <= 0) {
                     var14.remove();
                     var13.h.accept(var11);
                     if (var7 == 0) {
                        continue label269;
                     }
                  } else if (var7 == 0) {
                     continue label269;
                  }
               }

               var20 = this;
            } while (var1 <= 1L);

            var21 = this.g(var5);
            break;
         }

         int var35;
         label230: {
            label229: {
               label324: {
                  label325: {
                     int var15 = var21;
                     var21 = var15;
                     var35 = var7;
                     if (var1 >= 0L) {
                        if (var7 != 0) {
                           break label325;
                        }

                        var35 = this.t;
                     }

                     if (var15 != var35) {
                        this.t = var15;
                        this.J = w;
                     }

                     var23 = this;
                     if (var7 != 0) {
                        break label324;
                     }

                     double var41;
                     var21 = (var41 = this.J - 0.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                  }

                  if (var21 >= 0) {
                     double var42;
                     var21 = (var42 = w - this.J - 0.55F) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label229;
                     }

                     if (var21 >= 0) {
                        label213: {
                           label327: {
                              this.J = -1.0;
                              double var25 = this.M;
                              if (var7 == 0) {
                                 double var34 = 0.0;
                                 if (var1 >= 0L) {
                                    if (!(this.M >= 0.0)) {
                                       break label327;
                                    }

                                    var25 = w;
                                    var34 = this.M;
                                 }

                                 var25 -= var34;
                              }

                              double var43;
                              var21 = (var43 = var25 - (double)this.s) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                              if (var7 != 0) {
                                 break label213;
                              }

                              if (var21 < 0) {
                                 var21 = 1;
                                 break label213;
                              }
                           }

                           var21 = 0;
                        }

                        int var16 = var21;
                        var23 = this;
                        if (var7 != 0) {
                           break label324;
                        }

                        label200:
                        if (this.P) {
                           var23 = this;
                           if (var7 != 0) {
                              break label324;
                           }

                           var21 = ((this.x) ? 1 : 0);
                           if (var1 >= 1L) {
                              if (!this.x) {
                                 break label200;
                              }

                              var21 = var16;
                           }

                           var35 = var7;
                           if (var1 <= 0L) {
                              break label230;
                           }

                           if (var7 != 0) {
                              break label229;
                           }

                           if (var21 == 0) {
                              var23 = this;
                              if (var7 != 0) {
                                 break label324;
                              }

                              if (this.R.note() == null) {
                                 this.y(var3);
                              }
                           }
                        }
                     }
                  }

                  var23 = this;
               }

               var21 = ((var23.P) ? 1 : 0);
            }

            var35 = var7;
         }

         if (var1 > 0L) {
            if (var35 == 0) {
               if (var21 == 0) {
                  return;
               }

               var21 = ((dev.purxiy.features.afterglow.AfterglowHelper_Y.settled()) ? 1 : 0);
            }

            var35 = var7;
         }

         label330: {
            if (var35 == 0) {
               if (var21 == 0) {
                  return;
               }

               var27 = this;
               if (var7 != 0) {
                  break label330;
               }

               double var44;
               var21 = (var44 = this.z - 0.0) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
            }

            if (var21 < 0) {
               this.z = w;
            }

            var27 = this;
         }

         label162: {
            label332: {
               label160: {
                  label333: {
                     var21 = ((var27.x) ? 1 : 0);
                     if (var7 == 0) {
                        if (var27.x) {
                           return;
                        }

                        var29 = w;
                        var36 = this.z;
                        if (var1 < 1L) {
                           break label160;
                        }

                        var29 = w - this.z;
                        if (var7 != 0) {
                           break label333;
                        }

                        double var45;
                        var21 = (var45 = var29 - 0.25) == 0.0 ? 0 : (var45 < 0.0 ? -1 : 1);
                     }

                     if (var21 < 0) {
                        return;
                     }

                     var30 = this;
                     var37 = var7;
                     if (var1 < 1L) {
                        break label162;
                     }

                     if (var7 != 0) {
                        break label332;
                     }

                     this.x = true;
                     var29 = this.M;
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
            if (var30.R.note() != null) {
               return;
            }

            var30 = this;
         }

         var30.y(var3);
      }
   }

   @Override
   public void render(UiCanvas var1, float var2, float var3) {
      long var4 = 37320541543783L;
      long var6 = var4 ^ 132006373178571L;
      long var8 = var4 ^ 107111942058840L;
      long var10 = var4 ^ 110480729763292L;
      long var12 = var4 ^ 23079192719417L;
      long var14 = var4 ^ 69918376725145L;
      this.s(var6);
      dev.purxiy.gfx.GfxAlphaDepth var16 = var1.canvas;
      this.I = var3;
      this.H = var16.width();
      this.h = var16.height();
      float var17 = 16.0F;
      float var18 = Math.max(var17 + 200.0F, var3 - 16.0F);
      float var19 = (var17 + var18) / 2.0F;
      float var20 = 110.0F;
      dev.purxiy.features.afterglow.AfterglowHelper_Y.frame(var19 / this.H * 2.0F - 1.0F, 1.0F - (this.h - var20) / this.h);
      float var21 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(S((dev.purxiy.features.afterglow.AfterglowHelper_Y.progress() - 0.62F) / 0.38F, var8));
      float var22 = this.L.target(this.P ? var21 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.B) {
         var1.claim(this.G, UiCanvas.e.MOVE);
      }

      if (var22 <= 0.01F) {
         this.c[2] = 0.0F;
      } else {
         var16.pushAlpha(var22);
         float var23 = (1.0F - var22) * 18.0F;
         this.m(var1, var16, var17, var18, var10, var23);
         this.E(var14, var1, var16, var23);
         this.X(var12, var1, var16, var17, var22);
         var16.popAlpha();
      }
   }

   private void m(UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, float var4, long var5, float var7) {
      boolean var34 = false;
      int var52 = 0;
      byte var53 = 0;
      boolean var54 = false;
      dev.purxiy.gfx.GfxAlphaDepth var55 = null;
      float var64 = 0.0F;
      float var66 = 0.0F;
      float var67 = 0.0F;
      long var8 = var5 ^ 103549059579938L;
      long var10 = var5 ^ 5050305552008L;
      long var12 = var5 ^ 136668733819276L;
      long var14 = var5 ^ 5573758623364L;
      long var16 = var5 ^ 24112083540980L;
      String var19 = "Live preview";
      boolean var18 = false;
      float var20 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var19, 9.5F);
      List var21 = this.W();
      this.q = false;
      float var22 = this.y(var2, var10, var21);
      float var81;
      int var10000 = (var81 = 32.0F + var20 + var22 + 10.0F - (var4 - var3)) == 0.0F ? 0 : (var81 < 0.0F ? -1 : 1);
      if (!var18) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var23;
      var23 = var10000;
      var10000 = var23;
      label263:
      if (!var18) {
         if (var23 != 0) {
            float var82;
            var10000 = (var82 = 26.0F + var22 + 10.0F - (var4 - var3)) == 0.0F ? 0 : (var82 < 0.0F ? -1 : 1);
            if (var18) {
               break label263;
            }

            if (var10000 > 0) {
               this.q = true;
               var22 = this.y(var2, var10, var21);
            }
         }

         var10000 = var23;
      }

      float var24;
      float var26;
      float var27;
      label255: {
         var24 = var10000 != 0 ? 26.0F : 32.0F + var20;
         float var25 = var24 + var22 + 10.0F;
         var26 = Math.max(var3, (var3 + var4) / 2.0F - var25 / 2.0F);
         var27 = this.h - 22.0F - 34.0F + var7;
         this.c[0] = var26;
         this.c[1] = var27 - 24.0F - 8.0F;
         this.c[2] = var25;
         this.c[3] = 66.0F;
         short var10010 = 16207;
         long var10011 = 605251633947943604L ^ var5;
         var2.shadow(var26, var27, var25, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, 1879048192);
         short var10006 = 14694;
         long var10007 = 4565459987464299679L ^ var5;
         var2.roundRect(var26, var27, var25, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-300872416));
         short var10008 = 2966;
         long var10009 = 4943384956762265210L ^ var5;
         short var78 = 27775;
         long var80 = 3224829970442121615L ^ var5;
         var2.roundRectOutlineGradient(var26, var27, var25, 34.0F, 17.0F, 1.0F, 90.0F, 788529151, 184549375);
         float var28 = var27 + 17.0F;
         float var29 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var1.time * 3.2F));
         dev.purxiy.gfx.GfxAlphaDepth var49 = var2;
         if (!var18) {
            var2.glowCircle(var26 + 12.0F + 6.0F, var28, 3.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F * var29));
            var2.circle(var26 + 12.0F + 6.0F, var28, 3.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, var29));
            if (var23 != 0) {
               break label255;
            }

            var49 = var2;
         }

         var49.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var19, var26 + 12.0F + 14.0F + 6.0F, var28, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      float var30;
      label249: {
         label267: {
            var30 = var26 + var24;
            double var50 = this.M;
            double var62 = 0.0;
            if (!var18) {
               if (!(this.M >= 0.0)) {
                  break label267;
               }

               var50 = w - this.M;
               var62 = (double)this.s;
            }

            double var83;
            var10000 = (var83 = var50 - var62) == 0.0 ? 0 : (var83 < 0.0 ? -1 : 1);
            if (var18) {
               break label249;
            }

            if (var10000 < 0) {
               var10000 = 1;
               break label249;
            }
         }

         var10000 = 0;
      }

      int var31 = var10000;
      float var32 = this.n.target(var31 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));

      for (AfterglowPlay.Inner_w _f_var34 : (List<Inner_w>)var21) {
         Object var61 = null;
         float var35 = this.C(var16, _f_var34) ? 14.0F : 5.0F;
         if (!var18) {
            if (this.C(var16, _f_var34)) {
               float var63 = var30 + var35 / 2.0F - 0.5F;
               float var65 = var27 + 9.0F;
               short var10005 = 5057;
               long var70 = 7800855008349751L ^ var5;
               var2.rect(var63, var65, 1.0F, 16.0F, 486539263);
            }

            var30 += var35;
         }

         float var36;
         float var37;
         float var38;
         label234: {
            var36 = this.W(var2, var8, _f_var34);
            var37 = 24.0F;
            var38 = var27 + (34.0F - var37) / 2.0F;
            _f_var34.o[0] = var30;
            _f_var34.o[1] = var38;
            _f_var34.o[2] = var36;
            _f_var34.o[3] = var37;
            if (_f_var34 == this.K) {
               var52 = ((dev.purxiy.features.afterglow.AfterglowHelper_Y.moved()) ? 1 : 0);
               if (var18) {
                  break label234;
               }

               if (var52 == 0) {
                  var52 = 0;
                  break label234;
               }
            }

            var52 = 1;
         }

         byte var39;
         label227: {
            label269: {
               var39 = (byte)(var52);
               var53 = var39;
               if (!var18) {
                  if (var39 == 0) {
                     break label269;
                  }

                  var53 = ((this.B) ? (byte)1 : (byte)0);
               }

               if (!var18) {
                  if (var53 != 0) {
                     break label269;
                  }

                  var53 = ((var1.masked()) ? (byte)1 : (byte)0);
               }

               if (!var18) {
                  if (var53 != 0) {
                     break label269;
                  }

                  var53 = ((x(_f_var34.o, var1.mouseX, var1.mouseY, var12)) ? (byte)1 : (byte)0);
               }

               if (var18) {
                  break label227;
               }

               if (var53 != 0) {
                  var53 = 1;
                  break label227;
               }
            }

            var53 = 0;
         }

         byte var40 = var53;
         if (var40 != 0) {
            var1.claim(_f_var34, UiCanvas.e.HAND);
         }

         float var41;
         label203: {
            var41 = _f_var34.c.target(var40 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            float var42 = _f_var34.U.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
            var2.push();
            var2.scaleAround(1.0F - 0.05F * var42, var30 + var36 / 2.0F, var38 + var37 / 2.0F);
            if (_f_var34 == this.O) {
               var54 = this.y;
               if (var18) {
                  break label203;
               }

               if (this.y) {
                  var54 = ((1) != 0);
                  break label203;
               }
            }

            var54 = ((0) != 0);
         }

         byte var43;
         float var68;
         float var10004;
         label196: {
            label270: {
               label271: {
                  var43 = ((var54) ? (byte)1 : (byte)0);
                  if (!var18) {
                     if (_f_var34 != this.f) {
                        break label271;
                     }

                     var2.glow(
                        var30, var38, var36, var37, var37 / 2.0F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var41 + 0.15F * var32)
                     );
                     var55 = var2;
                     var64 = var30;
                     var66 = var38;
                     var67 = var36;
                     var10004 = var37;
                     var68 = var37;
                     if (var18) {
                        break label196;
                     }

                     var2.roundRectGradient(
                        var30,
                        var38,
                        var36,
                        var37,
                        var37 / 2.0F,
                        0.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.88F + 0.12F * var41),
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.88F + 0.12F * var41)
                     );
                  }

                  if (!(var32 > 0.01F)) {
                     break label270;
                  }

                  double var56 = this.M;
                  if (!var18) {
                     if (!(this.M >= 0.0)) {
                        break label270;
                     }

                     var56 = (w - this.M) / (double)this.s;
                  }

                  float var44 = S((float)var56, var14);
                  var2.pushClip(var30, var38, var36, var37, var37 / 2.0F);
                  var2.rect(var30, var38, var36 * var44, var37, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.13F * var32));
                  var2.popClip();
                  if (!var18) {
                     break label270;
                  }
               }

               if (var43 != 0) {
                  var2.roundRectGradient(
                     var30,
                     var38,
                     var36,
                     var37,
                     var37 / 2.0F,
                     0.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.7F + 0.2F * var41),
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.7F + 0.2F * var41)
                  );
                  if (!var18) {
                     break label270;
                  }
               }

               var68 = var37 / 2.0F;
               short var71 = 20513;
               long var72 = 6746009406140304860L ^ var5;
               short var73 = 8367;
               long var75 = 3581765195971931L ^ var5;
               var2.roundRect(var30, var38, var36, var37, var68, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 654311423, var41));
            }

            var55 = var2;
            var64 = var30;
            var66 = var38;
            var67 = var36;
            var10004 = var37;
            var68 = var37 / 2.0F;
         }

         label280: {
            short var74 = 1974;
            long var76 = 816125835347008072L ^ var5;
            short var77 = 16376;
            long var79 = 6610091744457433615L ^ var5;
            var55.roundRectOutline(var64, var66, var67, var10004, var68, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(452984831, 1124073471, var41));
            label171:
            if (_f_var34 != this.f) {
               var10000 = var43;
               if (!var18) {
                  if (var43 != 0) {
                     break label171;
                  }

                  var10000 = var39;
               }

               if (!var18) {
                  if (var10000 != 0) {
                     var10000 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var41);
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
            int var47;
            label157: {
               var47 = var10000;
               if (!var18) {
                  if (!_f_var34.r.isEmpty()) {
                     AfterglowPlay var59 = this;
                     if (!var18) {
                        if (!this.q) {
                           break label157;
                        }

                        var59 = this;
                     }

                     if (!var59.V.contains(_f_var34)) {
                        break label157;
                     }
                  }

                  var2.icon(_f_var34.p, var30 + var36 / 2.0F, var38 + var37 / 2.0F, 12.0F, var47);
               }

               if (!var18) {
                  break label274;
               }
            }

            label144: {
               AfterglowPlay.Inner_w var60 = _f_var34;
               if (!var18) {
                  if (_f_var34 == this.f && var32 > 0.5F) {
                     var61 = a(-289009350 - -7433, -289009350 - -10966, (int)var5);
                     break label144;
                  }

                  var60 = _f_var34;
               }

               var61 = var60.p;
            }

            String var45 = (String)var61;
            int var46 = _f_var34 == this.A ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var41) : var47;
            var2.icon(var45, var30 + 11.0F + 5.5F, var38 + var37 / 2.0F, 11.0F, var46);
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               _f_var34.r,
               var30 + 11.0F + 11.0F + 5.0F,
               var38 + var37 / 2.0F,
               9.0F,
               var47,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         var2.pop();
         var30 += var36;
         if (var18) {
            break;
         }
      }
   }

   private List<AfterglowPlay.Inner_w> W() {
      ArrayList var1 = new ArrayList();
      var1.add(this.f);
      var1.add(this.O);
      var1.addAll(this.V);
      var1.add(this.K);
      var1.add(this.A);
      return var1;
   }

   private boolean C(long var1, AfterglowPlay.Inner_w var3) {
      boolean var4 = false;
      return var3 == this.f || var3 == this.K || !this.V.isEmpty() && var3 == this.V.getFirst();
   }

   private float y(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, List var4) {
      long var5 = var2 ^ 99758018584234L;
      long var7 = var2 ^ 19214971143548L;
      float var10 = 0.0F;
      boolean var9 = false;
      Iterator var11 = var4.iterator();

      float var10000;
      while (true) {
         if (var11.hasNext()) {
            AfterglowPlay.Inner_w var12 = (AfterglowPlay.Inner_w)var11.next();
            var10000 = var10;
            if (var9) {
               break;
            }

            float var10001 = this.W(var1, var5, var12);
            short var10002 = ((this.C(var7, var12)) ? (short)1 : (short)0);
            if (!var9) {
               if (var10002 != 0) {
                  var10002 = 8733;
                  long var10003 = 573401423951765871L ^ var2;
                  var10002 = 14;
               } else {
                  var10002 = 5;
               }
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

   private float W(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, AfterglowPlay.Inner_w var4) {
      boolean var5 = false;
      return !var4.r.isEmpty() && (!this.q || !this.V.contains(var4)) ? 27.0F + var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var4.r, 9.0F) + 12.0F : 28.0F;
   }

   private void E(long var1, UiCanvas var3, dev.purxiy.gfx.GfxAlphaDepth var4, float var5) {
      float var41 = 0.0F;
      float var47 = 0.0F;
      float var49 = 0.0F;
      long var6 = var1 ^ 104444297738689L;
      long var8 = var1 ^ 99546864114389L;
      float var11 = this.c[0] + this.c[2] / 2.0F;
      boolean var10 = false;
      float var12 = this.h - 22.0F - 34.0F - 8.0F - 24.0F + var5;
      String var13 = this.R.note();
      if (var13 != null) {
         float var36 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 8.5F);
         float var37 = var36 + 40.0F;
         float var38 = var11 - var37 / 2.0F;
         this.q(var4, var38, var8, var12, var37);
         int var50 = -2040366690 - -20326;
         int var52 = -2040366690 - -13912;
         int var55 = (int)var1;
         var4.icon("info", var38 + 16.0F, var12 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var38 + 28.0F, var12 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var40;
         label133: {
            AfterglowPlay var10000 = this;
            if (!var10) {
               if (this.M >= 0.0) {
                  var40 = this.Q;
                  break label133;
               }

               var10000 = this;
            }

            var40 = var10000.R.timeline();
         }

         List var14 = var40;
         int var15 = var14.size();
         if (var15 != 0) {
            float var16 = 18.0F;
            float[] var17 = new float[var15];
            float var18 = 0.0F;
            int var19 = 0;

            while (true) {
               if (var19 < var15) {
                  var17[var19] = 12.0F + var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((AfterglowSounds.v)var14.get(var19)).label(), 8.5F);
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

            float var43;
            label117: {
               float var39 = var41;
               AfterglowPlay var42 = this;
               if (!var10) {
                  if (this.Z.value() <= 0.0F) {
                     var43 = this.Z.snap(var39).value();
                     break label117;
                  }

                  var42 = this;
               }

               var43 = var42.Z.target(var39).update(var3.dt);
            }

            float var20 = var43;
            float var21 = var11 - var20 / 2.0F;
            this.W[0] = var21;
            this.W[1] = var12;
            this.W[2] = var20;
            this.W[3] = 24.0F;
            this.q(var4, var21, var8, var12, var20);
            float var22 = var12 + 12.0F;
            double var44 = this.M;
            if (!var10) {
               var44 = this.M >= 0.0 ? w - this.M : -1.0;
            }

            double var23 = var44;
            float var25 = var11 - var18 / 2.0F;
            int var26 = 0;

            while (var26 < var15) {
               AfterglowSounds.v var27 = (AfterglowSounds.v)var14.get(var26);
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

                     if (var46 < this.T.length) {
                        var47 = (float)(w - this.T[var26]);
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
                        AfterglowSounds.v var32 = (AfterglowSounds.v)var14.get(var26 - 1);
                        float var33 = var25 - var16 + 3.0F;
                        var49 = var25 - 3.0F;
                        if (var10) {
                           break label95;
                        }

                        float var34 = var49;
                        float var10002 = var22 - 0.5F;
                        float var10003 = var34 - var33;
                        short var10005 = 624;
                        long var10006 = 2018357171856439495L ^ var1;
                        var4.rect(var33, var10002, var10003, 1.0F, 587202559);
                        if (var23 >= (double)var32.at()) {
                           float var35 = S((float)((var23 - (double)var32.at()) / (double)Math.max(0.05F, var27.at() - var32.at())), var6);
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
                     short var56 = 29836;
                     long var57 = 4014579947941301813L ^ var1;
                     var10004 = 1090519039;
                  }
               }

               var4.circle(var31, var22, var53, var10004);
               dev.purxiy.gfx.font.FontResource var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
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

   private void q(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, long var3, float var5, float var6) {
      short var10010 = 28463;
      long var10011 = 1132369278648897358L ^ var3;
      var1.shadow(var2, var5, var6, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1342177280);
      short var10006 = 1238;
      long var10007 = 7326307784942691507L ^ var3;
      var1.roundRect(var2, var5, var6, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-703525600));
      short var7 = 8974;
      long var10008 = 4602301877162476385L ^ var3;
      var1.roundRectOutline(var2, var5, var6, 24.0F, 12.0F, 1.0F, 452984831);
   }

   private void X(long var1, UiCanvas var3, dev.purxiy.gfx.GfxAlphaDepth var4, float var5, float var6) {
      long var7;
      int var10000;
      label49: {
         var7 = var1 ^ 125220315603061L;
         boolean var9 = ((false));
         label39:
         if (this.P && !this.d) {
            var10000 = ((dev.purxiy.features.afterglow.AfterglowHelper_Y.settled()) ? 1 : 0);
            if (true) {
               if (var10000 == 0) {
                  break label39;
               }

               double var17;
               var10000 = (var17 = this.z - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            }

            if (false) {
               break label49;
            }

            if (var10000 < 0 || w - this.z < 9.0) {
               var10000 = 1;
               break label49;
            }
         }

         var10000 = 0;
      }

      int var10 = var10000;
      float var11 = this.p.target(var10 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var3.dt) * 0.6F);
      if (!(var11 <= 0.01F)) {
         String var12 = a(695588490 - 8936, 695588490 + 10512, (int)var1);
         float var13 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, 8.5F);
         float var14 = var13 + 40.0F;
         float var15 = 22.0F - (1.0F - var11) * 6.0F;
         float var16 = Math.max(var5, (var5 + this.I - 16.0F) / 2.0F - var14 / 2.0F);
         var4.pushAlpha(var11 / Math.max(var6, 0.01F) * var6);
         this.q(var4, var16, var7, var15, var14);
         var4.icon("mouse", var16 + 16.0F, var15 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, var16 + 28.0F, var15 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var4.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 59059070193980L;
      long var6 = var4 ^ 13677198272523L;
      if (!this.P) {
         return false;
      } else if (this.c[2] > 0.0F && x(this.c, var1, var2, var6)) {
         if (var3 == 0) {
            for (AfterglowPlay.Inner_w var9 : this.W()) {
               if (x(var9.o, var1, var2, var6) && (var9 != this.K || dev.purxiy.features.afterglow.AfterglowHelper_Y.moved())) {
                  var9.U.snap(1.0F).target(0.0F);
                  var9.w.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var8 = System.currentTimeMillis();
         if (var3 == 0 && var8 - this.v < 320L) {
            this.v = 0L;
            if (dev.purxiy.features.afterglow.AfterglowHelper_Y.moved()) {
               dev.purxiy.features.afterglow.AfterglowHelper_Y.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.v = var8;
            this.B = true;
            this.C = var1;
            this.b = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.B) {
         float var3 = var1 - this.C;
         float var4 = var2 - this.b;
         this.C = var1;
         this.b = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.afterglow.AfterglowHelper_Y.drag(var3, var4);
            this.d = true;
            this.v = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.B = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.P && var3 != 0.0) {
         dev.purxiy.features.afterglow.AfterglowHelper_Y.zoom(var3);
         this.d = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 45284156789723L;
      long var4 = var2 ^ 74936128643752L;
      if (!this.P) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.f.U.snap(1.0F).target(0.0F);
               this.y(var4);
               return true;
            case 76:
               this.O.w.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static AfterglowPlay current() {
      return X;
   }

   String describe() {
      long var1 = 79865801694520L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.g.id(), this.P, this.k, null, null, null, null};
      String var10005;
      if (this.M >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", w - this.M);
      } else {
         int var4 = -884853570 - -20237;
         int var5 = 884853570 - (char)-19930;
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.y;
      var3[5] = w;
      var3[6] = dev.purxiy.features.afterglow.AfterglowHelper_Y.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean x(float[] var0, float var1, float var2, long var3) {
      boolean var5 = false;
      if (var0[2] > 0.0F && var1 >= var0[0]) {
         float var10000 = var1;
         float[] var10001 = var0;
         byte var10002 = 0;
         if (var3 > 0L) {
            if (true) {
               if (!(var1 <= var0[0] + var0[2])) {
                  return false;
               }

               var10000 = var2;
               var10001 = var0;
            }

            var10002 = 0;
         }

         if (var3 >= 0L) {
            if (var10002 == 0) {
               if (!(var10000 >= var10001[1])) {
                  return false;
               }

               var10000 = var2;
               var10001 = var0;
            }

            var10002 = 1;
         }

         if (var10000 <= var10001[var10002] + var0[3]) {
            return true;
         }
      }

      return false;
   }

   private static float S(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static void closeOwned() {
      long var0 = 137552575704015L;
      long var2 = var0 ^ 62414923600529L;
      if (X != null) {
         X.W(var2, true);
      }

      dev.purxiy.features.afterglow.AfterglowHelper_Y.reset();
      N.clear();
      E.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "\u0005/\u000f@\u0005\u0003¾\u008f8\u0014\nFG\rbáïB/Ë\u0010\n\rÉµ±\u009bW@0\u0092k\f-ï\u009bµ%\u0084[óIS\u009d\u0097\u0003xà\u001e@á\u0094\u001c  `æ®Z\u0013¬E¼f¹\u0086óU\u000f¢\u0080¿|\u001b\u0091êò\u0094v\u0014\u0082~Õ\u009eëàO~\"á\\\u0091\u0092:\u0094\u0097¼ÎumlÄ\u0082Ôô\u001c\u0094 Å\u008d7uã¿\fñ\u0088\u0000YV\u00195@\u0084%$Y\u0007|Ú=xÉY£\u0002è´\u0004ZôÙo\u0005\u0081\u000f\byq\n\u000e¶\u0004\\À(f×O\u000f\tóej$`å?fu\u0004\u0093Q}÷\u00041æ\u0001G\u0004 b+Â\u0004<\u0084¹t\u0005¥ÙST\u0006\u0006\u0083(\u0088ÄYª-\t¸ðô9\u0004ß\u000ehÙ&W\u009c\bÈ\u0099<\u00038Do;ÏÃ\u0013)¬aÃÖÚ¿Å\u0018\u009b3\u0004s\u0084\u0099Q8\u0088$¿\u0006w// 42\u0003\u0007\u009cñ<s¡B/Ò\u0089ã \u0092Î\u009af\u0099êö¶\u008cèþû>\u00187ª·¸þ\u0010ðËâ[\u001c\u0012\u0088a.\u0000Ò\u0086±û§8Zd6\u008a7£D¼\u0083qI/Wà?\"\bäfmÄ\u0003Õ8n";
      int var14 = "\u0005/\u000f@\u0005\u0003¾\u008f8\u0014\nFG\rbáïB/Ë\u0010\n\rÉµ±\u009bW@0\u0092k\f-ï\u009bµ%\u0084[óIS\u009d\u0097\u0003xà\u001e@á\u0094\u001c  `æ®Z\u0013¬E¼f¹\u0086óU\u000f¢\u0080¿|\u001b\u0091êò\u0094v\u0014\u0082~Õ\u009eëàO~\"á\\\u0091\u0092:\u0094\u0097¼ÎumlÄ\u0082Ôô\u001c\u0094 Å\u008d7uã¿\fñ\u0088\u0000YV\u00195@\u0084%$Y\u0007|Ú=xÉY£\u0002è´\u0004ZôÙo\u0005\u0081\u000f\byq\n\u000e¶\u0004\\À(f×O\u000f\tóej$`å?fu\u0004\u0093Q}÷\u00041æ\u0001G\u0004 b+Â\u0004<\u0084¹t\u0005¥ÙST\u0006\u0006\u0083(\u0088ÄYª-\t¸ðô9\u0004ß\u000ehÙ&W\u009c\bÈ\u0099<\u00038Do;ÏÃ\u0013)¬aÃÖÚ¿Å\u0018\u009b3\u0004s\u0084\u0099Q8\u0088$¿\u0006w// 42\u0003\u0007\u009cñ<s¡B/Ò\u0089ã \u0092Î\u009af\u0099êö¶\u008cèþû>\u00187ª·¸þ\u0010ðËâ[\u001c\u0012\u0088a.\u0000Ò\u0086±û§8Zd6\u008a7£D¼\u0083qI/Wà?\"\bäfmÄ\u0003Õ8n"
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
                     case 0 -> 28;
                     case 1 -> 97;
                     case 2 -> 14;
                     case 3 -> 69;
                     case 4 -> 15;
                     case 5 -> 35;
                     default -> 72;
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
                     m = new String[27];
                     long var2 = 106775208560187L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "Ç-d¨¯ÉD£\u009d\u0089\u0085\u0012ôpà\u000fF»Zà?\u00197\u008eG\u000e\u001f\u0018\nF\u00137Uå²J\u0000Yß?{:Êº5açÅ\u0089Pr¶jhT4zv\u001d\u000bÚ«IißÄó\u0002\u0086%â\u0083\ny<É\u000f\u008a4$$`\u009cæ \u0086+pÉ·BL\u0090\u0011\u0007Hß±±d,ê\u0004^pðË¥ \u009aøð\u0098\u0011¹\u0011¦/¨\u008b\u0016\u0083 ,£_\u0016ý";
                     int var7 = "Ç-d¨¯ÉD£\u009d\u0089\u0085\u0012ôpà\u000fF»Zà?\u00197\u008eG\u000e\u001f\u0018\nF\u00137Uå²J\u0000Yß?{:Êº5açÅ\u0089Pr¶jhT4zv\u001d\u000bÚ«IißÄó\u0002\u0086%â\u0083\ny<É\u000f\u008a4$$`\u009cæ \u0086+pÉ·BL\u0090\u0011\u0007Hß±±d,ê\u0004^pðË¥ \u009aøð\u0098\u0011¹\u0011¦/¨\u008b\u0016\u0083 ,£_\u0016ý"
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
                                    r = var8;
                                    Y = new Integer[18];
                                    long var44 = 106775208560507L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    U = var0;
                                    N = new IdentityHashMap<>();
                                    E = new ArrayList<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "¤ý\"KÉ¹`j\u0005\u0093Õ\u0010úu\u009f\u0005";
                                 var7 = "¤ý\"KÉ¹`j\u0005\u0093Õ\u0010úu\u009f\u0005".length();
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

                  var12 = "uÆ¡\u0005\u0004Ø\u0013\u00ad\u0093";
                  var14 = "uÆ¡\u0005\u0004Ø\u0013\u00ad\u0093".length();
                  var11 = 4;
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -8454) & 65535;
      if (m[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 253;
            case 1 -> 107;
            case 2 -> 54;
            case 3 -> 108;
            case 4 -> 206;
            case 5 -> 9;
            case 6 -> 222;
            case 7 -> 214;
            case 8 -> 156;
            case 9 -> 101;
            case 10 -> 94;
            case 11 -> 129;
            case 12 -> 88;
            case 13 -> 174;
            case 14 -> 36;
            case 15 -> 139;
            case 16 -> 223;
            case 17 -> 115;
            case 18 -> 208;
            case 19 -> 140;
            case 20 -> 121;
            case 21 -> 207;
            case 22 -> 40;
            case 23 -> 15;
            case 24 -> 89;
            case 25 -> 152;
            case 26 -> 82;
            case 27 -> 84;
            case 28 -> 57;
            case 29 -> 68;
            case 30 -> 177;
            case 31 -> 120;
            case 32 -> 63;
            case 33 -> 231;
            case 34 -> 5;
            case 35 -> 72;
            case 36 -> 216;
            case 37 -> 33;
            case 38 -> 66;
            case 39 -> 17;
            case 40 -> 230;
            case 41 -> 20;
            case 42 -> 243;
            case 43 -> 145;
            case 44 -> 1;
            case 45 -> 113;
            case 46 -> 165;
            case 47 -> 170;
            case 48 -> 150;
            case 49 -> 74;
            case 50 -> 218;
            case 51 -> 221;
            case 52 -> 186;
            case 53 -> 96;
            case 54 -> 27;
            case 55 -> 154;
            case 56 -> 233;
            case 57 -> 229;
            case 58 -> 114;
            case 59 -> 77;
            case 60 -> 79;
            case 61 -> 215;
            case 62 -> 167;
            case 63 -> 225;
            case 64 -> 250;
            case 65 -> 100;
            case 66 -> 91;
            case 67 -> 237;
            case 68 -> 39;
            case 69 -> 56;
            case 70 -> 241;
            case 71 -> 126;
            case 72 -> 21;
            case 73 -> 200;
            case 74 -> 249;
            case 75 -> 235;
            case 76 -> 65;
            case 77 -> 239;
            case 78 -> 86;
            case 79 -> 28;
            case 80 -> 90;
            case 81 -> 128;
            case 82 -> 176;
            case 83 -> 6;
            case 84 -> 31;
            case 85 -> 116;
            case 86 -> 122;
            case 87 -> 137;
            case 88 -> 42;
            case 89 -> 10;
            case 90 -> 131;
            case 91 -> 30;
            case 92 -> 147;
            case 93 -> 43;
            case 94 -> 187;
            case 95 -> 50;
            case 96 -> 197;
            case 97 -> 212;
            case 98 -> 80;
            case 99 -> 161;
            case 100 -> 105;
            case 101 -> 38;
            case 102 -> 53;
            case 103 -> 12;
            case 104 -> 220;
            case 105 -> 146;
            case 106 -> 153;
            case 107 -> 3;
            case 108 -> 136;
            case 109 -> 219;
            case 110 -> 255;
            case 111 -> 143;
            case 112 -> 7;
            case 113 -> 112;
            case 114 -> 18;
            case 115 -> 204;
            case 116 -> 198;
            case 117 -> 164;
            case 118 -> 117;
            case 119 -> 102;
            case 120 -> 151;
            case 121 -> 203;
            case 122 -> 180;
            case 123 -> 240;
            case 124 -> 224;
            case 125 -> 217;
            case 126 -> 95;
            case 127 -> 48;
            case 128 -> 160;
            case 129 -> 193;
            case 130 -> 238;
            case 131 -> 182;
            case 132 -> 0;
            case 133 -> 103;
            case 134 -> 93;
            case 135 -> 175;
            case 136 -> 85;
            case 137 -> 46;
            case 138 -> 236;
            case 139 -> 64;
            case 140 -> 168;
            case 141 -> 67;
            case 142 -> 55;
            case 143 -> 70;
            case 144 -> 185;
            case 145 -> 130;
            case 146 -> 157;
            case 147 -> 119;
            case 148 -> 118;
            case 149 -> 244;
            case 150 -> 189;
            case 151 -> 211;
            case 152 -> 196;
            case 153 -> 184;
            case 154 -> 252;
            case 155 -> 2;
            case 156 -> 155;
            case 157 -> 210;
            case 158 -> 132;
            case 159 -> 148;
            case 160 -> 158;
            case 161 -> 133;
            case 162 -> 123;
            case 163 -> 51;
            case 164 -> 194;
            case 165 -> 178;
            case 166 -> 159;
            case 167 -> 127;
            case 168 -> 202;
            case 169 -> 81;
            case 170 -> 26;
            case 171 -> 92;
            case 172 -> 44;
            case 173 -> 24;
            case 174 -> 191;
            case 175 -> 29;
            case 176 -> 16;
            case 177 -> 195;
            case 178 -> 98;
            case 179 -> 25;
            case 180 -> 110;
            case 181 -> 245;
            case 182 -> 213;
            case 183 -> 242;
            case 184 -> 169;
            case 185 -> 166;
            case 186 -> 179;
            case 187 -> 35;
            case 188 -> 251;
            case 189 -> 8;
            case 190 -> 59;
            case 191 -> 22;
            case 192 -> 87;
            case 193 -> 226;
            case 194 -> 83;
            case 195 -> 37;
            case 196 -> 209;
            case 197 -> 13;
            case 198 -> 34;
            case 199 -> 19;
            case 200 -> 73;
            case 201 -> 205;
            case 202 -> 190;
            case 203 -> 227;
            case 204 -> 171;
            case 205 -> 71;
            case 206 -> 104;
            case 207 -> 125;
            case 208 -> 76;
            case 209 -> 183;
            case 210 -> 52;
            case 211 -> 135;
            case 212 -> 228;
            case 213 -> 97;
            case 214 -> 61;
            case 215 -> 14;
            case 216 -> 247;
            case 217 -> 78;
            case 218 -> 60;
            case 219 -> 142;
            case 220 -> 199;
            case 221 -> 45;
            case 222 -> 188;
            case 223 -> 172;
            case 224 -> 192;
            case 225 -> 232;
            case 226 -> 99;
            case 227 -> 23;
            case 228 -> 141;
            case 229 -> 162;
            case 230 -> 254;
            case 231 -> 181;
            case 232 -> 47;
            case 233 -> 69;
            case 234 -> 234;
            case 235 -> 111;
            case 236 -> 134;
            case 237 -> 106;
            case 238 -> 41;
            case 239 -> 49;
            case 240 -> 163;
            case 241 -> 75;
            case 242 -> 248;
            case 243 -> 124;
            case 244 -> 138;
            case 245 -> 144;
            case 246 -> 201;
            case 247 -> 109;
            case 248 -> 173;
            case 249 -> 62;
            case 250 -> 58;
            case 251 -> 4;
            case 252 -> 246;
            case 253 -> 11;
            case 254 -> 149;
            default -> 32;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27974;
      if (Y[var3] == null) {
         Y[var3] = (int)(r[var3] ^ var1);
      }

      return Y[var3];
   }

   private static record Inner_a(double J, Consumer<class_746> h) {
      public double at() {
         return this.J;
      }

      public Consumer<class_746> action() {
         return this.h;
      }
   }

   private static final class Inner_w {
      final String r;
      final String p;
      final Runnable w;
      final float[] o = new float[4];
      final AssetHelper_O c = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final AssetHelper_O U = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      Inner_w(String var1, String var2, Runnable var3) {
         this.r = var1;
         this.p = var2;
         this.w = var3;
      }
   }
}
