package dev.purxiy.features.targethud;

import net.minecraft.class_3414;

public enum TargethudMode {
   E("hover", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.c, 0.55F, 0.05F, 70),
   r("type", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.E, 0.55F, 0.07F, 24),
   a("slider_tick", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.E, 0.5F, 0.0F, 34),
   b("orbit_tick", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.6F, 0.025F, 45),
   c("tab", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.6F, 0.02F, 60),
   k("click", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.6F, 0.03F, 50),
   A("toggle_on", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.6F, 0.0F, 70),
   P("toggle_off", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.6F, 0.0F, 70),
   S("select", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.J, 0.55F, 0.0F, 150),
   o("open", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.J, 0.55F, 0.0F, 300),
   B("close", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.J, 0.55F, 0.0F, 250),
   R("expand", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.J, 0.6F, 0.0F, 110),
   L("collapse", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.J, 0.6F, 0.0F, 110),
   h("key_set", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.6F, 0.0F, 110),
   m("deny", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.55F, 0.0F, 200),
   i("target_lock", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.J, 0.5F, 0.02F, 350),
   Y("target_release", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.J, 0.45F, 0.02F, 350),
   p("target_pop", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.6F, 0.0F, 90),
   N("target_kill", ((17745154515126L) ^ 10672060278490L), TargethudMode.Inner_h.W, 0.6F, 0.0F, 600),
   d;

   public final class_3414 J;
   public final TargethudMode.Inner_h e;
   final float j;
   final float x;
   final long u;
   long I;
   private static final String[] f;
   private static final String[] g;
   private static final long[] l;
   private static final Integer[] n;
   private static final long q = 1000000L;

   private TargethudMode() {
      this("none", 0L, null, 0.0F, 0.0F, 0);
   }

   private TargethudMode(String var3, long var4, TargethudMode.Inner_h var6, float var7, float var8, int var9) {
      this.J = class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("ui." + var3));
      this.e = var6;
      this.j = var7;
      this.x = var8;
      this.u = (long)var9 * q;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 17745154515126L;
      long var17 = var13 ^ 10672060278490L;
      String[] var11 = new String[41];
      int var9 = 0;
      String var8 = "·\u008cÎÏ~¥ÊÔwm\u0006*|ì(âÿ\n®W\u0090\u0004\b)4>ãû\u0006]ßÊæ´²\u0005®\u008b\u001a\u0099p\n\t\u0014q£\u008aÌL®å\u0003\tX6N(Ó¬O\u008e\u0084\tKª(¿\u001bZrT\u0003\u0003ÂOu\u00052äø\u0015Í\u0005Ð\u001e NÂ\u000bZ\u0083ëã¯ê±\u0018\u00adL\u0007\u0006\r\u007fÄöq´\u000b\u008cAÅ\r\u0018\u001d:\u008b\rÇ\u0086\u0003Ä.Ü\u0004É\u001a\u0002\\\u0004ã¹C,\u0005jÏõ`¤\u000e9!w\u0005J\u0018T6ìN:´º5\u0005¶x\u001dã\u0094\nû?C½ËÏx¹%Ä\u0004¥!æ\u001c\u000b)\u0099\u008d¹iî\u0014,ÈÀ9\n\u0094»Ó\u009dd\u001e\u009dÜö£\u0003Øû[\u000e\u008e]\u0085\u008e\u0010m;\u009c!\u001f\u0087\u009a\tô\u000b~dc\u0002°\u009d\u000bF\u000b\u0089E\bpQµÏË/ÌC\u0004®º\u008bì\u000b(¾¡@âº\u001c2\u001c\r5\u0004ü\u0095É\u008e\u0007hê®ä\t*Ç\u0006\u0091b\u009fï\u0088\u0003\u0004\u000e\u0002\u009bÿ\n´\\Â®øi&\u001e\u0088\u0011\u000b±ofÌh!\u0010\bh³.\b\bÎ¾8®Õd\u0018\u000b3ü6¾boQÆF\u0082*\u000b'±°\u0013¶Þïô±ÀÐ";
      int var10 = "·\u008cÎÏ~¥ÊÔwm\u0006*|ì(âÿ\n®W\u0090\u0004\b)4>ãû\u0006]ßÊæ´²\u0005®\u008b\u001a\u0099p\n\t\u0014q£\u008aÌL®å\u0003\tX6N(Ó¬O\u008e\u0084\tKª(¿\u001bZrT\u0003\u0003ÂOu\u00052äø\u0015Í\u0005Ð\u001e NÂ\u000bZ\u0083ëã¯ê±\u0018\u00adL\u0007\u0006\r\u007fÄöq´\u000b\u008cAÅ\r\u0018\u001d:\u008b\rÇ\u0086\u0003Ä.Ü\u0004É\u001a\u0002\\\u0004ã¹C,\u0005jÏõ`¤\u000e9!w\u0005J\u0018T6ìN:´º5\u0005¶x\u001dã\u0094\nû?C½ËÏx¹%Ä\u0004¥!æ\u001c\u000b)\u0099\u008d¹iî\u0014,ÈÀ9\n\u0094»Ó\u009dd\u001e\u009dÜö£\u0003Øû[\u000e\u008e]\u0085\u008e\u0010m;\u009c!\u001f\u0087\u009a\tô\u000b~dc\u0002°\u009d\u000bF\u000b\u0089E\bpQµÏË/ÌC\u0004®º\u008bì\u000b(¾¡@âº\u001c2\u001c\r5\u0004ü\u0095É\u008e\u0007hê®ä\t*Ç\u0006\u0091b\u009fï\u0088\u0003\u0004\u000e\u0002\u009bÿ\n´\\Â®øi&\u001e\u0088\u0011\u000b±ofÌh!\u0010\bh³.\b\bÎ¾8®Õd\u0018\u000b3ü6¾boQÆF\u0082*\u000b'±°\u0013¶Þïô±ÀÐ"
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
                     case 0 -> 116;
                     case 1 -> 26;
                     case 2 -> 86;
                     case 3 -> 72;
                     case 4 -> 55;
                     case 5 -> 78;
                     default -> 109;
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
                     f = var11;
                     g = new String[41];
                     long[] var4 = new long[15];
                     int var1 = 0;
                     String var2 = "ÿÎ\u0005JÇLÖ·\u007f^\u0017[\u0001u\u0015Wgê\u0081I\u001b?ø?\u0016\u000ej¥¡·ò\u001d\\ès\u0089ò_J\"9qÌ¤\u0083g\u0002\u001b²f\u009b¤\u009e\u0082\u008d$¿\u0080ò(\u009fXÆ\bibûiVÙQè´Ø\u0012£{wÆ\u0015¦J]BdèôËÏç\u009a=Okl\u007fÀHØAÈYÔ@";
                     int var3 = "ÿÎ\u0005JÇLÖ·\u007f^\u0017[\u0001u\u0015Wgê\u0081I\u001b?ø?\u0016\u000ej¥¡·ò\u001d\\ès\u0089ò_J\"9qÌ¤\u0083g\u0002\u001b²f\u009b¤\u009e\u0082\u008d$¿\u0080ò(\u009fXÆ\bibûiVÙQè´Ø\u0012£{wÆ\u0015¦J]BdèôËÏç\u009a=Okl\u007fÀHØAÈYÔ@"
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
                                    l = var4;
                                    n = new Integer[15];
                                    long var46 = 17745155384054L ^ var13;
                                    byte var35 = -1;
                                    // q = var46;
                                    int var47 = -1650302370 + -((char)-18597);
                                    int var79 = 1650302370 + (char)-17033;
                                    int var101 = (int)var13;
                                    int var102 = -1650302370 + -((char)-18614);
                                    int var141 = -1650302370 + -((char)-19134);
                                    int var161 = (int)var13;

