package dev.purxiy.features.fakestats;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import javax.annotation.Nullable;

final class FakestatsHelper_X {
   private static final String[] v;
   private static final String[] G;
   private static final int[] g;
   private static final Pattern p;
   private static final double T = 10.0;
   private static final double J = 10.0;
   public static boolean Q;

   private FakestatsHelper_X() {
   }

   static double parse(@Nullable String var0) {
      long var1 = 86489153035873L;
      long var3 = var1 ^ 15397860594557L;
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
            for (int var6 = 0; var6 < v.length; var6++) {
               if (var5.endsWith(v[var6]) && var5.length() > v[var6].length()) {
                  double var7 = C(var5.substring(0, var5.length() - v[var6].length()), var3);
                  return var7 * Math.pow(10.0, (double)g[var6]);
               }
            }

            return C(var5, var3);
         }
      }
   }

   private static double C(String var0, long var1) {
      boolean var3 = false;

      try {
         double var4 = Double.parseDouble(var0);
         return Double.isFinite(var4) ? var4 : Double.NaN;
      } catch (NumberFormatException var6) {
         return Double.NaN;
      }
   }

   static String shortForm(double var0) {
      long var2 = 53156368501471L;
      long var10001 = var2 ^ 15090523286945L;
      int var4 = (int)((var2 ^ 15090523286945L) >>> 56);
      int var5 = (int)((var2 ^ 15090523286945L) << 8 >>> 32);
      int var6 = (int)(var10001 << 40 >>> 40);
      double var7 = Math.abs(var0);

      for (int var9 = 0; var9 < g.length; var9++) {
         double var10 = Math.pow(10.0, (double)g[var9]);
         if (var7 >= var10) {
            double var12 = (double)Math.round(var0 / var10 * 10.0) / 10.0;
            return h((byte)var4, var12, var5, var6) + G[var9];
         }
      }

      return Long.toString(Math.round(var0));
   }

   private static String h(byte var0, double var1, int var3, int var4) {
      boolean var7 = false;
      return var1 == Math.rint(var1) ? Long.toString((long)var1) : Double.toString(var1);
   }

   static class_2561 replaceNumber(class_2561 var0, String var1) {
      long var2 = 113604136828634L;
      long var10001 = var2 ^ 130654250765669L;
      int var4 = (int)((var2 ^ 130654250765669L) >>> 32);
      int var5 = (int)((var2 ^ 130654250765669L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      return S(var0, var4, (short)var5, var1, (char)var6, false);
   }

   static class_2561 replaceValue(class_2561 var0, String var1) {
      long var2 = 136791688882355L;
      long var10001 = var2 ^ 120875849014028L;
      int var4 = (int)((var2 ^ 120875849014028L) >>> 32);
      int var5 = (int)((var2 ^ 120875849014028L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      return S(var0, var4, (short)var5, var1, (char)var6, true);
   }

   private static class_2561 S(class_2561 var0, int var1, short var2, String var3, char var4, boolean var5) {
      byte var11;
      ArrayList var12;
      ArrayList var13;
      int var15;
      int var16;
      label133: {
         int var28;
         label136: {
            label137: {
               String var14;
               label138: {
                  long var6 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48;
                  int var8 = (int)((var6 ^ 69063657874284L) >>> 48);
                  long var9 = (var6 ^ 69063657874284L) << 16 >>> 16;
                  var12 = new ArrayList();
                  var13 = new ArrayList();
                  var11 = 0;
                  var0.method_27658((var2x, var3x) -> {
                     var12.add(var2x);
                     var13.add(var3x);
                     return Optional.empty();
                  }, class_2583.field_24360);
                  var14 = String.join("", var13);
                  var28 = ((var5) ? 1 : 0);
                  if (var11 == 0) {
                     if (!var5) {
                        break label138;
                     }

                     var28 = b((short)var8, var14, var9);
                  }

                  var15 = var28;
                  var28 = var11;
                  var16 = var14.length();
                  if (var4 < 0) {
                     break label136;
                  }

                  if (var11 == 0) {
                     break label137;
                  }
               }

               Matcher var17 = p.matcher(var14);
               var15 = -1;
               var16 = -1;

               while (var17.find()) {
                  Matcher var29 = var17;
                  if (var2 < 0) {
                     var15 = var17.start();
                     if (var11 != 0) {
                        break label133;
                     }

                     var29 = var17;
                  }

                  var16 = var29.end();
                  if (var11 != 0) {
                     break;
                  }
               }
            }

            if (var1 <= 0) {
               break label133;
            }

            var28 = var15;
         }

         if (var28 < 0) {
            return var0;
         }
      }

      class_5250 var27 = class_2561.method_43473();
      int var18 = 0;
      byte var19 = 0;
      int var20 = 0;

      while (true) {
         if (var20 < var13.size()) {
            String var21 = (String)var13.get(var20);
            int var30 = var11;
            class_2583 var22 = (class_2583)var12.get(var20);
            int var24 = var18 + var21.length();
            if (var1 > 0) {
               if (var11 != 0) {
                  break;
               }

               var30 = Math.min(var24, var15);
            }

            int var25 = var30;
            var30 = var25;
            int var10001 = var11;
            if (var2 < 0) {
               if (var11 == 0) {
                  if (var25 > var18) {
                     var27.method_10852(class_2561.method_43470(var21.substring(0, var25 - var18)).method_10862(var22));
                  }

                  var30 = var19;
               }

               var10001 = var11;
            }

            label86:
            if (var10001 == 0) {
               label96: {
                  if (var30 == 0) {
                     var30 = var15;
                     var10001 = var11;
                     if (var2 <= 0) {
                        if (var11 != 0) {
                           break label86;
                        }

                        var10001 = var18;
                     }

                     if (var2 > 0) {
                        break label96;
                     }

                     if (var15 >= var10001) {
                        var30 = var15;
                        var10001 = var11;
                        if (var1 >= 0) {
                           if (var11 != 0) {
                              break label86;
                           }

                           var10001 = var24;
                        }

                        if (var2 >= 0) {
                           break label96;
                        }

                        if (var15 < var10001) {
                           var27.method_10852(class_2561.method_43470(var3).method_10862(var22));
                           var19 = 1;
                        }
                     }
                  }

                  var30 = var18;
                  var10001 = var16;
               }

               var30 = Math.max(var30, var10001);
            }

            int var26 = var30;
            int var32 = var11;
            if (var2 <= 0) {
               if (var11 == 0) {
                  var32 = var24;
                  if (var4 >= 0) {
                     if (var24 > var26) {
                        var27.method_10852(class_2561.method_43470(var21.substring(var26 - var18)).method_10862(var22));
                     }

                     var32 = var24;
                  }

                  var18 = var32;
                  var20++;
               }

               var32 = var11;
            }

            if (var32 == 0) {
               continue;
            }
         }

         if (var2 < 0 && var19 == 0) {
            var27.method_10852(class_2561.method_43470(var3));
         }
         break;
      }

      return var27;
   }
   private static int b(short var0, String var1, long var2) {
      int var7 = 0;
      boolean var6 = false;

      int var10000;
      label44:
      while (true) {
         if (var7 < var1.length()) {
            var10000 = var1.charAt(var7);
            boolean var10001 = var6;
            if (var0 >= 0) {
               if (var6) {
                  break;
               }

               var10001 = var6;
            }

            if (var10001) {
               return var10000;
            }

            boolean var8 = Character.isDigit((char)var10000);
            if (var2 >= 1L) {
               if (var8) {
                  return var7;
               }

               var7++;
               var8 = var6;
            }

            if (!var8) {
               continue;
            }
         }

         while (var2 <= 0L) {
            if (!var6) {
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
      String var3 = "58\u0002\u0015\u0018*\u0018(kH26?\u0019f\u0018+lD`{d\u000f.\riB\u0019\u0017D@\u000bdH/\u0007]Y4Zg\u0010=aI\u007f1,";
      int var5 = "58\u0002\u0015\u0018*\u0018(kH26?\u0019f\u0018+lD`{d\u000f.\riB\u0019\u0017D@\u000bdH/\u0007]Y4Zg\u0010=aI\u007f1,".length();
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
                  case 0 -> 68;
                  case 1 -> 76;
                  case 2 -> 48;
                  case 3 -> 20;
                  case 4 -> 86;
                  case 5 -> 24;
                  default -> 19;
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
            v = new String[]{var0[0], "q", "t", "b", "m", "k"};
            G = new String[]{var0[1], "Q", "T", "B", "M", "k"};
            g = new int[]{18, 15, 12, 9, 6, 3};
            p = Pattern.compile(var0[2]);
            break;
         }

         var2 = var3.charAt(var1);
      }
   }
}
