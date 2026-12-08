package dev.purxiy.features.spotify;

import java.io.StringReader;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

final class SpotifyBegin {
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;

   private SpotifyBegin() {
   }

   static SpotifyHelper_GQ parse(String var0) {
      long var1 = 37125545895071L;
      long var3 = var1 ^ 9152830631433L;
      long var5 = var1 ^ 81944403030411L;
      long var7 = var1 ^ 111283122672294L;
      if (var0.isBlank()) {
         return SpotifyHelper_GQ.f;
      } else {
         try {
            DocumentBuilderFactory var9 = DocumentBuilderFactory.newInstance();
            var9.setNamespaceAware(true);
            int var25 = 151385850 + 14395;
            int var32 = (int)var1;
            var9.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            var25 = -151385850 + -((char)-31140);
            var32 = (int)var1;
            var9.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            var25 = 151385850 + 11582;
            var32 = (int)var1;
            var9.setFeature("http://xml.org/sax/features/external-general-entities", false);
            var25 = 151385850 + 29262;
            var32 = (int)var1;
            var9.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            var25 = -151385850 + -32322;
            var32 = (int)var1;
            var9.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
            var25 = -151385850 + -28564;
            var32 = (int)var1;
            var9.setAttribute("http://javax.xml.XMLConstants/property/accessExternalSchema", "");
            var9.setXIncludeAware(false);
            var9.setExpandEntityReferences(false);
            DocumentBuilder var10 = var9.newDocumentBuilder();
            var10.setErrorHandler(new DefaultHandler() {
               @Override
               public void fatalError(SAXParseException var1) throws SAXParseException {
                  throw var1;
               }
            });
            Document var11 = var10.parse(new InputSource(new StringReader(var0)));
            NodeList var12 = var11.getElementsByTagNameNS("*", "p");
            StringBuilder var13 = new StringBuilder();

            for (int var14 = 0; var14 < var12.getLength(); var14++) {
               Element var15 = (Element)var12.item(var14);
               var25 = -151385850 + -9310;
               var32 = (int)var1;
               long var16 = time(var15.getAttribute("begin"));
               if (var16 >= 0L && !c(var15, var5)) {
                  var13.append(W(var16, var7, '[', ']')).append(W(var16, var7, '<', '>'));
                  T(var15, var3, var13, var16);
                  var13.append('\n');
               }
            }

            return SpotifyISO885917.parse(var13.toString());
         } catch (Exception var18) {
            throw new IllegalArgumentException("Invalid TTML lyrics");
         }
      }
   }

   private static boolean c(Element var0, long var1) {
      int var4 = 0;
      boolean var3 = false;

      int var7;
      while (true) {
         if (var4 < var0.getAttributes().getLength()) {
            Node var5 = var0.getAttributes().item(var4);
            if (!var3) {
               var7 = -571334130 + -((char)-13417);
               var7 = (("role".equals(var5.getLocalName())) ? 1 : 0);
               if (var3) {
                  break;
               }

               if ((var7) != 0) {
                  String var6 = var5.getNodeValue();
                  boolean var8 = var6.equals("x-translation");
                  if (!var3) {
                     if (!var8) {
                        var8 = var6.equals("x-roman");
                        if (var3) {
                           return var8;
                        }

                        if (!var8) {
                           var8 = var6.equals("x-bg");
                           if (var3) {
                              return var8;
                           }

                           if (!var8) {
                              return false;
                           }
                        }
                     }

                     var8 = true;
                  }

                  return var8;
               }

               var4++;
            }

            if (!var3) {
               continue;
            }
         }

         var7 = 0;
         break;
      }

      return var7 != 0;
   }

