package dev.purxiy.features.skins3d;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.EnumMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_1306;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_572.class_573;
import org.joml.Vector3f;

public final class Skins3dISO885913 {
   private static final Int2ObjectMap<Skins3dISO885913.Inner_e> x;
   private static final Map<SkinPreset, Skins3dListener_Y> v;
   private static final Map<Skins3dISO885912.Inner_r, Skins3dHelper_T.o> D;
   private static final dev.purxiy.features.skins3d.Skins3dISO88591 e;
   private static final Skins3dHelper_M G;
   private static final Skins3dHelper_M k;
   private static final Skins3dHelper_S.Inner_o W;
   private static final Vector3f b;
   private static final float g = 2.1333334F;
   private static long I;
   private static int n;
   private static final class_630[] j;
   private static final Map<class_10055, Skins3dHelper_G> V;
   private static final long[] a;
   private static final Integer[] c;
   private static final long d;

   private Skins3dISO885913() {
   }

   public static void extract(class_11890 var0, class_10055 var1) {
      long var2 = 57455603522383L;
      long var4 = var2 ^ 14465140358441L;
      long var8 = var2 ^ 36207992010836L;
      long var10001 = var2 ^ 137315384877413L;
      int var10 = (int)((var2 ^ 137315384877413L) >>> 32);
      int var11 = (int)((var2 ^ 137315384877413L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      SkinPreset var18 = var1.field_53520 == null ? null : SkinPreset.sculpted(var1.field_53520.comp_1626().comp_3627());
      V.remove(var1);
      Skins3dListener_Y var19 = var18 == null ? null : v.get(var18);
      if (var19 != null) {
         Skins3dISO885913.Inner_e var20 = (Skins3dISO885913.Inner_e)x.get(var0.method_5628());
         long var21 = System.nanoTime();
         if (var20 == null) {
            var20 = new Skins3dISO885913.Inner_e();
            var20.b = var21;
            x.put(var0.method_5628(), var20);
         }

         float var23 = Math.min(0.1F, Math.max(0.0F, (float)(var21 - var20.b) / 1.0E9F));
         var20.b = var21;
         boolean var24 = var0.method_5765()
            || var0.method_5681()
            || var1.field_53412
            || var0.method_6113()
            || var1.field_53411
            || var1.field_53459
            || var1.field_53542;
         if (!var24) {
            float var27;
            boolean var10000;
            label128: {
               double var25 = var0.method_23318();
               var27 = var20.c ? (float)(var25 - var20.v) / Math.max(var23, 0.001F) / 20.0F : 0.0F;
               var20.v = var25;
               var20.c = true;
               if (var0 instanceof class_1657 var29 && var29.method_31549().field_7479) {
                  var10000 = true;
                  break label128;
               }

               var10000 = false;
            }

            boolean var28 = var10000;
            boolean var33 = !var0.method_24828() && !var28 && !var0.method_6101();
            if (var33) {
               if (var20.N == 0.0F) {
                  var20.D = Math.cos((double)var20.w) >= 0.0 ? -1.0F : 1.0F;
               }

               var20.N += var23;
            } else {
               if (var20.N > 0.32F) {
                  var20.J = 1.0F;
                  var20.G = Math.min(1.0F, 0.35F + (var20.N - 0.32F) / 0.9F);
               }

               var20.N = 0.0F;
            }

            var20.Y = d(var20.Y, var33 && var20.N > 0.09F ? 1.0F : 0.0F, var23, 9.0F);
            var20.f = d(var20.f, var27 > 0.02F ? 1.0F : 0.0F, var23, 7.0F);
            var20.C = d(var20.C, var0.method_5624() ? 1.0F : 0.0F, var23, 6.0F);
            var20.y = d(var20.y, var1.field_53410 ? 1.0F : 0.0F, var23, 10.0F);
            var20.J = Math.max(0.0F, var20.J - var23 / 0.38F);
            float var30 = var1.field_53450;
            float var31 = var20.U ? var30 - var20.M : 0.0F;
            if (Math.abs(var31) > 4.0F) {
               var31 = 0.0F;
            }

            var20.M = var30;
            var20.U = true;
            var20.w = (var20.w + var31 * 0.6662F * var19.cadence(var20.C)) % 6283.1855F;
            Skins3dHelper_G var32 = new Skins3dHelper_G();
            var32.L = var19;
            var32.W = Math.min(1.0F, var1.field_53451 * 1.25F);
            var32.H = var20.C;
            var32.N = var20.w;
            var32.f = var20.Y;
            var32.d = var20.f;
            var32.j = var20.D;
            var32.c = E(1.0F - var20.J, var8) * var20.G * (float)(var20.J > 0.0F ? 1 : 0);
            var32.U = var20.y;
            var32.V = var1.field_53328 / 20.0F;
            boolean var13 = var0 == class_310.method_1551().field_1724;
            c(var20, var4, var32, var19, var18, var23, var13);
            var32.p = var20.A;
            var32.k = var20.K;
            var32.R = var20.q;
            var32.h = h(var10, var1, (short)var11, (short)var12, class_1306.field_6183);
            var32.r = h(var10, var1, (short)var11, (short)var12, class_1306.field_6182);
            var32.u = var1.field_63604 > 0.0F;
            if (var18 == SkinPreset.B && var0 == class_310.method_1551().field_1724) {
               dev.purxiy.features.skins3d.Skins3dSounds.extract(var1, var32);
            }

            V.put(var1, var32);
            if (var21 - I > 5000000000L) {
               I = var21;
               x.values().removeIf(var4x -> {
                  boolean var5 = false;
                  return var21 - var4x.b > d;
               });
            }
         }
      }
   }

   private static void c(Skins3dISO885913.Inner_e var0, long var1, Skins3dHelper_G var3, Skins3dListener_Y var4, SkinPreset var5, float var6, boolean var7) {
      boolean var8 = false;
      int var9 = var3.W < 0.08F && var0.Y < 0.1F && var0.y < 0.5F ? 1 : 0;
      var0.A = var9 != 0 ? var0.A + var6 : 0.0F;
      int var10000 = var9;
      int var10001 = 0;
      if (var1 > 1L) {
         if (true) {
            if (var9 == 0) {
               var0.K = 0;
               var0.k = Math.max(var0.k, 2.5F);
            }

            var10000 = var0.K;
         }

         var10001 = 0;
      }

      label154: {
         label153: {
            label164: {
               if (var1 > 1L) {
                  if ((var10001 == 0)) {
                     if (var10000 != 0) {
                        var0.q = var0.q + var6 / var4.habitSeconds(var0.K);
                        if (!(var0.q >= 1.0F)) {
                           break label164;
                        }

                        var0.Q = var0.K;
                        var0.K = 0;
                        var0.k = 5.0F + ThreadLocalRandom.current().nextFloat() * 6.0F;
                        if (true) {
                           break label164;
                        }
                     }

                     var10000 = var9;
                  }

                  var10001 = 0;
               }

               if ((var10001) != 0) {
                  break label153;
               }

               if (var10000 != 0 && var4.habits() > 0) {
                  var0.k -= var6;
                  if (var0.k <= 0.0F) {
                     float var17;
                     var10000 = (var17 = var0.A - 2.5F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
                     var10001 = 0;
                     if (var1 < 0L) {
                        break label154;
                     }

                     if (false) {
                        break label153;
                     }

                     if (var10000 > 0) {
                        label166: {
                           int var10 = var4.habits();
                           var10000 = 0;
                           int var11 = 1 + ThreadLocalRandom.current().nextInt(var10);
                           if (var1 >= 1L) {
                              if (false) {
                                 break label166;
                              }

                              var10000 = var11;
                           }

                           label167: {
                              if (var1 >= 1L) {
                                 if (var10000 != var0.Q) {
                                    break label167;
                                 }

                                 var10000 = var10;
                              }

                              label168: {
                                 byte var16 = 0;
                                 if (var1 > 1L) {
                                    if (false) {
                                       break label168;
                                    }

                                    var16 = 1;
                                 }

                                 if (var1 >= 1L) {
                                    if (var10000 <= var16) {
                                       break label167;
                                    }

                                    var10000 = var11 % var10;
                                    var16 = 1;
                                 }

                                 var10000 += var16;
                              }

                              var11 = var10000;
                           }

                           var0.K = var11;
                        }

                        var0.q = 0.0F;
                     }
                  }
               }
            }

            var10000 = ((var7) ? 1 : 0);
         }

         var10001 = 0;
      }

      label169: {
         if (var1 > 1L) {
            if (var10001 == 0) {
               if (var10000 == 0) {
                  break label169;
               }

               var10000 = n;
            }

            var10001 = 0;
         }

         if (var1 >= 1L) {
            if (var10001 == 0) {
               if (var10000 <= 0) {
                  break label169;
               }

               var10000 = n;
            }

            var10001 = 0;
         }

         label170: {
            if (var1 > 0L) {
               if (var10001 != 0) {
                  break label170;
               }

               var10001 = var4.habits();
            }

            if (var10000 > var10001) {
               break label169;
            }

            var0.K = n;
            var0.q = 0.0F;
            var10000 = 0;
         }

         n = var10000;
      }

      if (var5 == SkinPreset.I && var7) {
         float var12 = Skins3dSounds2.sincePlayed();
         float var13 = var4.habitSeconds(1);
         if (var12 >= 0.0F && var12 < var13) {
            var0.K = 1;
            var0.q = var12 / var13;
         }
      }
   }

   private static boolean h(int var0, class_10055 var1, short var2, short var3, class_1306 var4) {
      boolean var7 = false;
      class_573 var8 = var4 == class_1306.field_6183 ? var1.field_55304 : var1.field_55306;
      boolean var9 = var1.field_63604 > 0.0F && var1.field_53408 == var4;
      return !var9 && !var1.field_53414 && (var8 == class_573.field_3409 || var8 == class_573.field_3410);
   }

   static boolean moves(class_10055 var0) {
      return V.get(var0) != null;
   }

   static void pose(class_591 var0, class_10055 var1, Skins3dISO885912.Inner_r var2) {
      long var3 = 24993557561374L;
      long var5 = var3 ^ 78974967880742L;
      int var7 = (int)((var3 ^ 40536908671022L) >>> 48);
      long var8 = (var3 ^ 40536908671022L) << 16 >>> 16;
      long var10 = var3 ^ 73982423552421L;
      Skins3dHelper_G var12 = V.get(var1);
      if (var12 != null && var12.L != null) {
         dev.purxiy.features.skins3d.Skins3dISO88591 var13 = y(var0, e, (short)var7, var8);
         Skins3dHelper_M var14 = Skins3dHelper_T.read(var13, G);
         Skins3dHelper_M var15 = k.set(var14);
         var12.L.move(var15, var14, var12);
         Skins3dHelper_T.write(var13, var15, o(var2, var5), 1.0F - var12.f);
         var12.L.finish(var13, var12);
         boolean var16 = var12.S != 0;
         if (var16) {
            Skins3dHelper_S.figure(var13, var12, W, b);
         }

         if (var1.field_53410) {
            var13.b[6] = var13.b[6] - 2.1333334F;
         }

         if (var13.finite()) {
            h(var0, var10, var13);
            if (var16) {
               dev.purxiy.features.skins3d.Skins3dSounds.attach(var0, var1, W, var13, b);
            }
         }
      }
   }

   static void uncrouch(class_591 var0) {
      var0.field_3391.field_3654 -= 0.5F;
      var0.field_3401.field_3654 -= 0.4F;
      var0.field_27433.field_3654 -= 0.4F;
      var0.field_3392.field_3655 -= 4.0F;
      var0.field_3397.field_3655 -= 4.0F;
      var0.field_3398.field_3656 -= 4.2F;
      var0.field_3391.field_3656 -= 3.2F;
      var0.field_3401.field_3656 -= 3.2F;
      var0.field_27433.field_3656 -= 3.2F;
   }

   private static Skins3dHelper_T.o o(Skins3dISO885912.Inner_r var0, long var1) {
      Skins3dHelper_T.o var4 = D.get(var0);
      boolean var3 = false;
      Skins3dHelper_T.o var10000 = var4;
      if (!var3) {
         if (var4 == null && !var3) {
            int var5 = D.size();
            short var10001 = 12835;
            long var10002 = 8892602255637789694L ^ var1;
            if (var5 > 32) {
               D.clear();
            }

            var4 = Skins3dHelper_T.o.of(var0.y, var0.R[4], var0.n);
            D.put(var0, var4);
         }

         var10000 = var4;
      }

      return var10000;
   }

   private static class_630[] o(char var0, int var1, int var2, class_591 var3) {
      long var4 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48;
      j[0] = var3.field_3398;
      j[1] = var3.field_3391;
      j[2] = var3.field_3401;
      j[3] = var3.field_27433;
      j[4] = var3.field_3392;
      j[5] = var3.field_3397;
      j[a(21760, 2756266586429352179L ^ var4)] = var3.method_63512();
      return j;
   }

   private static dev.purxiy.features.skins3d.Skins3dISO88591 y(class_591 var0, dev.purxiy.features.skins3d.Skins3dISO88591 var1, short var2, long var3) {
      long var5 = (long)var2 << 48 | var3 << 16 >>> 16;
      long var10001 = var5 ^ 133928076705828L;
      int var7 = (int)((var5 ^ 133928076705828L) >>> 48);
      int var8 = (int)((var5 ^ 133928076705828L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      class_630[] var11 = o((char)var7, var8, var9, var0);
      boolean var10 = false;
      int var12 = 0;

      dev.purxiy.features.skins3d.Skins3dISO88591 var14;
      while (true) {
         if (var12 < a(2930, 1483973921408038566L ^ var5)) {
            class_630 var13 = var11[var12];
            float[] var10000 = var1.V;
            int var15 = var12;
            float var10002 = var13.field_3657;
            if (var2 >= 0) {
               var1.V[var12] = var13.field_3657;
               var1.b[var12] = var13.field_3656;
               var14 = var1;
               if (var10) {
                  break;
               }

               var10000 = var1.F;
               var15 = var12;
               var10002 = var13.field_3655;
            }

            var10000[var15] = var10002;
            var1.d[var12] = var13.field_3654;
            var1.D[var12] = var13.field_3675;
            var1.v[var12] = var13.field_3674;
            var1.N[var12] = var13.field_37938;
            var1.z[var12] = var13.field_37939;
            var1.x[var12] = var13.field_37940;
            var1.y[var12] = ((dev.purxiy.core.input.InputListener_Q)(Object)var13).purxiy$bend();
            var12++;
            if (!var10) {
               continue;
            }
         }

         var14 = var1;
         break;
      }

      return var14;
   }

   private static void h(class_591 var0, long var1, dev.purxiy.features.skins3d.Skins3dISO88591 var3) {
      long var10001 = var1 ^ 33371147860399L;
      int var4 = (int)((var1 ^ 33371147860399L) >>> 48);
      int var5 = (int)((var1 ^ 33371147860399L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      class_630[] var8 = o((char)var4, var5, var6, var0);
      boolean var7 = false;
      int var9 = 0;

      while (true) {
         short var11 = 27472;
         long var10002 = 6028480897880993549L ^ var1;
         if (var9 < 7) {
            class_630 var10 = var8[var9];
            if (var1 > 0L) {
               if (var7) {
                  break;
               }

               var10.field_3657 = var3.V[var9];
            }

            var10.field_3656 = var3.b[var9];
            var10.field_3655 = var3.F[var9];
            var10.field_3654 = var3.d[var9];
            var10.field_3675 = var3.D[var9];
            var10.field_3674 = var3.v[var9];
            var10.field_37938 = var3.N[var9];
            var10.field_37939 = var3.z[var9];
            var10.field_37940 = var3.x[var9];
            var9++;
            if (!var7) {
               continue;
            }
         }

         ((dev.purxiy.core.input.InputListener_Q)(Object)var0.field_3401).purxiy$bend(var3.y[2], -1.0F);
         if (var1 > 0L) {
            ((dev.purxiy.core.input.InputListener_Q)(Object)var0.field_27433).purxiy$bend(var3.y[3], -1.0F);
            ((dev.purxiy.core.input.InputListener_Q)(Object)var0.field_3392).purxiy$bend(var3.y[4], 1.0F);
            ((dev.purxiy.core.input.InputListener_Q)(Object)var0.field_3397).purxiy$bend(var3.y[5], 1.0F);
         }
         break;
      }
   }

   static void devHabit(int var0) {
      n = var0;
   }

   public static void clear() {
      V.clear();
      x.clear();
   }

   private static float d(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp((double)(-var2 * var3)));
   }

   private static float E(float var0, long var1) {
      boolean var3 = false;
      float var10000 = 0.0F;
      if (var1 > 1L) {
         var0 = Math.max(0.0F, Math.min(1.0F, var0));
         var10000 = var0;
         if (var1 >= 0L) {
            if (var0 < 0.22F) {
               float var6 = var0 / 0.22F;
               return 1.0F - (1.0F - var6) * (1.0F - var6) * (1.0F - var6);
            }

            var10000 = var0 - 0.22F;
         }

         var10000 /= 0.78F;
      }

      float var4 = var10000;
      float var10001 = var4;
      float var10002 = 0.5F;
      if (var1 > 0L) {
         if (!(var4 < 0.5F)) {
            return 1.0F - (1.0F - (float)Math.pow((double)(-2.0F * var4 + 2.0F), 3.0) / 2.0F);
         }

         var10001 = 4.0F * var4 * var4;
         var10002 = var4;
      }

      return 1.0F - var10001 * var10002;
   }

   static {
      long var0 = 15332660840923L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "é\u009f¡(\u0097\u001bî=ü\u008a\\rØ¡×J";
      int var5 = "é\u009f¡(\u0097\u001bî=ü\u008a\\rØ¡×J".length();
      int var2 = 0;

      label20:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var15 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var15;
                  if (var2 >= var5) {
                     a = var6;
                     c = new Integer[4];
                     var10002 = 15340512112091L ^ var0;
                     byte var11 = -1;
                     d = var10002;
                     x = new Int2ObjectOpenHashMap();
                     v = new EnumMap<>(SkinPreset.class);
                     D = new IdentityHashMap<>();
                     e = new dev.purxiy.features.skins3d.Skins3dISO88591();
                     G = new Skins3dHelper_M();
                     k = new Skins3dHelper_M();
                     W = new Skins3dHelper_S.Inner_o();
                     b = new Vector3f();
                     v.put(SkinPreset.d, new Skins3dHelper_V());
                     v.put(SkinPreset.B, new Skins3dISO885914());
                     v.put(SkinPreset.e, new Skins3dHelper_F());
                     v.put(SkinPreset.C, new Skins3dISO885916());
                     v.put(SkinPreset.g, new Skins3dHelper_D());
                     v.put(SkinPreset.I, new Skins3dISO885915());
                     j = new class_630[7];
                     V = new WeakHashMap<>();
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var15;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "|ç(ÞxÏ\u0089:\u0001Ù(»x¬·j";
                  var5 = "|ç(ÞxÏ\u0089:\u0001Ù(»x¬·j".length();
                  var2 = 0;
            }

            int var10 = var2;
            var2 += 8;
            var7 = var4.substring(var10, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21989;
      if (c[var3] == null) {
         c[var3] = (int)(a[var3] ^ var1);
      }

      return c[var3];
   }

   private static final class Inner_e {
      long b;
      double v;
      boolean c;
      float N;
      float Y;
      float f;
      float C;
      float y;
      float J;
      float G;
      float D = 1.0F;
      float M;
      float w;
      boolean U;
      float A;
      float k = 4.0F;
      int K;
      int Q;
      float q;
   }
}
