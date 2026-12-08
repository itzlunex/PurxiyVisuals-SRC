package dev.purxiy.features.nametags;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

public final class TagPainter {
   public static final float W = 9.0F;
   public static final float l = 7.0F;
   public static final float E = 8.0F;
   public static int H;
   public static final float X = 118.0F;
   private static final float s = 17.0F;
   private static final float w = 6.0F;
   private static final float I = 27.0F;
   private static final float B = 8.0F;
   private static final float m = 3.0F;
   private static final float Y = 7.0F;
   private static final float V = 2.0F;
   private static final float n = 7.5F;
   private static final float S = 15.0F;
   private static final float O = 5.5F;
   private static final float r = 12.0F;
   private static final float P = 7.5F;
   private static final float a = 13.5F;
   private static int K;
   private static int U;
   private static int z;
   private static int F;
   public static int g;
   private static String b;
   private static long[] c;
   private static Integer[] d;

   private TagPainter() {
   }

   public static float measure(TagPainter.q var0) {
      long var1 = 55580168463164L;
      long var3 = var1 ^ 50677415412464L;
      long var5 = var1 ^ 132767789609255L;
      boolean var7 = var0.m != null;
      float var8 = var7 ? 27.0F : 17.0F;
      float var9 = V(var5, var0, var8);
      float var10 = var0.g.K + w(var0, var3);
      if (var7) {
         var10 = Math.max(var10, var0.m.K);
      }

      var0.A = var8;
      var0.L = Math.max(var8, var9 + var10 + 7.0F);
      return var0.L;
   }

   public static float height(TagPainter.q var0) {
      return var0.A;
   }

