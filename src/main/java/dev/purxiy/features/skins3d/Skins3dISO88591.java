package dev.purxiy.features.skins3d;

import java.util.Arrays;

public final class Skins3dISO88591 {
   public static final int u = 0;
   public static final int C = 1;
   public static final int f;
   public static final int E;
   public static final int n;
   public static final int S;
   public static final int K;
   public static final int a;
   public final float[] V = new float[7];
   public final float[] b = new float[7];
   public final float[] F = new float[7];
   public final float[] d = new float[7];
   public final float[] D = new float[7];
   public final float[] v = new float[7];
   public final float[] N = new float[7];
   public final float[] z = new float[7];
   public final float[] x = new float[7];
   public final float[] y = new float[7];

   public Skins3dISO88591() {
      Arrays.fill(this.N, 1.0F);
      Arrays.fill(this.z, 1.0F);
      Arrays.fill(this.x, 1.0F);
   }

   public static Skins3dISO88591 rest(float[][] var0) {
      Skins3dISO88591 var1 = new Skins3dISO88591();

      for (int var2 = 0; var2 < 6; var2++) {
         var1.V[var2] = var0[var2][0];
         var1.b[var2] = var0[var2][1];
         var1.F[var2] = var0[var2][2];
      }

      return var1;
   }

   public Skins3dISO88591 set(Skins3dISO88591 var1) {
      System.arraycopy(var1.V, 0, this.V, 0, 7);
      System.arraycopy(var1.b, 0, this.b, 0, 7);
      System.arraycopy(var1.F, 0, this.F, 0, 7);
      System.arraycopy(var1.d, 0, this.d, 0, 7);
      System.arraycopy(var1.D, 0, this.D, 0, 7);
      System.arraycopy(var1.v, 0, this.v, 0, 7);
      System.arraycopy(var1.N, 0, this.N, 0, 7);
      System.arraycopy(var1.z, 0, this.z, 0, 7);
      System.arraycopy(var1.x, 0, this.x, 0, 7);
      System.arraycopy(var1.y, 0, this.y, 0, 7);
      return this;
   }

   public boolean finite() {
      for (int var1 = 0; var1 < 7; var1++) {
         float var2 = this.V[var1]
            + this.b[var1]
            + this.F[var1]
            + this.d[var1]
            + this.D[var1]
            + this.v[var1]
            + this.N[var1]
            + this.z[var1]
            + this.x[var1]
            + this.y[var1];
         if (!Float.isFinite(var2)) {
            return false;
         }
      }

      return true;
   }

   static {
      long var1 = 129060567281014L;
      long[] var0 = new long[6];
      int var4 = 0;
      String var5 = "÷À\u001f¦ADmrh¡ÏvADmqÿ\u0007ÍÅADmt¦ `\u009eADmp";
      int var6 = "÷À\u001f¦ADmrh¡ÏvADmqÿ\u0007ÍÅADmt¦ `\u009eADmp".length();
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
                     K = (int)var0[3];
                     f = (int)var0[2];
                     a = (int)var0[1];
                     E = (int)var0[5];
                     n = (int)var0[0];
                     S = (int)var0[4];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var3 < var6) {
                     continue label20;
                  }

                  var5 = " ñm\u001dADmsç \u0082»ADmu";
                  var6 = " ñm\u001dADmsç \u0082»ADmu".length();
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
