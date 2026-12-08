package dev.purxiy.features.home;

import net.minecraft.class_3414;

public enum HomeMode {
   L("hover", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.b, 0.55F, 0.05F, 70),
   J("type", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.s, 0.55F, 0.07F, 24),
   q("slider_tick", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.s, 0.5F, 0.0F, 34),
   N("orbit_tick", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.6F, 0.025F, 45),
   h("tab", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.6F, 0.02F, 60),
   a("click", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.6F, 0.03F, 50),
   t("toggle_on", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.6F, 0.0F, 70),
   C("toggle_off", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.6F, 0.0F, 70),
   x("select", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.G, 0.55F, 0.0F, 150),
   X("open", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.G, 0.55F, 0.0F, 300),
   s("close", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.G, 0.55F, 0.0F, 250),
   M("expand", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.G, 0.6F, 0.0F, 110),
   u("collapse", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.G, 0.6F, 0.0F, 110),
   T("key_set", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.6F, 0.0F, 110),
   A("deny", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.55F, 0.0F, 200),
   g("target_lock", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.G, 0.5F, 0.02F, 350),
   y("target_release", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.G, 0.45F, 0.02F, 350),
   v("target_pop", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.6F, 0.0F, 90),
   i("target_kill", ((109065345405040L) ^ 115155696485293L), HomeMode.Inner_y.l, 0.6F, 0.0F, 600),
   W;

   public final class_3414 b;
   public final HomeMode.Inner_y p;
   final float B;
   final float l;
   final long f;
   long O;
   private static final String[] c;
   private static final String[] d;
   private static final long[] j;
   private static final Integer[] k;
   private static final long m = 1000000L;

   private HomeMode() {
      this("none", 0L, null, 0.0F, 0.0F, 0);
   }

   private HomeMode(String var3, long var4, HomeMode.Inner_y var6, float var7, float var8, int var9) {
      this.b = class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("ui." + var3));
      this.p = var6;
      this.B = var7;
      this.l = var8;
      this.f = (long)var9 * m;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 109065345405040L;
      long var17 = var13 ^ 115155696485293L;
      String[] var11 = new String[41];
      int var9 = 0;
      String var8 = "\u0017z\u001b¿\u0004¢\bû\u0004\\\u0088|ü;c\u0005Zcm\bõ\u000b1\u00ad\u0016Ò\u0090¸*¼wJ#\tÓ\u007f§ìd\u000f¸ \u0002\n\u001e½\u001a°×\u0080êU`\n\u0007¦\u0082ï\u0004«\r\u0092\nJ\u0091í\u0085\u0094ó\u0092d\u0000ç\u000b\u009cm«Ó-×àåÿk \u000bLYEã\u0082ûh\r?\u008f-\u0005e\fû\u0084Æ\u000b^ý\u0007wÊiaX\u0018Í\b\u0003À#Ä\u0007±Ó\t\nsì\u008d\u0005åi\u009eM\u008f\u0004íh\u001aû\u000el5Ej\u0086ÎÌ¶\u0087Æº/\u0091G\u000e\u0094/^-á\"\u0004/¾ñ\u0099Íñ\u001f\nA¾ä\u001f¶dîåéö\nn\\\u0010\u0088\u0092\u0083f1Ñ\u0082\u0006\u0093\u0097\u008f\u0006\u0092\u0091\u0004aáêj\u0004wa,~\u0004W\u0089 ä\u0004Î^\u0017\u001a\u0005ÒÚ\tZ\u009c\tç\u0093%u08\u0016B÷\u000bû\u009e·\u001fØ`\u0007}ôm\u0091\u000bÎ9å]à\"]{L¼Ò\nÓ\u008dÚ\u0002v'ÊÞ\u000f´\u0005Åê\u009c-\u0007\u0003z÷\u0097\u0004\u008453T\u000bëÓI\u0019\u007fÅó\u0017l;D\u0006¼¸¦]!j\b^Àì\u0014nk}\u0095\u000bÔ^R\u0007dc\u0090\u001a\u0000iÎ\u0005\u00ade\u0095Ø\"\nbß\u00847¾eËÁmv";
      int var10 = "\u0017z\u001b¿\u0004¢\bû\u0004\\\u0088|ü;c\u0005Zcm\bõ\u000b1\u00ad\u0016Ò\u0090¸*¼wJ#\tÓ\u007f§ìd\u000f¸ \u0002\n\u001e½\u001a°×\u0080êU`\n\u0007¦\u0082ï\u0004«\r\u0092\nJ\u0091í\u0085\u0094ó\u0092d\u0000ç\u000b\u009cm«Ó-×àåÿk \u000bLYEã\u0082ûh\r?\u008f-\u0005e\fû\u0084Æ\u000b^ý\u0007wÊiaX\u0018Í\b\u0003À#Ä\u0007±Ó\t\nsì\u008d\u0005åi\u009eM\u008f\u0004íh\u001aû\u000el5Ej\u0086ÎÌ¶\u0087Æº/\u0091G\u000e\u0094/^-á\"\u0004/¾ñ\u0099Íñ\u001f\nA¾ä\u001f¶dîåéö\nn\\\u0010\u0088\u0092\u0083f1Ñ\u0082\u0006\u0093\u0097\u008f\u0006\u0092\u0091\u0004aáêj\u0004wa,~\u0004W\u0089 ä\u0004Î^\u0017\u001a\u0005ÒÚ\tZ\u009c\tç\u0093%u08\u0016B÷\u000bû\u009e·\u001fØ`\u0007}ôm\u0091\u000bÎ9å]à\"]{L¼Ò\nÓ\u008dÚ\u0002v'ÊÞ\u000f´\u0005Åê\u009c-\u0007\u0003z÷\u0097\u0004\u008453T\u000bëÓI\u0019\u007fÅó\u0017l;D\u0006¼¸¦]!j\b^Àì\u0014nk}\u0095\u000bÔ^R\u0007dc\u0090\u001a\u0000iÎ\u0005\u00ade\u0095Ø\"\nbß\u00847¾eËÁmv"
         .length();
      char var7 = 6;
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
                     case 0 -> 64;
                     case 1 -> 103;
                     case 2 -> 72;
                     case 3 -> 10;
                     case 4 -> 126;
                     case 5 -> 61;
                     default -> 69;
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
                     c = var11;
                     d = new String[41];
                     long[] var4 = new long[15];
                     int var1 = 0;
                     String var2 = "÷Å\u001a:\u0095ï~\u001bà½\"\u0005\trL^zÒ\u00997§\u008b\u00adÜ\u0083\u00ad\u00974-oÔ\u009bDù[1Cî9V¯\bËb(Ù¾¥ÕÖ\u009d¿\u008c\u0089k\"\u0098%\u0002þýBpTW¹\u0010v\u0094à\\¿Dcºóõµè4ÿP\u009a\u00130sþ\u0005¡\u008dýÐbÆ\u0014î¦ßü\u0081ê°+(";
                     int var3 = "÷Å\u001a:\u0095ï~\u001bà½\"\u0005\trL^zÒ\u00997§\u008b\u00adÜ\u0083\u00ad\u00974-oÔ\u009bDù[1Cî9V¯\bËb(Ù¾¥ÕÖ\u009d¿\u008c\u0089k\"\u0098%\u0002þýBpTW¹\u0010v\u0094à\\¿Dcºóõµè4ÿP\u009a\u00130sþ\u0005¡\u008dýÐbÆ\u0014î¦ßü\u0081ê°+("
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
                                    j = var4;
                                    k = new Integer[15];
                                    long var46 = 109065344963120L ^ var13;
                                    byte var35 = -1;
                                    // m = var46;
                                    int var47 = 1054064940 + 28467;
                                    int var79 = 1054064940 + (char)-26313;
                                    int var101 = (int)var13;
                                    int var102 = 1054064940 + 28448;
                                    int var141 = 1054064940 + 26982;
                                    int var161 = (int)var13;

