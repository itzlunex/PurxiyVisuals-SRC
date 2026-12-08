package dev.purxiy.features.home;

import dev.purxiy.core.setting.StringSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_D;
import dev.purxiy.loader.fabric.bridge.MixinListener_I;
import dev.purxiy.loader.fabric.bridge.MixinListener_YM;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_350;
import net.minecraft.class_425;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_8021;

public final class HomeModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public static String C;
   public static String m;
   public static String N;
   public static String D;
   public static String A;
   public static String p;
   public static String b;
   public static String T;
   public static String L;
   public static String d;
   public static final String Y;
   public static String I;
   public static String Z;
   public final dev.purxiy.core.setting.BooleanSetting Q;
   public final dev.purxiy.core.setting.BooleanSetting J;
   public final ModeSetting M;
   public final ModeSetting X;
   public final ModeSetting q;
   public final dev.purxiy.core.setting.BooleanSetting z;
   public final dev.purxiy.core.setting.BooleanSetting s;
   public final StringSetting H;
   public static boolean R;
   private static final String[] a;
   private static String[] c;

   public HomeModule() {
      super("main_menu", "Main Menu", "The world behind the menus, the loading screen and the look of Minecraft's menus", "house");
      this.Q = this.bool("menus", "Purxiy main menu", "A living world behind Minecraft's menus, and the menus in the Purxiy style", true);
      this.J = this.bool("loading", "Loading screen", "The Purxiy logo while the game loads, flying to its place in the menu", true);
      this.section("World");
      String[] var78 = new String[5];
      var78[0] = "Morning";
      var78[1] = "Day";
      var78[2] = "Sunset";
      var78[3] = "Night";
      var78[4] = "Real time";
      this.M = this.mode("time", "Time of day", "Real time follows the clock of your computer", "Day", var78);
      String[] var81 = new String[5];
      var81[0] = "Oak";
      var81[1] = "Birch";
      var81[2] = "Cherry";
      var81[3] = "Spruce";
      var81[4] = "Mixed";
      this.X = this.mode("trees", "Trees", "What grows around you", "Mixed", var81);
      String[] var84 = new String[3];
      var84[0] = "Orbit";
      var84[1] = "Drift";
      var84[2] = "Still";
      this.q = this.mode("camera", "Camera", "Orbit turns slowly round, Drift sways, Still stands", "Orbit", var84);
      this.z = this.bool("grow_on_start", "Grow on start", "The trees grow up from saplings as the game starts", true);
      this.s = this.bool("splash", "Splash text", "Minecraft's yellow line beside the logo", true);
      this.H = this.add(new StringSetting("forest", "Forest", null, "", 24));
      this.H.visibleWhen(() -> false);
   }

   public boolean worldEnabled() {
      return this.Q.enabled();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 123094784204248L;
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/home_block.fsh",
               "shaders/core/home_block.vsh",
               "shaders/core/home_composite.fsh",
               "shaders/core/home_particle.fsh",
               "shaders/core/home_particle.vsh",
               "shaders/core/home_sky.fsh",
               "shaders/core/home_sky.vsh",
               "shaders/include/home.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.home.HomeSounds.install(this, var1);
      var1.own(HomeSounds::uninstall);
      var1.own(HomePass::releaseResources);
      var1.own(HomeISO885914::releaseResources);
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_D.install(new MixinListener_D.f() {
         @Override
         public boolean drawBackground(class_437 var1) {
            HomeSounds s = dev.purxiy.features.home.HomeSounds.get();
            return s != null && s.drawBackground(var1);
         }

         @Override
         public boolean drawnThisFrame() {
            HomeSounds s = dev.purxiy.features.home.HomeSounds.get();
            return s != null && s.drawnThisFrame();
         }

         @Override
         public boolean plant(double var1, double var3) {
            HomeSounds s = dev.purxiy.features.home.HomeSounds.get();
            return s != null && s.plant(var1, var3);
         }
      }));
      var1.own(MixinListener_YM.install(new MixinListener_YM.x() {
         @Override
         public boolean skins(class_437 var1) {
            return HomeMinecraft.skins(var1);
         }

         @Override
         public boolean active() {
            return HomeMinecraft.active();
         }

         @Override
         public void begin(class_437 var1, class_332 var2, int var3, int var4) {
            HomeMinecraft.begin(var1, var2, var3, var4);
         }

         @Override
         public void end(class_437 var1) {
            HomeMinecraft.end(var1);
         }

         @Override
         public void widgetBegin(class_339 var1, class_332 var2) {
            HomeMinecraft.widgetBegin(var1, var2);
         }

         @Override
         public void widgetEnd(class_339 var1, class_332 var2) {
            HomeMinecraft.widgetEnd(var1, var2);
         }

         @Override
         public void scissor(class_332 var1, int var2, int var3, int var4, int var5) {
            HomeMinecraft.scissor(var1, var2, var3, var4, var5);
         }

         @Override
         public void unscissor() {
            HomeMinecraft.unscissor();
         }

         @Override
         public boolean sprite(class_2960 var1, int var2, int var3, int var4, int var5, int var6) {
            return HomeMinecraft.sprite(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public boolean texture(class_2960 var1, int var2, int var3, int var4, int var5) {
            return HomeMinecraft.texture(var1, var2, var3, var4, var5);
         }

         @Override
         public boolean fill(class_332 var1, int var2, int var3, int var4, int var5, int var6) {
            return HomeMinecraft.fill(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public boolean label(class_339 var1, class_2561 var2, int var3) {
            return HomeMinecraft.label(var1, var2, var3);
         }

         @Override
         public boolean link(class_339 var1, class_2561 var2) {
            return HomeMinecraft.link(var1, var2);
         }

         @Override
         public boolean title(class_339 var1, class_2561 var2) {
            return HomeMinecraft.title(var1, var2);
         }

         @Override
         public boolean sliderLabel(class_339 var1, class_2561 var2) {
            return HomeMinecraft.sliderLabel(var1, var2);
         }

         @Override
         public boolean tabLabel(class_339 var1, class_2561 var2, boolean var3) {
            return HomeMinecraft.tabLabel(var1, var2, var3);
         }

         @Override
         public void listRow(class_350<?> var1, class_8021 var2, boolean var3, boolean var4) {
            HomeMinecraft.listRow(var1, var2, var3, var4);
         }

         @Override
         public boolean hidesSelection(class_350<?> var1) {
            return HomeMinecraft.hidesSelection(var1);
         }

         @Override
         public boolean click() {
            return HomeMinecraft.click();
         }
      }));
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_L.install(new dev.purxiy.loader.fabric.bridge.MixinListener_L.q() {
         @Override
         public void render(class_442 var1, class_2561 var2) {
            dev.purxiy.features.home.HomeTimeOfDay.render(var1, var2);
         }

         @Override
         public boolean mouseClicked(double var1, double var3, int var5) {
            return dev.purxiy.features.home.HomeTimeOfDay.mouseClicked(var1, var3, var5);
         }

         @Override
         public int maskPointer(int var1) {
            return dev.purxiy.features.home.HomeTimeOfDay.maskPointer(var1);
         }

         @Override
         public boolean allowKey(int var1) {
            return dev.purxiy.features.home.HomeTimeOfDay.allowKey(var1);
         }
      }));
      var1.own(MixinListener_I.install(new MixinListener_I.k() {
         @Override
         public boolean takesOver() {
            return dev.purxiy.features.home.HomeDrippyloadingscreen.takesOver();
         }

         @Override
         public boolean render(class_425 var1, class_332 var2, int var3, int var4, float var5, boolean var6, long var7, float var9) {
            return dev.purxiy.features.home.HomeDrippyloadingscreen.render(var1, var2, var3, var4, var5, var6, var7, var9);
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(var0 -> {
         HomeSounds s = dev.purxiy.features.home.HomeSounds.get();
         if (s != null) s.tick();
      }));
   }
   static {
      long var0 = 136235123946373L;
      String[] var7 = new String[65];
      int var5 = 0;
      String var4 = "YXTÿÂP¾ï¨\u0015Ygòâ>Yà\u0098Ô\u0081q(i4\u0093\u0097\u0005¶Ù¼*µ<¹ºC\f\u0080ÖÕh¼\u0011Õ¬Ëã\fóÓãpgB\u0094\u0081)hÄ`S\u009bÁÅ\u0015·9:·@\u0083Füúª\u0003ïa´\b\u0087ÿ\u0083±ô\"\u0005z\u0019D`\"\u0005\u0092üRgâ\tÿ^\u0092E»è\u0094S\u0016\u0005uHÏþ;\u0006\u0019\u009d?ùZ\f\u001e\u00055\u0018\nÙU³Y0JÖ\\G\u0018\u00ad3\u0096T\u0099Ñ\rãÌ!\u001c¼Â\u001a «\u0010\u0090,þ\u008bxñYåVÑD¬ÈæWX\u0019\u008c\u008a)ýÿ«w\u0086¨±Å#%÷áÎ\u001fë«,#Mlõâ\u0005å´Ýay\u0005§àÐ\u009d\u0017\u001foôU2pR\u0086¹\u0096V\u0002ßÝhþ=ü\u0095Çç¨î\u0082\u0014\u0016\u0019mÅâ\u0018Z3Ü\u009b\u009b\u008bÛ\u009bÇÂH)ëT\u009dð!°\u000e[òÁ'\u00910I$\u0013ç\u0006¹¢Ãs\u0003³.vÃpè\u0006Ã¢\u000eDÄ·:\u0004áIÔ\u0003ß²ò\u0005\fñUbæ\u0005ì\nÅÍY\u001ezr÷â$H\fúÇ>(Ò\u0098ÉV\té\u0013v9ðþs\u0082ëÈ<\u0084ÿj\u0005\u001a,\u0018qK\u0003\u008cÆ\u0098\u0006ð\u0010\u009c\u0087ÓÖ\u0006\u0006\u001aSF^/'\u001d[íç\u008fÉ\u00ad\u0083´9²6¼µM+ã^,°úyFhÎ¾\nEØ±\u0017&\\Õüÿì½Ý\u0006%\u009c.)\u008cî\u0005ð£Fø)\u0005Ë7Ål\u001e\u000e\rpÁEî ÌwYmé5ê3\r£õTX¥s\\Scn½·\u0000\u0006³-ù\u0003\u0092P\u0015Ï\u0004á<£\u0094\u0010\u0096qç:r\u009f^Z\u001f0Íe|½\t5:\u001bOüòà)\u0005\u0007ÔäÈÝ¾øÆ\u001bàÇ¤TN\u009eA ne\u001d¹>¤\u0082¤s¦7\u0082\u00952c£¡\u001ex\t$\u00969Ú¸@h\u007f\u0014\t\u0087G¹f¡¬Gÿl\u0003Dãù\u00066×`\u007fLÉ\u0005¶£òõS\u0006\u001dÎ0Ü2|\u0007\u009e)\u0081d\u0097Ïã\u0005ë\u008féÊç\r ©\u0010ÓR\u00022\u0002®Ô\u0004à7\u000b±ø§\u00ad\u0094\u001e\u009d2Ê\u0000I\u0019\u0091ÿ\u008aS\u008b~ù<yæÿÉbª\te\u0002\u009e\b\u0082W\u0098òO#\u0005\u001bÙ;·\u0086\u0005Ò\u0004Î»\u0003\u0006qÌ¤#Ý¯JÛ\u0094ºr2í¢~ï÷\u001bç\u0003\u0096A`\u00adççyîL@\u0000/Ó«óû\u001c\u0082£+\u0019'\u0082r(3\u0000Õú\u0010NEø\u0016\u000eµ\u0085ÏÚèyhi§qçÏ\u00912\u0099÷#\u0099\u009cÏyî\u009f\u0081¡®\u0005\u0003ÃÜò=E\u0002\t?É\u008cæ\u008b\u009f\u001c9Jï\u008cI\u009cº¢¶VQÙ\u000b¾éå\u008a\u009c&\u0095Ô\u0096\u0092k\\¹UËS\u001bÐ> \u001f\u000f¤³-\"|ô\u0080\u0080Ðª\u008bå¹«S\u0092ü\u000bá\u001eA£Ä(ª\u0004µíå1\u0006ª£àÆ|s\u001b\u0001\u0015\u0098\u000eÉÕ±IpHÞ\u001cF\u0010\u008d2\u0092t\u000bØ\u0012y\u0093Ê¯3«\u0006ÖÝâñá\r\u0007,\rÁêîUÌ\u0005Ô\u0094ð\u0083<\u000bý\u0095È>\u000bï\u0011¿Ôv¦\u0006§·{PÂ:\u0003ôÇï2\u0003§\u001f\u001c¬[8Ò\u0085wgJ\u00860\u0092ÒÂ\f²Y¡\u009a®$=\u001b\bFnÓÙ|µVéCI3Á:ó\u0093¶ª¨¨\u009b\u0013xÍ,\u008ewlæ\u0012Ç=\u008f¾ÕÕ\u0003ò¼0933ý¤\u00121Ðª×%\u009d¹:M!×\u009dWqñI±æ6çþ¢o\u0003<òö\u0005qÂ. m";
      int var6 = "YXTÿÂP¾ï¨\u0015Ygòâ>Yà\u0098Ô\u0081q(i4\u0093\u0097\u0005¶Ù¼*µ<¹ºC\f\u0080ÖÕh¼\u0011Õ¬Ëã\fóÓãpgB\u0094\u0081)hÄ`S\u009bÁÅ\u0015·9:·@\u0083Füúª\u0003ïa´\b\u0087ÿ\u0083±ô\"\u0005z\u0019D`\"\u0005\u0092üRgâ\tÿ^\u0092E»è\u0094S\u0016\u0005uHÏþ;\u0006\u0019\u009d?ùZ\f\u001e\u00055\u0018\nÙU³Y0JÖ\\G\u0018\u00ad3\u0096T\u0099Ñ\rãÌ!\u001c¼Â\u001a «\u0010\u0090,þ\u008bxñYåVÑD¬ÈæWX\u0019\u008c\u008a)ýÿ«w\u0086¨±Å#%÷áÎ\u001fë«,#Mlõâ\u0005å´Ýay\u0005§àÐ\u009d\u0017\u001foôU2pR\u0086¹\u0096V\u0002ßÝhþ=ü\u0095Çç¨î\u0082\u0014\u0016\u0019mÅâ\u0018Z3Ü\u009b\u009b\u008bÛ\u009bÇÂH)ëT\u009dð!°\u000e[òÁ'\u00910I$\u0013ç\u0006¹¢Ãs\u0003³.vÃpè\u0006Ã¢\u000eDÄ·:\u0004áIÔ\u0003ß²ò\u0005\fñUbæ\u0005ì\nÅÍY\u001ezr÷â$H\fúÇ>(Ò\u0098ÉV\té\u0013v9ðþs\u0082ëÈ<\u0084ÿj\u0005\u001a,\u0018qK\u0003\u008cÆ\u0098\u0006ð\u0010\u009c\u0087ÓÖ\u0006\u0006\u001aSF^/'\u001d[íç\u008fÉ\u00ad\u0083´9²6¼µM+ã^,°úyFhÎ¾\nEØ±\u0017&\\Õüÿì½Ý\u0006%\u009c.)\u008cî\u0005ð£Fø)\u0005Ë7Ål\u001e\u000e\rpÁEî ÌwYmé5ê3\r£õTX¥s\\Scn½·\u0000\u0006³-ù\u0003\u0092P\u0015Ï\u0004á<£\u0094\u0010\u0096qç:r\u009f^Z\u001f0Íe|½\t5:\u001bOüòà)\u0005\u0007ÔäÈÝ¾øÆ\u001bàÇ¤TN\u009eA ne\u001d¹>¤\u0082¤s¦7\u0082\u00952c£¡\u001ex\t$\u00969Ú¸@h\u007f\u0014\t\u0087G¹f¡¬Gÿl\u0003Dãù\u00066×`\u007fLÉ\u0005¶£òõS\u0006\u001dÎ0Ü2|\u0007\u009e)\u0081d\u0097Ïã\u0005ë\u008féÊç\r ©\u0010ÓR\u00022\u0002®Ô\u0004à7\u000b±ø§\u00ad\u0094\u001e\u009d2Ê\u0000I\u0019\u0091ÿ\u008aS\u008b~ù<yæÿÉbª\te\u0002\u009e\b\u0082W\u0098òO#\u0005\u001bÙ;·\u0086\u0005Ò\u0004Î»\u0003\u0006qÌ¤#Ý¯JÛ\u0094ºr2í¢~ï÷\u001bç\u0003\u0096A`\u00adççyîL@\u0000/Ó«óû\u001c\u0082£+\u0019'\u0082r(3\u0000Õú\u0010NEø\u0016\u000eµ\u0085ÏÚèyhi§qçÏ\u00912\u0099÷#\u0099\u009cÏyî\u009f\u0081¡®\u0005\u0003ÃÜò=E\u0002\t?É\u008cæ\u008b\u009f\u001c9Jï\u008cI\u009cº¢¶VQÙ\u000b¾éå\u008a\u009c&\u0095Ô\u0096\u0092k\\¹UËS\u001bÐ> \u001f\u000f¤³-\"|ô\u0080\u0080Ðª\u008bå¹«S\u0092ü\u000bá\u001eA£Ä(ª\u0004µíå1\u0006ª£àÆ|s\u001b\u0001\u0015\u0098\u000eÉÕ±IpHÞ\u001cF\u0010\u008d2\u0092t\u000bØ\u0012y\u0093Ê¯3«\u0006ÖÝâñá\r\u0007,\rÁêîUÌ\u0005Ô\u0094ð\u0083<\u000bý\u0095È>\u000bï\u0011¿Ôv¦\u0006§·{PÂ:\u0003ôÇï2\u0003§\u001f\u001c¬[8Ò\u0085wgJ\u00860\u0092ÒÂ\f²Y¡\u009a®$=\u001b\bFnÓÙ|µVéCI3Á:ó\u0093¶ª¨¨\u009b\u0013xÍ,\u008ewlæ\u0012Ç=\u008f¾ÕÕ\u0003ò¼0933ý¤\u00121Ðª×%\u009d¹:M!×\u009dWqñI±æ6çþ¢o\u0003<òö\u0005qÂ. m"
         .length();
      char var3 = 5;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var48;
            label47: {
               char[] var26 = var10000.toCharArray();
               int var10003 = var26.length;
               int var8 = 0;
               var48 = var26;
               int _vf_len_1 = var10003;
               char[] var69;
               int var10004;
               if (var10003 <= 1) {
                  var69 = var26;
                  var10004 = var8;
               } else {
                  var48 = var26;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var69 = var26;
                  var10004 = var8;
               }

               while (true) {
                  var69[var10004] = (char)(var69[var10004] ^ switch (var8 % 7) {
                     case 0 -> 12;
                     case 1 -> 23;
                     case 2 -> 69;
                     case 3 -> 79;
                     case 4 -> 90;
                     case 5 -> 103;
                     default -> 121;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var69 = var48;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var69 = var48;
                     var10004 = var8;
                  }
               }
            }

            String var76 = new String(var48).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var76;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     c = new String[65];
                     int var12 = -1238691004;
                     var10001 = -1238694661;
                     int var54 = (int)var0;
                     D = "Night";
                     int var13 = -1238691007;
                     var10001 = -1238678326;
                     int var55 = (int)var0;
                     p = "Oak";
                     int var14 = -1238690967;
                     var10001 = 1238686715;
                     int var56 = (int)var0;
                     N = "Sunset";
                     int var15 = -1238690954;
                     var10001 = -1238672876;
                     int var57 = (int)var0;
                     L = "Spruce";
                     int var16 = -1238690986;
                     var10001 = 1238678863;
                     int var58 = (int)var0;
                     b = "Birch";
                     int var17 = -1238690969;
                     var10001 = -1238694533;
                     int var59 = (int)var0;
                     Z = "Still";
                     int var18 = -1238691003;
                     var10001 = 1238680662;
                     int var60 = (int)var0;
                     I = "Drift";
                     int var19 = -1238690968;
                     var10001 = 1238694610;
                     int var61 = (int)var0;
                     C = "Morning";
                     int var20 = -1238690958;
                     var10001 = 1238673932;
                     int var62 = (int)var0;
                     m = "Day";
                     int var21 = -1238690975;
                     var10001 = 1238690790;
                     int var63 = (int)var0;
                     T = "Cherry";
                     int var22 = -1238690973;
                     var10001 = -1238665603;
                     int var64 = (int)var0;
                     d = "Mixed";
                     int var23 = -1238690991;
                     var10001 = -1238685256;
                     int var65 = (int)var0;
                     A = "Real time";
                     int var24 = -1238690996;
                     var10001 = 1238677831;
                     int var66 = (int)var0;
                     Y = "Orbit";
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  if (var5 >= var7.length) {
                     a = var7;
                     Y = "Orbit";
                     break label52;
                  }
                  var7[var5++] = var76;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "Î-a\tö5VU\u0086ÊZd¿;©\u0098P\u001bð\nÂ\u000fçÝÜ\u0005»ôwfF";
                  var6 = "Î-a\tö5VU\u0086ÊZd¿;©\u0098P\u001bð\nÂ\u000fçÝÜ\u0005»ôwfF".length();
                  var3 = 25;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

}
