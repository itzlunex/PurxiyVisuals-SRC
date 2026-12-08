package dev.purxiy.features.spotify;

public sealed interface SpotifyHelper_R permits SpotifyHelper_R.f, SpotifyHelper_R.n, SpotifyHelper_R.c, SpotifyHelper_R.d, SpotifyHelper_R.w, SpotifyHelper_R.k, SpotifyHelper_R.v, SpotifyHelper_R.l, SpotifyHelper_R.e, SpotifyHelper_R.x {
   public static record c() implements SpotifyHelper_R {
   }

   public static record d() implements SpotifyHelper_R {
   }

   public static record e(float v) implements SpotifyHelper_R {
      public float level() {
         return this.v;
      }
   }

   public static record f() implements SpotifyHelper_R {
   }

   public static record k(long q) implements SpotifyHelper_R {
      public long positionMs() {
         return this.q;
      }
   }

   public static record l(dev.purxiy.features.spotify.SpotifyISO885916.d Z) implements SpotifyHelper_R {
      public dev.purxiy.features.spotify.SpotifyISO885916.d mode() {
         return this.Z;
      }
   }

   public static record n() implements SpotifyHelper_R {
   }

   public static record v(boolean y) implements SpotifyHelper_R {
      public boolean on() {
         return this.y;
      }
   }

   public static record w() implements SpotifyHelper_R {
   }

   public static record x(boolean S) implements SpotifyHelper_R {
      public boolean muted() {
         return this.S;
      }
   }
}
