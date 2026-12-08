package dev.purxiy.features.skins3d;

public final class Skins3dISO885916 implements Skins3dListener_Y {
   private static final Skins3dHelper_A.p M;
   private static final float R = 1.0F;
   private static final int i = 1;
   private static final int a;
   private static final int w;
   private final Skins3dHelper_M h = new Skins3dHelper_M();
   private final Skins3dHelper_M d = new Skins3dHelper_M();
   private final Skins3dHelper_M T = new Skins3dHelper_M();

   @Override
   public float cadence(float var1) {
      return dev.purxiy.features.skins3d.Skins3dHelper_A.mix(1.7F, 1.25F, var1);
   }

   @Override
   public int habits() {
      return 3;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 3 ? 1.4F : (var1 == 2 ? 3.0F : 2.6F);
   }

   @Override
   public void move(Skins3dHelper_M var1, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      long var4 = 96194965299618L;
      long var6 = var4 ^ 21758962457112L;
      long var8 = var4 ^ 78448745866191L;
      long var10 = var4 ^ 129095650881455L;
      long var12 = var4 ^ 50495884199832L;
      P(var1, var3, var8);
      if (var3.W > 0.0F) {
         this.h.set(var2);
         dev.purxiy.features.skins3d.Skins3dHelper_A.stride(this.h, var3, M, M);
         C(var10, this.h, var3);
         if (var3.H > 0.0F) {
            this.d.set(var2);
            n(this.d, var12, var3);
            this.h.lerp(this.d, var3.H * (1.0F - var3.U));
         }

         var1.lerp(this.h, var3.W);
      }

      if (var3.f > 0.0F) {
         this.T.set(var1);
         W(this.T, var3, var6);
         var1.lerp(this.T, var3.f);
      }

      float var14 = var3.c;
      if (var14 > 0.0F) {
         var1.b += 0.3F * var14;
         var1.o -= 0.3F * var14;
         var1.y += 0.2F * var14;
         var1.v -= 0.2F * var14;
      }

      dev.purxiy.features.skins3d.Skins3dHelper_A.busyArms(var1, var2, var3);
   }

   private static void P(Skins3dHelper_M var0, Skins3dHelper_G var1, long var2) {
      long var4 = var2 ^ 55182440844384L;
      float var7 = dev.purxiy.features.skins3d.Skins3dHelper_A.breath(var1, 2.2F);
      byte var6 = 0;
      Skins3dHelper_G var10000 = var1;
      if (var6 == 0) {
         if (var1.h) {
            var0.s = -0.45F - 0.04F * var7;
            var0.f = 0.0F;
            var0.e = 0.05F;
            var0.g = 0.0F;
         }

         var10000 = var1;
      }

      if (var6 == 0) {
         if (var10000.r) {
            var0.n = -0.45F - 0.04F * var7;
            var0.D = 0.0F;
            var0.X = -0.05F;
            var0.Y = 0.0F;
         }

         var0.v += 0.03F * var7;
         C(var4, var0, var1);
         var10000 = var1;
      }

      byte var16;
      label76: {
         label84: {
            int var13 = var10000.k;
            var16 = var6;
            if (var2 >= 1L) {
               if (var6 == 0) {
                  label70: {
                     if (var10000.k == 1) {
                        var10000 = var1;
                        if (var2 < 0L) {
                           break label70;
                        }

                        float var8 = var1.R;
                        float var9 = dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var8, 0.25F, 0.25F);
                        var0.t += 0.38F * var9;
                        var0.v -= 0.06F * var9;
                        if (var6 == 0) {
                           return;
                        }
                     }

                     var10000 = var1;
                  }

                  var16 = var6;
                  if (var2 < 1L) {
                     break label76;
                  }

                  if (var6 != 0) {
                     break label84;
                  }

                  var13 = var10000.k;
               }

               var16 = 2;
            }

            if (var13 == var16) {
               float var10 = var1.R;
               var0.L = var0.L + 0.65F * (float)Math.sin((double)var10 * Math.PI * 2.0) * dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var10, 0.12F, 0.12F);
               if (var6 == 0) {
                  return;
               }
            }

            var10000 = var1;
         }

