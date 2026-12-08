package dev.purxiy.core.module;

import dev.purxiy.loader.fabric.FabricProfile;
import java.util.List;

public final class ModuleRegistry {
   public static final FabricProfile.v HUD = FabricProfile.hud();
   public static final FabricProfile.j PROFILE = (FabricProfile.j)FabricProfile.byId("profile");
   public static final FabricProfile.g INTERFACE = (FabricProfile.g)FabricProfile.byId("interface");
   public static final FabricProfile.x SOUND = (FabricProfile.x)FabricProfile.byId("sound");
   public static final FabricProfile.t MOTION = (FabricProfile.t)FabricProfile.byId("motion");
   public static final FabricProfile.d HOME = (FabricProfile.d)FabricProfile.byId("main_menu");
   public static final SettingGroup NICK_HIDER = FabricProfile.byId("nick_hider");

   private ModuleRegistry() {
   }

   public static List<SettingGroup> all() {
      return FabricProfile.all();
   }

   public static SettingGroup byId(String id) {
      return FabricProfile.byId(id);
   }

   public static List<SettingGroup> of(ModuleCategory category) {
      return all().stream().filter(m -> m.category() == category).toList();
   }

   public static List<ModuleCategory> shownCategories() {
      return FabricProfile.categories();
   }

   public static boolean shown(ModuleCategory category) {
      return shownCategories().contains(category);
   }
}
