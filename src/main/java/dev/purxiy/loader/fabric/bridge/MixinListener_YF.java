package dev.purxiy.loader.fabric.bridge;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_437;
import org.joml.Matrix4fc;
import org.joml.Vector3fc;

public final class MixinListener_YF {
   public static final int GROUND = 0;
   public static final int WATER = 1;
   public static final int TREE = 2;
   private static final MixinListener_Y1.x<MixinListener_YF.l> draws = MixinListener_Y1.x.create();

   private MixinListener_YF() {
   }

   public static AutoCloseable install(MixinListener_YF.l draw) {
      return draws.subscribe(0, draw);
   }

   public static void draw(class_437 screen, MixinListener_YF.z stage) {
      draws.invoke(draw -> {
         draw.draw(screen, stage);
         return null;
      }, null);
   }

   @FunctionalInterface
   public interface l {
      void draw(class_437 var1, MixinListener_YF.z var2);
   }

   public interface z {
      Matrix4fc viewProj();

      Matrix4fc projection();

      Vector3fc eye();

      Vector3fc right();

      Vector3fc up();

      Vector3fc forward();

      GpuTextureView depth();

      float trace(float var1, float var2, float var3, float var4, int[] var5);

      float ground(float var1, float var2);

      float dark();

      boolean settled();
   }
}
