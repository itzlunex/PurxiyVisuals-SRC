package dev.purxiy.features.halo;

import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;

final class HaloISO885914 {
   private static final class_1921 R;
   private static final class_4587 L;
   private static final float[] r;
   private static final float[] x;
   private static final long[] a;
   private static final Integer[] b;

   private HaloISO885914() {
   }

   static void submit(HaloISO885915 var0, class_11659 var1, float var2) {
      long var3 = 136913286312464L;
      long var5 = var3 ^ 94827388705415L;
      if (var0.j != 0 && !(var2 <= 0.003F)) {
         var1.method_73483(L, R, (var4, var5x) -> {
            long var6 = var5 ^ 26549749491358L;
            long var8 = var5 ^ 126960697392530L;
            int var16 = 0;
            byte var15 = 0;

            while (var16 < 2) {
               int var17 = 0;

               byte var10000;
               label84: {
                  while (true) {
                     if (var17 < var0.j) {
                        var10000 = var15;
                        if (var5 <= 1L) {
                           break label84;
                        }

                        if (var15 != 0) {
                           break;
                        }

                        label78: {
                           label93: {
                              HaloISO885915 var19 = var0;
                              int var10001 = var15;
                              if (var5 >= 0L) {
                                 if (var15 == 0) {
                                    if (var0.R[var17] == 1) {
                                       int var10002;
                                       label70: {
                                          var10001 = var0.N[var17];
                                          var10002 = var16;
                                          byte var10003 = var15;
                                          if (var5 >= 1L) {
                                             if (var15 != 0) {
                                                break label70;
                                             }

                                             var10003 = 1;
                                          }

                                          var10002 = var16 == var10003 ? 1 : 0;
                                       }

                                       int var12 = var10002;
                                       int var13 = var10001;
                                       E(var6, var0, var13, (var12 != 0), var2, var5x);
                                       if (var5 < 0L) {
                                          break label78;
                                       }

                                       if (var15 == 0) {
                                          break label93;
                                       }
                                    }

                                    var19 = var0;
                                 }

                                 var10001 = var17;
                              }

                              int var21;
                              label59: {
                                 var21 = var16;
                                 byte var22 = var15;
                                 if (var5 > 0L) {
                                    if (var15 != 0) {
                                       break label59;
                                    }

                                    var22 = 1;
                                 }

                                 var21 = var16 == var22 ? 1 : 0;
                              }

                              int var18 = var21;
                              Z(var19, var10001, var8, (var18 != 0), var2, var5x);
                           }

                           var17++;
                        }

                        if (var15 == 0) {
                           continue;
                        }
                     }

                     if (var5 >= 1L) {
                        var16++;
                     }
                     break;
                  }

                  var10000 = var15;
               }

               if (var10000 != 0) {
                  break;
               }
            }
         });
      }
   }

