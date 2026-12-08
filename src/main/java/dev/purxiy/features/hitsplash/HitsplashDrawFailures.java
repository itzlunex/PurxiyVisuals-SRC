package dev.purxiy.features.hitsplash;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.RenderBridge;
import it.unimi.dsi.fastutil.ints.Int2DoubleMap;
import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1657;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_8110;
import net.minecraft.class_8111;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import javax.annotation.Nullable;

public final class HitsplashDrawFailures {
   static final int m;
   static final int H;
   static final int e;
   private static final int O;
   private static final float P = 22.0F;
   private static final float V = 0.9F;
   private static final float a = 2.5F;
   private static final float E = 0.5F;
   static final float C = 0.3F;
   static final float U = 0.14F;
   private static final float r = 1.3F;
   private static final float n = 0.32F;
   private static final float t = 0.9F;
   private static final float g = 0.8F;
   private static final float I = 0.55F;
   private static final float b = 0.08F;
   private static final float f = 0.8F;
   private static final float S = 1.2F;
   private static final double y = 48.0;
   private static final double z = 4.0;
   static final List<HitsplashDrawFailures.Inner_w> u;
   static final List<HitsplashDrawFailures.Inner_a> T;
   private static final Int2ObjectMap<HitsplashDrawFailures.Inner_x> l;
   private static final Int2DoubleMap s;
   @Nullable
   private static class_638 W;
   static double L;
   private static long F;
   private static boolean j;
   static final Matrix4f B;
   static final Matrix4f D;
   static float c;
   static double d;
   static double N;
   static double v;
   @Nullable
   static GpuBufferSlice J;
   private static boolean o;
   private static boolean w;
   private static double Y;
   private static String p;
   static HitSplashModule k;
   private static ModuleContext Q;
   private static int A;
   private static int q;
   public static int x;
   private static final String[] h;
   private static final String[] i;
   private static final long[] G;
   private static final Integer[] K;

   private HitsplashDrawFailures() {
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      long var2 = 125222608283788L;
      long var4 = var2 ^ 116722645381241L;
      class_310 var6 = class_310.method_1551();
      if (var0 == var6.field_1724 && k.enabled() && var1 instanceof class_1309) {
         class_243 var7 = var0.method_33571();
         class_243 var8 = Q(var1.method_5829(), var7, var4, var7.method_1019(var0.method_5828(1.0F).method_1021(8.0)));
         float var9 = var0.method_7261(0.5F);
         boolean var10 = var9 > 0.9F
            && var0.field_6017 > 0.0
            && !var0.method_24828()
            && !var0.method_6101()
            && !var0.method_5799()
            && !var0.method_74025()
            && !var0.method_5765()
            && !var0.method_5624();
         l.put(var1.method_5628(), new HitsplashDrawFailures.Inner_x(L, var8.method_1020(var1.method_73189()), var7, var9, var10));
      }
   }

   public static void onDamage(@Nullable class_1297 var0, class_6880<class_8110> var1, int var2, int var3, Optional<class_243> var4) {
      long var5 = 11739345172159L;
      long var7 = var5 ^ 19131759504970L;
      class_310 var9 = class_310.method_1551();
      class_746 var10 = var9.field_1724;
      class_638 var11 = var9.field_1687;
      HitSplashModule var12 = k;
      if (var12.enabled()
         && var10 != null
         && var11 != null
         && var0 instanceof class_1309 var13
         && var0 != var10
         && !(var0 instanceof class_1531)
         && !var0.method_5756(var10)) {
         HitsplashDrawFailures.Inner_x var14 = (HitsplashDrawFailures.Inner_x)l.get(var0.method_5628());
         boolean var15 = var14 != null && L - var14.Z < 0.8F;
         class_1297 var16 = var2 >= 0 ? var11.method_8469(var2) : null;
         class_1297 var17 = var3 >= 0 ? var11.method_8469(var3) : null;
         boolean var18 = var16 == var10 || var2 < 0 && var3 < 0 && var15 && var1.method_40225(class_8111.field_42348);
         boolean var19 = !var18 && var12.y.enabled() && var16 instanceof class_1657 && var16 != var10 && var16.method_5858(var10) < 2304.0;
         if (!var18 && !var19) {
            return;
         }

         class_238 var20 = var13.method_5829();
         float var23 = 1.0F;
         boolean var24 = false;
         class_243 var21;
         class_243 var22;
         if (!var18 || !var15 || var17 != null && var17 != var10) {
            if (var17 != null && var17 != var16) {
               class_243 var25 = var17.method_18798();
               var22 = var17.method_73189().method_1020(var25.method_1021(3.0));
               var21 = Q(var20, var22, var7, var17.method_73189().method_1019(var25.method_1021(2.0)));
            } else if (var4.isPresent()) {
               var22 = (class_243)var4.get();
               var21 = Q(var20, var22, var7, var20.method_1005());
            } else if (var16 != null) {
               var22 = var16.method_33571();
               var21 = Q(var20, var22, var7, var20.method_1005());
            } else {
               var22 = var10.method_33571();
               var21 = Q(var20, var22, var7, var20.method_1005());
            }
         } else {
            var21 = var13.method_73189().method_1019(var14.A);
            var22 = var14.B;
            var23 = var14.D;
            var24 = var14.N;
         }

         double var33 = var21.field_1352 - var22.field_1352;
         double var27 = var21.field_1350 - var22.field_1350;
         double var29 = Math.sqrt(var33 * var33 + var27 * var27);
         if (var29 < 0.001) {
            double var31 = Math.toRadians((double)var13.method_36454());
            var33 = -Math.sin(var31);
            var27 = Math.cos(var31);
         } else {
            var33 /= var29;
            var27 /= var29;
         }

         splash(var11, var13, var21, var33, var27, var23, var24 ? 1.3F : 1.0F);
         if (var18) {
            s.put(var0.method_5628(), L);
         }

         return;
      }
   }

