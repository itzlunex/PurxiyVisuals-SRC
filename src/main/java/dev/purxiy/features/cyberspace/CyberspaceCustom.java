package dev.purxiy.features.cyberspace;

import dev.purxiy.loader.fabric.bridge.MixinHelper_R;
import java.util.List;
import java.util.Map;

public final class CyberspaceCustom {
   public static final String j;
   public static final Map<String, String> n;
   static final CyberspaceCustom i;
   static final CyberspaceCustom z;
   static final CyberspaceCustom C;
   public static final String g;
   static final List<CyberspaceCustom> x;
   private static int w;
   private static CyberspaceCustom t;
   private static CyberspaceCustom a;
   final String y;
   public final int l;
   public final int M;
   public final int Q;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;

   private CyberspaceCustom(String var1, int var2, int var3, int var4) {
      this.y = var1;
      this.l = var2;
      this.M = var3;
      this.Q = var4;
   }

   public static String[] names() {
      String[] var2 = new String[x.size() + 1];

      for (int var3 = 0; var3 < x.size(); var3++) {
         var2[var3] = x.get(var3).y;
      }

      int var10001 = x.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static CyberspaceCustom resolve(String var0, int var1) {
      long var2 = 16769029966150L;
      long var4 = var2 ^ 71118222758621L;
      long var6 = var2 ^ 95926746152611L;
      var0 = n.getOrDefault(var0, var0);
      if (!var0.equals(i.y) && !var0.equals(z.y)) {
         for (CyberspaceCustom var9 : x) {
            if (var9.y.equals(var0)) {
               return var9;
            }
         }

         return j(var4, var1);
      } else {
         if (w != dev.purxiy.ui.theme.ThemeUniforms.generation()) {
            w = dev.purxiy.ui.theme.ThemeUniforms.generation();
            t = X(var6, i);
            a = X(var6, z);
         }

         return var0.equals(i.y) ? t : a;
      }
   }

   private static CyberspaceCustom X(long var0, CyberspaceCustom var2) {
      String var10002 = var2.y;
      int var10003 = 20782;
      long var10004 = 7353283811375940811L ^ var0;
      var10003 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var2.l);
      short var5 = 2578;
      long var10005 = 2511292928920510452L ^ var0;
      var10003 &= 16777215;
      short var6 = 12212;
      var10005 = 5262880505505905232L ^ var0;
      int var7 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var2.M);
      short var10 = 2578;
      long var10006 = 2511292928920510452L ^ var0;
      int var8 = var7 & 16777215;
      short var11 = 12212;
      var10006 = 5262880505505905232L ^ var0;
      int var12 = dev.purxiy.ui.theme.ThemeUniforms.tint(0xFF000000 | var2.Q);
      short var14 = 2578;
      long var10007 = 2511292928920510452L ^ var0;
      return new CyberspaceCustom(var10002, var10003, var8, var12 & 16777215);
   }

   private static CyberspaceCustom j(long var0, int var2) {
      long var3 = var0 ^ 135729362327070L;
      float[] var5 = MixinHelper_R.rgbToHsv(var2);
      int var6 = X(var5[0] - 0.035F, var3, var5[1] * 0.72F, Math.min(1.0F, var5[2] * 1.08F));
      int var7 = X(var5[0] + 0.06F, var3, var5[1] * 0.9F, var5[2]);
      short var10005 = 2578;
      long var10006 = 2511302206473810826L ^ var0;
      return new CyberspaceCustom("Custom", var6, var2 & 16777215, var7);
   }

   private static int X(float var0, long var1, float var3, float var4) {
      int var10000 = MixinHelper_R.hsvToRgb(var0 - (float)Math.floor((double)var0), var3, var4);
      short var10001 = 17973;
      long var10002 = 7672647816215505330L ^ var1;
      return var10000 & 16777215;
   }
   static {
      long var13 = 112149520315475L;
      String[] var11 = new String[9];
      int var9 = 0;
      String var8 = "^©\u0092Ð+\u0006\u008cBkâ÷¢\u0006\u0095W\u001a\u0085Êd\u0006\u0017J\u0018ã\u0099\u0082\u0006*\u0019íL4]\u0006n\u0010\u0015a\fa\u0006íà\u0015s+º";
      int var10 = "^©\u0092Ð+\u0006\u008cBkâ÷¢\u0006\u0095W\u001a\u0085Êd\u0006\u0017J\u0018ã\u0099\u0082\u0006*\u0019íL4]\u0006n\u0010\u0015a\fa\u0006íà\u0015s+º"
         .length();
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
                     case 0 -> 44;
                     case 1 -> 95;
                     case 2 -> 117;
                     case 3 -> 43;
                     case 4 -> 85;
                     case 5 -> 38;
                     default -> 45;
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
                     int var19 = 665732619;
                     var10001 = -665732778;
                     int var46 = (int)var13;
                     g = "Custom";
                     int var20 = 665732620;
                     var10001 = -665747061;
                     int var47 = (int)var13;
                     j = "Accent";
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "\u008eÜ\u001fBBãùæf ?}\u0015S\u0087}";
                     int var3 = "\u008eÜ\u001fBBãùæf ?}\u0015S\u0087}".length();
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
                                    int var22 = 665704530 + 28091;
                                    var33 = -665704530 + -((char)-25248);
                                    int var50 = (int)var13;
                                    var33 = 665704530 + 28088;
                                    int var51 = 665704530 + 21415;
                                    int var67 = (int)var13;
                                    n = Map.of("Lilac", "Accent");
                                    int var52 = 665704530 + 28092;
                                    int var68 = 665704530 + 14696;
                                    int var73 = (int)var13;
                                    i = new CyberspaceCustom("Accent", 13481727, 11306751, 15442687);
                                    int var53 = 665704530 + 28086;
                                    int var69 = -665704530 + -15625;
                                    int var74 = (int)var13;
                                    z = new CyberspaceCustom("Purxiy", 9854207, 12607999, 16740054);
                                    int var54 = 665704530 + 28083;
                                    int var70 = 665704530 + 18123;
                                    int var75 = (int)var13;
                                    C = new CyberspaceCustom("Dream", 16758499, 12890367, 10404095);
                                    x = List.of(i, z, C);
                                    w = Integer.MIN_VALUE;
                                    t = i;
                                    a = z;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var33] = var72;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u0092ò<¬$\\#½NhNÈ`\u0084o\u009b";
                                 var3 = "\u0092ò<¬$\\#½NhNÈ`\u0084o\u009b".length();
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
                  if (var9 >= var11.length) {
                     b = var11;
                     c = new String[9];
                     g = "Custom";
                     j = "Accent";
                     d = new long[4];
                     e = new Integer[4];
                     n = Map.of("Lilac", "Accent");
                     i = new CyberspaceCustom("Accent", 13481727, 11306751, 15442687);
                     z = new CyberspaceCustom("Purxiy", 9854207, 12607999, 16740054);
                     C = new CyberspaceCustom("Dream", 16758499, 12890367, 10404095);
                     x = List.of(i, z, C);
                     w = Integer.MIN_VALUE;
                     t = i;
                     a = z;
                     break label70;
                  }
                  var11[var9++] = var64;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "øöåt&p\u0005¿Y®¶\u008a";
                  var10 = "øöåt&p\u0005¿Y®¶\u008a".length();
                  var7 = 6;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
