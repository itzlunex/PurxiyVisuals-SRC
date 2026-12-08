package dev.purxiy.features.spotify;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SpotifyISO885917 {
   private static final Pattern E;
   private static final Pattern T;
   private static final Pattern l;
   private static final Pattern S;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;

   private SpotifyISO885917() {
   }

   public static SpotifyHelper_GQ parse(String var0) {
      int var30 = 0;
      boolean var39 = false;
      boolean var42 = false;
      long var1 = 106071990455278L;
      long var3 = var1 ^ 123424909962327L;
      long var5 = var1 ^ 113927840570272L;
      long var7 = (var1 ^ 129792789315125L) >>> 32;
      int var9 = (int)((var1 ^ 129792789315125L) << 32 >>> 32);
      long var10001 = var1 ^ 139035707903428L;
      int var10 = (int)((var1 ^ 139035707903428L) >>> 48);
      int var11 = (int)((var1 ^ 139035707903428L) << 16 >>> 32);
      int var12 = (int)(var10001 << 48 >>> 48);
      ArrayList var13 = new ArrayList();
      long var14 = 0L;
      int var50 = 816828240 + (char)-23582;

      for (String var19 : var0.split("\r\n|\r|\n")) {
         String var20 = var19.strip();
         ArrayList var21 = new ArrayList(2);

         Matcher var22;
         while ((var22 = E.matcher(var20)).find()) {
            String var23 = var22.group(1);
            Matcher var24 = T.matcher(var23);
            if (var24.matches()) {
               var21.add(e(var7, var24.group(1), var24.group(2), var24.group(3), var9));
            } else {
               Matcher var25 = S.matcher(var23);
               if (var25.matches()) {
                  try {
                     var14 = Long.parseLong(var25.group(1).replace("+", ""));
                  } catch (NumberFormatException var34) {
                  }
               }
            }

            var20 = var20.substring(var22.end());
         }

         if (!var21.isEmpty()) {
            SpotifyISO885917.s var43 = B((short)var10, var20, var11, var12);
            String var45 = Z(l.matcher(var20).replaceAll(""), var5);
            long var47 = Long.MIN_VALUE;
            long var27 = var43.words().isEmpty() ? var43.end() : var43.words().getFirst().startMs();

            for (long _f_var30 : (List<Long>)var21) {
               if (var27 >= 0L && _f_var30 <= var27 && _f_var30 > var47) {
                  var47 = _f_var30;
               }
            }

            for (long var49 : (List<Long>)var21) {
               long var32 = var47 == Long.MIN_VALUE ? 0L : var49 - var47;
               var13.add(new SpotifyHelper_GQ.m(var49, var45, G(var43.words(), var32, var3), var43.end() >= 0L ? var43.end() + var32 : -1L));
            }
         }
      }

      if (var13.isEmpty()) {
         return SpotifyHelper_GQ.f;
      } else {
         long var35 = -var14;
         ArrayList var36 = new ArrayList(var13.size());
         var13.sort(Comparator.comparingLong(SpotifyHelper_GQ.m::startMs));

         for (SpotifyHelper_GQ.m _f_var39 : (List<SpotifyHelper_GQ.m>)var13) {
            long var41 = Math.max(0L, _f_var39.startMs() + var35);
            List var44 = G(_f_var39.words(), var35, var3);
            long var46 = _f_var39.endMs() >= 0L ? Math.max(var41, _f_var39.endMs() + var35) : -1L;
            if (!_f_var39.isBreak() || var36.isEmpty() || !((SpotifyHelper_GQ.m)var36.getLast()).isBreak()) {
               var36.add(new SpotifyHelper_GQ.m(var41, _f_var39.text(), List.copyOf(var44), var46));
            }
         }

         boolean var38 = false;

         for (SpotifyHelper_GQ.m _f_var42 : (List<SpotifyHelper_GQ.m>)var36) {
            var38 |= !_f_var42.isBreak();
         }

         return var38 ? new SpotifyHelper_GQ(SpotifyHelper_GQ.k.k, var36, "") : SpotifyHelper_GQ.f;
      }
   }

   private static SpotifyISO885917.s B(short var0, String var1, int var2, int var3) {
      long var4 = (long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      long var10001 = var4 ^ 17800669608899L;
      int var6 = (int)((var4 ^ 17800669608899L) >>> 56);
      int var7 = (int)((var4 ^ 17800669608899L) << 8 >>> 32);
      int var8 = (int)(var10001 << 40 >>> 40);
      long var9 = var4 ^ 57122268324567L;
      long var11 = (var4 ^ 9313517237233L) >>> 32;
      int var13 = (int)((var4 ^ 9313517237233L) << 32 >>> 32);
      Matcher var14 = l.matcher(var1);
      ArrayList var15 = new ArrayList();
      long var16 = b(6332, 1796137876327663711L ^ var4);
      int var18 = 0;

      long var10000;
      while (true) {
         if (var14.find()) {
            var10000 = var16;
            if (var2 <= 0) {
               break;
            }

            if (var0 >= 0) {
               if (var16 >= 0L) {
                  D(var15, (byte)var6, var7, var16, var1.substring(var18, var14.start()), var8);
               }

               var10000 = e(var11, var14.group(1), var14.group(2), var14.group(3), var13);
            }

            var16 = var10000;
            var18 = var14.end();
            if (var2 > 0) {
               continue;
            }
         }

         var10000 = b(6332, 1796137876327663711L ^ var4);
         break;
      }

      long var19 = var10000;
      long var23;
      int var21 = (var23 = var16 - 0L) == 0L ? 0 : (var23 < 0L ? -1 : 1);
      if (var0 >= 0) {
         if (var21 < 0) {
            return new SpotifyISO885917.s((List<SpotifyHelper_GQ.x>)(Object)(var15.size() > 1 ? var15 : List.of()), var19);
         }

         var21 = ((a(var1.substring(var18), false, var9).isEmpty()) ? 1 : 0);
      }

      label35: {
         if (var2 > 0) {
            if (var21 != 0) {
               var10000 = var16;
               break label35;
            }

            var21 = 6332;
         }

         var10000 = b(var21, 1796137876327663711L ^ var4);
      }

      var19 = var10000;
      D(var15, (byte)var6, var7, var16, var1.substring(var18), var8);
      return new SpotifyISO885917.s((List<SpotifyHelper_GQ.x>)(Object)(var15.size() > 1 ? var15 : List.of()), var19);
   }

   private static void D(List var0, byte var1, int var2, long var3, String var5, int var6) {
      long var7 = (long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var6 << 40 >>> 40;
      long var9 = var7 ^ 39321936959764L;
      String var11 = a(var5, false, var9);
      if (!var11.isEmpty()) {
         var0.add(new SpotifyHelper_GQ.x(var3, var11));
      } else {
         Object var10000 = var0;
         if (var1 >= 0) {
            if (var0.isEmpty()) {
               return;
            }

            var10000 = var0.getLast();
         }

         SpotifyHelper_GQ.x var12 = (SpotifyHelper_GQ.x)var10000;
         long var14;
         int var13 = (var14 = var3 - var12.startMs()) == 0L ? 0 : (var14 < 0L ? -1 : 1);
         if (var6 > 0) {
            if (var13 <= 0 || var1 < 0) {
               return;
            }

            var13 = ((var12.hasEnd()) ? 1 : 0);
         }

         if (var13 == 0) {
            var0.set(var0.size() - 1, new SpotifyHelper_GQ.x(var12.startMs(), var12.text(), var3));
         }
      }
   }

   private static List G(List var0, long var1, long var3) {
      ArrayList var9 = null;
      long var10;
      int var10000 = (var10 = var1 - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
      if (var3 > 1L) {
         if ((var10000 == 0)) {
            return var0;
         }

         if (var3 < 1L) {
            return var0;
         }

         var10000 = ((var0.isEmpty()) ? 1 : 0);
      }

      if ((var10000 == 0)) {
         ArrayList var5 = new ArrayList(var0.size());
         Iterator var6 = var0.iterator();

         while (true) {
            if (var6.hasNext()) {
               SpotifyHelper_GQ.x var7 = (SpotifyHelper_GQ.x)var6.next();
               var9 = var5;
               if (var3 < 0L) {
                  break;
               }

               var5.add(
                  new SpotifyHelper_GQ.x(
                     Math.max(0L, var7.startMs() + var1), var7.text(), var7.hasEnd() ? Math.max(0L, var7.endMs() + var1) : b(8991, 911764780174545518L ^ var3)
                  )
               );
               if (var3 > 1L) {
                  continue;
               }
            }

            var9 = var5;
            break;
         }

         // hoisted var9
         return var9;
      } else {
         return var0;
      }
   }

   private static long e(long var0, String var2, String var3, String var4, int var5) {
      long var6 = var0 << 32 | (long)var5 << 32 >>> 32;
      long var8 = Long.parseLong(var2) * b(13373, 8127908924397541163L ^ var6) + Long.parseLong(var3) * b(31365, 7455992082760604049L ^ var6);
      if (var4 != null && !var4.isEmpty()) {
         long var10;
         label17: {
            String var10001 = var4;
            if (var0 > 1L) {
               switch (var4.length()) {
                  case 1:
                     var10 = Long.parseLong(var4) * b(25528, 9131769366386114735L ^ var6);
                     break label17;
                  case 2:
                     var10 = Long.parseLong(var4) * b(28273, 8839806073721032036L ^ var6);
                     break label17;
                  default:
                     var10001 = var4;
               }
            }

            var10 = Long.parseLong(var10001);
         }

         var8 += var10;
      }

      return var8;
   }

   private static String Z(String var0, long var1) {
      long var3 = var1 ^ 46308086756531L;
      return a(var0, true, var3);
   }

   private static String a(String var0, boolean var1, long var2) {
      StringBuilder var4 = new StringBuilder(var0.length());
      int var5 = 0;
      int var6 = 0;

      while (true) {
         if (var6 < var0.length()) {
            int var7 = var0.codePointAt(var6);
            if (var2 <= 1L) {
               break;
            }

            int var9;
            label92: {
               label93: {
                  label78: {
                     var9 = var6 + Character.charCount(var7);
                     if (var2 >= 0L) {
                        var6 = var9;
                        if (!Character.isWhitespace(var7)) {
                           var9 = var7;
                           if (var2 <= 1L) {
                              break label93;
                           }

                           short var10001 = 28603;
                           long var10002 = 4511872173603042504L ^ var2;
                           if (var7 != 160) {
                              break label78;
                           }
                        }

                        var9 = 1;
                     }

                     var5 = var9;
                     if (var2 > 1L) {
                        continue;
                     }
                  }

                  var9 = var7;
                  if (var2 < 1L) {
                     break label92;
                  }

                  var9 = ((Character.isISOControl(var7)) ? 1 : 0);
               }

               if (var9 != 0 && var2 > 0L) {
                  continue;
               }

               var9 = var5;
            }

            label65: {
               if (var2 > 0L) {
                  if (var9 != 0) {
                     if (var2 <= 1L) {
                        break label65;
                     }

                     if (!var4.isEmpty()) {
                        short var12 = 28857;
                        long var14 = 6992162312200727499L ^ var2;
                        var4.append(' ');
                     }
                  }

                  var9 = 0;
               }

               var5 = var9;
               var4.appendCodePoint(var7);
            }

            if (var2 >= 0L) {
               continue;
            }
         }

         int var10 = var5;
         if (var2 >= 1L) {
            if (var5 == 0) {
               break;
            }

            var10 = ((var1) ? 1 : 0);
         }

         if (var2 > 1L) {
            if (var10 != 0) {
               break;
            }

            if (var2 < 0L) {
               return var4.toString();
            }

            var10 = ((var4.isEmpty()) ? 1 : 0);
         }

         if (var10 == 0) {
            short var13 = 2846;
            long var15 = 4079446494925148271L ^ var2;
            var4.append(' ');
         }
         break;
      }

      return var4.toString();
   }
   static {
      long var19 = 58435012241562L;
      String[] var17 = new String[5];
      int var15 = 0;
      String var14 = "\u0097\u0000\u000b¶Çv\u0005\u0001Ô\u0007ò§V¨\u008d\u0099çÔ¶1G\u0091\u0018×{~\u007f(\u0086\u001e\u009a\"\u0089{\\4\u0002MwÁNÜ\u0001Ë\u0006\u001f¡oÍ[Xñ[\u0084\tæÿÆ\u0091KbÊ®'rqç^æ~+ 7²ú\u0006y\f\u0018oÒY¢Ë\u008cÒ¶\u0099B\u0092";
      int var16 = "\u0097\u0000\u000b¶Çv\u0005\u0001Ô\u0007ò§V¨\u008d\u0099çÔ¶1G\u0091\u0018×{~\u007f(\u0086\u001e\u009a\"\u0089{\\4\u0002MwÁNÜ\u0001Ë\u0006\u001f¡oÍ[Xñ[\u0084\tæÿÆ\u0091KbÊ®'rqç^æ~+ 7²ú\u0006y\f\u0018oÒY¢Ë\u008cÒ¶\u0099B\u0092"
         .length();
      char var13 = '-';
      int var23 = -1;

      label80:
      while (true) {
         String var10000 = var14.substring(++var23, var23 + var13);
         int var10001 = -1;

         while (true) {
            char[] var49;
            label75: {
               char[] var31 = var10000.toCharArray();
               int var10003 = var31.length;
               int var18 = 0;
               var49 = var31;
               int _vf_len_1 = var10003;
               char[] var63;
               int var10004;
               if (var10003 <= 1) {
                  var63 = var31;
                  var10004 = var18;
               } else {
                  var49 = var31;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label75;
                  }

                  var63 = var31;
                  var10004 = var18;
               }

               while (true) {
                  var63[var10004] = (char)(var63[var10004] ^ switch (var18 % 7) {
                     case 0 -> 9;
                     case 1 -> 106;
                     case 2 -> 62;
                     case 3 -> 6;
                     case 4 -> 84;
                     case 5 -> 83;
                     default -> 62;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var63 = var49;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var63 = var49;
                     var10004 = var18;
                  }
               }
            }

            String var70 = new String(var49).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var70;
                  if ((var23 += var13) >= var16) {
                     a = var17;
                     b = new String[5];
                     long[] var10 = new long[3];
                     int var7 = 0;
                     String var8 = "Jî¾Pï\u0086x\u000f\r\u0093¦á\u0002\u008bg\u008c\u008c \u0006\u009e\u0086+\u009c(";
                     int var9 = "Jî¾Pï\u0086x\u000f\r\u0093¦á\u0002\u008bg\u008c\u008c \u0006\u009e\u0086+\u009c(".length();
                     int var6 = 0;

                     do {
                        int var38 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var38, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var38 = var7++;
                        long var74 = (
                              ((long)var11[0] & 255L) << 56
                                 | ((long)var11[1] & 255L) << 48
                                 | ((long)var11[2] & 255L) << 40
                                 | ((long)var11[3] & 255L) << 32
                                 | ((long)var11[4] & 255L) << 24
                                 | ((long)var11[5] & 255L) << 16
                                 | ((long)var11[6] & 255L) << 8
                                 | (long)var11[7] & 255L
                           )
                           ^ var19;
                        byte var71 = -1;
                        var10[var38] = var74;
                     } while (var6 < var9);

                     c = var10;
                     d = new Integer[3];
                     long[] var4 = new long[6];
                     int var1 = 0;
                     String var2 = "pÌ\u0001Li\u0002 \n~º¬\u008dBN\u009d\u008agy\"\u001d±a\u00878z\u00ado\u009fï\b\u0010/";
                     int var3 = "pÌ\u0001Li\u0002 \n~º¬\u008dBN\u009d\u008agy\"\u001d±a\u00878z\u00ado\u009fï\b\u0010/".length();
                     int var0 = 0;

                     label49:
                     while (true) {
                        int var40 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var40, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var25 = var4;
                        var40 = var1++;
                        long var55 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var72 = -1;

                        while (true) {
                           long var76 = var55 ^ var19;
                           switch (var72) {
                              case 0:
                                 var25[var40] = var76;
                                 if (var0 >= var3) {
                                    e = var4;
                                    f = new Long[6];
                                    int var26 = -1982171610 + -26079;
                                    var40 = -1982171610 + -22255;
                                    int var57 = (int)var19;
                                    E = Pattern.compile("^\\[([^\\]]*)]");
                                    int var27 = -1982171610 + -26081;
                                    var40 = -1982171610 + -1326;
                                    int var58 = (int)var19;
                                    T = Pattern.compile("^\\s*(\\d{1,4}):(\\d{1,2})(?:[.:](\\d{1,3}))?\\s*$");
                                    int var28 = -1982171610 + -26085;
                                    var40 = -1982171610 + -19479;
                                    int var59 = (int)var19;
                                    l = Pattern.compile("<(\\d{1,4}):(\\d{1,2})(?:[.:](\\d{1,3}))?>");
                                    int var29 = -1982171610 + -26082;
                                    var40 = -1982171610 + -11330;
                                    int var60 = (int)var19;
                                    S = Pattern.compile("^\\s*offset\\s*:\\s*([+-]?\\d+)\\s*$", 2);
                                    break label80;
                                 }
                                 break;
                              default:
                                 var25[var40] = var76;
                                 if (var0 < var3) {
                                    continue label49;
                                 }

                                 var2 = "ç\u0012ý0UL\u0019\u0010óXçßþ{¢²";
                                 var3 = "ç\u0012ý0UL\u0019\u0010óXçßþ{¢²".length();
                                 var0 = 0;
                           }

                           int var42 = var0;
                           var0 += 8;
                           var5 = var2.substring(var42, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var25 = var4;
                           var40 = var1++;
                           var55 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var72 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var23);
                  break;
               default:
                  var17[var15++] = var70;
                  if ((var23 += var13) < var16) {
                     var13 = var14.charAt(var23);
                     continue label80;
                  }

                  var14 = "èëÒpF;'xx÷\rÁë´=ï#^Óy\u0087à\u0084;þ \u0011JróÒfÃé\u0099ô×-h\u000eº¡Hb%5";
                  var16 = "èëÒpF;'xx÷\rÁë´=ï#^Óy\u0087à\u0084;þ \u0011JróÒfÃé\u0099ô×-h\u000eº¡Hb%5".length();
                  var13 = 6;
                  var23 = -1;
            }

            var10000 = var14.substring(++var23, var23 + var13);
            var10001 = 0;
         }
      }
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 22221) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static record s(List<SpotifyHelper_GQ.x> C, long i) {
      public List<SpotifyHelper_GQ.x> words() {
         return this.C;
      }

      public long end() {
         return this.i;
      }
   }
}
