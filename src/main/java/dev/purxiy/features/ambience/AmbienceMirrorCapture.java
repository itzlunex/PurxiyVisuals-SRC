package dev.purxiy.features.ambience;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import dev.purxiy.gfx.shader.ShaderPosLocal;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_12206;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class AmbienceMirrorCapture {
   private static final float G = 1.6F;
   private static final float d = 15.0F;
   private static final float V = 0.3F;
   private static final float g = 0.9F;
   private static final int B;
   private static final int J;
   private static final int A;
   private static final AmbienceISO885912 Y;
   private static final AmbienceISO885912.Inner_v I;
   private static long s;
   private static float P;
   private static float F;
   private static float a;
   private static float v;
   private static class_638 Z;
   private static double n;
   private static double X;
   private static double T;
   private static float r;
   private static boolean K;
   private static float p;
   private static float R;
   private static float S;
   private static float N;
   private static float y;
   private static float M;
   private static float b;
   private static final float[] l;
   private static final float[] k;
   private static long[] t;
   private static ByteBuffer C;
   private static int c;
   private static GpuBuffer U;
   private static GpuBuffer O;
   private static ByteBuffer u;
   private static String h;
   private static boolean m;
   private static GpuQuery e;
   private static double i;
   private static double Q;
   private static int q;
   static AmbienceModule W;
   private static ModuleContext L;
   private static int j;
   private static int z;
   public static int x;
   private static final String[] f;
   private static final String[] o;
   private static final long[] w;
   private static final Integer[] D;
   private static final long[] E;
   private static final Long[] H;

   private AmbienceMirrorCapture() {
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      long var3 = 91531811038056L;
      long var5 = var3 ^ 65798955726390L;
      long var7 = var3 ^ 7713252422681L;
      long var9 = var3 ^ 36457908052735L;
      long var10001 = var3 ^ 85946591350075L;
      int var11 = (int)((var3 ^ 85946591350075L) >>> 32);
      int var12 = (int)((var3 ^ 85946591350075L) << 32 >>> 40);
      int var13 = (int)(var10001 << 56 >>> 56);
      long var14 = var3 ^ 44731147092607L;
      int var31 = -1763022570 - -7790;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         long var16 = System.nanoTime();
         boolean var18 = s != 0L && var16 - s < 500000000L;
         float var19 = var18 ? Math.min((float)(var16 - s) / 1.0E9F, 0.1F) : 0.0F;
         s = var16;
         P += var19;
         class_310 var20 = class_310.method_1551();
         class_638 var21 = var20.field_1687;
         if (var21 != Z) {
            Y.clear();
            Z = var21;
            K = false;
         }

         AmbienceModule var22 = W;
         float var23 = var22.enabled() ? 1.0F : 0.0F;
         F = var18 ? o(F, var14, var23, var19 / 1.6F) : var23;
         a = F * F * (3.0F - 2.0F * F);
         if (var21 != null && !(a <= 0.0F)) {
            class_4184 var24 = var20.field_1773.method_19418();
            float var25 = var20.method_61966().method_60637(false);
            v = o(v, var14, var24.method_19334() == class_5636.field_27888 ? 1.0F : 0.0F, K ? var19 / 0.4F : 1.0F);
            AmbienceISO88591 var26 = dev.purxiy.features.ambience.AmbienceISO88591.byName(var22.s.get());
            r(var7, var22, var19);
            W(var21, var24, var22, var25, var19, var9);
            Y.populate(var26, r(var26, var22.h.floatValue()));
            Y.update(I, var19);
            K = true;
            c = v > 0.0F ? A(var5, var24) : 0;
            if (m) {
               Q = Q + (double)(System.nanoTime() - var16) / 1000000.0;
            }

            if (c != 0 && s()) {
               int var32 = -1763022570 - -((char)-28242);
               class_9916 var27 = var0.method_61911("purxiy_ambience");
               class_9925 var28;
               if (var1.field_53094 != null) {
                  var1.field_53094 = var27.method_61933(var1.field_53094);
                  var27.method_61928(var1.field_53091);
                  var28 = var1.field_53094;
               } else {
                  var1.field_53091 = var27.method_61933(var1.field_53091);
                  var28 = var1.field_53091;
               }

               class_9925 var29 = var1.field_53091;
               int var30 = c;
               var27.method_61929(() -> {
                  long var7x = (long)var11 << 32 | (long)var12 << 40 >>> 32 | (long)var13 << 56 >>> 56;
                  long var9x = var7x ^ 8944888768681L;
                  RenderSystem.setShaderFog(var2);
                  p((class_276)var28.get(), var9x, (class_276)var29.get(), var30);
               });
            }
         } else {
            Y.clear();
            K = false;
         }
      }
   }

   private static void r(long var0, AmbienceModule var2, float var3) {
      float var11 = 0.0F;
      float var12 = 0.0F;
      long var4 = var0 ^ 98751466147378L;
      AmbienceCustom var7 = dev.purxiy.features.ambience.AmbienceCustom.resolve(var2.z.get(), var2.F.argb());
      S(k, 0, var7.B, var4);
      S(k, 3, var7.D, var4);
      boolean var6 = false;
      short var10001 = 5212;
      long var10002 = 8970873815714938237L ^ var0;
      S(k, 6, var7.d, var4);
      float var8 = K ? 1.0F - (float)Math.exp((double)(-var3) * 3.5) : 1.0F;
      int var9 = 0;

      float var10000;
      var11 = 0.0F;
      var12 = 0.0F;
      label45: {
         label44: {
            while (true) {
               if (var9 < l.length) {
                  l[var9] = l[var9] + (k[var9] - l[var9]) * var8;
                  if (var0 > 0L) {
                     if (var6) {
                        break;
                     }

                     var9++;
                  }

                  if (!var6) {
                     continue;
                  }
               }

               p = p + (var2.E.floatValue() - p) * var8;
               var10000 = R;
               var11 = var2.e.floatValue();
               if (var0 < 1L) {
                  break label45;
               }

               var10000 += (var11 - R) * var8;
               if (var0 >= 1L) {
                  R = var10000;
                  S = S + (var2.w.floatValue() - S) * var8;
                  N = N + (var2.v.floatValue() - N) * var8;
                  var10000 = y;
                  var12 = (var2.g.floatValue() - y) * var8;
                  if (var6) {
                     break label44;
                  }

                  y = var10000 + var12;
                  var10000 = M + (var2.P.floatValue() - M) * var8;
               }

               M = var10000;
               break;
            }

            var10000 = b;
            var12 = var2.y.enabled() ? 1.0F : 0.0F;
         }

         var11 = (var12 - b) * var8;
      }

      b = var10000 + var11;
   }

   private static void W(class_638 var0, class_4184 var1, AmbienceModule var2, float var3, float var4, long var5) {
      double var30 = 0.0;
      byte var7;
      AmbienceISO885912.Inner_v var8;
      class_243 var9;
      label131: {
         Object var10000;
         label134: {
            var8 = I;
            var9 = var1.method_71156();
            var8.Y = var0;
            var8.s = var9.field_1352;
            var8.h = var9.field_1351;
            var8.G = var9.field_1350;
            var7 = 0;
            var8.g = y;
            if (var5 > 0L) {
               var8.n = Math.max(4.0F, y * 0.38F);
               var8.P = P;
               var8.o = S;
               var8.z = var0.method_8430(var3);
               var8.N = M;
               var8.w = var2.t.enabled();
               var10000 = var8;
               if (var7 != 0) {
                  break label134;
               }

               var8.c = 0.0F;
            }

            if (!var0.method_8597().comp_642()) {
               break label131;
            }

            var10000 = var1.method_75756().method_75689(class_12206.field_64340, var3);
         }

         float var10 = (Float)var10000 * (float) (Math.PI / 180.0);
         var8.c = dev.purxiy.features.ambience.AmbienceISO885912.smoothstep(-0.12F, 0.32F, class_3532.method_15362((double)var10));
      }

      float var18 = P * 0.013F + 0.9F * class_3532.method_15374((double)(P * 0.031F));
      float var11 = (0.65F + 0.35F * class_3532.method_15374((double)(P * 0.047F + 1.3F))) * (1.0F + 0.8F * var8.z);
      var8.Z = class_3532.method_15362((double)var18) * var11;
      var8.W = class_3532.method_15374((double)var18) * var11;
      var8.M = 0;
      double var12 = (double)y + 4.0;
      Iterator var14 = var0.method_18456().iterator();

      label121:
      while (true) {
         int var23 = ((var14.hasNext()) ? 1 : 0);

         while (var23 != 0) {
            class_1657 var15;
            label114: {
               var15 = (class_1657)var14.next();
               var23 = var8.M;
               if (var5 > 1L) {
                  short var10001 = 5176;
                  long var10002 = 7212429054931348470L ^ var5;
                  if (var8.M != 8) {
                     break label114;
                  }

                  var23 = var7;
               }

               if (var23 == 0) {
                  break;
               }
            }

            class_243 var16 = var15.method_30950(var3);
            var23 = ((var15.method_7325()) ? 1 : 0);
            byte var31 = var7;
            if (var5 > 0L) {
               if (var7 == 0) {
                  if (var23 != 0) {
                     continue label121;
                  }

                  double var32;
                  var23 = (var32 = var16.method_1025(var9) - var12 * var12) == 0.0 ? 0 : (var32 < 0.0 ? -1 : 1);
               }

               var31 = var7;
            }

            if (var31 == 0) {
               if (var23 > 0) {
                  var23 = var7;
                  if (var5 <= 1L) {
                     continue;
                  }

                  if (var7 == 0) {
                     continue label121;
                  }
               }

               var23 = var8.M++;
            }

            int var17 = var23;
            var8.y[var17] = var16.field_1352;
            var8.F[var17] = var16.field_1351;
            var8.I[var17] = var16.field_1350;
            var8.t[var17] = var15.method_17682();
            var8.C[var17] = (float)(var15.method_23317() - var15.field_6014) * 20.0F;
            var8.r[var17] = (float)(var15.method_23318() - var15.field_6036) * 20.0F;
            var8.L[var17] = (float)(var15.method_23321() - var15.field_5969) * 20.0F;
            if (var7 != 0) {
               break;
            }
            continue label121;
         }

         if (var5 >= 1L) {
            class_746 var19 = null;
            label89: {
               label137: {
                  var19 = class_310.method_1551().field_1724;
                  class_746 var26 = var19;
                  if (var7 == 0) {
                     if (var19 == null) {
                        break label137;
                     }

                     var26 = var19;
                  }

                  double var33;
                  var23 = (
                           var33 = Math.abs(var26.method_23317() - var19.field_6014)
                              + Math.abs(var19.method_23318() - var19.field_6036)
                              + Math.abs(var19.method_23321() - var19.field_5969)
                              - 0.01
                        )
                        == 0.0
                     ? 0
                     : (var33 < 0.0 ? -1 : 1);
                  if (var7 != 0) {
                     break label89;
                  }

                  if (var23 < 0) {
                     var23 = 1;
                     break label89;
                  }
               }

               var23 = 0;
            }

            label77: {
               int var20 = var23;
               r = var20 != 0 ? r + var4 : 0.0F;
               var8.d = var2.N.enabled() ? dev.purxiy.features.ambience.AmbienceISO885912.smoothstep(2.0F, 6.0F, r) : 0.0F;
               class_746 var28 = var19;
               if (var7 == 0) {
                  if (var19 == null) {
                     break label77;
                  }

                  var28 = var19;
               }

               class_243 var21 = var28.method_30950(var3);
               var8.V = var21.field_1352;
               var8.l = var21.field_1351;
               var8.H = var21.field_1350;
            }

            double var22 = Math.max(Math.abs(var9.field_1352 - n), Math.max(Math.abs(var9.field_1351 - X), Math.abs(var9.field_1350 - T)));
            byte var29 = var7;
            if (var5 >= 1L) {
               if (var7 != 0) {
                  return;
               }

               var29 = ((K) ? (byte)1 : (byte)0);
            }

            label65: {
               if (var29 != 0) {
                  var30 = var22;
                  if (var7 != 0) {
                     break label65;
                  }

                  if (var22 > Math.max(8.0, (double)y * 0.5)) {
                     Y.scatter();
                  }
               }

               n = var9.field_1352;
               X = var9.field_1351;
               var30 = var9.field_1350;
            }

            T = var30;
            return;
         }
      }
   }

   private static int r(AmbienceISO88591 var0, float var1) {
      return Math.round(I.g * 15.0F * var0.C * var1);
   }
   private static int A(long var0, class_4184 var2) {
      long var3 = var0 ^ 66669361923386L;
      long var5 = var0 ^ 90524701743662L;
      AmbienceISO885912 var8 = Y;
      Vector3fc var9 = var2.method_19335();
      byte var7 = 0;
      float var10 = var9.x();
      float var11 = var9.y();
      float var12 = var9.z();
      int var10000 = t.length;
      if (var7 == 0) {
         label112: {
            int var10001 = var8.W;
            if (var0 >= 1L) {
               if (var10000 >= var8.W) {
                  break label112;
               }

               var10000 = var8.W;
               var10001 = t.length * 2;
            }

            t = new long[Math.max(var10000, var10001)];
         }

         var10000 = 0;
      }

      int var13 = var10000;
      int var14 = 0;

      while (true) {
         if (var14 < var8.W) {
            if (var7 != 0) {
               break;
            }

            label100: {
               label118: {
                  AmbienceISO885912 var22 = var8;
                  if (var7 == 0) {
                     label119: {
                        float var28;
                        var10000 = (var28 = var8.Y[var14] - 0.003F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
                        if (var0 > 0L) {
                           if (var10000 > 0) {
                              break label119;
                           }

                           var10000 = var7;
                        }

                        if (var0 <= 1L) {
                           break label100;
                        }

                        if (var10000 == 0) {
                           break label118;
                        }
                     }

                     var22 = var8;
                  }

                  float var18;
                  label120: {
                     float var15 = (float)(var22.H[var14] - I.s);
                     float var16 = (float)(var8.A[var14] - I.h);
                     float var17 = (float)(var8.F[var14] - I.G);
                     var18 = var15 * var10 + var16 * var11 + var17 * var12;
                     float var29;
                     var10000 = (var29 = var18 - ((float)Math.sqrt((double)(var15 * var15 + var16 * var16 + var17 * var17)) * 0.17F - 0.6F)) == 0.0F
                        ? 0
                        : (var29 < 0.0F ? -1 : 1);
                     if (var0 > 0L) {
                        if (var10000 >= 0) {
                           break label120;
                        }

                        var10000 = var7;
                     }

                     if (var0 < 1L) {
                        break label100;
                     }

                     if (var10000 == 0) {
                        break label118;
                     }
                  }

                  long[] var24 = t;
                  int var27 = var13++;
                  long var10002 = (long)Float.floatToRawIntBits(Math.max(var18, 0.0F));
                  short var10003 = 25604;
                  long var10004 = 5167701851042221826L ^ var0;
                  var24[var27] = var10002 << 32 | (long)var14;
               }

               var14++;
               var10000 = var7;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         if (var0 >= 0L) {
            var10000 = var13;
            if (var7 == 0) {
               if (var13 == 0) {
                  return 0;
               }

               Arrays.sort(t, 0, var13);
               var10000 = var13;
            }

            Z(var10000, var3);
         }
         break;
      }

      long var19 = MemoryUtil.memAddress(C);
      float var20 = a * v;
      int var21 = 0;

      label70:
      while (true) {
         if (var21 < var13) {
            I(var19 + (long)var21 * (long)A, var5, (int)t[var13 - 1 - var21], var20);
            if (var0 <= 1L) {
               return var7;
            }

            if (var7 != 0) {
               break;
            }

            var21++;
            if (var7 == 0) {
               continue;
            }
         }

         while (var0 < 0L) {
            if (var0 <= 1L) {
               return var7;
            }

            if (var7 != 0) {
               return var13;
            }

            var21++;
            if (var7 == 0) {
               continue label70;
            }
         }

         C.clear().limit(var13 * A);
         break;
      }

      return var13;
   }

   private static void I(long var0, long var2, int var4, float var5) {
      float var34 = 0.0F;
      long var39 = 0L;
      byte var36 = 0;
      float var37 = 0.0F;
      byte var41 = 0;
      long var6;
      byte var8;
      AmbienceISO885912 var9;
      AmbienceISO88591 var10;
      float var11;
      label203: {
         label202: {
            var6 = var2 ^ 74964733453997L;
            var9 = Y;
            var8 = 0;
            var10 = dev.purxiy.features.ambience.AmbienceISO88591.e.get(var9.k[var4]);
            var11 = var9.Y[var4] * var5;
            AmbienceISO88591 var10000 = var10;
            if (var8 == 0) {
               if (var10.F == 0) {
                  break label202;
               }

               var10000 = var10;
            }

            if (var10000.F != 1) {
               break label203;
            }
         }

         var11 *= 1.0F - 0.35F * I.z;
      }

      float var12 = var9.d[var4];
      float var44;
      int var32 = (var44 = var12 - 0.6F) == 0.0F ? 0 : (var44 < 0.0F ? -1 : 1);
      if (var8 == 0) {
         var32 = var32 < 0 ? 0 : 3;
      }

      int var13;
      label193: {
         var13 = var32;
         float var33 = var12;
         if (var8 == 0) {
            float var10001 = 0.6F;
            if (var2 > 1L) {
               if (var12 < 0.6F) {
                  var34 = var12 / 0.6F;
                  break label193;
               }

               var33 = var12;
               var10001 = 0.6F;
            }

            var33 -= var10001;
         }

         var34 = var33 / 0.4F;
      }

      float var15;
      float var16;
      float var17;
      float var19;
      float var20;
      float var21;
      label206: {
         label184: {
            float var14 = var34;
            var15 = l[var13] + (l[var13 + 3] - l[var13]) * var14;
            var16 = l[var13 + 1] + (l[var13 + 4] - l[var13 + 1]) * var14;
            var17 = l[var13 + 2] + (l[var13 + 5] - l[var13 + 2]) * var14;
            float var18 = var10.b;
            var19 = var15 + (1.0F - var15) * var18;
            var20 = var16 + (1.0F - var16) * var18;
            var21 = var17 + (1.0F - var17) * var18;
            AmbienceISO88591 var35 = var10;
            if (var8 == 0) {
               if (var10.F == 2) {
                  break label184;
               }

               var35 = var10;
            }

            if (var35.F != 3) {
               break label206;
            }
         }

         float var22 = Math.max(var9.hC[var4] * 0.9F, var9.D[var4] * (0.25F + 0.75F * I.c));
         float var23 = var10.F == 2 ? 0.85F : 0.7F;
         float var24 = var23 + (1.0F - var23) * var22;
         var19 *= var24;
         var20 *= var24;
         var21 *= var24;
      }

      float var30;
      float var31;
      float var40;
      label176: {
         label175: {
            float var29;
            label207: {
               label173: {
                  label208: {
                     label209: {
                        var29 = var9.S[var4] + P * var9.hY[var4];
                        var36 = var8;
                        var30 = 1.0F;
                        var31 = 0.0F;
                        if (var2 >= 0L) {
                           if (var8 == 0) {
                              switch (var10.F) {
                                 case 0:
                                    var30 = 1.0F - N * 0.55F * (0.5F + 0.5F * class_3532.method_15374((double)var29));
                                    break;
                                 case 1:
                                    break label209;
                                 case 2:
                                    break label173;
                                 case 3:
                                    break label207;
                                 default:
                                    break label175;
                              }
                           }

                           var36 = var8;
                        }

                        if (var2 < 1L) {
                           break label208;
                        }

                        if (var36 == 0) {
                           break label175;
                        }
                     }

                     var37 = 1.0F;
                     var40 = N;
                     if (var2 <= 1L) {
                        break label176;
                     }

                     var30 = 1.0F - N * 0.45F;
                     var36 = var8;
                     var31 = N * 1.4F * (float)Math.pow((double)(0.5F + 0.5F * class_3532.method_15374((double)(var29 * 1.6F))), 12.0);
                  }

                  if (var36 == 0) {
                     break label175;
                  }
               }

               var37 = 0.58F;
               var40 = 0.16F * var9.T[var4];
               if (var2 < 1L) {
                  break label176;
               }

               var31 = 0.58F + var40;
               if (var8 == 0) {
                  break label175;
               }
            }

            var31 = N * 0.9F * (float)Math.pow((double)(0.5F + 0.5F * class_3532.method_15374((double)(var29 * 1.3F))), 28.0);
         }

         var37 = var9.r[var4];
         var40 = p;
      }

      float var25;
      double var26;
      label146: {
         label145: {
            label210: {
               label143: {
                  label211: {
                     var25 = var37 * var40;
                     var26 = var9.A[var4];
                     var32 = var10.F;
                     var41 = var8;
                     if (var2 >= 1L) {
                        if (var8 != 0) {
                           break label211;
                        }

                        var41 = 3;
                     }

                     label212: {
                        if (var2 > 0L) {
                           if (var10.F != var41) {
                              break label212;
                           }

                           var32 = var9.j[var4];
                           var41 = var8;
                        }

                        if (var2 < 0L) {
                           break label143;
                        }

                        if (var41 != 0) {
                           break label211;
                        }

                        if (var32 == 2) {
                           var25 *= (float)Math.sqrt((double)Math.max(0.0F, var9.h[var4] / var9.o[var4]));
                           if (var8 == 0) {
                              break label210;
                           }
                        }
                     }

                     var32 = var9.j[var4];
                  }

                  var41 = var8;
               }

               if (var2 < 0L) {
                  break label146;
               }

               if (var41 != 0) {
                  break label145;
               }

               if (var32 == 3) {
                  var26 += 0.008 * (double)class_3532.method_15374((double)(P * 2.2F + var9.S[var4]));
               }
            }

            var32 = var10.F;
         }

         var41 = var8;
      }

      label115: {
         if (var2 > 1L) {
            if (var41 != 0) {
               break label115;
            }

            var41 = 2;
         }

         var32 = var32 == var41 ? 1 : 0;
      }

      int var28;
      var40 = 0.0F;
      label109: {
         float[] var43 = null;
         label213: {
            var28 = var32;
            MemoryUtil.memPutFloat(var0, (float)(var9.H[var4] - I.s));
            MemoryUtil.memPutFloat(var0 + b(14995, 3932943525913494730L ^ var2), (float)(var26 - I.h));
            MemoryUtil.memPutFloat(var0 + b(20513, 5111882044929994349L ^ var2), (float)(var9.F[var4] - I.G));
            MemoryUtil.memPutFloat(var0 + b(28173, 1127360742901796938L ^ var2), var25);
            var39 = var0 + b(25411, 5466298771299589377L ^ var2);
            if (var2 >= 0L) {
               MemoryUtil.memPutFloat(var39, (float)var10.F);
               var39 = var0 + b(22066, 1152597574775335037L ^ var2);
               var40 = var9.t[var4];
               if (var8 != 0) {
                  break label109;
               }

               MemoryUtil.memPutFloat(var39, var40);
               var39 = var0 + b(25624, 68176054218873430L ^ var2);
               var43 = var9.T;
               if (var2 < 1L) {
                  break label213;
               }

               MemoryUtil.memPutFloat(var39, var9.T[var4]);
               MemoryUtil.memPutFloat(var0 + b(6023, 7170219949023963588L ^ var2), var31);
               var39 = var0 + b(5909, 6630472096715319640L ^ var2);
            }

            if (var28 == 0) {
               var40 = 0.0F;
               break label109;
            }

            var43 = var9.s;
         }

         var40 = var43[var4];
      }

      MemoryUtil.memPutFloat(var39, var40);
      MemoryUtil.memPutFloat(var0 + b(19540, 8053661170660962845L ^ var2), var28 != 0 ? var9.z[var4] : 0.0F);
      MemoryUtil.memPutFloat(var0 + b(31775, 6940613851650179679L ^ var2), var28 != 0 ? var9.L[var4] : 0.0F);
      MemoryUtil.memPutFloat(var0 + b(25121, 3107720542402370656L ^ var2), var28 != 0 ? var9.x[var4] : 1.0F);
      j(var0 + b(4823, 3903498782345079965L ^ var2), var19, var20, var6, var21, var11 * var10.p * Math.min(var30, 1.0F));
      j(var0 + b(26967, 4497575816015337247L ^ var2), var15, var16, var6, var17, var11 * var10.T * var30);
      MemoryUtil.memCopy(var0, var0 + (long)J, (long)J);
      MemoryUtil.memCopy(var0, var0 + (long)J * b(5322, 548190770200783500L ^ var2), (long)J);
      MemoryUtil.memCopy(var0, var0 + (long)J * b(21447, 5091225327260757379L ^ var2), (long)J);
   }

   private static void j(long var0, float var2, float var3, long var4, float var6, float var7) {
      MemoryUtil.memPutByte(var0, (byte)q(var2));
      MemoryUtil.memPutByte(var0 + 1L, (byte)q(var3));
      MemoryUtil.memPutByte(var0 + b(8784, 2791816378289519271L ^ var4), (byte)q(var6));
      MemoryUtil.memPutByte(var0 + b(28477, 614625169471027163L ^ var4), (byte)q(var7));
   }

   private static int q(float var0) {
      return Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F);
   }

   private static void Z(int var0, long var1) {
      byte var3;
      int var6;
      label51: {
         int var4;
         label54: {
            var4 = var0 * A;
            var3 = 0;
            ByteBuffer var10000 = C;
            if (var3 == 0) {
               if (C == null) {
                  break label54;
               }

               var10000 = C;
            }

            var6 = var10000.capacity();
            int var10001 = var3;
            if (var1 >= 0L) {
               if (var3 != 0) {
                  break label51;
               }

               var10001 = var4;
            }

            if (var6 >= var10001) {
               return;
            }
         }

         var6 = var4;
      }

      int var10;
      label39: {
         ByteBuffer var9 = C;
         if (var3 == 0) {
            if (C == null) {
               short var11 = 26847;
               long var10002 = 6446272630701557481L ^ var1;
               var10 = 64 * A;
               break label39;
            }

            var9 = C;
         }

         var10 = var9.capacity() * 2;
      }

      ByteBuffer var8 = null;
      label33: {
         int var5 = Math.max(var6, var10);
         ByteBuffer var7 = C;
         var10 = var3;
         if (var1 >= 1L) {
            if (var3 == 0) {
               var8 = null;
               if (C == null) {
                  var8 = MemoryUtil.memAlloc(var5);
                  break label33;
               }

               var7 = C;
            }

            var10 = var5;
         }

         var8 = MemoryUtil.memRealloc(var7, var10);
      }

      C = var8;
   }

   private static boolean s() {
      return RenderSystem.getDevice().precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.AMBIENCE).isValid();
   }
   private static void p(class_276 var0, long var1, class_276 var3, int var4) {
      RenderPass var43 = null;
      String var40 = null;
      long var5 = var1 ^ 65745410997775L;
      long var7 = var1 ^ 126999433778927L;
      long var9 = var1 ^ 76305745251612L;
      boolean var11 = false;

      Throwable var10000;
      label180: {
         GpuTextureView var12;
         GpuTextureView var13;
         try {
            var12 = var0.method_71639();
            var13 = var3.method_71640();
            if (var12 == null || var13 == null) {
               return;
            }
         } catch (Throwable var36) {
            var10000 = var36;
            boolean var10001 = false;
            break label180;
         }

         try {
            GpuDevice var14 = RenderSystem.getDevice();
            CommandEncoder var15 = var14.createCommandEncoder();
            k(var14, var4 * A, var9);
            var15.writeToBuffer(U.slice(0L, (long)var4 * (long)A), C);
            Std140Builder var16 = Std140Builder.intoBuffer(u.clear())
               .putVec4(0.05F, class_310.method_1551().field_1773.method_32796(), 0.3F, 0.0F)
               .putVec4((float)var12.getWidth(0), (float)var12.getHeight(0), 0.9F, 0.0F)
               .putVec4(R, b, N, 0.0F);
            var15.writeToBuffer(O.slice(), var16.get());
            GpuBufferSlice var17 = RenderSystem.getDynamicUniforms()
               .method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
            class_5590 var18 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var19 = var18.method_68274(var4 * a(15210, 3275870680857002957L ^ var1));
            GpuQuery var20 = m ? M(var5, var15) : null;

            try {
               RenderPass var21 = var15.createRenderPass(() -> a(1848611280 - (char)-30703, -1848611280 - -32297, (int)var7), var12, OptionalInt.empty());

               label165: {
                  try {
                     var43 = var21;
                     if (var1 < 0L) {
                        break label165;
                     }

                     var21.setPipeline(dev.purxiy.gfx.shader.ShaderPipeline.AMBIENCE);
                     RenderSystem.bindDefaultUniforms(var21);
                     var21.setUniform(a(839634420 + 20833, -839634420 + -19264, (int)var1), var17);
                     var21.setUniform(a(839634420 + 20841, 839634420 + (char)-29995, (int)var1), O);
                     var21.bindTexture(
                        a(839634420 + 20843, -839634420 + -23918, (int)var1), var13, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST)
                     );
                     var21.setVertexBuffer(0, U);
                     var21.setIndexBuffer(var19, var18.method_31924());
                     var21.drawIndexed(0, 0, var4 * a(15210, 3275870680857002957L ^ var1), 1);
                     metric(a(839634420 + 20835, -839634420 + -28476, (int)var1));
                     if (false) {
                        return;
                     }
                  } catch (Throwable var33) {
                     label151: {
                        RenderPass var41 = var21;
                        if (var1 > 1L) {
                           if (var21 == null) {
                              throw var33;
                           }

                           try {
                              var41 = var21;
                           } catch (Throwable var32) {
                              var10000 = var32;
                              boolean var45 = false;
                              break label151;
                           }
                        }

                        try {
                           var41.close();
                           throw var33;
                        } catch (Throwable var31) {
                           var10000 = var31;
                           boolean var46 = false;
                        }
                     }

                     Throwable var23 = var10000;
                     var33.addSuppressed(var23);
                     throw var33;
                  }

                  var43 = var21;
               }

               if (var1 > 0L) {
                  if (var43 == null) {
                     return;
                  }

                  var43 = var21;
               }

               var43.close();
               return;
            } finally {
               if (var20 != null) {
                  var15.timerQueryEnd(var20);
                  e = var20;
               }
            }
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var44 = false;
         }
      }

      Throwable var37;
      label137: {
         label188: {
            var37 = var10000;
            boolean var39 = false;
            metric(a(839634420 + 20829, -839634420 + -((char)-23786), (int)var1));
            String var38 = var37.toString();
            if (var1 >= 1L) {
               if (false) {
                  break label137;
               }

               var40 = var38;
               if (var1 <= 0L) {
                  break label188;
               }

               var39 = var38.equals(h);
            }

            if (var39) {
               return;
            }

            var40 = var38;
         }

         h = var40;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a(839634420 + 20838, 839634420 + 14152, (int)var1), var37);
   }

   private static void k(GpuDevice var0, int var1, long var2) {
      int var12 = 0;
      int var1x = 0;
      int var2x = 0;
      long var4 = var2 ^ 79920065678767L;
      long var10001 = var2 ^ 69277687033640L;
      int var6 = (int)((var2 ^ 69277687033640L) >>> 32);
      int var7 = (int)((var2 ^ 69277687033640L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      boolean var9 = false;
      if (O == null) {
         O = var0.createBuffer(
            dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(-1241888250 - -((char)-10782), -1241757180 + -((char)-7725), (int)var4)),
            a(27932, 4163795371888973996L ^ var2),
            b(15203, 5149406403836821936L ^ var2)
         );
         u = MemoryUtil.memAlloc(a(27774, 1137570187946695116L ^ var2));
      }

      long var10000;
      label52: {
         label51: {
            if (U != null) {
               var10000 = U.size();
               int var14 = 0;
               if (var2 > 1L) {
                  if (false) {
                     break label52;
                  }

                  var14 = var1;
               }

               long var15;
               var12 = (var15 = var10000 - (long)var14) == 0L ? 0 : (var15 < 0L ? -1 : 1);
               if (var2 < 1L) {
                  break label51;
               }

               if (var12 >= 0) {
                  return;
               }
            }

            var12 = 4672;
         }

         var10000 = b(var12, 8328205241977759886L ^ var2);
      }

      long var10 = var10000;

      while (true) {
         if (var10 < (long)var1) {
            boolean var13 = false;
            if (var2 > 1L) {
               if (false) {
                  break;
               }

               var10 <<= 1;
               var13 = false;
            }

            if (!var13) {
               continue;
            }
         }

         if (var2 >= 0L) {
            if (U != null) {
               U.close();
            }

            U = var0.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               long var3 = (long)var6 << 32 | (long)var1x << 48 >>> 32 | (long)var2x << 48 >>> 48;
               return a(-1791595830 + -11619, -1791595830 + -2754, (int)var3);
            }), a(22713, 8928436440432979208L ^ var2), var10);
         }
         break;
      }
   }

   public static void setTiming(boolean var0) {
      m = var0;
      i = 0.0;
      Q = 0.0;
      q = 0;
   }

   private static GpuQuery M(long var0, CommandEncoder var2) {
      boolean var3 = false;
      if (e != null) {
         int var5;
         label31: {
            OptionalLong var4 = e.getValue();
            var5 = 0;
            if (var0 >= 0L) {
               if (true) {
                  if (var4.isEmpty()) {
                     return null;
                  }

                  e.close();
                  e = null;
                  i = i + (double)var4.getAsLong() / 1000000.0;
               }

               var5 = q;
               if (var0 <= 1L) {
                  break label31;
               }

               var5 = ++q;
            }

            if (var5 != a(21557, 4417880760498197150L ^ var0)) {
               return var2.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(-1177401810 + -9432, -1177401810 + -16734, (int)var0),
                  new Object[]{
                     String.format(Locale.ROOT, a(-1177401810 + -9437, 1177401810 + 13564, (int)var0), Q / (double)q),
                     String.format(Locale.ROOT, a(-1177401810 + -9425, 1177401810 + 7815, (int)var0), i / (double)q),
                     Y.W,
                     c,
                     W.s.get()
                  }
               );
            i = 0.0;
            Q = 0.0;
            var5 = 0;
         }

         q = var5;
      }

      return var2.timerQueryBegin();
   }

   private static void S(float[] var0, int var1, int var2, long var3) {
      short var10003 = 16470;
      long var10004 = 2149145114865035082L ^ var3;
      int var10002 = var2 >> 16;
      var10003 = 20394;
      var10004 = 8757716314543974586L ^ var3;
      var0[var1] = (float)(var10002 & 0xFF) / 255.0F;
      int var10001 = var1 + 1;
      var10003 = 2017;
      var10004 = 5781285632045490423L ^ var3;
      var10002 = var2 >> 8;
      var10003 = 23288;
      var10004 = 337740457378676199L ^ var3;
      var0[var10001] = (float)(var10002 & 0xFF) / 255.0F;
      var10001 = var1 + 2;
      var10003 = 23288;
      var10004 = 337740457378676199L ^ var3;
      var0[var10001] = (float)(var2 & 0xFF) / 255.0F;
   }

   private static float o(float var0, long var1, float var3, float var4) {
      boolean var5 = false;
      float var10000 = var0;
      float var10001 = var3;
      if (var1 >= 1L) {
         if (!(var0 < var3)) {
            return Math.max(var3, var0 - var4);
         }

         var10000 = var3;
         var10001 = var0 + var4;
      }

      return Math.min(var10000, var10001);
   }

   public static void install(AmbienceModule var0, ModuleContext var1) {
      W = var0;
      L = var1;
   }

   public static void metric(String var0) {
      if (L != null) {
         L.metric(var0, var0.equals("drawn") ? (double)(++j) : (double)(++z));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.AMBIENCE);
      } catch (Exception var74) {
         var2++;
      }

      try {
         if (e != null) {
            e.close();
         }
      } catch (Exception var72) {
         var2++;
      } finally {
         e = null;
      }

      try {
         if (U != null) {
            U.close();
         }
      } catch (Exception var70) {
         var2++;
      } finally {
         U = null;
      }

      try {
         if (O != null) {
            O.close();
         }
      } catch (Exception var68) {
         var2++;
      } finally {
         O = null;
      }

      try {
         if (C != null) {
            MemoryUtil.memFree(C);
         }
      } catch (Exception var66) {
         var2++;
      } finally {
         C = null;
      }

      try {
         if (u != null) {
            MemoryUtil.memFree(u);
         }
      } catch (Exception var64) {
         var2++;
      } finally {
         u = null;
      }

      Y.clear();
      Z = null;
      W = null;
      L = null;
      s = 0L;
      K = false;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      String[] var19 = new String[16];
      int var17 = 0;
      String var16 = "s\u0012p\u0016\f¢\u0002ýo¦³È2T\u001e\rÿÁ@\u0084M\u0001\u009b}4¨âü}\u0004ô\u001f\u001a\u0099\u0018^éÕi¸M\u0094\u0000½\u0019é?yªw\u001cg5qu\u009c©Ô\u007f\u001fÇÂ\u0001A/\u0087\u009c#>cL\u008c\u008aÐ»\u0086;»xshWS\u000ff®çñCyÛ\u0011\u008dÊ%\u0099=yã¡g½IÞ\u0082N\u0016@»\u000feÀ\u0096LÐéæ\u0094c\u008b2m\u0002à\u0018\u0005Fîwa\u009a\u0005Ê8æ»¨Lüt\u0081Ú2;ÅÎ\u0097À¬\u0004ÑÍbê\u0093¬|Ï×0|n\fä\u0099¤\u007f«í=½)\nÏÝµÃ \u001a\u001a\u0087s\rÈÞ\u0097Ý3\u008ddä\u009eþ\r\u0014^\u009cVVA\u0010d=\u008eæÐ;¶Ú\u0005î\u0085Óã\u001e^(ÕQ¸J\u0094à½\u0005é¼yÚw\u0012wðzQ\u00891¾\u008ck\u001cå2«k\u0018\u0015®¼\u0081\u0095P1£\tm\u007f±«{-&/y\u0000\u0084ÌÖ\u0010£\u000e>&C\u0005l\u0080ÅÑ7s(2ã\u001f\u000e¸$\tÐ#z\u0086ê½Â\u000b%¥\u0085";
      int var18 = "s\u0012p\u0016\f¢\u0002ýo¦³È2T\u001e\rÿÁ@\u0084M\u0001\u009b}4¨âü}\u0004ô\u001f\u001a\u0099\u0018^éÕi¸M\u0094\u0000½\u0019é?yªw\u001cg5qu\u009c©Ô\u007f\u001fÇÂ\u0001A/\u0087\u009c#>cL\u008c\u008aÐ»\u0086;»xshWS\u000ff®çñCyÛ\u0011\u008dÊ%\u0099=yã¡g½IÞ\u0082N\u0016@»\u000feÀ\u0096LÐéæ\u0094c\u008b2m\u0002à\u0018\u0005Fîwa\u009a\u0005Ê8æ»¨Lüt\u0081Ú2;ÅÎ\u0097À¬\u0004ÑÍbê\u0093¬|Ï×0|n\fä\u0099¤\u007f«í=½)\nÏÝµÃ \u001a\u001a\u0087s\rÈÞ\u0097Ý3\u008ddä\u009eþ\r\u0014^\u009cVVA\u0010d=\u008eæÐ;¶Ú\u0005î\u0085Óã\u001e^(ÕQ¸J\u0094à½\u0005é¼yÚw\u0012wðzQ\u00891¾\u008ck\u001cå2«k\u0018\u0015®¼\u0081\u0095P1£\tm\u007f±«{-&/y\u0000\u0084ÌÖ\u0010£\u000e>&C\u0005l\u0080ÅÑ7s(2ã\u001f\u000e¸$\tÐ#z\u0086ê½Â\u000b%¥\u0085"
         .length();
      char var15 = 15;
      int var24 = -1;

      label88:
      while (true) {
         String var10000 = var16.substring(++var24, var24 + var15);
         int var10001 = -1;

         while (true) {
            char[] var46;
            label83: {
               char[] var30 = var10000.toCharArray();
               int var10003 = var30.length;
               int var20 = 0;
               var46 = var30;
               int _vf_len_1 = var10003;
               char[] var58;
               int var10004;
               if (var10003 <= 1) {
                  var58 = var30;
                  var10004 = var20;
               } else {
                  var46 = var30;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label83;
                  }

                  var58 = var30;
                  var10004 = var20;
               }

               while (true) {
                  var58[var10004] = (char)(var58[var10004] ^ switch (var20 % 7) {
                     case 0 -> 59;
                     case 1 -> 111;
                     case 2 -> 81;
                     case 3 -> 26;
                     case 4 -> 125;
                     case 5 -> 45;
                     default -> 72;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var58 = var46;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var58 = var46;
                     var10004 = var20;
                  }
               }
            }

            String var65 = new String(var46).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var65;
                  if ((var24 += var15) >= var18) {
                     break label88;
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  if (var17 >= var19.length) {
                     break label88;
                  }
                  var19[var17++] = var65;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label88;
                  }

                  var16 = "\u0097%vÞ\f\u0015\u0012(\bDÆk\u00126Ø*ß";
                  var18 = "\u0097%vÞ\f\u0015\u0012(\bDÆk\u00126Ø*ß".length();
                  var15 = 4;
                  var24 = -1;
            }

            var10000 = var16.substring(++var24, var24 + var15);
            var10001 = 0;
         }
      }

                     f = var19;
                     o = new String[16];
                     long var6 = 58420056379085L;
                     long[] var12 = new long[14];
                     int var9 = 0;
                     String var10 = "´\u0099X¡h2\u009c×u=©¡÷ wq\u0006l\u000b1\u001dJ\u001d\u000fFlí\u0088X8¨\u000b\u0001U\u0014ÿÔ\u0081dÇR^\u008b\\#\u0012!ÆÓ\u0099jaý)\u0018\u0000\u0013Ar×X\r?Ë\u0081û\u0016G8Q*\u0096o\u008a\u0090S\u0011ßËüúvKn±\u001f¤VØ9j\u0004JO°Ô";
                     int var11 = "´\u0099X¡h2\u009c×u=©¡÷ wq\u0006l\u000b1\u001dJ\u001d\u000fFlí\u0088X8¨\u000b\u0001U\u0014ÿÔ\u0081dÇR^\u008b\\#\u0012!ÆÓ\u0099jaý)\u0018\u0000\u0013Ar×X\r?Ë\u0081û\u0016G8Q*\u0096o\u008a\u0090S\u0011ßËüúvKn±\u001f¤VØ9j\u0004JO°Ô"
                        .length();
                     int var8 = 0;

                     label62:
                     while (true) {
                        int var37 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var37, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var12;
                        var37 = var9++;
                        long var52 = ((long)var13[0] & 255L) << 56
                           | ((long)var13[1] & 255L) << 48
                           | ((long)var13[2] & 255L) << 40
                           | ((long)var13[3] & 255L) << 32
                           | ((long)var13[4] & 255L) << 24
                           | ((long)var13[5] & 255L) << 16
                           | ((long)var13[6] & 255L) << 8
                           | (long)var13[7] & 255L;
                        byte var66 = -1;

                        while (true) {
                           long var71 = var52 ^ var6;
                           switch (var66) {
                              case 0:
                                 var26[var37] = var71;
                                 if (var8 >= var11) {
                                    w = var12;
                                    D = new Integer[14];
                                    short var27 = 20842;
                                    B = 48;
                                    long[] var4 = new long[19];
                                    int var1 = 0;
                                    String var2 = ">j\u0096òc\u008a\u0016\u0096oÄU¸^ë3\u00846,\fç\u0082¨m\u0010\b\u0087Ýéºj\u0010ÈFñ\u00020±Î¯Ø\\\u0004$¬}ªhÅ\u0000ò:Pé\u0096\u001bó\u000fþÖñI\u0004©Ô`R\f\u0014\u0012²\u0083Ê+ ØÌSb\u009dñKÜ>W/\u0006\u001c¬c\u0081²\u009f¢\u008fheF§¥ç\u0092¨,=Gv8¦\u0017AD«\u0007\u009b\u009f\u000b¢\u0086k3\u000f¥?\r\u001a\u0010\u0091ûs\u0093ßû\u009f1í¥";
                                    int var3 = ">j\u0096òc\u008a\u0016\u0096oÄU¸^ë3\u00846,\fç\u0082¨m\u0010\b\u0087Ýéºj\u0010ÈFñ\u00020±Î¯Ø\\\u0004$¬}ªhÅ\u0000ò:Pé\u0096\u001bó\u000fþÖñI\u0004©Ô`R\f\u0014\u0012²\u0083Ê+ ØÌSb\u009dñKÜ>W/\u0006\u001c¬c\u0081²\u009f¢\u008fheF§¥ç\u0092¨,=Gv8¦\u0017AD«\u0007\u009b\u009f\u000b¢\u0086k3\u000f¥?\r\u001a\u0010\u0091ûs\u0093ßû\u009f1í¥"
                                       .length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var41 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var41, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var28 = var4;
                                       var41 = var1++;
                                       long var54 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var68 = -1;

                                       while (true) {
                                          var71 = var54 ^ var6;
                                          switch (var68) {
                                             case 0:
                                                var28[var41] = var71;
                                                if (var0 >= var3) {
                                                   E = var4;
                                                   H = new Long[19];
                                                   J = dev.purxiy.gfx.shader.ShaderPosLocal.AMBIENCE_VERTEX_SIZE;
                                                   A = J * 4;
                                                   Y = new AmbienceISO885912();
                                                   I = new AmbienceISO885912.Inner_v();
                                                   v = 1.0F;
                                                   l = new float[9];
                                                   k = new float[9];
                                                   t = new long[256];
                                                   break label62;
                                                }
                                                break;
                                             default:
                                                var28[var41] = var71;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "6\u0094\u0090ÞëÎEs&¾Í\u00888/Ýµ";
                                                var3 = "6\u0094\u0090ÞëÎEs&¾Í\u00888/Ýµ".length();
                                                var0 = 0;
                                          }

                                          int var43 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var43, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var28 = var4;
                                          var41 = var1++;
                                          var54 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var68 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var26[var37] = var71;
                                 if (var8 < var11) {
                                    continue label62;
                                 }

                                 var10 = "»Ò\u008e½ A\u0094±\"2Ë¥=ëd¤";
                                 var11 = "»Ò\u008e½ A\u0094±\"2Ë¥=ëd¤".length();
                                 var8 = 0;
                           }

                           int var39 = var8;
                           var8 += 8;
                           var13 = var10.substring(var39, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var12;
                           var37 = var9++;
                           var52 = ((long)var13[0] & 255L) << 56
                              | ((long)var13[1] & 255L) << 48
                              | ((long)var13[2] & 255L) << 40
                              | ((long)var13[3] & 255L) << 32
                              | ((long)var13[4] & 255L) << 24
                              | ((long)var13[5] & 255L) << 16
                              | ((long)var13[6] & 255L) << 8
                              | (long)var13[7] & 255L;
                           var66 = 0;
                        }
                     }
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -9814) & 65535;
      if (var3 < 0 || var3 >= o.length) {
         return "";
      }
      if (o[var3] == null) {
         char[] var4 = f[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 193;
            case 1 -> 97;
            case 2 -> 143;
            case 3 -> 184;
            case 4 -> 199;
            case 5 -> 132;
            case 6 -> 166;
            case 7 -> 94;
            case 8 -> 28;
            case 9 -> 55;
            case 10 -> 208;
            case 11 -> 183;
            case 12 -> 210;
            case 13 -> 235;
            case 14 -> 134;
            case 15 -> 29;
            case 16 -> 225;
            case 17 -> 140;
            case 18 -> 175;
            case 19 -> 185;
            case 20 -> 144;
            case 21 -> 80;
            case 22 -> 66;
            case 23 -> 147;
            case 24 -> 177;
            case 25 -> 36;
            case 26 -> 40;
            case 27 -> 114;
            case 28 -> 131;
            case 29 -> 151;
            case 30 -> 245;
            case 31 -> 242;
            case 32 -> 19;
            case 33 -> 39;
            case 34 -> 181;
            case 35 -> 190;
            case 36 -> 5;
            case 37 -> 156;
            case 38 -> 91;
            case 39 -> 32;
            case 40 -> 63;
            case 41 -> 170;
            case 42 -> 129;
            case 43 -> 222;
            case 44 -> 150;
            case 45 -> 188;
            case 46 -> 250;
            case 47 -> 90;
            case 48 -> 41;
            case 49 -> 254;
            case 50 -> 10;
            case 51 -> 192;
            case 52 -> 73;
            case 53 -> 31;
            case 54 -> 8;
            case 55 -> 186;
            case 56 -> 243;
            case 57 -> 88;
            case 58 -> 122;
            case 59 -> 13;
            case 60 -> 125;
            case 61 -> 57;
            case 62 -> 78;
            case 63 -> 149;
            case 64 -> 204;
            case 65 -> 104;
            case 66 -> 106;
            case 67 -> 205;
            case 68 -> 155;
            case 69 -> 126;
            case 70 -> 115;
            case 71 -> 75;
            case 72 -> 52;
            case 73 -> 218;
            case 74 -> 202;
            case 75 -> 77;
            case 76 -> 228;
            case 77 -> 200;
            case 78 -> 203;
            case 79 -> 209;
            case 80 -> 92;
            case 81 -> 244;
            case 82 -> 47;
            case 83 -> 4;
            case 84 -> 62;
            case 85 -> 162;
            case 86 -> 117;
            case 87 -> 2;
            case 88 -> 15;
            case 89 -> 153;
            case 90 -> 164;
            case 91 -> 198;
            case 92 -> 38;
            case 93 -> 255;
            case 94 -> 107;
            case 95 -> 195;
            case 96 -> 95;
            case 97 -> 58;
            case 98 -> 171;
            case 99 -> 6;
            case 100 -> 48;
            case 101 -> 145;
            case 102 -> 33;
            case 103 -> 59;
            case 104 -> 109;
            case 105 -> 221;
            case 106 -> 169;
            case 107 -> 206;
            case 108 -> 141;
            case 109 -> 191;
            case 110 -> 25;
            case 111 -> 215;
            case 112 -> 216;
            case 113 -> 223;
            case 114 -> 248;
            case 115 -> 12;
            case 116 -> 220;
            case 117 -> 196;
            case 118 -> 89;
            case 119 -> 182;
            case 120 -> 81;
            case 121 -> 44;
            case 122 -> 121;
            case 123 -> 103;
            case 124 -> 179;
            case 125 -> 17;
            case 126 -> 43;
            case 127 -> 102;
            case 128 -> 187;
            case 129 -> 133;
            case 130 -> 120;
            case 131 -> 96;
            case 132 -> 214;
            case 133 -> 46;
            case 134 -> 93;
            case 135 -> 197;
            case 136 -> 252;
            case 137 -> 154;
            case 138 -> 249;
            case 139 -> 110;
            case 140 -> 11;
            case 141 -> 135;
            case 142 -> 26;
            case 143 -> 240;
            case 144 -> 241;
            case 145 -> 174;
            case 146 -> 22;
            case 147 -> 50;
            case 148 -> 138;
            case 149 -> 127;
            case 150 -> 167;
            case 151 -> 247;
            case 152 -> 16;
            case 153 -> 201;
            case 154 -> 101;
            case 155 -> 173;
            case 156 -> 124;
            case 157 -> 67;
            case 158 -> 119;
            case 159 -> 98;
            case 160 -> 42;
            case 161 -> 70;
            case 162 -> 87;
            case 163 -> 233;
            case 164 -> 238;
            case 165 -> 35;
            case 166 -> 112;
            case 167 -> 23;
            case 168 -> 168;
            case 169 -> 213;
            case 170 -> 54;
            case 171 -> 219;
            case 172 -> 178;
            case 173 -> 236;
            case 174 -> 176;
            case 175 -> 253;
            case 176 -> 130;
            case 177 -> 76;
            case 178 -> 3;
            case 179 -> 224;
            case 180 -> 146;
            case 181 -> 246;
            case 182 -> 68;
            case 183 -> 0;
            case 184 -> 21;
            case 185 -> 231;
            case 186 -> 7;
            case 187 -> 60;
            case 188 -> 137;
            case 189 -> 9;
            case 190 -> 128;
            case 191 -> 37;
            case 192 -> 123;
            case 193 -> 105;
            case 194 -> 227;
            case 195 -> 159;
            case 196 -> 108;
            case 197 -> 251;
            case 198 -> 158;
            case 199 -> 142;
            case 200 -> 82;
            case 201 -> 157;
            case 202 -> 53;
            case 203 -> 113;
            case 204 -> 100;
            case 205 -> 34;
            case 206 -> 180;
            case 207 -> 194;
            case 208 -> 83;
            case 209 -> 64;
            case 210 -> 139;
            case 211 -> 148;
            case 212 -> 230;
            case 213 -> 84;
            case 214 -> 116;
            case 215 -> 79;
            case 216 -> 136;
            case 217 -> 20;
            case 218 -> 51;
            case 219 -> 24;
            case 220 -> 207;
            case 221 -> 18;
            case 222 -> 49;
            case 223 -> 152;
            case 224 -> 239;
            case 225 -> 30;
            case 226 -> 56;
            case 227 -> 1;
            case 228 -> 72;
            case 229 -> 234;
            case 230 -> 211;
            case 231 -> 217;
            case 232 -> 99;
            case 233 -> 61;
            case 234 -> 189;
            case 235 -> 86;
            case 236 -> 14;
            case 237 -> 163;
            case 238 -> 118;
            case 239 -> 161;
            case 240 -> 172;
            case 241 -> 45;
            case 242 -> 69;
            case 243 -> 111;
            case 244 -> 232;
            case 245 -> 237;
            case 246 -> 74;
            case 247 -> 160;
            case 248 -> 226;
            case 249 -> 212;
            case 250 -> 165;
            case 251 -> 229;
            case 252 -> 85;
            case 253 -> 65;
            case 254 -> 71;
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

         o[var3] = new String(var4).intern();
      }

      return o[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15956;
      if (D[var3] == null) {
         D[var3] = (int)(w[var3] ^ var1);
      }

      return D[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 12600) & 32767;
      if (H[var3] == null) {
         H[var3] = E[var3] ^ var1;
      }

      return H[var3];
   }
}
