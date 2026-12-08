package dev.purxiy.features.mount;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1109;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2398;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3675;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5498;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Vector3f;

public final class MountSounds2 {
   private static final MountHelper_Q9 E;
   private static final MountHelper_QK O;
   private static final MountHelper_L p;
   private static final MountHelper_Q_ x;
   private static class_638 q;
   private static class_243 y;
   private static class_243 N;
   private static class_243 t;
   private static class_243 S;
   private static String i;
   private static MountVehicles.w C;
   private static class_5498 u;
   private static int b;
   private static float H;
   private static float W;
   private static float l;
   private static boolean z;
   private static boolean B;
   private static boolean I;
   private static final List<Vector3f> P;
   private static float[] a;
   private static String r;
   private static String o;
   private static int A;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;

   private MountSounds2() {
   }

   public static MountVehicles.w spec() {
      String var0 = dev.purxiy.features.mount.MountDrawn.K.u.get();
      if (C == null || !var0.equals(i)) {
         i = var0;
         C = MountVehicles.get(var0);
      }

      return C;
   }

   public static void tick(class_310 var0) {
      long var1 = 128796687313692L;
      long var3 = var1 ^ 57816350325851L;
      long var5 = var1 ^ 16723142343361L;
      long var7 = var1 ^ 23231103171963L;
      long var9 = var1 ^ 123838541886142L;
      if (q != var0.field_1687) {
         clear();
         q = var0.field_1687;
      }

      if (!available(var0)) {
         clear();
      } else if (var0.method_1493()) {
         dev.purxiy.features.mount.MountSounds.stop();
      } else {
         b++;
         if (A > 0) {
            A--;
         }

         String var11 = dev.purxiy.features.mount.MountDrawn.K.u.get();
         if (!var11.equals(i)) {
            boolean var12 = E.visible();
            spec();
            if (var12) {
               clear();
               summon();
            }
         }

         MountVehicles.w var23 = spec();
         if (!var11.equals(r) && MountPipeline3.acquire(var23.id()) != null) {
            r = var11;
         }

         MountPipeline.warmUp();
         if (!E.visible()) {
            t = var0.field_1724.method_73189();
            dev.purxiy.features.mount.MountSounds.stop();
         } else {
            class_243 var13 = var0.field_1724.method_73189();
            class_243 var14 = t == null ? class_243.field_1353 : var13.method_1020(t);
            double var15 = var14.method_37267();
            if (t != null && var13.method_1025(t) > 64.0) {
               clear();
            } else {
               t = var13;
               boolean var17 = controlsAvailable(var0);
               if (E.riding() && var17 && var0.field_1690.field_1832.method_1434()) {
                  dismount();
               }

               boolean var18 = entering();
               if (var18 && !I && var23.kind() == MountVehicles.k.M && E.boarding(1.0F) > 0.62F) {
                  I = true;
                  e(class_3417.field_14819, 0.72F, var3, 0.55F);
               }

               if (E.riding() && !var18 && !B) {
                  B = true;
                  dev.purxiy.features.mount.MountSounds.start(var23);
               }

               if (E.riding() && var0.field_1724.method_31549().field_7479) {
                  var0.field_1724.method_31549().field_7479 = false;
                  var0.field_1724.method_7355();
               }

               N = y;
               boolean var19 = var0.field_1724.method_24828() || !x.airborne();
               if (E.riding()) {
                  float var20 = var17 && !var18
                     ? (float)((var0.field_1690.field_1913.method_1434() ? 1 : 0) - (var0.field_1690.field_1849.method_1434() ? 1 : 0))
                     : 0.0F;
                  p.tick(0.05F, var18 ? 0.0 : var14.field_1352, var18 ? 0.0 : var14.field_1350, var20, var19, var17 && !var18, var23);
                  E.tickDriving(0.05F, var18 ? 0.0F : (float)(var15 * 20.0), p.yaw(1.0F), p.steering(1.0F), false);
               } else {
                  E.tick(0.05F, 0.0F, E.yaw(1.0F), false);
               }

               float var24 = var17 && !var18
                  ? (float)((var0.field_1690.field_1894.method_1434() ? 1 : 0) - (var0.field_1690.field_1881.method_1434() ? 1 : 0))
                  : 0.0F;
               W = var24;
               int var21 = O.gear();
               MountHelper_QK var10000 = O;
               boolean var10002 = E.riding() && !var18;
               float var10005 = var18 ? 0.0F : (float)(var15 * 20.0);
               float var10006 = p.signedDistance() * 20.0F;
               float var10007 = -p.steering(1.0F);
               float var10008 = dev.purxiy.features.mount.MountDrawn.K.E.floatValue();
               var10000.tick(
                  0.05F, var10002, var23, var24, var10005, var10006, var10007, var10008, dev.purxiy.features.mount.MountDrawn.K.y.is("Manual"), x.landing(1.0F)
               );
               if (O.gear() != var21 && var17) {
                  dev.purxiy.features.mount.MountSounds.shift();
                  n(var0, var7);
               }

               l += 0.05F;
               z = E.riding() && !var18 && var17 && var0.field_1724.method_24828() && var24 != 0.0F && i(var0, var5, var23, var24);
               if (E.riding()) {
                  float var22 = E.boarding(1.0F);
                  if (var22 >= 0.999F) {
                     y = var13;
                  } else if (var22 > 0.8F || var13.method_1025(y) < 0.09) {
                     y = y.method_35590(var13, 0.36);
                  }

                  if (var17 && !var18) {
                     j(var0, var15, var9, var23);
                  }
               } else {
                  if (S != null) {
                     y = y.method_35590(S, 0.22);
                     if (y.method_1025(S) < 4.0E-4) {
                        y = S;
                        S = null;
                     }
                  }

                  class_243 var25 = y.method_1020(N);
                  p.tick(0.05F, var25.field_1352, var25.field_1350, 0.0F, false, false, var23);
                  if (var13.method_1025(y) > 16384.0) {
                     clear();
                  }
               }

               if (E.visible()) {
                  x.tick(var0, var23, y, yaw(1.0F), E.riding() ? var13.field_1351 : (x.ready() ? (double)x.y(1.0F) : y.field_1351), E.riding());
                  dev.purxiy.features.mount.MountSounds.tick(
                     var0,
                     E.riding() && var17 && !var18,
                     var23,
                     O.rpm(1.0F),
                     O.throttle(1.0F),
                     O.startup(1.0F),
                     O.gear(),
                     E.speed(),
                     O.stunt(1.0F),
                     p.steering(1.0F)
                  );
               }
            }
         }
      }
   }

