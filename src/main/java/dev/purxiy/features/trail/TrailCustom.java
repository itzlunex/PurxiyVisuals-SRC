package dev.purxiy.features.trail;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class TrailCustom {
   public static final String b;
   public static final Map<String, String> t;
   static final TrailCustom X;
   static final TrailCustom L;
   static final TrailCustom H;
   public static final String P;
   static final List<TrailCustom> Y;
   private static int W;
   private static TrailCustom w;
   private static TrailCustom C;
   final String R;
   public final int y;
   public final int l;
   public final int N;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;

   private TrailCustom(String var1, int var2, int var3, int var4) {
      this.R = var1;
      this.y = var2;
      this.l = var3;
      this.N = var4;
   }

   public static String[] names() {
      String[] var2 = new String[Y.size() + 1];

      for (int var3 = 0; var3 < Y.size(); var3++) {
         var2[var3] = Y.get(var3).R;
      }

      int var10001 = Y.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static TrailCustom resolve(String var0, int var1) {
      long var2 = 53296437971609L;
      long var4 = var2 ^ 16728662825729L;
      long var6 = var2 ^ 116511371789527L;
      var0 = t.getOrDefault(var0, var0);
      if (!var0.equals(X.R) && !var0.equals(L.R)) {
         for (TrailCustom var9 : Y) {
            if (var9.R.equals(var0)) {
               return var9;
            }
         }

         return A(var6, var1);
      } else {
         if (W != ThemeUniforms.generation()) {
            W = ThemeUniforms.generation();
            w = c(X, var4);
            C = c(L, var4);
         }

         return var0.equals(X.R) ? w : C;
      }
   }

   private static TrailCustom c(TrailCustom var0, long var1) {
      String var10002 = var0.R;
      int var10003 = 995;
      long var10004 = 1976571746366866179L ^ var1;
      var10003 = ThemeUniforms.tint(0xFF000000 | var0.y);
      short var5 = 7101;
      long var10005 = 2922664313661840223L ^ var1;
      var10003 &= 16777215;
      short var6 = 31423;
      var10005 = 5530645115677031004L ^ var1;
      int var7 = ThemeUniforms.tint(0xFF000000 | var0.l);
      short var10 = 28766;
      long var10006 = 339270559146553535L ^ var1;
      int var8 = var7 & 16777215;
      short var11 = 31423;
      var10006 = 5530645115677031004L ^ var1;
      int var12 = ThemeUniforms.tint(0xFF000000 | var0.N);
      short var14 = 28766;
      long var10007 = 339270559146553535L ^ var1;
      return new TrailCustom(var10002, var10003, var8, var12 & 16777215);
   }

   private static TrailCustom A(long var0, int var2) {
      long var3 = var0 ^ 24573094475020L;
      float[] var5 = MixinHelper_R.rgbToHsv(var2);
      int var6 = J(var5[0] - 0.035F, var5[1] * 0.72F, Math.min(1.0F, var5[2] * 1.08F), var3);
      int var7 = J(var5[0] + 0.06F, var5[1] * 0.9F, var5[2], var3);
      short var10005 = 28766;
      long var10006 = 339232353392095081L ^ var0;
      return new TrailCustom("Custom", var6, var2 & 16777215, var7);
   }

   private static int J(float var0, float var1, float var2, long var3) {
      int var10000 = MixinHelper_R.hsvToRgb(var0 - (float)Math.floor((double)var0), var1, var2);
      short var10001 = 28766;
      long var10002 = 339217334941014629L ^ var3;
      return var10000 & 16777215;
   }
   static {
      long var13 = 94907284541157L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "ù\u009b\u0002#ú\u0005#%Y\u008c·\u0006\u007fþq¸Qð\u0006ùò¡9KÀ\u0006#±¨\u0094y_\u0006¢Ï\u0098[\u007f¦\u0006³ÞÊu\u0012ú";
      int var10 = "ù\u009b\u0002#ú\u0005#%Y\u008c·\u0006\u007fþq¸Qð\u0006ùò¡9KÀ\u0006#±¨\u0094y_\u0006¢Ï\u0098[\u007f¦\u0006³ÞÊu\u0012ú".length();
      char var7 = 5;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var40;
            label65: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var12 = 0;
               var40 = var24;
               int _vf_len_1 = var10003;
               char[] var57;
               int var10004;
               if (var10003 <= 1) {
                  var57 = var24;
                  var10004 = var12;
               } else {
                  var40 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var57 = var24;
                  var10004 = var12;
               }

               while (true) {
                  var57[var10004] = (char)(var57[var10004] ^ switch (var12 % 7) {
                     case 0 -> 39;
                     case 1 -> 57;
                     case 2 -> 112;
                     case 3 -> 42;
                     case 4 -> 16;
                     case 5 -> 31;
                     default -> 11;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var57 = var40;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var57 = var40;
                     var10004 = var12;
                  }
               }
            }

            String var64 = new String(var40).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var64;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     c = new String[9];
                     int var19 = -1392194831;
                     var10001 = 1392205408;
                     int var46 = (int)var13;
                     b = "Accent";
                     int var20 = -1392194828;
                     var10001 = 1392196136;
                     int var47 = (int)var13;
                     P = "Custom";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "\u0001#d@\u0003è\u0090=\u008c\u0017e¶»ÿ\u009c~";
                     int var3 = "\u0001#d@\u0003è\u0090=\u008c\u0017e¶»ÿ\u009c~".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var33 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var33, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var33 = var1++;
                        long var48 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var65 = -1;

                        while (true) {
                           long var72 = var48 ^ var13;
                           switch (var65) {
                              case 0:
                                 var21[var33] = var72;
                                 if (var0 >= var3) {
                                    d = var4;
                                    e = new Integer[4];
                                    int var22 = -1392225540 - -30710;
                                    var33 = -1392225540 - -24123;
                                    int var50 = (int)var13;
                                    var33 = -1392225540 - -30708;
                                    int var51 = 1392225540 - 30330;
                                    int var67 = (int)var13;
                                    t = Map.of("Lilac", "Accent");
                                    int var52 = -1392225540 - -30719;
                                    int var68 = 1392225540 - (char)-24535;
                                    int var73 = (int)var13;
                                    X = new TrailCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = -1392225540 - -30713;
                                    int var69 = -1392225540 - -16622;
                                    int var74 = (int)var13;
                                    L = new TrailCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = -1392225540 - -30711;
                                    int var70 = -1392225540 - -((char)-25709);
                                    int var75 = (int)var13;
                                    H = new TrailCustom("Dream", 16758499, 12890367, 10404095);
                                    Y = List.of(X, L, H);
                                    W = Integer.MIN_VALUE;
                                    w = X;
                                    C = L;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = " &\u008agN\u0017e!\u009dxö¤þÃ{Ý";
                                 var3 = " &\u008agN\u0017e!\u009dxö¤þÃ{Ý".length();
                                 var0 = 0;
                           }

                           int var35 = var0;
                           var0 += 8;
                           var5 = var2.substring(var35, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var33 = var1++;
                           var48 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var65 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var64;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "! è¶q\u001b\u0006éÉ£^\u000b,";
                  var10 = "! è¶q\u001b\u0006éÉ£^\u000b,".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
