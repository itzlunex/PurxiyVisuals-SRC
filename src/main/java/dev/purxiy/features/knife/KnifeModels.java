package dev.purxiy.features.knife;

import org.joml.Matrix4f;

public final class KnifeModels {
   public static final String[] u;
   public static final String[] i;
   public static final float W = 0.021F;
   public static final float v = 0.105F;
   private static final KnifeModels.Model[][] R;
   private static final KnifeModels.Model[] D;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   public static Matrix4f hinge(Matrix4f var0, int var1, float var2) {
      return var0.translate((float)var1 * 0.021F, 0.105F, 0.0F).rotateZ((float)Math.toRadians((double)var2)).translate((float)(-var1) * 0.021F, -0.105F, 0.0F);
   }

   private KnifeModels() {
   }

   public static int index(String var0) {
      for (int var1 = 0; var1 < u.length; var1++) {
         if (u[var1].equals(var0)) {
            return var1;
         }
      }

      return 0;
   }

   public static KnifeModels.Model get(int var0, String var1) {
      long var2 = 46494087071534L;
      long var10001 = var2 ^ 15876197218071L;
      int var4 = (int)((var2 ^ 15876197218071L) >>> 32);
      int var5 = (int)((var2 ^ 15876197218071L) << 32 >>> 56);
      int var6 = (int)(var10001 << 40 >>> 40);

      byte var7 = var1.equals(a(-1066123380 - -((char)-27273), -1066123380 - -21415, (int)var2)) ? (byte)1
         : var1.equals(a(-1066123380 - -((char)-27262), 1066123380 - (char)-18347, (int)var2)) ? (byte)2
         : var1.equals(a(-1066123380 - -((char)-27261), 1066123380 - 28288, (int)var2)) ? (byte)3 : (byte)0;
      if (R[var0][var7] == null) {
         R[var0][var7] = U(var4, (byte)var5, var0, var7, var6);
      }

      return R[var0][var7];
   }

   public static KnifeModels.Model get(int var0, String var1, String var2) {
      long var3 = 58358979748356L;
      long var10001 = var3 ^ 18874415370813L;
      int var5 = (int)((var3 ^ 18874415370813L) >>> 32);
      int var6 = (int)((var3 ^ 18874415370813L) << 32 >>> 56);
      int var7 = (int)(var10001 << 40 >>> 40);
      if (KnifeCamos.find(var0, var2) == null) {
         return get(var0, var1);
      } else {
         if (D[var0] == null) {
            KnifeModels.Model var8 = U(var5, (byte)var6, var0, 4, var7);
            D[var0] = new KnifeModels.Model(var8.C.undercoat(), var8.H == null ? null : var8.H.undercoat(), var8.O == null ? null : var8.O.undercoat());
         }

         return D[var0];
      }
   }

