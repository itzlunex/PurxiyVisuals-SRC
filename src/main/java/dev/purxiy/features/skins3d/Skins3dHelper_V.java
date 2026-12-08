package dev.purxiy.features.skins3d;

public final class Skins3dHelper_V implements Skins3dListener_Y {
   private static final Skins3dHelper_A.p g = new Skins3dHelper_A.p(0.42F, 0.5F, 0.05F, 0.3F, 0.1F, 0.22F, 0.24F, 0.16F, 0.5F, 0.2F, -0.03F, 0.07F, 0.35F, 1.0F, 0.05F, 0.4F, 0.025F);
   private static final Skins3dHelper_A.p n = new Skins3dHelper_A.p(0.8F, 1.1F, 0.15F, 0.35F, 0.25F, 0.85F, 0.1F, 0.12F, 1.35F, 0.15F, 0.2F, 0.14F, 1.0F, 1.4F, 0.04F, 0.3F, 0.04F);
   private static final Skins3dHelper_A.p o = new Skins3dHelper_A.p(0.55F, 1.25F, 0.35F, 0.2F, 0.45F, 0.1F, 0.8F, 0.06F, 1.05F, 0.1F, 0.42F, 0.04F, 0.6F, 0.8F, 0.03F, 0.2F, 0.02F);
   private static final int L = 1;
   private static final int i;
   private final Skins3dHelper_M s = new Skins3dHelper_M();
   private final Skins3dHelper_M I = new Skins3dHelper_M();

   @Override
   public float cadence(float var1) {
      return Skins3dHelper_A.mix(1.15F, 1.05F, var1);
   }

   @Override
   public int habits() {
      return 2;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 2 ? 2.6F : 3.4F;
   }