   private static void Z(HaloISO885915 var0, int var1, long var2, boolean var4, float var5, class_4588 var6) {
      long var7 = var2 ^ 92508345059304L;
      int var10 = var0.N[var1];
      int var11 = var0.A[var1];
      byte var12 = ((var0.w[var1]) ? (byte)1 : (byte)0);
      int var13 = 0;
      byte var9 = 0;

      int var25;
      label133: {
         int var28;
         label132: {
            label131: {
               while (true) {
                  if (var13 < var11) {
                     var25 = var9;
                     if (var2 > 0L) {
                        if (var9 != 0) {
                           break;
                        }

                        var25 = var13;
                     }

                     label91: {
                        var28 = var9;
                        if (var2 >= 0L) {
                           if (var9 == 0) {
                              if (var25 > 0) {
                                 var25 = var13 - 1;
                                 break label91;
                              }

                              var25 = var12;
                           }

                           var28 = var9;
                        }

                        if (var28 == 0) {
                           var25 = var25 != 0 ? var11 - 1 : 0;
                        }
                     }

                     int var14;
                     label125: {
                        label138: {
                           var14 = var25;
                           var25 = var13;
                           byte var26 = var9;
                           if (var2 > 0L) {
                              if (var9 == 0) {
                                 var28 = var11;
                                 if (var2 < 0L) {
                                    break label138;
                                 }

                                 if (var13 < var11 - 1) {
                                    var25 = var13;
                                    var28 = 1;
                                    break label138;
                                 }

                                 var25 = var12;
                              }

                              var26 = var9;
                           }

                           if (var2 >= 1L) {
                              if (var26 == 0) {
                                 if (var25 != 0) {
                                    var25 = 0;
                                    break label125;
                                 }

                                 var25 = var11;
                              }

                              var26 = 1;
                           }

                           var25 -= var26;
                           break label125;
                        }

                        var25 += var28;
                     }

                     float var16;
                     float var18;
                     float var10002;
                     int var15 = var25;
                     var16 = var0.g[var10 + var15] - var0.g[var10 + var14];
                     float var17 = var0.e[var10 + var15] - var0.e[var10 + var14];
                     var18 = (float)Math.sqrt((double)(var16 * var16 + var17 * var17));
                     var10002 = var18;
                     label106:
                     if (var9 == 0) {
                        float var10003 = 1.0E-6F;
                        if (var2 >= 1L) {
                           if (!(var18 > 1.0E-6F)) {
                              var10002 = 0.0F;
                              break label106;
                           }

                           var10002 = -var17;
                           var10003 = var18;
                        }

                        var10002 /= var10003;
                     }

                     r[var13] = var10002;
                     var10002 = var18;
                     label98:
                     if (var9 == 0) {
                        float var30 = 1.0E-6F;
                        if (var2 >= 1L) {
                           if (!(var18 > 1.0E-6F)) {
                              var10002 = 1.0F;
                              break label98;
                           }

                           var10002 = var16;
                           var30 = var18;
                        }

                        var10002 /= var30;
                     }

                     x[var13] = var10002;
                     var13++;
                     if (var9 == 0) {
                        continue;
                     }
                  }

                  if (var2 >= 0L) {
                     var25 = var12;
                     var28 = var9;
                     if (var2 <= 0L) {
                        break label132;
                     }

                     if (var9 != 0) {
                        break label131;
                     }

                     if (var12 != 0) {
                        var25 = var11;
                        break label133;
                     }
                  }
                  break;
               }

               var25 = var11;
            }

            var28 = 1;
         }

         var25 -= var28;
      }

      var13 = var25;
      int var20 = 0;

      while (var20 < var13) {
         int var21 = (var20 + 1) % var11;
         L(var0, var10 + var20, var10 + var21, var7, r[var20], x[var20], r[var21], x[var21], var4, var5, var6);
         var20++;
         if (var9 != 0) {
            break;
         }
      }
   }

   private static void L(HaloISO885915 var0, int var1, int var2, long var3, float var5, float var6, float var7, float var8, boolean var9, float var10, class_4588 var11) {
      long var12 = var3 ^ 18850860069773L;
      long var14 = var3 ^ 64660327913621L;
      long var16 = var3 ^ 123489791545261L;
      float var18 = D(var0, var1, var12, var9);
      float var19 = D(var0, var2, var12, var9);
      int var20 = L(var0, var1, var9, var10, var14);
      int var21 = L(var0, var2, var9, var10, var14);
      float var22 = var0.g[var1] - var5 * var18;
      float var23 = var0.e[var1] - var6 * var18;
      float var24 = var0.g[var1] + var5 * var18;
      float var25 = var0.e[var1] + var6 * var18;
      float var26 = var0.g[var2] - var7 * var19;
      float var27 = var0.e[var2] - var8 * var19;
      float var28 = var0.g[var2] + var7 * var19;
      float var29 = var0.e[var2] + var8 * var19;
      S(var11, var22, var23, var0.s[var1], var20, var16, 0.0F, 0.5F);
      S(var11, var24, var25, var0.s[var1], var20, var16, 1.0F, 0.5F);
      S(var11, var28, var29, var0.s[var2], var21, var16, 1.0F, 0.5F);
      S(var11, var26, var27, var0.s[var2], var21, var16, 0.0F, 0.5F);
      S(var11, var26, var27, var0.s[var2], var21, var16, 0.0F, 0.5F);
      S(var11, var28, var29, var0.s[var2], var21, var16, 1.0F, 0.5F);
      S(var11, var24, var25, var0.s[var1], var20, var16, 1.0F, 0.5F);
      S(var11, var22, var23, var0.s[var1], var20, var16, 0.0F, 0.5F);
   }

