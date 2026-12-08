package dev.purxiy.features.home;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontMode;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_364;
import net.minecraft.class_437;
import net.minecraft.class_442;
import javax.annotation.Nullable;

public final class HomeTimeOfDay {
   private static final float H = 20.0F;
   private static final float u = 8.0F;
   @Nullable
   private static class_437 g;
   private static double X;
   private static dev.purxiy.core.asset.AssetHelper_O r = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static dev.purxiy.core.asset.AssetHelper_O S = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static dev.purxiy.core.asset.AssetHelper_O K = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static dev.purxiy.core.asset.AssetHelper_O l = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static dev.purxiy.core.asset.AssetHelper_O W = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static dev.purxiy.core.asset.AssetHelper_O N = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static dev.purxiy.core.asset.AssetHelper_O q = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private static Map<String, dev.purxiy.core.asset.AssetHelper_O> v = new java.util.HashMap<>();
   private static boolean O;
   private static float[] e;
   private static float[] o;
   private static float[] d;
   private static Map<String, float[]> M = new java.util.HashMap<>();
   @Nullable
   private static String U;
   @Nullable
   private static String j;
   private static float i;
   private static float m;
   private static String[][] t;
   private static String[][] R;
   private static String[][] k;
   private static String[] a;
   private static String[] b;
   private static long[] c;
   private static Integer[] f;

   private HomeTimeOfDay() {
   }

   public static float[] logoSlot(class_437 var0) {
      float var1 = (float)var0.field_22790 / 4.0F + 48.0F;
      float var2 = (float)var0.field_22789 / 2.0F;

      for (class_364 var4 : var0.method_25396()) {
         if (var4 instanceof class_339) {
            class_339 var5 = (class_339)var4;
            if (var5.field_22764
               && (float)var5.method_46426() < var2
               && (float)(var5.method_46426() + var5.method_25368()) > var2
               && (float)var5.method_46427() < (float)var0.field_22790 * 0.8F
               && (float)var5.method_46427() > (float)var0.field_22790 * 0.1F) {
               var1 = Math.min(var1, (float)var5.method_46427());
            }
         }
      }

      float var8 = Math.max(6.0F, (float)var0.field_22790 * 0.035F);
      float var9 = var1 - var8 - 17.0F;
      float var10 = Math.max(28.0F, Math.min(var9, Math.min(80.0F, (float)var0.field_22790 * 0.3F)));
      float var6 = var10 / 1.305F;
      float var7 = var8 + Math.max(0.0F, (var9 - var10) * 0.5F);
      return new float[]{var2, var7, var6};
   }

   public static void render(class_442 var0, @Nullable class_2561 var1) {
      long var2 = 30196064533073L;
      long var10001 = var2 ^ 109839119861296L;
      int var4 = (int)((var2 ^ 109839119861296L) >>> 48);
      int var5 = (int)((var2 ^ 109839119861296L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      long var7 = var2 ^ 56460019755438L;
      long var9 = (var2 ^ 13457094213317L) >>> 16;
      int var11 = (int)((var2 ^ 13457094213317L) << 48 >>> 48);
      class_310 var12 = class_310.method_1551();
      int var13 = (int)var12.field_1729.method_68879(var12.method_22683());
      int var14 = (int)var12.field_1729.method_68883(var12.method_22683());
      dev.purxiy.gfx.GfxAlphaDepth var15 = dev.purxiy.gfx.GfxPurxiyHUD.get().menuCanvas();
      float var16 = dev.purxiy.gfx.GfxPurxiyHUD.get().delta();
      float var17 = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
      if (var0 != g) {
         g = var0;
         X = (double)System.nanoTime() / 1.0E9;
         O = false;
         N.snap(0.0F);
         r.snap(dev.purxiy.features.home.HomeDrippyloadingscreen.ownsLogo() ? 1.0F : 0.0F);
         q.snap(0.0F);
      }

      float var18 = (float)((double)System.nanoTime() / 1.0E9 - X);
      U = null;
      float var19 = dev.purxiy.features.home.HomeDrippyloadingscreen.sinceLanding();
      if (!Float.isNaN(var19)) {
         m = var19;
      } else if (m < 10.0F) {
         m = Math.min(10.0F, m + Math.min(var16, 0.05F));
      }

      float[] var20 = logoSlot(var0);
      if (!dev.purxiy.features.home.HomeDrippyloadingscreen.ownsLogo()) {
         float var21 = r.target(1.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var16));
         float var22 = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.min(1.0F, var21));
         float var23 = m >= 0.0F && m < 1.2F ? 1.0F - m / 1.2F : 0.0F;
         if (var23 > 0.0F) {
            var15.glowCircle(
               var20[0],
               var20[1] + var20[2] * 0.55F,
               var20[2] * 0.4F,
               var20[2] * (0.9F + 0.5F * (1.0F - var23)),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.28F * var23 * var23)
            );
         }

         float var24 = m < 0.0F ? 0.0F : b(m / 0.15F) * (1.0F - b((m - 0.75F) / 0.45F));
         dev.purxiy.features.home.HomeISO885914.draw(
            var15,
            var20[0],
            var20[1] - (1.0F - var22) * 6.0F,
            var20[2],
            Math.min(1.0F, var21 * 1.2F),
            1.0F,
            0.0F,
            0.85F,
            var17,
            1.0F,
            dev.purxiy.features.home.HomeISO885914.sweepAt(b(m / 1.1F)),
            var24 * 0.9F,
            var23 * var23
         );
         L(var15, (short)var4, var0, var1, var5, (short)var6, var20, var17, var16);
      }

