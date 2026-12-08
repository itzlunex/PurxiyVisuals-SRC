package dev.purxiy.features.creamykeys;

import dev.purxiy.loader.fabric.FabricListener_C;

final class CreamykeysHelper_Z implements FabricListener_C.p {
   private final CreamykeysSoundStyle u;

   CreamykeysHelper_Z(CreamyKeysModule var1) {
      this.u = new CreamykeysSoundStyle(var1);
   }

   @Override
   public float height() {
      return 360.0F;
   }

   @Override
   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      this.u.render(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      return this.u.mouseDown(var1, var2, var3);
   }
}