   @Override
   public void move(Skins3dHelper_M var1, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      long var4 = 96194965299618L;
      long var6 = var4 ^ 64306246555150L;
      long var10001 = var4 ^ 132353461841117L;
      int var8 = (int)((var4 ^ 132353461841117L) >>> 48);
      int var9 = (int)((var4 ^ 132353461841117L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var4 ^ 126232980032696L;
      float var13 = var3.U;
      k(var1, var3, var11);
      if (var3.W > 0.0F) {
         this.s.set(var2);
         Skins3dHelper_A.stride(this.s, var3, Skins3dHelper_A.p.mix(g, o, var13), n);
         var1.lerp(this.s, var3.W);
      }

      if (var3.f > 0.0F) {
         this.I.set(var1);
         n(var6, this.I, var3);
         var1.lerp(this.I, var3.f);
      }

      I((char)var8, var1, var9, var3, (char)var10);
      Skins3dHelper_A.busyArms(var1, var2, var3);
   }

   private static void k(Skins3dHelper_M var0, Skins3dHelper_G var1, long var2) {
      float var5 = Skins3dHelper_A.breath(var1, 3.4F);
      byte var4 = 0;
      float var6 = var1.U;
      Skins3dHelper_G var10000 = var1;
      byte var10001 = var4;
      if (var2 > 0L) {
         if (var4 == 0) {
            if (var1.h) {
               var0.s = Skins3dHelper_A.mix(-0.12F, -0.75F, var6);
               var0.f = 0.0F;
               var0.e = Skins3dHelper_A.mix(0.13F + 0.025F * var5, 0.05F, var6);
               var0.g = Skins3dHelper_A.mix(0.25F, 1.05F, var6);
            }

            var10000 = var1;
         }

         var10001 = var4;
      }

      if (var10001 == 0) {
         if (var10000.r) {
            var0.n = Skins3dHelper_A.mix(-0.12F, -0.75F, var6);
            var0.D = 0.0F;
            var0.X = -Skins3dHelper_A.mix(0.13F + 0.025F * var5, 0.05F, var6);
            var0.Y = Skins3dHelper_A.mix(0.25F, 1.05F, var6);
         }

         var0.y += 0.42F * var6;
         var0.v -= 0.42F * var6;
         var0.H += 0.45F * var6;
         var0.M += 0.45F * var6;
         var0.v += 0.02F * var5;
         var10000 = var1;
      }

      label66: {
         label74: {
            int var12 = var10000.k;
            var10001 = var4;
            if (var2 > 0L) {
               if (var4 == 0) {
                  label60: {
                     if (var10000.k == 1) {
                        var10000 = var1;
                        if (var2 < 1L) {
                           break label60;
                        }

                        float var7 = var1.R;
                        float var8 = (float)Math.sin((double)var7 * Math.PI * 2.0) * Skins3dHelper_A.hold(var7, 0.15F, 0.15F);
                        var0.L += 0.55F * var8;
                        var0.v = var0.v - 0.06F * Math.abs(var8);
                        if (var4 == 0) {
                           return;
                        }
                     }

                     var10000 = var1;
                  }

                  var10001 = var4;
                  if (var2 <= 1L) {
                     break label66;
                  }

                  if (var4 != 0) {
                     break label74;
                  }

                  var12 = var10000.k;
               }

               var10001 = 2;
            }

            if (var12 != var10001) {
               return;
            }

            var10000 = var1;
         }

         var10001 = var4;
      }

      if (var10001 == 0) {
         if (!var10000.h) {
            return;
         }

         var10000 = var1;
      }

      float var10 = var10000.R;
      float var11 = Skins3dHelper_A.hold(var10, 0.2F, 0.2F);
      float var9 = (float)((double)var10 * Math.PI * 2.0 * 3.0);
      var0.s = Skins3dHelper_A.mix(var0.s, -0.62F + 0.1F * (float)Math.sin((double)var9), var11);
      var0.f = Skins3dHelper_A.mix(var0.f, 0.35F, var11);
      var0.e = Skins3dHelper_A.mix(var0.e, -0.05F + 0.08F * (float)Math.cos((double)var9), var11);
      var0.g = Skins3dHelper_A.mix(var0.g, 1.05F, var11);
      var0.v += 0.12F * var11;
   }

   private static void n(long var0, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      float var8 = 0.0F;
      float var10 = 0.0F;
      float var11 = 0.0F;
      float var13 = 0.0F;
      float var5 = var3.d;
      float var6 = (float)Math.sin((double)(var3.V * 16.0F)) * 0.14F;
      boolean var4 = false;
      Skins3dHelper_G var10000 = var3;
      boolean var10001 = var4;
      if (var0 > 1L) {
         if (!var4) {
            if (var3.h) {
               var2.s = -2.2F - 0.35F * (1.0F - var5) + var6;
               var2.f = 0.0F;
               var2.e = 0.55F;
               var2.g = 0.35F;
            }

            var10000 = var3;
         }

         var10001 = var4;
      }

      if (!var10001) {
         if (var10000.r) {
            var2.n = -2.2F - 0.35F * (1.0F - var5) - var6;
            var2.D = 0.0F;
            var2.X = -0.55F;
            var2.Y = 0.35F;
         }

         var10000 = var3;
      }

      float var7;
      var7 = var10000.j;
      var8 = var7;
      label74:
      if (!var4) {
         float var10002 = 0.0F;
         if (var0 > 1L) {
            if (!(var7 > 0.0F)) {
               var8 = 0.15F;
               break label74;
            }

            var8 = -0.45F;
            var10002 = var5;
         }

         var8 *= var10002;
      }

      label67: {
         var2.d = var8;
         float var9 = var7;
         if (!var4) {
            if (var7 > 0.0F) {
               var10 = 0.15F;
               break label67;
            }

            var9 = -0.45F;
         }

         var10 = var9 * var5;
      }

      var2.q = var10;
      var11 = var7;
      label61:
      if (!var4) {
         float var14 = 0.0F;
         if (var0 >= 0L) {
            if (!(var7 > 0.0F)) {
               var11 = 0.3F;
               break label61;
            }

            var11 = 0.8F * var5;
            var14 = 0.2F;
         }

         var11 += var14;
      }

      label54: {
         var2.H = var11;
         float var12 = var7;
         if (!var4) {
            float var15 = 0.0F;
            if (var0 >= 1L) {
               if (var7 > 0.0F) {
                  var13 = 0.3F;
                  break label54;
               }

               var12 = 0.8F;
               var15 = var5;
            }

            var12 *= var15;
         }

         var13 = var12 + 0.2F;
      }

      var2.M = var13;
      var2.y = -0.08F;
      var2.v += 0.08F;
   }

   private static void I(char var0, Skins3dHelper_M var1, int var2, Skins3dHelper_G var3, char var4) {
      boolean var7 = false;
      float var8 = var3.c;
      if (true) {
         if (var8 <= 0.0F) {
            return;
         }

         var1.H += 0.55F * var8;
         var1.M += 0.55F * var8;
         var1.d -= 0.25F * var8;
         var1.q -= 0.25F * var8;
         var1.y += 0.12F * var8;
         var1.v -= 0.1F * var8;
      }

      if (var1.e < 0.5F) {
         var1.e += 0.25F * var8;
      }

      if (var1.X > -0.5F) {
         var1.X -= 0.25F * var8;
      }
   }

   @Override
   public void finish(Skins3dISO88591 var1, Skins3dHelper_G var2) {
      float var3 = Skins3dHelper_A.breath(var2, 3.4F) * var2.idle();
      float var4 = (float)Math.sin((double)(2.0F * var2.N - 0.6F)) * var2.ground() * Skins3dHelper_A.mix(0.012F, 0.03F, var2.H);
      var1.N[1] = var1.N[1] * (1.0F + 0.012F * var3 + var4);
      var1.x[1] = var1.x[1] * (1.0F + 0.02F * var3 + var4);
   }

   static {
      long var2 = 110483487360788L;
      long var10002 = -8208532103273085162L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      i = (int)var0;
   }
}
