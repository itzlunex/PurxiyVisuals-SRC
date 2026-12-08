package dev.purxiy.features.chroma;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;

public final class ChromaModule extends FeatureModule {
   private static final int[] i;
   public final ModeSetting Z;
   public final dev.purxiy.core.setting.NumberSetting f;
   public final BooleanSetting p;
   public final dev.purxiy.core.setting.NumberSetting s;
   public final ModeSetting g;
   public final BooleanSetting L;
   public final BooleanSetting o;
   private static final String[] a;
   private static final String[] b;

   public ChromaModule() {
      super("chroma", "Chroma", "The world waits in grey, and colour blooms wherever you walk", "paintbrush");
      FeatureModule var3 = this.section("The grey world");
      this.Z = var3.mode("tone", "Tone", "The shade the world waits in", "Lilac", dev.purxiy.features.chroma.ChromaMode.names());
      this.f = this.number("hint", "Hint of colour", "How much colour the grey world keeps", 0.06, 0.0, 0.5, 0.01, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.p = this.bool("living", "Living colour", "Players, mobs and items keep their colour", true);
      FeatureModule var4 = this.section("Your brush");
      this.s = var4.number("brush", "Brush size", "How far colour blooms around you", 6.0, 3.0, 12.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      String[] var82 = new String[4];
      var82[0] = "30 s";
      var82[1] = "2 min";
      var82[2] = "10 min";
      var82[3] = "Forever";
      this.g = this.mode("memory", "Memory", "How long colour stays where you have been", "2 min", var82);
      this.L = this.bool("splashes", "Splashes", "Landings, hits and blasts splash colour", true);
      this.o = this.bool("others", "Other players", "Colour blooms where they walk too", false);
   }

   public int memorySeconds() {
      int var1 = this.g.index();
      return var1 >= 0 && var1 < i.length ? i[var1] : 120;
   }

   private void h() {
      ChromaMirrorCapture.onEnable();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/chroma.fsh",
               "shaders/core/chroma.vsh",
               "shaders/core/chroma_preview.fsh",
               "shaders/include/chroma.glsl",
               "shaders/include/chroma_common.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      ChromaMirrorCapture.install(this, var1);
      var1.own(ChromaMirrorCapture::uninstall);
      this.h();
      var1.own(ChromaPipeline::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(10, (var0, var1x, var2x, var3) -> ChromaMirrorCapture.beginFrame(var0, var1x, var2x)));
      var1.own(MixinListener_Y1.DEPTH.subscribe(10, ChromaMirrorCapture::keepDepth));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(10, ChromaMirrorCapture::render));
      var1.own(MixinListener_Y1.BLAST.subscribe(0, ChromaMirrorCapture::onBlast));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onActualAttack(ChromaMirrorCapture::onAttack));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new ChromaHelper_W(this);
   }
   static {
      String[] var5 = new String[39];
      int var3 = 0;
      String var2 = "@Ihº!²ízóeá°O¥Ã\u0099)\u00ad\"òóÉÊ+*?$\u0083ó:ám.¦ÿÍ\u0017\u0092\u00071\u0000\u0005â\u009cÚ\b\u0006È¸û\u0012sÖ\"Û\u0093lÐ\u001bï>ÃH·\u008d\u0087¤\u0092\u0007n!ÌçüJQ-oÝ1;nä\u009a3w \f\u0005w\u008eÞ=Ö\u0005\u0081EBFX\u001f\u0003@wªx R*Ï\u008b'(\u0098H\u009c\u008fò\u0003\u0003\u0090ºù·\u001eõ â\u0014\u008eáx\u0004\u0016CÜ\u008e\n´Ü\u0082w]¼Z÷×´\u0017T\u0012\u009dà%éù\u0003º®\u0089\u008cMÜ&\u001d¥Qé«ñÀ\u0007).B\u0098IX\rci\u0014®j\bÏr$N :Ö«\u0003.ñâaõïE`\u0018D\u0002\u0085jDHëÉ\u009fÌ;\u000e8\u0013×\u0084ê©T]\u0098áûiþ\u0092\u001bghû¯é\u0000`>\u0083\bôp\u008blâ±\u009d7p\u0083¸¾\u0002\u0096d\u0094n \u0019 ~\u0015\u008e\u0088îQy\nï\u0012\u0006U\u0016\u000fá\u0003\fà\u0097Ñu\u0007/\u0017fºb=l'\bµ;\u0088Û=18\u001d\nî6¡Fºf8º³\u008f\u0006\u0096 S8ÃÒ\ns»\u0002$\u0005µ\u0011À\u0096À\u0006_óÙ×Ôv\rò\u009d\u0086=¸ës¸Þ\u001f\u0095É-<Ú´\u008bpq*\"\u0086çzÀ´\u0087Hê(Bì\u00926ã\u0005Â.\u008d³\u0094¸<g§,§~ã\u0019Ù\u0000Ù0»\u0010º\u0093p-§fYM\u001a+¥\u0090øW\u009eTM\u000f\u0017È\u000e\u000ecW\u0099·\rso°´jÛÂý9Mz(\u0093°Y\u0004ØÊä\u001d\r=×\u0002Æé^\u0096®6&M^|$\u0001\u0012}CåVøTËç\u0091!°WËêZ²j|\u0004ô\u0095°ø\u0089;=¤\u0004> 8\u0018Y\u0094\u0006Úg\u009dé¿©\u001cñ§î\u0012Ùa \u0000Ç£æ\u0086,r\u0016þB\u0092®ü\u00ad÷¾¬Cñs\u0093'ÐnÚG/\u0001!ÝxímNÓ\u0019\u008d¤\u0090\u001e/&J¦ \u0086É´8%[@\u0092\u008eÑ¸\u0096YÄÔË\u0006mÌ»0\u0098\u008a\u0006\u0099ØÏ\u0095\u0091þ)û\u0007/Ûs03; Èü\u0005\u0001Iq\u0098l3²Y\u0090\u0091S¹¿ÈûG»\u0019P\u001f¸7\u0094\u0094\"\u009a\nyÞ\u0005Ñ Hú\u0019\u0005åÀ~\u009eó\u0007\\Q\u001cnw\u000eÃ\u000eà\u0000X\u00936\u0088c\u009e^ó\u000b-\u009a²\u0004*\u009c\u009e×";
      int var4 = "@Ihº!²ízóeá°O¥Ã\u0099)\u00ad\"òóÉÊ+*?$\u0083ó:ám.¦ÿÍ\u0017\u0092\u00071\u0000\u0005â\u009cÚ\b\u0006È¸û\u0012sÖ\"Û\u0093lÐ\u001bï>ÃH·\u008d\u0087¤\u0092\u0007n!ÌçüJQ-oÝ1;nä\u009a3w \f\u0005w\u008eÞ=Ö\u0005\u0081EBFX\u001f\u0003@wªx R*Ï\u008b'(\u0098H\u009c\u008fò\u0003\u0003\u0090ºù·\u001eõ â\u0014\u008eáx\u0004\u0016CÜ\u008e\n´Ü\u0082w]¼Z÷×´\u0017T\u0012\u009dà%éù\u0003º®\u0089\u008cMÜ&\u001d¥Qé«ñÀ\u0007).B\u0098IX\rci\u0014®j\bÏr$N :Ö«\u0003.ñâaõïE`\u0018D\u0002\u0085jDHëÉ\u009fÌ;\u000e8\u0013×\u0084ê©T]\u0098áûiþ\u0092\u001bghû¯é\u0000`>\u0083\bôp\u008blâ±\u009d7p\u0083¸¾\u0002\u0096d\u0094n \u0019 ~\u0015\u008e\u0088îQy\nï\u0012\u0006U\u0016\u000fá\u0003\fà\u0097Ñu\u0007/\u0017fºb=l'\bµ;\u0088Û=18\u001d\nî6¡Fºf8º³\u008f\u0006\u0096 S8ÃÒ\ns»\u0002$\u0005µ\u0011À\u0096À\u0006_óÙ×Ôv\rò\u009d\u0086=¸ës¸Þ\u001f\u0095É-<Ú´\u008bpq*\"\u0086çzÀ´\u0087Hê(Bì\u00926ã\u0005Â.\u008d³\u0094¸<g§,§~ã\u0019Ù\u0000Ù0»\u0010º\u0093p-§fYM\u001a+¥\u0090øW\u009eTM\u000f\u0017È\u000e\u000ecW\u0099·\rso°´jÛÂý9Mz(\u0093°Y\u0004ØÊä\u001d\r=×\u0002Æé^\u0096®6&M^|$\u0001\u0012}CåVøTËç\u0091!°WËêZ²j|\u0004ô\u0095°ø\u0089;=¤\u0004> 8\u0018Y\u0094\u0006Úg\u009dé¿©\u001cñ§î\u0012Ùa \u0000Ç£æ\u0086,r\u0016þB\u0092®ü\u00ad÷¾¬Cñs\u0093'ÐnÚG/\u0001!ÝxímNÓ\u0019\u008d¤\u0090\u001e/&J¦ \u0086É´8%[@\u0092\u008eÑ¸\u0096YÄÔË\u0006mÌ»0\u0098\u008a\u0006\u0099ØÏ\u0095\u0091þ)û\u0007/Ûs03; Èü\u0005\u0001Iq\u0098l3²Y\u0090\u0091S¹¿ÈûG»\u0019P\u001f¸7\u0094\u0094\"\u009a\nyÞ\u0005Ñ Hú\u0019\u0005åÀ~\u009eó\u0007\\Q\u001cnw\u000eÃ\u000eà\u0000X\u00936\u0088c\u009e^ó\u000b-\u009a²\u0004*\u009c\u009e×"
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
                     case 0 -> 97;
                     case 1 -> 94;
                     case 2 -> 71;
                     case 3 -> 104;
                     case 4 -> 86;
                     case 5 -> 98;
                     default -> 45;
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

                  var2 = "²§LH¥C+S\u0006ûN#1\u0097ç";
                  var4 = "²§LH¥C+S\u0006ûN#1\u0097ç".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }

                     a = var5;
                     b = new String[39];
                     i = new int[]{30, 120, 600, 0};
                     
                     }

}
