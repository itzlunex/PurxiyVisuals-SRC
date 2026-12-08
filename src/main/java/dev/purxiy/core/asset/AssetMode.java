package dev.purxiy.core.asset;

public enum AssetMode {
   MENU,
   ORBIT,
   HOVER,
   TOGGLE,
   PANEL,
   CASCADE;

   public float speed() {
      return dev.purxiy.loader.fabric.bridge.RenderBridge.motion(this.name());
   }

   public float dt(float dt) {
      return dt * this.speed();
   }

   public static float stagger(float seconds) {
      return reduced() ? 0.0F : seconds / CASCADE.speed();
   }

   public static boolean reduced() {
      return dev.purxiy.loader.fabric.bridge.RenderBridge.reducedMotion();
   }
}
