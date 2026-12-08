package dev.purxiy.features.skins3d;

public final class Skins3dHelper_F implements Skins3dListener_Y {
   private static final Skins3dHelper_A.p e = new Skins3dHelper_A.p(0.65F, 0.9F, 0.1F, 0.3F, 0.15F, 0.55F, 0.1F, 0.12F, 0.45F, 0.4F, 0.05F, 0.08F, 0.55F, 1.0F, 0.03F, 0.2F, 0.02F);
   private static final Skins3dHelper_A.p x = new Skins3dHelper_A.p(1.0F, 1.5F, 0.2F, 0.55F, 0.3F, 1.2F, 0.15F, 0.32F, 1.3F, 0.35F, 0.22F, 0.17F, 1.2F, 1.3F, 0.03F, 0.15F, 0.03F);
   private static final Skins3dHelper_A.p q = new Skins3dHelper_A.p(0.5F, 1.1F, 1.0F, 0.2F, 0.2F, 0.25F, 0.4F, 0.2F, 0.8F, 0.1F, 0.3F, 0.05F, 0.4F, 1.0F, 0.02F, 0.1F, 0.0F);
   private static final int N = 1;
   private static final int v;
   private final Skins3dHelper_M A = new Skins3dHelper_M();
   private final Skins3dHelper_M r = new Skins3dHelper_M();

   @Override
   public float cadence(float var1) {
      return Skins3dHelper_A.mix(1.1F, 1.0F, var1);
   }

   @Override
   public int habits() {
      return 2;
   }

   @Override
   public float habitSeconds(int var1) {
      return var1 == 1 ? 3.2F : 1.6F;
   }

   @Override
   public void move(Skins3dHelper_M var1, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      long var4 = 96194965299618L;
      long var10001 = var4 ^ 65715988599537L;
      int var6 = (int)((var4 ^ 65715988599537L) >>> 56);
      int var7 = (int)((var4 ^ 65715988599537L) << 8 >>> 32);
      int var8 = (int)(var10001 << 40 >>> 40);
      long var9 = var4 ^ 68195505689293L;
      W((byte)var6, var7, var1, var8, var3);
      if (var3.W > 0.0F) {
         this.A.set(var2);
         Skins3dHelper_A.stride(this.A, var3, Skins3dHelper_A.p.mix(e, q, var3.U), x);
         float var11 = (float)Math.cos((double)var3.N);
         float var12 = var3.H * (1.0F - var3.U);
         if (var3.h) {
            this.A.f = this.A.f - 0.38F * var12 * Math.max(0.0F, var11);
            this.A.e = this.A.e + 0.25F * var12 * Math.max(0.0F, -var11);
         }

         if (var3.r) {
            this.A.D = this.A.D + 0.38F * var12 * Math.max(0.0F, -var11);
            this.A.X = this.A.X - 0.25F * var12 * Math.max(0.0F, var11);
         }

         var1.lerp(this.A, var3.W);
      }

      if (var3.f > 0.0F) {
         this.r.set(var1);
         O(var9, this.r, var3);
         var1.lerp(this.r, var3.f);
      }

      float var13 = var3.c;
      if (var13 > 0.0F) {
         var1.H += 1.0F * var13;
         var1.M += 1.0F * var13;
         var1.d -= 0.45F * var13;
         var1.q -= 0.45F * var13;
         var1.y += 0.25F * var13;
         var1.v -= 0.2F * var13;
      }

      Skins3dHelper_A.busyArms(var1, var2, var3);
   }

   private static void W(byte var0, int var1, Skins3dHelper_M var2, int var3, Skins3dHelper_G var4) {
      float var8 = var4.U;
      boolean var7 = false;
      float var9 = Skins3dHelper_A.breath(var4, 2.8F);
      Skins3dHelper_G var10000 = var4;
      if (!var7) {
         if (var4.h) {
            var2.s = Skins3dHelper_A.mix(-0.06F, -0.75F, var8);
            var2.f = 0.0F;
            var2.e = Skins3dHelper_A.mix(0.1F + 0.02F * var9, 0.25F, var8);
            var2.g = Skins3dHelper_A.mix(0.2F, 0.6F, var8);
         }

         var10000 = var4;
      }

      boolean var10001 = var7;
      if (var3 >= 0) {
         if (!var7) {
            if (var10000.r) {
               var2.n = Skins3dHelper_A.mix(-0.06F, -0.75F, var8);
               var2.D = 0.0F;
               var2.X = -Skins3dHelper_A.mix(0.1F + 0.02F * var9, 0.25F, var8);
               var2.Y = Skins3dHelper_A.mix(0.2F, 0.6F, var8);
            }

            var2.H = var2.H + Skins3dHelper_A.mix(0.06F, 1.9F, var8);
            var2.M = var2.M + Skins3dHelper_A.mix(0.06F, 1.9F, var8);
            var2.d -= 0.95F * var8;
            var2.q -= 0.95F * var8;
            var2.b += 0.12F * var8;
            var2.o -= 0.12F * var8;
            var2.y += 0.35F * var8;
            var2.v -= 0.35F * var8;
            var2.h += 0.15F * var9;
            var10000 = var4;
         }

         var10001 = var7;
      }

      if (var3 > 0) {
         if (!var10001) {
            if (var10000.k == 1) {
               float var10 = var4.R;
               float var11 = (float)Math.sin((double)var10 * Math.PI * 2.0) * Skins3dHelper_A.hold(var10, 0.12F, 0.12F);
               var2.L += 0.6F * var11;
               if (!var7) {
                  return;
               }
            }

            var10000 = var4;
         }

         var10001 = var7;
      }

      if (var1 >= 0) {
         if (!var10001) {
            if (var10000.k != 2) {
               return;
            }

            var10000 = var4;
         }

         var10001 = var7;
      }

      if (!var10001) {
         if (!var10000.h) {
            return;
         }

         var10000 = var4;
      }

      float var12 = var10000.R;
      float var13 = Skins3dHelper_A.hold(var12, 0.22F, 0.35F);
      var2.s = Skins3dHelper_A.mix(var2.s, -2.95F, var13);
      var2.e = Skins3dHelper_A.mix(var2.e, 0.15F, var13);
      Skins3dHelper_M var14 = var2;
      float var15 = var2.g;
      if (var3 > 0) {
         float var10002 = 0.15F;
         float var10003 = var13;
         if (!var7) {
            var15 = Skins3dHelper_A.mix(var2.g, 0.15F, var13);
            if (var3 > 0) {
               var2.g = var15;
               if (var4.r) {
                  var2.X = Skins3dHelper_A.mix(var2.X, -0.35F, var13);
               }

               var2.h = var2.h + 1.2F * (float)Math.sin(Math.PI * (double)Skins3dHelper_A.clamp01((var12 - 0.15F) / 0.4F));
               var14 = var2;
               var15 = var2.v;
            }

            var10002 = 0.15F;
            var10003 = var13;
         }

         var15 -= var10002 * var10003;
      }

      var14.v = var15;
   }

