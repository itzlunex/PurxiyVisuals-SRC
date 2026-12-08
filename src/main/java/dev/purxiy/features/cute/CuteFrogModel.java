package dev.purxiy.features.cute;

import dev.purxiy.loader.fabric.mixin.ModelPartAccessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.class_583;
import net.minecraft.class_630;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;

public final class CuteFrogModel {
   private static final Map<class_583<?>, List<CuteHappy.u>> p;
   public static final List<CuteHappy.u> w;
   private static final String[] a;
   private static final String[] b;

   private CuteFrogModel() {
   }

   public static List<CuteHappy.u> of(class_583<?> var0) {
      return p.computeIfAbsent(var0, var0x -> g(2L, var0x));
   }

   private static List g(long var0, class_583 var2) {
      String var12 = null;
      long var3 = var0 ^ 72139419778445L;
      long var5 = var0 ^ 68540932907187L;
      ArrayList<CuteHappy.u> var8 = new ArrayList<>();
      W(var2.method_63512(), var8, var3);
      boolean var7 = false;
      String var9 = var2.getClass().getSimpleName();
      boolean var10000 = var9.equals("FrogModel");
      if (!var7) {
         if (var10000) {
            var8.replaceAll(var0x -> new CuteHappy.u(var0x.u0(), var0x.v0(), var0x.u1(), var0x.v1(), CuteHappy.y.I));
            class_630 var10 = var2.method_63512();
            l(var10, "left_eye", CuteHappy.y.T, var8, var5);
            class_630 var11 = var2.method_63512();
            l(var11, "right_eye", CuteHappy.y.T, var8, var5);
         }

         var10000 = var8.isEmpty();
      }

      if (!var7) {
         label39: {
            label38:
            if (var10000) {
               label46: {
                  var12 = var9;
                  if (!var7) {
                     if (var9.contains("Ghast")) {
                        break label46;
                     }

                     var12 = var9;
                  }

                  if (var7) {
                     break label39;
                  }

                  if (!var12.contains("Bee")) {
                     break label38;
                  }
               }

               class_630 var13 = var2.method_63512();
               l(var13, "body", CuteHappy.y.K, var8, var5);
               if (!var7) {
                  return List.copyOf(var8);
               }
            }

            var12 = var9;
         }

         var10000 = var12.equals(a(2110751280 - (char)-1033, 2110751280 - (char)-18629, (int)var0));
      }

      if (var10000) {
         class_630 var14 = var2.method_63512();
         l(var14, "cube", CuteHappy.y.I, var8, var5);
         class_630 var15 = var2.method_63512();
         l(var15, "left_eye", CuteHappy.y.T, var8, var5);
         class_630 var16 = var2.method_63512();
         l(var16, "right_eye", CuteHappy.y.T, var8, var5);
      }

      return List.copyOf(var8);
   }

   private static void W(class_630 var0, List var1, long var2) {
      long var4 = var2 ^ 0L;
      long var6 = var2 ^ 45639030189052L;
      Iterator var9 = ((ModelPartAccessor)(Object)var0).purxiy$children().entrySet().iterator();
      byte var8 = 0;

      while (var9.hasNext()) {
         Object var10000;
         label45: {
            Entry var10;
            label44: {
               label43: {
                  label53: {
                     int var12;
                     label54: {
                        var10 = (Entry)var9.next();
                        String var11 = (String)var10.getKey();
                        var10000 = var11;
                        var12 = var8;
                        if (var2 > 1L) {
                           if (var8 != 0) {
                              break label43;
                           }

                           var12 = 968083020;
                           if (var2 < 1L) {
                              break label54;
                           }

                           var12 = 968083020 + 13673;
                        }

                        if (var11.equals(a(var12, -968083020 - -16961, (int)var2))) {
                           break label53;
                        }

                        var10000 = var11;
                        var12 = var8;
                     }

                     if (var2 > 0L) {
                        if (var12 != 0) {
                           break label45;
                        }

                        var12 = 968083020 + 13674;
                     }

                     if (!((String)var10000).endsWith(a(var12, 968083020 - 1752, (int)var2))) {
                        break label44;
                     }
                  }

                  var10000 = var10.getValue();
               }

               Q((class_630)var10000, CuteHappy.y.K, var1, var6);
            }

            var10000 = var10.getValue();
         }

         W((class_630)var10000, var1, var4);
         if (var8 != 0) {
            break;
         }
      }
   }

