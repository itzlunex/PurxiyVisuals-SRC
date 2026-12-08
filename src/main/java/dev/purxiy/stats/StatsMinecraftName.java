package dev.purxiy.stats;

import com.mojang.authlib.GameProfile;
import dev.purxiy.core.asset.AssetHelper_O;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class StatsMinecraftName {
   static final float ADD_H = 132.0F;
   private static final float TILE_MIN = 232.0F;
   private static final float TILE_H = 64.0F;
   private static final float TILE_GAP = 10.0F;
   private static final float FACE = 40.0F;
   private static final int IGN = 0;
   private static final int USERNAME = 1;
   private static int lastMode = 0;
   private final StatsHelper_T.h mode = new StatsHelper_T.h(new String[]{"Minecraft name", "Username"}, new String[]{"gamepad-2", "at-sign"});
   private final dev.purxiy.ui.widget.WidgetListener_T field;
   private final StatsHelper_T.b add = new StatsHelper_T.b();
   private final StatsHelper_T.b act = new StatsHelper_T.b();
   private final StatsHelper_T.b act2 = new StatsHelper_T.b();
   private final Map<String, StatsMinecraftName.k> tiles = new HashMap<>();
   private final List<StatsMinecraftName.k> leaving = new ArrayList<>();
   private final Map<UUID, StatsMinecraftName.w> chips = new HashMap<>();
   private final List<StatsMinecraftName.w> shownChips = new ArrayList<>();
   private final AssetHelper_O scroll = AssetHelper_O.smooth(0.0F);
   private String text = "";
   private boolean claiming;
   @Nullable
   private StatsMinecraftName.q notice;
   @Nullable
   private StatsMinecraftName.q fading;
   private float fadedAt = -100.0F;
   @Nullable
   private String busy;
   @Nullable
   private Runnable actRun;
   @Nullable
   private Runnable act2Run;
   private float scrollTarget;
   private float maxScroll;
   private float time;
   private float gridTop;
   private float gridBottom;
   private boolean entered;

   StatsMinecraftName() {
      this.mode.select(lastMode);
      this.field = new dev.purxiy.ui.widget.WidgetListener_T(new dev.purxiy.ui.widget.WidgetListener_T.z() {
         @Override
         public String get() {
            return StatsMinecraftName.this.text;
         }

         @Override
         public void set(String value) {
            StatsMinecraftName.this.text = value.replace('\n', ' ').replace('\r', ' ');
         }

         @Override
         public int maxLength() {
            return 17;
         }

         @Override
         public String placeholder() {
            return StatsMinecraftName.this.claiming ? "Pick your username" : (StatsMinecraftName.this.mode.selected() == 0 ? "Their Minecraft name" : "Their Purxiy username");
         }
      }).onSubmit(this::submit).suggestions(this::suggestions).icon("user-round-plus");
   }

   private List<String> suggestions() {
      if (!this.claiming && this.mode.selected() == 0 && !dev.purxiy.loader.fabric.LoaderHost.moduleActive("nick_hider")) {
         List<String> names = new ArrayList<>();

         for (String name : dev.purxiy.loader.fabric.FabricHelper_X.knownNames()) {
            if (!dev.purxiy.friends.FriendsFriends2.is(null, name) && !dev.purxiy.friends.FriendsFriends2.self(name)) {
               names.add(name);
            }
         }

         return names;
      } else {
         return List.of();
      }
   }

   void enter(float time) {
      this.entered = false;
      this.time = time;
      dev.purxiy.friends.FriendsUsername.refreshSoon();
   }

   void leave() {
      this.field.blur();
      if (this.claiming && this.busy == null) {
         this.claiming = false;
         this.text = "";
      }
   }

   boolean typing() {
      return this.field.focused();
   }

   void render(dev.purxiy.ui.canvas.UiCanvas f, float x, float y, float w, float h, float age, boolean interactive) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      this.time = f.time;
      float addIn = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - 0.08F) / 0.55F));
      float listIn = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - 0.16F) / 0.55F));
      if (addIn > 0.005F) {
         c.push();
         c.translate(0.0F, (1.0F - addIn) * 18.0F);
         c.pushAlpha(addIn);
         this.addCard(f, c, x, y, w, interactive && addIn > 0.95F);
         c.popAlpha();
         c.pop();
      } else {
         this.add.hide();
         this.act.hide();
         this.act2.hide();
      }

      float ly = y + 132.0F + 16.0F;
      if (listIn > 0.005F) {
         c.push();
         c.translate(0.0F, (1.0F - listIn) * 18.0F);
         c.pushAlpha(listIn);
         this.list(f, c, x, ly, w, y + h - ly, age - 0.16F, interactive && listIn > 0.95F);
         c.popAlpha();
         c.pop();
      }
   }

   private void addCard(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, boolean interactive) {
      StatsHelper_T.card(c, x, y, w, 132.0F, 0.0F);
      boolean ign = this.mode.selected() == 0;
      String title = this.claiming ? "Your username" : "Add a friend";
      String caption = this.claiming
         ? "Purxiy players add you by it, whichever account you play on"
         : (
            ign
               ? "Silent Aura, Aim Assist and the other combat modules leave friends alone"
               : "A Purxiy player, recognised on every Minecraft account they play"
         );
      float pillsW = this.claiming ? 0.0F : this.mode.width();
      StatsHelper_T.title(c, title, caption, x, y, w - 40.0F - pillsW - 24.0F);
      if (!this.claiming) {
         this.mode.render(f, x + w - 20.0F, y + 30.0F, interactive && this.busy == null);
      }

      float cy = y + 82.0F;
      boolean working = this.busy != null;
      String label = this.claiming ? "Save" : "Add";
      String icon = this.claiming ? "check" : "user-plus";
      float bw = Math.max(98.0F, StatsHelper_T.b.width(c, icon, label, 32.0F));
      float bx = x + w - 20.0F - bw;
      float fx = x + 20.0F;
      this.field.icon(ign && !this.claiming ? "user-round-plus" : "at-sign");
      this.field.render(f, fx, cy, bx - 10.0F - fx, interactive && !working);
      this.add.render(f, bx, cy, bw, 32.0F, working ? null : icon, working ? "" : label, StatsHelper_T.i.PRIMARY, interactive && !working);
      if (working) {
         float spin = this.time * 360.0F * 1.1F;
         c.arc(
            bx + bw / 2.0F,
            cy,
            7.0F,
            2.0F,
            spin,
            250.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, 0.95F),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT, 0.1F),
            true
         );
      }

      this.line(f, c, x + 20.0F, y + 132.0F - 17.0F, w - 40.0F, interactive);
   }

   private void line(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float cy, float w, boolean interactive) {
      this.shownChips.clear();
      boolean actions = false;
      if (this.fading != null) {
         float p = (this.time - this.fadedAt) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.16F;
         if (p >= 1.0F) {
            this.fading = null;
         } else {
            c.pushAlpha((1.0F - p) * (1.0F - p));
            this.message(f, c, this.fading, x, cy + p * 6.0F, w, false);
            c.popAlpha();
         }
      }

      StatsMinecraftName.q notice = this.notice;
      if (notice != null && (this.time - notice.born()) * dev.purxiy.core.asset.AssetMode.MENU.speed() > notice.life()) {
         this.dismiss();
         notice = null;
      }

      if (this.busy != null) {
         float spin = this.time * 360.0F * 1.1F;
         c.arc(
            x + 7.0F,
            cy,
            5.5F,
            1.6F,
            spin,
            250.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.95F),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.1F),
            true
         );
         c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, this.busy + "…", x + 20.0F, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      } else if (notice != null) {
         float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(Math.min(1.0F, (this.time - notice.born()) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.35F));
         c.pushAlpha(in);
         actions = this.message(f, c, notice, x, cy + (1.0F - in) * 6.0F, w, interactive);
         c.popAlpha();
      } else if (this.claiming) {
         actions = this.claimLine(f, c, x, cy, w, interactive);
      } else if (this.mode.selected() == 1) {
         actions = this.usernameLine(f, c, x, cy, w, interactive);
      } else {
         this.aroundLine(f, c, x, cy, w, interactive);
      }

      if (!actions) {
         this.act.hide();
         this.act2.hide();
         this.actRun = null;
         this.act2Run = null;
      }
   }

   private boolean message(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, StatsMinecraftName.q n, float x, float cy, float w, boolean interactive) {
      int tint = n.warn() ? -29785 : dev.purxiy.ui.theme.ThemePalette.MAGENTA;
      c.circle(x + 8.0F, cy, 9.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(tint, 0.16F));
      c.icon(n.icon(), x + 8.0F, cy, 10.5F, n.warn() ? -29785 : dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297));
      float aw = n.action() == null ? 0.0F : StatsHelper_T.b.width(c, null, n.action(), 22.0F) + 8.0F;
      String text = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, n.text(), 11.0F, w - 24.0F - aw, 0.0F);
      float tw = c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, text, x + 24.0F, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      if (n.action() != null && n.run() != null) {
         this.act.render(f, x + 24.0F + tw + 8.0F, cy, 22.0F, null, n.action(), StatsHelper_T.i.TEXT, interactive);
         this.act2.hide();
         Runnable run = n.run();
         this.actRun = () -> {
            run.run();
            this.dismiss();
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
         };
         this.act2Run = null;
         return true;
      } else {
         return false;
      }
   }

   private void aroundLine(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float cy, float w, boolean interactive) {
      List<GameProfile> around = dev.purxiy.friends.FriendsFriends2.strangers(8);
      if (around.isEmpty()) {
         c.icon("mouse-pointer-click", x + 7.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            "Tip: middle-click a player in game to add them as a friend",
            x + 22.0F,
            cy,
            11.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      } else {
         float lx = x
            + c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Around you", x, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE)
            + 12.0F;
         float right = x + w;
         dev.purxiy.core.i18n.I18n.pause();

         for (GameProfile profile : around) {
            String name = dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(profile.name());
            float cw = 24.0F + c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, name, 11.0F) + 6.0F + 12.0F + 10.0F;
            if (lx + cw > right) {
               break;
            }

            StatsMinecraftName.w chip = this.chips.computeIfAbsent(profile.id(), id -> new StatsMinecraftName.w(profile));
            chip.x = lx;
            chip.h = 24.0F;
            chip.y = cy - chip.h / 2.0F;
            chip.w = cw;
            boolean hovered = interactive && f.hover(chip, chip.x, chip.y, chip.w, chip.h, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            float hv = chip.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            c.roundRect(
               chip.x, chip.y, chip.w, chip.h, chip.h / 2.0F, dev.purxiy.gfx.GfxHelper_L.lerp(251658239, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F), hv)
            );
            c.roundRectOutline(
               chip.x, chip.y, chip.w, chip.h, chip.h / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(385875967, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.6F), hv)
            );
            if (!dev.purxiy.friends.FriendsHelper_M.draw(c, profile, chip.x + 4.0F, cy - 8.0F, 16.0F, 4.0F, -1)) {
               c.circle(chip.x + 12.0F, cy, 8.0F, 587202559);
            }

            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               name,
               chip.x + 26.0F,
               cy,
               11.0F,
               dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv),
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            c.icon("plus", chip.x + chip.w - 14.0F, cy, 11.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
            this.shownChips.add(chip);
            lx += cw + 6.0F;
         }

         dev.purxiy.core.i18n.I18n.resume();
      }
   }

   private boolean usernameLine(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float cy, float w, boolean interactive) {
      String mine = dev.purxiy.friends.FriendsFriends2.me().username;
      dev.purxiy.core.prefs.PrefsProfileWebsite.t link = dev.purxiy.core.prefs.PrefsProfileWebsite.link();
      if (link != null) {
         c.icon("link", x + 7.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329));
         float lx = x
            + 22.0F
            + c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               "Confirm this code on purxiy.com:",
               x + 22.0F,
               cy,
               11.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_2,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            )
            + 5.0F;
         dev.purxiy.core.i18n.I18n.pause();
         lx += c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, link.code(), lx, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.06F)
            + 10.0F;
         dev.purxiy.core.i18n.I18n.resume();
         lx += this.act.render(f, lx, cy, 22.0F, "external-link", "Open", StatsHelper_T.i.TEXT, interactive) + 2.0F;
         this.act2.render(f, lx, cy, 22.0F, null, "Cancel", StatsHelper_T.i.TEXT, interactive);
         this.actRun = dev.purxiy.core.prefs.PrefsProfileWebsite::reopenLink;
         this.act2Run = dev.purxiy.core.prefs.PrefsProfileWebsite::cancelLink;
         return true;
      } else if (dev.purxiy.friends.FriendsUsername.offline() && mine == null) {
         c.icon("cloud-off", x + 7.0F, cy, 11.5F, -29785);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Usernames need the Purxiy server, which can't be reached right now", 11.0F, w - 22.0F, 0.0F),
            x + 22.0F,
            cy,
            11.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         return false;
      } else {
         if (mine != null) {
            c.icon("badge-check", x + 7.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4611329));
            float tx = x
               + 22.0F
               + c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "You are", x + 22.0F, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE)
               + 4.0F;
            dev.purxiy.core.i18n.I18n.pause();
            tx += c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "@" + mine, tx, cy, 11.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            dev.purxiy.core.i18n.I18n.resume();
            tx += 10.0F;
            tx += this.act.render(f, tx, cy, 22.0F, "copy", "Copy", StatsHelper_T.i.TEXT, interactive) + 2.0F;
            this.act2.render(f, tx, cy, 22.0F, "pen-line", "Change", StatsHelper_T.i.TEXT, interactive);
            this.actRun = () -> {
               class_310.method_1551().field_1774.method_1455("@" + mine);
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
               this.say("copy", "Copied @" + mine + ": send it to your friends");
            };
            this.act2Run = dev.purxiy.core.prefs.PrefsProfileWebsite.linked() ? () -> dev.purxiy.core.prefs.PrefsProfileWebsite.openSite("/dashboard/account") : this::startClaim;
         } else {
            c.icon("at-sign", x + 7.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_3);
            float tx = x
               + 22.0F
               + c.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  "Your username comes with your Purxiy account",
                  x + 22.0F,
                  cy,
                  11.0F,
                  dev.purxiy.ui.theme.ThemePalette.TEXT_3,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               )
               + 10.0F;
            this.act.render(f, tx, cy, 22.0F, "link", "Link account", StatsHelper_T.i.TEXT, interactive);
            this.act2.hide();
            this.actRun = dev.purxiy.core.prefs.PrefsProfileWebsite::startLink;
            this.act2Run = null;
         }

         return true;
      }
   }

   private boolean claimLine(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float cy, float w, boolean interactive) {
      String mine = dev.purxiy.friends.FriendsFriends2.me().username;
      float tx = x
         + c.text(
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            "3 to 16 letters, digits or _  ·  Esc to cancel",
            x,
            cy,
            11.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         )
         + 12.0F;
      if (mine != null) {
         this.act.render(f, tx, cy, 22.0F, null, "Give up @" + mine, StatsHelper_T.i.DANGER, interactive);
         this.act2.hide();
         this.actRun = this::release;
         this.act2Run = null;
         return true;
      } else {
         return false;
      }
   }

   private void list(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float age, boolean interactive) {
      StatsHelper_T.card(c, x, y, w, h, 0.0F);
      List<dev.purxiy.friends.FriendsHelper_K> all = dev.purxiy.friends.FriendsFriends2.list();
      int count = all.size();
      String caption;
      if (count == 0) {
         caption = "Nobody yet";
      } else {
         String friends = count + (count == 1 ? " friend" : " friends");
         int here = dev.purxiy.friends.FriendsFriends2.here();
         caption = class_310.method_1551().field_1687 == null
            ? friends
            : (here > 0 ? friends + "  ·  " + here + " here now" : friends + "  ·  nobody here right now");
      }

      StatsHelper_T.title(c, "Friends", caption, x, y, w - 40.0F);
      float top = y + 60.0F;
      float bottom = y + h - 10.0F;
      this.gridTop = top;
      this.gridBottom = bottom;
      this.sync(all);
      if (count == 0 && this.leaving.isEmpty()) {
         this.maxScroll = 0.0F;
         this.empty(c, x, top, w, bottom - top, age);
      } else {
         List<dev.purxiy.friends.FriendsHelper_K> order = new ArrayList<>(all);
         order.sort(
            Comparator.<dev.purxiy.friends.FriendsHelper_K>comparingInt(friend -> dev.purxiy.friends.FriendsFriends2.presence(friend).state().ordinal())
               .thenComparingLong(friend -> dev.purxiy.friends.FriendsFriends2.presence(friend).state() == dev.purxiy.friends.FriendsFriends2.f.OFFLINE ? -friend.seen() : 0L)
               .thenComparingLong(friend -> -friend.added)
         );
         float innerX = x + 14.0F;
         float innerW = w - 28.0F;
         int cols = Math.max(1, (int)((innerW + 10.0F) / 242.0F));
         float tileW = (innerW - (float)(cols - 1) * 10.0F) / (float)cols;
         int rows = (order.size() + cols - 1) / cols;
         float contentH = (float)rows * 64.0F + (float)Math.max(0, rows - 1) * 10.0F;
         this.maxScroll = Math.max(0.0F, contentH - (bottom - top));
         this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
         float offset = this.scroll.target(this.scrollTarget).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
         c.pushClip(x + 4.0F, top - 6.0F, w - 8.0F, bottom - top + 12.0F);
         Iterator<StatsMinecraftName.k> it = this.leaving.iterator();

         while (it.hasNext()) {
            StatsMinecraftName.k tile = it.next();
            float out = tile.appear.target(0.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt) * 1.4F);
            if (out <= 0.01F) {
               it.remove();
            } else {
               this.tile(f, c, tile, innerX + tile.x.value(), top + tile.y.value() - offset, tileW, out, top, bottom, false);
            }
         }

         for (int i = 0; i < order.size(); i++) {
            StatsMinecraftName.k tile = this.tiles.get(order.get(i).id);
            if (tile != null) {
               float tx = (float)(i % cols) * (tileW + 10.0F);
               float ty = (float)(i / cols) * 74.0F;
               if (!tile.placed) {
                  tile.x.snap(tx);
                  tile.y.snap(ty);
                  tile.placed = true;
               }

               float sx = tile.x.target(tx).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt) * 0.8F);
               float sy = tile.y.target(ty).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt) * 0.8F);
               float cascade = this.entered ? 1.0F : dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - (float)i * 0.04F) / 0.45F));
               float in = tile.appear.target(1.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt)) * cascade;
               this.tile(f, c, tile, innerX + sx, top + sy - offset, tileW, in, top, bottom, interactive);
            }
         }

         if (age > (float)order.size() * 0.04F + 0.5F) {
            this.entered = true;
         }

         c.popClip();
         if (this.maxScroll > 1.0F) {
            float trackH = bottom - top - 8.0F;
            float thumbH = Math.max(28.0F, trackH * (bottom - top) / contentH);
            float ty = top + 4.0F + (trackH - thumbH) * (offset / this.maxScroll);
            c.roundRect(x + w - 7.0F, ty, 2.5F, thumbH, 1.25F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.16F));
         }
      }
   }

   private void sync(List<dev.purxiy.friends.FriendsHelper_K> all) {
      Map<String, dev.purxiy.friends.FriendsHelper_K> now = new HashMap<>();

      for (dev.purxiy.friends.FriendsHelper_K friend : all) {
         now.put(friend.id, friend);
         if (!this.tiles.containsKey(friend.id)) {
            StatsMinecraftName.k tile = new StatsMinecraftName.k(friend, this.time);
            if (!this.entered) {
               tile.appear.snap(1.0F);
               tile.born = -100.0F;
            }

            this.tiles.put(friend.id, tile);
         }
      }

      Iterator<Entry<String, StatsMinecraftName.k>> it = this.tiles.entrySet().iterator();

      while (it.hasNext()) {
         Entry<String, StatsMinecraftName.k> entry = it.next();
         if (!now.containsKey(entry.getKey())) {
            StatsMinecraftName.k tile = entry.getValue();
            tile.leftAt = this.time;
            tile.br = 0.0F;
            this.leaving.add(tile);
            it.remove();
         }
      }
   }

   private void tile(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, StatsMinecraftName.k tile, float x, float y, float w, float in, float top, float bottom, boolean interactive) {
      tile.br = 0.0F;
      if (!(y + 64.0F < top - 8.0F) && !(y > bottom + 8.0F) && !(in <= 0.005F)) {
         dev.purxiy.friends.FriendsHelper_K friend = tile.friend;
         dev.purxiy.friends.FriendsFriends2.i presence = dev.purxiy.friends.FriendsFriends2.presence(friend);
         boolean here = presence.state() != dev.purxiy.friends.FriendsFriends2.f.OFFLINE;
         float edge = Math.min(y + 64.0F - top + 8.0F, bottom - y + 8.0F);
         float alpha = in * smooth(edge / 46.0F);
         boolean inside = interactive && f.mouseY >= top - 4.0F && f.mouseY <= bottom + 4.0F;
         boolean hovered = inside && f.hover(tile.key, x, y, w, 64.0F, dev.purxiy.ui.canvas.UiCanvas.e.ARROW);
         float hv = tile.hover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         float fresh = Math.max(0.0F, 1.0F - (this.time - tile.born) / 1.6F);
         c.pushAlpha(alpha);
         c.push();
         c.scaleAround(0.94F + 0.06F * in, x + w / 2.0F, y + 32.0F);
         c.translate(0.0F, (1.0F - in) * 8.0F - hv * 1.5F);
         if (fresh > 0.01F) {
            c.glow(x, y, w, 64.0F, 14.0F, 22.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.42F * fresh * fresh));
         }

         c.roundRect(x, y, w, 64.0F, 14.0F, dev.purxiy.gfx.GfxHelper_L.lerp(201326591, 369098751, hv));
         c.roundRectOutline(
            x,
            y,
            w,
            64.0F,
            14.0F,
            1.0F,
            dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.gfx.GfxHelper_L.lerp(318767103, 654311423, hv), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.7F), fresh * 0.8F)
         );
         float fx = x + 12.0F;
         float fy = y + 12.0F;
         if (here) {
            float pulse = dev.purxiy.core.asset.AssetMode.reduced() ? 0.8F : 0.6F + 0.4F * (float)Math.sin((double)(this.time * 2.6F));
            c.glow(fx, fy, 40.0F, 40.0F, 10.0F, 14.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.3F * pulse));
         }

         if (!dev.purxiy.friends.FriendsHelper_M.draw(c, friend, fx, fy, 40.0F, 10.0F, -1)) {
            c.roundRectGradient(fx, fy, 40.0F, 40.0F, 10.0F, 135.0F, dev.purxiy.ui.theme.ThemePalette.INDIGO, dev.purxiy.ui.theme.ThemePalette.PURPLE);
            dev.purxiy.core.i18n.I18n.pause();
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, initial(friend), fx + 20.0F, fy + 20.0F, 16.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            dev.purxiy.core.i18n.I18n.resume();
         }

         c.roundRectOutline(fx, fy, 40.0F, 40.0F, 10.0F, 1.0F, here ? dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F) : 486539263);
         if (here) {
            float dx = fx + 40.0F - 2.0F;
            float dy = fy + 40.0F - 2.0F;
            float pulse = dev.purxiy.core.asset.AssetMode.reduced() ? 0.8F : 0.55F + 0.45F * (float)Math.sin((double)(this.time * 3.2F));
            c.circle(dx, dy, 5.5F, dev.purxiy.ui.theme.ThemeUniforms.tint(-15593950));
            c.glowCircle(dx, dy, 3.2F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.5F * pulse));
            c.circle(dx, dy, 3.2F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.MAGENTA, dev.purxiy.ui.theme.ThemePalette.PINK, pulse));
         }

         float tx = fx + 40.0F + 12.0F;
         float textW = x + w - tx - 12.0F;
         dev.purxiy.core.i18n.I18n.pause();
         String name = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(friend.label()), 13.0F, textW - 22.0F, 0.0F);
         c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, name, tx, y + 23.0F, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         dev.purxiy.core.i18n.I18n.resume();
         String status = this.status(friend, presence);
         int statusColor = here
            ? dev.purxiy.ui.theme.ThemeUniforms.tint(-804628)
            : (friend.lookup() == dev.purxiy.friends.FriendsHelper_K.e.UNKNOWN ? dev.purxiy.gfx.GfxHelper_L.withAlpha(-29785, 0.85F) : dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR,
            dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, status, 11.0F, textW, 0.0F),
            tx,
            y + 42.0F,
            11.0F,
            statusColor,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         float show = Math.max(hv, tile.close.value());
         if (show > 0.01F && tile.leftAt < 0.0F) {
            float bx = x + w - 17.0F;
            float by = y + 17.0F;
            float br = 10.0F;
            boolean closeHovered = inside && f.hover(tile.closeKey, bx - br, by - br, br * 2.0F, br * 2.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            float ch = tile.close.target(closeHovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
            c.pushAlpha(show);
            c.circle(bx, by, br, dev.purxiy.gfx.GfxHelper_L.lerp(285212671, dev.purxiy.gfx.GfxHelper_L.withAlpha(-29785, 0.2F), ch));
            c.icon("x", bx, by, 11.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, -29785, ch));
            c.popAlpha();
            tile.bx = bx;
            tile.by = by;
            tile.br = !hovered && !closeHovered ? 0.0F : br;
         } else {
            tile.close.target(0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
         }

         c.pop();
         c.popAlpha();
      }
   }

   private String status(dev.purxiy.friends.FriendsHelper_K friend, dev.purxiy.friends.FriendsFriends2.i presence) {
      boolean purxiy = friend.kind == dev.purxiy.friends.FriendsHelper_K.i.PURXIY;
      String as = purxiy && presence.info() != null ? " as " + dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(presence.info().method_2966().name()) : "";
      switch (presence.state()) {
         case NEARBY:
            return (purxiy ? "Nearby" + as : "Nearby") + "  ·  " + Math.max(1, Math.round(presence.distance())) + " m";
         case ONLINE:
            return purxiy ? "Online" + as : "Online here";
         default:
            if (!purxiy && friend.lookup() == dev.purxiy.friends.FriendsHelper_K.e.PENDING && friend.uuid() == null) {
               return "Looking up…";
            } else if (!purxiy && friend.lookup() == dev.purxiy.friends.FriendsHelper_K.e.UNKNOWN && friend.seen() == 0L) {
               return "Not a Minecraft account";
            } else if (friend.seen() <= 0L) {
               if (purxiy) {
                  if (friend.gone()) {
                     return "Gave up their username";
                  } else {
                     List<dev.purxiy.friends.FriendsHelper_K.s> accounts = friend.accounts();
                     if (accounts.isEmpty()) {
                        return "No account known yet";
                     } else {
                        String first = dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(accounts.getFirst().name());
                        return accounts.size() == 1 ? "Plays as " + first : "Plays as " + first + " and " + (accounts.size() - 1) + " more";
                     }
                  }
               } else {
                  return "Friends since " + StatsHelper_N.date(LocalDate.ofInstant(Instant.ofEpochMilli(friend.added), ZoneId.systemDefault()));
               }
            } else {
               String place = friend.place();
               return "Seen " + ago(friend.seen()) + (place != null && !place.isBlank() ? "  ·  " + place : "");
            }
      }
   }

   private static String ago(long then) {
      long minutes = Math.max(0L, (System.currentTimeMillis() - then) / 60000L);
      if (minutes < 1L) {
         return "just now";
      } else if (minutes < 60L) {
         return minutes + " min ago";
      } else {
         long hours = minutes / 60L;
         if (hours < 24L) {
            return hours + " h ago";
         } else {
            long days = hours / 24L;
            return days < 7L
               ? days + (days == 1L ? " day ago" : " days ago")
               : "on " + StatsHelper_N.date(LocalDate.ofInstant(Instant.ofEpochMilli(then), ZoneId.systemDefault()));
         }
      }
   }

   private static String initial(dev.purxiy.friends.FriendsHelper_K friend) {
      String name = dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(friend.name());
      return name.isEmpty() ? "?" : name.substring(0, 1).toUpperCase(Locale.ROOT);
   }

   private void empty(dev.purxiy.gfx.GfxAlphaDepth c, float x, float top, float w, float h, float age) {
      float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(StatsHelper_P.clamp01((age - 0.1F) / 0.6F));
      float cx = x + w / 2.0F;
      float cy = top + h * 0.4F + (1.0F - in) * 6.0F;
      float breathe = dev.purxiy.core.asset.AssetMode.reduced() ? 1.0F : 0.85F + 0.15F * (float)Math.sin((double)(this.time * 1.2F));
      c.pushAlpha(in);
      c.glowCircle(cx, cy, 30.0F, 34.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.2F * breathe));
      c.circle(cx, cy, 30.0F, 318767103);
      c.arc(
         cx,
         cy,
         30.5F,
         1.2F,
         -90.0F,
         360.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.6F),
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.2F),
         false
      );
      c.icon("users-round", cx, cy, 24.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "No friends yet", cx, cy + 52.0F, 14.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      float pw = Math.min(w - 60.0F, 430.0F);
      c.paragraph(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         "Add someone above by their Minecraft name, or middle-click a player in game",
         cx - pw / 2.0F,
         cy + 66.0F,
         11.5F,
         pw,
         1.45F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.CENTER
      );
      c.popAlpha();
   }

   private void submit() {
      if (this.busy == null) {
         if (this.claiming) {
            this.claim();
         } else if (this.mode.selected() == 0) {
            dev.purxiy.friends.FriendsFriends2.k added = dev.purxiy.friends.FriendsFriends2.addPlayer(this.text);
            if (added.problem() != null) {
               this.warn(added.problem());
            } else {
               dev.purxiy.friends.FriendsHelper_K friend = added.friend();
               this.text = "";
               this.field.focus();
               if (added.existed()) {
                  this.say("user-check", dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(friend.label()) + " is already your friend");
                  this.light(friend);
               } else {
                  dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
                  this.say("user-plus", "Added " + dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(friend.name()), "Undo", () -> dev.purxiy.friends.FriendsFriends2.remove(friend));
               }
            }
         } else {
            String name = dev.purxiy.friends.FriendsTypeAUsernameFirst.clean(this.text, true);
            String problem = dev.purxiy.friends.FriendsTypeAUsernameFirst.usernameProblem(name);
            if (problem == null && name.equalsIgnoreCase(dev.purxiy.friends.FriendsFriends2.me().username == null ? "" : dev.purxiy.friends.FriendsFriends2.me().username)) {
               problem = "That is you";
            }

            if (problem != null) {
               this.warn(problem);
            } else {
               for (dev.purxiy.friends.FriendsHelper_K friend : dev.purxiy.friends.FriendsFriends2.list()) {
                  if (friend.kind == dev.purxiy.friends.FriendsHelper_K.i.PURXIY && friend.name().equalsIgnoreCase(name)) {
                     this.text = "";
                     this.say("user-check", friend.label() + " is already your friend");
                     this.light(friend);
                     return;
                  }
               }

               this.busy = "Looking up @" + name;
               this.field.blur();
               dev.purxiy.friends.FriendsUsername.lookup(name)
                  .whenComplete(
                     (result, error) -> class_310.method_1551()
                           .execute(
                              () -> {
                                 this.busy = null;
                                 if (result == null) {
                                    this.warn("Can't reach the Purxiy server: add them by their Minecraft name for now");
                                 } else {
                                    switch (result.status()) {
                                       case OK:
                                          String username = result.username() == null ? name : result.username();
                                          dev.purxiy.friends.FriendsFriends2.k added = dev.purxiy.friends.FriendsFriends2.addPurxiy(username, result.accounts());
                                          this.text = "";
                                          dev.purxiy.friends.FriendsHelper_K friendx = added.friend();
                                          dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
                                          String plays = result.accounts().isEmpty()
                                             ? ""
                                             : "  ·  plays as " + dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(result.accounts().getFirst().name());
                                          this.say("user-plus", "Added @" + username + plays, "Undo", () -> dev.purxiy.friends.FriendsFriends2.remove(friendx));
                                          break;
                                       case TAKEN:
                                       default:
                                          this.warn("Usernames are 3 to 16 letters, digits or _");
                                          break;
                                       case LIMITED:
                                          this.warn("Too many tries: wait a moment");
                                          break;
                                       case OFFLINE:
                                          this.warn("Can't reach the Purxiy server: add them by their Minecraft name for now");
                                          break;
                                       case NOT_FOUND:
                                          this.warn("Nobody has the username @" + name);
                                          break;
                                       case LOCKED:
                                          this.warn("Link your Purxiy account first: then you can add friends by username");
                                    }
                                 }
                              }
                           )
                  );
            }
         }
      }
   }

   private void startClaim() {
      this.claiming = true;
      this.dismiss();
      String mine = dev.purxiy.friends.FriendsFriends2.me().username;
      this.text = mine == null ? "" : mine;
      this.field.focus();
      this.field.selectAll();
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
   }

   private void endClaim() {
      this.claiming = false;
      this.text = "";
      this.field.blur();
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
   }

   private void claim() {
      String name = dev.purxiy.friends.FriendsTypeAUsernameFirst.clean(this.text, true);
      String problem = dev.purxiy.friends.FriendsTypeAUsernameFirst.usernameProblem(name);
      if (problem != null) {
         this.warn(problem);
      } else if (name.equals(dev.purxiy.friends.FriendsFriends2.me().username)) {
         this.endClaim();
      } else {
         this.busy = "Saving @" + name;
         this.field.blur();
         dev.purxiy.friends.FriendsUsername.claim(name).whenComplete((result, error) -> class_310.method_1551().execute(() -> {
               this.busy = null;
               dev.purxiy.friends.FriendsUsername.t status = result == null ? dev.purxiy.friends.FriendsUsername.t.OFFLINE : result.status();
               switch (status) {
                  case OK:
                     this.claiming = false;
                     this.text = "";
                     dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
                     this.say("badge-check", "You are @" + dev.purxiy.friends.FriendsFriends2.me().username + " now: friends can add you by it");
                     break;
                  case TAKEN:
                     this.warn("@" + name + " is taken: try another");
                     break;
                  case LIMITED:
                     this.warn("Too many tries: wait a moment");
                     break;
                  case OFFLINE:
                     this.warn("Can't reach the Purxiy server right now");
                     break;
                  default:
                     this.warn("That username can't be used: try another");
               }

               if (this.claiming) {
                  this.field.focus();
               }
            }));
      }
   }

   private void release() {
      String mine = dev.purxiy.friends.FriendsFriends2.me().username;
      if (mine != null && this.busy == null) {
         this.busy = "Saving @" + mine;
         dev.purxiy.friends.FriendsUsername.release().whenComplete((result, error) -> class_310.method_1551().execute(() -> {
               this.busy = null;
               if (result != null && result.status() == dev.purxiy.friends.FriendsUsername.t.OK) {
                  this.claiming = false;
                  this.text = "";
                  this.say("at-sign", "You gave up @" + mine);
               } else {
                  this.warn("Can't reach the Purxiy server right now");
               }
            }));
      }
   }

   private void remove(dev.purxiy.friends.FriendsHelper_K friend) {
      int index = dev.purxiy.friends.FriendsFriends2.remove(friend);
      if (index >= 0) {
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         this.say("user-minus", "Removed " + dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(friend.label()), "Undo", () -> dev.purxiy.friends.FriendsFriends2.restore(friend, index));
      }
   }

   private void light(dev.purxiy.friends.FriendsHelper_K friend) {
      StatsMinecraftName.k tile = this.tiles.get(friend.id);
      if (tile != null) {
         tile.born = this.time;
      }
   }

   private void say(String icon, String text) {
      this.show(new StatsMinecraftName.q(icon, text, false, null, null, this.time, 3.2F));
   }

   private void say(String icon, String text, String action, Runnable run) {
      this.show(new StatsMinecraftName.q(icon, text, false, action, run, this.time, 6.0F));
   }

   private void warn(String text) {
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      this.show(new StatsMinecraftName.q("circle-alert", text, true, null, null, this.time, 4.0F));
   }

   private void show(StatsMinecraftName.q next) {
      if (this.notice != null) {
         this.fading = this.notice;
         this.fadedAt = this.time;
      }

      this.notice = next;
   }

   private void dismiss() {
      if (this.notice != null) {
         this.fading = this.notice;
         this.fadedAt = this.time;
         this.notice = null;
      }
   }

   boolean mouseDown(float mx, float my, int button) {
      if (this.busy == null && this.actRun != null && this.act.hit(mx, my)) {
         this.act.press();
         this.actRun.run();
         return true;
      } else if (this.busy == null && this.act2Run != null && this.act2.hit(mx, my)) {
         this.act2.press();
         this.act2Run.run();
         return true;
      } else if (!this.claiming && this.busy == null && this.mode.mouseDown(mx, my)) {
         lastMode = this.mode.selected();
         this.dismiss();
         if (this.mode.selected() == 1) {
            dev.purxiy.friends.FriendsUsername.refreshSoon();
         }

         this.field.focus();
         return true;
      } else if (this.add.hit(mx, my)) {
         this.add.press();
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
         this.submit();
         return true;
      } else if (this.busy == null && this.field.mouseDown(mx, my)) {
         return true;
      } else {
         for (StatsMinecraftName.w chip : this.shownChips) {
            if (mx >= chip.x && mx <= chip.x + chip.w && my >= chip.y && my <= chip.y + chip.h) {
               dev.purxiy.friends.FriendsFriends2.k added = dev.purxiy.friends.FriendsFriends2.addPlayer(chip.profile);
               if (added.friend() != null && !added.existed()) {
                  dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
                  dev.purxiy.friends.FriendsHelper_K friend = added.friend();
                  this.say("user-plus", "Added " + dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(friend.name()), "Undo", () -> dev.purxiy.friends.FriendsFriends2.remove(friend));
               }

               return true;
            }
         }

         if (my >= this.gridTop - 4.0F && my <= this.gridBottom + 4.0F) {
            for (StatsMinecraftName.k tile : this.tiles.values()) {
               float dx = mx - tile.bx;
               float dy = my - tile.by;
               if (tile.br > 0.0F && dx * dx + dy * dy <= tile.br * tile.br) {
                  this.remove(tile.friend);
                  return true;
               }
            }
         }

         return false;
      }
   }

   void mouseDrag(float mx, float my) {
      this.field.mouseDrag(mx, my);
   }

   void mouseUp() {
      this.field.mouseUp();
   }

   boolean scroll(double amount) {
      if (this.maxScroll <= 0.0F) {
         return false;
      } else {
         this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, (double)this.scrollTarget - amount * 48.0));
         return true;
      }
   }

   boolean keyPressed(int key, boolean control) {
      if (this.field.focused()) {
         if (key == 256 && this.claiming) {
            this.endClaim();
            return true;
         } else {
            this.field.keyPressed(key);
            return true;
         }
      } else if (key == 256 && this.claiming && this.busy == null) {
         this.endClaim();
         return true;
      } else if (control && key == 86 && this.busy == null) {
         this.field.focus();
         this.field.keyPressed(key);
         return true;
      } else {
         return false;
      }
   }

   boolean charTyped(int codepoint) {
      if (this.field.focused()) {
         this.field.charTyped(codepoint);
         return true;
      } else if (this.busy == null && codepoint != 47 && !Character.isWhitespace(codepoint) && !Character.isISOControl(codepoint)) {
         this.field.focus();
         this.field.charTyped(codepoint);
         return true;
      } else {
         return false;
      }
   }

   void dev(String what, String value) {
      switch (what) {
         case "type":
            this.text = value;
            this.field.focus();
            break;
         case "submit":
            this.submit();
            break;
         case "mode":
            this.mode.select(Integer.parseInt(value));
            lastMode = this.mode.selected();
            this.dismiss();
            break;
         case "remove":
            for (dev.purxiy.friends.FriendsHelper_K friend : dev.purxiy.friends.FriendsFriends2.list()) {
               if (friend.name().equalsIgnoreCase(value)) {
                  this.remove(friend);
                  break;
               }
            }
            break;
         case "undo":
            if (this.actRun != null) {
               this.actRun.run();
            }
            break;
         case "claim":
            this.startClaim();
            break;
         case "blur":
            this.field.blur();
            break;
         case "scroll":
            this.scrollTarget = Float.parseFloat(value);
      }
   }

   private static float smooth(float t) {
      t = t < 0.0F ? 0.0F : Math.min(t, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   private static final class k {
      final dev.purxiy.friends.FriendsHelper_K friend;
      final AssetHelper_O x = AssetHelper_O.smooth(0.0F);
      final AssetHelper_O y = AssetHelper_O.smooth(0.0F);
      final AssetHelper_O appear = AssetHelper_O.smooth(0.0F);
      final AssetHelper_O hover = AssetHelper_O.smooth(0.0F);
      final AssetHelper_O close = AssetHelper_O.smooth(0.0F);
      final Object key = new Object();
      final Object closeKey = new Object();
      float born;
      float leftAt = -1.0F;
      boolean placed;
      float bx;
      float by;
      float br;

      k(dev.purxiy.friends.FriendsHelper_K friend, float born) {
         this.friend = friend;
         this.born = born;
      }
   }

   private static record q(String icon, String text, boolean warn, @Nullable String action, @Nullable Runnable run, float born, float life) {
   }

   private static final class w {
      final GameProfile profile;
      final AssetHelper_O hover = AssetHelper_O.smooth(0.0F);
      float x;
      float y;
      float w;
      float h;

      w(GameProfile profile) {
         this.profile = profile;
      }
   }
}
