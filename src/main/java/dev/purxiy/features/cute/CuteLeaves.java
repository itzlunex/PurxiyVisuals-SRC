package dev.purxiy.features.cute;

import dev.purxiy.loader.api.ModuleContext;
import java.util.List;
import net.minecraft.class_11890;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_310;
import net.minecraft.class_5819;

public final class CuteLeaves {
   private static volatile CuteLeaves.t E;
   private static CuteLeaves.t f;
   private static int h;
   private static int I;
   static CuteWorldModule r;
   private static ModuleContext q;
   private static int x;
   private static int p;
   private static final String[] a;
   private static final String[] b;

   private CuteLeaves() {
   }

   public static void tick(class_310 var0) {
      int var0x = 0;
      long var1 = 42358294974442L;
      long var10001 = var1 ^ 107735144850706L;
      int var3 = (int)((var1 ^ 107735144850706L) >>> 48);
      int var4 = (int)((var1 ^ 107735144850706L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      dev.purxiy.features.cute.CuteISO88591.tick(var0);
      CuteWorldModule var6 = r;
      CuteLeaves.t var7 = new CuteLeaves.t(var6.enabled() && var6.L.get(), var6.O.get());
      if (!var7.equals(f)) {
         f = var7;
         h = 4;
      }

      if (h > 0 && --h == 0 && !E.equals(f)) {
         E = f;
         if (var0.field_1687 != null) {
            var0.field_1769.method_3279();
         }
      }

      if (var6.enabled() && var6.N.get() && var0.field_1687 != null && var0.field_1724 != null && !var0.method_1493()) {
         I++;
         int var8 = Math.max(5, (int)(18.0 - 12.0 * var6.R.get()));
         if (I % var8 == 0) {
            class_5819 var9 = var0.field_1687.field_9229;
            List var10 = var0.field_1687.method_8390(class_1309.class, var0.field_1724.method_5829().method_1014(12.0), var5x -> {
               long var6x = (long)var0x << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48;
               boolean var8x = false;
               if (var5x.method_5805()) {
                  Object var10000 = var5x;
                  boolean var10001x = false;
                  if (var5 >= 0) {
                     if (true) {
                        if (var5x.method_5767()) {
                           return false;
                        }

                        var10000 = var5x;
                     }

                     var10001x = false;
                  }

                  if (var0x >= 0) {
                     if (!var10001x) {
                        if (var10000 instanceof net.minecraft.class_1657 varP && varP.method_7325()) {
                           return false;
                        }

                        var10000 = var5x;
                     }

                     var10001x = false;
                  }

                  if (var0x >= 0) {
                     if (!var10001x) {
                        if (var10000 instanceof class_1531) {
                           return false;
                        }

                        var10000 = var5x;
                     }

                     var10001x = false;
                  }

                  label59: {
                     if (!var10001x) {
                        if (var10000 instanceof class_11890) {
                           var10000 = var6.f.get();
                           break label59;
                        }

                        var10000 = var6.e.get();
                     }

                     var10000 = (Boolean)var10000;
                  }

                  if ((Boolean)var10000 && (var5x != var0.field_1724 || !var0.field_1690.method_31044().method_31034())) {
                     return true;
                  }
               }

               return false;
            });
            if (!var10.isEmpty()) {
               class_1309 var11 = (class_1309)var10.get(var9.method_43048(var10.size()));
               if (var0.field_1724.method_6057(var11)) {
                  var0.field_1687
                     .method_8406(
                        class_2398.field_11201,
                        var11.method_23317() + (var9.method_43058() - 0.5) * (double)var11.method_17681(),
                        var11.method_23318() + (double)var11.method_17682() + 0.2,
                        var11.method_23321() + (var9.method_43058() - 0.5) * (double)var11.method_17681(),
                        0.0,
                        0.015,
                        0.0
                     );
               }
            }

            for (int var19 = 0; var19 < 2; var19++) {
               double var12 = var0.field_1724.method_23317() + (var9.method_43058() - 0.5) * 16.0;
               double var14 = var0.field_1724.method_23318() + var9.method_43058() * 4.0;
               double var16 = var0.field_1724.method_23321() + (var9.method_43058() - 0.5) * 16.0;
               class_2338 var18 = class_2338.method_49637(var12, var14, var16);
               if (var0.field_1687.method_22347(var18)) {
                  var0.field_1687.method_8406(var19 == 0 ? class_2398.field_43379 : class_2398.field_11207, var12, var14, var16, 0.0, 0.0, 0.0);
               }
            }
         }
      }
   }

   public static int nature(int var0, String var1) {
      int var10000 = 0;
      long var2 = 112699095635041L;
      CuteLeaves.t var4 = E;
      if (!var4.y) {
         return var0;
      } else {
         byte var7 = -1;
         switch (var1.hashCode()) {
            case -1106736996:
               int var18 = -846187920 + -30630;
               int var31 = -846187920 + -((char)-29746);
               int var44 = (int)var2;
               if (var1.equals("leaves")) {
                  var7 = 2;
               }
               break;
            case 98615734:
               int var17 = -846187920 + -30640;
               int var30 = -846187920 + -19006;
               int var43 = (int)var2;
               if (var1.equals("grass")) {
                  var7 = 0;
               }
               break;
            case 112903447:
               if (var1.equals("water")) {
                  var7 = 1;
               }
         }

         int var10000_1 = switch (var7) {
            case 0 -> {
               String var13 = var4.b;
               switch (var13) {
                  case "Peach":
                     yield -2890341;
                  case "Lavender":
                     yield -4601379;
                  default:
                     yield -4923458;
               }
            }
            case 1 -> {
               String var12 = var4.b;
               switch (var12) {
                  case "Peach":
                     yield -7217955;
                  case "Lavender":
                     yield -5001749;
                  default:
                     yield -6631444;
               }
            }
            case 2 -> {
               String var11 = var4.b;
               switch (var11) {
                  case "Peach":
                     yield -16234;
                  case "Lavender":
                     yield -3104262;
                  default:
                     yield -24108;
               }
            }
            default -> {
               String var8 = var4.b;
               yield switch (var8) {
                  case "Peach":
                     yield -666429;
                  case "Lavender":
                     yield -2964241;
                  default:
                     yield -864545;
               };
            }
         };

         int var5 = var10000;
         int var27 = -846187920 + -30638;
         int var40 = 846187920 + 17572;
         int var53 = (int)var2;
         if (!var1.equals("sky")) {
            var27 = -846187920 + -30629;
            var40 = -846187920 + -28581;
            var53 = (int)var2;
            if (!var1.equals("fog")) {
               var27 = -846187920 + -30631;
               var40 = -846187920 + -31004;
               var53 = (int)var2;
               if (!var1.equals("cloud")) {
                  var53 = -846187920 + -30627;
                  int var58 = -846187920 + -23065;
                  int var59 = (int)var2;
                  return dev.purxiy.features.cute.CuteHappy.mix(var0, var5, var1.equals("leaves") ? 0.95 : 0.65);
               }
            }
         }

         double var6 = (double)Math.max(var0 >> 16 & 0xFF, Math.max(var0 >> 8 & 0xFF, var0 & 0xFF)) / 255.0;
         var5 = dev.purxiy.features.cute.CuteHappy.mix(-16777216, var5, var6);
         var53 = -846187920 + -30633;
         return dev.purxiy.features.cute.CuteHappy.mix(var0, var5, var1.equals("cloud") ? 0.4 : 0.32);
      }
   }

   public static void install(CuteWorldModule var0, ModuleContext var1) {
      r = var0;
      q = var1;
   }

   public static void metric(String var0) {
      if (q != null) {
         q.metric(var0, var0.equals("drawn") ? (double)(++x) : (double)(++p));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      dev.purxiy.features.cute.CuteISO88591.close();
      E = new CuteLeaves.t(false, "Sakura");
      f = E;
      if (class_310.method_1551().field_1687 != null) {
         class_310.method_1551().field_1769.method_3279();
      }

      r = null;
      q = null;
   }
   static {
      long var7 = 3081508751736L;
      String[] var5 = new String[16];
      int var3 = 0;
      String var2 = "~ryIU£\bðËInñPÞ\u001d\u0005ut*%\u00ad\u0005\u0091Lí\u001c\u0096\u0006×*LBóÂ\u0005\f¦\u008f¤Á\u0005ê\u00160¶+\u0003\u0000Ï\u0080\u0006»À\u0013\u0098Dè\u0005\u0081ÖïOÖ\b»¡ #Üù{(\u001fóyUþü.'\u0005åuÿ\u0017¢b\u00ad|+,#ßÂÑª\r\u0091·G\u0013D\u0089é\u0005´§\u0012_ª\u0005ÔS\u0093}ô";
      int var4 = "~ryIU£\bðËInñPÞ\u001d\u0005ut*%\u00ad\u0005\u0091Lí\u001c\u0096\u0006×*LBóÂ\u0005\f¦\u008f¤Á\u0005ê\u00160¶+\u0003\u0000Ï\u0080\u0006»À\u0013\u0098Dè\u0005\u0081ÖïOÖ\b»¡ #Üù{(\u001fóyUþü.'\u0005åuÿ\u0017¢b\u00ad|+,#ßÂÑª\r\u0091·G\u0013D\u0089é\u0005´§\u0012_ª\u0005ÔS\u0093}ô"
         .length();
      char var1 = 6;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var22;
            label47: {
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
                     break label47;
                  }

                  var30 = var13;
                  var10004 = var6;
               }

               while (true) {
                  var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                     case 0 -> 102;
                     case 1 -> 34;
                     case 2 -> 40;
                     case 3 -> 123;
                     case 4 -> 11;
                     case 5 -> 95;
                     default -> 71;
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
                  var5[var3++] = var37;
                  if ((var10 += var1) >= var4) {
                     a = var5;
                     b = new String[16];
                     int var38 = 2017167300 + (char)-8168;
                     int var39 = -2017167300 + -((char)-9626);
                     int var40 = (int)var7;
                     E = new CuteLeaves.t(false, "Sakura");
                     f = E;
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[16];
                     E = new CuteLeaves.t(false, "Sakura");
                     f = E;
                     break label52;
                  }
                  var5[var3++] = var37;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "\u0092³{\u0006©\u0015Q\"\f¿";
                  var4 = "\u0092³{\u0006©\u0015Q\"\f¿".length();
                  var1 = 3;
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

   private static record t(boolean y, String b) {
      public boolean enabled() {
         return this.y;
      }

      public String palette() {
         return this.b;
      }
   }
}