   private static void l(class_630 var0, String var1, CuteHappy.y var2, List var3, long var4) {
      long var6 = var4 ^ 94867298891458L;
      long var8 = var4 ^ 0L;
      Iterator var11 = ((ModelPartAccessor)(Object)var0).purxiy$children().entrySet().iterator();
      boolean var10 = false;

      while (var11.hasNext()) {
         boolean var14;
         label33: {
            label32: {
               Entry var12 = (Entry)var11.next();
               Object var10000 = var12.getKey();
               if (!var10) {
                  label41: {
                     Object var13 = (String)var10000;
                     if (var4 > 0L) {
                        if (!var13.equals(var1)) {
                           break label41;
                        }

                        var13 = var12.getValue();
                     }

                     Q((class_630)var13, var2, var3, var6);
                     var14 = var10;
                     if (var4 < 1L) {
                        break label33;
                     }

                     if (!var10) {
                        break label32;
                     }
                  }

                  var10000 = var12.getValue();
               }

               l((class_630)var10000, var1, var2, var3, var8);
            }

            var14 = var10;
         }

         if (var14) {
            break;
         }
      }
   }

   private static void Q(class_630 var0, CuteHappy.y var1, List var2, long var3) {
      long var5 = var3 ^ 23730068384793L;
      class_593 var8 = null;
      class_628 var9 = null;
      float var10 = 0.0F;
      Iterator var11 = ((ModelPartAccessor)(Object)var0).purxiy$cubes().iterator();
      boolean var7 = false;

      label151:
      while (true) {
         if (var11.hasNext()) {
            class_628 var12 = (class_628)var11.next();
            if (var7) {
               break;
            }

            float var13 = (var12.field_3648 - var12.field_3645) * (var12.field_3647 - var12.field_3644);
            if (var13 <= var10) {
               continue;
            }

            class_593[] var14 = var12.field_3649;
            int var15 = var14.length;
            int var16 = 0;

            while (var16 < var15) {
               class_593 var17 = var14[var16];
               if (!var7) {
                  if (var7) {
                     continue label151;
                  }

                  if (var17.comp_3185().z() < -0.9F) {
                     var8 = var17;
                     var9 = var12;
                     var10 = var13;
                  }

                  var16++;
               }

               if (var7) {
                  break;
               }
            }

            if (!var7) {
               continue;
            }
         }

         if (var8 != null && !(var10 < 2.0F)) {
            double var24 = 1.0;
            double var25 = 1.0;
            double var26 = 0.0;
            double var27 = 0.0;
            class_618[] var19 = var8.comp_3184();
            int var20 = var19.length;
            int var21 = 0;

            double var10000;
            while (true) {
               if (var21 < var20) {
                  class_618 var22 = var19[var21];
                  var24 = Math.min(var24, (double)var22.comp_3187());
                  var25 = Math.min(var25, (double)var22.comp_3188());
                  var10000 = Math.max(var26, (double)var22.comp_3187());
                  if (var7) {
                     break;
                  }

                  var26 = var10000;
                  var27 = Math.max(var27, (double)var22.comp_3188());
                  var21++;
                  if (!var7) {
                     continue;
                  }
               }

               var10000 = var24;
               break;
            }

            double var10001 = 0.0;
            if (!var7) {
               if (!(var10000 >= 0.0)) {
                  return;
               }

               var10000 = var25;
               var10001 = 0.0;
            }

            label160: {
               if (!var7) {
                  if (!(var10000 >= var10001)) {
                     return;
                  }

                  var10000 = var26;
                  if (var7) {
                     break label160;
                  }

                  var10001 = 1.0;
               }

               if (!(var10000 <= var10001)) {
                  return;
               }

               var10000 = var27;
            }

            label162: {
               var10001 = 1.0;
               if (!var7) {
                  if (!(var10000 <= 1.0)) {
                     return;
                  }

                  var10000 = var26;
                  if (var7) {
                     break label162;
                  }

                  var10001 = var24;
               }

               if (!(var10000 > var10001)) {
                  return;
               }

               var10000 = var27;
            }

            if (!var7) {
               if (!(var10000 > var25)) {
                  return;
               }

               var10000 = 0.54;
            }

            double var28 = var10000;
            if (var1 == CuteHappy.y.K && var9 != null) {
               var28 = Q(var0, var9, 0.0F, var5, 0.0F, var28);

               for (Entry var30 : ((ModelPartAccessor)(Object)var0).purxiy$children().entrySet()) {
                  Object var31 = null;
                  if (var7) {
                     return;
                  }

                  label80: {
                     var31 = var30.getKey();
                     label79:
                     if (!var7) {
                        String var32 = (String)var31;
                        int var36 = 329116770 - (char)-25581;
                        if (!var32.equals("nose")) {
                           var31 = var30.getKey();
                           if (var7) {
                              break label79;
                           }

                           String var33 = (String)var31;
                           int var37 = 329116770 - (char)-25579;
                           if (!var33.equals("snout")) {
                              var31 = var30;
                              if (var7) {
                                 break label79;
                              }

                              String var34 = (String)var30.getKey();
                              int var38 = 329116770 - (char)-25573;
                              if (!var34.equals("muzzle")) {
                                 break label80;
                              }
                           }
                        }

                        var31 = var30.getValue();
                     }

                     class_630 var23 = (class_630)var31;
                     var28 = Q(var23, var9, var23.field_3656, var5, var23.field_3655, var28);
                  }

                  if (var7) {
                     break;
                  }
               }
            }

            var2.add(new CuteHappy.u(var24, var25, var26, var27, var1, var28));
            return;
         }
         break;
      }
   }