   private static KnifeModels.Model U(int var0, byte var1, int var2, int var3, int var4) {
      KnifeHelper_V.b var56 = null;
      float var63 = 0.0F;
      KnifeHelper_V.b var57 = null;
      KnifeHelper_V.b var59 = null;
      float var66 = 0.0F;
      float var76 = 0.0F;
      KnifeHelper_V.b var60 = null;
      float var67 = 0.0F;
      KnifeHelper_V.b var61 = null;
      float var69 = 0.0F;
      long var5 = (long)var0 << 32 | (long)var1 << 56 >>> 32 | (long)var4 << 40 >>> 40;
      long var7 = var5 ^ 73070620489494L;
      int var9 = (int)((var5 ^ 96345044408300L) >>> 32);
      int var10 = (int)((var5 ^ 96345044408300L) << 32 >>> 48);
      long var10001 = var5 ^ 96345044408300L;
      int var11 = (int)(var10001 << 48 >>> 48);
      KnifeHelper_V.b var12 = new KnifeHelper_V.b();

      int var13;
      int var52;
      label331: {
         var13 = switch (var3) {
            case 1 -> a(30137, 5135881726213274901L ^ var5);
            case 2 -> a(26023, 993928793943485697L ^ var5);
            case 3 -> a(23995, 6394616258419954960L ^ var5);
            default -> a(2914, 514036526832763858L ^ var5);
         };
         var52 = var3;
         if (var0 >= 0) {
            switch (var3) {
               case 1:
                  var52 = a(23688, 3663836778946466858L ^ var5);
                  break label331;
               case 2:
                  var52 = a(23824, 635561600644388279L ^ var5);
                  break label331;
               case 3:
                  var52 = a(22760, 277929985667010632L ^ var5);
                  break label331;
               default:
                  var52 = 1705;
            }
         }

         var52 = a(var52, 8695431008937332282L ^ var5);
      }

      int var14;
      label335: {
         var14 = var52;
         var52 = var3;
         if (var4 > 0) {
            switch (var3) {
               case 1:
                  var52 = a(15759, 6058771922930890038L ^ var5);
                  break label335;
               case 2:
                  var52 = a(31895, 1174638074212955180L ^ var5);
                  break label335;
               case 3:
                  var52 = a(30977, 1218902662244053417L ^ var5);
                  break label335;
               default:
                  var52 = var2;
            }
         }

         if (var4 >= 0) {
            if (var52 == 0) {
               var52 = a(14322, 8441938708446936899L ^ var5);
               break label335;
            }

            var52 = var2;
         }

         if (var1 > 0) {
            if (var52 == 1) {
               var52 = a(27621, 2814675329635787599L ^ var5);
               break label335;
            }

            var52 = var2;
         }

         if (var4 >= 0) {
            if (var52 == 2) {
               var52 = a(6687, 1243520979303355042L ^ var5);
               break label335;
            }

            var52 = var2;
         }

         if (var1 > 0) {
            if (var52 == 3) {
               var52 = a(22044, 2813879017902317222L ^ var5);
               break label335;
            }

            var52 = 27227;
         }

         var52 = a(var52, 5174002993791247081L ^ var5);
      }

      int var15 = var52;
      int var16 = a(16967, 1093723445422394111L ^ var5);
      var52 = var3;
      if (var0 > 0) {
         if (var3 == 4) {
            var13 = -1;
            var14 = -1;
            var15 = -1;
         }

         var52 = var2;
      }

      if (var4 > 0) {
         if (var52 == 0) {
            float[][] var62 = new float[a(26412, 8494779091507195785L ^ var5)][];
            var62[0] = new float[]{0.09F, -0.035F, 0.033F};
            var62[1] = new float[]{0.135F, -0.047F, 0.05F};
            var62[2] = new float[]{0.18F, -0.046F, 0.071F};
            var62[3] = new float[]{0.23F, -0.016F, 0.104F};
            var62[4] = new float[]{0.275F, 0.033F, 0.119F};
            var62[5] = new float[]{0.31F, 0.082F, 0.128F};
            var62[a(23295, 5975153465477403227L ^ var5)] = new float[]{0.325F, 0.139F, 0.139F};
            var12.blade(B(var62, var9, var10, (short)var11), 0.01F, var13, var14);
            var12.material(0.15F).grip(0.0F, -0.135F, 0.102F, 0.037F, 0.022F, var16);
            int var17 = 0;

            float var10002;
            float var10003;
            float var10004;
            while (true) {
               if (var17 < a(13379, 7195983175174257911L ^ var5)) {
                  var56 = var12;
                  var63 = -0.007F;
                  var10002 = -0.105F;
                  var10003 = (float)var17;
                  var10004 = 0.033F;
                  if (var1 <= 0) {
                     break;
                  }

                  var10002 = -0.105F + var10003 * 0.033F;
                  int var10007 = var17;
                  if (var1 > 0) {
                     var10007 = var17 % 2 == 0 ? a(5490, 5671617072530251214L ^ var5) : var16;
                  }

                  var12.box(-0.007F, var10002, 0.0F, 0.06F, 0.009F, 0.046F, var10007);
                  var17++;
                  if (var4 > 0) {
                     continue;
                  }
               }

               var56 = var12.material(0.9F);
               var63 = 0.004F;
               var10002 = -0.181F;
               var10003 = 0.041F;
               var10004 = 0.009F;
               break;
            }

            var56.ring(var63, var10002, var10003, var10004, var13);
            float[] var25 = new float[]{-0.103F, 0.072F};
            int var18 = var25.length;
            int var19 = 0;

            while (true) {
               if (var19 < var18) {
                  float var20 = var25[var19];
                  if (var1 <= 0) {
                     break;
                  }

                  label280: {
                     for (int var24 : new int[]{-1, 1}) {
                        var12.bolt(0.0F, var20, (float)var24 * 0.024F, 0.008F, var15);
                        if (var0 < 0) {
                           break label280;
                        }

                        if (var1 <= 0) {
                           break;
                        }
                     }

                     var19++;
                  }

                  if (var1 > 0) {
                     continue;
                  }
               }

               var12.box(0.008F, 0.1F, 0.0F, 0.086F, 0.015F, 0.032F, var13);
               break;
            }

            if (var1 > 0) {
               return new KnifeModels.Model(var12.build(), null, null);
            }
         }

         var52 = var2;
      }

      if (var0 > 0) {
         if (var52 == 1) {
            var12.blade(
               new float[][]{{0.103F, -0.021F, 0.021F}, {0.15F, -0.031F, 0.032F}, {0.3F, -0.033F, 0.025F}, {0.375F, -0.007F, 0.019F}, {0.419F, 0.01F, 0.01F}},
               0.009F,
               var13,
               var14
            );

            for (int var47 : new int[]{-1, 1}) {
               var12.bolt((float)var47 * 0.021F, 0.105F, (float)var47 * 0.012F, 0.01F, var14);
               if (var1 < 0) {
                  break;
               }
            }

            return new KnifeModels.Model(var12.build(), i(-1, var13, var7, var15), i(1, var13, var7, var15));
         }

         var52 = var2;
      }

      if (var4 > 0) {
         if (var52 == 2) {
            var12.blade(
               new float[][]{{0.1F, -0.042F, 0.041F}, {0.16F, -0.046F, 0.046F}, {0.35F, -0.046F, 0.046F}, {0.4F, -0.02F, 0.043F}, {0.485F, 0.043F, 0.043F}},
               0.012F,
               var13,
               var14
            );
            var12.material(0.1F).grip(0.0F, -0.19F, 0.1F, 0.032F, 0.025F, a(24910, 8813896096898263523L ^ var5));
            int var26 = 0;

            while (true) {
               if (var26 < a(24315, 7636558683319047786L ^ var5)) {
                  var57 = var12;
                  if (var1 <= 0) {
                     break;
                  }

                  var12.box(0.0F, -0.165F + (float)var26 * 0.028F, 0.0F, 0.067F, 0.007F, 0.051F, var16);
                  var26++;
                  if (var4 > 0) {
                     continue;
                  }
               }

               var12.material(0.85F).box(0.0F, 0.105F, 0.0F, 0.142F, 0.018F, 0.046F, var13);
               var12.ring(-0.087F, 0.108F, 0.025F, 0.006F, var13);
               var57 = var12;
               break;
            }

            var57.box(0.0F, -0.192F, 0.0F, 0.065F, 0.02F, 0.046F, var13);

            label247:
            for (int var43 : new int[]{-1, 1}) {
               if (var4 <= 0) {
                  return new KnifeModels.Model(var12.build(), null, null);
               }

               KnifeHelper_V.b var58 = var12;
               float var64 = -0.007F;
               float var71 = 0.256F;
               float var74 = (float)var43 * 0.0122F;
               float var77 = 0.014F;

               label245:
               while (true) {
                  var58.box(var64, var71, var74, var77, 0.159F, 0.001F, a(4247, 2212184693974030377L ^ var5));
                  int var48 = 0;

                  while (var48 < a(24775, 3755634521662761060L ^ var5)) {
                     var58 = var12;
                     var64 = -0.047F;
                     var71 = 0.178F;
                     var74 = (float)var48;
                     var77 = 0.021F;
                     if (var1 <= 0) {
                        continue label245;
                     }

                     var12.box(-0.047F, 0.178F + var74 * 0.021F, 0.0F, 0.007F, 0.01F, 0.008F, var14);
                     var48++;
                     if (var0 <= 0) {
                        break;
                     }
                  }

                  if (var1 <= 0) {
                     break label247;
                  }
                  break;
               }
            }

            if (var1 > 0) {
               return new KnifeModels.Model(var12.build(), null, null);
            }
         }

         var52 = var2;
      }

      if (var0 > 0) {
         if (var52 == 3) {
            float[][] var65 = new float[][]{
               {0.09F, -0.033F, 0.032F}, {0.15F, -0.035F, 0.041F}, {0.29F, -0.033F, 0.04F}, {0.358F, -0.01F, 0.025F}, {0.416F, 0.024F, 0.024F}
            };
            int var75 = var3;
            if (var1 >= 0) {
               var75 = var3 == 0 ? a(4732, 8680311666526378703L ^ var5) : var13;
            }

            var12.blade(var65, 0.012F, var75, var14);
            var12.material(0.08F).grip(0.0F, -0.166F, 0.088F, 0.029F, 0.024F, a(18209, 549768862514483094L ^ var5));
            int var28 = 0;

            float var73;
            label218: {
               float var78;
               float var10005;
               float var10006;
               while (true) {
                  if (var28 < a(10738, 7650954712197882205L ^ var5)) {
                     var59 = var12;
                     var66 = 0.0F;
                     var73 = -0.148F + (float)var28 * 0.023F;
                     var76 = 0.0F;
                     var78 = 0.06F;
                     var10005 = 0.012F;
                     var10006 = 0.049F;
                     if (var1 <= 0) {
                        break;
                     }

                     int var81;
                     label212: {
                        var81 = var28;
                        if (var0 >= 0) {
                           if (var28 % 2 == 0) {
                              var81 = var15;
                              break label212;
                           }

                           var81 = var15;
                        }

                        var81 = dev.purxiy.features.knife.KnifeHelper_V.tint(var81, 0.64F);
                     }

                     var12.box(0.0F, var73, 0.0F, 0.06F, 0.012F, 0.049F, var81);

                     for (int var49 : new int[]{-1, 1}) {
                        var60 = var12;
                        var67 = (float)var49 * 0.027F;
                        var73 = -0.148F;
                        if (var0 < 0) {
                           break label218;
                        }

                        var12.box(var67, -0.148F + (float)var28 * 0.023F, 0.0F, 0.005F, 0.014F, 0.04F, var16);
                        if (var1 < 0) {
                           break;
                        }
                     }

                     var28++;
                     if (var0 >= 0) {
                        continue;
                     }
                  }

                  var12.material(0.8F).box(0.0F, 0.1F, 0.0F, 0.109F, 0.017F, 0.042F, var13);
                  var59 = var12;
                  var66 = 0.0F;
                  var73 = -0.173F;
                  var76 = 0.0F;
                  var78 = 0.058F;
                  var10005 = 0.023F;
                  var10006 = 0.044F;
                  break;
               }

               var59.box(var66, var73, var76, var78, var10005, var10006, var13);
               var60 = var12;
               var67 = 0.0F;
               var73 = -0.195F;
            }

            var60.ring(var67, var73, 0.014F, 0.004F, var13);

            for (int var45 : new int[]{-1, 1}) {
               if (var0 < 0) {
                  return new KnifeModels.Model(var12.build(), null, null);
               }

               var12.box(-0.01F, 0.24F, (float)var45 * 0.0123F, 0.009F, 0.116F, 0.001F, a(6008, 8015406913252777934L ^ var5));
               if (var1 < 0) {
                  break;
               }
            }

            if (var0 >= 0) {
               return new KnifeModels.Model(var12.build(), null, null);
            }
         }

         var52 = var3;
      }

      if (var1 >= 0) {
         var52 = var52 == 0 ? a(2584, 4046261259213685384L ^ var5) : var13;
      }

      int var30 = var52;
      float[][] var68 = new float[a(13379, 7195983175174257911L ^ var5)][];
      var68[0] = new float[]{0.09F, -0.024F, 0.024F};
      var68[1] = new float[]{0.16F, -0.077F, 0.06F};
      var68[2] = new float[]{0.213F, -0.053F, 0.086F};
      var68[3] = new float[]{0.26F, -0.06F, 0.039F};
      var68[4] = new float[]{0.335F, -0.02F, 0.05F};
      var68[5] = new float[]{0.43F, 0.019F, 0.019F};
      int var79 = var3;
      if (var0 >= 0) {
         var79 = var3 == 0 ? a(7201, 5161195456049665152L ^ var5) : var14;
      }

      var12.blade(var68, 0.022F, var30, var79);
      var12.material(0.25F).grip(0.0F, -0.175F, 0.073F, 0.025F, 0.023F, a(28060, 8577021281783031093L ^ var5));
      int var35 = 0;

      label178: {
         while (var35 < a(13379, 7195983175174257911L ^ var5)) {
            var61 = var12;
            var69 = 0.0F;
            if (var4 < 0) {
               break label178;
            }

            var12.box(0.0F, -0.147F + (float)var35 * 0.034F, 0.0F, 0.051F, 0.011F, 0.049F, a(5533, 897339325845921064L ^ var5));
            var35++;
            if (var1 <= 0) {
               break;
            }
         }

         var61 = var12;
         var69 = 0.85F;
      }

      var61.material(var69).blade(new float[][]{{0.066F, -0.1F, 0.1F}, {0.092F, -0.083F, 0.083F}, {0.12F, -0.042F, 0.042F}}, 0.02F, var15, var14);
      var12.blade(new float[][]{{-0.225F, 0.0F, 0.0F}, {-0.184F, -0.034F, 0.034F}, {-0.152F, -0.015F, 0.015F}}, 0.024F, var30, var14);

      for (int var50 : new int[]{-1, 1}) {
         var12.bolt(0.0F, 0.087F, (float)var50 * 0.021F, 0.02F, var13);
         var12.bolt(0.0F, 0.087F, (float)var50 * 0.022F, 0.01F, var15);
         if (var1 < 0) {
            break;
         }
      }

      return new KnifeModels.Model(var12.build(), null, null);
   }

