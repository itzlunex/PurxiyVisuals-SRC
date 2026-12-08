package dev.purxiy.features.clock;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.hud.base.TextHudElement;
import dev.purxiy.core.i18n.I18n;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class ClockHud extends TextHudElement {
   private static final DateTimeFormatter H;
   private static final DateTimeFormatter j;
   private static final DateTimeFormatter X;
   private static final DateTimeFormatter I;
   private static final DateTimeFormatter B;
   private static final DateTimeFormatter A;
   private final ModeSetting f;
   private final BooleanSetting K;
   private final BooleanSetting w;
   public static int T;
   public static int e;
   private static final String[] a;
   private static final String[] b;

   public ClockHud() {
      super("clock", "Clock", "Real-world time", "clock", 0.0, 0.0);
      String[] var31 = new String[2];
      var31[0] = "24h";
      var31[1] = "12h";
      this.f = this.mode("format", "Format", null, "24h", var31);
      this.K = this.bool("seconds", "Seconds", null, false);
      this.w = this.bool("date", "Date", "Today's date next to the time", false);
   }

   @Override
   protected String value(HudHelper_W var1) {
      LocalDateTime var4 = LocalDateTime.now();
      boolean var5 = this.f.is("12h");
      DateTimeFormatter var6 = var5 ? (this.K.enabled() ? I : X) : (this.K.enabled() ? j : H);
      return var4.format(var6);
   }

   @Override
   protected String sample() {
      return this.value(null);
   }

   @Override
   protected String label(HudHelper_W var1) {
      LocalDateTime var4 = LocalDateTime.now();
      String var7;
      if (this.f.is("12h")) {
         if (var4.getHour() < 12) {
            var7 = "AM";
         } else {
            int var8 = 1818596250 - (char)-29368;
            var7 = "PM";
         }
      } else {
         var7 = null;
      }

      String var5 = var7;
      if (this.w.enabled()) {
         String var6 = var4.format(dev.purxiy.core.i18n.I18n.russian() ? A : B);
         if (var5 == null) {
            var7 = var6;
         } else {
            var7 = var5 + "  " + var6;
         }

         return var7;
      } else {
         return var5;
      }
   }
   static {
      long var7 = 13385379548867L;
      String[] var5 = new String[25];
      int var3 = 0;
      String var2 = "\u0093s'\u0094Ë\u0098\u0003\u008f1\u0003\u0005øÐÖ\u008dA\u0005Vk'ú\u007f\u0003\u0096-C\u0004¼n\u0012È\u0005/Q\u0013\u0013\u0000\u0007Çn/~ö\u0097K\u0007\u0089\u0085´µ\u001e»\u0088\u0004[ç^Á\u000717ÕU©ò \u0004´ö\u0087ã\u000fqRÚúIw\u008b\u0096£\u0007 \u000eç\u0013N\u0006\u008b»\u0000\u008d/»\u0005\\÷£\u0082¯\u0005@Åå/'\u0005\u0095Q\u009aV\u0088\u0002\u0018*\u0003>`5\u0002z\u0019\u0002v²\u0002ü>\u0003ùq®";
      int var4 = "\u0093s'\u0094Ë\u0098\u0003\u008f1\u0003\u0005øÐÖ\u008dA\u0005Vk'ú\u007f\u0003\u0096-C\u0004¼n\u0012È\u0005/Q\u0013\u0013\u0000\u0007Çn/~ö\u0097K\u0007\u0089\u0085´µ\u001e»\u0088\u0004[ç^Á\u000717ÕU©ò \u0004´ö\u0087ã\u000fqRÚúIw\u008b\u0096£\u0007 \u000eç\u0013N\u0006\u008b»\u0000\u008d/»\u0005\\÷£\u0082¯\u0005@Åå/'\u0005\u0095Q\u009aV\u0088\u0002\u0018*\u0003>`5\u0002z\u0019\u0002v²\u0002ü>\u0003ùq®"
         .length();
      char var1 = 6;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var35;
            label47: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var6 = 0;
               var35 = var19;
               int _vf_len_1 = var10003;
               char[] var50;
               int var10004;
               if (var10003 <= 1) {
                  var50 = var19;
                  var10004 = var6;
               } else {
                  var35 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var50 = var19;
                  var10004 = var6;
               }

               while (true) {
                  var50[var10004] = (char)(var50[var10004] ^ switch (var6 % 7) {
                     case 0 -> 60;
                     case 1 -> 88;
                     case 2 -> 10;
                     case 3 -> 30;
                     case 4 -> 51;
                     case 5 -> 125;
                     default -> 35;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var50 = var35;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var50 = var35;
                     var10004 = var6;
                  }
               }
            }

            String var57 = new String(var35).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var57;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[25];
                     int var12 = -2033551050 - -((char)-13485);
                     var10001 = -2033419980 + -((char)-30);
                     int var41 = (int)var7;
                     H = DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT);
                     int var13 = -2033551050 - -((char)-13470);
                     var10001 = 2033551050 - (char)-2509;
                     int var42 = (int)var7;
                     j = DateTimeFormatter.ofPattern("HH:mm:ss", Locale.ROOT);
                     int var14 = -2033551050 - -((char)-13484);
                     var10001 = -2033551050 - -((char)-30734);
                     int var43 = (int)var7;
                     X = DateTimeFormatter.ofPattern("h:mm", Locale.ROOT);
                     int var15 = -2033551050 - -((char)-13487);
                     var10001 = 2033551050 - (char)-16821;
                     int var44 = (int)var7;
                     I = DateTimeFormatter.ofPattern("h:mm:ss", Locale.ROOT);
                     int var16 = -2033551050 - -((char)-13493);
                     var10001 = -2033551050 - -((char)-1027);
                     int var45 = (int)var7;
                     B = DateTimeFormatter.ofPattern("d MMM", Locale.ENGLISH);
                     int var17 = -2033551050 - -((char)-13463);
                     var10001 = 2033551050 - (char)-1563;
                     int var46 = (int)var7;
                     var10001 = -2033551050 - -((char)-13467);
                     int var47 = -2033551050 - -((char)-2812);
                     int var58 = (int)var7;
                     A = DateTimeFormatter.ofPattern("d MMM", Locale.forLanguageTag("ru"));
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var57;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "_e\u001d\u0095ÁöÎC\u001d¾là{ÿ»\u009f\u0007¶(__\u008f\t#ÆT\u009av¦Q±Z$\u001bK\u0090» ";
                  var4 = "_e\u001d\u0095ÁöÎC\u001d¾là{ÿ»\u009f\u0007¶(__\u008f\t#ÆT\u009av¦Q±Z$\u001bK\u0090» ".length();
                  var1 = '\b';
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

}
