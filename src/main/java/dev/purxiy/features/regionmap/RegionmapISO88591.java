package dev.purxiy.features.regionmap;

import javax.annotation.Nullable;

final class RegionmapISO88591 {
   static final int H;
   static final double n = 50000.0;
   static final double i = 225000.0;
   private static final int[][] u;
   private static final RegionmapISO88591.Inner_b[] V;
   private static final String[] s;
   private static final long[] a;
   private static final Integer[] b;

   private RegionmapISO88591() {
   }

   static double grid(double var0) {
      return (var0 + 225000.0) / 50000.0;
   }

   static int cell(double var0) {
      return (int)Math.floor(grid(var0));
   }

   static boolean inside(int var0, int var1) {
      return var0 >= 0 && var0 < 9 && var1 >= 0 && var1 < 9;
   }

   static int id(int var0, int var1) {
      return inside(var0, var1) ? u[var1 * 9 + var0][0] : -1;
   }

   @Nullable
   static String number(int var0, int var1) {
      return inside(var0, var1) ? s[var1 * 9 + var0] : null;
   }

   @Nullable
   static RegionmapISO88591.Inner_b host(int var0, int var1) {
      return inside(var0, var1) ? V[u[var1 * 9 + var0][1]] : null;
   }

   @Nullable
   static RegionmapISO88591.Inner_a ahead(double var0, double var2, double var4, double var6) {
      long var8 = 49044442080899L;
      long var10001 = var8 ^ 131486998344023L;
      int var10 = (int)((var8 ^ 131486998344023L) >>> 48);
      int var11 = (int)((var8 ^ 131486998344023L) << 16 >>> 32);
      int var12 = (int)(var10001 << 48 >>> 48);
      double var13 = Math.sqrt(var4 * var4 + var6 * var6);
      if (var13 < 1.0E-9) {
         return null;
      } else {
         var4 /= var13;
         var6 /= var13;
         double var15 = grid(var0);
         double var17 = grid(var2);
         int var19 = (int)Math.floor(var15);
         int var20 = (int)Math.floor(var17);
         int var21 = id(var19, var20);
         int var22 = var4 > 0.0 ? 1 : -1;
         int var23 = var6 > 0.0 ? 1 : -1;
         double var24 = Math.abs(var4) < 1.0E-9 ? Double.POSITIVE_INFINITY : (var22 > 0 ? (double)(var19 + 1) - var15 : var15 - (double)var19) / Math.abs(var4);
         double var26 = Math.abs(var6) < 1.0E-9 ? Double.POSITIVE_INFINITY : (var23 > 0 ? (double)(var20 + 1) - var17 : var17 - (double)var20) / Math.abs(var6);
         double var28 = Math.abs(var4) < 1.0E-9 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(var4);
         double var30 = Math.abs(var6) < 1.0E-9 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(var6);

         for (int var32 = 0; var32 < 100; var32++) {
            double var33;
            if (var24 < var26) {
               var19 += var22;
               var33 = var24;
               var24 += var28;
            } else {
               var20 += var23;
               var33 = var26;
               var26 += var30;
            }

            int var35 = id(var19, var20);
            if (var21 >= 0 && var35 < 0) {
               return new RegionmapISO88591.Inner_a(-1, var33 * 50000.0);
            }

            if (var35 >= 0 && var35 != var21) {
               return new RegionmapISO88591.Inner_a(var35, var33 * 50000.0);
            }

            if (var35 < 0 && N(var19, (char)var10, var20, var11, (short)var12, var22, var23)) {
               return null;
            }
         }

         return null;
      }
   }

