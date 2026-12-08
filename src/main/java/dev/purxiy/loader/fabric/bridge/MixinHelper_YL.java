package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_1944;
import net.minecraft.class_2338;

public final class MixinHelper_YL {
   private final long[] positions;
   private final byte[] sky;
   private final byte[] block;

   public MixinHelper_YL(long[] positions, byte[] sky, byte[] block) {
      if (positions.length <= 32768 && positions.length == sky.length && sky.length == block.length) {
         this.positions = (long[])positions.clone();
         this.sky = (byte[])sky.clone();
         this.block = (byte[])block.clone();
      } else {
         throw new IllegalArgumentException("Invalid section light snapshot");
      }
   }

   public int at(class_1944 layer, class_2338 position) {
      long key = position.method_10063();

      for (int i = 0; i < this.positions.length; i++) {
         if (this.positions[i] == key) {
            return layer == class_1944.field_9284 ? this.sky[i] : this.block[i];
         }
      }

      return -1;
   }
}
