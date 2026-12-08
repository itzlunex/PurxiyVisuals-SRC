package dev.purxiy.features.hand;

import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.purxiy.loader.fabric.mixin.ModelPartAccessor;
import dev.purxiy.loader.fabric.mixin.RenderTypeAccessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1058;
import net.minecraft.class_1268;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5611;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_12247.class_12337;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import javax.annotation.Nullable;

final class HandISO885912 {
   static int X;
   private float[] S = new float[8192];
   private int[] b = new int[1024];
   private boolean[] J = new boolean[1024];
   private int t;
   private final List<HandISO885912.Inner_e> L = new ArrayList<>();
   @Nullable
   private class_1268 n;
   private boolean x = true;
   @Nullable
   private class_12337 M;
   @Nullable
   private class_1268 C;
   private boolean O;
   private int W;
   private final Vector3f A = new Vector3f();
   private final Vector3f d = new Vector3f();
   private final HandISO885912.v D = new HandISO885912.v();
   private float[] P = new float[2048];
   private static String a;
   private static long[] c;
   private static Integer[] e;

   void reset() {
      this.t = 0;
      this.L.clear();
      this.M = null;
      this.C = null;
      this.n = null;
      this.x = true;
   }

   void hand(@Nullable class_1268 var1) {
      long var2 = 54943582749441L;
      long var4 = var2 ^ 21360327084138L;
      this.U(var4);
      this.n = var1;
      this.x = true;
   }

   void sweeps(boolean var1) {
      long var2 = 13857994376138L;
      long var4 = var2 ^ 50643215304865L;
      if (var1 != this.x) {
         this.U(var4);
         this.x = var1;
      }
   }

   List<HandISO885912.Inner_e> runs() {
      long var1 = 64790215145758L;
      long var3 = var1 ^ 26907966763637L;
      this.U(var3);
      return this.L;
   }

   float[] data() {
      return this.S;
   }

   int[] colors() {
      return this.b;
   }

   int vertices() {
      return this.t;
   }

   boolean has(class_1268 var1) {
      for (HandISO885912.Inner_e var3 : this.runs()) {
         if (var3.j == var1 && var3.v) {
            return true;
         }
      }

      return false;
   }

   void quads(class_4665 var1, List<class_777> var2, int[] var3, class_1921 var4) {
      long var5 = 20047085073957L;
      long var7 = var5 ^ 101578875050682L;
      long var9 = var5 ^ 68984182314032L;
      long var11 = var5 ^ 96225744790306L;
      if (this.n != null && !var2.isEmpty() && this.F(var4, var7)) {
         Matrix4f var13 = var1.method_23761();

         for (class_777 var15 : var2) {
            int var16 = var15.comp_3722();
            int var17 = dev.purxiy.features.hand.HandISO88591.multiply(dev.purxiy.features.hand.HandISO88591.of(var15.comp_3724()), var16 >= 0 && var16 < var3.length ? var3[var16] : -1);
            var1.method_56821(var15.comp_3723().method_68072(), this.d);
            boolean var18 = var15.comp_3723().method_10166() != class_2351.field_11051;

            for (int var19 = 0; var19 < 4; var19++) {
               Vector3fc var20 = var15.method_76648(var19);
               var13.transformPosition(var20.x(), var20.y(), var20.z(), this.A);
               long var21 = var15.method_76649(var19);
               this.v(this.A, class_5611.method_76641(var21), class_5611.method_76642(var21), var9, var17, this.d, var18);
            }
         }
      }
   }

   void part(class_630 var1, class_4587 var2, class_1921 var3, @Nullable class_1058 var4, int var5) {
      long var6 = 100641982567702L;
      long var8 = var6 ^ 137787743711626L;
      long var10 = var6 ^ 23990449944969L;
      long var12 = var6 ^ 33223042826257L;
      if (this.n != null && this.F(var3, var10)) {
         this.s(var1, var2, var4, var8, dev.purxiy.features.hand.HandISO88591.multiply(var4 != null ? dev.purxiy.features.hand.HandISO88591.of(var4) : 0, var5));
      }
   }

   void shape(class_4665 var1, class_1921 var2, class_11660 var3) {
      long var4 = 64731092497923L;
      long var6 = var4 ^ 128120458304156L;
      if (this.n != null && var2.method_23033() == class_5596.field_27382 && this.F(var2, var6)) {
         var3.render(var1, this.D);
         this.D.flush();
      }
   }

