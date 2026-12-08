package dev.purxiy.features.hitsplash;

import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_1109;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_746;
import javax.annotation.Nullable;

final class HitsplashSounds {
   private static final class_5819 T;
   private final Supplier<List<HitsplashSounds.j>> h;
   private final Supplier<Float> U;
   final List<HitsplashSounds.x> a;
   @Nullable
   private final Consumer<class_746> J;
   private final Supplier<String> F;
   private static final String[] b;
   private static final String[] c;

   private HitsplashSounds(Supplier<List<HitsplashSounds.j>> var1, Supplier<Float> var2, List<HitsplashSounds.x> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.h = var1;
      this.U = var2;
      this.a = var3;
      this.J = var4;
      this.F = var5;
   }

   List<HitsplashSounds.j> timeline() {
      return this.h.get();
   }

   float length() {
      return this.U.get();
   }

   @Nullable
   String note() {
      return this.F.get();
   }

   void closed(class_746 var1) {
      if (this.J != null) {
         this.J.accept(var1);
      }
   }

   private static void V(long var0) {
      if (!dev.purxiy.features.hitsplash.HitsplashHelper_C.moved()) {
         dev.purxiy.features.hitsplash.HitsplashHelper_C.overlook(26.0F, 1.55F);
      }
   }

   private static void K(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + T.method_43057() * 0.1F, T, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 I(class_746 var0, double var1, double var3) {
      class_243 var5 = dev.purxiy.features.hitsplash.HitsplashHelper_C.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static void K(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + T.method_43057() * 0.1F,
               T,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   private static HitsplashSounds J(long var0) {
      Consumer<net.minecraft.class_746> var2 = var0x -> {
         hit(var0x, false);
         dev.purxiy.features.hitsplash.HitsplashDrawFailures.previewHit(var0x, from(var0x), false);
      };
      Consumer<net.minecraft.class_746> var3 = var0x -> {
         hit(var0x, true);
         dev.purxiy.features.hitsplash.HitsplashDrawFailures.previewHit(var0x, from(var0x), true);
      };
      Consumer<net.minecraft.class_746> var4 = var0x -> {
         hit(var0x, true);
         dev.purxiy.features.hitsplash.HitsplashDrawFailures.previewKill(var0x, from(var0x));
      };
      HitsplashSounds.j var10000 = new HitsplashSounds.j(0.0F, "Hit", var2);
      HitsplashSounds.j var10001 = new HitsplashSounds.j(0.45F, "Hit", var2);
      HitsplashSounds.j var10002 = new HitsplashSounds.j(0.9F, "Critical", var3);
      List var5 = List.of(var10000, var10001, var10002, new HitsplashSounds.j(1.6F, "Kill", var4));
      int var9 = 1244378580 - 13470;
      HitsplashSounds.x var7 = new HitsplashSounds.x("Hit", "swords", var2);
      HitsplashSounds.x var8 = new HitsplashSounds.x("Critical", "sparkle", var3);
      HitsplashSounds.x var10 = new HitsplashSounds.x("Kill", "skull", var4);
      List var6 = List.of(var7, var8, var10, new HitsplashSounds.x("Clear", "eraser", var0x -> dev.purxiy.features.hitsplash.HitsplashDrawFailures.clear()));
      return new HitsplashSounds(() -> var5, () -> 2.6F, var6, null, () -> null);
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = dev.purxiy.features.hitsplash.HitsplashHelper_C.position();
      return new class_243(var1.field_1352, var0.method_23318() + (double)var0.method_17682() * 0.7, var1.field_1350);
   }

   static void hit(class_746 var0, boolean var1) {
      var0.field_6254 = 10;
      var0.field_6235 = 10;
      class_3414 var2 = var1 ? class_3417.field_15016 : class_3417.field_14840;
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var2,
               class_3419.field_15248,
               0.5F,
               0.95F + T.method_43057() * 0.1F,
               T,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static HitsplashSounds of(FeatureModule var0) {
      long var1 = 113161852254935L;
      long var3 = var1 ^ 53314399333490L;
      return J(var3);
   }
   static {
      String[] var5 = new String[11];
      int var3 = 0;
      String var2 = "\u000fLE\u009c\u0003Ü\u0088D\u0005æEx\u00150\u0006k\u0095/ÀI¨\b\u0091\u008c\u009aäúÚ\u0084)\u0006>Å_n\u0089]\u0007\u0097ÇdÉ.¶X\u0005&\u0004F×û\u0004VPn\u001f";
      int var4 = "\u000fLE\u009c\u0003Ü\u0088D\u0005æEx\u00150\u0006k\u0095/ÀI¨\b\u0091\u008c\u009aäúÚ\u0084)\u0006>Å_n\u0089]\u0007\u0097ÇdÉ.¶X\u0005&\u0004F×û\u0004VPn\u001f"
         .length();
      char var1 = 4;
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
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 63;
                     case 1 -> 66;
                     case 2 -> 13;
                     case 3 -> 117;
                     case 4 -> 37;
                     case 5 -> 113;
                     default -> 90;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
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
                     b = var5;
                     c = new String[11];
                     T = class_5819.method_43047();
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "kÛÅ\u000e\u0011\u0087ù\u0082\u0003*H\u009a";
                  var4 = "kÛÅ\u000e\u0011\u0087ù\u0082\u0003*H\u009a".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   static record j(float C, String I, Consumer<class_746> v) {
      public float at() {
         return this.C;
      }

      public String label() {
         return this.I;
      }

      public Consumer<class_746> action() {
         return this.v;
      }
   }

   static record x(String q, String U, Consumer<class_746> i) {
      public String label() {
         return this.q;
      }

      public String icon() {
         return this.U;
      }

      public Consumer<class_746> action() {
         return this.i;
      }
   }
}
