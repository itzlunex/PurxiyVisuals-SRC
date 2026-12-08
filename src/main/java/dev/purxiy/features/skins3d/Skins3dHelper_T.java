package dev.purxiy.features.skins3d;

import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class Skins3dHelper_T {
   private static final Vector3f y = new Vector3f();
   private static final Vector3f A = new Vector3f();
   private static final Vector3f b = new Vector3f();
   private static final Quaternionf a = new Quaternionf();
   private static final Quaternionf O = new Quaternionf();
   private static final Quaternionf n = new Quaternionf();
   private static final long c;

   private Skins3dHelper_T() {
   }

   public static Skins3dHelper_M read(Skins3dISO88591 var0, Skins3dHelper_M var1) {
      var1.zero();
      var1.v = var0.d[0];
      var1.L = var0.D[0];
      var1.t = var0.v[0];
      var1.s = var0.d[2];
      var1.f = var0.D[2];
      var1.e = var0.v[2];
      var1.n = var0.d[3];
      var1.D = var0.D[3];
      var1.X = var0.v[3];
      var1.d = var0.d[4];
      var1.w = var0.D[4];
      var1.b = var0.v[4];
      var1.q = var0.d[5];
      var1.F = var0.D[5];
      var1.o = var0.v[5];
      return var1;
   }

   public static void write(Skins3dISO88591 var0, Skins3dHelper_M var1, Skins3dHelper_T.o var2, float var3) {
      long var4 = 77800606286420L;
      long var6 = var4 ^ 102870885475249L;
      int var8 = (int)((var4 ^ 139642583679153L) >>> 48);
      long var9 = (var4 ^ 139642583679153L) << 16 >>> 16;
      var0.d[4] = var1.d;
      var0.D[4] = var1.w;
      var0.v[4] = var1.b;
      var0.d[5] = var1.q;
      var0.D[5] = var1.F;
      var0.v[5] = var1.o;
      var0.y[2] = Math.max(0.0F, var1.g);
      var0.y[3] = Math.max(0.0F, var1.Y);
      var0.y[4] = Math.max(0.0F, var1.H);
      var0.y[5] = Math.max(0.0F, var1.M);
      if (var1.V != 0.0F) {
         d(var0, var1.V, var2);
      }

      F(var0, var1, var2, var6);
      float var11 = var3 > 0.0F ? var3 * sink(var0, var2) : 0.0F;
      c((char)var8, var9, var0, var1, var2, var11);
   }

   private static void d(Skins3dISO88591 var0, float var1, Skins3dHelper_T.o var2) {
      float var3 = (float)(-Math.asin((double)Math.max(-0.9F, Math.min(0.9F, var1 / var2.hips()))));
      var0.v[1] = var0.v[1] + var3;
      float var4 = var2.hips() * (1.0F - (float)Math.cos((double)var3));
      var0.V[4] = var0.V[4] + var1;
      var0.V[5] = var0.V[5] + var1;
      var0.b[4] = var0.b[4] - var4;
      var0.b[5] = var0.b[5] - var4;
   }

   private static void F(Skins3dISO88591 var0, Skins3dHelper_M var1, Skins3dHelper_T.o var2, long var3) {
      long var5;
      boolean var7;
      int var10000;
      var5 = var3 ^ 80908985340934L;
      boolean var8 = true;
      a.rotationZYX(var0.v[1], var0.D[1], var0.d[1]).transform(A.set(0.0F, var2.hips(), 0.0F)).add(var0.V[1], var0.b[1], var0.F[1]);
      O.rotationZ(var1.U).rotateX(var1.y).rotateY(var1.m);
      var7 = false;
      float var11;
      var10000 = (var11 = var1.y - 0.0F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
      label45:
      if (!var7) {
         if ((var10000 == 0)) {
            float var12;
            var10000 = (var12 = var1.U - 0.0F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
            if (var7) {
               break label45;
            }

            if ((var10000 == 0)) {
               float var13;
               var10000 = (var13 = var1.m - 0.0F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
               if (var7) {
                  break label45;
               }

               if ((var10000 == 0)) {
                  var10000 = 0;
                  break label45;
               }
            }
         }

         var10000 = 1;
      }

      int var9 = var10000;
      var10000 = var9;
      if (!var7) {
         if ((var9) != 0) {
            X(var0, 1, A);
            X(var0, 0, A);
            X(var0, 2, A);
            X(var0, 3, A);
            L(var5, var0, 1, true, var0.d[1], var0.D[1], var0.v[1]);
         }

         var10000 = ((var2.rigidHead()) ? 1 : 0);
      }

      label32: {
         if ((var10000) != 0) {
            var0.d[0] = var0.d[1];
            if (var3 < 1L) {
               return;
            }

            var0.D[0] = var0.D[1];
            var0.v[0] = var0.v[1];
            if (!var7) {
               break label32;
            }
         }

         L(var5, var0, 0, (var9 != 0), var1.v, var1.L, var1.t);
      }

      L(var5, var0, 2, (var9 != 0), var1.s, var1.f, var1.e);
      L(var5, var0, 3, (var9 != 0), var1.n, var1.D, var1.X);
   }

   private static void L(long var0, Skins3dISO88591 var2, int var3, boolean var4, float var5, float var6, float var7) {
      if (!var4) {
         var2.d[var3] = var5;
         var2.D[var3] = var6;
         var2.v[var3] = var7;
      } else {
         dev.purxiy.features.skins3d.Skins3dHelper_C.angles(n.set(O).mul(a.rotationZYX(var7, var6, var5)), b);
         var2.d[var3] = b.x;
         var2.D[var3] = b.y;
         var2.v[var3] = b.z;
      }
   }

   private static void X(Skins3dISO88591 var0, int var1, Vector3f var2) {
      O.transform(y.set(var0.V[var1] - var2.x, var0.b[var1] - var2.y, var0.F[var1] - var2.z));
      var0.V[var1] = var2.x + y.x;
      var0.b[var1] = var2.y + y.y;
      var0.F[var1] = var2.z + y.z;
   }

   static float sink(Skins3dISO88591 var0, Skins3dHelper_T.o var1) {
      return var1.ground() - Math.max(lowest(var0, 4, var1), lowest(var0, 5, var1));
   }

   static float lowest(Skins3dISO88591 var0, int var1, Skins3dHelper_T.o var2) {
      float var3 = var0.y[var1];
      float var4 = (float)Math.cos((double)var3);
      float var5 = (float)Math.sin((double)var3);
      a.rotationZYX(var0.v[var1], var0.D[var1], var0.d[var1]);
      float var6 = Float.NEGATIVE_INFINITY;

      for (int var7 = 0; var7 < 2; var7++) {
         float var8 = var7 == 0 ? var2.toe() : var2.heel();
         a.transform(y.set(0.0F, var2.thigh() - var8 * var5 + var2.shin() * var4, var8 * var4 + var2.shin() * var5));
         var6 = Math.max(var6, y.y);
      }

      return var6 + var0.b[var1];
   }

   private static void c(char var0, long var1, Skins3dISO88591 var3, Skins3dHelper_M var4, Skins3dHelper_T.o var5, float var6) {
      int var10;
      float var13;
      label29: {
         var10 = (int)c;
         boolean var9 = false;
         float[] var10000 = var3.V;
         int var10001 = var10;
         if (!var9) {
            var3.V[var10] = var3.V[var10] + var4.C;
            float[] var12 = var3.b;
            var10001 = var10;
            if (var0 >= 0) {
               var3.b[var10] = var3.b[var10] + (var6 - var4.h);
               var3.F[var10] = var3.F[var10] + var4.u;
               if (var4.Z == 0.0F) {
                  var13 = var4.A;
                  if (var9) {
                     break label29;
                  }

                  if (var4.A == 0.0F) {
                     var13 = var4.x;
                     if (var9) {
                        break label29;
                     }

                     if (var4.x == 0.0F) {
                        return;
                     }
                  }
               }

               var3.d[var10] = var3.d[var10] + var4.x;
               var12 = var3.D;
               var10001 = var10;
            }

            var12[var10001] += var4.Z;
            var10000 = var3.v;
            var10001 = var10;
         }

         var10000[var10001] += var4.A;
         var13 = var5.ground();
      }

      float var11 = var13;
      a.rotationZYX(var3.v[var10], var3.D[var10], var3.d[var10]).transform(y.set(0.0F, var11, 0.0F));
      var3.V[var10] = var3.V[var10] + (0.0F - y.x);
      var3.b[var10] = var3.b[var10] + (var11 - y.y);
      var3.F[var10] = var3.F[var10] + (0.0F - y.z);
   }

   static {
      long var0 = 80614017875469L;
      long var10002 = 6977018840478006795L ^ var0;
      byte var10001 = -1;
      c = var10002;
   }

   public static record o(float w, float c, float v, float Q, float y, float N, boolean T) {
      public float leg() {
         return this.v + this.Q;
      }

      public static Skins3dHelper_T.o of(float[][] var0, Skins3dISO885912.Inner_o var1, boolean var2) {
         float var3 = Float.isNaN(var1.t) ? var1.r / 2.0F : var1.t;
         float var4 = 0.0F;
         float var5 = 0.0F;

         for (int var6 = 0; var6 < var1.p; var6++) {
            for (int var7 = 0; var7 < 4; var7++) {
               if (var1.coordinate(var6, var7, 1, 0.0F) > var1.r - 1.5F) {
                  float var8 = var1.coordinate(var6, var7, 2, 0.0F);
                  var4 = Math.min(var4, var8);
                  var5 = Math.max(var5, var8);
               }
            }
         }

         return new Skins3dHelper_T.o(var0[4][1], 24.0F, var3, var1.r - var3, var4, var5, var2);
      }

      public float hips() {
         return this.w;
      }

      public float ground() {
         return this.c;
      }

      public float thigh() {
         return this.v;
      }

      public float shin() {
         return this.Q;
      }

      public float toe() {
         return this.y;
      }

      public float heel() {
         return this.N;
      }

      public boolean rigidHead() {
         return this.T;
      }
   }
}