   public static boolean available(class_310 var0) {
      return dev.purxiy.features.mount.MountDrawn.K.enabled()
         && var0.field_1687 != null
         && var0.field_1724 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && !var0.field_1724.method_5765()
         && !var0.field_1724.method_6113()
         && !var0.field_1724.method_6128()
         && !var0.field_1724.method_5681()
         && !var0.field_1724.method_5869();
   }

   public static void keyAction() {
      class_310 var0 = class_310.method_1551();
      if (available(var0) && var0.field_1755 == null && var0.method_18506() == null && var0.method_1569() && var0.field_1729.method_1613()) {
         boolean var1 = class_3675.method_15987(var0.method_22683(), 342) || class_3675.method_15987(var0.method_22683(), 346);
         if (var1) {
            cycle();
         } else {
            summon();
         }
      }
   }

   public static void boardAction() {
      if (controlsAvailable(class_310.method_1551()) && E.visible()) {
         interact();
      }
   }

   public static void interact() {
      long var0 = 6564380137859L;
      long var2 = var0 ^ 6417063471942L;
      long var4 = (var0 ^ 118417532987175L) >>> 16;
      int var6 = (int)((var0 ^ 118417532987175L) << 48 >>> 48);
      class_310 var7 = class_310.method_1551();
      if (available(var7)) {
         if (!E.visible()) {
            summon();
         } else if (E.riding()) {
            dismount();
         } else {
            MountVehicles.w var8 = spec();
            float var9 = C(var8, d(var7.field_1724.method_33571()), var2);
            if (!E.enter(canEnter(), var9)) {
               char var10001 = (char)var6;
               u(var4, var10001, "Come closer to your ride");
            } else {
               O.enter(var8);
               p.heading(E.yaw(1.0F));
               if (var7.field_1724.method_31549().field_7479) {
                  var7.field_1724.method_31549().field_7479 = false;
                  var7.field_1724.method_7355();
               }

               var7.field_1724.method_5728(false);
               H = p.yaw(1.0F) - MountHelper_Q9.wrap(p.yaw(1.0F) - var7.field_1724.method_36454());
               W = 0.0F;
               I = false;
               B = false;
               dev.purxiy.features.mount.MountSpotify.boot();
               if (dev.purxiy.features.mount.MountDrawn.K.q.enabled()) {
                  u = var7.field_1690.method_31044();
                  var7.field_1690.method_31043(class_5498.field_26664);
               }

               S = null;
               t = var7.field_1724.method_73189();
               A = 0;
            }
         }
      }
   }

   private static Vector3f d(class_243 var0) {
      class_243 var1 = var0.method_1020(renderPosition(1.0F));
      double var2 = Math.toRadians((double)E.yaw(1.0F));
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      return new Vector3f(
         (float)(var1.field_1352 * var4 + var1.field_1350 * var6), (float)var1.field_1351, (float)(-var1.field_1352 * var6 + var1.field_1350 * var4)
      );
   }

   private static float C(MountVehicles.w var0, Vector3f var1, long var2) {
      Vector3f var5 = var0.eye();
      Vector3f var6 = var0.seat();
      boolean var4 = false;
      float var10000 = var1.x;
      if (!var4) {
         var10000 = var1.x >= 0.0F ? 1.0F : -1.0F;
      }

      float var7 = var10000;
      P.clear();
      P.add(var1);
      MountVehicles.w var10 = var0;
      if (!var4) {
         if (var0.kind() != MountVehicles.k.M) {
            P.add(new Vector3f(var7 * 0.55F, var5.y + 0.16F, var6.z - 0.02F));
            P.add(new Vector3f(var7 * 0.14F, var5.y + 0.14F, var6.z + 0.05F));
            P.add(new Vector3f(var5));
            return 0.85F;
         }

         var10 = var0;
      }

      float var8 = var10.halfWidth();
      float var9 = var5.z + 0.08F;
      if (var2 >= 0L) {
         P.add(new Vector3f(var7 * (var8 + 0.14F), var5.y + 0.07F, var9));
         if (!var4) {
            List var11 = P;
            if (var2 > 1L) {
               P.add(new Vector3f(var7 * (var8 - 0.16F), var5.y - 0.05F, var9 - 0.02F));
               if (var7 > 0.0F) {
                  P.add(new Vector3f(var5));
                  return 1.2F;
               }

               P.add(new Vector3f(-var5.x, var5.y, var5.z));
               P.add(new Vector3f(-var5.x * 0.4F, var5.y - 0.04F, var5.z - 0.01F));
               var11 = P;
            }

            var11.add(new Vector3f(var5));
         }
      }

      return 2.0F;
   }

