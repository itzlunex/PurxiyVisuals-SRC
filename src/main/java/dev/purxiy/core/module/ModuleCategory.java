package dev.purxiy.core.module;

public enum ModuleCategory {
   PROFILE("Profile", "circle-user-round", "Your story, written in starlight"),
   COMBAT("Combat", "swords", "Precision and awareness in every fight"),
   MOVEMENT("Movement", "wind", "Move exactly the way you want"),
   RENDER("Render", "eye", "See the world in a different light"),
   PLAYER("Player", "user", "Tweaks for you and your character"),
   WORLD("World", "globe", "Know more about the world around you"),
   UTILITY("Utility", "wrench", "Small comforts that add up"),
   HUD("HUD", "layout-dashboard", "Everything that lives on your screen"),
   COSMETICS("Cosmetics", "sparkles", "Look the part"),
   CLIENT("Client", "settings", "Make Purxiy feel like yours"),
   CONFIGS("Configs", "layers", "Save your setups and switch between them");

   public final String displayName;
   public final String icon;
   public final String tagline;

   private ModuleCategory(String displayName, String icon, String tagline) {
      this.displayName = displayName;
      this.icon = icon;
      this.tagline = tagline;
   }
}
