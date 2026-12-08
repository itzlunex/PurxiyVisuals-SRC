package dev.purxiy.loader.fabric;

import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_634;

public final class FabricHelper_X {
   private FabricHelper_X() {
   }

   public static List<String> knownNames() {
      class_634 player = class_310.method_1551().method_1562();
      return player == null ? List.of() : player.method_2880().stream().map(p -> p.method_2966().name()).sorted().toList();
   }
}
