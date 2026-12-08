package dev.purxiy.features.home;

import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryUtil;

final class HomeISO88591 {
   static final int R;
   static final int k;
   static final int W;
   static final int f;
   static final int S;
   static final int D;
   static final int h;
   static final int n;
   static final int z;
   static final int u;
   static final int s = 0;
   static final int c = 1;
   static final int G;
   static final int q;
   static final int V;
   static final int K;
   private static final int[][] B;
   private static final int[][][] P;
   private static final float[][] t;
   static final float[] E;
   private static final float[] p;
   private ByteBuffer m;
   private int F;
   private static final long[] a;
   private static final Integer[] b;

   HomeISO88591(int var1) {
      this.m = MemoryUtil.memAlloc(Math.max(64, var1) * 4 * 40);
   }

   void reset() {
      this.F = 0;
   }

   int vertices() {
      return this.F;
   }

   int quads() {
      return this.F / 4;
   }

   ByteBuffer data() {
      return this.m.slice(0, this.F * 40);
   }

   void free() {
      if (this.m != null) {
         MemoryUtil.memFree(this.m);
         this.m = null;
      }
   }

   private void z(int var1, int var2, char var3, char var4) {
      long var5 = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      int var8 = (this.F + var1) * a(23410, 6918289903064049686L ^ var5);
      boolean var7 = false;
      int var10000 = var8;
      if (!var7) {
         if (var8 <= this.m.capacity()) {
            return;
         }

         var10000 = this.m.capacity();
      }

      int var9 = var10000;

      while (var9 < var8) {
         boolean var10 = var7;
         if (var3 >= 0) {
            if (var7) {
               return;
            }

            var9 *= 2;
            var10 = var7;
         }

         if (var10) {
            break;
         }
      }

      if (var4 > 0) {
         this.m = MemoryUtil.memRealloc(this.m, var9);
      }
   }

