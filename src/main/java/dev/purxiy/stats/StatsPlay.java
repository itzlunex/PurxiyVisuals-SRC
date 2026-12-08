package dev.purxiy.stats;

import com.google.gson.JsonObject;

public final class StatsPlay {
   public double play;
   public double foot;
   public double sprint;
   public double swim;
   public double glide;
   public double ride;
   public double fly;
   public int broken;
   public int placed;
   public int hits;
   public int kills;
   public int mobKills;
   public int deaths;
   public int chat;

   public double distance() {
      return this.foot + this.sprint + this.swim + this.glide + this.ride + this.fly;
   }

   public int blocks() {
      return this.broken + this.placed;
   }

   public int allKills() {
      return this.kills + this.mobKills;
   }

   public boolean isEmpty() {
      return this.play <= 0.0 && this.distance() <= 0.0 && this.blocks() == 0 && this.hits == 0 && this.allKills() == 0 && this.deaths == 0 && this.chat == 0;
   }

   public void add(StatsPlay o) {
      this.play = this.play + o.play;
      this.foot = this.foot + o.foot;
      this.sprint = this.sprint + o.sprint;
      this.swim = this.swim + o.swim;
      this.glide = this.glide + o.glide;
      this.ride = this.ride + o.ride;
      this.fly = this.fly + o.fly;
      this.broken = this.broken + o.broken;
      this.placed = this.placed + o.placed;
      this.hits = this.hits + o.hits;
      this.kills = this.kills + o.kills;
      this.mobKills = this.mobKills + o.mobKills;
      this.deaths = this.deaths + o.deaths;
      this.chat = this.chat + o.chat;
   }

   public StatsPlay copy() {
      StatsPlay t = new StatsPlay();
      t.add(this);
      return t;
   }

   JsonObject save() {
      JsonObject o = new JsonObject();
      put(o, "play", this.play);
      put(o, "foot", this.foot);
      put(o, "sprint", this.sprint);
      put(o, "swim", this.swim);
      put(o, "glide", this.glide);
      put(o, "ride", this.ride);
      put(o, "fly", this.fly);
      put(o, "broken", this.broken);
      put(o, "placed", this.placed);
      put(o, "hits", this.hits);
      put(o, "kills", this.kills);
      put(o, "mob_kills", this.mobKills);
      put(o, "deaths", this.deaths);
      put(o, "chat", this.chat);
      return o;
   }

   static StatsPlay load(JsonObject o) {
      StatsPlay t = new StatsPlay();
      t.play = num(o, "play");
      t.foot = num(o, "foot");
      t.sprint = num(o, "sprint");
      t.swim = num(o, "swim");
      t.glide = num(o, "glide");
      t.ride = num(o, "ride");
      t.fly = num(o, "fly");
      t.broken = (int)num(o, "broken");
      t.placed = (int)num(o, "placed");
      t.hits = (int)num(o, "hits");
      t.kills = (int)num(o, "kills");
      t.mobKills = (int)num(o, "mob_kills");
      t.deaths = (int)num(o, "deaths");
      t.chat = (int)num(o, "chat");
      return t;
   }

   private static void put(JsonObject o, String key, double value) {
      if (value > 0.0) {
         o.addProperty(key, (double)Math.round(value * 10.0) / 10.0);
      }
   }

   private static void put(JsonObject o, String key, int value) {
      if (value > 0) {
         o.addProperty(key, value);
      }
   }

   static double num(JsonObject o, String key) {
      try {
         return o.has(key) ? Math.max(0.0, o.get(key).getAsDouble()) : 0.0;
      } catch (RuntimeException var3) {
         return 0.0;
      }
   }
}
