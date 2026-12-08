package dev.purxiy.features.sky;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.Setting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_12076;
import net.minecraft.class_638;
import org.joml.Matrix4f;

public final class SkyModule extends FeatureModule {
   public static final String B;
   public static final String W;
   public static final String P;
   public final dev.purxiy.core.setting.ModeSetting S;
   public final dev.purxiy.core.setting.ModeSetting D;
   public final List<SkyModule.Colours> Y;
   public final dev.purxiy.core.setting.NumberSetting j;
   public final dev.purxiy.core.setting.NumberSetting v;
   public final dev.purxiy.core.setting.NumberSetting y;
   public final dev.purxiy.core.setting.NumberSetting M;
   public final dev.purxiy.core.setting.NumberSetting r;
   public final dev.purxiy.core.setting.NumberSetting I;
   public final BooleanSetting T;
   public final BooleanSetting n;
   public final dev.purxiy.core.setting.NumberSetting h;
   public final dev.purxiy.core.setting.ModeSetting e;
   public final BooleanSetting Q;
   public final BooleanSetting u;
   public final dev.purxiy.core.setting.NumberSetting l;
   public final dev.purxiy.core.setting.NumberSetting N;
   public final BooleanSetting o;
   public final BooleanSetting O;
   public final dev.purxiy.core.setting.ModeSetting g;
   private static final String[] a;
   private static final String[] b;
   private static final long c;

