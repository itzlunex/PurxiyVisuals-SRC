package dev.purxiy.features.skins3d;

import java.util.random.RandomGenerator;

final class Skins3dISO885917 {
   static final int q;
   static final int h;
   private final RandomGenerator W;
   private long x;
   private long B = -1L;
   private long v = -400L;
   private boolean X;
   private static final long[] a;
   private static final Integer[] b;

   Skins3dISO885917(RandomGenerator var1) {
      this.W = var1;
   }

   boolean tick(int var1) {
      long var2 = 92315460116732L;
      long var4 = var2 ^ 112989781347959L;
      this.x++;
      boolean var6 = var1 <= 6;
      if (this.B < 0L) {
         this.X = var6;
         this.B = this.x + (long)(var6 ? this.N(30, 60) : this.s(var4));
      } else if (var6 != this.X) {
         this.X = var6;
         this.B = var6 ? Math.min(this.B, this.x + (long)this.N(30, 60)) : this.x + (long)this.s(var4);
      }

      if (this.x >= this.B && this.x - this.v >= 400L) {
         this.v = this.x;
         this.B = this.x + (long)(var6 ? this.N(600, 1000) : this.s(var4));
         return true;
      } else {
         return false;
      }
   }

   void reset() {
      this.x = 0L;
      this.B = -1L;
      this.v = -400L;
      this.X = false;
   }

   private int s(long var1) {
      short var10001 = 31469;
      long var10002 = 7009796872880405915L ^ var1;
      short var3 = 18660;
      long var10003 = 1367261168990064531L ^ var1;
      return this.N(3600, 6000);
   }

   private int N(int var1, int var2) {
      return this.W.nextInt(var1, var2 + 1);
   }

   static {
      long var0 = 1159029084742L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "P®½A-\u0011øj¿Ñþ_¹îw\u007f";
      int var5 = "P®½A-\u0011øj¿Ñþ_¹îw\u007f".length();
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
            long var17 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var17;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[4];
                     short var9 = 579;
                     h = 400;
                     short var10 = 3265;
                     q = 6;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var17;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "Ô²¯\u008bµØ\u008fF§tã¸z $.";
                  var5 = "Ô²¯\u008bµØ\u008fF§tã¸z $.".length();
                  var2 = 0;
            }

            int var12 = var2;
            var2 += 8;
            var7 = var4.substring(var12, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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

}
