package dev.purxiy.features.afterglow;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_YE;
import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import dev.purxiy.loader.fabric.bridge.MixinOwnedSoundIdentity;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_11658;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_898;
import net.minecraft.class_9909;
import net.minecraft.class_9960;
import net.minecraft.class_10017.class_11680;
import javax.annotation.Nullable;

public final class AfterglowModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public static final String X;
   public static final String I;
   public static final String Y;
   public final dev.purxiy.core.setting.ModeSetting Z;
   public final dev.purxiy.core.setting.ModeSetting b;
   public final dev.purxiy.core.setting.ColorSetting r;
   public final dev.purxiy.core.setting.ModeSetting H;
   public final BooleanSetting h;
   public final dev.purxiy.core.setting.NumberSetting g;
   public final dev.purxiy.core.setting.NumberSetting W;
   public final dev.purxiy.core.setting.NumberSetting s;
   public final BooleanSetting w;
   public final BooleanSetting D;
   private static final String[] a;
   private static final String[] c;

   public AfterglowModule() {
      super("afterglow", "Afterglow", "The fallen dissolve into drifting light", "ghost");
      long var1 = 21533601055513L;
      long var3 = var1 ^ 63271730682909L;
      this.Z = this.mode("style", "Style", "The light they dissolve into", "Motes", dev.purxiy.features.afterglow.AfterglowHelper_B.names());
      this.b = this.mode("palette", "Palette", "The colours of the light", "Accent", AfterglowCustom.names()).renamed(AfterglowCustom.n);
      this.r = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      String[] var101 = new String[3];
      var101[0] = "Everyone";
      var101[1] = "Players & monsters";
      var101[2] = "Players";
      this.H = this.mode("who", "Who", "Whose fall turns to light", "Everyone", var101);
      this.h = this.bool("yours", "Only your kills", "Only what you defeat yourself dissolves", false);
      this.g = this.number("speed", "Speed", "How fast they dissolve", 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.W = this.number("amount", "Light", "How much light they release", 1.0, 0.0, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.s = this.number("glow", "Glow", "The burning edge and the light it sheds", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.w = this.bool("fall", "Fall over", "Topple over as in vanilla while they dissolve", false);
      this.D = this.bool("sound", "Sound", "A soft shimmer where they dissolve", true);
      this.r.visibleWhen(() -> this.b.is(a(934004820 + 31533, 934004820 + (char)-27107, (int)var3)));
   }

   @Nullable
   @Override
   public ScreenListener_T studio() {
      return dev.purxiy.features.afterglow.AfterglowPlay.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 136841198820605L;
      var1.own(MixinVisualAssetSizeLimit.install(var1, List.of("assets/purxiy/sounds/world/afterglow.ogg")));
      var1.own(MixinOwnedSoundIdentity.install(var1, "assets/purxiy/sound-events-afterglow.json"));
      var1.own(MixinSHA256.install(var1, List.of("shaders/core/afterglow.fsh", "shaders/core/afterglow.vsh", "shaders/include/afterglow.glsl")));
      var1.own(RenderBridge.acquire(this.id()));
      AfterglowSounds2.install(this, var1);
      var1.own(AfterglowSounds2::uninstall);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return AfterglowHelper_Y.active();
         }

         @Override
         public float fov(float var1) {
            return AfterglowHelper_Y.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return AfterglowHelper_Y.hides(var1);
         }

         @Override
         public void reset() {
            dev.purxiy.features.afterglow.AfterglowPlay.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return AfterglowHelper_Y.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (AfterglowHelper_Y.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Math.clamp((AfterglowHelper_Y.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-afterglow", () -> dev.purxiy.features.afterglow.AfterglowPlay.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(AfterglowPlay::tick));
      var1.own(AfterglowPlay::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new AfterglowHelper_A(this);
      }));
      var1.own(MixinListener_YE.install(new MixinListener_YE.l() {
         @Override
         public void beginFrame() {
            AfterglowSounds2.beginFrame();
         }

         @Override
         public void addPass(class_9909 var1, class_9960 var2, GpuBufferSlice var3) {
            AfterglowSounds2.addPass(var1, var2, var3);
         }

         @Override
         public void extract(class_1297 var1, class_10017 var2) {
            AfterglowSounds2.extract(var1, var2);
         }

         @Override
         public boolean beginSubmit(class_10017 var1, double var2, double var4, double var6) {
            return AfterglowSounds2.beginSubmit(var1, var2, var4, var6);
         }

         @Override
         public boolean dissolving(class_10017 var1) {
            return AfterglowSounds2.dissolving(var1);
         }

         @Override
         public class_11659 collector(class_10017 var1, class_11659 var2) {
            return AfterglowSounds2.collector(var1, var2);
         }

         @Override
         public List<class_11680> shadow(class_10017 var1, List<class_11680> var2) {
            return AfterglowSounds2.shadow(var1, var2);
         }

         @Override
         public void submitGhosts(class_898 var1, class_11658 var2, class_4587 var3, class_11659 var4) {
            AfterglowSounds2.submitGhosts(var1, var2, var3, var4);
         }

         @Override
         public boolean hidesPoof(class_1309 var1) {
            return AfterglowSounds2.hidesPoof(var1);
         }

         @Override
         public void onDamage(class_1297 var1, int var2) {
            AfterglowSounds2.onDamage(var1, var2);
         }
      }));
   }
   static {
      long var0 = 94119024174887L;
      String[] var7 = new String[50];
      int var5 = 0;
      String var4 = "\u0089ßu\u0096\u0006XC\u0085ù;\r\b\u0004Ã\u008cIËõK¾\u0005mIMDp\u0006\u0081ÂóN\u0000¶\u0007(\u009b· \u0089&¤\u0018F§÷J¾\u008d¾»`\u0003_\u0096\u0016\u009a\u0087®8±¨\u001cRâE'\u0012Ó¸Åtz%ÿ_çk\u0088Ì0b6\u0017Ê£\u001bw\u0007\\¹\u0095é\u001bio [xÈú»ò¿:\u0001!\u000e\u0082²x-_\u0002\u0005=òoI¸\u0005`À«\u00137\u00057\u0013>\u0082\u0080'EÎæø÷±¸)%ÌÜ87¯¾\u0097Ý¥\u009a\u00864´î1Öd\f÷É\u001cs5\u001f\u001e\u009bU¤ª¤\u0006\u0087çV²Ìv\u0003\u0081\u009ef\t\\\u00876Ä¤¹Î4l(½ÿ\r|\"º\u009bÝï3¥Ù5ZdÍ`®Y\u008aæÜZô^,\u008a\u0006\u001aÚ\b(EÚF*G7\u009fé\u001a\b¦ù.ýÐ\u000fî¼ü\u0011\u0092¾ð\u009c\u0004Øó_¡\u0005E/Ó\u0086R\bß\u001a÷r¤\u0092¦R\u0007\u0081ë¦®«çà\u0011\u0007ó\u007fÏ¥«\u008dvj¤\u008f±ö\u0092i\u0095?\u001e\u0011µÚL\u0099\u009c\u0083g'Ì8¼ò\u0018\u0007çÌ«J5Ëï\n\u009d,õô3\u0081È\u0006ö\u009d\u0002çØä\u000f\u0003\u0081.\u0011î\u0082\u009c\u0094@í¤\u001aqa[\u00198¨Qø'\u00adA\u0017ÍG\u0083\u0097®p\u0087b÷Þ_\u008e\u000f{DÇ\u008c\"Ê!Ç\u0094ië\u00ad\u0013Ú\u0092¨\u0091?\u008aé9õ C'~¾ Ìó\u009aÃ\u0014\u0004\u0096vXÐ\u0000\u0012\u009bãÌ\u001f[HÛòcÞ\u0018z\"´tÍ\u0082ø-Úýq¶ÖB\u0011\tSB[K¹4½Ñy¥\u0010~Þ\f7-\u009d\u008e\u0006\u0097×Ø_!¼ç\u0002\u0007\u008aVç»D\u000f\u001e6Ã\u0004\u007f\u001d\u008fÎ\u0005\rÆFÎ±\u001cpY1\u0095ip¡Åèyh\u0089\u001d'\u00adõ|ÞR&1×\u0081æk|ÒI\u0016>\u0083u)»ï¤#\u008anæ¸Oô<ð\u0098Ò\u008b¤\u008f÷\u0005\u000f+%\b})HÁ³»õBaÂ°ÐN¥HÕË<\u0095\u0090ç\u0013{{à=Z\u009d\u0013Åk¢&'\u0080;þ\u0016Pµi\u0014Ñ\u0005ë\u0096iÎN\u001a\u009f5\u000b\\£\u009eÄ'ÅÅ>µ[\u0014 \u0098O`\u00adÓ[\u000bä\nÿ{\tAc±XT*ÐF¯'ªëjÃ\b²Í\u0090\u001e\u0019Ñ\u000eøPÏ[\fdï\u009bWÞù\u0093\u001e~\u001aDþ\u009b\u0098\u001cÚ\u008f¶[sÃj*oHÒ·\u000b8$]\u009aºê\u001f\f¥ùÒ\u0002ä¸;\u0088=\u00adùî\u00826#`Ý(\nÎ\u0012:+2$ìÌ»Ã\u0007Eæ\u0017¿ \\´\bÈÒ\u0015kø±-6\u0005·î\u00960Î\u0007]R\u0014)@\u008e¸\u0005M%\u008fsä\u0005ÑÓÆ\u009a\u009f'ôË¡Çu&ø\u0096i\u009bõ\u001aß\t²\u008fy¢\u008fòx%`¿²¸\u0094\u009bY¯ê\u009dçX\u007f ´\u0091×\u0003Ä\u0001ê\t½ßÑ!\u0011%z¤¦";
      int var6 = "\u0089ßu\u0096\u0006XC\u0085ù;\r\b\u0004Ã\u008cIËõK¾\u0005mIMDp\u0006\u0081ÂóN\u0000¶\u0007(\u009b· \u0089&¤\u0018F§÷J¾\u008d¾»`\u0003_\u0096\u0016\u009a\u0087®8±¨\u001cRâE'\u0012Ó¸Åtz%ÿ_çk\u0088Ì0b6\u0017Ê£\u001bw\u0007\\¹\u0095é\u001bio [xÈú»ò¿:\u0001!\u000e\u0082²x-_\u0002\u0005=òoI¸\u0005`À«\u00137\u00057\u0013>\u0082\u0080'EÎæø÷±¸)%ÌÜ87¯¾\u0097Ý¥\u009a\u00864´î1Öd\f÷É\u001cs5\u001f\u001e\u009bU¤ª¤\u0006\u0087çV²Ìv\u0003\u0081\u009ef\t\\\u00876Ä¤¹Î4l(½ÿ\r|\"º\u009bÝï3¥Ù5ZdÍ`®Y\u008aæÜZô^,\u008a\u0006\u001aÚ\b(EÚF*G7\u009fé\u001a\b¦ù.ýÐ\u000fî¼ü\u0011\u0092¾ð\u009c\u0004Øó_¡\u0005E/Ó\u0086R\bß\u001a÷r¤\u0092¦R\u0007\u0081ë¦®«çà\u0011\u0007ó\u007fÏ¥«\u008dvj¤\u008f±ö\u0092i\u0095?\u001e\u0011µÚL\u0099\u009c\u0083g'Ì8¼ò\u0018\u0007çÌ«J5Ëï\n\u009d,õô3\u0081È\u0006ö\u009d\u0002çØä\u000f\u0003\u0081.\u0011î\u0082\u009c\u0094@í¤\u001aqa[\u00198¨Qø'\u00adA\u0017ÍG\u0083\u0097®p\u0087b÷Þ_\u008e\u000f{DÇ\u008c\"Ê!Ç\u0094ië\u00ad\u0013Ú\u0092¨\u0091?\u008aé9õ C'~¾ Ìó\u009aÃ\u0014\u0004\u0096vXÐ\u0000\u0012\u009bãÌ\u001f[HÛòcÞ\u0018z\"´tÍ\u0082ø-Úýq¶ÖB\u0011\tSB[K¹4½Ñy¥\u0010~Þ\f7-\u009d\u008e\u0006\u0097×Ø_!¼ç\u0002\u0007\u008aVç»D\u000f\u001e6Ã\u0004\u007f\u001d\u008fÎ\u0005\rÆFÎ±\u001cpY1\u0095ip¡Åèyh\u0089\u001d'\u00adõ|ÞR&1×\u0081æk|ÒI\u0016>\u0083u)»ï¤#\u008anæ¸Oô<ð\u0098Ò\u008b¤\u008f÷\u0005\u000f+%\b})HÁ³»õBaÂ°ÐN¥HÕË<\u0095\u0090ç\u0013{{à=Z\u009d\u0013Åk¢&'\u0080;þ\u0016Pµi\u0014Ñ\u0005ë\u0096iÎN\u001a\u009f5\u000b\\£\u009eÄ'ÅÅ>µ[\u0014 \u0098O`\u00adÓ[\u000bä\nÿ{\tAc±XT*ÐF¯'ªëjÃ\b²Í\u0090\u001e\u0019Ñ\u000eøPÏ[\fdï\u009bWÞù\u0093\u001e~\u001aDþ\u009b\u0098\u001cÚ\u008f¶[sÃj*oHÒ·\u000b8$]\u009aºê\u001f\f¥ùÒ\u0002ä¸;\u0088=\u00adùî\u00826#`Ý(\nÎ\u0012:+2$ìÌ»Ã\u0007Eæ\u0017¿ \\´\bÈÒ\u0015kø±-6\u0005·î\u00960Î\u0007]R\u0014)@\u008e¸\u0005M%\u008fsä\u0005ÑÓÆ\u009a\u009f'ôË¡Çu&ø\u0096i\u009bõ\u001aß\t²\u008fy¢\u008fòx%`¿²¸\u0094\u009bY¯ê\u009dçX\u007f ´\u0091×\u0003Ä\u0001ê\t½ßÑ!\u0011%z¤¦"
         .length();
      char var3 = 4;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var28;
            label47: {
               char[] var16 = var10000.toCharArray();
               int var10003 = var16.length;
               int var8 = 0;
               var28 = var16;
               int _vf_len_1 = var10003;
               char[] var39;
               int var10004;
               if (var10003 <= 1) {
                  var39 = var16;
                  var10004 = var8;
               } else {
                  var28 = var16;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var39 = var16;
                  var10004 = var8;
               }

               while (true) {
                  var39[var10004] = (char)(var39[var10004] ^ switch (var8 % 7) {
                     case 0 -> 78;
                     case 1 -> 111;
                     case 2 -> 77;
                     case 3 -> 22;
                     case 4 -> 67;
                     case 5 -> 77;
                     default -> 98;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var39 = var28;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var39 = var28;
                     var10004 = var8;
                  }
               }
            }

            String var46 = new String(var28).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var46;
                  if ((var10 += var3) >= var6) {
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  if (var5 >= var7.length) {
                     break label52;
                  }
                  var7[var5++] = var46;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "\u0085iò÷\u0005J´¥\u0081á";
                  var6 = "\u0085iò÷\u0005J´¥\u0081á".length();
                  var3 = 4;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }

                     a = var7;
                     c = new String[50];
                     int var12 = -889144418;
                     int var10001;
                     var10001 = 889130170;
                     int var34 = (int)var0;
                     Y = "Players";
                     int var13 = -889144402;
                     var10001 = 889143066;
                     int var35 = (int)var0;
                     I = "Players & monsters";
                     int var14 = -889144420;
                     var10001 = 889147078;
                     int var36 = (int)var0;
                     X = "Everyone";
                     
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 7315) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 101;
            case 1 -> 246;
            case 2 -> 23;
            case 3 -> 70;
            case 4 -> 174;
            case 5 -> 125;
            case 6 -> 9;
            case 7 -> 238;
            case 8 -> 78;
            case 9 -> 111;
            case 10 -> 136;
            case 11 -> 226;
            case 12 -> 24;
            case 13 -> 225;
            case 14 -> 77;
            case 15 -> 159;
            case 16 -> 58;
            case 17 -> 112;
            case 18 -> 126;
            case 19 -> 90;
            case 20 -> 3;
            case 21 -> 27;
            case 22 -> 29;
            case 23 -> 114;
            case 24 -> 149;
            case 25 -> 236;
            case 26 -> 124;
            case 27 -> 185;
            case 28 -> 121;
            case 29 -> 127;
            case 30 -> 100;
            case 31 -> 15;
            case 32 -> 133;
            case 33 -> 228;
            case 34 -> 255;
            case 35 -> 12;
            case 36 -> 152;
            case 37 -> 194;
            case 38 -> 251;
            case 39 -> 161;
            case 40 -> 79;
            case 41 -> 212;
            case 42 -> 134;
            case 43 -> 97;
            case 44 -> 44;
            case 45 -> 252;
            case 46 -> 5;
            case 47 -> 117;
            case 48 -> 158;
            case 49 -> 234;
            case 50 -> 200;
            case 51 -> 243;
            case 52 -> 167;
            case 53 -> 6;
            case 54 -> 38;
            case 55 -> 93;
            case 56 -> 31;
            case 57 -> 13;
            case 58 -> 52;
            case 59 -> 21;
            case 60 -> 207;
            case 61 -> 139;
            case 62 -> 188;
            case 63 -> 216;
            case 64 -> 173;
            case 65 -> 49;
            case 66 -> 214;
            case 67 -> 178;
            case 68 -> 227;
            case 69 -> 247;
            case 70 -> 74;
            case 71 -> 240;
            case 72 -> 166;
            case 73 -> 215;
            case 74 -> 202;
            case 75 -> 14;
            case 76 -> 250;
            case 77 -> 242;
            case 78 -> 206;
            case 79 -> 22;
            case 80 -> 210;
            case 81 -> 176;
            case 82 -> 59;
            case 83 -> 171;
            case 84 -> 249;
            case 85 -> 103;
            case 86 -> 47;
            case 87 -> 151;
            case 88 -> 209;
            case 89 -> 205;
            case 90 -> 201;
            case 91 -> 76;
            case 92 -> 208;
            case 93 -> 239;
            case 94 -> 191;
            case 95 -> 4;
            case 96 -> 115;
            case 97 -> 120;
            case 98 -> 221;
            case 99 -> 91;
            case 100 -> 193;
            case 101 -> 213;
            case 102 -> 142;
            case 103 -> 218;
            case 104 -> 82;
            case 105 -> 248;
            case 106 -> 113;
            case 107 -> 20;
            case 108 -> 141;
            case 109 -> 179;
            case 110 -> 51;
            case 111 -> 144;
            case 112 -> 85;
            case 113 -> 18;
            case 114 -> 2;
            case 115 -> 48;
            case 116 -> 129;
            case 117 -> 160;
            case 118 -> 224;
            case 119 -> 130;
            case 120 -> 169;
            case 121 -> 203;
            case 122 -> 163;
            case 123 -> 154;
            case 124 -> 162;
            case 125 -> 68;
            case 126 -> 83;
            case 127 -> 190;
            case 128 -> 172;
            case 129 -> 80;
            case 130 -> 187;
            case 131 -> 41;
            case 132 -> 108;
            case 133 -> 105;
            case 134 -> 30;
            case 135 -> 61;
            case 136 -> 16;
            case 137 -> 96;
            case 138 -> 204;
            case 139 -> 231;
            case 140 -> 233;
            case 141 -> 37;
            case 142 -> 110;
            case 143 -> 45;
            case 144 -> 145;
            case 145 -> 146;
            case 146 -> 153;
            case 147 -> 230;
            case 148 -> 33;
            case 149 -> 32;
            case 150 -> 128;
            case 151 -> 89;
            case 152 -> 57;
            case 153 -> 102;
            case 154 -> 11;
            case 155 -> 118;
            case 156 -> 235;
            case 157 -> 132;
            case 158 -> 19;
            case 159 -> 106;
            case 160 -> 211;
            case 161 -> 138;
            case 162 -> 131;
            case 163 -> 143;
            case 164 -> 244;
            case 165 -> 7;
            case 166 -> 137;
            case 167 -> 64;
            case 168 -> 123;
            case 169 -> 28;
            case 170 -> 220;
            case 171 -> 46;
            case 172 -> 25;
            case 173 -> 147;
            case 174 -> 148;
            case 175 -> 155;
            case 176 -> 175;
            case 177 -> 189;
            case 178 -> 232;
            case 179 -> 157;
            case 180 -> 43;
            case 181 -> 192;
            case 182 -> 1;
            case 183 -> 253;
            case 184 -> 122;
            case 185 -> 71;
            case 186 -> 119;
            case 187 -> 34;
            case 188 -> 10;
            case 189 -> 197;
            case 190 -> 65;
            case 191 -> 50;
            case 192 -> 36;
            case 193 -> 254;
            case 194 -> 67;
            case 195 -> 63;
            case 196 -> 170;
            case 197 -> 0;
            case 198 -> 183;
            case 199 -> 92;
            case 200 -> 54;
            case 201 -> 8;
            case 202 -> 241;
            case 203 -> 107;
            case 204 -> 229;
            case 205 -> 237;
            case 206 -> 86;
            case 207 -> 222;
            case 208 -> 66;
            case 209 -> 186;
            case 210 -> 35;
            case 211 -> 195;
            case 212 -> 198;
            case 213 -> 184;
            case 214 -> 42;
            case 215 -> 165;
            case 216 -> 73;
            case 217 -> 177;
            case 218 -> 245;
            case 219 -> 150;
            case 220 -> 75;
            case 221 -> 72;
            case 222 -> 53;
            case 223 -> 164;
            case 224 -> 69;
            case 225 -> 156;
            case 226 -> 40;
            case 227 -> 88;
            case 228 -> 104;
            case 229 -> 196;
            case 230 -> 168;
            case 231 -> 180;
            case 232 -> 81;
            case 233 -> 223;
            case 234 -> 99;
            case 235 -> 56;
            case 236 -> 199;
            case 237 -> 181;
            case 238 -> 17;
            case 239 -> 116;
            case 240 -> 60;
            case 241 -> 26;
            case 242 -> 109;
            case 243 -> 135;
            case 244 -> 217;
            case 245 -> 62;
            case 246 -> 140;
            case 247 -> 87;
            case 248 -> 84;
            case 249 -> 182;
            case 250 -> 95;
            case 251 -> 98;
            case 252 -> 219;
            case 253 -> 39;
            case 254 -> 94;
            default -> 55;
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
}
