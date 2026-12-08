package dev.purxiy.features.ripple;

import dev.purxiy.ui.theme.ThemeUniforms;
import java.util.List;
import java.util.Map;

public final class RippleCustom {
   public static final String V;
   public static final Map<String, String> w;
   static final RippleCustom t;
   static final RippleCustom C;
   static final RippleCustom q;
   public static final String Y;
   static final List<RippleCustom> d;
   private static int r;
   private static RippleCustom x;
   private static RippleCustom G;
   final String R;
   public final int D;
   public final int v;
   public final int H;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] e;

   private RippleCustom(String var1, int var2, int var3, int var4) {
      this.R = var1;
      this.D = var2;
      this.v = var3;
      this.H = var4;
   }

   public static String[] names() {
      String[] var2 = new String[d.size() + 1];

      for (int var3 = 0; var3 < d.size(); var3++) {
         var2[var3] = d.get(var3).R;
      }

      int var10001 = d.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static RippleCustom resolve(String var0, int var1) {
      long var2 = 32720553433411L;
      long var4 = var2 ^ 101378926863710L;
      long var6 = var2 ^ 61999348700533L;
      var0 = w.getOrDefault(var0, var0);
      if (!var0.equals(t.R) && !var0.equals(C.R)) {
         for (RippleCustom var9 : d) {
            if (var9.R.equals(var0)) {
               return var9;
            }
         }

         return n(var1, var4);
      } else {
         if (r != ThemeUniforms.generation()) {
            r = ThemeUniforms.generation();
            x = u(t, var6);
            G = u(C, var6);
         }

         return var0.equals(t.R) ? x : G;
      }
   }

   private static RippleCustom u(RippleCustom var0, long var1) {
      String var10002 = var0.R;
      int var10003 = 31945;
      long var10004 = 3525465750099999660L ^ var1;
      var10003 = ThemeUniforms.tint(0xFF000000 | var0.D);
      short var5 = 30868;
      long var10005 = 8079612980696662000L ^ var1;
      var10003 &= 16777215;
      short var6 = 10709;
      var10005 = 1815830456454672050L ^ var1;
      int var7 = ThemeUniforms.tint(0xFF000000 | var0.v);
      short var10 = 30868;
      long var10006 = 8079612980696662000L ^ var1;
      int var8 = var7 & 16777215;
      short var11 = 10709;
      var10006 = 1815830456454672050L ^ var1;
      int var12 = ThemeUniforms.tint(0xFF000000 | var0.H);
      short var14 = 30868;
      long var10007 = 8079612980696662000L ^ var1;
      return new RippleCustom(var10002, var10003, var8, var12 & 16777215);
   }

   private static RippleCustom n(int var0, long var1) {
      long var3 = var1 ^ 51542246768952L;
      float[] var5 = dev.purxiy.loader.fabric.bridge.MixinHelper_R.rgbToHsv(var0);
      int var6 = i(var5[0] - 0.035F, var5[1] * 0.72F, var3, Math.min(1.0F, var5[2] * 1.08F));
      int var7 = i(var5[0] + 0.06F, var5[1] * 0.9F, var3, var5[2]);
      short var10005 = 30868;
      long var10006 = 8079714353697558491L ^ var1;
      return new RippleCustom("Custom", var6, var0 & 16777215, var7);
   }

   private static int i(float var0, float var1, long var2, float var4) {
      int var10000 = dev.purxiy.loader.fabric.bridge.MixinHelper_R.hsvToRgb(var0 - (float)Math.floor((double)var0), var1, var4);
      short var10001 = 19772;
      long var10002 = 5070886788284316489L ^ var2;
      return var10000 & 16777215;
   }
   static {
      long var13 = 74421126748673L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "Z2¥/J¤\u0006¨Á©\u0094Øù\u0005\u008aÂ\u001c\u0006¸\u0006F\u001dt\u000fc\u008a\u0006 EúÁ¡y\u0006ÿ\u001f3C¬\u009a\u0006\u0080B¬äx÷";
      int var10 = "Z2¥/J¤\u0006¨Á©\u0094Øù\u0005\u008aÂ\u001c\u0006¸\u0006F\u001dt\u000fc\u008a\u0006 EúÁ¡y\u0006ÿ\u001f3C¬\u009a\u0006\u0080B¬äx÷".length();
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
                     case 0 -> 14;
                     case 1 -> 123;
                     case 2 -> 37;
                     case 3 -> 108;
                     case 4 -> 59;
                     case 5 -> 113;
                     default -> 37;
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
                     b = new String[9];
                     int var19 = 2066573611;
                     var10001 = 2066556646;
                     int var46 = (int)var13;
                     V = "Accent";
                     int var20 = 2066573613;
                     var10001 = 2066547806;
                     int var47 = (int)var13;
                     Y = "Custom";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "\u0092\u0002Ùï@ó\u00168\u0082UÕ®¼\u0087í\u009b";
                     int var3 = "\u0092\u0002Ùï@ó\u00168\u0082UÕ®¼\u0087í\u009b".length();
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
                                    c = var4;
                                    e = new Integer[4];
                                    int var22 = 2066580690 - 7078;
                                    var33 = 2066580690 - 20868;
                                    int var50 = (int)var13;
                                    var33 = 2066580690 - 7075;
                                    int var51 = -2066580690 - -6834;
                                    int var67 = (int)var13;
                                    w = Map.of("Lilac", "Accent");
                                    int var52 = 2066580690 - 7087;
                                    int var68 = 2066580690 - 24896;
                                    int var73 = (int)var13;
                                    t = new RippleCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = 2066580690 - 7076;
                                    int var69 = -2066580690 - -12505;
                                    int var74 = (int)var13;
                                    C = new RippleCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = 2066580690 - 7081;
                                    int var70 = 2066580690 - 16966;
                                    int var75 = (int)var13;
                                    q = new RippleCustom("Dream", 16758499, 12890367, 10404095);
                                    d = List.of(t, C, q);
                                    r = Integer.MIN_VALUE;
                                    x = t;
                                    G = C;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ªý¼ø\u0090\u0090£\u0092F?\u0089É\u008bS8\u0085";
                                 var3 = "ªý¼ø\u0090\u0090£\u0092F?\u0089É\u008bS8\u0085".length();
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

                  var8 = "¹\u0087zÖR\u0006P\u009däÚb\u001a";
                  var10 = "¹\u0087zÖR\u0006P\u009däÚb\u001a".length();
                  var7 = 5;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
