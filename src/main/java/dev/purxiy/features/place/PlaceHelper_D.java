package dev.purxiy.features.place;

import dev.purxiy.loader.fabric.FabricListener_C;

final class PlaceHelper_D implements FabricListener_C.p {
   private final PlaceCLICKTOBUILDAGAIN s;

   PlaceHelper_D(PlaceAnimationModule var1) {
      this.s = new PlaceCLICKTOBUILDAGAIN(var1);
   }

   @Override
   public float height() {
      return 214.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.s.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.s.mouseDown(var1, var2, var3);
   }
}