   public static void onEntityEvent(@Nullable class_1297 var0, byte var1) {
      long var2 = 44957226823556L;
      long var4 = var2 ^ 76079031247570L;
      if (var1 == 3 && var0 instanceof class_1309 var6 && k.enabled()) {
         double var7 = s.getOrDefault(var0.method_5628(), Double.NEGATIVE_INFINITY);
         class_638 var9 = class_310.method_1551().field_1687;
         if (var9 != null && !(L - var7 > 1.2F)) {
            s.remove(var0.method_5628());
            HitsplashDrawFailures.Inner_x var10 = (HitsplashDrawFailures.Inner_x)l.get(var0.method_5628());
            class_243 var11 = var6.method_5829().method_1005();
            double var12 = 1.0;
            double var14 = 0.0;
            if (var10 != null) {
               double var16 = var11.field_1352 - var10.B.field_1352;
               double var18 = var11.field_1350 - var10.B.field_1350;
               double var20 = Math.sqrt(var16 * var16 + var18 * var18);
               if (var20 > 0.001) {
                  var12 = var16 / var20;
                  var14 = var18 / var20;
               }
            }

            j(var9, var6, var4, var11, var12, var14);
            return;
         }

         return;
      }
   }

   private static class_243 Q(class_238 var0, class_243 var1, long var2, class_243 var4) {
      double var8;
      double var10;
      Object var23;
      label33: {
         double var6 = var0.field_1325 - var0.field_1322;
         var8 = var0.field_1322 + var6 * 0.42;
         var10 = var0.field_1322 + var6 * 0.82;
         boolean var5 = false;
         var23 = var1;
         if (!var5) {
            if (var1.method_1025(var4) > 1.0E-6) {
               Optional var12 = var0.method_1014(0.05)
                  .method_992(var1, var1.method_1019(var4.method_1020(var1).method_1029().method_1021(var1.method_1022(var4) + 4.0)));
               var23 = var12;
               if (var5) {
                  break label33;
               }

               if (var12.isPresent()) {
                  var23 = var12.get();
                  break label33;
               }
            }

            var23 = new class_243(
               (var0.field_1323 + var0.field_1320) * 0.5,
               var0.field_1322 + (var0.field_1325 - var0.field_1322) * 0.62,
               (var0.field_1321 + var0.field_1324) * 0.5
            );
         }

         class_243 var21 = (class_243)var23;
         double var13 = var1.field_1352 - var21.field_1352;
         double var15 = var1.field_1350 - var21.field_1350;
         double var17 = Math.sqrt(var13 * var13 + var15 * var15);
         double var24 = var17;
         if (!var5) {
            double var10001 = 0.001;
            if (var2 >= 0L) {
               if (var17 < 0.001) {
                  return var21;
               }

               var24 = var0.field_1320 - var0.field_1323;
               var10001 = 0.5;
            }

            var24 *= var10001;
         }

         double var19 = var24;
         return var21.method_1031(var13 / var17 * var19, 0.0, var15 / var17 * var19);
      }

      class_243 var22 = (class_243)var23;
      return new class_243(var22.field_1352, Math.clamp(var22.field_1351, var8, var10), var22.field_1350);
   }

