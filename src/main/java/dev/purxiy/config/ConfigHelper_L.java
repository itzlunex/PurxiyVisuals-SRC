package dev.purxiy.config;

import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;

public final class ConfigHelper_L {
   private static final float HUE_FROM = 240.0F;
   private static final float HUE_TO = 338.0F;
   public final String id;
   public String name;
   public String author;
   public String description;
   public final Set<String> modules;
   @Nullable
   public JsonObject settings;
   public String[] tags;
   public final ConfigHelper_L.t source;
   public final long created;
   public long edited;
   public int likes;
   public int downloads;
   public boolean liked;
   public boolean featured;
   public boolean added;
   public boolean own;
   public float hue;
   @Nullable
   public String photo;
   @Nullable
   public String code;
   @Nullable
   public String origin;
   public long synced;
   @Nullable
   public String syncedPhoto;
   @Nullable
   private ConfigHelper_N.a figure;

   ConfigHelper_L(String id, String name, String author, String description, Collection<String> modules, String[] tags, ConfigHelper_L.t source, long created, float hue) {
      this.id = id;
      this.name = name;
      this.author = author;
      this.description = description;
      this.modules = new LinkedHashSet<>(modules);
      this.tags = tags;
      this.source = source;
      this.created = created;
      this.edited = created;
      this.hue = hue;
   }

   static ConfigHelper_L create(String name, String author, String description, Collection<String> modules, ConfigHelper_L.t source) {
      long now = System.currentTimeMillis();
      return new ConfigHelper_L(UUID.randomUUID().toString(), name, author, description, modules, new String[0], source, now, hueOf(name));
   }

   static float hueOf(String name) {
      int h = name.toLowerCase(Locale.ROOT).hashCode() * -1640531535;
      return (float)(h >>> 8 & 65535) / 65535.0F;
   }

   public boolean mine() {
      return this.source != ConfigHelper_L.t.COMMUNITY;
   }

   void modulesChanged() {
      this.figure = null;
   }

   ConfigHelper_N.a figure() {
      if (this.figure == null) {
         this.figure = ConfigHelper_N.figure(this.modules);
      }

      return this.figure;
   }

   public int moduleCount() {
      int n = 0;

      for (String id : this.modules) {
         dev.purxiy.core.module.SettingGroup module = dev.purxiy.core.module.ModuleRegistry.byId(id);
         if (module != null && module.toggleable()) {
            n++;
         }
      }

      return n;
   }

   public int accent() {
      return dev.purxiy.ui.theme.ThemeUniforms.tint(hsv(240.0F + 98.0F * this.hue, 0.58F, 1.0F));
   }

   int accentDeep() {
      float h = 240.0F + 98.0F * this.hue;
      return dev.purxiy.ui.theme.ThemeUniforms.tint(hsv(h - 34.0F, 0.78F, 0.92F));
   }

   int night() {
      return dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(-16120041), this.accentDeep(), 0.2F);
   }

   static int hsv(float degrees, float s, float v) {
      float h = (degrees % 360.0F + 360.0F) % 360.0F / 60.0F;
      int i = (int)Math.floor((double)h);
      float f = h - (float)i;
      float p = v * (1.0F - s);
      float q = v * (1.0F - s * f);
      float t = v * (1.0F - s * (1.0F - f));
      float r;
      float g;
      float b;
      switch (i) {
         case 0:
            r = v;
            g = t;
            b = p;
            break;
         case 1:
            r = q;
            g = v;
            b = p;
            break;
         case 2:
            r = p;
            g = v;
            b = t;
            break;
         case 3:
            r = p;
            g = q;
            b = v;
            break;
         case 4:
            r = t;
            g = p;
            b = v;
            break;
         default:
            r = v;
            g = p;
            b = q;
      }

      return dev.purxiy.gfx.GfxHelper_L.argb(1.0F, r, g, b);
   }

   boolean unsynced() {
      return this.code == null || this.synced != this.edited || !Objects.equals(this.syncedPhoto, this.photo);
   }

   public static enum t {
      SAVED,
      PASTED,
      FILE,
      ADDED,
      COMMUNITY;
   }
}
