package dev.purxiy.stats;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public final class StatsStart {
   static final int MAX_POINTS = 6000;
   static final int MAX_SEGMENTS = 400;
   public final long start;
   public final String place;
   public final List<StatsStart.y> segments = new ArrayList<>();
   public final List<StatsStart.b> marks = new ArrayList<>();
   private int points;

   public StatsStart(long start, String place) {
      this.start = start;
      this.place = place;
   }

   void add(String dimension, float x, float z, int time, boolean jump) {
      StatsStart.y last = this.segments.isEmpty() ? null : this.segments.getLast();
      if (last == null || jump || !last.dimension.equals(dimension)) {
         if (last != null && last.size() < 2) {
            this.points = this.points - this.segments.removeLast().size();
         }

         last = new StatsStart.y(dimension);
         this.segments.add(last);
      }

      last.add(x, z, time);
      this.points++;
      if (this.points > 6000) {
         for (StatsStart.y segment : this.segments) {
            segment.halve();
         }

         this.points = this.count();
      }

      while (this.segments.size() > 400) {
         this.points = this.points - this.segments.removeFirst().size();
      }
   }

   void mark(String type, String dimension, float x, float z, int time) {
      if (this.marks.size() < 256) {
         this.marks.add(new StatsStart.b(type, dimension, x, z, time));
      }
   }

   public int points() {
      return this.points;
   }

   private int count() {
      int n = 0;

      for (StatsStart.y segment : this.segments) {
         n += segment.size();
      }

      return n;
   }

   public double length() {
      double length = 0.0;

      for (StatsStart.y segment : this.segments) {
         length += segment.length();
      }

      return length;
   }

   public int duration() {
      int last = 0;

      for (StatsStart.y segment : this.segments) {
         if (segment.size() > 0) {
            last = Math.max(last, segment.times.getInt(segment.size() - 1));
         }
      }

      return last;
   }

   @Nullable
   public String mainDimension() {
      Map<String, double[]> lengths = new HashMap<>(4);

      for (StatsStart.y segment : this.segments) {
         lengths.computeIfAbsent(segment.dimension, dimension -> new double[1])[0] += segment.length() + 0.001 * (double)segment.size();
      }

      String best = null;
      double bestLength = -1.0;

      for (StatsStart.y segment : this.segments) {
         double length = lengths.get(segment.dimension)[0];
         if (length > bestLength) {
            bestLength = length;
            best = segment.dimension;
         }
      }

      return best;
   }

   JsonObject save() {
      JsonObject o = new JsonObject();
      o.addProperty("start", this.start);
      o.addProperty("place", this.place);
      JsonArray segments = new JsonArray();

      for (StatsStart.y segment : this.segments) {
         if (segment.size() != 0) {
            JsonObject s = new JsonObject();
            s.addProperty("dim", segment.dimension);
            JsonArray points = new JsonArray();

            for (int i = 0; i < segment.size(); i++) {
               points.add((double)Math.round(segment.xs.getFloat(i) * 10.0F) / 10.0);
               points.add((double)Math.round(segment.zs.getFloat(i) * 10.0F) / 10.0);
               points.add(segment.times.getInt(i));
            }

            s.add("p", points);
            segments.add(s);
         }
      }

      o.add("segments", segments);
      JsonArray marks = new JsonArray();

      for (StatsStart.b mark : this.marks) {
         JsonObject m = new JsonObject();
         m.addProperty("type", mark.type());
         m.addProperty("dim", mark.dimension());
         m.addProperty("x", (double)Math.round(mark.x() * 10.0F) / 10.0);
         m.addProperty("z", (double)Math.round(mark.z() * 10.0F) / 10.0);
         m.addProperty("t", mark.time());
         marks.add(m);
      }

      o.add("marks", marks);
      return o;
   }

   @Nullable
   static StatsStart load(JsonObject o) {
      try {
         StatsStart journey = new StatsStart(o.get("start").getAsLong(), o.has("place") ? o.get("place").getAsString() : "");
         if (o.has("segments")) {
            for (JsonElement element : o.getAsJsonArray("segments")) {
               JsonObject s = element.getAsJsonObject();
               StatsStart.y segment = new StatsStart.y(s.get("dim").getAsString());
               JsonArray points = s.getAsJsonArray("p");

               for (int i = 0; i + 2 < points.size(); i += 3) {
                  segment.add(points.get(i).getAsFloat(), points.get(i + 1).getAsFloat(), points.get(i + 2).getAsInt());
               }

               if (segment.size() > 0) {
                  journey.segments.add(segment);
               }
            }

            journey.points = journey.count();
         }

         if (o.has("marks")) {
            for (JsonElement element : o.getAsJsonArray("marks")) {
               JsonObject m = element.getAsJsonObject();
               journey.marks
                  .add(
                     new StatsStart.b(m.get("type").getAsString(), m.get("dim").getAsString(), m.get("x").getAsFloat(), m.get("z").getAsFloat(), m.get("t").getAsInt())
                  );
            }
         }

         return journey;
      } catch (RuntimeException var8) {
         return null;
      }
   }

   public static record b(String type, String dimension, float x, float z, int time) {
      public static final String DEATH = "death";
      public static final String KILL = "kill";
   }

   public static final class y {
      public final String dimension;
      public final FloatArrayList xs = new FloatArrayList();
      public final FloatArrayList zs = new FloatArrayList();
      public final IntArrayList times = new IntArrayList();
      private double length;

      y(String dimension) {
         this.dimension = dimension;
      }

      public int size() {
         return this.xs.size();
      }

      void add(float x, float z, int time) {
         int n = this.xs.size();
         if (n > 0) {
            double dx = (double)(x - this.xs.getFloat(n - 1));
            double dz = (double)(z - this.zs.getFloat(n - 1));
            this.length = this.length + Math.sqrt(dx * dx + dz * dz);
         }

         this.xs.add(x);
         this.zs.add(z);
         this.times.add(time);
      }

      void halve() {
         int n = this.size();
         int kept = 0;

         for (int i = 0; i < n; i++) {
            if (i % 2 == 0 || i == n - 1) {
               this.xs.set(kept, this.xs.getFloat(i));
               this.zs.set(kept, this.zs.getFloat(i));
               this.times.set(kept, this.times.getInt(i));
               kept++;
            }
         }

         this.xs.size(kept);
         this.zs.size(kept);
         this.times.size(kept);
         this.length = this.measure();
      }

      public double length() {
         return this.length;
      }

      private double measure() {
         double length = 0.0;

         for (int i = 1; i < this.size(); i++) {
            double dx = (double)(this.xs.getFloat(i) - this.xs.getFloat(i - 1));
            double dz = (double)(this.zs.getFloat(i) - this.zs.getFloat(i - 1));
            length += Math.sqrt(dx * dx + dz * dz);
         }

         return length;
      }
   }
}
