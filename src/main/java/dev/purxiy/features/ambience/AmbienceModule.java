package dev.purxiy.features.ambience;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.List;

public final class AmbienceModule extends FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting s;
   public final dev.purxiy.core.setting.ModeSetting z;
   public final ColorSetting F;
   public final dev.purxiy.core.setting.NumberSetting h;
   public final dev.purxiy.core.setting.NumberSetting E;
   public final dev.purxiy.core.setting.NumberSetting e;
   public final dev.purxiy.core.setting.NumberSetting w;
   public final dev.purxiy.core.setting.NumberSetting v;
   public final dev.purxiy.core.setting.NumberSetting g;
   public final BooleanSetting y;
   public final BooleanSetting t;
   public final BooleanSetting N;
   public final dev.purxiy.core.setting.NumberSetting P;
   private static final String[] a;
   private static final String[] b;

   public AmbienceModule() {
      super("ambience", "Ambience", "Glowing particles drifting through the world around you", "sparkles");
      long var1 = 63492093280242L;
      long var5 = var1 ^ 94212516504028L;
      this.s = this.mode("style", "Style", "What drifts through the air", "Motes", AmbienceISO88591.names());
      this.z = this.mode("palette", "Palette", "The colours of the light", "Accent", dev.purxiy.features.ambience.AmbienceCustom.names())
         .renamed(dev.purxiy.features.ambience.AmbienceCustom.o);
      this.F = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.h = this.number("amount", "Amount", "How many drift around you", 1.0, 0.1, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.E = this.number("size", "Size", null, 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.e = this.number("glow", "Glow", "The soft light around each one", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.w = this.number("speed", "Speed", "How fast they drift; at 0 they hang still", 1.0, 0.0, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.v = this.number("twinkle", "Twinkle", "How much they sparkle and breathe", 0.5, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.g = this.number("range", "Range", "How far around you they appear, in blocks", 24.0, 8.0, 40.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.INTEGER);
      this.y = this.bool("depth_of_field", "Depth of field", "The closest ones melt into soft bokeh", true);
      this.t = this.bool("react", "React to you", "They swirl aside as you move through them", true);
      this.N = this.bool("curious", "Curious", "Stand still and a few drift over to circle around you", false);
      this.P = this.number("daylight", "Daylight", "How many stay out in the open by day", 0.5, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.F.visibleWhen(() -> this.z.is(a(1748867010 + (char)-20972, -1748867010 + -((char)-7333), (int)var5)));
      this.N.visibleWhen(() -> {
         boolean var3x = false;
         return !AmbienceISO88591.byName(this.s.get()).V;
      });
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(MixinSHA256.install(var1, List.of("shaders/core/ambience.fsh", "shaders/core/ambience.vsh", "shaders/include/ambience.glsl")));
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.ambience.AmbienceMirrorCapture.install(this, var1);
      var1.own(AmbienceMirrorCapture::uninstall);
      var1.own(MixinListener_Y1.PARTICLES.subscribe(0, AmbienceMirrorCapture::addPass));
   }
   static {
      String[] var5 = new String[48];
      int var3 = 0;
      String var2 = "\u009dÎKw!ª¸Ø:øµkÅv\u0012\rÊ\u001eg&\u008c\u0003\u0012Q±\u009e7O\u0017OvÀO\u0093\u0080tº\u0006\u0005é.Ô`K\u0006Y\u0086Èð|*\b0\u008e¶÷\u008aw,è\u001e\u009afS\u0006Ç(T34KDø\u00077eIA\u0084vß¦¸mé\u0088\u000f\u009d<9T\u0005tûuf\u008a\u0004_¿7Y%\u0007ùàõ¡U\u0083ø£ÊFsþóø\u009aM¬ÿ\u009a\u0095R\u0015»\u001d¬Ú³Ð9W\"e¬>²\u009d)3\u009bë^\u0095-¼\\\u009e¾\u0010_½ÕEØ\u0092Îuë£\u0080\u0010ÆGË\tâ~t\u009d?áOÁªô¾eV'\u0007ñ\u007f2\u0097~\u009e{\u0007¡/¹BµVþ5Ý«Xn5íê-\u001d\u0088\u0004Ç£e\u009d\u001b\u0081è\fÿ\u008bÖ¸7\u0019«°(Cc4)xÎ\u0093Ã§\u008e\u0006á3\u0081g¬\u00018~H§JQ¹\u0086\u0019\u0012\f\u0085\u000f\u008fØ\u009cÈÙ\u0007É\u0010\u0089}V´ØR&CÕ\u0089!\u0012i\u0007\u0091ÌÐ¤^\u0006í\bÁ\u001cÿ\u0000Îóm,\u0005ã\u000f£øP\f\u0089\u0085ó\u0095P>SL\u0084ÉT\r\u000e\u008e\u0014Ö°Ûo¦oB\u009a\u008a\u008bÚ\u000b\u000e\u0099?\u0010Õ\u0003¼½\u0085^Ç\u0099 ¸~\u001b\u0006\u0094§\f\u008e¼PÖdQÚç\u0091gzÒ½0\u0013\u000e¤M?WÀ°\u0084\u0007«º³j2ß`$«\u0088ø<üaæØk\u0085²ÛvÁ7]«ßñ\u0012\u008dUÉ\u008eó`\u0089<áZF\u0099Ñ¢¨\u0005\u0018n\u0016Í\b\u0004é4\u0010&Iã\"\u00adÑ×Ð\r\nóGä®\u0084\u0091\u0006ý\u0010&8?\u000b\u0007N\u0016`e\u008e²\u0099\u0005\"\u000b\u0089Äà\u0006³\u001dÇF\u008eÖ7é_Fò4\nr\u0002\u0081¾³ù\u0080qøp6h¨øC\u0085lÈ\u0096-ò\u008dÒ\rëg\u008fü\u008dNÉíó\u0014\u0096¾ü»åqý¯!Ù¯\u0003ë<ý\u0005\u0091¯ê\u0097Ù\u0019ÅO5ÄE~Ñ;\u008dîhKô\u008eÔ~wb°\u0003~#j\u0094á\u0019ÁIÿ§ÀÍujäSn\u009a},È\u009e\u000b\u0017\\ë\u009a\u009cØ°D\u001dR\u0084\u008d\u001e\u008eú¼\u008c×\u008eR\t\u0093s\f\u009d\u0092\u009bjyÑÅ¤Å:\u0001c\u000f!*ç\u0097ü83åþÁÖ\u0016\u0017w\u009fu¬ß\u00971÷\u00ad¼È<x¨OÒGÛF`\r:Þy\u0095MÌw,ä\u0002\u0005\u008eH7,È\u0005æ\u00ad\u001f!Y\u0007È\u00891I\u001eEw)¿\u0005÷3\u0000à\u0084¨O\u0086zG»\u001bÎvªé\u0015ó\u0011õ5§\u009f¨æ%\u0084-g¢ñ¾\f¤\u001e>\u0000O«\b\u009câ\u009dò\u009b{\u0088P\u0004\u0083á/%\u0005¿Ý\u0010/¸\u0006ïð@$ó\u0088\u00057ÖÍ²'\u0004\nT:\u0093\u0006¬µiÔ®É)\u0084\u009b\u001d^K-f\b¥ì\u0019Ãl\u0010Î§)X\u0090\u0007\u0089¿\u0019¥\u009b÷í2bÉ\u0096ª\u0005¼\u0013\u0096\u001e(Îû\u0006";
      int var4 = "\u009dÎKw!ª¸Ø:øµkÅv\u0012\rÊ\u001eg&\u008c\u0003\u0012Q±\u009e7O\u0017OvÀO\u0093\u0080tº\u0006\u0005é.Ô`K\u0006Y\u0086Èð|*\b0\u008e¶÷\u008aw,è\u001e\u009afS\u0006Ç(T34KDø\u00077eIA\u0084vß¦¸mé\u0088\u000f\u009d<9T\u0005tûuf\u008a\u0004_¿7Y%\u0007ùàõ¡U\u0083ø£ÊFsþóø\u009aM¬ÿ\u009a\u0095R\u0015»\u001d¬Ú³Ð9W\"e¬>²\u009d)3\u009bë^\u0095-¼\\\u009e¾\u0010_½ÕEØ\u0092Îuë£\u0080\u0010ÆGË\tâ~t\u009d?áOÁªô¾eV'\u0007ñ\u007f2\u0097~\u009e{\u0007¡/¹BµVþ5Ý«Xn5íê-\u001d\u0088\u0004Ç£e\u009d\u001b\u0081è\fÿ\u008bÖ¸7\u0019«°(Cc4)xÎ\u0093Ã§\u008e\u0006á3\u0081g¬\u00018~H§JQ¹\u0086\u0019\u0012\f\u0085\u000f\u008fØ\u009cÈÙ\u0007É\u0010\u0089}V´ØR&CÕ\u0089!\u0012i\u0007\u0091ÌÐ¤^\u0006í\bÁ\u001cÿ\u0000Îóm,\u0005ã\u000f£øP\f\u0089\u0085ó\u0095P>SL\u0084ÉT\r\u000e\u008e\u0014Ö°Ûo¦oB\u009a\u008a\u008bÚ\u000b\u000e\u0099?\u0010Õ\u0003¼½\u0085^Ç\u0099 ¸~\u001b\u0006\u0094§\f\u008e¼PÖdQÚç\u0091gzÒ½0\u0013\u000e¤M?WÀ°\u0084\u0007«º³j2ß`$«\u0088ø<üaæØk\u0085²ÛvÁ7]«ßñ\u0012\u008dUÉ\u008eó`\u0089<áZF\u0099Ñ¢¨\u0005\u0018n\u0016Í\b\u0004é4\u0010&Iã\"\u00adÑ×Ð\r\nóGä®\u0084\u0091\u0006ý\u0010&8?\u000b\u0007N\u0016`e\u008e²\u0099\u0005\"\u000b\u0089Äà\u0006³\u001dÇF\u008eÖ7é_Fò4\nr\u0002\u0081¾³ù\u0080qøp6h¨øC\u0085lÈ\u0096-ò\u008dÒ\rëg\u008fü\u008dNÉíó\u0014\u0096¾ü»åqý¯!Ù¯\u0003ë<ý\u0005\u0091¯ê\u0097Ù\u0019ÅO5ÄE~Ñ;\u008dîhKô\u008eÔ~wb°\u0003~#j\u0094á\u0019ÁIÿ§ÀÍujäSn\u009a},È\u009e\u000b\u0017\\ë\u009a\u009cØ°D\u001dR\u0084\u008d\u001e\u008eú¼\u008c×\u008eR\t\u0093s\f\u009d\u0092\u009bjyÑÅ¤Å:\u0001c\u000f!*ç\u0097ü83åþÁÖ\u0016\u0017w\u009fu¬ß\u00971÷\u00ad¼È<x¨OÒGÛF`\r:Þy\u0095MÌw,ä\u0002\u0005\u008eH7,È\u0005æ\u00ad\u001f!Y\u0007È\u00891I\u001eEw)¿\u0005÷3\u0000à\u0084¨O\u0086zG»\u001bÎvªé\u0015ó\u0011õ5§\u009f¨æ%\u0084-g¢ñ¾\f¤\u001e>\u0000O«\b\u009câ\u009dò\u009b{\u0088P\u0004\u0083á/%\u0005¿Ý\u0010/¸\u0006ïð@$ó\u0088\u00057ÖÍ²'\u0004\nT:\u0093\u0006¬µiÔ®É)\u0084\u009b\u001d^K-f\b¥ì\u0019Ãl\u0010Î§)X\u0090\u0007\u0089¿\u0019¥\u009b÷í2bÉ\u0096ª\u0005¼\u0013\u0096\u001e(Îû\u0006"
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
                     case 0 -> 5;
                     case 1 -> 31;
                     case 2 -> 27;
                     case 3 -> 108;
                     case 4 -> 116;
                     case 5 -> 46;
                     default -> 89;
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
                     b = new String[48];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[48];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = ">ÃS^6B»N\b¥¿\u009eYû\u000e\u0084þ";
                  var4 = ">ÃS^6B»N\b¥¿\u009eYû\u000e\u0084þ".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 23547) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 33;
            case 1 -> 118;
            case 2 -> 214;
            case 3 -> 191;
            case 4 -> 192;
            case 5 -> 88;
            case 6 -> 164;
            case 7 -> 251;
            case 8 -> 89;
            case 9 -> 255;
            case 10 -> 95;
            case 11 -> 162;
            case 12 -> 42;
            case 13 -> 237;
            case 14 -> 127;
            case 15 -> 182;
            case 16 -> 205;
            case 17 -> 247;
            case 18 -> 171;
            case 19 -> 148;
            case 20 -> 109;
            case 21 -> 37;
            case 22 -> 108;
            case 23 -> 61;
            case 24 -> 40;
            case 25 -> 32;
            case 26 -> 144;
            case 27 -> 202;
            case 28 -> 250;
            case 29 -> 48;
            case 30 -> 17;
            case 31 -> 197;
            case 32 -> 187;
            case 33 -> 104;
            case 34 -> 236;
            case 35 -> 163;
            case 36 -> 130;
            case 37 -> 52;
            case 38 -> 154;
            case 39 -> 41;
            case 40 -> 54;
            case 41 -> 112;
            case 42 -> 209;
            case 43 -> 35;
            case 44 -> 97;
            case 45 -> 149;
            case 46 -> 147;
            case 47 -> 113;
            case 48 -> 211;
            case 49 -> 114;
            case 50 -> 170;
            case 51 -> 43;
            case 52 -> 169;
            case 53 -> 178;
            case 54 -> 181;
            case 55 -> 212;
            case 56 -> 232;
            case 57 -> 159;
            case 58 -> 193;
            case 59 -> 63;
            case 60 -> 184;
            case 61 -> 227;
            case 62 -> 8;
            case 63 -> 208;
            case 64 -> 179;
            case 65 -> 49;
            case 66 -> 201;
            case 67 -> 230;
            case 68 -> 233;
            case 69 -> 80;
            case 70 -> 38;
            case 71 -> 68;
            case 72 -> 172;
            case 73 -> 96;
            case 74 -> 143;
            case 75 -> 29;
            case 76 -> 220;
            case 77 -> 117;
            case 78 -> 58;
            case 79 -> 133;
            case 80 -> 100;
            case 81 -> 203;
            case 82 -> 175;
            case 83 -> 222;
            case 84 -> 44;
            case 85 -> 103;
            case 86 -> 70;
            case 87 -> 72;
            case 88 -> 16;
            case 89 -> 219;
            case 90 -> 87;
            case 91 -> 6;
            case 92 -> 174;
            case 93 -> 7;
            case 94 -> 167;
            case 95 -> 102;
            case 96 -> 244;
            case 97 -> 18;
            case 98 -> 168;
            case 99 -> 94;
            case 100 -> 135;
            case 101 -> 242;
            case 102 -> 217;
            case 103 -> 239;
            case 104 -> 173;
            case 105 -> 73;
            case 106 -> 234;
            case 107 -> 123;
            case 108 -> 71;
            case 109 -> 67;
            case 110 -> 153;
            case 111 -> 21;
            case 112 -> 99;
            case 113 -> 176;
            case 114 -> 86;
            case 115 -> 206;
            case 116 -> 188;
            case 117 -> 51;
            case 118 -> 82;
            case 119 -> 141;
            case 120 -> 4;
            case 121 -> 106;
            case 122 -> 132;
            case 123 -> 66;
            case 124 -> 196;
            case 125 -> 226;
            case 126 -> 85;
            case 127 -> 235;
            case 128 -> 224;
            case 129 -> 213;
            case 130 -> 2;
            case 131 -> 151;
            case 132 -> 107;
            case 133 -> 156;
            case 134 -> 229;
            case 135 -> 155;
            case 136 -> 26;
            case 137 -> 231;
            case 138 -> 105;
            case 139 -> 5;
            case 140 -> 76;
            case 141 -> 146;
            case 142 -> 142;
            case 143 -> 124;
            case 144 -> 62;
            case 145 -> 204;
            case 146 -> 126;
            case 147 -> 249;
            case 148 -> 98;
            case 149 -> 93;
            case 150 -> 60;
            case 151 -> 92;
            case 152 -> 238;
            case 153 -> 241;
            case 154 -> 253;
            case 155 -> 56;
            case 156 -> 116;
            case 157 -> 77;
            case 158 -> 83;
            case 159 -> 25;
            case 160 -> 79;
            case 161 -> 218;
            case 162 -> 199;
            case 163 -> 115;
            case 164 -> 165;
            case 165 -> 91;
            case 166 -> 20;
            case 167 -> 121;
            case 168 -> 248;
            case 169 -> 139;
            case 170 -> 243;
            case 171 -> 136;
            case 172 -> 15;
            case 173 -> 128;
            case 174 -> 0;
            case 175 -> 64;
            case 176 -> 223;
            case 177 -> 137;
            case 178 -> 28;
            case 179 -> 152;
            case 180 -> 23;
            case 181 -> 186;
            case 182 -> 190;
            case 183 -> 210;
            case 184 -> 30;
            case 185 -> 145;
            case 186 -> 1;
            case 187 -> 207;
            case 188 -> 11;
            case 189 -> 3;
            case 190 -> 13;
            case 191 -> 160;
            case 192 -> 101;
            case 193 -> 14;
            case 194 -> 46;
            case 195 -> 166;
            case 196 -> 183;
            case 197 -> 228;
            case 198 -> 138;
            case 199 -> 39;
            case 200 -> 22;
            case 201 -> 215;
            case 202 -> 111;
            case 203 -> 225;
            case 204 -> 19;
            case 205 -> 150;
            case 206 -> 180;
            case 207 -> 189;
            case 208 -> 185;
            case 209 -> 69;
            case 210 -> 195;
            case 211 -> 177;
            case 212 -> 10;
            case 213 -> 45;
            case 214 -> 78;
            case 215 -> 57;
            case 216 -> 24;
            case 217 -> 9;
            case 218 -> 119;
            case 219 -> 240;
            case 220 -> 34;
            case 221 -> 245;
            case 222 -> 122;
            case 223 -> 74;
            case 224 -> 125;
            case 225 -> 47;
            case 226 -> 31;
            case 227 -> 55;
            case 228 -> 161;
            case 229 -> 140;
            case 230 -> 129;
            case 231 -> 221;
            case 232 -> 131;
            case 233 -> 198;
            case 234 -> 110;
            case 235 -> 216;
            case 236 -> 75;
            case 237 -> 194;
            case 238 -> 81;
            case 239 -> 90;
            case 240 -> 158;
            case 241 -> 254;
            case 242 -> 59;
            case 243 -> 27;
            case 244 -> 84;
            case 245 -> 157;
            case 246 -> 50;
            case 247 -> 53;
            case 248 -> 65;
            case 249 -> 252;
            case 250 -> 36;
            case 251 -> 134;
            case 252 -> 246;
            case 253 -> 200;
            case 254 -> 120;
            default -> 12;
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
