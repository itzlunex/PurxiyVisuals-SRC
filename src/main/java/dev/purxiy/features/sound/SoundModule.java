package dev.purxiy.features.sound;

import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.prefs.PrefsHelper_G;

public final class SoundModule extends PrefsHelper_G {
   public final BooleanSetting F;
   public final NumberSetting A;
   public final BooleanSetting N;
   public final BooleanSetting Z;
   public final BooleanSetting J;
   private static final String[] a;
   private static final String[] b;

   public SoundModule() {
      super("sound", "Sound", "Volume and which sounds you hear", "volume-2");
      this.F = this.bool("enabled", "Interface sounds", "Soft sounds for every interaction", true);
      this.A = this.number("volume", "Volume", null, 0.6, 0.0, 1.0, 0.01, NumberSetting.a.PERCENT);
      this.N = this.bool("hover", "Hover ticks", "A faint tick when your cursor finds something", true);
      this.Z = this.bool("ticks", "Slider & typing ticks", "Tiny detents while dragging and typing", true);
      this.J = this.bool("transitions", "Transitions", "Opening, closing and panel sounds", true);
      this.A.visibleWhen(this.F::enabled);
      this.N.visibleWhen(this.F::enabled);
      this.Z.visibleWhen(this.F::enabled);
      this.J.visibleWhen(this.F::enabled);
   }

   @Override
   protected AutoCloseable apply(ModuleContext var1) {
      return var1.own(SoundPlays.install(this, var1));
   }
   static {
      String[] var5 = new String[18];
      int var3 = 0;
      String var2 = "(%ÓÔ.*ZO\u001a\u008e\u0090\u0006JKÐ¼üS&Þ\u001b&|-Ç\u0012C*±Ú\u008cû\r\u0014\u0095Æ±sáÎ\u0092F5\b)XPÆ\u0084¼1a\u0001P8Þi\u000b\u009a]¡Û`Ë\u0093s#\t·\u0006£ÜÉNß\r!\u008a>C\u0013\u0088\u0091¬}½]E\t©\u009cÊõMÎoi«\u0016\u008eÅÃ\u0014\u008aÜ)f\u000e{\u0081\u0007\u008bó\u0094\u009dÙ\u0082H\u0005\rÜ\u0084UE\u0015É«$ÒÏºæj\u001c\u0096ü2Ú _SY\u0005Øõ\u0091\u0010¨=LCk½ÆY4I\u001e\bÑ\u001b¢w\u0005\u0098¨MÐ\t\u0005\u0014ÅVµÜ!à=\u0092\u0095\u0098\u0005Æ\b·\u0086\u009cÚ{F;/©-\u0015ö×a{qe\u008b?\u0015\u008b\u000eÐ\\ \b\"óÝ«]±°ê-\u009b}1È\u008f@7¬¬\u0095.÷\u0090yy\u0017i)\u009d\u0014fUó¸\r\u0000s¥&ÒÓ5Ôü¼p=\bõ\u008cpÆº\u00179\u000b¢?.\"e×\u0012\u0090\u001fp½";
      int var4 = "(%ÓÔ.*ZO\u001a\u008e\u0090\u0006JKÐ¼üS&Þ\u001b&|-Ç\u0012C*±Ú\u008cû\r\u0014\u0095Æ±sáÎ\u0092F5\b)XPÆ\u0084¼1a\u0001P8Þi\u000b\u009a]¡Û`Ë\u0093s#\t·\u0006£ÜÉNß\r!\u008a>C\u0013\u0088\u0091¬}½]E\t©\u009cÊõMÎoi«\u0016\u008eÅÃ\u0014\u008aÜ)f\u000e{\u0081\u0007\u008bó\u0094\u009dÙ\u0082H\u0005\rÜ\u0084UE\u0015É«$ÒÏºæj\u001c\u0096ü2Ú _SY\u0005Øõ\u0091\u0010¨=LCk½ÆY4I\u001e\bÑ\u001b¢w\u0005\u0098¨MÐ\t\u0005\u0014ÅVµÜ!à=\u0092\u0095\u0098\u0005Æ\b·\u0086\u009cÚ{F;/©-\u0015ö×a{qe\u008b?\u0015\u008b\u000eÐ\\ \b\"óÝ«]±°ê-\u009b}1È\u008f@7¬¬\u0095.÷\u0090yy\u0017i)\u009d\u0014fUó¸\r\u0000s¥&ÒÓ5Ôü¼p=\bõ\u008cpÆº\u00179\u000b¢?.\"e×\u0012\u0090\u001fp½"
         .length();
      char var1 = 11;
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
                     case 1 -> 3;
                     case 2 -> 97;
                     case 3 -> 66;
                     case 4 -> 70;
                     case 5 -> 50;
                     default -> 62;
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
                     b = new String[18];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[18];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "¶³×¸/ \nkü¸yÓ9õ©Ú\u0094®¤Óµ\u0092Ôf»ÞmC¹íq\u009cwÇz}\u00066";
                  var4 = "¶³×¸/ \nkü¸yÓ9õ©Ú\u0094®¤Óµ\u0092Ôf»ÞmC¹íq\u009cwÇz}\u00066".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
