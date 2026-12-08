package dev.purxiy.features.wings;

import net.minecraft.class_10055;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_4050;
import net.minecraft.class_746;
import javax.annotation.Nullable;

public final class WingsHelper_C {
   private static final float g = 0.004166667F;
   private static final float b = (float) (Math.PI * 2);
   private final WingsHelper_C.Inner_u q = new WingsHelper_C.Inner_u(7.5F, 0.72F);
   private final WingsHelper_C.Inner_u j = new WingsHelper_C.Inner_u(10.0F, 0.55F);
   private final WingsHelper_C.Inner_u Y = new WingsHelper_C.Inner_u(7.0F, 0.8F);
   private final WingsHelper_C.Inner_u s = new WingsHelper_C.Inner_u(6.0F, 0.9F);
   private final WingsHelper_C.Inner_u y = new WingsHelper_C.Inner_u(6.0F, 0.9F);
   private final WingsHelper_C.Inner_u B = new WingsHelper_C.Inner_u(9.0F, 0.42F);
   private float Q;
   private float P;
   private float R = 2.4F;
   private float u;
   private float Z;
   private float f;
   private float i;
   private float C;
   private float r;
   private float n;
   private boolean D = true;
   private boolean T;
   private boolean v;
   private float M;
   private float h;
   private double S;
   private double V;
   private double E;
   private float O;
   private float w;
   private float t;
   private long K;
   @Nullable
   private WingsHelper_C.k J;
   private float L;
   @Nullable
   private WingsHelper_N o;
   private float U = -1.0F;
   final WingsHelper_N e = new WingsHelper_N();
   final WingsHelper_N l = new WingsHelper_N();

   public float time() {
      return this.U >= 0.0F ? this.U : this.C;
   }

   public void act(WingsHelper_C.k var1, float var2) {
      long var3 = 37743134870951L;
      long var5 = var3 ^ 21600220390376L;
      this.J = var1;
      this.L = var2;
      if (var1 == WingsHelper_C.k.T) {
         this.T(var5, 2.6F, 1.0F, var2);
      }
   }

   void hold(@Nullable WingsHelper_N var1) {
      this.o = var1;
   }

   void freeze(float var1) {
      this.U = var1;
   }

