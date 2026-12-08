package dev.purxiy.features.regionmap;

import dev.purxiy.core.asset.AssetMode;
import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.Locale;
import net.minecraft.class_1937;
import net.minecraft.class_3532;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import javax.annotation.Nullable;

public final class RegionMapHud extends HudElement {
   private static final float I = 8.0F;
   private static final float H = 24.0F;
   private static final float x = 18.0F;
   private static final float s = 14.0F;
   private static final float g = 2.2F;
   private static final float l = 0.7F;
   private static final float A = 16.2F;
   private static final float w = 3.0F;
   private static final float k = 143.6F;
   private static final float e = 149.6F;
   private static final float P = 165.6F;
   private static final float z = 10.5F;
   private static final int n;
   private static final int R;
   private static final double i = 96400.0;
   private static final double U = 41800.0;
   private static boolean y;
   private static double j;
   private static double T;
   @Nullable
   private static class_5321<class_1937> Q;
   private final BooleanSetting G;
   private final BooleanSetting M;
   private final BooleanSetting d;
   private double c;
   private double N;
   private float S;
   private boolean L;
   private long Y;
   @Nullable
   private class_638 t;
   private boolean p;
   private final AssetHelper_O J;
   private final AssetHelper_O B;
   private final AssetHelper_O f;
   private final AssetHelper_O Z;
   private final AssetHelper_O X;
   private final AssetHelper_O u;
   private final RegionMapHud.Inner_i C;
   private final RegionMapHud.Inner_i h;
   private float a;
   @Nullable
   private RegionmapISO88591.Inner_a o;
   private float b;
   private float r;
   private final RegionMapHud.Inner_i E;
   public static boolean W;
   private static final String[] m;
   private static final String[] q;
   private static final long[] v;
   private static final Integer[] D;

   public RegionMapHud() {
      super("region_map", "Region Map", "Donut SMP's regions, and which one you are in", "earth", 0.0, 0.36);
      long var1 = 44469385322699L;
      long var3 = var1 ^ 14609215144785L;
      this.G = this.bool("numbers", "Region numbers", "The number of every region on the map", true);
      this.M = this.bool("legend", "Legend", "Which colour is which server location", true);
      this.d = this.bool("next", "Next region", "The region you are heading for and how far away it is", true);
      this.L = true;
      this.Y = -1L;
      this.J = new AssetHelper_O(0.0F, 90.0F, 19.0F);
      this.B = new AssetHelper_O(0.0F, 90.0F, 19.0F);
      this.f = new AssetHelper_O(0.0F, 90.0F, 19.0F);
      this.Z = new AssetHelper_O(0.0F, 90.0F, 19.0F);
      this.X = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      this.u = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      this.C = new RegionMapHud.Inner_i(var3);
      this.h = new RegionMapHud.Inner_i(var3);
      this.a = 1.0F;
      this.E = new RegionMapHud.Inner_i(var3);
   }

   @Override
   protected float cornerRadius() {
      return 9.0F;
   }

   @Override
   protected void onEnable() {
      this.p = false;
      this.C.N = "";
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      var2[0] = 165.6F;
      var2[1] = this.J() + (this.M.enabled() ? 22.0F : 0.0F) + 8.0F - 3.0F;
   }

   private float E() {
      return 36.0F;
   }

   private float J() {
      return this.E() + 149.6F + 7.0F;
   }

