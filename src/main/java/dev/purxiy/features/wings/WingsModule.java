package dev.purxiy.features.wings;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_X;
import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import java.util.List;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import javax.annotation.Nullable;

public final class WingsModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public static final String N;
   public static final String x;
   public final ModeSetting n;
   public final ColorSetting p;
   public final dev.purxiy.core.setting.NumberSetting l;
   public final dev.purxiy.core.setting.NumberSetting k;
   public final ModeSetting f;
   public final dev.purxiy.core.setting.BooleanSetting v;
   public final dev.purxiy.core.setting.BooleanSetting m;
   private static final String[] a;
   private static final String[] b;

   public WingsModule() {
      super("wings", "Wings", "A pair of softly animated wings", "feather");
      this.n = this.mode("design", "Wings", "Which wings you wear", WingDesign.r.x, WingDesign.labels());
      dev.purxiy.loader.fabric.module.FeatureModule var3 = this.section("Look");
      this.p = var3.color("tint", "Colour", "The colour in your wings", -4222985, false).followsAccent();
      this.l = this.number("size", "Size", "How large they are", 0.9, 0.5, 1.3, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.k = this.number("glow", "Glow", "How brightly they shine in the dark", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      dev.purxiy.loader.fabric.module.FeatureModule var4 = this.section("Movement");
      String[] var80 = new String[2];
      var80[0] = "Folded";
      var80[1] = "Unfolded";
      this.f = var4.mode("rest", "At rest", "How they rest while you stand", "Folded", var80);
      this.v = this.bool("jump", "Beat as you jump", "Two strong beats lift you off the ground", true);
      this.m = this.bool("elytra", "In place of your elytra", "Gliding, your wings carry you instead", true);
      this.p.visibleWhen(() -> this.selected().h);
   }

   public WingDesign selected() {
      return WingDesign.byLabel(this.n.get());
   }

   public boolean restsOpen() {
      return this.f.is("Unfolded");
   }

   public boolean flapOnJump() {
      return this.v.enabled();
   }

   public float size() {
      return this.l.get().floatValue();
   }

   private void F() {
      WingsPurxiyWingFeathers.prepare();
   }

   @Nullable
   @Override
   public ScreenListener_T studio() {
      return dev.purxiy.features.wings.WingsPlay.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 41963514363495L;
      var1.own(
         MixinSHA256.install(
            var1, List.of("shaders/core/profile_avatar.fsh", "shaders/core/profile_avatar.vsh", "shaders/include/theme.glsl", "shaders/include/tint.glsl")
         )
      );
      var1.own(RenderBridge.acquire(this.id()));
      WingsDrawn.install(this, var1);
      var1.own(WingsDrawn::uninstall);
      var1.own(WingsPipeline::close);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return WingsHelper_H.active();
         }

         @Override
         public float fov(float var1) {
            return WingsHelper_H.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return WingsHelper_H.hides(var1);
         }

         @Override
         public void reset() {
            dev.purxiy.features.wings.WingsPlay.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return WingsHelper_H.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (WingsHelper_H.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = AssetListener_U.SMOOTHSTEP.apply(Math.clamp((WingsHelper_H.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-wings", () -> dev.purxiy.features.wings.WingsPlay.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(WingsPlay::tick));
      var1.own(WingsPlay::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new WingsHelper_E(this);
      }));
      this.F();
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_X.install(new MixinListener_X.d() {
         @Override
         public boolean wears(class_10055 var1) {
            return WingsDrawn.wears(var1);
         }

         @Override
         public boolean hidesElytra(class_10055 var1) {
            return WingsDrawn.hidesElytra(var1);
         }
      }));
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_Y.install(10, WingsHelper_Q::draw));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new WingsHelper_Y(this);
   }
   static {
      long var0 = 41287273501291L;
      String[] var7 = new String[38];
      int var5 = 0;
      String var4 = "ô#\u00ad\u0005x\u001c\rÝpÔÈc\u0088Ìdm\u0019ÖYF\u0004@\u000fÖ\u0084\u001f\u0002OHdxZ&É èå£ã^UÀ\u0084\u007f\u000f\u0082ÌiAuhÛÉ\u008bâóø\u0007\u0016Ö}ëÓ®þ\u0006ÿ ;\r\u001av\bYàÆ\\G!ÿ9\u0007w¶ÓÒbYb\u001dcÌ.·qö\"S·:;Q\u0096\u0084ÎÆ]]Ó&Y\u001e\u0012\u0015f«ür'\bÅ¼U×5P±\u0017\u0006\u0089\u0099§Y)ë\u0005\u0097eU\u0003#\u0006\u007fCy\u0002ò\u0080\b¾\u008b:1Ø\u008c\f\u008c\u0004ª\u0011k\u0005\u00187\u0082)\u0099Ö4*úËÛ\u000ewÇ\u0019³r!2\u0086A\u000eNøm\u0006¹7ØÊ8?(\u0096ö\u0017ëJaµ(þ\u0094Ð\"\u0017\u0098Î7w\u001bú¨ü\u000e\u0006þo$\u0015U×:P\u0087Ìù¤øj\"-¢\u0010Â!G\u0015Üu_R\u0095u\u001dU^h\u0010¼\u0014y\u001d\u008f)\u0084F\u0011\u0014ÏÕ¥H\u009cÑ!\u0082ü\u009d>D\u0004ÛÚhö\u001f|¢â\u009d\u0012ÀµÚî\u008d\u0088£&\u0011\u0093»ÇÌëñ \u008aª\rG\u0011;ü\u0001¦\u0084\u001fëàu\u0091ßäÒ\u001e>\u00126ü\u0099µ\u001a½mÐ2wk×µ¢ö!\u001aÔ\u0088\u0018§\u0004Ùm\u008f·%\u0081O\u0082à$Ö4Ä7<!ý\u0098×É\u00adº\u001aÞ¤6@¡Cý-Ü})\u0017ã$\u0012\u001f©é\u0082\u0005V\u0091I\u009d \u0004h\u0002\u009dZ\u00061¹°]Ëk\u0004xl8 \u0005\u0010k¥Â=\u0019ôø\u0096\u0092£\u0084]\u0012Å\u0092\u0013ÄT\u008e¥\f}®b©R9×«û\u0004ç\u00adÇ\u0084\u0017:Rs\u0015\u007fñþ\u0087ê\"\u0093¿í/\u000f\u000fn4Üz\u009dú2\bfÿ*\u0094Ér\u0004b\u001aÖîÒP+ÜL\u0019çóWèÜ\u000b´¼_¹-s\u009a\u0011çÑ\u0088î#\u0098ìQ³\u0088lÅG\u008ecT¶\u0007g=iÏH\u0085\tW»Ñ\u0080\u0016\u0003ê$\u0080\u0001!\u00018ö²";
      int var6 = "ô#\u00ad\u0005x\u001c\rÝpÔÈc\u0088Ìdm\u0019ÖYF\u0004@\u000fÖ\u0084\u001f\u0002OHdxZ&É èå£ã^UÀ\u0084\u007f\u000f\u0082ÌiAuhÛÉ\u008bâóø\u0007\u0016Ö}ëÓ®þ\u0006ÿ ;\r\u001av\bYàÆ\\G!ÿ9\u0007w¶ÓÒbYb\u001dcÌ.·qö\"S·:;Q\u0096\u0084ÎÆ]]Ó&Y\u001e\u0012\u0015f«ür'\bÅ¼U×5P±\u0017\u0006\u0089\u0099§Y)ë\u0005\u0097eU\u0003#\u0006\u007fCy\u0002ò\u0080\b¾\u008b:1Ø\u008c\f\u008c\u0004ª\u0011k\u0005\u00187\u0082)\u0099Ö4*úËÛ\u000ewÇ\u0019³r!2\u0086A\u000eNøm\u0006¹7ØÊ8?(\u0096ö\u0017ëJaµ(þ\u0094Ð\"\u0017\u0098Î7w\u001bú¨ü\u000e\u0006þo$\u0015U×:P\u0087Ìù¤øj\"-¢\u0010Â!G\u0015Üu_R\u0095u\u001dU^h\u0010¼\u0014y\u001d\u008f)\u0084F\u0011\u0014ÏÕ¥H\u009cÑ!\u0082ü\u009d>D\u0004ÛÚhö\u001f|¢â\u009d\u0012ÀµÚî\u008d\u0088£&\u0011\u0093»ÇÌëñ \u008aª\rG\u0011;ü\u0001¦\u0084\u001fëàu\u0091ßäÒ\u001e>\u00126ü\u0099µ\u001a½mÐ2wk×µ¢ö!\u001aÔ\u0088\u0018§\u0004Ùm\u008f·%\u0081O\u0082à$Ö4Ä7<!ý\u0098×É\u00adº\u001aÞ¤6@¡Cý-Ü})\u0017ã$\u0012\u001f©é\u0082\u0005V\u0091I\u009d \u0004h\u0002\u009dZ\u00061¹°]Ëk\u0004xl8 \u0005\u0010k¥Â=\u0019ôø\u0096\u0092£\u0084]\u0012Å\u0092\u0013ÄT\u008e¥\f}®b©R9×«û\u0004ç\u00adÇ\u0084\u0017:Rs\u0015\u007fñþ\u0087ê\"\u0093¿í/\u000f\u000fn4Üz\u009dú2\bfÿ*\u0094Ér\u0004b\u001aÖîÒP+ÜL\u0019çóWèÜ\u000b´¼_¹-s\u009a\u0011çÑ\u0088î#\u0098ìQ³\u0088lÅG\u008ecT¶\u0007g=iÏH\u0085\tW»Ñ\u0080\u0016\u0003ê$\u0080\u0001!\u00018ö²"
         .length();
      char var3 = 6;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var26;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var8 = 0;
               var26 = var15;
               int _vf_len_1 = var10003;
               char[] var36;
               int var10004;
               if (var10003 <= 1) {
                  var36 = var15;
                  var10004 = var8;
               } else {
                  var26 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var36 = var15;
                  var10004 = var8;
               }

               while (true) {
                  var36[var10004] = (char)(var36[var10004] ^ switch (var8 % 7) {
                     case 0 -> 48;
                     case 1 -> 52;
                     case 2 -> 114;
                     case 3 -> 10;
                     case 4 -> 23;
                     case 5 -> 13;
                     default -> 113;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var36 = var26;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var36 = var26;
                     var10004 = var8;
                  }
               }
            }

            String var43 = new String(var26).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var43;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     b = new String[38];
                     int var12 = -247111202;
                     var10001 = 247113820;
                     int var32 = (int)var0;
                     N = "Folded";
                     int var13 = -247111207;
                     var10001 = 247121099;
                     int var33 = (int)var0;
                     x = "Unfolded";
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var43;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "\u0013¯ Û¨r\u0015õáa\r9r¨68ä£\u0004]fKp";
                  var6 = "\u0013¯ Û¨r\u0015õáa\r9r¨68ä£\u0004]fKp".length();
                  var3 = 18;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

}
