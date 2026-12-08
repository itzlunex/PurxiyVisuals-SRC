package dev.purxiy.features.afterglow;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_1109;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_746;
import javax.annotation.Nullable;

final class AfterglowSounds {
   private static final class_5819 y;
   private final Supplier<List<AfterglowSounds.v>> N;
   private final Supplier<Float> X;
   final List<AfterglowSounds.x> Y;
   @Nullable
   private final Consumer<class_746> S;
   private final Supplier<String> g;
   private static final String[] a;
   private static final String[] b;

   private AfterglowSounds(Supplier<List<AfterglowSounds.v>> var1, Supplier<Float> var2, List<AfterglowSounds.x> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.N = var1;
      this.X = var2;
      this.Y = var3;
      this.S = var4;
      this.g = var5;
   }

   List<AfterglowSounds.v> timeline() {
      return this.N.get();
   }

   float length() {
      return this.X.get();
   }

   @Nullable
   String note() {
      return this.g.get();
   }

   void closed(class_746 var1) {
      if (this.S != null) {
         this.S.accept(var1);
      }
   }

   private static void U(long var0) {
      if (!dev.purxiy.features.afterglow.AfterglowHelper_Y.moved()) {
         dev.purxiy.features.afterglow.AfterglowHelper_Y.overlook(26.0F, 1.55F);
      }
   }

