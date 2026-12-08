package dev.purxiy.features.skins3d;

import org.joml.Vector3f;

public final class Skins3dISO885914 implements Skins3dListener_Y {
   private static final Skins3dHelper_A.p x;
   private static final Skins3dHelper_A.p S;
   private static final Skins3dHelper_A.p u;
   private static final int Y = 1;
   private static final int N;
   private static final int i;
   private final Skins3dHelper_M V = new Skins3dHelper_M();
   private final Skins3dHelper_M A = new Skins3dHelper_M();
   private final Skins3dHelper_M k = new Skins3dHelper_M();
   private static final float h = 9.4F;
   private static final Vector3f Q;
   private static final Vector3f l;

   @Override
   public float cadence(float var1) {
      return Skins3dHelper_A.mix(1.0F, 1.0F, var1);
   }

   @Override
   public int habits() {
      return 3;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 1 ? 2.6F : (var1 == 2 ? 2.4F : 3.0F);
   }

   @Override
   public void move(Skins3dHelper_M var1, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      long var4 = 96194965299618L;
      long var6 = var4 ^ 5548986891695L;
      long var8 = var4 ^ 113688311726586L;
      long var10 = var4 ^ 85394569275599L;
      o(var8, var1, var3);
      if (var3.W > 0.0F) {
         this.V.set(var2);
         Skins3dHelper_A.stride(this.V, var3, x, S);
         var1.lerp(this.V, var3.W * (1.0F - var3.U));
      }

      if (var3.U > 0.0F) {
         this.A.set(var2);
         Z(this.A, var3, var6);
         var1.lerp(this.A, var3.U * (1.0F - var3.f));
      }

      if (var3.f > 0.0F) {
         this.k.set(var1);
         M(var10, this.k, var3);
         var1.lerp(this.k, var3.f);
      }

      float var12 = var3.c;
      if (var12 > 0.0F) {
         var1.H += 1.4F * var12;
         var1.M += 1.2F * var12;
         var1.d -= 0.7F * var12;
         var1.q -= 0.45F * var12;
         var1.b += 0.2F * var12;
         var1.o -= 0.2F * var12;
         var1.y += 0.45F * var12;
         var1.v -= 0.4F * var12;
         if (var3.h) {
            var1.s = Skins3dHelper_A.mix(var1.s, -0.85F, var12);
            var1.g = Skins3dHelper_A.mix(var1.g, 0.15F, var12);
         }

         if (var3.r) {
            var1.n = Skins3dHelper_A.mix(var1.n, 0.5F, var12);
            var1.X = Skins3dHelper_A.mix(var1.X, -0.7F, var12);
            var1.Y = Skins3dHelper_A.mix(var1.Y, 0.6F, var12);
         }
      }

      Skins3dHelper_S.pose(var1, var3);
      Skins3dHelper_A.busyArms(var1, var2, var3);
   }

   private static void o(long var0, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      float var5 = Skins3dHelper_A.breath(var3, 3.0F);
      float var6 = (float)Math.sin((double)(var3.V * 0.9F));
      byte var4 = 0;
      Skins3dHelper_G var10000 = var3;
      byte var10001 = var4;
      if (var0 >= 1L) {
         if (var4 == 0) {
            if (var3.h) {
               var2.s = -0.05F;
               var2.f = 0.0F;
               var2.e = 0.08F + 0.02F * var5;
               var2.g = 0.18F;
            }

            var10000 = var3;
         }

         var10001 = var4;
      }

      if (var10001 == 0) {
         if (var10000.r) {
            var2.n = -0.05F;
            var2.D = 0.0F;
            var2.X = -0.08F - 0.02F * var5;
            var2.Y = 0.18F;
         }

         var2.V += 0.45F * var6;
         var2.H = var2.H + 0.12F * Math.max(0.0F, -var6);
         var2.M = var2.M + 0.12F * Math.max(0.0F, var6);
         var2.v += 0.02F * var5;
         var10000 = var3;
      }

      float var7 = var10000.R;
      int var12 = var3.k;
      var10001 = var4;
      if (var0 > 1L) {
         if (var4 == 0) {
            label57: {
               if (var3.k == 1) {
                  var10000 = var3;
                  if (var4 != 0) {
                     break label57;
                  }

                  if (var3.h) {
                     float var8 = Skins3dHelper_A.hold(var7, 0.18F, 0.22F);
                     float var9 = Skins3dHelper_A.hold((var7 - 0.55F) / 0.18F, 0.3F, 0.5F);
                     var2.s = Skins3dHelper_A.mix(var2.s, -1.15F - 0.45F * var9, var8);
                     var2.f = Skins3dHelper_A.mix(var2.f, -0.55F + 0.3F * var9, var8);
                     var2.e = Skins3dHelper_A.mix(var2.e, 0.05F, var8);
                     var2.g = Skins3dHelper_A.mix(var2.g, 1.55F - 1.0F * var9, var8);
                     var2.v += 0.32F * var8 * (1.0F - var9);
                     var2.L -= 0.3F * var8 * (1.0F - var9);
                     if (var4 == 0) {
                        return;
                     }
                  }
               }

               var10000 = var3;
            }

            var12 = var10000.k;
         }

         var10001 = var4;
      }

      if (var0 >= 0L) {
         if (var10001 == 0) {
            if (var12 == 2) {
               float var10 = Skins3dHelper_A.hold(var7, 0.15F, 0.15F);
               float var11 = (float)Math.sin((double)var7 * Math.PI * 2.0 * 1.5);
               var2.t += 0.32F * var11 * var10;
               var2.v = var2.v + 0.12F * var10 * (float)Math.cos((double)var7 * Math.PI * 2.0 * 1.5);
               if (var4 == 0) {
                  return;
               }
            }

            var12 = var3.k;
         }

         var10001 = 3;
      }

      if (var12 == var10001) {
         var2.L = var2.L + 0.65F * (float)Math.sin((double)var7 * Math.PI * 2.0) * Skins3dHelper_A.hold(var7, 0.12F, 0.12F);
      }
   }