   static void splash(class_638 var0, class_1309 var1, class_243 var2, double var3, double var5, float var7, float var8) {
      long var9 = 90889729139995L;
      long var11 = var9 ^ 11129812250656L;
      long var13 = var9 ^ 129361506629664L;
      ThreadLocalRandom var15 = ThreadLocalRandom.current();
      float var16 = k.N.floatValue();
      float var17 = Math.clamp(var7, 0.3F, 1.0F) * var8;
      class_243 var18 = var1.method_73189();
      double var19 = var18.field_1352 - var3 * 0.1;
      double var21 = var18.field_1350 - var5 * 0.1;
      double var23 = y(var0, var13, var19, var18.field_1351 + 0.3, var21);
      if (!Double.isNaN(var23)) {
         float var25 = (float)Math.atan2(-var5, -var3) + (float)var15.nextGaussian() * 0.6F;
         addSplat(
            new HitsplashDrawFailures.Inner_w(var19, var23, var21, 0.5F * var16 * (0.72F + 0.28F * Math.min(var17, 1.2F)), var25, var15.nextInt(4), var15.nextBoolean(), true, var17)
         );
      }

      c(var11, new HitsplashDrawFailures.Inner_a(var2.field_1352, var2.field_1351, var2.field_1350, 0.0, 0.0, 0.0, 0.08F * var16 * (0.7F + 0.3F * var17), var17, true));
      int var43 = Math.round((6.0F + 4.0F * var15.nextFloat()) * Math.min(var17, 1.3F));
      float var26 = (float)Math.sqrt((double)var16);

      for (int var27 = 0; var27 < var43; var27++) {
         float var31 = var15.nextFloat();
         double var28;
         float var30;
         if (var31 < 0.25F) {
            var28 = var15.nextGaussian() * 0.45;
            var30 = 2.4F + 2.4F * var15.nextFloat();
         } else if (var31 < 0.7F) {
            var28 = (var15.nextBoolean() ? 1.0 : -1.0) * (1.45 + var15.nextGaussian() * 0.4);
            var30 = 1.8F + 1.8F * var15.nextFloat();
         } else {
            var28 = Math.PI + var15.nextGaussian() * 0.55;
            var30 = 1.4F + 1.6F * var15.nextFloat();
         }

         double var32 = Math.cos(var28);
         double var34 = Math.sin(var28);
         double var36 = (var3 * var32 - var5 * var34) * (double)var30 * (double)var26;
         double var38 = (var3 * var34 + var5 * var32) * (double)var30 * (double)var26;
         double var40 = 0.8 + 2.0 * var15.nextDouble();
         float var42 = (0.028F + 0.027F * var15.nextFloat()) * var16;
         c(
            var11,
            new HitsplashDrawFailures.Inner_a(
               var2.field_1352 + var15.nextGaussian() * 0.04,
               var2.field_1351 + var15.nextGaussian() * 0.04,
               var2.field_1350 + var15.nextGaussian() * 0.04,
               var36,
               var40,
               var38,
               var42,
               var17,
               false
            )
         );
      }
   }

   private static void j(class_638 var0, class_1309 var1, long var2, class_243 var4, double var5, double var7) {
      long var9 = var2 ^ 58705134262381L;
      long var11 = var2 ^ 82310171693165L;
      ThreadLocalRandom var14 = ThreadLocalRandom.current();
      float var15 = k.N.floatValue();
      boolean var13 = false;
      class_243 var16 = var1.method_73189();
      double var17 = y(var0, var11, var16.field_1352, var16.field_1351 + 0.3, var16.field_1350);
      if (!var13) {
         if (!Double.isNaN(var17)) {
            addSplat(
               new HitsplashDrawFailures.Inner_w(
                  var16.field_1352,
                  var17,
                  var16.field_1350,
                  0.5F * var15 * 1.3F,
                  (float)Math.atan2(var7, var5),
                  var14.nextInt(4),
                  var14.nextBoolean(),
                  true,
                  1.4F
               )
            );
         }

         c(var9, new HitsplashDrawFailures.Inner_a(var4.field_1352, var4.field_1351, var4.field_1350, 0.0, 0.0, 0.0, 0.2F * var15, 1.4F, true));
      }

      short var10000 = 25753;
      long var10001 = 3785224367034336501L ^ var2;
      byte var19 = 12;
      int var20 = 0;

      while (var20 < var19) {
         double var21 = ((double)var20 + var14.nextDouble() * 0.6) / (double)var19 * Math.PI * 2.0;
         float var23 = (1.8F + 1.4F * var14.nextFloat()) * (float)Math.sqrt((double)var15);
         c(
            var9,
            new HitsplashDrawFailures.Inner_a(
               var4.field_1352,
               var4.field_1351,
               var4.field_1350,
               Math.cos(var21) * (double)var23,
               1.6 + 1.6 * var14.nextDouble(),
               Math.sin(var21) * (double)var23,
               (0.03F + 0.025F * var14.nextFloat()) * var15,
               1.2F,
               false
            )
         );
         var20++;
         if (var13) {
            break;
         }
      }
   }

