package dev.purxiy.core.setting;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;
import javax.annotation.Nullable;

public abstract class Setting<T> {
   private final String id;
   private final String name;
   @Nullable
   private final String description;
   private final T defaultValue;
   protected T value;
   private BooleanSupplier visible = () -> true;

   protected Setting(String id, String name, @Nullable String description, T defaultValue) {
      this.id = id;
      this.name = name;
      this.description = description;
      this.defaultValue = defaultValue;
      this.value = defaultValue;
   }

   public String id() {
      return this.id;
   }

   public String name() {
      return this.name;
   }

   @Nullable
   public String description() {
      return this.description;
   }

   public T get() {
      return this.value;
   }

   public void set(T value) {
      this.value = this.sanitize(value);
   }

   public T defaultValue() {
      return this.defaultValue;
   }

   public boolean isDefault() {
      return this.value.equals(this.defaultValue);
   }

   public void reset() {
      this.value = this.defaultValue;
   }

   public Setting<T> visibleWhen(BooleanSupplier condition) {
      this.visible = condition;
      return this;
   }

   public boolean visible() {
      return this.visible.getAsBoolean();
   }

   protected T sanitize(T value) {
      return value;
   }

   public abstract JsonElement save();

   public abstract void load(JsonElement var1);
}