   private static void K(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + y.method_43057() * 0.1F, y, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 Z(class_746 var0, double var1, double var3) {
      class_243 var5 = dev.purxiy.features.afterglow.AfterglowHelper_Y.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static void T(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + y.method_43057() * 0.1F,
               y,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   private static AfterglowSounds P(long var0) {
      int var1 = 0;
      long var10001 = var0 ^ 34557335768531L;
      int var2 = (int)((var0 ^ 34557335768531L) >>> 32);
      int var3 = (int)((var0 ^ 34557335768531L) << 32 >>> 48);
      int var4 = (int)(var10001 << 48 >>> 48);
      Consumer<net.minecraft.class_746> var7 = var0x -> {
         hit(var0x, true);
         dev.purxiy.features.afterglow.AfterglowSounds2.preview(var0x);
      };
      Consumer var8 = var0x -> {
      };
      Supplier var9 = () -> {
         AfterglowSounds.v var10000 = new AfterglowSounds.v(0.0F, "Fall", var7);
         float var4x = dev.purxiy.features.afterglow.AfterglowSounds2.previewGone() * 0.45F;
         AfterglowSounds.v var10001x = new AfterglowSounds.v(var4x, "Light", var8);
         float var6 = dev.purxiy.features.afterglow.AfterglowSounds2.previewGone();
         return List.of(var10000, var10001x, new AfterglowSounds.v(var6, "Return", var8));
      };
      return new AfterglowSounds(var9, () -> dev.purxiy.features.afterglow.AfterglowSounds2.previewLength() + 0.3F, List.of(), dev.purxiy.features.afterglow.AfterglowSounds2::previewEnd, () -> {
         long var3x = (long)var2 << 32 | (long)var1 << 48 >>> 32 | (long)var4 << 48 >>> 48;
         return dev.purxiy.features.afterglow.AfterglowSounds2.previewReady() ? null : a(-1379249610 + -21808, 1379249610 + (char)-15034, (int)var3x);
      });
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = dev.purxiy.features.afterglow.AfterglowHelper_Y.position();
      return new class_243(var1.field_1352, var0.method_23318() + (double)var0.method_17682() * 0.7, var1.field_1350);
   }

   static void hit(class_746 var0, boolean var1) {
      var0.field_6254 = 10;
      var0.field_6235 = 10;
      class_3414 var2 = var1 ? class_3417.field_15016 : class_3417.field_14840;
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var2,
               class_3419.field_15248,
               0.5F,
               0.95F + y.method_43057() * 0.1F,
               y,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static AfterglowSounds of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 48812764855850L;
      long var3 = var1 ^ 130265149268210L;
      return P(var3);
   }
   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "fºº1m4íX m\u000bã)\u00907º\u00adºeò2E\u008fÄ\u001b»e\u000bqh(W\n\tÖ¹/ù¯\u009c|\u0004\u0017uië0\\ \u009f¤l\u0014\u0011ê?+³";
      int var4 = "fºº1m4íX m\u000bã)\u00907º\u00adºeò2E\u008fÄ\u001b»e\u000bqh(W\n\tÖ¹/ù¯\u009c|\u0004\u0017uië0\\ \u009f¤l\u0014\u0011ê?+³".length();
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
                     case 0 -> 31;
                     case 1 -> 91;
                     case 2 -> 55;
                     case 3 -> 33;
                     case 4 -> 35;
                     case 5 -> 110;
                     default -> 40;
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
                     b = new String[4];
                     y = class_5819.method_43047();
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

                  var2 = "xä9÷\u0006Pô²h\u001bò";
                  var4 = "xä9÷\u0006Pô²h\u001bò".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 28172) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 106;
            case 1 -> 193;
            case 2 -> 139;
            case 3 -> 237;
            case 4 -> 225;
            case 5 -> 134;
            case 6 -> 26;
            case 7 -> 109;
            case 8 -> 115;
            case 9 -> 241;
            case 10 -> 156;
            case 11 -> 210;
            case 12 -> 99;
            case 13 -> 120;
            case 14 -> 243;
            case 15 -> 180;
            case 16 -> 131;
            case 17 -> 246;
            case 18 -> 167;
            case 19 -> 2;
            case 20 -> 31;
            case 21 -> 93;
            case 22 -> 125;
            case 23 -> 146;
            case 24 -> 163;
            case 25 -> 16;
            case 26 -> 116;
            case 27 -> 81;
            case 28 -> 69;
            case 29 -> 25;
            case 30 -> 140;
            case 31 -> 185;
            case 32 -> 12;
            case 33 -> 230;
            case 34 -> 11;
            case 35 -> 159;
            case 36 -> 82;
            case 37 -> 129;
            case 38 -> 224;
            case 39 -> 209;
            case 40 -> 166;
            case 41 -> 196;
            case 42 -> 32;
            case 43 -> 227;
            case 44 -> 226;
            case 45 -> 137;
            case 46 -> 47;
            case 47 -> 38;
            case 48 -> 17;
            case 49 -> 45;
            case 50 -> 10;
            case 51 -> 60;
            case 52 -> 194;
            case 53 -> 184;
            case 54 -> 36;
            case 55 -> 57;
            case 56 -> 255;
            case 57 -> 233;
            case 58 -> 110;
            case 59 -> 253;
            case 60 -> 117;
            case 61 -> 54;
            case 62 -> 63;
            case 63 -> 142;
            case 64 -> 215;
            case 65 -> 135;
            case 66 -> 78;
            case 67 -> 46;
            case 68 -> 252;
            case 69 -> 18;
            case 70 -> 91;
            case 71 -> 186;
            case 72 -> 220;
            case 73 -> 21;
            case 74 -> 164;
            case 75 -> 158;
            case 76 -> 43;
            case 77 -> 23;
            case 78 -> 124;
            case 79 -> 168;
            case 80 -> 249;
            case 81 -> 108;
            case 82 -> 203;
            case 83 -> 235;
            case 84 -> 66;
            case 85 -> 49;
            case 86 -> 171;
            case 87 -> 29;
            case 88 -> 53;
            case 89 -> 162;
            case 90 -> 132;
            case 91 -> 9;
            case 92 -> 71;
            case 93 -> 250;
            case 94 -> 105;
            case 95 -> 30;
            case 96 -> 173;
            case 97 -> 28;
            case 98 -> 192;
            case 99 -> 22;
            case 100 -> 90;
            case 101 -> 247;
            case 102 -> 95;
            case 103 -> 238;
            case 104 -> 72;
            case 105 -> 55;
            case 106 -> 239;
            case 107 -> 64;
            case 108 -> 251;
            case 109 -> 102;
            case 110 -> 206;
            case 111 -> 228;
            case 112 -> 198;
            case 113 -> 160;
            case 114 -> 83;
            case 115 -> 61;
            case 116 -> 58;
            case 117 -> 76;
            case 118 -> 48;
            case 119 -> 254;
            case 120 -> 6;
            case 121 -> 242;
            case 122 -> 223;
            case 123 -> 212;
            case 124 -> 67;
            case 125 -> 144;
            case 126 -> 44;
            case 127 -> 0;
            case 128 -> 37;
            case 129 -> 201;
            case 130 -> 199;
            case 131 -> 1;
            case 132 -> 190;
            case 133 -> 51;
            case 134 -> 202;
            case 135 -> 143;
            case 136 -> 112;
            case 137 -> 208;
            case 138 -> 114;
            case 139 -> 204;
            case 140 -> 121;
            case 141 -> 74;
            case 142 -> 157;
            case 143 -> 245;
            case 144 -> 211;
            case 145 -> 216;
            case 146 -> 244;
            case 147 -> 96;
            case 148 -> 62;
            case 149 -> 5;
            case 150 -> 107;
            case 151 -> 229;
            case 152 -> 113;
            case 153 -> 188;
            case 154 -> 34;
            case 155 -> 52;
            case 156 -> 187;
            case 157 -> 3;
            case 158 -> 213;
            case 159 -> 205;
            case 160 -> 147;
            case 161 -> 197;
            case 162 -> 89;
            case 163 -> 70;
            case 164 -> 88;
            case 165 -> 7;
            case 166 -> 85;
            case 167 -> 104;
            case 168 -> 128;
            case 169 -> 174;
            case 170 -> 80;
            case 171 -> 87;
            case 172 -> 79;
            case 173 -> 183;
            case 174 -> 73;
            case 175 -> 65;
            case 176 -> 149;
            case 177 -> 182;
            case 178 -> 40;
            case 179 -> 232;
            case 180 -> 178;
            case 181 -> 177;
            case 182 -> 151;
            case 183 -> 94;
            case 184 -> 14;
            case 185 -> 141;
            case 186 -> 214;
            case 187 -> 217;
            case 188 -> 155;
            case 189 -> 50;
            case 190 -> 181;
            case 191 -> 75;
            case 192 -> 145;
            case 193 -> 13;
            case 194 -> 84;
            case 195 -> 170;
            case 196 -> 236;
            case 197 -> 68;
            case 198 -> 234;
            case 199 -> 231;
            case 200 -> 122;
            case 201 -> 191;
            case 202 -> 98;
            case 203 -> 248;
            case 204 -> 86;
            case 205 -> 161;
            case 206 -> 154;
            case 207 -> 119;
            case 208 -> 100;
            case 209 -> 218;
            case 210 -> 126;
            case 211 -> 207;
            case 212 -> 20;
            case 213 -> 101;
            case 214 -> 153;
            case 215 -> 56;
            case 216 -> 240;
            case 217 -> 42;
            case 218 -> 123;
            case 219 -> 219;
            case 220 -> 8;
            case 221 -> 169;
            case 222 -> 152;
            case 223 -> 138;
            case 224 -> 77;
            case 225 -> 15;
            case 226 -> 172;
            case 227 -> 136;
            case 228 -> 39;
            case 229 -> 189;
            case 230 -> 133;
            case 231 -> 35;
            case 232 -> 111;
            case 233 -> 175;
            case 234 -> 103;
            case 235 -> 92;
            case 236 -> 127;
            case 237 -> 24;
            case 238 -> 179;
            case 239 -> 148;
            case 240 -> 97;
            case 241 -> 221;
            case 242 -> 118;
            case 243 -> 150;
            case 244 -> 4;
            case 245 -> 130;
            case 246 -> 222;
            case 247 -> 200;
            case 248 -> 59;
            case 249 -> 176;
            case 250 -> 165;
            case 251 -> 41;
            case 252 -> 33;
            case 253 -> 195;
            case 254 -> 19;
            default -> 27;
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

   static record v(float P, String C, Consumer<class_746> E) {
      public float at() {
         return this.P;
      }

      public String label() {
         return this.C;
      }

      public Consumer<class_746> action() {
         return this.E;
      }
   }

   static record x(String G, String q, Consumer<class_746> m) {
      public String label() {
         return this.G;
      }

      public String icon() {
         return this.q;
      }

      public Consumer<class_746> action() {
         return this.m;
      }
   }
}
