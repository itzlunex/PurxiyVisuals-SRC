package dev.purxiy.features.jumpcircles;

import dev.purxiy.core.setting.Setting;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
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

public final class JumpcirclesPlay implements ScreenListener_T {
   private static final float b = 34.0F;
   private static final float T = 24.0F;
   private static final long p;
   private static final float G = 0.9F;
   private static final float Y = 0.25F;
   private static final float i = 0.55F;
   private static final Map<dev.purxiy.loader.fabric.module.FeatureModule, JumpcirclesPlay> q;
   @Nullable
   private static JumpcirclesPlay B;
   private static final List<JumpcirclesPlay.Inner_n> y;
   private static double S;
   private static long Q;
   private final dev.purxiy.loader.fabric.module.FeatureModule d;
   private final JumpcirclesSounds H;
   private boolean C;
   private boolean v;
   private boolean t;
   private boolean s;
   private double M;
   private int A;
   private double J;
   private List<JumpcirclesSounds.v> D;
   private double r;
   private float P;
   private int a;
   private final double[] h;
   private boolean F;
   private final JumpcirclesPlay.Inner_u k;
   private final JumpcirclesPlay.Inner_u E;
   private JumpcirclesPlay.Inner_u L;
   private JumpcirclesPlay.Inner_u w;
   private final List<JumpcirclesPlay.Inner_u> o;
   private final float[] e;
   private final float[] R;
   private boolean O;
   private final dev.purxiy.core.asset.AssetHelper_O Z;
   private final dev.purxiy.core.asset.AssetHelper_O W;
   private final dev.purxiy.core.asset.AssetHelper_O l;
   private final dev.purxiy.core.asset.AssetHelper_O N;
   private float x;
   private float I;
   private float f;
   private boolean U;
   private float X;
   private float K;
   private long V;
   private boolean c;
   private final Object n;
   public static boolean u;
   private static final String[] g;
   private static final String[] j;
   private static final long[] m;
   private static final Integer[] z;

