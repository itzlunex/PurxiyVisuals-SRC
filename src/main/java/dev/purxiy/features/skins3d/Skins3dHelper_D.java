package dev.purxiy.features.skins3d;

public final class Skins3dHelper_D implements Skins3dListener_Y {
   private static final Skins3dHelper_A.p Y = new Skins3dHelper_A.p(0.6F, 1.0F, 0.08F, 0.35F, 0.35F, 0.5F, 0.12F, 0.22F, 0.5F, 0.45F, 0.0F, 0.05F, 1.3F, 1.6F, 0.07F, 0.0F, 0.0F);
   private static final Skins3dHelper_A.p X = new Skins3dHelper_A.p(0.95F, 1.6F, 0.15F, 0.4F, 0.45F, 0.95F, 0.2F, 0.35F, 0.9F, 0.4F, 0.22F, 0.08F, 1.8F, 2.0F, 0.06F, 0.0F, 0.0F);
   private static final Skins3dHelper_A.p q = new Skins3dHelper_A.p(0.6F, 1.35F, 0.4F, 0.2F, 0.6F, 0.1F, 0.95F, 0.12F, 0.95F, 0.1F, 0.22F, 0.02F, 0.9F, 0.8F, 0.04F, 0.0F, 0.0F);
   private static final int m = 1;
   private static final int A;
   private static final float c = 7.1F;
   private final Skins3dHelper_M N = new Skins3dHelper_M();
   private final Skins3dHelper_M v = new Skins3dHelper_M();

   @Override
   public float cadence(float var1) {
      return Skins3dHelper_A.mix(1.0F, 1.2F, var1);
   }

   @Override
   public int habits() {
      return 2;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 1 ? 2.4F : 2.0F;
   }

   @Override
   public void move(Skins3dHelper_M var1, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      long var4 = 96194965299618L;
      long var6 = var4 ^ 85123936523044L;
      long var8 = var4 ^ 99730902223483L;
      J(var1, var3, var6);
      if (var3.W > 0.0F) {
         this.N.set(var2);
         Skins3dHelper_A.stride(this.N, var3, Skins3dHelper_A.p.mix(Y, q, var3.U), X);
         var1.lerp(this.N, var3.W);
      }

      if (var3.f > 0.0F) {
         this.v.set(var1);
         K(this.v, var8, var3);
         var1.lerp(this.v, var3.f);
      }

      float var10 = var3.c;
      if (var10 > 0.0F) {
         var1.H += 0.9F * var10;
         var1.M += 0.9F * var10;
         var1.d -= 0.4F * var10;
         var1.q -= 0.4F * var10;
      }

      Skins3dHelper_A.busyArms(var1, var2, var3);
   }

