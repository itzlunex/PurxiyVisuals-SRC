package dev.purxiy.features.afterglow;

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
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.gfx.shader.ShaderPipeline;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5819;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

final class AfterglowPurxiyAfterglow {
   private static final int e;
   private static final float T = 0.2F;
   private static final float U = 0.9F;
   private static final int a;
   private static final int z;
   private static final int Z;
   private final class_5819 u = class_5819.method_43047();
   int V;
   private double[] P = new double[64];
   private double[] s = new double[64];
   private double[] W = new double[64];
   private float[] I = new float[64];
   private float[] v = new float[64];
   private float[] b = new float[64];
   private float[] h = new float[64];
   private float[] d = new float[64];
   private float[] Q = new float[64];
   private float[] L = new float[64];
   private float[] q = new float[64];
   private float[] k = new float[64];
   private float[] c = new float[64];
   private float[] A = new float[64];
   private float[] w = new float[64];
   private float[] B = new float[64];
   private float[] f = new float[64];
   private float[] j = new float[64];
   private float[] g = new float[64];
   private float[] H = new float[64];
   private float[] R = new float[64];
   private float[] n = new float[64];
   private AfterglowHelper_B[] S = new AfterglowHelper_B[64];
   private long[] t = new long[256];
   private ByteBuffer Y;
   private int N;
   private GpuBuffer G;
   private GpuBuffer J;
   private ByteBuffer M;
   private String K;
   private boolean y;
   private GpuQuery C;
   private double i;
   private int F;
   private static final String[] l;
   private static final String[] m;
   private static final long[] o;
   private static final Integer[] p;
   private static final long[] r;
   private static final Long[] x;

   void clear() {
      this.V = 0;
   }

   void emit(AfterglowHelper_B var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11) {
      long var12 = 116334771831716L;
      long var14 = var12 ^ 282617045688L;
      if (this.V < 2400) {
         this.U(var14, this.V + 1);
         class_5819 var16 = this.u;
         int var17 = this.V++;
         float var18 = class_3532.method_16439(var16.method_43057(), var1.S, var1.z) * var11;
         float var19 = class_3532.method_16439(var16.method_43057(), var1.t, var1.P) * var11;
         this.P[var17] = var2 + (double)var8 * 0.02;
         this.s[var17] = var4 + (double)var9 * 0.02;
         this.W[var17] = var6 + (double)var10 * 0.02;
         this.I[var17] = var8 * var18 + (var16.method_43057() - 0.5F) * 0.12F;
         this.v[var17] = var9 * var18 * 0.5F + var19;
         this.b[var17] = var10 * var18 + (var16.method_43057() - 0.5F) * 0.12F;
         this.h[var17] = 0.0F;
         this.d[var17] = class_3532.method_16439(var16.method_43057(), var1.X, var1.U);
         this.Q[var17] = class_3532.method_16439(var16.method_43057() * var16.method_43057(), var1.V, var1.C);
         float var20 = var16.method_43057();
         this.L[var17] = var20 < 0.72F ? var16.method_43057() * 0.6F : 0.6F + var16.method_43057() * 0.4F;
         this.q[var17] = var16.method_43057();
         this.k[var17] = var16.method_43057() * (float) (Math.PI * 2);
         this.c[var17] = 1.5F + var16.method_43057() * 2.5F;
         this.A[var17] = var16.method_43057() * (float) (Math.PI * 2);
         this.w[var17] = class_3532.method_16439(var16.method_43057(), var1.c, var1.Y) * (var16.method_43056() ? 1.0F : -1.0F);
         this.S[var17] = var1;
         if (var1.m == 2) {
            float var21 = var16.method_43057() * (float) (Math.PI * 2);
            float var22 = (float)Math.acos((double)(2.0F * var16.method_43057() - 1.0F));
            float var23 = var16.method_43057() * (float) (Math.PI * 2);
            float var24 = class_3532.method_15374((double)(var23 * 0.5F));
            this.B[var17] = class_3532.method_15374((double)var22) * class_3532.method_15362((double)var21) * var24;
            this.f[var17] = class_3532.method_15362((double)var22) * var24;
            this.j[var17] = class_3532.method_15374((double)var22) * class_3532.method_15374((double)var21) * var24;
            this.g[var17] = class_3532.method_15362((double)(var23 * 0.5F));
            float var25 = var16.method_43057() * (float) (Math.PI * 2);
            float var26 = (float)Math.acos((double)(2.0F * var16.method_43057() - 1.0F));
            float var27 = this.w[var17];
            this.H[var17] = class_3532.method_15374((double)var26) * class_3532.method_15362((double)var25) * var27;
            this.R[var17] = class_3532.method_15362((double)var26) * var27;
            this.n[var17] = class_3532.method_15374((double)var26) * class_3532.method_15374((double)var25) * var27;
         } else {
            this.B[var17] = this.f[var17] = this.j[var17] = 0.0F;
            this.g[var17] = 1.0F;
         }
      }
   }

   void update(float var1, float var2) {
      long var3 = 1028005498687L;
      long var5 = var3 ^ 5268392586238L;
      if (!(var1 <= 0.0F)) {
         for (int var7 = 0; var7 < this.V; var7++) {
            this.h[var7] = this.h[var7] + var1;
            if (this.h[var7] >= this.d[var7]) {
               this.I(var5, var7--);
            } else {
               AfterglowHelper_B var8 = this.S[var7];
               float var9 = (float)Math.exp((double)(-var8.e * var1));
               float var10 = this.k[var7] + var2 * this.c[var7] * 0.6F;
               this.I[var7] = this.I[var7] * var9 + class_3532.method_15362((double)var10) * var8.D * var1;
               this.v[var7] = this.v[var7] * var9 + var8.n * var1;
               this.b[var7] = this.b[var7] * var9 + class_3532.method_15374((double)(var10 * 1.3F + 0.7F)) * var8.D * var1;
               this.P[var7] = this.P[var7] + (double)(this.I[var7] * var1);
               this.s[var7] = this.s[var7] + (double)(this.v[var7] * var1);
               this.W[var7] = this.W[var7] + (double)(this.b[var7] * var1);
               this.A[var7] = this.A[var7] + this.w[var7] * var1;
               if (var8.m == 2) {
                  this.i(var7, var1);
               }
            }
         }
      }
   }

