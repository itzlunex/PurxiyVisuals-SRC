package dev.purxiy.features.mount;

import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class MountISO88591 {
   public float P;
   public float s;
   public float u;
   public float W;
   public float B;
   public float j;
   public float E;
   public float r;
   public float v;
   public float G;
   public float H;
   public float l;
   public float x;
   public final float[] p = new float[4];
   public final float[] L = new float[4];
   public float n;
   public float i;
   public final Matrix4f[] A = MountPipeline3.newParts();
   public final Matrix4f c = new Matrix4f();
   public final Matrix4f J = new Matrix4f();
   private final Matrix4f T = new Matrix4f();
   private final Vector3f Z = new Vector3f();
   private static final long[] a;
   private static final Integer[] b;

   public void compute(Matrix4fc var1, MountVehicles.w var2) {
      long var3 = 137160051825009L;
      long var10001 = var3 ^ 28245960112908L;
      int var5 = (int)((var3 ^ 28245960112908L) >>> 32);
      int var6 = (int)((var3 ^ 28245960112908L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var3 ^ 138867974131557L;
      long var10 = var3 ^ 135307642662532L;
      this.c.set(var1).rotateY((float)Math.toRadians((double)(-this.P)));
      this.c.rotateX(-this.s).rotateZ(this.u);
      if (var2.bike() && this.E != 0.0F) {
         this.c.rotateZ(-this.E);
      }

      if (this.r != 0.0F) {
         float var12 = var2.wheels()[2].center().z;
         float var13 = 0.0F;
         this.c.translate(0.0F, var13, var12).rotateX(-this.r).translate(0.0F, -var13, -var12);
      }

      this.J.set(this.c).translate(0.0F, this.j, 0.0F).translate(0.0F, 0.45F, 0.0F).rotateX(this.W).rotateZ(this.B).translate(0.0F, -0.45F, 0.0F);

      for (Matrix4f var15 : this.A) {
         var15.set(this.J);
      }

      MountVehicles.e var18 = var2.steer();
      MountVehicles.e var20 = var2.fork();
      MountVehicles.e var21 = var2.swing();
      if (var2.bike()) {
         Matrix4f var22 = this.A(new Matrix4f(this.J), var20 != null ? var20 : var18, this.G * (var20 != null ? var20.ratio() : 1.0F));
         if (var20 != null) {
            this.A[10].set(var22).translate(var20.axis().x * -this.L[0], var20.axis().y * -this.L[0], var20.axis().z * -this.L[0]);
         }

         if (var18 != null) {
            this.A(this.A[9].set(this.J), var18, this.G * var18.ratio());
         }

         this.R(var22, var2, 0, 0.0F, var10, true, var20);
         Matrix4f var16 = new Matrix4f(this.J);
         if (var21 != null) {
            this.A(var16, var21, this.l);
            this.A[11].set(var16);
         }

         this.R(var16, var2, 2, 0.0F, var10, false, null);
         this.I(var5, (short)var6, var22, var16, (short)var7);
      } else {
         if (var18 != null) {
            this.A(this.A[9].set(this.J), var18, this.v * var18.ratio());
         }

         for (int var23 = 0; var23 < 4; var23++) {
            this.R(this.c, var2, var23, var23 < 2 ? this.G : 0.0F, var10, false, null);
         }
      }

      if (var2.kind() == MountVehicles.k.g && var2.swing() != null) {
         this.A(this.A[15].set(this.J), var2.swing(), this.p[2] * var2.swing().ratio());
      }

      MountVehicles.e var24 = var2.crank();
      if (var24 != null) {
         this.A(this.A[12].set(this.J), var24, this.H);
         this.X(13, var24, var2, 0.0F, var8);
         this.X(14, var24, var2, (float) Math.PI, var8);
      }
   }

   private void I(int var1, short var2, Matrix4f var3, Matrix4f var4, short var5) {
      long var6 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      this.A[5].set(var3);
      this.A[a(23712, 5578878021952481906L ^ var6)].set(var4);
   }

   private void X(int var1, MountVehicles.e var2, MountVehicles.w var3, float var4, long var5) {
      Matrix4f var8;
      Vector3f var17;
      label24: {
         var8 = this.A[var1].set(this.J);
         boolean var7 = false;
         MountVehicles.w var10000 = var3;
         if (!var7) {
            if (var3.grip() == null) {
               var17 = new Vector3f(0.0F, 0.0F, 0.0F);
               break label24;
            }

            var10000 = var3;
         }

         var17 = var10000.grip();
      }

      Vector3f var9 = var17;
      float var10 = this.H;
      short var10001 = 8382;
      long var10002 = 1807982887572414982L ^ var5;
      float var11 = var1 == 13 ? var9.y : -var9.y;
      var10001 = 17210;
      var10002 = 8183199210289611139L ^ var5;
      float var12 = var1 == 13 ? var9.z : -var9.z;
      float var13 = (float)Math.cos((double)var10);
      float var14 = (float)Math.sin((double)var10);
      float var15 = var11 * var13 - var12 * var14 - var11;
      float var16 = var11 * var14 + var12 * var13 - var12;
      var8.translate(0.0F, var15, var16);
   }

   private void R(Matrix4f var1, MountVehicles.w var2, int var3, float var4, long var5, boolean var7, MountVehicles.e var8) {
      Matrix4f var15 = null;
      MountVehicles.t var10 = var2.wheels()[var3];
      byte var9 = 0;
      MountVehicles.t var10000 = var10;
      if ((var9 == 0)) {
         if (var10 == null) {
            return;
         }

         var10000 = var10;
      }

      Vector3f var11;
      float var10001;
      Vector3f var10002;
      label42: {
         var11 = var10000.center();
         int var14 = var9;
         Matrix4f var12 = this.A[1 + var3];
         Matrix4f var13 = this.A[5 + var3];
         if (var5 > 0L) {
            if ((var9 == 0)) {
               if (var8 != null) {
                  var12.set(var1)
                     .translate(var8.axis().x * -this.L[var3], var8.axis().y * -this.L[var3], var8.axis().z * -this.L[var3])
                     .translate(var11.x, var11.y, var11.z)
                     .rotate(this.p[var3], var10.axle().x, var10.axle().y, var10.axle().z)
                     .translate(-var11.x, -var11.y, -var11.z);
                  var13.set(var1).translate(var8.axis().x * -this.L[var3], var8.axis().y * -this.L[var3], var8.axis().z * -this.L[var3]);
                  return;
               }

               if (var5 < 0L) {
                  return;
               }

               var15 = var12.set(var1);
               var10001 = var11.x;
               var10002 = var11;
               if ((var9) != 0) {
                  break label42;
               }

               var15.translate(var11.x, var11.y + this.L[var3], var11.z);
            }

            float var16;
            var14 = (var16 = var4 - 0.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
         }

         if ((var14) != 0) {
            var12.rotateY(var4);
         }

         var13.set(var12);
         var12.rotate(this.p[var3], var10.axle().x, var10.axle().y, var10.axle().z);
         var12.translate(-var11.x, -var11.y, -var11.z);
         var15 = var13;
         var10001 = -var11.x;
         var10002 = var11;
      }

      var15.translate(var10001, -var10002.y, -var11.z);
   }

   private Matrix4f A(Matrix4f var1, MountVehicles.e var2, float var3) {
      Vector3f var4 = var2.pivot();
      Vector3f var5 = var2.axis();
      return var1.translate(var4.x, var4.y, var4.z).rotate(var3, var5.x, var5.y, var5.z).translate(-var4.x, -var4.y, -var4.z);
   }

   public Vector3f bodyPoint(float var1, float var2, float var3, Vector3f var4) {
      return this.J.transformPosition(var1, var2, var3, var4);
   }

   static {
      long var0 = 95103536788543L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "N\u001fÞ,ëyc¥y1£oÁU\u0080 K\u0091?\u0098%q|7";
      int var5 = "N\u001fÞ,ëyc¥y1£oÁU\u0080 K\u0091?\u0098%q|7".length();
      int var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (
               ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L
            )
            ^ var0;
         byte var10003 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      a = var6;
      b = new Integer[3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21677;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }
}
