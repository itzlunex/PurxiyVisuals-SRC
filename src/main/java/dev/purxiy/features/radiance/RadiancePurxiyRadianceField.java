package dev.purxiy.features.radiance;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;

final class RadiancePurxiyRadianceField {
   private GpuTexture k;
   private GpuTexture i;
   private GpuTexture U;
   private GpuTexture p;
   GpuTextureView W;
   GpuTextureView X;
   GpuTextureView b;
   GpuTextureView z;
   private int t;
   private int V;
   private static final String[] a;
   private static final String[] c;

   void ensure(int var1, int var2) {
      int var1x = 0;
      int var2x = 0;
      int var0 = 0;
      long var3 = 135467375524961L;
      int var5 = (int)((var3 ^ 117778054871136L) >>> 48);
      long var6 = (var3 ^ 117778054871136L) << 16 >>> 16;
      long var10001 = var3 ^ 42123932595588L;
      int var10 = (int)((var3 ^ 42123932595588L) >>> 32);
      int var11 = (int)((var3 ^ 42123932595588L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      if (this.k == null || this.t != var1 || this.V != var2) {
         this.close();
         GpuDevice var15 = RenderSystem.getDevice();
         byte var16 = 13;
         int var17 = (var1 + 1) / 2;
         int var18 = (var2 + 1) / 2;
         this.k = var15.createTexture(() -> {
            long var3x = (long)var10 << 32 | (long)var1x << 48 >>> 32 | (long)var2x << 48 >>> 48;
            return a(-1254208830 + -((char)-16212), -1254208830 + -26543, (int)var3x);
         }, var16, TextureFormat.RED8, var1, var2, 1, 1);
         this.i = var15.createTexture(() -> {
            int var10001x = 656922840 - (char)-26099;
            return "Purxiy radiance coarse field A";
         }, var16, TextureFormat.RGBA8, var17, var18, 1, 1);
         this.U = var15.createTexture(() -> {
            long var3x = (long)var0 << 48 | var6 << 16 >>> 16;
            return a(1546363860 - (char)-25628, -1546363860 - -10254, (int)var3x);
         }, var16, TextureFormat.RGBA8, var17, var18, 1, 1);
         this.p = var15.createTexture(() -> {
            int var10001x = 14417700 - 4773;
            return "Purxiy radiance field";
         }, var16, TextureFormat.RGBA8, var1, var2, 1, 1);
         this.W = var15.createTextureView(this.k);
         this.X = var15.createTextureView(this.i);
         this.b = var15.createTextureView(this.U);
         this.z = var15.createTextureView(this.p);
         this.t = var1;
         this.V = var2;
      }
   }

   boolean fits(int var1, int var2) {
      return this.k != null && this.t == var1 && this.V == var2;
   }

   void close() {
      if (this.k != null) {
         this.W.close();
         this.X.close();
         this.b.close();
         this.z.close();
         this.k.close();
         this.i.close();
         this.U.close();
         this.p.close();
         this.k = null;
      }
   }
   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "30\u0093(\u0003£Õò\u0096Û{Öí%ÙâL\u009aÃ\u000b\u0097\u009a¦!\u0014Ï\u0002\u0085#s\u00157\u0098\u0013=\u0013\u0001×¦ÖQs\u0087ì\u000fù§M4B\u00064";
      int var4 = "30\u0093(\u0003£Õò\u0096Û{Öí%ÙâL\u009aÃ\u000b\u0097\u009a¦!\u0014Ï\u0002\u0085#s\u00157\u0098\u0013=\u0013\u0001×¦ÖQs\u0087ì\u000fù§M4B\u00064"
         .length();
      char var1 = 30;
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
                     case 0 -> 38;
                     case 1 -> 79;
                     case 2 -> 25;
                     case 3 -> 100;
                     case 4 -> 7;
                     case 5 -> 36;
                     default -> 49;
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
                     c = new String[4];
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

                  var2 = "úºªy$\u00891·\nsèÃ\u009f\u0087\u0097¶\u008b\u001eæM\u001e®\u0089 \u001fuE\u001b.O@@¥\u008aK5/Ñ#p<á|hýÍT9öD\u001e";
                  var4 = "úºªy$\u00891·\nsèÃ\u009f\u0087\u0097¶\u008b\u001eæM\u001e®\u0089 \u001fuE\u001b.O@@¥\u008aK5/Ñ#p<á|hýÍT9öD\u001e".length();
                  var1 = 20;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -31759) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 175;
            case 1 -> 4;
            case 2 -> 21;
            case 3 -> 198;
            case 4 -> 75;
            case 5 -> 108;
            case 6 -> 58;
            case 7 -> 183;
            case 8 -> 153;
            case 9 -> 135;
            case 10 -> 241;
            case 11 -> 159;
            case 12 -> 252;
            case 13 -> 85;
            case 14 -> 52;
            case 15 -> 46;
            case 16 -> 10;
            case 17 -> 118;
            case 18 -> 3;
            case 19 -> 20;
            case 20 -> 76;
            case 21 -> 246;
            case 22 -> 130;
            case 23 -> 100;
            case 24 -> 5;
            case 25 -> 72;
            case 26 -> 61;
            case 27 -> 102;
            case 28 -> 83;
            case 29 -> 86;
            case 30 -> 7;
            case 31 -> 190;
            case 32 -> 119;
            case 33 -> 34;
            case 34 -> 38;
            case 35 -> 12;
            case 36 -> 103;
            case 37 -> 53;
            case 38 -> 51;
            case 39 -> 105;
            case 40 -> 176;
            case 41 -> 187;
            case 42 -> 115;
            case 43 -> 199;
            case 44 -> 44;
            case 45 -> 45;
            case 46 -> 104;
            case 47 -> 50;
            case 48 -> 25;
            case 49 -> 224;
            case 50 -> 243;
            case 51 -> 74;
            case 52 -> 250;
            case 53 -> 239;
            case 54 -> 13;
            case 55 -> 206;
            case 56 -> 54;
            case 57 -> 228;
            case 58 -> 60;
            case 59 -> 253;
            case 60 -> 14;
            case 61 -> 245;
            case 62 -> 35;
            case 63 -> 99;
            case 64 -> 195;
            case 65 -> 238;
            case 66 -> 215;
            case 67 -> 201;
            case 68 -> 96;
            case 69 -> 216;
            case 70 -> 142;
            case 71 -> 78;
            case 72 -> 230;
            case 73 -> 27;
            case 74 -> 47;
            case 75 -> 113;
            case 76 -> 109;
            case 77 -> 247;
            case 78 -> 186;
            case 79 -> 89;
            case 80 -> 93;
            case 81 -> 121;
            case 82 -> 123;
            case 83 -> 160;
            case 84 -> 169;
            case 85 -> 112;
            case 86 -> 251;
            case 87 -> 255;
            case 88 -> 163;
            case 89 -> 81;
            case 90 -> 98;
            case 91 -> 70;
            case 92 -> 16;
            case 93 -> 162;
            case 94 -> 6;
            case 95 -> 146;
            case 96 -> 184;
            case 97 -> 87;
            case 98 -> 22;
            case 99 -> 37;
            case 100 -> 150;
            case 101 -> 188;
            case 102 -> 39;
            case 103 -> 97;
            case 104 -> 141;
            case 105 -> 79;
            case 106 -> 196;
            case 107 -> 107;
            case 108 -> 82;
            case 109 -> 91;
            case 110 -> 202;
            case 111 -> 71;
            case 112 -> 225;
            case 113 -> 26;
            case 114 -> 1;
            case 115 -> 94;
            case 116 -> 221;
            case 117 -> 18;
            case 118 -> 31;
            case 119 -> 144;
            case 120 -> 248;
            case 121 -> 132;
            case 122 -> 223;
            case 123 -> 219;
            case 124 -> 207;
            case 125 -> 233;
            case 126 -> 161;
            case 127 -> 140;
            case 128 -> 185;
            case 129 -> 127;
            case 130 -> 249;
            case 131 -> 56;
            case 132 -> 48;
            case 133 -> 126;
            case 134 -> 231;
            case 135 -> 69;
            case 136 -> 117;
            case 137 -> 197;
            case 138 -> 124;
            case 139 -> 148;
            case 140 -> 23;
            case 141 -> 68;
            case 142 -> 8;
            case 143 -> 240;
            case 144 -> 147;
            case 145 -> 24;
            case 146 -> 63;
            case 147 -> 42;
            case 148 -> 122;
            case 149 -> 11;
            case 150 -> 192;
            case 151 -> 95;
            case 152 -> 138;
            case 153 -> 151;
            case 154 -> 2;
            case 155 -> 17;
            case 156 -> 157;
            case 157 -> 136;
            case 158 -> 226;
            case 159 -> 172;
            case 160 -> 227;
            case 161 -> 244;
            case 162 -> 129;
            case 163 -> 214;
            case 164 -> 28;
            case 165 -> 67;
            case 166 -> 59;
            case 167 -> 211;
            case 168 -> 64;
            case 169 -> 92;
            case 170 -> 181;
            case 171 -> 193;
            case 172 -> 178;
            case 173 -> 111;
            case 174 -> 173;
            case 175 -> 62;
            case 176 -> 158;
            case 177 -> 49;
            case 178 -> 170;
            case 179 -> 191;
            case 180 -> 177;
            case 181 -> 242;
            case 182 -> 155;
            case 183 -> 165;
            case 184 -> 149;
            case 185 -> 101;
            case 186 -> 29;
            case 187 -> 66;
            case 188 -> 137;
            case 189 -> 204;
            case 190 -> 205;
            case 191 -> 208;
            case 192 -> 166;
            case 193 -> 139;
            case 194 -> 125;
            case 195 -> 236;
            case 196 -> 65;
            case 197 -> 114;
            case 198 -> 77;
            case 199 -> 43;
            case 200 -> 167;
            case 201 -> 235;
            case 202 -> 143;
            case 203 -> 174;
            case 204 -> 218;
            case 205 -> 180;
            case 206 -> 164;
            case 207 -> 120;
            case 208 -> 156;
            case 209 -> 110;
            case 210 -> 154;
            case 211 -> 134;
            case 212 -> 9;
            case 213 -> 55;
            case 214 -> 30;
            case 215 -> 128;
            case 216 -> 57;
            case 217 -> 84;
            case 218 -> 19;
            case 219 -> 73;
            case 220 -> 106;
            case 221 -> 237;
            case 222 -> 209;
            case 223 -> 210;
            case 224 -> 232;
            case 225 -> 179;
            case 226 -> 229;
            case 227 -> 15;
            case 228 -> 80;
            case 229 -> 33;
            case 230 -> 182;
            case 231 -> 203;
            case 232 -> 40;
            case 233 -> 145;
            case 234 -> 212;
            case 235 -> 131;
            case 236 -> 36;
            case 237 -> 90;
            case 238 -> 116;
            case 239 -> 254;
            case 240 -> 0;
            case 241 -> 220;
            case 242 -> 133;
            case 243 -> 189;
            case 244 -> 41;
            case 245 -> 213;
            case 246 -> 88;
            case 247 -> 234;
            case 248 -> 32;
            case 249 -> 222;
            case 250 -> 200;
            case 251 -> 152;
            case 252 -> 168;
            case 253 -> 217;
            case 254 -> 194;
            default -> 171;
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