   private static void T(Node var0, long var1, StringBuilder var3, long var4) {
      long var6 = var1 ^ 0L;
      long var8 = var1 ^ 73478908632962L;
      long var10 = var1 ^ 120280857509039L;
      Node var13 = var0.getFirstChild();
      boolean var12 = false;

      while (var13 != null) {
         Node var21;
         label66: {
            label74: {
               var21 = var13;
               if (!var12) {
                  if (var13 instanceof Element var14) {
                     Element var17 = var14;
                     if (!var12) {
                        if (c(var14, var8) && !var12) {
                           break label74;
                        }

                        var17 = var14;
                     }

                     long var15 = time(var17.getAttribute(a(-103938510 - -970, 103938510 - 22587, (int)var1)));
                     long var29;
                     int var18 = (var29 = var15 - var4) == 0L ? 0 : (var29 < 0L ? -1 : 1);
                     if (!var12) {
                        if (var18 >= 0) {
                           short var10003 = 18237;
                           long var10004 = 8955444894482149292L ^ var1;
                           short var27 = 31200;
                           long var10005 = 4781035821613551986L ^ var1;
                           var3.append(W(var15, var10, '<', '>'));
                        }

                        int var19 = -103938510 - -944;
                        var18 = (("br".equals(var14.getLocalName())) ? 1 : 0);
                     }

                     label57: {
                        if (var18 != 0) {
                           short var22 = 23748;
                           long var24 = 3745349011553825876L ^ var1;
                           var3.append(' ');
                           if (!var12) {
                              break label57;
                           }
                        }

                        T(var14, var6, var3, var4);
                     }

                     if (!var12) {
                        break label74;
                     }
                  }

                  var21 = var13;
               }

               label45: {
                  short var20 = var21.getNodeType();
                  if (!var12) {
                     if (var20 == 3) {
                        break label45;
                     }

                     var21 = var13;
                     if (var12) {
                        break label66;
                     }

                     var20 = var13.getNodeType();
                  }

                  if (var20 != 4) {
                     break label74;
                  }
               }

               String var23 = var13.getNodeValue();
               int var25 = -103938510 - -969;
               int var26 = 103938510 - 14208;
               int var28 = (int)var1;
               var3.append(var23.replaceAll("\\s+", " "));
            }

            var21 = var13.getNextSibling();
         }

         var13 = var21;
         if (var12) {
            break;
         }
      }
   }

   static long time(String var0) {

      try {
         String var3 = var0.strip();
         double var4;
         if (var3.endsWith("ms")) {
            var4 = Double.parseDouble(var3.substring(0, var3.length() - 2)) / 1000.0;
         } else {
            if (var3.endsWith("s")) {
               var3 = var3.substring(0, var3.length() - 1);
            }

            String[] var6 = var3.split(":", -1);
            if (var6.length > 3) {
               return -1L;
            }

            var4 = 0.0;

            for (String var10 : var6) {
               double var11 = Double.parseDouble(var10);
               if (var11 < 0.0) {
                  return -1L;
               }

               var4 = var4 * 60.0 + var11;
            }
         }

         return Double.isFinite(var4) && var4 >= 0.0 && var4 <= 86400.0 ? Math.round(var4 * 1000.0) : -1L;
      } catch (NumberFormatException var13) {
         return -1L;
      }
   }

