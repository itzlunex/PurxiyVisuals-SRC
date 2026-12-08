package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_591;

public final class MixinListener_Y extends class_3887<class_10055, class_591> {
   private static final MixinListener_Y1.x<MixinListener_Y.c> layers = MixinListener_Y1.x.create();

   public static AutoCloseable install(int priority, MixinListener_Y.c layer) {
      return layers.subscribe(priority, layer);
   }

   public MixinListener_Y(class_3883<class_10055, class_591> parent) {
      super(parent);
   }

   public void method_4199(class_4587 poses, class_11659 collector, int light, class_10055 state, float yaw, float pitch) {
      layers.invoke(layer -> {
         layer.draw((class_591)this.method_17165(), poses, collector, light, state, yaw, pitch);
         return null;
      }, null);
   }

   @FunctionalInterface
   public interface c {
      void draw(class_591 var1, class_4587 var2, class_11659 var3, int var4, class_10055 var5, float var6, float var7);
   }
}