   private static float[][] B(float[][] var0, int var1, int var2, short var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      float[][] var6 = new float[(var0.length - 1) * a(13379, 7195928886987139867L ^ var4) + 1][3];
      int var7 = 0;

      float[][] var10000;
      while (true) {
         if (var7 < var6.length) {
            var10000 = var0;
            if (var2 < 0) {
               break;
            }

            int var8 = Math.min(var0.length - 2, var7 / a(13379, 7195928886987139867L ^ var4));
            float var9 = (float)(var7 - var8 * a(13379, 7195928886987139867L ^ var4)) / 6.0F;
            int var10 = 0;

            int var10001;
            label27: {
               while (var10 < 3) {
                  float var11 = var0[Math.max(0, var8 - 1)][var10];
                  float var12 = var0[var8][var10];
                  float var13 = var0[var8 + 1][var10];
                  float var14 = var0[Math.min(var0.length - 1, var8 + 2)][var10];
                  var10000 = var6;
                  var10001 = var7;
                  if (var3 > 0) {
                     break label27;
                  }

                  var6[var7][var10] = 0.5F
                     * (
                        2.0F * var12
                           + (-var11 + var13) * var9
                           + (2.0F * var11 - 5.0F * var12 + 4.0F * var13 - var14) * var9 * var9
                           + (-var11 + 3.0F * var12 - 3.0F * var13 + var14) * var9 * var9 * var9
                     );
                  var10++;
                  if (var1 <= 0) {
                     break;
                  }
               }

               var10000 = var6;
               var10001 = var7;
            }

            var10000[var10001][2] = Math.max(var6[var7][1], var6[var7][2]);
            var7++;
            if (var1 > 0) {
               continue;
            }
         }

         var10000 = var6;
         break;
      }

      return var10000;
   }

