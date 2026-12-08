package dev.purxiy.features.roles;

final class RolesHelper_T implements dev.purxiy.loader.fabric.FabricListener_C.p {
   private final RolesISO885912 I;

   RolesHelper_T(RolesModule var1) {
      this.I = new RolesISO885912(var1);
   }

   @Override
   public float height() {
      return 196.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.I.render(var1, var2, var3, var4, var5);
   }
}