   private static boolean N(int var0, char var1, int var2, int var3, short var4, int var5, int var6) {
      long var7;
      int var10000;
      label90: {
         var7 = (long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
         boolean var9 = false;
         label70:
         if (var0 >= 0 || var5 >= 0) {
            label84: {
               var10000 = var0;
               boolean var10001 = false;
               if (var4 > 0) {
                  if (true) {
                     if (var0 < a(15040, 5316260715483711962L ^ var7)) {
                        break label84;
                     }

                     var10000 = var5;
                  }

                  var10001 = false;
               }

               if (var10001) {
                  break label90;
               }

               if (var10000 > 0) {
                  break label70;
               }
            }

            var10000 = 0;
            break label90;
         }

         var10000 = 1;
      }

      int var10;
      label62: {
         label85: {
            var10 = var10000;
            var10000 = var2;
            boolean var13 = false;
            if (var3 > 0) {
               if (true) {
                  if (var2 < 0 && var6 < 0) {
                     break label85;
                  }

                  var10000 = var2;
               }

               var13 = false;
            }

            label86: {
               if (var3 > 0) {
                  if (!var13) {
                     if (var10000 < a(21382, 4644705802118373534L ^ var7)) {
                        break label86;
                     }

                     var10000 = var6;
                  }

                  var13 = false;
               }

               if (var13) {
                  break label62;
               }

               if (var10000 > 0) {
                  break label85;
               }
            }

            var10000 = 0;
            break label62;
         }

         var10000 = 1;
      }

      int var11 = var10000;
      return var10 != 0 || var11 != 0;
   }

   static {
      long var0 = 13352502216171L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "ßÀó#\u009d\b²¨»mâdÑ:ì\u008fFg\u001b\u0080×»Ûì";
      int var5 = "ßÀó#\u009d\b²¨»mâdÑ:ì\u008fFg\u001b\u0080×»Ûì".length();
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
      b = new Integer[3];
      short var10000 = 3488;
      H = 9;
      u = new int[][]{
         {82, 5},
         {100, 3},
         {101, 3},
         {102, 3},
         {103, 2},
         {104, 2},
         {105, 2},
         {106, 2},
         {91, 2},
         {83, 5},
         {44, 3},
         {75, 3},
         {42, 3},
         {41, 2},
         {40, 2},
         {39, 2},
         {38, 2},
         {92, 2},
         {84, 5},
         {45, 3},
         {14, 3},
         {13, 3},
         {12, 2},
         {11, 2},
         {10, 2},
         {37, 2},
         {93, 2},
         {85, 5},
         {46, 5},
         {74, 5},
         {3, 3},
         {2, 2},
         {1, 2},
         {25, 2},
         {36, 2},
         {94, 2},
         {86, 4},
         {47, 4},
         {72, 4},
         {71, 4},
         {5, 2},
         {4, 2},
         {24, 2},
         {35, 2},
         {95, 2},
         {87, 4},
         {51, 1},
         {17, 1},
         {9, 0},
         {8, 0},
         {7, 0},
         {23, 0},
         {34, 0},
         {96, 2},
         {88, 4},
         {54, 1},
         {18, 1},
         {61, 0},
         {62, 0},
         {21, 0},
         {22, 0},
         {33, 0},
         {97, 0},
         {89, 0},
         {26, 1},
         {27, 0},
         {28, 0},
         {29, 0},
         {30, 0},
         {59, 0},
         {32, 0},
         {98, 0},
         {90, 0},
         {107, 1},
         {108, 1},
         {109, 1},
         {110, 1},
         {111, 1},
         {112, 1},
         {113, 1},
         {99, 0}
      };
      V = RegionmapISO88591.Inner_b.values();
      s = new String[u.length];

      for (int var8 = 0; var8 < u.length; var8++) {
         s[var8] = Integer.toString(u[var8][0]);
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9420;
      if (b[var3] == null) {
         b[var3] = (int)(a[var3] ^ var1);
      }

      return b[var3];
   }

   static record Inner_a(int t, double l) {
      public int id() {
         return this.t;
      }

      public double distance() {
         return this.l;
      }
   }

   static enum Inner_b {
      Z("EU Central", -3294977),
      D("EU West", -7509003),
      O("NA East", -7942913),
      G("NA West", -11632657),
      B("Asia", -27950),
      R;

      final String t;
      final int A;
      public static boolean h;
      private static final long a;

      private Inner_b() {
         this("", 0);
      }

      private Inner_b(String var3, int var4) {
         this.t = var3;
         this.A = var4;
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var7 = 83825380338656L;
         String[] var0 = new String[12];
         int var4 = 0;
         String var3 = "\u001dH\u0017ij;\u001e\n\u0016\\\u0017on&\u001e!h[\u0004\u0012Z~m\u0007\u001dHhiJ\u001b>\u0004\u0012z^M\u0007\u0016\\\u0017{n;\u001e\u0007\u001cjRMe!\u000b\u0007\u001dH\u0017{n;\u001e\u0007\u0016\\h{N\u001b>\u0007\u001cJrmE\u0001+";
         int var5 = "\u001dH\u0017ij;\u001e\n\u0016\\\u0017on&\u001e!h[\u0004\u0012Z~m\u0007\u001dHhiJ\u001b>\u0004\u0012z^M\u0007\u0016\\\u0017{n;\u001e\u0007\u001cjRMe!\u000b\u0007\u001dH\u0017{n;\u001e\u0007\u0016\\h{N\u001b>\u0007\u001cJrmE\u0001+"
            .length();
         char var2 = 7;
         int var12 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var12, var12 + var2);
            int var10001 = -1;

            while (true) {
               char[] var25;
               label48: {
                  char[] var15 = var10000.toCharArray();
                  int var10003 = var15.length;
                  int var6 = 0;
                  var25 = var15;
                  int _vf_len_1 = var10003;
                  char[] var34;
                  int var10004;
                  if (var10003 <= 1) {
                     var34 = var15;
                     var10004 = var6;
                  } else {
                     var25 = var15;
                     _vf_len_1 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var34 = var15;
                     var10004 = var6;
                  }

                  while (true) {
                     var34[var10004] = (char)(var34[var10004] ^ switch (var6 % 7) {
                        case 0 -> 83;
                        case 1 -> 9;
                        case 2 -> 55;
                        case 3 -> 44;
                        case 4 -> 11;
                        case 5 -> 72;
                        default -> 106;
                     });
                     var6++;
                     if (_vf_len_1 == 0) {
                        var10004 = _vf_len_1;
                        var34 = var25;
                     } else {
                        if (_vf_len_1 <= var6) {
                           break;
                        }

                        var34 = var25;
                        var10004 = var6;
                     }
                  }
               }

               String var41 = new String(var25).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var41;
                     if ((var12 += var2) >= var5) {
                        long var31 = -114829712546288666L ^ var7;
                        byte var22 = -1;
                        a = var31;






                        break _vf_static;
                     }

                     var2 = var3.charAt(var12);
                     break;
                  default:
                     var0[var4++] = var41;
                     if ((var12 += var2) < var5) {
                        var2 = var3.charAt(var12);
                        continue label53;
                     }

                     var3 = "\u0016\\hoN\u0006>\u0001H{\u0007\u001dHh{N\u001b>";
                     var5 = "\u0016\\hoN\u0006>\u0001H{\u0007\u001dHh{N\u001b>".length();
                     var2 = '\n';
                     var12 = -1;
               }

               var10000 = var3.substring(++var12, var12 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }
}
