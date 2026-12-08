package dev.purxiy.features.radiance;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YA;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class RadianceModule extends FeatureModule {
   public static final String b;
   public static final String A;
   public static final String C;
   public static final String W;
   public static final String x;
   public static final String D;
   public final ModeSetting q;
   public final ModeSetting e;
   public final ColorSetting p;
   public final BooleanSetting N;
   public final BooleanSetting o;
   public final BooleanSetting E;
   public final ModeSetting H;
   public final BooleanSetting U;
   public final dev.purxiy.core.setting.NumberSetting i;
   public final dev.purxiy.core.setting.NumberSetting m;
   public final dev.purxiy.core.setting.NumberSetting j;
   public final dev.purxiy.core.setting.NumberSetting u;
   public final dev.purxiy.core.setting.NumberSetting O;
   public final BooleanSetting X;
   public final BooleanSetting R;
   public final BooleanSetting Q;
   public final BooleanSetting F;
   public static boolean r;
   private static final String[] a;
   private static final String[] c;

   public RadianceModule() {
      super("radiance", "Radiance", "Glowing outlines on hands, items and mobs", "user-star");

            int var1x = 0;
      int var2 = 0;
long var1 = 125023255631722L;
      long var3 = var1 ^ 124207622259712L;
      long var10001 = var1 ^ 91526579948358L;
      int var5 = (int)((var1 ^ 91526579948358L) >>> 48);
      int var6 = (int)((var1 ^ 91526579948358L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      int var8 = 1052623170 - 7542;

      FeatureModule var9 = this.section("Look");
      String[] var172 = new String[3];
      var172[0] = "Glow";
      var172[1] = "Aura";
      var172[2] = "Outline";
      this.q = var9.mode("style", "Style", "A glowing line, rising light, or only the line", "Glow", var172);
      this.e = this.mode("palette", "Palette", "The colours of the light", "Accent", RadianceCustom.names()).renamed(RadianceCustom.o);
      this.p = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      FeatureModule var10 = this.section("What glows");
      this.N = var10.bool("hand", "Your hand", "Your arm in first person", true);
      this.o = this.bool("items", "Held items", "What you hold, in first person", true);
      this.E = this.bool("players", "Players", "Other players, and you in third person", true);
      String[] var181 = new String[3];
      var181[0] = "Off";
      var181[1] = "Monsters";
      var181[2] = "All";
      this.H = this.mode("mobs", "Mobs", "Only monsters, or every creature", "All", var181);
      this.U = this.bool("drops", "Dropped items", "Items lying on the ground", true);
      FeatureModule var11 = this.section("Fine-tuning");
      this.i = var11.number("width", "Line width", "How thick the line around them is", 2.0, 0.5, 4.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit(" px"));
      this.m = this.number("glow", "Glow", "How far the soft light reaches", 0.6, 0.05, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.j = this.number("fill", "Fill", "A soft tint over them, lit at the edges", 0.2, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.u = this.number("speed", "Animation speed", "How fast the colours flow (0 = still)", 1.0, 0.0, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.O = this.number("range", "Range", "How far away things still glow", 48.0, 8.0, 128.0, 4.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      FeatureModule var12 = this.section("Extras");
      this.X = var12.bool("sparkles", "Sparkles", "Tiny stars twinkle along the edge", true);
      this.R = this.bool("hits", "Hit flash", "A flash and a ripple when something is hit", true);
      this.Q = this.bool("health", "Health colours", "The hurt glow warmer, towards rose", false);
      this.F = this.bool("rarity", "Rarity colours", "Rare items glow in their rarity's colour", false);
      this.p.visibleWhen(() -> this.e.is(a(1770624630 + 4386, -1770624630 - -41, (int)var3)));
      this.m.visibleWhen(() -> {
         long var4 = (long)var1x << 48 | (long)var2 << 48 >>> 16 | (long)var7 << 32 >>> 32;
         boolean var6x = false;
         return !this.q.is(a(267644940 + (char)-18258, -267644940 + -((char)-25616), (int)var4));
      });
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      int var0 = 0;
      int var2x = 0;
      long var2 = 10286593077569L;
      long var10001 = var2 ^ 29583086642296L;
      int var4 = (int)((var2 ^ 29583086642296L) >>> 48);
      int var5 = (int)((var2 ^ 29583086642296L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/radiance.fsh",
               "shaders/core/radiance_flood.fsh",
               "shaders/core/radiance_mask.fsh",
               "shaders/core/radiance_mask.vsh",
               "shaders/core/radiance_rect.vsh",
               "shaders/core/radiance_refine.fsh",
               "shaders/core/radiance_seed.fsh",
               "shaders/include/radiance.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      RadiancePipeline.install(this, var1);
      var1.own(RadiancePipeline::uninstall);
      var1.own(MixinListener_YA.install(new MixinListener_YA.x() {
         @Override
         public void beginFrame(Matrix4f var1, Matrix4f var2) {
            RadiancePipeline.beginFrame(var1, var2);
         }

         @Override
         public void endLevel() {
            RadiancePipeline.endLevel();
         }

         @Override
         public void extract(class_1297 var1, class_10017 var2) {
            RadiancePipeline.extract(var1, var2);
         }

         @Override
         public class_11659 collector(class_10017 var1, class_11659 var2) {
            return RadiancePipeline.collector(var1, var2);
         }

         @Override
         public void onDamage(class_1297 var1, int var2, int var3) {
            RadiancePipeline.onDamage(var1, var2, var3);
         }

         @Override
         public class_4588 maskBuffer(int var1, class_1921 var2) {
            return RadiancePipeline.maskBuffer(var1, var2);
         }

         @Override
         public void drawWorldMask() {
            RadiancePipeline.drawWorldMask();
         }

         @Override
         public void hudProjection(int var1, int var2, float var3) {
            RadiancePipeline.hudProjection(var1, var2, var3);
         }

         @Override
         public float handLight(float[] var1) {
            return RadiancePipeline.handLight(var1);
         }

         @Override
         public class_11659 handCollector(class_11659 var1) {
            return RadiancePipeline.handCollector(var1);
         }

         @Override
         public void submittingItem(class_1799 var1) {
            RadiancePipeline.submittingItem(var1);
         }

         @Override
         public void drawHandMask() {
            RadiancePipeline.drawHandMask();
         }

         @Override
         public void composite() {
            RadiancePipeline.composite();
         }
      }));
      var1.own(MixinListener_Y1.DEPTH.subscribe(0, var3 -> {
         long var4x = (long)var0 << 48 | (long)var5 << 32 >>> 16 | (long)var2x << 48 >>> 48;
         if (var3) {
            RadiancePipeline.drawWorldMask();
         }
      }));
   }
   static {
      long var0 = 78615119014222L;
      String[] var7 = new String[85];
      int var5 = 0;
      String var4 = "×ºô\u001a\u0085«oG\u0080ÀPF%¢×`¤$w\u008fÃpÔð\u001fG±\tä\u0098FP=T\u001e?6.ÏWÚ\u0098Õ\u001cªö\btr¸g\u0086m@:\u0006\u008a\u00151\u0019º©ï0\\\u0004\u009fÊ]ë\u00075£[=S÷Þ\u0005`\u0092Dj²\u0004û\u0085hI\u0005î\u0016I])\b\u0014\u0014o®ÞF=\u0093\u0007½o4Í©½b\u0005ÿÝ)^\f.\u00adæ\u000e\u009c\u009f¼ÐýH\u0089æÆê1O¾\u0087\u0092\u0005Æ\u001bf\u0091\u009ewï{Ê»ò\u0004\u0000\u0098ê\u0091.\u0099±\u0019À\u0005\u0095\u0098\u008e)ø\u001eb\u008c\u0085\u0098\"06\u0088É\u0001L}#ÜR²Û×ëms`¤hÃ\nà\u0005\u0019\u0001\u0004´Øå;!Î\tZ\u008b\u001c\u0084Ø\u000bEûÒ\u0089|¼·«Ì\\ \u009a\u008aìiÄ\u009a¡v°ÌoÅLU\u0003«\u0095\u0000\u001d*_\u008câ\u0003\u007f\u0012aG=ÇÒ;\u0017DT\u0086)2¸\u0007 ¿gÞøå/¬\u0007þ'¸[>].\u0019cÕ¥³&U¶$Ù\u0094NÏc\u008aZxÚ\u008eËFwt0£Ì\b\u009aïl\u0004àA\\\u000f'$.+\u0086¤\u009fÖàæ=ä\u009e°Il\u0092Ñ\u0012ÌdYôºî\u0012ò\u009f\r>½üóº\u00823\u008d¹\u0089Ç\u0003!ïQ\u0007êªÓÅè%o\u0007Áû_ÀÂ.±\u0005õ\u0013oüd\b\u0091lû\u0089ãØ×\u0014\u0006«+\u0087\u0080ÞY\u0004ò\"\td\u000e\u0019S¶ÇUÈ¸\u0082-\u0086@þA¿\núwAÇ\u0011ÿ§\u009fµÆ\u0004õ2¡§\u0007ß\u0085\\\u0090¤\u0016Ã\u001ejÙÎ\u0091\u009cÎ\u0083)\\Ã¯\"!®õ7\u0000Íj«ë¸x4/ýÚ?\"\u0000&\u008b1\n±ìf\u0019\u0019M\u000e\u0089_23æß#Ú]s(ÐÖ\u001d\u0098}}+¡\u0003¡t\u0016v\u0006éâû%\u0082óÓÔ?föh\u00926\u0016ã>\u001e\u0011Ñz¦\u0005Åt^·»ho\u000510\\·j\u001c\u0080Ý¥\u0002\u0004\rtÔ\u0010\u0005~\u000f(Ãy*\\z\u0085\u0002±¸±7zÆ\u0005ÀÇ\u009cú§S¹Â¦\u0005ôNñaÓñËâ\u0092I\u0010²gwÿÉ\u008f`é\u001c¥\u000fÑ\u000f\u008f'né!5\u007f±7Ø'ÈÔ\u0006Â\u0001çB'L\u001eA§«^07\u0016\u0016û;è\u0098\u001e\u0090%\u0095\u009b,\u0084ºt5º\u009b\u001e\u0094Ð\u007fí\u0088\rWØü_×I(]õN\u0097äñ\u0006Ð\u0002«íö\u008d\u000e,AZ\u0004¹\u0004%(\u009eÓ6T\u008fê\u001fNk\u0000d\u0092¯ {\u000b\u007f\u0014²(%3\u008d÷0n\u0091Ãÿ¦\u0092\u0019f|¨\u009cüä\u0005ë\u008a\u0088Ï\u0098\u0018àâ®¤\u0094p\f³ìjß\u0093\u0087÷µ¸K\"Y¼ï°ßÐ\u0004öXp¹\b\u009dMz\u0085|#i?\u0004ãµ\t(\u001eGK\u0081pç4\u007f8<\u0001Ä\u0093Çw\u00ad_J\u00876\u0004Ö*ãÍþBj:\u0083E\u0005\\DHªu\u0006EV\u0084Ç±\u000e\t¬\u009a'«¥\u00989\u0085\u007f\u0007¿¥]$9\u0019U\u0004,\t¶Ø\u0007í8Ú¸r!§\u00065ã]PY\u008e\u001e¦ \u001d\r1\u0082TÞ\u0085ËÅ$\u0012÷t×\u001f{sø`ÒÙ:\u0080Û\u009aÓVÉ\u0018É¦7\u0099öÁuHKLÉ/òoaBÕßEç-çø¶\u0004Ì\u0016'ã\u000b\u0089\u0007dÉ¸=\"®\u0087\u00adÛ\u00051¯ëæj\u0003\u0017\u0085R\u0003i\u0090Ä)\u000b\u0095\u0014,ÓË\u0091g§\b\n\fkÆÑyfU<±\u0084îêA\u0085V4ÂK\bK³3³äÂnh\u008e\u0015\u0099\u0019Úðë\u0081}i\u0016í;0L?Ôe¥\nMÖVÍTÀ²Aá\u0004Æä\u0089\u0002\u00041ÂSÆ\u0003ñ^\u008e\u00055\u0086\u0094\u0094Ù!q\u0099+\u0006\\\\\u0013j\u009bÆg\u000b\u0006:ª\u0019/H\u009e\u0018S¼\u0094Ç\u0019½Öà\u0002Áµ\u009e\u0081\täÁ\u0097_¬\u001d¡BÍ\n\u0002Ý)¢òpÞw<ª\tÏ~y£\t\u0085\"¿\u0010\bÄ%u 2ýí°\b×_Å\u0012Õ\u0083úW\u0003\u0004ä0*¡d\u008eÌ ²ùöJ!h\u001d=o\u0005ÑY\u0006\u0083byo\u0012¤AÇA{Åù¹\u0096\u001e`(\u0012\u0096 ¾Û#¢ \u001aó<¬ü\u0017\u001cÑ\u0003X\u00109\u0001ÿ\u0080Hó£\u009d\u009f×¤;=ZK\u0098ü3Ö[l &Ê\rP3)\u0014«\u008deÄñ2Mp\u0080\u009f\u0091c¥by\u0086K\u0082s-\u0087µ.\u009b\u000f\n\u00930ê£&L\\5m©\u001e\u0002H\u0089\u0000£#\u0006êÏM\u008cô;íQ\u0094»\u0013çõòs\u0095\nÂV\u0006\u008cÅ\"(Y\\ô«8l\u009f1\u0015)Jå¸\u0090\u001cÁÆz\u0006!D&õÊÒ\u00ad¦3m_%>;\u009dÑe(ô\u0099Ô";
      int var6 = "×ºô\u001a\u0085«oG\u0080ÀPF%¢×`¤$w\u008fÃpÔð\u001fG±\tä\u0098FP=T\u001e?6.ÏWÚ\u0098Õ\u001cªö\btr¸g\u0086m@:\u0006\u008a\u00151\u0019º©ï0\\\u0004\u009fÊ]ë\u00075£[=S÷Þ\u0005`\u0092Dj²\u0004û\u0085hI\u0005î\u0016I])\b\u0014\u0014o®ÞF=\u0093\u0007½o4Í©½b\u0005ÿÝ)^\f.\u00adæ\u000e\u009c\u009f¼ÐýH\u0089æÆê1O¾\u0087\u0092\u0005Æ\u001bf\u0091\u009ewï{Ê»ò\u0004\u0000\u0098ê\u0091.\u0099±\u0019À\u0005\u0095\u0098\u008e)ø\u001eb\u008c\u0085\u0098\"06\u0088É\u0001L}#ÜR²Û×ëms`¤hÃ\nà\u0005\u0019\u0001\u0004´Øå;!Î\tZ\u008b\u001c\u0084Ø\u000bEûÒ\u0089|¼·«Ì\\ \u009a\u008aìiÄ\u009a¡v°ÌoÅLU\u0003«\u0095\u0000\u001d*_\u008câ\u0003\u007f\u0012aG=ÇÒ;\u0017DT\u0086)2¸\u0007 ¿gÞøå/¬\u0007þ'¸[>].\u0019cÕ¥³&U¶$Ù\u0094NÏc\u008aZxÚ\u008eËFwt0£Ì\b\u009aïl\u0004àA\\\u000f'$.+\u0086¤\u009fÖàæ=ä\u009e°Il\u0092Ñ\u0012ÌdYôºî\u0012ò\u009f\r>½üóº\u00823\u008d¹\u0089Ç\u0003!ïQ\u0007êªÓÅè%o\u0007Áû_ÀÂ.±\u0005õ\u0013oüd\b\u0091lû\u0089ãØ×\u0014\u0006«+\u0087\u0080ÞY\u0004ò\"\td\u000e\u0019S¶ÇUÈ¸\u0082-\u0086@þA¿\núwAÇ\u0011ÿ§\u009fµÆ\u0004õ2¡§\u0007ß\u0085\\\u0090¤\u0016Ã\u001ejÙÎ\u0091\u009cÎ\u0083)\\Ã¯\"!®õ7\u0000Íj«ë¸x4/ýÚ?\"\u0000&\u008b1\n±ìf\u0019\u0019M\u000e\u0089_23æß#Ú]s(ÐÖ\u001d\u0098}}+¡\u0003¡t\u0016v\u0006éâû%\u0082óÓÔ?föh\u00926\u0016ã>\u001e\u0011Ñz¦\u0005Åt^·»ho\u000510\\·j\u001c\u0080Ý¥\u0002\u0004\rtÔ\u0010\u0005~\u000f(Ãy*\\z\u0085\u0002±¸±7zÆ\u0005ÀÇ\u009cú§S¹Â¦\u0005ôNñaÓñËâ\u0092I\u0010²gwÿÉ\u008f`é\u001c¥\u000fÑ\u000f\u008f'né!5\u007f±7Ø'ÈÔ\u0006Â\u0001çB'L\u001eA§«^07\u0016\u0016û;è\u0098\u001e\u0090%\u0095\u009b,\u0084ºt5º\u009b\u001e\u0094Ð\u007fí\u0088\rWØü_×I(]õN\u0097äñ\u0006Ð\u0002«íö\u008d\u000e,AZ\u0004¹\u0004%(\u009eÓ6T\u008fê\u001fNk\u0000d\u0092¯ {\u000b\u007f\u0014²(%3\u008d÷0n\u0091Ãÿ¦\u0092\u0019f|¨\u009cüä\u0005ë\u008a\u0088Ï\u0098\u0018àâ®¤\u0094p\f³ìjß\u0093\u0087÷µ¸K\"Y¼ï°ßÐ\u0004öXp¹\b\u009dMz\u0085|#i?\u0004ãµ\t(\u001eGK\u0081pç4\u007f8<\u0001Ä\u0093Çw\u00ad_J\u00876\u0004Ö*ãÍþBj:\u0083E\u0005\\DHªu\u0006EV\u0084Ç±\u000e\t¬\u009a'«¥\u00989\u0085\u007f\u0007¿¥]$9\u0019U\u0004,\t¶Ø\u0007í8Ú¸r!§\u00065ã]PY\u008e\u001e¦ \u001d\r1\u0082TÞ\u0085ËÅ$\u0012÷t×\u001f{sø`ÒÙ:\u0080Û\u009aÓVÉ\u0018É¦7\u0099öÁuHKLÉ/òoaBÕßEç-çø¶\u0004Ì\u0016'ã\u000b\u0089\u0007dÉ¸=\"®\u0087\u00adÛ\u00051¯ëæj\u0003\u0017\u0085R\u0003i\u0090Ä)\u000b\u0095\u0014,ÓË\u0091g§\b\n\fkÆÑyfU<±\u0084îêA\u0085V4ÂK\bK³3³äÂnh\u008e\u0015\u0099\u0019Úðë\u0081}i\u0016í;0L?Ôe¥\nMÖVÍTÀ²Aá\u0004Æä\u0089\u0002\u00041ÂSÆ\u0003ñ^\u008e\u00055\u0086\u0094\u0094Ù!q\u0099+\u0006\\\\\u0013j\u009bÆg\u000b\u0006:ª\u0019/H\u009e\u0018S¼\u0094Ç\u0019½Öà\u0002Áµ\u009e\u0081\täÁ\u0097_¬\u001d¡BÍ\n\u0002Ý)¢òpÞw<ª\tÏ~y£\t\u0085\"¿\u0010\bÄ%u 2ýí°\b×_Å\u0012Õ\u0083úW\u0003\u0004ä0*¡d\u008eÌ ²ùöJ!h\u001d=o\u0005ÑY\u0006\u0083byo\u0012¤AÇA{Åù¹\u0096\u001e`(\u0012\u0096 ¾Û#¢ \u001aó<¬ü\u0017\u001cÑ\u0003X\u00109\u0001ÿ\u0080Hó£\u009d\u009f×¤;=ZK\u0098ü3Ö[l &Ê\rP3)\u0014«\u008deÄñ2Mp\u0080\u009f\u0091c¥by\u0086K\u0082s-\u0087µ.\u009b\u000f\n\u00930ê£&L\\5m©\u001e\u0002H\u0089\u0000£#\u0006êÏM\u008cô;íQ\u0094»\u0013çõòs\u0095\nÂV\u0006\u008cÅ\"(Y\\ô«8l\u009f1\u0015)Jå¸\u0090\u001cÁÆz\u0006!D&õÊÒ\u00ad¦3m_%>;\u009dÑe(ô\u0099Ô"
         .length();
      char var3 = '"';
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label47: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var8 = 0;
               var34 = var19;
               int _vf_len_1 = var10003;
               char[] var48;
               int var10004;
               if (var10003 <= 1) {
                  var48 = var19;
                  var10004 = var8;
               } else {
                  var34 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var48 = var19;
                  var10004 = var8;
               }

               while (true) {
                  var48[var10004] = (char)(var48[var10004] ^ switch (var8 % 7) {
                     case 0 -> 22;
                     case 1 -> 57;
                     case 2 -> 119;
                     case 3 -> 47;
                     case 4 -> 84;
                     case 5 -> 92;
                     default -> 66;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var48 = var34;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var48 = var34;
                     var10004 = var8;
                  }
               }
            }

            String var55 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var55;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     c = new String[85];
                     int var12 = 37625259;
                     var10001 = -37643776;
                     int var40 = (int)var0;
                     D = "All";
                     int var13 = 37625293;
                     var10001 = 37628528;
                     int var41 = (int)var0;
                     b = "Glow";
                     int var14 = 37625252;
                     var10001 = 37630672;
                     int var42 = (int)var0;
                     x = "Monsters";
                     int var15 = 37625339;
                     var10001 = -37638910;
                     int var43 = (int)var0;
                     W = "Off";
                     int var16 = 37625337;
                     var10001 = 37638423;
                     int var44 = (int)var0;
                     C = "Outline";
                     int var17 = 37625281;
                     var10001 = 37631204;
                     int var45 = (int)var0;
                     A = "Aura";
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var55;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "Xbæë\u0014S\u0004I\"\u008d{";
                  var6 = "Xbæë\u0014S\u0004I\"\u008d{".length();
                  var3 = 6;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 13473) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 230;
            case 1 -> 164;
            case 2 -> 208;
            case 3 -> 33;
            case 4 -> 79;
            case 5 -> 54;
            case 6 -> 241;
            case 7 -> 235;
            case 8 -> 238;
            case 9 -> 81;
            case 10 -> 97;
            case 11 -> 167;
            case 12 -> 22;
            case 13 -> 244;
            case 14 -> 94;
            case 15 -> 131;
            case 16 -> 144;
            case 17 -> 87;
            case 18 -> 106;
            case 19 -> 88;
            case 20 -> 58;
            case 21 -> 51;
            case 22 -> 30;
            case 23 -> 31;
            case 24 -> 101;
            case 25 -> 169;
            case 26 -> 153;
            case 27 -> 226;
            case 28 -> 70;
            case 29 -> 232;
            case 30 -> 183;
            case 31 -> 223;
            case 32 -> 120;
            case 33 -> 225;
            case 34 -> 32;
            case 35 -> 92;
            case 36 -> 189;
            case 37 -> 67;
            case 38 -> 119;
            case 39 -> 151;
            case 40 -> 64;
            case 41 -> 45;
            case 42 -> 50;
            case 43 -> 243;
            case 44 -> 202;
            case 45 -> 96;
            case 46 -> 113;
            case 47 -> 251;
            case 48 -> 171;
            case 49 -> 181;
            case 50 -> 220;
            case 51 -> 89;
            case 52 -> 14;
            case 53 -> 95;
            case 54 -> 227;
            case 55 -> 212;
            case 56 -> 145;
            case 57 -> 124;
            case 58 -> 40;
            case 59 -> 8;
            case 60 -> 206;
            case 61 -> 5;
            case 62 -> 83;
            case 63 -> 198;
            case 64 -> 4;
            case 65 -> 182;
            case 66 -> 252;
            case 67 -> 142;
            case 68 -> 77;
            case 69 -> 175;
            case 70 -> 63;
            case 71 -> 71;
            case 72 -> 34;
            case 73 -> 121;
            case 74 -> 60;
            case 75 -> 199;
            case 76 -> 224;
            case 77 -> 85;
            case 78 -> 204;
            case 79 -> 179;
            case 80 -> 136;
            case 81 -> 170;
            case 82 -> 160;
            case 83 -> 233;
            case 84 -> 172;
            case 85 -> 57;
            case 86 -> 76;
            case 87 -> 214;
            case 88 -> 11;
            case 89 -> 75;
            case 90 -> 126;
            case 91 -> 104;
            case 92 -> 222;
            case 93 -> 74;
            case 94 -> 194;
            case 95 -> 185;
            case 96 -> 163;
            case 97 -> 249;
            case 98 -> 165;
            case 99 -> 197;
            case 100 -> 80;
            case 101 -> 248;
            case 102 -> 42;
            case 103 -> 161;
            case 104 -> 99;
            case 105 -> 217;
            case 106 -> 3;
            case 107 -> 254;
            case 108 -> 24;
            case 109 -> 237;
            case 110 -> 191;
            case 111 -> 177;
            case 112 -> 148;
            case 113 -> 6;
            case 114 -> 102;
            case 115 -> 242;
            case 116 -> 73;
            case 117 -> 46;
            case 118 -> 26;
            case 119 -> 43;
            case 120 -> 16;
            case 121 -> 55;
            case 122 -> 69;
            case 123 -> 36;
            case 124 -> 190;
            case 125 -> 253;
            case 126 -> 122;
            case 127 -> 108;
            case 128 -> 203;
            case 129 -> 91;
            case 130 -> 59;
            case 131 -> 117;
            case 132 -> 48;
            case 133 -> 201;
            case 134 -> 195;
            case 135 -> 10;
            case 136 -> 1;
            case 137 -> 25;
            case 138 -> 186;
            case 139 -> 47;
            case 140 -> 138;
            case 141 -> 205;
            case 142 -> 28;
            case 143 -> 7;
            case 144 -> 250;
            case 145 -> 115;
            case 146 -> 150;
            case 147 -> 129;
            case 148 -> 166;
            case 149 -> 240;
            case 150 -> 2;
            case 151 -> 135;
            case 152 -> 141;
            case 153 -> 143;
            case 154 -> 133;
            case 155 -> 118;
            case 156 -> 154;
            case 157 -> 180;
            case 158 -> 90;
            case 159 -> 0;
            case 160 -> 110;
            case 161 -> 149;
            case 162 -> 245;
            case 163 -> 146;
            case 164 -> 125;
            case 165 -> 162;
            case 166 -> 98;
            case 167 -> 56;
            case 168 -> 19;
            case 169 -> 123;
            case 170 -> 61;
            case 171 -> 109;
            case 172 -> 21;
            case 173 -> 239;
            case 174 -> 23;
            case 175 -> 39;
            case 176 -> 127;
            case 177 -> 231;
            case 178 -> 12;
            case 179 -> 100;
            case 180 -> 218;
            case 181 -> 41;
            case 182 -> 178;
            case 183 -> 216;
            case 184 -> 187;
            case 185 -> 62;
            case 186 -> 173;
            case 187 -> 112;
            case 188 -> 159;
            case 189 -> 37;
            case 190 -> 103;
            case 191 -> 234;
            case 192 -> 17;
            case 193 -> 18;
            case 194 -> 176;
            case 195 -> 147;
            case 196 -> 84;
            case 197 -> 35;
            case 198 -> 221;
            case 199 -> 128;
            case 200 -> 215;
            case 201 -> 246;
            case 202 -> 192;
            case 203 -> 211;
            case 204 -> 209;
            case 205 -> 114;
            case 206 -> 132;
            case 207 -> 38;
            case 208 -> 82;
            case 209 -> 134;
            case 210 -> 213;
            case 211 -> 130;
            case 212 -> 229;
            case 213 -> 78;
            case 214 -> 196;
            case 215 -> 193;
            case 216 -> 139;
            case 217 -> 137;
            case 218 -> 52;
            case 219 -> 140;
            case 220 -> 200;
            case 221 -> 184;
            case 222 -> 107;
            case 223 -> 236;
            case 224 -> 9;
            case 225 -> 29;
            case 226 -> 157;
            case 227 -> 93;
            case 228 -> 44;
            case 229 -> 86;
            case 230 -> 20;
            case 231 -> 168;
            case 232 -> 156;
            case 233 -> 15;
            case 234 -> 13;
            case 235 -> 152;
            case 236 -> 66;
            case 237 -> 174;
            case 238 -> 188;
            case 239 -> 111;
            case 240 -> 247;
            case 241 -> 228;
            case 242 -> 255;
            case 243 -> 219;
            case 244 -> 155;
            case 245 -> 207;
            case 246 -> 105;
            case 247 -> 158;
            case 248 -> 68;
            case 249 -> 210;
            case 250 -> 72;
            case 251 -> 116;
            case 252 -> 65;
            case 253 -> 53;
            case 254 -> 27;
            default -> 49;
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
