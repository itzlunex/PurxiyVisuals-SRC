package dev.purxiy.features.home;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_YF;
import dev.purxiy.gfx.GfxPurxiyHUD;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_1041;
import net.minecraft.class_1059;
import net.minecraft.class_10725;
import net.minecraft.class_1109;
import net.minecraft.class_156;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_437;
import net.minecraft.class_442;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import javax.annotation.Nullable;

public final class HomeSounds {
   private static HomeSounds e;
   private static long c;
   private static final float T = 64.0F;
   private final HomePass N = new HomePass();
   private final HomeISO885913 H = new HomeISO885913();
   private final HomeBirch R = new HomeBirch();
   private final HomeISO885912 I = new HomeISO885912();
   private final HomePass.Inner_i o = new HomePass.Inner_i();
   private final HomeSounds.Inner_g y = new HomeSounds.Inner_g();
   @Nullable
   private HomeISO88591 K;
   @Nullable
   private HomeISO885915 B;
   @Nullable
   private dev.purxiy.features.home.HomeBirch2 S;
   @Nullable
   private dev.purxiy.features.home.HomeBirch2 A;
   @Nullable
   private HomeDirt i;
   @Nullable
   private CompletableFuture<HomeSounds.Inner_f> h;
   @Nullable
   private CompletableFuture<HomeSounds.Inner_k> r;
   private long Z;
   private String U;
   private boolean a;
   private String W;
   private double d;
   private double s;
   private double O;
   private double l;
   private boolean X;
   private boolean g;
   private long k;
   private int F;
   private long v;
   private boolean P;
   private float E;
   private float w;
   private final dev.purxiy.core.asset.AssetHelper_O M;
   private final dev.purxiy.core.asset.AssetHelper_O n;
   private final dev.purxiy.core.asset.AssetHelper_O t;
   private final dev.purxiy.core.asset.AssetHelper_O D;
   private final dev.purxiy.core.asset.AssetHelper_O Q;
   private final dev.purxiy.core.asset.AssetHelper_O u;
   private final List<dev.purxiy.features.home.HomeBirch2.v> G;
   private final List<dev.purxiy.features.home.HomeBirch2.v> V;
   private int f;
   private int b;
   private double j;
   private final ExecutorService Y;
   static HomeModule z;
   private static ModuleContext J;
   private static int q;
   private static int C;
   private static String[] m;
   private static String[] p;
   private static long[] x;
   private static Integer[] L;
   private static long[] ab;
   private static Long[] bb;

   private HomeSounds(long var1) {
      this.Z = b(18679, 6363001112384867623L ^ var1);
      this.U = "Mixed";
      this.W = "";
      this.s = -1000000.0;
      this.O = -1000000.0;
      this.l = -1.0;
      this.g = true;
      this.k = b(12404, 8260301521496077735L ^ var1);
      this.M = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.n = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.t = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.D = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.Q = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      this.u = dev.purxiy.core.asset.AssetHelper_O.smooth(0.22F);
      this.G = new ArrayList<>();
      this.V = new ArrayList<>();
      this.j = -1.0;
      this.Y = dev.purxiy.loader.fabric.bridge.RenderBridge.visualExecutor("Purxiy menu world");
   }

   public static HomeSounds get() {
      return e;
   }

