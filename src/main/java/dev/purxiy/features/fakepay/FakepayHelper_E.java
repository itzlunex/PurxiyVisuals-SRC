package dev.purxiy.features.fakepay;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import javax.annotation.Nullable;

final class FakepayHelper_E {
   private static final String[] E;
   private static final String[] f;
   private static final int[] G;
   private static final Pattern M;
   private static final double C = 10.0;
   private static final double e = 10.0;
   public static int g;

   private FakepayHelper_E() {
   }

   static double parse(@Nullable String var0) {
      long var1 = 122323283390996L;
      long var3 = var1 ^ 129802307831239L;
      if (var0 == null) {
         return Double.NaN;
      } else {
         String var5 = var0.strip().toLowerCase(Locale.ROOT).replace(",", "").replace("_", "").replace(" ", "");

         while (!var5.isEmpty() && (var5.charAt(0) == '$' || var5.charAt(0) == 8364 || var5.charAt(0) == 163)) {
            var5 = var5.substring(1);
         }

         if (var5.isEmpty()) {
            return Double.NaN;
         } else {
            for (int var6 = 0; var6 < E.length; var6++) {
               if (var5.endsWith(E[var6]) && var5.length() > E[var6].length()) {
                  double var7 = W(var5.substring(0, var5.length() - E[var6].length()), var3);
                  return var7 * Math.pow(10.0, (double)G[var6]);
               }
            }

            return W(var5, var3);
         }
      }
   }

   private static double W(String var0, long var1) {
      boolean var3 = false;

      try {
         double var4 = Double.parseDouble(var0);
         return Double.isFinite(var4) ? var4 : Double.NaN;
      } catch (NumberFormatException var6) {
         return Double.NaN;
      }
   }

   static String shortForm(double var0) {
      long var2 = 25760467840230L;
      long var4 = var2 ^ 3534168947652L;
      double var6 = Math.abs(var0);

      for (int var8 = 0; var8 < G.length; var8++) {
         double var9 = Math.pow(10.0, (double)G[var8]);
         if (var6 >= var9) {
            double var11 = (double)Math.round(var0 / var9 * 10.0) / 10.0;
            return k(var11, var4) + f[var8];
         }
      }

      return Long.toString(Math.round(var0));
   }

   private static String k(double var0, long var2) {
      boolean var4 = false;
      return var0 == Math.rint(var0) ? Long.toString((long)var0) : Double.toString(var0);
   }

   static class_2561 replaceNumber(class_2561 var0, String var1) {
      long var2 = 67732182237931L;
      long var4 = var2 ^ 119554754339683L;
      return l(var0, var1, var4, false);
   }

   static class_2561 replaceValue(class_2561 var0, String var1) {
      long var2 = 48767260751121L;
      long var4 = var2 ^ 137974234780825L;
      return l(var0, var1, var4, true);
   }

