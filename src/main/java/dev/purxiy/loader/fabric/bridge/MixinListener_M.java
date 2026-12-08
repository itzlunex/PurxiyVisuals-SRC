package dev.purxiy.loader.fabric.bridge;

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
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_572;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public final class MixinListener_M {
   private static final MixinListener_Y1.x<MixinListener_M.z> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_M.z handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static void cameraPosition(class_1297 entity, boolean detached, float delta, double[] coordinates) {
      listeners.invoke(handler -> {
         handler.cameraPosition(entity, detached, delta, coordinates);
         return null;
      }, null);
   }

   public static void cameraRotation(class_1297 entity, float delta, float[] rotation) {
      listeners.invoke(handler -> {
         handler.cameraRotation(entity, delta, rotation);
         return null;
      }, null);
   }

   public static float cameraDistance(class_1297 entity, boolean detached, float delta, float original) {
      return listeners.invoke(handler -> handler.cameraDistance(entity, detached, delta, original), original);
   }

   public static void avatarState(class_11890 avatar, class_10055 state, float partialTick) {
      listeners.invoke(handler -> {
         handler.avatarState(avatar, state, partialTick);
         return null;
      }, null);
   }

   public static class_243 avatarOffset(class_10055 state, class_243 original) {
      return listeners.invoke(handler -> handler.avatarOffset(state, original), original);
   }

   public static void avatarAttitude(class_10055 state, class_4587 poses) {
      listeners.invoke(handler -> {
         handler.avatarAttitude(state, poses);
         return null;
      }, null);
   }

   public static void humanoid(class_572<?> model, class_10034 state) {
      listeners.invoke(handler -> {
         handler.humanoid(model, state);
         return null;
      }, null);
   }

   public static class_238 bounds(class_1297 entity, class_238 original) {
      return listeners.invoke(handler -> handler.bounds(entity, original), original);
   }

   public static class_241 drivingInput(class_241 original) {
      return listeners.invoke(handler -> handler.drivingInput(original), original);
   }

   public static class_241 moveInput(class_310 mc, class_241 original, class_10185 keys) {
      return listeners.invoke(handler -> handler.moveInput(mc, original, keys), original);
   }

   public static class_10185 keyInput(class_310 mc, class_10185 original) {
      return listeners.invoke(handler -> handler.keyInput(mc, original), original);
   }

   public static void worldStart(class_4184 camera, Matrix4f view, Matrix4f projection) {
      listeners.invoke(handler -> {
         handler.worldStart(camera, view, projection);
         return null;
      }, null);
   }

   public static void worldEnd() {
      listeners.invoke(handler -> {
         handler.worldEnd();
         return null;
      }, null);
   }

   public static boolean cockpit() {
      return listeners.invoke(handler -> handler.cockpit(), false);
   }

   public static boolean capturing() {
      return listeners.invoke(handler -> handler.capturing(), false);
   }

   public static boolean applies(class_1297 entity) {
      return listeners.invoke(handler -> handler.applies(entity), false);
   }

   public static class_243 view(class_1297 entity) {
      return listeners.invoke(handler -> handler.view(entity), null);
   }

   public static class_243 eye(class_1297 entity, class_243 original) {
      return listeners.invoke(handler -> handler.eye(entity, original), original);
   }

   public static class_239 pick(class_1297 camera, float delta, Supplier<class_239> vanilla) {
      return listeners.invoke(handler -> handler.pick(camera, delta, vanilla), vanilla.get());
   }

   public static boolean inClosedCabin(class_10055 state) {
      return listeners.invoke(handler -> handler.inClosedCabin(state), false);
   }

   public static void render(WorldRenderContext context) {
      listeners.invoke(handler -> {
         handler.render(context);
         return null;
      }, null);
   }

   public static void renderSheets() {
      listeners.invoke(handler -> {
         handler.renderSheets();
         return null;
      }, null);
   }

   public static float fov(float original) {
      return listeners.invoke(handler -> handler.fov(original), original);
   }

   public static double mouseScale() {
      return listeners.invoke(handler -> handler.mouseScale(), 1.0);
   }

   public static boolean touchAttack() {
      return listeners.invoke(handler -> handler.touchAttack(), false);
   }

   public static boolean touchUse() {
      return listeners.invoke(handler -> handler.touchUse(), false);
   }

   public static boolean blockAttackHold() {
      return listeners.invoke(handler -> handler.blockAttackHold(), false);
   }

   public static void keyState(class_304 key, boolean down) {
      listeners.invoke(handler -> {
         handler.keyState(key, down);
         return null;
      }, null);
   }

   public static boolean skipSecondaryFrame() {
      return listeners.invoke(handler -> handler.skipSecondaryFrame(), false);
   }

   public static void mainFrame(Args args) {
      listeners.invoke(handler -> {
         handler.mainFrame(args);
         return null;
      }, null);
   }

   public interface z {
      void cameraPosition(class_1297 var1, boolean var2, float var3, double[] var4);

      void cameraRotation(class_1297 var1, float var2, float[] var3);

      float cameraDistance(class_1297 var1, boolean var2, float var3, float var4);

      void avatarState(class_11890 var1, class_10055 var2, float var3);

      class_243 avatarOffset(class_10055 var1, class_243 var2);

      void avatarAttitude(class_10055 var1, class_4587 var2);

      void humanoid(class_572<?> var1, class_10034 var2);

      class_238 bounds(class_1297 var1, class_238 var2);

      class_241 drivingInput(class_241 var1);

      class_241 moveInput(class_310 var1, class_241 var2, class_10185 var3);

      class_10185 keyInput(class_310 var1, class_10185 var2);

      void worldStart(class_4184 var1, Matrix4f var2, Matrix4f var3);

      void worldEnd();

      boolean cockpit();

      boolean capturing();

      boolean applies(class_1297 var1);

      class_243 view(class_1297 var1);

      class_243 eye(class_1297 var1, class_243 var2);

      class_239 pick(class_1297 var1, float var2, Supplier<class_239> var3);

      boolean inClosedCabin(class_10055 var1);

      void render(WorldRenderContext var1);

      void renderSheets();

      float fov(float var1);

      double mouseScale();

      boolean touchAttack();

      boolean touchUse();

      boolean blockAttackHold();

      void keyState(class_304 var1, boolean var2);

      boolean skipSecondaryFrame();

      void mainFrame(Args var1);
   }
}
