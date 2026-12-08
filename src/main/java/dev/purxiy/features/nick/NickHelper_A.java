package dev.purxiy.features.nick;

import java.lang.Character.UnicodeScript;
import java.util.Arrays;

final class NickHelper_A {
   static final int K = 0;
   static final int n = 1;
   static final int d;
   private static final String y;
   private static final String o;
   private static final int[] w;
   private static final char[] I;
   private static final String[] a;
   private static final String[] b;

   private NickHelper_A() {
   }

   static int fold(int var0) {
      if (var0 >= 128) {
         if (var0 >= 65281 && var0 <= 65374) {
            return fold(var0 - 65248);
         } else if (var0 >= 119808 && var0 <= 120483) {
            return 97 + (var0 - 119808) % 52 % 26;
         } else if (var0 >= 120782 && var0 <= 120831) {
            return 48 + (var0 - 120782) % 10;
         } else if (var0 >= 9398 && var0 <= 9423) {
            return 97 + var0 - 9398;
         } else if (var0 >= 9424 && var0 <= 9449) {
            return 97 + var0 - 9424;
         } else if (var0 >= 9312 && var0 <= 9320) {
            return 49 + var0 - 9312;
         } else if (var0 == 9450) {
            return 48;
         } else {
            int var1 = Arrays.binarySearch(w, var0);
            return var1 >= 0 ? I[var1] : Character.toLowerCase(var0);
         }
      } else {
         return var0 >= 65 && var0 <= 90 ? var0 + 32 : var0;
      }
   }

   static boolean isWord(int var0, int var1) {
      return var1 < 128
         ? var1 >= 97 && var1 <= 122 || var1 >= 48 && var1 <= 57 || var1 == 95
         : Character.isLetterOrDigit(var0) && UnicodeScript.of(var0) == UnicodeScript.LATIN;
   }

   static boolean ignorable(int var0) {
      return var0 >= 128 && Character.getType(var0) == 16;
   }

   static int variant(int var0) {
      if (var0 >= 65281 && var0 <= 65374) {
         return 2;
      } else {
         if (var0 >= 128) {
            if ("ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".indexOf(var0) >= 0) {
               return 1;
            }
         }

         return 0;
      }
   }

   static int restyle(int var0, int var1) {
      if (var1 != 1) {
         return var1 == 2 && var0 > 32 && var0 < 127 ? var0 + 65248 : var0;
      } else {
         int var4 = var0 >= 65 && var0 <= 90 ? var0 + 32 : var0;
         int var10000;
         if (var4 >= 97 && var4 <= 122) {
            var10000 = 41024910 - (char)-21704;
            var10000 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".charAt(var4 - 97);
         } else {
            var10000 = var0;
         }

         return var10000;
      }
   }

