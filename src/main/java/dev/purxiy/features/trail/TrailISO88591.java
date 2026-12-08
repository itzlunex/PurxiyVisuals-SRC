package dev.purxiy.features.trail;

final class TrailISO88591 {
   final TrailISO885913 j = new TrailISO885913();
   final TrailHelper_D b = new TrailHelper_D();
   private float g;
   private double z;
   private double C;
   private double s;
   private boolean J;
   private float A;
   private int E;
   boolean T;
   private double N = Double.NaN;
   private static final long[] a;
   private static final Integer[] c;

   TrailISO88591(int var1) {
      this.E = var1 * 625341585 | 1;
   }

   void follow(double var1, double var3, double var5, double var7, float var9, TrailStyle var10, int[] var11, float var12, float var13) {
      long var14 = 83609032064648L;
      long var10001 = var14 ^ 133733853850779L;
      int var16 = (int)((var14 ^ 133733853850779L) >>> 32);
      int var17 = (int)((var14 ^ 133733853850779L) << 32 >>> 48);
      int var18 = (int)(var10001 << 48 >>> 48);
      if (this.J && var9 > 0.0F) {
         double var19 = var1 - this.z;
         double var21 = var3 - this.C;
         double var23 = var5 - this.s;
         float var25 = (float)Math.sqrt(var19 * var19 + var21 * var21 + var23 * var23);
         float var26 = (double)var25 > 8.0 ? 0.0F : var25 / var9;
         this.g = this.g + (var26 - this.g) * (1.0F - (float)Math.exp((double)(-var9 * 10.0F)));
      }

      double var27 = this.J ? this.z : var1;
      double var28 = this.J ? this.C : var3;
      double var29 = this.J ? this.s : var5;
      this.J = true;
      this.z = var1;
      this.C = var3;
      this.s = var5;
      this.j.follow(var1, var3, var5, var7);
      this.j.trim(var7, (double)var13);
      this.b.update(var9);
      if (var9 > 0.0F && var10 == TrailStyle.T) {
         this.q(var16, var27, var28, var29, var1, var3, var5, var17, (short)var18, var9, var11, var12, var13);
      }
   }

   double ground(boolean var1, double var2, double var4) {
      if (var1 || Double.isNaN(this.N)) {
         this.N = var1 ? var2 : var4;
      } else if (var4 < this.N) {
         this.N = var4;
      }

      float var6 = TrailISO885912.smoothstep(1.3F, 2.6F, (float)(var4 - this.N));
      return this.N + (var4 - this.N) * (double)var6;
   }

   void idle(double var1, float var3, float var4) {
      this.j.trim(var1, (double)var4);
      this.b.update(var3);
      this.J = false;
      this.g = 0.0F;
   }

   boolean finished(double var1, float var3) {
      return !this.j.visible(var1, (double)var3) && this.b.count() == 0;
   }

   void clear() {
      this.j.clear();
      this.b.clear();
      this.J = false;
      this.g = 0.0F;
      this.A = 0.0F;
      this.N = Double.NaN;
   }

   float speed() {
      return this.g;
   }

   private void q(
      int var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      int var14,
      short var15,
      float var16,
      int[] var17,
      float var18,
      float var19
   ) {
      long var20 = (long)var1 << 32 | (long)var14 << 48 >>> 32 | (long)var15 << 48 >>> 48;
      long var22 = var20 ^ 87630282140383L;
      long var24 = var20 ^ 111703629039627L;
      float var27 = Math.min(this.g, 12.0F);
      boolean var26 = false;
      float var10000 = var27;
      if (!var26) {
         if (var27 < 0.4F) {
            return;
         }

         this.A += var27 * 6.5F * var16;
         var10000 = this.A;
      }

      int var28 = Math.min((int)var10000, a(20346, 496968296452161941L ^ var20));
      this.A = this.A - (float)((int)this.A);
      int var29 = 0;

      while (var29 < var28) {
         float var30 = this.p(var22);
         double var31 = var2 + (var8 - var2) * (double)var30;
         double var33 = var4 + (var10 - var4) * (double)var30;
         double var35 = var6 + (var12 - var6) * (double)var30;
         float var37 = this.p(var22) * (float) (Math.PI * 2);
         float var38 = (float)Math.sqrt((double)this.p(var22)) * 0.3F * var18;
         float var39 = this.p(var22);
         var39 = var39 * var39 * 1.05F * var18;
         float var40 = (0.09F + 0.07F * this.p(var22) * this.p(var22)) * var18;
         float var41 = 0.22F;
         this.b
            .spawn(
               var31 + Math.cos((double)var37) * (double)var38,
               var33 + 0.05 + (double)var39,
               var35 + Math.sin((double)var37) * (double)var38,
               (this.p(var22) - 0.5F) * var41,
               0.12F + 0.22F * this.p(var22),
               (this.p(var22) - 0.5F) * var41,
               0.04F + 0.08F * this.p(var22),
               (0.6F + 0.5F * this.p(var22)) * var19,
               var40,
               this.p(var22),
               this.U(var17, var24)
            );
         var29++;
         if (var26) {
            break;
         }
      }
   }