   private static void J(Skins3dHelper_M var0, Skins3dHelper_G var1, long var2) {
      float var5 = var1.U;
      byte var4 = 0;
      float var6 = 0.5F + 0.5F * (float)Math.sin((double)(var1.V * 2.0F) * Math.PI * 1.3);
      Skins3dHelper_G var10000 = var1;
      byte var10001 = var4;
      if (var2 >= 0L) {
         if (var4 == 0) {
            if (var1.h) {
               var0.s = Skins3dHelper_A.mix(-0.05F, -0.95F, var5);
               var0.f = 0.0F;
               var0.e = Skins3dHelper_A.mix(0.2F + 0.04F * var6, 0.12F, var5);
               var0.g = Skins3dHelper_A.mix(0.15F, 1.0F, var5);
            }

            var10000 = var1;
         }

         var10001 = var4;
      }

      if (var10001 == 0) {
         if (var10000.r) {
            var0.n = Skins3dHelper_A.mix(-0.05F, -0.95F, var5);
            var0.D = 0.0F;
            var0.X = -Skins3dHelper_A.mix(0.2F + 0.04F * var6, 0.12F, var5);
            var0.Y = Skins3dHelper_A.mix(0.15F, 1.0F, var5);
         }

         var0.H = var0.H + Skins3dHelper_A.mix(0.08F + 0.16F * var6, 0.7F, var5);
         var0.M = var0.M + Skins3dHelper_A.mix(0.08F + 0.16F * var6, 0.7F, var5);
         var0.d -= 0.35F * var5;
         var0.q -= 0.35F * var5;
         var0.y += 0.22F * var5;
         var10000 = var1;
      }

      label80: {
         int var13 = var10000.k;
         var10001 = var4;
         if (var2 > 0L) {
            if (var4 == 0) {
               label67: {
                  label66: {
                     if (var10000.k == 1) {
                        var10000 = var1;
                        var10001 = var4;
                        if (var2 < 0L) {
                           break label67;
                        }

                        if (var4 != 0) {
                           break label66;
                        }

                        if (var1.h) {
                           float var7 = var1.R;
                           float var8 = Skins3dHelper_A.hold(var7, 0.18F, 0.2F);
                           float var9 = (float)Math.sin((double)var7 * Math.PI * 2.0 * 5.0);
                           var0.s = Skins3dHelper_A.mix(var0.s, -2.55F, var8);
                           var0.e = Skins3dHelper_A.mix(var0.e, 0.55F + 0.32F * var9, var8);
                           var0.g = Skins3dHelper_A.mix(var0.g, 0.35F + 0.15F * var9, var8);
                           if (var4 == 0) {
                              return;
                           }
                        }
                     }

                     var10000 = var1;
                  }

                  var10001 = var4;
               }

               if (var10001 != 0) {
                  break label80;
               }

               var13 = var10000.k;
            }

            var10001 = 2;
         }

         if (var13 != var10001) {
            return;
         }

         var10000 = var1;
      }

      float var10 = var10000.R;
      float var11 = Skins3dHelper_A.hold(var10, 0.15F, 0.2F);
      float var12 = (float)Math.sin((double)var10 * Math.PI * 2.0 * 4.0);
      var10000 = var1;
      if (var4 == 0) {
         if (var1.h) {
            var0.s = Skins3dHelper_A.mix(var0.s, -0.55F - 0.35F * var12, var11);
            var0.e = Skins3dHelper_A.mix(var0.e, 0.35F, var11);
            var0.g = Skins3dHelper_A.mix(var0.g, 1.7F, var11);
         }

         var10000 = var1;
      }

      if (var10000.r) {
         var0.n = Skins3dHelper_A.mix(var0.n, -0.55F + 0.35F * var12, var11);
         var0.X = Skins3dHelper_A.mix(var0.X, -0.35F, var11);
         var0.Y = Skins3dHelper_A.mix(var0.Y, 1.7F, var11);
      }

      var0.h = var0.h + 0.8F * var11 * Math.abs(var12);
   }

   private static void K(Skins3dHelper_M var0, long var1, Skins3dHelper_G var3) {
      float var5 = var3.d;
      boolean var4 = false;
      Skins3dHelper_G var10000 = var3;
      if (!var4) {
         if (var3.h) {
            var0.s = -2.7F;
            var0.f = 0.0F;
            var0.e = 0.6F;
            var0.g = 0.2F;
         }

         var10000 = var3;
      }

      if (var10000.r) {
         var0.n = -2.7F;
         var0.D = 0.0F;
         var0.X = -0.6F;
         var0.Y = 0.2F;
      }

      var0.d = -0.35F * var5;
      var0.q = -0.35F * var5;
      var0.H = 1.3F * var5 + 0.2F;
      var0.M = 1.1F * var5 + 0.2F;
      var0.b = 0.08F;
      var0.o = -0.08F;
   }

   @Override
   public void finish(Skins3dISO88591 var1, Skins3dHelper_G var2) {
      float var3 = (float)Math.pow(Math.abs(Math.cos((double)var2.N)), 4.0) * var2.ground();
      float var4 = 0.04F * var3 - 0.02F * (1.0F - var3) * var2.ground() + 0.12F * var2.c - 0.04F * var2.f * var2.d;
      float var5 = 1.0F - var4;
      float var6 = 1.0F + var4 * 0.6F;
      var1.z[0] = var1.z[0] * var5;
      var1.N[0] = var1.N[0] * var6;
      var1.x[0] = var1.x[0] * var6;
      var1.b[0] = var1.b[0] + 7.1F * (1.0F - var5);
   }

   static {
      long var2 = 104298118023826L;
      long var10002 = -6189464773994313072L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      A = (int)var0;
   }
}
