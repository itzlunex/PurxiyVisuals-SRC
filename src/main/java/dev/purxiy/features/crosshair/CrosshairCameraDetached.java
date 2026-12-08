package dev.purxiy.features.crosshair;

import dev.purxiy.loader.api.HudLayer;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import dev.purxiy.gfx.GfxPurxiyHUD;
import net.minecraft.class_11631;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_4061;
import net.minecraft.class_638;

public final class CrosshairCameraDetached {
   private static CustomCrosshairModule L;
   private static ModuleContext E;
   private static long n;
   private static long s;
   private static class_638 I;
   private static float T;
   private static float l;
   private static float u;
   private static float G;
   private static final String[] a;
   private static final String[] b;

   private CrosshairCameraDetached() {
   }

   public static AutoCloseable install(CustomCrosshairModule var0, ModuleContext var1) {
      int var2x = 0;
      long var2 = 38270146403767L;
      long var4 = (var2 ^ 39093496457719L) >>> 8;
      int var6 = (int)((var2 ^ 39093496457719L) << 56 >>> 56);
      long var7 = var2 ^ 71026902007223L;
      L = var0;
      E = var1;
      var1.own(ModuleListener_T.onHudExtraction(var2layer -> {
         long var3 = var7 ^ 48750141669751L;
         boolean var5 = false;
         if (var2layer == HudLayer.CROSSHAIR) c(var3);
         return false;
      }));
      var1.own(ModuleListener_T.onTick(var3 -> {
         long var4x = var4 << 8 | (long)var2x << 56 >>> 56;
         boolean var6x = false;
         if (I != var3.field_1687) {
            reset();
            I = var3.field_1687;
         }
      }));
      var1.own(ModuleListener_T.onDamage(CrosshairCameraDetached::onDamage));
      return () -> {
         reset();
         I = null;
         L = null;
         E = null;
      };
   }

