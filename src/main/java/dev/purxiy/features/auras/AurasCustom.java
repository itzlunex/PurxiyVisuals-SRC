package dev.purxiy.features.auras;

import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class AurasCustom {
   public static final String P;
   public static final Map<String, String> d;
   static final AurasCustom y;
   static final AurasCustom J;
   static final AurasCustom F;
   public static final String p;
   static final List<AurasCustom> u;
   private static int a;
   private static AurasCustom W;
   private static AurasCustom v;
   final String o;
   public final int A;
   public final int R;
   public final int n;
   private static final String[] b;
   private static final String[] c;
   private static final long[] e;
   private static final Integer[] f;

   private AurasCustom(String var1, int var2, int var3, int var4) {
      this.o = var1;
      this.A = var2;
      this.R = var3;
      this.n = var4;
   }

   public static String[] names() {
      String[] var2 = new String[u.size() + 1];

      for (int var3 = 0; var3 < u.size(); var3++) {
         var2[var3] = u.get(var3).o;
      }

      int var10001 = u.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static AurasCustom resolve(String var0, int var1) {
      long var2 = 80868388208808L;
      long var4 = var2 ^ 34621952641732L;
      long var6 = var2 ^ 15198041655663L;
      var0 = d.getOrDefault(var0, var0);
      if (!var0.equals(y.o) && !var0.equals(J.o)) {
         for (AurasCustom var9 : u) {
            if (var9.o.equals(var0)) {
               return var9;
            }
         }

         return i(var6, var1);
      } else {
         if (a != dev.purxiy.ui.theme.ThemeUniforms.generation()) {
            a = dev.purxiy.ui.theme.ThemeUniforms.generation();
            W = k(y, var4);
            v = k(J, var4);
         }

         return var0.equals(y.o) ? W : v;
      }
   }

   private static AurasCustom k(AurasCustom var0, long var1) {
      String var10002 = var0.o;
      int var10003 = 30065;
      long var10004 = 4143327010783849937L ^ var1;
      var10003 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var0.A);
      short var5 = 17962;
      long var10005 = 7139191981458382473L ^ var1;
      var10003 &= 16777215;
      short var6 = 29856;
      var10005 = 3988758688187411458L ^ var1;
      int var7 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var0.R);
      short var10 = 17962;
      long var10006 = 7139191981458382473L ^ var1;
      int var8 = var7 & 16777215;
      short var11 = 29856;
      var10006 = 3988758688187411458L ^ var1;
      int var12 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var0.n);
      short var14 = 17962;
      long var10007 = 7139191981458382473L ^ var1;
      return new AurasCustom(var10002, var10003, var8, var12 & 16777215);
   }

   private static AurasCustom i(long var0, int var2) {
      long var3 = var0 ^ 55421072471089L;
      float[] var5 = MixinHelper_R.rgbToHsv(var2);
      int var6 = l(var5[0] - 0.035F, var5[1] * 0.72F, var3, Math.min(1.0F, var5[2] * 1.08F));
      int var7 = l(var5[0] + 0.06F, var5[1] * 0.9F, var3, var5[2]);
      short var10005 = 30278;
      long var10006 = 7002547964804001100L ^ var0;
      return new AurasCustom("Custom", var6, var2 & 16777215, var7);
   }

   private static int l(float var0, float var1, long var2, float var4) {
      int var10000 = MixinHelper_R.hsvToRgb(var0 - (float)Math.floor((double)var0), var1, var4);
      short var10001 = 17962;
      long var10002 = 7139227405769320723L ^ var2;
      return var10000 & 16777215;
   }
   static {
      long var13 = 114485426635700L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "M1\u0099ª·\u0006\u009dÎ \u001acX\u0006iú¾\u009c°\u0088\u0006é3ü`ë=\u0006\u000e\u0097R1-=\u0006d9M!Ý\u0015\u0006a\u0085\u009dºàÿ";
      int var10 = "M1\u0099ª·\u0006\u009dÎ \u001acX\u0006iú¾\u009c°\u0088\u0006é3ü`ë=\u0006\u000e\u0097R1-=\u0006d9M!Ý\u0015\u0006a\u0085\u009dºàÿ".length();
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
                     case 0 -> 94;
                     case 1 -> 118;
                     case 2 -> 82;
                     case 3 -> 103;
                     case 4 -> 76;
                     case 5 -> 74;
                     default -> 78;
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
                     c = new String[9];
                     int var19 = -1221605875;
                     var10001 = 1221607590;
                     int var46 = (int)var13;
                     P = "Accent";
                     int var20 = -1221605874;
                     var10001 = -1221618721;
                     int var47 = (int)var13;
                     p = "Custom";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "V¯\u008bM&»åÚ8ô.h/I(®";
                     int var3 = "V¯\u008bM&»åÚ8ô.h/I(®".length();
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
                                    int var22 = -1221572400 + -((char)-32057);
                                    var33 = -1221572400 + -24289;
                                    int var50 = (int)var13;
                                    var33 = -1221572400 + -((char)-32056);
                                    int var51 = -1221572400 + -26706;
                                    int var67 = (int)var13;
                                    d = Map.of("Lilac", "Accent");
                                    int var52 = -1221572400 + -((char)-32059);
                                    int var68 = 1221572400 + (char)-15675;
                                    int var73 = (int)var13;
                                    y = new AurasCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = -1221572400 + -((char)-32063);
                                    int var69 = 1221572400 + 25414;
                                    int var74 = (int)var13;
                                    J = new AurasCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = -1221572400 + -((char)-32049);
                                    int var70 = -1221572400 + -((char)-20285);
                                    int var75 = (int)var13;
                                    F = new AurasCustom("Dream", 16758499, 12890367, 10404095);
                                    u = List.of(y, J, F);
                                    a = Integer.MIN_VALUE;
                                    W = y;
                                    v = J;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ßèö\u0091,\u009fd\tÞÉ$4YD\u0098À";
                                 var3 = "ßèö\u0091,\u009fd\tÞÉ$4YD\u0098À".length();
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

                  var8 = "àáÝ:Ïv\u0005u\u0015\u009eVq";
                  var10 = "àáÝ:Ïv\u0005u\u0015\u009eVq".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