   private void i(int var1, long var2, HudHelper_W var4) {
      RegionMapHud var33 = null;
      long var5;
      int var7;
      int var8;
      int var9;
      label182: {
         boolean var37;
         RegionMapHud var10000;
         label181: {
            label185: {
               var5 = (long)var1 << 32 | var2 << 32 >>> 32;
               long var10001 = var5 ^ 99432773489460L;
               var7 = (int)((var5 ^ 99432773489460L) >>> 32);
               var8 = (int)((var5 ^ 99432773489460L) << 32 >>> 48);
               var9 = (int)(var10001 << 48 >>> 48);
               boolean var10 = false;
               long var11 = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
               if (true) {
                  if (var11 == this.Y) {
                     return;
                  }

                  var10000 = this;
                  var37 = false;
                  if (var2 <= 1L) {
                     break label181;
                  }

                  if (false) {
                     break label185;
                  }

                  this.Y = var11;
               }

               if (var4.level == this.t) {
                  break label182;
               }

               this.t = var4.level;
               var10000 = this;
            }

            var37 = false;
         }

         var10000.p = var37;
      }

      float var13;
      class_5321 var14;
      label167: {
         label197: {
            HudHelper_W var28;
            label188: {
               var13 = dev.purxiy.core.asset.AssetMode.PANEL.dt(var4.dt);
               boolean var27 = false;
               var14 = class_1937.field_25179;
               if (var1 > 0) {
                  if (false) {
                     break label197;
                  }

                  var28 = var4;
                  if (var2 < 1L) {
                     break label188;
                  }

                  var27 = var4.live();
               }

               if (!var27) {
                  this.c = 96400.0 + 900.0 * Math.sin((double)var4.time * 0.13);
                  this.N = 41800.0;
                  break label197;
               }

               var28 = var4;
            }

            float var15 = var28.partialTick;
            this.c = class_3532.method_16436((double)var15, var4.player.field_6038, var4.player.method_23317());
            this.N = class_3532.method_16436((double)var15, var4.player.field_5989, var4.player.method_23321());
            this.S = var4.player.method_5705(var15);
            class_5321 var29 = var4.level.method_27983();
            boolean var38 = false;
            if (var1 >= 0) {
               if (true) {
                  label149: {
                     var14 = var29;
                     if (var1 > 0) {
                        if (Double.isNaN(j)) {
                           break label149;
                        }

                        this.c = j;
                     }

                     this.N = T;
                  }

                  var29 = Q;
               }

               var38 = false;
            }

            if (!var38) {
               if (var29 == null) {
                  break label167;
               }

               var29 = Q;
            }

            var14 = var29;
            break label167;
         }

         this.S = 215.0F + 20.0F * (float)Math.sin((double)(var4.time * 0.4F));
      }

      int var16;
      int var17;
      int var26;
      int var30;
      label135: {
         label191: {
            this.L = var14 == class_1937.field_25179;
            var26 = dev.purxiy.features.regionmap.RegionmapISO88591.cell(this.c);
            var16 = dev.purxiy.features.regionmap.RegionmapISO88591.cell(this.N);
            var17 = dev.purxiy.features.regionmap.RegionmapISO88591.id(var26, var16);
            var30 = ((this.L) ? 1 : 0);
            boolean var39 = false;
            if (var1 >= 0) {
               if (true) {
                  if (!this.L) {
                     break label191;
                  }

                  var30 = var17;
               }

               var39 = false;
            }

            if (var39) {
               break label135;
            }

            if (var30 >= 0) {
               var30 = 1;
               break label135;
            }
         }

         var30 = 0;
      }

      int var18;
      label192: {
         var18 = var30;
         boolean var31 = false;
         RegionMapHud.Inner_i var19 = this.R(var14, var26, var16, var17, var7, (short)var8, (short)var9);
         if (var1 >= 0) {
            if (false) {
               break label192;
            }

            var31 = var19.N.equals(this.C.N);
         }

         label116: {
            label115:
            if (!var31) {
               RegionMapHud.Inner_i var32 = this.C;
               if (var2 > 0L) {
                  if (this.C.N.isEmpty()) {
                     var33 = this;
                     if (var1 < 0) {
                        break label116;
                     }

                     this.C.set(var19);
                     break label115;
                  }

                  this.h.set(this.C);
                  var32 = this.C;
               }

               var32.set(var19);
               this.a = 0.0F;
            }

            var33 = this;
         }

         var33.a = Math.min(1.0F, this.a + var13 / 0.38F);
      }

      label105: {
         float var20;
         float var21;
         int var22;
         int var23;
         label104: {
            var20 = (float)class_3532.method_15350(dev.purxiy.features.regionmap.RegionmapISO88591.grid(this.c), 0.0, 9.0);
            boolean var34 = false;
            var21 = (float)class_3532.method_15350(dev.purxiy.features.regionmap.RegionmapISO88591.grid(this.N), 0.0, 9.0);
            var22 = class_3532.method_15340(var26, 0, a(17304, 8250428377835708951L ^ var5));
            var23 = class_3532.method_15340(var16, 0, a(28104, 5384708221593979991L ^ var5));
            if (var2 > 0L) {
               if (true) {
                  RegionMapHud var35 = this;
                  if (var2 >= 0L) {
                     if (this.p && this.L) {
                        break label104;
                     }

                     this.J.snap(var20);
                     this.B.snap(var21);
                     this.f.snap((float)var22);
                     this.Z.snap((float)var23);
                     var35 = this;
                  }

                  var35.p = this.L;
               }

               var34 = false;
            }

            if (!var34) {
               break label105;
            }
         }

         this.J.target(var20).update(var13);
         this.B.target(var21).update(var13);
         this.f.target((float)var22).update(var13);
         this.Z.target((float)var23).update(var13);
      }

      AssetHelper_O var36 = this.X.target(var18 != 0 ? 1.0F : 0.0F);
      if (var1 > 0) {
         var36.update(var13);
         var36 = this.u;
      }

      var36.target(this.L ? 1.0F : 0.0F).update(var13);
      double var24 = Math.toRadians((double)this.S);
      this.o = this.L ? dev.purxiy.features.regionmap.RegionmapISO88591.ahead(this.c, this.N, -Math.sin(var24), Math.cos(var24)) : null;
   }

   private RegionMapHud.Inner_i R(class_5321 var1, int var2, int var3, int var4, int var5, short var6, short var7) {
      long var8;
      RegionMapHud.Inner_i var11;
      int var10000;
      label49: {
         label54: {
            var8 = (long)var5 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48;
            boolean var10 = false;
            var11 = this.E;
            if (true) {
               if (var1 == class_1937.field_25179) {
                  break label54;
               }

               var11.N = a(-1435478640 - -((char)-28655), 1435478640 - 11200, (int)var8) + var1.method_29177();
            }

            var11.k = var1 == class_1937.field_25180
               ? a(-1435478640 - -((char)-28642), -1435478640 - -((char)-23722), (int)var8)
               : (
                  var1 == class_1937.field_25181
                     ? a(-1435478640 - -((char)-28640), -1435478640 - -((char)-23601), (int)var8)
                     : a(-1435478640 - -((char)-28625), 1435478640 - (char)-29454, (int)var8)
               );
            var10000 = 0;
            var11.F = a(-1435478640 - -((char)-28654), -1435478640 - -18444, (int)var8);
            if (var7 > 0) {
               break label49;
            }

            var11.w = false;
            var11.K = a(-1435478640 - -((char)-28631), -1435478640 - -16150, (int)var8);
            var11.r = dev.purxiy.ui.theme.ThemeUniforms.tint(a(4841, 312064256967729235L ^ var8));
            if (true) {
               return var11;
            }
         }

         var10000 = var4;
      }

      int var10001 = 0;
      if (var7 < 0) {
         if (true) {
            if (var10000 < 0) {
               if (var7 >= 0) {
                  return var11;
               }

               var11.N = a(-1435478640 - -((char)-28647), -1435478640 - -26069, (int)var8);
               var11.k = a(-1435478640 - -((char)-28634), -1435478640 - -12843, (int)var8);
               var11.F = a(-1435478640 - -((char)-28639), 1435478640 - 13217, (int)var8);
               var11.w = false;
               var11.K = a(-1435478640 - -((char)-28628), 1435478640 - 18376, (int)var8);
               var11.r = dev.purxiy.ui.theme.ThemeUniforms.tint(a(9573, 7530958842890213330L ^ var8));
               if (true) {
                  return var11;
               }
            }

            var10000 = var2;
         }

         var10001 = var3;
      }

      RegionmapISO88591.Inner_b var12 = dev.purxiy.features.regionmap.RegionmapISO88591.host(var10000, var10001);
      var11.N = a(-1435478640 - -((char)-28650), 1435478640 - 16915, (int)var8) + var4;
      var11.k = a(-1435478640 - -((char)-28653), 1435478640 - 14126, (int)var8) + var4;
      var11.F = var12.t;
      var11.w = true;
      var11.K = a(-1435478640 - -((char)-28652), -1435478640 - -24382, (int)var8);
      var11.r = var12.A;
      return var11;
   }

