package dev.purxiy.features.shockwave;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.LoaderHost;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;

public final class ShockwaveMirrorCapture {
   static final int t;
   static final int A;
   private static final double V = 0.6;
   private static final double B = 6.0;
   private static final double s = 1.6666666666666667;
   private static final double E = 48.0;
   static final List<ShockwaveHelper_V.Inner_s> T;
   private static final ShockwaveISO88591 f;
   private static final Int2ObjectMap<ShockwaveMirrorCapture.z> I;
   @Nullable
   private static class_638 O;
   static double a;
   private static long k;
   private static boolean M;
   static final Matrix4f p;
   static final Matrix4f L;
   static float Y;
   static double r;
   static double G;
   static double j;
   @Nullable
   static GpuBufferSlice W;
   static boolean K;
   static int v;
   static int d;
   static int l;
   static final float[] i;
   static final float[] D;
   static final float[] q;
   static final float[] S;
   private static final float[] X;
   static int F;
   static int C;
   static int H;
   static int u;
   static float N;
   static float e;
   static boolean R;
   private static double b;
   private static boolean o;
   private static double m;
   private static float P;
   private static boolean w;
   private static String Z;
   static ShockwaveModule Q;
   private static ModuleContext c;
   private static int U;
   private static int x;
   private static final String[] g;
   private static final String[] h;
   private static final long[] n;
   private static final Integer[] y;

   private ShockwaveMirrorCapture() {
   }

   public static void onLand(class_1297 var0, double var1) {
      class_310 var3 = class_310.method_1551();
      if (var0 == var3.field_1724 && Q.enabled() && !var0.method_7325()) {
         land(var0.method_23317(), var0.method_23318(), var0.method_23321(), var1);
      }
   }

   public static void onStep(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (var0 == var1.field_1724 && var0.method_24828() && Q.enabled() && Q.E.enabled() && !var0.method_7325()) {
         step(var0.method_23317(), var0.method_23318(), var0.method_23321());
      }
   }

   public static void onBlast(class_243 var0, float var1) {
      long var2 = 126265755271533L;
      long var4 = var2 ^ 101063816155944L;
      long var6 = var2 ^ 18974708158291L;
      class_310 var8 = class_310.method_1551();
      ShockwaveModule var9 = Q;
      if (var9.enabled()
         && var9.q.enabled()
         && var8.field_1687 != null
         && var8.field_1724 != null
         && !(var8.field_1724.method_73189().method_1025(var0) > 2304.0)) {
         double var10 = K(var8.field_1687, var0, (double)var1 + 2.0, var4);
         if (!Double.isNaN(var10)) {
            float var12 = Math.clamp(var1 / 4.0F, 0.5F, 1.6F);
            X(
               new ShockwaveHelper_V.Inner_s(
                  var0.field_1352, var0.field_1350, var10, a, var9.N.floatValue() * (5.0F + 5.0F * var12), var9.f.floatValue() * (0.2F + 0.09F * var12), R(), 2
               ),
               var6
            );
         }
      }
   }

   static void land(double var0, double var2, double var4, double var6) {
      long var8 = 58210036226034L;
      long var10 = var8 ^ 96097633098188L;
      if (!(var6 < 0.6)) {
         ShockwaveModule var12 = Q;
         float var13 = (float)Math.clamp((var6 - 0.6) / 5.4, 0.0, 1.0);
         float var14 = var12.N.floatValue() * (3.4F + 7.0F * var13);
         float var15 = var12.f.floatValue() * (0.16F + 0.14F * var13);
         X(new ShockwaveHelper_V.Inner_s(var0, var4, var2, a, var14, var15, R(), 0), var10);
      }
   }

   static void step(double var0, double var2, double var4) {
      long var6 = 5875024227018L;
      long var8 = var6 ^ 112977226999028L;
      X(new ShockwaveHelper_V.Inner_s(var0, var4, var2, a, 1.25F, Q.f.floatValue() * 0.07F, R(), 1), var8);
   }

   public static void previewLand(class_1309 var0, double var1) {
      land(var0.method_23317(), var0.method_23318(), var0.method_23321(), var1);
   }

   public static void previewStep(class_1309 var0, double var1, double var3) {
      step(var0.method_23317() + var1, var0.method_23318(), var0.method_23321() + var3);
   }

