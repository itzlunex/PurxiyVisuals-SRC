package dev.purxiy.features.roles;

import dev.purxiy.core.i18n.I18n;
import java.util.Locale;
import javax.annotation.Nullable;

public final class RolesMenu {
   public static final String E;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private RolesMenu() {
   }

   public static boolean matches(String var0) {
      String var3 = var0.strip();
      if (var3.regionMatches(true, 0, ".fr", 0, ".fr".length())) {
         int var10000 = var3.length();
         if (var10000 == ".fr".length()) {
            return true;
         }

         if (var3.charAt(".fr".length()) == ' ') {
            return true;
         }
      }

      return false;
   }

   public static boolean intercept(String var0) {
      if (!matches(var0)) {
         return false;
      } else {
         String var10000 = var0.strip();
         run(var10000.substring(".fr".length()).strip(), false);
         return true;
      }
   }

   static void run(String var0, boolean var1) {
      long var2 = 32156461207243L;
      long var4 = (var2 ^ 931655340731L) >>> 16;
      int var6 = (int)((var2 ^ 931655340731L) << 48 >>> 48);
      long var7 = var2 ^ 128790750088992L;
      long var9 = var2 ^ 16852097476145L;
      long var11 = var2 ^ 8361385612933L;
      long var13 = (var2 ^ 38635132795010L) >>> 32;
      int var15 = (int)((var2 ^ 38635132795010L) << 32 >>> 32);
      String[] var10000;
      if (var0.isEmpty()) {
         var10000 = new String[0];
      } else {
         var10000 = var0.split("\\s+");
      }

      String[] var16 = var10000;
      String var17 = var16.length > 0 ? H(var16[0]) : "";
      String var18 = var16.length > 1 ? H(var16[1]) : "";
      if (!var17.isEmpty()) {
         int var23 = -41024910 + -((char)-5912);
         int var32 = 41024910 + (char)-17132;
         int var41 = (int)var2;
         if (!var17.equals("menu")) {
            var23 = -41024910 + -((char)-5914);
            var32 = -41024910 + -((char)-28735);
            var41 = (int)var2;
            if (!var17.equals("help")) {
               RolesMenu.z var19 = switch (var17) {
                  case "on" -> T(var4, true, (short)var6);
                  case "off" -> T(var4, false, (short)var6);
                  case "toggle" -> u(var18, var13, var15);
                  case "donut" -> O(var18, var11);
                  case "set" -> F(var18, after(var0, 2), var9);
                  case "apply" -> H(var18, var7);
                  default -> {
                     var23 = -41024910 + -((char)-5922);
                     var32 = -41024910 + -((char)-3371);
                     var41 = (int)var2;
                     yield RolesMenu.z.error(I18n.tr("Unknown command: .fr " + var0));
                  }
               };
               if (!var19.error()) {
                  RolesRoles2.persist();
               }

               dev.purxiy.features.roles.RolesRoles.answer(var19, var1);
               return;
            }
         }
      }

      dev.purxiy.features.roles.RolesRoles.showMenu();
   }

   private static RolesModule D() {
      return RolesRoles2.J;
   }

   private static RolesMenu.z T(long var0, boolean var2, short var3) {
      long var4 = var0 << 16 | (long)var3 << 48 >>> 48;
      D().setEnabled(var2);
      return RolesMenu.z.done(
         I18n.tr(var2 ? a(393341070 - (char)-25217, -393341070 - -28333, (int)var4) : a(393341070 - (char)-25221, -393341070 - -((char)-21658), (int)var4))
      );
   }