                                    int var48 = -1650302370 + -((char)-18619);
                                    int var80 = -1650302370 + -((char)-9533);
                                    int var103 = (int)var13;
                                    int var104 = -1650302370 + -((char)-18612);
                                    var141 = -1650302370 + -((char)-11972);
                                    var161 = (int)var13;

                                    int var49 = -1650302370 + -((char)-18611);
                                    int var81 = -1650302370 + -((char)-24505);
                                    int var105 = (int)var13;
                                    int var106 = -1650302370 + -((char)-18623);
                                    var141 = -1650302370 + -((char)-27906);
                                    var161 = (int)var13;

                                    int var50 = -1650302370 + -((char)-18613);
                                    int var82 = 1650302370 + (char)-18968;
                                    int var107 = (int)var13;
                                    int var108 = -1650302370 + -((char)-18601);
                                    var141 = -1650302370 + -28594;
                                    var161 = (int)var13;

                                    int var51 = -1650302370 + -((char)-18603);
                                    int var83 = -1650302370 + -((char)-31231);
                                    int var109 = (int)var13;
                                    int var110 = -1650302370 + -((char)-18625);
                                    var141 = -1650302370 + -27224;
                                    var161 = (int)var13;

                                    int var52 = -1650302370 + -((char)-18607);
                                    int var84 = -1650302370 + -((char)-18112);
                                    int var111 = (int)var13;
                                    int var112 = -1650302370 + -((char)-18608);
                                    var141 = -1650302370 + -((char)-27480);
                                    var161 = (int)var13;

                                    int var53 = -1650302370 + -((char)-18594);
                                    int var85 = 1650302370 + 31982;
                                    int var113 = (int)var13;
                                    int var114 = -1650302370 + -((char)-18595);
                                    var141 = -1650302370 + -((char)-21310);
                                    var161 = (int)var13;

                                    int var54 = -1650302370 + -((char)-18610);
                                    int var86 = -1650302370 + -((char)-21516);
                                    int var115 = (int)var13;
                                    int var116 = -1650302370 + -((char)-18599);
                                    var141 = -1650302370 + -((char)-15647);
                                    var161 = (int)var13;

