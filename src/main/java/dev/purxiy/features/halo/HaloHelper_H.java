package dev.purxiy.features.halo;

import org.joml.Vector3f;

final class HaloHelper_H {
   static final float Y = 4.0F;
   private static final float s = 9.0F;
   private float S = 9.0F;
   private static final float R = 1.0F;
   private static final float D = 0.55F;
   private float E;
   private float y = -1.0F;
   private float g;
   private float q;
   private float p;
   private float K;
   private final Vector3f r = new Vector3f(0.0F, 1.0F, 0.0F);
   private final Vector3f u = new Vector3f();
   private final Vector3f V = new Vector3f();
   private boolean A;
   private float f;
   private float z;
   private float Q;
   private float v;
   private boolean W;
   private int h;
   private float G;
   private double L;
   private double X;
   private double b;
   private boolean J;
   private float O;
   private float T;
   private final Vector3f H = new Vector3f();
   private final Vector3f t = new Vector3f();
   private final Vector3f d = new Vector3f();

   float time() {
      return this.E;
   }

   float presence() {
      return this.g;
   }

   boolean visible() {
      return this.g > 0.0F;
   }

   void update(float var1, boolean var2, HaloISO885913 var3, double var4, double var6, double var8, float var10, boolean var11) {
      long var12 = 82663024230931L;
      long var14 = (var12 ^ 129027801444789L) >>> 8;
      int var16 = (int)((var12 ^ 129027801444789L) << 56 >>> 56);
      long var17 = var12 ^ 81193855626493L;
      var1 = Math.clamp(var1, 0.0F, 0.1F);
      this.E = this.y >= 0.0F ? this.y : this.E + var1;
      boolean var19 = var3 != null && var3.x;
      float var20 = this.g;
      if (var2 && !var19) {
         this.g = Math.min(1.0F, this.g + var1 / 1.0F);
      } else if (!var19) {
         this.g = Math.max(0.0F, this.g - var1 / 0.55F);
      }

      if (var20 < 1.0F && this.g >= 1.0F) {
         this.q = 1.0F;
      }

      this.q = Math.max(0.0F, this.q - var1 / 0.9F);
      this.p = Math.max(0.0F, this.p - var1 / 1.1F);
      this.K = this.K + var1 * (0.1F + 5.0F * this.p * this.p);
      if (var19) {
         this.G += var1;
         if (this.G > 1.8F) {
            this.g = 0.0F;
         }
      } else {
         this.G = 0.0F;
      }

      if (var3 == null) {
         this.A = false;
         this.J = false;
      } else {
         this.t(var1, var4, var6, var8, var17);
         if (var3.Z && !this.W) {
            float var21 = (this.h++ & 1) == 0 ? 1.0F : -1.0F;
            this.Q += 2.0F * var21;
            this.v = this.v + 1.4F * (this.h % 3 == 0 ? -var21 : var21);
         }

         this.W = var3.Z;
         int var32 = Math.max(1, (int)Math.ceil((double)(var1 / 0.008333334F)));
         float var22 = var1 / (float)var32;
         float var23 = 16.3F;
         float var24 = 0.18F;

         for (int var25 = 0; var25 < var32; var25++) {
            this.Q = this.Q + (-var23 * var23 * this.f - 2.0F * var24 * var23 * this.Q) * var22;
            this.v = this.v + (-var23 * var23 * this.z - 2.0F * var24 * var23 * this.v) * var22;
            this.f = this.f + this.Q * var22;
            this.z = this.z + this.v * var22;
         }

         this.G(var3, var14, (byte)var16, var10, var11);
         if (!this.A) {
            this.r.set(this.V);
            this.u.zero();
            this.A = true;
         } else {
            float var33 = 11.0F;
            float var26 = 0.55F;

            for (int var27 = 0; var27 < var32; var27++) {
               float var28 = var33 * var33 * (this.V.x - this.r.x) - 2.0F * var26 * var33 * this.u.x;
               float var29 = var33 * var33 * (this.V.y - this.r.y) - 2.0F * var26 * var33 * this.u.y;
               float var30 = var33 * var33 * (this.V.z - this.r.z) - 2.0F * var26 * var33 * this.u.z;
               this.u.add(var28 * var22, var29 * var22, var30 * var22);
               this.r.add(this.u.x * var22, this.u.y * var22, this.u.z * var22);
            }

            if (this.r.lengthSquared() < 1.0E-6F) {
               this.r.set(this.V);
            }

            this.r.normalize();
         }
      }
   }

