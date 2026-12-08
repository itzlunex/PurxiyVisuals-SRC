package dev.purxiy.features.roles;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import javax.annotation.Nullable;

final class RolesISO885915 {
   private static final long[] a;
   private static final Integer[] b;

   private RolesISO885915() {
   }

   static class_5250 legacy(String var0, class_2583 var1) {
      long var2 = 50213247587020L;
      long var4 = var2 ^ 98381489182160L;
      long var10001 = var2 ^ 122935209305836L;
      int var6 = (int)((var2 ^ 122935209305836L) >>> 32);
      int var7 = (int)((var2 ^ 122935209305836L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      class_5250 var9 = class_2561.method_43473();
      StringBuilder var10 = new StringBuilder();
      class_2583 var11 = var1;

      for (int var12 = 0; var12 < var0.length(); var12++) {
         char var13 = var0.charAt(var12);
         if ((var13 == '&' || var13 == 167) && var12 + 1 < var0.length()) {
            char var14 = Character.toLowerCase(var0.charAt(var12 + 1));
            class_2583 var15 = null;
            byte var16 = 1;
            if (var14 == '#' && var12 + 8 <= var0.length() && M(var0, var12 + 2, var4)) {
               var15 = var1.method_27703(class_5251.method_27717(Integer.parseInt(var0, var12 + 2, var12 + 8, 16)));
               var16 = 7;
            } else {
               class_124 var17 = class_124.method_544(var14);
               if (var17 == class_124.field_1070) {
                  var15 = var1;
               } else if (var17 != null && var17.method_543()) {
                  var15 = var1.method_10977(var17);
               } else if (var17 != null) {
                  var15 = var11.method_27706(var17);
               }
            }

            if (var15 != null) {
               G(var9, var6, var10, var7, var11, (char)var8);
               var11 = var15;
               var12 += var16;
               continue;
            }
         }

         var10.append(var13);
      }

      G(var9, var6, var10, var7, var11, (char)var8);
      return var9;
   }

   private static void G(class_5250 var0, int var1, StringBuilder var2, int var3, class_2583 var4, char var5) {
      boolean var8 = false;
      if (!var2.isEmpty()) {
         var0.method_10852(class_2561.method_43470(var2.toString()).method_10862(var4));
         var2.setLength(0);
      }
   }
   private static boolean M(String var0, int var1, long var2) {
      int var5 = var1;
      byte var4 = 0;

      int var10000;
      label48:
      while (true) {
         short var10002 = 4124;
         long var10003 = 8756926556906746899L ^ var2;
         if (var5 < var1 + 6) {
            var10000 = var0.charAt(var5);
            short var10001 = var4;
            if (var2 > 1L) {
               if (var4 != 0) {
                  break;
               }

               var10001 = var4;
            }

            if (var2 >= 0L) {
               if (var10001 != 0) {
                  return var10000 != 0;
               }

               var10001 = 26916;
               long var8 = 7588156165815864618L ^ var2;
               var10001 = 16;
            }

            var10000 = Character.digit((char)var10000, var10001);
            if (var2 > 1L) {
               if (var10000 < 0) {
                  return false;
               }

               var5++;
               var10000 = var4;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         while (var2 <= 0L) {
            if (var4 == 0) {
               continue label48;
            }
         }

         var10000 = 1;
         break;
      }

      return var10000 != 0;
   }

   static String plain(String var0) {
      return legacy(var0, class_2583.field_24360).getString();
   }

   @Nullable
   static class_5250 fromName(class_2561 var0, String var1) {
      long var2 = 117389550978820L;
      long var4 = var2 ^ 87567511377807L;
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      StringBuilder var8 = new StringBuilder();
      var0.method_27658((var3, var4x) -> {
         var6.add(var3);
         var7.add(var4x);
         var8.append(var4x);
         return Optional.empty();
      }, class_2583.field_24360);
      int var9 = find(var8, var1);
      if (var9 < 0) {
         return null;
      } else {
         class_5250 var10 = class_2561.method_43473();
         int var11 = 0;

         for (int var12 = 0; var12 < var7.size(); var12++) {
            String var13 = (String)var7.get(var12);
            int var14 = var11 + var13.length();
            if (var14 > var9) {
               String var15 = var11 >= var9 ? var13 : X(var4, var13, var9 - var11) + var13.substring(var9 - var11);
               var10.method_10852(class_2561.method_43470(var15).method_10862((class_2583)var6.get(var12)));
            }

            var11 = var14;
         }

         return var10;
      }
   }

   static int find(CharSequence var0, String var1) {
      long var2 = 83693019208907L;
      long var4 = var2 ^ 136000328801295L;
      if (var1.isEmpty()) {
         return -1;
      } else {
         String var6 = var0.toString().toLowerCase(Locale.ROOT);
         String var7 = var1.toLowerCase(Locale.ROOT);

         for (int var8 = var6.indexOf(var7); var8 >= 0; var8 = var6.indexOf(var7, var8 + 1)) {
            int var9 = var8 + var7.length();
            boolean var10 = var8 == 0 || !H(var4, var6.charAt(var8 - 1)) || var8 >= 2 && var6.charAt(var8 - 2) == 167;
            boolean var11 = var9 >= var6.length() || !H(var4, var6.charAt(var9)) || var6.charAt(var9) == 167;
            if (var10 && var11) {
               return var8;
            }
         }

         return -1;
      }
   }

   private static boolean H(long var0, char var2) {
      boolean var3 = false;
      char var10000 = var2;
      if (var0 >= 0L) {
         var10000 = Character.isLetterOrDigit(var2) ? (char)1 : (char)0;
      }

      if (var0 >= 0L) {
         if (var10000 != 0) {
            return true;
         }

         var10000 = var2;
      }

      short var10001 = 0;
      if (var0 >= 1L) {
         if (false) {
            return var10000 != 0;
         }

         var10001 = 5957;
         long var10002 = 360569713130927248L ^ var0;
         var10001 = 95;
      }

      return (((var10000 != var10001 ? 0 : 1)) != 0);
   }
   private static String X(long var0, String var2, int var3) {
      char var8 = 0;
      StringBuilder var5 = new StringBuilder();
      int var6 = 0;
      byte var4 = 0;

      String var10000;
      label78:
      while (true) {
         if (var6 + 1 < var3) {
            var10000 = var2;
            int var10001 = var4;
            if (var0 >= 0L) {
               if (var4 != 0) {
                  break;
               }

               var10001 = var4;
            }

            label83: {
               label84: {
                  if (var0 > 1L) {
                     if (var10001 == 0) {
                        var8 = var2.charAt(var6);
                        if (var0 < 1L) {
                           break label83;
                        }

                        short var10 = 14252;
                        long var10002 = 8274396316470838327L ^ var0;
                        if (var8 != 167) {
                           break label84;
                        }

                        var10000 = var2;
                     }

                     var10001 = var6 + 1;
                  }

                  label86: {
                     class_124 var7 = class_124.method_544(var10000.charAt(var10001));
                     class_124 var9 = var7;
                     short var11 = var4;
                     if (var0 > 0L) {
                        if (var4 == 0) {
                           if (var7 == null) {
                              break label86;
                           }

                           var9 = var7;
                        }

                        var11 = var4;
                     }

                     label57: {
                        label56: {
                           if (var11 == 0) {
                              if (var9.method_543()) {
                                 break label56;
                              }

                              var9 = var7;
                           }

                           if (var9 != class_124.field_1070) {
                              break label57;
                           }
                        }

                        var5.setLength(0);
                     }

                     var11 = 1574;
                     long var13 = 4897534953698866618L ^ var0;
                     var5.append('§').append(var7.method_36145());
                  }

                  var6++;
               }

               var6++;
               var8 = (char)var4;
            }

            if (var8 == 0) {
               continue;
            }
         }

         while (var0 <= 0L) {
            if (var4 == 0) {
               continue label78;
            }
         }

         var10000 = var5.toString();
         break;
      }

      return var10000;
   }

   static {
      long var0 = 136147416054231L;
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "§B%Ûñ¼\u008aÞs¸ÔÔf\u0085óñµ\u0099ýËnW\u008dÜ";
      int var5 = "§B%Ûñ¼\u008aÞs¸ÔÔf\u0085óñµ\u0099ýËnW\u008dÜ".length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[5];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "\u000bú_\u008bøA-Ì¡>SÓX\r\u001cA";
                  var5 = "\u000bú_\u008bøA-Ì¡>SÓX\r\u001cA".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

}
