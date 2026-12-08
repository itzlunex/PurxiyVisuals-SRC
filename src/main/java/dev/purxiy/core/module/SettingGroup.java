package dev.purxiy.core.module;

import dev.purxiy.core.setting.ColorSetting;
import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.core.setting.IntSetting;
import dev.purxiy.core.setting.Setting;
import dev.purxiy.ui.screen.ScreenListener_T;
import dev.purxiy.loader.fabric.FabricProfile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public class SettingGroup {
   public static final int NO_KEY = -1;
   private final String id;
   private final String name;
   private final String description;
   private final String icon;
   private final ModuleCategory category;
   private final List<Setting<?>> settings = new ArrayList<>();
   private final Map<Setting<?>, String> sections = new IdentityHashMap<>();
   @Nullable
   private String pendingSection;
   private final boolean toggleable;
   private final boolean inEdition;
   private boolean enabled;
   private boolean onByDefault;
   private boolean previewing;
   private int key = -1;

   public SettingGroup(String id, String name, String description, String icon, ModuleCategory category) {
      this(id, name, description, icon, category, true);
   }

   protected SettingGroup(String id, String name, String description, String icon, ModuleCategory category, boolean toggleable) {
      this.id = id;
      this.name = name;
      this.description = description;
      this.icon = icon;
      this.category = category;
      this.toggleable = toggleable;
      this.inEdition = true;
   }

   public String id() {
      return this.id;
   }

   public String name() {
      return this.name;
   }

   public String description() {
      return this.description;
   }

   public String icon() {
      return this.icon;
   }

   public ModuleCategory category() {
      return this.category;
   }

   public boolean toggleable() {
      return this.toggleable;
   }

   public boolean enabled() {
      return this.toggleable && this.inEdition && (this.enabled || this.previewing) && FabricProfile.allowed();
   }

   public boolean switchedOn() {
      return this.toggleable && this.enabled;
   }

   public void setEnabled(boolean enabled) {
      if (this.toggleable && this.enabled != enabled) {
         boolean was = this.enabled();
         this.enabled = enabled;
         this.changed(was);
      }
   }

   public void setPreviewing(boolean previewing) {
      if (this.toggleable && this.previewing != previewing) {
         boolean was = this.enabled();
         this.previewing = previewing;
         this.changed(was);
      }
   }

   public void licenceChanged(boolean was) {
      this.changed(was);
   }

   private void changed(boolean was) {
      if (this.enabled() != was) {
         if (this.enabled()) {
            this.onEnable();
         } else {
            this.onDisable();
         }
      }
   }

   public void toggle() {
      this.setEnabled(!this.enabled);
   }

   public int key() {
      return this.key;
   }

   public boolean keybindToggles() {
      return true;
   }

   @Nullable
   public ScreenListener_T studio() {
      return null;
   }

   public void setKey(int key) {
      this.key = key;
   }

   public List<Setting<?>> settings() {
      return Collections.unmodifiableList(this.settings);
   }

   @Nullable
   public Setting<?> setting(String id) {
      for (Setting<?> setting : this.settings) {
         if (setting.id().equals(id)) {
            return setting;
         }
      }

      return null;
   }

   @Nullable
   public String sectionBefore(Setting<?> setting) {
      return this.sections.get(setting);
   }

   protected void enabledByDefault() {
      this.enabled = true;
      this.onByDefault = true;
   }

   public boolean onByDefault() {
      return this.onByDefault;
   }

   protected void onEnable() {
   }

   protected void onDisable() {
   }

   protected <S extends Setting<?>> S add(S setting) {
      this.settings.add(setting);
      if (this.pendingSection != null) {
         this.sections.put(setting, this.pendingSection);
         this.pendingSection = null;
      }

      return setting;
   }

   protected SettingGroup section(String title) {
      this.pendingSection = title;
      return this;
   }

   public dev.purxiy.core.setting.BooleanSetting bool(String id, String name, @Nullable String description, boolean value) {
      return this.add(new dev.purxiy.core.setting.BooleanSetting(id, name, description, value));
   }

   public NumberSetting number(String id, String name, @Nullable String description, double value, double min, double max, double step, NumberSetting.a format) {
      return this.add(new NumberSetting(id, name, description, value, min, max, step, format));
   }

   public dev.purxiy.core.setting.ModeSetting mode(String id, String name, @Nullable String description, String value, String... modes) {
      return this.add(new dev.purxiy.core.setting.ModeSetting(id, name, description, value, List.of(modes)));
   }

   public ColorSetting color(String id, String name, @Nullable String description, int argb, boolean alpha) {
      return this.add(new ColorSetting(id, name, description, argb, alpha));
   }

   public IntSetting keybind(String id, String name, @Nullable String description) {
      return this.add(new IntSetting(id, name, description));
   }
}
