package dev.purxiy.features.auras;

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

final class AurasSounds {
   private static final class_5819 u;
   private final Supplier<List<AurasSounds.f>> k;
   private final Supplier<Float> F;
   final List<AurasSounds.c> H;
   @Nullable
   private final Consumer<class_746> m;
   private final Supplier<String> G;
   private static final String[] a;
   private static final String[] b;

   private AurasSounds(Supplier<List<AurasSounds.f>> var1, Supplier<Float> var2, List<AurasSounds.c> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.k = var1;
      this.F = var2;
      this.H = var3;
      this.m = var4;
      this.G = var5;
   }

   List<AurasSounds.f> timeline() {
      return this.k.get();
   }

   float length() {
      return this.F.get();
   }

   @Nullable
   String note() {
      return this.G.get();
   }

   void closed(class_746 var1) {
      if (this.m != null) {
         this.m.accept(var1);
      }
   }

   private static void O(long var0) {
      if (!AurasHelper_H.moved()) {
         AurasHelper_H.overlook(26.0F, 1.55F);
      }
   }

   private static void r(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + u.method_43057() * 0.1F, u, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 c(class_746 var0, double var1, double var3) {
      class_243 var5 = AurasHelper_H.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static void t(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + u.method_43057() * 0.1F,
               u,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   private static AurasSounds H(long var0) {
      Consumer var2 = var0x -> AurasDrawFailures.previewGather();
      Consumer var3 = var0x -> AurasHelper_H.turntable(9.0F);
      Consumer var4 = var0x -> AurasDrawFailures.pulse();
      AurasSounds.f var10000 = new AurasSounds.f(0.0F, "Gather", var2);
      AurasSounds.f var10001 = new AurasSounds.f(0.5F, "Turn", var3);
      AurasSounds.f var10002 = new AurasSounds.f(4.4F, "Pulse", var4);
      List var5 = List.of(var10000, var10001, var10002, new AurasSounds.f(6.9F, "Pulse", var4));
      int var9 = 596630640 - 314;
      AurasSounds.c var7 = new AurasSounds.c("Gather", "sparkles", var2);
      AurasSounds.c var8 = new AurasSounds.c("Pulse", "radio", var4);
      List var6 = List.of(var7, var8, new AurasSounds.c("Turn", "rotate-3d", var3));
      return new AurasSounds(() -> var5, () -> 9.6F, var6, null, () -> null);
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = AurasHelper_H.position();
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
               0.95F + u.method_43057() * 0.1F,
               u,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static AurasSounds of(FeatureModule var0) {
      long var1 = 58786003691111L;
      long var3 = var1 ^ 129128415202293L;
      return H(var3);
   }
   static {
      String[] var5 = new String[9];
      int var3 = 0;
      String var2 = "9{\u0083ÄzU\u0004±¡å\u000f\táã\u000b\u0011zÐ\u008dóÇ\u0006ëXÙ 1Ù\b\u008dN²KåãÊý\u0005äeÕ\u008a«\u0005ÜTÒ¬K";
      int var4 = "9{\u0083ÄzU\u0004±¡å\u000f\táã\u000b\u0011zÐ\u008dóÇ\u0006ëXÙ 1Ù\b\u008dN²KåãÊý\u0005äeÕ\u008a«\u0005ÜTÒ¬K".length();
      char var1 = 6;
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
                     case 0 -> 88;
                     case 1 -> 84;
                     case 2 -> 116;
                     case 3 -> 4;
                     case 4 -> 27;
                     case 5 -> 90;
                     default -> 118;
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
                     a = var5;
                     b = new String[9];
                     u = class_5819.method_43047();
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

                  var2 = "\u0004\u009c§9æ\u0004\u0086÷\u0003Å";
                  var4 = "\u0004\u009c§9æ\u0004\u0086÷\u0003Å".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   static record c(String C, String D, Consumer<class_746> n) {
      public String label() {
         return this.C;
      }

      public String icon() {
         return this.D;
      }

      public Consumer<class_746> action() {
         return this.n;
      }
   }

   static record f(float a, String Q, Consumer<class_746> H) {
      public float at() {
         return this.a;
      }

      public String label() {
         return this.Q;
      }

      public Consumer<class_746> action() {
         return this.H;
      }
   }
}
