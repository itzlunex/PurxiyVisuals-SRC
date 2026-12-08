package dev.purxiy.features.shockwave;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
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

public final class ShockwaveModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final ModeSetting I;
   public final ColorSetting U;
   public final dev.purxiy.core.setting.NumberSetting f;
   public final dev.purxiy.core.setting.NumberSetting N;
   public final dev.purxiy.core.setting.NumberSetting j;
   public final BooleanSetting E;
   public final BooleanSetting q;
   public final BooleanSetting L;
   public static int u;
   private static final String[] a;
   private static final String[] b;

   public ShockwaveModule() {
      super("shockwave", "Shockwave", "Land, and a wave runs through the ground", "waves");
      long var1 = 71259430278126L;
      long var3 = var1 ^ 81742312975428L;
      dev.purxiy.loader.fabric.module.FeatureModule var5 = this.section("Look");
      this.I = var5.mode("palette", "Palette", "The colours of the light", "Accent", ShockwaveCustom.names()).renamed(ShockwaveCustom.w);
      this.U = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.f = this.number("strength", "Strength", "How deep the blocks sink", 1.0, 0.4, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.N = this.number("size", "Size", "How far the wave runs", 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.j = this.number("glow", "Glow", "The light that wells up between the blocks", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      dev.purxiy.loader.fabric.module.FeatureModule var6 = this.section("What moves the ground");
      this.E = var6.bool("steps", "Footsteps", "Every step softly presses the ground", true);
      this.q = this.bool("blasts", "Explosions", "Blasts send a wave through the ground", true);
      this.L = this.bool("others", "Other players", "Their landings and steps move the ground too", false);
      this.U.visibleWhen(() -> this.I.is(a(-2088731520 + -((char)-14921), -2088731520 + -((char)-2857), (int)var3)));
   }

   @Override
   protected void onDisable() {
      dev.purxiy.features.shockwave.ShockwaveMirrorCapture.clear();
   }

   @Nullable
   @Override
   public ScreenListener_T studio() {
      return ShockwaveLivePreview.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      class_1297 var3 = null;
      long var2 = 74981823969786L;
      var1.own(MixinSHA256.install(var1, List.of("shaders/core/shockwave.fsh", "shaders/core/shockwave.vsh", "shaders/include/shockwave.glsl")));
      var1.own(RenderBridge.acquire(this.id()));
      dev.purxiy.features.shockwave.ShockwaveMirrorCapture.install(this, var1);
      var1.own(ShockwaveMirrorCapture::uninstall);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return ShockwaveHelper_P.active();
         }

         @Override
         public float fov(float var1) {
            return ShockwaveHelper_P.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return ShockwaveHelper_P.hides(var1);
         }

         @Override
         public void reset() {
            ShockwaveLivePreview.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return ShockwaveHelper_P.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (ShockwaveHelper_P.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(Math.clamp((ShockwaveHelper_P.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-shockwave", () -> ShockwaveLivePreview.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(ShockwaveLivePreview::tick));
      var1.own(ShockwaveLivePreview::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new ShockwaveHelper_M(this);
      }));
      var1.own(ShockwavePipeline::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(40, (var0, var1x, var2x, _l_var3) -> dev.purxiy.features.shockwave.ShockwaveMirrorCapture.beginFrame(var0, var1x, var2x, _l_var3)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(40, () -> dev.purxiy.features.shockwave.ShockwaveMirrorCapture.render(false)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(60, () -> dev.purxiy.features.shockwave.ShockwaveMirrorCapture.render(true)));
      var1.own(MixinListener_Y1.LAND.subscribe(0, ShockwaveMirrorCapture::onLand));
      var1.own(MixinListener_Y1.STEP.subscribe(0, ShockwaveMirrorCapture::onStep));
      var1.own(MixinListener_Y1.BLAST.subscribe(0, ShockwaveMirrorCapture::onBlast));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new ShockwaveHelper_R(this);
   }
   static {
      String[] var5 = new String[36];
      int var3 = 0;
      String var2 = "`.\u0004¢é\u0097à\u0099\u0002\u0011Ô\u0086h\u000b5ñ0;HnêSù·¹½ö\bí\f;\u008f\u00ad\u0012Ç@\u0005Qÿ \u0083\u001f*-ß÷/ÝéQa³P¥0'ï\u009a\u001c\u0003Wê\u008fm\u00ad\u0096\u0086ã\u001fU?\nÙ\bà¸\u008d[Þ\u0099÷óÄ\u009am%²RÔI;\n\u0018ÎæCàsØÏÀ\u0018\u001eºÃ§\u0091\u009d\u009c\u0013çI\u001a\u009dî\u0088q.àlð\u0080\u0005\u0015ÔÞ¯[\u0000±îa\u009e\u000e«0t<*\u008dúÄ\u008e9Ë\u001e\u0083Ôå\n\f\u0096\u009e \u0003IÖ~íïâ\u009e\u000fà\u000bW-sfhu\u0003MB°a$\u0096F³\u0093^#KÕµÙÎ®ß\u000bì\u0003÷0@\u001d¶\rÈ0æwø\u0007a\u0001kç\u0011økA\nú\u009e+YìôÓ\rô¹\u0004Ù\u0019\u0012$\u0007ÿª\u0004ì\u008dm\u008b\u0005Må¯\u0005¦,\u0010&PY)\u0002Ðä1\\}\u0095ÁÇr í¼¦A!±\ne\u008eD×\u009büOË4~\u008eÄfØlfª\u0002lê¼\u0004Ñ\f7\u0086\u0006d9*$ä§\u0004\u0002ßÎK\u0018µÝi\u0088H\u001d!ûi\u009cð\u0094\u0016\u009ckv\u0006¶$½O\u001b>¥\bu\u009c\f\u009dKP\u001b\b\u0006dØ\"gHQ\u0004±Gu\u0090\u0007\u0017\u0098=ªª¥o\u0006\u0018]²\u0095¼h\rLË®wZJ¢àïmD\u0011\u007f\t>\u0095\\%ú\u0091\u009d<?*þø\u008dË\u008cy²â\rð¾Ê\u0001í¬\u0094=ö\u009a\u00017©\u0016'O=þ¼¡Ïz\u0081\u00001:\u0082HñÙ$\u009f]\u0006K;jiÂÚ\u0005\u0083Ìá\u0082\u001e\u0015Êf\u0086ÿ·÷\u008br\u009dë½ Dô\u0086\u0012¡hý\u0012²\u001a/\u009cp\u0003¾·È\u0004ÃÌ\u0094æÌÃÚ®´\u00adv\u009f\u0084:¢\u0001]z(è\u0000_¸ü\u0092òùÓUb6;&iH\\#B{E\re\u0004µ\u0012²\u0002\u0004Ox4\b\u008e\nf\u0001l]ª\u0018©¤g@Þ\u000e\u001dÍ\u0093 K\u0090Võ\u0089Ä\u0094\u0096O:\u0001 ¨\u0012\t)\u008d\u009a&\"ñ\u00860\\\u0006£Å\u0097C\u000b\u0098";
      int var4 = "`.\u0004¢é\u0097à\u0099\u0002\u0011Ô\u0086h\u000b5ñ0;HnêSù·¹½ö\bí\f;\u008f\u00ad\u0012Ç@\u0005Qÿ \u0083\u001f*-ß÷/ÝéQa³P¥0'ï\u009a\u001c\u0003Wê\u008fm\u00ad\u0096\u0086ã\u001fU?\nÙ\bà¸\u008d[Þ\u0099÷óÄ\u009am%²RÔI;\n\u0018ÎæCàsØÏÀ\u0018\u001eºÃ§\u0091\u009d\u009c\u0013çI\u001a\u009dî\u0088q.àlð\u0080\u0005\u0015ÔÞ¯[\u0000±îa\u009e\u000e«0t<*\u008dúÄ\u008e9Ë\u001e\u0083Ôå\n\f\u0096\u009e \u0003IÖ~íïâ\u009e\u000fà\u000bW-sfhu\u0003MB°a$\u0096F³\u0093^#KÕµÙÎ®ß\u000bì\u0003÷0@\u001d¶\rÈ0æwø\u0007a\u0001kç\u0011økA\nú\u009e+YìôÓ\rô¹\u0004Ù\u0019\u0012$\u0007ÿª\u0004ì\u008dm\u008b\u0005Må¯\u0005¦,\u0010&PY)\u0002Ðä1\\}\u0095ÁÇr í¼¦A!±\ne\u008eD×\u009büOË4~\u008eÄfØlfª\u0002lê¼\u0004Ñ\f7\u0086\u0006d9*$ä§\u0004\u0002ßÎK\u0018µÝi\u0088H\u001d!ûi\u009cð\u0094\u0016\u009ckv\u0006¶$½O\u001b>¥\bu\u009c\f\u009dKP\u001b\b\u0006dØ\"gHQ\u0004±Gu\u0090\u0007\u0017\u0098=ªª¥o\u0006\u0018]²\u0095¼h\rLË®wZJ¢àïmD\u0011\u007f\t>\u0095\\%ú\u0091\u009d<?*þø\u008dË\u008cy²â\rð¾Ê\u0001í¬\u0094=ö\u009a\u00017©\u0016'O=þ¼¡Ïz\u0081\u00001:\u0082HñÙ$\u009f]\u0006K;jiÂÚ\u0005\u0083Ìá\u0082\u001e\u0015Êf\u0086ÿ·÷\u008br\u009dë½ Dô\u0086\u0012¡hý\u0012²\u001a/\u009cp\u0003¾·È\u0004ÃÌ\u0094æÌÃÚ®´\u00adv\u009f\u0084:¢\u0001]z(è\u0000_¸ü\u0092òùÓUb6;&iH\\#B{E\re\u0004µ\u0012²\u0002\u0004Ox4\b\u008e\nf\u0001l]ª\u0018©¤g@Þ\u000e\u001dÍ\u0093 K\u0090Võ\u0089Ä\u0094\u0096O:\u0001 ¨\u0012\t)\u008d\u009a&\"ñ\u00860\\\u0006£Å\u0097C\u000b\u0098"
         .length();
      char var1 = '\t';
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
                     case 0 -> 44;
                     case 1 -> 68;
                     case 2 -> 108;
                     case 3 -> 25;
                     case 4 -> 21;
                     case 5 -> 110;
                     default -> 7;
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
                     b = new String[36];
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

                  var2 = "ÓÜÐ+\u001aÊ\u0013Ìò)\u0089:Ã\u009d4_ùµ õÒQ\"Ên\u0013\u0004PÖ\u0003\u0092";
                  var4 = "ÓÜÐ+\u001aÊ\u0013Ìò)\u0089:Ã\u009d4_ùµ õÒQ\"Ên\u0013\u0004PÖ\u0003\u0092".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -13963) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 167;
            case 1 -> 100;
            case 2 -> 197;
            case 3 -> 69;
            case 4 -> 144;
            case 5 -> 59;
            case 6 -> 222;
            case 7 -> 143;
            case 8 -> 53;
            case 9 -> 71;
            case 10 -> 21;
            case 11 -> 206;
            case 12 -> 60;
            case 13 -> 46;
            case 14 -> 61;
            case 15 -> 8;
            case 16 -> 238;
            case 17 -> 119;
            case 18 -> 122;
            case 19 -> 12;
            case 20 -> 139;
            case 21 -> 6;
            case 22 -> 27;
            case 23 -> 153;
            case 24 -> 32;
            case 25 -> 35;
            case 26 -> 217;
            case 27 -> 194;
            case 28 -> 84;
            case 29 -> 161;
            case 30 -> 133;
            case 31 -> 72;
            case 32 -> 34;
            case 33 -> 135;
            case 34 -> 126;
            case 35 -> 220;
            case 36 -> 45;
            case 37 -> 232;
            case 38 -> 105;
            case 39 -> 211;
            case 40 -> 44;
            case 41 -> 208;
            case 42 -> 134;
            case 43 -> 80;
            case 44 -> 175;
            case 45 -> 182;
            case 46 -> 67;
            case 47 -> 14;
            case 48 -> 48;
            case 49 -> 190;
            case 50 -> 0;
            case 51 -> 168;
            case 52 -> 140;
            case 53 -> 180;
            case 54 -> 26;
            case 55 -> 120;
            case 56 -> 88;
            case 57 -> 64;
            case 58 -> 163;
            case 59 -> 233;
            case 60 -> 70;
            case 61 -> 24;
            case 62 -> 22;
            case 63 -> 241;
            case 64 -> 173;
            case 65 -> 150;
            case 66 -> 131;
            case 67 -> 57;
            case 68 -> 187;
            case 69 -> 248;
            case 70 -> 165;
            case 71 -> 54;
            case 72 -> 96;
            case 73 -> 171;
            case 74 -> 63;
            case 75 -> 210;
            case 76 -> 99;
            case 77 -> 68;
            case 78 -> 149;
            case 79 -> 189;
            case 80 -> 146;
            case 81 -> 98;
            case 82 -> 112;
            case 83 -> 138;
            case 84 -> 4;
            case 85 -> 198;
            case 86 -> 216;
            case 87 -> 65;
            case 88 -> 28;
            case 89 -> 121;
            case 90 -> 2;
            case 91 -> 213;
            case 92 -> 30;
            case 93 -> 142;
            case 94 -> 108;
            case 95 -> 207;
            case 96 -> 33;
            case 97 -> 158;
            case 98 -> 231;
            case 99 -> 255;
            case 100 -> 162;
            case 101 -> 51;
            case 102 -> 11;
            case 103 -> 205;
            case 104 -> 82;
            case 105 -> 104;
            case 106 -> 9;
            case 107 -> 79;
            case 108 -> 50;
            case 109 -> 186;
            case 110 -> 103;
            case 111 -> 116;
            case 112 -> 169;
            case 113 -> 196;
            case 114 -> 29;
            case 115 -> 195;
            case 116 -> 204;
            case 117 -> 250;
            case 118 -> 183;
            case 119 -> 102;
            case 120 -> 62;
            case 121 -> 41;
            case 122 -> 78;
            case 123 -> 127;
            case 124 -> 94;
            case 125 -> 129;
            case 126 -> 87;
            case 127 -> 235;
            case 128 -> 43;
            case 129 -> 225;
            case 130 -> 25;
            case 131 -> 145;
            case 132 -> 200;
            case 133 -> 85;
            case 134 -> 152;
            case 135 -> 155;
            case 136 -> 56;
            case 137 -> 214;
            case 138 -> 164;
            case 139 -> 130;
            case 140 -> 154;
            case 141 -> 203;
            case 142 -> 236;
            case 143 -> 124;
            case 144 -> 185;
            case 145 -> 188;
            case 146 -> 83;
            case 147 -> 179;
            case 148 -> 92;
            case 149 -> 170;
            case 150 -> 31;
            case 151 -> 191;
            case 152 -> 107;
            case 153 -> 202;
            case 154 -> 193;
            case 155 -> 253;
            case 156 -> 227;
            case 157 -> 47;
            case 158 -> 115;
            case 159 -> 37;
            case 160 -> 223;
            case 161 -> 111;
            case 162 -> 218;
            case 163 -> 55;
            case 164 -> 228;
            case 165 -> 110;
            case 166 -> 176;
            case 167 -> 209;
            case 168 -> 16;
            case 169 -> 40;
            case 170 -> 7;
            case 171 -> 76;
            case 172 -> 230;
            case 173 -> 251;
            case 174 -> 226;
            case 175 -> 91;
            case 176 -> 5;
            case 177 -> 157;
            case 178 -> 184;
            case 179 -> 42;
            case 180 -> 117;
            case 181 -> 10;
            case 182 -> 123;
            case 183 -> 249;
            case 184 -> 178;
            case 185 -> 74;
            case 186 -> 166;
            case 187 -> 118;
            case 188 -> 137;
            case 189 -> 15;
            case 190 -> 177;
            case 191 -> 136;
            case 192 -> 86;
            case 193 -> 244;
            case 194 -> 156;
            case 195 -> 148;
            case 196 -> 215;
            case 197 -> 172;
            case 198 -> 77;
            case 199 -> 49;
            case 200 -> 18;
            case 201 -> 254;
            case 202 -> 160;
            case 203 -> 201;
            case 204 -> 109;
            case 205 -> 125;
            case 206 -> 97;
            case 207 -> 19;
            case 208 -> 23;
            case 209 -> 93;
            case 210 -> 219;
            case 211 -> 52;
            case 212 -> 239;
            case 213 -> 174;
            case 214 -> 192;
            case 215 -> 237;
            case 216 -> 159;
            case 217 -> 128;
            case 218 -> 132;
            case 219 -> 58;
            case 220 -> 75;
            case 221 -> 90;
            case 222 -> 243;
            case 223 -> 141;
            case 224 -> 234;
            case 225 -> 38;
            case 226 -> 13;
            case 227 -> 81;
            case 228 -> 224;
            case 229 -> 199;
            case 230 -> 73;
            case 231 -> 95;
            case 232 -> 246;
            case 233 -> 113;
            case 234 -> 106;
            case 235 -> 245;
            case 236 -> 114;
            case 237 -> 20;
            case 238 -> 39;
            case 239 -> 229;
            case 240 -> 36;
            case 241 -> 17;
            case 242 -> 1;
            case 243 -> 221;
            case 244 -> 212;
            case 245 -> 252;
            case 246 -> 101;
            case 247 -> 240;
            case 248 -> 89;
            case 249 -> 247;
            case 250 -> 181;
            case 251 -> 242;
            case 252 -> 3;
            case 253 -> 66;
            case 254 -> 151;
            default -> 147;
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