   private static void E(long var0, HaloISO885915 var2, int var3, boolean var4, float var5, class_4588 var6) {
      long var7 = var0 ^ 50964199190377L;
      long var9 = var0 ^ 6261790475377L;
      long var11 = var0 ^ 87064305783625L;
      float var13 = D(var2, var3, var7, var4) * (var4 ? 1.0F : 0.8F);
      int var14 = L(var2, var3, var4, var5, var9);
      float var15 = var2.g[var3];
      float var16 = var2.e[var3];
      float var17 = var2.s[var3];
      S(var6, var15 - var13, var16 - var13, var17, var14, var11, 0.0F, 0.0F);
      S(var6, var15 + var13, var16 - var13, var17, var14, var11, 1.0F, 0.0F);
      S(var6, var15 + var13, var16 + var13, var17, var14, var11, 1.0F, 1.0F);
      S(var6, var15 - var13, var16 + var13, var17, var14, var11, 0.0F, 1.0F);
      S(var6, var15 - var13, var16 + var13, var17, var14, var11, 0.0F, 1.0F);
      S(var6, var15 + var13, var16 + var13, var17, var14, var11, 1.0F, 1.0F);
      S(var6, var15 + var13, var16 - var13, var17, var14, var11, 1.0F, 0.0F);
      S(var6, var15 - var13, var16 - var13, var17, var14, var11, 0.0F, 0.0F);
   }

   private static float D(HaloISO885915 var0, int var1, long var2, boolean var4) {
      return var4 ? var0.k[var1] * 2.6F : var0.k[var1] + var0.U[var1] * 0.9F;
   }

   private static int L(HaloISO885915 var0, int var1, boolean var2, float var3, long var4) {
      long var6 = var4 ^ 36867169332922L;
      boolean var8 = false;
      if (var2) {
         int var9 = HaloISO885912.Inner_e.lerp(var0.h[var1], -1, 0.55F * var0.P[var1]);
         return V(var9, var6, Math.min(1.0F, var0.S[var1]) * var3);
      } else {
         return V(var0.b[var1], var6, Math.min(1.0F, var0.D[var1] * 1.1F) * var3);
      }
   }

   private static int V(int var0, long var1, float var3) {
      int var10000 = Math.round(Math.clamp(var3, 0.0F, 1.0F) * 255.0F);
      short var10001 = 22085;
      long var10002 = 2420916980756140101L ^ var1;
      var10000 <<= 24;
      short var5 = 16600;
      long var10003 = 1197397570670577369L ^ var1;
      return var10000 | var0 & 16777215;
   }