   @Override
   protected void render(GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 109202412650187L;
      long var10001 = var3 ^ 103116733401676L;
      int var5 = (int)((var3 ^ 103116733401676L) >>> 56);
      int var6 = (int)((var3 ^ 103116733401676L) << 8 >>> 32);
      int var7 = (int)(var10001 << 40 >>> 40);
      int var8 = (int)((var3 ^ 19722462030618L) >>> 32);
      long var9 = (var3 ^ 19722462030618L) << 32 >>> 32;
      long var11 = var3 ^ 113979295023851L;
      long var13 = var3 ^ 17180544078775L;
      this.i(var8, var9, var2);
      float var15 = this.contentWidth();
      float var16 = this.contentHeight();
      this.panel(var1, 0.0F, 0.0F, var15, var16, this.cornerRadius());
      this.x(var1, var11);
      this.m(var1, var13);
      if (this.M.enabled()) {
         this.J(var1, (byte)var5, var6, var7);
      }
   }

   private void x(GfxAlphaDepth var1, long var2) {
      long var4 = var2 ^ 121576711378014L;
      float var7 = 19.0F;
      boolean var6 = false;
      float var8 = 8.0F;
      float var9 = var7 - 9.0F;
      float var10 = dev.purxiy.core.asset.AssetListener_U.STANDARD.apply(this.a);
      int var11 = dev.purxiy.gfx.GfxHelper_L.lerp(this.h.r, this.C.r, var10);
      int var12 = dev.purxiy.gfx.GfxHelper_L.lerp(var11, dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.45F);
      var1.glow(var8, var9, 18.0F, 18.0F, 5.5F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var11, 0.3F));
      var1.roundRectGradient(var8, var9, 18.0F, 18.0F, 5.5F, 135.0F, var11, var12);
      short var10008 = 26203;
      long var10009 = 1976294753645538868L ^ var2;
      var1.roundRectOutline(var8, var9, 18.0F, 18.0F, 5.5F, 1.0F, 822083583);
      float var13 = var8 + 18.0F + 7.0F;
      if (!var6) {
         if (var10 < 1.0F) {
            var1.pushAlpha(1.0F - var10);
            this.D(var1, this.h, var8, var4, var7, var13, -5.0F * var10);
            var1.popAlpha();
         }

         var1.pushAlpha(var10);
         this.D(var1, this.C, var8, var4, var7, var13, 5.0F * (1.0F - var10));
         var1.popAlpha();
      }