   private void G(HaloISO885913 var1, long var2, byte var4, float var5, boolean var6) {
      float var28 = 0.0F;
      float var29 = 0.0F;
      byte var9;
      float var10;
      float var11;
      float var12;
      label116: {
         HaloISO885913 var25;
         label115: {
            long var7 = var2 << 8 | (long)var4 << 56 >>> 56;
            var10 = 0.0F;
            var11 = 1.0F;
            var9 = 0;
            var12 = 0.0F;
            if (var9 == 0) {
               var25 = var1;
               if (var4 <= 0) {
                  if (!var1.n) {
                     var25 = var1;
                     if (var9 != 0) {
                        break label115;
                     }

                     if (!var1.W) {
                        break label116;
                     }
                  }

                  var10 = var1.J;
                  var25 = var1;
               }

               var11 = var25.j;
            }

            var25 = var1;
         }

         var12 = var25.o;
      }

      float var30;
      label103: {
         label102: {
            HaloISO885913 var10001 = var1;
            if (var9 == 0) {
               if (var1.l) {
                  break label102;
               }

               var10001 = var1;
            }

            if (!var10001.c) {
               var30 = 1.0F;
               break label103;
            }
         }

         var30 = 0.35F;
      }

      Vector3f var14;
      label119: {
         float var13 = var5 * var30;
         int var26 = var9;
         var14 = this.V.set(var10 + (var1.f - var10) * var13, var11 + (var1.a - var11) * var13, var12 + (var1.w - var12) * var13);
         if (var4 <= 0) {
            if (var9 != 0 || var2 < 1L) {
               break label119;
            }

            float var33;
            var26 = (var33 = var14.lengthSquared() - 1.0E-4F) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1);
         }

         if (var26 < 0) {
            var14.set(var10, var11, var12);
         }

         var14.normalize();
      }

      Vector3f var15;
      Vector3f var27;
      label84: {
         label121: {
            var15 = this.H.set(var1.K, var1.M, var1.r);
            if (var2 > 1L) {
               var27 = var15.sub(var14.x * var15.dot(var14), var14.y * var15.dot(var14), var14.z * var15.dot(var14));
               if (var9 != 0) {
                  break label84;
               }

               if (var4 >= 0) {
                  break label121;
               }
            }

            if (var15.lengthSquared() < 1.0E-4F) {
               var15.set(1.0F, 0.0F, 0.0F);
            }

            var15.normalize();
         }

         var27 = var14.cross(var15, this.t).normalize();
      }

      Vector3f var16;
      float var17;
      float var18;
      var16 = var27;
      var17 = (float)Math.sqrt((double)(this.O * this.O + this.T * this.T));
      var18 = Math.min(var17 * 0.035F, 0.14F);
      var28 = var17;
      label75:
      if (var9 == 0) {
         var30 = 0.001F;
         if (var2 > 0L) {
            if (!(var17 > 0.001F)) {
               var28 = 0.0F;
               break label75;
            }

            var28 = -this.O;
            var30 = var17;
         }

         var28 /= var30;
      }

      float var19;
      var19 = var28;
      var29 = var17;
      label68:
      if (var9 == 0) {
         var30 = 0.001F;
         if (var2 >= 0L) {
            if (!(var17 > 0.001F)) {
               var29 = 0.0F;
               break label68;
            }

            var29 = -this.T;
            var30 = var17;
         }

         var29 /= var30;
      }

