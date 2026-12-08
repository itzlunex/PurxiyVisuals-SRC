package dev.purxiy.core.sound;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import net.minecraft.class_3414;

public enum SoundMode {
   HOVER("hover", SoundMode.s.HOVER, 0.55F, 0.05F, 70),
   TYPE("type", SoundMode.s.TICKS, 0.55F, 0.07F, 24),
   SLIDER_TICK("slider_tick", SoundMode.s.TICKS, 0.5F, 0.0F, 34),
   ORBIT_TICK("orbit_tick", SoundMode.s.FEEDBACK, 0.6F, 0.025F, 45),
   TAB("tab", SoundMode.s.FEEDBACK, 0.6F, 0.02F, 60),
   CLICK("click", SoundMode.s.FEEDBACK, 0.6F, 0.03F, 50),
   TOGGLE_ON("toggle_on", SoundMode.s.FEEDBACK, 0.6F, 0.0F, 70),
   TOGGLE_OFF("toggle_off", SoundMode.s.FEEDBACK, 0.6F, 0.0F, 70),
   SELECT("select", SoundMode.s.TRANSITIONS, 0.55F, 0.0F, 150),
   OPEN("open", SoundMode.s.TRANSITIONS, 0.55F, 0.0F, 300),
   CLOSE("close", SoundMode.s.TRANSITIONS, 0.55F, 0.0F, 250),
   EXPAND("expand", SoundMode.s.TRANSITIONS, 0.6F, 0.0F, 110),
   COLLAPSE("collapse", SoundMode.s.TRANSITIONS, 0.6F, 0.0F, 110),
   KEY_SET("key_set", SoundMode.s.FEEDBACK, 0.6F, 0.0F, 110),
   DENY("deny", SoundMode.s.FEEDBACK, 0.55F, 0.0F, 200),
   TARGET_LOCK("target_lock", SoundMode.s.TRANSITIONS, 0.5F, 0.02F, 350),
   TARGET_RELEASE("target_release", SoundMode.s.TRANSITIONS, 0.45F, 0.02F, 350),
   TARGET_POP("target_pop", SoundMode.s.FEEDBACK, 0.6F, 0.0F, 90),
   TARGET_KILL("target_kill", SoundMode.s.FEEDBACK, 0.6F, 0.0F, 600),
   STAFF_ALERT("staff_alert", SoundMode.s.TRANSITIONS, 0.55F, 0.0F, 900);

   public final class_3414 event;
   public final SoundMode.s group;
   final float volume;
   final float pitchJitter;
   final long minIntervalNanos;
   long lastPlayed;

   private SoundMode(String name, SoundMode.s group, float volume, float pitchJitter, int minIntervalMillis) {
      this.event = class_3414.method_47908(RenderBridge.id("ui." + name));
      this.group = group;
      this.volume = volume;
      this.pitchJitter = pitchJitter;
      this.minIntervalNanos = (long)minIntervalMillis * 1000000L;
   }

   public static enum s {
      HOVER,
      TICKS,
      FEEDBACK,
      TRANSITIONS;
   }
}
