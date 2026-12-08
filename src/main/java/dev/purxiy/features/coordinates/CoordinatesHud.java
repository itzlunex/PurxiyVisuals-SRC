package dev.purxiy.features.coordinates;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.class_156;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import javax.annotation.Nullable;

public final class CoordinatesHud extends HudElement {
   private static final float t = 7.0F;
   private static final float q = 13.0F;
   private static final float e = 9.5F;
   private static final float i = 9.0F;
   private final ModeSetting v;
   private final ModeSetting u;
   private final BooleanSetting P;
   private final BooleanSetting M;
   private final BooleanSetting T;
   private final List<String[]> D;
   @Nullable
   private class_2338 L;
   @Nullable
   private class_1937 w;
   private String A;
   public static boolean U;
   public static boolean n;
   private static final String[] a;
   private static final String[] b;

   public CoordinatesHud() {
      super("coordinates", "Coordinates", "Where you are, always in view", "navigation", 0.0, 0.0);
      String[] var46 = new String[2];
      var46[0] = "Stacked";
      var46[1] = "Single line";
      this.v = this.mode("layout", "Layout", null, "Stacked", var46);
      String[] var48 = new String[2];
      var48[0] = "Blocks";
      var48[1] = "Decimals";
      this.u = this.mode("precision", "Precision", null, "Blocks", var48);
      this.P = this.bool("facing", "Facing", "The direction you are looking, like North (-Z)", true);
      this.M = this.bool("biome", "Biome", null, false);
      this.T = this.bool("other", "Other dimension", "Matching Overworld or Nether position", false);
      this.D = new ArrayList<>();
      this.A = "";
      this.enabledByDefault();
   }

   private String P(double var1, long var3) {
      boolean var5 = false;
      String var10000;
      if (this.u.is("Blocks")) {
         var10000 = Integer.toString((int)Math.floor(var1));
      } else {
         var10000 = String.format(Locale.ROOT, "%.1f", var1);
      }

      return var10000;
   }

   private void D(long var1, HudHelper_W var3) {
      long var8;
      boolean var10;
      double var11;
      double var15;
      String var18;
      boolean var19;
      CoordinatesHud var10000;
      label78: {
         long var4;
         float var17;
         var4 = var1 ^ 85809881489312L;
         long var6 = var1 ^ 74491195592972L;
         var8 = var1 ^ 66931235568339L;
         this.D.clear();
         var11 = 128.5;
         var10 = false;
         double var13 = 72.0;
         var15 = -340.3;
         var17 = 180.0F;
         var18 = "Cherry Grove";
         var19 = false;
         label74:
         if (!var10) {
            if (var3.live()) {
               var11 = var3.player.method_23317();
               var13 = var3.player.method_23318();
               var15 = var3.player.method_23321();
               var17 = var3.player.method_5705(var3.partialTick);
               var19 = var3.level.method_27983() == class_1937.field_25180;
               if (var10) {
                  break label74;
               }

               if (this.M.enabled()) {
                  label68: {
                     class_2338 var20 = var3.player.method_24515();
                     if (!var10) {
                        if (var20.equals(this.L) && var3.level == this.w) {
                           break label68;
                        }

                        this.L = var20;
                        this.w = var3.level;
                     }

                     Optional var28 = var3.level.method_23753(var20).method_40230().map(var2 -> {
                        int var10000x = -1484892030 + -((char)-3722);
                        int var10001x = 1484892030 + (char)-3547;
                        int var10002x = (int)var6;
                        return class_2561.method_43471(class_156.method_646("biome", var2.method_29177())).getString();
                     });
                     this.A = (String)var28.orElse("Unknown");
                  }

                  var18 = this.A;
               }
            }

            this.D.add(new String[]{"X", this.P(var11, var8)});
            this.D.add(new String[]{"Y", this.P(var13, var8)});
            var10000 = this;
            if (var10) {
               break label78;
            }

            this.D.add(new String[]{"Z", this.P(var15, var8)});
         }

         if (this.P.enabled()) {
            List var23 = this.D;
            String[] var29 = new String[2];
            int var36 = 1916636610 + 26708;
            var29[0] = "@compass";
            var29[1] = L(var4, var17);
            var23.add(var29);
         }

         var10000 = this;
      }

      BooleanSetting var24 = var10000.M;
      if (!var10) {
         if (var10000.M.enabled()) {
            List var25 = this.D;
            String[] var30 = new String[2];
            int var37 = 1916636610 + 26694;
            int var41 = -1916636610 - -2996;
            int var45 = (int)var1;
            var30[0] = "@trees";
            var30[1] = var18;
            var25.add(var30);
         }

         var24 = this.T;
      }

      boolean var26 = var24.enabled();
      if (!var10) {
         if (!var26) {
            return;
         }

         var26 = var19;
      }

      double var22 = var26 ? 8.0 : 0.125;
      List var27 = this.D;
      String[] var31 = new String[2];
      String[] var33 = var31;
      byte var35 = 0;
      int var38 = 1916636610 + 26706;
      int var42 = 1916636610 + 6229;
      int var46 = (int)var1;
      String var39 = "@globe";
      if (!var10) {
         var31[0] = "@globe";
         var33 = var31;
         var35 = 1;
         if (var19) {
            var38 = 1916636610 + 26697;
            var42 = 1916636610 + 10547;
            var46 = (int)var1;
            var39 = "Overworld  ";
         } else {
            var39 = a(1916636610 + 26714, 1916636610 + 11749, (int)var1);
         }
      }

      String var44 = this.P(var11 * var22, var8);
      String var48 = this.P(var15 * var22, var8);
      var33[var35] = var39 + var44 + ", " + var48;
      var27.add(var31);
   }

