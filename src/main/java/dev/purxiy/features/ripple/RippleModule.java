package dev.purxiy.features.ripple;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;

public final class RippleModule extends FeatureModule {
   public static final String E;
   public static final String f;
   public final ModeSetting J;
   public final dev.purxiy.core.setting.ColorSetting K;
   public final dev.purxiy.core.setting.NumberSetting F;
   public final dev.purxiy.core.setting.NumberSetting q;
   public final ModeSetting n;
   public final BooleanSetting o;
   public final dev.purxiy.core.setting.NumberSetting u;
   public final BooleanSetting H;
   public final BooleanSetting c;
   private static final String[] a;
   private static final String[] b;

   public RippleModule() {
      super("ripple", "Ripple", "A wave of light where every hit lands", "waves");

            int var1x = 0;
      int var2 = 0;
long var1 = 78656985465089L;
      long var10001 = var1 ^ 54385705021922L;
      int var3 = (int)((var1 ^ 54385705021922L) >>> 48);
      int var4 = (int)((var1 ^ 54385705021922L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      int var6 = 1045545390 + (char)-29755;

      FeatureModule var7 = this.section("Look");
      this.J = var7.mode("palette", "Palette", "The colours of the light", "Accent", RippleCustom.names()).renamed(RippleCustom.w);
      this.K = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.F = this.number("glow", "Glow", "How brightly a hit lights them up", 0.8, 0.2, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.q = this.number("duration", "Duration", "How long the light lingers", 0.8, 0.4, 2.0, 0.1, dev.purxiy.core.setting.NumberSetting.a.unit("s"));
      FeatureModule var8 = this.section("Hits");
      String[] var106 = new String[2];
      var106[0] = "Everyone";
      var106[1] = "Your hits";
      this.n = var8.mode("who", "Whose hits", "Every hit you see, or only the ones you land", "Everyone", var106);
      this.o = this.bool("crits", "Critical stars", "A burst of stars where a critical hit lands", true);
      this.u = this.number("stars", "Stars", "How many stars a critical hit throws", 1.0, 0.25, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      FeatureModule var9 = this.section("Kills");
      this.H = var9.bool("kills", "Light pillar", "A pillar of light where your kills fall", true);
      this.c = this.bool("ring", "Shockwave", "A ring of light that rolls over the ground", true);
      this.K.visibleWhen(() -> {
         long var4x = (long)var1x << 48 | (long)var2 << 48 >>> 16 | (long)var5 << 32 >>> 32;
         return this.J.is(a(-1762498290 - -21390, 1762498290 - 18231, (int)var4x));
      });
      this.u.visibleWhen(this.o::enabled);
      this.c.visibleWhen(this.H::enabled);
   }

   private void d() {
      dev.purxiy.features.ripple.RipplePipeline.moduleChanged();
   }

   @Override
   protected void onDisable() {
      dev.purxiy.features.ripple.RipplePipeline.moduleChanged();
   }

   @Nullable
   @Override
   public ScreenListener_T studio() {
      return dev.purxiy.features.ripple.RipplePlay.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 113999821398724L;
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/ripple_body.fsh",
               "shaders/core/ripple_body.vsh",
               "shaders/core/ripple_fx.fsh",
               "shaders/core/ripple_fx.vsh",
               "shaders/include/ripple.glsl",
               "shaders/include/ripple_fx.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.ripple.RipplePipeline.install(this, var1);
      var1.own(RipplePipeline::uninstall);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return dev.purxiy.features.ripple.RippleHelper_C.active();
         }

         @Override
         public float fov(float var1) {
            return dev.purxiy.features.ripple.RippleHelper_C.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return dev.purxiy.features.ripple.RippleHelper_C.hides(var1);
         }

         @Override
         public void reset() {
            dev.purxiy.features.ripple.RipplePlay.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return dev.purxiy.features.ripple.RippleHelper_C.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (dev.purxiy.features.ripple.RippleHelper_C.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Math.clamp((dev.purxiy.features.ripple.RippleHelper_C.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-ripple", () -> dev.purxiy.features.ripple.RipplePlay.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(RipplePlay::tick));
      var1.own(RipplePlay::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new RippleHelper_R(this);
      }));
      this.d();
      var1.own(RippleDrawFailures::releaseResources);
      var1.own(RipplePipeline2::releaseResources);
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_K.install(new dev.purxiy.loader.fabric.bridge.MixinListener_K.f() {
         @Override
         public void onAttack(class_1297 var1) {
            dev.purxiy.features.ripple.RipplePipeline.onAttack(var1);
         }

         @Override
         public void onDamage(class_1297 var1, int var2, int var3, Optional<class_243> var4) {
            dev.purxiy.features.ripple.RipplePipeline.onDamage(var1, var2, var3, var4);
         }

         @Override
         public void onAnimate(class_1297 var1, int var2) {
            dev.purxiy.features.ripple.RipplePipeline.onAnimate(var1, var2);
         }

         @Override
         public void onEntityEvent(class_1297 var1, byte var2) {
            dev.purxiy.features.ripple.RipplePipeline.onEntityEvent(var1, var2);
         }

         @Override
         public boolean replacesParticles(class_1297 var1, class_2394 var2) {
            return dev.purxiy.features.ripple.RipplePipeline.replacesParticles(var1, var2);
         }

         @Override
         public void moduleChanged() {
            dev.purxiy.features.ripple.RipplePipeline.moduleChanged();
         }

         @Override
         public void clear() {
            dev.purxiy.features.ripple.RipplePipeline.clear();
         }

         @Override
         public void beginFrame(class_4184 var1, Matrix4fc var2, Matrix4fc var3, GpuBufferSlice var4) {
            dev.purxiy.features.ripple.RipplePipeline.beginFrame(var1, var2, var3, var4);
         }

         @Override
         public void extract(class_1297 var1, class_10017 var2) {
            dev.purxiy.features.ripple.RipplePipeline.extract(var1, var2);
         }

         @Override
         public class_11659 collector(class_10017 var1, class_11659 var2) {
            return dev.purxiy.features.ripple.RipplePipeline.collector(var1, var2);
         }

         @Override
         public void render() {
            dev.purxiy.features.ripple.RipplePipeline.render();
         }
      }));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(105, RipplePipeline::render));
   }
   static {
      long var0 = 83260415785145L;
      String[] var7 = new String[48];
      int var5 = 0;
      String var4 = "áM.\u009e!\u007fß\u0082_Èp\u0091\u0005øDÌ~\u0011\u00067C\\\u0019ñw\b\u000eóù¯\u0094OÛ.\u000e_I\u0019z\u0015?ö¤\u0005¶ë±\u001cy\n\u0007\u009f\u0082þ¬\u000bE\f\u000f\u0006\u0004m\u0097·\u0000\u001ck\u008f¡ë\u0007\u000e+ò\u00adKÓ\u0095\u0080x\u0093õö·Þ¡\u0001ÏÜ²F}¹\u001c\tkÐÚñ»\u0083KAè\u0005à\u000fôr»\b<w\u0089Ob$¨\u008e*ej\u0007\u001b©©Çñ\f,\\Óä'C\u0017VµJNUaWÌ\u001f\u0010Ë\u0001\u000bq\u001bÜ0>è¢\u0005²_\u0004îN\u0006\u0085ÝGMg°,8ø?ÎL,Æè\u007fÉwi$þ\f(IûÛP\\\u0088në8¼/Ä\u0089±Ä\u008bÉ\u007f\u0098&Á?\u0000^^ÿd`\u001aY!ç>Ï´2¥\u008e¡·È\fÓ\u0002\u0080Ä\u0019\u0098tÍb\u008bíòd\u0005¿/\tÖ¨'\u001e#j2D\u0087yCô\u008bÇÈ×%\\>Ä\u0099\u000e\u0096Lå\u0093\u0010ÙRñËå\u0098Ab\u001b7Ó½\u0089Á\u000b\u0005çÙ&\bM*6LÍ×\u0019R\u001d×(ß\\B¼u(]\fõ\u0088\u007fõr\u0097$IÈ¤\u0011õ\u000e®\u0090ï'eJL<Ã>8æ!¦\u0018Rºªècfö\u0083Ìè±[\u0012ø¿\u0015\u0088Ý-\u001d?ìê\\Ý¶\u0004hÙ£t\u000e\u008d \u001aEø\u009c]Wö»\u0089XÊa\u0005\u009eË\u0005*\u008c+Ì°\"\\\u0003ÊYD\bz¸\u008d®¼}\u001f\u0003\u00927G\u0080dº\u0094H§¶ã¾çþÂ§Ü\fö&\nI\u001fO»\u0019\u0004R$:\t\u0018a\u009c'ÍU\u001b¸®5\u0095\u0015µ9\u0085¥ØH\u009fW¿ÖQ@e\u0004¸\u009dC>\u0004\u0004;b_\u0005z\u000b\u0083òU\u001e\u001aB\u008fRÂ9\u0093\u0014°\u0096*\u0006Ö4D÷\u0083F'\u0015\u0087\u0099ø,È\u001aàµÄ\u008d\u0005LwÖÝ\n\u0007ü\u0082\u0019c\u00ad8[\b¤¯¾T\u0084Gtâ\bÔq¢ÿÿE¶o\u0004B\u0094Í¾\u001a(,É\u009f\n\u0080\u008a#\u0099qUÒP\u0090\u0089èµ\u0014¶Õ\bV3{å¤\u0006ßñ\u0007\u0011éÐ\bF\u0090ðÃµÂÿ\u009f\u0006\u0095\u008fjÞD)\u0007\u0000Á¢\u000bÚ5µ\tÒ\u0012¼_ezº\u0080É\u001a½¾1nÈoç(ÉJnÍamA\u009d´WÈ\u0095%\u001d1ÕÄ\u001b\u0003Ég\u007f\u001b¾±\u001b,PöÁíú©cáÿÈah'µ³k\u0015VÛÔçy\u0098\t\u008f\u0015FI(\u00949£¦\u001cÌýU¥\u0099ÇøË×l\u009cqiä®fQÅ*ï\u009f\u0006\u000f\u008b<Jöè%\u0096g|²{\u0097\u0086t$\u009cYÅDåWO×¾\u001d)~\u0019ÕÁ\réøP\u0001ñ\u0081A½\u0084I\u0099O";
      int var6 = "áM.\u009e!\u007fß\u0082_Èp\u0091\u0005øDÌ~\u0011\u00067C\\\u0019ñw\b\u000eóù¯\u0094OÛ.\u000e_I\u0019z\u0015?ö¤\u0005¶ë±\u001cy\n\u0007\u009f\u0082þ¬\u000bE\f\u000f\u0006\u0004m\u0097·\u0000\u001ck\u008f¡ë\u0007\u000e+ò\u00adKÓ\u0095\u0080x\u0093õö·Þ¡\u0001ÏÜ²F}¹\u001c\tkÐÚñ»\u0083KAè\u0005à\u000fôr»\b<w\u0089Ob$¨\u008e*ej\u0007\u001b©©Çñ\f,\\Óä'C\u0017VµJNUaWÌ\u001f\u0010Ë\u0001\u000bq\u001bÜ0>è¢\u0005²_\u0004îN\u0006\u0085ÝGMg°,8ø?ÎL,Æè\u007fÉwi$þ\f(IûÛP\\\u0088në8¼/Ä\u0089±Ä\u008bÉ\u007f\u0098&Á?\u0000^^ÿd`\u001aY!ç>Ï´2¥\u008e¡·È\fÓ\u0002\u0080Ä\u0019\u0098tÍb\u008bíòd\u0005¿/\tÖ¨'\u001e#j2D\u0087yCô\u008bÇÈ×%\\>Ä\u0099\u000e\u0096Lå\u0093\u0010ÙRñËå\u0098Ab\u001b7Ó½\u0089Á\u000b\u0005çÙ&\bM*6LÍ×\u0019R\u001d×(ß\\B¼u(]\fõ\u0088\u007fõr\u0097$IÈ¤\u0011õ\u000e®\u0090ï'eJL<Ã>8æ!¦\u0018Rºªècfö\u0083Ìè±[\u0012ø¿\u0015\u0088Ý-\u001d?ìê\\Ý¶\u0004hÙ£t\u000e\u008d \u001aEø\u009c]Wö»\u0089XÊa\u0005\u009eË\u0005*\u008c+Ì°\"\\\u0003ÊYD\bz¸\u008d®¼}\u001f\u0003\u00927G\u0080dº\u0094H§¶ã¾çþÂ§Ü\fö&\nI\u001fO»\u0019\u0004R$:\t\u0018a\u009c'ÍU\u001b¸®5\u0095\u0015µ9\u0085¥ØH\u009fW¿ÖQ@e\u0004¸\u009dC>\u0004\u0004;b_\u0005z\u000b\u0083òU\u001e\u001aB\u008fRÂ9\u0093\u0014°\u0096*\u0006Ö4D÷\u0083F'\u0015\u0087\u0099ø,È\u001aàµÄ\u008d\u0005LwÖÝ\n\u0007ü\u0082\u0019c\u00ad8[\b¤¯¾T\u0084Gtâ\bÔq¢ÿÿE¶o\u0004B\u0094Í¾\u001a(,É\u009f\n\u0080\u008a#\u0099qUÒP\u0090\u0089èµ\u0014¶Õ\bV3{å¤\u0006ßñ\u0007\u0011éÐ\bF\u0090ðÃµÂÿ\u009f\u0006\u0095\u008fjÞD)\u0007\u0000Á¢\u000bÚ5µ\tÒ\u0012¼_ezº\u0080É\u001a½¾1nÈoç(ÉJnÍamA\u009d´WÈ\u0095%\u001d1ÕÄ\u001b\u0003Ég\u007f\u001b¾±\u001b,PöÁíú©cáÿÈah'µ³k\u0015VÛÔçy\u0098\t\u008f\u0015FI(\u00949£¦\u001cÌýU¥\u0099ÇøË×l\u009cqiä®fQÅ*ï\u009f\u0006\u000f\u008b<Jöè%\u0096g|²{\u0097\u0086t$\u009cYÅDåWO×¾\u001d)~\u0019ÕÁ\réøP\u0001ñ\u0081A½\u0084I\u0099O"
         .length();
      char var3 = '\f';
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var26;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var8 = 0;
               var26 = var15;
               int _vf_len_1 = var10003;
               char[] var36;
               int var10004;
               if (var10003 <= 1) {
                  var36 = var15;
                  var10004 = var8;
               } else {
                  var26 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var36 = var15;
                  var10004 = var8;
               }

               while (true) {
                  var36[var10004] = (char)(var36[var10004] ^ switch (var8 % 7) {
                     case 0 -> 77;
                     case 1 -> 120;
                     case 2 -> 25;
                     case 3 -> 20;
                     case 4 -> 56;
                     case 5 -> 107;
                     default -> 118;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var36 = var26;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var36 = var26;
                     var10004 = var8;
                  }
               }
            }

            String var43 = new String(var26).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var43;
                  if ((var10 += var3) >= var6) {
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  if (var5 >= var7.length) {
                     break label52;
                  }
                  var7[var5++] = var43;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "b^¤\u007fý\u0091$\u00adY3\u0092\u0089þîËèìVú«\u0010IÈ\u009d,þ\næLó\u001c\u0006õ \u0082%\u0082\u009a\u0007À\u0003\"±";
                  var6 = "b^¤\u007fý\u0091$\u00adY3\u0092\u0089þîËèìVú«\u0010IÈ\u009d,þ\næLó\u001c\u0006õ \u0082%\u0082\u009a\u0007À\u0003\"±".length();
                  var3 = 6;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }

                     a = var7;
                     b = new String[48];
                     int var12 = 1820226764;
                     int var10001;
                     var10001 = 1820221489;
                     int var32 = (int)var0;
                     E = "Everyone";
                     int var13 = 1820226784;
                     var10001 = 1820223537;
                     int var33 = (int)var0;
                     f = "Your hits";
                     
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -13231) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 226;
            case 1 -> 92;
            case 2 -> 50;
            case 3 -> 177;
            case 4 -> 32;
            case 5 -> 72;
            case 6 -> 26;
            case 7 -> 44;
            case 8 -> 193;
            case 9 -> 97;
            case 10 -> 205;
            case 11 -> 58;
            case 12 -> 15;
            case 13 -> 141;
            case 14 -> 125;
            case 15 -> 207;
            case 16 -> 23;
            case 17 -> 60;
            case 18 -> 192;
            case 19 -> 80;
            case 20 -> 33;
            case 21 -> 162;
            case 22 -> 161;
            case 23 -> 144;
            case 24 -> 142;
            case 25 -> 230;
            case 26 -> 150;
            case 27 -> 243;
            case 28 -> 46;
            case 29 -> 223;
            case 30 -> 139;
            case 31 -> 250;
            case 32 -> 116;
            case 33 -> 28;
            case 34 -> 77;
            case 35 -> 111;
            case 36 -> 183;
            case 37 -> 191;
            case 38 -> 9;
            case 39 -> 218;
            case 40 -> 196;
            case 41 -> 86;
            case 42 -> 49;
            case 43 -> 216;
            case 44 -> 126;
            case 45 -> 206;
            case 46 -> 100;
            case 47 -> 236;
            case 48 -> 180;
            case 49 -> 29;
            case 50 -> 64;
            case 51 -> 8;
            case 52 -> 103;
            case 53 -> 169;
            case 54 -> 14;
            case 55 -> 173;
            case 56 -> 24;
            case 57 -> 208;
            case 58 -> 253;
            case 59 -> 12;
            case 60 -> 113;
            case 61 -> 35;
            case 62 -> 124;
            case 63 -> 171;
            case 64 -> 252;
            case 65 -> 99;
            case 66 -> 219;
            case 67 -> 71;
            case 68 -> 198;
            case 69 -> 210;
            case 70 -> 73;
            case 71 -> 98;
            case 72 -> 204;
            case 73 -> 36;
            case 74 -> 95;
            case 75 -> 251;
            case 76 -> 4;
            case 77 -> 101;
            case 78 -> 189;
            case 79 -> 174;
            case 80 -> 194;
            case 81 -> 55;
            case 82 -> 22;
            case 83 -> 202;
            case 84 -> 154;
            case 85 -> 70;
            case 86 -> 38;
            case 87 -> 3;
            case 88 -> 186;
            case 89 -> 140;
            case 90 -> 56;
            case 91 -> 157;
            case 92 -> 188;
            case 93 -> 40;
            case 94 -> 227;
            case 95 -> 82;
            case 96 -> 91;
            case 97 -> 107;
            case 98 -> 254;
            case 99 -> 75;
            case 100 -> 102;
            case 101 -> 255;
            case 102 -> 152;
            case 103 -> 145;
            case 104 -> 182;
            case 105 -> 119;
            case 106 -> 117;
            case 107 -> 88;
            case 108 -> 220;
            case 109 -> 187;
            case 110 -> 112;
            case 111 -> 79;
            case 112 -> 68;
            case 113 -> 54;
            case 114 -> 160;
            case 115 -> 138;
            case 116 -> 237;
            case 117 -> 81;
            case 118 -> 18;
            case 119 -> 128;
            case 120 -> 156;
            case 121 -> 31;
            case 122 -> 52;
            case 123 -> 121;
            case 124 -> 69;
            case 125 -> 16;
            case 126 -> 6;
            case 127 -> 130;
            case 128 -> 170;
            case 129 -> 7;
            case 130 -> 155;
            case 131 -> 62;
            case 132 -> 96;
            case 133 -> 165;
            case 134 -> 231;
            case 135 -> 48;
            case 136 -> 42;
            case 137 -> 215;
            case 138 -> 83;
            case 139 -> 158;
            case 140 -> 240;
            case 141 -> 104;
            case 142 -> 78;
            case 143 -> 224;
            case 144 -> 166;
            case 145 -> 76;
            case 146 -> 5;
            case 147 -> 146;
            case 148 -> 136;
            case 149 -> 67;
            case 150 -> 222;
            case 151 -> 195;
            case 152 -> 221;
            case 153 -> 43;
            case 154 -> 39;
            case 155 -> 159;
            case 156 -> 137;
            case 157 -> 11;
            case 158 -> 85;
            case 159 -> 249;
            case 160 -> 179;
            case 161 -> 209;
            case 162 -> 212;
            case 163 -> 175;
            case 164 -> 66;
            case 165 -> 242;
            case 166 -> 106;
            case 167 -> 17;
            case 168 -> 65;
            case 169 -> 239;
            case 170 -> 148;
            case 171 -> 132;
            case 172 -> 47;
            case 173 -> 25;
            case 174 -> 115;
            case 175 -> 168;
            case 176 -> 185;
            case 177 -> 114;
            case 178 -> 123;
            case 179 -> 184;
            case 180 -> 93;
            case 181 -> 143;
            case 182 -> 90;
            case 183 -> 238;
            case 184 -> 34;
            case 185 -> 41;
            case 186 -> 89;
            case 187 -> 176;
            case 188 -> 74;
            case 189 -> 234;
            case 190 -> 133;
            case 191 -> 167;
            case 192 -> 51;
            case 193 -> 190;
            case 194 -> 225;
            case 195 -> 59;
            case 196 -> 10;
            case 197 -> 134;
            case 198 -> 201;
            case 199 -> 228;
            case 200 -> 87;
            case 201 -> 199;
            case 202 -> 233;
            case 203 -> 19;
            case 204 -> 13;
            case 205 -> 30;
            case 206 -> 118;
            case 207 -> 122;
            case 208 -> 203;
            case 209 -> 247;
            case 210 -> 108;
            case 211 -> 2;
            case 212 -> 147;
            case 213 -> 21;
            case 214 -> 110;
            case 215 -> 63;
            case 216 -> 109;
            case 217 -> 245;
            case 218 -> 27;
            case 219 -> 248;
            case 220 -> 235;
            case 221 -> 244;
            case 222 -> 211;
            case 223 -> 45;
            case 224 -> 57;
            case 225 -> 94;
            case 226 -> 200;
            case 227 -> 151;
            case 228 -> 178;
            case 229 -> 246;
            case 230 -> 181;
            case 231 -> 214;
            case 232 -> 197;
            case 233 -> 213;
            case 234 -> 153;
            case 235 -> 127;
            case 236 -> 232;
            case 237 -> 61;
            case 238 -> 217;
            case 239 -> 135;
            case 240 -> 229;
            case 241 -> 105;
            case 242 -> 131;
            case 243 -> 164;
            case 244 -> 120;
            case 245 -> 0;
            case 246 -> 1;
            case 247 -> 37;
            case 248 -> 53;
            case 249 -> 163;
            case 250 -> 149;
            case 251 -> 20;
            case 252 -> 129;
            case 253 -> 84;
            case 254 -> 172;
            default -> 241;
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
