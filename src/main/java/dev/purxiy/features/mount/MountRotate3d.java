package dev.purxiy.features.mount;

import dev.purxiy.gfx.font.FontResource;
import java.util.List;
import javax.annotation.Nullable;

public final class MountRotate3d {
   private static final float y = 272.0F;
   private static final float R = 284.0F;
   private static final float b = 72.0F;
   private static final float x = 8.0F;
   private static final int v;
   private static final int z;
   private static final float t = 538.0F;
   private static final float e = 554.0F;
   private static final float P = 16.0F;
   public static final float N = 616.0F;
   private static final int s;
   private final MountModule O;
   private final dev.purxiy.core.asset.AssetHelper_O[] m = new dev.purxiy.core.asset.AssetHelper_O[20];
   private final List<String> u = MountVehicles.names();
   private final dev.purxiy.gfx.texture.TextureTexture[] Q = new dev.purxiy.gfx.texture.TextureTexture[9];
   private final boolean[] l = new boolean[9];
   private float T;
   private float V;
   private float S;
   private float L = 0.72F;
   private float o;
   private float F;
   private float D;
   private float Y;
   private boolean U;
   private boolean g;
   private boolean K;
   private int G = -1;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] f;

   public MountRotate3d(MountModule var1) {
      this.O = var1;

      for (int var2 = 0; var2 < this.m.length; var2++) {
         this.m[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 90833475675751L;
      long var8 = var6 ^ 137929683647190L;
      long var10 = var6 ^ 95579919840305L;
      long var12 = var6 ^ 92779628714400L;
      this.T = var2;
      this.V = var3;
      this.S = var4;
      this.U = var5 && !var1.masked();
      float var14 = Math.min(var1.dt, 0.1F);
      this.Y += var14;
      if (this.K) {
         this.D += var14 * 7.0F;
      }

      this.o = Math.max(0.0F, this.o - var1.dt);
      if (!this.g && this.o == 0.0F) {
         this.L += var14 * 0.14F;
      }

      dev.purxiy.gfx.GfxAlphaDepth var15 = var1.canvas;
      MountVehicles.w var16 = MountVehicles.get(this.O.u.get());
      int var17 = this.O.J.argb();
      List var18 = var16.paints();
      if (this.G >= 0 && this.G < var18.size()) {
         var17 = ((MountVehicles.m)var18.get(this.G)).color();
      }

      this.b(var12, var1, var15, var16, var17);
      this.z(var1, var8, var15, var16);
      this.R(var10, var1, var15, var16);
   }

   private void b(long var1, dev.purxiy.ui.canvas.UiCanvas var3, dev.purxiy.gfx.GfxAlphaDepth var4, MountVehicles.w var5, int var6) {
      float var69 = 0.0F;
      float var60 = 0.0F;
      boolean var43 = false;
      float var45 = 0.0F;
      long var7 = var1 ^ 45092305302542L;
      long var10001 = var1 ^ 37601039930829L;
      int var9 = (int)((var1 ^ 37601039930829L) >>> 32);
      int var10 = (int)((var1 ^ 37601039930829L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      long var12 = var1 ^ 135067696534320L;
      var10001 = var1 ^ 19551950481503L;
      int var14 = (int)((var1 ^ 19551950481503L) >>> 56);
      int var15 = (int)((var1 ^ 19551950481503L) << 8 >>> 32);
      int var16 = (int)(var10001 << 40 >>> 40);
      float var18 = this.T;
      float var19 = this.V;
      float var20 = this.S;
      float var21 = 272.0F;
      float var22 = var18 + var20 / 2.0F;
      boolean var17 = false;
      float var23 = var19 + var21 * 0.79F;
      int var24 = this.u.indexOf(var5.name());
      int var10007 = 22230;
      long var10008 = 814279210158066455L ^ var1;
      var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(-14805452);
      short var92 = 7701;
      long var10009 = 7494879901533717440L ^ var1;
      var4.roundRectGradient(var18, var19, var20, var21, 16.0F, 90.0F, var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(-16316915));
      var4.pushClip(var18 + 1.0F, var19 + 1.0F, var20 - 2.0F, var21 - 2.0F, 15.0F);
      int var10000 = 24745;
      var10001 = 7857195795608190317L ^ var1;
      int var25 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1647873), 0.0F);
      int var26 = 0;

      while (true) {
         if (var26 < 4) {
            var10000 = (short)5980;
            var10001 = 8568952037406526110L ^ var1;
            int var27 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1647873), 0.016F);
            if (var17) {
               break;
            }

            float var28 = var20 * (0.035F + (float)var26 * 0.012F);
            float var29 = var20 * (0.24F + (float)var26 * 0.045F);
            var4.triangle(var22 - var28, var19, var22 + var28, var19, var22 + var29, var23, var27, var27, var25);
            var4.triangle(var22 - var28, var19, var22 + var29, var23, var22 - var29, var23, var27, var25, var25);
            var26++;
            if (!var17) {
               continue;
            }
         }

         var4.glowCircle(var22, var19 - 6.0F, var20 * 0.05F, 50.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F));
         float var10003 = var19 + var21 * 0.44F;
         float var10004 = var20 * 0.2F;
         long var88 = 6798965337162246983L ^ var1;
         var4.glowCircle(var22, var10003, var10004, 170.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.09F));
         var10004 = var23 - 34.0F;
         float var82 = var21 - (var23 - 34.0F - var19);
         short var10010 = 13195;
         long var10011 = 6195695335734079069L ^ var1;
         var4.roundRectGradient(var18, var10004, var20, var82, 0.0F, 90.0F, 0, 2046820352);
         long var100;
         var10000 = (var100 = var1 - 0L) == 0L ? 0 : (var100 < 0L ? -1 : 1);
         dev.purxiy.gfx.font.FontResource var10002 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
         int var63 = var24 + 1;
         int var72 = this.u.size();
         var10007 = (int)var1;
         var10007 = 566484540 - (char)-988;
         int var93 = (int)var1;
         var4.text(
            var10002,
            "PURXIY GARAGE  ·  " + var63 + " / " + var72,
            var18 + 20.0F,
            var19 + 22.0F,
            8.4F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE,
            0.1F
         );
         var4.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var5.name(), var18 + 19.0F, var19 + 48.0F, 24.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         if (var10000 > 0) {
            var4.text(
               dev.purxiy.gfx.font.FontInterRegular.REGULAR,
               var5.line(),
               var18 + 20.0F,
               var19 + 72.0F,
               11.5F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }
         break;
      }

      label107: {
         label106: {
            float var36 = Math.min(var20 * 0.36F, 196.0F);
            this.Z(var4, var22, var23, var36, var7);
            float var37 = var5.hi().z - var5.lo().z;
            float var38 = Math.min(var20 * 0.72F / var37, var21 * 0.62F / Math.max(var5.hi().y, 1.2F));
            float var39 = var5.hi().y * 0.4F;
            float var30 = var23 - var39 * 0.97F * var38;
            boolean var31 = dev.purxiy.features.mount.MountPurxiyGarageShowroom.ready(var5);
            if (!var17) {
               if (!var31) {
                  break label106;
               }

               dev.purxiy.features.mount.MountPurxiyGarageShowroom.draw(var4, var5, var6, var22, var30, var38, this.L, var39, var20 - 8.0F, var21 - 8.0F, this.D, 0.0F);
            }

            if (!var17) {
               break label107;
            }
         }

         float var32 = this.Y * 5.0F;
         float var54 = var23 - 56.0F;
         float var77 = (float)Math.toDegrees((double)var32);
         short var91 = 13962;
         var10008 = 6798965337162246983L ^ var1;
         var4.arc(var22, var54, 15.0F, 2.4F, var77, 110.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.9F));
      }

      label98: {
         label119: {
            var43 = this.U;
            if (!var17) {
               if (!this.U) {
                  break label119;
               }

               var43 = var3.hover(this.m[0], var18 + 5.0F, var19 + 92.0F, var20 - 10.0F, var21 - 130.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            }

            if (var17) {
               break label98;
            }

            if (var43) {
               var43 = ((1) != 0);
               break label98;
            }
         }

         var43 = ((0) != 0);
      }

      byte var40;
      label87: {
         label86: {
            var40 = ((var43) ? (byte)1 : (byte)0);
            byte var44 = var40;
            if (!var17) {
               if (var40 != 0) {
                  break label86;
               }

               var44 = ((this.g) ? (byte)1 : (byte)0);
            }

            if (var44 == 0) {
               var45 = 0.75F;
               break label87;
            }
         }

         var45 = 1.0F;
      }

      float var33 = var45;
      int var50 = -566353470 + -((char)-14384);
      int var55 = 566353470 + (char)-8012;
      int var64 = (int)var1;
      var4.icon("rotate-3d", var18 + 26.0F, var19 + var21 - 20.0F, 11.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, var33));
      String var57;
      if (this.g) {
         var55 = -566353470 + -((char)-14383);
         var64 = -566484540 - -((char)-1959);
         int var73 = (int)var1;
         var57 = "Turning";
      } else {
         var57 = a(-566353470 + -((char)-14382), -566353470 + -((char)-11188), (int)var1);
      }

      float var74;
      int var85;
      var var66 = var18 + 38.0F;
      var74 = var19 + var21 - 20.0F;
      var85 = var40;
      label77:
      if (!var17) {
         if (var40 == 0) {
            var85 = ((this.g) ? 1 : 0);
            if (var17) {
               break label77;
            }

            if (!this.g) {
               var85 = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               break label77;
            }
         }

         var85 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
      }

      float var46 = var4.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var57, var66, var74, 9.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var85, 1.0F), dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      if (!var17) {
         if (!var5.credit().isEmpty()) {
            dev.purxiy.gfx.font.FontResource var51 = dev.purxiy.gfx.font.FontInterRegular.REGULAR;
            String var58 = var5.credit();
            var64 = -566353470 + -((char)-14367);
            int var75 = 566353470 + (char)-5712;
            int var78 = (int)var1;
            var4.textEllipsized(
               var51,
               "Model: " + var58,
               var18 + 20.0F,
               var19 + var21 - 40.0F,
               7.6F,
               var20 - 40.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         this.A(var4, var18 + var20 - 18.0F, var12, var19 + var21 - 20.0F);
         var4.popClip();
         short var95 = 13962;
         var10009 = 6798965337162246983L ^ var1;
         int var96 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.3F);
         short var98 = 13962;
         long var99 = 6798965337162246983L ^ var1;
         var4.roundRectOutlineGradient(var18, var19, var20, var21, 16.0F, 1.0F, 90.0F, var96, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.07F));
         var46 = var19 + 14.0F;
      }

      float var34 = var46;
      float var35 = this.N((byte)var14, var3, 1, var18 + var20 - 94.0F, var34, 80.0F, var15, 26.0F, var16);
      Y(var4, var18 + var20 - 94.0F, var34, 80.0F, var9, (short)var10, var11, 26.0F, var35, this.K);
      String var53;
      if (this.K) {
         int var52 = -566353470 + -((char)-14387);
         var55 = -566353470 + -((char)-10815);
         var64 = (int)var1;
         var53 = "pause";
      } else {
         var53 = a(-566353470 + -((char)-14368), 566353470 + (char)-8705, (int)var1);
      }

      int var81;
      label66: {
         var60 = var18 + var20 - 79.0F;
         var69 = var34 + 13.0F;
         var81 = ((this.K) ? 1 : 0);
         if (!var17) {
            if (this.K) {
               var81 = dev.purxiy.ui.theme.ThemePalette.TEXT;
               break label66;
            }

            short var80 = 13962;
            long var86 = 6798965337162246983L ^ var1;
            var81 = -4222985;
         }

         var81 = dev.purxiy.ui.theme.ThemeUniforms.tint(var81);
      }

      var4.icon(var53, var60, var69, 10.0F, var81);
      String var62;
      if (this.K) {
         var55 = -566353470 + -((char)-14391);
         var64 = -566353470 + -((char)-4423);
         int var76 = (int)var1;
         var62 = "Pause";
      } else {
         var62 = a(-566353470 + -((char)-14373), 566484540 - (char)-7807, (int)var1);
      }

      var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var62, var18 + var20 - 67.0F, var34 + 13.0F, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private void Z(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, long var5) {
      var1.push();
      var1.translate(var2, var3 + 7.0F);
      var1.scale(1.0F, 0.2F);
      float var10003 = var4 * 1.12F;
      short var10005 = 1177;
      long var10006 = 344562784813165912L ^ var5;
      var1.softCircle(0.0F, 0.0F, var10003, 46.0F, -1342177280);
      int var10004 = 11524;
      long var14 = 5458554427465008323L ^ var5;
      var1.circle(0.0F, 0.0F, var4, dev.purxiy.ui.theme.ThemeUniforms.tint(-15856873));
      var1.pop();
      var1.push();
      var1.translate(var2, var3);
      var1.scale(1.0F, 0.2F);
      var10004 = (short)5661;
      long var15 = 5337544792646795221L ^ var5;
      var10004 = dev.purxiy.ui.theme.ThemeUniforms.tint(-13950398);
      var10005 = 22598;
      var10006 = 770268030700319129L ^ var5;
      var1.circleRadial(0.0F, 0.0F, var4, var10004, dev.purxiy.ui.theme.ThemeUniforms.tint(-15396832));
      var1.ring(0.0F, 0.0F, var4 - 1.0F, 1.6F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F));
      var10003 = var4 * 0.72F;
      var10005 = 17371;
      var10006 = 5890685910563613190L ^ var5;
      var1.ring(0.0F, 0.0F, var10003, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.08F));
      var10003 = var4 * 0.55F;
      var10005 = 15004;
      var10006 = 1124080019213882176L ^ var5;
      var1.softCircle(0.0F, 0.0F, var10003, 34.0F, -1711276032);
      float var7 = ((23.0F - (float)Math.toDegrees((double)this.L)) % 360.0F + 360.0F) % 360.0F;
      var10003 = var4 - 1.0F;
      short var10007 = 13962;
      long var10008 = 6799010407972937545L ^ var5;
      var1.arc(0.0F, 0.0F, var10003, 2.2F, var7, 64.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.7F));
      var1.pop();
      var10003 = var4 * 0.5F;
      var10005 = 13962;
      var10006 = 6799010407972937545L ^ var5;
      var1.glowCircle(var2, var3, var10003, 60.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.05F));
   }

   private void A(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, long var3, float var5) {
      String var6 = MountSounds2.boardKeyName();
      String var7 = MountSounds2.keyName();
      float var8 = var2 - var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Board", 9.5F);
      var1.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Board", var8, var5, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var8 -= x(var1, var6) + 6.0F;
      dev.purxiy.ui.canvas.CanvasNone.keyCap(var1, var6, var8, var5, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      var8 -= 16.0F;
      var8 -= var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Place", 9.5F);
      var1.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Place", var8, var5, 9.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var8 -= x(var1, var7) + 6.0F;
      dev.purxiy.ui.canvas.CanvasNone.keyCap(var1, var7, var8, var5, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
   }

   private static float x(dev.purxiy.gfx.GfxAlphaDepth var0, String var1) {
      return Math.max(18.5F, var0.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var1, 8.5F) + 12.0F);
   }

   private void z(dev.purxiy.ui.canvas.UiCanvas var1, long var2, dev.purxiy.gfx.GfxAlphaDepth var4, MountVehicles.w var5) {
      float var33 = 0.0F;
      long var6 = var2 ^ 132484559040511L;
      long var10001 = var2 ^ 93956746776679L;
      int var8 = (int)((var2 ^ 93956746776679L) >>> 32);
      int var9 = (int)((var2 ^ 93956746776679L) << 32 >>> 56);
      int var10 = (int)(var10001 << 40 >>> 40);
      var10001 = var2 ^ 62517444594473L;
      int var11 = (int)((var2 ^ 62517444594473L) >>> 56);
      int var12 = (int)((var2 ^ 62517444594473L) << 8 >>> 32);
      int var13 = (int)(var10001 << 40 >>> 40);
      long var14 = var2 ^ 11393894324381L;
      float var17 = (this.S - 16.0F) / 3.0F;
      byte var16 = 0;
      int var18 = 0;

      while (var18 < this.u.size()) {
         float var37 = 0.0F;
         String var35 = null;
         FontResource var34 = null;
         int var19 = var18 % 3;
         int var20 = var18 / 3;
         float var21 = this.T + (float)var19 * (var17 + 8.0F);
         float var22 = this.V + 284.0F + (float)var20 * 80.0F;
         MountVehicles.w var23 = MountVehicles.get(this.u.get(var18));
         int var24 = var23 == var5 ? 1 : 0;
         float var25 = this.N((byte)var11, var1, 2 + var18, var21, var22, var17, var12, 72.0F, var13);
         L(var4, var21, var6, var22, var17, 72.0F, 11.0F, (var24 != 0), var25);
         var4.pushClip(var21 + 1.0F, var22 + 1.0F, var17 - 2.0F, 70.0F, 10.0F);
         float var32 = var21 + var17 / 2.0F;
         float var10002 = var22 + 26.0F;
         float var10003 = var17 * 0.22F;
         short var10005 = 13962;
         long var10006 = 6799010333101656113L ^ var2;
         var4.glowCircle(var32, var10002, var10003, 34.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var24 != 0 ? 0.1F : 0.04F + var25 * 0.04F));
         dev.purxiy.gfx.texture.TextureTexture var26 = this.K(var18, var8, (byte)var9, var10, var23);
         if (var16 == 0) {
            if (var26 != null) {
               float var27;
               float var28;
               label74: {
                  label73: {
                     float var29;
                     label87: {
                        var27 = 46.0F;
                        int var10000 = var16;
                        var28 = var27 * var26.aspect();
                        if (var2 > 1L) {
                           if (var16 != 0) {
                              break label73;
                           }

                           var29 = var28;
                           var33 = var17;
                           if (var2 <= 0L) {
                              break label87;
                           }

                           float var39;
                           var10000 = (var39 = var28 - (var17 - 8.0F)) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
                        }

                        if (var10000 <= 0) {
                           break label74;
                        }

                        var29 = var17;
                        var33 = 8.0F;
                     }

                     var28 = var29 - var33;
                  }

                  var27 = var28 / var26.aspect();
               }

               var4.image(var26, var21 + (var17 - var28) / 2.0F, var22 + 3.0F - var25, var28, var27);
            }

            var4.popClip();
         }

         int var38;
         float var10004;
         label58: {
            var34 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD;
            var35 = var23.name();
            var10003 = var21 + 10.0F;
            var10004 = var22 + 72.0F - 13.0F;
            var37 = var17 - 20.0F;
            var38 = var24;
            int var10008 = var16;
            if (var2 >= 1L) {
               if (var16 == 0) {
                  if (var24 != 0) {
                     var38 = dev.purxiy.ui.theme.ThemePalette.TEXT;
                     break label58;
                  }

                  var38 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
               }

               var10008 = dev.purxiy.ui.theme.ThemePalette.TEXT;
            }

            var38 = dev.purxiy.gfx.GfxHelper_L.lerp(var38, var10008, var25);
         }

         var4.textEllipsized(var34, var35, var10003, var10004, 10.5F, var37, var38, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         byte var30 = var16;
         if (var2 > 1L) {
            if (var16 == 0) {
               if (var24 != 0) {
                  E(var4, var21 + var17 - 13.0F, var14, var22 + 13.0F);
               }

               var18++;
            }

            var30 = var16;
         }

         if (var30 != 0) {
            break;
         }
      }
   }

   @Nullable
   private dev.purxiy.gfx.texture.TextureTexture K(int var1, int var2, byte var3, int var4, MountVehicles.w var5) {
      long var6 = (long)var2 << 32 | (long)var3 << 56 >>> 32 | (long)var4 << 40 >>> 40;
      boolean var8 = false;
      boolean[] var10000 = this.l;
      if (var3 < 0) {
         if (this.l[var1]) {
            return this.Q[var1];
         }

         var10000 = this.l;
      }

      var10000[var1] = true;

      try {
         this.Q[var1] = dev.purxiy.gfx.texture.TextureTexture.load(
            a(1841009220 - (char)-6314, -1841009220 - -((char)-14721), (int)var6)
               + var5.id()
               + a(1841009220 - (char)-6305, -1841009220 - -((char)-18413), (int)var6)
         );
      } catch (Exception var10) {
         this.Q[var1] = null;
      }

      return this.Q[var1];
   }

   private void R(long var1, dev.purxiy.ui.canvas.UiCanvas var3, dev.purxiy.gfx.GfxAlphaDepth var4, MountVehicles.w var5) {
      float var45 = 0.0F;
      float var41 = 0.0F;
      MountRotate3d var29 = null;
      MountRotate3d var32 = null;
      long var10001 = var1 ^ 21184204015054L;
      int var6 = (int)((var1 ^ 21184204015054L) >>> 56);
      int var7 = (int)((var1 ^ 21184204015054L) << 8 >>> 32);
      int var8 = (int)(var10001 << 40 >>> 40);
      var10001 = var1 ^ 125298812146539L;
      int var9 = (int)((var1 ^ 125298812146539L) >>> 56);
      int var10 = (int)((var1 ^ 125298812146539L) << 8 >>> 32);
      int var11 = (int)(var10001 << 40 >>> 40);
      List var17 = var5.paints();
      int var18 = this.O.J.argb();
      boolean var16 = false;
      int var19 = -1;
      int var20 = 0;

      int var30;
      label115: {
         label119: {
            while (true) {
               if (var20 < var17.size()) {
                  var30 = var18;
                  if (var16) {
                     break;
                  }

                  label108: {
                     if (!var16) {
                        if (var18 != ((MountVehicles.m)var17.get(var20)).color()) {
                           break label108;
                        }

                        var30 = var20;
                     }

                     var19 = var30;
                  }

                  var20++;
                  if (!var16) {
                     continue;
                  }
               }

               var29 = this;
               if (var16) {
                  break label119;
               }

               var30 = this.G;
               break;
            }

            if (var30 < 0) {
               var30 = var19;
               break label115;
            }

            var29 = this;
         }

         var30 = var29.G;
      }

      var20 = var30;
      dev.purxiy.gfx.GfxAlphaDepth var31 = var4;
      dev.purxiy.gfx.font.FontResource var35 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
      int var10004 = (int)var1;
      String var38 = "Paint finish";
      var45 = 0.0F;
      var41 = 0.0F;
      if (!var16) {
         var45 = 0.0F;
         var41 = 0.0F;
         var4.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Paint finish", this.T, this.V + 538.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         var31 = var4;
         var35 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
         var38 = var20 >= 0 ? ((MountVehicles.m)var17.get(var20)).name() : a(-1042661850 + -18873, -1042661850 + -((char)-18745), (int)var1);
      }

      int var50;
      label92: {
         var41 = this.T + this.S;
         var45 = this.V + 538.0F;
         var50 = this.G;
         label91:
         if (!var16) {
            if (this.G >= 0) {
               var50 = this.G;
               if (var16) {
                  break label91;
               }

               if (this.G != var19) {
                  var50 = dev.purxiy.ui.theme.ThemePalette.TEXT;
                  break label92;
               }
            }

            short var49 = 13962;
            long var10007 = 6798962640402728662L ^ var1;
            var50 = -4222985;
         }

         var50 = dev.purxiy.ui.theme.ThemeUniforms.tint(var50);
      }

      var31.text(var35, var38, var41, var45, 10.5F, var50, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      float var21 = this.S / (float)Math.max(1, var17.size());
      int var22 = -1;
      int var23 = 0;

      while (true) {
         if (var23 < var17.size()) {
            FontResource var37 = null;
            FontResource var51 = null;
            FontResource var48 = null;
            String var40 = null;
            MountVehicles.m var24 = (MountVehicles.m)var17.get(var23);
            float var25 = this.T + var21 * ((float)var23 + 0.5F);
            float var26 = this.V + 554.0F + 16.0F;
            if (var1 < 0L) {
               return;
            }

            var32 = this;
            if (var16) {
               break;
            }

            float var27;
            label75: {
               byte var36 = (byte)var6;
               short var42 = 20685;
               long var46 = 7512805431821312155L ^ var1;
               var27 = this.N(var36, var3, 11 + var23, var25 - var21 / 2.0F + 2.0F, var26 - 16.0F - 4.0F, var21 - 4.0F, var7, 56.0F, var8);
               Object var33 = this;
               if (!var16) {
                  if (!this.U) {
                     break label75;
                  }

                  var33 = var3.hoverTarget();
               }

               short var39 = 3149;
               long var43 = 8325196476148022300L ^ var1;
               if (var33 == this.m[11 + var23]) {
                  var22 = var23;
               }
            }

            float var44 = 16.0F * (1.0F + 0.06F * var27);
            var10004 = var24.color();
            int var10005 = var23;
            if (!var16) {
               var10005 = var23 == var19 ? 1 : 0;
            }

            int var53;
            float var48_f = 0.0F;
            float var51_f = 0.0F;
            label68: {
               int var13 = var10005;
               int var14 = ((var10004));
               float var15 = var44;
               e(var4, var25, var26, (byte)var9, var15, var14, var10, (var13 != 0), var11, var27);
               var37 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
               var40 = var24.name();
               var48_f = var26 + 16.0F + 15.0F;
               var51_f = var21 - 6.0F;
               var53 = var23;
               if (!var16) {
                  if (var23 == var19) {
                     var53 = dev.purxiy.ui.theme.ThemePalette.TEXT;
                     break label68;
                  }

                  var53 = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               }

               var53 = dev.purxiy.gfx.GfxHelper_L.lerp(var53, dev.purxiy.ui.theme.ThemePalette.TEXT_2, var27);
            }

            var4.textEllipsized(var37, var40, var25, var48_f, 9.0F, var51_f, var53, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
            var23++;
            if (!var16) {
               continue;
            }
         }

         var32 = this;
         break;
      }

      var32.G = var22;
   }

   private static void e(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, byte var3, float var4, int var5, int var6, boolean var7, int var8, float var9) {
      long var10 = (long)var3 << 56 | (long)var6 << 32 >>> 8 | (long)var8 << 40 >>> 40;
      boolean var12 = false;
      if (var7 || var9 > 0.01F) {
         float var10003 = var4;
         if (var8 > 0) {
            var10003 = var4 + 4.5F;
         }

         var0.ring(
            var1,
            var2,
            var10003,
            var7 ? 1.6F : 1.2F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(13962, 6798946195426973117L ^ var10)), var7 ? 0.9F : 0.45F * var9)
         );
      }

      var0.shadow(var1 - var4, var2 - var4, var4 * 2.0F, var4 * 2.0F, var4, 10.0F, 0.0F, 0.0F, 3.0F, a(9493, 2968730922260334122L ^ var10));
      var0.roundRectGradient(
         var1 - var4,
         var2 - var4,
         var4 * 2.0F,
         var4 * 2.0F,
         var4,
         120.0F,
         dev.purxiy.gfx.GfxHelper_L.lerp(var5, -1, 0.28F),
         dev.purxiy.gfx.GfxHelper_L.lerp(var5, a(9834, 3638911145403516254L ^ var10), 0.38F)
      );
      var0.softCircle(var1 - var4 * 0.32F, var2 - var4 * 0.42F, var4 * 0.28F, var4 * 0.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.32F));
      var0.ring(var1, var2, var4 - 0.5F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.12F));
   }

   private float N(byte var1, dev.purxiy.ui.canvas.UiCanvas var2, int var3, float var4, float var5, float var6, int var7, float var8, int var9) {
      boolean var12 = false;
      boolean var13 = this.U && var2.hover(this.m[var3], var4, var5, var6, var8, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      return this.m[var3].target(var13 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var2.dt));
   }

   private static void L(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, long var2, float var4, float var5, float var6, float var7, boolean var8, float var9) {
      int var10007 = 13679;
      long var10008 = 7469508956121490481L ^ var2;
      var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(-15330778);
      short var13 = 13962;
      long var10009 = 6798913294068901838L ^ var2;
      var10007 = dev.purxiy.gfx.GfxHelper_L.lerp(var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), (var8 ? 0.1F : 0.02F) + var9 * 0.04F);
      short var14 = 22911;
      var10009 = 3873475354042435645L ^ var2;
      int var15 = dev.purxiy.ui.theme.ThemeUniforms.tint(-15922411);
      short var18 = 13962;
      long var10010 = 6798913294068901838L ^ var2;
      var0.roundRectGradient(
         var1, var4, var5, var6, var7, 90.0F, var10007, dev.purxiy.gfx.GfxHelper_L.lerp(var15, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), (var8 ? 0.06F : 0.01F) + var9 * 0.02F)
      );
      float var10006 = var8 ? 1.3F : 1.0F;
      short var12 = 13962;
      var10008 = 6798913294068901838L ^ var2;
      var0.roundRectOutline(var1, var4, var5, var6, var7, var10006, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var8 ? 0.7F : 0.12F + var9 * 0.2F));
   }

   private static void E(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, long var2, float var4) {
      short var10004 = 13962;
      long var10005 = 6798999186470211756L ^ var2;
      var0.circle(var1, var4, 6.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
      var0.icon("check", var1, var4, 8.5F, dev.purxiy.ui.theme.ThemePalette.BG_1);
   }

   private static void Y(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, int var4, short var5, int var6, float var7, float var8, boolean var9) {
      int var13;
      label22: {
         long var10 = (long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48;
         boolean var12 = false;
         var0.roundRect(
            var1,
            var2,
            var3,
            var7,
            8.0F,
            var9
               ? dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.26F)
               : dev.purxiy.gfx.GfxHelper_L.lerp(a(31462, 8233164025165607675L ^ var10), a(23710, 933192614934926489L ^ var10), var8)
         );
         var13 = ((var9) ? 1 : 0);
         int var10008 = 0;
         if (var5 < 0) {
            if (true) {
               if (var9) {
                  var13 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.45F + 0.15F * var8);
                  break label22;
               }

               var13 = a(17108, 6333929479214582485L ^ var10);
            }

            var10008 = a(27999, 3695714674788951386L ^ var10);
         }

         var13 = dev.purxiy.gfx.GfxHelper_L.lerp(var13, var10008, var8);
      }

      var0.roundRectOutline(var1, var2, var3, var7, 8.0F, 1.0F, var13);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 39740452338691L;
      if (this.U && var3 == 0 && !(var1 < this.T) && !(var1 >= this.T + this.S)) {
         float var6 = var1 - this.T;
         float var7 = var2 - this.V;
         float var8 = (this.S - 16.0F) / 3.0F;
         if (var7 >= 284.0F && var7 < 524.0F) {
            int var9 = (int)(var6 / (var8 + 8.0F));
            int var10 = (int)((var7 - 284.0F) / 80.0F);
            int var11 = var10 * 3 + var9;
            if (var11 >= 0 && var11 < this.u.size() && var6 - (float)var9 * (var8 + 8.0F) < var8 && var7 - 284.0F - (float)var10 * 80.0F < 72.0F) {
               String var12 = this.u.get(var11);
               if (!this.O.u.is(var12)) {
                  this.O.selectStyle(var12);
                  this.L = 0.72F;
                  this.o = 3.0F;
               }

               int var16 = 880135050 - (char)-3757;
               int var18 = -880135050 - -((char)-10353);
               int var20 = (int)var4;
               dev.purxiy.loader.fabric.FabricListener_W.play("SELECT");
               return true;
            }
         }

         if (var7 >= 550.0F && var7 < 608.0F) {
            List var13 = MountVehicles.get(this.O.u.get()).paints();
            int var14 = (int)(var6 / (this.S / (float)var13.size()));
            if (var14 >= 0 && var14 < var13.size()) {
               this.O.J.set(((MountVehicles.m)var13.get(var14)).color());
               int var15 = 880135050 - (char)-3738;
               int var17 = -880003980 + -((char)-9939);
               int var19 = (int)var4;
               dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
               return true;
            }
         }

         if (var7 >= 14.0F && var7 < 40.0F && var6 >= this.S - 94.0F && var6 < this.S - 14.0F) {
            this.K = !this.K;
            dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
            return true;
         } else if (var7 >= 44.0F && var7 < 266.0F) {
            this.g = true;
            this.F = var1;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.g) {
         this.L = this.L + (var1 - this.F) * 0.012F;
         this.F = var1;
         this.o = 6.0F;
      }
   }

   public void mouseUp() {
      this.g = false;
   }

   public void close() {
      this.mouseUp();

      for (int var1 = 0; var1 < this.Q.length; var1++) {
         if (this.Q[var1] != null) {
            this.Q[var1].close();
         }

         this.Q[var1] = null;
      }
   }
   static {
      String[] var13 = new String[22];
      int var11 = 0;
      String var10 = "\u0088jjKÍJ\têe\u001báë\u008eh¦\u008c\u0007 Ø¶\u0000\u0085WQ\f\u0012Ká\u009cWöc\u0089÷nØ~\u0005\u000fCÔD´\u0005ëP\u0018T,\u0005â°Y\u0086\u0093\u0004u5%\u0011\u00127ûàvK^ësu\u009d(ê³\u00106üÌP\u0003öÑÔ\u0005¥ø\u0095\u008f\n\u0005:\u001c\"Ýk\u0010\u009c\u0089d³ÑÄ\\¬C\u00970º\u0007ÀT\u001e\fGSÕç\u008cåÏ|P¬t¿\u0005t¸»;Y\u0006\u008d\u0001ç!\u0088)\u0005f»¨ß±\u0004¹\u0094&¤\u0007ï¬sÜìò\u009e\u0005Z\u001e'ëÉ";
      int var12 = "\u0088jjKÍJ\têe\u001báë\u008eh¦\u008c\u0007 Ø¶\u0000\u0085WQ\f\u0012Ká\u009cWöc\u0089÷nØ~\u0005\u000fCÔD´\u0005ëP\u0018T,\u0005â°Y\u0086\u0093\u0004u5%\u0011\u00127ûàvK^ësu\u009d(ê³\u00106üÌP\u0003öÑÔ\u0005¥ø\u0095\u008f\n\u0005:\u001c\"Ýk\u0010\u009c\u0089d³ÑÄ\\¬C\u00970º\u0007ÀT\u001e\fGSÕç\u008cåÏ|P¬t¿\u0005t¸»;Y\u0006\u008d\u0001ç!\u0088)\u0005f»¨ß±\u0004¹\u0094&¤\u0007ï¬sÜìò\u009e\u0005Z\u001e'ëÉ"
         .length();
      char var9 = 6;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label65: {
               char[] var24 = var10000.toCharArray();
               int var10003 = var24.length;
               int var14 = 0;
               var39 = var24;
               int _vf_len_1 = var10003;
               char[] var49;
               int var10004;
               if (var10003 <= 1) {
                  var49 = var24;
                  var10004 = var14;
               } else {
                  var39 = var24;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var49 = var24;
                  var10004 = var14;
               }

               while (true) {
                  var49[var10004] = (char)(var49[var10004] ^ switch (var14 % 7) {
                     case 0 -> 98;
                     case 1 -> 12;
                     case 2 -> 66;
                     case 3 -> 47;
                     case 4 -> 78;
                     case 5 -> 127;
                     default -> 11;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var49 = var39;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var49 = var39;
                     var10004 = var14;
                  }
               }
            }

            String var56 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var56;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     c = new String[22];
                     long var0 = 43499815017988L;
                     long[] var6 = new long[24];
                     int var3 = 0;
                     String var4 = "tæ\u0017\u0004®Ê\u0086QR\u000ew¿I\u0018\u0019\u0013¾Ïºí\u008dH\bZ\u0093±#Z\u007fvlÂ\u0019b\te?\u00010EíÞïyT¬|àrAßÊ\u0087Øq¢j¾+ìÚVÜ(Â\u0002-\u00ad\u0006m\u0081$'u \u008ahÇ\u0005s\u0018¬Iá\u009fï\u001ag[JP\u000f¯\u008a8\u0095§ØW¡ßf.«C~{7Ó/\u009a\u0019ûÏ\u009e¬\u0088®\u009fh¾1-EÔ3îb×K;7E\u00ad¶IÎû\t\u0097\\á¤\u000eN©\u00adáª>\u000f\u009e.\u008e@´\u0007þ\u009b]8ú±öÅ\u001d9\nâ±b\u0014H¿ôt";
                     int var5 = "tæ\u0017\u0004®Ê\u0086QR\u000ew¿I\u0018\u0019\u0013¾Ïºí\u008dH\bZ\u0093±#Z\u007fvlÂ\u0019b\te?\u00010EíÞïyT¬|àrAßÊ\u0087Øq¢j¾+ìÚVÜ(Â\u0002-\u00ad\u0006m\u0081$'u \u008ahÇ\u0005s\u0018¬Iá\u009fï\u001ag[JP\u000f¯\u008a8\u0095§ØW¡ßf.«C~{7Ó/\u009a\u0019ûÏ\u009e¬\u0088®\u009fh¾1-EÔ3îb×K;7E\u00ad¶IÎû\t\u0097\\á¤\u000eN©\u00adáª>\u000f\u009e.\u008e@´\u0007þ\u009b]8ú±öÅ\u001d9\nâ±b\u0014H¿ôt"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var31 = var3++;
                        long var45 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var57 = -1;

                        while (true) {
                           long var60 = var45 ^ var0;
                           switch (var57) {
                              case 0:
                                 var19[var31] = var60;
                                 if (var2 >= var5) {
                                    d = var6;
                                    f = new Integer[24];
                                    short var20 = 2653;
                                    z = 3;
                                    short var21 = 28639;
                                    s = -4222985;
                                    short var22 = 2653;
                                    v = 3;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var31] = var60;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "^ó¯\u0097\u0016J\u0006\u008dî{Öð\t$ð<";
                                 var5 = "^ó¯\u0097\u0016J\u0006\u008dî{Öð\t$ð<".length();
                                 var2 = 0;
                           }

                           int var33 = var2;
                           var2 += 8;
                           var7 = var4.substring(var33, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var31 = var3++;
                           var45 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var57 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var56;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "G\u0089æQÿ\u0004\u0015\u0005N·¥Þ\u0099";
                  var12 = "G\u0089æQÿ\u0004\u0015\u0005N·¥Þ\u0099".length();
                  var9 = 7;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -22988) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 30;
            case 1 -> 193;
            case 2 -> 122;
            case 3 -> 242;
            case 4 -> 65;
            case 5 -> 78;
            case 6 -> 19;
            case 7 -> 130;
            case 8 -> 168;
            case 9 -> 221;
            case 10 -> 11;
            case 11 -> 38;
            case 12 -> 231;
            case 13 -> 104;
            case 14 -> 145;
            case 15 -> 119;
            case 16 -> 243;
            case 17 -> 121;
            case 18 -> 176;
            case 19 -> 90;
            case 20 -> 53;
            case 21 -> 244;
            case 22 -> 172;
            case 23 -> 224;
            case 24 -> 155;
            case 25 -> 27;
            case 26 -> 207;
            case 27 -> 163;
            case 28 -> 88;
            case 29 -> 123;
            case 30 -> 252;
            case 31 -> 47;
            case 32 -> 31;
            case 33 -> 177;
            case 34 -> 157;
            case 35 -> 237;
            case 36 -> 158;
            case 37 -> 24;
            case 38 -> 114;
            case 39 -> 117;
            case 40 -> 195;
            case 41 -> 100;
            case 42 -> 89;
            case 43 -> 70;
            case 44 -> 2;
            case 45 -> 16;
            case 46 -> 233;
            case 47 -> 64;
            case 48 -> 6;
            case 49 -> 226;
            case 50 -> 213;
            case 51 -> 144;
            case 52 -> 181;
            case 53 -> 150;
            case 54 -> 28;
            case 55 -> 241;
            case 56 -> 201;
            case 57 -> 154;
            case 58 -> 239;
            case 59 -> 200;
            case 60 -> 49;
            case 61 -> 182;
            case 62 -> 124;
            case 63 -> 13;
            case 64 -> 192;
            case 65 -> 5;
            case 66 -> 113;
            case 67 -> 80;
            case 68 -> 194;
            case 69 -> 92;
            case 70 -> 67;
            case 71 -> 189;
            case 72 -> 52;
            case 73 -> 185;
            case 74 -> 204;
            case 75 -> 151;
            case 76 -> 37;
            case 77 -> 112;
            case 78 -> 60;
            case 79 -> 142;
            case 80 -> 50;
            case 81 -> 148;
            case 82 -> 39;
            case 83 -> 0;
            case 84 -> 156;
            case 85 -> 98;
            case 86 -> 69;
            case 87 -> 254;
            case 88 -> 245;
            case 89 -> 94;
            case 90 -> 147;
            case 91 -> 208;
            case 92 -> 126;
            case 93 -> 137;
            case 94 -> 48;
            case 95 -> 36;
            case 96 -> 127;
            case 97 -> 46;
            case 98 -> 209;
            case 99 -> 103;
            case 100 -> 205;
            case 101 -> 81;
            case 102 -> 128;
            case 103 -> 40;
            case 104 -> 183;
            case 105 -> 83;
            case 106 -> 222;
            case 107 -> 236;
            case 108 -> 108;
            case 109 -> 135;
            case 110 -> 1;
            case 111 -> 56;
            case 112 -> 125;
            case 113 -> 99;
            case 114 -> 95;
            case 115 -> 238;
            case 116 -> 101;
            case 117 -> 248;
            case 118 -> 106;
            case 119 -> 219;
            case 120 -> 202;
            case 121 -> 45;
            case 122 -> 180;
            case 123 -> 178;
            case 124 -> 131;
            case 125 -> 169;
            case 126 -> 230;
            case 127 -> 211;
            case 128 -> 214;
            case 129 -> 34;
            case 130 -> 72;
            case 131 -> 235;
            case 132 -> 82;
            case 133 -> 25;
            case 134 -> 29;
            case 135 -> 35;
            case 136 -> 59;
            case 137 -> 203;
            case 138 -> 9;
            case 139 -> 51;
            case 140 -> 249;
            case 141 -> 105;
            case 142 -> 44;
            case 143 -> 218;
            case 144 -> 58;
            case 145 -> 91;
            case 146 -> 184;
            case 147 -> 115;
            case 148 -> 43;
            case 149 -> 174;
            case 150 -> 191;
            case 151 -> 110;
            case 152 -> 170;
            case 153 -> 165;
            case 154 -> 22;
            case 155 -> 225;
            case 156 -> 210;
            case 157 -> 215;
            case 158 -> 143;
            case 159 -> 179;
            case 160 -> 62;
            case 161 -> 141;
            case 162 -> 118;
            case 163 -> 21;
            case 164 -> 228;
            case 165 -> 54;
            case 166 -> 255;
            case 167 -> 246;
            case 168 -> 111;
            case 169 -> 161;
            case 170 -> 26;
            case 171 -> 187;
            case 172 -> 86;
            case 173 -> 15;
            case 174 -> 173;
            case 175 -> 102;
            case 176 -> 166;
            case 177 -> 149;
            case 178 -> 190;
            case 179 -> 76;
            case 180 -> 160;
            case 181 -> 251;
            case 182 -> 73;
            case 183 -> 116;
            case 184 -> 250;
            case 185 -> 199;
            case 186 -> 107;
            case 187 -> 140;
            case 188 -> 206;
            case 189 -> 227;
            case 190 -> 87;
            case 191 -> 23;
            case 192 -> 41;
            case 193 -> 167;
            case 194 -> 68;
            case 195 -> 164;
            case 196 -> 162;
            case 197 -> 96;
            case 198 -> 66;
            case 199 -> 55;
            case 200 -> 61;
            case 201 -> 216;
            case 202 -> 134;
            case 203 -> 57;
            case 204 -> 220;
            case 205 -> 196;
            case 206 -> 109;
            case 207 -> 42;
            case 208 -> 234;
            case 209 -> 188;
            case 210 -> 4;
            case 211 -> 152;
            case 212 -> 7;
            case 213 -> 240;
            case 214 -> 212;
            case 215 -> 75;
            case 216 -> 120;
            case 217 -> 229;
            case 218 -> 197;
            case 219 -> 79;
            case 220 -> 32;
            case 221 -> 74;
            case 222 -> 175;
            case 223 -> 12;
            case 224 -> 8;
            case 225 -> 247;
            case 226 -> 223;
            case 227 -> 20;
            case 228 -> 136;
            case 229 -> 159;
            case 230 -> 146;
            case 231 -> 232;
            case 232 -> 63;
            case 233 -> 17;
            case 234 -> 77;
            case 235 -> 71;
            case 236 -> 14;
            case 237 -> 3;
            case 238 -> 10;
            case 239 -> 93;
            case 240 -> 132;
            case 241 -> 171;
            case 242 -> 186;
            case 243 -> 133;
            case 244 -> 198;
            case 245 -> 18;
            case 246 -> 85;
            case 247 -> 253;
            case 248 -> 153;
            case 249 -> 138;
            case 250 -> 129;
            case 251 -> 217;
            case 252 -> 139;
            case 253 -> 97;
            case 254 -> 84;
            default -> 33;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8707;
      if (f[var3] == null) {
         f[var3] = (int)(d[var3] ^ var1);
      }

      return f[var3];
   }
}