      RegionmapISO88591.Inner_a var14 = this.o;
      if (this.d.enabled() && var14 != null) {
         float var15;
         String var18;
         label24: {
            var15 = 157.6F;
            RegionmapISO88591.Inner_a var10000 = var14;
            if (!var6) {
               if (var14.id() < 0) {
                  var18 = a(1952943000 + 21457, -1952943000 + -23294, (int)var2);
                  break label24;
               }

               var10000 = var14;
            }

            var18 = Integer.toString(var10000.id());
         }

         String var16 = var18;
         float var17 = this.text(
            var1, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var16, var15, var7 - 4.4F, 8.4F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         dev.purxiy.hud.base.BaseHelper_V.arrow(var1, var15 - var17 - 5.5F, var7 - 4.4F, dev.purxiy.hud.base.BaseHelper_V.facing(this.S, true), 0.62F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         FontResource var10002 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
         String var10003 = distance(var14.distance());
         this.text(var1, var10002, "in " + var10003, var15, var7 + 5.4F, 6.4F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      }
   }

   private void D(GfxAlphaDepth var1, RegionMapHud.Inner_i var2, float var3, long var4, float var6, float var7, float var8) {
      float var10005 = var3 + 9.0F;
      float var10006 = var6 + var8 * 0.6F;
      short var10008 = 27777;
      long var10009 = 8120177000338387115L ^ var4;
      this.icon(var1, var2.K, var10005, var10006, 9.5F, -218103809);
      boolean var9 = false;
      if (var4 > 1L) {
         RegionMapHud var10000 = this;
         GfxAlphaDepth var10001 = var1;
         if (!var9) {
            this.text(
               var1, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var2.k, var7, var6 - 4.4F + var8, 8.6F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            if (var2.w) {
               dev.purxiy.core.i18n.I18n.pause();
            }

            var10000 = this;
            var10001 = var1;
         }

         var10000.text(
            var10001, dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var2.F, var7, var6 + 5.4F + var8, 6.6F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      if (var2.w) {
         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   private void m(GfxAlphaDepth var1, long var2) {
      float var21 = 0.0F;
      long var4 = var2 ^ 6833442948107L;
      float var7 = this.E();
      short var10006 = 16937;
      long var10007 = 889895294326496009L ^ var2;
      var1.roundRect(8.0F, var7, 149.6F, 149.6F, 7.0F, 855638016);
      short var37 = 15427;
      long var10008 = 1148663598821909862L ^ var2;
      var1.roundRectOutline(8.0F, var7, 149.6F, 149.6F, 7.0F, 1.0F, 234881023);
      float var8 = 11.0F;
      float var9 = var7 + 3.0F;
      float var10 = this.X.value();
      byte var6 = 0;
      float var11 = this.u.value();
      float var12 = this.f.value();
      float var13 = this.Z.value();
      float var14 = var8 + this.J.value() * 16.2F - 1.1F;
      float var15 = var9 + this.B.value() * 16.2F - 1.1F;
      this.b = var14;
      this.r = var15;
      var1.pushAlpha(0.45F + 0.55F * var11);
      int var16 = 0;

      while (true) {
         short var10001 = 4458;
         long var10002 = 3523724011928324163L ^ var2;
         if (var16 < 9) {
            byte var10000 = var6;
            if (var2 >= 1L) {
               if (var6 != 0) {
                  break;
               }

               var10000 = 0;
            }

            int var17 = var10000;

            label64: {
               while (true) {
                  var10001 = 21581;
                  var10002 = 3571451838792551787L ^ var2;
                  if (var17 < 9) {
                     float var18 = var10 * Math.max(0.0F, 1.0F - Math.abs((float)var17 - var12)) * Math.max(0.0F, 1.0F - Math.abs((float)var16 - var13));
                     var10000 = var6;
                     if (var2 < 0L) {
                        break label64;
                     }

                     this.Q(var1, var8, var9, var4, var17, var16, var18);
                     if (var6 != 0) {
                        break;
                     }

                     var17++;
                     if (var6 == 0) {
                        continue;
                     }
                  }

                  if (var2 >= 1L) {
                     var16++;
                  }
                  break;
               }

               var10000 = var6;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         if (var2 > 0L) {
            int var27 = 0;
            label75: {
               float var25 = var10;
               if (var6 == 0) {
                  float var30 = 0.01F;
                  if (var2 >= 1L) {
                     if (!(var10 > 0.01F)) {
                        break label75;
                     }

                     var25 = var8;
                     var30 = var12 * 16.2F;
                  }

                  var25 += var30;
               }

               float var22;
               label43: {
                  var21 = var25;
                  var22 = var9 + var13 * 16.2F;
                  RegionmapISO88591.Inner_b var23 = dev.purxiy.features.regionmap.RegionmapISO88591.host(Math.round(var12), Math.round(var13));
                  RegionmapISO88591.Inner_b var26 = var23;
                  if (var6 == 0) {
                     if (var23 == null) {
                        short var28 = 9573;
                        long var31 = 7530883942304955467L ^ var2;
                        var27 = dev.purxiy.ui.theme.ThemeUniforms.tint(-11910301);
                        break label43;
                     }

                     var26 = var23;
                  }

                  var27 = var26.A;
               }

               int var19 = var27;
               var1.glow(var21, var22, 14.0F, 14.0F, 4.0F, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var19, 0.45F * var10));
               var1.roundRectOutline(var21 - 1.2F, var22 - 1.2F, 16.4F, 16.4F, 4.6F, 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.92F * var10));
               float var20 = dev.purxiy.hud.base.BaseHelper_V.facing(this.S, true);
               var1.pushAlpha(var10);
               float var33 = var15 + 0.4F;
               short var10005 = 9557;
               long var35 = 7722350836236663928L ^ var2;
               var1.softCircle(var14, var33, 4.2F, 5.0F, -1728053248);
               var10005 = 12596;
               long var36 = 8025854523717036051L ^ var2;
               dev.purxiy.hud.base.BaseHelper_V.arrow(var1, var14, var15, var20, 1.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-15593954));
               dev.purxiy.hud.base.BaseHelper_V.arrow(var1, var14, var15, var20, 0.72F, dev.purxiy.ui.theme.ThemePalette.TEXT);
               var1.popAlpha();
            }

            var1.popAlpha();
         }
         break;
      }
   }

   private void Q(GfxAlphaDepth var1, float var2, float var3, long var4, int var6, int var7, float var8) {
      float var38 = 0.0F;
      float var39 = 0.0F;
      float var40 = 0.0F;
      float var41 = 0.0F;
      float var43 = 0.0F;
      float var45 = 0.0F;
      float var47 = 0.0F;
      float var49 = 0.0F;
      byte var9;
      RegionmapISO88591.Inner_b var10;
      int var34;
      label214: {
         var10 = dev.purxiy.features.regionmap.RegionmapISO88591.host(var6, var7);
         var9 = 0;
         RegionmapISO88591.Inner_b var10000 = var10;
         if (var9 == 0) {
            if (var10 == null) {
               return;
            }

            var34 = var6;
            if (var4 >= 1L) {
               if (var9 != 0) {
                  break label214;
               }

               var34 = var6 - 1;
            }

            var10000 = dev.purxiy.features.regionmap.RegionmapISO88591.host(var34, var7);
         }

         var34 = var10000 == var10 ? 1 : 0;
      }

      int var11;
      label205: {
         var11 = var34;
         var34 = var6;
         if (var4 >= 1L) {
            if (var9 != 0) {
               break label205;
            }

            var34 = var6 + 1;
         }

         var34 = dev.purxiy.features.regionmap.RegionmapISO88591.host(var34, var7) == var10 ? 1 : 0;
      }

      int var12;
      label199: {
         var12 = var34;
         var34 = var6;
         int var10001 = var9;
         if (var4 >= 1L) {
            if (var9 != 0) {
               break label199;
            }

            var10001 = var7 - 1;
         }

         var34 = dev.purxiy.features.regionmap.RegionmapISO88591.host(var6, var10001) == var10 ? 1 : 0;
      }

      int var13;
      label193: {
         var13 = var34;
         var34 = var6;
         int var53 = var9;
         if (var4 > 0L) {
            if (var9 != 0) {
               break label193;
            }

            var53 = var7 + 1;
         }

         var34 = dev.purxiy.features.regionmap.RegionmapISO88591.host(var6, var53) == var10 ? 1 : 0;
      }

      int var14;
      float var15;
      float var54;
      label187: {
         var14 = var34;
         var15 = 0.75F;
         var38 = var2;
         if (var4 > 1L) {
            var54 = (float)var6;
            if (var9 != 0) {
               break label187;
            }

            var38 = var2 + var54 * 16.2F;
         }

         var54 = var11 != 0 ? var15 : 0.0F;
      }

      float var16;
      label181: {
         var16 = var38 - var54;
         var39 = var3;
         int var55 = var7;
         if (var4 > 0L) {
            var54 = (float)var7;
            if (var9 != 0) {
               break label181;
            }

            var39 = var3 + var54 * 16.2F;
            var55 = var13;
         }

         var54 = var55 != 0 ? var15 : 0.0F;
      }

      float var17;
      label175: {
         var17 = var39 - var54;
         var40 = var2;
         int var57 = var6;
         if (var4 > 1L) {
            var54 = (float)var6;
            if (var9 != 0) {
               break label175;
            }

            var40 = var2 + var54 * 16.2F + 14.0F;
            var57 = var12;
         }

         var54 = var57 != 0 ? var15 : 0.0F;
      }

      float var18;
      label169: {
         var18 = var40 + var54;
         var41 = var3;
         int var59 = var7;
         if (var4 >= 0L) {
            var54 = (float)var7;
            if (var9 != 0) {
               break label169;
            }

            var41 = var3 + var54 * 16.2F + 14.0F;
            var59 = var14;
         }

         var54 = var59 != 0 ? var15 : 0.0F;
      }

      float var19;
      float var20;
      float var21;
      label163: {
         label162: {
            var19 = var41 + var54;
            var20 = 4.0F;
            var21 = 1.2F;
            var34 = var11;
            if (var9 == 0) {
               if (var11 != 0) {
                  break label162;
               }

               var34 = var13;
            }

            if (var34 == 0) {
               var43 = var20;
               break label163;
            }
         }

         var43 = var21;
      }

      float var22;
      label154: {
         label153: {
            var22 = var43;
            var34 = var12;
            if (var9 == 0) {
               if (var12 != 0) {
                  break label153;
               }

               var34 = var13;
            }

            if (var34 == 0) {
               var45 = var20;
               break label154;
            }
         }

         var45 = var21;
      }

      float var23;
      label145: {
         label144: {
            var23 = var45;
            var34 = var12;
            if (var9 == 0) {
               if (var12 != 0) {
                  break label144;
               }

               var34 = var14;
            }

            if (var34 == 0) {
               var47 = var20;
               break label145;
            }
         }

         var47 = var21;
      }

      float var24;
      label136: {
         label135: {
            var24 = var47;
            var34 = var11;
            if (var9 == 0) {
               if (var11 != 0) {
                  break label135;
               }

               var34 = var14;
            }

            if (var34 == 0) {
               var49 = var20;
               break label136;
            }
         }

         var49 = var21;
      }

      float var25 = var49;
      int var50 = 26706;
      long var61 = 3188976885511320949L ^ var4;
      int var26 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-14936271), var10.A, 0.55F), var10.A, var8);
      var1.roundRect(var16, var17, var18 - var16, var19 - var17, var22, var23, var24, var25, var26);
      float var65;
      var50 = (var65 = var8 - 0.01F) == 0.0F ? 0 : (var65 < 0.0F ? -1 : 1);
      int var62 = var9;
      if (var4 > 0L) {
         if (var9 == 0) {
            if (var50 > 0) {
               float var10003 = var18 - var16;
               float var10004 = var19 - var17;
               float var10005 = Math.min(var22, var23);
               int var10007 = dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.22F * var8);
               short var10008 = 24663;
               long var10009 = 3716233286701612403L ^ var4;
               var1.roundRectGradient(var16, var17, var10003, var10004, var10005, 90.0F, var10007, 16777215);
            }

            var50 = ((this.G.enabled()) ? 1 : 0);
         }

         var62 = var9;
      }

      if (var4 > 1L) {
         if (var62 == 0) {
            if (var50 == 0) {
               return;
            }

            var50 = var6;
         }

         var62 = var7;
      }

      String var27 = dev.purxiy.features.regionmap.RegionmapISO88591.number(var50, var62);
      float var28 = var27.length() >= 3 ? 5.0F : 5.8F;
      short var52 = 22244;
      float var29 = var2 + (float)var6 * 16.2F + 7.0F;
      long var63 = 1779563040848071620L ^ var4;
      float var30 = var3 + (float)var7 * 16.2F + 7.0F;
      float var31 = (float)Math.hypot((double)(var29 - this.b), (double)(var30 - this.r));
      float var32 = 1.0F - this.X.value() * (1.0F - class_3532.method_15363((var31 - 3.5F) / 4.5F, 0.0F, 1.0F));
      short var64 = 2216;
      long var10002 = 113401714191799689L ^ var4;
      int var33 = dev.purxiy.gfx.GfxHelper_L.fade(dev.purxiy.gfx.GfxHelper_L.lerp(-1275068417, dev.purxiy.ui.theme.ThemeUniforms.tint(-267186654), var8), var32);
      var1.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var27, var29, var30 + 0.2F, var28, var33, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
   }

   private void J(GfxAlphaDepth var1, byte var2, int var3, int var4) {
      byte var7;
      RegionmapISO88591.Inner_b[] var8;
      float var9;
      float var10;
      RegionmapISO88591.Inner_b var17;
      label51: {
         var8 = RegionmapISO88591.Inner_b.values();
         var9 = this.J();
         var7 = 0;
         var10 = 49.86667F;
         RegionMapHud var10000 = this;
         if (var7 == 0) {
            if (!(this.X.target() > 0.5F)) {
               var17 = null;
               break label51;
            }

            var10000 = this;
         }

         var17 = dev.purxiy.features.regionmap.RegionmapISO88591.host(dev.purxiy.features.regionmap.RegionmapISO88591.cell(var10000.c), dev.purxiy.features.regionmap.RegionmapISO88591.cell(this.N));
      }

      RegionmapISO88591.Inner_b var11 = var17;
      int var12 = 0;

      while (var12 < var8.length) {
         RegionmapISO88591.Inner_b var13;
         float var14;
         float var15;
         int var16;
         label55: {
            var13 = var8[var12];
            var14 = 11.0F + (float)(var12 / 2) * var10;
            var15 = var9 + (float)(var12 % 2) * 10.5F + 5.25F;
            var16 = var13 == var11 ? 1 : 0;
            int var18 = var7;
            if (var4 > 0) {
               if (var7 != 0) {
                  break label55;
               }

               var18 = var16;
            }

            if (var18 != 0) {
               var1.ring(var14 + 2.6F, var15, 4.1F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var13.A, 0.75F));
            }

            var1.circle(var14 + 2.6F, var15, 2.6F, var13.A);
            dev.purxiy.core.i18n.I18n.pause();
         }

         float var10004 = var14 + 9.0F;
         float var10005 = var15 + 0.2F;
         int var10007 = var16;
         if (var7 == 0) {
            var10007 = var16 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
         }

         this.text(var1, dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var13.t, var10004, var10005, 6.4F, var10007, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         dev.purxiy.core.i18n.I18n.resume();
         var12++;
         if (var7 != 0) {
            break;
         }
      }
   }

   static String distance(double var0) {
      long var2 = 123218383243548L;
      long var4 = Math.max(10L, Math.round(var0 / 10.0) * 10L);
      if (var4 < 1000L) {
         int var10 = 66452490 + (char)-20935;
         int var12 = -66452490 + -((char)-15752);
         int var14 = (int)var2;
         return var4 + " m";
      } else {
         double var6 = var0 / 1000.0;
         String var10000;
         if (var6 < 9.95) {
            var10000 = String.format(Locale.ROOT, "%.1f km", var6);
         } else {
            long var8 = Math.round(var6);
            int var9 = 66452490 + (char)-20924;
            int var11 = -66452490 + -((char)-14510);
            int var13 = (int)var2;
            var10000 = var8 + " km";
         }

         return var10000;
      }
   }
   static {
      String[] var13 = new String[31];
      int var11 = 0;
      String var10 = "\"¨Ëú\u009b!\u0013%c@\u0087\u00810\u0080p>ª\u0015N¾\u00adò\u0087ý¥|¨\u0016I\u0088øoÿ¾9m«:\u0001J/\u00ad±EÛ\u0007\u0011\u007fFÀÀ\u00adÐ%t+\n¯\n;ÿ»\u009d\u0014Õ=guF;[\"7Ç²ÜÊ\u00042F{t@ëà¾o\r9\u0081P\u0007{\u0004\u009e¶\u009a\u0015\u0099\u0004\u0088e«]\u001c-wåÁ´\u008d\u0017WY\u0083\u008c\u0080®*ÔUéº\u0094n°O\u001bh¿\n\u0086i\u0007O\u0005©\u008f=Du\b¦X\u007fé\u0018âÝ´\u0006\u009e(j&Dö\u0006?\u0096+ü\u0016\u0017-df\u0011´\u0019òúRñ¶\u0098Ùã\nB&\u0093ao< *\u0099S?\u00194£å\u009f¬v3¶\u0095\u0003>|êÙ\u0094cë\u000b\b5¾éS÷= \u008cÁ²-{\u0093»!°Y\u007f\u008c\u001f¯Ò\u00940\u0089\u000fþýB\u0091W¯8S±\u0099Ó¿WÚù\u0081\u00978hk®a'cÑÏ\u0096!\u0003L\u0005R\u000b.\u0089\u0005\u0003\u001bwRÐ-Á\u0000\u0004nÑ)\b\u0006è[\u0080H\u0019;\u0005cåè\n¥\u000bï®\u0002ÐrÉ¡\u0019WYÕ\u0003\u008f\u008c\u0087\u0007\u008bwõ$ÞQ\"\u0012]µ3ÉËý©>ØZXöbU»,_¦\nÔ¿þØ×®W~ø@\u0003\u0000Ä[\u0007\u0005éý@ò\u009a\u0010\u0007zqÀ,ÃÛA\n6J\u0086fØyÉ¤»?\naOàÄgB,\u0010Y'\u000e'y¤\u0000\u009cµA\u001e¾2á\u000fÿ+";
      int var12 = "\"¨Ëú\u009b!\u0013%c@\u0087\u00810\u0080p>ª\u0015N¾\u00adò\u0087ý¥|¨\u0016I\u0088øoÿ¾9m«:\u0001J/\u00ad±EÛ\u0007\u0011\u007fFÀÀ\u00adÐ%t+\n¯\n;ÿ»\u009d\u0014Õ=guF;[\"7Ç²ÜÊ\u00042F{t@ëà¾o\r9\u0081P\u0007{\u0004\u009e¶\u009a\u0015\u0099\u0004\u0088e«]\u001c-wåÁ´\u008d\u0017WY\u0083\u008c\u0080®*ÔUéº\u0094n°O\u001bh¿\n\u0086i\u0007O\u0005©\u008f=Du\b¦X\u007fé\u0018âÝ´\u0006\u009e(j&Dö\u0006?\u0096+ü\u0016\u0017-df\u0011´\u0019òúRñ¶\u0098Ùã\nB&\u0093ao< *\u0099S?\u00194£å\u009f¬v3¶\u0095\u0003>|êÙ\u0094cë\u000b\b5¾éS÷= \u008cÁ²-{\u0093»!°Y\u007f\u008c\u001f¯Ò\u00940\u0089\u000fþýB\u0091W¯8S±\u0099Ó¿WÚù\u0081\u00978hk®a'cÑÏ\u0096!\u0003L\u0005R\u000b.\u0089\u0005\u0003\u001bwRÐ-Á\u0000\u0004nÑ)\b\u0006è[\u0080H\u0019;\u0005cåè\n¥\u000bï®\u0002ÐrÉ¡\u0019WYÕ\u0003\u008f\u008c\u0087\u0007\u008bwõ$ÞQ\"\u0012]µ3ÉËý©>ØZXöbU»,_¦\nÔ¿þØ×®W~ø@\u0003\u0000Ä[\u0007\u0005éý@ò\u009a\u0010\u0007zqÀ,ÃÛA\n6J\u0086fØyÉ¤»?\naOàÄgB,\u0010Y'\u000e'y¤\u0000\u009cµA\u001e¾2á\u000fÿ+"
         .length();
      char var9 = 7;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var37;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var14 = 0;
               var37 = var23;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var23;
                  var10004 = var14;
               } else {
                  var37 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var47 = var23;
                  var10004 = var14;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var14 % 7) {
                     case 0 -> 10;
                     case 1 -> 69;
                     case 2 -> 126;
                     case 3 -> 39;
                     case 4 -> 35;
                     case 5 -> 123;
                     default -> 20;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var37;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var47 = var37;
                     var10004 = var14;
                  }
               }
            }