   public static boolean entering() {
      return E.riding() && E.boarding(1.0F) < 1.0F;
   }

   static Vector3f entryEye(float var0, Vector3f var1) {
      if (P.size() < 2) {
         return var1.set(spec().eye());
      } else {
         float var2 = Math.clamp(E.boarding(var0), 0.0F, 1.0F);
         int var3 = P.size() - 1;
         float var4 = var2 * var2 * (3.0F - 2.0F * var2) * (float)var3;
         int var5 = Math.min(var3 - 1, (int)var4);
         float var6 = var4 - (float)var5;
         float var7 = var6 * var6;
         float var8 = var7 * var6;
         Vector3f var9 = P.get(Math.max(0, var5 - 1));
         Vector3f var10 = P.get(var5);
         Vector3f var11 = P.get(var5 + 1);
         Vector3f var12 = P.get(Math.min(var3, var5 + 2));
         return var1.set(
            p(var9.x, var10.x, var11.x, var12.x, var6, var7, var8),
            p(var9.y, var10.y, var11.y, var12.y, var6, var7, var8),
            p(var9.z, var10.z, var11.z, var12.z, var6, var7, var8)
         );
      }
   }

   private static float p(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      return 0.5F
         * (2.0F * var1 + (var2 - var0) * var4 + (2.0F * var0 - 5.0F * var1 + 4.0F * var2 - var3) * var5 + (3.0F * var1 - var0 - 3.0F * var2 + var3) * var6);
   }

   public static void frame(float var0) {
      class_310 var1 = class_310.method_1551();
      if (entering() && var1.field_1724 != null && var1.field_1690.method_31044().method_31034()) {
         float var2 = var1.field_1724.method_36455();
         var1.field_1724.method_36457(var2 + (8.0F - var2) * (1.0F - (float)Math.exp((double)(-var0 * 5.0F))));
      }
   }

   public static void devCamera(float[] var0) {
      a = var0;
   }

   public static float[] devCamera() {
      return a;
   }

   public static void summon() {
      long var0 = 17018388337430L;
      long var2 = var0 ^ 86641791435857L;
      long var4 = (var0 ^ 106864147377586L) >>> 16;
      int var6 = (int)((var0 ^ 106864147377586L) << 48 >>> 48);
      long var7 = var0 ^ 127502611837810L;
      long var9 = var0 ^ 105940383117435L;
      class_310 var14 = class_310.method_1551();
      if (available(var14)) {
         MountVehicles.w var15 = spec();
         float var10002 = var14.field_1724.method_36454();
         double[] var10003 = new double[]{0.0, 45.0, -45.0, 90.0, -90.0, 180.0};
         double var11 = Math.max(3.2, (double)var15.halfLength() * 0.5 + 1.9);
         double[] var13 = var10003;
         class_243 var16 = k(var14, var15, var10002, var7, var13, var11);
         if (var16 == null) {
            char var10001 = (char)var6;
            int var21 = -1727895810 + -2511;
            int var22 = -1727895810 + -4499;
            u(var4, var10001, "Find a flat, open space to summon your ride");
         } else {
            K(var9);
            dev.purxiy.features.mount.MountSounds.stop();
            O.reset();
            x.reset();
            W = 0.0F;
            N = var16;
            y = var16;
            MountISO885912.reset();
            S = null;
            float var17 = var14.field_1724.method_36454() + 160.0F;
            E.summon(var17);
            p.reset(var17);
            t = var14.field_1724.method_73189();
            e(class_3417.field_26980, 0.85F, var2, 0.7F);
            if (dev.purxiy.features.mount.MountDrawn.K.b.enabled()) {
               for (int var18 = 0; var18 < 28; var18++) {
                  double var19 = (double)var18 * Math.PI * 2.0 / 28.0;
                  var14.field_1687
                     .method_8406(
                        class_2398.field_11207,
                        var16.field_1352 + Math.cos(var19) * 1.4,
                        var16.field_1351 + 0.12,
                        var16.field_1350 + Math.sin(var19) * 1.4,
                        0.0,
                        0.022,
                        0.0
                     );
               }
            }

            A = 0;
         }
      }
   }

