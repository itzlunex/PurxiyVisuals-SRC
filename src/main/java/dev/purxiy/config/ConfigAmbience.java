package dev.purxiy.config;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

final class ConfigAmbience {
   private static final Set<String> HEAVY = Set.of(
      "sky", "ambience", "bokeh", "glass", "mist", "weather", "chroma", "cyberspace", "radiance", "afterglow", "shockwave", "xray", "cute_world"
   );
   private static final Set<String> CREATOR = Set.of("nick_hider", "hud_hider");
   private static final Set<String> SMP = Set.of("coordinates", "direction", "session_time", "mounts");

   private ConfigAmbience() {
   }

   static List<String> of(Collection<String> modules) {
      int combat = 0;
      int looks = 0;
      int heavy = 0;
      int smp = 0;
      boolean creator = false;

      for (String id : modules) {
         dev.purxiy.core.module.SettingGroup module = dev.purxiy.core.module.ModuleRegistry.byId(id);
         if (module != null && module.toggleable()) {
            dev.purxiy.core.module.ModuleCategory category = module.category();
            if (category == dev.purxiy.core.module.ModuleCategory.COMBAT) {
               combat++;
            } else if (category == dev.purxiy.core.module.ModuleCategory.RENDER || category == dev.purxiy.core.module.ModuleCategory.COSMETICS) {
               looks++;
            }

            heavy += HEAVY.contains(id) ? 1 : 0;
            smp += SMP.contains(id) ? 1 : 0;
            creator |= CREATOR.contains(id);
         }
      }

      List<String> tags = new ArrayList<>();
      if (combat >= 2) {
         tags.add("PvP");
      }

      if (heavy >= 2 || looks >= 4) {
         tags.add("Visuals");
      }

      if (heavy == 0 && !modules.isEmpty()) {
         tags.add("FPS");
      }

      if (smp >= 2) {
         tags.add("SMP");
      }

      if (creator) {
         tags.add("Creator");
      }

      if (modules.size() <= 6) {
         tags.add("Minimal");
      }

      return tags;
   }
}
