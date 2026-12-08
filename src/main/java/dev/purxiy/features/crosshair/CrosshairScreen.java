package dev.purxiy.features.crosshair;

import dev.purxiy.core.setting.Setting;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricCLICK;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.gfx.GfxPurxiyHUD;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class CrosshairScreen extends class_437 {
   private final CustomCrosshairModule w;
   private String b;
   private static final String[] a;
   private static final String[] c;

   public CrosshairScreen(CustomCrosshairModule var1) {
      super(class_2561.method_43470("Custom Crosshair"));
      this.b = "";
      this.w = var1;
   }

   protected void method_25426() {
      long var1 = 47593359064274L;
      long var3 = var1 ^ 22386459680691L;
      String[] var10000 = new String[3];
      var10000[0] = "Minimal";
      var10000[1] = "Vesper";
      var10000[2] = "Orbit";
      String[] var5 = var10000;

      for (int var6 = 0; var6 < var5.length; var6++) {
         int var7 = var6;
         this.method_37063(FabricCLICK.builder(class_2561.method_43470(var5[var6]), var4 -> {
            this.w.applyPreset(var7);
            boolean var5x = false;
            LinkedHashMap var6x = new LinkedHashMap();
            Iterator var7x = this.w.settings().iterator();

            while (true) {
               if (var7x.hasNext()) {
                  Setting var8x = (Setting)var7x.next();
                  if (var3 >= 1L) {
                     if (var5x) {
                        return;
                     }

                     var6x.put(var8x.id(), var8x.save().getAsString());
                  }

                  if (!var5x) {
                     continue;
                  }
               }

               do {
                  CrosshairScreen var10000x;
                  try {
                     ModuleBridge.storeSettings(this.w.id(), var6x);
                     var10000x = this;
                     if (var3 >= 1L) {
                        this.b = "";
                        return;
                     }
                  } catch (IOException var9x) {
                     this.b = a(1907985990 - (char)-7229, 1907985990 - (char)-21797, (int)var3);
                     return;
                  }

                  Setting var10x = (Setting)(Object)var10000x;
                  if (var3 >= 1L) {
                     if (var5x) {
                        return;
                     }

                     var6x.put(var10x.id(), var10x.save().getAsString());
                  }
               } while (!var5x);
            }
         }).method_46434(this.field_22789 / 2 - 154 + var6 * 105, 48, 98, 20).method_46431());
      }

      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("All settings"), var1x -> ModuleBridge.settings(this.w.id()))
            .method_46434(this.field_22789 / 2 - 100, this.field_22790 - 56, 96, 20)
            .method_46431()
      );
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Done"), var1x -> this.method_25419())
            .method_46434(this.field_22789 / 2 + 4, this.field_22790 - 56, 96, 20)
            .method_46431()
      );
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      super.method_25394(var1, var2, var3, var4);
      var1.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 22, -1714177);
      var1.method_25300(this.field_22793, "Presets are applied once. Every value stays editable.", this.field_22789 / 2, 78, -5661255);
      if (!this.b.isEmpty()) {
         var1.method_25300(this.field_22793, this.b, this.field_22789 / 2, this.field_22790 - 78, -28528);
      }

      if (RenderBridge.drawing()) {
         GfxPurxiyHUD var7 = GfxPurxiyHUD.get();
         dev.purxiy.gfx.GfxAlphaDepth var8 = var7.hudCanvas();
         CrosshairBreathe.draw(
            var8, this.w, this.w.k.get(), var8.width() / 2.0F, var8.height() / 2.0F, var8.height() / 720.0F, var7.time(), 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, true
         );
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      this.field_22787.method_1507(ModuleBridge.menu());
   }
   static {
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "§\u0098³&>\u009f\u0090\u0006ü\u008e½pI|5Ã'\u008a³{a.\u0089vªþÏ\tVc\u0017¶~pXr>`Ì5övw9ëZyí\u0014\u0092Å\u0019\u008e\u0081\u00072\u0098\u0007ªU\r\u008cCO\u008f\u0007w7\u0004¥úÛ \f\u0086Ú\u0018\u0082\u0017op/R¼qÁ\u0015)\u0012¶´ï)\u0080\u0011\bM\u0090j\u0007\u009e\u0007¥{·¦$F";
      int var4 = "§\u0098³&>\u009f\u0090\u0006ü\u008e½pI|5Ã'\u008a³{a.\u0089vªþÏ\tVc\u0017¶~pXr>`Ì5övw9ëZyí\u0014\u0092Å\u0019\u008e\u0081\u00072\u0098\u0007ªU\r\u008cCO\u008f\u0007w7\u0004¥úÛ \f\u0086Ú\u0018\u0082\u0017op/R¼qÁ\u0015)\u0012¶´ï)\u0080\u0011\bM\u0090j\u0007\u009e\u0007¥{·¦$F"
         .length();
      char var1 = 7;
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
                     case 0 -> 84;
                     case 1 -> 9;
                     case 2 -> 71;
                     case 3 -> 57;
                     case 4 -> 110;
                     case 5 -> 89;
                     default -> 54;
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
                     c = new String[8];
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

                  var2 = "LÉ\u001c\u008ew8·ûoöº©\\²ø¦\u0005\u0018W\n§\u009d";
                  var4 = "LÉ\u001c\u008ew8·ûoöº©\\²ø¦\u0005\u0018W\n§\u009d".length();
                  var1 = 16;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 2535) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 37;
            case 1 -> 3;
            case 2 -> 246;
            case 3 -> 219;
            case 4 -> 239;
            case 5 -> 40;
            case 6 -> 157;
            case 7 -> 179;
            case 8 -> 182;
            case 9 -> 187;
            case 10 -> 31;
            case 11 -> 176;
            case 12 -> 111;
            case 13 -> 28;
            case 14 -> 41;
            case 15 -> 66;
            case 16 -> 180;
            case 17 -> 27;
            case 18 -> 183;
            case 19 -> 216;
            case 20 -> 121;
            case 21 -> 76;
            case 22 -> 128;
            case 23 -> 191;
            case 24 -> 52;
            case 25 -> 49;
            case 26 -> 163;
            case 27 -> 1;
            case 28 -> 214;
            case 29 -> 233;
            case 30 -> 143;
            case 31 -> 25;
            case 32 -> 208;
            case 33 -> 116;
            case 34 -> 21;
            case 35 -> 24;
            case 36 -> 132;
            case 37 -> 225;
            case 38 -> 248;
            case 39 -> 231;
            case 40 -> 155;
            case 41 -> 94;
            case 42 -> 16;
            case 43 -> 101;
            case 44 -> 9;
            case 45 -> 122;
            case 46 -> 6;
            case 47 -> 206;
            case 48 -> 87;
            case 49 -> 171;
            case 50 -> 205;
            case 51 -> 97;
            case 52 -> 118;
            case 53 -> 202;
            case 54 -> 227;
            case 55 -> 99;
            case 56 -> 238;
            case 57 -> 12;
            case 58 -> 230;
            case 59 -> 106;
            case 60 -> 102;
            case 61 -> 199;
            case 62 -> 50;
            case 63 -> 11;
            case 64 -> 242;
            case 65 -> 149;
            case 66 -> 104;
            case 67 -> 213;
            case 68 -> 69;
            case 69 -> 153;
            case 70 -> 59;
            case 71 -> 22;
            case 72 -> 82;
            case 73 -> 74;
            case 74 -> 46;
            case 75 -> 98;
            case 76 -> 107;
            case 77 -> 100;
            case 78 -> 112;
            case 79 -> 88;
            case 80 -> 240;
            case 81 -> 79;
            case 82 -> 53;
            case 83 -> 135;
            case 84 -> 192;
            case 85 -> 254;
            case 86 -> 245;
            case 87 -> 247;
            case 88 -> 127;
            case 89 -> 222;
            case 90 -> 47;
            case 91 -> 63;
            case 92 -> 67;
            case 93 -> 131;
            case 94 -> 170;
            case 95 -> 146;
            case 96 -> 173;
            case 97 -> 20;
            case 98 -> 108;
            case 99 -> 78;
            case 100 -> 126;
            case 101 -> 33;
            case 102 -> 54;
            case 103 -> 172;
            case 104 -> 60;
            case 105 -> 198;
            case 106 -> 48;
            case 107 -> 58;
            case 108 -> 229;
            case 109 -> 232;
            case 110 -> 185;
            case 111 -> 42;
            case 112 -> 167;
            case 113 -> 86;
            case 114 -> 210;
            case 115 -> 44;
            case 116 -> 32;
            case 117 -> 168;
            case 118 -> 134;
            case 119 -> 70;
            case 120 -> 123;
            case 121 -> 57;
            case 122 -> 190;
            case 123 -> 253;
            case 124 -> 184;
            case 125 -> 204;
            case 126 -> 255;
            case 127 -> 15;
            case 128 -> 8;
            case 129 -> 36;
            case 130 -> 91;
            case 131 -> 43;
            case 132 -> 14;
            case 133 -> 39;
            case 134 -> 142;
            case 135 -> 164;
            case 136 -> 17;
            case 137 -> 160;
            case 138 -> 169;
            case 139 -> 148;
            case 140 -> 71;
            case 141 -> 217;
            case 142 -> 65;
            case 143 -> 244;
            case 144 -> 35;
            case 145 -> 145;
            case 146 -> 10;
            case 147 -> 64;
            case 148 -> 29;
            case 149 -> 178;
            case 150 -> 228;
            case 151 -> 68;
            case 152 -> 165;
            case 153 -> 220;
            case 154 -> 243;
            case 155 -> 194;
            case 156 -> 114;
            case 157 -> 152;
            case 158 -> 81;
            case 159 -> 96;
            case 160 -> 13;
            case 161 -> 252;
            case 162 -> 189;
            case 163 -> 147;
            case 164 -> 181;
            case 165 -> 109;
            case 166 -> 151;
            case 167 -> 5;
            case 168 -> 84;
            case 169 -> 130;
            case 170 -> 156;
            case 171 -> 26;
            case 172 -> 124;
            case 173 -> 201;
            case 174 -> 139;
            case 175 -> 117;
            case 176 -> 7;
            case 177 -> 93;
            case 178 -> 23;
            case 179 -> 0;
            case 180 -> 80;
            case 181 -> 200;
            case 182 -> 125;
            case 183 -> 72;
            case 184 -> 235;
            case 185 -> 95;
            case 186 -> 223;
            case 187 -> 89;
            case 188 -> 159;
            case 189 -> 251;
            case 190 -> 38;
            case 191 -> 158;
            case 192 -> 175;
            case 193 -> 103;
            case 194 -> 162;
            case 195 -> 140;
            case 196 -> 77;
            case 197 -> 120;
            case 198 -> 188;
            case 199 -> 55;
            case 200 -> 236;
            case 201 -> 207;
            case 202 -> 250;
            case 203 -> 237;
            case 204 -> 90;
            case 205 -> 61;
            case 206 -> 113;
            case 207 -> 211;
            case 208 -> 203;
            case 209 -> 241;
            case 210 -> 2;
            case 211 -> 62;
            case 212 -> 51;
            case 213 -> 186;
            case 214 -> 129;
            case 215 -> 30;
            case 216 -> 4;
            case 217 -> 85;
            case 218 -> 115;
            case 219 -> 19;
            case 220 -> 166;
            case 221 -> 218;
            case 222 -> 234;
            case 223 -> 249;
            case 224 -> 212;
            case 225 -> 83;
            case 226 -> 110;
            case 227 -> 75;
            case 228 -> 221;
            case 229 -> 105;
            case 230 -> 136;
            case 231 -> 161;
            case 232 -> 224;
            case 233 -> 193;
            case 234 -> 119;
            case 235 -> 215;
            case 236 -> 209;
            case 237 -> 196;
            case 238 -> 226;
            case 239 -> 137;
            case 240 -> 154;
            case 241 -> 141;
            case 242 -> 56;
            case 243 -> 92;
            case 244 -> 18;
            case 245 -> 150;
            case 246 -> 133;
            case 247 -> 45;
            case 248 -> 195;
            case 249 -> 197;
            case 250 -> 34;
            case 251 -> 174;
            case 252 -> 144;
            case 253 -> 177;
            case 254 -> 138;
            default -> 73;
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
