package dev.purxiy.features.home;

import java.util.SplittableRandom;

final class HomeBirch {
   static final int B = 0;
   static final int J = 1;
   static final int a;
   static final int i;
   private static final int e;
   private final float[] L = new float[700];
   private final float[] h = new float[700];
   private final float[] f = new float[700];
   private final float[] j = new float[700];
   private final float[] g = new float[700];
   private final float[] r = new float[700];
   private final float[] E = new float[700];
   private final float[] n = new float[700];
   private final float[] C = new float[700];
   private final float[] t = new float[700];
   private final float[] D = new float[700];
   private final float[] u = new float[700];
   private final int[] T = new int[700];
   private final int[] m = new int[700];
   private final int[] Z = new int[700];
   private int K;
   private final SplittableRandom I = new SplittableRandom(24301L);
   private float R;
   private float A;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] k;

   int count() {
      return this.K;
   }

   void clear() {
      this.K = 0;
   }

   private int U(int var1, float var2, long var3, float var5, float var6, float var7, float var8) {
      boolean var9 = false;
      HomeBirch var10000 = this;
      int var10001 = 0;
      if (var3 >= 0L) {
         if (true) {
            if (var3 <= 1L) {
               return this.K;
            }

            short var12 = 28047;
            long var10002 = 5790955203948011005L ^ var3;
            if (this.K >= 700) {
               return -1;
            }

            var10000 = this;
         }

         var10001 = var10000.K;
      }

      var10000.K = var10001 + 1;
      int var10 = var10001;
      this.T[var10] = var1;
      this.L[var10] = var2;
      this.h[var10] = var5;
      this.f[var10] = var6;
      this.j[var10] = 0.0F;
      this.g[var10] = 0.0F;
      this.r[var10] = 0.0F;
      this.E[var10] = 0.0F;
      this.n[var10] = var7;
      this.C[var10] = var8;
      this.t[var10] = this.I.nextFloat() * (float) (Math.PI * 2);
      this.D[var10] = (this.I.nextFloat() - 0.5F) * 2.4F;
      this.u[var10] = this.I.nextFloat() * (float) (Math.PI * 2);
      short var10003 = 6377;
      long var10004 = 8837497831034071199L ^ var3;
      this.m[var10] = this.I.nextInt(12);
      short var13 = 18922;
      long var14 = 8340552851883293081L ^ var3;
      this.Z[var10] = 16777215;
      return var10;
   }

   void boneMeal(float var1, float var2, float var3, int var4, float var5) {
      long var6 = 120809088150458L;
      long var8 = var6 ^ 1719100265040L;

      for (int var10 = 0; var10 < var4; var10++) {
         int var11 = this.U(
            0,
            var1 + (this.I.nextFloat() - 0.5F) * var5,
            var8,
            var2 + this.I.nextFloat() * var5 * 0.8F,
            var3 + (this.I.nextFloat() - 0.5F) * var5,
            0.7F + this.I.nextFloat() * 0.6F,
            0.09F + this.I.nextFloat() * 0.06F
         );
         if (var11 >= 0) {
            this.g[var11] = 0.25F + this.I.nextFloat() * 0.35F;
            this.j[var11] = (this.I.nextFloat() - 0.5F) * 0.2F;
            this.r[var11] = (this.I.nextFloat() - 0.5F) * 0.2F;
         }
      }
   }

   void scatter(HomeBirch2.v var1, int var2, int var3) {
      long var4 = 110327064429811L;
      int var6 = (int)((var4 ^ 47058953127166L) >>> 56);
      long var7 = (var4 ^ 47058953127166L) << 8 >>> 8;

      for (int var9 = 0; var9 < var2; var9++) {
         this.U(var1, var3, (byte)var6, 1.4F, var7);
      }
   }

   private void U(HomeBirch2.v var1, int var2, byte var3, float var4, long var5) {
      long var7 = (long)var3 << 56 | var5 << 8 >>> 8;
      long var9 = var7 ^ 38392943868391L;
      float var16 = var1.h;
      byte var15 = 0;
      float var17 = var1.q + (this.I.nextFloat() - 0.5F) * var16 * 2.0F;
      float var18 = var1.G + (this.I.nextFloat() - 0.5F) * var16 * 2.0F;
      float var19 = var1.W - 0.5F - this.I.nextFloat() * 1.2F;
      byte var20 = ((var1.cherry()) ? (byte)1 : (byte)0);
      int var10001 = var20;
      if (var15 == 0) {
         var10001 = var20 != 0 ? 1 : 2;
      }

      float var10005;
      float var10006;
      label48: {
         var10005 = 6.0F;
         if (var5 >= 0L) {
            var10006 = this.I.nextFloat();
            if (var15 != 0) {
               break label48;
            }

            var10005 = 6.0F + var10006 * 4.0F;
         }

         var10006 = var20 != 0 ? 0.085F : 0.1F;
      }

      int var21;
      label53: {
         float var11 = var10006;
         float var12 = var10005;
         var21 = this.U(var10001, var17, var9, var19, var18, var12, var11);
         int var10000 = var15;
         if (var3 >= 0) {
            if (var15 != 0) {
               break label53;
            }

            var10000 = var21;
         }

         if (var10000 < 0) {
            return;
         }

         this.g[var21] = -0.35F - this.I.nextFloat() * 0.25F;
         this.j[var21] = (this.I.nextFloat() - 0.5F) * var4;
         this.r[var21] = (this.I.nextFloat() - 0.5F) * var4;
      }

      int var10002 = var20;
      if (var15 == 0) {
         var10002 = var20 != 0 ? a(4360, 9092984514486589595L ^ var7) : var2;
      }

      this.Z[var21] = var10002;
   }

   void update(float var1, HomeISO885915 var2, HomeBirch2 var3, float var4, float var5, float var6) {
      long var7 = 13219045474758L;
      int var9 = (int)((var7 ^ 73248751600075L) >>> 56);
      long var10 = (var7 ^ 73248751600075L) << 8 >>> 8;
      long var12 = var7 ^ 106770375834389L;
      long var14 = var7 ^ 106057776379948L;
      if (var3 != null && var4 > 0.95F && !var3.m.isEmpty()) {
         this.R += var1 * 0.9F * var6;
         this.A += var1 * 0.35F * var6;
         int var16 = 0;

         while ((this.R >= 1.0F || this.A >= 1.0F) && var16++ < 8) {
            HomeBirch2.v var17 = var3.m.get(this.I.nextInt(var3.m.size()));
            boolean var18 = var17.cherry();
            if (!var18 || !(this.R >= 1.0F)) {
               if (var18 || !(this.A >= 1.0F) || !(var17.h > 0.0F)) {
                  this.R = Math.min(this.R, 1.5F);
                  this.A = Math.min(this.A, 1.5F);
                  break;
               }

               this.A--;
               String var10002 = HomeGrassBlockSide.wood(var17.x);
               int var36;
               if (var10002.equals("birch")) {
                  var36 = 8431445;
               } else {
                  var10002 = HomeGrassBlockSide.wood(var17.x);
                  var36 = var10002.equals("spruce") ? 6396257 : 7842607;
               }

               this.U(var17, var36, (byte)var9, 0.4F, var10);
            } else {
               this.R--;
               this.U(var17, 16777215, (byte)var9, 0.4F, var10);
            }
         }
      }

      int var25 = 0;

      for (int var26 = 0; var26 < this.K; var26++) {
         if (this.T[var26] == 3) {
            var25++;
         }
      }

      int var27 = (int)(70.0F * var5);

      for (int var28 = var25; var28 < var27 && var28 < var25 + 3; var28++) {
         float var19 = this.I.nextFloat() * (float) (Math.PI * 2);
         float var20 = 5.0F + this.I.nextFloat() * 26.0F;
         float var21 = (float)Math.cos((double)var19) * var20;
         float var22 = (float)Math.sin((double)var19) * var20;
         int var23 = Math.max(var2.heightAt((int)Math.floor((double)var21), (int)Math.floor((double)var22)), 63);
         int var24 = this.U(3, var21, var14, (float)var23 + 1.2F + this.I.nextFloat() * 2.2F, var22, 7.0F + this.I.nextFloat() * 7.0F, 0.07F);
         if (var24 >= 0) {
            this.j[var24] = (this.I.nextFloat() - 0.5F) * 0.3F;
            this.r[var24] = (this.I.nextFloat() - 0.5F) * 0.3F;
         }
      }

      float var29 = 0.0F;

      for (int var30 = 0; var30 < this.K; var30++) {
         this.E[var30] = this.E[var30] + var1;
         float var32 = this.E[var30];
         switch (this.T[var30]) {
            case 0:
               this.g[var30] = this.g[var30] * (float)Math.pow(0.4, (double)var1);
               break;
            case 1:
            case 2:
               float var33 = (float)Math.sin((double)(var32 * 1.9F + this.u[var30]));
               this.j[var30] = this.j[var30] + (var33 * 0.6F + 0.25F * var6 - this.j[var30]) * var1 * 1.5F;
               this.r[var30] = this.r[var30] + ((float)Math.cos((double)(var32 * 1.4F + this.u[var30])) * 0.5F - this.r[var30]) * var1 * 1.5F;
               this.g[var30] = this.g[var30] + (-0.42F - this.g[var30]) * var1 * 2.0F;
               this.t[var30] = this.t[var30] + this.D[var30] * var1;
               int var34 = var2.heightAt((int)Math.floor((double)this.L[var30]), (int)Math.floor((double)this.f[var30]));
               float var35 = Math.max((float)var34 + 1.02F, 63.895F);
               if (this.h[var30] <= var35) {
                  this.h[var30] = var35;
                  this.j[var30] = this.g[var30] = this.r[var30] = 0.0F;
                  this.n[var30] = Math.min(this.n[var30], var32 + 1.2F);
               }
               break;
            case 3:
               this.j[var30] = this.j[var30] + ((float)Math.sin((double)(var32 * 0.7F + this.u[var30])) * 0.35F - this.j[var30]) * var1;
               this.r[var30] = this.r[var30] + ((float)Math.cos((double)(var32 * 0.6F + this.u[var30] * 1.7F)) * 0.35F - this.r[var30]) * var1;
               this.g[var30] = (float)Math.sin((double)(var32 * 0.9F + this.u[var30])) * 0.12F;
               if (var5 < 0.2F) {
                  this.n[var30] = Math.min(this.n[var30], var32 + 1.0F);
               }
         }

         this.L[var30] = this.L[var30] + this.j[var30] * var1;
         this.h[var30] = this.h[var30] + this.g[var30] * var1;
         this.f[var30] = this.f[var30] + this.r[var30] * var1;
      }

      int var31 = 0;

      while (var31 < this.K) {
         if (this.E[var31] >= this.n[var31]) {
            this.V(var31, var12);
         } else {
            var31++;
         }
      }
   }

   private void V(int var1, long var2) {
      boolean var4 = false;
      int var10000 = 0;
      int var5 = --this.K;
      if (var2 > 1L) {
         if (false) {
            return;
         }

         var10000 = var1;
      }

      if (var10000 != var5) {
         this.L[var1] = this.L[var5];
         this.h[var1] = this.h[var5];
         this.f[var1] = this.f[var5];
         this.j[var1] = this.j[var5];
         this.g[var1] = this.g[var5];
         this.r[var1] = this.r[var5];
         this.E[var1] = this.E[var5];
         this.n[var1] = this.n[var5];
         this.C[var1] = this.C[var5];
         this.t[var1] = this.t[var5];
         this.D[var1] = this.D[var5];
         this.u[var1] = this.u[var5];
         this.T[var1] = this.T[var5];
         this.m[var1] = this.m[var5];
         this.Z[var1] = this.Z[var5];
      }
   }

   void write(HomeISO88591 var1, HomeDirt var2, float var3) {
      long var4 = 32324381134483L;
      float[][] var6 = new float[][]{{-1.0F, 1.0F}, {-1.0F, -1.0F}, {1.0F, -1.0F}, {1.0F, 1.0F}};

      for (int var7 = 0; var7 < this.K; var7++) {
         float var8 = this.E[var7];
         float var9 = this.n[var7];
         float var10 = Math.min(1.0F, var8 / 0.25F) * Math.min(1.0F, (var9 - var8) / 0.8F);
         float var12 = this.C[var7];
         int var13 = this.Z[var7];
         float[] var11;
         switch (this.T[var7]) {
            case 0:
               int var20 = 457303230 - (char)-28020;
               int var23 = -457303230 - -28090;
               int var26 = (int)var4;
               var11 = var2.particle("glint");
               var10 = Math.min(1.0F, var8 / 0.1F) * Math.min(1.0F, (var9 - var8) / 0.4F);
               break;
            case 1:
               int var19 = this.m[var7];
               int var22 = 457303230 - (char)-28025;
               int var25 = 457303230 - (char)-12186;
               int var27 = (int)var4;
               var11 = var2.particle("cherry_" + var19);
               break;
            case 2:
               int var18 = this.m[var7];
               int var21 = 457303230 - (char)-28019;
               int var24 = 457303230 - (char)-31717;
               var11 = var2.particle("leaf_" + var18);
               break;
            default:
               var11 = var2.particle("firefly");
               float var14 = 0.5F + 0.5F * (float)Math.sin((double)(var3 * (1.1F + this.u[var7] * 0.3F) + this.u[var7] * 3.0F));
               var10 *= 0.25F + 0.75F * var14 * var14;
               var12 = -var12;
         }

         int var17 = Math.round(Math.max(0.0F, Math.min(1.0F, var10)) * 255.0F);
         if (var17 > 2) {
            float[][] var15 = new float[][]{{var11[0], var11[1]}, {var11[0], var11[3]}, {var11[2], var11[3]}, {var11[2], var11[1]}};

            for (int var16 = 0; var16 < 4; var16++) {
               var1.vertex(
                  this.L[var7], this.h[var7], this.f[var7], var15[var16][0], var15[var16][1], var13, var17, var6[var16][0], var6[var16][1], var12, this.t[var7]
               );
            }
         }
      }
   }
   static {
      String[] var13 = new String[6];
      int var11 = 0;
      String var10 = "ý\u0089\u008a\u008bU\u0005(Æ\u008eÊ±\u0006\u009dû\u000bA\nG\u0005^q\u009c´µ";
      int var12 = "ý\u0089\u008a\u008bU\u0005(Æ\u008eÊ±\u0006\u009dû\u000bA\nG\u0005^q\u009c´µ".length();
      char var9 = 5;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label65: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var14 = 0;
               var39 = var24;
               int _vf_len_1 = var10003;
               char[] var49;
               int var10004;
               if (var10003 <= 1) {
                  var49 = var24;
                  var10004 = var14;
               } else {
                  var39 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var49 = var24;
                  var10004 = var14;
               }

               while (true) {
                  var49[var10004] = (char)(var49[var10004] ^ switch (var14 % 7) {
                     case 0 -> 60;
                     case 1 -> 24;
                     case 2 -> 80;
                     case 3 -> 54;
                     case 4 -> 62;
                     case 5 -> 23;
                     default -> 67;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var49 = var39;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var49 = var39;
                     var10004 = var14;
                  }
               }
            }

            String var56 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var56;
                  if ((var17 += var9) >= var12) {
                     b = var13;
                     c = new String[6];
                     long var0 = 87328080192945L;
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "xÙ\bÖ¶h¸\u009aÄ@(|\u0017Éå\u0094hBd\u0015j#\u0003\u001aç\u008d\u001e\u0001\u0005\u0086Z=it OØ\u0087\u0082Ø";
                     int var5 = "xÙ\bÖ¶h¸\u009aÄ@(|\u0017Éå\u0094hBd\u0015j#\u0003\u001aç\u008d\u001e\u0001\u0005\u0086Z=it OØ\u0087\u0082Ø".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var31 = var3++;
                        long var45 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var57 = -1;

                        while (true) {
                           long var60 = var45 ^ var0;
                           switch (var57) {
                              case 0:
                                 var19[var31] = var60;
                                 if (var2 >= var5) {
                                    d = var6;
                                    k = new Integer[7];
                                    short var20 = 2493;
                                    i = 3;
                                    short var21 = 29396;
                                    a = 2;
                                    short var22 = 22029;
                                    e = 700;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var31] = var60;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u001a\u009c@\u0001>j\u001eø5\u001c\u009a3¡´tÈ";
                                 var5 = "\u001a\u009c@\u0001>j\u001eø5\u001c\u009a3¡´tÈ".length();
                                 var2 = 0;
                           }

                           int var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var31 = var3++;
                           var45 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var57 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var56;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "\u0094Ú\u009dOÝ\u009dì\u0007xÆ²úÙËÜ";
                  var12 = "\u0094Ú\u009dOÝ\u009dì\u0007xÆ²úÙËÜ".length();
                  var9 = 7;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 7329) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 87;
            case 1 -> 163;
            case 2 -> 184;
            case 3 -> 122;
            case 4 -> 55;
            case 5 -> 165;
            case 6 -> 153;
            case 7 -> 234;
            case 8 -> 149;
            case 9 -> 106;
            case 10 -> 252;
            case 11 -> 133;
            case 12 -> 220;
            case 13 -> 66;
            case 14 -> 30;
            case 15 -> 161;
            case 16 -> 140;
            case 17 -> 232;
            case 18 -> 217;
            case 19 -> 83;
            case 20 -> 84;
            case 21 -> 4;
            case 22 -> 169;
            case 23 -> 67;
            case 24 -> 36;
            case 25 -> 198;
            case 26 -> 211;
            case 27 -> 85;
            case 28 -> 10;
            case 29 -> 17;
            case 30 -> 3;
            case 31 -> 242;
            case 32 -> 91;
            case 33 -> 12;
            case 34 -> 124;
            case 35 -> 82;
            case 36 -> 170;
            case 37 -> 254;
            case 38 -> 196;
            case 39 -> 65;
            case 40 -> 86;
            case 41 -> 54;
            case 42 -> 112;
            case 43 -> 105;
            case 44 -> 100;
            case 45 -> 125;
            case 46 -> 18;
            case 47 -> 45;
            case 48 -> 145;
            case 49 -> 60;
            case 50 -> 51;
            case 51 -> 92;
            case 52 -> 8;
            case 53 -> 118;
            case 54 -> 25;
            case 55 -> 248;
            case 56 -> 19;
            case 57 -> 78;
            case 58 -> 58;
            case 59 -> 162;
            case 60 -> 68;
            case 61 -> 206;
            case 62 -> 2;
            case 63 -> 135;
            case 64 -> 136;
            case 65 -> 178;
            case 66 -> 77;
            case 67 -> 6;
            case 68 -> 164;
            case 69 -> 89;
            case 70 -> 104;
            case 71 -> 41;
            case 72 -> 160;
            case 73 -> 101;
            case 74 -> 80;
            case 75 -> 24;
            case 76 -> 245;
            case 77 -> 40;
            case 78 -> 121;
            case 79 -> 244;
            case 80 -> 227;
            case 81 -> 15;
            case 82 -> 237;
            case 83 -> 243;
            case 84 -> 61;
            case 85 -> 79;
            case 86 -> 47;
            case 87 -> 1;
            case 88 -> 223;
            case 89 -> 151;
            case 90 -> 127;
            case 91 -> 117;
            case 92 -> 177;
            case 93 -> 148;
            case 94 -> 180;
            case 95 -> 7;
            case 96 -> 26;
            case 97 -> 166;
            case 98 -> 34;
            case 99 -> 123;
            case 100 -> 253;
            case 101 -> 154;
            case 102 -> 191;
            case 103 -> 14;
            case 104 -> 168;
            case 105 -> 0;
            case 106 -> 16;
            case 107 -> 111;
            case 108 -> 195;
            case 109 -> 32;
            case 110 -> 251;
            case 111 -> 29;
            case 112 -> 152;
            case 113 -> 221;
            case 114 -> 9;
            case 115 -> 130;
            case 116 -> 147;
            case 117 -> 214;
            case 118 -> 230;
            case 119 -> 181;
            case 120 -> 53;
            case 121 -> 5;
            case 122 -> 56;
            case 123 -> 21;
            case 124 -> 62;
            case 125 -> 103;
            case 126 -> 109;
            case 127 -> 57;
            case 128 -> 119;
            case 129 -> 63;
            case 130 -> 167;
            case 131 -> 69;
            case 132 -> 186;
            case 133 -> 76;
            case 134 -> 93;
            case 135 -> 128;
            case 136 -> 182;
            case 137 -> 150;
            case 138 -> 202;
            case 139 -> 49;
            case 140 -> 222;
            case 141 -> 97;
            case 142 -> 141;
            case 143 -> 235;
            case 144 -> 48;
            case 145 -> 236;
            case 146 -> 194;
            case 147 -> 185;
            case 148 -> 107;
            case 149 -> 188;
            case 150 -> 115;
            case 151 -> 144;
            case 152 -> 99;
            case 153 -> 11;
            case 154 -> 38;
            case 155 -> 216;
            case 156 -> 129;
            case 157 -> 197;
            case 158 -> 218;
            case 159 -> 249;
            case 160 -> 35;
            case 161 -> 42;
            case 162 -> 255;
            case 163 -> 146;
            case 164 -> 247;
            case 165 -> 246;
            case 166 -> 64;
            case 167 -> 212;
            case 168 -> 75;
            case 169 -> 73;
            case 170 -> 22;
            case 171 -> 131;
            case 172 -> 72;
            case 173 -> 199;
            case 174 -> 208;
            case 175 -> 138;
            case 176 -> 137;
            case 177 -> 228;
            case 178 -> 20;
            case 179 -> 98;
            case 180 -> 114;
            case 181 -> 90;
            case 182 -> 155;
            case 183 -> 226;
            case 184 -> 189;
            case 185 -> 179;
            case 186 -> 95;
            case 187 -> 203;
            case 188 -> 37;
            case 189 -> 70;
            case 190 -> 241;
            case 191 -> 116;
            case 192 -> 171;
            case 193 -> 201;
            case 194 -> 126;
            case 195 -> 209;
            case 196 -> 142;
            case 197 -> 219;
            case 198 -> 28;
            case 199 -> 33;
            case 200 -> 215;
            case 201 -> 132;
            case 202 -> 239;
            case 203 -> 250;
            case 204 -> 207;
            case 205 -> 231;
            case 206 -> 43;
            case 207 -> 39;
            case 208 -> 108;
            case 209 -> 52;
            case 210 -> 187;
            case 211 -> 157;
            case 212 -> 143;
            case 213 -> 71;
            case 214 -> 210;
            case 215 -> 23;
            case 216 -> 88;
            case 217 -> 94;
            case 218 -> 110;
            case 219 -> 156;
            case 220 -> 81;
            case 221 -> 192;
            case 222 -> 59;
            case 223 -> 213;
            case 224 -> 183;
            case 225 -> 173;
            case 226 -> 74;
            case 227 -> 159;
            case 228 -> 50;
            case 229 -> 46;
            case 230 -> 174;
            case 231 -> 224;
            case 232 -> 204;
            case 233 -> 240;
            case 234 -> 31;
            case 235 -> 96;
            case 236 -> 113;
            case 237 -> 44;
            case 238 -> 225;
            case 239 -> 172;
            case 240 -> 193;
            case 241 -> 205;
            case 242 -> 102;
            case 243 -> 139;
            case 244 -> 120;
            case 245 -> 229;
            case 246 -> 158;
            case 247 -> 176;
            case 248 -> 13;
            case 249 -> 200;
            case 250 -> 190;
            case 251 -> 134;
            case 252 -> 27;
            case 253 -> 238;
            case 254 -> 233;
            default -> 175;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2458;
      if (k[var3] == null) {
         k[var3] = (int)(d[var3] ^ var1);
      }

      return k[var3];
   }
}
