package dev.purxiy.features.afterglow;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class AfterglowCustom {
   public static final String v;
   public static final Map<String, String> n;
   static final AfterglowCustom i;
   static final AfterglowCustom B;
   static final AfterglowCustom L;
   public static final String c;
   static final List<AfterglowCustom> X;
   private static int m;
   private static AfterglowCustom r;
   private static AfterglowCustom K;
   final String p;
   public final int t;
   public final int W;
   public final int G;
   private static final String[] a;
   private static final String[] b;
   private static final long[] d;
   private static final Integer[] e;

   private AfterglowCustom(String var1, int var2, int var3, int var4) {
      this.p = var1;
      this.t = var2;
      this.W = var3;
      this.G = var4;
   }

   public static String[] names() {
      String[] var2 = new String[X.size() + 1];

      for (int var3 = 0; var3 < X.size(); var3++) {
         var2[var3] = X.get(var3).p;
      }

      int var10001 = X.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static AfterglowCustom resolve(String var0, int var1) {
      long var2 = 54139639388492L;
      long var4 = var2 ^ 48963237898229L;
      long var6 = var2 ^ 68875797916853L;
      var0 = n.getOrDefault(var0, var0);
      if (!var0.equals(i.p) && !var0.equals(B.p)) {
         for (AfterglowCustom var9 : X) {
            if (var9.p.equals(var0)) {
               return var9;
            }
         }

         return b(var6, var1);
      } else {
         if (m != ThemeUniforms.generation()) {
            m = ThemeUniforms.generation();
            r = m(var4, i);
            K = m(var4, B);
         }

         return var0.equals(i.p) ? r : K;
      }
   }

   private static AfterglowCustom m(long var0, AfterglowCustom var2) {
      String var10002 = var2.p;
      int var10003 = 21742;
      long var10004 = 8442148743967671556L ^ var0;
      var10003 = ThemeUniforms.tint(0xFF000000 | var2.t);
      short var5 = 24588;
      long var10005 = 441268169274896869L ^ var0;
      var10003 &= 16777215;
      short var6 = 19065;
      var10005 = 5501959164918143889L ^ var0;
      int var7 = ThemeUniforms.tint(0xFF000000 | var2.W);
      short var10 = 24588;
      long var10006 = 441268169274896869L ^ var0;
      int var8 = var7 & 16777215;
      short var11 = 19065;
      var10006 = 5501959164918143889L ^ var0;
      int var12 = ThemeUniforms.tint(0xFF000000 | var2.G);
      short var14 = 24588;
      long var10007 = 441268169274896869L ^ var0;
      return new AfterglowCustom(var10002, var10003, var8, var12 & 16777215);
   }

   private static AfterglowCustom b(long var0, int var2) {
      long var3 = var0 ^ 76372709613387L;
      float[] var5 = dev.purxiy.loader.fabric.bridge.MixinHelper_R.rgbToHsv(var2);
      int var6 = D(var5[0] - 0.035F, var5[1] * 0.72F, Math.min(1.0F, var5[2] * 1.08F), var3);
      int var7 = D(var5[0] + 0.06F, var5[1] * 0.9F, var5[2], var3);
      short var10005 = 3427;
      long var10006 = 487425332187453384L ^ var0;
      return new AfterglowCustom("Custom", var6, var2 & 16777215, var7);
   }

   private static int D(float var0, float var1, float var2, long var3) {
      int var10000 = dev.purxiy.loader.fabric.bridge.MixinHelper_R.hsvToRgb(var0 - (float)Math.floor((double)var0), var1, var2);
      short var10001 = 24588;
      long var10002 = 441322347756660206L ^ var3;
      return var10000 & 16777215;
   }
   static {
      long var13 = 129979532262563L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "ÝÓº\u0084YN\u0006B·\u001bÍ~M\u0006\u0087\u0002£{i\u009b\u0006\u0004-ñW\u0017\u00ad\u0005·T\u0006\u0086\u0018\u0006i\u007f,\u0011\u008bü\u0006W\u0016¹ù*Ë";
      int var10 = "ÝÓº\u0084YN\u0006B·\u001bÍ~M\u0006\u0087\u0002£{i\u009b\u0006\u0004-ñW\u0017\u00ad\u0005·T\u0006\u0086\u0018\u0006i\u007f,\u0011\u008bü\u0006W\u0016¹ù*Ë"
         .length();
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
                     case 0 -> 67;
                     case 1 -> 8;
                     case 2 -> 49;
                     case 3 -> 80;
                     case 4 -> 90;
                     case 5 -> 67;
                     default -> 42;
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
                     int var19 = 936981233;
                     var10001 = 936973132;
                     int var46 = (int)var13;
                     c = "Custom";
                     int var20 = 936981232;
                     var10001 = -936971261;
                     int var47 = (int)var13;
                     v = "Accent";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "¶þÑ\u0004®èL\u0000XÑeÃ\bà\u0019\u008b";
                     int var3 = "¶þÑ\u0004®èL\u0000XÑeÃ\bà\u0019\u008b".length();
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
                                    int var22 = 937019430 - (char)-27352;
                                    var33 = 937019430 - (char)-16378;
                                    int var50 = (int)var13;
                                    var33 = 937019430 - (char)-27342;
                                    int var51 = 937019430 - (char)-27490;
                                    int var67 = (int)var13;
                                    n = Map.of("Lilac", "Accent");
                                    int var52 = 937019430 - (char)-27345;
                                    int var68 = 937019430 - (char)-26797;
                                    int var73 = (int)var13;
                                    i = new AfterglowCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = 937019430 - (char)-27343;
                                    int var69 = 937019430 - (char)-15414;
                                    int var74 = (int)var13;
                                    B = new AfterglowCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = 937019430 - (char)-27340;
                                    int var70 = -937019430 - -((char)-15097);
                                    int var75 = (int)var13;
                                    L = new AfterglowCustom("Dream", 16758499, 12890367, 10404095);
                                    X = List.of(i, B, L);
                                    m = Integer.MIN_VALUE;
                                    r = i;
                                    K = B;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "3\u000f\u000e)Ü'!m\u0082ò\u008b\u0002Pr\u0087\u001e";
                                 var3 = "3\u000f\u000e)Ü'!m\u0082ò\u008b\u0002Pr\u0087\u001e".length();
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

                  var8 = "Dù\u0089Á?æ\u0005¤=dÓr";
                  var10 = "Dù\u0089Á?æ\u0005¤=dÓr".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
