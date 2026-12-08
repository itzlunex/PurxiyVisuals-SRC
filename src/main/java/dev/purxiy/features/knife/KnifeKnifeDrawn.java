package dev.purxiy.features.knife;

import dev.purxiy.loader.fabric.bridge.MixinListener_YB;
import dev.purxiy.loader.fabric.bridge.MixinListener_YH;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1664;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import net.minecraft.class_7920;
import net.minecraft.class_898;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

public final class KnifeKnifeDrawn {
   private static final int[] W;
   private static final int[] j;
   private static final Vector3f N;
   private static final KnifeDraw2.Inner_w H;
   private static final String[] a;
   private static final String[] b;

   private KnifeKnifeDrawn() {
   }

   public static boolean render(
      class_742 var0, class_1268 var1, class_1799 var2, float var3, float var4, class_4587 var5, class_11659 var6, int var7, class_898 var8
   ) {
      long var9 = 47006238017272L;
      long var11 = var9 ^ 82713670109588L;
      if (KnifeGreatDrawn.render(var0, var1, var2, var3, var4, var5, var6, var7, var8)) {
         int var34 = -2115994080 - -((char)-18611);
         int var38 = 2115994080 - (char)-4592;
         int var42 = (int)var9;
         KnifeSounds3.metric("knife_drawn");
         var34 = -2115994080 - -((char)-18609);
         var38 = -2115994080 - -((char)-19828);
         var42 = (int)var9;
         KnifeSounds3.metric("drawn");
         return true;
      } else if (KnifeSounds3.replaces(var2, var1) && !var0.method_7325()) {
         class_1306 var19 = var1 == class_1268.field_5808 ? var0.method_6068() : var0.method_6068().method_5928();
         int var20 = var19 == class_1306.field_6183 ? 1 : -1;
         KnifeDraw2.Inner_w var21 = KnifeSounds3.frame(var2, var1, var3);
         KnifeModule var22 = KnifeSounds3.Z;
         int var23 = KnifeModels.index(var22.U.get());
         float var24 = var22.l.get().floatValue();
         boolean var25 = var0.method_52814().comp_1629() == class_7920.field_41122;
         var5.method_22903();
         var5.method_46416((float)var20 * 0.56F, -0.52F + var4 * -0.6F, -0.72F);
         Matrix4f var26 = new Matrix4f(var5.method_23760().method_23761()).scale((float)var20, 1.0F, 1.0F);
         var5.method_22903();
         Vector3f var27 = KnifeSignature2.fist();
         var5.method_46416((float)var20 * var27.x, var27.y, var27.z);
         if (!MixinListener_YB.swingItem(var5, var1, var20)) {
            B(var5, var20, var3);
         }

         var5.method_46416((float)(-var20) * var27.x, -var27.y, -var27.z);
         var5.method_22905((float)var20, 1.0F, 1.0F);
         Matrix4f var28 = var26.invert().mul(var5.method_23760().method_23761());
         var5.method_34425(sized(var23, var21.r, var24, new Matrix4f()));
         var5.method_22905((float)var20, 1.0F, 1.0F);
         KnifeSounds3.s var29 = KnifeSounds3.trick(var1);
         if (var29 != null) {
            MixinListener_YH.sweep(
               var1,
               (var5x, var6x) -> {
                  KnifeDraw2.Inner_w var7x = var29.at(var5x, H);
                  var6x.translation((float)(-var20) * var27.x, -var27.y, -var27.z)
                     .scale((float)var20, 1.0F, 1.0F)
                     .mul(sized(var23, var7x.r, var24, new Matrix4f()))
                     .scale((float)var20, 1.0F, 1.0F);
               }
            );
         }

         KnifeModels.Model var10000 = var22.geometry();
         class_2960 var10001 = KnifeHelper_K.atlas(var22.camo());
         float var10002 = var21.c;
         float var10003 = var21.S;
         int var10007 = class_4608.field_21444;
         boolean var10008 = var2.method_7958();
         boolean var13 = var29 == null;
         Object var14 = null;
         boolean var15 = var10008;
         int var16 = var10007;
         b(var10000, var10001, var10002, var10003, var5, var11, var6, var7, var16, var15, (Quaternionfc)var14, var13);
         var5.method_22909();
         if (!var0.method_5767()) {
            MixinListener_YH.sweeps(false);
            class_1007 var30 = var8.method_74405(var0);
            class_2960 var31 = var0.method_52814().comp_1626().comp_3627();
            var5.method_22903();
            var5.method_22905((float)var20, 1.0F, 1.0F);
            var5.method_34425(KnifeSignature2.arm(var28, var21.N, var25, new Matrix4f()));
            var5.method_22905((float)var20, 1.0F, 1.0F);
            if (var20 == 1) {
               var30.method_4220(var5, var6, var7, var31, var0.method_74091(class_1664.field_7570));
            } else {
               var30.method_4221(var5, var6, var7, var31, var0.method_74091(class_1664.field_7568));
            }

            var5.method_22909();
            if (var21.t > 0.001F) {
               var5.method_22903();
               var5.method_22905((float)var20, 1.0F, 1.0F);
               var5.method_34425(KnifeSignature2.otherArm(var21.G, var25, new Matrix4f()));
               var5.method_22905((float)var20, 1.0F, 1.0F);
               if (var20 == 1) {
                  var30.method_4221(var5, var6, var7, var31, var0.method_74091(class_1664.field_7568));
               } else {
                  var30.method_4220(var5, var6, var7, var31, var0.method_74091(class_1664.field_7570));
               }

               var5.method_22909();
            }

            MixinListener_YH.sweeps(true);
         }

         var5.method_22909();
         int var32 = -2115994080 - -((char)-18612);
         int var36 = -2115863010 + -((char)-67);
         int var40 = (int)var9;
         KnifeSounds3.metric("knife_drawn");
         int var33 = -2115994080 - -((char)-18610);
         int var37 = -2115994080 - -((char)-4442);
         int var41 = (int)var9;
         KnifeSounds3.metric("drawn");
         return true;
      } else {
         return false;
      }
   }

