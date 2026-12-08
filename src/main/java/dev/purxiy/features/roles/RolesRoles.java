package dev.purxiy.features.roles;

import dev.purxiy.loader.fabric.mixin.RolesChatAccessor;
import dev.purxiy.core.i18n.I18n;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_124;
import net.minecraft.class_2519;
import net.minecraft.class_2558;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_303;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_338;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_7591;
import net.minecraft.class_2558.class_10610;
import net.minecraft.class_2558.class_11506;
import net.minecraft.class_2568.class_10613;
import net.minecraft.class_303.class_7590;

public final class RolesRoles {
   public static final class_2960 W;
   private static final int j;
   private static final int m;
   private static final int h;
   private static final int E;
   private static final int N;
   static final class_7591 q;
   private static final class_7591 i;
   private static final String[] w;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private RolesRoles() {
   }

   static void showMenu() {
      class_310 var0 = class_310.method_1551();
      remove(var0.field_1705.method_1743());
      var0.field_1705.method_1743().method_44811(menu(), null, q);
   }

   static void answer(RolesMenu.z var0, boolean var1) {
      long var2 = 49642820809336L;
      long var4 = var2 ^ 24019949054907L;
      long var6 = var2 ^ 55112763752442L;
      class_310 var8 = class_310.method_1551();
      boolean var9 = !var0.error() && L(var8.field_1705.method_1743(), var4);
      if (var1 && (var9 || var0.error())) {
         if (var0.error()) {
            t(var6, var0);
         }
      } else {
         t(var6, var0);
      }
   }

   private static void t(long var0, RolesMenu.z var2) {
      boolean var3 = false;
      class_5250 var10000 = class_2561.method_43473();
      class_5250 var8 = class_2561.method_43470(I18n.tr("Roles"));
      int var16 = 12692;
      long var25 = 6822820801981897367L ^ var0;
      var10000 = var10000.method_10852(var8.method_54663(13213951).method_27692(class_124.field_1067));
      var16 = 1375186440 + (char)-30139;
      class_5250 var10 = class_2561.method_43470(" › ");
      int var18 = 30327;
      long var27 = 3746662048573627767L ^ var0;
      var10000 = var10000.method_10852(var10.method_54663(8156569));
      class_5250 var11 = class_2561.method_43470(var2.message());
      if (var2.error()) {
         short var19 = 29322;
         long var28 = 537301492810815884L ^ var0;
         var18 = 16748451;
      } else {
         var18 = a(17540, 4942467299803869061L ^ var0);
      }

      class_5250 var4 = var10000.method_10852(var11.method_54663(var18));
      if (var2.error()) {
         var18 = -1375186440 + -((char)-21154);
         String var13 = I18n.tr("Type .fr for the menu");
         var18 = 1375186440 + (char)-19317;
         class_5250 var14 = class_2561.method_43470("   " + var13);
         short var23 = 19966;
         long var31 = 1162687957608965872L ^ var0;
         var4.method_10852(var14.method_54663(8156569));
      } else {
         label21: {
            boolean var7 = RolesRoles2.J.enabled();
            if (true) {
               if (!var7) {
                  break label21;
               }

               var7 = RolesRoles2.any();
            }

            if (var7) {
               var18 = 1375186440 + 22815;
               var4.method_10852(class_2561.method_43470("   ")).method_10852(preview());
            }
         }
      }

      class_310.method_1551().field_1705.method_1743().method_44811(var4, null, i);
   }

   public static boolean click(class_2558 var0) {
      if (var0 instanceof class_11506 var1 && W.equals(var1.comp_4378())) {
         String var2 = var1.comp_4379().flatMap(var0x -> var0x.method_68658()).orElse("");
         RolesMenu.run(var2, true);
         return true;
      }

      return false;
   }

