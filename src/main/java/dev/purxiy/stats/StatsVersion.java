package dev.purxiy.stats;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import javax.annotation.Nullable;

public final class StatsVersion {
   static final int VERSION = 1;
   static final int MAX_SESSIONS = 160;
   public String name = "";
   @Nullable
   public LocalDate since;
   public final StatsPlay baseline = new StatsPlay();
   public boolean imported;
   public int importedWorlds;
   public final TreeMap<LocalDate, StatsPlay> days = new TreeMap<>();
   public final Map<String, StatsVersion.d> places = new LinkedHashMap<>();
   public final List<StatsVersion.w> sessions = new ArrayList<>();
   public double topSpeed;
   @Nullable
   public StatsStart journey;

   public StatsPlay day(LocalDate date) {
      return this.days.computeIfAbsent(date, d -> new StatsPlay());
   }

   public StatsVersion.d place(String key, String name) {
      StatsVersion.d place = this.places.computeIfAbsent(key, k -> new StatsVersion.d(name));
      place.name = name;
      return place;
   }

   void addSession(StatsVersion.w session) {
      this.sessions.add(session);

      while (this.sessions.size() > 160) {
         this.sessions.removeFirst();
      }
   }

   JsonObject save() {
      JsonObject root = new JsonObject();
      root.addProperty("version", 1);
      root.addProperty("name", this.name);
      if (this.since != null) {
         root.addProperty("since", this.since.toString());
      }

      JsonObject baseline = this.baseline.save();
      baseline.addProperty("done", this.imported);
      baseline.addProperty("worlds", this.importedWorlds);
      root.add("baseline", baseline);
      JsonObject days = new JsonObject();
      this.days.forEach((date, totals) -> {
         if (!totals.isEmpty()) {
            days.add(date.toString(), totals.save());
         }
      });
      root.add("days", days);
      JsonObject places = new JsonObject();
      this.places.forEach((key, place) -> {
         JsonObject p = new JsonObject();
         p.addProperty("name", place.name);
         p.addProperty("play", Math.round(place.play));
         p.addProperty("last", place.last);
         places.add(key, p);
      });
      root.add("places", places);
      JsonArray sessions = new JsonArray();

      for (StatsVersion.w session : this.sessions) {
         JsonObject s = session.totals.save();
         s.addProperty("start", session.start);
         s.addProperty("place", session.place);
         sessions.add(s);
      }

      root.add("sessions", sessions);
      JsonObject records = new JsonObject();
      records.addProperty("top_speed", (double)Math.round(this.topSpeed * 100.0) / 100.0);
      root.add("records", records);
      if (this.journey != null) {
         root.add("journey", this.journey.save());
      }

      return root;
   }

   static StatsVersion load(JsonObject root) {
      StatsVersion data = new StatsVersion();
      data.name = string(root, "name", "");
      data.since = date(string(root, "since", ""));
      if (root.has("baseline") && root.get("baseline").isJsonObject()) {
         JsonObject baseline = root.getAsJsonObject("baseline");
         data.baseline.add(StatsPlay.load(baseline));
         data.imported = baseline.has("done") && baseline.get("done").getAsBoolean();
         data.importedWorlds = (int)StatsPlay.num(baseline, "worlds");
      }

      if (root.has("days") && root.get("days").isJsonObject()) {
         for (Entry<String, JsonElement> entry : root.getAsJsonObject("days").entrySet()) {
            LocalDate date = date(entry.getKey());
            if (date != null && entry.getValue().isJsonObject()) {
               data.days.put(date, StatsPlay.load(entry.getValue().getAsJsonObject()));
            }
         }
      }

      if (root.has("places") && root.get("places").isJsonObject()) {
         for (Entry<String, JsonElement> entryx : root.getAsJsonObject("places").entrySet()) {
            if (entryx.getValue().isJsonObject()) {
               JsonObject p = entryx.getValue().getAsJsonObject();
               StatsVersion.d place = new StatsVersion.d(string(p, "name", entryx.getKey()));
               place.play = StatsPlay.num(p, "play");
               place.last = (long)StatsPlay.num(p, "last");
               data.places.put(entryx.getKey(), place);
            }
         }
      }

      if (root.has("sessions") && root.get("sessions").isJsonArray()) {
         for (JsonElement element : root.getAsJsonArray("sessions")) {
            if (element.isJsonObject()) {
               JsonObject s = element.getAsJsonObject();
               data.addSession(new StatsVersion.w((long)StatsPlay.num(s, "start"), string(s, "place", ""), StatsPlay.load(s)));
            }
         }
      }

      if (root.has("records") && root.get("records").isJsonObject()) {
         data.topSpeed = StatsPlay.num(root.getAsJsonObject("records"), "top_speed");
      }

      if (root.has("journey") && root.get("journey").isJsonObject()) {
         data.journey = StatsStart.load(root.getAsJsonObject("journey"));
      }

      return data;
   }

   private static String string(JsonObject o, String key, String fallback) {
      try {
         return o.has(key) ? o.get(key).getAsString() : fallback;
      } catch (RuntimeException var4) {
         return fallback;
      }
   }

   @Nullable
   private static LocalDate date(String text) {
      try {
         return text.isEmpty() ? null : LocalDate.parse(text);
      } catch (DateTimeParseException var2) {
         return null;
      }
   }

   public static final class d {
      public String name;
      public double play;
      public long last;

      d(String name) {
         this.name = name;
      }
   }

   public static final class w {
      public final long start;
      public final String place;
      public final StatsPlay totals;

      public w(long start, String place, StatsPlay totals) {
         this.start = start;
         this.place = place;
         this.totals = totals;
      }
   }
}
