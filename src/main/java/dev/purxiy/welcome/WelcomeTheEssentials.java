package dev.purxiy.welcome;

final class WelcomeTheEssentials extends WelcomeHelper_R {
   WelcomeTheEssentials(dev.purxiy.welcome.WelcomeScreen screen) {
      super(screen, "The essentials", "A few last things", "Settle these once and you are good to go.");
      this.rows.add(new WelcomeHelper_R.c("keyboard", "Menu key", "Opens Purxiy anywhere, even on the title screen", dev.purxiy.ui.screen.ScreenHelper_E::key, dev.purxiy.ui.screen.ScreenHelper_E::setKey));
      this.rows
         .add(
            new WelcomeHelper_R.o(
               "chart-line",
               "Profile statistics",
               "Play time, distance and records. They never leave your computer.",
               dev.purxiy.core.module.ModuleRegistry.PROFILE.track::enabled,
               dev.purxiy.core.module.ModuleRegistry.PROFILE.track::set
            )
         );
      this.rows
         .add(
            new WelcomeHelper_R.o(
               "venetian-mask",
               "Streamer mode",
               "Hides your Minecraft name on screen, for streams and videos",
               dev.purxiy.core.module.ModuleRegistry.NICK_HIDER::switchedOn,
               dev.purxiy.core.module.ModuleRegistry.NICK_HIDER::setEnabled
            )
         );
   }

   static int menuKey() {
      return dev.purxiy.ui.screen.ScreenHelper_E.key();
   }
}
