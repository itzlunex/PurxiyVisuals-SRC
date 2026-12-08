package dev.purxiy.features.home;

final class HomeHelper_R {
   private final int[] m = new int[512];
   private final float[] B = new float[256];
   private final float[] o = new float[256];

   HomeHelper_R(long var1) {
      int[] var3 = new int[256];
      int var4 = 0;

      while (var4 < 256) {
         var3[var4] = var4++;
      }

      long var9 = var1;

      for (int var6 = 255; var6 > 0; var6--) {
         var9 = mix(var9 + (long)var6);
         int var7 = Math.floorMod(var9, var6 + 1);
         int var8 = var3[var6];
         var3[var6] = var3[var7];
         var3[var7] = var8;
      }

      for (int var10 = 0; var10 < 512; var10++) {
         this.m[var10] = var3[var10 & 0xFF];
      }

      for (int var11 = 0; var11 < 256; var11++) {
         double var12 = (double)unit(mix(var1 * 31L + (long)var11)) * Math.PI * 2.0;
         this.B[var11] = (float)Math.cos(var12);
         this.o[var11] = (float)Math.sin(var12);
      }
   }

   float noise(float var1, float var2) {
      long var3 = 24402512288871L;
      long var10001 = var3 ^ 119556215438614L;
      int var5 = (int)((var3 ^ 119556215438614L) >>> 32);
      int var6 = (int)((var3 ^ 119556215438614L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      int var8 = U(var5, (short)var6, (short)var7, var1);
      int var9 = U(var5, (short)var6, (short)var7, var2);
      float var10 = var1 - (float)var8;
      float var11 = var2 - (float)var9;
      int var12 = var8 & 0xFF;
      int var13 = var9 & 0xFF;
      float var14 = z(var10);
      float var15 = z(var11);
      float var16 = this.D(this.m[var12 + this.m[var13]], var10, var11);
      float var17 = this.D(this.m[var12 + 1 + this.m[var13]], var10 - 1.0F, var11);
      float var18 = this.D(this.m[var12 + this.m[var13 + 1]], var10, var11 - 1.0F);
      float var19 = this.D(this.m[var12 + 1 + this.m[var13 + 1]], var10 - 1.0F, var11 - 1.0F);
      float var20 = var16 + var14 * (var17 - var16);
      float var21 = var18 + var14 * (var19 - var18);
      return (var20 + var15 * (var21 - var20)) * 1.41F;
   }

   float fbm(float var1, float var2, int var3) {
      float var4 = 0.0F;
      float var5 = 1.0F;
      float var6 = 0.0F;
      float var7 = 1.0F;

      for (int var8 = 0; var8 < var3; var8++) {
         var4 += this.noise(var1 * var7 + (float)var8 * 17.3F, var2 * var7 - (float)var8 * 9.1F) * var5;
         var6 += var5;
         var5 *= 0.5F;
         var7 *= 2.03F;
      }

      return var4 / var6;
   }

   private float D(int var1, float var2, float var3) {
      return this.B[var1] * var2 + this.o[var1] * var3;
   }

   private static float z(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   private static int U(int var0, short var1, short var2, float var3) {
      int var7 = (int)var3;
      boolean var6 = false;
      float var8;
      int var10000 = (var8 = var3 - (float)var7) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      if (!var6) {
         var10000 = var10000 < 0 ? var7 - 1 : var7;
      }

      return var10000;
   }

   static long mix(long var0) {
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return var0 ^ var0 >>> 31;
   }

   static float unit(long var0) {
      return (float)(mix(var0) >>> 40) / 1.6777216E7F;
   }

   static float hash(long var0, int var2, int var3, int var4, int var5) {
      return unit(
         var0 ^ (long)var2 * -7046029254386353131L ^ (long)var3 * -4417276706812531889L ^ (long)var4 * 1609587929392839161L ^ (long)var5 * 2870177450012600261L
      );
   }
}
