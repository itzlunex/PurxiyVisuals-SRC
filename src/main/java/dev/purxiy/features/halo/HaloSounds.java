package dev.purxiy.features.halo;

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

final class HaloSounds {
   private static final class_5819 O;
   private final Supplier<List<HaloSounds.Inner_b>> T;
   private final Supplier<Float> C;
   final List<HaloSounds.f> K;
   @Nullable
   private final Consumer<class_746> X;
   private final Supplier<String> y;
   private static final String[] a;
   private static final String[] b;

   private HaloSounds(Supplier<List<HaloSounds.Inner_b>> var1, Supplier<Float> var2, List<HaloSounds.f> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.T = var1;
      this.C = var2;
      this.K = var3;
      this.X = var4;
      this.y = var5;
   }

   List<HaloSounds.Inner_b> timeline() {
      return this.T.get();
   }

   float length() {
      return this.C.get();
   }

   @Nullable
   String note() {
      return this.y.get();
   }

   void closed(class_746 var1) {
      if (this.X != null) {
         this.X.accept(var1);
      }
   }

   private static void D(long var0) {
      if (!dev.purxiy.features.halo.HaloHelper_Y.moved()) {
         dev.purxiy.features.halo.HaloHelper_Y.overlook(26.0F, 1.55F);
      }
   }

   private static void J(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + O.method_43057() * 0.1F, O, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 Q(class_746 var0, double var1, double var3) {
      class_243 var5 = dev.purxiy.features.halo.HaloHelper_Y.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static HaloSounds r(long var0) {
      Consumer var2 = var0x -> dev.purxiy.features.halo.HaloHelper_Y.turntable(9.0F);
      Consumer<net.minecraft.class_746> var3 = var0x -> {
         HaloDrawn.previewAppear();
         h(var0x, class_3417.field_43154, 0.45F, 1.6F);
      };
      Consumer<net.minecraft.class_746> var4 = var0x -> {
         HaloDrawn.previewShine();
         h(var0x, class_3417.field_26980, 0.8F, 1.25F);
      };
      Consumer<net.minecraft.class_746> var5 = var0x -> hit(var0x, false);
      HaloSounds.Inner_b var10000 = new HaloSounds.Inner_b(0.0F, "Turn", var2);
      HaloSounds.Inner_b var10001 = new HaloSounds.Inner_b(0.3F, "Appear", var3);
      HaloSounds.Inner_b var10002 = new HaloSounds.Inner_b(2.8F, "Shine", var4);
      List var6 = List.of(var10000, var10001, var10002, new HaloSounds.Inner_b(4.6F, "Shiver", var5));
      int var10 = -548265810 + -((char)-16042);
      HaloSounds.f var8 = new HaloSounds.f("Appear", "sparkles", var3);
      HaloSounds.f var9 = new HaloSounds.f("Shine", "sun", var4);
      HaloSounds.f var11 = new HaloSounds.f("Shiver", "zap", var5);
      List var7 = List.of(var8, var9, var11, new HaloSounds.f("Turn", "rotate-3d", var2));
      return new HaloSounds(() -> var6, () -> 7.4F, var7, null, () -> null);
   }

   private static void h(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + O.method_43057() * 0.1F,
               O,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = dev.purxiy.features.halo.HaloHelper_Y.position();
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
               0.95F + O.method_43057() * 0.1F,
               O,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static HaloSounds of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 30617921457370L;
      long var3 = var1 ^ 88330649997788L;
      return r(var3);
   }
   static {
      String[] var5 = new String[12];
      int var3 = 0;
      String var2 = "\nL@{\u0006\u0014R6\u0016d\u0010\u0004ZVJ8\bð\u0093Ï9b\u001eBb\t\u0015±G\u0092Û\u0013Á«\u0012\u0003:\u0010¯\u0006u\u0019\u001a\u007fá=\u00033¬¸\u0005\u0087\u0099\r\u007f=\u0006\u0018\u001cþ×CY";
      int var4 = "\nL@{\u0006\u0014R6\u0016d\u0010\u0004ZVJ8\bð\u0093Ï9b\u001eBb\t\u0015±G\u0092Û\u0013Á«\u0012\u0003:\u0010¯\u0006u\u0019\u001a\u007fá=\u00033¬¸\u0005\u0087\u0099\r\u007f=\u0006\u0018\u001cþ×CY"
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
                     case 0 -> 22;
                     case 1 -> 42;
                     case 2 -> 111;
                     case 3 -> 2;
                     case 4 -> 80;
                     case 5 -> 41;
                     default -> 103;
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
                     b = new String[12];
                     O = class_5819.method_43047();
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

                  var2 = "v\u00183Oú\u0006ucS8ö¤";
                  var4 = "v\u00183Oú\u0006ucS8ö¤".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   static record Inner_b(float i, String Z, Consumer<class_746> b) {
      public float at() {
         return this.i;
      }

      public String label() {
         return this.Z;
      }

      public Consumer<class_746> action() {
         return this.b;
      }
   }

   static record f(String K, String p, Consumer<class_746> G) {
      public String label() {
         return this.K;
      }

      public String icon() {
         return this.p;
      }

      public Consumer<class_746> action() {
         return this.G;
      }
   }
}
