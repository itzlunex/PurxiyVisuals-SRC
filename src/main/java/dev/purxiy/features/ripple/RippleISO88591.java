package dev.purxiy.features.ripple;

import dev.purxiy.loader.fabric.mixin.ModelPartAccessor;
import dev.purxiy.loader.fabric.mixin.RenderTypeAccessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1058;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_5611;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_12247.class_12337;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import javax.annotation.Nullable;

final class RippleISO88591 {
   static int R;
   private float[] f = new float[32768];
   private int[] Z = new int[4096];
   private int j;
   private final List<RippleISO88591.u> N = new ArrayList<>();
   private int O = -1;
   @Nullable
   private class_12337 K;
   private int W;
   private final Vector3f T = new Vector3f();
   private final Vector3f G = new Vector3f();
   private static String a;
   private static long[] b;
   private static Integer[] c;

   void reset() {
      this.j = 0;
      this.N.clear();
      this.K = null;
      this.O = -1;
   }

   void body(int var1) {
      this.O = var1;
   }

   List<RippleISO88591.u> runs() {
      long var1 = 44346777933990L;
      long var10001 = var1 ^ 55364076277173L;
      int var3 = (int)((var1 ^ 55364076277173L) >>> 32);
      int var4 = (int)((var1 ^ 55364076277173L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      this.W(var3, var4, (short)var5);
      return this.N;
   }

   float[] data() {
      return this.f;
   }

   int[] slots() {
      return this.Z;
   }

   int vertices() {
      return this.j;
   }

   void quads(class_4665 var1, List<class_777> var2, class_1921 var3) {
      long var4 = 130659357821598L;
      long var10001 = var4 ^ 79669092604940L;
      int var6 = (int)((var4 ^ 79669092604940L) >>> 48);
      int var7 = (int)((var4 ^ 79669092604940L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      long var9 = var4 ^ 4327991967350L;
      if (this.O >= 0 && !var2.isEmpty() && this.i((short)var6, var3, (char)var7, var8)) {
         Matrix4f var11 = var1.method_23761();

         for (class_777 var13 : var2) {
            var1.method_56821(var13.comp_3723().method_68072(), this.G);

            for (int var14 = 0; var14 < 4; var14++) {
               Vector3fc var15 = var13.method_76648(var14);
               var11.transformPosition(var15.x(), var15.y(), var15.z(), this.T);
               long var16 = var13.method_76649(var14);
               this.Z(this.T, class_5611.method_76641(var16), class_5611.method_76642(var16), var9, this.G);
            }
         }
      }
   }

   void part(class_630 var1, class_4587 var2, class_1921 var3, @Nullable class_1058 var4) {
      long var5 = 64588577788565L;
      long var10001 = var5 ^ 4530457969671L;
      int var7 = (int)((var5 ^ 4530457969671L) >>> 48);
      int var8 = (int)((var5 ^ 4530457969671L) << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      long var10 = var5 ^ 124934187239262L;
      if (this.O >= 0 && this.i((short)var7, var3, (char)var8, var9)) {
         this.o(var10, var1, var2, var4);
      }
   }

   private void o(long var1, class_630 var3, @Nullable class_4587 var4, class_1058 var5) {
      Object var10000 = null;
      long var6 = var1 ^ 68326522216739L;
      long var8 = var1 ^ 0L;
      boolean var10 = false;
      if (var3.field_3665) {
         ModelPartAccessor var11 = (ModelPartAccessor)(Object)var3;
         if (var1 > 1L) {
            var4.method_22903();
            var3.method_22703(var4);
         }

         if (!var3.field_38456) {
            class_4665 var12 = var4.method_23760();
            Matrix4f var13 = var12.method_23761();

            label96:
            for (class_628 _f_var10000 : var11.purxiy$cubes()) {
               label92:
               while (true) {
                  class_628 var15 = (class_628)(Object)_f_var10000;
                  class_593[] var16 = var15.field_3649;
                  int var17 = var16.length;

                  label90:
                  while (true) {
                     byte var28 = 0;

                     label88:
                     while (true) {
                        int var18 = var28;

                        while (var18 < var17) {
                           class_593 var19 = var16[var18];
                           var12.method_56821(var19.comp_3185(), this.G);
                           class_618[] var20 = var19.comp_3184();
                           int var21 = var20.length;
                           if (false) {
                              continue label96;
                           }

                           var28 = 0;
                           if (var1 < 1L) {
                              continue label88;
                           }

                           int var22 = 0;

                           while (var22 < var21) {
                              class_618 var23 = var20[var22];
                              var13.transformPosition(var23.method_74250(), var23.method_74251(), var23.method_74252(), this.T);
                              if (var1 < 0L) {
                                 continue label92;
                              }

                              boolean var29 = false;
                              float var24 = var23.comp_3187();
                              float var25 = var23.comp_3188();
                              if (var1 > 1L) {
                                 if (true) {
                                    label76: {
                                       if (var1 >= 1L) {
                                          if (var5 == null) {
                                             break label76;
                                          }

                                          var24 = var5.method_4580(var24);
                                       }

                                       var25 = var5.method_4570(var25);
                                    }

                                    this.Z(this.T, var24, var25, var6, this.G);
                                    var22++;
                                 }

                                 var29 = false;
                              }

                              if (var29) {
                                 break;
                              }
                           }

                           var18++;
                           if (var1 < 0L) {
                              continue label90;
                           }
                        }

                        if (var1 >= 0L) {
                        }
                        continue label96;
                     }
                  }
               }
            }
         }

         Iterator var26 = var11.purxiy$children().values().iterator();

         while (true) {
            Object var31;
            if (var26.hasNext()) {
               var31 = var26.next();
            } else {
               var31 = var4;
               if (var1 >= 0L) {
                  var4.method_22909();
                  return;
               }
            }

            class_630 var27 = (class_630)var31;
            if (var1 > 0L) {
               this.o(var8, var27, var4, var5);
            }
         }
      }
   }

   private boolean i(short var1, class_1921 var2, char var3, int var4) {
      RippleISO88591 var12;
      int var13;
      label34: {
         label37: {
            long var5 = (long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32;
            long var10001 = var5 ^ 40337703781249L;
            int var7 = (int)((var5 ^ 40337703781249L) >>> 32);
            int var8 = (int)((var5 ^ 40337703781249L) << 32 >>> 48);
            int var9 = (int)(var10001 << 48 >>> 48);
            class_12337 var11 = (class_12337)((RenderTypeAccessor)(Object)var2).purxiy$setup().method_75926().get(a);
            byte var10 = 0;
            class_12337 var10000 = var11;
            if (var10 == 0) {
               if (var11 == null) {
                  return false;
               }

               var12 = this;
               if (var10 != 0) {
                  break label37;
               }

               var10000 = this.K;
            }

            if (var10000 != null) {
               var12 = this;
               var13 = var10;
               if (var3 < 0) {
                  break label34;
               }

               if (var10 != 0) {
                  break label37;
               }

               if (this.K.comp_5226() == var11.comp_5226()) {
                  return true;
               }
            }

            this.W(var7, var8, (short)var9);
            this.K = var11;
            var12 = this;
         }

         var13 = this.j;
      }

      var12.W = var13;
      return true;
   }

   private void W(int var1, int var2, short var3) {
      boolean var6 = false;
      if (this.K != null && var3 < 0 && this.j > this.W) {
         this.N.add(new RippleISO88591.u(this.K, this.W, this.j - this.W));
      }

      this.K = null;
   }

   private void Z(Vector3f var1, float var2, float var3, long var4, Vector3f var6) {
      int var10000;
      label23: {
         boolean var7 = false;
         var10000 = this.j;
         int var10001 = 0;
         if (var4 > 0L) {
            if (false) {
               break label23;
            }

            var10001 = this.Z.length;
         }

         if (var4 >= 0L) {
            if (this.j == var10001) {
               this.Z = Arrays.copyOf(this.Z, this.Z.length * 2);
               this.f = Arrays.copyOf(this.f, this.f.length * 2);
            }

            var10000 = this.j;
            short var9 = 25665;
            long var10002 = 3974961201016866100L ^ var4;
            var10001 = 8;
         }

         var10000 *= var10001;
      }

      int var8 = var10000;
      this.f[var8] = var1.x;
      this.f[var8 + 1] = var1.y;
      this.f[var8 + 2] = var1.z;
      this.f[var8 + 3] = var2;
      this.f[var8 + 4] = var3;
      this.f[var8 + 5] = var6.x;
      short var10 = 18072;
      long var10003 = 6076854279719102444L ^ var4;
      this.f[var8 + 6] = var6.y;
      var10 = 19982;
      var10003 = 9132480267173932920L ^ var4;
      this.f[var8 + 7] = var6.z;
      this.Z[this.j] = this.O;
      this.j++;
   }
   static {
      _vf_static: {
      char[] var10001 = "i{j {:\u0010\n".toCharArray();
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
               var10006 = 58;
               break;
            case 1:
               var10006 = 26;
               break;
            case 2:
               var10006 = 7;
               break;
            case 3:
               var10006 = 80;
               break;
            case 4:
               var10006 = 23;
               break;
            case 5:
               var10006 = 95;
               break;
            default:
               var10006 = 98;
         }
      } else {
         var38 = var10001;
         var23 = var10003;
         if (var10003 <= var8) {
            String var58 = new String(var10001).intern();
            byte var32 = -1;
            a = var58;
            long var9 = 1775466022491L;
            long[] var14 = new long[4];
            int var11 = 0;
            String var12 = "\u008aP7Ä\u009fìK/\"¹á2\u0091ß]Ì";
            int var13 = "\u008aP7Ä\u009fìK/\"¹á2\u0091ß]Ì".length();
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
                           b = var14;
                           c = new Integer[4];
                           short var20 = 22755;
                           R = 8;
                           break label71;
                        }
                        break;
                     default:
                        var19[var34] = var64;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "\u000fBbC¼g÷\u008fêYq}\u0004\u008dÕY";
                        var13 = "\u000fBbC¼g÷\u008fêYq}\u0004\u008dÕY".length();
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
               var10006 = 58;
               break;
            case 1:
               var10006 = 26;
               break;
            case 2:
               var10006 = 7;
               break;
            case 3:
               var10006 = 80;
               break;
            case 4:
               var10006 = 23;
               break;
            case 5:
               var10006 = 95;
               break;
            default:
               var10006 = 98;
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
                  var10006 = 58;
                  break;
               case 1:
                  var10006 = 26;
                  break;
               case 2:
                  var10006 = 7;
                  break;
               case 3:
                  var10006 = 80;
                  break;
               case 4:
                  var10006 = 23;
                  break;
               case 5:
                  var10006 = 95;
                  break;
               default:
                  var10006 = 98;
            }
         } else {
            if (var23 <= var8) {
               String var55 = new String(var38).intern();
               byte var27 = -1;
               a = var55;
               long var0 = 1775466022491L;
               long[] var6 = new long[4];
               int var3 = 0;
               String var4 = "\u008aP7Ä\u009fìK/\"¹á2\u0091ß]Ì";
               int var5 = "\u008aP7Ä\u009fìK/\"¹á2\u0091ß]Ì".length();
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
                              b = var6;
                              c = new Integer[4];
                              short var18 = 22755;
                              R = 8;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var29] = var62;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "\u000fBbC¼g÷\u008fêYq}\u0004\u008dÕY";
                           var5 = "\u000fBbC¼g÷\u008fêYq}\u0004\u008dÕY".length();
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
                  var10006 = 58;
                  break;
               case 1:
                  var10006 = 26;
                  break;
               case 2:
                  var10006 = 7;
                  break;
               case 3:
                  var10006 = 80;
                  break;
               case 4:
                  var10006 = 23;
                  break;
               case 5:
                  var10006 = 95;
                  break;
               default:
                  var10006 = 98;
            }
         }
      }
      }
   }

   static record u(class_12337 U, int v, int z) {
      public class_12337 texture() {
         return this.U;
      }

      public int first() {
         return this.v;
      }

      public int count() {
         return this.z;
      }
   }
}
