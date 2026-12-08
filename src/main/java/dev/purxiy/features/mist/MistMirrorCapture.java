package dev.purxiy.features.mist;

import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import net.minecraft.class_12206;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_2874.class_12326;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class MistMirrorCapture {
   private static final float N = 420.0F;
   private static final float j = 3.2F;
   private static final float e = 2.2F;
   static final Matrix4f o;
   static final Matrix4f A;
   static double y;
   static double f;
   static double H;
   static float X;
   static float D;
   static float n;
   private static boolean x;
   static boolean t;
   static boolean U;
   static boolean W;
   static final MistISO885912 v;
   static final MistISO88591 O;
   static final Vector3f i;
   static final float[] Y;
   static final float[] a;
   static final float[] K;
   static float C;
   static float J;
   static float h;
   private static float z;
   static float Q;
   static float s;
   static float c;
   static float V;
   static float S;
   static float q;
   static float G;
   private static final float[] T;
   private static boolean u;
   static double l;
   static double B;
   static double L;
   static double w;
   private static long F;
   @Nullable
   private static class_638 p;
   private static boolean M;
   static int R;
   static final float[] b;
   @Nullable
   private static String E;
   static MistModule m;
   private static ModuleContext k;
   private static int g;
   private static int Z;
   public static boolean P;
   private static final String[] d;
   private static final String[] r;
   private static final long[] I;
   private static final Integer[] ab;

   private MistMirrorCapture() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      long var3 = 79377776194864L;
      long var5 = var3 ^ 35792074431805L;
      W = false;
      U = false;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         class_310 var7 = class_310.method_1551();
         x = (h > 0.0F || m.enabled()) && !var7.field_1773.method_35765();
         if (x) {
            o.set(var2).mul(var1);
            A.set(o).invert();
            float var8 = var2.m22();
            float var9 = var2.m32();
            X = var9 / (var8 - 1.0F);
            D = var9 / (var8 + 1.0F);
            class_243 var10 = var0.method_71156();
            y = var10.field_1352;
            f = var10.field_1351;
            H = var10.field_1350;
            n = var0.method_55437();
            t = dev.purxiy.core.iris.IrisCompat.inUse();
            if (t) {
               MixinListener_Y1.wantHandMask();
            }

            e(var5, var0);
         }
      }
   }

   static void keepDepth(boolean var0) {
      long var1 = 81584196947852L;
      long var3 = var1 ^ 5399358932420L;
      if (x && !(h <= 0.0F) && !(G <= 0.001F)) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            try {
               dev.purxiy.features.mist.MistPipeline.keepDepth(var0);
               if (var0) {
                  W = true;
               } else {
                  U = true;
               }
            } catch (Throwable var6) {
               metric("draw_failures");
               i(var6, var3);
            }

            return;
         }
      }
   }

   public static void render() {
      long var0 = 85555118119669L;
      long var2 = var0 ^ 3391776854205L;
      long var4 = var0 ^ 122428023674240L;
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         boolean var6 = x;
         x = false;
         class_310 var7 = class_310.method_1551();
         long var8 = System.nanoTime();
         float var10 = F == 0L ? 0.0F : Math.min((float)(var8 - F) / 1.0E9F, 0.1F);
         F = var8;
         class_638 var11 = var7.field_1687;
         if (var6 && var11 != null) {
            if (var11 != p) {
               p = var11;
               v.forget();
               O.forget();
            }

            float var12 = var7.method_1493() ? 0.0F : var10;
            w += (double)var12;
            d(var7, var11, var10, var4);
            L(var12);
            if (!(h <= 0.001F)) {
               try {
                  v.update(var11, y, f, H, var10);
                  if (q > 0.001F) {
                     O.update(var11, y, f, H, var10);
                  }

                  dev.purxiy.features.mist.MistPipeline.draw(var7);
               } catch (Throwable var13) {
                  metric("draw_failures");
                  i(var13, var2);
               }
            }
         } else {
            F = 0L;
            if (!m.enabled() || var11 == null) {
               z = 0.0F;
               h = 0.0F;
            }
         }
      }
   }

   private static void i(Throwable var0, long var1) {
      boolean var3 = false;
      String var4 = var0.toString();
      if (true) {
         if (var4.equals(E)) {
            return;
         }

         E = var4;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy mist failed", var0);
   }

   private static void e(long var0, class_4184 var2) {
      byte var36 = 0;
      float var38 = 0.0F;
      float var55 = 0.0F;
      float var40 = 0.0F;
      float var56 = 0.0F;
      class_310 var4 = class_310.method_1551();
      class_638 var5 = var4.field_1687;
      byte var3 = 0;
      Object var10000 = var5;
      if (var3 == 0) {
         if (var5 == null) {
            return;
         }

         var10000 = var2.method_75756().method_75689(class_12206.field_64340, n);
      }

      float var6 = (Float)var10000 * (float) (Math.PI / 180.0);
      float var7 = (Float)var2.method_75756().method_75689(class_12206.field_64341, n) * (float) (Math.PI / 180.0);
      float var8 = class_3532.method_15362((double)var6);
      float var9 = class_3532.method_15362((double)var7);
      float var10 = smoothstep(-0.1F, 0.3F, var8);
      float var11 = smoothstep(-0.04F, 0.1F, var8);
      float var12 = smoothstep(-0.04F, 0.14F, var9) * (1.0F - var10);
      float var13 = 1.0F - smoothstep(0.06F, 0.55F, var8);
      float var14 = var5.method_8430(n);
      float var15 = var5.method_8478(n);
      float var16 = 1.0F - 0.38F * var14 - 0.22F * var15;
      int var17 = (Integer)var2.method_75756().method_75689(class_12206.field_63742, n);
      var17 = MixinListener_Y1.fogColor(var5, var17);
      short var10001 = 30665;
      long var10002 = 7261775157866608454L ^ var0;
      int var33 = var17 >> 16;
      var10001 = 28203;
      var10002 = 237058241118678688L ^ var0;
      float var18 = (float)(var33 & 0xFF) / 255.0F;
      var10001 = 19106;
      var10002 = 1436385504963594795L ^ var0;
      int var34 = var17 >> 8;
      var10001 = 4166;
      var10002 = 8068275825235579083L ^ var0;
      float var19 = (float)(var34 & 0xFF) / 255.0F;
      var10001 = 4166;
      var10002 = 8068275825235579083L ^ var0;
      float var20 = (float)(var17 & 0xFF) / 255.0F;
      float var21 = Math.max(0.2126F * var18 + 0.7152F * var19 + 0.0722F * var20, 0.02F);
      float var62;
      int var35 = (var62 = var8 - -0.05F) == 0.0F ? 0 : (var62 < 0.0F ? -1 : 1);
      if (var3 == 0) {
         var35 = var35 > 0 ? 1 : 0;
      }

      int var22;
      label119: {
         label118: {
            label125: {
               var22 = var35;
               var36 = var3;
               if (var0 > 1L) {
                  if (var3 == 0) {
                     if (var22 == 0) {
                        break label125;
                     }

                     i.set(-class_3532.method_15374((double)var6), var8, 0.0F).normalize();
                  }

                  var36 = var3;
               }

               if (var0 < 1L) {
                  break label119;
               }

               if (var36 == 0) {
                  break label118;
               }
            }

            i.set(-class_3532.method_15374((double)var7), var9, 0.0F).normalize();
         }

         var36 = 0;
      }

      int var23 = var36;

      while (var23 < 3) {
         float var25;
         float var26;
         float var28;
         label100: {
            float var24 = T[var23];
            var25 = T[3 + var23];
            var10001 = 18963;
            var10002 = 4056063293601483423L ^ var0;
            var26 = T[6 + var23];
            var10001 = 4995;
            var10002 = 8987961587256808205L ^ var0;
            float var27 = T[9 + var23];
            var28 = var27 + (var24 - var27) * var10;
            int var37 = var23;
            byte var47 = var3;
            if (var0 >= 0L) {
               if (var3 == 0) {
                  if (var23 == 0) {
                     var38 = var18;
                     break label100;
                  }

                  var37 = var23;
               }

               var47 = 1;
            }

            var38 = var37 == var47 ? var19 : var20;
         }

         float var10003;
         label92: {
            float var29 = var38 / var21;
            var28 *= 1.0F + (Math.clamp(var29, 0.6F, 1.5F) - 1.0F) * 0.15F * var10;
            var55 = var28;
            if (var0 >= 0L) {
               var10003 = 0.55F + 0.45F * var16;
               if (var3 != 0) {
                  break label92;
               }

               var55 = var28 * var10003 * b[0];
            }

            var10003 = t ? 0.9F : 1.0F;
         }

         label86: {
            Y[var23] = var55 * var10003;
            int var39 = var23;
            byte var48 = var3;
            if (var0 > 1L) {
               if (var3 == 0) {
                  if (var23 == 0) {
                     var40 = 0.55F;
                     break label86;
                  }

                  var39 = var23;
               }

               var48 = 1;
            }

            var40 = var39 == var48 ? 0.62F : 0.86F;
         }

         float var30 = var40 * 0.16F;
         float var57;
         if (var22 != 0) {
            label76: {
               var56 = (var25 + (var26 - var25) * var13) * var11;
               var10003 = 1.0F;
               if (var0 >= 0L) {
                  var10003 = 1.0F - 0.78F * var14;
                  if (var3 != 0) {
                     break label76;
                  }

                  var56 *= var10003;
                  var10003 = b[1];
               }

               var56 *= var10003;
               var10003 = t ? 0.7F : 1.0F;
            }

            var57 = var56 * var10003;
         } else {
            var57 = var30 * var12 * (1.0F - 0.85F * var14);
         }

         a[var23] = var57;
         short var10004 = 27436;
         long var10005 = 4084170962419723174L ^ var0;
         var10003 = T[12 + var23];
         short var61 = 19982;
         long var10006 = 5462480497945054854L ^ var0;
         K[var23] = var10003 * b[8] * (1.0F - 0.65F * var10);
         var23++;
         if (var3 != 0) {
            break;
         }
      }
   }

   private static boolean M(class_310 var0, class_638 var1, long var2) {
      boolean var4 = false;
      if (var1.method_8597().comp_5220() != class_12326.field_64386) {
         return false;
      } else {
         class_4184 var5 = var0.field_1773.method_19418();
         if (var5.method_19334() != class_5636.field_27888) {
            return false;
         } else {
            if (var5.method_19331() instanceof class_1309 var7 && (var7.method_6059(class_1294.field_5919) || var7.method_6059(class_1294.field_38092))) {
               return false;
            }

            return true;
         }
      }
   }

   private static void d(class_310 var0, class_638 var1, float var2, long var3) {
      float var18 = 0.0F;
      float var20 = 0.0F;
      byte var7;
      MistModule var8;
      boolean var10000;
      label129: {
         label132: {
            long var5 = var3 ^ 11694410625216L;
            var8 = m;
            var7 = 0;
            var10000 = var8.enabled();
            if (var7 == 0) {
               if (!var10000) {
                  break label132;
               }

               var10000 = M(var0, var1, var5);
            }

            if (var7 != 0) {
               break label129;
            }

            if (var10000) {
               var10000 = ((1) != 0);
               break label129;
            }
         }

         var10000 = ((0) != 0);
      }

      label133: {
         label117: {
            boolean var9 = (var10000);
            var10000 = ((var7) != 0);
            if (var3 >= 1L) {
               if (var7 == 0) {
                  if (!var9) {
                     break label117;
                  }

                  z = Math.min(1.0F, z + var2 / 3.2F);
               }

               var10000 = ((var7) != 0);
            }

            if (!var10000) {
               break label133;
            }
         }

         z = Math.max(0.0F, z - var2 / (var8.enabled() ? 0.35F : 2.2F));
      }

      var18 = z;
      label107:
      if (var3 >= 1L) {
         float var19 = z * z;
         float var10001 = 3.0F;
         if (var7 == 0) {
            var10001 = 3.0F - 2.0F * z;
            if (var3 > 1L) {
               h = var19 * var10001;
               if (!u) {
                  var18 = 1.0F;
                  break label107;
               }

               var19 = 1.0F;
               var10001 = -var2;
            }

            var10001 = (float)Math.exp((double)var10001 * 4.0);
         }

         var18 = var19 - var10001;
      }

      float var10;
      float var11;
      float var24;
      label97: {
         var10 = var18;
         var11 = u ? 1.0F - (float)Math.exp((double)(-var2) * 2.5) : 1.0F;
         u = true;
         Q = Q + (var8.U.floatValue() - Q) * var10;
         var20 = s;
         if (var3 > 1L) {
            var24 = var8.l.floatValue() - s;
            if (var7 != 0) {
               break label97;
            }

            s = var20 + var24 * var10;
            c = c + (var8.E.floatValue() - c) * var10;
            V = V + (var8.H.floatValue() - V) * var10;
            S = S + (var8.I.floatValue() - S) * var10;
            q = q + (var8.Y.floatValue() - q) * var10;
            var20 = G;
         }

         var24 = var8.e.enabled() ? 1.0F : 0.0F;
      }

      G = var20 + (var24 - G) * var10;
      MistHelper_R var12 = dev.purxiy.features.mist.MistHelper_R.byName(var8.P.get());
      int[] var13 = new int[]{var12.N, var12.h, var12.I, var12.U, var12.p};
      int var14 = 0;

      while (true) {
         if (var14 < 5) {
            var10000 = ((var7) != 0);
            if (var3 >= 1L) {
               if (var7 != 0) {
                  break;
               }

               var10000 = (((byte)0) != 0);
            }

            int var15 = ((var10000) ? 1 : 0);

            label85: {
               while (true) {
                  if (var15 < 3) {
                     var10000 = ((var13[var14]) != 0);
                     if (var3 <= 0L) {
                        break label85;
                     }

                     float var16 = dev.purxiy.features.mist.MistHelper_R.channel(var10000 ? 1 : 0, var15);
                     if (var7 != 0) {
                        break;
                     }

                     T[var14 * 3 + var15] = T[var14 * 3 + var15] + (var16 - T[var14 * 3 + var15]) * var11;
                     var15++;
                     if (var7 == 0) {
                        continue;
                     }
                  }

                  if (var3 >= 0L) {
                     var14++;
                  }
                  break;
               }

               var10000 = ((var7) != 0);
            }

            if (!var10000) {
               continue;
            }
         }

         if (var3 > 0L) {
            C = S * (t ? 0.5F : 1.0F);
            J = S;
         }
         break;
      }
   }

   private static void L(float var0) {
      float var1 = V * 0.55F;
      double var2 = w * 0.011 + 0.8 * Math.sin(w * 0.017);
      double var4 = 0.75 + 0.25 * Math.sin(w * 0.041 + 1.7);
      l = (l + Math.cos(var2) * var4 * (double)var1 * (double)var0) % 8192.0;
      B = (B + Math.sin(var2) * var4 * (double)var1 * (double)var0) % 8192.0;
      L = (L + 0.03 * (double)V * (double)var0) % 256.0;
   }

   static float sigma() {
      return b[4] * Q * (0.4F + 0.6F * Q);
   }

   static float clearRadius() {
      float var0 = 1.0F - h;
      return c + var0 * var0 * 140.0F;
   }

   static float skyReach() {
      return 420.0F;
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static void install(MistModule var0, ModuleContext var1) {
      m = var0;
      k = var1;
   }

   public static void metric(String var0) {
      if (k != null) {
         k.metric(var0, var0.equals("drawn") ? (double)(++g) : (double)(++Z));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      v.forget();
      O.forget();
      p = null;
      x = false;
      h = 0.0F;
      m = null;
      k = null;
      F = 0L;
      u = false;
   }
   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "~.\u008d¢ñ\u000bïäMf\u0016 -\u001f\u0095f¶\u000eÜ \u0001\u001fz\u0019\u001fÆ.z÷$O4óLúhö\u0015\tèÄÚÿë±\u0012\t\"ÂË_×\u008b\u0087\u00ad\u0088©~\t\u008e¤a~\u0085\u0005á2~!¾\u000e1\u0012_Xêåö¥¦\u0000ÁY\u0010\u0091";
      int var12 = "~.\u008d¢ñ\u000bïäMf\u0016 -\u001f\u0095f¶\u000eÜ \u0001\u001fz\u0019\u001fÆ.z÷$O4óLúhö\u0015\tèÄÚÿë±\u0012\t\"ÂË_×\u008b\u0087\u00ad\u0088©~\t\u008e¤a~\u0085\u0005á2~!¾\u000e1\u0012_Xêåö¥¦\u0000ÁY\u0010\u0091"
         .length();
      char var9 = '\r';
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
                     case 0 -> 78;
                     case 1 -> 89;
                     case 2 -> 2;
                     case 3 -> 7;
                     case 4 -> 18;
                     case 5 -> 64;
                     default -> 70;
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
                     d = var13;
                     r = new String[7];
                     long var0 = 45694641482711L;
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "À2ÌZd\u0010\u0093î\u001e5\u0005-¬\u0087ICöU`\\æ|t\u008c]\u001c²\u0085\u008aU\u0010Þ{\u0012 QRùIùs/&k½\u009aÍT";
                     int var5 = "À2ÌZd\u0010\u0093î\u001e5\u0005-¬\u0087ICöU`\\æ|t\u008c]\u001c²\u0085\u008aU\u0010Þ{\u0012 QRùIùs/&k½\u009aÍT".length();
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
                                    I = var6;
                                    ab = new Integer[8];
                                    o = new Matrix4f();
                                    A = new Matrix4f();
                                    X = 0.05F;
                                    D = 512.0F;
                                    v = new MistISO885912();
                                    O = new MistISO88591();
                                    i = new Vector3f(0.0F, 1.0F, 0.0F);
                                    Y = new float[3];
                                    a = new float[3];
                                    K = new float[3];
                                    Q = 0.5F;
                                    s = 10.0F;
                                    c = 6.0F;
                                    V = 1.0F;
                                    S = 0.6F;
                                    q = 0.7F;
                                    G = 1.0F;
                                    T = new float[15];
                                    b = new float[]{0.72F, 0.34F, 0.22F, 4.0F, 0.075F, 1.5F, 1.0F, 0.22F, 10.0F};
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "V\n\u001d¨)ìm\u0085È çî\rçhp";
                                 var5 = "V\n\u001d¨)ìm\u0085È çî\rçhp".length();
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

                  var10 = "Ö¥\u0098ÓS%»!ÇÞG7\u0007\u000eæ¤¥\u008eµ?\u001dþÛkn4å<";
                  var12 = "Ö¥\u0098ÓS%»!ÇÞG7\u0007\u000eæ¤¥\u008eµ?\u001dþÛkn4å<".length();
                  var9 = '\r';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

}
