package dev.purxiy.features.skins3d;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1113.class_1114;
import javax.annotation.Nullable;

public final class Skins3dSounds2 {
   private static final class_3414 J;
   private static final Skins3dISO885917 v;
   @Nullable
   private static class_746 U;
   @Nullable
   private static class_638 l;
   @Nullable
   private static class_1113 s;
   private static int f;
   private static long K;
   private static final String[] a;
   private static final String[] b;

   private Skins3dSounds2() {
   }

   public static void tick(class_310 var0) {
      Skins3DModule var3 = Skins3dDrawn.h;
      if (var3.enabled()
         && var3.preset() == SkinPreset.I
         && var3.E.enabled()
         && !(var3.x.floatValue() <= 0.001F)
         && var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && SkinPreset.I.texture().equals(var0.field_1724.method_52814().comp_1626().comp_3627())) {
         if (U != var0.field_1724 || l != var0.field_1687) {
            stop(var0);
            U = var0.field_1724;
            l = var0.field_1687;
         }

         if (!var0.method_1493() && var0.field_1755 == null) {
            int var4 = U.method_31549().field_7477 ? 20 : U.method_7344().method_7586();
            long var5 = System.nanoTime();
            if (v.tick(var4) && (K == 0L || var5 - K >= 20000000000L)) {
               s = new class_1109(
                  J.comp_3319(),
                  class_3419.field_15248,
                  var3.x.floatValue(),
                  1.0F,
                  class_1113.method_43221(),
                  false,
                  0,
                  class_1114.field_5478,
                  0.0,
                  0.0,
                  0.0,
                  true
               );
               var0.method_1483().method_4873(s);
               K = var5;
               f++;
               if (Boolean.getBoolean("purxiy.dev")) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("UwU voice: played #{} (food={}, hungry={})", new Object[]{f, var4, var4 <= 6});
               }
            }
         }
      } else {
         stop(var0);
      }
   }

   public static float sincePlayed() {
      return K != 0L && U != null ? (float)(System.nanoTime() - K) / 1.0E9F : -1.0F;
   }

   public static void stop(class_310 var0) {
      if (s != null) {
         var0.method_1483().method_4870(s);
         s = null;
      }

      v.reset();
      U = null;
      l = null;
   }
   static {
      long var7 = 78367124464896L;
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "à-Â\u0096ÁQPø9)Ò\n¬º3¯\u009dèÈ\u00869ä*eß¬\u0019²{\u0096']{\u0019Ìx\u0097>t_<\u008eËúä\u000btxåú\u0012e\u000b>È¨[\u000f~\u009e\u0097\u0089qÅ\u0002";
      int var4 = "à-Â\u0096ÁQPø9)Ò\n¬º3¯\u009dèÈ\u00869ä*eß¬\u0019²{\u0096']{\u0019Ìx\u0097>t_<\u008eËúä\u000btxåú\u0012e\u000b>È¨[\u000f~\u009e\u0097\u0089qÅ\u0002"
         .length();
      char var1 = 11;
      int var0 = -1;

      while (true) {
         char[] var19;
         label38: {
            char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10003 = var10001.length;
            int var6 = 0;
            var19 = var10001;
            int var12 = var10003;
            char[] var27;
            int var10004;
            if (var10003 <= 1) {
               var27 = var10001;
               var10004 = var6;
            } else {
               var19 = var10001;
               var12 = var10003;
               if (var10003 <= var6) {
                  break label38;
               }

               var27 = var10001;
               var10004 = var6;
            }

            while (true) {
               var27[var10004] = (char)(var27[var10004] ^ switch (var6 % 7) {
                  case 0 -> 38;
                  case 1 -> 1;
                  case 2 -> 110;
                  case 3 -> 123;
                  case 4 -> 99;
                  case 5 -> 124;
                  default -> 125;
               });
               var6++;
               if (var12 == 0) {
                  var10004 = var12;
                  var27 = var19;
               } else {
                  if (var12 <= var6) {
                     break;
                  }

                  var27 = var19;
                  var10004 = var6;
               }
            }
         }

         String var34 = new String(var19).intern();
         int var16 = -1;
         var5[var3++] = var34;
         if ((var0 += var1) >= var4) {
            a = var5;
            b = new String[3];
            var16 = 1151187810 - 11210;
            int var24 = (int)var7;
            J = class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("skins3d.uwu"));
            v = new Skins3dISO885917(ThreadLocalRandom.current());
            break;
         }

         var1 = var2.charAt(var0);
      }
   }

}
