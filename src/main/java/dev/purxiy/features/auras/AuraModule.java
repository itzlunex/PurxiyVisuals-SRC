package dev.purxiy.features.auras;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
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

public final class AuraModule extends FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting S;
   public final dev.purxiy.core.setting.ModeSetting H;
   public final dev.purxiy.core.setting.ColorSetting z;
   public final dev.purxiy.core.setting.NumberSetting R;
   public final dev.purxiy.core.setting.NumberSetting O;
   public final dev.purxiy.core.setting.NumberSetting A;
   public final BooleanSetting J;
   public final BooleanSetting f;
   private static final String[] a;
   private static final String[] b;

   public AuraModule() {
      super("aura", "Aura", "Soft light that lives around you", "sparkles");
      long var1 = 40357243025778L;
      long var3 = var1 ^ 139717678546077L;
      this.S = this.mode("style", "Style", "How your aura looks", AuraStyle.J.b, AuraStyle.names());
      FeatureModule var5 = this.section("Look");
      this.H = var5.mode("palette", "Palette", "The colours of the aura", "Accent", AurasCustom.names()).renamed(AurasCustom.d);
      this.z = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
      this.R = this.number("size", "Size", "How far the aura reaches around you", 1.0, 0.6, 1.6, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.O = this.number("speed", "Speed", "How lively it moves", 1.0, 0.25, 2.5, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.A = this.number("glow", "Glow", "A soft halo of light around every light", 0.65, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      FeatureModule var6 = this.section("Visibility");
      this.J = var6.bool("first_person", "In first person", "See your aura from your own eyes too", false);
      this.f = this.bool("others", "Other players", "Auras around other players too", false);
      this.z.visibleWhen(() -> this.H.is(a(373549500 + (char)-4768, 373549500 + (char)-24448, (int)var3)));
   }

   public AuraStyle auraStyle() {
      return AuraStyle.of(this.S.get());
   }

   private void E() {
      AurasDrawFailures.gather();
   }

   @Nullable
   @Override
   public dev.purxiy.ui.screen.ScreenListener_T studio() {
      return dev.purxiy.features.auras.AurasLivePreview.of(this);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      class_1297 var3 = null;
      long var2 = 54282518474522L;
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/aura.fsh",
               "shaders/core/aura.vsh",
               "shaders/core/aura_composite.fsh",
               "shaders/core/aura_composite.vsh",
               "shaders/core/aura_marker.fsh",
               "shaders/core/aura_marker.vsh",
               "shaders/include/aura.glsl",
               "shaders/include/aura_marker.glsl"
            )
         )
      );
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      AurasDrawFailures.install(this, var1);
      var1.own(AurasDrawFailures::uninstall);
      var1.own(MixinListener_YN.install(new MixinListener_YN.w() {
         @Override
         public boolean active() {
            return AurasHelper_H.active();
         }

         @Override
         public float fov(float var1) {
            return AurasHelper_H.fov(var1);
         }

         @Override
         public boolean hides(class_1297 var1) {
            return AurasHelper_H.hides(var1);
         }

         @Override
         public void reset() {
            dev.purxiy.features.auras.AurasLivePreview.closeOwned();
         }

         @Override
         public boolean place(class_4184 var1, class_1937 var2, class_1297 var3, float var4, double[] var5, float[] var6) {
            return AurasHelper_H.place(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public void pose(class_11890 var1, class_10055 var2) {
            if (AurasHelper_H.active() && var1 == class_310.method_1551().field_1724) {
               float var3 = AssetListener_U.SMOOTHSTEP.apply(Math.clamp((AurasHelper_H.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
               var2.field_53447 = class_3532.method_16439(var3, var2.field_53447, 0.0F);
               var2.field_53448 = class_3532.method_16439(var3, var2.field_53448, -2.0F);
            }
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("preview-aura", () -> dev.purxiy.features.auras.AurasLivePreview.showing(this)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(AurasLivePreview::tick));
      var1.own(AurasLivePreview::closeOwned);
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> {
         MixinListener_YN.resetAll();
         return new AurasHelper_G(this);
      }));
      this.E();
      var1.own(AurasPipeline::releaseResources);
      var1.own(MixinListener_Y1.VIEW.subscribe(85, (var0, var1x, var2x, _l_var3) -> AurasDrawFailures.beginFrame(var0, var1x, var2x, _l_var3)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(85, () -> AurasDrawFailures.render(class_310.method_1551().method_61966().method_60637(false))));
   }
   static {
      String[] var5 = new String[41];
      int var3 = 0;
      String var2 = "\u0010¯\u0093Æ\u008a\u0000÷ÜE$\u009ceÔ\tdâ\u001fo²\\*W\\\u001a]WVzêS×V\u0098\u008f\u0013\u001e²,qd\u001e5\u0005·Ë¸\u0099g\u000fyxE¼¦Ö\nóúÞh\u0094.(×\u0004é÷(2\u00058²m¶Ý \u0088Ùd»Ex\fè+ÈVÔ\u001fè\u0093öÎå\r\u0004\u0083\b\u008a}\u0005¥ÕâXKj<\u0006¤\u009fæ*íK :=\u0011ÐI\u0019zQ½¤æ\u0018?o8¬\u0085\\Ì¨\u0013T1\u0012vX#\u0005^¡\u0019Ï\u0004BÐÈ\u0085\u0005ã\u009c\nþ¯\u0015\u000f'·\u0093\u009dqà\\ä\u0004\u0097$xÅÑ\u0001ªD-\u0089\u009c\u0013{0sÒÍ\u0088s\u0080\u0013gE\u0090\u008bç11\u0082¹â\u0017uÿ?Ì\u000eKKå{f±\u0093ÝÙxci\u0085+\u0081Ýn\u0087\u0004¯ü¸È\fU\t\u009b\u001d\u0090çÈygø¥æ\u001fÐTLýâ¼\u000få\u00193(Â\u008f\u0019/\u009auFÃ\u008aóÂW\u007fwÅV\u0085\u0014®x\u0006Á3\u0018z!k$\u0094åä#o¶'G\u0099\u009f\u0014\u008f¡\u0004~P -å\u0085\u001eòµ\u008f\u0093á\u0007lGVn\u0099gÃN\u008c\u0006ê\u007f\u009d\u0006çã\bpÙXAnáGÏ\f\u009aÀ¡Y?ð\u0084®\u001aEf\u0098\rlUiCy\u0018\u008a*È÷G\u0099Ë\u0004©8\u0004Ë\u0013\u0099Ê/\u008dSe\u0014ìÐ\u0007\u00ad\u009c|\u001ey\u000e³Pþ\n\u0080ÿÕ¤\u0086 {H|\u001e\u0007R%Vú\u001c{õ\u001c\u000e³\u0097\u0001\u0099#`\u0016ôM\u0095\r8àÙ¥«¡\u0016x\u0099HìW\fã\u0080E\u0006a\u0001A»ÿ\u001e'èJ-t\u009dáÐÏÙÚoÙ\u0099\u0090ðRyº@1¤ÜD\u0093·ÝÐÑöîXaø©Ì\u0019\u0099%º\u0004j°$A\u0004PdÄl\u0005:\u0086\u000eK\u0011\u001c\u0087Ò¦-¿¦¤¦l[\u0086ÏZ¸\u0095®\"À'T¿Í(ç\u0094å\u0093\u0097\u0015ÛÎ-®ÎÖ\u008a¨©\u009a>÷M¿wN~\u00ad§´ß#øT\u0003^Ü\u0017ªî\u009b»\u009aqb\u0096\u0012ît\u0094\u008cVÒ\u008e¶íI\u0082æ\u009bô\u0019\u000bÖ³\b¼\u001fß1\u00adQÞ)\u0088Wée6\bL@W±z#\"&ÏWÐÍ\u0087\u0093HOÇ÷\u0010\u0019ZV\u001d½È´Jä»\u0012&Î'µ;÷å7ÀÅãó}¬T\u0005s¥<Ùi\u0007\u0004Í¸çÁØN";
      int var4 = "\u0010¯\u0093Æ\u008a\u0000÷ÜE$\u009ceÔ\tdâ\u001fo²\\*W\\\u001a]WVzêS×V\u0098\u008f\u0013\u001e²,qd\u001e5\u0005·Ë¸\u0099g\u000fyxE¼¦Ö\nóúÞh\u0094.(×\u0004é÷(2\u00058²m¶Ý \u0088Ùd»Ex\fè+ÈVÔ\u001fè\u0093öÎå\r\u0004\u0083\b\u008a}\u0005¥ÕâXKj<\u0006¤\u009fæ*íK :=\u0011ÐI\u0019zQ½¤æ\u0018?o8¬\u0085\\Ì¨\u0013T1\u0012vX#\u0005^¡\u0019Ï\u0004BÐÈ\u0085\u0005ã\u009c\nþ¯\u0015\u000f'·\u0093\u009dqà\\ä\u0004\u0097$xÅÑ\u0001ªD-\u0089\u009c\u0013{0sÒÍ\u0088s\u0080\u0013gE\u0090\u008bç11\u0082¹â\u0017uÿ?Ì\u000eKKå{f±\u0093ÝÙxci\u0085+\u0081Ýn\u0087\u0004¯ü¸È\fU\t\u009b\u001d\u0090çÈygø¥æ\u001fÐTLýâ¼\u000få\u00193(Â\u008f\u0019/\u009auFÃ\u008aóÂW\u007fwÅV\u0085\u0014®x\u0006Á3\u0018z!k$\u0094åä#o¶'G\u0099\u009f\u0014\u008f¡\u0004~P -å\u0085\u001eòµ\u008f\u0093á\u0007lGVn\u0099gÃN\u008c\u0006ê\u007f\u009d\u0006çã\bpÙXAnáGÏ\f\u009aÀ¡Y?ð\u0084®\u001aEf\u0098\rlUiCy\u0018\u008a*È÷G\u0099Ë\u0004©8\u0004Ë\u0013\u0099Ê/\u008dSe\u0014ìÐ\u0007\u00ad\u009c|\u001ey\u000e³Pþ\n\u0080ÿÕ¤\u0086 {H|\u001e\u0007R%Vú\u001c{õ\u001c\u000e³\u0097\u0001\u0099#`\u0016ôM\u0095\r8àÙ¥«¡\u0016x\u0099HìW\fã\u0080E\u0006a\u0001A»ÿ\u001e'èJ-t\u009dáÐÏÙÚoÙ\u0099\u0090ðRyº@1¤ÜD\u0093·ÝÐÑöîXaø©Ì\u0019\u0099%º\u0004j°$A\u0004PdÄl\u0005:\u0086\u000eK\u0011\u001c\u0087Ò¦-¿¦¤¦l[\u0086ÏZ¸\u0095®\"À'T¿Í(ç\u0094å\u0093\u0097\u0015ÛÎ-®ÎÖ\u008a¨©\u009a>÷M¿wN~\u00ad§´ß#øT\u0003^Ü\u0017ªî\u009b»\u009aqb\u0096\u0012ît\u0094\u008cVÒ\u008e¶íI\u0082æ\u009bô\u0019\u000bÖ³\b¼\u001fß1\u00adQÞ)\u0088Wée6\bL@W±z#\"&ÏWÐÍ\u0087\u0093HOÇ÷\u0010\u0019ZV\u001d½È´Jä»\u0012&Î'µ;÷å7ÀÅãó}¬T\u0005s¥<Ùi\u0007\u0004Í¸çÁØN"
         .length();
      char var1 = '*';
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
                     case 0 -> 10;
                     case 1 -> 3;
                     case 2 -> 107;
                     case 3 -> 22;
                     case 4 -> 46;
                     case 5 -> 91;
                     default -> 44;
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
                     b = new String[41];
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

                  var2 = "ö\u00144b\u001e\u009aêb\u0091@Æ\u009dï\u0017\u009ex/\u0015\u008b\u0093\u001dÇÂR\u008dëÏcû>\u0086BPb\u0019";
                  var4 = "ö\u00144b\u001e\u009aêb\u0091@Æ\u009dï\u0017\u009ex/\u0015\u008b\u0093\u001dÇÂR\u008dëÏcû>\u0086BPb\u0019".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -27915) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 200;
            case 1 -> 123;
            case 2 -> 36;
            case 3 -> 17;
            case 4 -> 46;
            case 5 -> 91;
            case 6 -> 116;
            case 7 -> 142;
            case 8 -> 76;
            case 9 -> 59;
            case 10 -> 72;
            case 11 -> 44;
            case 12 -> 26;
            case 13 -> 209;
            case 14 -> 105;
            case 15 -> 2;
            case 16 -> 16;
            case 17 -> 137;
            case 18 -> 9;
            case 19 -> 58;
            case 20 -> 155;
            case 21 -> 78;
            case 22 -> 188;
            case 23 -> 83;
            case 24 -> 204;
            case 25 -> 175;
            case 26 -> 124;
            case 27 -> 163;
            case 28 -> 238;
            case 29 -> 198;
            case 30 -> 110;
            case 31 -> 187;
            case 32 -> 60;
            case 33 -> 225;
            case 34 -> 93;
            case 35 -> 31;
            case 36 -> 226;
            case 37 -> 178;
            case 38 -> 121;
            case 39 -> 108;
            case 40 -> 96;
            case 41 -> 212;
            case 42 -> 50;
            case 43 -> 54;
            case 44 -> 176;
            case 45 -> 213;
            case 46 -> 241;
            case 47 -> 23;
            case 48 -> 166;
            case 49 -> 201;
            case 50 -> 115;
            case 51 -> 172;
            case 52 -> 214;
            case 53 -> 95;
            case 54 -> 148;
            case 55 -> 217;
            case 56 -> 132;
            case 57 -> 221;
            case 58 -> 236;
            case 59 -> 173;
            case 60 -> 254;
            case 61 -> 160;
            case 62 -> 84;
            case 63 -> 189;
            case 64 -> 218;
            case 65 -> 215;
            case 66 -> 129;
            case 67 -> 127;
            case 68 -> 208;
            case 69 -> 167;
            case 70 -> 48;
            case 71 -> 181;
            case 72 -> 5;
            case 73 -> 140;
            case 74 -> 240;
            case 75 -> 37;
            case 76 -> 248;
            case 77 -> 193;
            case 78 -> 4;
            case 79 -> 135;
            case 80 -> 162;
            case 81 -> 79;
            case 82 -> 234;
            case 83 -> 20;
            case 84 -> 247;
            case 85 -> 61;
            case 86 -> 199;
            case 87 -> 27;
            case 88 -> 94;
            case 89 -> 67;
            case 90 -> 109;
            case 91 -> 34;
            case 92 -> 233;
            case 93 -> 38;
            case 94 -> 246;
            case 95 -> 235;
            case 96 -> 0;
            case 97 -> 138;
            case 98 -> 153;
            case 99 -> 196;
            case 100 -> 205;
            case 101 -> 145;
            case 102 -> 207;
            case 103 -> 90;
            case 104 -> 139;
            case 105 -> 144;
            case 106 -> 156;
            case 107 -> 168;
            case 108 -> 161;
            case 109 -> 62;
            case 110 -> 98;
            case 111 -> 186;
            case 112 -> 8;
            case 113 -> 122;
            case 114 -> 6;
            case 115 -> 53;
            case 116 -> 130;
            case 117 -> 73;
            case 118 -> 242;
            case 119 -> 33;
            case 120 -> 39;
            case 121 -> 51;
            case 122 -> 157;
            case 123 -> 228;
            case 124 -> 10;
            case 125 -> 237;
            case 126 -> 252;
            case 127 -> 1;
            case 128 -> 24;
            case 129 -> 223;
            case 130 -> 65;
            case 131 -> 25;
            case 132 -> 169;
            case 133 -> 174;
            case 134 -> 220;
            case 135 -> 41;
            case 136 -> 164;
            case 137 -> 131;
            case 138 -> 179;
            case 139 -> 249;
            case 140 -> 250;
            case 141 -> 88;
            case 142 -> 222;
            case 143 -> 136;
            case 144 -> 119;
            case 145 -> 243;
            case 146 -> 103;
            case 147 -> 150;
            case 148 -> 107;
            case 149 -> 64;
            case 150 -> 117;
            case 151 -> 13;
            case 152 -> 32;
            case 153 -> 180;
            case 154 -> 111;
            case 155 -> 40;
            case 156 -> 11;
            case 157 -> 224;
            case 158 -> 80;
            case 159 -> 71;
            case 160 -> 149;
            case 161 -> 227;
            case 162 -> 81;
            case 163 -> 125;
            case 164 -> 219;
            case 165 -> 89;
            case 166 -> 141;
            case 167 -> 100;
            case 168 -> 120;
            case 169 -> 7;
            case 170 -> 197;
            case 171 -> 202;
            case 172 -> 206;
            case 173 -> 52;
            case 174 -> 230;
            case 175 -> 56;
            case 176 -> 192;
            case 177 -> 177;
            case 178 -> 28;
            case 179 -> 92;
            case 180 -> 30;
            case 181 -> 112;
            case 182 -> 203;
            case 183 -> 99;
            case 184 -> 19;
            case 185 -> 194;
            case 186 -> 183;
            case 187 -> 97;
            case 188 -> 87;
            case 189 -> 18;
            case 190 -> 170;
            case 191 -> 77;
            case 192 -> 45;
            case 193 -> 165;
            case 194 -> 104;
            case 195 -> 118;
            case 196 -> 154;
            case 197 -> 3;
            case 198 -> 12;
            case 199 -> 86;
            case 200 -> 69;
            case 201 -> 21;
            case 202 -> 211;
            case 203 -> 128;
            case 204 -> 15;
            case 205 -> 68;
            case 206 -> 253;
            case 207 -> 171;
            case 208 -> 182;
            case 209 -> 133;
            case 210 -> 101;
            case 211 -> 229;
            case 212 -> 82;
            case 213 -> 231;
            case 214 -> 49;
            case 215 -> 29;
            case 216 -> 245;
            case 217 -> 70;
            case 218 -> 113;
            case 219 -> 152;
            case 220 -> 42;
            case 221 -> 195;
            case 222 -> 151;
            case 223 -> 255;
            case 224 -> 147;
            case 225 -> 14;
            case 226 -> 158;
            case 227 -> 35;
            case 228 -> 114;
            case 229 -> 216;
            case 230 -> 55;
            case 231 -> 134;
            case 232 -> 43;
            case 233 -> 22;
            case 234 -> 210;
            case 235 -> 232;
            case 236 -> 244;
            case 237 -> 85;
            case 238 -> 190;
            case 239 -> 143;
            case 240 -> 75;
            case 241 -> 239;
            case 242 -> 126;
            case 243 -> 63;
            case 244 -> 57;
            case 245 -> 251;
            case 246 -> 102;
            case 247 -> 159;
            case 248 -> 184;
            case 249 -> 185;
            case 250 -> 74;
            case 251 -> 47;
            case 252 -> 66;
            case 253 -> 146;
            case 254 -> 106;
            default -> 191;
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
