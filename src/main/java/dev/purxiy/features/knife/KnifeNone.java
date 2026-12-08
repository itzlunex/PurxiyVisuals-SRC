package dev.purxiy.features.knife;

import net.minecraft.class_3675.class_307;

public final class KnifeNone {
   private static final String[] a;
   private static final String[] b;

   private KnifeNone() {
   }

   public static void surface(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      var0.shadow(var1, var2, var3, var4, var5, 22.0F + var6 * 22.0F, 0.0F, 0.0F, 6.0F + var6 * 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.3F + var6 * 0.14F));
      if (var7 > 0.005F) {
         var0.glow(var1, var2, var3, var4, var5, 28.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.16F * var7));
      }

      var0.glass(var1, var2, var3, var4, var5, dev.purxiy.ui.theme.ThemePalette.GLASS_TINT);
      var0.roundRectCorners(var1, var2, var3, var4, var5, 285212671, 167772159, 16777215, 50331647);
      var0.roundRectOutlineGradient(
         var1,
         var2,
         var3,
         var4,
         var5,
         1.0F,
         90.0F,
         dev.purxiy.gfx.GfxHelper_L.lerp(721420287, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.85F), var7),
         dev.purxiy.gfx.GfxHelper_L.lerp(150994943, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.35F), var7)
      );
   }

   public static void iconTile(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, float var4, String var5, float var6, float var7) {
      var0.roundRect(var1, var2, var3, var3, var4, dev.purxiy.gfx.GfxHelper_L.lerp(268435455, 402653183, var7));
      if (var6 > 0.005F) {
         var0.glow(var1, var2, var3, var3, var4, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.3F * var6));
         var0.pushAlpha(var6);
         var0.roundRectGradient(var1, var2, var3, var3, var4, 135.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.MAGENTA);
         var0.roundRectCorners(var1, var2, var3, var3, var4, 872415231, 352321535, 16777215, 16777215);
         var0.popAlpha();
      }

      var0.roundRectOutline(var1, var2, var3, var3, var4, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(318767103, 654311423, Math.max(var7, var6)));
      var0.icon(
         var5,
         var1 + var3 / 2.0F,
         var2 + var3 / 2.0F,
         var3 * 0.46F,
         dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var7), dev.purxiy.ui.theme.ThemePalette.TEXT, var6)
      );
   }

   public static float keyCap(dev.purxiy.gfx.GfxAlphaDepth var0, String var1, float var2, float var3, float var4, int var5) {
      float var6 = var0.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var1, var4);
      float var7 = var4 + 10.0F;
      float var8 = Math.max(var7, var6 + 12.0F);
      var0.roundRectBordered(var2, var3 - var7 / 2.0F, var8, var7, 6.0F, 318767103, 1.0F, 486539263);
      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var1, var2 + var8 / 2.0F, var3, var4, var5, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      return var8;
   }

   public static String keyName(int var0) {
      long var1 = 83147299312673L;
      if (var0 == -1) {
         int var4 = 1027457730 - 17304;
         int var5 = 1027457730 - 19468;
         int var6 = (int)var1;
         return "None";
      } else {
         String var3 = class_307.field_1668.method_1447(var0).method_27445().getString();
         String var10000;
         if (var3.isEmpty()) {
            var10000 = "Key " + var0;
         } else {
            var10000 = var3;
         }

         return var10000;
      }
   }
   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "å~¶¯\u0004qþ\u0096±";
      int var4 = "å~¶¯\u0004qþ\u0096±".length();
      char var1 = 4;
      int var0 = -1;

      while (true) {
         char[] var16;
         label38: {
            char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10003 = var10001.length;
            int var6 = 0;
            var16 = var10001;
            int var10 = var10003;
            char[] var23;
            int var10004;
            if (var10003 <= 1) {
               var23 = var10001;
               var10004 = var6;
            } else {
               var16 = var10001;
               var10 = var10003;
               if (var10003 <= var6) {
                  break label38;
               }

               var23 = var10001;
               var10004 = var6;
            }

            while (true) {
               var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                  case 0 -> 99;
                  case 1 -> 118;
                  case 2 -> 61;
                  case 3 -> 71;
                  case 4 -> 99;
                  case 5 -> 68;
                  default -> 92;
               });
               var6++;
               if (var10 == 0) {
                  var10004 = var10;
                  var23 = var16;
               } else {
                  if (var10 <= var6) {
                     break;
                  }

                  var23 = var16;
                  var10004 = var6;
               }
            }
         }

         String var30 = new String(var16).intern();
         byte var14 = -1;
         var5[var3++] = var30;
         if ((var0 += var1) >= var4) {
            a = var5;
            b = new String[2];
            break;
         }

         var1 = var2.charAt(var0);
      }
   }

}
