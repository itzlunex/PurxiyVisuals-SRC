package dev.purxiy.features.hand;

import dev.purxiy.loader.fabric.FabricListener_C;

final class HandHelper_T implements FabricListener_C.p {
   private final HandPlacement m;

   HandHelper_T(HandMovementModule var1) {
      this.m = new HandPlacement(var1);
   }

   @Override
   public float height() {
      return 100.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.m.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return var3 == 0 && this.m.mouseDown(var1, var2);
   }
}