                                    int var48 = 1054064940 + 28449;
                                    int var80 = -1054064940 + -((char)-23584);
                                    int var103 = (int)var13;
                                    int var104 = 1054064940 + 28438;
                                    var141 = 1054064940 + (char)-23901;
                                    var161 = (int)var13;

                                    int var49 = 1054064940 + 28458;
                                    int var81 = -1054064940 + -25405;
                                    int var105 = (int)var13;
                                    int var106 = 1054064940 + 28488;
                                    var141 = -1054064940 + -20164;
                                    var161 = (int)var13;

                                    int var50 = 1054064940 + 28454;
                                    int var82 = 1054064940 + 18205;
                                    int var107 = (int)var13;
                                    int var108 = 1054064940 + 28444;
                                    var141 = 1054064940 + 17244;
                                    var161 = (int)var13;

                                    int var51 = 1054064940 + 28461;
                                    int var83 = -1054064940 + -((char)-20425);
                                    int var109 = (int)var13;
                                    int var110 = 1054064940 + 28446;
                                    var141 = 1054064940 + 27196;
                                    var161 = (int)var13;

                                    int var52 = 1054064940 + 28463;
                                    int var84 = -1054064940 + -((char)-22020);
                                    int var111 = (int)var13;
                                    int var112 = 1054064940 + 28459;
                                    var141 = 1054064940 + (char)-19623;
                                    var161 = (int)var13;

                                    int var53 = 1054064940 + 28451;
                                    int var85 = 1054064940 + 22918;
                                    int var113 = (int)var13;
                                    int var114 = 1054064940 + 28453;
                                    var141 = -1054064940 + -23361;
                                    var161 = (int)var13;

                                    int var54 = 1054064940 + 28452;
                                    int var86 = 1054064940 + (char)-28132;
                                    int var115 = (int)var13;
                                    int var116 = 1054064940 + 28442;
                                    var141 = 1054064940 + 17342;
                                    var161 = (int)var13;