   public static void draw(dev.purxiy.gfx.GfxAlphaDepth var0, TagPainter.q var1, TagPainter.Look var2, float var3) {
      long var4 = 57018896886002L;
      long var6 = var4 ^ 69340648091935L;
      long var8 = var4 ^ 112346310156752L;
      long var10 = var4 ^ 96770146640971L;
      long var10001 = var4 ^ 11958998827629L;
      int var12 = (int)((var4 ^ 11958998827629L) >>> 56);
      int var13 = (int)((var4 ^ 11958998827629L) << 8 >>> 32);
      int var14 = (int)(var10001 << 40 >>> 40);
      var10001 = var4 ^ 137150990909537L;
      int var15 = (int)((var4 ^ 137150990909537L) >>> 32);
      int var16 = (int)((var4 ^ 137150990909537L) << 32 >>> 56);
      int var17 = (int)(var10001 << 40 >>> 40);
      long var18 = var4 ^ 133689778731753L;
      long var20 = var4 ^ 8464549580514L;
      boolean var22 = var1.m != null;
      float var23 = var1.L;
      float var24 = var1.A;
      float var25 = var22 ? 8.0F : 6.0F;
      boolean var26 = var2 == TagPainter.Look.h;
      boolean var27 = var1.R == 1;
      var0.push();
      var0.translate(-var23 / 2.0F, -var24);
      if (!var26) {
         O(var0, var15, var23, (byte)var16, var17, var24, var25, var2, var3);
      }

      if (var1.s > 0.01F) {
         float var28 = var1.s * var1.s;
         if (var26) {
            var0.glow(0.0F, 0.0F, var23, var24, var25, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.16F * var28));
         } else {
            var0.glow(0.0F, 0.0F, var23, var24, var25, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.2F * var28));
            var0.roundRectOutline(0.0F, 0.0F, var23, var24, var25, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-41852, 0.7F * var28));
         }
      }

      float var32 = V(var18, var1, var24);
      float var29 = var22 ? 9.5F : var24 / 2.0F - (var27 && !var26 ? 0.75F : 0.0F);
      if (var1.r != null || var1.K != null) {
         float var30 = var24 - 6.0F;
         float var31 = (var22 ? 8.0F : 6.0F) - 3.0F;
         if (var1.r != null) {
            T(var0, var1.r, 3.0F, 3.0F, var6, var30, var31, var26);
         } else {
            V(var0, var1.K, var10, 3.0F, 3.0F, var30, var31, var26);
         }
      }

      if (var26) {
         var1.g.drawShadow(var0, var32, var29, 1.0F);
      }

      var1.g.draw(var0, var32, var29);
      if (var22) {
         float var33 = 19.0F;
         if (var26) {
            var1.m.drawShadow(var0, var32, var33, 1.0F);
         }

         var1.m.draw(var0, var32, var33);
      }

      if (var1.R == 2) {
         C(var0, var20, var1, var32 + var1.g.K + 6.0F, var29, var26);
      } else if (var27) {
         if (var26) {
            k(var0, var1, var8, var32, var29 + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.capHeight * 9.0F / 2.0F + 3.0F, var1.g.K);
         } else {
            T(var0, var1, (byte)var12, var23, var24, var13, var25, var14);
         }
      }

      var0.pop();
   }

   private static float V(long var0, TagPainter.q var2, float var3) {
      boolean var4 = false;
      if (var2.r == null && var2.K == null) {
         return 7.0F;
      } else {
         boolean var5 = var2.m != null;
         float var10000 = 3.0F + (var3 - 6.0F);
         byte var6;
         if (var5) {
            var6 = (byte)(14077);
            long var10002 = 3688296372974452121L ^ var0;
            var6 = 6;
         } else {
            var6 = 5;
         }

         return var10000 + (float)var6;
      }
   }

   private static float w(TagPainter.q var0, long var1) {
      return var0.R != 2
         ? 0.0F
         : 6.0F
            + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(dev.purxiy.features.nametags.NametagsHelper_W.hearts(var0.z), 7.5F, 0.0F)
            + 2.0F
            + dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width("♥", 7.5F, 0.0F);
   }

   private static void C(dev.purxiy.gfx.GfxAlphaDepth var0, long var1, TagPainter.q var3, float var4, float var5, boolean var6) {
      boolean var7;
      String var8;
      float var9;
      int var11;
      label38: {
         var8 = dev.purxiy.features.nametags.NametagsHelper_W.hearts(var3.z);
         var9 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(var8, 7.5F, 0.0F);
         var7 = false;
         TagPainter.q var10000 = var3;
         if (!var7) {
            var11 = ((var3.U) ? 1 : 0);
            if (var1 < 1L) {
               break label38;
            }

            if (var3.U) {
               short var13 = 22461;
               long var15 = 4116041285367392472L ^ var1;
               var11 = -11654;
               break label38;
            }

            var10000 = var3;
         }

         var11 = ((var10000.o) ? 1 : 0);
         if (!var7) {
            if (var10000.o) {
               short var12 = 25482;
               long var10001 = 1912694225331739890L ^ var1;
               var11 = -41852;
            } else {
               var11 = dev.purxiy.ui.theme.ThemePalette.PINK;
            }
         }
      }

      int var10 = var11;
      boolean var14 = var7;
      if (var1 > 0L) {
         if (var7) {
            return;
         }

         var14 = var6;
      }

      if (var14) {
         String var10002 = var8 + b;
         float var10004 = var5 + 0.5F;
         short var10006 = 18763;
         long var10007 = 2156296039558542885L ^ var1;
         var0.textGlow(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var10002, var4, var10004, 7.5F, -1090519040, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.0F, 0.6F, 1.6F);
      }

      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var8, var4, var5, 7.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "♥", var4 + var9 + 2.0F, var5, 7.5F, var10, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private static void T(dev.purxiy.gfx.GfxAlphaDepth var0, TagPainter.q var1, byte var2, float var3, float var4, int var5, float var6, int var7) {
      long var8 = (long)var2 << 56 | (long)var5 << 32 >>> 8 | (long)var7 << 40 >>> 40;
      long var10 = var8 ^ 130888788664638L;
      float var12 = var4 - 2.0F;
      var0.pushClip(0.0F, 0.0F, var3, var4, var6);
      var0.rect(0.0F, var12, var3, 2.0F, a(11987, 973018996518690110L ^ var8));
      x(var10, var0, var1, 0.0F, var12, var3, 2.0F, 0.0F);
      var0.popClip();
   }

   private static void k(dev.purxiy.gfx.GfxAlphaDepth var0, TagPainter.q var1, long var2, float var4, float var5, float var6) {
      long var7 = var2 ^ 30542213464707L;
      float var9 = 1.6F;
      float var10005 = var9 / 2.0F;
      short var10010 = 24349;
      long var10011 = 688398608705048414L ^ var2;
      var0.shadow(var4, var5, var6, var9, var10005, 3.0F, 0.0F, 0.0F, 0.5F, 1711276032);
      var10005 = var9 / 2.0F;
      short var10006 = 1699;
      long var10007 = 2165000511751460590L ^ var2;
      var0.roundRect(var4, var5, var6, var9, var10005, 1090519039);
      x(var7, var0, var1, var4, var5, var6, var9, var9 / 2.0F);
   }

   private static void x(long var0, dev.purxiy.gfx.GfxAlphaDepth var2, TagPainter.q var3, float var4, float var5, float var6, float var7, float var8) {
      boolean var9;
      float var10;
      float var10000;
      label54: {
         var10 = dev.purxiy.features.nametags.NametagsHelper_W.clamp01(var3.u);
         var9 = false;
         float var11 = dev.purxiy.features.nametags.NametagsHelper_W.clamp01(var3.P);
         var10000 = var11;
         float var10001 = var10 + 0.003F;
         if (!var9) {
            if (var11 > var10001) {
               float var10003 = var6 * var11;
               short var10006 = 23992;
               long var10007 = 7743749476181938036L ^ var0;
               var2.roundRect(var4, var5, var10003, var7, var8, dev.purxiy.ui.theme.ThemeUniforms.tint(-1711290648));
            }

            var10000 = var10;
            if (var9) {
               break label54;
            }

            var10001 = 0.002F;
         }

         if (var10000 > var10001) {
            float var12 = Math.max(var7, var6 * var10);
            int var20 = ((var3.o) ? 1 : 0);
            if (!var9) {
               var20 = var3.o ? dev.purxiy.ui.theme.ThemePalette.PINK : dev.purxiy.ui.theme.ThemePalette.INDIGO;
            }

            int var10008 = ((var3.o) ? 1 : 0);
            if (!var9) {
               if (var3.o) {
                  short var24 = 8611;
                  long var10009 = 8907671753272161120L ^ var0;
                  var10008 = -30116;
               } else {
                  var10008 = dev.purxiy.ui.theme.ThemePalette.MAGENTA;
               }
            }

            var2.roundRectGradient(var4, var5, var12, var7, var8, 0.0F, var20, var10008);
            short var18 = 18762;
            long var21 = 3724092581292022679L ^ var0;
            short var22 = 24067;
            long var25 = 8150579577056169177L ^ var0;
            short var26 = 19705;
            long var27 = 9014204062804745784L ^ var0;
            short var28 = 17270;
            long var10010 = 4555482398092104102L ^ var0;
            var2.roundRectCorners(var4, var5, var12, var7, var8, 956301311, 956301311, 16777215, 16777215);
         }

         var10000 = dev.purxiy.features.nametags.NametagsHelper_W.clamp01(var3.W);
      }

      float var14 = var10000;
      var10000 = var14;
      if (!var9) {
         float var16 = 0.003F;
         if (var0 >= 0L) {
            if (!(var14 > 0.003F)) {
               return;
            }

            var10000 = var4;
            var16 = var6 * Math.min(var10, 1.0F - var14);
         }

         var10000 += var16;
      }

      float var13 = var10000;
      float var17 = var6 * var14;
      short var19 = 11798;
      long var23 = 2600665014995680468L ^ var0;
      var2.roundRect(var13, var5, var17, var7, var8, -11654);
   }

   private static void T(dev.purxiy.gfx.GfxAlphaDepth var0, class_2960 var1, float var2, float var3, long var4, float var6, float var7, boolean var8) {
      boolean var9 = false;
      float var10006 = var8 ? 6.0F : 4.0F;
      int var11;
      if (var8) {
         short var10010 = 6253;
         long var10011 = 3604291231017408752L ^ var4;
         var11 = 1711276032;
      } else {
         short var12 = 4137;
         long var13 = 7484187397760487607L ^ var4;
         var11 = 1073741824;
      }

      dev.purxiy.gfx.GfxAlphaDepth var10;
      label36: {
         var0.shadow(var2, var3, var6, var6, var7, var10006, 0.0F, 0.0F, 1.0F, var11);
         boolean var10000 = false;
         if (var4 > 1L) {
            if (false) {
               return;
            }

            var10 = var0;
            if (var4 <= 1L) {
               break label36;
            }

            var10000 = M(var0, var1, var2, var3, var6, var7);
         }

         if (!var10000) {
            var0.roundRectGradient(
               var2,
               var3,
               var6,
               var6,
               var7,
               135.0F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.6F),
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F)
            );
         }

         var10 = var0;
      }

      short var10007 = 13463;
      long var10008 = 1180796627874231303L ^ var4;
      var10.roundRectOutline(var2, var3, var6, var6, var7, 1.0F, 788529151);
   }

   private static void V(dev.purxiy.gfx.GfxAlphaDepth var0, String var1, long var2, float var4, float var5, float var6, float var7, boolean var8) {
      if (var8) {
         short var10010 = 22442;
         long var10011 = 7560188676711268948L ^ var2;
         var0.shadow(var4, var5, var6, var6, var7, 6.0F, 0.0F, 0.0F, 1.0F, 1426063360);
      }

      var0.roundRectGradient(
         var4, var5, var6, var6, var7, 135.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.62F), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F)
      );
      short var10007 = 31787;
      long var10008 = 4035975719212935656L ^ var2;
      var0.roundRectOutline(var4, var5, var6, var6, var7, 1.0F, 788529151);
      var0.icon(var1, var4 + var6 / 2.0F, var5 + var6 / 2.0F, var6 * 0.62F, dev.purxiy.ui.theme.ThemePalette.TEXT);
   }

   private static boolean M(dev.purxiy.gfx.GfxAlphaDepth var0, class_2960 var1, float var2, float var3, float var4, float var5) {
      try {
         class_1044 var6 = class_310.method_1551().method_1531().method_4619(var1);
         GpuTextureView var7 = var6.method_71659();
         class_12137 var8 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         var0.image(var7, var8, false, var2, var3, var4, var4, 0.125F, 0.125F, 0.25F, 0.25F, var5, -1);
         var0.image(var7, var8, false, var2, var3, var4, var4, 0.625F, 0.125F, 0.75F, 0.25F, var5, -1);
         return true;
      } catch (IllegalStateException var9) {
         return false;
      }
   }

   public static float measure(TagPainter.o var0) {
      long var1 = 97820274896495L;
      long var3 = var1 ^ 14155731618296L;
      if (q(var0, var3)) {
         TagPainter.o.c var9 = var0.O.getFirst();
         float var10 = var9.M.isEmpty() ? 0.0F : 4.5F + var9.amountWidth();
         var0.x = 15.0F;
         var0.N = 13.5F + var9.r.K + var10 + 7.0F;
         return var0.N;
      } else {
         float var5 = 0.0F;

         for (TagPainter.o.c var7 : var0.O) {
            float var8 = var7.M.isEmpty() ? 0.0F : 10.0F + var7.amountWidth();
            var5 = Math.max(var5, var7.r.K + var8);
         }

         if (var0.B > 0) {
            var5 = Math.max(var5, dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(var0.moreText(), 7.0F, 0.0F));
         }

         var0.x = 9.0F + (float)var0.O.size() * 12.0F + (var0.B > 0 ? 11.0F : 0.0F);
         var0.N = Math.max(64.0F, 13.5F + var5 + 7.0F);
         return var0.N;
      }
   }

   public static float height(TagPainter.o var0) {
      return var0.x;
   }

   public static void draw(dev.purxiy.gfx.GfxAlphaDepth var0, TagPainter.o var1, TagPainter.Look var2, float var3, float var4) {
      boolean var24 = false;
      long var5 = 67361217844389L;
      long var7 = var5 ^ 115911177564978L;
      long var10001 = var5 ^ 125501267393590L;
      int var9 = (int)((var5 ^ 125501267393590L) >>> 32);
      int var10 = (int)((var5 ^ 125501267393590L) << 32 >>> 56);
      int var11 = (int)(var10001 << 40 >>> 40);
      long var12 = var5 ^ 115764997609902L;
      long var14 = var5 ^ 93425043480911L;
      boolean var16 = var2 == TagPainter.Look.h;
      boolean var17 = q(var1, var7);
      float var18 = var1.N;
      float var19 = var1.x;
      float var20 = var17 ? 5.5F : 7.0F;
      boolean var21 = false;

      for (TagPainter.o.c var23 : var1.O) {
         var21 |= var23.t;
      }

      var0.push();
      var0.translate(-var18 / 2.0F, -var19);
      if (!var16) {
         O(var0, var9, var18, (byte)var10, var11, var19, var20, var2, var3);
         if (var21) {
            p(var12, var0, var18, var19, var20, var4);
         }
      }

      float var28 = var17 ? var19 / 2.0F : 10.5F;

      for (TagPainter.o.c _f_var24 : var1.O) {
         E(var0, 7.5F, var28, _f_var24, var16, var14, var4);
         if (var16) {
            _f_var24.r.drawShadow(var0, 13.5F, var28, 1.0F);
         }

         _f_var24.r.draw(var0, 13.5F, var28);
         if (!_f_var24.M.isEmpty()) {
            float var25 = 7.5F;
            float var26 = var17 ? 13.5F + _f_var24.r.K + 4.5F : var18 - 7.0F;
            FontMode2 var27 = var17 ? FontMode2.LEFT : FontMode2.RIGHT;
            if (var16) {
               var0.textGlow(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, _f_var24.M, var26, var28 + 0.5F, var25, -1090519040, var27, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.0F, 0.6F, 1.6F);
            }

            var0.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, _f_var24.M, var26, var28, var25, dev.purxiy.ui.theme.ThemePalette.TEXT_2, var27, dev.purxiy.gfx.font.FontMode.MIDDLE);
         }

         var28 += 12.0F;
      }

      if (var1.B > 0) {
         float var31 = 7.0F;
         var28 -= 0.5F;
         if (var16) {
            var0.textGlow(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var1.moreText(), 13.5F, var28 + 0.5F, var31, -1090519040, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.0F, 0.6F, 1.6F);
         }

         var0.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var1.moreText(), 13.5F, var28, var31, dev.purxiy.ui.theme.ThemePalette.TEXT_3, FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }

      var0.pop();
   }

   private static boolean q(TagPainter.o var0, long var1) {
      boolean var3 = false;
      return var0.O.size() == 1 && var0.B == 0;
   }

   private static void E(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, TagPainter.o.c var3, boolean var4, long var5, float var7) {
      boolean var8 = false;
      if (var4) {
         short var10005 = 5538;
         long var10006 = 8437317292240550177L ^ var5;
         var0.softCircle(var1, var2, 2.5F, 4.0F, Integer.MIN_VALUE);
      }

      if (var3.t) {
         float var9 = 0.5F + 0.5F * (float)Math.sin((double)(var7 * 2.2F));
         var0.glowCircle(var1, var2, 2.2F, 5.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.35F + 0.25F * var9));
      }

      var0.circle(var1, var2, 2.1F, var3.X);
      float var10001 = var1 - 0.6F;
      float var10002 = var2 - 0.6F;
      short var10004 = 7794;
      long var10 = 7253782869923934959L ^ var5;
      var0.circle(var10001, var10002, 0.8F, 1509949439);
   }

   private static void p(long var0, dev.purxiy.gfx.GfxAlphaDepth var2, float var3, float var4, float var5, float var6) {
      var2.roundRectOutlineGradient(
         0.0F, 0.0F, var3, var4, var5, 1.0F, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.55F), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.3F)
      );
      float var8 = var6 % 3.2F / 1.2F;
      boolean var7 = false;
      float var10000 = var8;
      if (!var7) {
         float var10001 = 1.0F;
         if (var0 >= 1L) {
            if (!(var8 < 1.0F)) {
               return;
            }

            var10000 = -16.0F;
            var10001 = (var3 + 32.0F) * AssetListener_U.SINE_IN_OUT.apply(var8);
         }

         var10000 += var10001;
      }

      float var9 = var10000;
      var2.pushClip(0.0F, 0.0F, var3, var4, var5);
      var2.push();
      var2.translate(var9, var4 / 2.0F);
      var2.rotate(0.35F);
      float var10002 = -var4;
      float var10004 = var4 * 2.0F;
      short var10007 = 22203;
      long var10008 = 6262290138407666390L ^ var0;
      var2.glow(
         -5.0F,
         var10002,
         10.0F,
         var10004,
         5.0F,
         12.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1451777), 0.16F * (float)Math.sin(Math.PI * (double)var8))
      );
      var2.pop();
      var2.popClip();
   }

   private static void O(dev.purxiy.gfx.GfxAlphaDepth var0, int var1, float var2, byte var3, int var4, float var5, float var6, TagPainter.Look var7, float var8) {
      long var9 = (long)var1 << 32 | (long)var3 << 56 >>> 32 | (long)var4 << 40 >>> 40;
      boolean var11 = false;
      if (!(var8 <= 0.01F)) {
         dev.purxiy.gfx.GfxAlphaDepth var10000;
         float var10001;
         float var10002;
         float var10003;
         float var10004;
         float var10005;
         int var10006;
         label23: {
            label27: {
               var10000 = var0;
               var10001 = 0.0F;
               if (var1 > 0) {
                  var0.shadow(
                     0.0F, 0.0F, var2, var5, var6, 9.0F, 0.0F, 0.0F, 1.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(12239, 8675495322442931766L ^ var9), 0.24F * var8)
                  );
                  if (var7 != TagPainter.Look.c) {
                     var0.roundRect(
                        0.0F, 0.0F, var2, var5, var6, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(1829, 6667963208498362067L ^ var9)), 0.86F * var8)
                     );
                     break label27;
                  }

                  var10000 = var0;
                  var10001 = 0.0F;
               }

               var10002 = 0.0F;
               var10003 = var2;
               var10004 = var5;
               var10005 = var6;
               var10006 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(32117, 3644693067531275402L ^ var9)), 0.62F);
               if (var4 < 0) {
                  break label23;
               }

               var10000.glass(var10001, 0.0F, var2, var5, var6, var10006, var8, 1.15F, 0.012F);
            }

            var10000 = var0;
            var10001 = 0.0F;
            var10002 = 0.0F;
            var10003 = var2;
            var10004 = var5;
            var10005 = var6;
            var10006 = dev.purxiy.gfx.GfxHelper_L.fade(a(17633, 375612946801325318L ^ var9), var8);
         }

         var10000.roundRectCorners(
            var10001,
            var10002,
            var10003,
            var10004,
            var10005,
            var10006,
            dev.purxiy.gfx.GfxHelper_L.fade(a(16440, 8471325113312244165L ^ var9), var8),
            a(17270, 4555481511921152660L ^ var9),
            a(17270, 4555481511921152660L ^ var9)
         );
         var0.roundRectOutlineGradient(
            0.0F,
            0.0F,
            var2,
            var5,
            var6,
            1.0F,
            90.0F,
            dev.purxiy.gfx.GfxHelper_L.fade(a(29117, 786327837400809559L ^ var9), var8),
            dev.purxiy.gfx.GfxHelper_L.fade(a(11554, 4728719781455961289L ^ var9), var8)
         );
      }
   }
   static {
      _vf_static: {
      char[] var10001 = "\b♤".toCharArray();
      int var10003 = var10001.length;
      int var8 = 0;
      char[] var54 = var10001;
      int var31 = var10003;
      char[] var64;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var64 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 40;
               break;
            case 1:
               var10006 = 1;
               break;
            case 2:
               var10006 = 35;
               break;
            case 3:
               var10006 = 102;
               break;
            case 4:
               var10006 = 23;
               break;
            case 5:
               var10006 = 17;
               break;
            default:
               var10006 = 122;
         }
      } else {
         var54 = var10001;
         var31 = var10003;
         if (var10003 <= var8) {
            String var74 = new String(var10001).intern();
            byte var44 = -1;
            b = var74;
            long var9 = 132254844458028L;
            long[] var14 = new long[34];
            int var11 = 0;
            String var12 = "\u0085,\u0011ïyElø\\±½¦Ê.\u0003\u000e\u0080_\u0003%þæ\u0003y)\u0015%z¡àÓÙþ\u0088<Ee[ñ#\u0093\u0096ô\u001fþP¦±\u0019)0\u001e¬JRP½!«¬<\u009d¾JÍ\u0018ËG\u0004ut\u001f:wÏ_\u0001+²\u0085%ú¥\u0094\u0088°\u0096\u0011|\u009a±\u0096\u009a\u008bø!¥¿\u0084ÁqfßÅÿ¼³©¿À\"\u0089F¶[9Qµ\u0098çô@p\u009bíO2Jû\u0001ÚUÒ©lÖcb´Í\u008dX \u0080ojãS²³\b\u009eãü\u0090Ä\u008fØ¶FË¶/D¯T\u009dv°û\u0016ù\n5\\rC\u001dÅt\"\u0012±Ô®þïô¹u\u00951C\u0081\u008f)Ö[»¨\"Åx\u0013ù\u0011D\u0019`\u001eÿÓ.?F9L\u009aèeFU»å\nù<ïï=,«\u001aú8;\u001d\u001f\u000e\u0082j{ÀÐ\u0017¿\u0003\u0017\bÁ\u001bòØò_\u0089";
            int var13 = "\u0085,\u0011ïyElø\\±½¦Ê.\u0003\u000e\u0080_\u0003%þæ\u0003y)\u0015%z¡àÓÙþ\u0088<Ee[ñ#\u0093\u0096ô\u001fþP¦±\u0019)0\u001e¬JRP½!«¬<\u009d¾JÍ\u0018ËG\u0004ut\u001f:wÏ_\u0001+²\u0085%ú¥\u0094\u0088°\u0096\u0011|\u009a±\u0096\u009a\u008bø!¥¿\u0084ÁqfßÅÿ¼³©¿À\"\u0089F¶[9Qµ\u0098çô@p\u009bíO2Jû\u0001ÚUÒ©lÖcb´Í\u008dX \u0080ojãS²³\b\u009eãü\u0090Ä\u008fØ¶FË¶/D¯T\u009dv°û\u0016ù\n5\\rC\u001dÅt\"\u0012±Ô®þïô¹u\u00951C\u0081\u008f)Ö[»¨\"Åx\u0013ù\u0011D\u0019`\u001eÿÓ.?F9L\u009aèeFU»å\nù<ïï=,«\u001aú8;\u001d\u001f\u000e\u0082j{ÀÐ\u0017¿\u0003\u0017\bÁ\u001bòØò_\u0089"
               .length();
            int var10 = 0;

            label71:
            while (true) {
               int var45 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var45, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var23 = var14;
               int var46 = var11++;
               long var60 = ((long)var16[0] & 255L) << 56
                  | ((long)var16[1] & 255L) << 48
                  | ((long)var16[2] & 255L) << 40
                  | ((long)var16[3] & 255L) << 32
                  | ((long)var16[4] & 255L) << 24
                  | ((long)var16[5] & 255L) << 16
                  | ((long)var16[6] & 255L) << 8
                  | (long)var16[7] & 255L;
               byte var75 = -1;

               while (true) {
                  long var80 = var60 ^ var9;
                  switch (var75) {
                     case 0:
                        var23[var46] = var80;
                        if (var10 >= var13) {
                           c = var14;
                           d = new Integer[34];
                           short var24 = 533;
                           U = -41852;
                           short var25 = 22688;
                           K = -11654;
                           short var26 = 5226;
                           F = -1711290648;
                           short var27 = 25015;
                           H = 4;
                           short var28 = 10118;
                           z = -30116;
                           break label71;
                        }
                        break;
                     default:
                        var23[var46] = var80;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "PiJ¦¡gZÁÂ\u001c/\u0097Ã@\u0007°";
                        var13 = "PiJ¦¡gZÁÂ\u001c/\u0097Ã@\u0007°".length();
                        var10 = 0;
                  }

                  int var47 = var10;
                  var10 += 8;
                  var16 = var12.substring(var47, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var23 = var14;
                  var46 = var11++;
                  var60 = ((long)var16[0] & 255L) << 56
                     | ((long)var16[1] & 255L) << 48
                     | ((long)var16[2] & 255L) << 40
                     | ((long)var16[3] & 255L) << 32
                     | ((long)var16[4] & 255L) << 24
                     | ((long)var16[5] & 255L) << 16
                     | ((long)var16[6] & 255L) << 8
                     | (long)var16[7] & 255L;
                  var75 = 0;
               }
            }
         }

         var64 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 40;
               break;
            case 1:
               var10006 = 1;
               break;
            case 2:
               var10006 = 35;
               break;
            case 3:
               var10006 = 102;
               break;
            case 4:
               var10006 = 23;
               break;
            case 5:
               var10006 = 17;
               break;
            default:
               var10006 = 122;
         }
      }

      while (true) {
         var64[var10004] = (char)(var10005 ^ var10006);
         var8++;
         if (var31 == 0) {
            var10004 = var31;
            var64 = var54;
            var10005 = var54[var31];
            switch (var8 % 7) {
               case 0:
                  var10006 = 40;
                  break;
               case 1:
                  var10006 = 1;
                  break;
               case 2:
                  var10006 = 35;
                  break;
               case 3:
                  var10006 = 102;
                  break;
               case 4:
                  var10006 = 23;
                  break;
               case 5:
                  var10006 = 17;
                  break;
               default:
                  var10006 = 122;
            }
         } else {
            if (var31 <= var8) {
               String var71 = new String(var54).intern();
               byte var35 = -1;
               b = var71;
               long var0 = 132254844458028L;
               long[] var6 = new long[34];
               int var3 = 0;
               String var4 = "\u0085,\u0011ïyElø\\±½¦Ê.\u0003\u000e\u0080_\u0003%þæ\u0003y)\u0015%z¡àÓÙþ\u0088<Ee[ñ#\u0093\u0096ô\u001fþP¦±\u0019)0\u001e¬JRP½!«¬<\u009d¾JÍ\u0018ËG\u0004ut\u001f:wÏ_\u0001+²\u0085%ú¥\u0094\u0088°\u0096\u0011|\u009a±\u0096\u009a\u008bø!¥¿\u0084ÁqfßÅÿ¼³©¿À\"\u0089F¶[9Qµ\u0098çô@p\u009bíO2Jû\u0001ÚUÒ©lÖcb´Í\u008dX \u0080ojãS²³\b\u009eãü\u0090Ä\u008fØ¶FË¶/D¯T\u009dv°û\u0016ù\n5\\rC\u001dÅt\"\u0012±Ô®þïô¹u\u00951C\u0081\u008f)Ö[»¨\"Åx\u0013ù\u0011D\u0019`\u001eÿÓ.?F9L\u009aèeFU»å\nù<ïï=,«\u001aú8;\u001d\u001f\u000e\u0082j{ÀÐ\u0017¿\u0003\u0017\bÁ\u001bòØò_\u0089";
               int var5 = "\u0085,\u0011ïyElø\\±½¦Ê.\u0003\u000e\u0080_\u0003%þæ\u0003y)\u0015%z¡àÓÙþ\u0088<Ee[ñ#\u0093\u0096ô\u001fþP¦±\u0019)0\u001e¬JRP½!«¬<\u009d¾JÍ\u0018ËG\u0004ut\u001f:wÏ_\u0001+²\u0085%ú¥\u0094\u0088°\u0096\u0011|\u009a±\u0096\u009a\u008bø!¥¿\u0084ÁqfßÅÿ¼³©¿À\"\u0089F¶[9Qµ\u0098çô@p\u009bíO2Jû\u0001ÚUÒ©lÖcb´Í\u008dX \u0080ojãS²³\b\u009eãü\u0090Ä\u008fØ¶FË¶/D¯T\u009dv°û\u0016ù\n5\\rC\u001dÅt\"\u0012±Ô®þïô¹u\u00951C\u0081\u008f)Ö[»¨\"Åx\u0013ù\u0011D\u0019`\u001eÿÓ.?F9L\u009aèeFU»å\nù<ïï=,«\u001aú8;\u001d\u001f\u000e\u0082j{ÀÐ\u0017¿\u0003\u0017\bÁ\u001bòØò_\u0089"
                  .length();
               int var2 = 0;

               label37:
               while (true) {
                  int var36 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  int var37 = var3++;
                  long var58 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  byte var72 = -1;

                  while (true) {
                     long var78 = var58 ^ var0;
                     switch (var72) {
                        case 0:
                           var10000[var37] = var78;
                           if (var2 >= var5) {
                              c = var6;
                              d = new Integer[34];
                              short var18 = 533;
                              U = -41852;
                              short var19 = 22688;
                              K = -11654;
                              short var20 = 5226;
                              F = -1711290648;
                              short var21 = 25015;
                              H = 4;
                              short var22 = 10118;
                              z = -30116;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var37] = var78;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "PiJ¦¡gZÁÂ\u001c/\u0097Ã@\u0007°";
                           var5 = "PiJ¦¡gZÁÂ\u001c/\u0097Ã@\u0007°".length();
                           var2 = 0;
                     }

                     int var38 = var2;
                     var2 += 8;
                     var7 = var4.substring(var38, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var37 = var3++;
                     var58 = ((long)var7[0] & 255L) << 56
                        | ((long)var7[1] & 255L) << 48
                        | ((long)var7[2] & 255L) << 40
                        | ((long)var7[3] & 255L) << 32
                        | ((long)var7[4] & 255L) << 24
                        | ((long)var7[5] & 255L) << 16
                        | ((long)var7[6] & 255L) << 8
                        | (long)var7[7] & 255L;
                     var72 = 0;
                  }
               }
            }

            var64 = var54;
            var10004 = var8;
            var10005 = var54[var8];
            switch (var8 % 7) {
               case 0:
                  var10006 = 40;
                  break;
               case 1:
                  var10006 = 1;
                  break;
               case 2:
                  var10006 = 35;
                  break;
               case 3:
                  var10006 = 102;
                  break;
               case 4:
                  var10006 = 23;
                  break;
               case 5:
                  var10006 = 17;
                  break;
               default:
                  var10006 = 122;
            }
         }
      }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6503;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static enum Look {
      c(),
      e(),
      h;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "<rsZ/2}\u0005\"tqZ&\u00056w|@1";
         int var5 = "<rsZ/2}\u0005\"tqZ&\u00056w|@1".length();
         char var2 = 7;
         int var1 = -1;

         while (true) {
            char[] var18;
            label39: {
               char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var18 = var10001;
               int var12 = var10003;
               char[] var25;
               int var10004;
               if (var10003 <= 1) {
                  var25 = var10001;
                  var10004 = var6;
               } else {
                  var18 = var10001;
                  var12 = var10003;
                  if (var10003 <= var6) {
                     break label39;
                  }

                  var25 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var25[var10004] = (char)(var25[var10004] ^ switch (var6 % 7) {
                     case 0 -> 113;
                     case 1 -> 59;
                     case 2 -> 61;
                     case 3 -> 19;
                     case 4 -> 98;
                     case 5 -> 115;
                     default -> 49;
                  });
                  var6++;
                  if (var12 == 0) {
                     var10004 = var12;
                     var25 = var18;
                  } else {
                     if (var12 <= var6) {
                        break;
                     }

                     var25 = var18;
                     var10004 = var6;
                  }
               }
            }

            String var32 = new String(var18).intern();
            byte var16 = -1;
            var0[var4++] = var32;
            if ((var1 += var2) >= var5) {



               break _vf_static;
            }

            var2 = var3.charAt(var1);
         }
      
         }
      }
   }

   public static final class o {
      public final List<TagPainter.o.c> O = new ArrayList<>(4);
      public int B;
      float N;
      float x;
      private int u = -1;
      private String m = "";
      private static final String a;

      String moreText() {
         if (this.u != this.B) {
            this.u = this.B;
            this.m = "+" + this.B + a;
         }

         return this.m;
      }
      static {
         _vf_static: {
         char[] var10001 = "F=\u001e!)".toCharArray();
         int var10003 = var10001.length;
         int var0 = 0;
         char[] var10 = var10001;
         int var3 = var10003;
         char[] var16;
         int var10004;
         if (var10003 <= 1) {
            var16 = var10001;
            var10004 = var0;
         } else {
            var10 = var10001;
            var3 = var10003;
            if (var10003 <= var0) {
               String var24 = new String(var10001).intern();
               byte var8 = -1;
               a = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 102;
               case 1 -> 80;
               case 2 -> 113;
               case 3 -> 83;
               case 4 -> 76;
               case 5 -> 116;
               default -> 79;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  a = var23;
                  break _vf_static;
               }

               var16 = var10;
               var10004 = var0;
            }
         }
      
         }
      }

      public static final class c {
         public NametagsISO885912 r;
         public String M = "";
         public int X = -4936494;
         public boolean t;
         private float S = -1.0F;

         float amountWidth() {
            if (this.S < 0.0F) {
               this.S = this.M.isEmpty() ? 0.0F : dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(this.M, 7.5F, 0.0F);
            }

            return this.S;
         }
      }
   }

   public static final class q {
      public NametagsISO885912 g;
      @Nullable
      public NametagsISO885912 m;
      @Nullable
      public class_2960 r;
      @Nullable
      public String K;
      public int R;
      public float u;
      public float P;
      public float W;
      public float z;
      public boolean U;
      public float s;
      public boolean o;
      float L;
      float A;

      public float width() {
         return this.L;
      }
   }
}