   private void i(int var1, float var2) {
      float var3 = this.H[var1] * var2 * 0.5F;
      float var4 = this.R[var1] * var2 * 0.5F;
      float var5 = this.n[var1] * var2 * 0.5F;
      float var6 = this.B[var1];
      float var7 = this.f[var1];
      float var8 = this.j[var1];
      float var9 = this.g[var1];
      float var10 = var6 + var3 * var9 + var4 * var8 - var5 * var7;
      float var11 = var7 + var4 * var9 + var5 * var6 - var3 * var8;
      float var12 = var8 + var5 * var9 + var3 * var7 - var4 * var6;
      float var13 = var9 - var3 * var6 - var4 * var7 - var5 * var8;
      float var14 = class_3532.method_48119(var10 * var10 + var11 * var11 + var12 * var12 + var13 * var13);
      this.B[var1] = var10 * var14;
      this.f[var1] = var11 * var14;
      this.j[var1] = var12 * var14;
      this.g[var1] = var13 * var14;
   }

   private void I(long var1, int var3) {
      boolean var4 = false;
      int var10000 = 0;
      int var5 = --this.V;
      if (var1 >= 1L) {
         if (false) {
            return;
         }

         var10000 = var3;
      }

      if (var10000 != var5) {
         this.P[var3] = this.P[var5];
         this.s[var3] = this.s[var5];
         this.W[var3] = this.W[var5];
         this.I[var3] = this.I[var5];
         this.v[var3] = this.v[var5];
         this.b[var3] = this.b[var5];
         this.h[var3] = this.h[var5];
         this.d[var3] = this.d[var5];
         this.Q[var3] = this.Q[var5];
         this.L[var3] = this.L[var5];
         this.q[var3] = this.q[var5];
         this.k[var3] = this.k[var5];
         this.c[var3] = this.c[var5];
         this.A[var3] = this.A[var5];
         this.w[var3] = this.w[var5];
         this.B[var3] = this.B[var5];
         this.f[var3] = this.f[var5];
         this.j[var3] = this.j[var5];
         this.g[var3] = this.g[var5];
         this.H[var3] = this.H[var5];
         this.R[var3] = this.R[var5];
         this.n[var3] = this.n[var5];
         this.S[var3] = this.S[var5];
      }
   }

   private void U(long var1, int var3) {
      int var10000;
      label23: {
         boolean var4 = false;
         var10000 = var3;
         int var10001 = 0;
         if (var1 > 1L) {
            if (false) {
               break label23;
            }

            var10001 = this.P.length;
         }

         if (var1 > 0L) {
            if (var3 <= var10001) {
               return;
            }

            short var6 = 12128;
            long var7 = 8682764783670924845L ^ var1;
            var10000 = 2400;
            var10001 = Math.max(var3, this.P.length * 2);
         }

         var10000 = Math.min(var10000, var10001);
      }

      int var5 = var10000;
      this.P = Arrays.copyOf(this.P, var5);
      this.s = Arrays.copyOf(this.s, var5);
      this.W = Arrays.copyOf(this.W, var5);
      this.I = Arrays.copyOf(this.I, var5);
      this.v = Arrays.copyOf(this.v, var5);
      this.b = Arrays.copyOf(this.b, var5);
      this.h = Arrays.copyOf(this.h, var5);
      this.d = Arrays.copyOf(this.d, var5);
      this.Q = Arrays.copyOf(this.Q, var5);
      this.L = Arrays.copyOf(this.L, var5);
      this.q = Arrays.copyOf(this.q, var5);
      this.k = Arrays.copyOf(this.k, var5);
      this.c = Arrays.copyOf(this.c, var5);
      this.A = Arrays.copyOf(this.A, var5);
      this.w = Arrays.copyOf(this.w, var5);
      this.B = Arrays.copyOf(this.B, var5);
      this.f = Arrays.copyOf(this.f, var5);
      this.j = Arrays.copyOf(this.j, var5);
      this.g = Arrays.copyOf(this.g, var5);
      this.H = Arrays.copyOf(this.H, var5);
      this.R = Arrays.copyOf(this.R, var5);
      this.n = Arrays.copyOf(this.n, var5);
      this.S = Arrays.copyOf(this.S, var5);
   }