      float var20 = var29;
      float var21 = var6 ? 0.022F * (float)Math.sin((double)(this.E * 0.83F)) : 0.0F;
      float var22 = var6 ? 0.018F * (float)Math.sin((double)(this.E * 0.61F + 1.7F)) : 0.0F;
      float var23 = this.f + var21;
      float var24 = this.z + var22;
      var14.add(var15.x * var23 + var16.x * var24 + var19 * var18, var15.y * var23 + var16.y * var24, var15.z * var23 + var16.z * var24 + var20 * var18)
         .normalize();
   }

   private void t(float var1, double var2, double var4, double var6, long var8) {
      boolean var10 = false;
      if (var8 > 0L) {
         label34: {
            int var10000 = ((this.J) ? 1 : 0);
            if (var8 >= 1L) {
               if (!this.J) {
                  break label34;
               }

               float var17;
               var10000 = (var17 = var1 - 0.0F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
            }

            if (var10000 > 0) {
               double var11 = var2 - this.L;
               var10000 = 0;
               double var13 = var6 - this.b;
               if (var8 >= 1L) {
                  this.L = var2;
                  if (false) {
                     return;
                  }

                  this.X = var4;
                  if (var8 < 0L) {
                     return;
                  }

                  this.b = var6;
                  double var18;
                  var10000 = (var18 = var11 * var11 + var13 * var13 - 4.0) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
               }

               if (var10000 <= 0) {
                  float var15 = 1.0F - (float)Math.exp((double)(-var1 * 6.0F));
                  this.O = this.O + ((float)(var11 / (double)var1) - this.O) * var15;
                  this.T = this.T + ((float)(var13 / (double)var1) - this.T) * var15;
                  return;
               }

               this.O = this.T = 0.0F;
               return;
            }
         }

         this.J = true;
         this.L = var2;
         this.X = var4;
         this.b = var6;
         this.O = this.T = 0.0F;
      }
   }

   float place(HaloISO885913 var1, HaloDesign var2, float var3, float var4, boolean var5, HaloISO885912.s var6, HaloISO885912.Inner_c var7) {
      Vector3f var8 = this.d.set(this.r);
      Vector3f var9 = this.H.set(var1.K, var1.M, var1.r);
      var9.sub(var8.x * var9.dot(var8), var8.y * var9.dot(var8), var8.z * var9.dot(var8));
      if (var9.lengthSquared() < 1.0E-4F) {
         var9.set(Math.abs(var8.x) < 0.9F ? 1.0F : 0.0F, Math.abs(var8.x) < 0.9F ? 0.0F : 1.0F, 0.0F);
         var9.sub(var8.x * var9.dot(var8), var8.y * var9.dot(var8), var8.z * var9.dot(var8));
      }

      var9.normalize();
      Vector3f var10 = var8.cross(var9, this.t).normalize();
      float var11 = (float)Math.toRadians((double)this.S);
      float var12 = (float)Math.cos((double)var11);
      float var13 = (float)Math.sin((double)var11);
      float var14 = var8.x * var12 - var9.x * var13;
      float var15 = var8.y * var12 - var9.y * var13;
      float var16 = var8.z * var12 - var9.z * var13;
      var9.set(var9.x * var12 + var8.x * var13, var9.y * var12 + var8.y * var13, var9.z * var12 + var8.z * var13);
      var8.set(var14, var15, var16);
      if (var2.Q != 0.0F) {
         var11 = (float)Math.toRadians((double)var2.Q);
         var12 = (float)Math.cos((double)var11);
         var13 = (float)Math.sin((double)var11);
         var14 = var8.x * var12 + var10.x * var13;
         var15 = var8.y * var12 + var10.y * var13;
         var16 = var8.z * var12 + var10.z * var13;
         var10.set(var10.x * var12 - var8.x * var13, var10.y * var12 - var8.y * var13, var10.z * var12 - var8.z * var13);
         var8.set(var14, var15, var16);
      }

      var7.u = var3 * Math.clamp(var1.s * 1.12F / 5.2F, 1.0F, 1.45F);
      var11 = var5
         ? 0.45F * (0.5F + 0.5F * (float)Math.sin((double)(this.E * 1.55F))) + 0.1F * (0.5F + 0.5F * (float)Math.sin((double)(this.E * 2.9F + 1.3F)))
         : 0.0F;
      var12 = 4.0F * var4 + (0.5F + var2.n) * var7.u + var11;
      var13 = var1.reach(var8.x, var8.y, var8.z) + var12 * var1.y;
      var14 = var1.N + var8.x * var13;
      var15 = var1.g + var8.y * var13;
      var16 = var1.p + var8.z * var13;
      float var17 = 1.0F;
      if (this.G > 0.0F) {
         float var18 = Math.min(1.0F, this.G / 1.6F);
         var15 += (1.0F - (1.0F - var18) * (1.0F - var18)) * 15.0F * var1.y;
         var17 = 1.0F - HaloISO885912.smooth(0.7F, 1.7F, this.G);
      }

      var6.U = var14;
      var6.c = var15;
      var6.y = var16;
      var6.basis(var9.x, var9.y, var9.z, var8.x, var8.y, var8.z, var10.x, var10.y, var10.z);
      var6.i = var1.y;
      var6.a = this.K;
      var7.J = this.E;
      var7.T = this.g;
      var7.N = this.q;
      var7.v = this.p;
      return var17;
   }

   void leanBack(float var1) {
      this.S = var1;
   }

   void flourish() {
      this.p = 1.0F;
   }

   void shiver() {
      this.Q += 2.0F;
      this.v--;
   }

   void appear() {
      this.g = 0.0F;
   }

   void freeze(float var1) {
      this.y = var1;
      if (var1 >= 0.0F) {
         this.E = var1;
      }
   }
}