   private static class_2561 l(class_2561 var0, String var1, long var2, boolean var4) {
      byte var7;
      ArrayList var8;
      ArrayList var9;
      int var11;
      int var12;
      label134: {
         int var25;
         label137: {
            label138: {
               String var10;
               label131: {
                  long var5 = var2 ^ 11733174844719L;
                  var8 = new ArrayList();
                  var7 = 0;
                  var9 = new ArrayList();
                  var0.method_27658((var2x, var3) -> {
                     var8.add(var2x);
                     var9.add(var3);
                     return Optional.empty();
                  }, class_2583.field_24360);
                  var10 = String.join("", var9);
                  var25 = ((var4) ? 1 : 0);
                  if (var7 == 0) {
                     if (!var4) {
                        break label131;
                     }

                     var25 = g(var10, var5);
                  }

                  var11 = var25;
                  var12 = var10.length();
                  if (var7 == 0) {
                     break label138;
                  }
               }

               Matcher var13 = M.matcher(var10);
               var11 = -1;
               var12 = -1;

               while (var13.find()) {
                  var25 = var13.start();
                  if (var2 > 1L) {
                     var11 = var25;
                     var25 = var13.end();
                     if (var7 != 0) {
                        break label137;
                     }

                     var12 = var25;
                     var25 = var7;
                  }

                  if (var25 != 0) {
                     break;
                  }
               }
            }

            if (var2 < 0L) {
               break label134;
            }

            var25 = var11;
         }

         if (var25 < 0) {
            return var0;
         }
      }

      class_5250 var23 = class_2561.method_43473();
      int var14 = 0;
      byte var15 = 0;
      int var16 = 0;

      int var26;
      while (true) {
         if (var16 < var9.size()) {
            String var17 = (String)var9.get(var16);
            class_2583 var18 = (class_2583)var8.get(var16);
            var26 = var14;
            if (var2 >= 1L) {
               if (var7 != 0) {
                  break;
               }

               var26 = var14 + var17.length();
            }

            int var20 = var26;
            int var21 = Math.min(var20, var11);
            var26 = var21;
            int var10001 = var7;
            if (var2 >= 1L) {
               if (var7 == 0) {
                  if (var21 > var14) {
                     var23.method_10852(class_2561.method_43470(var17.substring(0, var21 - var14)).method_10862(var18));
                  }

                  var26 = var15;
               }

               var10001 = var7;
            }

            label88:
            if (var10001 == 0) {
               label98: {
                  if (var26 == 0) {
                     var26 = var11;
                     var10001 = var7;
                     if (var2 > 1L) {
                        if (var7 != 0) {
                           break label88;
                        }

                        var10001 = var14;
                     }

                     if (var2 < 1L) {
                        break label98;
                     }

                     if (var11 >= var10001) {
                        var26 = var11;
                        var10001 = var7;
                        if (var2 >= 1L) {
                           if (var7 != 0) {
                              break label88;
                           }

                           var10001 = var20;
                        }

                        if (var2 <= 1L) {
                           break label98;
                        }

                        if (var11 < var10001) {
                           var23.method_10852(class_2561.method_43470(var1).method_10862(var18));
                           var15 = 1;
                        }
                     }
                  }

                  var26 = var14;
                  var10001 = var12;
               }

               var26 = Math.max(var26, var10001);
            }

            int var22 = var26;
            int var28 = var7;
            if (var2 > 1L) {
               if (var7 == 0) {
                  var28 = var20;
                  if (var2 >= 1L) {
                     if (var20 > var22) {
                        var23.method_10852(class_2561.method_43470(var17.substring(var22 - var14)).method_10862(var18));
                     }

                     var28 = var20;
                  }

                  var14 = var28;
                  var16++;
               }

               var28 = var7;
            }

            if (var28 == 0) {
               continue;
            }
         }

         if (var2 < 1L) {
            return var23;
         }

         var26 = var15;
         break;
      }

      if (var26 == 0) {
         var23.method_10852(class_2561.method_43470(var1));
      }

      return var23;
   }
   private static int g(String var0, long var1) {
      int var4 = 0;
      boolean var3 = false;

      int var10000;
      label44:
      while (true) {
         if (var4 < var0.length()) {
            var10000 = var0.charAt(var4);
            boolean var10001 = var3;
            if (var1 >= 0L) {
               if (var3) {
                  break;
               }

               var10001 = var3;
            }

            if (var10001) {
               return var10000;
            }

            boolean var5 = Character.isDigit((char)var10000);
            if (var1 > 0L) {
               if (var5) {
                  return var4;
               }

               var4++;
               var5 = var3;
            }

            if (!var5) {
               continue;
            }
         }

         while (var1 < 0L) {
            if (!var3) {
               continue label44;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }
   static {
      String[] var0 = new String[3];
      int var4 = 0;
      String var3 = "y\"\u0002Y\u0002*t\u0012r#\u0015m*u\\\u0001@K\u001fu\u0017^\u0016E*2Wu-]+,?]C=D2\u0013\u0001r|\u0007x\"Xj9";
      int var5 = "y\"\u0002Y\u0002*t\u0012r#\u0015m*u\\\u0001@K\u001fu\u0017^\u0016E*2Wu-]+,?]C=D2\u0013\u0001r|\u0007x\"Xj9".length();
      char var2 = 2;
      int var1 = -1;

      while (true) {
         char[] var18;
         label39: {
            char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
            int var10003 = var10001.length;
            int var6 = 0;
            var18 = var10001;
            int var12 = var10003;
            char[] var25;
            int var10004;
            if (var10003 <= 1) {
               var25 = var10001;
               var10004 = var6;
            } else {
               var18 = var10001;
               var12 = var10003;
               if (var10003 <= var6) {
                  break label39;
               }

               var25 = var10001;
               var10004 = var6;
            }

            while (true) {
               var25[var10004] = (char)(var25[var10004] ^ switch (var6 % 7) {
                  case 0 -> 40;
                  case 1 -> 118;
                  case 2 -> 41;
                  case 3 -> 127;
                  case 4 -> 113;
                  case 5 -> 67;
                  default -> 6;
               });
               var6++;
               if (var12 == 0) {
                  var10004 = var12;
                  var25 = var18;
               } else {
                  if (var12 <= var6) {
                     break;
                  }

                  var25 = var18;
                  var10004 = var6;
               }
            }
         }

         String var32 = new String(var18).intern();
         byte var16 = -1;
         var0[var4++] = var32;
         if ((var1 += var2) >= var5) {
            E = new String[]{var0[1], "q", "t", "b", "m", "k"};
            f = new String[]{var0[0], "Q", "T", "B", "M", "k"};
            G = new int[]{18, 15, 12, 9, 6, 3};
            M = Pattern.compile(var0[2]);
            break;
         }

         var2 = var3.charAt(var1);
      }
   }
}
