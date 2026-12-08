package dev.purxiy.features.hand;

import net.minecraft.class_4587;
import net.minecraft.class_7833;

public enum SwingStyle {
   m(),
   f(),
   v(),
   Q(),
   a;

   private static final float u = (float) Math.PI;
   public static int O;

   public void item(float var1, float var2, SwingStyle.j var3) {
      long var4 = 126804489084358L;
      long var6 = var4 ^ 83518567757881L;
      var1 = Z(var6, var1);
      switch (this) {
         case m:
            float var14 = (float)Math.sqrt((double)var1);
            float var18 = D(var14 * (float) Math.PI);
            var3.J = -0.4F * var18;
            var3.H = 0.2F * D(var14 * 2.0F * (float) Math.PI);
            var3.I = -0.2F * D(var1 * (float) Math.PI);
            var3.m = 45.0F;
            var3.j = -20.0F * D(var1 * var1 * (float) Math.PI);
            var3.V = -20.0F * var18;
            var3.y = -80.0F * var18;
            break;
         case f:
            float var13 = easeOut(var1, 2.1F);
            float var17 = D(var13 * (float) Math.PI);
            var3.J = -0.4F * var17;
            var3.H = 0.2F * D(var13 * 2.0F * (float) Math.PI);
            var3.I = -0.2F * D(var1 * (float) Math.PI);
            var3.m = 45.0F;
            var3.j = -20.0F * D(var13 * var13 * (float) Math.PI);
            var3.V = -20.0F * var17;
            var3.y = -80.0F * var17;
            break;
         case v:
            float var12 = easeOut(var1, 2.6F);
            float var16 = D(var12 * (float) Math.PI);
            var3.J = -0.14F * var16;
            var3.H = -0.16F * var16 + 0.07F * D(var12 * 2.0F * (float) Math.PI);
            var3.I = -0.3F * var16;
            var3.m = 18.0F;
            var3.j = -6.0F * var16;
            var3.V = -10.0F * var16;
            var3.y = -108.0F * var16;
            break;
         case Q:
            float var11 = easeOut(var1, 2.3F);
            float var15 = D(var11 * (float) Math.PI);
            var3.J = -0.34F * var15;
            var3.H = 0.07F * D(var11 * 2.0F * (float) Math.PI) - 0.03F * var15;
            var3.I = -0.16F * D(var1 * (float) Math.PI);
            var3.m = 70.0F;
            var3.j = 8.0F * var15;
            var3.V = -22.0F * var15;
            var3.y = -52.0F * var15;
            break;
         case a:
            float var8 = easeOut(var1, 3.0F);
            float var9 = D(var8 * (float) Math.PI);
            var3.J = -0.1F * var9;
            var3.H = 0.05F * var9;
            var3.I = -0.42F * var9;
            var3.m = 0.0F;
            var3.j = 0.0F;
            var3.V = -4.0F * var9;
            var3.y = -9.0F * var9;
      }

      var3.scale(var2);
   }

   public void arm(float var1, float var2, SwingStyle.j var3) {
      long var4 = 78900578389894L;
      long var6 = var4 ^ 140068260260473L;
      var1 = Z(var6, var1);
      var3.m = 45.0F;
      switch (this) {
         case m:
            float var14 = (float)Math.sqrt((double)var1);
            var3.J = -0.3F * D(var14 * (float) Math.PI);
            var3.H = 0.4F * D(var14 * 2.0F * (float) Math.PI);
            var3.I = -0.4F * D(var1 * (float) Math.PI);
            var3.j = 70.0F * D(var14 * (float) Math.PI);
            var3.V = -20.0F * D(var1 * var1 * (float) Math.PI);
            var3.y = 0.0F;
            break;
         case f:
            float var13 = easeOut(var1, 2.1F);
            var3.J = -0.3F * D(var13 * (float) Math.PI);
            var3.H = 0.4F * D(var13 * 2.0F * (float) Math.PI);
            var3.I = -0.4F * D(var1 * (float) Math.PI);
            var3.j = 70.0F * D(var13 * (float) Math.PI);
            var3.V = -20.0F * D(var13 * var13 * (float) Math.PI);
            var3.y = 0.0F;
            break;
         case v:
            float var12 = easeOut(var1, 2.6F);
            float var16 = D(var12 * (float) Math.PI);
            var3.J = -0.18F * var16;
            var3.H = 0.18F * D(var12 * 2.0F * (float) Math.PI) - 0.12F * var16;
            var3.I = -0.42F * var16;
            var3.j = 34.0F * var16;
            var3.V = -26.0F * var16;
            var3.y = -18.0F * var16;
            break;
         case Q:
            float var11 = easeOut(var1, 2.3F);
            float var15 = D(var11 * (float) Math.PI);
            var3.J = -0.42F * var15;
            var3.H = 0.26F * D(var11 * 2.0F * (float) Math.PI);
            var3.I = -0.3F * D(var1 * (float) Math.PI);
            var3.j = 95.0F * var15;
            var3.V = -12.0F * var15;
            var3.y = 0.0F;
            break;
         case a:
            float var8 = easeOut(var1, 3.0F);
            float var9 = D(var8 * (float) Math.PI);
            var3.J = -0.22F * var9;
            var3.H = 0.1F * var9;
            var3.I = -0.62F * var9;
            var3.j = 26.0F * var9;
            var3.V = -6.0F * var9;
            var3.y = 0.0F;
      }

      var3.scale(var2);
   }