   private static class_243 k(class_310 var0, MountVehicles.w var1, float var2, long var3, double[] var5, double var6) {
      double var9 = Math.toRadians((double)var2);
      byte var8 = 0;
      double[] var11 = var5;
      int var12 = var5.length;
      int var13 = 0;

      while (var13 < var12) {
         byte var10000;
         label99: {
            label98: {
               double var14 = var11[var13];
               double var16 = var9 + Math.toRadians(var14);
               double var18 = var0.field_1724.method_23317() - Math.sin(var16) * var6;
               double var20 = var0.field_1724.method_23321() + Math.cos(var16) * var6;
               class_2338 var22 = class_2338.method_49637(var18, var0.field_1724.method_23318(), var20);
               label97:
               if (var0.field_1687.method_22340(var22)) {
                  class_243 var23 = new class_243(var18, var0.field_1724.method_23318() + 1.5, var20);
                  var10000 = var8;
                  if (var3 <= 1L) {
                     break label99;
                  }

                  if (var8 != 0) {
                     break label98;
                  }

                  class_3965 var24 = var0.field_1687
                     .method_17742(new class_3959(var23, var23.method_1031(0.0, -4.5, 0.0), class_3960.field_17558, class_242.field_1347, var0.field_1724));
                  class_3965 var47 = var24;
                  if (var3 >= 0L) {
                     if (var24.method_17783() != class_240.field_1332) {
                        break label97;
                     }

                     var47 = var24;
                  }

                  label90:
                  if (var47.method_17780() == class_2350.field_11036 && var0.field_1687.method_8316(var24.method_17777()).method_15769()) {
                     class_243 var25 = var24.method_17784();
                     double var26 = (double)var1.halfWidth();
                     double var28 = (double)var1.halfLength();
                     double var30 = (double)var1.height();
                     double var32 = var9 + Math.toRadians(160.0);
                     double var34 = Math.abs(Math.cos(var32)) * var26 + Math.abs(Math.sin(var32)) * var28;
                     double var36 = Math.abs(Math.sin(var32)) * var26 + Math.abs(Math.cos(var32)) * var28;
                     class_238 var38 = new class_238(
                        var25.field_1352 - var34,
                        var25.field_1351 + 0.05,
                        var25.field_1350 - var36,
                        var25.field_1352 + var34,
                        var25.field_1351 + var30,
                        var25.field_1350 + var36
                     );
                     int var48 = ((var0.field_1687.method_8587(var0.field_1724, var38)) ? 1 : 0);
                     if (var8 == 0) {
                        if ((var48 == 0)) {
                           break label90;
                        }

                        var48 = 1;
                     }

                     boolean var39 = ((var48) != 0);
                     int var40 = 0;

                     label109: {
                        while (var40 < 4) {
                           var48 = var8;
                           if (var3 > 1L) {
                              if (var8 != 0) {
                                 break label98;
                              }

                              var48 = var40 % 2;
                           }

                           double var41 = (var48 == 0 ? -0.72 : 0.72) * var26;
                           double var43 = (var40 < 2 ? -0.72 : 0.72) * var28;
                           byte var50 = var8;
                           class_243 var45 = var25.method_1031(
                              var41 * Math.cos(var32) - var43 * Math.sin(var32), 0.25, var41 * Math.sin(var32) + var43 * Math.cos(var32)
                           );
                           class_3965 var46 = var0.field_1687
                              .method_17742(
                                 new class_3959(var45, var45.method_1031(0.0, -0.7, 0.0), class_3960.field_17558, class_242.field_1348, var0.field_1724)
                              );
                           if (var3 > 0L) {
                              if (var8 == 0) {
                                 if (var46.method_17783() != class_240.field_1332) {
                                    var48 = ((false) ? 1 : 0);
                                    if (var3 <= 0L) {
                                       break label109;
                                    }

                                    var39 = false;
                                    if (var8 == 0) {
                                       break;
                                    }
                                 }

                                 var40++;
                              }

                              var50 = var8;
                           }

                           if (var50 != 0) {
                              break;
                           }
                        }

                        if (var3 < 0L) {
                           break label98;
                        }

                        var48 = ((var39) ? 1 : 0);
                     }

                     if ((var48) != 0) {
                        return var25;
                     }
                  }
               }

               var13++;
            }

            var10000 = var8;
         }

         if (var10000 != 0) {
            break;
         }
      }

      return null;
   }

   public static boolean canEnter() {
      class_310 var0 = class_310.method_1551();
      MountVehicles.w var1 = spec();
      double var2 = Math.max(3.4, (double)var1.halfLength() + 0.9);
      if (E.visible() && !E.riding() && available(var0) && !(var0.field_1724.method_5707(y) > var2 * var2)) {
         class_243 var4 = y.method_1031(0.0, 0.7, 0.0);
         class_3965 var5 = var0.field_1687
            .method_17742(new class_3959(var0.field_1724.method_33571(), var4, class_3960.field_17558, class_242.field_1348, var0.field_1724));
         return var5.method_17783() == class_240.field_1333 || var5.method_17784().method_1025(var4) < 0.25;
      } else {
         return false;
      }
   }

