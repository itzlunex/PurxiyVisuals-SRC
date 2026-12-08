package dev.purxiy.features.mount;

public final class MountHelper_L {
   private float O;
   private float g;
   private float J;
   private float b;
   private float W;
   private float F;
   private float i;
   private float o;
   private final float[] M = new float[4];
   private final float[] S = new float[4];
   private float c;
   private float B;

   public void reset(float var1) {
      this.O = this.g = Float.isFinite(var1) ? var1 : 0.0F;
      this.J = this.b = this.W = this.F = this.i = this.o = 0.0F;

      for (int var2 = 0; var2 < 4; var2++) {
         this.M[var2] = this.S[var2] = 0.0F;
      }

      this.c = this.B = 0.0F;
   }

   public void heading(float var1) {
      this.O = this.g = Float.isFinite(var1) ? var1 : 0.0F;
      this.J = this.b = 0.0F;
   }

   public void tick(float var1, double var2, double var4, float var6, boolean var7, boolean var8, MountVehicles.w var9) {
      long var10 = 62592228471561L;
      long var10001 = var10 ^ 2482096831261L;
      int var12 = (int)((var10 ^ 2482096831261L) >>> 32);
      int var13 = (int)((var10 ^ 2482096831261L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      if (Float.isFinite(var1) && !(var1 <= 0.0F)) {
         float var15 = Math.min(var1, 0.1F);
         this.g = this.O;
         this.b = this.J;
         this.F = this.W;
         this.B = this.c;
         System.arraycopy(this.M, 0, this.S, 0, 4);
         double var16 = Math.hypot(var2, var4);
         if (Double.isFinite(var16) && !(var16 > 8.0)) {
            this.W = Math.min(40.0F, (float)var16 / var15);
            double var18 = Math.toRadians((double)this.O);
            this.i = Math.clamp((float)(-Math.sin(var18) * var2 + Math.cos(var18) * var4), -40.0F * var15, 40.0F * var15);
            float var20 = var8 && Float.isFinite(var6) ? Math.clamp(var6, -1.0F, 1.0F) : 0.0F;
            this.J = this.J + (var20 - this.J) * (1.0F - (float)Math.exp((double)(-var15 * 11.0F)));
            if (Math.abs(this.J) < 1.0E-4F) {
               this.J = 0.0F;
            }

            float var21 = this.J * C(var9);
            this.o = (float)Math.atan(0.5 * Math.tan((double)var21));
            if (var7 && var8 && Math.abs(this.i) > 0.001F) {
               float var22 = Math.max(1.1F, N(var9, var12, var13, (char)var14));
               this.O = this.O - (float)Math.toDegrees((double)this.i * Math.cos((double)this.o) / (double)var22 * Math.tan((double)var21));
            }

            for (int var24 = 0; var24 < 4; var24++) {
               MountVehicles.t var23 = var9.wheels()[var24];
               if (var23 != null) {
                  this.M[var24] = W(this.M[var24] + this.i / var23.radius());
               }
            }

            if (var9.crank() != null) {
               this.c = W(this.c + this.i / var9.wheels()[2].radius() * var9.crank().ratio());
            }
         } else {
            this.W = this.i = 0.0F;
         }
      }
   }

   private static float N(MountVehicles.w var0, int var1, int var2, char var3) {
      boolean var6 = false;
      return var0.bike() ? var0.wheelbase() * 1.25F : Math.min(var0.wheelbase(), 2.75F);
   }

   private static float C(MountVehicles.w var0) {
      return (float)Math.toRadians((double)var0.turnAngle());
   }

   private static float W(float var0) {
      float var1 = (float) (Math.PI * 2);
      return var0 % var1;
   }

   public MountHelper_L.s input(float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2)) {
         double var3 = Math.toRadians((double)MountHelper_Q9.wrap(this.O - (float)Math.toDegrees((double)this.o) - var2));
         return new MountHelper_L.s((float)(-Math.sin(var3) * (double)var1), (float)(Math.cos(var3) * (double)var1));
      } else {
         return new MountHelper_L.s(0.0F, 0.0F);
      }
   }

   public float yaw(float var1) {
      return O(this.g, this.O, var1);
   }

   public float steering(float var1) {
      return O(this.b, this.J, var1);
   }

   public float speedKmh(float var1) {
      return O(this.F, this.W, var1) * 3.6F;
   }

   public float speed() {
      return this.W;
   }

   public float signedDistance() {
      return this.i;
   }

   public float spin(int var1, float var2) {
      long var3 = 77187113614353L;
      long var5 = var3 ^ 24700958497734L;
      return u(this.S[var1], var5, this.M[var1], var2);
   }

   public float crank(float var1) {
      long var2 = 87705264063961L;
      long var4 = var2 ^ 34638319559182L;
      return u(this.B, var4, this.c, var1);
   }

   public float angleRadians(MountVehicles.w var1, float var2) {
      return this.steering(var2) * (float)Math.toRadians((double)var1.steerVisual());
   }

   private static float O(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * Math.clamp(var2, 0.0F, 1.0F);
   }

   private static float u(float var0, long var1, float var3, float var4) {
      float var6 = (float) (Math.PI * 2);
      boolean var5 = false;
      float var7 = (var3 - var0) % var6;
      double var10000 = (double)var7;
      if (!var5) {
         if (var10000 > Math.PI) {
            var7 -= var6;
         }

         if (var5) {
            return var7;
         }

         var10000 = (double)var7;
      }

      if (var10000 < -Math.PI) {
         var7 += var6;
      }

      return var0 + var7 * Math.clamp(var4, 0.0F, 1.0F);
   }

   public static record s(float J, float b) {
      public float sideways() {
         return this.J;
      }

      public float forward() {
         return this.b;
      }
   }
}