   private void s(class_630 var1, class_4587 var2, @Nullable class_1058 var3, long var4, int var6) {
      boolean var29 = false;
      long var7 = var4 ^ 0L;
      long var9 = var4 ^ 11405534594697L;
      boolean var11 = false;
      if (var1.field_3665) {
         ModelPartAccessor var12 = (ModelPartAccessor)(Object)var1;
         if (var4 > 0L) {
            var2.method_22903();
            var1.method_22703(var2);
         }

         if (!var1.field_38456) {
            class_4665 var13 = var2.method_23760();
            Matrix4f var14 = var13.method_23761();
            Iterator var15 = var12.purxiy$cubes().iterator();

            while (var15.hasNext()) {
               Object var10000 = var15;
               if (var4 >= 1L) {
                  var10000 = var15.next();
               }

               class_628 var16 = (class_628)(Object)var10000;
               class_593[] var17 = var16.field_3649;
               int var18 = var17.length;

               label92:
               while (true) {
                  int var19 = 0;

                  while (true) {
                     if (var19 >= var18) {
                        break label92;
                     }

                     class_593 var20 = var17[var19];
                     var13.method_56821(var20.comp_3185(), this.d);
                     class_618[] var21 = var20.comp_3184();
                     if (var4 < 1L) {
                        break;
                     }

                     int var22 = var21.length;
                     int var23 = 0;

                     label87: {
                        while (true) {
                           if (var23 < var22) {
                              class_618 var24 = var21[var23];
                              var29 = false;
                              var14.transformPosition(var24.method_74250(), var24.method_74251(), var24.method_74252(), this.A);
                              float var25 = var24.comp_3187();
                              if (var4 < 0L) {
                                 break label87;
                              }

                              float var26 = var24.comp_3188();
                              if (false) {
                                 break;
                              }

                              boolean var30 = false;
                              if (var4 > 0L) {
                                 if (true) {
                                    label77: {
                                       var10000 = var3;
                                       if (var4 >= 1L) {
                                          if (var3 == null) {
                                             break label77;
                                          }

                                          var25 = var3.method_4580(var25);
                                          var10000 = var3;
                                       }

                                       var26 = ((class_1058)var10000).method_4570(var26);
                                    }

                                    this.v(this.A, var25, var26, var9, var6, this.d, true);
                                    var23++;
                                 }

                                 var30 = false;
                              }

                              if (!var30) {
                                 continue;
                              }
                           }

                           if (var4 >= 0L) {
                              var19++;
                           }
                           break;
                        }

                        var29 = false;
                     }

                     if (var29) {
                        break label92;
                     }
                  }
               }

               if (var4 > 1L) {
               }
            }
         }

         Iterator var27 = var12.purxiy$children().values().iterator();

         while (true) {
            Object var32;
            if (var27.hasNext()) {
               var32 = var27.next();
            } else {
               var32 = var2;
               if (var4 > 0L) {
                  var2.method_22909();
                  return;
               }
            }

            class_630 var28 = (class_630)var32;
            if (var4 >= 1L) {
               this.s(var28, var2, var3, var7, var6);
            }
         }
      }
   }

   private boolean F(class_1921 var1, long var2) {
      HandISO885912 var8;
      int var10001;
      label44: {
         label47: {
            long var4 = var2 ^ 119627282589684L;
            class_12337 var7 = (class_12337)((RenderTypeAccessor)(Object)var1).purxiy$setup().method_75926().get(a);
            byte var6 = 0;
            class_12337 var10000 = var7;
            if (var6 == 0) {
               if (var7 == null) {
                  return false;
               }

               var8 = this;
               if (var6 != 0) {
                  break label47;
               }

               var10000 = this.M;
            }

            if (var10000 != null) {
               var8 = this;
               if (var6 != 0) {
                  break label47;
               }

               if (this.C == this.n) {
                  var8 = this;
                  if (var6 != 0) {
                     break label47;
                  }

                  if (this.O == this.x) {
                     var8 = this;
                     var10001 = var6;
                     if (var2 <= 0L) {
                        break label44;
                     }

                     if (var6 != 0) {
                        break label47;
                     }

                     if (this.M.comp_5226() == var7.comp_5226()) {
                        return true;
                     }
                  }
               }
            }

            this.U(var4);
            this.M = var7;
            this.C = this.n;
            this.O = this.x;
            var8 = this;
         }

         var10001 = this.t;
      }

      var8.W = var10001;
      return true;
   }

   private void U(long var1) {
      boolean var3 = false;
      if (this.M != null && this.C != null && var1 >= 1L && this.t > this.W) {
         this.L.add(new HandISO885912.Inner_e(this.C, this.M, this.W, this.t - this.W, this.O));
      }

      this.M = null;
      this.C = null;
   }

