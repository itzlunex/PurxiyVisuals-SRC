package dev.purxiy.features.shockwave;

import java.util.ArrayList;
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

final class ShockwaveSounds {
   private static final class_5819 a;
   private final Supplier<List<ShockwaveSounds.Inner_w>> t;
   private final Supplier<Float> I;
   final List<ShockwaveSounds.Inner_c> w;
   @Nullable
   private final Consumer<class_746> J;
   private final Supplier<String> q;
   private static final String[] b;
   private static final String[] c;

   private ShockwaveSounds(Supplier<List<ShockwaveSounds.Inner_w>> var1, Supplier<Float> var2, List<ShockwaveSounds.Inner_c> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.t = var1;
      this.I = var2;
      this.w = var3;
      this.J = var4;
      this.q = var5;
   }

   List<ShockwaveSounds.Inner_w> timeline() {
      return this.t.get();
   }

   float length() {
      return this.I.get();
   }

   @Nullable
   String note() {
      return this.q.get();
   }

   void closed(class_746 var1) {
      if (this.J != null) {
         this.J.accept(var1);
      }
   }

   private static ShockwaveSounds G(long var0) {
      boolean var2x = false;
      long var2 = var0 ^ 109629343775954L;
      long var4 = var0 ^ 10039749797350L;
      long var8 = var0 ^ 21924770234922L;
      long var10 = var0 ^ 62089100168208L;
      long var12 = var0 ^ 68095499900619L;
      Consumer<net.minecraft.class_746> var14 = _l_var2x -> {
         long var3 = var2 ^ 16988404569193L;
         W(var3);
         ShockwaveMirrorCapture.previewLand(_l_var2x, 2.5);
         x(_l_var2x, class_3417.field_15018, 0.5F);
      };
      Consumer<net.minecraft.class_746> var15 = _l_var2x -> {
         long var3 = var8 ^ 139873057122961L;
         W(var3);
         ShockwaveMirrorCapture.previewLand(_l_var2x, 7.0);
         x(_l_var2x, class_3417.field_14928, 0.6F);
      };
      Consumer var16 = _l_var2x -> {
         long var3 = var4 ^ 112046947306845L;
         W(var3);
         int var6x = 0;
         boolean var5 = false;

         while (true) {
            double var10000x;
            if (var6x < 4) {
               var10000x = var6x % 2 == 0 ? -0.25 : 0.25;
            } else {
               if (var4 >= 1L) {
                  return;
               }

               var10000x = 0.25;
            }

            while (true) {
               double var7 = var10000x;
               double var9 = 0.9 - (double)var6x * 0.6;
               ShockwaveLivePreview.later((float)var6x * 0.32F, var4x -> {
                  class_243 var5x = h(var4x, var7, var9);
                  ShockwaveMirrorCapture.previewStep(var4x, var5x.field_1352, var5x.field_1350);
               });
               var6x++;
               if (!var5) {
                  break;
               }

               if (var4 >= 1L) {
                  return;
               }

               var10000x = 0.25;
            }
         }
      };
      Consumer<net.minecraft.class_746> var17 = _l_var2x -> {
         long var3 = var12 ^ 89235492404848L;
         W(var3);
         class_243 var5 = h(_l_var2x, 3.5, 2.5);
         ShockwaveMirrorCapture.previewBlast(_l_var2x, var5.field_1352, var5.field_1350);
         class_310.method_1551()
            .method_1483()
            .method_4873(
               new class_1109(
                  (class_3414)class_3417.field_15152.comp_349(),
                  class_3419.field_15245,
                  0.35F,
                  0.9F + a.method_43057() * 0.2F,
                  a,
                  _l_var2x.method_23317() + var5.field_1352,
                  _l_var2x.method_23318(),
                  _l_var2x.method_23321() + var5.field_1350
               )
            );
      };
      Supplier var18 = () -> {
         ArrayList var7 = new ArrayList();
         int var10005x = -1356574500 + -23660;
         int var10006x = -1356574500 + -((char)-18365);
         int var10007x = (int)var10;
         var7.add(new ShockwaveSounds.Inner_w(0.0F, "Land", var14));
         boolean var6x = false;
         int var10004x = -1356574500 + -23649;
         var10005x = -1356574500 + -32339;
         var10006x = (int)var10;
         var7.add(new ShockwaveSounds.Inner_w(1.6F, "Big fall", var15));
         ShockwaveModule var10000x = ShockwaveMirrorCapture.Q;
         if (!var6x) {
            if (ShockwaveMirrorCapture.Q.E.enabled()) {
               var10004x = -1356574500 + -23647;
               var10005x = 1356574500 + (char)-23908;
               var10006x = (int)var10;
               var7.add(new ShockwaveSounds.Inner_w(3.6F, "Steps", var16));
            }

            var10000x = ShockwaveMirrorCapture.Q;
         }

         if (!var6x && var10000x.q.enabled()) {
            var10004x = -1356574500 + -23658;
            var10005x = -1356574500 + -32137;
            var10006x = (int)var10;
            var7.add(new ShockwaveSounds.Inner_w(5.0F, "Blast", var17));
         }

         return var7;
      };
      ShockwaveSounds.Inner_c var10000 = new ShockwaveSounds.Inner_c("Land", "arrow-down", var14);
      ShockwaveSounds.Inner_c var10001 = new ShockwaveSounds.Inner_c("Big fall", "arrow-down-to-line", var15);
      ShockwaveSounds.Inner_c var20 = new ShockwaveSounds.Inner_c("Steps", "footprints", var16);
      List var19 = List.of(var10000, var10001, var20, new ShockwaveSounds.Inner_c("Blast", "bomb", var17));
      return new ShockwaveSounds(var18, () -> {
         return ShockwaveMirrorCapture.Q.q.enabled() ? 7.4F : (ShockwaveMirrorCapture.Q.E.enabled() ? 5.6F : 4.4F);
      }, var19, null, () -> null);
   }

