package dev.purxiy.features.sky;

import dev.purxiy.loader.fabric.FabricListener_C;

final class SkyHelper_T implements FabricListener_C.p {
   private final SkyISO885912 M;

   SkyHelper_T(SkyModule var1) {
      this.M = new SkyISO885912(var1);
   }

   @Override
   public float height() {
      return SkyISO885912.k;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.M.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.M.mouseDown(var1, var2, var3);
   }
}
