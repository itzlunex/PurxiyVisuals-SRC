package dev.purxiy.features.haze;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_12206;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_2874.class_12326;
import net.minecraft.class_2902.class_2903;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class HazeMirrorCapture {
   private static final float X = 3.0F;
   private static final float T = 2.2F;
   static final double r = 32768.0;
   static final float H = 180.0F;
   static final float Y = 20.0F;
   static final Matrix4f K;
   static final Matrix4f i;
   static double Q;
   static double o;
   static double Z;
   static float j;
   static float N;
   static float h;
   @Nullable
   static GpuBufferSlice n;
   private static boolean M;
   static boolean k;
   static boolean P;
   static boolean q;
   static final float[] R;
   static final float[] m;
   static final float[] J;
   static final float[] z7;
   static final Vector3f I;
   static float y;
   static float l;
   static float S;
   private static float V;
   private static float B;
   static float zX;
   static float F;
   static float g;
   static float a;
   static float A;
   static float D;
   static float b;
   private static final float[] d;
   private static boolean C;
   static float O;
   private static boolean G;
   private static int u;
   private static float w;
   static double v;
   static double s;
   static double U;
   private static long z;
   @Nullable
   private static class_638 e;
   private static boolean W;
   static int zx;
   static final float[] c;
   @Nullable
   private static String f;
   static HazeModule t;
   private static ModuleContext p;
   private static int E;
   private static int x;
   public static int L;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;

   private HazeMirrorCapture() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      long var4 = 71700696293024L;
      long var6 = var4 ^ 25802720436040L;
      q = false;
      P = false;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         class_310 var8 = class_310.method_1551();
         M = (S > 0.0F || t.enabled()) && !var8.field_1773.method_35765();
         if (M) {
            K.set(var2).mul(var1);
            i.set(K).invert();
            float var9 = var2.m22();
            float var10 = var2.m32();
            j = var10 / (var9 - 1.0F);
            N = var10 / (var9 + 1.0F);
            class_243 var11 = var0.method_71156();
            Q = var11.field_1352;
            o = var11.field_1351;
            Z = var11.field_1350;
            h = var0.method_55437();
            n = var3;
            k = dev.purxiy.core.iris.IrisCompat.inUse();
            if (k) {
               MixinListener_Y1.wantHandMask();
            }

            N(var0, var6);
         }
      }
   }

   static void keepDepth(boolean var0) {
      long var1 = 33761901466699L;
      long var3 = var1 ^ 129010560399283L;
      if (M && !(S <= 0.0F) && !(D <= 0.001F)) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            try {
               dev.purxiy.features.haze.HazePipeline2.keepDepth(var0);
               if (var0) {
                  q = true;
               } else {
                  P = true;
               }
            } catch (Throwable var6) {
               metric("draw_failures");
               Z(var6, var3);
            }

            return;
         }
      }
   }

   public static void render() {
      long var0 = 137571042249361L;
      long var2 = var0 ^ 81531822330557L;
      long var4 = var0 ^ 25286949333353L;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         boolean var6 = M;
         M = false;
         class_310 var7 = class_310.method_1551();
         long var8 = System.nanoTime();
         float var10 = z == 0L ? 0.0F : Math.min((float)(var8 - z) / 1.0E9F, 0.1F);
         z = var8;
         class_638 var11 = var7.field_1687;
         if (var6 && var11 != null && n != null) {
            if (var11 != e) {
               e = var11;
               G = false;
            }

            float var12 = var7.method_1493() ? 0.0F : var10;
            U += (double)var12;
            f(var2, var7, var11, var10);
            u(var12);
            if (!(S <= 0.001F)) {
               try {
                  dev.purxiy.features.haze.HazePipeline2.draw(var7);
               } catch (Throwable var13) {
                  metric("draw_failures");
                  Z(var13, var4);
               }
            }
         } else {
            z = 0L;
            if (!t.enabled() || var11 == null) {
               V = 0.0F;
               S = 0.0F;
            }
         }
      }
   }

   private static void Z(Throwable var0, long var1) {
      boolean var3 = false;
      String var4 = var0.toString();
      if (true) {
         if (var4.equals(f)) {
            return;
         }

         f = var4;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy haze failed", var0);
   }

   private static void N(class_4184 var0, long var1) {
      byte var27 = 0;
      float var29 = 0.0F;
      float var34 = 0.0F;
      class_310 var4 = class_310.method_1551();
      class_638 var5 = var4.field_1687;
      byte var3 = 0;
      Object var10000 = var5;
      if (var3 == 0) {
         if (var5 == null) {
            return;
         }

         var10000 = var0.method_75756().method_75689(class_12206.field_64340, h);
      }

      float var6 = (Float)var10000 * (float) (Math.PI / 180.0);
      float var7 = (Float)var0.method_75756().method_75689(class_12206.field_64341, h) * (float) (Math.PI / 180.0);
      float var8 = class_3532.method_15362((double)var6);
      float var9 = class_3532.method_15362((double)var7);
      float var10 = smoothstep(-0.12F, 0.28F, var8);
      float var11 = smoothstep(-0.04F, 0.1F, var8);
      float var12 = smoothstep(-0.04F, 0.14F, var9) * (1.0F - var10);
      float var13 = 1.0F - smoothstep(0.06F, 0.55F, var8);
      float var14 = var5.method_8430(h);
      float var15 = var5.method_8478(h);
      float var16 = 1.0F - 0.3F * var14 - 0.2F * var15;
      float var17 = k ? 0.9F : 1.0F;
      float var38;
      int var26 = (var38 = var8 - -0.05F) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
      if (var3 == 0) {
         var26 = var26 > 0 ? 1 : 0;
      }

      int var18;
      label105: {
         label104: {
            label111: {
               var18 = var26;
               var27 = var3;
               if (var1 > 0L) {
                  if (var3 == 0) {
                     if (var18 == 0) {
                        break label111;
                     }

                     I.set(-class_3532.method_15374((double)var6), var8, 0.0F).normalize();
                  }

                  var27 = var3;
               }

               if (var1 < 1L) {
                  break label105;
               }

               if (var27 == 0) {
                  break label104;
               }
            }

            I.set(-class_3532.method_15374((double)var7), var9, 0.0F).normalize();
         }

         var27 = (byte)(var18);
      }

      y = var27 != 0 ? 1.0F : 0.0F;
      float var19 = c[3] * var16 * var17;
      float var20 = c[4] * (1.0F - 0.25F * var14);
      int var21 = 0;

      while (true) {
         if (var21 < 3) {
            short var10001 = 11415;
            long var10002 = 6168255636547210345L ^ var1;
            float var22 = d[15 + var21] * var20;
            R[var21] = var22 + (d[var21] * var19 - var22) * var10;
            m[var21] = var22 + (d[3 + var21] * var19 - var22) * var10;
            float var10003 = var22 * 1.15F;
            short var10005 = 25021;
            long var10006 = 4882936436756889927L ^ var1;
            J[var21] = var10003 + (d[6 + var21] * var19 - var22 * 1.15F) * var10;
            short var32 = 13950;
            long var36 = 1630684740854945415L ^ var1;
            float var23 = d[9 + var21];
            if (var3 != 0) {
               break;
            }

            float var24;
            label84: {
               var10001 = 23645;
               var10002 = 2544449748696956065L ^ var1;
               var24 = d[12 + var21];
               int var28 = var21;
               byte var31 = var3;
               if (var1 > 0L) {
                  if (var3 == 0) {
                     if (var21 == 0) {
                        var29 = 0.55F;
                        break label84;
                     }

                     var28 = var21;
                  }

                  var31 = 1;
               }

               var29 = var28 == var31 ? 0.62F : 0.86F;
            }

            float var25 = var29 * 0.14F;
            float var35;
            if (var18 == 0) {
               var35 = var25 * var12 * (1.0F - 0.85F * var14);
            } else {
               label74: {
                  var34 = var23;
                  if (var1 >= 1L) {
                     var10003 = (var24 - var23) * var13;
                     if (var3 != 0) {
                        break label74;
                     }

                     var34 = (var23 + var10003) * var11 * (1.0F - 0.8F * var14);
                  }

                  var10003 = k ? 0.55F : 1.0F;
               }

               var35 = var34 * var10003;
            }

            z7[var21] = var35;
            var21++;
            if (var3 == 0) {
               continue;
            }
         }

         if (var1 >= 0L) {
            l = MixinListener_Y1.skyPresence();
         }
         break;
      }
   }

   private static boolean N(int var0, class_310 var1, char var2, short var3, class_638 var4) {
      boolean var7 = false;
      if (var4.method_8597().comp_5220() != class_12326.field_64386) {
         return false;
      } else {
         class_4184 var8 = var1.field_1773.method_19418();
         if (var8.method_19334() != class_5636.field_27888) {
            return false;
         } else {
            if (var8.method_19331() instanceof class_1309 var10 && (var10.method_6059(class_1294.field_5919) || var10.method_6059(class_1294.field_38092))) {
               return false;
            }

            return true;
         }
      }
   }
   private static void f(long var0, class_310 var2, class_638 var3, float var4) {
      float var24 = 0.0F;
      long var8;
      byte var10;
      HazeModule var11;
      boolean var10000;
      label164: {
         label167: {
            long var10001 = var0 ^ 115497259848311L;
            int var5 = (int)((var0 ^ 115497259848311L) >>> 32);
            int var6 = (int)((var0 ^ 115497259848311L) << 32 >>> 48);
            int var7 = (int)(var10001 << 48 >>> 48);
            var8 = var0 ^ 106901813110776L;
            var11 = t;
            var10 = 0;
            var10000 = var11.enabled();
            if (var10 == 0) {
               if (!var10000) {
                  break label167;
               }

               var10000 = N(var5, var2, (char)var6, (short)var7, var3);
            }

            if (var10 != 0) {
               break label164;
            }

            if (var10000) {
               var10000 = ((1) != 0);
               break label164;
            }
         }

         var10000 = ((0) != 0);
      }

      label153: {
         label168: {
            label169: {
               boolean var12 = (var10000);
               var10000 = ((var10) != 0);
               if (var0 >= 0L) {
                  if (var10 == 0) {
                     if (!var12) {
                        break label169;
                     }

                     V = Math.min(1.0F, V + var4 / 3.0F);
                  }

                  var10000 = ((var10) != 0);
               }

               if (var0 < 1L) {
                  break label153;
               }

               if (!var10000) {
                  break label168;
               }
            }

            V = Math.max(0.0F, V - var4 / (var11.enabled() ? 0.35F : 2.2F));
         }

         var10000 = ((var3.method_8314(class_1944.field_9284, class_2338.method_49637(Q, o, Z))) != 0);
      }

      float var14;
      float var15;
      float var31;
      label137: {
         float var13 = (var10000 ? 1.0F : 0.0F) / 15.0F;
         var14 = C ? 1.0F - (float)Math.exp((double)(-var4) * 4.0) : 1.0F;
         var15 = C ? 1.0F - (float)Math.exp((double)(-var4) * 2.5) : 1.0F;
         float var16 = C ? 1.0F - (float)Math.exp((double)(-var4) * 1.6) : 1.0F;
         B = B + (smoothstep(0.15F, 0.7F, var13) - B) * var16;
         float var17 = V * V * (3.0F - 2.0F * V);
         if (var0 > 1L) {
            S = var17 * B;
            C = true;
            zX = zX + (var11.U.floatValue() - zX) * var14;
            F = F + (var11.Q.floatValue() - F) * var14;
            var24 = g;
            var31 = var11.s.floatValue();
            if (var10 != 0) {
               break label137;
            }

            g = var24 + (var31 - g) * var14;
            a = a + (var11.V.floatValue() - a) * var14;
            A = A + (var11.k.floatValue() - A) * var14;
         }

         var24 = D;
         var31 = var11.u.enabled() ? 1.0F : 0.0F;
      }

      D = var24 + (var31 - D) * var14;
      int var25 = 22579;
      HazeCustom var18 = dev.purxiy.features.haze.HazeCustom.byName(var11.H.get(), var11.d.argb());
      long var32 = 6579054396516884746L ^ var0;
      int[] var19 = new int[]{var18.R, var18.c, var18.r, var18.E, var18.N, var18.n};
      int var20 = 0;

      label130:
      while (true) {
         var25 = var20;
         short var33 = 22579;
         long var10002 = 6579054396516884746L ^ var0;
         int var34 = 6;

         while (true) {
            int var21;
            if (var25 < var34) {
               byte var27 = var10;
               if (var0 > 0L) {
                  if (var10 != 0) {
                     return;
                  }

                  var27 = 0;
               }

               var21 = var27;
            } else {
               b = b + (var18.L - b) * var15;
               if (var0 > 0L) {
                  N(var3, var4, var8);
                  return;
               }

               byte var28 = var10;
               if (var0 > 0L) {
                  if (var10 != 0) {
                     return;
                  }

                  var28 = 0;
               }

               var21 = var28;
            }

            while (true) {
               if (var21 < 3) {
                  var25 = var19[var20];
                  var34 = var21;
                  if (var10 != 0) {
                     break;
                  }

                  float var22 = dev.purxiy.features.haze.HazeCustom.channel(var25, var21);
                  byte var29 = var10;
                  if (var0 < 0L) {
                     if (var0 > 0L) {
                        if (var10 != 0) {
                           return;
                        }

                        var29 = 0;
                     }

                     var21 = var29;
                     continue;
                  }

                  d[var20 * 3 + var21] = d[var20 * 3 + var21] + (var22 - d[var20 * 3 + var21]) * var15;
                  var21++;
                  if (var10 == 0) {
                     continue;
                  }

                  if (var0 <= 0L) {
                     return;
                  }

                  var20++;
                  if (var10 == 0) {
                     continue label130;
                  }
               } else {
                  if (var0 <= 0L) {
                     return;
                  }

                  var20++;
                  if (var10 == 0) {
                     continue label130;
                  }
               }

               b = b + (var18.L - b) * var15;
               if (var0 > 0L) {
                  N(var3, var4, var8);
                  return;
               }

               byte var30 = var10;
               if (var0 > 0L) {
                  if (var10 != 0) {
                     return;
                  }

                  var30 = 0;
               }

               var21 = var30;
            }
         }
      }
   }
   private static void N(class_638 var0, float var1, long var2) {
      boolean var4 = false;
      if (var2 >= 1L) {
         w += var1;
      }

      label107: {
         int var10000 = u;
         if (var2 >= 1L) {
            if (--u <= 0) {
               break label107;
            }

            var10000 = ((G) ? 1 : 0);
         }

         if (var10000 != 0) {
            return;
         }
      }

      u = 4;
      float var5 = w;
      int var16 = 5663;
      w = 0.0F;
      long var10001 = 6903191057923475676L ^ var2;
      int var6 = class_3532.method_15357(Q);
      int var7 = class_3532.method_15357(Z);
      double var8 = 0.0;
      int var10 = 0;
      byte var11 = -48;

      label100:
      while (true) {
         short var24 = 31261;
         long var10002 = 2843540377590588633L ^ var2;
         int var12;
         if (var11 <= 48) {
            short var17 = 0;
            if (var2 > 0L) {
               if (false) {
                  break;
               }

               var17 = 13500;
               var10001 = 5255195235566561911L ^ var2;
               var17 = -48;
            }

            var12 = var17;
         } else {
            var16 = var10;
            if (var2 > 0L) {
               if (var10 == 0) {
                  if (!G) {
                     O = (float)o - 1.6F;
                  }

                  return;
               }
               break;
            }

            if (var2 > 0L) {
               if (var10 != 0) {
                  break;
               }

               short var20 = 13500;
               var10001 = 5255195235566561911L ^ var2;
               var16 = -48;
            }

            var12 = var16;
         }

         while (true) {
            while (true) {
               short var27 = 1791;
               var10002 = 4242623427835631672L ^ var2;
               if (var12 <= 48) {
                  int var13 = var6 + var12;
                  int var14 = var7 + var11;
                  if (var2 < 1L) {
                     break label100;
                  }

                  boolean var21 = false;
                  if (var2 > 1L) {
                     if (true) {
                        if (var0.method_8393(var13 >> 4, var14 >> 4)) {
                           var8 += (double)var0.method_8624(class_2903.field_13203, var13, var14);
                           var10++;
                        }

                        var12 += 12;
                     }

                     var21 = false;
                  }

                  if (!var21) {
                     continue;
                  }

                  var11 += 12;
                  if (var2 >= 0L) {
                     continue label100;
                  }
                  break;
               }

               var11 += 12;
               if (var2 >= 0L) {
                  continue label100;
               }
               break;
            }

            var16 = var10;
            if (var2 > 0L) {
               if (var10 == 0) {
                  if (!G) {
                     O = (float)o - 1.6F;
                  }

                  return;
               }
               break label100;
            }

            if (var2 > 0L) {
               if (var10 != 0) {
                  break label100;
               }

               short var23 = 13500;
               var10001 = 5255195235566561911L ^ var2;
               var16 = -48;
            }

            var12 = var16;
         }
      }

      float var15 = (float)(var8 / (double)var10);
      O = G ? O + (var15 - O) * (1.0F - (float)Math.exp((double)(-var5 * 0.6F))) : var15;
      G = true;
   }

   private static void u(float var0) {
      float var1 = a * 0.8F;
      double var2 = U * 0.013 + 0.9 * Math.sin(U * 0.019);
      double var4 = 0.75 + 0.25 * Math.sin(U * 0.037 + 1.3);
      v = (v + Math.cos(var2) * var4 * (double)var1 * (double)var0) % 32768.0;
      s = (s + Math.sin(var2) * var4 * (double)var1 * (double)var0) % 32768.0;
   }

   static float sigma() {
      return c[0] * (float)Math.pow((double)zX, 1.2);
   }

   static float clearRadius() {
      float var0 = 1.0F - V * V * (3.0F - 2.0F * V);
      return g + var0 * var0 * 160.0F;
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static void install(HazeModule var0, ModuleContext var1) {
      t = var0;
      p = var1;
   }

   public static void metric(String var0) {
      if (p != null) {
         p.metric(var0, var0.equals("drawn") ? (double)(++E) : (double)(++x));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      e = null;
      M = false;
      S = 0.0F;
      t = null;
      p = null;
      z = 0L;
      C = false;
   }
   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "Ié×Y\u0001~\u0006\u009aè\u009aòèª\u001aý\u000fH£\u001f=d¾¥!.øã¹\u009b\u008cj§©ë¢Ñ\u000fÜÐYÖ~ßóM`(FI\u009b\u0005\u009b\u008e,]\b\u000e´^ò:£R\u0099~·f\biÒÑ\r\u009bá,°9²°þZ8\u001f\u0017÷";
      int var12 = "Ié×Y\u0001~\u0006\u009aè\u009aòèª\u001aý\u000fH£\u001f=d¾¥!.øã¹\u009b\u008cj§©ë¢Ñ\u000fÜÐYÖ~ßóM`(FI\u009b\u0005\u009b\u008e,]\b\u000e´^ò:£R\u0099~·f\biÒÑ\r\u009bá,°9²°þZ8\u001f\u0017÷"
         .length();
      char var9 = 18;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 13;
                     case 1 -> 36;
                     case 2 -> 119;
                     case 3 -> 67;
                     case 4 -> 64;
                     case 5 -> 51;
                     default -> 74;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     ab = var13;
                     bb = new String[7];
                     long var0 = 38161407577089L;
                     long[] var6 = new long[9];
                     int var3 = 0;
                     String var4 = "\u001e \u0004·L9DÙ\u001fno\u008a\u0086b\u0001\u008fèÃFA9,õ!æ\u009fòB)¹qDµ|à{\u0080\f«Ý2Q\u001aãïäL¨{P×þ]\u001f\u009bg";
                     int var5 = "\u001e \u0004·L9DÙ\u001fno\u008a\u0086b\u0001\u008fèÃFA9,õ!æ\u009fòB)¹qDµ|à{\u0080\f«Ý2Q\u001aãïäL¨{P×þ]\u001f\u009bg"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    cb = var6;
                                    db = new Integer[9];
                                    K = new Matrix4f();
                                    i = new Matrix4f();
                                    j = 0.05F;
                                    N = 512.0F;
                                    R = new float[3];
                                    m = new float[3];
                                    J = new float[3];
                                    z7 = new float[3];
                                    I = new Vector3f(0.0F, 1.0F, 0.0F);
                                    B = 1.0F;
                                    zX = 0.45F;
                                    F = 24.0F;
                                    g = 8.0F;
                                    a = 1.0F;
                                    A = 0.6F;
                                    D = 1.0F;
                                    b = 0.55F;
                                    d = new float[18];
                                    O = 64.0F;
                                    c = new float[]{0.021F, 0.12F, 3.0F, 1.0F, 1.0F, 0.55F};
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "úá¶¸¥,W<d£Ð\u009e=Rær";
                                 var5 = "úá¶¸¥,W<d£Ð\u009e=Rær".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "%\u0085ÀAå=Q\u0093®Û+Þ¶'\r\u0015ÎýU\u0003\u000e÷i²Ê\u0002IT";
                  var12 = "%\u0085ÀAå=Q\u0093®Û+Þ¶'\r\u0015ÎýU\u0003\u000e÷i²Ê\u0002IT".length();
                  var9 = 14;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

}
