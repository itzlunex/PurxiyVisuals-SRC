package dev.purxiy.features.sky;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.VisualClientLevelAccessor;
import dev.purxiy.gfx.GfxPurxiyHUD;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.class_1011;
import net.minecraft.class_12076;
import net.minecraft.class_12137;
import net.minecraft.class_1294;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2874.class_12326;
import org.joml.Matrix4d;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector4d;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

public final class SkyPipeline {
   private static final int E;
   private static final int xO;
   private static final int xq;
   private static final float xy = 1.6F;
   private static final float xg = (float) (Math.PI * 2);
   private static final float xd = 7.0F;
   private static final Vector3f J;
   private static final Vector3f S;
   private static final Vector3f D;
   private static final float x9;
   private static final float Z;
   private static final double xv = 0.03;
   private static final Vector3f x1;
   private static final Vector3f o;
   private static final Vector3f xj;
   private static final float e = 0.036F;
   private static final float xK = 0.08279999F;
   private static final float a = 0.53999996F;
   private static final double x3 = 210.0;
   private static final double x = 120.0;
   private static final double n = 260.0;
   private static final double l = 40.0;
   private static final double xx = 30.0;
   private static final int Q = 0;
   private static final int k = 1;
   private static final int xN;
   private static final int N;
   private static final int g;
   private static final int f;
   private static final int z;
   private static final int xt;
   private static final int xr;
   private static final int p;
   private static final int x8;
   private static final int m;
   private static final int y;
   private static final int w;
   private static final int W;
   private static final int i;
   private static final int xw;
   private static final int xH;
   private static final int xc;
   private static final int xA;
   private static final int d = 0;
   private static final int h = 1;
   private static final int O;
   private static final int x7;
   private static final int T;
   private static final int xh;
   private static final int xp;
   private static final int xV;
   private static final int xk;
   private static final int xC;
   private static final int xT;
   private static final int V;
   private static final int xM;
   private static final int xB;
   private static final int xU;
   private static final int u;
   private static final float[] xf;
   private static final float[] P;
   private static final float[] U;
   private static final float[] xl;
   private static final SkyMode[] r;
   private static final float[] c;
   private static final SkyISO88591[] q;
   private static SkyHelper_N x_;
   private static SkyHelper_N X;
   private static int xE;
   private static boolean xn;
   private static float xz;
   private static float C;
   private static float t;
   private static int b;
   private static float xQ;
   private static final Matrix4f K;
   private static final Matrix4f x2;
   private static long M;
   private static long xI;
   private static double xG;
   private static double s;
   private static float xX;
   private static float xZ;
   private static final Vector3f R;
   private static final Vector3f H;
   private static final Vector3f x6;
   private static float L;
   private static float xo;
   private static float x4;
   private static float x5;
   private static float xe;
   private static float v;
   private static boolean xF;
   private static boolean j;
   private static GpuTexture xi;
   private static GpuTextureView G;
   private static GpuTexture xu;
   private static GpuTextureView xR;
   private static GpuBuffer xW;
   private static ByteBuffer xb;
   private static String F;
   private static final float[] Y;
   private static final float[] xS;
   private static boolean x0;
   private static GpuQuery A;
   private static double xJ;
   private static int xD;
   private static int B;
   static SkyModule I;
   private static ModuleContext xm;
   private static int xa;
   private static int xP;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] eb;
   private static final Long[] fb;

   private SkyPipeline() {
   }

   public static void extract(class_638 var0, class_12076 var1) {
      long var2 = 133986315261858L;
      long var10001 = var2 ^ 80464914810538L;
      int var4 = (int)((var2 ^ 80464914810538L) >>> 48);
      int var5 = (int)((var2 ^ 80464914810538L) << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      long var7 = var2 ^ 44381899297769L;
      long var9 = var2 ^ 4613124203721L;
      long var11 = var2 ^ 1018183969995L;
      long var13 = var2 ^ 19719587593573L;
      int var30 = 515498310 + 1555;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         long var15 = System.nanoTime();
         boolean var17 = xI != 0L && var15 - xI < 500000000L;
         float var18 = var17 ? (float)(var15 - xI) / 1.0E9F : 0.0F;
         xI = var15;
         j = false;
         xn = var1.field_64464 == class_12326.field_64386;
         SkyModule var19 = I;
         float var20 = var19.enabled() ? 1.0F : 0.0F;
         xe = var17 && xn ? W(xe, var20, Math.min(var18, 0.1F) / 1.6F, var11) : var20;
         v = xe * xe * (3.0F - 2.0F * xe);
         if (!(v <= 0.0F) && xn) {
            xz = var1.field_63091;
            C = var1.field_64465;
            t = var1.field_64466;
            b = var1.field_63096.method_75261();
            xQ = ((VisualClientLevelAccessor)(Object)var0).purxiy$skyFlashTime() > 0 ? 1.0F : xQ * (float)Math.exp((double)(-var18) * 7.0);
            var18 = Math.min(var18, 0.1F);
            float var21 = class_310.method_1551().method_1493() ? 0.0F : var19.v.floatValue();
            xG += (double)(var18 * var21);
            s = s + (double)(var18 * var21 * (0.2F + 0.8F * xl[6]));
            xX = (xX + var18 * var21 * var19.M.floatValue() * (float) (Math.PI * 2) / 7.0F) % (float) (Math.PI * 2);
            xZ = (xZ + var18 * var21 * 0.0025F) % (float) (Math.PI * 2);
            float var22 = (float)Math.cos((double)xz);
            U[0] = var19.r.floatValue();
            U[1] = var19.I.floatValue();
            U[2] = var19.T.enabled() ? 1.0F : 0.0F;
            U[3] = var19.h.floatValue();
            U[4] = var19.e.is("Off") ? 0.0F : 1.0F;
            U[12] = var19.e.is("Giant") ? 0.0F : 1.0F;
            U[5] = var19.u.enabled() ? 1.0F : 0.0F;
            U[6] = var19.y.floatValue();
            U[7] = var19.o.enabled() ? 1.0F : 0.0F;
            U[8] = Q(-0.12F, 0.32F, var22) * var19.l.floatValue();
            U[9] = (float)Math.exp((double)(-(var22 / 0.24F) * (var22 / 0.24F)));
            U[10] = var19.Q.enabled() ? 1.0F : 0.0F;
            U[11] = var19.n.enabled() ? 1.0F : 0.0F;
            U[13] = var19.j.floatValue();
            U[14] = var19.N.floatValue();
            float var23 = xF ? 1.0F - (float)Math.exp((double)(-var18) * 3.5) : 1.0F;

            for (int var24 = 0; var24 < c.length; var24++) {
               float var25 = var19.S.index() == var24 + 1 ? 1.0F : 0.0F;
               c[var24] = c[var24] + (var25 - c[var24]) * var23;
               if (Math.abs(c[var24] - var25) < 1.0E-4F) {
                  c[var24] = var25;
               }
            }

            for (int var27 = 0; var27 < 15; var27++) {
               xl[var27] = xl[var27] + (U[var27] - xl[var27]) * var23;
            }

            for (int var28 = 0; var28 < q.length; var28++) {
               q[var28].follow(var19, r[var28], var23);
            }

            C(var9, c(var7, var19), var19.N.floatValue());

            for (int var29 = 0; var29 < P.length; var29++) {
               P[var29] = P[var29] + (xf[var29] - P[var29]) * var23;
            }

            h(var13);
            F((short)var4, var5, (char)var6);
            x5 = Q(0.35F, 0.85F, (float)(Math.sin(xG * 0.029) * Math.sin(xG * 0.0173 + 1.3))) * (0.4F + 0.6F * xl[6]);
            xF = true;
         } else {
            xF = false;
         }
      }
   }

   private static SkyHelper_N c(long var0, SkyModule var2) {
      boolean var3 = false;
      SkyHelper_N var4 = dev.purxiy.features.sky.SkyHelper_N.byName(var2.D.get());
      if (true) {
         SkyHelper_N var10000 = var4;
         if (var0 > 0L) {
            if (var4 == X && q[0].generation() == xE) {
               return x_;
            }

            var10000 = var4;
         }

         X = var10000;
         xE = q[0].generation();
      }

      x_ = var4.in(q[0]);
      return x_;
   }
   private static void C(long var0, SkyHelper_N var2, float var3) {
      float[] var10000 = null;
      int var45 = 0;
      long var4 = (var0 ^ 77609712065735L) >>> 32;
      int var6 = (int)((var0 ^ 77609712065735L) << 32 >>> 32);
      long var7 = var0 ^ 65284671251153L;
      long var10001 = var0 ^ 112291926667455L;
      int var9 = (int)((var0 ^ 112291926667455L) >>> 32);
      int var10 = (int)((var0 ^ 112291926667455L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      short var10002 = 5692;
      long var10003 = 109997105353417379L ^ var0;
      float var13 = xl[8];
      P(var7, 0, var2.S, var2.x, var13);
      P(var7, 1, var2.B, var2.w, var13);
      P(var7, 2, var2.A, var2.e, var13);
      P(var7, 3, var2.H, var2.b, var13);
      byte var12 = 0;
      short var43 = 2458;
      long var71 = 6869779207431814453L ^ var0;
      float var14 = xl[9] * 0.2F;
      int var15 = 0;

      int var29;
      label181: {
         while (true) {
            if (var15 < 3) {
               var10000 = xf;
               short var44 = 2646;
               long var72 = 466344694304407276L ^ var0;
               var45 = 6 + var15;
               if (var12 != 0) {
                  break;
               }

               float var73 = xf[var45];
               short var10004 = 2458;
               long var10005 = 6869779207431814453L ^ var0;
               float var87 = xf[9 + var15];
               short var91 = 2646;
               long var10006 = 466344694304407276L ^ var0;
               xf[var45] = var73 + (var87 - xf[6 + var15]) * var14;
               var15++;
               if (var12 == 0) {
                  continue;
               }
            }

            V(4, var4, var2.O, var6);
            short var26 = 2646;
            V(5, var4, var2.k, var6);
            var10001 = 466344694304407276L ^ var0;
            V(6, var4, var2.W, var6);
            var26 = 4718;
            var10001 = 2702188933170554579L ^ var0;
            V(7, var4, var2.j, var6);
            var26 = 5692;
            var10001 = 109997105353417379L ^ var0;
            V(8, var4, var2.Z, var6);
            var29 = 2458;
            if (var0 <= 0L) {
               break label181;
            }

            var10001 = 6869779207431814453L ^ var0;
            V(9, var4, var2.p, var6);
            var26 = 22516;
            var10001 = 5483549938787820367L ^ var0;
            V(10, var4, var2.P, var6);
            var26 = 4201;
            var10001 = 7222580576550839502L ^ var0;
            V(11, var4, var2.z, var6);
            var26 = 27730;
            var10001 = 3489177326036523224L ^ var0;
            V(12, var4, var2.m, var6);
            var26 = 2564;
            var10001 = 7116491488749092493L ^ var0;
            V(13, var4, var2.C, var6);
            var26 = 28765;
            var10001 = 1983427781526881472L ^ var0;
            V(14, var4, var2.I, var6);
            var26 = 19947;
            var10001 = 969461442658122096L ^ var0;
            V(15, var4, var2.R, var6);
            var26 = 25173;
            var10001 = 8075256052730238694L ^ var0;
            V(16, var4, var2.L, var6);
            var26 = 7209;
            var10001 = 2305232431952914593L ^ var0;
            V(17, var4, var2.d, var6);
            short var58 = 1140;
            long var74 = 3742741659518103768L ^ var0;
            xf[54] = var2.U;
            short var59 = 31038;
            long var75 = 595879497638579642L ^ var0;
            xf[55] = var2.E;
            var10000 = xf;
            short var60 = 6881;
            long var76 = 7344417314934681174L ^ var0;
            var45 = 56;
            break;
         }

         var10000[var45] = var2.s;
         var29 = var9;
      }

      float var24 = O(var29, var10, var11);
      int var16 = 0;

      while (true) {
         if (var16 < 3) {
            var29 = var12;
            if (var0 < 0L) {
               break;
            }

            if (var12 != 0) {
               var29 = var16;
               break;
            }

            short var61 = 2646;
            long var77 = 466344694304407276L ^ var0;
            xf[6 + var16] = xf[6 + var16] * var24;
            var16++;
            if (var12 == 0) {
               continue;
            }
         }

         if (var0 > 0L) {
            var16 = 0;
         }

         var29 = var16;
         break;
      }

      label188: {
         label158:
         while (true) {
            if (var0 < 1L) {
               var16 = var29;
               var29 = var16;
               break;
            }

            if (var29 >= c.length && var0 > 0L) {
               var16 = 0;
               var29 = var16;
               break;
            }

            while (var0 > 0L) {
               if (var12 != 0) {
                  short var67 = 21695;
                  long var83 = 646422118097887281L ^ var0;
                  if (var16 >= 51 && var0 > 1L) {
                     return;
                  }

                  xf[var16] = xf[var16] * var3;
                  break label188;
               }

               label194: {
                  label140: {
                     int var18;
                     int var19;
                     int var20;
                     label195: {
                        float var92;
                        var29 = (var92 = c[var16] - 0.0F) == 0.0F ? 0 : (var92 < 0.0F ? -1 : 1);
                        if (var0 >= 0L) {
                           if (var29 > 0) {
                              SkyMode var25 = r[var16 + 1];
                              var18 = q[var16 + 1].carry(var25.Z);
                              var19 = q[var16 + 1].carry(var25.C);
                              var20 = 0;
                              break label195;
                           }

                           var29 = var12;
                        }

                        if (var0 <= 0L) {
                           if (var29 == 0) {
                              var29 = var16;
                              continue label158;
                           }
                           break label194;
                        }

                        if (var29 == 0) {
                           break label140;
                        }

                        SkyMode var17 = r[var16 + 1];
                        var18 = q[var16 + 1].carry(var17.Z);
                        var19 = q[var16 + 1].carry(var17.C);
                        var20 = 0;
                     }

                     while (var20 < 3) {
                        int var40 = 25173;
                        var10001 = 8075256052730238694L ^ var0;
                        var10002 = 5692;
                        var10003 = 109997105353417379L ^ var0;
                        int var21 = 16 - var20 * 8;
                        int var63 = var18 >> var21;
                        var10002 = 31859;
                        var10003 = 2276639534243973351L ^ var0;
                        float var22 = (float)(var63 & 0xFF) / 255.0F;
                        if (var0 <= 1L) {
                           break label188;
                        }

                        var40 = var19 >> var21;
                        short var64 = 31859;
                        long var80 = 2276639534243973351L ^ var0;
                        float var23 = (float)(var40 & 0xFF) / 255.0F;
                        short var65 = 2646;
                        long var81 = 466344694304407276L ^ var0;
                        int var66 = 6 + var20;
                        float var82 = xf[6 + var20];
                        float var90 = (var22 + (var23 - var22) * var13) * c[var16];
                        if (var12 != 0) {
                           xf[var66] = var82 * var90;
                           break label188;
                        }

                        xf[var66] = var82 + var90;
                        var20++;
                        if (var12 != 0) {
                           break;
                        }
                     }
                  }

                  var16++;
                  if (var0 <= 0L) {
                     break label188;
                  }

                  if (var12 == 0) {
                     var29 = var16;
                     continue label158;
                  }
               }

               if (var0 > 0L) {
                  var16 = 0;
                  var29 = var16;
                  break label158;
               }
            }

            short var68 = 21695;
            long var84 = 646422118097887281L ^ var0;
            if (var12 >= 51 && var0 > 1L) {
               return;
            }

            xf[var16] = xf[var16] * var3;
            break label188;
         }

         short var69 = 21695;
         long var85 = 646422118097887281L ^ var0;
         if (var29 >= 51 && var0 > 1L) {
            return;
         }

         xf[var16] = xf[var16] * var3;
      }

      while (true) {
         var16++;
         if (var12 != 0) {
            if (var0 > 1L) {
               return;
            }

            xf[var16] = xf[var16] * var3;
         } else {
            short var70 = 21695;
            long var86 = 646422118097887281L ^ var0;
            if (var16 >= 51 && var0 > 1L) {
               return;
            }

            xf[var16] = xf[var16] * var3;
         }
      }
   }

   private static void h(long var0) {
      Vector3f var16 = null;
      float var17 = 0.0F;
      long var2 = var0 ^ 132061688629632L;
      double var5 = Math.floor(xG / 210.0);
      boolean var4 = false;
      double var7 = xG - var5 * 210.0;
      if (!var4) {
         short var10001 = 18498;
         long var10002 = 3914089389987652942L ^ var0;
         float var10000 = xl[11];
         if (var0 >= 0L) {
            if (!(var10000 <= 0.001F) && !(var7 > 120.0)) {
               Random var9;
               Vector3f var10;
               label24: {
                  var9 = new Random((long)var5 * b(30729, 5082162237934812927L ^ var0) + b(7667, 1346346602180532999L ^ var0));
                  var10 = m(var9.nextFloat() * 360.0F, 25.0F + var9.nextFloat() * 30.0F);
                  var16 = new Vector3f(var10);
                  if (var0 >= 1L) {
                     var17 = 0.0F;
                     if (var4) {
                        break label24;
                     }

                     var16 = var16.cross(0.0F, 1.0F, 0.0F).normalize();
                  }

                  var17 = var9.nextBoolean() ? 1.0F : -1.0F;
               }

               Vector3f var11 = var16.mul(var17);
               Vector3f var12 = Z(var10, var2, new Vector3f(var11).mul(0.9F).add(0.0F, -0.3F, 0.0F));
               float var13 = (float)Math.toRadians(18.0 + (double)var9.nextFloat() * 14.0) * (float)(var7 / 120.0);
               R.set(var10).mul((float)Math.cos((double)var13)).add(new Vector3f(var12).mul((float)Math.sin((double)var13)));
               Vector3f var14 = new Vector3f(var10).mul(-((float)Math.sin((double)var13))).add(new Vector3f(var12).mul((float)Math.cos((double)var13)));
               Vector3f var15 = Z(R, var2, new Vector3f((float)Math.sin((double)xz), -((float)Math.cos((double)xz)), 0.0F));
               H.set(Z(R, var2, var15.mul(0.7F).sub(var14.mul(0.3F))));
               xo = (float)Math.toRadians(14.0 + (double)var9.nextFloat() * 12.0);
               var10001 = 4201;
               var10002 = 7222602930771246434L ^ var0;
               L = xl[11] * Q(0.0F, 12.0F, (float)var7) * (1.0F - Q(105.0F, 120.0F, (float)var7));
               return;
            }

            var10000 = 0.0F;
         }

         L = var10000;
      }
   }

   private static void F(short var0, int var1, char var2) {
      long var3 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48;
      double var6 = Math.floor(xG / 260.0);
      int var5 = 0;
      float var8 = (float)(xG - var6 * 260.0 - 40.0);
      if ((var5 == 0)) {
         float var10000;
         label23: {
            label27: {
               var10000 = var8;
               if (var1 > 0) {
                  if (var8 < 0.0F) {
                     break label27;
                  }

                  var10000 = var8;
               }

               if ((var5) != 0) {
                  break label23;
               }

               if (!((double)var10000 > 30.0)) {
                  Random var9 = new Random((long)var6 * b(22702, 9005436600845624724L ^ var3) + b(2879, 1765495935084180999L ^ var3));
                  x6.set(m(var9.nextFloat() * 360.0F, 35.0F + var9.nextFloat() * 35.0F));
                  x4 = Q(0.0F, 5.0F, var8) * (1.0F - Q(24.0F, 30.0F, var8));
                  return;
               }
            }

            var10000 = 0.0F;
         }

         x4 = var10000;
      }
   }

   public static void captureProjection(Matrix4f var0) {
      K.set(var0);
   }

   public static void captureSteadyProjection(Matrix4f var0, Matrix4f var1) {
      x2.set(var0).mul(var1);
      M = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
   }

   private static Matrix4d q(long var0) {
      int var10000;
      label33: {
         long var2 = var0 ^ 76217532559508L;
         boolean var4 = false;
         label32:
         if (I.O.enabled()) {
            long var6;
            var10000 = (var6 = M - dev.purxiy.gfx.GfxPurxiyHUD.get().frame()) == 0L ? 0 : (var6 < 0L ? -1 : 1);
            boolean var10001 = false;
            if (var0 > 1L) {
               if (true) {
                  if ((var10000) != 0) {
                     break label32;
                  }

                  var10000 = ((d(var2)) ? 1 : 0);
               }

               var10001 = false;
            }

            if (var10001) {
               break label33;
            }

            if ((var10000 == 0)) {
               var10000 = 1;
               break label33;
            }
         }

         var10000 = 0;
      }

      int var5 = var10000;
      return new Matrix4d((var5 != 0) ? x2 : K).mul(new Matrix4d(RenderSystem.getModelViewMatrix()));
   }

   private static boolean d(long var0) {
      class_746 var3 = class_310.method_1551().field_1724;
      boolean var2 = false;
      class_746 var10000 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var10000 = var3;
      }

      float var5;
      int var4 = (var5 = var10000.field_44911 - 0.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      if (var2) {
         return var4 != 0;
      } else if (var4 > 0) {
         return true;
      } else {
         float var6;
         int var7 = (var6 = var3.field_44912 - 0.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         if (var2) {
            return var7 != 0;
         } else if (var7 > 0) {
            return true;
         } else {
            boolean var8 = var3.method_6059(class_1294.field_5916);
            if (var2) {
               return var8;
            } else {
               return (var8 );
            }
         }
      }
   }

   private static Matrix4f O(Matrix4d var0) {
      Matrix4d var1 = var0.invert(new Matrix4d());
      Vector3d var2 = i(var1, 0.0, 0.0);
      Vector3d var3 = i(var1, 1.0, 0.0).sub(var2);
      Vector3d var4 = i(var1, 0.0, 1.0).sub(var2);
      double var5 = 1.0 / var2.length();
      var2.mul(var5);
      var3.mul(var5);
      var4.mul(var5);
      return new Matrix4f(
         (float)var3.x,
         (float)var3.y,
         (float)var3.z,
         0.0F,
         (float)var4.x,
         (float)var4.y,
         (float)var4.z,
         0.0F,
         (float)var2.x,
         (float)var2.y,
         (float)var2.z,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         1.0F
      );
   }

   private static Vector3d i(Matrix4d var0, double var1, double var3) {
      Vector4d var5 = var0.transform(new Vector4d(var1, var3, -1.0, 1.0));
      Vector4d var6 = var0.transform(new Vector4d(var1, var3, 1.0, 1.0));
      return new Vector3d(var6.x / var6.w - var5.x / var5.w, var6.y / var6.w - var5.y / var5.w, var6.z / var6.w - var5.z / var5.w);
   }
   private static void P(Matrix4d var0, Vector3f var1, Vector3f var2, Vector3f var3, float var4, long var5, boolean var7, int var8, int var9, float[] var10) {
      var10[0] = var10[1] = var10[2] = var10[3] = 0.0F;
      boolean var11 = false;
      if (var7) {
         double var12 = Double.MAX_VALUE;
         double var14 = Double.MAX_VALUE;
         double var16 = -Double.MAX_VALUE;
         double var18 = -Double.MAX_VALUE;
         double var20 = Math.cos((double)var4);
         double var22 = Math.sin((double)var4);
         Vector4d var24 = new Vector4d();
         int var25 = 0;

         double var33;
         label60:
         while (true) {
            short var10001 = 31191;
            long var10002 = 8618209582054078492L ^ var5;
            double var37;
            if (var25 < 24) {
               var33 = (double)var25 * Math.PI * 2.0;
               var37 = 24.0;
            } else {
               var33 = (var16 - var12) * 0.04;
               var37 = 4.0;
               if (var5 >= 0L) {
                  var33 += 4.0 / (double)var8;
                  break;
               }
            }

            do {
               var33 /= var37;
               if (var11) {
                  break label60;
               }

               double var26 = var33;
               double var28 = Math.cos(var26) * var22;
               double var30 = Math.sin(var26) * var22;
               long var40;
               int var34 = (var40 = var5 - 1L) == 0L ? 0 : (var40 < 0L ? -1 : 1);
               var24.set(
                  (double)var1.x * var20 + (double)var2.x * var28 + (double)var3.x * var30,
                  (double)var1.y * var20 + (double)var2.y * var28 + (double)var3.y * var30,
                  (double)var1.z * var20 + (double)var2.z * var28 + (double)var3.z * var30,
                  0.0
               );
               if (var34 >= 0) {
                  var0.transform(var24);
                  var33 = var24.w;
                  if (!var11) {
                     double var38 = 1.0E-6;
                     if (var5 > 0L) {
                        if (var24.w <= 1.0E-6) {
                           var10[0] = -1.0F;
                           var10[1] = -1.0F;
                           var10[2] = 1.0F;
                           var10[3] = 1.0F;
                           return;
                        }

                        var12 = Math.min(var12, var24.x / var24.w);
                        var16 = Math.max(var16, var24.x / var24.w);
                        var14 = Math.min(var14, var24.y / var24.w);
                        var33 = var18;
                        var38 = var24.y / var24.w;
                     }

                     var33 = Math.max(var33, var38);
                  }

                  var18 = var33;
               }

               var25++;
               if (!var11) {
                  continue label60;
               }

               var33 = (var16 - var12) * 0.04;
               var37 = 4.0;
            } while (var5 < 0L);

            var33 += 4.0 / (double)var8;
            break;
         }

         double var32 = var33;
         double var27 = (var18 - var14) * 0.04 + 4.0 / (double)var9;
         var33 = -1.0;
         double var39 = var12;
         if (var5 > 1L) {
            var12 = Math.max(-1.0, var12 - var32);
            var33 = -1.0;
            if (!var11) {
               var14 = Math.max(-1.0, var14 - var27);
               var16 = Math.min(1.0, var16 + var32);
               var18 = Math.min(1.0, var18 + var27);
               if (!(var12 < var16)) {
                  return;
               }

               var33 = var14;
            }

            var39 = var18;
         }

         if (var33 < var39) {
            var10[0] = (float)var12;
            var10[1] = (float)var14;
            var10[2] = (float)var16;
            var10[3] = (float)var18;
         }
      }
   }

   public static boolean replaceVanilla() {
      long var0 = 90616585451086L;
      long var2 = var0 ^ 140484423911819L;
      long var4 = var0 ^ 13057221030851L;
      if (dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         return false;
      } else {
         if (xn && xF && v >= 1.0F && j(var2)) {
            j = L(1.0F, var4);
         }

         return j;
      }
   }

   public static void drawOverVanilla() {
      long var0 = 107381103712330L;
      long var2 = var0 ^ 83592307222415L;
      long var4 = var0 ^ 61726513782215L;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         if (xn && xF && !j && v > 0.0F && v < 1.0F && j(var2)) {
            L(v, var4);
         }
      }
   }

   public static boolean replaced() {
      return j;
   }

   public static float shown() {
      return xn && xF ? v : 0.0F;
   }

   public static boolean hideVanillaClouds() {
      long var0 = 119811855734734L;
      long var10001 = var0 ^ 131085931861018L;
      int var2 = (int)((var0 ^ 131085931861018L) >>> 32);
      int var3 = (int)((var0 ^ 131085931861018L) << 32 >>> 48);
      int var4 = (int)(var10001 << 48 >>> 48);
      int var5 = -551935770 + -14769;
      return dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture") ? false : xn && xF && j && v >= 0.998F && O(var2, var3, var4) <= 0.002F;
   }
   private static float O(int var0, int var1, int var2) {
      float var6 = 1.0F;
      float[] var7 = c;
      int var8 = var7.length;
      boolean var5 = false;
      int var9 = 0;

      float var10000;
      float var10001;
      label29:
      while (true) {
         if (var9 < var8) {
            var10000 = var7[var9];
         } else {
            var10000 = var6;
            if (var0 > 0) {
               var10001 = 0.0F;
               break;
            }
         }

         do {
            if (var1 <= 0) {
               return var10000;
            }

            float var10 = var10000;
            if (var5) {
               return Math.clamp(var6, var10, 1.0F);
            }

            var6 -= var10;
            var9++;
            if (!var5) {
               continue label29;
            }

            var10000 = var6;
         } while (var0 <= 0);

         var10001 = 0.0F;
         break;
      }

      return Math.clamp(var10000, var10001, 1.0F);
   }

   public static int fogColor(class_638 var0, int var1) {
      long var2 = 33608745697194L;
      long var4 = var2 ^ 29442404921543L;
      return xF && !(v <= 0.0F) && var0.method_8597().comp_5220() == class_12326.field_64386 ? t(var1, P[6], P[7], var4, P[8], v) : var1;
   }

   public static int cloudColor(int var0) {
      long var1 = 15998065205650L;
      long var10001 = var1 ^ 115750437877412L;
      int var3 = (int)((var1 ^ 115750437877412L) >>> 32);
      int var4 = (int)((var1 ^ 115750437877412L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      float var6 = xl[7] * v;
      if (xF && xn && !(var6 <= 0.0F)) {
         int var7 = var0 & 0xFF000000;

         for (int var8 = 0; var8 < 3; var8++) {
            int var9 = 16 - var8 * 8;
            float var10 = (float)(var0 >> var9 & 0xFF) / 255.0F * P[51 + var8] * 0.8F + P[6 + var8] * 0.35F;
            var7 |= X(var3, (char)var4, var0 >> var9, var10, (char)var5, var6) << var9;
         }

         return var7;
      } else {
         return var0;
      }
   }

   private static boolean j(long var0) {
      GpuDevice var3 = RenderSystem.getDevice();
      int var4 = I.g.index();
      boolean var2 = false;
      CompiledRenderPipeline var10000 = var3.precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.sky(var4));
      boolean var10001 = var2;
      if (var0 >= 1L) {
         if (!var2) {
            if (!var10000.isValid()) {
               return false;
            }

            var10000 = var3.precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.skySpace(var4));
         }

         var10001 = var2;
      }

      if (!var10001) {
         if (!var10000.isValid()) {
            return false;
         }

         var10000 = var3.precompilePipeline(dev.purxiy.gfx.shader.ShaderPipeline.skyBodies(var4));
      }

      boolean var5 = var10000.isValid();
      return var2 ? var5 : var5;
   }

   private static boolean L(float var0, long var1) {
      long var3 = var1 ^ 48274980045708L;
      long var5 = var1 ^ 101904439512217L;
      long var7 = var1 ^ 57967787387070L;
      long var9 = (var1 ^ 65923214826961L) >>> 8;
      int var11 = (int)((var1 ^ 65923214826961L) << 56 >>> 56);
      long var12 = var1 ^ 1588637331717L;
      long var14 = var1 ^ 96326967555949L;
      long var10001 = var1 ^ 72865245890137L;
      int var16 = (int)((var1 ^ 72865245890137L) >>> 32);
      int var17 = (int)((var1 ^ 72865245890137L) << 32 >>> 48);
      int var18 = (int)(var10001 << 48 >>> 48);
      long var19 = var1 ^ 127181334340590L;
      long var21 = var1 ^ 41660108263915L;
      long var23 = var1 ^ 67247359342823L;
      boolean var29 = false;

      try {
         class_276 var30 = class_310.method_1551().method_1522();
         GpuTextureView var65 = var30.method_71639();
         if (var65 == null) {
            return false;
         } else {
            if (G == null) {
               T(var14);
            }

            E((var30.field_1482 + 1) / 2, (var30.field_1481 + 1) / 2, var5);
            float var32 = O(var16, var17, var18);
            boolean var33 = var32 > 0.002F && xl[0] + xl[3] > 0.002F;
            int var34 = I.g.index();
            Matrix4d var35 = q(var12);
            boolean var10005 = var32 * xl[4] > 0.002F;
            float[] var25 = Y;
            int var26 = var30.field_1481;
            int var27 = var30.field_1482;
            boolean var28 = var10005;
            P(var35, J, S, D, Z, var3, var28, var27, var26, var25);
            short var10007 = 22516;
            long var10008 = 5483519546548508073L ^ var1;
            var10005 = var32 * xl[10] > 0.002F;
            var25 = xS;
            var26 = var30.field_1481;
            var27 = var30.field_1482;
            var28 = var10005;
            P(var35, x1, o, xj, 0.53999996F, var3, var28, var27, var26, var25);
            boolean var36 = Y[2] > Y[0] || xS[2] > xS[0];
            CommandEncoder var37 = RenderSystem.getDevice().createCommandEncoder();
            Matrix4f var38 = O(var35);
            if (true) {
               if (B > 0) {
                  B--;
                  Logger var68 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
                  int var74 = 1315418520 - 5987;
                  int var82 = 1315418520 - 12408;
                  int var92 = (int)var1;
                  short var83 = 5692;
                  long var93 = 110036566416954437L ^ var1;
                  Object[] var84 = new Object[]{var38.m20(), var38.m21(), var38.m22(), var38.m00(), var38.m01(), var38.m02(), null, null};
                  short var10004 = 2646;
                  long var103 = 466384670764402698L ^ var1;
                  var84[6] = (Y[0] + Y[2]) * 0.5F * (float)var30.field_1482 * 0.5F;
                  var10004 = 16468;
                  long var104 = 5952158589536420377L ^ var1;
                  var84[7] = (Y[1] + Y[3]) * 0.5F * (float)var30.field_1481 * 0.5F;
                  var68.info("Purxiy sky camera: centre {} {} {}, right {} {} {}, planet {} {}", var84);
               }

               Z(var19, var37, var38, var0, var30.field_1482, var30.field_1481, var33);
            }

            class_12137 var39 = RenderSystem.getSamplerCache().method_75297(FilterMode.LINEAR);
            GpuQuery var40 = x0 ? u(var9, (byte)var11, var37) : null;

            try {
               if (var33) {
                  RenderPass var41 = var37.createRenderPass(() -> {
                     int var10000x = -486007560 + -27230;
                     int var10001x = -486007560 + -16412;
                     int var10002x = (int)var7;
                     return "Purxiy sky (soft layers)";
                  }, xR, OptionalInt.empty());

                  try {
                     var41.setPipeline(dev.purxiy.gfx.shader.ShaderPipeline.skySpace(var34));
                     int var75 = 1315418520 - 5988;
                     int var85 = 1315418520 - 8925;
                     int var94 = (int)var1;
                     var41.setUniform("PurxiySky", xW);
                     var41.bindTexture(a(1315418520 - 5990, 1315418520 - 4407, (int)var1), G, var39);
                     int var69 = 1315418520 - 6005;
                     var41.draw(0, 3);
                     int var76 = 1315418520 + 10491;
                     var85 = (int)var1;
                     metric("drawn");
                  } catch (Throwable var57) {
                     if (var41 != null) {
                        try {
                           var41.close();
                        } catch (Throwable var55) {
                           var57.addSuppressed(var55);
                        }
                     }

                     throw var57;
                  }

                  if (var41 != null) {
                     var41.close();
                  }
               }

               RenderPass var66 = var37.createRenderPass(() -> {
                  int var10000x = -241955220 + -17068;
                  int var10001x = -241955220 + -22410;
                  int var10002x = (int)var21;
                  return "Purxiy sky";
               }, var65, OptionalInt.empty());

               label214: {
                  try {
                     var66.setPipeline(dev.purxiy.gfx.shader.ShaderPipeline.sky(var34));
                     RenderSystem.bindDefaultUniforms(var66);
                     int var87 = 1315418520 - 5985;
                     int var95 = -1315418520 - -372;
                     int var100 = (int)var1;
                     var66.setUniform("PurxiySky", xW);
                     var66.bindTexture(a(1315418520 - 6002, 1315418520 + 13677, (int)var1), G, var39);
                     if (false) {
                        break label214;
                     }

                     var66.bindTexture(a(1315418520 - 5996, 1315418520 + 12628, (int)var1), xR, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
                     int var70 = 1315418520 - 6005;
                     var66.draw(0, 3);
                     int var77 = 1315418520 + 10491;
                     var87 = (int)var1;
                     metric("drawn");
                  } catch (Throwable var58) {
                     if (var66 != null) {
                        try {
                           var66.close();
                        } catch (Throwable var54) {
                           var58.addSuppressed(var54);
                        }
                     }

                     throw var58;
                  }

                  if (var66 != null) {
                     var66.close();
                  }
               }

               if (var36) {
                  var66 = var37.createRenderPass(() -> {
                     int var10000x = 1888587630 - (char)-4960;
                     int var10001x = -1888587630 - -((char)-18961);
                     int var10002x = (int)var23;
                     return "Purxiy sky (planet, singularity)";
                  }, var65, OptionalInt.empty());

                  try {
                     var66.setPipeline(dev.purxiy.gfx.shader.ShaderPipeline.skyBodies(var34));
                     int var78 = 1315418520 - 5985;
                     int var89 = -1315418520 - -372;
                     int var96 = (int)var1;
                     var66.setUniform("PurxiySky", xW);
                     int var79 = 1315418520 - 6002;
                     var89 = 1315418520 + 13677;
                     var96 = (int)var1;
                     var66.bindTexture("NoiseSampler", G, var39);
                     int var71 = 1315418520 - 6005;
                     short var98 = 27730;
                     long var101 = 3489207993226915390L ^ var1;
                     var66.draw(0, 12);
                     int var80 = 1315418520 + 10491;
                     var89 = (int)var1;
                     metric("drawn");
                  } catch (Throwable var56) {
                     if (var66 != null) {
                        try {
                           var66.close();
                        } catch (Throwable var53) {
                           var56.addSuppressed(var53);
                        }
                     }

                     throw var56;
                  }

                  if (var66 != null) {
                     var66.close();
                  }
               }
            } finally {
               if (var40 != null) {
                  var37.timerQueryEnd(var40);
                  A = var40;
               }
            }

            return true;
         }
      } catch (Throwable var60) {
         int var72 = -1315418520 + -5090;
         metric("draw_failures");
         String var31 = var60.toString();
         if (!var31.equals(F)) {
            F = var31;
            int var73 = 1315418520 - 5992;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy sky failed, showing vanilla's", var60);
         }

         return false;
      }
   }

   public static void setTiming(boolean var0) {
      x0 = var0;
      xJ = 0.0;
      xD = 0;
   }

   public static void logCamera(int var0) {
      B = var0;
   }

   private static GpuQuery u(long var0, byte var2, CommandEncoder var3) {
      long var4 = var0 << 8 | (long)var2 << 56 >>> 56;
      boolean var6 = false;
      if (A != null) {
         int var8;
         label31: {
            OptionalLong var7 = A.getValue();
            var8 = 0;
            if (var0 >= 0L) {
               if (true) {
                  if (var7.isEmpty()) {
                     return null;
                  }

                  A.close();
                  A = null;
                  xJ = xJ + (double)var7.getAsLong() / 1000000.0;
               }

               var8 = xD;
               if (var0 <= 1L) {
                  break label31;
               }

               var8 = ++xD;
            }

            if (var8 != a(2145, 4245348201561610224L ^ var4)) {
               return var3.timerQueryBegin();
            }

            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  a(-1079361450 - -((char)-30807), -1079361450 - -((char)-16752), (int)var4),
                  new Object[]{
                     String.format(Locale.ROOT, a(-1079361450 - -((char)-30808), 1079361450 - (char)-31228, (int)var4), xJ / (double)xD),
                     I.g.get(),
                     class_310.method_1551().method_1522().field_1482,
                     class_310.method_1551().method_1522().field_1481
                  }
               );
            xJ = 0.0;
            var8 = 0;
         }

         xD = var8;
      }

      return var3.timerQueryBegin();
   }
   private static void Z(long var0, CommandEncoder var2, Matrix4f var3, float var4, int var5, int var6, boolean var7) {
      int var27 = 0;
      int var8;
      int var9;
      int var10;
      byte var11;
      Matrix4f var12;
      boolean var13;
      float var14;
      float var15;
      float var16;
      label117: {
         long var10001 = var0 ^ 54902388188599L;
         var8 = (int)((var0 ^ 54902388188599L) >>> 32);
         var9 = (int)((var0 ^ 54902388188599L) << 32 >>> 48);
         var10 = (int)(var10001 << 48 >>> 48);
         var12 = new Matrix4f().rotationY((float) (-Math.PI / 2)).rotateX(t + xZ).transpose();
         var11 = 0;
         var13 = class_310.method_1551().field_1773.method_19418().method_19334() != class_5636.field_27888;
         short var28 = 30996;
         long var10002 = 3587240144963344554L ^ var0;
         var14 = P[54];
         short var29 = 11306;
         var10002 = 1119722803938610567L ^ var0;
         var15 = P[55];
         short var30 = 5230;
         var10002 = 2764382231749522903L ^ var0;
         var16 = P[56];
         float var17 = (float)Math.sqrt((double)(var14 * var14 + var15 * var15 + var16 * var16));
         float var10000 = var17;
         if (var11 == 0) {
            float var31 = 1.0E-4F;
            if (var0 > 1L) {
               if (!(var17 > 1.0E-4F)) {
                  break label117;
               }

               var14 /= var17;
               var15 /= var17;
               var10000 = var16;
               var31 = var17;
            }

            var10000 /= var31;
         }

         var16 = var10000;
      }

      Std140Builder var22;
      float var32;
      float var40;
      float var46;
      label109: {
         var22 = Std140Builder.intoBuffer(xb.clear())
            .putMat4f(var3)
            .putMat4f(var12)
            .putVec4(-((float)Math.sin((double)xz)), (float)Math.cos((double)xz), 0.0F, xl[5])
            .putVec4(-((float)Math.sin((double)C)), (float)Math.cos((double)C), 0.0F, (float)b * (float) (Math.PI * 2) / 8.0F)
            .putVec4(J.x, J.y, J.z, x9)
            .putVec4(S.x, S.y, S.z, xl[4] * O(var8, var9, var10))
            .putVec4(D.x, D.y, D.z, (float)(xG * 0.03 % 628.3185482025146));
         short var10005 = 27730;
         long var10006 = 3489264439469739472L ^ var0;
         var22 = var22.putVec4(var14, var15, var16, xl[12]).putVec4(Y[0], Y[1], Y[2], Y[3]).putVec4(x1.x, x1.y, x1.z, 0.036F);
         var10005 = 13291;
         var10006 = 8720843561207976566L ^ var0;
         var22 = var22.putVec4(o.x, o.y, o.z, xl[10] * O(var8, var9, var10));
         var32 = xj.x;
         var40 = xj.y;
         Vector3f var10003 = xj;
         if (var0 >= 0L) {
            var46 = xj.z;
            if (var11 != 0) {
               break label109;
            }

            var22 = var22.putVec4(xj.x, xj.y, xj.z, 0.08279999F).putVec4(xS[0], xS[1], xS[2], xS[3]).putVec4(R.x, R.y, R.z, L).putVec4(H.x, H.y, H.z, xo);
            var32 = x6.x;
            var40 = x6.y;
            var10003 = x6;
         }

         var22 = var22.putVec4(var32, var40, var10003.z, x4 * xl[2]).putVec4((float)xG, (float)s, xX, xl[2]);
         var32 = xl[0];
         var40 = xl[1];
         var46 = xl[3];
         var10005 = 1514;
         var10006 = 7657478463927739478L ^ var0;
         var22 = var22.putVec4(var32, var40, var46, xl[6]);
         short var42 = 5692;
         long var48 = 109948994420438955L ^ var0;
         var32 = xl[8];
         short var49 = 7009;
         long var10004 = 2750662100632402627L ^ var0;
         var22 = var22.putVec4(var32, xl[9], 0.0F, xQ);
         var32 = 1.0F / (float)var5;
         var40 = 1.0F / (float)var6;
         var46 = var7 ? 1.0F : 0.0F;
      }

      var22 = var22.putVec4(var32, var40, var46, var4).putVec4(var13 ? 1.0F : 0.0F, x5, 0.0F, 0.0F).putVec4(c[0], c[1], c[2], c[3]);
      var32 = c[4];
      var40 = c[5];
      short var52 = 2646;
      long var56 = 466296046500768740L ^ var0;
      var22 = var22.putVec4(var32, var40, c[6], 0.0F);
      short var44 = 12821;
      long var50 = 4075039067996574629L ^ var0;
      var32 = xl[13];
      short var51 = 21301;
      long var53 = 4112385919582417556L ^ var0;
      Std140Builder var18 = var22.putVec4(var32, xl[14], 0.0F, 0.0F);
      int var19 = 0;

      label101:
      while (true) {
         short var37 = 7209;
         long var45 = 2305143037228842409L ^ var0;
         if (var19 < 17) {
            var18.putVec4(P[var19 * 3], P[var19 * 3 + 1], P[var19 * 3 + 2], 1.0F);
         } else if (var0 > 1L) {
            var19 = 1;
            var27 = var19;
            break;
         }

         do {
            var27 = var11;
            if (var0 < 0L) {
               break label101;
            }

            if (var11 != 0) {
               var27 = var19;
               break label101;
            }

            var19++;
            if (var11 == 0) {
               continue label101;
            }
         } while (var0 <= 1L);

         var19 = 1;
         var27 = var19;
         break;
      }

      while (true) {
         label83: {
            if (var0 >= 0L) {
               if (var27 < q.length) {
                  q[var19].write(var18);
                  if (var0 >= 1L) {
                     if (var11 != 0) {
                        break;
                     }

                     var19++;
                  }

                  if (var11 == 0) {
                     break label83;
                  }
               }
            } else {
               if (var27 != 0) {
                  break;
               }

               var19++;
               if (var11 == 0) {
                  break label83;
               }
            }

            do {
               if (var0 > 0L) {
                  var2.writeToBuffer(xW.slice(), var18.get());
                  return;
               }

               if (var0 >= 1L) {
                  if (var11 != 0) {
                     return;
                  }

                  var19++;
               }
            } while (var11 != 0);
         }

         var27 = var19;
      }
   }

   private static void T(long var0) {
      long var2 = var0 ^ 51669156923054L;
      long var4 = var0 ^ 41628209213712L;
      long var6 = var0 ^ 114422643619217L;
      GpuDevice var9 = RenderSystem.getDevice();
      Supplier var10002 = () -> {
         int var10000x = -1982826960 + -((char)-8875);
         int var10001x = -1982826960 + -((char)-28935);
         int var10002x = (int)var6;
         return "Purxiy sky noise";
      };
      short var10005 = 28870;
      long var10006 = 4561901376930350541L ^ var0;
      short var41 = 28870;
      long var10007 = 4561901376930350541L ^ var0;
      xi = var9.createTexture(var10002, 5, TextureFormat.RGBA8, 256, 256, 1, 1);
      byte var8 = 0;
      short var25 = 28870;
      long var10003 = 4561901376930350541L ^ var0;
      short var32 = 28870;
      long var10004 = 4561901376930350541L ^ var0;
      class_1011 var10 = new class_1011(256, 256, false);

      label63: {
         try {
            int var11 = 0;

            int var19;
            label59:
            do {
               int var10001 = 28870;
               long var26 = 4561901376930350541L ^ var0;
               if (var11 >= 256) {
                  break;
               }

               int var10000 = var8;
               if (var0 >= 1L) {
                  if (var8 != 0) {
                     break label63;
                  }

                  var10000 = 0;
               }

               int var12 = var10000;

               while (true) {
                  var10001 = (short)28870;
                  long var27 = 4561901376930350541L ^ var0;
                  if (var12 < 256) {
                     var19 = z(var12, var11, 0, var4);
                     if (var0 < 0L) {
                        continue label59;
                     }

                     int var13 = var19;
                     if (var8 != 0) {
                        break;
                     }

                     var10001 = (short)8908;
                     long var28 = 6093316051175200715L ^ var0;
                     var10000 = var12 + 37;
                     short var29 = 28928;
                     var10003 = 6807848994133279748L ^ var0;
                     int var14 = z(var10000, var11 + 17, 0, var4);
                     int var15 = z(var12, var11, 1, var4);
                     short var30 = 5337;
                     var10003 = 1540865705535562190L ^ var0;
                     var10001 = var12 + 37;
                     short var35 = 7209;
                     var10004 = 2305182552674199850L ^ var0;
                     int var16 = z(var10001, var11 + 17, 1, var4);
                     var10005 = 24013;
                     var10006 = 3831313086351681745L ^ var0;
                     int var38 = var16 << 24;
                     short var43 = 25173;
                     var10007 = 8075342705898461037L ^ var0;
                     int var39 = var38 | var13 << 16;
                     short var44 = 5692;
                     var10007 = 109979987565142824L ^ var0;
                     var10.method_61941(var12, var11, var39 | var14 << 8 | var15);
                     var12++;
                     if (var8 == 0) {
                        continue;
                     }
                  }

                  if (var0 >= 0L) {
                     var11++;
                  }
                  break;
               }

               var19 = var8;
            } while (var19 == 0);

            var9.createCommandEncoder().writeToTexture(xi, var10);
            if (var0 < 0L) {
               break label63;
            }
         } catch (Throwable var18) {
            try {
               var10.close();
            } catch (Throwable var17) {
               var18.addSuppressed(var17);
            }

            throw var18;
         }

         var10.close();
      }

      G = var9.createTextureView(xi);
      Supplier var24 = dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
         int var10000x = -1183299960 + -23205;
         int var10001x = 1183299960 + (char)-27173;
         int var10002x = (int)var2;
         return "Purxiy sky uniforms";
      });
      short var31 = 1897;
      var10003 = 3795312018297188963L ^ var0;
      xW = var9.createBuffer(var24, 136, (long)xq);
      xb = MemoryUtil.memAlloc(xq);
   }

   private static void E(int var0, int var1, long var2) {
      int var4;
      int var5;
      int var6;
      long var10001 = var2 ^ 106198937668302L;
      var4 = (int)((var2 ^ 106198937668302L) >>> 32);
      var5 = (int)((var2 ^ 106198937668302L) << 32 >>> 48);
      var6 = (int)(var10001 << 48 >>> 48);
      boolean var7 = false;
      label25:
      if (xu != null) {
         int var10000 = xu.getWidth(0);
         int var9 = 0;
         if (var2 > 0L) {
            if (true) {
               if (var10000 != var0) {
                  break label25;
               }

               var10000 = xu.getHeight(0);
            }

            var9 = var1;
         }

         if (var10000 == var9) {
            return;
         }
      }

      if (xR != null) {
         xR.close();
         xu.close();
      }

      GpuDevice var8 = RenderSystem.getDevice();
      Supplier var10 = () -> {
         long var3 = (long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48;
         return a(1786221960 + (char)-30995, -1786221960 + -31417, (int)var3);
      };
      short var10002 = 25603;
      long var10003 = 6741866539143916229L ^ var2;
      xu = var8.createTexture(var10, 12, TextureFormat.RGBA8, var0, var1, 1, 1);
      xR = var8.createTextureView(xu);
   }

   private static int z(int var0, int var1, int var2, long var3) {
      short var10001 = 31859;
      long var10002 = 2276685867533203580L ^ var3;
      int var10000 = var1 & 0xFF;
      var10001 = 15492;
      var10002 = 9092896157154851044L ^ var3;
      var10000 *= 256;
      short var20 = 31859;
      long var10003 = 2276685867533203580L ^ var3;
      var10000 += var0 & 0xFF;
      short var21 = 25602;
      var10003 = 7118241612270788634L ^ var3;
      var10000 += var2 * 65536;
      var10001 = 27727;
      var10002 = 1050546871161546830L ^ var3;
      int var5 = var10000 + 24301;
      short var23 = 25173;
      var10003 = 8075311179519616637L ^ var3;
      var5 ^= var5 >>> 16;
      var10001 = 2632;
      var10002 = 2326034166128184918L ^ var3;
      var5 *= 2146121005;
      short var25 = 16172;
      var10003 = 5910940290790210350L ^ var3;
      var5 ^= var5 >>> 15;
      var10001 = 12810;
      var10002 = 3426225124383766044L ^ var3;
      var5 *= -2073254261;
      short var27 = 25173;
      var10003 = 8075311179519616637L ^ var3;
      var5 ^= var5 >>> 16;
      var10001 = 31859;
      var10002 = 2276685867533203580L ^ var3;
      return var5 & 0xFF;
   }

   private static Vector3f m(float var0, float var1) {
      double var2 = Math.toRadians((double)var0);
      double var4 = Math.toRadians((double)var1);
      return new Vector3f((float)(Math.sin(var2) * Math.cos(var4)), (float)Math.sin(var4), (float)(-Math.cos(var2) * Math.cos(var4)));
   }

   private static Vector3f Z(Vector3f var0, long var1, Vector3f var3) {
      Vector3f var5;
      label21: {
         var5 = new Vector3f(var3).sub(new Vector3f(var0).mul(var0.dot(var3)));
         byte var4 = 0;
         float var6 = var5.length();
         int var10000 = var4;
         if (var1 >= 1L) {
            if (var4 != 0) {
               break label21;
            }

            float var7;
            var10000 = (var7 = var6 - 1.0E-4F) == 0.0F ? 0 : (var7 < 0.0F ? -1 : 1);
         }

         if (var10000 >= 0) {
            return var5.div(var6);
         }

         var5.set(var0).cross(0.0F, 1.0F, 0.0F);
      }

      float var8 = var5.length();
      return var5.div(var8);
   }

   private static void V(int var0, long var1, int var3, int var4) {
      long var5 = var1 << 32 | (long)var4 << 32 >>> 32;
      xf[var0 * 3] = (float)(var3 >> a(16314, 5952742868741150671L ^ var5) & a(1312, 1930598388131720522L ^ var5)) / 255.0F;
      xf[var0 * 3 + 1] = (float)(var3 >> a(101, 1608167963863771172L ^ var5) & a(31859, 2276702711789949984L ^ var5)) / 255.0F;
      xf[var0 * 3 + 2] = (float)(var3 & a(31859, 2276702711789949984L ^ var5)) / 255.0F;
   }

   private static void P(long var0, int var2, int var3, int var4, float var5) {
      int var7 = 0;
      boolean var6 = false;

      while (var7 < 3) {
         short var10000 = 25173;
         long var10001 = 8075281752667239479L ^ var0;
         short var10002 = 5692;
         long var10003 = 110042046756733042L ^ var0;
         int var8 = 16 - var7 * 8;
         int var11 = var3 >> var8;
         var10002 = 31859;
         var10003 = 2276575076538821174L ^ var0;
         float var9 = (float)(var11 & 0xFF) / 255.0F;
         int var12 = var4 >> var8;
         var10002 = 31859;
         var10003 = 2276575076538821174L ^ var0;
         float var10 = (float)(var12 & 0xFF) / 255.0F;
         xf[var2 * 3 + var7] = var9 + (var10 - var9) * var5;
         var7++;
         if (var6) {
            break;
         }
      }
   }

   private static int t(int var0, float var1, float var2, long var3, float var5, float var6) {
      long var10001 = var3 ^ 109525223479387L;
      int var7 = (int)((var3 ^ 109525223479387L) >>> 32);
      int var8 = (int)((var3 ^ 109525223479387L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      short var11 = 21348;
      long var10002 = 8282451645310458868L ^ var3;
      int var10000 = var0 & 0xFF000000;
      short var14 = 25173;
      long var10003 = 8075353393597049568L ^ var3;
      int var12 = X(var7, (char)var8, var0 >> 16, var1, (char)var9, var6);
      short var15 = 25173;
      var10003 = 8075353393597049568L ^ var3;
      var10000 |= var12 << 16;
      short var16 = 5692;
      var10003 = 109969239871233701L ^ var3;
      int var13 = X(var7, (char)var8, var0 >> 8, var2, (char)var9, var6);
      short var17 = 5692;
      var10003 = 109969239871233701L ^ var3;
      return var10000 | var13 << 8 | X(var7, (char)var8, var0, var5, (char)var9, var6);
   }

   private static int X(int var0, char var1, int var2, float var3, char var4, float var5) {
      long var6 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      float var8 = (float)(var2 & a(31859, 2276611104314813626L ^ var6)) / 255.0F;
      return Math.round(Math.clamp(var8 + (var3 - var8) * var5, 0.0F, 1.0F) * 255.0F);
   }

   private static float W(float var0, float var1, float var2, long var3) {
      boolean var5 = false;
      float var10000 = var0;
      float var10001 = var1;
      if (var3 > 0L) {
         if (!(var0 < var1)) {
            return Math.max(var1, var0 - var2);
         }

         var10000 = var1;
         var10001 = var0 + var2;
      }

      return Math.min(var10000, var10001);
   }

   private static float Q(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static void install(SkyModule var0, ModuleContext var1) {
      I = var0;
      xm = var1;
   }

   public static void metric(String var0) {
      if (xm != null) {
         xm.metric(var0, var0.equals("drawn") ? (double)(++xa) : (double)(++xP));
      }
   }

   public static void uninstall() {
      int var2 = 0;

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.sky(0));
      } catch (Exception var194) {
         var2++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.skySpace(0));
      } catch (Exception var193) {
         var2++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.skyBodies(0));
      } catch (Exception var192) {
         var2++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.sky(1));
      } catch (Exception var191) {
         var2++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.skySpace(1));
      } catch (Exception var190) {
         var2++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.skyBodies(1));
      } catch (Exception var189) {
         var2++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.sky(2));
      } catch (Exception var188) {
         var2++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.skySpace(2));
      } catch (Exception var187) {
         var2++;
      }

      try {
         dev.purxiy.loader.fabric.bridge.MixinPipeline.release(dev.purxiy.gfx.shader.ShaderPipeline.skyBodies(2));
      } catch (Exception var186) {
         var2++;
      }

      try {
         if (G != null) {
            G.close();
         }
      } catch (Exception var184) {
         var2++;
      } finally {
         G = null;
      }

      try {
         if (xR != null) {
            xR.close();
         }
      } catch (Exception var182) {
         var2++;
      } finally {
         xR = null;
      }

      try {
         if (A != null) {
            A.close();
         }
      } catch (Exception var180) {
         var2++;
      } finally {
         A = null;
      }

      try {
         if (xW != null) {
            xW.close();
         }
      } catch (Exception var178) {
         var2++;
      } finally {
         xW = null;
      }

      try {
         if (xi != null) {
            xi.close();
         }
      } catch (Exception var176) {
         var2++;
      } finally {
         xi = null;
      }

      try {
         if (xu != null) {
            xu.close();
         }
      } catch (Exception var174) {
         var2++;
      } finally {
         xu = null;
      }

      try {
         if (xb != null) {
            MemoryUtil.memFree(xb);
         }
      } catch (Exception var172) {
         var2++;
      } finally {
         xb = null;
      }

      j = false;
      xn = false;
      v = 0.0F;
      xe = 0.0F;
      I = null;
      xm = null;
      xI = 0L;
      xF = false;
      if (var2 != 0) {
         throw new IllegalStateException("World visual GPU cleanup failed");
      }
   }
   static {
      String[] var19 = new String[23];
      int var17 = 0;
      String var16 = "U0\u0012¬×\u0013o*³f\u008fºÒ\u001f\u0014ñ$±¶Ã~Ra%Ï\u0005ñ.Á\u000e·\u0016Qût\\wýÍ÷÷ìX\u00148¾\u009c\\sNZ\u0099(ä\r|8pÌ°\u001e\u0084m°ê\u0005O\u0097\u0018xÝQ\u0098ÓeYäe\u008e\n\u0003neÛ[\u0087}\u0019OL 2w\u0010°\u008dH\u0092ð$=Ìé\u008b\u009bå@1\u0094\u0006\fØ\u0085\u0083Áý\u000ePø6Å]\u0087 \u0002ñ\u001e\u001d:ÕdòÂLþ[óm\f#ß3²ÄË¸\u000bB7\u0003$´Íßò¨\u0003Wæ\\\n\u0000Á^\u001b2\u0015eêâO\u0005ì8bÌÃ\u000eDFL~vù&\r,¨<²w¯\fÂív J ¦=è}\u0086\u0090\u0004ùïûð3¯\u0018« \u008cr²\u0006\u0018Ò¿\u0080\u0089\u000eh\u007f,\u008fsýÓ¨ô\"\u0012\u0001`1ªv\u000b®,ò\u0092\u0007ðÇ ãH®Y\u0002+\u0012\u0090Vü\u00ad£\u000eæÓ\u0018Ìü¯wÇ\u0006ñy\u0099ßÊ$\u0013Î<ú~)ìmÓ¿Ük¦é\u0098\u001dàÆxz\u0004P\u0093\u0097\u0005}[\u0015Cu:áÃÄùË\u001f\u0014à;r\u0093÷«Þ¿\u009c\u000b\u0088tð\u0097åþ ;\u0006 \n-äÞ(æ\u0081\u0090\u0010á\fÒ<ÂöÕèU$\u0096^Iô@M\u0087÷Ó\u0007\fÃÉ6+`ü1ºcä²\u001a\u0097%ô¨\"²[æ¡Âmð\u0082ªUtÕ\u0011`\u0019×£}vC\u0096*û°3øR&Î\u009d=Ôoß;dfy\u0080Á$";
      int var18 = "U0\u0012¬×\u0013o*³f\u008fºÒ\u001f\u0014ñ$±¶Ã~Ra%Ï\u0005ñ.Á\u000e·\u0016Qût\\wýÍ÷÷ìX\u00148¾\u009c\\sNZ\u0099(ä\r|8pÌ°\u001e\u0084m°ê\u0005O\u0097\u0018xÝQ\u0098ÓeYäe\u008e\n\u0003neÛ[\u0087}\u0019OL 2w\u0010°\u008dH\u0092ð$=Ìé\u008b\u009bå@1\u0094\u0006\fØ\u0085\u0083Áý\u000ePø6Å]\u0087 \u0002ñ\u001e\u001d:ÕdòÂLþ[óm\f#ß3²ÄË¸\u000bB7\u0003$´Íßò¨\u0003Wæ\\\n\u0000Á^\u001b2\u0015eêâO\u0005ì8bÌÃ\u000eDFL~vù&\r,¨<²w¯\fÂív J ¦=è}\u0086\u0090\u0004ùïûð3¯\u0018« \u008cr²\u0006\u0018Ò¿\u0080\u0089\u000eh\u007f,\u008fsýÓ¨ô\"\u0012\u0001`1ªv\u000b®,ò\u0092\u0007ðÇ ãH®Y\u0002+\u0012\u0090Vü\u00ad£\u000eæÓ\u0018Ìü¯wÇ\u0006ñy\u0099ßÊ$\u0013Î<ú~)ìmÓ¿Ük¦é\u0098\u001dàÆxz\u0004P\u0093\u0097\u0005}[\u0015Cu:áÃÄùË\u001f\u0014à;r\u0093÷«Þ¿\u009c\u000b\u0088tð\u0097åþ ;\u0006 \n-äÞ(æ\u0081\u0090\u0010á\fÒ<ÂöÕèU$\u0096^Iô@M\u0087÷Ó\u0007\fÃÉ6+`ü1ºcä²\u001a\u0097%ô¨\"²[æ¡Âmð\u0082ªUtÕ\u0011`\u0019×£}vC\u0096*û°3øR&Î\u009d=Ôoß;dfy\u0080Á$"
         .length();
      char var15 = 5;
      int var25 = -1;

      label98:
      while (true) {
         String var10000 = var16.substring(++var25, var25 + var15);
         int var10001 = -1;

         while (true) {
            char[] var113;
            label93: {
               char[] var64 = var10000.toCharArray();
               int var10003 = var64.length;
               int var20 = 0;
               var113 = var64;
               int _vf_len_1 = var10003;
               char[] var125;
               int var10004;
               if (var10003 <= 1) {
                  var125 = var64;
                  var10004 = var20;
               } else {
                  var113 = var64;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label93;
                  }

                  var125 = var64;
                  var10004 = var20;
               }

               while (true) {
                  var125[var10004] = (char)(var125[var10004] ^ switch (var20 % 7) {
                     case 0 -> 66;
                     case 1 -> 68;
                     case 2 -> 62;
                     case 3 -> 8;
                     case 4 -> 107;
                     case 5 -> 121;
                     default -> 42;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var125 = var113;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var125 = var113;
                     var10004 = var20;
                  }
               }
            }

            String var132 = new String(var113).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var132;
                  if ((var25 += var15) >= var18) {
                     ab = var19;
                     bb = new String[23];
                     long var6 = 9605215177562L;
                     long[] var12 = new long[65];
                     int var9 = 0;
                     String var10 = "NÊzL¯ø\u009btyÌ}P8\u008eFÛ?Ï\u0001×è?(\u0087RþÖt\u0086\u0090þ\u0091\u0091.b0\u0089rÿÀµZ\u001bfYej¬(J\u0082ùû÷Þåfî\u009eÒûìz:\u0019xMÒ\u0003'®ÇL\u0005*â'·s)£Æ(±É\u0082XÖhé$\u0019qÄ®ÕÉ\u009czÐÜ\u0080V_ýê%ì\u007fÙ5¥¸¶ü: dý\u0081 Ó/\u000b\u001eËIiøûO3¥\f\fÉ\u0007ÜÂÔÆ\u0004Wó´Fr\u0013\u0007Q\u009f£Ù=k'T=\u00ad@Nö\u0013-Î>Å\rÁF*°i(\"\u0090n`-\fÝ±IC\nX%\u0005óÉHß0º\u0018EÒÍúï\u00854Y\u008f@\u0011\t×¬\n\t\u0097ê-5_ì@)ÝÓ\u009c\u0004Ø\u008b±Ú\u008b\u0014\u009a\\ô\u001d@t\u0005\u00916Ä\u0006×®ò:¼üà\u0089%Ô\u0096\u009bu\u0090iXÜ\"ä\u009dß{\u0081NäJí\\\u0092]~\t\u0094ÝI¥ >s\u008bpº\u008c4_\u009bÉN\u0014há*¸\u0081Ú\u009a¸Y\u0096cºB\u000bÕ\r\u001fù\u0004må¼ÿ=\u0089\u0097\u000eò¾XQïç\u007f\u0014\u0017\u007f<\u008b\u0010q\u000bs\u0006j¬\u0092Ày.åØNÈýâ\u0086\u0005#ó\u0016¨æ.·©ª\u001cõ\u0011sØª/h=+\u001fÃä\u008cº/\u0014Û\u007fEû¬z>NQ°)àÚ\u0099W\u0011ç6}\u0088Á¯JÊ© å\"»\u0014©\u008f\u0092F±£gÙ.\u0089+Ð\u0081¶+\u0084îÀi½¯9·\u008eBºF\u00983¯w#+&#X=æ\u009axMÝÂîT\u0012NÚËåê¨°!\u001e\u0095YVwé¿\u0081çgäåæËQï\u009c=5\u0013õ½w\u009fW#ó\u0012·a\u008d\u0083DÏh¤zLÚ\u0096OÅ¦Ñ³sÑ";
                     int var11 = "NÊzL¯ø\u009btyÌ}P8\u008eFÛ?Ï\u0001×è?(\u0087RþÖt\u0086\u0090þ\u0091\u0091.b0\u0089rÿÀµZ\u001bfYej¬(J\u0082ùû÷Þåfî\u009eÒûìz:\u0019xMÒ\u0003'®ÇL\u0005*â'·s)£Æ(±É\u0082XÖhé$\u0019qÄ®ÕÉ\u009czÐÜ\u0080V_ýê%ì\u007fÙ5¥¸¶ü: dý\u0081 Ó/\u000b\u001eËIiøûO3¥\f\fÉ\u0007ÜÂÔÆ\u0004Wó´Fr\u0013\u0007Q\u009f£Ù=k'T=\u00ad@Nö\u0013-Î>Å\rÁF*°i(\"\u0090n`-\fÝ±IC\nX%\u0005óÉHß0º\u0018EÒÍúï\u00854Y\u008f@\u0011\t×¬\n\t\u0097ê-5_ì@)ÝÓ\u009c\u0004Ø\u008b±Ú\u008b\u0014\u009a\\ô\u001d@t\u0005\u00916Ä\u0006×®ò:¼üà\u0089%Ô\u0096\u009bu\u0090iXÜ\"ä\u009dß{\u0081NäJí\\\u0092]~\t\u0094ÝI¥ >s\u008bpº\u008c4_\u009bÉN\u0014há*¸\u0081Ú\u009a¸Y\u0096cºB\u000bÕ\r\u001fù\u0004må¼ÿ=\u0089\u0097\u000eò¾XQïç\u007f\u0014\u0017\u007f<\u008b\u0010q\u000bs\u0006j¬\u0092Ày.åØNÈýâ\u0086\u0005#ó\u0016¨æ.·©ª\u001cõ\u0011sØª/h=+\u001fÃä\u008cº/\u0014Û\u007fEû¬z>NQ°)àÚ\u0099W\u0011ç6}\u0088Á¯JÊ© å\"»\u0014©\u008f\u0092F±£gÙ.\u0089+Ð\u0081¶+\u0084îÀi½¯9·\u008eBºF\u00983¯w#+&#X=æ\u009axMÝÂîT\u0012NÚËåê¨°!\u001e\u0095YVwé¿\u0081çgäåæËQï\u009c=5\u0013õ½w\u009fW#ó\u0012·a\u008d\u0083DÏh¤zLÚ\u0096OÅ¦Ñ³sÑ"
                        .length();
                     int var8 = 0;

                     label72:
                     while (true) {
                        int var71 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var71, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var12;
                        var71 = var9++;
                        long var119 = ((long)var13[0] & 255L) << 56
                           | ((long)var13[1] & 255L) << 48
                           | ((long)var13[2] & 255L) << 40
                           | ((long)var13[3] & 255L) << 32
                           | ((long)var13[4] & 255L) << 24
                           | ((long)var13[5] & 255L) << 16
                           | ((long)var13[6] & 255L) << 8
                           | (long)var13[7] & 255L;
                        byte var133 = -1;

                        while (true) {
                           long var138 = var119 ^ var6;
                           switch (var133) {
                              case 0:
                                 var27[var71] = var138;
                                 if (var8 >= var11) {
                                    cb = var12;
                                    db = new Integer[65];
                                    short var28 = 24634;
                                    V = 11;
                                    short var29 = 12557;
                                    xr = 8;
                                    short var30 = 13151;
                                    xH = 17;
                                    short var31 = 28173;
                                    O = 2;
                                    short var32 = 25170;
                                    z = 6;
                                    short var33 = 9693;
                                    xw = 16;
                                    short var34 = 28173;
                                    xN = 2;
                                    short var35 = 13988;
                                    xA = 19;
                                    short var36 = 9764;
                                    xV = 7;
                                    short var37 = 25668;
                                    x7 = 3;
                                    short var38 = 13936;
                                    xB = 13;
                                    short var39 = 13151;
                                    xO = 17;
                                    short var40 = 9764;
                                    xt = 7;
                                    short var41 = 9481;
                                    xh = 5;
                                    short var42 = 18292;
                                    W = 14;
                                    short var43 = 1517;
                                    xT = 10;
                                    short var44 = 1106;
                                    i = 15;
                                    short var45 = 1517;
                                    x8 = 10;
                                    short var46 = 28704;
                                    xC = 9;
                                    short var47 = 13936;
                                    w = 13;
                                    short var48 = 31435;
                                    y = 12;
                                    short var49 = 25170;
                                    xp = 6;
                                    short var50 = 25053;
                                    T = 4;
                                    short var51 = 24634;
                                    m = 11;
                                    short var52 = 1106;
                                    u = 15;
                                    short var53 = 31435;
                                    xM = 12;
                                    short var54 = 25053;
                                    g = 4;
                                    short var55 = 17750;
                                    xc = 18;
                                    short var56 = 11323;
                                    E = 256;
                                    short var57 = 9481;
                                    f = 5;
                                    short var58 = 28704;
                                    p = 9;
                                    short var59 = 12557;
                                    xk = 8;
                                    short var60 = 18292;
                                    xU = 14;
                                    short var61 = 25668;
                                    N = 3;
                                    long[] var4 = new long[4];
                                    int var1 = 0;
                                    String var2 = "\u0012¯O\u0096ÙLº\u008bâÎý\u0017\u0098\u009d\u0083Ó";
                                    int var3 = "\u0012¯O\u0096ÙLº\u008bâÎý\u0017\u0098\u009d\u0083Ó".length();
                                    int var0 = 0;

                                    label62:
                                    while (true) {
                                       int var108 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var108, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var62 = var4;
                                       var108 = var1++;
                                       long var121 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var135 = -1;

                                       while (true) {
                                          var138 = var121 ^ var6;
                                          switch (var135) {
                                             case 0:
                                                var62[var108] = var138;
                                                if (var0 >= var3) {
                                                   eb = var4;
                                                   fb = new Long[4];
                                                   xq = 128 + (39 + (dev.purxiy.features.sky.SkyMode.values().length - 1) * 2) * 16;
                                                   J = m(35.0F, 30.0F);
                                                   S = new Vector3f(J).cross(0.0F, 1.0F, 0.0F).normalize();
                                                   D = new Vector3f(S).cross(J);
                                                   x9 = (float)Math.tan(0.15);
                                                   Z = (float)Math.asin(3.5 * Math.sin(0.15)) + 0.01F;
                                                   x1 = m(215.0F, 40.0F);
                                                   o = new Vector3f(x1).cross(0.0F, 1.0F, 0.0F).normalize();
                                                   xj = new Vector3f(o).cross(x1);
                                                   xf = new float[57];
                                                   P = new float[57];
                                                   U = new float[15];
                                                   xl = new float[15];
                                                   r = dev.purxiy.features.sky.SkyMode.values();
                                                   c = new float[r.length - 1];
                                                   q = new SkyISO88591[r.length];

                                                   for (int var21 = 0; var21 < q.length; var21++) {
                                                      q[var21] = new SkyISO88591();
                                                   }

                                                   K = new Matrix4f();
                                                   x2 = new Matrix4f();
                                                   M = Long.MIN_VALUE;
                                                   R = new Vector3f();
                                                   H = new Vector3f();
                                                   x6 = new Vector3f();
                                                   Y = new float[4];
                                                   xS = new float[4];
                                                   break label98;
                                                }
                                                break;
                                             default:
                                                var62[var108] = var138;
                                                if (var0 < var3) {
                                                   continue label62;
                                                }

                                                var2 = "cÂã¿b¤\u0002\u007f\u0018\u0080u| u,V";
                                                var3 = "cÂã¿b¤\u0002\u007f\u0018\u0080u| u,V".length();
                                                var0 = 0;
                                          }

                                          int var110 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var110, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var62 = var4;
                                          var108 = var1++;
                                          var121 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var135 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var27[var71] = var138;
                                 if (var8 < var11) {
                                    continue label72;
                                 }

                                 var10 = "2U>\u0080\u0097Ç5¼_¤ì:S\u009cñN";
                                 var11 = "2U>\u0080\u0097Ç5¼_¤ì:S\u009cñN".length();
                                 var8 = 0;
                           }

                           int var73 = var8;
                           var8 += 8;
                           var13 = var10.substring(var73, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var12;
                           var71 = var9++;
                           var119 = ((long)var13[0] & 255L) << 56
                              | ((long)var13[1] & 255L) << 48
                              | ((long)var13[2] & 255L) << 40
                              | ((long)var13[3] & 255L) << 32
                              | ((long)var13[4] & 255L) << 24
                              | ((long)var13[5] & 255L) << 16
                              | ((long)var13[6] & 255L) << 8
                              | (long)var13[7] & 255L;
                           var133 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var25);
                  break;
               default:
                  var19[var17++] = var132;
                  if ((var25 += var15) < var18) {
                     var15 = var16.charAt(var25);
                     continue label98;
                  }

                  var16 = "r\u0004\u0010£û\u0002/\u0010¤\tÝyå\fE÷ø®^";
                  var18 = "r\u0004\u0010£û\u0002/\u0010¤\tÝyå\fE÷ø®^".length();
                  var15 = '\t';
                  var25 = -1;
            }

            var10000 = var16.substring(++var25, var25 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 8108) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 150;
            case 1 -> 207;
            case 2 -> 104;
            case 3 -> 115;
            case 4 -> 79;
            case 5 -> 171;
            case 6 -> 244;
            case 7 -> 39;
            case 8 -> 126;
            case 9 -> 77;
            case 10 -> 101;
            case 11 -> 148;
            case 12 -> 59;
            case 13 -> 236;
            case 14 -> 147;
            case 15 -> 78;
            case 16 -> 216;
            case 17 -> 218;
            case 18 -> 151;
            case 19 -> 34;
            case 20 -> 255;
            case 21 -> 163;
            case 22 -> 97;
            case 23 -> 44;
            case 24 -> 243;
            case 25 -> 85;
            case 26 -> 111;
            case 27 -> 55;
            case 28 -> 43;
            case 29 -> 184;
            case 30 -> 33;
            case 31 -> 187;
            case 32 -> 230;
            case 33 -> 109;
            case 34 -> 19;
            case 35 -> 75;
            case 36 -> 220;
            case 37 -> 183;
            case 38 -> 190;
            case 39 -> 23;
            case 40 -> 28;
            case 41 -> 73;
            case 42 -> 192;
            case 43 -> 70;
            case 44 -> 249;
            case 45 -> 160;
            case 46 -> 141;
            case 47 -> 122;
            case 48 -> 214;
            case 49 -> 8;
            case 50 -> 162;
            case 51 -> 17;
            case 52 -> 175;
            case 53 -> 66;
            case 54 -> 170;
            case 55 -> 165;
            case 56 -> 182;
            case 57 -> 5;
            case 58 -> 133;
            case 59 -> 52;
            case 60 -> 227;
            case 61 -> 3;
            case 62 -> 177;
            case 63 -> 211;
            case 64 -> 219;
            case 65 -> 210;
            case 66 -> 114;
            case 67 -> 20;
            case 68 -> 12;
            case 69 -> 225;
            case 70 -> 223;
            case 71 -> 102;
            case 72 -> 193;
            case 73 -> 4;
            case 74 -> 54;
            case 75 -> 237;
            case 76 -> 159;
            case 77 -> 37;
            case 78 -> 63;
            case 79 -> 191;
            case 80 -> 246;
            case 81 -> 248;
            case 82 -> 217;
            case 83 -> 32;
            case 84 -> 125;
            case 85 -> 156;
            case 86 -> 15;
            case 87 -> 178;
            case 88 -> 132;
            case 89 -> 196;
            case 90 -> 251;
            case 91 -> 67;
            case 92 -> 98;
            case 93 -> 194;
            case 94 -> 47;
            case 95 -> 197;
            case 96 -> 138;
            case 97 -> 62;
            case 98 -> 22;
            case 99 -> 87;
            case 100 -> 137;
            case 101 -> 25;
            case 102 -> 152;
            case 103 -> 169;
            case 104 -> 247;
            case 105 -> 91;
            case 106 -> 68;
            case 107 -> 238;
            case 108 -> 131;
            case 109 -> 117;
            case 110 -> 221;
            case 111 -> 224;
            case 112 -> 158;
            case 113 -> 88;
            case 114 -> 57;
            case 115 -> 119;
            case 116 -> 27;
            case 117 -> 208;
            case 118 -> 149;
            case 119 -> 231;
            case 120 -> 245;
            case 121 -> 188;
            case 122 -> 235;
            case 123 -> 49;
            case 124 -> 24;
            case 125 -> 13;
            case 126 -> 168;
            case 127 -> 234;
            case 128 -> 142;
            case 129 -> 108;
            case 130 -> 153;
            case 131 -> 40;
            case 132 -> 9;
            case 133 -> 176;
            case 134 -> 6;
            case 135 -> 56;
            case 136 -> 64;
            case 137 -> 154;
            case 138 -> 127;
            case 139 -> 7;
            case 140 -> 21;
            case 141 -> 2;
            case 142 -> 61;
            case 143 -> 239;
            case 144 -> 14;
            case 145 -> 124;
            case 146 -> 121;
            case 147 -> 215;
            case 148 -> 226;
            case 149 -> 205;
            case 150 -> 233;
            case 151 -> 89;
            case 152 -> 106;
            case 153 -> 128;
            case 154 -> 180;
            case 155 -> 181;
            case 156 -> 95;
            case 157 -> 93;
            case 158 -> 139;
            case 159 -> 130;
            case 160 -> 51;
            case 161 -> 143;
            case 162 -> 38;
            case 163 -> 69;
            case 164 -> 50;
            case 165 -> 84;
            case 166 -> 65;
            case 167 -> 228;
            case 168 -> 100;
            case 169 -> 11;
            case 170 -> 86;
            case 171 -> 179;
            case 172 -> 1;
            case 173 -> 203;
            case 174 -> 96;
            case 175 -> 74;
            case 176 -> 195;
            case 177 -> 10;
            case 178 -> 167;
            case 179 -> 71;
            case 180 -> 83;
            case 181 -> 112;
            case 182 -> 166;
            case 183 -> 252;
            case 184 -> 199;
            case 185 -> 229;
            case 186 -> 90;
            case 187 -> 92;
            case 188 -> 189;
            case 189 -> 146;
            case 190 -> 76;
            case 191 -> 185;
            case 192 -> 174;
            case 193 -> 145;
            case 194 -> 48;
            case 195 -> 105;
            case 196 -> 250;
            case 197 -> 16;
            case 198 -> 41;
            case 199 -> 18;
            case 200 -> 198;
            case 201 -> 0;
            case 202 -> 209;
            case 203 -> 201;
            case 204 -> 241;
            case 205 -> 107;
            case 206 -> 232;
            case 207 -> 116;
            case 208 -> 135;
            case 209 -> 222;
            case 210 -> 72;
            case 211 -> 30;
            case 212 -> 81;
            case 213 -> 242;
            case 214 -> 136;
            case 215 -> 202;
            case 216 -> 36;
            case 217 -> 254;
            case 218 -> 144;
            case 219 -> 120;
            case 220 -> 45;
            case 221 -> 58;
            case 222 -> 110;
            case 223 -> 206;
            case 224 -> 123;
            case 225 -> 129;
            case 226 -> 35;
            case 227 -> 200;
            case 228 -> 94;
            case 229 -> 46;
            case 230 -> 161;
            case 231 -> 173;
            case 232 -> 53;
            case 233 -> 213;
            case 234 -> 29;
            case 235 -> 172;
            case 236 -> 80;
            case 237 -> 253;
            case 238 -> 82;
            case 239 -> 103;
            case 240 -> 134;
            case 241 -> 99;
            case 242 -> 164;
            case 243 -> 42;
            case 244 -> 155;
            case 245 -> 240;
            case 246 -> 186;
            case 247 -> 212;
            case 248 -> 140;
            case 249 -> 31;
            case 250 -> 113;
            case 251 -> 118;
            case 252 -> 26;
            case 253 -> 157;
            case 254 -> 204;
            default -> 60;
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

         bb[var3] = new String(var4).intern();
      }

      return bb[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2000;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 27699) & 32767;
      if (fb[var3] == null) {
         fb[var3] = eb[var3] ^ var1;
      }

      return fb[var3];
   }
}