   public boolean drawBackground(class_437 var1) {
      long var2 = 6302115746173L;
      long var4 = var2 ^ 125258498708965L;
      long var6 = var2 ^ 29988929652436L;
      class_310 var8 = class_310.method_1551();
      if (!this.a && z.worldEnabled() && var8.field_1687 == null) {
         GfxPurxiyHUD var9 = dev.purxiy.gfx.GfxPurxiyHUD.get();
         if (this.k == var9.frame()) {
            return true;
         } else {
            try {
               float var10 = this.P ? 0.0F : Math.min(var9.delta(), 0.05F);
               this.k = var9.frame();
               this.v = System.nanoTime();
               this.d += (double)var10;
               this.A(var4);
               if (this.l < 0.0 && !this.X && !dev.purxiy.features.home.HomeDrippyloadingscreen.holdsIntro()) {
                  this.beginIntro();
               }

               this.X(var1, var10, var6, var8);
               this.N.render(this.o);
               this.F++;
               MixinListener_YF.draw(var1, this.y);
               return true;
            } catch (Throwable var12) {
               metric("draw_failures");
               String var11 = var12.toString();
               if (!var11.equals(this.W)) {
                  this.W = var11;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy main menu world failed to draw; Minecraft's panorama takes over", var12);
               }

               this.a = true;
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public boolean readyForIntro() {
      if (this.a) {
         return true;
      } else if (this.B != null && this.S != null && this.i != null && this.h == null && this.r == null) {
         try {
            if (this.i.d != dev.purxiy.features.home.HomeDirt.key(class_310.method_1551().method_72703().method_73025(class_10725.field_56382))) {
               return false;
            }
         } catch (RuntimeException var2) {
            return false;
         }

         return this.N.x.F > 0 && this.F > 2 && dev.purxiy.gfx.GfxPurxiyHUD.get().frame() - this.k <= 2L;
      } else {
         return false;
      }
   }

   public boolean drawnThisFrame() {
      return this.k == dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
   }

   public boolean drawnLately() {
      return dev.purxiy.gfx.GfxPurxiyHUD.get().frame() - this.k <= 3L;
   }

   public void tick() {
      if (this.v != 0L && System.nanoTime() - this.v > 8000000000L) {
         this.N.releaseTarget();
         this.v = 0L;
      }
   }

   private void X(class_437 var1, float var2, long var3, class_310 var5) {
      long var6;
      long var8;
      long var10;
      boolean var12;
      HomeISO885913.z var14;
      HomePass.Inner_i var15;
      boolean var16;
      boolean var10000;
      var6 = var3 ^ 124812167080040L;
      var8 = var3 ^ 52856751373280L;
      var10 = var3 ^ 127308011979085L;
      HomeModule var13 = z;
      var14 = this.H.update(var13.M.get(), this.d, 2.2);
      var15 = this.o;
      var15.v = var14;
      var15.X = this.i;
      var15.k = (float)(this.d % 3600.0);
      var16 = dev.purxiy.core.asset.AssetMode.reduced();
      var12 = false;
      var15.F = var16 ? 0.25F : 1.0F;
      var10000 = var1 instanceof class_442;
      label87:
      if (!var12) {
         if (!var10000) {
            String var21 = var1.getClass().getName();
            var10000 = var21.startsWith("dev.purxiy.");
            if (var12) {
               break label87;
            }

            if (!var10000) {
               var10000 = false;
               break label87;
            }
         }

         var10000 = true;
      }

      boolean var17 = var10000;
      float var24 = var2;
      if (!var12) {
         var24 = var2 == 0.0F ? dev.purxiy.gfx.GfxPurxiyHUD.get().delta() : var2;
      }

      float var18 = dev.purxiy.core.asset.AssetMode.MENU.dt(var24);
      HomePass.Inner_i var22 = var15;
      dev.purxiy.core.asset.AssetHelper_O var25 = this.D.target(var17 ? 0.0F : 1.0F);
      float var27 = var18;
      if (!var12) {
         var15.m = var25.update(var18);
         var22 = var15;
         var25 = this.Q;
         var27 = var17 ? 0.0F : 0.5F;
      }

      dev.purxiy.core.asset.AssetHelper_O var26 = var25.target(var27);
      var27 = var18;
      if (!var12) {
         var22.D = var26.update(var18);
         var22 = var15;
         var26 = this.u;
         var27 = var17 ? 0.2F : 0.36F;
      }

      var22.M = var26.target(var27).update(var18);
      var15.q = 1.0F - 0.12F * var15.D;
      this.B(var2, var6, var5, var15);
      this.m(var15, var8);
      this.Q(var10, var15);
      dev.purxiy.features.home.HomeBirch2 var19 = this.S;
      float var20 = var19 == null ? 0.0F : (float)Math.min(1.0, (this.d - this.s) / Math.max(0.1, (double)var19.j + 0.3));
      HomeSounds var23 = this;
      if (!var12) {
         if (this.B == null) {
            return;
         }

         var23 = this;
      }

      if (!var12) {
         if (var23.i == null) {
            return;
         }

         var23 = this;
      }

      var23.R.update(var2, this.B, var19, var20, var14.d, var16 ? 0.4F : 1.0F);
      if (!var12) {
         if (this.K == null) {
            short var29 = 27694;
            long var10004 = 1687359440422344790L ^ var3;
            this.K = new HomeISO88591(800);
         }

         this.K.reset();
         this.R.write(this.K, this.i, var15.k);
      }

      this.N.D.upload(this.K.data(), this.K.quads(), null);
   }

   private void B(float var1, long var2, class_310 var4, HomePass.Inner_i var5) {
      int var39 = 0;
      int var40 = 0;
      boolean var6;
      HomeModule var7;
      HomeISO885915 var8;
      boolean var9;
      float var29;
      label132: {
         label131: {
            var7 = z;
            var6 = false;
            var8 = this.B;
            var9 = dev.purxiy.core.asset.AssetMode.reduced();
            boolean var10000 = var7.q.is("Orbit");
            if (!var6) {
               if (!var10000) {
                  break label131;
               }

               var10000 = var9;
            }

            if (!var10000) {
               var29 = (float)(1.7 * (Double)var4.field_1690.method_45581().method_41753());
               break label132;
            }
         }

         var29 = 0.0F;
      }

      float var11;
      float var12;
      label123: {
         float var10 = var29;
         this.E = this.E + var1 * this.M.target(var10).update(var1);
         var11 = this.w + this.E;
         var12 = 9.0F;
         HomeISO885915 var30 = var8;
         if (!var6) {
            if (var8 == null) {
               var29 = 0.5F;
               break label123;
            }

            var30 = var8;
         }

         var29 = var30.x;
      }

      float var13;
      label117: {
         var13 = var29;
         HomeISO885915 var32 = var8;
         if (!var6) {
            if (var8 == null) {
               var29 = 70.0F;
               break label117;
            }

            var32 = var8;
         }

         var29 = var32.y;
      }

      float var14;
      label111: {
         var14 = var29;
         HomeISO885915 var34 = var8;
         if (!var6) {
            if (var8 == null) {
               var29 = 0.5F;
               break label111;
            }

            var34 = var8;
         }

         var29 = var34.E;
      }

      float var15;
      label105: {
         var15 = var29;
         int var41 = 482468670 - (char)-2294;
         int var43 = -482337600 + -((char)-18610);
         int var45 = (int)var2;
         boolean var36 = var7.q.is("Drift");
         if (!var6) {
            if (!var36) {
               break label105;
            }

            var36 = var9;
         }

         if (!var36) {
            var11 += (float)Math.sin(this.d * 0.045) * 24.0F;
            var12 += (float)Math.sin(this.d * 0.07) * 1.6F;
            var14 += (float)Math.sin(this.d * 0.33) * 0.18F;
         }
      }

      class_1041 var16 = var4.method_22683();
      float var17 = (float)(var4.field_1729.method_1603() / (double)Math.max(1, var16.method_4480())) - 0.5F;
      float var18 = (float)(var4.field_1729.method_1604() / (double)Math.max(1, var16.method_4507())) - 0.5F;
      float var19 = dev.purxiy.core.asset.AssetMode.HOVER.dt(var1) * 0.35F;
      var29 = var11;
      dev.purxiy.core.asset.AssetHelper_O var42 = this.n.target(var9 ? 0.0F : var17);
      float var44 = var19;
      if (!var6) {
         var11 += var42.update(var19) * 3.2F;
         var29 = var12;
         var42 = this.t;
         var44 = var9 ? 0.0F : var18;
      }

      label98: {
         label135: {
            var12 = var29 + var42.target(var44).update(var19) * 2.0F;
            HomeSounds var38 = this;
            if (!var6) {
               if (!(this.l < 0.0)) {
                  break label135;
               }

               var38 = this;
            }

            var39 = ((var38.X) ? 1 : 0);
            if (!var6) {
               if (var38.X) {
                  break label135;
               }

               var39 = ((dev.purxiy.features.home.HomeDrippyloadingscreen.holdsIntro()) ? 1 : 0);
            }

            if (var6) {
               break label98;
            }

            if (var39 != 0) {
               var39 = 1;
               break label98;
            }
         }

         var39 = 0;
      }

      label136: {
         byte var20 = (byte)(var39);
         double var46;
         var40 = (((var46 = this.l - 0.0) == 0.0 ? 0 : (var46 < 0.0 ? -1 : 1)));
         label81:
         if (!var6) {
            if (var40 < 0) {
               var40 = ((var20));
               if (var6) {
                  break label81;
               }

               if (var20 == 0) {
                  break label136;
               }
            }

            var40 = ((var20));
         }

         float var21 = var40 != 0 ? 0.0F : (float)Math.min(1.0, (this.d - this.l) / 2.7);
         float var22 = 1.0F - (float)Math.pow((double)(1.0F - var21), 3.0);
         var22 = var22 * var22 * (3.0F - 2.0F * var22);
         var12 = dev.purxiy.features.home.HomeISO885913.lerp(-20.0F, var12, var22);
         if (!var6) {
            var14 += (1.0F - var22) * 2.5F;
            var11 -= (1.0F - var22) * 16.0F;
            if (!(var21 >= 1.0F)) {
               break label136;
            }

            this.l = -1.0;
         }

         this.X = true;
      }

      class_276 var26 = var4.method_1522();
      float var28 = (float)Math.max(1, var26.field_1482) / (float)Math.max(1, var26.field_1481);
      Matrix4f var23 = new Matrix4f()
         .rotateX((float)Math.toRadians((double)var12))
         .rotateY((float)Math.toRadians((double)var11))
         .translate(-var13, -var14, -var15);
      Matrix4f var24 = new Matrix4f().perspective((float)Math.toRadians(64.0), var28, 0.05F, 420.0F);
      var5.s.set(var24).mul(var23);
      var5.s.invert(var5.Y);
      var5.V.set(var24);
      var5.A = -var23.m02();
      var5.Z = -var23.m12();
      var5.B = -var23.m22();
      var5.z = var13;
      var5.S = var14;
      var5.I = var15;
      var5.U = var23.m00();
      var5.l = var23.m10();
      var5.G = var23.m20();
      var5.T = var23.m01();
      var5.o = var23.m11();
      var5.d = var23.m21();
   }
   private void m(HomePass.Inner_i var1, long var2) {
      byte var17 = 0;
      long var4;
      byte var6;
      dev.purxiy.features.home.HomeBirch2 var7;
      label305: {
         label304: {
            byte var10000;
            label303: {
               label308: {
                  var4 = var2 ^ 46305248998950L;
                  var7 = this.S;
                  var6 = 0;
                  var1.L = (float)Math.min(1000000.0, this.d - this.s);
                  dev.purxiy.features.home.HomeBirch2 var8 = this.A;
                  if (var6 == 0) {
                     if (var8 == null) {
                        break label304;
                     }

                     var1.i = (float)(this.d - this.O);
                     var10000 = var6;
                     if (var2 <= 1L) {
                        break label303;
                     }

                     if (var6 != 0) {
                        break label308;
                     }

                     var1.u = var8.j;
                  }

                  if (!(var1.i > var8.j * 0.3F + 0.4F)) {
                     break label305;
                  }

                  this.A = null;
                  this.N.U.clear();
               }

               var10000 = var6;
            }

            if (var10000 == 0) {
               break label305;
            }
         }

         var1.i = 1000000.0F;
      }

      if (var7 != null) {
         double var9 = this.d - this.s;

         while (true) {
            Object var18;
            if (this.f < this.G.size()) {
               if (var6 == 0) {
                  if (var2 >= 1L) {
                     if (var6 == 0) {
                        label310: {
                           var18 = this.G.get(this.f);
                           if (var2 > 1L) {
                              if (!((double)((dev.purxiy.features.home.HomeBirch2.v)var18).H <= var9)) {
                                 break label310;
                              }

                              var18 = this.G.get(this.f++);
                           }

                           label75: {
                              label74: {
                                 dev.purxiy.features.home.HomeBirch2.v var11;
                                 label311: {
                                    var11 = (dev.purxiy.features.home.HomeBirch2.v)var18;
                                    var17 = var6;
                                    if (var2 > 0L) {
                                       if (var6 != 0) {
                                          break label311;
                                       }

                                       double var42;
                                       var17 = (byte)((var42 = var9 - (double)var11.H - 0.5) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1));
                                    }

                                    if (var2 <= 0L) {
                                       break label75;
                                    }

                                    if (var17 >= 0) {
                                       break label74;
                                    }

                                    float var10001 = (float)var11.C + 0.5F;
                                    float var10002 = (float)var11.d + 0.15F;
                                    float var10003 = (float)var11.w + 0.5F;
                                    short var10004 = 24873;
                                    long var10005 = 2723907819549339316L ^ var2;
                                    this.R.boneMeal(var10001, var10002, var10003, 9, 0.9F);
                                 }

                                 float var20 = (float)var11.C + 0.5F;
                                 float var23 = (float)var11.d;
                                 float var26 = (float)var11.w + 0.5F;
                                 short var10009 = 15847;
                                 long var10010 = 8101383488900952702L ^ var2;
                                 int var10008 = var11.C * 7;
                                 short var37 = 26693;
                                 long var10011 = 7215768319908620255L ^ var2;
                                 var10008 += var11.w * 13;
                                 var10009 = 22082;
                                 var10010 = 3421826167543601625L ^ var2;
                                 this.L(class_3417.field_33433, var20, var4, var23, var26, 0.32F, 0.9F + (float)(var10008 & 7) * 0.04F);
                              }

                              var17 = var6;
                           }

                           if (var17 == 0) {
                              continue;
                           }
                        }

                        if (var2 > 1L) {
                           if (this.b < this.V.size()) {
                              var18 = this.V;
                              if (var2 >= 1L) {
                                 if (var6 == 0) {
                                    if ((double)this.V.get(this.b).T <= var9) {
                                       var18 = this.V.get(this.b++);
                                    } else {
                                       if (var2 > 0L) {
                                          return;
                                       }

                                       var18 = this.V.get(this.b++);
                                    }
                                 } else {
                                    var18 = this.V.get(this.b++);
                                 }
                              }
                           } else {
                              if (var2 > 0L) {
                                 return;
                              }

                              var18 = this.V.get(this.b++);
                           }
                        } else {
                           if (var2 > 0L) {
                              return;
                           }

                           var18 = this.V.get(this.b++);
                        }
                     } else if ((double)this.G.get(this.f).T <= var9) {
                        var18 = this.V.get(this.b++);
                     } else {
                        if (var2 > 0L) {
                           return;
                        }

                        var18 = this.V.get(this.b++);
                     }
                  } else if ((double)((dev.purxiy.features.home.HomeBirch2.v)(Object)this.G).T <= var9) {
                     var18 = this.V.get(this.b++);
                  } else {
                     if (var2 > 0L) {
                        return;
                     }

                     var18 = this.V.get(this.b++);
                  }
               } else if (this.b < this.V.size()) {
                  var18 = this.V;
                  if (var2 >= 1L) {
                     if (var6 == 0) {
                        if ((double)this.V.get(this.b).T <= var9) {
                           var18 = this.V.get(this.b++);
                        } else {
                           if (var2 > 0L) {
                              return;
                           }

                           var18 = this.V.get(this.b++);
                        }
                     } else {
                        var18 = this.V.get(this.b++);
                     }
                  }
               } else {
                  if (var2 > 0L) {
                     return;
                  }

                  var18 = this.V.get(this.b++);
               }
            } else if (var2 > 1L) {
               if (this.b < this.V.size()) {
                  var18 = this.V;
                  if (var2 >= 1L) {
                     if (var6 == 0) {
                        if ((double)this.V.get(this.b).T <= var9) {
                           var18 = this.V.get(this.b++);
                        } else {
                           if (var2 > 0L) {
                              return;
                           }

                           var18 = this.V.get(this.b++);
                        }
                     } else {
                        var18 = this.V.get(this.b++);
                     }
                  }
               } else {
                  if (var2 > 0L) {
                     return;
                  }

                  var18 = this.V.get(this.b++);
               }
            } else {
               if (var2 > 0L) {
                  return;
               }

               var18 = this.V.get(this.b++);
            }

            while (true) {
               dev.purxiy.features.home.HomeBirch2.v var13 = (dev.purxiy.features.home.HomeBirch2.v)var18;
               double var43;
               int var19 = (var43 = var9 - (double)var13.T - 0.5) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
               if (var6 == 0) {
                  if (var19 < 0) {
                     if (var6 == 0) {
                        if (var13.h > 0.0F) {
                           float var21 = var13.W - 0.5F;
                           short var24 = 3580;
                           long var27 = 4108994415032615522L ^ var2;
                           this.R.boneMeal(var13.q, var21, var13.G, 6, var13.h * 1.6F);
                           class_3414 var12 = var13.cherry() ? class_3417.field_42559 : class_3417.field_28558;
                           int var30 = var13.C * 5 + var13.w * 3;
                           short var34 = 22082;
                           long var39 = 3421826167543601625L ^ var2;
                           this.L(var12, var13.q, var4, var13.W, var13.G, 0.22F, 0.95F + (float)(var30 & 7) * 0.03F);
                        }
                     } else {
                        class_3414 var14 = var13.cherry() ? class_3417.field_42559 : class_3417.field_28558;
                        int var31 = var13.C * 5 + var13.w * 3;
                        short var35 = 22082;
                        long var40 = 3421826167543601625L ^ var2;
                        this.L(var14, var13.q, var4, var13.W, var13.G, 0.22F, 0.95F + (float)(var31 & 7) * 0.03F);
                     }
                  }
               } else if (var19 > 0) {
                  float var22 = var13.W - 0.5F;
                  short var25 = 3580;
                  long var28 = 4108994415032615522L ^ var2;
                  this.R.boneMeal(var13.q, var22, var13.G, 6, var13.h * 1.6F);
                  class_3414 var15 = var13.cherry() ? class_3417.field_42559 : class_3417.field_28558;
                  int var32 = var13.C * 5 + var13.w * 3;
                  short var36 = 22082;
                  long var41 = 3421826167543601625L ^ var2;
                  this.L(var15, var13.q, var4, var13.W, var13.G, 0.22F, 0.95F + (float)(var32 & 7) * 0.03F);
               }

               if (var6 != 0) {
                  if (var2 > 0L) {
                     return;
                  }

                  var18 = this.V.get(this.b++);
               } else if (var2 > 1L) {
                  if (this.b < this.V.size()) {
                     var18 = this.V;
                     if (var2 >= 1L) {
                        if (var6 == 0) {
                           if ((double)this.V.get(this.b).T <= var9) {
                              var18 = this.V.get(this.b++);
                           } else {
                              if (var2 > 0L) {
                                 return;
                              }

                              var18 = this.V.get(this.b++);
                           }
                        } else {
                           var18 = this.V.get(this.b++);
                        }
                     }
                  } else {
                     if (var2 > 0L) {
                        return;
                     }

                     var18 = this.V.get(this.b++);
                  }
               } else {
                  if (var2 > 0L) {
                     return;
                  }

                  var18 = this.V.get(this.b++);
               }
            }
         }
      }
   }

   private void L(class_3414 var1, float var2, long var3, float var5, float var6, float var7, float var8) {
      boolean var9 = false;
      if (dev.purxiy.loader.fabric.FabricListener_W.active() && !(this.d - this.j < 0.05)) {
         HomePass.Inner_i var10 = this.o;
         int var10000 = 0;
         float var11 = var2 - var10.z;
         float var12 = var5 - var10.S;
         float var13 = var6 - var10.I;
         float var14 = (float)Math.sqrt((double)(var11 * var11 + var12 * var12 + var13 * var13));
         float var15 = var7 * (1.0F - dev.purxiy.features.home.HomeISO885915.smooth(6.0F, 42.0F, var14));
         if (var3 > 1L) {
            if (false) {
               return;
            }

            float var16;
            var10000 = (var16 = var15 - 0.03F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
         }

         if (var10000 >= 0) {
            this.j = this.d;
            class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var1, var8, Math.min(1.0F, var15)));
         }
      }
   }

   public void beginIntro() {
      if (!this.X) {
         this.l = this.d;
         if (z.z.enabled() && !dev.purxiy.core.asset.AssetMode.reduced()) {
            this.s = this.d + 0.9;
            this.f = this.b = 0;
         }
      }
   }

   public void regrow() {
      long var1 = 97170727657632L;
      long var3 = var1 ^ 12152625936528L;
      if (this.B != null && this.i != null && this.r == null) {
         long var5 = class_156.method_648() ^ -7046029254386353131L * (long)System.identityHashCode(this);
         z.H.set(Long.toHexString(var5));
         this.p(var5, z.X.get(), true, var3);
      }
   }

   public boolean plant(double var1, double var3) {
      long var5 = 38535823094201L;
      long var7 = var5 ^ 123564066613641L;
      HomeISO885915 var9 = this.B;
      dev.purxiy.features.home.HomeBirch2 var10 = this.S;
      class_310 var11 = class_310.method_1551();
      if (var9 != null && var10 != null && this.i != null && this.r == null && var11.field_1755 != null && dev.purxiy.gfx.GfxPurxiyHUD.get().frame() - this.k <= 2L) {
         float var12 = (float)(var1 / (double)Math.max(1, var11.field_1755.field_22789)) * 2.0F - 1.0F;
         float var13 = 1.0F - (float)(var3 / (double)Math.max(1, var11.field_1755.field_22790)) * 2.0F;
         Vector4f var14 = new Vector4f(var12, var13, -1.0F, 1.0F).mul(this.o.Y);
         Vector4f var15 = new Vector4f(var12, var13, 1.0F, 1.0F).mul(this.o.Y);
         var14.div(var14.w);
         var15.div(var15.w);
         float var16 = var15.x - var14.x;
         float var17 = var15.y - var14.y;
         float var18 = var15.z - var14.z;
         float var19 = (float)Math.sqrt((double)(var16 * var16 + var17 * var17 + var18 * var18));
         var16 /= var19;
         var17 /= var19;
         var18 /= var19;

         for (float var20 = 1.0F; var20 < 70.0F; var20 += 0.15F) {
            float var21 = this.o.z + var16 * var20;
            float var22 = this.o.S + var17 * var20;
            float var23 = this.o.I + var18 * var20;
            int var24 = (int)Math.floor((double)var21);
            int var25 = (int)Math.floor((double)var23);
            if (!dev.purxiy.features.home.HomeISO885915.inside(var24, var25)) {
               return false;
            }

            if (var22 <= (float)(var9.heightAt(var24, var25) + 1)) {
               if (var24 * var24 + var25 * var25 >= 64 && !var9.water(var24, var25)) {
                  dev.purxiy.features.home.HomeBirch2.v var26 = var10.plant(var9, var24, var25, (float)(this.d - this.s) + 0.05F);
                  if (var26 == null) {
                     return false;
                  }

                  this.R.boneMeal((float)var24 + 0.5F, (float)var26.d + 0.2F, (float)var25 + 0.5F, 12, 1.1F);
                  this.p(var10.D, var10.O, false, var7);
                  return true;
               }

               return false;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean growing() {
      dev.purxiy.features.home.HomeBirch2 var1 = this.S;
      return this.r != null || var1 != null && this.d - this.s < (double)var1.j + 0.3 && this.d >= this.s - 1.0;
   }

   public float growProgress() {
      dev.purxiy.features.home.HomeBirch2 var1 = this.S;
      return this.r == null && var1 != null ? (float)Math.max(0.0, Math.min(1.0, (this.d - this.s) / ((double)var1.j + 0.3))) : 0.0F;
   }

   private void A(long var1) {
      long var3 = var1 ^ 50282800443380L;
      long var5 = var1 ^ 2902507609853L;
      long var7 = var1 ^ 43132297878696L;
      class_310 var10 = class_310.method_1551();
      boolean var9 = false;

      class_1059 var11;
      try {
         var11 = var10.method_72703().method_73025(class_10725.field_56382);
      } catch (RuntimeException var14) {
         return;
      }

      Object var10000 = null;
      label92: {
         label91: {
            label96: {
               Object var12 = dev.purxiy.features.home.HomeDirt.key(var11);
               var10000 = this.i;
               boolean var10001 = var9;
               if (var1 > 0L) {
                  if (!var9) {
                     if (this.i != null) {
                        var10000 = this;
                        if (var1 > 1L) {
                           if (var9) {
                              break label92;
                           }

                           var10000 = this.i.d;
                        }

                        if (var10000 == var12) {
                           break label96;
                        }
                     }

                     var10000 = dev.purxiy.features.home.HomeDirt.read();
                  }

                  var10001 = var9;
               }

               if (var10001) {
                  break label92;
               }

               Object var13 = var10000;
               if (var1 < 1L) {
                  break label91;
               }

               if (var13 != null) {
                  this.i = (HomeDirt)var13;
                  var10000 = this;
                  var10001 = var9;
                  if (var1 >= 0L) {
                     if (!var9) {
                        label74: {
                           this.I.load();
                           var10000 = this;
                           if (var1 >= 0L) {
                              if (this.h != null) {
                                 break label74;
                              }

                              var10000 = this;
                           }

                           ((HomeSounds)var10000).f(var3);
                        }

                        var10000 = this;
                     }

                     var10001 = var9;
                  }

                  if (var10001) {
                     break label92;
                  }

                  if (((HomeSounds)var10000).S != null) {
                     var10000 = this;
                     if (var9) {
                        break label92;
                     }

                     if (this.r == null) {
                        this.p(this.S.D, this.S.O, false, var7);
                     }
                  }
               }
            }

            this.x(var5);
         }

         var10000 = z.X.get();
      }

      String var15 = (String)(Object)var10000;
      var10000 = this;
      if (!var9) {
         if (this.S == null) {
            return;
         }

         var10000 = this;
      }

      if (((HomeSounds)var10000).r == null && !var15.equals(this.U)) {
         this.regrow();
      }
   }

   private void f(long var1) {
      long var3 = var1 ^ 108521321711473L;
      HomeDirt var5 = this.i;
      long var6 = this.Z;
      HomeISO885915 var8 = this.B;
      this.h = CompletableFuture.supplyAsync(() -> {
         HomeISO885915 var10000;
         label26: {
            label28: {
               boolean var6x = false;
               var10000 = var8;
               boolean var10001 = false;
               if (var3 >= 0L) {
                  if (true) {
                     if (var8 == null) {
                        break label28;
                     }

                     var10000 = var8;
                  }

                  var10001 = false;
               }

               if (var10001) {
                  break label26;
               }

               if (var10000.l == var6) {
                  var10000 = var8;
                  break label26;
               }
            }

            var10000 = new HomeISO885915(var6);
         }

         HomeISO885915 var7 = var10000;
         HomeISO88591[] var8x = dev.purxiy.features.home.HomeGrassBlockSide.terrain(var7, var5);
         return new HomeSounds.Inner_f(var7, var8x[0], var8x[1], var5);
      }, this.Y);
   }

   private void p(long var1, String var3, boolean var4, long var5) {
      int var9x = 0;
      long var7 = (var5 ^ 83835358424729L) >>> 16;
      int var9 = (int)((var5 ^ 83835358424729L) << 48 >>> 48);
      HomeISO885915 var10 = this.B;
      HomeDirt var11 = this.i;
      dev.purxiy.features.home.HomeBirch2 var12 = var4 ? null : this.S;
      this.U = var3;
      this.r = CompletableFuture.supplyAsync(() -> {
         long var10x = var7 << 16 | (long)var9x << 48 >>> 48;
         boolean var12x = false;
         dev.purxiy.features.home.HomeBirch2 var13 = var12 != null && var12.D == var1 ? var12 : new dev.purxiy.features.home.HomeBirch2(var10, var1, var3);
         return new HomeSounds.Inner_k(var13, dev.purxiy.features.home.HomeGrassBlockSide.forest(var10, var13, var11), var11, var4);
      }, this.Y);
   }

   private void x(long var1) {
      HomeSounds.Inner_f var39 = null;
      boolean var28 = false;
      HomeSounds var33 = null;
      boolean var34 = false;
      HomeSounds var36 = null;
      int var5;
      int var6;
      int var7;
      long var8;
      int var10;
      int var11;
      int var12;
      long var13;
      boolean var15;
      HomeSounds var25;
      boolean var38;
      label238: {
         label237: {
            label241: {
               long var3 = var1 ^ 51782987952393L;
               long var10001 = var1 ^ 65428796862837L;
               var5 = (int)((var1 ^ 65428796862837L) >>> 32);
               var6 = (int)((var1 ^ 65428796862837L) << 32 >>> 40);
               var7 = (int)(var10001 << 56 >>> 56);
               var8 = var1 ^ 41340396388949L;
               long var37 = var1 ^ 124055353813526L;
               var10 = (int)((var1 ^ 124055353813526L) >>> 32);
               var11 = (int)((var1 ^ 124055353813526L) << 32 >>> 48);
               var12 = (int)(var37 << 48 >>> 48);
               var13 = var1 ^ 15760162214382L;
               CompletableFuture var16 = this.h;
               var15 = false;
               Object var10000 = null;
               if (!var15) {
                  if (var16 == null) {
                     break label241;
                  }

                  var10000 = var16;
               }

               if (!var15) {
                  if (!((CompletableFuture<?>)var10000).isDone()) {
                     break label241;
                  }

                  var25 = this;
                  var38 = var15;
                  if (var1 < 1L) {
                     break label238;
                  }

                  if (var15) {
                     break label237;
                  }

                  this.h = null;
                  var10000 = this.W(var13, var16);
               }

               HomeSounds.Inner_f var17 = (HomeSounds.Inner_f)(Object)var10000;
               var10000 = var17;
               if (var1 > 1L) {
                  if (var17 == null) {
                     break label241;
                  }

                  var10000 = var17;
               }

               label220: {
                  if (((HomeSounds.Inner_f)(Object)var10000).n == this.i) {
                     label216: {
                        label215: {
                           label244: {
                              this.N.x.upload(var17.z.data(), var17.z.quads(), var17.n.d);
                              this.N.k.upload(var17.d.data(), var17.d.quads(), var17.n.d);
                              boolean var18 = this.B == null;
                              if (var1 > 1L) {
                                 var10000 = this;
                                 var39 = var17;
                                 if (var15) {
                                    break label244;
                                 }

                                 this.B = var17.q;
                              }

                              var28 = var18;
                              if (var1 <= 0L) {
                                 break label216;
                              }

                              if (!var18) {
                                 break label215;
                              }

                              var10000 = this;
                              var39 = var17;
                           }

                           ((HomeSounds)var10000).w = (float)Math.toDegrees(Math.atan2((double)var39.q.j, (double)(-var17.q.s))) + 26.0F;
                        }

                        var28 = var15;
                     }

                     if (!var28) {
                        break label220;
                     }
                  }

                  this.f(var3);
               }

               var17.z.free();
               var17.d.free();
            }

            var25 = this;
         }

         var38 = var15;
      }

      label194:
      if (!var38) {
         if (var25.B != null) {
            var25 = this;
            if (var15) {
               break label194;
            }

            if (this.S == null) {
               var25 = this;
               if (var15) {
                  break label194;
               }

               if (this.r == null) {
                  var25 = this;
                  if (var15) {
                     break label194;
                  }

                  if (this.i != null) {
                     this.p(this.L(var10, (short)var11, var12), z.X.get(), false, var8);
                  }
               }
            }
         }

         var25 = this;
      }

      CompletableFuture var23 = var25.r;
      Object var29 = null;
      var38 = var15;
      if (var1 > 1L) {
         if (!var15) {
            if (var23 == null) {
               return;
            }

            var29 = var23;
         }

         var38 = var15;
      }

      if (!var38) {
         if (!((CompletableFuture<?>)var29).isDone()) {
            return;
         }

         this.r = null;
         var29 = this.W(var13, var23);
      }

      HomeSounds.Inner_k var24 = (HomeSounds.Inner_k)(Object)var29;
      var29 = var24;
      var38 = var15;
      if (var1 > 0L) {
         if (!var15) {
            if (var24 == null) {
               return;
            }

            var29 = var24;
         }

         var38 = var15;
      }

      if (!var38) {
         var29 = ((HomeSounds.Inner_k)(Object)var29).X;
         if (var1 >= 0L) {
            if (var29 != this.i) {
               var24.k.free();
               this.p(var24.A.D, var24.A.O, false, var8);
               return;
            }

            var29 = var24.X;
         }

         var29 = ((HomeDirt)var29).d;
      }

      label165: {
         label164: {
            Object var19;
            label163: {
               var19 = var29;
               boolean var32 = var24.f;
               if (!var15) {
                  label160: {
                     label159: {
                        if (var24.f) {
                           var33 = this;
                           var38 = var15;
                           if (var1 <= 0L) {
                              break label160;
                           }

                           if (var15) {
                              break label159;
                           }

                           if (this.S != null) {
                              HomePass.Inner_h var20 = this.N.X;
                              this.N.X = this.N.U;
                              this.N.U = var20;
                              this.A = this.S;
                              this.O = this.d;
                              Iterator var21 = this.A.m.iterator();

                              label153: {
                                 while (true) {
                                    if (var21.hasNext()) {
                                       dev.purxiy.features.home.HomeBirch2.v var22 = (dev.purxiy.features.home.HomeBirch2.v)var21.next();
                                       var34 = var15;
                                       if (var1 < 0L) {
                                          break label153;
                                       }

                                       if (var15) {
                                          break;
                                       }

                                       HomeBirch var35 = this.R;
                                       int var10002 = ((var22.cherry()) ? 1 : 0);
                                       if (!var15) {
                                          var10002 = var10002 != 0 ? 3 : 2;
                                       }

                                       short var10003 = 2215;
                                       long var10004 = 1862737920811200788L ^ var1;
                                       var35.scatter(var22, var10002, 7842607);
                                       if (!var15) {
                                          continue;
                                       }
                                    }

                                    this.s = this.d + 0.45;
                                    if (var1 >= 0L) {
                                       this.f = this.b = 0;
                                    }
                                    break;
                                 }

                                 var34 = var15;
                              }

                              if (!var34) {
                                 break label163;
                              }
                           }
                        }

                        var33 = this;
                     }

                     var38 = var15;
                  }

                  if (var38) {
                     break label165;
                  }

                  var32 = var33.g;
               }

               label134:
               if (var32) {
                  label250: {
                     var36 = this;
                     if (var1 >= 0L) {
                        if (var15) {
                           break label250;
                        }

                        this.g = false;
                        var36 = this;
                     }

                     label251: {
                        if (var1 >= 1L) {
                           if (!(var36.s > -100000.0)) {
                              break label251;
                           }

                           var36 = this;
                        }

                        if (var1 < 0L) {
                           break label164;
                        }

                        var36.s = Math.max(this.s, this.d + 0.15);
                        if (!var15) {
                           break label134;
                        }
                     }

                     var36 = this;
                  }

                  var36.s = this.d - 100000.0;
               }
            }

            this.N.X.upload(var24.k.data(), var24.k.quads(), var19);
            var24.k.free();
            var36 = this;
         }

         var36.S = var24.A;
         var33 = this;
      }

      var33.x(var5, var6, (byte)var7, var24.A);
   }
   private void x(int var1, int var2, byte var3, dev.purxiy.features.home.HomeBirch2 var4) {
      this.G.clear();
      this.G.addAll(var4.m);
      this.G.sort(Comparator.comparingDouble(var0 -> (double)var0.H));
      this.V.clear();
      byte var7 = 0;
      this.V.addAll(var4.m);
      this.V.sort(Comparator.comparingDouble(var0 -> (double)var0.T));
      double var8 = this.d - this.s;
      this.f = 0;

      while (true) {
         if (this.f < this.G.size()) {
            if (var2 >= 0) {
               if (var7 == 0) {
                  float var10000 = this.G.get(this.f).H;
                  if (var7 != 0) {
                     if ((double)var10000 < var8 - 0.5) {
                        this.b++;
                     } else if (var2 > 0) {
                        return;
                     }
                     break;
                  }

                  double var11;
                  int var10 = (var11 = (double)var10000 - (var8 - 0.5)) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
                  if (var1 >= 0) {
                     if (var10 < 0) {
                        this.f++;
                        if (var7 == 0) {
                           continue;
                        }
                     }
                  } else if (var10 == 0) {
                     continue;
                  }

                  if (var1 > 0) {
                     this.b = 0;
                  }
               } else {
                  this.b = 0;
               }
            } else {
               this.b = var7;
            }
         } else if (var1 > 0) {
            this.b = 0;
         }

         if (this.b < this.V.size()) {
            if (var3 > 0) {
               if (var7 == 0) {
                  if ((double)this.V.get(this.b).T < var8 - 0.5) {
                     this.b++;
                  } else if (var2 > 0) {
                     return;
                  }
               } else {
                  this.b++;
               }
            } else {
               this.b = var7;
            }
         } else if (var2 > 0) {
            return;
         }
         break;
      }

      do {
         while (var7 == 0) {
            if (this.b < this.V.size()) {
               if (var3 > 0) {
                  if (var7 == 0) {
                     if ((double)this.V.get(this.b).T < var8 - 0.5) {
                        this.b++;
                     } else if (var2 > 0) {
                        return;
                     }
                  } else {
                     this.b++;
                  }
               } else {
                  this.b = var7;
               }
            } else if (var2 > 0) {
               return;
            }
         }
      } while (var2 <= 0);
   }

   @Nullable
   private Object W(long var1, CompletableFuture var3) {
      try {
         return var3.join();
      } catch (RuntimeException var5) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy main menu world could not be built", var5);
         this.a = true;
         return null;
      }
   }
   private long L(int var1, short var2, int var3) {
      long var4;
      label23: {
         var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
         String var7 = z.H.get();
         boolean var6 = false;
         String var10000 = var7;
         if (!var6) {
            if (var7.isEmpty()) {
               break label23;
            }

            try {
               var10000 = var7;
            } catch (NumberFormatException var11) {
               boolean var10001 = false;
               break label23;
            }
         }

         try {
            return Long.parseUnsignedLong(var10000, a(19010, 5939443928797534692L ^ var4));
         } catch (NumberFormatException var10) {
            boolean var12 = false;
         }
      }

      long var8 = class_156.method_648() * b(20875, 1086097577876992854L ^ var4);
      z.H.set(Long.toHexString(var8));
      return var8;
   }

   private void Q(long var1, HomePass.Inner_i var3) {
      float var5 = (float)(this.d * 0.6F);
      boolean var4 = false;
      var3.W = var5;
      HomeSounds var10000 = this;
      if (!var4) {
         if (!this.I.needsBuild(var5)) {
            return;
         }

         var10000 = this;
      }

      HomeISO88591 var6 = var10000.I.build(var5, var3.S + 72.0F);
      if (!var4) {
         if (var6 == null) {
            return;
         }

         this.N.d.upload(var6.data(), var6.quads(), null);
      }

      var6.free();
   }

   static void persist() {
      long var0 = 115795664398526L;

      try {
         int var4 = 948946800 - (char)-14280;
         int var5 = (int)var0;
         ModuleBridge.storeSettings("main_menu", z.values());
      } catch (IOException var3) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not save menu scene settings");
      }
   }

   static void play(HomeMode var0) {
      dev.purxiy.loader.fabric.FabricListener_W.play(var0.name());
   }

   void dispose() {
      long var1 = 19669962481651L;
      this.Y.shutdown();

      try {
         if (!this.Y.awaitTermination(8L, TimeUnit.SECONDS)) {
            this.Y.shutdownNow();
            int var10 = -987743520 - -4398;
            int var11 = -987743520 - -15640;
            int var12 = (int)var1;
            throw new IllegalStateException("Menu scene worker did not stop");
         }
      } catch (InterruptedException var8) {
         this.Y.shutdownNow();
         Thread.currentThread().interrupt();
         throw new IllegalStateException("Menu scene worker interrupted");
      } finally {
         if (this.h != null && this.h.isDone() && !this.h.isCompletedExceptionally()) {
            HomeSounds.Inner_f var5 = this.h.join();
            var5.z.free();
            var5.d.free();
         }

         if (this.r != null && this.r.isDone() && !this.r.isCompletedExceptionally()) {
            this.r.join().k.free();
         }

         this.h = null;
         this.r = null;
         if (this.K != null) {
            this.K.free();
            this.K = null;
         }

         this.N.close();
         this.B = null;
         this.S = null;
         this.A = null;
         this.i = null;
         this.G.clear();
         this.V.clear();
      }
   }

   public static void install(HomeModule var0, ModuleContext var1) {
      z = var0;
      J = var1;
   }

   public static void metric(String var0) {
      if (J != null) {
         J.metric(var0, var0.equals("drawn") ? (double)(++q) : (double)(++C));
      }
   }

   public static void uninstall() {
      boolean var2 = false;

      try {
         get().dispose();
      } finally {
         dev.purxiy.features.home.HomeISO885914.closeTextures();
      }

      z = null;
      J = null;
   }
   static {
      long var19 = 102926737512310L;
      long var21 = var19 ^ 99064976916489L;
      String[] var17 = new String[14];
      int var15 = 0;
      String var14 = "7oy\u0084\u0006BM\r¥ÀOÞ\u0097n\u008eðû\u0005FÙ[\u0094\u0094\u0011îK\u008b¹XÑÞ\t?,\u001e!©ù÷\u0099\u0085\u001eî÷\u0007Å\u0012\u0003\u0016\u0010dþ\u0088\u0010IúÈÁ=V\u008e\u0094Nþ\u0088ÄAK²*,\bF{Q\u0017\u000eÆÜ¯¨wìJ\u0088\u0094C4\u0013UI\u0090Ñïjû\u0093½À\u0085*=kk¡ÆÁ\u009d¹?\u0011ÙBeÑ\u0085=[N@ã\u0096ýö\u0082\u001c1²ä½\nË&1\u0092¤r&÷1ÝÒb\u0005;+ó·U\u0011%\u0080Ü4¿\u009b\u0080@\u0096öé,\u0082Ý³\u0092~\r\u0007\u001b9¯D\u0019Nè/|ñ@b\u000b9\u0098és\u0084ã\u008f×c¤\u0081\u001dIfó÷\u008cEÅØ\u001eçÇ3 \u009eõM\u009aÇw¡Íúö´\u0010«¾}A\"ô\n\u0090(Ü×\u000e¹ÑÅ4\u008cþªO6øïÒmáâ\u0083m[_Â¹9MäºÎ\u0094\u000598ÒÚ\u001b\u0005\u007f66\n\u0094";
      int var16 = "7oy\u0084\u0006BM\r¥ÀOÞ\u0097n\u008eðû\u0005FÙ[\u0094\u0094\u0011îK\u008b¹XÑÞ\t?,\u001e!©ù÷\u0099\u0085\u001eî÷\u0007Å\u0012\u0003\u0016\u0010dþ\u0088\u0010IúÈÁ=V\u008e\u0094Nþ\u0088ÄAK²*,\bF{Q\u0017\u000eÆÜ¯¨wìJ\u0088\u0094C4\u0013UI\u0090Ñïjû\u0093½À\u0085*=kk¡ÆÁ\u009d¹?\u0011ÙBeÑ\u0085=[N@ã\u0096ýö\u0082\u001c1²ä½\nË&1\u0092¤r&÷1ÝÒb\u0005;+ó·U\u0011%\u0080Ü4¿\u009b\u0080@\u0096öé,\u0082Ý³\u0092~\r\u0007\u001b9¯D\u0019Nè/|ñ@b\u000b9\u0098és\u0084ã\u008f×c¤\u0081\u001dIfó÷\u008cEÅØ\u001eçÇ3 \u009eõM\u009aÇw¡Íúö´\u0010«¾}A\"ô\n\u0090(Ü×\u000e¹ÑÅ4\u008cþªO6øïÒmáâ\u0083m[_Â¹9MäºÎ\u0094\u000598ÒÚ\u001b\u0005\u007f66\n\u0094"
         .length();
      char var13 = 31;
      int var26 = -1;

      label88:
      while (true) {
         String var10000 = var14.substring(++var26, var26 + var13);
         int var10001 = -1;

         while (true) {
            char[] var46;
            label83: {
               char[] var31 = var10000.toCharArray();
               int var10003 = var31.length;
               int var18 = 0;
               var46 = var31;
               int _vf_len_1 = var10003;
               char[] var58;
               int var10004;
               if (var10003 <= 1) {
                  var58 = var31;
                  var10004 = var18;
               } else {
                  var46 = var31;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label83;
                  }

                  var58 = var31;
                  var10004 = var18;
               }

               while (true) {
                  var58[var10004] = (char)(var58[var10004] ^ switch (var18 % 7) {
                     case 0 -> 66;
                     case 1 -> 108;
                     case 2 -> 24;
                     case 3 -> 10;
                     case 4 -> 114;
                     case 5 -> 82;
                     default -> 93;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var58 = var46;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var58 = var46;
                     var10004 = var18;
                  }
               }
            }

            String var65 = new String(var46).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var65;
                  if ((var26 += var13) >= var16) {
                     m = var17;
                     p = new String[14];
                     long[] var10 = new long[8];
                     int var7 = 0;
                     String var8 = "µ×\u009a±¼wy[\u001f\\×Uí\u00adW(y\u0096kùâ[>ñ:\u0014A[1G\u0095\u0082áF§v±É\u009cí\u001d»:ùßð¢á";
                     int var9 = "µ×\u009a±¼wy[\u001f\\×Uí\u00adW(y\u0096kùâ[>ñ:\u0014A[1G\u0095\u0082áF§v±É\u009cí\u001d»:ùßð¢á".length();
                     int var6 = 0;

                     label62:
                     while (true) {
                        int var38 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var38, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var28 = var10;
                        var38 = var7++;
                        long var52 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var66 = -1;

                        while (true) {
                           long var71 = var52 ^ var19;
                           switch (var66) {
                              case 0:
                                 var28[var38] = var71;
                                 if (var6 >= var9) {
                                    x = var10;
                                    L = new Integer[8];
                                    long[] var4 = new long[4];
                                    int var1 = 0;
                                    String var2 = "\u001dÂ\u0082jJ\nî@\u008d]Ù\u009e¥YÊQ";
                                    int var3 = "\u001dÂ\u0082jJ\nî@\u008d]Ù\u009e¥YÊQ".length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var41 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var41, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var4;
                                       var41 = var1++;
                                       long var54 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var68 = -1;

                                       while (true) {
                                          var71 = var54 ^ var19;
                                          switch (var68) {
                                             case 0:
                                                var29[var41] = var71;
                                                if (var0 >= var3) {
                                                   ab = var4;
                                                   bb = new Long[4];
                                                   c = b(17168, var19 ^ 2144419765622392523L);
                                                   e = new HomeSounds(var21);
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var29[var41] = var71;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "XM±ÕÌêå¥\u0091%µü^\u0087¨F";
                                                var3 = "XM±ÕÌêå¥\u0091%µü^\u0087¨F".length();
                                                var0 = 0;
                                          }

                                          int var43 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var43, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var4;
                                          var41 = var1++;
                                          var54 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var68 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var38] = var71;
                                 if (var6 < var9) {
                                    continue label62;
                                 }

                                 var8 = "Zû¨âíG\u001b©\u0086\f\u0089÷åEÉF";
                                 var9 = "Zû¨âíG\u001b©\u0086\f\u0089÷åEÉF".length();
                                 var6 = 0;
                           }

                           int var40 = var6;
                           var6 += 8;
                           var11 = var8.substring(var40, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var28 = var10;
                           var38 = var7++;
                           var52 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var66 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var26);
                  break;
               default:
                  if (var15 >= var17.length) {
                     break label88;
                  }
                  var17[var15++] = var65;
                  if ((var26 += var13) < var16) {
                     var13 = var14.charAt(var26);
                     continue label88;
                  }

                  var14 = "â\u0016\u0090dp)^\u0002³dR\u0091=\u0001%Ù\u0000.Ý\u0097\u001d\u0089p\u001a4»{'i?áìÁ1ñg%¼w\u001c¼\u0085û±¿ðÔ";
                  var16 = "â\u0016\u0090dp)^\u0002³dR\u0091=\u0001%Ù\u0000.Ý\u0097\u001d\u0089p\u001a4»{'i?áìÁ1ñg%¼w\u001c¼\u0085û±¿ðÔ".length();
                  var13 = 5;
                  var26 = -1;
            }

            var10000 = var14.substring(++var26, var26 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 5119) & 65535;
      if (p[var3] == null) {
         char[] var4 = m[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 182;
            case 1 -> 254;
            case 2 -> 145;
            case 3 -> 169;
            case 4 -> 54;
            case 5 -> 191;
            case 6 -> 142;
            case 7 -> 239;
            case 8 -> 224;
            case 9 -> 150;
            case 10 -> 4;
            case 11 -> 71;
            case 12 -> 180;
            case 13 -> 136;
            case 14 -> 34;
            case 15 -> 79;
            case 16 -> 74;
            case 17 -> 166;
            case 18 -> 29;
            case 19 -> 106;
            case 20 -> 49;
            case 21 -> 212;
            case 22 -> 201;
            case 23 -> 102;
            case 24 -> 236;
            case 25 -> 189;
            case 26 -> 231;
            case 27 -> 87;
            case 28 -> 117;
            case 29 -> 245;
            case 30 -> 131;
            case 31 -> 10;
            case 32 -> 154;
            case 33 -> 92;
            case 34 -> 36;
            case 35 -> 9;
            case 36 -> 141;
            case 37 -> 59;
            case 38 -> 78;
            case 39 -> 67;
            case 40 -> 13;
            case 41 -> 83;
            case 42 -> 242;
            case 43 -> 0;
            case 44 -> 247;
            case 45 -> 28;
            case 46 -> 18;
            case 47 -> 55;
            case 48 -> 167;
            case 49 -> 220;
            case 50 -> 40;
            case 51 -> 115;
            case 52 -> 104;
            case 53 -> 57;
            case 54 -> 109;
            case 55 -> 99;
            case 56 -> 139;
            case 57 -> 6;
            case 58 -> 7;
            case 59 -> 153;
            case 60 -> 93;
            case 61 -> 45;
            case 62 -> 179;
            case 63 -> 19;
            case 64 -> 159;
            case 65 -> 176;
            case 66 -> 17;
            case 67 -> 123;
            case 68 -> 73;
            case 69 -> 24;
            case 70 -> 22;
            case 71 -> 211;
            case 72 -> 39;
            case 73 -> 14;
            case 74 -> 101;
            case 75 -> 203;
            case 76 -> 20;
            case 77 -> 181;
            case 78 -> 107;
            case 79 -> 48;
            case 80 -> 193;
            case 81 -> 105;
            case 82 -> 217;
            case 83 -> 200;
            case 84 -> 94;
            case 85 -> 210;
            case 86 -> 164;
            case 87 -> 95;
            case 88 -> 144;
            case 89 -> 187;
            case 90 -> 170;
            case 91 -> 216;
            case 92 -> 221;
            case 93 -> 165;
            case 94 -> 172;
            case 95 -> 21;
            case 96 -> 23;
            case 97 -> 246;
            case 98 -> 120;
            case 99 -> 229;
            case 100 -> 66;
            case 101 -> 251;
            case 102 -> 90;
            case 103 -> 112;
            case 104 -> 25;
            case 105 -> 68;
            case 106 -> 85;
            case 107 -> 238;
            case 108 -> 143;
            case 109 -> 146;
            case 110 -> 243;
            case 111 -> 152;
            case 112 -> 157;
            case 113 -> 8;
            case 114 -> 232;
            case 115 -> 185;
            case 116 -> 227;
            case 117 -> 241;
            case 118 -> 223;
            case 119 -> 38;
            case 120 -> 177;
            case 121 -> 196;
            case 122 -> 11;
            case 123 -> 116;
            case 124 -> 35;
            case 125 -> 118;
            case 126 -> 60;
            case 127 -> 138;
            case 128 -> 108;
            case 129 -> 127;
            case 130 -> 1;
            case 131 -> 198;
            case 132 -> 58;
            case 133 -> 137;
            case 134 -> 175;
            case 135 -> 50;
            case 136 -> 158;
            case 137 -> 213;
            case 138 -> 44;
            case 139 -> 82;
            case 140 -> 110;
            case 141 -> 113;
            case 142 -> 168;
            case 143 -> 126;
            case 144 -> 84;
            case 145 -> 97;
            case 146 -> 12;
            case 147 -> 188;
            case 148 -> 140;
            case 149 -> 111;
            case 150 -> 69;
            case 151 -> 33;
            case 152 -> 119;
            case 153 -> 156;
            case 154 -> 161;
            case 155 -> 235;
            case 156 -> 218;
            case 157 -> 183;
            case 158 -> 225;
            case 159 -> 16;
            case 160 -> 5;
            case 161 -> 148;
            case 162 -> 122;
            case 163 -> 37;
            case 164 -> 100;
            case 165 -> 103;
            case 166 -> 204;
            case 167 -> 248;
            case 168 -> 250;
            case 169 -> 56;
            case 170 -> 194;
            case 171 -> 134;
            case 172 -> 42;
            case 173 -> 206;
            case 174 -> 208;
            case 175 -> 70;
            case 176 -> 219;
            case 177 -> 171;
            case 178 -> 98;
            case 179 -> 80;
            case 180 -> 43;
            case 181 -> 149;
            case 182 -> 162;
            case 183 -> 30;
            case 184 -> 199;
            case 185 -> 47;
            case 186 -> 230;
            case 187 -> 163;
            case 188 -> 244;
            case 189 -> 125;
            case 190 -> 151;
            case 191 -> 222;
            case 192 -> 86;
            case 193 -> 81;
            case 194 -> 252;
            case 195 -> 72;
            case 196 -> 160;
            case 197 -> 88;
            case 198 -> 128;
            case 199 -> 132;
            case 200 -> 52;
            case 201 -> 62;
            case 202 -> 186;
            case 203 -> 226;
            case 204 -> 15;
            case 205 -> 207;
            case 206 -> 124;
            case 207 -> 205;
            case 208 -> 228;
            case 209 -> 178;
            case 210 -> 89;
            case 211 -> 129;
            case 212 -> 65;
            case 213 -> 53;
            case 214 -> 63;
            case 215 -> 195;
            case 216 -> 190;
            case 217 -> 130;
            case 218 -> 27;
            case 219 -> 77;
            case 220 -> 155;
            case 221 -> 255;
            case 222 -> 114;
            case 223 -> 147;
            case 224 -> 174;
            case 225 -> 3;
            case 226 -> 121;
            case 227 -> 31;
            case 228 -> 253;
            case 229 -> 249;
            case 230 -> 51;
            case 231 -> 133;
            case 232 -> 64;
            case 233 -> 96;
            case 234 -> 26;
            case 235 -> 215;
            case 236 -> 75;
            case 237 -> 240;
            case 238 -> 202;
            case 239 -> 61;
            case 240 -> 233;
            case 241 -> 214;
            case 242 -> 234;
            case 243 -> 2;
            case 244 -> 46;
            case 245 -> 135;
            case 246 -> 173;
            case 247 -> 91;
            case 248 -> 197;
            case 249 -> 209;
            case 250 -> 237;
            case 251 -> 76;
            case 252 -> 192;
            case 253 -> 184;
            case 254 -> 41;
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

         p[var3] = new String(var4).intern();
      }

      return p[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25559;
      if (L[var3] == null) {
         L[var3] = (int)(x[var3] ^ var1);
      }

      return L[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 4781) & 32767;
      if (bb[var3] == null) {
         bb[var3] = ab[var3] ^ var1;
      }

      return bb[var3];
   }

   private static record Inner_f(HomeISO885915 q, HomeISO88591 z, HomeISO88591 d, HomeDirt n) {
      public HomeISO885915 world() {
         return this.q;
      }

      public HomeISO88591 solid() {
         return this.z;
      }

      public HomeISO88591 water() {
         return this.d;
      }

      public HomeDirt sprites() {
         return this.n;
      }
   }

   private final class Inner_g implements MixinListener_YF.z {
      private final Vector3f P = new Vector3f();
      private final Vector3f n = new Vector3f();
      private final Vector3f v = new Vector3f();
      private final Vector3f x = new Vector3f();

      @Override
      public Matrix4fc viewProj() {
         return HomeSounds.this.o.s;
      }

      @Override
      public Matrix4fc projection() {
         return HomeSounds.this.o.V;
      }

      @Override
      public Vector3fc eye() {
         HomePass.Inner_i var1 = HomeSounds.this.o;
         return this.P.set(var1.z, var1.S, var1.I);
      }

      @Override
      public Vector3fc right() {
         HomePass.Inner_i var1 = HomeSounds.this.o;
         return this.n.set(var1.U, var1.l, var1.G);
      }

      @Override
      public Vector3fc up() {
         HomePass.Inner_i var1 = HomeSounds.this.o;
         return this.v.set(var1.T, var1.o, var1.d);
      }

      @Override
      public Vector3fc forward() {
         HomePass.Inner_i var1 = HomeSounds.this.o;
         return this.x.set(var1.A, var1.Z, var1.B);
      }

      @Nullable
      @Override
      public GpuTextureView depth() {
         return HomeSounds.this.N.depth();
      }

      @Override
      public float trace(float var1, float var2, float var3, float var4, int[] var5) {
         HomeISO885915 var6 = HomeSounds.this.B;
         dev.purxiy.features.home.HomeBirch2 var7 = HomeSounds.this.S;
         if (var6 == null) {
            return Float.POSITIVE_INFINITY;
         } else {
            HomePass.Inner_i var8 = HomeSounds.this.o;
            float var9 = var8.z;
            float var10 = var8.S;
            float var11 = var8.I;
            int var12 = (int)Math.floor((double)var9);
            int var13 = (int)Math.floor((double)var10);
            int var14 = (int)Math.floor((double)var11);
            int var15 = var1 > 0.0F ? 1 : -1;
            int var16 = var2 > 0.0F ? 1 : -1;
            int var17 = var3 > 0.0F ? 1 : -1;
            float var18 = var1 != 0.0F ? Math.abs(1.0F / var1) : Float.POSITIVE_INFINITY;
            float var19 = var2 != 0.0F ? Math.abs(1.0F / var2) : Float.POSITIVE_INFINITY;
            float var20 = var3 != 0.0F ? Math.abs(1.0F / var3) : Float.POSITIVE_INFINITY;
            float var21 = var1 != 0.0F ? (var1 > 0.0F ? (float)(var12 + 1) - var9 : var9 - (float)var12) * var18 : Float.POSITIVE_INFINITY;
            float var22 = var2 != 0.0F ? (var2 > 0.0F ? (float)(var13 + 1) - var10 : var10 - (float)var13) * var19 : Float.POSITIVE_INFINITY;
            float var23 = var3 != 0.0F ? (var3 > 0.0F ? (float)(var14 + 1) - var11 : var11 - (float)var14) * var20 : Float.POSITIVE_INFINITY;
            float var24 = 63.875F;
            float var25 = 0.0F;

            for (int var26 = 0; var26 < 2048 && var25 <= var4; var26++) {
               int var27 = var6.heightAt(var12, var14);
               if (var13 <= var27) {
                  var5[0] = 0;
                  return var25;
               }

               if (var13 >= var27 + 2 && var13 <= var27 + var6.plantHeight(var12, var14)) {
                  var5[0] = 2;
                  return var25;
               }

               if (var13 <= 63 && var6.water(var12, var14)) {
                  var5[0] = 1;
                  return var13 >= 63 && !(var2 >= 0.0F) ? Math.max(var25, (var24 - var10) / var2) : var25;
               }

               if (var7 != null) {
                  dev.purxiy.features.home.HomeBirch2.Inner_p var28 = var7.M.get(dev.purxiy.features.home.HomeBirch2.pack(var12, var13, var14));
                  if (var28 != null && var28.R <= 3) {
                     var5[0] = 2;
                     return var25;
                  }
               }

               if (var21 < var22 && var21 < var23) {
                  var25 = var21;
                  var21 += var18;
                  var12 += var15;
               } else if (var22 < var23) {
                  var25 = var22;
                  var22 += var19;
                  var13 += var16;
               } else {
                  var25 = var23;
                  var23 += var20;
                  var14 += var17;
               }
            }

            return Float.POSITIVE_INFINITY;
         }
      }

      @Override
      public float ground(float var1, float var2) {
         HomeISO885915 var3 = HomeSounds.this.B;
         if (var3 == null) {
            return 65.0F;
         } else {
            int var4 = (int)Math.floor((double)var1);
            int var5 = (int)Math.floor((double)var2);
            return var3.water(var4, var5) ? 63.875F : (float)(var3.heightAt(var4, var5) + 1);
         }
      }

      @Override
      public float dark() {
         HomeISO885913.z var1 = HomeSounds.this.o.v;
         return var1 != null ? var1.d : 0.0F;
      }

      @Override
      public boolean settled() {
         return HomeSounds.this.X && HomeSounds.this.B != null && HomeSounds.this.S != null;
      }
   }

   private static record Inner_k(dev.purxiy.features.home.HomeBirch2 A, HomeISO88591 k, HomeDirt X, boolean f) {
      public dev.purxiy.features.home.HomeBirch2 forest() {
         return this.A;
      }

      public HomeISO88591 mesh() {
         return this.k;
      }

      public HomeDirt sprites() {
         return this.X;
      }

      public boolean regrow() {
         return this.f;
      }
   }
}