         var16 = var6;
      }

      if (var16 == 0) {
         if (var10000.k != 3) {
            return;
         }

         var10000 = var1;
      }

      float var11 = var10000.R;
      float var12 = dev.purxiy.features.skins3d.Skins3dHelper_A.hold(var11, 0.18F, 0.3F);
      var10000 = var1;
      if (var6 == 0) {
         if (var1.h) {
            var0.s = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.s, -2.6F, var12);
            var0.e = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.e, 0.45F, var12);
         }

         var10000 = var1;
      }

      if (var10000.r) {
         var0.n = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.n, -2.6F, var12);
         var0.X = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var0.X, -0.45F, var12);
      }

      var0.h = var0.h + 2.2F * (float)Math.sin(Math.PI * (double)dev.purxiy.features.skins3d.Skins3dHelper_A.clamp01((var11 - 0.12F) / 0.38F));
      var0.v -= 0.2F * var12;
   }

   private static void C(long var0, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      float var5;
      label28: {
         boolean var4 = false;
         int var10000 = 0;
         var5 = var3.U;
         if (var0 > 1L) {
            if (false) {
               break label28;
            }

            float var6;
            var10000 = (var6 = var5 - 0.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         }

         if (var10000 <= 0) {
            return;
         }

         var2.y += 0.5F * var5;
         var2.v -= 0.45F * var5;
      }

      if (var3.h) {
         var2.s = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var2.s, -0.55F, var5);
      }

      if (var3.r) {
         var2.n = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(var2.n, -0.55F, var5);
      }

      var2.b += 0.45F * var5;
      var2.o -= 0.45F * var5;
   }

   private static void n(Skins3dHelper_M var0, long var1, Skins3dHelper_G var3) {
      float var5 = var3.N;
      float var6 = 1.0F + 0.14F * (float)Math.sin((double)(var5 + 1.2F));
      var0.y = var6;
      var0.m = 0.0F;
      var0.v = var0.v - var6 * 0.85F - 0.12F;
      boolean var4 = false;
      var0.L *= 0.5F;
      Skins3dHelper_G var10000 = var3;
      if (!var4) {
         if (var3.h) {
            var0.s = -var6 + 0.85F * (float)Math.sin((double)var5);
            var0.f = 0.0F;
            var0.e = 0.12F;
            var0.g = 0.0F;
         }

         var10000 = var3;
      }

      if (var10000.r) {
         var0.n = -var6 + 0.85F * (float)Math.sin((double)(var5 - 0.35F));
         var0.D = 0.0F;
         var0.X = -0.12F;
         var0.Y = 0.0F;
      }

      var0.d = -0.1F + 0.9F * (float)Math.sin((double)(var5 + 2.6F));
      var0.q = -0.1F + 0.9F * (float)Math.sin((double)(var5 + 2.25F));
      var0.b = 0.05F;
      var0.o = -0.05F;
      var0.H = var0.M = 0.0F;
      var0.h = 1.6F * Math.max(0.0F, (float)Math.sin((double)(var5 + 0.4F)));
      var0.A = 0.0F;
      var0.V = 0.0F;
   }

   private static void W(Skins3dHelper_M var0, Skins3dHelper_G var1, long var2) {
      float var5 = var1.H * (1.0F - var1.U);
      float var6 = var1.d;
      float var7 = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(-2.4F, -2.0F, var5);
      boolean var4 = false;
      float var8 = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(0.45F, 0.12F, var5);
      Skins3dHelper_G var10000 = var1;
      if (!var4) {
         if (var1.h) {
            var0.s = var7;
            var0.f = 0.0F;
            var0.e = var8;
         }

         var10000 = var1;
      }

      if (var10000.r) {
         var0.n = var7;
         var0.D = 0.0F;
         var0.X = -var8;
      }

      float var9 = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(-0.7F * var6, 1.0F, var5);
      var0.d = var9;
      var0.q = var9;
      var0.y = dev.purxiy.features.skins3d.Skins3dHelper_A.mix(0.05F, 0.85F, var5);
      var0.v = var0.v - var0.y * 0.85F;
      var0.h = 0.0F;
   }

   static {
      long var1 = 61086491751468L;
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "îE\u0096dÎ¤4/:\u0007ÞlÎ¤4.";
      int var6 = "îE\u0096dÎ¤4/:\u0007ÞlÎ¤4.".length();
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

      a = (int)var0[1];
      w = (int)var0[0];
      M = new Skins3dHelper_A.p(0.5F, 0.0F, 0.0F, 0.0F, 0.15F, 0.22F, 0.55F, 0.12F, 0.0F, 0.0F, 0.1F, 0.06F, 0.6F, 1.2F, 0.09F, 0.25F, 0.04F);
   }
}