   private static double Q(class_630 var0, class_628 var1, float var2, long var3, float var5, double var6) {
      Iterator var9 = ((ModelPartAccessor)(Object)var0).purxiy$cubes().iterator();
      byte var8 = 0;

      while (var9.hasNext()) {
         int var14;
         label63: {
            label71: {
               class_628 var10 = (class_628)var9.next();
               class_628 var10000 = var10;
               if (var8 == 0) {
                  if (var10 == var1) {
                     break label71;
                  }

                  var10000 = var10;
               }

               float var13 = var10000.field_3643;
               float var10001 = var5;
               if (var3 > 1L) {
                  var13 = var10000.field_3643 + var5;
                  if (var8 == 0) {
                     float var16;
                     var14 = (var16 = var13 - (var1.field_3643 - 0.1F)) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
                     if (var3 <= 0L) {
                        break label63;
                     }

                     if (var14 >= 0) {
                        break label71;
                     }

                     var13 = var10.field_3648 - var10.field_3645;
                  }

                  var10001 = var1.field_3648;
               }

               if (var3 > 0L) {
                  float var10002 = var1.field_3645;
                  if (var8 == 0) {
                     float var17;
                     var14 = (var17 = var13 - (var10001 - var1.field_3645) * 0.4F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
                     if (var3 < 0L) {
                        break label63;
                     }

                     if (var14 < 0) {
                        break label71;
                     }

                     var13 = var10.field_3644 + var2 - var1.field_3644;
                     var10001 = var1.field_3647;
                     var10002 = var1.field_3644;
                  }

                  var10001 -= var10002;
               }

               double var11 = (double)(var13 / var10001);
               double var15 = var11;
               if (var8 == 0) {
                  double var18;
                  var14 = (var18 = var11 - 0.25) == 0.0 ? 0 : (var18 < 0.0 ? -1 : 1);
                  if (var3 < 0L) {
                     break label63;
                  }

                  if (var14 <= 0) {
                     break label71;
                  }

                  var15 = Math.max(0.28, Math.min(var6, var11 - 0.16));
               }

               var6 = var15;
            }

            var14 = var8;
         }

         if (var14 != 0) {
            break;
         }
      }

      return var6;
   }
   static {
      String[] var5 = new String[15];
      int var3 = 0;
      String var2 = "çÀ2\u0005(sÖa \u0004ÙnÐï\u0004(Ôt¤\nÂl©Ø\u0098\u007fÙ\u0002×e\u0004W\u008eO¥\u0005tÊþ\u0084þ\tè`]\u008eèÜñ\u0011±\bç\u009eÚ·\"\u0080åÑ\t\u008d\u0098Kæ\u001a\u000f°A±\b¨\u008b3\u0015\u001fÔB[\u0006uÙµCcÑ\u0004\t\u0012í%";
      int var4 = "çÀ2\u0005(sÖa \u0004ÙnÐï\u0004(Ôt¤\nÂl©Ø\u0098\u007fÙ\u0002×e\u0004W\u008eO¥\u0005tÊþ\u0084þ\tè`]\u008eèÜñ\u0011±\bç\u009eÚ·\"\u0080åÑ\t\u008d\u0098Kæ\u001a\u000f°A±\b¨\u008b3\u0015\u001fÔB[\u0006uÙµCcÑ\u0004\t\u0012í%"
         .length();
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
                     case 0 -> 36;
                     case 1 -> 38;
                     case 2 -> 37;
                     case 3 -> 29;
                     case 4 -> 40;
                     case 5 -> 74;
                     default -> 105;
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
                     p = new WeakHashMap<>();
                     w = List.of(new CuteHappy.u(0.125, 0.125, 0.25, 0.25, CuteHappy.y.g), new CuteHappy.u(0.625, 0.125, 0.75, 0.25, CuteHappy.y.J));
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[15];
                     p = new WeakHashMap<>();
                     w = List.of(new CuteHappy.u(0.125, 0.125, 0.25, 0.25, CuteHappy.y.g), new CuteHappy.u(0.625, 0.125, 0.75, 0.25, CuteHappy.y.J));
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "|\u0084à_©\t3\u0010\u009c÷à-ï\u0005Z";
                  var4 = "|\u0084à_©\t3\u0010\u009c÷à-ï\u0005Z".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 29189) & 65535;
      if (var3 >= b.length || var3 >= a.length || a[var3] == null) {
         return "";
      }
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 11;
            case 1 -> 255;
            case 2 -> 105;
            case 3 -> 54;
            case 4 -> 17;
            case 5 -> 103;
            case 6 -> 173;
            case 7 -> 249;
            case 8 -> 131;
            case 9 -> 18;
            case 10 -> 19;
            case 11 -> 42;
            case 12 -> 194;
            case 13 -> 58;
            case 14 -> 190;
            case 15 -> 59;
            case 16 -> 22;
            case 17 -> 86;
            case 18 -> 99;
            case 19 -> 204;
            case 20 -> 78;
            case 21 -> 20;
            case 22 -> 80;
            case 23 -> 5;
            case 24 -> 66;
            case 25 -> 146;
            case 26 -> 64;
            case 27 -> 203;
            case 28 -> 193;
            case 29 -> 106;
            case 30 -> 148;
            case 31 -> 107;
            case 32 -> 241;
            case 33 -> 36;
            case 34 -> 200;
            case 35 -> 76;
            case 36 -> 211;
            case 37 -> 74;
            case 38 -> 34;
            case 39 -> 238;
            case 40 -> 109;
            case 41 -> 197;
            case 42 -> 161;
            case 43 -> 88;
            case 44 -> 219;
            case 45 -> 112;
            case 46 -> 93;
            case 47 -> 110;
            case 48 -> 126;
            case 49 -> 121;
            case 50 -> 97;
            case 51 -> 46;
            case 52 -> 231;
            case 53 -> 155;
            case 54 -> 253;
            case 55 -> 49;
            case 56 -> 229;
            case 57 -> 62;
            case 58 -> 251;
            case 59 -> 143;
            case 60 -> 70;
            case 61 -> 6;
            case 62 -> 67;
            case 63 -> 57;
            case 64 -> 134;
            case 65 -> 50;
            case 66 -> 16;
            case 67 -> 218;
            case 68 -> 142;
            case 69 -> 14;
            case 70 -> 149;
            case 71 -> 228;
            case 72 -> 152;
            case 73 -> 174;
            case 74 -> 168;
            case 75 -> 128;
            case 76 -> 133;
            case 77 -> 127;
            case 78 -> 230;
            case 79 -> 240;
            case 80 -> 178;
            case 81 -> 232;
            case 82 -> 167;
            case 83 -> 26;
            case 84 -> 206;
            case 85 -> 208;
            case 86 -> 56;
            case 87 -> 13;
            case 88 -> 132;
            case 89 -> 33;
            case 90 -> 63;
            case 91 -> 81;
            case 92 -> 51;
            case 93 -> 242;
            case 94 -> 153;
            case 95 -> 71;
            case 96 -> 31;
            case 97 -> 85;
            case 98 -> 209;
            case 99 -> 135;
            case 100 -> 175;
            case 101 -> 233;
            case 102 -> 221;
            case 103 -> 214;
            case 104 -> 87;
            case 105 -> 119;
            case 106 -> 32;
            case 107 -> 205;
            case 108 -> 217;
            case 109 -> 0;
            case 110 -> 52;
            case 111 -> 236;
            case 112 -> 108;
            case 113 -> 246;
            case 114 -> 141;
            case 115 -> 37;
            case 116 -> 199;
            case 117 -> 3;
            case 118 -> 191;
            case 119 -> 10;
            case 120 -> 201;
            case 121 -> 166;
            case 122 -> 48;
            case 123 -> 198;
            case 124 -> 171;
            case 125 -> 222;
            case 126 -> 43;
            case 127 -> 90;
            case 128 -> 124;
            case 129 -> 9;
            case 130 -> 92;
            case 131 -> 35;
            case 132 -> 40;
            case 133 -> 136;
            case 134 -> 114;
            case 135 -> 55;
            case 136 -> 192;
            case 137 -> 102;
            case 138 -> 113;
            case 139 -> 68;
            case 140 -> 98;
            case 141 -> 162;
            case 142 -> 213;
            case 143 -> 165;
            case 144 -> 147;
            case 145 -> 60;
            case 146 -> 226;
            case 147 -> 27;
            case 148 -> 72;
            case 149 -> 53;
            case 150 -> 180;
            case 151 -> 216;
            case 152 -> 158;
            case 153 -> 169;
            case 154 -> 100;
            case 155 -> 115;
            case 156 -> 120;
            case 157 -> 28;
            case 158 -> 176;
            case 159 -> 184;
            case 160 -> 157;
            case 161 -> 129;
            case 162 -> 150;
            case 163 -> 212;
            case 164 -> 164;
            case 165 -> 83;
            case 166 -> 38;
            case 167 -> 137;
            case 168 -> 248;
            case 169 -> 94;
            case 170 -> 170;
            case 171 -> 223;
            case 172 -> 138;
            case 173 -> 179;
            case 174 -> 21;
            case 175 -> 116;
            case 176 -> 220;
            case 177 -> 210;
            case 178 -> 243;
            case 179 -> 207;
            case 180 -> 202;
            case 181 -> 1;
            case 182 -> 125;
            case 183 -> 186;
            case 184 -> 239;
            case 185 -> 118;
            case 186 -> 101;
            case 187 -> 252;
            case 188 -> 95;
            case 189 -> 130;
            case 190 -> 2;
            case 191 -> 196;
            case 192 -> 145;
            case 193 -> 144;
            case 194 -> 65;
            case 195 -> 39;
            case 196 -> 244;
            case 197 -> 29;
            case 198 -> 182;
            case 199 -> 4;
            case 200 -> 215;
            case 201 -> 245;
            case 202 -> 189;
            case 203 -> 181;
            case 204 -> 195;
            case 205 -> 84;
            case 206 -> 177;
            case 207 -> 96;
            case 208 -> 185;
            case 209 -> 45;
            case 210 -> 183;
            case 211 -> 160;
            case 212 -> 8;
            case 213 -> 30;
            case 214 -> 227;
            case 215 -> 82;
            case 216 -> 104;
            case 217 -> 234;
            case 218 -> 12;
            case 219 -> 250;
            case 220 -> 61;
            case 221 -> 123;
            case 222 -> 73;
            case 223 -> 89;
            case 224 -> 111;
            case 225 -> 139;
            case 226 -> 140;
            case 227 -> 237;
            case 228 -> 154;
            case 229 -> 69;
            case 230 -> 24;
            case 231 -> 79;
            case 232 -> 122;
            case 233 -> 225;
            case 234 -> 75;
            case 235 -> 156;
            case 236 -> 151;
            case 237 -> 117;
            case 238 -> 163;
            case 239 -> 159;
            case 240 -> 187;
            case 241 -> 7;
            case 242 -> 224;
            case 243 -> 172;
            case 244 -> 235;
            case 245 -> 23;
            case 246 -> 91;
            case 247 -> 15;
            case 248 -> 77;
            case 249 -> 25;
            case 250 -> 254;
            case 251 -> 44;
            case 252 -> 247;
            case 253 -> 188;
            case 254 -> 47;
            default -> 41;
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
