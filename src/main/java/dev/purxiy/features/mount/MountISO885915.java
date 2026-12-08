package dev.purxiy.features.mount;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3620;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;

final class MountISO885915 {
   private static final int M;
   private static final int v;
   private static final int X;
   private static final int[] N;
   private final Map<Long, MountISO885915.w> r = new HashMap<>();
   private final class_2339 P = new class_2339();
   private class_638 K;
   private int R = 2;
   private long T;
   private int Q;
   private static final long[] a;
   private static final Integer[] b;

   synchronized void zoom(boolean var1) {
      int var2 = var1 ? Math.max(1, this.R / 2) : Math.min(4, this.R * 2);
      if (var2 != this.R) {
         this.R = var2;
         this.r.clear();
      }
   }

   synchronized MountISO885915.i update(class_638 var1, double var2, double var4, long var6) {
      long var8 = 94177261105502L;
      long var10 = var8 ^ 78872865601971L;
      long var12 = var8 ^ 94358733638144L;
      if (this.K != var1) {
         this.K = var1;
         this.r.clear();
      }

      int var14 = Math.floorDiv((int)Math.floor(var2), this.R) * this.R;
      int var15 = Math.floorDiv((int)Math.floor(var4), this.R) * this.R;
      int var16 = var14 - 80 * this.R;
      int var17 = var15 - 56 * this.R;
      int var18 = 1400;

      for (int var22 : N) {
         int var23 = var16 + var22 % 160 * this.R;
         int var24 = var17 + var22 / 160 * this.R;
         long var25 = class_2338.method_10064(var23, 0, var24);
         MountISO885915.w var27 = this.r.get(var25);
         if (var27 == null || var6 - var27.o >= (var27.U ? 8000000000L : 2000000000L)) {
            this.P.method_10103(var23, 0, var24);
            if (!var1.method_22340(this.P)) {
               this.r.put(var25, new MountISO885915.w(0, 0, var6, false));
            } else {
               if (var18-- <= 0) {
                  break;
               }

               int var28 = var1.method_8624(class_2903.field_13202, var23, var24) - 1;
               this.P.method_10103(var23, var28, var24);
               class_2680 var29 = var1.method_8320(this.P);
               class_3620 var30 = var29.method_26205(var1, this.P);

               for (int var31 = 0; var30 == class_3620.field_16008 && var31 < 12 && var28 > var1.method_31607(); var31++) {
                  this.P.method_10103(var23, --var28, var24);
                  var29 = var1.method_8320(this.P);
                  var30 = var29.method_26205(var1, this.P);
               }

               this.r.put(var25, new MountISO885915.w(var30.field_16011, var28, var6, true));
               this.Q++;
            }
         }
      }

      BufferedImage var32 = new BufferedImage(160, 112, 1);

      for (int var33 = 0; var33 < 112; var33++) {
         for (int var35 = 0; var35 < 160; var35++) {
            int var36 = var16 + var35 * this.R;
            int var37 = var17 + var33 * this.R;
            MountISO885915.w var38 = this.r.get(class_2338.method_10064(var36, 0, var37));
            if (var38 != null && var38.U) {
               MountISO885915.w var39 = this.r.get(class_2338.method_10064(var36, 0, var37 - this.R));
               float var26 = var39 != null && var39.U ? (float)(var38.T - var39.T) : 0.0F;
               float var40 = Math.clamp(1.0F + var26 * 0.045F, 0.64F, 1.22F);
               int var41 = n(var38.G >> 16 & 0xFF, var40, var10);
               int var43 = n(var38.G >> 8 & 0xFF, var40, var10);
               int var44 = n(var38.G & 0xFF, var40, var10);
               var32.setRGB(var35, var33, var41 << 16 | var43 << 8 | var44);
            } else {
               var32.setRGB(var35, var33, (var35 + var33) / 6 % 2 == 0 ? 3951443 : 4346201);
            }
         }
      }

      if (var6 > this.T) {
         this.T = var6 + 3000000000L;
         int var34 = 160 * this.R;
         this.r.keySet().removeIf(var5 -> {
            boolean var6x = false;
            int var10000 = class_2338.method_10061(var5);
            if (var12 >= 0L) {
               var10000 = Math.abs(var10000 - var14);
            }

            if (var12 > 0L) {
               if (var10000 > var34) {
                  return true;
               }

               var10000 = class_2338.method_10083(var5);
               if (var12 < 0L) {
                  return var10000 > var34;
               }

               var10000 -= var15;
            }

            return Math.abs(var10000) > var34;
         });
      }

      return new MountISO885915.i(var32, (var2 - (double)var14) / (double)this.R + 0.5, (var4 - (double)var15) / (double)this.R + 0.5, this.R);
   }

   int cachedColumns() {
      return this.r.size();
   }

   int sampledColumns() {
      return this.Q;
   }