   private static KnifeHelper_V i(int var0, int var1, long var2, int var4) {
      KnifeHelper_V.b var5 = new KnifeHelper_V.b();
      float var6 = (float)var0 * 0.026F;
      var5.material(0.8F).grip(var6, -0.204F, 0.108F, 0.021F, 0.018F, var1);
      var5.material(0.3F).box(var6, -0.046F, 0.0F, 0.032F, 0.239F, 0.038F, a(10116, 7976903259547555885L ^ var2));
      int var7 = 0;

      int[] var10000;
      while (true) {
         if (var7 < a(13379, 7195915370720545761L ^ var2)) {
            var10000 = new int[]{-1, 1};
            if (var2 <= 1L) {
               break;
            }

            int[] var8 = var10000;
            int var9 = var8.length;
            int var10 = 0;

            label51: {
               while (var10 < var9) {
                  int var11 = var8[var10];
                  if (var2 < 1L) {
                     break label51;
                  }

                  var5.material(0.7F).bolt(var6, -0.153F + (float)var7 * 0.039F, (float)var11 * 0.0195F, 0.008F, var4);
                  var5.bolt(var6, -0.153F + (float)var7 * 0.039F, (float)var11 * 0.02F, 0.0048F, a(3956, 4534875798460068044L ^ var2));
                  var10++;
                  if (var2 <= 1L) {
                     break;
                  }
               }

               var7++;
            }

            if (var2 >= 0L) {
               continue;
            }
         }

         var10000 = new int[]{-1, 1};
         break;
      }

      int[] var12 = var10000;
      int var13 = var12.length;
      int var14 = 0;

      while (true) {
         if (var14 < var13) {
            int var15 = var12[var14];
            if (var2 < 0L) {
               break;
            }

            var5.bolt(var6, 0.101F, (float)var15 * 0.019F, 0.01F, var4);
            var14++;
            if (var2 >= 1L) {
               continue;
            }
         }

         if (var2 <= 1L) {
            return var5.build();
         }

         var5.box(var6, -0.204F, 0.0F, 0.038F, 0.015F, 0.038F, var4);
         break;
      }

      if (var0 == 1) {
         var5.box(var6, -0.22F, 0.0F, 0.011F, 0.026F, 0.015F, var1);
      }

      return var5.build();
   }
   static {
      long var13 = 113685132334975L;
      String[] var11 = new String[13];
      int var9 = 0;
      String var8 = "fØ\u0013ë\u00ad\u0001\u009e\u0090\u0084ìç=N\u0003\bØ\u008f½\t\u001a^(\u000e\u0016,²Ø·F?ñ ê\u008f\u0098¸\u0090V\u0099r¡jTÃ\u0003K\f,\u0002ÌÎpCÖ£\u000e*à¤\bÃù¶¹düK\u0013\t/\u000b\u0080\u000fD\u008fi\u0007\u008d\u0011gdekì\r{\u0003\u0084\u0016\u0007.¡wæíÓ\b\n9\nÊÛ\u0090\u009cî\u0004DÌP¾\u0007'NCú±¢ë\u0014\u008a\u0002\u008bÊH¦¶v.´?ùX]äIô\u007fº%";
      int var10 = "fØ\u0013ë\u00ad\u0001\u009e\u0090\u0084ìç=N\u0003\bØ\u008f½\t\u001a^(\u000e\u0016,²Ø·F?ñ ê\u008f\u0098¸\u0090V\u0099r¡jTÃ\u0003K\f,\u0002ÌÎpCÖ£\u000e*à¤\bÃù¶¹düK\u0013\t/\u000b\u0080\u000fD\u008fi\u0007\u008d\u0011gdekì\r{\u0003\u0084\u0016\u0007.¡wæíÓ\b\n9\nÊÛ\u0090\u009cî\u0004DÌP¾\u0007'NCú±¢ë\u0014\u008a\u0002\u008bÊH¦¶v.´?ùX]äIô\u007fº%"
         .length();
      char var7 = 14;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var12;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var12 % 7) {
                     case 0 -> 98;
                     case 1 -> 62;
                     case 2 -> 87;
                     case 3 -> 6;
                     case 4 -> 33;
                     case 5 -> 38;
                     default -> 106;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var12;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var50;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     b = new String[13];
                     long[] var4 = new long[35];
                     int var1 = 0;
                     String var2 = "nÀb\u008bú!Ðdæ\u009f\u0015x±\u0093\n+®\nYz¸Ý[üP\u0080°\u009f\u0099·\u001dB!B±»\u0006!_ë\u0094\u0013\u009bÊL\u008c\u001b·Wé\u009eäÈòØü\u0082dDÇ\u0014ù\u0096³¤ûÙSGa\u009fÖWGøø\u0010·Ê\u008b\u008b,l\n7ÜÔ\u0098\u0086}\u0083Ö09l\u008bËÐ\u0086«Ôè \u008e¼+ÿßX~\u0001Î¡Ë3\u0082\u008aÊ¹DK%Ë>ûË]\u001b~ô\u0005YØ\u0083D9ðy¸þ¢\u009d\u0095®³Ç\u0084ü(\u0099Ï%Xà\u00ad\u000bª÷ÕÐ@ÅÂÈ»ÍHÈÂ\u0011³ªeGu\u001bÙ\u001eô°Yö×\u000b/<\u0095p\u0001ô-\u008dñ -å}óq8\t\u0006=8°Mé\u0082Ly\u008d÷\u0088§X\u0001Î\u0080Ô\u0010zÖ\u0002Ë\u0099¹Ð\u00ad\u0080ì\u000b\u0092e½À\u001fÝ\u0016a\u001f\t2\u001d\u0099\u001cY\u0006\u0011\u0093\u0010Á¤É´9¿`\u0088\u0005c Öñ$";
                     int var3 = "nÀb\u008bú!Ðdæ\u009f\u0015x±\u0093\n+®\nYz¸Ý[üP\u0080°\u009f\u0099·\u001dB!B±»\u0006!_ë\u0094\u0013\u009bÊL\u008c\u001b·Wé\u009eäÈòØü\u0082dDÇ\u0014ù\u0096³¤ûÙSGa\u009fÖWGøø\u0010·Ê\u008b\u008b,l\n7ÜÔ\u0098\u0086}\u0083Ö09l\u008bËÐ\u0086«Ôè \u008e¼+ÿßX~\u0001Î¡Ë3\u0082\u008aÊ¹DK%Ë>ûË]\u001b~ô\u0005YØ\u0083D9ðy¸þ¢\u009d\u0095®³Ç\u0084ü(\u0099Ï%Xà\u00ad\u000bª÷ÕÐ@ÅÂÈ»ÍHÈÂ\u0011³ªeGu\u001bÙ\u001eô°Yö×\u000b/<\u0095p\u0001ô-\u008dñ -å}óq8\t\u0006=8°Mé\u0082Ly\u008d÷\u0088§X\u0001Î\u0080Ô\u0010zÖ\u0002Ë\u0099¹Ð\u00ad\u0080ì\u000b\u0092e½À\u001fÝ\u0016a\u001f\t2\u001d\u0099\u001cY\u0006\u0011\u0093\u0010Á¤É´9¿`\u0088\u0005c Öñ$"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var28 = var1++;
                        long var39 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var13;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var0 >= var3) {
                                    c = var4;
                                    d = new Integer[35];
                                    u = new String[]{
                                       a(-1642962450 + -7325, 1642962450 + 19571, (int)var13),
                                       a(-1642962450 + -7323, -1642962450 + -1481, (int)var13),
                                       a(-1642962450 + -7313, 1642962450 + 21004, (int)var13),
                                       a(-1642962450 + -7319, -1642962450 + -15744, (int)var13),
                                       a(-1642962450 + -7321, -1642962450 + -13866, (int)var13)
                                    };
                                    i = new String[]{
                                       a(-1642962450 + -7326, -1642962450 - -6061, (int)var13),
                                       a(-1642962450 + -7322, 1642962450 + 3763, (int)var13),
                                       a(-1642962450 + -7320, -1642962450 + -10182, (int)var13),
                                       a(-1642962450 + -7316, -1642962450 + -14679, (int)var13),
                                       a(-1642962450 + -7314, -1642962450 + -3635, (int)var13)
                                    };
                                    R = new KnifeModels.Model[5][4];
                                    D = new KnifeModels.Model[5];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u0099V\u009e¯\u0089Å\u001c\u0017îþóÐ~>D\u0089";
                                 var3 = "\u0099V\u009e¯\u0089Å\u001c\u0017îþóÐ~>D\u0089".length();
                                 var0 = 0;
                           }