                                    int var55 = 1054064940 + 28486;
                                    int var87 = 1054064940 + (char)-20514;
                                    int var117 = (int)var13;
                                    int var118 = 1054064940 + 28491;
                                    var141 = -1054064940 + -18826;
                                    var161 = (int)var13;

                                    int var56 = 1054064940 + 28489;
                                    int var88 = 1054064940 + 23867;
                                    int var119 = (int)var13;
                                    int var120 = 1054064940 + 28462;
                                    var141 = 1054064940 + (char)-22496;
                                    var161 = (int)var13;

                                    int var57 = 1054064940 + 28447;
                                    int var89 = -1054064940 + -((char)-29057);
                                    int var121 = (int)var13;
                                    int var122 = 1054064940 + 28484;
                                    var141 = 1054064940 + (char)-31655;
                                    var161 = (int)var13;

                                    int var58 = 1054064940 + 28437;
                                    int var90 = 1054064940 + (char)-17024;
                                    int var123 = (int)var13;
                                    int var124 = 1054064940 + 28457;
                                    var141 = -1054064940 + -28536;
                                    var161 = (int)var13;

                                    int var59 = 1054064940 + 28490;
                                    int var91 = -1054064940 + -((char)-17186);
                                    int var125 = (int)var13;
                                    int var126 = 1054064940 + 28456;
                                    var141 = 1054064940 + (char)-30808;
                                    var161 = (int)var13;

                                    int var60 = 1054064940 + 28455;
                                    int var92 = -1054064940 + -22754;
                                    int var127 = (int)var13;
                                    int var128 = 1054064940 + 28460;
                                    var141 = -1054064940 + -((char)-32177);
                                    var161 = (int)var13;

                                    int var61 = 1054064940 + 28439;
                                    int var93 = 1054064940 + 22171;
                                    int var129 = (int)var13;
                                    int var130 = 1054064940 + 28436;
                                    var141 = -1054064940 + -((char)-18999);
                                    var161 = (int)var13;

                                    int var62 = 1054064940 + 28466;
                                    int var94 = -1054064940 + -((char)-21807);
                                    int var131 = (int)var13;
                                    int var132 = 1054064940 + 28450;
                                    var141 = -1054064940 + -18921;
                                    var161 = (int)var13;

                                    int var63 = 1054064940 + 28440;
                                    int var95 = 1054064940 + 18998;
                                    int var133 = (int)var13;
                                    int var134 = 1054064940 + 28441;
                                    var141 = -1054064940 + -25556;
                                    var161 = (int)var13;

                                    int var64 = 1054064940 + 28443;
                                    int var96 = -1054064940 + -20360;
                                    int var135 = (int)var13;
                                    int var136 = 1054064940 + 28487;
                                    var141 = 1054064940 + (char)-30469;
                                    var161 = (int)var13;

                                    int var65 = 1054064940 + 28464;
                                    int var97 = 1054064940 + (char)-29542;
                                    int var137 = (int)var13;
                                    int var138 = 1054064940 + 28485;
                                    var141 = -1054064940 + -26903;
                                    var161 = (int)var13;

                                    int var66 = 1054064940 + 28465;
                                    int var98 = -1054064940 + -23039;
                                    int var139 = (int)var13;
                                    int var140 = 1054064940 + 28445;
                                    var141 = 1054064940 + (char)-31829;
                                    var161 = (int)var13;

                                    break label70;
                                 }
                                 break;
                              default:
                                 var23[var32] = var100;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u009dW£\u0093âw¡}=25\u0018Æs±W";
                                 var3 = "\u009dW£\u0093âw¡}=25\u0018Æs±W".length();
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
                     c = var11;
                     d = new String[41];
                     j = new long[8];
                     k = new Integer[8];
                     break label70;
                  }
                  var11[var9++] = var76;
                  if ((var21 += var7) < var10) {
                     var7 = var8.charAt(var21);
                     continue label70;
                  }

                  var8 = "fþù\u0091Î÷\u0003ù\"\u008a";
                  var10 = "fþù\u0091Î÷\u0003ù\"\u008a".length();
                  var7 = 6;
                  var21 = -1;
            }

            var10000 = var8.substring(++var21, var21 + var7);
            var10001 = 0;
         }
      }
   }

   public static enum Inner_y {
      b(),
      s(),
      l(),
      G;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         try {
         _vf_static: {
         String[] var0 = new String[16];
         int var4 = 0;
         String var3 = "\u0007M6Pru1\u001aP9M\u0005\u0007V4Ur";
         int var5 = "\u0007M6Pru1\u001aP9M\u0005\u0007V4Ur".length();
         char var2 = 11;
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
                        case 0 -> 83;
                        case 1 -> 31;
                        case 2 -> 119;
                        case 3 -> 30;
                        case 4 -> 33;
                        case 5 -> 60;
                        default -> 101;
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
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "\u001bP![s\b\u0015Z2Zc}&\u0018";
                     var5 = "\u001bP![s\b\u0015Z2Zc}&\u0018".length();
                     var2 = 5;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
         } catch (Throwable ignored) {
         }
      }
   }
}
