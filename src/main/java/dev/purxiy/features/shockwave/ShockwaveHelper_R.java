package dev.purxiy.features.shockwave;

import dev.purxiy.loader.fabric.FabricListener_C;

final class ShockwaveHelper_R implements FabricListener_C.p {
   private final ShockwaveCLICKTOLAND E;

   ShockwaveHelper_R(ShockwaveModule var1) {
      this.E = new ShockwaveCLICKTOLAND(var1);
   }

   @Override
   public float height() {
      return 214.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.E.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.E.mouseDown(var1, var2, var3);
   }
}
