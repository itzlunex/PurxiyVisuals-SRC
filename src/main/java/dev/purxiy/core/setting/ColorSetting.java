package dev.purxiy.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.purxiy.ui.theme.ThemeUniforms;
import java.util.Locale;
import javax.annotation.Nullable;

public final class ColorSetting extends Setting<Integer> {
   private static final String ACCENT = "accent";
   private final boolean alpha;
   private boolean themed;
   private boolean following;

   public ColorSetting(String id, String name, @Nullable String description, int defaultValue, boolean alpha) {
      super(id, name, description, defaultValue);
      this.alpha = alpha;
   }

   public ColorSetting followsAccent() {
      this.themed = true;
      this.following = true;
      return this;
   }

   public boolean themed() {
      return this.themed;
   }

   public boolean following() {
      return this.following;
   }

   public void follow() {
      if (this.themed) {
         this.value = this.defaultValue();
         this.following = true;
      }
   }

   public boolean allowsAlpha() {
      return this.alpha;
   }

   public int argb() {
      return this.following ? ThemeUniforms.follow(this.defaultValue()) : this.value;
   }

   public Integer get() {
      return this.argb();
   }

   public void set(Integer value) {
      this.following = false;
      super.set(value);
   }

   @Override
   public boolean isDefault() {
      return this.themed ? this.following : super.isDefault();
   }

   @Override
   public void reset() {
      super.reset();
      this.following = this.themed;
   }

   public String hex() {
      int v = this.argb();
      return this.alpha && v >>> 24 != 255 ? String.format(Locale.ROOT, "#%08X", v) : String.format(Locale.ROOT, "#%06X", v & 16777215);
   }

   protected Integer sanitize(Integer value) {
      return this.alpha ? value : value | 0xFF000000;
   }

   @Override
   public JsonElement save() {
      return new JsonPrimitive(this.following ? "accent" : String.format(Locale.ROOT, "#%08X", this.value));
   }

   @Override
   public void load(JsonElement json) {
      if (json.isJsonPrimitive()) {
         String s = json.getAsString();
         if (s.equals("accent")) {
            this.follow();
            return;
         }

         s = s.replace("#", "");

         try {
            long parsed = Long.parseLong(s, 16);
            this.set((int)(s.length() <= 6 ? parsed | 4278190080L : parsed));
            if (this.themed && this.value.equals(this.defaultValue())) {
               this.following = true;
            }
         } catch (NumberFormatException var5) {
         }
      }
   }
}