   private int U(int[] var1, long var2) {
      long var4;
      int var16;
      label24: {
         var4 = var2 ^ 46364255298260L;
         float var7 = this.p(var4);
         boolean var6 = false;
         float var10000 = var7;
         if (!var6) {
            float var17;
            var16 = (var17 = var7 - 0.42F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
            if (var2 < 1L) {
               break label24;
            }

            if (var16 < 0) {
               var16 = var1[0];
               break label24;
            }

            var10000 = var7;
         }

         float var18;
         var16 = (var18 = var10000 - 0.8F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
         if (!var6) {
            var16 = var16 < 0 ? var1[1] : var1[2];
         }
      }

      int var8 = var16;
      float var9 = this.p(var4) * this.p(var4) * 0.4F;
      int var10 = var8 >> a(25371, 636761603958679025L ^ var2) & a(17622, 8189189611911938611L ^ var2);
      int var11 = var8 >> a(26020, 7510419063037633347L ^ var2) & a(28914, 3725495200967243280L ^ var2);
      int var12 = var8 & a(28914, 3725495200967243280L ^ var2);
      var10 += (int)((float)(a(28914, 3725495200967243280L ^ var2) - var10) * var9);
      var11 += (int)((float)(a(28914, 3725495200967243280L ^ var2) - var11) * var9);
      var12 += (int)((float)(a(28914, 3725495200967243280L ^ var2) - var12) * var9);
      return var10 << a(32154, 6259493442571221884L ^ var2) | var11 << a(26020, 7510419063037633347L ^ var2) | var12;
   }

   private float p(long var1) {
      int var3 = this.E;
      var3 ^= var3 << a(16456, 6388452240184386684L ^ var1);
      var3 ^= var3 >>> a(25686, 1931473182594793571L ^ var1);
      var3 ^= var3 << 5;
      this.E = var3;
      return (float)(var3 >>> a(4821, 4177037582650308322L ^ var1)) / 1.6777216E7F;
   }

   static {
      long var0 = 12363110063594L;
      long[] var6 = new long[9];
      int var3 = 0;
      String var4 = "\u009d\u0083\u0006½ÿ\u00871\u001d\u0000Óc¹\u00860SÌ'\u008c\u0098äaÞ\u0081W\u00057\u001du$¢%TÌ\u0088ÞÜCÌ<\u009e\u0084|Çxã:$¹\"½®\u0007<\u001c\u008et";
      int var5 = "\u009d\u0083\u0006½ÿ\u00871\u001d\u0000Óc¹\u00860SÌ'\u008c\u0098äaÞ\u0081W\u00057\u001du$¢%TÌ\u0088ÞÜCÌ<\u009e\u0084|Çxã:$¹\"½®\u0007<\u001c\u008et"
         .length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     a = var6;
                     c = new Integer[9];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "Ñáµì5À\u0085>Lè\u00889w\u0004¢\u0013";
                  var5 = "Ñáµì5À\u0085>Lè\u00889w\u0004¢\u0013".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23802;
      if (c[var3] == null) {
         c[var3] = (int)(a[var3] ^ var1);
      }

      return c[var3];
   }
}
