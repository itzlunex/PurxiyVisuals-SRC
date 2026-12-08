package dev.purxiy.features.fakepay;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import net.minecraft.class_1109;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_5250;
import net.minecraft.class_746;

public final class FakePayModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   private static final int b;
   private static final int T;
   public final StringSetting I;
   public final ModeSetting W;
   public final StringSetting L;
   public final ColorSetting Q;
   public final BooleanSetting l;
   public final BooleanSetting K;
   public final BooleanSetting k;
   public static boolean B;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;

   public FakePayModule() {
      super("fake_pay", "FakePay", "A /pay only you see, with the server's message and sounds. For clips", "banknote");
      this.I = this.add(new StringSetting("command", "Command", "The pay command to answer, without the slash", "pay", 32));
      this.section("Message");
      String[] var65 = new String[3];
      var65[0] = "Both";
      var65[1] = "Action bar";
      var65[2] = "Chat";
      this.W = this.mode("feedback", "Show in", "Where the message appears", "Both", var65);
      this.L = this.add(new StringSetting("currency", "Currency", "The symbol before the amount", "$", 4));
      this.Q = this.color("currency_color", "Currency colour", null, -16740609, false);
      this.l = this.bool("sounds", "Sounds", "A level-up when it works, a villager's no when it does not", true);
      this.section("Rules");
      this.K = this.bool("check_balance", "Check balance", "With FakeStats on, refuse payments larger than the fake balance", true);
      this.k = this.bool("self_guard", "No paying yourself", "Refuse paying your own name, like the real command", true);
   }

   private String p(long var1) {
      String var4 = this.I.get().strip();
      byte var3 = 0;
      String var10000 = var4;
      int var10001 = var3;
      if (var1 > 0L) {
         if (var3 == 0) {
            if (var4.startsWith("/")) {
               var4 = var4.substring(1);
            }

            var10000 = var4;
         }

         var10001 = a(4297, 1927682764598138644L ^ var1);
      }

      int var5 = var10000.indexOf(var10001);
      return var5 < 0 ? var4 : var4.substring(0, var5);
   }

   private boolean R(long var1, String var3) {
      long var4 = var1 ^ 131742301043190L;
      long var6 = var1 ^ 125066538191342L;
      long var8 = var1 ^ 111683396936151L;
      long var10 = var1 ^ 114290875186891L;
      String var13 = this.p(var8);
      byte var12 = 0;
      int var10000 = ((this.enabled()) ? 1 : 0);
      if (var12 == 0) {
         if ((var10000) != 0) {
            var10000 = ((var13.isEmpty()) ? 1 : 0);
            if (var12 != 0) {
               return ((var10000) != 0);
            }

            if ((var10000 == 0)) {
               var10000 = ((dev.purxiy.loader.fabric.bridge.MixinListener_S.name(var3).equalsIgnoreCase(var13)) ? 1 : 0);
               if (var12 != 0) {
                  return ((var10000) != 0);
               }

               if ((var10000) != 0) {
                  class_310 var14 = class_310.method_1551();
                  class_746 var15 = var14.field_1724;
                  if (var15 == null) {
                     return false;
                  }

                  String[] var16 = var3.strip().split(a(1482663840 - (char)-14834, 1482663840 - (char)-2375, (int)var1));
                  String[] var23 = var16;
                  byte var10001 = var12;
                  if (var1 >= 0L) {
                     if (var12 == 0) {
                        var10000 = var16.length;
                        if (var1 <= 1L) {
                           return var10000 != 0;
                        }

                        if (var10000 < 3) {
                           this.M(
                              var6,
                              var14,
                              class_2561.method_43470(
                                 a(1482663840 - (char)-14870, 1482663840 - (char)-3740, (int)var1)
                                    + var16[0]
                                    + a(1482663840 - (char)-14844, 1482532770 + (char)-2306, (int)var1)
                              )
                           );
                           return true;
                        }

                        var23 = var16;
                     }

                     var10001 = 1;
                  }

                  String var17 = var23[var10001];
                  int var25 = var12;
                  double var18 = dev.purxiy.features.fakepay.FakepayHelper_E.parse(var16[2]);
                  if (var1 > 0L) {
                     if (var12 == 0) {
                        label162: {
                           double var26 = var18;
                           if (var1 > 1L) {
                              if (!Double.isFinite(var18)) {
                                 break label162;
                              }

                              var26 = var18;
                           }

                           double var31;
                           var25 = (var31 = var26 - 0.0) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                           var10001 = var12;
                           if (var1 > 1L) {
                              if (var12 == 0) {
                                 if (var25 <= 0) {
                                    break label162;
                                 }

                                 var25 = ((this.k.enabled()) ? 1 : 0);
                              }

                              var10001 = var12;
                           }

                           label96:
                           if (var10001 == 0) {
                              if (var25 != 0) {
                                 var25 = ((var17.equalsIgnoreCase(var15.method_7334().name())) ? 1 : 0);
                                 if (var12 != 0) {
                                    break label96;
                                 }

                                 if (var25 != 0) {
                                    this.M(var6, var14, class_2561.method_43470(a(1482663840 - (char)-14820, 1482663840 - (char)-1297, (int)var1)));
                                    return true;
                                 }
                              }

                              var25 = ((dev.purxiy.loader.fabric.bridge.MixinListener_S.paysFromBalance()) ? 1 : 0);
                           }

                           int var20 = var25;
                           var25 = var20;
                           label89:
                           if (var12 == 0) {
                              if (var20 != 0) {
                                 var25 = ((this.K.enabled()) ? 1 : 0);
                                 if (var12 != 0) {
                                    break label89;
                                 }

                                 if (var25 != 0) {
                                    double var32;
                                    var25 = (var32 = dev.purxiy.loader.fabric.bridge.MixinListener_S.balance() - var18) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
                                    if (var12 != 0) {
                                       break label89;
                                    }

                                    if (var25 < 0) {
                                       this.M(var6, var14, class_2561.method_43470(a(1482663840 - (char)-14838, -1482663840 - -((char)-9718), (int)var1)));
                                       return true;
                                    }
                                 }
                              }

                              var25 = var20;
                           }

                           if (var25 != 0) {
                              dev.purxiy.loader.fabric.bridge.MixinListener_S.pay(var18);
                           }

                           class_5250 var21;
                           label77: {
                              label150: {
                                 var21 = class_2561.method_43470(a(1482663840 - (char)-14819, 1482663840 - (char)-6583, (int)var1) + var17)
                                    .method_54663(a(15190, 6695188428717972825L ^ var1));
                                 byte var29 = var12;
                                 String var22 = this.L.get().strip();
                                 if (var1 >= 1L) {
                                    if (var12 == 0) {
                                       if (var22.isEmpty()) {
                                          break label150;
                                       }

                                       var21.method_10852(
                                             class_2561.method_43470(" " + var22).method_54663(this.Q.get() & a(32042, 4722117382579329828L ^ var1))
                                          )
                                          .method_10852(
                                             class_2561.method_43470(dev.purxiy.features.fakepay.FakepayHelper_E.shortForm(var18))
                                                .method_54663(a(32042, 4722117382579329828L ^ var1))
                                          );
                                    }

                                    var29 = var12;
                                 }

                                 if (var1 < 0L) {
                                    return var29 != 0;
                                 }

                                 if (var29 == 0) {
                                    break label77;
                                 }
                              }

                              var21.method_10852(
                                 class_2561.method_43470(" " + dev.purxiy.features.fakepay.FakepayHelper_E.shortForm(var18))
                                    .method_54663(a(32042, 4722117382579329828L ^ var1))
                              );
                           }

                           this.L(var15, var21, var10);
                           this.o(var4, var14, class_3417.field_14709);
                           return true;
                        }

                        this.M(var6, var14, class_2561.method_43470(a(1482663840 - (char)-14827, -1482663840 - -((char)-1143), (int)var1) + var16[2]));
                     }

                     var25 = 1;
                  }

                  return var25 != 0;
               }
            }
         }

         var10000 = 0;
      }

      return var10000 != 0;
   }

   private void M(long var1, class_310 var3, class_5250 var4) {
      long var5 = var1 ^ 7073670311960L;
      long var7 = var1 ^ 24520934111013L;
      if (var3.field_1724 != null) {
         this.L(var3.field_1724, var4.method_54663(a(10935, 2107076676189078864L ^ var1)), var7);
      }

      this.o(var5, var3, class_3417.field_15008);
   }

   private void L(class_746 var1, class_2561 var2, long var3) {
      boolean var5 = false;
      if (!this.W.is(a(861654180 - (char)-4775, 861654180 - (char)-5367, (int)var3))) {
         var1.method_7353(var2, true);
      }

      if (!this.W.is(a(861654180 - (char)-4786, -861654180 - -((char)-11661), (int)var3))) {
         var1.method_7353(var2, false);
      }
   }

   private void o(long var1, class_310 var3, class_3414 var4) {
      if (this.l.enabled()) {
         var3.method_1483().method_4873(class_1109.method_4757(var4, 1.0F, 1.0F));
      }
   }

   @Override
   protected void attach(ModuleContext var1) {
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_S.command(s -> this.R(2713777695835097769L, s)));
   }
   static {
      String[] var13 = new String[40];
      int var11 = 0;
      String var10 = "dX\u0014ýñZw&Ðôb\u0087\u0081\u009fG%\u009eGsï£wMÝ'¹\u0017_)ÚA¸\u009fJ\u008e×Kk(Å¦/:íã7\u000f¬\u008fè\u0006X)»+ìá/ßêhC\u008bcMÔ\u009au?(\u0005\u0012.@\u0004i1q\u00ad15J¼Ç\u0091l>Öþ¿Ñ?=ûB$)×q\u0017\"\u0087v\u000eëð0\u0096\u0087É=%\u009fáZ\u0089~Y\u0004\u001añ¤'^æ4í\u001a3\u0014ª`\u001c\u001a\u0086\u009aÐ4³$\u0087'ÍÔ$k\u0088¡É =\u001a ÔëæèÐ\"\"\u0088\u000e¶\u0019u(/µk8IìP&\u0005s\u0006ëÂï\u0016\u009að\nO\u009bF~®à0¢Û£\u0003ÙK\u0019\u0004R\\êÃ\u0012×wp\u009bÉ\t5Q%èÃ\u0080L\u0016hZ|t\nYÖè\u001eP\u000b\u008cô \u001c\u0005±Z\u009cWÙ\bQ£\u0089\u007f°_\u0098e\bã'ûïþMQ'\u0007Z5÷ë\u00871ý\b7úùÕ¾á&o\bÝµª¹&\\\u00adù\u0017NË\u0010yb\u0088\t/\u0082Øx\u0086ê\u0099&\f9ÓWÁ¿ÃC\u0007[}óâ\u0007\u0010í\u0003\f[X,\u008eo´\n÷æÝåú)\u009f\u0012°Èkî/4ç\u0087\u0092\u009aòõ\u0017\u0083\u001c\u008a\u009aÈ¡.üÑ@à0]áÉ\u0096a\u0014}\u0004%\u00030Ó\u0019/tã;\b\u0099\u0098+øþ\u0019FrVfÄ:\u00917\u0084ÿß\u0094\u009e\u000e\u000fBçÏ÷xN\u0081Gk\u0003\u0084Û\u009fËW\tT\u008cS\u0091\u0019\u0095\u0010Ï\u0012\u0007\u000fäi,W\u0097\u0084\n½\u0080tÔÃRþßîy\r\r(1¡\\ùË.O7Ä\u0010¼\u00045Q2\u0099\u001cR\u0012/¥\u0087\u000b¤\u0001O¼éÌ\u009eõ!\u0012\u001düÆ1c7°q\u0096CÜã2'/Dû\u0089#(\u00894è\u0000ýÁ\u0018\u009e<.Õæ\u000b«Ù¸(ð\u0013Ôª'äw´\u0017R{R\u0084Ñ\u0089£\u008eõèH\u0088É&zN2:TüQ|eÁ\\\u0088k747(>ZZ_¹WX\u0085´-\u0007-\u0005\u008f\u0080\u009e)Ù¯c\u0091`\u009f\u0096b\u0093çÛ[ÚSyÃ\u001eP·:\u001cÒ¬s\u009e9Ì\u0084\u0010Jk\u0081\r<g&Ü9\f§ìú\u0016\u0092l\bs\u0098ð\u0097\u000by\u0092\u009c\r\u0001Þ\u0094\u007fè]]*\u009d·\u009e\u0000÷\b\u0001!`üüÌR\u009f\u0006\u0002yöa¹\u001e\u0007ô8¥\u008d:û@\u0012îÚ¤\u000b\t\u0084!üsÂ>Ë\u0006\u00ad<\u0098(\u001e";
      int var12 = "dX\u0014ýñZw&Ðôb\u0087\u0081\u009fG%\u009eGsï£wMÝ'¹\u0017_)ÚA¸\u009fJ\u008e×Kk(Å¦/:íã7\u000f¬\u008fè\u0006X)»+ìá/ßêhC\u008bcMÔ\u009au?(\u0005\u0012.@\u0004i1q\u00ad15J¼Ç\u0091l>Öþ¿Ñ?=ûB$)×q\u0017\"\u0087v\u000eëð0\u0096\u0087É=%\u009fáZ\u0089~Y\u0004\u001añ¤'^æ4í\u001a3\u0014ª`\u001c\u001a\u0086\u009aÐ4³$\u0087'ÍÔ$k\u0088¡É =\u001a ÔëæèÐ\"\"\u0088\u000e¶\u0019u(/µk8IìP&\u0005s\u0006ëÂï\u0016\u009að\nO\u009bF~®à0¢Û£\u0003ÙK\u0019\u0004R\\êÃ\u0012×wp\u009bÉ\t5Q%èÃ\u0080L\u0016hZ|t\nYÖè\u001eP\u000b\u008cô \u001c\u0005±Z\u009cWÙ\bQ£\u0089\u007f°_\u0098e\bã'ûïþMQ'\u0007Z5÷ë\u00871ý\b7úùÕ¾á&o\bÝµª¹&\\\u00adù\u0017NË\u0010yb\u0088\t/\u0082Øx\u0086ê\u0099&\f9ÓWÁ¿ÃC\u0007[}óâ\u0007\u0010í\u0003\f[X,\u008eo´\n÷æÝåú)\u009f\u0012°Èkî/4ç\u0087\u0092\u009aòõ\u0017\u0083\u001c\u008a\u009aÈ¡.üÑ@à0]áÉ\u0096a\u0014}\u0004%\u00030Ó\u0019/tã;\b\u0099\u0098+øþ\u0019FrVfÄ:\u00917\u0084ÿß\u0094\u009e\u000e\u000fBçÏ÷xN\u0081Gk\u0003\u0084Û\u009fËW\tT\u008cS\u0091\u0019\u0095\u0010Ï\u0012\u0007\u000fäi,W\u0097\u0084\n½\u0080tÔÃRþßîy\r\r(1¡\\ùË.O7Ä\u0010¼\u00045Q2\u0099\u001cR\u0012/¥\u0087\u000b¤\u0001O¼éÌ\u009eõ!\u0012\u001düÆ1c7°q\u0096CÜã2'/Dû\u0089#(\u00894è\u0000ýÁ\u0018\u009e<.Õæ\u000b«Ù¸(ð\u0013Ôª'äw´\u0017R{R\u0084Ñ\u0089£\u008eõèH\u0088É&zN2:TüQ|eÁ\\\u0088k747(>ZZ_¹WX\u0085´-\u0007-\u0005\u008f\u0080\u009e)Ù¯c\u0091`\u009f\u0096b\u0093çÛ[ÚSyÃ\u001eP·:\u001cÒ¬s\u009e9Ì\u0084\u0010Jk\u0081\r<g&Ü9\f§ìú\u0016\u0092l\bs\u0098ð\u0097\u000by\u0092\u009c\r\u0001Þ\u0094\u007fè]]*\u009d·\u009e\u0000÷\b\u0001!`üüÌR\u009f\u0006\u0002yöa¹\u001e\u0007ô8¥\u008d:û@\u0012îÚ¤\u000b\t\u0084!üsÂ>Ë\u0006\u00ad<\u0098(\u001e"
         .length();
      char var9 = 'D';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var37;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var14 = 0;
               var37 = var23;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var23;
                  var10004 = var14;
               } else {
                  var37 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var47 = var23;
                  var10004 = var14;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var14 % 7) {
                     case 0 -> 28;
                     case 1 -> 61;
                     case 2 -> 93;
                     case 3 -> 5;
                     case 4 -> 115;
                     case 5 -> 66;
                     default -> 74;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var37;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var47 = var37;
                     var10004 = var14;
                  }
               }
            }

            String var54 = new String(var37).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var54;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     c = new String[40];
                     long var0 = 67743236240646L;
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "WÓ\u009b\u0099V×\u0092Ø?i\u009f\"\u0092\u0099IL\u0018êËêø\u0081¦D9\u008f¸îZ¯\u009eÖ";
                     int var5 = "WÓ\u009b\u0099V×\u0092Ø?i\u009f\"\u0092\u0099IL\u0018êËêø\u0081¦D9\u008f¸îZ¯\u009eÖ".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var30 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var30 = var3++;
                        long var43 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var58 = var43 ^ var0;
                           switch (var55) {
                              case 0:
                                 var19[var30] = var58;
                                 if (var2 >= var5) {
                                    d = var6;
                                    e = new Integer[6];
                                    short var20 = 4644;
                                    T = 16733525;
                                    short var21 = 13443;
                                    b = 16777215;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var58;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "bÿ@\u001e*Ü\u009d\tãÇbj\u008c\u0080[t";
                                 var5 = "bÿ@\u001e*Ü\u009d\tãÇbj\u008c\u0080[t".length();
                                 var2 = 0;
                           }

                           int var32 = var2;
                           var2 += 8;
                           var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var30 = var3++;
                           var43 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var54;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "\u008et\u0098\u0096·Jú\u0004¡\\\u0094Ã";
                  var12 = "\u008et\u0098\u0096·Jú\u0004¡\\\u0094Ã".length();
                  var9 = 7;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -5315) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 52;
            case 1 -> 138;
            case 2 -> 255;
            case 3 -> 117;
            case 4 -> 214;
            case 5 -> 118;
            case 6 -> 100;
            case 7 -> 189;
            case 8 -> 144;
            case 9 -> 80;
            case 10 -> 99;
            case 11 -> 107;
            case 12 -> 5;
            case 13 -> 209;
            case 14 -> 79;
            case 15 -> 64;
            case 16 -> 67;
            case 17 -> 240;
            case 18 -> 165;
            case 19 -> 199;
            case 20 -> 146;
            case 21 -> 61;
            case 22 -> 178;
            case 23 -> 60;
            case 24 -> 32;
            case 25 -> 125;
            case 26 -> 196;
            case 27 -> 3;
            case 28 -> 120;
            case 29 -> 77;
            case 30 -> 44;
            case 31 -> 68;
            case 32 -> 122;
            case 33 -> 89;
            case 34 -> 242;
            case 35 -> 161;
            case 36 -> 217;
            case 37 -> 220;
            case 38 -> 211;
            case 39 -> 69;
            case 40 -> 65;
            case 41 -> 252;
            case 42 -> 27;
            case 43 -> 238;
            case 44 -> 24;
            case 45 -> 123;
            case 46 -> 149;
            case 47 -> 145;
            case 48 -> 9;
            case 49 -> 231;
            case 50 -> 168;
            case 51 -> 225;
            case 52 -> 92;
            case 53 -> 81;
            case 54 -> 90;
            case 55 -> 191;
            case 56 -> 23;
            case 57 -> 127;
            case 58 -> 54;
            case 59 -> 128;
            case 60 -> 42;
            case 61 -> 251;
            case 62 -> 4;
            case 63 -> 96;
            case 64 -> 34;
            case 65 -> 20;
            case 66 -> 140;
            case 67 -> 36;
            case 68 -> 11;
            case 69 -> 169;
            case 70 -> 22;
            case 71 -> 94;
            case 72 -> 237;
            case 73 -> 184;
            case 74 -> 159;
            case 75 -> 226;
            case 76 -> 175;
            case 77 -> 183;
            case 78 -> 124;
            case 79 -> 158;
            case 80 -> 43;
            case 81 -> 70;
            case 82 -> 13;
            case 83 -> 84;
            case 84 -> 85;
            case 85 -> 229;
            case 86 -> 33;
            case 87 -> 2;
            case 88 -> 222;
            case 89 -> 254;
            case 90 -> 37;
            case 91 -> 105;
            case 92 -> 91;
            case 93 -> 12;
            case 94 -> 49;
            case 95 -> 166;
            case 96 -> 236;
            case 97 -> 88;
            case 98 -> 21;
            case 99 -> 58;
            case 100 -> 160;
            case 101 -> 202;
            case 102 -> 109;
            case 103 -> 162;
            case 104 -> 87;
            case 105 -> 201;
            case 106 -> 26;
            case 107 -> 38;
            case 108 -> 126;
            case 109 -> 113;
            case 110 -> 72;
            case 111 -> 157;
            case 112 -> 133;
            case 113 -> 186;
            case 114 -> 142;
            case 115 -> 51;
            case 116 -> 74;
            case 117 -> 71;
            case 118 -> 95;
            case 119 -> 153;
            case 120 -> 15;
            case 121 -> 31;
            case 122 -> 53;
            case 123 -> 35;
            case 124 -> 19;
            case 125 -> 174;
            case 126 -> 0;
            case 127 -> 137;
            case 128 -> 75;
            case 129 -> 197;
            case 130 -> 232;
            case 131 -> 187;
            case 132 -> 193;
            case 133 -> 116;
            case 134 -> 1;
            case 135 -> 103;
            case 136 -> 164;
            case 137 -> 216;
            case 138 -> 62;
            case 139 -> 171;
            case 140 -> 228;
            case 141 -> 63;
            case 142 -> 218;
            case 143 -> 45;
            case 144 -> 170;
            case 145 -> 163;
            case 146 -> 29;
            case 147 -> 244;
            case 148 -> 200;
            case 149 -> 86;
            case 150 -> 241;
            case 151 -> 246;
            case 152 -> 82;
            case 153 -> 243;
            case 154 -> 83;
            case 155 -> 245;
            case 156 -> 101;
            case 157 -> 131;
            case 158 -> 249;
            case 159 -> 148;
            case 160 -> 195;
            case 161 -> 235;
            case 162 -> 134;
            case 163 -> 47;
            case 164 -> 28;
            case 165 -> 215;
            case 166 -> 14;
            case 167 -> 130;
            case 168 -> 248;
            case 169 -> 194;
            case 170 -> 152;
            case 171 -> 143;
            case 172 -> 219;
            case 173 -> 136;
            case 174 -> 39;
            case 175 -> 230;
            case 176 -> 18;
            case 177 -> 207;
            case 178 -> 141;
            case 179 -> 147;
            case 180 -> 55;
            case 181 -> 198;
            case 182 -> 121;
            case 183 -> 73;
            case 184 -> 221;
            case 185 -> 204;
            case 186 -> 233;
            case 187 -> 59;
            case 188 -> 102;
            case 189 -> 78;
            case 190 -> 108;
            case 191 -> 112;
            case 192 -> 150;
            case 193 -> 192;
            case 194 -> 206;
            case 195 -> 76;
            case 196 -> 119;
            case 197 -> 181;
            case 198 -> 224;
            case 199 -> 182;
            case 200 -> 46;
            case 201 -> 250;
            case 202 -> 98;
            case 203 -> 30;
            case 204 -> 129;
            case 205 -> 139;
            case 206 -> 212;
            case 207 -> 180;
            case 208 -> 6;
            case 209 -> 56;
            case 210 -> 213;
            case 211 -> 66;
            case 212 -> 135;
            case 213 -> 132;
            case 214 -> 155;
            case 215 -> 208;
            case 216 -> 176;
            case 217 -> 111;
            case 218 -> 114;
            case 219 -> 97;
            case 220 -> 253;
            case 221 -> 8;
            case 222 -> 188;
            case 223 -> 151;
            case 224 -> 104;
            case 225 -> 50;
            case 226 -> 247;
            case 227 -> 57;
            case 228 -> 203;
            case 229 -> 115;
            case 230 -> 210;
            case 231 -> 173;
            case 232 -> 17;
            case 233 -> 40;
            case 234 -> 179;
            case 235 -> 223;
            case 236 -> 234;
            case 237 -> 48;
            case 238 -> 239;
            case 239 -> 106;
            case 240 -> 185;
            case 241 -> 93;
            case 242 -> 227;
            case 243 -> 41;
            case 244 -> 25;
            case 245 -> 167;
            case 246 -> 16;
            case 247 -> 177;
            case 248 -> 190;
            case 249 -> 154;
            case 250 -> 7;
            case 251 -> 172;
            case 252 -> 156;
            case 253 -> 110;
            case 254 -> 205;
            default -> 10;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27810;
      if (var3 < 0 || var3 >= e.length) {
         return 0;
      }
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }
}