   private void v(Vector3f var1, float var2, float var3, long var4, int var6, Vector3f var7, boolean var8) {
      boolean var9 = false;
      if (this.t == this.b.length) {
         this.b = Arrays.copyOf(this.b, this.b.length * 2);
         this.S = Arrays.copyOf(this.S, this.S.length * 2);
         this.J = Arrays.copyOf(this.J, this.J.length * 2);
      }

      this.J[this.t] = var8;
      short var10001 = 26904;
      long var10002 = 1329058395154958553L ^ var4;
      int var10 = this.t * 8;
      this.S[var10] = var1.x;
      this.S[var10 + 1] = var1.y;
      this.S[var10 + 2] = var1.z;
      this.S[var10 + 3] = var2;
      this.S[var10 + 4] = var3;
      this.S[var10 + 5] = var7.x;
      short var11 = 19469;
      long var10003 = 2720784323274960333L ^ var4;
      this.S[var10 + 6] = var7.y;
      short var12 = 6950;
      var10003 = 6764519947374639843L ^ var4;
      this.S[var10 + 7] = var7.z;
      this.b[this.t] = var6;
      this.t++;
   }

   int hull(class_1268 var1, Matrix4f var2, float var3, float var4, float[] var5) {
      long var6 = 64687827797403L;
      long var8 = var6 ^ 54402798777133L;
      int var10 = 0;
      float[] var11 = this.M(this.t * 2, var8);
      Vector4f var12 = new Vector4f();

      for (HandISO885912.Inner_e var14 : this.runs()) {
         if (var14.j == var1) {
            for (int var15 = var14.K; var15 < var14.K + var14.E; var15++) {
               if (this.J[var15]) {
                  int var16 = var15 * 8;
                  var2.transform(var12.set(this.S[var16], this.S[var16 + 1], this.S[var16 + 2], 1.0F));
                  if (!(var12.w <= 1.0E-4F)) {
                     var11[var10 * 2] = (var12.x / var12.w * 0.5F + 0.5F) * var3;
                     var11[var10 * 2 + 1] = (0.5F - var12.y / var12.w * 0.5F) * var4;
                     var10++;
                  }
               }
            }
         }
      }

      return var10 < 3 ? 0 : convexHull(var11, var10, var5);
   }

   private float[] M(int var1, long var2) {
      boolean var4 = false;
      if (this.P.length < var1) {
         this.P = new float[Math.max(var1, this.P.length * 2)];
      }

      return this.P;
   }

   static int convexHull(float[] var0, int var1, float[] var2) {
      long var3 = 60815558909657L;
      long var5 = var3 ^ 134583625286366L;
      Integer[] var7 = new Integer[var1];

      for (int var8 = 0; var8 < var1; var8++) {
         var7[var8] = var8;
      }

      Arrays.sort(var7, (var3x, var4) -> {
         boolean var5x = false;
         float[] var10000 = var0;
         int var10001 = var3x;
         if (var5 > 0L) {
            if (var0[var10001 * 2] == var0[var4 * 2]) {
               return Float.compare(var0[var3x * 2 + 1], var0[var4 * 2 + 1]);
            }

            var10000 = var0;
            var10001 = var3x * 2;
         }

         return Float.compare(var10000[var10001], var0[var4 * 2]);
      });
      int[] var13 = new int[var1 * 2];
      int var9 = 0;

      for (int var10 = 0; var10 < var1; var10++) {
         int var11 = var7[var10];

         while (var9 >= 2 && Z(var0, var13[var9 - 2], var13[var9 - 1], var11) <= 0.0F) {
            var9--;
         }

         var13[var9++] = var11;
      }

      int var14 = var1 - 2;

      for (int var16 = var9 + 1; var14 >= 0; var14--) {
         int var12 = var7[var14];

         while (var9 >= var16 && Z(var0, var13[var9 - 2], var13[var9 - 1], var12) <= 0.0F) {
            var9--;
         }

         var13[var9++] = var12;
      }

      var14 = Math.min(var9 - 1, var2.length / 2);

      for (int var17 = 0; var17 < var14; var17++) {
         var2[var17 * 2] = var0[var13[var17] * 2];
         var2[var17 * 2 + 1] = var0[var13[var17] * 2 + 1];
      }

      return var14;
   }

   private static float Z(float[] var0, int var1, int var2, int var3) {
      return (var0[var2 * 2] - var0[var1 * 2]) * (var0[var3 * 2 + 1] - var0[var1 * 2 + 1])
         - (var0[var2 * 2 + 1] - var0[var1 * 2 + 1]) * (var0[var3 * 2] - var0[var1 * 2]);
   }