   public static void previewBlast(class_1309 var0, double var1, double var3) {
      long var5 = 379048407224L;
      long var7 = var5 ^ 109741460913798L;
      ShockwaveModule var9 = Q;
      X(
         new ShockwaveHelper_V.Inner_s(
            var0.method_23317() + var1, var0.method_23321() + var3, var0.method_23318(), a, var9.N.floatValue() * 10.0F, var9.f.floatValue() * 0.29F, R(), 2
         ),
         var7
      );
   }

   private static void X(ShockwaveHelper_V.Inner_s var0, long var1) {
      boolean var3 = false;
      if (var1 >= 1L) {
         int var10000 = T.size();
         short var10001 = 29181;
         long var10002 = 6311401637935281170L ^ var1;
         if (var10000 >= 48) {
            T.removeFirst();
         }

         T.add(var0);
      }
   }

   private static float R() {
      return ThreadLocalRandom.current().nextFloat();
   }

   private static double K(class_638 var0, class_243 var1, double var2, long var4) {
      class_3965 var7 = var0.method_17742(
         new class_3959(var1, var1.method_1031(0.0, -var2, 0.0), class_3960.field_17558, class_242.field_1347, class_3726.method_16194())
      );
      boolean var6 = false;
      class_3965 var10000 = var7;
      boolean var10001 = var6;
      if (var4 > 0L) {
         if (!var6) {
            if (var7.method_17783() != class_240.field_1332) {
               return Double.NaN;
            }

            var10000 = var7;
         }

         var10001 = var6;
      }

      if (!var10001) {
         if (var10000.method_17780() != class_2350.field_11036) {
            return Double.NaN;
         }

         var10000 = var7;
      }

      return var10000.method_17784().field_1351;
   }

   private static void e(class_310 var0, long var1, class_638 var3) {
      label72: {
         long var4;
         long var6;
         boolean var8;
         ShockwaveModule var9;
         label71: {
            var4 = var1 ^ 63868772899008L;
            var6 = var1 ^ 52588410420390L;
            var9 = Q;
            var8 = false;
            boolean var10000 = var9.L.enabled();
            if (!var8) {
               if (var10000) {
                  break label71;
               }

               var10000 = false;
            }

            if (!var10000) {
               break label72;
            }
         }

         if (var0.field_1724 != null) {
            int var10 = 0;
            Iterator var11 = var3.method_18456().iterator();

            Int2ObjectMap var17;
            label61: {
               while (true) {
                  if (var11.hasNext()) {
                     class_742 var12 = (class_742)var11.next();
                     boolean var16 = var8;
                     if (var1 >= 1L) {
                        if (var8) {
                           break;
                        }

                        var16 = var8;
                     }

                     label55: {
                        if (!var16) {
                           if (var12 == var0.field_1724) {
                              break label55;
                           }

                           o(var6, var0.field_1724, var12, var9.E.enabled());
                        }

                        var10++;
                     }

                     if (!var8) {
                        continue;
                     }
                  }

                  var17 = I;
                  if (var8) {
                     break label61;
                  }

                  if (var1 > 0L && I.size() > var10) {
                     I.values().removeIf(var2 -> {
                        boolean var3x = false;
                        return !var2.r;
                     });
                  }
                  break;
               }

               var17 = I;
            }

            ObjectIterator var14 = var17.values().iterator();

            while (var14.hasNext()) {
               ShockwaveMirrorCapture.z var15 = (ShockwaveMirrorCapture.z)var14.next();
               var15.r = false;
               if (var8) {
                  break;
               }
            }

            return;
         }
      }

      I.clear();
   }

