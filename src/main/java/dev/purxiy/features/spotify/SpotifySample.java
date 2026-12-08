package dev.purxiy.features.spotify;

import dev.purxiy.loader.api.ModuleContext;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.loader.api.FabricLoader;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class SpotifySample {
   private static final SpotifySample O;
   private static final long N;
   private static final long[] D;
   private static final long S;
   private static final long[] Y;
   private static final long R;
   private final SpotifyHelper_A K;
   private final SpotifyHelper_A g;
   private long o;
   @Nullable
   private SpotifyPurxiyLyrics F;
   @Nullable
   private CompletableFuture<SpotifyHelper_GQ> I;
   private long C;
   private long z;
   private long Q;
   private int c;
   private boolean h;
   private long i;
   private int n;
   private boolean M;
   private boolean d;
   private boolean J;
   private long m;
   private long W;
   private long k;
   private final Map<String, String> H;
   private long a;
   static SpotifyModule y;
   private static ModuleContext p;
   private static int U;
   private static int B;
   private static final String[] b;
   private static final String[] e;
   private static final long[] f;
   private static final Integer[] j;
   private static final long[] l;
   private static final Long[] q;

   private SpotifySample(long var1) {
      super();
      long var3 = var1 ^ 63733189963739L;
      this.K = new SpotifyHelper_A(false, new SpotifyAlbumArt());
      this.g = new SpotifyHelper_A(true, null);
      this.o = b(20222, 127508345174549913L ^ var1);
      this.i = b(22971, 2237062006631559891L ^ var1);
      this.k = b(22278, 5610521050293632122L ^ var1);
      this.H = new HashMap<>();
      dev.purxiy.features.spotify.SpotifyWindows.get().logTo(var2 -> {
         int var10001x = 1666686120 + (char)-31243;
         int var10002x = -1666686120 + -((char)-11344);
         int var10003x = (int)var3;
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Spotify Player: {}", var2);
      });
      this.g.O = new SpotifyHelper_A.Inner_u("sample", "Violet Hour", "Purxiy", "Nightfall Sessions", b(11024, 9147822758822215793L ^ var1));
      this.g.f = dev.purxiy.features.spotify.SpotifyHelper_E.f;
      this.g.z = SpotifyHelper_A.Inner_f.h;
      this.g.b = true;
      this.g.S = 0.72F;
      short var10001 = 28625;
      long var10002 = 2809449356345387121L ^ var1;
      this.g.k = 255;
      this.g.I = true;
      this.g.R = 1800.0;
   }

   public static SpotifySample get() {
      return O;
   }

   public SpotifyHelper_A live() {
      return this.K;
   }

   public SpotifyHelper_A sample() {
      return this.g;
   }

   public SpotifyHelper_A pick(boolean var1) {
      return !this.M && (!var1 || this.K.O != null) ? this.K : this.g;
   }

   public void devSample(boolean var1) {
      this.M = var1;
   }

   public void devSync(boolean var1) {
      this.d = var1;
      this.k = Long.MIN_VALUE;
   }

   public void devLookups(boolean var1) {
      this.J = var1;
   }

   public void keepAlive(boolean var1) {
      dev.purxiy.features.spotify.SpotifyWindows.get().keepAlive(var1);
   }

   static double timingMillis() {
      return y.Z.get() * 1000.0;
   }

   public String shown(String var1) {
      long var2 = System.nanoTime();
      if (var2 - this.a > 3000000000L) {
         this.H.clear();
         this.a = var2;
      }

      return this.H.computeIfAbsent(var1, dev.purxiy.loader.fabric.bridge.MixinListener_F::plain);
   }

   public void frame() {
      long var1 = 100112666837944L;
      long var3 = var1 ^ 93478799858446L;
      long var5 = var1 ^ 93746856847649L;
      dev.purxiy.gfx.GfxPurxiyHUD var7 = dev.purxiy.gfx.GfxPurxiyHUD.get();
      if (var7.frame() != this.o) {
         this.o = var7.frame();
         float var8 = var7.delta();
         float var9 = var7.time();
         long var10 = System.nanoTime();
         this.J(var10, var5, var8, var9);
         this.p(var8, var9, var3);
      }
   }

   private void J(long var1, long var3, float var5, float var6) {
      float var38 = 0.0F;
      SpotifyISO885916.d var50 = null;
      int var30 = 0;
      SpotifyHelper_A var31 = null;
      boolean var46 = false;
      boolean var48 = false;
      double var54 = 0.0;
      float var52 = 0.0F;
      long var7 = (var3 ^ 18803212449412L) >>> 32;
      int var9 = (int)((var3 ^ 18803212449412L) << 32 >>> 32);
      long var10 = var3 ^ 26578797619430L;
      long var10001 = var3 ^ 138204556255339L;
      int var12 = (int)((var3 ^ 138204556255339L) >>> 48);
      int var13 = (int)((var3 ^ 138204556255339L) << 16 >>> 32);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var3 ^ 44985056338909L;
      SpotifyHelper_A var22 = this.K;
      SpotifyWindows var23 = dev.purxiy.features.spotify.SpotifyWindows.get();
      boolean var21 = false;
      boolean var44 = y.S.is("Any player");
      if (!var21) {
         var44 = !var44;
      }

      label284: {
         var23.spotifyOnly(var44);
         SpotifyISO885916 var24 = var23.state();
         SpotifyISO885916 var10000 = var24;
         if (!var21) {
            if (var24 == null) {
               break label284;
            }

            var10000 = var24;
         }

         if (!var21) {
            if (var10000.title().isBlank()) {
               break label284;
            }

            var10000 = var24;
         }

         String var25;
         label306: {
            label286: {
               label267: {
                  var25 = var10000.app() + "\n" + var24.title() + "\n" + var24.artist() + "\n" + var24.album();
                  if (var22.O != null) {
                     var30 = ((var25.equals(var22.O.key())) ? 1 : 0);
                     if (var21) {
                        break label286;
                     }

                     if (var30 != 0) {
                        break label267;
                     }
                  }

                  this.G(var10, var22, var25, var1);
               }

               var31 = var22;
               if (var21) {
                  break label306;
               }

               var22.O = new SpotifyHelper_A.Inner_u(var25, var24.title(), var24.artist(), var24.album(), var24.durationMs());
               var22.k = var24.controls();
               var30 = var22.j;
            }

            if (var30 >= 0) {
               int var32 = var22.j;
               if (!var21) {
                  var32 = var22.j == 1 ? 1 : 0;
               }

               if (var32 == (var24.playing() ? 1 : 0) || var1 > var22.D) {
                  var22.j = -1;
               }
            }

            var31 = var22;
         }

         label248: {
            SpotifyHelper_A var45 = var22;
            if (!var21) {
               if (var22.j < 0) {
                  var46 = var24.playing();
                  break label248;
               }

               var45 = var22;
            }

            var46 = ((var45.j) != 0);
            if (!var21) {
               var46 = ((var45.j == 1 ? 1 : 0) != 0);
            }
         }

         var31.b = (var46);
         SpotifyHelper_A var33 = var22;
         if (!var21) {
            if (var22.o >= 0) {
               int var34 = var22.o;
               if (!var21) {
                  var34 = var22.o == 1 ? 1 : 0;
               }

               int var47 = var24.shuffle();
               if (!var21) {
                  var47 = var47 == 1 ? 1 : 0;
               }

               if (var34 == var47 || var1 > var22.C) {
                  var22.o = -1;
               }
            }

            var33 = var22;
         }

         label230: {
            var48 = ((var22.o) != 0);
            if (!var21) {
               if (var22.o >= 0) {
                  var48 = ((var22.o) != 0);
                  if (!var21) {
                     var48 = ((var22.o == 1 ? 1 : 0) != 0);
                  }
                  break label230;
               }

               var48 = ((var24.shuffle()) != 0);
            }

            if (!var21) {
               var48 = ((var48 ? 1 : 0) != 0);
            }
         }

         var33.I = (var48);
         SpotifyHelper_A var35 = var22;
         if (!var21) {
            label221:
            if (var22.p != null) {
               SpotifyHelper_A var36 = var22;
               if (!var21) {
                  if (var22.p != var24.repeat() && var1 <= var22.d) {
                     break label221;
                  }

                  var36 = var22;
               }

               var36.p = null;
            }

            var35 = var22;
         }

         label213: {
            SpotifyHelper_A var49 = var22;
            if (!var21) {
               if (var22.p == null) {
                  var50 = var24.repeat();
                  break label213;
               }

               var49 = var22;
            }

            var50 = var49.p;
         }

         label207: {
            var35.M = var50;
            var22.l.report((double)var24.positionMs(), var22.b, var24.anchorNanos());
            SpotifyISO885916 var53 = var24;
            if (!var21) {
               if (var24.durationMs() <= 0L) {
                  var54 = Double.MAX_VALUE;
                  break label207;
               }

               var53 = var24;
            }

            var54 = (double)var53.durationMs();
         }

         label290: {
            var22.R = Math.max(0.0, Math.min(var54, var22.l.update(var1)));
            int var37 = ((this.d) ? 1 : 0);
            if (!var21) {
               if (this.d) {
                  this.k((char)var12, var22, var13, var24, var1, (short)var14);
               }

               var38 = var22.t;
               if (var21) {
                  break label290;
               }

               float var55;
               var37 = (var55 = var22.t - 0.0F) == 0.0F ? 0 : (var55 < 0.0F ? -1 : 1);
            }

            if (var37 >= 0 && var1 - var22.L > b(9216, 4830588989136906352L ^ var3)) {
               var23.send(new SpotifyHelper_R.e(var22.t));
               var22.t = -1.0F;
               var22.L = var1;
            }

            var38 = var23.volume();
         }

         float var26 = var38;
         SpotifyHelper_A var39 = var22;
         if (!var21) {
            label185:
            if (var22.B >= 0.0F) {
               label190: {
                  long var56;
                  int var40 = (var56 = var1 - var22.G) == 0L ? 0 : (var56 < 0L ? -1 : 1);
                  if (!var21) {
                     if (var40 > 0) {
                        break label190;
                     }

                     float var57;
                     var40 = (var57 = Math.abs(var26 - var22.B) - 0.005F) == 0.0F ? 0 : (var57 < 0.0F ? -1 : 1);
                  }

                  if (var40 >= 0) {
                     break label185;
                  }
               }

               var22.B = -1.0F;
            }

            var39 = var22;
         }

         label181: {
            SpotifyHelper_A var51 = var22;
            if (!var21) {
               if (!(var22.B >= 0.0F)) {
                  var52 = var26;
                  break label181;
               }

               var51 = var22;
            }

            var52 = var51.B;
         }

         var39.S = var52;
         var22.g = var23.muted();
         float var27 = var23.peak();
         float var28 = 20.0F * (float)Math.log10((double)Math.max(var27, 1.0E-5F));
         float var19 = var22.b ? Math.max(0.0F, Math.min(1.0F, (var28 + 44.0F) / 44.0F)) : 0.0F;
         this.a(var15, var22, var19, var5, var6);
         SpotifyWindows.z var29 = var23.artwork();
         if (!var21) {
            if (var22.Y != null) {
               SpotifyHelper_A var41 = var22;
               if (!var21) {
                  var22.Y.want(var25);
                  if (var29 != null && var29.track() == var24.track()) {
                     var22.Y.offer(var25, var29.data());
                  }

                  var41 = var22;
               }

               var41.Y.update(var5);
            }

            this.f(var22, var7, var9, var24, var1);
         }

         return;
      }

      SpotifyHelper_A var43;
      label293: {
         var43 = var22;
         label173:
         if (!var21) {
            if (var22.O != null) {
               var22.O = null;
               var43 = var22;
               if (var21) {
                  break label173;
               }

               var22.l.reset();
               var22.f = SpotifyHelper_GQ.f;
               var22.z = SpotifyHelper_A.Inner_f.i;
               this.I = null;
               if (var22.Y != null) {
                  var22.Y.clear();
               }
            }

            var43 = var22;
            if (var21) {
               break label293;
            }

            var22.A = 0.0F;
            var43 = var22;
         }

         if (var43.Y == null) {
            return;
         }

         var43 = var22;
      }

      var43.Y.update(var5);
   }

   private void G(long var1, SpotifyHelper_A var3, String var4, long var5) {
      var3.l.reset();
      byte var7 = 0;
      SpotifyHelper_A var10000 = var3;
      int var10001 = var7;
      if (var1 > 0L) {
         if (var7 == 0) {
            var3.f = SpotifyHelper_GQ.f;
            var3.z = SpotifyHelper_A.Inner_f.i;
            this.I = null;
            this.C = var5 + b(5228, 693780759161303295L ^ var1);
            this.c = 0;
            this.h = false;
            this.i = b(23017, 3858260450162425195L ^ var1);
            this.n = 0;
            if (var3.O == null) {
               return;
            }

            var10000 = var3;
         }

         long var8;
         var10001 = (var8 = var5 - var3.u - b(27114, 7984491466520792435L ^ var1)) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      }

      if (var7 == 0) {
         var10001 = var10001 < 0 ? var3.U : 1;
      }

      var10000.W = var10001;
      var3.h++;
   }
   private void f(SpotifyHelper_A var1, long var2, int var4, SpotifyISO885916 var5, long var6) {
      RuntimeException var30 = null;
      SpotifyHelper_A var34 = null;
      long var8;
      long var10;
      label256: {
         var8 = var2 << 32 | (long)var4 << 32 >>> 32;
         var10 = var8 ^ 26698695104747L;
         boolean var12 = false;
         int var13 = this.I == null && var1.z != SpotifyHelper_A.Inner_f.h ? 0 : 1;
         int var10000 = var13;
         boolean var10001 = false;
         if (var4 < 0) {
            if (true) {
               if (var13 == 0) {
                  break label256;
               }

               long var52;
               var10000 = (var52 = Math.abs(var5.durationMs() - this.z) - b(4703, 3627354723872237733L ^ var8)) == 0L ? 0 : (var52 < 0L ? -1 : 1);
            }

            var10001 = false;
         }

         if (!var10001) {
            if (var10000 <= 0) {
               break label256;
            }

            var10000 = ((var1.f.synced()) ? 1 : 0);
         }

         if (var10000 == 0) {
            this.I = null;
            var1.f = SpotifyHelper_GQ.f;
            var1.z = SpotifyHelper_A.Inner_f.i;
            this.C = var6;
         }
      }

      int var27;
      label268: {
         int var14 = var1.z != SpotifyHelper_A.Inner_f.Z && !this.h ? 0 : 1;
         label220:
         if (var1.z != SpotifyHelper_A.Inner_f.i) {
            label258: {
               var27 = var14;
               boolean var36 = false;
               if (var4 <= 0) {
                  if (true) {
                     if (var14 == 0) {
                        break label258;
                     }

                     long var53;
                     var27 = (var53 = var6 - this.Q) == 0L ? 0 : (var53 < 0L ? -1 : 1);
                  }

                  var36 = false;
               }

               if (var36) {
                  break label268;
               }

               if (var27 > 0) {
                  break label220;
               }
            }

            var27 = 0;
            break label268;
         }

         var27 = 1;
      }

      int var15 = var27;
      boolean var16 = var1.z == SpotifyHelper_A.Inner_f.h && !this.h && var1.f.synced() && !var1.f.wordTimed();
      if (var16 && this.I == null && var6 > this.i) {
         long var38;
         label202: {
            int var37 = this.n;
            if (var4 <= 0) {
               if (this.n < Y.length) {
                  var38 = var6 + Y[this.n++] * b(15816, 1603039683826075441L ^ var8);
                  break label202;
               }

               var37 = 22971;
            }

            var38 = b(var37, 2237125577244025676L ^ var8);
         }

         this.i = var38;
         var15 = ((this.H(var10).wordsPending(new SpotifyPurxiyLyrics.Inner_x(var5.title(), var5.artist(), var5.album(), var5.durationMs()))) ? 1 : 0);
      }

      if (var15 != 0 && this.I == null && var6 >= this.C) {
         SpotifySample var28 = this;
         if (var4 < 0) {
            this.I = this.H(var10).lookup(new SpotifyPurxiyLyrics.Inner_x(var5.title(), var5.artist(), var5.album(), var5.durationMs()));
            this.z = var5.durationMs();
            var28 = this;
         }

         if (var28.J) {
            this.m = var6;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  String.format(Locale.ROOT, a(-1725667620 + -18958, 1725667620 + 12101, (int)var8), var5.title(), var5.artist(), var5.durationMs(), this.c + 1)
               );
         }
      }

      CompletableFuture var17 = this.I;
      Object var29 = var17;
      boolean var39 = false;
      if (var4 <= 0) {
         if (true) {
            if (var17 == null) {
               return;
            }

            var29 = var17;
         }

         var39 = false;
      }

      label186: {
         if (!var39) {
            if (!((CompletableFuture<?>)var29).isDone()) {
               return;
            }

            this.I = null;

            try {
               var29 = var17.join();
            } catch (CancellationException var24) {
               var39 = false;
               return;
            } catch (RuntimeException var25) {
               var30 = var25;
               var39 = false;
               break label186;
            }
         }

         try {
            label174: {
               label173: {
                  label172: {
                     SpotifyHelper_GQ var26 = (SpotifyHelper_GQ)var29;
                     if (var1.z == SpotifyHelper_A.Inner_f.h && !this.h && !var26.wordTimed()) {
                        var34 = var1;
                        var39 = false;
                        if (var2 < 0L) {
                           break label174;
                        }

                        if (false) {
                           break label173;
                        }

                        if (var1.f.synced()) {
                           break label172;
                        }
                     }

                     var1.f = var26;
                  }

                  var34 = var1;
               }

               var39 = false;
            }

            if (!var39) {
               if (var34.z != SpotifyHelper_A.Inner_f.h) {
                  this.i = var6 + Y[0] * b(9836, 1819976864359275678L ^ var8);
               }

               var34 = var1;
            }

            var34.z = SpotifyHelper_A.Inner_f.h;
            this.h = false;
            if (this.J) {
               Object var46 = null;
               org.slf4j.Logger var35 = null;
               String var47;
               Object[] var48;
               String var51;
               Object[] var10004;
               byte var10005;
               label157: {
                  var35 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
                  var46 = Locale.ROOT;
                  var47 = a(-1725667620 + -18943, 1725667620 - 3419, (int)var8);
                  var48 = new Object[]{var1.f.kind(), null, null, null};
                  var10004 = var48;
                  var10005 = 1;
                  int var50 = var1.f.lines().size();
                  if (var4 < 0) {
                     var48[1] = var50;
                     var10004 = var48;
                     var10005 = 2;
                     if (!var1.f.wordTimed()) {
                        var51 = "";
                        break label157;
                     }

                     var50 = -1725667620 + -18951;
                  }

                  var51 = a(var50, -1725667620 - -286, (int)var8);
               }

               var10004[var10005] = var51;
               var48[3] = (var6 - this.m) / b(24033, 1743721446110537500L ^ var8);
               var35.info(String.format((Locale)var46, var47, var48));
            }

            return;
         } catch (CancellationException var22) {
            var39 = false;
            return;
         } catch (RuntimeException var23) {
            var30 = var23;
            var39 = false;
         }
      }

      RuntimeException var18;
      SpotifyHelper_GQ var19;
      label264: {
         label149: {
            var18 = var30;
            var19 = var18.getCause() instanceof SpotifyPurxiyLyrics.s var20 ? var20.found() : SpotifyHelper_GQ.f;
            boolean var32 = false;
            if (var4 < 0) {
               if (true) {
                  if (var19.kind() == SpotifyHelper_GQ.k.H) {
                     break label149;
                  }

                  var1.f = var19;
                  var1.z = SpotifyHelper_A.Inner_f.h;
                  this.h = true;
               }

               var32 = false;
            }

            if (!var32) {
               break label264;
            }
         }

         if (!this.h && (var1.z != SpotifyHelper_A.Inner_f.h || !var1.f.synced())) {
            var1.z = SpotifyHelper_A.Inner_f.Z;
         }
      }

      this.Q = var6 + D[Math.min(this.c, D.length - 1)] * b(9836, 1819976864359275678L ^ var8);
      this.c++;
      if (this.J) {
         Object var49 = null;
         Logger var33 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
         Locale var43 = Locale.ROOT;
         String var10002 = a(-1725667620 + -18952, -1725667620 + -10467, (int)var8);
         Object[] var10003 = new Object[]{(var6 - this.m) / b(4601, 1871017037053881103L ^ var8), null, null, null};
         Object var10006 = var18;
         if (var2 >= 0L) {
            var10006 = var18.getCause();
         }

         label132: {
            if (var4 <= 0) {
               var49 = null;
               if (var10006 == null) {
                  var49 = var18.getMessage();
                  break label132;
               }

               var10006 = var18.getCause();
            }

            var49 = ((Throwable)var10006).getMessage();
         }

         var10003[1] = var49;
         var10003[2] = var19.kind();
         var10003[3] = (this.Q - var6) / b(9836, 1819976864359275678L ^ var8);
         var33.info(String.format(var43, var10002, var10003));
      }
   }

   private void k(char var1, SpotifyHelper_A var2, int var3, SpotifyISO885916 var4, long var5, short var7) {
      Object var15 = null;
      long var8;
      byte var10;
      long var11;
      int var10000;
      var8 = (long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var7 << 48 >>> 48;
      var11 = var4.anchorNanos() / b(4601, 1871066144295353824L ^ var8) - var4.positionMs();
      var10 = 0;
      long var19;
      var10000 = (var19 = this.k - b(26930, 8201447318790735144L ^ var8)) == 0L ? 0 : (var19 < 0L ? -1 : 1);
      label66:
      if (var10 == 0) {
         if (var10000 != 0) {
            long var20;
            var10000 = (var20 = Math.abs(var11 - this.k) - b(6510, 5787537549182432611L ^ var8)) == 0L ? 0 : (var20 < 0L ? -1 : 1);
            if (var10 != 0) {
               break label66;
            }

            if (var10000 <= 0) {
               var10000 = 0;
               break label66;
            }
         }

         var10000 = 1;
      }

      int var13;
      label69: {
         var13 = var10000;
         var10000 = var10;
         if (var3 > 0) {
            if (var10 != 0) {
               break label69;
            }

            var10000 = var13;
         }

         label52: {
            if (var3 >= 0) {
               if (var10000 != 0) {
                  break label52;
               }

               long var21;
               var10000 = (var21 = var5 - this.W - b(8455, 1210332844045782295L ^ var8)) == 0L ? 0 : (var21 < 0L ? -1 : 1);
            }

            if (var10000 < 0) {
               return;
            }
         }

         this.W = var5;
      }

      String var16;
      Locale var10001;
      String var10002;
      Object[] var10003;
      label46: {
         var15 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
         var10001 = Locale.ROOT;
         var10002 = a(781439340 - (char)-14525, 781439340 - (char)-13797, (int)var8);
         var10003 = new Object[a(4829, 3863890781315174924L ^ var8)];
         var10003[0] = System.currentTimeMillis();
         var10003[1] = var2.R;
         var10003[2] = var4.positionAt(var5);
         var10003[3] = var2.lyricsTime();
         int var10006 = ((var4.playing()) ? 1 : 0);
         if (var3 > 0) {
            if (var10006 != 0) {
               var16 = a(781439340 - (char)-14524, 781439340 - 31506, (int)var8);
               break label46;
            }

            var10006 = 781439340 - (char)-14529;
         }

         var16 = a(var10006, -781439340 - -((char)-22434), (int)var8);
      }

      label40: {
         label39: {
            var10003[4] = var16;
            int var17 = var13;
            if (var10 == 0) {
               if (var13 == 0) {
                  break label39;
               }

               long var22;
               var17 = (var22 = this.k - b(26930, 8201447318790735144L ^ var8)) == 0L ? 0 : (var22 < 0L ? -1 : 1);
            }

            if (var17 != 0) {
               var16 = String.format(Locale.ROOT, a(781439340 - (char)-14539, 781439340 - (char)-29845, (int)var8), var11 - this.k);
               break label40;
            }
         }

         var16 = "";
      }

      var10003[5] = var16;
      ((org.slf4j.Logger)var15).info(String.format(var10001, var10002, var10003));
      this.k = var11;
   }

   private void p(float var1, float var2, long var3) {
      long var5;
      SpotifyHelper_A var8;
      double var11;
      double var10001;
      label30: {
         label33: {
            var5 = var3 ^ 44729819238898L;
            boolean var7 = false;
            var8 = this.g;
            if (true) {
               SpotifyHelper_A var10000 = var8;
               if (var3 > 1L) {
                  if (!var8.b) {
                     break label33;
                  }

                  var10000 = var8;
               }

               var10000.R += (double)var1 * 1000.0;
            }

            var11 = var8.R;
            var10001 = 46000.0;
            if (var3 < 1L) {
               break label30;
            }

            if (var8.R >= 46000.0) {
               var8.R -= 46000.0;
            }
         }

         var11 = Math.max(0.0, Math.sin((double)var2 * Math.PI * 2.0 * 1.35));
         var10001 = 3.0;
      }

      float var9 = (float)Math.pow(var11, var10001);
      float var10 = var8.b ? 0.45F + 0.3F * var9 + 0.12F * (float)Math.sin((double)var2 * 0.9) : 0.0F;
      this.a(var5, var8, var10, var1, var2);
   }

   private void a(long var1, SpotifyHelper_A var3, float var4, float var5, float var6) {
      boolean var7 = false;
      float var8 = var4 > var3.A ? 22.0F : 5.5F;
      var3.A = var3.A + (var4 - var3.A) * Math.min(1.0F, var8 * var5);
      int var9 = 0;

      while (var9 < var3.s.length) {
         float var10 = 0.5F
            + 0.5F
               * (float)(
                  Math.sin((double)var6 * (7.3 + (double)var9 * 2.9) + (double)var9 * 1.7) * Math.sin((double)var6 * (3.1 + (double)var9 * 1.3) + (double)var9)
               );
         float var11 = var3.b ? Math.max(0.14F, var3.A * (0.45F + 0.55F * var10)) : 0.14F;
         float var12 = var11 > var3.s[var9] ? 26.0F : 7.0F;
         var3.s[var9] = var3.s[var9] + (var11 - var3.s[var9]) * Math.min(1.0F, var12 * var5);
         var9++;
         if (false) {
            break;
         }
      }
   }

   private SpotifyPurxiyLyrics H(long var1) {
      long var3 = var1 ^ 22170587797751L;
      boolean var5 = false;
      Object var10000 = this.F;
      if (var1 > 0L) {
         if (this.F != null) {
            return this.F;
         }

         var10000 = FabricLoader.getInstance()
            .getModContainer(a(-552066840 - -((char)-23735), 552066840 - (char)-21561, (int)var1))
            .map(var0 -> var0.getMetadata().getVersion().getFriendlyString())
            .orElse(a(-552066840 - -((char)-23728), 552066840 - (char)-15042, (int)var1));
      }

      String var6 = (String)var10000;
      Path var7 = FabricLoader.getInstance()
         .getGameDir()
         .resolve(a(-552066840 - -((char)-23742), 552066840 - (char)-26968, (int)var1))
         .resolve(a(-552066840 - -((char)-23731), 552066840 - (char)-21679, (int)var1))
         .resolve(a(-552066840 - -((char)-23736), 552066840 - (char)-28975, (int)var1));
      this.F = new SpotifyPurxiyLyrics(
         a(-552066840 - -((char)-23724), 552066840 - (char)-27897, (int)var1) + var6 + a(-552066840 - -((char)-23737), 552066840 - 29629, (int)var1),
         var7,
         var2 -> dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn(a(555343590 + 32230, -555343590 + -((char)-28830), (int)var3), var2)
      );
      return this.F;
   }

   @Nullable
   public String problem() {
      long var1 = 53226795925687L;

      return switch (dev.purxiy.features.spotify.SpotifyWindows.get().health()) {
         case E -> {
            int var4 = -733729860 + -27475;
            int var5 = 733729860 + (char)-24970;
            int var6 = (int)var1;
            yield "The Spotify Player works on Windows 10 and 11";
         }
         case u -> {
            int var3 = -733729860 + -27463;
            yield "Windows' media controls are not available";
         }
         default -> null;
      };
   }

   public static void install(SpotifyModule var0, ModuleContext var1) {
      y = var0;
      p = var1;
   }

   public static void metric(String var0) {
      if (p != null) {
         p.metric(var0, var0.equals("drawn") ? (double)(++U) : (double)(++B));
      }
   }

   public static void uninstall() {
      long var0 = 40200600885904L;
      long var2 = var0 ^ 123212638718347L;
      boolean var4 = false;
      get().a(var2);
      y = null;
      p = null;
   }

   private void a(long var1) {
      boolean var3 = false;
      byte var10000 = 0;
      if (var1 > 1L) {
         dev.purxiy.features.spotify.SpotifyWindows.get().closeOwned();
         if (true) {
            label69: {
               SpotifySample var8 = this;
               if (var1 > 1L) {
                  if (this.F == null) {
                     break label69;
                  }

                  this.F.closeOwned();
                  var8 = this;
               }

               var8.F = null;
            }

            dev.purxiy.features.spotify.SpotifyAlbumArt.stopDecoder();
         }

         var10000 = 2;
      }

      SpotifyHelper_A[] var9 = new SpotifyHelper_A[var10000];
      var9[0] = this.K;
      var9[1] = this.g;
      SpotifyHelper_A[] var4 = var9;
      int var5 = var4.length;
      int var6 = 0;

      while (true) {
         if (var6 < var5) {
            SpotifyHelper_A var7 = var4[var6];
            boolean var10 = false;
            if (var1 > 1L) {
               if (false) {
                  break;
               }

               var10 = false;
            }

            if (var1 >= 0L) {
               if (!var10) {
                  label51: {
                     SpotifyHelper_A var11 = var7;
                     if (var1 > 1L) {
                        if (var7.Y == null) {
                           break label51;
                        }

                        var11 = var7;
                     }

                     var11.Y.closeOwned();
                  }

                  var6++;
               }

               var10 = false;
            }

            if (!var10) {
               continue;
            }
         }

         if (var1 >= 1L) {
            label37: {
               CompletableFuture var12 = this.I;
               if (var1 > 1L) {
                  if (this.I == null) {
                     break label37;
                  }

                  var12 = this.I;
               }

               var12.cancel(true);
            }

            this.I = null;
            this.H.clear();
            SpotifyWholeLine.closeOwned();
            SpotifyMove.closeOwned();
         }
         break;
      }
   }
   static {
      long var19 = 71714508328722L;
      long var21 = var19 ^ 43672246076048L;
      String[] var17 = new String[26];
      int var15 = 0;
      String var14 = "ÚÒÇ#T<\u0007\u0095\n.8i_\u0010\\R¯¨%\u0007n\u008b¯\\\u0000Ï\n7\u0006SLá\fòøf¼»Ó\u0015Ú\u0088ä\u0091É/%AX[\u008ds$ÿ¼\u0001\u0083ñ \u0002' òã342i¾%;qIÛR%&9Ü1\u000e=Ô¦d\r¿Ýzdm²fÊ\u0092À\u0087¬\u0085\u0019eÝ\u0012ÄToù\u000e\u008d\nVÙØ\u008b\u0002Q6Ó\u008b¢\u0083â\u0012ÿ©«Ãs-£\u008bJ\u0004!88ë\u009b\u0010í)\u0003¤\u0081¾\u00122\u0096¤\u0002\u0086\u008a»3n\u009a,2û4d\u0085>3\u001fd\u001b÷W_}#\n°Ä°Ö-*9 éR\u008cvG\u0081ÏWØ\u000b\bôÈ (\u0005\u0015Êz¦Ü)oè\u008açd5+ðG\u0004sÝ\u0098d\u009f½\f\f\u008e\u0006\u0012x¬z3à\u0018VL\u009eê«?q\u009d\u0017\u008dsè¶\u0000\n³\"Ò\u001d\u0085½ùÇ\bh/B5ªvG\u0004\u0083â]©ï?3 Ó\u0098ñ\u0096ð«pÊ¼ÐÁ£Ï¦\\D\u001e\u0082Öh!Øóí\u009d\u008bmÎ\\\u0086\u009e\u008f}\u00066x~vc\u0096\u0006ßrÜ«=\u0014\u0014\u0090~çY£qÔÚ\u0012¤.\u008aOîÌÍÈ\re \u0012ô°|Æ\u009d\u0012Ø \u0002ø¡~J½R´ø\u0015=Èêû\u008dm{Æ\râHõÅqÁÌbØ·#drÅÊ@ñã\u0084\u0093þgÚ»´ù\u0081\u009b\u0089Ë\u001dÙk\u0084HÏ\u001c§'1\u008d\u0091\u0099©ÑÆÝ\u0003EðK`þ\u0007V¥aöñ°K'\u008a\u001b\u008cýâÈÊJ(§æ\u0087\u001díï\u001b\u0081¶\u009dÖïÙ~²\u009f©íXÍ<)´\u008c\u009dTdÊ\u000f¥\u0006¸\u001aÓ¤/Ù\u0006\u0011¿\u009d\u0013ôM-1s)ñF<Èeí\u0084Zã\u001bb°Ë\u008a\u0087Aí5¾P,ö\u000eÂ5DôïdÈE¾ùä\u009fq]2Ô-\\\u0004\u0005_LÖ\u0018\u0000\u0006H¬±ì\u009aÅ";
      int var16 = "ÚÒÇ#T<\u0007\u0095\n.8i_\u0010\\R¯¨%\u0007n\u008b¯\\\u0000Ï\n7\u0006SLá\fòøf¼»Ó\u0015Ú\u0088ä\u0091É/%AX[\u008ds$ÿ¼\u0001\u0083ñ \u0002' òã342i¾%;qIÛR%&9Ü1\u000e=Ô¦d\r¿Ýzdm²fÊ\u0092À\u0087¬\u0085\u0019eÝ\u0012ÄToù\u000e\u008d\nVÙØ\u008b\u0002Q6Ó\u008b¢\u0083â\u0012ÿ©«Ãs-£\u008bJ\u0004!88ë\u009b\u0010í)\u0003¤\u0081¾\u00122\u0096¤\u0002\u0086\u008a»3n\u009a,2û4d\u0085>3\u001fd\u001b÷W_}#\n°Ä°Ö-*9 éR\u008cvG\u0081ÏWØ\u000b\bôÈ (\u0005\u0015Êz¦Ü)oè\u008açd5+ðG\u0004sÝ\u0098d\u009f½\f\f\u008e\u0006\u0012x¬z3à\u0018VL\u009eê«?q\u009d\u0017\u008dsè¶\u0000\n³\"Ò\u001d\u0085½ùÇ\bh/B5ªvG\u0004\u0083â]©ï?3 Ó\u0098ñ\u0096ð«pÊ¼ÐÁ£Ï¦\\D\u001e\u0082Öh!Øóí\u009d\u008bmÎ\\\u0086\u009e\u008f}\u00066x~vc\u0096\u0006ßrÜ«=\u0014\u0014\u0090~çY£qÔÚ\u0012¤.\u008aOîÌÍÈ\re \u0012ô°|Æ\u009d\u0012Ø \u0002ø¡~J½R´ø\u0015=Èêû\u008dm{Æ\râHõÅqÁÌbØ·#drÅÊ@ñã\u0084\u0093þgÚ»´ù\u0081\u009b\u0089Ë\u001dÙk\u0084HÏ\u001c§'1\u008d\u0091\u0099©ÑÆÝ\u0003EðK`þ\u0007V¥aöñ°K'\u008a\u001b\u008cýâÈÊJ(§æ\u0087\u001díï\u001b\u0081¶\u009dÖïÙ~²\u009f©íXÍ<)´\u008c\u009dTdÊ\u000f¥\u0006¸\u001aÓ¤/Ù\u0006\u0011¿\u009d\u0013ôM-1s)ñF<Èeí\u0084Zã\u001bb°Ë\u008a\u0087Aí5¾P,ö\u000eÂ5DôïdÈE¾ùä\u009fq]2Ô-\\\u0004\u0005_LÖ\u0018\u0000\u0006H¬±ì\u009aÅ"
         .length();
      char var13 = 6;
      int var25 = -1;

      label80:
      while (true) {
         String var10000 = var14.substring(++var25, var25 + var13);
         int var10001 = -1;

         while (true) {
            char[] var43;
            label75: {
               char[] var29 = var10000.toCharArray();
               int var10003 = var29.length;
               int var18 = 0;
               var43 = var29;
               int _vf_len_1 = var10003;
               char[] var53;
               int var10004;
               if (var10003 <= 1) {
                  var53 = var29;
                  var10004 = var18;
               } else {
                  var43 = var29;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label75;
                  }

                  var53 = var29;
                  var10004 = var18;
               }

               while (true) {
                  var53[var10004] = (char)(var53[var10004] ^ switch (var18 % 7) {
                     case 0 -> 71;
                     case 1 -> 28;
                     case 2 -> 92;
                     case 3 -> 89;
                     case 4 -> 114;
                     case 5 -> 125;
                     default -> 24;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var53 = var43;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var53 = var43;
                     var10004 = var18;
                  }
               }
            }

            String var60 = new String(var43).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var60;
                  if ((var25 += var13) >= var16) {
                     b = var17;
                     e = new String[26];
                     long[] var10 = new long[2];
                     int var7 = 0;
                     String var8 = "`Nï7ÏÜj\u001eêô\u001a\u009bäj\u0097ê";
                     int var9 = "`Nï7ÏÜj\u001eêô\u001a\u009bäj\u0097ê".length();
                     int var6 = 0;

                     do {
                        int var36 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var36, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var36 = var7++;
                        long var64 = (
                              ((long)var11[0] & 255L) << 56
                                 | ((long)var11[1] & 255L) << 48
                                 | ((long)var11[2] & 255L) << 40
                                 | ((long)var11[3] & 255L) << 32
                                 | ((long)var11[4] & 255L) << 24
                                 | ((long)var11[5] & 255L) << 16
                                 | ((long)var11[6] & 255L) << 8
                                 | (long)var11[7] & 255L
                           )
                           ^ var19;
                        byte var61 = -1;
                        var10[var36] = var64;
                     } while (var6 < var9);

                     f = var10;
                     j = new Integer[2];
                     long[] var4 = new long[19];
                     int var1 = 0;
                     String var2 = "\u0019A\u0085>4å\u0085\u0091sd\u0080}qäð¨/ÉÁ×\u000fUûR\t \u009a·Àúî\u0012\u0019÷n{Ê¬º@`ô|M&\u0082Ï¼C\tü`©*\u0017ûñÑV'[Â\u0000È2V\u00ad\u0089ÒR|znÎËôpÀ\u0094\u001eþ:Øm×OØö\u0016?zw\u0094;\u001e>~ó¿ìËcqQ\u0010ËÅ\u008acû©÷-\u008by\u0083\u0018\u001aR\u0085\u00182¯\u0004jFvSPQDyÄ\u0018ð\u0081";
                     int var3 = "\u0019A\u0085>4å\u0085\u0091sd\u0080}qäð¨/ÉÁ×\u000fUûR\t \u009a·Àúî\u0012\u0019÷n{Ê¬º@`ô|M&\u0082Ï¼C\tü`©*\u0017ûñÑV'[Â\u0000È2V\u00ad\u0089ÒR|znÎËôpÀ\u0094\u001eþ:Øm×OØö\u0016?zw\u0094;\u001e>~ó¿ìËcqQ\u0010ËÅ\u008acû©÷-\u008by\u0083\u0018\u001aR\u0085\u00182¯\u0004jFvSPQDyÄ\u0018ð\u0081"
                        .length();
                     int var0 = 0;

                     label49:
                     while (true) {
                        int var38 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var38, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var4;
                        var38 = var1++;
                        long var49 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var62 = -1;

                        while (true) {
                           long var66 = var49 ^ var19;
                           switch (var62) {
                              case 0:
                                 var27[var38] = var66;
                                 if (var0 >= var3) {
                                    l = var4;
                                    q = new Long[19];
                                    N = b(2772, var19 ^ 8314912088090239784L);
                                    S = b(5501, var19 ^ 3443496519520877698L);
                                    R = b(24950, var19 ^ 3281850357461289093L);
                                    O = new SpotifySample(var21);
                                    D = new long[]{3L, 6L, 12L, 20L, 30L};
                                    Y = new long[]{20L, 45L, 90L};
                                    break label80;
                                 }
                                 break;
                              default:
                                 var27[var38] = var66;
                                 if (var0 < var3) {
                                    continue label49;
                                 }

                                 var2 = "ÍÜ´\u0093c,¾êJtãË`ÈOù";
                                 var3 = "ÍÜ´\u0093c,¾êJtãË`ÈOù".length();
                                 var0 = 0;
                           }

                           int var40 = var0;
                           var0 += 8;
                           var5 = var2.substring(var40, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var4;
                           var38 = var1++;
                           var49 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var62 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var25);
                  break;
               default:
                  var17[var15++] = var60;
                  if ((var25 += var13) < var16) {
                     var13 = var14.charAt(var25);
                     continue label80;
                  }

                  var14 = "-5Gvú\u00044â«©1?è ¾\u0085\u008a\u0081ÀEÍ¾ò\u0098ØëX\u0088Þ\n2\u0095Ëå:÷e\u0004w0\u0019Õ\u009cEV9¼\u0094KÝZÒÇ ²!þ\u000b\u0012Ö\u0005(¾Æh\u0082YÐ\u0001";
                  var16 = "-5Gvú\u00044â«©1?è ¾\u0085\u008a\u0081ÀEÍ¾ò\u0098ØëX\u0088Þ\n2\u0095Ëå:÷e\u0004w0\u0019Õ\u009cEV9¼\u0094KÝZÒÇ ²!þ\u000b\u0012Ö\u0005(¾Æh\u0082YÐ\u0001"
                     .length();
                  var13 = '9';
                  var25 = -1;
            }

            var10000 = var14.substring(++var25, var25 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 16587) & 65535;
      if (e[var3] == null) {
         char[] var4 = b[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 14;
            case 1 -> 69;
            case 2 -> 99;
            case 3 -> 148;
            case 4 -> 30;
            case 5 -> 126;
            case 6 -> 76;
            case 7 -> 96;
            case 8 -> 68;
            case 9 -> 145;
            case 10 -> 49;
            case 11 -> 193;
            case 12 -> 53;
            case 13 -> 225;
            case 14 -> 1;
            case 15 -> 7;
            case 16 -> 43;
            case 17 -> 71;
            case 18 -> 232;
            case 19 -> 121;
            case 20 -> 209;
            case 21 -> 158;
            case 22 -> 170;
            case 23 -> 46;
            case 24 -> 27;
            case 25 -> 149;
            case 26 -> 117;
            case 27 -> 40;
            case 28 -> 144;
            case 29 -> 54;
            case 30 -> 11;
            case 31 -> 83;
            case 32 -> 44;
            case 33 -> 128;
            case 34 -> 223;
            case 35 -> 221;
            case 36 -> 77;
            case 37 -> 102;
            case 38 -> 91;
            case 39 -> 140;
            case 40 -> 97;
            case 41 -> 213;
            case 42 -> 239;
            case 43 -> 111;
            case 44 -> 81;
            case 45 -> 15;
            case 46 -> 42;
            case 47 -> 188;
            case 48 -> 29;
            case 49 -> 107;
            case 50 -> 251;
            case 51 -> 245;
            case 52 -> 65;
            case 53 -> 120;
            case 54 -> 162;
            case 55 -> 142;
            case 56 -> 92;
            case 57 -> 115;
            case 58 -> 172;
            case 59 -> 133;
            case 60 -> 66;
            case 61 -> 79;
            case 62 -> 124;
            case 63 -> 55;
            case 64 -> 21;
            case 65 -> 249;
            case 66 -> 88;
            case 67 -> 31;
            case 68 -> 34;
            case 69 -> 90;
            case 70 -> 74;
            case 71 -> 163;
            case 72 -> 138;
            case 73 -> 3;
            case 74 -> 95;
            case 75 -> 58;
            case 76 -> 47;
            case 77 -> 151;
            case 78 -> 220;
            case 79 -> 242;
            case 80 -> 45;
            case 81 -> 33;
            case 82 -> 0;
            case 83 -> 183;
            case 84 -> 94;
            case 85 -> 228;
            case 86 -> 218;
            case 87 -> 222;
            case 88 -> 187;
            case 89 -> 207;
            case 90 -> 16;
            case 91 -> 73;
            case 92 -> 238;
            case 93 -> 113;
            case 94 -> 206;
            case 95 -> 230;
            case 96 -> 198;
            case 97 -> 161;
            case 98 -> 106;
            case 99 -> 127;
            case 100 -> 139;
            case 101 -> 4;
            case 102 -> 70;
            case 103 -> 146;
            case 104 -> 174;
            case 105 -> 184;
            case 106 -> 59;
            case 107 -> 196;
            case 108 -> 84;
            case 109 -> 9;
            case 110 -> 56;
            case 111 -> 216;
            case 112 -> 118;
            case 113 -> 166;
            case 114 -> 135;
            case 115 -> 250;
            case 116 -> 167;
            case 117 -> 147;
            case 118 -> 235;
            case 119 -> 119;
            case 120 -> 254;
            case 121 -> 208;
            case 122 -> 52;
            case 123 -> 122;
            case 124 -> 171;
            case 125 -> 125;
            case 126 -> 197;
            case 127 -> 50;
            case 128 -> 154;
            case 129 -> 13;
            case 130 -> 38;
            case 131 -> 23;
            case 132 -> 109;
            case 133 -> 160;
            case 134 -> 231;
            case 135 -> 226;
            case 136 -> 12;
            case 137 -> 63;
            case 138 -> 153;
            case 139 -> 67;
            case 140 -> 129;
            case 141 -> 131;
            case 142 -> 181;
            case 143 -> 199;
            case 144 -> 62;
            case 145 -> 159;
            case 146 -> 86;
            case 147 -> 157;
            case 148 -> 37;
            case 149 -> 152;
            case 150 -> 19;
            case 151 -> 8;
            case 152 -> 189;
            case 153 -> 36;
            case 154 -> 143;
            case 155 -> 110;
            case 156 -> 234;
            case 157 -> 72;
            case 158 -> 210;
            case 159 -> 114;
            case 160 -> 246;
            case 161 -> 217;
            case 162 -> 150;
            case 163 -> 155;
            case 164 -> 200;
            case 165 -> 64;
            case 166 -> 134;
            case 167 -> 20;
            case 168 -> 61;
            case 169 -> 179;
            case 170 -> 195;
            case 171 -> 224;
            case 172 -> 248;
            case 173 -> 104;
            case 174 -> 190;
            case 175 -> 173;
            case 176 -> 240;
            case 177 -> 201;
            case 178 -> 108;
            case 179 -> 17;
            case 180 -> 175;
            case 181 -> 89;
            case 182 -> 116;
            case 183 -> 51;
            case 184 -> 132;
            case 185 -> 180;
            case 186 -> 202;
            case 187 -> 41;
            case 188 -> 164;
            case 189 -> 178;
            case 190 -> 25;
            case 191 -> 32;
            case 192 -> 28;
            case 193 -> 194;
            case 194 -> 100;
            case 195 -> 5;
            case 196 -> 182;
            case 197 -> 215;
            case 198 -> 136;
            case 199 -> 212;
            case 200 -> 237;
            case 201 -> 247;
            case 202 -> 253;
            case 203 -> 112;
            case 204 -> 93;
            case 205 -> 192;
            case 206 -> 98;
            case 207 -> 205;
            case 208 -> 229;
            case 209 -> 204;
            case 210 -> 101;
            case 211 -> 22;
            case 212 -> 156;
            case 213 -> 24;
            case 214 -> 2;
            case 215 -> 252;
            case 216 -> 137;
            case 217 -> 78;
            case 218 -> 168;
            case 219 -> 211;
            case 220 -> 176;
            case 221 -> 26;
            case 222 -> 130;
            case 223 -> 233;
            case 224 -> 255;
            case 225 -> 39;
            case 226 -> 48;
            case 227 -> 165;
            case 228 -> 227;
            case 229 -> 177;
            case 230 -> 75;
            case 231 -> 243;
            case 232 -> 186;
            case 233 -> 214;
            case 234 -> 10;
            case 235 -> 123;
            case 236 -> 87;
            case 237 -> 85;
            case 238 -> 219;
            case 239 -> 103;
            case 240 -> 236;
            case 241 -> 82;
            case 242 -> 191;
            case 243 -> 244;
            case 244 -> 6;
            case 245 -> 141;
            case 246 -> 57;
            case 247 -> 185;
            case 248 -> 18;
            case 249 -> 203;
            case 250 -> 80;
            case 251 -> 60;
            case 252 -> 241;
            case 253 -> 35;
            case 254 -> 105;
            default -> 169;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         e[var3] = new String(var4).intern();
      }

      return e[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18978;
      if (j[var3] == null) {
         j[var3] = (int)(f[var3] ^ var1);
      }

      return j[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 9967) & 32767;
      if (q[var3] == null) {
         q[var3] = l[var3] ^ var1;
      }

      return q[var3];
   }
}
