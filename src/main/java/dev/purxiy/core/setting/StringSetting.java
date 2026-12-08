package dev.purxiy.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import javax.annotation.Nullable;

public final class StringSetting extends Setting<String> {
   private final int maxLength;
   @Nullable
   private String placeholder;
   private boolean masked;
   private boolean colorCodes;

   public StringSetting(String id, String name, @Nullable String description, String defaultValue, int maxLength) {
      super(id, name, description, defaultValue);
      this.maxLength = maxLength;
   }

   public int maxLength() {
      return this.maxLength;
   }

   public StringSetting placeholder(String placeholder) {
      this.placeholder = placeholder;
      return this;
   }

   @Nullable
   public String placeholder() {
      return this.placeholder;
   }

   public StringSetting masked() {
      this.masked = true;
      return this;
   }

   public boolean isMasked() {
      return this.masked;
   }

   public StringSetting colorCodes() {
      this.colorCodes = true;
      return this;
   }

   public boolean hasColorCodes() {
      return this.colorCodes;
   }

   protected String sanitize(String value) {
      StringBuilder clean = new StringBuilder(Math.min(value.length(), this.maxLength));
      int i = 0;

      while (i < value.length()) {
         int cp = value.codePointAt(i);
         i += Character.charCount(cp);
         if (cp != 10 && cp != 13 && cp != 9) {
            if (Character.isISOControl(cp)) {
               continue;
            }
         } else {
            cp = 32;
         }

         if (clean.length() + Character.charCount(cp) > this.maxLength) {
            break;
         }

         clean.appendCodePoint(cp);
      }

      return clean.toString();
   }

   @Override
   public JsonElement save() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void load(JsonElement json) {
      if (json.isJsonPrimitive()) {
         this.set(json.getAsString());
      }
   }
}
