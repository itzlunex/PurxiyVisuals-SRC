package dev.purxiy.features.spotify;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YF;
import dev.purxiy.loader.fabric.bridge.MixinListener_YG;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_310;

public final class SpotifyModule extends dev.purxiy.loader.fabric.module.FeatureModule {
   public static final String b;
   public static final String D;
   public static final String h;
   public static final String N;
   public static final String k;
   public static final String R;
   public static final String C;
   public static final String B;
   public static final String A;
   public static final String l;
   public static final String s;
   private static final dev.purxiy.core.setting.NumberSetting.a v;
   public final dev.purxiy.core.setting.ModeSetting J;
   public final dev.purxiy.core.setting.ModeSetting m;
   public final dev.purxiy.core.setting.BooleanSetting d;
   public final dev.purxiy.core.setting.BooleanSetting w;
   public final dev.purxiy.core.setting.ModeSetting G;
   public final dev.purxiy.core.setting.ModeSetting E;
   public final dev.purxiy.core.setting.ModeSetting z;
   public final dev.purxiy.core.setting.ModeSetting F;
   public final dev.purxiy.core.setting.NumberSetting L;
   public final dev.purxiy.core.setting.NumberSetting X;
   public final dev.purxiy.core.setting.BooleanSetting W;
   public final dev.purxiy.core.setting.BooleanSetting Y;
   public final dev.purxiy.core.setting.NumberSetting p;
   public final dev.purxiy.core.setting.ModeSetting c;
   public final dev.purxiy.core.setting.ModeSetting t;
   public final dev.purxiy.core.setting.BooleanSetting g;
   public final dev.purxiy.core.setting.BooleanSetting e;
   public final dev.purxiy.core.setting.NumberSetting Z;
   public final dev.purxiy.core.setting.ModeSetting S;
   public final dev.purxiy.core.setting.ModeSetting y;
   public final dev.purxiy.core.setting.NumberSetting r;
   public final dev.purxiy.core.setting.IntSetting O;
   public final dev.purxiy.core.setting.IntSetting U;
   public final dev.purxiy.core.setting.IntSetting i;
   public final dev.purxiy.core.setting.IntSetting Q;
   public final dev.purxiy.core.setting.IntSetting K;
   final SpotifySpotifyPlayerCard V;
   final SpotifySpotifyLyrics u;
   private long M;
   private float T;
   private static final String[] a;
   private static final String[] f;

