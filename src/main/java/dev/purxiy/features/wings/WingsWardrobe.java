package dev.purxiy.features.wings;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.font.FontMode;
import java.util.Locale;
import net.minecraft.class_8685;
import javax.annotation.Nullable;

public final class WingsWardrobe {
   private static final int n;
   private static final float t = 36.0F;
   private static final float q = 232.0F;
   private static final float F = 12.0F;
   private static final float M = 92.0F;
   private static final float x = 7.0F;
   private static final float J = 34.0F;
   public static final float W = 406.0F;
   private static final WingDesign[] O;
   private static final float h = 32.0F;
   private final WingsModule c;
   private final AssetHelper_O[] A;
   private final WingsPipeline.u w;
   private final WingsISO88591 z;
   private final WingsISO88591 N;
   private final WingsHelper_N I;
   private final WingsHelper_N Z;
   private float Y;
   private float s;
   private float P;
   private float d;
   private float i;
   private float C;
   private boolean e;
   @Nullable
   private WingDesign U;
   private static final String[] a;
   private static final String[] b;
   private static final long[] f;
   private static final Integer[] g;

   public WingsWardrobe(WingsModule var1) {
      this.A = new AssetHelper_O[O.length + 1];
      this.w = new WingsPipeline.u();
      this.z = new WingsISO88591();
      this.N = new WingsISO88591();
      this.I = new WingsHelper_N();
      this.Z = new WingsHelper_N();
      this.c = var1;

      for (int var2 = 0; var2 < this.A.length; var2++) {
         this.A[var2] = AssetHelper_O.smooth(0.0F);
      }
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 94825508564368L;
      long var8 = var6 ^ 83749574378349L;
      this.Y = var2;
      this.s = var3;
      this.P = var4;
      this.e = var5 && !var1.masked();
      float var10 = Math.min(var1.dt, 0.1F);
      this.d += var10;
      this.C = Math.max(0.0F, this.C - var10 * 0.9F);
      this.i += var10 * 2.3F * (float) Math.PI * 2.0F;
      dev.purxiy.gfx.GfxAlphaDepth var11 = var1.canvas;
      WingDesign var12 = this.c.selected();
      WingDesign var13 = this.U != null ? this.U : var12;
      if (this.U != null) {
         WingsDrawn.tryOn(this.U);
      }

      int var10002 = 1220654910 - (char)-16645;
      var11.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, ThemePalette.TEXT);
      var10002 = O.length;
      var11.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, var10002 + " pairs", var2 + var4, var3 + 12.0F, 10.5F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.TOP);
      this.s(var1, var8, var11, var2, var3 + 36.0F, var4, var13);
      float var14 = (var4 - (float)(O.length - 1) * 7.0F) / (float)O.length;
      float var15 = var3 + 36.0F + 232.0F + 12.0F;
      WingDesign var16 = null;
      int var17 = this.c.p.get();
      float var18 = this.c.k.get().floatValue();

      for (int var19 = 0; var19 < O.length; var19++) {
         WingDesign var20 = O[var19];
         float var21 = var2 + (float)var19 * (var14 + 7.0F);
         boolean var22 = this.e && var1.hover(this.A[var19], var21, var15, var14, 92.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
         float var23 = this.A[var19].target(var22 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         if (var22) {
            var16 = var20;
         }

         boolean var24 = var20 == var12;
         var11.roundRect(
            var21, var15, var14, 92.0F, 10.0F, GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-15725031), dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), (var24 ? 0.1F : 0.025F) + var23 * 0.04F)
         );
         var11.roundRectOutline(
            var21, var15, var14, 92.0F, 10.0F, var24 ? 1.3F : 1.0F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var24 ? 0.72F : 0.12F + var23 * 0.2F)
         );
         float var25 = 52.0F;
         float var26 = var21 + var14 / 2.0F;
         float var27 = var15 + 27.0F - var23 * 1.5F;
         var11.glowCircle(
            var26, var15 + var25 * 0.5F + 4.0F, var14 * 0.28F, var14 * 0.55F, GfxHelper_L.withAlpha(var20.H, 0.08F + 0.12F * var23 + (var24 ? 0.06F : 0.0F))
         );
         var11.pushClip(var21 + 1.0F, var15 + 1.0F, var14 - 2.0F, var25 + 8.0F, 9.0F);
         this.q(var19, var23);
         float var28 = Math.min(var14 / 66.0F, var25 / 34.0F) * (var20.w ? 1.1F : 1.0F);
         this.N.draw(var11, var20, var20.h ? var17 : var20.H, var18, this.d + (float)var19 * 1.7F, this.Z, var26, var27, var28, 0.0F, 0.0F);
         var11.popClip();
         var11.textEllipsized(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            var20.x,
            var26,
            var15 + 92.0F - 26.0F,
            11.0F,
            var14 - 10.0F,
            var24 ? ThemePalette.TEXT : GfxHelper_L.lerp(ThemePalette.TEXT_2, ThemePalette.TEXT, var23),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         var11.textEllipsized(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            var20.z.toUpperCase(Locale.ROOT),
            var26,
            var15 + 92.0F - 12.0F,
            7.2F,
            var14 - 10.0F,
            GfxHelper_L.lerp(ThemePalette.TEXT_3, var20.H, 0.35F + 0.4F * Math.max(var23, var24 ? 1.0F : 0.0F)),
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         if (var24) {
            var11.circle(var21 + var14 - 11.0F, var15 + 11.0F, 5.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
            var10002 = 1220523840 + (char)-3422;
            var11.icon("check", var21 + var14 - 11.0F, var15 + 11.0F, 8.0F, ThemePalette.BG_1);
         }
      }

      this.U = var16;
      float var29 = var3 + 406.0F - 17.0F;
      var11.circle(var2 + 3.0F, var29, 2.5F, var13.H);
      var11.textEllipsized(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR, var13.Q, var2 + 14.0F, var29, 10.5F, var4 - 14.0F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private void q(int var1, float var2) {
      float var3 = this.d + (float)var1 * 1.7F;
      WingsHelper_N var4 = this.Z;
      var4.X = 1.0F;
      var4.v = 0.18F + 0.07F * (float)Math.sin((double)(var3 * 1.25F)) + 0.12F * var2;
      var4.b = 0.22F;
      var4.p = 0.08F;
      var4.V = 3.2F;
      var4.i = 0.25F * (float)Math.cos((double)(var3 * 1.25F));
      var4.K = 0.0F;
      var4.y = 0.0F;
      var4.G = 0.0F;
      var4.Q = 1.0F;
   }

   private void s(dev.purxiy.ui.canvas.UiCanvas var1, long var2, dev.purxiy.gfx.GfxAlphaDepth var4, float var5, float var6, float var7, WingDesign var8) {
      boolean var28 = false;
      long var9 = var2 ^ 88075841317144L;
      int var10007 = 27098;
      long var10008 = 4157496212464144185L ^ var2;
      var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(-14870991);
      short var52 = 18006;
      long var10009 = 5028739399905419446L ^ var2;
      var4.roundRectGradient(var5, var6, var7, 232.0F, 12.0F, 90.0F, var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(-16053995));
      short var50 = 31641;
      var10008 = 724340935556373885L ^ var2;
      var4.roundRectOutline(var5, var6, var7, 232.0F, 12.0F, 1.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(633708021));
      var4.pushClip(var5 + 1.0F, var6 + 1.0F, var7 - 2.0F, 230.0F, 11.0F);
      float var12 = var5 + var7 / 2.0F;
      float var13 = 16.0F;
      float var14 = var6 + 232.0F - var13;
      float var15 = 4.3500004F;
      float var16 = dev.purxiy.loader.fabric.bridge.MixinListener_P.yourHeight();
      var4.glowCircle(var12, var14 - 32.0F * var15 * 0.62F, 32.0F * var15 * 0.3F, 32.0F * var15 * 0.95F, GfxHelper_L.withAlpha(var8.H, 0.16F));
      boolean var11 = false;
      int var17 = 0;

      float var18;
      float var30;
      float var10000;
      while (true) {
         short var10001 = 31200;
         long var10002 = 3060590030371921670L ^ var2;
         if (var17 < 16) {
            var18 = var5 + 14.0F + d(var17 * 3, var9) * (var7 - 28.0F);
            var10000 = var6;
            var30 = 8.0F;
            if (var11) {
               break;
            }

            float var19 = var6 + 8.0F + d(var17 * 3 + 1, var9) * 180.95999F;
            float var20 = 0.5F + 0.5F * (float)Math.sin((double)(this.d * (0.7F + d(var17 * 3 + 2, var9)) + (float)var17));
            short var10006 = 27261;
            long var51 = 5313119127436168348L ^ var2;
            var4.circle(var18, var19, 0.6F + d(var17 * 7, var9) * 0.7F, GfxHelper_L.withAlpha(-1, 0.08F + 0.25F * var20));
            var17++;
            if (!var11) {
               continue;
            }
         }

         label55: {
            label68: {
               var4.push();
               var4.translate(var12, var14);
               var4.scale(1.0F, 0.24F);
               float var10003 = var7 * 0.16F;
               float var10004 = var7 * 0.12F;
               short var10005 = 23313;
               long var46 = 2909256281628982776L ^ var2;
               var4.softCircle(0.0F, 0.0F, var10003, var10004, -1341979384);
               var10003 = var7 * 0.26F;
               var10005 = 27773;
               var46 = 6417921432239049370L ^ var2;
               var4.ring(0.0F, 0.0F, var10003, 0.8F, GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.2F));
               var4.pop();
               var28 = this.e;
               if (!var11) {
                  if (!this.e) {
                     break label68;
                  }

                  var28 = var1.hover(this.A[this.A.length - 1], var5, var6, var7, 232.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
               }

               if (var11) {
                  break label55;
               }

               if (var28) {
                  var28 = true;
                  break label55;
               }
            }

            var28 = false;
         }

         boolean var25 = var28;
         var18 = this.A[this.A.length - 1].target(var25 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         var10000 = 0.12F;
         var30 = (float)Math.sin((double)(this.d * 0.35F));
         break;
      }

      float var26 = var10000 * var30;
      this.w.a = (float) Math.PI + var26;
      this.w.L = this.d;
      this.w.R = 0.15F * (float)Math.sin((double)(this.d * 0.45F));
      this.w.d = 0.05F;
      this.w.N = 8.0F;
      class_8685 var27 = dev.purxiy.loader.fabric.bridge.MixinListener_P.skin();
      if (var27 != null) {
         dev.purxiy.features.wings.WingsPipeline.draw(var4, var27, this.w, var5, var6, var7, 232.0F, var15, var13, 1.0F, var18 * 0.5F, this.d);
      }

      float var22;
      WingsHelper_N var24;
      int var36;
      label43: {
         var22 = var14 - 24.0F * var16 * var15;
         float var23 = (float)Math.sin((double)this.i + 0.42F * Math.sin((double)this.i));
         var24 = this.I;
         var24.X = 1.0F;
         var24.v = 0.2F + 0.05F * (float)Math.sin((double)(this.d * 1.15F)) + 0.08F * var18 + this.C * 0.55F * var23;
         var24.b = 0.24F;
         var24.p = 0.1F;
         var24.V = 3.3F;
         var24.i = this.C * 0.55F * (float)Math.cos((double)this.i) + 0.15F * (float)Math.cos((double)(this.d * 1.15F));
         var24.K = this.C * 0.4F;
         var24.y = 0.0F;
         var24.G = 0.0F;
         var24.Q = this.c.size();
         WingDesign var35 = var8;
         if (!var11) {
            if (var8.h) {
               var36 = this.c.p.get();
               break label43;
            }

            var35 = var8;
         }

         var36 = var35.H;
      }

      this.z.draw(var4, var8, var36, this.c.k.get().floatValue(), this.d, var24, var12, var22, var15 * var16, var26, (float)Math.toRadians(7.0));
      dev.purxiy.gfx.GfxAlphaDepth var29 = var4;
      dev.purxiy.gfx.font.FontResource var31 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
      var36 = 1063370910 - 17775;
      int var40 = -1063370910 - -21560;
      int var44 = (int)var2;
      String var32 = String.format(Locale.ROOT, "%02d / %s", var8.ordinal() + 1, dev.purxiy.core.i18n.I18n.tr(var8.x).toUpperCase(Locale.ROOT));
      float var38 = var5 + 14.0F;
      float var41 = var6 + 17.0F;
      float var45 = 8.6F;
      int var48 = ThemePalette.TEXT_2;
      if (!var11) {
         var4.text(var31, var32, var38, var41, 8.6F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.TOP, 0.06F);
         var29 = var4;
         var31 = dev.purxiy.gfx.font.FontInterRegular.REGULAR;
         int var33 = 1063370910 - 17778;
         var36 = 1063370910 - (char)-20623;
         var40 = (int)var2;
         var32 = "Click and they beat";
         var38 = var12;
         var41 = var6 + 232.0F - 9.0F;
         var45 = 9.0F;
         var48 = var18 > 0.5F ? ThemePalette.TEXT_2 : ThemePalette.TEXT_3;
      }

      var29.text(var31, var32, var38, var41, var45, var48, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var4.popClip();
   }

   private void j() {
      this.C = 1.0F;
      this.i = (float) (-Math.PI / 2);
      WingsDrawn.rig().act(WingsHelper_C.k.T, 1.3F);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 92097146229834L;
      if (this.e && var3 == 0 && !(var1 < this.Y) && !(var1 >= this.Y + this.P)) {
         float var6 = var2 - this.s;
         if (var6 >= 36.0F && var6 < 268.0F) {
            this.j();
            int var10 = 162526800 - 29874;
            int var11 = -162526800 + -1408;
            int var12 = (int)var4;
            dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
            return true;
         } else {
            float var7 = 280.0F;
            float var8 = (this.P - (float)(O.length - 1) * 7.0F) / (float)O.length;
            int var9 = (int)((var1 - this.Y) / (var8 + 7.0F));
            if (!(var6 < var7) && !(var6 >= var7 + 92.0F) && var9 < O.length && !(var1 - this.Y - (float)var9 * (var8 + 7.0F) > var8)) {
               if (this.c.selected() != O[var9]) {
                  this.c.n.set(O[var9].x);
               }

               this.j();
               dev.purxiy.loader.fabric.FabricListener_W.play("SELECT");
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static float d(int var0, long var1) {
      short var10001 = 9116;
      long var10002 = 3269314866394459246L ^ var1;
      int var3 = var0 * 668265261;
      short var9 = 8511;
      long var10003 = 6960142267497148104L ^ var1;
      var3 ^= var3 >>> 15;
      var10001 = 31872;
      var10002 = 4748046915324294000L ^ var1;
      var3 *= 739982445;
      short var11 = 22282;
      var10003 = 8196395563161196791L ^ var1;
      var3 ^= var3 >>> 12;
      var10001 = 11737;
      var10002 = 5194102279142990371L ^ var1;
      return (float)(var3 & 65535) / 65535.0F;
   }
   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = " \u0089ê×x¿\u0080\u008b\u0094^j\u008d¸EÈ1ô\r)\u0006Á'Ñ\u0097\u000f¯\bÁ©[x/âS\u008d\tÒ\u0006Eöös2·¼\u0005²À\u0090zº";
      int var12 = " \u0089ê×x¿\u0080\u008b\u0094^j\u008d¸EÈ1ô\r)\u0006Á'Ñ\u0097\u000f¯\bÁ©[x/âS\u008d\tÒ\u0006Eöös2·¼\u0005²À\u0090zº".length();
      char var9 = 19;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var35;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var14 = 0;
               var35 = var22;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var22;
                  var10004 = var14;
               } else {
                  var35 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var45 = var22;
                  var10004 = var14;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var14 % 7) {
                     case 0 -> 126;
                     case 1 -> 41;
                     case 2 -> 99;
                     case 3 -> 65;
                     case 4 -> 102;
                     case 5 -> 66;
                     default -> 36;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var45 = var35;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var45 = var35;
                     var10004 = var14;
                  }
               }
            }

            String var52 = new String(var35).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[7];
                     long var0 = 7458330310401L;
                     long[] var6 = new long[13];
                     int var3 = 0;
                     String var4 = "Ê\u001a\u008dÉe©\u0080ô|a\u009d\u008e¢ -8\u0091]W7øk\u0015gF´r\u0092x\u00150_ã\u0095 \u008a»\u0007\u009c\u0091Ö_\u008a³\u0003*\u0006ê¬³Û\nå²(\u001f{X½=Ý\u0098\u0099t¼\u009a4Â\u0083((\u001eÕ@xÕøñ7§3\u000fP~\u0093S!\f";
                     int var5 = "Ê\u001a\u008dÉe©\u0080ô|a\u009d\u008e¢ -8\u0091]W7øk\u0015gF´r\u0092x\u00150_ã\u0095 \u008a»\u0007\u009c\u0091Ö_\u008a³\u0003*\u0006ê¬³Û\nå²(\u001f{X½=Ý\u0098\u0099t¼\u009a4Â\u0083((\u001eÕ@xÕøñ7§3\u000fP~\u0093S!\f"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var29 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var56 = var41 ^ var0;
                           switch (var53) {
                              case 0:
                                 var19[var29] = var56;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[13];
                                    short var20 = 22782;
                                    n = -4222985;
                                    O = WingDesign.values();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var56;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u008b[N·1\u00ad¿ù\u009aö\r¤i$Þ#";
                                 var5 = "\u008b[N·1\u00ad¿ù\u009aö\r¤i$Þ#".length();
                                 var2 = 0;
                           }

                           int var31 = var2;
                           var2 += 8;
                           var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var29 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var52;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "Vä\u0004~¡\u0006wf7\u0000jÓ";
                  var12 = "Vä\u0004~¡\u0006wf7\u0000jÓ".length();
                  var9 = 5;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

}
