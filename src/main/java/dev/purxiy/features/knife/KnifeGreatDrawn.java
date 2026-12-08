package dev.purxiy.features.knife;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.purxiy.loader.fabric.mixin.ModelPartAccessor;
import dev.purxiy.loader.fabric.bridge.MixinListener_YB;
import dev.purxiy.loader.fabric.bridge.MixinListener_YH;
import java.util.Iterator;
import java.util.Locale;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1664;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_7920;
import net.minecraft.class_898;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import javax.annotation.Nullable;

public final class KnifeGreatDrawn {
   private static final Vector3f i;
   private static final Vector3f T;
   private static final Vector3f r;
   private static final Vector3f y;
   private static final Vector3f F;
   private static final Vector3f W;
   private static final float N = 0.5F;
   private static final float b = 0.08F;
   private static final Quaternionf J;
   private static final KnifeGrip.z M;
   private static final KnifeGrip.z k;
   private static final Vector3f B;
   private static final Vector3f w;
   private static final Matrix4f V;
   private static final Matrix4f u;
   private static long p;
   private static int q;
   private static final float g = 0.97F;
   private static final float S = 4.0F;
   private static final String[] a;
   private static final String[] c;

   private KnifeGreatDrawn() {
   }

   public static boolean render(
      class_742 var0, class_1268 var1, class_1799 var2, float var3, float var4, class_4587 var5, class_11659 var6, int var7, class_898 var8
   ) {
      long var9 = 123385394400531L;
      long var10001 = var9 ^ 85071464739107L;
      int var11 = (int)((var9 ^ 85071464739107L) >>> 48);
      int var12 = (int)((var9 ^ 85071464739107L) << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var9 ^ 43331220555090L;
      if (var1 == class_1268.field_5808 && !var0.method_7325() && var0 instanceof class_746 var16) {
         KnifeListener_H var17 = dev.purxiy.features.knife.KnifeHelper_P.of(var2);
         if (var17 == null) {
            return false;
         } else {
            class_310 var18 = class_310.method_1551();
            float var19 = var18.method_61966().method_60637(true);
            boolean var20 = !var0.method_6079().method_7960();
            KnifeISO885912 var21 = KnifeDraw.frame(var17, var16, var19, var20, var17.draws());
            int var22 = var0.method_6068() == class_1306.field_6183 ? 1 : -1;
            boolean var23 = var0.method_52814().comp_1629() == class_7920.field_41122;
            var5.method_22903();
            float var24 = (float)(Math.tan(Math.toRadians((double)MixinListener_YH.fov()) * 0.5) / Math.tan(Math.toRadians((double)var17.fov()) * 0.5));
            var5.method_23760().method_23761().mulLocal(new Matrix4f().scaling(var24, var24, 1.0F));
            Matrix4f var25 = MixinListener_YB.placement(class_1268.field_5808, var22, 0.5F, new Matrix4f());
            var5.method_34425(MixinListener_YB.placement(class_1268.field_5808, var22, 1.0F, new Matrix4f()).invert().mul(var25));
            if (var4 > 0.001F && var0.method_6047().method_7909() != var2.method_7909()) {
               float var26 = var4 * var4 * (3.0F - 2.0F * var4);
               var5.method_46416(0.0F, -0.85F * var26, 0.12F * var26);
               var5.method_22907(new Quaternionf().rotationX(-0.6F * var26));
               var25.translate(0.0F, -0.85F * var26, 0.12F * var26).rotateX(-0.6F * var26);
            }

            Vector3f var39 = new Vector3f(0.1F * (float)var22, -0.3F, -0.5F);
            Vector3f var27 = var25.transformPosition(new Vector3f(var39)).sub(var39);
            var27.set(var27.x * 0.5F, Math.min(var27.y * 0.25F, 0.08F), 0.0F);
            var25.invert();
            G(dev.purxiy.features.knife.KnifeGrip.H, var22, var27, var25, F);
            G(dev.purxiy.features.knife.KnifeGrip.F, var22, var27, var25, W);
            V.set(var5.method_23760().method_23761());
            u.set(RenderSystem.getModelViewMatrix());
            p = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
            q = var22;
            var21.position(i);
            var21.rotation(J);
            var5.method_22903();
            var5.method_22905((float)var22, 1.0F, 1.0F);
            var5.method_46416(i.x, i.y, i.z);
            var5.method_22907(J);
            KnifeClip.h var28 = KnifeClip.sheet(var17.sheet());
            var5.method_22905(var28.M, var28.M, var28.M);
            MixinListener_YH.sweeps(false);
            var17.submit(var5, var6, var7, var2.method_7958(), dev.purxiy.features.knife.KnifePipeline3.glint(var17));
            var5.method_22909();
            if (!var0.method_5767()) {
               J.transform(T.set(0.0F, 1.0F, 0.0F));
               float var29 = var17.armScale();
               float[] var30 = var17.grips();
               float var31 = var30 != null ? var30[0] : var28.k;
               float var32 = var30 != null ? var30[1] : var28.b;
               float var33 = (var23 ? 1.5F : 2.0F) * var29 / 16.0F;
               U(var31 * var28.M, 0.0F, r);
               F(var17.handleRadius(var31) * var28.M, var33, r, var14);
               dev.purxiy.features.knife.KnifeGrip.solve(true, var23, r, T, F, var29, M);
               class_1007 var34 = var8.method_74405(var0);
               class_2960 var35 = var0.method_52814().comp_1626().comp_3627();
               Y(var34, var5, var6, var7, (short)var11, var12, var35, var0, var22, true, (char)var13, M);
               float var36 = var21.left();
               if (var36 > 0.01F) {
                  U(var32 * var28.M, var21.R[7], r);
                  F(var17.handleRadius(var32 - var21.R[7] / var28.M) * var28.M, var33, r, var14);
                  Vector3f var37 = new Vector3f(T);
                  if (var36 < 0.999F) {
                     float var38 = var36 * var36 * (3.0F - 2.0F * var36);
                     r.lerp(B, 1.0F - var38);
                     var37.lerp(new Vector3f(w).normalize(), 1.0F - var38).normalize();
                  }

                  dev.purxiy.features.knife.KnifeGrip.solve(false, var23, r, var37, W, var29, k);
                  Y(var34, var5, var6, var7, (short)var11, var12, var35, var0, var22, false, (char)var13, k);
               }
            }

            MixinListener_YH.sweeps(true);
            var5.method_22909();
            int var41 = -426108570 - -((char)-12103);
            KnifeSounds3.metric("great_drawn");
            int var42 = 426108570 - (char)-23339;
            KnifeSounds3.metric("drawn");
            return true;
         }
      } else {
         return false;
      }
   }

   private static void G(Vector3f var0, int var1, Vector3f var2, Matrix4f var3, Vector3f var4) {
      var4.set(var0.x * (float)var1, var0.y, var0.z).add(var2);
      var4.z = Math.max(var4.z, 0.08F);
      var3.transformPosition(var4);
      var4.x *= (float)var1;
   }

   private static void U(float var0, float var1, Vector3f var2) {
      J.transform(var2.set(0.0F, -var0 + var1, 0.0F)).add(i);
   }

   private static void F(float var0, float var1, Vector3f var2, long var3) {
      float var6 = var0 - var1 * 0.3F;
      boolean var5 = false;
      if (!(var6 <= 0.0F)) {
         Vector3f var7 = new Vector3f(var2).negate();
         Vector3f var10000 = var7;
         if (var3 >= 1L) {
            float var10001 = -var7.dot(T);
            Vector3f var10002 = T;
            if (!var5) {
               var10000 = var7.fma(var10001, T);
               if (var3 >= 1L) {
                  if (!(var7.lengthSquared() > 1.0E-8F)) {
                     return;
                  }

                  var10000 = var2;
               }

               var10001 = var6;
               var10002 = var7.normalize();
            }

            var10000.fma(var10001, var10002);
         }
      }
   }

   private static void Y(
      class_1007 var0,
      class_4587 var1,
      class_11659 var2,
      int var3,
      short var4,
      int var5,
      class_2960 var6,
      class_742 var7,
      int var8,
      boolean var9,
      char var10,
      KnifeGrip.z var11
   ) {
      boolean var15;
      label53: {
         label52: {
            boolean var14 = false;
            var15 = var9 == (var8 == 1);
            boolean var10000 = false;
            if (var5 >= 0) {
               var1.method_22903();
               if (true) {
                  var1.method_22905((float)var8, 1.0F, 1.0F);
                  var1.method_34425(var11.z);
                  var1.method_22905((float)var8, 1.0F, 1.0F);
                  if (!var15) {
                     break label52;
                  }

                  var0.method_4220(var1, var2, var3, var6, var7.method_74091(class_1664.field_7570));
               }

               var10000 = false;
            }

            if (!var10000) {
               break label53;
            }
         }

         var0.method_4221(var1, var2, var3, var6, var7.method_74091(class_1664.field_7568));
      }

      class_591 var16 = (class_591)var0.method_4038();
      ((dev.purxiy.core.input.InputListener_Q)(Object)(var15 ? var16.field_3401 : var16.field_27433)).purxiy$bend(var11.M, -1.0F);
      var1.method_22909();
      var1.method_22903();
      var1.method_22905((float)var8, 1.0F, 1.0F);
      var1.method_34425(var11.y);
      var1.method_22905((float)var8, 1.0F, 1.0F);
      boolean var17 = var7.method_74091(var15 ? class_1664.field_7570 : class_1664.field_7568);
      var2.method_73483(
         var1,
         class_12249.method_76000(var6),
         new KnifeGreatDrawn.m(var15 ? var16.field_3401 : var16.field_27433, var17 ? (var15 ? var16.field_3486 : var16.field_3484) : null, var11.T, var3)
      );
      var1.method_22909();
   }

   @Nullable
   public static Matrix4f drawnIn() {
      return p == dev.purxiy.gfx.GfxPurxiyHUD.get().frame() ? V : null;
   }

   public static Matrix4f modelView() {
      return u;
   }

   public static int drawnSide() {
      return q;
   }

   static String describeArms() {
      return String.format(Locale.ROOT, "main %s %s %s other %s %s %s", M.e, M.h, M.R, k.e, k.h, k.R);
   }
   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "ÆöÚa\u008f¾\u0092\u0091]Î\u0096Q\u0091¿§\u0090µ\u0011\u0011ß\u000fKwú%N\u0088ª\u0005c&N\u0013Z\u000b\u0080#U¥§²^wu\u000e\u0011";
      int var4 = "ÆöÚa\u008f¾\u0092\u0091]Î\u0096Q\u0091¿§\u0090µ\u0011\u0011ß\u000fKwú%N\u0088ª\u0005c&N\u0013Z\u000b\u0080#U¥§²^wu\u000e\u0011".length();
      char var1 = 28;
      int var0 = -1;

      while (true) {
         char[] var16;
         label38: {
            char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10003 = var10001.length;
            int var6 = 0;
            var16 = var10001;
            int var10 = var10003;
            char[] var23;
            int var10004;
            if (var10003 <= 1) {
               var23 = var10001;
               var10004 = var6;
            } else {
               var16 = var10001;
               var10 = var10003;
               if (var10003 <= var6) {
                  break label38;
               }

               var23 = var10001;
               var10004 = var6;
            }

            while (true) {
               var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                  case 0 -> 45;
                  case 1 -> 116;
                  case 2 -> 14;
                  case 3 -> 18;
                  case 4 -> 113;
                  case 5 -> 86;
                  default -> 26;
               });
               var6++;
               if (var10 == 0) {
                  var10004 = var10;
                  var23 = var16;
               } else {
                  if (var10 <= var6) {
                     break;
                  }

                  var23 = var16;
                  var10004 = var6;
               }
            }
         }

