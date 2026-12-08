package dev.purxiy.core.asset;

public final class AssetHelper_O {
   private static final float STEP = 0.004166667F;
   private float value;
   private float velocity;
   private float target;
   private final float stiffness;
   private final float damping;

   public AssetHelper_O(float initial, float stiffness, float damping) {
      this.value = initial;
      this.target = initial;
      this.stiffness = stiffness;
      this.damping = damping;
   }

   public static AssetHelper_O smooth(float initial) {
      return new AssetHelper_O(initial, 220.0F, 30.0F);
   }

   public static AssetHelper_O snappy(float initial) {
      return new AssetHelper_O(initial, 420.0F, 30.0F);
   }

   public static AssetHelper_O bouncy(float initial) {
      return new AssetHelper_O(initial, 260.0F, 14.0F);
   }

   public AssetHelper_O target(float target) {
      this.target = target;
      return this;
   }

   public AssetHelper_O snap(float value) {
      this.value = value;
      this.target = value;
      this.velocity = 0.0F;
      return this;
   }

   public AssetHelper_O impulse(float velocity) {
      this.velocity += velocity;
      return this;
   }

   public float update(float dt) {
      dt = Math.min(dt, 0.1F);

      while (dt > 0.0F) {
         float h = Math.min(dt, 0.004166667F);
         float force = -this.stiffness * (this.value - this.target) - this.damping * this.velocity;
         this.velocity += force * h;
         this.value = this.value + this.velocity * h;
         dt -= h;
      }

      if (this.settled()) {
         this.value = this.target;
         this.velocity = 0.0F;
      }

      return this.value;
   }

   public float value() {
      return this.value;
   }

   public float target() {
      return this.target;
   }

   public boolean settled() {
      return Math.abs(this.value - this.target) < 1.0E-4F && Math.abs(this.velocity) < 0.001F;
   }
}
