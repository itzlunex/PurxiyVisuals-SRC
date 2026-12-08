package dev.purxiy.features.wings;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_922;

public final class WingsHelper_Q {
   private static final class_1921 H;
   private static final class_1921 p;
   private static final class_1921 q;
   private static final String a;

   public static void draw(class_591 var0, class_4587 var1, class_11659 var2, int var3, class_10055 var4, float var5, float var6) {
      if (WingsDrawn.wears(var4) && WingsPurxiyWingFeathers.ready()) {
         WingsISO885912.Inner_r var9 = WingsDrawn.update(var4);
         if (var9.E != 0) {
            int var10 = class_922.method_23622(var4, 0.0F);
            var1.method_22903();
            var0.method_63512().method_22703(var1);
            var0.field_3391.method_22703(var1);
            var2.method_73483(var1, H, (var3x, var4x) -> var9.emit(var3x, var4x, var3, var10));
            if (var9.D) {
               class_1921 var11 = WingsDrawn.shown().e ? q : p;
               var2.method_73483(var1, var11, (var2x, var3x) -> var9.emitLight(var2x, var3x, var3));
            }

            var1.method_22909();
            WingsDrawn.metric(a);
         }
      }
   }
   static {
      _vf_static: {
      char[] var10001 = "\u0004xits".toCharArray();
      int var10003 = var10001.length;
      int var0 = 0;
      char[] var10 = var10001;
      int var3 = var10003;
      char[] var16;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var16 = var10001;
         var10004 = var0;
         var10005 = var10001[var0];
         switch (var0 % 7) {
            case 0:
               var10006 = 96;
               break;
            case 1:
               var10006 = 10;
               break;
            case 2:
               var10006 = 8;
               break;
            case 3:
               var10006 = 3;
               break;
            case 4:
               var10006 = 29;
               break;
            case 5:
               var10006 = 79;
               break;
            default:
               var10006 = 11;
         }
      } else {
         var10 = var10001;
         var3 = var10003;
         if (var10003 <= var0) {
            String var24 = new String(var10001).intern();
            byte var8 = -1;
            a = var24;
            H = class_12249.method_75998(WingsPurxiyWingFeathers.c);
            p = class_12249.method_76014(WingsPurxiyWingFeathers.a);
            q = class_12249.method_76014(WingsPurxiyWingFeathers.c);
            break _vf_static;
         }

         var16 = var10001;
         var10004 = var0;
         var10005 = var10001[var0];
         switch (var0 % 7) {
            case 0:
               var10006 = 96;
               break;
            case 1:
               var10006 = 10;
               break;
            case 2:
               var10006 = 8;
               break;
            case 3:
               var10006 = 3;
               break;
            case 4:
               var10006 = 29;
               break;
            case 5:
               var10006 = 79;
               break;
            default:
               var10006 = 11;
         }
      }

      while (true) {
         var16[var10004] = (char)(var10005 ^ var10006);
         var0++;
         if (var3 == 0) {
            var10004 = var3;
            var16 = var10;
            var10005 = var10[var3];
            switch (var0 % 7) {
               case 0:
                  var10006 = 96;
                  break;
               case 1:
                  var10006 = 10;
                  break;
               case 2:
                  var10006 = 8;
                  break;
               case 3:
                  var10006 = 3;
                  break;
               case 4:
                  var10006 = 29;
                  break;
               case 5:
                  var10006 = 79;
                  break;
               default:
                  var10006 = 11;
            }
         } else {
            if (var3 <= var0) {
               String var23 = new String(var10).intern();
               byte var7 = -1;
               a = var23;
               H = class_12249.method_75998(WingsPurxiyWingFeathers.c);
               p = class_12249.method_76014(WingsPurxiyWingFeathers.a);
               q = class_12249.method_76014(WingsPurxiyWingFeathers.c);
               break _vf_static;
            }

            var16 = var10;
            var10004 = var0;
            var10005 = var10[var0];
            switch (var0 % 7) {
               case 0:
                  var10006 = 96;
                  break;
               case 1:
                  var10006 = 10;
                  break;
               case 2:
                  var10006 = 8;
                  break;
               case 3:
                  var10006 = 3;
                  break;
               case 4:
                  var10006 = 29;
                  break;
               case 5:
                  var10006 = 79;
                  break;
               default:
                  var10006 = 11;
            }
         }
      }
   
      }
   }
}
