package dev.purxiy.features.spotify;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

final class SpotifyISO885915 {
   private static long s;
   private static int D;
   private static String a;
   private static long[] b;
   private static Long[] c;

   private SpotifyISO885915() {
   }

   @Nullable
   static SpotifyHelper_GQ wordsOnto(SpotifyHelper_GQ var0, SpotifyHelper_GQ var1) {
      boolean var16 = false;
      long var2 = 10739107374609L;
      long var10001 = var2 ^ 125240739552771L;
      int var4 = (int)((var2 ^ 125240739552771L) >>> 48);
      int var5 = (int)((var2 ^ 125240739552771L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      var10001 = var2 ^ 129668369305318L;
      int var7 = (int)((var2 ^ 129668369305318L) >>> 48);
      int var8 = (int)((var2 ^ 129668369305318L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var2 ^ 122023730547733L;
      List var12 = var0.lines();
      ArrayList var13 = new ArrayList();

      for (SpotifyHelper_GQ.m var15 : var1.lines()) {
         if (var15.wordTimed()) {
            var13.add(var15);
         }
      }

      if (var13.isEmpty()) {
         return null;
      } else {
         ArrayList var24 = new ArrayList();

         for (SpotifyHelper_GQ.m _f_var16 : (List<SpotifyHelper_GQ.m>)var12) {
            if (!_f_var16.isBreak()) {
               String var17 = SpotifyPurxiyLyrics.normalize(_f_var16.text());
               SpotifyHelper_GQ.m var18 = null;
               int var19 = 0;

               for (SpotifyHelper_GQ.m var21 : (List<SpotifyHelper_GQ.m>)var13) {
                  if (SpotifyPurxiyLyrics.normalize(var21.text()).equals(var17)) {
                     var18 = var21;
                     var19++;
                  }
               }

               if (var19 == 1 && o(var12, (char)var4, var5, var17, (short)var6) == 1) {
                  var24.add(_f_var16.startMs() - var18.startMs());
               }
            }
         }

         if (var24.size() < 3) {
            return null;
         } else {
            var24.sort(null);
            long var26 = (Long)var24.get(var24.size() / 2);
            ArrayList var27 = new ArrayList(var12.size());

            for (int var28 = 0; var28 < var12.size(); var28++) {
               SpotifyHelper_GQ.m var29 = (SpotifyHelper_GQ.m)var12.get(var28);
               SpotifyHelper_GQ.m var30 = !var29.isBreak() && !var29.wordTimed() ? j(var13, (short)var7, var29, var8, var26, (char)var9) : null;
               long var31 = var0.nextStart(var28, Long.MAX_VALUE);
               SpotifyHelper_GQ.m var23 = var30 == null ? null : c(var29, var30, var31, var10);
               var27.add(var23 != null ? var23 : var29);
            }

            return new SpotifyHelper_GQ(SpotifyHelper_GQ.k.k, var27, var0.plain());
         }
      }
   }

   private static int o(List var0, char var1, int var2, String var3, short var4) {
      boolean var12 = false;
      int var8 = 0;
      Iterator var9 = var0.iterator();
      boolean var7 = false;

      int var11;
      while (true) {
         if (var9.hasNext()) {
            label30: {
               label38: {
                  SpotifyHelper_GQ.m var10 = (SpotifyHelper_GQ.m)var9.next();
                  SpotifyHelper_GQ.m var10000 = var10;
                  if (!var7) {
                     var11 = ((var10.isBreak()) ? 1 : 0);
                     if (var7) {
                        break;
                     }

                     if (var11 != 0) {
                        break label38;
                     }

                     var10000 = var10;
                  }

                  var12 = SpotifyPurxiyLyrics.normalize(var10000.text()).equals(var3);
                  if (var4 > 0) {
                     break label30;
                  }

                  if (var12) {
                     var8++;
                  }
               }

               var12 = var7;
            }

            if (!var12) {
               continue;
            }
         }

         var11 = var8;
         break;
      }

      return var11;
   }

   @Nullable
   private static SpotifyHelper_GQ.m j(List var0, short var1, SpotifyHelper_GQ.m var2, int var3, long var4, char var6) {
      long var7 = (long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var6 << 48 >>> 48;
      String var10 = SpotifyPurxiyLyrics.normalize(var2.text());
      SpotifyHelper_GQ.m var11 = null;
      long var12 = a(11259, 998468419793534895L ^ var7);
      boolean var9 = false;
      Iterator var14 = var0.iterator();

      SpotifyHelper_GQ.m var10000;
      while (true) {
         if (var14.hasNext()) {
            var10000 = (SpotifyHelper_GQ.m)var14.next();
            if (var9) {
               break;
            }

            label30: {
               long var16;
               label40: {
                  SpotifyHelper_GQ.m var15 = var10000;
                  var16 = Math.abs(var15.startMs() + var4 - var2.startMs());
                  long var20;
                  int var18 = (var20 = var16 - var12) == 0L ? 0 : (var20 < 0L ? -1 : 1);
                  if (!var9) {
                     if (var18 > 0) {
                        break label30;
                     }

                     var10000 = var15;
                     if (var9) {
                        break label40;
                     }

                     var18 = ((SpotifyPurxiyLyrics.normalize(var15.text()).equals(var10)) ? 1 : 0);
                  }

                  if (var18 == 0) {
                     break label30;
                  }

                  var10000 = var15;
               }

               var11 = var10000;
               var12 = var16;
            }

            if (!var9) {
               continue;
            }
         }

         var10000 = var11;
         break;
      }

      return var10000;
   }

   @Nullable
   private static SpotifyHelper_GQ.m c(SpotifyHelper_GQ.m var0, SpotifyHelper_GQ.m var1, long var2, long var4) {
      int var26 = 0;
      long var27 = 0L;
      int var28 = 0;
      byte var30 = 0;
      long var6 = var4 ^ 80009546103977L;
      long var8 = var4 ^ 81712898108982L;
      String[] var11 = H(var0.text(), var8);
      long[][] var12 = r(var6, var1);
      byte var10 = 0;
      long[][] var10000 = var12;
      if (var10 == 0) {
         if (var12 == null) {
            return null;
         }

         var10000 = var12;
      }

      label112: {
         var26 = var10000.length;
         int var10001 = var10;
         if (var4 >= 0L) {
            if (var10 != 0) {
               break label112;
            }

            var10001 = var11.length;
         }

         if (var26 != var10001) {
            return null;
         }

         var26 = var11.length;
      }

      if (var26 != 0) {
         long var33 = 0L;
         long var29 = 0L;
         long var13;
         label93: {
            label92: {
               label114: {
                  var13 = var0.startMs() - var1.startMs();
                  var27 = var2;
                  short var34 = var10;
                  if (var4 >= 0L) {
                     if (var10 != 0) {
                        break label114;
                     }

                     var34 = 5879;
                  }

                  long var35;
                  var28 = (((var35 = var2 - a(var34, 5114242635797413970L ^ var4)) == 0L ? 0 : (var35 < 0L ? -1 : 1)));
                  if (var4 < 1L) {
                     break label92;
                  }

                  if ((var28 == 0)) {
                     var28 = ((8372));
                     break label92;
                  }

                  var27 = var2;
               }

               var29 = var27 - 1L;
               break label93;
            }

            var29 = a(var28, 7133653336765920784L ^ var4);
         }

         long var15 = var29;
         ArrayList var17 = new ArrayList(var11.length);
         long var18 = var0.startMs();
         int var20 = 0;

         label78: {
            label77: {
               while (true) {
                  var33 = 0L;
                  if (var20 < var11.length) {
                     var30 = var10;
                     if (var4 <= 0L) {
                        break label77;
                     }

                     if (var10 != 0) {
                        break;
                     }

                     long var21;
                     var21 = Math.max(var18, Math.min(var15, var12[var20][0] + var13));
                     var var31 = var12[var20][1];
                     label70:
                     if (var10 == 0) {
                        long var36;
                        int var32 = (var36 = var31 - 0L) == 0L ? 0 : (var36 < 0L ? -1 : 1);
                        if (var4 > 1L) {
                           if (var32 > 0) {
                              var31 = Math.min(var15, var12[var20][1] + var13);
                              break label70;
                           }

                           var32 = 5187;
                        }

                        var31 = a(var32, 4082898846288134882L ^ var4);
                     }

                     long var23 = var31;
                     var17.add(
                        new SpotifyHelper_GQ.x(
                           var21, var20 + 1 < var11.length ? var11[var20] + " " : var11[var20], var23 > var21 ? var23 : a(11121, 5051561999049588177L ^ var4)
                        )
                     );
                     var18 = var21;
                     var20++;
                     if (var10 == 0) {
                        continue;
                     }
                  }

                  if (var4 > 0L && var1.hasEnd()) {
                     var33 = Math.min(var15, var1.endMs() + var13);
                     break label78;
                  }
                  break;
               }

               var30 = (byte)(11121);
            }

            var33 = a(var30, 5051561999049588177L ^ var4);
         }

         long var25 = var33;
         return new SpotifyHelper_GQ.m(var0.startMs(), var0.text(), List.copyOf(var17), var25 > var0.startMs() ? var25 : a(11121, 5051561999049588177L ^ var4));
      } else {
         return null;
      }
   }

   private static String[] H(String var0, long var1) {
      String var4 = var0.strip();
      boolean var3 = false;
      String var10000 = var4;
      if (!var3) {
         byte var5 = ((var4.isEmpty()) ? (byte)1 : (byte)0);
         if (var1 <= 0L) {
            return new String[var5];
         }

         if (var5 != 0) {
            return new String[0];
         }

         var10000 = var4;
      }

      return var10000.split(a);
   }

   @Nullable
   private static long[][] r(long var0, SpotifyHelper_GQ.m var2) {
      long[] var26 = null;
      SpotifyHelper_GQ.x var10002 = null;
      int var30 = 0;
      long var3 = var0 ^ 2842879398559L;
      String var6 = var2.text();
      String[] var7 = H(var6, var3);
      long[][] var8 = new long[var7.length][2];
      List var9 = var2.words();
      int[] var10 = new int[var9.size()];
      byte var5 = 0;
      int var11 = 0;
      int var12 = 0;

      int var10000;
      label148: {
         while (true) {
            if (var12 < var9.size()) {
               var10000 = var5;
               if (var0 <= 0L) {
                  break label148;
               }

               if (var5 != 0) {
                  break;
               }

               String var13 = ((SpotifyHelper_GQ.x)var9.get(var12)).text().strip();
               int var14 = var6.indexOf(var13, var11);
               var10000 = ((var13.isEmpty()) ? 1 : 0);
               byte var10001 = var5;
               if (var0 > 1L) {
                  if (var5 == 0) {
                     if (var10000 != 0) {
                        return null;
                     }

                     var10000 = var14;
                  }

                  var10001 = var5;
               }

               if (var10001 == 0) {
                  if (var10000 < 0) {
                     return null;
                  }

                  var10[var12] = var14;
                  var10000 = var14 + var13.length();
               }

               var11 = var10000;
               var12++;
               if (var5 == 0) {
                  continue;
               }
            }

            if (var0 > 0L) {
               var12 = 0;
            }
            break;
         }

         var10000 = 0;
      }

      int var19 = var10000;

      while (var19 < var7.length) {
         Object var31 = null;
         int var20 = var6.indexOf(var7[var19], var12);
         var10000 = var20;
         if (var5 == 0) {
            if (var20 < 0) {
               return null;
            }

            var10000 = var20 + var7[var19].length();
         }

         int var15 = var10000;
         var12 = var15;
         int var16 = -1;
         int var17 = -1;
         int var18 = 0;

         int var29;
         long var32;
         label120: {
            label119: {
               label118: {
                  label156: {
                     label157: {
                        while (true) {
                           if (var18 < var10.length) {
                              if (var5 != 0) {
                                 break;
                              }

                              int[] var23 = var10;
                              var29 = var18;
                              if (var5 == 0) {
                                 label108: {
                                    var10000 = var10[var18];
                                    if (var0 > 1L) {
                                       if (var10000 > var20) {
                                          break label108;
                                       }

                                       var10000 = var18;
                                    }

                                    var16 = var10000;
                                 }

                                 var23 = var10;
                                 var29 = var18;
                              }

                              label100: {
                                 label160: {
                                    var10000 = var23[var29];
                                    var29 = var5;
                                    if (var0 >= 0L) {
                                       if (var5 != 0) {
                                          break label160;
                                       }

                                       var29 = var15;
                                    }

                                    if (var10000 >= var29) {
                                       break label100;
                                    }

                                    var10000 = var18;
                                 }

                                 var17 = var10000;
                              }

                              var18++;
                              if (var5 == 0) {
                                 continue;
                              }
                           }

                           if (var0 >= 1L) {
                              if (var16 < 0) {
                                 return null;
                              }

                              var26 = var8[var19];
                              var29 = 0;
                              var10002 = (SpotifyHelper_GQ.x)var9.get(var16);
                              if (var5 != 0) {
                                 break label157;
                              }

                              var26[0] = var10002.startMs();
                           }
                           break;
                        }

                        var26 = var8[var19];
                        var29 = 1;
                        var30 = var17;
                        if (var0 <= 1L) {
                           break label118;
                        }

                        if (var17 < 0) {
                           break label156;
                        }

                        var31 = var9.get(var17);
                        if (var5 != 0) {
                           break label119;
                        }

                        var10002 = (SpotifyHelper_GQ.x)var31;
                     }

                     var30 = ((var10002.hasEnd()) ? 1 : 0);
                     if (var0 < 1L) {
                        break label118;
                     }

                     if (var30 != 0) {
                        var31 = var9.get(var17);
                        break label119;
                     }
                  }

                  var30 = 11121;
               }

               var32 = a(var30, 5051499582109024632L ^ var0);
               break label120;
            }

            var32 = ((SpotifyHelper_GQ.x)var31).endMs();
         }

         var26[var29] = var32;
         var19++;
         if (var5 != 0) {
            break;
         }
      }

      return var8;
   }
   static {
      _vf_static: {
      char[] var10001 = "7\u0018S".toCharArray();
      int var10003 = var10001.length;
      int var10 = 0;
      char[] var39 = var10001;
      int var24 = var10003;
      char[] var51;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var51 = var10001;
         var10004 = var10;
         var10005 = var10001[var10];
         switch (var10 % 7) {
            case 0:
               var10006 = 107;
               break;
            case 1:
               var10006 = 107;
               break;
            case 2:
               var10006 = 120;
               break;
            case 3:
               var10006 = 66;
               break;
            case 4:
               var10006 = 109;
               break;
            case 5:
               var10006 = 89;
               break;
            default:
               var10006 = 109;
         }
      } else {
         var39 = var10001;
         var24 = var10003;
         if (var10003 <= var10) {
            String var61 = new String(var10001).intern();
            byte var33 = -1;
            a = var61;
            long var20 = 36997570956194L;
            long var46 = -108620886129308767L ^ var20;
            byte var34 = -1;
            long var19 = var46;
            D = (int)var19;
            long[] var15 = new long[6];
            int var12 = 0;
            String var13 = "\u001d\u0000j\u008dmé¨I9\u0006ÉóÜ\u0083\u001e\u000bp\u009e&Y\u0087\u0088a\u000f\rÛ\u00180S\u0097WB";
            int var14 = "\u001d\u0000j\u008dmé¨I9\u0006ÉóÜ\u0083\u001e\u000bp\u009e&Y\u0087\u0088a\u000f\rÛ\u00180S\u0097WB".length();
            int var11 = 0;

            label74:
            while (true) {
               int var35 = var11;
               var11 += 8;
               byte[] var17 = var13.substring(var35, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var21 = var15;
               int var36 = var12++;
               long var47 = ((long)var17[0] & 255L) << 56
                  | ((long)var17[1] & 255L) << 48
                  | ((long)var17[2] & 255L) << 40
                  | ((long)var17[3] & 255L) << 32
                  | ((long)var17[4] & 255L) << 24
                  | ((long)var17[5] & 255L) << 16
                  | ((long)var17[6] & 255L) << 8
                  | (long)var17[7] & 255L;
               byte var62 = -1;

               while (true) {
                  long var67 = var47 ^ var20;
                  switch (var62) {
                     case 0:
                        var21[var36] = var67;
                        if (var11 >= var14) {
                           b = var15;
                           c = new Long[6];
                           s = a(7607, var20 ^ 8114965744536021687L);
                           break label74;
                        }
                        break;
                     default:
                        var21[var36] = var67;
                        if (var11 < var14) {
                           continue label74;
                        }

                        var13 = "¹åy¸ßi£\u0088ÇVç¹7\u0084\u009c»";
                        var14 = "¹åy¸ßi£\u0088ÇVç¹7\u0084\u009c»".length();
                        var11 = 0;
                  }

                  int var37 = var11;
                  var11 += 8;
                  var17 = var13.substring(var37, var11).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var21 = var15;
                  var36 = var12++;
                  var47 = ((long)var17[0] & 255L) << 56
                     | ((long)var17[1] & 255L) << 48
                     | ((long)var17[2] & 255L) << 40
                     | ((long)var17[3] & 255L) << 32
                     | ((long)var17[4] & 255L) << 24
                     | ((long)var17[5] & 255L) << 16
                     | ((long)var17[6] & 255L) << 8
                     | (long)var17[7] & 255L;
                  var62 = 0;
               }
            }
         }

         var51 = var10001;
         var10004 = var10;
         var10005 = var10001[var10];
         switch (var10 % 7) {
            case 0:
               var10006 = 107;
               break;
            case 1:
               var10006 = 107;
               break;
            case 2:
               var10006 = 120;
               break;
            case 3:
               var10006 = 66;
               break;
            case 4:
               var10006 = 109;
               break;
            case 5:
               var10006 = 89;
               break;
            default:
               var10006 = 109;
         }
      }

      while (true) {
         var51[var10004] = (char)(var10005 ^ var10006);
         var10++;
         if (var24 == 0) {
            var10004 = var24;
            var51 = var39;
            var10005 = var39[var24];
            switch (var10 % 7) {
               case 0:
                  var10006 = 107;
                  break;
               case 1:
                  var10006 = 107;
                  break;
               case 2:
                  var10006 = 120;
                  break;
               case 3:
                  var10006 = 66;
                  break;
               case 4:
                  var10006 = 109;
                  break;
               case 5:
                  var10006 = 89;
                  break;
               default:
                  var10006 = 109;
            }
         } else {
            if (var24 <= var10) {
               String var58 = new String(var39).intern();
               byte var28 = -1;
               a = var58;
               long var8 = 36997570956194L;
               long var43 = -108620886129308767L ^ var8;
               byte var29 = -1;
               long var6 = var43;
               D = (int)var6;
               long[] var4 = new long[6];
               int var1 = 0;
               String var2 = "\u001d\u0000j\u008dmé¨I9\u0006ÉóÜ\u0083\u001e\u000bp\u009e&Y\u0087\u0088a\u000f\rÛ\u00180S\u0097WB";
               int var3 = "\u001d\u0000j\u008dmé¨I9\u0006ÉóÜ\u0083\u001e\u000bp\u009e&Y\u0087\u0088a\u000f\rÛ\u00180S\u0097WB".length();
               int var0 = 0;

               label40:
               while (true) {
                  int var30 = var0;
                  var0 += 8;
                  byte[] var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var4;
                  int var31 = var1++;
                  long var44 = ((long)var5[0] & 255L) << 56
                     | ((long)var5[1] & 255L) << 48
                     | ((long)var5[2] & 255L) << 40
                     | ((long)var5[3] & 255L) << 32
                     | ((long)var5[4] & 255L) << 24
                     | ((long)var5[5] & 255L) << 16
                     | ((long)var5[6] & 255L) << 8
                     | (long)var5[7] & 255L;
                  byte var59 = -1;

                  while (true) {
                     long var65 = var44 ^ var8;
                     switch (var59) {
                        case 0:
                           var10000[var31] = var65;
                           if (var0 >= var3) {
                              b = var4;
                              c = new Long[6];
                              s = a(7607, var8 ^ 8114965744536021687L);
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var31] = var65;
                           if (var0 < var3) {
                              continue label40;
                           }

                           var2 = "¹åy¸ßi£\u0088ÇVç¹7\u0084\u009c»";
                           var3 = "¹åy¸ßi£\u0088ÇVç¹7\u0084\u009c»".length();
                           var0 = 0;
                     }

                     int var32 = var0;
                     var0 += 8;
                     var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var4;
                     var31 = var1++;
                     var44 = ((long)var5[0] & 255L) << 56
                        | ((long)var5[1] & 255L) << 48
                        | ((long)var5[2] & 255L) << 40
                        | ((long)var5[3] & 255L) << 32
                        | ((long)var5[4] & 255L) << 24
                        | ((long)var5[5] & 255L) << 16
                        | ((long)var5[6] & 255L) << 8
                        | (long)var5[7] & 255L;
                     var59 = 0;
                  }
               }
            }

            var51 = var39;
            var10004 = var10;
            var10005 = var39[var10];
            switch (var10 % 7) {
               case 0:
                  var10006 = 107;
                  break;
               case 1:
                  var10006 = 107;
                  break;
               case 2:
                  var10006 = 120;
                  break;
               case 3:
                  var10006 = 66;
                  break;
               case 4:
                  var10006 = 109;
                  break;
               case 5:
                  var10006 = 89;
                  break;
               default:
                  var10006 = 109;
            }
         }
      }
      }
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 31904) & 32767;
      if (c[var3] == null) {
         c[var3] = b[var3] ^ var1;
      }

      return c[var3];
   }
}
