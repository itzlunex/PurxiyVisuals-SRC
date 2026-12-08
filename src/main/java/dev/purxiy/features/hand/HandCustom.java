package dev.purxiy.features.hand;

import java.util.List;
import javax.annotation.Nullable;

public final class HandCustom {
   public static final String k;
   public static final String K;
   public static final String g;
   public static final String Q;
   public static final String R;
   public static final String t;
   public static final List<HandCustom.Inner_b> P;
   private static final String[] a;
   private static final String[] b;

   private HandCustom() {
   }

   static String[] names() {
      String[] var2 = new String[P.size() + 1];

      for (int var3 = 0; var3 < P.size(); var3++) {
         var2[var3] = P.get(var3).name();
      }

      int var10001 = P.size();
      var2[var10001] = "Custom";
      return var2;
   }

   @Nullable
   public static HandCustom.Inner_b byName(String var0) {
      for (HandCustom.Inner_b var2 : P) {
         if (var2.name().equals(var0)) {
            return var2;
         }
      }

      return null;
   }
   static {
      long var7 = 27218108384971L;
      String[] var5 = new String[22];
      int var3 = 0;
      String var2 = "æ\f^ÕS'x\u0003Ñòø\u0006#'L;¬E\u000fßm=:eSÙ\u0019g\u0015·®µ\u0085D\u0007b\u0091z°¹¾\u009c!g\u001f.tyÞ¡eÈá\u0086 ×q\u0082?b5Å_µÊ¿blõ`íóF|ª)\u00070F3\u0005à\u008aÖ\u0004¸a¾}\u0017\u0006\u0092h5ö\u000fÈÈ$H4å]tö³$WÙ÷sî\u0089\u0006l\u0083¥¯\u0091×\nÔÔ¢\t\u008d¼ôYÂ#\u00070F0Jðáµ\u0004ÒXóZ\u0007Y\n©\u0015\u00ad?§\t÷(î:{\u0087\u0081\u0098¸#\fI±\u009c7ã&îð8,òã\u0087;éì\u008a\u008b&XÍô\u0085q¢1\u0090\"êÅX\u0093²ß\u0007](\u009eÈU3`\u0003\u0000\fÂ\u0012Ý\u0081ô\u0013\u0082x?\u008cÏ\r=!õa4zy\u001e\n`FÒ\u0095Ã*P\u0000¥\u008b";
      int var4 = "æ\f^ÕS'x\u0003Ñòø\u0006#'L;¬E\u000fßm=:eSÙ\u0019g\u0015·®µ\u0085D\u0007b\u0091z°¹¾\u009c!g\u001f.tyÞ¡eÈá\u0086 ×q\u0082?b5Å_µÊ¿blõ`íóF|ª)\u00070F3\u0005à\u008aÖ\u0004¸a¾}\u0017\u0006\u0092h5ö\u000fÈÈ$H4å]tö³$WÙ÷sî\u0089\u0006l\u0083¥¯\u0091×\nÔÔ¢\t\u008d¼ôYÂ#\u00070F0Jðáµ\u0004ÒXóZ\u0007Y\n©\u0015\u00ad?§\t÷(î:{\u0087\u0081\u0098¸#\fI±\u009c7ã&îð8,òã\u0087;éì\u008a\u008b&XÍô\u0085q¢1\u0090\"êÅX\u0093²ß\u0007](\u009eÈU3`\u0003\u0000\fÂ\u0012Ý\u0081ô\u0013\u0082x?\u008cÏ\r=!õa4zy\u001e\n`FÒ\u0095Ã*P\u0000¥\u008b"
         .length();
      char var1 = 7;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label47: {
               char[] var20 = var10000.toCharArray();
               int var10003 = var20.length;
               int var6 = 0;
               var36 = var20;
               int _vf_len_1 = var10003;
               char[] var52;
               int var10004;
               if (var10003 <= 1) {
                  var52 = var20;
                  var10004 = var6;
               } else {
                  var36 = var20;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var52 = var20;
                  var10004 = var6;
               }

               while (true) {
                  var52[var10004] = (char)(var52[var10004] ^ switch (var6 % 7) {
                     case 0 -> 11;
                     case 1 -> 48;
                     case 2 -> 17;
                     case 3 -> 118;
                     case 4 -> 117;
                     case 5 -> 123;
                     default -> 60;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var52 = var36;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var52 = var36;
                     var10004 = var6;
                  }
               }
            }

            String var59 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var59;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[22];
                     int var12 = 900639050;
                     var10001 = 900660644;
                     int var42 = (int)var7;
                     K = "Low";
                     int var13 = 900639069;
                     var10001 = -900637815;
                     int var43 = (int)var7;
                     R = "Centred";
                     int var14 = 900639067;
                     var10001 = 900657438;
                     int var44 = (int)var7;
                     k = "Vanilla";
                     int var15 = 900639065;
                     var10001 = -900652442;
                     int var45 = (int)var7;
                     t = "Custom";
                     int var16 = 900639056;
                     var10001 = -900635255;
                     int var46 = (int)var7;
                     g = "Compact";
                     int var17 = 900639068;
                     var10001 = 900653528;
                     int var47 = (int)var7;
                     Q = "Wide";
                     int var48 = 900581970 + (char)-8444;
                     int var60 = 900581970 + (char)-4132;
                     int var64 = (int)var7;
                     int var61 = 900581970 + (char)-8447;
                     var64 = -900713040 - -((char)-9694);
                     int var70 = (int)var7;
                     var64 = 900581970 + (char)-8449;
                     var70 = -900713040 - -((char)-4513);
                     int var78 = (int)var7;
                     HandCustom.Inner_b var18 = new HandCustom.Inner_b("Vanilla", "Where Minecraft puts it", "rotate-ccw", new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0});
                     int var62 = 900581970 + (char)-8440;
                     var64 = -900581970 + -((char)-14699);
                     var70 = (int)var7;
                     var64 = 900581970 + (char)-8436;
                     var70 = -900713040 - -((char)-3180);
                     var78 = (int)var7;
                     var70 = 900581970 + (char)-8457;
                     var78 = -900713040 - -((char)-11368);
                     HandCustom.Inner_b var33 = new HandCustom.Inner_b("Low", "Lower, so more of the world shows", "arrow-down-to-line", new double[]{0.03, -0.12, 0.02, 4.0, 0.0, 0.0, 1.0});
                     var64 = 900581970 + (char)-8435;
                     var70 = 900581970 + (char)-8466;
                     var78 = (int)var7;
                     var70 = 900581970 + (char)-8452;
                     var78 = -900713040 - -((char)-12748);
                     var78 = 900581970 + (char)-8458;
                     HandCustom.Inner_b var49 = new HandCustom.Inner_b("Compact", "Smaller and tucked into the corner", "minimize-2", new double[]{0.05, -0.05, 0.02, 0.0, 0.0, 0.0, 0.8});
                     var70 = 900581970 + (char)-8443;
                     var78 = 900581970 + (char)-8160;
                     var78 = 900581970 + (char)-8451;
                     HandCustom.Inner_b var63 = new HandCustom.Inner_b("Wide", "Further out to the side", "move-horizontal", new double[]{0.14, -0.03, 0.0, 0.0, 6.0, 0.0, 1.0});
                     var78 = 900581970 + (char)-8455;
                     P = List.of(
                        var18,
                        var33,
                        var49,
                        var63,
                        new HandCustom.Inner_b("Centred", "In front of you, near the crosshair", "crosshair", new double[]{-0.34, -0.02, -0.04, 0.0, -8.0, 0.0, 0.9})
                     );
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var59;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "¥æ8\u0003\u0004J\u0005ÄD¹\u000e\u009búªá\u0014\u0000m\u0012¢\u009dI%\"\u001bÄKD\u001f¹âº¶m\u008fyØìæ\u009aÆAf\u001c\u0014×ùP¹\u0011\u001dõmB Ô\u001aþ";
                  var4 = "¥æ8\u0003\u0004J\u0005ÄD¹\u000e\u009búªá\u0014\u0000m\u0012¢\u009dI%\"\u001bÄKD\u001f¹âº¶m\u008fyØìæ\u009aÆAf\u001c\u0014×ùP¹\u0011\u001dõmB Ô\u001aþ"
                     .length();
                  var1 = 23;
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

   public static record Inner_b(String X, String K, String B, double[] m) {
      public String name() {
         return this.X;
      }

      public String description() {
         return this.K;
      }

      public String icon() {
         return this.B;
      }

      public double[] values() {
         return this.m;
      }
   }
}