   void vertex(float var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9, float var10, float var11) {
      long var12 = 39341734729626L;
      long var10001 = var12 ^ 47005440932145L;
      int var14 = (int)((var12 ^ 47005440932145L) >>> 32);
      int var15 = (int)((var12 ^ 47005440932145L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      this.z(1, var14, (char)var15, (char)var16);
      int var17 = this.F * 40;
      ByteBuffer var18 = this.m;
      var18.putFloat(var17, var1).putFloat(var17 + 4, var2).putFloat(var17 + 8, var3);
      var18.putFloat(var17 + 12, var4).putFloat(var17 + 16, var5);
      var18.put(var17 + 20, (byte)(var6 >> 16)).put(var17 + 21, (byte)(var6 >> 8)).put(var17 + 22, (byte)var6).put(var17 + 23, (byte)var7);
      var18.putFloat(var17 + 24, var8).putFloat(var17 + 28, var9).putFloat(var17 + 32, var10).putFloat(var17 + 36, var11);
      this.F++;
   }

   void face(
      int var1, int var2, int var3, int var4, float[] var5, int var6, boolean var7, HomeISO88591.y var8, int var9, float var10, float var11, float var12, float var13
   ) {
      long var14 = 50870547552885L;
      long var10001 = var14 ^ 43170871047390L;
      int var16 = (int)((var14 ^ 43170871047390L) >>> 32);
      int var17 = (int)((var14 ^ 43170871047390L) << 32 >>> 48);
      int var18 = (int)(var10001 << 48 >>> 48);
      int[] var19 = B[var4];
      int var20 = var1 + var19[0];
      int var21 = var2 + var19[1];
      int var22 = var3 + var19[2];
      float[] var23 = new float[4];
      int[] var24 = new int[4];

      for (int var25 = 0; var25 < 4; var25++) {
         int[] var26 = P[var4][var25];
         int var27;
         byte var28;
         int var29;
         byte var30;
         int var31;
         int var32;
         if (var19[1] != 0) {
            var27 = var26[0] * 2 - 1;
            var28 = 0;
            var29 = 0;
            var30 = 0;
            var31 = 0;
            var32 = var26[2] * 2 - 1;
         } else if (var19[2] != 0) {
            var27 = var26[0] * 2 - 1;
            var28 = 0;
            var29 = 0;
            var30 = 0;
            var31 = var26[1] * 2 - 1;
            var32 = 0;
         } else {
            var27 = 0;
            var28 = 0;
            var29 = var26[2] * 2 - 1;
            var30 = 0;
            var31 = var26[1] * 2 - 1;
            var32 = 0;
         }

         boolean var33 = var8.at(var20 + var27, var21 + var28, var22 + var29);
         boolean var34 = var8.at(var20 + var30, var21 + var31, var22 + var32);
         boolean var35 = var8.at(var20 + var27 + var30, var21 + var28 + var31, var22 + var29 + var32);
         int var36 = var33 && var34 ? 0 : 3 - ((var33 ? 1 : 0) + (var34 ? 1 : 0) + (var35 ? 1 : 0));
         var24[var25] = var36;
         var23[var25] = p[var36] * E[var4];
      }

      int var37 = var24[0] + var24[2] < var24[1] + var24[3] ? 1 : 0;
      this.z(4, var16, (char)var17, (char)var18);

      for (int var38 = 0; var38 < 4; var38++) {
         int var39 = var37 + var38 & 3;
         int[] var40 = P[var4][var39];
         float[] var41 = t[var39];
         float var42 = var41[0];
         float var43 = var41[1];
         if (var7) {
            float var44 = var42;
            var42 = var43;
            var43 = 1.0F - var44;
         }

         this.vertex(
            (float)(var1 + var40[0]),
            (float)(var2 + var40[1]),
            (float)(var3 + var40[2]),
            lerp(var5[0], var5[2], var42),
            lerp(var5[1], var5[3], var43),
            scale(var6, var23[var39]),
            var9,
            var10,
            var11,
            var12,
            var13
         );
      }
   }

   void cross(float var1, float var2, float var3, float var4, float[] var5, int var6, int var7, float var8) {
      this.cross(var1, var2, var3, var4, var5, var6, var7, var8, var2);
   }

   void cross(float var1, float var2, float var3, float var4, float[] var5, int var6, int var7, float var8, float var9) {
      long var10 = 13266045831192L;
      long var10001 = var10 ^ 5596434097843L;
      int var12 = (int)((var10 ^ 5596434097843L) >>> 32);
      int var13 = (int)((var10 ^ 5596434097843L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      float var15 = 0.06F;
      float var16 = 0.94F;
      float var17 = var1 + 0.5F;
      float var18 = var3 + 0.5F;
      this.z(8, var12, (char)var13, (char)var14);
      this.j(var1 + var15, var2, var3 + var15, var1 + var16, var2 + var4, var3 + var16, var5, var6, var7, var17, var9, var18, var8);
      this.j(var1 + var15, var2, var3 + var16, var1 + var16, var2 + var4, var3 + var15, var5, var6, var7, var17, var9, var18, var8);
   }

   private void j(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float[] var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      this.vertex(var1, var5, var3, var7[0], var7[1], var8, var9, var10, var11, var12, var13);
      this.vertex(var1, var2, var3, var7[0], var7[3], var8, var9, var10, var11, var12, var13);
      this.vertex(var4, var2, var6, var7[2], var7[3], var8, var9, var10, var11, var12, var13);
      this.vertex(var4, var5, var6, var7[2], var7[1], var8, var9, var10, var11, var12, var13);
   }

   void flat(float var1, float var2, float var3, float[] var4, int var5, int var6, int var7, float var8) {
      long var9 = 57245912483385L;
      long var10001 = var9 ^ 67169576757394L;
      int var11 = (int)((var9 ^ 67169576757394L) >>> 32);
      int var12 = (int)((var9 ^ 67169576757394L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      float[][] var14 = new float[][]{{0.0F, 0.0F}, {0.0F, 1.0F}, {1.0F, 1.0F}, {1.0F, 0.0F}};
      float[][] var15 = new float[][]{{var4[0], var4[1]}, {var4[0], var4[3]}, {var4[2], var4[3]}, {var4[2], var4[1]}};
      this.z(4, var11, (char)var12, (char)var13);

      for (int var16 = 0; var16 < 4; var16++) {
         float[] var17 = var14[var16];
         float[] var18 = var15[var16 + var6 & 3];
         this.vertex(var1 + var17[0], var2, var3 + var17[1], var18[0], var18[1], var5, var7, var1 + 0.5F, var2, var3 + 0.5F, var8);
      }
   }

   void box(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      long var9 = 82221322186872L;
      long var10001 = var9 ^ 74492386205395L;
      int var11 = (int)((var9 ^ 74492386205395L) >>> 32);
      int var12 = (int)((var9 ^ 74492386205395L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      float[][] var14 = new float[][]{{var1, var2, var3}, {var4, var5, var6}};

      for (int var15 = 0; var15 < 6; var15++) {
         if ((var7 & 1 << var15) != 0) {
            int var16 = scale(16777215, E[var15] * 0.3F + 0.7F);
            this.z(4, var11, (char)var12, (char)var13);

            for (int var17 = 0; var17 < 4; var17++) {
               int[] var18 = P[var15][var17];
               this.vertex(var14[var18[0]][0], var14[var18[1]][1], var14[var18[2]][2], 0.0F, 0.0F, var16, var8, 0.0F, 0.0F, 0.0F, 0.0F);
            }
         }
      }
   }

   static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static int scale(int var0, float var1) {
      int var2 = Math.min(255, Math.round((float)(var0 >> 16 & 0xFF) * var1));
      int var3 = Math.min(255, Math.round((float)(var0 >> 8 & 0xFF) * var1));
      int var4 = Math.min(255, Math.round((float)(var0 & 0xFF) * var1));
      return var2 << 16 | var3 << 8 | var4;
   }

   static {
      long var0 = 47564932609646L;
      long[] var6 = new long[15];
      int var3 = 0;
      String var4 = "«\u0090'\u008c¹\u0092\u001b\u0098\u001d\u0010gN\u0003Læã5\u0003édB\u0019\u0004ÌI\r*\t7aªíÎiæ!\u001c\u0084\u009c]£\u00ad\u0089#v\u0018H\u001bJ\u0013j\u0089\u0080³ò©Ûác\u0087!\u0085Ådh¯DäÄE~\u0006Ñd/:7¤ÁÌ.A=!\u008bY\u0010J8\u0096¸0\u000eGõ\u001bô¿ÆÖ7 ðû";
      int var5 = "«\u0090'\u008c¹\u0092\u001b\u0098\u001d\u0010gN\u0003Læã5\u0003édB\u0019\u0004ÌI\r*\t7aªíÎiæ!\u001c\u0084\u009c]£\u00ad\u0089#v\u0018H\u001bJ\u0013j\u0089\u0080³ò©Ûác\u0087!\u0085Ådh¯DäÄE~\u0006Ñd/:7¤ÁÌ.A=!\u008bY\u0010J8\u0096¸0\u000eGõ\u001bô¿ÆÖ7 ðû"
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
            long var41 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var41;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[15];
                     short var9 = 22784;
                     G = 2;
                     short var10 = 12495;
                     h = 250;
                     short var11 = 25416;
                     D = 251;
                     short var12 = 320;
                     q = 3;
                     short var13 = 1261;
                     K = 5;
                     short var14 = 21853;
                     W = 254;
                     short var15 = 12187;
                     z = 248;
                     short var16 = 31585;
                     V = 4;
                     short var17 = 14300;
                     R = 40;
                     short var18 = 27285;
                     f = 253;
                     short var19 = 15124;
                     n = 249;
                     short var20 = 28209;
                     k = 255;
                     short var21 = 24138;
                     u = 247;
                     short var22 = 19891;
                     S = 252;
                     B = new int[][]{{0, -1, 0}, {0, 1, 0}, {0, 0, -1}, {0, 0, 1}, {-1, 0, 0}, {1, 0, 0}};
                     P = new int[][][]{
                        {{0, 0, 1}, {0, 0, 0}, {1, 0, 0}, {1, 0, 1}},
                        {{0, 1, 0}, {0, 1, 1}, {1, 1, 1}, {1, 1, 0}},
                        {{1, 1, 0}, {1, 0, 0}, {0, 0, 0}, {0, 1, 0}},
                        {{0, 1, 1}, {0, 0, 1}, {1, 0, 1}, {1, 1, 1}},
                        {{0, 1, 0}, {0, 0, 0}, {0, 0, 1}, {0, 1, 1}},
                        {{1, 1, 1}, {1, 0, 1}, {1, 0, 0}, {1, 1, 0}}
                     };
                     t = new float[][]{{0.0F, 0.0F}, {0.0F, 1.0F}, {1.0F, 1.0F}, {1.0F, 0.0F}};
                     E = new float[]{0.5F, 1.0F, 0.8F, 0.8F, 0.6F, 0.6F};
                     p = new float[]{0.56F, 0.71F, 0.85F, 1.0F};
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var41;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "kæ\u0005èR¿/H\u000bi\u000f4Û\u0016ÐÆ";
                  var5 = "kæ\u0005èR¿/H\u000bi\u000f4Û\u0016ÐÆ".length();
                  var2 = 0;
            }

            int var24 = var2;
            var2 += 8;
            var7 = var4.substring(var24, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24003;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   interface y {
      boolean at(int var1, int var2, int var3);
   }
}
