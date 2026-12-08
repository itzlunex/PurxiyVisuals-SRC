package dev.purxiy.features.mount;

import dev.purxiy.loader.api.ModuleContext;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10034;
import net.minecraft.class_10055;
import net.minecraft.class_10185;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_572;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public final class MountDrawn {
   static MountModule K;
   static ModuleContext g;
   private static int y;
   private static int p;
   private static int a;
   private static final String[] b;
   private static final String[] c;

   private MountDrawn() {
   }

   public static void cameraPosition(class_1297 var0, boolean var1, float var2, double[] var3) {
      float[] var4 = MountSounds2.devCamera();
      if (var4 != null && var0 == class_310.method_1551().field_1724 && MountSounds2.visible()) {
         class_243 var9 = dev.purxiy.features.mount.MountPipeline.worldPoint(var4[0], var4[1], var4[2], var2);
         var3[0] = var9.field_1352;
         var3[1] = var9.field_1351;
         var3[2] = var9.field_1350;
      } else if (!var1 && var0 == class_310.method_1551().field_1724 && dev.purxiy.features.mount.MountPipeline.cockpitActive()) {
         class_243 var8 = dev.purxiy.features.mount.MountPipeline.cockpitPosition(var2);
         var3[0] = var8.field_1352;
         var3[1] = var8.field_1351;
         var3[2] = var8.field_1350;
      } else if (!var1 && var0 == class_310.method_1551().field_1724 && MountSounds2.visible() && !MountSounds2.mounted() && MountSounds2.boarding(var2) > 0.0F) {
         class_243 var7 = dev.purxiy.features.mount.MountPipeline.seatEye(var2);
         float var6 = MountSounds2.boarding(var2);
         var3[0] += (var7.field_1352 - var3[0]) * (double)var6;
         var3[1] += (var7.field_1351 - var3[1]) * (double)var6;
         var3[2] += (var7.field_1350 - var3[2]) * (double)var6;
      } else if (var1 && var0 == class_310.method_1551().field_1724 && MountSounds2.visible() && (MountSounds2.mounted() || MountSounds2.boarding(var2) > 0.0F)) {
         class_243 var5 = dev.purxiy.features.mount.MountPipeline.cameraOffset(var2);
         var3[0] += var5.field_1352;
         var3[1] += var5.field_1351;
         var3[2] += var5.field_1350;
      }
   }

   public static void cameraRotation(class_1297 var0, float var1, float[] var2) {
      float[] var3 = MountSounds2.devCamera();
      if (var3 != null && var0 == class_310.method_1551().field_1724 && MountSounds2.visible()) {
         class_243 var4 = dev.purxiy.features.mount.MountPipeline.worldPoint(var3[0], var3[1], var3[2], var1);
         class_243 var5 = dev.purxiy.features.mount.MountPipeline.worldPoint(var3[3], var3[4], var3[5], var1).method_1020(var4);
         var2[0] = (float)Math.toDegrees(Math.atan2(-var5.field_1352, var5.field_1350));
         var2[1] = (float)Math.toDegrees(-Math.atan2(var5.field_1351, var5.method_37267()));
      } else if (var0 == class_310.method_1551().field_1724 && MountSounds2.mounted()) {
         var2[0] += MountSounds2.cameraYawOffset(var1);
      }
   }

   public static float cameraDistance(class_1297 var0, boolean var1, float var2, float var3) {
      if (var1 && var0 == class_310.method_1551().field_1724 && MountSounds2.visible()) {
         float var4 = MountSounds2.boarding(var2);
         float var5 = Math.max(var3, K.X.floatValue() * MountSounds2.spec().cameraScale());
         return var3 + (var5 - var3) * var4;
      } else {
         return var3;
      }
   }

   public static void avatarState(class_11890 var0, class_10055 var1, float var2) {
      if (dev.purxiy.features.mount.MountPipeline.isRider(var1)) {
         float var3 = MountSounds2.boarding(var2);
         float var4 = var1.field_53446 + var1.field_53447;
         if (MountSounds2.mounted()) {
            var4 += MountSounds2.cameraYawOffset(var2);
         }

         var1.field_53446 = class_3532.method_17821(var3, var1.field_53446, MountSounds2.yaw(var2));
         var1.field_53447 = Math.clamp(class_3532.method_15393(var4 - var1.field_53446), -80.0F, 80.0F);
         var1.field_53451 *= 1.0F - var3;
         var1.field_53410 = false;
      }
   }

   public static class_243 avatarOffset(class_10055 var0, class_243 var1) {
      return dev.purxiy.features.mount.MountPipeline.isRider(var0)
         ? var1.method_1019(dev.purxiy.features.mount.MountPipeline.riderOffset(dev.purxiy.features.mount.MountPipeline.partialTick()))
         : var1;
   }

   public static void avatarAttitude(class_10055 var0, class_4587 var1) {
      if (dev.purxiy.features.mount.MountPipeline.isRider(var0)) {
         float var2 = dev.purxiy.features.mount.MountPipeline.partialTick();
         float var3 = MountSounds2.boarding(var2);
         float var4 = 0.70406246F;
         var1.method_46416(0.0F, var4, 0.0F);
         var1.method_22907(
            class_7833.field_40714.rotation(-dev.purxiy.features.mount.MountPipeline.riderPitch(var2) * var3 + dev.purxiy.features.mount.MountPipeline.riderForward() * var3)
         );
         var1.method_22907(class_7833.field_40718.rotation(-dev.purxiy.features.mount.MountPipeline.riderBank(var2) * var3));
         float var5 = 1.0F + (MountSounds2.spec().riderScale() - 1.0F) * var3;
         var1.method_22905(var5, var5, var5);
         var1.method_46416(0.0F, -var4, 0.0F);
      }
   }

   public static void humanoid(class_572<?> var0, class_10034 var1) {
      if (var1 instanceof class_10055 var2 && dev.purxiy.features.mount.MountPipeline.isRider(var2)) {
         float var3 = dev.purxiy.features.mount.MountPipeline.partialTick();
         float var4 = MountSounds2.boarding(var3);
         MountVehicles.w var5 = MountSounds2.spec();
         boolean var6 = var5.bike();
         boolean var7 = var5.kind() == MountVehicles.k.g;
         boolean var8 = var5.kind() == MountVehicles.k.Y;
         float var9 = var7 ? MountSounds2.crank(var3) : 0.0F;
         float var10 = var7 ? (float)Math.sin((double)var9) * 0.42F : 0.0F;
         float var11 = var7 ? -((float)Math.sin((double)var9)) * 0.42F : 0.0F;
         float var12 = var7 ? 0.28F : (var6 ? 0.22F : (var8 ? 0.26F : 0.08F));
         float var13 = var7 ? -1.05F : (var6 ? -1.1F : (var8 ? -1.05F : -1.3F));
         var0.field_3392.field_3654 = class_3532.method_16439(var4, var0.field_3392.field_3654, var13 + var10);
         var0.field_3397.field_3654 = class_3532.method_16439(var4, var0.field_3397.field_3654, var13 + var11);
         var0.field_3392.field_3675 = class_3532.method_16439(var4, var0.field_3392.field_3675, var12);
         var0.field_3397.field_3675 = class_3532.method_16439(var4, var0.field_3397.field_3675, -var12);
         var0.field_3392.field_3674 = class_3532.method_16439(var4, var0.field_3392.field_3674, 0.04F);
         var0.field_3397.field_3674 = class_3532.method_16439(var4, var0.field_3397.field_3674, -0.04F);
         if (!var1.field_53414 && var1.field_63604 <= 0.0F) {
            float var14 = var5.reach();
            float var15 = MountSounds2.steering() * (var6 ? 0.16F : 0.12F);
            var0.field_3401.field_3654 = class_3532.method_16439(var4, var0.field_3401.field_3654, var14 + var15);
            var0.field_27433.field_3654 = class_3532.method_16439(var4, var0.field_27433.field_3654, var14 - var15);
            var0.field_3401.field_3675 = class_3532.method_16439(var4, var0.field_3401.field_3675, var6 ? 0.1F : -0.18F);
            var0.field_27433.field_3675 = class_3532.method_16439(var4, var0.field_27433.field_3675, var6 ? -0.1F : 0.18F);
            var0.field_3401.field_3674 = class_3532.method_16439(var4, var0.field_3401.field_3674, 0.02F);
            var0.field_27433.field_3674 = class_3532.method_16439(var4, var0.field_27433.field_3674, -0.02F);
         }

         return;
      }
   }

   public static class_238 bounds(class_1297 var0, class_238 var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 == var2.field_1724 && var2.field_1724 != null && MountSounds2.visible()) {
         float var3 = dev.purxiy.features.mount.MountPipeline.partialTick();
         if (!MountSounds2.mounted() && MountSounds2.boarding(var3) <= 0.0F) {
            return var1;
         } else {
            class_243 var4 = dev.purxiy.features.mount.MountPipeline.riderOffset(var3);
            class_238 var5 = var1.method_997(var4).method_1014(0.8 * (double)var2.field_1724.method_55693());
            return var1.method_991(var5);
         }
      } else {
         return var1;
      }
   }

   public static class_241 drivingInput(class_241 var0) {
      return MountSounds2.driving() ? MountSounds2.drivingInput(var0) : var0;
   }

   public static class_241 moveInput(class_310 var0, class_241 var1, class_10185 var2) {
      if (!MountSounds2.driving()) {
         return var1;
      } else if (!MountSounds2.controlsAvailable(var0)) {
         return class_241.field_1340;
      } else if (MountSounds2.entering()) {
         return new class_241(0.0F, 1.0F);
      } else {
         float var3 = MountSounds2.inputScale();
         if (!Float.isFinite(var3)) {
            var3 = 0.0F;
         }

         var3 = Math.clamp(var3, 0.0F, 1.0F);
         return new class_241(0.0F, (float)((var2.comp_3159() ? 1 : 0) - (var2.comp_3160() ? 1 : 0)) * var3);
      }
   }

   public static class_10185 keyInput(class_310 var0, class_10185 var1) {
      if (!MountSounds2.driving() || !MountSounds2.controlsAvailable(var0)) {
         return var1;
      } else {
         return MountSounds2.entering()
            ? new class_10185(false, false, false, false, false, false, false)
            : new class_10185(
               var1.comp_3159(), var1.comp_3160(), false, false, var1.comp_3163() || MountSounds2.wantsHop(), var1.comp_3164(), var1.comp_3165() || var1.comp_3159()
            );
      }
   }

   public static void worldStart(class_4184 var0, Matrix4f var1, Matrix4f var2) {
      dev.purxiy.features.mount.MountPipeline.beginWorld();
      MountISO885912.beginFrame(var0, var1, var2);
      if (!MountPerformance.capturing()) {
         dev.purxiy.features.mount.MountPipeline.frameMatrices(var1, var2);
      }
   }

   public static void worldEnd() {
      dev.purxiy.features.mount.MountPipeline.endWorld();
   }

   public static boolean cockpit() {
      return dev.purxiy.features.mount.MountPipeline.cockpitActive();
   }

   public static boolean capturing() {
      return MountPerformance.capturing();
   }

   public static boolean applies(class_1297 var0) {
      return MountHelper_X.applies(var0);
   }

   public static class_243 view(class_1297 var0) {
      return MountHelper_X.view(var0);
   }

   public static class_243 eye(class_1297 var0, class_243 var1) {
      return MountHelper_X.eye(var0, var1);
   }

   public static class_239 pick(class_1297 var0, float var1, Supplier<class_239> var2) {
      return MountHelper_X.pick(var0, var1, var2);
   }

   public static boolean inClosedCabin(class_10055 var0) {
      return dev.purxiy.features.mount.MountPipeline.inClosedCabin(var0);
   }

   public static void render(WorldRenderContext var0) {
      dev.purxiy.features.mount.MountPipeline.render(var0);
   }

   public static void renderSheets() {
      dev.purxiy.features.mount.MountPipeline.renderSheets();
   }

   public static float fov(float var0) {
      return MountHelper_Q.fov(var0);
   }

   public static double mouseScale() {
      return MountHelper_Q.mouseScale();
   }

   public static boolean touchAttack() {
      return MountHelper_QN.attack();
   }

   public static boolean touchUse() {
      return MountHelper_QN.use();
   }

   public static boolean blockAttackHold() {
      return MountHelper_QN.blockAttackHold();
   }

   public static void keyState(class_304 var0, boolean var1) {
      MountHelper_QN.keyState(var0, var1);
   }

   public static boolean skipSecondaryFrame() {
      return dev.purxiy.features.mount.MountHelper_Y.skipSecondaryFrame();
   }

   public static void mainFrame(Args var0) {
      dev.purxiy.features.mount.MountHelper_Y.mainFrame(var0);
   }

   static void drawn(boolean var0) {
      if (g != null) {
         g.metric("drawn", (double)(++y));
         if (var0) {
            g.metric("world_drawn", (double)(++p));
         }
      }
   }

   static void drawFailed() {
      if (g != null) {
         g.metric("draw_failures", (double)(++a));
      }
   }
   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "çå\u0099\u0097&\u000b\u000b\u0015f,¢\u0098Ö\u0010V¥\u0089\r\u0083ñ\u0015\u0015\u0086þ\u000bÙEæ[T\u0087";
      int var4 = "çå\u0099\u0097&\u000b\u000b\u0015f,¢\u0098Ö\u0010V¥\u0089\r\u0083ñ\u0015\u0015\u0086þ\u000bÙEæ[T\u0087".length();
      char var1 = 5;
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
                  case 0 -> 36;
                  case 1 -> 40;
                  case 2 -> 104;
                  case 3 -> 101;
                  case 4 -> 59;
                  case 5 -> 15;
                  default -> 105;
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
            b = var5;
            c = new String[3];
            break;
         }

         var1 = var2.charAt(var0);
      }
   }

}
