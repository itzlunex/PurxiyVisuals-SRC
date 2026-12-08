package dev.purxiy.features.mount;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

public final class MountPurxiyGarageShowroom {
   private static final MountISO885914 a;
   private static final MountISO88591 E;
   private static final MountPipeline3.v Z;
   private static class_6367 g;
   private static GpuBuffer P;
   private static ByteBuffer w;
   private static boolean S;
   private static String F;
   private static final String[] b;
   private static final String[] c;

   private MountPurxiyGarageShowroom() {
   }

   public static boolean ready(MountVehicles.w var0) {
      return MountPipeline3.acquire(var0.id()) != null;
   }

   public static void draw(
      dev.purxiy.gfx.GfxAlphaDepth var0, MountVehicles.w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      long var12 = 22021283697851L;
      long var14 = var12 ^ 95829737926934L;
      if (!(var8 <= 0.0F) && !(var9 <= 0.0F) && !(var5 <= 0.0F) && !(var0.alpha() <= 0.0F)) {
         MountPipeline3.Inner_k var16 = MountPipeline3.acquire(var1.id());
         if (var16 != null) {
            try {
               GpuDevice var17 = RenderSystem.getDevice();
               float var18 = (float)Math.hypot((double)var0.transform().m00(), (double)var0.transform().m01());
               float var19 = (float)Math.hypot((double)var0.transform().m10(), (double)var0.transform().m11());
               float var20 = (float)Math.min(4096, var17.getMaxTextureSize());
               float var21 = Math.min(Math.max(0.5F, 2.0F * var0.pixelScale() * Math.max(var18, var19)), Math.min(var20 / var8, var20 / var9));
               int var22 = Math.max(1, Math.round(var8 * var21));
               int var23 = Math.max(1, Math.round(var9 * var21));
               if (g == null) {
                  int var33 = 986432820 - (char)-2961;
                  int var34 = -986432820 - -((char)-5768);
                  g = new class_6367("Purxiy garage showroom", var22, var23, true);
               } else if (g.field_1482 != var22 || g.field_1481 != var23) {
                  g.method_1234(var22, var23);
               }

               if (P == null) {
                  P = var17.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                     int var10001x = -599120970 + -27959;
                     int var10002x = (int)var14;
                     return "Purxiy garage camera";
                  }), 136, 128L);
                  w = MemoryUtil.memAlloc(128);
               }

               if (!S) {
                  a.studio();
                  S = true;
               }

               E.P = 0.0F;
               E.s = E.u = E.W = E.B = E.j = E.E = E.r = E.l = 0.0F;
               E.v = var11;
               E.G = var11 * (float)Math.toRadians((double)var1.turnAngle());
               E.H = var10;

               for (int var24 = 0; var24 < 4; var24++) {
                  E.p[var24] = var10;
                  E.L[var24] = 0.0F;
               }

               E.compute(new Matrix4f(), var1);
               float var32 = 0.24F;
               float var25 = (float)Math.sqrt((double)(1.0F - var32 * var32));
               Matrix4f var26 = new Matrix4f()
                  .translation(0.0F, 0.0F, -9.0F)
                  .rotateX((float)Math.asin((double)var32))
                  .rotateY(var6)
                  .translate(0.0F, -var7, 0.0F);
               float var27 = var8 / var9;
               float var28 = var9 / 2.0F / var5;
               Matrix4f var29 = new Matrix4f().ortho(-var28 * var27, var28 * var27, -var28, var28, 1.0F, 18.0F);
               CommandEncoder var30 = var17.createCommandEncoder();
               var30.writeToBuffer(P.slice(), Std140Builder.intoBuffer(w.clear()).putMat4f(var26).putMat4f(var29).get());
               MountPipeline3.linear(var2, Z.h);
               Z.Q = 0.55F;
               Z.u = 0.72F;
               Z.T.set(-0.45F, 0.78F, 0.44F).normalize();
               Z.z = 1.0F;
               MountPipeline3.linear(dev.purxiy.ui.theme.ThemeUniforms.tint(-3558145), Z.V);
               Z.b.set(0.55F, 0.52F, 0.62F);
               Z.Y.set(0.42F, 0.38F, 0.55F);
               Z.N = 1.0F;
               Z.l = 0.0F;
               Z.y = 0.0F;
               Z.S = 1.0F;
               Z.q = 0.0F;
               Z.j = 0.55F;
               Z.m = Z.C = Z.a = Z.f = Z.F = 0.0F;
               Z.W = 1.0F / (float)var22;
               Z.c = 1.0F / (float)var23;
               Z.I = 0.0F;
               MountPipeline3.draw(var16, E.A, Z, a, g.method_71639(), g.method_71640(), null, null, P);
               var0.image(
                  g.method_71639(),
                  RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                  true,
                  var3 - var8 / 2.0F,
                  var4 - var9 / 2.0F,
                  var8,
                  var9,
                  0.0F,
                  1.0F,
                  1.0F,
                  0.0F,
                  0.0F,
                  -1
               );
               F = null;
            } catch (RuntimeException var31) {
               MountDrawn.drawFailed();
               if (!var31.toString().equals(F)) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy garage preview could not render", var31);
               }

