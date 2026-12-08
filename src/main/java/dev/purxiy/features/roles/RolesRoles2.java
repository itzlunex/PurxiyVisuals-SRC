package dev.purxiy.features.roles;

import com.mojang.authlib.GameProfile;
import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_742;
import javax.annotation.Nullable;

public final class RolesRoles2 {
   static final int j;
   static final int C;
   static final int F;
   static final int h;
   static final String O = "★";
   private static final int U;
   private static class_2561 N;
   @Nullable
   private static Object m;
   @Nullable
   private static Object o;
   @Nullable
   private static Object u;
   @Nullable
   private static Object f;
   private static final Map<RolesRoles2.Inner_d, class_2561> G;
   private static final Pattern D;
   static RolesModule J;
   private static ModuleContext M;
   private static int p;
   private static int d;
   public static boolean l;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] e;

   private RolesRoles2() {
   }

   private static RolesModule S() {
      return J;
   }

   public static class_2561 prefix() {
      long var0 = 65076557514884L;
      long var2 = var0 ^ 888536192592L;
      RolesModule var4 = S();
      if (var4.n.get() != m || var4.V.get() != o || var4.f.get() != u || var4.E.get() != f) {
         m = var4.n.get();
         o = var4.V.get();
         u = var4.f.get();
         f = var4.E.get();
         N = A(var4, var2);
         G.clear();
      }

      return N;
   }

   private static class_2561 A(RolesModule var0, long var1) {
      long var3 = var1 ^ 140542544597700L;
      class_5250 var6 = class_2561.method_43473();
      boolean var5 = false;
      RolesModule var10000 = null;
      if (!var5) {
         if (var0.n.enabled()) {
            short var10001 = 30290;
            long var10002 = 2165524850889301122L ^ var1;
            class_5250 var12 = class_2561.method_43470(Character.toString(128249));
            short var16 = 9147;
            long var10003 = 8748054033098885480L ^ var1;
            var6.method_10852(var12.method_54663(16714660));
            class_5250 var13 = class_2561.method_43470("+");
            short var17 = 28890;
            var10003 = 3272409388232546821L ^ var1;
            var6.method_10852(var13.method_54663(41727));
            var6.method_10852(w(var3));
         }

         var10000 = var0;
      }

      label48: {
         int var7 = var10000.V.index();
         int var9 = var7;
         if (!var5) {
            if (var7 > 0) {
               class_5250 var14 = class_2561.method_43470("+".repeat(var7));
               short var18 = 27747;
               long var21 = 5164878636862768831L ^ var1;
               var6.method_10852(var14.method_54663(41727));
               var6.method_10852(w(var3));
            }

            var10000 = var0;
            if (var5) {
               break label48;
            }

            var9 = ((var0.f.enabled()) ? 1 : 0);
         }

         if (var9 != 0) {
            class_5250 var15 = class_2561.method_43470("★");
            short var19 = 30822;
            long var22 = 6455471284551094972L ^ var1;
            var6.method_10852(var15.method_54663(5635925));
            var6.method_10852(w(var3));
         }

      }

      label50: {
         String var8 = var0.E.get().strip();
         boolean var11 = var5;
         if (var1 > 0L) {
            if (var5) {
               break label50;
            }

            var11 = dev.purxiy.features.roles.RolesISO885915.plain(var8).isBlank();
         }

         if (var11) {
            return var6;
         }

         var6.method_10852(dev.purxiy.features.roles.RolesISO885915.legacy(var8, class_2583.field_24360));
      }

      var6.method_10852(w(var3));
      return var6;
   }

   private static class_2561 w(long var0) {
      class_5250 var10000 = class_2561.method_43470(" ");
      short var10001 = 6824;
      long var10002 = 5206104729870148274L ^ var0;
      return var10000.method_54663(11184810);
   }

   public static boolean any() {
      return !prefix().method_10855().isEmpty();
   }

   public static class_2561 withRoles(class_2561 var0, String var1) {
      class_2561 var2 = prefix();
      if (var2.method_10855().isEmpty()) {
         return var0;
      } else {
         RolesRoles2.Inner_d var3 = new RolesRoles2.Inner_d(var0, var1);
         Object var4 = G.get(var3);
         if (var4 == null) {
            if (G.size() >= 512) {
               G.clear();
            }

            class_5250 var5 = dev.purxiy.features.roles.RolesISO885915.fromName(var0, var1);
            var4 = class_2561.method_43473().method_10852(var2).method_10852((class_2561)(var5 != null ? var5 : var0));
            G.put(var3, (class_2561)var4);
         }

         return (class_2561)var4;
      }
   }

   public static class_2561 own(class_2561 var0) {
      class_310 var1 = class_310.method_1551();
      if (!S().enabled()) {
         return var0;
      } else {
         String var2 = var1.field_1724 != null ? var1.field_1724.method_7334().name() : var1.method_1548().method_1676();
         return withRoles(var0, var2);
      }
   }

   public static void decorate(class_1297 var0, class_10017 var1) {
      if (var1.field_53337 != null) {
         var1.field_53337 = name(var0, var1.field_53337);
      }
   }

   public static class_2561 name(class_1297 var0, class_2561 var1) {
      long var2 = 44982120138262L;
      long var4 = var2 ^ 97956805550931L;
      if (var0 instanceof class_742 var6 && S().enabled()) {
         GameProfile var7 = var6.method_7334();
         return Y(var7, var6 == class_310.method_1551().field_1724, var4) ? withRoles(var1, var7.name()) : var1;
      }

      return var1;
   }

   public static class_2561 tab(class_640 var0, class_2561 var1) {
      long var2 = 34292167111665L;
      int var4 = (int)((var2 ^ 48200656759724L) >>> 48);
      long var5 = (var2 ^ 48200656759724L) << 16 >>> 16;
      long var7 = var2 ^ 121831774459572L;
      RolesModule var9 = S();
      if (var9.enabled() && var9.C.enabled()) {
         GameProfile var10 = var0.method_2966();
         return Y(var10, U((char)var4, var5, var10.id()), var7) ? withRoles(var1, var10.name()) : var1;
      } else {
         return var1;
      }
   }

   private static boolean Y(GameProfile var0, boolean var1, long var2) {
      long var4 = var2 ^ 75432770019566L;
      boolean var6 = false;
      if (!var1) {
         boolean var10000 = S().everyone();
         boolean var10001 = false;
         if (var2 > 1L) {
            if (true) {
               if (!var10000) {
                  return false;
               }

               var10000 = z(var0, var4);
            }

            var10001 = false;
         }

         return var10001 ? var10000 : var10000;
      } else {
         return true;
      }
   }

   private static boolean U(@Nullable char var0, long var1, UUID var3) {
      boolean var6 = false;
      if (var3 == null) {
         return false;
      } else {
         class_310 var7 = class_310.method_1551();
         class_634 var8 = var7.method_1562();
         return var7.field_1724 != null && var3.equals(var7.field_1724.method_5667())
            || var3.equals(var7.method_1548().method_44717())
            || var8 != null && Objects.equals(var3, var8.method_2879().id());
      }
   }

   private static boolean z(GameProfile var0, long var1) {
      boolean var3 = false;
      GameProfile var10000 = var0;
      boolean var10001 = false;
      if (var1 > 1L) {
         if (true) {
            if (var0 == null) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var1 > 0L) {
         if (!var10001) {
            if (var10000.id() == null) {
               return false;
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000.id().version() == 2) {
            return false;
         }

         var10000 = var0;
      }

      return var10000.name() != null && D.matcher(var0.name()).matches();
   }

   static void persist() {
      long var0 = 30696790726073L;

      try {
         int var4 = 659413170 + (char)-9994;
         int var5 = (int)var0;
         ModuleBridge.storeSettings("roles", J.values());
      } catch (IOException var3) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not save local Roles settings");
      }
   }

   static RolesRoles2.Inner_u nick() {
      return new RolesRoles2.Inner_u();
   }

   public static void install(RolesModule var0, ModuleContext var1) {
      J = var0;
      M = var1;
   }

   public static void metric(String var0) {
      if (M != null) {
         M.metric(var0, var0.equals("drawn") ? (double)(++p) : (double)(++d));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      dev.purxiy.features.roles.RolesRoles.remove(class_310.method_1551().field_1705.method_1743());
      G.clear();
      N = class_2561.method_43473();
      f = null;
      u = null;
      o = null;
      m = null;
      J = null;
      M = null;
   }
   static {
      long var13 = 44874401058999L;
      String[] var11 = new String[5];
      int var9 = 0;
      String var8 = "\u0013Ìâ©~ÂO\fIý~g\u0092ÂÕ\u008a/\r\u009bô\u00182?ìÞ\u0092\u0004:ÞY¸f\u001eÙ\u0015\u0005¾ü\u0080\n®\u0005;wé×2";
      int var10 = "\u0013Ìâ©~ÂO\fIý~g\u0092ÂÕ\u008a/\r\u009bô\u00182?ìÞ\u0092\u0004:ÞY¸f\u001eÙ\u0015\u0005¾ü\u0080\n®\u0005;wé×2".length();
      char var7 = '#';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var45;
            label65: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var12 = 0;
               var45 = var27;
               int _vf_len_1 = var10003;
               char[] var56;
               int var10004;
               if (var10003 <= 1) {
                  var56 = var27;
                  var10004 = var12;
               } else {
                  var45 = var27;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var56 = var27;
                  var10004 = var12;
               }

               while (true) {
                  var56[var10004] = (char)(var56[var10004] ^ switch (var12 % 7) {
                     case 0 -> 29;
                     case 1 -> 127;
                     case 2 -> 125;
                     case 3 -> 49;
                     case 4 -> 50;
                     case 5 -> 16;
                     default -> 64;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var56 = var45;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var56 = var45;
                     var10004 = var12;
                  }
               }
            }

            String var63 = new String(var45).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var63;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[5];
                     long[] var4 = new long[11];
                     int var1 = 0;
                     String var2 = "\tÒ\u000b\u001fVt£\u008aïãU\u0003gäeòº_í^;hj7úÒvÚß¸\u001aã²á¥( ú\u0094¿©ªåz:\u0007ö\u0099J\u0014Ä\u0086ysj#;s\u000f¬;ÍC\u0084&`\u0087r\u0011Û'ë";
                     int var3 = "\tÒ\u000b\u001fVt£\u008aïãU\u0003gäeòº_í^;hj7úÒvÚß¸\u001aã²á¥( ú\u0094¿©ªåz:\u0007ö\u0099J\u0014Ä\u0086ysj#;s\u000f¬;ÍC\u0084&`\u0087r\u0011Û'ë"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var34 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var34 = var1++;
                        long var51 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var67 = var51 ^ var13;
                           switch (var64) {
                              case 0:
                                 var19[var34] = var67;
                                 if (var0 >= var3) {
                                    c = var4;
                                    e = new Integer[11];
                                    short var20 = 15903;
                                    F = 5635925;
                                    short var21 = 15449;
                                    U = 512;
                                    short var22 = 25638;
                                    h = 11184810;
                                    short var23 = 8613;
                                    C = 41727;
                                    short var24 = 27806;
                                    j = 16714660;
                                    N = class_2561.method_43473();
                                    G = new HashMap<>();
                                    int var25 = -582737220 + -((char)-29850);
                                    var34 = -582737220 + -20170;
                                    int var53 = (int)var13;
                                    D = Pattern.compile("[.*!~+\\-]?[A-Za-z0-9_]{2,16}|[.*!~+\\-][A-Za-z0-9_][A-Za-z0-9_ ]{0,14}[A-Za-z0-9_]");
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var34] = var67;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ÈºWD-q\f¯\u0012fhdòÎ&\u0018";
                                 var3 = "ÈºWD-q\f¯\u0012fhdòÎ&\u0018".length();
                                 var0 = 0;
                           }

                           int var36 = var0;
                           var0 += 8;
                           var5 = var2.substring(var36, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var34 = var1++;
                           var51 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var63;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\nÿPÏÏ\u000ea\u0093\u0090\u009d°\u0099M\u0093Âÿü½JëÏÅ¶µó3\r£\u009f\"¨Q`õÈª\u0095MYÕÖÓ©~\u001eú5\u0014Oäl¥\\è3\u0007\u00808¹k¤\u0093\u0097¶¥ñ\u009cÌ\u0087Íý\u0093\u0094Gd£e\u0012){ô3\u0006\u000f\u0003O¿Óßµ=gíäRÜû}¦¯\u0088\u001a\u009d)^\u0012jCóo\u0006ä]";
                  var10 = "\nÿPÏÏ\u000ea\u0093\u0090\u009d°\u0099M\u0093Âÿü½JëÏÅ¶µó3\r£\u009f\"¨Q`õÈª\u0095MYÕÖÓ©~\u001eú5\u0014Oäl¥\\è3\u0007\u00808¹k¤\u0093\u0097¶¥ñ\u009cÌ\u0087Íý\u0093\u0094Gd£e\u0012){ô3\u0006\u000f\u0003O¿Óßµ=gíäRÜû}¦¯\u0088\u001a\u009d)^\u0012jCóo\u0006ä]"
                     .length();
                  var7 = 31;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static record Inner_d(class_2561 V, String B) {
      public class_2561 name() {
         return this.V;
      }

      public String player() {
         return this.B;
      }
   }

   static final class Inner_u {
      final BooleanSetting p;
      final StringSetting S;
      private static final String[] a;
      private static final String[] b;

      Inner_u() {
         super();

         long var1 = 60578126784106L;

         int var10000 = -1907985990 + -((char)-32704);
         int var10001 = -1907985990 + -((char)-9534);
         int var10002 = (int)var1;
         Map<String, String> var3 = ModuleBridge.readSettings("nick_hider");
         int var10003 = -1907985990 + -((char)-32694);
         int var10004 = 1907985990 + (char)-25152;
         var10004 = -1907985990 + -((char)-32707);
         this.p = new BooleanSetting("hide_own", "Hide own", null, Boolean.parseBoolean(var3.getOrDefault("hide_own", "true")));
         var10003 = -1907985990 + -((char)-32705);
         var10004 = 1907985990 + (char)-12682;
         var10004 = -1907985990 + -((char)-32703);
         this.S = new StringSetting("nickname", "Nickname", null, var3.getOrDefault("nickname", "Purxiy"), 64);
      }

      boolean enabled() {
         long var1 = 73977259091458L;
         int var10000 = -742380480 - -17623;
         int var10001 = -742380480 + -10491;
         int var10002 = (int)var1;
         return ModuleBridge.enabled("nick_hider");
      }

      void setEnabled(boolean var1) {
         long var2 = 53196858067582L;
         this.persist();
         int var10000 = 606854100 - 15977;
         int var10001 = 606854100 + 4965;
         int var10002 = (int)var2;
         ModuleBridge.requestEnabled("nick_hider", var1);
      }

      void persist() {
         long var1 = 102352435280667L;

         try {
            int var10000 = 930334860 + (char)-23678;
            int var5 = 930334860 + 21968;
            int var7 = (int)var1;
            var5 = 930334860 + (char)-23679;
            var7 = -930334860 + -((char)-25374);
            int var10 = (int)var1;
            String var9 = Boolean.toString(this.p.enabled());
            var10 = 930334860 + (char)-23689;
            int var10004 = -930334860 + -21453;
            ModuleBridge.mergeSettings("nick_hider", Map.of("hide_own", var9, "nickname", this.S.get()), true);
         } catch (IOException var4) {
            int var10001 = 930334860 + (char)-23677;
            int var10002 = 930334860 + (char)-18886;
            int var10003 = (int)var1;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not save nickname settings");
         }
      }
      static {
         _vf_static: {
         String[] var5 = new String[11];
         int var3 = 0;
         String var2 = "\u009cxãks-IrQd\bSµ\u001aÒ}\u0013\u009b\u009c\u0006\u0015?:\u000fMÁ\b\u001eÒ\u0097>Ì\u008e\u00ad/ zë¡ØÔôæ\u0003Rr\u0088TTXÄõe5Üé\u0006%±ôÇ\u0080¿W²'Å\u007f\n\u0088´aò#\u001eC\u0014\u0010¨\bZÆú²·ÞÏá\bìp\bd\u0096\u0004{º\b_¹\u009bSM#\u009d\u009a";
         int var4 = "\u009cxãks-IrQd\bSµ\u001aÒ}\u0013\u009b\u009c\u0006\u0015?:\u000fMÁ\b\u001eÒ\u0097>Ì\u008e\u00ad/ zë¡ØÔôæ\u0003Rr\u0088TTXÄõe5Üé\u0006%±ôÇ\u0080¿W²'Å\u007f\n\u0088´aò#\u001eC\u0014\u0010¨\bZÆú²·ÞÏá\bìp\bd\u0096\u0004{º\b_¹\u009bSM#\u009d\u009a"
            .length();
         char var1 = '\n';
         int var8 = -1;

         label52:
         while (true) {
            String var10000 = var2.substring(++var8, var8 + var1);
            int var10001 = -1;

            while (true) {
               char[] var20;
               label47: {
                  char[] var11 = var10000.toCharArray();
                  int var10003 = var11.length;
                  int var6 = 0;
                  var20 = var11;
                  int _vf_len_2 = var10003;
                  char[] var28;
                  int var10004;
                  if (var10003 <= 1) {
                     var28 = var11;
                     var10004 = var6;
                  } else {
                     var20 = var11;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label47;
                     }

                     var28 = var11;
                     var10004 = var6;
                  }

                  while (true) {
                     var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                        case 0 -> 23;
                        case 1 -> 82;
                        case 2 -> 82;
                        case 3 -> 1;
                        case 4 -> 21;
                        case 5 -> 14;
                        default -> 88;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var28 = var20;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var28 = var20;
                        var10004 = var6;
                     }
                  }
               }

               String var35 = new String(var20).intern();
               switch (var10001) {
                  case 0:
                     var5[var3++] = var35;
                     if ((var8 += var1) >= var4) {
                        a = var5;
                        b = new String[11];
                        break _vf_static;
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var35;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "Eá\u0097.\bÄ¢)>ÍO\u0080Ó";
                     var4 = "Eá\u0097.\bÄ¢)>ÍO\u0080Ó".length();
                     var1 = 4;
                     var8 = -1;
               }

               var10000 = var2.substring(++var8, var8 + var1);
               var10001 = 0;
            }
         }
      
         }
      }

   }
}