   private static void S(class_4588 var0, float var1, float var2, float var3, int var4, long var5, float var7, float var8) {
      short var10008 = 3175;
      long var10009 = 1884713989402063847L ^ var5;
      var0.method_23919(var1, var2, var3, var4, var7, var8, class_4608.field_21444, 15728880, 0.0F, 0.0F, 1.0F);
   }
   static {
      _vf_static: {
      long var8 = 58178768993246L;
      char[] var10001 = "NHaI=_\u001dI\u0002q\\$BW]AvJf]\u0016]".toCharArray();
      int var10003 = var10001.length;
      int var7 = 0;
      char[] var30 = var10001;
      int var19 = var10003;
      char[] var36;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var36 = var10001;
         var10004 = var7;
         var10005 = var10001[var7];
         switch (var7 % 7) {
            case 0:
               var10006 = 58;
               break;
            case 1:
               var10006 = 45;
               break;
            case 2:
               var10006 = 25;
               break;
            case 3:
               var10006 = 61;
               break;
            case 4:
               var10006 = 72;
               break;
            case 5:
               var10006 = 45;
               break;
            default:
               var10006 = 120;
         }
      } else {
         var30 = var10001;
         var19 = var10003;
         if (var10003 <= var7) {
            String var45 = new String(var10001).intern();
            byte var26 = -1;
            String var16 = var45;
            long[] var14 = new long[3];
            int var11 = 0;
            String var12 = "O,2Ù\u008aH\u008fA\u007få\u009dÊ@¥f:Zm) \u000bÒÕ\u0089";
            int var13 = "O,2Ù\u008aH\u008fA\u007få\u009dÊ@¥f:Zm) \u000bÒÕ\u0089".length();
            int var10 = 0;

            do {
               int var27 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var27, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               int var28 = var11++;
               long var48 = (
                     ((long)var15[0] & 255L) << 56
                        | ((long)var15[1] & 255L) << 48
                        | ((long)var15[2] & 255L) << 40
                        | ((long)var15[3] & 255L) << 32
                        | ((long)var15[4] & 255L) << 24
                        | ((long)var15[5] & 255L) << 16
                        | ((long)var15[6] & 255L) << 8
                        | (long)var15[7] & 255L
                  )
                  ^ var8;
               byte var46 = -1;
               var14[var28] = var48;
            } while (var10 < var13);

            a = var14;
            b = new Integer[3];
            R = class_12249.method_76014(dev.purxiy.loader.fabric.bridge.RenderBridge.id(var16));
            L = new class_4587();
            r = new float[256];
            x = new float[256];
            break _vf_static;
         }

         var36 = var10001;
         var10004 = var7;
         var10005 = var10001[var7];
         switch (var7 % 7) {
            case 0:
               var10006 = 58;
               break;
            case 1:
               var10006 = 45;
               break;
            case 2:
               var10006 = 25;
               break;
            case 3:
               var10006 = 61;
               break;
            case 4:
               var10006 = 72;
               break;
            case 5:
               var10006 = 45;
               break;
            default:
               var10006 = 120;
         }
      }

      while (true) {
         var36[var10004] = (char)(var10005 ^ var10006);
         var7++;
         if (var19 == 0) {
            var10004 = var19;
            var36 = var30;
            var10005 = var30[var19];
            switch (var7 % 7) {
               case 0:
                  var10006 = 58;
                  break;
               case 1:
                  var10006 = 45;
                  break;
               case 2:
                  var10006 = 25;
                  break;
               case 3:
                  var10006 = 61;
                  break;
               case 4:
                  var10006 = 72;
                  break;
               case 5:
                  var10006 = 45;
                  break;
               default:
                  var10006 = 120;
            }
         } else {
            if (var19 <= var7) {
               String var43 = new String(var30).intern();
               byte var23 = -1;
               String var6 = var43;
               long[] var4 = new long[3];
               int var1 = 0;
               String var2 = "O,2Ù\u008aH\u008fA\u007få\u009dÊ@¥f:Zm) \u000bÒÕ\u0089";
               int var3 = "O,2Ù\u008aH\u008fA\u007få\u009dÊ@¥f:Zm) \u000bÒÕ\u0089".length();
               int var0 = 0;

               do {
                  int var24 = var0;
                  var0 += 8;
                  byte[] var5 = var2.substring(var24, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  int var25 = var1++;
                  long var47 = (
                        ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L
                     )
                     ^ var8;
                  byte var44 = -1;
                  var4[var25] = var47;
               } while (var0 < var3);

               a = var4;
               b = new Integer[3];
               R = class_12249.method_76014(dev.purxiy.loader.fabric.bridge.RenderBridge.id(var6));
               L = new class_4587();
               r = new float[256];
               x = new float[256];
               break _vf_static;
            }

            var36 = var30;
            var10004 = var7;
            var10005 = var30[var7];
            switch (var7 % 7) {
               case 0:
                  var10006 = 58;
                  break;
               case 1:
                  var10006 = 45;
                  break;
               case 2:
                  var10006 = 25;
                  break;
               case 3:
                  var10006 = 61;
                  break;
               case 4:
                  var10006 = 72;
                  break;
               case 5:
                  var10006 = 45;
                  break;
               default:
                  var10006 = 120;
            }
         }
      }
   
      }
   }

}
