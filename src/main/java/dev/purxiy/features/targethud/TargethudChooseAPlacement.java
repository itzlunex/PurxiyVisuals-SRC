package dev.purxiy.features.targethud;

import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.List;
import net.minecraft.class_1068;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class TargethudChooseAPlacement {
   public static final float b = 222.0F;
   private static final float x = 51.0F;
   private static final float m = 132.0F;
   private static final float I = 156.0F;
   private static final String[] l;
   private static final String U;
   private static final float v = 0.33F;
   private static final float w = 0.95F;
   private static final float L = 16.0F;
   private static final float Z = 64.0F;
   private final TargetHud y;
   private final TargetHud J = new TargetHud();
   private final HudHelper_W P = new HudHelper_W();
   private final Object[] T = new Object[]{new Object(), new Object()};
   private final TargethudISO88591.Inner_c E = new TargethudISO88591.Inner_c();
   private final dev.purxiy.core.asset.AssetHelper_O X = new dev.purxiy.core.asset.AssetHelper_O(1.0F, 200.0F, 28.0F);
   private int S = -1;
   private float e = 1.0F;
   private float B;
   private float F = -1.0F;
   private float D;
   private float z;
   private float o;
   private float R;
   private boolean M;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] f;

   public TargethudChooseAPlacement(TargetHud var1) {
      this.y = var1;
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 136116872944489L;
      long var8 = var6 ^ 69742598684528L;
      long var10001 = var6 ^ 18709615203420L;
      int var10 = (int)((var6 ^ 18709615203420L) >>> 48);
      int var11 = (int)((var6 ^ 18709615203420L) << 16 >>> 32);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var6 ^ 64111615996496L;
      long var15 = var6 ^ 122259252373863L;
      long var17 = var6 ^ 92991172803491L;
      this.z = var2;
      this.o = var3;
      this.R = var4;
      this.M = var5;
      dev.purxiy.gfx.GfxAlphaDepth var19 = var1.canvas;
      var19.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Choose a placement", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var19.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, "On your screen, or in the world right beside them", var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      this.e(var15, var1);
      float var20 = (var4 - 8.0F) / 2.0F;
      float var21 = Math.max(0.4F, Math.min(0.62F, (var20 * 0.66999996F - 16.0F - 14.0F) / 180.0F));

      for (int var22 = 0; var22 < 2; var22++) {
         float var23 = var2 + (float)var22 * (var20 + 8.0F);
         float var24 = var3 + 51.0F;
         boolean var25 = this.y.a.is(l[var22]);
         boolean var26 = var5 && var1.hover(this.T[var22], var23, var24, var20, 156.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         var19.roundRect(
            var23,
            var24,
            var20,
            156.0F,
            10.0F,
            var25 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-13623231) : (var26 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-14542287) : dev.purxiy.ui.theme.ThemeUniforms.tint(-15725540))
         );
         this.n(var19, var23 + 3.0F, var24 + 3.0F, var20 - 6.0F, var17, 129.0F);
      }

      var19.captureBackdrop();
      class_2960 var37 = class_1068.method_62620().comp_1626().comp_3627();
      TargethudNameTags var38 = TargethudNameTags.current();

      for (int var39 = 0; var39 < 2; var39++) {
         float var40 = var2 + (float)var39 * (var20 + 8.0F);
         float var41 = var3 + 51.0F;
         boolean var27 = this.y.a.is(l[var39]);
         float var28 = var40 + 3.0F;
         float var29 = var41 + 3.0F;
         float var30 = var20 - 6.0F;
         float var31 = 129.0F;
         float var32 = var28 + var30 * 0.33F;
         float var33 = var29 + var31 - 14.0F;
         float var34 = var33 - 64.0F;
         var19.pushClip(var28, var29, var30, var31, 8.0F);
         dev.purxiy.features.targethud.TargethudISO885913.figure(var19, var37, var32, var33);
         var19.push();
         var19.translate(var32, var34 - 6.0F);
         var19.scale(0.95F);
         dev.purxiy.features.targethud.TargethudISO88591.draw(var19, this.E, var38.look(), var38.Z.floatValue());
         var19.pop();
         u((char)var10, var19, var11, var32, var12, var34 + 26.0F);
         if (var39 == 0) {
            V(var19, var28, var29, var13, var30, var31);
            Y(var19, var28 + var30 / 2.0F, var29 + var31 - 3.0F, var8);
         }

         float var35 = var39 == 0 ? var28 + var30 - 10.0F - 180.0F * var21 : var32 + 16.0F + 5.0F;
         float var36 = var39 == 0 ? var29 + var31 - 20.0F - 66.0F * var21 : var34;
         var19.push();
         var19.translate(var35, var36);
         var19.scale(var21);
         this.J.renderSample(var19, this.P);
         var19.pop();
         var19.popClip();
         var19.roundRectOutline(var40, var41, var20, 156.0F, 10.0F, 1.0F, var27 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985) : dev.purxiy.ui.theme.ThemeUniforms.tint(633708021));
         var19.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            l[var39],
            var40 + var20 / 2.0F,
            var41 + 132.0F + 12.0F,
            10.5F,
            var27 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.M && var3 == 0 && !(var1 < this.z) && !(var1 >= this.z + this.R)) {
         float var6 = var2 - this.o;
         float var7 = var1 - this.z;
         if (!(var6 < 51.0F) && !(var6 >= 207.0F)) {
            float var8 = (this.R + 8.0F) / 2.0F;
            int var9 = (int)(var7 / var8);
            if (var9 < 2 && var7 - (float)var9 * var8 < var8 - 8.0F) {
               this.y.a.select(var9);
               dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void e(long var1, dev.purxiy.ui.canvas.UiCanvas var3) {
      TargethudISO88591.Inner_c var17 = null;
      TargethudISO88591.Inner_c var18 = null;
      float var19 = 0.0F;
      float var23 = 0.0F;
      TargethudChooseAPlacement var20 = null;
      List var5 = this.y.settings();
      List var6 = this.J.settings();
      boolean var4 = false;
      int var7 = 0;

      while (true) {
         if (var7 < var5.size()) {
            if (var4) {
               break;
            }

            ((dev.purxiy.core.setting.Setting)var6.get(var7)).load(((dev.purxiy.core.setting.Setting)var5.get(var7)).save());
            var7++;
            if (!var4) {
               continue;
            }
         }

         this.J.a.set("Screen");
         break;
      }

      HudHelper_W var16 = this.P;
      GfxPurxiyHUD var8 = GfxPurxiyHUD.get();
      var16.mc = class_310.method_1551();
      var16.player = null;
      var16.level = null;
      var16.time = var8.time();
      var16.dt = var3.dt;
      var16.partialTick = 1.0F;
      var16.editing = true;
      var16.width = var3.canvas.width();
      var16.height = var3.canvas.height();
      TargethudNameTags var9 = TargethudNameTags.current();
      int var21 = 1634573970 - 11636;
      int var28 = -1634573970 - -11996;
      int var32 = (((((((int)var1))))));
      byte var10 = (byte)(((var9.T.is("Minecraft")) ? 1 : 0));
      int var10000 = ((var9.a.enabled()) ? 1 : 0);
      if (!var4) {
         var10000 = var10000 != 0 ? 2 : 0;
      }

      var21 = var10;
      if (!var4) {
         var21 = var10 != 0 ? 1 : 0;
      }

      TargethudISO88591.Inner_c var12;
      label117: {
         label116: {
            label115: {
               int var11 = var10000 + var21;
               var12 = this.E;
               if (!var4) {
                  if (var11 == this.S) {
                     var17 = var12;
                     if (var4) {
                        break label115;
                     }

                     if (var12.h != null) {
                        var18 = var12;
                        if (var4) {
                           break label117;
                        }

                        if (!var12.h.stale()) {
                           break label116;
                        }
                     }
                  }

                  this.S = var11;
               }

               var17 = var12;
            }

            var17.h = TargethudISO885912.of(
               class_2561.method_43470(a(1634573970 - 11635, 1634573970 - (char)-29066, (int)var1)),
               9.0F,
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               dev.purxiy.gfx.font.FontInterRegular.BOLD,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               var9.a.enabled(),
               (var10 != 0)
            );
         }

         var12.m = null;
         var18 = var12;
      }

      float var13;
      float var14;
      label132: {
         var18.P = var9.M.enabled() ? class_1068.method_62620().comp_1626().comp_3627() : null;
         var12.X = null;
         var13 = dev.purxiy.core.asset.AssetMode.HOVER.dt(var3.dt);
         this.D += var13;
         var14 = this.J.healthShown();
         var19 = this.F;
         var23 = 0.0F;
         label99:
         if (!var4) {
            if (this.F >= 0.0F) {
               var19 = var14;
               var23 = this.F;
               if (var4) {
                  break label99;
               }

               if (var14 < this.F - 0.01F) {
                  this.e = Math.max(this.e, Math.max(this.X.value(), this.F));
                  this.B = this.D + 0.4F;
                  var12.d = 1.0F;
               }
            }

            var20 = this;
            if (var4) {
               break label132;
            }

            var19 = this.F;
            var23 = 0.0F;
         }

         if (var19 < var23) {
            this.X.snap(var14);
            this.e = var14;
         }

         this.F = var14;
         var20 = this;
      }

      float var15 = var20.X.target(var14).update(var13);
      if (!var4) {
         if (this.D > this.B) {
            this.e = Math.max(var15, this.e - var13 * 1.4F);
         }

         var12.d = Math.max(0.0F, var12.d - var13 / 0.5F);
      }

      label88: {
         dev.purxiy.core.setting.ModeSetting var24 = var9.f;
         var28 = 1634573970 - 11641;
         var32 = 1634573970 - 17076;
         String var30 = "Off";
         if (!var4) {
            if (var9.f.is("Off")) {
               var21 = 0;
               break label88;
            }

            var24 = var9.f;
            var28 = 1634573970 - 11637;
            var32 = -1634573970 - -32661;
            var30 = "Bar";
         }

         var21 = ((var24.is(var30)) ? 1 : 0);
         if (!var4) {
            var21 = var21 != 0 ? 1 : 2;
         }
      }

      var12.R = var21;
      var12.G = var15;
      var12.t = this.e;
      var12.z = this.J.absorptionShown();
      var12.D = (var14 + var12.z) * 20.0F;
      float var36;
      var21 = (var36 = var12.z - 0.0F) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1);
      if (!var4) {
         var21 = var21 > 0 ? 1 : 0;
      }

      var12.Z = ((var21) != 0);
      float var37;
      var21 = (var37 = var14 - 0.3F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
      if (!var4) {
         var21 = var21 <= 0 ? 1 : 0;
      }

      var12.e = ((var21) != 0);
      dev.purxiy.features.targethud.TargethudISO88591.measure(var12);
   }

   private void n(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, long var5, float var7) {
      float var9 = this.D;
      var1.pushClip(var2, var3, var4, var7, 8.0F);
      int var10008 = 18767;
      long var10009 = 6893297298708992539L ^ var5;
      var10008 = dev.purxiy.ui.theme.ThemeUniforms.tint(-13425058);
      short var47 = 25657;
      long var10010 = 395066552832802659L ^ var5;
      var1.roundRectGradient(var2, var3, var4, var7, 8.0F, 90.0F, var10008, dev.purxiy.ui.theme.ThemeUniforms.tint(-6259509));
      float var10002 = var2 + var4 * 0.84F;
      float var10003 = var3 + var7 * 0.24F;
      short var10006 = 10465;
      long var10007 = 3669103680704476089L ^ var5;
      var1.glowCircle(var10002, var10003, 7.0F, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-6410), 0.46F));
      boolean var8 = false;
      float var10001 = var2 + var4 * 0.84F;
      var10002 = var3 + var7 * 0.24F;
      short var10004 = 30316;
      long var10005 = 5219793508076367153L ^ var5;
      var1.circle(var10001, var10002, 4.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-463105));
      int var10 = 0;

      while (true) {
         short var14 = 17707;
         long var20 = 1009283920794164842L ^ var5;
         if (var10 < 11) {
            float var11 = var2 + var4 * (0.05F + 0.085F * (float)var10) + (float)(var10 % 3 * 3);
            boolean var10000 = var8;
            var10006 = 18211;
            var10007 = 5493015133864860774L ^ var5;
            float var12 = var3 + var7 * (0.1F + 0.065F * (float)(var10 * 7 % 4));
            float var13 = 0.35F + 0.3F * (float)Math.sin((double)(var9 * 1.7F + (float)var10 * 1.9F));
            if (var5 >= 1L) {
               if (var8) {
                  break;
               }

               var1.circle(var11, var12, 0.7F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, var13 * 0.55F));
               var10000 = var8;
               var10++;
            }

            if (!var10000) {
               continue;
            }
         }

         var10001 = var2 - 20.0F;
         var10002 = var3 + var7 - 32.0F;
         var10003 = var4 * 0.62F;
         short var35 = 26;
         var10007 = 3904784289333140316L ^ var5;
         var1.roundRect(var10001, var10002, var10003, 42.0F, 21.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-11847048));
         if (var5 > 0L) {
            var10001 = var2 + var4 * 0.45F;
            var10002 = var3 + var7 - 27.0F;
            var10003 = var4 * 0.75F;
            var35 = 12461;
            var10007 = 772625677073148906L ^ var5;
            var1.roundRect(var10001, var10002, var10003, 42.0F, 22.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-12635800));
            var10001 = var2 + var4 * 0.62F;
            var10002 = var3 + var7 - 26.0F;
            var10003 = var4 * 0.3F;
            short var31 = 11170;
            long var37 = 5043139109365903614L ^ var5;
            var1.rect(var10001, var10002, var10003, 12.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-13752760));
            var10001 = var2 + var4 * 0.62F;
            var10002 = var3 + var7 - 26.0F;
            var10003 = var4 * 0.3F;
            short var32 = 11199;
            long var38 = 19282681926021357L ^ var5;
            var1.rect(var10001, var10002, var10003, 1.0F, 587202559);
            var10002 = var3 + var7 - 14.0F;
            short var43 = 27112;
            long var45 = 7152681904209965747L ^ var5;
            short var46 = 8613;
            var10009 = 9055791360656669424L ^ var5;
            var1.roundRectGradient(var2, var10002, var4, 14.0F, 0.0F, 90.0F, -12821953, -14535649);
            var10002 = var3 + var7 - 14.0F;
            short var33 = 2407;
            long var39 = 9178334160112570935L ^ var5;
            var1.rect(var2, var10002, var4, 1.0F, 864673931);
            var1.popClip();
         }
         break;
      }
   }

   private static void u(char var0, dev.purxiy.gfx.GfxAlphaDepth var1, int var2, float var3, int var4, float var5) {
      long var6 = (long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      var1.softCircle(var3, var5, 2.0F, 7.0F, a(8080, 8562415609910684463L ^ var6));
      var1.roundRect(var3 - 4.5F, var5 - 0.6F, 3.0F, 1.2F, 0.6F, a(7966, 8541544176700976048L ^ var6));
      var1.roundRect(var3 + 1.5F, var5 - 0.6F, 3.0F, 1.2F, 0.6F, a(24945, 2975951485957772759L ^ var6));
      var1.roundRect(var3 - 0.6F, var5 - 4.5F, 1.2F, 3.0F, 0.6F, a(24945, 2975951485957772759L ^ var6));
      var1.roundRect(var3 - 0.6F, var5 + 1.5F, 1.2F, 3.0F, 0.6F, a(24945, 2975951485957772759L ^ var6));
   }

   private static void Y(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, long var3) {
      float var6 = 7.0F;
      float var7 = 1.5F;
      float var8 = 9.0F * var6 + 8.0F * var7;
      float var9 = var1 - var8 / 2.0F;
      float var10 = var2 - var6;
      float var10002 = var9 - 2.0F;
      float var10003 = var10 - 2.0F;
      float var10004 = var8 + 4.0F;
      float var10005 = var6 + 4.0F;
      short var10007 = 24646;
      long var10008 = 8040190446497251266L ^ var3;
      var0.roundRect(var10002, var10003, var10004, var10005, 3.5F, 1493172224);
      int var11 = 0;
      boolean var5 = false;

      boolean var10000;
      do {
         short var10001 = 26400;
         long var14 = 334825753320339639L ^ var3;
         if (var11 >= 9) {
            break;
         }

         float var12 = var9 + (float)var11 * (var6 + var7);
         int var10006 = var11;
         if (!var5) {
            if (var11 == 0) {
               short var18 = 14576;
               long var20 = 4584095402205800317L ^ var3;
               var10006 = 872415231;
            } else {
               short var19 = 16915;
               long var21 = 8877192975148064159L ^ var3;
               var10006 = 352321535;
            }
         }

         var0.roundRect(var12, var10, var6, var6, 2.0F, var10006);
         var10000 = var5;
         if (var3 >= 1L) {
            if (!var5) {
               if (var11 == 0) {
                  float var13 = var12 - 0.5F;
                  var10002 = var10 - 0.5F;
                  var10003 = var6 + 1.0F;
                  var10004 = var6 + 1.0F;
                  var10007 = 19812;
                  var10008 = 227477071449723620L ^ var3;
                  var0.roundRectOutline(var13, var10002, var10003, var10004, 2.5F, 1.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-858344193));
               }

               var11++;
            }

            var10000 = var5;
         }
      } while (!var10000);
   }

   private static void V(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, long var3, float var5, float var6) {
      short var10000 = 22459;
      float var7 = 6.0F;
      long var10001 = 2265152650257171742L ^ var3;
      float var8 = 7.0F;
      float var9 = 1.2F;
      int var10 = 1090519039;
      float var11 = var1 + var7;
      float var12 = var2 + var7;
      float var13 = var1 + var5 - var7;
      float var14 = var2 + var6 - var7;
      var0.roundRect(var11, var12, var8, var9, var9 / 2.0F, var10);
      var0.roundRect(var11, var12, var9, var8, var9 / 2.0F, var10);
      var0.roundRect(var13 - var8, var12, var8, var9, var9 / 2.0F, var10);
      var0.roundRect(var13 - var9, var12, var9, var8, var9 / 2.0F, var10);
      var0.roundRect(var11, var14 - var9, var8, var9, var9 / 2.0F, var10);
      var0.roundRect(var11, var14 - var8, var9, var8, var9 / 2.0F, var10);
      var0.roundRect(var13 - var8, var14 - var9, var8, var9, var9 / 2.0F, var10);
      var0.roundRect(var13 - var9, var14 - var8, var9, var8, var9 / 2.0F, var10);
   }
   static {
      long var13 = 94443510543419L;
      String[] var11 = new String[11];
      int var9 = 0;
      String var8 = "1Q#{Ü\n\u0003\u008b\tn?\u001a\u001f\u0012t/±Ë\u0003Êø|\u0006\u001cþ\u0095lz\u00061¯<.\u0084\u001f\u009f\u0010mZ·ý\rÊ\u0005Ù4 \t'X\u00ad\nuPèÞ\u008f\u0093\u007f\u008bêiVL\u0092Àº\u0000\u0016Ð³¹j\u0001ØDÆ;Ó\u0005ÞWäµ&\u0003yn²\réé\u0019DË\u0085²h\u0004ØsÓ½\u0006\u0004ð\u0096\u00ad\u001a>";
      int var10 = "1Q#{Ü\n\u0003\u008b\tn?\u001a\u001f\u0012t/±Ë\u0003Êø|\u0006\u001cþ\u0095lz\u00061¯<.\u0084\u001f\u009f\u0010mZ·ý\rÊ\u0005Ù4 \t'X\u00ad\nuPèÞ\u008f\u0093\u007f\u008bêiVL\u0092Àº\u0000\u0016Ð³¹j\u0001ØDÆ;Ó\u0005ÞWäµ&\u0003yn²\réé\u0019DË\u0085²h\u0004ØsÓ½\u0006\u0004ð\u0096\u00ad\u001a>"
         .length();
      char var7 = '\b';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var12 = 0;
               var36 = var23;
               int _vf_len_1 = var10003;
               char[] var47;
               int var10004;
               if (var10003 <= 1) {
                  var47 = var23;
                  var10004 = var12;
               } else {
                  var36 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var47 = var23;
                  var10004 = var12;
               }

               while (true) {
                  var47[var10004] = (char)(var47[var10004] ^ switch (var12 % 7) {
                     case 0 -> 8;
                     case 1 -> 31;
                     case 2 -> 92;
                     case 3 -> 58;
                     case 4 -> 26;
                     case 5 -> 107;
                     default -> 64;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var47 = var36;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var47 = var36;
                     var10004 = var12;
                  }
               }
            }

            String var54 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var54;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     c = new String[11];
                     int var19 = -1474676957;
                     var10001 = 1474687121;
                     int var42 = (int)var13;
                     U = "Stardust";
                     long[] var4 = new long[22];
                     int var1 = 0;
                     String var2 = "üÓÒZÿ4\u001a\u001e\u0083Æ7\u0003@m`´\u00ad\u0088/\u0016Ô\u001doà+sÙA\u0094C§ãq1\u007f\u0091Â ïA\u0017¸uéS5æM¸\u009dh\fvpv9#\u0006\u0001¨W\u0090[ã\u0012[û¿\u008dÛ\u0017?¾Ù~\u0092jg\u0082Gd\u00891Ãf\\²Bcm\u0098\noíÈ X\u0088¢<B~\u0091&\u008aÐu¶(cÁ¾ÊÁ\u0004p/\u001b<}bfvö|w\u0017Y*4T½|7È\u0090ÒCdhä§è\u009c£ \u0016O\u0006\u009e\u008esX\u0007ò\u0091Þ\u009aµÕ";
                     int var3 = "üÓÒZÿ4\u001a\u001e\u0083Æ7\u0003@m`´\u00ad\u0088/\u0016Ô\u001doà+sÙA\u0094C§ãq1\u007f\u0091Â ïA\u0017¸uéS5æM¸\u009dh\fvpv9#\u0006\u0001¨W\u0090[ã\u0012[û¿\u008dÛ\u0017?¾Ù~\u0092jg\u0082Gd\u00891Ãf\\²Bcm\u0098\noíÈ X\u0088¢<B~\u0091&\u008aÐu¶(cÁ¾ÊÁ\u0004p/\u001b<}bfvö|w\u0017Y*4T½|7È\u0090ÒCdhä§è\u009c£ \u0016O\u0006\u009e\u008esX\u0007ò\u0091Þ\u009aµÕ"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var31 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var20 = var4;
                        var31 = var1++;
                        long var43 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var55 = -1;

                        while (true) {
                           long var60 = var43 ^ var13;
                           switch (var55) {
                              case 0:
                                 var20[var31] = var60;
                                 if (var0 >= var3) {
                                    d = var4;
                                    f = new Integer[22];
                                    String[] var21 = new String[2];
                                    int var57 = -1474668570 + -8388;
                                    int var61 = -1474668570 + -17047;
                                    int var63 = (int)var13;
                                    var21[0] = "Screen";
                                    int var58 = -1474668570 + -8377;
                                    int var62 = -1474668570 + -6055;
                                    var63 = (int)var13;
                                    var21[1] = "Beside target";
                                    l = var21;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var20[var31] = var60;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u008dÉÚ}£\u0098Ê\u0090Kè\u00adÁÍ2\u0010!";
                                 var3 = "\u008dÉÚ}£\u0098Ê\u0090Kè\u00adÁÍ2\u0010!".length();
                                 var0 = 0;
                           }

                           int var33 = var0;
                           var0 += 8;
                           var5 = var2.substring(var33, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var20 = var4;
                           var31 = var1++;
                           var43 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var54;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "øV\u001a\u009bû\u0016ç\b\u0012æÔÅIØâ%\u0091·RgÄB³OÍ\u001aÝ";
                  var10 = "øV\u001a\u009bû\u0016ç\b\u0012æÔÅIØâ%\u0091·RgÄB³OÍ\u001aÝ".length();
                  var7 = '\b';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -31983) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 113;
            case 1 -> 59;
            case 2 -> 202;
            case 3 -> 145;
            case 4 -> 222;
            case 5 -> 100;
            case 6 -> 54;
            case 7 -> 243;
            case 8 -> 207;
            case 9 -> 255;
            case 10 -> 14;
            case 11 -> 210;
            case 12 -> 21;
            case 13 -> 20;
            case 14 -> 208;
            case 15 -> 190;
            case 16 -> 211;
            case 17 -> 119;
            case 18 -> 123;
            case 19 -> 234;
            case 20 -> 125;
            case 21 -> 251;
            case 22 -> 204;
            case 23 -> 112;
            case 24 -> 248;
            case 25 -> 90;
            case 26 -> 24;
            case 27 -> 236;
            case 28 -> 184;
            case 29 -> 105;
            case 30 -> 173;
            case 31 -> 48;
            case 32 -> 99;
            case 33 -> 91;
            case 34 -> 223;
            case 35 -> 247;
            case 36 -> 232;
            case 37 -> 49;
            case 38 -> 74;
            case 39 -> 132;
            case 40 -> 229;
            case 41 -> 67;
            case 42 -> 231;
            case 43 -> 124;
            case 44 -> 192;
            case 45 -> 174;
            case 46 -> 188;
            case 47 -> 43;
            case 48 -> 57;
            case 49 -> 183;
            case 50 -> 29;
            case 51 -> 4;
            case 52 -> 32;
            case 53 -> 241;
            case 54 -> 193;
            case 55 -> 65;
            case 56 -> 250;
            case 57 -> 168;
            case 58 -> 15;
            case 59 -> 185;
            case 60 -> 212;
            case 61 -> 78;
            case 62 -> 85;
            case 63 -> 27;
            case 64 -> 209;
            case 65 -> 64;
            case 66 -> 155;
            case 67 -> 137;
            case 68 -> 135;
            case 69 -> 147;
            case 70 -> 9;
            case 71 -> 31;
            case 72 -> 239;
            case 73 -> 238;
            case 74 -> 139;
            case 75 -> 41;
            case 76 -> 71;
            case 77 -> 47;
            case 78 -> 161;
            case 79 -> 186;
            case 80 -> 138;
            case 81 -> 198;
            case 82 -> 170;
            case 83 -> 70;
            case 84 -> 235;
            case 85 -> 72;
            case 86 -> 58;
            case 87 -> 181;
            case 88 -> 6;
            case 89 -> 39;
            case 90 -> 159;
            case 91 -> 22;
            case 92 -> 88;
            case 93 -> 38;
            case 94 -> 154;
            case 95 -> 30;
            case 96 -> 108;
            case 97 -> 221;
            case 98 -> 110;
            case 99 -> 10;
            case 100 -> 142;
            case 101 -> 111;
            case 102 -> 25;
            case 103 -> 69;
            case 104 -> 242;
            case 105 -> 195;
            case 106 -> 75;
            case 107 -> 179;
            case 108 -> 128;
            case 109 -> 12;
            case 110 -> 17;
            case 111 -> 40;
            case 112 -> 127;
            case 113 -> 146;
            case 114 -> 244;
            case 115 -> 1;
            case 116 -> 114;
            case 117 -> 164;
            case 118 -> 196;
            case 119 -> 213;
            case 120 -> 28;
            case 121 -> 233;
            case 122 -> 122;
            case 123 -> 50;
            case 124 -> 249;
            case 125 -> 104;
            case 126 -> 56;
            case 127 -> 68;
            case 128 -> 217;
            case 129 -> 23;
            case 130 -> 55;
            case 131 -> 199;
            case 132 -> 162;
            case 133 -> 44;
            case 134 -> 95;
            case 135 -> 225;
            case 136 -> 53;
            case 137 -> 228;
            case 138 -> 79;
            case 139 -> 121;
            case 140 -> 82;
            case 141 -> 252;
            case 142 -> 86;
            case 143 -> 62;
            case 144 -> 131;
            case 145 -> 0;
            case 146 -> 103;
            case 147 -> 60;
            case 148 -> 36;
            case 149 -> 226;
            case 150 -> 80;
            case 151 -> 83;
            case 152 -> 94;
            case 153 -> 19;
            case 154 -> 34;
            case 155 -> 216;
            case 156 -> 16;
            case 157 -> 156;
            case 158 -> 11;
            case 159 -> 26;
            case 160 -> 89;
            case 161 -> 177;
            case 162 -> 194;
            case 163 -> 203;
            case 164 -> 158;
            case 165 -> 73;
            case 166 -> 189;
            case 167 -> 214;
            case 168 -> 152;
            case 169 -> 117;
            case 170 -> 167;
            case 171 -> 191;
            case 172 -> 120;
            case 173 -> 220;
            case 174 -> 37;
            case 175 -> 87;
            case 176 -> 219;
            case 177 -> 240;
            case 178 -> 151;
            case 179 -> 175;
            case 180 -> 118;
            case 181 -> 148;
            case 182 -> 52;
            case 183 -> 98;
            case 184 -> 76;
            case 185 -> 143;
            case 186 -> 13;
            case 187 -> 84;
            case 188 -> 178;
            case 189 -> 106;
            case 190 -> 157;
            case 191 -> 63;
            case 192 -> 116;
            case 193 -> 18;
            case 194 -> 141;
            case 195 -> 61;
            case 196 -> 102;
            case 197 -> 176;
            case 198 -> 77;
            case 199 -> 206;
            case 200 -> 144;
            case 201 -> 107;
            case 202 -> 163;
            case 203 -> 45;
            case 204 -> 200;
            case 205 -> 130;
            case 206 -> 230;
            case 207 -> 46;
            case 208 -> 33;
            case 209 -> 218;
            case 210 -> 140;
            case 211 -> 224;
            case 212 -> 81;
            case 213 -> 166;
            case 214 -> 115;
            case 215 -> 180;
            case 216 -> 182;
            case 217 -> 237;
            case 218 -> 253;
            case 219 -> 2;
            case 220 -> 133;
            case 221 -> 254;
            case 222 -> 201;
            case 223 -> 205;
            case 224 -> 129;
            case 225 -> 97;
            case 226 -> 3;
            case 227 -> 8;
            case 228 -> 66;
            case 229 -> 96;
            case 230 -> 42;
            case 231 -> 246;
            case 232 -> 160;
            case 233 -> 136;
            case 234 -> 215;
            case 235 -> 153;
            case 236 -> 169;
            case 237 -> 187;
            case 238 -> 149;
            case 239 -> 35;
            case 240 -> 7;
            case 241 -> 171;
            case 242 -> 109;
            case 243 -> 197;
            case 244 -> 172;
            case 245 -> 227;
            case 246 -> 5;
            case 247 -> 134;
            case 248 -> 93;
            case 249 -> 126;
            case 250 -> 92;
            case 251 -> 101;
            case 252 -> 245;
            case 253 -> 150;
            case 254 -> 165;
            default -> 51;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15263;
      if (f[var3] == null) {
         f[var3] = (int)(d[var3] ^ var1);
      }

      return f[var3];
   }
}