   public static void dismount() {
      long var0 = 99971246413243L;
      long var2 = var0 ^ 42196908537311L;
      long var4 = var0 ^ 59150603892438L;
      if (E.riding()) {
         class_310 var9 = class_310.method_1551();
         MountVehicles.w var10 = spec();
         E.leave();
         O.leave();
         W = 0.0F;
         dev.purxiy.features.mount.MountSounds.stop();
         float var10002 = E.yaw(1.0F) - 160.0F;
         double[] var10003 = new double[]{160.0, 0.0, -20.0, 20.0, 90.0, -90.0};
         double var6 = (double)var10.halfLength() + 1.1;
         double[] var8 = var10003;
         S = k(var9, var10, var10002, var2, var8, var6);
         K(var4);
         A = 0;
      }
   }

   public static void cycle() {
      MountModule var0 = dev.purxiy.features.mount.MountDrawn.K;
      List var1 = var0.u.modes();
      String var2 = (String)var1.get((var1.indexOf(var0.u.get()) + 1) % var1.size());
      clear();
      var0.selectStyle(var2);
      spec();
      summon();
   }

   public static void clear() {
      long var0 = 18929430103174L;
      long var2 = var0 ^ 138637617391595L;
      E.clear();
      O.reset();
      x.reset();
      p.reset(0.0F);
      W = 0.0F;
      H = 0.0F;
      dev.purxiy.features.mount.MountSounds.stop();
      K(var2);
      t = null;
      S = null;
      A = 0;
      MountISO885912.reset();
   }

   private static void K(long var0) {
      boolean var2 = false;
      if (u != null) {
         label16: {
            class_310 var3 = class_310.method_1551();
            class_310 var10000 = var3;
            if (var0 >= 0L) {
               if (var3.field_1690.method_31044() != class_5498.field_26664) {
                  break label16;
               }

               var10000 = var3;
            }

            var10000.field_1690.method_31043(u);
         }

         u = null;
      }
   }

