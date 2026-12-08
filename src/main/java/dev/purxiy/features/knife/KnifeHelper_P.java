package dev.purxiy.features.knife;

import net.minecraft.class_1799;
import javax.annotation.Nullable;

public final class KnifeHelper_P {
   private KnifeHelper_P() {
   }

   @Nullable
   public static KnifeListener_H of(class_1799 var0) {
      return var0.method_7960() ? null : KnifeKatana.wieldable(var0);
   }
}
