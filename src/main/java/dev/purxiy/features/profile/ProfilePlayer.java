package dev.purxiy.features.profile;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Random;

final class ProfilePlayer {
   static final boolean c = true;
   private static final LocalDate F;
   private static final String[] a;
   private static final String[] b;
   private static final long[] d;
   private static final Integer[] e;

   private ProfilePlayer() {
   }

   static LocalDate today() {
      return F;
   }

   static ProfileVersion create() {
      long var0 = 124684133651877L;
      long var2 = var0 ^ 73144181694277L;
      Random var4 = new Random(1927L);
      ProfileVersion var5 = new ProfileVersion();
      var5.T = "Player";
      var5.D = F.minusDays(73L);
      var5.w = true;
      var5.q = 4;
      ProfilePlay var6 = var5.E;
      var6.A = 348060.0;
      var6.j = 88400.0;
      var6.B = 61200.0;
      var6.u = 4100.0;
      var6.J = 38700.0;
      var6.y = 9300.0;
      var6.d = 12800.0;
      var6.E = 41870;
      var6.t = 29410;
      var6.n = 6120;
      var6.k = 43;
      var6.Y = 1288;
      var6.g = 97;
      var6.L = 540;

      for (int var7 = 73; var7 >= 0; var7--) {
         LocalDate var8 = F.minusDays((long)var7);
         boolean var9 = var8.getDayOfWeek() == DayOfWeek.SATURDAY || var8.getDayOfWeek() == DayOfWeek.SUNDAY;
         if (var7 <= 9 || !(var4.nextFloat() < (var9 ? 0.08F : 0.3F))) {
            double var10 = var9 ? 2.2 + var4.nextGaussian() * 1.0 : 1.05 + var4.nextGaussian() * 0.55;
            var10 *= 0.75 + 0.5 * (double)(73 - var7) / 73.0;
            if (var7 >= 19 && var7 <= 23) {
               var10++;
            }

            if (var7 == 0) {
               var10 = 1.4;
            }

            var10 = Math.max(0.2, var10);
            ProfilePlay var12 = var5.day(var8);
            var12.A = var10 * 3600.0;
            double var13 = 1.1 + (double)var4.nextFloat() * 1.4;
            double var15 = var12.A * var13;
            var12.j = var15 * 0.34;
            var12.B = var15 * 0.3;
            var12.J = var15 * (0.18 + (double)var4.nextFloat() * 0.1);
            var12.u = var15 * 0.04;
            var12.y = var15 * 0.06;
            var12.d = var15 * 0.03;
            var12.E = (int)(var10 * (double)(170 + var4.nextInt(160)));
            var12.t = (int)(var10 * (double)(90 + var4.nextInt(150)));
            var12.n = (int)(var10 * (double)(35 + var4.nextInt(70)));
            var12.k = var4.nextFloat() < 0.4F ? var4.nextInt(4) : 0;
            var12.Y = (int)(var10 * (double)(6 + var4.nextInt(14)));
            var12.g = var4.nextFloat() < 0.5F ? 1 + var4.nextInt(2) : 0;
            var12.L = (int)(var10 * (double)(2 + var4.nextInt(7)));
            long var17 = var8.atTime(19, 0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            String var22;
            if (var4.nextFloat() < 0.55F) {
               var22 = "Hypixel";
            } else if (var4.nextFloat() < 0.6F) {
               int var23 = -1232975490 + -((char)-2459);
               var22 = "Purxiy SMP";
            } else {
               int var24 = -1232975490 + -((char)-2453);
               var22 = "Aurora";
            }

            String var19 = var22;
            var5.addSession(new ProfileVersion.Inner_q(var17, var19, var12.copy()));
            ProfileVersion.b var25 = var5.place(var19.toLowerCase(), var19);
            var25.v = var25.v + var12.A;
         }
      }

      var5.place("hypixel", "Hypixel").v += 72000.0;
      var5.H = 31.4;
      var5.n = c(var2, var4);
      return var5;
   }

   static ProfileVersion.Inner_q live(ProfileVersion var0) {
      ProfilePlay var3 = var0.c.get(F).copy();
      double var4 = var0.n == null ? 1.0 : var0.n.length() / Math.max(1.0, var3.distance());
      var3.j *= var4;
      var3.B *= var4;
      var3.u *= var4;
      var3.J *= var4;
      var3.y *= var4;
      var3.d *= var4;
      long var6 = F.atTime(20, 12).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
      return new ProfileVersion.Inner_q(var6, "Purxiy SMP", var3);
   }

   private static ProfileStart c(long var0, Random var2) {
      double var19 = 0.0;
      long var10003 = 6241253062132174406L ^ var0;
      short var49 = 14665;
      long var10004 = 2703443877722993452L ^ var0;
      long var4 = F.atTime(20, 12).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
      boolean var3 = false;
      int var50 = -2106163830 - -20178;
      int var55 = -2106163830 - -25135;
      ProfileStart var6 = new ProfileStart(var4, "Purxiy SMP");
      int var10000 = -2106163830 - -20168;
      String var7 = "minecraft:overworld";
      double var8 = 214.0;
      double var10 = -96.0;
      double var12 = 0.6;
      int var14 = 0;
      int var15 = 0;

      do {
         int var22 = 15315;
         long var36 = 3561164119990055346L ^ var0;
         if (var15 >= 520) {
            break;
         }

         label84: {
            var12 += Math.sin((double)var15 * 0.045) * 0.06 + var2.nextGaussian() * 0.05;
            var10000 = var15;
            if (!var3) {
               var22 = (short)10967;
               long var37 = 3189603601133379765L ^ var0;
               if (var15 < 260) {
                  var19 = 2.3;
                  break label84;
               }

               var10000 = var15;
            }

            var22 = (short)16419;
            long var38 = 5379515539301452361L ^ var0;
            var19 = var10000 < 330 ? 6.5 : 2.1;
         }

         double var16;
         var16 = var19;
         var10000 = var15;
         label78:
         if (!var3) {
            var22 = (short)18197;
            long var39 = 357432039783320949L ^ var0;
            if (var15 >= 260) {
               var10000 = var15;
               if (var3) {
                  break label78;
               }

               var22 = (short)20452;
               long var40 = 3943935925834761615L ^ var0;
               if (var15 < 330) {
                  var12 += (Math.atan2(-96.0 - var10, 214.0 - var8) - var12) * 0.04;
               }
            }

            var10000 = var15;
         }

         if (!var3) {
            var22 = (short)20452;
            long var41 = 3943935925834761615L ^ var0;
            if (var10000 >= 330) {
               var12 += 0.028;
            }

            var8 += Math.cos(var12) * var16;
            var10 += Math.sin(var12) * var16;
            var10000 = var14;
         }

         label70: {
            var22 = var15;
            label69:
            if (!var3) {
               short var42 = 18197;
               var10003 = 357432039783320949L ^ var0;
               if (var15 >= 260) {
                  var22 = var15;
                  if (var3) {
                     break label69;
                  }

                  var42 = 20452;
                  var10003 = 3943935925834761615L ^ var0;
                  if (var15 < 330) {
                     var22 = 1;
                     break label70;
                  }
               }

               var22 = 2;
            }

            var22 += var2.nextInt(2);
         }

         var14 = var10000 + var22;
         var6.add(var7, (float)var8, (float)var10, var14, false);
         var10000 = var15;
         if (!var3) {
            int var30 = 2234;
            long var44 = 4692390169454969564L ^ var0;
            if (var15 == 150) {
               var30 = -2106163830 - -20171;
               int var53 = (int)var0;
               var6.mark("death", var7, (float)var8, (float)var10, var14);
            }

            var10000 = var15;
         }

         label59: {
            label58: {
               if (!var3) {
                  short var32 = 13048;
                  long var46 = 8312699114614700187L ^ var0;
                  if (var10000 == 90) {
                     break label58;
                  }

                  var10000 = var15;
               }

               short var33 = 15669;
               long var47 = 6224328887822726994L ^ var0;
               if (var10000 != 420) {
                  break label59;
               }
            }

            var22 = -2106163830 - -20166;
            int var54 = (int)var0;
            var6.mark("kill", var7, (float)var8, (float)var10, var14);
         }

         var15++;
      } while (!var3);

      return var6;
   }
   static {
      String[] var13 = new String[10];
      int var11 = 0;
      String var10 = "]\u0096;\u0087%\u0007Þïó*\u001f)\u0095\u0007\u0012\u000bj¶,ºó\u0006$\u0096\u0086\u008eù\u007f\nÎ\u009eè\u0098/PìÒÀ*\u0004¼Æä\u0018\u0006Ö\tøQPC\u0013\u0011Ù\u0095ò\u0015¨¡\u00929ÛZ\u0017áE_Ï\u0019ÿ\u001c";
      int var12 = "]\u0096;\u0087%\u0007Þïó*\u001f)\u0095\u0007\u0012\u000bj¶,ºó\u0006$\u0096\u0086\u008eù\u007f\nÎ\u009eè\u0098/PìÒÀ*\u0004¼Æä\u0018\u0006Ö\tøQPC\u0013\u0011Ù\u0095ò\u0015¨¡\u00929ÛZ\u0017áE_Ï\u0019ÿ\u001c"
         .length();
      char var9 = 5;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 89;
                     case 1 -> 29;
                     case 2 -> 50;
                     case 3 -> 75;
                     case 4 -> 33;
                     case 5 -> 36;
                     default -> 73;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[10];
                     long var0 = 54080278454065L;
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "Ý&`f\u00ad\u0010-\u0010ú.Ã¥\u0085\u009c´`(\u0081a}À\u009f¦kSÒ\u001aL\u0014àÙ êÕC\u001aµ #'\u001fØ`º\u009b¦\u0017\u009b¯Uju×¢&ñ>ÒÙÃ_õ\u001b\u0083";
                     int var5 = "Ý&`f\u00ad\u0010-\u0010ú.Ã¥\u0085\u009c´`(\u0081a}À\u009f¦kSÒ\u001aL\u0014àÙ êÕC\u001aµ #'\u001fØ`º\u009b¦\u0017\u009b¯Uju×¢&ñ>ÒÙÃ_õ\u001b\u0083"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    d = var6;
                                    e = new Integer[10];
                                    F = LocalDate.of(2026, 9, 27);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u0095\u0004\u001a\u009cÒ\bQ\u0014[\tÈ·y\u0081ÞÒ";
                                 var5 = "\u0095\u0004\u001a\u009cÒ\bQ\u0014[\tÈ·y\u0081ÞÒ".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "0i\nú 3r\n`Í=ò\u0095\u001d»{*\u001f";
                  var12 = "0i\nú 3r\n`Í=ò\u0095\u001d»{*\u001f".length();
                  var9 = 7;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

}
