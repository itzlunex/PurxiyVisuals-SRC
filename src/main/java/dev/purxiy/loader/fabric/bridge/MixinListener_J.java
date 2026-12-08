package dev.purxiy.loader.fabric.bridge;

import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_10444;
import net.minecraft.class_10515;
import net.minecraft.class_11566;
import net.minecraft.class_11659;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_811;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import javax.annotation.Nullable;

public final class MixinListener_J {
   private static final MixinListener_Y1.x<MixinListener_J.h> listeners = MixinListener_Y1.x.create();
   public static final class_10515<MixinListener_J.v> RENDERER = new MixinListener_J.d();

   private MixinListener_J() {
   }

   public static AutoCloseable install(MixinListener_J.h handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Knife item contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean update(class_10444 state, class_1799 stack, class_811 context, @Nullable class_11566 owner) {
      return listeners.invoke(handler -> handler.update(state, stack, context, owner), false);
   }

   public static Supplier<Vector3fc[]> extents(Vector3fc[] source) {
      if (source == null) {
         return () -> new Vector3fc[0];
      }
      Vector3fc[] copy = new Vector3fc[source.length];

      for (int index = 0; index < source.length; index++) {
         copy[index] = source[index] != null ? new Vector3f(source[index]) : new Vector3f();
      }

      return () -> copy;
   }

   private static final class d implements class_10515<MixinListener_J.v> {
      public void method_65694(@Nullable MixinListener_J.v look, class_811 context, class_4587 poses, class_11659 collector, int light, int overlay, boolean foil, int outline) {
         MixinListener_J.listeners.invoke(handler -> {
            handler.submit(look, context, poses, collector, light, overlay, foil, outline);
            return null;
         }, null);
      }

      public void method_72175(Consumer<Vector3fc> consumer) {
      }

      @Nullable
      public MixinListener_J.v method_65695(class_1799 stack) {
         return null;
      }
   }

   public interface h {
      boolean update(class_10444 var1, class_1799 var2, class_811 var3, @Nullable class_11566 var4);

      void submit(@Nullable MixinListener_J.v var1, class_811 var2, class_4587 var3, class_11659 var4, int var5, int var6, boolean var7, int var8);
   }

   public static record v(int model, String finish, String camo, int great) {
   }
}
