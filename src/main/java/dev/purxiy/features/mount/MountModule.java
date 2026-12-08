package dev.purxiy.features.mount;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinSHA256;
import dev.purxiy.loader.fabric.bridge.MixinVisualAssetSizeLimit;
import dev.purxiy.loader.fabric.bridge.MixinListener_YX;
import dev.purxiy.loader.fabric.bridge.MixinOwnedSoundIdentity;
import java.util.List;
import java.util.Map;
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

public final class MountModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public final dev.purxiy.core.setting.ModeSetting u;
   public final dev.purxiy.core.setting.ModeSetting y;
   public final dev.purxiy.core.setting.ModeSetting B;
   public final dev.purxiy.core.setting.ColorSetting J;
   public final dev.purxiy.core.setting.ColorSetting r;
   public final dev.purxiy.core.setting.BooleanSetting V;
   public final dev.purxiy.core.setting.BooleanSetting b;
   public final dev.purxiy.core.setting.BooleanSetting q;
   public final dev.purxiy.core.setting.BooleanSetting L;
   public final dev.purxiy.core.setting.BooleanSetting c;
   public final dev.purxiy.core.setting.BooleanSetting d;
   public final dev.purxiy.core.setting.BooleanSetting x;
   public final dev.purxiy.core.setting.BooleanSetting S;
   public final dev.purxiy.core.setting.NumberSetting i;
   public final dev.purxiy.core.setting.NumberSetting X;
   public final dev.purxiy.core.setting.NumberSetting E;
   public final dev.purxiy.core.setting.IntSetting z;
   private static final String[] a;
   private static final String[] e;

   public MountModule() {
      super("mounts", "Purxiy Garage", "Real cars and bikes that follow your own movement", "car-front");
      this.setKey(82);
      this.z = this.add(new dev.purxiy.core.setting.IntSetting("board_key", "Board / leave key", "The key shown beside your ride", 86));
      this.section("Your collection");
      List var3 = MountVehicles.names();
      List var3Safe = var3.isEmpty() ? List.of("Porsche 911") : var3;
      dev.purxiy.core.setting.ModeSetting var10 = new dev.purxiy.core.setting.ModeSetting("style", "Ride", "Nine rides, each with its own sound and way of moving", (String)var3Safe.get(0), var3Safe);
      this.u = this.add(var10.renamed(Map.of("Roadster", "Porsche 911", "Star Horse", "Porsche 911", "Sky Manta", "Porsche 911")));
      this.section("Materials & details");
      this.S = this.bool("custom_finish", "Custom paint", "Pick your own colour beyond the collection's finishes", false);
      this.J = this.color("paint", "Paint", "The bodywork's colour", -4801344, false);
      this.J.visibleWhen(this.S::enabled);
      this.r = this.color("cabin_light", "Cabin light", "The soft light inside the cabin after dark", -5467164, false);
      this.V = this.bool("lights", "Lights", "Headlights come on in the dark; brakes, indicators and reverse lights work on their own", true);
      this.b = this.bool("particles", "Exhaust & effects", "Exhaust smoke and flames on a gear change", true);
      String[] var173 = new String[2];
      var173[0] = "Quality";
      var173[1] = "Performance";
      this.B = this.mode("quality", "Render quality", "Quality draws the ride at double resolution for perfectly smooth edges", "Quality", var173);
      this.section("Engine");
      this.x = this.bool("smooth_throttle", "Progressive throttle", "Rides pull away gently and build up to your normal walking and sprinting speed", true);
      this.E = this.number(
         "acceleration", "Take-off time", "Time holding W to reach full throttle after ignition", 2.0, 0.6, 4.0, 0.1, dev.purxiy.core.setting.NumberSetting.a.unit(" s")
      );
      this.E.visibleWhen(this.x::enabled);
      String[] var178 = new String[2];
      var178[0] = "Auto";
      var178[1] = "Manual";
      this.y = this.mode("gearbox", "Gearbox", "Automatic shifts or manual gears using the Controls-menu bindings", "Auto", var178);
      this.section("Riding");
      this.q = this.bool(
         "auto_camera", "First person on entry", "Get in and look out from the driver's seat; your previous view returns when you get out", true
      );
      this.X = this.number(
         "camera_distance", "Camera distance", "A wider view of your ride; respects walls", 6.0, 4.0, 8.0, 0.25, dev.purxiy.core.setting.NumberSetting.a.unit(" m")
      );
      this.L = this.bool("screen_focus", "Screen focus", "Look at the in-car screen and a wide field of view narrows so it reads easily", true);
      this.c = this.bool("hud", "Boarding prompt", "Your board key beside the parked ride, in the style of the HUD", true);
      this.d = this.bool("sounds", "Ride sounds", "Ignition, engine, gear changes and horn, different for every ride", true);
      this.i = this.number("volume", "Ride volume", "Follows Minecraft's master volume", 0.4, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.i.visibleWhen(this.d::enabled);
   }

   @Override
   public boolean keybindToggles() {
      return false;
   }

   @Override
   protected void onDisable() {
      MountSounds2.clear();
   }

   public void selectStyle(String var1) {
      if (!this.u.is(var1) && this.u.modes().contains(var1)) {
         this.u.set(var1);
         this.J.set(MountVehicles.get(var1).paints().getFirst().color());
      }
   }

   public boolean onKey(int var1, int var2) {
      if (var1 != -1 && var2 == 1 && MountSounds2.controlsAvailable(class_310.method_1551())) {
         if (!this.z.matches(var1) || var1 == this.key() && !MountSounds2.mounted() && !MountSounds2.canEnter()) {
            if (var1 == this.key()) {
               MountSounds2.keyAction();
               return true;
            } else {
               return false;
            }
         } else {
            MountSounds2.boardAction();
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 107705294769033L;
      long var4 = var2 ^ 133773876539745L;
      long var6 = var2 ^ 44398632886181L;
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.mount.MountHelper_U.open();
      var1.own(
         MixinSHA256.install(
            var1,
            List.of(
               "shaders/core/garage.fsh",
               "shaders/core/garage.vsh",
               "shaders/core/garage_composite.fsh",
               "shaders/core/garage_composite.vsh",
               "shaders/core/garage_decal.fsh",
               "shaders/core/porsche_surface.fsh",
               "shaders/core/porsche_surface.vsh"
            )
         )
      );
      String[] var12 = new String[82];
      var12[0] = "assets/purxiy/garage/c911.pgv";
      var12[1] = "assets/purxiy/garage/dracorus.pgv";
      var12[2] = "assets/purxiy/garage/gt4.pgv";
      var12[3] = "assets/purxiy/garage/kidsbike.pgv";
      var12[4] = "assets/purxiy/garage/m2.pgv";
      var12[5] = "assets/purxiy/garage/portrait/c911.png";
      var12[6] = "assets/purxiy/garage/portrait/dracorus.png";
      var12[7] = "assets/purxiy/garage/portrait/gt4.png";
      var12[8] = "assets/purxiy/garage/portrait/kidsbike.png";
      var12[9] = "assets/purxiy/garage/portrait/m2.png";
      var12[10] = "assets/purxiy/garage/portrait/quad.png";
      var12[11] = "assets/purxiy/garage/portrait/s1000rr.png";
      var12[12] = "assets/purxiy/garage/portrait/urus.png";
      var12[13] = "assets/purxiy/garage/portrait/veneno.png";
      var12[14] = "assets/purxiy/garage/quad.pgv";
      var12[15] = "assets/purxiy/garage/s1000rr.pgv";
      var12[16] = "assets/purxiy/garage/urus.pgv";
      var12[17] = "assets/purxiy/garage/vehicles.json";
      var12[18] = "assets/purxiy/garage/veneno.pgv";
      var12[19] = "assets/purxiy/sounds/mounts/bicycle_horn.ogg";
      var12[20] = "assets/purxiy/sounds/mounts/bicycle_idle.ogg";
      var12[21] = "assets/purxiy/sounds/mounts/bicycle_pedal.ogg";
      var12[22] = "assets/purxiy/sounds/mounts/bicycle_pop.ogg";
      var12[23] = "assets/purxiy/sounds/mounts/bicycle_roll.ogg";
      var12[24] = "assets/purxiy/sounds/mounts/bicycle_shift.ogg";
      var12[25] = "assets/purxiy/sounds/mounts/bicycle_start.ogg";
      var12[26] = "assets/purxiy/sounds/mounts/flat6_high.ogg";
      var12[27] = "assets/purxiy/sounds/mounts/flat6_horn.ogg";
      var12[28] = "assets/purxiy/sounds/mounts/flat6_idle.ogg";
      var12[29] = "assets/purxiy/sounds/mounts/flat6_low.ogg";
      var12[30] = "assets/purxiy/sounds/mounts/flat6_pop.ogg";
      var12[31] = "assets/purxiy/sounds/mounts/flat6_shift.ogg";
      var12[32] = "assets/purxiy/sounds/mounts/flat6_start.ogg";
      var12[33] = "assets/purxiy/sounds/mounts/flat6na_high.ogg";
      var12[34] = "assets/purxiy/sounds/mounts/flat6na_horn.ogg";
      var12[35] = "assets/purxiy/sounds/mounts/flat6na_idle.ogg";
      var12[36] = "assets/purxiy/sounds/mounts/flat6na_low.ogg";
      var12[37] = "assets/purxiy/sounds/mounts/flat6na_pop.ogg";
      var12[38] = "assets/purxiy/sounds/mounts/flat6na_shift.ogg";
      var12[39] = "assets/purxiy/sounds/mounts/flat6na_start.ogg";
      var12[40] = "assets/purxiy/sounds/mounts/i6turbo_high.ogg";
      var12[41] = "assets/purxiy/sounds/mounts/i6turbo_horn.ogg";
      var12[42] = "assets/purxiy/sounds/mounts/i6turbo_idle.ogg";
      var12[43] = "assets/purxiy/sounds/mounts/i6turbo_low.ogg";
      var12[44] = "assets/purxiy/sounds/mounts/i6turbo_pop.ogg";
      var12[45] = "assets/purxiy/sounds/mounts/i6turbo_shift.ogg";
      var12[46] = "assets/purxiy/sounds/mounts/i6turbo_start.ogg";
      var12[47] = "assets/purxiy/sounds/mounts/inline4_high.ogg";
      var12[48] = "assets/purxiy/sounds/mounts/inline4_horn.ogg";
      var12[49] = "assets/purxiy/sounds/mounts/inline4_idle.ogg";
      var12[50] = "assets/purxiy/sounds/mounts/inline4_low.ogg";
      var12[51] = "assets/purxiy/sounds/mounts/inline4_pop.ogg";
      var12[52] = "assets/purxiy/sounds/mounts/inline4_shift.ogg";
      var12[53] = "assets/purxiy/sounds/mounts/inline4_start.ogg";
      var12[54] = "assets/purxiy/sounds/mounts/single_high.ogg";
      var12[55] = "assets/purxiy/sounds/mounts/single_horn.ogg";
      var12[56] = "assets/purxiy/sounds/mounts/single_idle.ogg";
      var12[57] = "assets/purxiy/sounds/mounts/single_low.ogg";
      var12[58] = "assets/purxiy/sounds/mounts/single_pop.ogg";
      var12[59] = "assets/purxiy/sounds/mounts/single_shift.ogg";
      var12[60] = "assets/purxiy/sounds/mounts/single_start.ogg";
      var12[61] = "assets/purxiy/sounds/mounts/straight8_high.ogg";
      var12[62] = "assets/purxiy/sounds/mounts/straight8_horn.ogg";
      var12[63] = "assets/purxiy/sounds/mounts/straight8_idle.ogg";
      var12[64] = "assets/purxiy/sounds/mounts/straight8_low.ogg";
      var12[65] = "assets/purxiy/sounds/mounts/straight8_pop.ogg";
      var12[66] = "assets/purxiy/sounds/mounts/straight8_shift.ogg";
      var12[67] = "assets/purxiy/sounds/mounts/straight8_start.ogg";
      var12[68] = "assets/purxiy/sounds/mounts/v12_high.ogg";
      var12[69] = "assets/purxiy/sounds/mounts/v12_horn.ogg";
      var12[70] = "assets/purxiy/sounds/mounts/v12_idle.ogg";
      var12[71] = "assets/purxiy/sounds/mounts/v12_low.ogg";
      var12[72] = "assets/purxiy/sounds/mounts/v12_pop.ogg";
      var12[73] = "assets/purxiy/sounds/mounts/v12_shift.ogg";
      var12[74] = "assets/purxiy/sounds/mounts/v12_start.ogg";
      var12[75] = "assets/purxiy/sounds/mounts/v8turbo_high.ogg";
      var12[76] = "assets/purxiy/sounds/mounts/v8turbo_horn.ogg";
      var12[77] = "assets/purxiy/sounds/mounts/v8turbo_idle.ogg";
      var12[78] = "assets/purxiy/sounds/mounts/v8turbo_low.ogg";
      var12[79] = "assets/purxiy/sounds/mounts/v8turbo_pop.ogg";
      var12[80] = "assets/purxiy/sounds/mounts/v8turbo_shift.ogg";
      var12[81] = "assets/purxiy/sounds/mounts/v8turbo_start.ogg";
      var1.own(MixinVisualAssetSizeLimit.install(var1, List.of(var12)));
      var1.own(MixinOwnedSoundIdentity.install(var1, "assets/purxiy/sound-events-mount.json"));
      MountDrawn.K = this;
      MountDrawn.g = var1;
      var1.metric("drawn", 0.0);
      var1.metric("world_drawn", 0.0);
      var1.metric("draw_failures", 0.0);
      var1.own(() -> {
         try {
            MountSounds2.clear();
            MountHelper_QN.closeOwned();
         } finally {
            try {
               dev.purxiy.features.mount.MountHelper_U.close();
               MountPipeline.close();
               MountWindows.get().closeOwned();
            } finally {
               MountPipeline4.releasePipelines();
               MountPipeline.releasePipelines();
               MountPipeline2.releasePipelines();
               MountPipeline3.releasePipelines();
               MountDrawn.K = null;
               MountDrawn.g = null;
            }
         }
      });
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_M.install(new dev.purxiy.loader.fabric.bridge.MixinListener_M.z() {
         @Override
         public void cameraPosition(class_1297 var1, boolean var2, float var3, double[] var4) {
            MountDrawn.cameraPosition(var1, var2, var3, var4);
         }

         @Override
         public void cameraRotation(class_1297 var1, float var2, float[] var3) {
            MountDrawn.cameraRotation(var1, var2, var3);
         }

         @Override
         public float cameraDistance(class_1297 var1, boolean var2, float var3, float var4) {
            return MountDrawn.cameraDistance(var1, var2, var3, var4);
         }

         @Override
         public void avatarState(class_11890 var1, class_10055 var2, float var3) {
            MountDrawn.avatarState(var1, var2, var3);
         }

         @Override
         public class_243 avatarOffset(class_10055 var1, class_243 var2) {
            return MountDrawn.avatarOffset(var1, var2);
         }

         @Override
         public void avatarAttitude(class_10055 var1, class_4587 var2) {
            MountDrawn.avatarAttitude(var1, var2);
         }

         @Override
         public void humanoid(class_572<?> var1, class_10034 var2) {
            MountDrawn.humanoid(var1, var2);
         }

         @Override
         public class_238 bounds(class_1297 var1, class_238 var2) {
            return MountDrawn.bounds(var1, var2);
         }

         @Override
         public class_241 drivingInput(class_241 var1) {
            return MountDrawn.drivingInput(var1);
         }

         @Override
         public class_241 moveInput(class_310 var1, class_241 var2, class_10185 var3) {
            return MountDrawn.moveInput(var1, var2, var3);
         }

         @Override
         public class_10185 keyInput(class_310 var1, class_10185 var2) {
            return MountDrawn.keyInput(var1, var2);
         }

         @Override
         public void worldStart(class_4184 var1, Matrix4f var2, Matrix4f var3) {
            MountDrawn.worldStart(var1, var2, var3);
         }

         @Override
         public void worldEnd() {
            MountDrawn.worldEnd();
         }

         @Override
         public boolean cockpit() {
            return MountDrawn.cockpit();
         }

         @Override
         public boolean capturing() {
            return MountDrawn.capturing();
         }

         @Override
         public boolean applies(class_1297 var1) {
            return MountDrawn.applies(var1);
         }

         @Override
         public class_243 view(class_1297 var1) {
            return MountDrawn.view(var1);
         }

         @Override
         public class_243 eye(class_1297 var1, class_243 var2) {
            return MountDrawn.eye(var1, var2);
         }

         @Override
         public class_239 pick(class_1297 var1, float var2, Supplier<class_239> var3) {
            return MountDrawn.pick(var1, var2, var3);
         }

         @Override
         public boolean inClosedCabin(class_10055 var1) {
            return MountDrawn.inClosedCabin(var1);
         }

         @Override
         public void render(WorldRenderContext var1) {
            MountDrawn.render(var1);
         }

         @Override
         public void renderSheets() {
            MountDrawn.renderSheets();
         }

         @Override
         public float fov(float var1) {
            return MountDrawn.fov(var1);
         }

         @Override
         public double mouseScale() {
            return MountDrawn.mouseScale();
         }

         @Override
         public boolean touchAttack() {
            return MountDrawn.touchAttack();
         }

         @Override
         public boolean touchUse() {
            return MountDrawn.touchUse();
         }

         @Override
         public boolean blockAttackHold() {
            return MountDrawn.blockAttackHold();
         }

         @Override
         public void keyState(class_304 var1, boolean var2) {
            MountDrawn.keyState(var1, var2);
         }

         @Override
         public boolean skipSecondaryFrame() {
            return MountDrawn.skipSecondaryFrame();
         }

         @Override
         public void mainFrame(Args var1) {
            MountDrawn.mainFrame(var1);
         }
      }));
      var1.own(MixinListener_YX.install(new MixinListener_YX.w() {
         @Override
         public boolean inClosedCabin(class_10055 var1) {
            return MountPipeline.inClosedCabin(var1);
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(var0 -> {
         MountHelper_M.tick();
         MountSounds2.tick(var0);
         MountHelper_QN.tick(var0);
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.interceptKey(80, (var1x, var2x, var3) -> this.onKey(var1x, var3)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onFov(30, var0 -> (double)dev.purxiy.features.mount.MountHelper_Q.fov((float)var0)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onMouseScale(30, var0 -> var0 * dev.purxiy.features.mount.MountHelper_Q.mouseScale()));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("mount", MountSounds2::mounted));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.claim("secondary-world-view", MountPerformance::capturing));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onDisconnect(var0 -> {
         MountSounds2.clear();
         dev.purxiy.features.mount.MountSounds.stop();
      }));
      var1.onFrame(var3 -> {
         MountSounds2.frame((float)var3);
         dev.purxiy.features.mount.MountHelper_Q.frame();
         int var10001x = -1265087640 + -((char)-15236);
         int var10002x = -1265087640 + -23834;
         int var10003x = (int)var6;
         var1.metric("mounted", MountSounds2.mounted() ? 1.0 : 0.0);
         var10001x = -1265087640 + -((char)-15151);
         var10002x = 1265087640 + (char)-28892;
         var10003x = (int)var6;
         var1.metric("visible", MountSounds2.visible() ? 1.0 : 0.0);
      });
      var1.onHud(var2x -> {
         if (dev.purxiy.loader.fabric.bridge.RenderBridge.drawing()) {
            MountISO885912.render();
         }
      });
   }

   public static void releasePipelines() {
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new MountHelper_R(this);
   }
   static {
      String[] var5 = new String[169];
      int var3 = 0;
      String var2 = "ÍÝ»u\u001a¢'\u0083©\u001d|H\u008eAÄ\u009dz:\u009e\u009e\tÃ'Dª\u009fúß+@\rNjÉ\u008aG,\u0093nÖu\u009fr5\u0007¶\u008e@\u0002+ù\u0095MCv¾OydÙ¬Ì¥ný\u0087SÔÓ\u000fo\u0080Hñ+-@jíeQÈÐìv«i.Atû«¼·\u009czmqgþK¤\u0017\u0004i\u00adð`ë\nõ\u0084¸×À·\u0005ëTTÛÍã<}¾}ÿ4d+\u001dÿáïY\u00adX\u0095ÍÂr\u0001ªí=a³¨Å/ÙØçÒxù5L\u0090V¥7Ã©]¤¦ë\u008cõî\u0094u,ùq}>Ê\u0097*Ò\u0083*»\u001c\u0093N\u001a\u0015W&YþJâ\u0095\u00956\u0011üQ¦¯\u0098\u0018\u0097P\u00076rj\u000eÌä\u0099]¯\u0005DCã#@\u000fÊt\"\u0016³w\u009bÀäàv\u00adB\u0086/A@\u009fzy\u0094è¡zã°ØP_fC\u0094\u009b\u0013±ÉzÏ[ÚO9\b«\u008aôÄ\u008aÞ\u0092þ\u009fí\u00989\u000fN\u008aÉ¦gs8(óõ\u0084^³\u001f>\u001cØV\u00ad\u0012¥\u008c_\u0084³-¼ØÕ\u000bß1\u0088\u0006×°1OÂ$0X\u0012\u008fñË_D7Ab\u008bv\u0002÷Å²UÒù¯\u0003}À³\u0017¬ÀMí0*\u0095²ðF{\u0098\u001c3E\u0016c\u009b\u0088¾m\u0005(äR^H?Õ\u0097$°õåÊ®»\u0005ò\u0015Ú\u0092Õa'M\u008b\u0016\b\rA¤¦¦¢\n\u0091\u0006\u0087_.¯6\t 6\u001a\u0084Sõ:Íg\u007f\u009c$Ê`\u0094p@\u008bL&KÆ\u009eZ\u0082\u0004Z.©\u009a\u0000£`\u000br7_ª§¤\u009d\u0004LÐ\u001e.ú\u0090\u001d\u0002Æ\u0010«\"³4½ßS6\u0002\u001aTÇ9ÂFe\u0014e\u0006\u000fú\u0092|\u0095\u009cAÊèÓ¯^,ôTv\u0000&s4ã*!hã Ê¥\u0084\u000fc\u000bIëï$õn\u0088\u0092×Á}½k\u0087\u009a¹\u0013ÔBÇtô@6\u0097D\u0003\u001dPêzÝ\u001d[£k\u001dIÓ5$¡]!@Ý\u0000]\u0080û#[Z`×þ.Ôª÷kq(bz\u000e_¤»çW:\u009a\u008c\nu\u008cÆMÌ-*\u009f$ÎX\u0010\u008f¡ËG_j\u001dm³\u009aÒ2\u008604ï\u000bR&\u001e]\u00904Þ\u008eR¸\r\u0006£\u0089Ü®\u001b\u0081,T6ÈÖ|\u008aüqY^à\u0092ø\u009fw/úaì\u0016üÿC6ìe§ßÂ$ïy\u008aQf\u009b\u0091ßrzkO¬u\nKïM\u001dÈ=ôÙ\u0016\u001e-ög\u009cüöÏ\u00adÙsK¥0PËb¥X0¸<vº\u0012\u009eÆpâ}nuüûÿ¯3\u0006¥`¨\u0003ÏB!½½\u0011\u009chjsQº#'Á\u009c×Ý¿Òs\u009en\u0007óÃ\u0018§+\u008bþ*ÌXÛ\u001b\u001e3°FÐ¸ÑNÞ\u0004³\\b\u000fÿÛ\u009eF\u000f\u0001e\u0083\u0096\u0003ñº1\u001cå\u0087¤\u00186é\u0002Ç&»)ê¡\u001f$\u0086Ô£º²'\u009d½Wz\u0082\u0093Dö;ä\u0006¡\u001cý\u0007\u001cÚð}\u009cY³ @ÖF\u00930\u008f\u0086þ\u0005\u0098\u0093\\9·\u0017Mk©\u0004\u0011ð>@ÀÑ\rÑX2íÆíë\u00992:\u0093ü-Vb\u0088\\tÛý[y\u001bä:x\u008ag\u008dø5¬\u009cô®B\u001cÌ £wF4ùÓ_ª'¦'hð\u0089Í\u0085aEµ\u000eL;\u0083¢º$\u0018\u0084+Òºr(Õ\u0007ú\b\u0096\u0085q\u009c\u0016\u0006¨k\u0001é\u0093\u0007N\u0016DÂÁÏ;2{-¤\f\u00188\u0089ª%\u0018\u008dêæ4\u0012>\tå\u0004Õ¬¦«\u001f=.Ð7¬\u0095¢\u0000£¡ñ\u0089¼\u001f´>\u0093<\u0093\u0093\u0098_ê'sÁ4Ç\u0004¾Cò¾sÄ\u0011Æø´ÆÌ'\t¼³*\u0096&(\u0018G\u0013\u008d2Âf\u009e¼\u0018Îç\u0014\u0080P\u0095Nå\u000b¾\u0095\u000bÂÿ\u001a\u008e°¥\u0004GPJ¯\u001aÕ¿ß(i\"oT\u0088Úb{\u008a\u001f\u009aº·\u009a\u009e\u008fÇuK\u0094\b¯Ý<?$Ý÷\u009d|E¯¸Ä¦9¿\u0097\u0013\u001b5\u0098Ï\u0086°_G\u0000ýXX\u0086:ö¤9ÈtcÏksú\u001bs<¸\u001fâB\u009cä°ø\u0010\u0006Ì0¯Gz\u009d¬\u001e\u0081\u0086\u001a~n\"6Öl\u0091\u0015\u0098ÐÔ7=GK^\u008f\u008er4¿UY\u00ad\u001c¾b©\u001a\u000b\u0005£ô³ÁDq\u0098ùA\u0091\u0004\u0098ª\u0013\u001c\u000bÇ»oñ¹j\u001dÆSï!,,\u0019Ç3\u009d6ÀæÞ¬\u0010ÌæT´V\u0082Nãó\u001dC\u007f¡k\u0097W\u0081Ì»)U¡ùÁ\u0003«Ç\n\u0018¹iö±,jþ\u000fÏ\u0084©ã\u0015ºÒ\u009c\u0003w\u00ad\u0086iÄ©+\u000f\u0004Ü\\R\u000féÛNM\u0016\u001e?´\u0099¡\u0082h÷r\u001e¶©\u0017©\u000fa>\"\u0000¾\u0000Ô\\?\u007f\u0085«¬EG)\b\u0089C!\rtÒ®\u009c¥Xíïp\u0095Ò¦Þgá\u008d\u0001mé)\u009e\u001f ÕË\r\u0084Ößümè}d/\u0083\r?;\u0012D\\\u009dø=Gê\u0013ïÇ)Ø¿YçN¬ºµ\u0091Æù\u0081Ûý\u0013cvè}'ÎÙ\u0005ò$ý¾ÌáF\u008b5\u0006éú«°¥\u00884\u001e._c©|PßyÛé\u000bö8:Ê/\u0085ñ4\u008d¼ÐªÆ\u009c\\0±u\u0015i±Þo\u001bgÑÈã' &?F88\u008a\"ídÿ\u009c\u009aÃ XÂ{\u00936\u0096\u000b®³P2]\u0084©bãà´\u0016T\u000eU_¡\u001bpú+C\u0083*` \\w«(\u0005Îù=òÏ\u0082íÔ\u000e  )Èì\u009d>\u0089´\u0012LMÂj\\Ug\u000e\u0092\u0085ûPU¢.¯>·×\u0093ª\u0001uæÞ\u0017\u0082\u0006\u009d¨o\u0001i\u0093\u0017\u0013ß¾2SåPÏ)>64\u009fFyz\u000b\u0096^\u00056ê\u0099èÃ\u0090+\u0097o°ýsï\u001dÝeËg \bÉiå98\u0094=ó\u009a¢\u009aÐð m2rñ³I\b\u001e°\u0087±\u0096\u0096)ø\u008d+ivoÞ\u0088\u008bbQ\u008aZ\u009a\u0012·\u008f\u009e-Ç!K\u001e\bþÝ\u0016?aÝ_\u009d`\u0003.ä\u0096iî¦z²ï\u00ad×\u001d(;9%7Á¶Kö¯®>\u008c#\\\u0018Y\u0086o\u0087/ò\u0011\u0082RÎ\b¨òaLÜNA\u008fC\u001a\u009cÍ~¬\u00020ö\u0006Ï¶0R¥p\u000f\u009a,D\u001d\u00ad\u001c\u0095íH:7Z]\u001fR\fG\u0099º18`2éwe\u0013\u008a-\u008aû\u0013o\u0007½\u0093\u0097´\u0082]\tOì\u0081A$¬7¯\u0087È,Ð\u0001¹\u001aDzU\u001b\bàÊ-\u0082\u001dð¿\u0011-\u0000}õ6>¼\u0081ì¨j¡ 6\u009d\u0093ÇýSfÎ\u0081ä\u000503\u0081ãôLiÀ~û\u008e ô\u000e{±\u0084#ÈÜ\u0098W³(ì0~+yßí ÷¹0yNWÈ\f hyâ%éú\u007fO\u008a¹\"\u0017\u0082\u0092\u009b\u000b\u0097¬\u009aIG\u00ad[Ñ@\u0089Ý\u009bn¯ð#´¨\u0006ÒA \u0016\u0001È\u00038\u0090z\u001d\"r\u0006^¥\u009bÇS>\u001a\f\u001ae\u008eÐ\u0003\u009f$¤F\u0096/X§LÁ\u0004\u0012Å+\u0086Ø\u0092\u000b71\u0095\u0006t°EOL$áX(\u008f¶Ë·D*AÁ\u008b\u0002\u0002v\u009fy\u000eX¿<Fßo\u0005M¼\u0083?,\u0019aa<I×ZÚ\u008d+z<«J\u001d\u0095·6EüÉ¢å\u009d8\u0010=q\u009eó\u0087ÜsP_ÑI\u0096iS\bjÀÑ!\u0095º²>r·R¨MÌ¼rnF+H5:\u0082y\\¹\u0090¹Õ6»\t\u001b\u008c°aØF[L\rV\u0089µª!\u001e\u000e\"\u0086\u0090Ï6Ì%´\u00131\u009cJ\"\u009d|Òû·¯o>Î\n\u0088¦\u0013\u000boþt\u0087½\u0097lK®½\u009d]¿Þ$êA\ní\u008f\u0005¨\u0081ku=\t\u0004]¨\tr\u007f\u0002£¥\u0006¨\u0080\u0015U(c/°\fT\u0091ïb\u008el\u0017ý)æÁ\u0011Pþ\u001e[pQo\u00171+¢Æn«î²Î¥\u0080t\u009a<w^Ê\u001bÇÆ\u0085%Y@Â*ù>}×Êª*u\u0083Þ»\u0082\u0093\u009d\u001aoWiY\u0017Jß\u009526åüÏ©&\u00829'hÚ\u009d ãÉz_\f\f=\f´\u0083Ã=H/«Pêz'\u000bê#M\u0001ùS\u001f¬\u0093^+/¨\u008dÉ¥½\u0007\u008d\u0081\u008cìX\u0019¨\u0019f\u0005NVéÞ\fë`òüÓ\u000b\u0013\u008bW=¦)½%Hô\u009e\u0014&\u0094\u008d¡M0@ñ\u0005)é±jÜ\u0088è%\u0083>\u0005,ç\u0016¾Ò²\n%ab\\\u0087Ò\u0014\u0097ê.IA\u009a\u00122\u007f\u009a&×gÀ\u009f.,rx9q\u0010\u009f^R¡j{á® ,6õ\u0084®õ\u0085Í\u0090\u007fb$\u0015`od1\u0098¢ nuðr×ÊYcXOÑæq\u001f*û²ÆV8ÿÿÌ>\u0005!¤\u008e\u0094¸¶gÊ²^\u008fÞ\u001a\"K¢é\u0004\u000e¤ÿ\u0098i\b£ÆuÙaW\u0081)Àù*\u009a~\u0011ßG«\u009bUµÚ}\u0002K\u008d\u0001m4)5\u001fÇÞ$\u0012\u0000á:Oq6\u0099;D(¶\u0093¸âm\u009cËÐ\u0006 õþú,£5«M0î%HIg k/2ãYñ\u0019!¦¼ÎÊÊarâzPjÛx\u0098\"µås\u001f\u0093\u001d§É\u008bµ\u0099\u001f¬ðÔ0\u0011\u009bww\u0090\u0004éá\\à,\u0084*ÒU?ú\u0094\u007fT\u009fAªÌ\u0098ñÏ*}ö\u0095¿\u008f+8á¤\u0006çùysÂê\u000b¨]\u0086\f¯a\rF`T\u0005\u0087²9Ò\u0084\u000b\u0086\u008aÐ\u0018ÞV6SH\u009aß\u000bGKè ÙTÖ¯O6Q\u0007Ã\u0080:Ïo\u0086v-îR\u009fZ\u0096\u001b¡Cò\u0018\u0095ZV\u0086¢\f@\u0005»\u009a\u0016n\u001e\u0004G#Ò\u0017h8<Rç\u009a0 Æ¹ª\u0093;·¤\u0003\r\u0007Ü\u0012,\u0007ö\"3\fó\u0000ZÇ5\u0085¢MhÂFd,ÃD:\u0098\"C7H yÏv\u001d\u0003Ë¼m\u0013\u001eX¢6\u0088\u000f\u0095B\u0088;#½UâÊ\u008c\u0095bjë2\u009d¾Ù\u0016§\u0007Â¯ê&~}?-£36v£\u009e\u0007ó&\u000e\u000f\u0098\u0005ÞÈ\u0007\rd\u0012¶#ë¸´\u00935HÕ*}V\\\u0093KøÛ;¢\\\u0083÷zEº1,\u0015Áà(yU\\\u008aM!b}¨b}\u0090»\u0096Äèù ãÍø\u001a%0\u0096ÜãÎ\u001c\tOÒ+ý]]\u008e\u0083\u0010ì-ÁÁz(*U6\u008a\u0000!Ë}\u009dbÛ\u0090o\u0096^èª \u0089Íµ\u001a\u008c0¨\u0083Y\u009d¯à\u0000 \u0088¸\u0005\u0093sÆ¶-O-ePî\u001a¸\u0013dBJ8\u0082^´\u0006þ\u001cË\u0007ÊÚ8fÛ\u0005ÿ\u0003Å\u0013\u009b¥`GU( · /#2\u0080LL|\u0010\u001d©æwÌ\u008bÉ\u0002\u0019\u0086S\u001b3\u0087«\u008c§\u0014°ÕÔ¸kÖ¿ý\u000e8ëB-ÆÏ\u009aé6mµ\u008dpÁÅa\\áãàh\u0098¾)¶\u0018\nÊÅú\u0082,fZ{¶\u0018¨4¤Á(,\u0081V\u0084\u0012eÛ\u0005NÌ<º¨&x\u0090M\u0002Ì\u0010ê\"\u009b4¸ßó6\u0002\u0014ÅÆï\u001aÿ·#\u0086ú\u0092.¡±&Á\u0013\n7\u00843l\u0003!\u001e¿]q)Rr¾gæ\u000eñë#^G\u008e\rT¨\\\u001dAæ8X\u0004ç\u0086Q[ÎÙ-û\u0096=ÂÂ\b+!£T¿Ó\u0013·\n*UÁ\u0019\u0002B}\u0094f\u0016oø\u009e)\f\u0092|%ñ\u0093\u008f5Qº%\u008d\u0086i%´/µiô=û÷\fÞG«#,\u0080HxÕ\u001b>Ðý{\u0082³\u0099ò\u0090da¯ëæ\u008e\u0085\u0011:\u0090cËHµ\u009f\u0098\u0087x\u0019ëÊ(P\u0093Hbl\u001cþ£\u0019\u0004èÙùöW\u0002þÄl¢ìiAä¬?¯\u0094Ó\u0010\u008c\"\u0080~\u009e\u000fe;H\u008e\u0011åL«\u0011PÔkÓ²G¾[\u0015UM\u0092ª,\u0086H\u0092\u00197s\u0095Nt¹EnL\u0000áÜ(\u001f¶Ù·\u0006*\tÁ\u0082\u0002#y¹{\u0095ìy¬ô69¹ÇÏ\u00928Î1\u0098\t\u0016ì£õ\u0097\u008eµ±¢p\u0097+5Q\u009fc\u008ao\u009eì1ð#\u008eÅ±\u001bÁ\u0089òÝÿ>BEg\u0093\f!é\"òßã[8p\u0006\u001fü\u0015Ïl¤\u0013÷)\u0012eÆæ#¹#\u008a7Y\u008aÌ\u0080Hÿ@Ä%SÃ(h`]\u007f\u008b)\u0001îy9â[\u008eî\u0095\u008apSú¶/H§x\u0007{ò\u008e\u0088b/(-e+\u009a7\u0011öG\u008e\u009bñµN}\u0090Kß\u0001'4`56Çû$¶\u0000u:Ýda\u0083g³ènñoUi´\u000b¼É+¡\u0096vÂ«\b\u0006!\u0006T\u000bÓ\u0085·Ø*\u000fÁR\u0002+}¹f³oL\u009e¯XE),vpò\u0099ùÍ\u009f¥Ù\u001c,\u008dió=\u001b÷\u0010ÞÄ«S,\u008eH¹Õ#>×ý\u009b\u0082¯\u0099q\u0090\u0014a»ñ#\u009cçXÍÐ\u001a»)WjF\u008cT\u000f¢àn\\sÉÔ]®L\u008dùÏ·r)\u0097Ú\u0090~ã\u0004@$;µÒ\u0089Ya$÷+ÝJ¡\u00147¶Â\u009f\u0087ðx\u00129\u00877á±æ¡Ï\rd\u008cô+·U´ºó\u0007\rÀgh'T\u0000Gh4\u0019\u0002\u0090zsr²\u0087ÒS`\u00195þò}Ýd\u008aWêM;\t\u009c\u000b;\t¬°\u0094\u001eÄÓûeð)\fÅÃ¨\u001dEÐ\u0088ÜaPuîc¡¾±\u0093a°.â\u0019,½ÇÆ\u000b¬s`ý-r\u0005G\u009d\u0086\u0097Y\u0001\r\u0099\u001dúãx0G¯\u001bWFq\u0003A\u0099¶R\nÑH(`å\u0014¨Â\u008bý\f\u001f'ù¾w æÓ\u0098Ð¨\u009d5¿50ð\u0016\u009c3llÒf©j\fEr\u009fc\tW\u0012÷ÊNA(l\u001fC#YL\u0007©À[±!W0¨\u0016p\u0092}ri>æ\u009e8\u001e{\u0011êf\n\u000eC!©Ñ\u0002\u0014×Óøö\u000e:Å+?:¥WÑºIwï\u009e6\u008a\"\u009c,O\u0091m\u0081\u0097QÏö0Z¥qÇ\u0017%¶\u0006U\u000b\u009bºÔðd¾\u0090ýº\tÙ@\b\u0090$\u009b¡ï2 \u0083$pí*ÍYç,%\u0090Oëö\u0095«?B\u009eÈOîQÎÿ\u0088Ü\u009f÷%\u001a\u000e \rT¡ã\u0010\f\u001eßÄ\"\u008d¯Hêá(±2OÆu/\u0016ö\u0017\u008fÁ\u007fT)n\u009d+\u001b\u0090!\u0002A\u0010[\"\u00ad4~ß+6\r\u001aµÇ\u0005ÂÁeäe\u0018\u000f9\u0092\u0015\u0088\u0093D\u0012X\u008eø\u0011¸D·sÜÆWú5ø'\u0080DÒ\u0007iµÆ>yï\u008b&dýv®ôÎ\"ô\u008e&wýækö\u0084\u0098[\u007fÈÙ\u0086=\u009d1¨\u001d¶úõp¤S\u0095EÕ\u008a\u0016lU1(1 ÷Ý±\u001d\u000e\u0097\u0015vý'q÷\u001ejÄNäÏÆ'\f©\u0094zJgÃ-@TJ\u009a,\u0003ö@\u0018xÈVý\u0007×<î\u0003nZ¬vI\u0007\u00adC\u008f\u001b×èJ?Í´Lª\u0001õ<±]\u0014sw÷\t÷è\u008eL\u0088ú\u009fx\u0018\r\u008c§Å?á\u0003þ<ã&8\u0093Å,³é4-ãõ\u000f\u009e'£/-\u0001hHÑ\u001d¾\u0010íc\u0080°Ù\u0092\u0098h`4\u0089ÊÜÝÈN%Z\u0005!\u0080k¼¬\u000b&R\u0099\b#d4ÿ¦9¤ìÍytS\\ïÏª;W\u00936\u0002X\u0002z³;d\u0082\u0017b'ÓÎ\u0086¼\u0004\u009e\u001f²?,KÑ+*\u0000\u0015s\u0082¨ Þ]?f\u008f\u0010å\u0086\u000fê\u0080`ÌÅ\u001d\u001b\u0099\u0010\u0001Ø\u0011NB\u0019\u0084ÐI¶iW\bêÀÁ+7»¤gñ¼M·o\u0086&\u0089 ülC\u0099ì\u0080§qÉòðÚ½aÄ\u001aGô\u0015éí\u00180\u0006ò\u0091@M\"\u0001)vv\u008cÞô\u008bíQ{Z¤\u0012p\u008ff-Ø!¨\u001etþR\u0016Îaã_Zi½\r¼\u008bM´éøÀ\u009f\u0017--\u0097çâ\u0099\f@¡ÎD\u0012Ñ¦÷¼\"\u0083ÀÃ\"\u0019yÿæ{\u007fU\u009c\u008c\u0018!! wáÒ´æ\u0082X\u0083¿¨\u0002\u008c'¿\u0095µ¢Ó\u0004\t çd7Õ\u0002w(2\u0011Â\u0091bSq¶çR_p\u0098(\u0091ó\u0012vsf\u008f¤\u0001\u0019\u0005Xñ\u0013À]42^\u0089\u0082Ý\u001bV'U\u0010D-áßuK\u0099ÛÏÐ\u0002ý\u001cìèÀ1\tªÍeYª\u0089\u0005êFà\bRÒ#\u009fôÚµ}¾Þ·7 \u0006Ù¾ÍuPe\u0017\u001e\u0088Ãx\\\u007f\u0097±õï«\u0016\u008cÊwÙ¾\bóNg\u001cE+¿\u001bµsÓ>\tçç\u008c7È\u0002Ô(F\u0011L\u0091³SK¶ R·p\u008575ªKÑ:Ï{rÈ(¹þ\u001dw-@pJ\u001e,\u0093öR\u0018:È\u001eý\u000e×\u001dî'nÞ¬æI\u0015\u00ad\u0001\u008fSÈ·MT*Ató6ÂÒÜ\u0089/é\u0010¤,léÏ-\u009cõà\u009eÚ£\u0090-öh¶ÑÂ¾ëí\u001c\u0080_Ùo\u0098×`Ü\u0087+Òá\tÉ\u001d«\u000f5`\u0083\f±\u001d$Nô\u008b\u008e\u0014\u0081ñ\u0010ørÔ\u0017~/³7ó¢)\u0096'&8´\u0099ÔBi<?lwo\u0000ÎT*ïú¿O\u0092¹!\u0017â\u0092\u0097\u000b\u0016¬ªIA\u00ad\u009b\u008f\u0012Ì\u009ePW©ÐF,\u00172\u001f1¬\u0019\brðé´[Õ*øæ]ÌÎÉª\u0019\u0093S¹3Ó«\u0006§E°ÿÔýnc½òõ/M\u0091»ß¼\u0095J\u009epïS½ßØD+| Í\u0004ÜÐè:Û7°¿ò:6\u009bÒ÷éÄ\\¥W}n\f÷òÇÛ´\u0096\u0012\u0081·\fa&ÒdF¦`!ôyÜ?þ·¬ÖSª¡\fÐLf[I/~'Í\u000bc\u007f3iøÎs\u0088«õq\u001cÐúXOn¹¾\u0017\u0011\u0092é\u000bÙ¬GGm¬úW]\tlâ1\u0092@ü\u000fèt\u0003ÎÞ\u009b\u001e\u0017g\u0005´Ðè\u0092\u0096)z,¶ûÊ«P\u0005ú\u0095E\u0015¥\"Qw\u007f\u0005m\u0002À\u0081Iÿ¨\u0081µ49ûqVÈ\u009bÒao>\u008eáý*\u0003Ö\"Ê!\tW\u0001,PNS-§Í(\u00ad\u0081\u0006\n¡|èF\u0099k\t\u001e\u0002\u0019Oh*\t]Õ\tÈå\u0004ÚÃ,l<Ï\u0097\u009c¢àtÚþ\u0090\u0086ö\u001d¶\u007fÂkëW\u001c×_3oÅ×ËÙ£4?Eã°\u008b³y\u001d\u0013ÍQx¶,yõm®È\u0085j\u0090\u008bbº\u0015³o\u001e1×¢InHðÕ×>YýX\u0099\u0080\u00832ô\u0015k\u009eþrµnùaþ°\u0015%Î$\u0086À\u00074ìó[E\u0014àè\u001bÆÙú\u008adt\u001dÜ|Ù\u009f^£¸TÑúñ\u0006Ú\r'sa*{\u0087m\u0005kâº3%Lá\u000b9Íbeå§ÏÛ¨µÕ\u001b\u0003Ø\"\u000b!1W\u0006,°NO-$ÙV¾\u008e\u0080\u0013\u0012\u008bÃã\u0014ü`\u001e\u0080{×BTãSØ6+Ü{\u009dp?6Æ\u000e\u00ad\nÛ¼IÈ±î\u00926G\u009e\f\u008e-æ§\u0089¹~¿ýB 8\u000b\\-ß<¨\u0018Ù\u000b²\b\u0011W\rcý©\u0092^rªÈ?«\u0095Ôv0WÜÈ59J\u000eçñ\u000bw&\r\u0013þ\u0019\u0091\u0011\u008eËË(p\u0088?;\u000b\nÒ¶\u0017¡*\u001aù&?æÂµdº¿\u0087UF\u0019SË^\u0083\u008f\u0083\r\f\u0086³G÷ø}ó@Ð8í\u0007ì\"\u0083nà\u001fãj>]¢û'_\"\u009b\u008f*\u0015\u0088ÞÃ^<\u009cE\u0091ZäáXýG\u0094Wg\u009e";
      int var4 = "ÍÝ»u\u001a¢'\u0083©\u001d|H\u008eAÄ\u009dz:\u009e\u009e\tÃ'Dª\u009fúß+@\rNjÉ\u008aG,\u0093nÖu\u009fr5\u0007¶\u008e@\u0002+ù\u0095MCv¾OydÙ¬Ì¥ný\u0087SÔÓ\u000fo\u0080Hñ+-@jíeQÈÐìv«i.Atû«¼·\u009czmqgþK¤\u0017\u0004i\u00adð`ë\nõ\u0084¸×À·\u0005ëTTÛÍã<}¾}ÿ4d+\u001dÿáïY\u00adX\u0095ÍÂr\u0001ªí=a³¨Å/ÙØçÒxù5L\u0090V¥7Ã©]¤¦ë\u008cõî\u0094u,ùq}>Ê\u0097*Ò\u0083*»\u001c\u0093N\u001a\u0015W&YþJâ\u0095\u00956\u0011üQ¦¯\u0098\u0018\u0097P\u00076rj\u000eÌä\u0099]¯\u0005DCã#@\u000fÊt\"\u0016³w\u009bÀäàv\u00adB\u0086/A@\u009fzy\u0094è¡zã°ØP_fC\u0094\u009b\u0013±ÉzÏ[ÚO9\b«\u008aôÄ\u008aÞ\u0092þ\u009fí\u00989\u000fN\u008aÉ¦gs8(óõ\u0084^³\u001f>\u001cØV\u00ad\u0012¥\u008c_\u0084³-¼ØÕ\u000bß1\u0088\u0006×°1OÂ$0X\u0012\u008fñË_D7Ab\u008bv\u0002÷Å²UÒù¯\u0003}À³\u0017¬ÀMí0*\u0095²ðF{\u0098\u001c3E\u0016c\u009b\u0088¾m\u0005(äR^H?Õ\u0097$°õåÊ®»\u0005ò\u0015Ú\u0092Õa'M\u008b\u0016\b\rA¤¦¦¢\n\u0091\u0006\u0087_.¯6\t 6\u001a\u0084Sõ:Íg\u007f\u009c$Ê`\u0094p@\u008bL&KÆ\u009eZ\u0082\u0004Z.©\u009a\u0000£`\u000br7_ª§¤\u009d\u0004LÐ\u001e.ú\u0090\u001d\u0002Æ\u0010«\"³4½ßS6\u0002\u001aTÇ9ÂFe\u0014e\u0006\u000fú\u0092|\u0095\u009cAÊèÓ¯^,ôTv\u0000&s4ã*!hã Ê¥\u0084\u000fc\u000bIëï$õn\u0088\u0092×Á}½k\u0087\u009a¹\u0013ÔBÇtô@6\u0097D\u0003\u001dPêzÝ\u001d[£k\u001dIÓ5$¡]!@Ý\u0000]\u0080û#[Z`×þ.Ôª÷kq(bz\u000e_¤»çW:\u009a\u008c\nu\u008cÆMÌ-*\u009f$ÎX\u0010\u008f¡ËG_j\u001dm³\u009aÒ2\u008604ï\u000bR&\u001e]\u00904Þ\u008eR¸\r\u0006£\u0089Ü®\u001b\u0081,T6ÈÖ|\u008aüqY^à\u0092ø\u009fw/úaì\u0016üÿC6ìe§ßÂ$ïy\u008aQf\u009b\u0091ßrzkO¬u\nKïM\u001dÈ=ôÙ\u0016\u001e-ög\u009cüöÏ\u00adÙsK¥0PËb¥X0¸<vº\u0012\u009eÆpâ}nuüûÿ¯3\u0006¥`¨\u0003ÏB!½½\u0011\u009chjsQº#'Á\u009c×Ý¿Òs\u009en\u0007óÃ\u0018§+\u008bþ*ÌXÛ\u001b\u001e3°FÐ¸ÑNÞ\u0004³\\b\u000fÿÛ\u009eF\u000f\u0001e\u0083\u0096\u0003ñº1\u001cå\u0087¤\u00186é\u0002Ç&»)ê¡\u001f$\u0086Ô£º²'\u009d½Wz\u0082\u0093Dö;ä\u0006¡\u001cý\u0007\u001cÚð}\u009cY³ @ÖF\u00930\u008f\u0086þ\u0005\u0098\u0093\\9·\u0017Mk©\u0004\u0011ð>@ÀÑ\rÑX2íÆíë\u00992:\u0093ü-Vb\u0088\\tÛý[y\u001bä:x\u008ag\u008dø5¬\u009cô®B\u001cÌ £wF4ùÓ_ª'¦'hð\u0089Í\u0085aEµ\u000eL;\u0083¢º$\u0018\u0084+Òºr(Õ\u0007ú\b\u0096\u0085q\u009c\u0016\u0006¨k\u0001é\u0093\u0007N\u0016DÂÁÏ;2{-¤\f\u00188\u0089ª%\u0018\u008dêæ4\u0012>\tå\u0004Õ¬¦«\u001f=.Ð7¬\u0095¢\u0000£¡ñ\u0089¼\u001f´>\u0093<\u0093\u0093\u0098_ê'sÁ4Ç\u0004¾Cò¾sÄ\u0011Æø´ÆÌ'\t¼³*\u0096&(\u0018G\u0013\u008d2Âf\u009e¼\u0018Îç\u0014\u0080P\u0095Nå\u000b¾\u0095\u000bÂÿ\u001a\u008e°¥\u0004GPJ¯\u001aÕ¿ß(i\"oT\u0088Úb{\u008a\u001f\u009aº·\u009a\u009e\u008fÇuK\u0094\b¯Ý<?$Ý÷\u009d|E¯¸Ä¦9¿\u0097\u0013\u001b5\u0098Ï\u0086°_G\u0000ýXX\u0086:ö¤9ÈtcÏksú\u001bs<¸\u001fâB\u009cä°ø\u0010\u0006Ì0¯Gz\u009d¬\u001e\u0081\u0086\u001a~n\"6Öl\u0091\u0015\u0098ÐÔ7=GK^\u008f\u008er4¿UY\u00ad\u001c¾b©\u001a\u000b\u0005£ô³ÁDq\u0098ùA\u0091\u0004\u0098ª\u0013\u001c\u000bÇ»oñ¹j\u001dÆSï!,,\u0019Ç3\u009d6ÀæÞ¬\u0010ÌæT´V\u0082Nãó\u001dC\u007f¡k\u0097W\u0081Ì»)U¡ùÁ\u0003«Ç\n\u0018¹iö±,jþ\u000fÏ\u0084©ã\u0015ºÒ\u009c\u0003w\u00ad\u0086iÄ©+\u000f\u0004Ü\\R\u000féÛNM\u0016\u001e?´\u0099¡\u0082h÷r\u001e¶©\u0017©\u000fa>\"\u0000¾\u0000Ô\\?\u007f\u0085«¬EG)\b\u0089C!\rtÒ®\u009c¥Xíïp\u0095Ò¦Þgá\u008d\u0001mé)\u009e\u001f ÕË\r\u0084Ößümè}d/\u0083\r?;\u0012D\\\u009dø=Gê\u0013ïÇ)Ø¿YçN¬ºµ\u0091Æù\u0081Ûý\u0013cvè}'ÎÙ\u0005ò$ý¾ÌáF\u008b5\u0006éú«°¥\u00884\u001e._c©|PßyÛé\u000bö8:Ê/\u0085ñ4\u008d¼ÐªÆ\u009c\\0±u\u0015i±Þo\u001bgÑÈã' &?F88\u008a\"ídÿ\u009c\u009aÃ XÂ{\u00936\u0096\u000b®³P2]\u0084©bãà´\u0016T\u000eU_¡\u001bpú+C\u0083*` \\w«(\u0005Îù=òÏ\u0082íÔ\u000e  )Èì\u009d>\u0089´\u0012LMÂj\\Ug\u000e\u0092\u0085ûPU¢.¯>·×\u0093ª\u0001uæÞ\u0017\u0082\u0006\u009d¨o\u0001i\u0093\u0017\u0013ß¾2SåPÏ)>64\u009fFyz\u000b\u0096^\u00056ê\u0099èÃ\u0090+\u0097o°ýsï\u001dÝeËg \bÉiå98\u0094=ó\u009a¢\u009aÐð m2rñ³I\b\u001e°\u0087±\u0096\u0096)ø\u008d+ivoÞ\u0088\u008bbQ\u008aZ\u009a\u0012·\u008f\u009e-Ç!K\u001e\bþÝ\u0016?aÝ_\u009d`\u0003.ä\u0096iî¦z²ï\u00ad×\u001d(;9%7Á¶Kö¯®>\u008c#\\\u0018Y\u0086o\u0087/ò\u0011\u0082RÎ\b¨òaLÜNA\u008fC\u001a\u009cÍ~¬\u00020ö\u0006Ï¶0R¥p\u000f\u009a,D\u001d\u00ad\u001c\u0095íH:7Z]\u001fR\fG\u0099º18`2éwe\u0013\u008a-\u008aû\u0013o\u0007½\u0093\u0097´\u0082]\tOì\u0081A$¬7¯\u0087È,Ð\u0001¹\u001aDzU\u001b\bàÊ-\u0082\u001dð¿\u0011-\u0000}õ6>¼\u0081ì¨j¡ 6\u009d\u0093ÇýSfÎ\u0081ä\u000503\u0081ãôLiÀ~û\u008e ô\u000e{±\u0084#ÈÜ\u0098W³(ì0~+yßí ÷¹0yNWÈ\f hyâ%éú\u007fO\u008a¹\"\u0017\u0082\u0092\u009b\u000b\u0097¬\u009aIG\u00ad[Ñ@\u0089Ý\u009bn¯ð#´¨\u0006ÒA \u0016\u0001È\u00038\u0090z\u001d\"r\u0006^¥\u009bÇS>\u001a\f\u001ae\u008eÐ\u0003\u009f$¤F\u0096/X§LÁ\u0004\u0012Å+\u0086Ø\u0092\u000b71\u0095\u0006t°EOL$áX(\u008f¶Ë·D*AÁ\u008b\u0002\u0002v\u009fy\u000eX¿<Fßo\u0005M¼\u0083?,\u0019aa<I×ZÚ\u008d+z<«J\u001d\u0095·6EüÉ¢å\u009d8\u0010=q\u009eó\u0087ÜsP_ÑI\u0096iS\bjÀÑ!\u0095º²>r·R¨MÌ¼rnF+H5:\u0082y\\¹\u0090¹Õ6»\t\u001b\u008c°aØF[L\rV\u0089µª!\u001e\u000e\"\u0086\u0090Ï6Ì%´\u00131\u009cJ\"\u009d|Òû·¯o>Î\n\u0088¦\u0013\u000boþt\u0087½\u0097lK®½\u009d]¿Þ$êA\ní\u008f\u0005¨\u0081ku=\t\u0004]¨\tr\u007f\u0002£¥\u0006¨\u0080\u0015U(c/°\fT\u0091ïb\u008el\u0017ý)æÁ\u0011Pþ\u001e[pQo\u00171+¢Æn«î²Î¥\u0080t\u009a<w^Ê\u001bÇÆ\u0085%Y@Â*ù>}×Êª*u\u0083Þ»\u0082\u0093\u009d\u001aoWiY\u0017Jß\u009526åüÏ©&\u00829'hÚ\u009d ãÉz_\f\f=\f´\u0083Ã=H/«Pêz'\u000bê#M\u0001ùS\u001f¬\u0093^+/¨\u008dÉ¥½\u0007\u008d\u0081\u008cìX\u0019¨\u0019f\u0005NVéÞ\fë`òüÓ\u000b\u0013\u008bW=¦)½%Hô\u009e\u0014&\u0094\u008d¡M0@ñ\u0005)é±jÜ\u0088è%\u0083>\u0005,ç\u0016¾Ò²\n%ab\\\u0087Ò\u0014\u0097ê.IA\u009a\u00122\u007f\u009a&×gÀ\u009f.,rx9q\u0010\u009f^R¡j{á® ,6õ\u0084®õ\u0085Í\u0090\u007fb$\u0015`od1\u0098¢ nuðr×ÊYcXOÑæq\u001f*û²ÆV8ÿÿÌ>\u0005!¤\u008e\u0094¸¶gÊ²^\u008fÞ\u001a\"K¢é\u0004\u000e¤ÿ\u0098i\b£ÆuÙaW\u0081)Àù*\u009a~\u0011ßG«\u009bUµÚ}\u0002K\u008d\u0001m4)5\u001fÇÞ$\u0012\u0000á:Oq6\u0099;D(¶\u0093¸âm\u009cËÐ\u0006 õþú,£5«M0î%HIg k/2ãYñ\u0019!¦¼ÎÊÊarâzPjÛx\u0098\"µås\u001f\u0093\u001d§É\u008bµ\u0099\u001f¬ðÔ0\u0011\u009bww\u0090\u0004éá\\à,\u0084*ÒU?ú\u0094\u007fT\u009fAªÌ\u0098ñÏ*}ö\u0095¿\u008f+8á¤\u0006çùysÂê\u000b¨]\u0086\f¯a\rF`T\u0005\u0087²9Ò\u0084\u000b\u0086\u008aÐ\u0018ÞV6SH\u009aß\u000bGKè ÙTÖ¯O6Q\u0007Ã\u0080:Ïo\u0086v-îR\u009fZ\u0096\u001b¡Cò\u0018\u0095ZV\u0086¢\f@\u0005»\u009a\u0016n\u001e\u0004G#Ò\u0017h8<Rç\u009a0 Æ¹ª\u0093;·¤\u0003\r\u0007Ü\u0012,\u0007ö\"3\fó\u0000ZÇ5\u0085¢MhÂFd,ÃD:\u0098\"C7H yÏv\u001d\u0003Ë¼m\u0013\u001eX¢6\u0088\u000f\u0095B\u0088;#½UâÊ\u008c\u0095bjë2\u009d¾Ù\u0016§\u0007Â¯ê&~}?-£36v£\u009e\u0007ó&\u000e\u000f\u0098\u0005ÞÈ\u0007\rd\u0012¶#ë¸´\u00935HÕ*}V\\\u0093KøÛ;¢\\\u0083÷zEº1,\u0015Áà(yU\\\u008aM!b}¨b}\u0090»\u0096Äèù ãÍø\u001a%0\u0096ÜãÎ\u001c\tOÒ+ý]]\u008e\u0083\u0010ì-ÁÁz(*U6\u008a\u0000!Ë}\u009dbÛ\u0090o\u0096^èª \u0089Íµ\u001a\u008c0¨\u0083Y\u009d¯à\u0000 \u0088¸\u0005\u0093sÆ¶-O-ePî\u001a¸\u0013dBJ8\u0082^´\u0006þ\u001cË\u0007ÊÚ8fÛ\u0005ÿ\u0003Å\u0013\u009b¥`GU( · /#2\u0080LL|\u0010\u001d©æwÌ\u008bÉ\u0002\u0019\u0086S\u001b3\u0087«\u008c§\u0014°ÕÔ¸kÖ¿ý\u000e8ëB-ÆÏ\u009aé6mµ\u008dpÁÅa\\áãàh\u0098¾)¶\u0018\nÊÅú\u0082,fZ{¶\u0018¨4¤Á(,\u0081V\u0084\u0012eÛ\u0005NÌ<º¨&x\u0090M\u0002Ì\u0010ê\"\u009b4¸ßó6\u0002\u0014ÅÆï\u001aÿ·#\u0086ú\u0092.¡±&Á\u0013\n7\u00843l\u0003!\u001e¿]q)Rr¾gæ\u000eñë#^G\u008e\rT¨\\\u001dAæ8X\u0004ç\u0086Q[ÎÙ-û\u0096=ÂÂ\b+!£T¿Ó\u0013·\n*UÁ\u0019\u0002B}\u0094f\u0016oø\u009e)\f\u0092|%ñ\u0093\u008f5Qº%\u008d\u0086i%´/µiô=û÷\fÞG«#,\u0080HxÕ\u001b>Ðý{\u0082³\u0099ò\u0090da¯ëæ\u008e\u0085\u0011:\u0090cËHµ\u009f\u0098\u0087x\u0019ëÊ(P\u0093Hbl\u001cþ£\u0019\u0004èÙùöW\u0002þÄl¢ìiAä¬?¯\u0094Ó\u0010\u008c\"\u0080~\u009e\u000fe;H\u008e\u0011åL«\u0011PÔkÓ²G¾[\u0015UM\u0092ª,\u0086H\u0092\u00197s\u0095Nt¹EnL\u0000áÜ(\u001f¶Ù·\u0006*\tÁ\u0082\u0002#y¹{\u0095ìy¬ô69¹ÇÏ\u00928Î1\u0098\t\u0016ì£õ\u0097\u008eµ±¢p\u0097+5Q\u009fc\u008ao\u009eì1ð#\u008eÅ±\u001bÁ\u0089òÝÿ>BEg\u0093\f!é\"òßã[8p\u0006\u001fü\u0015Ïl¤\u0013÷)\u0012eÆæ#¹#\u008a7Y\u008aÌ\u0080Hÿ@Ä%SÃ(h`]\u007f\u008b)\u0001îy9â[\u008eî\u0095\u008apSú¶/H§x\u0007{ò\u008e\u0088b/(-e+\u009a7\u0011öG\u008e\u009bñµN}\u0090Kß\u0001'4`56Çû$¶\u0000u:Ýda\u0083g³ènñoUi´\u000b¼É+¡\u0096vÂ«\b\u0006!\u0006T\u000bÓ\u0085·Ø*\u000fÁR\u0002+}¹f³oL\u009e¯XE),vpò\u0099ùÍ\u009f¥Ù\u001c,\u008dió=\u001b÷\u0010ÞÄ«S,\u008eH¹Õ#>×ý\u009b\u0082¯\u0099q\u0090\u0014a»ñ#\u009cçXÍÐ\u001a»)WjF\u008cT\u000f¢àn\\sÉÔ]®L\u008dùÏ·r)\u0097Ú\u0090~ã\u0004@$;µÒ\u0089Ya$÷+ÝJ¡\u00147¶Â\u009f\u0087ðx\u00129\u00877á±æ¡Ï\rd\u008cô+·U´ºó\u0007\rÀgh'T\u0000Gh4\u0019\u0002\u0090zsr²\u0087ÒS`\u00195þò}Ýd\u008aWêM;\t\u009c\u000b;\t¬°\u0094\u001eÄÓûeð)\fÅÃ¨\u001dEÐ\u0088ÜaPuîc¡¾±\u0093a°.â\u0019,½ÇÆ\u000b¬s`ý-r\u0005G\u009d\u0086\u0097Y\u0001\r\u0099\u001dúãx0G¯\u001bWFq\u0003A\u0099¶R\nÑH(`å\u0014¨Â\u008bý\f\u001f'ù¾w æÓ\u0098Ð¨\u009d5¿50ð\u0016\u009c3llÒf©j\fEr\u009fc\tW\u0012÷ÊNA(l\u001fC#YL\u0007©À[±!W0¨\u0016p\u0092}ri>æ\u009e8\u001e{\u0011êf\n\u000eC!©Ñ\u0002\u0014×Óøö\u000e:Å+?:¥WÑºIwï\u009e6\u008a\"\u009c,O\u0091m\u0081\u0097QÏö0Z¥qÇ\u0017%¶\u0006U\u000b\u009bºÔðd¾\u0090ýº\tÙ@\b\u0090$\u009b¡ï2 \u0083$pí*ÍYç,%\u0090Oëö\u0095«?B\u009eÈOîQÎÿ\u0088Ü\u009f÷%\u001a\u000e \rT¡ã\u0010\f\u001eßÄ\"\u008d¯Hêá(±2OÆu/\u0016ö\u0017\u008fÁ\u007fT)n\u009d+\u001b\u0090!\u0002A\u0010[\"\u00ad4~ß+6\r\u001aµÇ\u0005ÂÁeäe\u0018\u000f9\u0092\u0015\u0088\u0093D\u0012X\u008eø\u0011¸D·sÜÆWú5ø'\u0080DÒ\u0007iµÆ>yï\u008b&dýv®ôÎ\"ô\u008e&wýækö\u0084\u0098[\u007fÈÙ\u0086=\u009d1¨\u001d¶úõp¤S\u0095EÕ\u008a\u0016lU1(1 ÷Ý±\u001d\u000e\u0097\u0015vý'q÷\u001ejÄNäÏÆ'\f©\u0094zJgÃ-@TJ\u009a,\u0003ö@\u0018xÈVý\u0007×<î\u0003nZ¬vI\u0007\u00adC\u008f\u001b×èJ?Í´Lª\u0001õ<±]\u0014sw÷\t÷è\u008eL\u0088ú\u009fx\u0018\r\u008c§Å?á\u0003þ<ã&8\u0093Å,³é4-ãõ\u000f\u009e'£/-\u0001hHÑ\u001d¾\u0010íc\u0080°Ù\u0092\u0098h`4\u0089ÊÜÝÈN%Z\u0005!\u0080k¼¬\u000b&R\u0099\b#d4ÿ¦9¤ìÍytS\\ïÏª;W\u00936\u0002X\u0002z³;d\u0082\u0017b'ÓÎ\u0086¼\u0004\u009e\u001f²?,KÑ+*\u0000\u0015s\u0082¨ Þ]?f\u008f\u0010å\u0086\u000fê\u0080`ÌÅ\u001d\u001b\u0099\u0010\u0001Ø\u0011NB\u0019\u0084ÐI¶iW\bêÀÁ+7»¤gñ¼M·o\u0086&\u0089 ülC\u0099ì\u0080§qÉòðÚ½aÄ\u001aGô\u0015éí\u00180\u0006ò\u0091@M\"\u0001)vv\u008cÞô\u008bíQ{Z¤\u0012p\u008ff-Ø!¨\u001etþR\u0016Îaã_Zi½\r¼\u008bM´éøÀ\u009f\u0017--\u0097çâ\u0099\f@¡ÎD\u0012Ñ¦÷¼\"\u0083ÀÃ\"\u0019yÿæ{\u007fU\u009c\u008c\u0018!! wáÒ´æ\u0082X\u0083¿¨\u0002\u008c'¿\u0095µ¢Ó\u0004\t çd7Õ\u0002w(2\u0011Â\u0091bSq¶çR_p\u0098(\u0091ó\u0012vsf\u008f¤\u0001\u0019\u0005Xñ\u0013À]42^\u0089\u0082Ý\u001bV'U\u0010D-áßuK\u0099ÛÏÐ\u0002ý\u001cìèÀ1\tªÍeYª\u0089\u0005êFà\bRÒ#\u009fôÚµ}¾Þ·7 \u0006Ù¾ÍuPe\u0017\u001e\u0088Ãx\\\u007f\u0097±õï«\u0016\u008cÊwÙ¾\bóNg\u001cE+¿\u001bµsÓ>\tçç\u008c7È\u0002Ô(F\u0011L\u0091³SK¶ R·p\u008575ªKÑ:Ï{rÈ(¹þ\u001dw-@pJ\u001e,\u0093öR\u0018:È\u001eý\u000e×\u001dî'nÞ¬æI\u0015\u00ad\u0001\u008fSÈ·MT*Ató6ÂÒÜ\u0089/é\u0010¤,léÏ-\u009cõà\u009eÚ£\u0090-öh¶ÑÂ¾ëí\u001c\u0080_Ùo\u0098×`Ü\u0087+Òá\tÉ\u001d«\u000f5`\u0083\f±\u001d$Nô\u008b\u008e\u0014\u0081ñ\u0010ørÔ\u0017~/³7ó¢)\u0096'&8´\u0099ÔBi<?lwo\u0000ÎT*ïú¿O\u0092¹!\u0017â\u0092\u0097\u000b\u0016¬ªIA\u00ad\u009b\u008f\u0012Ì\u009ePW©ÐF,\u00172\u001f1¬\u0019\brðé´[Õ*øæ]ÌÎÉª\u0019\u0093S¹3Ó«\u0006§E°ÿÔýnc½òõ/M\u0091»ß¼\u0095J\u009epïS½ßØD+| Í\u0004ÜÐè:Û7°¿ò:6\u009bÒ÷éÄ\\¥W}n\f÷òÇÛ´\u0096\u0012\u0081·\fa&ÒdF¦`!ôyÜ?þ·¬ÖSª¡\fÐLf[I/~'Í\u000bc\u007f3iøÎs\u0088«õq\u001cÐúXOn¹¾\u0017\u0011\u0092é\u000bÙ¬GGm¬úW]\tlâ1\u0092@ü\u000fèt\u0003ÎÞ\u009b\u001e\u0017g\u0005´Ðè\u0092\u0096)z,¶ûÊ«P\u0005ú\u0095E\u0015¥\"Qw\u007f\u0005m\u0002À\u0081Iÿ¨\u0081µ49ûqVÈ\u009bÒao>\u008eáý*\u0003Ö\"Ê!\tW\u0001,PNS-§Í(\u00ad\u0081\u0006\n¡|èF\u0099k\t\u001e\u0002\u0019Oh*\t]Õ\tÈå\u0004ÚÃ,l<Ï\u0097\u009c¢àtÚþ\u0090\u0086ö\u001d¶\u007fÂkëW\u001c×_3oÅ×ËÙ£4?Eã°\u008b³y\u001d\u0013ÍQx¶,yõm®È\u0085j\u0090\u008bbº\u0015³o\u001e1×¢InHðÕ×>YýX\u0099\u0080\u00832ô\u0015k\u009eþrµnùaþ°\u0015%Î$\u0086À\u00074ìó[E\u0014àè\u001bÆÙú\u008adt\u001dÜ|Ù\u009f^£¸TÑúñ\u0006Ú\r'sa*{\u0087m\u0005kâº3%Lá\u000b9Íbeå§ÏÛ¨µÕ\u001b\u0003Ø\"\u000b!1W\u0006,°NO-$ÙV¾\u008e\u0080\u0013\u0012\u008bÃã\u0014ü`\u001e\u0080{×BTãSØ6+Ü{\u009dp?6Æ\u000e\u00ad\nÛ¼IÈ±î\u00926G\u009e\f\u008e-æ§\u0089¹~¿ýB 8\u000b\\-ß<¨\u0018Ù\u000b²\b\u0011W\rcý©\u0092^rªÈ?«\u0095Ôv0WÜÈ59J\u000eçñ\u000bw&\r\u0013þ\u0019\u0091\u0011\u008eËË(p\u0088?;\u000b\nÒ¶\u0017¡*\u001aù&?æÂµdº¿\u0087UF\u0019SË^\u0083\u008f\u0083\r\f\u0086³G÷ø}ó@Ð8í\u0007ì\"\u0083nà\u001fãj>]¢û'_\"\u009b\u008f*\u0015\u0088ÞÃ^<\u009cE\u0091ZäáXýG\u0094Wg\u009e"
         .length();
      char var1 = 20;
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
                     case 0 -> 41;
                     case 1 -> 49;
                     case 2 -> 89;
                     case 3 -> 78;
                     case 4 -> 39;
                     case 5 -> 35;
                     default -> 66;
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
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "à\u0080^\u0000®P¦*\u00125\u0089ÿÕ2Ò\u009aN×zÀ.%\u0019m§\u000eÎ²ú\u008cPÚÉ_!\u0006\u008d\u0094TQÆ\u0000p\u0007E\u0086Î\u000fñ\u009e¥";
                  var4 = "à\u0080^\u0000®P¦*\u00125\u0089ÿÕ2Ò\u009aN×zÀ.%\u0019m§\u000eÎ²ú\u008cPÚÉ_!\u0006\u008d\u0094TQÆ\u0000p\u0007E\u0086Î\u000fñ\u009e¥"
                     .length();
                  var1 = '+';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }

                     a = var5;
                     e = new String[169];
                     
                     }

}
