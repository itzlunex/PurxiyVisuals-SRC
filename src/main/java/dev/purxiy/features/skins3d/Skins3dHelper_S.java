package dev.purxiy.features.skins3d;

import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class Skins3dHelper_S {
   public static final int d = 0;
   public static final int V = 1;
   public static final int j;
   public static final float S = 0.3F;
   public static final float s = 0.95F;
   public static final float r = 1.85F;
   public static final float X = 2.3F;
   public static final float z = 0.3F;
   public static final float b = 0.6F;
   public static final float m = 0.95F;
   public static final float p = 1.35F;
   public static final float o = 1.95F;
   private static final float O = 0.42F;
   private static final float c = 9.4F;
   private static final Vector3f i = new Vector3f(-0.6F, -7.7F, 1.2F);
   private static final float n = 1.0F;
   private static final Vector3f y = new Vector3f(-3.0F, -1.8F, -0.2F);
   private static final Vector3f u = new Vector3f(3.0F, -1.8F, -0.2F);
   private static final Vector3f G = new Vector3f(-2.6F, -1.6F, -1.0F);
   private static final Vector3f x = new Vector3f(2.6F, -1.6F, -1.0F);
   private static final Vector3f U = new Vector3f(-1.0F, 0.35F, 0.3F);
   private static final Vector3f C = new Vector3f(1.0F, 0.35F, 0.3F);
   private static final Vector3f P = new Vector3f(-2.4F, -2.6F, -8.6F);
   private static final Vector3f F = new Vector3f(0.0F, -0.5F, -3.9F);
   private static final Quaternionf W = new Quaternionf().rotationY((float) Math.PI).rotateX((float) (-Math.PI / 2));
   private static final float h = 0.12F;
   private static final float l = 0.18F;
   private static final Vector3f w = new Vector3f(-2.8F, 3.8F, -6.6F);
   private static final Matrix4f E = new Matrix4f();
   private static final Matrix4f f = new Matrix4f();
   private static final Vector3f k = new Vector3f();
   private static final Vector3f e = new Vector3f();
   private static final Vector3f D = new Vector3f();
   private static final Vector3f a = new Vector3f();
   private static final Vector3f t = new Vector3f();
   private static final Vector3f Q = new Vector3f();
   private static final Quaternionf K = new Quaternionf();
   private static final Quaternionf H = new Quaternionf();
   private static final Quaternionf N = new Quaternionf();
   private static final Quaternionf R = new Quaternionf();

   private Skins3dHelper_S() {
   }

   public static boolean bare(int var0, float var1) {
      return var0 == 1 ? var1 >= 0.3F : var0 == 2 && var1 < 1.35F;
   }

   public static float length(int var0) {
      return var0 == 1 ? 2.3F : (var0 == 2 ? 1.95F : 0.0F);
   }

   public static void pose(Skins3dHelper_M var0, Skins3dHelper_G var1) {
      float var2 = var1.J;
      if (var1.S == 1) {
         float var3 = 0.5F * dev.purxiy.features.skins3d.Skins3dHelper_A.easeInOut(var2 / 0.3F) + 0.14F * dev.purxiy.features.skins3d.Skins3dHelper_A.smooth((var2 - 0.42F) / 0.53F);
         float var4 = dev.purxiy.features.skins3d.Skins3dHelper_A.spring((var2 - 0.95F + 0.05F) / 0.45F);
         var0.v = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.v + var3, var0.v - 0.04F, var4);
         var0.L = var0.L - 0.12F * dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var2 / 0.95F, 0.3F, 0.2F);
         float var5 = dev.purxiy.features.skins3d.Skins3dHelper_A.clamp01((var2 - 0.95F - 0.12F) / 0.55F);
         if (var5 > 0.0F && var5 < 1.0F) {
            var0.L = var0.L + 0.34F * (float)Math.sin((double)var5 * Math.PI * 2.0 * 2.5) * (1.0F - var5);
            var0.t = var0.t + 0.08F * (float)Math.sin((double)var5 * Math.PI * 2.0 * 2.5 + 0.8F) * (1.0F - var5);
         }

         var0.y = var0.y + 0.12F * dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var2 / 0.95F, 0.35F, 0.15F);
         var0.m = var0.m - 0.1F * dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var2 / 0.95F, 0.4F, 0.2F);
         var0.m = var0.m + 0.16F * dev.purxiy.features.skins3d.Skins3dHelper_A.hold((var2 - 1.62F) / 0.5F, 0.4F, 0.6F);
         if (var1.h) {
            float var6 = dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var2 / 1.15F, 0.3F, 0.3F);
            var0.s = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.s, -2.6F, var6);
            var0.e = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.e, -0.2F, var6);
            var0.g = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.g, 0.6F, var6);
         }

         if (var1.r) {
            float var9 = dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var2 / 1.25F, 0.35F, 0.3F);
            var0.X = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.X, -0.32F, var9);
            var0.n = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.n, -0.3F, var9);
            var0.Y = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.Y, 0.55F, var9);
         }
      } else if (var1.S == 2) {
         float var7 = dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var2 / 0.70000005F, 0.35F, 0.25F);
         var0.L = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.L, var1.K, var7 * 0.8F);
         var0.v = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.v, var1.E, var7 * 0.7F);
         var0.m = var0.m + 0.35F * var1.K * var7;
         var0.v = var0.v + 0.28F * dev.purxiy.features.skins3d.Skins3dHelper_A.hold((var2 - 0.95F + 0.1F) / 0.50000006F, 0.5F, 0.3F);
         var0.v = var0.v + 0.12F * dev.purxiy.features.skins3d.Skins3dHelper_A.hold((var2 - 1.35F) / 0.45F, 0.3F, 0.6F);
         float var8 = dev.purxiy.features.skins3d.Skins3dHelper_A.hold((var2 - 0.6F) / 1.35F, 0.2F, 0.3F);
         if (var1.h) {
            var0.s = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.s, -1.5F, dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var2 / 1.95F, 0.12F, 0.2F));
            var0.g = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.g, 0.8F, var8);
         }

         if (var1.r) {
            var0.n = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.n, -2.4F, var8);
            var0.X = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.X, 0.2F, var8);
            var0.Y = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.Y, 1.2F, var8);
         }
      }
   }

   public static void figure(Skins3dISO88591 var0, Skins3dHelper_G var1, Skins3dHelper_S.Inner_o var2, Vector3f var3) {
      long var4 = 110640962831131L;
      long var6 = var4 ^ 36149483724800L;
      long var8 = var4 ^ 24874718711495L;
      var2.c = false;
      var2.B = false;
      float var10 = var1.J;
      f(var0);
      byte var11 = 2;
      byte var12 = 3;
      dev.purxiy.features.skins3d.Skins3dHelper_C.palm(var0, var11, 9.4F, e);
      if (var1.S == 1) {
         e(var6, var0, var1, var10, var2);
      } else if (var1.S == 2) {
         T(var0, var1, var10, var8, var2);
      }

      dev.purxiy.features.skins3d.Skins3dHelper_C.palm(var0, var11, 9.4F, var3);
   }

   private static void e(long var0, Skins3dISO88591 var2, Skins3dHelper_G var3, float var4, Skins3dHelper_S.Inner_o var5) {
      long var6 = var0 ^ 24689417118506L;
      long var8 = var0 ^ 86851119808105L;
      byte var14 = 2;
      Vector3f var15 = q(i, var8, 0.0F, 0.0F, D);
      float var16 = dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var4 / 0.95F, 0.3F, 0.2F);
      byte var13 = 0;
      var2.b[var14] = var2.b[var14] - 1.3F * var16;
      float var10000 = var4;
      float var10001 = 0.3F;
      if (var13 == 0) {
         if (var4 < 0.3F) {
            float var29 = dev.purxiy.features.skins3d.Skins3dHelper_A.easeInOut(var4 / 0.3F);
            k.set(e).lerp(var15, var29).add(0.3F, -2.4F * (float)Math.sin(Math.PI * (double)var29), -0.8F * (float)Math.sin(Math.PI * (double)var29));
            Vector3f var10002 = k;
            float var10003 = dev.purxiy.features.skins3d.Skins3dHelper_A.smooth(var4 / 0.18F);
            int var42 = ((var3.h) ? 1 : 0);
            if (var13 == 0) {
               var42 = var3.h ? 1 : 0;
            }

            float var23 = var10003 * (float)var42;
            Vector3f var26 = var10002;
            M(var2, var6, var14, var26, var23);
            return;
         }

         var10000 = var4;
         var10001 = 0.42F;
      }

      label134: {
         if (var13 == 0) {
            if (var10000 < var10001) {
               float var28 = (var4 - 0.3F) / 0.119999975F;
               k.set(var15).add(0.0F, -0.25F * dev.purxiy.features.skins3d.Skins3dHelper_A.smooth(var28), -0.1F * dev.purxiy.features.skins3d.Skins3dHelper_A.smooth(var28));
               float var22 = var3.h ? 1.0F : 0.0F;
               Vector3f var25 = k;
               M(var2, var6, var14, var25, var22);
               q(var5, i, k, K, 1.0F, 1.0F + 0.05F * dev.purxiy.features.skins3d.Skins3dHelper_A.smooth(var28), 1.0F);
               return;
            }

            var10000 = var4;
            if (var13 != 0) {
               break label134;
            }

            var10001 = 0.95F;
         }

         if (var10000 < var10001) {
            float var17 = (var4 - 0.42F) / 0.53F;
            float var18 = dev.purxiy.features.skins3d.Skins3dHelper_A.easeInOut(var17);
            k.set(var15).add(0.0F, -0.25F, 0.0F).lerp(P, var18).add(0.0F, -2.4F * (float)Math.sin(Math.PI * (double)var17), 0.0F);
            float var10 = var3.h ? 1.0F : 0.0F;
            Vector3f var11 = k;
            M(var2, var6, var14, var11, var10);
            float var19 = (float)Math.sin(Math.PI * (double)var17);
            H.set(K).rotateX(-1.85F * dev.purxiy.features.skins3d.Skins3dHelper_A.easeIn(Math.min(1.0F, var17 * 1.1F)) - 0.25F * var18);
            dev.purxiy.features.skins3d.Skins3dHelper_C.palm(var2, var14, 9.4F, k);
            q(var5, i, k, H, 1.0F - 0.07F * var19, 1.05F + 0.3F * var19 - 0.05F * var17, 1.0F - 0.05F * var19);
            return;
         }

         var10000 = dev.purxiy.features.skins3d.Skins3dHelper_A.easeInOut((var4 - 0.95F) / 0.3F);
      }

      label123: {
         label122: {
            label136: {
               float var27 = var10000;
               Vector3f var30 = a.set(-3.4F, 4.2F, -6.2F);
               var10000 = var4;
               var10001 = 1.62F;
               if (var13 == 0) {
                  label118: {
                     float var43;
                     int var35 = (var43 = var4 - 1.62F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
                     if (var0 >= 1L) {
                        if (var35 >= 0) {
                           break label118;
                        }

                        k.set(P).lerp(var30, var27).add(0.0F, 0.35F * (float)Math.sin((double)(var4 * 9.0F)) * var27, 0.0F);
                        var35 = var13;
                     }

                     if (var35 == 0) {
                        break label122;
                     }
                  }

                  var10000 = var4;
                  if (var13 != 0) {
                     break label136;
                  }

                  var10001 = 1.85F;
               }

               if (var10000 < var10001) {
                  var10000 = var4 - 1.62F;
                  if (var0 <= 0L) {
                     break label123;
                  }

                  float var31 = var10000 / 0.23000002F;
                  k.set(var30).lerp(D.set(-4.8F, 9.2F, -0.6F), dev.purxiy.features.skins3d.Skins3dHelper_A.easeInOut(var31 / 0.45F));
                  k.lerp(D.set(-3.0F, 6.4F, -9.0F), dev.purxiy.features.skins3d.Skins3dHelper_A.easeOut((var31 - 0.45F) / 0.45F));
                  if (var13 == 0) {
                     break label122;
                  }
               }

               var10000 = (var4 - 1.85F) / 0.44999993F;
            }

            float var32 = var10000;
            k.set(-3.0F, 6.4F, -9.0F).lerp(D.set(-3.6F, 9.6F, -5.0F), dev.purxiy.features.skins3d.Skins3dHelper_A.easeOut(var32 * 1.6F));
         }

         var10000 = var4;
      }

      label101: {
         if (var13 == 0) {
            if (var10000 < 1.85F) {
               var10000 = 1.0F;
               break label101;
            }

            var10000 = 1.0F;
         }

         var10000 -= dev.purxiy.features.skins3d.Skins3dHelper_A.smooth((var4 - 1.85F - 0.1F) / 0.34999993F);
      }

      float var33 = var10000;
      int var10004 = ((var3.h) ? 1 : 0);
      if (var13 == 0) {
         var10004 = var3.h ? 1 : 0;
      }

      float var21 = var33 * (float)var10004;
      Vector3f var24 = k;
      M(var2, var6, var14, var24, var21);
      var10000 = var4;
      byte var40 = var13;
      if (var0 > 0L) {
         if (var13 == 0) {
            if (!(var4 < 1.85F)) {
               return;
            }

            dev.purxiy.features.skins3d.Skins3dHelper_C.palm(var2, var14, 9.4F, k);
            var10000 = var4;
         }

         var40 = var13;
      }

      label86: {
         if (var40 == 0) {
            var10001 = 1.0699999F;
            if (var0 >= 1L) {
               if (!(var10000 < 1.0699999F)) {
                  break label86;
               }

               var10000 = var4 - 0.95F;
               var10001 = 0.12F;
            }

            var10000 = dev.purxiy.features.skins3d.Skins3dHelper_A.easeIn(var10000 / var10001);
         }

         float var20 = var10000;
         H.set(K).rotateX(-2.1F - 0.5F * var20);
         q(
            var5,
            i,
            k,
            H,
            dev.purxiy.features.skins3d.Skins3dHelper_A.mix(0.93F, 0.55F, var20),
            dev.purxiy.features.skins3d.Skins3dHelper_A.mix(1.0F, 0.45F, var20),
            dev.purxiy.features.skins3d.Skins3dHelper_A.mix(0.95F, 0.55F, var20)
         );
         if (var13 == 0) {
            return;
         }
      }

      l(var5, k, var4 - 0.95F - 0.12F);
   }

   private static void T(Skins3dISO88591 var0, Skins3dHelper_G var1, float var2, long var3, Skins3dHelper_S.Inner_o var5) {
      long var10001 = var3 ^ 76291472771407L;
      int var6 = (int)((var3 ^ 76291472771407L) >>> 32);
      int var7 = (int)((var3 ^ 76291472771407L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var3 ^ 35233194364397L;
      byte var17 = 2;
      byte var18 = 3;
      byte var19 = ((var1.h) ? (byte)1 : (byte)0);
      boolean var20 = var1.r;
      boolean var16 = false;
      float var10000 = var2;
      if (!var16) {
         float var48 = 0.6F;
         if (var3 >= 1L) {
            if (var2 < 0.6F) {
               float var38 = dev.purxiy.features.skins3d.Skins3dHelper_A.smooth(var2 / 0.22F);
               D.set(var1.C[0], var1.C[1], var1.C[2]);
               Vector3f var39 = a.set(var0.V[var17], var0.b[var17], var0.F[var17]).add(D.mul(9.7F));
               float var40 = dev.purxiy.features.skins3d.Skins3dHelper_A.easeIn((var2 - 0.3F - 0.04F) / 0.26000002F);
               float var41 = dev.purxiy.features.skins3d.Skins3dHelper_A.hold((var2 - 0.3F + 0.03F) / 0.1F, 0.3F, 0.7F);
               k.set(var39).add(0.0F, -0.9F * var41, 0.0F).lerp(w, var40);
               int var53 = var19;
               if (!var16) {
                  var53 = var19 != 0 ? 1 : 0;
               }

               float var32 = var38 * (float)var53;
               Vector3f var36 = k;
               M(var0, var9, var17, var36, var32);
               return;
            }

            var10000 = var2 - 0.6F - 0.08F;
            var48 = 0.26999998F;
         }

         var10000 = dev.purxiy.features.skins3d.Skins3dHelper_A.easeInOut(var10000 / var48);
      }

      float var21 = var10000;
      float var22 = dev.purxiy.features.skins3d.Skins3dHelper_A.easeInOut((var2 - 0.95F) / 0.40000004F);
      float var23 = 7.2F * (1.0F - var22);
      float var24 = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(1.14F, 1.0F, var22);
      float var25 = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(1.05F, 1.0F, var22);
      var10000 = var2;
      if (!var16) {
         float var49 = 1.35F;
         if (var3 > 0L) {
            if (var2 < 1.35F) {
               k.set(w).lerp(F(y, var23, 0.8F * (1.0F - var22), var25, var24, t), var21);
               float var31 = var19 != 0 ? 1.0F : 0.0F;
               Vector3f var35 = k;
               M(var0, var9, var17, var35, var31);
               dev.purxiy.features.skins3d.Skins3dHelper_C.palm(var0, var17, 9.4F, k);
               var10000 = var2;
               if (!var16) {
                  float var51 = 0.78000003F;
                  if (var3 > 0L) {
                     if (var2 < 0.78000003F) {
                        l(var5, k, var2 - 0.6F + 0.3F);
                        return;
                     }

                     var10000 = 0.25F * (float)Math.sin((double)((var2 - 0.6F) * 10.0F));
                     var51 = 1.0F - var21;
                  }

                  var10000 *= var51;
               }

               float var42 = var10000;
               H.identity().rotateX(0.35F + var42).rotateZ(0.25F);
               H.slerp(K, var21);
               float var43 = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(0.6F, var25, var21);
               float var44 = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(0.55F, var24, var21);
               q(var5, y, k, H, var43, var44, var43);
               if (var20) {
                  float var29 = dev.purxiy.features.skins3d.Skins3dHelper_A.smooth((var2 - 0.6F - 0.12F) / 0.22999996F);
                  a.set(u).sub(y).mul(var43, var44, var43);
                  M(var0, var9, var18, H.transform(a).add(k), var29);
               }

               return;
            }

            var10000 = var2 - 1.35F;
            var49 = 0.6F;
         }

         var10000 /= var49;
      }

      float var26 = var10000;
      float var27 = 0.9F * dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var26 / 0.5F, 0.4F, 0.6F);
      float var28 = 1.0F - dev.purxiy.features.skins3d.Skins3dHelper_A.smooth((var26 - 0.35F) / 0.65F);
      Skins3dISO88591 var46 = var0;
      byte var50 = var17;
      Vector3f var10002 = x(var6, G, -var27, 0.0F, k, var7, (short)var8, false);
      float var10003 = var28;
      int var10004 = var19;
      if (!var16) {
         var10004 = var19 != 0 ? 1 : 0;
      }

      float var52 = (float)var10004;
      if (!var16) {
         float var11 = var28 * var52;
         Vector3f var12 = var10002;
         if (var3 >= 0L) {
            M(var0, var9, var17, var12, var11);
            if (!var20) {
               return;
            }

            var46 = var0;
         }

         var50 = var18;
         var10002 = x;
         var10003 = -var27;
         var52 = 0.0F;
      }

      boolean var30 = false;
      Vector3f var33 = k;
      float var13 = var52;
      float var14 = var10003;
      Vector3f var15 = var10002;
      var33 = x(var6, var15, var14, var13, var33, var7, (short)var8, false);
      byte var37 = var50;
      M(var46, var9, var37, var33, var28);
   }

   private static void l(Skins3dHelper_S.Inner_o var0, Vector3f var1, float var2) {
      float var3 = 0.45F * (float)Math.sin((double)(var2 * 9.0F)) * (float)Math.exp((double)(-var2 * 3.2F));
      H.set(W).premul(N.rotationX(var3).rotateZ(0.2F * var3));
      q(var0, F, var1, H, 0.92F, 1.0F, 0.82F);
      var0.B = true;
   }

   private static void M(Skins3dISO88591 var0, long var1, int var3, Vector3f var4, float var5) {
      dev.purxiy.features.skins3d.Skins3dHelper_C.reach(var0, var3, var4, 9.4F, var3 == 2 ? U : C, var5);
   }

   private static void f(Skins3dISO88591 var0) {
      boolean var1 = false;
      E.translation(var0.V[0], var0.b[0], var0.F[0]).rotateZYX(var0.v[0], var0.D[0], var0.d[0]).scale(var0.N[0], var0.z[0], var0.x[0]);
      K.rotationZYX(var0.v[0], var0.D[0], var0.d[0]);
   }

   private static Vector3f q(Vector3f var0, long var1, float var3, float var4, Vector3f var5) {
      long var10001 = var1 ^ 68033521490401L;
      int var6 = (int)((var1 ^ 68033521490401L) >>> 32);
      int var7 = (int)((var1 ^ 68033521490401L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      return x(var6, var0, var3, var4, var5, var7, (short)var8, true);
   }

   private static Vector3f x(int var0, Vector3f var1, float var2, float var3, Vector3f var4, int var5, short var6, boolean var7) {
      var4.set(var1.x, var1.y - (var7 ? 1.0F : 0.0F) - var2, var1.z + var3);
      return E.transformPosition(var4);
   }

   private static Vector3f F(Vector3f var0, float var1, float var2, float var3, float var4, Vector3f var5) {
      var5.set(i.x + (var0.x - i.x) * var3, i.y + (var0.y - i.y) * var4, i.z + (var0.z - i.z) * var3);
      var5.y -= 1.0F + var1;
      var5.z += var2;
      return E.transformPosition(var5);
   }

   private static void q(Skins3dHelper_S.Inner_o var0, Vector3f var1, Vector3f var2, Quaternionf var3, float var4, float var5, float var6) {
      f.translation(var2).rotate(var3).scale(var4, var5, var6).translate(-var1.x, -var1.y, -var1.z);
      f.mulLocal(E.invert(new Matrix4f()));
      f.getTranslation(D);
      f.getScale(t);
      dev.purxiy.features.skins3d.Skins3dHelper_C.angles(f.getNormalizedRotation(N), Q);
      var0.c = true;
      var0.k = D.x;
      var0.L = D.y;
      var0.A = D.z;
      var0.G = Q.x;
      var0.n = Q.y;
      var0.b = Q.z;
      var0.u = t.x;
      var0.e = t.y;
      var0.x = t.z;
   }

   static {
      long var2 = 109529752194693L;
      long var10002 = 1944569322050997895L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      j = (int)var0;
   }

   public static final class Inner_o {
      public boolean c;
      public boolean B;
      public float k;
      public float L;
      public float A;
      public float G;
      public float n;
      public float b;
      public float u = 1.0F;
      public float e = 1.0F;
      public float x = 1.0F;
   }
}