   private static boolean p(class_310 var0, long var1, CustomCrosshairModule var3) {
      boolean var4 = false;
      if (var0.field_1687 != null) {
         class_310 var10000 = var0;
         if (true) {
            if (var0.field_1724 == null) {
               return false;
            }

            var10000 = var0;
         }

         if (var10000.field_1724.method_5805() && !var0.field_1724.method_7325()) {
            var10000 = var0;
            if (true) {
               if (var0.field_1690.field_1842) {
                  return false;
               }

               var10000 = var0;
            }

            if (true) {
               if (var10000.field_1755 != null) {
                  return false;
               }

               var10000 = var0;
            }

            if (var10000.method_18506() == null && !var0.field_1724.method_31550()) {
               int var6 = -1100856930 - -9344;
               if (ModuleListener_T.claimed("camera-detached")) {
                  int var7 = -1100856930 - -9337;
                  if (!ModuleListener_T.claimed("hide-crosshair")) {
                     return true;
                  }
               } else {
                  int var8 = -1100856930 - -9343;
                  if (ModuleListener_T.claimed("camera-orbit")) {
                     int var9 = -1100856930 - -9340;
                     if (ModuleListener_T.claimed("camera-in-head")) {
                        return true;
                     }
                  } else {
                     boolean var10 = var0.field_1690.method_31044().method_31034();
                     if (false) {
                        return var10;
                     }

                     if (var10 || var3.D.enabled()) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   public static void render() {
      boolean var11 = false;
      long var0 = 58859324381303L;
      long var2 = var0 ^ 8151839353304L;
      class_310 var4 = class_310.method_1551();
      CustomCrosshairModule var5 = L;
      GfxPurxiyHUD var6 = GfxPurxiyHUD.get();
      if (var5.enabled() && n == var6.frame() && p(var4, var2, var5)) {
         float var8;
         boolean var10000;
         label57: {
            float var7 = var4.method_1493() ? 0.0F : var6.delta();
            T = T + dev.purxiy.core.asset.AssetMode.HOVER.dt(var7) * var5.x.floatValue();
            var8 = 1.0F - (float)Math.exp((double)(-var7 * 16.0F));
            float var9 = (float)Math.min(1.0, var4.field_1724.method_18798().method_37267() / 0.22);
            l = l + (var9 - l) * var8;
            if (var4.field_1765 instanceof class_3966 var12
               && var12.method_17782() instanceof class_1309 var11_e
               && var11_e.method_5805()
               && !var11_e.method_5756(var4.field_1724)) {
               var10000 = true;
               break label57;
            }

            var10000 = false;
         }

         float var14;
         float var18;
         float var20;
         label42: {
            boolean var10 = var10000;
            u = u + ((float)(var10 ? 1 : 0) - u) * var8;
            float var17 = var5.a.enabled() && var4.field_1724.method_6115() ? 0.0F : 1.0F;
            G = G + (var17 - G) * var8;
            var18 = var4.method_61966().method_60637(true);
            var20 = (float)Math.sin((double)var4.field_1724.method_6055(var18) * Math.PI);
            var14 = s == 0L ? 0.0F : Math.max(0.0F, 1.0F - (float)(System.nanoTime() - s) / 3.2E8F);
            if (!var5.d.is("Off")) {
               if (!var5.d.is("Auto") || var4.field_1690.method_42565().method_41753() == class_4061.field_18152) {
                  var10000 = true;
                  break label42;
               }
            }

            var10000 = false;
         }

         boolean var15 = var10000;
         dev.purxiy.gfx.GfxAlphaDepth var16 = var6.hudCanvas();
         var16.pushAlpha(G);
         CrosshairBreathe.draw(
            var16,
            var5,
            var5.k.get(),
            var16.width() / 2.0F,
            var16.height() / 2.0F,
            var16.height() / 720.0F,
            T,
            l,
            var20,
            u,
            var14,
            var4.field_1724.method_7261(var18),
            var15
         );
         var16.popAlpha();
         int var23 = 1092599520 - 28447;
         int var26 = 1092599520 - (char)-20169;
         int var29 = (int)var0;
         E.metric("drawn", 1.0);
         var23 = 1092599520 - 28444;
         var26 = 1092599520 - 26213;
         var29 = (int)var0;
         E.metric("frame", (double)var6.frame());
      }
   }

   public static void onDamage(class_1297 var0, int var1) {
      long var2 = 109799010961722L;
      long var4 = var2 ^ 89323196758165L;
      class_310 var6 = class_310.method_1551();
      CustomCrosshairModule var7 = L;
      if (var7.enabled()
         && p(var6, var4, var7)
         && var6.field_1724 != null
         && var1 == var6.field_1724.method_5628()
         && var0 instanceof class_1309
         && var0 != var6.field_1724
         && !var0.method_5756(var6.field_1724)) {
         s = System.nanoTime();
         E.metric("confirmed_hit", 1.0);
         var7.playHitSound();
      }
   }

   public static void reset() {
      n = -1L;
      s = 0L;
      u = 0.0F;
      l = 0.0F;
      T = 0.0F;
      G = 1.0F;
   }

   private static boolean c(long var0) {
      long var2;
      boolean var4;
      class_310 var8;
      label63: {
         var2 = var0 ^ 137303456125144L;
         class_310 var5 = class_310.method_1551();
         var4 = false;
         CustomCrosshairModule var10000 = L;
         if (!var4) {
            if (L == null) {
               return false;
            }

            var10000 = L;
         }

         boolean var6 = var10000.enabled();
         if (var4) {
            return var6;
         }

         if (var6) {
            var8 = var5;
            if (!var4) {
               if (var5.field_1724 == null) {
                  return false;
               }

               var8 = var5;
            }

            boolean var10 = var8.field_1724.method_7325();
            if (var4) {
               return var10;
            }

            if (!var10) {
               var8 = var5;
               if (var4) {
                  break label63;
               }

               if (!var5.field_61504.method_72772(class_11631.field_61583)) {
                  var8 = var5;
                  break label63;
               }
            }
         }

         return false;
      }

      boolean var9 = p(var8, var2, L);
      if (!var4) {
         if (var9) {
            n = GfxPurxiyHUD.get().frame();
         }

         var9 = true;
      }

      return var9;
   }
   static {
      String[] var5 = new String[9];
      int var3 = 0;
      String var2 = "\u001e_\u001a\u008eÜËCp\f \u0080\u008cÃ\u000fÆ \u0002½§Ý\u0014Â¯|ÜC|óÞ\f\u009e(\t¬Æÿ8\u008d=és2\u0005b\u0019?ó\u009a\u0004E\u0006\rõ\u000e\u0013»¸Þð±þBù\u0099u\u008bh-\u0005Ô°«Ü\u0003";
      int var4 = "\u001e_\u001a\u008eÜËCp\f \u0080\u008cÃ\u000fÆ \u0002½§Ý\u0014Â¯|ÜC|óÞ\f\u009e(\t¬Æÿ8\u008d=és2\u0005b\u0019?ó\u009a\u0004E\u0006\rõ\u000e\u0013»¸Þð±þBù\u0099u\u008bh-\u0005Ô°«Ü\u0003"
         .length();
      char var1 = '\r';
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
                     case 0 -> 29;
                     case 1 -> 38;
                     case 2 -> 27;
                     case 3 -> 69;
                     case 4 -> 54;
                     case 5 -> 106;
                     default -> 55;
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
                     n = -1L;
                     G = 1.0F;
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

                  var2 = "\"·<\u000eEº\u0011÷²\u0096]â$\u0015p\u008bÀ¿";
                  var4 = "\"·<\u000eEº\u0011÷²\u0096]â$\u0015p\u008bÀ¿".length();
                  var1 = 3;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
