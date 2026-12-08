package dev.purxiy.features.knife;

import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3489;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_4587.class_4665;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class KnifeKatana {
   private static final int[] R;
   private static final int[] a;
   private static final Vector3f y;
   private static final String[] p;
   private static final KnifePipeline3.r[] t;
   private static final int[][] x;
   private static final String[] b;
   private static final String[] c;

   private KnifeKatana() {
   }

   public static boolean chosen() {
      KnifeModule var0 = KnifeSounds3.Z;
      return var0.enabled() && KnifeISO88591.index(var0.z.get()) >= 0;
   }

   @Nullable
   public static KnifeListener_H wieldable(class_1799 var0) {
      KnifeModule var1 = KnifeSounds3.Z;
      if (var1.enabled() && !var0.method_7960() && var0.method_31573(class_3489.field_42611)) {
         int var2 = KnifeISO88591.index(var1.z.get());
         return var2 < 0 ? null : new KnifeKatana.r(var2, var0.method_7909());
      } else {
         return null;
      }
   }

   @Nullable
   static KnifeListener_H stageBlade(int var0) {
      return var0 >= 0 && var0 < KnifeISO88591.B.length ? new KnifeKatana.r(var0, class_1802.field_8802) : null;
   }

   private static int q(char var0, short var1, int var2) {
      int var10000;
      boolean var10001;
      label66: {
         boolean var5;
         long var3 = (long)var0 << 48 | (long)var1 << 48 >>> 16 | (long)var2 << 32 >>> 32;
         String var6 = KnifeSounds3.Z.F.get();
         var5 = false;
         byte var7 = -1;
         var10000 = var6.hashCode();
         label65:
         if (!var5) {
            label69: {
               label62: {
                  label70: {
                     switch (var10000) {
                        case 2225280:
                           break label70;
                        case 416515707:
                           var10000 = ((var6.equals(a(784585020 + 12682, 784585020 + (char)-27628, (int)var3))) ? 1 : 0);
                           if (var5) {
                              break label65;
                           }

                           if (var10000 == 0) {
                              break label69;
                           }

                           var10000 = 0;
                           if (var2 >= 0) {
                              break;
                           }

                           var7 = 0;
                           if (!var5) {
                              break label69;
                           }
                        case -789545394:
                           var10000 = ((var6.equals(a(784585020 + 12683, -784585020 + -17045, (int)var3))) ? 1 : 0);
                           break;
                        default:
                           break label69;
                     }

                     if (var5) {
                        break label65;
                     }

                     if (var10000 == 0) {
                        break label69;
                     }

                     var10000 = 1;
                     if (var0 < 0) {
                        break label62;
                     }

                     var7 = 1;
                     if (!var5) {
                        break label69;
                     }
                  }

                  var10000 = ((var6.equals(a(784585020 + 12676, 784585020 + 25745, (int)var3))) ? 1 : 0);
               }

               var10001 = var5;
               if (var1 <= 0) {
                  break label66;
               }

               if (var5) {
                  break label65;
               }

               if (var10000 != 0) {
                  var7 = 2;
               }
            }

            var10000 = var7;
         }

         var10001 = var5;
      }

      if (!var10001) {
         switch (var10000) {
            case 0:
               var10000 = 1;
               break;
            case 1:
               var10000 = 2;
               break;
            case 2:
               var10000 = 3;
               break;
            default:
               var10000 = 0;
         }
      }

      return var10000;
   }

   private static void V(KnifeHelper_V var0, class_4665 var1, class_4588 var2, long var3, int var5) {
      boolean var6 = false;
      int[] var7 = var1.method_23761().determinant3x3() < 0.0F ? a : R;
      int var8 = 0;

      while (var8 < var0.vertexCount()) {
         int[] var9 = var7;
         int var10 = var7.length;
         int var11 = 0;

         boolean var10000;
         label37: {
            while (true) {
               if (var11 < var10) {
                  int var12 = var9[var11];
                  var10000 = false;
                  if (var3 < 1L) {
                     break label37;
                  }

                  KnifeHelper_V.i var13 = var0.B[var8 + var12];
                  if (false) {
                     break;
                  }

                  var2.method_56824(var1, var13.x(), var13.y(), var13.z())
                     .method_39415(-1)
                     .method_22913((var13.x() + var13.z() * 0.5F) * 4.0F, var13.y() * 4.0F)
                     .method_22922(class_4608.field_21444)
                     .method_60803(var5)
                     .method_60831(var1, var13.nx(), var13.ny(), var13.nz());
                  var11++;
                  if (true) {
                     continue;
                  }
               }

               if (var3 >= 0L) {
                  var8 += 3;
               }
               break;
            }

            var10000 = false;
         }

         if (var10000) {
            break;
         }
      }
   }
   static {
      long var7 = 129123742243608L;
      String[] var5 = new String[6];
      int var3 = 0;
      String var2 = "ËSOr\u0016Ö\nÀ\u0095¤\u008cè¨ |ø;\u0007bÁ¢©\u0087)S\b\u008aqÖ\nbkõ\\";
      int var4 = "ËSOr\u0016Ö\nÀ\u0095¤\u008cè¨ |ø;\u0007bÁ¢©\u0087)S\b\u008aqÖ\nbkõ\\".length();
      char var1 = 6;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var10, var10 + var1);
         int var10001 = -1;

         while (true) {
            char[] var23;
            label47: {
               char[] var14 = var10000.toCharArray();
               int var10003 = var14.length;
               int var6 = 0;
               var23 = var14;
               int _vf_len_1 = var10003;
               char[] var31;
               int var10004;
               if (var10003 <= 1) {
                  var31 = var14;
                  var10004 = var6;
               } else {
                  var23 = var14;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var31 = var14;
                  var10004 = var6;
               }

               while (true) {
                  var31[var10004] = (char)(var31[var10004] ^ switch (var6 % 7) {
                     case 0 -> 114;
                     case 1 -> 8;
                     case 2 -> 28;
                     case 3 -> 98;
                     case 4 -> 66;
                     case 5 -> 75;
                     default -> 120;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var31 = var23;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var31 = var23;
                     var10004 = var6;
                  }
               }
            }

            String var38 = new String(var23).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var38;
                  if ((var10 += var1) >= var4) {
                     b = var5;
                     c = new String[6];
                     R = new int[]{0, 1, 2, 2};
                     a = new int[]{2, 1, 0, 0};
                     y = new Vector3f(-0.29F, 0.52F, 0.8F).normalize();
                     String[] var12 = new String[3];
                     int var39 = 154531530 + 29745;
                     int var42 = 154531530 + 5728;
                     int var45 = (int)var7;
                     var12[0] = "katana";
                     int var40 = 154531530 + 29748;
                     var42 = 154531530 + 28657;
                     var45 = (int)var7;
                     var12[1] = "greatsword";
                     int var41 = 154531530 + 29749;
                     var42 = 154531530 + 3487;
                     var45 = (int)var7;
                     var12[2] = "scythe";
                     p = var12;
                     t = new KnifePipeline3.r[]{KnifePipeline3.r.H, KnifePipeline3.r.X, KnifePipeline3.r.g};
                     x = new int[][]{{-1647361, -6521857}, {-2300686, -9470048}, {-1585921, -6005505}, {-5192, -22195}};
                     break label52;
                  }

                  var1 = var2.charAt(var10);
                  break;
               default:
                  var5[var3++] = var38;
                  if ((var10 += var1) < var4) {
                     var1 = var2.charAt(var10);
                     continue label52;
                  }

                  var2 = "\u0080T0ÅS\u0093\u0004\u0004¯\u0011p";
                  var4 = "\u0080T0ÅS\u0093\u0004\u0004¯\u0011p".length();
                  var1 = 6;
                  var10 = -1;
            }

            var10000 = var2.substring(++var10, var10 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -19993) & 65535;
      if (c[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 165;
            case 1 -> 176;
            case 2 -> 150;
            case 3 -> 122;
            case 4 -> 220;
            case 5 -> 215;
            case 6 -> 203;
            case 7 -> 162;
            case 8 -> 249;
            case 9 -> 254;
            case 10 -> 159;
            case 11 -> 236;
            case 12 -> 227;
            case 13 -> 151;
            case 14 -> 196;
            case 15 -> 246;
            case 16 -> 185;
            case 17 -> 229;
            case 18 -> 214;
            case 19 -> 81;
            case 20 -> 53;
            case 21 -> 218;
            case 22 -> 96;
            case 23 -> 188;
            case 24 -> 58;
            case 25 -> 179;
            case 26 -> 114;
            case 27 -> 250;
            case 28 -> 235;
            case 29 -> 71;
            case 30 -> 17;
            case 31 -> 25;
            case 32 -> 41;
            case 33 -> 255;
            case 34 -> 164;
            case 35 -> 33;
            case 36 -> 34;
            case 37 -> 60;
            case 38 -> 70;
            case 39 -> 172;
            case 40 -> 24;
            case 41 -> 189;
            case 42 -> 10;
            case 43 -> 63;
            case 44 -> 62;
            case 45 -> 35;
            case 46 -> 105;
            case 47 -> 29;
            case 48 -> 183;
            case 49 -> 194;
            case 50 -> 224;
            case 51 -> 57;
            case 52 -> 125;
            case 53 -> 54;
            case 54 -> 168;
            case 55 -> 46;
            case 56 -> 212;
            case 57 -> 56;
            case 58 -> 207;
            case 59 -> 82;
            case 60 -> 245;
            case 61 -> 160;
            case 62 -> 8;
            case 63 -> 106;
            case 64 -> 90;
            case 65 -> 180;
            case 66 -> 143;
            case 67 -> 210;
            case 68 -> 83;
            case 69 -> 79;
            case 70 -> 30;
            case 71 -> 111;
            case 72 -> 101;
            case 73 -> 247;
            case 74 -> 174;
            case 75 -> 113;
            case 76 -> 163;
            case 77 -> 240;
            case 78 -> 65;
            case 79 -> 205;
            case 80 -> 149;
            case 81 -> 38;
            case 82 -> 99;
            case 83 -> 37;
            case 84 -> 15;
            case 85 -> 148;
            case 86 -> 109;
            case 87 -> 239;
            case 88 -> 175;
            case 89 -> 238;
            case 90 -> 9;
            case 91 -> 91;
            case 92 -> 27;
            case 93 -> 169;
            case 94 -> 51;
            case 95 -> 6;
            case 96 -> 223;
            case 97 -> 192;
            case 98 -> 86;
            case 99 -> 43;
            case 100 -> 88;
            case 101 -> 136;
            case 102 -> 5;
            case 103 -> 92;
            case 104 -> 28;
            case 105 -> 171;
            case 106 -> 52;
            case 107 -> 64;
            case 108 -> 12;
            case 109 -> 36;
            case 110 -> 103;
            case 111 -> 155;
            case 112 -> 59;
            case 113 -> 216;
            case 114 -> 152;
            case 115 -> 252;
            case 116 -> 85;
            case 117 -> 244;
            case 118 -> 190;
            case 119 -> 156;
            case 120 -> 73;
            case 121 -> 209;
            case 122 -> 89;
            case 123 -> 146;
            case 124 -> 217;
            case 125 -> 78;
            case 126 -> 133;
            case 127 -> 248;
            case 128 -> 42;
            case 129 -> 128;
            case 130 -> 119;
            case 131 -> 154;
            case 132 -> 120;
            case 133 -> 161;
            case 134 -> 13;
            case 135 -> 237;
            case 136 -> 142;
            case 137 -> 16;
            case 138 -> 233;
            case 139 -> 173;
            case 140 -> 61;
            case 141 -> 178;
            case 142 -> 20;
            case 143 -> 44;
            case 144 -> 231;
            case 145 -> 100;
            case 146 -> 197;
            case 147 -> 66;
            case 148 -> 131;
            case 149 -> 230;
            case 150 -> 75;
            case 151 -> 74;
            case 152 -> 45;
            case 153 -> 145;
            case 154 -> 49;
            case 155 -> 93;
            case 156 -> 222;
            case 157 -> 126;
            case 158 -> 198;
            case 159 -> 208;
            case 160 -> 232;
            case 161 -> 7;
            case 162 -> 108;
            case 163 -> 84;
            case 164 -> 170;
            case 165 -> 127;
            case 166 -> 225;
            case 167 -> 202;
            case 168 -> 140;
            case 169 -> 104;
            case 170 -> 39;
            case 171 -> 144;
            case 172 -> 67;
            case 173 -> 87;
            case 174 -> 138;
            case 175 -> 50;
            case 176 -> 4;
            case 177 -> 234;
            case 178 -> 206;
            case 179 -> 18;
            case 180 -> 22;
            case 181 -> 193;
            case 182 -> 137;
            case 183 -> 139;
            case 184 -> 253;
            case 185 -> 167;
            case 186 -> 130;
            case 187 -> 184;
            case 188 -> 47;
            case 189 -> 213;
            case 190 -> 76;
            case 191 -> 102;
            case 192 -> 200;
            case 193 -> 3;
            case 194 -> 14;
            case 195 -> 19;
            case 196 -> 69;
            case 197 -> 219;
            case 198 -> 132;
            case 199 -> 77;
            case 200 -> 141;
            case 201 -> 211;
            case 202 -> 124;
            case 203 -> 110;
            case 204 -> 135;
            case 205 -> 1;
            case 206 -> 182;
            case 207 -> 121;
            case 208 -> 157;
            case 209 -> 221;
            case 210 -> 2;
            case 211 -> 199;
            case 212 -> 68;
            case 213 -> 123;
            case 214 -> 181;
            case 215 -> 242;
            case 216 -> 32;
            case 217 -> 166;
            case 218 -> 147;
            case 219 -> 186;
            case 220 -> 11;
            case 221 -> 134;
            case 222 -> 177;
            case 223 -> 21;
            case 224 -> 31;
            case 225 -> 117;
            case 226 -> 94;
            case 227 -> 80;
            case 228 -> 243;
            case 229 -> 112;
            case 230 -> 228;
            case 231 -> 48;
            case 232 -> 23;
            case 233 -> 72;
            case 234 -> 107;
            case 235 -> 201;
            case 236 -> 241;
            case 237 -> 26;
            case 238 -> 40;
            case 239 -> 98;
            case 240 -> 95;
            case 241 -> 116;
            case 242 -> 153;
            case 243 -> 129;
            case 244 -> 55;
            case 245 -> 195;
            case 246 -> 158;
            case 247 -> 191;
            case 248 -> 187;
            case 249 -> 251;
            case 250 -> 226;
            case 251 -> 118;
            case 252 -> 0;
            case 253 -> 204;
            case 254 -> 97;
            default -> 115;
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

   private static record Inner_b(KnifeHelper_V J, int t, Vector3f A, Vector3f Y, Vector3f E, float I, int T) implements dev.purxiy.core.render.RenderListener_H {
      public void render(class_4665 var1, class_4588 var2) {
         Vector3f var3 = new Vector3f();
         Vector3f var4 = new Vector3f();
         int[] var5 = var1.method_23761().determinant3x3() < 0.0F ? KnifeKatana.a : KnifeKatana.R;
         float var6 = (float)(this.T >> 16 & 0xFF) / 255.0F;
         float var7 = (float)(this.T >> 8 & 0xFF) / 255.0F;
         float var8 = (float)(this.T & 0xFF) / 255.0F;
         boolean var9 = !Float.isNaN(this.I);
         float var10 = this.E.length();
         float var11 = 1.0F / Math.max(1.0E-4F, this.E.lengthSquared());

         for (int var12 = 0; var12 < this.J.vertexCount(); var12 += 3) {
            for (int var16 : var5) {
               KnifeHelper_V.i var17 = this.J.B[var12 + var16];
               var1.method_56821(var4.set(var17.nx(), var17.ny(), var17.nz()), var3);
               float var18 = (float)Math.pow((double)Math.max(0.0F, Math.abs(var3.dot(this.A))), 36.0) * var17.metal() * 0.42F;
               float var19 = 0.0F;
               if (var9 && var17.metal() > 0.5F) {
                  float var20 = ((var17.x() - this.Y.x) * this.E.x + (var17.y() - this.Y.y) * this.E.y + (var17.z() - this.Y.z) * this.E.z) * var11;
                  float var21 = (var20 - this.I) * var10 / 0.045F;
                  var19 = (float)Math.exp((double)(-var21 * var21)) * 0.85F;
               }

               int var24 = var17.color();
               int var25 = Math.min(255, (var24 >> 16 & 0xFF) + (int)(var18 * 225.0F + var19 * 255.0F * var6));
               int var22 = Math.min(255, (var24 >> 8 & 0xFF) + (int)(var18 * 238.0F + var19 * 255.0F * var7));
               int var23 = Math.min(255, (var24 & 0xFF) + (int)(var18 * 255.0F + var19 * 255.0F * var8));
               var2.method_56824(var1, var17.x(), var17.y(), var17.z())
                  .method_1336(var25, var22, var23, 255)
                  .method_22913(var17.u(), var17.v())
                  .method_22922(class_4608.field_21444)
                  .method_60803(var19 > 0.05F ? 15728880 : this.t)
                  .method_60831(var1, var17.nx(), var17.ny(), var17.nz());
            }
         }
      }

      public KnifeHelper_V mesh() {
         return this.J;
      }

      public int light() {
         return this.t;
      }

      public Vector3f sheen() {
         return this.A;
      }

      public Vector3f start() {
         return this.Y;
      }

      public Vector3f along() {
         return this.E;
      }

      public float glint() {
         return this.I;
      }

      public int glow() {
         return this.T;
      }
   }

   static record r(int c, class_1792 B) implements KnifeListener_H {
      private static final String[] a;
      private static final String[] b;

      @Override
      public String sheet() {
         return KnifeKatana.p[this.c];
      }

      @Override
      public Object identity() {
         return this;
      }

      @Override
      public void submit(class_4587 var1, class_11659 var2, int var3, boolean var4, float var5) {
         long var6 = 62197367904421L;
         long var10001 = var6 ^ 90733956475783L;
         int var8 = (int)((var6 ^ 90733956475783L) >>> 48);
         int var9 = (int)((var6 ^ 90733956475783L) << 16 >>> 48);
         int var10 = (int)(var10001 << 32 >>> 32);
         KnifeModule var11 = KnifeSounds3.Z;
         KnifeHelper_V var12 = KnifeISO88591.get(this.c, var11.F.get()).blade();
         Vector3f var13 = new Vector3f();
         Vector3f var14 = new Vector3f();
         KnifeISO88591.blade(this.c, var13, var14);
         var2.method_73483(
            var1,
            class_12249.method_75982(KnifeHelper_K.atlas(null)),
            new KnifeKatana.Inner_b(var12, var3, KnifeKatana.y, var13, var14.sub(var13), var5 < 0.0F ? Float.NaN : var5, KnifeKatana.x[KnifeKatana.q((char)var8, (short)var9, var10)][0])
         );
         if (var4) {
            var2.method_73483(var1, class_12249.method_75997(), (var2x, var3x) -> {
               long var4x = 84947457649466L;
               long var6x = var4x ^ 106684376004603L;
               KnifeKatana.V(var12, var2x, var3x, var6x, var3);
            });
         }
      }

      @Override
      public void blade(Vector3f var1, Vector3f var2) {
         KnifeISO88591.blade(this.c, var1, var2);
      }

      @Override
      public int light() {
         long var1 = 129239451387681L;
         long var10001 = var1 ^ 34764382598147L;
         int var3 = (int)((var1 ^ 34764382598147L) >>> 48);
         int var4 = (int)((var1 ^ 34764382598147L) << 16 >>> 48);
         int var5 = (int)(var10001 << 32 >>> 32);
         return KnifeKatana.x[KnifeKatana.q((char)var3, (short)var4, var5)][0];
      }

      @Override
      public int deep() {
         long var1 = 62513714138222L;
         long var10001 = var1 ^ 91052409241420L;
         int var3 = (int)((var1 ^ 91052409241420L) >>> 48);
         int var4 = (int)((var1 ^ 91052409241420L) << 16 >>> 48);
         int var5 = (int)(var10001 << 32 >>> 32);
         return KnifeKatana.x[KnifeKatana.q((char)var3, (short)var4, var5)][1];
      }

      @Override
      public KnifePipeline3.r ambient() {
         return KnifeKatana.t[this.c];
      }

      @Override
      public String sounds() {
         long var1 = 83140267032393L;
         String var3;
         if (this.c == 0) {
            int var10000 = 1709808150 + (char)-1867;
            int var10001 = 1709939220 - (char)-12534;
            int var10002 = (int)var1;
            var3 = "blade";
         } else {
            int var4 = 1709808150 + (char)-1870;
            int var5 = -1709939220 - -((char)-21660);
            int var6 = (int)var1;
            var3 = "heavy";
         }

         return var3;
      }

      @Override
      public float volume() {
         return KnifeSounds3.Z.w.get().floatValue();
      }

      @Override
      public boolean soundOn(boolean var1) {
         long var2 = 83293763333539L;
         KnifeModule var4 = KnifeSounds3.Z;
         boolean var10000;
         if (var1) {
            int var10001 = -1462610130 - -((char)-5899);
            int var10002 = -1462610130 - -((char)-17075);
            int var10003 = (int)var2;
            var10000 = !var4.B.is("Sword");
         } else {
            var10000 = var4.H.enabled();
         }

         return var10000;
      }

      @Override
      public boolean slashFx() {
         return KnifeSounds3.Z.c.enabled();
      }

      @Override
      public boolean hitFx() {
         return KnifeSounds3.Z.n.enabled();
      }

      @Override
      public boolean ambientFx() {
         return KnifeSounds3.Z.t.enabled();
      }

      @Override
      public float fov() {
         return KnifeSounds3.Z.P.get().floatValue();
      }

      @Override
      public float tempo() {
         return KnifeSounds3.Z.C.get().floatValue();
      }

      @Override
      public boolean draws() {
         return KnifeSounds3.Z.R.enabled();
      }

      @Override
      public float idleEvery() {
         KnifeModule var1 = KnifeSounds3.Z;
         return var1.p.enabled() ? var1.A.get().floatValue() : 0.0F;
      }

      @Override
      public boolean flows() {
         return KnifeSounds3.Z.r.enabled();
      }

      @Override
      public float flowPause() {
         return KnifeSounds3.Z.q.get().floatValue();
      }

      @Override
      public float flowTempo() {
         return KnifeSounds3.Z.x.get().floatValue();
      }

      @Override
      public boolean airCuts() {
         return KnifeSounds3.Z.D.enabled();
      }

      public int model() {
         return this.c;
      }

      public class_1792 item() {
         return this.B;
      }
      static {
         _vf_static: {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "Æü\u0081ù\u001b\u0005hM\u0006\u009b9\u0005\u0094vÒÆ¿";
         int var4 = "Æü\u0081ù\u001b\u0005hM\u0006\u009b9\u0005\u0094vÒÆ¿".length();
         char var1 = 5;
         int var0 = -1;

         while (true) {
            char[] var16;
            label38: {
               char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var16 = var10001;
               int var10 = var10003;
               char[] var23;
               int var10004;
               if (var10003 <= 1) {
                  var23 = var10001;
                  var10004 = var6;
               } else {
                  var16 = var10001;
                  var10 = var10003;
                  if (var10003 <= var6) {
                     break label38;
                  }

                  var23 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                     case 0 -> 72;
                     case 1 -> 117;
                     case 2 -> 6;
                     case 3 -> 35;
                     case 4 -> 13;
                     case 5 -> 70;
                     default -> 116;
                  });
                  var6++;
                  if (var10 == 0) {
                     var10004 = var10;
                     var23 = var16;
                  } else {
                     if (var10 <= var6) {
                        break;
                     }

                     var23 = var16;
                     var10004 = var6;
                  }
               }
            }

            String var30 = new String(var16).intern();
            byte var14 = -1;
            var5[var3++] = var30;
            if ((var0 += var1) >= var4) {
               a = var5;
               b = new String[3];
               break _vf_static;
            }

            var1 = var2.charAt(var0);
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -21120) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 187;
               case 1 -> 47;
               case 2 -> 31;
               case 3 -> 118;
               case 4 -> 252;
               case 5 -> 140;
               case 6 -> 28;
               case 7 -> 13;
               case 8 -> 169;
               case 9 -> 27;
               case 10 -> 255;
               case 11 -> 211;
               case 12 -> 167;
               case 13 -> 177;
               case 14 -> 119;
               case 15 -> 1;
               case 16 -> 153;
               case 17 -> 100;
               case 18 -> 192;
               case 19 -> 106;
               case 20 -> 67;
               case 21 -> 10;
               case 22 -> 222;
               case 23 -> 136;
               case 24 -> 235;
               case 25 -> 131;
               case 26 -> 73;
               case 27 -> 88;
               case 28 -> 128;
               case 29 -> 25;
               case 30 -> 37;
               case 31 -> 123;
               case 32 -> 209;
               case 33 -> 64;
               case 34 -> 103;
               case 35 -> 65;
               case 36 -> 141;
               case 37 -> 171;
               case 38 -> 229;
               case 39 -> 84;
               case 40 -> 32;
               case 41 -> 210;
               case 42 -> 18;
               case 43 -> 225;
               case 44 -> 41;
               case 45 -> 226;
               case 46 -> 94;
               case 47 -> 116;
               case 48 -> 71;
               case 49 -> 139;
               case 50 -> 121;
               case 51 -> 179;
               case 52 -> 39;
               case 53 -> 111;
               case 54 -> 247;
               case 55 -> 197;
               case 56 -> 63;
               case 57 -> 86;
               case 58 -> 51;
               case 59 -> 127;
               case 60 -> 224;
               case 61 -> 72;
               case 62 -> 36;
               case 63 -> 81;
               case 64 -> 154;
               case 65 -> 218;
               case 66 -> 253;
               case 67 -> 220;
               case 68 -> 254;
               case 69 -> 54;
               case 70 -> 188;
               case 71 -> 6;
               case 72 -> 130;
               case 73 -> 233;
               case 74 -> 58;
               case 75 -> 24;
               case 76 -> 38;
               case 77 -> 126;
               case 78 -> 45;
               case 79 -> 145;
               case 80 -> 49;
               case 81 -> 29;
               case 82 -> 149;
               case 83 -> 216;
               case 84 -> 155;
               case 85 -> 69;
               case 86 -> 182;
               case 87 -> 105;
               case 88 -> 157;
               case 89 -> 56;
               case 90 -> 240;
               case 91 -> 174;
               case 92 -> 194;
               case 93 -> 230;
               case 94 -> 99;
               case 95 -> 199;
               case 96 -> 135;
               case 97 -> 196;
               case 98 -> 124;
               case 99 -> 14;
               case 100 -> 122;
               case 101 -> 48;
               case 102 -> 114;
               case 103 -> 96;
               case 104 -> 163;
               case 105 -> 208;
               case 106 -> 30;
               case 107 -> 186;
               case 108 -> 232;
               case 109 -> 109;
               case 110 -> 189;
               case 111 -> 79;
               case 112 -> 166;
               case 113 -> 90;
               case 114 -> 214;
               case 115 -> 217;
               case 116 -> 35;
               case 117 -> 102;
               case 118 -> 244;
               case 119 -> 16;
               case 120 -> 82;
               case 121 -> 183;
               case 122 -> 50;
               case 123 -> 2;
               case 124 -> 146;
               case 125 -> 42;
               case 126 -> 21;
               case 127 -> 241;
               case 128 -> 191;
               case 129 -> 125;
               case 130 -> 156;
               case 131 -> 85;
               case 132 -> 76;
               case 133 -> 93;
               case 134 -> 9;
               case 135 -> 144;
               case 136 -> 180;
               case 137 -> 142;
               case 138 -> 236;
               case 139 -> 143;
               case 140 -> 150;
               case 141 -> 206;
               case 142 -> 251;
               case 143 -> 165;
               case 144 -> 98;
               case 145 -> 173;
               case 146 -> 246;
               case 147 -> 15;
               case 148 -> 249;
               case 149 -> 175;
               case 150 -> 110;
               case 151 -> 26;
               case 152 -> 68;
               case 153 -> 108;
               case 154 -> 8;
               case 155 -> 134;
               case 156 -> 243;
               case 157 -> 168;
               case 158 -> 178;
               case 159 -> 227;
               case 160 -> 138;
               case 161 -> 164;
               case 162 -> 92;
               case 163 -> 62;
               case 164 -> 223;
               case 165 -> 57;
               case 166 -> 159;
               case 167 -> 219;
               case 168 -> 158;
               case 169 -> 3;
               case 170 -> 161;
               case 171 -> 77;
               case 172 -> 83;
               case 173 -> 203;
               case 174 -> 198;
               case 175 -> 7;
               case 176 -> 43;
               case 177 -> 95;
               case 178 -> 120;
               case 179 -> 200;
               case 180 -> 162;
               case 181 -> 55;
               case 182 -> 185;
               case 183 -> 132;
               case 184 -> 97;
               case 185 -> 52;
               case 186 -> 11;
               case 187 -> 101;
               case 188 -> 87;
               case 189 -> 115;
               case 190 -> 75;
               case 191 -> 4;
               case 192 -> 148;
               case 193 -> 172;
               case 194 -> 202;
               case 195 -> 176;
               case 196 -> 221;
               case 197 -> 117;
               case 198 -> 44;
               case 199 -> 33;
               case 200 -> 22;
               case 201 -> 70;
               case 202 -> 181;
               case 203 -> 151;
               case 204 -> 205;
               case 205 -> 231;
               case 206 -> 228;
               case 207 -> 113;
               case 208 -> 80;
               case 209 -> 237;
               case 210 -> 89;
               case 211 -> 107;
               case 212 -> 242;
               case 213 -> 19;
               case 214 -> 112;
               case 215 -> 5;
               case 216 -> 207;
               case 217 -> 137;
               case 218 -> 184;
               case 219 -> 20;
               case 220 -> 133;
               case 221 -> 160;
               case 222 -> 104;
               case 223 -> 91;
               case 224 -> 34;
               case 225 -> 245;
               case 226 -> 53;
               case 227 -> 129;
               case 228 -> 78;
               case 229 -> 193;
               case 230 -> 250;
               case 231 -> 17;
               case 232 -> 23;
               case 233 -> 213;
               case 234 -> 59;
               case 235 -> 204;
               case 236 -> 212;
               case 237 -> 238;
               case 238 -> 46;
               case 239 -> 61;
               case 240 -> 239;
               case 241 -> 170;
               case 242 -> 152;
               case 243 -> 248;
               case 244 -> 201;
               case 245 -> 60;
               case 246 -> 12;
               case 247 -> 74;
               case 248 -> 234;
               case 249 -> 147;
               case 250 -> 195;
               case 251 -> 40;
               case 252 -> 66;
               case 253 -> 0;
               case 254 -> 215;
               default -> 190;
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
}