               F = var31.toString();
            }
         }
      }
   }

   public static class_6367 portrait(MountVehicles.w var0, int var1, int var2) {
      long var3 = 62045873082270L;
      long var5 = var3 ^ 94894911044462L;
      MountPipeline3.Inner_k var7 = MountPipeline3.acquire(var0.id());
      if (var7 == null) {
         return null;
      } else {
         GpuDevice var8 = RenderSystem.getDevice();
         class_6367 var9 = new class_6367("Purxiy garage portrait", var1, var2, true);
         if (P == null) {
            P = var8.createBuffer(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
               int var10002x = (int)var5;
               return "Purxiy garage camera";
            }), 136, 128L);
            w = MemoryUtil.memAlloc(128);
         }

         if (!S) {
            a.studio();
            S = true;
         }

         E.P = 0.0F;
         E.s = E.u = E.W = E.B = E.j = E.E = E.r = E.l = 0.0F;
         E.v = 0.35F;
         E.G = 0.25F;
         E.H = 0.0F;

         for (int var10 = 0; var10 < 4; var10++) {
            E.p[var10] = 0.0F;
            E.L[var10] = 0.0F;
         }

         E.compute(new Matrix4f(), var0);
         float var20 = 0.17F;
         float var11 = var0.hi().z - var0.lo().z;
         float var12 = var0.hi().y;
         float var13 = Math.max(var11 * 0.32F, var12 * 0.6F);
         float var14 = var12 * 0.46F;
         Matrix4f var15 = new Matrix4f()
            .translation(0.0F, 0.0F, -9.0F)
            .rotateX((float)Math.asin((double)var20))
            .rotateY(0.72F)
            .translate(0.0F, -var14, -(var0.hi().z + var0.lo().z) * 0.5F);
         float var16 = (float)var1 / (float)var2;
         Matrix4f var17 = new Matrix4f().ortho(-var13 * var16, var13 * var16, -var13, var13, 1.0F, 18.0F);
         CommandEncoder var18 = var8.createCommandEncoder();
         var18.writeToBuffer(P.slice(), Std140Builder.intoBuffer(w.clear()).putMat4f(var15).putMat4f(var17).get());
         MountVehicles.m var19 = var0.paints().getFirst();
         MountPipeline3.linear(var19.color(), Z.h);
         Z.Q = 0.55F;
         Z.u = 0.72F;
         Z.T.set(-0.45F, 0.78F, 0.44F).normalize();
         Z.z = 1.0F;
         Z.V.set(1.0F, 0.96F, 0.92F);
         Z.b.set(0.55F, 0.52F, 0.62F);
         Z.Y.set(0.42F, 0.38F, 0.55F);
         Z.N = 1.0F;
         Z.l = 0.0F;
         Z.y = 0.0F;
         Z.S = 1.0F;
         Z.q = 0.0F;
         Z.j = 0.55F;
         Z.m = Z.C = Z.a = Z.f = Z.F = 0.0F;
         Z.W = 1.0F / (float)var1;
         Z.c = 1.0F / (float)var2;
         Z.I = 0.0F;
         Z.v = 0.0F;
         MountPipeline3.draw(var7, E.A, Z, a, var9.method_71639(), var9.method_71640(), null, null, P);
         return var9;
      }
   }

   public static void close() {
      if (g != null) {
         g.method_1238();
      }

      g = null;
      if (P != null) {
         P.close();
      }

      P = null;
      if (w != null) {
         MemoryUtil.memFree(w);
      }

      w = null;
      a.close();
      S = false;
      F = null;
   }
   static {
      String[] var5 = new String[5];
      int var3 = 0;
      String var2 = "åä¿ í3C\u001bz±ü\"\u009eu%µý;\u0000¸É´&Ó\u0013y^5ìXà\u0019Î\u0090Í\u0013\u0088\u0097\u0010Â×·\u000e_dFì-<3Ü¬\u0087iÍêÑ\u0095Û#Ê\u0014Ü\u000f\u0098Ý\t\u009cßîé\u000f\u008eõÐ\u008füãÖË'ø";
      int var4 = "åä¿ í3C\u001bz±ü\"\u009eu%µý;\u0000¸É´&Ó\u0013y^5ìXà\u0019Î\u0090Í\u0013\u0088\u0097\u0010Â×·\u000e_dFì-<3Ü¬\u0087iÍêÑ\u0095Û#Ê\u0014Ü\u000f\u0098Ý\t\u009cßîé\u000f\u008eõÐ\u008füãÖË'ø"
         .length();
      char var1 = 22;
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
                     case 0 -> 9;
                     case 1 -> 60;
                     case 2 -> 10;
                     case 3 -> 24;
                     case 4 -> 14;
                     case 5 -> 42;
                     default -> 91;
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
                     b = var5;
                     c = new String[5];
                     a = new MountISO885914();
                     E = new MountISO88591();
                     Z = new MountPipeline3.v();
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

                  var2 = "b\u009dO\u008fóÖ\u0080§\u0002&óÐ\u007f+\twhYðª\u0016±Ø5'¼Ãi\u0005?rTZ\u008bz\u0084S·\u0003÷Ò1/";
                  var4 = "b\u009dO\u008fóÖ\u0080§\u0002&óÐ\u007f+\twhYðª\u0016±Ø5'¼Ãi\u0005?rTZ\u008bz\u0084S·\u0003÷Ò1/".length();
                  var1 = 20;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
