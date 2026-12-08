package dev.purxiy.features.mount;

final class MountHelper_P {
   private static float N;

   private MountHelper_P() {
   }

   static void apply(MountPipeline3.v var0, MountModule var1, MountVehicles.w var2, float var3, float var4, float var5, float var6) {
      boolean var7 = var1.V.enabled() && MountSounds2.mounted();
      boolean var8 = var2.kind() == MountVehicles.k.g;
      float var9 = var7 ? MountSounds2.startup(var6) : 0.0F;
      float var10 = 1.0F - Math.clamp(Math.max(var3 * var4, var5 * 0.8F) * 1.6F - 0.25F, 0.0F, 1.0F);
      N = N + ((float)(var7 && var10 > 0.35F ? 1 : 0) - N) * 0.08F;
      var0.S = var8 ? 0.0F : var9;
      var0.q = var8 ? 0.0F : N * var9;
      var0.j = var8 ? 0.0F : var9 * Math.max(0.55F, N);
      var0.m = var8 ? 0.0F : (var7 ? MountSounds2.brake(var6) * var9 : 0.0F);
      float var11 = MountSounds2.steering(var6);
      boolean var12 = (MountSounds2.indicatorClock() + var6 * 0.05F) % 0.8F < 0.42F;
      var0.C = var7 && var11 > 0.22F && var12 ? 1.0F : 0.0F;
      var0.a = var7 && var11 < -0.22F && var12 ? 1.0F : 0.0F;
      var0.f = var7 && MountSounds2.dashboardGear() == -1 ? 1.0F : 0.0F;
      var0.F = var7 ? var10 : 0.0F;
      if (MountDrawn.K == null) {
         var0.S = 0.0F;
      }
   }

   static float headlights() {
      return N;
   }
}
