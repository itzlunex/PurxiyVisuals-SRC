package dev.purxiy.features.halo;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.loader.api.ModuleContext;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4050;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_746;
import net.minecraft.class_8685;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;

public final class HaloDrawn {
   private static final HaloHelper_H J;
   private static final HaloISO885913 j;
   private static final HaloISO885912 f;
   private static final HaloISO885915 d;
   private static final HaloPipeline O;
   private static final HaloISO885912.s c;
   private static final HaloISO885912.Inner_c F;
   private static final HaloISO88591.Inner_k m;
   private static final HaloHelper_H n;
   private static final HaloISO885913 E;
   private static final HaloISO885912 x;
   private static final HaloISO885915 v;
   private static final HaloISO885912.s I;
   private static final HaloISO885912.Inner_c G;
   private static long X;
   private static final float P = 2.2F;
   private static boolean r;
   private static boolean o;
   private static boolean R;
   private static double S;
   private static double b;
   private static double k;
   private static float g;
   @Nullable
   private static GpuBufferSlice Z;
   private static long K;
   @Nullable
   private static class_2960 q;
   private static double t;
   private static boolean l;
   @Nullable
   private static HaloDesign H;
   private static long a;
   @Nullable
   private static HaloDesign p;
   private static boolean B;
   static HaloModule W;
   private static ModuleContext A;
   private static int D;
   private static int U;
   public static boolean Y;
   private static final String[] e;
   private static final String[] h;
   private static final long i;

   private HaloDrawn() {
   }

   public static HaloModule module() {
      return W;
   }

   public static boolean wears(class_10055 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return (module().enabled() || J.visible())
         && var1 != null
         && var0.field_53528 == var1.method_5628()
         && !var0.field_53333
         && !var0.field_53542
         && !var0.method_62613(class_4050.field_18078);
   }

   public static HaloDesign shown() {
      if (p != null) {
         return p;
      } else {
         return H != null && System.nanoTime() < a ? H : module().selected();
      }
   }

   public static void tryOn(@Nullable HaloDesign var0) {
      H = var0;
      a = System.nanoTime() + 400000000L;
   }

   static int colour() {
      HaloModule var0 = module();
      if (var0.F.enabled()) {
         class_746 var1 = class_310.method_1551().field_1724;
         class_8685 var2 = var1 != null ? var1.method_52814() : dev.purxiy.loader.fabric.bridge.MixinListener_P.profile();
         class_2960 var3 = var2 != null ? var2.comp_1626().comp_3627() : q;
         int var4 = var3 == null ? 0 : HaloISO885916.of(var3);
         if (var4 != 0) {
            return var4;
         }
      }

      return var0.Q.get();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      r = module().enabled() || J.visible();
      o = r;
      R = false;
      if (r) {
         m.D.set(var2).mul(var1);
         m.D.invert(m.s);
         g = var2.m11();
         class_243 var4 = var0.method_71156();
         S = var4.field_1352;
         b = var4.field_1351;
         k = var4.field_1350;
         Z = var3;
      }
   }

