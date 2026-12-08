package dev.purxiy.features.mount;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1101;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_1113.class_1114;

public final class MountSounds {
   private static final List<MountSounds.v> y;
   private static MountSounds.v M;
   private static MountSounds.v O;
   private static MountSounds.v l;
   private static class_638 r;
   private static String L;
   private static MountVehicles.w z;
   private static float b;
   private static float s;
   private static float w;
   private static int d;
   private static int U;
   private static int Y;
   private static int N;
   private static int I;
   private static int R;
   private static boolean G;
   private static boolean j;
   private static final String[] a;
   private static final String[] c;
   private static final long[] e;
   private static final Integer[] f;

   private MountSounds() {
   }

   private static class_3414 G(long var0, String var2) {
      return class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("mounts." + var2));
   }

   private static String p(String var0) {
      return z.engine() + "_" + var0;
   }

   public static void start(MountVehicles.w var0) {
      long var1 = 20365310275460L;
      long var3 = var1 ^ 49791204147480L;
      long var5 = var1 ^ 7030923777236L;
      long var7 = var1 ^ 132671819149595L;
      stop();
      class_310 var9 = class_310.method_1551();
      z = var0;
      if (Y(var5, var9)) {
         r = var9.field_1687;
         G = true;
         L = var0.id();
         I(G(var7, p("start")), var3, 1.0F, 0.95F);
      }
   }

   public static void tick(class_310 var0, boolean var1, MountVehicles.w var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9) {
      long var10 = 136325482300832L;
      long var12 = (var10 ^ 124011465606588L) >>> 32;
      int var14 = (int)((var10 ^ 124011465606588L) << 32 >>> 32);
      long var15 = var10 ^ 74981537917756L;
      long var17 = var10 ^ 122166440967920L;
      long var19 = var10 ^ 105432592346323L;
      long var21 = var10 ^ 19598007147327L;
      if (var1 && Y(var17, var0)) {
         if (r != var0.field_1687 || !L.equals(var2.id())) {
            stop();
            r = var0.field_1687;
            L = var2.id();
         }

         z = var2;
         G = true;
         Y++;
         if (d > 0) {
            d--;
         }

         if (U > 0) {
            U--;
         }

         b = b + (c(var3) - b) * 0.27F;
         s = s + (c(var4) - s) * 0.34F;
         float var23 = dev.purxiy.features.mount.MountDrawn.K.i.floatValue();
         float var24 = var2.hasEngine() ? n((var5 - 0.38F) / 0.62F) : c(var5 * 1.35F);
         y.removeIf(var3x -> {
            boolean var4x = false;
            if (var19 > 0L) {
               label40: {
                  int var10000x = ((var3x.method_4793()) ? 1 : 0);
                  if (var19 > 1L) {
                     if (var10000x != 0) {
                        break label40;
                     }

                     var10000x = Y;
                  }

                  if (var19 >= 1L) {
                     var10000x -= var3x.J;
                  }

                  short var10001x = 2633;
                  if (var19 > 0L) {
                     long var10002x = 7932884679246151473L ^ var19;
                     if (var10000x <= 10) {
                        return false;
                     }

                     var10000x = ((var0.method_1483().method_4877(var3x)) ? 1 : 0);
                     var10001x = 0;
                  }

                  if (var10001x != 0) {
                     return var10000x != 0;
                  }

                  if (var10000x != 0) {
                     return false;
                  }
               }

               var3x.finish(var0);
            }

            return true;
         });
         if (!var2.hasEngine()) {
            int var36 = 1074642930 - 6640;
            int var40 = 1074642930 - 7272;
            int var44 = (int)var10;
            M = t(var12, var0, var14, M, G(var21, p("roll")));
            var36 = 1074642930 - 6639;
            var40 = -1074642930 - -7721;
            var44 = (int)var10;
            O = t(var12, var0, var14, O, G(var21, p("pedal")));
            float var33 = c(var7 / 5.6F);
            M.target(var33 * 0.75F * var23 * var24, 0.85F + var33 * 0.3F);
            O.target((var4 > 0.1F ? var33 : 0.0F) * 0.65F * var23 * var24, 0.8F + var33 * 0.5F);
         } else {
            M = t(var12, var0, var14, M, G(var21, p("idle")));
            O = t(var12, var0, var14, O, G(var21, p("low")));
            l = t(var12, var0, var14, l, G(var21, p("high")));
            float var25 = 0.42F + 0.58F * s;
            float var26 = 1.0F - n(b / 0.34F);
            float var27 = n(b / 0.28F) * (1.0F - n((b - 0.52F) / 0.34F));
            float var28 = n((b - 0.46F) / 0.42F);
            float var29 = 0.82F + b * 1.1F;
            float var30 = 0.72F + b * 1.0F;
            float var31 = 0.68F + b * 0.62F;
            M.target(0.85F * var26 * var23 * var24, var29);
            float var32 = U > 4 ? 0.55F : 1.0F;
            O.target(0.92F * var27 * var25 * var23 * var24 * var32, var30);
            l.target(1.0F * var28 * var25 * var23 * var24 * var32, var31);
            if ((var4 > 0.65F || var8 > 0.6F) && b > 0.35F) {
               j = true;
            }

            if (j && var4 < 0.28F && var8 < 0.25F) {
               if (b > 0.25F && d == 0) {
                  I(G(var21, p("pop")), var15, 0.93F + b * 0.13F, 0.46F + b * 0.16F);
                  d = 18;
               }

               j = false;
            }

            w = var8;
         }
      } else {
         stop();
      }
   }

   public static void shift() {
      long var0 = 97743257407549L;
      long var2 = var0 ^ 113425258643105L;
      long var4 = var0 ^ 55843627224738L;
      if (G && U <= 0 && z != null && z.hasEngine()) {
         U = 8;
         I(G(var4, p("shift")), var2, 0.98F + b * 0.06F, 0.85F);
      }
   }

   public static void stunt(MountVehicles.w var0) {
   }

   public static void horn() {
      long var0 = 91279887552671L;
      long var2 = var0 ^ 119612714335747L;
      long var4 = var0 ^ 62858909355520L;
      if (z == null) {
         z = MountSounds2.spec();
      }

      if (G) {
         I(G(var4, p("horn")), var2, 1.0F, 0.9F);
      }
   }

   public static void stop() {
      class_310 var0 = class_310.method_1551();
      G = false;
      N++;
      if (M != null) {
         M.finish(var0);
      }

      if (O != null) {
         O.finish(var0);
      }

      if (l != null) {
         l.finish(var0);
      }

      for (MountSounds.v var2 : y) {
         var2.finish(var0);
      }

      y.clear();
      l = null;
      O = null;
      M = null;
      r = null;
      L = "";
      w = 0.0F;
      s = 0.0F;
      b = 0.0F;
      R = 0;
      I = 0;
      Y = 0;
      U = 0;
      d = 0;
      j = false;
   }

   private static boolean Y(long var0, class_310 var2) {
      boolean var3 = false;
      Object var10000 = dev.purxiy.features.mount.MountDrawn.K;
      boolean var10001 = false;
      if (var0 >= 0L) {
         if (true) {
            if (!dev.purxiy.features.mount.MountDrawn.K.enabled()) {
               return false;
            }

            var10000 = dev.purxiy.features.mount.MountDrawn.K;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (!((MountModule)var10000).d.enabled()) {
            return false;
         }

         var10000 = dev.purxiy.features.mount.MountDrawn.K.i.get();
      }

      if ((Double)var10000 > 0.0) {
         var10000 = var2;
         var10001 = false;
         if (var0 >= 0L) {
            if (true) {
               if (var2.field_1724 == null) {
                  return false;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var0 > 0L) {
            if (!var10001) {
               if (((class_310)var10000).field_1687 == null) {
                  return false;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var0 >= 0L) {
            if (!var10001) {
               if (!((class_310)var10000).field_1724.method_5805()) {
                  return false;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var0 > 0L) {
            if (!var10001) {
               if (((class_310)var10000).method_1493()) {
                  return false;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var0 >= 0L) {
            if (!var10001) {
               if (((class_310)var10000).field_1755 != null) {
                  return false;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (((class_310)var10000).method_18506() != null) {
               return false;
            }

            var10000 = var2;
         }

         if (((class_310)var10000).method_1569() && var2.field_1690.method_71978(class_3419.field_15248) > 0.0F) {
            return true;
         }
      }

      return false;
   }

   private static MountSounds.v t(long var0, class_310 var2, int var3, MountSounds.v var4, class_3414 var5) {
      MountSounds.v var10000;
      boolean var10001;
      label45: {
         label44: {
            long var6 = var0 << 32 | (long)var3 << 32 >>> 32;
            boolean var8 = false;
            label43:
            if (var4 != null) {
               var10000 = var4;
               var10001 = false;
               if (var3 <= 0) {
                  break label45;
               }

               if (false) {
                  break label44;
               }

               int var10 = ((var4.method_4793()) ? 1 : 0);
               if (var0 > 1L) {
                  if (var10 != 0) {
                     break label43;
                  }

                  var10 = Y;
               }

               if (var0 >= 1L) {
                  var10 -= var4.J;
               }

               if (var10 < a(3821, 646622244011643643L ^ var6) || var2.method_1483().method_4877(var4)) {
                  return var4;
               }
            }

            var10000 = var4;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000 != null) {
            var4.finish(var2);
         }

         var10000 = new MountSounds.v(var5, true, 0.0F, 1.0F);
      }

      MountSounds.v var9 = var10000;
      var2.method_1483().method_4873(var9);
      return var9;
   }

   private static void I(class_3414 var0, long var1, float var3, float var4) {
      long var5 = var1 ^ 47476178392524L;
      class_310 var8 = class_310.method_1551();
      boolean var7 = false;
      boolean var10000 = Y(var5, var8);
      if (!var7) {
         if (!var10000) {
            return;
         }

         var10000 = G;
      }

      if (var10000 && r == var8.field_1687) {
         MountSounds.v var9 = new MountSounds.v(var0, false, var4 * dev.purxiy.features.mount.MountDrawn.K.i.floatValue(), var3);
         y.add(var9);
         var8.method_1483().method_4873(var9);
      }
   }

   private static float c(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   private static float n(float var0) {
      var0 = c(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }
   static {
      String[] var13 = new String[10];
      int var11 = 0;
      String var10 = "\u0016\u0089\u0084\u0019#\u0005gT¢)î\u0005-Ù\u00853¾\u0004ÙõQð\u0004¹\r\u000f-\u0004½I\u009ae\u0003=Q\u000b\u0007Hè\u0086Qõ\u0094Ð";
      int var12 = "\u0016\u0089\u0084\u0019#\u0005gT¢)î\u0005-Ù\u00853¾\u0004ÙõQð\u0004¹\r\u000f-\u0004½I\u009ae\u0003=Q\u000b\u0007Hè\u0086Qõ\u0094Ð".length();
      char var9 = 5;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var30;
            label56: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var14 = 0;
               var30 = var19;
               int _vf_len_1 = var10003;
               char[] var38;
               int var10004;
               if (var10003 <= 1) {
                  var38 = var19;
                  var10004 = var14;
               } else {
                  var30 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var38 = var19;
                  var10004 = var14;
               }

               while (true) {
                  var38[var10004] = (char)(var38[var10004] ^ switch (var14 % 7) {
                     case 0 -> 120;
                     case 1 -> 21;
                     case 2 -> 53;
                     case 3 -> 2;
                     case 4 -> 44;
                     case 5 -> 46;
                     default -> 63;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var38 = var30;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var38 = var30;
                     var10004 = var14;
                  }
               }
            }

            String var45 = new String(var30).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var45;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     c = new String[10];
                     long var0 = 83753450705980L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "ð7x.\f*ÆÂúíÅ\u0081÷óÂt";
                     int var5 = "ð7x.\f*ÆÂúíÅ\u0081÷óÂt".length();
                     int var2 = 0;

                     do {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var3++;
                        long var47 = (
                              ((long)var7[0] & 255L) << 56
                                 | ((long)var7[1] & 255L) << 48
                                 | ((long)var7[2] & 255L) << 40
                                 | ((long)var7[3] & 255L) << 32
                                 | ((long)var7[4] & 255L) << 24
                                 | ((long)var7[5] & 255L) << 16
                                 | ((long)var7[6] & 255L) << 8
                                 | (long)var7[7] & 255L
                           )
                           ^ var0;
                        byte var46 = -1;
                        var6[var26] = var47;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[2];
                     y = new ArrayList<>();
                     L = "";
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var45;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "\u0083ëD\u0004ÉG+Å";
                  var12 = "\u0083ëD\u0004ÉG+Å".length();
                  var9 = 3;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -7263) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 219;
            case 1 -> 126;
            case 2 -> 144;
            case 3 -> 153;
            case 4 -> 49;
            case 5 -> 118;
            case 6 -> 239;
            case 7 -> 94;
            case 8 -> 81;
            case 9 -> 52;
            case 10 -> 162;
            case 11 -> 115;
            case 12 -> 214;
            case 13 -> 187;
            case 14 -> 0;
            case 15 -> 148;
            case 16 -> 223;
            case 17 -> 5;
            case 18 -> 42;
            case 19 -> 112;
            case 20 -> 132;
            case 21 -> 142;
            case 22 -> 191;
            case 23 -> 104;
            case 24 -> 6;
            case 25 -> 139;
            case 26 -> 178;
            case 27 -> 173;
            case 28 -> 53;
            case 29 -> 70;
            case 30 -> 73;
            case 31 -> 13;
            case 32 -> 156;
            case 33 -> 212;
            case 34 -> 246;
            case 35 -> 28;
            case 36 -> 161;
            case 37 -> 218;
            case 38 -> 241;
            case 39 -> 207;
            case 40 -> 62;
            case 41 -> 160;
            case 42 -> 113;
            case 43 -> 21;
            case 44 -> 238;
            case 45 -> 185;
            case 46 -> 177;
            case 47 -> 159;
            case 48 -> 150;
            case 49 -> 189;
            case 50 -> 201;
            case 51 -> 133;
            case 52 -> 55;
            case 53 -> 31;
            case 54 -> 210;
            case 55 -> 230;
            case 56 -> 225;
            case 57 -> 41;
            case 58 -> 102;
            case 59 -> 40;
            case 60 -> 136;
            case 61 -> 27;
            case 62 -> 224;
            case 63 -> 120;
            case 64 -> 249;
            case 65 -> 167;
            case 66 -> 105;
            case 67 -> 75;
            case 68 -> 182;
            case 69 -> 152;
            case 70 -> 121;
            case 71 -> 101;
            case 72 -> 215;
            case 73 -> 72;
            case 74 -> 51;
            case 75 -> 10;
            case 76 -> 22;
            case 77 -> 220;
            case 78 -> 232;
            case 79 -> 135;
            case 80 -> 57;
            case 81 -> 211;
            case 82 -> 111;
            case 83 -> 26;
            case 84 -> 82;
            case 85 -> 114;
            case 86 -> 255;
            case 87 -> 213;
            case 88 -> 123;
            case 89 -> 192;
            case 90 -> 60;
            case 91 -> 244;
            case 92 -> 86;
            case 93 -> 18;
            case 94 -> 66;
            case 95 -> 203;
            case 96 -> 37;
            case 97 -> 228;
            case 98 -> 248;
            case 99 -> 106;
            case 100 -> 64;
            case 101 -> 138;
            case 102 -> 100;
            case 103 -> 119;
            case 104 -> 169;
            case 105 -> 143;
            case 106 -> 151;
            case 107 -> 195;
            case 108 -> 183;
            case 109 -> 48;
            case 110 -> 83;
            case 111 -> 196;
            case 112 -> 206;
            case 113 -> 34;
            case 114 -> 234;
            case 115 -> 188;
            case 116 -> 29;
            case 117 -> 20;
            case 118 -> 165;
            case 119 -> 184;
            case 120 -> 80;
            case 121 -> 128;
            case 122 -> 145;
            case 123 -> 108;
            case 124 -> 164;
            case 125 -> 163;
            case 126 -> 9;
            case 127 -> 44;
            case 128 -> 17;
            case 129 -> 226;
            case 130 -> 122;
            case 131 -> 24;
            case 132 -> 200;
            case 133 -> 69;
            case 134 -> 19;
            case 135 -> 15;
            case 136 -> 59;
            case 137 -> 2;
            case 138 -> 170;
            case 139 -> 32;
            case 140 -> 47;
            case 141 -> 149;
            case 142 -> 186;
            case 143 -> 140;
            case 144 -> 7;
            case 145 -> 1;
            case 146 -> 116;
            case 147 -> 193;
            case 148 -> 229;
            case 149 -> 65;
            case 150 -> 45;
            case 151 -> 39;
            case 152 -> 50;
            case 153 -> 199;
            case 154 -> 38;
            case 155 -> 247;
            case 156 -> 68;
            case 157 -> 88;
            case 158 -> 237;
            case 159 -> 4;
            case 160 -> 103;
            case 161 -> 87;
            case 162 -> 92;
            case 163 -> 76;
            case 164 -> 71;
            case 165 -> 235;
            case 166 -> 171;
            case 167 -> 222;
            case 168 -> 129;
            case 169 -> 240;
            case 170 -> 58;
            case 171 -> 251;
            case 172 -> 43;
            case 173 -> 181;
            case 174 -> 216;
            case 175 -> 197;
            case 176 -> 202;
            case 177 -> 180;
            case 178 -> 46;
            case 179 -> 77;
            case 180 -> 146;
            case 181 -> 154;
            case 182 -> 98;
            case 183 -> 109;
            case 184 -> 204;
            case 185 -> 254;
            case 186 -> 30;
            case 187 -> 74;
            case 188 -> 217;
            case 189 -> 130;
            case 190 -> 54;
            case 191 -> 23;
            case 192 -> 242;
            case 193 -> 90;
            case 194 -> 56;
            case 195 -> 233;
            case 196 -> 117;
            case 197 -> 16;
            case 198 -> 250;
            case 199 -> 174;
            case 200 -> 231;
            case 201 -> 84;
            case 202 -> 221;
            case 203 -> 157;
            case 204 -> 61;
            case 205 -> 91;
            case 206 -> 63;
            case 207 -> 175;
            case 208 -> 127;
            case 209 -> 253;
            case 210 -> 245;
            case 211 -> 158;
            case 212 -> 97;
            case 213 -> 78;
            case 214 -> 93;
            case 215 -> 33;
            case 216 -> 209;
            case 217 -> 35;
            case 218 -> 141;
            case 219 -> 208;
            case 220 -> 147;
            case 221 -> 3;
            case 222 -> 25;
            case 223 -> 89;
            case 224 -> 236;
            case 225 -> 137;
            case 226 -> 194;
            case 227 -> 205;
            case 228 -> 107;
            case 229 -> 99;
            case 230 -> 134;
            case 231 -> 125;
            case 232 -> 252;
            case 233 -> 198;
            case 234 -> 95;
            case 235 -> 96;
            case 236 -> 168;
            case 237 -> 155;
            case 238 -> 11;
            case 239 -> 67;
            case 240 -> 176;
            case 241 -> 110;
            case 242 -> 8;
            case 243 -> 243;
            case 244 -> 172;
            case 245 -> 36;
            case 246 -> 179;
            case 247 -> 14;
            case 248 -> 12;
            case 249 -> 85;
            case 250 -> 227;
            case 251 -> 190;
            case 252 -> 166;
            case 253 -> 124;
            case 254 -> 79;
            default -> 131;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23562;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }

   private static final class v extends class_1101 {
      private final class_638 b;
      private final boolean S;
      private final int J;
      private final int R;
      private final float M;
      private float F;
      private float t;
      private int g;
      private int O;

      v(class_3414 var1, boolean var2, float var3, float var4) {
         super(var1, class_3419.field_15248, class_5819.method_43047());

         long var5 = 99976693496366L;
         long var7 = var5 ^ 117854382573885L;

         this.O = 160;
         this.b = dev.purxiy.features.mount.MountSounds.r;
         this.S = var2;
         this.J = dev.purxiy.features.mount.MountSounds.Y;
         this.R = dev.purxiy.features.mount.MountSounds.N;
         float var9 = dev.purxiy.features.mount.MountDrawn.K.i.floatValue();
         this.M = var9 > 0.0F ? var3 / var9 : 0.0F;
         this.field_5446 = var2;
         this.field_5451 = 0;
         this.field_18936 = false;
         this.field_5440 = class_1114.field_5476;
         this.field_5442 = this.F = var3;
         this.field_5441 = this.t = var4;
         this.g(var7, class_310.method_1551());
      }

      void target(float var1, float var2) {
         this.F = Math.max(0.0F, var1);
         this.t = Math.clamp(var2, 0.5F, 2.0F);
      }

      public boolean method_4785() {
         return this.S;
      }

      public boolean method_26273() {
         long var1 = 76906676635837L;
         long var3 = var1 ^ 89140226372589L;
         class_310 var5 = class_310.method_1551();
         return !this.method_4793()
            && dev.purxiy.features.mount.MountSounds.G
            && this.R == dev.purxiy.features.mount.MountSounds.N
            && this.b == var5.field_1687
            && dev.purxiy.features.mount.MountSounds.Y(var3, var5);
      }

      public void method_16896() {
         long var1 = 102822791351502L;
         long var3 = var1 ^ 119133603823581L;
         class_310 var5 = class_310.method_1551();
         this.g++;
         if (this.method_26273() && (this.S || this.g <= this.O)) {
            if (!this.S) {
               this.F = this.M * dev.purxiy.features.mount.MountDrawn.K.i.floatValue();
            }

            this.field_5442 = this.field_5442 + (this.F - this.field_5442) * 0.28F;
            this.field_5441 = this.field_5441 + (this.t - this.field_5441) * 0.34F;
            this.g(var3, var5);
         } else {
            this.finish(var5);
         }
      }

      private void g(long var1, class_310 var3) {
         if (var3.field_1724 != null) {
            class_243 var4 = MountSounds2.renderPosition(1.0F);
            double var5 = Math.toRadians((double)MountSounds2.yaw(1.0F));
            double var7 = 0.9;
            this.field_5439 = var4.field_1352 + Math.sin(var5) * var7;
            this.field_5450 = var4.field_1351 + 0.55;
            this.field_5449 = var4.field_1350 - Math.cos(var5) * var7;
         }
      }

      void finish(class_310 var1) {
         this.method_24876();
         var1.method_1483().method_4870(this);
      }
   }
}
