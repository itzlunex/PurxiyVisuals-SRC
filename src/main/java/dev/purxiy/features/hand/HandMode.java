package dev.purxiy.features.hand;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import net.minecraft.class_3414;

public enum HandMode {
   O("hover", HandMode.Inner_m.v, 0.55F, 0.05F, ((59879867161709L) ^ 87816745483244L), 70),
   G("type", HandMode.Inner_m.C, 0.55F, 0.07F, ((59879867161709L) ^ 87816745483244L), 24),
   m("slider_tick", HandMode.Inner_m.C, 0.5F, 0.0F, ((59879867161709L) ^ 87816745483244L), 34),
   Y("orbit_tick", HandMode.Inner_m.t, 0.6F, 0.025F, ((59879867161709L) ^ 87816745483244L), 45),
   V("tab", HandMode.Inner_m.t, 0.6F, 0.02F, ((59879867161709L) ^ 87816745483244L), 60),
   L("click", HandMode.Inner_m.t, 0.6F, 0.03F, ((59879867161709L) ^ 87816745483244L), 50),
   E("toggle_on", HandMode.Inner_m.t, 0.6F, 0.0F, ((59879867161709L) ^ 87816745483244L), 70),
   F("toggle_off", HandMode.Inner_m.t, 0.6F, 0.0F, ((59879867161709L) ^ 87816745483244L), 70),
   p("select", HandMode.Inner_m.j, 0.55F, 0.0F, ((59879867161709L) ^ 87816745483244L), 150),
   A("open", HandMode.Inner_m.j, 0.55F, 0.0F, ((59879867161709L) ^ 87816745483244L), 300),
   t("close", HandMode.Inner_m.j, 0.55F, 0.0F, ((59879867161709L) ^ 87816745483244L), 250),
   n("expand", HandMode.Inner_m.j, 0.6F, 0.0F, ((59879867161709L) ^ 87816745483244L), 110),
   C("collapse", HandMode.Inner_m.j, 0.6F, 0.0F, ((59879867161709L) ^ 87816745483244L), 110),
   U("key_set", HandMode.Inner_m.t, 0.6F, 0.0F, ((59879867161709L) ^ 87816745483244L), 110),
   f("deny", HandMode.Inner_m.t, 0.55F, 0.0F, ((59879867161709L) ^ 87816745483244L), 200),
   W("target_lock", HandMode.Inner_m.j, 0.5F, 0.02F, ((59879867161709L) ^ 87816745483244L), 350),
   r("target_release", HandMode.Inner_m.j, 0.45F, 0.02F, ((59879867161709L) ^ 87816745483244L), 350),
   P("target_pop", HandMode.Inner_m.t, 0.6F, 0.0F, ((59879867161709L) ^ 87816745483244L), 90),
   R("target_kill", HandMode.Inner_m.t, 0.6F, 0.0F, ((59879867161709L) ^ 87816745483244L), 600),
   J;

   public final class_3414 w;
   public final HandMode.Inner_m i;
   final float b;
   final float d;
   final long s;
   long h;
   private static final String[] a;
   private static final String[] c;
   private static final long[] e;
   private static final Integer[] g;
   private static final long j = 1000000L;

   private HandMode() {
      this("none", HandMode.Inner_m.v, 0.0F, 0.0F, 0L, 0);
   }