   private static void o(long var0, class_746 var2, class_1309 var3, boolean var4) {
      ShockwaveMirrorCapture.z var23 = null;
      ShockwaveMirrorCapture.z var21 = null;
      boolean var5 = false;
      int var10000 = 0;
      ShockwaveMirrorCapture.z var6 = (ShockwaveMirrorCapture.z)I.get(var3.method_5628());
      if (var0 >= 1L) {
         if (true) {
            ShockwaveMirrorCapture.z var19 = var6;
            if (var0 >= 1L) {
               if (var6 == null) {
                  I.put(var3.method_5628(), new ShockwaveMirrorCapture.z(var3));
                  return;
               }

               var19 = var6;
            }

            var19.r = true;
         }

         var10000 = var3.field_6012;
      }

      if (var10000 != var6.s) {
         double var11;
         label98: {
            label97: {
               double var24;
               label96: {
                  double var7;
                  boolean var13;
                  label114: {
                     var6.s = var3.field_6012;
                     var7 = var3.method_23317();
                     double var9 = var3.method_23318();
                     var11 = var3.method_23321();
                     var13 = var3.method_24828();
                     boolean var14 = var3.method_5756(var2)
                        || var3.method_7325()
                        || var3.method_5765()
                        || var3.method_5799()
                        || var3.method_6128()
                        || var3.method_5858(var2) > 2304.0;
                     int var20 = ((var13) ? 1 : 0);
                     boolean var10001 = false;
                     if (var0 >= 1L) {
                        if (true) {
                           if (!var13) {
                              var6.I = var6.X ? var9 : Math.max(var6.I, var9);
                              if (var0 < 0L) {
                                 break label97;
                              }

                              var6.O = 0.0;
                              if (true) {
                                 break label114;
                              }
                           }

                           var20 = ((var6.X) ? 1 : 0);
                        }

                        var10001 = false;
                     }

                     if (!var10001) {
                        if ((var20) != 0) {
                           double var15 = var7 - var6.k;
                           var20 = 0;
                           double var17 = var11 - var6.w;
                           if (var0 >= 1L) {
                              var6.O = var6.O + Math.sqrt(var15 * var15 + var17 * var17);
                              if (false) {
                                 return;
                              }

                              var23 = var6;
                              if (var0 <= 1L) {
                                 break label98;
                              }

                              double var25;
                              var20 = (var25 = var6.O - 1.6666666666666667) == 0.0 ? 0 : (var25 < 0.0 ? -1 : 1);
                           }

                           if (var20 > 0) {
                              var6.O--;
                              if (var0 <= 1L) {
                                 break label97;
                              }

                              if (var4 && !var14) {
                                 step(var7, var9, var11);
                              }
                           }
                           break label114;
                        }

                        var20 = ((var14) ? 1 : 0);
                     }

                     if ((var20 == 0)) {
                        land(var7, var9, var11, var6.I - var9);
                     }

                     var21 = var6;
                     var24 = 0.0;
                     if (var0 < 0L) {
                        break label96;
                     }

                     var6.O = 0.0;
                  }

                  var6.X = var13;
                  var21 = var6;
                  var24 = var7;
               }

               var21.k = var24;
            }

            var23 = var6;
         }

         var23.w = var11;
      }
   }

   public static void clear() {
      T.clear();
      I.clear();
      f.clear();
      R = false;
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      M = Q.enabled();
      if (M) {
         p.set(var2).mul(var1);
         p.invert(L);
         Y = var2.m11();
         class_243 var4 = var0.method_71156();
         r = var4.field_1352;
         G = var4.field_1351;
         j = var4.field_1350;
         W = var3;
         K = dev.purxiy.core.iris.IrisCompat.inUse();
         if (K && !T.isEmpty()) {
            MixinListener_Y1.wantHandMask();
         }
      }
   }