   static class_2561 menu() {
      long var0 = 87828406652800L;
      long var2 = var0 ^ 1378479200287L;
      long var10001 = var0 ^ 58252909170655L;
      int var4 = (int)((var0 ^ 58252909170655L) >>> 56);
      int var5 = (int)((var0 ^ 58252909170655L) << 8 >>> 32);
      int var6 = (int)(var10001 << 40 >>> 40);
      var10001 = var0 ^ 92196128436287L;
      int var7 = (int)((var0 ^ 92196128436287L) >>> 48);
      int var8 = (int)((var0 ^ 92196128436287L) << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      long var10 = var0 ^ 23945498542845L;
      long var12 = var0 ^ 21635460596672L;
      long var14 = var0 ^ 63758777236513L;
      RolesModule var19 = RolesRoles2.J;
      class_327 var20 = class_310.method_1551().field_1772;
      int var21 = 0;

      for (String var25 : w) {
         var21 = Math.max(var21, var20.method_1727(I18n.tr(var25)));
      }

      var21 += 8;
      class_5250 var36 = class_2561.method_43473();
      int var54 = -620485380 - -((char)-1125);
      class_5250 var10000 = var36.method_10852(class_2561.method_43470(I18n.tr("Roles")).method_54663(13213951).method_27692(class_124.field_1067));
      int var55 = -620485380 - -((char)-1096);
      var10000 = var10000.method_27693("  ");
      boolean var56 = var19.switchedOn();
      String var92;
      if (var19.switchedOn()) {
         var92 = "off";
      } else {
         int var161 = (int)var0;
         var92 = "on";
      }

      String var16 = var92;
      boolean var17 = var56;
      var10000 = var10000.method_10852(F((char)var7, var17, (short)var8, var9, var16));
      int var57 = -620485380 - -((char)-1118);
      String var58 = I18n.tr("only on your screen");
      int var162 = (int)var0;
      var10000.method_10852(class_2561.method_43470("   " + var58).method_54663(8156569));
      var162 = -620485380 - -((char)-3555);
      var10000 = T(var36, var20, var21, "Your tag", var10);
      Object var62;
      if (var19.enabled() && RolesRoles2.any()) {
         var62 = preview();
      } else {
         String var60;
         if (var19.enabled()) {
            int var59 = -620485380 - -((char)-1122);
            var60 = "no roles chosen";
         } else {
            int var61 = -620485380 - -((char)-1099);
            var60 = "Roles are off";
         }

         var62 = class_2561.method_43470(I18n.tr(var60)).method_54663(8156569);
      }

      var10000.method_10852((class_2561)var62);
      var162 = -620354310 + -((char)-22773);
      var10000 = T(var36, var20, var21, "Staff star", var10);
      boolean var63 = var19.f.enabled();
      int var128 = (char)var7;
      short var129 = (short)var8;
      var10000.method_10852(F((char)var128, var63, var129, var9, "toggle star"));
      var128 = -620485380 - -((char)-1116);
      var162 = -620485380 - -((char)-8090);
      var10000 = T(var36, var20, var21, "Media", var10);
      boolean var65 = var19.n.enabled();
      int var131 = (char)var7;
      short var132 = (short)var8;
      var10000.method_10852(F((char)var131, var65, var132, var9, "toggle media"));
      var131 = -620485380 - -((char)-1132);
      var162 = -620354310 + -((char)-6758);
      class_5250 var37 = T(var36, var20, var21, "Donut level", var10);

      for (int var38 = 0; var38 <= 3; var38++) {
         if (var38 > 0) {
            int var67 = -620485380 - -((char)-1148);
            var131 = (int)var0;
            var37.method_10852(class_2561.method_43470("   ").method_54663(8156569));
         }

         String var69;
         if (var38 == 0) {
            int var68 = -620485380 - -((char)-1147);
            var131 = (int)var0;
            var69 = I18n.tr("None");
         } else {
            var69 = "+".repeat(var38);
         }

         boolean var102 = var19.V.index() == var38;
         var162 = -620485380 - -((char)-1022);
         var16 = "donut " + var38;
         var17 = var102;
         String var18 = var69;
         var37.method_10852(f(var14, var18, var17, var16));
      }

      var131 = -620485380 - -((char)-1145);
      var162 = 620354310 + (char)-20744;
      class_5250 var39 = T(var36, var20, var21, "Prefix", var10);
      boolean var40 = !RolesISO885915.plain(var19.E.get()).isBlank();
      class_5250 var70;
      if (var40) {
         var70 = RolesISO885915.legacy(var19.E.get().strip(), class_2583.field_24360.method_36139(16184319));
      } else {
         int var71 = -620485380 - -((char)-1105);
         var131 = (int)var0;
         var70 = class_2561.method_43470(I18n.tr("none")).method_54663(8156569);
      }

      var39.method_10852(var70);
      int var72 = -620485380 - -((char)-1148);
      var131 = (int)var0;
      var10000 = var39.method_27693("   ");
      int var73 = -620485380 - -((char)-1089);
      var131 = (int)var0;
      String var74 = I18n.tr("Edit");
      String var106 = var19.E.get().strip();
      var131 = -620485380 - -((char)-1140);
      var162 = -620354310 + -((char)-18633);
      String var141 = ".fr set prefix " + var106;
      var162 = -620485380 - -((char)-1086);
      var10000.method_10852(W(var74, var2, var141, "Type your prefix after it: &c, &6 … colour it"));
      if (var40) {
         int var75 = -620485380 - -((char)-1139);
         var131 = (int)var0;
         var10000 = var39.method_27693("  ");
         int var76 = -620485380 - -((char)-1135);
         var131 = (int)var0;
         String var77 = I18n.tr("Clear");
         var131 = -620485380 - -((char)-1133);
         var162 = -620485380 - -((char)-2084);
         var162 = -620485380 - -((char)-1100);
         var10000.method_10852(u(var77, 8156569, "set prefix", "Click to remove your prefix", var12));
      }

      RolesRoles2.Inner_u var26 = RolesRoles2.nick();
      boolean var27 = var26.enabled() && var26.p.enabled();
      var131 = -620485380 - -((char)-1103);
      var162 = -620354310 + -((char)-3707);
      class_5250 var28 = T(var36, var20, var21, "Name", var10);
      var28.method_10852(
         var27
            ? RolesISO885915.legacy(var26.S.get().strip(), class_2583.field_24360.method_36139(16184319))
            : class_2561.method_43470(F((byte)var4, var5, var6)).method_54663(16184319)
      );
      int var78 = -620485380 - -((char)-1148);
      var131 = (int)var0;
      var10000 = var28.method_27693("   ");
      int var79 = -620485380 - -((char)-1127);
      var131 = (int)var0;
      String var80 = I18n.tr("Edit");
      var131 = -620485380 - -((char)-1110);
      var162 = 620354310 + (char)-21450;
      var162 = -620485380 - -((char)-1085);
      var10000.method_10852(W(var80, var2, ".fr set name ", "Type the name you want to be shown with (the Nick Hider shows it everywhere)"));
      if (var27) {
         int var81 = -620485380 - -((char)-1139);
         var131 = (int)var0;
         var10000 = var28.method_27693("  ");
         int var82 = -620485380 - -((char)-1128);
         var131 = (int)var0;
         String var83 = I18n.tr("Reset");
         var131 = -620485380 - -((char)-1142);
         var162 = -620354310 + -((char)-15176);
         var162 = -620485380 - -((char)-1092);
         var10000.method_10852(u(var83, 8156569, "set name", "Click to show your own name again", var12));
      }

      var131 = -620485380 - -((char)-1138);
      var162 = -620485380 - -((char)-293);
      class_5250 var29 = T(var36, var20, var21, "Worn by", var10);
      int var84 = -620485380 - -((char)-1124);
      var131 = (int)var0;
      String var85 = I18n.tr("Only you");
      int var114 = ((!var19.everyone()) ? 1 : 0);
      var131 = -620485380 - -((char)-1108);
      var162 = 620354310 + (char)-17903;
      var16 = "apply self";
      var17 = ((var114) != 0);
      String var34 = var85;
      var10000 = var29.method_10852(f(var14, var34, var17, var16));
      int var86 = -620485380 - -((char)-1148);
      var114 = -620354310 + -((char)-8235);
      var131 = (int)var0;
      var10000 = var10000.method_10852(class_2561.method_43470("   ").method_54663(8156569));
      int var87 = -620485380 - -((char)-1136);
      var114 = 620354310 + (char)-2074;
      var131 = (int)var0;
      String var117 = I18n.tr("Everyone");
      int var157 = ((var19.everyone()) ? 1 : 0);
      var162 = -620485380 - -((char)-1143);
      var10000.method_10852(f(var14, var117, (var157 != 0), "apply all"));
      var157 = -620485380 - -((char)-1109);
      var162 = -620354310 + -((char)-7603);
      var10000 = T(var36, var20, var21, "Tab list", var10);
      boolean var88 = var19.C.enabled();
      char var159 = (char)var7;
      short var160 = (short)var8;
      var10000.method_10852(F(var159, var88, var160, var9, "toggle tab"));
      return var36;
   }

   private static class_5250 T(class_5250 var0, class_327 var1, int var2, String var3, long var4) {
      String var7 = I18n.tr(var3);
      class_5250 var8 = class_2561.method_43473();
      boolean var6 = false;
      class_5250 var10003 = class_2561.method_43470(var7);
      short var10004 = 12325;
      long var10005 = 5241213273300589535L ^ var4;
      var8.method_10852(var10003.method_54663(11840722));
      long var14;
      int var10000 = (var14 = var4 - 1L) == 0L ? 0 : (var14 < 0L ? -1 : 1);
      short var10001 = 17451;
      int var9 = Math.max(1, var2 - var1.method_1727(var7));
      long var10002 = 3710102158657073118L ^ var4;
      int var10 = Math.max(1, var1.method_1727(" "));
      String var11 = Character.toString(57345).repeat(var9 % var10);
      if (var10000 >= 0) {
         class_5250 var12 = var8;
         String var13 = " ".repeat(var9 / var10);
         if (!var6) {
            var12 = var8.method_10852(class_2561.method_43470(var13));
            if (var4 > 1L) {
               if (!var11.isEmpty()) {
                  var8.method_10852(class_2561.method_43470(var11).method_10862(class_2583.field_24360.method_27704(dev.purxiy.features.roles.RolesISO88591.S)));
               }

               var12 = var0;
            }

            var13 = "\n";
         }

         var12.method_27693(var13).method_10852(var8);
      }

      return var8;
   }

   private static class_2561 F(char var0, boolean var1, short var2, int var3, String var4) {
      long var5 = (long)var0 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32;
      long var7 = var5 ^ 70881733620735L;
      boolean var9 = false;
      String var10000 = var1
         ? a(-830983800 - -((char)-8454), 830983800 - (char)-3169, (int)var5) + I18n.tr(a(-830983800 - -((char)-8430), -830983800 - -((char)-5754), (int)var5))
         : a(-830983800 - -((char)-8448), 830852730 + (char)-13396, (int)var5) + I18n.tr(a(-830983800 - -((char)-8439), -830852730 + -((char)-6411), (int)var5));
      int var10001 = var1 ? a(11220, 644153532881679073L ^ var5) : a(19966, 1162686864749581517L ^ var5);
      int var10003 = ((var1) ? 1 : 0);
      if (var2 > 0) {
         if (var1) {
            return u(var10000, var10001, var4, a(-830983800 - -((char)-8415), -830983800 - -((char)-5450), (int)var5), var7);
         }

         var10003 = -830983800 - -((char)-8397);
      }

      return u(var10000, var10001, var4, a(var10003, 830852730 + (char)-12813, (int)var5), var7);
   }

   private static class_2561 f(long var0, String var2, boolean var3, String var4) {
      long var5 = var0 ^ 46529976287201L;
      boolean var7 = false;
      int var9;
      if (var3) {
         short var10001 = 11220;
         long var10002 = 644036871265009407L ^ var0;
         var9 = 13213951;
      } else {
         short var10 = 16170;
         long var11 = 4053013213819841028L ^ var0;
         var9 = 11840722;
      }

      String var12;
      if (var3) {
         var12 = "Chosen";
      } else {
         var12 = a(608295870 - 16140, 608295870 - 834, (int)var0);
      }

      class_5250 var8 = u(var2, var9, var4, var12, var5);
      return var3 ? var8.method_27692(class_124.field_1067) : var8;
   }

   private static class_5250 u(String var0, int var1, String var2, String var3, long var4) {
      class_5250 var10000 = class_2561.method_43470(var0);
      class_2583 var10001 = class_2583.field_24360.method_36139(var1).method_10958(new class_11506(W, Optional.of(class_2519.method_23256(var2))));
      class_5250 var10004 = class_2561.method_43470(I18n.tr(var3));
      short var10005 = 11421;
      long var10006 = 3522846186026239568L ^ var4;
      return var10000.method_10862(var10001.method_10949(new class_10613(var10004.method_54663(16184319))));
   }

   private static class_2561 W(String var0, long var1, String var3, String var4) {
      class_5250 var10000 = class_2561.method_43470(var0);
      short var10002 = 11220;
      long var10003 = 644063826555624129L ^ var1;
      class_2583 var10001 = class_2583.field_24360.method_36139(13213951).method_30938(true).method_10958(new class_10610(var3));
      class_5250 var10004 = class_2561.method_43470(I18n.tr(var4));
      short var10005 = 11421;
      long var10006 = 3522865068546841999L ^ var1;
      return var10000.method_10862(var10001.method_10949(new class_10613(var10004.method_54663(16184319))));
   }

   static class_2561 preview() {
      long var0 = 115622863505469L;
      long var10001 = var0 ^ 20008654243938L;
      int var2 = (int)((var0 ^ 20008654243938L) >>> 56);
      int var3 = (int)((var0 ^ 20008654243938L) << 8 >>> 32);
      int var4 = (int)(var10001 << 40 >>> 40);
      class_310 var5 = class_310.method_1551();
      Object var6 = var5.field_1724 != null ? var5.field_1724.method_5476() : class_2561.method_43470(F((byte)var2, var3, var4));
      return RolesRoles2.own((class_2561)var6);
   }

   private static String F(byte var0, int var1, int var2) {
      class_310 var6 = class_310.method_1551();
      boolean var5 = false;
      class_310 var10000 = var6;
      if (!var5) {
         if (var2 < 0) {
            return var6.field_1724.method_7334().name();
         }

         if (var6.field_1724 != null) {
            return var6.field_1724.method_7334().name();
         }

         var10000 = var6;
      }

      return var10000.method_1548().method_1676();
   }

   static void remove(class_338 var0) {
      int var0x = 0;
      long var1 = 59989957866921L;
      long var10001 = var1 ^ 115550821276093L;
      int var3 = (int)((var1 ^ 115550821276093L) >>> 48);
      int var4 = (int)((var1 ^ 115550821276093L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      RolesChatAccessor var8 = (RolesChatAccessor)(Object)var0;
      if (var8.purxiy$allMessages().removeIf(var2 -> var2.comp_894() == q)) {
         var8.purxiy$trimmedMessages().removeIf(var3x -> {
            int var2 = 0;
            long var4x = (long)var0x << 48 | (long)var4 << 32 >>> 16 | (long)var2 << 48 >>> 48;
            return var3x.comp_897() == q;
         });
      }
   }
   private static boolean L(class_338 var0, long var1) {
      RolesChatAccessor var6 = (RolesChatAccessor)(Object)var0;
      List var7 = var6.purxiy$allMessages();
      int var8 = -1;
      boolean var5 = false;
      int var9 = 0;

      label148: {
         int var10000;
         while (true) {
            label139:
            if (var9 < var7.size()) {
               if (var5) {
                  break label148;
               }

               if (((class_303)var7.get(var9)).comp_894() == q) {
                  var10000 = var9;
                  if (var1 < 0L) {
                     break;
                  }

                  var8 = var9;
                  if (!var5) {
                     break label139;
                  }
               }

               var9++;
               if (!var5) {
                  continue;
               }
            }

            if (var1 <= 1L) {
               break label148;
            }

            var10000 = var8;
            break;
         }

         if (var5) {
            return var10000 != 0;
         }

         if (var10000 < 0) {
            return false;
         }
      }

      class_303 var18 = (class_303)var7.get(var8);
      class_303 var10 = new class_303(var18.comp_892(), menu(), null, q);
      int var11 = var7.size() - 1;

      List var21;
      label118: {
         label117: {
            int var10001;
            while (true) {
               if (var11 > var8) {
                  var21 = var7;
                  if (var1 <= 0L) {
                     break label118;
                  }

                  var10001 = var11;
                  if (var5) {
                     break;
                  }

                  if (!var5 && ((class_303)var7.get(var11)).comp_894() == q) {
                     var7.remove(var11);
                  }

                  var11--;
                  if (!var5) {
                     continue;
                  }
               }

               if (var1 <= 0L) {
                  break label117;
               }

               var21 = var7;
               var10001 = var8;
               break;
            }

            var21.set(var10001, var10);
         }

         var21 = var6.purxiy$trimmedMessages();
      }

      List<class_7590> var19 = (List<class_7590>)var21;
      int var12 = -1;
      int var13 = 0;

      while (var13 < var19.size() ? !var5 : var1 < 1L && !var19.removeIf(var2 -> var2.comp_897() == q)) {
         if (((class_7590)var19.get(var13)).comp_897() == q) {
            if (var1 <= 0L) {
               break;
            }

            var12 = var13;
            if (var5) {
               var13++;
               if (!var5) {
                  continue;
               }
            }
         } else {
            var13++;
            if (!var5) {
               continue;
            }
         }

         if (var1 >= 1L || var19.removeIf(var2 -> var2.comp_897() == q)) {
            break;
         }
      }

      class_310 var20 = class_310.method_1551();
      int var14 = class_3532.method_15357(
         (double)class_338.method_1806((Double)var20.field_1690.method_42556().method_41753()) / (Double)var20.field_1690.method_42554().method_41753()
      );
      List var15 = var10.method_75757(var20.field_1772, var14);
      ArrayList var16 = new ArrayList(var15.size());
      int var17 = var15.size() - 1;

      while (true) {
         if (var17 >= 0) {
            if (var5) {
               break;
            }

            var16.add(new class_7590(var10.comp_892(), (class_5481)var15.get(var17), q, var17 == var15.size() - 1));
            var17--;
            if (!var5) {
               continue;
            }
         }

         if (var1 > 0L) {
            if (var5) {
               return var12 != 0;
            }

            if (var12 >= 0) {
               var19.addAll(var12, var16);
            }
         }
         break;
      }

      return true;
   }
   static {
      long var13 = 135472193770158L;
      String[] var11 = new String[65];
      int var9 = 0;
      String var8 = "\u000f«¶@·WM\u0086üÒÕ3NÌ&îYÍVoõ*òé\b|4$\u008eï\u0007tÍ£\u209f?×U\u009fx\u0088\u000f¥\u0011\u001dL\u001aë\u0014Hã[À»ø)\\ÔL\u008av¿\u0014S\u0011À%n\u0082º\u001d²¬çÔã/\bÈ\u0002PÛâov\bl¡\u0087\u000eL@û\u0003 \u0000ÿ´Ü\u0088î\bÝè0\tÈw\u009dñrX\u001a\u0098fSÈñ\u001c/\u0010\u001f\n&( æÌÝ¨IõH\u0002◶\u009e\u0006`í±\u00adî)\u0004\u0017M\u009f3!\u00808«\u0083e°.\u0012ºJ\u001d\u0004^Òd´V`\u000e°bµP\u0082I¡î$:b\u0092¨N\nüÜ>\u0001ÓES·³\u0087\f\u001e\u0080§ó,\u007f´\u0004rÝè\r\u0002▽.\u0002á%\n\u0018=¢=@Â!Gý\u0099\u0004Eó»P\u0003¬1\u0088\u001b{ZÔÏ\u008a9Ó#\u0005mçÃµ>\u001eú\u008a\u0012M]¢¨§÷¨a(\r»Ôú{òiÒ4×cZ\u0011@\u0003y\u008d2\u000bô\u007fÅ\u001eP×lô¿Ë%\u000b7Þ\u00828\u0088\u0006 5ñ#°\u0004a\r?\u008f\u0006ù\u00adî\u0010·ã\u0004BG|\t\n³\u009b²gnÂ\u0018V×\u009c\u0005LNðo¨\r½\u0005×,\u008a+ÈÃ(ÄÍ\u008f¶\b\u0091\u0000wk\u0093Ï\u0010\u0086\u0005\u0010o«\fØ\u0002 Ö\bÙkÅ\u009b|Ô:H\bøÉáÏø^ª\u0019\u0005²ö/xS\u0006ð\u0086Ø\u008c\u0084¬\u0013\u0089\u009b&¯:#ý\u0089À\u0083=¿³H~Ã\\'\u0013\u0006ÅÇi]GJ\fÍmh\bgàxWágÝA\f\u0017+3À\fù\u0015tL\u0003hÍ\u000f\u0092Q(Üq$9Yk¬'Ê\u001dN\u009f\u0002«ã\bÉÓ\n¦¿\u0014Lî\u0007¹,\u0001o\u0003ÃÍ\u0016ÌÅ\"<TG\bì~\u0095\u009aùQè÷\u0097\u000b¤:îõv\u0005Ý}6Nk\u0005S\u000bøËI\u0004\u008eÊ¬Ã\bä\u001dÙÈF»ª\b\u000f¤\u0091/¶õ\u0016<ÆøÀUGOéA\u000bÏ°¢ç¼èñ\u0013\f7S\u0003Î%$\u0003¢ ©\n°i\u0086ÂeáG)í\u000e\bYùZóÄÂPð\u0005\u009d\u001a\u0004Å\u0004\u0007W\u0080Üú¸qº\u0005f\u008aA°\u0085\u000f\u0000\u00ad`9|\u0089\u0016\u0097í] Î[û@\u0002þÆ\bb%ÜK0Ã8\u001f\u0006È?ìB÷©\u0015b\u0098÷\u0097î2_B\u0094@ÇCú¿\u0082}¥ùïEG\t5Ùb/tËI~\u00ad\u0015¬:Âr9F\u0095\u001e\u009d`þë\u0092ÅQ\u0082\u0096ò¬\u001fÙ\u0006¸\u0096Ñ\u008e¥ì\u0003¡\u0018É";
      int var10 = "\u000f«¶@·WM\u0086üÒÕ3NÌ&îYÍVoõ*òé\b|4$\u008eï\u0007tÍ£\u209f?×U\u009fx\u0088\u000f¥\u0011\u001dL\u001aë\u0014Hã[À»ø)\\ÔL\u008av¿\u0014S\u0011À%n\u0082º\u001d²¬çÔã/\bÈ\u0002PÛâov\bl¡\u0087\u000eL@û\u0003 \u0000ÿ´Ü\u0088î\bÝè0\tÈw\u009dñrX\u001a\u0098fSÈñ\u001c/\u0010\u001f\n&( æÌÝ¨IõH\u0002◶\u009e\u0006`í±\u00adî)\u0004\u0017M\u009f3!\u00808«\u0083e°.\u0012ºJ\u001d\u0004^Òd´V`\u000e°bµP\u0082I¡î$:b\u0092¨N\nüÜ>\u0001ÓES·³\u0087\f\u001e\u0080§ó,\u007f´\u0004rÝè\r\u0002▽.\u0002á%\n\u0018=¢=@Â!Gý\u0099\u0004Eó»P\u0003¬1\u0088\u001b{ZÔÏ\u008a9Ó#\u0005mçÃµ>\u001eú\u008a\u0012M]¢¨§÷¨a(\r»Ôú{òiÒ4×cZ\u0011@\u0003y\u008d2\u000bô\u007fÅ\u001eP×lô¿Ë%\u000b7Þ\u00828\u0088\u0006 5ñ#°\u0004a\r?\u008f\u0006ù\u00adî\u0010·ã\u0004BG|\t\n³\u009b²gnÂ\u0018V×\u009c\u0005LNðo¨\r½\u0005×,\u008a+ÈÃ(ÄÍ\u008f¶\b\u0091\u0000wk\u0093Ï\u0010\u0086\u0005\u0010o«\fØ\u0002 Ö\bÙkÅ\u009b|Ô:H\bøÉáÏø^ª\u0019\u0005²ö/xS\u0006ð\u0086Ø\u008c\u0084¬\u0013\u0089\u009b&¯:#ý\u0089À\u0083=¿³H~Ã\\'\u0013\u0006ÅÇi]GJ\fÍmh\bgàxWágÝA\f\u0017+3À\fù\u0015tL\u0003hÍ\u000f\u0092Q(Üq$9Yk¬'Ê\u001dN\u009f\u0002«ã\bÉÓ\n¦¿\u0014Lî\u0007¹,\u0001o\u0003ÃÍ\u0016ÌÅ\"<TG\bì~\u0095\u009aùQè÷\u0097\u000b¤:îõv\u0005Ý}6Nk\u0005S\u000bøËI\u0004\u008eÊ¬Ã\bä\u001dÙÈF»ª\b\u000f¤\u0091/¶õ\u0016<ÆøÀUGOéA\u000bÏ°¢ç¼èñ\u0013\f7S\u0003Î%$\u0003¢ ©\n°i\u0086ÂeáG)í\u000e\bYùZóÄÂPð\u0005\u009d\u001a\u0004Å\u0004\u0007W\u0080Üú¸qº\u0005f\u008aA°\u0085\u000f\u0000\u00ad`9|\u0089\u0016\u0097í] Î[û@\u0002þÆ\bb%ÜK0Ã8\u001f\u0006È?ìB÷©\u0015b\u0098÷\u0097î2_B\u0094@ÇCú¿\u0082}¥ùïEG\t5Ùb/tËI~\u00ad\u0015¬:Âr9F\u0095\u001e\u009d`þë\u0092ÅQ\u0082\u0096ò¬\u001fÙ\u0006¸\u0096Ñ\u008e¥ì\u0003¡\u0018É"
         .length();
      char var7 = '-';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var47;
            label65: {
               char[] var28 = var10000.toCharArray();
               int var10003 = var28.length;
               int var12 = 0;
               var47 = var28;
               int _vf_len_1 = var10003;
               char[] var59;
               int var10004;
               if (var10003 <= 1) {
                  var59 = var28;
                  var10004 = var12;
               } else {
                  var47 = var28;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var59 = var28;
                  var10004 = var12;
               }

               while (true) {
                  var59[var10004] = (char)(var59[var10004] ^ switch (var12 % 7) {
                     case 0 -> 15;
                     case 1 -> 75;
                     case 2 -> 24;
                     case 3 -> 111;
                     case 4 -> 60;
                     case 5 -> 2;
                     default -> 119;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var59 = var47;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var59 = var47;
                     var10004 = var12;
                  }
               }
            }

            String var66 = new String(var47).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var66;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[65];
                     long[] var4 = new long[15];
                     int var1 = 0;
                     String var2 = "àÉ~\u0006ateDV}Jü\u0005\u009bAcZ\u0099>¾\u001bÆÃVPxÚ2ï,wÂyzÖJQ\u0089Ü\u0090j9\u0081åÕB\t\u0003\u0084ó\u0013£úyhÞ¦Ð¾T\u009f§E\u008bw\u00adÀÄGè'\u0084H{\u009ba\u0096ÃÐ\f²¿\u0001\u0094UM\u0006\u007ff],e\u008e\u008a\u007f\u000f\u001d\u0096\u009a!®n+A";
                     int var3 = "àÉ~\u0006ateDV}Jü\u0005\u009bAcZ\u0099>¾\u001bÆÃVPxÚ2ï,wÂyzÖJQ\u0089Ü\u0090j9\u0081åÕB\t\u0003\u0084ó\u0013£úyhÞ¦Ð¾T\u009f§E\u008bw\u00adÀÄGè'\u0084H{\u009ba\u0096ÃÐ\f²¿\u0001\u0094UM\u0006\u007ff],e\u008e\u008a\u007f\u000f\u001d\u0096\u009a!®n+A"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var35 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var35, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var35 = var1++;
                        long var53 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var67 = -1;

                        while (true) {
                           long var79 = var53 ^ var13;
                           switch (var67) {
                              case 0:
                                 var19[var35] = var79;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[15];
                                    short var20 = 32625;
                                    h = 11840722;
                                    short var21 = 5554;
                                    j = 13213951;
                                    short var22 = 10008;
                                    N = 16748451;
                                    short var23 = 16988;
                                    m = 16184319;
                                    short var24 = 1987;
                                    E = 8156569;
                                    int var25 = -335277060 + -((char)-27053);
                                    var35 = 335408130 - (char)-4232;
                                    int var55 = (int)var13;
                                    var35 = -335277060 + -((char)-27022);
                                    int var56 = -335277060 + -((char)-20923);
                                    int var69 = (int)var13;
                                    W = class_2960.method_60655("purxiy", "roles");
                                    int var80 = -335277060 + -((char)-27016);
                                    int var92 = -335277060 + -((char)-16507);
                                    int var104 = (int)var13;
                                    class_5250 var81 = class_2561.method_43470("Purxiy");
                                    var92 = -335277060 + -((char)-27062);
                                    var104 = 335277060 + (char)-11330;
                                    q = new class_7591(-3563265, null, var81, "Purxiy Roles");
                                    int var82 = -335277060 + -((char)-27061);
                                    var92 = 335277060 + (char)-13982;
                                    var104 = (int)var13;
                                    class_5250 var83 = class_2561.method_43470("Purxiy");
                                    var92 = -335277060 + -((char)-27063);
                                    var104 = 335277060 + (char)-25630;
                                    i = new class_7591(-3563265, null, var83, "Purxiy Roles");
                                    String[] var26 = new String[8];
                                    int var70 = -335277060 + -((char)-27024);
                                    int var84 = 335277060 + (char)-15160;
                                    var92 = (int)var13;
                                    var26[0] = "Your tag";
                                    int var71 = -335277060 + -((char)-27039);
                                    int var85 = 335277060 + (char)-24848;
                                    var92 = (int)var13;
                                    var26[1] = "Staff star";
                                    int var72 = -335277060 + -((char)-27019);
                                    int var86 = -335277060 + -((char)-19160);
                                    var92 = (int)var13;
                                    var26[2] = "Media";
                                    int var73 = -335277060 + -((char)-27013);
                                    int var87 = -335408130 - -((char)-179);
                                    var92 = (int)var13;
                                    var26[3] = "Donut level";
                                    int var74 = -335277060 + -((char)-27027);
                                    int var88 = 335277060 + (char)-8478;
                                    var92 = (int)var13;
                                    var26[4] = "Prefix";
                                    int var75 = -335277060 + -((char)-27040);
                                    int var89 = -335277060 + -((char)-2328);
                                    var92 = (int)var13;
                                    var26[5] = "Name";
                                    int var76 = -335277060 + -((char)-27067);
                                    int var90 = -335277060 + -((char)-20866);
                                    var92 = (int)var13;
                                    var26[6] = "Worn by";
                                    int var77 = -335277060 + -((char)-27072);
                                    int var91 = 335277060 + (char)-20677;
                                    var92 = (int)var13;
                                    var26[7] = "Tab list";
                                    w = var26;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var35] = var79;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u00ad\u0093ÃÀ4oLE\u0010vúï\u0087DgÙ";
                                 var3 = "\u00ad\u0093ÃÀ4oLE\u0010vúï\u0087DgÙ".length();
                                 var0 = 0;
                           }

                           int var37 = var0;
                           var0 += 8;
                           var5 = var2.substring(var37, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var35 = var1++;
                           var53 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var67 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var66;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "£ádÝ\u0006\u001a:<¶oÂ";
                  var10 = "£ádÝ\u0006\u001a:<¶oÂ".length();
                  var7 = 4;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -4290) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 93;
            case 1 -> 4;
            case 2 -> 215;
            case 3 -> 25;
            case 4 -> 176;
            case 5 -> 52;
            case 6 -> 107;
            case 7 -> 37;
            case 8 -> 142;
            case 9 -> 62;
            case 10 -> 179;
            case 11 -> 192;
            case 12 -> 91;
            case 13 -> 178;
            case 14 -> 106;
            case 15 -> 34;
            case 16 -> 212;
            case 17 -> 82;
            case 18 -> 148;
            case 19 -> 132;
            case 20 -> 157;
            case 21 -> 59;
            case 22 -> 112;
            case 23 -> 22;
            case 24 -> 0;
            case 25 -> 250;
            case 26 -> 173;
            case 27 -> 10;
            case 28 -> 129;
            case 29 -> 8;
            case 30 -> 247;
            case 31 -> 172;
            case 32 -> 3;
            case 33 -> 101;
            case 34 -> 42;
            case 35 -> 76;
            case 36 -> 30;
            case 37 -> 26;
            case 38 -> 253;
            case 39 -> 180;
            case 40 -> 113;
            case 41 -> 141;
            case 42 -> 183;
            case 43 -> 177;
            case 44 -> 77;
            case 45 -> 94;
            case 46 -> 196;
            case 47 -> 199;
            case 48 -> 81;
            case 49 -> 121;
            case 50 -> 120;
            case 51 -> 191;
            case 52 -> 27;
            case 53 -> 163;
            case 54 -> 105;
            case 55 -> 86;
            case 56 -> 111;
            case 57 -> 138;
            case 58 -> 234;
            case 59 -> 39;
            case 60 -> 185;
            case 61 -> 243;
            case 62 -> 125;
            case 63 -> 134;
            case 64 -> 220;
            case 65 -> 155;
            case 66 -> 63;
            case 67 -> 108;
            case 68 -> 170;
            case 69 -> 237;
            case 70 -> 11;
            case 71 -> 147;
            case 72 -> 189;
            case 73 -> 69;
            case 74 -> 182;
            case 75 -> 123;
            case 76 -> 16;
            case 77 -> 229;
            case 78 -> 204;
            case 79 -> 165;
            case 80 -> 240;
            case 81 -> 54;
            case 82 -> 216;
            case 83 -> 7;
            case 84 -> 80;
            case 85 -> 248;
            case 86 -> 89;
            case 87 -> 119;
            case 88 -> 72;
            case 89 -> 226;
            case 90 -> 244;
            case 91 -> 149;
            case 92 -> 158;
            case 93 -> 206;
            case 94 -> 198;
            case 95 -> 24;
            case 96 -> 55;
            case 97 -> 230;
            case 98 -> 35;
            case 99 -> 246;
            case 100 -> 201;
            case 101 -> 174;
            case 102 -> 175;
            case 103 -> 60;
            case 104 -> 68;
            case 105 -> 227;
            case 106 -> 251;
            case 107 -> 160;
            case 108 -> 50;
            case 109 -> 164;
            case 110 -> 213;
            case 111 -> 209;
            case 112 -> 124;
            case 113 -> 17;
            case 114 -> 64;
            case 115 -> 197;
            case 116 -> 43;
            case 117 -> 225;
            case 118 -> 21;
            case 119 -> 95;
            case 120 -> 161;
            case 121 -> 31;
            case 122 -> 122;
            case 123 -> 15;
            case 124 -> 255;
            case 125 -> 90;
            case 126 -> 103;
            case 127 -> 79;
            case 128 -> 222;
            case 129 -> 5;
            case 130 -> 110;
            case 131 -> 188;
            case 132 -> 96;
            case 133 -> 75;
            case 134 -> 203;
            case 135 -> 49;
            case 136 -> 232;
            case 137 -> 104;
            case 138 -> 150;
            case 139 -> 102;
            case 140 -> 84;
            case 141 -> 159;
            case 142 -> 200;
            case 143 -> 144;
            case 144 -> 154;
            case 145 -> 12;
            case 146 -> 195;
            case 147 -> 88;
            case 148 -> 236;
            case 149 -> 231;
            case 150 -> 74;
            case 151 -> 87;
            case 152 -> 219;
            case 153 -> 118;
            case 154 -> 40;
            case 155 -> 65;
            case 156 -> 100;
            case 157 -> 70;
            case 158 -> 99;
            case 159 -> 190;
            case 160 -> 128;
            case 161 -> 78;
            case 162 -> 135;
            case 163 -> 33;
            case 164 -> 146;
            case 165 -> 44;
            case 166 -> 14;
            case 167 -> 187;
            case 168 -> 168;
            case 169 -> 18;
            case 170 -> 9;
            case 171 -> 245;
            case 172 -> 137;
            case 173 -> 66;
            case 174 -> 23;
            case 175 -> 241;
            case 176 -> 181;
            case 177 -> 131;
            case 178 -> 32;
            case 179 -> 13;
            case 180 -> 2;
            case 181 -> 114;
            case 182 -> 239;
            case 183 -> 151;
            case 184 -> 152;
            case 185 -> 205;
            case 186 -> 71;
            case 187 -> 221;
            case 188 -> 186;
            case 189 -> 242;
            case 190 -> 116;
            case 191 -> 140;
            case 192 -> 92;
            case 193 -> 166;
            case 194 -> 218;
            case 195 -> 1;
            case 196 -> 53;
            case 197 -> 57;
            case 198 -> 224;
            case 199 -> 109;
            case 200 -> 41;
            case 201 -> 85;
            case 202 -> 46;
            case 203 -> 169;
            case 204 -> 217;
            case 205 -> 249;
            case 206 -> 202;
            case 207 -> 29;
            case 208 -> 143;
            case 209 -> 126;
            case 210 -> 133;
            case 211 -> 194;
            case 212 -> 19;
            case 213 -> 56;
            case 214 -> 211;
            case 215 -> 6;
            case 216 -> 156;
            case 217 -> 228;
            case 218 -> 130;
            case 219 -> 61;
            case 220 -> 233;
            case 221 -> 214;
            case 222 -> 36;
            case 223 -> 58;
            case 224 -> 252;
            case 225 -> 223;
            case 226 -> 208;
            case 227 -> 193;
            case 228 -> 98;
            case 229 -> 184;
            case 230 -> 97;
            case 231 -> 28;
            case 232 -> 47;
            case 233 -> 83;
            case 234 -> 162;
            case 235 -> 210;
            case 236 -> 117;
            case 237 -> 136;
            case 238 -> 167;
            case 239 -> 127;
            case 240 -> 45;
            case 241 -> 238;
            case 242 -> 145;
            case 243 -> 207;
            case 244 -> 139;
            case 245 -> 171;
            case 246 -> 51;
            case 247 -> 235;
            case 248 -> 67;
            case 249 -> 48;
            case 250 -> 73;
            case 251 -> 38;
            case 252 -> 20;
            case 253 -> 254;
            case 254 -> 115;
            default -> 153;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26241;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
