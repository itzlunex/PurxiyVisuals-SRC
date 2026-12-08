package dev.purxiy.features.wings;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_YX;
import net.minecraft.class_10055;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_4050;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class WingsDrawn {
   private static final WingsHelper_C B;
   private static final WingsISO885912.Inner_r K;
   private static final Vector3f L;
   @Nullable
   private static WingDesign g;
   private static long Y;
   private static boolean A;
   @Nullable
   private static WingDesign k;
   static WingsModule e;
   private static ModuleContext R;
   private static int N;
   private static int n;
   public static boolean U;
   private static final String[] a;
   private static final String[] b;

   private WingsDrawn() {
   }

   public static WingsModule module() {
      return e;
   }

   public static boolean wears(class_10055 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return module().enabled()
         && var1 != null
         && var0.field_53528 == var1.method_5628()
         && !var0.field_53333
         && !var0.field_53542
         && !var0.method_62613(class_4050.field_18078)
         && !MixinListener_YX.inClosedCabin(var0);
   }

   public static boolean hidesElytra(class_10055 var0) {
      return module().m.enabled() && wears(var0);
   }

   public static WingDesign shown() {
      if (k != null) {
         return k;
      } else {
         return g != null && System.nanoTime() < Y ? g : module().selected();
      }
   }

   public static void tryOn(@Nullable WingDesign var0) {
      g = var0;
      Y = System.nanoTime() + 400000000L;
   }

   public static WingsHelper_C rig() {
      return B;
   }

   static WingsISO885912.Inner_r update(class_10055 var0) {
      long var1 = 68808675784557L;
      long var3 = var1 ^ 46421888730420L;
      WingsModule var5 = module();
      WingDesign var6 = shown();
      boolean var7 = B.update(
         var0, class_310.method_1551().field_1687 == null ? null : class_310.method_1551().field_1687.method_8469(var0.field_53528), var5, var6.w
      );
      if (!var7 && A) {
         return K;
      } else {
         A = true;
         K.clear();
         int var8 = var5.p.get();
         float var9 = var5.k.get().floatValue();
         float var10 = B.time();
         boolean var11 = T(var3, var0.field_53418);
         boolean var12 = var0.field_53532 && var0.field_53520 != null && var0.field_53520.comp_1627() != null && !var11;
         L.set(1.7F, 2.6F, 2.2F + (var11 ? 1.05F : 0.0F) + (var12 ? 0.9F : 0.0F));
         float var13 = var0.field_53411 ? var0.method_64259() : 0.0F;
         K.lightFrom(0.0F, -0.9F * (1.0F - var13), 0.9F * var13);
         WingsISO885912.build(K, B.e, true, L, var6, var8, var9, var10);
         L.z += 0.15F;
         WingsISO885912.build(K, B.l, false, L, var6, var8, var9, var10);
         return K;
      }
   }

   private static boolean T(long var0, class_1799 var2) {
      class_10192 var4 = (class_10192)var2.method_58694(class_9334.field_54196);
      boolean var3 = false;
      class_10192 var10000 = var4;
      if (!var3) {
         if (var4 == null) {
            return false;
         }

         var10000 = var4;
      }

      if (var10000.comp_3174() == class_1304.field_6174) {
         class_1799 var5 = var2;
         if (!var3) {
            if (var2.method_31574(class_1802.field_8833)) {
               return false;
            }

            var5 = var2;
         }

         boolean var6 = var5.method_57826(class_9334.field_54197);
         if (var3) {
            return var6;
         }

         if (!var6) {
            return true;
         }
      }

      return false;
   }

   public static void preview(WingsHelper_C.k var0, float var1) {
      B.act(var0, var1);
   }

   public static void install(WingsModule var0, ModuleContext var1) {
      e = var0;
      R = var1;
   }

   public static void metric(String var0) {
      if (R != null) {
         R.metric(var0, var0.equals("drawn") ? (double)(++N) : (double)(++n));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      dev.purxiy.features.wings.WingsPurxiyWingFeathers.release();
      K.clear();
      g = null;
      k = null;
      A = false;
      e = null;
      R = null;
   }
   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "\fH÷À¼\u001f\u009eðãrE}Q¶j\u0018³Õé{\u001d\u001e&Ýí#Z\u0097øÞf¢{ð\u001a´9";
      int var4 = "\fH÷À¼\u001f\u009eðãrE}Q¶j\u0018³Õé{\u001d\u001e&Ýí#Z\u0097øÞf¢{ð\u001a´9".length();
      char var1 = 5;
      int var0 = -1;

      while (true) {
         char[] var16;
         label38: {
            char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10003 = var10001.length;
            int var6 = 0;
            var16 = var10001;
            int var10 = var10003;
            char[] var23;
            int var10004;
            if (var10003 <= 1) {
               var23 = var10001;
               var10004 = var6;
            } else {
               var16 = var10001;
               var10 = var10003;
               if (var10003 <= var6) {
                  break label38;
               }

               var23 = var10001;
               var10004 = var6;
            }

            while (true) {
               var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                  case 0 -> 55;
                  case 1 -> 110;
                  case 2 -> 25;
                  case 3 -> 79;
                  case 4 -> 66;
                  case 5 -> 27;
                  default -> 47;
               });
               var6++;
               if (var10 == 0) {
                  var10004 = var10;
                  var23 = var16;
               } else {
                  if (var10 <= var6) {
                     break;
                  }

                  var23 = var16;
                  var10004 = var6;
               }
            }
         }

         String var30 = new String(var16).intern();
         byte var14 = -1;
         var5[var3++] = var30;
         if ((var0 += var1) >= var4) {
            a = var5;
            b = new String[2];
            B = new WingsHelper_C();
            K = new WingsISO885912.Inner_r();
            L = new Vector3f();
            break;
         }

         var1 = var2.charAt(var0);
      }
   }

}
