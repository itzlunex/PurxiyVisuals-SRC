package dev.purxiy.features.nametags;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.bridge.MixinListener_U;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.FeatureModule;
import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_4587;

public final class NameTagsModule extends FeatureModule {
   public final ModeSetting G;
   public final BooleanSetting d;
   public final ModeSetting w;
   public final BooleanSetting s;
   public final BooleanSetting V;
   public final BooleanSetting n;
   public final ModeSetting r;
   public final dev.purxiy.core.setting.NumberSetting o;
   public final BooleanSetting O;
   public final dev.purxiy.core.setting.NumberSetting N;
   public final dev.purxiy.core.setting.NumberSetting t;
   public final dev.purxiy.core.setting.NumberSetting C;
   public final ModeSetting f;
   public final BooleanSetting Q;
   public final ModeSetting F;
   public final dev.purxiy.core.setting.NumberSetting I;
   private static final String[] a;
   private static final String[] b;

   public NameTagsModule() {
      super("name_tags", "Name Tags", "Clean tags for players, pets and the items around you", "tag");

            int var1x = 0;
long var1 = 137211013075802L;
      long var3 = var1 ^ 67828755908126L;
      long var5 = var1 ^ 86734867099696L;
      long var10001 = var1 ^ 24939790512487L;
      int var7 = (int)((var1 ^ 24939790512487L) >>> 48);
      int var8 = (int)((var1 ^ 24939790512487L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      int var10 = -307097010 + -15070;

      String[] var160 = new String[3];
      var160[0] = "Glass";
      var160[1] = "Solid";
      var160[2] = "Minimal";
      this.G = this.mode("style", "Style", "Frosted glass, a solid pill or only the name", "Glass", var160);
      int var11 = -307097010 + -15061;
      this.section("Players");
      this.d = this.bool("faces", "Faces", "Their face next to the name (mobs get an icon)", true);
      String[] var164 = new String[3];
      var164[0] = "Off";
      var164[1] = "Bar";
      var164[2] = "Hearts";
      this.w = this.mode("health", "Health", "A line along the tag, or hearts as a number", "Bar", var164);
      this.s = this.bool("below_name", "Below name", "The line a server shows under names, like a score", true);
      this.V = this.bool("own", "Your own tag", "See your own tag in third person", true);
      int var12 = -307097010 + -15059;
      this.section("Mobs & items");
      this.n = this.bool("mobs", "Named mobs", "Pets and every other mob with a name", true);
      String[] var170 = new String[3];
      var170[0] = "Off";
      var170[1] = "Looking at";
      var170[2] = "Nearby";
      this.r = this.mode("items", "Dropped items", "Name and amount above items on the ground", "Nearby", var170);
      this.o = this.number(
         "item_range", "Item range", "How far away loaded item tags show, including through walls", 12.0, 4.0, 128.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks")
      );
      this.o.visibleWhen(() -> {
         boolean var3x = false;
         return !this.r.is(a(1901563560 - 32104, -1901563560 - -17059, (int)var3));
      });
      this.O = this.bool("piles", "Group piles", "Items lying together share one card", true);
      this.O.visibleWhen(() -> {
         int var3x = 0;
         long var4 = (long)var1x << 48 | (long)var8 << 32 >>> 16 | (long)var3x << 48 >>> 48;
         boolean var6 = false;
         return !this.r.is(a(1391176980 - 18139, -1391176980 - -29078, (int)var4));
      });
      int var13 = -307097010 + -15080;
      this.section("Look");
      this.N = this.number("size", "Size", null, 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.t = this.number("shrink", "Shrink with distance", "At 0% every tag keeps the same size", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.C = this.number("opacity", "Background opacity", null, 0.8, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.C.visibleWhen(() -> {
         boolean var3x = false;
         return !this.G.is(a(1698798270 - (char)-3164, 1698798270 - (char)-24535, (int)var5));
      });
      String[] var176 = new String[2];
      var176[0] = "Purxiy";
      var176[1] = "Minecraft";
      this.f = this.mode("font", "Font", "Purxiy's Inter or Minecraft's own letters", "Purxiy", var176);
      this.Q = this.bool("team_colours", "Team colours", "Names in the colours the server gives them", true);
      int var14 = -307097010 + -15116;
      this.section("Visibility");
      String[] var180 = new String[3];
      var180[0] = "Hide";
      var180[1] = "Dim";
      var180[2] = "Show";
      this.F = this.mode("walls", "Through walls", "Players, mobs and dropped items behind blocks; sneaking tags stay hidden", "Dim", var180);
      this.I = this.number(
         "entity_range", "Player & mob range", "Maximum distance for player and mob tags", 128.0, 4.0, 512.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks")
      );
      this.enabledByDefault();
   }

   public TagPainter.Look look() {
      String var3 = this.G.get();

      return switch (var3) {
         case "Solid" -> TagPainter.Look.e;
         case "Minimal" -> TagPainter.Look.h;
         default -> TagPainter.Look.c;
      };
   }

   @Override
   protected void onDisable() {
      NametagsPreviewHud.clear();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      class_10017 var2 = null;
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      NametagsPreviewHud.install(this, var1);
      var1.own(NametagsPreviewHud::uninstall);
      var1.own(MixinListener_U.install(new MixinListener_U.b() {
         @Override
         public void extract(class_1297 var1, class_10017 var2) {
            NametagsPreviewHud.extract(var1, var2);
         }

         @Override
         public boolean capture(class_10017 var1, class_4587 var2) {
            return NametagsPreviewHud.capture(var1, var2);
         }

         @Override
         public boolean showOwn(class_1309 var1) {
            return NametagsPreviewHud.showOwn(var1);
         }

         @Override
         public boolean bounds(class_1297 var1, float[] var2) {
            return NametagsPreviewHud.bounds(var1, var2);
         }
      }));
      var1.own(MixinListener_Y1.VIEW.subscribe(0, (var0, var1x, _l_var2, var3) -> NametagsPreviewHud.beginFrame(var0, var1x, _l_var2)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(110, NametagsPreviewHud::render));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new NametagsHelper_O(this);
   }
   static {
      String[] var5 = new String[77];
      int var3 = 0;
      String var2 = "8\u0000{H\u0084\u0007\\ÌJ±²\u0081H\u0006\f> \r(ñ Î\u001b\fãHiH¦Ü\u000e¡TÓ?DTl\u0001¾\u001abtñ\u0010wg(Ïrm\u0094·\f¡ÊºÀÕ\u0015\u008b5æøðû\tD¸ëVä\t»ãg\u0005zÎ\u0093[\u008e\u0005pêã¢6\u0004Õ\u0098Ó\u008c\u0004\u0014cH$\u0004z!ãl\u0004Ñf\u0019L,_x\u0083)ÿ\u0003\u0003òÁ\u009f»\u0018\u0017P¤ì\u0019Ê\u0011v«0?\u0017Ã\u0089\u000e\u00924*\u00ad\u007f\u0086_hQ\u0001ïÖÁ#\u001fÑå.ó\u0096L·KÌQ§ÍUÿtà7Ú\u009f\\Ñ(\u0092+¶\u000eøí¨Ë\u0097ã\u0095·y~\u007f×Õ+Ú\u0097hÁ¥\u0004±hô+\u0098\u008d\u009f\u0095\u0005ÍAjNæ/@8\u00950\u0003Ê´eU¯z\u001d\u0090h?\u0012\u0081\u0082'\u0096W×ãõ{\u0094Åª\u000f²&q\f\u0099a\u0007\u008f\u0017\u0092%\r_z¨ð;ä\u0083#»âlæ\u009b¯©°¬%Í\u0094\u0017ý£JÃªSZtËCb\u0097\twÆËÓ5¶d8OI_\r\fh)§Ïrë¤\fóí¤oØÊ\u0095V©\u00071cçD\u0007?þ\tf\u0090ÏZ@®\u0004ô\u0097H]K\u0019\u0098ri\u0096FÁ\u0085\u001akì\u0001\u009aDób\u008bD\u0094¿Neº<\u0088µK\u000fZhM\u0012\u008d\u0099\u0094\u009ax \u00197Ú!®p\u0091\u007f\u001aì¯¶¸Çj\u0019ÉH-^wûÜx6ë\u0091Imk[Å\u0007\u009b\u008bÁ\u0080ijõ\u0006\u0011°\u008bÚ1\u008c\f!g+t\u0012ë$\u008dú\u0019¡à\n\u0006Ïh\u0007â\fë¨yZ\rßbÑi±hN\u009ff*\u0084«t\u0004wY\u0000c\u0005\u0093\u001a5¸á\u0005\u009e9{Ù¬\u0004ç¥±+\tëV:\u008b¡\u0092\u0083´`\ng`\u008fM,\u001ebóÀ\u0006\u00078\u0019\u0004g7\u0097(#»\u001b·À\u008ePW#h'Ô\u0081æ\u0017:¡.\u001cßd#©#ð\u0092\"¶cÝjÒ\u009enê\u008e)\u0000Z¡\u0081\u0018`\u0002R\u008d\u0097\u0092\u009fÊ\u0019Ë^¦\u0000Ü\u0013s8\u00805\u0017\u0085\u0085_B&³þã8Ñ=\u0081\u0093Æ\u0083<\u0006\u0010b\u008f\u0080±Ç\f\t¸3Ú\r¦\u0018ÌÀ\u0084\u0081A\u00038ºN\n®2:\u0089¨Í\u0080\u0087ðQ\u0004\u0000¶+N\u0007Çl\u0092ù\u000f\u001a¾\u0006E\u001c\u0001Q`;\u0006\r³G\u0013Ã\u0013\u0003\u0094G\u0086\n,2¦ÆFî\u0089%õ}\u0006Äó÷¬¨\u008e\u0005\u0002\u008d$ð\u0081\u0005TgÊ\u00ad\\\nu\u0091Èv\u001f½ÃáÃ\u0088\u0012Ï\fKp8t\u008cï»ûU¤Vªô)=\u008a\u0003//\u0014\u00061ÏI+\u007f~\u0003c;%\u0003\u0098Ëâ\u000bÂ÷\u0011Þ©~Yù\u0017\u0097\u0019\u00055Ë=1L\u0014$,Fàãm\u009d§Ð\u0090_±´\u0019v=;Z0Ó\fVëü°\u008bëXeÈ±\u0080ç\u0003·¢\u0093#\u001f\u008eo/.[ÖM|\u0018Åù\u0019\u0016Å\u000bÎ©?|l»ï\u0082\u0083\u00012äwUäi \u000e_\u0006÷R_\u0080Ç@1ª.gé0.ë\u009fÐÒw\u001dñ®ú¢\u001cÔµ\u0088¦x\u000b?`Ôí>\\\u0000P,½ófàßPßù\u0084{CEß\u0086ðó\u009b\n\u0010\u001f\u008e\u001dAO\u000fÀåW\rÁ\\\u001dè\u0093¦£\u0004HL\u0095Ñ~\u0003òYv\u0005O\u000b®\u009a\u0092\n\\[@¤ç\u0017iLÍ(\u0004\u00ad\u009fj\u0088(Ø¥\u000eù¢P\u009b\u008aù\u0095Íû\u009b\u0089&Ùbý~9\u000f\u0010\u0087\u0094\u0001ÃZóm\u001a\r©] kÝ\u0019w×©\u0005\u008eÏ\u0018\u0006I$\u009c§4'%Æ\u008c\u008a<U¼\u007f\u0003=\u0007°9\u0095Áû³U\u0013\u0081©\u0010&\u008d\u0093EÿÅ¥£\u0018'\u00128\u0093ç=í\u008d;\u0083¥F^6ÁG^â9\b\u0007í¥¾ð`eÂ)Y×H»\u0090\u0081:bêL}ÒDÔ\\7\u0099Éh?\u0088\u0004\u009fY»Å\u0093:{#DÚ½\u009a\u0090\u0086j½m\"L\u0005Ñªæ× \u0003´³¾";
      int var4 = "8\u0000{H\u0084\u0007\\ÌJ±²\u0081H\u0006\f> \r(ñ Î\u001b\fãHiH¦Ü\u000e¡TÓ?DTl\u0001¾\u001abtñ\u0010wg(Ïrm\u0094·\f¡ÊºÀÕ\u0015\u008b5æøðû\tD¸ëVä\t»ãg\u0005zÎ\u0093[\u008e\u0005pêã¢6\u0004Õ\u0098Ó\u008c\u0004\u0014cH$\u0004z!ãl\u0004Ñf\u0019L,_x\u0083)ÿ\u0003\u0003òÁ\u009f»\u0018\u0017P¤ì\u0019Ê\u0011v«0?\u0017Ã\u0089\u000e\u00924*\u00ad\u007f\u0086_hQ\u0001ïÖÁ#\u001fÑå.ó\u0096L·KÌQ§ÍUÿtà7Ú\u009f\\Ñ(\u0092+¶\u000eøí¨Ë\u0097ã\u0095·y~\u007f×Õ+Ú\u0097hÁ¥\u0004±hô+\u0098\u008d\u009f\u0095\u0005ÍAjNæ/@8\u00950\u0003Ê´eU¯z\u001d\u0090h?\u0012\u0081\u0082'\u0096W×ãõ{\u0094Åª\u000f²&q\f\u0099a\u0007\u008f\u0017\u0092%\r_z¨ð;ä\u0083#»âlæ\u009b¯©°¬%Í\u0094\u0017ý£JÃªSZtËCb\u0097\twÆËÓ5¶d8OI_\r\fh)§Ïrë¤\fóí¤oØÊ\u0095V©\u00071cçD\u0007?þ\tf\u0090ÏZ@®\u0004ô\u0097H]K\u0019\u0098ri\u0096FÁ\u0085\u001akì\u0001\u009aDób\u008bD\u0094¿Neº<\u0088µK\u000fZhM\u0012\u008d\u0099\u0094\u009ax \u00197Ú!®p\u0091\u007f\u001aì¯¶¸Çj\u0019ÉH-^wûÜx6ë\u0091Imk[Å\u0007\u009b\u008bÁ\u0080ijõ\u0006\u0011°\u008bÚ1\u008c\f!g+t\u0012ë$\u008dú\u0019¡à\n\u0006Ïh\u0007â\fë¨yZ\rßbÑi±hN\u009ff*\u0084«t\u0004wY\u0000c\u0005\u0093\u001a5¸á\u0005\u009e9{Ù¬\u0004ç¥±+\tëV:\u008b¡\u0092\u0083´`\ng`\u008fM,\u001ebóÀ\u0006\u00078\u0019\u0004g7\u0097(#»\u001b·À\u008ePW#h'Ô\u0081æ\u0017:¡.\u001cßd#©#ð\u0092\"¶cÝjÒ\u009enê\u008e)\u0000Z¡\u0081\u0018`\u0002R\u008d\u0097\u0092\u009fÊ\u0019Ë^¦\u0000Ü\u0013s8\u00805\u0017\u0085\u0085_B&³þã8Ñ=\u0081\u0093Æ\u0083<\u0006\u0010b\u008f\u0080±Ç\f\t¸3Ú\r¦\u0018ÌÀ\u0084\u0081A\u00038ºN\n®2:\u0089¨Í\u0080\u0087ðQ\u0004\u0000¶+N\u0007Çl\u0092ù\u000f\u001a¾\u0006E\u001c\u0001Q`;\u0006\r³G\u0013Ã\u0013\u0003\u0094G\u0086\n,2¦ÆFî\u0089%õ}\u0006Äó÷¬¨\u008e\u0005\u0002\u008d$ð\u0081\u0005TgÊ\u00ad\\\nu\u0091Èv\u001f½ÃáÃ\u0088\u0012Ï\fKp8t\u008cï»ûU¤Vªô)=\u008a\u0003//\u0014\u00061ÏI+\u007f~\u0003c;%\u0003\u0098Ëâ\u000bÂ÷\u0011Þ©~Yù\u0017\u0097\u0019\u00055Ë=1L\u0014$,Fàãm\u009d§Ð\u0090_±´\u0019v=;Z0Ó\fVëü°\u008bëXeÈ±\u0080ç\u0003·¢\u0093#\u001f\u008eo/.[ÖM|\u0018Åù\u0019\u0016Å\u000bÎ©?|l»ï\u0082\u0083\u00012äwUäi \u000e_\u0006÷R_\u0080Ç@1ª.gé0.ë\u009fÐÒw\u001dñ®ú¢\u001cÔµ\u0088¦x\u000b?`Ôí>\\\u0000P,½ófàßPßù\u0084{CEß\u0086ðó\u009b\n\u0010\u001f\u008e\u001dAO\u000fÀåW\rÁ\\\u001dè\u0093¦£\u0004HL\u0095Ñ~\u0003òYv\u0005O\u000b®\u009a\u0092\n\\[@¤ç\u0017iLÍ(\u0004\u00ad\u009fj\u0088(Ø¥\u000eù¢P\u009b\u008aù\u0095Íû\u009b\u0089&Ùbý~9\u000f\u0010\u0087\u0094\u0001ÃZóm\u001a\r©] kÝ\u0019w×©\u0005\u008eÏ\u0018\u0006I$\u009c§4'%Æ\u008c\u008a<U¼\u007f\u0003=\u0007°9\u0095Áû³U\u0013\u0081©\u0010&\u008d\u0093EÿÅ¥£\u0018'\u00128\u0093ç=í\u008d;\u0083¥F^6ÁG^â9\b\u0007í¥¾ð`eÂ)Y×H»\u0090\u0081:bêL}ÒDÔ\\7\u0099Éh?\u0088\u0004\u009fY»Å\u0093:{#DÚ½\u009a\u0090\u0086j½m\"L\u0005Ñªæ× \u0003´³¾"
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
                     case 0 -> 20;
                     case 1 -> 2;
                     case 2 -> 11;
                     case 3 -> 41;
                     case 4 -> 24;
                     case 5 -> 123;
                     default -> 97;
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

                  var2 = "\u001a|\u0084fNÿ|Á<\u008fEó½Änú\f)`SJ«wÁ^\u0000\u009fØRI\u0089iËïW\u0019\u0081\n\t\u0019èû\u0086-\u000fîÑoç\u0015C`\"*n³®7\u001fQõ\u001bô=»Alà½QÓ×ó\f\u0000\u0093bd`O\u0013ä¦ë\u0097ýÐ¬\u0085ÏU\u0099ª\u0006\u0094ª";
                  var4 = "\u001a|\u0084fNÿ|Á<\u008fEó½Änú\f)`SJ«wÁ^\u0000\u009fØRI\u0089iËïW\u0019\u0081\n\t\u0019èû\u0086-\u000fîÑoç\u0015C`\"*n³®7\u001fQõ\u001bô=»Alà½QÓ×ó\f\u0000\u0093bd`O\u0013ä¦ë\u0097ýÐ¬\u0085ÏU\u0099ª\u0006\u0094ª"
                     .length();
                  var1 = '5';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }

                     a = var5;
                     b = new String[77];
                     
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 17463) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 109;
            case 1 -> 25;
            case 2 -> 43;
            case 3 -> 162;
            case 4 -> 238;
            case 5 -> 246;
            case 6 -> 41;
            case 7 -> 160;
            case 8 -> 62;
            case 9 -> 83;
            case 10 -> 198;
            case 11 -> 12;
            case 12 -> 90;
            case 13 -> 155;
            case 14 -> 127;
            case 15 -> 193;
            case 16 -> 120;
            case 17 -> 130;
            case 18 -> 84;
            case 19 -> 253;
            case 20 -> 22;
            case 21 -> 40;
            case 22 -> 184;
            case 23 -> 32;
            case 24 -> 239;
            case 25 -> 169;
            case 26 -> 45;
            case 27 -> 76;
            case 28 -> 189;
            case 29 -> 158;
            case 30 -> 231;
            case 31 -> 217;
            case 32 -> 78;
            case 33 -> 55;
            case 34 -> 223;
            case 35 -> 133;
            case 36 -> 34;
            case 37 -> 61;
            case 38 -> 28;
            case 39 -> 47;
            case 40 -> 146;
            case 41 -> 177;
            case 42 -> 108;
            case 43 -> 27;
            case 44 -> 209;
            case 45 -> 65;
            case 46 -> 54;
            case 47 -> 249;
            case 48 -> 100;
            case 49 -> 129;
            case 50 -> 195;
            case 51 -> 31;
            case 52 -> 103;
            case 53 -> 207;
            case 54 -> 141;
            case 55 -> 102;
            case 56 -> 131;
            case 57 -> 3;
            case 58 -> 159;
            case 59 -> 235;
            case 60 -> 80;
            case 61 -> 60;
            case 62 -> 170;
            case 63 -> 149;
            case 64 -> 186;
            case 65 -> 107;
            case 66 -> 51;
            case 67 -> 91;
            case 68 -> 97;
            case 69 -> 10;
            case 70 -> 174;
            case 71 -> 202;
            case 72 -> 188;
            case 73 -> 99;
            case 74 -> 163;
            case 75 -> 66;
            case 76 -> 59;
            case 77 -> 254;
            case 78 -> 154;
            case 79 -> 178;
            case 80 -> 204;
            case 81 -> 29;
            case 82 -> 11;
            case 83 -> 143;
            case 84 -> 30;
            case 85 -> 197;
            case 86 -> 230;
            case 87 -> 115;
            case 88 -> 118;
            case 89 -> 192;
            case 90 -> 250;
            case 91 -> 218;
            case 92 -> 219;
            case 93 -> 201;
            case 94 -> 87;
            case 95 -> 117;
            case 96 -> 242;
            case 97 -> 119;
            case 98 -> 106;
            case 99 -> 8;
            case 100 -> 48;
            case 101 -> 0;
            case 102 -> 191;
            case 103 -> 147;
            case 104 -> 252;
            case 105 -> 236;
            case 106 -> 200;
            case 107 -> 63;
            case 108 -> 24;
            case 109 -> 224;
            case 110 -> 226;
            case 111 -> 150;
            case 112 -> 211;
            case 113 -> 57;
            case 114 -> 172;
            case 115 -> 5;
            case 116 -> 180;
            case 117 -> 94;
            case 118 -> 104;
            case 119 -> 135;
            case 120 -> 244;
            case 121 -> 134;
            case 122 -> 196;
            case 123 -> 70;
            case 124 -> 148;
            case 125 -> 105;
            case 126 -> 58;
            case 127 -> 173;
            case 128 -> 171;
            case 129 -> 222;
            case 130 -> 18;
            case 131 -> 215;
            case 132 -> 13;
            case 133 -> 179;
            case 134 -> 203;
            case 135 -> 89;
            case 136 -> 213;
            case 137 -> 20;
            case 138 -> 17;
            case 139 -> 247;
            case 140 -> 23;
            case 141 -> 16;
            case 142 -> 161;
            case 143 -> 123;
            case 144 -> 255;
            case 145 -> 6;
            case 146 -> 114;
            case 147 -> 205;
            case 148 -> 101;
            case 149 -> 77;
            case 150 -> 71;
            case 151 -> 42;
            case 152 -> 44;
            case 153 -> 21;
            case 154 -> 139;
            case 155 -> 93;
            case 156 -> 182;
            case 157 -> 225;
            case 158 -> 165;
            case 159 -> 144;
            case 160 -> 98;
            case 161 -> 72;
            case 162 -> 53;
            case 163 -> 1;
            case 164 -> 168;
            case 165 -> 38;
            case 166 -> 132;
            case 167 -> 33;
            case 168 -> 138;
            case 169 -> 116;
            case 170 -> 113;
            case 171 -> 212;
            case 172 -> 56;
            case 173 -> 210;
            case 174 -> 79;
            case 175 -> 251;
            case 176 -> 111;
            case 177 -> 37;
            case 178 -> 73;
            case 179 -> 4;
            case 180 -> 15;
            case 181 -> 125;
            case 182 -> 176;
            case 183 -> 152;
            case 184 -> 39;
            case 185 -> 190;
            case 186 -> 208;
            case 187 -> 49;
            case 188 -> 35;
            case 189 -> 121;
            case 190 -> 140;
            case 191 -> 237;
            case 192 -> 145;
            case 193 -> 96;
            case 194 -> 122;
            case 195 -> 181;
            case 196 -> 86;
            case 197 -> 183;
            case 198 -> 194;
            case 199 -> 241;
            case 200 -> 167;
            case 201 -> 128;
            case 202 -> 227;
            case 203 -> 95;
            case 204 -> 7;
            case 205 -> 88;
            case 206 -> 19;
            case 207 -> 52;
            case 208 -> 228;
            case 209 -> 124;
            case 210 -> 232;
            case 211 -> 206;
            case 212 -> 67;
            case 213 -> 74;
            case 214 -> 156;
            case 215 -> 166;
            case 216 -> 2;
            case 217 -> 9;
            case 218 -> 69;
            case 219 -> 245;
            case 220 -> 229;
            case 221 -> 142;
            case 222 -> 81;
            case 223 -> 220;
            case 224 -> 187;
            case 225 -> 64;
            case 226 -> 164;
            case 227 -> 234;
            case 228 -> 82;
            case 229 -> 157;
            case 230 -> 153;
            case 231 -> 151;
            case 232 -> 92;
            case 233 -> 36;
            case 234 -> 248;
            case 235 -> 112;
            case 236 -> 214;
            case 237 -> 137;
            case 238 -> 221;
            case 239 -> 185;
            case 240 -> 199;
            case 241 -> 136;
            case 242 -> 216;
            case 243 -> 243;
            case 244 -> 240;
            case 245 -> 50;
            case 246 -> 26;
            case 247 -> 110;
            case 248 -> 85;
            case 249 -> 75;
            case 250 -> 233;
            case 251 -> 46;
            case 252 -> 14;
            case 253 -> 68;
            case 254 -> 126;
            default -> 175;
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