   private static void O(long var0, Skins3dHelper_M var2, Skins3dHelper_G var3) {
      Skins3dHelper_M var19 = null;
      float var21 = 0.0F;
      Skins3dHelper_M var20 = null;
      float var22 = 0.0F;
      float var5 = var3.d;
      byte var4 = 0;
      float var6 = 1.0F - var5;
      float var23;
      int var10000 = (var23 = var3.j - 0.0F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
      if (var4 == 0) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      int var7;
      float var11;
      float var12;
      byte var10001;
      label123: {
         label122: {
            label127: {
               float var8;
               float var9;
               float var10;
               label128: {
                  var7 = var10000;
                  var8 = Skins3dHelper_A.mix(-3.0F, -1.5F, var6);
                  var9 = Skins3dHelper_A.mix(0.12F, 0.9F, var6);
                  var10 = Skins3dHelper_A.mix(0.12F, 0.4F, var6);
                  var11 = Skins3dHelper_A.mix(0.35F, -0.6F, var6);
                  var12 = Skins3dHelper_A.mix(0.35F, 0.9F, var6);
                  var10000 = var7;
                  var10001 = var4;
                  if (var0 > 1L) {
                     if (var4 == 0) {
                        if (var7 != 0) {
                           var10000 = ((var3.h) ? 1 : 0);
                           if (var4 != 0) {
                              break label122;
                           }

                           if (!var3.h) {
                              break label127;
                           }
                           break label128;
                        }

                        var10000 = ((var3.r) ? 1 : 0);
                     }

                     var10001 = var4;
                  }

                  if (var0 <= 0L) {
                     break label123;
                  }

                  if (var10001 != 0) {
                     break label122;
                  }

                  if (var10000 == 0) {
                     break label127;
                  }
               }

               label107: {
                  label106: {
                     var10000 = var7;
                     if (var0 >= 0L) {
                        if (var7 == 0) {
                           break label106;
                        }

                        var19 = var2;
                        var21 = var8;
                        if (var0 < 1L) {
                           break label107;
                        }

                        var2.s = var8;
                        var10000 = var4;
                        var2.f = 0.0F;
                        var2.e = var9;
                        var2.g = var10;
                     }

                     if (var10000 == 0) {
                        break label127;
                     }
                  }

                  var2.n = var8;
                  var2.D = 0.0F;
                  var2.X = -var9;
                  var19 = var2;
                  var21 = var10;
               }

               var19.Y = var21;
            }

            var10000 = var7;
         }

         var10001 = var4;
      }

      label130: {
         label88: {
            label131: {
               if (var0 >= 0L) {
                  if (var10001 == 0) {
                     if (var10000 != 0) {
                        if (!var3.r) {
                           break label130;
                        }
                        break label131;
                     }

                     var10000 = ((var3.h) ? 1 : 0);
                  }

                  var10001 = var4;
               }

               if (var10001 != 0) {
                  break label88;
               }

               if (var10000 == 0) {
                  break label130;
               }
            }

            var10000 = var7;
         }

         label73: {
            if (var10000 != 0) {
               var20 = var2;
               var22 = var11;
               if (var0 < 0L) {
                  break label73;
               }

               var2.n = var11;
               var2.D = 0.0F;
               var2.X = -var12;
               var2.Y = 0.3F;
               if (var4 == 0) {
                  break label130;
               }
            }

            var2.s = var11;
            var2.f = 0.0F;
            var2.e = var12;
            var20 = var2;
            var22 = 0.3F;
         }

         var20.g = var22;
      }

      float var13 = Skins3dHelper_A.mix(-1.1F, -0.2F, var6);
      float var14 = Skins3dHelper_A.mix(1.45F, 0.35F, var6);
      float var15 = Skins3dHelper_A.mix(0.25F, 0.05F, var6);
      float var16 = Skins3dHelper_A.mix(0.25F, 0.3F, var6);
      var2.d = var7 != 0 ? var13 : var15;
      var2.H = var7 != 0 ? var14 : var16;
      var2.q = var7 != 0 ? var15 : var13;
      var2.M = var7 != 0 ? var16 : var14;
      var2.y = 0.05F * var5;
      var2.v -= 0.1F * var5;
   }

   static {
      long var2 = 26751515131477L;
      long var10002 = 3129610175607897687L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      v = (int)var0;
   }
}