   private static String L(long var0, float var2) {
      float var3 = (var2 % 360.0F + 360.0F) % 360.0F;
      int var4 = Math.round(var3 / 90.0F) % 4;

      return switch (var4) {
         case 0 -> {
            int var7 = 1505601090 - (char)-17250;
            int var9 = -1505601090 - -((char)-8988);
            int var11 = (int)var0;
            yield "South  +Z";
         }
         case 1 -> {
            int var6 = 1505601090 - (char)-17262;
            int var8 = 1505470020 + (char)-4700;
            int var10 = (int)var0;
            yield "West  -X";
         }
         case 2 -> {
            int var5 = 1505601090 - (char)-17251;
            yield "North  -Z";
         }
         default -> a(1505601090 - (char)-17272, -1505601090 - -((char)-873), (int)var0);
      };
   }

   private boolean u(long var1) {
      return this.v.is("Single line");
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected float cornerRadius() {
      long var1 = 83844129632745L;
      long var3 = var1 ^ 116076312021056L;
      return this.u(var3) ? 10.0F : 7.0F;
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      long var3 = 110101566893888L;
      long var5 = var3 ^ 72500658624233L;
      long var7 = var3 ^ 109055510405135L;
      this.D(var7, var1);
      if (this.u(var5)) {
         float var13 = 7.0F;

         for (int var15 = 0; var15 < 3; var15++) {
            var13 += FontInterRegular.SEMIBOLD.width(this.D.get(var15)[0], 9.0F) + 4.0F + FontInterRegular.MEDIUM.width(TextHudElement.stable(this.D.get(var15)[1]), 9.5F);
            var13 += var15 < 2 ? 9.0F : 0.0F;
         }

         var2[0] = var13 + 7.0F;
         var2[1] = 20.0F;
      } else {
         float var9 = 60.0F;

         for (String[] var11 : this.D) {
            float var12 = var11[0].startsWith("@") ? 14.0F : FontInterRegular.SEMIBOLD.width(var11[0], 9.0F) + 6.0F;
            var9 = Math.max(var9, var12 + FontInterRegular.MEDIUM.width(TextHudElement.stable(var11[1]), 9.5F));
         }

         var2[0] = 7.0F + var9 + 7.0F;
         var2[1] = 5.0F + (float)this.D.size() * 13.0F + 5.0F;
      }
   }

   @Override
   protected void render(dev.purxiy.gfx.GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 53531637551652L;
      long var5 = var3 ^ 23625188371341L;
      float var7 = this.contentWidth();
      float var8 = this.contentHeight();
      this.panel(var1, 0.0F, 0.0F, var7, var8, this.cornerRadius());
      if (this.u(var5)) {
         float var12 = 7.0F;

         for (int var14 = 0; var14 < 3; var14++) {
            var12 += this.text(var1, FontInterRegular.SEMIBOLD, this.D.get(var14)[0], var12, 10.0F, 9.0F, accent(), dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE) + 4.0F;
            this.text(var1, FontInterRegular.MEDIUM, this.D.get(var14)[1], var12, 10.0F, 9.5F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            var12 += FontInterRegular.MEDIUM.width(TextHudElement.stable(this.D.get(var14)[1]), 9.5F);
            if (var14 < 2) {
               var1.circle(var12 + 4.5F, 10.0F, 0.9F, ThemePalette.TEXT_3);
               var12 += 9.0F;
            }
         }
      } else {
         float var9 = 11.5F;

         for (int var10 = 0; var10 < this.D.size(); var10++) {
            String[] var11 = this.D.get(var10);
            if (var10 == 3) {
               var1.rect(7.0F, var9 - 6.5F - 0.5F, var7 - 14.0F, 1.0F, 318767103);
            }

            if (var11[0].startsWith("@")) {
               this.icon(var1, var11[0].substring(1), 11.5F, var9, 9.0F, accent());
               this.text(var1, FontInterRegular.MEDIUM, var11[1], 21.0F, var9, 9.0F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            } else {
               this.text(var1, FontInterRegular.SEMIBOLD, var11[0], 7.0F, var9, 9.0F, accent(), dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
               this.text(var1, FontInterRegular.MEDIUM, var11[1], 19.0F, var9, 9.5F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            }

            var9 += 13.0F;
         }
      }
   }
   static {
      String[] var5 = new String[37];
      int var3 = 0;
      String var2 = "\u009eÅ\u0000Ù)SîÏ\bõ\"\\¼ý\u0000×ç\u0006\u0087\u0089ér\u009f\u007f\u00079\u0091\u0003j\rj¤\u001dæ¨xÃè)Êõº`,\u0011àUn¢ù¯ôXÇæLê,Ã\u0085Â\u0018\u0006\u0089Ý ^>¥\u0004!ÀèT\b\u0086î_½?íi:\u0007\u007f\\\u0007\u0087ÂiÓ\u000bÉ<\u0012eÆ\u000f~ßB\b¨\u000b¯àÞþ_|M±$Åd\bl-?Ù\u0091¬\\r\tÚw<pl?Ç\u000e\u0012\bû\u008c$2=ªÍð\fÆ÷ê(\u00ad\rÎ+OÙb\u0097\u0006È§AÑà\u0090\u000b?xX\u0004þ\u009eS¦òiW% 2ø©Æ\u001e´{Õ×)r¢\u0097\u009cÙ\u0001¢ª\u009edê>`õæl¬ÿ\u0019Èï¹Ù}5E\u0006ù¤Ûw\u0013U\u0006ð\u0000X^\u0019<\u0006Ï&9'O_\u0006´Î#<Né\u000b¾\u000fËÐÔ\u0002{þx\u008bG\n~wf\u000bX\t\u0093\u009e'\u0085\u0006\u001e}Úìù¬\u000f\u008f·C¨4±¹àrA!Ù£.Å\tb§\u000fj\n|\u000bf\u008b\u0005dy±Ç\u009a\u000b\u0087;ÈV´ÒwäùÈw\u0005mé´Õ:\tï\u0005t\u0097\u0091e\u0010>¼\tôN®þ-H\u0087\u009dN\u0005Jißs§\u0002ç\u0014\u0005N\u0083ô\u00982";
      int var4 = "\u009eÅ\u0000Ù)SîÏ\bõ\"\\¼ý\u0000×ç\u0006\u0087\u0089ér\u009f\u007f\u00079\u0091\u0003j\rj¤\u001dæ¨xÃè)Êõº`,\u0011àUn¢ù¯ôXÇæLê,Ã\u0085Â\u0018\u0006\u0089Ý ^>¥\u0004!ÀèT\b\u0086î_½?íi:\u0007\u007f\\\u0007\u0087ÂiÓ\u000bÉ<\u0012eÆ\u000f~ßB\b¨\u000b¯àÞþ_|M±$Åd\bl-?Ù\u0091¬\\r\tÚw<pl?Ç\u000e\u0012\bû\u008c$2=ªÍð\fÆ÷ê(\u00ad\rÎ+OÙb\u0097\u0006È§AÑà\u0090\u000b?xX\u0004þ\u009eS¦òiW% 2ø©Æ\u001e´{Õ×)r¢\u0097\u009cÙ\u0001¢ª\u009edê>`õæl¬ÿ\u0019Èï¹Ù}5E\u0006ù¤Ûw\u0013U\u0006ð\u0000X^\u0019<\u0006Ï&9'O_\u0006´Î#<Né\u000b¾\u000fËÐÔ\u0002{þx\u008bG\n~wf\u000bX\t\u0093\u009e'\u0085\u0006\u001e}Úìù¬\u000f\u008f·C¨4±¹àrA!Ù£.Å\tb§\u000fj\n|\u000bf\u008b\u0005dy±Ç\u009a\u000b\u0087;ÈV´ÒwäùÈw\u0005mé´Õ:\tï\u0005t\u0097\u0091e\u0010>¼\tôN®þ-H\u0087\u009dN\u0005Jißs§\u0002ç\u0014\u0005N\u0083ô\u00982"
         .length();
      char var1 = '\b';
      int var8 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var8, var8 + var1);
         int var10001 = -1;

         while (true) {
            char[] var20;
            label47: {
               char[] var11 = var10000.toCharArray();
               int var10003 = var11.length;
               int var6 = 0;
               var20 = var11;
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 51;
                     case 1 -> 12;
                     case 2 -> 26;
                     case 3 -> 64;
                     case 4 -> 8;
                     case 5 -> 69;
                     default -> 102;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var28 = var20;
                     var10004 = var6;
                  }
               }
            }

            String var35 = new String(var20).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[37];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "ô\u008fYuÍ®Do\u0017,E[Ï®¸^H¨ø\u000ePFoÿ¢]ò¤æÛ\u000b\u007fg(ª¸\u0012 v¹×\u008a,\u0098\u008es\u0007x\u009a+\u000b\bF\u0004";
                  var4 = "ô\u008fYuÍ®Do\u0017,E[Ï®¸^H¨ø\u000ePFoÿ¢]ò¤æÛ\u000b\u007fg(ª¸\u0012 v¹×\u008a,\u0098\u008es\u0007x\u009a+\u000b\bF\u0004".length();
                  var1 = '.';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 14676) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 151;
            case 1 -> 156;
            case 2 -> 0;
            case 3 -> 40;
            case 4 -> 240;
            case 5 -> 219;
            case 6 -> 191;
            case 7 -> 86;
            case 8 -> 228;
            case 9 -> 39;
            case 10 -> 53;
            case 11 -> 141;
            case 12 -> 119;
            case 13 -> 244;
            case 14 -> 78;
            case 15 -> 148;
            case 16 -> 187;
            case 17 -> 73;
            case 18 -> 215;
            case 19 -> 80;
            case 20 -> 130;
            case 21 -> 2;
            case 22 -> 213;
            case 23 -> 90;
            case 24 -> 210;
            case 25 -> 173;
            case 26 -> 147;
            case 27 -> 127;
            case 28 -> 164;
            case 29 -> 126;
            case 30 -> 152;
            case 31 -> 79;
            case 32 -> 87;
            case 33 -> 4;
            case 34 -> 217;
            case 35 -> 25;
            case 36 -> 13;
            case 37 -> 70;
            case 38 -> 176;
            case 39 -> 83;
            case 40 -> 36;
            case 41 -> 106;
            case 42 -> 60;
            case 43 -> 206;
            case 44 -> 203;
            case 45 -> 5;
            case 46 -> 123;
            case 47 -> 202;
            case 48 -> 218;
            case 49 -> 103;
            case 50 -> 61;
            case 51 -> 133;
            case 52 -> 41;
            case 53 -> 174;
            case 54 -> 195;
            case 55 -> 221;
            case 56 -> 254;
            case 57 -> 181;
            case 58 -> 200;
            case 59 -> 196;
            case 60 -> 52;
            case 61 -> 19;
            case 62 -> 23;
            case 63 -> 11;
            case 64 -> 56;
            case 65 -> 18;
            case 66 -> 197;
            case 67 -> 241;
            case 68 -> 94;
            case 69 -> 245;
            case 70 -> 95;
            case 71 -> 175;
            case 72 -> 37;
            case 73 -> 179;
            case 74 -> 233;
            case 75 -> 193;
            case 76 -> 107;
            case 77 -> 212;
            case 78 -> 166;
            case 79 -> 117;
            case 80 -> 208;
            case 81 -> 168;
            case 82 -> 169;
            case 83 -> 44;
            case 84 -> 160;
            case 85 -> 59;
            case 86 -> 226;
            case 87 -> 171;
            case 88 -> 91;
            case 89 -> 26;
            case 90 -> 22;
            case 91 -> 42;
            case 92 -> 47;
            case 93 -> 162;
            case 94 -> 49;
            case 95 -> 255;
            case 96 -> 139;
            case 97 -> 46;
            case 98 -> 232;
            case 99 -> 54;
            case 100 -> 220;
            case 101 -> 146;
            case 102 -> 45;
            case 103 -> 242;
            case 104 -> 64;
            case 105 -> 10;
            case 106 -> 43;
            case 107 -> 205;
            case 108 -> 248;
            case 109 -> 222;
            case 110 -> 209;
            case 111 -> 155;
            case 112 -> 201;
            case 113 -> 180;
            case 114 -> 109;
            case 115 -> 252;
            case 116 -> 104;
            case 117 -> 167;
            case 118 -> 63;
            case 119 -> 32;
            case 120 -> 101;
            case 121 -> 15;
            case 122 -> 21;
            case 123 -> 229;
            case 124 -> 161;
            case 125 -> 111;
            case 126 -> 198;
            case 127 -> 224;
            case 128 -> 67;
            case 129 -> 14;
            case 130 -> 143;
            case 131 -> 230;
            case 132 -> 31;
            case 133 -> 27;
            case 134 -> 9;
            case 135 -> 100;
            case 136 -> 82;
            case 137 -> 192;
            case 138 -> 77;
            case 139 -> 93;
            case 140 -> 69;
            case 141 -> 62;
            case 142 -> 124;
            case 143 -> 57;
            case 144 -> 211;
            case 145 -> 132;
            case 146 -> 140;
            case 147 -> 231;
            case 148 -> 137;
            case 149 -> 170;
            case 150 -> 92;
            case 151 -> 38;
            case 152 -> 159;
            case 153 -> 194;
            case 154 -> 8;
            case 155 -> 84;
            case 156 -> 120;
            case 157 -> 154;
            case 158 -> 65;
            case 159 -> 165;
            case 160 -> 74;
            case 161 -> 3;
            case 162 -> 136;
            case 163 -> 243;
            case 164 -> 71;
            case 165 -> 81;
            case 166 -> 204;
            case 167 -> 35;
            case 168 -> 177;
            case 169 -> 28;
            case 170 -> 72;
            case 171 -> 88;
            case 172 -> 144;
            case 173 -> 48;
            case 174 -> 110;
            case 175 -> 114;
            case 176 -> 149;
            case 177 -> 214;
            case 178 -> 50;
            case 179 -> 251;
            case 180 -> 238;
            case 181 -> 237;
            case 182 -> 138;
            case 183 -> 66;
            case 184 -> 189;
            case 185 -> 246;
            case 186 -> 150;
            case 187 -> 96;
            case 188 -> 6;
            case 189 -> 97;
            case 190 -> 184;
            case 191 -> 236;
            case 192 -> 108;
            case 193 -> 178;
            case 194 -> 105;
            case 195 -> 58;
            case 196 -> 186;
            case 197 -> 115;
            case 198 -> 55;
            case 199 -> 185;
            case 200 -> 158;
            case 201 -> 121;
            case 202 -> 227;
            case 203 -> 225;
            case 204 -> 128;
            case 205 -> 75;
            case 206 -> 235;
            case 207 -> 131;
            case 208 -> 249;
            case 209 -> 16;
            case 210 -> 98;
            case 211 -> 125;
            case 212 -> 239;
            case 213 -> 253;
            case 214 -> 68;
            case 215 -> 188;
            case 216 -> 12;
            case 217 -> 135;
            case 218 -> 102;
            case 219 -> 153;
            case 220 -> 223;
            case 221 -> 142;
            case 222 -> 51;
            case 223 -> 20;
            case 224 -> 89;
            case 225 -> 24;
            case 226 -> 182;
            case 227 -> 190;
            case 228 -> 30;
            case 229 -> 85;
            case 230 -> 118;
            case 231 -> 199;
            case 232 -> 134;
            case 233 -> 116;
            case 234 -> 234;
            case 235 -> 250;
            case 236 -> 183;
            case 237 -> 76;
            case 238 -> 247;
            case 239 -> 99;
            case 240 -> 1;
            case 241 -> 216;
            case 242 -> 113;
            case 243 -> 122;
            case 244 -> 172;
            case 245 -> 29;
            case 246 -> 112;
            case 247 -> 145;
            case 248 -> 163;
            case 249 -> 7;
            case 250 -> 34;
            case 251 -> 157;
            case 252 -> 207;
            case 253 -> 33;
            case 254 -> 17;
            default -> 129;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }
}