                                    int var55 = -1650302370 + -((char)-18633);
                                    int var87 = 1650302370 + 32224;
                                    int var117 = (int)var13;
                                    int var118 = -1650302370 + -((char)-18600);
                                    var141 = -1650302370 + -((char)-12428);
                                    var161 = (int)var13;

                                    int var56 = -1650302370 + -((char)-18602);
                                    int var88 = 1650302370 + (char)-27677;
                                    int var119 = (int)var13;
                                    int var120 = -1650302370 + -((char)-18617);
                                    var141 = -1650302370 + -((char)-30667);
                                    var161 = (int)var13;

                                    int var57 = -1650302370 + -((char)-18626);
                                    int var89 = -1650302370 + -25853;
                                    int var121 = (int)var13;
                                    int var122 = -1650302370 + -((char)-18616);
                                    var141 = -1650302370 + -((char)-26172);
                                    var161 = (int)var13;

                                    int var58 = -1650302370 + -((char)-18605);
                                    int var90 = -1650302370 + -((char)-18529);
                                    int var123 = (int)var13;
                                    int var124 = -1650302370 + -((char)-18598);
                                    var141 = 1650302370 + 28648;
                                    var161 = (int)var13;

                                    int var59 = -1650302370 + -((char)-18629);
                                    int var91 = -1650302370 + -((char)-26971);
                                    int var125 = (int)var13;
                                    int var126 = -1650302370 + -((char)-18622);
                                    var141 = -1650302370 + -((char)-17043);
                                    var161 = (int)var13;

                                    int var60 = -1650302370 + -((char)-18618);
                                    int var92 = -1650302370 + -((char)-9505);
                                    int var127 = (int)var13;
                                    int var128 = -1650302370 + -((char)-18641);
                                    var141 = -1650302370 + -((char)-21211);
                                    var161 = (int)var13;

                                    int var61 = -1650302370 + -((char)-18632);
                                    int var93 = 1650302370 + (char)-31694;
                                    int var129 = (int)var13;
                                    int var130 = -1650302370 + -((char)-18621);
                                    var141 = 1650302370 + (char)-23349;
                                    var161 = (int)var13;

                                    int var62 = -1650302370 + -((char)-18627);
                                    int var94 = 1650302370 + (char)-24979;
                                    int var131 = (int)var13;
                                    int var132 = -1650302370 + -((char)-18628);
                                    var141 = -1650302370 + -28437;
                                    var161 = (int)var13;

                                    int var63 = -1650302370 + -((char)-18624);
                                    int var95 = -1650302370 + -25518;
                                    int var133 = (int)var13;
                                    int var134 = -1650302370 + -((char)-18615);
                                    var141 = -1650302370 + -27868;
                                    var161 = (int)var13;

                                    int var64 = -1650302370 + -((char)-18631);
                                    int var96 = 1650302370 + (char)-7877;
                                    int var135 = (int)var13;
                                    int var136 = -1650302370 + -((char)-18596);
                                    var141 = 1650302370 + (char)-28163;
                                    var161 = (int)var13;

                                    int var65 = -1650302370 + -((char)-18604);
                                    int var97 = 1650302370 + 28390;
                                    int var137 = (int)var13;
                                    int var138 = -1650302370 + -((char)-18630);
                                    var141 = -1650302370 + -((char)-31566);
                                    var161 = (int)var13;

                                    int var66 = -1650302370 + -((char)-18606);
                                    int var98 = -1650302370 + -((char)-27979);
                                    int var139 = (int)var13;
                                    int var140 = -1650302370 + -((char)-18620);
                                    var141 = 1650302370 + (char)-29507;
                                    var161 = (int)var13;

                                    break label70;
                                 }
                                 break;
                              default:
                                 var23[var32] = var100;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "6\u0018\u009e2V\u0098Ä\u0004\u008c¡\u0080}\u000bÇMP";
                                 var3 = "6\u0018\u009e2V\u0098Ä\u0004\u008c¡\u0080}\u000bÇMP".length();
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
                  var11[var9++] = var76;
                  if ((var21 += var7) < var10) {
                     var7 = var8.charAt(var21);
                     continue label70;
                  }

                  var8 = "\u008fhM\u0090·\u0007f\u0080k\u008dµ'T";
                  var10 = "\u008fhM\u0090·\u0007f\u0080k\u008dµ'T".length();
                  var7 = 5;
                  var21 = -1;
            }

            var10000 = var8.substring(++var21, var21 + var7);
            var10001 = 0;
         }
      }
   }

   public static enum Inner_h {
      c(),
      E(),
      W(),
      J;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "{@\u0006A5\u0005gF\u0013O4";
         int var5 = "{@\u0006A5\u0005gF\u0013O4".length();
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
                        case 0 -> 51;
                        case 1 -> 15;
                        case 2 -> 80;
                        case 3 -> 4;
                        case 4 -> 103;
                        case 5 -> 30;
                        default -> 124;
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

                     var3 = "g]\u0011J4W(z@\u001eW\buJ\u0015@%_?x";
                     var5 = "g]\u0011J4W(z@\u001eW\buJ\u0015@%_?x".length();
                     var2 = 11;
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
