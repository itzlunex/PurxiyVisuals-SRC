package dev.purxiy.features.jumpcircles;

import java.util.ArrayList;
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

final class JumpcirclesSounds {
   private static final class_5819 c;
   private final Supplier<List<JumpcirclesSounds.v>> e;
   private final Supplier<Float> C;
   final List<JumpcirclesSounds.i> G;
   @Nullable
   private final Consumer<class_746> n;
   private final Supplier<String> g;
   private static final String[] a;
   private static final String[] b;

   private JumpcirclesSounds(Supplier<List<JumpcirclesSounds.v>> var1, Supplier<Float> var2, List<JumpcirclesSounds.i> var3, @Nullable Consumer<class_746> var4, Supplier<String> var5) {
      this.e = var1;
      this.C = var2;
      this.G = var3;
      this.n = var4;
      this.g = var5;
   }

   List<JumpcirclesSounds.v> timeline() {
      return this.e.get();
   }

   float length() {
      return this.C.get();
   }

   @Nullable
   String note() {
      return this.g.get();
   }

   void closed(class_746 var1) {
      if (this.n != null) {
         this.n.accept(var1);
      }
   }

   private static JumpcirclesSounds n(int var0, short var1, char var2) {
      int var2x = 0;
      long var3 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      long var10001 = var3 ^ 36555893863149L;
      int var5 = (int)((var3 ^ 36555893863149L) >>> 32);
      int var6 = (int)((var3 ^ 36555893863149L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      var10001 = var3 ^ 17411686669142L;
      int var8 = (int)((var3 ^ 17411686669142L) >>> 48);
      int var9 = (int)((var3 ^ 17411686669142L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      Consumer<class_746> var12 = var3x -> {
         long var4 = (long)var5 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48;
         long var6x = (var4 ^ 6727081287169L) >>> 16;
         int var8x = (int)((var4 ^ 6727081287169L) << 48 >>> 48);
         h(var6x, (char)var8x);
         JumpcirclesPipeline.preview(var3x, 0.0, 0.0);
      };
      ArrayList<Consumer<class_746>> var13 = new ArrayList<>();
      boolean var11 = false;
      int var14 = 0;

      Object var10000;
      while (true) {
         if (var14 < 3) {
            double var15 = (double)(var14 - 1) * 1.1;
            if (var2 >= 0) {
               var10000 = var13;
               if (var11) {
                  break;
               }

               var13.add(var5x -> {
                  int var4 = 0;
                  long var6x = (long)var2x << 48 | (long)var9 << 32 >>> 16 | (long)var4 << 48 >>> 48;
                  long var8x = (var6x ^ 45032350234554L) >>> 16;
                  int var10x = (int)((var6x ^ 45032350234554L) << 48 >>> 48);
                  h(var8x, (char)var10x);
                  class_243 var11x = X(var5x, var15, 0.0);
                  JumpcirclesPipeline.preview(var5x, var11x.field_1352, var11x.field_1350);
               });
            }

            var14++;
            if (!var11) {
               continue;
            }
         }

         var10000 = List.of(
            new JumpcirclesSounds.v(0.0F, a(1949404110 + 9082, -1949404110 + -13768, (int)var3), var12),
            new JumpcirclesSounds.v(1.5F, a(1949404110 + 9086, -1949404110 + -4560, (int)var3), (Consumer<class_746>)var13.get(0)),
            new JumpcirclesSounds.v(1.95F, a(1949404110 + 9083, 1949404110 + 8949, (int)var3), (Consumer<class_746>)var13.get(1)),
            new JumpcirclesSounds.v(2.4F, a(1949404110 + 9083, 1949404110 + 8949, (int)var3), (Consumer<class_746>)var13.get(2))
         );
         break;
      }

      List<JumpcirclesSounds.v> var17 = (List<JumpcirclesSounds.v>)var10000;
      List var18 = List.of(
         new JumpcirclesSounds.i(a(1949404110 + 9084, 1949404110 + 10018, (int)var3), a(1949404110 + 9089, 1949404110 + 1581, (int)var3), var12),
         new JumpcirclesSounds.i(a(1949404110 + 9087, -1949404110 + -10179, (int)var3), a(1949404110 + 9085, -1949404110 + -7682, (int)var3), var1x -> {
            ((Consumer)var13.get(0)).accept(var1x);
            JumpcirclesPlay.later(0.45F, (Consumer<class_746>)var13.get(1));
            JumpcirclesPlay.later(0.9F, (Consumer<class_746>)var13.get(2));
         })
      );
      return new JumpcirclesSounds(() -> var17, () -> 2.6F + JumpcirclesPipeline.g.c.floatValue(), var18, null, () -> null);
   }

   private static void h(long var0, char var2) {
      long var3 = var0 << 16 | (long)var2 << 48 >>> 48;
      if (!JumpcirclesHelper_M.moved()) {
         JumpcirclesHelper_M.overlook(26.0F, 1.55F);
      }
   }

   private static void N(class_746 var0, class_3414 var1, float var2) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1, class_3419.field_15248, var2, 0.95F + c.method_43057() * 0.1F, c, var0.method_23317(), var0.method_23318(), var0.method_23321()
            )
         );
   }

   private static class_243 X(class_746 var0, double var1, double var3) {
      class_243 var5 = JumpcirclesHelper_M.position();
      double var6 = var0.method_23317() - var5.field_1352;
      double var8 = var0.method_23321() - var5.field_1350;
      double var10 = Math.max(0.001, Math.sqrt(var6 * var6 + var8 * var8));
      var6 /= var10;
      var8 /= var10;
      return new class_243(-var8 * var1 + var6 * var3, 0.0, var6 * var1 + var8 * var3);
   }

   private static void d(class_746 var0, class_3414 var1, float var2, float var3) {
      class_310.method_1551()
         .method_1483()
         .method_4873(
            new class_1109(
               var1,
               class_3419.field_15248,
               var2,
               var3 + c.method_43057() * 0.1F,
               c,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() + 0.3,
               var0.method_23321()
            )
         );
   }

   static class_243 from(class_746 var0) {
      class_243 var1 = JumpcirclesHelper_M.position();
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
               0.95F + c.method_43057() * 0.1F,
               c,
               var0.method_23317(),
               var0.method_23318() + (double)var0.method_17682() * 0.6,
               var0.method_23321()
            )
         );
   }

   static JumpcirclesSounds of(dev.purxiy.loader.fabric.module.FeatureModule var0) {
      long var1 = 59088697355859L;
      long var10001 = var1 ^ 80140383998781L;
      int var3 = (int)((var1 ^ 80140383998781L) >>> 32);
      int var4 = (int)((var1 ^ 80140383998781L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      return n(var3, (short)var4, (char)var5);
   }
   static {
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = "÷\u009d\u0082\u0004C\u0004K¿\u00064s\u0095Õ\u0007£\u0004\u0017>Áø\u0004¢r(+";
      int var4 = "÷\u009d\u0082\u0004C\u0004K¿\u00064s\u0095Õ\u0007£\u0004\u0017>Áø\u0004¢r(+".length();
      char var1 = 3;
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
                     case 0 -> 25;
                     case 1 -> 126;
                     case 2 -> 110;
                     case 3 -> 91;
                     case 4 -> 63;
                     case 5 -> 40;
                     default -> 59;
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
                     b = new String[7];
                     c = class_5819.method_43047();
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

                  var2 = "\u0090\u0005n\b\u0011\u008cPV³&F ";
                  var4 = "\u0090\u0005n\b\u0011\u008cPV³&F ".length();
                  var1 = 3;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -28121) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 46;
            case 1 -> 24;
            case 2 -> 206;
            case 3 -> 33;
            case 4 -> 113;
            case 5 -> 222;
            case 6 -> 102;
            case 7 -> 120;
            case 8 -> 44;
            case 9 -> 142;
            case 10 -> 138;
            case 11 -> 6;
            case 12 -> 48;
            case 13 -> 164;
            case 14 -> 90;
            case 15 -> 197;
            case 16 -> 160;
            case 17 -> 235;
            case 18 -> 43;
            case 19 -> 243;
            case 20 -> 152;
            case 21 -> 73;
            case 22 -> 116;
            case 23 -> 151;
            case 24 -> 93;
            case 25 -> 177;
            case 26 -> 186;
            case 27 -> 140;
            case 28 -> 63;
            case 29 -> 139;
            case 30 -> 66;
            case 31 -> 224;
            case 32 -> 127;
            case 33 -> 170;
            case 34 -> 237;
            case 35 -> 117;
            case 36 -> 67;
            case 37 -> 155;
            case 38 -> 203;
            case 39 -> 40;
            case 40 -> 55;
            case 41 -> 156;
            case 42 -> 248;
            case 43 -> 180;
            case 44 -> 4;
            case 45 -> 255;
            case 46 -> 167;
            case 47 -> 169;
            case 48 -> 108;
            case 49 -> 214;
            case 50 -> 119;
            case 51 -> 205;
            case 52 -> 74;
            case 53 -> 106;
            case 54 -> 37;
            case 55 -> 86;
            case 56 -> 185;
            case 57 -> 144;
            case 58 -> 195;
            case 59 -> 79;
            case 60 -> 166;
            case 61 -> 121;
            case 62 -> 112;
            case 63 -> 178;
            case 64 -> 49;
            case 65 -> 249;
            case 66 -> 239;
            case 67 -> 143;
            case 68 -> 189;
            case 69 -> 130;
            case 70 -> 81;
            case 71 -> 135;
            case 72 -> 96;
            case 73 -> 149;
            case 74 -> 204;
            case 75 -> 89;
            case 76 -> 188;
            case 77 -> 71;
            case 78 -> 82;
            case 79 -> 162;
            case 80 -> 231;
            case 81 -> 3;
            case 82 -> 193;
            case 83 -> 13;
            case 84 -> 126;
            case 85 -> 10;
            case 86 -> 250;
            case 87 -> 220;
            case 88 -> 32;
            case 89 -> 99;
            case 90 -> 244;
            case 91 -> 56;
            case 92 -> 226;
            case 93 -> 64;
            case 94 -> 161;
            case 95 -> 21;
            case 96 -> 80;
            case 97 -> 124;
            case 98 -> 29;
            case 99 -> 128;
            case 100 -> 153;
            case 101 -> 179;
            case 102 -> 105;
            case 103 -> 212;
            case 104 -> 83;
            case 105 -> 95;
            case 106 -> 210;
            case 107 -> 236;
            case 108 -> 35;
            case 109 -> 132;
            case 110 -> 98;
            case 111 -> 103;
            case 112 -> 88;
            case 113 -> 184;
            case 114 -> 233;
            case 115 -> 133;
            case 116 -> 137;
            case 117 -> 181;
            case 118 -> 123;
            case 119 -> 17;
            case 120 -> 68;
            case 121 -> 111;
            case 122 -> 36;
            case 123 -> 147;
            case 124 -> 196;
            case 125 -> 207;
            case 126 -> 252;
            case 127 -> 136;
            case 128 -> 211;
            case 129 -> 101;
            case 130 -> 110;
            case 131 -> 183;
            case 132 -> 76;
            case 133 -> 241;
            case 134 -> 247;
            case 135 -> 141;
            case 136 -> 57;
            case 137 -> 75;
            case 138 -> 28;
            case 139 -> 30;
            case 140 -> 19;
            case 141 -> 158;
            case 142 -> 18;
            case 143 -> 8;
            case 144 -> 174;
            case 145 -> 145;
            case 146 -> 215;
            case 147 -> 16;
            case 148 -> 41;
            case 149 -> 182;
            case 150 -> 104;
            case 151 -> 61;
            case 152 -> 218;
            case 153 -> 0;
            case 154 -> 253;
            case 155 -> 51;
            case 156 -> 100;
            case 157 -> 165;
            case 158 -> 92;
            case 159 -> 240;
            case 160 -> 9;
            case 161 -> 245;
            case 162 -> 154;
            case 163 -> 15;
            case 164 -> 118;
            case 165 -> 97;
            case 166 -> 219;
            case 167 -> 114;
            case 168 -> 225;
            case 169 -> 198;
            case 170 -> 217;
            case 171 -> 2;
            case 172 -> 45;
            case 173 -> 65;
            case 174 -> 172;
            case 175 -> 20;
            case 176 -> 173;
            case 177 -> 208;
            case 178 -> 251;
            case 179 -> 34;
            case 180 -> 199;
            case 181 -> 72;
            case 182 -> 1;
            case 183 -> 23;
            case 184 -> 54;
            case 185 -> 171;
            case 186 -> 194;
            case 187 -> 14;
            case 188 -> 50;
            case 189 -> 191;
            case 190 -> 12;
            case 191 -> 25;
            case 192 -> 202;
            case 193 -> 223;
            case 194 -> 176;
            case 195 -> 221;
            case 196 -> 187;
            case 197 -> 78;
            case 198 -> 38;
            case 199 -> 91;
            case 200 -> 115;
            case 201 -> 234;
            case 202 -> 209;
            case 203 -> 5;
            case 204 -> 42;
            case 205 -> 107;
            case 206 -> 53;
            case 207 -> 168;
            case 208 -> 125;
            case 209 -> 157;
            case 210 -> 229;
            case 211 -> 242;
            case 212 -> 254;
            case 213 -> 11;
            case 214 -> 129;
            case 215 -> 87;
            case 216 -> 213;
            case 217 -> 60;
            case 218 -> 175;
            case 219 -> 216;
            case 220 -> 22;
            case 221 -> 59;
            case 222 -> 58;
            case 223 -> 70;
            case 224 -> 201;
            case 225 -> 230;
            case 226 -> 69;
            case 227 -> 52;
            case 228 -> 77;
            case 229 -> 228;
            case 230 -> 84;
            case 231 -> 246;
            case 232 -> 159;
            case 233 -> 31;
            case 234 -> 47;
            case 235 -> 62;
            case 236 -> 85;
            case 237 -> 163;
            case 238 -> 7;
            case 239 -> 227;
            case 240 -> 134;
            case 241 -> 200;
            case 242 -> 232;
            case 243 -> 94;
            case 244 -> 192;
            case 245 -> 26;
            case 246 -> 122;
            case 247 -> 190;
            case 248 -> 150;
            case 249 -> 131;
            case 250 -> 109;
            case 251 -> 148;
            case 252 -> 27;
            case 253 -> 238;
            case 254 -> 146;
            default -> 39;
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

   static record i(String W, String O, Consumer<class_746> o) {
      public String label() {
         return this.W;
      }

      public String icon() {
         return this.O;
      }

      public Consumer<class_746> action() {
         return this.o;
      }
   }

   static record v(float C, String b, Consumer<class_746> M) {
      public float at() {
         return this.C;
      }

      public String label() {
         return this.b;
      }

      public Consumer<class_746> action() {
         return this.M;
      }
   }
}
