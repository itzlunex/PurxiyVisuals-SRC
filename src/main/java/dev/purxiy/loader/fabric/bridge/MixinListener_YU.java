package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_898;

public final class MixinListener_YU {
   private static final MixinListener_Y1.x<MixinListener_YU.b> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YU.b handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean render(
      class_742 player, class_1268 hand, class_1799 stack, float attack, float equip, class_4587 poses, class_11659 collector, int light, class_898 dispatcher
   ) {
      return listeners.invoke(handler -> handler.render(player, hand, stack, attack, equip, poses, collector, light, dispatcher), false);
   }

   public interface b {
      boolean render(class_742 var1, class_1268 var2, class_1799 var3, float var4, float var5, class_4587 var6, class_11659 var7, int var8, class_898 var9);
   }
}
