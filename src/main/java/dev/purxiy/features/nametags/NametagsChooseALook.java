package dev.purxiy.features.nametags;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y6;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import java.util.Objects;
import net.minecraft.class_1044;
import net.minecraft.class_1068;
import net.minecraft.class_12137;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class NametagsChooseALook {
   public static final float O = 222.0F;
   private static final float P = 51.0F;
   private static final float j = 132.0F;
   private static final float w = 156.0F;
   private static final float Y = 2.0F;
   private static final float e = 1.2F;
   private static final String[] u;
   private static final TagPainter.Look[] E;
   private static final float N = 4.6F;
   private final NameTagsModule B;
   private final Object[] p = new Object[]{new Object(), new Object(), new Object()};
   private final TagPainter.q k = new TagPainter.q();
   private final TagPainter.o S = new TagPainter.o();
   private class_2561 V = class_2561.method_43473();
   private int v = -1;
   private float q;
   private float H;
   private float g;
   private float i;
   private boolean l;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   public NametagsChooseALook(NameTagsModule var1) {
      this.B = var1;
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 124604543432033L;
      long var8 = var6 ^ 20160689635265L;
      long var10 = var6 ^ 104595094673116L;
      long var12 = var6 ^ 27183020534025L;
      this.q = var2;
      this.H = var3;
      this.g = var4;
      this.l = var5;
      this.i = this.i + dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt);
      dev.purxiy.gfx.GfxAlphaDepth var14 = var1.canvas;
      var14.text(FontInterRegular.MEDIUM, "Choose a look", var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var14.text(FontInterRegular.REGULAR, "Live, with your own name and face", var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      this.K(var10);
      float var15 = (var4 - 16.0F) / 3.0F;

      for (int var16 = 0; var16 < 3; var16++) {
         float var17 = var2 + (float)var16 * (var15 + 8.0F);
         float var18 = var3 + 51.0F;
         boolean var19 = this.B.G.is(u[var16]);
         boolean var20 = var5 && var1.hover(this.p[var16], var17, var18, var15, 156.0F, UiCanvas.e.HAND);
         var14.roundRect(
            var17,
            var18,
            var15,
            156.0F,
            10.0F,
            var19 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-13623231) : (var20 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-14542287) : dev.purxiy.ui.theme.ThemeUniforms.tint(-15725540))
         );
         this.v(var14, var17 + 3.0F, var18 + 3.0F, var15 - 6.0F, 129.0F, var16, var12);
      }

      var14.captureBackdrop();
      class_2960 var27 = Q(var8);

      for (int var28 = 0; var28 < 3; var28++) {
         float var29 = var2 + (float)var28 * (var15 + 8.0F);
         float var30 = var3 + 51.0F;
         boolean var31 = this.B.G.is(u[var28]);
         float var21 = var29 + var15 / 2.0F;
         float var22 = var30 + 132.0F - 16.0F;
         float var23 = var21 - 22.0F;
         var14.pushClip(var29 + 3.0F, var30 + 3.0F, var15 - 6.0F, 129.0F, 8.0F);
         figure(var14, var27, var23, var22);
         var14.icon("sword", var21 + 40.0F, var22 - 4.0F, 13.0F, -4199950);
         var14.push();
         var14.translate(var21 + 40.0F, var22 - 16.0F);
         TagPainter.draw(var14, this.S, E[var28], this.B.C.floatValue(), this.i);
         var14.pop();
         float var24 = Math.min(1.2F, (var15 - 16.0F) / this.k.width());
         float var25 = this.k.width() * var24 / 2.0F;
         float var26 = Math.max(var29 + 8.0F + var25, Math.min(var29 + var15 - 8.0F - var25, var23));
         var14.push();
         var14.translate(var26, var22 - 64.0F - 6.0F);
         var14.scale(var24);
         TagPainter.draw(var14, this.k, E[var28], this.B.C.floatValue());
         var14.pop();
         var14.popClip();
         var14.roundRectOutline(var29, var30, var15, 156.0F, 10.0F, 1.0F, var31 ? dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985) : dev.purxiy.ui.theme.ThemeUniforms.tint(633708021));
         var14.text(
            FontInterRegular.MEDIUM, u[var28], var21, var30 + 132.0F + 12.0F, 10.5F, var31 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.l && var3 == 0 && !(var1 < this.q) && !(var1 >= this.q + this.g)) {
         float var6 = var2 - this.H;
         float var7 = var1 - this.q;
         if (!(var6 < 51.0F) && !(var6 >= 207.0F)) {
            float var8 = (this.g + 8.0F) / 3.0F;
            int var9 = (int)(var7 / var8);
            if (var9 < 3 && var7 - (float)var9 * var8 < var8 - 8.0F) {
               this.B.G.select(var9);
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

   private void K(long var1) {
      NametagsChooseALook var21 = null;
      NametagsChooseALook var22 = null;
      float var25 = 0.0F;
      float var36 = 0.0F;
      TagPainter.q var26 = null;
      float var38 = 0.0F;
      long var3;
      boolean var5;
      NameTagsModule var6;
      Object var17;
      label154: {
         var3 = var1 ^ 85173358618909L;
         var6 = this.B;
         class_310 var7 = class_310.method_1551();
         var5 = false;
         class_746 var8 = var7.field_1724;
         var17 = var8;
         if (!var5) {
            if (var8 == null) {
               var17 = class_2561.method_43470(var7.method_1548().method_1676());
               break label154;
            }

            var17 = var8;
         }

         var17 = ((class_746)var17).method_5476();
      }

      class_2561 var9 = MixinListener_Y6.own((class_2561)var17);
      byte var10 = ((var6.f.is("Minecraft")) ? (byte)1 : (byte)0);
      int var18 = dev.purxiy.loader.fabric.bridge.MixinListener_F.generation();
      int var27 = 23973;
      long var39 = 8159215126260044200L ^ var1;
      var27 = 31;
      if (!var5) {
         int var19 = var18 * 31;
         short var29 = 14211;
         long var40 = 2466812373119384476L ^ var1;
         var18 = var19 * 31;
         var27 = var6.Q.enabled() ? a(14211, 2466812373119384476L ^ var1) : 0;
      }

      int var20 = var18 + var27;
      var27 = var10;
      if (!var5) {
         var27 = var10 != 0 ? 1 : 0;
      }

      label145: {
         label144: {
            int var11 = var20 + var27;
            if (!var5) {
               label141: {
                  if (var11 == this.v && Objects.equals(var9, this.V)) {
                     var21 = this;
                     if (var5) {
                        break label141;
                     }

                     if (this.k.g != null) {
                        var22 = this;
                        if (var5) {
                           break label145;
                        }

                        if (!this.k.g.stale()) {
                           break label144;
                        }
                     }
                  }

                  this.v = ((var11));
                  this.V = var9;
                  this.k.g = dev.purxiy.features.nametags.NametagsISO885912.of(var9, 9.0F, FontInterRegular.SEMIBOLD, FontInterRegular.BOLD, dev.purxiy.ui.theme.ThemePalette.TEXT, var6.Q.enabled(), (var10 != 0));
                  var21 = this;
               }

               var27 = ((821677830 + (char)-19011));
               var21.k.m = dev.purxiy.features.nametags.NametagsISO885912.of(
                  class_2561.method_43470(I18n.tr("Level 42")), 7.0F, FontInterRegular.MEDIUM, FontInterRegular.SEMIBOLD, dev.purxiy.ui.theme.ThemePalette.TEXT_2, false, (var10 != 0)
               );
            }

            TagPainter.o.c var12 = new TagPainter.o.c();
            var27 = ((821677830 + (char)-19012));
            var12.r = dev.purxiy.features.nametags.NametagsISO885912.of(
               class_2561.method_43471("item.minecraft.diamond_sword"), 8.0F, FontInterRegular.MEDIUM, FontInterRegular.SEMIBOLD, dev.purxiy.ui.theme.ThemePalette.TEXT, true, (var10 != 0)
            );
            short var33 = 8370;
            long var43 = 3108968175672994976L ^ var1;
            var12.X = -8394766;
            var12.t = true;
            this.S.O.clear();
            this.S.O.add(var12);
         }

         var22 = this;
      }

      TagPainter.q var16;
      label127: {
         label126: {
            var16 = var22.k;
            var16.r = var6.d.enabled() ? Q(var3) : null;
            if (!var5) {
               if (var6.s.enabled()) {
                  break label126;
               }

               var16.m = null;
            }

            if (!var5) {
               break label127;
            }
         }

         if (var16.m == null) {
            this.v = -1;
         }
      }

      float var13;
      label157: {
         var13 = this.i % 4.6F;
         float var24 = var13;
         if (!var5) {
            if (var13 < 1.2F) {
               var25 = 0.9F;
               break label157;
            }

            var24 = var13;
         }

         if (!var5) {
            if (var24 < 3.0F) {
               var25 = 0.55F;
               break label157;
            }

            var24 = 0.55F;
         }

         var25 = var24 + 0.35F * dev.purxiy.features.nametags.NametagsHelper_W.clamp01((var13 - 3.0F) / 1.2F);
      }

      float var14;
      float var15;
      label107: {
         var14 = var25;
         var15 = var13 - 1.2F;
         dev.purxiy.core.setting.ModeSetting var34 = var6.w;
         String var45 = "Off";
         if (!var5) {
            if (var6.w.is("Off")) {
               var27 = 0;
               break label107;
            }

            var34 = var6.w;
            var45 = "Bar";
         }

         var27 = ((var34.is(var45)) ? 1 : 0);
         if (!var5) {
            var27 = var27 != 0 ? 1 : 2;
         }
      }

      label101: {
         label158: {
            var16.R = var27;
            var16.u = var14;
            var36 = var15;
            if (!var5) {
               if (!(var15 >= 0.0F)) {
                  break label158;
               }

               var36 = var15;
            }

            if (var5) {
               break label101;
            }

            if (var36 < 1.2F) {
               var36 = 0.9F - 0.35F * dev.purxiy.features.nametags.NametagsHelper_W.clamp01((var15 - 0.4F) / 0.6F);
               break label101;
            }
         }

         var36 = var14;
      }

      label90: {
         label89: {
            var16.P = var36;
            var16.W = 0.0F;
            var16.z = var14 * 20.0F;
            var26 = var16;
            var27 = 0;
            if (!var5) {
               var16.U = false;
               var16.o = false;
               var26 = var16;
               if (!(var15 >= 0.0F)) {
                  break label89;
               }

               var38 = var15;
               if (var5) {
                  break label90;
               }

               float var52;
               var27 = (var52 = var15 - 0.5F) == 0.0F ? 0 : (var52 < 0.0F ? -1 : 1);
            }

            if (var27 < 0) {
               var38 = 1.0F - var15 / 0.5F;
               break label90;
            }
         }

         var38 = 0.0F;
      }

      var26.s = var38;
      TagPainter.measure(var16);
      TagPainter.measure(this.S);
   }

   private void v(dev.purxiy.gfx.GfxAlphaDepth var1, float var2, float var3, float var4, float var5, int var6, long var7) {
      int[] var10000 = new int[3];
      short var10003 = 28686;
      long var10004 = 1980553616720724929L ^ var7;
      var10000[0] = dev.purxiy.ui.theme.ThemeUniforms.tint(-12965274);
      var10003 = 11931;
      var10004 = 8780866235919785309L ^ var7;
      var10000[1] = dev.purxiy.ui.theme.ThemeUniforms.tint(-14016174);
      var10003 = 23466;
      var10004 = 3705348601832810607L ^ var7;
      var10000[2] = dev.purxiy.ui.theme.ThemeUniforms.tint(-15067849);
      int[] var10 = var10000;
      var10000 = new int[3];
      var10003 = 31645;
      var10004 = 4016944693171980368L ^ var7;
      var10000[0] = dev.purxiy.ui.theme.ThemeUniforms.tint(-4879658);
      var10003 = 4208;
      var10004 = 4317117602408850356L ^ var7;
      var10000[1] = dev.purxiy.ui.theme.ThemeUniforms.tint(-7574332);
      var10003 = 2940;
      var10004 = 7673555309860550847L ^ var7;
      var10000[2] = dev.purxiy.ui.theme.ThemeUniforms.tint(-10794346);
      int[] var11 = var10000;
      var1.pushClip(var2, var3, var4, var5, 8.0F);
      var1.roundRectGradient(var2, var3, var4, var5, 8.0F, 90.0F, var10[var6], var11[var6]);
      float var10001 = var2 + var4 * 0.78F;
      float var10002 = var3 + var5 * 0.28F;
      short var10005 = 24406;
      long var10006 = 5313619117680635034L ^ var7;
      var1.glowCircle(var10001, var10002, 7.0F, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-6410), 0.5F - (float)var6 * 0.08F));
      var10002 = var2 + var4 * 0.78F;
      float var32 = var3 + var5 * 0.28F;
      var10005 = 26180;
      var10006 = 1135744566243136911L ^ var7;
      var1.circle(var10002, var32, 4.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-463105));
      int var12 = 0;
      boolean var9 = false;

      while (true) {
         short var18 = 1990;
         long var22 = 8537464117601465352L ^ var7;
         if (var12 < 9) {
            float var13 = var2 + var4 * (0.08F + 0.103F * (float)var12) + (float)(var12 % 3 * 3);
            boolean var17 = var9;
            short var43 = 20602;
            long var10007 = 3287444511104443323L ^ var7;
            float var14 = var3 + var5 * (0.12F + 0.07F * (float)(var12 * 7 % 4));
            float var15 = 0.35F + 0.3F * (float)Math.sin((double)(this.i * 1.7F + (float)var12 * 1.9F));
            if (var7 >= 1L) {
               if (var9) {
                  break;
               }

               var1.circle(var13, var14, 0.7F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, var15 * (0.4F + 0.3F * (float)var6)));
               var17 = var9;
               var12++;
            }

            if (!var17) {
               continue;
            }
         }

         var10001 = var2 - 20.0F;
         var10002 = var3 + var5 - 30.0F;
         float var33 = var4 * 0.6F;
         short var44 = 11223;
         long var47 = 3126069906030483486L ^ var7;
         var1.roundRect(var10001, var10002, var33, 40.0F, 20.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-11847048));
         if (var7 >= 0L) {
            var10001 = var2 + var4 * 0.42F;
            var10002 = var3 + var5 - 26.0F;
            float var34 = var4 * 0.75F;
            short var45 = 28570;
            var47 = 4421807994977819730L ^ var7;
            var1.roundRect(var10001, var10002, var34, 40.0F, 22.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-12635800));
            var10002 = var3 + var5 - 16.0F;
            short var49 = 27513;
            long var10008 = 2377250945445370019L ^ var7;
            short var50 = 10117;
            long var10009 = 2889974232455369797L ^ var7;
            var1.roundRectGradient(var2, var10002, var4, 16.0F, 0.0F, 90.0F, -12821953, -14535649);
            var10002 = var3 + var5 - 16.0F;
            var10005 = 25910;
            var10006 = 5554054217412286187L ^ var7;
            var1.rect(var2, var10002, var4, 1.0F, 864673931);
            var1.popClip();
         }
         break;
      }
   }

   static void figure(dev.purxiy.gfx.GfxAlphaDepth var0, class_2960 var1, float var2, float var3) {
      long var4 = 55852490536527L;
      long var6 = var4 ^ 79986892895286L;
      float var8 = 2.0F;

      GpuTextureView var9;
      try {
         class_1044 var10 = class_310.method_1551().method_1531().method_4619(var1);
         var9 = var10.method_71659();
      } catch (IllegalStateException var14) {
         return;
      }

      boolean var15 = var9.getHeight(0) * 2 == var9.getWidth(0);
      class_12137 var11 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      float var12 = var2 - 8.0F * var8;
      float var13 = var3 - 32.0F * var8;
      var0.shadow(var2 - 7.0F * var8, var3 - 1.0F, 14.0F * var8, 3.0F, 1.5F, 4.0F, 1711276032);
      x(var6, var0, var9, var11, var15, var12 + 4.0F * var8, var13 + 20.0F * var8, 4, 12, 4, 20, 4, 36, var8);
      x(var6, var0, var9, var11, var15, var12 + 8.0F * var8, var13 + 20.0F * var8, 4, 12, 20, 52, 4, 52, var8);
      x(var6, var0, var9, var11, var15, var12 + 4.0F * var8, var13 + 8.0F * var8, 8, 12, 20, 20, 20, 36, var8);
      x(var6, var0, var9, var11, var15, var12, var13 + 8.0F * var8, 4, 12, 44, 20, 44, 36, var8);
      x(var6, var0, var9, var11, var15, var12 + 12.0F * var8, var13 + 8.0F * var8, 4, 12, 36, 52, 52, 52, var8);
      x(var6, var0, var9, var11, var15, var12 + 4.0F * var8, var13, 8, 8, 8, 8, 40, 8, var8);
   }

   private static void x(
      long var0,
      dev.purxiy.gfx.GfxAlphaDepth var2,
      GpuTextureView var3,
      class_12137 var4,
      boolean var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      float var14
   ) {
      dev.purxiy.gfx.GfxAlphaDepth var21 = null;
      GpuTextureView var26 = null;
      float var16;
      short var22;
      int var10000;
      label88: {
         class_12137 var29;
         boolean var10003;
         float var10004;
         float var10005;
         float var10006;
         float var10007;
         float var10008;
         float var10009;
         float var10010;
         label79: {
            label71: {
               label80: {
                  boolean var15 = false;
                  var16 = var5 ? 32.0F : 64.0F;
                  var10000 = 0;
                  if (var0 > 0L) {
                     if (false) {
                        break label80;
                     }

                     var10000 = ((var5) ? 1 : 0);
                  }

                  label81: {
                     if (var0 >= 0L) {
                        if (var10000 == 0) {
                           break label81;
                        }

                        var10000 = var11;
                     }

                     byte var10001 = 0;
                     if (var0 >= 1L) {
                        if (false) {
                           break label71;
                        }

                        var22 = 8291;
                        if (var0 <= 0L) {
                           break label88;
                        }

                        long var10002 = 1783848200978894251L ^ var0;
                        var10001 = 32;
                     }

                     if (var10000 >= var10001) {
                        var10000 = var10;
                        var22 = 0;
                        break label88;
                     }
                  }

                  var21 = var2;
                  var26 = var3;
                  var29 = var4;
                  var10003 = false;
                  var10004 = var6;
                  var10005 = var7;
                  var10006 = (float)var8 * var14;
                  var10007 = (float)var9 * var14;
                  var10008 = (float)var10 / 64.0F;
                  var10009 = (float)var11;
                  var10010 = var16;
                  if (var0 <= 0L) {
                     break label79;
                  }

                  var2.image(
                     var3,
                     var4,
                     false,
                     var6,
                     var7,
                     var10006,
                     var10007,
                     var10008,
                     var10009 / var16,
                     (float)(var10 + var8) / 64.0F,
                     (float)(var11 + var9) / var16,
                     0.0F,
                     -1
                  );
               }

               var10000 = ((var5) ? 1 : 0);
            }

            if (var10000 != 0) {
               var22 = 24593;
               long var30 = 7308413938512973275L ^ var0;
               if (var13 >= 32) {
                  return;
               }
            }

            var21 = var2;
            var26 = var3;
            var29 = var4;
            var10003 = false;
            var10004 = var6;
            var10005 = var7;
            var10006 = (float)var8 * var14;
            var10007 = (float)var9 * var14;
            var10008 = (float)var12 / 64.0F;
            var10009 = (float)var13 / var16;
            var10010 = (float)(var12 + var8) / 64.0F;
         }

         var21.image(var26, var29, var10003, var10004, var10005, var10006, var10007, var10008, var10009, var10010, (float)(var13 + var9) / var16, 0.0F, -1);
         return;
      }

      label41: {
         if (var0 > 1L) {
            if (var22 != 0) {
               break label41;
            }

            var22 = 14350;
            long var28 = 5274333498582439389L ^ var0;
            var22 = 20;
         }

         if (var10000 == var22) {
            var10000 = 4;
         } else {
            short var19 = 3903;
            long var24 = 8730350412750201585L ^ var0;
            var10000 = 44;
         }
      }

      var10 = var10000;
      short var20 = 11319;
      long var25 = 4421506155083268600L ^ var0;
      byte var18 = 20;
      var2.image(
         var3,
         var4,
         false,
         var6,
         var7,
         (float)var8 * var14,
         (float)var9 * var14,
         (float)(var10 + var8) / 64.0F,
         (float)var18 / var16,
         (float)var10 / 64.0F,
         (float)(var18 + var9) / var16,
         0.0F,
         -1
      );
   }

   private static class_2960 Q(long var0) {
      class_310 var3 = class_310.method_1551();
      boolean var2 = false;
      class_310 var10000 = var3;
      if (!var2) {
         if (var0 < 1L) {
            return var3.field_1724.method_52814().comp_1626().comp_3627();
         }

         if (var3.field_1724 != null) {
            return var3.field_1724.method_52814().comp_1626().comp_3627();
         }

         var10000 = var3;
      }

      return class_1068.method_4648(var10000.method_1548().method_44717()).comp_1626().comp_3627();
   }
   static {
      long var13 = 137991456122388L;
      String[] var11 = new String[12];
      int var9 = 0;
      String var8 = "Q§2i\u009d\b¿º\u001cJ1Ã\u0080\u0090qI-uÎ$¸\u0012÷k\u001dD\u001b®\u008d¢úÕoH\u0090.-\u0005i\u0006Hc8\r_\u0096\u0004é~\u0016+Ç\u001crùÏ\u001a\t43§v;¹ÐÀ^\u0007yQ\u000e6\u0000/u\u0003ã\u0091¯\u0005(¾Ì`½!¾UÏºbrK®ùRÔY\u001dÑþ¼'õ\u0007Ëô\u0091-±t\u0091\bÂ/«\u000b\u008dF\u0005¾\u0006)\u001a¯";
      int var10 = "Q§2i\u009d\b¿º\u001cJ1Ã\u0080\u0090qI-uÎ$¸\u0012÷k\u001dD\u001b®\u008d¢úÕoH\u0090.-\u0005i\u0006Hc8\r_\u0096\u0004é~\u0016+Ç\u001crùÏ\u001a\t43§v;¹ÐÀ^\u0007yQ\u000e6\u0000/u\u0003ã\u0091¯\u0005(¾Ì`½!¾UÏºbrK®ùRÔY\u001dÑþ¼'õ\u0007Ëô\u0091-±t\u0091\bÂ/«\u000b\u008dF\u0005¾\u0006)\u001a¯"
         .length();
      char var7 = '\b';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var12 = 0;
               var34 = var22;
               int _vf_len_1 = var10003;
               char[] var44;
               int var10004;
               if (var10003 <= 1) {
                  var44 = var22;
                  var10004 = var12;
               } else {
                  var34 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var44 = var22;
                  var10004 = var12;
               }

               while (true) {
                  var44[var10004] = (char)(var44[var10004] ^ switch (var12 % 7) {
                     case 0 -> 77;
                     case 1 -> 123;
                     case 2 -> 2;
                     case 3 -> 94;
                     case 4 -> 79;
                     case 5 -> 7;
                     default -> 48;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var44 = var34;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var44 = var34;
                     var10004 = var12;
                  }
               }
            }

            String var51 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var51;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[12];
                     long[] var4 = new long[23];
                     int var1 = 0;
                     String var2 = "}\\\u009f\u0005õ\u0005\u0001\f\u0085\u000eH\u0082\b\u0012>*4Ìþ=ÄÊ\u0018\u001av\u008a\u0084_\u0002à×F\u001e\u0002üùÈ\u0006SÛ*q- Ä:\u000e}~Õá\u0084ù øú\u0003ÂzGÚ\u0096°\u0010\u0080²\u0012Å\u007fªÈUÆ¨\u0019\u008e¿Ç±¤bD¤\u008c\u0017MYÀò.\u0001ã8×\u009a&:ã\u0093L\u001cÇÎûN¹ÈS\u001bo\u0006sþ©\u0016Üz[G$D»p\u009c\u008eÛu\f\u008eL\u0002o\u008a é\u0096=g@éVz¸à\u0005\u0083h_>¥©æ¬\u0082\u0007ç\u001dúÔ\u001e\u0092:\u0012¼\u0002\u009d\u0086°";
                     int var3 = "}\\\u009f\u0005õ\u0005\u0001\f\u0085\u000eH\u0082\b\u0012>*4Ìþ=ÄÊ\u0018\u001av\u008a\u0084_\u0002à×F\u001e\u0002üùÈ\u0006SÛ*q- Ä:\u000e}~Õá\u0084ù øú\u0003ÂzGÚ\u0096°\u0010\u0080²\u0012Å\u007fªÈUÆ¨\u0019\u008e¿Ç±¤bD¤\u008c\u0017MYÀò.\u0001ã8×\u009a&:ã\u0093L\u001cÇÎûN¹ÈS\u001bo\u0006sþ©\u0016Üz[G$D»p\u009c\u008eÛu\f\u008eL\u0002o\u008a é\u0096=g@éVz¸à\u0005\u0083h_>¥©æ¬\u0082\u0007ç\u001dúÔ\u001e\u0092:\u0012¼\u0002\u009d\u0086°"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var29 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var29, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var29 = var1++;
                        long var40 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var58 = var40 ^ var13;
                           switch (var52) {
                              case 0:
                                 var19[var29] = var58;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[23];
                                    String[] var20 = new String[3];
                                    int var54 = -1548198840 - -((char)-23264);
                                    int var59 = 1548198840 - (char)-20282;
                                    int var62 = (int)var13;
                                    var20[0] = "Glass";
                                    int var55 = -1548198840 - -((char)-23269);
                                    int var60 = 1548198840 - (char)-6597;
                                    var62 = (int)var13;
                                    var20[1] = "Solid";
                                    int var56 = -1548198840 - -((char)-23257);
                                    int var61 = -1548198840 - -((char)-16545);
                                    var62 = (int)var13;
                                    var20[2] = "Minimal";
                                    u = var20;
                                    E = new TagPainter.Look[]{TagPainter.Look.c, TagPainter.Look.e, TagPainter.Look.h};
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var58;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "û\u00ad7®ïÅ¥\u0081äT!\u008d\u000fê\f\u001c";
                                 var3 = "û\u00ad7®ïÅ¥\u0081äT!\u008d\u000fê\f\u001c".length();
                                 var0 = 0;
                           }

                           int var31 = var0;
                           var0 += 8;
                           var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var29 = var1++;
                           var40 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var51;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "Ë<\u0012\u0005v\u008b\u0017«\u000b";
                  var10 = "Ë<\u0012\u0005v\u008b\u0017«\u000b".length();
                  var7 = 3;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 26494) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 56;
            case 1 -> 177;
            case 2 -> 28;
            case 3 -> 66;
            case 4 -> 82;
            case 5 -> 205;
            case 6 -> 21;
            case 7 -> 52;
            case 8 -> 198;
            case 9 -> 206;
            case 10 -> 97;
            case 11 -> 1;
            case 12 -> 172;
            case 13 -> 124;
            case 14 -> 39;
            case 15 -> 237;
            case 16 -> 43;
            case 17 -> 254;
            case 18 -> 44;
            case 19 -> 27;
            case 20 -> 204;
            case 21 -> 100;
            case 22 -> 246;
            case 23 -> 38;
            case 24 -> 103;
            case 25 -> 4;
            case 26 -> 222;
            case 27 -> 9;
            case 28 -> 129;
            case 29 -> 251;
            case 30 -> 188;
            case 31 -> 49;
            case 32 -> 50;
            case 33 -> 17;
            case 34 -> 184;
            case 35 -> 0;
            case 36 -> 131;
            case 37 -> 161;
            case 38 -> 233;
            case 39 -> 34;
            case 40 -> 155;
            case 41 -> 73;
            case 42 -> 144;
            case 43 -> 193;
            case 44 -> 150;
            case 45 -> 71;
            case 46 -> 130;
            case 47 -> 46;
            case 48 -> 176;
            case 49 -> 159;
            case 50 -> 5;
            case 51 -> 10;
            case 52 -> 58;
            case 53 -> 99;
            case 54 -> 250;
            case 55 -> 255;
            case 56 -> 25;
            case 57 -> 30;
            case 58 -> 80;
            case 59 -> 152;
            case 60 -> 88;
            case 61 -> 234;
            case 62 -> 8;
            case 63 -> 212;
            case 64 -> 24;
            case 65 -> 51;
            case 66 -> 239;
            case 67 -> 195;
            case 68 -> 231;
            case 69 -> 61;
            case 70 -> 74;
            case 71 -> 247;
            case 72 -> 35;
            case 73 -> 136;
            case 74 -> 174;
            case 75 -> 65;
            case 76 -> 53;
            case 77 -> 248;
            case 78 -> 165;
            case 79 -> 141;
            case 80 -> 217;
            case 81 -> 245;
            case 82 -> 122;
            case 83 -> 26;
            case 84 -> 116;
            case 85 -> 191;
            case 86 -> 253;
            case 87 -> 75;
            case 88 -> 230;
            case 89 -> 120;
            case 90 -> 7;
            case 91 -> 209;
            case 92 -> 146;
            case 93 -> 114;
            case 94 -> 111;
            case 95 -> 83;
            case 96 -> 223;
            case 97 -> 64;
            case 98 -> 143;
            case 99 -> 227;
            case 100 -> 108;
            case 101 -> 169;
            case 102 -> 157;
            case 103 -> 220;
            case 104 -> 90;
            case 105 -> 6;
            case 106 -> 69;
            case 107 -> 211;
            case 108 -> 214;
            case 109 -> 45;
            case 110 -> 104;
            case 111 -> 85;
            case 112 -> 228;
            case 113 -> 180;
            case 114 -> 11;
            case 115 -> 18;
            case 116 -> 190;
            case 117 -> 31;
            case 118 -> 47;
            case 119 -> 208;
            case 120 -> 42;
            case 121 -> 107;
            case 122 -> 118;
            case 123 -> 216;
            case 124 -> 224;
            case 125 -> 106;
            case 126 -> 76;
            case 127 -> 3;
            case 128 -> 98;
            case 129 -> 232;
            case 130 -> 2;
            case 131 -> 32;
            case 132 -> 210;
            case 133 -> 167;
            case 134 -> 151;
            case 135 -> 77;
            case 136 -> 142;
            case 137 -> 241;
            case 138 -> 240;
            case 139 -> 12;
            case 140 -> 70;
            case 141 -> 15;
            case 142 -> 137;
            case 143 -> 109;
            case 144 -> 192;
            case 145 -> 171;
            case 146 -> 235;
            case 147 -> 95;
            case 148 -> 181;
            case 149 -> 96;
            case 150 -> 249;
            case 151 -> 14;
            case 152 -> 121;
            case 153 -> 123;
            case 154 -> 187;
            case 155 -> 105;
            case 156 -> 238;
            case 157 -> 203;
            case 158 -> 243;
            case 159 -> 182;
            case 160 -> 57;
            case 161 -> 89;
            case 162 -> 22;
            case 163 -> 87;
            case 164 -> 54;
            case 165 -> 115;
            case 166 -> 236;
            case 167 -> 252;
            case 168 -> 197;
            case 169 -> 23;
            case 170 -> 175;
            case 171 -> 170;
            case 172 -> 213;
            case 173 -> 166;
            case 174 -> 36;
            case 175 -> 160;
            case 176 -> 186;
            case 177 -> 94;
            case 178 -> 20;
            case 179 -> 154;
            case 180 -> 140;
            case 181 -> 229;
            case 182 -> 125;
            case 183 -> 189;
            case 184 -> 48;
            case 185 -> 242;
            case 186 -> 225;
            case 187 -> 173;
            case 188 -> 86;
            case 189 -> 13;
            case 190 -> 102;
            case 191 -> 81;
            case 192 -> 72;
            case 193 -> 179;
            case 194 -> 127;
            case 195 -> 185;
            case 196 -> 119;
            case 197 -> 135;
            case 198 -> 78;
            case 199 -> 244;
            case 200 -> 147;
            case 201 -> 218;
            case 202 -> 132;
            case 203 -> 40;
            case 204 -> 194;
            case 205 -> 207;
            case 206 -> 101;
            case 207 -> 92;
            case 208 -> 19;
            case 209 -> 199;
            case 210 -> 55;
            case 211 -> 215;
            case 212 -> 29;
            case 213 -> 145;
            case 214 -> 126;
            case 215 -> 226;
            case 216 -> 91;
            case 217 -> 178;
            case 218 -> 112;
            case 219 -> 134;
            case 220 -> 93;
            case 221 -> 79;
            case 222 -> 149;
            case 223 -> 37;
            case 224 -> 163;
            case 225 -> 183;
            case 226 -> 113;
            case 227 -> 33;
            case 228 -> 153;
            case 229 -> 62;
            case 230 -> 196;
            case 231 -> 110;
            case 232 -> 63;
            case 233 -> 117;
            case 234 -> 219;
            case 235 -> 41;
            case 236 -> 221;
            case 237 -> 68;
            case 238 -> 168;
            case 239 -> 67;
            case 240 -> 133;
            case 241 -> 128;
            case 242 -> 158;
            case 243 -> 201;
            case 244 -> 16;
            case 245 -> 202;
            case 246 -> 162;
            case 247 -> 60;
            case 248 -> 164;
            case 249 -> 200;
            case 250 -> 148;
            case 251 -> 138;
            case 252 -> 84;
            case 253 -> 59;
            case 254 -> 156;
            default -> 139;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28579;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }
}
