package dev.purxiy.features.outline;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;
import net.minecraft.class_12074;
import net.minecraft.class_1269;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3965;

public final class BlockOutlineModule extends FeatureModule {
   public final ModeSetting G;
   public final ColorSetting D;
   public final BooleanSetting N;
   public final ColorSetting H;
   public final dev.purxiy.core.setting.NumberSetting B;
   public final dev.purxiy.core.setting.NumberSetting h;
   public final dev.purxiy.core.setting.NumberSetting g;
   public final dev.purxiy.core.setting.NumberSetting V;
   public final BooleanSetting r;
   public final dev.purxiy.core.setting.NumberSetting U;
   public final dev.purxiy.core.setting.NumberSetting Z;
   public final BooleanSetting I;
   public final BooleanSetting v;
   public final BooleanSetting R;
   public static int n;
   private static final String[] a;
   private static final String[] b;

   public BlockOutlineModule() {
      super("block_outline", "Block Outline", "A cleaner outline for the block you target", "square-dashed");
      String[] var118 = new String[2];
      var118[0] = "Outline";
      var118[1] = "Corners";
      this.G = this.mode("style", "Style", "Every edge, or only the corners", "Outline", var118);
      this.D = this.color("color", "Colour", null, -4907020, true).followsAccent();
      this.N = this.bool("gradient", "Gradient", "Blend into a second colour towards the top", true);
      this.H = this.color("color2", "Second colour", null, -42279, true).followsAccent();
      this.B = this.number("width", "Line width", null, 2.0, 0.5, 5.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit(" px"));
      this.h = this.number("glow", "Glow", "A soft halo of light around the lines", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.g = this.number("fill", "Fill", "Tint the faces as well", 0.0, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.V = this.number("aim_light", "Aim light", "A soft light that follows your crosshair over the block", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.r = this.bool("glide", "Glide", "Slide smoothly from block to block", true);
      this.U = this.number("speed", "Animation speed", "How fast the outline glides, fades and shimmers", 1.0, 0.25, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.Z = this.number("shimmer", "Shimmer", "Now and then, a sheen of light sweeps over the edges", 0.4, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.I = this.bool("mining", "Mining progress", "The outline draws itself in while you break a block", true);
      this.v = this.bool("feedback", "Feedback", "A flash when you place a block, a ripple when one breaks", true);
      this.R = this.bool("hidden_edges", "Hidden edges", "Faintly dashed edges behind the block, like a blueprint", false);
      this.H.visibleWhen(this.N::enabled);
   }

   public boolean corners() {
      return this.G.is("Corners");
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 41435704726075L;
      var1.own(MixinSHA256.install(var1, List.of("shaders/core/outline.fsh", "shaders/core/outline.vsh", "shaders/include/outline.glsl")));
      var1.own(RenderBridge.acquire(this.id()));
      OutlineDrawFailures.install(this, var1);
      var1.own(OutlineDrawFailures::uninstall);
      var1.own(MixinListener_Y1.VIEW.subscribe(0, (var0, var1x, var2x, var3) -> OutlineDrawFailures.beginFrame(var2x)));
      var1.own(MixinListener_Y1.OUTLINE.subscribe(0, new MixinListener_Y1.i() {
         @Override
         public void extract(class_12074 var1) {
            OutlineDrawFailures.extract(var1);
         }

         @Override
         public boolean render(boolean var1, class_243 var2) {
            return OutlineDrawFailures.render(var1, var2);
         }

         @Override
         public void beforeBreak(class_2338 var1) {
            OutlineDrawFailures.beforeBreak(var1);
         }

         @Override
         public void afterBreak(class_2338 var1, boolean var2) {
            OutlineDrawFailures.afterBreak(var1, var2);
         }

         @Override
         public void beforeUse(class_3965 var1) {
            OutlineDrawFailures.beforeUse(var1);
         }

         @Override
         public void afterUse(class_3965 var1, class_1269 var2) {
            OutlineDrawFailures.afterUse(var1, var2);
         }
      }));
   }
   static {
      String[] var5 = new String[51];
      int var3 = 0;
      String var2 = "MØ\u009c¸O\u00984\u0093¬T_ì\u007f\u0088_¸\u0089yº©E¼\u0091\u009a\u0093\u0018´×\u0018Ù³\u0096tæVïu\fb bÜfd\rX\u001e\u008a¦\u000e\u001fÒsýL¨ìqÏï[²%é¥\u008d\u0088Ô\u0017çZ\u0089\u0015ÁÈzõK\u0005\"\u001eÑ\u0005a¾áºº\"e8ÓjüürÄS\u0018tNa\u0082ÿ\u000f\u0086Ì&B1\u0012\bï\u0000u\u000b²©ÙR\u0092oÂ8\u001eQã\u008a\u0010ºpxslz!ß©¢yÙlÔëOG©oÙe\nºÑÑ6ô©ã]#\u0088\u007fëSÅ\u0083æãø}t\u009c>\u0002\u00039ÃÝ£Ò\b,Ù@\u008b\u008b\u0085\f\u001f\u0004Á\u0001ó^\u0005\u000b\\³SQ\nëmùd\u001bKy\u0086p\u007f\r\u009eå¦ò\u0012Á\u0096¡öxÛ<ò\u0005èÝôÖ\u0018\u0004\u0097c\u001d\u0012\tDÓ\u0087\u0089û\u0095®\u008cE\u0007\n\u0017>\u0002I\u009cÌ\u0005¾¸\u009ci\u0007\rÝ×ü,\u0091Ôt%\b\u0010ÌÝá\u0003jJ>\u0006\u001cÔë\u009fNz\u0018\u0091\u00ada\\£h\u0099\f\"\u000bÑ!PÕ§#l\u001f¥»nÊ:´\bàÒØ\u001f\u0017\u0013øV\u0005åáëÏw\r\u0088\u001d\u007fÉ¡\u0010\nÑØ¢`|T\u0007Z\u008d=µY\u001eÆ\u0016>äXD/\u007fþbõÌ\u0013÷3Õ\u009d©Ë°´.4r\u0018\u0015\u0019ñÊ±ºÛVj@ØHqø\u0083\u0086è«5-|\bxþ\tóéU±¡\u0002å~,\bÞ\t:\u0091ÄÆåw\u001c\"Á\u0017ÑmÙ@:\u0013Ì\u00adñ¶ìz5Æñ\u0089ðõ\u0083ðÒXz\u008a\u0095\u0004êQ´ê\u0007<Ez÷{\b\u0019\u0005Ì\u0000Õ\u0005\u008e\u000fÙX\u009eÎ¹\u0083ã\u0099E\r\u001böôÆ63\t\u0005µ\r·\u0089W\u0094\u00162\u000bbµM-\u008d´àE5È+\u0007åÉØ\n(\u0087&/%c\u001c\u008bÚ=Öö+ìo-ïí\u00115\u0013°ò\u00907m~e\u0004;6³\u0015+È\u0016\u009bÃ%\u0083F\u001f\u008eÉP\u0087gÞ\u0085\u0093\u001c+WëÉÍ\u0094µ£ ä\u0092\u0090\u009cp§ÓÇ3\u007f\u008ag`à\u009aØÇä\rÕ\u000f4£©R·\u0087\u0085wõc\u0086\u009fÑ¿\u0085\u0006\n\u001fÀ&r\u009e*\u0082\\u+c\u009c\u009c©-ó\u001e\u0088Lñ\bÞ\u000f°é$²4qåY^ùÔlwK)±\u0017BR\u0088 q\u0089\u000e\u0099\u0005É\u0005VÞ^/°\u0000\u000fJ¹u¹\u0085e\u0011\b\u001a=²äÏ\u0004\u0082¨\bÁ½\u001fz\u008eÉ3\u008bIÑC\u001cçaBBmNÆõí\u009d§õ~äÒ\u0007\u0096²/\tÑ×L\u0006$\u0082ÈU-c*Q^j¬Go>µ\u0098U!îY´x\u0087\u0086y\u0091ÕîãÑ¾F\u0080J\u000f\u0010\u0003ÎcWZu0\u008d¶\u001cÌ±D\r\"\u0089\u000e[\u008f=ïä@\u0004s¨64\\ÞT\u0091Õ\u0001Ä±kU\u001a\u0006ß\u0014!é5\u0099yJß²X;A\u0006\u001c\u0011½²Ý7OçBW\u009d\u009b)\u0086»M\u008c\u008eò¦¼\u0001\u0080\u009còD7S\u001d_\u00007\u008f;uE\u0007l¸±Îh-3 ]6::¦þÍÁ¤$¥\u001b`Ôý\u0083§\u0093î!9¼:\u0093\u0007ú\u0005^Oþ!\u0088àvµë&\fõ\u0081´ø¼à)È\n\u0098$L\u0007R@<\fy)Â\u0004K\u000e¤\u0001";
      int var4 = "MØ\u009c¸O\u00984\u0093¬T_ì\u007f\u0088_¸\u0089yº©E¼\u0091\u009a\u0093\u0018´×\u0018Ù³\u0096tæVïu\fb bÜfd\rX\u001e\u008a¦\u000e\u001fÒsýL¨ìqÏï[²%é¥\u008d\u0088Ô\u0017çZ\u0089\u0015ÁÈzõK\u0005\"\u001eÑ\u0005a¾áºº\"e8ÓjüürÄS\u0018tNa\u0082ÿ\u000f\u0086Ì&B1\u0012\bï\u0000u\u000b²©ÙR\u0092oÂ8\u001eQã\u008a\u0010ºpxslz!ß©¢yÙlÔëOG©oÙe\nºÑÑ6ô©ã]#\u0088\u007fëSÅ\u0083æãø}t\u009c>\u0002\u00039ÃÝ£Ò\b,Ù@\u008b\u008b\u0085\f\u001f\u0004Á\u0001ó^\u0005\u000b\\³SQ\nëmùd\u001bKy\u0086p\u007f\r\u009eå¦ò\u0012Á\u0096¡öxÛ<ò\u0005èÝôÖ\u0018\u0004\u0097c\u001d\u0012\tDÓ\u0087\u0089û\u0095®\u008cE\u0007\n\u0017>\u0002I\u009cÌ\u0005¾¸\u009ci\u0007\rÝ×ü,\u0091Ôt%\b\u0010ÌÝá\u0003jJ>\u0006\u001cÔë\u009fNz\u0018\u0091\u00ada\\£h\u0099\f\"\u000bÑ!PÕ§#l\u001f¥»nÊ:´\bàÒØ\u001f\u0017\u0013øV\u0005åáëÏw\r\u0088\u001d\u007fÉ¡\u0010\nÑØ¢`|T\u0007Z\u008d=µY\u001eÆ\u0016>äXD/\u007fþbõÌ\u0013÷3Õ\u009d©Ë°´.4r\u0018\u0015\u0019ñÊ±ºÛVj@ØHqø\u0083\u0086è«5-|\bxþ\tóéU±¡\u0002å~,\bÞ\t:\u0091ÄÆåw\u001c\"Á\u0017ÑmÙ@:\u0013Ì\u00adñ¶ìz5Æñ\u0089ðõ\u0083ðÒXz\u008a\u0095\u0004êQ´ê\u0007<Ez÷{\b\u0019\u0005Ì\u0000Õ\u0005\u008e\u000fÙX\u009eÎ¹\u0083ã\u0099E\r\u001böôÆ63\t\u0005µ\r·\u0089W\u0094\u00162\u000bbµM-\u008d´àE5È+\u0007åÉØ\n(\u0087&/%c\u001c\u008bÚ=Öö+ìo-ïí\u00115\u0013°ò\u00907m~e\u0004;6³\u0015+È\u0016\u009bÃ%\u0083F\u001f\u008eÉP\u0087gÞ\u0085\u0093\u001c+WëÉÍ\u0094µ£ ä\u0092\u0090\u009cp§ÓÇ3\u007f\u008ag`à\u009aØÇä\rÕ\u000f4£©R·\u0087\u0085wõc\u0086\u009fÑ¿\u0085\u0006\n\u001fÀ&r\u009e*\u0082\\u+c\u009c\u009c©-ó\u001e\u0088Lñ\bÞ\u000f°é$²4qåY^ùÔlwK)±\u0017BR\u0088 q\u0089\u000e\u0099\u0005É\u0005VÞ^/°\u0000\u000fJ¹u¹\u0085e\u0011\b\u001a=²äÏ\u0004\u0082¨\bÁ½\u001fz\u008eÉ3\u008bIÑC\u001cçaBBmNÆõí\u009d§õ~äÒ\u0007\u0096²/\tÑ×L\u0006$\u0082ÈU-c*Q^j¬Go>µ\u0098U!îY´x\u0087\u0086y\u0091ÕîãÑ¾F\u0080J\u000f\u0010\u0003ÎcWZu0\u008d¶\u001cÌ±D\r\"\u0089\u000e[\u008f=ïä@\u0004s¨64\\ÞT\u0091Õ\u0001Ä±kU\u001a\u0006ß\u0014!é5\u0099yJß²X;A\u0006\u001c\u0011½²Ý7OçBW\u009d\u009b)\u0086»M\u008c\u008eò¦¼\u0001\u0080\u009còD7S\u001d_\u00007\u008f;uE\u0007l¸±Îh-3 ]6::¦þÍÁ¤$¥\u001b`Ôý\u0083§\u0093î!9¼:\u0093\u0007ú\u0005^Oþ!\u0088àvµë&\fõ\u0081´ø¼à)È\n\u0098$L\u0007R@<\fy)Â\u0004K\u000e¤\u0001"
         .length();
      char var1 = '%';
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
                     case 0 -> 24;
                     case 1 -> 13;
                     case 2 -> 44;
                     case 3 -> 73;
                     case 4 -> 34;
                     case 5 -> 80;
                     default -> 19;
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
                     b = new String[51];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[51];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "M\u001còcÐ°ÿ\bF\u009e(\u0096\t\";p";
                  var4 = "M\u001còcÐ°ÿ\bF\u009e(\u0096\t\";p".length();
                  var1 = 7;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