   void addPass(class_9909 var1, class_9960 var2, GpuBufferSlice var3, float[] var4, float var5, float var6) {
      long var7 = 36148653872915L;
      long var9 = var7 ^ 80613115428273L;
      long var11 = var7 ^ 51336736554704L;
      class_4184 var13 = class_310.method_1551().field_1773.method_19418();
      this.N = this.V > 0 ? this.U(var13, var4, var11, var6) : 0;
      if (this.N != 0 && RenderSystem.getDevice().precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.AMBIENCE).isValid()) {
         class_9916 var14 = var1.method_61911("purxiy_afterglow");
         class_9925 var15;
         if (var2.field_53094 != null) {
            var2.field_53094 = var14.method_61933(var2.field_53094);
            var14.method_61928(var2.field_53091);
            var15 = var2.field_53094;
         } else {
            var2.field_53091 = var14.method_61933(var2.field_53091);
            var15 = var2.field_53091;
         }

         class_9925 var16 = var2.field_53091;
         int var17 = this.N;
         var14.method_61929(() -> {
            long var8 = var9 ^ 19198964322586L;
            RenderSystem.setShaderFog(var3);
            this.n((class_276)var15.get(), (class_276)var16.get(), var17, var8, var5);
         });
      }
   }

   private int U(class_4184 var1, float[] var2, long var3, float var5) {
      AfterglowPurxiyAfterglow var24 = null;
      AfterglowPurxiyAfterglow var28 = null;
      long var6 = var3 ^ 51489272845489L;
      long var8 = var3 ^ 1124247406825L;
      class_243 var11 = var1.method_71156();
      byte var10 = 0;
      Vector3fc var12 = var1.method_19335();
      float var13 = var12.x();
      float var14 = var12.y();
      float var15 = var12.z();
      int var10000 = this.t.length;
      if (var10 == 0) {
         if (var10000 < this.V) {
            this.t = new long[Math.max(this.V, this.t.length * 2)];
         }

         var10000 = 0;
      }

      int var16 = var10000;
      int var17 = 0;

      label82: {
         while (true) {
            if (var17 < this.V) {
               var24 = this;
               if (var3 < 1L) {
                  break label82;
               }

               float var18 = (float)(this.P[var17] - var11.field_1352);
               if (var10 != 0) {
                  break;
               }

               label76: {
                  label75: {
                     float var21;
                     label89: {
                        float var19 = (float)(this.s[var17] - var11.field_1351);
                        float var20 = (float)(this.W[var17] - var11.field_1350);
                        var21 = var18 * var13 + var19 * var14 + var20 * var15;
                        float var29;
                        var10000 = (var29 = var21 - ((float)Math.sqrt((double)(var18 * var18 + var19 * var19 + var20 * var20)) * 0.17F - 0.6F)) == 0.0F
                           ? 0
                           : (var29 < 0.0F ? -1 : 1);
                        if (var3 > 0L) {
                           if (var10000 >= 0) {
                              break label89;
                           }

                           var10000 = var10;
                        }

                        if (var3 < 1L) {
                           break label76;
                        }

                        if (var10000 == 0) {
                           break label75;
                        }
                     }

                     long[] var26 = this.t;
                     int var10001 = var16++;
                     long var10002 = (long)Float.floatToRawIntBits(Math.max(var21, 0.0F));
                     short var10003 = 4467;
                     long var10004 = 4238292942403903719L ^ var3;
                     var26[var10001] = var10002 << 32 | (long)var17;
                  }

                  var17++;
                  var10000 = var10;
               }

               if (var10000 == 0) {
                  continue;
               }
            }

            if (var3 >= 1L) {
               if (var10 != 0) {
                  return var16;
               }

               if (var16 == 0) {
                  return 0;
               }

               Arrays.sort(this.t, 0, var16);
               this.x(var16, var6);
            }
            break;
         }

         var24 = this;
      }

      long var22 = MemoryUtil.memAddress(var24.Y);
      int var23 = 0;

      while (true) {
         if (var23 < var16) {
            var28 = this;
            if (var10 != 0) {
               break;
            }

            this.E(var22 + (long)var23 * (long)Z, (int)this.t[var16 - 1 - var23], var11, var2, var5, var8);
            var23++;
            if (var10 == 0) {
               continue;
            }
         }

         if (var3 < 0L) {
            return var16;
         }

         var28 = this;
         break;
      }

      var28.Y.clear().limit(var16 * Z);
      return var16;
   }

   private void E(long var1, int var3, class_243 var4, float[] var5, float var6, long var7) {
      float var31 = 0.0F;
      long var35 = 0L;
      byte var32 = 0;
      float var33 = 0.0F;
      long var9 = var7 ^ 58666919140881L;
      AfterglowHelper_B var12 = this.S[var3];
      float var13 = this.h[var3] / this.d[var3];
      float var14 = dev.purxiy.features.afterglow.AfterglowSounds2.smoothstep(0.0F, 0.07F, this.h[var3])
         * (1.0F - dev.purxiy.features.afterglow.AfterglowSounds2.smoothstep(0.35F, 1.0F, var13));
      byte var11 = 0;
      float var15 = this.L[var3];
      float var40;
      int var10000 = (var40 = var15 - 0.6F) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
      if (var11 == 0) {
         var10000 = var10000 < 0 ? 0 : 3;
      }

      int var16;
      label110: {
         var16 = var10000;
         float var30 = var15;
         if (var11 == 0) {
            float var10001 = 0.6F;
            if (var7 >= 0L) {
               if (var15 < 0.6F) {
                  var31 = var15 / 0.6F;
                  break label110;
               }

               var30 = var15;
               var10001 = 0.6F;
            }

            var30 -= var10001;
         }

         var31 = var30 / 0.4F;
      }

      float var18;
      float var19;
      float var20;
      float var22;
      float var23;
      float var24;
      float var26;
      float var27;
      label102: {
         label101: {
            label100: {
               label114: {
                  float var25;
                  label115: {
                     float var17 = var31;
                     var32 = var11;
                     var18 = var5[var16] + (var5[var16 + 3] - var5[var16]) * var17;
                     var19 = var5[var16 + 1] + (var5[var16 + 4] - var5[var16 + 1]) * var17;
                     var20 = var5[var16 + 2] + (var5[var16 + 5] - var5[var16 + 2]) * var17;
                     float var21 = var12.M + (1.0F - var12.M) * 0.3F * (1.0F - dev.purxiy.features.afterglow.AfterglowSounds2.smoothstep(0.0F, 0.3F, this.h[var3]));
                     var22 = var18 + (1.0F - var18) * var21;
                     var23 = var19 + (1.0F - var19) * var21;
                     var24 = var20 + (1.0F - var20) * var21;
                     var25 = this.k[var3] + var6 * this.c[var3];
                     var26 = 1.0F;
                     var27 = 0.0F;
                     if (var7 > 1L) {
                        if (var11 == 0) {
                           switch (var12.m) {
                              case 0:
                                 var26 = 1.0F - 0.3F * (0.5F + 0.5F * class_3532.method_15374((double)var25));
                                 break;
                              case 1:
                                 break label115;
                              case 2:
                                 break label100;
                              default:
                                 break label101;
                           }
                        }

                        var32 = var11;
                     }

                     if (var7 < 0L) {
                        break label114;
                     }

                     if (var32 == 0) {
                        break label101;
                     }
                  }

                  var33 = 0.75F;
                  if (var7 <= 0L) {
                     break label102;
                  }

                  var26 = 0.75F;
                  var32 = var11;
                  var27 = 1.3F * (float)Math.pow((double)(0.5F + 0.5F * class_3532.method_15374((double)(var25 * 1.6F))), 10.0);
               }

               if (var32 == 0) {
                  break label101;
               }
            }

            var27 = 0.58F + 0.16F * this.q[var3];
         }

         var33 = this.Q[var3] * (1.0F - 0.35F * var13);
      }

      float var28;
      label78: {
         var28 = var33;
         var10000 = var12.m;
         byte var36 = var11;
         if (var7 > 0L) {
            if (var11 != 0) {
               break label78;
            }

            var36 = 2;
         }

         var10000 = var12.m == var36 ? 1 : 0;
      }

      int var29;
      float var38;
      label116: {
         var29 = var10000;
         MemoryUtil.memPutFloat(var1, (float)(this.P[var3] - var4.field_1352));
         var35 = var1 + b(28360, 8916137211179462879L ^ var7);
         double var37 = this.s[var3];
         if (var7 > 1L) {
            var38 = (float)(var37 - var4.field_1351);
            if (var11 != 0) {
               break label116;
            }

            MemoryUtil.memPutFloat(var35, var38);
            var35 = var1 + b(939, 7937133623944813993L ^ var7);
            var37 = this.W[var3] - var4.field_1350;
         }

         MemoryUtil.memPutFloat(var35, (float)var37);
         MemoryUtil.memPutFloat(var1 + b(24030, 8386517144081679327L ^ var7), var28);
         MemoryUtil.memPutFloat(var1 + b(31645, 2046619872657794443L ^ var7), (float)var12.m);
         var35 = var1 + b(15010, 7769078469873476775L ^ var7);
         float[] var39 = this.A;
         int var10002 = var3;
         if (var7 > 0L) {
            MemoryUtil.memPutFloat(var35, this.A[var3]);
            MemoryUtil.memPutFloat(var1 + b(21224, 9145935806975954150L ^ var7), this.q[var3]);
            MemoryUtil.memPutFloat(var1 + b(13242, 2763169644002913724L ^ var7), var27);
            var35 = var1 + b(27962, 2152654752805843767L ^ var7);
            if (var29 == 0) {
               var38 = 0.0F;
               break label116;
            }

            var39 = this.B;
            var10002 = var3;
         }

         var38 = var39[var10002];
      }

      MemoryUtil.memPutFloat(var35, var38);
      MemoryUtil.memPutFloat(var1 + b(9462, 4709322240474200826L ^ var7), var29 != 0 ? this.f[var3] : 0.0F);
      MemoryUtil.memPutFloat(var1 + b(32195, 3101699965157565380L ^ var7), var29 != 0 ? this.j[var3] : 0.0F);
      MemoryUtil.memPutFloat(var1 + b(3440, 1960838656056726393L ^ var7), var29 != 0 ? this.g[var3] : 1.0F);
      J(var1 + b(22052, 6065810706291738660L ^ var7), var9, var22, var23, var24, var14 * var12.G * Math.min(var26, 1.0F));
      J(var1 + b(31453, 3898861176301315272L ^ var7), var9, var18, var19, var20, var14 * var12.T * var26);
      MemoryUtil.memCopy(var1, var1 + (long)z, (long)z);
      MemoryUtil.memCopy(var1, var1 + (long)z * b(8589, 1585264247465787270L ^ var7), (long)z);
      MemoryUtil.memCopy(var1, var1 + (long)z * b(2053, 7400519053785765391L ^ var7), (long)z);
   }

   private static void J(long var0, long var2, float var4, float var5, float var6, float var7) {
      MemoryUtil.memPutByte(var0, (byte)t(var4));
      MemoryUtil.memPutByte(var0 + 1L, (byte)t(var5));
      MemoryUtil.memPutByte(var0 + b(18396, 7587294719530911689L ^ var2), (byte)t(var6));
      MemoryUtil.memPutByte(var0 + b(10046, 2809590226665744172L ^ var2), (byte)t(var7));
   }

   private static int t(float var0) {
      return Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F);
   }

   private void x(int var1, long var2) {
      ByteBuffer var12 = null;
      byte var4;
      int var7;
      label51: {
         int var5;
         label54: {
            var5 = var1 * Z;
            var4 = 0;
            AfterglowPurxiyAfterglow var10000 = this;
            if (var4 == 0) {
               if (this.Y == null) {
                  break label54;
               }

               var10000 = this;
            }

            var7 = var10000.Y.capacity();
            int var10001 = var4;
            if (var2 >= 0L) {
               if (var4 != 0) {
                  break label51;
               }

               var10001 = var5;
            }

            if (var7 >= var10001) {
               return;
            }
         }

         var7 = var5;
      }

      int var9;
      label39: {
         AfterglowPurxiyAfterglow var8 = this;
         if (var4 == 0) {
            if (this.Y == null) {
               short var10 = 25159;
               long var10002 = 1917760423127189349L ^ var2;
               var9 = 64 * Z;
               break label39;
            }

            var8 = this;
         }

         var9 = var8.Y.capacity() * 2;
      }

      label33: {
         int var6 = Math.max(var7, var9);
         AfterglowPurxiyAfterglow var11 = this;
         if (var4 == 0) {
            var12 = this.Y;
            if (var2 <= 1L) {
               break label33;
            }

            if (this.Y == null) {
               var12 = MemoryUtil.memAlloc(var6);
               break label33;
            }

            var11 = this;
         }

         var12 = MemoryUtil.memRealloc(var11.Y, var6);
      }

      this.Y = var12;
   }
   private void n(class_276 var1, class_276 var2, int var3, long var4, float var6) {
      RenderPass var45 = null;
      long var7 = var4 ^ 91798163173343L;
      long var9 = var4 ^ 102321639260784L;
      long var10001 = var4 ^ 128863353163313L;
      int var11 = (int)((var4 ^ 128863353163313L) >>> 48);
      int var12 = (int)((var4 ^ 128863353163313L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      boolean var14 = false;

      Throwable var10000;
      label159: {
         GpuTextureView var15;
         GpuTextureView var16;
         try {
            var15 = var1.method_71639();
            var16 = var2.method_71640();
            if (var15 == null || var16 == null) {
               return;
            }
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var47 = false;
            break label159;
         }

         try {
            GpuDevice var17 = RenderSystem.getDevice();
            CommandEncoder var18 = var17.createCommandEncoder();
            this.w(var17, var9, var3 * Z);
            var18.writeToBuffer(this.G.slice(0L, (long)var3 * (long)Z), this.Y);
            Std140Builder var19 = Std140Builder.intoBuffer(this.M.clear())
               .putVec4(0.05F, class_310.method_1551().field_1773.method_32796(), 0.2F, 0.0F)
               .putVec4((float)var15.getWidth(0), (float)var15.getHeight(0), 0.9F, 0.0F)
               .putVec4(0.85F * var6, 0.4F, 0.6F, 0.0F);
            var18.writeToBuffer(this.J.slice(), var19.get());
            GpuBufferSlice var20 = RenderSystem.getDynamicUniforms()
               .method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
            class_5590 var21 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var22 = var21.method_68274(var3 * a(15318, 6063613435732990003L ^ var4));
            GpuQuery var23 = this.y ? this.C(var18, (short)var11, var12, (char)var13) : null;

            try {
               label166: {
                  RenderPass var24 = var18.createRenderPass(
                     () -> a(1070841900 - (char)-11259, -1070710830 + -((char)-7783), (int)var7), var15, OptionalInt.empty()
                  );
                  if (var4 > 1L) {
                     try {
                        var24.setPipeline(dev.purxiy.gfx.shader.ShaderPipeline.AMBIENCE);
                        RenderSystem.bindDefaultUniforms(var24);
                        var45 = var24;
                        if (var4 < 1L) {
                           break label166;
                        }

                        var24.setUniform(a(1396419780 - (char)-5945, 1396419780 - (char)-11987, (int)var4), var20);
                        var24.setUniform(a(1396419780 - (char)-5937, 1396288710 + (char)-21, (int)var4), this.J);
                        var24.bindTexture(
                           a(1396419780 - (char)-5939, 1396288710 + (char)-5213, (int)var4),
                           var16,
                           RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST)
                        );
                        int var46 = 1396419780 - (char)-5941;
                        var24.setVertexBuffer(0, this.G);
                        int var51 = 1396419780 - (char)-3927;
                        int var10002 = (int)var4;
                        var24.setIndexBuffer(var22, var21.method_31924());
                        var24.drawIndexed(0, 0, var3 * a(21563, 3458646172235729L ^ var4), 1);
                        dev.purxiy.features.afterglow.AfterglowSounds2.metric(a(var46, var51, var10002));
                     } catch (Throwable var36) {
                        label134: {
                           RenderPass var43 = var24;
                           if (var4 >= 1L) {
                              if (var24 == null) {
                                 throw var36;
                              }

                              try {
                                 var43 = var24;
                              } catch (Throwable var35) {
                                 var10000 = var35;
                                 boolean var49 = false;
                                 break label134;
                              }
                           }

                           try {
                              var43.close();
                              throw var36;
                           } catch (Throwable var34) {
                              var10000 = var34;
                              boolean var50 = false;
                           }
                        }

                        Throwable var26 = var10000;
                        var36.addSuppressed(var26);
                        throw var36;
                     }
                  }

                  if (var24 == null) {
                     return;
                  }

                  var45 = var24;
               }

               var45.close();
               return;
            } finally {
               if (var23 != null) {
                  var18.timerQueryEnd(var23);
                  this.C = var23;
               }
            }
         } catch (Throwable var38) {
            var10000 = var38;
            boolean var48 = false;
         }
      }

      Throwable var40;
      label167: {
         var40 = var10000;
         boolean var42 = false;
         dev.purxiy.features.afterglow.AfterglowSounds2.metric(a(1396419780 - (char)-5935, -1396288710 + -((char)-8072), (int)var4));
         String var41 = var40.toString();
         if (var4 > 1L) {
            if (false) {
               break label167;
            }

            var42 = var41.equals(this.K);
         }

         if (var42) {
            return;
         }

         this.K = var41;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a(1396419780 - (char)-5943, 1396419780 - (char)-5493, (int)var4), var40);
   }

   private void w(GpuDevice var1, long var2, int var4) {
      int var12 = 0;
      long var5 = var2 ^ 116097291521470L;
      long var7 = var2 ^ 119158803588294L;
      boolean var9 = false;
      if (this.J == null) {
         this.J = var1.createBuffer(
            dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(-836881950 - -((char)-26032), -836881950 - -((char)-25869), (int)var5)),
            a(18028, 8851357445768144887L ^ var2),
            b(5265, 1850080142069830268L ^ var2)
         );
         this.M = MemoryUtil.memAlloc(a(14673, 99645807789021389L ^ var2));
      }

      long var10000;
      label58: {
         label57: {
            if (this.G != null) {
               var10000 = this.G.size();
               int var10001 = 0;
               if (var2 > 0L) {
                  if (false) {
                     break label58;
                  }

                  var10001 = var4;
               }

               long var15;
               var12 = (var15 = var10000 - (long)var10001) == 0L ? 0 : (var15 < 0L ? -1 : 1);
               if (var2 < 1L) {
                  break label57;
               }

               if (var12 >= 0) {
                  return;
               }
            }

            var12 = 1877;
         }

         var10000 = b(var12, 7416902778515554751L ^ var2);
      }

      long var10 = var10000;

      while (true) {
         if (var10 < (long)var4) {
            boolean var13 = false;
            if (var2 >= 1L) {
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

         if (var2 >= 1L) {
            label34: {
               GpuBuffer var14 = this.G;
               if (var2 >= 1L) {
                  if (this.G == null) {
                     break label34;
                  }

                  var14 = this.G;
               }

               var14.close();
            }

            this.G = var1.createBuffer(
               dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(501473820 + 17196, 501473820 + 31490, (int)var7)), a(31205, 4619041198779259003L ^ var2), var10
            );
         }
         break;
      }
   }

   void setTiming(boolean var1) {
      this.y = var1;
      this.i = 0.0;
      this.F = 0;
   }

   private GpuQuery C(CommandEncoder var1, short var2, int var3, char var4) {
      long var5 = (long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48;
      boolean var7 = false;
      if (this.C != null) {
         AfterglowPurxiyAfterglow var10;
         int var10001;
         label35: {
            OptionalLong var8 = this.C.getValue();
            int var10000 = 0;
            if (var2 >= 0) {
               if (true) {
                  if (var8.isEmpty()) {
                     return null;
                  }

                  var10 = this;
                  if (var3 >= 0) {
                     this.C.close();
                     this.C = null;
                     var10 = this;
                  }

                  var10.i = var10.i + (double)var8.getAsLong() / 1000000.0;
               }

               var10 = this;
               var10001 = this.F;
               if (var3 < 0) {
                  break label35;
               }

               var10000 = ++this.F;
            }

            if (var10000 != a(16660, 5912354052376374465L ^ var5)) {
               return var1.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(89782950 - (char)-4897, 89782950 - (char)-3135, (int)var5),
                  new Object[]{
                     String.format(Locale.ROOT, a(89782950 - (char)-4895, -89782950 - -((char)-20321), (int)var5), this.i / (double)this.F), this.V, this.N
                  }
               );
            this.i = 0.0;
            var10 = this;
            var10001 = 0;
         }

         var10.F = var10001;
      }

      return var1.timerQueryBegin();
   }

   public void releaseInstanceResources() {
      int var3 = 0;

      try {
         if (this.C != null) {
            this.C.close();
         }
      } catch (Exception var68) {
         var3++;
      } finally {
         this.C = null;
      }

      try {
         if (this.G != null) {
            this.G.close();
         }
      } catch (Exception var66) {
         var3++;
      } finally {
         this.G = null;
      }

      try {
         if (this.J != null) {
            this.J.close();
         }
      } catch (Exception var64) {
         var3++;
      } finally {
         this.J = null;
      }

      try {
         if (this.Y != null) {
            MemoryUtil.memFree(this.Y);
         }
      } catch (Exception var62) {
         var3++;
      } finally {
         this.Y = null;
      }

      try {
         if (this.M != null) {
            MemoryUtil.memFree(this.M);
         }
      } catch (Exception var60) {
         var3++;
      } finally {
         this.M = null;
      }

      if (var3 != 0) {
         throw new IllegalStateException("Private visual instance GPU cleanup failed");
      }
   }
   static {
      String[] var19 = new String[13];
      int var17 = 0;
      String var16 = "Ho\u0095;üÆRI\u0015\u0080\u0018\u0083\u0002ö\u0002Å\u0019å\u0014\u0004TÎ+kô¢7îuÜ(Ù\u001e\tY{N\u0004:\u0094ö\u009b\u0011 ®6\u0097\u0013y\u0017\u0099\u0012\u001ce¦Æp¦l\u000b\u0019ÿËG¯¦Tf\u001b\u0003ÊÚÊZß\tà\u0013\u00853\u00adu8ûxE)E<\u0010QL\u008b;à¨µ¯%ô\"Ü_©ak@\u009a\u008f[\u0088\u0082A%\u0018T\u0007QøÁàÙ`ÇÑ\u000b\r1*\t:\u0082xnl3ñTã4VU«apöL\u0012Z\u0000ÃKÇ\u0092\u0097\u0007^Ú\u000e¡4\u0088\u0011\u0014\u007f\u0017:T}\u0004ü\u0005É¿ É<\u0010\u0084\t(÷K_Ûz´æ,O\u0084oÒö\fËüUW§ì&otÑà²Hc\rÔwÔO(xÊ¦ãG}níÖ\u0095\u0016¯4\u0017\u009f8\u0083(\u001fPO#%ø8^þÖ(\u007fu5þÑ«É¨\u009eº¹µg<\u009eRt\u000eq#7¢ÂÆÊ\u0092²&\u0082`\u0093ATµ\u000f\u008b\u000eÅ\u0016\u0000\u0014N#\u001aùÅ\u0006\u0086ñÕ.";
      int var18 = "Ho\u0095;üÆRI\u0015\u0080\u0018\u0083\u0002ö\u0002Å\u0019å\u0014\u0004TÎ+kô¢7îuÜ(Ù\u001e\tY{N\u0004:\u0094ö\u009b\u0011 ®6\u0097\u0013y\u0017\u0099\u0012\u001ce¦Æp¦l\u000b\u0019ÿËG¯¦Tf\u001b\u0003ÊÚÊZß\tà\u0013\u00853\u00adu8ûxE)E<\u0010QL\u008b;à¨µ¯%ô\"Ü_©ak@\u009a\u008f[\u0088\u0082A%\u0018T\u0007QøÁàÙ`ÇÑ\u000b\r1*\t:\u0082xnl3ñTã4VU«apöL\u0012Z\u0000ÃKÇ\u0092\u0097\u0007^Ú\u000e¡4\u0088\u0011\u0014\u007f\u0017:T}\u0004ü\u0005É¿ É<\u0010\u0084\t(÷K_Ûz´æ,O\u0084oÒö\fËüUW§ì&otÑà²Hc\rÔwÔO(xÊ¦ãG}níÖ\u0095\u0016¯4\u0017\u009f8\u0083(\u001fPO#%ø8^þÖ(\u007fu5þÑ«É¨\u009eº¹µg<\u009eRt\u000eq#7¢ÂÆÊ\u0092²&\u0082`\u0093ATµ\u000f\u008b\u000eÅ\u0016\u0000\u0014N#\u001aùÅ\u0006\u0086ñÕ."
         .length();
      char var15 = 16;
      int var24 = -1;

      label88:
      while (true) {
         String var10000 = var16.substring(++var24, var24 + var15);
         int var10001 = -1;

         while (true) {
            char[] var48;
            label83: {
               char[] var31 = var10000.toCharArray();
               int var10003 = var31.length;
               int var20 = 0;
               var48 = var31;
               int _vf_len_1 = var10003;
               char[] var60;
               int var10004;
               if (var10003 <= 1) {
                  var60 = var31;
                  var10004 = var20;
               } else {
                  var48 = var31;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label83;
                  }

                  var60 = var31;
                  var10004 = var20;
               }

               while (true) {
                  var60[var10004] = (char)(var60[var10004] ^ switch (var20 % 7) {
                     case 0 -> 7;
                     case 1 -> 3;
                     case 2 -> 112;
                     case 3 -> 21;
                     case 4 -> 21;
                     case 5 -> 13;
                     default -> 116;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var60 = var48;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var60 = var48;
                     var10004 = var20;
                  }
               }
            }

            String var67 = new String(var48).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var67;
                  if ((var24 += var15) >= var18) {
                     l = var19;
                     m = new String[13];
                     long var6 = 28313611220714L;
                     long[] var12 = new long[11];
                     int var9 = 0;
                     String var10 = "¶æ\u0013\u0089æ\u0011Wß+º³\u001fLßøWC¸d \u0016¯\u0097qF\u007f\u0003\u008eÀäÿî'´Ì(ñþ\u008c½\u0003\t?\u0000\u0081ÎÈ»Ø\u0010j\u0090:\u0007º\u0085ÃÒë\u00899\u008a¨](DÔû:'¯Ú";
                     int var11 = "¶æ\u0013\u0089æ\u0011Wß+º³\u001fLßøWC¸d \u0016¯\u0097qF\u007f\u0003\u008eÀäÿî'´Ì(ñþ\u008c½\u0003\t?\u0000\u0081ÎÈ»Ø\u0010j\u0090:\u0007º\u0085ÃÒë\u00899\u008a¨](DÔû:'¯Ú"
                        .length();
                     int var8 = 0;

                     label62:
                     while (true) {
                        int var38 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var38, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var26 = var12;
                        var38 = var9++;
                        long var54 = ((long)var13[0] & 255L) << 56
                           | ((long)var13[1] & 255L) << 48
                           | ((long)var13[2] & 255L) << 40
                           | ((long)var13[3] & 255L) << 32
                           | ((long)var13[4] & 255L) << 24
                           | ((long)var13[5] & 255L) << 16
                           | ((long)var13[6] & 255L) << 8
                           | (long)var13[7] & 255L;
                        byte var68 = -1;

                        while (true) {
                           long var73 = var54 ^ var6;
                           switch (var68) {
                              case 0:
                                 var26[var38] = var73;
                                 if (var8 >= var11) {
                                    o = var12;
                                    p = new Integer[11];
                                    short var27 = 5163;
                                    e = 2400;
                                    short var28 = 5848;
                                    a = 48;
                                    long[] var4 = new long[19];
                                    int var1 = 0;
                                    String var2 = "+\u000be:\u008b³´,&XÖ³xRú`kÑY!xLósiK_\u0097\u0093\u008b\u000e\u001a&ý\u0088¢P\u008fnþn&Joª·Jatbò}o\u000b\u0014\u0013T.\u0000&Ãú\u009fÔ\u0019¬ò\u001e<\u009dÝn~ìò½\u0005î\u009b>\u001dßÒ\u0082m±$×AZÉ5¨òí\u001e\u0015ÿëúÝîhDf³úKnÔAÌ\u001b6ZË  Ä\u0095fî\u001dÏ¡\u0089Î\u009d{¼m\u0018\fC'\u001b";
                                    int var3 = "+\u000be:\u008b³´,&XÖ³xRú`kÑY!xLósiK_\u0097\u0093\u008b\u000e\u001a&ý\u0088¢P\u008fnþn&Joª·Jatbò}o\u000b\u0014\u0013T.\u0000&Ãú\u009fÔ\u0019¬ò\u001e<\u009dÝn~ìò½\u0005î\u009b>\u001dßÒ\u0082m±$×AZÉ5¨òí\u001e\u0015ÿëúÝîhDf³úKnÔAÌ\u001b6ZË  Ä\u0095fî\u001dÏ¡\u0089Î\u009d{¼m\u0018\fC'\u001b"
                                       .length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var43 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var43, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var4;
                                       var43 = var1++;
                                       long var56 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var70 = -1;

                                       while (true) {
                                          var73 = var56 ^ var6;
                                          switch (var70) {
                                             case 0:
                                                var29[var43] = var73;
                                                if (var0 >= var3) {
                                                   r = var4;
                                                   x = new Long[19];
                                                   z = dev.purxiy.gfx.shader.ShaderPosLocal.AMBIENCE_VERTEX_SIZE;
                                                   Z = z * 4;
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var29[var43] = var73;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "\u001cg\u001b{\u0080¸²[6\u001b\u009f\u0000ö½3<";
                                                var3 = "\u001cg\u001b{\u0080¸²[6\u001b\u009f\u0000ö½3<".length();
                                                var0 = 0;
                                          }

                                          int var45 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var45, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var4;
                                          var43 = var1++;
                                          var56 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var70 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var26[var38] = var73;
                                 if (var8 < var11) {
                                    continue label62;
                                 }

                                 var10 = "/í\u0015Øö^ÕgKËÛSÝ´sÿ";
                                 var11 = "/í\u0015Øö^ÕgKËÛSÝ´sÿ".length();
                                 var8 = 0;
                           }

                           int var40 = var8;
                           var8 += 8;
                           var13 = var10.substring(var40, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var26 = var12;
                           var38 = var9++;
                           var54 = ((long)var13[0] & 255L) << 56
                              | ((long)var13[1] & 255L) << 48
                              | ((long)var13[2] & 255L) << 40
                              | ((long)var13[3] & 255L) << 32
                              | ((long)var13[4] & 255L) << 24
                              | ((long)var13[5] & 255L) << 16
                              | ((long)var13[6] & 255L) << 8
                              | (long)var13[7] & 255L;
                           var68 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var19[var17++] = var67;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label88;
                  }

                  var16 = "CÜJc\r£>mù¤o\u0097\u0088^°-³E";
                  var18 = "CÜJc\r£>mù¤o\u0097\u0088^°-³E".length();
                  var15 = 4;
                  var24 = -1;
            }

            var10000 = var16.substring(++var24, var24 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -18361) & 65535;
      if (m[var3] == null) {
         char[] var4 = l[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 1;
            case 1 -> 250;
            case 2 -> 126;
            case 3 -> 203;
            case 4 -> 4;
            case 5 -> 3;
            case 6 -> 233;
            case 7 -> 110;
            case 8 -> 21;
            case 9 -> 98;
            case 10 -> 38;
            case 11 -> 19;
            case 12 -> 127;
            case 13 -> 197;
            case 14 -> 86;
            case 15 -> 175;
            case 16 -> 95;
            case 17 -> 70;
            case 18 -> 141;
            case 19 -> 229;
            case 20 -> 193;
            case 21 -> 178;
            case 22 -> 0;
            case 23 -> 65;
            case 24 -> 140;
            case 25 -> 81;
            case 26 -> 120;
            case 27 -> 130;
            case 28 -> 43;
            case 29 -> 55;
            case 30 -> 100;
            case 31 -> 150;
            case 32 -> 8;
            case 33 -> 28;
            case 34 -> 148;
            case 35 -> 30;
            case 36 -> 135;
            case 37 -> 7;
            case 38 -> 27;
            case 39 -> 204;
            case 40 -> 227;
            case 41 -> 170;
            case 42 -> 216;
            case 43 -> 104;
            case 44 -> 52;
            case 45 -> 75;
            case 46 -> 189;
            case 47 -> 99;
            case 48 -> 18;
            case 49 -> 215;
            case 50 -> 179;
            case 51 -> 121;
            case 52 -> 182;
            case 53 -> 44;
            case 54 -> 221;
            case 55 -> 198;
            case 56 -> 146;
            case 57 -> 218;
            case 58 -> 180;
            case 59 -> 116;
            case 60 -> 87;
            case 61 -> 165;
            case 62 -> 220;
            case 63 -> 67;
            case 64 -> 74;
            case 65 -> 13;
            case 66 -> 111;
            case 67 -> 149;
            case 68 -> 15;
            case 69 -> 32;
            case 70 -> 212;
            case 71 -> 253;
            case 72 -> 106;
            case 73 -> 143;
            case 74 -> 240;
            case 75 -> 244;
            case 76 -> 157;
            case 77 -> 169;
            case 78 -> 128;
            case 79 -> 105;
            case 80 -> 92;
            case 81 -> 152;
            case 82 -> 82;
            case 83 -> 167;
            case 84 -> 239;
            case 85 -> 51;
            case 86 -> 211;
            case 87 -> 213;
            case 88 -> 183;
            case 89 -> 84;
            case 90 -> 91;
            case 91 -> 222;
            case 92 -> 47;
            case 93 -> 41;
            case 94 -> 242;
            case 95 -> 9;
            case 96 -> 241;
            case 97 -> 252;
            case 98 -> 162;
            case 99 -> 97;
            case 100 -> 56;
            case 101 -> 66;
            case 102 -> 69;
            case 103 -> 219;
            case 104 -> 207;
            case 105 -> 37;
            case 106 -> 35;
            case 107 -> 103;
            case 108 -> 107;
            case 109 -> 54;
            case 110 -> 88;
            case 111 -> 109;
            case 112 -> 147;
            case 113 -> 254;
            case 114 -> 192;
            case 115 -> 60;
            case 116 -> 40;
            case 117 -> 194;
            case 118 -> 214;
            case 119 -> 96;
            case 120 -> 48;
            case 121 -> 236;
            case 122 -> 71;
            case 123 -> 72;
            case 124 -> 237;
            case 125 -> 201;
            case 126 -> 64;
            case 127 -> 132;
            case 128 -> 230;
            case 129 -> 12;
            case 130 -> 195;
            case 131 -> 139;
            case 132 -> 206;
            case 133 -> 58;
            case 134 -> 14;
            case 135 -> 159;
            case 136 -> 114;
            case 137 -> 145;
            case 138 -> 101;
            case 139 -> 31;
            case 140 -> 184;
            case 141 -> 85;
            case 142 -> 234;
            case 143 -> 57;
            case 144 -> 199;
            case 145 -> 232;
            case 146 -> 17;
            case 147 -> 108;
            case 148 -> 246;
            case 149 -> 113;
            case 150 -> 158;
            case 151 -> 225;
            case 152 -> 78;
            case 153 -> 228;
            case 154 -> 208;
            case 155 -> 49;
            case 156 -> 200;
            case 157 -> 131;
            case 158 -> 205;
            case 159 -> 24;
            case 160 -> 168;
            case 161 -> 122;
            case 162 -> 25;
            case 163 -> 144;
            case 164 -> 186;
            case 165 -> 90;
            case 166 -> 117;
            case 167 -> 188;
            case 168 -> 248;
            case 169 -> 23;
            case 170 -> 160;
            case 171 -> 102;
            case 172 -> 187;
            case 173 -> 125;
            case 174 -> 77;
            case 175 -> 50;
            case 176 -> 129;
            case 177 -> 42;
            case 178 -> 166;
            case 179 -> 11;
            case 180 -> 89;
            case 181 -> 151;
            case 182 -> 177;
            case 183 -> 156;
            case 184 -> 137;
            case 185 -> 210;
            case 186 -> 196;
            case 187 -> 83;
            case 188 -> 124;
            case 189 -> 33;
            case 190 -> 153;
            case 191 -> 223;
            case 192 -> 190;
            case 193 -> 6;
            case 194 -> 119;
            case 195 -> 191;
            case 196 -> 185;
            case 197 -> 209;
            case 198 -> 238;
            case 199 -> 226;
            case 200 -> 245;
            case 201 -> 174;
            case 202 -> 164;
            case 203 -> 255;
            case 204 -> 73;
            case 205 -> 202;
            case 206 -> 249;
            case 207 -> 161;
            case 208 -> 29;
            case 209 -> 5;
            case 210 -> 123;
            case 211 -> 155;
            case 212 -> 142;
            case 213 -> 138;
            case 214 -> 154;
            case 215 -> 231;
            case 216 -> 79;
            case 217 -> 118;
            case 218 -> 136;
            case 219 -> 10;
            case 220 -> 80;
            case 221 -> 34;
            case 222 -> 93;
            case 223 -> 172;
            case 224 -> 20;
            case 225 -> 112;
            case 226 -> 94;
            case 227 -> 176;
            case 228 -> 76;
            case 229 -> 243;
            case 230 -> 181;
            case 231 -> 46;
            case 232 -> 217;
            case 233 -> 224;
            case 234 -> 173;
            case 235 -> 39;
            case 236 -> 61;
            case 237 -> 59;
            case 238 -> 134;
            case 239 -> 53;
            case 240 -> 133;
            case 241 -> 247;
            case 242 -> 235;
            case 243 -> 63;
            case 244 -> 45;
            case 245 -> 171;
            case 246 -> 26;
            case 247 -> 62;
            case 248 -> 251;
            case 249 -> 36;
            case 250 -> 115;
            case 251 -> 2;
            case 252 -> 16;
            case 253 -> 22;
            case 254 -> 68;
            default -> 163;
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

         m[var3] = new String(var4).intern();
      }

      return m[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22612;
      if (p[var3] == null) {
         p[var3] = (int)(o[var3] ^ var1);
      }

      return p[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 32557) & 32767;
      if (x[var3] == null) {
         x[var3] = r[var3] ^ var1;
      }

      return x[var3];
   }
}
