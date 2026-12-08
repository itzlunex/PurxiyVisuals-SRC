package dev.purxiy.features.profile;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1132;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_642;
import net.minecraft.class_746;
import javax.annotation.Nullable;

public final class ProfileKill {
   private static Gson Y;
   private static long B;
   private static final double g = 300.0;
   private static final float G = 5.0F;
   private static final double V = 12.0;
   private static final double F = 2.0;
   private static ExecutorService w = java.util.concurrent.Executors.newCachedThreadPool();
   @Nullable
   private static ProfileVersion y;
   @Nullable
   private static UUID A;
   @Nullable
   private static ProfileVersion J;
   private static boolean x;
   private static long K;
   private static long M;
   private static long T;
   @Nullable
   private static ProfileVersion.Inner_q O;
   @Nullable
   private static ProfileStart q;
   @Nullable
   private static ProfileVersion.b u;
   private static LocalDate m;
   private static long X;
   @Nullable
   private static class_243 j;
   @Nullable
   private static String l;
   private static float b;
   private static float Q;
   private static long f;
   private static boolean p;
   private static float R;
   private static float U;
   private static long S;
   private static Int2FloatOpenHashMap h;
   private static long a;
   private static double[] z;
   private static double[] c;
   private static long[] W;
   private static int L;
   private static int C;
   private static ProfileKill.Inner_n D;
   static ProfileModule n;
   private static ModuleContext Z;
   private static int v;
   private static int k;
   private static String[] d;
   private static String[] e;
   private static long[] i;
   private static Long[] o;

   private ProfileKill() {
   }

   public static ProfileVersion data() {
      long var0 = 94257373194760L;
      long var2 = var0 ^ 127714274781894L;
      return J != null ? J : x(var2, class_310.method_1551());
   }

   @Nullable
   public static ProfileVersion.Inner_q live() {
      return J != null ? dev.purxiy.features.profile.ProfilePlayer.live(J) : O;
   }

   @Nullable
   public static ProfileStart journey() {
      ProfileVersion var0 = data();
      return J == null && q != null && q.length() >= 12.0 ? q : var0.n;
   }

   public static boolean journeyLive() {
      return J != null ? true : q != null && q.length() >= 12.0;
   }

   public static LocalDate today() {
      return J != null ? dev.purxiy.features.profile.ProfilePlayer.today() : LocalDate.now();
   }

   public static boolean demo() {
      return J != null;
   }

   private static boolean v() {
      return n.R.enabled();
   }

   public static void onBlockBroken() {
      if (O != null && v()) {
         data().day(m).E++;
         O.Q.E++;
         x = true;
      }
   }

   public static void onBlockPlaced() {
      if (O != null && v()) {
         data().day(m).t++;
         O.Q.t++;
         x = true;
      }
   }

   public static void onDamage(@Nullable class_1297 var0, int var1) {
      class_310 var2 = class_310.method_1551();
      if (O != null && var0 != null && var2.field_1724 != null && var1 == var2.field_1724.method_5628() && var0 != var2.field_1724) {
         if (var0 instanceof class_1309 && v()) {
            data().day(m).n++;
            O.Q.n++;
            h.put(var0.method_5628(), H());
            x = true;
         }
      }
   }

   public static void onEntityEvent(@Nullable class_1297 var0, byte var1) {
      long var2 = 129349464381108L;
      long var4 = var2 ^ 43236100117792L;
      long var6 = var2 ^ 75545953386325L;
      class_310 var8 = class_310.method_1551();
      if (var1 == 3 && O != null && var0 instanceof class_1309 var9 && var9 != var8.field_1724 && h.containsKey(var9.method_5628())) {
         float var10 = h.remove(var9.method_5628());
         if (!(H() - var10 > 5.0F) && v()) {
            ProfilePlay var11 = data().day(m);
            if (var9 instanceof class_1657) {
               var11.k++;
               O.Q.k++;
            } else {
               var11.Y++;
               O.Q.Y++;
            }

            if (q != null && var8.field_1687 != null && n.o.enabled()) {
               q.mark("kill", S(var6, var8), (float)var9.method_23317(), (float)var9.method_23321(), y(var4));
            }

            x = true;
            return;
         }

         return;
      }
   }

   public static void onDeath() {
      long var0 = 83444060753475L;
      long var2 = var0 ^ 27566729219543L;
      long var4 = var0 ^ 135195786143650L;
      class_310 var6 = class_310.method_1551();
      if (O != null && var6.field_1724 != null && v()) {
         data().day(m).g++;
         O.Q.g++;
         if (q != null && var6.field_1687 != null && n.o.enabled()) {
            q.mark("death", S(var4, var6), (float)var6.field_1724.method_23317(), (float)var6.field_1724.method_23321(), y(var2));
         }

         p = true;
         x = true;
      }
   }

   public static void onChat() {
      f = System.nanoTime();
      if (O != null && v()) {
         data().day(m).L++;
         O.Q.L++;
         x = true;
      }
   }