   public SpotifyModule() {
      super("spotify_player", "Spotify Player", "Your music on screen, with lyrics to sing along", "music");

            int var1x = 0;
long var1 = 6290745105703L;
      long var10001 = var1 ^ 109969854405850L;
      int var9 = (int)((var1 ^ 109969854405850L) >>> 56);
      int var10 = (int)((var1 ^ 109969854405850L) << 8 >>> 32);
      int var11 = (int)(var10001 << 40 >>> 40);
      long var14 = var1 ^ 135197556848336L;
      var10001 = var1 ^ 136013084276938L;
      int var16 = (int)((var1 ^ 136013084276938L) >>> 48);
      int var17 = (int)((var1 ^ 136013084276938L) << 16 >>> 32);
      int var18 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 67127426726384L;
      int var19 = (int)((var1 ^ 67127426726384L) >>> 48);
      int var20 = (int)((var1 ^ 67127426726384L) << 16 >>> 32);
      int var21 = (int)(var10001 << 48 >>> 48);
      long var22 = var1 ^ 3276185684678L;
      int var32 = -1382002080 - -((char)-24350);

      this.M = -1L;
      String[] var255 = new String[4];
      var255[0] = "Split";
      var255[1] = "Combined";
      var255[2] = "Lyrics only";
      var255[3] = "Player only";
      this.J = this.mode("layout", "Layout", "Where the lyrics and the player go", "Split", var255);
      String[] var258 = new String[2];
      var258[0] = "On screen";
      var258[1] = "In the world";
      this.E = this.mode("lyrics_place", "Lyrics", "On your screen, or out in the world: on the ground or across the sky", "On screen", var258);
      String[] var261 = new String[3];
      var261[0] = "On the ground";
      var261[1] = "In the sky";
      var261[2] = "Ground and sky";
      this.z = this.mode(
         "world_where",
         "Where",
         "On the ground in front of you, across the sky, or both: on the ground, and in the sky while you fly or look up",
         "On the ground",
         var261
      );
      String[] var264 = new String[2];
      var264[0] = "As sung";
      var264[1] = "Whole line";
      this.F = this.mode(
         "world_words",
         "Words",
         "Every word appears as it is sung (on the ground one left, one right of your way), or the whole line at once",
         "As sung",
         var264
      );
      this.L = this.number(
         "world_distance", "Distance", "How far ahead of you the words are written on the ground", 6.0, 3.0, 16.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks")
      );
      this.X = this.number("world_size", "Size", "How large the words are written", 1.0, 0.6, 1.6, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.W = this.bool("world_open_sky", "Only in open sky", "Blocks hide the words: they only show where you can see the sky", true);
      this.Y = this.bool("lyrics_menus", "In the menus", "On the ground of the main menu's world, and beside Minecraft's other menus", true);
      int var33 = -1382002080 - -((char)-24348);
      this.section("Player");
      this.V = new SpotifySpotifyPlayerCard(this);
      String[] var271 = new String[3];
      var271[0] = "Always";
      var271[1] = "In chat";
      var271[2] = "Hidden";
      this.m = this.mode("controls", "Controls", "The buttons below the song", "Always", var271);
      this.d = this.bool("art", "Album art", null, true);
      this.w = this.bool("visualizer", "Visualizer", "Little bars that move with the music", true);
      String[] var275 = new String[2];
      var275[0] = "Purxiy";
      var275[1] = "Album";
      this.G = this.mode("colors", "Colours", "Purxiy's purple, or the colour of the album cover", "Purxiy", var275);
      int var34 = -1382002080 - -((char)-24381);
      this.section("Lyrics");
      this.u = new SpotifySpotifyLyrics(this);
      this.p = this.number("lines", "Lines", "How many lines you see at once", 2.0, 1.0, 5.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.INTEGER);
      String[] var278 = new String[3];
      var278[0] = "Narrow";
      var278[1] = "Normal";
      var278[2] = "Wide";
      this.c = this.mode("width", "Width", null, "Normal", var278);
      String[] var281 = new String[4];
      var281[0] = "Auto";
      var281[1] = "Left";
      var281[2] = "Centre";
      var281[3] = "Right";
      this.t = this.mode("align", "Alignment", "Auto follows where the lyrics are on screen", "Auto", var281);
      this.g = this.bool("sweep", "Word sweep", "The words light up as they are sung", true);
      this.e = this.bool("glow", "Glow", "A soft glow around the line being sung", true);
      this.Z = this.number("lyrics_timing", "Timing", "For a song whose lyrics run early or late", 0.0, -2.0, 2.0, 0.05, v);
      int var35 = -1382002080 - -((char)-24333);
      this.section("Playback");
      String[] var287 = new String[2];
      var287[0] = "Spotify";
      var287[1] = "Any player";
      this.S = this.mode("source", "Follow", "Spotify, or whichever app plays music", "Spotify", var287);
      String[] var289 = new String[3];
      var289[0] = "Show";
      var289[1] = "Dim";
      var289[2] = "Hide";
      this.y = this.mode("paused", "When paused", null, "Dim", var289);
      this.r = this.number("volume_step", "Volume step", "For the volume keys and scrolling", 0.05, 0.01, 0.2, 0.01, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      int var36 = -1382002080 - -((char)-24305);
      this.section("Keys");
      this.O = this.keybind("key_play", "Play / pause", null);
      this.U = this.keybind("key_next", "Next track", null);
      this.i = this.keybind("key_previous", "Previous track", null);
      this.Q = this.keybind("key_volume_up", "Volume up", null);
      this.K = this.keybind("key_volume_down", "Volume down", null);

      for (dev.purxiy.core.setting.Setting var25 : List.of(this.m, this.d, this.w, this.G, this.V.size, this.V.background)) {
         var25.visibleWhen(this::showsPlayer);
      }

      this.V.opacity.visibleWhen(() -> {
         boolean var3x = false;
         return this.showsPlayer() && this.V.background.enabled();
      });
      this.E.visibleWhen(() -> {
         boolean var3x = false;
         return !this.J.is(a(1715706300 - (char)-8191, 1715575230 + (char)-4439, (int)var22));
      });
      this.z.visibleWhen(this::inWorld);
      this.F.visibleWhen(this::inWorld);
      this.L.visibleWhen(() -> {
         boolean var3x = false;
         return this.inWorld() && !this.inSky();
      });
      this.X.visibleWhen(this::inWorld);
      this.W.visibleWhen(() -> {
         long var4 = (long)var1x << 48 | (long)var17 << 32 >>> 16 | (long)var18 << 48 >>> 48;
         boolean var6 = false;
         return this.inWorld() && (this.inSky() || this.groundAndSky());
      });
      this.Y.visibleWhen(() -> {
         long var4 = (long)var1x << 56 | (long)var10 << 32 >>> 8 | (long)var11 << 40 >>> 40;
         boolean var6 = false;
         return !this.J.is(a(-138672060 + -((char)-26467), -138672060 + -((char)-22071), (int)var4));
      });

      for (dev.purxiy.core.setting.Setting var28 : List.of(this.u.size, this.u.background)) {
         var28.visibleWhen(this::showsLyricsStrip);
      }

      this.u.opacity.visibleWhen(() -> {
         boolean var3x = false;
         return this.showsLyricsStrip() && this.u.background.enabled();
      });
      this.c.visibleWhen(() -> {
         boolean var3x = false;
         return this.showsLyricsStrip() || this.inWorld();
      });

      for (dev.purxiy.core.setting.Setting var29 : List.of(this.p, this.t, this.g, this.e, this.Z)) {
         var29.visibleWhen(() -> {
            boolean var3x = false;
            return !this.J.is(a(-1879543800 - -((char)-10843), -1879412730 + -((char)-1131), (int)var14));
         });
      }

      this.t.visibleWhen(this::showsLyricsStrip);
      this.g.visibleWhen(() -> {
         int var3x = 0;
         long var4 = (long)var1x << 48 | (long)var20 << 32 >>> 16 | (long)var3x << 48 >>> 48;
         boolean var6 = false;
         return !this.J.is(a(-3407820 - -19033, -3407820 - -31517, (int)var4)) && !this.inWorld();
      });
      this.enabledByDefault();
   }

   public List<dev.purxiy.hud.HudElement> parts() {
      return List.of(this.u, this.V);
   }

   boolean showsPlayer() {
      return !this.J.is("Lyrics only");
   }

   public boolean inWorld() {
      if (!this.J.is("Player only")) {
         if (this.E.is("In the world")) {
            return true;
         }
      }

      return false;
   }

   public boolean inSky() {
      return this.z.is("In the sky");
   }

   public boolean groundAndSky() {
      return this.z.is("Ground and sky");
   }

   public boolean onlyOpenSky() {
      return (this.inSky() || this.groundAndSky()) && this.W.enabled();
   }

   public boolean inMenus() {
      return !this.J.is("Player only") && this.Y.enabled();
   }

   boolean showsLyricsStrip() {
      if (!this.J.is("Split")) {
         if (!this.J.is("Lyrics only")) {
            return false;
         }
      }

      return !this.inWorld();
   }

   boolean combined() {
      return this.J.is("Combined") && !this.inWorld();
   }

   void frame(dev.purxiy.hud.HudHelper_W var1) {
      this.frame(var1.dt);
   }

   void frame(float var1) {
      dev.purxiy.gfx.GfxPurxiyHUD var2 = dev.purxiy.gfx.GfxPurxiyHUD.get();
      if (var2.frame() != this.M) {
         this.M = var2.frame();
         SpotifySample var3 = dev.purxiy.features.spotify.SpotifySample.get();
         var3.keepAlive(this.w.enabled() && this.showsPlayer());
         var3.frame();
         SpotifyHelper_A var4 = var3.live();
         this.T = var4.track() != null && !var4.playing() ? this.T + var1 : 0.0F;
      }
   }

   boolean visible(SpotifyHelper_A var1) {
      if (var1.track() != null) {
         if (!this.y.is("Hide") || !(this.T > 3.0F)) {
            return true;
         }
      }

      return false;
   }

   float pausedAlpha(SpotifyHelper_A var1) {
      if (!var1.sample()) {
         if (this.y.is("Dim")) {
            return 1.0F - 0.45F * Math.max(0.0F, Math.min(1.0F, (this.T - 1.2F) / 0.6F));
         }
      }

      return 1.0F;
   }

   public void onKey(int var1, boolean var2) {
      long var3 = 62370848391214L;
      if (this.enabled() && var1 != -1) {
         SpotifyHelper_A var5 = dev.purxiy.features.spotify.SpotifySample.get().live();
         if (var5.track() != null) {
            boolean var6 = this.showsPlayer() && this.V.shownOnScreen();
            if (!var2 && this.O.matches(var1)) {
               var5.togglePlay();
               if (!var6) {
                  String var11 = this.name();
                  String var17;
                  if (var5.playing()) {
                     int var16 = -666622020 + -((char)-1670);
                     int var29 = -666622020 + -((char)-2245);
                     int var43 = (int)var3;
                     var17 = "Playing";
                  } else {
                     int var18 = -666622020 + -((char)-1719);
                     int var30 = -666622020 + -((char)-22348);
                     int var44 = (int)var3;
                     var17 = "Paused";
                  }

                  String var32;
                  if (var5.playing()) {
                     int var31 = -666622020 + -((char)-1659);
                     int var45 = -666622020 + -((char)-13864);
                     int var53 = (int)var3;
                     var32 = "play";
                  } else {
                     int var33 = -666622020 + -((char)-1822);
                     int var46 = -666622020 + -((char)-6527);
                     int var54 = (int)var3;
                     var32 = "pause";
                  }

                  dev.purxiy.hud.NotificationToast.push(var11, var17, var32, true);
               }
            } else if (!var2 && this.U.matches(var1)) {
               var5.next();
               if (!var6) {
                  String var10 = this.name();
                  int var15 = -666622020 + -((char)-1651);
                  int var27 = -666622020 + -((char)-17314);
                  int var41 = (int)var3;
                  var27 = -666622020 + -((char)-1715);
                  var41 = 666622020 + (char)-1377;
                  int var52 = (int)var3;
                  dev.purxiy.hud.NotificationToast.push(var10, "Next track", "skip-forward", true);
               }
            } else if (!var2 && this.i.matches(var1)) {
               var5.previous();
               if (!var6) {
                  String var9 = this.name();
                  int var14 = -666622020 + -((char)-1698);
                  int var25 = 666622020 + (char)-13816;
                  int var39 = (int)var3;
                  var25 = -666622020 + -((char)-1637);
                  var39 = -666622020 + -((char)-1155);
                  int var51 = (int)var3;
                  dev.purxiy.hud.NotificationToast.push(var9, "Previous track", "skip-back", true);
               }
            } else if (this.Q.matches(var1) || this.K.matches(var1)) {
               if (var5.volume() < 0.0F) {
                  String var8 = this.name();
                  int var13 = -666622020 + -((char)-1825);
                  int var23 = 666622020 + (char)-22011;
                  int var37 = (int)var3;
                  var23 = -666622020 + -((char)-1798);
                  var37 = -666622020 + -((char)-15938);
                  int var50 = (int)var3;
                  dev.purxiy.hud.NotificationToast.push(var8, "Play something first to set the volume", "volume-2", false);
                  return;
               }

               float var7 = this.r.floatValue() * (float)(this.Q.matches(var1) ? 1 : -1);
               var5.setVolume(var5.volume() + var7);
               String var10000 = this.name();
               int var10001 = Math.round(var5.volume() * 100.0F);
               String var12 = "Volume " + var10001 + "%";
               String var20;
               if (var5.volume() <= 0.0F) {
                  var20 = "volume-x";
               } else if (var5.volume() < 0.5F) {
                  var20 = "volume-1";
               } else {
                  var20 = "volume-2";
               }

               dev.purxiy.hud.NotificationToast.push(var10000, var12, var20, true);
            }
         }
      }
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      long var2 = 88994819323801L;
      long var4 = var2 ^ 90602362971939L;
      var1.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      dev.purxiy.features.spotify.SpotifySample.install(this, var1);
      var1.own(this.V.start(var1));
      var1.own(this.u.start(var1));
      var1.onFrame(var1x -> this.frame((float)var1x));
      var1.own(MixinListener_Y1.VIEW.subscribe(0, (var0, var1x, var2x, var3) -> SpotifyMove.beginFrame(var0, var1x, var2x)));
      var1.own(MixinListener_Y1.AFTER_WORLD.subscribe(200, SpotifyMove::render));
      var1.own(MixinListener_YF.install(SpotifyWholeLine::draw));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onActualAttack((var0, var1x) -> SpotifyMove.attacked(var0, var1x)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onKey((var3, var4x, var5) -> {
         boolean var6 = false;
         if (var5 != 0 && class_310.method_1551().field_1755 == null) {
            int var10002;
            label20: {
               var10002 = var5;
               byte var10003 = 0;
               if (var4 > 1L) {
                  if (false) {
                     break label20;
                  }

                  var10003 = 2;
               }

               var10002 = var5 == var10003 ? 1 : 0;
            }

            this.onKey(var3, (var10002 != 0));
         }
      }));
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> new SpotifyHelper_Q(this)));
      var1.own(SpotifySample::uninstall);
      var1.own(MixinListener_YG.install(new MixinListener_YG.d() {
         @Override
         public void frame() {
            dev.purxiy.features.spotify.SpotifySample.get().frame();
         }
      }));
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new SpotifyHelper_U(this);
   }
   static {
      long var7 = 17473891226210L;
      int var9 = (int)((var7 ^ 100522099382931L) >>> 32);
      int var10 = (int)((var7 ^ 100522099382931L) << 32 >>> 32);
      String[] var5 = new String[153];
      int var3 = 0;
      String var2 = "½\rM¯ò©ô2\u0085¸¬½Ý\bé`\u0012Ýï\u0090&»\tà\u0095óS=n7ú\u0087\u0007lS\u00ad5à¾Z\u0006]B~[èö\u0005íb\u007f\\;\u000f/²óñZ\u008eeHæÞrrþ+]\u0005\u0090%´sÝ\u00078k8Vè=Ú\u000eò\u001a\b8¥»\u007fèÒ\u001d=<\u0093[\u0006aÕÝ©\u009c¨\u000b,\u0088\u001c×\u000b/{&â2\u0081\u00042Çï_\b\u0099²aÿ\u0007£W<\tË\u0093\u0096\u0093\u0091v¢ù5\u000b~QMõõkÛßA\u0085µ\u000b½|\nIÉü\\K\u008dx\n\u0007\u0096òò\u0001\u000b8'\f¦\u0014ýd÷xAß¥yks\u0006\u0098Md\u0018hV\u0006GÒt\u0084×W\u0007Þë\u0089Ô\u0011Éû\u0006>½\u008b¦ø9\u000euÄ\u0091£Ý\u0083|\u0094O³ãê?\u00838¾Ã\u0088ëêS\u007fit\b\u0097\u00014·or&¬\u008bÝ)z¯¹\u0081\u008d\u0010 \u008a\u009dðþL\u009coC}ñÖ\n./Bïkn¾ê²v>ñ\u0012sÅ+\f\u008bÂX¾C#×´w\u00141Þ\u0006]Õù\u0013\u0013-\u000b´ÍH·Rª\u009fI\u007f®\u0004\u000euNµòY©ì®}d\u0081\u0010sÜ\nº\u0096Õ\ræt½=\u0016ï\u0004\u001c0÷\u0083\u0007¸\u001f(Øêì\u009a\u0004\u001eN\u008fÙ\fà\u009dæ½\u0087ëZc\\«\u0006¡\u000bïá#2?\u001a2_Êl²\u000b(qW\u0087Æ¿ËÊõÞU\u0006þn\u0099Â\u0089J\u0004z\u0094\u0085\u001e\n²É\u007fß§\u000fK5à«\u0010°PµáshÞ\u0007ÑÝì¯\u001fßÂY\u0006?À{Æ6\u001f+.«±ðè\u0091¬\u009a½´\u0010cÐü8¥y)7óP\u008f\u0089=]0ÿ£¦\u009dÁÔ\u0014íÞ\u0099¿\u008a\u0081:1äï\u000bõ\u0094ì;±(%8(\u0080î\u0006Ðt6\u0002\u0013´\u000b\"NÝ\u000f34|R\u0019[\u0098\u0005\u0003\u0000Ð\u0001\u009e\t÷4\u00971Ü«§µ\u008f\u000e&óm\u0006E\u0014Ñe¶ìd\u0002¨Þ\u00076Çç\u0088z\u0093É\u0004\u0081h\u0002\u0086\u0006É\u0000¥\u000eãá\nMrÐü8¼âa²a\u0003A\u001bà\u0004\u0018l³\u009d#<©UA\u0010\b\u0013\u0089ë\u0090=[J½Ø4ýã@\b¥\u0002\u001beÍ´;[_\u0085\u009e;\u0086\u007f\u0096\u00053uZ\u0088Ú\foFð\u008fs\u0082sæ]èq0\u0007¥t\u009doêõ\u0092\u0003\u0014¶Ò\b\u008b\u008cÌW\u0011?5q\u0006M\u009d£oãw\u000bËÞû\u0004#U\u0001\u001f\rlß\bøö\ty\u001d\u0095\u0082a?Éu5\u001dK´µ\u008d=Ù·÷ Hõ\u008ai+Âèí¡FTµ\u0011Á1oªj¾\u0088\u0099§/ .Û\u008dì\\_Q2PaÃnSjn¬\u0088\u0086\u0002\u0003Ê\u0096-l\u0081\u0013\u001e¤ÁË«\u0089[e1éuA%b\u008eËs[|ÍL\u0002\u009fo2\u008c/oUbªn\u0083¾\u009f1»ÒÈ\u009a\u0089ÞI3ý\u001fPo\u0007\u0019²\u008dþ)\u009aÙ \u009d¼\u0002Ú(ÉüzËÕX\u008d_é£ÉËíð°\u0005d\r m\u009c\u008fø\u001f´\\ê\u0007\u0096\u0006\u009a4ìF\rEÙ@ï}[¡H,\u008eoaç=Ù\tzðú\u0014¿Ê\u008a\u00ad3nÉ»\u001beÅz\nòF\u000e¯gÎ]9\u0084ìÒÍ\f_\"ýã\u009dÑR\u001e,}\u0085Z&ºä$æûA\u000fÛoöJxÚ£\u0017ûgñkÉÛÈøÕc1&_\u0001l\u000e\u001bæ\u008bÞNn\u001c\u0005GpÔ(\u000b\u0004\u000fûÞ\\\f3è\u009c\u0013È>³Ähî¾ñ\n\u0004\u0090;*\u0084ïÏÞ°\u0093\u0005§æå\u0011\u0001\u000e«P÷Õ¢o)G\u0004\u0091'æPB\t\u008ddk0=´YÀº\f+\u001d7\n\u008fS\u000f¾bµC\f\u000e-\u0089\fIiýTX\u0006Kröj@\b\u0088a=ër\u0083äï\u0006[¸\u001c¦g\u0081\u0007\u009a\u0099zÂ\u0007]\u000b\u0007\u001cU\u001alËXc\t\b\u001fî\u0002\u009eDC¿\t\u000b\u009a\t\u008d/ê¹\u0088+\u009dâX\n\u0015¡\u008bÒ9®\u0098\u0001\u009a-J¦Z;\u00ad/AZèÛ\u0090\u0003ú´&\u007f@$çÌ\b&ËG¹úWúQ\u009fP\u001e\u0093$s5ë\u008eL-E\u0006\u0018\u0087F\u0013¸;ÜäÔ\u0092w.`\u008f6$n·Å\u007fZöWHi§>vláåé]\tt\u001bìÆÚH\u00001ÿ\u0006\u0081\bî\u000f\u0086½1y4n\u0014\u009cç\n·dòìV]`Þ\u0007[\u00179+\u0095GëÄæ×Ôí`\u008b\u009e\u0013\u0095«\u0096W\u008bÆè\u0094Yü\u0006¢\n.<I·\u0006¶¯\u0097g£\u0089\u0004!â©û\u0006Ý5Ù©\u0081'\u0005cé\u008a-\u0085\f7EÏN±=\u0089w¼lHÑ\u000e¥¬âîøaÔ³§v\u0093QFö\bÀ=7vKå²\u0015\t\"³Ý°3Ã|ª\u001d\u0004sö\u0018w\u0005\u009e\u001e/Úi\fÔ£³\u0092>¦x\u001e\u0088\u0004\u009cT\u0005ÂÂ:ý\u0000\u001fÔ\u0013ÅñI\u0010@F\u0097\n~\t;\u009e·^t\u001cÅ ><)òª\fÎ3\u0087?\r\u0004\u0092:\u001eW\u0006Úú\u0081C\u009a \u00058Ó¶\\~\u0005Í\u0016-Ã!\u0005Íý\u0085\u0099!\b\u009f4ûAªÖÿE\n:«åuÄrF»/Y\u0006W¢«Æ$½\u0007wê<MÖF\u0016\n\u009b\nõAÆô\u0006k'C\nâ@ç0\u001f¬¼¶Þ\u009e!é\u009a¨ÀY?NÌ°»ó\u0084\u0099Ô½þ\u009f\u0091M//Á\nÒë\u0019y¹\u0011\u001fÃ]_\u000bC\u0086ÙêÖåeÙTìÂ\u000eâ\u0000Þß\u0087.\u0086v\u008d\u0097übÚp\u0005¿\u0085á\u00adÇD-KJ\u0082\u0006\u0018Ê\u0096ÐüDñºcÜ)4B p¯\u0096È(beð\u001aïÀ*bªÉ÷\u008cðêeû\u0010Éóº¹0×$ìUØD|.¹xf©êõd¼:fÄ\u001fæ\u0083\u0007³ÝVä\u009f\u0084µ\tçPáMQÞ9øÇ\b\u007f\u0098RÕÂoOx\n(\u008c\u0093\u001d!F\u0088=\u0088è\nò\u0083w\u0096¦&k\u0010ä\u000f\b`ýÚ¾#(°\u00ad%¨¯*Îª.\u0092-â\n;çGJv\u0089\u008bjf\u008aüÖ\u0004ç\u008c¦ôfï\u0092ª\u0015!\u0098mÏ\u0015\"£ÝÅ\u009d\u0010ÄEºñ{ª6\u00ad\u0003\u0084\u0091Ö\u007f\u0094\u00adëG÷\u001e\u008a~r*¸«Z\u00ad\u0014\u0095\u0006\u0000KÞg\u0080°\b\u0001\u0083\u009d¶;\u0003p¿\u000b5\fô(²JEt$\to$'³<w\u0015\u001a\u0099\u0086°å\u0019¤!\"Ñ\u0093>Ô\u0088G\f\u001eùçãÔÍq\u009bw_{¾·\u009fæ\u0006aü-^\u0019ù\ró\u008fhV)z\u000bÖ+\rË\u0019Ö\u0003\u0090ÔÚ\u0004¸Ò=J\r4tiheù\u0013ÿòr&¦\u0010\u0005\u001eÉ\u008e\u008eÿ)K*üÖÆµ\u001c\u00936þt'©èM<ý\u0013æ\u009a\u0019bÒ\n\u0004\u0014¹\u0083\u009fó!negoÔ\u0089£Eåë\bç$ÓU×\u0081!\u0099\u0007\u001c«\u00ad©%®ö&v¥\u009c\u001dúíî£ü©\u000f¢\u0081\u008dÝ\u009a\u009fºÀtßnv~\u000e\u008aÃB\u0098Âå,\u0007¥Î-\u0093rkíÐ\\á?K<Lª\u0006xM0ns\u0014¼\u008d\u008f¦\\×9ÃrïrcNûÓòý\u0096\u000eÿ¥AÉ³\u0017\"Úf{\u0011ÔÊç}ÝE/í\túÉC\u0096\u00131\u008agrq\u000bà â¼\u0090\u00820BòØï0Û\u000b0I«\u0085¹>\u0012i\u0003øÖ\u0087\u0015~Rnl¸ÂR\u0099+Z\u009bûü\u007f\n\u0002SÖæ\u00899\u009dÒ*\u0015\u0005²\u00054¯<\rýIPÏB\r÷an¡µÜb\u000e\u007fuFÖ \u000e}&#\u0084Ö\u000fþ\u007f\rÁ1×À²ìé]\u00ad&Í,m/6¾¨\u0016êøöÂªO\u0000\u008d!é\u009a¼UÌ÷UáG$ÌX±ºÅdíÚÓh>\u009eâÏÄ\u0085ïø\u0084\u009b\u001e8}æ\u0004'^\u0090N\b8P\u0011\u00ad\u0000\u0006å6\n¿&Q\u00132\u0092ïDÇX\bPÜ·]~~ØZ\u001a\u001b7±\u0092\u0099h\u0093Ì!dä\u000b\u0088Ú=;Xôâ¹9\u001c[¡)Õ";
      int var4 = "½\rM¯ò©ô2\u0085¸¬½Ý\bé`\u0012Ýï\u0090&»\tà\u0095óS=n7ú\u0087\u0007lS\u00ad5à¾Z\u0006]B~[èö\u0005íb\u007f\\;\u000f/²óñZ\u008eeHæÞrrþ+]\u0005\u0090%´sÝ\u00078k8Vè=Ú\u000eò\u001a\b8¥»\u007fèÒ\u001d=<\u0093[\u0006aÕÝ©\u009c¨\u000b,\u0088\u001c×\u000b/{&â2\u0081\u00042Çï_\b\u0099²aÿ\u0007£W<\tË\u0093\u0096\u0093\u0091v¢ù5\u000b~QMõõkÛßA\u0085µ\u000b½|\nIÉü\\K\u008dx\n\u0007\u0096òò\u0001\u000b8'\f¦\u0014ýd÷xAß¥yks\u0006\u0098Md\u0018hV\u0006GÒt\u0084×W\u0007Þë\u0089Ô\u0011Éû\u0006>½\u008b¦ø9\u000euÄ\u0091£Ý\u0083|\u0094O³ãê?\u00838¾Ã\u0088ëêS\u007fit\b\u0097\u00014·or&¬\u008bÝ)z¯¹\u0081\u008d\u0010 \u008a\u009dðþL\u009coC}ñÖ\n./Bïkn¾ê²v>ñ\u0012sÅ+\f\u008bÂX¾C#×´w\u00141Þ\u0006]Õù\u0013\u0013-\u000b´ÍH·Rª\u009fI\u007f®\u0004\u000euNµòY©ì®}d\u0081\u0010sÜ\nº\u0096Õ\ræt½=\u0016ï\u0004\u001c0÷\u0083\u0007¸\u001f(Øêì\u009a\u0004\u001eN\u008fÙ\fà\u009dæ½\u0087ëZc\\«\u0006¡\u000bïá#2?\u001a2_Êl²\u000b(qW\u0087Æ¿ËÊõÞU\u0006þn\u0099Â\u0089J\u0004z\u0094\u0085\u001e\n²É\u007fß§\u000fK5à«\u0010°PµáshÞ\u0007ÑÝì¯\u001fßÂY\u0006?À{Æ6\u001f+.«±ðè\u0091¬\u009a½´\u0010cÐü8¥y)7óP\u008f\u0089=]0ÿ£¦\u009dÁÔ\u0014íÞ\u0099¿\u008a\u0081:1äï\u000bõ\u0094ì;±(%8(\u0080î\u0006Ðt6\u0002\u0013´\u000b\"NÝ\u000f34|R\u0019[\u0098\u0005\u0003\u0000Ð\u0001\u009e\t÷4\u00971Ü«§µ\u008f\u000e&óm\u0006E\u0014Ñe¶ìd\u0002¨Þ\u00076Çç\u0088z\u0093É\u0004\u0081h\u0002\u0086\u0006É\u0000¥\u000eãá\nMrÐü8¼âa²a\u0003A\u001bà\u0004\u0018l³\u009d#<©UA\u0010\b\u0013\u0089ë\u0090=[J½Ø4ýã@\b¥\u0002\u001beÍ´;[_\u0085\u009e;\u0086\u007f\u0096\u00053uZ\u0088Ú\foFð\u008fs\u0082sæ]èq0\u0007¥t\u009doêõ\u0092\u0003\u0014¶Ò\b\u008b\u008cÌW\u0011?5q\u0006M\u009d£oãw\u000bËÞû\u0004#U\u0001\u001f\rlß\bøö\ty\u001d\u0095\u0082a?Éu5\u001dK´µ\u008d=Ù·÷ Hõ\u008ai+Âèí¡FTµ\u0011Á1oªj¾\u0088\u0099§/ .Û\u008dì\\_Q2PaÃnSjn¬\u0088\u0086\u0002\u0003Ê\u0096-l\u0081\u0013\u001e¤ÁË«\u0089[e1éuA%b\u008eËs[|ÍL\u0002\u009fo2\u008c/oUbªn\u0083¾\u009f1»ÒÈ\u009a\u0089ÞI3ý\u001fPo\u0007\u0019²\u008dþ)\u009aÙ \u009d¼\u0002Ú(ÉüzËÕX\u008d_é£ÉËíð°\u0005d\r m\u009c\u008fø\u001f´\\ê\u0007\u0096\u0006\u009a4ìF\rEÙ@ï}[¡H,\u008eoaç=Ù\tzðú\u0014¿Ê\u008a\u00ad3nÉ»\u001beÅz\nòF\u000e¯gÎ]9\u0084ìÒÍ\f_\"ýã\u009dÑR\u001e,}\u0085Z&ºä$æûA\u000fÛoöJxÚ£\u0017ûgñkÉÛÈøÕc1&_\u0001l\u000e\u001bæ\u008bÞNn\u001c\u0005GpÔ(\u000b\u0004\u000fûÞ\\\f3è\u009c\u0013È>³Ähî¾ñ\n\u0004\u0090;*\u0084ïÏÞ°\u0093\u0005§æå\u0011\u0001\u000e«P÷Õ¢o)G\u0004\u0091'æPB\t\u008ddk0=´YÀº\f+\u001d7\n\u008fS\u000f¾bµC\f\u000e-\u0089\fIiýTX\u0006Kröj@\b\u0088a=ër\u0083äï\u0006[¸\u001c¦g\u0081\u0007\u009a\u0099zÂ\u0007]\u000b\u0007\u001cU\u001alËXc\t\b\u001fî\u0002\u009eDC¿\t\u000b\u009a\t\u008d/ê¹\u0088+\u009dâX\n\u0015¡\u008bÒ9®\u0098\u0001\u009a-J¦Z;\u00ad/AZèÛ\u0090\u0003ú´&\u007f@$çÌ\b&ËG¹úWúQ\u009fP\u001e\u0093$s5ë\u008eL-E\u0006\u0018\u0087F\u0013¸;ÜäÔ\u0092w.`\u008f6$n·Å\u007fZöWHi§>vláåé]\tt\u001bìÆÚH\u00001ÿ\u0006\u0081\bî\u000f\u0086½1y4n\u0014\u009cç\n·dòìV]`Þ\u0007[\u00179+\u0095GëÄæ×Ôí`\u008b\u009e\u0013\u0095«\u0096W\u008bÆè\u0094Yü\u0006¢\n.<I·\u0006¶¯\u0097g£\u0089\u0004!â©û\u0006Ý5Ù©\u0081'\u0005cé\u008a-\u0085\f7EÏN±=\u0089w¼lHÑ\u000e¥¬âîøaÔ³§v\u0093QFö\bÀ=7vKå²\u0015\t\"³Ý°3Ã|ª\u001d\u0004sö\u0018w\u0005\u009e\u001e/Úi\fÔ£³\u0092>¦x\u001e\u0088\u0004\u009cT\u0005ÂÂ:ý\u0000\u001fÔ\u0013ÅñI\u0010@F\u0097\n~\t;\u009e·^t\u001cÅ ><)òª\fÎ3\u0087?\r\u0004\u0092:\u001eW\u0006Úú\u0081C\u009a \u00058Ó¶\\~\u0005Í\u0016-Ã!\u0005Íý\u0085\u0099!\b\u009f4ûAªÖÿE\n:«åuÄrF»/Y\u0006W¢«Æ$½\u0007wê<MÖF\u0016\n\u009b\nõAÆô\u0006k'C\nâ@ç0\u001f¬¼¶Þ\u009e!é\u009a¨ÀY?NÌ°»ó\u0084\u0099Ô½þ\u009f\u0091M//Á\nÒë\u0019y¹\u0011\u001fÃ]_\u000bC\u0086ÙêÖåeÙTìÂ\u000eâ\u0000Þß\u0087.\u0086v\u008d\u0097übÚp\u0005¿\u0085á\u00adÇD-KJ\u0082\u0006\u0018Ê\u0096ÐüDñºcÜ)4B p¯\u0096È(beð\u001aïÀ*bªÉ÷\u008cðêeû\u0010Éóº¹0×$ìUØD|.¹xf©êõd¼:fÄ\u001fæ\u0083\u0007³ÝVä\u009f\u0084µ\tçPáMQÞ9øÇ\b\u007f\u0098RÕÂoOx\n(\u008c\u0093\u001d!F\u0088=\u0088è\nò\u0083w\u0096¦&k\u0010ä\u000f\b`ýÚ¾#(°\u00ad%¨¯*Îª.\u0092-â\n;çGJv\u0089\u008bjf\u008aüÖ\u0004ç\u008c¦ôfï\u0092ª\u0015!\u0098mÏ\u0015\"£ÝÅ\u009d\u0010ÄEºñ{ª6\u00ad\u0003\u0084\u0091Ö\u007f\u0094\u00adëG÷\u001e\u008a~r*¸«Z\u00ad\u0014\u0095\u0006\u0000KÞg\u0080°\b\u0001\u0083\u009d¶;\u0003p¿\u000b5\fô(²JEt$\to$'³<w\u0015\u001a\u0099\u0086°å\u0019¤!\"Ñ\u0093>Ô\u0088G\f\u001eùçãÔÍq\u009bw_{¾·\u009fæ\u0006aü-^\u0019ù\ró\u008fhV)z\u000bÖ+\rË\u0019Ö\u0003\u0090ÔÚ\u0004¸Ò=J\r4tiheù\u0013ÿòr&¦\u0010\u0005\u001eÉ\u008e\u008eÿ)K*üÖÆµ\u001c\u00936þt'©èM<ý\u0013æ\u009a\u0019bÒ\n\u0004\u0014¹\u0083\u009fó!negoÔ\u0089£Eåë\bç$ÓU×\u0081!\u0099\u0007\u001c«\u00ad©%®ö&v¥\u009c\u001dúíî£ü©\u000f¢\u0081\u008dÝ\u009a\u009fºÀtßnv~\u000e\u008aÃB\u0098Âå,\u0007¥Î-\u0093rkíÐ\\á?K<Lª\u0006xM0ns\u0014¼\u008d\u008f¦\\×9ÃrïrcNûÓòý\u0096\u000eÿ¥AÉ³\u0017\"Úf{\u0011ÔÊç}ÝE/í\túÉC\u0096\u00131\u008agrq\u000bà â¼\u0090\u00820BòØï0Û\u000b0I«\u0085¹>\u0012i\u0003øÖ\u0087\u0015~Rnl¸ÂR\u0099+Z\u009bûü\u007f\n\u0002SÖæ\u00899\u009dÒ*\u0015\u0005²\u00054¯<\rýIPÏB\r÷an¡µÜb\u000e\u007fuFÖ \u000e}&#\u0084Ö\u000fþ\u007f\rÁ1×À²ìé]\u00ad&Í,m/6¾¨\u0016êøöÂªO\u0000\u008d!é\u009a¼UÌ÷UáG$ÌX±ºÅdíÚÓh>\u009eâÏÄ\u0085ïø\u0084\u009b\u001e8}æ\u0004'^\u0090N\b8P\u0011\u00ad\u0000\u0006å6\n¿&Q\u00132\u0092ïDÇX\bPÜ·]~~ØZ\u001a\u001b7±\u0092\u0099h\u0093Ì!dä\u000b\u0088Ú=;Xôâ¹9\u001c[¡)Õ"
         .length();
      char var1 = '\r';
      int var12 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var12, var12 + var1);
         int var10001 = -1;