   public static void render(boolean var0) {
      long var1 = 52077973816275L;
      long var3 = var1 ^ 13759257016864L;
      long var5 = var1 ^ 61610061672661L;
      if (var0 == M(var5)) {
         if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
            boolean var9 = M;
            M = false;
            class_310 var10 = class_310.method_1551();
            class_638 var11 = var10.field_1687;
            if (var11 != O) {
               O = var11;
               clear();
            }

            if (var9 && var11 != null) {
               long var12 = System.nanoTime();
               float var14 = k == 0L ? 0.0F : Math.min((float)(var12 - k) / 1.0E9F, 0.1F);
               k = var12;
               if (b < 0.0 && !var10.method_1493()) {
                  a += (double)var14;
               }

               e(var10, var3, var11);
               double var15 = a;
               T.removeIf(var4 -> {
                  boolean var5x = false;
                  return !var4.alive(var15);
               });
               if (T.isEmpty()) {
                  R = false;
                  return;
               }

               f.tick(var12);

               try {
                  build(var11, var15);
                  if (R) {
                     dev.purxiy.features.shockwave.ShockwavePipeline.draw(var10);
                  }
               } catch (Throwable var19) {
                  metric("draw_failures");
                  String var18 = var19.toString();
                  if (!var18.equals(Z)) {
                     Z = var18;
                     dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy shockwave failed", var19);
                  }
               }

               return;
            }

            if (!T.isEmpty() || !I.isEmpty()) {
               clear();
            }

            k = 0L;
            return;
         }
      }
   }

   private static boolean M(long var0) {
      return dev.purxiy.loader.fabric.LoaderHost.moduleActive("cyberspace");
   }

   static void build(class_638 var0, double var1) {
      int var3 = (int)Math.floor(r);
      int var4 = (int)Math.floor(j);
      v = var3 - 32;
      d = var4 - 32;
      l = (int)Math.floor(G);

      for (int var5 = C; var5 <= u; var5++) {
         int var6 = var5 * 64;
         Arrays.fill(i, var6 + F, var6 + H + 1, Float.NaN);
         Arrays.fill(D, var6 + F, var6 + H + 1, 0.0F);
         Arrays.fill(q, var6 + F, var6 + H + 1, 0.0F);
         Arrays.fill(S, var6 + F, var6 + H + 1, 0.0F);
         Arrays.fill(X, var6 + F, var6 + H + 1, 0.0F);
      }

      C = 64;
      F = 64;
      u = -1;
      H = -1;

      for (ShockwaveHelper_V.Inner_s var27 : T) {
         float var7 = var27.extent() + 1.0F;
         int var8 = Math.max((int)Math.floor(var27.J - (double)var7) - v, 0);
         int var9 = Math.min((int)Math.floor(var27.J + (double)var7) - v, 63);
         int var10 = Math.max((int)Math.floor(var27.H - (double)var7) - d, 0);
         int var11 = Math.min((int)Math.floor(var27.H + (double)var7) - d, 63);
         if (var8 <= var9 && var10 <= var11) {
            F = Math.min(F, var8);
            C = Math.min(C, var10);
            H = Math.max(H, var9);
            u = Math.max(u, var11);

            for (int var12 = var10; var12 <= var11; var12++) {
               int var13 = d + var12;

               for (int var14 = var8; var14 <= var9; var14++) {
                  int var15 = v + var14;
                  int var16 = var12 * 64 + var14;
                  float var17 = i[var16];
                  if (Float.isNaN(var17)) {
                     var17 = f.top(var0, var15, var13, var27.o);
                     if (Float.isNaN(var17)) {
                        continue;
                     }

                     i[var16] = var17;
                  }

                  double var18 = (double)var15 + 0.5;
                  double var20 = (double)var13 + 0.5;
                  float var22 = dev.purxiy.features.shockwave.ShockwaveHelper_V.sink(var27, var18, var20, (double)var17, var1);
                  float var23 = dev.purxiy.features.shockwave.ShockwaveHelper_V.shine(var27, var18, var20, (double)var17, var1);
                  D[var16] = D[var16] + var22;
                  q[var16] = q[var16] + var23;
                  float var24 = Math.abs(var22) + var23 * 0.05F;
                  if (var24 > X[var16]) {
                     X[var16] = var24;
                     S[var16] = dev.purxiy.features.shockwave.ShockwaveHelper_V.turn(var27, var18, var20);
                  }
               }
            }
         }
      }

      N = 0.0F;
      e = 0.0F;
      R = false;
      if (H >= F) {
         for (int var26 = C; var26 <= u; var26++) {
            for (int var28 = F; var28 <= H; var28++) {
               int var29 = var26 * 64 + var28;
               float var30 = Math.clamp(D[var29], -0.25F, 0.45F);
               D[var29] = var30;
               q[var29] = Math.min(q[var29], 1.0F);
               N = Math.max(N, var30);
               e = Math.max(e, -var30);
               if (Math.abs(var30) > 0.0015F || q[var29] > 0.01F) {
                  R = true;
               }
            }
         }
      }
   }

   public static void install(ShockwaveModule var0, ModuleContext var1) {
      Q = var0;
      c = var1;
   }

   public static void metric(String var0) {
      if (c != null) {
         c.metric(var0, var0.equals("drawn") ? (double)(++U) : (double)(++x));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      clear();
      O = null;
      M = false;
      Q = null;
      c = null;
      k = 0L;
   }
   static {
      String[] var13 = new String[6];
      int var11 = 0;
      String var10 = "ª#æ]?¿!0¢ïÈ¢{\u0091bÐO/\u001a<ÀDW\r'$öUzO8Èì³\u0094~Ç\u0005¶«Ä¤\r\nÑ\u0098Ìºs÷\u0080`Ç¿";
      int var12 = "ª#æ]?¿!0¢ïÈ¢{\u0091bÐO/\u001a<ÀDW\r'$öUzO8Èì³\u0094~Ç\u0005¶«Ä¤\r\nÑ\u0098Ìºs÷\u0080`Ç¿".length();
      char var9 = 23;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label56: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var34 = var21;
               int _vf_len_1 = var10003;
               char[] var42;
               int var10004;
               if (var10003 <= 1) {
                  var42 = var21;
                  var10004 = var14;
               } else {
                  var34 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var42 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var42[var10004] = (char)(var42[var10004] ^ switch (var14 % 7) {
                     case 0 -> 108;
                     case 1 -> 79;
                     case 2 -> 22;
                     case 3 -> 115;
                     case 4 -> 116;
                     case 5 -> 116;
                     default -> 44;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var42 = var34;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var42 = var34;
                     var10004 = var14;
                  }
               }
            }

            String var49 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var49;
                  if ((var16 += var9) >= var12) {
                     g = var13;
                     h = new String[6];
                     long var0 = 106803215740915L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "ÜÔt=\\øRuo\u0092á\u0012\u0000³É·}\u001e\u0010YÕ\u008f\u0095ï";
                     int var5 = "ÜÔt=\\øRuo\u0092á\u0012\u0000³É·}\u001e\u0010YÕ\u008f\u0095ï".length();
                     int var2 = 0;

                     do {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var28 = var3++;
                        long var51 = (
                              ((long)var7[0] & 255L) << 56
                                 | ((long)var7[1] & 255L) << 48
                                 | ((long)var7[2] & 255L) << 40
                                 | ((long)var7[3] & 255L) << 32
                                 | ((long)var7[4] & 255L) << 24
                                 | ((long)var7[5] & 255L) << 16
                                 | ((long)var7[6] & 255L) << 8
                                 | (long)var7[7] & 255L
                           )
                           ^ var0;
                        byte var50 = -1;
                        var6[var28] = var51;
                     } while (var2 < var5);

                     n = var6;
                     y = new Integer[3];
                     short var18 = 13845;
                     A = 64;
                     short var19 = 11686;
                     t = 48;
                     T = new ArrayList<>();
                     f = new ShockwaveISO88591();
                     I = new Int2ObjectOpenHashMap();
                     p = new Matrix4f();
                     L = new Matrix4f();
                     i = new float[4096];
                     D = new float[4096];
                     q = new float[4096];
                     S = new float[4096];
                     X = new float[4096];
                     F = 64;
                     C = 64;
                     H = -1;
                     u = -1;
                     Arrays.fill(i, Float.NaN);
                     b = -1.0;
                     P = 3.0F;
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var49;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "uÞ\u0087w\u0015º¯êÖ¹y\u008a½M\u001f\u0007I´]xp3¡g\u009e\nÒ6^Pûëy\u0083_R®¸\u009dv\u001d\u0091Âñ³ ";
                  var12 = "uÞ\u0087w\u0015º¯êÖ¹y\u008a½M\u001f\u0007I´]xp3¡g\u009e\nÒ6^Pûëy\u0083_R®¸\u009dv\u001d\u0091Âñ³ ".length();
                  var9 = 14;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

   private static final class z {
      double k;
      double w;
      double I;
      double O;
      boolean X;
      int s;
      boolean r = true;

      z(class_1309 var1) {
         this.k = var1.method_23317();
         this.w = var1.method_23321();
         this.I = var1.method_23318();
         this.X = var1.method_24828();
         this.s = var1.field_6012;
      }
   }
}
