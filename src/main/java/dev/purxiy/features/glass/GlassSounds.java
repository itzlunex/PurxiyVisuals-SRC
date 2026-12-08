package dev.purxiy.features.glass;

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

final class GlassSounds {
   private static final class_5819 Y;
   private final Supplier<List<GlassSounds.v>> j;
   private final Supplier<Float> n;
   final List<GlassSounds.Inner_j> b;
   @Nullable
   private final Consumer<class_746> l;
   private final Supplier<String> J;
   private static final String[] a;
   private static final String[] c;

   private GlassSounds(Supplier<List<GlassSounds.v>> var1, Supplier<Float> var2, List<GlassSounds.Inner_j> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.j = var1;
      this.n = var2;
      this.b = var3;
      this.l = var4;
      this.J = var5;
   }

   List<GlassSounds.v> timeline() {
      return this.j.get();
   }

   float length() {
      return this.n.get();
   }

   @Nullable
   String note() {
      return this.J.get();
   }

   void closed(class_746 var1) {
      if (this.l != null) {
         this.l.accept(var1);
      }
   }

   private static void z(long var0) {
      if (!GlassHelper_H.moved()) {
         GlassHelper_H.overlook(26.0F, 1.55F);
      }
   }

   private static void m(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + Y.method_43057() * 0.1F, Y, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 T(class_746 var0, double var1, double var3) {
      class_243 var5 = GlassHelper_H.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static void S(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + Y.method_43057() * 0.1F,
               Y,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   private static GlassSounds s(long var0, boolean var2) {
      Consumer<net.minecraft.class_746> var6 = var0x -> hit(var0x, false);
      Consumer var7 = var0x -> GlassHelper_H.turntable(7.0F);
      Consumer var8 = var0x -> {
      };
      boolean var5 = false;
      ArrayList var9 = new ArrayList();
      if (!var5 && var2) {
         var9.add(new GlassSounds.v(0.0F, "Scan", var8));
      }

      float var10003 = var2 ? 0.5F : 0.0F;
      int var15 = -1705876050 + -3246;
      int var22 = -1705876050 - -5548;
      int var30 = (int)var0;
      var9.add(new GlassSounds.v(var10003, "Turn", var7));
      var22 = -1705876050 + -3239;
      var30 = 1705876050 + 12325;
      var9.add(new GlassSounds.v(2.6F, "Hit", var6));
      var30 = -1705876050 + -3245;
      var9.add(new GlassSounds.v(4.8F, "Hit", var6));
      long var37;
      int var10000 = (var37 = var0 - 0L) == 0L ? 0 : (var37 < 0L ? -1 : 1);
      ArrayList var10 = new ArrayList();
      if (var10000 >= 0) {
         int var12 = -1705876050 + -3245;
         var15 = 1705876050 + 12202;
         var22 = (int)var0;
         var15 = -1705876050 + -3243;
         var22 = 1705876050 + 5094;
         var30 = (int)var0;
         var10.add(new GlassSounds.Inner_j("Hit", "swords", var6));
         if (!var5) {
            if (var2) {
               int var13 = -1705876050 + -3242;
               var15 = -1705876050 + -25715;
               var22 = (int)var0;
               var15 = -1705876050 + -3241;
               var22 = 1705876050 + 1892;
               var30 = (int)var0;
               var10.add(new GlassSounds.Inner_j("Scan", "scan-line", var8));
            }

            int var14 = -1705876050 + -3240;
            var15 = -1705876050 + -22868;
            var22 = (int)var0;
            var15 = -1705876050 + -3244;
            var22 = 1705876050 + 16570;
            var30 = (int)var0;
            var10.add(new GlassSounds.Inner_j("Turn", "rotate-3d", var7));
         }
      }

      List var11 = List.copyOf(var9);
      return new GlassSounds(() -> var11, () -> var2 ? 7.6F : 7.1F, List.copyOf(var10), null, () -> null);
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = GlassHelper_H.position();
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
               0.95F + Y.method_43057() * 0.1F,
               Y,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static GlassSounds of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 78574980683858L;
      long var3 = var1 ^ 60566762838581L;
      return s(var3, false);
   }
   static {
      String[] var5 = new String[9];
      int var3 = 0;
      String var2 = "·\u000fm\u0004F\u0089Ê\u0011\t\u0015\u0082p¤=dQ\u00adÕ\u0004ÎÈ/í\u0006Jê\u0095#\u0007\u0014\t\u0010.ä³Aaèx/\u0003ÂBÃ";
      int var4 = "·\u000fm\u0004F\u0089Ê\u0011\t\u0015\u0082p¤=dQ\u00adÕ\u0004ÎÈ/í\u0006Jê\u0095#\u0007\u0014\t\u0010.ä³Aaèx/\u0003ÂBÃ".length();
      char var1 = 3;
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
                     case 0 -> 37;
                     case 1 -> 116;
                     case 2 -> 10;
                     case 3 -> 27;
                     case 4 -> 18;
                     case 5 -> 92;
                     default -> 85;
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
                     Y = class_5819.method_43047();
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

                  var2 = "FòÊ~\u0004Í4Or";
                  var4 = "FòÊ~\u0004Í4Or".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   static record Inner_j(String g, String H, Consumer<class_746> f) {
      public String label() {
         return this.g;
      }

      public String icon() {
         return this.H;
      }

      public Consumer<class_746> action() {
         return this.f;
      }
   }

   static record v(float d, String t, Consumer<class_746> s) {
      public float at() {
         return this.d;
      }

      public String label() {
         return this.t;
      }

      public Consumer<class_746> action() {
         return this.s;
      }
   }
}
