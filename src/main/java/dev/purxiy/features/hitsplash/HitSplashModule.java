package dev.purxiy.features.hitsplash;

import dev.purxiy.core.setting.ColorSetting;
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
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import javax.annotation.Nullable;

public final class HitSplashModule extends FeatureModule {
   public final ModeSetting Z;
   public final ColorSetting p;
   public final dev.purxiy.core.setting.NumberSetting N;
   public final dev.purxiy.core.setting.NumberSetting J;
   public final dev.purxiy.core.setting.NumberSetting x;
   public final dev.purxiy.core.setting.BooleanSetting y;
   private static final String[] a;
   private static final String[] b;

   public HitSplashModule() {
      super("hit_splash", "Hit Splash", "Glowing splashes where your hits land", "droplets");
      long var1 = 19507916115949L;
      long var3 = var1 ^ 105033018200996L;
      this.Z = this.mode("palette", "Palette", "The colours of the ink", "Accent", HitsplashCustom.names()).renamed(HitsplashCustom.w);
      this.p = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.N = this.number("size", "Size", "How big the splashes are", 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.J = this.number("duration", "Duration", "How long a splash stays on the ground", 6.0, 2.0, 20.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit("s"));
      this.x = this.number("glow", "Glow", "Its light, brightest where hits pile up", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.y = this.bool("others", "Other players", "Splashes where other players land hits too", false);
      this.p.visibleWhen(() -> this.Z.is(a(304868820 - 15710, -304868820 - -6211, (int)var3)));
   }

   private void V() {
      HitsplashPipeline.prepare();
   }

   @Override
   protected void onDisable() {
      dev.purxiy.features.hitsplash.HitsplashDrawFailures.clear();
   }

   @Nullable
   @Override
   public ScreenListener_T studio() {
      return HitsplashPlay.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      class_1297 var3 = null;
      long var2 = 70403950661273L;
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/hit_splash.fsh",
               "shaders/core/hit_splash.vsh",
               "shaders/core/hit_splash_drops.fsh",
               "shaders/core/hit_splash_drops.vsh",
               "shaders/include/hit_splash.glsl"
            )
         )
      );
      var1.own(RenderBridge.acquire(this.id()));
      dev.purxiy.features.hitsplash.HitsplashDrawFailures.install(this, var1);
      var1.own(HitsplashDrawFailures::uninstall);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return HitsplashHelper_C.active();
         }

         @Override
         public float fov(float var1) {
            return HitsplashHelper_C.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return HitsplashHelper_C.hides(var1);
         }

         @Override
         public void reset() {
            HitsplashPlay.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return HitsplashHelper_C.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (HitsplashHelper_C.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Math.clamp((HitsplashHelper_C.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-hit-splash", () -> HitsplashPlay.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(HitsplashPlay::tick));
      var1.own(HitsplashPlay::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new HitsplashHelper_Q(this);
      }));
      this.V();
      var1.own(HitsplashPipeline::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(95, (var0, var1x, var2x, _l_var3) -> dev.purxiy.features.hitsplash.HitsplashDrawFailures.beginFrame(var0, var1x, var2x, _l_var3)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(95, HitsplashDrawFailures::render));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onActualAttack(HitsplashDrawFailures::onAttack));
      var1.own(MixinListener_Y1.DAMAGE.subscribe(0, HitsplashDrawFailures::onDamage));
      var1.own(MixinListener_Y1.ENTITY_EVENT.subscribe(0, HitsplashDrawFailures::onEntityEvent));
   }
   static {
      String[] var5 = new String[64];
      int var3 = 0;
      String var2 = "6§\\~¾*\u009e8\u0091%/\\èT\u0011æ\u0007Ø\u0087\u0015\rÖáø\u0088\u008eÆ\u000evâ\t\u00adü\u008e¼zÎb^)`Ék\u0005[¤{\u0086\u0004¸á\u0089z\u0018ìyRê\u0017©é3óÓ\u0086\u0099Ó%i\u008aF\u0013\u0016Íi§J%\nEÖ@¦'©×HYÕ\u001fÅi=K)JÝ8þZ\u009f\"0\u0083Ú\u0086\u0003\u0014× 1¢f²9Õ\u00adúP\u0096~\nôRRIEÄ¿åT`\rà¨+íÔí\u0094\u0097¼\u0093Øð\u0018\u0012/Ý\u0007\u0096æ¶\u00adPu\u0012Ø\u008d+\u000bvO¥«\u0006$U\u0097RCI\u0006&ez&}\u008d*Pn¦µà*&1\u001cµ¨ì»s\tù\u0088²(ø®1¬Àj\u0096Ð*d\u00050H\u00893óI^çv3<±\u0006©ÀÆ\u0015\u001f¦%Ä\u001e¡2y\bNà\u0000±\u0016\u008fé\u0096'õô³t3Û¨V\\æ\u000e\u0095x\u0084sx>s\u000fi\f5\u0004\u00864éw!¤\u0096\u0011´¬µmÇâ¤FÕbY\u008d\u000bS\u008f\b9\\×\u009fA\u0095H\u008c\u0007\u0002\u0081ÂÏ<\u0016ä\u0091Þ\u0010×ðÛ\u0091Þ;\u0014ÝI»é\u0098\u0088ëòdVÁ\u0006à;½¯cÛ\u0007\u001b+\u0088*\"A\u0099\u001bi(¨c\u009bO\u008b\u0098>OÝ¨\u0011öãþ\u009e1±îk-yoKÓ\u0012\b0DAUÆ7\u000f®\u001b#uáÈ²:®6\u009a\u009aI\u0012\u0083¡±\u0014ÔløEBX\\Áÿ\u0006\u0096!~£J\u0012Ça\u0000]O÷ó¿Ô\u0014[¢\u0089ºS\u009f7\u0003òÛ8\u001b9m´Ì\u0004fö\bé\u0087^-%8sO\u0007,\u0091J}z«\u0092%\u0083Å¿}¤]Y,\u0099\u0096PJçz\u0081ììÇ-\u0011\u009bÃ|÷\u009a\u0012H×'TXCû5t(\u0000'Ô[pÖÙ.ÿ\u008b1Á\u009bU\u009c¯ªèSzEK×\u0086\u0087Õ\u0080°µõ\u0099\u009eýnt9Þd+ÉV\u0004S5Ðà";
      int var4 = "6§\\~¾*\u009e8\u0091%/\\èT\u0011æ\u0007Ø\u0087\u0015\rÖáø\u0088\u008eÆ\u000evâ\t\u00adü\u008e¼zÎb^)`Ék\u0005[¤{\u0086\u0004¸á\u0089z\u0018ìyRê\u0017©é3óÓ\u0086\u0099Ó%i\u008aF\u0013\u0016Íi§J%\nEÖ@¦'©×HYÕ\u001fÅi=K)JÝ8þZ\u009f\"0\u0083Ú\u0086\u0003\u0014× 1¢f²9Õ\u00adúP\u0096~\nôRRIEÄ¿åT`\rà¨+íÔí\u0094\u0097¼\u0093Øð\u0018\u0012/Ý\u0007\u0096æ¶\u00adPu\u0012Ø\u008d+\u000bvO¥«\u0006$U\u0097RCI\u0006&ez&}\u008d*Pn¦µà*&1\u001cµ¨ì»s\tù\u0088²(ø®1¬Àj\u0096Ð*d\u00050H\u00893óI^çv3<±\u0006©ÀÆ\u0015\u001f¦%Ä\u001e¡2y\bNà\u0000±\u0016\u008fé\u0096'õô³t3Û¨V\\æ\u000e\u0095x\u0084sx>s\u000fi\f5\u0004\u00864éw!¤\u0096\u0011´¬µmÇâ¤FÕbY\u008d\u000bS\u008f\b9\\×\u009fA\u0095H\u008c\u0007\u0002\u0081ÂÏ<\u0016ä\u0091Þ\u0010×ðÛ\u0091Þ;\u0014ÝI»é\u0098\u0088ëòdVÁ\u0006à;½¯cÛ\u0007\u001b+\u0088*\"A\u0099\u001bi(¨c\u009bO\u008b\u0098>OÝ¨\u0011öãþ\u009e1±îk-yoKÓ\u0012\b0DAUÆ7\u000f®\u001b#uáÈ²:®6\u009a\u009aI\u0012\u0083¡±\u0014ÔløEBX\\Áÿ\u0006\u0096!~£J\u0012Ça\u0000]O÷ó¿Ô\u0014[¢\u0089ºS\u009f7\u0003òÛ8\u001b9m´Ì\u0004fö\bé\u0087^-%8sO\u0007,\u0091J}z«\u0092%\u0083Å¿}¤]Y,\u0099\u0096PJçz\u0081ììÇ-\u0011\u009bÃ|÷\u009a\u0012H×'TXCû5t(\u0000'Ô[pÖÙ.ÿ\u008b1Á\u009bU\u009c¯ªèSzEK×\u0086\u0087Õ\u0080°µõ\u0099\u009eýnt9Þd+ÉV\u0004S5Ðà"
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
                     case 0 -> 100;
                     case 1 -> 89;
                     case 2 -> 117;
                     case 3 -> 76;
                     case 4 -> 8;
                     case 5 -> 48;
                     default -> 67;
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
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[64];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "`¹r\u001c\u0006!\u0017ü\u0004«½hF";
                  var4 = "`¹r\u001c\u0006!\u0017ü\u0004«½hF".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -5074) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 101;
            case 1 -> 117;
            case 2 -> 140;
            case 3 -> 40;
            case 4 -> 92;
            case 5 -> 74;
            case 6 -> 48;
            case 7 -> 227;
            case 8 -> 243;
            case 9 -> 249;
            case 10 -> 83;
            case 11 -> 97;
            case 12 -> 123;
            case 13 -> 64;
            case 14 -> 136;
            case 15 -> 54;
            case 16 -> 191;
            case 17 -> 209;
            case 18 -> 31;
            case 19 -> 112;
            case 20 -> 214;
            case 21 -> 0;
            case 22 -> 86;
            case 23 -> 137;
            case 24 -> 39;
            case 25 -> 179;
            case 26 -> 19;
            case 27 -> 147;
            case 28 -> 20;
            case 29 -> 150;
            case 30 -> 42;
            case 31 -> 127;
            case 32 -> 107;
            case 33 -> 166;
            case 34 -> 177;
            case 35 -> 122;
            case 36 -> 187;
            case 37 -> 164;
            case 38 -> 170;
            case 39 -> 174;
            case 40 -> 113;
            case 41 -> 22;
            case 42 -> 231;
            case 43 -> 176;
            case 44 -> 254;
            case 45 -> 26;
            case 46 -> 211;
            case 47 -> 11;
            case 48 -> 30;
            case 49 -> 59;
            case 50 -> 219;
            case 51 -> 1;
            case 52 -> 36;
            case 53 -> 160;
            case 54 -> 99;
            case 55 -> 29;
            case 56 -> 252;
            case 57 -> 115;
            case 58 -> 189;
            case 59 -> 125;
            case 60 -> 121;
            case 61 -> 41;
            case 62 -> 17;
            case 63 -> 60;
            case 64 -> 10;
            case 65 -> 201;
            case 66 -> 222;
            case 67 -> 106;
            case 68 -> 129;
            case 69 -> 27;
            case 70 -> 32;
            case 71 -> 213;
            case 72 -> 212;
            case 73 -> 5;
            case 74 -> 185;
            case 75 -> 218;
            case 76 -> 126;
            case 77 -> 183;
            case 78 -> 173;
            case 79 -> 133;
            case 80 -> 100;
            case 81 -> 156;
            case 82 -> 61;
            case 83 -> 89;
            case 84 -> 139;
            case 85 -> 3;
            case 86 -> 49;
            case 87 -> 199;
            case 88 -> 37;
            case 89 -> 225;
            case 90 -> 52;
            case 91 -> 228;
            case 92 -> 248;
            case 93 -> 93;
            case 94 -> 94;
            case 95 -> 90;
            case 96 -> 240;
            case 97 -> 210;
            case 98 -> 180;
            case 99 -> 88;
            case 100 -> 220;
            case 101 -> 96;
            case 102 -> 178;
            case 103 -> 165;
            case 104 -> 235;
            case 105 -> 239;
            case 106 -> 76;
            case 107 -> 14;
            case 108 -> 158;
            case 109 -> 85;
            case 110 -> 47;
            case 111 -> 43;
            case 112 -> 207;
            case 113 -> 50;
            case 114 -> 116;
            case 115 -> 58;
            case 116 -> 56;
            case 117 -> 18;
            case 118 -> 12;
            case 119 -> 163;
            case 120 -> 71;
            case 121 -> 233;
            case 122 -> 73;
            case 123 -> 79;
            case 124 -> 118;
            case 125 -> 230;
            case 126 -> 188;
            case 127 -> 25;
            case 128 -> 161;
            case 129 -> 44;
            case 130 -> 4;
            case 131 -> 134;
            case 132 -> 95;
            case 133 -> 143;
            case 134 -> 77;
            case 135 -> 196;
            case 136 -> 238;
            case 137 -> 144;
            case 138 -> 70;
            case 139 -> 237;
            case 140 -> 223;
            case 141 -> 68;
            case 142 -> 35;
            case 143 -> 149;
            case 144 -> 7;
            case 145 -> 175;
            case 146 -> 192;
            case 147 -> 244;
            case 148 -> 215;
            case 149 -> 184;
            case 150 -> 67;
            case 151 -> 130;
            case 152 -> 109;
            case 153 -> 236;
            case 154 -> 186;
            case 155 -> 102;
            case 156 -> 229;
            case 157 -> 153;
            case 158 -> 75;
            case 159 -> 154;
            case 160 -> 72;
            case 161 -> 208;
            case 162 -> 251;
            case 163 -> 171;
            case 164 -> 2;
            case 165 -> 224;
            case 166 -> 28;
            case 167 -> 131;
            case 168 -> 98;
            case 169 -> 247;
            case 170 -> 110;
            case 171 -> 245;
            case 172 -> 204;
            case 173 -> 21;
            case 174 -> 241;
            case 175 -> 162;
            case 176 -> 84;
            case 177 -> 169;
            case 178 -> 81;
            case 179 -> 66;
            case 180 -> 181;
            case 181 -> 23;
            case 182 -> 250;
            case 183 -> 78;
            case 184 -> 51;
            case 185 -> 200;
            case 186 -> 91;
            case 187 -> 6;
            case 188 -> 172;
            case 189 -> 193;
            case 190 -> 232;
            case 191 -> 242;
            case 192 -> 246;
            case 193 -> 141;
            case 194 -> 253;
            case 195 -> 234;
            case 196 -> 221;
            case 197 -> 206;
            case 198 -> 46;
            case 199 -> 138;
            case 200 -> 108;
            case 201 -> 82;
            case 202 -> 195;
            case 203 -> 190;
            case 204 -> 182;
            case 205 -> 124;
            case 206 -> 69;
            case 207 -> 114;
            case 208 -> 63;
            case 209 -> 104;
            case 210 -> 146;
            case 211 -> 226;
            case 212 -> 119;
            case 213 -> 217;
            case 214 -> 142;
            case 215 -> 80;
            case 216 -> 62;
            case 217 -> 152;
            case 218 -> 15;
            case 219 -> 55;
            case 220 -> 148;
            case 221 -> 128;
            case 222 -> 157;
            case 223 -> 87;
            case 224 -> 16;
            case 225 -> 132;
            case 226 -> 145;
            case 227 -> 168;
            case 228 -> 45;
            case 229 -> 205;
            case 230 -> 34;
            case 231 -> 202;
            case 232 -> 111;
            case 233 -> 120;
            case 234 -> 53;
            case 235 -> 194;
            case 236 -> 57;
            case 237 -> 33;
            case 238 -> 24;
            case 239 -> 135;
            case 240 -> 155;
            case 241 -> 198;
            case 242 -> 255;
            case 243 -> 65;
            case 244 -> 103;
            case 245 -> 9;
            case 246 -> 197;
            case 247 -> 216;
            case 248 -> 151;
            case 249 -> 159;
            case 250 -> 8;
            case 251 -> 105;
            case 252 -> 38;
            case 253 -> 13;
            case 254 -> 203;
            default -> 167;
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