   public boolean update(class_10055 var1, @Nullable class_1297 var2, WingsModule var3, boolean var4) {
      long var5 = 42395590754395L;
      long var7 = var5 ^ 25804389199380L;
      long var9 = var5 ^ 131350595889098L;
      long var11 = var5 ^ 19096196719743L;
      long var13 = var5 ^ 74686145446829L;
      long var10001 = var5 ^ 107968310284966L;
      int var15 = (int)((var5 ^ 107968310284966L) >>> 32);
      int var16 = (int)((var5 ^ 107968310284966L) << 32 >>> 48);
      int var17 = (int)(var10001 << 48 >>> 48);
      long var21 = System.nanoTime();
      float var23 = this.K == 0L ? 1.0F : (float)(var21 - this.K) / 1.0E9F;
      if (this.K != 0L && var23 < 5.0E-4F) {
         return false;
      } else {
         boolean var24;
         boolean var25;
         boolean var10000;
         label259: {
            this.K = var21;
            var24 = !this.v || var23 > 0.5F;
            var23 = Math.min(var23, 0.1F);
            this.C += var23;
            var25 = var2 == null || var2.method_24828();
            if (var2 instanceof class_746 var27 && var27.method_31549().field_7479) {
               var10000 = true;
               break label259;
            }

            var10000 = false;
         }

         boolean var26 = var10000;
         class_243 var55 = var2 == null ? class_243.field_1353 : var2.method_18798();
         if (!(var2 instanceof class_746)) {
            if (!var24 && var23 > 0.0F) {
               this.O = (float)((var1.field_53325 - this.S) / (double)var23 / 20.0);
               this.w = (float)((var1.field_53326 - this.V) / (double)var23 / 20.0);
               this.t = (float)((var1.field_53327 - this.E) / (double)var23 / 20.0);
            }

            var55 = new class_243((double)this.O, (double)this.w, (double)this.t);
         }

         this.S = var1.field_53325;
         this.V = var1.field_53326;
         this.E = var1.field_53327;
         float var28 = (float)var55.field_1351;
         float var29 = (float)Math.hypot(var55.field_1352, var55.field_1350);
         boolean var30 = var1.field_53411;
         boolean var31 = var1.field_53458 || var1.field_53412;
         boolean var32 = var1.field_53413 || var1.method_62613(class_4050.field_18078) || var1.method_62613(class_4050.field_18080);
         boolean var33 = var1.field_53460;
         float var34 = (float)Math.toRadians((double)var1.field_53446);
         if (!var24 && var23 > 0.0F) {
            float var35 = M(var9, var34 - this.M);
            this.h = this.h + (var35 / var23 - this.h) * Math.min(1.0F, var23 * 12.0F);
         }

         this.M = var34;
         if (!var25 && !var30 && !var31 && !var26) {
            if (this.D && var28 > 0.1F && var3.flapOnJump()) {
               float var69 = var4 ? 9.5F : 2.5F;
               float var10002 = var4 ? 0.45F : 0.9F;
               float var18 = 0.78F;
               float var19 = var10002;
               float var20 = var69;
               this.T(var7, var20, var19, var18);
            }

            this.r += var23;
            this.n = var28 < -0.18F ? this.n + var23 : Math.max(0.0F, this.n - var23 * 2.0F);
         } else {
            if (!this.D && var25 && this.r > 0.25F) {
               this.j.D -= 2.2F;
               this.f = Math.max(this.f, 0.45F);
            }

            this.r = 0.0F;
            this.n = 0.0F;
         }

         this.D = var25;
         if (var33 && !this.T) {
            this.f = 1.0F;
            this.q.D += 2.4F;
         }

         this.T = var33;
         boolean var56 = var3.restsOpen();
         float var36 = var56 ? 1.0F : 0.0F;
         float var37 = 0.8F * var36;
         float var38 = a(0.04F, 0.22F, var36);
         float var39 = a(0.45F, 0.3F, var36);
         float var40 = a(0.24F, 0.1F, var36);
         float var41 = a(2.0F, 3.2F, var36);
         float var42 = this.C;
         var37 += (0.035F + 0.045F * var36) * (float)Math.sin((double)(var42 * 1.2F));
         var38 += 0.03F * (float)Math.sin((double)(var42 * 1.2F + 0.6F));
         float var43 = K(var29 / 0.22F, var11) * (float)(var25 ? 1 : 0);
         var39 += 0.14F * var43;
         var37 -= 0.25F * var43 * var36;
         var38 += 0.05F * var43 * (float)Math.sin((double)(var1.field_53450 * 0.6662F * 2.0F));
         if (var1.field_53410) {
            var37 = 0.0F;
            var39 = 0.58F;
            var38 = 0.0F;
            var41 = 0.8F;
         }

         if (var31 || var32) {
            var37 = 0.0F;
            var39 = 0.62F;
            var38 = -0.02F;
            var40 = var31 ? 0.25F : 0.04F;
            var41 = 0.8F;
         }

         float var44 = 0.0F;
         if (var26 && !var30) {
            var37 = 1.0F;
            var40 = 0.42F;
            var39 = 0.24F;
            var38 = 0.1F;
            var41 = 3.6F;
            var44 = 0.42F + K(var28 / 0.4F, var11) * 0.4F;
            this.R = 1.5F + K(var28 / 0.4F, var11) * 0.9F;
         }

         if (!var25 && !var26 && !var30 && !var31 && this.r > 0.0F) {
            float var45 = D(this.r / 0.14F, var13);
            var37 = a(var37, 1.0F, var45);
            var40 = a(var40, 0.22F, var45);
            var39 = a(var39, 0.22F, var45);
            var38 = a(var38, 0.16F, var45);
            var41 = a(var41, 3.4F, var45);
         }

         if (this.n > 0.3F) {
            float var62 = D((this.n - 0.3F) / 0.45F, var13);
            float var46 = K(-var28 / 1.2F, var11) * 0.3F;
            var37 = a(var37, 1.0F, var62);
            var40 = a(var40, 1.0F, var62);
            var39 = a(var39, 0.3F, var62);
            var38 = a(var38, 0.26F + var46 + 0.1F * (float)Math.sin((double)(var42 * 2.3F)), var62);
            var41 = a(var41, 4.0F, var62);
            this.i = Math.max(this.i, var62 * K(-var28 / 1.5F, var11));
         }

         float var63 = 0.0F;
         if (var30) {
            float var64 = var1.method_64259();
            var63 = K((var1.field_53448 - 10.0F) / 60.0F, var11);
            float var47 = K(-var1.field_53448 / 45.0F, var11);
            var37 = a(var37, 1.0F - 0.18F * var63, var64);
            var40 = a(var40, 0.02F, var64);
            var38 = a(var38, -0.3F - 0.42F * var63, var64);
            var39 = a(var39, 0.32F - 0.08F * var47, var64);
            var41 = a(var41, 2.6F, var64);
            var44 = Math.max(var44, var64 * (0.18F + 0.55F * var47));
            this.R = 1.4F + 0.6F * var47;
            this.i = Math.max(this.i, var64 * K((var29 - 0.6F) / 1.4F, var11));
         }

         if (this.J != null) {
            this.L -= var23;
            switch (this.J) {
               case t:
                  var37 = 1.0F;
                  var40 = 0.1F;
                  var39 = 0.26F;
                  var38 = 0.22F + 0.04F * (float)Math.sin((double)(var42 * 1.3F));
                  var41 = 3.4F;
                  break;
               case T:
                  var37 = 1.0F;
                  var40 = 0.18F;
                  var39 = 0.24F;
                  var38 = 0.14F;
                  var41 = 3.4F;
                  break;
               case l:
                  var37 = 1.0F;
                  var40 = 1.0F;
                  var39 = 0.3F;
                  var38 = 0.3F + 0.1F * (float)Math.sin((double)(var42 * 2.3F));
                  var41 = 4.0F;
                  break;
               case b:
                  var37 = 0.0F;
                  var39 = 0.45F;
                  var38 = 0.04F;
                  var40 = 0.24F;
                  var41 = 2.0F;
            }

            if (this.L <= 0.0F) {
               this.J = null;
            }
         }

         if (var4) {
            var37 = Math.max(var37, 0.55F + 0.12F * (float)Math.sin((double)(var42 * 1.3F)));
            var38 += 0.05F * (float)Math.sin((double)(var42 * 1.3F + 1.1F));
            var40 = Math.min(var40, 0.35F);
            if (!var25 && !var31 || var26) {
               var44 = Math.max(var44, 0.3F);
               this.R = 9.5F;
            }
         }

         float var65 = W(-this.h * 0.07F, var15, -0.5F, 0.5F, (short)var16, (char)var17) * (var30 ? 0.3F : 1.0F);
         if (var24) {
            this.q.snap(var37);
            this.j.snap(var38);
            this.Y.snap(var39);
            this.s.snap(var40);
            this.y.snap(var41);
            this.B.snap(0.0F);
            this.v = true;
         } else {
            for (float var66 = var23; var66 > 1.0E-5F; var66 -= 0.004166667F) {
               float var48 = Math.min(0.004166667F, var66);
               this.q.step(var37, var48);
               this.j.step(var38, var48);
               this.Y.step(var39, var48);
               this.s.step(var40, var48);
               this.y.step(var41, var48);
               this.B.step(var65, var48);
            }
         }

         if (this.u > 0.0F) {
            this.u -= var23;
         }

         float var67 = Math.max(this.u > 0.0F ? this.Z : 0.0F, var44);
         this.P = this.P + (var67 - this.P) * (1.0F - (float)Math.exp((double)(-var23 * (float)(var67 > this.P ? 14 : 4))));
         this.Q = (this.Q + var23 * this.R * (float) (Math.PI * 2)) % (float) (Math.PI * 2);
         float var68 = (float)Math.sin((double)this.Q + 0.42F * Math.sin((double)this.Q));
         float var49 = (float)Math.cos((double)this.Q);
         this.f = this.f * (float)Math.exp((double)(-var23 * 7.0F));
         this.i = this.i * (float)Math.exp((double)(-var23 * 3.0F));
         float var50 = var3.size();

         for (int var51 = 0; var51 < 2; var51++) {
            WingsHelper_N var52 = var51 == 0 ? this.e : this.l;
            float var53 = var51 == 0 ? this.B.L : -this.B.L;
            var52.X = K(this.q.L - 0.06F * this.P * Math.max(0.0F, var68), var11);
            var52.p = this.s.L;
            var52.V = this.y.L;
            if (var30) {
               var52.v = this.j.L;
               var52.b = this.Y.L + var53 + this.P * 0.5F * var68;
            } else {
               var52.v = this.j.L + this.P * 0.62F * var68;
               var52.b = this.Y.L + var53;
            }

            var52.i = this.P * 0.6F * var49 - 0.1F * var63;
            var52.K = this.P * 0.5F * Math.max(0.0F, -var49) + 0.4F * this.i;
            var52.y = this.f;
            var52.G = this.i;
            var52.Q = var50;
            if (this.o != null) {
               var52.set(this.o);
               var52.Q = var50;
            }
         }

         return true;
      }
   }