   public float restBase(boolean var1) {
      float var10000;
      if (var1) {
         var10000 = 45.0F;
      } else {
         switch (this) {
            case v:
               var10000 = 18.0F;
               break;
            case Q:
               var10000 = 70.0F;
               break;
            case a:
               var10000 = 0.0F;
               break;
            default:
               var10000 = 45.0F;
         }
      }

      return var10000;
   }

   static float easeOut(float var0, float var1) {
      return 1.0F - (float)Math.pow((double)(1.0F - var0), (double)var1);
   }

   private static float D(float var0) {
      return (float)Math.sin((double)var0);
   }

   private static float Z(long var0, float var2) {
      boolean var3 = false;
      return var2 < 0.0F ? 0.0F : Math.min(var2, 1.0F);
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String[] var0 = new String[5];
      int var4 = 0;
      String var3 = ">\t6?g\u0007;\u00049%cZl\u0006>\b8#{^";
      int var5 = ">\t6?g\u0007;\u00049%cZl\u0006>\b8#{^".length();
      char var2 = 5;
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
                     case 0 -> 109;
                     case 1 -> 69;
                     case 2 -> 119;
                     case 3 -> 108;
                     case 4 -> 47;
                     case 5 -> 22;
                     default -> 45;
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





                     break label53;
                  }

                  var2 = var3.charAt(var10);
                  break;
               default:
                  var0[var4++] = var37;
                  if ((var10 += var2) < var5) {
                     var2 = var3.charAt(var10);
                     continue label53;
                  }

                  var3 = "=\u00109/g\u0004.\r8<";
                  var5 = "=\u00109/g\u0004.\r8<".length();
                  var2 = 5;
                  var10 = -1;
            }

            var10000 = var3.substring(++var10, var10 + var2);
            var10001 = 0;
         }
      }
   }

   public static final class j {
      public float J;
      public float H;
      public float I;
      public float m;
      public float j;
      public float V;
      public float y;

      public SwingStyle.j set(SwingStyle.j var1) {
         this.J = var1.J;
         this.H = var1.H;
         this.I = var1.I;
         this.m = var1.m;
         this.j = var1.j;
         this.V = var1.V;
         this.y = var1.y;
         return this;
      }

      public SwingStyle.j rest(float var1) {
         this.J = this.H = this.I = this.j = this.V = this.y = 0.0F;
         this.m = var1;
         return this;
      }

      public SwingStyle.j lerp(SwingStyle.j var1, float var2) {
         this.J = this.J + (var1.J - this.J) * var2;
         this.H = this.H + (var1.H - this.H) * var2;
         this.I = this.I + (var1.I - this.I) * var2;
         this.m = this.m + (var1.m - this.m) * var2;
         this.j = this.j + (var1.j - this.j) * var2;
         this.V = this.V + (var1.V - this.V) * var2;
         this.y = this.y + (var1.y - this.y) * var2;
         return this;
      }

      SwingStyle.j scale(float var1) {
         this.J *= var1;
         this.H *= var1;
         this.I *= var1;
         this.j *= var1;
         this.V *= var1;
         this.y *= var1;
         return this;
      }

      public void applyItem(class_4587 var1, int var2) {
         var1.method_46416((float)var2 * this.J, this.H, this.I);
         var1.method_22907(class_7833.field_40716.rotationDegrees((float)var2 * (this.m + this.j)));
         var1.method_22907(class_7833.field_40718.rotationDegrees((float)var2 * this.V));
         var1.method_22907(class_7833.field_40714.rotationDegrees(this.y));
         var1.method_22907(class_7833.field_40716.rotationDegrees((float)var2 * -this.m));
      }

      public void applyArm(class_4587 var1, int var2) {
         var1.method_46416((float)var2 * this.J, this.H, this.I);
         var1.method_22907(class_7833.field_40716.rotationDegrees((float)var2 * this.m));
         var1.method_22907(class_7833.field_40716.rotationDegrees((float)var2 * this.j));
         var1.method_22907(class_7833.field_40718.rotationDegrees((float)var2 * this.V));
         var1.method_22907(class_7833.field_40714.rotationDegrees(this.y));
      }
   }
}