      float var25 = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, (HomeMinecraft.shown() - 0.25F) / 0.5F)));
      if (var25 > 0.003F) {
         dev.purxiy.gfx.GfxAlphaDepth var26 = dev.purxiy.gfx.GfxPurxiyHUD.get().canvas();
         var26.push();
         var26.scale(dev.purxiy.gfx.GfxPurxiyHUD.get().fromGui(1.0));
         F(var26, var0, var9, var13, var14, var16, var17, var25, (char)var11);
         v(var26, var0, var13, var7, var14, var16);
         var26.pop();
      }

      if (U != null && !U.equals(j)) {
         dev.purxiy.features.home.HomeSounds.play(HomeMode.L);
      }

      j = U;
   }

   private static void L(dev.purxiy.gfx.GfxAlphaDepth var0, short var1, @Nullable class_437 var2, class_2561 var3, int var4, short var5, float[] var6, float var7, float var8) {
      long var9 = (long)var1 << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48;
      boolean var11 = false;
      if (var3 != null && dev.purxiy.features.home.HomeSounds.z.s.enabled() && !(Boolean)class_310.method_1551().field_1690.method_54581().method_41753()) {
         String var12 = var3.getString();
         int var10000 = ((var12.isEmpty()) ? 1 : 0);
         boolean var10001 = false;
         if (var5 < 0) {
            if (true) {
               if (var10000 != 0) {
                  return;
               }

               var10000 = ((HomeMinecraft.supported(dev.purxiy.gfx.font.FontInterRegular.BOLD, var12)) ? 1 : 0);
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000 == 0) {
               return;
            }

            float var22;
            var10000 = (var22 = m - 0.12F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
         }

         if (var10000 >= 0) {
            label65: {
               float var13 = Math.max(0.0F, q.target(1.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(var8)));
               float var14 = dev.purxiy.features.home.HomeISO885914.markWidth(var6[2]);
               float var15 = var6[0] + var14 * 0.45F;
               float var16 = var6[1] + var6[2] * 0.92F;
               float var17 = dev.purxiy.core.asset.AssetMode.reduced() ? 1.0F : 1.0F + 0.045F * (float)Math.abs(Math.sin((double)var7 * Math.PI));
               var10000 = 0;
               float var18 = 7.6F;
               float var19 = var0.textWidth(dev.purxiy.gfx.font.FontInterRegular.BOLD, var12, var18);
               float var20 = Math.max(40.0F, (float)var2.field_22789 - var15 - 12.0F);
               if (var1 >= 0) {
                  if (false) {
                     return;
                  }

                  if (var1 < 0) {
                     break label65;
                  }

                  float var23;
                  var10000 = (var23 = var19 - var20) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
               }

               if (var10000 > 0) {
                  var18 *= var20 / var19;
               }

               var0.push();
               var0.translate(var15, var16);
               var0.rotate(-0.28F);
               var0.scale(var17 * var13);
               dev.purxiy.core.i18n.I18n.pause();
               var0.textGlow(
                  dev.purxiy.gfx.font.FontInterRegular.BOLD, var12, 0.0F, 0.0F, var18, a(2425, 4467106093113335124L ^ var9), dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, 0.0F, 1.2F, 4.0F
               );
               var0.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, var12, 0.0F, 0.0F, var18, a(9881, 2464739581085151916L ^ var9), dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, 0.01F);
            }

            dev.purxiy.core.i18n.I18n.resume();
            var0.pop();
         }
      }
   }

   private static void F(dev.purxiy.gfx.GfxAlphaDepth var0, class_437 var1, long var2, int var4, int var5, float var6, float var7, float var8, char var9) {
      int var28 = 0;
      long var10;
      long var12;
      int var14;
      int var15;
      int var16;
      boolean var17;
      HomeSounds var18;
      byte var19;
      float var21;
      float var22;
      float var23;
      int var10000;
      label125: {
         label128: {
            var10 = var2 << 16 | (long)var9 << 48 >>> 48;
            var12 = var10 ^ 92787369947567L;
            long var10001 = var10 ^ 51851054306061L;
            var14 = (int)((var10 ^ 51851054306061L) >>> 32);
            var15 = (int)((var10 ^ 51851054306061L) << 32 >>> 48);
            var16 = (int)(var10001 << 48 >>> 48);
            var18 = dev.purxiy.features.home.HomeSounds.get();
            var19 = ((var18 != null && var18.growing()) ? (byte)1 : (byte)0);
            float var20 = (float)var1.field_22789 - 8.0F;
            var21 = (float)(var1.field_22790 - a(24566, 7934886661726778156L ^ var10)) - 20.0F;
            var22 = 20.0F + Q(var0, a(-1461561570 - -((char)-27077), 1461561570 - 10876, (int)var10)) * S.value();
            var23 = var20 - var22;
            var17 = false;
            var10000 = var4;
            if (!var17) {
               if (!b(var14, (short)var15, (float)var4, (float)var5, (short)var16, var23, var21, var22, 20.0F)) {
                  break label128;
               }

               var10000 = ((O) ? 1 : 0);
            }

            if (var17) {
               break label125;
            }

            if (var10000 == 0) {
               var10000 = 1;
               break label125;
            }
         }

         var10000 = 0;
      }

      int var24;
      float var30;
      label113: {
         label112: {
            var24 = var10000;
            S.target(var24 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var6));
            int var29 = var24;
            if (!var17) {
               if (var24 == 0) {
                  break label112;
               }

               var29 = ((class_310.method_1551().field_1729.method_1608()) ? 1 : 0);
            }

            if (var29 != 0) {
               var30 = 1.0F;
               break label113;
            }
         }

         var30 = 0.0F;
      }

      float var25;
      float var26;
      byte var27;
      label104: {
         label103: {
            l.target(var30).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var6));
            e = new float[]{var23, var21, var22, 20.0F};
            var25 = 20.0F + Q(var0, a(-1461561570 - -((char)-27080), 1461561570 - (char)-32340, (int)var10)) * K.value();
            var26 = var23 - 6.0F - var25;
            var27 = ((b(var14, (short)var15, (float)var4, (float)var5, (short)var16, var26, var21, var25, 20.0F)) ? (byte)1 : (byte)0);
            byte var31 = var27;
            if (!var17) {
               if (var27 != 0) {
                  break label103;
               }

               var31 = ((O) ? (byte)1 : (byte)0);
            }

            if (var31 == 0) {
               var30 = 0.0F;
               break label104;
            }
         }

         var30 = 1.0F;
      }

      label95: {
         label94: {
            K.target(var30).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var6));
            byte var33 = var27;
            if (!var17) {
               if (var27 == 0) {
                  break label94;
               }

               var33 = ((class_310.method_1551().field_1729.method_1608()) ? (byte)1 : (byte)0);
            }

            if (var33 != 0) {
               var30 = 1.0F;
               break label95;
            }
         }

         var30 = 0.0F;
      }

      label86: {
         label85: {
            label129: {
               W.target(var30).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var6));
               var28 = 4;
               boolean var35 = var17;
               if (var2 >= 0L) {
                  if (!var17) {
                     label131: {
                        o = new float[]{var26, var21, var25, 20.0F};
                        if (var9 >= 0) {
                           if (var24 == 0) {
                              break label131;
                           }

                           U = a(-1461561570 - -((char)-27101), 1461561570 - (char)-22761, (int)var10);
                        }

                        if (var9 < 0) {
                           break label85;
                        }

                        if (!var17) {
                           break label129;
                        }
                     }

                     var28 = var27;
                  }

                  var35 = var17;
               }

               if (var35) {
                  break label86;
               }

               if (var28 != 0) {
                  U = a(-1461561570 - -((char)-27093), -1461561570 - -25349, (int)var10);
               }
            }

            var0.pushAlpha(var8);
         }

         var28 = var19;
      }

      i = var28 != 0 ? i + var6 * 2.4F : i * Math.max(0.0F, 1.0F - var6 * 8.0F);
      q(
         var0,
         e,
         a(-1461561570 - -((char)-27088), -1461561570 - -13267, (int)var10),
         a(-1461561570 - -((char)-27078), -1461561570 - -25394, (int)var10),
         S.value(),
         l.value(),
         var12,
         var19 != 0 ? (float)Math.sin((double)i) * 0.18F : 0.0F,
         var19 != 0 ? var18.growProgress() : -1.0F
      );
      q(
         var0,
         o,
         a(-1461561570 - -((char)-27039), -1461561570 - -((char)-29768), (int)var10),
         a(-1461561570 - -((char)-27075), 1461561570 - 19747, (int)var10),
         K.value(),
         W.value(),
         var12,
         0.0F,
         -1.0F
      );
      var0.popAlpha();
   }

   private static float Q(dev.purxiy.gfx.GfxAlphaDepth var0, String var1) {
      return var0.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var1, 7.6F) + 9.0F;
   }

   private static void q(dev.purxiy.gfx.GfxAlphaDepth var0, float[] var1, String var2, String var3, float var4, float var5, long var6, float var8, float var9) {
      byte var10;
      float var11;
      float var12;
      float var13;
      float var14;
      label52: {
         var11 = var1[0];
         var12 = var1[1];
         var13 = var1[2];
         var14 = var1[3];
         var10 = 0;
         var0.push();
         int var10000 = var10;
         if (var6 > 1L) {
            if (var10 != 0) {
               break label52;
            }

            float var20;
            var10000 = (var20 = var5 - 0.001F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
         }

         if (var10000 > 0) {
            var0.scaleAround(1.0F - 0.06F * var5, var11 + var13 / 2.0F, var12 + var14 / 2.0F);
         }

         HomeMinecraft.glassPill(var0, var11, var12, var13, var14, var14 / 2.0F, var4, 0.0F, false);
      }

      float var17 = var9;
      if (var10 == 0) {
         float var10001 = 0.0F;
         if (var6 >= 0L) {
            if (var9 >= 0.0F) {
               var0.arc(
                  var11 + var13 - var14 / 2.0F,
                  var12 + var14 / 2.0F,
                  var14 / 2.0F - 1.6F,
                  1.4F,
                  -90.0F,
                  360.0F * Math.min(1.0F, var9),
                  dev.purxiy.ui.theme.ThemePalette.PURPLE,
                  dev.purxiy.ui.theme.ThemePalette.PINK,
                  true
               );
            }

            var17 = var11 + var13;
            var10001 = var14 / 2.0F;
         }

         var17 -= var10001;
      }

      float var15 = var17;
      float var16 = var12 + var14 / 2.0F;
      var0.push();
      long var21;
      int var18 = (var21 = var6 - 1L) == 0L ? 0 : (var21 < 0L ? -1 : 1);
      var0.rotateAround(var8, var15, var16 + 4.0F);
      if (var18 >= 0) {
         var0.icon(var2, var15, var16, 10.5F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(a(26960, 5562320932710003754L ^ var6)), -1, var4));
         dev.purxiy.gfx.GfxAlphaDepth var19 = var0;
         if (var10 == 0) {
            label38: {
               var0.pop();
               if (var6 > 1L) {
                  if (!(var4 > 0.02F)) {
                     break label38;
                  }

                  var0.pushClip(var11, var12, var13 - var14 + 4.0F, var14, var14 / 2.0F);
                  var0.pushAlpha(Math.min(1.0F, var4 * 1.4F));
                  var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var3, var11 + 9.0F, var12 + var14 / 2.0F, 7.6F, -1, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
                  var0.popAlpha();
               }

               var0.popClip();
            }

            var19 = var0;
         }

         var19.pop();
      }
   }

   private static void v(dev.purxiy.gfx.GfxAlphaDepth var0, class_437 var1, int var2, long var3, int var5, float var6) {
      long var7 = var3 ^ 133484421333730L;
      boolean var12 = false;
      float var13 = N.target(O ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(var6));
      M.clear();
      if (var13 < 0.003F) {
         d = new float[4];
      } else {
         float var14 = 178.0F;
         float var15 = 10.0F;
         float var16 = 44.0F;
         float var17 = var15 * 2.0F + var16 * 3.0F - 8.0F;
         float var18 = (float)var1.field_22789 - 8.0F - var14;
         float var19 = Math.max(4.0F, o[1] - 8.0F - var17);
         d = new float[]{var18, var19, var14, var17};
         float var20 = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.min(1.0F, var13));
         var0.push();
         float var21 = o[0] + o[2] / 2.0F;
         float var22 = o[1];
         var0.translate(var21, var22);
         var0.scale(0.9F + 0.1F * var20);
         var0.translate(-var21, -var22 + (1.0F - var20) * 6.0F);
         var0.pushAlpha(Math.min(1.0F, var13 * 1.3F));
         float var10002 = var19 + 4.0F;
         short var10007 = 21959;
         long var10008 = 4076890530072899186L ^ var3;
         var0.shadow(var18, var10002, var14, var17, 12.0F, 26.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(1711604496));
         var0.glow(var18, var19, var14, var17, 12.0F, 22.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.14F));
         short var10006 = 11116;
         long var41 = 8419061384190480603L ^ var3;
         var0.glass(var18, var19, var14, var17, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1205725112), 1.0F, 0.45F, 0.016F);
         var10006 = 18110;
         long var42 = 760208225146846487L ^ var3;
         var10007 = 28861;
         var10008 = 5133496316952939266L ^ var3;
         short var45 = 18909;
         long var10009 = 828089962555454069L ^ var3;
         short var47 = 19563;
         long var10010 = 5698516933681297369L ^ var3;
         var0.roundRectCorners(var18, var19, var14, var17, 12.0F, 385875967, 218103807, 16777215, 50331647);
         short var46 = 31874;
         var10009 = 1999717173738309432L ^ var3;
         short var49 = 11722;
         var10010 = 7599276845553505905L ^ var3;
         var0.roundRectOutlineGradient(var18, var19, var14, var17, 12.0F, 1.0F, 90.0F, 1090519039, 218103807);
         HomeModule var23 = dev.purxiy.features.home.HomeSounds.z;
         float var24 = var19 + var15;
         int var29 = -249033000 + -((char)-26855);
         float var10004 = var18 + var15;
         float var38 = var14 - var15 * 2.0F;
         boolean var9 = var13 > 0.6F;
         d(var0, "Time of day", var23.M, t, var10004, var24, var38, var2, var7, var5, var6, var9);
         int var30 = 249033000 + (char)-21324;
         var10004 = var18 + var15;
         float var10005 = var24 + var16;
         float var39 = var14 - var15 * 2.0F;
         var9 = var13 > 0.6F;
         d(var0, "Trees", var23.X, R, var10004, var10005, var39, var2, var7, var5, var6, var9);
         int var31 = -249033000 + -((char)-25996);
         var10004 = var18 + var15;
         var10005 = var24 + var16 * 2.0F;
         float var40 = var14 - var15 * 2.0F;
         var9 = var13 > 0.6F;
         d(var0, "Camera", var23.q, k, var10004, var10005, var40, var2, var7, var5, var6, var9);
         var0.popAlpha();
         var0.pop();
      }
   }

   private static void d(
      dev.purxiy.gfx.GfxAlphaDepth var0,
      String var1,
      dev.purxiy.core.setting.ModeSetting var2,
      String[][] var3,
      float var4,
      float var5,
      float var6,
      int var7,
      long var8,
      int var10,
      float var11,
      boolean var12
   ) {
      int var2x = 0;
      int var3x = 0;
      float var35 = 0.0F;
      long var10001 = var8 ^ 82913434335373L;
      int var13 = (int)((var8 ^ 82913434335373L) >>> 32);
      int var14 = (int)((var8 ^ 82913434335373L) << 32 >>> 48);
      int var15 = (int)(var10001 << 48 >>> 48);
      var10001 = var8 ^ 115635116967556L;
      int var16 = (int)((var8 ^ 115635116967556L) >>> 32);
      int var17 = (int)((var8 ^ 115635116967556L) << 32 >>> 48);
      int var18 = (int)(var10001 << 48 >>> 48);
      String var20 = dev.purxiy.core.i18n.I18n.display(var1).toString().toUpperCase(Locale.ROOT);
      float var10004 = var4 + 1.0F;
      float var10005 = var5 + 4.0F;
      short var10007 = 14735;
      long var10008 = 6177289294184841437L ^ var8;
      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var20, var10004, var10005, 6.3F, dev.purxiy.ui.theme.ThemeUniforms.tint(-6647112), dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, 0.12F);
      boolean var19 = false;
      FontResource var37 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
      CharSequence var10002 = var2.get();
      float var10003 = var4 + var6 - 1.0F;
      var10004 = var5 + 4.0F;
      short var10006 = 26782;
      long var56 = 6822352138156954058L ^ var8;
      var0.text(var37, var10002, var10003, var10004, 7.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-1185793), dev.purxiy.gfx.font.FontMode2.RIGHT, FontMode.MIDDLE);
      float var21 = var5 + 11.0F;
      float var22 = 22.0F;
      var10005 = var22 / 2.0F;
      var10006 = 11555;
      long var57 = 7567727862876968053L ^ var8;
      var0.roundRect(var4, var21, var6, var22, var10005, 352321535);
      float var23 = var6 / (float)var3.length;
      int var24 = 0;

      while (var24 < var3.length) {
         String var25;
         String var26;
         float var27;
         int var34;
         label64: {
            label63: {
               var25 = var3[var24][0];
               var26 = var2.id() + ":" + var25;
               var27 = var4 + (float)var24 * var23;
               boolean var10000 = var12;
               if (!var19) {
                  if (!var12) {
                     break label63;
                  }

                  var34 = var7;
                  if (var19) {
                     break label64;
                  }

                  var10000 = b(var16, (short)var17, (float)var7, (float)var10, (short)var18, var27, var21, var23, var22);
               }

               if (var10000) {
                  var34 = 1;
                  break label64;
               }
            }

            var34 = 0;
         }

         int var28 = var34;
         if (var28 != 0) {
            U = var26;
         }

         float var31;
         float var32;
         label50: {
            float var33;
            label73: {
               dev.purxiy.core.asset.AssetHelper_O var29 = v.computeIfAbsent(var26, var0x -> dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F));
               int var41 = 1297986210 - (char)-1576;
               int var44 = -1297855140 + -((char)-6910);
               int var48 = (int)var8;
               dev.purxiy.core.asset.AssetHelper_O var30 = v.computeIfAbsent(var26 + "#on", var5x -> {
                  long var6x = (long)var13 << 32 | (long)var2x << 48 >>> 32 | (long)var3x << 48 >>> 48;
                  return dev.purxiy.core.asset.AssetHelper_O.smooth(var2.is(var25) ? 1.0F : 0.0F);
               });
               var31 = var29.target(var28 != 0 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var11));
               var32 = var30.target(var2.is(var25) ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var11));
               var33 = 2.0F;
               var35 = var32;
               float var38 = 0.01F;
               if (!var19) {
                  if (var32 > 0.01F) {
                     var0.pushAlpha(var32);
                     var0.glow(
                        var27 + var33,
                        var21 + var33,
                        var23 - var33 * 2.0F,
                        var22 - var33 * 2.0F,
                        (var22 - var33 * 2.0F) / 2.0F,
                        10.0F,
                        dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.3F)
                     );
                     var0.roundRectGradient(
                        var27 + var33,
                        var21 + var33,
                        var23 - var33 * 2.0F,
                        var22 - var33 * 2.0F,
                        (var22 - var33 * 2.0F) / 2.0F,
                        0.0F,
                        dev.purxiy.ui.theme.ThemePalette.INDIGO,
                        dev.purxiy.ui.theme.ThemePalette.MAGENTA
                     );
                     float var39 = var27 + var33;
                     float var42 = var21 + var33;
                     var10003 = var23 - var33 * 2.0F;
                     var10004 = var22 - var33 * 2.0F;
                     var10005 = (var22 - var33 * 2.0F) / 2.0F;
                     var10006 = 4071;
                     long var58 = 357915138962667196L ^ var8;
                     var10007 = 14641;
                     var10008 = 2303036406798745710L ^ var8;
                     short var61 = 24505;
                     long var10009 = 8816841377138861795L ^ var8;
                     short var62 = 18909;
                     long var10010 = 827974079027572887L ^ var8;
                     var0.roundRectCorners(var39, var42, var10003, var10004, var10005, 822083583, 486539263, 16777215, 16777215);
                     var0.popAlpha();
                  }

                  var35 = var31;
                  if (var19) {
                     break label73;
                  }

                  var38 = 0.01F;
               }

               if (!(var35 > var38)) {
                  break label50;
               }

               var35 = var32;
            }

            if (var35 < 0.99F) {
               var0.roundRect(
                  var27 + var33,
                  var21 + var33,
                  var23 - var33 * 2.0F,
                  var22 - var33 * 2.0F,
                  (var22 - var33 * 2.0F) / 2.0F,
                  dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.09F * var31)
               );
            }
         }

         String var40 = var3[var24][1];
         float var43 = var27 + var23 / 2.0F;
         var10003 = var21 + var22 / 2.0F;
         short var52 = 22924;
         long var55 = 2739616064990109906L ^ var8;
         var0.icon(var40, var43, var10003, 10.5F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-5199668), -1, var31), -1, var32));
         M.put(var26, new float[]{var27, var21, var23, var22});
         var24++;
         if (var19) {
            break;
         }
      }
   }

   public static boolean mouseClicked(double var0, double var2, int var4) {
      long var5 = 68913576697420L;
      long var7 = var5 ^ 29959533093396L;
      long var9 = var5 ^ 90002990362193L;
      if (var4 != 0) {
         return O && L(var7, (float)var0, (float)var2, d);
      } else {
         float var11 = (float)var0;
         float var12 = (float)var2;
         if (O) {
            for (Entry var14 : M.entrySet()) {
               if (L(var7, var11, var12, (float[])var14.getValue())) {
                  J((String)var14.getKey(), var9);
                  return true;
               }
            }

            if (L(var7, var11, var12, d)) {
               return true;
            }

            if (!L(var7, var11, var12, o)) {
               j();
               return true;
            }
         }

         if (L(var7, var11, var12, e)) {
            dev.purxiy.features.home.HomeSounds.get().regrow();
            l.impulse(6.0F);
            dev.purxiy.features.home.HomeSounds.play(HomeMode.x);
            return true;
         } else if (L(var7, var11, var12, o)) {
            if (O) {
               j();
            } else {
               O = true;
               dev.purxiy.features.home.HomeSounds.play(HomeMode.M);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static int maskPointer(int var0) {
      long var1 = 26530135646975L;
      long var3 = var1 ^ 67840239345319L;
      class_310 var5 = class_310.method_1551();
      float var6 = (float)var5.field_1729.method_68879(var5.method_22683());
      float var7 = (float)var5.field_1729.method_68883(var5.method_22683());
      return !L(var3, var6, var7, e) && !L(var3, var6, var7, o) && (!O || !L(var3, var6, var7, d)) ? var0 : -10000;
   }

   static void devPopover() {
      O = !O;
   }

   public static boolean allowKey(int var0) {
      if (var0 == 256 && O) {
         j();
         return false;
      } else {
         return true;
      }
   }

   private static void j() {
      O = false;
      dev.purxiy.features.home.HomeSounds.play(HomeMode.u);
      dev.purxiy.features.home.HomeSounds.persist();
   }

   private static void J(String var0, long var1) {
      boolean var3;
      String[] var4;
      HomeModule var5;
      int var10000;
      var4 = var0.split(":", 2);
      var5 = dev.purxiy.features.home.HomeSounds.z;
      String var7 = var4[0];
      var3 = false;
      byte var8 = -1;
      var10000 = var7.hashCode();
      label43:
      if (!var3) {
         switch (var10000) {
            case 3560141:
               var10000 = ((var7.equals("time")) ? 1 : 0);
               if (var3) {
                  break label43;
               }

               if (var10000 == 0) {
                  break;
               }

               var8 = 0;
               if (!var3) {
                  break;
               }
            case 110624917:
               int var10 = 1158003450 + (char)-8501;
               int var11 = -1158003450 + -((char)-3157);
               int var12 = (int)var1;
               var10000 = ((var7.equals("trees")) ? 1 : 0);
               if (var3) {
                  break label43;
               }

               if (var10000 != 0) {
                  var8 = 1;
               }
         }

         var10000 = var8;
      }
      dev.purxiy.core.setting.ModeSetting var6 = switch (var10000) {
         case 0 -> var5.M;
         case 1 -> var5.X;
         default -> var5.q;
      };
      if (!var3) {
         if (var6.is(var4[1])) {
            return;
         }

         var6.set(var4[1]);
      }

      dev.purxiy.features.home.HomeSounds.play(HomeMode.h);
   }

   private static boolean L(long var0, float var2, float var3, float[] var4) {
      if (var4 == null) return false;
      long var10001 = var0 ^ 32922625059777L;
      int var5 = (int)((var0 ^ 32922625059777L) >>> 32);
      int var6 = (int)((var0 ^ 32922625059777L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      return b(var5, (short)var6, var2, var3, (short)var7, var4[0], var4[1], var4[2], var4[3]);
   }

   private static boolean b(int var0, short var1, float var2, float var3, short var4, float var5, float var6, float var7, float var8) {
      boolean var11 = false;
      return var7 > 0.0F && var2 >= var5 && var3 >= var6 && var2 < var5 + var7 && var3 < var6 + var8;
   }

   private static float b(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }
   static {
      long var13 = 72734682214906L;
      String[] var11 = new String[40];
      int var9 = 0;
      String var8 = "¹\u0081\u0016]¶/Ì\u0004Á\u0019ýÆ\u00037¦Ç\u0007Ñ±\u0000ñ\u00033\u0094\n\u0019É±¶*ð(»\t\u009f\nX:\u0099È/?\u0088B\u001d \u0005n\u008fÃTj\t4lK\u00103p¼$ã\u0005¦¶f>\u008d\u00060¸\u001fØ\u0002n\u0005{[\u0086öÔ\u0005`¼\u00022R\u0007\u0002Ì\u0084±{0w\u00034²a\u0006;8sëb\u001e\u0006DÂ©4M$\u0005\u0088.\u0013\u0097ô\u0005nØ\u0000\u0086\u0004\t¥¨®2å¥Pt³\u0006vAóý\u0089\u0082\u0005[/A@:\tGaÃM«÷\u0003S\u0014\u0005ÞyñÌÔ\u0006ª¼ID,\u0006\u0005\u0080\u0087I\n)\u0006Þ¤Þø£½\u000bv\u0082/µ»Û\u000eãZk\u001e\u000e$\u008aIÌsÿ¸Nâð©'P.\u0004¬2#É\u0003Ò@Å\u0003\u0018Ëx\u0005ïãkí\u0089\tp±ó\u001eoØ*]\u0098\u0005ÿÔ1\u007f\u008b\u0012²¤pÕ\u0091ë³VV\u007f\u0019º®G´K\u0006;\u0005µ5\u0084àÇ\u0005½@z\u0095K\u0004w\u007fK\u000b";
      int var10 = "¹\u0081\u0016]¶/Ì\u0004Á\u0019ýÆ\u00037¦Ç\u0007Ñ±\u0000ñ\u00033\u0094\n\u0019É±¶*ð(»\t\u009f\nX:\u0099È/?\u0088B\u001d \u0005n\u008fÃTj\t4lK\u00103p¼$ã\u0005¦¶f>\u008d\u00060¸\u001fØ\u0002n\u0005{[\u0086öÔ\u0005`¼\u00022R\u0007\u0002Ì\u0084±{0w\u00034²a\u0006;8sëb\u001e\u0006DÂ©4M$\u0005\u0088.\u0013\u0097ô\u0005nØ\u0000\u0086\u0004\t¥¨®2å¥Pt³\u0006vAóý\u0089\u0082\u0005[/A@:\tGaÃM«÷\u0003S\u0014\u0005ÞyñÌÔ\u0006ª¼ID,\u0006\u0005\u0080\u0087I\n)\u0006Þ¤Þø£½\u000bv\u0082/µ»Û\u000eãZk\u001e\u000e$\u008aIÌsÿ¸Nâð©'P.\u0004¬2#É\u0003Ò@Å\u0003\u0018Ëx\u0005ïãkí\u0089\tp±ó\u001eoØ*]\u0098\u0005ÿÔ1\u007f\u008b\u0012²¤pÕ\u0091ë³VV\u007f\u0019º®G´K\u0006;\u0005µ5\u0084àÇ\u0005½@z\u0095K\u0004w\u007fK\u000b"
         .length();
      char var7 = 7;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label65: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var12 = 0;
               var36 = var24;
               int _vf_len_1 = var10003;
               char[] var46;
               int var10004;
               if (var10003 <= 1) {
                  var46 = var24;
                  var10004 = var12;
               } else {
                  var36 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var46 = var24;
                  var10004 = var12;
               }

               while (true) {
                  var46[var10004] = (char)(var46[var10004] ^ switch (var12 % 7) {
                     case 0 -> 123;
                     case 1 -> 86;
                     case 2 -> 61;
                     case 3 -> 14;
                     case 4 -> 25;
                     case 5 -> 10;
                     default -> 24;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var46 = var36;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var46 = var36;
                     var10004 = var12;
                  }
               }
            }

            String var53 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var53;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[40];
                     long[] var4 = new long[19];
                     int var1 = 0;
                     String var2 = "\u0019¶\u001a\u0015\u008cÜ©¤µr=\rD\u0015ùûm¬Ïé\u009fÓ\u000b\u008b)~¼¥=)ÚÂ\u0013Ì^~yN\u001fvÛ\u009a¹²¨¹(ùÙÉ,tu\u0003Öø\u000bÒ\u0093\\Í?Ñ\u001cL\u0080D2±2\u0006L-Hí\u0091\b\u0095r\u0082C:Ì\u007fÆô^Ê\u0091ósÝZ]j#\u0011\u0080\u0015\u001a\u008d\u001e\u008fg\u0013)ÙÙÊÝ\u008bmªò½ `þj\u0096Úºü\u0091á,ÖÒñ52`\u009b÷`í";
                     int var3 = "\u0019¶\u001a\u0015\u008cÜ©¤µr=\rD\u0015ùûm¬Ïé\u009fÓ\u000b\u008b)~¼¥=)ÚÂ\u0013Ì^~yN\u001fvÛ\u009a¹²¨¹(ùÙÉ,tu\u0003Öø\u000bÒ\u0093\\Í?Ñ\u001cL\u0080D2±2\u0006L-Hí\u0091\b\u0095r\u0082C:Ì\u007fÆô^Ê\u0091ósÝZ]j#\u0011\u0080\u0015\u001a\u008d\u001e\u008fg\u0013)ÙÙÊÝ\u008bmªò½ `þj\u0096Úºü\u0091á,ÖÒñ52`\u009b÷`í"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var31 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var31 = var1++;
                        long var42 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var54 = -1;

                        while (true) {
                           long var70 = var42 ^ var13;
                           switch (var54) {
                              case 0:
                                 var19[var31] = var70;
                                 if (var0 >= var3) {
                                    c = var4;
                                    f = new Integer[19];
                                    r = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                                    S = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                                    K = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                                    l = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
                                    W = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
                                    N = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                                    q = dev.purxiy.core.asset.AssetHelper_O.bouncy(0.0F);
                                    v = new HashMap<>();
                                    e = new float[4];
                                    o = new float[4];
                                    d = new float[4];
                                    M = new HashMap<>();
                                    m = 10.0F;
                                    String[][] var20 = new String[5][];
                                    String[] var56 = new String[2];
                                    int var71 = -588897510 + -((char)-13605);
                                    var56[0] = "Morning";
                                    var71 = -588897510 + -((char)-13593);
                                    var56[1] = "sunrise";
                                    var20[0] = var56;
                                    String[] var57 = new String[2];
                                    var71 = -588897510 + -((char)-13604);
                                    var57[0] = "Day";
                                    var71 = -588897510 + -((char)-13591);
                                    var57[1] = "sun";
                                    var20[1] = var57;
                                    String[] var58 = new String[2];
                                    var71 = -588897510 + -((char)-13584);
                                    var58[0] = "Sunset";
                                    var71 = -588897510 + -((char)-13602);
                                    var58[1] = "sunset";
                                    var20[2] = var58;
                                    String[] var59 = new String[2];
                                    var71 = -588897510 + -((char)-13601);
                                    var59[0] = "Night";
                                    var71 = -588897510 + -((char)-13561);
                                    var59[1] = "moon-star";
                                    var20[3] = var59;
                                    String[] var60 = new String[2];
                                    var71 = -588897510 + -((char)-13580);
                                    var60[0] = "Real time";
                                    var71 = -588897510 + -((char)-13558);
                                    var60[1] = "clock";
                                    var20[4] = var60;
                                    t = var20;
                                    String[][] var21 = new String[5][];
                                    String[] var61 = new String[2];
                                    var71 = -588897510 + -((char)-13588);
                                    var61[0] = "Oak";
                                    var71 = -588897510 + -((char)-13582);
                                    var61[1] = "tree-deciduous";
                                    var21[0] = var61;
                                    String[] var62 = new String[2];
                                    var71 = -588897510 + -((char)-13579);
                                    var62[0] = "Birch";
                                    var71 = -588897510 + -((char)-13565);
                                    var62[1] = "trees";
                                    var21[1] = var62;
                                    String[] var63 = new String[2];
                                    var71 = -588897510 + -((char)-13578);
                                    var63[0] = "Cherry";
                                    var71 = -588897510 + -((char)-13563);
                                    var63[1] = "flower-2";
                                    var21[2] = var63;
                                    String[] var64 = new String[2];
                                    var71 = -588897510 + -((char)-13600);
                                    var64[0] = "Spruce";
                                    var71 = -588897510 + -((char)-13594);
                                    var64[1] = "tree-pine";
                                    var21[3] = var64;
                                    String[] var65 = new String[2];
                                    var71 = -588897510 + -((char)-13560);
                                    var65[0] = "Mixed";
                                    var71 = -588897510 + -((char)-13590);
                                    var65[1] = "shuffle";
                                    var21[4] = var65;
                                    R = var21;
                                    String[][] var22 = new String[3][];
                                    String[] var66 = new String[2];
                                    var71 = -588897510 + -((char)-13586);
                                    var66[0] = "Orbit";
                                    var71 = -588897510 + -((char)-13575);
                                    var66[1] = "rotate-3d";
                                    var22[0] = var66;
                                    String[] var67 = new String[2];
                                    var71 = -588897510 + -((char)-13562);
                                    var67[0] = "Drift";
                                    var71 = -588897510 + -((char)-13564);
                                    var67[1] = "wind";
                                    var22[1] = var67;
                                    String[] var68 = new String[2];
                                    var71 = -588897510 + -((char)-13577);
                                    var68[0] = "Still";
                                    var71 = -588897510 + -((char)-13585);
                                    var68[1] = "pause";
                                    var22[2] = var68;
                                    k = var22;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var31] = var70;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "Ó\u0001\u000eÌ.ío\u008f®Þ¡[A}\u009dM";
                                 var3 = "Ó\u0001\u000eÌ.ío\u008f®Þ¡[A}\u009dM".length();
                                 var0 = 0;
                           }

                           int var33 = var0;
                           var0 += 8;
                           var5 = var2.substring(var33, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var31 = var1++;
                           var42 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var54 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  if (var9 >= var11.length) {
                     break label70;
                  }
                  var11[var9++] = var53;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "PV\u009d\u0098ê3\u0082R\u0005ôÑi¤£";
                  var10 = "PV\u009d\u0098ê3\u0082R\u0005ôÑi¤£".length();
                  var7 = '\b';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 10697) & 65535;
      if (b == null || var3 < 0 || var3 >= b.length) return "";
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 207;
            case 1 -> 143;
            case 2 -> 125;
            case 3 -> 22;
            case 4 -> 27;
            case 5 -> 158;
            case 6 -> 193;
            case 7 -> 17;
            case 8 -> 37;
            case 9 -> 14;
            case 10 -> 220;
            case 11 -> 248;
            case 12 -> 76;
            case 13 -> 231;
            case 14 -> 168;
            case 15 -> 46;
            case 16 -> 106;
            case 17 -> 52;
            case 18 -> 190;
            case 19 -> 28;
            case 20 -> 150;
            case 21 -> 229;
            case 22 -> 47;
            case 23 -> 11;
            case 24 -> 172;
            case 25 -> 35;
            case 26 -> 85;
            case 27 -> 90;
            case 28 -> 159;
            case 29 -> 243;
            case 30 -> 254;
            case 31 -> 64;
            case 32 -> 100;
            case 33 -> 163;
            case 34 -> 31;
            case 35 -> 96;
            case 36 -> 8;
            case 37 -> 253;
            case 38 -> 87;
            case 39 -> 140;
            case 40 -> 63;
            case 41 -> 127;
            case 42 -> 202;
            case 43 -> 128;
            case 44 -> 6;
            case 45 -> 227;
            case 46 -> 144;
            case 47 -> 134;
            case 48 -> 26;
            case 49 -> 129;
            case 50 -> 115;
            case 51 -> 166;
            case 52 -> 226;
            case 53 -> 178;
            case 54 -> 24;
            case 55 -> 97;
            case 56 -> 206;
            case 57 -> 239;
            case 58 -> 38;
            case 59 -> 91;
            case 60 -> 235;
            case 61 -> 139;
            case 62 -> 29;
            case 63 -> 156;
            case 64 -> 152;
            case 65 -> 80;
            case 66 -> 157;
            case 67 -> 69;
            case 68 -> 99;
            case 69 -> 33;
            case 70 -> 113;
            case 71 -> 203;
            case 72 -> 251;
            case 73 -> 2;
            case 74 -> 83;
            case 75 -> 145;
            case 76 -> 57;
            case 77 -> 108;
            case 78 -> 79;
            case 79 -> 233;
            case 80 -> 218;
            case 81 -> 23;
            case 82 -> 183;
            case 83 -> 138;
            case 84 -> 0;
            case 85 -> 148;
            case 86 -> 16;
            case 87 -> 197;
            case 88 -> 67;
            case 89 -> 238;
            case 90 -> 60;
            case 91 -> 194;
            case 92 -> 131;
            case 93 -> 165;
            case 94 -> 3;
            case 95 -> 164;
            case 96 -> 169;
            case 97 -> 44;
            case 98 -> 205;
            case 99 -> 7;
            case 100 -> 78;
            case 101 -> 123;
            case 102 -> 88;
            case 103 -> 230;
            case 104 -> 214;
            case 105 -> 73;
            case 106 -> 70;
            case 107 -> 21;
            case 108 -> 110;
            case 109 -> 217;
            case 110 -> 41;
            case 111 -> 199;
            case 112 -> 36;
            case 113 -> 222;
            case 114 -> 221;
            case 115 -> 146;
            case 116 -> 208;
            case 117 -> 4;
            case 118 -> 1;
            case 119 -> 118;
            case 120 -> 176;
            case 121 -> 246;
            case 122 -> 252;
            case 123 -> 101;
            case 124 -> 89;
            case 125 -> 180;
            case 126 -> 48;
            case 127 -> 12;
            case 128 -> 209;
            case 129 -> 10;
            case 130 -> 103;
            case 131 -> 62;
            case 132 -> 107;
            case 133 -> 92;
            case 134 -> 93;
            case 135 -> 249;
            case 136 -> 182;
            case 137 -> 34;
            case 138 -> 54;
            case 139 -> 77;
            case 140 -> 124;
            case 141 -> 245;
            case 142 -> 137;
            case 143 -> 102;
            case 144 -> 195;
            case 145 -> 187;
            case 146 -> 66;
            case 147 -> 15;
            case 148 -> 186;
            case 149 -> 223;
            case 150 -> 59;
            case 151 -> 86;
            case 152 -> 117;
            case 153 -> 211;
            case 154 -> 237;
            case 155 -> 53;
            case 156 -> 170;
            case 157 -> 179;
            case 158 -> 42;
            case 159 -> 130;
            case 160 -> 43;
            case 161 -> 200;
            case 162 -> 177;
            case 163 -> 241;
            case 164 -> 98;
            case 165 -> 132;
            case 166 -> 185;
            case 167 -> 45;
            case 168 -> 216;
            case 169 -> 133;
            case 170 -> 112;
            case 171 -> 109;
            case 172 -> 75;
            case 173 -> 55;
            case 174 -> 151;
            case 175 -> 188;
            case 176 -> 19;
            case 177 -> 225;
            case 178 -> 84;
            case 179 -> 155;
            case 180 -> 119;
            case 181 -> 74;
            case 182 -> 58;
            case 183 -> 213;
            case 184 -> 198;
            case 185 -> 174;
            case 186 -> 5;
            case 187 -> 196;
            case 188 -> 153;
            case 189 -> 184;
            case 190 -> 201;
            case 191 -> 95;
            case 192 -> 189;
            case 193 -> 104;
            case 194 -> 61;
            case 195 -> 105;
            case 196 -> 116;
            case 197 -> 173;
            case 198 -> 232;
            case 199 -> 114;
            case 200 -> 49;
            case 201 -> 136;
            case 202 -> 30;
            case 203 -> 94;
            case 204 -> 204;
            case 205 -> 224;
            case 206 -> 142;
            case 207 -> 65;
            case 208 -> 68;
            case 209 -> 236;
            case 210 -> 126;
            case 211 -> 25;
            case 212 -> 121;
            case 213 -> 242;
            case 214 -> 160;
            case 215 -> 175;
            case 216 -> 13;
            case 217 -> 219;
            case 218 -> 240;
            case 219 -> 141;
            case 220 -> 71;
            case 221 -> 192;
            case 222 -> 212;
            case 223 -> 39;
            case 224 -> 255;
            case 225 -> 228;
            case 226 -> 162;
            case 227 -> 135;
            case 228 -> 18;
            case 229 -> 51;
            case 230 -> 191;
            case 231 -> 215;
            case 232 -> 247;
            case 233 -> 32;
            case 234 -> 20;
            case 235 -> 250;
            case 236 -> 40;
            case 237 -> 154;
            case 238 -> 72;
            case 239 -> 81;
            case 240 -> 234;
            case 241 -> 161;
            case 242 -> 147;
            case 243 -> 244;
            case 244 -> 82;
            case 245 -> 167;
            case 246 -> 210;
            case 247 -> 120;
            case 248 -> 56;
            case 249 -> 171;
            case 250 -> 149;
            case 251 -> 9;
            case 252 -> 181;
            case 253 -> 122;
            case 254 -> 111;
            default -> 50;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10310;
      if (f == null || var3 < 0 || var3 >= f.length) return 0;
      if (f[var3] == null) {
         f[var3] = (int)(c[var3] ^ var1);
      }

      return f[var3];
   }
}