   private static void j(class_310 var0, double var1, long var3, MountVehicles.w var5) {
      boolean var6 = false;
      if (dev.purxiy.features.mount.MountDrawn.K.b.enabled() && var5.hasEngine()) {
         int var17;
         label91: {
            label97: {
               boolean var10001;
               label89: {
                  label98: {
                     label87:
                     if (!var5.bike()) {
                        float var10000 = p.steering(1.0F);
                        if (var3 > 1L) {
                           var10000 = Math.abs(var10000);
                        }

                        if (var3 >= 0L) {
                           if (!(var10000 > 0.75F)) {
                              break label87;
                           }

                           var10000 = E.speed();
                        }

                        float var21;
                        var17 = (var21 = var10000 - 4.6F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
                        if (var3 > 0L) {
                           if (var17 <= 0) {
                              break label87;
                           }

                           var17 = b;
                        }

                        var10001 = false;
                        if (var3 < 1L) {
                           break label89;
                        }

                        if (false) {
                           break label98;
                        }

                        var17 %= 2;
                        if (var3 >= 1L) {
                           if (var17 != 0) {
                              break label87;
                           }

                           var17 = 2;
                        }

                        for (int var7 = var17; var7 < 4; var7++) {
                           MountVehicles.t var8 = var5.wheels()[var7];
                           if (var8 != null) {
                              class_243 var9 = f(var8.center().x, 0.05F, var8.center().z);
                              var0.field_1687.method_8406(class_2398.field_11204, var9.field_1352, var9.field_1351, var9.field_1350, 0.0, 0.01, 0.0);
                           }
                        }
                     }

                     if (var3 <= 1L) {
                        break label97;
                     }

                     float var22;
                     var17 = (var22 = O.throttle(1.0F) - 0.45F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                  }

                  var10001 = false;
               }

               if (var10001) {
                  break label91;
               }

               if (var17 <= 0 && !(O.stunt(1.0F) > 0.2F)) {
                  short var19 = 6579;
                  long var20 = 5888642493730398329L ^ var3;
                  var17 = 7;
                  break label91;
               }
            }

            var17 = 2;
         }

         int var15 = var17;
         if (b % var15 == 0) {
            double var16 = Math.toRadians((double)yaw(1.0F));

            for (Vector3f var11 : var5.exhausts()) {
               class_243 var12 = f(var11.x, var11.y, var11.z);
               double var13 = 0.028 + (double)O.throttle(1.0F) * 0.055 + (double)O.stunt(1.0F) * 0.025;
               var0.field_1687
                  .method_8406(
                     class_2398.field_11251, var12.field_1352, var12.field_1351, var12.field_1350, Math.sin(var16) * var13, 0.012, -Math.cos(var16) * var13
                  );
               if (false) {
                  break;
               }
            }
         }
      }
   }

   private static void n(class_310 var0, long var1) {
      MountVehicles.w var4 = spec();
      boolean var3 = false;
      int var10000 = ((dev.purxiy.features.mount.MountDrawn.K.b.enabled()) ? 1 : 0);
      if (!var3) {
         if (var10000 == 0) {
            return;
         }

         float var8;
         var10000 = (var8 = O.rpm(1.0F) - 0.5F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
      }

      if (var10000 >= 0) {
         for (Vector3f var6 : var4.exhausts()) {
            class_243 var7 = f(var6.x, var6.y, var6.z - 0.05F);
            var0.field_1687.method_8406(class_2398.field_27783, var7.field_1352, var7.field_1351, var7.field_1350, 0.0, 0.003, 0.0);
            if (var3) {
               break;
            }
         }
      }
   }

   private static class_243 f(float var0, float var1, float var2) {
      return MountPipeline.worldPoint(var0, var1, var2, 1.0F);
   }

   private static boolean i(class_310 var0, long var1, MountVehicles.w var3, float var4) {
      double var6 = Math.toRadians((double)yaw(1.0F));
      boolean var5 = false;
      double var8 = -Math.sin(var6) * (double)var4;
      double var10 = Math.cos(var6) * (double)var4;
      class_243 var12 = var0.field_1724.method_73189();
      class_238 var13 = var0.field_1724.method_5829();
      double[] var14 = new double[]{0.45, 0.85};
      int var15 = var14.length;
      int var16 = 0;

      boolean var10000;
      while (true) {
         if (var16 < var15) {
            double var17 = var14[var16];
            class_238 var19 = var13.method_989(var8 * var17, 0.07, var10 * var17);
            var10000 = var0.field_1687.method_8587(var0.field_1724, var19);
            if (var5) {
               break;
            }

            if (!var10000) {
               class_238 var20 = var13.method_989(var8 * var17, 1.15, var10 * var17);
               class_638 var21 = var0.field_1687;
               class_746 var10001 = var0.field_1724;
               if (!var5) {
                  if (!var0.field_1687.method_8587(var0.field_1724, var20)) {
                     return false;
                  }

                  var21 = var0.field_1687;
                  var10001 = var0.field_1724;
               }

               var10000 = var21.method_8587(var10001, var13.method_989(0.0, 1.25, 0.0));
               if (var5) {
                  return var10000;
               }

               if (var10000) {
                  return true;
               }

               return false;
            }

            var16++;
            if (!var5) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   public static boolean controlsAvailable(class_310 var0) {
      return available(var0)
         && var0.field_1755 == null
         && var0.method_18506() == null
         && !var0.method_1493()
         && var0.method_1569()
         && var0.field_1729.method_1613();
   }

   public static void action() {
      long var0 = 123289133336643L;
      long var2 = var0 ^ 87752544188320L;
      class_310 var4 = class_310.method_1551();
      if (mounted() && controlsAvailable(var4)) {
         MountVehicles.w var5 = spec();
         if (var5.kind() == MountVehicles.k.g) {
            dev.purxiy.features.mount.MountSounds.horn();
         } else {
            if (O.action()) {
               dev.purxiy.features.mount.MountSounds.stunt(var5);
               p(actionLabel(), var2);
            }
         }
      }
   }

   public static void horn() {
      if (mounted() && controlsAvailable(class_310.method_1551())) {
         dev.purxiy.features.mount.MountSounds.horn();
      }
   }

   public static void shift(int var0) {
      long var1 = 103489868065132L;
      long var3 = (var1 ^ 53140651251656L) >>> 16;
      int var5 = (int)((var1 ^ 53140651251656L) << 48 >>> 48);
      long var6 = var1 ^ 107690316846735L;
      long var8 = var1 ^ 68292760813323L;
      class_310 var10 = class_310.method_1551();
      if (mounted() && controlsAvailable(var10)) {
         if (O.shift(var0)) {
            boolean var11 = !dev.purxiy.features.mount.MountDrawn.K.y.is("Manual");
            dev.purxiy.features.mount.MountDrawn.K.y.set("Manual");
            dev.purxiy.features.mount.MountSounds.shift();
            n(var10, var8);
            if (var11) {
               int var10000 = O.gear();
               u(var3, (char)var5, "Manual · Gear " + var10000);
            } else {
               int var12 = O.gear();
               p("Manual · Gear " + var12, var6);
            }
         }
      }
   }

   public static float inputScale() {
      class_310 var2 = class_310.method_1551();
      if (mounted()
         && dev.purxiy.features.mount.MountDrawn.K.x.enabled()
         && controlsAvailable(var2)
         && var2.field_1724.method_24828()
         && !var2.field_1724.method_31549().field_7479) {
         return O.inputScale(dev.purxiy.features.mount.MountDrawn.K.y.is("Manual"));
      } else {
         return 1.0F;
      }
   }

   public static boolean driving() {
      return mounted() && available(class_310.method_1551());
   }

   public static boolean wantsHop() {
      return z;
   }

   public static class_241 drivingInput(class_241 var0) {
      long var1 = 72938026838082L;
      long var3 = var1 ^ 71432795725836L;
      if (!driving()) {
         return var0;
      } else {
         class_310 var5 = class_310.method_1551();
         if (!controlsAvailable(var5)) {
            return class_241.field_1340;
         } else if (entering()) {
            return M(var3, var5);
         } else {
            MountHelper_L.s var6 = p.input(var0.field_1342, var5.field_1724.method_36454());
            return new class_241(var6.sideways(), var6.forward());
         }
      }
   }

   private static class_241 M(long var0, class_310 var2) {
      class_243 var4 = y.method_1020(var2.field_1724.method_73189());
      double var5 = var4.method_37267();
      boolean var3 = false;
      double var10000 = var5;
      if (!var3) {
         double var10001 = 0.12;
         if (var0 >= 1L) {
            if (var5 < 0.12) {
               return class_241.field_1340;
            }

            var10000 = 1.0;
            var10001 = var5 / 0.45;
         }

         var10000 = Math.min(var10000, var10001);
      }

      float var7 = (float)var10000;
      double var8 = Math.toRadians((double)MountHelper_Q9.wrap((float)Math.toDegrees(Math.atan2(-var4.field_1352, var4.field_1350)) - var2.field_1724.method_36454()));
      return new class_241((float)(-Math.sin(var8)) * var7, (float)Math.cos(var8) * var7);
   }

   public static float cameraYawOffset(float var0) {
      if (!driving()) {
         return 0.0F;
      } else {
         float var1 = p.yaw(var0) - H;
         if (!entering()) {
            return var1;
         } else {
            float var2 = Math.clamp((boarding(var0) - 0.08F) / 0.8F, 0.0F, 1.0F);
            return var1 * var2 * var2 * (3.0F - 2.0F * var2);
         }
      }
   }

   public static float speedKmh(float var0) {
      return driving() ? p.speedKmh(var0) : 0.0F;
   }

   public static int dashboardGear() {
      if (driving() && !(startup(1.0F) < 0.1F)) {
         if (!(p.signedDistance() < -0.001F) && (!(W < 0.0F) || !(p.speedKmh(1.0F) < 2.5F))) {
            return W == 0.0F && p.speedKmh(1.0F) < 0.2F ? 0 : gear();
         } else {
            return -1;
         }
      } else {
         return 0;
      }
   }

   public static String actionLabel() {
      long var0 = 106534401789652L;
      String var2;
      switch (spec().kind()) {
         case b:
            int var4 = -2033026770 - -((char)-14407);
            int var6 = 2033026770 - (char)-9928;
            int var8 = (int)var0;
            var2 = "Wheelie";
            break;
         case g:
            int var3 = -2033026770 - -((char)-14399);
            int var5 = -2033026770 - -((char)-26151);
            int var7 = (int)var0;
            var2 = "Bell";
            break;
         default:
            var2 = "Rev engine";
      }

      return var2;
   }

   public static float throttle(float var0) {
      return O.throttle(var0);
   }

   public static float rpm(float var0) {
      return O.rpm(var0);
   }

   public static float startup(float var0) {
      return O.startup(var0);
   }

   public static float stunt(float var0) {
      return O.stunt(var0);
   }

   public static float brake(float var0) {
      return O.brake(var0);
   }

   public static int gear() {
      return O.gear();
   }

   public static float actionCooldown() {
      return O.cooldown();
   }

   public static float demand() {
      return W;
   }

   public static float indicatorClock() {
      return l;
   }

   public static void pose(MountISO88591 var0, float var1) {
      MountVehicles.w var2 = spec();
      var0.P = yaw(var1);
      var0.s = x.pitch(var1);
      var0.u = x.roll(var1);
      var0.W = Math.clamp(O.pitch(var1), -0.06F, 0.06F);
      var0.B = O.bank(var1);
      float var3 = (float)Math.sin((double)startup(var1) * Math.PI) * (float)Math.sin((double)(time(var1) * 32.0F)) * 0.006F;
      float var4 = var2.hasEngine() && mounted() ? (float)Math.sin((double)(time(var1) * 44.0F)) * 0.0014F * (1.0F - Math.min(1.0F, speed() / 3.0F)) : 0.0F;
      var0.j = O.heave(var1) + var3 + var4 + (var2.bike() ? 0.0F : (float)Math.sin((double)(time(var1) * 11.0F)) * 0.004F * Math.min(1.0F, speed() / 5.6F));
      float var5 = var2.kind() == MountVehicles.k.b ? 0.15F : (var2.kind() == MountVehicles.k.g ? -0.075F : 0.0F);
      var0.E = -O.lean(var1) + var5 * (1.0F - boarding(var1));
      var0.r = var2.kind() == MountVehicles.k.b ? O.stunt(var1) * 0.62F : 0.0F;
      var0.v = p.steering(var1);
      var0.G = p.angleRadians(var2, var1);
      var0.H = p.crank(var1);
      var0.l = 0.0F;

      for (int var6 = 0; var6 < 4; var6++) {
         var0.p[var6] = p.spin(var6, var1);
         var0.L[var6] = x.travel(var6, var1);
      }

      var0.n = speedKmh(var1);
      var0.i = rpm(var1);
   }

   private static void e(class_3414 var0, float var1, long var2, float var4) {
      MountModule var6 = dev.purxiy.features.mount.MountDrawn.K;
      boolean var5 = false;
      Object var10000 = var6;
      if (!var5) {
         if (!var6.d.enabled()) {
            return;
         }

         var10000 = var6.i.get();
      }

      if ((Double)var10000 > 0.0) {
         class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var0, var1, var4 * var6.i.floatValue()));
      }
   }

   private static void p(String var0, long var1) {
      short var10000 = 3154;
      o = var0;
      long var10001 = 4070419310921077720L ^ var1;
      A = 90;
   }

   private static void u(long var0, char var2, String var3) {
      long var4 = var0 << 16 | (long)var2 << 48 >>> 48;
      long var6 = var4 ^ 89770700095815L;
      p(var3, var6);
      dev.purxiy.hud.NotificationToast.push(dev.purxiy.features.mount.MountDrawn.K.name(), var3, dev.purxiy.features.mount.MountDrawn.K.icon(), false);
   }

   public static String notice() {
      return A > 0 ? o : "";
   }

   public static String keyName() {
      String var2;
      if (dev.purxiy.features.mount.MountDrawn.K.key() == -1) {
         var2 = "Unbound";
      } else {
         var2 = dev.purxiy.ui.canvas.CanvasNone.keyName(dev.purxiy.features.mount.MountDrawn.K.key());
      }

      return var2;
   }

   public static String boardKeyName() {
      return dev.purxiy.ui.canvas.CanvasNone.keyName(dev.purxiy.features.mount.MountDrawn.K.z.key());
   }

   public static boolean visible() {
      return dev.purxiy.features.mount.MountDrawn.K.enabled() && E.visible();
   }

   public static boolean mounted() {
      return visible() && E.riding();
   }

   public static String style() {
      return spec().name();
   }

   public static boolean bike() {
      return spec().bike();
   }

   public static class_243 renderPosition(float var0) {
      class_310 var1 = class_310.method_1551();
      class_243 var2 = mounted() && E.boarding(1.0F) >= 0.999F && var1.field_1724 != null
         ? var1.field_1724.method_30950(var0)
         : N.method_35590(y, (double)Math.clamp(var0, 0.0F, 1.0F));
      return x.ready() ? new class_243(var2.field_1352, (double)x.y(var0), var2.field_1350) : var2;
   }

   public static float yaw(float var0) {
      return E.yaw(var0);
   }

   public static float speed() {
      return E.speed();
   }

   public static float steering() {
      return steering(1.0F);
   }

   public static float steering(float var0) {
      return mounted() ? p.steering(var0) : E.steering();
   }

   public static float boarding(float var0) {
      return E.boarding(var0);
   }

   public static float time(float var0) {
      return E.time(var0);
   }

   public static float crank(float var0) {
      return p.crank(var0);
   }

   public static float lean(float var0) {
      return O.lean(var0);
   }
   static {
      String[] var13 = new String[10];
      int var11 = 0;
      String var10 = "\u008b \u00adO$fÖ5\u00055\u0004YWÿí\u0006.&ý^1¹+\u00021\u0012¤\u008dØI\u0003[\u0019\\\u000e\u0094ûõ¢\u001c\u001f\u001frc`~\u0091Ð5\u0005«Â?\\êi:\u000b?x¥V¶BrZ\u0007\u001aÔlô\u009a·\u0010\u000ev\tö»P\u0005\u009bÅM\fJ\u00037ñ\u000eúIg³b\u0004Ýå\u0085\bS\u0083\u0014á\u0006r\u0091v¨@g";
      int var12 = "\u008b \u00adO$fÖ5\u00055\u0004YWÿí\u0006.&ý^1¹+\u00021\u0012¤\u008dØI\u0003[\u0019\\\u000e\u0094ûõ¢\u001c\u001f\u001frc`~\u0091Ð5\u0005«Â?\\êi:\u000b?x¥V¶BrZ\u0007\u001aÔlô\u009a·\u0010\u000ev\tö»P\u0005\u009bÅM\fJ\u00037ñ\u000eúIg³b\u0004Ýå\u0085\bS\u0083\u0014á\u0006r\u0091v¨@g"
         .length();
      char var9 = '\n';
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var30;
            label56: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var14 = 0;
               var30 = var19;
               int _vf_len_1 = var10003;
               char[] var38;
               int var10004;
               if (var10003 <= 1) {
                  var38 = var19;
                  var10004 = var14;
               } else {
                  var30 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var38 = var19;
                  var10004 = var14;
               }

               while (true) {
                  var38[var10004] = (char)(var38[var10004] ^ switch (var14 % 7) {
                     case 0 -> 31;
                     case 1 -> 60;
                     case 2 -> 81;
                     case 3 -> 37;
                     case 4 -> 102;
                     case 5 -> 97;
                     default -> 48;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var38 = var30;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var38 = var30;
                     var10004 = var14;
                  }
               }
            }

            String var45 = new String(var30).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var45;
                  if ((var16 += var9) >= var12) {
                     c = var13;
                     d = new String[10];
                     long var0 = 59135180755015L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Å%\u0017\u001dfà<&5H$þÓä©\u009b";
                     int var5 = "Å%\u0017\u001dfà<&5H$þÓä©\u009b".length();
                     int var2 = 0;

                     do {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var3++;
                        long var47 = (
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
                        byte var46 = -1;
                        var6[var26] = var47;
                     } while (var2 < var5);

                     e = var6;
                     f = new Integer[2];
                     E = new MountHelper_Q9();
                     O = new MountHelper_QK();
                     p = new MountHelper_L();
                     x = new MountHelper_Q_();
                     y = class_243.field_1353;
                     N = class_243.field_1353;
                     P = new ArrayList<>();
                     r = "";
                     o = "";
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var45;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = ";×\u0093¿Þ\u0098o@E]e\u000e!vÍ\u000f@`´2$8æ\u0094\u0007«¬\u001f7\n\u00839";
                  var12 = ";×\u0093¿Þ\u0098o@E]e\u000e!vÍ\u000f@`´2$8æ\u0094\u0007«¬\u001f7\n\u00839".length();
                  var9 = 24;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

}
