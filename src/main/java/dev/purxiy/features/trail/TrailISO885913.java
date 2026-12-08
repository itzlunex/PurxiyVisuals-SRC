package dev.purxiy.features.trail;

final class TrailISO885913 {
   static final int Q;
   static final double M = 0.08;
   static final double k = 8.0;
   static final int p;
   private final double[] J = new double[2048];
   private final double[] U = new double[2048];
   private final double[] B = new double[2048];
   private final double[] X = new double[2048];
   private final double[] G = new double[2048];
   private final boolean[] T = new boolean[2048];
   private int e;
   private int R;
   private boolean Z;
   private double H;
   private double I;
   private double u;
   private double K;
   private static final long[] a;
   private static final Integer[] b;

   void follow(double var1, double var3, double var5, double var7) {
      long var9 = 68585477040804L;
      long var11 = var9 ^ 106323016293716L;
      long var13 = var9 ^ 59283430830583L;
      if (!this.Z) {
         this.Z = true;
         this.M(var1, var3, var5, var7);
         this.s(var1, var13, var3, var5, var7, 0.0, true);
      } else {
         double var15 = var1 - this.H;
         double var17 = var3 - this.I;
         double var19 = var5 - this.u;
         double var21 = Math.sqrt(var15 * var15 + var17 * var17 + var19 * var19);
         if (var21 > 8.0) {
            this.M(var1, var3, var5, var7);
            this.s(var1, var13, var3, var5, var7, this.odo(this.R - 1), true);
         } else {
            if (var21 > 1.0E-4) {
               this.M(var1, var3, var5, var7);
            }

            int var23 = this.p(this.R - 1, var11);
            double var24 = this.J[var23];
            double var26 = this.U[var23];
            double var28 = this.B[var23];
            double var30 = this.X[var23];
            double var32 = this.G[var23];
            double var34 = var1 - var24;
            double var36 = var3 - var26;
            double var38 = var5 - var28;
            double var40 = Math.sqrt(var34 * var34 + var36 * var36 + var38 * var38);
            if (!(var40 < 0.08)) {
               int var42 = (int)Math.min(var40 / 0.08, 96.0);
               double var43 = var42 == 96 ? var40 / (double)var42 : 0.08;

               for (int var45 = 1; var45 <= var42; var45++) {
                  double var46 = (double)var45 * var43 / var40;
                  this.s(
                     var24 + var34 * var46,
                     var13,
                     var26 + var36 * var46,
                     var28 + var38 * var46,
                     var30 + (var7 - var30) * var46,
                     var32 + (double)var45 * var43,
                     false
                  );
               }
            }
         }
      }
   }

   void trim(double var1, double var3) {
      long var5 = 98030711779440L;
      long var7 = var5 ^ 8774628689792L;

      while (this.R > 1 && var1 - this.X[this.p(1, var7)] > var3) {
         this.e = (this.e + 1) % 2048;
         this.R--;
      }
   }

   boolean visible(double var1, double var3) {
      return this.Z && var1 - this.K < var3;
   }

   void clear() {
      this.e = 0;
      this.R = 0;
      this.Z = false;
   }

   private void M(double var1, double var3, double var5, double var7) {
      this.H = var1;
      this.I = var3;
      this.u = var5;
      this.K = var7;
   }

   private void s(double var1, long var3, double var5, double var7, double var9, double var11, boolean var13) {
      long var14 = var3 ^ 93843933097123L;
      boolean var16 = false;
      int var10001 = 25181;
      long var10002 = 7195062219528558966L ^ var3;
      if (this.R == 2048) {
         var10001 = this.e + 1;
         short var19 = 5073;
         long var10003 = 4429524733992544505L ^ var3;
         this.e = var10001 % 2048;
         this.R--;
      }

      int var17 = this.p(this.R, var14);
      this.J[var17] = var1;
      this.U[var17] = var5;
      this.B[var17] = var7;
      this.X[var17] = var9;
      this.G[var17] = var11;
      this.T[var17] = var13 || this.R == 0;
      this.R++;
   }

   private int p(int var1, long var2) {
      int var10000 = this.e + var1;
      short var10001 = 5073;
      long var10002 = 4429431105680393306L ^ var2;
      return var10000 % 2048;
   }

   int count() {
      return this.R;
   }

   double x(int var1) {
      long var2 = 83878743276071L;
      long var4 = var2 ^ 20452765502935L;
      return this.J[this.p(var1, var4)];
   }

   double y(int var1) {
      long var2 = 4846896623305L;
      long var4 = var2 ^ 99759422298425L;
      return this.U[this.p(var1, var4)];
   }

   double z(int var1) {
      long var2 = 139016181792342L;
      long var4 = var2 ^ 35994900548006L;
      return this.B[this.p(var1, var4)];
   }

   double time(int var1) {
      long var2 = 72379071226676L;
      long var4 = var2 ^ 34117571089604L;
      return this.X[this.p(var1, var4)];
   }

   double odo(int var1) {
      long var2 = 23269438099263L;
      long var4 = var2 ^ 83538656852175L;
      return this.G[this.p(var1, var4)];
   }

   boolean runStart(int var1) {
      long var2 = 29584684942935L;
      long var4 = var2 ^ 75023243276711L;
      return this.T[this.p(var1, var4)];
   }

   boolean hasHead() {
      return this.Z;
   }

   double headX() {
      return this.H;
   }

   double headY() {
      return this.I;
   }

   double headZ() {
      return this.u;
   }

   double headTime() {
      return this.K;
   }

   double headOdo() {
      long var1 = 22556447135904L;
      long var3 = var1 ^ 81708940799824L;
      if (this.R == 0) {
         return 0.0;
      } else {
         int var5 = this.p(this.R - 1, var3);
         double var6 = this.H - this.J[var5];
         double var8 = this.I - this.U[var5];
         double var10 = this.u - this.B[var5];
         return this.G[var5] + Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
      }
   }

   static {
      long var0 = 104238175323533L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "¿Ù\u009cC²>}\u0087ÈXQÈ\u0001,>'";
      int var5 = "¿Ù\u009cC²>}\u0087ÈXQÈ\u0001,>'".length();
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
                     short var9 = 22544;
                     p = 96;
                     short var10 = 29421;
                     Q = 2048;
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var17;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "Èv\"ÃW\u0097Ï¨ÁìÏNûa_\u0019";
                  var5 = "Èv\"ÃW\u0097Ï¨ÁìÏNûa_\u0019".length();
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
