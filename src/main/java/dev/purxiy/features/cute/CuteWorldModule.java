package dev.purxiy.features.cute;

import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_V;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y9;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_10042;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_583;

public final class CuteWorldModule extends FeatureModule {
   public final dev.purxiy.core.setting.BooleanSetting f;
   public final dev.purxiy.core.setting.BooleanSetting e;
   public final ModeSetting w;
   public final dev.purxiy.core.setting.BooleanSetting n;
   public final dev.purxiy.core.setting.BooleanSetting h;
   public final dev.purxiy.core.setting.NumberSetting g;
   public final dev.purxiy.core.setting.BooleanSetting L;
   public final ModeSetting O;
   public final dev.purxiy.core.setting.BooleanSetting N;
   public final dev.purxiy.core.setting.NumberSetting R;
   private static final String[] a;
   private static final String[] b;

   public CuteWorldModule() {
      super("cute_world", "Cute World", "Sparkling eyes, rosy cheeks and a world full of little smiles", "heart");
      this.section("Little faces");
      this.f = this.bool("players", "Player faces", "Give each player's own skin a cute expression", true);
      this.e = this.bool("mobs", "Mob faces", "Cute creatures, from creepers to cows", true);
      String[] var104 = new String[3];
      var104[0] = "Sparkle";
      var104[1] = "Happy";
      var104[2] = "Sleepy";
      this.w = this.mode("expression", "Expression", "Choose their little personality", "Sparkle", var104);
      this.n = this.bool("blush", "Rosy cheeks", "A soft touch of pink beneath the eyes", true);
      this.h = this.bool("adapt", "Read skin colours", "Use the face's own skin tone and eye colour; keep hair and clothes", true);
      this.g = this.number("softness", "Plush colours", "Soften mob textures into pastels", 0.3, 0.0, 0.7, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.section("A softer world");
      this.L = this.bool("scenery", "Pastel scenery", "Candy-coloured leaves, soft grass, water, sky and clouds", true);
      String[] var111 = new String[3];
      var111[0] = "Sakura";
      var111[1] = "Peach";
      var111[2] = "Lavender";
      this.O = this.mode("palette", "Palette", "The colours of your little world", "Sakura", var111);
      this.section("A little love");
      this.N = this.bool("hearts", "Hearts & sparkles", "Occasional hearts over creatures and sparkles in the air", true);
      this.R = this.number("amount", "Sprinkles", "How often little hearts and sparkles appear", 0.5, 0.1, 1.0, 0.1, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.R.visibleWhen(this.N::get);
      this.O.visibleWhen(this.L::get);
      this.g.visibleWhen(this.e::get);
      this.h.visibleWhen(this.f::get);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(RenderBridge.acquire(this.id()));
      dev.purxiy.features.cute.CuteLeaves.install(this, var1);
      var1.own(CuteLeaves::uninstall);
      var1.own(MixinListener_V.install(new MixinListener_V.i() {
         @Override
         public void tick(class_310 var1) {
            dev.purxiy.features.cute.CuteLeaves.tick(var1);
         }

         @Override
         public int nature(int var1, String var2) {
            return dev.purxiy.features.cute.CuteLeaves.nature(var1, var2);
         }
      }));
      var1.own(MixinListener_Y9.install(new MixinListener_Y9.l() {
         @Override
         public boolean applies(class_10042 var1) {
            return CuteISO88591.applies(var1);
         }

         @Override
         public class_2960 texture(class_2960 var1, class_10042 var2, class_583<?> var3) {
            return CuteISO88591.texture(var1, var2, var3);
         }

         @Override
         public void clear() {
            CuteISO88591.clear();
         }
      }));
      var1.own(ModuleListener_T.onTick(CuteLeaves::tick));
   }
   static {
      String[] var5 = new String[64];
      int var3 = 0;
      String var2 = "ñ\r)oÊ\u000e@ç^ëì\u0013b\u008c<\u0096\u0090edÄ\u0011«\u0088@à9\u001fXñú\u0016ÃÕ\u0083g\u0082\u0085´\b\u0004\u009e·yn(-Ù\u0006z©!Ü\u0094¬\u0005Ô¥ÒS?\fIP^Î¿e.\u0090\u0019\u0097WÒ\u000bå]\u009b\f\u0012,>\u0089^ß-\tÓ\u0015}é¡\u008aËTr\u0004\u0000gîA\u001fIÉ!o\u0089\u0092<\u0089Râ\u001a»¿\u0017Üîç\u0017?»nPXü\u0004°ûé=1Ö\n\n\u009fv\u00117\u0004\r\rÖµ=s\u0001zp5Æù1\u0085é\u0002<t\u0092\rö6ÉÕZ·\u0018#%8Z%]¾x²Ð\u0083\u0086zý=\u001d£>b¦ìú\u0010\u008d\u001c\u008buZ¢7\u009e%\u008a.~(/x+\u0006ü¡\u008fì\u0014µB\u0000uÖÏ;-È\u0086/ÙpO¾cR\u0087U@O@\u0096\u001a#kïzñ\u0098Û\"}1p3c¬\u0083sgQ\u0099\u008e¥¨ä~\u00814¹\t¸(Gf\u0014¡®\u0084\u001aGW\u0010O\u008eï\u008b\n\u00966\u0003\u009f'$n\u0096&´%ø[I|\u000eá{Ô½Y\nÄö¢úoÉüu(\u001d\u0007{ì\u009f\u0003Öuf&Ì\u0007\u0080Ô}P\u0013\u0007\u0007ê¾)\u001e\u0000l\r±Ù\u007f*&íbD\u0014a\u0095çÍ\u0011Ì*õ¢Û\u0083\u0091-¯xý/+óS\u0084´\u0007±U\"ú>\u0097\u0094\r2p%ÀK½_\u009a\u0011òêòm\t¡\u0085þNË\u0014\u0080Ìõ8YO¢ÛtÇÌ´ã\u0015MwpÚÓûyù\u0001õ÷\u0012\u008eQÛ\u001c¾\u000e\u0089ÐÃ\tÍÅÃ÷b)D\u0005\u001c¶µ,h0%Ôð+Ë¶`\"ÙK-\u00adÈ dÀ¸mÛ\u0011\u0018k\u0017êJ\u0013ôÀ\u008d§[\u0097áÒ I<ÙÓ\u009fç\u0091ñ\u0015\u0018HÉÌÌÀÞÏQëÁ\u001b\fW\\\u0017ç(ûô¶BS<J\n~S:3\u0000±\u008a$ºâ\u0005È5ybJ\u0007MÃ½(ÍÍê8©ù<J\u0001\u0014%\u0003^Á\u0003\u0094FúGBå\u0094_\"\u0010Ç¦nÃê\u0016ç93\u0081uR\u0007GX4ªò\u0081#\u001cØU3Ð\rÈ¸ü\u0005\u009b\u009c»íï\u0005'w\u0093\u0018\u000b\u0005Ì\u008aä0Ç\u0006*ö\r9Äð%¯væ,Z·-úa®H\u0001/_fOOãpµ\u009cs\\H\u008eìå¡`±)!£]\u000fµ\u0089\u0007 \u0089 \fôÈ\u001e\b¨\u001eê·×Ã\f\u0084\n\u00854£dò\u008a%øÓ\u000b\u0007#Ä7\\\u00927Ø \u009b#`Î\u009fÕ*\u0012\u0097¬\f\u0093XÀÐ\u0083Þ\u0092È#]H\u0002\u0089Æ\u009f\u0005Îÿ8%á\u0007³\u008f\f\u0085H\u0095¦\u0006\u009e\u0094Íö\u0091ü\u0006Ùæ%¸\u008c5\u000e\u0088\u0006t¥ªº\u008c£O@ÔøÓ\u009f";
      int var4 = "ñ\r)oÊ\u000e@ç^ëì\u0013b\u008c<\u0096\u0090edÄ\u0011«\u0088@à9\u001fXñú\u0016ÃÕ\u0083g\u0082\u0085´\b\u0004\u009e·yn(-Ù\u0006z©!Ü\u0094¬\u0005Ô¥ÒS?\fIP^Î¿e.\u0090\u0019\u0097WÒ\u000bå]\u009b\f\u0012,>\u0089^ß-\tÓ\u0015}é¡\u008aËTr\u0004\u0000gîA\u001fIÉ!o\u0089\u0092<\u0089Râ\u001a»¿\u0017Üîç\u0017?»nPXü\u0004°ûé=1Ö\n\n\u009fv\u00117\u0004\r\rÖµ=s\u0001zp5Æù1\u0085é\u0002<t\u0092\rö6ÉÕZ·\u0018#%8Z%]¾x²Ð\u0083\u0086zý=\u001d£>b¦ìú\u0010\u008d\u001c\u008buZ¢7\u009e%\u008a.~(/x+\u0006ü¡\u008fì\u0014µB\u0000uÖÏ;-È\u0086/ÙpO¾cR\u0087U@O@\u0096\u001a#kïzñ\u0098Û\"}1p3c¬\u0083sgQ\u0099\u008e¥¨ä~\u00814¹\t¸(Gf\u0014¡®\u0084\u001aGW\u0010O\u008eï\u008b\n\u00966\u0003\u009f'$n\u0096&´%ø[I|\u000eá{Ô½Y\nÄö¢úoÉüu(\u001d\u0007{ì\u009f\u0003Öuf&Ì\u0007\u0080Ô}P\u0013\u0007\u0007ê¾)\u001e\u0000l\r±Ù\u007f*&íbD\u0014a\u0095çÍ\u0011Ì*õ¢Û\u0083\u0091-¯xý/+óS\u0084´\u0007±U\"ú>\u0097\u0094\r2p%ÀK½_\u009a\u0011òêòm\t¡\u0085þNË\u0014\u0080Ìõ8YO¢ÛtÇÌ´ã\u0015MwpÚÓûyù\u0001õ÷\u0012\u008eQÛ\u001c¾\u000e\u0089ÐÃ\tÍÅÃ÷b)D\u0005\u001c¶µ,h0%Ôð+Ë¶`\"ÙK-\u00adÈ dÀ¸mÛ\u0011\u0018k\u0017êJ\u0013ôÀ\u008d§[\u0097áÒ I<ÙÓ\u009fç\u0091ñ\u0015\u0018HÉÌÌÀÞÏQëÁ\u001b\fW\\\u0017ç(ûô¶BS<J\n~S:3\u0000±\u008a$ºâ\u0005È5ybJ\u0007MÃ½(ÍÍê8©ù<J\u0001\u0014%\u0003^Á\u0003\u0094FúGBå\u0094_\"\u0010Ç¦nÃê\u0016ç93\u0081uR\u0007GX4ªò\u0081#\u001cØU3Ð\rÈ¸ü\u0005\u009b\u009c»íï\u0005'w\u0093\u0018\u000b\u0005Ì\u008aä0Ç\u0006*ö\r9Äð%¯væ,Z·-úa®H\u0001/_fOOãpµ\u009cs\\H\u008eìå¡`±)!£]\u000fµ\u0089\u0007 \u0089 \fôÈ\u001e\b¨\u001eê·×Ã\f\u0084\n\u00854£dò\u008a%øÓ\u000b\u0007#Ä7\\\u00927Ø \u009b#`Î\u009fÕ*\u0012\u0097¬\f\u0093XÀÐ\u0083Þ\u0092È#]H\u0002\u0089Æ\u009f\u0005Îÿ8%á\u0007³\u008f\f\u0085H\u0095¦\u0006\u009e\u0094Íö\u0091ü\u0006Ùæ%¸\u008c5\u000e\u0088\u0006t¥ªº\u008c£O@ÔøÓ\u009f"
         .length();
      char var1 = 5;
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
                     case 0 -> 41;
                     case 1 -> 90;
                     case 2 -> 105;
                     case 3 -> 23;
                     case 4 -> 113;
                     case 5 -> 122;
                     default -> 30;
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
                     a = var5;
                     b = new String[64];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[64];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "½iÍÓ\u0013 ¤½\u0099\u0012 S\u0019jÓK÷\u0094ã\u000e÷\u009e(E%¾\u0015d_AÛx\u0001Çs\f\u001e±ËWúÅ\u0082 Ì¶nÏ;*4Î\u008be\u0085ìZï\u008f·ö\u0089rR.aÉPóÉ'·É\u0084\u009b\u0094";
                  var4 = "½iÍÓ\u0013 ¤½\u0099\u0012 S\u0019jÓK÷\u0094ã\u000e÷\u009e(E%¾\u0015d_AÛx\u0001Çs\f\u001e±ËWúÅ\u0082 Ì¶nÏ;*4Î\u008be\u0085ìZï\u008f·ö\u0089rR.aÉPóÉ'·É\u0084\u009b\u0094"
                     .length();
                  var1 = '+';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
