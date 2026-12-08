package dev.purxiy.features.bokeh;

import dev.purxiy.core.iris.IrisCompat;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import javax.annotation.Nullable;

public final class BokehMirrorCapture {
   private static final double C = 96.0;
   private static final float e = 0.016F;
   static final Matrix4f r;
   static final Vector3f O;
   private static final Vector3f s;
   private static final Vector3f o;
   static float l;
   private static double w;
   private static double Q;
   private static double J;
   private static boolean G;
   private static boolean W;
   @Nullable
   private static class_1297 U;
   private static float u;
   private static boolean A;
   static boolean z;
   private static final BokehHelper_X f;
   static float x;
   static float D;
   static float d;
   static float T;
   static float p;
   static float R;
   static float L;
   static float h;
   static float b;
   static int Z;
   static int i;
   static float E;
   static float q;
   static float B;
   static double k;
   private static long a;
   private static boolean g;
   private static float j;
   private static boolean P;
   static int X;
   @Nullable
   private static String n;
   private static final float[] F;
   static BokehModule M;
   private static ModuleContext V;
   private static int m;
   private static int c;
   public static int K;
   private static final String[] t;
   private static final String[] v;

   private BokehMirrorCapture() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("mirror-capture")) {
         A = x > 0.0F || M.enabled();
         if (A) {
            Matrix4f var5 = new Matrix4f(var2).mul(var1);
            var5.invert(r);
            Vector3fc var6 = var0.method_19335();
            O.set(var6).normalize();
            s.set(var0.method_35689()).normalize();
            o.set(var0.method_19336()).normalize();
            l = var2.m11();
            class_243 var7 = var0.method_71156();
            w = var7.field_1352;
            Q = var7.field_1351;
            J = var7.field_1350;
            G = var0.method_19333();
            U = var0.method_19331();
            W = var0.method_19334() != class_5636.field_27888;
            u = var0.method_55437();
            z = dev.purxiy.core.iris.IrisCompat.inUse();
            if (z) {
               MixinListener_Y1.wantHandMask();
            }
         }
      }
   }

   public static void render() {
      long var0 = 18845188650915L;
      long var2 = var0 ^ 66394574836673L;
      long var4 = var0 ^ 331892621796L;
      boolean var6 = A;
      A = false;
      class_310 var7 = class_310.method_1551();
      long var8 = System.nanoTime();
      float var10 = a == 0L ? 0.0F : Math.min((float)(var8 - a) / 1.0E9F, 0.1F);
      a = var8;
      class_638 var11 = var7.field_1687;
      if (var6 && var11 != null) {
         k += (double)var10;
         m(var7, var11, var2, var10);
         N(var4, var10);
         if (!(x <= 0.001F)) {
            try {
               dev.purxiy.features.bokeh.BokehPipeline.draw(var7);
            } catch (Throwable var14) {
               metric("draw_failures");
               String var13 = var14.toString();
               if (!var13.equals(n)) {
                  n = var13;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy bokeh failed", var14);
               }
            }
         }
      } else {
         a = 0L;
         if (!M.enabled()) {
            x = 0.0F;
         }
      }
   }

   private static void m(class_310 var0, class_638 var1, long var2, float var4) {
      boolean var7;
      BokehModule var8;
      float var9;
      label45: {
         long var5;
         label44: {
            BokehModule var11;
            label48: {
               var5 = var2 ^ 132118779182538L;
               var8 = M;
               var7 = false;
               float var14;
               int var10000 = (var14 = j - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
               if (!var7) {
                  if (var10000 > 0) {
                     var9 = dev.purxiy.features.bokeh.BokehHelper_X.dioptre(j);
                     q = j;
                     if (!var7) {
                        break label45;
                     }
                  }

                  var11 = var8;
                  if (var7) {
                     break label48;
                  }

                  var10000 = ((var8.T.is("Distance")) ? 1 : 0);
               }

               if (var10000 == 0) {
                  break label44;
               }

               var11 = var8;
            }

            var9 = dev.purxiy.features.bokeh.BokehHelper_X.dioptre(var11.y.floatValue());
            q = var8.y.floatValue();
            if (!var7) {
               break label45;
            }
         }

         q = d(var5, var1);
         var9 = dev.purxiy.features.bokeh.BokehHelper_X.dioptre(q);
      }

      float var12 = x;
      if (!var7) {
         if (x <= 0.0F) {
            B = f.snap(var9);
            if (!var7) {
               return;
            }
         }

         var12 = var8.E.floatValue();
      }

      float var10 = var12;
      int var13 = -231338550 + -((char)-31010);
      B = f.update(var9, var8.T.is("Auto") ? var10 : 1.0F, var4);
   }
   private static float d(long var0, class_638 var2) {
      float var20 = 0.0F;
      class_1297 var8;
      class_1297 var10000;
      label109: {
         long var3 = var0 ^ 125989375445212L;
         long var5 = var0 ^ 112200120710067L;
         var8 = U;
         byte var7 = 0;
         if (G) {
            var10000 = var8;
            if (var7 != 0) {
               break label109;
            }

            if (var8 != null) {
               var10000 = var8;
               break label109;
            }
         }

         class_243 var9 = new class_243(w, Q, J);
         float var10 = C(var3, var2, var9, var8);
         float var25;
         int var18 = (var25 = var10 - (Float.POSITIVE_INFINITY)) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
         if (var7 == 0) {
            if (var18 < 0) {
               return var10;
            }

            var18 = 0;
         }

         int var11 = var18;

         while (true) {
            label98:
            if (var11 < 5) {
               int var19 = var11;
               byte var10001 = var7;
               if (var0 >= 1L) {
                  if (var7 == 0) {
                     if (var11 == 1) {
                        var20 = 0.016F;
                        break label98;
                     }

                     var19 = var11;
                  }

                  var10001 = 2;
               }

               var20 = var19 == var10001 ? -0.016F : 0.0F;
            } else {
               if (var0 > 1L) {
                  float var17 = dev.purxiy.features.bokeh.BokehHelper_X.median(F);
                  float var23 = var17;
                  if (var7 == 0) {
                     if (var17 <= 0.0F) {
                        return Float.POSITIVE_INFINITY;
                     }

                     var23 = 1.0F;
                  }

                  return var23 / var17;
               }

               var20 = 0.0F;
            }

            while (true) {
               float var12 = var20;
               float var13 = var0 > 0L
                  ? (var7 == 0 ? (var11 == 3 ? 0.016F : (var11 == 4 ? -0.016F : 0.0F)) : (var11 == 4 ? -0.016F : 0.0F))
                  : (var11 == var7 ? -0.016F : 0.0F);
               class_243 var14 = new class_243(
                     (double)(O.x + s.x * var12 + o.x * var13), (double)(O.y + s.y * var12 + o.y * var13), (double)(O.z + s.z * var12 + o.z * var13)
                  )
                  .method_1029();
               F[var11] = dev.purxiy.features.bokeh.BokehHelper_X.dioptre(s(var5, var2, var9, var14, var8));
               var11++;
               if (var7 == 0) {
                  break;
               }

               if (var0 > 1L) {
                  float var16 = dev.purxiy.features.bokeh.BokehHelper_X.median(F);
                  float var21 = var16;
                  if (var7 == 0) {
                     if (var16 <= 0.0F) {
                        return Float.POSITIVE_INFINITY;
                     }

                     var21 = 1.0F;
                  }

                  return var21 / var16;
               }

               var20 = 0.0F;
            }
         }
      }

      class_243 var15 = var10000.method_30950(u).method_1031(0.0, (double)var8.method_17682() * 0.6, 0.0);
      return (float)Math.max(f(var15), 0.3F);
   }

   private static float s(long var0, class_638 var2, class_243 var3, @Nullable class_243 var4, class_1297 var5) {
      class_243 var7 = var3.method_1019(var4.method_1021(96.0));
      boolean var6 = false;
      class_242 var8 = W ? class_242.field_1348 : class_242.field_1347;
      class_3965 var9 = var5 != null
         ? var2.method_17742(new class_3959(var3, var7, class_3960.field_17559, var8, var5))
         : var2.method_17742(new class_3959(var3, var7, class_3960.field_17559, var8, class_3726.method_16194()));
      class_3965 var10000 = var9;
      if (!var6) {
         if (var9.method_17783() != class_240.field_1332) {
            return Float.POSITIVE_INFINITY;
         }

         var10000 = var9;
      }

      return (float)Math.max(f(var10000.method_17784()), 0.3F);
   }

   private static float C(long var0, class_638 var2, @Nullable class_243 var3, class_1297 var4) {
      boolean var3x = false;
      long var5;
      long var7;
      boolean var9;
      class_243 var12;
      class_243 var13;
      class_238 var14;
      class_1297 var24;
      label78: {
         var5 = var0 ^ 51723009518898L;
         var7 = var0 ^ 22666953014127L;
         double var10 = 64.0;
         var12 = new class_243((double)O.x, (double)O.y, (double)O.z);
         var13 = var3.method_1019(var12.method_1021(var10));
         var9 = false;
         var14 = new class_238(var3, var13).method_1014(1.0);
         var24 = var4;
         if (!var9) {
            if (var4 == null) {
               var24 = null;
               break label78;
            }

            var24 = var4;
         }

         var24 = var24.method_5668();
      }

      class_1297 var15 = var24;
      List var16 = var2.method_8333(var4, var14, var3e -> {
         boolean var4x = false;
         class_1297 var10000x = var3e;
         boolean var10001x = false;
         if (var5 > 1L) {
            if (true) {
               if (var3e.method_7325()) {
                  return false;
               }

               var10000x = var3e;
            }

            var10001x = false;
         }

         if (var5 >= 1L) {
            if (!var10001x) {
               if (!var10000x.method_5863()) {
                  return false;
               }

               var10000x = var3e;
            }

            var10001x = false;
         }

         label56: {
            label55:
            if (!var10001x) {
               if (var10000x.method_5767()) {
                  var10000x = var3e;
                  var10001x = false;
                  if (var5 <= 0L) {
                     break label56;
                  }

                  if (false) {
                     break label55;
                  }

                  if (!var3e.method_5851()) {
                     return false;
                  }
               }

               var10000x = var15;
            }

            var10001x = false;
         }

         if (!var10001x) {
            if (var10000x == null) {
               return true;
            }

            var10000x = var3e.method_5668();
         }

         return var10000x != var15;
      });
      double var17 = Double.POSITIVE_INFINITY;
      Iterator var19 = var16.iterator();

      label71:
      while (true) {
         boolean var25 = var19.hasNext();

         while (var25) {
            class_1297 var20 = (class_1297)var19.next();
            if (var9) {
               break label71;
            }

            class_238 var21 = var20.method_5829().method_1014(Math.max((double)var20.method_5871(), 0.05));
            class_238 var26 = var21;
            if (!var9) {
               label83: {
                  var25 = var21.method_1006(var3);
                  if (var0 >= 0L) {
                     if (!var25) {
                        break label83;
                     }

                     var25 = var9;
                  }

                  if (var0 <= 1L) {
                     continue;
                  }

                  if (!var25) {
                     continue label71;
                  }
               }

               var26 = var21;
            }

            Optional var22 = var26.method_992(var3, var13);
            boolean var27 = var22.isPresent();
            if (var0 >= 1L) {
               if (var27) {
                  var17 = Math.min(var17, f((class_243)var22.get()));
               }

               var27 = var9;
            }

            if (!var27) {
               continue label71;
            }
            break;
         }

         if (var0 >= 0L && var17 == Double.POSITIVE_INFINITY) {
            return Float.POSITIVE_INFINITY;
         }
         break;
      }

      float var23 = s(var7, var2, var3, var12, var4);
      double var28 = var17;
      if (!var9) {
         double var10001 = (double)var23;
         if (var0 > 1L) {
            if (!(var17 < var10001)) {
               return Float.POSITIVE_INFINITY;
            }

            var28 = var17;
            var10001 = 0.3F;
         }

         var28 = Math.max(var28, var10001);
      }

      return (float)var28;
   }

   private static double f(class_243 var0) {
      return (var0.field_1352 - w) * (double)O.x + (var0.field_1351 - Q) * (double)O.y + (var0.field_1350 - J) * (double)O.z;
   }

   private static void N(long var0, float var2) {
      boolean var3;
      BokehModule var4;
      float var5;
      float var9;
      label90: {
         var4 = M;
         var3 = false;
         var5 = g ? 1.0F - (float)Math.exp((double)(-var2) * 6.0) : 1.0F;
         g = true;
         float var6 = var4.enabled() ? 1.0F : 0.0F;
         float var7 = var2 / 0.75F;
         var9 = var6;
         if (!var3) {
            if (var6 > x) {
               var9 = Math.min(var6, x + var7);
               break label90;
            }

            var9 = var6;
         }

         var9 = Math.max(var9, x - var7);
      }

      x = var9;
      var9 = D;
      float var10001 = (var4.T.is("Tilt-shift") ? 1.0F : 0.0F) - D;
      if (!var3) {
         D = var9 + var10001 * var5;
         var9 = d;
         var10001 = var4.T.is("Distance") ? 1.0F : 0.0F;
      }

      label83: {
         label82: {
            d = var9 + (var10001 - d) * var5;
            var9 = T;
            Object var15 = var4.T;
            if (!var3) {
               if (!var4.T.is(a(91093650 + 23090, 91093650 + 14194, (int)var0))) {
                  break label82;
               }

               var15 = var4.D.get();
            }

            if ((Boolean)var15) {
               var10001 = 1.0F;
               break label83;
            }
         }

         var10001 = 0.0F;
      }

      T = var9 + (var10001 - T) * var5;
      p = p + (var4.K.floatValue() - p) * var5;
      R = R + (var4.h.floatValue() - R) * var5;
      var9 = L;
      var10001 = var4.b.floatValue() - L;
      if (!var3) {
         L = var9 + var10001 * var5;
         var9 = h;
         var10001 = var4.Q.get() ? 1.0F : 0.0F;
      }

      h = var9 + (var10001 - h) * var5;
      b = b + (var4.L.floatValue() - b) * var5;
      int var8 = Math.clamp((long)var4.t.index(), 0, dev.purxiy.features.bokeh.BokehMode.values().length - 1);
      if (!var3) {
         if (var8 != i) {
            float var21;
            int var13 = (var21 = E - 0.5F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
            if (!var3) {
               var13 = var13 < 0 ? Z : i;
            }

            Z = var13;
            i = var8;
            E = Z == i ? 1.0F : 0.0F;
         }

         E = Math.min(1.0F, E + var2 / 0.35F);
      }

      float var22;
      int var14 = (var22 = E - 1.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
      if (!var3) {
         if (var14 < 0) {
            return;
         }

         var14 = i;
      }

      Z = var14;
   }

   static float presenceCurve() {
      float var0 = Math.clamp(x, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static void install(BokehModule var0, ModuleContext var1) {
      M = var0;
      V = var1;
   }

   public static void metric(String var0) {
      if (V != null) {
         V.metric(var0, var0.equals("drawn") ? (double)(++m) : (double)(++c));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      A = false;
      x = 0.0F;
      M = null;
      V = null;
      a = 0L;
      g = false;
   }
   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "þß¨\u00138è\u0004æm)\b\rüÛwæy\u0011f\bNt³fë[°\"\u0005éVqYì\u0013±ÜÛàÏ\u0011~\u0099j³rù¤ß^Ö/#\u0081\u0004·\b.m\u000e¤\u0094ã|ÎÂ\u0095\u0088µ«W\u009fa®\r\u0015\u008eîB.´óÚ±¯}ªã";
      int var4 = "þß¨\u00138è\u0004æm)\b\rüÛwæy\u0011f\bNt³fë[°\"\u0005éVqYì\u0013±ÜÛàÏ\u0011~\u0099j³rù¤ß^Ö/#\u0081\u0004·\b.m\u000e¤\u0094ã|ÎÂ\u0095\u0088µ«W\u009fa®\r\u0015\u008eîB.´óÚ±¯}ªã"
         .length();
      char var1 = '\n';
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
                     case 0 -> 15;
                     case 1 -> 7;
                     case 2 -> 36;
                     case 3 -> 56;
                     case 4 -> 101;
                     case 5 -> 4;
                     default -> 79;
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
                     t = var5;
                     v = new String[10];
                     r = new Matrix4f();
                     O = new Vector3f(0.0F, 0.0F, -1.0F);
                     s = new Vector3f();
                     o = new Vector3f();
                     l = 1.428F;
                     f = new BokehHelper_X();
                     T = 1.0F;
                     p = 0.5F;
                     R = 0.6F;
                     L = 0.45F;
                     b = 0.26F;
                     q = Float.POSITIVE_INFINITY;
                     j = -1.0F;
                     F = new float[5];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     t = var5;
                     v = new String[10];
                     r = new Matrix4f();
                     O = new Vector3f(0.0F, 0.0F, -1.0F);
                     s = new Vector3f();
                     o = new Vector3f();
                     l = 1.428F;
                     f = new BokehHelper_X();
                     b = 0.26F;
                     q = Float.POSITIVE_INFINITY;
                     j = -1.0F;
                     F = new float[5];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "m\u0093u\u001e\u001f*\u0091O\u0004PBw\u008aË¥ÝâÕ\u0019A7\u0097¢[=\b\u008f×çÙ\u0005}\u0080\u0001ß`";
                  var4 = "m\u0093u\u001e\u001f*\u0091O\u0004PBw\u008aË¥ÝâÕ\u0019A7\u0097¢[=\b\u008f×çÙ\u0005}\u0080\u0001ß`".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -23930) & 65535;
      if (v[var3] == null) {
         char[] var4 = t[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 1;
            case 1 -> 23;
            case 2 -> 243;
            case 3 -> 226;
            case 4 -> 240;
            case 5 -> 134;
            case 6 -> 57;
            case 7 -> 168;
            case 8 -> 94;
            case 9 -> 8;
            case 10 -> 32;
            case 11 -> 175;
            case 12 -> 209;
            case 13 -> 131;
            case 14 -> 73;
            case 15 -> 186;
            case 16 -> 148;
            case 17 -> 201;
            case 18 -> 75;
            case 19 -> 154;
            case 20 -> 149;
            case 21 -> 227;
            case 22 -> 190;
            case 23 -> 135;
            case 24 -> 236;
            case 25 -> 66;
            case 26 -> 220;
            case 27 -> 69;
            case 28 -> 197;
            case 29 -> 160;
            case 30 -> 54;
            case 31 -> 37;
            case 32 -> 70;
            case 33 -> 251;
            case 34 -> 132;
            case 35 -> 144;
            case 36 -> 87;
            case 37 -> 139;
            case 38 -> 173;
            case 39 -> 21;
            case 40 -> 111;
            case 41 -> 46;
            case 42 -> 44;
            case 43 -> 30;
            case 44 -> 248;
            case 45 -> 107;
            case 46 -> 79;
            case 47 -> 249;
            case 48 -> 202;
            case 49 -> 82;
            case 50 -> 110;
            case 51 -> 76;
            case 52 -> 167;
            case 53 -> 122;
            case 54 -> 13;
            case 55 -> 207;
            case 56 -> 211;
            case 57 -> 3;
            case 58 -> 171;
            case 59 -> 4;
            case 60 -> 22;
            case 61 -> 194;
            case 62 -> 27;
            case 63 -> 40;
            case 64 -> 253;
            case 65 -> 235;
            case 66 -> 229;
            case 67 -> 58;
            case 68 -> 129;
            case 69 -> 142;
            case 70 -> 238;
            case 71 -> 38;
            case 72 -> 24;
            case 73 -> 222;
            case 74 -> 179;
            case 75 -> 41;
            case 76 -> 218;
            case 77 -> 233;
            case 78 -> 205;
            case 79 -> 123;
            case 80 -> 15;
            case 81 -> 64;
            case 82 -> 246;
            case 83 -> 115;
            case 84 -> 180;
            case 85 -> 17;
            case 86 -> 164;
            case 87 -> 138;
            case 88 -> 113;
            case 89 -> 147;
            case 90 -> 35;
            case 91 -> 150;
            case 92 -> 72;
            case 93 -> 77;
            case 94 -> 89;
            case 95 -> 114;
            case 96 -> 212;
            case 97 -> 196;
            case 98 -> 106;
            case 99 -> 217;
            case 100 -> 255;
            case 101 -> 159;
            case 102 -> 78;
            case 103 -> 189;
            case 104 -> 125;
            case 105 -> 28;
            case 106 -> 6;
            case 107 -> 9;
            case 108 -> 20;
            case 109 -> 214;
            case 110 -> 18;
            case 111 -> 119;
            case 112 -> 124;
            case 113 -> 184;
            case 114 -> 252;
            case 115 -> 143;
            case 116 -> 83;
            case 117 -> 254;
            case 118 -> 156;
            case 119 -> 59;
            case 120 -> 45;
            case 121 -> 63;
            case 122 -> 188;
            case 123 -> 81;
            case 124 -> 48;
            case 125 -> 208;
            case 126 -> 146;
            case 127 -> 230;
            case 128 -> 172;
            case 129 -> 117;
            case 130 -> 200;
            case 131 -> 225;
            case 132 -> 232;
            case 133 -> 185;
            case 134 -> 170;
            case 135 -> 16;
            case 136 -> 151;
            case 137 -> 163;
            case 138 -> 2;
            case 139 -> 101;
            case 140 -> 204;
            case 141 -> 112;
            case 142 -> 165;
            case 143 -> 140;
            case 144 -> 145;
            case 145 -> 241;
            case 146 -> 97;
            case 147 -> 247;
            case 148 -> 136;
            case 149 -> 42;
            case 150 -> 157;
            case 151 -> 80;
            case 152 -> 237;
            case 153 -> 19;
            case 154 -> 12;
            case 155 -> 98;
            case 156 -> 195;
            case 157 -> 52;
            case 158 -> 29;
            case 159 -> 103;
            case 160 -> 26;
            case 161 -> 239;
            case 162 -> 43;
            case 163 -> 152;
            case 164 -> 99;
            case 165 -> 36;
            case 166 -> 137;
            case 167 -> 51;
            case 168 -> 56;
            case 169 -> 120;
            case 170 -> 161;
            case 171 -> 181;
            case 172 -> 215;
            case 173 -> 55;
            case 174 -> 130;
            case 175 -> 245;
            case 176 -> 47;
            case 177 -> 25;
            case 178 -> 126;
            case 179 -> 121;
            case 180 -> 183;
            case 181 -> 216;
            case 182 -> 71;
            case 183 -> 128;
            case 184 -> 74;
            case 185 -> 90;
            case 186 -> 198;
            case 187 -> 53;
            case 188 -> 206;
            case 189 -> 228;
            case 190 -> 61;
            case 191 -> 88;
            case 192 -> 219;
            case 193 -> 33;
            case 194 -> 34;
            case 195 -> 85;
            case 196 -> 231;
            case 197 -> 169;
            case 198 -> 155;
            case 199 -> 158;
            case 200 -> 84;
            case 201 -> 14;
            case 202 -> 93;
            case 203 -> 96;
            case 204 -> 162;
            case 205 -> 133;
            case 206 -> 50;
            case 207 -> 174;
            case 208 -> 244;
            case 209 -> 141;
            case 210 -> 7;
            case 211 -> 95;
            case 212 -> 176;
            case 213 -> 108;
            case 214 -> 91;
            case 215 -> 86;
            case 216 -> 166;
            case 217 -> 67;
            case 218 -> 127;
            case 219 -> 109;
            case 220 -> 213;
            case 221 -> 60;
            case 222 -> 242;
            case 223 -> 65;
            case 224 -> 223;
            case 225 -> 193;
            case 226 -> 39;
            case 227 -> 250;
            case 228 -> 224;
            case 229 -> 62;
            case 230 -> 116;
            case 231 -> 153;
            case 232 -> 11;
            case 233 -> 210;
            case 234 -> 100;
            case 235 -> 92;
            case 236 -> 182;
            case 237 -> 104;
            case 238 -> 5;
            case 239 -> 192;
            case 240 -> 177;
            case 241 -> 68;
            case 242 -> 49;
            case 243 -> 0;
            case 244 -> 199;
            case 245 -> 105;
            case 246 -> 187;
            case 247 -> 221;
            case 248 -> 191;
            case 249 -> 31;
            case 250 -> 102;
            case 251 -> 234;
            case 252 -> 178;
            case 253 -> 203;
            case 254 -> 118;
            default -> 10;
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

         v[var3] = new String(var4).intern();
      }

      return v[var3];
   }
}