   static void measure(class_10055 var0, class_4587 var1, class_591 var2, class_11659 var3) {
      long var4 = 101225548877282L;
      int var6 = (int)((var4 ^ 67385678375596L) >>> 48);
      long var7 = (var4 ^ 67385678375596L) << 16 >>> 16;
      if (!o) {
         H((char)var6, var0, var1, var7, var2, var3);
      } else if (!R && !dev.purxiy.features.halo.HaloDrawFailures.drawing()) {
         j.measure(var1, var2, var0);
         R = true;
         q = var0.field_53520.comp_1626().comp_3627();
         if (B) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Halo: head {}", j.describe());
         }
      }
   }

   private static void H(char var0, class_10055 var1, class_4587 var2, long var3, class_591 var5, class_11659 var6) {
      long var16 = 0L;
      HaloModule var10;
      long var11;
      float var17;
      label35: {
         label34: {
            label33: {
               long var18;
               label38: {
                  var10 = module();
                  var11 = System.nanoTime();
                  boolean var9 = false;
                  long var10000 = X;
                  var18 = 0L;
                  if (!var9) {
                     if (X == 0L) {
                        break label34;
                     }

                     var16 = var11;
                     if (var3 <= 1L) {
                        break label33;
                     }

                     var18 = X;
                     if (var9) {
                        break label38;
                     }

                     var10000 = var11 - X;
                     var18 = i;
                  }

                  if (var10000 > var18) {
                     break label34;
                  }

                  var16 = var11;
                  var18 = X;
               }

               var16 -= var18;
            }

            var17 = (float)var16 / 1.0E9F;
            break label35;
         }

         var17 = 0.0F;
      }

      float var13 = var17;
      X = var11;
      E.measure(var2, var5, var1);
      E.W = true;
      n.leanBack(-10.0F);
      n.update(var13, var10.enabled(), E, 0.0, 0.0, 0.0, var10.a.floatValue(), var10.i.enabled());
      if (n.visible()) {
         HaloDesign var14 = shown();
         G.H = colour();
         G.c = var10.w.floatValue();
         float var15 = n.place(E, var14, var10.b.floatValue() * 0.85F, var10.V.floatValue() * 0.4F, false, I, G);
         x.build(v, var14, I, G);
         dev.purxiy.features.halo.HaloISO885914.submit(v, var6, var15);
      }
   }

   public static void render() {
      boolean var2 = r;
      r = false;
      o = false;
      long var3 = System.nanoTime();
      float var5 = K == 0L ? 0.0F : (float)(var3 - K) / 1.0E9F;
      K = var3;
      HaloModule var6 = module();
      if (!var2) {
         l = false;
      } else {
         HaloISO885913 var7 = R ? j : null;
         J.update(var5, var6.enabled(), var7, S + (double)j.N, b + (double)j.g, k + (double)j.p, var6.a.floatValue(), var6.i.enabled());
         if (var7 != null && J.visible() && Z != null) {
            HaloDesign var8 = shown();
            F.H = colour();
            F.c = var6.w.floatValue();
            float var9 = J.place(var7, var8, var6.b.floatValue(), var6.V.floatValue(), var6.i.enabled(), c, F);
            float var10 = (float)Math.sqrt((double)(c.U * c.U + c.c * c.c + c.y * c.y));
            var9 *= dev.purxiy.features.halo.HaloISO885912.smooth(0.5F, 1.0F, var10);
            t = b
               + (double)c.c
               + (double)(Math.abs(c.q) * (var8.b + 2.2F) * F.u * c.i)
               + Math.sqrt((double)(1.0F - Math.min(1.0F, c.q * c.q))) * 5.2F * (double)F.u * (double)c.i;
            l = true;
            f.build(d, var8, c, F);
            m.F = m.d = m.p = 0.0F;
            m.Q = c.U;
            m.E = c.c;
            m.I = c.y;
            m.a = var9;
            m.t = g * (float)class_310.method_1551().method_1522().field_1481 * 0.5F;
            O.drawWorld(d, m, Z);
            if (B) {
               B = false;
               dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
                  .info("Halo: {} at {} {} {}, axis {} {} {}, px {} half width {}, {}", new Object[]{var8.U, c.U, c.c, c.y, c.w, c.q, c.h, c.i, j.s, O.stats()});
            }
         } else {
            l = false;
         }
      }
   }

   public static void liftName(Object var0, class_10055 var1) {
      if (var0 == class_310.method_1551().field_1724 && l && var1.field_53338 != null && wears(var1)) {
         double var2 = var1.field_53326 + var1.field_53338.field_1351 + 0.3;
         double var4 = t - var2;
         if (var4 > 0.0) {
            var1.field_53338 = var1.field_53338.method_1031(0.0, var4 * (double)J.presence(), 0.0);
         }
      }
   }

   public static void previewAppear() {
      J.appear();
   }

   public static void previewShine() {
      J.flourish();
   }

   public static void previewShiver() {
      J.shiver();
   }

   static void chosen() {
      J.flourish();
   }

   public static void install(HaloModule var0, ModuleContext var1) {
      W = var0;
      A = var1;
   }

   public static void metric(String var0) {
      if (A != null) {
         A.metric(var0, var0.equals("drawn") ? (double)(++D) : (double)(++U));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      HaloISO885916.release();
      d.clear();
      v.clear();
      Z = null;
      q = null;
      r = false;
      o = false;
      l = false;
      W = null;
      A = null;
      K = 0L;
   }
   static {
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "Q-djCÄ\u0096.nu\u0090\u008e7\u0017ioÖP\u0005(@YGy2 K·³ r<Û0×\u0005¶J°ëUOÛ\u0013²[\u0099µë£Ce0¥¹i2¾jÑïyÕW\u0019\u000b\u001a¢Æ\f¥Hð0ÑËþQc£ÑÂ°é·p 7×c©\u0014";
      int var6 = "Q-djCÄ\u0096.nu\u0090\u008e7\u0017ioÖP\u0005(@YGy2 K·³ r<Û0×\u0005¶J°ëUOÛ\u0013²[\u0099µë£Ce0¥¹i2¾jÑïyÕW\u0019\u000b\u001a¢Æ\f¥Hð0ÑËþQc£ÑÂ°é·p 7×c©\u0014"
         .length();
      char var3 = 31;
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var23;
            label47: {
               char[] var13 = var10000.toCharArray();
               int var10003 = var13.length;
               int var8 = 0;
               var23 = var13;
               int _vf_len_1 = var10003;
               char[] var32;
               int var10004;
               if (var10003 <= 1) {
                  var32 = var13;
                  var10004 = var8;
               } else {
                  var23 = var13;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var32 = var13;
                  var10004 = var8;
               }

               while (true) {
                  var32[var10004] = (char)(var32[var10004] ^ switch (var8 % 7) {
                     case 0 -> 127;
                     case 1 -> 18;
                     case 2 -> 110;
                     case 3 -> 99;
                     case 4 -> 90;
                     case 5 -> 36;
                     default -> 43;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var32 = var23;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var32 = var23;
                     var10004 = var8;
                  }
               }
            }

            String var39 = new String(var23).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     e = var7;
                     h = new String[4];
                     long var0 = 60730011790666L;
                     long var29 = 60729765994442L ^ var0;
                     byte var20 = -1;
                     i = var29;
                     J = new HaloHelper_H();
                     j = new HaloISO885913();
                     f = new HaloISO885912();
                     d = new HaloISO885915();
                     O = new HaloPipeline();
                     c = new HaloISO885912.s();
                     F = new HaloISO885912.Inner_c();
                     m = new HaloISO88591.Inner_k();
                     n = new HaloHelper_H();
                     E = new HaloISO885913();
                     x = new HaloISO885912();
                     v = new HaloISO885915();
                     I = new HaloISO885912.s();
                     G = new HaloISO885912.Inner_c();
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "8\u0003«c9\u0086Rj9ak(|\u0005ë£u\u001e\u001a";
                  var6 = "8\u0003«c9\u0086Rj9ak(|\u0005ë£u\u001e\u001a".length();
                  var3 = '\r';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }
   }

}
