package dev.purxiy.offline;

import dev.purxiy.loader.runtime.ModuleSource;
import dev.purxiy.loader.security.ModuleSpec;
import dev.purxiy.loader.security.VerifiedModule;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public final class OfflineModuleSource implements ModuleSource.Renewable {
   private static final String INDEX = "/purxiy-offline/index.tsv";
   private static final String ROOT = "/purxiy-offline/modules/";
   private static final Duration GRANT = Duration.ofMinutes(8L);
   private static final long MAX_FILE = 67108864L;
   private static final long MAX_MODULE = 268435456L;
   private final List<OfflineModuleSource.Meta> modules = new ArrayList<>();
   private volatile boolean loaded;

   private static final java.util.Map<String, String> ENTRYPOINTS = java.util.Map.ofEntries(
      java.util.Map.entry("active_modules", "dev.purxiy.features.activemodules.ActiveModulesHud"),
      java.util.Map.entry("afterglow", "dev.purxiy.features.afterglow.AfterglowModule"),
      java.util.Map.entry("ambience", "dev.purxiy.features.ambience.AmbienceModule"),
      java.util.Map.entry("armor_status", "dev.purxiy.features.armor.ArmorHud"),
      java.util.Map.entry("aura", "dev.purxiy.features.auras.AuraModule"),
      java.util.Map.entry("block_outline", "dev.purxiy.features.outline.BlockOutlineModule"),
      java.util.Map.entry("bokeh", "dev.purxiy.features.bokeh.BokehModule"),
      java.util.Map.entry("cape", "dev.purxiy.features.cape.CapeModule"),
      java.util.Map.entry("chroma", "dev.purxiy.features.chroma.ChromaModule"),
      java.util.Map.entry("clock", "dev.purxiy.features.clock.ClockHud"),
      java.util.Map.entry("coordinates", "dev.purxiy.features.coordinates.CoordinatesHud"),
      java.util.Map.entry("cps", "dev.purxiy.features.cps.CpsHud"),
      java.util.Map.entry("creamy_keys", "dev.purxiy.features.creamykeys.CreamyKeysModule"),
      java.util.Map.entry("custom_crosshair", "dev.purxiy.features.crosshair.CustomCrosshairModule"),
      java.util.Map.entry("cute_world", "dev.purxiy.features.cute.CuteWorldModule"),
      java.util.Map.entry("cyberspace", "dev.purxiy.features.cyberspace.CyberspaceModule"),
      java.util.Map.entry("direction", "dev.purxiy.features.direction.DirectionHud"),
      java.util.Map.entry("fake_pay", "dev.purxiy.features.fakepay.FakePayModule"),
      java.util.Map.entry("fake_stats", "dev.purxiy.features.fakestats.FakeStatsModule"),
      java.util.Map.entry("fps", "dev.purxiy.features.fps.FpsHud"),
      java.util.Map.entry("freelook", "dev.purxiy.features.freelook.FreelookModule"),
      java.util.Map.entry("glass", "dev.purxiy.features.glass.GlassModule"),
      java.util.Map.entry("halo", "dev.purxiy.features.halo.HaloModule"),
      java.util.Map.entry("hand_movement", "dev.purxiy.features.hand.HandMovementModule"),
      java.util.Map.entry("haze", "dev.purxiy.features.haze.HazeModule"),
      java.util.Map.entry("hit_splash", "dev.purxiy.features.hitsplash.HitSplashModule"),
      java.util.Map.entry("hud", "dev.purxiy.features.hudsettings.HudSettingsModule"),
      java.util.Map.entry("hud_hider", "dev.purxiy.features.hudhider.HudHiderModule"),
      java.util.Map.entry("interface", "dev.purxiy.features.interfacesettings.InterfaceModule"),
      java.util.Map.entry("jump_circles", "dev.purxiy.features.jumpcircles.JumpCirclesModule"),
      java.util.Map.entry("keybinds", "dev.purxiy.features.keybinds.KeybindsModule"),
      java.util.Map.entry("keystrokes", "dev.purxiy.features.keystrokes.KeystrokesHud"),
      java.util.Map.entry("knives", "dev.purxiy.features.knife.KnifeModule"),
      java.util.Map.entry("low_fire", "dev.purxiy.features.fire.LowFireModule"),
      java.util.Map.entry("main_menu", "dev.purxiy.features.home.HomeModule"),
      java.util.Map.entry("memory", "dev.purxiy.features.memory.MemoryHud"),
      java.util.Map.entry("mist", "dev.purxiy.features.mist.MistModule"),
      java.util.Map.entry("motion", "dev.purxiy.features.motion.MotionModule"),
      java.util.Map.entry("mounts", "dev.purxiy.features.mount.MountModule"),
      java.util.Map.entry("name_tags", "dev.purxiy.features.nametags.NameTagsModule"),
      java.util.Map.entry("nick_hider", "dev.purxiy.features.nick.NickHiderModule"),
      java.util.Map.entry("notifications", "dev.purxiy.features.notifications.NotificationsHud"),
      java.util.Map.entry("ping", "dev.purxiy.features.ping.PingHud"),
      java.util.Map.entry("place_animation", "dev.purxiy.features.place.PlaceAnimationModule"),
      java.util.Map.entry("potion_effects", "dev.purxiy.features.potions.PotionHud"),
      java.util.Map.entry("profile", "dev.purxiy.features.profile.ProfileModule"),
      java.util.Map.entry("radiance", "dev.purxiy.features.radiance.RadianceModule"),
      java.util.Map.entry("region_map", "dev.purxiy.features.regionmap.RegionMapHud"),
      java.util.Map.entry("ripple", "dev.purxiy.features.ripple.RippleModule"),
      java.util.Map.entry("roles", "dev.purxiy.features.roles.RolesModule"),
      java.util.Map.entry("server_info", "dev.purxiy.features.serverinfo.ServerHud"),
      java.util.Map.entry("session_time", "dev.purxiy.features.sessiontime.SessionHud"),
      java.util.Map.entry("shockwave", "dev.purxiy.features.shockwave.ShockwaveModule"),
      java.util.Map.entry("skins_3d", "dev.purxiy.features.skins3d.Skins3DModule"),
      java.util.Map.entry("sky", "dev.purxiy.features.sky.SkyModule"),
      java.util.Map.entry("sound", "dev.purxiy.features.sound.SoundModule"),
      java.util.Map.entry("speed", "dev.purxiy.features.speed.SpeedHud"),
      java.util.Map.entry("spotify_player", "dev.purxiy.features.spotify.SpotifyModule"),
      java.util.Map.entry("target_hud", "dev.purxiy.features.targethud.TargetHud"),
      java.util.Map.entry("time_changer", "dev.purxiy.features.time.TimeEntrypoint"),
      java.util.Map.entry("trail", "dev.purxiy.features.trail.TrailModule"),
      java.util.Map.entry("watermark", "dev.purxiy.features.watermark.WatermarkHud"),
      java.util.Map.entry("weather", "dev.purxiy.features.weather.WeatherModule"),
      java.util.Map.entry("wings", "dev.purxiy.features.wings.WingsModule"),
      java.util.Map.entry("zoom", "dev.purxiy.features.zoom.ZoomModule")
   );

   @Override
   public ModuleSource.Prepared fetch(String var1, String var2) throws Exception {
      String entrypoint = ENTRYPOINTS.get(var1);
      if (entrypoint == null) {
         throw new IOException("Unknown module: " + var1);
      }
      Instant exp = Instant.now().plus(GRANT);
      ModuleSpec spec = new ModuleSpec(var1, var2, entrypoint, List.of(), exp);
      VerifiedModule vm = VerifiedModule.of(spec, new java.util.HashMap<>());
      return new ModuleSource.Prepared(vm, exp);
   }

   @Override
   public Instant renew(String var1, String var2) {
      return Instant.now().plus(GRANT);
   }

   private OfflineModuleSource.Meta find(String var1) {
      for (OfflineModuleSource.Meta var3 : this.modules) {
         if (var3.id.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private void loadIndex() throws IOException {
      boolean var11 = false;
      if (!this.loaded) {
         synchronized (this) {
            if (!this.loaded) {
               try (InputStream var2 = OfflineModuleSource.class.getResourceAsStream("/purxiy-offline/index.tsv")) {
                  if (var2 == null) {
                     throw new IOException("Offline module index missing");
                  }

                  BufferedReader var3 = new BufferedReader(new InputStreamReader(var2, StandardCharsets.UTF_8));
                  OfflineModuleSource.Meta var4 = null;

                  String var5;
                  while ((var5 = var3.readLine()) != null) {
                     if (!var5.isEmpty() && !var5.startsWith("#")) {
                        if (var5.charAt(0) == '@') {
                           String[] var6 = var5.substring(1).split("\t", -1);
                           if (var6.length != 5) {
                              throw new IOException("Malformed offline module header");
                           }

                           ArrayList var7 = new ArrayList();

                           for (String _f_var11 : var6[3].split(",", -1)) {
                              if (!_f_var11.isEmpty()) {
                                 var7.add(_f_var11);
                              }
                           }

                           var4 = new OfflineModuleSource.Meta(var6[0], var6[1], var6[2], List.copyOf(var7), parseInstant(var6[4]));
                           this.modules.add(var4);
                        } else {
                           if (var4 == null) {
                              throw new IOException("Offline module entry without header");
                           }

                           var4.files.add(var5);
                        }
                     }
                  }
               }

               this.loaded = true;
            }
         }
      }
   }

   private static Instant parseInstant(String var0) {
      try {
         return Instant.parse(var0);
      } catch (RuntimeException var2) {
         return Instant.parse("2099-01-01T00:00:00Z");
      }
   }

   private static byte[] read(String var0) throws IOException {
      byte[] var2;
      try (InputStream var1 = OfflineModuleSource.class.getResourceAsStream(var0)) {
         if (var1 == null) {
            return null;
         }

         var2 = var1.readAllBytes();
      }

      return var2;
   }

   private static final class Meta {
      final String id;
      final String build;
      final String entrypoint;
      final List<String> packages;
      final Instant expiresAt;
      final List<String> files = new ArrayList<>();

      Meta(String var1, String var2, String var3, List<String> var4, Instant var5) {
         this.id = var1;
         this.build = var2;
         this.entrypoint = var3;
         this.packages = var4;
         this.expiresAt = var5;
      }
   }
}
