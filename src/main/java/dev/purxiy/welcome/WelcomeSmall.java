package dev.purxiy.welcome;

import dev.purxiy.core.setting.ModeSetting;
import java.util.List;

final class WelcomeSmall extends WelcomeHelper_R {
   private static final List<String> SIZES = List.of("Small", "Default", "Large");
   private static final double[] SCALES = new double[]{0.9, 1.0, 1.15};
   private final ModeSetting size = new ModeSetting("size", "Interface size", null, "Default", SIZES);
   private int applied;

   WelcomeSmall(dev.purxiy.welcome.WelcomeScreen screen) {
      super(screen, "Comfort", "How should Purxiy feel?", "Pick what suits you. Everything here lives in Client later on, too.");
      double scale = dev.purxiy.core.module.ModuleRegistry.INTERFACE.scale.get();
      int closest = 1;

      for (int i = 0; i < SCALES.length; i++) {
         if (Math.abs(SCALES[i] - scale) < Math.abs(SCALES[closest] - scale)) {
            closest = i;
         }
      }

      this.size.select(closest);
      this.applied = closest;
      this.rows.add(new WelcomeHelper_R.b("scaling", "Interface size", "How big the menu and its panels are", this.size));
      this.rows
         .add(
            new WelcomeHelper_R.o(
               "volume-2",
               "Interface sounds",
               "Soft sounds when you click, type and switch",
               dev.purxiy.core.module.ModuleRegistry.SOUND.enabled::enabled,
               dev.purxiy.core.module.ModuleRegistry.SOUND.enabled::set
            )
         );
      this.rows
         .add(
            new WelcomeHelper_R.o(
               "waves", "Reduce motion", "Calmer: no parallax, floating or cascades", dev.purxiy.core.module.ModuleRegistry.MOTION.reduce::enabled, dev.purxiy.core.module.ModuleRegistry.MOTION.reduce::set
            )
         );
      this.rows
         .add(
            new WelcomeHelper_R.o(
               "blend",
               "Background blur",
               "Frosted glass behind the menu; off is lighter on slow computers",
               dev.purxiy.core.module.ModuleRegistry.INTERFACE.blur::enabled,
               dev.purxiy.core.module.ModuleRegistry.INTERFACE.blur::set
            )
         );
   }

   @Override
   void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, boolean interactive) {
      if (this.size.index() != this.applied) {
         this.applied = this.size.index();
         dev.purxiy.core.module.ModuleRegistry.INTERFACE.scale.set(Double.valueOf(SCALES[this.applied]));
      }

      super.render(f, x, y, w, interactive);
   }
}