   private static String W(long var0, long var2, char var4, char var5) {
      return String.format(
         Locale.ROOT,
         "%c%02d:%02d.%03d%c",
         var4,
         var0 / b(18736, 5761558050277211316L ^ var2),
         var0 / b(19582, 2055681065570875896L ^ var2) % b(23710, 7281463763802106137L ^ var2),
         var0 % b(25427, 4908074664077170390L ^ var2),
         var5
      );
   }
   static {
      String[] var19 = new String[17];
      int var17 = 0;
      String var16 = "°[ýÀ\u0098*\u0007Õ|ÇúÑ\u00158«ü\u008cDí¹ÅÈó \u0003hc(µþ°7\f\u0099\fÆ$Á\u0002ø´\f\u0019´¦\u007fyÃâ+\u0001È¤\u0092]V\u009eV\u0081Ãé\u0081\u0005ççIb\u009c\u00991\u0002en\u0012\u000b¯-\u009bªA1º\u008b\frgã\u001d\u0091\u0011ªø7]ÍRb6}¾B\u0090»\u00adELgÅôûª¡$±\u0010kÒ´X¹Ç\u0010ªW\u0016Þ\u0005¬0\u0015\u007f\u001a_\u000f\u0090\u0096F\u0096\u0011\u008a\u001b\u009d\u0081\u0099VOé¾\u0004|{rÑ\u0007\u00ad\u008bXÇæ{X\u0004]¿\u0013A5¯þ\f\u0004ý±ÇÛ¿\u0088H#ð«Rm\t\u0099ÿBzÜ\u0012K\u009bk\\¡¬fÀ\u008f,6òVÞ¤gÍ BóøöÊ\u0084\u0084pAÃ_\u001e\u0003Ô]\u008e\u0005C\u0005ÉQ`\u0013wr\u0010ÝjÿâÄ\u0000\u0000Â.üF\u009d»dy\u00074ÜGb30W~\u001e\u0095\u0007þyÕNC°eTãMM\u0019ÎdC\u008d0\u0013çÍò\u0091AÉ'\u0017%\u0084c\u0083ñ½ê¡Ãï÷ÎykD 7ÚQ¢ñ(\u000f}\u001eäzá3?C>\u0093Á\u009a\",Ép\u009c\u0017\u0015\"VWEß;\u0005\u0010}\u0010x\\ô`\u008d\u0012'`ºõ¿ø\u0086jhÑ_\u001f$ \u0005\u0097\u008cS`3";
      int var18 = "°[ýÀ\u0098*\u0007Õ|ÇúÑ\u00158«ü\u008cDí¹ÅÈó \u0003hc(µþ°7\f\u0099\fÆ$Á\u0002ø´\f\u0019´¦\u007fyÃâ+\u0001È¤\u0092]V\u009eV\u0081Ãé\u0081\u0005ççIb\u009c\u00991\u0002en\u0012\u000b¯-\u009bªA1º\u008b\frgã\u001d\u0091\u0011ªø7]ÍRb6}¾B\u0090»\u00adELgÅôûª¡$±\u0010kÒ´X¹Ç\u0010ªW\u0016Þ\u0005¬0\u0015\u007f\u001a_\u000f\u0090\u0096F\u0096\u0011\u008a\u001b\u009d\u0081\u0099VOé¾\u0004|{rÑ\u0007\u00ad\u008bXÇæ{X\u0004]¿\u0013A5¯þ\f\u0004ý±ÇÛ¿\u0088H#ð«Rm\t\u0099ÿBzÜ\u0012K\u009bk\\¡¬fÀ\u008f,6òVÞ¤gÍ BóøöÊ\u0084\u0084pAÃ_\u001e\u0003Ô]\u008e\u0005C\u0005ÉQ`\u0013wr\u0010ÝjÿâÄ\u0000\u0000Â.üF\u009d»dy\u00074ÜGb30W~\u001e\u0095\u0007þyÕNC°eTãMM\u0019ÎdC\u008d0\u0013çÍò\u0091AÉ'\u0017%\u0084c\u0083ñ½ê¡Ãï÷ÎykD 7ÚQ¢ñ(\u000f}\u001eäzá3?C>\u0093Á\u009a\",Ép\u009c\u0017\u0015\"VWEß;\u0005\u0010}\u0010x\\ô`\u008d\u0012'`ºõ¿ø\u0086jhÑ_\u001f$ \u0005\u0097\u008cS`3"
         .length();
      char var15 = '\r';
      int var23 = -1;

      label80:
      while (true) {
         String var10000 = var16.substring(++var23, var23 + var15);
         int var10001 = -1;

         while (true) {
            char[] var41;
            label75: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var20 = 0;
               var41 = var27;
               int _vf_len_1 = var10003;
               char[] var51;
               int var10004;
               if (var10003 <= 1) {
                  var51 = var27;
                  var10004 = var20;
               } else {
                  var41 = var27;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label75;
                  }

                  var51 = var27;
                  var10004 = var20;
               }

               while (true) {
                  var51[var10004] = (char)(var51[var10004] ^ switch (var20 % 7) {
                     case 0 -> 54;
                     case 1 -> 64;
                     case 2 -> 46;
                     case 3 -> 89;
                     case 4 -> 121;
                     case 5 -> 75;
                     default -> 5;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var51 = var41;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var51 = var41;
                     var10004 = var20;
                  }
               }
            }

            String var58 = new String(var41).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var58;
                  if ((var23 += var15) >= var18) {
                     a = var19;
                     b = new String[17];
                     long var6 = 40885155267382L;
                     long[] var12 = new long[3];
                     int var9 = 0;
                     String var10 = "\u001eùKì¹`ýÔò^\u0097\u0015U×æ0\u001a)\u0001?\u0005WØì";
                     int var11 = "\u001eùKì¹`ýÔò^\u0097\u0015U×æ0\u001a)\u0001?\u0005WØì".length();
                     int var8 = 0;

                     do {
                        int var34 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var34, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var34 = var9++;
                        long var62 = (
                              ((long)var13[0] & 255L) << 56
                                 | ((long)var13[1] & 255L) << 48
                                 | ((long)var13[2] & 255L) << 40
                                 | ((long)var13[3] & 255L) << 32
                                 | ((long)var13[4] & 255L) << 24
                                 | ((long)var13[5] & 255L) << 16
                                 | ((long)var13[6] & 255L) << 8
                                 | (long)var13[7] & 255L
                           )
                           ^ var6;
                        byte var59 = -1;
                        var12[var34] = var62;
                     } while (var8 < var11);

                     c = var12;
                     d = new Integer[3];
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "OõK_ò¾ãÛD\u001c\u009a=\u009aD 1";
                     int var3 = "OõK_ò¾ãÛD\u001c\u009a=\u009aD 1".length();
                     int var0 = 0;

                     label49:
                     while (true) {
                        int var36 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var36, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var25 = var4;
                        var36 = var1++;
                        long var47 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var64 = var47 ^ var6;
                           switch (var60) {
                              case 0:
                                 var25[var36] = var64;
                                 if (var0 >= var3) {
                                    e = var4;
                                    f = new Long[4];
                                    break label80;
                                 }
                                 break;
                              default:
                                 var25[var36] = var64;
                                 if (var0 < var3) {
                                    continue label49;
                                 }

                                 var2 = "\u001c\u0087^Ó\u001d÷\u008f\u001fe\f\u0095lgc\u001c*";
                                 var3 = "\u001c\u0087^Ó\u001d÷\u008f\u001fe\f\u0095lgc\u001c*".length();
                                 var0 = 0;
                           }

                           int var38 = var0;
                           var0 += 8;
                           var5 = var2.substring(var38, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var25 = var4;
                           var36 = var1++;
                           var47 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var19[var17++] = var58;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label80;
                  }

                  var16 = "ÕïC&\u0014õúA\u0014\u0091ÿNüìFfÎ$Ãûõ\u008a\u001bHåÉH*\u0086pUç\u0007Ð-Iø\u0084\u009b\u001bºgbp\u001e\u0007\u001a\u0019{ô(+\u009bÇ\u0091\u0083\u0007\u0098 \u0002_É";
                  var18 = "ÕïC&\u0014õúA\u0014\u0091ÿNüìFfÎ$Ãûõ\u008a\u001bHåÉH*\u0086pUç\u0007Ð-Iø\u0084\u009b\u001bºgbp\u001e\u0007\u001a\u0019{ô(+\u009bÇ\u0091\u0083\u0007\u0098 \u0002_É"
                     .length();
                  var15 = ';';
                  var23 = -1;
            }

            var10000 = var16.substring(++var23, var23 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 17252) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 215;
            case 1 -> 1;
            case 2 -> 72;
            case 3 -> 228;
            case 4 -> 141;
            case 5 -> 237;
            case 6 -> 59;
            case 7 -> 135;
            case 8 -> 74;
            case 9 -> 143;
            case 10 -> 43;
            case 11 -> 5;
            case 12 -> 49;
            case 13 -> 253;
            case 14 -> 193;
            case 15 -> 15;
            case 16 -> 12;
            case 17 -> 175;
            case 18 -> 188;
            case 19 -> 82;
            case 20 -> 11;
            case 21 -> 105;
            case 22 -> 206;
            case 23 -> 58;
            case 24 -> 122;
            case 25 -> 238;
            case 26 -> 78;
            case 27 -> 221;
            case 28 -> 39;
            case 29 -> 94;
            case 30 -> 185;
            case 31 -> 163;
            case 32 -> 62;
            case 33 -> 167;
            case 34 -> 60;
            case 35 -> 205;
            case 36 -> 189;
            case 37 -> 73;
            case 38 -> 170;
            case 39 -> 48;
            case 40 -> 158;
            case 41 -> 151;
            case 42 -> 117;
            case 43 -> 119;
            case 44 -> 127;
            case 45 -> 71;
            case 46 -> 89;
            case 47 -> 67;
            case 48 -> 46;
            case 49 -> 241;
            case 50 -> 232;
            case 51 -> 240;
            case 52 -> 93;
            case 53 -> 186;
            case 54 -> 161;
            case 55 -> 9;
            case 56 -> 200;
            case 57 -> 114;
            case 58 -> 169;
            case 59 -> 45;
            case 60 -> 225;
            case 61 -> 195;
            case 62 -> 14;
            case 63 -> 244;
            case 64 -> 4;
            case 65 -> 227;
            case 66 -> 106;
            case 67 -> 33;
            case 68 -> 113;
            case 69 -> 54;
            case 70 -> 131;
            case 71 -> 81;
            case 72 -> 126;
            case 73 -> 142;
            case 74 -> 99;
            case 75 -> 20;
            case 76 -> 136;
            case 77 -> 111;
            case 78 -> 77;
            case 79 -> 160;
            case 80 -> 64;
            case 81 -> 249;
            case 82 -> 17;
            case 83 -> 229;
            case 84 -> 24;
            case 85 -> 70;
            case 86 -> 211;
            case 87 -> 208;
            case 88 -> 120;
            case 89 -> 152;
            case 90 -> 209;
            case 91 -> 31;
            case 92 -> 172;
            case 93 -> 37;
            case 94 -> 148;
            case 95 -> 85;
            case 96 -> 6;
            case 97 -> 10;
            case 98 -> 83;
            case 99 -> 236;
            case 100 -> 42;
            case 101 -> 149;
            case 102 -> 65;
            case 103 -> 139;
            case 104 -> 44;
            case 105 -> 57;
            case 106 -> 100;
            case 107 -> 212;
            case 108 -> 130;
            case 109 -> 124;
            case 110 -> 30;
            case 111 -> 218;
            case 112 -> 107;
            case 113 -> 8;
            case 114 -> 254;
            case 115 -> 201;
            case 116 -> 233;
            case 117 -> 32;
            case 118 -> 90;
            case 119 -> 159;
            case 120 -> 192;
            case 121 -> 16;
            case 122 -> 76;
            case 123 -> 52;
            case 124 -> 50;
            case 125 -> 27;
            case 126 -> 217;
            case 127 -> 23;
            case 128 -> 252;
            case 129 -> 171;
            case 130 -> 137;
            case 131 -> 13;
            case 132 -> 116;
            case 133 -> 2;
            case 134 -> 87;
            case 135 -> 224;
            case 136 -> 41;
            case 137 -> 247;
            case 138 -> 145;
            case 139 -> 223;
            case 140 -> 203;
            case 141 -> 101;
            case 142 -> 125;
            case 143 -> 29;
            case 144 -> 36;
            case 145 -> 133;
            case 146 -> 68;
            case 147 -> 245;
            case 148 -> 0;
            case 149 -> 226;
            case 150 -> 104;
            case 151 -> 123;
            case 152 -> 80;
            case 153 -> 182;
            case 154 -> 220;
            case 155 -> 177;
            case 156 -> 165;
            case 157 -> 102;
            case 158 -> 75;
            case 159 -> 91;
            case 160 -> 84;
            case 161 -> 66;
            case 162 -> 199;
            case 163 -> 40;
            case 164 -> 88;
            case 165 -> 213;
            case 166 -> 248;
            case 167 -> 92;
            case 168 -> 140;
            case 169 -> 115;
            case 170 -> 194;
            case 171 -> 173;
            case 172 -> 34;
            case 173 -> 103;
            case 174 -> 47;
            case 175 -> 176;
            case 176 -> 112;
            case 177 -> 25;
            case 178 -> 86;
            case 179 -> 109;
            case 180 -> 51;
            case 181 -> 198;
            case 182 -> 108;
            case 183 -> 216;
            case 184 -> 157;
            case 185 -> 191;
            case 186 -> 155;
            case 187 -> 168;
            case 188 -> 231;
            case 189 -> 18;
            case 190 -> 178;
            case 191 -> 164;
            case 192 -> 243;
            case 193 -> 110;
            case 194 -> 132;
            case 195 -> 21;
            case 196 -> 184;
            case 197 -> 79;
            case 198 -> 144;
            case 199 -> 239;
            case 200 -> 250;
            case 201 -> 204;
            case 202 -> 95;
            case 203 -> 235;
            case 204 -> 251;
            case 205 -> 234;
            case 206 -> 3;
            case 207 -> 128;
            case 208 -> 19;
            case 209 -> 121;
            case 210 -> 174;
            case 211 -> 180;
            case 212 -> 153;
            case 213 -> 197;
            case 214 -> 63;
            case 215 -> 22;
            case 216 -> 207;
            case 217 -> 242;
            case 218 -> 222;
            case 219 -> 69;
            case 220 -> 150;
            case 221 -> 162;
            case 222 -> 134;
            case 223 -> 246;
            case 224 -> 61;
            case 225 -> 138;
            case 226 -> 26;
            case 227 -> 98;
            case 228 -> 156;
            case 229 -> 210;
            case 230 -> 154;
            case 231 -> 55;
            case 232 -> 118;
            case 233 -> 129;
            case 234 -> 179;
            case 235 -> 28;
            case 236 -> 38;
            case 237 -> 219;
            case 238 -> 202;
            case 239 -> 190;
            case 240 -> 53;
            case 241 -> 147;
            case 242 -> 96;
            case 243 -> 196;
            case 244 -> 183;
            case 245 -> 7;
            case 246 -> 187;
            case 247 -> 97;
            case 248 -> 56;
            case 249 -> 214;
            case 250 -> 255;
            case 251 -> 230;
            case 252 -> 35;
            case 253 -> 181;
            case 254 -> 146;
            default -> 166;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8710;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 17341) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }
}
