package dev.purxiy.features.spotify;

import java.lang.Character.UnicodeScript;
import java.util.Arrays;
import java.util.List;

public final class SpotifyISO885914 {
   private static final float N = 0.8F;
   private static final float p = 150.0F;
   private static final float f = 480.0F;
   private static final float g = 330.0F;
   private static long d;
   private static long R;
   private static final float K = 0.92F;
   private static final float q = 0.6F;
   private static final float E = 0.15F;
   private static final float s = 1.2F;
   private static final String[] a;
   private static final String[] b;
   private static long[] c;
   private static Integer[] e;

   private SpotifyISO885914() {
   }

   public static long sungEnd(SpotifyHelper_GQ var0, int var1, long var2) {
      List var4 = var0.lines();
      SpotifyHelper_GQ.m var5 = (SpotifyHelper_GQ.m)var4.get(var1);
      long var6 = var0.nextStart(var1, var2 > var5.startMs() ? var2 : var5.startMs() + 6000L);
      if (var5.hasEnd()) {
         return Math.min(var5.endMs(), Math.max(var6, var5.startMs() + 1L));
      } else {
         long var8 = Math.max(1L, var6 - var5.startMs());
         long var10 = Math.max(700L, (long)((float)syllables(var5.text()) * pace(var0, var2)) + 300L);
         if (!var5.words().isEmpty()) {
            SpotifyHelper_GQ.x var12 = var5.words().getLast();
            if (var12.hasEnd()) {
               return Math.min(var12.endMs(), Math.max(var6, var5.startMs() + 1L));
            }

            var10 = Math.max(var10, var12.startMs() - var5.startMs() + Math.max(250L, (long)((float)syllables(var12.text()) * pace(var0, var2))));
         }

         return var5.startMs() + Math.min((long)((float)var8 * 0.92F), var10);
      }
   }

   static float pace(SpotifyHelper_GQ var0, long var1) {
      float var3 = var0.X;
      if (var3 > 0.0F) {
         return var3;
      } else {
         List var4 = var0.lines();
         float[] var5 = new float[var4.size()];
         int var6 = 0;

         for (int var7 = 0; var7 < var4.size(); var7++) {
            SpotifyHelper_GQ.m var8 = (SpotifyHelper_GQ.m)var4.get(var7);
            if (!var8.isBreak()) {
               long var9 = var0.nextStart(var7, var1 > var8.startMs() ? var1 : var8.startMs() + 6000L);
               var5[var6++] = (float)(var9 - var8.startMs()) / (float)syllables(var8.text());
            }
         }

         float var11 = 330.0F;
         if (var6 >= 4) {
            Arrays.sort(var5, 0, var6);
            float var12 = var6 % 2 == 1 ? var5[var6 / 2] : (var5[var6 / 2 - 1] + var5[var6 / 2]) / 2.0F;
            var11 = Math.max(150.0F, Math.min(480.0F, var12 * 0.8F));
         }

         var0.X = var11;
         return var11;
      }
   }