   static Matrix4f sized(int var0, Matrix4f var1, float var2, Matrix4f var3) {
      var3.set(var1);
      if (Math.abs(var2 - 1.0F) > 1.0E-4F) {
         Vector3f var4 = KnifeSignature2.grip(var0);
         var3.translate(var4).scale(var2).translate(-var4.x, -var4.y, -var4.z);
      }

      return var3;
   }

   private static void B(class_4587 var0, int var1, float var2) {
      float var3 = class_3532.method_15355(var2);
      var0.method_46416(
         (float)var1 * -0.4F * class_3532.method_15374((double)(var3 * (float) Math.PI)),
         0.2F * class_3532.method_15374((double)(var3 * (float) (Math.PI * 2))),
         -0.2F * class_3532.method_15374((double)(var2 * (float) Math.PI))
      );
      float var4 = class_3532.method_15374((double)(var2 * var2 * (float) Math.PI));
      float var5 = class_3532.method_15374((double)(var3 * (float) Math.PI));
      var0.method_22907(class_7833.field_40716.rotationDegrees((float)var1 * (45.0F - 20.0F * var4)));
      var0.method_22907(class_7833.field_40718.rotationDegrees((float)var1 * -20.0F * var5));
      var0.method_22907(class_7833.field_40714.rotationDegrees(-80.0F * var5));
      var0.method_22907(class_7833.field_40716.rotationDegrees((float)var1 * -45.0F));
   }

   static void submit(
      KnifeModels.Model var0, class_2960 var1, float var2, float var3, class_4587 var4, class_11659 var5, int var6, int var7, boolean var8, Quaternionfc var9
   ) {
      long var10 = 25958871293785L;
      long var12 = var10 ^ 130181494673461L;
      b(var0, var1, var2, var3, var4, var12, var5, var6, var7, var8, var9, true);
   }

