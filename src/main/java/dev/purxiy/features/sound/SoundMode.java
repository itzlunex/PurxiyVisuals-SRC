package dev.purxiy.features.sound;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import net.minecraft.class_3414;

public enum SoundMode {
   e("hover", SoundMode.y.r, ((100274493848322L) ^ 35395938127898L), 0.55F, 0.05F, 70),
   a("type", SoundMode.y.X, ((100274493848322L) ^ 35395938127898L), 0.55F, 0.07F, 24),
   l("slider_tick", SoundMode.y.X, ((100274493848322L) ^ 35395938127898L), 0.5F, 0.0F, 34),
   O("orbit_tick", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.025F, 45),
   i("tab", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.02F, 60),
   Z("click", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.03F, 50),
   T("toggle_on", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.0F, 70),
   h("toggle_off", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.0F, 70),
   G("select", SoundMode.y.c, ((100274493848322L) ^ 35395938127898L), 0.55F, 0.0F, 150),
   t("open", SoundMode.y.c, ((100274493848322L) ^ 35395938127898L), 0.55F, 0.0F, 300),
   o("close", SoundMode.y.c, ((100274493848322L) ^ 35395938127898L), 0.55F, 0.0F, 250),
   S("expand", SoundMode.y.c, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.0F, 110),
   L("collapse", SoundMode.y.c, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.0F, 110),
   s("key_set", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.0F, 110),
   u("deny", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.55F, 0.0F, 200),
   M("target_lock", SoundMode.y.c, ((100274493848322L) ^ 35395938127898L), 0.5F, 0.02F, 350),
   N("target_release", SoundMode.y.c, ((100274493848322L) ^ 35395938127898L), 0.45F, 0.02F, 350),
   C("target_pop", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.0F, 90),
   K("target_kill", SoundMode.y.b, ((100274493848322L) ^ 35395938127898L), 0.6F, 0.0F, 600),
   k;

   public final class_3414 v;
   public final SoundMode.y F;
   final float w;
   final float x;
   final long U;
   long H;
   public static int n;
   private static String[] b;
   private static String[] c;
   private static long[] d;
   private static Integer[] f;
   private static final long g = 1000000L;

   private SoundMode() {
      this("none", SoundMode.y.b, 0L, 0.0F, 0.0F, 0);
   }