   private HandMode(String var3, HandMode.Inner_m var4, float var5, float var6, long var7, int var9) {
      this.w = class_3414.method_47908(RenderBridge.id("ui." + var3));
      this.i = var4;
      this.b = var5;
      this.d = var6;
      this.s = (long)var9 * j;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 59879867161709L;
      long var10001 = var13 ^ 24064622991863L;
      int var15 = (int)((var13 ^ 24064622991863L) >>> 32);
      int var16 = (int)((var13 ^ 24064622991863L) << 32 >>> 48);
      int var17 = (int)(var10001 << 48 >>> 48);
      long var18 = var13 ^ 87816745483244L;
      String[] var11 = new String[41];
      int var9 = 0;
      String var8 = ".°Jü,Y¨\u0084a\u0099\u0005¬É\u0085\u001aB\n¢-·4\u0094 \u0083èf1\u0006\u0089\n\u008b\u0093Yf\u0005s2\r\u0010~\u0004Ñ\u0001Þô\bí1Ý\f\u0003-Á\u009f\u0006Vb¼ )\u0080\u0007¾\u0017«°húû\u000eç\fwo\u008f/øLAÚ@ã\u008fË\u000b©:N\u001bÞ\u008f\u008b(Ò\u0091'\u0003u´X\u0004\u007f;j\u0013\u000b³\u0001ùÊZ\u009ff@¸\u008d>\u000bÁJ³§\u00176ëq)¯\b\u000bt$\u0005jÁ\u008f1AtAb\u0005·å\u0093úe\u000e4í\tWD,¥(ÊR5ö%m\u0007\u0091\u0010JtPBø\n\u0082 Ê!\u0082óUý×\\\u0004rÏÃ\n\u0004Ö\u0083: \t\u0019\u001f½Âh\u008b,öÐ\u000bP´\u0085|ÕI\u0097\u009d\u0080Þø\n>áLÒè\u0098\u0014¸Ö\u001a\b&Ç Ö¨r°p\u0006°\u0007¨69Ö\u000b\u001fQ\u0090o\u000fNÌ¤ë\n\u0092\u0004Q´£a\n\u0005x>.\u0018\u0016\"E\u0019O\u0005q\u0089Osú\u0005\u001aÆ$\u008a_\tÓfàéÇêýÞÊ\u000bMÝÞúÂøQvxTä\u00067^\u0094£(ô\u0004 \u0084\u0095à\n%PC\u009f\u000eñÔâ\u0088t\u0005R\u0095^\u0095=\u0003\u008f'n";
      int var10 = ".°Jü,Y¨\u0084a\u0099\u0005¬É\u0085\u001aB\n¢-·4\u0094 \u0083èf1\u0006\u0089\n\u008b\u0093Yf\u0005s2\r\u0010~\u0004Ñ\u0001Þô\bí1Ý\f\u0003-Á\u009f\u0006Vb¼ )\u0080\u0007¾\u0017«°húû\u000eç\fwo\u008f/øLAÚ@ã\u008fË\u000b©:N\u001bÞ\u008f\u008b(Ò\u0091'\u0003u´X\u0004\u007f;j\u0013\u000b³\u0001ùÊZ\u009ff@¸\u008d>\u000bÁJ³§\u00176ëq)¯\b\u000bt$\u0005jÁ\u008f1AtAb\u0005·å\u0093úe\u000e4í\tWD,¥(ÊR5ö%m\u0007\u0091\u0010JtPBø\n\u0082 Ê!\u0082óUý×\\\u0004rÏÃ\n\u0004Ö\u0083: \t\u0019\u001f½Âh\u008b,öÐ\u000bP´\u0085|ÕI\u0097\u009d\u0080Þø\n>áLÒè\u0098\u0014¸Ö\u001a\b&Ç Ö¨r°p\u0006°\u0007¨69Ö\u000b\u001fQ\u0090o\u000fNÌ¤ë\n\u0092\u0004Q´£a\n\u0005x>.\u0018\u0016\"E\u0019O\u0005q\u0089Osú\u0005\u001aÆ$\u008a_\tÓfàéÇêýÞÊ\u000bMÝÞúÂøQvxTä\u00067^\u0094£(ô\u0004 \u0084\u0095à\n%PC\u009f\u000eñÔâ\u0088t\u0005R\u0095^\u0095=\u0003\u008f'n"
         .length();
      char var7 = '\n';
      int var22 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var22, var22 + var7);
         byte var25 = -1;

         while (true) {
            char[] var40;
            label65: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var12 = 0;
               var40 = var27;
               int var30 = var10003;
               char[] var71;
               int var10004;
               if (var10003 <= 1) {
                  var71 = var27;
                  var10004 = var12;
               } else {
                  var40 = var27;
                  var30 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var71 = var27;
                  var10004 = var12;
               }

               while (true) {
                  var71[var10004] = (char)(var71[var10004] ^ switch (var12 % 7) {
                     case 0 -> 3;
                     case 1 -> 45;
                     case 2 -> 99;
                     case 3 -> 97;
                     case 4 -> 84;
                     case 5 -> 17;
                     default -> 21;
                  });
                  var12++;
                  if (var30 == 0) {
                     var10004 = var30;
                     var71 = var40;
                  } else {
                     if (var30 <= var12) {
                        break;
                     }

                     var71 = var40;
                     var10004 = var12;
                  }
               }
            }

