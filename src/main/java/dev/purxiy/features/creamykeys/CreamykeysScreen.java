package dev.purxiy.features.creamykeys;

import dev.purxiy.core.setting.Setting;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.FabricCLICK;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_4185;
import net.minecraft.class_437;

public final class CreamykeysScreen extends class_437 {
   private final CreamyKeysModule W;
   private final List<class_4185> R;
   private String X;
   private static final String[] a;
   private static final String[] b;
   private static final long c;

   public CreamykeysScreen(CreamyKeysModule var1) {
      super(class_2561.method_43470("Creamy Keys"));
      this.R = new ArrayList<>();
      this.X = "";
      this.W = var1;
   }

   protected void method_25426() {
      long var1 = 115484624035608L;
      long var3 = var1 ^ 59125293731297L;
      this.R.clear();
      int var5 = 0;

      for (CreamyKeySounds.Style var9 : CreamyKeySounds.Style.values()) {
         class_4185 var10 = FabricCLICK.builder(class_2561.method_43470(var9.F), var4 -> {
            long var5x = var3 ^ 123997590189540L;
            this.W.C.set(var9.F);
            this.W.preview(var9, (int)c);
            this.X(var5x);
         }).method_46434(this.field_22789 / 2 - 100, 48 + var5++ * 25, 200, 20).method_46431();
         this.method_37063(var10);
         this.R.add(var10);
      }

      String[] var15 = new String[3];
      int var19 = 1543349250 + (char)-24593;
      var15[0] = "Left click";
      var19 = 1543349250 + (char)-24587;
      var15[1] = "Right click";
      var19 = 1543349250 + (char)-24591;
      var15[2] = "Middle click";
      String[] var11 = var15;

      for (int var12 = 0; var12 < 3; var12++) {
         int var13 = var12;
         class_4185 var14 = FabricCLICK.builder(class_2561.method_43470(var11[var12]), var2 -> this.W.previewMouse(var13))
            .method_46434(this.field_22789 / 2 - 154 + var12 * 105, 160, 98, 20)
            .method_46431();
         this.method_37063(var14);
         this.R.add(var14);
      }

      int var16 = 1543349250 + (char)-24589;
      var19 = (int)var1;
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("All settings"), var1x -> ModuleBridge.settings(this.W.id()))
            .method_46434(this.field_22789 / 2 - 100, this.field_22790 - 52, 96, 20)
            .method_46431()
      );
      var16 = 1543349250 + (char)-24594;
      var19 = (int)var1;
      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Done"), var1x -> this.method_25419())
            .method_46434(this.field_22789 / 2 + 4, this.field_22790 - 52, 96, 20)
            .method_46431()
      );
   }
   private void X(long var1) {
      LinkedHashMap var4 = new LinkedHashMap();
      boolean var3 = false;
      Iterator var5 = this.W.settings().iterator();

      while (true) {
         if (var5.hasNext()) {
            Setting var6 = (Setting)var5.next();
            if (var1 > 0L) {
               if (var3) {
                  return;
               }

               var4.put(var6.id(), var6.save().getAsString());
            }

            if (!var3) {
               continue;
            }
         }

         do {
            CreamykeysScreen var10000;
            try {
               var10000 = this;
               if (var1 >= 0L) {
                  ModuleBridge.storeSettings(this.W.id(), var4);
                  this.X = "";
                  return;
               }
            } catch (IOException var7) {
               this.X = a(93321840 + 391, 93321840 - 13012, (int)var1);
               return;
            }

            Setting var8 = (Setting)(Object)var10000;
            if (var1 > 0L) {
               if (var3) {
                  return;
               }

               var4.put(var8.id(), var8.save().getAsString());
            }
         } while (!var3);
      }
   }

   public boolean previewHovered() {
      return this.R.stream().anyMatch(class_339::method_49606);
   }

   public void method_25393() {
      this.W.audition();
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      super.method_25394(var1, var2, var3, var4);
      var1.method_27534(this.field_22793, this.field_22785, this.field_22789 / 2, 22, -1714177);
      class_327 var10001 = this.field_22793;
      String var10002 = this.W.C.get();
      var1.method_25300(var10001, "Press any key to listen. Style: " + var10002, this.field_22789 / 2, 190, -4609332);
      if (!this.X.isEmpty()) {
         var1.method_25300(this.field_22793, this.X, this.field_22789 / 2, this.field_22790 - 72, -28528);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      this.field_22787.method_1507(ModuleBridge.menu());
   }
   static {
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "\u0003½q|\u0011\u0010 \u0003ÛàRa\u000bÄµÂáQÖ¡{9 \u0097\u000böÖµüä\u0004ntç\u0018Ù \u0097üÙÚ,¸\u0092á*«r\u0099ï±c1¢Â´\u0014ÍFa;¥r:emÓb\u0099\né\t\u008a\u0096v\u0095íhs6\u0004ÅO\u000e\u0004";
      int var6 = "\u0003½q|\u0011\u0010 \u0003ÛàRa\u000bÄµÂáQÖ¡{9 \u0097\u000böÖµüä\u0004ntç\u0018Ù \u0097üÙÚ,¸\u0092á*«r\u0099ï±c1¢Â´\u0014ÍFa;¥r:emÓb\u0099\né\t\u008a\u0096v\u0095íhs6\u0004ÅO\u000e\u0004"
         .length();
      char var3 = '\f';
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var23;
            label47: {
               char[] var13 = var10000.toCharArray();
               int var10003 = var13.length;
               int var8 = 0;
               var23 = var13;
               int _vf_len_1 = var10003;
               char[] var32;
               int var10004;
               if (var10003 <= 1) {
                  var32 = var13;
                  var10004 = var8;
               } else {
                  var23 = var13;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var32 = var13;
                  var10004 = var8;
               }

               while (true) {
                  var32[var10004] = (char)(var32[var10004] ^ switch (var8 % 7) {
                     case 0 -> 91;
                     case 1 -> 40;
                     case 2 -> 127;
                     case 3 -> 15;
                     case 4 -> 66;
                     case 5 -> 63;
                     default -> 35;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var32 = var23;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var32 = var23;
                     var10004 = var8;
                  }
               }
            }

            String var39 = new String(var23).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     b = new String[8];
                     long var0 = 53826804189433L;
                     long var29 = 2697642216130283704L ^ var0;
                     byte var20 = -1;
                     c = var29;
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "ê\u0004Éª\u0010\u0006¨Ö\u0011¨ª\u0097\u00141Ol\r\u009f¾\u001e X²\u0088¾¤\u0094°dRâq±";
                  var6 = "ê\u0004Éª\u0010\u0006¨Ö\u0011¨ª\u0097\u00141Ol\r\u009f¾\u001e X²\u0088¾¤\u0094°dRâq±".length();
                  var3 = '\f';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 23789) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 112;
            case 1 -> 216;
            case 2 -> 233;
            case 3 -> 252;
            case 4 -> 85;
            case 5 -> 40;
            case 6 -> 47;
            case 7 -> 176;
            case 8 -> 232;
            case 9 -> 169;
            case 10 -> 184;
            case 11 -> 86;
            case 12 -> 73;
            case 13 -> 78;
            case 14 -> 132;
            case 15 -> 12;
            case 16 -> 140;
            case 17 -> 116;
            case 18 -> 154;
            case 19 -> 159;
            case 20 -> 23;
            case 21 -> 211;
            case 22 -> 195;
            case 23 -> 218;
            case 24 -> 245;
            case 25 -> 56;
            case 26 -> 244;
            case 27 -> 210;
            case 28 -> 41;
            case 29 -> 39;
            case 30 -> 212;
            case 31 -> 71;
            case 32 -> 31;
            case 33 -> 174;
            case 34 -> 226;
            case 35 -> 45;
            case 36 -> 77;
            case 37 -> 153;
            case 38 -> 249;
            case 39 -> 219;
            case 40 -> 179;
            case 41 -> 69;
            case 42 -> 62;
            case 43 -> 243;
            case 44 -> 109;
            case 45 -> 93;
            case 46 -> 33;
            case 47 -> 0;
            case 48 -> 58;
            case 49 -> 248;
            case 50 -> 105;
            case 51 -> 137;
            case 52 -> 2;
            case 53 -> 107;
            case 54 -> 129;
            case 55 -> 208;
            case 56 -> 6;
            case 57 -> 52;
            case 58 -> 28;
            case 59 -> 164;
            case 60 -> 142;
            case 61 -> 54;
            case 62 -> 98;
            case 63 -> 115;
            case 64 -> 228;
            case 65 -> 3;
            case 66 -> 90;
            case 67 -> 222;
            case 68 -> 74;
            case 69 -> 180;
            case 70 -> 42;
            case 71 -> 221;
            case 72 -> 239;
            case 73 -> 123;
            case 74 -> 204;
            case 75 -> 207;
            case 76 -> 183;
            case 77 -> 67;
            case 78 -> 251;
            case 79 -> 13;
            case 80 -> 51;
            case 81 -> 103;
            case 82 -> 167;
            case 83 -> 217;
            case 84 -> 253;
            case 85 -> 80;
            case 86 -> 7;
            case 87 -> 160;
            case 88 -> 30;
            case 89 -> 79;
            case 90 -> 201;
            case 91 -> 173;
            case 92 -> 158;
            case 93 -> 128;
            case 94 -> 133;
            case 95 -> 131;
            case 96 -> 236;
            case 97 -> 138;
            case 98 -> 241;
            case 99 -> 191;
            case 100 -> 200;
            case 101 -> 60;
            case 102 -> 255;
            case 103 -> 156;
            case 104 -> 188;
            case 105 -> 139;
            case 106 -> 88;
            case 107 -> 225;
            case 108 -> 119;
            case 109 -> 141;
            case 110 -> 14;
            case 111 -> 102;
            case 112 -> 186;
            case 113 -> 192;
            case 114 -> 246;
            case 115 -> 172;
            case 116 -> 147;
            case 117 -> 203;
            case 118 -> 144;
            case 119 -> 22;
            case 120 -> 214;
            case 121 -> 53;
            case 122 -> 189;
            case 123 -> 100;
            case 124 -> 64;
            case 125 -> 111;
            case 126 -> 202;
            case 127 -> 162;
            case 128 -> 16;
            case 129 -> 70;
            case 130 -> 196;
            case 131 -> 205;
            case 132 -> 177;
            case 133 -> 197;
            case 134 -> 146;
            case 135 -> 121;
            case 136 -> 165;
            case 137 -> 166;
            case 138 -> 99;
            case 139 -> 8;
            case 140 -> 27;
            case 141 -> 185;
            case 142 -> 9;
            case 143 -> 83;
            case 144 -> 227;
            case 145 -> 170;
            case 146 -> 235;
            case 147 -> 95;
            case 148 -> 209;
            case 149 -> 96;
            case 150 -> 118;
            case 151 -> 59;
            case 152 -> 220;
            case 153 -> 124;
            case 154 -> 43;
            case 155 -> 5;
            case 156 -> 168;
            case 157 -> 242;
            case 158 -> 17;
            case 159 -> 15;
            case 160 -> 136;
            case 161 -> 87;
            case 162 -> 57;
            case 163 -> 151;
            case 164 -> 101;
            case 165 -> 148;
            case 166 -> 234;
            case 167 -> 193;
            case 168 -> 11;
            case 169 -> 130;
            case 170 -> 231;
            case 171 -> 65;
            case 172 -> 104;
            case 173 -> 223;
            case 174 -> 18;
            case 175 -> 106;
            case 176 -> 55;
            case 177 -> 237;
            case 178 -> 143;
            case 179 -> 36;
            case 180 -> 34;
            case 181 -> 122;
            case 182 -> 72;
            case 183 -> 50;
            case 184 -> 250;
            case 185 -> 161;
            case 186 -> 163;
            case 187 -> 81;
            case 188 -> 175;
            case 189 -> 190;
            case 190 -> 125;
            case 191 -> 68;
            case 192 -> 178;
            case 193 -> 63;
            case 194 -> 35;
            case 195 -> 229;
            case 196 -> 75;
            case 197 -> 89;
            case 198 -> 37;
            case 199 -> 25;
            case 200 -> 61;
            case 201 -> 46;
            case 202 -> 4;
            case 203 -> 49;
            case 204 -> 194;
            case 205 -> 82;
            case 206 -> 10;
            case 207 -> 94;
            case 208 -> 181;
            case 209 -> 240;
            case 210 -> 97;
            case 211 -> 134;
            case 212 -> 20;
            case 213 -> 224;
            case 214 -> 113;
            case 215 -> 32;
            case 216 -> 155;
            case 217 -> 110;
            case 218 -> 215;
            case 219 -> 150;
            case 220 -> 149;
            case 221 -> 171;
            case 222 -> 48;
            case 223 -> 120;
            case 224 -> 108;
            case 225 -> 21;
            case 226 -> 38;
            case 227 -> 117;
            case 228 -> 91;
            case 229 -> 26;
            case 230 -> 114;
            case 231 -> 206;
            case 232 -> 66;
            case 233 -> 187;
            case 234 -> 157;
            case 235 -> 182;
            case 236 -> 198;
            case 237 -> 126;
            case 238 -> 76;
            case 239 -> 127;
            case 240 -> 19;
            case 241 -> 84;
            case 242 -> 145;
            case 243 -> 247;
            case 244 -> 152;
            case 245 -> 1;
            case 246 -> 29;
            case 247 -> 92;
            case 248 -> 24;
            case 249 -> 199;
            case 250 -> 238;
            case 251 -> 213;
            case 252 -> 230;
            case 253 -> 135;
            case 254 -> 254;
            default -> 44;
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