   private SoundMode(String var3, SoundMode.y var4, long var5, float var7, float var8, int var9) {
      this.v = class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("ui." + var3));
      this.F = var4;
      this.w = var7;
      this.x = var8;
      this.U = (long)var9 * g;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 100274493848322L;
      long var17 = var13 ^ 35395938127898L;
      String[] var11 = new String[41];
      int var9 = 0;
      String var8 = "Ç»&)>\u0011ðè«º\u00054r§sÂ\u0005¿ÂÔq`\nô(=ëà¼\u001b&\u009d¨\nsR´\u0010h2\u001e\u0088V²\nÃ\u0086·E¶\u0089íÓ!3\u0004;ÙÇ\u0094\u000b¯\u009fÂÍdù\u0093\u001bÈ¹\u008d\u000e6¾\tBai\u0017Ít®\u009dL×,\tÙ\u0003å>Fóÿ´B\u000bÇ\u0084Ç·ÎÙ\u009b\u008f<!\u0081\u0004¿èS¶\u000bãP·\u009b²VI7\u0093Ïá\u0005¾Ó\u0083\"£\u0006y\u0090\u0019\u0001¸C\u00073\rZ\u008cs\u009a\u008e\u000eÇ\u00963C\"M[MÝº¬Êõø\tµ4lÜs«}»2\u0003\t¤þ\u000bJ«\u0082ä\u0014¹\u009dÍ\u000fx³\u000bñq\u0005\r\u0092ª\u0014ÁÉì;\u0004öR\u0017Â\u0004\u009f\u0013>î\u0005{½?ë0\u0003¼\u0095L\u0006\u0013üP\u0088\u0095v\u0006m-S\fcv\b;NC\u0098ñ\\\u008dø\n\u001e\u0081\b¡E\u0011·ÄJÕ\u000bQxå\u009aür¤·\u000eÛV\u0003®4c\n\u0098]´AÕÍ¹(Ím\u0005süK¦[\u0006öu$\u0003\u0089\u0093\bK;I2´\r!Ö\u00050\b!,Ú\u0007Èì!\u0094\u0018¹ç\u000bé\u0016\u000eøù[\u0004K\u001a·Ó\u0004ßÎ>Ò";
      int var10 = "Ç»&)>\u0011ðè«º\u00054r§sÂ\u0005¿ÂÔq`\nô(=ëà¼\u001b&\u009d¨\nsR´\u0010h2\u001e\u0088V²\nÃ\u0086·E¶\u0089íÓ!3\u0004;ÙÇ\u0094\u000b¯\u009fÂÍdù\u0093\u001bÈ¹\u008d\u000e6¾\tBai\u0017Ít®\u009dL×,\tÙ\u0003å>Fóÿ´B\u000bÇ\u0084Ç·ÎÙ\u009b\u008f<!\u0081\u0004¿èS¶\u000bãP·\u009b²VI7\u0093Ïá\u0005¾Ó\u0083\"£\u0006y\u0090\u0019\u0001¸C\u00073\rZ\u008cs\u009a\u008e\u000eÇ\u00963C\"M[MÝº¬Êõø\tµ4lÜs«}»2\u0003\t¤þ\u000bJ«\u0082ä\u0014¹\u009dÍ\u000fx³\u000bñq\u0005\r\u0092ª\u0014ÁÉì;\u0004öR\u0017Â\u0004\u009f\u0013>î\u0005{½?ë0\u0003¼\u0095L\u0006\u0013üP\u0088\u0095v\u0006m-S\fcv\b;NC\u0098ñ\\\u008dø\n\u001e\u0081\b¡E\u0011·ÄJÕ\u000bQxå\u009aür¤·\u000eÛV\u0003®4c\n\u0098]´AÕÍ¹(Ím\u0005süK¦[\u0006öu$\u0003\u0089\u0093\bK;I2´\r!Ö\u00050\b!,Ú\u0007Èì!\u0094\u0018¹ç\u000bé\u0016\u000eøù[\u0004K\u001a·Ó\u0004ßÎ>Ò"
         .length();
      char var7 = '\n';
      int var21 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var21, var21 + var7);
         int var10001 = -1;

         while (true) {
            char[] var38;
            label65: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var12 = 0;
               var38 = var25;
               int _vf_len_1 = var10003;
               char[] var69;
               int var10004;
               if (var10003 <= 1) {
                  var69 = var25;
                  var10004 = var12;
               } else {
                  var38 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var69 = var25;
                  var10004 = var12;
               }

               while (true) {
                  var69[var10004] = (char)(var69[var10004] ^ switch (var12 % 7) {
                     case 0 -> 74;
                     case 1 -> 39;
                     case 2 -> 10;
                     case 3 -> 95;
                     case 4 -> 92;
                     case 5 -> 49;
                     default -> 2;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var69 = var38;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var69 = var38;
                     var10004 = var12;
                  }
               }
            }

            String var76 = new String(var38).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var76;
                  if ((var21 += var7) >= var10) {
                     b = var11;
                     c = new String[41];
                     long[] var4 = new long[15];
                     int var1 = 0;
                     String var2 = "mþ\u0090\u001a\u009bZ·\u0019Ò\u0007^ÄHïÏ~6\r|\u0082,×¡\u0007À\u0013/¤7¤\u001e¨¶\u0017 ?Fí\u0011\u0082¬Á\u008c\u0003\u001et¾*®ñóy)\u0088\u001dyÀ®\u000frÅ£kU\u0017Þz\\\tæ{è)Xr\u0084HG¡\u0019A\b\u0017\f=n\u0013E:\u0017§·\"\u008c\u009c\u009d\u0089\u0000Y\u0012C\u0013\u0082\u008e";
                     int var3 = "mþ\u0090\u001a\u009bZ·\u0019Ò\u0007^ÄHïÏ~6\r|\u0082,×¡\u0007À\u0013/¤7¤\u001e¨¶\u0017 ?Fí\u0011\u0082¬Á\u008c\u0003\u001et¾*®ñóy)\u0088\u001dyÀ®\u000frÅ£kU\u0017Þz\\\tæ{è)Xr\u0084HG¡\u0019A\b\u0017\f=n\u0013E:\u0017§·\"\u008c\u009c\u009d\u0089\u0000Y\u0012C\u0013\u0082\u008e"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var32 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var23 = var4;
                        var32 = var1++;
                        long var44 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var77 = -1;

                        while (true) {
                           long var100 = var44 ^ var13;
                           switch (var77) {
                              case 0:
                                 var23[var32] = var100;
                                 if (var0 >= var3) {
                                    d = var4;
                                    f = new Integer[15];
                                    long var46 = 100274494159170L ^ var13;
                                    byte var35 = -1;
                                    // g = var46;
                                    int var47 = 107608470 + 20500;
                                    int var79 = -107608470 + -5724;
                                    int var101 = (int)var13;
                                    int var102 = 107608470 + 20506;
                                    int var141 = 107608470 + 18310;
                                    int var161 = (int)var13;

                                    int var48 = 107608470 + 20507;
                                    int var80 = -107608470 + -27894;
                                    int var103 = (int)var13;
                                    int var104 = 107608470 + 20508;
                                    var141 = -107608470 + -21603;
                                    var161 = (int)var13;

                                    int var49 = 107608470 + 20460;
                                    int var81 = 107608470 + 14249;
                                    int var105 = (int)var13;
                                    int var106 = 107608470 + 20490;
                                    var141 = -107608470 + -13691;
                                    var161 = (int)var13;

                                    int var50 = 107608470 + 20514;
                                    int var82 = -107608470 + -20649;
                                    int var107 = (int)var13;
                                    int var108 = 107608470 + 20494;
                                    var141 = -107608470 + -9211;
                                    var161 = (int)var13;

                                    int var51 = 107608470 + 20511;
                                    int var83 = 107608470 + 16004;
                                    int var109 = (int)var13;
                                    int var110 = 107608470 + 20521;
                                    var141 = -107608470 + -15754;
                                    var161 = (int)var13;

                                    int var52 = 107608470 + 20496;
                                    int var84 = -107608470 + -12570;
                                    int var111 = (int)var13;
                                    int var112 = 107608470 + 20465;
                                    var141 = -107608470 + -25194;
                                    var161 = (int)var13;

                                    int var53 = 107608470 + 20512;
                                    int var85 = 107608470 + (char)-31679;
                                    int var113 = (int)var13;
                                    int var114 = 107608470 + 20504;
                                    var141 = -107608470 + -((char)-31916);
                                    var161 = (int)var13;

                                    int var54 = 107608470 + 20493;
                                    int var86 = 107608470 + 8065;
                                    int var115 = (int)var13;
                                    int var116 = 107608470 + 20497;
                                    var141 = -107608470 + -21533;
                                    var161 = (int)var13;

                                    int var55 = 107608470 + 20499;
                                    int var87 = 107608470 + 31593;
                                    int var117 = (int)var13;
                                    int var118 = 107608470 + 20520;
                                    var141 = 107608470 + 18318;
                                    var161 = (int)var13;

                                    int var56 = 107608470 + 20491;
                                    int var88 = -107608470 + -25985;
                                    int var119 = (int)var13;
                                    int var120 = 107608470 + 20502;
                                    var141 = 107608470 + 26593;
                                    var161 = (int)var13;

                                    int var57 = 107608470 + 20462;
                                    int var89 = 107608470 + 22508;
                                    int var121 = (int)var13;
                                    int var122 = 107608470 + 20495;
                                    var141 = -107608470 + -26359;
                                    var161 = (int)var13;

                                    int var58 = 107608470 + 20519;
                                    int var90 = -107608470 + -26870;
                                    int var123 = (int)var13;
                                    int var124 = 107608470 + 20464;
                                    var141 = -107608470 + -27222;
                                    var161 = (int)var13;

                                    int var59 = 107608470 + 20518;
                                    int var91 = 107608470 + 12103;
                                    int var125 = (int)var13;
                                    int var126 = 107608470 + 20463;
                                    var141 = -107608470 + -32513;
                                    var161 = (int)var13;

                                    int var60 = 107608470 + 20461;
                                    int var92 = 107608470 + 14699;
                                    int var127 = (int)var13;
                                    int var128 = 107608470 + 20498;
                                    var141 = 107608470 + (char)-31313;
                                    var161 = (int)var13;

                                    int var61 = 107608470 + 20473;
                                    int var93 = 107608470 + 11000;
                                    int var129 = (int)var13;
                                    int var130 = 107608470 + 20459;
                                    var141 = 107608470 + 28013;
                                    var161 = (int)var13;

                                    int var62 = 107608470 + 20458;
                                    int var94 = 107608470 + 32579;
                                    int var131 = (int)var13;
                                    int var132 = 107608470 + 20510;
                                    var141 = 107608470 + 2284;
                                    var161 = (int)var13;

                                    int var63 = 107608470 + 20505;
                                    int var95 = -107608470 + -9215;
                                    int var133 = (int)var13;
                                    int var134 = 107608470 + 20513;
                                    var141 = -107608470 + -10525;
                                    var161 = (int)var13;

                                    int var64 = 107608470 + 20492;
                                    int var96 = -107608470 + -18980;
                                    int var135 = (int)var13;
                                    int var136 = 107608470 + 20517;
                                    var141 = 107608470 + 31823;
                                    var161 = (int)var13;

                                    int var65 = 107608470 + 20516;
                                    int var97 = -107608470 + -28116;
                                    int var137 = (int)var13;
                                    int var138 = 107608470 + 20501;
                                    var141 = -107608470 + -14965;
                                    var161 = (int)var13;

                                    int var66 = 107608470 + 20509;
                                    int var98 = -107608470 + -32271;
                                    int var139 = (int)var13;
                                    int var140 = 107608470 + 20503;
                                    var141 = -107608470 + -12308;
                                    var161 = (int)var13;

                                    break label70;
                                 }
                                 break;
                              default:
                                 var23[var32] = var100;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u0015O\u0015\\` XÚÛX¢a^|ým";
                                 var3 = "\u0015O\u0015\\` XÚÛX¢a^|ým".length();
                                 var0 = 0;
                           }

                           int var34 = var0;
                           var0 += 8;
                           var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var23 = var4;
                           var32 = var1++;
                           var44 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var77 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var21);
                  break;
               default:
                  if (var9 >= var11.length) {
                     break label70;
                  }
                  var11[var9++] = var76;
                  if ((var21 += var7) < var10) {
                     var7 = var8.charAt(var21);
                     continue label70;
                  }

                  var8 = "\u0097W=\u007fçÎÇ'd!Ú\u0004¿f6Ã";
                  var10 = "\u0097W=\u007fçÎÇ'd!Ú\u0004¿f6Ã".length();
                  var7 = 11;
                  var21 = -1;
            }

            var10000 = var8.substring(++var21, var21 + var7);
            var10001 = 0;
         }
      }
   }

   public static enum y {
      r(),
      X(),
      b(),
      c;

      public static int g;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "H2^\u000bD\bZ>X\u0004U gW";
         int var5 = "H2^\u000bD\bZ>X\u0004U gW".length();
         char var2 = 5;
         int var10 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var10, var10 + var2);
            int var10001 = -1;

            while (true) {
               char[] var22;
               label48: {
                  char[] var13 = var10000.toCharArray();
                  int var10003 = var13.length;
                  int var6 = 0;
                  var22 = var13;
                  int _vf_len_2 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 28;
                        case 1 -> 123;
                        case 2 -> 29;
                        case 3 -> 64;
                        case 4 -> 23;
                        case 5 -> 97;
                        default -> 36;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var30 = var22;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var30 = var22;
                        var10004 = var6;
                     }
                  }
               }

               String var37 = new String(var22).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var37;
                     if ((var10 += var2) >= var5) {




                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     if (var4 >= var0.length) {
                        break _vf_static;
                     }
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "T4K\u0005E\u000bH)\\\u000eD(pU4S\u0013";
                     var5 = "T4K\u0005E\u000bH)\\\u000eD(pU4S\u0013".length();
                     var2 = 5;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }
}