   boolean bounds(class_1268 var1, float[] var2) {
      boolean var3 = false;
      var2[0] = var2[1] = var2[2] = Float.POSITIVE_INFINITY;
      var2[3] = var2[4] = var2[5] = Float.NEGATIVE_INFINITY;

      for (HandISO885912.Inner_e var5 : this.runs()) {
         if (var5.j == var1 && var5.v) {
            for (int var6 = var5.K; var6 < var5.K + var5.E; var6++) {
               int var7 = var6 * 8;

               for (int var8 = 0; var8 < 3; var8++) {
                  var2[var8] = Math.min(var2[var8], this.S[var7 + var8]);
                  var2[var8 + 3] = Math.max(var2[var8 + 3], this.S[var7 + var8]);
               }

               var3 = true;
            }
         }
      }

      return var3;
   }
   static {
      _vf_static: {
      char[] var10001 = "mgk58,'\u000e".toCharArray();
      int var10003 = var10001.length;
      int var8 = 0;
      char[] var38 = var10001;
      int var23 = var10003;
      char[] var48;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var48 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 62;
               break;
            case 1:
               var10006 = 6;
               break;
            case 2:
               var10006 = 6;
               break;
            case 3:
               var10006 = 69;
               break;
            case 4:
               var10006 = 84;
               break;
            case 5:
               var10006 = 73;
               break;
            default:
               var10006 = 85;
         }
      } else {
         var38 = var10001;
         var23 = var10003;
         if (var10003 <= var8) {
            String var58 = new String(var10001).intern();
            byte var32 = -1;
            a = var58;
            long var9 = 71891511574332L;
            long[] var14 = new long[8];
            int var11 = 0;
            String var12 = "ñ\u0018\u009dC_yø\u008a¬¥~¾3RF$$p4\u007f&8Õø\u009cãxØ\u0085\u008fðân\u0084\u0013]<:øîÓ\u0017é\u0089ø \u00adÛ";
            int var13 = "ñ\u0018\u009dC_yø\u008a¬¥~¾3RF$$p4\u007f&8Õø\u009cãxØ\u0085\u008fðân\u0084\u0013]<:øîÓ\u0017é\u0089ø \u00adÛ".length();
            int var10 = 0;

            label71:
            while (true) {
               int var33 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var33, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var19 = var14;
               int var34 = var11++;
               long var44 = ((long)var16[0] & 255L) << 56
                  | ((long)var16[1] & 255L) << 48
                  | ((long)var16[2] & 255L) << 40
                  | ((long)var16[3] & 255L) << 32
                  | ((long)var16[4] & 255L) << 24
                  | ((long)var16[5] & 255L) << 16
                  | ((long)var16[6] & 255L) << 8
                  | (long)var16[7] & 255L;
               byte var59 = -1;

               while (true) {
                  long var64 = var44 ^ var9;
                  switch (var59) {
                     case 0:
                        var19[var34] = var64;
                        if (var10 >= var13) {
                           c = var14;
                           e = new Integer[8];
                           short var20 = 31431;
                           X = 8;
                           break label71;
                        }
                        break;
                     default:
                        var19[var34] = var64;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "D¾L\u0094å\u0081§Íè\u0011\u000b Åc\u00841";
                        var13 = "D¾L\u0094å\u0081§Íè\u0011\u000b Åc\u00841".length();
                        var10 = 0;
                  }

                  int var35 = var10;
                  var10 += 8;
                  var16 = var12.substring(var35, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var19 = var14;
                  var34 = var11++;
                  var44 = ((long)var16[0] & 255L) << 56
                     | ((long)var16[1] & 255L) << 48
                     | ((long)var16[2] & 255L) << 40
                     | ((long)var16[3] & 255L) << 32
                     | ((long)var16[4] & 255L) << 24
                     | ((long)var16[5] & 255L) << 16
                     | ((long)var16[6] & 255L) << 8
                     | (long)var16[7] & 255L;
                  var59 = 0;
               }
            }
         }

         var48 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 62;
               break;
            case 1:
               var10006 = 6;
               break;
            case 2:
               var10006 = 6;
               break;
            case 3:
               var10006 = 69;
               break;
            case 4:
               var10006 = 84;
               break;
            case 5:
               var10006 = 73;
               break;
            default:
               var10006 = 85;
         }
      }

