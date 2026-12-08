package dev.purxiy.features.mount;

import net.minecraft.class_1074;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

public final class MountISO885912 {
   private static final float I = 20.0F;
   private static final float n = 7.0F;
   private static final float b = 3.5F;
   private static final float y = 13.0F;
   private static final float Q = 6.0F;
   private static final float o = 8.0F;
   private static final float c = 8.5F;
   private static final float M = 10.0F;
   private static final float S = 14.0F;
   private static final float O = 0.62F;
   private static Matrix4f G;
   private static Vector4f g;
   private static dev.purxiy.core.asset.AssetHelper_O j;
   private static dev.purxiy.core.asset.AssetHelper_O i;
   private static class_243 f;
   private static class_638 x;
   private static boolean E;
   private static boolean a;
   private static final String[] d;
   private static final String[] e;
   private static long[] h;
   private static Integer[] k;

   private MountISO885912() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      E = true;
      x = class_310.method_1551().field_1687;
      f = var0.method_71156();
      G.set(var2).mul(var1);
   }

   public static void reset() {
      j.snap(0.0F);
      i.snap(0.0F);
      a = false;
      E = false;
      x = null;
   }

   public static void render() {
      long var0 = 97821362324679L;
      long var2 = var0 ^ 4210769697384L;
      long var4 = var0 ^ 88141302381806L;
      long var6 = (var0 ^ 111068091988959L) >>> 8;
      int var8 = (int)((var0 ^ 111068091988959L) << 56 >>> 56);
      int var9 = (int)((var0 ^ 2700545117228L) >>> 48);
      long var10 = (var0 ^ 2700545117228L) << 16 >>> 16;
      long var10001 = var0 ^ 134004731754261L;
      int var12 = (int)((var0 ^ 134004731754261L) >>> 32);
      int var13 = (int)((var0 ^ 134004731754261L) << 32 >>> 48);
      int var14 = (int)(var10001 << 48 >>> 48);
      class_310 var15 = class_310.method_1551();
      MountModule var16 = dev.purxiy.features.mount.MountDrawn.K;
      boolean var17 = E;
      E = false;
      if (var17
         && x == var15.field_1687
         && dev.purxiy.features.mount.MountSounds2.available(var15)
         && var16.c.enabled()
         && dev.purxiy.features.mount.MountSounds2.visible()
         && !dev.purxiy.features.mount.MountSounds2.mounted()
         && var16.z.key() != -1
         && !var15.field_1690.field_1842
         && var15.field_1755 == null
         && var15.method_18506() == null) {
         float var18 = dev.purxiy.features.mount.MountPipeline.partialTick();
         class_243 var19 = dev.purxiy.features.mount.MountSounds2.renderPosition(var18);
         double var20 = var15.field_1724.method_73189().method_1022(var19);
         if (!(var20 > 7.0) && !(dev.purxiy.features.mount.MountSounds2.boarding(var18) > 0.05F)) {
            double var22 = Math.toRadians((double)dev.purxiy.features.mount.MountSounds2.yaw(var18));
            double var24 = Math.cos(var22);
            double var26 = Math.sin(var22);
            class_243 var28 = f.method_1020(var19);
            float var29 = var24 * var28.field_1352 + var26 * var28.field_1350 < 0.0 ? -1.0F : 1.0F;
            MountVehicles.w var30 = dev.purxiy.features.mount.MountSounds2.spec();
            float var31 = var30.height() * 0.62F;
            float var32 = var30.bike() ? 0.36F : var30.halfWidth() * 0.94F;
            class_243 var33 = dev.purxiy.features.mount.MountPipeline.worldPoint(var29 * var32, var31, 0.0F, var18);
            if (i(var6, (byte)var8, var15, var33) && i(var6, (byte)var8, var15, var19.method_1031(0.0, 0.7, 0.0))) {
               dev.purxiy.gfx.GfxAlphaDepth var34 = dev.purxiy.gfx.GfxPurxiyHUD.get().hudCanvas();
               if (!f(var2, var33)) {
                  S();
               } else {
                  float var35 = (g.x / g.w * 0.5F + 0.5F) * var34.width();
                  float var36 = (0.5F - g.y / g.w * 0.5F) * var34.height();
                  if (!f(var2, var19.method_1031(0.0, (double)var31, 0.0))) {
                     S();
                  } else {
                     float var37 = (g.x / g.w * 0.5F + 0.5F) * var34.width();
                     float var38 = var35 >= var37 ? 1.0F : -1.0F;
                     float var39 = dev.purxiy.gfx.GfxPurxiyHUD.get().delta();
                     boolean var40 = dev.purxiy.features.mount.MountSounds2.canEnter();
                     if (!a) {
                        i.snap(var40 ? 1.0F : 0.0F);
                        a = true;
                     }

                     float var41 = Math.clamp(i.target(var40 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var39)), 0.0F, 1.0F);
                     String var42 = dev.purxiy.features.mount.MountSounds2.boardKeyName();
                     int var59 = -812765070 + -23737;
                     String var43 = class_1074.method_4662("purxiy.mount.board", new Object[0]);
                     int var60 = -812765070 + -13219;
                     String var44 = class_1074.method_4662("purxiy.mount.approach", new Object[0]);
                     float var45 = Math.clamp(var34.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var42, 8.5F) + 8.0F, 13.0F, 72.0F);
                     float var46 = var34.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var43, 10.0F);
                     float var47 = var34.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var44, 10.0F);
                     float var48 = 3.5F + var45 + 6.0F + var46 + (var47 - var46) * (1.0F - var41) + 8.0F;
                     float var49 = 8.0F;
                     float var50 = var38 > 0.0F ? var35 + 14.0F : var35 - 14.0F - var48;
                     if (var50 < var49 || var50 + var48 > var34.width() - var49) {
                        var38 = -var38;
                        var50 = var38 > 0.0F ? var35 + 14.0F : var35 - 14.0F - var48;
                     }

                     if (!(var35 < var49)
                        && !(var35 > var34.width() - var49)
                        && !(var50 < var49)
                        && !(var50 + var48 > var34.width() - var49)
                        && !(var36 < 20.0F + var49)
                        && !(var36 > var34.height() - 20.0F - var49)) {
                        float var51 = Math.clamp(j.target(1.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var39)), 0.0F, 1.0F);
                        float var52 = (float)Math.clamp((7.0 - var20) / 1.2, 0.0, 1.0);
                        float var53 = var51 * var52;
                        if (!(var53 <= 0.005F)) {
                           float var54 = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
                           float var55 = 0.5F + 0.5F * (float)Math.sin((double)(var54 * 2.4F));
                           var34.push();
                           var34.pushAlpha(var53);
                           D(var34, var12, var35, (short)var13, var36, (char)var14, var38, var41);
                           float var56 = var38 > 0.0F ? var50 : var50 + var48;
                           var34.scaleAround(0.92F + 0.08F * var51, var56, var36);
                           var34.translate(var50, var36 - 10.0F);
                           F((short)var9, var34, var10, var48);
                           Y(var34, var4, var42, var45, var41, var55);
                           float var57 = 3.5F + var45 + 6.0F;
                           var34.pushClip(var57 - 1.0F, 0.0F, var48 - var57 - 2.0F, 20.0F);
                           if (var41 > 0.01F) {
                              var34.pushAlpha(var41);
                              var34.text(
                                 dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var43, var57, 10.0F, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
                              );
                              var34.popAlpha();
                           }

                           if (var41 < 0.99F) {
                              var34.pushAlpha(1.0F - var41);
                              var34.text(
                                 dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var44, var57, 10.0F, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
                              );
                              var34.popAlpha();
                           }

                           var34.popClip();
                           var34.popAlpha();
                           var34.pop();
                        }
                     } else {
                        S();
                     }
                  }
               }
            } else {
               S();
            }
         } else {
            S();
         }
      } else {
         S();
      }
   }

   private static void S() {
      j.snap(0.0F);
      a = false;
   }

   private static void D(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, float var2, short var3, float var4, char var5, float var6, float var7) {
      long var8 = (long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var5 << 48 >>> 48;
      boolean var10 = false;
      dev.purxiy.gfx.GfxAlphaDepth var10000 = var0;
      float var10001 = var2;
      float var10002 = var4;
      float var10003 = 2.2F;
      float var10004 = 3.0F;
      if (var1 >= 0) {
         var0.softCircle(var2, var4, 2.2F, 3.0F, a(27412, 9048162243899926536L ^ var8));
         if (var7 > 0.01F) {
            var0.glowCircle(var2, var4, 2.0F, 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.32F * var7));
         }

         var0.circle(
            var2, var4, 1.7F, dev.purxiy.gfx.GfxHelper_L.lerp(a(28813, 4840968332717863821L ^ var8), dev.purxiy.ui.theme.ThemeUniforms.tint(a(5195, 6640694699278161731L ^ var8)), var7)
         );
         var10000 = var0;
         var10001 = var2 + var6 * 4.0F;
         var10002 = var4;
         var10003 = var2;
         var10004 = var6 * 13.0F;
      }

      var10000.line(var10001, var10002, var10003 + var10004, var4, 1.0F, a(1284, 3630815548919170565L ^ var8), a(27594, 1664606142595606735L ^ var8));
   }

   private static void F(short var0, dev.purxiy.gfx.GfxAlphaDepth var1, long var2, float var4) {
      long var5;
      dev.purxiy.gfx.GfxAlphaDepth var10000;
      float var10001;
      float var10002;
      float var10003;
      float var10004;
      float var10005;
      label20: {
         label22: {
            var5 = (long)var0 << 48 | var2 << 16 >>> 16;
            boolean var7 = false;
            var10000 = var1;
            var10001 = 0.0F;
            var10002 = 0.0F;
            var10003 = var4;
            var10004 = 20.0F;
            var10005 = 7.0F;
            if (var0 >= 0) {
               var1.shadow(0.0F, 0.0F, var4, 20.0F, 7.0F, 10.0F, 0.0F, 0.0F, 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(13451, 9128762893805685951L ^ var5), 0.1364F));
               if (!dev.purxiy.loader.fabric.bridge.RenderBridge.hudLook().glass()) {
                  var1.roundRect(0.0F, 0.0F, var4, 20.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(17841, 6415452182451060103L ^ var5)), 0.4836F));
                  break label22;
               }

               var10000 = var1;
               var10001 = 0.0F;
               var10002 = 0.0F;
               var10003 = var4;
               var10004 = 20.0F;
               var10005 = 7.0F;
            }

            if (var0 < 0) {
               break label20;
            }

            var10000.glass(
               var10001,
               var10002,
               var10003,
               var10004,
               var10005,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(18531, 6064308317123244118L ^ var5)), 0.55F),
               0.62F,
               1.15F,
               0.012F
            );
         }

         var1.roundRectCorners(
            0.0F,
            0.0F,
            var4,
            20.0F,
            7.0F,
            dev.purxiy.gfx.GfxHelper_L.fade(a(13844, 6943520489041301033L ^ var5), 0.62F),
            dev.purxiy.gfx.GfxHelper_L.fade(a(28850, 5104035259039860864L ^ var5), 0.62F),
            a(22986, 4100115482267902452L ^ var5),
            a(22986, 4100115482267902452L ^ var5)
         );
         var10000 = var1;
         var10001 = 0.0F;
         var10002 = 0.0F;
         var10003 = var4;
         var10004 = 20.0F;
         var10005 = 7.0F;
      }

      var10000.roundRectOutlineGradient(
         var10001,
         var10002,
         var10003,
         var10004,
         var10005,
         1.0F,
         90.0F,
         dev.purxiy.gfx.GfxHelper_L.fade(a(21307, 2150280353456352012L ^ var5), 0.62F),
         dev.purxiy.gfx.GfxHelper_L.fade(a(13337, 1724209201204726818L ^ var5), 0.62F)
      );
   }

   private static void Y(dev.purxiy.gfx.GfxAlphaDepth var0, long var1, String var3, float var4, float var5, float var6) {
      float var8 = 3.5F;
      byte var7 = 0;
      short var10006 = 27047;
      long var10007 = 8816042677605736790L ^ var1;
      short var10008 = 3552;
      long var10009 = 2106025997428802834L ^ var1;
      var0.roundRectBordered(3.5F, 3.5F, var4, 13.0F, var8, 318767103, 1.0F, 486539263);
      int var10000 = var7;
      if (var1 >= 0L) {
         if (var7 != 0 || var1 < 0L) {
            return;
         }

         float var16;
         var10000 = (var16 = var5 - 0.01F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
      }

      if (var10000 > 0) {
         var0.glow(3.5F, 3.5F, var4, 13.0F, var8, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, (0.2F + 0.12F * var6) * var5));
         var0.pushAlpha(var5);
         var0.roundRectGradient(3.5F, 3.5F, var4, 13.0F, var8, 135.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.MAGENTA);
         byte var9 = 26;
         var10007 = 9121052807471155452L ^ var1;
         short var11 = 4914;
         long var12 = 2360488306268888015L ^ var1;
         var10008 = 8478;
         var10009 = 7762401733062978022L ^ var1;
         short var15 = 22986;
         long var10010 = 4100205389455593782L ^ var1;
         var0.roundRectCorners(3.5F, 3.5F, var4, 13.0F, var8, 872415231, 352321535, 16777215, 16777215);
         var0.popAlpha();
      }

      var0.textEllipsized(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         var3,
         3.5F + var4 / 2.0F,
         10.0F,
         8.5F,
         var4 - 6.0F,
         dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, -1, var5),
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private static boolean f(long var0, class_243 var2) {
      boolean var3 = false;
      if (var0 >= 1L) {
         g.set((float)(var2.field_1352 - f.field_1352), (float)(var2.field_1351 - f.field_1351), (float)(var2.field_1350 - f.field_1350), 1.0F);
         G.transform(g);
      }

      return Float.isFinite(g.w) && g.w > 0.05F && g.z >= -g.w && g.z <= g.w;
   }

   private static boolean i(long var0, byte var2, class_310 var3, class_243 var4) {
      long var5 = var0 << 8 | (long)var2 << 56 >>> 56;
      return var3.field_1687.method_17742(new class_3959(f, var4, class_3960.field_23142, class_242.field_1348, class_3726.method_16194())).method_17783()
         == class_240.field_1333;
   }
   static {
      _vf_static: {
      String[] var13 = new String[2];
      int var11 = 0;
      String var10 = "&aÖßL\u0014Ò^y`\u0093`\u001e¥ \\úò\u0015\u008b5cUúE\u0004t£%ÈÈu³ÒìHÜ\u0097\u009bæ";
      int var12 = "&aÖßL\u0014Ò^y`\u0093`\u001e¥ \\úò\u0015\u008b5cUúE\u0004t£%ÈÈu³ÒìHÜ\u0097\u009bæ".length();
      char var9 = 18;
      int var8 = -1;

      while (true) {
         char[] var28;
         label56: {
            char[] var10001 = var10.substring(++var8, var8 + var9).toCharArray();
            int var10003 = var10001.length;
            int var14 = 0;
            var28 = var10001;
            int var19 = var10003;
            char[] var37;
            int var10004;
            if (var10003 <= 1) {
               var37 = var10001;
               var10004 = var14;
            } else {
               var28 = var10001;
               var19 = var10003;
               if (var10003 <= var14) {
                  break label56;
               }

               var37 = var10001;
               var10004 = var14;
            }

            while (true) {
               var37[var10004] = (char)(var37[var10004] ^ switch (var14 % 7) {
                  case 0 -> 10;
                  case 1 -> 33;
                  case 2 -> 95;
                  case 3 -> 116;
                  case 4 -> 40;
                  case 5 -> 111;
                  default -> 52;
               });
               var14++;
               if (var19 == 0) {
                  var10004 = var19;
                  var37 = var28;
               } else {
                  if (var19 <= var14) {
                     break;
                  }

                  var37 = var28;
                  var10004 = var14;
               }
            }
         }

         String var44 = new String(var28).intern();
         int var23 = -1;
         var13[var11++] = var44;
         if ((var8 += var9) >= var12) {
            d = var13;
            e = new String[2];
            long var0 = 25672480312496L;
            long[] var6 = new long[18];
            int var3 = 0;
            String var4 = "2\u001e\u0094\"h\rü\u0019 £ê\u0081ö\u009a\bäØ\u0017ÈSÀ/\u0090¨Ý\u009a$\u0005ZàðÉ\u001aË¥^+[àÞ\u0001þGpó\u001cNt®3\u0018Æn8ª0\u000e§=ÄÏH3$\u0003¬ò\u0097æ\u009fõ\u008d2ó\u009f\u0002sT¨R\u0093õ¬\u0096ÜùÐ©\u0093¨\"ë\u0097Ã\u009aPuh¤Îù\u009c³\u00102Ãs\n\u008eFF\u0098Kk\u0002HI/w\u0086¢S\u0091\u0013¨\u007fb\u0080";
            int var5 = "2\u001e\u0094\"h\rü\u0019 £ê\u0081ö\u009a\bäØ\u0017ÈSÀ/\u0090¨Ý\u009a$\u0005ZàðÉ\u001aË¥^+[àÞ\u0001þGpó\u001cNt®3\u0018Æn8ª0\u000e§=ÄÏH3$\u0003¬ò\u0097æ\u009fõ\u008d2ó\u009f\u0002sT¨R\u0093õ¬\u0096ÜùÐ©\u0093¨\"ë\u0097Ã\u009aPuh¤Îù\u009c³\u00102Ãs\n\u008eFF\u0098Kk\u0002HI/w\u0086¢S\u0091\u0013¨\u007fb\u0080"
               .length();
            int var2 = 0;

            label40:
            while (true) {
               var23 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var23, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var10000 = var6;
               var23 = var3++;
               long var33 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte var45 = -1;

               while (true) {
                  long var48 = var33 ^ var0;
                  switch (var45) {
                     case 0:
                        var10000[var23] = var48;
                        if (var2 >= var5) {
                           h = var6;
                           k = new Integer[18];
                           G = new Matrix4f();
                           g = new Vector4f();
                           j = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                           i = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
                           f = class_243.field_1353;
                           break _vf_static;
                        }
                        break;
                     default:
                        var10000[var23] = var48;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var4 = "¢÷\u0000,\u00882×j\u008b\u0092¼0¢\u0082Ã\u009a";
                        var5 = "¢÷\u0000,\u00882×j\u008b\u0092¼0¢\u0082Ã\u009a".length();
                        var2 = 0;
                  }

                  int var26 = var2;
                  var2 += 8;
                  var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var10000 = var6;
                  var23 = var3++;
                  var33 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var9 = var10.charAt(var8);
      }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 459) & 65535;
      if (e[var3] == null) {
         char[] var4 = d[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 17;
            case 1 -> 194;
            case 2 -> 114;
            case 3 -> 26;
            case 4 -> 182;
            case 5 -> 3;
            case 6 -> 163;
            case 7 -> 156;
            case 8 -> 101;
            case 9 -> 229;
            case 10 -> 57;
            case 11 -> 207;
            case 12 -> 97;
            case 13 -> 153;
            case 14 -> 5;
            case 15 -> 10;
            case 16 -> 222;
            case 17 -> 142;
            case 18 -> 168;
            case 19 -> 6;
            case 20 -> 37;
            case 21 -> 8;
            case 22 -> 175;
            case 23 -> 130;
            case 24 -> 183;
            case 25 -> 158;
            case 26 -> 134;
            case 27 -> 205;
            case 28 -> 94;
            case 29 -> 77;
            case 30 -> 159;
            case 31 -> 185;
            case 32 -> 62;
            case 33 -> 244;
            case 34 -> 201;
            case 35 -> 174;
            case 36 -> 14;
            case 37 -> 89;
            case 38 -> 215;
            case 39 -> 131;
            case 40 -> 65;
            case 41 -> 32;
            case 42 -> 145;
            case 43 -> 119;
            case 44 -> 34;
            case 45 -> 71;
            case 46 -> 152;
            case 47 -> 103;
            case 48 -> 148;
            case 49 -> 110;
            case 50 -> 193;
            case 51 -> 176;
            case 52 -> 173;
            case 53 -> 11;
            case 54 -> 18;
            case 55 -> 171;
            case 56 -> 20;
            case 57 -> 170;
            case 58 -> 92;
            case 59 -> 240;
            case 60 -> 123;
            case 61 -> 210;
            case 62 -> 112;
            case 63 -> 100;
            case 64 -> 140;
            case 65 -> 161;
            case 66 -> 74;
            case 67 -> 227;
            case 68 -> 144;
            case 69 -> 203;
            case 70 -> 202;
            case 71 -> 132;
            case 72 -> 253;
            case 73 -> 254;
            case 74 -> 208;
            case 75 -> 172;
            case 76 -> 90;
            case 77 -> 125;
            case 78 -> 7;
            case 79 -> 68;
            case 80 -> 151;
            case 81 -> 51;
            case 82 -> 160;
            case 83 -> 178;
            case 84 -> 61;
            case 85 -> 60;
            case 86 -> 248;
            case 87 -> 63;
            case 88 -> 19;
            case 89 -> 147;
            case 90 -> 96;
            case 91 -> 137;
            case 92 -> 86;
            case 93 -> 233;
            case 94 -> 83;
            case 95 -> 155;
            case 96 -> 197;
            case 97 -> 169;
            case 98 -> 24;
            case 99 -> 88;
            case 100 -> 242;
            case 101 -> 84;
            case 102 -> 180;
            case 103 -> 35;
            case 104 -> 33;
            case 105 -> 12;
            case 106 -> 82;
            case 107 -> 150;
            case 108 -> 224;
            case 109 -> 1;
            case 110 -> 81;
            case 111 -> 138;
            case 112 -> 93;
            case 113 -> 28;
            case 114 -> 179;
            case 115 -> 157;
            case 116 -> 99;
            case 117 -> 206;
            case 118 -> 190;
            case 119 -> 214;
            case 120 -> 243;
            case 121 -> 167;
            case 122 -> 109;
            case 123 -> 135;
            case 124 -> 246;
            case 125 -> 196;
            case 126 -> 42;
            case 127 -> 165;
            case 128 -> 139;
            case 129 -> 23;
            case 130 -> 106;
            case 131 -> 128;
            case 132 -> 49;
            case 133 -> 124;
            case 134 -> 56;
            case 135 -> 2;
            case 136 -> 177;
            case 137 -> 15;
            case 138 -> 30;
            case 139 -> 136;
            case 140 -> 98;
            case 141 -> 79;
            case 142 -> 209;
            case 143 -> 230;
            case 144 -> 27;
            case 145 -> 228;
            case 146 -> 232;
            case 147 -> 54;
            case 148 -> 105;
            case 149 -> 141;
            case 150 -> 64;
            case 151 -> 250;
            case 152 -> 223;
            case 153 -> 149;
            case 154 -> 58;
            case 155 -> 235;
            case 156 -> 70;
            case 157 -> 212;
            case 158 -> 31;
            case 159 -> 181;
            case 160 -> 252;
            case 161 -> 122;
            case 162 -> 21;
            case 163 -> 39;
            case 164 -> 164;
            case 165 -> 211;
            case 166 -> 52;
            case 167 -> 55;
            case 168 -> 95;
            case 169 -> 189;
            case 170 -> 133;
            case 171 -> 245;
            case 172 -> 4;
            case 173 -> 43;
            case 174 -> 188;
            case 175 -> 186;
            case 176 -> 16;
            case 177 -> 44;
            case 178 -> 75;
            case 179 -> 126;
            case 180 -> 187;
            case 181 -> 69;
            case 182 -> 213;
            case 183 -> 25;
            case 184 -> 48;
            case 185 -> 239;
            case 186 -> 91;
            case 187 -> 117;
            case 188 -> 218;
            case 189 -> 120;
            case 190 -> 47;
            case 191 -> 66;
            case 192 -> 154;
            case 193 -> 72;
            case 194 -> 113;
            case 195 -> 0;
            case 196 -> 129;
            case 197 -> 116;
            case 198 -> 76;
            case 199 -> 220;
            case 200 -> 225;
            case 201 -> 111;
            case 202 -> 40;
            case 203 -> 184;
            case 204 -> 204;
            case 205 -> 104;
            case 206 -> 226;
            case 207 -> 191;
            case 208 -> 236;
            case 209 -> 85;
            case 210 -> 217;
            case 211 -> 219;
            case 212 -> 41;
            case 213 -> 249;
            case 214 -> 53;
            case 215 -> 102;
            case 216 -> 38;
            case 217 -> 73;
            case 218 -> 216;
            case 219 -> 143;
            case 220 -> 231;
            case 221 -> 45;
            case 222 -> 50;
            case 223 -> 166;
            case 224 -> 200;
            case 225 -> 22;
            case 226 -> 29;
            case 227 -> 80;
            case 228 -> 234;
            case 229 -> 107;
            case 230 -> 36;
            case 231 -> 162;
            case 232 -> 46;
            case 233 -> 237;
            case 234 -> 87;
            case 235 -> 78;
            case 236 -> 59;
            case 237 -> 247;
            case 238 -> 241;
            case 239 -> 115;
            case 240 -> 67;
            case 241 -> 198;
            case 242 -> 221;
            case 243 -> 13;
            case 244 -> 121;
            case 245 -> 108;
            case 246 -> 146;
            case 247 -> 255;
            case 248 -> 195;
            case 249 -> 251;
            case 250 -> 192;
            case 251 -> 118;
            case 252 -> 199;
            case 253 -> 9;
            case 254 -> 127;
            default -> 238;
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

         e[var3] = new String(var4).intern();
      }

      return e[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28894;
      if (k[var3] == null) {
         k[var3] = (int)(h[var3] ^ var1);
      }

      return k[var3];
   }
}