   static void tick(class_310 var0) {
      long var1 = 99991331513299L;
      long var3 = var1 ^ 131386807334758L;
      long var10001 = var1 ^ 138865779552782L;
      int var5 = (int)((var1 ^ 138865779552782L) >>> 32);
      int var6 = (int)((var1 ^ 138865779552782L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 135707025711901L;
      int var10 = (int)((var1 ^ 92957318889637L) >>> 48);
      long var11 = (var1 ^ 92957318889637L) << 16 >>> 16;
      long var13 = var1 ^ 133413552199032L;
      var10001 = var1 ^ 135481313147693L;
      int var15 = (int)((var1 ^ 135481313147693L) >>> 32);
      int var16 = (int)((var1 ^ 135481313147693L) << 32 >>> 48);
      int var17 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 1239818814719L;
      int var18 = (int)((var1 ^ 1239818814719L) >>> 32);
      int var19 = (int)((var1 ^ 1239818814719L) << 32 >>> 48);
      int var20 = (int)(var10001 << 48 >>> 48);
      long var21 = var1 ^ 118613685881394L;
      D(var18, var19, (char)var20);
      class_746 var24 = var0.field_1724;
      if (var24 != null && var0.field_1687 != null) {
         ProfileVersion var25 = x(var8, var0);
         long var26 = System.nanoTime();
         if (O == null) {
            t(var0, var25, var26, var13);
         }

         float var28 = (float)Math.min(0.25, (double)(var26 - X) / 1.0E9);
         X = var26;
         m = LocalDate.now();
         boolean var29 = var0.method_1493();
         class_243 var30 = var24.method_73189();
         String var31 = S(var21, var0);
         float var32 = var24.method_36454();
         float var33 = var24.method_36455();
         boolean var34 = j != null && var31.equals(l);
         if (var34 && (var30.method_1025(j) > 1.0E-4 || Math.abs(var32 - b) > 0.05F || Math.abs(var33 - Q) > 0.05F)) {
            f = var26;
         }

         ProfilePlay var35 = var25.day(m);
         if (v() && !var29 && (n.n.enabled() || (double)(var26 - f) / 1.0E9 < 300.0)) {
            var35.A += (double)var28;
            O.Q.A += (double)var28;
            if (u != null) {
               u.v += (double)var28;
               u.d = System.currentTimeMillis();
            }

            x = true;
         }

         double var36 = var34 ? var30.field_1352 - j.field_1352 : 0.0;
         double var38 = var34 ? var30.field_1350 - j.field_1350 : 0.0;
         double var40 = Math.sqrt(var36 * var36 + var38 * var38);
         if (!var34 || var40 >= 12.0) {
            p = true;
            C = 0;
         } else if (var40 > 0.001 && !var29 && v()) {
            U(var15, (char)var16, var24, (char)var17, var40, var35);
            U(var15, (char)var16, var24, (char)var17, var40, O.Q);
         }

         boolean var23 = var34 && var40 < 12.0;
         Q(var25, var30, var26, (char)var10, var23, var11);
         y(var5, (char)var6, var0, var7, var30, var31);
         j = var30;
         l = var31;
         b = var32;
         Q = var33;
         if (x && var26 - K > 60000000000L) {
            c(var3, false);
         }
      } else {
         if (O != null) {
            endSession();
         }
      }
   }

   private static void U(int var0, char var1, class_746 var2, char var3, double var4, ProfilePlay var6) {
      boolean var12 = false;
      ProfilePlay var14 = null;
      long var7 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      boolean var9 = false;
      label118:
      if (!ModuleListener_T.claimed(a(943704000 + (char)-7115, -943835070 - -((char)-4416), (int)var7))) {
         class_746 var10000 = var2;
         boolean var10001 = false;
         if (var1 >= 0) {
            if (true) {
               if (var2.method_5765()) {
                  break label118;
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var1 > 0) {
            if (!var10001) {
               label104: {
                  boolean var10 = var10000.method_6128();
                  if (var0 > 0) {
                     if (!var10) {
                        break label104;
                     }

                     var6.J += var4;
                     var10 = false;
                  }

                  if (!var10) {
                     return;
                  }
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         if (var3 >= 0) {
            if (!var10001) {
               label90: {
                  boolean var11 = var10000.method_31549().field_7479;
                  if (var0 > 0) {
                     if (!var11) {
                        break label90;
                     }

                     var6.d += var4;
                     var11 = false;
                  }

                  if (!var11) {
                     return;
                  }
               }

               var10000 = var2;
            }

            var10001 = false;
         }

         label80: {
            label79: {
               label78: {
                  label125: {
                     if (var0 >= 0) {
                        if (!var10001) {
                           var12 = var10000.method_5681();
                           if (var3 < 0) {
                              break label78;
                           }

                           if (var12) {
                              break label125;
                           }

                           var10000 = var2;
                        }

                        var10001 = false;
                     }

                     if (var10001) {
                        break label80;
                     }

                     var12 = var10000.method_5869();
                     if (var0 <= 0) {
                        break label78;
                     }

                     if (!var12) {
                        break label79;
                     }
                  }

                  var6.u += var4;
                  var12 = false;
               }

               if (!var12) {
                  return;
               }
            }

            var10000 = var2;
         }

         label57: {
            label56: {
               boolean var13 = var10000.method_5624();
               if (var1 >= 0) {
                  if (!var13) {
                     break label56;
                  }

                  var14 = var6;
                  if (var1 <= 0) {
                     break label57;
                  }

                  var6.B += var4;
                  var13 = false;
               }

               if (!var13) {
                  return;
               }
            }

            var14 = var6;
         }

         var14.j += var4;
         return;
      }

      var6.y += var4;
   }

   private static void Q(ProfileVersion var0, class_243 var1, long var2, char var4, boolean var5, long var6) {
      if (z == null || c == null || W == null || var1 == null || z.length == 0) {
         return;
      }
      boolean var10 = false;
      C = var5 ? C + 1 : 0;
      int var10000 = L + 1;
      int var10001 = z.length;
      if (var6 > 1L) {
         L = var10000 % var10001;
         z[L] = var1.field_1352;
         c[L] = var1.field_1350;
         W[L] = var2;
         if (C < z.length - 1) {
            return;
         }

         var10000 = ((v()) ? 1 : 0);
         var10001 = 0;
      }

      if (var10001 == 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = (L + 1) % z.length;
      }

      int var11 = var10000;
      double var12 = (double)(var2 - W[var11]) / 1.0E9;
      double var16 = var12;
      double var17 = 0.5;
      if (var4 >= 0) {
         if (!(var12 > 0.5)) {
            return;
         }

         var16 = Math.hypot(var1.field_1352 - z[var11], var1.field_1350 - c[var11]);
         var17 = var12;
      }

      double var14 = var16 / var17;
      if (var14 < 120.0 && var14 > var0.H) {
         var0.H = var14;
         x = true;
      }
   }

   private static void y(int var0, char var1, class_310 var2, int var3, class_243 var4, String var5) {
      long var6 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var8 = var6 ^ 130064666481225L;
      boolean var10 = false;
      if (q != null && n.o.enabled() && v()) {
         long var19;
         label46: {
            float var11 = (float)var4.field_1352;
            int var10000 = 0;
            float var12 = (float)var4.field_1350;
            double var13 = (double)(var11 - R);
            double var15 = (double)(var12 - U);
            double var17 = var13 * var13 + var15 * var15;
            var19 = System.nanoTime();
            if (var0 > 0) {
               if (false) {
                  break label46;
               }

               var10000 = ((p) ? 1 : 0);
            }

            label33: {
               if (var0 > 0) {
                  if (var10000 != 0) {
                     break label33;
                  }

                  double var22;
                  var10000 = (var22 = var17 - 4.0) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
               }

               if (var10000 <= 0) {
                  if (!(var17 > 0.2)) {
                     return;
                  }

                  long var21 = var19;
                  long var10001 = S;
                  if (var3 > 0) {
                     var21 = var19 - S;
                     var10001 = a(21253, 7206502598079333802L ^ var6);
                  }

                  if (var21 <= var10001) {
                     return;
                  }
               }
            }

            q.add(var5, var11, var12, y(var8), p);
            p = false;
            R = var11;
            U = var12;
         }

         S = var19;
      }
   }

   private static void t(class_310 var0, ProfileVersion var1, long var2, long var4) {
      boolean var16 = false;
      boolean var6;
      String var7;
      String var8;
      label80: {
         class_642 var10;
         label76: {
            class_1132 var9 = var0.method_1576();
            var6 = false;
            var10 = var0.method_1558();
            class_1132 var10000 = var9;
            if (!var6) {
               if (var9 == null) {
                  break label76;
               }

               var10000 = var9;
            }

            var8 = var10000.method_27728().method_150();
            var7 = "world:" + var8;
            if (!var6) {
               break label80;
            }
         }

         label81: {
            class_642 var14 = var10;
            if (!var6) {
               if (var10 == null) {
                  break label81;
               }

               var14 = var10;
            }

            label62: {
               label82: {
                  if (!var6) {
                     if (var14.field_3752 == null) {
                        break label82;
                     }

                     var14 = var10;
                  }

                  String var15 = var14.field_3752;
                  if (!var6) {
                     if (var14.field_3752.isBlank()) {
                        break label82;
                     }

                     var15 = var10.field_3752;
                  }

                  var16 = var15.equals(a(-928499880 - -20054, 928499880 - (char)-30703, (int)var4));
                  if (var6) {
                     break label62;
                  }

                  if (!var16) {
                     var16 = true;
                     break label62;
                  }
               }

               var16 = false;
            }

            boolean var11 = var16;
            var8 = var11 ? var10.field_3752 : var10.field_3761;
            String var10001 = var10.field_3761.toLowerCase(Locale.ROOT);
            int var22 = -928499880 - -20051;
            int var25 = 928499880 - (char)-16318;
            int var26 = (int)var4;
            var7 = "server:" + var10001;
            if (!var6) {
               break label80;
            }
         }

         int var17 = -928499880 - -20050;
         int var20 = 928499880 - 25545;
         int var23 = (int)var4;
         var8 = "Minecraft";
         var17 = -928499880 - -20044;
         var20 = -928499880 - -24538;
         var23 = (int)var4;
         var7 = "other";
      }

      ProfileVersion var19;
      label83: {
         long var13 = System.currentTimeMillis();
         O = new ProfileVersion.Inner_q(var13, var8, new ProfilePlay());
         if (var4 > 1L) {
            q = new ProfileStart(var13, var8);
            var19 = var1;
            if (var6) {
               break label83;
            }

            u = var1.place(var7, var8);
            X = var2;
            f = var2;
            j = null;
            l = null;
            p = true;
            C = 0;
            if (h != null) {
               h.clear();
            }
         }

         if (var1.D != null) {
            return;
         }

         var19 = var1;
      }

      var19.D = LocalDate.now();
   }

   static void endSession() {
      long var0 = 16445342185602L;
      long var2 = var0 ^ 39011975851063L;
      ProfileVersion.Inner_q var4 = O;
      if (var4 != null) {
         ProfileVersion var5 = y;
         if (var5 != null) {
            if (var4.Q.A >= 10.0) {
               var5.addSession(var4);
            }

            if (q != null && q.length() >= 24.0) {
               var5.n = q;
            }

            x = true;
            c(var2, false);
         }

         O = null;
         q = null;
         u = null;
         j = null;
         h.clear();
      }
   }

   private static String S(long var0, class_310 var2) {
      boolean var3 = false;
      return var2.field_1687 == null ? "" : var2.field_1687.method_27983().method_29177().toString();
   }

   private static int y(long var0) {
      if (O == null) {
         return 0;
      }
      long divisor = a(7542, 1111917645308909970L ^ var0);
      return divisor == 0L ? 0 : (int)((System.currentTimeMillis() - O.A) / divisor);
   }

   private static float H() {
      return (float)(System.nanoTime() - a) / 1.0E9F;
   }

   private static Path o(int var0, UUID var1, int var2, byte var3) {
      long var4 = (long)var0 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56;
      return FabricLoader.getInstance()
         .getGameDir()
         .resolve(a(-559799970 - -((char)-31930), -559799970 - -24782, (int)var4))
         .resolve(a(-559799970 - -((char)-31903), 559799970 - (char)-10631, (int)var4))
         .resolve(var1 + a(-559799970 - -((char)-31927), -559799970 - -28711, (int)var4));
   }
   private static ProfileVersion x(long var0, class_310 var2) {
      Exception var23 = null;
      long var3 = var0 ^ 13271968322683L;
      long var10001 = var0 ^ 73581721982841L;
      int var5 = (int)((var0 ^ 73581721982841L) >>> 32);
      int var6 = (int)((var0 ^ 73581721982841L) << 32 >>> 40);
      int var7 = (int)(var10001 << 56 >>> 56);
      UUID var9 = var2.method_1548().method_44717();
      boolean var8 = false;
      ProfileVersion var10000 = y;
      if (!var8) {
         if (y != null && var9.equals(A)) {
            return y;
         }

         var10000 = y;
      }

      label93:
      if (var10000 != null) {
         boolean var21 = x;
         if (!var8) {
            if (!x) {
               break label93;
            }

            var21 = true;
         }

         c(var3, var21);
      }

      ProfileVersion var10;
      label97: {
         Path var11;
         label85: {
            var10 = null;
            var11 = o(var5, var9, var6, (byte)var7);
            Path var22 = var11;
            if (!var8) {
               if (!Files.isRegularFile(var11)) {
                  break label97;
               }

               try {
                  var22 = var11;
               } catch (Exception var19) {
                  var23 = var19;
                  boolean var26 = false;
                  break label85;
               }
            }

            try {
               BufferedReader var20 = Files.newBufferedReader(var22, StandardCharsets.UTF_8);

               try {
                  var10 = dev.purxiy.features.profile.ProfileVersion.load(JsonParser.parseReader(var20).getAsJsonObject());
                  if (var8) {
                     break label97;
                  }
               } catch (Throwable var17) {
                  if (!var8 && var20 != null) {
                     try {
                        var20.close();
                     } catch (Throwable var16) {
                        var17.addSuppressed(var16);
                     }
                  }

                  throw var17;
               }

               if (var20 != null) {
                  var20.close();
               }
               break label97;
            } catch (Exception var18) {
               var23 = var18;
               boolean var27 = false;
            }
         }

         Exception var12 = var23;
         int var28 = -893110980 + -356;
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Could not read the profile {}, starting a new one", var11, var12);

         try {
            String var29 = String.valueOf(var9);
            Files.copy(var11, var11.resolveSibling(var29 + ".broken.json"), StandardCopyOption.REPLACE_EXISTING);
         } catch (IOException var15) {
         }
      }

      var10000 = var10;
      if (!var8) {
         if (var10 == null) {
            var10 = new ProfileVersion();
            var10.D = LocalDate.now();
         }

         if (var8) {
            return var10;
         }

         var10.T = var2.method_1548().method_1676();
         y = var10;
         A = var9;
         x = false;
         K = System.nanoTime();
         var10000 = var10;
      }

      if (!var10000.w) {
         c(var2, var10, var9);
      }

      return var10;
   }

   private static void c(class_310 var0, ProfileVersion var1, UUID var2) {
      Path var3 = var0.method_1586().method_19636();
      D = new ProfileKill.Inner_n(var1, CompletableFuture.supplyAsync(() -> dev.purxiy.features.profile.ProfileStats.scan(var3, var2), w));
   }
   private static void D(int var0, int var1, char var2) {
      long var3 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48;
      long var5 = var3 ^ 130148062950297L;
      ProfileKill.Inner_n var8 = D;
      boolean var7 = false;
      ProfileKill.Inner_n var10000 = var8;
      if (!var7) {
         if (var8 == null) {
            return;
         }

         var10000 = var8;
      }

      if (!var7) {
         if (!var10000.task().isDone()) {
            return;
         }

         D = null;
         var10000 = var8;
      }

      label86: {
         ProfileVersion var9 = var10000.target();
         Object var14 = null;
         if (!var7) {
            if (y != var9) {
               return;
            }

            try {
               var14 = var8.task().join();
            } catch (CompletionException var13) {
               boolean var10001 = false;
               break label86;
            }
         }

         ProfileStats.i var10;
         try {
            var10 = (ProfileStats.i)(Object)var14;
         } catch (CompletionException var12) {
            boolean var16 = false;
            break label86;
         }

         var14 = y;
         boolean var17 = var7;
         if (var1 >= 0) {
            if (!var7) {
               if (y != var9) {
                  return;
               }

               var14 = var9;
            }

            var17 = var7;
         }

         if (var1 >= 0) {
            if (!var17) {
               if (((ProfileVersion)var14).w) {
                  return;
               }

               var9.E.add(var10.totals());
               var9.q = var10.worlds();
               var14 = var9;
            }

            var17 = true;
         }

         ((ProfileVersion)var14).w = var17;
         x = true;
         c(var5, false);
         if (var10.worlds() > 0) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info(a(-1589748030 + -2693, -1589748030 + -15533, (int)var3), var10.worlds());
         }

         return;
      }

      dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn(a(-1589748030 + -2722, -1589748030 - -366, (int)var3));
   }

   private static void c(long var0, boolean var2) {
      long var3 = var0 ^ 77701478990156L;
      ProfileVersion var6 = y;
      UUID var7 = A;
      boolean var5 = false;
      if (var6 != null && var7 != null) {
         ProfileVersion var10000;
         var10000 = J;
         label41:
         if (!var5) {
            if (J != null) {
               var10000 = var6;
               if (var5) {
                  break label41;
               }

               if (var6 == J) {
                  return;
               }
            }

            var10000 = var6;
         }

         Runnable var12;
         label28: {
            JsonObject var8 = var10000.save();
            boolean var13 = var5;
            if (Y == null) {
               return;
            }
            String var9 = Y.toJson(var8);
            x = false;
            K = System.nanoTime();
            long var10 = ++M;
            var12 = () -> {
               long var10001 = var3 ^ 27364380448570L;
               int var6x = (int)((var3 ^ 27364380448570L) >>> 32);
               int var7x = (int)((var3 ^ 27364380448570L) << 32 >>> 48);
               int var8x = (int)(var10001 << 48 >>> 48);
               var10001 = var3 ^ 9162299687502L;
               int var9x = (int)((var3 ^ 9162299687502L) >>> 32);
               int var10x = (int)((var3 ^ 9162299687502L) << 32 >>> 40);
               int var11 = (int)(var10001 << 56 >>> 56);
               H(var6x, var7x, o(var9x, var7, var10x, (byte)var11), var9, var8x, var10);
            };
            if (var0 >= 1L) {
               if (!var5) {
                  if (!var2) {
                     break label28;
                  }

                  var12.run();
               }

               var13 = var5;
            }

            if (!var13) {
               return;
            }
         }

         w.execute(var12);
      }
   }
   private static synchronized void H(int var0, int var1, Path var2, String var3, int var4, long var5) {
      long var7 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      boolean var9 = false;
      if (var5 >= T) {
         T = var5;

         try {
            Files.createDirectories(var2.getParent());
            Path var10 = var2.resolveSibling(var2.getFileName() + a(-653121810 + -13592, 653121810 + (char)-23854, (int)var7));
            BufferedWriter var11 = Files.newBufferedWriter(var10, StandardCharsets.UTF_8);
            if (true) {
               try {
                  var11.write(var3);
                  if (var0 <= 0) {
                     return;
                  }
               } catch (Throwable var17) {
                  Throwable var19;
                  label42: {
                     BufferedWriter var10000 = var11;
                     if (var4 >= 0) {
                        if (var11 == null) {
                           throw var17;
                        }

                        try {
                           var10000 = var11;
                        } catch (Throwable var16) {
                           var19 = var16;
                           boolean var10001 = false;
                           break label42;
                        }
                     }

                     try {
                        var10000.close();
                        throw var17;
                     } catch (Throwable var15) {
                        var19 = var15;
                        boolean var20 = false;
                     }
                  }

                  Throwable var13 = var19;
                  var17.addSuppressed(var13);
                  throw var17;
               }

               if (var11 != null) {
                  var11.close();
               }

               try {
                  Files.move(var10, var2, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
               } catch (AtomicMoveNotSupportedException var14) {
                  Files.move(var10, var2, StandardCopyOption.REPLACE_EXISTING);
               }
            }
         } catch (IOException var18) {
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a(-653121810 + -13613, 653121810 + (char)-31779, (int)var7), var2, var18);
         }
      }
   }

   static String snapshotForUi() {
      long var0 = 18088220317495L;
      JsonObject var2 = data().save();
      if (q != null) {
         var2.add("journey", q.save());
      }

      if (O != null) {
         JsonObject var3 = O.Q.save();
         int var4 = 2112979470 + (char)-7659;
         int var7 = -2112979470 + -((char)-21524);
         int var10 = (int)var0;
         var3.addProperty("start", O.A);
         var4 = 2112979470 + (char)-7632;
         var7 = 2112979470 + (char)-7959;
         var10 = (int)var0;
         var3.addProperty("place", O.O);
         var4 = 2112979470 + (char)-7657;
         var7 = 2112979470 + (char)-11784;
         var10 = (int)var0;
         var2.add("live", var3);
      }

      return var2.toString();
   }

   static void closeTracker() {
      long var0 = 19224785643594L;
      long var2 = var0 ^ 67017775643903L;
      endSession();
      c(var2, true);
      w.shutdown();

      try {
         if (!w.awaitTermination(5L, TimeUnit.SECONDS)) {
            w.shutdownNow();
            int var10 = 511959420 + (char)-1583;
            int var11 = 511959420 + (char)-6260;
            int var12 = (int)var0;
            throw new IllegalStateException("Profile IO did not stop");
         }
      } catch (InterruptedException var8) {
         w.shutdownNow();
         Thread.currentThread().interrupt();
         throw new IllegalStateException("Profile IO interrupted");
      } finally {
         D = null;
         y = null;
         A = null;
         J = null;
         h.clear();
      }
   }

   public static void install(ProfileModule var0, ModuleContext var1) {
      n = var0;
      Z = var1;
   }

   public static void metric(String var0) {
      if (Z != null) {
         Z.metric(var0, var0.equals("drawn") ? (double)(++v) : (double)(++k));
      }
   }

   public static void uninstall() {
      boolean var2 = false;
      closeTracker();
      n = null;
      Z = null;
      X = 0L;
   }
   static {
      long var13 = 140620281249495L;
      String[] var11 = new String[26];
      int var9 = 0;
      String var8 = "\u0012^n&æ;¨±\u008aD¦\u008a \u0088g\u0088¾qµ\u009e³¶ã\u0016¾\u0013û\u008fT\u000eþ\u0017@\u0090ÿ\u001d\u008cÆ@Oª\u0017Ùtu\u0007\u0010g@\u007f\u009eïQÆgþ\u007fÁnJ'\u00071\u0005Ö¦JÞ¬\ff¹LÁ\u001eæþ,\t\u0004Þ3\u001d\u0085z÷\u0016\u0081:ã\u001b´Ø¨\u009eG®gw¹Æ²XU\rïS\u008c\u008bi\u0096c\tôs\rø¡\u009d\u000fþÇ\u0007¬øã\u0017å\u0011\u001a\u0005h¶þþ\b\u0011\u000f\u0081Ð$\u008f³ÀgQÀÇ3\u0007\u00126Ý´\u0007GÓ£=\u0001Ç¯'%Sã3\u0003\u009e³\u008f¾JóÀsâuµ«\u0097þIi]_$\u0017¯5øp\u009bG¸¦\n\bfjLÍ\u0007îäqÇA\u0007ã\u0006\u0000\u0099òjÆ¯\u0005Ñ\u0017<×o\u0007÷·ö\u001bõ\u009cÊ\u0005i±½ÊT1\u009bÂ4\u0001ùØìGUS\u0095ëÖ\u0085 3AN\u00adI¶/\u0093\u0017\u0003\u0003\u0098\u0087]×@\u0097\u0098·ÎØ\u0093\u0096æ\u0091\u000fcÕ2w\u0018Øp©\u0004+Núô\u0005ª´0©ÿ\u0006Ë\rlµ\u0018\u0081\u0004\u0095\u000f<w<ý¦\u00939YØ_×\u001d÷]\n=\u0018FEOöµ«|'*\u00ad\u008eûÌ£¾\u001fWc\u0005'·Q8j\u0084,ä£¨¤â²9pê1fÖ0QÔ\u0091Õä8/\u0005\u009fÂr§ý";
      int var10 = "\u0012^n&æ;¨±\u008aD¦\u008a \u0088g\u0088¾qµ\u009e³¶ã\u0016¾\u0013û\u008fT\u000eþ\u0017@\u0090ÿ\u001d\u008cÆ@Oª\u0017Ùtu\u0007\u0010g@\u007f\u009eïQÆgþ\u007fÁnJ'\u00071\u0005Ö¦JÞ¬\ff¹LÁ\u001eæþ,\t\u0004Þ3\u001d\u0085z÷\u0016\u0081:ã\u001b´Ø¨\u009eG®gw¹Æ²XU\rïS\u008c\u008bi\u0096c\tôs\rø¡\u009d\u000fþÇ\u0007¬øã\u0017å\u0011\u001a\u0005h¶þþ\b\u0011\u000f\u0081Ð$\u008f³ÀgQÀÇ3\u0007\u00126Ý´\u0007GÓ£=\u0001Ç¯'%Sã3\u0003\u009e³\u008f¾JóÀsâuµ«\u0097þIi]_$\u0017¯5øp\u009bG¸¦\n\bfjLÍ\u0007îäqÇA\u0007ã\u0006\u0000\u0099òjÆ¯\u0005Ñ\u0017<×o\u0007÷·ö\u001bõ\u009cÊ\u0005i±½ÊT1\u009bÂ4\u0001ùØìGUS\u0095ëÖ\u0085 3AN\u00adI¶/\u0093\u0017\u0003\u0003\u0098\u0087]×@\u0097\u0098·ÎØ\u0093\u0096æ\u0091\u000fcÕ2w\u0018Øp©\u0004+Núô\u0005ª´0©ÿ\u0006Ë\rlµ\u0018\u0081\u0004\u0095\u000f<w<ý¦\u00939YØ_×\u001d÷]\n=\u0018FEOöµ«|'*\u00ad\u008eûÌ£¾\u001fWc\u0005'·Q8j\u0084,ä£¨¤â²9pê1fÖ0QÔ\u0091Õä8/\u0005\u009fÂr§ý"
         .length();
      char var7 = 23;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var16, var16 + var7);
         int var10001 = -1;

         while (true) {
            char[] var32;
            label56: {
               char[] var20 = var10000.toCharArray();
               int var10003 = var20.length;
               int var12 = 0;
               var32 = var20;
               int _vf_len_1 = var10003;
               char[] var41;
               int var10004;
               if (var10003 <= 1) {
                  var41 = var20;
                  var10004 = var12;
               } else {
                  var32 = var20;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var41 = var20;
                  var10004 = var12;
               }

               while (true) {
                  var41[var10004] = (char)(var41[var10004] ^ switch (var12 % 7) {
                     case 0 -> 112;
                     case 1 -> 61;
                     case 2 -> 23;
                     case 3 -> 16;
                     case 4 -> 34;
                     case 5 -> 59;
                     default -> 17;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var41 = var32;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var41 = var32;
                     var10004 = var12;
                  }
               }
            }

            String var48 = new String(var32).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var48;
                  if ((var16 += var7) >= var10) {
                     d = var11;
                     e = new String[26];
                     long[] var4 = new long[3];
                     int var1 = 0;
                     String var2 = "d\u0002ø¶Æ#Ø =TÇü\u009e'\\.\u000fn~'\u008dJç9";
                     int var3 = "d\u0002ø¶Æ#Ø =TÇü\u009e'\\.\u000fn~'\u008dJç9".length();
                     int var0 = 0;

                     do {
                        int var27 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var27, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var27 = var1++;
                        long var50 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var49 = -1;
                        var4[var27] = var50;
                     } while (var0 < var3);

                     i = var4;
                     o = new Long[3];
                     B = a(32138, var13 ^ 4419376973975913518L);
                     Y = new GsonBuilder().disableHtmlEscaping().create();
                     int var18 = -1242936810 + -((char)-963);
                     var10001 = -1242936810 + -((char)-8343);
                     int var38 = (int)var13;
                     w = dev.purxiy.loader.fabric.bridge.RenderBridge.visualExecutor("Purxiy Profile IO");
                     m = LocalDate.now();
                     p = true;
                     h = new Int2FloatOpenHashMap();
                     a = System.nanoTime();
                     z = new double[21];
                     c = new double[21];
                     W = new long[21];
                     break label61;
                  }

                  var7 = var8.charAt(var16);
                  break;
               default:
                  if (var9 >= var11.length) {
                     d = var11;
                     e = new String[26];
                     break label61;
                  }
                  var11[var9++] = var48;
                  if ((var16 += var7) < var10) {
                     var7 = var8.charAt(var16);
                     continue label61;
                  }

                  var8 = "µA`q\u0094ÖY\u0080ÿ84pÒý9ZD`\u0000_Õ[\u009d¡ÿì\u0083\u000bF_T\u0004zä<\u0003";
                  var10 = "µA`q\u0094ÖY\u0080ÿ84pÒý9ZD`\u0000_Õ[\u009d¡ÿì\u0083\u000bF_T\u0004zä<\u0003".length();
                  var7 = 31;
                  var16 = -1;
            }

            var10000 = var8.substring(++var16, var16 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 13063) & 65535;
      if (e[var3] == null) {
         char[] var4 = d[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 214;
            case 1 -> 183;
            case 2 -> 238;
            case 3 -> 135;
            case 4 -> 98;
            case 5 -> 38;
            case 6 -> 3;
            case 7 -> 104;
            case 8 -> 95;
            case 9 -> 47;
            case 10 -> 8;
            case 11 -> 190;
            case 12 -> 55;
            case 13 -> 110;
            case 14 -> 31;
            case 15 -> 174;
            case 16 -> 68;
            case 17 -> 160;
            case 18 -> 28;
            case 19 -> 173;
            case 20 -> 14;
            case 21 -> 18;
            case 22 -> 84;
            case 23 -> 226;
            case 24 -> 34;
            case 25 -> 121;
            case 26 -> 20;
            case 27 -> 36;
            case 28 -> 132;
            case 29 -> 131;
            case 30 -> 1;
            case 31 -> 43;
            case 32 -> 207;
            case 33 -> 237;
            case 34 -> 54;
            case 35 -> 41;
            case 36 -> 240;
            case 37 -> 143;
            case 38 -> 155;
            case 39 -> 44;
            case 40 -> 15;
            case 41 -> 45;
            case 42 -> 254;
            case 43 -> 234;
            case 44 -> 159;
            case 45 -> 101;
            case 46 -> 236;
            case 47 -> 64;
            case 48 -> 51;
            case 49 -> 163;
            case 50 -> 117;
            case 51 -> 224;
            case 52 -> 81;
            case 53 -> 88;
            case 54 -> 206;
            case 55 -> 144;
            case 56 -> 91;
            case 57 -> 116;
            case 58 -> 33;
            case 59 -> 146;
            case 60 -> 187;
            case 61 -> 4;
            case 62 -> 188;
            case 63 -> 177;
            case 64 -> 108;
            case 65 -> 133;
            case 66 -> 99;
            case 67 -> 243;
            case 68 -> 139;
            case 69 -> 201;
            case 70 -> 184;
            case 71 -> 154;
            case 72 -> 103;
            case 73 -> 53;
            case 74 -> 74;
            case 75 -> 218;
            case 76 -> 137;
            case 77 -> 48;
            case 78 -> 217;
            case 79 -> 210;
            case 80 -> 169;
            case 81 -> 196;
            case 82 -> 109;
            case 83 -> 120;
            case 84 -> 79;
            case 85 -> 6;
            case 86 -> 72;
            case 87 -> 249;
            case 88 -> 181;
            case 89 -> 119;
            case 90 -> 111;
            case 91 -> 178;
            case 92 -> 2;
            case 93 -> 96;
            case 94 -> 153;
            case 95 -> 107;
            case 96 -> 222;
            case 97 -> 102;
            case 98 -> 16;
            case 99 -> 175;
            case 100 -> 176;
            case 101 -> 127;
            case 102 -> 76;
            case 103 -> 165;
            case 104 -> 7;
            case 105 -> 58;
            case 106 -> 23;
            case 107 -> 40;
            case 108 -> 49;
            case 109 -> 86;
            case 110 -> 12;
            case 111 -> 32;
            case 112 -> 179;
            case 113 -> 228;
            case 114 -> 147;
            case 115 -> 128;
            case 116 -> 70;
            case 117 -> 242;
            case 118 -> 199;
            case 119 -> 229;
            case 120 -> 134;
            case 121 -> 100;
            case 122 -> 78;
            case 123 -> 61;
            case 124 -> 255;
            case 125 -> 10;
            case 126 -> 233;
            case 127 -> 75;
            case 128 -> 82;
            case 129 -> 219;
            case 130 -> 19;
            case 131 -> 50;
            case 132 -> 171;
            case 133 -> 200;
            case 134 -> 211;
            case 135 -> 167;
            case 136 -> 67;
            case 137 -> 145;
            case 138 -> 24;
            case 139 -> 56;
            case 140 -> 90;
            case 141 -> 92;
            case 142 -> 158;
            case 143 -> 87;
            case 144 -> 191;
            case 145 -> 246;
            case 146 -> 125;
            case 147 -> 221;
            case 148 -> 114;
            case 149 -> 123;
            case 150 -> 83;
            case 151 -> 69;
            case 152 -> 245;
            case 153 -> 66;
            case 154 -> 57;
            case 155 -> 25;
            case 156 -> 172;
            case 157 -> 39;
            case 158 -> 9;
            case 159 -> 142;
            case 160 -> 203;
            case 161 -> 239;
            case 162 -> 65;
            case 163 -> 162;
            case 164 -> 73;
            case 165 -> 71;
            case 166 -> 29;
            case 167 -> 115;
            case 168 -> 37;
            case 169 -> 193;
            case 170 -> 150;
            case 171 -> 235;
            case 172 -> 130;
            case 173 -> 52;
            case 174 -> 60;
            case 175 -> 35;
            case 176 -> 213;
            case 177 -> 0;
            case 178 -> 247;
            case 179 -> 89;
            case 180 -> 140;
            case 181 -> 241;
            case 182 -> 151;
            case 183 -> 166;
            case 184 -> 106;
            case 185 -> 21;
            case 186 -> 225;
            case 187 -> 208;
            case 188 -> 232;
            case 189 -> 250;
            case 190 -> 186;
            case 191 -> 148;
            case 192 -> 46;
            case 193 -> 156;
            case 194 -> 85;
            case 195 -> 164;
            case 196 -> 170;
            case 197 -> 192;
            case 198 -> 13;
            case 199 -> 197;
            case 200 -> 122;
            case 201 -> 198;
            case 202 -> 17;
            case 203 -> 152;
            case 204 -> 97;
            case 205 -> 189;
            case 206 -> 251;
            case 207 -> 215;
            case 208 -> 157;
            case 209 -> 62;
            case 210 -> 129;
            case 211 -> 138;
            case 212 -> 195;
            case 213 -> 220;
            case 214 -> 80;
            case 215 -> 227;
            case 216 -> 77;
            case 217 -> 216;
            case 218 -> 136;
            case 219 -> 244;
            case 220 -> 30;
            case 221 -> 212;
            case 222 -> 253;
            case 223 -> 231;
            case 224 -> 161;
            case 225 -> 149;
            case 226 -> 248;
            case 227 -> 94;
            case 228 -> 112;
            case 229 -> 168;
            case 230 -> 26;
            case 231 -> 42;
            case 232 -> 22;
            case 233 -> 141;
            case 234 -> 180;
            case 235 -> 252;
            case 236 -> 59;
            case 237 -> 194;
            case 238 -> 209;
            case 239 -> 113;
            case 240 -> 223;
            case 241 -> 185;
            case 242 -> 230;
            case 243 -> 105;
            case 244 -> 93;
            case 245 -> 118;
            case 246 -> 205;
            case 247 -> 182;
            case 248 -> 204;
            case 249 -> 124;
            case 250 -> 11;
            case 251 -> 202;
            case 252 -> 126;
            case 253 -> 27;
            case 254 -> 63;
            default -> 5;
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

         e[var3] = new String(var4).intern();
      }

      return e[var3];
   }

   private static long a(int var0, long var1) {
      if (o == null || i == null) {
         return 0L;
      }
      int var3 = (var0 ^ (int)var1 ^ 1906) & 32767;
      if (o[var3] == null) {
         o[var3] = i[var3] ^ var1;
      }

      return o[var3];
   }

   private static record Inner_n(ProfileVersion v, CompletableFuture<ProfileStats.i> C) {
      public ProfileVersion target() {
         return this.v;
      }

      public CompletableFuture<ProfileStats.i> task() {
         return this.C;
      }
   }
}
