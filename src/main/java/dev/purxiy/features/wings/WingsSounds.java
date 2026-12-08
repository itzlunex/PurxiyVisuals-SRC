package dev.purxiy.features.wings;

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

final class WingsSounds {
   private static final class_5819 m;
   private final Supplier<List<WingsSounds.x>> J;
   private final Supplier<Float> s;
   final List<WingsSounds.o> g;
   @Nullable
   private final Consumer<class_746> A;
   private final Supplier<String> O;
   private static final String[] a;
   private static final String[] b;

   private WingsSounds(Supplier<List<WingsSounds.x>> var1, Supplier<Float> var2, List<WingsSounds.o> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.J = var1;
      this.s = var2;
      this.g = var3;
      this.A = var4;
      this.O = var5;
   }

   List<WingsSounds.x> timeline() {
      return this.J.get();
   }

   float length() {
      return this.s.get();
   }

   @Nullable
   String note() {
      return this.O.get();
   }

   void closed(class_746 var1) {
      if (this.A != null) {
         this.A.accept(var1);
      }
   }

   private static void F(long var0) {
      if (!WingsHelper_H.moved()) {
         WingsHelper_H.overlook(26.0F, 1.55F);
      }
   }

   private static void O(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + m.method_43057() * 0.1F, m, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 Y(class_746 var0, double var1, double var3) {
      class_243 var5 = WingsHelper_H.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static void s(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + m.method_43057() * 0.1F,
               m,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   private static WingsSounds W(int var0, int var1, short var2) {
      long var3 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      Consumer var5 = var0x -> WingsHelper_H.turntable(9.0F);
      Consumer var6 = var0x -> WingsDrawn.preview(WingsHelper_C.k.t, 2.6F);
      Consumer<net.minecraft.class_746> var7 = var0x -> {
         WingsDrawn.preview(WingsHelper_C.k.T, 1.6F);
         class_310.method_1551()
            .method_1483()
            .method_4873(
               new class_1109(
                  class_3417.field_14550,
                  class_3419.field_15248,
                  0.35F,
                  1.5F + m.method_43057() * 0.2F,
                  m,
                  var0x.method_23317(),
                  var0x.method_23318() + (double)var0x.method_17682() * 0.7,
                  var0x.method_23321()
               )
            );
      };
      Consumer var8 = var0x -> WingsDrawn.preview(WingsHelper_C.k.l, 2.2F);
      Consumer var9 = var0x -> WingsDrawn.preview(WingsHelper_C.k.b, 1.6F);
      List var10 = List.of(
         new WingsSounds.x(0.0F, a(-1922141550 - -((char)-1750), -1922141550 - -((char)-7809), (int)var3), var5),
         new WingsSounds.x(0.3F, a(-1922141550 - -((char)-1747), 1922141550 - (char)-220, (int)var3), var6),
         new WingsSounds.x(3.0F, a(-1922141550 - -((char)-1762), -1922141550 - -((char)-6387), (int)var3), var7),
         new WingsSounds.x(4.8F, a(-1922141550 - -((char)-1756), -1922141550 - -((char)-1652), (int)var3), var8),
         new WingsSounds.x(7.2F, a(-1922141550 - -((char)-1761), -1922141550 - -((char)-18854), (int)var3), var9)
      );
      List var11 = List.of(
         new WingsSounds.o(
            a(-1922141550 - -((char)-1758), 1922141550 - (char)-11874, (int)var3),
            a(-1922141550 - -((char)-1760), -1922141550 - -((char)-21353), (int)var3),
            var6
         ),
         new WingsSounds.o(
            a(-1922141550 - -((char)-1749), 1922141550 - (char)-23495, (int)var3), a(-1922141550 - -((char)-1752), 1922141550 - (char)-1296, (int)var3), var7
         ),
         new WingsSounds.o(
            a(-1922141550 - -((char)-1757), 1922141550 - (char)-24247, (int)var3), a(-1922141550 - -((char)-1751), 1922141550 - (char)-7959, (int)var3), var8
         ),
         new WingsSounds.o(
            a(-1922141550 - -((char)-1753), -1922141550 - -((char)-25375), (int)var3),
            a(-1922141550 - -((char)-1759), 1922141550 - (char)-25746, (int)var3),
            var9
         ),
         new WingsSounds.o(
            a(-1922141550 - -((char)-1755), -1922141550 - -((char)-12467), (int)var3),
            a(-1922141550 - -((char)-1754), 1922141550 - (char)-25246, (int)var3),
            var5
         )
      );
      return new WingsSounds(() -> var10, () -> 9.2F, var11, var0x -> WingsDrawn.preview(WingsHelper_C.k.b, 0.1F), () -> null);
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = WingsHelper_H.position();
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
               0.95F + m.method_43057() * 0.1F,
               m,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static WingsSounds of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 123133092325914L;
      long var10001 = var1 ^ 125222545350100L;
      int var3 = (int)((var1 ^ 125222545350100L) >>> 32);
      int var4 = (int)((var1 ^ 125222545350100L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      return W(var3, var4, (short)var5);
   }
   static {
      String[] var5 = new String[15];
      int var3 = 0;
      String var2 = "\u0007{\u0091Ò\u0004ä\u0088d÷\nÉ \u0004bz\u001e .Ë\u00ad\nøe4Ó¨(zè\u0080u\u0005\u0016{\u0097±ç\u0006¿x/O\u008c;\u0004\u0097\u008fÍ\u001f\u0005\u0093a'òñ\u0004Û)\n\u0098\tq5õ\u001e\u0004\u0094\u0082¤k\u0004UÍÎÂ\u0007l4Õ`«ì·\u0004\u0013\u008f\u009a\u0017";
      int var4 = "\u0007{\u0091Ò\u0004ä\u0088d÷\nÉ \u0004bz\u001e .Ë\u00ad\nøe4Ó¨(zè\u0080u\u0005\u0016{\u0097±ç\u0006¿x/O\u008c;\u0004\u0097\u008fÍ\u001f\u0005\u0093a'òñ\u0004Û)\n\u0098\tq5õ\u001e\u0004\u0094\u0082¤k\u0004UÍÎÂ\u0007l4Õ`«ì·\u0004\u0013\u008f\u009a\u0017"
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
                     case 0 -> 70;
                     case 1 -> 16;
                     case 2 -> 91;
                     case 3 -> 89;
                     case 4 -> 95;
                     case 5 -> 84;
                     default -> 62;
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
                     b = new String[15];
                     m = class_5819.method_43047();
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

                  var2 = "©Z\n¥\u0006T\u0016R\u0082#\u0082";
                  var4 = "©Z\n¥\u0006T\u0016R\u0082#\u0082".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 23679) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 28;
            case 1 -> 3;
            case 2 -> 61;
            case 3 -> 128;
            case 4 -> 182;
            case 5 -> 142;
            case 6 -> 122;
            case 7 -> 68;
            case 8 -> 115;
            case 9 -> 218;
            case 10 -> 197;
            case 11 -> 84;
            case 12 -> 165;
            case 13 -> 83;
            case 14 -> 42;
            case 15 -> 168;
            case 16 -> 196;
            case 17 -> 188;
            case 18 -> 67;
            case 19 -> 231;
            case 20 -> 30;
            case 21 -> 252;
            case 22 -> 23;
            case 23 -> 164;
            case 24 -> 92;
            case 25 -> 255;
            case 26 -> 222;
            case 27 -> 15;
            case 28 -> 64;
            case 29 -> 156;
            case 30 -> 193;
            case 31 -> 1;
            case 32 -> 17;
            case 33 -> 239;
            case 34 -> 169;
            case 35 -> 235;
            case 36 -> 186;
            case 37 -> 79;
            case 38 -> 229;
            case 39 -> 50;
            case 40 -> 173;
            case 41 -> 101;
            case 42 -> 100;
            case 43 -> 44;
            case 44 -> 120;
            case 45 -> 160;
            case 46 -> 220;
            case 47 -> 89;
            case 48 -> 141;
            case 49 -> 88;
            case 50 -> 93;
            case 51 -> 203;
            case 52 -> 134;
            case 53 -> 95;
            case 54 -> 232;
            case 55 -> 125;
            case 56 -> 59;
            case 57 -> 130;
            case 58 -> 5;
            case 59 -> 189;
            case 60 -> 139;
            case 61 -> 154;
            case 62 -> 249;
            case 63 -> 8;
            case 64 -> 4;
            case 65 -> 27;
            case 66 -> 90;
            case 67 -> 240;
            case 68 -> 0;
            case 69 -> 118;
            case 70 -> 9;
            case 71 -> 34;
            case 72 -> 204;
            case 73 -> 198;
            case 74 -> 123;
            case 75 -> 127;
            case 76 -> 214;
            case 77 -> 205;
            case 78 -> 230;
            case 79 -> 65;
            case 80 -> 212;
            case 81 -> 129;
            case 82 -> 177;
            case 83 -> 253;
            case 84 -> 152;
            case 85 -> 228;
            case 86 -> 69;
            case 87 -> 166;
            case 88 -> 225;
            case 89 -> 250;
            case 90 -> 107;
            case 91 -> 187;
            case 92 -> 215;
            case 93 -> 38;
            case 94 -> 211;
            case 95 -> 33;
            case 96 -> 138;
            case 97 -> 103;
            case 98 -> 135;
            case 99 -> 80;
            case 100 -> 184;
            case 101 -> 41;
            case 102 -> 43;
            case 103 -> 183;
            case 104 -> 162;
            case 105 -> 86;
            case 106 -> 47;
            case 107 -> 181;
            case 108 -> 22;
            case 109 -> 111;
            case 110 -> 13;
            case 111 -> 40;
            case 112 -> 98;
            case 113 -> 216;
            case 114 -> 126;
            case 115 -> 153;
            case 116 -> 99;
            case 117 -> 109;
            case 118 -> 246;
            case 119 -> 52;
            case 120 -> 102;
            case 121 -> 11;
            case 122 -> 16;
            case 123 -> 105;
            case 124 -> 121;
            case 125 -> 209;
            case 126 -> 171;
            case 127 -> 227;
            case 128 -> 238;
            case 129 -> 97;
            case 130 -> 201;
            case 131 -> 244;
            case 132 -> 25;
            case 133 -> 133;
            case 134 -> 87;
            case 135 -> 114;
            case 136 -> 53;
            case 137 -> 150;
            case 138 -> 45;
            case 139 -> 2;
            case 140 -> 213;
            case 141 -> 167;
            case 142 -> 137;
            case 143 -> 236;
            case 144 -> 157;
            case 145 -> 57;
            case 146 -> 163;
            case 147 -> 71;
            case 148 -> 178;
            case 149 -> 26;
            case 150 -> 207;
            case 151 -> 31;
            case 152 -> 146;
            case 153 -> 74;
            case 154 -> 112;
            case 155 -> 242;
            case 156 -> 124;
            case 157 -> 226;
            case 158 -> 70;
            case 159 -> 19;
            case 160 -> 254;
            case 161 -> 243;
            case 162 -> 113;
            case 163 -> 73;
            case 164 -> 217;
            case 165 -> 192;
            case 166 -> 175;
            case 167 -> 85;
            case 168 -> 241;
            case 169 -> 37;
            case 170 -> 32;
            case 171 -> 24;
            case 172 -> 76;
            case 173 -> 224;
            case 174 -> 82;
            case 175 -> 144;
            case 176 -> 75;
            case 177 -> 77;
            case 178 -> 151;
            case 179 -> 221;
            case 180 -> 210;
            case 181 -> 161;
            case 182 -> 199;
            case 183 -> 208;
            case 184 -> 119;
            case 185 -> 78;
            case 186 -> 185;
            case 187 -> 248;
            case 188 -> 6;
            case 189 -> 237;
            case 190 -> 20;
            case 191 -> 202;
            case 192 -> 29;
            case 193 -> 12;
            case 194 -> 94;
            case 195 -> 195;
            case 196 -> 148;
            case 197 -> 219;
            case 198 -> 176;
            case 199 -> 49;
            case 200 -> 234;
            case 201 -> 81;
            case 202 -> 56;
            case 203 -> 14;
            case 204 -> 58;
            case 205 -> 54;
            case 206 -> 223;
            case 207 -> 60;
            case 208 -> 48;
            case 209 -> 140;
            case 210 -> 180;
            case 211 -> 251;
            case 212 -> 63;
            case 213 -> 62;
            case 214 -> 46;
            case 215 -> 104;
            case 216 -> 39;
            case 217 -> 72;
            case 218 -> 110;
            case 219 -> 132;
            case 220 -> 159;
            case 221 -> 108;
            case 222 -> 55;
            case 223 -> 191;
            case 224 -> 117;
            case 225 -> 245;
            case 226 -> 66;
            case 227 -> 131;
            case 228 -> 149;
            case 229 -> 200;
            case 230 -> 18;
            case 231 -> 174;
            case 232 -> 51;
            case 233 -> 247;
            case 234 -> 190;
            case 235 -> 136;
            case 236 -> 10;
            case 237 -> 170;
            case 238 -> 179;
            case 239 -> 36;
            case 240 -> 143;
            case 241 -> 158;
            case 242 -> 172;
            case 243 -> 96;
            case 244 -> 21;
            case 245 -> 35;
            case 246 -> 194;
            case 247 -> 145;
            case 248 -> 106;
            case 249 -> 116;
            case 250 -> 7;
            case 251 -> 147;
            case 252 -> 155;
            case 253 -> 91;
            case 254 -> 206;
            default -> 233;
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

   static record o(String f, String j, Consumer<class_746> Z) {
      public String label() {
         return this.f;
      }

      public String icon() {
         return this.j;
      }

      public Consumer<class_746> action() {
         return this.Z;
      }
   }

   static record x(float r, String m, Consumer<class_746> d) {
      public float at() {
         return this.r;
      }

      public String label() {
         return this.m;
      }

      public Consumer<class_746> action() {
         return this.d;
      }
   }
}
