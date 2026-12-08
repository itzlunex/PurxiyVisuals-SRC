package dev.purxiy.features.roles;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontInterRegular;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.class_1044;
import net.minecraft.class_1068;
import net.minecraft.class_12137;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class RolesISO885912 {
   public static final float a = 196.0F;
   private static final float U = 48.0F;
   private static final float C = 140.0F;
   private static final float z = 1.2F;
   private static final float J = 1.3F;
   private static final String l;
   private static final UUID k;
   private static final float g = 9.0F;
   private final RolesModule K;
   private final RolesISO885914.l i = new RolesISO885914.l();
   private final RolesISO885914.l W = new RolesISO885914.l();
   private RolesISO885913 Z = null;
   private RolesISO885913 P = null;
   private class_2561 r = null;
   private class_2561 n = class_2561.method_43473();
   private int j = -1;
   private float w;
   private static final String[] b;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;

   public RolesISO885912(RolesModule var1) {
      this.K = var1;
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 2322431928198L;
      long var8 = var6 ^ 46956343535432L;
      long var10001 = var6 ^ 128845115699446L;
      int var10 = (int)((var6 ^ 128845115699446L) >>> 48);
      int var11 = (int)((var6 ^ 128845115699446L) << 16 >>> 32);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var6 ^ 37726516370327L;
      var10001 = var6 ^ 125958802629336L;
      int var15 = (int)((var6 ^ 125958802629336L) >>> 32);
      int var16 = (int)((var6 ^ 125958802629336L) << 32 >>> 48);
      int var17 = (int)(var10001 << 48 >>> 48);
      long var18 = var6 ^ 644230448828L;
      this.w = this.w + dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt);
      GfxAlphaDepth var20 = var1.canvas;
      var20.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, a(-1145420730 - -29045, 1145420730 - (char)-18115, (int)var6), var2, var3 + 10.0F, 13.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var20.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, a(-1145420730 - -29049, -1145420730 - -16969, (int)var6), var2, var3 + 30.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      this.S(var8);
      float var21 = var3 + 48.0F;
      var20.roundRect(var2, var21, var4, 140.0F, 10.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-15725540));
      this.e(var20, var2 + 3.0F, var15, (char)var16, var21 + 3.0F, var4 - 6.0F, 134.0F, (short)var17);
      var20.captureBackdrop();
      RolesNameTags var22 = dev.purxiy.features.roles.RolesNameTags.current();
      boolean var23 = var22.enabled();
      float var24 = var21 + 140.0F - 18.0F;
      float var25 = var2 + var4 * 0.6F;
      float var26 = var2 + (var25 - var2) * 0.27F;
      float var27 = var2 + (var25 - var2) * 0.75F;
      var20.pushClip(var2 + 3.0F, var21 + 3.0F, var4 - 6.0F, 134.0F, 8.0F);
      W(var20, R(var18), var26, var24);
      W(var20, class_1068.method_4648(k).comp_1626().comp_3627(), var27, var24);
      float var28 = var24 - 83.2F - 6.0F;
      float var29 = (var27 - var26) / 2.0F - 6.0F;
      this.R(var20, (short)var10, this.i, var11, var26, var28, var12, var29, var23, var22);
      this.R(var20, (short)var10, this.W, var11, var27, var28, var12, var29, var23, var22);
      this.i(var20, var13, var25 + 10.0F, var21 + 58.8F, var2 + var4 - 16.0F - var25 - 10.0F);
      var20.popClip();
      var20.roundRectOutline(var2, var21, var4, 140.0F, 10.0F, 1.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(633708021));
   }

   private static void W(GfxAlphaDepth var0, class_2960 var1, float var2, float var3) {
      var0.push();
      var0.translate(var2, var3);
      var0.scale(1.3F);
      RolesISO885916.figure(var0, var1, 0.0F, 0.0F);
      var0.pop();
   }

   private void R(GfxAlphaDepth var1, short var2, RolesISO885914.l var3, int var4, float var5, float var6, int var7, float var8, boolean var9, RolesNameTags var10) {
      label16: {
         long var11 = (long)var2 << 48 | (long)var4 << 32 >>> 16 | (long)var7 << 48 >>> 48;
         var1.push();
         boolean var13 = false;
         var1.translate(var5, var6);
         if (var9) {
            float var14 = Math.min(1.2F, var8 * 2.0F / Math.max(1.0F, var3.width()));
            if (var2 < 0) {
               return;
            }

            var1.scale(var14);
            RolesISO885914.draw(var1, var3, var10.look(), var10.e.floatValue());
            if (!var13) {
               break label16;
            }
         }

         float var17 = var3.t.S * dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.capHeight / 7.0F;
         float var15 = var3.t.U + 2.0F * var17;
         float var16 = 9.0F * var17;
         var1.scale(Math.min(1.2F, var8 * 2.0F / Math.max(1.0F, var15)));
         var1.rect(-var15 / 2.0F, -var16, var15, var16, a(8644, 7730041178494326914L ^ var11));
         var3.t.draw(var1, -var3.t.U / 2.0F, -var16 / 2.0F);
      }

      var1.pop();
   }

   private void i(GfxAlphaDepth var1, long var2, float var4, float var5, float var6) {
      long var7 = var2 ^ 75843684737060L;
      long var9 = var2 ^ 38320180288811L;
      float var12 = Math.max(this.Z.U, this.P.U) + 9.0F + 4.0F;
      float var13 = Math.min(1.3F, var6 / Math.max(1.0F, var12 + 2.0F));
      float var14 = 21.0F * var13;
      float var15 = var5 - var14 / 2.0F;
      boolean var11 = false;
      byte var16 = ((this.K.C.enabled()) ? (byte)1 : (byte)0);
      GfxAlphaDepth var10000 = var1;
      FontResource var10001 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
      String var10002 = a(1478600670 + 17997, 1478600670 - 8986, (int)var2);
      float var10003 = var4;
      float var10004 = var15 - 9.0F;
      float var10005 = 10.0F;
      int var10006 = var16;
      if (!var11) {
         var10006 = var16 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_2;
      }

      dev.purxiy.gfx.font.FontMode2 var10007 = dev.purxiy.gfx.font.FontMode2.LEFT;
      dev.purxiy.gfx.font.FontMode var10008 = dev.purxiy.gfx.font.FontMode.MIDDLE;
      if (var2 >= 0L) {
         var1.text(var10001, var10002, var4, var10004, 10.0F, var10006, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var1.push();
         var1.translate(var4, var15);
         var1.scale(var13);
         var10000 = var1;
         if (!var11) {
            var1.rect(0.0F, 0.0F, var12 + 2.0F, 21.0F, a(25539, 6390646661614334434L ^ var2));
            p(var1, 1.0F, 1.0F, var12, R(var9), this.Z, var7);
            p(var1, 1.0F, 11.0F, var12, class_1068.method_4648(k).comp_1626().comp_3627(), this.P, var7);
            var1.pop();
            if (var16 != 0) {
               return;
            }

            var10000 = var1;
         }

         var10001 = dev.purxiy.gfx.font.FontInterRegular.REGULAR;
         var10002 = a(1478600670 + 17986, -1478600670 - -10198, (int)var2);
         var10003 = var4;
         var10004 = var15 + var14 + 10.0F;
         var10005 = 9.5F;
         var10006 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
         var10007 = dev.purxiy.gfx.font.FontMode2.LEFT;
         var10008 = dev.purxiy.gfx.font.FontMode.MIDDLE;
      }

      var10000.text(var10001, var10002, var10003, var10004, var10005, var10006, var10007, var10008);
   }

   private static void p(GfxAlphaDepth var0, float var1, float var2, float var3, class_2960 var4, RolesISO885913 var5, long var6) {
      long var8 = var6 ^ 91215016554661L;
      var0.rect(var1, var2, var3, 8.0F, a(14878, 5417710915998910487L ^ var6));
      Q(var0, var4, var1, var2, 8.0F, var8);
      var5.draw(var0, var1 + 9.0F + 1.0F, var2 + 4.5F);
   }

   private static void Q(GfxAlphaDepth var0, class_2960 var1, float var2, float var3, float var4, long var5) {
      GpuTextureView var7;
      try {
         class_1044 var8 = class_310.method_1551().method_1531().method_4619(var1);
         var7 = var8.method_71659();
      } catch (IllegalStateException var10) {
         return;
      }

      float var11 = var7.getHeight(0) * 2 == var7.getWidth(0) ? 32.0F : 64.0F;
      class_12137 var9 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      var0.image(var7, var9, false, var2, var3, var4, var4, 0.125F, 8.0F / var11, 0.25F, 16.0F / var11, 0.0F, -1);
      var0.image(var7, var9, false, var2, var3, var4, var4, 0.625F, 8.0F / var11, 0.75F, 16.0F / var11, 0.0F, -1);
   }

   private void S(long var1) {
      boolean var24 = false;
      boolean var25 = false;
      boolean var28 = false;
      RolesISO885912 var29 = null;
      int var31 = 0;
      RolesISO885912 var35 = null;
      int var36 = 0;
      long var3;
      byte var5;
      RolesNameTags var7;
      class_2561 var8;
      Object var23 = null;
      label210: {
         label209: {
            var3 = var1 ^ 46321743274484L;
            class_310 var6 = class_310.method_1551();
            var7 = dev.purxiy.features.roles.RolesNameTags.current();
            var5 = 0;
            var8 = dev.purxiy.features.roles.RolesRoles2.prefix();
            class_310 var10000 = var6;
            if (var5 == 0) {
               var23 = var6.field_1724;
               if (var1 <= 0L) {
                  break label209;
               }

               if (var6.field_1724 != null) {
                  var23 = var6.field_1724;
                  break label209;
               }

               var10000 = var6;
            }

            var23 = class_2561.method_43470(var10000.method_1548().method_1676());
            break label210;
         }

         var23 = ((net.minecraft.class_1297)var23).method_5476();
      }

      Object var9;
      var9 = var23;
      var24 = var7.enabled();
      label200:
      if (var5 == 0) {
         if (var24) {
            var24 = var7.o.is(a(1536664680 - 4466, 1536664680 + 17708, (int)var1));
            if (var5 != 0) {
               break label200;
            }

            if (!var24) {
               var24 = false;
               break label200;
            }
         }

         var24 = true;
      }

      boolean var10;
      var10 = var24;
      var25 = var7.enabled();
      label192:
      if (var5 == 0) {
         if (var25) {
            var25 = var7.C.enabled();
            if (var5 != 0) {
               break label192;
            }

            if (!var25) {
               var25 = false;
               break label192;
            }
         }

         var25 = true;
      }

      label184: {
         label214: {
            boolean var11;
            label182: {
               label181: {
                  label226: {
                     var11 = var25;
                     int var26 = var5;
                     Object[] var10001 = new Object[a(17525, 7449509223913925260L ^ var1)];
                     var10001[0] = this.K.enabled();
                     var10001[1] = this.K.everyone();
                     var10001[2] = this.K.C.enabled();
                     var10001[3] = var7.enabled();
                     var10001[4] = var10;
                     var10001[5] = var11;
                     var10001[a(32740, 1329306283064987935L ^ var1)] = var7.X.enabled();
                     var10001[a(3912, 609555785852412341L ^ var1)] = var7.d.get();
                     var10001[a(24802, 101472669293252118L ^ var1)] = dev.purxiy.loader.fabric.bridge.MixinListener_F.generation();
                     int var12 = Objects.hash(var10001);
                     if (var1 >= 0L) {
                        if (var5 != 0) {
                           break label226;
                        }

                        var26 = var12;
                     }

                     label173:
                     if (var26 == this.j) {
                        Object var27 = var8;
                        if (var5 == 0) {
                           if (var8 != this.r) {
                              break label173;
                           }

                           var27 = var9;
                        }

                        var28 = var27.equals(this.n);
                        if (var5 != 0) {
                           break label182;
                        }

                        if (var28) {
                           var29 = this;
                           if (var5 != 0) {
                              break label181;
                           }

                           label163:
                           if (this.i.t != null) {
                              var29 = this;
                              if (var5 != 0) {
                                 break label181;
                              }

                              RolesISO885913 var30 = this.i.t;
                              if (var1 > 0L) {
                                 if (this.i.t.stale()) {
                                    break label163;
                                 }

                                 var30 = this.Z;
                              }

                              var31 = ((var30.stale()) ? 1 : 0);
                              if (var5 != 0) {
                                 break label184;
                              }

                              if (var31 == 0) {
                                 break label214;
                              }
                           }
                        }
                     }

                     this.j = var12;
                     this.r = var8;
                     this.n = (class_2561)var9;
                  }

                  var29 = this;
               }

               var28 = var29.K.enabled();
            }

            boolean var13;
            class_2561 var14;
            label147: {
               label146: {
                  var13 = var28;
                  var14 = dev.purxiy.features.roles.RolesRoles2.own((class_2561)var9);
                  boolean var32 = var13;
                  if (var5 == 0) {
                     if (!var13) {
                        break label146;
                     }

                     var32 = this.K.everyone();
                  }

                  if (var32) {
                     var23 = dev.purxiy.features.roles.RolesRoles2.withRoles(
                        class_2561.method_43470(a(1536664680 - 4460, 1536664680 - 803, (int)var1)), a(1536664680 - 4471, -1536664680 - -8059, (int)var1)
                     );
                     break label147;
                  }
               }

               var23 = class_2561.method_43470(a(1536664680 - 4471, -1536664680 - -8059, (int)var1));
            }

            Object var15;
            label138: {
               label217: {
                  label218: {
                     var15 = var23;
                     RolesISO885914.l var34 = this.i;
                     if (var1 >= 1L) {
                        this.i.t = dev.purxiy.features.roles.RolesISO885913.of(
                           var14, 9.0F, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.gfx.font.FontInterRegular.BOLD, dev.purxiy.ui.theme.ThemePalette.TEXT, var11, var10
                        );
                        var35 = this;
                        if (var5 != 0) {
                           break label218;
                        }

                        var34 = this.W;
                     }

                     var34.t = dev.purxiy.features.roles.RolesISO885913.of(
                        (class_2561)var15, 9.0F, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.gfx.font.FontInterRegular.BOLD, dev.purxiy.ui.theme.ThemePalette.TEXT, var11, var10
                     );
                     if (!var13) {
                        break label217;
                     }

                     var35 = this;
                  }

                  var36 = ((var35.K.C.enabled()) ? 1 : 0);
                  if (var5 != 0) {
                     break label138;
                  }

                  if (var36 != 0) {
                     var36 = 1;
                     break label138;
                  }
               }

               var36 = 0;
            }

            float var17;
            Object var39;
            label122: {
               byte var16 = (byte)(var36);
               var17 = 7.0F / dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.capHeight;
               this.Z = dev.purxiy.features.roles.RolesISO885913.of(
                  (class_2561)(var16 != 0 ? var14 : var9), var17, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.gfx.font.FontInterRegular.BOLD, dev.purxiy.ui.theme.ThemePalette.TEXT, true, true
               );
               int var38 = var16;
               if (var1 >= 0L) {
                  if (var16 != 0) {
                     var39 = var15;
                     break label122;
                  }

                  var38 = 1536664680 - 4471;
               }

               var39 = class_2561.method_43470(a(var38, -1536664680 - -8059, (int)var1));
            }

            this.P = dev.purxiy.features.roles.RolesISO885913.of((class_2561)var39, var17, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.gfx.font.FontInterRegular.BOLD, dev.purxiy.ui.theme.ThemePalette.TEXT, true, true);
         }

         var31 = 2;
      }

      RolesISO885914.l[] var37 = new RolesISO885914.l[var31];
      var37[0] = this.i;
      var37[1] = this.W;
      RolesISO885914.l[] var18 = var37;
      int var19 = var18.length;
      int var20 = 0;

      while (var20 < var19) {
         RolesISO885914.l var21;
         int var41;
         label110: {
            var21 = var18[var20];
            var21.j = var7.X.enabled() ? (var21 == this.i ? R(var3) : class_1068.method_4648(k).comp_1626().comp_3627()) : null;
            var21.s = null;
            dev.purxiy.core.setting.ModeSetting var40 = var7.d;
            int var10002 = var5;
            if (var1 > 1L) {
               if (var5 == 0) {
                  var41 = ((var7.d.is(a(1536664680 - 4470, -1536664680 + -15631, (int)var1))) ? 1 : 0);
                  if (var1 <= 0L) {
                     break label110;
                  }

                  if (var41 != 0) {
                     var41 = 0;
                     break label110;
                  }

                  var40 = var7.d;
               }

               var10002 = 1536664680 - 4472;
            }

            var41 = ((var40.is(a(var10002, -1536664680 + -18490, (int)var1))) ? 1 : 0);
            if (var5 == 0) {
               var41 = var41 != 0 ? 1 : 2;
            }
         }

         var21.J = var41;
         var21.T = 1.0F;
         var21.a = 1.0F;
         var21.i = 0.0F;
         var21.O = 20.0F;
         var21.m = false;
         var21.W = false;
         var21.U = 0.0F;
         RolesISO885914.measure(var21);
         var20++;
         if (var5 != 0) {
            break;
         }
      }
   }

   private void e(GfxAlphaDepth var1, float var2, int var3, char var4, float var5, float var6, float var7, short var8) {
      long var9 = (long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var8 << 48 >>> 48;
      var1.pushClip(var2, var5, var6, var7, 8.0F);
      var1.roundRectGradient(
         var2,
         var5,
         var6,
         var7,
         8.0F,
         90.0F,
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(3962, 7052179367274488858L ^ var9)),
         dev.purxiy.ui.theme.ThemeUniforms.tint(a(26847, 2691105108060357566L ^ var9))
      );
      var1.glowCircle(
         var2 + var6 * 0.86F, var5 + var7 * 0.22F, 7.0F, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(10990, 6005371998013063571L ^ var9)), 0.45F)
      );
      var1.circle(var2 + var6 * 0.86F, var5 + var7 * 0.22F, 4.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(11768, 2634716263235978909L ^ var9)));
      boolean var11 = false;
      int var12 = 0;

      while (true) {
         if (var12 < a(23450, 6180231404259930361L ^ var9)) {
            if (var11) {
               break;
            }

            float var13 = var2 + var6 * (0.05F + 0.079F * (float)var12) + (float)(var12 % 3 * 3);
            float var14 = var5 + var7 * (0.1F + 0.06F * (float)(var12 * a(3252, 2333401115157407698L ^ var9) % 5));
            float var15 = 0.35F + 0.3F * (float)Math.sin((double)(this.w * 1.7F + (float)var12 * 1.9F));
            var1.circle(var13, var14, 0.7F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, var15 * 0.6F));
            var12++;
            if (!var11) {
               continue;
            }
         }

         var1.roundRect(var2 - 20.0F, var5 + var7 - 34.0F, var6 * 0.5F, 44.0F, 22.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(12537, 3068268577213422483L ^ var9)));
         var1.roundRect(var2 + var6 * 0.38F, var5 + var7 - 28.0F, var6 * 0.8F, 44.0F, 24.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(373, 1441736836302907929L ^ var9)));
         var1.roundRectGradient(var2, var5 + var7 - 20.0F, var6, 20.0F, 0.0F, 90.0F, a(1428, 704491649901833979L ^ var9), a(2684, 4625736232608768283L ^ var9));
         var1.rect(var2, var5 + var7 - 20.0F, var6, 1.0F, a(27120, 6607866866297324172L ^ var9));
         if (var3 >= 0) {
            var1.popClip();
         }
         break;
      }
   }

   private static class_2960 R(long var0) {
      class_310 var3 = class_310.method_1551();
      boolean var2 = false;
      class_310 var10000 = var3;
      if (!var2) {
         if (var0 <= 1L) {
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
      long var13 = 19183569913770L;
      String[] var11 = new String[11];
      int var9 = 0;
      String var8 = "Ë²/\u0080ñ-IßÄñ\ní\u009bÃ[Å_mw\u00ad\bVÖ\bÂ\u0002&Á\u008a\u0018\u008d\u0010|VZ\u0010\u0090+Ùi\u0004\u0082i\u0082|½Ò`³~\u001dX¥%\t{\u001e\u009b\u0097òz#kû\u0004e>Þ+\u0003$j\u0082\r\u0015\u0019Û¦Áµn\u0006C^ Ïº\u0003¿/I\u0004\u00135\u0010J";
      int var10 = "Ë²/\u0080ñ-IßÄñ\ní\u009bÃ[Å_mw\u00ad\bVÖ\bÂ\u0002&Á\u008a\u0018\u008d\u0010|VZ\u0010\u0090+Ùi\u0004\u0082i\u0082|½Ò`³~\u001dX¥%\t{\u001e\u009b\u0097òz#kû\u0004e>Þ+\u0003$j\u0082\r\u0015\u0019Û¦Áµn\u0006C^ Ïº\u0003¿/I\u0004\u00135\u0010J"
         .length();
      char var7 = 20;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var12;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var12 % 7) {
                     case 0 -> 121;
                     case 1 -> 105;
                     case 2 -> 81;
                     case 3 -> 88;
                     case 4 -> 107;
                     case 5 -> 56;
                     default -> 126;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var12;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var50;
                  if ((var17 += var7) >= var10) {
                     b = var11;
                     c = new String[11];
                     l = a(-2049010279, -2049001264, (int)var13);
                     long[] var4 = new long[18];
                     int var1 = 0;
                     String var2 = "dí\u001c&C\u009aÙ\u0085\u008a\u008c×\u000b(ÍfÖß×¬âËq\u008aY\u0097?k@\u009bW60ÆçòÑfuÈX\u0090\u008e/\u008a\\+\u00adá2Ñ¦ðlÌc\u001f±ìÑ\u0090¡\u0081\u0096}ÆIld9ë\u0089z\neThº\u0013*\u0096§l\u0091\u0082¤¾å!È|ã\u0010¹¥Wð¬Ô ´îYÅ¶À\u001b\u007fÞ£zù\u0086nwÌ¼õ<¬w÷9\\\u0087çk²\u0001";
                     int var3 = "dí\u001c&C\u009aÙ\u0085\u008a\u008c×\u000b(ÍfÖß×¬âËq\u008aY\u0097?k@\u009bW60ÆçòÑfuÈX\u0090\u008e/\u008a\\+\u00adá2Ñ¦ðlÌc\u001f±ìÑ\u0090¡\u0081\u0096}ÆIld9ë\u0089z\neThº\u0013*\u0096§l\u0091\u0082¤¾å!È|ã\u0010¹¥Wð¬Ô ´îYÅ¶À\u001b\u007fÞ£zù\u0086nwÌ¼õ<¬w÷9\\\u0087çk²\u0001"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var28 = var1++;
                        long var39 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var13;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var0 >= var3) {
                                    d = var4;
                                    e = new Integer[18];
                                    k = UUID.nameUUIDFromBytes(a(-2049017310 - -7023, -2049017310 - -28124, (int)var13).getBytes(StandardCharsets.UTF_8));
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "´½yL´ûàóm¬,²}\u0091¥\u0091";
                                 var3 = "´½yL´ûàóm¬,²}\u0091¥\u0091".length();
                                 var0 = 0;
                           }

                           int var30 = var0;
                           var0 += 8;
                           var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var28 = var1++;
                           var39 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var50;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u0091z@£!µR\b¯ÊÏ\u0006\u0018#ÇPÖ\u0086\u0090dZ½Ý\u0099Írá8d\u001c\u009dÌ#\u008aüný ";
                  var10 = "\u0091z@£!µR\b¯ÊÏ\u0006\u0018#ÇPÖ\u0086\u0090dZ½Ý\u0099Írá8d\u001c\u009dÌ#\u008aüný ".length();
                  var7 = 4;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 21051) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 107;
            case 1 -> 165;
            case 2 -> 11;
            case 3 -> 163;
            case 4 -> 44;
            case 5 -> 24;
            case 6 -> 123;
            case 7 -> 80;
            case 8 -> 232;
            case 9 -> 248;
            case 10 -> 245;
            case 11 -> 234;
            case 12 -> 213;
            case 13 -> 241;
            case 14 -> 143;
            case 15 -> 53;
            case 16 -> 219;
            case 17 -> 137;
            case 18 -> 26;
            case 19 -> 10;
            case 20 -> 147;
            case 21 -> 33;
            case 22 -> 152;
            case 23 -> 155;
            case 24 -> 16;
            case 25 -> 222;
            case 26 -> 67;
            case 27 -> 202;
            case 28 -> 128;
            case 29 -> 31;
            case 30 -> 132;
            case 31 -> 255;
            case 32 -> 28;
            case 33 -> 66;
            case 34 -> 96;
            case 35 -> 246;
            case 36 -> 215;
            case 37 -> 20;
            case 38 -> 69;
            case 39 -> 41;
            case 40 -> 39;
            case 41 -> 160;
            case 42 -> 208;
            case 43 -> 119;
            case 44 -> 210;
            case 45 -> 110;
            case 46 -> 237;
            case 47 -> 90;
            case 48 -> 193;
            case 49 -> 43;
            case 50 -> 206;
            case 51 -> 205;
            case 52 -> 78;
            case 53 -> 225;
            case 54 -> 71;
            case 55 -> 37;
            case 56 -> 228;
            case 57 -> 17;
            case 58 -> 18;
            case 59 -> 214;
            case 60 -> 186;
            case 61 -> 229;
            case 62 -> 133;
            case 63 -> 127;
            case 64 -> 14;
            case 65 -> 0;
            case 66 -> 207;
            case 67 -> 154;
            case 68 -> 244;
            case 69 -> 35;
            case 70 -> 75;
            case 71 -> 250;
            case 72 -> 54;
            case 73 -> 162;
            case 74 -> 135;
            case 75 -> 73;
            case 76 -> 157;
            case 77 -> 253;
            case 78 -> 118;
            case 79 -> 116;
            case 80 -> 177;
            case 81 -> 99;
            case 82 -> 58;
            case 83 -> 68;
            case 84 -> 138;
            case 85 -> 240;
            case 86 -> 204;
            case 87 -> 3;
            case 88 -> 175;
            case 89 -> 199;
            case 90 -> 40;
            case 91 -> 252;
            case 92 -> 179;
            case 93 -> 113;
            case 94 -> 251;
            case 95 -> 156;
            case 96 -> 159;
            case 97 -> 153;
            case 98 -> 181;
            case 99 -> 235;
            case 100 -> 7;
            case 101 -> 148;
            case 102 -> 185;
            case 103 -> 144;
            case 104 -> 254;
            case 105 -> 59;
            case 106 -> 79;
            case 107 -> 227;
            case 108 -> 198;
            case 109 -> 2;
            case 110 -> 76;
            case 111 -> 201;
            case 112 -> 221;
            case 113 -> 184;
            case 114 -> 182;
            case 115 -> 176;
            case 116 -> 151;
            case 117 -> 231;
            case 118 -> 218;
            case 119 -> 249;
            case 120 -> 187;
            case 121 -> 89;
            case 122 -> 164;
            case 123 -> 124;
            case 124 -> 216;
            case 125 -> 85;
            case 126 -> 94;
            case 127 -> 217;
            case 128 -> 27;
            case 129 -> 92;
            case 130 -> 98;
            case 131 -> 117;
            case 132 -> 220;
            case 133 -> 183;
            case 134 -> 61;
            case 135 -> 21;
            case 136 -> 56;
            case 137 -> 196;
            case 138 -> 172;
            case 139 -> 52;
            case 140 -> 233;
            case 141 -> 93;
            case 142 -> 174;
            case 143 -> 32;
            case 144 -> 168;
            case 145 -> 19;
            case 146 -> 131;
            case 147 -> 74;
            case 148 -> 115;
            case 149 -> 65;
            case 150 -> 243;
            case 151 -> 100;
            case 152 -> 108;
            case 153 -> 8;
            case 154 -> 12;
            case 155 -> 101;
            case 156 -> 22;
            case 157 -> 170;
            case 158 -> 230;
            case 159 -> 140;
            case 160 -> 178;
            case 161 -> 195;
            case 162 -> 30;
            case 163 -> 126;
            case 164 -> 29;
            case 165 -> 70;
            case 166 -> 5;
            case 167 -> 242;
            case 168 -> 62;
            case 169 -> 72;
            case 170 -> 141;
            case 171 -> 49;
            case 172 -> 197;
            case 173 -> 169;
            case 174 -> 105;
            case 175 -> 77;
            case 176 -> 121;
            case 177 -> 84;
            case 178 -> 114;
            case 179 -> 103;
            case 180 -> 125;
            case 181 -> 194;
            case 182 -> 50;
            case 183 -> 83;
            case 184 -> 203;
            case 185 -> 15;
            case 186 -> 150;
            case 187 -> 200;
            case 188 -> 149;
            case 189 -> 134;
            case 190 -> 239;
            case 191 -> 211;
            case 192 -> 64;
            case 193 -> 88;
            case 194 -> 120;
            case 195 -> 158;
            case 196 -> 48;
            case 197 -> 60;
            case 198 -> 190;
            case 199 -> 139;
            case 200 -> 23;
            case 201 -> 209;
            case 202 -> 180;
            case 203 -> 91;
            case 204 -> 102;
            case 205 -> 189;
            case 206 -> 36;
            case 207 -> 51;
            case 208 -> 188;
            case 209 -> 130;
            case 210 -> 42;
            case 211 -> 223;
            case 212 -> 46;
            case 213 -> 109;
            case 214 -> 1;
            case 215 -> 224;
            case 216 -> 38;
            case 217 -> 191;
            case 218 -> 173;
            case 219 -> 212;
            case 220 -> 13;
            case 221 -> 87;
            case 222 -> 236;
            case 223 -> 247;
            case 224 -> 167;
            case 225 -> 238;
            case 226 -> 166;
            case 227 -> 104;
            case 228 -> 122;
            case 229 -> 9;
            case 230 -> 97;
            case 231 -> 142;
            case 232 -> 226;
            case 233 -> 47;
            case 234 -> 106;
            case 235 -> 136;
            case 236 -> 111;
            case 237 -> 82;
            case 238 -> 95;
            case 239 -> 112;
            case 240 -> 57;
            case 241 -> 192;
            case 242 -> 129;
            case 243 -> 6;
            case 244 -> 81;
            case 245 -> 4;
            case 246 -> 146;
            case 247 -> 25;
            case 248 -> 63;
            case 249 -> 145;
            case 250 -> 171;
            case 251 -> 55;
            case 252 -> 86;
            case 253 -> 45;
            case 254 -> 161;
            default -> 34;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11826;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }
}