   private void T(long var1, float var3, float var4, float var5) {
      WingsHelper_C var10000;
      float var10001;
      label25: {
         this.R = var3;
         boolean var6 = false;
         if (var1 > 1L) {
            this.Z = var4;
            var10000 = this;
            var10001 = var5;
            if (var6) {
               break label25;
            }

            this.u = var5;
         }

         var10000 = this;
         if (var1 >= 1L) {
            if (!(this.P < 0.2F)) {
               return;
            }

            var10000 = this;
         }

         var10001 = (float) (-Math.PI / 2);
      }

      var10000.Q = var10001;
   }

   private static float M(long var0, float var2) {
      var2 %= (float) (Math.PI * 2);
      boolean var3 = false;
      float var10000 = var2;
      boolean var10001 = var3;
      if (var0 > 0L) {
         if (!var3) {
            if ((double)var2 > Math.PI) {
               return var2 - (float) (Math.PI * 2);
            }

            var10000 = var2;
         }

         var10001 = var3;
      }

      if (!var10001) {
         var10000 = (double)var10000 < -Math.PI ? var2 + (float) (Math.PI * 2) : var2;
      }

      return var10000;
   }

   private static float K(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private static float W(float var0, int var1, float var2, float var3, short var4, char var5) {
      boolean var8 = false;
      return var0 < var2 ? var2 : Math.min(var0, var3);
   }

   private static float D(float var0, long var1) {
      long var3 = var1 ^ 90929141573586L;
      var0 = K(var0, var3);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float a(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static enum k {
      t(),
      T(),
      l(),
      b;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "]>(\"\rl\u0004H\";7";
         int var5 = "]>(\"\rl\u0004H\";7".length();
         char var2 = 6;
         int var10 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var10, var10 + var2);
            int var10001 = -1;

            while (true) {
               char[] var22;
               label48: {
                  char[] var13 = var10000.toCharArray();
                  int var10003 = var13.length;
                  int var6 = 0;
                  var22 = var13;
                  int _vf_len_1 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_1 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 14;
                        case 1 -> 110;
                        case 2 -> 122;
                        case 3 -> 103;
                        case 4 -> 76;
                        case 5 -> 40;
                        default -> 125;
                     });
                     var6++;
                     if (_vf_len_1 == 0) {
                        var10004 = _vf_len_1;
                        var30 = var22;
                     } else {
                        if (_vf_len_1 <= var6) {
                           break;
                        }

                        var30 = var22;
                        var10004 = var6;
                     }
                  }
               }

               String var37 = new String(var22).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var37;
                     if ((var10 += var2) >= var5) {




                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "I\"3#\t\u0004H!6#";
                     var5 = "I\"3#\t\u0004H!6#".length();
                     var2 = 5;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   private static final class Inner_u {
      final float P;
      final float f;
      float L;
      float D;

      Inner_u(float var1, float var2) {
         this.P = var1;
         this.f = var2;
      }

      void step(float var1, float var2) {
         float var3 = this.P * this.P * (var1 - this.L) - 2.0F * this.f * this.P * this.D;
         this.D += var3 * var2;
         this.L = this.L + this.D * var2;
      }

      void snap(float var1) {
         this.L = var1;
         this.D = 0.0F;
      }
   }
}
