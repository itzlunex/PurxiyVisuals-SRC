package dev.purxiy.features.weather;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_C;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import dev.purxiy.loader.fabric.bridge.MixinOwnedSoundIdentity;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import java.util.List;
import org.joml.Matrix4f;

public final class WeatherModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting t;
   public final dev.purxiy.core.setting.NumberSetting O;
   public final dev.purxiy.core.setting.NumberSetting B;
   public final dev.purxiy.core.setting.NumberSetting J;
   public final dev.purxiy.core.setting.NumberSetting o;
   public final dev.purxiy.core.setting.BooleanSetting N;
   public final dev.purxiy.core.setting.NumberSetting Z;
   public final dev.purxiy.core.setting.BooleanSetting H;
   public final dev.purxiy.core.setting.BooleanSetting j;
   public final dev.purxiy.core.setting.NumberSetting f;
   public final dev.purxiy.core.setting.BooleanSetting x;
   public final dev.purxiy.core.setting.NumberSetting Q;
   public static boolean P;
   private static final String[] a;
   private static final String[] b;

   public WeatherModule() {
      super("weather", "Weather", "Sculpt the weather: glassy rain, soft snowfall and ember showers", "cloud-rain");

            int var1x = 0;
long var1 = 115511956038969L;
      long var3 = var1 ^ 35903366349629L;
      long var10001 = var1 ^ 92179232802276L;
      int var5 = (int)((var1 ^ 92179232802276L) >>> 48);
      int var6 = (int)((var1 ^ 92179232802276L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 28142925264656L;
      int var10 = 1189329180 + (char)-3546;

      dev.purxiy.loader.fabric.module.FeatureModule var11 = this.section("Weather");
      String[] var132 = new String[3];
      var132[0] = "Rain";
      var132[1] = "Snow";
      var132[2] = "Fire";
      this.t = var11.mode("mode", "Weather", "Choose the atmosphere around you", "Rain", var132);
      this.O = this.number("intensity", "Intensity", "From a gentle shower to heavy precipitation", 1.0, 0.1, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.B = this.number("wind", "Wind", "The strength of the moving gusts", 0.45, 0.0, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.J = this.number("size", "Drop size", "The size of droplets, crystals and embers", 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.o = this.number("range", "Range", "How far around you the drops fall, in blocks", 24.0, 8.0, 40.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.INTEGER);
      dev.purxiy.loader.fabric.module.FeatureModule var12 = this.section("Surfaces");
      this.N = var12.bool("ground", "Ground effects", "Glassy wet ground, snow or embers, far and wide", true);
      this.Z = this.number("coverage", "Coverage", "How much of the open ground is covered", 0.85, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.H = this.bool("reflections", "Reflections", "Mirror the scenery, not only the sky", true);
      dev.purxiy.loader.fabric.module.FeatureModule var13 = this.section("Storm");
      this.j = var13.bool("storm", "Thunderstorm", "Branching lightning with distant rolling thunder", false);
      this.f = this.number(
         "lightning", "Lightning", "Brightness of the lightning and its glow; zero turns flashes off", 0.65, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT
      );
      dev.purxiy.loader.fabric.module.FeatureModule var14 = this.section("Sound");
      this.x = var14.bool("sound", "Weather sounds", "Original soundscapes that follow the weather", true);
      this.Q = this.number("volume", "Volume", "Also follows Minecraft's Weather and Master volume", 0.65, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.Z.visibleWhen(this.N::enabled);
      this.H.visibleWhen(() -> {
         boolean var3x = false;
         return this.N.enabled() && this.t.is(a(562159230 - 30219, 562159230 - (char)-15994, (int)var3));
      });
      this.j.visibleWhen(() -> this.t.is(a(-806080500 - -27730, -806080500 - -((char)-18231), (int)var8)));
      this.f.visibleWhen(() -> {
         long var4 = (long)var5 << 48 | (long)var6 << 32 >>> 16 | (long)var7 << 48 >>> 48;
         boolean var6x = false;
         return this.t.is(a(1619631990 + 20258, 1619631990 + 2284, (int)var4)) && this.j.enabled();
      });
      this.Q.visibleWhen(this.x::enabled);
   }

   @Override
   protected void onDisable() {
      WeatherSounds.stop();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(
         MixinVisualAssetSizeLimit.install(
            var1,
            List.of(
               "assets/purxiy/sounds/weather/fire.ogg",
               "assets/purxiy/sounds/weather/rain.ogg",
               "assets/purxiy/sounds/weather/snow.ogg",
               "assets/purxiy/sounds/weather/thunder_1.ogg",
               "assets/purxiy/sounds/weather/thunder_2.ogg",
               "assets/purxiy/sounds/weather/thunder_3.ogg",
               "assets/purxiy/sounds/weather/wind.ogg"
            )
         )
      );
      var1.own(MixinOwnedSoundIdentity.install(var1, "assets/purxiy/sound-events-weather.json"));
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/weather_atmosphere.fsh",
               "shaders/core/weather_atmosphere.vsh",
               "shaders/core/weather_particles.fsh",
               "shaders/core/weather_particles.vsh",
               "shaders/core/weather_sky.fsh",
               "shaders/core/weather_surface.fsh",
               "shaders/core/weather_surface.vsh",
               "shaders/include/weather_atmosphere.glsl",
               "shaders/include/weather_surface.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      WeatherPipeline4.install(this, var1);
      var1.own(WeatherPipeline4::uninstall);
      var1.own(WeatherPipeline3::releaseResources);
      var1.own(WeatherPipeline::releaseResources);
      var1.own(WeatherPipeline2::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(0, (var0, var1x, var2x, var3) -> {
         WeatherPipeline.capture(new Matrix4f(var1x), new Matrix4f(var2x));
         WeatherPipeline2.capture(var1x, var2x);
         WeatherPipeline4.capture(var1x, var2x);
      }));
      var1.own(MixinListener_Y1.PARTICLES.subscribe(-100, (var0, var1x, var2x) -> {
         WeatherPipeline.addPass(var0, var1x, var2x);
         WeatherPipeline2.addPass(var0, var1x, var2x);
      }));
      var1.own(MixinListener_Y1.PARTICLES.subscribe(100, WeatherPipeline4::addPass));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(0, () -> {
         WeatherPipeline2.renderAfterLevel();
         WeatherPipeline4.renderAfterLevel();
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(WeatherSounds::tick));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onDisconnect(var0 -> {
         WeatherSounds.stop();
         WeatherPipeline4.close();
         WeatherPipeline2.close();
         WeatherPipeline.close();
      }));
      var1.own(MixinListener_C.install(new MixinListener_C.i() {
         @Override
         public boolean hideVanillaClouds() {
            return WeatherPipeline.hideVanillaClouds();
         }
      }));
   }
   static {
      String[] var5 = new String[64];
      int var3 = 0;
      String var2 = "Ì\u009e0r\u000f¯d-y\u0098\u0096ÖnD\u009e\u0019AÌ§ò`y\u009a\u0015\u009fÜ·\u0089U\u000f\u0086Ù\rc%[<}í\f\u00817¦\u0014-æE.êe\u0004ä\u0017üí%\u009c\u0093\u001e%\u009e\u001bÈ\u0010½½;Öl\u007f¶Q\ré*èLi=f5Ý<b\u007f\u0019÷YéD?\u001a\u0019,5\u0089#¼¯×ã\u0089:ÔJç \u008d\u0089;Ék¯Çwy°1o\u0095¤\u008dÔÑlÓ\u0098²\u001c\u0088ÒÆ´¤ÒØ\u00ad|/\u0005ÑÝ\u0087±\u0091Å\râÿ\u009aV\u0000àWëæÝ d\u0080àß\r\"Ããï+MsÚàNï\u0018£h6d\u0089k¬ékïx \u0080îßóçá\u00881t0ÜÕ\u008dÊ\u0000º\u000e]j¹\u0015fx\u0010\u009dk\u007f\u008bÐÅ1U@e\u008aS\u001dõ3.ö\u0092ò8ÔC¬Ë«UMm°y@Þ)ÊuaDwÆ~\u009fx,\u008aà¼%1ÚQAÐËow\u0018k\u0087Zhuk1Í´NÂ6\u0005àB9ì\t6=ÖÄL\u0090\nk{\u000b[\u0095\u00828«\u0080\u0006hN\u0094\u0017 \u0003\u008d¯\u009félI\u0080L\u0006Û\u0013m\u0012\u001c¡\u008d>\u001aÕ\u001bë¹¡¥]xM0\r-^\u0005P{õ¬5\bçò6\u00968\u007f\u0092Ù\u0005\u0099¯ÖR\u0001%\u008e\u0085\\çÖCÁ\u001b\u009cÜ\u001fúèú&á\u001fÿh*\u000414m\u0014¼\u0018Nû\u0099oëùõv,0\u0006ïÊ\u009a\u0081ë\u008b,YÿW\u008bó\u0091\u0095ãÄ]ü÷v\u008f\u0000aÏ|å\u0087\u009b\u0087$ØºBÎÍ\u0001L\u001d05î$\\Ú\u00865\u001c\u001ehB\u0001\u0004\u009dÕq¶\u0005\u0085!q\u0083õ)ÊHQc¤$=»©bXÚÀÃ\u0081/mÑ\f\u0085\u0099\u0093â\u0097\u0005\u0089\u0087\u0083xU}ùÑ\u0013wñ¼&\u001d¬\u001c$®½\u001a\u0099_¬\u009f\u0098\u009c\u0004\u009b{\f$!X)\u008béÉÖ¸Ö2º³=\u0005är\u0007@z\u008ayÂ\u0004\u0090\u009c÷h\fæ\u0014Ä¦\u0013\u00176F\u0095\t\u0015ú*\u0005õ-éø\u0082\u0004#$Û\b\u001a\næzb\u0094\u008f\u0019$*ðñU¬»\u000f®\u0019\u00862py´'\u0012iþ\u0098Ñ\u009a\u0011 \u0013\\\u0095®w7\u001dEô\u0084ô\fËoòE\u001fòÌLû\u008bÌ\u0094\u0094ï{\u008cò\u001b¦o\u0005*]\u0080®â'i;âI@¶|Ûàl\u0014vý\u0085\u001flî\r\u0011\u0019É¢5qÔÚ¿\u0000Zé\u008d\t\u0092\u0088\u008e¡M\u007f\u000b\"\u008c6^è×\u0082\u008e]´½Äd\u008eü`|\u0002\u0085ë¢%\u0006j\u007f[\u008e÷7\u008ao\u0005¹\fð%Ýs69\u009b\u0098h`©³¹\u0017<G¼VL\t\u0002ôIê\u009d\u0016!Ó¾£/5õQ«=\u001d5]\u0007Û%06\u0017\\;*-'(³XÉ\u0010J¦öX¿\u0000R;ô¼]\u001c~\u008a»å<.\u0096_\u000b\u00132sæQf\"HÉ´\u008c¹\u0018\u001c\u0004ñ\u0006qÎ\u0007Y\nDÓ\u0099àê\u0006%Kç±D\u008d\b¶V8\u0002ùíª\u008b\u0004å*~I\b¹\u0089Ï£\u0090¸ôu'ÙP¶]\u008b\u0014jñé\u0081±Q=\u008f\u009cOH*\u0082Î\u00139ÕB(¬×1\tÅ/²NDàÀ\u009fã¯\t«\u009cd\u0090G\u001cµP\u008e\u0004Ü\u0094ß\u009d\u0006h\u0092Z4\u0093<*¿\u009dzä\u0012#Y\u0017\u008f]}Ê¤ü¯!.çN)ÀQ¬a\u0007=z~·\u009cç3ÃÜp\u001f\u0083]Åç1×+o²¿(a¡æ\u0000\u0086VB1Ò)þr\u001es\u0010\u0080%Fô¡[AjYg¨yl\u0000×n\u009bûÊuã\u008f'Å@\\K[\u001dsY«ª¾\\ÅÍÿÕ?íË×è²UdN4u\u007f\u0088¢å\u0005&\fqÔ×^\u009b0¸¤«ãM&]M\u0083ZïÝSGÆ§\u0095ñ>\u0000\f9\\P\u0007ð\"\u0014&MêµÂÂU=¼õD¨ø¤ü\u009a\u0095ø GF&wÒ\u008fÆ\u0017¬kÁ)\u0094ð\n¦¥\u0007\u000f2\u0012\u0012µ\f&\u000esi\u001dK{Ó\"é\u001d!CÙÐ\u0089\u0004@qÜ &çòyÓï.\u0090h&´©\u0000î\u0082\\\u000e\u009eº\u0000B'\u0092©\u0005SxÐB\u0085\u0004gÑ\u0093F[\u001cÜh\u001c\u007f\u001d \u008d\u0018.wÈ\u008b\u000f#2r6ÿ%ñ®\u0095Çê©\u0099â4X\u001b\u0007\u000e\u007f\u0097\u0080`\u0001\u0096ù%k\\*Sÿt%\u0012\u0006Ï\u0097¤M\u008fÚUä&ýÏ\u001aÂý\u0083|ûZv?z¬Ý\u0084!IÜ}\u008còq÷\u0016l< ËÌqó +µäÿ\u0081\u0007ç?8»¾\u001a´èÖw\u008fC©\u0091\"´fÙ/'¤\t(í0¾ÍÙäè¤\u000b\u0014ØO\u0091\u0012µ1Î¨@Ë#çæ3òzÁ;5\u0002°\u0012ÅTÈ;úiU\u0086¸\u0088TÊ\u0019ã¤\u008b/té\u0091\u0000©\u009d9#5\u0087iÞ1DR\u0085/¦·\u0007à\u0090\u00adñ»4Ü\u0094ÃÑ£©Î².íÀ±\u0007\u000bküs\tÈµ¾_wTêý{\t\u0097øqö\u008eaÕ[\u009c\u0004ô°\u0089Þ$\u007fÚÊB>\u0003«6\"ê.Ó\u0087Ì\u008f.\u0093ZV8ÃR´[,\u0015n¶\u0012ï½MÆ\u0016Y¸\u0007\u0015æÍN¨SÌ\u0005í}\\ªy";
      int var4 = "Ì\u009e0r\u000f¯d-y\u0098\u0096ÖnD\u009e\u0019AÌ§ò`y\u009a\u0015\u009fÜ·\u0089U\u000f\u0086Ù\rc%[<}í\f\u00817¦\u0014-æE.êe\u0004ä\u0017üí%\u009c\u0093\u001e%\u009e\u001bÈ\u0010½½;Öl\u007f¶Q\ré*èLi=f5Ý<b\u007f\u0019÷YéD?\u001a\u0019,5\u0089#¼¯×ã\u0089:ÔJç \u008d\u0089;Ék¯Çwy°1o\u0095¤\u008dÔÑlÓ\u0098²\u001c\u0088ÒÆ´¤ÒØ\u00ad|/\u0005ÑÝ\u0087±\u0091Å\râÿ\u009aV\u0000àWëæÝ d\u0080àß\r\"Ããï+MsÚàNï\u0018£h6d\u0089k¬ékïx \u0080îßóçá\u00881t0ÜÕ\u008dÊ\u0000º\u000e]j¹\u0015fx\u0010\u009dk\u007f\u008bÐÅ1U@e\u008aS\u001dõ3.ö\u0092ò8ÔC¬Ë«UMm°y@Þ)ÊuaDwÆ~\u009fx,\u008aà¼%1ÚQAÐËow\u0018k\u0087Zhuk1Í´NÂ6\u0005àB9ì\t6=ÖÄL\u0090\nk{\u000b[\u0095\u00828«\u0080\u0006hN\u0094\u0017 \u0003\u008d¯\u009félI\u0080L\u0006Û\u0013m\u0012\u001c¡\u008d>\u001aÕ\u001bë¹¡¥]xM0\r-^\u0005P{õ¬5\bçò6\u00968\u007f\u0092Ù\u0005\u0099¯ÖR\u0001%\u008e\u0085\\çÖCÁ\u001b\u009cÜ\u001fúèú&á\u001fÿh*\u000414m\u0014¼\u0018Nû\u0099oëùõv,0\u0006ïÊ\u009a\u0081ë\u008b,YÿW\u008bó\u0091\u0095ãÄ]ü÷v\u008f\u0000aÏ|å\u0087\u009b\u0087$ØºBÎÍ\u0001L\u001d05î$\\Ú\u00865\u001c\u001ehB\u0001\u0004\u009dÕq¶\u0005\u0085!q\u0083õ)ÊHQc¤$=»©bXÚÀÃ\u0081/mÑ\f\u0085\u0099\u0093â\u0097\u0005\u0089\u0087\u0083xU}ùÑ\u0013wñ¼&\u001d¬\u001c$®½\u001a\u0099_¬\u009f\u0098\u009c\u0004\u009b{\f$!X)\u008béÉÖ¸Ö2º³=\u0005är\u0007@z\u008ayÂ\u0004\u0090\u009c÷h\fæ\u0014Ä¦\u0013\u00176F\u0095\t\u0015ú*\u0005õ-éø\u0082\u0004#$Û\b\u001a\næzb\u0094\u008f\u0019$*ðñU¬»\u000f®\u0019\u00862py´'\u0012iþ\u0098Ñ\u009a\u0011 \u0013\\\u0095®w7\u001dEô\u0084ô\fËoòE\u001fòÌLû\u008bÌ\u0094\u0094ï{\u008cò\u001b¦o\u0005*]\u0080®â'i;âI@¶|Ûàl\u0014vý\u0085\u001flî\r\u0011\u0019É¢5qÔÚ¿\u0000Zé\u008d\t\u0092\u0088\u008e¡M\u007f\u000b\"\u008c6^è×\u0082\u008e]´½Äd\u008eü`|\u0002\u0085ë¢%\u0006j\u007f[\u008e÷7\u008ao\u0005¹\fð%Ýs69\u009b\u0098h`©³¹\u0017<G¼VL\t\u0002ôIê\u009d\u0016!Ó¾£/5õQ«=\u001d5]\u0007Û%06\u0017\\;*-'(³XÉ\u0010J¦öX¿\u0000R;ô¼]\u001c~\u008a»å<.\u0096_\u000b\u00132sæQf\"HÉ´\u008c¹\u0018\u001c\u0004ñ\u0006qÎ\u0007Y\nDÓ\u0099àê\u0006%Kç±D\u008d\b¶V8\u0002ùíª\u008b\u0004å*~I\b¹\u0089Ï£\u0090¸ôu'ÙP¶]\u008b\u0014jñé\u0081±Q=\u008f\u009cOH*\u0082Î\u00139ÕB(¬×1\tÅ/²NDàÀ\u009fã¯\t«\u009cd\u0090G\u001cµP\u008e\u0004Ü\u0094ß\u009d\u0006h\u0092Z4\u0093<*¿\u009dzä\u0012#Y\u0017\u008f]}Ê¤ü¯!.çN)ÀQ¬a\u0007=z~·\u009cç3ÃÜp\u001f\u0083]Åç1×+o²¿(a¡æ\u0000\u0086VB1Ò)þr\u001es\u0010\u0080%Fô¡[AjYg¨yl\u0000×n\u009bûÊuã\u008f'Å@\\K[\u001dsY«ª¾\\ÅÍÿÕ?íË×è²UdN4u\u007f\u0088¢å\u0005&\fqÔ×^\u009b0¸¤«ãM&]M\u0083ZïÝSGÆ§\u0095ñ>\u0000\f9\\P\u0007ð\"\u0014&MêµÂÂU=¼õD¨ø¤ü\u009a\u0095ø GF&wÒ\u008fÆ\u0017¬kÁ)\u0094ð\n¦¥\u0007\u000f2\u0012\u0012µ\f&\u000esi\u001dK{Ó\"é\u001d!CÙÐ\u0089\u0004@qÜ &çòyÓï.\u0090h&´©\u0000î\u0082\\\u000e\u009eº\u0000B'\u0092©\u0005SxÐB\u0085\u0004gÑ\u0093F[\u001cÜh\u001c\u007f\u001d \u008d\u0018.wÈ\u008b\u000f#2r6ÿ%ñ®\u0095Çê©\u0099â4X\u001b\u0007\u000e\u007f\u0097\u0080`\u0001\u0096ù%k\\*Sÿt%\u0012\u0006Ï\u0097¤M\u008fÚUä&ýÏ\u001aÂý\u0083|ûZv?z¬Ý\u0084!IÜ}\u008còq÷\u0016l< ËÌqó +µäÿ\u0081\u0007ç?8»¾\u001a´èÖw\u008fC©\u0091\"´fÙ/'¤\t(í0¾ÍÙäè¤\u000b\u0014ØO\u0091\u0012µ1Î¨@Ë#çæ3òzÁ;5\u0002°\u0012ÅTÈ;úiU\u0086¸\u0088TÊ\u0019ã¤\u008b/té\u0091\u0000©\u009d9#5\u0087iÞ1DR\u0085/¦·\u0007à\u0090\u00adñ»4Ü\u0094ÃÑ£©Î².íÀ±\u0007\u000bküs\tÈµ¾_wTêý{\t\u0097øqö\u008eaÕ[\u009c\u0004ô°\u0089Þ$\u007fÚÊB>\u0003«6\"ê.Ó\u0087Ì\u008f.\u0093ZV8ÃR´[,\u0015n¶\u0012ï½MÆ\u0016Y¸\u0007\u0015æÍN¨SÌ\u0005í}\\ªy"
         .length();
      char var1 = '2';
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
                     case 0 -> 31;
                     case 1 -> 58;
                     case 2 -> 80;
                     case 3 -> 104;
                     case 4 -> 62;
                     case 5 -> 8;
                     default -> 9;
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
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "2¸\u009dÔ80\u001fB;5}h\u0007\u0018Ø3Ó\u001fù\u0001Þ0ûäh\u001a?\u0010\u0011\u009d×\u0086²\u0085x×(ì²\u0010ÓL\u008f²QA¬\u0019Ç·@fúS";
                  var4 = "2¸\u009dÔ80\u001fB;5}h\u0007\u0018Ø3Ó\u001fù\u0001Þ0ûäh\u001a?\u0010\u0011\u009d×\u0086²\u0085x×(ì²\u0010ÓL\u008f²QA¬\u0019Ç·@fúS"
                     .length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -12697) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 20;
            case 1 -> 61;
            case 2 -> 129;
            case 3 -> 209;
            case 4 -> 90;
            case 5 -> 183;
            case 6 -> 232;
            case 7 -> 166;
            case 8 -> 102;
            case 9 -> 229;
            case 10 -> 73;
            case 11 -> 74;
            case 12 -> 78;
            case 13 -> 148;
            case 14 -> 89;
            case 15 -> 87;
            case 16 -> 197;
            case 17 -> 24;
            case 18 -> 34;
            case 19 -> 95;
            case 20 -> 152;
            case 21 -> 101;
            case 22 -> 167;
            case 23 -> 124;
            case 24 -> 237;
            case 25 -> 79;
            case 26 -> 22;
            case 27 -> 249;
            case 28 -> 253;
            case 29 -> 218;
            case 30 -> 84;
            case 31 -> 4;
            case 32 -> 245;
            case 33 -> 75;
            case 34 -> 9;
            case 35 -> 187;
            case 36 -> 25;
            case 37 -> 59;
            case 38 -> 224;
            case 39 -> 21;
            case 40 -> 123;
            case 41 -> 13;
            case 42 -> 60;
            case 43 -> 103;
            case 44 -> 15;
            case 45 -> 47;
            case 46 -> 145;
            case 47 -> 186;
            case 48 -> 68;
            case 49 -> 133;
            case 50 -> 6;
            case 51 -> 127;
            case 52 -> 142;
            case 53 -> 195;
            case 54 -> 239;
            case 55 -> 196;
            case 56 -> 247;
            case 57 -> 83;
            case 58 -> 112;
            case 59 -> 70;
            case 60 -> 171;
            case 61 -> 42;
            case 62 -> 168;
            case 63 -> 54;
            case 64 -> 53;
            case 65 -> 80;
            case 66 -> 106;
            case 67 -> 71;
            case 68 -> 128;
            case 69 -> 165;
            case 70 -> 175;
            case 71 -> 40;
            case 72 -> 215;
            case 73 -> 151;
            case 74 -> 82;
            case 75 -> 52;
            case 76 -> 41;
            case 77 -> 228;
            case 78 -> 107;
            case 79 -> 45;
            case 80 -> 158;
            case 81 -> 208;
            case 82 -> 131;
            case 83 -> 105;
            case 84 -> 125;
            case 85 -> 86;
            case 86 -> 254;
            case 87 -> 169;
            case 88 -> 202;
            case 89 -> 50;
            case 90 -> 185;
            case 91 -> 29;
            case 92 -> 96;
            case 93 -> 93;
            case 94 -> 138;
            case 95 -> 77;
            case 96 -> 115;
            case 97 -> 33;
            case 98 -> 173;
            case 99 -> 32;
            case 100 -> 132;
            case 101 -> 155;
            case 102 -> 55;
            case 103 -> 48;
            case 104 -> 246;
            case 105 -> 217;
            case 106 -> 43;
            case 107 -> 37;
            case 108 -> 214;
            case 109 -> 172;
            case 110 -> 8;
            case 111 -> 7;
            case 112 -> 157;
            case 113 -> 18;
            case 114 -> 130;
            case 115 -> 222;
            case 116 -> 150;
            case 117 -> 76;
            case 118 -> 58;
            case 119 -> 181;
            case 120 -> 104;
            case 121 -> 198;
            case 122 -> 226;
            case 123 -> 184;
            case 124 -> 143;
            case 125 -> 240;
            case 126 -> 244;
            case 127 -> 91;
            case 128 -> 64;
            case 129 -> 211;
            case 130 -> 44;
            case 131 -> 108;
            case 132 -> 98;
            case 133 -> 170;
            case 134 -> 199;
            case 135 -> 100;
            case 136 -> 30;
            case 137 -> 66;
            case 138 -> 207;
            case 139 -> 36;
            case 140 -> 235;
            case 141 -> 140;
            case 142 -> 62;
            case 143 -> 81;
            case 144 -> 118;
            case 145 -> 114;
            case 146 -> 135;
            case 147 -> 191;
            case 148 -> 51;
            case 149 -> 227;
            case 150 -> 204;
            case 151 -> 177;
            case 152 -> 179;
            case 153 -> 252;
            case 154 -> 121;
            case 155 -> 160;
            case 156 -> 26;
            case 157 -> 251;
            case 158 -> 85;
            case 159 -> 147;
            case 160 -> 188;
            case 161 -> 116;
            case 162 -> 109;
            case 163 -> 210;
            case 164 -> 176;
            case 165 -> 200;
            case 166 -> 220;
            case 167 -> 46;
            case 168 -> 250;
            case 169 -> 137;
            case 170 -> 110;
            case 171 -> 231;
            case 172 -> 243;
            case 173 -> 241;
            case 174 -> 63;
            case 175 -> 193;
            case 176 -> 117;
            case 177 -> 162;
            case 178 -> 161;
            case 179 -> 238;
            case 180 -> 164;
            case 181 -> 11;
            case 182 -> 16;
            case 183 -> 154;
            case 184 -> 122;
            case 185 -> 255;
            case 186 -> 236;
            case 187 -> 144;
            case 188 -> 163;
            case 189 -> 216;
            case 190 -> 111;
            case 191 -> 219;
            case 192 -> 69;
            case 193 -> 2;
            case 194 -> 38;
            case 195 -> 194;
            case 196 -> 134;
            case 197 -> 156;
            case 198 -> 174;
            case 199 -> 146;
            case 200 -> 178;
            case 201 -> 213;
            case 202 -> 35;
            case 203 -> 248;
            case 204 -> 67;
            case 205 -> 27;
            case 206 -> 56;
            case 207 -> 139;
            case 208 -> 88;
            case 209 -> 225;
            case 210 -> 190;
            case 211 -> 72;
            case 212 -> 97;
            case 213 -> 201;
            case 214 -> 99;
            case 215 -> 233;
            case 216 -> 119;
            case 217 -> 31;
            case 218 -> 92;
            case 219 -> 212;
            case 220 -> 39;
            case 221 -> 126;
            case 222 -> 113;
            case 223 -> 221;
            case 224 -> 189;
            case 225 -> 17;
            case 226 -> 94;
            case 227 -> 230;
            case 228 -> 136;
            case 229 -> 182;
            case 230 -> 10;
            case 231 -> 205;
            case 232 -> 149;
            case 233 -> 206;
            case 234 -> 180;
            case 235 -> 57;
            case 236 -> 1;
            case 237 -> 0;
            case 238 -> 12;
            case 239 -> 49;
            case 240 -> 234;
            case 241 -> 19;
            case 242 -> 28;
            case 243 -> 159;
            case 244 -> 153;
            case 245 -> 242;
            case 246 -> 120;
            case 247 -> 141;
            case 248 -> 192;
            case 249 -> 14;
            case 250 -> 23;
            case 251 -> 203;
            case 252 -> 223;
            case 253 -> 5;
            case 254 -> 65;
            default -> 3;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }
}