            String var78 = new String(var40).intern();
            switch (var25) {
               case 0:
                  var11[var9++] = var78;
                  if ((var22 += var7) >= var10) {
                     a = var11;
                     c = new String[41];
                     long[] var4 = new long[15];
                     int var1 = 0;
                     String var2 = "Zá½zÍo\u0006Á¿Ä\u0001\u00982©¦Ã3MwpÐ¾¾\u001bX»*ç4\nvÚ*fÍe´×°-?\u0004$Qh\u0006\u0097¶µ¹TßT3ï\u008dMú]cÑ\u00ad£m\u0092õtG\u009f5ï÷\u0018¦Ã\u001c'5:\u0085\u0090`¡eÒü\u0082<\u0012whðíù\u008býFê!Âd]N°";
                     int var3 = "Zá½zÍo\u0006Á¿Ä\u0001\u00982©¦Ã3MwpÐ¾¾\u001bX»*ç4\nvÚ*fÍe´×°-?\u0004$Qh\u0006\u0097¶µ¹TßT3ï\u008dMú]cÑ\u00ad£m\u0092õtG\u009f5ï÷\u0018¦Ã\u001c'5:\u0085\u0090`¡eÒü\u0082<\u0012whðíù\u008býFê!Âd]N°"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var34 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var24 = var4;
                        int var35 = var1++;
                        long var46 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var79 = -1;

                        while (true) {
                           long var102 = var46 ^ var13;
                           switch (var79) {
                              case 0:
                                 var24[var35] = var102;
                                 if (var0 >= var3) {
                                    e = var4;
                                    g = new Integer[15];
                                    long var48 = 59879867375149L ^ var13;
                                    byte var37 = -1;
                                    // j = var48;
                                    int var49 = 566877750 - 1466;
                                    int var81 = -566877750 + -1670;
                                    int var103 = (int)var13;
                                    int var104 = 566877750 - 1502;
                                    int var143 = -566877750 - -23849;
                                    int var163 = (int)var13;

                                    int var50 = 566877750 - 1513;
                                    int var82 = 566877750 - 16309;
                                    int var105 = (int)var13;
                                    int var106 = 566877750 - 1521;
                                    var143 = -566877750 + -5013;
                                    var163 = (int)var13;

                                    int var51 = 566877750 - 1524;
                                    int var83 = -566877750 - -8262;
                                    int var107 = (int)var13;
                                    int var108 = 566877750 - 1470;
                                    var143 = -566877750 - -3798;
                                    var163 = (int)var13;

                                    int var52 = 566877750 - 1465;
                                    int var84 = 566877750 - 19090;
                                    int var109 = (int)var13;
                                    int var110 = 566877750 - 1499;
                                    var143 = -566877750 + -1724;
                                    var163 = (int)var13;

                                    int var53 = 566877750 - 1463;
                                    int var85 = 566877750 - 10981;
                                    int var111 = (int)var13;
                                    int var112 = 566877750 - 1464;
                                    var143 = -566877750 - -5636;
                                    var163 = (int)var13;

                                    int var54 = 566877750 - 1519;
                                    int var86 = 566877750 + 7953;
                                    int var113 = (int)var13;
                                    int var114 = 566877750 - 1517;
                                    var143 = 566877750 - 1185;
                                    var163 = (int)var13;

                                    int var55 = 566877750 - 1469;
                                    int var87 = -566877750 + -5325;
                                    int var115 = (int)var13;
                                    int var116 = 566877750 - 1511;
                                    var143 = -566877750 + -2386;
                                    var163 = (int)var13;

                                    int var56 = 566877750 - 1516;
                                    int var88 = 566877750 + 1712;
                                    int var117 = (int)var13;
                                    int var118 = 566877750 - 1522;
                                    var143 = -566877750 - -8238;
                                    var163 = (int)var13;

                                    int var57 = 566877750 - 1496;
                                    int var89 = 566877750 - 7039;
                                    int var119 = (int)var13;
                                    int var120 = 566877750 - 1467;
                                    var143 = 566877750 - 924;
                                    var163 = (int)var13;

                                    int var58 = 566877750 - 1514;
                                    int var90 = 566877750 - 6944;
                                    int var121 = (int)var13;
                                    int var122 = 566877750 - 1498;
                                    var143 = 566877750 - 9941;
                                    var163 = (int)var13;

                                    int var59 = 566877750 - 1520;
                                    int var91 = -566877750 - -17271;
                                    int var123 = (int)var13;
                                    int var124 = 566877750 - 1497;
                                    var143 = -566877750 - -20374;
                                    var163 = (int)var13;

                                    int var60 = 566877750 - 1523;
                                    int var92 = -566877750 - -20693;
                                    int var125 = (int)var13;
                                    int var126 = 566877750 - 1500;
                                    var143 = -566877750 - -8118;
                                    var163 = (int)var13;

                                    int var61 = 566877750 - 1526;
                                    int var93 = 566877750 - 4410;
                                    int var127 = (int)var13;
                                    int var128 = 566877750 - 1495;
                                    var143 = -566877750 + -6535;
                                    var163 = (int)var13;

                                    int var62 = 566877750 - 1515;
                                    int var94 = -566877750 - -21975;
                                    int var129 = (int)var13;
                                    int var130 = 566877750 - 1509;
                                    var143 = 566877750 + 4819;
                                    var163 = (int)var13;

                                    int var63 = 566877750 - 1468;
                                    int var95 = 566877750 - 11377;
                                    int var131 = (int)var13;
                                    int var132 = 566877750 - 1505;
                                    var143 = -566877750 - -23457;
                                    var163 = (int)var13;

                                    int var64 = 566877750 - 1506;
                                    int var96 = 566877750 - 19912;
                                    int var133 = (int)var13;
                                    int var134 = 566877750 - 1503;
                                    var143 = -566877750 - -1468;
                                    var163 = (int)var13;

                                    int var65 = 566877750 - 1518;
                                    int var97 = 566877750 - 3443;
                                    int var135 = (int)var13;
                                    int var136 = 566877750 - 1510;
                                    var143 = 566877750 - 700;
                                    var163 = (int)var13;

                                    int var66 = 566877750 - 1501;
                                    int var98 = 566877750 + 6838;
                                    int var137 = (int)var13;
                                    int var138 = 566877750 - 1525;
                                    var143 = -566877750 - -21920;
                                    var163 = (int)var13;

                                    int var67 = 566877750 - 1512;
                                    int var99 = -566877750 - -1604;
                                    int var139 = (int)var13;
                                    int var140 = 566877750 - 1504;
                                    var143 = -566877750 + -1236;
                                    var163 = (int)var13;

                                    int var68 = 566877750 - 1507;
                                    int var100 = -566877750 - -23217;
                                    int var141 = (int)var13;
                                    int var142 = 566877750 - 1477;
                                    var143 = -566877750 + -3304;
                                    var163 = (int)var13;

                                    break label70;
                                 }
                                 break;
                              default:
                                 var24[var35] = var102;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "æ¢\u0000µ\u0089\"CpiÕÉ*\rÔ\u009a\u008b";
                                 var3 = "æ¢\u0000µ\u0089\"CpiÕÉ*\rÔ\u009a\u008b".length();
                                 var0 = 0;
                           }

                           int var36 = var0;
                           var0 += 8;
                           var5 = var2.substring(var36, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var24 = var4;
                           var35 = var1++;
                           var46 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var79 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var22);
                  break;
               default:
                  var11[var9++] = var78;
                  if ((var22 += var7) < var10) {
                     var7 = var8.charAt(var22);
                     continue label70;
                  }

                  var8 = "\u009e=H\u000b4äùÄ,PÑó\u009dîÊ";
                  var10 = "\u009e=H\u000b4äùÄ,PÑó\u009dîÊ".length();
                  var7 = 3;
                  var22 = -1;
            }

            var10000 = var8.substring(++var22, var22 + var7);
            var25 = 0;
         }
      }
   }

   public static enum Inner_m {
      v(),
      C(),
      t(),
      j;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "q$@\u0012p\u0007\u0016|\u0005c(F\u001da";
         int var5 = "q$@\u0012p\u0007\u0016|\u0005c(F\u001da".length();
         char var2 = '\b';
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
                  int _vf_len_1 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_1 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 55;
                        case 1 -> 97;
                        case 2 -> 5;
                        case 3 -> 86;
                        case 4 -> 50;
                        case 5 -> 70;
                        default -> 85;
                     });
                     var6++;
                     if (_vf_len_1 == 0) {
                        var10004 = _vf_len_1;
                        var30 = var22;
                     } else {
                        if (_vf_len_1 <= var6) {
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

                     var3 = "c3D\u0018a\u000f\u0001~.K\u0005\u0005\u007f.S\u0013`";
                     var5 = "c3D\u0018a\u000f\u0001~.K\u0005\u0005\u007f.S\u0013`".length();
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