   synchronized void clear() {
      this.K = null;
      this.r.clear();
      this.Q = 0;
   }

   private static int n(int var0, float var1, long var2) {
      long var10000 = (long)Math.round((float)var0 * var1 * 0.9F + 19.0F);
      short var10002 = 17767;
      long var10003 = 7660508103269172067L ^ var2;
      return Math.clamp(var10000, 0, 255);
   }

   private static int[] x(long var0) {
      Integer[] var7 = null;
      int var0x = 0;
      int var1 = 0;
      long var10001 = var0 ^ 49815802110286L;
      int var2 = (int)((var0 ^ 49815802110286L) >>> 48);
      int var3 = (int)((var0 ^ 49815802110286L) << 16 >>> 48);
      int var4 = (int)(var10001 << 32 >>> 32);
      short var10000 = 737;
      var10001 = 3804316901297622801L ^ var0;
      Integer[] var5 = new Integer[17920];
      int var6 = 0;

      while (true) {
         if (var6 < var5.length) {
            var7 = var5;
            if (var0 < 0L) {
               break;
            }

            var5[var6] = var6;
            var6++;
            if (var0 >= 1L) {
               continue;
            }
         }

         Arrays.sort(var5, Comparator.comparingInt(var3x -> {
            long var4x = (long)var0x << 48 | (long)var1 << 48 >>> 16 | (long)var4 << 32 >>> 32;
            int var6x = var3x % a(3248, 8377269568299065359L ^ var4x) - a(2060, 7112690320471418032L ^ var4x);
            int var7x = var3x / a(30122, 1743701874005186834L ^ var4x) - a(21186, 3603217630298783353L ^ var4x);
            return var6x * var6x + var7x * var7x;
         }));
         var7 = var5;
         break;
      }

      return Arrays.stream(var7).mapToInt(Integer::intValue).toArray();
   }

   static {
      long var6 = 951126834789L;
      long var8 = var6 ^ 42613782740341L;
      long[] var4 = new long[9];
      int var1 = 0;
      String var2 = "\u00062§\u0013Èv|\u0094'à7\u0018\u0001½´dã¾£d±»4\u0098SnÈ5\u0003_xÛxHD³x3¢z \u0086\u009c)]ªíØ¹Á e\u001d?Àº";
      int var3 = "\u00062§\u0013Èv|\u0094'à7\u0018\u0001½´dã¾£d±»4\u0098SnÈ5\u0003_xÛxHD³x3¢z \u0086\u009c)]ªíØ¹Á e\u001d?Àº".length();
      int var0 = 0;

      label20:
      while (true) {
         int var10001 = var0;
         var0 += 8;
         byte[] var5 = var2.substring(var10001, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var4;
         var10001 = var1++;
         long var10002 = ((long)var5[0] & 255L) << 56
            | ((long)var5[1] & 255L) << 48
            | ((long)var5[2] & 255L) << 40
            | ((long)var5[3] & 255L) << 32
            | ((long)var5[4] & 255L) << 24
            | ((long)var5[5] & 255L) << 16
            | ((long)var5[6] & 255L) << 8
            | (long)var5[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var21 = var10002 ^ var6;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var21;
                  if (var0 >= var3) {
                     a = var4;
                     b = new Integer[9];
                     short var11 = 7673;
                     M = 160;
                     short var12 = 12360;
                     v = 112;
                     short var13 = 16742;
                     X = 1400;
                     N = x(var8);
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var21;
                  if (var0 < var3) {
                     continue label20;
                  }

                  var2 = "K\u0016×wÄ\u0012\u0085\u0089?\u0017\u009eæJÜµ\u0014";
                  var3 = "K\u0016×wÄ\u0012\u0085\u0089?\u0017\u009eæJÜµ\u0014".length();
                  var0 = 0;
            }

            int var15 = var0;
            var0 += 8;
            var5 = var2.substring(var15, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var4;
            var10001 = var1++;
            var10002 = ((long)var5[0] & 255L) << 56
               | ((long)var5[1] & 255L) << 48
               | ((long)var5[2] & 255L) << 40
               | ((long)var5[3] & 255L) << 32
               | ((long)var5[4] & 255L) << 24
               | ((long)var5[5] & 255L) << 16
               | ((long)var5[6] & 255L) << 8
               | (long)var5[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20193;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   static record i(BufferedImage b, double K, double n, int u) {
      public BufferedImage image() {
         return this.b;
      }

      public double offsetX() {
         return this.K;
      }

      public double offsetZ() {
         return this.n;
      }

      public int step() {
         return this.u;
      }
   }

   private static record w(int G, int T, long o, boolean U) {
      public int color() {
         return this.G;
      }

      public int height() {
         return this.T;
      }

      public long checked() {
         return this.o;
      }

      public boolean loaded() {
         return this.U;
      }
   }
}
