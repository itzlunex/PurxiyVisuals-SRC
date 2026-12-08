package dev.purxiy.features.glass;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.bridge.MixinListener_YQ;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_591;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;

public final class GlassModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final ColorSetting o;
   public final dev.purxiy.core.setting.NumberSetting j;
   public final dev.purxiy.core.setting.NumberSetting G;
   public final dev.purxiy.core.setting.BooleanSetting I;
   public final dev.purxiy.core.setting.BooleanSetting B;
   public final dev.purxiy.core.setting.BooleanSetting Y;
   public final dev.purxiy.core.setting.BooleanSetting H;
   public final dev.purxiy.core.setting.BooleanSetting r;
   private static final String[] a;
   private static final String[] b;

   public GlassModule() {
      super("glass", "Glass", "Players and items made of glass", "gem");
      dev.purxiy.loader.fabric.module.FeatureModule var3 = this.section("Look");
      this.o = var3.color("color", "Colour", "White glass, or tinted any colour you like", -1, false);
      this.j = this.number("frost", "Frosted", "Clear as a window, or soft and milky", 0.35, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.G = this.number("glow", "Glow", "How much light the glass gives off", 0.2, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.I = this.bool("shimmer", "Shimmer", "Now and then a soft sheen glides over the glass", true);
      dev.purxiy.loader.fabric.module.FeatureModule var4 = this.section("What turns to glass");
      this.B = var4.bool("self", "You", "Your body in third person, your arm in first person", true);
      this.Y = this.bool("players", "Other players", "Everyone else around you", true);
      this.H = this.bool("items", "Items", "Held, dropped and in item frames", true);
      this.r = this.bool("armour", "Armour", "Worn armour too (off: it keeps its own look)", true);
   }

   @Override
   protected void onDisable() {
      GlassMirrorCapture.clear();
   }

   @Nullable
   @Override
   public dev.purxiy.ui.screen.ScreenListener_T studio() {
      return GlassPlay.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      boolean var2x = false;
      long var2 = 19706253726826L;
      long var4 = var2 ^ 82036630554276L;
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/glass.fsh",
               "shaders/core/glass.vsh",
               "shaders/core/glass_halo.fsh",
               "shaders/core/glass_halo.vsh",
               "shaders/core/glass_stage.fsh",
               "shaders/include/glass.glsl",
               "shaders/include/theme.glsl",
               "shaders/include/tint.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      GlassMirrorCapture.install(this, var1);
      var1.own(GlassMirrorCapture::uninstall);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return GlassHelper_H.active();
         }

         @Override
         public float fov(float var1) {
            return GlassHelper_H.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return GlassHelper_H.hides(var1);
         }

         @Override
         public void reset() {
            GlassPlay.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return GlassHelper_H.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (GlassHelper_H.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = AssetListener_U.SMOOTHSTEP.apply(Math.clamp((GlassHelper_H.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-glass", () -> GlassPlay.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(GlassPlay::tick));
      var1.own(GlassPlay::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new GlassHelper_Q(this);
      }));
      var1.own(GlassPipeline::releaseResources);
      var1.own(GlassPurxiyGlass::releaseResources);
      var1.own(MixinListener_YQ.install(new MixinListener_YQ.w() {
         @Override
         public void beginFrame(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4) {
            GlassMirrorCapture.beginFrame(var1, var2, var3, var4);
         }

         @Override
         public void playerModel(class_591 var1) {
            GlassMirrorCapture.playerModel(var1);
         }

         @Override
         public void extract(class_1297 var1, class_10017 var2) {
            GlassMirrorCapture.extract(var1, var2);
         }

         @Override
         public class_11659 collector(class_10017 var1, class_11659 var2) {
            return GlassMirrorCapture.collector(var1, var2);
         }

         @Override
         public void enterItem() {
            GlassMirrorCapture.enterItem();
         }

         @Override
         public void exitItem() {
            GlassMirrorCapture.exitItem();
         }

         @Override
         public void hudProjection(int var1, int var2, float var3) {
            GlassMirrorCapture.hudProjection(var1, var2, var3);
         }

         @Override
         public void beginHands(int var1) {
            GlassMirrorCapture.beginHands(var1);
         }

         @Override
         public class_11659 handCollector(class_11659 var1) {
            return GlassMirrorCapture.handCollector(var1);
         }

         @Override
         public void renderWorld() {
            GlassMirrorCapture.renderWorld();
         }

         @Override
         public void renderHand() {
            GlassMirrorCapture.renderHand();
         }
      }));
      var1.own(MixinListener_Y1.DEPTH.subscribe(0, _l_var2x -> {
         if (_l_var2x) {
            GlassMirrorCapture.beforeTranslucent();
         }
      }));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(50, GlassMirrorCapture::renderWorld));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new GlassHelper_E(this);
   }
   static {
      String[] var5 = new String[39];
      int var3 = 0;
      String var2 = "!x\nÉL]32\u00ad°Uü.\u001añ;Ñ\u0003\u008b®üÂ§ò¾\u0005SvÒ\u009bA \u0081kO\u0007\u0001Öí\u0006\u0085Þ\u0085åTU\u0089_J¯íAÙhÔ~Ê\u0003\u00016a(Vq\u0006\u0096\u0087ÇÚIU\u001c¨\u0081;öjº÷Î?.]\u0007FNä\u009c\\jìÝ]M\u0089ÓSð\fÜ\u0004nÛ{*\u0004A\u001c\u000bë\u001f\u0004áéc0¶¼@T\u0010d¤óÄÕ°R1\u001f\u009dG\u0011\u009fÖv]ýãßQ\u0097,9Öºñn\u0002\u009bê\u009fºÄ\u0089.zÚR£Æ\u001aÂÓXÑ\t\u0099\u0095\u008cÑ¢?XT~C\u0015\u0090N¬·\u007fCa\u000b8\u0007\u0082¯R:F\u001cz\r|\u0095Æ?]Ä\u0098öRhgº,\u0007Í\u0003\nè\u0092\u009bÌ\u0006.¦\u0093@â\u0006\u0005\u0010íqí±\u0006×T\u0088\u001e\u0081Í\u0005¸Y@{\u0097\u001aX\u0098%Õ©Þ\u008fB:¾§=p\":<¨â¯ªY1:óxÖ\u0016lû£¹yS\u0095ós\u0089ÔówÐÂO\u0098\u0010\u0005\u00878¸\u0018u_tæ\u001bq[CW\u0096eMÖ\u0094ø{oá$}\u0007´\u0014ç/\u0014Á ]Ù\u001f\u0012êaCtF\u0099\n½À®¤\u0006àIÚî\t½í\u008dõÙ\u0084HÌÅ\u0015êÏ(B\u008a!0a\"Ûü.\u0084\u0004cAþy\u0016fYâíQÙ\u0090¢Ó£À¶õx\u0092Z\u0092²DÃ\u0010\"\u0013×XtÝÆË\u0089{;r#\u0002Ñ\u009aU¤\u0012ÁY\u001a±ü\u0018Y\u000eO{p¤øtõ\n;u\u001fR\u0082\u0085<\u008e>\u0014\u0012½ê$u¼²ÐÈ\u0089DìZ³\u0088i¢Úþ(\u0012lÞµ\u008d\u009eAÊ\u0094\u008aæÊ\u001cÏR»\"%k¶\u0005I\u0011µw\u00ad\r®jI\u0015\u001bµ/tEDG\u0089¬\u0003ë8É\u00073Ñ@õ\u0004å2\u001bZÕe|¡ë\u008eä\u0010k¸¯ú[s>®>²L\u0083\níÜ\u008e&ÿ*Wçl*\u0089a\u009fî¦\u001d-·f0\u0010\u001b\u0018é²ó\u0090jD\u0096\u0005ÃÝMzuðýËº<\u0096\u001b\"\u0013,\u0016¤\u0003\b·T\u001bÉ¹\u0017ñïZGÒ)\u00ad\u009fw\u001e@ï]=RÀÁÍ»$ê§àÈ36Ï\u0093Î¬yÞï\u009fg\u000b\u0083û§¹Ørüwù¯¹ð6ªM(yÄ³:J?áÇªîM~I|ñ2É)tA|\u0092V\u009e\u0005\u0011\u0094\u0013¸Ô\u0005à¾\u008b_¢\u0007\u0098\u0089^nÆ\u0017b";
      int var4 = "!x\nÉL]32\u00ad°Uü.\u001añ;Ñ\u0003\u008b®üÂ§ò¾\u0005SvÒ\u009bA \u0081kO\u0007\u0001Öí\u0006\u0085Þ\u0085åTU\u0089_J¯íAÙhÔ~Ê\u0003\u00016a(Vq\u0006\u0096\u0087ÇÚIU\u001c¨\u0081;öjº÷Î?.]\u0007FNä\u009c\\jìÝ]M\u0089ÓSð\fÜ\u0004nÛ{*\u0004A\u001c\u000bë\u001f\u0004áéc0¶¼@T\u0010d¤óÄÕ°R1\u001f\u009dG\u0011\u009fÖv]ýãßQ\u0097,9Öºñn\u0002\u009bê\u009fºÄ\u0089.zÚR£Æ\u001aÂÓXÑ\t\u0099\u0095\u008cÑ¢?XT~C\u0015\u0090N¬·\u007fCa\u000b8\u0007\u0082¯R:F\u001cz\r|\u0095Æ?]Ä\u0098öRhgº,\u0007Í\u0003\nè\u0092\u009bÌ\u0006.¦\u0093@â\u0006\u0005\u0010íqí±\u0006×T\u0088\u001e\u0081Í\u0005¸Y@{\u0097\u001aX\u0098%Õ©Þ\u008fB:¾§=p\":<¨â¯ªY1:óxÖ\u0016lû£¹yS\u0095ós\u0089ÔówÐÂO\u0098\u0010\u0005\u00878¸\u0018u_tæ\u001bq[CW\u0096eMÖ\u0094ø{oá$}\u0007´\u0014ç/\u0014Á ]Ù\u001f\u0012êaCtF\u0099\n½À®¤\u0006àIÚî\t½í\u008dõÙ\u0084HÌÅ\u0015êÏ(B\u008a!0a\"Ûü.\u0084\u0004cAþy\u0016fYâíQÙ\u0090¢Ó£À¶õx\u0092Z\u0092²DÃ\u0010\"\u0013×XtÝÆË\u0089{;r#\u0002Ñ\u009aU¤\u0012ÁY\u001a±ü\u0018Y\u000eO{p¤øtõ\n;u\u001fR\u0082\u0085<\u008e>\u0014\u0012½ê$u¼²ÐÈ\u0089DìZ³\u0088i¢Úþ(\u0012lÞµ\u008d\u009eAÊ\u0094\u008aæÊ\u001cÏR»\"%k¶\u0005I\u0011µw\u00ad\r®jI\u0015\u001bµ/tEDG\u0089¬\u0003ë8É\u00073Ñ@õ\u0004å2\u001bZÕe|¡ë\u008eä\u0010k¸¯ú[s>®>²L\u0083\níÜ\u008e&ÿ*Wçl*\u0089a\u009fî¦\u001d-·f0\u0010\u001b\u0018é²ó\u0090jD\u0096\u0005ÃÝMzuðýËº<\u0096\u001b\"\u0013,\u0016¤\u0003\b·T\u001bÉ¹\u0017ñïZGÒ)\u00ad\u009fw\u001e@ï]=RÀÁÍ»$ê§àÈ36Ï\u0093Î¬yÞï\u009fg\u000b\u0083û§¹Ørüwù¯¹ð6ªM(yÄ³:J?áÇªîM~I|ñ2É)tA|\u0092V\u009e\u0005\u0011\u0094\u0013¸Ô\u0005à¾\u008b_¢\u0007\u0098\u0089^nÆ\u0017b"
         .length();
      char var1 = 25;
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
                     case 0 -> 65;
                     case 1 -> 22;
                     case 2 -> 122;
                     case 3 -> 5;
                     case 4 -> 106;
                     case 5 -> 94;
                     default -> 77;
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
                     b = new String[39];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[39];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "*\u0012½l\"\u0094ìöø\u000f°B/Ø¾\u0091tàqÓ\u001fd»ì'Õ\u0084\u0097ü\bÀ²åýÈ\u0004¬ç\u008f";
                  var4 = "*\u0012½l\"\u0094ìöø\u000f°B/Ø¾\u0091tàqÓ\u001fd»ì'Õ\u0084\u0097ü\bÀ²åýÈ\u0004¬ç\u008f".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
