package dev.purxiy.features.radiance;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class RadianceCustom {
   public static final String h;
   public static final Map<String, String> o;
   static final RadianceCustom x;
   static final RadianceCustom Y;
   static final RadianceCustom c;
   public static final String C;
   static final List<RadianceCustom> H;
   private static int n;
   private static RadianceCustom m;
   private static RadianceCustom a;
   final String g;
   public final int q;
   public final int E;
   public final int T;
   private static final String[] b;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;

   private RadianceCustom(String var1, int var2, int var3, int var4) {
      this.g = var1;
      this.q = var2;
      this.E = var3;
      this.T = var4;
   }

   public static String[] names() {
      String[] var2 = new String[H.size() + 1];

      for (int var3 = 0; var3 < H.size(); var3++) {
         var2[var3] = H.get(var3).g;
      }

      int var10001 = H.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static RadianceCustom resolve(String var0, int var1) {
      long var2 = 103458557389460L;
      long var4 = var2 ^ 42137975733311L;
      long var6 = var2 ^ 25335420630734L;
      var0 = o.getOrDefault(var0, var0);
      if (!var0.equals(x.g) && !var0.equals(Y.g)) {
         for (RadianceCustom var9 : H) {
            if (var9.g.equals(var0)) {
               return var9;
            }
         }

         return q(var4, var1);
      } else {
         if (n != dev.purxiy.ui.theme.ThemeUniforms.generation()) {
            n = dev.purxiy.ui.theme.ThemeUniforms.generation();
            m = p(x, var6);
            a = p(Y, var6);
         }

         return var0.equals(x.g) ? m : a;
      }
   }

   private static RadianceCustom p(RadianceCustom var0, long var1) {
      String var10002 = var0.g;
      int var10003 = 22419;
      long var10004 = 8198987945692192309L ^ var1;
      var10003 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var0.q);
      short var5 = 8802;
      long var10005 = 992171796116712390L ^ var1;
      var10003 &= 16777215;
      short var6 = 24327;
      var10005 = 5189144406355728032L ^ var1;
      int var7 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var0.E);
      short var10 = 8802;
      long var10006 = 992171796116712390L ^ var1;
      int var8 = var7 & 16777215;
      short var11 = 24327;
      var10006 = 5189144406355728032L ^ var1;
      int var12 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var0.T);
      short var14 = 8802;
      long var10007 = 992171796116712390L ^ var1;
      return new RadianceCustom(var10002, var10003, var8, var12 & 16777215);
   }

   private static RadianceCustom q(long var0, int var2) {
      long var3 = var0 ^ 78125268676688L;
      float[] var5 = MixinHelper_R.rgbToHsv(var2);
      int var6 = t(var3, var5[0] - 0.035F, var5[1] * 0.72F, Math.min(1.0F, var5[2] * 1.08F));
      int var7 = t(var3, var5[0] + 0.06F, var5[1] * 0.9F, var5[2]);
      short var10005 = 8802;
      long var10006 = 992154918244491575L ^ var0;
      return new RadianceCustom("Custom", var6, var2 & 16777215, var7);
   }

   private static int t(long var0, float var2, float var3, float var4) {
      int var10000 = MixinHelper_R.hsvToRgb(var2 - (float)Math.floor((double)var2), var3, var4);
      short var10001 = 7190;
      long var10002 = 5666256453891305234L ^ var0;
      return var10000 & 16777215;
   }
   static {
      long var13 = 29541987465582L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "Xcrwo@\u0006{×D$º\u0000\u0006{\u001fD=º#\u0006H½p¬/;\u0006©s\u001e°ñ\u0092\u0005ÄrB\u001a\u008a\u0006\u0095ÏËâXò";
      int var10 = "Xcrwo@\u0006{×D$º\u0000\u0006{\u001fD=º#\u0006H½p¬/;\u0006©s\u001e°ñ\u0092\u0005ÄrB\u001a\u008a\u0006\u0095ÏËâXò".length();
      char var7 = 6;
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
                     case 0 -> 18;
                     case 1 -> 88;
                     case 2 -> 49;
                     case 3 -> 122;
                     case 4 -> 102;
                     case 5 -> 92;
                     default -> 112;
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
                     b = var11;
                     d = new String[9];
                     int var19 = -1202401302;
                     var10001 = -1202400278;
                     int var46 = (int)var13;
                     C = "Custom";
                     int var20 = -1202401298;
                     var10001 = -1202404672;
                     int var47 = (int)var13;
                     h = "Accent";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "é°Ìm¦_\u008fx}ÚÕt.Ö±\r";
                     int var3 = "é°Ìm¦_\u008fx}ÚÕt.Ö±\r".length();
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
                                    e = var4;
                                    f = new Integer[4];
                                    int var22 = -1202436180 - -((char)-30657);
                                    var33 = 1202436180 - (char)-19371;
                                    int var50 = (int)var13;
                                    var33 = -1202436180 - -((char)-30660);
                                    int var51 = -1202436180 - -19047;
                                    int var67 = (int)var13;
                                    o = Map.of("Lilac", "Accent");
                                    int var52 = -1202436180 - -((char)-30655);
                                    int var68 = -1202436180 - -((char)-28607);
                                    int var73 = (int)var13;
                                    x = new RadianceCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = -1202436180 - -((char)-30662);
                                    int var69 = -1202436180 - -((char)-20501);
                                    int var74 = (int)var13;
                                    Y = new RadianceCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = -1202436180 - -((char)-30659);
                                    int var70 = 1202436180 - (char)-25014;
                                    int var75 = (int)var13;
                                    c = new RadianceCustom("Dream", 16758499, 12890367, 10404095);
                                    H = List.of(x, Y, c);
                                    n = Integer.MIN_VALUE;
                                    m = x;
                                    a = Y;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "×dôC\u0013\u00923\u0094dÚT\u0014\u0082*»\u0001";
                                 var3 = "×dôC\u0013\u00923\u0094dÚT\u0014\u0082*»\u0001".length();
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

                  var8 = "\u00029\u009a\u000b·\u0006\u008b³*¤P\u0089";
                  var10 = "\u00029\u009a\u000b·\u0006\u008b³*¤P\u0089".length();
                  var7 = 5;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
