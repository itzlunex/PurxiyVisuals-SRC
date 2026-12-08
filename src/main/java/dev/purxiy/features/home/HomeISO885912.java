package dev.purxiy.features.home;

import java.io.InputStream;
import java.util.Arrays;
import net.minecraft.class_1011;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class HomeISO885912 {
   static int w;
   static int R;
   static int l;
   static final float z = 0.6F;
   private final boolean[] U = new boolean[65536];
   private boolean A;
   private int Z = Integer.MIN_VALUE;
   private static String a;
   private static long[] b;
   private static Integer[] c;

   void load() {
      this.A = false;
      this.Z = Integer.MIN_VALUE;
      class_310 var3 = class_310.method_1551();

      try (InputStream var4 = var3.method_1478().open(class_2960.method_60656(a))) {
         class_1011 var5 = class_1011.method_4309(var4);

         try {
            int var6 = var5.method_4307();
            int var7 = var5.method_4323();

            for (int var8 = 0; var8 < 256; var8++) {
               for (int var9 = 0; var9 < 256; var9++) {
                  int var10 = var5.method_61940(var9 * var6 / 256, var8 * var7 / 256);
                  this.U[var9 + var8 * 256] = var10 >>> 24 > 127;
               }
            }

            this.A = true;
         } catch (Throwable var13) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var5 != null) {
            var5.close();
         }
      } catch (Exception var15) {
         Arrays.fill(this.U, false);
      }
   }

   private boolean q(int var1, int var2, char var3, int var4, int var5) {
      long var6 = (long)var3 << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48;
      return this.U[Math.floorMod(var1, a(15672, 9091642591040187451L ^ var6))
         + Math.floorMod(var2, a(13047, 5220673877496374263L ^ var6)) * a(13047, 5220673877496374263L ^ var6)];
   }

   static int windowFor(float var0) {
      return (int)Math.floor((double)(var0 / 12.0F)) - 26;
   }

   boolean needsBuild(float var1) {
      return this.A && windowFor(var1) != this.Z;
   }

   @Nullable
   HomeISO88591 build(float var1, float var2) {
      long var3 = 132602790754614L;
      long var10001 = var3 ^ 101648009700233L;
      int var5 = (int)((var3 ^ 101648009700233L) >>> 48);
      int var6 = (int)((var3 ^ 101648009700233L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      if (!this.A) {
         return null;
      } else {
         int var8 = windowFor(var1);
         this.Z = var8;
         HomeISO88591 var9 = new HomeISO88591(1500);

         for (int var10 = -26; var10 <= 26; var10++) {
            for (int var11 = var8; var11 <= var8 + 52; var11++) {
               if (this.q(var11, var10, (char)var5, var6, var7)) {
                  byte var12 = 3;
                  if (!this.q(var11, var10 - 1, (char)var5, var6, var7)) {
                     var12 |= 4;
                  }

                  if (!this.q(var11, var10 + 1, (char)var5, var6, var7)) {
                     var12 |= 8;
                  }

                  if (!this.q(var11 - 1, var10, (char)var5, var6, var7)) {
                     var12 |= 16;
                  }

                  if (!this.q(var11 + 1, var10, (char)var5, var6, var7)) {
                     var12 |= 32;
                  }

                  float var13 = (float)(var11 * 12);
                  float var14 = (float)(var10 * 12);
                  var9.box(var13, var2, var14, var13 + 12.0F, var2 + 4.0F, var14 + 12.0F, var12, 247);
               }
            }
         }

         return var9;
      }
   }
   static {
      _vf_static: {
      char[] var10001 = "qH$&K4`v\u00029<H/wjC17P2*fA3'Z5+uC;".toCharArray();
      int var10003 = var10001.length;
      int var8 = 0;
      char[] var46 = var10001;
      int var27 = var10003;
      char[] var56;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var56 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 5;
               break;
            case 1:
               var10006 = 45;
               break;
            case 2:
               var10006 = 92;
               break;
            case 3:
               var10006 = 82;
               break;
            case 4:
               var10006 = 62;
               break;
            case 5:
               var10006 = 70;
               break;
            default:
               var10006 = 5;
         }
      } else {
         var46 = var10001;
         var27 = var10003;
         if (var10003 <= var8) {
            String var66 = new String(var10001).intern();
            byte var38 = -1;
            a = var66;
            long var9 = 68317031935671L;
            long[] var14 = new long[5];
            int var11 = 0;
            String var12 = "<HÙ¨ \u0017\u00193ðs\u0017$¤TÛ2H\u0011\u00ad\u0015£M®\u0084";
            int var13 = "<HÙ¨ \u0017\u00193ðs\u0017$¤TÛ2H\u0011\u00ad\u0015£M®\u0084".length();
            int var10 = 0;

            label71:
            while (true) {
               int var39 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var39, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var21 = var14;
               int var40 = var11++;
               long var52 = ((long)var16[0] & 255L) << 56
                  | ((long)var16[1] & 255L) << 48
                  | ((long)var16[2] & 255L) << 40
                  | ((long)var16[3] & 255L) << 32
                  | ((long)var16[4] & 255L) << 24
                  | ((long)var16[5] & 255L) << 16
                  | ((long)var16[6] & 255L) << 8
                  | (long)var16[7] & 255L;
               byte var67 = -1;

               while (true) {
                  long var72 = var52 ^ var9;
                  switch (var67) {
                     case 0:
                        var21[var40] = var72;
                        if (var10 >= var13) {
                           b = var14;
                           c = new Integer[5];
                           short var22 = 16959;
                           l = 26;
                           short var23 = 2945;
                           w = 12;
                           short var24 = 32316;
                           R = 4;
                           break label71;
                        }
                        break;
                     default:
                        var21[var40] = var72;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "~\u0089ä\u0094C\u0081\u0016ÿ±D\u009f\\!\u001ag*";
                        var13 = "~\u0089ä\u0094C\u0081\u0016ÿ±D\u009f\\!\u001ag*".length();
                        var10 = 0;
                  }

                  int var41 = var10;
                  var10 += 8;
                  var16 = var12.substring(var41, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var21 = var14;
                  var40 = var11++;
                  var52 = ((long)var16[0] & 255L) << 56
                     | ((long)var16[1] & 255L) << 48
                     | ((long)var16[2] & 255L) << 40
                     | ((long)var16[3] & 255L) << 32
                     | ((long)var16[4] & 255L) << 24
                     | ((long)var16[5] & 255L) << 16
                     | ((long)var16[6] & 255L) << 8
                     | (long)var16[7] & 255L;
                  var67 = 0;
               }
            }
         }

         var56 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 5;
               break;
            case 1:
               var10006 = 45;
               break;
            case 2:
               var10006 = 92;
               break;
            case 3:
               var10006 = 82;
               break;
            case 4:
               var10006 = 62;
               break;
            case 5:
               var10006 = 70;
               break;
            default:
               var10006 = 5;
         }
      }

      while (true) {
         var56[var10004] = (char)(var10005 ^ var10006);
         var8++;
         if (var27 == 0) {
            var10004 = var27;
            var56 = var46;
            var10005 = var46[var27];
            switch (var8 % 7) {
               case 0:
                  var10006 = 5;
                  break;
               case 1:
                  var10006 = 45;
                  break;
               case 2:
                  var10006 = 92;
                  break;
               case 3:
                  var10006 = 82;
                  break;
               case 4:
                  var10006 = 62;
                  break;
               case 5:
                  var10006 = 70;
                  break;
               default:
                  var10006 = 5;
            }
         } else {
            if (var27 <= var8) {
               String var63 = new String(var46).intern();
               byte var31 = -1;
               a = var63;
               long var0 = 68317031935671L;
               long[] var6 = new long[5];
               int var3 = 0;
               String var4 = "<HÙ¨ \u0017\u00193ðs\u0017$¤TÛ2H\u0011\u00ad\u0015£M®\u0084";
               int var5 = "<HÙ¨ \u0017\u00193ðs\u0017$¤TÛ2H\u0011\u00ad\u0015£M®\u0084".length();
               int var2 = 0;

               label37:
               while (true) {
                  int var32 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  int var33 = var3++;
                  long var50 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  byte var64 = -1;

                  while (true) {
                     long var70 = var50 ^ var0;
                     switch (var64) {
                        case 0:
                           var10000[var33] = var70;
                           if (var2 >= var5) {
                              b = var6;
                              c = new Integer[5];
                              short var18 = 16959;
                              l = 26;
                              short var19 = 2945;
                              w = 12;
                              short var20 = 32316;
                              R = 4;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var33] = var70;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "~\u0089ä\u0094C\u0081\u0016ÿ±D\u009f\\!\u001ag*";
                           var5 = "~\u0089ä\u0094C\u0081\u0016ÿ±D\u009f\\!\u001ag*".length();
                           var2 = 0;
                     }

                     int var34 = var2;
                     var2 += 8;
                     var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var33 = var3++;
                     var50 = ((long)var7[0] & 255L) << 56
                        | ((long)var7[1] & 255L) << 48
                        | ((long)var7[2] & 255L) << 40
                        | ((long)var7[3] & 255L) << 32
                        | ((long)var7[4] & 255L) << 24
                        | ((long)var7[5] & 255L) << 16
                        | ((long)var7[6] & 255L) << 8
                        | (long)var7[7] & 255L;
                     var64 = 0;
                  }
               }
            }

            var56 = var46;
            var10004 = var8;
            var10005 = var46[var8];
            switch (var8 % 7) {
               case 0:
                  var10006 = 5;
                  break;
               case 1:
                  var10006 = 45;
                  break;
               case 2:
                  var10006 = 92;
                  break;
               case 3:
                  var10006 = 82;
                  break;
               case 4:
                  var10006 = 62;
                  break;
               case 5:
                  var10006 = 70;
                  break;
               default:
                  var10006 = 5;
            }
         }
      }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3004;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }
}