   private static double y(class_638 var0, long var1, double var3, double var5, double var7) {
      class_243 var10 = new class_243(var3, var5, var7);
      boolean var9 = false;
      class_3965 var11 = var0.method_17742(
         new class_3959(var10, var10.method_1031(0.0, -4.0, 0.0), class_3960.field_17558, class_242.field_1347, class_3726.method_16194())
      );
      class_3965 var10000 = var11;
      if (!var9) {
         if (var11.method_17783() != class_240.field_1332) {
            return Double.NaN;
         }

         var10000 = var11;
      }

      return var10000.method_17780() == class_2350.field_11036 && var0.method_8316(var11.method_17777()).method_15769()
         ? var11.method_17784().field_1351
         : Double.NaN;
   }

   private static void c(long var0, HitsplashDrawFailures.Inner_a var2) {
      boolean var3 = false;
      if (var0 > 0L) {
         int var10000 = T.size();
         short var10001 = 30650;
         long var10002 = 8893436870010671033L ^ var0;
         if (var10000 >= 96) {
            T.removeFirst();
         }

         var2.h = L;
         T.add(var2);
      }
   }

   static void addSplat(HitsplashDrawFailures.Inner_w var0) {
      var0.i = L;
      float var1 = (var0.f ? 0.55F : 0.08F) * Math.min(var0.Q, 1.3F);

      for (HitsplashDrawFailures.Inner_w var3 : u) {
         double var4 = var3.M - var0.M;
         double var6 = var3.o - var0.o;
         double var8 = var4 * var4 + var6 * var6;
         if (var8 < 2.560000076293946 && Math.abs(var3.z - var0.z) < 1.0) {
            var3.q = Math.min(var3.flare(L) + var1 * (float)Math.exp(-var8 / 1.280000038146973), 2.5F);
            var3.e = L;
         }
      }

      if (u.size() >= 128) {
         u.removeFirst();
      }

      u.add(var0);
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      j = k.enabled();
      if (j) {
         B.set(var2).mul(var1);
         B.invert(D);
         c = var2.m11();
         class_243 var4 = var0.method_71156();
         d = var4.field_1352;
         N = var4.field_1351;
         v = var4.field_1350;
         J = var3;
      }
   }

   public static void render() {
      long var0 = 68704788641583L;
      long var2 = var0 ^ 6655842782905L;
      long var4 = var0 ^ 21285035852024L;
      long var6 = (var0 ^ 127051570996061L) >>> 32;
      int var8 = (int)((var0 ^ 127051570996061L) << 32 >>> 32);
      boolean var9 = j;
      j = false;
      class_310 var10 = class_310.method_1551();
      class_638 var11 = var10.field_1687;
      if (var11 != W) {
         W = var11;
         clear();
      }

      if (var9 && var11 != null) {
         long var12 = System.nanoTime();
         float var14 = F == 0L ? 0.0F : Math.min((float)(var12 - F) / 1.0E9F, 0.1F);
         F = var12;
         if (!var10.method_1493()) {
            L += (double)var14;
            h(var4, var11, var14);
         }

         e(var2);
         if (!u.isEmpty() || !T.isEmpty()) {
            try {
               dev.purxiy.features.hitsplash.HitsplashPipeline.draw(var10);
            } catch (Throwable var17) {
               metric("draw_failures");
               String var16 = var17.toString();
               if (!var16.equals(p)) {
                  p = var16;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy hit splash failed", var17);
               }
            }
         }
      } else {
         if (!u.isEmpty() || !T.isEmpty()) {
            clear();
         }

         F = 0L;
      }
   }

