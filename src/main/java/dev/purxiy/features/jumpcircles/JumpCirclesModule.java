package dev.purxiy.features.jumpcircles;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import java.util.List;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import javax.annotation.Nullable;

public final class JumpCirclesModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final ModeSetting G;
   public final ColorSetting u;
   public final dev.purxiy.core.setting.NumberSetting r;
   public final dev.purxiy.core.setting.NumberSetting c;
   public final dev.purxiy.core.setting.NumberSetting U;
   public final BooleanSetting z;
   private static final String[] a;
   private static final String[] b;

   public JumpCirclesModule() {
      super("jump_circles", "Jump Circles", "A ring of light where you jump", "circle-dot");
      long var1 = 30695392675530L;
      long var3 = var1 ^ 68514877090808L;
      this.G = this.mode("palette", "Palette", "The colours of the rings", "Accent", dev.purxiy.features.jumpcircles.JumpcirclesCustom.names())
         .renamed(dev.purxiy.features.jumpcircles.JumpcirclesCustom.f);
      this.u = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.r = this.number("size", "Size", "How far a ring spreads", 1.2, 0.5, 3.0, 0.1, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      this.c = this.number("duration", "Duration", "How long a ring lasts", 1.1, 0.4, 3.0, 0.1, dev.purxiy.core.setting.NumberSetting.a.unit("s"));
      this.U = this.number("glow", "Glow", "A soft halo of light around the ring", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.z = this.bool("others", "Other players", "Rings where other players jump too", false);
      this.u.visibleWhen(() -> this.G.is(a(-1894485780 + -((char)-3595), 1894485780 + (char)-2284, (int)var3)));
   }

   @Override
   protected void onDisable() {
      JumpcirclesPipeline.clear();
   }

   @Nullable
   @Override
   public ScreenListener_T studio() {
      return JumpcirclesPlay.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      class_1297 var3 = null;
      long var2 = 89632825497422L;
      var1.own(MixinSHA256.install(var1, List.of("shaders/core/jump_circles.fsh", "shaders/core/jump_circles.vsh", "shaders/include/jump_circles.glsl")));
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      JumpcirclesPipeline.install(this, var1);
      var1.own(JumpcirclesPipeline::uninstall);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return JumpcirclesHelper_M.active();
         }

         @Override
         public float fov(float var1) {
            return JumpcirclesHelper_M.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return JumpcirclesHelper_M.hides(var1);
         }

         @Override
         public void reset() {
            JumpcirclesPlay.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return JumpcirclesHelper_M.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (JumpcirclesHelper_M.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Math.clamp((JumpcirclesHelper_M.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-jump-circles", () -> JumpcirclesPlay.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(JumpcirclesPlay::tick));
      var1.own(JumpcirclesPlay::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new JumpcirclesHelper_C(this);
      }));
      var1.own(MixinListener_Y1.VIEW.subscribe(100, (var0, var1x, var2x, _l_var3) -> JumpcirclesPipeline.beginFrame(var0, var1x, var2x, _l_var3)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(100, JumpcirclesPipeline::render));
      var1.own(MixinListener_Y1.JUMP.subscribe(0, JumpcirclesPipeline::onJump));
   }
   static {
      String[] var5 = new String[29];
      int var3 = 0;
      String var2 = "D\u0016\u0019\t\bñºõ°ÔÜ÷f*Éí÷¥g\u001b[\tÖÁÅ¸\u0088£Y±ç.Ì\u0003ô\n\u0081îÍ¨3\u0094ð\u0088Ë\u0006zò^\u0007\u001dP¯\u008a²ù\u000432Ó\u008d\u0014yPA\u001dª\u0090\u009e! ¬\u0003\u001ccfZ1\u0019+k\u0019\u0018ï¥3¬î0F<Ü\u0002n~Qu_ðÒÜ=Î\u0012\\á.\u0006ð-,\u00153¼\bI¥ÆS² ;é\u0004¾\u009cáï\u001d§`ýPµ~ô\u000b`±,óx%gn2\u000fyÒªª\u0085J\u007f\u008czñZ\u001d\n%Hø\u0003k\"©ºåwy\u0013t\nD\u009fJÌz\u001c¿Sè¥Ø1{!\u0006Q\u0086\u0007\"°=\u0005\u00828F·y\rîÙfùù8\u008b\u0098îþ¨ÙA!Ít°Ò\u001c.Á\u0001ÌñãÓè\u0007t§X\u0016c\u0087\u000b:<Oý\u009b;\u0019WÙ\u0018\u009e¬\u0015}\u001bì\u009cJ6>ôÄ\u0001Á=\u009b\r\u0087¢bLü^\t\f.sú\u0098âày¶\u0088ó&Î\füç\u0084\nR\u0092ÿÜX¾<g\u0007-Çæ\u008dkâ\n\u0006Ûóä¼©Ã\u001eVø¤\u000fä,ç¶>\u0001\\Oã=Tbr]\u0090RF\u0081ø\u000eaAs\u0081ó\u001b\"è#\u001e\u001a1\u0006´[ê\t¬\u001fÝK\u0086v²z8éàr´\u001fqÝ·\u0012kiøzv4\u0007=î\u009aÁó?ú$Üjô[Çs\u008a+\u0094\u0019íÀ¾¢¢\u0012l\u0099\u0083\"Í\boVù\u0004nû\u0086³:nÞnq9\u0016ïâ¾£\nßaAñY\\D7S²\u0012wp×½¯^\u0007\u0088/v\u0090yAH\u0006MèÖ*\u0099\u0016";
      int var4 = "D\u0016\u0019\t\bñºõ°ÔÜ÷f*Éí÷¥g\u001b[\tÖÁÅ¸\u0088£Y±ç.Ì\u0003ô\n\u0081îÍ¨3\u0094ð\u0088Ë\u0006zò^\u0007\u001dP¯\u008a²ù\u000432Ó\u008d\u0014yPA\u001dª\u0090\u009e! ¬\u0003\u001ccfZ1\u0019+k\u0019\u0018ï¥3¬î0F<Ü\u0002n~Qu_ðÒÜ=Î\u0012\\á.\u0006ð-,\u00153¼\bI¥ÆS² ;é\u0004¾\u009cáï\u001d§`ýPµ~ô\u000b`±,óx%gn2\u000fyÒªª\u0085J\u007f\u008czñZ\u001d\n%Hø\u0003k\"©ºåwy\u0013t\nD\u009fJÌz\u001c¿Sè¥Ø1{!\u0006Q\u0086\u0007\"°=\u0005\u00828F·y\rîÙfùù8\u008b\u0098îþ¨ÙA!Ít°Ò\u001c.Á\u0001ÌñãÓè\u0007t§X\u0016c\u0087\u000b:<Oý\u009b;\u0019WÙ\u0018\u009e¬\u0015}\u001bì\u009cJ6>ôÄ\u0001Á=\u009b\r\u0087¢bLü^\t\f.sú\u0098âày¶\u0088ó&Î\füç\u0084\nR\u0092ÿÜX¾<g\u0007-Çæ\u008dkâ\n\u0006Ûóä¼©Ã\u001eVø¤\u000fä,ç¶>\u0001\\Oã=Tbr]\u0090RF\u0081ø\u000eaAs\u0081ó\u001b\"è#\u001e\u001a1\u0006´[ê\t¬\u001fÝK\u0086v²z8éàr´\u001fqÝ·\u0012kiøzv4\u0007=î\u009aÁó?ú$Üjô[Çs\u008a+\u0094\u0019íÀ¾¢¢\u0012l\u0099\u0083\"Í\boVù\u0004nû\u0086³:nÞnq9\u0016ïâ¾£\nßaAñY\\D7S²\u0012wp×½¯^\u0007\u0088/v\u0090yAH\u0006MèÖ*\u0099\u0016"
         .length();
      char var1 = 4;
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
                     case 0 -> 122;
                     case 1 -> 10;
                     case 2 -> 58;
                     case 3 -> 28;
                     case 4 -> 101;
                     case 5 -> 109;
                     default -> 84;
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
                     b = new String[29];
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

                  var2 = "m\u0001¿\\\nf\u0092Ä(ê\u0081iJJ ";
                  var4 = "m\u0001¿\\\nf\u0092Ä(ê\u0081iJJ ".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 21454) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 148;
            case 1 -> 123;
            case 2 -> 144;
            case 3 -> 119;
            case 4 -> 142;
            case 5 -> 198;
            case 6 -> 175;
            case 7 -> 82;
            case 8 -> 191;
            case 9 -> 228;
            case 10 -> 103;
            case 11 -> 38;
            case 12 -> 166;
            case 13 -> 41;
            case 14 -> 106;
            case 15 -> 246;
            case 16 -> 5;
            case 17 -> 67;
            case 18 -> 52;
            case 19 -> 202;
            case 20 -> 105;
            case 21 -> 59;
            case 22 -> 8;
            case 23 -> 83;
            case 24 -> 251;
            case 25 -> 63;
            case 26 -> 55;
            case 27 -> 255;
            case 28 -> 40;
            case 29 -> 185;
            case 30 -> 139;
            case 31 -> 11;
            case 32 -> 170;
            case 33 -> 115;
            case 34 -> 90;
            case 35 -> 79;
            case 36 -> 181;
            case 37 -> 68;
            case 38 -> 250;
            case 39 -> 61;
            case 40 -> 89;
            case 41 -> 12;
            case 42 -> 76;
            case 43 -> 178;
            case 44 -> 219;
            case 45 -> 245;
            case 46 -> 211;
            case 47 -> 120;
            case 48 -> 227;
            case 49 -> 231;
            case 50 -> 117;
            case 51 -> 2;
            case 52 -> 192;
            case 53 -> 29;
            case 54 -> 121;
            case 55 -> 186;
            case 56 -> 195;
            case 57 -> 27;
            case 58 -> 254;
            case 59 -> 190;
            case 60 -> 26;
            case 61 -> 99;
            case 62 -> 133;
            case 63 -> 212;
            case 64 -> 222;
            case 65 -> 71;
            case 66 -> 87;
            case 67 -> 129;
            case 68 -> 16;
            case 69 -> 187;
            case 70 -> 23;
            case 71 -> 109;
            case 72 -> 14;
            case 73 -> 34;
            case 74 -> 75;
            case 75 -> 31;
            case 76 -> 132;
            case 77 -> 88;
            case 78 -> 130;
            case 79 -> 230;
            case 80 -> 32;
            case 81 -> 24;
            case 82 -> 85;
            case 83 -> 127;
            case 84 -> 216;
            case 85 -> 33;
            case 86 -> 113;
            case 87 -> 207;
            case 88 -> 171;
            case 89 -> 25;
            case 90 -> 145;
            case 91 -> 221;
            case 92 -> 182;
            case 93 -> 180;
            case 94 -> 122;
            case 95 -> 74;
            case 96 -> 214;
            case 97 -> 149;
            case 98 -> 244;
            case 99 -> 66;
            case 100 -> 159;
            case 101 -> 10;
            case 102 -> 138;
            case 103 -> 232;
            case 104 -> 224;
            case 105 -> 72;
            case 106 -> 49;
            case 107 -> 47;
            case 108 -> 98;
            case 109 -> 239;
            case 110 -> 169;
            case 111 -> 95;
            case 112 -> 160;
            case 113 -> 50;
            case 114 -> 241;
            case 115 -> 151;
            case 116 -> 114;
            case 117 -> 237;
            case 118 -> 236;
            case 119 -> 240;
            case 120 -> 199;
            case 121 -> 15;
            case 122 -> 39;
            case 123 -> 140;
            case 124 -> 152;
            case 125 -> 229;
            case 126 -> 125;
            case 127 -> 56;
            case 128 -> 131;
            case 129 -> 0;
            case 130 -> 20;
            case 131 -> 153;
            case 132 -> 136;
            case 133 -> 86;
            case 134 -> 223;
            case 135 -> 108;
            case 136 -> 46;
            case 137 -> 156;
            case 138 -> 54;
            case 139 -> 252;
            case 140 -> 197;
            case 141 -> 19;
            case 142 -> 94;
            case 143 -> 97;
            case 144 -> 184;
            case 145 -> 58;
            case 146 -> 213;
            case 147 -> 51;
            case 148 -> 69;
            case 149 -> 22;
            case 150 -> 220;
            case 151 -> 84;
            case 152 -> 163;
            case 153 -> 253;
            case 154 -> 101;
            case 155 -> 206;
            case 156 -> 36;
            case 157 -> 249;
            case 158 -> 9;
            case 159 -> 107;
            case 160 -> 218;
            case 161 -> 111;
            case 162 -> 110;
            case 163 -> 247;
            case 164 -> 57;
            case 165 -> 179;
            case 166 -> 154;
            case 167 -> 147;
            case 168 -> 96;
            case 169 -> 102;
            case 170 -> 150;
            case 171 -> 201;
            case 172 -> 165;
            case 173 -> 116;
            case 174 -> 235;
            case 175 -> 91;
            case 176 -> 158;
            case 177 -> 118;
            case 178 -> 146;
            case 179 -> 48;
            case 180 -> 6;
            case 181 -> 234;
            case 182 -> 28;
            case 183 -> 42;
            case 184 -> 176;
            case 185 -> 3;
            case 186 -> 37;
            case 187 -> 162;
            case 188 -> 177;
            case 189 -> 143;
            case 190 -> 208;
            case 191 -> 81;
            case 192 -> 7;
            case 193 -> 124;
            case 194 -> 194;
            case 195 -> 45;
            case 196 -> 174;
            case 197 -> 172;
            case 198 -> 238;
            case 199 -> 210;
            case 200 -> 135;
            case 201 -> 200;
            case 202 -> 167;
            case 203 -> 161;
            case 204 -> 141;
            case 205 -> 137;
            case 206 -> 164;
            case 207 -> 243;
            case 208 -> 77;
            case 209 -> 44;
            case 210 -> 64;
            case 211 -> 21;
            case 212 -> 193;
            case 213 -> 215;
            case 214 -> 168;
            case 215 -> 225;
            case 216 -> 217;
            case 217 -> 248;
            case 218 -> 126;
            case 219 -> 73;
            case 220 -> 65;
            case 221 -> 196;
            case 222 -> 128;
            case 223 -> 203;
            case 224 -> 205;
            case 225 -> 92;
            case 226 -> 60;
            case 227 -> 35;
            case 228 -> 157;
            case 229 -> 204;
            case 230 -> 112;
            case 231 -> 30;
            case 232 -> 18;
            case 233 -> 1;
            case 234 -> 233;
            case 235 -> 173;
            case 236 -> 43;
            case 237 -> 189;
            case 238 -> 4;
            case 239 -> 53;
            case 240 -> 134;
            case 241 -> 100;
            case 242 -> 155;
            case 243 -> 242;
            case 244 -> 183;
            case 245 -> 78;
            case 246 -> 209;
            case 247 -> 13;
            case 248 -> 17;
            case 249 -> 70;
            case 250 -> 226;
            case 251 -> 80;
            case 252 -> 93;
            case 253 -> 188;
            case 254 -> 104;
            default -> 62;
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