   public static float position(SpotifyHelper_GQ.m var0, long var1, long var3) {
      long var5 = 75470216148656L;
      long var7 = var5 ^ 47832962629434L;
      String var9 = var0.text();
      int var10 = var9.length();
      if (var3 <= var0.startMs() || var10 == 0) {
         return 0.0F;
      } else if (var3 >= var1) {
         return (float)var10;
      } else {
         if (!var0.words().isEmpty()) {
            float var11 = v(var0, var1, var3, var7);
            if (var11 >= 0.0F) {
               return var11;
            }
         }

         float var12 = (float)(var3 - var0.startMs()) / (float)Math.max(1L, var1 - var0.startMs());
         return estimatedPosition(var9, var12);
      }
   }
   private static float v(SpotifyHelper_GQ.m var0, long var1, long var3, long var5) {
      SpotifyHelper_GQ.x var10000 = null;
      long var29 = 0L;
      String var8 = var0.text();
      List var9 = var0.words();
      byte var7 = 0;
      int[] var10 = new int[var9.size()];
      int[] var11 = new int[var9.size()];
      int var12 = 0;
      int var13 = 0;

      SpotifyHelper_GQ.x var22;
      long var23;
      int var26;
      int var30;
      label113: {
         while (true) {
            if (var13 < var9.size()) {
               var10000 = (SpotifyHelper_GQ.x)var9.get(var13);
               if (var5 <= 0L) {
                  break;
               }

               String var14 = var10000.text().strip();
               if (var7 != 0) {
                  var10000 = (SpotifyHelper_GQ.x)(Object)var8;
                  break;
               }

               int var15 = var8.indexOf(var14, var12);
               var26 = ((var14.isEmpty()) ? 1 : 0);
               byte var10001 = var7;
               if (var5 > 0L) {
                  if (var7 == 0) {
                     if (var26 != 0) {
                        return -1.0F;
                     }

                     var26 = var15;
                  }

                  var10001 = var7;
               }

               if (var10001 == 0) {
                  if (var26 < 0) {
                     return -1.0F;
                  }

                  var10[var13] = var15;
                  var11[var13] = var15 + var14.length();
                  var26 = var11[var13];
               }

               var12 = var26;
               var13++;
               if (var7 == 0) {
                  continue;
               }
            }

            var26 = var9.size();
            if (var5 > 0L) {
               var13 = var26 - 1;
               var26 = var13;
            }

            if (var26 < 0) {
               return 0.0F;
            }

            var10000 = (SpotifyHelper_GQ.x)var9.get(var13);
            break;
         }

         while (true) {
            var22 = var10000;
            var23 = var22.startMs();
            long var31;
            var26 = (var31 = var3 - var23) == 0L ? 0 : (var31 < 0L ? -1 : 1);
            var30 = var7;
            if (var5 < 0L) {
               break label113;
            }

            if (var7 != 0) {
               var30 = var9.size();
               break label113;
            }

            if (var26 >= 0) {
               break;
            }

            byte var27 = var7;
            if (var5 > 0L) {
               if (var7 != 0) {
                  break;
               }

               var13--;
               var27 = var7;
            }

            if (var27 != 0 || var13 < 0) {
               return 0.0F;
            }

            var10000 = (SpotifyHelper_GQ.x)var9.get(var13);
         }

         var26 = var13 + 1;
         var30 = var9.size();
      }

      label48: {
         long var17 = var26 < var30 ? ((SpotifyHelper_GQ.x)var9.get(var13 + 1)).startMs() : var1;
         SpotifyHelper_GQ.x var28 = var22;
         if (var7 == 0) {
            if (!var22.hasEnd()) {
               var29 = var17;
               break label48;
            }

            var28 = var22;
         }

         var29 = Math.min(var28.endMs(), var17);
      }

      long var19 = var29;
      float var21 = Math.min(1.0F, (float)(var3 - var23) / (float)Math.max(1L, var19 - var23));
      return (float)var10[var13] + var21 * (float)(var11[var13] - var10[var13]);
   }

   static float estimatedPosition(String var0, float var1) {
      long var2 = 50764007165437L;
      long var4 = var2 ^ 64450192185741L;
      int var6 = var0.length();
      int var7 = 0;
      float var8 = 0.0F;
      int[] var9 = new int[var6];
      int[] var10 = new int[var6];
      float[] var11 = new float[var6];
      int var12 = 0;

      while (var12 < var6) {
         while (var12 < var6 && var0.charAt(var12) == ' ') {
            var12++;
         }

         if (var12 >= var6) {
            break;
         }

         int var13 = var12;

         while (var12 < var6 && var0.charAt(var12) != ' ') {
            var12++;
         }

         String var14 = var0.substring(var13, var12);
         float var15 = (float)syllables(var14) + 0.15F + (v(var4, var14) ? 0.6F : 0.0F);
         var9[var7] = var13;
         var10[var7] = var12;
         var11[var7] = var15;
         var7++;
         var8 += var15;
      }

      if (var7 == 0) {
         return (float)var6 * Math.max(0.0F, Math.min(1.0F, var1));
      } else {
         var11[var7 - 1]++;
         float var19 = Math.max(0.0F, Math.min(1.0F, var1)) * ++var8;

         for (int var20 = 0; var20 < var7; var20++) {
            if (var19 <= var11[var20] || var20 == var7 - 1) {
               String var21 = var0.substring(var9[var20], var10[var20]);
               float var16 = (v(var4, var21) ? 0.6F : 0.0F) + (var20 == var7 - 1 ? 1.2F : 0.0F);
               float var17 = Math.min(1.0F, Math.max(0.0F, var19) / Math.max(0.001F, var11[var20] - var16));
               return (float)var9[var20] + var17 * (float)(var10[var20] - var9[var20]);
            }

            var19 -= var11[var20];
         }

         return (float)var6;
      }
   }

