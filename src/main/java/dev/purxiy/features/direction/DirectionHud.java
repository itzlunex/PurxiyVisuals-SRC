package dev.purxiy.features.direction;

import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.Locale;
import net.minecraft.class_3532;

public final class DirectionHud extends HudElement {
   private static final float B = 150.0F;
   private static final float L = 22.0F;
   private static final float c = 180.0F;
   private static final String[] E;
   private static final String[] T;
   private final ModeSetting y;
   public static boolean i;
   public static boolean w;
   private static final String[] a;
   private static final String[] b;

   public DirectionHud() {
      super("direction", "Direction", "A compass strip that glides with your view", "compass", 0.5, 0.0);
      String[] var20 = new String[3];
      var20[0] = "Heading";
      var20[1] = "Yaw";
      var20[2] = "Off";
      this.y = this.mode("degrees", "Degrees", "Heading counts clockwise from north, yaw matches the debug screen", "Heading", var20);
      this.enabledByDefault();
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      var2[0] = 150.0F;
      var2[1] = 22.0F + (float)(this.y.is("Off") ? 0 : 10);
   }

   @Override
   protected void render(GfxAlphaDepth var1, HudHelper_W var2) {
      float var5 = var2.live() ? var2.player.method_5705(var2.partialTick) : 180.0F + 25.0F * (float)Math.sin((double)var2.time * 0.6);
      float var6 = (var5 % 360.0F + 360.0F) % 360.0F;
      this.panel(var1, 150.0F, 22.0F);
      float var7 = 75.0F;
      float var8 = 0.8333333F;
      var1.pushClip(0.0F, 0.0F, 150.0F, 22.0F, 7.0F);
      int var9 = (int)Math.floor((double)((var6 - 90.0F) / 15.0F)) * 15;

      for (int var10 = var9; (float)var10 <= var6 + 90.0F + 15.0F; var10 += 15) {
         float var11 = var7 + ((float)var10 - var6) * var8;
         float var12 = 1.0F - Math.abs(var11 - var7) / 75.0F;
         float var13 = Math.max(0.0F, Math.min(1.0F, var12 * 2.2F));
         if (!(var13 <= 0.01F)) {
            int var14 = Math.floorMod(var10, 360);
            if (var14 % 45 == 0) {
               String var15 = E[var14 / 45];
               boolean var16 = var15.length() == 1;
               int var17 = var15.equals("N") ? ThemePalette.PINK : (var16 ? ThemePalette.TEXT : ThemePalette.TEXT_2);
               String var18 = dev.purxiy.core.i18n.I18n.russian() ? T[var14 / 45] : var15;
               this.text(var1, var16 ? FontInterRegular.BOLD : FontInterRegular.SEMIBOLD, var18, var11, 11.5F, var16 ? 9.5F : 8.0F, GfxHelper_L.fade(var17, var13), FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
            } else {
               var1.roundRect(var11 - 0.5F, 8.5F, 1.0F, 5.0F, 0.5F, GfxHelper_L.fade(1509949439, var13));
            }
         }
      }

      var1.popClip();
      var1.roundRectGradient(var7 - 5.0F, 19.5F, 10.0F, 2.0F, 1.0F, 0.0F, ThemePalette.INDIGO, ThemePalette.MAGENTA);
      if (!this.y.is("Off")) {
         String var10000;
         if (this.y.is("Yaw")) {
            var10000 = String.format(Locale.ROOT, "%.1f°", class_3532.method_15393(var5));
         } else {
            var10000 = String.format(Locale.ROOT, "%d°", Math.round(var6 + 180.0F) % 360);
         }

         String var19 = var10000;
         this.text(var1, FontInterRegular.SEMIBOLD, var19, var7, 27.5F, 8.0F, ThemePalette.TEXT_2, FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }
   }
   static {
      long var7 = 19010049004151L;
      String[] var5 = new String[23];
      int var3 = 0;
      String var2 = "/½:\u0003c¥Á\b\u0007µ\u0083Z\u009c\u0015v\u000by\u0018\u00ad©CeUr\u008eáÄwö\u009b\u008f! \u0091ÞÛITu«\u0080\u000fj\u0082\u009cÛù.X\u0093\u0090\u0012NïËùú¡[Õ,\u0096a´\\\u0005Ùstú)\u0003Ï\u0019Æ*]y^}©\u001e\u001añªü\"Ïhä~/:°ÜDx*\u0090X\u008e*\t\"tÞ\u009cîI\u0082ìLº\u008d\u0004ü\u001e\"\u0002ҝТ\tFã\u0089Dnv%dY\u0003\u0016Z\f\u0002yT\t\u001ceæ\u0094\u0083l\u0098'î\u0007jØ\u0092¯v0c\u0002r´\u0007T(ú§±î\u0002\u0003EIR\u0002юӶ\u0003\u0005Ö\u009f\u0007ò\u0018ÃèÙS\u008b\u0007ü#ËÆ\u0097ÂÆ\u0002иӒ\u0002ўо\u0002ó\n\u0007º\u009e\u0088g5)\u000b";
      int var4 = "/½:\u0003c¥Á\b\u0007µ\u0083Z\u009c\u0015v\u000by\u0018\u00ad©CeUr\u008eáÄwö\u009b\u008f! \u0091ÞÛITu«\u0080\u000fj\u0082\u009cÛù.X\u0093\u0090\u0012NïËùú¡[Õ,\u0096a´\\\u0005Ùstú)\u0003Ï\u0019Æ*]y^}©\u001e\u001añªü\"Ïhä~/:°ÜDx*\u0090X\u008e*\t\"tÞ\u009cîI\u0082ìLº\u008d\u0004ü\u001e\"\u0002ҝТ\tFã\u0089Dnv%dY\u0003\u0016Z\f\u0002yT\t\u001ceæ\u0094\u0083l\u0098'î\u0007jØ\u0092¯v0c\u0002r´\u0007T(ú§±î\u0002\u0003EIR\u0002юӶ\u0003\u0005Ö\u009f\u0007ò\u0018ÃèÙS\u008b\u0007ü#ËÆ\u0097ÂÆ\u0002иӒ\u0002ўо\u0002ó\n\u0007º\u009e\u0088g5)\u000b"
         .length();
      char var1 = 'A';
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var24;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var6 = 0;
               var24 = var15;
               int _vf_len_1 = var10003;
               char[] var32;
               int var10004;
               if (var10003 <= 1) {
                  var32 = var15;
                  var10004 = var6;
               } else {
                  var24 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var32 = var15;
                  var10004 = var6;
               }

               while (true) {
                  var32[var10004] = (char)(var32[var10004] ^ switch (var6 % 7) {
                     case 0 -> 62;
                     case 1 -> 26;
                     case 2 -> 56;
                     case 3 -> 90;
                     case 4 -> 7;
                     case 5 -> 8;
                     default -> 110;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var32 = var24;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var32 = var24;
                     var10004 = var6;
                  }
               }
            }

            String var39 = new String(var24).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var39;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[23];
                     String[] var12 = new String[]{"S", null, null, null, null, null, null, null};
                     int var40 = -523755720 - -14998;
                     int var48 = 523755720 - 8724;
                     int var56 = (int)var7;
                     var12[1] = "SW";
                     var12[2] = "W";
                     int var41 = -523755720 - -15010;
                     var48 = -523755720 - -2405;
                     var56 = (int)var7;
                     var12[3] = "NW";
                     var12[4] = "N";
                     int var42 = -523755720 - -14992;
                     var48 = -523755720 - -7725;
                     var56 = (int)var7;
                     var12[5] = "NE";
                     var12[6] = "E";
                     int var43 = -523755720 - -15007;
                     var48 = -523755720 - -15251;
                     var56 = (int)var7;
                     var12[7] = "SE";
                     E = var12;
                     String[] var13 = new String[]{"Ю", null, null, null, null, null, null, null};
                     int var44 = -523755720 - -15000;
                     var48 = -523755720 - -23854;
                     var56 = (int)var7;
                     var13[1] = "ЮЗ";
                     var13[2] = "З";
                     int var45 = -523755720 - -14996;
                     var48 = -523755720 - -1046;
                     var56 = (int)var7;
                     var13[3] = "СЗ";
                     var13[4] = "С";
                     int var46 = -523755720 - -15009;
                     var48 = -523755720 - -6652;
                     var56 = (int)var7;
                     var13[5] = "СВ";
                     var13[6] = "В";
                     int var47 = -523755720 - -14999;
                     var48 = 523755720 - 23727;
                     var56 = (int)var7;
                     var13[7] = "ЮВ";
                     T = var13;
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var39;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "ÄÎ\u0003\u000b¤\u009b";
                  var4 = "ÄÎ\u0003\u000b¤\u009b".length();
                  var1 = 2;
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

}
