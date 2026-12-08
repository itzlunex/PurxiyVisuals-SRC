package dev.purxiy.features.weather;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1101;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_1113.class_1114;
import net.minecraft.class_2902.class_2903;

public final class WeatherSounds {
   private static final class_3414 k;
   private static final class_3414 T;
   private static final class_3414 f;
   private static final class_3414 w;
   private static final class_3414 q;
   private static final List<WeatherSounds.y> O;
   private static final List<WeatherSounds.y> Z;
   private static final List<WeatherSounds.j> l;
   private static class_638 s;
   private static WeatherSounds.y x;
   private static WeatherSounds.y V;
   private static String o;
   private static long B;
   private static int Q;
   private static float G;
   private static boolean X;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Long[] d;

   private WeatherSounds() {
   }

   private static class_3414 x(short var0, String var1, long var2) {
      long var4 = (long)var0 << 48 | var2 << 16 >>> 16;
      return class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id(a(-1155513120 + -32478, 1155513120 + (char)-26827, (int)var4) + var1));
   }

   public static void tick(class_310 var0) {
      long var1 = 18005957105502L;
      long var3 = var1 ^ 62257135338323L;
      long var10001 = var1 ^ 128758287123501L;
      int var5 = (int)((var1 ^ 128758287123501L) >>> 32);
      int var6 = (int)((var1 ^ 128758287123501L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 52132564555751L;
      long var10 = var1 ^ 6866691832889L;
      long var12 = var1 ^ 38320001944601L;
      if (!L(var3, var0)) {
         stop();
      } else {
         if (s != var0.field_1687) {
            stop();
            s = var0.field_1687;
            G = X(var5, var0, var6, var7);
         }

         X = true;
         B++;
         String var14 = WeatherPipeline4.K.t.get();
         if (!var14.equals(o)) {
            if (x != null) {
               u(x);
            }

            x = null;
            o = var14;
            m(var0, var12);
         }

         if (B % 5L == 1L) {
            G = G + (X(var5, var0, var6, var7) - G) * 0.3F;
         }

         float var15 = WeatherPipeline4.K.Q.floatValue() * G;
         float var16 = Math.clamp(WeatherPipeline4.K.O.floatValue(), 0.1F, 2.0F);
         float var17 = Math.clamp(WeatherPipeline4.K.B.floatValue(), 0.0F, 2.0F);
         int var28 = -1454221650 - -19735;
         boolean var18 = var14.equals("Rain") && WeatherPipeline4.K.j.enabled();

         class_3414 var19 = switch (var14) {
            case "Snow" -> T;
            case "Fire" -> f;
            default -> k;
         };
         x = N(var0, x, var8, var19);
         int var31 = -1454221650 - -19744;
         float var27;
         if (var14.equals("Snow")) {
            var27 = 0.4F;
         } else {
            int var32 = -1454221650 - -19730;
            var27 = var14.equals("Fire") ? 0.72F : 0.85F;
         }

         float var20 = var27;
         x.target(var15 * var20 * (0.35F + 0.4F * var16), 1.0F);
         float var26 = var15 * (0.045F + var17 * 0.1F + (var18 ? 0.17F : 0.0F));
         V = N(var0, V, var8, w);
         V.target(var26, 0.9F + var17 * 0.05F);
         X(var10, var0, O);
         X(var10, var0, Z);
         if (!var18) {
            m(var0, var12);
         } else {
            for (int var22 = l.size() - 1; var22 >= 0; var22--) {
               WeatherSounds.j var23 = l.get(var22);
               if (B >= var23.P) {
                  l.remove(var22);
                  if (Z.size() < 4) {
                     float var24 = (float)(1.0 / (1.0 + var23.y / 180.0));
                     WeatherSounds.y var25 = new WeatherSounds.y(q, false, WeatherPipeline4.K.Q.floatValue() * var24 * (0.4F + 0.6F * G), 0.9F + (float)Math.random() * 0.13F);
                     Z.add(var25);
                     var0.method_1483().method_4873(var25);
                  }
               }
            }
         }
      }
   }

   public static void thunder(double var0) {
      long var2 = 73053429241860L;
      long var4 = var2 ^ 117158578326537L;
      class_310 var6 = class_310.method_1551();
      if (X && s == var6.field_1687 && L(var4, var6) && WeatherPipeline4.K.j.enabled()) {
         if (WeatherPipeline4.K.t.is("Rain") && Double.isFinite(var0) && l.size() < 6) {
            var0 = Math.max(0.0, var0);
            long var7 = (long)Math.clamp((long)Math.ceil(var0 / 343.0 * 20.0), 1, 80);
            l.add(new WeatherSounds.j(B + var7, var0));
            return;
         }
      }
   }

   public static void stop() {
      if (X || s != null || x != null || V != null || !O.isEmpty() || !Z.isEmpty() || !l.isEmpty()) {
         class_310 var0 = class_310.method_1551();
         X = false;
         Q++;
         if (x != null) {
            x.finish(var0);
         }

         if (V != null) {
            V.finish(var0);
         }

         for (WeatherSounds.y var2 : O) {
            var2.finish(var0);
         }

         for (WeatherSounds.y var4 : Z) {
            var4.finish(var0);
         }

         O.clear();
         Z.clear();
         l.clear();
         V = null;
         x = null;
         s = null;
         o = "";
         B = 0L;
         G = 1.0F;
      }
   }

   public static int ownedVoices() {
      boolean var2x = false;
      return (x != null && !x.method_4793() ? 1 : 0) + (V != null && !V.method_4793() ? 1 : 0) + (int)O.stream().filter(_l_var2x -> {
         boolean var3 = false;
         return !_l_var2x.method_4793();
      }).count() + (int)Z.stream().filter(_l_var2x -> {
         boolean var3 = false;
         return !_l_var2x.method_4793();
      }).count();
   }

   public static int pendingThunder() {
      return l.size();
   }

   private static boolean L(long var0, class_310 var2) {
      boolean var3 = false;
      if (WeatherPipeline4.K.enabled() && WeatherPipeline4.K.x.enabled() && WeatherPipeline4.K.Q.get() > 0.0) {
         class_310 var10000 = var2;
         boolean var10001 = false;
         if (var0 > 0L) {
            if (true) {
               if (var2.field_1687 == null) {
                  return false;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var0 >= 0L) {
            if (!var10001) {
               if (var10000.field_1724 == null) {
                  return false;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var0 > 0L) {
            if (!var10001) {
               if (!var10000.field_1724.method_5805()) {
                  return false;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000.method_1493()) {
               return false;
            }

            var10000 = var2;
         }

         if (var10000.field_1690.method_71978(class_3419.field_15252) > 0.0F) {
            return true;
         }
      }

      return false;
   }

   private static float X(int var0, class_310 var1, int var2, int var3) {
      boolean var6 = false;
      if (var1.field_1724.method_5869()) {
         return 0.035F;
      } else {
         int var7 = var1.field_1724.method_31477();
         int var8 = var1.field_1724.method_31479();
         int var9 = var1.field_1687.method_8624(class_2903.field_13197, var7, var8);
         double var10 = (double)var9 - var1.field_1724.method_23320();
         double var10000 = var10;
         double var10001 = 0.0;
         if (var2 >= 0) {
            if (var10 <= 0.0) {
               return 1.0F;
            }

            var10000 = 0.28;
            var10001 = Math.clamp(1.0 - var10 / 20.0, 0.0, 1.0);
         }

         return (float)(var10000 * var10001);
      }
   }
   private static void m(class_310 var0, long var1) {
      l.clear();
      Iterator var4 = Z.iterator();
      boolean var3 = false;

      label28:
      while (true) {
         Object var10000 = null;
         if (var4.hasNext()) {
            var10000 = var4.next();
         } else {
            var10000 = Z;
            if (var1 > 0L) {
               Z.clear();
               break;
            }
         }

         do {
            WeatherSounds.y var5 = (WeatherSounds.y)var10000;
            if (var1 > 1L) {
               if (var3) {
                  return;
               }

               var5.finish(var0);
            }

            if (!var3) {
               continue label28;
            }

            var10000 = Z;
         } while (var1 <= 0L);

         Z.clear();
         break;
      }
   }

   private static WeatherSounds.y N(class_310 var0, WeatherSounds.y var1, long var2, class_3414 var4) {
      WeatherSounds.y var10000;
      boolean var10001;
      label41: {
         label40: {
            boolean var5 = false;
            label39:
            if (var1 != null) {
               var10000 = var1;
               var10001 = false;
               if (var2 <= 1L) {
                  break label41;
               }

               if (false) {
                  break label40;
               }

               int var7 = ((var1.method_4793()) ? 1 : 0);
               if (var2 >= 1L) {
                  if (var7 != 0) {
                     break label39;
                  }

                  long var8;
                  var7 = (var8 = B - var1.G - a(13950, 2603942432279880873L ^ var2)) == 0L ? 0 : (var8 < 0L ? -1 : 1);
               }

               if (var7 < 0 || var0.method_1483().method_4877(var1)) {
                  return var1;
               }
            }

            var10000 = var1;
         }

         var10001 = false;
      }

      if (!var10001) {
         if (var10000 != null) {
            var1.finish(var0);
         }

         var10000 = new WeatherSounds.y(var4, true, 0.0F, 1.0F);
      }

      WeatherSounds.y var6 = var10000;
      var0.method_1483().method_4873(var6);
      return var6;
   }

   private static void u(WeatherSounds.y var0) {
      var0.T = true;
      var0.target(0.0F, 1.0F);
      O.add(var0);
   }

   private static void X(long var0, class_310 var2, List<WeatherSounds.y> var3) {
      long var4 = var0 ^ 137715623735837L;
      var3.removeIf(var3x -> {
         boolean var4x = false;
         if (var4 >= 1L) {
            label30: {
               int var10000 = var3x.method_4793() ? 1 : 0;
               if (var4 > 1L) {
                  if (var10000 != 0) {
                     break label30;
                  }

                  long var5;
                  var10000 = (var5 = B - var3x.G - a(19571, 4020988992506316646L ^ var4)) == 0L ? 0 : (var5 < 0L ? -1 : 1);
               }

               if (var10000 < 0 || var2.method_1483().method_4877(var3x)) {
                  return false;
               }
            }

            var3x.finish(var2);
         }

         return true;
      });
   }
   static {
      long var13 = 126918944568742L;
      int var15 = (int)((var13 ^ 116865430652726L) >>> 48);
      long var16 = (var13 ^ 116865430652726L) << 16 >>> 16;
      String[] var11 = new String[12];
      int var9 = 0;
      String var8 = "PKÓo\u0004\u00067\u0019à\u0007\u0002Ðg4\töâ\u0004û,¥t\u0004\u0019FwÌ\u0004\u0005\u0005ÿ¥\u0004[\u001a?G\u0004\u001eu>¨\b\u0003û0çyÕap\u0004w÷\u0010\u000f";
      int var10 = "PKÓo\u0004\u00067\u0019à\u0007\u0002Ðg4\töâ\u0004û,¥t\u0004\u0019FwÌ\u0004\u0005\u0005ÿ¥\u0004[\u001a?G\u0004\u001eu>¨\b\u0003û0çyÕap\u0004w÷\u0010\u000f"
         .length();
      char var7 = 4;
      int var19 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         int var10001 = -1;

         while (true) {
            char[] var43;
            label56: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var12 = 0;
               var43 = var27;
               int _vf_len_1 = var10003;
               char[] var56;
               int var10004;
               if (var10003 <= 1) {
                  var56 = var27;
                  var10004 = var12;
               } else {
                  var43 = var27;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var56 = var27;
                  var10004 = var12;
               }

               while (true) {
                  var56[var10004] = (char)(var56[var10004] ^ switch (var12 % 7) {
                     case 0 -> 71;
                     case 1 -> 80;
                     case 2 -> 64;
                     case 3 -> 47;
                     case 4 -> 82;
                     case 5 -> 83;
                     default -> 19;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var56 = var43;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var56 = var43;
                     var10004 = var12;
                  }
               }
            }

            String var63 = new String(var43).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var63;
                  if ((var19 += var7) >= var10) {
                     a = var11;
                     b = new String[12];
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "$#C¼MPQ\u009e7Ít_$A+\u0092";
                     int var3 = "$#C¼MPQ\u009e7Ít_$A+\u0092".length();
                     int var0 = 0;

                     do {
                        int var34 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var34 = var1++;
                        long var70 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var64 = -1;
                        var4[var34] = var70;
                     } while (var0 < var3);

                     c = var4;
                     d = new Long[2];
                     short var21 = (short)var15;
                     var10001 = 1634049690 - (char)-8865;
                     int var49 = 1634049690 - (char)-23673;
                     int var65 = (int)var13;
                     k = x(var21, "rain", var16);
                     short var22 = (short)var15;
                     var10001 = 1634049690 - (char)-8869;
                     int var50 = -1634049690 - -((char)-9721);
                     int var66 = (int)var13;
                     T = x(var22, "snow", var16);
                     short var23 = (short)var15;
                     var10001 = 1634049690 - (char)-8861;
                     int var51 = 1634049690 - (char)-12906;
                     int var67 = (int)var13;
                     f = x(var23, "fire", var16);
                     short var24 = (short)var15;
                     var10001 = 1634049690 - (char)-8863;
                     int var52 = -1634049690 - -((char)-12721);
                     int var68 = (int)var13;
                     w = x(var24, "wind", var16);
                     short var25 = (short)var15;
                     var10001 = 1634049690 - (char)-8868;
                     int var53 = -1634049690 - -((char)-7239);
                     int var69 = (int)var13;
                     q = x(var25, "thunder", var16);
                     O = new ArrayList<>();
                     Z = new ArrayList<>();
                     l = new ArrayList<>();
                     o = "";
                     G = 1.0F;
                     break label61;
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  var11[var9++] = var63;
                  if ((var19 += var7) < var10) {
                     var7 = var8.charAt(var19);
                     continue label61;
                  }

                  var8 = "\u009dÛM\u008a\u0004\u0093Í\u0002½";
                  var10 = "\u009dÛM\u008a\u0004\u0093Í\u0002½".length();
                  var7 = 4;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -2918) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 159;
            case 1 -> 26;
            case 2 -> 220;
            case 3 -> 6;
            case 4 -> 51;
            case 5 -> 11;
            case 6 -> 89;
            case 7 -> 246;
            case 8 -> 10;
            case 9 -> 212;
            case 10 -> 142;
            case 11 -> 126;
            case 12 -> 127;
            case 13 -> 69;
            case 14 -> 189;
            case 15 -> 36;
            case 16 -> 44;
            case 17 -> 165;
            case 18 -> 244;
            case 19 -> 56;
            case 20 -> 117;
            case 21 -> 102;
            case 22 -> 14;
            case 23 -> 83;
            case 24 -> 73;
            case 25 -> 173;
            case 26 -> 1;
            case 27 -> 57;
            case 28 -> 235;
            case 29 -> 43;
            case 30 -> 177;
            case 31 -> 241;
            case 32 -> 140;
            case 33 -> 110;
            case 34 -> 71;
            case 35 -> 66;
            case 36 -> 234;
            case 37 -> 167;
            case 38 -> 94;
            case 39 -> 158;
            case 40 -> 202;
            case 41 -> 79;
            case 42 -> 137;
            case 43 -> 150;
            case 44 -> 115;
            case 45 -> 61;
            case 46 -> 59;
            case 47 -> 101;
            case 48 -> 243;
            case 49 -> 192;
            case 50 -> 68;
            case 51 -> 249;
            case 52 -> 160;
            case 53 -> 242;
            case 54 -> 211;
            case 55 -> 151;
            case 56 -> 37;
            case 57 -> 181;
            case 58 -> 132;
            case 59 -> 162;
            case 60 -> 107;
            case 61 -> 169;
            case 62 -> 118;
            case 63 -> 86;
            case 64 -> 253;
            case 65 -> 208;
            case 66 -> 222;
            case 67 -> 166;
            case 68 -> 146;
            case 69 -> 136;
            case 70 -> 47;
            case 71 -> 180;
            case 72 -> 170;
            case 73 -> 33;
            case 74 -> 145;
            case 75 -> 27;
            case 76 -> 226;
            case 77 -> 72;
            case 78 -> 245;
            case 79 -> 28;
            case 80 -> 125;
            case 81 -> 134;
            case 82 -> 213;
            case 83 -> 251;
            case 84 -> 54;
            case 85 -> 205;
            case 86 -> 204;
            case 87 -> 24;
            case 88 -> 120;
            case 89 -> 138;
            case 90 -> 82;
            case 91 -> 114;
            case 92 -> 111;
            case 93 -> 201;
            case 94 -> 247;
            case 95 -> 52;
            case 96 -> 188;
            case 97 -> 64;
            case 98 -> 2;
            case 99 -> 183;
            case 100 -> 16;
            case 101 -> 231;
            case 102 -> 124;
            case 103 -> 22;
            case 104 -> 90;
            case 105 -> 196;
            case 106 -> 60;
            case 107 -> 225;
            case 108 -> 178;
            case 109 -> 182;
            case 110 -> 65;
            case 111 -> 163;
            case 112 -> 49;
            case 113 -> 171;
            case 114 -> 200;
            case 115 -> 30;
            case 116 -> 19;
            case 117 -> 29;
            case 118 -> 3;
            case 119 -> 130;
            case 120 -> 230;
            case 121 -> 149;
            case 122 -> 139;
            case 123 -> 84;
            case 124 -> 174;
            case 125 -> 210;
            case 126 -> 12;
            case 127 -> 207;
            case 128 -> 78;
            case 129 -> 203;
            case 130 -> 175;
            case 131 -> 239;
            case 132 -> 99;
            case 133 -> 77;
            case 134 -> 63;
            case 135 -> 198;
            case 136 -> 53;
            case 137 -> 164;
            case 138 -> 50;
            case 139 -> 7;
            case 140 -> 95;
            case 141 -> 81;
            case 142 -> 187;
            case 143 -> 219;
            case 144 -> 152;
            case 145 -> 74;
            case 146 -> 154;
            case 147 -> 13;
            case 148 -> 40;
            case 149 -> 39;
            case 150 -> 223;
            case 151 -> 41;
            case 152 -> 131;
            case 153 -> 76;
            case 154 -> 197;
            case 155 -> 237;
            case 156 -> 106;
            case 157 -> 48;
            case 158 -> 168;
            case 159 -> 98;
            case 160 -> 156;
            case 161 -> 121;
            case 162 -> 32;
            case 163 -> 179;
            case 164 -> 153;
            case 165 -> 185;
            case 166 -> 92;
            case 167 -> 70;
            case 168 -> 5;
            case 169 -> 184;
            case 170 -> 227;
            case 171 -> 199;
            case 172 -> 233;
            case 173 -> 34;
            case 174 -> 80;
            case 175 -> 109;
            case 176 -> 133;
            case 177 -> 46;
            case 178 -> 232;
            case 179 -> 129;
            case 180 -> 224;
            case 181 -> 0;
            case 182 -> 9;
            case 183 -> 8;
            case 184 -> 143;
            case 185 -> 254;
            case 186 -> 155;
            case 187 -> 38;
            case 188 -> 252;
            case 189 -> 93;
            case 190 -> 147;
            case 191 -> 228;
            case 192 -> 21;
            case 193 -> 55;
            case 194 -> 100;
            case 195 -> 42;
            case 196 -> 116;
            case 197 -> 122;
            case 198 -> 112;
            case 199 -> 88;
            case 200 -> 103;
            case 201 -> 31;
            case 202 -> 87;
            case 203 -> 45;
            case 204 -> 195;
            case 205 -> 190;
            case 206 -> 176;
            case 207 -> 4;
            case 208 -> 215;
            case 209 -> 62;
            case 210 -> 161;
            case 211 -> 135;
            case 212 -> 240;
            case 213 -> 206;
            case 214 -> 218;
            case 215 -> 141;
            case 216 -> 85;
            case 217 -> 123;
            case 218 -> 250;
            case 219 -> 91;
            case 220 -> 148;
            case 221 -> 58;
            case 222 -> 67;
            case 223 -> 15;
            case 224 -> 108;
            case 225 -> 23;
            case 226 -> 238;
            case 227 -> 193;
            case 228 -> 75;
            case 229 -> 18;
            case 230 -> 255;
            case 231 -> 236;
            case 232 -> 144;
            case 233 -> 229;
            case 234 -> 217;
            case 235 -> 105;
            case 236 -> 104;
            case 237 -> 186;
            case 238 -> 35;
            case 239 -> 25;
            case 240 -> 113;
            case 241 -> 216;
            case 242 -> 157;
            case 243 -> 128;
            case 244 -> 17;
            case 245 -> 194;
            case 246 -> 221;
            case 247 -> 96;
            case 248 -> 119;
            case 249 -> 248;
            case 250 -> 209;
            case 251 -> 20;
            case 252 -> 97;
            case 253 -> 214;
            case 254 -> 191;
            default -> 172;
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

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 21102) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   private static record j(long P, double y) {
      public long due() {
         return this.P;
      }

      public double distance() {
         return this.y;
      }
   }

   private static final class y extends class_1101 {
      private final class_638 l = WeatherSounds.s;
      private final int h = WeatherSounds.Q;
      private final long G = WeatherSounds.B;
      private final boolean X;
      private final float J;
      private float D;
      private float U;
      private boolean T;
      private int g;
      private static final String a;

      y(class_3414 var1, boolean var2, float var3, float var4) {
         super(var1, class_3419.field_15252, class_5819.method_43047());
         this.X = this.field_5446 = var2;
         this.J = var3 / Math.max(0.001F, WeatherPipeline4.K.Q.floatValue());
         this.field_5451 = 0;
         this.field_18936 = true;
         this.field_5440 = class_1114.field_5478;
         this.field_5439 = this.field_5450 = this.field_5449 = 0.0;
         this.field_5442 = this.D = var3;
         this.field_5441 = this.U = var4;
      }

      void target(float var1, float var2) {
         this.D = Math.clamp(var1, 0.0F, 1.0F);
         this.U = Math.clamp(var2, 0.5F, 2.0F);
      }

      public boolean method_4785() {
         return this.X;
      }

      public boolean method_26273() {
         long var1 = 58327182784706L;
         long var3 = var1 ^ 32930919361743L;
         class_310 var5 = class_310.method_1551();
         return !this.method_4793() && WeatherSounds.X && this.h == WeatherSounds.Q && this.l == var5.field_1687 && WeatherSounds.L(var3, var5) && (this.X || WeatherPipeline4.K.j.enabled() && WeatherPipeline4.K.t.is(a));
      }

      public void method_16896() {
         class_310 var1 = class_310.method_1551();
         this.g++;
         if (this.method_26273() && (this.X || this.g <= 320)) {
            if (!this.X) {
               this.D = this.J * WeatherPipeline4.K.Q.floatValue();
            }

            this.field_5442 = this.field_5442 + (this.D - this.field_5442) * 0.13F;
            this.field_5441 = this.field_5441 + (this.U - this.field_5441) * 0.1F;
            if (this.T && this.field_5442 < 0.001F) {
               this.finish(var1);
            }
         } else {
            this.finish(var1);
         }
      }

      void finish(class_310 var1) {
         this.method_24876();
         var1.method_1483().method_4870(this);
      }
      static {
         _vf_static: {
         char[] var10001 = "f+z&".toCharArray();
         int var10003 = var10001.length;
         int var0 = 0;
         char[] var10 = var10001;
         int var3 = var10003;
         char[] var16;
         int var10004;
         if (var10003 <= 1) {
            var16 = var10001;
            var10004 = var0;
         } else {
            var10 = var10001;
            var3 = var10003;
            if (var10003 <= var0) {
               String var24 = new String(var10001).intern();
               byte var8 = -1;
               a = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 52;
               case 1 -> 74;
               case 2 -> 19;
               case 3 -> 72;
               case 4 -> 9;
               case 5 -> 78;
               default -> 28;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  a = var23;
                  break _vf_static;
               }

               var16 = var10;
               var10004 = var0;
            }
         }
      
         }
      }
   }
}