   private static boolean v(long var0, String var2) {
      byte var3;
      char var4;
      short var5;
      char var10000;
      label123: {
         var4 = var2.charAt(var2.length() - 1);
         var3 = 0;
         var10000 = var4;
         byte var10001 = var3;
         if (var0 > 1L) {
            if (var3 != 0) {
               return var4 != 0;
            }

            var5 = 6506;
            if (var0 < 0L) {
               break label123;
            }

            long var10002 = 3504683087420164811L ^ var0;
            var10001 = 44;
         }

         if (var4 == var10001) {
            return true;
         }

         var10000 = var4;
         var5 = var3;
      }

      label125: {
         if (var0 > 1L) {
            if (var5 != 0) {
               return var10000 != 0;
            }

            var5 = 25876;
            if (var0 < 0L) {
               break label125;
            }

            long var12 = 1952477875088029366L ^ var0;
            var5 = 46;
         }

         if (var10000 == var5) {
            return true;
         }

         var10000 = var4;
         var5 = var3;
      }

      label127: {
         if (var0 > 0L) {
            if (var5 != 0) {
               return var10000 != 0;
            }

            var5 = 26461;
            if (var0 < 0L) {
               break label127;
            }

            long var13 = 7084039252223554814L ^ var0;
            var5 = 33;
         }

         if (var10000 == var5) {
            return true;
         }

         var10000 = var4;
         var5 = var3;
      }

      label129: {
         if (var0 >= 0L) {
            if (var5 != 0) {
               return var10000 != 0;
            }

            var5 = 15736;
            if (var0 <= 0L) {
               break label129;
            }

            long var14 = 3493585856042020572L ^ var0;
            var5 = 63;
         }

         if (var10000 == var5) {
            return true;
         }

         var10000 = var4;
         var5 = var3;
      }

      label131: {
         if (var0 > 1L) {
            if (var5 != 0) {
               return var10000 != 0;
            }

            var5 = 22958;
            if (var0 <= 0L) {
               break label131;
            }

            long var15 = 7018562888719288841L ^ var0;
            var5 = 59;
         }

         if (var10000 == var5) {
            return true;
         }

         var10000 = var4;
         var5 = var3;
      }

      label133: {
         if (var0 >= 0L) {
            if (var5 != 0) {
               return var10000 != 0;
            }

            var5 = 19859;
            if (var0 < 0L) {
               break label133;
            }

            long var16 = 3583935633844231733L ^ var0;
            var5 = 58;
         }

         if (var10000 == var5) {
            return true;
         }

         var10000 = var4;
         var5 = var3;
      }

      if (var0 >= 1L) {
         if (var5 != 0) {
            return var10000 != 0;
         }

         var5 = 21687;
         long var17 = 4166738103555114775L ^ var0;
         var5 = 8230;
      }

      return (((var10000 != var5 ? 0 : 1)) != 0);
   }

   public static int syllables(String var0) {
      long var1 = 113785690009736L;
      long var3 = var1 ^ 82415368710227L;
      int var5 = 0;
      boolean var6 = false;
      int var7 = 0;

      while (var7 < var0.length()) {
         int var8 = var0.codePointAt(var7);
         var7 += Character.charCount(var8);
         UnicodeScript var9 = UnicodeScript.of(var8);
         if (var9 != UnicodeScript.HAN
            && var9 != UnicodeScript.HIRAGANA
            && var9 != UnicodeScript.KATAKANA
            && var9 != UnicodeScript.HANGUL
            && var9 != UnicodeScript.THAI) {
            boolean var10 = d(var3, Character.toLowerCase(var8));
            if (var10 && !var6) {
               var5++;
            }

            var6 = var10;
         } else {
            var5++;
            var6 = false;
         }
      }

      return Math.max(1, var5);
   }