   private static RolesMenu.z u(String var0, long var1, int var3) {
      long var4;
      long var6;
      int var8;
      long var9;
      boolean var12;
      RolesModule var13;
      int var10000;
      boolean var10001;
      label148: {
         var4 = var1 << 32 | (long)var3 << 32 >>> 32;
         var6 = (var4 ^ 39563554843193L) >>> 16;
         var8 = (int)((var4 ^ 39563554843193L) << 48 >>> 48);
         var9 = var4 ^ 56326814339666L;
         var13 = D();
         var12 = false;
         byte var15 = -1;
         var10000 = var0.hashCode();
         label147:
         if (!var12) {
            label151: {
               label144: {
                  label152: {
                     label142: {
                        label153: {
                           label140: {
                              label154: {
                                 switch (var10000) {
                                    case 0:
                                       var10000 = ((var0.equals("")) ? 1 : 0);
                                       if (var12) {
                                          break label147;
                                       }

                                       if (var10000 == 0) {
                                          break label151;
                                       }

                                       var10000 = 0;
                                       if (var1 < 1L) {
                                          break;
                                       }

                                       var15 = 0;
                                       if (!var12) {
                                          break label151;
                                       }
                                    case 3540562:
                                       var10000 = ((var0.equals(a(-1932496080 - -11773, -1932496080 - -((char)-31999), (int)var4))) ? 1 : 0);
                                       break;
                                    case 114581:
                                       break label152;
                                    case 103772132:
                                       break label153;
                                    case 109757152:
                                       break label154;
                                    default:
                                       break label151;
                                 }

                                 if (var12) {
                                    break label147;
                                 }

                                 if (var10000 == 0) {
                                    break label151;
                                 }

                                 var10000 = 1;
                                 if (var3 <= 0) {
                                    break label140;
                                 }

                                 var15 = 1;
                                 if (!var12) {
                                    break label151;
                                 }
                              }

                              var10000 = ((var0.equals(a(-1932496080 - -11764, 1932496080 - 32483, (int)var4))) ? 1 : 0);
                           }

                           if (var12) {
                              break label147;
                           }

                           if (var10000 == 0) {
                              break label151;
                           }

                           var10000 = 2;
                           if (var3 <= 0) {
                              break label142;
                           }

                           var15 = 2;
                           if (!var12) {
                              break label151;
                           }
                        }

                        var10000 = ((var0.equals(a(-1932496080 - -11787, -1932496080 - -6282, (int)var4))) ? 1 : 0);
                     }

                     if (var12) {
                        break label147;
                     }

                     if (var10000 == 0) {
                        break label151;
                     }

                     var10000 = 3;
                     if (var3 <= 0) {
                        break label144;
                     }

                     var15 = 3;
                     if (!var12) {
                        break label151;
                     }
                  }

                  var10000 = ((var0.equals(a(-1932496080 - -11778, -1932496080 - -30125, (int)var4))) ? 1 : 0);
               }

               var10001 = var12;
               if (var1 < 1L) {
                  break label148;
               }

               if (var12) {
                  break label147;
               }

               if (var10000 != 0) {
                  var15 = 4;
               }
            }

            var10000 = var15;
         }

         var10001 = var12;
      }

      if (var1 > 1L) {
         if (!var10001) {
            switch (var10000) {
               case 0:
                  var10000 = ((var13.switchedOn()) ? 1 : 0);
                  break;
               case 1:
               case 2:
                  var13.f.toggle();
                  boolean var20 = var13.f.enabled();
                  var10001 = var13.f.enabled();
                  if (var3 >= 0) {
                     if (var10001) {
                        return m(var9, var20, I18n.tr(a(-1932496080 - -11749, 1932496080 - 24642, (int)var4)));
                     }

                     var10001 = ((-1932496080 - -11743) != 0);
                  }

                  return m(var9, var20, I18n.tr(a((var10001 ? 1 : 0), 1932496080 - 19116, (int)var4)));
               case 3:
                  var13.n.toggle();
                  boolean var19 = var13.n.enabled();
                  var10001 = var13.n.enabled();
                  if (var3 >= 0) {
                     if (var10001) {
                        return m(var9, var19, I18n.tr(a(-1932496080 - -11774, 1932496080 - 10752, (int)var4)));
                     }

                     var10001 = ((-1932496080 - -11753) != 0);
                  }

                  return m(var9, var19, I18n.tr(a((var10001 ? 1 : 0), -1932496080 - -21527, (int)var4)));
               case 4:
                  var13.C.toggle();
                  var10000 = ((var13.C.enabled()) ? 1 : 0);
                  if (var1 > 1L) {
                     if (var10000 != 0) {
                        return RolesMenu.z.done(I18n.tr(a(-1932496080 - -11765, -1932496080 - -26086, (int)var4)));
                     }

                     var10000 = -1932496080 - -11789;
                  }

                  return RolesMenu.z.done(I18n.tr(a(var10000, -1932496080 - -29410, (int)var4)));
               default:
                  return RolesMenu.z.error(I18n.tr(a(-1932496080 - -11779, 1932496080 - 10394, (int)var4)));
            }
         }

         var10001 = var12;
      }

      if (!var10001) {
         var10000 = var10000 == 0 ? 1 : 0;
      }

      int var11 = var10000;
      return T(var6, (var11 != 0), (short)var8);
   }

