package dev.purxiy.features.skins3d;

public final class Skins3dISO885915 implements Skins3dListener_Y {
   private static final Skins3dHelper_A.p M;
   private static final Skins3dHelper_A.p t;
   private static final Skins3dHelper_A.p k;
   public static final int D = 1;
   public static final int G;
   public static final int P;
   private final Skins3dHelper_M E = new Skins3dHelper_M();
   private final Skins3dHelper_M O = new Skins3dHelper_M();

   @Override
   public float cadence(float var1) {
      return Skins3dHelper_A.mix(1.1F, 1.3F, var1);
   }

   @Override
   public int habits() {
      return 3;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 1 ? 1.8F : (var1 == 2 ? 3.0F : 3.2F);
   }

   @Override
   public void move(Skins3dHelper_M var1, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      long var4 = 96194965299618L;
      long var6 = var4 ^ 53094785050862L;
      long var8 = var4 ^ 8254587855507L;
      K(var1, var3, var6);
      if (var3.W > 0.0F) {
         this.E.set(var2);
         Skins3dHelper_A.stride(this.E, var3, Skins3dHelper_A.p.mix(M, k, var3.U), t);
         float var10 = (float)Math.sin((double)var3.N);
         float var11 = (1.0F - var3.H) * (1.0F - var3.U);
         this.E.b -= 0.06F * var11;
         this.E.o += 0.06F * var11;
         this.E.t += 0.05F * var10 * var11;
         var1.lerp(this.E, var3.W);
      }

      if (var3.f > 0.0F) {
         this.O.set(var1);
         m(this.O, var8, var3);
         var1.lerp(this.O, var3.f);
      }

      float var12 = var3.c;
      if (var12 > 0.0F) {
         var1.H += 0.8F * var12;
         var1.M += 0.8F * var12;
         var1.d -= 0.35F * var12;
         var1.q -= 0.35F * var12;
         var1.b -= 0.1F * var12;
         var1.o += 0.1F * var12;
      }

      Skins3dHelper_A.busyArms(var1, var2, var3);
   }

   private static void K(Skins3dHelper_M var0, Skins3dHelper_G var1, long var2) {
      float var5 = Skins3dHelper_A.breath(var1, 3.2F);
      float var6 = var1.U;
      byte var4 = 0;
      Skins3dHelper_G var10000 = var1;
      byte var10001 = var4;
      if (var2 >= 0L) {
         if (var4 == 0) {
            if (var1.h) {
               var0.s = Skins3dHelper_A.mix(-0.38F, -0.85F, var6);
               var0.f = -0.32F;
               var0.e = -0.08F;
               var0.g = Skins3dHelper_A.mix(0.85F, 1.1F, var6);
            }

            var10000 = var1;
         }

         var10001 = var4;
      }

      if (var10001 == 0) {
         if (var10000.r) {
            var0.n = Skins3dHelper_A.mix(-0.38F, -0.85F, var6);
            var0.D = 0.32F;
            var0.X = 0.08F;
            var0.Y = Skins3dHelper_A.mix(0.85F, 1.1F, var6);
         }

         var0.V += 0.55F * (1.0F - var6);
         var0.M += 0.28F * (1.0F - var6);
         var0.o -= 0.04F * (1.0F - var6);
         var0.t += 0.06F * (1.0F - var6) + 0.02F * var5;
         var0.v += 0.02F * var5;
         var0.H += 1.3F * var6;
         var0.M += 1.3F * var6;
         var0.d -= 0.6F * var6;
         var0.q -= 0.6F * var6;
         var0.b -= 0.14F * var6;
         var0.o += 0.14F * var6;
         var0.y += 0.25F * var6;
         var0.v -= 0.25F * var6;
         var10000 = var1;
      }

      float var7 = var10000.R;
      int var14 = var1.k;
      var10001 = var4;
      if (var2 >= 0L) {
         if (var4 == 0) {
            if (var1.k == 1) {
               float var8 = Skins3dHelper_A.hold(var7, 0.2F, 0.25F);
               float var9 = (float)Math.sin((double)var7 * Math.PI * 2.0 * 2.0);
               var10000 = var1;
               if (var4 == 0) {
                  if (var1.h) {
                     var0.s = Skins3dHelper_A.mix(var0.s, -2.25F, var8);
                     var0.f = Skins3dHelper_A.mix(var0.f, -0.6F, var8);
                     var0.e = Skins3dHelper_A.mix(var0.e, -0.12F, var8);
                     var0.g = Skins3dHelper_A.mix(var0.g, 2.15F, var8);
                  }

                  var10000 = var1;
               }

               byte var16 = ((var10000.r) ? (byte)1 : (byte)0);
               if (var2 > 1L) {
                  if (var10000.r) {
                     var0.n = Skins3dHelper_A.mix(var0.n, -2.25F, var8);
                     var0.D = Skins3dHelper_A.mix(var0.D, 0.6F, var8);
                     var0.X = Skins3dHelper_A.mix(var0.X, 0.12F, var8);
                     var0.Y = Skins3dHelper_A.mix(var0.Y, 2.15F, var8);
                  }

                  var0.t += (0.22F + 0.06F * var9) * var8;
                  var16 = var4;
                  var0.v += 0.06F * var8;
               }

               if (var16 == 0) {
                  return;
               }
            }

            var14 = var1.k;
         }

         var10001 = var4;
      }

      if (var2 >= 1L) {
         if (var10001 == 0) {
            label62: {
               if (var14 == 2) {
                  var10000 = var1;
                  if (var4 != 0) {
                     break label62;
                  }

                  if (var1.h) {
                     float var10 = Skins3dHelper_A.hold(var7, 0.2F, 0.2F);
                     float var12 = (float)((double)var7 * Math.PI * 2.0 * 3.0);
                     var0.s = Skins3dHelper_A.mix(var0.s, -2.15F + 0.08F * (float)Math.sin((double)var12), var10);
                     var0.f = Skins3dHelper_A.mix(var0.f, 0.1F, var10);
                     var0.e = Skins3dHelper_A.mix(var0.e, 0.42F + 0.06F * (float)Math.cos((double)var12), var10);
                     var0.g = Skins3dHelper_A.mix(var0.g, 1.95F, var10);
                     var0.t -= 0.15F * var10;
                     if (var4 == 0) {
                        return;
                     }
                  }
               }

               var10000 = var1;
            }

            var14 = var10000.k;
         }

         var10001 = 3;
      }

      if (var14 == var10001) {
         float var11 = Skins3dHelper_A.hold(var7, 0.15F, 0.15F);
         float var13 = (float)Math.sin((double)var7 * Math.PI * 2.0 * 1.5);
         var0.V += 0.6F * var13 * var11;
         var0.t -= 0.12F * var13 * var11;
         var0.A += 0.04F * var13 * var11;
      }
   }

