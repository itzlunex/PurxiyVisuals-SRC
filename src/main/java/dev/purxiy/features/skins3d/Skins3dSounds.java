package dev.purxiy.features.skins3d;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_10055;
import net.minecraft.class_1297;
import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5218;
import net.minecraft.class_5250;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_572.class_573;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class Skins3dSounds {
   private static final int l = 0;
   private static final int k = 1;
   private static final int n;
   private static final double g = 6.0;
   @Nullable
   private static Skins3dVersion v;
   @Nullable
   private static Skins3dVersion.r X;
   @Nullable
   private static class_638 u;
   private static String B;
   private static int i;
   private static int D;
   private static boolean x;
   @Nullable
   private static class_243 T;
   private static long I;
   @Nullable
   private static class_243 E;
   private static final Matrix4f Q;
   private static final Vector3f Y;
   private static final String[] a;
   private static final String[] b;
   private static final long c;

   private Skins3dSounds() {
   }

   public static boolean unmasked() {
      long var0 = 10325309275380L;
      long var10001 = var0 ^ 97244744342957L;
      int var2 = (int)((var0 ^ 97244744342957L) >>> 56);
      int var3 = (int)((var0 ^ 97244744342957L) << 8 >>> 32);
      int var4 = (int)(var10001 << 40 >>> 40);
      long var5 = var0 ^ 58080579834982L;
      if (X == null) {
         return false;
      } else {
         return i != 0 ? Skins3dHelper_S.bare(Y(var5), v((byte)var2, M(), var3, var4)) : X.r != null;
      }
   }

   static boolean active() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && Skins3dDrawn.h.enabled()
         && Skins3dDrawn.h.preset() == SkinPreset.B
         && SkinPreset.spiderTexture(var0.field_1724.method_52814().comp_1626().comp_3627());
   }

   public static boolean onKey(int var0) {
      long var1 = 28717034325412L;
      long var10001 = var1 ^ 31485456131011L;
      int var3 = (int)((var1 ^ 31485456131011L) >>> 48);
      int var4 = (int)((var1 ^ 31485456131011L) << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      class_310 var6 = class_310.method_1551();
      if (Skins3dDrawn.h.j.matches(var0) && var6.field_1755 == null && var6.method_18506() == null && active()) {
         u((short)var3, (char)var4, var5);
         return true;
      } else {
         return false;
      }
   }

   private static void u(short var0, char var1, int var2) {
      long var3 = (long)var0 << 48 | (long)var1 << 48 >>> 16 | (long)var2 << 32 >>> 32;
      long var5 = var3 ^ 93381984179943L;
      long var7 = var3 ^ 98932194936823L;
      boolean var9 = false;
      if (X != null && i == 0) {
         Object var17 = null;
         int var10000;
         label83: {
            class_310 var10;
            byte var12;
            double var14;
            label77: {
               var10 = class_310.method_1551();
               if (X.r == null) {
                  var10000 = 1;
                  if (var0 < 0) {
                     break label83;
                  }

                  i = 1;
               } else {
                  Skins3dHelper_T2 var11 = X.r;
                  var12 = ((X.A.equals(x(var7))) ? (byte)1 : (byte)0);
                  class_243 var13 = new class_243(var11.T, var11.L + 0.05, var11.Z);
                  var14 = var12 != 0 ? var10.field_1724.method_73189().method_1022(var13) : Double.POSITIVE_INFINITY;
                  var10000 = var12;
                  boolean var10001 = false;
                  if (var2 <= 0) {
                     if (true) {
                        if (var12 == 0) {
                           break label77;
                        }

                        double var20;
                        var10000 = (var20 = var14 - 6.0) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
                     }

                     var10001 = false;
                  }

                  if (var0 >= 0) {
                     if (!var10001) {
                        if (var10000 > 0) {
                           break label77;
                        }

                        var10000 = ((N(var5, var13)) ? 1 : 0);
                     }

                     var10001 = false;
                  }

                  if (var0 >= 0) {
                     if (!var10001) {
                        if (var10000 == 0) {
                           break label77;
                        }

                        var10000 = ((var11.A) ? 1 : 0);
                     }

                     var10001 = false;
                  }

                  if (!var10001) {
                     if (var10000 == 0) {
                        return;
                     }

                     var10000 = 2;
                  }

                  i = var10000;
                  E = var13;
               }

               var10000 = 0;
               break label83;
            }

            class_5250 var19;
            label50: {
               var17 = var10.field_1724;
               int var18 = var12;
               if (var0 >= 0) {
                  if (var12 != 0) {
                     var19 = class_2561.method_43469(a(204731340 - (char)-18889, 204731340 - (char)-26352, (int)var3), new Object[]{Math.round(var14)});
                     break label50;
                  }

                  var18 = 204731340 - (char)-18898;
               }

               var19 = class_2561.method_43471(a(var18, -204731340 - -((char)-3770), (int)var3));
            }

            ((net.minecraft.class_746)var17).method_7353(var19, true);
            return;
         }

         D = var10000;
      }
   }

   private static boolean N(long var0, class_243 var2) {
      class_310 var4 = class_310.method_1551();
      class_243 var5 = var4.field_1724.method_33571();
      class_3965 var6 = var4.field_1687.method_17742(new class_3959(var5, var2, class_3960.field_17558, class_242.field_1348, var4.field_1724));
      boolean var3 = false;
      class_3965 var10000 = var6;
      if (!var3) {
         if (var6.method_17783() == class_240.field_1333) {
            return true;
         }

         var10000 = var6;
      }

      double var8;
      int var7 = (var8 = var10000.method_17784().method_1025(var2) - 0.12249999999999998) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      if (var3) {
         return var7 != 0;
      } else {
         return (((var7 >= 0 ? 0 : 1)) != 0);
      }
   }

   public static void tick(class_310 var0) {
      long var1 = 138459955185221L;
      long var3 = var1 ^ 41488701390126L;
      long var5 = var1 ^ 104536597331187L;
      long var7 = var1 ^ 102499548938391L;
      long var9 = var1 ^ 51610699949769L;
      long var11 = var1 ^ 38118806464469L;
      long var13 = var1 ^ 61692117814925L;
      long var10001 = var1 ^ 5829049601720L;
      int var15 = (int)((var1 ^ 5829049601720L) >>> 32);
      int var16 = (int)((var1 ^ 5829049601720L) << 32 >>> 40);
      int var17 = (int)(var10001 << 56 >>> 56);
      if (var0.field_1687 != null && var0.field_1724 != null) {
         if (var0.field_1687 != u) {
            D(var5, var0);
         }

         if (X != null && !var0.method_1493() && !x) {
            if (Skins3dDrawn.h.enabled() && Skins3dDrawn.h.preset() == SkinPreset.B) {
               dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.get(SkinPreset.T, false);
               dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.model(SkinPreset.H);
               dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.model(SkinPreset.q);
            }

            if (i != 0 && !active()) {
               cancelAction();
            }

            if (i == 1) {
               int var18 = D++;
               if (W(var3, var18, 0.3F)) {
                  p(0.35F, var7, 0.85F);
               }

               if (W(var3, var18, 0.95F)) {
                  p(0.5F, var7, 1.35F);
               }

               if (D >= J(1.85F) && X.r == null) {
                  V(var0, var13);
               }

               if (D >= J(2.3F)) {
                  i = 0;
               }
            } else if (i == 2) {
               int var20 = D++;
               if (W(var3, var20, 0.3F)) {
                  w(var15, var16, (byte)var17, class_3417.field_14596, 0.6F, 1.75F);
               }

               if (D >= J(0.6F) && X.r != null) {
                  X.r = null;
                  C(var9);
                  p(0.45F, var7, 1.6F);
               }

               if (W(var3, var20, 1.35F)) {
                  p(0.55F, var7, 1.0F);
               }

               if (D >= J(1.95F)) {
                  i = 0;
                  E = null;
               }
            }

            Skins3dHelper_T2 var21 = X.r;
            if (var21 != null && i != 2 && X.A.equals(x(var11)) && var0.field_1687.method_22340(class_2338.method_49637(var21.T, var21.L, var21.Z))) {
               boolean var19 = var21.A;
               var21.tick((var1x, var3x, var5x, var7x, var9x, var11x) -> {
                  class_238 var13x = new class_238(var1x - 0.205, var3x, var5x - 0.27, var1x + 0.205, var3x + 0.075, var5x + 0.27);
                  class_243 var14 = class_1297.method_20736(null, new class_243(var7x, var9x, var11x), var13x, var0.field_1687, List.of());
                  return new Skins3dHelper_T2.k(var14.field_1352, var14.field_1351, var14.field_1350);
               });
               if (var21.L < (double)(var0.field_1687.method_31607() - 32)) {
                  X.r = null;
                  i = 0;
                  C(var9);
               } else if (var19 != var21.A) {
                  C(var9);
               }
            }
         }
      } else {
         if (u != null) {
            leave();
         }
      }
   }

   private static void V(class_310 var0, long var1) {
      long var3 = var1 ^ 26981352564163L;
      long var5 = var1 ^ 25200144640068L;
      long var7 = var1 ^ 29347128781144L;
      long var10001 = var1 ^ 67443849084981L;
      int var9 = (int)((var1 ^ 67443849084981L) >>> 32);
      int var10 = (int)((var1 ^ 67443849084981L) << 32 >>> 40);
      int var11 = (int)(var10001 << 56 >>> 56);
      class_243 var12 = E(var3, 1.0F);
      double var13 = Math.toRadians((double)var0.field_1724.field_6283);
      class_243 var15 = new class_243(-Math.sin(var13) * 0.2, 0.13, Math.cos(var13) * 0.2);
      X.A = x(var7);
      X.r = new Skins3dHelper_T2(
         var12.field_1352,
         var12.field_1351 - 0.1,
         var12.field_1350,
         var15.field_1352,
         var15.field_1351,
         var15.field_1350,
         (float)Math.toRadians((double)(-var0.field_1724.field_6283))
      );
      C(var5);
      w(var9, var10, (byte)var11, class_3417.field_14873, 0.35F, 1.25F);
   }

   private static int J(float var0) {
      return Math.round(var0 * 20.0F);
   }

   private static boolean W(long var0, int var2, float var3) {
      boolean var4 = false;
      int var10000 = var2;
      int var10001 = J(var3);
      if (var0 > 1L) {
         if (var2 >= var10001) {
            return false;
         }

         var10000 = var2;
         if (var0 < 0L) {
            return (var2 >= J(var3) );
         }

         var10001 = 0;
      }

      if (var10001 != 0) {
         return var10000 != 0;
      } else {
         var10000 += 1;
         return (var10000 >= J(var3) );
      }
   }

   private static void p(float var0, long var1, float var3) {
      long var10001 = var1 ^ 97255899663919L;
      int var4 = (int)((var1 ^ 97255899663919L) >>> 32);
      int var5 = (int)((var1 ^ 97255899663919L) << 32 >>> 40);
      int var6 = (int)(var10001 << 56 >>> 56);
      w(var4, var5, (byte)var6, (class_3414)class_3417.field_14581.comp_349(), var0, var3);
   }

   private static void w(int var0, int var1, byte var2, class_3414 var3, float var4, float var5) {
      class_310 var9 = class_310.method_1551();
      boolean var8 = false;
      class_310 var10000 = var9;
      if (!var8) {
         if (var9.field_1687 == null) {
            return;
         }

         var10000 = var9;
      }

      if (!var8) {
         if (var10000.field_1724 == null) {
            return;
         }

         var10000 = var9;
      }

      var10000.field_1687
         .method_8486(
            var9.field_1724.method_23317(),
            var9.field_1724.method_23320() - 0.2,
            var9.field_1724.method_23321(),
            var3,
            class_3419.field_15248,
            var4,
            var5,
            false
         );
   }

   private static void D(long var0, class_310 var2) {
      long var3;
      boolean var5;
      String var6;
      label57: {
         var3 = var0 ^ 125223526472250L;
         cancelAction();
         var5 = false;
         class_310 var10000 = var2;
         if (!var5) {
            if (var2.method_1576() != null) {
               String var10 = String.valueOf(var2.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize());
               var6 = "singleplayer:" + var10;
               if (!var5) {
                  break label57;
               }
            }

            var10000 = var2;
         }

         if (!var5) {
            if (var10000.method_1558() != null) {
               String var11 = var2.method_1558().field_3761.trim().toLowerCase(Locale.ROOT);
               int var15 = 355592910 - 2436;
               int var19 = 355592910 - 22248;
               int var24 = (int)var0;
               var6 = "server:" + var11;
               if (!var5) {
                  break label57;
               }
            }

            var10000 = var2;
         }

         String var12 = String.valueOf(var10000.field_1724.field_3944.method_48296().method_10755());
         int var16 = 355592910 - 2438;
         int var20 = 355592910 - 15992;
         int var25 = (int)var0;
         var6 = "connection:" + var12;
      }

      try {
         HexFormat var13 = HexFormat.of();
         int var17 = 355592910 - 2433;
         int var21 = -355592910 - -8628;
         int var26 = (int)var0;
         String var14 = var13.formatHex(MessageDigest.getInstance("SHA-256").digest(var6.getBytes(StandardCharsets.UTF_8)));
         if (!var5) {
            var6 = var14;
            if (v == null) {
               Path var22 = FabricLoader.getInstance().getConfigDir();
               var26 = 355592910 - 2432;
               v = new Skins3dVersion(var22.resolve("purxiy/spiderman-masks.json"));

               try {
                  v.load();
               } catch (IOException var8) {
                  var17 = 355592910 - 2435;
                  var21 = -355592910 + -3288;
                  var26 = (int)var0;
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not read costume masks", var8);
               }
            }

            var14 = var6;
         }

         label40: {
            if (!var5) {
               if (var14.equals(B)) {
                  break label40;
               }

               C(var3);
               var14 = var6;
            }

            B = var14;
            X = v.world(B);
         }

         u = var2.field_1687;
      } catch (NoSuchAlgorithmException var9) {
         throw new IllegalStateException(var9);
      }
   }

   private static String x(long var0) {
      boolean var2 = false;
      return u == null ? "" : u.method_27983().method_29177().toString();
   }

   public static void cancelAction() {
      i = 0;
      D = 0;
      x = false;
      E = null;
   }

   public static void leave() {
      long var0 = 120163825104159L;
      long var2 = var0 ^ 68534373848467L;
      cancelAction();
      C(var2);
      u = null;
      X = null;
      B = "";
      T = null;
   }

   private static void C(long var0) {
      boolean var2 = false;
      if (v != null) {
         try {
            v.save();
         } catch (IOException var4) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not save costume masks", var4);
         }
      }
   }

   private static int Y(long var0) {
      boolean var2 = false;
      int var10000 = i;
      byte var10001 = 0;
      if (var0 >= 1L) {
         if (true) {
            if (i == 1) {
               return 1;
            }

            var10000 = i;
         }

         var10001 = 0;
      }

      if (var0 >= 0L) {
         if (var10001 != 0) {
            return var10000;
         }

         var10001 = 2;
      }

      return var10000 == var10001 ? 2 : 0;
   }

   private static float v(byte var0, float var1, int var2, int var3) {
      return ((float)D + (x ? 0.0F : var1)) / 20.0F;
   }

   private static float M() {
      return class_310.method_1551().method_61966().method_60637(false);
   }

   static void extract(class_10055 var0, Skins3dHelper_G var1) {
      long var2 = 89672487513511L;
      long var10001 = var2 ^ 665767562494L;
      int var4 = (int)((var2 ^ 665767562494L) >>> 56);
      int var5 = (int)((var2 ^ 665767562494L) << 8 >>> 32);
      int var6 = (int)(var10001 << 40 >>> 40);
      long var7 = var2 ^ 118989870318901L;
      if (i != 0 && X != null) {
         var1.S = Y(var7);
         var1.J = v((byte)var4, M(), var5, var6);
         float var9 = var1.J;
         boolean var10 = i == 1 ? var9 < 2.0F : var9 < 1.7F;
         boolean var11 = i == 2 && var9 > 0.6F && var9 < 1.7F;
         if (var10) {
            var0.field_55305.method_65605();
            var0.field_63601 = class_1799.field_8037;
            var0.field_55304 = class_573.field_3409;
            var1.h = var0.field_63604 <= 0.0F || var0.field_53408 != class_1306.field_6183;
         }

         if (var11) {
            var0.field_55307.method_65605();
            var0.field_63602 = class_1799.field_8037;
            var0.field_55306 = class_573.field_3409;
            var1.r = var0.field_63604 <= 0.0F || var0.field_53408 != class_1306.field_6182;
         }

         Skins3dHelper_T2 var12 = X.r;
         if (i == 2 && var12 != null) {
            class_243 var13 = new class_243(var0.field_53325, var0.field_53326 + 1.3 * (double)var0.field_53453, var0.field_53327);
            Vector3f var14 = u(new class_243(var12.T, var12.L + 0.05, var12.Z).method_1020(var13), var0.field_53446).normalize();
            var1.C[0] = var14.x;
            var1.C[1] = var14.y;
            var1.C[2] = var14.z;
            var1.K = Math.clamp((float)Math.atan2((double)(-var14.x), (double)(-var14.z)), -1.1F, 1.1F);
            var1.E = Math.clamp((float)Math.atan2((double)var14.y, Math.hypot((double)var14.x, (double)var14.z)), -0.6F, 1.0F);
         }
      }
   }

   static void attach(class_591 var0, class_10055 var1, Skins3dHelper_S.Inner_o var2, Skins3dISO88591 var3, Vector3f var4) {
      class_310 var5 = class_310.method_1551();
      if (var5.field_1724 != null && var1.field_53528 == var5.field_1724.method_5628()) {
         if (var2.c) {
            Skins3dISO885912.Inner_r var6 = dev.purxiy.features.skins3d.Skins3dNotA64x64Skin.model(var2.B ? SkinPreset.q : SkinPreset.H);
            if (var6 != null) {
               class_630 var7 = var0.field_3394;
               Skins3dDrawn.set(var7, var6.R[0]);
               var7.field_3665 = true;
               var7.field_3657 = var2.k;
               var7.field_3656 = var2.L;
               var7.field_3655 = var2.A;
               var7.field_3654 = var2.G;
               var7.field_3675 = var2.n;
               var7.field_3674 = var2.b;
               var7.field_37938 = var2.u;
               var7.field_37939 = var2.e;
               var7.field_37940 = var2.x;
            }
         }

         byte var27 = 6;
         Q.translation(var3.V[var27], var3.b[var27], var3.F[var27]).rotateZYX(var3.v[var27], var3.D[var27], var3.d[var27]).transformPosition(Y.set(var4));
         double var28 = (double)(-Y.x / 16.0F) * 0.9375;
         double var9 = -((double)(Y.y / 16.0F) - 1.501) * 0.9375;
         double var11 = (double)(Y.z / 16.0F) * 0.9375;
         double var13 = Math.toRadians((double)(180.0F - var1.field_53446));
         double var15 = Math.cos(var13);
         double var17 = Math.sin(var13);
         double var19 = var28 * var15 + var11 * var17;
         double var21 = -var28 * var17 + var11 * var15;
         double var23 = (double)var1.field_53453;
         double var25 = var1.field_53410 ? -0.125 * var23 : 0.0;
         T = new class_243(var1.field_53325 + var19 * var23, var1.field_53326 + var25 + var9 * var23, var1.field_53327 + var21 * var23);
         I = System.nanoTime();
      }
   }

   private static Vector3f u(class_243 var0, float var1) {
      double var2 = -Math.toRadians((double)(180.0F - var1));
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      double var8 = var0.field_1352 * var4 + var0.field_1350 * var6;
      double var10 = -var0.field_1352 * var6 + var0.field_1350 * var4;
      return new Vector3f((float)(-var8), (float)(-var0.field_1351), (float)var10);
   }

   private static class_243 E(long var0, float var2) {
      long var3 = var0 ^ 96185008569207L;
      class_310 var6 = class_310.method_1551();
      boolean var5 = false;
      class_243 var10000 = T;
      if (!var5) {
         if (T != null && System.nanoTime() - I < c) {
            return T;
         }

         var10000 = j();
      }

      class_243 var7 = var10000;
      class_243 var8 = new class_243(-var7.field_1350, 0.0, var7.field_1352);
      class_243 var9 = var6.field_1724
         .method_30950(var2)
         .method_1031(0.0, (var6.field_1724.method_18276() ? 1.05 : 1.3) * x_double(var3), 0.0)
         .method_1019(var7.method_1021(0.45))
         .method_1019(var8.method_1021(-0.25));
      class_243 var10 = var6.field_1724.method_5836(var2);
      class_3965 var11 = var6.field_1687.method_17742(new class_3959(var10, var9, class_3960.field_17558, class_242.field_1348, var6.field_1724));
      return var11.method_17783() != class_240.field_1333 ? var10.method_35590(var11.method_17784(), 0.45) : var9;
   }

   public static void handPose(class_630 var0) {
      long var1 = 112789792083806L;
      long var3 = var1 ^ 73222001949012L;
      long var10001 = var1 ^ 61028958776839L;
      int var5 = (int)((var1 ^ 61028958776839L) >>> 56);
      int var6 = (int)((var1 ^ 61028958776839L) << 8 >>> 32);
      int var7 = (int)(var10001 << 40 >>> 40);
      if (i != 0 && active()) {
         float var8 = v((byte)var5, M(), var6, var7);
         if (i == 1) {
            float var9 = F(var8 / 0.95F, 0.3F, var3, 0.25F);
            var0.field_3654 -= 1.1F * var9;
            var0.field_3674 -= 0.25F * var9;
            float var10 = F((var8 - 1.6F) / 0.5F, 0.4F, var3, 0.6F);
            var0.field_3654 -= 0.5F * var10;
         } else {
            float var12 = F(var8 / 0.6F, 0.3F, var3, 0.3F);
            var0.field_3654 -= 0.35F * var12;
            float var11 = F((var8 - 0.6F) / 1.35F, 0.3F, var3, 0.35F);
            var0.field_3654 -= 1.0F * var11;
            var0.field_3674 -= 0.2F * var11;
         }
      }
   }

   private static float F(float var0, float var1, long var2, float var4) {
      boolean var5 = false;
      float var10000 = var0;
      float var10001 = 0.0F;
      if (var2 > 1L) {
         if (var0 <= 0.0F) {
            return 0.0F;
         }

         var10000 = var0;
         var10001 = 1.0F;
      }

      if (!(var10000 >= var10001)) {
         var10000 = var0;
         boolean var7 = false;
         if (var2 >= 0L) {
            if (true) {
               if (var0 < var1) {
                  return u(var0 / var1);
               }

               var10000 = var0;
            }

            var7 = false;
         }

         if (!var7) {
            if (var2 <= 1L) {
               return u(var10000 / 1.0F);
            }

            if (var10000 > 1.0F - var4) {
               return u((1.0F - var0) / var4);
            }

            var10000 = 1.0F;
         }

         return var10000;
      } else {
         return 0.0F;
      }
   }

   private static float u(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   static boolean resting() {
      return i == 0 && X != null && X.r != null && X.r.A;
   }

   @Nullable
   static Skins3dSounds.q visual(float var0) {
      long var1 = 133355261235401L;
      long var3 = var1 ^ 41848842449241L;
      long var10001 = var1 ^ 44378603975056L;
      int var5 = (int)((var1 ^ 44378603975056L) >>> 56);
      int var6 = (int)((var1 ^ 44378603975056L) << 8 >>> 32);
      int var7 = (int)(var10001 << 40 >>> 40);
      long var8 = var1 ^ 131009346984569L;
      class_310 var10 = class_310.method_1551();
      if (X != null && var10.field_1724 != null) {
         Skins3dHelper_T2 var11 = X.r;
         if (var11 != null && X.A.equals(x(var3))) {
            if (i == 2) {
               float var12 = v((byte)var5, var0, var6, var7);
               float var13 = 0.34F;
               if (var12 >= 0.6F) {
                  return null;
               }

               if (var12 >= var13) {
                  float var14 = Math.clamp((var12 - var13) / (0.6F - var13), 0.0F, 1.0F);
                  return new Skins3dSounds.q(false, l(var14, var0, var8), var11.E + 5.5F * var14, -1.3F * var14, 0.6F * (float)Math.sin(Math.PI * (double)var14), 1.0F);
               }
            }

            return new Skins3dSounds.q(
               false,
               new class_243(c(var11.z, var11.T, (double)var0), c(var11.v, var11.L, (double)var0), c(var11.d, var11.Z, (double)var0)),
               (float)c((double)var11.t, (double)var11.E, (double)var0),
               (float)c((double)var11.Q, (double)var11.r, (double)var0),
               (float)c((double)var11.i, (double)var11.M, (double)var0),
               1.0F
            );
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static class_243 l(float var0, float var1, long var2) {
      long var4 = var2 ^ 91344025774011L;
      boolean var6 = false;
      class_243 var7 = E != null ? E : new class_243(X.r.T, X.r.L, X.r.Z);
      class_243 var8 = E(var4, var1).method_1031(0.0, -0.12, 0.0);
      float var9 = 1.0F - (1.0F - var0) * (1.0F - var0);
      class_243 var10 = var7.method_35590(var8, 0.5).method_1031(0.0, 0.35 + 0.08 * var7.method_1022(var8), 0.0);
      class_243 var11 = var7.method_35590(var10, (double)var9);
      class_243 var12 = var10.method_35590(var8, (double)var9);
      return var11.method_35590(var12, (double)var9);
   }

   @Nullable
   static Skins3dSounds.y web(float var0) {
      long var1 = 25137485277009L;
      long var3 = var1 ^ 83153716464218L;
      long var10001 = var1 ^ 78929770841608L;
      int var5 = (int)((var1 ^ 78929770841608L) >>> 56);
      int var6 = (int)((var1 ^ 78929770841608L) << 8 >>> 32);
      int var7 = (int)(var10001 << 40 >>> 40);
      long var8 = var1 ^ 27157272079841L;
      if (i == 2 && X != null && X.r != null) {
         float var10 = v((byte)var5, var0, var6, var7);
         if (!(var10 < 0.3F) && !(var10 > 0.65000004F)) {
            float var11 = 0.34F;
            float var12 = Math.clamp((var10 - 0.3F) / 0.04F, 0.0F, 1.0F);
            class_243 var13 = E(var3, var0);
            class_243 var14 = var10 < var11
               ? var13.method_35590(E != null ? E : var13, (double)var12)
               : l(Math.clamp((var10 - var11) / (0.6F - var11), 0.0F, 1.0F), var0, var8);
            float var15 = 1.0F - Math.clamp((var10 - 0.6F) / 0.05F, 0.0F, 1.0F);
            return new Skins3dSounds.y(var13, var14, var15);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static double c(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static class_243 j() {
      double var0 = Math.toRadians((double)class_310.method_1551().field_1724.field_6283);
      return new class_243(-Math.sin(var0), 0.0, Math.cos(var0));
   }

   private static double x_double(long var0) {
      return Skins3dDrawn.h.M.enabled() ? (double)SkinPreset.B.t : 1.0;
   }
   static {
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "Ê[\u0016V¥ìÔ\r\n\u0005w,Õ\u0007äãØ\u000eè´®\u001b\u0013\u0018R¾·\u0011l2¸\u000e\u0013H0\\nª\u0091\u0085sË¹\"\u0090\u000f\u0094\u0001)%ó¬N(4Ã\u001dh·Eò!\fqé\u000fb1n]\u001aÜ¥g@Û×\u001c\u0097ÑK\u0005oÒÖ\u001d\u007f\u000b\u001c\u0082Þ¢µ\\úØE\r\u000e\u001ccB\u000e¸Ö\u001e\u00ad½í)*ÈæÀq=YÅu\u0018È\u0088v\u0089\u0095*\\Ú\u0007× ©¥Ä¶\u009a";
      int var8 = "Ê[\u0016V¥ìÔ\r\n\u0005w,Õ\u0007äãØ\u000eè´®\u001b\u0013\u0018R¾·\u0011l2¸\u000e\u0013H0\\nª\u0091\u0085sË¹\"\u0090\u000f\u0094\u0001)%ó¬N(4Ã\u001dh·Eò!\fqé\u000fb1n]\u001aÜ¥g@Û×\u001c\u0097ÑK\u0005oÒÖ\u001d\u007f\u000b\u001c\u0082Þ¢µ\\úØE\r\u000e\u001ccB\u000e¸Ö\u001e\u00ad½í)*ÈæÀq=YÅu\u0018È\u0088v\u0089\u0095*\\Ú\u0007× ©¥Ä¶\u009a"
         .length();
      char var5 = '\r';
      int var12 = -1;

      label52:
      while (true) {
         String var10000 = var6.substring(++var12, var12 + var5);
         int var10001 = -1;

         while (true) {
            char[] var26;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var10 = 0;
               var26 = var15;
               int _vf_len_1 = var10003;
               char[] var36;
               int var10004;
               if (var10003 <= 1) {
                  var36 = var15;
                  var10004 = var10;
               } else {
                  var26 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var10) {
                     break label47;
                  }

                  var36 = var15;
                  var10004 = var10;
               }

               while (true) {
                  var36[var10004] = (char)(var36[var10004] ^ switch (var10 % 7) {
                     case 0 -> 80;
                     case 1 -> 8;
                     case 2 -> 54;
                     case 3 -> 31;
                     case 4 -> 110;
                     case 5 -> 43;
                     default -> 60;
                  });
                  var10++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var36 = var26;
                  } else {
                     if (_vf_len_1 <= var10) {
                        break;
                     }

                     var36 = var26;
                     var10004 = var10;
                  }
               }
            }

            String var43 = new String(var26).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var43;
                  if ((var12 += var5) >= var8) {
                     a = var9;
                     b = new String[9];
                     long var2 = 9913823910114L;
                     long var32 = -8992588960371582752L ^ var2;
                     byte var22 = -1;
                     long var0 = var32;
                     n = (int)var0;
                     long var33 = 9913673910626L ^ var2;
                     var22 = -1;
                     c = var33;
                     B = "";
                     Q = new Matrix4f();
                     Y = new Vector3f();
                     break label52;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var43;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label52;
                  }

                  var6 = "\u0086¼²gAå_Â³Æà1\u0089ziKZ\u000b\u0015ÁÄ³÷î¥ÆZG\u001enRý÷B8Ó\u0017nªÉÜkÎ\u0005øÿÏÝ\u0082l'`\u0005\u00898\u0085b«\u0005";
                  var8 = "\u0086¼²gAå_Â³Æà1\u0089ziKZ\u000b\u0015ÁÄ³÷î¥ÆZG\u001enRý÷B8Ó\u0017nªÉÜkÎ\u0005øÿÏÝ\u0082l'`\u0005\u00898\u0085b«\u0005".length();
                  var5 = 28;
                  var12 = -1;
            }

            var10000 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -9222) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 253;
            case 1 -> 50;
            case 2 -> 34;
            case 3 -> 163;
            case 4 -> 84;
            case 5 -> 18;
            case 6 -> 110;
            case 7 -> 130;
            case 8 -> 98;
            case 9 -> 104;
            case 10 -> 11;
            case 11 -> 218;
            case 12 -> 192;
            case 13 -> 62;
            case 14 -> 184;
            case 15 -> 52;
            case 16 -> 156;
            case 17 -> 139;
            case 18 -> 175;
            case 19 -> 148;
            case 20 -> 134;
            case 21 -> 54;
            case 22 -> 47;
            case 23 -> 71;
            case 24 -> 216;
            case 25 -> 220;
            case 26 -> 91;
            case 27 -> 146;
            case 28 -> 28;
            case 29 -> 64;
            case 30 -> 254;
            case 31 -> 65;
            case 32 -> 247;
            case 33 -> 249;
            case 34 -> 122;
            case 35 -> 235;
            case 36 -> 38;
            case 37 -> 67;
            case 38 -> 22;
            case 39 -> 58;
            case 40 -> 57;
            case 41 -> 120;
            case 42 -> 208;
            case 43 -> 117;
            case 44 -> 227;
            case 45 -> 59;
            case 46 -> 179;
            case 47 -> 191;
            case 48 -> 86;
            case 49 -> 153;
            case 50 -> 178;
            case 51 -> 46;
            case 52 -> 174;
            case 53 -> 180;
            case 54 -> 188;
            case 55 -> 94;
            case 56 -> 32;
            case 57 -> 213;
            case 58 -> 41;
            case 59 -> 23;
            case 60 -> 4;
            case 61 -> 168;
            case 62 -> 141;
            case 63 -> 0;
            case 64 -> 194;
            case 65 -> 228;
            case 66 -> 44;
            case 67 -> 182;
            case 68 -> 207;
            case 69 -> 196;
            case 70 -> 14;
            case 71 -> 82;
            case 72 -> 248;
            case 73 -> 56;
            case 74 -> 48;
            case 75 -> 27;
            case 76 -> 177;
            case 77 -> 222;
            case 78 -> 103;
            case 79 -> 16;
            case 80 -> 133;
            case 81 -> 244;
            case 82 -> 172;
            case 83 -> 78;
            case 84 -> 75;
            case 85 -> 136;
            case 86 -> 242;
            case 87 -> 234;
            case 88 -> 77;
            case 89 -> 99;
            case 90 -> 164;
            case 91 -> 243;
            case 92 -> 142;
            case 93 -> 106;
            case 94 -> 30;
            case 95 -> 137;
            case 96 -> 112;
            case 97 -> 35;
            case 98 -> 80;
            case 99 -> 238;
            case 100 -> 204;
            case 101 -> 90;
            case 102 -> 111;
            case 103 -> 72;
            case 104 -> 83;
            case 105 -> 5;
            case 106 -> 115;
            case 107 -> 206;
            case 108 -> 169;
            case 109 -> 53;
            case 110 -> 116;
            case 111 -> 9;
            case 112 -> 73;
            case 113 -> 66;
            case 114 -> 236;
            case 115 -> 231;
            case 116 -> 193;
            case 117 -> 195;
            case 118 -> 13;
            case 119 -> 209;
            case 120 -> 151;
            case 121 -> 232;
            case 122 -> 40;
            case 123 -> 140;
            case 124 -> 39;
            case 125 -> 109;
            case 126 -> 119;
            case 127 -> 128;
            case 128 -> 237;
            case 129 -> 69;
            case 130 -> 233;
            case 131 -> 88;
            case 132 -> 252;
            case 133 -> 113;
            case 134 -> 223;
            case 135 -> 92;
            case 136 -> 24;
            case 137 -> 7;
            case 138 -> 159;
            case 139 -> 17;
            case 140 -> 49;
            case 141 -> 79;
            case 142 -> 147;
            case 143 -> 51;
            case 144 -> 189;
            case 145 -> 76;
            case 146 -> 240;
            case 147 -> 126;
            case 148 -> 118;
            case 149 -> 162;
            case 150 -> 10;
            case 151 -> 19;
            case 152 -> 20;
            case 153 -> 239;
            case 154 -> 160;
            case 155 -> 33;
            case 156 -> 25;
            case 157 -> 217;
            case 158 -> 123;
            case 159 -> 138;
            case 160 -> 150;
            case 161 -> 8;
            case 162 -> 250;
            case 163 -> 74;
            case 164 -> 166;
            case 165 -> 37;
            case 166 -> 203;
            case 167 -> 225;
            case 168 -> 198;
            case 169 -> 12;
            case 170 -> 171;
            case 171 -> 200;
            case 172 -> 230;
            case 173 -> 246;
            case 174 -> 15;
            case 175 -> 241;
            case 176 -> 201;
            case 177 -> 145;
            case 178 -> 187;
            case 179 -> 226;
            case 180 -> 105;
            case 181 -> 89;
            case 182 -> 55;
            case 183 -> 101;
            case 184 -> 165;
            case 185 -> 149;
            case 186 -> 132;
            case 187 -> 42;
            case 188 -> 81;
            case 189 -> 125;
            case 190 -> 135;
            case 191 -> 173;
            case 192 -> 210;
            case 193 -> 36;
            case 194 -> 219;
            case 195 -> 167;
            case 196 -> 185;
            case 197 -> 31;
            case 198 -> 190;
            case 199 -> 251;
            case 200 -> 97;
            case 201 -> 144;
            case 202 -> 70;
            case 203 -> 93;
            case 204 -> 202;
            case 205 -> 6;
            case 206 -> 60;
            case 207 -> 224;
            case 208 -> 129;
            case 209 -> 143;
            case 210 -> 199;
            case 211 -> 212;
            case 212 -> 255;
            case 213 -> 85;
            case 214 -> 87;
            case 215 -> 121;
            case 216 -> 215;
            case 217 -> 181;
            case 218 -> 161;
            case 219 -> 170;
            case 220 -> 43;
            case 221 -> 127;
            case 222 -> 245;
            case 223 -> 21;
            case 224 -> 107;
            case 225 -> 131;
            case 226 -> 211;
            case 227 -> 108;
            case 228 -> 102;
            case 229 -> 197;
            case 230 -> 45;
            case 231 -> 95;
            case 232 -> 2;
            case 233 -> 157;
            case 234 -> 154;
            case 235 -> 124;
            case 236 -> 100;
            case 237 -> 26;
            case 238 -> 229;
            case 239 -> 205;
            case 240 -> 61;
            case 241 -> 1;
            case 242 -> 114;
            case 243 -> 68;
            case 244 -> 96;
            case 245 -> 214;
            case 246 -> 29;
            case 247 -> 186;
            case 248 -> 183;
            case 249 -> 3;
            case 250 -> 158;
            case 251 -> 155;
            case 252 -> 152;
            case 253 -> 221;
            case 254 -> 176;
            default -> 63;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   static record q(boolean K, class_243 N, float i, float V, float C, float r) {
      public boolean shell() {
         return this.K;
      }

      public class_243 position() {
         return this.N;
      }

      public float yaw() {
         return this.i;
      }

      public float pitch() {
         return this.V;
      }

      public float roll() {
         return this.C;
      }

      public float squash() {
         return this.r;
      }
   }

   static record y(class_243 G, class_243 L, float C) {
      public class_243 from() {
         return this.G;
      }

      public class_243 to() {
         return this.L;
      }

      public float strength() {
         return this.C;
      }
   }
}