   private static void W(long var0) {
      if (!ShockwaveHelper_P.moved()) {
         ShockwaveHelper_P.overlook(26.0F, 1.55F);
      }
   }

   private static void x(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + a.method_43057() * 0.1F, a, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 h(class_746 var0, double var1, double var3) {
      class_243 var5 = ShockwaveHelper_P.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static void b(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + a.method_43057() * 0.1F,
               a,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = ShockwaveHelper_P.position();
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
               0.95F + a.method_43057() * 0.1F,
               a,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static ShockwaveSounds of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 73617433346427L;
      long var3 = var1 ^ 59489409026305L;
      return G(var3);
   }
   static {
      String[] var5 = new String[12];
      int var3 = 0;
      String var2 = "®@¸ñ\u0005BÃÒ\"\u0084\bx\u0095¤\u0006\u001d\u000e\u001cÛ\b1ü\u008d+8«¸o\u0005%d>Ö\u0019\nâ\u0005_\u0086}ÓÁ\u0013Út\nç \u0005\u0097\u008fÖu\u0006ãê\u0012ºJ®Êú}Ûs6D¢;8ÉÒ\n\u0013°\u0005\t½\u008cõÌ\u00048qj×";
      int var4 = "®@¸ñ\u0005BÃÒ\"\u0084\bx\u0095¤\u0006\u001d\u000e\u001cÛ\b1ü\u008d+8«¸o\u0005%d>Ö\u0019\nâ\u0005_\u0086}ÓÁ\u0013Út\nç \u0005\u0097\u008fÖu\u0006ãê\u0012ºJ®Êú}Ûs6D¢;8ÉÒ\n\u0013°\u0005\t½\u008cõÌ\u00048qj×"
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
                     case 0 -> 55;
                     case 1 -> 124;
                     case 2 -> 32;
                     case 3 -> 95;
                     case 4 -> 96;
                     case 5 -> 96;
                     default -> 117;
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
                     c = new String[12];
                     a = class_5819.method_43047();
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

                  var2 = "\u009d¸6'\u0005¨ë¸?J";
                  var4 = "\u009d¸6'\u0005¨ë¸?J".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   static record Inner_c(String j, String R, Consumer<class_746> d) {
      public String label() {
         return this.j;
      }

      public String icon() {
         return this.R;
      }

      public Consumer<class_746> action() {
         return this.d;
      }
   }

   static record Inner_w(float B, String w, Consumer<class_746> e) {
      public float at() {
         return this.B;
      }

      public String label() {
         return this.w;
      }

      public Consumer<class_746> action() {
         return this.e;
      }
   }
}
