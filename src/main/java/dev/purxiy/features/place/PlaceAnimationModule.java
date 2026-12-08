package dev.purxiy.features.place;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.bridge.MixinListener_G;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinHelper_YL;
import dev.purxiy.loader.fabric.module.FeatureModule;
import java.util.Locale;
import net.minecraft.class_11658;
import net.minecraft.class_11661;
import net.minecraft.class_1269;
import net.minecraft.class_1750;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_4587;
import net.minecraft.class_7522;

public final class PlaceAnimationModule extends FeatureModule {
   public static final String S;
   public static final String j;
   public static final String r;
   public static final String X;
   public final ModeSetting o;
   public final dev.purxiy.core.setting.NumberSetting l;
   public final dev.purxiy.core.setting.NumberSetting J;
   public final dev.purxiy.core.setting.NumberSetting v;
   public final ModeSetting D;
   public final ColorSetting q;
   public final dev.purxiy.core.setting.BooleanSetting L;
   public final dev.purxiy.core.setting.BooleanSetting A;
   private static final String[] a;
   private static final String[] b;

   public PlaceAnimationModule() {
      super("place_animation", "Place Animation", "Blocks grow into place as you build", "boxes");

            int var1x = 0;
      int var2 = 0;
long var1 = 42854329723680L;
      long var3 = var1 ^ 108821685091863L;
      long var10001 = var1 ^ 74728551602986L;
      int var5 = (int)((var1 ^ 74728551602986L) >>> 32);
      int var6 = (int)((var1 ^ 74728551602986L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      int var8 = -853921050 + -30322;

      FeatureModule var9 = this.section("Animation");
      String[] var95 = new String[4];
      var95[0] = "Pop";
      var95[1] = "Grow";
      var95[2] = "Twist";
      var95[3] = "Drop";
      this.o = var9.mode("style", "Style", "How a block comes into place", "Pop", var95);
      this.l = this.number("duration", "Duration", "How long a block takes to settle", 0.34, 0.12, 1.0, 0.02, var3x -> {
         long var5x = (long)var5 << 32 | (long)var1x << 48 >>> 32 | (long)var2 << 48 >>> 48;
         return String.format(Locale.ROOT, a(-706991580 - -15680, 706991580 + 3957, (int)var5x), var3x);
      });
      this.J = this.number("bounce", "Bounce", "How far it springs past its full size before it settles", 0.5, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      FeatureModule var10 = this.section("Look");
      this.v = var10.number("glow", "Glow", "Soft light on the block as it appears", 0.6, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.D = this.mode("palette", "Palette", "The colours of the glow", "Accent", PlaceCustom.names()).renamed(PlaceCustom.k);
      this.q = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      FeatureModule var11 = this.section("Which blocks");
      this.L = var11.bool("breaking", "Broken blocks", "Blocks you break shrink away", true);
      this.A = this.bool("others", "Other players", "Blocks other players place grow in too", false);
      this.q.visibleWhen(() -> this.D.is(a(-922994940 + -((char)-19279), 922994940 + (char)-30033, (int)var3)));
   }

   public PlaceMotion.Style motionStyle() {
      String var3 = this.o.get();

      return switch (var3) {
         case "Grow" -> PlaceMotion.Style.C;
         case "Twist" -> PlaceMotion.Style.z;
         case "Drop" -> PlaceMotion.Style.y;
         default -> PlaceMotion.Style.I;
      };
   }

   @Override
   protected void onDisable() {
      PlaceDrawn.clear();
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      PlaceDrawn.install(this, var1);
      var1.own(PlaceDrawn::uninstall);
      var1.own(MixinListener_G.install(new MixinListener_G.y() {
         @Override
         public void placeStarted(class_1750 var1) {
            PlaceDrawn.placeStarted(var1);
         }

         @Override
         public void placeEnded(class_1750 var1, class_1269 var2) {
            PlaceDrawn.placeEnded(var1, var2);
         }

         @Override
         public void blockChanged(class_2338 var1, class_2680 var2, class_2680 var3) {
            PlaceDrawn.blockChanged(var1, var2, var3);
         }

         @Override
         public void destroyStarted(class_2338 var1) {
            PlaceDrawn.destroyStarted(var1);
         }

         @Override
         public void destroyEnded(boolean var1) {
            PlaceDrawn.destroyEnded(var1);
         }

         @Override
         public void serverUpdateStarted(class_2338 var1) {
            PlaceDrawn.serverUpdateStarted(var1);
         }

         @Override
         public void serverUpdateEnded(class_2338 var1) {
            PlaceDrawn.serverUpdateEnded(var1);
         }

         @Override
         public void hideIn(class_7522<class_2680> var1, int var2, int var3, int var4) {
            PlaceDrawn.hideIn(var1, var2, var3, var4);
         }

         @Override
         public MixinHelper_YL lightIn(int var1, int var2, int var3) {
            return PlaceDrawn.lightIn(var1, var2, var3);
         }

         @Override
         public void lightIn(class_2804[] var1, int var2, int var3, int var4) {
            PlaceDrawn.lightIn(var1, var2, var3, var4);
         }

         @Override
         public void sectionCopied(int var1, int var2, int var3) {
            PlaceDrawn.sectionCopied(var1, var2, var3);
         }

         @Override
         public void sectionMeshed(int var1, int var2, int var3) {
            PlaceDrawn.sectionMeshed(var1, var2, var3);
         }

         @Override
         public void beginFrame() {
            PlaceDrawn.beginFrame();
         }

         @Override
         public void submit(class_4587 var1, class_11658 var2, class_11661 var3) {
            PlaceDrawn.submit(var1, var2, var3);
         }

         @Override
         public boolean follow(class_2338 var1, double[] var2) {
            return PlaceDrawn.follow(var1, var2);
         }

         @Override
         public boolean follow(class_2338 var1, class_4587 var2, double var3, double var5, double var7) {
            return PlaceDrawn.follow(var1, var2, var3, var5, var7);
         }
      }));
      var1.own(MixinListener_Y1.BLOCK_BOUNDS.subscribe(0, PlaceDrawn::follow));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new PlaceHelper_D(this);
   }
   static {
      long var0 = 89010053819822L;
      String[] var7 = new String[46];
      int var5 = 0;
      String var4 = "\u0091O\u0017\u0082\u0010*ï\u0011\u0000áÚD¾\u0087w#*§¢\u0012y\u009aÐ\u0090i\u0003\u0012o@q.\u0018\u0098Ðà\u001dúo\u001f\b =ß$,G\u0015\u0012\u0003\u00034\f\u0004©\u0081³ý\u0004±P°Ç\u001cÈÊi}´\u0092\u0013¨¾Ñ¸tKo¹\u0097Â\u009dMÀ3f!xêqæ¬\u0007Í;íÉI½\u001c\u0004\u001bÆ\u008f· ¢Ç$Ü\u0010é'júáÝrÊ¥iÀDì¬5\u0017a\u0096\u0003\u001fÛ+\u0090¾2\u0007_\u0004¿ô\u0012T\u0004DømÕ\u0005k³\u009c\u001aÂ\u001cý¿\u009có\u001b;ï±+SA²G·\u0007ÉËÊT\u000f,\u00017å\u0007\u008eõ\u009b&·$Õ\u00802UÊj\u0094á\u008bJ¡¯Îw\u0007@¥\u008b\u0002®\u0095\u008c¶ØÀ\u001fü\u009a\u0092wÃ\u009d¶Ö\u0000\t7/\u008c\u0095µ,Ê÷\u00866Æ$0éÃ\u0098·v \u0004@o·I\u008d<\u0080\u0089`øÀ\u009f)S\u008e\u008d\u0004\rÓ\u008cZàGv\u0092\u0094t£ÓW\u0089\u001eÊÓ§Ñ\bÉ&åø\u0095\u0002\u008dØ\u0006Éí'\u0094÷<\rvGFñ¾î1'¤::\u0002Ä\u0005\u0006\rÆ±\u008a\b\u000b¾\u0099ë\u001a`|\u0094\u0007Q#ZÊ¿ÝÂ\u0003\u0005{Ì\u0006Å¡¥^m4\u0005½)§D\u0091\u0017µ2K\u0085¢Â\u009d\u0007ºVy·d\u001e\u009c\u0080\u0099\t\u0017¶\u0000\u0080\u000b\u0006WgFõ¾=\u0005Ú[®`³\t¢\u0006\u0012\u0088\u0006\u009cN´~\u0005Õ6\u0098ÖA\u0005v%?È¶\u0004ÕU\u0018º\u0006D$±îï\"\u000f\u009eÏ\u008aý\u0018Ö\u0001²\u0099Þ\u0090\u000e\u000fþy\u00045~C\u0005\u0004+{ã¢\bêíPfÉÑû«\u0003\u001cõï\fnt_\u000e¦×y\u0000óÄ\u0011\u0085#\u001eÆàÜ\u0094Þ\u001e\u0013\bÀÌÛP\u009b\u0088\"\u008d0\u0098 ;\u009eÕ=k«0\u0094\u0097\u00ad\rb\u0087Âz%=Þ¾«<Ú`o½Tt~ýÇÚ)\u0082æ\u009a\u00ad¸\u0085cÙ\u008d\rå\u007f^\u0016\u0016\u0010\u009e f\ro\u0006Î`\u0095à²\u0098\u0005,\u0096t¾ß\rY¨\bÄ\u0087É³J£NpAK\u0004#¼â\u0087";
      int var6 = "\u0091O\u0017\u0082\u0010*ï\u0011\u0000áÚD¾\u0087w#*§¢\u0012y\u009aÐ\u0090i\u0003\u0012o@q.\u0018\u0098Ðà\u001dúo\u001f\b =ß$,G\u0015\u0012\u0003\u00034\f\u0004©\u0081³ý\u0004±P°Ç\u001cÈÊi}´\u0092\u0013¨¾Ñ¸tKo¹\u0097Â\u009dMÀ3f!xêqæ¬\u0007Í;íÉI½\u001c\u0004\u001bÆ\u008f· ¢Ç$Ü\u0010é'júáÝrÊ¥iÀDì¬5\u0017a\u0096\u0003\u001fÛ+\u0090¾2\u0007_\u0004¿ô\u0012T\u0004DømÕ\u0005k³\u009c\u001aÂ\u001cý¿\u009có\u001b;ï±+SA²G·\u0007ÉËÊT\u000f,\u00017å\u0007\u008eõ\u009b&·$Õ\u00802UÊj\u0094á\u008bJ¡¯Îw\u0007@¥\u008b\u0002®\u0095\u008c¶ØÀ\u001fü\u009a\u0092wÃ\u009d¶Ö\u0000\t7/\u008c\u0095µ,Ê÷\u00866Æ$0éÃ\u0098·v \u0004@o·I\u008d<\u0080\u0089`øÀ\u009f)S\u008e\u008d\u0004\rÓ\u008cZàGv\u0092\u0094t£ÓW\u0089\u001eÊÓ§Ñ\bÉ&åø\u0095\u0002\u008dØ\u0006Éí'\u0094÷<\rvGFñ¾î1'¤::\u0002Ä\u0005\u0006\rÆ±\u008a\b\u000b¾\u0099ë\u001a`|\u0094\u0007Q#ZÊ¿ÝÂ\u0003\u0005{Ì\u0006Å¡¥^m4\u0005½)§D\u0091\u0017µ2K\u0085¢Â\u009d\u0007ºVy·d\u001e\u009c\u0080\u0099\t\u0017¶\u0000\u0080\u000b\u0006WgFõ¾=\u0005Ú[®`³\t¢\u0006\u0012\u0088\u0006\u009cN´~\u0005Õ6\u0098ÖA\u0005v%?È¶\u0004ÕU\u0018º\u0006D$±îï\"\u000f\u009eÏ\u008aý\u0018Ö\u0001²\u0099Þ\u0090\u000e\u000fþy\u00045~C\u0005\u0004+{ã¢\bêíPfÉÑû«\u0003\u001cõï\fnt_\u000e¦×y\u0000óÄ\u0011\u0085#\u001eÆàÜ\u0094Þ\u001e\u0013\bÀÌÛP\u009b\u0088\"\u008d0\u0098 ;\u009eÕ=k«0\u0094\u0097\u00ad\rb\u0087Âz%=Þ¾«<Ú`o½Tt~ýÇÚ)\u0082æ\u009a\u00ad¸\u0085cÙ\u008d\rå\u007f^\u0016\u0016\u0010\u009e f\ro\u0006Î`\u0095à²\u0098\u0005,\u0096t¾ß\rY¨\bÄ\u0087É³J£NpAK\u0004#¼â\u0087"
         .length();
      char var3 = 5;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var30;
            label47: {
               char[] var17 = var10000.toCharArray();
               int var10003 = var17.length;
               int var8 = 0;
               var30 = var17;
               int _vf_len_1 = var10003;
               char[] var42;
               int var10004;
               if (var10003 <= 1) {
                  var42 = var17;
                  var10004 = var8;
               } else {
                  var30 = var17;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var42 = var17;
                  var10004 = var8;
               }

               while (true) {
                  var42[var10004] = (char)(var42[var10004] ^ switch (var8 % 7) {
                     case 0 -> 49;
                     case 1 -> 125;
                     case 2 -> 96;
                     case 3 -> 41;
                     case 4 -> 109;
                     case 5 -> 28;
                     default -> 7;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var42 = var30;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var42 = var30;
                     var10004 = var8;
                  }
               }
            }

            String var49 = new String(var30).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var49;
                  if ((var10 += var3) >= var6) {
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  if (var5 >= var7.length) {
                     break label52;
                  }
                  var7[var5++] = var49;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "\u0081LM\u008dà§>\fZ\tèô\u0000¡\u0098\u0006\u0082ÊQ2ß\u008f";
                  var6 = "\u0081LM\u008dà§>\fZ\tèô\u0000¡\u0098\u0006\u0082ÊQ2ß\u008f".length();
                  var3 = 15;
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }

                     a = var7;
                     b = new String[46];
                     int var12 = 1151580883;
                     int var10001;
                     var10001 = -1151566324;
                     int var36 = (int)var0;
                     X = "Drop";
                     int var13 = 1151580881;
                     var10001 = 1151592241;
                     int var37 = (int)var0;
                     r = "Twist";
                     int var14 = 1151580926;
                     var10001 = 1151569176;
                     int var38 = (int)var0;
                     S = "Pop";
                     int var15 = 1151580889;
                     var10001 = 1151575025;
                     int var39 = (int)var0;
                     j = "Grow";
                     
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 6004) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 187;
            case 1 -> 151;
            case 2 -> 143;
            case 3 -> 56;
            case 4 -> 45;
            case 5 -> 249;
            case 6 -> 51;
            case 7 -> 69;
            case 8 -> 55;
            case 9 -> 16;
            case 10 -> 27;
            case 11 -> 239;
            case 12 -> 161;
            case 13 -> 34;
            case 14 -> 237;
            case 15 -> 77;
            case 16 -> 241;
            case 17 -> 189;
            case 18 -> 177;
            case 19 -> 134;
            case 20 -> 68;
            case 21 -> 215;
            case 22 -> 244;
            case 23 -> 210;
            case 24 -> 49;
            case 25 -> 88;
            case 26 -> 129;
            case 27 -> 255;
            case 28 -> 138;
            case 29 -> 132;
            case 30 -> 94;
            case 31 -> 53;
            case 32 -> 203;
            case 33 -> 243;
            case 34 -> 108;
            case 35 -> 131;
            case 36 -> 133;
            case 37 -> 60;
            case 38 -> 195;
            case 39 -> 157;
            case 40 -> 70;
            case 41 -> 85;
            case 42 -> 5;
            case 43 -> 172;
            case 44 -> 0;
            case 45 -> 57;
            case 46 -> 156;
            case 47 -> 115;
            case 48 -> 12;
            case 49 -> 92;
            case 50 -> 79;
            case 51 -> 208;
            case 52 -> 75;
            case 53 -> 37;
            case 54 -> 168;
            case 55 -> 186;
            case 56 -> 113;
            case 57 -> 192;
            case 58 -> 22;
            case 59 -> 205;
            case 60 -> 232;
            case 61 -> 214;
            case 62 -> 6;
            case 63 -> 89;
            case 64 -> 180;
            case 65 -> 105;
            case 66 -> 97;
            case 67 -> 121;
            case 68 -> 152;
            case 69 -> 10;
            case 70 -> 185;
            case 71 -> 41;
            case 72 -> 160;
            case 73 -> 87;
            case 74 -> 83;
            case 75 -> 150;
            case 76 -> 96;
            case 77 -> 19;
            case 78 -> 109;
            case 79 -> 248;
            case 80 -> 86;
            case 81 -> 122;
            case 82 -> 238;
            case 83 -> 126;
            case 84 -> 142;
            case 85 -> 211;
            case 86 -> 102;
            case 87 -> 26;
            case 88 -> 169;
            case 89 -> 28;
            case 90 -> 145;
            case 91 -> 116;
            case 92 -> 144;
            case 93 -> 236;
            case 94 -> 93;
            case 95 -> 42;
            case 96 -> 130;
            case 97 -> 166;
            case 98 -> 73;
            case 99 -> 227;
            case 100 -> 147;
            case 101 -> 136;
            case 102 -> 188;
            case 103 -> 183;
            case 104 -> 251;
            case 105 -> 54;
            case 106 -> 153;
            case 107 -> 25;
            case 108 -> 250;
            case 109 -> 101;
            case 110 -> 82;
            case 111 -> 3;
            case 112 -> 29;
            case 113 -> 165;
            case 114 -> 31;
            case 115 -> 35;
            case 116 -> 154;
            case 117 -> 229;
            case 118 -> 198;
            case 119 -> 228;
            case 120 -> 223;
            case 121 -> 59;
            case 122 -> 184;
            case 123 -> 58;
            case 124 -> 33;
            case 125 -> 117;
            case 126 -> 200;
            case 127 -> 91;
            case 128 -> 103;
            case 129 -> 231;
            case 130 -> 235;
            case 131 -> 247;
            case 132 -> 252;
            case 133 -> 24;
            case 134 -> 78;
            case 135 -> 233;
            case 136 -> 174;
            case 137 -> 50;
            case 138 -> 114;
            case 139 -> 123;
            case 140 -> 209;
            case 141 -> 193;
            case 142 -> 216;
            case 143 -> 112;
            case 144 -> 46;
            case 145 -> 224;
            case 146 -> 74;
            case 147 -> 201;
            case 148 -> 139;
            case 149 -> 140;
            case 150 -> 254;
            case 151 -> 98;
            case 152 -> 128;
            case 153 -> 9;
            case 154 -> 146;
            case 155 -> 167;
            case 156 -> 23;
            case 157 -> 104;
            case 158 -> 95;
            case 159 -> 39;
            case 160 -> 2;
            case 161 -> 175;
            case 162 -> 178;
            case 163 -> 30;
            case 164 -> 158;
            case 165 -> 61;
            case 166 -> 38;
            case 167 -> 199;
            case 168 -> 125;
            case 169 -> 194;
            case 170 -> 107;
            case 171 -> 52;
            case 172 -> 71;
            case 173 -> 171;
            case 174 -> 32;
            case 175 -> 253;
            case 176 -> 197;
            case 177 -> 17;
            case 178 -> 218;
            case 179 -> 190;
            case 180 -> 240;
            case 181 -> 182;
            case 182 -> 99;
            case 183 -> 66;
            case 184 -> 120;
            case 185 -> 207;
            case 186 -> 14;
            case 187 -> 181;
            case 188 -> 4;
            case 189 -> 212;
            case 190 -> 62;
            case 191 -> 159;
            case 192 -> 246;
            case 193 -> 176;
            case 194 -> 220;
            case 195 -> 206;
            case 196 -> 13;
            case 197 -> 72;
            case 198 -> 106;
            case 199 -> 242;
            case 200 -> 164;
            case 201 -> 230;
            case 202 -> 21;
            case 203 -> 221;
            case 204 -> 119;
            case 205 -> 226;
            case 206 -> 64;
            case 207 -> 217;
            case 208 -> 18;
            case 209 -> 43;
            case 210 -> 100;
            case 211 -> 173;
            case 212 -> 11;
            case 213 -> 36;
            case 214 -> 163;
            case 215 -> 44;
            case 216 -> 81;
            case 217 -> 135;
            case 218 -> 8;
            case 219 -> 196;
            case 220 -> 245;
            case 221 -> 84;
            case 222 -> 111;
            case 223 -> 137;
            case 224 -> 149;
            case 225 -> 67;
            case 226 -> 48;
            case 227 -> 127;
            case 228 -> 219;
            case 229 -> 222;
            case 230 -> 63;
            case 231 -> 179;
            case 232 -> 40;
            case 233 -> 162;
            case 234 -> 118;
            case 235 -> 141;
            case 236 -> 148;
            case 237 -> 1;
            case 238 -> 65;
            case 239 -> 234;
            case 240 -> 191;
            case 241 -> 202;
            case 242 -> 7;
            case 243 -> 124;
            case 244 -> 47;
            case 245 -> 110;
            case 246 -> 80;
            case 247 -> 213;
            case 248 -> 225;
            case 249 -> 76;
            case 250 -> 204;
            case 251 -> 15;
            case 252 -> 170;
            case 253 -> 90;
            case 254 -> 155;
            default -> 20;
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
