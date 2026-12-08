package dev.purxiy.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Locale;
import java.util.function.IntPredicate;
import javax.annotation.Nullable;

public final class NumberSetting extends Setting<Double> {
   private final double min;
   private final double max;
   private final double step;
   private final NumberSetting.a format;
   @Nullable
   private NumberSetting.o slots;
   @Nullable
   private IntPredicate marked;

   public NumberSetting(String id, String name, @Nullable String description, double defaultValue, double min, double max, double step, NumberSetting.a format) {
      super(id, name, description, defaultValue);
      this.min = min;
      this.max = max;
      this.step = step;
      this.format = format;
   }

   public NumberSetting slots(NumberSetting.o slots, @Nullable IntPredicate marked) {
      this.slots = slots;
      this.marked = marked;
      return this;
   }

   @Nullable
   public NumberSetting.o slots() {
      return this.slots;
   }

   public boolean marked(int slot) {
      return this.marked != null && this.marked.test(slot);
   }

   public double min() {
      return this.min;
   }

   public double max() {
      return this.max;
   }

   public double step() {
      return this.step;
   }

   public float floatValue() {
      return this.value.floatValue();
   }

   public int intValue() {
      return (int)Math.round(this.value);
   }

   public double normalized() {
      return (this.value - this.min) / (this.max - this.min);
   }

   public void setNormalized(double t) {
      this.set(Double.valueOf(this.min + (this.max - this.min) * Math.max(0.0, Math.min(1.0, t))));
   }

   public String display() {
      return this.format.apply(this.value);
   }

   public String display(double value) {
      return this.format.apply(value);
   }

   protected Double sanitize(Double v) {
      double clamped = Math.max(this.min, Math.min(this.max, v));
      if (this.step > 0.0) {
         clamped = this.min + (double)Math.round((clamped - this.min) / this.step) * this.step;
         clamped = Math.max(this.min, Math.min(this.max, clamped));
         clamped = (double)Math.round(clamped * 1000000.0) / 1000000.0;
      }

      return clamped;
   }

   @Override
   public JsonElement save() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void load(JsonElement json) {
      if (json.isJsonPrimitive() && json.getAsJsonPrimitive().isNumber()) {
         this.set(Double.valueOf(json.getAsDouble()));
      }
   }

   @FunctionalInterface
   public interface a {
      NumberSetting.a INTEGER = v -> Integer.toString((int)Math.round(v));
      NumberSetting.a DECIMAL = v -> String.format(Locale.ROOT, "%.1f", v);
      NumberSetting.a PERCENT = v -> Math.round(v * 100.0) + "%";
      NumberSetting.a MULTIPLIER = v -> String.format(Locale.ROOT, "%.2f×", v);

      String apply(double var1);

      static NumberSetting.a unit(String unit) {
         return v -> (Math.abs(v - Math.rint(v)) < 1.0E-6 ? Integer.toString((int)Math.rint(v)) : String.format(Locale.ROOT, "%.1f", v)) + unit;
      }
   }

   public static enum o {
      HOTBAR,
      INVENTORY;
   }
}