   private static void h(long var0, class_638 var2, float var3) {
      long var4 = var0 ^ 86758471283395L;
      boolean var6 = false;
      if (!T.isEmpty() && !(var3 <= 0.0F)) {
         int var7 = Math.max(1, (int)Math.ceil((double)(var3 / 0.025F)));
         float var8 = var3 / (float)var7;
         int var9 = 0;

         while (var9 < var7) {
            Iterator var10 = T.iterator();

            while (var10.hasNext()) {
               HitsplashDrawFailures.Inner_a var11 = (HitsplashDrawFailures.Inner_a)var10.next();
               if (!var11.N && !var11.b) {
                  Y(var2, var4, var11, var8);
               }
            }

            var9++;
         }
      }
   }

   private static void Y(class_638 var0, long var1, HitsplashDrawFailures.Inner_a var3, float var4) {
      HitsplashDrawFailures.Inner_a var18 = null;
      HitsplashDrawFailures.Inner_a var19 = null;
      var3.r -= (double)(22.0F * var4);
      double var6 = Math.exp((double)(-0.9F * var4));
      var3.P *= var6;
      var3.r *= var6;
      var3.f *= var6;
      class_243 var8 = new class_243(var3.i, var3.D, var3.l);
      byte var5 = 0;
      class_243 var9 = var8.method_1031(var3.P * (double)var4, var3.r * (double)var4, var3.f * (double)var4);
      class_3965 var10 = var0.method_17742(new class_3959(var8, var9, class_3960.field_17558, class_242.field_1347, class_3726.method_16194()));
      class_3965 var10000 = var10;
      if (var5 == 0) {
         if (var10.method_17783() != class_240.field_1332) {
            var3.i = var9.field_1352;
            var3.D = var9.field_1351;
            var3.l = var9.field_1350;
            return;
         }

         var10000 = var10;
      }

      class_243 var11 = var10000.method_17784();
      byte var16 = var5;
      if (var1 >= 0L) {
         if (var5 != 0) {
            return;
         }

         var16 = ((var0.method_8316(var10.method_17777()).method_15769()) ? (byte)1 : (byte)0);
      }

      if (var16 != 0) {
         double var10001;
         double var10002;
         label77: {
            label91: {
               class_2350 var12;
               label92: {
                  var12 = var10.method_17780();
                  int var17 = var5;
                  if (var1 > 0L) {
                     if (var5 != 0) {
                        break label92;
                     }

                     var17 = var12.ordinal() + 1;
                  }

                  label93: {
                     label68: {
                        label94: {
                           label66: {
                              if (var1 >= 0L) {
                                 switch (var17) {
                                    case 1:
                                       var3.b = true;
                                       var17 = var5;
                                       if (var1 < 1L) {
                                          break label94;
                                       }
                                       break;
                                    case 2:
                                       break label66;
                                    default:
                                       break label68;
                                 }
                              }

                              double var13 = Math.sqrt(var3.P * var3.P + var3.f * var3.f);
                              ThreadLocalRandom var15 = ThreadLocalRandom.current();
                              addSplat(
                                 new HitsplashDrawFailures.Inner_w(
                                    var11.field_1352,
                                    var11.field_1351,
                                    var11.field_1350,
                                    var3.n * (2.7F + 0.45F * (float)var13),
                                    (float)Math.atan2(var3.f, var3.P),
                                    4 + var15.nextInt(4),
                                    var15.nextBoolean(),
                                    false,
                                    var3.G
                                 )
                              );
                              if (var17 == 0) {
                                 return;
                              }
                           }

                           var18 = var3;
                           if (var1 < 1L) {
                              break label93;
                           }

                           var3.i = var11.field_1352;
                           var17 = var5;
                           var3.D = var11.field_1351 - 0.01;
                           var3.l = var11.field_1350;
                           var3.r = -Math.abs(var3.r) * 0.3;
                        }

                        if (var17 == 0) {
                           return;
                        }
                     }

                     var18 = var3;
                     var10001 = var11.field_1352;
                     var10002 = (double)var12.method_10148() * 0.01;
                     if (var1 < 0L) {
                        break label77;
                     }

                     var3.i = var10001 + var10002;
                     var3.D = var11.field_1351;
                     var18 = var3;
                  }

                  if (var5 != 0) {
                     break label91;
                  }

                  var18.l = var11.field_1350 + (double)var12.method_10165() * 0.01;
               }

               label50: {
                  if (var12.method_10166() == class_2351.field_11048) {
                     var19 = var3;
                     var10001 = -var3.P;
                     if (var1 < 1L) {
                        break label50;
                     }

                     var3.P = var10001 * 0.15;
                     var3.f *= 0.5;
                     if (var5 == 0) {
                        return;
                     }
                  }

                  var19 = var3;
                  var10001 = -var3.f * 0.15;
               }

               var19.f = var10001;
               var18 = var3;
            }

            var10001 = var18.P;
            var10002 = 0.5;
         }

         var18.P = var10001 * var10002;
      } else {
         var3.b = true;
      }
   }
   private static void e(long var0) {
      T.removeIf(var2x -> {
         boolean var3 = false;
         return var2x.b || L - var2x.h > (double)(var2x.N ? 0.16F : 2.5F) || var2x.D < -512.0;
      });
      float var7 = k.J.floatValue();
      u.removeIf(var3 -> {
         boolean var4x = false;
         return var3.life(L, var7) >= 1.0F;
      });
      boolean var6 = false;
      int var8 = 0;
      Iterator var9 = u.iterator();

      int var10000;
      while (true) {
         if (var9.hasNext()) {
            HitsplashDrawFailures.Inner_w var10 = (HitsplashDrawFailures.Inner_w)var9.next();
            double var13;
            var10000 = (var13 = var10.T - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
            if (var6) {
               break;
            }

            if (var10000 < 0) {
               var8++;
            }

            if (!var6) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      int var11 = var10000;

      label55:
      while (true) {
         if (var11 < u.size()) {
            short var10001 = 26077;
            long var10002 = 8541770199562842482L ^ var0;
            if (var8 <= 104 && var0 > 0L) {
               return;
            }
         } else if (var0 > 0L) {
            return;
         }

         do {
            HitsplashDrawFailures.Inner_w var12 = u.get(var11);
            if (var0 > 1L) {
               if (!var6) {
                  if (var0 >= 0L) {
                     if (var12.T < 0.0) {
                        var12.T = L;
                        var8--;
                     }
                  } else {
                     var12.T = L;
                     var8--;
                  }

                  var11++;
                  if (!var6) {
                     continue label55;
                  }
               } else if (!var6) {
                  continue label55;
               }
            } else if (!var6) {
               continue label55;
            }
         } while (var0 <= 0L);

         return;
      }
   }

   public static void previewHit(class_1309 var0, class_243 var1, boolean var2) {
      long var3 = 71887795463429L;
      long var5 = var3 ^ 99688812789232L;
      class_638 var7 = class_310.method_1551().field_1687;
      if (var7 != null) {
         class_243 var8 = Q(var0.method_5829(), var1, var5, var0.method_5829().method_1005());
         double var9 = var8.field_1352 - var1.field_1352;
         double var11 = var8.field_1350 - var1.field_1350;
         double var13 = Math.max(Math.sqrt(var9 * var9 + var11 * var11), 0.001);
         splash(var7, var0, var8, var9 / var13, var11 / var13, 1.0F, var2 ? 1.3F : 1.0F);
      }
   }

   public static void previewKill(class_1309 var0, class_243 var1) {
      long var2 = 15914791506219L;
      long var4 = var2 ^ 109588763876477L;
      class_638 var6 = class_310.method_1551().field_1687;
      if (var6 != null) {
         class_243 var7 = var0.method_5829().method_1005();
         double var8 = var7.field_1352 - var1.field_1352;
         double var10 = var7.field_1350 - var1.field_1350;
         double var12 = Math.max(Math.sqrt(var8 * var8 + var10 * var10), 0.001);
         j(var6, var0, var4, var7, var8 / var12, var10 / var12);
      }
   }

   public static void clear() {
      u.clear();
      T.clear();
      l.clear();
      s.clear();
   }

   private static void H(long var0, class_310 var2, int var3, class_638 var4, boolean var5) {
      int var30 = 0;
      long var6 = var0 << 32 | (long)var3 << 32 >>> 32;
      long var8 = var6 ^ 94810757237895L;
      class_746 var11 = var2.field_1724;
      byte var10 = 0;
      if (var11 != null) {
         class_1309 var12;
         label101: {
            label100: {
               class_1297 var28;
               label105: {
                  label106: {
                     var12 = null;
                     class_239 var15 = var2.field_1765;
                     class_239 var10000 = var15;
                     if (var10 == 0) {
                        if (!(var15 instanceof class_3966)) {
                           break label106;
                        }

                        var10000 = var15;
                     }

                     class_3966 var13 = (class_3966)var10000;
                     class_1297 var23 = var13.method_17782();
                     var28 = var23;
                     if (var10 != 0) {
                        break label105;
                     }

                     if (var23 instanceof class_1309) {
                        var28 = var23;
                        break label105;
                     }
                  }

                  double var24 = 64.0;
                  Iterator var17 = var4.method_18112().iterator();

                  while (true) {
                     if (!var17.hasNext()) {
                        break label100;
                     }

                     class_1297 var18 = (class_1297)var17.next();
                     if (var10 != 0) {
                        break label101;
                     }

                     label84: {
                        label108: {
                           var28 = var18;
                           if (var10 == 0) {
                              var30 = ((var18 instanceof class_1309) ? 1 : 0);
                              if (var0 <= 1L) {
                                 break label84;
                              }

                              if ((var30 == 0)) {
                                 break label108;
                              }

                              var28 = var18;
                           }

                           class_1309 var19 = (class_1309)var28;
                           var28 = var18;
                           byte var10001 = var10;
                           if (var0 >= 0L) {
                              if (var10 == 0) {
                                 if (var18 == var11) {
                                    break label108;
                                 }

                                 var28 = var18;
                              }

                              var10001 = var10;
                           }

                           if (var10001 == 0) {
                              var30 = ((var28 instanceof class_1531) ? 1 : 0);
                              if (var3 > 0) {
                                 break label84;
                              }

                              if ((var30) != 0) {
                                 break label108;
                              }

                              var28 = var18;
                           }

                           class_746 var32 = var11;
                           if (var10 == 0) {
                              double var33;
                              var30 = (((var33 = var28.method_5858(var11) - var24) == 0.0 ? 0 : (var33 < 0.0 ? -1 : 1)));
                              if (var3 > 0) {
                                 break label84;
                              }

                              if (var30 >= 0) {
                                 break label108;
                              }

                              var28 = var18;
                              var32 = var11;
                           }

                           var24 = var28.method_5858(var32);
                           var12 = var19;
                        }

                        var30 = ((var10));
                     }

                     if ((var30) != 0) {
                        break label100;
                     }
                  }
               }

               class_1309 var14 = (class_1309)var28;
               var12 = var14;
            }

            if (var0 >= 0L && var12 == null) {
               return;
            }
         }

         class_243 var21 = var11.method_33571();
         class_243 var22 = Q(var12.method_5829(), var21, var8, var12.method_5829().method_1005());
         double var25 = var22.field_1352 - var21.field_1352;
         double var26 = var22.field_1350 - var21.field_1350;
         double var27 = Math.max(Math.sqrt(var25 * var25 + var26 * var26), 0.001);
         splash(var4, var12, var22, var25 / var27, var26 / var27, 1.0F, var5 ? 1.3F : 1.0F);
         s.put(var12.method_5628(), L);
         l.put(var12.method_5628(), new HitsplashDrawFailures.Inner_x(L, var22.method_1020(var12.method_73189()), var21, 1.0F, var5));
      }
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static void install(HitSplashModule var0, ModuleContext var1) {
      k = var0;
      Q = var1;
   }

   public static void metric(String var0) {
      if (Q != null) {
         Q.metric(var0, var0.equals("drawn") ? (double)(++A) : (double)(++q));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      clear();
      W = null;
      j = false;
      k = null;
      Q = null;
      F = 0L;
   }
   static {
      String[] var13 = new String[4];
      int var11 = 0;
      String var10 = "W%îçI½\u008d`\u008eö\u0000¥í(S\u000bÛPÿàE!d<ÚS\u009e\u0093h§C\u0005\u0003r\"¨«";
      int var12 = "W%îçI½\u008d`\u008eö\u0000¥í(S\u000bÛPÿàE!d<ÚS\u009e\u0093h§C\u0005\u0003r\"¨«".length();
      char var9 = 31;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var41;
            label65: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var14 = 0;
               var41 = var25;
               int _vf_len_1 = var10003;
               char[] var51;
               int var10004;
               if (var10003 <= 1) {
                  var51 = var25;
                  var10004 = var14;
               } else {
                  var41 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var51 = var25;
                  var10004 = var14;
               }

               while (true) {
                  var51[var10004] = (char)(var51[var10004] ^ switch (var14 % 7) {
                     case 0 -> 55;
                     case 1 -> 22;
                     case 2 -> 45;
                     case 3 -> 111;
                     case 4 -> 105;
                     case 5 -> 109;
                     default -> 23;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var51 = var41;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var51 = var41;
                     var10004 = var14;
                  }
               }
            }

            String var58 = new String(var41).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var58;
                  if ((var17 += var9) >= var12) {
                     h = var13;
                     i = new String[4];
                     long var0 = 135794525619007L;
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "`T;/\u009a#Ë³*$¡ú+ªÙÝ\týâS_\"+p$Cö%\fcJ\u0090È\u0004\u008a¿\u0001\u000ftº";
                     int var5 = "`T;/\u009a#Ë³*$¡ú+ªÙÝ\týâS_\"+p$Cö%\fcJ\u0090È\u0004\u008a¿\u0001\u000ftº".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var32 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var32 = var3++;
                        long var47 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var59 = -1;

                        while (true) {
                           long var62 = var47 ^ var0;
                           switch (var59) {
                              case 0:
                                 var19[var32] = var62;
                                 if (var2 >= var5) {
                                    G = var6;
                                    K = new Integer[7];
                                    short var20 = 19084;
                                    m = 128;
                                    short var21 = 19773;
                                    O = 104;
                                    short var22 = 23256;
                                    H = 96;
                                    short var23 = 1380;
                                    e = 16;
                                    u = new ArrayList<>();
                                    T = new ArrayList<>();
                                    l = new Int2ObjectOpenHashMap();
                                    s = new Int2DoubleOpenHashMap();
                                    B = new Matrix4f();
                                    D = new Matrix4f();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var32] = var62;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "êùø5\u000bFãVâÑ1âs´ä\f";
                                 var5 = "êùø5\u000bFãVâÑ1âs´ä\f".length();
                                 var2 = 0;
                           }

                           int var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var32 = var3++;
                           var47 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  if (var11 >= var13.length) {
                     h = var13;
                     i = new String[4];
                     G = new long[7];
                     K = new Integer[7];
                     m = 128;
                     O = 104;
                     H = 96;
                     e = 16;
                     u = new ArrayList<>();
                     T = new ArrayList<>();
                     l = new Int2ObjectOpenHashMap();
                     s = new Int2DoubleOpenHashMap();
                     B = new Matrix4f();
                     D = new Matrix4f();
                     break label70;
                  }
                  var13[var11++] = var58;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "ÂZ»Eî&\u0083`ÉÖð\u009fÊ¸Üqu¾a\u0012Õùoq\r/A§Î*¦ª\u008d\u0080K.\u001b\n";
                  var12 = "ÂZ»Eî&\u0083`ÉÖð\u009fÊ¸Üqu¾a\u0012Õùoq\r/A§Î*¦ª\u008d\u0080K.\u001b\n".length();
                  var9 = 24;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   static final class Inner_a {
      static final float d = 0.16F;
      double i;
      double D;
      double l;
      double P;
      double r;
      double f;
      final float n;
      final float G;
      final boolean N;
      double h;
      boolean b;

      Inner_a(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, boolean var15) {
         this.i = var1;
         this.D = var3;
         this.l = var5;
         this.P = var7;
         this.r = var9;
         this.f = var11;
         this.n = var13;
         this.G = var14;
         this.N = var15;
      }
   }

   static final class Inner_w {
      final double M;
      final double z;
      final double o;
      final float t;
      final float a;
      final float p;
      final int Y;
      final boolean f;
      final float Q;
      double i;
      float q;
      double e;
      double T = -1.0;

      Inner_w(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10, boolean var11, float var12) {
         this.M = var1;
         this.z = var3;
         this.o = var5;
         this.t = var7;
         this.a = (float)Math.cos((double)var8);
         this.p = (float)Math.sin((double)var8);
         this.Y = var9 + (var10 ? 8 : 0);
         this.f = var11;
         this.Q = var12;
      }

      float flare(double var1) {
         return this.q * (float)Math.exp(-(var1 - this.e) / 0.9F);
      }

      float life(double var1, float var3) {
         float var4 = (float)((var1 - this.i) / (double)var3);
         if (this.T >= 0.0) {
            var4 = Math.max(var4, 0.7F) + (float)(var1 - this.T) / 0.5F * 0.3F;
         }

         return var4;
      }

      float heat(double var1, float var3) {
         float var4 = (float)(var1 - this.i);
         float var5 = this.life(var1, var3);
         float var6 = 0.32F + 0.68F * (float)Math.exp((double)(-var4 / 1.3F)) + this.flare(var1);
         return var6 * this.Q * (this.f ? 1.0F : 0.45F) * (1.0F - dev.purxiy.features.hitsplash.HitsplashDrawFailures.smoothstep(0.55F, 1.0F, var5));
      }
   }

   private static record Inner_x(double Z, class_243 A, class_243 B, float D, boolean N) {
      public double at() {
         return this.Z;
      }

      public class_243 offset() {
         return this.A;
      }

      public class_243 eye() {
         return this.B;
      }

      public float charge() {
         return this.D;
      }

      public boolean crit() {
         return this.N;
      }
   }
}
