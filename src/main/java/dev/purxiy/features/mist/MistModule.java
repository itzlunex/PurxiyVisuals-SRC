package dev.purxiy.features.mist;

import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;

public final class MistModule extends FeatureModule {
   public final ModeSetting P;
   public final dev.purxiy.core.setting.NumberSetting U;
   public final dev.purxiy.core.setting.NumberSetting l;
   public final dev.purxiy.core.setting.NumberSetting E;
   public final dev.purxiy.core.setting.NumberSetting H;
   public final dev.purxiy.core.setting.NumberSetting I;
   public final dev.purxiy.core.setting.NumberSetting Y;
   public final dev.purxiy.core.setting.BooleanSetting e;
   private static final String[] a;
   private static final String[] b;

   public MistModule() {
      super("mist", "Mist", "Soft autumn mist that hangs low in the world", "cloud-fog");
      FeatureModule var3 = this.section("Mist");
      this.P = var3.mode("palette", "Colour", "The colour of the mist", MistHelper_R.Q.C, MistHelper_R.names());
      this.U = this.number("density", "Density", "How thick the mist hangs; less lets you see further", 0.5, 0.1, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.l = this.number("height", "Height", "How high the mist rises above the ground", 10.0, 3.0, 32.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      this.E = this.number("clear", "Clear around you", "How far around you the air stays clear", 6.0, 0.0, 24.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      this.H = this.number("drift", "Drift", "How fast the banks of mist roll by; at 0 they hang still", 1.0, 0.0, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      FeatureModule var4 = this.section("Light");
      this.I = var4.number("rays", "Sun rays", "Warm light through the mist, in beams between the trees", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.Y = this.number(
         "lanterns", "Lantern glow", "Torches, lanterns and fire glow softly in the mist at night", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT
      );
      this.e = this.bool("creatures", "See players", "Players and mobs show clearly through the mist", true);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/mist.fsh",
               "shaders/core/mist.vsh",
               "shaders/core/mist_blur.fsh",
               "shaders/core/mist_march.fsh",
               "shaders/core/mist_prep.fsh",
               "shaders/core/mist_preview.fsh",
               "shaders/include/mist.glsl",
               "shaders/include/mist_field.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      MistMirrorCapture.install(this, var1);
      var1.own(MistMirrorCapture::uninstall);
      var1.own(MistPipeline::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(20, (var0, var1x, var2x, var3) -> MistMirrorCapture.beginFrame(var0, var1x, var2x)));
      var1.own(MixinListener_Y1.DEPTH.subscribe(20, MistMirrorCapture::keepDepth));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(20, MistMirrorCapture::render));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new MistHelper_Q(this);
   }
   static {
      String[] var5 = new String[40];
      int var3 = 0;
      String var2 = "J}âà\u0007¸\u008b\u00ad´\u008caª\u0019\u0010÷f\u0080\u0017\u0014^\u0081\u0017\u008cº\u00ad³6Ø©§é´\u0093£ÿ[\u001f\u0099\u000bXUO<£Qm¢-h`\bÂç\u0017xÀÔ[´\u0006´N\u0082\u0018\u008fb\u0015ÝÃß\u0006 Ä¸\u009bÁÎ:ÍÊ\u001bêxuCÑnì\u0007\u001f*}\u0080\u0096çé\u0004\u008f1~i\u0006\u0081©\u0000äßý\u0004\u0010ê\u008d\u0012\u0015\u00118Fy\u0013+Þf\rq£:ùå\u008c§¹¸X\u0011Ï\u001b\\¶ï¨&\u0011x!Ù\u00999'ªFæÓôGú£ëJ\u0081pLeÕ;\u0005¡\u0014ª%¡´Á\u0003åZÀìØ\u0005\u0014÷~q\u001b\u0001ð\u0006Kg»nß\u0095·<+\u009e°®ð»\u0085É|íízYÈ\u0011Nñ|\u001e\u001a@l\u0096\u0087\u0099$·c\u0007g&æ\u0093ºQÎ\u0007YJ{w\u001e\u0099¹\u001a(Ëa\u0007÷äB\u009f\u009eNÑÝ·\u0019E8\u0080:{\u00012£\u001b6\u0084÷3Ö¦ô\t\u0080ó\u0085h7:ëø|\\;nÌ\u0082W\\©\u0090·Ú9\u0095\u0089õ³¬S\u009bØx§Å8ë[,]ÂÃ\u0019Ï\rÒ\u0090\b\u009d¾\u0005÷6D\u0095\u0084\t\u008c3ãD2.Èkþ\fì\u0091.tð\u0098¿\u001f\u009b³è\u0013\tÛ8\u0003ìuõ&I¡.RÈiþöeb \u0098FE¸³ZÄ\u0012\u008eSn\u0086Ùbi\u001c8ð\"9\u0011N\u0018úxË@\u008c\u0013\"\fû\u0080<¤b?\u0003\u0007!\u009ct\u00adÿÂ\u0085\u0005Ä\u0098\u00016ã\u0006 ZKÙ\u000eU\u0004\\\u0097Ö³,L\u0093Îû zCfnC\u0007{°$µ\u001c\u0093rÍK®\u0014ïß\u0089\"\u007fé\u008eÞ_\u0006è\u0014\u007fE\u000b/[¨¾ø)ï\u001aà/x\u009bÔw&í\u0012\u0000@\u0014\u0085 \u0003\u001fHÞp\u0083\u0013,-\u0085B\u0081\u0010\u009fì¥bü¿Ä±\u0012gÑ '\u0083¿û7\u0081dçÓ\u0013H)\u009f¡\u0014\u000eÿ\u0013qxÏò5\u0006)\u008aª¼é¥}\u001a\u0098\u0089{ct^Q\u0082\u009eÆ+Ø×ßBt\u001c1\u0015\u0002pÙ[.%%\u000e\u0080\u001dj½)Éþ=c¤º)U1'\u0084W\u008bÂL!Ñ9`/É©-T;X8\u009bC]µ§m+\u0084ð\u0006-¬~8\u009aïmRx¦Kf\u0006\u0099\fð\"\u0090\u001fê\u0015ãÒ¿I\u0091¼z\u0085v*\u008a\u0019f'Z)\u0090((.åê;UI\u001f:g#\u0092¿VKÉµ\u0085î\u008c9\u0012\u0089-\u008dyñ\u0081z¼:@\u0010VSCý8*\u0005S¡\u0018ËK\u0005ý0\u0002#\u0083&\u001aKm´¡MêÔ¨ÔH {½ü\u008eÌ\u008dÈ\u0080S\u009f\u0087CÂ¤¢Ý\u0014o\u0019¬¦u\u009aÔ{9(_>Å\u001aº\u0090S.iÌ\u001eõ\u0018\u001c^\u0098ãQ\u0007ù©\u000eó0}³\u0013(\u00955\u0017\u0095\u008eiykc<ÿË";
      int var4 = "J}âà\u0007¸\u008b\u00ad´\u008caª\u0019\u0010÷f\u0080\u0017\u0014^\u0081\u0017\u008cº\u00ad³6Ø©§é´\u0093£ÿ[\u001f\u0099\u000bXUO<£Qm¢-h`\bÂç\u0017xÀÔ[´\u0006´N\u0082\u0018\u008fb\u0015ÝÃß\u0006 Ä¸\u009bÁÎ:ÍÊ\u001bêxuCÑnì\u0007\u001f*}\u0080\u0096çé\u0004\u008f1~i\u0006\u0081©\u0000äßý\u0004\u0010ê\u008d\u0012\u0015\u00118Fy\u0013+Þf\rq£:ùå\u008c§¹¸X\u0011Ï\u001b\\¶ï¨&\u0011x!Ù\u00999'ªFæÓôGú£ëJ\u0081pLeÕ;\u0005¡\u0014ª%¡´Á\u0003åZÀìØ\u0005\u0014÷~q\u001b\u0001ð\u0006Kg»nß\u0095·<+\u009e°®ð»\u0085É|íízYÈ\u0011Nñ|\u001e\u001a@l\u0096\u0087\u0099$·c\u0007g&æ\u0093ºQÎ\u0007YJ{w\u001e\u0099¹\u001a(Ëa\u0007÷äB\u009f\u009eNÑÝ·\u0019E8\u0080:{\u00012£\u001b6\u0084÷3Ö¦ô\t\u0080ó\u0085h7:ëø|\\;nÌ\u0082W\\©\u0090·Ú9\u0095\u0089õ³¬S\u009bØx§Å8ë[,]ÂÃ\u0019Ï\rÒ\u0090\b\u009d¾\u0005÷6D\u0095\u0084\t\u008c3ãD2.Èkþ\fì\u0091.tð\u0098¿\u001f\u009b³è\u0013\tÛ8\u0003ìuõ&I¡.RÈiþöeb \u0098FE¸³ZÄ\u0012\u008eSn\u0086Ùbi\u001c8ð\"9\u0011N\u0018úxË@\u008c\u0013\"\fû\u0080<¤b?\u0003\u0007!\u009ct\u00adÿÂ\u0085\u0005Ä\u0098\u00016ã\u0006 ZKÙ\u000eU\u0004\\\u0097Ö³,L\u0093Îû zCfnC\u0007{°$µ\u001c\u0093rÍK®\u0014ïß\u0089\"\u007fé\u008eÞ_\u0006è\u0014\u007fE\u000b/[¨¾ø)ï\u001aà/x\u009bÔw&í\u0012\u0000@\u0014\u0085 \u0003\u001fHÞp\u0083\u0013,-\u0085B\u0081\u0010\u009fì¥bü¿Ä±\u0012gÑ '\u0083¿û7\u0081dçÓ\u0013H)\u009f¡\u0014\u000eÿ\u0013qxÏò5\u0006)\u008aª¼é¥}\u001a\u0098\u0089{ct^Q\u0082\u009eÆ+Ø×ßBt\u001c1\u0015\u0002pÙ[.%%\u000e\u0080\u001dj½)Éþ=c¤º)U1'\u0084W\u008bÂL!Ñ9`/É©-T;X8\u009bC]µ§m+\u0084ð\u0006-¬~8\u009aïmRx¦Kf\u0006\u0099\fð\"\u0090\u001fê\u0015ãÒ¿I\u0091¼z\u0085v*\u008a\u0019f'Z)\u0090((.åê;UI\u001f:g#\u0092¿VKÉµ\u0085î\u008c9\u0012\u0089-\u008dyñ\u0081z¼:@\u0010VSCý8*\u0005S¡\u0018ËK\u0005ý0\u0002#\u0083&\u001aKm´¡MêÔ¨ÔH {½ü\u008eÌ\u008dÈ\u0080S\u009f\u0087CÂ¤¢Ý\u0014o\u0019¬¦u\u009aÔ{9(_>Å\u001aº\u0090S.iÌ\u001eõ\u0018\u001c^\u0098ãQ\u0007ù©\u000eó0}³\u0013(\u00955\u0017\u0095\u008eiykc<ÿË"
         .length();
      char var1 = 4;
      int var8 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var8, var8 + var1);
         int var10001 = -1;

         while (true) {
            char[] var20;
            label47: {
               char[] var11 = var10000.toCharArray();
               int var10003 = var11.length;
               int var6 = 0;
               var20 = var11;
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 58;
                     case 1 -> 8;
                     case 2 -> 95;
                     case 3 -> 126;
                     case 4 -> 24;
                     case 5 -> 81;
                     default -> 5;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var28 = var20;
                     var10004 = var6;
                  }
               }
            }

            String var35 = new String(var20).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "?ÆDâÑ\u0089_Ì×q~\u008e\u0013u¬J\u0012s\u0015½\u0017\u0097\bÞmLë¼k62";
                  var4 = "?ÆDâÑ\u0089_Ì×q~\u008e\u0013u¬J\u0012s\u0015½\u0017\u0097\bÞmLë¼k62".length();
                  var1 = 22;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }

                     a = var5;
                     b = new String[40];
                     
                     }

}
