package dev.purxiy.features.ripple;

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

final class RippleSounds {
   private static final class_5819 r;
   private final Supplier<List<RippleSounds.j>> g;
   private final Supplier<Float> T;
   final List<RippleSounds.h> b;
   @Nullable
   private final Consumer<class_746> m;
   private final Supplier<String> W;
   private static final String[] a;
   private static final String[] c;

   private RippleSounds(Supplier<List<RippleSounds.j>> var1, Supplier<Float> var2, List<RippleSounds.h> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.g = var1;
      this.T = var2;
      this.b = var3;
      this.m = var4;
      this.W = var5;
   }

   List<RippleSounds.j> timeline() {
      return this.g.get();
   }

   float length() {
      return this.T.get();
   }

   @Nullable
   String note() {
      return this.W.get();
   }

   void closed(class_746 var1) {
      if (this.m != null) {
         this.m.accept(var1);
      }
   }

   private static void X(int var0, short var1, short var2) {
      if (!dev.purxiy.features.ripple.RippleHelper_C.moved()) {
         dev.purxiy.features.ripple.RippleHelper_C.overlook(26.0F, 1.55F);
      }
   }

   private static void i(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + r.method_43057() * 0.1F, r, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 u(class_746 var0, double var1, double var3) {
      class_243 var5 = dev.purxiy.features.ripple.RippleHelper_C.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static void x(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + r.method_43057() * 0.1F,
               r,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   private static RippleSounds g(long var0) {
      Consumer<net.minecraft.class_746> var2 = var0x -> {
         hit(var0x, false);
         dev.purxiy.features.ripple.RipplePipeline.previewHit(var0x, from(var0x), false);
      };
      Consumer<net.minecraft.class_746> var3 = var0x -> {
         hit(var0x, true);
         dev.purxiy.features.ripple.RipplePipeline.previewHit(var0x, from(var0x), true);
      };
      Consumer<net.minecraft.class_746> var4 = var0x -> {
         hit(var0x, true);
         dev.purxiy.features.ripple.RipplePipeline.previewHit(var0x, from(var0x), false);
         dev.purxiy.features.ripple.RipplePipeline.previewKill(var0x);
      };
      RippleSounds.j var10000 = new RippleSounds.j(0.0F, "Hit", var2);
      RippleSounds.j var10001 = new RippleSounds.j(0.85F, "Hit", var2);
      RippleSounds.j var10002 = new RippleSounds.j(1.7F, "Critical", var3);
      List var5 = List.of(var10000, var10001, var10002, new RippleSounds.j(2.75F, "Kill", var4));
      int var9 = 176682360 + 11196;
      RippleSounds.h var7 = new RippleSounds.h("Hit", "swords", var2);
      RippleSounds.h var8 = new RippleSounds.h("Critical", "sparkle", var3);
      List var6 = List.of(var7, var8, new RippleSounds.h("Kill", "skull", var4));
      return new RippleSounds(() -> var5, () -> 4.6F, var6, null, () -> null);
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = dev.purxiy.features.ripple.RippleHelper_C.position();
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
               0.95F + r.method_43057() * 0.1F,
               r,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static RippleSounds of(FeatureModule var0) {
      long var1 = 88212436832668L;
      long var3 = var1 ^ 60458031760366L;
      return g(var3);
   }
   static {
      String[] var5 = new String[9];
      int var3 = 0;
      String var2 = "Æ½d\u001f\u0017\u008d÷/\u0004%ª\u0014\u009d\u0007ûfý /£¶\u0006 Ï\u0088òAæ\u0005IL¿\u0003ö\u0003×÷1\u0003\u0018ºÈ";
      int var4 = "Æ½d\u001f\u0017\u008d÷/\u0004%ª\u0014\u009d\u0007ûfý /£¶\u0006 Ï\u0088òAæ\u0005IL¿\u0003ö\u0003×÷1\u0003\u0018ºÈ".length();
      char var1 = '\b';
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
                     case 0 -> 30;
                     case 1 -> 61;
                     case 2 -> 61;
                     case 3 -> 71;
                     case 4 -> 17;
                     case 5 -> 31;
                     default -> 18;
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
                     c = new String[9];
                     r = class_5819.method_43047();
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

                  var2 = "k\u001eÑk¡\u0003!þ\u0004@\u007f¸'";
                  var4 = "k\u001eÑk¡\u0003!þ\u0004@\u007f¸'".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   static record h(String p, String N, Consumer<class_746> t) {
      public String label() {
         return this.p;
      }

      public String icon() {
         return this.N;
      }

      public Consumer<class_746> action() {
         return this.t;
      }
   }

   static record j(float l, String r, Consumer<class_746> s) {
      public float at() {
         return this.l;
      }

      public String label() {
         return this.r;
      }

      public Consumer<class_746> action() {
         return this.s;
      }
   }
}
