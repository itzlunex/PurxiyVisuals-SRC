package dev.purxiy.features.cyberspace;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_N;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;
import net.minecraft.class_12076;

public final class CyberspaceModule extends FeatureModule {
   public final ModeSetting I;
   public final ColorSetting O;
   public final ModeSetting H;
   public final dev.purxiy.core.setting.NumberSetting j;
   public final dev.purxiy.core.setting.NumberSetting S;
   public final BooleanSetting L;
   public final BooleanSetting R;
   public final BooleanSetting X;
   public final dev.purxiy.core.setting.NumberSetting P;
   public final BooleanSetting e;
   public final BooleanSetting b;
   public static int w;
   private static final String[] a;
   private static final String[] c;

   public CyberspaceModule() {
      super("cyberspace", "Cyberspace", "Step into a digital dimension of light, wires and data", "circuit-board");
      long var1 = 29827961554546L;
      long var3 = var1 ^ 51990474138334L;
      this.section("The grid");
      this.I = this.mode("palette", "Palette", "The colours of the light", "Accent", CyberspaceCustom.names()).renamed(CyberspaceCustom.n);
      this.O = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      String[] var110 = new String[2];
      var110[0] = "Midnight";
      var110[1] = "Porcelain";
      this.H = this.mode("theme", "Theme", "A midnight network, or a bright one of porcelain", "Midnight", var110);
      this.j = this.number("reality", "Reality", "How much of the real world shows through", 0.15, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.S = this.number("glow", "Glow", "How brightly the lines shine", 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.section("A living network");
      this.L = this.bool("circuits", "Circuits", "Wiring on every block, with data running through it", true);
      this.R = this.bool("flight", "Flying data", "Packets of light race through the air, bits drift up from the ground", true);
      this.X = this.bool("scan", "Scan wave", "A wave of light sweeps out from you every few seconds", true);
      this.P = this.number("interval", "Scan every", null, 8.0, 3.0, 20.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit("s"));
      this.e = this.bool("sky", "Digital sky", "An endless grid below the horizon, stars of data above", true);
      this.b = this.bool("glitch", "Glitch when hurt", "The simulation stutters for a moment when you take damage", true);
      this.O.visibleWhen(() -> this.I.is(a(615766860 - 6437, 615766860 - 1484, (int)var3)));
      this.P.visibleWhen(this.X::get);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/cyberspace.fsh",
               "shaders/core/cyberspace.vsh",
               "shaders/core/cyberspace_flight.fsh",
               "shaders/core/cyberspace_flight.vsh",
               "shaders/include/cyberspace.glsl",
               "shaders/include/cyberspace_common.glsl",
               "shaders/include/cyberspace_flight.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      CyberspaceMirrorCapture.install(this, var1);
      var1.own(CyberspaceMirrorCapture::uninstall);
      var1.own(CyberspacePipeline::releaseResources);
      var1.own(MixinListener_N.install(new MixinListener_N.s() {
         @Override
         public boolean hidesClouds() {
            return CyberspaceMirrorCapture.hidesClouds();
         }

         @Override
         public void sky(class_12076 var1) {
            CyberspaceMirrorCapture.sky(var1);
         }
      }));
      var1.own(MixinListener_Y1.VIEW.subscribe(50, CyberspaceMirrorCapture::beginFrame));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(55, CyberspaceMirrorCapture::render));
   }
   static {
      String[] var5 = new String[64];
      int var3 = 0;
      String var2 = "lý&\u008cÿõ ×é\u0098¥PG°\u0096H\n=Ì\u001a ¡,ÇXL20\u000bVRüö É\u001af\u0010\u001e÷&MýH/áM\u001e\u0088v(x\nG\\d\u008d»\u0093Ús\u009fæ~=CO\nÛ¨Øg%\u0082:\fò¸N\u0006îK\u0007\u0015´`\u0004\u009f\u0085®·3mÖÿfmÝ¶m]\u0092üÀ\u0001J¢\u0094ýK>Ù¶*1\u0006úíAÿ\u001b{bÒVW\u0003\u008a\u0014\u0006Þ#j\u00033)ñý\u001b>Pù\u009b\u0004Òo#ê\n\u0088¶Ô&70,\u0098\u008e>\b(\u000f#5\nÂ;2\b£wiUl\\9F&-\u0002DÐ`².wp×¸õ_£grÛlÖ\u008c\u001e\u0019NÂE°Ê!³&my\u0092VW\u007fÓÿ\u0005\u0098EíÔî\u0003|Vv\u000b\u0082¦:Í¿¨ìÈ\u0019\u0018\u009e\u0005Ù69_K\u0007üÅ4\u0001Ó¯}\u001bq3Ïö\u0011v\u0000ï¿Å\u001b\u009fBÁÉ\u0094\u0097_\u0088\u0095õ\u009dW\u000fÄ¹z\b è¹J\u007fÄ*~\u0004©dÔ|\u0007\u008e¨^¬\u009e\u001aÔ\nço\fO\u001dawb2ù\bO2\tð¨J\"L\u0007%Ad\u001ch$¨\u001b\u0017_\u0003{\u0088Ç3ÙÙ\u0003×GÛÚú÷ñ3D\u0018l,d9²\u007f¦\"Ü\u00adz%§\fÖ e,@¢)f¤`:Á=FCç\u00811\u000e>0Ù\u0018\u0005Õ\u00adâE\u0006\u0019\u0015}µC{\bÀDÜ>\u0012\u0093uwDÞ\u001c\u007f4EÆ\u008a0âÙo=\u0092¹L\tQ8¯jEPÔÛ\u0083±\u000bKà\u0003\u0090½MÀ\u0099gÍ\u00194(ùÇ:ã£»5\u001f\u000e[\u008f¢\u009b\u008c\u0017Ì\u0081ú\u0019\u0082|'¹\u0080\u0012Ä?ç\rN¤)\"¬\u0010¢Y\rQ\u007f\u001aô(h\u0018¦0àe'-\n2\u0092$¾Pz\u008ei\u0001°·ãRö<¡\u001fÇà\u0086¯_\u0095\u0092é\u0086\u0087\u001b$\u0017÷\u0010Ø\u0087\u0083,'\u009aªB\u001702\u0011Ê/\u0080Í\u0006~V\nôó;\u0006Øõ\u008cE0'9!í\u0002i:R¯I\u0098\u000e\u0017%E\u00168ÓÊ\u0083\u0017íå\u0007Ça\u0012§¨Îz\u001còY3þPPH\u001aÔ\u007f£\u009e\u009cY-\u0018ÊtP\u0094í¢i\u00113\u001d|*]\u0086\u008d\u0004Êó\u008eñ-6v¤\"@é\u008c\u0019Eñ²3Ù8|6\u0018\u0090âa\u0007\u0011;Ã\u0089\t\u008d¶é\u0016_Y#\u0007S¸\u008e#5Ã\u0003\n\fWUH6\u0081\u0012~\u009ez\u0006\"\u009f;÷\u0080^6yfû\u009bõìé\"ncaÖH c±{æíH³\u0099ZâEÙ;èB7\u0093\\é\u0017&\nU ³êX·{\u0095<fÛÒ9D 7ÝÁ\u0010Ü÷ÀúÿÿHß\u0084\u009a\nz¸\u00862¾\u001f¦$5\u0014N*ëdÈµ¯¹½*;CPJ§H0\u0081\u008bÑýÒ¬l ´\u0014\"ÁOÙyÓ\u0087XÑ´\u0002zgnÞLw'#\u009e\u001a7l\u000f@ß\u0010\n\u001c_½=ªÿ·\u0005x\u0092)ËI6¹\u0093öi÷\b,\u0003\u0088'c wÑSÖ\bnW\u0092÷-º\u0019hYõÁ¦[\u0085¸Òã\u008fÈ\u001c{[u\u0087{)\u008f÷\u0089BIù\u0098rËC\u0095\t´°SæÇ:%\u009aM\t\u0003KÕ\u0019#rTôh0ÎÛ@§lì\u0094k\u007f\u000f;µ\u0014ù\u000ek·\u0015&¶\u009a²0\u0096\u0093=\u0016x«â\u0017\u0088·i\u0089\u009cVLù\u0093Fæ\u001bD\u009d±û'\b'\u008aùê~«{¸";
      int var4 = "lý&\u008cÿõ ×é\u0098¥PG°\u0096H\n=Ì\u001a ¡,ÇXL20\u000bVRüö É\u001af\u0010\u001e÷&MýH/áM\u001e\u0088v(x\nG\\d\u008d»\u0093Ús\u009fæ~=CO\nÛ¨Øg%\u0082:\fò¸N\u0006îK\u0007\u0015´`\u0004\u009f\u0085®·3mÖÿfmÝ¶m]\u0092üÀ\u0001J¢\u0094ýK>Ù¶*1\u0006úíAÿ\u001b{bÒVW\u0003\u008a\u0014\u0006Þ#j\u00033)ñý\u001b>Pù\u009b\u0004Òo#ê\n\u0088¶Ô&70,\u0098\u008e>\b(\u000f#5\nÂ;2\b£wiUl\\9F&-\u0002DÐ`².wp×¸õ_£grÛlÖ\u008c\u001e\u0019NÂE°Ê!³&my\u0092VW\u007fÓÿ\u0005\u0098EíÔî\u0003|Vv\u000b\u0082¦:Í¿¨ìÈ\u0019\u0018\u009e\u0005Ù69_K\u0007üÅ4\u0001Ó¯}\u001bq3Ïö\u0011v\u0000ï¿Å\u001b\u009fBÁÉ\u0094\u0097_\u0088\u0095õ\u009dW\u000fÄ¹z\b è¹J\u007fÄ*~\u0004©dÔ|\u0007\u008e¨^¬\u009e\u001aÔ\nço\fO\u001dawb2ù\bO2\tð¨J\"L\u0007%Ad\u001ch$¨\u001b\u0017_\u0003{\u0088Ç3ÙÙ\u0003×GÛÚú÷ñ3D\u0018l,d9²\u007f¦\"Ü\u00adz%§\fÖ e,@¢)f¤`:Á=FCç\u00811\u000e>0Ù\u0018\u0005Õ\u00adâE\u0006\u0019\u0015}µC{\bÀDÜ>\u0012\u0093uwDÞ\u001c\u007f4EÆ\u008a0âÙo=\u0092¹L\tQ8¯jEPÔÛ\u0083±\u000bKà\u0003\u0090½MÀ\u0099gÍ\u00194(ùÇ:ã£»5\u001f\u000e[\u008f¢\u009b\u008c\u0017Ì\u0081ú\u0019\u0082|'¹\u0080\u0012Ä?ç\rN¤)\"¬\u0010¢Y\rQ\u007f\u001aô(h\u0018¦0àe'-\n2\u0092$¾Pz\u008ei\u0001°·ãRö<¡\u001fÇà\u0086¯_\u0095\u0092é\u0086\u0087\u001b$\u0017÷\u0010Ø\u0087\u0083,'\u009aªB\u001702\u0011Ê/\u0080Í\u0006~V\nôó;\u0006Øõ\u008cE0'9!í\u0002i:R¯I\u0098\u000e\u0017%E\u00168ÓÊ\u0083\u0017íå\u0007Ça\u0012§¨Îz\u001còY3þPPH\u001aÔ\u007f£\u009e\u009cY-\u0018ÊtP\u0094í¢i\u00113\u001d|*]\u0086\u008d\u0004Êó\u008eñ-6v¤\"@é\u008c\u0019Eñ²3Ù8|6\u0018\u0090âa\u0007\u0011;Ã\u0089\t\u008d¶é\u0016_Y#\u0007S¸\u008e#5Ã\u0003\n\fWUH6\u0081\u0012~\u009ez\u0006\"\u009f;÷\u0080^6yfû\u009bõìé\"ncaÖH c±{æíH³\u0099ZâEÙ;èB7\u0093\\é\u0017&\nU ³êX·{\u0095<fÛÒ9D 7ÝÁ\u0010Ü÷ÀúÿÿHß\u0084\u009a\nz¸\u00862¾\u001f¦$5\u0014N*ëdÈµ¯¹½*;CPJ§H0\u0081\u008bÑýÒ¬l ´\u0014\"ÁOÙyÓ\u0087XÑ´\u0002zgnÞLw'#\u009e\u001a7l\u000f@ß\u0010\n\u001c_½=ªÿ·\u0005x\u0092)ËI6¹\u0093öi÷\b,\u0003\u0088'c wÑSÖ\bnW\u0092÷-º\u0019hYõÁ¦[\u0085¸Òã\u008fÈ\u001c{[u\u0087{)\u008f÷\u0089BIù\u0098rËC\u0095\t´°SæÇ:%\u009aM\t\u0003KÕ\u0019#rTôh0ÎÛ@§lì\u0094k\u007f\u000f;µ\u0014ù\u000ek·\u0015&¶\u009a²0\u0096\u0093=\u0016x«â\u0017\u0088·i\u0089\u009cVLù\u0093Fæ\u001bD\u009d±û'\b'\u008aùê~«{¸"
         .length();
      char var1 = 28;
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
                     case 0 -> 21;
                     case 1 -> 78;
                     case 2 -> 63;
                     case 3 -> 88;
                     case 4 -> 39;
                     case 5 -> 57;
                     default -> 124;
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
                     c = new String[64];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     c = new String[64];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "a³¯¢ÚN[]è\u0094J\u001fýWrnZ\u000fó/_mtBN~\u0000Ëd}@\u009cqê\u0095ÍÍv\u0084Ä\u0012\u001c@\u0003H\u0018#p\u0082\u009að(_\u0018\tï\u0007)\u008a\\ªT\u0000ç9 gÞ|Ä^\u0096NE\u001c\u001cná";
                  var4 = "a³¯¢ÚN[]è\u0094J\u001fýWrnZ\u000fó/_mtBN~\u0000Ëd}@\u009cqê\u0095ÍÍv\u0084Ä\u0012\u001c@\u0003H\u0018#p\u0082\u009að(_\u0018\tï\u0007)\u008a\\ªT\u0000ç9 gÞ|Ä^\u0096NE\u001c\u001cná"
                     .length();
                  var1 = '5';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 26260) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 17;
            case 1 -> 116;
            case 2 -> 202;
            case 3 -> 125;
            case 4 -> 50;
            case 5 -> 113;
            case 6 -> 77;
            case 7 -> 115;
            case 8 -> 55;
            case 9 -> 206;
            case 10 -> 223;
            case 11 -> 6;
            case 12 -> 154;
            case 13 -> 95;
            case 14 -> 109;
            case 15 -> 155;
            case 16 -> 58;
            case 17 -> 74;
            case 18 -> 49;
            case 19 -> 16;
            case 20 -> 200;
            case 21 -> 78;
            case 22 -> 65;
            case 23 -> 129;
            case 24 -> 142;
            case 25 -> 209;
            case 26 -> 192;
            case 27 -> 254;
            case 28 -> 169;
            case 29 -> 173;
            case 30 -> 98;
            case 31 -> 232;
            case 32 -> 45;
            case 33 -> 38;
            case 34 -> 83;
            case 35 -> 39;
            case 36 -> 119;
            case 37 -> 33;
            case 38 -> 102;
            case 39 -> 230;
            case 40 -> 255;
            case 41 -> 240;
            case 42 -> 175;
            case 43 -> 57;
            case 44 -> 158;
            case 45 -> 63;
            case 46 -> 42;
            case 47 -> 20;
            case 48 -> 51;
            case 49 -> 207;
            case 50 -> 178;
            case 51 -> 53;
            case 52 -> 70;
            case 53 -> 122;
            case 54 -> 236;
            case 55 -> 171;
            case 56 -> 147;
            case 57 -> 139;
            case 58 -> 214;
            case 59 -> 249;
            case 60 -> 231;
            case 61 -> 73;
            case 62 -> 215;
            case 63 -> 134;
            case 64 -> 111;
            case 65 -> 41;
            case 66 -> 120;
            case 67 -> 26;
            case 68 -> 12;
            case 69 -> 36;
            case 70 -> 24;
            case 71 -> 101;
            case 72 -> 105;
            case 73 -> 66;
            case 74 -> 99;
            case 75 -> 218;
            case 76 -> 238;
            case 77 -> 174;
            case 78 -> 79;
            case 79 -> 133;
            case 80 -> 148;
            case 81 -> 191;
            case 82 -> 239;
            case 83 -> 121;
            case 84 -> 187;
            case 85 -> 152;
            case 86 -> 211;
            case 87 -> 225;
            case 88 -> 228;
            case 89 -> 1;
            case 90 -> 107;
            case 91 -> 180;
            case 92 -> 135;
            case 93 -> 153;
            case 94 -> 181;
            case 95 -> 251;
            case 96 -> 156;
            case 97 -> 52;
            case 98 -> 227;
            case 99 -> 106;
            case 100 -> 86;
            case 101 -> 172;
            case 102 -> 3;
            case 103 -> 244;
            case 104 -> 160;
            case 105 -> 205;
            case 106 -> 212;
            case 107 -> 4;
            case 108 -> 188;
            case 109 -> 48;
            case 110 -> 29;
            case 111 -> 13;
            case 112 -> 123;
            case 113 -> 226;
            case 114 -> 34;
            case 115 -> 32;
            case 116 -> 64;
            case 117 -> 167;
            case 118 -> 224;
            case 119 -> 217;
            case 120 -> 103;
            case 121 -> 0;
            case 122 -> 5;
            case 123 -> 164;
            case 124 -> 166;
            case 125 -> 59;
            case 126 -> 18;
            case 127 -> 190;
            case 128 -> 186;
            case 129 -> 140;
            case 130 -> 14;
            case 131 -> 136;
            case 132 -> 184;
            case 133 -> 89;
            case 134 -> 196;
            case 135 -> 168;
            case 136 -> 91;
            case 137 -> 222;
            case 138 -> 146;
            case 139 -> 23;
            case 140 -> 93;
            case 141 -> 143;
            case 142 -> 60;
            case 143 -> 194;
            case 144 -> 253;
            case 145 -> 183;
            case 146 -> 85;
            case 147 -> 8;
            case 148 -> 246;
            case 149 -> 137;
            case 150 -> 80;
            case 151 -> 114;
            case 152 -> 110;
            case 153 -> 220;
            case 154 -> 37;
            case 155 -> 118;
            case 156 -> 40;
            case 157 -> 233;
            case 158 -> 67;
            case 159 -> 245;
            case 160 -> 208;
            case 161 -> 30;
            case 162 -> 100;
            case 163 -> 87;
            case 164 -> 165;
            case 165 -> 177;
            case 166 -> 117;
            case 167 -> 19;
            case 168 -> 2;
            case 169 -> 61;
            case 170 -> 96;
            case 171 -> 234;
            case 172 -> 68;
            case 173 -> 44;
            case 174 -> 71;
            case 175 -> 27;
            case 176 -> 72;
            case 177 -> 182;
            case 178 -> 88;
            case 179 -> 128;
            case 180 -> 84;
            case 181 -> 229;
            case 182 -> 210;
            case 183 -> 141;
            case 184 -> 197;
            case 185 -> 43;
            case 186 -> 151;
            case 187 -> 7;
            case 188 -> 56;
            case 189 -> 127;
            case 190 -> 112;
            case 191 -> 69;
            case 192 -> 221;
            case 193 -> 157;
            case 194 -> 75;
            case 195 -> 124;
            case 196 -> 97;
            case 197 -> 198;
            case 198 -> 243;
            case 199 -> 76;
            case 200 -> 185;
            case 201 -> 163;
            case 202 -> 213;
            case 203 -> 35;
            case 204 -> 10;
            case 205 -> 161;
            case 206 -> 108;
            case 207 -> 247;
            case 208 -> 28;
            case 209 -> 189;
            case 210 -> 237;
            case 211 -> 219;
            case 212 -> 195;
            case 213 -> 179;
            case 214 -> 159;
            case 215 -> 150;
            case 216 -> 62;
            case 217 -> 131;
            case 218 -> 204;
            case 219 -> 176;
            case 220 -> 241;
            case 221 -> 138;
            case 222 -> 92;
            case 223 -> 126;
            case 224 -> 248;
            case 225 -> 170;
            case 226 -> 252;
            case 227 -> 31;
            case 228 -> 54;
            case 229 -> 149;
            case 230 -> 15;
            case 231 -> 11;
            case 232 -> 242;
            case 233 -> 203;
            case 234 -> 162;
            case 235 -> 47;
            case 236 -> 216;
            case 237 -> 9;
            case 238 -> 90;
            case 239 -> 22;
            case 240 -> 25;
            case 241 -> 145;
            case 242 -> 21;
            case 243 -> 46;
            case 244 -> 81;
            case 245 -> 82;
            case 246 -> 193;
            case 247 -> 94;
            case 248 -> 250;
            case 249 -> 104;
            case 250 -> 130;
            case 251 -> 235;
            case 252 -> 132;
            case 253 -> 199;
            case 254 -> 201;
            default -> 144;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }
}