   private static void Z(Skins3dHelper_M var0, Skins3dHelper_G var1, long var2) {
      float var5 = var1.W;
      float var6 = var1.N;
      float var7 = (float)Math.cos((double)var6);
      float var8 = Math.max(0.0F, (float)Math.sin((double)(var6 + 0.3F)));
      float var9 = Math.max(0.0F, -((float)Math.sin((double)(var6 + 0.3F))));
      var0.y = 0.78F;
      var0.m = 0.14F;
      var0.v = var0.v - 0.78F - 0.18F;
      var0.L -= 0.14F;
      var0.d = -1.3F + u.legSwing() * var7 * var5 - u.lift() * var8 * var5;
      var0.q = -1.0F - u.legSwing() * var7 * var5 - u.lift() * var9 * var5;
      var0.b = 0.7F;
      boolean var4 = false;
      var0.o = -0.7F;
      var0.w = 0.3F;
      var0.F = -0.3F;
      var0.H = 2.25F + u.knee() * var8 * var5;
      var0.M = 2.0F + u.knee() * var9 * var5;
      Skins3dHelper_G var10000 = var1;
      if (!var4) {
         if (var1.h) {
            var0.s = -1.1F;
            var0.f = 0.15F;
            var0.e = -0.05F;
            var0.g = 0.2F;
         }

         var10000 = var1;
      }

      if (var10000.r) {
         var0.n = 0.75F - 0.25F * var7 * var5;
         var0.D = -0.2F;
         var0.X = -1.05F;
         var0.Y = 0.95F;
      }

      var0.h = u.bounce() * Math.abs((float)Math.sin((double)var6)) * var5;
      var0.A = u.roll() * (float)Math.sin((double)var6) * var5;
      var0.V = u.hips() * (float)Math.sin((double)var6) * var5;
   }

   @Override
   public void finish(Skins3dISO88591 var1, Skins3dHelper_G var2) {
      float var3 = var2.U * (1.0F - var2.f) * (float)(var2.h && var2.S == 0 ? 1 : 0);
      if (!(var3 <= 0.0F)) {
         float var4 = (float)Math.sin((double)var2.N) * var2.W;
         Q.set(-1.6F, 24.0F - var1.b[6] - 0.35F, -5.2F - 1.6F * var4);
         Skins3dHelper_C.reach(var1, 2, Q, 9.4F, l, var3);
      }
   }

   private static void M(long var0, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      float var5 = var3.d;
      float var6 = 1.0F - var5;
      boolean var4 = false;
      float var13;
      int var10000 = (var13 = var3.j - 0.0F) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
      if (!var4) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var7 = var10000;
      Skins3dHelper_G var12 = var3;
      if (!var4) {
         if (var3.h) {
            var2.s = Skins3dHelper_A.mix(-1.45F, -0.9F, var6);
            var2.f = 0.0F;
            var2.e = Skins3dHelper_A.mix(1.05F, 1.25F, var6);
            var2.g = 0.3F;
         }

         var12 = var3;
      }

      if (var12.r) {
         var2.n = Skins3dHelper_A.mix(-1.45F, -0.9F, var6);
         var2.D = 0.0F;
         var2.X = -Skins3dHelper_A.mix(1.05F, 1.25F, var6);
         var2.Y = 0.3F;
      }

      float var8 = Skins3dHelper_A.mix(-1.2F, -0.5F, var6);
      float var9 = Skins3dHelper_A.mix(1.6F, 0.9F, var6);
      float var10 = Skins3dHelper_A.mix(0.45F, 0.15F, var6);
      float var11 = Skins3dHelper_A.mix(0.45F, 0.6F, var6);
      var2.d = var7 != 0 ? var8 : var10;
      var2.H = var7 != 0 ? var9 : var11;
      var2.q = var7 != 0 ? var10 : var8;
      var2.M = var7 != 0 ? var11 : var9;
      var2.y = 0.12F;
      var2.v -= 0.12F;
   }

   static {
      long var1 = 49031206808092L;
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "Ó\u0091\u0003Ð÷ª*\u001f\u0090îA\u0087÷ª*\u001e";
      int var6 = "Ó\u0091\u0003Ð÷ª*\u001f\u0090îA\u0087÷ª*\u001e".length();
      int var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var4++;
         long var10004 = (
               ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L
            )
            ^ var1;
         byte var10003 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      N = (int)var0[1];
      i = (int)var0[0];
      x = new Skins3dHelper_A.p(0.75F, 0.85F, 0.08F, 0.3F, 0.1F, 0.45F, 0.05F, 0.08F, 0.3F, 0.25F, 0.06F, 0.08F, 0.5F, 1.0F, 0.02F, 0.2F, 0.02F);
      S = new Skins3dHelper_A.p(1.05F, 1.55F, 0.18F, 0.4F, 0.3F, 1.0F, 0.15F, 0.1F, 1.35F, 0.25F, 0.32F, 0.16F, 1.0F, 1.3F, 0.02F, 0.1F, 0.02F);
      u = new Skins3dHelper_A.p(0.35F, 0.5F, 0.0F, 0.3F, 0.3F, 0.3F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.04F, 0.35F, 1.0F, 0.04F, 0.25F, 0.0F);
      Q = new Vector3f();
      l = new Vector3f(-1.0F, 0.2F, 0.15F);
   }
}