   private static void m(Skins3dHelper_M var0, long var1, Skins3dHelper_G var3) {
      float var5 = var3.d;
      boolean var4 = false;
      Skins3dHelper_G var10000 = var3;
      if (!var4) {
         if (var3.h) {
            var0.s = -1.8F;
            var0.f = 0.0F;
            var0.e = 0.35F;
            var0.g = 0.85F;
         }

         var10000 = var3;
      }

      if (var10000.r) {
         var0.n = -1.8F;
         var0.D = 0.0F;
         var0.X = -0.35F;
         var0.Y = 0.85F;
      }

      var0.d = 0.3F;
      var0.q = 0.2F;
      var0.H = 1.55F * var5 + 0.5F;
      var0.M = 1.35F * var5 + 0.5F;
      var0.b = -0.05F;
      var0.o = 0.05F;
      var0.v -= 0.1F;
   }

   static {
      long var1 = 75320504920670L;
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "¯\u0000\u0099Ôëðª]\u0097¡YBëðª\\";
      int var6 = "¯\u0000\u0099Ôëðª]\u0097¡YBëðª\\".length();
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

      P = (int)var0[0];
      G = (int)var0[1];
      M = new Skins3dHelper_A.p(0.55F, 0.75F, 0.06F, 0.3F, 0.08F, 0.35F, 0.05F, 0.17F, 0.3F, 0.2F, 0.0F, 0.06F, 0.45F, 1.0F, 0.035F, 0.7F, 0.02F);
      t = new Skins3dHelper_A.p(0.7F, 1.45F, 0.15F, 0.65F, 0.1F, 0.45F, 0.3F, 0.55F, 1.25F, 0.2F, 0.14F, 0.06F, 0.9F, 1.4F, 0.03F, 0.4F, 0.03F);
      k = new Skins3dHelper_A.p(0.4F, 0.9F, 0.9F, 0.25F, 0.1F, 0.15F, 0.5F, 0.05F, 1.0F, 0.1F, 0.25F, 0.03F, 0.3F, 1.0F, 0.02F, 0.3F, 0.0F);
   }
}
