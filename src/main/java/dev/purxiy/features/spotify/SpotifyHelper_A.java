package dev.purxiy.features.spotify;

import javax.annotation.Nullable;

public final class SpotifyHelper_A {
   private static final long r;
   final boolean V;
   @Nullable
   SpotifyHelper_A.Inner_u O;
   double R;
   boolean b;
   boolean I;
   SpotifyISO885916.d M = SpotifyISO885916.d.n;
   int k;
   float S = -1.0F;
   boolean g;
   float A;
   final float[] s = new float[4];
   SpotifyHelper_GQ f;
   SpotifyHelper_A.Inner_f z;
   int h;
   int W;
   int U;
   long u;
   @Nullable
   final SpotifyAlbumArt Y;
   final SpotifyHelper_GA l;
   int j;
   long D;
   int o;
   long C;
   @Nullable
   SpotifyISO885916.d p;
   long d;
   float B;
   long G;
   float t;
   long L;
   public static boolean v;

   SpotifyHelper_A(boolean var1, @Nullable SpotifyAlbumArt var2) {
      this.f = SpotifyHelper_GQ.f;
      this.z = SpotifyHelper_A.Inner_f.i;
      this.W = 1;
      this.U = 1;
      this.l = new SpotifyHelper_GA();
      this.j = -1;
      this.o = -1;
      this.B = -1.0F;
      this.t = -1.0F;
      this.V = var1;
      this.Y = var2;
   }

   public boolean sample() {
      return this.V;
   }

   @Nullable
   public SpotifyHelper_A.Inner_u track() {
      return this.O;
   }

   public double position() {
      return this.R;
   }

   public double lyricsTime() {
      return this.R - dev.purxiy.features.spotify.SpotifySample.timingMillis();
   }

   public long duration() {
      return this.O == null ? 0L : this.O.durationMs();
   }

   public boolean playing() {
      return this.b;
   }

   public boolean shuffle() {
      return this.I;
   }

   public SpotifyISO885916.d repeat() {
      return this.M;
   }

   public boolean can(int var1) {
      return (this.k & var1) != 0;
   }

   public float volume() {
      return this.S;
   }

   public boolean muted() {
      return this.g;
   }

   public float level() {
      return this.A;
   }

   public float bar(int var1) {
      return this.s[var1];
   }

   public SpotifyHelper_GQ lyrics() {
      return this.f;
   }

   public SpotifyHelper_A.Inner_f lyricsState() {
      return this.z;
   }

   public int skips() {
      return this.h;
   }

   public int skipDirection() {
      return this.W;
   }

   @Nullable
   public dev.purxiy.gfx.texture.TextureTexture art() {
      return this.Y == null ? null : this.Y.current();
   }

   @Nullable
   public dev.purxiy.gfx.texture.TextureTexture previousArt() {
      return this.Y == null ? null : this.Y.previous();
   }

   public float artFade() {
      return this.Y == null ? 1.0F : this.Y.fade();
   }

   public int accent() {
      return this.Y == null ? dev.purxiy.ui.theme.ThemePalette.PURPLE : this.Y.accent();
   }

   public void togglePlay() {
      if (this.O != null) {
         boolean var1 = !this.b;
         this.b = var1;
         if (!this.V) {
            this.j = var1 ? 1 : 0;
            this.D = System.nanoTime() + 1500000000L;
            dev.purxiy.features.spotify.SpotifyWindows.get().send((SpotifyHelper_R)(this.can(128) ? new SpotifyHelper_R.c() : (var1 ? new SpotifyHelper_R.f() : new SpotifyHelper_R.n())));
         }
      }
   }

   public void next() {
      if (this.V) {
         this.h++;
         this.W = 1;
         this.R = 0.0;
      } else {
         this.U = 1;
         this.u = System.nanoTime();
         dev.purxiy.features.spotify.SpotifyWindows.get().send(new SpotifyHelper_R.d());
      }
   }

