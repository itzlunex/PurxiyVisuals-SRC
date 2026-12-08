package dev.purxiy.features.halo;

import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import java.util.List;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import javax.annotation.Nullable;

public final class HaloModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting S;
   public final dev.purxiy.core.setting.BooleanSetting F;
   public final dev.purxiy.core.setting.ColorSetting Q;
   public final dev.purxiy.core.setting.NumberSetting b;
   public final dev.purxiy.core.setting.NumberSetting w;
   public final dev.purxiy.core.setting.NumberSetting V;
   public final dev.purxiy.core.setting.NumberSetting a;
   public final dev.purxiy.core.setting.BooleanSetting i;
   private static final String[] c;
   private static final String[] d;

   public HaloModule() {
      super("halo", "Halo", "A gently glowing halo", "circle-dashed");
      this.S = this.mode("design", "Halo", "Which halo you wear", HaloDesign.o.U, HaloDesign.labels());
      dev.purxiy.loader.fabric.module.FeatureModule var5 = this.section("Look");
      this.F = var5.bool("skin_colour", "Match your skin", "Its colour comes from the skin you wear", false);
      this.Q = this.color("tint", "Colour", "The colour of its light", -4222985, false).followsAccent();
      this.b = this.number("size", "Size", "How wide the ring is", 1.0, 0.7, 1.4, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.w = this.number("glow", "Glow", "How brightly it shines", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.V = this.number("height", "Height", "How far it floats above your head", 1.0, 0.6, 1.8, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      dev.purxiy.loader.fabric.module.FeatureModule var6 = this.section("Movement");
      this.a = var6.number("follow", "Follow your head", "How far it tilts as you look up and down", 0.4, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.i = this.bool("float", "Float", "It bobs and sways softly over your head", true);
      this.Q.visibleWhen(() -> {
         boolean var3x = false;
         return !this.F.enabled();
      });
   }

   public HaloDesign selected() {
      return HaloDesign.byLabel(this.S.get());
   }

   @Nullable
   @Override
   public ScreenListener_T studio() {
      return HaloLivePreview.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 98819809606849L;
      var1.own(MixinVisualAssetSizeLimit.install(var1, List.of("assets/purxiy/textures/halo/glow.png")));
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/halo.fsh",
               "shaders/core/halo.vsh",
               "shaders/core/profile_avatar.fsh",
               "shaders/core/profile_avatar.vsh",
               "shaders/include/halo.glsl",
               "shaders/include/theme.glsl",
               "shaders/include/tint.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      HaloDrawn.install(this, var1);
      var1.own(HaloDrawn::uninstall);
      var1.own(HaloPipeline2::close);
      var1.own(HaloWardrobe::close);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return HaloHelper_Y.active();
         }

         @Override
         public float fov(float var1) {
            return HaloHelper_Y.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return HaloHelper_Y.hides(var1);
         }

         @Override
         public void reset() {
            HaloLivePreview.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return HaloHelper_Y.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (HaloHelper_Y.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Math.clamp((HaloHelper_Y.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-halo", () -> HaloLivePreview.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(HaloLivePreview::tick));
      var1.own(HaloLivePreview::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new HaloHelper_E(this);
      }));
      var1.own(HaloPipeline::releaseResources);
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_E.install(new dev.purxiy.loader.fabric.bridge.MixinListener_E.s() {
         @Override
         public void liftName(Object var1, class_10055 var2) {
            HaloDrawn.liftName(var1, var2);
         }
      }));
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_Y.install(20, HaloHelper_P::draw));
      var1.own(MixinListener_Y1.VIEW.subscribe(0, HaloDrawn::beginFrame));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(120, HaloDrawn::render));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new HaloHelper_S(this);
   }
   static {
      String[] var5 = new String[39];
      int var3 = 0;
      String var2 = "ü¼QEp\u0099t;\rÏµÒ\u008fn¤\u0089¶=$¾Bù½epBô\u0003YÅ\u00873JXÂí\u0002\u000e¯\u0088\u0004ÌåLî\u0006¾Xh\u0096<V\u0004â3ç7\u0004ÆÌ´Ù\u0014d²B\u0084\u0003©?qùk\u0003WQó\u0002ú\u009b¬4¶\u0004Gßwª\u0004×ñæØ'\u0004Tk ¶;\u0017ï õ\u009fDÌH\u001blr\u0086½aDëêÉ²Ù\u0098Ö\u0002dÜ&u\u0093®»Bw\u0083\u001fñöº¯Ú\u001bC\u0015Àÿ\u0015½Å¬eR\u000eÑ¢oH \u001dÐ\u001f\u0093\u001f³Ì8±\u0004³Æ\u0087\u008a\u0016y\u001eá\u0011b\u0000©>ÏÀ\u0080>¥Z\u0081ùA\u0003ù\u001f¼V\u0005Üç¦\f\u0087\u0006\u0088Fr\u0018\u0091]\u000f £|*¸\u001e©íÀµ\u0093\\I]$$[Û\u00adsy X\u001cbw\u009f\u001e\u0089\nv8´Ê1¥:\u009ew^5gð\u0080\u009e`ÏêðÀ9d\u0017l£ÎAÖ\u0017\u001bj!E¯^ÃËÞÿ\u0014UV\u0093î;ô\u001aQ«®\u0004Xn\u0013»À+O\u000fçÆ'É¡ë\u000e\u0001Ï«\u0081\n¸i\r\u000ewD¹})Áí\u0007Þµ\u0006Ã\u0015ÑiÌ\u001cÙJV¯Ý<\u0083Æ\u0092\u0091ÀÇck\u008c\u0010\u0011\f¿Ü\u0014¡\u0087\u009da2\u000bW\u0018m\u0019wSj\u001bÀ\u008d\u0000Ç¢¤\u0003þnø\u0016\u000e\u009b\u001aß\u0015\u0096\"\u0083D\u008d\u0010\u000b8{\u0099DÑ\u0088¿\u008c,\u0011Û\u0002\u0098!h!vj\u0000\u009fZÂ1P¥¢ m(ÊàyÚ\u0085\u0082\u0082Ðm+Í¥Wã¸â\u0095åÆ´\u0015\u0017ìfìAs0\u0018®^Ø\u0089|2A\u0099ò\u008c\u001f}\u0083\u0013ê\u0019qU§ñ[\u001e´\u0019'}Û.¼¿.\u007fÛ\u0004j>\u001f^\u00060&8Z,©\u0006A\u0010ÜÜ\u0012\u0010\u000b1\u0017ªúëë\u0004{»\u0003÷\u0015\t\u008e¥ 9ú?)OxäMûª±\u008aìîÌ1ë\u0019sÏê\u0088Ðÿ\u0002\u0089âm\u000bÇoß6ê\u0083\u008eA\u0095\u0007J±IË\u001fÈ¯\u009d\u0084>~ß¹Sjg\u000f\u008bú¬\u00987\u0088\u0085D¬E\u0081|\u008c\u0006m\u0001\u0092nh\u0006\u009fe#ríÅ\u0004êô\u0088Ì\u0005²\u0005OPº\blõç)\u008cý\u009dg";
      int var4 = "ü¼QEp\u0099t;\rÏµÒ\u008fn¤\u0089¶=$¾Bù½epBô\u0003YÅ\u00873JXÂí\u0002\u000e¯\u0088\u0004ÌåLî\u0006¾Xh\u0096<V\u0004â3ç7\u0004ÆÌ´Ù\u0014d²B\u0084\u0003©?qùk\u0003WQó\u0002ú\u009b¬4¶\u0004Gßwª\u0004×ñæØ'\u0004Tk ¶;\u0017ï õ\u009fDÌH\u001blr\u0086½aDëêÉ²Ù\u0098Ö\u0002dÜ&u\u0093®»Bw\u0083\u001fñöº¯Ú\u001bC\u0015Àÿ\u0015½Å¬eR\u000eÑ¢oH \u001dÐ\u001f\u0093\u001f³Ì8±\u0004³Æ\u0087\u008a\u0016y\u001eá\u0011b\u0000©>ÏÀ\u0080>¥Z\u0081ùA\u0003ù\u001f¼V\u0005Üç¦\f\u0087\u0006\u0088Fr\u0018\u0091]\u000f £|*¸\u001e©íÀµ\u0093\\I]$$[Û\u00adsy X\u001cbw\u009f\u001e\u0089\nv8´Ê1¥:\u009ew^5gð\u0080\u009e`ÏêðÀ9d\u0017l£ÎAÖ\u0017\u001bj!E¯^ÃËÞÿ\u0014UV\u0093î;ô\u001aQ«®\u0004Xn\u0013»À+O\u000fçÆ'É¡ë\u000e\u0001Ï«\u0081\n¸i\r\u000ewD¹})Áí\u0007Þµ\u0006Ã\u0015ÑiÌ\u001cÙJV¯Ý<\u0083Æ\u0092\u0091ÀÇck\u008c\u0010\u0011\f¿Ü\u0014¡\u0087\u009da2\u000bW\u0018m\u0019wSj\u001bÀ\u008d\u0000Ç¢¤\u0003þnø\u0016\u000e\u009b\u001aß\u0015\u0096\"\u0083D\u008d\u0010\u000b8{\u0099DÑ\u0088¿\u008c,\u0011Û\u0002\u0098!h!vj\u0000\u009fZÂ1P¥¢ m(ÊàyÚ\u0085\u0082\u0082Ðm+Í¥Wã¸â\u0095åÆ´\u0015\u0017ìfìAs0\u0018®^Ø\u0089|2A\u0099ò\u008c\u001f}\u0083\u0013ê\u0019qU§ñ[\u001e´\u0019'}Û.¼¿.\u007fÛ\u0004j>\u001f^\u00060&8Z,©\u0006A\u0010ÜÜ\u0012\u0010\u000b1\u0017ªúëë\u0004{»\u0003÷\u0015\t\u008e¥ 9ú?)OxäMûª±\u008aìîÌ1ë\u0019sÏê\u0088Ðÿ\u0002\u0089âm\u000bÇoß6ê\u0083\u008eA\u0095\u0007J±IË\u001fÈ¯\u009d\u0084>~ß¹Sjg\u000f\u008bú¬\u00987\u0088\u0085D¬E\u0081|\u008c\u0006m\u0001\u0092nh\u0006\u009fe#ríÅ\u0004êô\u0088Ì\u0005²\u0005OPº\blõç)\u008cý\u009dg"
         .length();
      char var1 = '(';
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
                     case 0 -> 39;
                     case 1 -> 26;
                     case 2 -> 28;
                     case 3 -> 51;
                     case 4 -> 38;
                     case 5 -> 18;
                     default -> 102;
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
                     c = var5;
                     d = new String[39];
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

                  var2 = "tY¶Í'XH³á\u0098\u0004@ë¢Ï\rßN\nÐwÜèP\"Ó×j\u0081ü¬¹Ð\u0098%®\u009fSw3ßñ\u0007ã";
                  var4 = "tY¶Í'XH³á\u0098\u0004@ë¢Ï\rßN\nÐwÜèP\"Ó×j\u0081ü¬¹Ð\u0098%®\u009fSw3ßñ\u0007ã".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