   private static RolesMenu.z O(String var0, long var1) {
      long var3;
      boolean var5;
      int var10000;
      var3 = var1 ^ 25852011379797L;
      byte var8 = -1;
      var5 = false;
      var10000 = var0.hashCode();
      label115:
      if (!var5) {
         switch (var10000) {
            case 48:
               var10000 = ((var0.equals("0")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 0;
               if (!var5) {
                  break;
               }
            case 3387192:
               var10000 = ((var0.equals("none")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 1;
               if (!var5) {
                  break;
               }
            case 109935:
               int var13 = 887474970 + (char)-31727;
               int var21 = -887474970 + -19776;
               int var25 = (int)var1;
               var10000 = ((var0.equals("off")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 2;
               if (!var5) {
                  break;
               }
            case 49:
               var10000 = ((var0.equals("1")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 3;
               if (!var5) {
                  break;
               }
            case 43:
               var10000 = ((var0.equals("+")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 4;
               if (!var5) {
                  break;
               }
            case 50:
               var10000 = ((var0.equals("2")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 5;
               if (!var5) {
                  break;
               }
            case 1376:
               int var14 = 887474970 + (char)-31707;
               int var22 = 887474970 + (char)-21536;
               int var26 = (int)var1;
               var10000 = ((var0.equals("++")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 == 0) {
                  break;
               }

               short var9 = 3065;
               long var15 = 3195241295127206873L ^ var1;
               var8 = 6;
               if (!var5) {
                  break;
               }
            case 51:
               var10000 = ((var0.equals("3")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 == 0) {
                  break;
               }

               short var10 = 26443;
               long var16 = 8166351759918741352L ^ var1;
               var8 = 7;
               if (!var5) {
                  break;
               }
            case 42699:
               int var17 = 887474970 + (char)-31733;
               int var23 = -887474970 + -((char)-20625);
               int var27 = (int)var1;
               var10000 = ((var0.equals("+++")) ? 1 : 0);
               if (var5) {
                  break label115;
               }

               if (var10000 != 0) {
                  short var11 = 15469;
                  long var18 = 6467579221046193228L ^ var1;
                  var8 = 8;
               }
         }

         var10000 = var8;
      }

      if (!var5) {
         switch (var10000) {
            case 0:
            case 1:
            case 2:
               var10000 = 0;
               break;
            case 3:
            case 4:
               var10000 = 1;
               break;
            case 5:
            case 6:
               var10000 = 2;
               break;
            case 7:
            case 8:
               var10000 = 3;
               break;
            default:
               var10000 = -1;
         }
      }

      int var6 = var10000;
      if (!var5) {
         if (var6 < 0) {
            return RolesMenu.z.error(I18n.tr(a(887474970 + (char)-31749, -887474970 + -((char)-22646), (int)var1)));
         }

         D().V.select(var6);
      }

      var10000 = var6;
      if (!var5) {
         var10000 = var6 > 0 ? 1 : 0;
      }

      String var20;
      if (var6 > 0) {
         var20 = "+".repeat(var6);
         int var24 = 887474970 + (char)-31747;
         int var28 = 887474970 + (char)-32191;
         var20 = "Donut level " + var20;
      } else {
         var20 = a(887474970 + (char)-31759, 887474970 + 15936, (int)var1);
      }

      return m(var3, (var10000 != 0), I18n.tr(var20));
   }

   private static RolesMenu.z F(String var0, String var1, long var2) {
      long var4;
      boolean var6;
      RolesModule var7;
      int var10000;
      var4 = var2 ^ 34403859795169L;
      var7 = D();
      var6 = false;
      byte var9 = -1;
      var10000 = var0.hashCode();
      label56:
      if (!var6) {
         switch (var10000) {
            case -980110702:
               var10000 = ((var0.equals("prefix")) ? 1 : 0);
               if (var6) {
                  break label56;
               }

               if (var10000 == 0) {
                  break;
               }

               var9 = 0;
               if (!var6) {
                  break;
               }
            case 3373707:
               int var16 = 1388686650 + 4719;
               int var22 = 1388686650 - 5898;
               int var27 = (int)var2;
               var10000 = ((var0.equals("name")) ? 1 : 0);
               if (var6) {
                  break label56;
               }

               if (var10000 != 0) {
                  var9 = 1;
               }
         }

         var10000 = var9;
      }

      if (!var6) {
         switch (var10000) {
            case 0:
               var7.E.set(var1);
               var10000 = ((RolesISO885915.plain(var7.E.get()).isBlank()) ? 1 : 0);
               break;
            case 1:
               RolesRoles2.Inner_u var10 = RolesRoles2.nick();
               String var13 = var1;
               if (!var6) {
                  if (RolesISO885915.plain(var1).isBlank()) {
                     var10.p.set(Boolean.valueOf(false));
                     var10000 = 1388686650 + 4724;
                     var10.persist();
                     int var19 = -1388686650 + -11602;
                     int var25 = (int)var2;
                     return RolesMenu.z.done(I18n.tr("Your own name shows again"));
                  }

                  var10.S.set(var1);
                  var10.p.set(Boolean.valueOf(true));
                  var10.setEnabled(true);
                  String var14 = RolesISO885915.plain(var10.S.get()).strip();
                  int var18 = 1388686650 + 4723;
                  int var24 = 1388686650 + 17319;
                  int var28 = (int)var2;
                  var13 = I18n.tr("Shown as " + var14);
               }

               return RolesMenu.z.done(var13);
            default:
               var10000 = 1388686650 + 4721;
               int var17 = 1388686650 + 1215;
               int var23 = (int)var2;
               return RolesMenu.z.error(I18n.tr("Set a prefix or a name"));
         }
      }

      if (!var6) {
         var10000 = var10000 == 0 ? 1 : 0;
      }

      int var11 = var10000;
      String var21;
      if (var11 != 0) {
         int var20 = 1388686650 + 4687;
         int var26 = -1388686650 + -15419;
         int var29 = (int)var2;
         var21 = "Prefix set";
      } else {
         var21 = a(1388686650 + 4714, 1388686650 - 9097, (int)var2);
      }

      return m(var4, (var11 != 0), I18n.tr(var21));
   }

   private static RolesMenu.z H(String var0, long var1) {
      RolesModule var4;
      int var10000;
      var4 = D();
      byte var6 = -1;
      boolean var3 = false;
      var10000 = var0.hashCode();
      label63:
      if (!var3) {
         switch (var10000) {
            case 3526476:
               var10000 = ((var0.equals("self")) ? 1 : 0);
               if (var3) {
                  break label63;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 0;
               if (!var3) {
                  break;
               }
            case 119839:
               int var10 = -1822004070 + -((char)-27120);
               int var20 = -1822004070 + -((char)-22694);
               int var30 = (int)var1;
               var10000 = ((var0.equals("you")) ? 1 : 0);
               if (var3) {
                  break label63;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 1;
               if (!var3) {
                  break;
               }
            case 3480:
               int var11 = -1822004070 + -((char)-27133);
               int var21 = -1822004070 + -31616;
               int var31 = (int)var1;
               var10000 = ((var0.equals("me")) ? 1 : 0);
               if (var3) {
                  break label63;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 2;
               if (!var3) {
                  break;
               }
            case 96673:
               int var12 = -1822004070 + -((char)-27121);
               int var22 = 1822004070 + (char)-29009;
               int var32 = (int)var1;
               var10000 = ((var0.equals("all")) ? 1 : 0);
               if (var3) {
                  break label63;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 3;
               if (!var3) {
                  break;
               }
            case 281977195:
               int var13 = -1822004070 + -((char)-27132);
               int var23 = -1822004070 + -((char)-30474);
               int var33 = (int)var1;
               var10000 = ((var0.equals("everyone")) ? 1 : 0);
               if (var3) {
                  break label63;
               }

               if (var10000 == 0) {
                  break;
               }

               var6 = 4;
               if (!var3) {
                  break;
               }
            case -1006804125:
               int var14 = -1822004070 + -((char)-27138);
               int var24 = -1822004070 + -((char)-7969);
               int var34 = (int)var1;
               var10000 = ((var0.equals("others")) ? 1 : 0);
               if (var3) {
                  break label63;
               }

               if (var10000 != 0) {
                  var6 = 5;
               }
         }

         var10000 = var6;
      }

      switch (var10000) {
         case 0:
         case 1:
         case 2:
            int var18 = -1822004070 + -((char)-27140);
            int var28 = -1822004070 + -((char)-20261);
            int var36 = (int)var1;
            var4.t.set("Only you");
            var10000 = -1822004070 + -((char)-27167);
            var18 = 1822004070 + 29903;
            var28 = (int)var1;
            return RolesMenu.z.done(I18n.tr("Roles on your name only"));
         case 3:
         case 4:
         case 5:
            int var16 = -1822004070 + -((char)-27114);
            int var26 = 1822004070 + (char)-10425;
            int var35 = (int)var1;
            var4.t.set("Everyone");
            var10000 = -1822004070 + -((char)-27159);
            var16 = -1822004070 + -((char)-24712);
            var26 = (int)var1;
            return RolesMenu.z.done(I18n.tr("Roles on every player"));
         default:
            var10000 = -1822004070 + -((char)-27157);
            int var15 = -1822004070 + -((char)-8780);
            int var25 = (int)var1;
            return RolesMenu.z.error(I18n.tr("Apply to self or all"));
      }
   }

   private static RolesMenu.z m(long var0, boolean var2, String var3) {
      RolesModule var7;
      label24: {
         RolesModule var5 = D();
         boolean var4 = false;
         boolean var10000 = var2;
         if (!var4) {
            if (!var2) {
               return RolesMenu.z.done(var3);
            }

            var7 = var5;
            if (var4) {
               break label24;
            }

            var10000 = var5.switchedOn();
         }

         if (var10000) {
            return RolesMenu.z.done(var3);
         }

         var7 = var5;
      }

      var7.setEnabled(true);
      String var8 = I18n.tr("Roles on");
      String var6 = var3 + " · " + var8;
      return RolesMenu.z.done(var6);
   }

   private static String H(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   static String after(String var0, int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var1; var3++) {
         while (var2 < var0.length() && var0.charAt(var2) == ' ') {
            var2++;
         }

         while (var2 < var0.length() && var0.charAt(var2) != ' ') {
            var2++;
         }
      }

      return var0.substring(Math.min(var2, var0.length())).strip();
   }

   @Nullable
   static String verbOf(String var0) {
      if (!matches(var0)) {
         return null;
      } else {
         String var10000 = var0.strip();
         String var3 = var10000.substring(".fr".length()).strip();
         if (var3.isEmpty()) {
            var10000 = "";
         } else {
            var10000 = H(var3.split("\\s+")[0]);
         }

         return var10000;
      }
   }
   static {
      long var6 = 133767874995194L;
      String[] var13 = new String[54];
      int var11 = 0;
      String var10 = "\u0083\u000f\u0003×\u008dM\r0\fVóÏÿ\u0097*\u0097Ï\u0012Õìr\u0006¸VD¹³\u0015\u0003¾\u008e÷\u0002.?\u0004ZW?á\nH¶\u008f`}F<v\u001b\u001e\u0005Åü¥Ó\u0011\b\u008f:äa\u0000çÏ¡\u0002³ñ\b\u0097Ê?RY;®\u0097\u0005e\u0098\u0093\b\u0089\u0005\u0091@¶öý\u0006î\u0017ùëô\u000b\u0003j*l\u0019Ó\u0014z\u008b\u0084\u0007¦þHÂEýX%k)¨ATã+dðpj\u0003\u0004\u00adÝ\u0004^ê\u000e9\b\u0092þk\u0093È\u008eÌ!\u0003LYY\u0003\u0091§¨\u0003.Í]\tÏ\u008f4ú8.\u0082=i\u0003áè\u001c\u0005\u0003\u0096¥¢³\u000b¾ðÒ\u009f4&ãN\u009cå5\b9&\u0016â^\u0097\u0004¯\u0004bÝ\u0084ø\u0003&_\u0081\u0003\u0000¢]\u0003\u0090çÎ\u0006Hã«Êù\u0013\u0003\u0083A5\u0019\u0003¿Þë\f¶%\u0080Àd±n\u0086ÚÐÊÑ§çÕwC\u001f3,\tc\u0094\u0083l°¬#xÔ\bYZæ@byÉß\u0016ÐWîïja\u0087À6û\u008a\u0081\u00adßY\u0084ÏxöÒçÈ\t\u00079Ùk\u009e\u0091\u0006Êù\u0004\u008a\u009a&\u0097\u0017lç@÷¶\u008fS\u0001\u0015C\u0005gÈàñ\u0084ITå´\u0001Â'\u0002]F\r5¬Gåï®Ó?ÛÖú¥\u008d\u0015\u0096qÿ\u000fº\u00adL¶\u0094$\u001cGº±ÄréñS?\u0017\u000e\tÎ§ox§\u009cZ\u0006\u0098¬\u0084%?\fáA'3\u001f\u0005\u0082[\u001a~{\n\u0003×jÚ\u001f,Æ\u0087qQý\u007fòå\u001cÆî×\u0086\u0094ä£'<Qx\u0086Ja\u0092\u009bÎ\u009f5\u008c\u0010\u0015N½\u0004¼>æB,7úXßY¼\u008dl@~¼\u007fD\u000eÿ\u0010á([?k\u008aK~Ät¬\u00ad\u0014å\u001d\u001c]¨òÀ¯\u001f½Nêþk æ\u000fm\u0085\u0014\u0004uñ\u001ek\u000e?ê\u0006-Ç·Ö\u001c{²î)\u00076";
      int var12 = "\u0083\u000f\u0003×\u008dM\r0\fVóÏÿ\u0097*\u0097Ï\u0012Õìr\u0006¸VD¹³\u0015\u0003¾\u008e÷\u0002.?\u0004ZW?á\nH¶\u008f`}F<v\u001b\u001e\u0005Åü¥Ó\u0011\b\u008f:äa\u0000çÏ¡\u0002³ñ\b\u0097Ê?RY;®\u0097\u0005e\u0098\u0093\b\u0089\u0005\u0091@¶öý\u0006î\u0017ùëô\u000b\u0003j*l\u0019Ó\u0014z\u008b\u0084\u0007¦þHÂEýX%k)¨ATã+dðpj\u0003\u0004\u00adÝ\u0004^ê\u000e9\b\u0092þk\u0093È\u008eÌ!\u0003LYY\u0003\u0091§¨\u0003.Í]\tÏ\u008f4ú8.\u0082=i\u0003áè\u001c\u0005\u0003\u0096¥¢³\u000b¾ðÒ\u009f4&ãN\u009cå5\b9&\u0016â^\u0097\u0004¯\u0004bÝ\u0084ø\u0003&_\u0081\u0003\u0000¢]\u0003\u0090çÎ\u0006Hã«Êù\u0013\u0003\u0083A5\u0019\u0003¿Þë\f¶%\u0080Àd±n\u0086ÚÐÊÑ§çÕwC\u001f3,\tc\u0094\u0083l°¬#xÔ\bYZæ@byÉß\u0016ÐWîïja\u0087À6û\u008a\u0081\u00adßY\u0084ÏxöÒçÈ\t\u00079Ùk\u009e\u0091\u0006Êù\u0004\u008a\u009a&\u0097\u0017lç@÷¶\u008fS\u0001\u0015C\u0005gÈàñ\u0084ITå´\u0001Â'\u0002]F\r5¬Gåï®Ó?ÛÖú¥\u008d\u0015\u0096qÿ\u000fº\u00adL¶\u0094$\u001cGº±ÄréñS?\u0017\u000e\tÎ§ox§\u009cZ\u0006\u0098¬\u0084%?\fáA'3\u001f\u0005\u0082[\u001a~{\n\u0003×jÚ\u001f,Æ\u0087qQý\u007fòå\u001cÆî×\u0086\u0094ä£'<Qx\u0086Ja\u0092\u009bÎ\u009f5\u008c\u0010\u0015N½\u0004¼>æB,7úXßY¼\u008dl@~¼\u007fD\u000eÿ\u0010á([?k\u008aK~Ät¬\u00ad\u0014å\u001d\u001c]¨òÀ¯\u001f½Nêþk æ\u000fm\u0085\u0014\u0004uñ\u001ek\u000e?ê\u0006-Ç·Ö\u001c{²î)\u00076"
         .length();
      char var9 = '\b';
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var32;
            label56: {
               char[] var20 = var10000.toCharArray();
               int var10003 = var20.length;
               int var14 = 0;
               var32 = var20;
               int _vf_len_1 = var10003;
               char[] var41;
               int var10004;
               if (var10003 <= 1) {
                  var41 = var20;
                  var10004 = var14;
               } else {
                  var32 = var20;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var41 = var20;
                  var10004 = var14;
               }

               while (true) {
                  var41[var10004] = (char)(var41[var10004] ^ switch (var14 % 7) {
                     case 0 -> 21;
                     case 1 -> 30;
                     case 2 -> 27;
                     case 3 -> 47;
                     case 4 -> 79;
                     case 5 -> 125;
                     default -> 30;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var41 = var32;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var41 = var32;
                     var10004 = var14;
                  }
               }
            }

            String var48 = new String(var32).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var48;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     b = new String[54];
                     int var18 = -1118538590;
                     var10001 = -1118567365;
                     int var38 = (int)var6;
                     E = ".fr";
                     long[] var4 = new long[3];
                     int var1 = 0;
                     String var2 = "{'\u0007Ýb\u0095×ðS*\u001cìÖ\u0005`kº'\u0096°\u0019e\u008cÛ";
                     int var3 = "{'\u0007Ýb\u0095×ðS*\u001cìÖ\u0005`kº'\u0096°\u0019e\u008cÛ".length();
                     int var0 = 0;

                     do {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var28 = var1++;
                        long var50 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var6;
                        byte var49 = -1;
                        var4[var28] = var50;
                     } while (var0 < var3);

                     c = var4;
                     d = new Integer[3];
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var48;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "\u000e:Ö\u0017\u0003Â\u0004å";
                  var12 = "\u000e:Ö\u0017\u0003Â\u0004å".length();
                  var9 = 4;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -26763) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 115;
            case 1 -> 89;
            case 2 -> 94;
            case 3 -> 251;
            case 4 -> 66;
            case 5 -> 208;
            case 6 -> 189;
            case 7 -> 193;
            case 8 -> 196;
            case 9 -> 202;
            case 10 -> 57;
            case 11 -> 62;
            case 12 -> 171;
            case 13 -> 180;
            case 14 -> 194;
            case 15 -> 58;
            case 16 -> 224;
            case 17 -> 106;
            case 18 -> 175;
            case 19 -> 197;
            case 20 -> 173;
            case 21 -> 4;
            case 22 -> 63;
            case 23 -> 145;
            case 24 -> 185;
            case 25 -> 6;
            case 26 -> 134;
            case 27 -> 243;
            case 28 -> 255;
            case 29 -> 187;
            case 30 -> 79;
            case 31 -> 170;
            case 32 -> 84;
            case 33 -> 52;
            case 34 -> 151;
            case 35 -> 3;
            case 36 -> 17;
            case 37 -> 69;
            case 38 -> 148;
            case 39 -> 102;
            case 40 -> 113;
            case 41 -> 239;
            case 42 -> 244;
            case 43 -> 42;
            case 44 -> 221;
            case 45 -> 83;
            case 46 -> 226;
            case 47 -> 147;
            case 48 -> 238;
            case 49 -> 178;
            case 50 -> 98;
            case 51 -> 103;
            case 52 -> 47;
            case 53 -> 227;
            case 54 -> 13;
            case 55 -> 167;
            case 56 -> 156;
            case 57 -> 165;
            case 58 -> 234;
            case 59 -> 164;
            case 60 -> 210;
            case 61 -> 135;
            case 62 -> 176;
            case 63 -> 81;
            case 64 -> 247;
            case 65 -> 78;
            case 66 -> 249;
            case 67 -> 68;
            case 68 -> 230;
            case 69 -> 242;
            case 70 -> 40;
            case 71 -> 160;
            case 72 -> 20;
            case 73 -> 26;
            case 74 -> 14;
            case 75 -> 64;
            case 76 -> 82;
            case 77 -> 206;
            case 78 -> 118;
            case 79 -> 61;
            case 80 -> 200;
            case 81 -> 25;
            case 82 -> 122;
            case 83 -> 16;
            case 84 -> 97;
            case 85 -> 33;
            case 86 -> 177;
            case 87 -> 124;
            case 88 -> 36;
            case 89 -> 21;
            case 90 -> 250;
            case 91 -> 192;
            case 92 -> 108;
            case 93 -> 100;
            case 94 -> 46;
            case 95 -> 169;
            case 96 -> 114;
            case 97 -> 223;
            case 98 -> 86;
            case 99 -> 7;
            case 100 -> 76;
            case 101 -> 55;
            case 102 -> 125;
            case 103 -> 231;
            case 104 -> 240;
            case 105 -> 23;
            case 106 -> 53;
            case 107 -> 241;
            case 108 -> 136;
            case 109 -> 252;
            case 110 -> 107;
            case 111 -> 73;
            case 112 -> 49;
            case 113 -> 130;
            case 114 -> 35;
            case 115 -> 220;
            case 116 -> 15;
            case 117 -> 181;
            case 118 -> 246;
            case 119 -> 116;
            case 120 -> 11;
            case 121 -> 179;
            case 122 -> 31;
            case 123 -> 143;
            case 124 -> 37;
            case 125 -> 90;
            case 126 -> 162;
            case 127 -> 137;
            case 128 -> 154;
            case 129 -> 9;
            case 130 -> 159;
            case 131 -> 128;
            case 132 -> 174;
            case 133 -> 139;
            case 134 -> 150;
            case 135 -> 207;
            case 136 -> 5;
            case 137 -> 0;
            case 138 -> 228;
            case 139 -> 43;
            case 140 -> 225;
            case 141 -> 19;
            case 142 -> 218;
            case 143 -> 248;
            case 144 -> 236;
            case 145 -> 144;
            case 146 -> 87;
            case 147 -> 99;
            case 148 -> 172;
            case 149 -> 216;
            case 150 -> 123;
            case 151 -> 28;
            case 152 -> 211;
            case 153 -> 129;
            case 154 -> 80;
            case 155 -> 182;
            case 156 -> 149;
            case 157 -> 74;
            case 158 -> 72;
            case 159 -> 217;
            case 160 -> 71;
            case 161 -> 70;
            case 162 -> 132;
            case 163 -> 104;
            case 164 -> 91;
            case 165 -> 65;
            case 166 -> 38;
            case 167 -> 59;
            case 168 -> 127;
            case 169 -> 153;
            case 170 -> 232;
            case 171 -> 96;
            case 172 -> 222;
            case 173 -> 142;
            case 174 -> 254;
            case 175 -> 219;
            case 176 -> 235;
            case 177 -> 48;
            case 178 -> 77;
            case 179 -> 140;
            case 180 -> 39;
            case 181 -> 215;
            case 182 -> 131;
            case 183 -> 203;
            case 184 -> 12;
            case 185 -> 184;
            case 186 -> 10;
            case 187 -> 205;
            case 188 -> 24;
            case 189 -> 60;
            case 190 -> 199;
            case 191 -> 198;
            case 192 -> 119;
            case 193 -> 138;
            case 194 -> 213;
            case 195 -> 105;
            case 196 -> 41;
            case 197 -> 109;
            case 198 -> 237;
            case 199 -> 152;
            case 200 -> 158;
            case 201 -> 27;
            case 202 -> 117;
            case 203 -> 168;
            case 204 -> 30;
            case 205 -> 212;
            case 206 -> 186;
            case 207 -> 121;
            case 208 -> 54;
            case 209 -> 166;
            case 210 -> 195;
            case 211 -> 209;
            case 212 -> 214;
            case 213 -> 233;
            case 214 -> 93;
            case 215 -> 204;
            case 216 -> 51;
            case 217 -> 161;
            case 218 -> 32;
            case 219 -> 183;
            case 220 -> 245;
            case 221 -> 67;
            case 222 -> 157;
            case 223 -> 126;
            case 224 -> 45;
            case 225 -> 88;
            case 226 -> 141;
            case 227 -> 75;
            case 228 -> 190;
            case 229 -> 34;
            case 230 -> 44;
            case 231 -> 201;
            case 232 -> 56;
            case 233 -> 18;
            case 234 -> 112;
            case 235 -> 29;
            case 236 -> 111;
            case 237 -> 163;
            case 238 -> 253;
            case 239 -> 8;
            case 240 -> 92;
            case 241 -> 146;
            case 242 -> 229;
            case 243 -> 95;
            case 244 -> 101;
            case 245 -> 120;
            case 246 -> 1;
            case 247 -> 133;
            case 248 -> 110;
            case 249 -> 155;
            case 250 -> 22;
            case 251 -> 85;
            case 252 -> 50;
            case 253 -> 188;
            case 254 -> 2;
            default -> 191;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2159;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   static record z(String a, boolean n) {
      static RolesMenu.z done(String var0) {
         return new RolesMenu.z(var0, false);
      }

      static RolesMenu.z error(String var0) {
         return new RolesMenu.z(var0, true);
      }

      public String message() {
         return this.a;
      }

      public boolean error() {
         return this.n;
      }
   }
}