   private static boolean d(long var0, int var2) {
      int var10000 = -426108570 - -((char)-2917);
      boolean var3 = false;
      if ("aeiouyàáâãäåæèéêëìíîïòóôõöøùúûüýÿœ".indexOf(var2) < 0) {
         short var5 = 31461;
         long var6 = 165052848094094827L ^ var0;
         if (var2 >= 1072) {
            var10000 = a(-426108570 - -((char)-2918), 425977500 + (char)-17183, (int)var0).indexOf(var2);
            if (false) {
               return var10000 != 0;
            }

            if (var10000 >= 0) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }
   static {
      _vf_static: {
      String[] var19 = new String[2];
      int var17 = 0;
      String var16 = "Ѵ҂ӲѵҎҲҕщҢҙ\"Û\u000fDÉ,¢H\u009akv¹!Éc\u0093\u000fV4$yÍ\u0097$±r?\u009dÀ×Y¸Ü\u001eǪ";
      int var18 = "Ѵ҂ӲѵҎҲҕщҢҙ\"Û\u000fDÉ,¢H\u009akv¹!Éc\u0093\u000fV4$yÍ\u0097$±r?\u009dÀ×Y¸Ü\u001eǪ".length();
      char var15 = '\n';
      int var14 = -1;

      while (true) {
         char[] var36;
         label65: {
            char[] var10001 = var16.substring(++var14, var14 + var15).toCharArray();
            int var10003 = var10001.length;
            int var20 = 0;
            var36 = var10001;
            int var25 = var10003;
            char[] var45;
            int var10004;
            if (var10003 <= 1) {
               var45 = var10001;
               var10004 = var20;
            } else {
               var36 = var10001;
               var25 = var10003;
               if (var10003 <= var20) {
                  break label65;
               }

               var45 = var10001;
               var10004 = var20;
            }

            while (true) {
               var45[var10004] = (char)(var45[var10004] ^ switch (var20 % 7) {
                  case 0 -> 112;
                  case 1 -> 126;
                  case 2 -> 21;
                  case 3 -> 65;
                  case 4 -> 55;
                  case 5 -> 72;
                  default -> 16;
               });
               var20++;
               if (var25 == 0) {
                  var10004 = var25;
                  var45 = var36;
               } else {
                  if (var25 <= var20) {
                     break;
                  }

                  var45 = var36;
                  var10004 = var20;
               }
            }
         }

         String var52 = new String(var36).intern();
         int var29 = -1;
         var19[var17++] = var52;
         if ((var14 += var15) >= var18) {
            a = var19;
            b = new String[2];
            long var6 = 57192593407784L;
            long[] var12 = new long[8];
            int var9 = 0;
            String var10 = "¾(ÍüG¾!j§Ñ$lÑB5WWi\rÿò\u0082\u0086(ËÎmë%ÒÅ»Âv\u0014\u008dcÑ\u001f\u0087\u0095ô\u0080\u009bÀ\n\u001dÀ";
            int var11 = "¾(ÍüG¾!j§Ñ$lÑB5WWi\rÿò\u0082\u0086(ËÎmë%ÒÅ»Âv\u0014\u008dcÑ\u001f\u0087\u0095ô\u0080\u009bÀ\n\u001dÀ".length();
            int var8 = 0;

            label49:
            while (true) {
               var29 = var8;
               var8 += 8;
               byte[] var13 = var10.substring(var29, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var10000 = var12;
               var29 = var9++;
               long var41 = ((long)var13[0] & 255L) << 56
                  | ((long)var13[1] & 255L) << 48
                  | ((long)var13[2] & 255L) << 40
                  | ((long)var13[3] & 255L) << 32
                  | ((long)var13[4] & 255L) << 24
                  | ((long)var13[5] & 255L) << 16
                  | ((long)var13[6] & 255L) << 8
                  | (long)var13[7] & 255L;
               byte var53 = -1;

               while (true) {
                  long var57 = var41 ^ var6;
                  switch (var53) {
                     case 0:
                        var10000[var29] = var57;
                        if (var8 >= var11) {
                           c = var12;
                           e = new Integer[8];
                           long[] var0 = new long[2];
                           int var2 = 0;
                           String var3 = "\u0000\u00004\u000406½\u0094\u0000\u00004\u000406¾\u0004";
                           int var4 = "\u0000\u00004\u000406½\u0094\u0000\u00004\u000406¾\u0004".length();
                           int var1 = 0;

                           do {
                              int var33 = var1;
                              var1 += 8;
                              byte[] var5 = var3.substring(var33, var1).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                              var33 = var2++;
                              var57 = (
                                    ((long)var5[0] & 255L) << 56
                                       | ((long)var5[1] & 255L) << 48
                                       | ((long)var5[2] & 255L) << 40
                                       | ((long)var5[3] & 255L) << 32
                                       | ((long)var5[4] & 255L) << 24
                                       | ((long)var5[5] & 255L) << 16
                                       | ((long)var5[6] & 255L) << 8
                                       | (long)var5[7] & 255L
                                 )
                                 ^ var6;
                              byte var55 = -1;
                              var0[var33] = var57;
                           } while (var1 < var4);

                           d = var0[1];
                           R = var0[0];
                           break _vf_static;
                        }
                        break;
                     default:
                        var10000[var29] = var57;
                        if (var8 < var11) {
                           continue label49;
                        }

                        var10 = "Ç.'Ù«\u009bá¿UZRr6\u0018\u008ci";
                        var11 = "Ç.'Ù«\u009bá¿UZRr6\u0018\u008ci".length();
                        var8 = 0;
                  }

                  int var32 = var8;
                  var8 += 8;
                  var13 = var10.substring(var32, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var10000 = var12;
                  var29 = var9++;
                  var41 = ((long)var13[0] & 255L) << 56
                     | ((long)var13[1] & 255L) << 48
                     | ((long)var13[2] & 255L) << 40
                     | ((long)var13[3] & 255L) << 32
                     | ((long)var13[4] & 255L) << 24
                     | ((long)var13[5] & 255L) << 16
                     | ((long)var13[6] & 255L) << 8
                     | (long)var13[7] & 255L;
                  var53 = 0;
               }
            }
         }

         var15 = var16.charAt(var14);
      }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -26917) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 248;
            case 1 -> 88;
            case 2 -> 245;
            case 3 -> 63;
            case 4 -> 114;
            case 5 -> 56;
            case 6 -> 9;
            case 7 -> 24;
            case 8 -> 226;
            case 9 -> 81;
            case 10 -> 182;
            case 11 -> 8;
            case 12 -> 78;
            case 13 -> 47;
            case 14 -> 43;
            case 15 -> 142;
            case 16 -> 65;
            case 17 -> 124;
            case 18 -> 61;
            case 19 -> 59;
            case 20 -> 148;
            case 21 -> 251;
            case 22 -> 28;
            case 23 -> 129;
            case 24 -> 60;
            case 25 -> 52;
            case 26 -> 156;
            case 27 -> 85;
            case 28 -> 66;
            case 29 -> 29;
            case 30 -> 173;
            case 31 -> 143;
            case 32 -> 110;
            case 33 -> 53;
            case 34 -> 150;
            case 35 -> 171;
            case 36 -> 33;
            case 37 -> 219;
            case 38 -> 105;
            case 39 -> 70;
            case 40 -> 120;
            case 41 -> 214;
            case 42 -> 252;
            case 43 -> 131;
            case 44 -> 212;
            case 45 -> 130;
            case 46 -> 137;
            case 47 -> 183;
            case 48 -> 161;
            case 49 -> 41;
            case 50 -> 1;
            case 51 -> 3;
            case 52 -> 168;
            case 53 -> 159;
            case 54 -> 239;
            case 55 -> 247;
            case 56 -> 46;
            case 57 -> 249;
            case 58 -> 215;
            case 59 -> 135;
            case 60 -> 180;
            case 61 -> 144;
            case 62 -> 179;
            case 63 -> 74;
            case 64 -> 152;
            case 65 -> 194;
            case 66 -> 116;
            case 67 -> 23;
            case 68 -> 118;
            case 69 -> 11;
            case 70 -> 100;
            case 71 -> 12;
            case 72 -> 22;
            case 73 -> 123;
            case 74 -> 244;
            case 75 -> 170;
            case 76 -> 30;
            case 77 -> 71;
            case 78 -> 139;
            case 79 -> 39;
            case 80 -> 96;
            case 81 -> 210;
            case 82 -> 254;
            case 83 -> 98;
            case 84 -> 45;
            case 85 -> 190;
            case 86 -> 217;
            case 87 -> 76;
            case 88 -> 157;
            case 89 -> 25;
            case 90 -> 211;
            case 91 -> 253;
            case 92 -> 2;
            case 93 -> 7;
            case 94 -> 243;
            case 95 -> 122;
            case 96 -> 36;
            case 97 -> 208;
            case 98 -> 138;
            case 99 -> 145;
            case 100 -> 163;
            case 101 -> 68;
            case 102 -> 126;
            case 103 -> 185;
            case 104 -> 136;
            case 105 -> 121;
            case 106 -> 209;
            case 107 -> 240;
            case 108 -> 176;
            case 109 -> 220;
            case 110 -> 101;
            case 111 -> 198;
            case 112 -> 99;
            case 113 -> 158;
            case 114 -> 207;
            case 115 -> 206;
            case 116 -> 140;
            case 117 -> 13;
            case 118 -> 230;
            case 119 -> 128;
            case 120 -> 102;
            case 121 -> 73;
            case 122 -> 218;
            case 123 -> 233;
            case 124 -> 79;
            case 125 -> 83;
            case 126 -> 125;
            case 127 -> 64;
            case 128 -> 55;
            case 129 -> 225;
            case 130 -> 111;
            case 131 -> 26;
            case 132 -> 112;
            case 133 -> 97;
            case 134 -> 107;
            case 135 -> 201;
            case 136 -> 50;
            case 137 -> 151;
            case 138 -> 108;
            case 139 -> 241;
            case 140 -> 86;
            case 141 -> 202;
            case 142 -> 228;
            case 143 -> 80;
            case 144 -> 42;
            case 145 -> 154;
            case 146 -> 204;
            case 147 -> 199;
            case 148 -> 0;
            case 149 -> 149;
            case 150 -> 177;
            case 151 -> 178;
            case 152 -> 203;
            case 153 -> 164;
            case 154 -> 147;
            case 155 -> 44;
            case 156 -> 15;
            case 157 -> 84;
            case 158 -> 54;
            case 159 -> 160;
            case 160 -> 232;
            case 161 -> 10;
            case 162 -> 213;
            case 163 -> 35;
            case 164 -> 119;
            case 165 -> 231;
            case 166 -> 153;
            case 167 -> 62;
            case 168 -> 192;
            case 169 -> 229;
            case 170 -> 38;
            case 171 -> 165;
            case 172 -> 146;
            case 173 -> 92;
            case 174 -> 237;
            case 175 -> 174;
            case 176 -> 200;
            case 177 -> 246;
            case 178 -> 197;
            case 179 -> 216;
            case 180 -> 90;
            case 181 -> 72;
            case 182 -> 5;
            case 183 -> 222;
            case 184 -> 27;
            case 185 -> 205;
            case 186 -> 14;
            case 187 -> 181;
            case 188 -> 16;
            case 189 -> 31;
            case 190 -> 234;
            case 191 -> 18;
            case 192 -> 187;
            case 193 -> 89;
            case 194 -> 127;
            case 195 -> 238;
            case 196 -> 167;
            case 197 -> 51;
            case 198 -> 189;
            case 199 -> 21;
            case 200 -> 255;
            case 201 -> 103;
            case 202 -> 106;
            case 203 -> 186;
            case 204 -> 82;
            case 205 -> 250;
            case 206 -> 193;
            case 207 -> 32;
            case 208 -> 133;
            case 209 -> 195;
            case 210 -> 58;
            case 211 -> 34;
            case 212 -> 162;
            case 213 -> 17;
            case 214 -> 141;
            case 215 -> 95;
            case 216 -> 166;
            case 217 -> 40;
            case 218 -> 57;
            case 219 -> 115;
            case 220 -> 113;
            case 221 -> 196;
            case 222 -> 109;
            case 223 -> 235;
            case 224 -> 48;
            case 225 -> 242;
            case 226 -> 20;
            case 227 -> 19;
            case 228 -> 91;
            case 229 -> 224;
            case 230 -> 221;
            case 231 -> 134;
            case 232 -> 6;
            case 233 -> 169;
            case 234 -> 49;
            case 235 -> 191;
            case 236 -> 75;
            case 237 -> 69;
            case 238 -> 227;
            case 239 -> 155;
            case 240 -> 4;
            case 241 -> 188;
            case 242 -> 172;
            case 243 -> 94;
            case 244 -> 104;
            case 245 -> 236;
            case 246 -> 67;
            case 247 -> 132;
            case 248 -> 37;
            case 249 -> 223;
            case 250 -> 117;
            case 251 -> 175;
            case 252 -> 184;
            case 253 -> 93;
            case 254 -> 87;
            default -> 77;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18391;
      if (e[var3] == null) {
         e[var3] = (int)(c[var3] ^ var1);
      }

      return e[var3];
   }
}