   public SkyModule() {
      super("sky", "Sky", "Eight living skies, from cosmic light to snow clouds and fire", "orbit");

      long var1 = 9754120855158L;
      long var10001 = var1 ^ 97670206611398L;
      int var5 = (int)((var1 ^ 97670206611398L) >>> 32);
      int var6 = (int)((var1 ^ 97670206611398L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var10 = var1 ^ 20287485936236L;
      int var12 = 250081560 + (char)-7536;

      this.S = this.mode("style", "Sky style", "Eight living skies, including rain clouds, winter white and fire", "Galaxy", SkyMode.names());
      this.D = this.mode("palette", "Palette", "The colours of your dimension", "Purxiy", dev.purxiy.features.sky.SkyHelper_N.names());
      this.Y = this.d(var10);
      this.j = this.number("intensity", "Pattern intensity", "The depth and glow of the flowing patterns", 0.8, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.v = this.number("speed", "Animation speed", "How fast everything drifts and flows", 1.0, 0.0, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.y = this.number("liveliness", "Liveliness", "How much it swirls, twinkles and breathes", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.M = this.number("breathing", "Breathing speed", "Tempo of the glow that pulses through it", 1.0, 0.0, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.r = this.number("nebula", "Nebula", "Glowing clouds of cosmic dust", 0.8, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.I = this.number("stars", "Stars", "How many stars fill the sky", 0.75, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.T = this.bool("shooting_stars", "Shooting stars", "Streaks of light, and now and then a shower", true);
      this.n = this.bool("comets", "Comets", "Now and then a comet crosses the sky", true);
      this.h = this.number("aurora", "Aurora", "Curtains of light drifting overhead", 0.55, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      String[] var188 = new String[3];
      var188[0] = "Off";
      var188[1] = "Giant";
      var188[2] = "World";
      this.e = this.mode("planet", "Planet", "A detailed 3D world with cloud layers, rings and orbiting moons", "World", var188);
      this.Q = this.bool("singularity", "Singularity", "A black hole that bends the light around it", true);
      this.u = this.bool("sun_moon", "Sun & moon", "Keep track of the time of day", true);
      this.l = this.number("daylight", "Daylight", "How much the day brightens the sky", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.N = this.number("brightness", "Brightness", null, 1.0, 0.5, 1.5, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.o = this.bool("clouds", "Tint clouds", "Clouds take on the colours of the sky", true);
      this.O = this.bool("steady", "Steady sky", "The sky stays still while you walk", true);
      String[] var196 = new String[3];
      var196[0] = "Low";
      var196[1] = "Medium";
      var196[2] = "High";
      this.g = this.mode("quality", "Quality", "Detail versus frame rate", "High", var196);
      this.D.visibleWhen(this::galaxy);
      this.j.visibleWhen(() -> {
         boolean var3x = false;
         return !this.galaxy();
      });
      this.r.visibleWhen(this::galaxy);
      this.I.visibleWhen(this::galaxy);
      this.M.visibleWhen(() -> {
         boolean var6x = false;
         return this.y.get() > 0.0;
      });
      this.T.visibleWhen(() -> {
         boolean var3x = false;
         return this.galaxy() && this.I.get() > 0.0;
      });
      this.n.visibleWhen(this::galaxy);
      this.h.visibleWhen(this::galaxy);
      this.e.visibleWhen(this::galaxy);
      this.Q.visibleWhen(this::galaxy);
      this.u.visibleWhen(this::galaxy);
      this.o.visibleWhen(this::galaxy);
   }

   public boolean galaxy() {
      return this.S.is("Galaxy");
   }

   public SkyModule.Colours current() {
      return this.Y.get(this.S.index());
   }

   public boolean colourSetting(Setting<?> var1) {
      for (SkyModule.Colours var3 : this.Y) {
         if (var1 == var3.q || var1 == var3.G) {
            return true;
         }
      }

      return false;
   }

   private List d(long var1) {
      long var3 = var1 ^ 130458879806787L;
      ArrayList var6 = new ArrayList();
      SkyMode[] var7 = SkyMode.values();
      int var8 = var7.length;
      boolean var5 = false;
      int var9 = 0;

      while (var9 < var8) {
         SkyMode var10;
         String var11;
         int var15;
         label20: {
            var10 = var7[var9];
            var11 = var10.K.toLowerCase(Locale.ROOT);
            SkyMode var10000 = var10;
            if (!var5) {
               if (var10 == SkyMode.X) {
                  var15 = dev.purxiy.features.sky.SkyHelper_N.M.J.key();
                  break label20;
               }

               var10000 = var10;
            }

            var15 = var10000.j != null ? var10000.j.key() : (dev.purxiy.features.sky.SkyHelper_N.M != null && dev.purxiy.features.sky.SkyHelper_N.M.J != null ? dev.purxiy.features.sky.SkyHelper_N.M.J.key() : 0);
         }

         int var12 = var15;
         String var10002 = var11 + "_colors";
         String[] var32 = new String[3];
         var32[0] = "Original";
         var32[1] = "Accent";
         var32[2] = "Custom";
         dev.purxiy.core.setting.ModeSetting var13 = this.mode(var10002, "Colours", "Its own colours, your accent, or one you pick", "Original", var32);
         var10002 = var11 + "_color";
         ColorSetting var14 = this.color(var10002, "Colour", "The colour this sky takes on", (int)c | var12, false);
         var13.visibleWhen(() -> this.S.is(var10.K));
         var14.visibleWhen(() -> {
            boolean var5x = false;
            dev.purxiy.core.setting.ModeSetting var10000x = this.S;
            int var10001 = 0;
            int var10001_k = 0;
            if (var3 > 0L) {
               if (true) {
                  if (!this.S.is(var10.K)) {
                     return false;
                  }

                  var10000x = var13;
               }

               var10001_k = 1371254340 + 28344;
            }

            return var10000x.is("Aurora");
         });
         var6.add(new SkyModule.Colours(var10, var13, var14));
         var9++;
         if (var5) {
            break;
         }
      }

      return List.copyOf(var6);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 59456851194004L;
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/sky.fsh",
               "shaders/core/sky.vsh",
               "shaders/core/sky_body.fsh",
               "shaders/core/sky_body.vsh",
               "shaders/core/sky_space.fsh",
               "shaders/include/planet.glsl",
               "shaders/include/sky.glsl",
               "shaders/include/sky_styles.glsl",
               "shaders/include/sky_weather.glsl",
               "shaders/include/tint.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.sky.SkyPipeline.install(this, var1);
      var1.own(SkyPipeline::uninstall);
      var1.own(MixinListener_Y1.SKY.subscribe(0, new MixinListener_Y1.j() {
         @Override
         public void extract(class_638 var1, class_12076 var2) {
            dev.purxiy.features.sky.SkyPipeline.extract(var1, var2);
         }

         @Override
         public void projection(Matrix4f var1) {
            dev.purxiy.features.sky.SkyPipeline.captureProjection(var1);
         }

         @Override
         public void steady(Matrix4f var1, Matrix4f var2) {
            dev.purxiy.features.sky.SkyPipeline.captureSteadyProjection(var1, var2);
         }

         @Override
         public boolean replace() {
            return dev.purxiy.features.sky.SkyPipeline.replaceVanilla();
         }

         @Override
         public void overlay() {
            dev.purxiy.features.sky.SkyPipeline.drawOverVanilla();
         }

         @Override
         public boolean cloudsHidden() {
            return dev.purxiy.features.sky.SkyPipeline.hideVanillaClouds();
         }

         @Override
         public int fog(class_638 var1, int var2) {
            return dev.purxiy.features.sky.SkyPipeline.fogColor(var1, var2);
         }

         @Override
         public int clouds(int var1) {
            return dev.purxiy.features.sky.SkyPipeline.cloudColor(var1);
         }

         @Override
         public float presence() {
            return dev.purxiy.features.sky.SkyPipeline.shown();
         }
      }));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new SkyHelper_T(this);
   }
   static {
      long var0 = 119764490903566L;
      String[] var7 = new String[95];
      int var5 = 0;
      String var4 = "ì:Pä\u000f¿^\u009e\u008bÇ®2\u007fù4en:;´\u0099*=lÇ\"·1üÁ\bÎ`\u0085\u0017Q<\u0084\u0000ã\u0014\u0012Gví¶.à\u000b¤âxUAó´cq´±\t!óÞ\u0081K¬ÿäâ#ë`\u0095\u0001Â\n~\frB®Çª°©\u0004{gÜ\u0003\u001f@íz\u008bAKÉAàS\u001f\u001e^k([Ði\u0001¯Ç\u001dÀ?w\t\\Ý \u0089Þ\u0016Û\u0002\u008eÞº\u0088lâ²M×½-oKHÚEÄ%\u0082\n-)\u0018«\u0084uIF\u008f\u0001à\u009dîúí\t³ôïs\u001dê{tÂÈÕû`è\u009f_\b`¯?¦Ö·Öqh\u0081?Ã.Ä&)Õ³ái\bf÷\u0015\u008ec¤6Ø³cì[Nö±õÇÛ\u0016£\u0088Ryk\u00023ÄÇ\u0007\u000e\u0014\u0096Û<aYK»ï\u008a\u0095\u0000Ew<\u007fÞR\u008c£\u0013!\u0096\u0006aÏýÏtè$\u009f¿t÷\\\u0002W\u0003éNÍHÊ¼k\u0097O[çQ\u0016\u0006}+=\u0091ÄK¨~'ã\u0081\u0000£\u008b\u0006U®cìì\u0010\u0011,¥\u001a/ñÔ\u009cügd~gâSì=\u0011\u000b=wAoÓ³Å\u009f¢\nË\u0006ÑÆÓÕ%\u0094\u0006\u0091\u0090ÅW!é\u000b¿\u00135ã]\"\u0014\u00ad\u0098L\u008c\u0005\u0006Ó\u0091\u008dE\"Ñ±½6n.k\f|!a\u0096Ðz%àx\u008at¯Ð£ÛÅM/\u0093\u0089D\u0090|\ní\u009c\u0014K ¤·\u0091Õ\u008dÓñná\u0007\u0096_\t±¸¤¢ï\u0006X¶\u0092×*M\u000f§B*·Õj,<\u0098µIÏèçÊ\u00065\"òZ1H\u001dâ¹ª,\u00916a'Ms$*\u007fâK.G\"x°\u009dMm¾MXÞK0\u0003±Þ5\u0006\u0005²\u000e{Ä\u0001\u0006C\u0005\u0081\u00ado\u009b%\u0081\bÅ7s÷£í\u000f\u009dk¸rX\u0096â/a\u008d?ÿþ,ú×Ú_,Ó\u0019\u0015Í\u0010E½\u009dí\nE\tE\u0018(\u008eÈ\u008eh\u0004\u0004\u0093}å!\bµ\u009c²\u0010D=¡\"\u0005\b×~rÛ\u0019y`â¯YÖ\u0094³Òb\u0085\u0086\u001ao\u0098·û`\u0089ÿÏCçA\u008e\u0003Ã\u0092\u0089\b\rÀ\u0081\u009b\"Lm\f\u0005vÎ'ó÷\u0003{¥º\u0006:\u008fÍÜ¼õ\u000eÝ\u008dx\u0019Ôq\u000bw£§\u0016¥ó\u008f\u0006ý\u001fÍm\r \u0006òÒÐLyÓ\u0005 \u000eÝx;\u0014o\u008f R\u0001i\u009fD³\u009c©Y\u009f\u0094(È\u009c\u009b&\u001a\u001fÝmv\u000eËâÆ5\u0092³×\u00949\u0012ã»wt§nÔwÀÉ\u0089\u0086o¯\u00103>\u0007(ÿ®êÜq£\u0006ßþQÉIc\u0003à\u0017m\u0007àS\u0093\u007f{ÃW\u001bF\u0001O 0ø\u00adQ\b¾ó\u0086Oë\u008f8\rc¤\u0014\u0004´!b<.Z\u000b\u000e\u0097À`¶,\u009b\u009fÙ¤1\u0005Gó=J¹\b\u0017  \"ç&VR\b\u009b«\r\u008c¡Í\u0014\f\u0007\u001d\u009b$ù<;\u001d\u001bÄØU¸¯4Jï\u0003èåÿ\u007f\u007f+\u0016mÆ\u009fîÞp\u0002\"e\u0091\u0098\t2f·Hþà¾ðÚ\b\u000eG¿\u0011÷~Þz@\u0017RÙÄéd®»|ëûsE\u0093\u009d8a\u0092äÖYê2#\u009eÌØ\u001aBþ\u00008x\u009dn\t»ðAÕ9{`\u008fð¤\u0003ëíîÈ K8ñØìo\u0005Ì\u0003m½ö\u0004®\u0089B¿-\u0012\u0089àICÃ\u0081»Î\u008d\u0018q.Û\u0017UnØ«\u0081\u0080±sÀâ_\u0084Se\u008eÛ%ôNÑT\u0087\u008b\u0019\u007f8A0\u000b\u0098\u000e\bÿæW\u0007¸qN\u0093\u0080\u0080A!\u0013\n\u0010n$N}Ð%AJ#\nóC|ëvdD×fñ\u001dI\u0000X4ÍÈ\u009fà%åf\u0005\u0093\rÀíë½\u0099EJ=\u0003µ¦ð<\u0080R \"5\u0089\u00054\u00839\u0019m6($Æ\u0004\u001cy\u0088,Xe/\u0007#ìã/Ò\u0007{Y&\u0004\tQÍ«ÝÌ¸V\u0004É+\u0005èZ ;\u001f\\¿Ç\u0004økëî+\u001c\u009dûV\u008cæhd÷úq\u001ea\u0090\u0091?ÜU)F\u009dò<°Ø½ù&$%\u0094å\u0092i¡\u0001Í\u0082Dm®ý\u0012ÁRÂ\u008a\u0092\\¾h¿Ü\u001aG\u0082\u0083Ã'\u0085ÙØ8Q\u0019\u0007++\u000f¤!¾Ð\u0007ú,©Ê\u008c\u0010<*L^\u0083,ð}\u0083hXf\u00ad«%óQ\b\u007f5`éKå\u0089A\f@\u0097EM\u0000óUp\u0090ð-*-x\u0000\u0011J\u0005ÑdDÀý\n\u0013:\u0094¾\u0093\u0091|×añ=\u00915\t(óùí\b\u0014\u009dö½äJ©\u0003çõ4:Lkr\u008dN?;\u009eò\u0099LõÇJ{\u001f®\u0017ù\u0084\\d»À\u0012\u0018\u0095ò×°\"\u000f.°6:?÷\u001b\u0084o\u001c1k,\u008a\u0002£&ãn=\u0094ÂgÎ\u0080\u0083Ï\u009d°,1º\u0089Îæ\u001d\u0017ì\u0005Ë©\u0007y\u0095\nì\u0086O)èc\u0013\u0089\u008c:\u0006áòNÐ}\u0097\u0006Í\u0015jçÔÿ+_ËQ\u0093HI*|\u0015u\tdY4\u001d#\u0003«Õ\u008dÿf\u0011µé×\u001bº¼$ \nÆ½F\u009bÔ\u008bÔã ø>\u0006nNüË/é\u001d¾ÃÝ\u009f<\u0001á·\u0096·ØÇÐ¿Â\u001a¢Â\u0089\u001alt6\u001eÊT*ý\u0015\u0005!åé\u0096.\u0019sß£Xq(\u0091lx\u0098\u008añ\u0092¾\u0096.ÞÄb\u0011ÄÅ!ñ\u000b\u0018[\fb\u008bòé?Ð\u0098a\u000bH¶÷×\u0096\u0080!\u0015}\u001c\u0090õ\u008b\u0006ÍÃO7P¯\u0006\u0005\u0016ÐÜu\u0098\u0006\u009dW\b\"M@\b\u001bÖ\u001d#£8T²\u001a(¡È\u0097\u001cÑ<SÇ~'\u0005N\u001f\u0012¹ª°¼Ó\u008f(î\u001bç\u008c\u000fmð\u001cr\u008bCP\u0087\u001eã±\u0005÷¾)\u0006Ì*pHQ'\u0018k] \b\u0011\"\u009d-ù°ºô\u0094\u001eV:ÁDq\u0019\u001aÞ\u0085ç\u0006ÎÀ³Ù¶\u0011\u0007è\u0082¾Úo_w";
      int var6 = "ì:Pä\u000f¿^\u009e\u008bÇ®2\u007fù4en:;´\u0099*=lÇ\"·1üÁ\bÎ`\u0085\u0017Q<\u0084\u0000ã\u0014\u0012Gví¶.à\u000b¤âxUAó´cq´±\t!óÞ\u0081K¬ÿäâ#ë`\u0095\u0001Â\n~\frB®Çª°©\u0004{gÜ\u0003\u001f@íz\u008bAKÉAàS\u001f\u001e^k([Ði\u0001¯Ç\u001dÀ?w\t\\Ý \u0089Þ\u0016Û\u0002\u008eÞº\u0088lâ²M×½-oKHÚEÄ%\u0082\n-)\u0018«\u0084uIF\u008f\u0001à\u009dîúí\t³ôïs\u001dê{tÂÈÕû`è\u009f_\b`¯?¦Ö·Öqh\u0081?Ã.Ä&)Õ³ái\bf÷\u0015\u008ec¤6Ø³cì[Nö±õÇÛ\u0016£\u0088Ryk\u00023ÄÇ\u0007\u000e\u0014\u0096Û<aYK»ï\u008a\u0095\u0000Ew<\u007fÞR\u008c£\u0013!\u0096\u0006aÏýÏtè$\u009f¿t÷\\\u0002W\u0003éNÍHÊ¼k\u0097O[çQ\u0016\u0006}+=\u0091ÄK¨~'ã\u0081\u0000£\u008b\u0006U®cìì\u0010\u0011,¥\u001a/ñÔ\u009cügd~gâSì=\u0011\u000b=wAoÓ³Å\u009f¢\nË\u0006ÑÆÓÕ%\u0094\u0006\u0091\u0090ÅW!é\u000b¿\u00135ã]\"\u0014\u00ad\u0098L\u008c\u0005\u0006Ó\u0091\u008dE\"Ñ±½6n.k\f|!a\u0096Ðz%àx\u008at¯Ð£ÛÅM/\u0093\u0089D\u0090|\ní\u009c\u0014K ¤·\u0091Õ\u008dÓñná\u0007\u0096_\t±¸¤¢ï\u0006X¶\u0092×*M\u000f§B*·Õj,<\u0098µIÏèçÊ\u00065\"òZ1H\u001dâ¹ª,\u00916a'Ms$*\u007fâK.G\"x°\u009dMm¾MXÞK0\u0003±Þ5\u0006\u0005²\u000e{Ä\u0001\u0006C\u0005\u0081\u00ado\u009b%\u0081\bÅ7s÷£í\u000f\u009dk¸rX\u0096â/a\u008d?ÿþ,ú×Ú_,Ó\u0019\u0015Í\u0010E½\u009dí\nE\tE\u0018(\u008eÈ\u008eh\u0004\u0004\u0093}å!\bµ\u009c²\u0010D=¡\"\u0005\b×~rÛ\u0019y`â¯YÖ\u0094³Òb\u0085\u0086\u001ao\u0098·û`\u0089ÿÏCçA\u008e\u0003Ã\u0092\u0089\b\rÀ\u0081\u009b\"Lm\f\u0005vÎ'ó÷\u0003{¥º\u0006:\u008fÍÜ¼õ\u000eÝ\u008dx\u0019Ôq\u000bw£§\u0016¥ó\u008f\u0006ý\u001fÍm\r \u0006òÒÐLyÓ\u0005 \u000eÝx;\u0014o\u008f R\u0001i\u009fD³\u009c©Y\u009f\u0094(È\u009c\u009b&\u001a\u001fÝmv\u000eËâÆ5\u0092³×\u00949\u0012ã»wt§nÔwÀÉ\u0089\u0086o¯\u00103>\u0007(ÿ®êÜq£\u0006ßþQÉIc\u0003à\u0017m\u0007àS\u0093\u007f{ÃW\u001bF\u0001O 0ø\u00adQ\b¾ó\u0086Oë\u008f8\rc¤\u0014\u0004´!b<.Z\u000b\u000e\u0097À`¶,\u009b\u009fÙ¤1\u0005Gó=J¹\b\u0017  \"ç&VR\b\u009b«\r\u008c¡Í\u0014\f\u0007\u001d\u009b$ù<;\u001d\u001bÄØU¸¯4Jï\u0003èåÿ\u007f\u007f+\u0016mÆ\u009fîÞp\u0002\"e\u0091\u0098\t2f·Hþà¾ðÚ\b\u000eG¿\u0011÷~Þz@\u0017RÙÄéd®»|ëûsE\u0093\u009d8a\u0092äÖYê2#\u009eÌØ\u001aBþ\u00008x\u009dn\t»ðAÕ9{`\u008fð¤\u0003ëíîÈ K8ñØìo\u0005Ì\u0003m½ö\u0004®\u0089B¿-\u0012\u0089àICÃ\u0081»Î\u008d\u0018q.Û\u0017UnØ«\u0081\u0080±sÀâ_\u0084Se\u008eÛ%ôNÑT\u0087\u008b\u0019\u007f8A0\u000b\u0098\u000e\bÿæW\u0007¸qN\u0093\u0080\u0080A!\u0013\n\u0010n$N}Ð%AJ#\nóC|ëvdD×fñ\u001dI\u0000X4ÍÈ\u009fà%åf\u0005\u0093\rÀíë½\u0099EJ=\u0003µ¦ð<\u0080R \"5\u0089\u00054\u00839\u0019m6($Æ\u0004\u001cy\u0088,Xe/\u0007#ìã/Ò\u0007{Y&\u0004\tQÍ«ÝÌ¸V\u0004É+\u0005èZ ;\u001f\\¿Ç\u0004økëî+\u001c\u009dûV\u008cæhd÷úq\u001ea\u0090\u0091?ÜU)F\u009dò<°Ø½ù&$%\u0094å\u0092i¡\u0001Í\u0082Dm®ý\u0012ÁRÂ\u008a\u0092\\¾h¿Ü\u001aG\u0082\u0083Ã'\u0085ÙØ8Q\u0019\u0007++\u000f¤!¾Ð\u0007ú,©Ê\u008c\u0010<*L^\u0083,ð}\u0083hXf\u00ad«%óQ\b\u007f5`éKå\u0089A\f@\u0097EM\u0000óUp\u0090ð-*-x\u0000\u0011J\u0005ÑdDÀý\n\u0013:\u0094¾\u0093\u0091|×añ=\u00915\t(óùí\b\u0014\u009dö½äJ©\u0003çõ4:Lkr\u008dN?;\u009eò\u0099LõÇJ{\u001f®\u0017ù\u0084\\d»À\u0012\u0018\u0095ò×°\"\u000f.°6:?÷\u001b\u0084o\u001c1k,\u008a\u0002£&ãn=\u0094ÂgÎ\u0080\u0083Ï\u009d°,1º\u0089Îæ\u001d\u0017ì\u0005Ë©\u0007y\u0095\nì\u0086O)èc\u0013\u0089\u008c:\u0006áòNÐ}\u0097\u0006Í\u0015jçÔÿ+_ËQ\u0093HI*|\u0015u\tdY4\u001d#\u0003«Õ\u008dÿf\u0011µé×\u001bº¼$ \nÆ½F\u009bÔ\u008bÔã ø>\u0006nNüË/é\u001d¾ÃÝ\u009f<\u0001á·\u0096·ØÇÐ¿Â\u001a¢Â\u0089\u001alt6\u001eÊT*ý\u0015\u0005!åé\u0096.\u0019sß£Xq(\u0091lx\u0098\u008añ\u0092¾\u0096.ÞÄb\u0011ÄÅ!ñ\u000b\u0018[\fb\u008bòé?Ð\u0098a\u000bH¶÷×\u0096\u0080!\u0015}\u001c\u0090õ\u008b\u0006ÍÃO7P¯\u0006\u0005\u0016ÐÜu\u0098\u0006\u009dW\b\"M@\b\u001bÖ\u001d#£8T²\u001a(¡È\u0097\u001cÑ<SÇ~'\u0005N\u001f\u0012¹ª°¼Ó\u008f(î\u001bç\u008c\u000fmð\u001cr\u008bCP\u0087\u001eã±\u0005÷¾)\u0006Ì*pHQ'\u0018k] \b\u0011\"\u009d-ù°ºô\u0094\u001eV:ÁDq\u0019\u001aÞ\u0085ç\u0006ÎÀ³Ù¶\u0011\u0007è\u0082¾Úo_w"
         .length();
      char var3 = 25;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var29;
            label47: {
               char[] var16 = var10000.toCharArray();
               int var10003 = var16.length;
               int var8 = 0;
               var29 = var16;
               int _vf_len_1 = var10003;
               char[] var41;
               int var10004;
               if (var10003 <= 1) {
                  var41 = var16;
                  var10004 = var8;
               } else {
                  var29 = var16;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var41 = var16;
                  var10004 = var8;
               }

               while (true) {
                  var41[var10004] = (char)(var41[var10004] ^ switch (var8 % 7) {
                     case 0 -> 92;
                     case 1 -> 55;
                     case 2 -> 58;
                     case 3 -> 68;
                     case 4 -> 106;
                     case 5 -> 49;
                     default -> 72;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var41 = var29;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var41 = var29;
                     var10004 = var8;
                  }
               }
            }

            String var48 = new String(var29).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var48;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     b = new String[95];
                     int var12 = -672158230;
                     var10001 = 672152831;
                     int var35 = (int)var0;
                     P = "Custom";
                     int var13 = -672158268;
                     var10001 = 672164776;
                     int var36 = (int)var0;
                     B = "Original";
                     int var14 = -672158292;
                     var10001 = -672142404;
                     int var37 = (int)var0;
                     W = "Accent";
                     long var38 = -5659191067645321202L ^ var0;
                     byte var26 = -1;
                     c = var38;
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var48;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "l\u0014kÛÅÆ2é×`\u0006Dæ3\u0014*\u0086";
                  var6 = "l\u0014kÛÅÆ2é×`\u0006Dæ3\u0014*\u0086".length();
                  var3 = '\n';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

   public static record Colours(SkyMode r, dev.purxiy.core.setting.ModeSetting q, ColorSetting G) {
      private static final String[] a;
      private static final String[] b;

      public boolean original() {
         long var1 = 71165120267001L;
         int var10001 = 1807193160 - (char)-23257;
         int var10002 = -1807193160 - -((char)-1048);
         int var10003 = (int)var1;
         return this.q.is("Original");
      }

      public int colour() {
         long var1 = 54869882865723L;
         int var10001 = 1675729950 - (char)-2500;
         int var10002 = -1675729950 - -((char)-21923);
         int var10003 = (int)var1;
         return (this.q.is("Accent") ? dev.purxiy.ui.theme.ThemeUniforms.accent() : this.G.get()) & 16777215;
      }

      public SkyMode style() {
         return this.r;
      }

      public dev.purxiy.core.setting.ModeSetting mode() {
         return this.q;
      }

      public ColorSetting own() {
         return this.G;
      }
      static {
         _vf_static: {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "ØW\u0087ò&\u0017\bÍ+àL\u0086\u0098Ìã";
         int var4 = "ØW\u0087ò&\u0017\bÍ+àL\u0086\u0098Ìã".length();
         char var1 = 6;
         int var0 = -1;

         while (true) {
            char[] var16;
            label38: {
               char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var16 = var10001;
               int var10 = var10003;
               char[] var23;
               int var10004;
               if (var10003 <= 1) {
                  var23 = var10001;
                  var10004 = var6;
               } else {
                  var16 = var10001;
                  var10 = var10003;
                  if (var10003 <= var6) {
                     break label38;
                  }

                  var23 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                     case 0 -> 85;
                     case 1 -> 122;
                     case 2 -> 60;
                     case 3 -> 61;
                     case 4 -> 48;
                     case 5 -> 83;
                     default -> 63;
                  });
                  var6++;
                  if (var10 == 0) {
                     var10004 = var10;
                     var23 = var16;
                  } else {
                     if (var10 <= var6) {
                        break;
                     }

                     var23 = var16;
                     var10004 = var6;
                  }
               }
            }

            String var30 = new String(var16).intern();
            byte var14 = -1;
            var5[var3++] = var30;
            if ((var0 += var1) >= var4) {
               a = var5;
               b = new String[2];
               break _vf_static;
            }

            var1 = var2.charAt(var0);
         }
      
         }
      }

   }
}
