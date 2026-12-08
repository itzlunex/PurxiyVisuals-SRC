package dev.purxiy.features.cape;

import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.bridge.MixinListener_YR;
import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import dev.purxiy.loader.fabric.bridge.MixinListener_YY;
import java.util.List;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12137;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_572;
import net.minecraft.class_8685;

public final class CapeModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public static final String C;
   public static final String Q;
   public final ModeSetting h;
   public final dev.purxiy.core.setting.NumberSetting e;
   public final dev.purxiy.core.setting.NumberSetting H;
   public final ModeSetting r;
   public final dev.purxiy.core.setting.BooleanSetting F;
   public static boolean J;
   private static final String[] a;
   private static final String[] b;

   public CapeModule() {
      super("cape", "Cape", "Wear an animated Purxiy cape", "flag");
      this.h = this.mode("design", "Cape", "Which cape you wear", CapeDesign.B.E, CapeDesign.labels());
      dev.purxiy.loader.fabric.module.FeatureModule var3 = this.section("Look");
      this.e = var3.number("glow", "Glow", "How brightly it shines in the dark", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.H = this.number("speed", "Animation", "How fast it moves; at 0 it holds still", 1.0, 0.0, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      dev.purxiy.loader.fabric.module.FeatureModule var4 = this.section("Wear");
      String[] var63 = new String[2];
      var63[0] = "Flowing";
      var63[1] = "Vanilla";
      this.r = var4.mode("motion", "Movement", "Flowing bends like cloth; Vanilla is the game's own", "Flowing", var63);
      this.F = this.bool("elytra", "On your elytra", "Your elytra wears the design too", true);
   }

   public CapeDesign selected() {
      return CapeDesign.byLabel(this.h.get());
   }

   public boolean flowing() {
      return this.r.is("Flowing");
   }

   @Override
   protected void onDisable() {
      CapePipeline2.release();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 9137387645675L;
      var1.own(MixinVisualAssetSizeLimit.install(var1, List.of("assets/purxiy/textures/cape/mark_sdf.png")));
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/cape.fsh",
               "shaders/core/cape.vsh",
               "shaders/core/profile_avatar.fsh",
               "shaders/core/profile_avatar.vsh",
               "shaders/include/cape.glsl",
               "shaders/include/theme.glsl",
               "shaders/include/tint.glsl"
            )
         )
      );
      var1.own(RenderBridge.acquire(this.id()));
      CapePipeline2.install(this, var1);
      var1.own(CapePipeline2::uninstall);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> new CapeHelper_N(this)));
      var1.own(CapePipeline::close);
      var1.own(MixinListener_YR.install(new MixinListener_YR.q() {
         @Override
         public class_8685 dress(class_8685 var1) {
            return CapePipeline2.dress(var1);
         }

         @Override
         public class_8685 wear(class_8685 var1) {
            return CapePipeline2.wear(var1);
         }

         @Override
         public boolean wears(class_8685 var1) {
            return CapePipeline2.wears(var1);
         }

         @Override
         public void chest(class_1799 var1) {
            CapePipeline2.chest(var1);
         }

         @Override
         public class_12137 sampler() {
            return CapePipeline2.sampler();
         }
      }));
      var1.own(MixinListener_YY.install(new MixinListener_YY.j() {
         @Override
         public boolean active() {
            return dev.purxiy.features.cape.CapeISO88591.active();
         }

         @Override
         public void submit(class_572<class_10055> var1, class_10055 var2, class_4587 var3, class_11659 var4, int var5, int var6) {
            dev.purxiy.features.cape.CapeISO88591.submit(var1, var2, var3, var4, var5, var6);
         }
      }));
      var1.onFrame(var0 -> CapePipeline2.frame());
   }

   @Override
   public ScreenListener_T studio() {
      return null;
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new CapeHelper_Z(this);
   }
   static {
      long var0 = 90360496754619L;
      String[] var7 = new String[34];
      int var5 = 0;
      String var4 = "Vu\u001d±Õ\u008f_\u0012|M¶8\u008fÝ¿\u009fáOýÂLFÄä~O\u0004£\u0017\u0084Ô\u0007»B=À\u0012Ì>\u0004\u0088\u0003\u0010\u0097\u0015 bÃS\u000eÓ$\u0099\u0019=@\u001e86\\Z\b\u0005ð\u001b\u0083\tZYàûgè\u0097x;\u0019\u0083\u0013§}\u0082\u0016µ!!+\u001dôúD\u0011¬4(L\u0016[¯\u000f¦r \u008f³]\u0098\u000eiÖm¬\"\u0010\u0006\u001bÞk\u0083ør(!Å\u0091öØ[å2É\u001d\rC*\u0015D\u0080_\u000f\u009dXVèW\u0013\u0089Û\u0001\u008e{Mìç|G\u0000\u0004°\u000fÂ×\"¾\u0097JNì¼\u0085<\u007fÓø§ý\u0094\u001f\u0015Áð\u00126<æ\u008d\u0003åZHXf\u00adÊî\u009dØ\u0007RÏ\u0013Ãós¡\u0006%\"\u0094ú¶V\u001f¦\u0099\u0003,\u0016<'dy\u0082Lé¹Û\u007f\u0089\u001eÄ[\u009a\u008a\u000bpæÜ®0é¼Fì\u0006?×ø\u000fÔè\u001fë\u000eªÞ#b\u0081¯\u00adûÖÆê>\u00155SSòh¿UÖ-\b×ªÆÿ£\u0096\u0006\u0016oÙfAt\u0004«@\u0085>\u0007O«£ýÁkD\u0004\"v/F\bTó³\u0087ý\u007fN¢&Ä?\u0005[\u0001\r¦h\n5\u000f\u009cU\u0087ìôýrÜP\u0094\u0097»]6¥\u0081y\u008bÅ<4\u0011Ë-ýÐ<\u0013r\u00041\u0098T\u001fÓVæI\u009cÇû\u0084-ßO\u001d\f\u0007íÕä\u0080\r\u001b~\u001c8êpø=a²±w×Ôj\u009c¦K©+\u0093jy±\u008aÛ\u009ePÈVn\u000eÆ«õ±«6ÚÍáZ\u0092\u0080UÔ\u0004M\u0010É\u009a3ïì·\u0015Cv\u0014½\u0088]OX\u001a\u009cÂ=y\u0098W\u009aýÃÉ9æ<õ\u009d¼tó¸ õo\u0019já\u001fý\u0085N\u0005Ì#`\u0080Ì=:¨\u0005¨3Æc+\u0004}!Ø\u0081\u0019\u0006\u0002\u0017_\u0094Rw©y:\u0016Ö\u009b\u0000=$¦1õ-±ûR,Ù(±g£\u008aCÈâ\u0084\u00007½í\u009a\u0089\u0081}\u0019\f\u007f*\u000eúÄ\u008a-p®\u0000\u0081H)1\u0018p\u008c\u0085´Á\r\u007f";
      int var6 = "Vu\u001d±Õ\u008f_\u0012|M¶8\u008fÝ¿\u009fáOýÂLFÄä~O\u0004£\u0017\u0084Ô\u0007»B=À\u0012Ì>\u0004\u0088\u0003\u0010\u0097\u0015 bÃS\u000eÓ$\u0099\u0019=@\u001e86\\Z\b\u0005ð\u001b\u0083\tZYàûgè\u0097x;\u0019\u0083\u0013§}\u0082\u0016µ!!+\u001dôúD\u0011¬4(L\u0016[¯\u000f¦r \u008f³]\u0098\u000eiÖm¬\"\u0010\u0006\u001bÞk\u0083ør(!Å\u0091öØ[å2É\u001d\rC*\u0015D\u0080_\u000f\u009dXVèW\u0013\u0089Û\u0001\u008e{Mìç|G\u0000\u0004°\u000fÂ×\"¾\u0097JNì¼\u0085<\u007fÓø§ý\u0094\u001f\u0015Áð\u00126<æ\u008d\u0003åZHXf\u00adÊî\u009dØ\u0007RÏ\u0013Ãós¡\u0006%\"\u0094ú¶V\u001f¦\u0099\u0003,\u0016<'dy\u0082Lé¹Û\u007f\u0089\u001eÄ[\u009a\u008a\u000bpæÜ®0é¼Fì\u0006?×ø\u000fÔè\u001fë\u000eªÞ#b\u0081¯\u00adûÖÆê>\u00155SSòh¿UÖ-\b×ªÆÿ£\u0096\u0006\u0016oÙfAt\u0004«@\u0085>\u0007O«£ýÁkD\u0004\"v/F\bTó³\u0087ý\u007fN¢&Ä?\u0005[\u0001\r¦h\n5\u000f\u009cU\u0087ìôýrÜP\u0094\u0097»]6¥\u0081y\u008bÅ<4\u0011Ë-ýÐ<\u0013r\u00041\u0098T\u001fÓVæI\u009cÇû\u0084-ßO\u001d\f\u0007íÕä\u0080\r\u001b~\u001c8êpø=a²±w×Ôj\u009c¦K©+\u0093jy±\u008aÛ\u009ePÈVn\u000eÆ«õ±«6ÚÍáZ\u0092\u0080UÔ\u0004M\u0010É\u009a3ïì·\u0015Cv\u0014½\u0088]OX\u001a\u009cÂ=y\u0098W\u009aýÃÉ9æ<õ\u009d¼tó¸ õo\u0019já\u001fý\u0085N\u0005Ì#`\u0080Ì=:¨\u0005¨3Æc+\u0004}!Ø\u0081\u0019\u0006\u0002\u0017_\u0094Rw©y:\u0016Ö\u009b\u0000=$¦1õ-±ûR,Ù(±g£\u008aCÈâ\u0084\u00007½í\u009a\u0089\u0081}\u0019\f\u007f*\u000eúÄ\u008a-p®\u0000\u0081H)1\u0018p\u008c\u0085´Á\r\u007f"
         .length();
      char var3 = 26;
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
                     case 0 -> 92;
                     case 1 -> 97;
                     case 2 -> 32;
                     case 3 -> 50;
                     case 4 -> 90;
                     case 5 -> 101;
                     default -> 20;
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
                     b = new String[34];
                     int var12 = 1320160205;
                     var10001 = -1320168683;
                     int var32 = (int)var0;
                     C = "Flowing";
                     int var13 = 1320160196;
                     var10001 = -1320165309;
                     int var33 = (int)var0;
                     Q = "Vanilla";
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

                  var4 = "Ê²\u0016Þ\u0007¥\u0004þ\bjÕ1";
                  var6 = "Ê²\u0016Þ\u0007¥\u0004þ\bjÕ1".length();
                  var3 = 4;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

}
