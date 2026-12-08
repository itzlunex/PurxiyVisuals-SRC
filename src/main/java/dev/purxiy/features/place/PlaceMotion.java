package dev.purxiy.features.place;

public final class PlaceMotion {
   private static final float n = 0.24F;
   private static final float y = 3.0F;
   public static final float h = 0.002F;
   private static final float C = 1.15F;
   private static final float b = 0.42F;
   public static int O;

   private PlaceMotion() {
   }

   public static PlaceMotion.w placed(PlaceMotion.Style var0, float var1, float var2, PlaceMotion.w var3) {
      if (var1 >= 1.0F) {
         return var3.rest();
      } else {
         var1 = Math.max(var1, 0.0F);
         float var4 = placedGlow(var1);
         switch (var0) {
            case C:
               float var12 = spring(var1, var2);
               float var16 = 0.5F + 0.5F * spring(Math.min(var1 * 1.12F, 1.0F), var2 * 0.6F);
               return var3.set(var12, var16, 0.0F, 0.0F, var4);
            case z:
               float var11 = spring(var1, var2);
               float var15 = 1.0F - var1;
               float var17 = (float) (-Math.PI / 2) * var15 * var15 * var15;
               return var3.set(var11, var11, var17, 0.0F, var4);
            case y:
               if (var1 < 0.42F) {
                  float var10 = var1 / 0.42F;
                  float var14 = 0.55F + 0.45F * (1.0F - (1.0F - var10) * (1.0F - var10));
                  float var7 = 0.14F * var10 * var10 * (0.4F + 0.6F * var2);
                  return var3.set(var14 * (1.0F + var7), var14 * (1.0F - 0.5F * var7), 0.0F, 1.15F * (1.0F - var10 * var10), var4);
               }

               float var9 = (var1 - 0.42F) / 0.58000004F;
               float var6 = (0.07F + 0.2F * var2) * (float)Math.exp((double)(-4.2F * var9)) * (float)Math.cos(8.482300314495253 * (double)var9);
               var6 *= 1.0F - smoothstep(0.72F, 1.0F, var9);
               return var3.set(1.0F - var6, 1.0F + 0.5F * var6, 0.0F, 0.0F, var4);
            default:
               float var5 = spring(var1, var2);
               return var3.set(var5, var5, 0.0F, 0.0F, var4);
         }
      }
   }

   public static PlaceMotion.w broken(float var0, PlaceMotion.w var1) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      float var2;
      if (var0 < 0.22F) {
         var2 = 1.0F + 0.07F * (float)Math.sin(Math.PI * (double)var0 / 0.22F);
      } else {
         float var3 = (var0 - 0.22F) / 0.78F;
         var2 = 1.0F - (float)Math.pow((double)var3, 1.6);
      }

      return var1.set(var2, var2, 0.0F, 0.0F, 0.85F * smoothstep(0.05F, 0.7F, var0));
   }

   static float placedGlow(float var0) {
      float var1 = 1.0F - smoothstep(0.0F, 0.85F, var0);
      return var1 * (float)Math.sqrt((double)var1);
   }

   public static float spring(float var0, float var1) {
      if (var0 <= 0.0F) {
         return 0.0F;
      } else if (var0 >= 1.0F) {
         return 1.0F;
      } else {
         float var2 = 0.24F * Math.clamp(var1, 0.0F, 1.0F);
         float var3;
         if (var2 < 0.001F) {
            var3 = 1.0F;
         } else {
            double var4 = Math.log((double)var2);
            var3 = (float)(-var4 / Math.sqrt(9.869604401089358 + var4 * var4));
         }

         float var9 = Math.max(5.4F / var3, 8.0F);
         double var5;
         if (var3 >= 0.999F) {
            var5 = (-1.0 + (double)((3.0F - var9) * var0)) * Math.exp((double)(-var9 * var0));
         } else {
            double var7 = (double)var9 * Math.sqrt(1.0 - (double)(var3 * var3));
            var5 = Math.exp((double)(-var3 * var9 * var0))
               * (-Math.cos(var7 * (double)var0) + (double)(3.0F - var3 * var9) / var7 * Math.sin(var7 * (double)var0));
         }

         float var10 = (float)(1.0 + var5);
         return var10 + (1.0F - var10) * smoothstep(0.8F, 1.0F, var0);
      }
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static enum Style {
      I(),
      C(),
      z(),
      y;

      public boolean fromFace() {
         return this == C || this == y;
      }
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "q\\`\u0005uDy}\u001a";
         int var5 = "q\\`\u0005uDy}\u001a".length();
         char var2 = 3;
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
                        case 0 -> 33;
                        case 1 -> 19;
                        case 2 -> 48;
                        case 3 -> 46;
                        case 4 -> 78;
                        case 5 -> 7;
                        default -> 60;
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

                     var3 = "eA\u007f~\u0004fA\u007fy";
                     var5 = "eA\u007f~\u0004fA\u007fy".length();
                     var2 = 4;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   public static final class w {
      public float Z = 1.0F;
      public float t = 1.0F;
      public float h;
      public float u;
      public float W;

      public PlaceMotion.w set(float var1, float var2, float var3, float var4, float var5) {
         this.Z = Math.max(var1, 0.002F);
         this.t = Math.max(var2, 0.002F);
         this.h = var3;
         this.u = var4;
         this.W = var5;
         return this;
      }

      public PlaceMotion.w rest() {
         return this.set(1.0F, 1.0F, 0.0F, 0.0F, 0.0F);
      }
   }
}