         while (true) {
            char[] var46;
            label47: {
               char[] var26 = var10000.toCharArray();
               int var10003 = var26.length;
               int var6 = 0;
               var46 = var26;
               int _vf_len_1 = var10003;
               char[] var65;
               int var10004;
               if (var10003 <= 1) {
                  var65 = var26;
                  var10004 = var6;
               } else {
                  var46 = var26;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var65 = var26;
                  var10004 = var6;
               }

               while (true) {
                  var65[var10004] = (char)(var65[var10004] ^ switch (var6 % 7) {
                     case 0 -> 67;
                     case 1 -> 9;
                     case 2 -> 1;
                     case 3 -> 16;
                     case 4 -> 36;
                     case 5 -> 105;
                     default -> 126;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var65 = var46;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var65 = var46;
                     var10004 = var6;
                  }
               }
            }

            String var72 = new String(var46).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var72;
                  if ((var12 += var1) >= var4) {
                     a = var5;
                     f = new String[153];
                     int var14 = 1964260423;
                     var10001 = 1964260065;
                     int var52 = (int)var7;
                     R = "In the world";
                     int var15 = 1964260401;
                     var10001 = -1964267640;
                     int var53 = (int)var7;
                     N = "Player only";
                     int var16 = 1964260373;
                     var10001 = -1964249869;
                     int var54 = (int)var7;
                     k = "On screen";
                     int var17 = 1964260466;
                     var10001 = -1964265122;
                     int var55 = (int)var7;
                     b = "Split";
                     int var18 = 1964260378;
                     var10001 = 1964270968;
                     int var56 = (int)var7;
                     D = "Combined";
                     int var19 = 1964260501;
                     var10001 = -1964264506;
                     int var57 = (int)var7;
                     C = "On the ground";
                     int var20 = 1964260362;
                     var10001 = 1964275282;
                     int var58 = (int)var7;
                     l = "As sung";
                     int var21 = 1964260444;
                     var10001 = -1964270971;
                     int var59 = (int)var7;
                     s = "Whole line";
                     int var22 = 1964260450;
                     var10001 = 1964259099;
                     int var60 = (int)var7;
                     B = "In the sky";
                     int var23 = 1964260439;
                     var10001 = -1964255266;
                     int var61 = (int)var7;
                     A = "Ground and sky";
                     int var24 = 1964260425;
                     var10001 = 1964255219;
                     int var62 = (int)var7;
                     h = "Lyrics only";
                     v = var2x -> {
                        Object var6x = null;
                        long var4x = (long)var9 << 32 | (long)var10 << 32 >>> 32;
                        String var10000x;
                        if (Math.abs(var2x) < 0.001) {
                           var10000x = a(-720229650 - -31683, -720229650 - -27162, (int)var4x);
                        } else {
                           String var7x;
                           String var10001x;
                           Object[] var10002;
                           label17: {
                              var6x = Locale.ROOT;
                              var10001x = a(-720229650 - -31700, -720229650 - -((char)-15069), (int)var4x);
                              var10002 = new Object[]{Math.abs(var2x), null};
                              double var8;
                              int var10005 = (var8 = var2x - 0.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
                              if (var10 < 0) {
                                 if (var10005 < 0) {
                                    var7x = a(-720229650 - -31735, -720229650 - -((char)-25535), (int)var4x);
                                    break label17;
                                 }

                                 var10005 = -720229650 - -31739;
                              }

                              var7x = a(var10005, 720229650 - (char)-17384, (int)var4x);
                           }

                           var10002[1] = var7x;
                           var10000x = String.format((Locale)var6x, var10001x, var10002);
                        }

                        return var10000x;
                     };
                     break label52;
                  }

                  var1 = var2.charAt(var12);
                  break;
               default:
                  var5[var3++] = var72;
                  if ((var12 += var1) < var4) {
                     var1 = var2.charAt(var12);
                     continue label52;
                  }

                  var2 = "âB\u0086Ëª\u00064©\rê+ ";
                  var4 = "âB\u0086Ëª\u00064©\rê+ ".length();
                  var1 = 5;
                  var12 = -1;
            }

            var10000 = var2.substring(++var12, var12 + var1);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 28281) & 65535;
      if (f[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 55;
            case 1 -> 60;
            case 2 -> 79;
            case 3 -> 235;
            case 4 -> 127;
            case 5 -> 190;
            case 6 -> 236;
            case 7 -> 106;
            case 8 -> 32;
            case 9 -> 33;
            case 10 -> 214;
            case 11 -> 69;
            case 12 -> 139;
            case 13 -> 201;
            case 14 -> 83;
            case 15 -> 45;
            case 16 -> 36;
            case 17 -> 169;
            case 18 -> 204;
            case 19 -> 107;
            case 20 -> 13;
            case 21 -> 186;
            case 22 -> 37;
            case 23 -> 15;
            case 24 -> 99;
            case 25 -> 211;
            case 26 -> 97;
            case 27 -> 131;
            case 28 -> 109;
            case 29 -> 153;
            case 30 -> 154;
            case 31 -> 118;
            case 32 -> 53;
            case 33 -> 229;
            case 34 -> 59;
            case 35 -> 62;
            case 36 -> 182;
            case 37 -> 11;
            case 38 -> 173;
            case 39 -> 192;
            case 40 -> 91;
            case 41 -> 220;
            case 42 -> 71;
            case 43 -> 144;
            case 44 -> 110;
            case 45 -> 136;
            case 46 -> 132;
            case 47 -> 96;
            case 48 -> 138;
            case 49 -> 140;
            case 50 -> 176;
            case 51 -> 116;
            case 52 -> 141;
            case 53 -> 2;
            case 54 -> 46;
            case 55 -> 133;
            case 56 -> 9;
            case 57 -> 85;
            case 58 -> 137;
            case 59 -> 120;
            case 60 -> 1;
            case 61 -> 43;
            case 62 -> 122;
            case 63 -> 103;
            case 64 -> 238;
            case 65 -> 244;
            case 66 -> 209;
            case 67 -> 196;
            case 68 -> 112;
            case 69 -> 143;
            case 70 -> 17;
            case 71 -> 215;
            case 72 -> 38;
            case 73 -> 0;
            case 74 -> 191;
            case 75 -> 248;
            case 76 -> 195;
            case 77 -> 158;
            case 78 -> 221;
            case 79 -> 84;
            case 80 -> 88;
            case 81 -> 30;
            case 82 -> 3;
            case 83 -> 234;
            case 84 -> 163;
            case 85 -> 149;
            case 86 -> 114;
            case 87 -> 76;
            case 88 -> 52;
            case 89 -> 63;
            case 90 -> 180;
            case 91 -> 172;
            case 92 -> 223;
            case 93 -> 174;
            case 94 -> 92;
            case 95 -> 206;
            case 96 -> 56;
            case 97 -> 78;
            case 98 -> 130;
            case 99 -> 224;
            case 100 -> 181;
            case 101 -> 12;
            case 102 -> 161;
            case 103 -> 199;
            case 104 -> 89;
            case 105 -> 151;
            case 106 -> 170;
            case 107 -> 75;
            case 108 -> 162;
            case 109 -> 233;
            case 110 -> 147;
            case 111 -> 5;
            case 112 -> 213;
            case 113 -> 241;
            case 114 -> 243;
            case 115 -> 146;
            case 116 -> 70;
            case 117 -> 16;
            case 118 -> 115;
            case 119 -> 188;
            case 120 -> 123;
            case 121 -> 168;
            case 122 -> 200;
            case 123 -> 102;
            case 124 -> 64;
            case 125 -> 175;
            case 126 -> 35;
            case 127 -> 210;
            case 128 -> 108;
            case 129 -> 205;
            case 130 -> 185;
            case 131 -> 121;
            case 132 -> 51;
            case 133 -> 189;
            case 134 -> 227;
            case 135 -> 253;
            case 136 -> 202;
            case 137 -> 125;
            case 138 -> 155;
            case 139 -> 7;
            case 140 -> 177;
            case 141 -> 113;
            case 142 -> 95;
            case 143 -> 247;
            case 144 -> 105;
            case 145 -> 208;
            case 146 -> 10;
            case 147 -> 81;
            case 148 -> 93;
            case 149 -> 178;
            case 150 -> 150;
            case 151 -> 77;
            case 152 -> 240;
            case 153 -> 216;
            case 154 -> 203;
            case 155 -> 100;
            case 156 -> 250;
            case 157 -> 226;
            case 158 -> 87;
            case 159 -> 8;
            case 160 -> 24;
            case 161 -> 212;
            case 162 -> 134;
            case 163 -> 128;
            case 164 -> 58;
            case 165 -> 124;
            case 166 -> 165;
            case 167 -> 47;
            case 168 -> 27;
            case 169 -> 254;
            case 170 -> 49;
            case 171 -> 72;
            case 172 -> 246;
            case 173 -> 167;
            case 174 -> 65;
            case 175 -> 25;
            case 176 -> 23;
            case 177 -> 129;
            case 178 -> 18;
            case 179 -> 39;
            case 180 -> 207;
            case 181 -> 41;
            case 182 -> 4;
            case 183 -> 152;
            case 184 -> 34;
            case 185 -> 231;
            case 186 -> 222;
            case 187 -> 26;
            case 188 -> 73;
            case 189 -> 57;
            case 190 -> 179;
            case 191 -> 66;
            case 192 -> 135;
            case 193 -> 225;
            case 194 -> 54;
            case 195 -> 187;
            case 196 -> 80;
            case 197 -> 218;
            case 198 -> 232;
            case 199 -> 183;
            case 200 -> 119;
            case 201 -> 126;
            case 202 -> 68;
            case 203 -> 104;
            case 204 -> 193;
            case 205 -> 157;
            case 206 -> 245;
            case 207 -> 171;
            case 208 -> 255;
            case 209 -> 160;
            case 210 -> 31;
            case 211 -> 67;
            case 212 -> 164;
            case 213 -> 156;
            case 214 -> 198;
            case 215 -> 111;
            case 216 -> 22;
            case 217 -> 252;
            case 218 -> 219;
            case 219 -> 48;
            case 220 -> 242;
            case 221 -> 90;
            case 222 -> 20;
            case 223 -> 117;
            case 224 -> 86;
            case 225 -> 6;
            case 226 -> 251;
            case 227 -> 29;
            case 228 -> 42;
            case 229 -> 19;
            case 230 -> 74;
            case 231 -> 159;
            case 232 -> 166;
            case 233 -> 145;
            case 234 -> 44;
            case 235 -> 61;
            case 236 -> 98;
            case 237 -> 101;
            case 238 -> 50;
            case 239 -> 228;
            case 240 -> 194;
            case 241 -> 148;
            case 242 -> 14;
            case 243 -> 237;
            case 244 -> 40;
            case 245 -> 21;
            case 246 -> 28;
            case 247 -> 249;
            case 248 -> 230;
            case 249 -> 94;
            case 250 -> 217;
            case 251 -> 184;
            case 252 -> 142;
            case 253 -> 82;
            case 254 -> 239;
            default -> 197;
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

         f[var3] = new String(var4).intern();
      }

      return f[var3];
   }
}