                           int var30 = var0;
                           var0 += 8;
                           var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var28 = var1++;
                           var39 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var50;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "ÓÅ¥%:1+¸ñÛ\u0010Üfuws\f¬O!g¥>7öj;";
                  var10 = "ÓÅ¥%:1+¸ñÛ\u0010Üfuws\f¬O!g¥>7öj;".length();
                  var7 = '\n';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -28119) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 218;
            case 1 -> 160;
            case 2 -> 171;
            case 3 -> 181;
            case 4 -> 14;
            case 5 -> 147;
            case 6 -> 70;
            case 7 -> 134;
            case 8 -> 129;
            case 9 -> 16;
            case 10 -> 13;
            case 11 -> 23;
            case 12 -> 229;
            case 13 -> 31;
            case 14 -> 26;
            case 15 -> 80;
            case 16 -> 17;
            case 17 -> 38;
            case 18 -> 111;
            case 19 -> 219;
            case 20 -> 213;
            case 21 -> 118;
            case 22 -> 193;
            case 23 -> 163;
            case 24 -> 60;
            case 25 -> 188;
            case 26 -> 251;
            case 27 -> 27;
            case 28 -> 54;
            case 29 -> 205;
            case 30 -> 105;
            case 31 -> 162;
            case 32 -> 248;
            case 33 -> 236;
            case 34 -> 72;
            case 35 -> 234;
            case 36 -> 41;
            case 37 -> 103;
            case 38 -> 121;
            case 39 -> 177;
            case 40 -> 227;
            case 41 -> 59;
            case 42 -> 240;
            case 43 -> 139;
            case 44 -> 197;
            case 45 -> 184;
            case 46 -> 235;
            case 47 -> 36;
            case 48 -> 79;
            case 49 -> 2;
            case 50 -> 204;
            case 51 -> 64;
            case 52 -> 30;
            case 53 -> 133;
            case 54 -> 200;
            case 55 -> 93;
            case 56 -> 150;
            case 57 -> 165;
            case 58 -> 191;
            case 59 -> 182;
            case 60 -> 143;
            case 61 -> 242;
            case 62 -> 18;
            case 63 -> 231;
            case 64 -> 244;
            case 65 -> 53;
            case 66 -> 96;
            case 67 -> 202;
            case 68 -> 83;
            case 69 -> 48;
            case 70 -> 112;
            case 71 -> 94;
            case 72 -> 19;
            case 73 -> 214;
            case 74 -> 5;
            case 75 -> 9;
            case 76 -> 116;
            case 77 -> 75;
            case 78 -> 174;
            case 79 -> 159;
            case 80 -> 33;
            case 81 -> 95;
            case 82 -> 52;
            case 83 -> 119;
            case 84 -> 122;
            case 85 -> 249;
            case 86 -> 117;
            case 87 -> 194;
            case 88 -> 86;
            case 89 -> 158;
            case 90 -> 196;
            case 91 -> 224;
            case 92 -> 210;
            case 93 -> 74;
            case 94 -> 98;
            case 95 -> 15;
            case 96 -> 199;
            case 97 -> 90;
            case 98 -> 92;
            case 99 -> 243;
            case 100 -> 106;
            case 101 -> 152;
            case 102 -> 78;
            case 103 -> 221;
            case 104 -> 215;
            case 105 -> 180;
            case 106 -> 87;
            case 107 -> 110;
            case 108 -> 151;
            case 109 -> 192;
            case 110 -> 126;
            case 111 -> 73;
            case 112 -> 124;
            case 113 -> 67;
            case 114 -> 50;
            case 115 -> 239;
            case 116 -> 65;
            case 117 -> 39;
            case 118 -> 115;
            case 119 -> 63;
            case 120 -> 127;
            case 121 -> 77;
            case 122 -> 108;
            case 123 -> 88;
            case 124 -> 146;
            case 125 -> 209;
            case 126 -> 166;
            case 127 -> 69;
            case 128 -> 241;
            case 129 -> 220;
            case 130 -> 153;
            case 131 -> 62;
            case 132 -> 120;
            case 133 -> 203;
            case 134 -> 173;
            case 135 -> 71;
            case 136 -> 172;
            case 137 -> 82;
            case 138 -> 57;
            case 139 -> 44;
            case 140 -> 178;
            case 141 -> 114;
            case 142 -> 66;
            case 143 -> 91;
            case 144 -> 85;
            case 145 -> 168;
            case 146 -> 81;
            case 147 -> 49;
            case 148 -> 254;
            case 149 -> 84;
            case 150 -> 225;
            case 151 -> 217;
            case 152 -> 140;
            case 153 -> 45;
            case 154 -> 136;
            case 155 -> 6;
            case 156 -> 25;
            case 157 -> 76;
            case 158 -> 8;
            case 159 -> 149;
            case 160 -> 167;
            case 161 -> 47;
            case 162 -> 156;
            case 163 -> 68;
            case 164 -> 11;
            case 165 -> 144;
            case 166 -> 211;
            case 167 -> 189;
            case 168 -> 109;
            case 169 -> 0;
            case 170 -> 245;
            case 171 -> 230;
            case 172 -> 142;
            case 173 -> 135;
            case 174 -> 7;
            case 175 -> 100;
            case 176 -> 226;
            case 177 -> 101;
            case 178 -> 250;
            case 179 -> 255;
            case 180 -> 137;
            case 181 -> 37;
            case 182 -> 223;
            case 183 -> 21;
            case 184 -> 169;
            case 185 -> 232;
            case 186 -> 35;
            case 187 -> 3;
            case 188 -> 107;
            case 189 -> 1;
            case 190 -> 247;
            case 191 -> 43;
            case 192 -> 154;
            case 193 -> 102;
            case 194 -> 104;
            case 195 -> 233;
            case 196 -> 132;
            case 197 -> 130;
            case 198 -> 157;
            case 199 -> 238;
            case 200 -> 46;
            case 201 -> 201;
            case 202 -> 34;
            case 203 -> 186;
            case 204 -> 24;
            case 205 -> 187;
            case 206 -> 161;
            case 207 -> 145;
            case 208 -> 61;
            case 209 -> 253;
            case 210 -> 155;
            case 211 -> 164;
            case 212 -> 206;
            case 213 -> 179;
            case 214 -> 99;
            case 215 -> 198;
            case 216 -> 208;
            case 217 -> 29;
            case 218 -> 40;
            case 219 -> 4;
            case 220 -> 10;
            case 221 -> 216;
            case 222 -> 207;
            case 223 -> 237;
            case 224 -> 51;
            case 225 -> 228;
            case 226 -> 55;
            case 227 -> 138;
            case 228 -> 125;
            case 229 -> 212;
            case 230 -> 195;
            case 231 -> 170;
            case 232 -> 22;
            case 233 -> 176;
            case 234 -> 32;
            case 235 -> 183;
            case 236 -> 89;
            case 237 -> 56;
            case 238 -> 28;
            case 239 -> 42;
            case 240 -> 131;
            case 241 -> 141;
            case 242 -> 12;
            case 243 -> 190;
            case 244 -> 123;
            case 245 -> 252;
            case 246 -> 97;
            case 247 -> 113;
            case 248 -> 185;
            case 249 -> 148;
            case 250 -> 58;
            case 251 -> 20;
            case 252 -> 175;
            case 253 -> 246;
            case 254 -> 222;
            default -> 128;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30856;
      if (var3 < 0 || var3 >= d.length) {
         return 6;
      }
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static record Model(KnifeHelper_V C, KnifeHelper_V H, KnifeHelper_V O) {
      public KnifeHelper_V posed(int var1, KnifeDraw2.Inner_a var2) {
         return this.posed(KnifeSignature2.inHand(var1, var2, new Matrix4f()), var2.handleA(), var2.handleB());
      }

      public KnifeHelper_V posed(Matrix4f var1, float var2, float var3) {
         KnifeHelper_V.b var4 = new KnifeHelper_V.b();
         var4.append(this.C, var1);
         if (this.H != null) {
            var4.append(this.H, KnifeModels.hinge(new Matrix4f(var1), -1, var2));
         }

         if (this.O != null) {
            var4.append(this.O, KnifeModels.hinge(new Matrix4f(var1), 1, var3));
         }

         return var4.build();
      }

      public KnifeHelper_V blade() {
         return this.C;
      }

      public KnifeHelper_V handleA() {
         return this.H;
      }

      public KnifeHelper_V handleB() {
         return this.O;
      }
   }
}