         String var30 = new String(var16).intern();
         byte var14 = -1;
         var5[var3++] = var30;
         if ((var0 += var1) >= var4) {
            a = var5;
            c = new String[3];
            i = new Vector3f();
            T = new Vector3f();
            r = new Vector3f();
            y = new Vector3f();
            F = new Vector3f();
            W = new Vector3f();
            J = new Quaternionf();
            M = new KnifeGrip.z();
            k = new KnifeGrip.z();
            B = new Vector3f(-0.2F, -0.72F, -0.28F);
            w = new Vector3f(0.15F, 0.35F, -1.0F);
            V = new Matrix4f();
            u = new Matrix4f();
            p = -1L;
            q = 1;
            break;
         }

         var1 = var2.charAt(var0);
      }
   }

   private static record m(class_630 c, @Nullable class_630 w, float X, int m) implements dev.purxiy.core.render.RenderListener_H {
      public void render(class_4665 var1, class_4588 var2) {
         J(this.c, var1, var2, this.X, this.m);
         if (this.w != null) {
            J(this.w, var1, var2, this.X, this.m);
         }
      }

      private static void J(class_630 var0, class_4665 var1, class_4588 var2, float var3, int var4) {
         Iterator var6 = ((ModelPartAccessor)(Object)var0).purxiy$cubes().iterator();
         boolean var5 = false;

         label120:
         while (var6.hasNext()) {
            class_628 var7 = (class_628)var6.next();
            float var8 = (var7.field_3645 + var7.field_3648) * 0.5F;
            float var9 = (var7.field_3643 + var7.field_3646) * 0.5F;
            float var10 = var7.field_3647 - var7.field_3644;
            float var10000 = (var7.field_3646 - var7.field_3643) * 0.5F;

            label118:
            while (true) {
               float var11 = var10000;

               for (class_593 var15 : var7.field_3649) {
                  class_618[] var16 = var15.comp_3184();
                  int var17 = 1;
                  int var18 = 1;
                  float var19 = 0.0F;
                  if (var5) {
                     continue label120;
                  }

                  float var20 = 0.0F;

                  for (class_618 var24 : var16) {
                     var10000 = Math.abs(var24.comp_4805() - var7.field_3644);
                     if (var5) {
                        continue label118;
                     }

                     float var41;
                     int var36 = (var41 = var10000 - 0.001F) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                     if (!var5) {
                        var36 = var36 < 0 ? 1 : 0;
                     }

                     int var25 = var36;
                     int var37 = var17;
                     int var10001 = var25;
                     if (!var5) {
                        var17 &= var25;
                        var37 = var18;
                        var10001 = var25 == 0 ? 1 : 0;
                     }

                     label106: {
                        label105: {
                           var18 = var37 & var10001;
                           if (!var5) {
                              if (var25 == 0) {
                                 break label105;
                              }

                              var19 = var24.comp_3188();
                           }

                           if (!var5) {
                              break label106;
                           }
                        }

                        var20 = var24.comp_3188();
                     }

                     if (var5) {
                        break;
                     }
                  }

                  if (var18 == 0 || var5) {
                     Vector3fc var31 = var15.comp_3185();

                     for (class_618 var35 : var16) {
                        var10000 = var35.comp_4805();
                        if (var5) {
                           continue label118;
                        }

                        float var42;
                        int var38 = (var42 = Math.abs(var10000 - var7.field_3644) - 0.001F) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                        if (!var5) {
                           var38 = var38 < 0 ? 1 : 0;
                        }

                        float var27;
                        float var28;
                        float var29;
                        label82: {
                           label81: {
                              int var26 = var38;
                              var27 = (var35.comp_4804() - var8) * 0.97F;
                              var28 = (var35.comp_4806() - var9) * 0.97F;
                              var29 = var26 != 0 ? -var3 : var11;
                              int var39 = var17;
                              if (!var5) {
                                 if (var17 != 0) {
                                    break label81;
                                 }

                                 var39 = var26;
                              }

                              if (var39 == 0) {
                                 var10000 = var19 + (var20 - var19) * 4.0F / var10;
                                 break label82;
                              }
                           }

                           var10000 = var35.comp_3188();
                        }

                        float var30 = var10000;
                        var2.method_56824(var1, var27 / 16.0F, var29 / 16.0F, var28 / 16.0F)
                           .method_39415(-1)
                           .method_22913(var35.comp_3187(), var30)
                           .method_22922(class_4608.field_21444)
                           .method_60803(var4)
                           .method_60831(var1, var31.x(), var31.y(), var31.z());
                        if (var5) {
                           break;
                        }
                     }
                  }

                  if (var5) {
                     break;
                  }
               }

               if (var5) {
                  return;
               }
               break;
            }
         }
      }

      public class_630 arm() {
         return this.c;
      }

      @Nullable
      public class_630 sleeve() {
         return this.w;
      }

      public float length() {
         return this.X;
      }

      public int light() {
         return this.m;
      }
   }
}