   private JumpcirclesPlay(dev.purxiy.loader.fabric.module.FeatureModule var1, long var2, JumpcirclesSounds var4) {
      super();

            int var2x = 0;
      int var0 = 0;
      int var1x = 0;
long var10001 = var2 ^ 43301077927066L;
      int var5 = (int)((var2 ^ 43301077927066L) >>> 48);
      int var6 = (int)((var2 ^ 43301077927066L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var2 ^ 36881904706637L;
      var10001 = var2 ^ 124804746901360L;
      int var10 = (int)((var2 ^ 124804746901360L) >>> 48);
      int var11 = (int)((var2 ^ 124804746901360L) << 16 >>> 48);
      int var12 = (int)(var10001 << 32 >>> 32);
      long var15 = var2 ^ 76628385028375L;

      boolean var17 = false;
      this.M = -1.0;
      this.J = -1.0;
      this.D = List.of();
      this.r = -1.0;
      this.P = 1.0F;
      short var21 = 12859;
      long var10002 = 4951085849268807439L ^ var2;
      this.h = new double[16];
      this.o = new ArrayList<>();
      this.e = new float[4];
      this.R = new float[4];
      this.Z = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.W = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 41.0F);
      this.l = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.N = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.n = new Object();
      this.d = var1;
      this.H = var4;
      this.k = new JumpcirclesPlay.Inner_u("Play", "play", () -> this.Y(var8));
      this.E = new JumpcirclesPlay.Inner_u("Loop", "repeat", () -> {
         long var3;
         String var6x;
         label40: {
            var3 = var15 ^ 113830663233719L;
            boolean var5x = ((false));
            this.F = !this.F;
            int var10000 = ((this.F) ? 1 : 0);
            if (var15 > 1L) {
               if (this.F) {
                  var6x = a(-1038729750 - -((char)-7612), 1038598680 + (char)-1462, (int)var15);
                  break label40;
               }

               var10000 = -1038729750 - -((char)-7604);
            }

            var6x = a(var10000, -1038729750 - -((char)-5486), (int)var15);
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(var6x);
         JumpcirclesPlay var7x = this;
         boolean var10001x = false;
         if (var15 >= 1L) {
            if (true) {
               if (!this.F) {
                  return;
               }

               var7x = this;
            }

            var10001x = false;
         }

         if (!var10001x) {
            if (!(var7x.r < 0.0)) {
               return;
            }

            var7x = this;
         }

         var7x.Y(var3);
      });
      Iterator var18 = var4.G.iterator();

      while (true) {
         if (var18.hasNext()) {
            JumpcirclesSounds.i var19 = (JumpcirclesSounds.i)var18.next();
            this.o.add(new JumpcirclesPlay.Inner_u(var19.label(), var19.icon(), () -> {
               int var3 = 0;
               long var5x = (long)var2x << 48 | (long)var3 << 48 >>> 16 | (long)var7 << 32 >>> 32;
               long var7x = (var5x ^ 22959916066311L) >>> 32;
               int var9 = (int)((var5x ^ 22959916066311L) << 32 >>> 32);
               this.W(var7x, var19, var9);
            }));
            if (var17) {
               break;
            }

            if (!var17) {
               continue;
            }
         }

         this.L = new JumpcirclesPlay.Inner_u("", "rotate-ccw", () -> {
            long var3 = (long)var0 << 48 | (long)var1x << 48 >>> 16 | (long)var12 << 32 >>> 32;
            dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.resetView();
            dev.purxiy.loader.fabric.FabricListener_W.play(a(-215610150 - -((char)-32408), 215610150 - (char)-4943, (int)var3), 1.1F);
         });
         this.w = new JumpcirclesPlay.Inner_u("Done", "check", () -> {
            int var10000 = -1855426920 + -4399;
            this.t = true;
            dev.purxiy.loader.fabric.FabricListener_W.play(a(var10000, 1855426920 + 4275, (int)var8));
         });
         break;
      }
   }

   @Nullable
   public static JumpcirclesPlay of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 20032002566162L;
      long var3 = var1 ^ 79331231132369L;
      JumpcirclesPlay var5 = q.get(var0);
      if (var5 == null) {
         JumpcirclesSounds var6 = dev.purxiy.features.jumpcircles.JumpcirclesSounds.of(var0);
         if (var6 == null) {
            return null;
         }

         var5 = new JumpcirclesPlay(var0, var3, var6);
         q.put(var0, var5);
      }

      return var5;
   }

   static boolean showing(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      JumpcirclesPlay var1 = B;
      return var1 != null && var1.d == var0 && var1.v;
   }

   static void later(float var0, Consumer<class_746> var1) {
      y.add(new JumpcirclesPlay.Inner_n(S + (double)var0, var1));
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
         && (B == null || B == this || !B.v);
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
      long var2 = 3955695549956L;
      long var4 = var2 ^ 123179719647106L;
      long var6 = var2 ^ 114500828452496L;
      class_310 var8 = class_310.method_1551();
      if (var1 != this.C) {
         this.C = var1;
         this.U = false;
         if (var1) {
            if (B != null && B != this) {
               B.i(var4, true);
            }

            B = this;
            if (!this.v) {
               this.v = true;
            }

            dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.open();
            this.s = false;
            this.M = -1.0;
            this.A = this.C(var6);
            this.J = -1.0;
            this.c = false;
            this.Z.snap(0.0F);
            this.l.snap(0.0F);
            this.m();
         } else {
            this.m();
            y.clear();
            this.F = false;
            dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.close(ModuleBridge.currentOwner() == null);
            if (var8.field_1724 != null) {
               this.H.closed(var8.field_1724);
            }
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.t;
      this.t = false;
      return var1;
   }

   private void i(long var1, boolean var3) {
      JumpcirclesPlay var6 = null;
      boolean var10000;
      boolean var10001;
      label61: {
         label60: {
            boolean var4 = false;
            if (this.C) {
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
                     if (var1 <= 0L) {
                        break label48;
                     }

                     if (false) {
                        break label47;
                     }

                     if (this.C) {
                        this.C = false;
                        this.m();
                        class_310 var5 = class_310.method_1551();
                        if (var5.field_1724 != null) {
                           this.H.closed(var5.field_1724);
                        }

                        dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.reset();
                     }
                  }

                  var6 = this;
               }

               var10001 = false;
            }

            if (var10001) {
               break label65;
            }

            var10000 = var6.v;
         }

         if (var10000) {
            this.v = false;
         }

         var6 = B;
      }

      if (var6 == this) {
         B = null;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 131112278870468L;
      long var3 = var1 ^ 5153800579138L;
      JumpcirclesPlay var5 = B;
      if (var5 != null) {
         if (var0.field_1687 != null && var0.field_1724 != null) {
            if (var5.C && ModuleBridge.currentOwner() == null) {
               var5.setOpen(false);
            }

            if (!var5.C && dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.active() && ModuleBridge.currentOwner() == null) {
               dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.hurry();
            }

            if (!var5.C && !dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.active()) {
               var5.i(var3, false);
            }
         } else {
            var5.i(var3, true);
         }
      }
   }

   private void Y(long var1) {
      boolean var3 = false;
      class_310 var4 = class_310.method_1551();
      if (true) {
         if (var4.field_1724 != null && this.H.note() == null) {
            this.D = this.H.timeline();
            this.P = Math.max(0.5F, this.H.length());
            this.r = S;
            this.a = 0;
            int var5 = -2044167720 + -31045;
            int var6 = 2044167720 + 13695;
            int var7 = (int)var1;
            dev.purxiy.loader.fabric.FabricListener_W.play("SELECT", 1.05F, 0.7F);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play("DENY");
      }
   }

   private void W(long var1, JumpcirclesSounds.i var3, int var4) {
      long var5 = var1 << 32 | (long)var4 << 32 >>> 32;
      boolean var7 = false;
      class_310 var8 = class_310.method_1551();
      if (true) {
         if (var8.field_1724 != null && this.H.note() == null) {
            var3.action().accept(var8.field_1724);
            return;
         }

         dev.purxiy.loader.fabric.FabricListener_W.play(a(-1186576710 + -11034, -1186576710 - -1341, (int)var5));
      }
   }

   private int C(long var1) {
      int var4 = 1;
      boolean var3 = false;
      Iterator var5 = this.d.settings().iterator();

      int var10000;
      while (true) {
         if (var5.hasNext()) {
            Setting var6 = (Setting)var5.next();

            try {
               short var9 = 8919;
               long var10 = 8146025448809536950L ^ var1;
               var10000 = var4 * 31;
               if (var1 >= 0L) {
                  if (var3) {
                     break;
                  }

                  var10000 += var6.save().hashCode();
               }

               var4 = var10000;
            } catch (RuntimeException var8) {
               short var10001 = 24443;
               long var10002 = 8192244147649011733L ^ var1;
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

   private void m() {
      this.r = -1.0;
      this.a = 0;
      this.D = List.of();
   }
   private void q(long var1) {
      JumpcirclesPlay var23 = null;
      JumpcirclesPlay var27 = null;
      double var29 = 0.0;
      JumpcirclesPlay var30 = null;
      byte var36 = 0;
      long var3 = var1 ^ 87870719093495L;
      long var5 = var1 ^ 101671341422848L;
      long var8 = System.nanoTime();
      byte var7 = 0;
      float var10 = Q == 0L ? 0.0F : Math.min(0.1F, (float)(var8 - Q) / 1.0E9F);
      Q = var8;
      S += (double)var10;
      class_746 var11 = class_310.method_1551().field_1724;
      if (var11 != null) {
         label311: {
            double var10000 = this.r;
            if (var7 == 0) {
               double var10001 = 0.0;
               if (var1 > 1L) {
                  if (!(this.r >= 0.0)) {
                     break label311;
                  }

                  var10000 = S;
                  var10001 = this.r;
               }

               var10000 -= var10001;
            }

            double var12 = var10000;

            double var31;
            label312: {
               while (true) {
                  if (this.a < this.D.size()) {
                     var10000 = (double)this.D.get(this.a).at();
                     if (var7 != 0) {
                        break;
                     }

                     var31 = var12;
                     if (var7 != 0) {
                        break label312;
                     }

                     if (var10000 <= var12) {
                        Object var18 = this;
                        if (var7 == 0) {
                           if (this.a < this.h.length) {
                              this.h[this.a] = S;
                           }

                           var18 = this.D.get(this.a++);
                        }

                        ((JumpcirclesSounds.v)var18).action().accept(var11);
                        if (var7 == 0) {
                           continue;
                        }
                     }
                  }

                  if (var1 <= 1L) {
                     break label311;
                  }

                  var10000 = var12;
                  break;
               }

               var31 = (double)(this.P + (this.F ? 0.9F : 0.0F));
            }

            double var37;
            int var19 = (var37 = var10000 - var31) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
            byte var32 = var7;
            if (var1 > 0L) {
               if (var7 == 0) {
                  if (var19 < 0) {
                     break label311;
                  }

                  var19 = ((this.F) ? 1 : 0);
               }

               var32 = var7;
            }

            label274:
            if (var32 == 0) {
               if (var19 != 0) {
                  var19 = ((this.C) ? 1 : 0);
                  if (var7 != 0) {
                     break label274;
                  }

                  if (this.C) {
                     this.Y(var3);
                     if (var7 == 0) {
                        break label311;
                     }
                  }
               }

               double var38;
               var19 = (var38 = var12 - ((double)this.P + 1.2)) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
            }

            if (var19 >= 0) {
               this.m();
            }
         }

         Iterator var14 = y.iterator();

         int var21;
         label263:
         while (true) {
            Object var20;
            if (var14.hasNext()) {
               var20 = var14.next();
            } else {
               var20 = this;
               if (var1 > 1L) {
                  var21 = this.C(var5);
                  break;
               }
            }

            do {
               JumpcirclesPlay.Inner_n var13 = (JumpcirclesPlay.Inner_n)var20;
               var21 = var7;
               if (var1 >= 0L) {
                  if (var7 == 0) {
                     double var39;
                     var21 = (var39 = var13.m - S) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label263;
                     }

                     if (var21 <= 0) {
                        var14.remove();
                        var13.h.accept(var11);
                        if (var7 == 0) {
                           continue label263;
                        }
                     } else if (var7 == 0) {
                        continue label263;
                     }
                  } else {
                     var13.h.accept(var11);
                     if (var7 == 0) {
                        continue label263;
                     }
                  }
               } else {
                  if (var7 != 0) {
                     break label263;
                  }

                  if (var7 <= 0) {
                     var14.remove();
                     var13.h.accept(var11);
                     if (var7 == 0) {
                        continue label263;
                     }
                  } else if (var7 == 0) {
                     continue label263;
                  }
               }

               var20 = this;
            } while (var1 <= 1L);

            var21 = this.C(var5);
            break;
         }

         int var35;
         label224: {
            label223: {
               label318: {
                  label319: {
                     int var15 = var21;
                     var21 = var15;
                     var35 = var7;
                     if (var1 > 1L) {
                        if (var7 != 0) {
                           break label319;
                        }

                        var35 = this.A;
                     }

                     if (var15 != var35) {
                        this.A = var15;
                        this.J = S;
                     }

                     var23 = this;
                     if (var7 != 0) {
                        break label318;
                     }

                     double var40;
                     var21 = (var40 = this.J - 0.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
                  }

                  if (var21 >= 0) {
                     double var41;
                     var21 = (var41 = S - this.J - 0.55F) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                     if (var7 != 0) {
                        break label223;
                     }

                     if (var21 >= 0) {
                        label207: {
                           label321: {
                              this.J = -1.0;
                              double var25 = this.r;
                              double var34 = 0.0;
                              if (var7 == 0) {
                                 if (!(this.r >= 0.0)) {
                                    break label321;
                                 }

                                 var25 = S - this.r;
                                 var34 = (double)this.P;
                              }

                              double var42;
                              var21 = (var42 = var25 - var34) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                              if (var7 != 0) {
                                 break label207;
                              }

                              if (var21 < 0) {
                                 var21 = 1;
                                 break label207;
                              }
                           }

                           var21 = 0;
                        }

                        int var16 = var21;
                        var23 = this;
                        if (var7 != 0) {
                           break label318;
                        }

                        label196:
                        if (this.C) {
                           var23 = this;
                           if (var7 != 0) {
                              break label318;
                           }

                           var21 = ((this.s) ? 1 : 0);
                           if (var1 > 0L) {
                              if (!this.s) {
                                 break label196;
                              }

                              var21 = var16;
                           }

                           var35 = var7;
                           if (var1 <= 0L) {
                              break label224;
                           }

                           if (var7 != 0) {
                              break label223;
                           }

                           if (var21 == 0) {
                              var23 = this;
                              if (var7 != 0) {
                                 break label318;
                              }

                              if (this.H.note() == null) {
                                 this.Y(var3);
                              }
                           }
                        }
                     }
                  }

                  var23 = this;
               }

               var21 = ((var23.C) ? 1 : 0);
            }

            var35 = var7;
         }

         if (var1 > 0L) {
            if (var35 == 0) {
               if (var21 == 0) {
                  return;
               }

               var21 = ((dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.settled()) ? 1 : 0);
            }

            var35 = var7;
         }

         label324: {
            if (var35 == 0) {
               if (var21 == 0) {
                  return;
               }

               var27 = this;
               if (var7 != 0) {
                  break label324;
               }

               double var43;
               var21 = (var43 = this.M - 0.0) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
            }

            if (var21 < 0) {
               this.M = S;
            }

            var27 = this;
         }

         label158: {
            label326: {
               label327: {
                  var21 = ((var27.s) ? 1 : 0);
                  if (var7 == 0) {
                     if (var27.s) {
                        return;
                     }

                     var29 = S;
                     if (var1 >= 1L) {
                        if (var7 != 0) {
                           break label327;
                        }

                        var29 = S - this.M;
                     }

                     double var44;
                     var21 = (var44 = var29 - 0.25) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                  }

                  if (var21 < 0) {
                     return;
                  }

                  var30 = this;
                  var36 = var7;
                  if (var1 <= 1L) {
                     break label158;
                  }

                  if (var7 != 0) {
                     break label326;
                  }

                  this.s = true;
                  var29 = this.r;
               }

               if (!(var29 < 0.0)) {
                  return;
               }

               var30 = this;
            }

            var36 = var7;
         }

         if (var36 == 0) {
            if (var30.H.note() != null) {
               return;
            }

            var30 = this;
         }

         var30.Y(var3);
      }
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3) {
      long var4 = 57841039920762L;
      long var6 = var4 ^ 131303321289622L;
      long var8 = var4 ^ 42451990878605L;
      long var10 = var4 ^ 133995897015169L;
      long var12 = var4 ^ 44274966639350L;
      long var14 = var4 ^ 3682170314734L;
      this.q(var14);
      GfxAlphaDepth var16 = var1.canvas;
      this.x = var3;
      this.I = var16.width();
      this.f = var16.height();
      float var17 = 16.0F;
      float var18 = Math.max(var17 + 200.0F, var3 - 16.0F);
      float var19 = (var17 + var18) / 2.0F;
      float var20 = 110.0F;
      dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.frame(var19 / this.I * 2.0F - 1.0F, 1.0F - (this.f - var20) / this.f);
      float var21 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(N((dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.progress() - 0.62F) / 0.38F, var6));
      float var22 = this.Z.target(this.C ? var21 : 0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt)) * var2;
      if (this.U) {
         var1.claim(this.n, dev.purxiy.ui.canvas.UiCanvas.e.MOVE);
      }

      if (var22 <= 0.01F) {
         this.e[2] = 0.0F;
      } else {
         var16.pushAlpha(var22);
         float var23 = (1.0F - var22) * 18.0F;
         this.x(var1, var8, var16, var17, var18, var23);
         this.J(var10, var1, var16, var23);
         this.f(var1, var16, var17, var22, var12);
         var16.popAlpha();
      }
   }

   private void x(dev.purxiy.ui.canvas.UiCanvas var1, long var2, GfxAlphaDepth var4, float var5, float var6, float var7) {
      boolean var34 = false;
      int var53 = 0;
      byte var54 = 0;
      boolean var55 = false;
      GfxAlphaDepth var56 = null;
      float var65 = 0.0F;
      float var67 = 0.0F;
      long var8 = var2 ^ 54934298751172L;
      long var10 = var2 ^ 90123178138139L;
      long var12 = var2 ^ 34060990334296L;
      long var14 = var2 ^ 78790166312025L;
      long var16 = var2 ^ 136704360285259L;
      int var10000 = 896912010 - 24182;
      String var19 = "Live preview";
      float var20 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var19, 9.5F);
      List var21 = this.U();
      this.O = false;
      boolean var18 = false;
      float var22 = this.Y(var4, var14, var21);
      float var83;
      var10000 = (var83 = 32.0F + var20 + var22 + 10.0F - (var6 - var5)) == 0.0F ? 0 : (var83 < 0.0F ? -1 : 1);
      if (!var18) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var23;
      var23 = var10000;
      var10000 = var23;
      label263:
      if (!var18) {
         if (var23 != 0) {
            float var84;
            var10000 = (var84 = 26.0F + var22 + 10.0F - (var6 - var5)) == 0.0F ? 0 : (var84 < 0.0F ? -1 : 1);
            if (var18) {
               break label263;
            }

            if (var10000 > 0) {
               this.O = true;
               var22 = this.Y(var4, var14, var21);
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
         var26 = Math.max(var5, (var5 + var6) / 2.0F - var25 / 2.0F);
         var27 = this.f - 22.0F - 34.0F + var7;
         this.e[0] = var26;
         this.e[1] = var27 - 24.0F - 8.0F;
         this.e[2] = var25;
         this.e[3] = 66.0F;
         short var10010 = 13146;
         long var10011 = 575017909441459025L ^ var2;
         var4.shadow(var26, var27, var25, 34.0F, 17.0F, 22.0F, 0.0F, 0.0F, 6.0F, 1879048192);
         short var10006 = 1052;
         long var10007 = 5148993108547453970L ^ var2;
         var4.roundRect(var26, var27, var25, 34.0F, 17.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-300872416));
         short var10008 = 18447;
         long var10009 = 2565554208562219008L ^ var2;
         short var80 = 32263;
         long var82 = 4199749003757927937L ^ var2;
         var4.roundRectOutlineGradient(var26, var27, var25, 34.0F, 17.0F, 1.0F, 90.0F, 788529151, 184549375);
         float var28 = var27 + 17.0F;
         float var29 = dev.purxiy.core.asset.AssetMode.reduced() ? 0.7F : 0.55F + 0.45F * (float)Math.sin((double)(var1.time * 3.2F));
         GfxAlphaDepth var50 = var4;
         if (!var18) {
            var4.glowCircle(var26 + 12.0F + 6.0F, var28, 3.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F * var29));
            var4.circle(var26 + 12.0F + 6.0F, var28, 3.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, var29));
            if (var23 != 0) {
               break label255;
            }

            var50 = var4;
         }

         var50.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var19, var26 + 12.0F + 14.0F + 6.0F, var28, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      float var30;
      label249: {
         label267: {
            var30 = var26 + var24;
            double var51 = this.r;
            double var63 = 0.0;
            if (!var18) {
               if (!(this.r >= 0.0)) {
                  break label267;
               }

               var51 = S - this.r;
               var63 = (double)this.P;
            }

            double var85;
            var10000 = (var85 = var51 - var63) == 0.0 ? 0 : (var85 < 0.0 ? -1 : 1);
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
      float var32 = this.N.target(var31 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));

      for (JumpcirclesPlay.Inner_u _f_var34 : (List<Inner_u>)var21) {
         Object var62 = null;
         float var35 = this.i(var16, _f_var34) ? 14.0F : 5.0F;
         if (!var18) {
            if (this.i(var16, _f_var34)) {
               float var64 = var30 + var35 / 2.0F - 0.5F;
               float var66 = var27 + 9.0F;
               short var10005 = 8667;
               long var70 = 6516199433572475351L ^ var2;
               var4.rect(var64, var66, 1.0F, 16.0F, 486539263);
            }

            var30 += var35;
         }

         float var36;
         float var37;
         float var38;
         label234: {
            var36 = this.X(var4, _f_var34, var8);
            var37 = 24.0F;
            var38 = var27 + (34.0F - var37) / 2.0F;
            _f_var34.T[0] = var30;
            _f_var34.T[1] = var38;
            _f_var34.T[2] = var36;
            _f_var34.T[3] = var37;
            if (_f_var34 == this.L) {
               var53 = ((dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.moved()) ? 1 : 0);
               if (var18) {
                  break label234;
               }

               if (var53 == 0) {
                  var53 = 0;
                  break label234;
               }
            }

            var53 = 1;
         }

         byte var39;
         label227: {
            label269: {
               var39 = (byte)(var53);
               var54 = var39;
               if (!var18) {
                  if (var39 == 0) {
                     break label269;
                  }

                  var54 = ((this.U) ? (byte)1 : (byte)0);
               }

               if (!var18) {
                  if (var54 != 0) {
                     break label269;
                  }

                  var54 = ((var1.masked()) ? (byte)1 : (byte)0);
               }

               if (!var18) {
                  if (var54 != 0) {
                     break label269;
                  }

                  var54 = ((e(_f_var34.T, var12, var1.mouseX, var1.mouseY)) ? (byte)1 : (byte)0);
               }

               if (var18) {
                  break label227;
               }

               if (var54 != 0) {
                  var54 = 1;
                  break label227;
               }
            }

            var54 = 0;
         }

         byte var40 = var54;
         if (var40 != 0) {
            var1.claim(_f_var34, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         }

         float var41;
         label203: {
            var41 = _f_var34.t.target(var40 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
            float var42 = _f_var34.g.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
            var4.push();
            var4.scaleAround(1.0F - 0.05F * var42, var30 + var36 / 2.0F, var38 + var37 / 2.0F);
            if (_f_var34 == this.E) {
               var55 = this.F;
               if (var18) {
                  break label203;
               }

               if (this.F) {
                  var55 = ((1) != 0);
                  break label203;
               }
            }

            var55 = ((0) != 0);
         }

         byte var43;
         float var68;
         float var71;
         int var73;
         float var10003;
         float var10004;
         label196: {
            label270: {
               label271: {
                  var43 = ((var55) ? (byte)1 : (byte)0);
                  if (!var18) {
                     if (_f_var34 != this.k) {
                        break label271;
                     }

                     var56 = var4;
                     var65 = var30;
                     var67 = var38;
                     var10003 = var36;
                     var10004 = var37;
                     var68 = var37 / 2.0F;
                     var71 = 12.0F;
                     var73 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F + 0.2F * var41 + 0.15F * var32);
                     if (var18) {
                        break label196;
                     }

                     var4.glow(var30, var38, var36, var37, var68, 12.0F, var73);
                     var4.roundRectGradient(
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

                  double var57 = this.r;
                  if (!var18) {
                     if (!(this.r >= 0.0)) {
                        break label270;
                     }

                     var57 = (S - this.r) / (double)this.P;
                  }

                  float var44 = N((float)var57, var10);
                  var4.pushClip(var30, var38, var36, var37, var37 / 2.0F);
                  var4.rect(var30, var38, var36 * var44, var37, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.13F * var32));
                  var4.popClip();
                  if (!var18) {
                     break label270;
                  }
               }

               if (var43 != 0) {
                  var4.roundRectGradient(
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
               short var72 = 28939;
               long var74 = 2132026922220040456L ^ var2;
               short var75 = 9719;
               long var77 = 8513928490526828013L ^ var2;
               var4.roundRect(var30, var38, var36, var37, var68, dev.purxiy.gfx.GfxHelper_L.lerp(352321535, 654311423, var41));
            }

            var56 = var4;
            var65 = var30;
            var67 = var38;
            var10003 = var36;
            var10004 = var37;
            var68 = var37 / 2.0F;
            var71 = 1.0F;
            short var76 = 27045;
            long var78 = 4524623140210354604L ^ var2;
            short var79 = 30103;
            long var81 = 6474350031158457750L ^ var2;
            var73 = dev.purxiy.gfx.GfxHelper_L.lerp(452984831, 1124073471, var41);
         }

         label280: {
            var56.roundRectOutline(var65, var67, var10003, var10004, var68, var71, var73);
            label171:
            if (_f_var34 != this.k) {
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
                  if (!_f_var34.z.isEmpty()) {
                     JumpcirclesPlay var60 = this;
                     if (!var18) {
                        if (!this.O) {
                           break label157;
                        }

                        var60 = this;
                     }

                     if (!var60.o.contains(_f_var34)) {
                        break label157;
                     }
                  }

                  var4.icon(_f_var34.E, var30 + var36 / 2.0F, var38 + var37 / 2.0F, 12.0F, var47);
               }

               if (!var18) {
                  break label274;
               }
            }

            label144: {
               JumpcirclesPlay.Inner_u var61 = _f_var34;
               if (!var18) {
                  if (_f_var34 == this.k && var32 > 0.5F) {
                     var62 = a(896912010 - 24187, -896912010 - -22460, (int)var2);
                     break label144;
                  }

                  var61 = _f_var34;
               }

               var62 = var61.E;
            }

            String var45 = (String)var62;
            int var46 = _f_var34 == this.w ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.TEXT, var41) : var47;
            var4.icon(var45, var30 + 11.0F + 5.5F, var38 + var37 / 2.0F, 11.0F, var46);
            var4.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               _f_var34.z,
               var30 + 11.0F + 11.0F + 5.0F,
               var38 + var37 / 2.0F,
               9.0F,
               var47,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         var4.pop();
         var30 += var36;
         if (var18) {
            break;
         }
      }
   }

   private List<JumpcirclesPlay.Inner_u> U() {
      ArrayList var1 = new ArrayList();
      var1.add(this.k);
      var1.add(this.E);
      var1.addAll(this.o);
      var1.add(this.L);
      var1.add(this.w);
      return var1;
   }

   private boolean i(long var1, JumpcirclesPlay.Inner_u var3) {
      boolean var4 = false;
      return var3 == this.k || var3 == this.L || !this.o.isEmpty() && var3 == this.o.getFirst();
   }

   private float Y(GfxAlphaDepth var1, long var2, List var4) {
      long var5 = var2 ^ 130148791944349L;
      long var7 = var2 ^ 65954407673874L;
      float var10 = 0.0F;
      boolean var9 = false;
      Iterator var11 = var4.iterator();

      float var10000;
      while (true) {
         if (var11.hasNext()) {
            JumpcirclesPlay.Inner_u var12 = (JumpcirclesPlay.Inner_u)var11.next();
            var10000 = var10;
            if (var9) {
               break;
            }

            float var10001 = this.X(var1, var12, var5);
            short var10002 = ((this.i(var7, var12)) ? (short)1 : (short)0);
            if (!var9) {
               if (var10002 != 0) {
                  var10002 = 22932;
                  long var10003 = 9202874569942887880L ^ var2;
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

   private float X(GfxAlphaDepth var1, JumpcirclesPlay.Inner_u var2, long var3) {
      boolean var5 = false;
      return !var2.z.isEmpty() && (!this.O || !this.o.contains(var2)) ? 27.0F + var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var2.z, 9.0F) + 12.0F : 28.0F;
   }

   private void J(long var1, dev.purxiy.ui.canvas.UiCanvas var3, GfxAlphaDepth var4, float var5) {
      float var41 = 0.0F;
      float var47 = 0.0F;
      float var49 = 0.0F;
      long var6 = var1 ^ 16171458168855L;
      long var8 = var1 ^ 50855043038025L;
      float var11 = this.e[0] + this.e[2] / 2.0F;
      boolean var10 = false;
      float var12 = this.f - 22.0F - 34.0F - 8.0F - 24.0F + var5;
      String var13 = this.H.note();
      if (var13 != null) {
         float var36 = var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, 8.5F);
         float var37 = var36 + 40.0F;
         float var38 = var11 - var37 / 2.0F;
         this.A(var4, var8, var38, var12, var37);
         int var50 = 1937083530 - (char)-12676;
         int var52 = 1937083530 - (char)-29344;
         int var55 = (int)var1;
         var4.icon("info", var38 + 16.0F, var12 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PINK);
         var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13, var38 + 28.0F, var12 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else {
         List var40;
         label133: {
            JumpcirclesPlay var10000 = this;
            if (!var10) {
               if (this.r >= 0.0) {
                  var40 = this.D;
                  break label133;
               }

               var10000 = this;
            }

            var40 = var10000.H.timeline();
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
                  var17[var19] = 12.0F + var4.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, ((JumpcirclesSounds.v)var14.get(var19)).label(), 8.5F);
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
               JumpcirclesPlay var42 = this;
               if (!var10) {
                  if (this.W.value() <= 0.0F) {
                     var43 = this.W.snap(var39).value();
                     break label117;
                  }

                  var42 = this;
               }

               var43 = var42.W.target(var39).update(var3.dt);
            }

            float var20 = var43;
            float var21 = var11 - var20 / 2.0F;
            this.R[0] = var21;
            this.R[1] = var12;
            this.R[2] = var20;
            this.R[3] = 24.0F;
            this.A(var4, var8, var21, var12, var20);
            float var22 = var12 + 12.0F;
            double var44 = this.r;
            if (!var10) {
               var44 = this.r >= 0.0 ? S - this.r : -1.0;
            }

            double var23 = var44;
            float var25 = var11 - var18 / 2.0F;
            int var26 = 0;

            while (var26 < var15) {
               JumpcirclesSounds.v var27 = (JumpcirclesSounds.v)var14.get(var26);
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

                     if (var46 < this.h.length) {
                        var47 = (float)(S - this.h[var26]);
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
                        JumpcirclesSounds.v var32 = (JumpcirclesSounds.v)var14.get(var26 - 1);
                        float var33 = var25 - var16 + 3.0F;
                        var49 = var25;
                        if (var10) {
                           break label95;
                        }

                        float var34 = var25 - 3.0F;
                        float var10002 = var22 - 0.5F;
                        float var10003 = var34 - var33;
                        short var10005 = 7599;
                        long var10006 = 4895611656328384440L ^ var1;
                        var4.rect(var33, var10002, var10003, 1.0F, 587202559);
                        if (var23 >= (double)var32.at()) {
                           float var35 = N((float)((var23 - (double)var32.at()) / (double)Math.max(0.05F, var27.at() - var32.at())), var6);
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
                     short var56 = 7920;
                     long var57 = 5622416755837635830L ^ var1;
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

   private void A(GfxAlphaDepth var1, long var2, float var4, float var5, float var6) {
      short var10010 = 18153;
      long var10011 = 9051563754111283115L ^ var2;
      var1.shadow(var4, var5, var6, 24.0F, 12.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1342177280);
      short var10006 = 24102;
      long var10007 = 24626461397104491L ^ var2;
      var1.roundRect(var4, var5, var6, 24.0F, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-703525600));
      short var7 = 26159;
      long var10008 = 6382424608588828526L ^ var2;
      var1.roundRectOutline(var4, var5, var6, 24.0F, 12.0F, 1.0F, 452984831);
   }

   private void f(dev.purxiy.ui.canvas.UiCanvas var1, GfxAlphaDepth var2, float var3, float var4, long var5) {
      long var7;
      int var10000;
      label49: {
         var7 = var5 ^ 140575701008958L;
         boolean var9 = false;
         label39:
         if (this.C && !this.c) {
            var10000 = ((dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.settled()) ? 1 : 0);
            if (true) {
               if (var10000 == 0) {
                  break label39;
               }

               double var17;
               var10000 = (var17 = this.M - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
            }

            if (false) {
               break label49;
            }

            if (var10000 < 0 || S - this.M < 9.0) {
               var10000 = 1;
               break label49;
            }
         }

         var10000 = 0;
      }

      int var10 = var10000;
      float var11 = this.l.target(var10 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt) * 0.6F);
      if (!(var11 <= 0.01F)) {
         String var12 = a(-1156823820 + -32142, 1156823820 + (char)-21734, (int)var5);
         float var13 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, 8.5F);
         float var14 = var13 + 40.0F;
         float var15 = 22.0F - (1.0F - var11) * 6.0F;
         float var16 = Math.max(var3, (var3 + this.x - 16.0F) / 2.0F - var14 / 2.0F);
         var2.pushAlpha(var11 / Math.max(var4, 0.01F) * var4);
         this.A(var2, var7, var16, var15, var14);
         var2.icon("mouse", var16 + 16.0F, var15 + 12.0F, 11.0F, dev.purxiy.ui.theme.ThemePalette.PURPLE);
         var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var12, var16 + 28.0F, var15 + 12.0F, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var2.popAlpha();
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 43325593023976L;
      long var6 = var4 ^ 47943694116679L;
      if (!this.C) {
         return false;
      } else if (this.e[2] > 0.0F && e(this.e, var6, var1, var2)) {
         if (var3 == 0) {
            for (JumpcirclesPlay.Inner_u var9 : this.U()) {
               if (e(var9.T, var6, var1, var2) && (var9 != this.L || dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.moved())) {
                  var9.g.snap(1.0F).target(0.0F);
                  var9.h.run();
                  return true;
               }
            }
         }

         return true;
      } else if (var3 > 1) {
         return false;
      } else {
         long var8 = System.currentTimeMillis();
         if (var3 == 0 && var8 - this.V < 320L) {
            this.V = 0L;
            if (dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.moved()) {
               dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.resetView();
               dev.purxiy.loader.fabric.FabricListener_W.play("TAB", 1.1F);
            }

            return true;
         } else {
            this.V = var8;
            this.U = true;
            this.X = var1;
            this.K = var2;
            return true;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      if (this.U) {
         float var3 = var1 - this.X;
         float var4 = var2 - this.K;
         this.X = var1;
         this.K = var2;
         if (var3 != 0.0F || var4 != 0.0F) {
            dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.drag(var3, var4);
            this.c = true;
            this.V = 0L;
         }
      }
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      this.U = false;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (this.C && var3 != 0.0) {
         dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.zoom(var3);
         this.c = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      long var2 = 38646194498529L;
      long var4 = var2 ^ 100117878788226L;
      if (!this.C) {
         return false;
      } else {
         switch (var1) {
            case 32:
               this.k.g.snap(1.0F).target(0.0F);
               this.Y(var4);
               return true;
            case 76:
               this.E.h.run();
               return true;
            default:
               return false;
         }
      }
   }

   @Nullable
   static JumpcirclesPlay current() {
      return B;
   }

   String describe() {
      long var1 = 72893424959369L;
      Locale var10000 = Locale.ROOT;
      Object[] var3 = new Object[]{this.d.id(), this.C, this.v, null, null, null, null};
      String var10005;
      if (this.r >= 0.0) {
         var10005 = String.format(Locale.ROOT, "%.2f", S - this.r);
      } else {
         int var4 = -759943860 + -((char)-5935);
         int var5 = 760074930 - (char)-6115;
         int var6 = (int)var1;
         var10005 = "no";
      }

      var3[3] = var10005;
      var3[4] = this.F;
      var3[5] = S;
      var3[6] = dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.describe();
      return String.format(var10000, "%s open %s lent %s playing %s loop %s clock %.2f, camera: %s", var3);
   }

   private static boolean e(float[] var0, long var1, float var3, float var4) {
      boolean var5 = false;
      float var10000 = var0[2];
      float var10001 = 0.0F;
      boolean var10002 = false;
      if (var1 > 1L) {
         if (true) {
            if (!(var10000 > 0.0F)) {
               return false;
            }

            var10000 = var3;
            var10001 = var0[0];
         }

         var10002 = false;
      }

      if (!var10002) {
         if (!(var10000 >= var10001)) {
            return false;
         }

         var10000 = var3;
         if (var1 <= 0L) {
            return var3 >= var0[0] && var4 <= var0[1] + var0[3];
         }

         if (false) {
            return var3 >= var0[1] && var4 <= var0[1] + var0[3];
         }

         var10001 = var0[0] + var0[2];
      }

      return !(var10000 <= var10001) ? false : var4 >= var0[1] && var4 <= var0[1] + var0[3];
   }

   private static float N(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static void closeOwned() {
      long var0 = 85497403945394L;
      long var2 = var0 ^ 68527962263604L;
      if (B != null) {
         B.i(var2, true);
      }

      dev.purxiy.features.jumpcircles.JumpcirclesHelper_M.reset();
      q.clear();
      y.clear();
   }
   static {
      String[] var15 = new String[27];
      int var13 = 0;
      String var12 = "~ñÖ\"Ôj\u0003\u0095ÀB\u0002\u0099L-ÑÆ\næ Z\u0005¦\u0090-ä\u008fØê#f !í\u001c,S\u0004/·ò$ã±%u\u001cvp\u0014]V_\u0013Z¿¹6·\u0089\u0004Å\u0018Ë/\u0004\t\boy<\u0091Çÿ>#·$\u0004É»,\u008eS\u000eÌ\u0089*Òl \u0095\u0010áJ°â\u0002¢\f>\u009c8\u0095b@\f\u0094LXIüûm\u009bâÍg£äå\u009d\u0095e\u0012\u0089º,ñ±Ý\u0003»x\u0087\n\u0011¤\u0006ÃÆÇ_IË=\fõ@a\u009d<\u009d\u0081³±º_ì\t´áci\u0007P*³t\b5Ö¶\u000f>°f¡\u0004¥úr\u0019\u0004/<+Ô\u0004ìrsN\u0004:)\u0010\t\nöcú;YØ¬ªµA\u0005íî»o]\nÙ\u0014Î×²\u0087\u009cIª¥\fªÈ\u008a\u008cA¿.÷D2áý\u0004\u0086A\u000f\u0011\u0004áÒÒZ\u0005°3Ï#Ï\u0005óÐp(\u00ad\u0007ÕBé¶\u0015\u009cÁ";
      int var14 = "~ñÖ\"Ôj\u0003\u0095ÀB\u0002\u0099L-ÑÆ\næ Z\u0005¦\u0090-ä\u008fØê#f !í\u001c,S\u0004/·ò$ã±%u\u001cvp\u0014]V_\u0013Z¿¹6·\u0089\u0004Å\u0018Ë/\u0004\t\boy<\u0091Çÿ>#·$\u0004É»,\u008eS\u000eÌ\u0089*Òl \u0095\u0010áJ°â\u0002¢\f>\u009c8\u0095b@\f\u0094LXIüûm\u009bâÍg£äå\u009d\u0095e\u0012\u0089º,ñ±Ý\u0003»x\u0087\n\u0011¤\u0006ÃÆÇ_IË=\fõ@a\u009d<\u009d\u0081³±º_ì\t´áci\u0007P*³t\b5Ö¶\u000f>°f¡\u0004¥úr\u0019\u0004/<+Ô\u0004ìrsN\u0004:)\u0010\t\nöcú;YØ¬ªµA\u0005íî»o]\nÙ\u0014Î×²\u0087\u009cIª¥\fªÈ\u008a\u008cA¿.÷D2áý\u0004\u0086A\u000f\u0011\u0004áÒÒZ\u0005°3Ï#Ï\u0005óÐp(\u00ad\u0007ÕBé¶\u0015\u009cÁ"
         .length();
      char var11 = 6;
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
                     case 0 -> 25;
                     case 1 -> 68;
                     case 2 -> 79;
                     case 3 -> 60;
                     case 4 -> 97;
                     case 5 -> 16;
                     default -> 124;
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
                     g = var15;
                     j = new String[27];
                     long var2 = 115408426256259L;
                     long[] var8 = new long[18];
                     int var5 = 0;
                     String var6 = "$$[\u0087,\u008bã%3\u0082-I\u008b#1qÀÇ\u008dU·\nÆ'K·«°|E\u0083zÃ\u008c\u0099v0\u0096ç\u008bË\u0093Z\räÃÙF\u0004$\u0001Ó\u000fC\u000f\u001dö£`Aüz\u008e\\Q\u008a»Ð)´^\u0083ñÑ-\t¥2ò¾\u009e\u001fî\u0092\u0017wÚ\u001d¼:G\\!Ýb_~\býãÐh\u0016\u009a\u0087vê\u0097\u001b\u0000Q\u008a`-|-ý\u0001\tëgô\u0085-Û«I ";
                     int var7 = "$$[\u0087,\u008bã%3\u0082-I\u008b#1qÀÇ\u008dU·\nÆ'K·«°|E\u0083zÃ\u008c\u0099v0\u0096ç\u008bË\u0093Z\räÃÙF\u0004$\u0001Ó\u000fC\u000f\u001dö£`Aüz\u008e\\Q\u008a»Ð)´^\u0083ñÑ-\t¥2ò¾\u009e\u001fî\u0092\u0017wÚ\u001d¼:G\\!Ýb_~\býãÐh\u0016\u009a\u0087vê\u0097\u001b\u0000Q\u008a`-|-ý\u0001\tëgô\u0085-Û«I "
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
                                    z = new Integer[18];
                                    long var44 = 115408426256067L ^ var2;
                                    byte var33 = -1;
                                    long var0 = var44;
                                    p = var0;
                                    q = new IdentityHashMap<>();
                                    y = new ArrayList<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var30] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "O?ÈWÊ|2?\u001f\u0005ÁOõ'\nf";
                                 var7 = "O?ÈWÊ|2?\u001f\u0005ÁOõ'\nf".length();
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

                  var12 = "Ø\u0000;\u0018ð)@:a\u0086Ã5\u0010½Ã\u0092_h\u008a8fJ%lüº\u008bÏù62\u0005\u0089|\u0001Ä\u00055\u0081e}\u0004ÿ\u0011|4ç\u0082¨*¾bÚ${\u009f¸\u0092\u009f\u0080ù¨@|\u00889Uîr!<";
                  var14 = "Ø\u0000;\u0018ð)@:a\u0086Ã5\u0010½Ã\u0092_h\u008a8fJ%lüº\u008bÏù62\u0005\u0089|\u0001Ä\u00055\u0081e}\u0004ÿ\u0011|4ç\u0082¨*¾bÚ${\u009f¸\u0092\u009f\u0080ù¨@|\u00889Uîr!<"
                     .length();
                  var11 = 6;
                  var19 = -1;
            }

            var10000 = var12.substring(++var19, var19 + var11);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 15344) & 65535;
      if (j[var3] == null) {
         char[] var4 = g[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 72;
            case 1 -> 134;
            case 2 -> 237;
            case 3 -> 204;
            case 4 -> 224;
            case 5 -> 106;
            case 6 -> 37;
            case 7 -> 152;
            case 8 -> 75;
            case 9 -> 66;
            case 10 -> 214;
            case 11 -> 253;
            case 12 -> 251;
            case 13 -> 191;
            case 14 -> 222;
            case 15 -> 60;
            case 16 -> 88;
            case 17 -> 211;
            case 18 -> 115;
            case 19 -> 240;
            case 20 -> 44;
            case 21 -> 40;
            case 22 -> 254;
            case 23 -> 155;
            case 24 -> 126;
            case 25 -> 195;
            case 26 -> 131;
            case 27 -> 105;
            case 28 -> 70;
            case 29 -> 231;
            case 30 -> 141;
            case 31 -> 26;
            case 32 -> 228;
            case 33 -> 95;
            case 34 -> 78;
            case 35 -> 67;
            case 36 -> 1;
            case 37 -> 159;
            case 38 -> 215;
            case 39 -> 12;
            case 40 -> 42;
            case 41 -> 205;
            case 42 -> 73;
            case 43 -> 64;
            case 44 -> 216;
            case 45 -> 133;
            case 46 -> 113;
            case 47 -> 161;
            case 48 -> 109;
            case 49 -> 63;
            case 50 -> 56;
            case 51 -> 103;
            case 52 -> 162;
            case 53 -> 137;
            case 54 -> 235;
            case 55 -> 177;
            case 56 -> 217;
            case 57 -> 28;
            case 58 -> 55;
            case 59 -> 87;
            case 60 -> 90;
            case 61 -> 114;
            case 62 -> 18;
            case 63 -> 84;
            case 64 -> 110;
            case 65 -> 183;
            case 66 -> 71;
            case 67 -> 74;
            case 68 -> 39;
            case 69 -> 111;
            case 70 -> 200;
            case 71 -> 149;
            case 72 -> 225;
            case 73 -> 145;
            case 74 -> 164;
            case 75 -> 9;
            case 76 -> 208;
            case 77 -> 24;
            case 78 -> 179;
            case 79 -> 250;
            case 80 -> 151;
            case 81 -> 156;
            case 82 -> 6;
            case 83 -> 132;
            case 84 -> 187;
            case 85 -> 203;
            case 86 -> 100;
            case 87 -> 92;
            case 88 -> 210;
            case 89 -> 32;
            case 90 -> 163;
            case 91 -> 174;
            case 92 -> 48;
            case 93 -> 242;
            case 94 -> 206;
            case 95 -> 180;
            case 96 -> 59;
            case 97 -> 50;
            case 98 -> 91;
            case 99 -> 199;
            case 100 -> 173;
            case 101 -> 150;
            case 102 -> 239;
            case 103 -> 144;
            case 104 -> 43;
            case 105 -> 108;
            case 106 -> 218;
            case 107 -> 76;
            case 108 -> 0;
            case 109 -> 54;
            case 110 -> 175;
            case 111 -> 229;
            case 112 -> 99;
            case 113 -> 241;
            case 114 -> 190;
            case 115 -> 89;
            case 116 -> 19;
            case 117 -> 51;
            case 118 -> 102;
            case 119 -> 30;
            case 120 -> 154;
            case 121 -> 85;
            case 122 -> 184;
            case 123 -> 3;
            case 124 -> 58;
            case 125 -> 252;
            case 126 -> 82;
            case 127 -> 29;
            case 128 -> 46;
            case 129 -> 52;
            case 130 -> 176;
            case 131 -> 201;
            case 132 -> 120;
            case 133 -> 193;
            case 134 -> 97;
            case 135 -> 129;
            case 136 -> 202;
            case 137 -> 119;
            case 138 -> 143;
            case 139 -> 81;
            case 140 -> 238;
            case 141 -> 169;
            case 142 -> 86;
            case 143 -> 69;
            case 144 -> 15;
            case 145 -> 11;
            case 146 -> 68;
            case 147 -> 196;
            case 148 -> 245;
            case 149 -> 14;
            case 150 -> 62;
            case 151 -> 116;
            case 152 -> 213;
            case 153 -> 101;
            case 154 -> 247;
            case 155 -> 121;
            case 156 -> 16;
            case 157 -> 171;
            case 158 -> 53;
            case 159 -> 160;
            case 160 -> 112;
            case 161 -> 41;
            case 162 -> 22;
            case 163 -> 36;
            case 164 -> 158;
            case 165 -> 125;
            case 166 -> 227;
            case 167 -> 182;
            case 168 -> 17;
            case 169 -> 135;
            case 170 -> 249;
            case 171 -> 65;
            case 172 -> 230;
            case 173 -> 189;
            case 174 -> 220;
            case 175 -> 47;
            case 176 -> 136;
            case 177 -> 148;
            case 178 -> 185;
            case 179 -> 23;
            case 180 -> 25;
            case 181 -> 10;
            case 182 -> 96;
            case 183 -> 147;
            case 184 -> 167;
            case 185 -> 172;
            case 186 -> 178;
            case 187 -> 166;
            case 188 -> 194;
            case 189 -> 197;
            case 190 -> 198;
            case 191 -> 98;
            case 192 -> 20;
            case 193 -> 139;
            case 194 -> 4;
            case 195 -> 8;
            case 196 -> 34;
            case 197 -> 79;
            case 198 -> 130;
            case 199 -> 142;
            case 200 -> 107;
            case 201 -> 226;
            case 202 -> 83;
            case 203 -> 255;
            case 204 -> 77;
            case 205 -> 234;
            case 206 -> 117;
            case 207 -> 138;
            case 208 -> 233;
            case 209 -> 157;
            case 210 -> 128;
            case 211 -> 192;
            case 212 -> 122;
            case 213 -> 146;
            case 214 -> 94;
            case 215 -> 165;
            case 216 -> 124;
            case 217 -> 80;
            case 218 -> 7;
            case 219 -> 140;
            case 220 -> 93;
            case 221 -> 31;
            case 222 -> 57;
            case 223 -> 232;
            case 224 -> 49;
            case 225 -> 186;
            case 226 -> 123;
            case 227 -> 181;
            case 228 -> 221;
            case 229 -> 170;
            case 230 -> 209;
            case 231 -> 35;
            case 232 -> 13;
            case 233 -> 243;
            case 234 -> 236;
            case 235 -> 244;
            case 236 -> 61;
            case 237 -> 2;
            case 238 -> 246;
            case 239 -> 27;
            case 240 -> 212;
            case 241 -> 45;
            case 242 -> 38;
            case 243 -> 127;
            case 244 -> 33;
            case 245 -> 248;
            case 246 -> 168;
            case 247 -> 188;
            case 248 -> 207;
            case 249 -> 223;
            case 250 -> 153;
            case 251 -> 5;
            case 252 -> 21;
            case 253 -> 118;
            case 254 -> 219;
            default -> 104;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6140;
      if (z[var3] == null) {
         z[var3] = (int)(m[var3] ^ var1);
      }

      return z[var3];
   }

   private static record Inner_n(double m, Consumer<class_746> h) {
      public double at() {
         return this.m;
      }

      public Consumer<class_746> action() {
         return this.h;
      }
   }

   private static final class Inner_u {
      final String z;
      final String E;
      final Runnable h;
      final float[] T = new float[4];
      final dev.purxiy.core.asset.AssetHelper_O t = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      final dev.purxiy.core.asset.AssetHelper_O g = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);

      Inner_u(String var1, String var2, Runnable var3) {
         this.z = var1;
         this.E = var2;
         this.h = var3;
      }
   }
}
