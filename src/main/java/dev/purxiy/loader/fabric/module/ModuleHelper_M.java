package dev.purxiy.loader.fabric.module;

import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import java.util.EnumMap;
import java.util.function.Supplier;
import net.minecraft.class_1309;

public final class ModuleHelper_M {
   private static final EnumMap<ModuleHelper_M.l, MixinListener_Y1.x<Supplier<class_1309>>> channels = new EnumMap<>(ModuleHelper_M.l.class);

   private ModuleHelper_M() {
   }

   public static AutoCloseable install(ModuleHelper_M.l kind, Supplier<class_1309> query) {
      return channels.get(kind).subscribe(0, query);
   }

   public static class_1309 current(ModuleHelper_M.l kind) {
      return channels.get(kind).invoke(Supplier::get, null);
   }

   static {
      for (ModuleHelper_M.l kind : ModuleHelper_M.l.values()) {
         channels.put(kind, MixinListener_Y1.x.create());
      }
   }

   public static enum l {
      MACE,
      LANCE,
      AURA;
   }
}
