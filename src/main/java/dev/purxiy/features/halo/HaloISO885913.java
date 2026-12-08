package dev.purxiy.features.halo;

import java.util.Locale;
import net.minecraft.class_10055;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class HaloISO885913 {
   float N;
   float g;
   float p;
   final float[] m = new float[24];
   float f;
   float a = 1.0F;
   float w;
   float K;
   float M;
   float r = 1.0F;
   float J;
   float j = 1.0F;
   float o;
   float y = 0.0625F;
   float s = 4.5F;
   boolean n;
   boolean l;
   boolean c;
   boolean Z;
   boolean x;
   boolean W;
   private final float[] I = new float[7];
   private final Matrix4f q = new Matrix4f();
   private final Vector3f A = new Vector3f();
   private static final String b;
   private static final long[] d;
   private static final Integer[] e;

   void measure(class_4587 var1, class_591 var2, class_10055 var3) {
      long var4 = 24270741629786L;
      long var10001 = var4 ^ 115238558107661L;
      int var6 = (int)((var4 ^ 115238558107661L) >>> 32);
      int var7 = (int)((var4 ^ 115238558107661L) << 32 >>> 40);
      int var8 = (int)(var10001 << 56 >>> 56);
      Matrix4f var9 = var1.method_23760().method_23761();
      var9.transformDirection(this.A.set(0.0F, -1.0F, 0.0F)).normalize();
      this.J = this.A.x;
      this.j = this.A.y;
      this.o = this.A.z;
      var1.method_22903();
      var2.method_63512().method_22703(var1);
      var2.field_3398.method_22703(var1);
      this.q.set(var1.method_23760().method_23761());
      var1.method_22909();
      HaloHelper_K.bounds(var2, var3, this.I);
      this.u(this.q, var6, var7, this.I, (byte)var8, 0.0625F);
      this.n = var3.field_53455;
      this.l = var3.field_53411;
      this.c = var3.field_53403 > 0.5F;
      this.Z = var3.field_53460;
      this.x = var3.field_53449 > 0.0F;
      this.W = false;
   }

   void picture(Matrix4f var1, float[] var2) {
      long var3 = 38385159665727L;
      long var10001 = var3 ^ 101381972335464L;
      int var5 = (int)((var3 ^ 101381972335464L) >>> 32);
      int var6 = (int)((var3 ^ 101381972335464L) << 32 >>> 40);
      int var7 = (int)(var10001 << 56 >>> 56);
      this.J = 0.0F;
      this.j = 1.0F;
      this.o = 0.0F;
      this.u(var1, var5, var6, var2, (byte)var7, 1.0F);
      this.n = this.l = this.c = this.Z = this.x = this.W = false;
   }

   private void u(Matrix4f var1, int var2, int var3, float[] var4, byte var5, float var6) {
      long var7 = (long)var2 << 32 | (long)var3 << 40 >>> 32 | (long)var5 << 56 >>> 56;
      var1.transformPosition(this.A.set(0.0F, -4.0F * var6, 0.0F));
      this.N = this.A.x;
      this.g = this.A.y;
      boolean var9 = false;
      this.p = this.A.z;
      int var10 = 0;

      float var13;
      Matrix4f var10000;
      Vector3f var10001;
      label64: {
         while (true) {
            if (var10 < a(11748, 8717806082776160809L ^ var7)) {
               Object var14 = null;
               if (var9) {
                  break;
               }

               int var10003;
               label58: {
                  var10003 = var10;
                  if (var2 >= 0) {
                     if (var9) {
                        break label58;
                     }

                     var10003 = var10 & 1;
                  }

                  var10003 = var10003 == 0 ? 0 : 3;
               }

               int var10004;
               label52: {
                  var13 = var4[var10003] * var6;
                  var10004 = var10;
                  if (var3 > 0) {
                     if (var9) {
                        break label52;
                     }

                     var10004 = var10 & 2;
                  }

                  var10004 = var10004 == 0 ? 1 : 4;
               }

               int var10005;
               label46: {
                  var14 = var4[var10004] * var6;
                  var10005 = var10;
                  if (var3 >= 0) {
                     if (var9) {
                        break label46;
                     }

                     var10005 = var10 & 4;
                  }

                  var10005 = var10005 == 0 ? 2 : 5;
               }

               var1.transformPosition(this.A.set(var13, ((Number)var14).floatValue(), var4[var10005] * var6));
               this.m[var10 * 3] = this.A.x;
               this.m[var10 * 3 + 1] = this.A.y;
               this.m[var10 * 3 + 2] = this.A.z;
               var10++;
               if (!var9) {
                  continue;
               }
            }

            var10000 = var1;
            var10001 = this.A;
            var13 = 0.0F;
            if (var5 < 0) {
               break label64;
            }

            var1.transformDirection(this.A.set(0.0F, -1.0F, 0.0F)).normalize();
            this.f = this.A.x;
            this.a = this.A.y;
            this.w = this.A.z;
            var1.transformDirection(this.A.set(0.0F, 0.0F, -1.0F)).normalize();
            this.K = this.A.x;
            this.M = this.A.y;
            this.r = this.A.z;
            break;
         }

         var10000 = var1;
         var10001 = this.A;
         var13 = var6;
      }

      float var12 = var10000.transformDirection(var10001.set(var13, 0.0F, 0.0F)).length();
      float var11 = var1.transformDirection(this.A.set(0.0F, 0.0F, var6)).length();
      this.y = (var12 + var11) * 0.5F;
      this.s = var4[a(6098, 5715947982685626398L ^ var7)];
   }

   String describe() {
      float[] var3 = this.I;
      return String.format(Locale.ROOT, b, Integer.toBinaryString(HaloHelper_K.v), var3[0], var3[3], var3[1], var3[4], var3[2], var3[5], var3[6]);
   }

   float reach(float var1, float var2, float var3) {
      float var4 = 0.0F;

      for (int var5 = 0; var5 < 8; var5++) {
         float var6 = (this.m[var5 * 3] - this.N) * var1 + (this.m[var5 * 3 + 1] - this.g) * var2 + (this.m[var5 * 3 + 2] - this.p) * var3;
         var4 = Math.max(var4, var6);
      }

      return var4;
   }
   static {
      _vf_static: {
      char[] var10001 = "\\:gK=6\u000e\u000fpa\u0015~1\u0012Wuj\u0019{}LI{<\u001cpb\u001b\u000f,2\u001cpb\u001b\u0001{7\u0017o5]Uu7\u0017o5S\u0001p<\b8\u007f]G4~_~$\u0014K!z\u0019{}LI"
         .toCharArray();
      int var10003 = var10001.length;
      int var8 = 0;
      char[] var29 = var10001;
      int var18 = var10003;
      char[] var35;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var35 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 47;
               break;
            case 1:
               var10006 = 85;
               break;
            case 2:
               var10006 = 18;
               break;
            case 3:
               var10006 = 57;
               break;
            case 4:
               var10006 = 94;
               break;
            case 5:
               var10006 = 83;
               break;
            default:
               var10006 = 125;
         }
      } else {
         var29 = var10001;
         var18 = var10003;
         if (var10003 <= var8) {
            String var44 = new String(var10001).intern();
            byte var25 = -1;
            b = var44;
            long var9 = 122437251204283L;
            long[] var14 = new long[2];
            int var11 = 0;
            String var12 = "B\b\u000fß+÷\u0007ô÷'bSMý½Í";
            int var13 = "B\b\u000fß+÷\u0007ô÷'bSMý½Í".length();
            int var10 = 0;

            do {
               int var26 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var26, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               int var27 = var11++;
               long var47 = (
                     ((long)var15[0] & 255L) << 56
                        | ((long)var15[1] & 255L) << 48
                        | ((long)var15[2] & 255L) << 40
                        | ((long)var15[3] & 255L) << 32
                        | ((long)var15[4] & 255L) << 24
                        | ((long)var15[5] & 255L) << 16
                        | ((long)var15[6] & 255L) << 8
                        | (long)var15[7] & 255L
                  )
                  ^ var9;
               byte var45 = -1;
               var14[var27] = var47;
            } while (var10 < var13);

            d = var14;
            e = new Integer[2];
            break _vf_static;
         }

         var35 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 47;
               break;
            case 1:
               var10006 = 85;
               break;
            case 2:
               var10006 = 18;
               break;
            case 3:
               var10006 = 57;
               break;
            case 4:
               var10006 = 94;
               break;
            case 5:
               var10006 = 83;
               break;
            default:
               var10006 = 125;
         }
      }

      while (true) {
         var35[var10004] = (char)(var10005 ^ var10006);
         var8++;
         if (var18 == 0) {
            var10004 = var18;
            var35 = var29;
            var10005 = var29[var18];
            switch (var8 % 7) {
               case 0:
                  var10006 = 47;
                  break;
               case 1:
                  var10006 = 85;
                  break;
               case 2:
                  var10006 = 18;
                  break;
               case 3:
                  var10006 = 57;
                  break;
               case 4:
                  var10006 = 94;
                  break;
               case 5:
                  var10006 = 83;
                  break;
               default:
                  var10006 = 125;
            }
         } else {
            if (var18 <= var8) {
               String var42 = new String(var29).intern();
               byte var22 = -1;
               b = var42;
               long var0 = 122437251204283L;
               long[] var6 = new long[2];
               int var3 = 0;
               String var4 = "B\b\u000fß+÷\u0007ô÷'bSMý½Í";
               int var5 = "B\b\u000fß+÷\u0007ô÷'bSMý½Í".length();
               int var2 = 0;

               do {
                  int var23 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var23, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  int var24 = var3++;
                  long var46 = (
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
                  byte var43 = -1;
                  var6[var24] = var46;
               } while (var2 < var5);

               d = var6;
               e = new Integer[2];
               break _vf_static;
            }

            var35 = var29;
            var10004 = var8;
            var10005 = var29[var8];
            switch (var8 % 7) {
               case 0:
                  var10006 = 47;
                  break;
               case 1:
                  var10006 = 85;
                  break;
               case 2:
                  var10006 = 18;
                  break;
               case 3:
                  var10006 = 57;
                  break;
               case 4:
                  var10006 = 94;
                  break;
               case 5:
                  var10006 = 83;
                  break;
               default:
                  var10006 = 125;
            }
         }
      }
   
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5275;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }
}