   private static void b(
      KnifeModels.Model var0,
      class_2960 var1,
      float var2,
      float var3,
      class_4587 var4,
      long var5,
      class_11659 var7,
      int var8,
      int var9,
      boolean var10,
      Quaternionfc var11,
      boolean var12
   ) {
      long var13 = var5 ^ 135003058071191L;
      boolean var15 = false;
      Vector3f var16 = var11 == null ? N : var11.transform(new Vector3f(N));
      KnifeModels.Model var10000 = var0;
      boolean var10001 = false;
      if (var5 > 1L) {
         if (true) {
            label57: {
               g(var13, var0.blade(), var1, var4, var7, var8, var9, var10, var16);
               boolean var17 = var12;
               if (var5 >= 1L) {
                  if (var12) {
                     break label57;
                  }

                  var17 = false;
               }

               MixinListener_YH.sweeps(var17);
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var5 >= 1L) {
         if (!var10001) {
            label45: {
               KnifeHelper_V var18 = var10000.handleA();
               if (var5 > 0L) {
                  if (var18 == null) {
                     break label45;
                  }

                  var4.method_22903();
                  var4.method_34425(KnifeModels.hinge(new Matrix4f(), -1, var2));
                  var18 = var0.handleA();
               }

               g(var13, var18, var1, var4, var7, var8, var9, var10, var16);
               var4.method_22909();
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      label37: {
         if (!var10001) {
            if (var10000.handleB() == null) {
               break label37;
            }

            var4.method_22903();
            var4.method_34425(KnifeModels.hinge(new Matrix4f(), 1, var3));
            var10000 = var0;
         }

         g(var13, var10000.handleB(), var1, var4, var7, var8, var9, var10, var16);
         var4.method_22909();
      }

      if (!var12) {
         MixinListener_YH.sweeps(true);
      }
   }

   private static void g(long var0, KnifeHelper_V var2, class_2960 var3, class_4587 var4, class_11659 var5, int var6, int var7, boolean var8, Vector3f var9) {
      long var10 = var0 ^ 26301677056335L;
      boolean var12 = false;
      var5.method_73483(var4, class_12249.method_75982(var3), new KnifeKnifeDrawn.u(var2, var6, var7, var9));
      if (var8) {
         var5.method_73483(var4, class_12249.method_75997(), (var4x, var5x) -> {
            long var10001 = var10 ^ 119186132326874L;
            int var6x = (int)((var10 ^ 119186132326874L) >>> 48);
            int var7x = (int)((var10 ^ 119186132326874L) << 16 >>> 48);
            int var8x = (int)(var10001 << 32 >>> 32);
            Z(var2, (char)var6x, var4x, var5x, var6, (short)var7x, var8x);
         });
      }
   }

   private static void Z(KnifeHelper_V var0, char var1, class_4665 var2, class_4588 var3, int var4, short var5, int var6) {
      boolean var9 = false;
      int[] var10 = var2.method_23761().determinant3x3() < 0.0F ? j : W;
      int var11 = 0;

      while (var11 < var0.vertexCount()) {
         int[] var12 = var10;
         int var13 = var10.length;
         int var14 = 0;

         boolean var10000;
         while (true) {
            if (var14 < var13) {
               int var15 = var12[var14];
               var10000 = false;
               if (var5 <= 0) {
                  break;
               }

               KnifeHelper_V.i var16 = var0.B[var11 + var15];
               var3.method_56824(var2, var16.x(), var16.y(), var16.z())
                  .method_39415(-1)
                  .method_22913((var16.x() + var16.z() * 0.5F) * 4.0F, var16.y() * 4.0F)
                  .method_22922(class_4608.field_21444)
                  .method_60803(var4)
                  .method_60831(var2, var16.nx(), var16.ny(), var16.nz());
               if (true) {
                  var14++;
                  continue;
               }
            } else if (var6 > 0) {
               var11 += 3;
            }

            var10000 = false;
            break;
         }

         if (var10000) {
            break;
         }
      }
   }
   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "?:\u000bõ\u001a8\u009fÚÄ\u0093Ì\u000bkd\u0081>KAµõ\u0081vd";
      int var4 = "?:\u000bõ\u001a8\u009fÚÄ\u0093Ì\u000bkd\u0081>KAµõ\u0081vd".length();
      char var1 = 11;
      int var8 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var8, var8 + var1);
         int var10001 = -1;

         while (true) {
            char[] var20;
            label47: {
               char[] var11 = var10000.toCharArray();
               int var10003 = var11.length;
               int var6 = 0;
               var20 = var11;
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 20;
                     case 1 -> 121;
                     case 2 -> 1;
                     case 3 -> 88;
                     case 4 -> 122;
                     case 5 -> 120;
                     default -> 62;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var28 = var20;
                     var10004 = var6;
                  }
               }
            }

            String var35 = new String(var20).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[4];
                     W = new int[]{0, 1, 2, 2};
                     j = new int[]{2, 1, 0, 0};
                     N = new Vector3f(-0.29F, 0.52F, 0.8F).normalize();
                     H = new KnifeDraw2.Inner_w();
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "\u0099@94^\u0005\u00ad\u0082¿l\u008e";
                  var4 = "\u0099@94^\u0005\u00ad\u0082¿l\u008e".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   private static record u(KnifeHelper_V U, int H, int h, Vector3f b) implements dev.purxiy.core.render.RenderListener_H {
      public void render(class_4665 var1, class_4588 var2) {
         Vector3f var3 = new Vector3f();
         Vector3f var4 = new Vector3f();
         int[] var5 = var1.method_23761().determinant3x3() < 0.0F ? KnifeKnifeDrawn.j : KnifeKnifeDrawn.W;

         for (int var6 = 0; var6 < this.U.vertexCount(); var6 += 3) {
            for (int var10 : var5) {
               KnifeHelper_V.i var11 = this.U.B[var6 + var10];
               var1.method_56821(var4.set(var11.nx(), var11.ny(), var11.nz()), var3);
               float var12 = (float)Math.pow((double)Math.max(0.0F, Math.abs(var3.dot(this.b))), 36.0) * var11.metal() * 0.42F;
               int var13 = var11.color();
               int var14 = Math.min(255, (var13 >> 16 & 0xFF) + (int)(var12 * 225.0F));
               int var15 = Math.min(255, (var13 >> 8 & 0xFF) + (int)(var12 * 238.0F));
               int var16 = Math.min(255, (var13 & 0xFF) + (int)(var12 * 255.0F));
               var2.method_56824(var1, var11.x(), var11.y(), var11.z())
                  .method_1336(var14, var15, var16, 255)
                  .method_22913(var11.u(), var11.v())
                  .method_22922(this.h)
                  .method_60803(this.H)
                  .method_60831(var1, var11.nx(), var11.ny(), var11.nz());
            }
         }
      }

      public KnifeHelper_V mesh() {
         return this.U;
      }

      public int light() {
         return this.H;
      }

      public int overlay() {
         return this.h;
      }

      public Vector3f sheen() {
         return this.b;
      }
   }
}