   public void previous() {
      if (this.V) {
         this.h++;
         this.W = -1;
         this.R = 0.0;
      } else {
         this.U = -1;
         this.u = System.nanoTime();
         dev.purxiy.features.spotify.SpotifyWindows.get().send(new SpotifyHelper_R.w());
      }
   }

   public void seek(double var1) {
      if (this.O != null) {
         double var3 = Math.max(0.0, Math.min((double)Math.max(0L, this.duration() - 250L), var1));
         this.R = var3;
         if (!this.V) {
            this.l.seek(var3, System.nanoTime());
            dev.purxiy.features.spotify.SpotifyWindows.get().send(new SpotifyHelper_R.k((long)var3));
         }
      }
   }

   public void setVolume(float var1) {
      float var2 = Math.max(0.0F, Math.min(1.0F, var1));
      this.S = var2;
      if (this.g && var2 > 0.0F) {
         this.toggleMute();
      }

      if (!this.V) {
         this.B = var2;
         this.G = System.nanoTime() + 1500000000L;
         this.t = var2;
      }
   }

   public void toggleMute() {
      this.g = !this.g;
      if (!this.V) {
         dev.purxiy.features.spotify.SpotifyWindows.get().send(new SpotifyHelper_R.x(this.g));
      }
   }

   public void toggleShuffle() {
      this.I = !this.I;
      if (!this.V) {
         this.o = this.I ? 1 : 0;
         this.C = System.nanoTime() + 1500000000L;
         dev.purxiy.features.spotify.SpotifyWindows.get().send(new SpotifyHelper_R.v(this.I));
      }
   }

   public void cycleRepeat() {
      this.M = switch (this.M) {
         case n, D -> SpotifyISO885916.d.H;
         case H -> SpotifyISO885916.d.r;
         case r -> SpotifyISO885916.d.n;
      };
      if (!this.V) {
         this.p = this.M;
         this.d = System.nanoTime() + 1500000000L;
         dev.purxiy.features.spotify.SpotifyWindows.get().send(new SpotifyHelper_R.l(this.M));
      }
   }

   static {
      long var2 = 17282081266114L;
      long var10002 = 17281156953794L ^ var2;
      byte var10001 = -1;
      long var0 = var10002;
      r = var0;
   }

   public static enum Inner_f {
      i(),
      h(),
      Z;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[3];
         int var4 = 0;
         String var3 = "v\u0007trz\u001bP\u0007u\u000eszz\u001bR\u0005k\u0004szj";
         int var5 = "v\u0007trz\u001bP\u0007u\u000eszz\u001bR\u0005k\u0004szj".length();
         char var2 = 7;
         int var1 = -1;

         while (true) {
            char[] var18;
            label39: {
               char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var18 = var10001;
               int var12 = var10003;
               char[] var25;
               int var10004;
               if (var10003 <= 1) {
                  var25 = var10001;
                  var10004 = var6;
               } else {
                  var18 = var10001;
                  var12 = var10003;
                  if (var10003 <= var6) {
                     break label39;
                  }

                  var25 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var25[var10004] = (char)(var25[var10004] ^ switch (var6 % 7) {
                     case 0 -> 57;
                     case 1 -> 65;
                     case 2 -> 50;
                     case 3 -> 62;
                     case 4 -> 51;
                     case 5 -> 85;
                     default -> 21;
                  });
                  var6++;
                  if (var12 == 0) {
                     var10004 = var12;
                     var25 = var18;
                  } else {
                     if (var12 <= var6) {
                        break;
                     }

                     var25 = var18;
                     var10004 = var6;
                  }
               }
            }

            String var32 = new String(var18).intern();
            byte var16 = -1;
            var0[var4++] = var32;
            if ((var1 += var2) >= var5) {



               break _vf_static;
            }

            var2 = var3.charAt(var1);
         }
      
         }
      }
   }

   public static record Inner_u(String Y, String K, String z, String q, long W) {
      public String key() {
         return this.Y;
      }

      public String title() {
         return this.K;
      }

      public String artist() {
         return this.z;
      }

      public String album() {
         return this.q;
      }

      public long durationMs() {
         return this.W;
      }
   }
}
