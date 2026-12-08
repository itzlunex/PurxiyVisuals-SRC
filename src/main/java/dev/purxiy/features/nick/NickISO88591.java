package dev.purxiy.features.nick;

record NickISO88591(int h, int Y, int G) {
   static final int X = 1;
   static final int R;
   static final int v;
   static final int W;
   static final int j;
   static final int H;

   static NickISO88591 color(int var0) {
      return new NickISO88591(var0, 0, 31);
   }

   NickISO88591 with(int var1) {
      return new NickISO88591(this.h, this.Y | var1, this.G & ~var1);
   }

   boolean has(int var1) {
      return (this.Y & var1) != 0;
   }

   boolean clears(int var1) {
      return (this.G & var1) != 0;
   }

   public int rgb() {
      return this.h;
   }

   public int on() {
      return this.Y;
   }

   public int off() {
      return this.G;
   }

   static {
      long var1 = 93533007842720L;
      long[] var0 = new long[5];
      int var4 = 0;
      String var5 = "â\u0097{EYµ\r¤s´ò\u0096Yµ\r¢øÙÉIYµ\r°";
      int var6 = "â\u0097{EYµ\r¤s´ò\u0096Yµ\r¢øÙÉIYµ\r°".length();
      int var3 = 0;

      label20:
      while (true) {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var0;
         var10001 = var4++;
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
            long var13 = var10002 ^ var1;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var3 >= var6) {
                     W = (int)var0[3];
                     j = (int)var0[2];
                     H = (int)var0[4];
                     v = (int)var0[0];
                     R = (int)var0[1];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var3 < var6) {
                     continue label20;
                  }

                  var5 = "6Í{ZYµ\r¨&\u0089\u0087ðYµ\r¿";
                  var6 = "6Í{ZYµ\r¨&\u0089\u0087ðYµ\r¿".length();
                  var3 = 0;
            }

            int var10 = var3;
            var3 += 8;
            var7 = var5.substring(var10, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var0;
            var10001 = var4++;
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
