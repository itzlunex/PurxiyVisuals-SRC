package dev.purxiy.features.nick;

import java.util.Arrays;
import javax.annotation.Nullable;

public final class NickISO885913 {
   static final int m;
   private static final int[] I;
   final String L;
   final String S;
   final int[] y;
   @Nullable
   final NickISO88591[] x;
   boolean a;
   boolean R;
   public static boolean M;
   private static final long[] b;
   private static final Integer[] c;

   private NickISO885913(String var1, int[] var2, @Nullable NickISO88591[] var3, long var4) {
      boolean var6 = false;
      this.L = var1;
      this.y = var2;
      this.x = var3;
      this.S = new String(var2, 0, var2.length);
      boolean var7 = false;
      boolean var8 = false;
      int[] var9 = var2;
      int var10 = var2.length;
      int var11 = 0;

      while (true) {
         if (var11 < var10) {
            int var12 = var9[var11];
            if (var4 > 0L) {
               var7 |= Character.isUpperCase(var12);
               if (var6) {
                  break;
               }

               var8 |= Character.isLowerCase(var12);
            }

            var11++;
            if (!var6) {
               continue;
            }
         }

         this.a = var7;
         if (var4 > 1L) {
            this.R = var8;
         }
         break;
      }
   }

   static NickISO885913 plain(String var0) {
      long var1 = 106145766916861L;
      long var3 = var1 ^ 133377733487859L;
      return new NickISO885913(var0, var0.codePoints().toArray(), null, var3);
   }

   public static NickISO885913 parse(String var0) {
      long var1 = 3485388523668L;
      long var3 = var1 ^ 59063389105475L;
      long var5 = var1 ^ 29601209247386L;
      String var7 = var0.strip();
      int[] var8 = new int[Math.min(var7.length(), 32)];
      NickISO88591[] var9 = new NickISO88591[var8.length];
      int var10 = 0;
      boolean var11 = false;
      NickISO88591 var12 = null;
      int var13 = 0;

      while (var13 < var7.length() && var10 < var8.length) {
         char var14 = var7.charAt(var13);
         if ((var14 == '&' || var14 == 167) && var13 + 1 < var7.length()) {
            char var15 = Character.toLowerCase(var7.charAt(var13 + 1));
            if (var15 == '#' && var13 + 8 <= var7.length() && y(var7, var13 + 2, 6, var3)) {
               var12 = NickISO88591.color(Integer.parseInt(var7, var13 + 2, var13 + 8, 16));
               var11 = true;
               var13 += 8;
               continue;
            }

            int var16 = Character.digit(var15, 16);

            byte var17 = switch (var15) {
               case 'k' -> 16;
               case 'l' -> 1;
               case 'm' -> 8;
               case 'n' -> 4;
               case 'o' -> 2;
               default -> 0;
            };
            if (var16 >= 0 || var17 != 0 || var15 == 'r') {
               var12 = var16 >= 0 ? NickISO88591.color(I[var16]) : (var17 != 0 ? (var12 == null ? new NickISO88591(-1, 0, 0) : var12).with(var17) : null);
               var11 = true;
               var13 += 2;
               continue;
            }
         }

         int var19 = var7.codePointAt(var13);
         var13 += Character.charCount(var19);
         if (!Character.isISOControl(var19)) {
            var8[var10] = var19;
            var9[var10] = var12;
            var10++;
         }
      }

      while (var10 > 0 && Character.isWhitespace(var8[var10 - 1])) {
         var10--;
      }

      var13 = 0;

      while (var13 < var10 && Character.isWhitespace(var8[var13])) {
         var13++;
      }

      return new NickISO885913(var0, Arrays.copyOfRange(var8, var13, var10), var11 ? Arrays.copyOfRange(var9, var13, var10) : null, var5);
   }
   private static boolean y(String var0, int var1, int var2, long var3) {
      int var6 = var1;
      byte var5 = 0;

      int var10000;
      label48:
      while (true) {
         if (var6 < var1 + var2) {
            var10000 = var0.charAt(var6);
            short var10001 = var5;
            if (var3 >= 0L) {
               if (var5 != 0) {
                  break;
               }

               var10001 = var5;
            }

            if (var3 > 1L) {
               if (var10001 != 0) {
                  return var10000 != 0;
               }

               var10001 = 27594;
               long var10002 = 814678674646756033L ^ var3;
               var10001 = 16;
            }

            var10000 = Character.digit((char)var10000, var10001);
            if (var3 > 1L) {
               if (var10000 < 0) {
                  return false;
               }

               var6++;
               var10000 = var5;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         while (var3 <= 1L) {
            if (var5 == 0) {
               continue label48;
            }
         }

         var10000 = 1;
         break;
      }

      return var10000 != 0;
   }

   public String visible() {
      return this.S;
   }

   public boolean isEmpty() {
      return this.y.length == 0;
   }

   public int length() {
      return this.y.length;
   }

   @Nullable
   NickISO88591 paint(int var1) {
      return this.x == null ? null : this.x[var1];
   }

   public int rgb(int var1) {
      NickISO88591 var2 = this.paint(var1);
      return var2 == null ? -1 : var2.rgb();
   }

   static {
      long var0 = 30896958334795L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "£\\Ôµÿ\u001bÂ\u0099\u009bkü¢·UèM";
      int var5 = "£\\Ôµÿ\u001bÂ\u0099\u009bkü¢·UèM".length();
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

      b = var6;
      c = new Integer[2];
      short var10000 = 16687;
      m = 32;
      I = new int[]{0, 170, 43520, 43690, 11141120, 11141290, 16755200, 11184810, 5592405, 5592575, 5635925, 5636095, 16733525, 16733695, 16777045, 16777215};
   }

}