            String var54 = new String(var37).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var54;
                  if ((var17 += var9) >= var12) {
                     m = var13;
                     q = new String[31];
                     long var0 = 55128375857887L;
                     long[] var6 = new long[18];
                     int var3 = 0;
                     String var4 = "©2\u008aÀg¥å\u00116Ø§¼\tÐw\nL\u001d'5\nädªÉ5j\u0007\u008ea\u0013m>\u0090ÌqwÞrÁß\u0087îÎNt\u0099®ª=R)§\u008c Üê²6û\u0013·e:SOÈ\"óÊ \u0003aÑ G\u0092]\u008f\u0093\u001e\u00ad\u0013ùO\u001c5õH\u0082:^Ñû·é4r¿Ë~öÀ\u008b»\u0010PÙ\u0004 ¹$rOH\u0082>BÙìØµX21¨\u0083Û";
                     int var5 = "©2\u008aÀg¥å\u00116Ø§¼\tÐw\nL\u001d'5\nädªÉ5j\u0007\u008ea\u0013m>\u0090ÌqwÞrÁß\u0087îÎNt\u0099®ª=R)§\u008c Üê²6û\u0013·e:SOÈ\"óÊ \u0003aÑ G\u0092]\u008f\u0093\u001e\u00ad\u0013ùO\u001c5õH\u0082:^Ñû·é4r¿Ë~öÀ\u008b»\u0010PÙ\u0004 ¹$rOH\u0082>BÙìØµX21¨\u0083Û"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var30 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var30 = var3++;
                        long var43 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var58 = var43 ^ var0;
                           switch (var55) {
                              case 0:
                                 var19[var30] = var58;
                                 if (var2 >= var5) {
                                    v = var6;
                                    D = new Integer[18];
                                    short var20 = 8926;
                                    R = -14936271;
                                    short var21 = 17720;
                                    n = -11910301;
                                    j = Double.NaN;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var58;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "ðÜQÑÙ*ËQ!Õ}I]X?4";
                                 var5 = "ðÜQÑÙ*ËQ!Õ}I]X?4".length();
                                 var2 = 0;
                           }

                           int var32 = var2;
                           var2 += 8;
                           var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var30 = var3++;
                           var43 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var54;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "Å\u00957]\u0004Õà¶\u0017\u0007\u0089\u0002Ýu";
                  var12 = "Å\u00957]\u0004Õà¶\u0017\u0007\u0089\u0002Ýu".length();
                  var9 = 11;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 9025) & 65535;
      if (q[var3] == null) {
         char[] var4 = m[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 7;
            case 1 -> 8;
            case 2 -> 247;
            case 3 -> 152;
            case 4 -> 218;
            case 5 -> 26;
            case 6 -> 24;
            case 7 -> 248;
            case 8 -> 9;
            case 9 -> 219;
            case 10 -> 65;
            case 11 -> 110;
            case 12 -> 239;
            case 13 -> 16;
            case 14 -> 44;
            case 15 -> 225;
            case 16 -> 169;
            case 17 -> 187;
            case 18 -> 104;
            case 19 -> 254;
            case 20 -> 227;
            case 21 -> 220;
            case 22 -> 95;
            case 23 -> 233;
            case 24 -> 6;
            case 25 -> 253;
            case 26 -> 201;
            case 27 -> 79;
            case 28 -> 216;
            case 29 -> 69;
            case 30 -> 154;
            case 31 -> 237;
            case 32 -> 141;
            case 33 -> 106;
            case 34 -> 215;
            case 35 -> 114;
            case 36 -> 175;
            case 37 -> 202;
            case 38 -> 211;
            case 39 -> 4;
            case 40 -> 230;
            case 41 -> 246;
            case 42 -> 238;
            case 43 -> 58;
            case 44 -> 228;
            case 45 -> 137;
            case 46 -> 195;
            case 47 -> 38;
            case 48 -> 33;
            case 49 -> 78;
            case 50 -> 82;
            case 51 -> 190;
            case 52 -> 204;
            case 53 -> 136;
            case 54 -> 40;
            case 55 -> 129;
            case 56 -> 21;
            case 57 -> 103;
            case 58 -> 156;
            case 59 -> 3;
            case 60 -> 128;
            case 61 -> 46;
            case 62 -> 52;
            case 63 -> 222;
            case 64 -> 251;
            case 65 -> 146;
            case 66 -> 25;
            case 67 -> 210;
            case 68 -> 45;
            case 69 -> 144;
            case 70 -> 87;
            case 71 -> 200;
            case 72 -> 112;
            case 73 -> 234;
            case 74 -> 242;
            case 75 -> 240;
            case 76 -> 160;
            case 77 -> 170;
            case 78 -> 186;
            case 79 -> 57;
            case 80 -> 131;
            case 81 -> 11;
            case 82 -> 75;
            case 83 -> 243;
            case 84 -> 67;
            case 85 -> 150;
            case 86 -> 81;
            case 87 -> 17;
            case 88 -> 108;
            case 89 -> 153;
            case 90 -> 196;
            case 91 -> 213;
            case 92 -> 172;
            case 93 -> 63;
            case 94 -> 208;
            case 95 -> 60;
            case 96 -> 166;
            case 97 -> 70;
            case 98 -> 149;
            case 99 -> 5;
            case 100 -> 36;
            case 101 -> 126;
            case 102 -> 59;
            case 103 -> 28;
            case 104 -> 191;
            case 105 -> 74;
            case 106 -> 133;
            case 107 -> 118;
            case 108 -> 162;
            case 109 -> 120;
            case 110 -> 255;
            case 111 -> 64;
            case 112 -> 119;
            case 113 -> 30;
            case 114 -> 42;
            case 115 -> 181;
            case 116 -> 62;
            case 117 -> 135;
            case 118 -> 168;
            case 119 -> 116;
            case 120 -> 73;
            case 121 -> 252;
            case 122 -> 1;
            case 123 -> 179;
            case 124 -> 54;
            case 125 -> 167;
            case 126 -> 23;
            case 127 -> 132;
            case 128 -> 14;
            case 129 -> 229;
            case 130 -> 111;
            case 131 -> 199;
            case 132 -> 99;
            case 133 -> 19;
            case 134 -> 249;
            case 135 -> 127;
            case 136 -> 189;
            case 137 -> 174;
            case 138 -> 35;
            case 139 -> 100;
            case 140 -> 98;
            case 141 -> 48;
            case 142 -> 250;
            case 143 -> 93;
            case 144 -> 123;
            case 145 -> 115;
            case 146 -> 145;
            case 147 -> 209;
            case 148 -> 124;
            case 149 -> 214;
            case 150 -> 171;
            case 151 -> 163;
            case 152 -> 47;
            case 153 -> 139;
            case 154 -> 97;
            case 155 -> 134;
            case 156 -> 143;
            case 157 -> 197;
            case 158 -> 241;
            case 159 -> 92;
            case 160 -> 236;
            case 161 -> 77;
            case 162 -> 22;
            case 163 -> 49;
            case 164 -> 66;
            case 165 -> 71;
            case 166 -> 18;
            case 167 -> 173;
            case 168 -> 39;
            case 169 -> 102;
            case 170 -> 206;
            case 171 -> 31;
            case 172 -> 105;
            case 173 -> 164;
            case 174 -> 10;
            case 175 -> 91;
            case 176 -> 80;
            case 177 -> 192;
            case 178 -> 205;
            case 179 -> 117;
            case 180 -> 20;
            case 181 -> 147;
            case 182 -> 122;
            case 183 -> 178;
            case 184 -> 43;
            case 185 -> 55;
            case 186 -> 203;
            case 187 -> 217;
            case 188 -> 177;
            case 189 -> 194;
            case 190 -> 226;
            case 191 -> 159;
            case 192 -> 83;
            case 193 -> 29;
            case 194 -> 41;
            case 195 -> 2;
            case 196 -> 121;
            case 197 -> 27;
            case 198 -> 212;
            case 199 -> 89;
            case 200 -> 231;
            case 201 -> 185;
            case 202 -> 113;
            case 203 -> 34;
            case 204 -> 182;
            case 205 -> 183;
            case 206 -> 72;
            case 207 -> 161;
            case 208 -> 165;
            case 209 -> 61;
            case 210 -> 68;
            case 211 -> 138;
            case 212 -> 50;
            case 213 -> 224;
            case 214 -> 96;
            case 215 -> 107;
            case 216 -> 176;
            case 217 -> 232;
            case 218 -> 223;
            case 219 -> 53;
            case 220 -> 184;
            case 221 -> 56;
            case 222 -> 94;
            case 223 -> 198;
            case 224 -> 85;
            case 225 -> 12;
            case 226 -> 151;
            case 227 -> 76;
            case 228 -> 90;
            case 229 -> 180;
            case 230 -> 51;
            case 231 -> 148;
            case 232 -> 244;
            case 233 -> 207;
            case 234 -> 15;
            case 235 -> 235;
            case 236 -> 0;
            case 237 -> 32;
            case 238 -> 125;
            case 239 -> 155;
            case 240 -> 221;
            case 241 -> 37;
            case 242 -> 130;
            case 243 -> 193;
            case 244 -> 84;
            case 245 -> 188;
            case 246 -> 140;
            case 247 -> 88;
            case 248 -> 245;
            case 249 -> 109;
            case 250 -> 101;
            case 251 -> 158;
            case 252 -> 157;
            case 253 -> 86;
            case 254 -> 142;
            default -> 13;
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

         q[var3] = new String(var4).intern();
      }

      return q[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13406;
      if (D[var3] == null) {
         D[var3] = (int)(v[var3] ^ var1);
      }

      return D[var3];
   }

   private static final class Inner_i {
      String N = "";
      String k = "";
      String F = "";
      boolean w;
      String K;
      int r;
      private static final String a;
      private static final long b;

      private Inner_i(long var1) {
         this.K = a;
         this.r = dev.purxiy.ui.theme.ThemeUniforms.tint((int)b);
      }

      void set(RegionMapHud.Inner_i var1) {
         this.N = var1.N;
         this.k = var1.k;
         this.F = var1.F;
         this.w = var1.w;
         this.K = var1.K;
         this.r = var1.r;
      }
      static {
         _vf_static: {
         char[] var10001 = "xWvC1\nd".toCharArray();
         int var10003 = var10001.length;
         int var2 = 0;
         char[] var15 = var10001;
         int var6 = var10003;
         char[] var23;
         int var10004;
         char var10005;
         byte var10006;
         if (var10003 <= 1) {
            var23 = var10001;
            var10004 = var2;
            var10005 = var10001[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 21;
                  break;
               case 1:
                  var10006 = 54;
                  break;
               case 2:
                  var10006 = 6;
                  break;
               case 3:
                  var10006 = 110;
                  break;
               case 4:
                  var10006 = 65;
                  break;
               case 5:
                  var10006 = 99;
                  break;
               default:
                  var10006 = 10;
            }
         } else {
            var15 = var10001;
            var6 = var10003;
            if (var10003 <= var2) {
               String var31 = new String(var10001).intern();
               byte var12 = -1;
               a = var31;
               long var3 = 110800670724492L;
               long var20 = -2390034159837588753L ^ var3;
               byte var13 = -1;
               b = var20;
               break _vf_static;
            }

            var23 = var10001;
            var10004 = var2;
            var10005 = var10001[var2];
            switch (var2 % 7) {
               case 0:
                  var10006 = 21;
                  break;
               case 1:
                  var10006 = 54;
                  break;
               case 2:
                  var10006 = 6;
                  break;
               case 3:
                  var10006 = 110;
                  break;
               case 4:
                  var10006 = 65;
                  break;
               case 5:
                  var10006 = 99;
                  break;
               default:
                  var10006 = 10;
            }
         }

         while (true) {
            var23[var10004] = (char)(var10005 ^ var10006);
            var2++;
            if (var6 == 0) {
               var10004 = var6;
               var23 = var15;
               var10005 = var15[var6];
               switch (var2 % 7) {
                  case 0:
                     var10006 = 21;
                     break;
                  case 1:
                     var10006 = 54;
                     break;
                  case 2:
                     var10006 = 6;
                     break;
                  case 3:
                     var10006 = 110;
                     break;
                  case 4:
                     var10006 = 65;
                     break;
                  case 5:
                     var10006 = 99;
                     break;
                  default:
                     var10006 = 10;
               }
            } else {
               if (var6 <= var2) {
                  String var30 = new String(var15).intern();
                  byte var10 = -1;
                  a = var30;
                  long var0 = 110800670724492L;
                  long var19 = -2390034159837588753L ^ var0;
                  byte var11 = -1;
                  b = var19;
                  break _vf_static;
               }

               var23 = var15;
               var10004 = var2;
               var10005 = var15[var2];
               switch (var2 % 7) {
                  case 0:
                     var10006 = 21;
                     break;
                  case 1:
                     var10006 = 54;
                     break;
                  case 2:
                     var10006 = 6;
                     break;
                  case 3:
                     var10006 = 110;
                     break;
                  case 4:
                     var10006 = 65;
                     break;
                  case 5:
                     var10006 = 99;
                     break;
                  default:
                     var10006 = 10;
               }
            }
         }
      
         }
      }
   }
}
