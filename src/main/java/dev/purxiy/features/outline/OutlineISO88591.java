package dev.purxiy.features.outline;

import java.util.Arrays;
import net.minecraft.class_238;
import net.minecraft.class_265;

final class OutlineISO88591 {
   final float[] D;
   final float[] J;
   final float E;
   final float R;
   final float C;
   final float I;
   final float O;
   final float b;
   private static class_265 P;
   private static OutlineISO88591 d;
   private static final long[] a;
   private static final Integer[] c;

   private OutlineISO88591(float[] var1, float[] var2, class_238 var3) {
      this.D = var1;
      this.J = var2;
      this.E = (float)var3.field_1323;
      this.R = (float)var3.field_1322;
      this.C = (float)var3.field_1321;
      this.I = (float)var3.field_1320;
      this.O = (float)var3.field_1325;
      this.b = (float)var3.field_1324;
   }

   static OutlineISO88591 of(class_265 var0) {
      int var0x = 0;
      long var1 = 90365093087232L;
      int var3 = (int)((var1 ^ 112434134734161L) >>> 48);
      long var4 = (var1 ^ 112434134734161L) << 16 >>> 16;
      long var6 = var1 ^ 125590243922502L;
      if (var0 == P) {
         return d;
      } else if (var0.method_1110()) {
         return null;
      } else {
         float[][] var8 = new float[][]{new float[72]};
         int[] var9 = new int[]{0};
         var0.method_1104((var5, var7, var9x, var11x, var13, var15) -> {
            long var17 = (long)var0x << 48 | var4 << 16 >>> 16;
            if (var9[0] + a(4007, 811406527150298884L ^ var17) > var8[0].length) {
               var8[0] = Arrays.copyOf(var8[0], var8[0].length * 2);
            }

            float[] var19 = var8[0];
            int var20 = var9[0];
            var19[var20] = (float)var5;
            var19[var20 + 1] = (float)var7;
            var19[var20 + 2] = (float)var9x;
            var19[var20 + 3] = (float)var11x;
            var19[var20 + 4] = (float)var13;
            var19[var20 + 5] = (float)var15;
            var9[0] += a(29753, 5864137468034280603L ^ var17);
         });
         float[][] var10 = new float[][]{new float[12]};
         int[] var11 = new int[]{0};
         var0.method_1089((var4x, var6x, var8x, var10x, var12x, var14) -> {
            int var10000 = var11[0];
            short var10001 = 29753;
            long var10002 = 5864123832808565644L ^ var6;
            if (var10000 + 6 > var10[0].length) {
               var10[0] = Arrays.copyOf(var10[0], var10[0].length * 2);
            }

            float[] var16 = var10[0];
            int var17 = var11[0];
            var16[var17] = (float)var4x;
            var16[var17 + 1] = (float)var6x;
            var16[var17 + 2] = (float)var8x;
            var16[var17 + 3] = (float)var10x;
            var16[var17 + 4] = (float)var12x;
            var16[var17 + 5] = (float)var14;
            int var18 = var11[0];
            short var10003 = 29753;
            long var10004 = 5864123832808565644L ^ var6;
            var11[0] = var18 + 6;
         });
         OutlineISO88591 var12 = new OutlineISO88591(Arrays.copyOf(var8[0], var9[0]), Arrays.copyOf(var10[0], var11[0]), var0.method_1107());
         if (d != null && d.sameAs(var12)) {
            var12 = d;
         }

         P = var0;
         d = var12;
         return var12;
      }
   }

   int edgeCount() {
      return this.D.length / 6;
   }

   int boxCount() {
      return this.J.length / 6;
   }

   float sizeX() {
      return this.I - this.E;
   }

   float sizeY() {
      return this.O - this.R;
   }

   float sizeZ() {
      return this.b - this.C;
   }

   boolean sameAs(OutlineISO88591 var1) {
      return var1 == this || var1 != null && Arrays.equals(this.D, var1.D) && Arrays.equals(this.J, var1.J);
   }

   static {
      long var0 = 113902008554160L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "\u001fÀñ/\u0017\u0010ã|íÜ\"ÖÄ\u0017\u0018ã";
      int var5 = "\u001fÀñ/\u0017\u0010ã|íÜ\"ÖÄ\u0017\u0018ã".length();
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
      c = new Integer[2];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17907;
      if (c[var3] == null) {
         c[var3] = (int)(a[var3] ^ var1);
      }

      return c[var3];
   }
}