      while (true) {
         var48[var10004] = (char)(var10005 ^ var10006);
         var8++;
         if (var23 == 0) {
            var10004 = var23;
            var48 = var38;
            var10005 = var38[var23];
            switch (var8 % 7) {
               case 0:
                  var10006 = 62;
                  break;
               case 1:
                  var10006 = 6;
                  break;
               case 2:
                  var10006 = 6;
                  break;
               case 3:
                  var10006 = 69;
                  break;
               case 4:
                  var10006 = 84;
                  break;
               case 5:
                  var10006 = 73;
                  break;
               default:
                  var10006 = 85;
            }
         } else {
            if (var23 <= var8) {
               String var55 = new String(var38).intern();
               byte var27 = -1;
               a = var55;
               long var0 = 71891511574332L;
               long[] var6 = new long[8];
               int var3 = 0;
               String var4 = "ñ\u0018\u009dC_yø\u008a¬¥~¾3RF$$p4\u007f&8Õø\u009cãxØ\u0085\u008fðân\u0084\u0013]<:øîÓ\u0017é\u0089ø \u00adÛ";
               int var5 = "ñ\u0018\u009dC_yø\u008a¬¥~¾3RF$$p4\u007f&8Õø\u009cãxØ\u0085\u008fðân\u0084\u0013]<:øîÓ\u0017é\u0089ø \u00adÛ".length();
               int var2 = 0;

               label37:
               while (true) {
                  int var28 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  int var29 = var3++;
                  long var42 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  byte var56 = -1;

                  while (true) {
                     long var62 = var42 ^ var0;
                     switch (var56) {
                        case 0:
                           var10000[var29] = var62;
                           if (var2 >= var5) {
                              c = var6;
                              e = new Integer[8];
                              short var18 = 31431;
                              X = 8;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var29] = var62;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "D¾L\u0094å\u0081§Íè\u0011\u000b Åc\u00841";
                           var5 = "D¾L\u0094å\u0081§Íè\u0011\u000b Åc\u00841".length();
                           var2 = 0;
                     }

                     int var30 = var2;
                     var2 += 8;
                     var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var29 = var3++;
                     var42 = ((long)var7[0] & 255L) << 56
                        | ((long)var7[1] & 255L) << 48
                        | ((long)var7[2] & 255L) << 40
                        | ((long)var7[3] & 255L) << 32
                        | ((long)var7[4] & 255L) << 24
                        | ((long)var7[5] & 255L) << 16
                        | ((long)var7[6] & 255L) << 8
                        | (long)var7[7] & 255L;
                     var56 = 0;
                  }
               }
            }

            var48 = var38;
            var10004 = var8;
            var10005 = var38[var8];
            switch (var8 % 7) {
               case 0:
                  var10006 = 62;
                  break;
               case 1:
                  var10006 = 6;
                  break;
               case 2:
                  var10006 = 6;
                  break;
               case 3:
                  var10006 = 69;
                  break;
               case 4:
                  var10006 = 84;
                  break;
               case 5:
                  var10006 = 73;
                  break;
               default:
                  var10006 = 85;
            }
         }
      }
      }
   }

   static record Inner_e(class_1268 j, class_12337 w, int K, int E, boolean v) {
      public class_1268 hand() {
         return this.j;
      }

      public class_12337 texture() {
         return this.w;
      }

      public int first() {
         return this.K;
      }

      public int count() {
         return this.E;
      }

      public boolean sweeps() {
         return this.v;
      }
   }

   private final class v implements class_4588 {
      private boolean F;
      private float z;
      private float M;
      private float r;
      private float s;
      private float t;
      private float c;
      private float x = 1.0F;
      private float q;
      private int k = -1;
      private final Vector3f S = new Vector3f();
      private final Vector3f h = new Vector3f();

      public class_4588 method_22912(float var1, float var2, float var3) {
         this.flush();
         this.F = true;
         this.z = var1;
         this.M = var2;
         this.r = var3;
         this.s = this.t = this.c = this.q = 0.0F;
         this.x = 1.0F;
         this.k = -1;
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         this.k = var4 << 24 | var1 << 16 | var2 << 8 | var3;
         return this;
      }

      public class_4588 method_39415(int var1) {
         this.k = var1;
         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         this.s = var1;
         this.t = var2;
         return this;
      }

      public class_4588 method_60796(int var1, int var2) {
         return this;
      }

      public class_4588 method_22921(int var1, int var2) {
         return this;
      }

      public class_4588 method_22914(float var1, float var2, float var3) {
         this.c = var1;
         this.x = var2;
         this.q = var3;
         return this;
      }

      public class_4588 method_75298(float var1) {
         return this;
      }

      void flush() {
         long var1 = 53977500086570L;
         long var3 = var1 ^ 32511551542079L;
         if (this.F) {
            this.F = false;
            HandISO885912.this.v(this.S.set(this.z, this.M, this.r), this.s, this.t, var3, this.k & 16777215 | -2147483648, this.h.set(this.c, this.x, this.q), true);
         }
      }
   }
}
