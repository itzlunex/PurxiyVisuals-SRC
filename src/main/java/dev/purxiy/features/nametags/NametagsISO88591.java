package dev.purxiy.features.nametags;

import net.minecraft.class_11719;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_11719.class_11721;

public final class NametagsISO88591 {
   public static final class_11719 D;
   private static final class_2960 p;
   public static final int a;
   public static final int I;
   public static final float n = 8.0F;
   private static final int[][] g;

   private NametagsISO88591() {
   }

   public static boolean drawn(class_2583 var0, int var1) {
      if (var1 != 128249) {
         return false;
      } else {
         class_11719 var2 = var0.method_27708();
         if (var2.equals(class_11719.field_61972)) {
            return true;
         } else {
            if (var2 instanceof class_11721 var3 && var3.comp_4590().equals(p)) {
               return true;
            }

            return false;
         }
      }
   }

   public static void camera(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, int var4) {
      float var5 = 0.5F * var3;
      float var6 = var2 - 7.0F * var3;

      for (int[] var10 : g) {
         var0.rect(
            var1 + (float)(var10[0] - 1) * var5,
            var6 + (float)var10[2] * var5,
            (float)(var10[1] - var10[0] + 1) * var5,
            (float)(var10[3] - var10[2] + 1) * var5,
            var4
         );
      }
   }

   public static void cameraShadow(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, int var4) {
      float var5 = 0.5F * var3;
      float var6 = var2 - 7.0F * var3;
      var0.shadow(var1, var6 + 4.0F * var5, 12.0F * var5, 8.0F * var5, var5, 3.0F * var5, var4);
   }
   static {
      long var13 = 140320522149152L;
      String[] var6 = new String[3];
      int var10 = 0;
      String var9 = "@\u0004-S\u001e\u0006B\u001e3N\u0004z\u0007G\u0005(P\u0002q5";
      int var11 = "@\u0004-S\u001e\u0006B\u001e3N\u0004z\u0007G\u0005(P\u0002q5".length();
      char var8 = 5;
      int var7 = -1;

      while (true) {
         char[] var26;
         label47: {
            char[] var10001 = var9.substring(++var7, var7 + var8).toCharArray();
            int var10003 = var10001.length;
            int var12 = 0;
            var26 = var10001;
            int var18 = var10003;
            char[] var33;
            int var10004;
            if (var10003 <= 1) {
               var33 = var10001;
               var10004 = var12;
            } else {
               var26 = var10001;
               var18 = var10003;
               if (var10003 <= var12) {
                  break label47;
               }

               var33 = var10001;
               var10004 = var12;
            }

            while (true) {
               var33[var10004] = (char)(var33[var10004] ^ switch (var12 % 7) {
                  case 0 -> 50;
                  case 1 -> 107;
                  case 2 -> 65;
                  case 3 -> 54;
                  case 4 -> 109;
                  case 5 -> 3;
                  default -> 88;
               });
               var12++;
               if (var18 == 0) {
                  var10004 = var18;
                  var33 = var26;
               } else {
                  if (var18 <= var12) {
                     break;
                  }

                  var33 = var26;
                  var10004 = var12;
               }
            }
         }

         String var40 = new String(var26).intern();
         int var22 = -1;
         var6[var10++] = var40;
         if ((var7 += var8) >= var11) {
            long[] var0 = new long[2];
            int var2 = 0;
            String var3 = "Ô¢ûÂêáiÙêD{ãêà}!";
            int var4 = "Ô¢ûÂêáiÙêD{ãêà}!".length();
            int var1 = 0;

            do {
               var22 = var1;
               var1 += 8;
               byte[] var5 = var3.substring(var22, var1).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               var22 = var2++;
               long var42 = (
                     ((long)var5[0] & 255L) << 56
                        | ((long)var5[1] & 255L) << 48
                        | ((long)var5[2] & 255L) << 40
                        | ((long)var5[3] & 255L) << 32
                        | ((long)var5[4] & 255L) << 24
                        | ((long)var5[5] & 255L) << 16
                        | ((long)var5[6] & 255L) << 8
                        | (long)var5[7] & 255L
                  )
                  ^ var13;
               byte var41 = -1;
               var0[var22] = var42;
            } while (var1 < var4);

            I = (int)var0[1];
            a = (int)var0[0];
            D = new class_11721(class_2960.method_60655(var6[1], var6[0]));
            p = class_2960.method_60656(var6[2]);
            g = new int[][]{
               {4, 6, 4, 11}, {4, 12, 7, 11}, {11, 12, 4, 11}, {4, 13, 4, 4}, {12, 13, 3, 4}, {14, 14, 2, 2}, {14, 14, 5, 5}, {1, 1, 5, 10}, {1, 6, 6, 9}
            };
            break;
         }

         var8 = var9.charAt(var7);
      }
   }
}