   static int plain(int var0) {
      return var0 >= 65281 && var0 <= 65374 ? var0 - 65248 : var0;
   }
   static {
      long var9 = 58626891772081L;
      String[] var7 = new String[6];
      int var5 = 0;
      String var4 = "ᵴ˗ᵎᴼᶦ\ua7e3ˠȴȑᵇᵧːᵺʳᴎᷝĀɉꝋᵓ᷐ᷓᶍ\u0082ɒᷩ\u008e⅙\"↧E⅘º⇜¸⅒Þↁ:℞ú™;↡&↛¸↦zℳXℯè⅖\u0081⅌7⇏Á\u218f\u008f⇈\\⅑\u0018⇇¢↮\u008f⇍\u0014ⅺDↇ¾℠\u009a⇆|ᷬFᴀV᷑ÎᶹÛᷓ\u0007ᴋ\u00ad᷑¼ȇ\u0098\u20c6®˗²ᶕsșõᴟÐ\u208fpᵚ.ᷴ\u0086ɓ\u0095ʉ\u0094ᴴ\n᷒,ᴛìʍ¾ˢ\u0087ʙ·ᷣ³\u202c\u0082óµ\u000bW_A₫ø‘Ñ\u206aö\u206eè\u209d\u0016\u20f4\u0000‡Â\u20c4î⁉±₼\u0018\u200c\u0093₡\u0017\u20ce\u0083\u2061[•3₶)\u001aᵛɖᶫᴌᴚ\ua7e5ɷ˴ˣᵟᴹ˓ᶱ˓ᵷ᷑įˈꞮᵣᵯᷖᴚBʠᷱ\u008e⇧&ⅰÅ↢ªↃº↹\u009e⇼2↱û⇗\u001b℟\"⅌8⅜jⅬZ⇄¨Å\u0089⇣6℺áℱ\u008b℟Ü↫\b↘ ⅅÏ↰\u001c⇕Eⅲ\u009e↞\u009eℑüᴖVᵟTᴺ\u008e᷄Óᵼ\u0006᷾\u008dᵯ¸ː\u0018‼¾ʈ°ᵾ3ɤýᶰÑ⁺Pᷤ*ᴣ\u0006ʩ\u0085˖\u0096ᷟJᶯ$ᶴíɸ\u009eɜ\u0083Ɏ7ᴙ£\u2073\u0080\u0018õv_ð@⁞Ø₦Õ₽vₔø\u20c2\u0014‟@⁜Ê\u206bï₼\u0091 \u001c⃛\u0013⁛\u0007ₑ\u0081₊\u001b ;’(";
      int var6 = "ᵴ˗ᵎᴼᶦ\ua7e3ˠȴȑᵇᵧːᵺʳᴎᷝĀɉꝋᵓ᷐ᷓᶍ\u0082ɒᷩ\u008e⅙\"↧E⅘º⇜¸⅒Þↁ:℞ú™;↡&↛¸↦zℳXℯè⅖\u0081⅌7⇏Á\u218f\u008f⇈\\⅑\u0018⇇¢↮\u008f⇍\u0014ⅺDↇ¾℠\u009a⇆|ᷬFᴀV᷑ÎᶹÛᷓ\u0007ᴋ\u00ad᷑¼ȇ\u0098\u20c6®˗²ᶕsșõᴟÐ\u208fpᵚ.ᷴ\u0086ɓ\u0095ʉ\u0094ᴴ\n᷒,ᴛìʍ¾ˢ\u0087ʙ·ᷣ³\u202c\u0082óµ\u000bW_A₫ø‘Ñ\u206aö\u206eè\u209d\u0016\u20f4\u0000‡Â\u20c4î⁉±₼\u0018\u200c\u0093₡\u0017\u20ce\u0083\u2061[•3₶)\u001aᵛɖᶫᴌᴚ\ua7e5ɷ˴ˣᵟᴹ˓ᶱ˓ᵷ᷑įˈꞮᵣᵯᷖᴚBʠᷱ\u008e⇧&ⅰÅ↢ªↃº↹\u009e⇼2↱û⇗\u001b℟\"⅌8⅜jⅬZ⇄¨Å\u0089⇣6℺áℱ\u008b℟Ü↫\b↘ ⅅÏ↰\u001c⇕Eⅲ\u009e↞\u009eℑüᴖVᵟTᴺ\u008e᷄Óᵼ\u0006᷾\u008dᵯ¸ː\u0018‼¾ʈ°ᵾ3ɤýᶰÑ⁺Pᷤ*ᴣ\u0006ʩ\u0085˖\u0096ᷟJᶯ$ᶴíɸ\u009eɜ\u0083Ɏ7ᴙ£\u2073\u0080\u0018õv_ð@⁞Ø₦Õ₽vₔø\u20c2\u0014‟@⁜Ê\u206bï₼\u0091 \u001c⃛\u0013⁛\u0007ₑ\u0081₊\u001b ;’("
         .length();
      char var3 = 26;
      int var17 = -1;

      label87:
      while (true) {
         String var10000 = var4.substring(++var17, var17 + var3);
         int var10001 = -1;

         while (true) {
            char[] var47;
            label82: {
               char[] var28 = var10000.toCharArray();
               int var10003 = var28.length;
               int var8 = 0;
               var47 = var28;
               int _vf_len_1 = var10003;
               char[] var65;
               int var10004;
               if (var10003 <= 1) {
                  var65 = var28;
                  var10004 = var8;
               } else {
                  var47 = var28;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label82;
                  }

                  var65 = var28;
                  var10004 = var8;
               }

               while (true) {
                  var65[var10004] = (char)(var65[var10004] ^ switch (var8 % 7) {
                     case 0 -> 76;
                     case 1 -> 106;
                     case 2 -> 77;
                     case 3 -> 36;
                     case 4 -> 69;
                     case 5 -> 117;
                     default -> 25;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var65 = var47;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var65 = var47;
                     var10004 = var8;
                  }
               }
            }

            String var72 = new String(var47).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var72;
                  if ((var17 += var3) >= var6) {
                     a = var7;
                     b = new String[6];
                     int var21 = -588172825;
                     var10001 = -588172153;
                     int var53 = (int)var9;
                     y = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
                     int var22 = -588172826;
                     var10001 = -588156084;
                     int var54 = (int)var9;
                     o = "ℂcℊgℋhℌhℍhℎhℐiℑiℒlℓlℕnℙpℚqℛrℜrℝrℤzℨzℬbℭcℯeℰeℱfℳmℴoℹiᵃaᵇbᶜcᵈdᵉeᶠfᵍgʰhⁱiʲjᵏkˡlᵐmⁿnᵒoᵖpʳrˢsᵗtᵘuᵛvʷwˣxʸyᶻz⁰0¹1²2³3⁴4⁵5⁶6⁷7⁸8⁹9₀0₁1₂2₃3₄4₅5₆6₇7₈8₉9";
                     long var55 = 7386031443925725363L ^ var9;
                     int var37 = -1;
                     long var0 = var55;
                     d = (int)var0;
                     int var23 = -588111090 + -((char)-3799);
                     var37 = -588242160 - -((char)-1986);
                     int var56 = (int)var9;
                     int var24 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".length();
                     var37 = -588111090 + -((char)-3798);
                     int var57 = 588242160 - (char)-5969;
                     int var73 = (int)var9;
                     int var11 = var24
                        + "ℂcℊgℋhℌhℍhℎhℐiℑiℒlℓlℕnℙpℚqℛrℜrℝrℤzℨzℬbℭcℯeℰeℱfℳmℴoℹiᵃaᵇbᶜcᵈdᵉeᶠfᵍgʰhⁱiʲjᵏkˡlᵐmⁿnᵒoᵖpʳrˢsᵗtᵘuᵛvʷwˣxʸyᶻz⁰0¹1²2³3⁴4⁵5⁶6⁷7⁸8⁹9₀0₁1₂2₃3₄4₅5₆6₇7₈8₉9"
                              .length()
                           / 2;
                     long[] var12 = new long[var11];
                     int var13 = 0;
                     int var14 = 0;

                     while (true) {
                        var37 = -588111090 + -((char)-3799);
                        int var58 = -588242160 - -((char)-1986);
                        int var74 = (int)var9;
                        if (var14 >= "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".length()) {
                           int var18 = 0;

                           while (true) {
                              int var26 = var18 + 1;
                              var37 = -588111090 + -((char)-3795);
                              int var60 = -588111090 + -((char)-22104);
                              int var75 = (int)var9;
                              if (var26
                                 >= "ℂcℊgℋhℌhℍhℎhℐiℑiℒlℓlℕnℙpℚqℛrℜrℝrℤzℨzℬbℭcℯeℰeℱfℳmℴoℹiᵃaᵇbᶜcᵈdᵉeᶠfᵍgʰhⁱiʲjᵏkˡlᵐmⁿnᵒoᵖpʳrˢsᵗtᵘuᵛvʷwˣxʸyᶻz⁰0¹1²2³3⁴4⁵5⁶6⁷7⁸8⁹9₀0₁1₂2₃3₄4₅5₆6₇7₈8₉9"
                                    .length()) {
                                 Arrays.sort(var12, 0, var13);
                                 w = new int[var13];
                                 I = new char[var13];

                                 for (int var19 = 0; var19 < var13; var19++) {
                                    w[var19] = (int)(var12[var19] >>> 16);
                                    I[var19] = (char)((int)(var12[var19] & 65535L));
                                 }

                                 break label87;
                              }

                              var37 = var13++;
                              int var61 = -588111090 + -((char)-3795);
                              int var76 = -588111090 + -((char)-22104);
                              int var78 = (int)var9;
                              long var62 = (long)"ℂcℊgℋhℌhℍhℎhℐiℑiℒlℓlℕnℙpℚqℛrℜrℝrℤzℨzℬbℭcℯeℰeℱfℳmℴoℹiᵃaᵇbᶜcᵈdᵉeᶠfᵍgʰhⁱiʲjᵏkˡlᵐmⁿnᵒoᵖpʳrˢsᵗtᵘuᵛvʷwˣxʸyᶻz⁰0¹1²2³3⁴4⁵5⁶6⁷7⁸8⁹9₀0₁1₂2₃3₄4₅5₆6₇7₈8₉9"
                                    .charAt(var18)
                                 << 16;
                              int var77 = -588111090 + -((char)-3795);
                              var78 = -588111090 + -((char)-22104);
                              int var80 = (int)var9;
                              var12[var37] = var62
                                 | (long)"ℂcℊgℋhℌhℍhℎhℐiℑiℒlℓlℕnℙpℚqℛrℜrℝrℤzℨzℬbℭcℯeℰeℱfℳmℴoℹiᵃaᵇbᶜcᵈdᵉeᶠfᵍgʰhⁱiʲjᵏkˡlᵐmⁿnᵒoᵖpʳrˢsᵗtᵘuᵛvʷwˣxʸyᶻz⁰0¹1²2³3⁴4⁵5⁶6⁷7⁸8⁹9₀0₁1₂2₃3₄4₅5₆6₇7₈8₉9"
                                    .charAt(var18 + 1);
                              var18 += 2;
                           }
                        }

                        int var25 = -588111090 + -((char)-3799);
                        var37 = -588242160 - -((char)-1986);
                        int var59 = (int)var9;
                        char var15 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".charAt(var14);
                        if (var15 != 'x') {
                           var12[var13++] = (long)var15 << 16 | (long)(97 + var14);
                        }

                        var14++;
                     }
                  }

                  var3 = var4.charAt(var17);
                  break;
               default:
                  var7[var5++] = var72;
                  if ((var17 += var3) < var6) {
                     var3 = var4.charAt(var17);
                     continue label87;
                  }

                  var4 = "ⅹà↣\u001d⇘±⇌Ù⅐ò⇁¿№J℣-ↁä↟àΩq℣9ℭÄ№\u0004⅄\u0087⇎×↯M⇌\u0004⇑\u0013⇗Ã↬£\u218d\u0091ⅲôↆ¨℀X⇂$ᵬMᴐ7ᷓâ᷹^ᷛ·ᴊ»ᷱ~ȃÀ⁆¥ˇÓᶗ_əpᴗ`₎fᵺìᷰÞ˓\u009eʙõᴶ&ᶒ©ᴓ\\ʌ¨˂Eʝïᵣ¸‼ãñ\u0099KÒWñ₪î‸\u0013\u206e®⃮ã₍w\u20f6,\u2061G\u20cc^⁈§ₜÚ Ë‡\u001c⃞â\u2063w\u2062¶₾\u0099\u001a᷺ɭᶟᵫᶜ꜉ʧɩ˹ᷬᵺʥᷙȝᵺᴈƎ˳Ꞛᴄᷩᴺ᷊ßʺᵂ";
                  var6 = "ⅹà↣\u001d⇘±⇌Ù⅐ò⇁¿№J℣-ↁä↟àΩq℣9ℭÄ№\u0004⅄\u0087⇎×↯M⇌\u0004⇑\u0013⇗Ã↬£\u218d\u0091ⅲôↆ¨℀X⇂$ᵬMᴐ7ᷓâ᷹^ᷛ·ᴊ»ᷱ~ȃÀ⁆¥ˇÓᶗ_əpᴗ`₎fᵺìᷰÞ˓\u009eʙõᴶ&ᶒ©ᴓ\\ʌ¨˂Eʝïᵣ¸‼ãñ\u0099KÒWñ₪î‸\u0013\u206e®⃮ã₍w\u20f6,\u2061G\u20cc^⁈§ₜÚ Ë‡\u001c⃞â\u2063w\u2062¶₾\u0099\u001a᷺ɭᶟᵫᶜ꜉ʧɩ˹ᷬᵺʥᷙȝᵺᴈƎ˳Ꞛᴄᷩᴺ᷊ßʺᵂ"
                     .length();
                  var3 = 142;
                  var17 = -1;
            }

            var10000 = var4.substring(++var17, var17 + var3);
            var10001 = 0;
         }
      }
   }

}
