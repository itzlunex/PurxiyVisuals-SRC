package dev.purxiy.features.mount;

import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;

public final class MountHelper_X {
   private static final ThreadLocal<MountHelper_X.k> H = new ThreadLocal<>();

   private MountHelper_X() {
   }

   public static class_239 pick(class_1297 var0, float var1, Supplier<class_239> var2) {
      if (MountSounds2.driving() && var0 == class_310.method_1551().field_1724) {
         MountHelper_X.k var3 = H.get();
         H.set(new MountHelper_X.k(var0, var1));

         class_239 var4;
         try {
            var4 = (class_239)var2.get();
         } finally {
            if (var3 == null) {
               H.remove();
            } else {
               H.set(var3);
            }
         }

         return var4;
      } else {
         return (class_239)var2.get();
      }
   }

   public static boolean applies(class_1297 var0) {
      MountHelper_X.k var1 = H.get();
      return var1 != null && var1.c == var0;
   }

   public static class_243 view(class_1297 var0) {
      float var1 = H.get().t;
      return var0.method_5631(var0.method_5695(var1), var0.method_5705(var1) + MountSounds2.cameraYawOffset(var1));
   }

   public static class_243 eye(class_1297 var0, class_243 var1) {
      if (!MountPipeline.cockpitActive()) {
         return var1;
      } else {
         float var2 = H.get().t;
         class_243 var3 = var0.method_30950(var2).method_1031(0.0, (double)var0.method_5751(), 0.0);
         return var3.method_35590(MountPipeline.cockpitPosition(var2), (double)MountSounds2.boarding(var2));
      }
   }

   private static record k(class_1297 c, float t) {
      public class_1297 camera() {
         return this.c;
      }

      public float delta() {
         return this.t;
      }
   }
}
