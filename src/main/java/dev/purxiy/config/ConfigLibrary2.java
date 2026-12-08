package dev.purxiy.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_156;
import javax.annotation.Nullable;

public final class ConfigLibrary2 {
   private static final float TOP = 150.0F;
   private static final float GAP = 20.0F;
   private static final float BUTTON = 36.0F;
   private final ConfigLayers bar = new ConfigLayers();
   private final ConfigHelper_T library = new ConfigHelper_T();
   private final ConfigVisuals discover = new ConfigVisuals();
   private final ConfigHelper_E views = new ConfigHelper_E(new String[]{"Library", "Discover"}, new String[]{"library", "compass"}, true);
   private final dev.purxiy.core.asset.AssetHelper_O view = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O tabsShown = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O searchShown = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final ConfigLike.c importButton = new ConfigLike.c();
   private final ConfigLike.c newButton = new ConfigLike.c();
   private final ConfigLike.c emptyNew = new ConfigLike.c();
   private final ConfigLike.c emptyImport = new ConfigLike.c();
   private final ConfigHelper_S effects = new ConfigHelper_S();
   private final ConfigCircleAlert toasts = new ConfigCircleAlert();
   private final dev.purxiy.ui.widget.WidgetListener_T search;
   private String query = "";
   @Nullable
   private ConfigHUDLayout sheet;
   @Nullable
   private ConfigHelper_J menu;
   @Nullable
   private ConfigHelper_G dialog;
   @Nullable
   private ConfigConfigName renaming;
   private boolean shown;
   private int direction;
   private float enterTime = -100.0F;
   private float exitTime = -100.0F;
   private float time;
   private float alpha;
   private boolean interactive;
   private float noticedAt = -10.0F;
   private float tabsX = -1.0F;

   public ConfigLibrary2() {
      this.search = new dev.purxiy.ui.widget.WidgetListener_T(new dev.purxiy.ui.widget.WidgetListener_T.z() {
         @Override
         public String get() {
            return ConfigLibrary2.this.query;
         }

         @Override
         public void set(String value) {
            String clean = value.replace('\n', ' ');
            if (!clean.equals(ConfigLibrary2.this.query)) {
               ConfigLibrary2.this.query = clean;
               ConfigLibrary2.this.library.scrollTo(0.0F);
               ConfigLibrary2.this.discover.grid.scrollTo(0.0F);
            }
         }

         @Override
         public int maxLength() {
            return 32;
         }

         @Override
         public String placeholder() {
            return "Search configs";
         }
      }).icon("search");
   }

   public void show(float time, int direction, float delay) {
      if (!this.shown) {
         this.shown = true;
         this.direction = direction;
         this.enterTime = time + delay;
         this.library.enter(this.enterTime);
         if (this.views.selected() == 1) {
            this.discover.enter(this.enterTime);
         }

         ConfigUnknown.checkStatus(false);
      }
   }

   public void hide(float time, int direction) {
      if (this.shown) {
         this.shown = false;
         this.direction = direction;
         this.exitTime = time;
         this.search.blur();
         this.finishRename(false);
         if (this.menu != null) {
            this.menu.close();
         }

         if (this.sheet != null) {
            this.sheet.close();
         }

         if (this.dialog != null) {
            this.dialog.close();
         }
      }
   }

   public boolean modal() {
      return this.sheet != null || this.menu != null || this.dialog != null;
   }

   public static String orbitLine() {
      int configs = ConfigMyConfig.mine().size();
      String count = configs + (configs == 1 ? " config" : " configs");
      ConfigHelper_L active = ConfigMyConfig.active();
      return active == null ? count : count + "  ·  " + (ConfigMyConfig.changedSinceSaved() ? "unsaved changes" : active.name + " in use");
   }

   public static int inUse() {
      return ConfigMyConfig.active() != null ? 1 : 0;
   }

   private boolean discoverable() {
      return ConfigUnknown.online() || this.views.selected() == 1;
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas f, float view, float open, boolean leaving) {
      float time = f.time;
      this.time = time;
      ConfigJpeg.tick(time);
      if (this.shown && time - this.noticedAt > 1.0F) {
         this.noticedAt = time;
         String[] notice = ConfigPurxiyConfigs.notice();
         if (notice != null) {
            this.toasts.show(notice[0], notice[1], time);
         }

         ConfigUnknown.checkStatus(false);
      }

      float exit = this.shown ? 0.0F : (time - this.exitTime) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.18F;
      this.interactive = false;
      this.alpha = 0.0F;
      if ((this.shown || !(exit >= 1.0F)) && !(view <= 0.01F)) {
         dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
         float presence = leaving ? smooth((view - 0.45F) / 0.4F) : smooth(view * 1.6F - 0.3F);
         float alpha = presence * open * (this.shown ? 1.0F : 1.0F - dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(clamp01(exit)));
         this.alpha = alpha;
         if (!(alpha <= 0.005F)) {
            float age = (time - this.enterTime) * dev.purxiy.core.asset.AssetMode.CASCADE.speed();
            this.interactive = this.shown && !f.masked() && view > 0.95F && open > 0.95F && !this.modal();
            boolean live = this.interactive;
            float w = c.width();
            float h = c.height();
            float margin = Math.max(32.0F, Math.min(72.0F, w * 0.045F));
            float areaW = w - margin * 2.0F;
            float areaH = h - 150.0F - 46.0F;
            float shift = this.shown
               ? (float)(this.direction * 30) * (1.0F - dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(clamp01(age / 0.5F)))
               : (float)(-this.direction * 26) * exit;
            c.pushAlpha(alpha);
            c.push();
            c.translate(shift, 0.0F);
            float header = smooth((view - 0.5F) / 0.5F);
            this.header(f, c, margin, w, header, live);
            float v = this.view.target((float)this.views.selected()).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
            if (v < 0.999F) {
               c.pushAlpha(1.0F - v);
               c.push();
               c.translate(-v * 40.0F, 0.0F);
               this.library(f, c, margin, areaW, areaH, age, live && v < 0.05F);
               c.pop();
               c.popAlpha();
            }

            if (v > 0.001F) {
               c.pushAlpha(v);
               c.push();
               c.translate((1.0F - v) * 40.0F, 0.0F);
               this.discover.render(f, margin, 150.0F, areaW, areaH, this.query, 1.0F, age, live && v > 0.95F);
               c.pop();
               c.popAlpha();
            }

            c.pop();
            String hint = v < 0.5F
               ? "Click a config to look inside  ·  Right-click for more  ·  Ctrl+V to import  ·  Esc for the orbit"
               : "Click a config to look inside  ·  Type to search  ·  Esc for the orbit";
            float swap = Math.abs(v - 0.5F) * 2.0F;
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               hint,
               w / 2.0F,
               h - 24.0F,
               10.5F,
               dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, header * swap),
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            c.popAlpha();
         }
      }
   }

   private void header(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float margin, float w, float alpha, boolean live) {
      if (!(alpha <= 0.01F)) {
         float lift = (1.0F - alpha) * 10.0F;
         c.pushAlpha(alpha);
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.BOLD,
            dev.purxiy.core.module.ModuleCategory.CONFIGS.displayName,
            margin,
            82.0F + lift,
            28.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.TOP,
            -0.01F
         );
         c.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, dev.purxiy.core.module.ModuleCategory.CONFIGS.tagline, margin, 118.0F + lift, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
         float cy = 104.0F + lift;
         float right = w - margin;
         boolean library = this.views.selected() == 0;
         float nw = ConfigLike.c.width(c, "plus", "New config", 36.0F);
         float iw = ConfigLike.c.width(c, "import", "Import", 36.0F);
         float x = right;
         if (library) {
            x = right - nw;
            this.newButton.render(f, x, cy, 36.0F, "plus", "New config", ConfigLike.i.PRIMARY, live);
            x -= 8.0F + iw;
            this.importButton.render(f, x, cy, 36.0F, "import", "Import", ConfigLike.i.QUIET, live);
            x -= 14.0F;
         } else {
            this.newButton.shown = false;
            this.importButton.shown = false;
         }

         boolean searching = this.search.focused() || !this.query.isEmpty() || !library;
         float s = this.searchShown.target(searching ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         if (s > 0.01F) {
            float sw = 230.0F * (0.6F + 0.4F * s);
            c.pushAlpha(s);
            this.search.render(f, x - sw, cy, sw, live && s > 0.5F);
            c.popAlpha();
            x -= (sw + 12.0F) * s;
         }

         float t = this.tabsShown.target(this.discoverable() ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
         this.tabsX = -1.0F;
         if (t > 0.01F) {
            float tw = this.views.width(c);
            c.pushAlpha(t);
            this.views.render(f, x - tw, cy, live && t > 0.5F);
            c.popAlpha();
            this.tabsX = x - tw;
         }

         c.popAlpha();
      }
   }

   private void library(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float margin, float areaW, float areaH, float age, boolean live) {
      float in = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(clamp01(age / 0.55F));
      c.push();
      c.translate(0.0F, (1.0F - in) * 14.0F);
      c.pushAlpha(in);
      this.bar.render(f, margin, 150.0F, areaW, in, live);
      c.popAlpha();
      c.pop();
      float gy = 238.0F;
      float gh = areaH - 68.0F - 20.0F;
      List<ConfigHelper_L> entries = new ArrayList<>();

      for (ConfigHelper_L entry : ConfigMyConfig.mine()) {
         if (ConfigMyConfig.matches(entry, this.query)) {
            entries.add(entry);
         }
      }

      this.library.render(f, entries, margin, gy, areaW, gh, 0.0F, 1.0F, live);
      this.emptyNew.shown = false;
      this.emptyImport.shown = false;
      if (ConfigMyConfig.mine().isEmpty()) {
         this.empty(f, c, margin + areaW / 2.0F, gy + Math.min(gh * 0.36F, 170.0F), in, live);
      } else if (entries.isEmpty()) {
         float cy = gy + 80.0F;
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            "No configs match",
            margin + areaW / 2.0F,
            cy,
            14.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
         c.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR,
            "Fewer words find more",
            margin + areaW / 2.0F,
            cy + 20.0F,
            11.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.CENTER,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }
   }

   private void empty(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float cx, float cy, float in, boolean live) {
      c.pushAlpha(in);
      c.glowCircle(cx, cy, 26.0F, 40.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.16F));
      c.circle(cx, cy, 30.0F, 268435455);
      c.ring(cx, cy, 30.0F, 1.0F, 536870911);
      c.icon("layers", cx, cy, 24.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "No configs yet", cx, cy + 52.0F, 16.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, dev.purxiy.gfx.font.FontMode.MIDDLE);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         "A config keeps your whole setup, so you can switch between setups in a click.",
         cx,
         cy + 75.0F,
         12.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      float nw = ConfigLike.c.width(c, "plus", "New config", 34.0F);
      float iw = ConfigLike.c.width(c, "import", "Import", 34.0F);
      float bx = cx - (nw + 8.0F + iw) / 2.0F;
      this.emptyNew.render(f, bx, cy + 114.0F, 34.0F, "plus", "New config", ConfigLike.i.PRIMARY, live);
      this.emptyImport.render(f, bx + nw + 8.0F, cy + 114.0F, 34.0F, "import", "Import", ConfigLike.i.QUIET, live);
      c.popAlpha();
   }

   public void renderOverlay(dev.purxiy.ui.canvas.UiCanvas f, float open, boolean blocked) {
      dev.purxiy.gfx.GfxAlphaDepth c = f.canvas;
      if (this.sheet != null || this.menu != null || this.dialog != null || this.effects.busy() || this.shown && !(this.alpha <= 0.005F)) {
         boolean masked = f.masked();
         f.mask(blocked);
         c.pushAlpha(open);
         if (this.sheet != null) {
            this.sheet.render(f);
            if (this.sheet.finished()) {
               this.library.hide(null);
               this.discover.grid.hide(null);
               this.sheet = null;
            }
         }

         if (this.dialog != null) {
            this.dialog.render(f);
            if (this.dialog.finished()) {
               this.dialog = null;
            }
         }

         if (this.menu != null) {
            this.menu.render(f);
            if (this.menu.finished()) {
               this.menu = null;
            }
         }

         this.effects.render(c, f.time, f.dt);
         c.pushAlpha(this.alpha);
         this.toasts.render(f, c.width() / 2.0F, c.height() - 44.0F, !blocked && this.shown);
         c.popAlpha();
         c.popAlpha();
         f.mask(masked);
      }
   }

   private ConfigHelper_T grid() {
      return this.views.selected() == 0 ? this.library : this.discover.grid;
   }

   private void switchView(int index) {
      this.views.select(index);
      this.finishRename(false);
      if (index == 1) {
         this.discover.enter(this.time);
      } else {
         this.library.enter(this.time);
      }
   }

   private static float[] rect(ConfigLike.c button) {
      return new float[]{button.x, button.y, button.w, button.h};
   }

   private void openNew(float[] origin, boolean blank) {
      if (this.dialog == null) {
         this.finishRename(false);
         this.search.blur();
         this.dialog = new ConfigSparkles(origin, blank, this::create);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   private void create(String name, boolean blank) {
      ConfigMyConfig.c created = ConfigMyConfig.create(name, blank);
      ConfigHelper_L entry = created.entry();
      if (this.views.selected() != 0) {
         this.switchView(0);
      }

      this.library.scrollTo(0.0F);
      ConfigConfigName card = this.library.card(entry);
      card.bornAt = this.time + 0.2F;
      this.bar.saved(this.time);
      String said = blank ? "“" + entry.name + "” is in use: set up your modules, then press Save" : "Saved your setup as “" + entry.name + "”";
      this.toasts.show(blank ? "sparkles" : "save", said, "Undo", () -> {
         ConfigMyConfig.uncreate(created);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
      }, false, this.time);
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
   }

   private void save(float time) {
      ConfigHelper_L entry = ConfigMyConfig.active();
      if (entry == null) {
         this.openNew(this.bar.saveButton(), false);
      } else if (ConfigMyConfig.changedSinceSaved()) {
         ConfigMyConfig.update(entry);
         ConfigConfigName card = this.library.existing(entry);
         if (card != null) {
            card.loadedAt = time;
         }

         this.bar.saved(time);
         this.toasts.show("save", "Saved your changes to “" + entry.name + "”", time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
      }
   }

   private void revert(float time) {
      ConfigHelper_L entry = ConfigMyConfig.active();
      if (entry != null && ConfigMyConfig.changedSinceSaved()) {
         ConfigMyConfig.k undo = ConfigMyConfig.revert();
         ConfigConfigName card = this.library.existing(entry);
         if (card != null) {
            card.loadedAt = time;
         }

         this.toasts.show("rotate-ccw", "“" + entry.name + "” is back as you saved it", "Undo", () -> {
            if (undo != null) {
               ConfigMyConfig.undo(undo);
            }

            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         }, false, time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
      }
   }

   private void load(ConfigHelper_L entry, float time) {
      boolean again = ConfigMyConfig.isActive(entry);
      if (again) {
         this.revert(time);
      } else {
         ConfigMyConfig.k undo = ConfigMyConfig.apply(entry);
         ConfigConfigName card = this.library.existing(entry);
         if (card != null) {
            card.loadedAt = time;
         }

         this.toasts.show("check", "“" + entry.name + "” is now in use", "Undo", () -> {
            ConfigMyConfig.undo(undo);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         }, false, time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
      }
   }

   private ConfigImportAConfig openImport(float[] origin) {
      if (this.dialog instanceof ConfigImportAConfig open && !open.closing()) {
         return open;
      }

      this.finishRename(false);
      this.search.blur();
      ConfigImportAConfig dialog = new ConfigImportAConfig(origin, ready -> this.imported(ready));
      this.dialog = dialog;
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      return dialog;
   }

   private void imported(ConfigImportAConfig.v ready) {
      List<ConfigHelper_L> added;
      if (ready.file() != null) {
         added = ConfigMyConfig.importFiles(List.of(ready.file()));
      } else {
         added = List.of(ConfigMyConfig.add(ready.entry()));
      }

      if (added.isEmpty()) {
         this.toasts.warn("That config could not be added", this.time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      } else {
         float[] from = this.dialog != null ? this.dialog.point(0.5F, 0.75F) : new float[]{dev.purxiy.gfx.GfxPurxiyHUD.get().mouseX(), dev.purxiy.gfx.GfxPurxiyHUD.get().mouseY()};
         this.arrive(added, from[0], from[1], this.time);
         this.offerLoad(added.getFirst(), "Added “" + added.getFirst().name + "” to your library");
      }
   }

   private void offerLoad(ConfigHelper_L entry, String said) {
      this.toasts.show("download", said, "Load", () -> this.load(entry, this.time), false, this.time);
   }

   private void quickPaste(float x, float y, float time) {
      String text = ConfigMyConfig.clipboard();
      ConfigHelper_L entry = ConfigTags.code(text) == null ? ConfigMyConfig.read(text) : null;
      if (entry != null) {
         ConfigMyConfig.add(entry);
         this.arrive(List.of(entry), x, y, time);
         this.offerLoad(entry, "Imported “" + entry.name + "” from your clipboard");
      } else {
         this.openImport(new float[]{x - 20.0F, y - 20.0F, 40.0F, 40.0F}).paste();
      }
   }

   private void arrive(List<ConfigHelper_L> entries, float x, float y, float time) {
      if (this.views.selected() != 0) {
         this.switchView(0);
      }

      this.library.scrollTo(0.0F);

      for (int i = 0; i < entries.size(); i++) {
         ConfigHelper_L entry = entries.get(i);
         ConfigConfigName card = this.library.card(entry);
         card.bornAt = Float.MAX_VALUE;
         float[] to = this.library.cell(i);
         this.effects.orb(x, y, to[0], to[1], entry.accent(), time, () -> {
            card.bornAt = this.time;
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
         });
      }
   }

   private void openExport(ConfigHelper_L entry, float[] origin) {
      if (this.dialog == null && entry.mine()) {
         this.finishRename(false);
         this.dialog = new ConfigBraces(origin, entry, new ConfigBraces.z() {
            @Override
            public void copied(ConfigHelper_L e) {
               ConfigConfigName card = ConfigLibrary2.this.library.existing(e);
               if (card != null) {
                  card.loadedAt = ConfigLibrary2.this.time;
               }
            }

            @Override
            public void saveFile(ConfigHelper_L e) {
               ConfigLibrary2.this.export(e, ConfigLibrary2.this.time);
            }

            @Override
            public void publish(ConfigHelper_L e, float x, float y) {
               ConfigLibrary2.this.toggleShare(e, x, y, ConfigLibrary2.this.time);
            }
         });
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   private void copy(ConfigHelper_L entry, float time) {
      ConfigMyConfig.copy(entry);
      this.toasts.show("copy", "Copied the config code of “" + entry.name + "”: anyone can import it", time);
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.KEY_SET);
   }

   private void duplicate(ConfigHelper_L entry, float time) {
      ConfigHelper_L copy = ConfigMyConfig.duplicate(entry);
      this.library.card(copy).bornAt = time + 0.15F;
      this.toasts.show("copy-plus", "Duplicated as “" + copy.name + "”", time);
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
   }

   private void delete(ConfigHelper_L entry, float time) {
      ConfigConfigName card = this.library.existing(entry);
      if (card != null && card.shown) {
         this.effects.dust(card.x, card.y, card.w, 194.0F, entry.accent(), time, 90);
      }

      if (card == this.renaming) {
         this.finishRename(true);
      }

      ConfigMyConfig.x removed = ConfigMyConfig.delete(entry);
      this.toasts.show("trash-2", "Deleted “" + entry.name + "”", "Undo", () -> this.restore(removed), false, time);
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
   }

   private void restore(ConfigMyConfig.x removed) {
      ConfigMyConfig.restore(removed);
      ConfigConfigName card = this.library.card(removed.entry());
      card.placed = false;
      card.bornAt = this.time;
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
   }

   private void toggleShare(ConfigHelper_L entry, float x, float y, float time) {
      if (ConfigMyConfig.isShared(entry)) {
         ConfigMyConfig.unshare(entry);
         this.effects.ring(x, y, entry.accent(), time, 8.0F, 30.0F);
         this.toasts.show("cloud-off", "“" + entry.name + "” is no longer in Discover", time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
      } else if (!ConfigMyConfig.share(entry)) {
         this.toasts.warn("All 5 places in Discover are in use: take one out first", time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      } else {
         this.effects.ring(x, y, entry.accent(), time, 8.0F, 46.0F);
         this.toasts
            .show(
               "globe",
               ConfigPurxiyConfigs.unreachable()
                  ? "“" + entry.name + "” goes into Discover once the server can be reached"
                  : "Published “" + entry.name + "”: anyone can find it in Discover",
               time
            );
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   private void get(ConfigHelper_L entry, float x, float y, float time) {
      if (!entry.mine() && !entry.added && !entry.own && entry.code != null) {
         entry.added = true;
         float[] to = this.views.center(0);
         this.effects.orb(x, y, to[0], to[1], entry.accent(), time, () -> {
            this.views.bump(0);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
         });
         ConfigPurxiyConfigs.get(
            entry.code,
            ConfigHelper_L.t.ADDED,
            (copy, problem) -> {
               if (copy == null) {
                  entry.added = false;
                  this.toasts
                     .warn("offline".equals(problem) ? "Can't reach the Purxiy server: try again in a moment" : "Could not add “" + entry.name + "”", this.time);
                  dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
               } else {
                  this.library.card(copy).bornAt = this.time + 0.3F;
                  this.offerLoad(copy, "Added “" + entry.name + "” to your library");
               }
            }
         );
      }
   }

   private void like(ConfigHelper_L entry, float x, float y, float time) {
      if (!entry.own) {
         ConfigPurxiyConfigs.like(entry, problem -> {
            if ("link_required".equals(problem)) {
               this.toasts.warn("Link your Purxiy account to like configs", this.time);
            }
         });
         if (entry.liked) {
            this.effects.burst(x, y, dev.purxiy.ui.theme.ThemePalette.PINK, time, 10, 80.0F);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_ON);
         } else {
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         }
      }
   }

   private void choosePhoto(ConfigHelper_L entry) {
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
      ConfigJpeg.choose(path -> {
         if (path != null) {
            this.setPhoto(entry, path);
         }
      });
   }

   private void setPhoto(ConfigHelper_L entry, Path picture) {
      if (entry.mine()) {
         ConfigJpeg.importPicture(entry, picture, (file, problem) -> {
            if (file == null) {
               this.toasts.warn(problem == null ? "That picture could not be read. Try another PNG or JPG." : problem, this.time);
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
            } else {
               ConfigMyConfig.photo(entry, file);
               this.toasts.show("image", "“" + entry.name + "” has a new photo", this.time);
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
            }
         });
      }
   }

   private void removePhoto(ConfigHelper_L entry, float time) {
      String old = entry.photo;
      if (old != null) {
         ConfigMyConfig.photo(entry, null);
         this.toasts.show("image-off", "Took the photo off “" + entry.name + "”", "Undo", () -> ConfigMyConfig.photo(entry, old), false, time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
      }
   }

   private void copyCode(ConfigHelper_L entry, float time) {
      if (entry.code != null) {
         ConfigMyConfig.toClipboard(entry.code);
         this.toasts.show("copy", "Copied " + entry.code + ": anyone can paste it into Purxiy", time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.KEY_SET);
      }
   }

   private void report(ConfigHelper_L entry, float time) {
      ConfigPurxiyConfigs.report(entry, (ok, problem) -> {
         if (ok) {
            this.toasts.show("flag", "Reported “" + entry.name + "”: thank you, we will look at it", this.time);
         } else if ("link_required".equals(problem)) {
            this.toasts.warn("Link your Purxiy account to report configs", this.time);
         } else {
            this.toasts.warn("Can't reach the Purxiy server: try again in a moment", this.time);
         }
      });
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
   }

   private void export(ConfigHelper_L entry, float time) {
      Path file = ConfigMyConfig.export(entry);
      if (file == null) {
         this.toasts.warn("Could not export “" + entry.name + "”", time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      } else {
         this.toasts.show("file-down", "Saved “" + entry.name + "” as a file in your configs folder", "Show", this::openFolder, false, time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.KEY_SET);
      }
   }

   private void openFolder() {
      try {
         Files.createDirectories(ConfigMyConfig.folder());
         class_156.method_668().method_60932(ConfigMyConfig.folder());
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
      } catch (Exception var2) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not open the configs folder", var2);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      }
   }

   private void openSheet(ConfigHelper_L entry, @Nullable ConfigConfigName card, float[] origin, float radius) {
      if (this.sheet == null) {
         this.finishRename(false);
         this.sheet = new ConfigHUDLayout(entry, card, origin, radius);
         this.grid().hide(card);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   private void openSheet(ConfigConfigName card) {
      this.openSheet(card.entry, card, card.cover(), 18.0F);
   }

   private void openMenu(ConfigConfigName card, float x, float y, float time) {
      ConfigHelper_L e = card.entry;
      List<ConfigHelper_J.t> items = new ArrayList<>();
      if (e.mine()) {
         boolean active = ConfigMyConfig.isActive(e);
         if (active && ConfigMyConfig.changedSinceSaved()) {
            items.add(new ConfigHelper_J.t("save", "Save changes", "Ctrl+S", false, () -> this.save(this.time)));
            items.add(new ConfigHelper_J.t("rotate-ccw", "Undo changes", () -> this.revert(this.time)));
         } else if (!active) {
            items.add(new ConfigHelper_J.t("check", "Load", () -> this.load(e, this.time)));
         }

         items.add(new ConfigHelper_J.t("share", "Export", () -> this.openExport(e, new float[]{x - 20.0F, y - 20.0F, 40.0F, 40.0F})));
         items.add(new ConfigHelper_J.t("pen-line", "Rename", () -> this.startRename(card)));
         items.add(new ConfigHelper_J.t("copy-plus", "Duplicate", () -> this.duplicate(e, this.time)));
         items.add(new ConfigHelper_J.t(e.photo == null ? "image-plus" : "image", e.photo == null ? "Add photo" : "Change photo", () -> this.choosePhoto(e)));
         if (e.photo != null) {
            items.add(new ConfigHelper_J.t("image-off", "Remove photo", () -> this.removePhoto(e, this.time)));
         }

         items.add(new ConfigHelper_J.t("trash-2", "Delete", null, true, () -> this.delete(e, this.time)));
      } else {
         if (e.own) {
            items.add(new ConfigHelper_J.t("trash-2", "Delete from Discover", null, true, () -> ConfigPurxiyConfigs.deleteOwn(e, (removed, error) -> {
                  if (removed) {
                     this.toasts.show("trash-2", "Removed from Discover", null, null, false, this.time);
                  } else {
                     this.toasts.warn("Could not delete: " + error, this.time);
                  }
               })));
         }

         if (!e.added && !e.own) {
            items.add(new ConfigHelper_J.t("download", "Get", () -> this.get(e, x, y, this.time)));
         }

         if (!e.own) {
            items.add(new ConfigHelper_J.t("heart", e.liked ? "Unlike" : "Like", () -> this.like(e, x, y, this.time)));
         }

         items.add(new ConfigHelper_J.t("eye", "Look inside", () -> this.openSheet(card)));
         if (!e.own) {
            items.add(new ConfigHelper_J.t("flag", "Report", null, true, () -> this.report(e, this.time)));
         }
      }

      this.menu = new ConfigHelper_J(x, y, items, time);
   }

   private void startRename(ConfigConfigName card) {
      this.finishRename(false);
      if (this.views.selected() != 0) {
         this.switchView(0);
      }

      this.search.blur();
      card.startRename();
      this.renaming = card;
      this.library.reveal(card);
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
   }

   private void finishRename(boolean cancel) {
      if (this.renaming != null) {
         this.renaming.endRename(cancel);
         this.renaming = null;
      }
   }

   private void sheetAction(ConfigHUDLayout sheet, ConfigHUDLayout.l action, float time) {
      ConfigHelper_L e = sheet.entry;
      switch (action) {
         case CLOSE:
            sheet.close();
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
            break;
         case LOAD:
            this.load(e, time);
            break;
         case SAVE:
            this.save(time);
            break;
         case REVERT:
            this.revert(time);
            break;
         case GET: {
            float[] at = sheet.primaryButton();
            this.get(e, at[0], at[1], time);
            break;
         }
         case EXPORT: {
            float[] at = sheet.exportButton();
            sheet.close();
            this.openExport(e, at);
            break;
         }
         case LIKE: {
            float[] at = sheet.secondButton();
            this.like(e, at[0], at[1], time);
            break;
         }
         case RENAME:
            sheet.startRename();
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
            break;
         case DUPLICATE:
            sheet.close();
            this.duplicate(e, time + 0.25F);
            break;
         case PHOTO:
            this.choosePhoto(e);
            break;
         case UNPHOTO:
            this.removePhoto(e, time);
            break;
         case COPY_CODE:
            this.copyCode(e, time);
            break;
         case REPORT:
            this.report(e, time);
            sheet.reported();
            break;
         case DELETE:
            float[] r = sheet.rect();
            this.effects.dust(r[0], r[1], r[2], r[3], e.accent(), time, 160);
            this.sheet = null;
            this.library.hide(null);
            this.discover.grid.hide(null);
            this.delete(e, time);
      }
   }

   public void mouseDown(float mx, float my, int button, float time) {
      this.time = time;
      if (this.menu != null) {
         if (!this.menu.closing()) {
            this.menu.mouseDown(mx, my);
         }
      } else if (this.dialog != null) {
         this.dialog.mouseDown(mx, my);
      } else if (this.sheet != null) {
         if (!this.sheet.closing()) {
            this.sheetAction(this.sheet, this.sheet.mouseDown(mx, my), time);
         }
      } else if (!this.toasts.mouseDown(mx, my, time)) {
         boolean onSearch = this.search.mouseDown(mx, my);
         if (this.renaming != null) {
            dev.purxiy.ui.widget.WidgetListener_T field = this.renaming.field();
            if (field != null && field.mouseDown(mx, my)) {
               return;
            }

            this.finishRename(false);
         }

         if (!onSearch && this.interactive) {
            if (this.tabsX >= 0.0F) {
               int tab = this.views.mouseDown(mx, my);
               if (tab >= 0) {
                  if (tab != Math.round(this.view.target())) {
                     this.switchView(tab);
                  }

                  return;
               }
            }

            if (this.newButton.hit(mx, my)) {
               this.newButton.press();
               this.openNew(rect(this.newButton), true);
            } else if (this.importButton.hit(mx, my)) {
               this.importButton.press();
               this.openImport(rect(this.importButton));
            } else {
               if (this.views.selected() == 0) {
                  this.libraryDown(mx, my, button, time);
               } else {
                  this.discoverDown(mx, my, button, time);
               }
            }
         }
      }
   }

   private void libraryDown(float mx, float my, int button, float time) {
      switch (this.bar.mouseDown(mx, my)) {
         case SAVE:
            this.save(time);
            return;
         case REVERT:
            this.revert(time);
            return;
         case SAVE_AS_NEW:
            this.openNew(this.bar.saveButton(), false);
            return;
         case OPEN:
            ConfigHelper_L active = ConfigMyConfig.active();
            if (active != null) {
               this.openSheet(active, null, this.bar.thumbRect(), 13.0F);
            }

            return;
         default:
            if (this.emptyNew.hit(mx, my)) {
               this.emptyNew.press();
               this.openNew(rect(this.emptyNew), true);
            } else if (this.emptyImport.hit(mx, my)) {
               this.emptyImport.press();
               this.openImport(rect(this.emptyImport));
            } else {
               ConfigConfigName card = this.library.cardAt(mx, my);
               if (card != null) {
                  this.cardDown(card, this.library, mx, my, button, time);
               }
            }
      }
   }

   private void discoverDown(float mx, float my, int button, float time) {
      ConfigVisuals.u result = this.discover.mouseDown(mx, my, time);
      switch (result.kind()) {
         case GET:
            float[] at = this.discover.getButton();
            this.get(result.entry(), at[0], at[1], time);
            return;
         case PREVIEW:
            float[] sky = this.discover.bannerSky();
            this.openSheet(result.entry(), null, sky, 22.0F);
            return;
         case LIKE:
            this.like(result.entry(), mx, my, time);
            return;
         case CONSUMED:
            return;
         case RETRY:
            ConfigPurxiyConfigs.refresh(true);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
            return;
         case LIBRARY:
            this.views.select(0);
            this.switchView(0);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
            return;
         default:
            ConfigConfigName card = this.discover.grid.cardAt(mx, my);
            if (card != null) {
               this.cardDown(card, this.discover.grid, mx, my, button, time);
            }
      }
   }

   private void cardDown(ConfigConfigName card, ConfigHelper_T grid, float mx, float my, int button, float time) {
      if (button == 1) {
         this.openMenu(card, mx, my, time);
      } else {
         switch (card.hit(mx, my)) {
            case MORE:
               card.more.press();
               this.openMenu(card, card.more.x + card.more.d, card.more.y + card.more.d + 6.0F, time);
               break;
            case EXPORT:
               card.export.press();
               this.openExport(card.entry, new float[]{card.export.x, card.export.y, card.export.d, card.export.d});
               break;
            case LIKE:
               card.like.press();
               this.like(card.entry, card.like.x + card.like.d / 2.0F, card.like.y + card.like.d / 2.0F, time);
               break;
            case LOAD:
               card.pressMain();
               this.load(card.entry, time);
               break;
            case GET:
               card.pressMain();
               this.get(card.entry, mx, my, time);
               break;
            case OPEN:
               grid.press(card);
         }
      }
   }

   public void mouseUp(float mx, float my, float time) {
      this.time = time;
      this.search.mouseUp();
      if (this.renaming != null && this.renaming.field() != null) {
         this.renaming.field().mouseUp();
      }

      if (this.sheet != null) {
         this.sheet.mouseUp();
      }

      if (this.dialog != null) {
         this.dialog.mouseUp();
      }

      ConfigConfigName clicked = this.library.release(mx, my);
      ConfigConfigName found = this.discover.grid.release(mx, my);
      if (found != null) {
         clicked = found;
      }

      if (clicked != null && this.sheet == null && this.menu == null && this.dialog == null && this.interactive) {
         this.openSheet(clicked);
      }
   }

   public void mouseDrag(float mx, float my) {
      this.search.mouseDrag(mx, my);
      if (this.renaming != null && this.renaming.field() != null) {
         this.renaming.field().mouseDrag(mx, my);
      }

      if (this.sheet != null) {
         this.sheet.mouseDrag(mx, my);
      }

      if (this.dialog != null) {
         this.dialog.mouseDrag(mx, my);
      }
   }

   public boolean scroll(float mx, float my, double amount) {
      if (this.menu != null || this.dialog != null) {
         return true;
      } else if (this.sheet != null) {
         this.sheet.scroll(amount);
         return true;
      } else {
         this.grid().scroll(amount);
         return true;
      }
   }

   @Nullable
   private dev.purxiy.ui.widget.WidgetListener_T focusedField() {
      if (this.sheet != null && this.sheet.field() != null && this.sheet.field().focused()) {
         return this.sheet.field();
      } else if (this.renaming != null && this.renaming.field() != null && this.renaming.field().focused()) {
         return this.renaming.field();
      } else {
         return this.search.focused() ? this.search : null;
      }
   }

   public boolean keyPressed(int key, boolean control, boolean shift, float time) {
      this.time = time;
      if (this.dialog != null) {
         this.dialog.keyPressed(key, control);
         return true;
      } else {
         dev.purxiy.ui.widget.WidgetListener_T field = this.focusedField();
         if (field != null) {
            boolean rename = field != this.search;
            if (key == 256 && rename) {
               if (this.sheet != null && this.sheet.field() == field) {
                  this.sheet.endRename(true);
               } else {
                  this.finishRename(true);
               }

               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
               return true;
            } else {
               field.keyPressed(key);
               if (rename && !field.focused()) {
                  if (this.sheet != null && this.sheet.field() == field) {
                     this.sheet.endRename(false);
                  } else {
                     this.finishRename(false);
                  }
               }

               return true;
            }
         } else if (this.menu != null) {
            if (key == 256) {
               this.menu.close();
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
            }

            return true;
         } else if (this.sheet != null) {
            if (key == 256) {
               this.sheet.close();
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
            }

            return true;
         } else if (!this.interactive) {
            return false;
         } else {
            float mx = dev.purxiy.gfx.GfxPurxiyHUD.get().mouseX();
            float my = dev.purxiy.gfx.GfxPurxiyHUD.get().mouseY();
            if (control && key == 86) {
               this.quickPaste(mx, my, time);
               return true;
            } else if (control && key == 67) {
               ConfigConfigName card = this.grid().cardAt(mx, my);
               ConfigHelper_L entry = card != null ? card.entry : ConfigMyConfig.active();
               if (entry != null) {
                  this.copy(entry, time);
               }

               return true;
            } else if (control && key == 83) {
               this.save(time);
               return true;
            } else if (control && key == 78) {
               this.openNew(new float[]{mx - 20.0F, my - 20.0F, 40.0F, 40.0F}, true);
               return true;
            } else if (control && key == 70) {
               this.search.focus();
               return true;
            } else if (key == 256 && !this.query.isEmpty()) {
               this.query = "";
               this.search.blur();
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public boolean charTyped(int codepoint, float time) {
      this.time = time;
      if (this.dialog != null) {
         this.dialog.typed(codepoint);
         return true;
      } else {
         dev.purxiy.ui.widget.WidgetListener_T field = this.focusedField();
         if (field != null) {
            field.charTyped(codepoint);
            return true;
         } else if (this.modal()) {
            return true;
         } else if (this.interactive && codepoint != 47 && !Character.isWhitespace(codepoint) && !Character.isISOControl(codepoint)) {
            this.search.focus();
            this.search.charTyped(codepoint);
            return true;
         } else {
            return false;
         }
      }
   }

   public void drop(List<Path> paths, float mx, float my, float time) {
      this.time = time;
      List<Path> pictures = new ArrayList<>();
      List<Path> files = new ArrayList<>();

      for (Path path : paths) {
         (ConfigJpeg.picture(path) ? pictures : files).add(path);
      }

      if (!pictures.isEmpty()) {
         ConfigHelper_L target = this.photoTarget(mx, my);
         if (target == null) {
            this.toasts.warn("Drop a picture on one of your configs to give it a photo", time);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
         } else {
            this.effects.ring(mx, my, target.accent(), time, 6.0F, 120.0F);
            this.setPhoto(target, pictures.getFirst());
         }

         if (files.isEmpty()) {
            return;
         }
      }

      if (this.menu != null) {
         this.menu.close();
      }

      if (this.sheet != null) {
         this.sheet.close();
      }

      if (this.dialog != null) {
         this.dialog.close();
      }

      this.effects.ring(mx, my, dev.purxiy.ui.theme.ThemePalette.PURPLE, time, 6.0F, 150.0F);
      List<ConfigHelper_L> added = ConfigMyConfig.importFiles(files);
      if (added.isEmpty()) {
         this.toasts.warn(files.size() == 1 ? "That file is not a Purxiy config" : "None of those files is a Purxiy config", time);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      } else {
         this.arrive(added, mx, my, time);
         if (added.size() == 1) {
            this.offerLoad(added.getFirst(), "Added “" + added.getFirst().name + "” from a file");
         } else {
            this.toasts.show("file-plus-2", "Added " + added.size() + " configs from files", time);
         }
      }
   }

   @Nullable
   private ConfigHelper_L photoTarget(float mx, float my) {
      if (this.sheet != null && !this.sheet.closing()) {
         return this.sheet.entry.mine() ? this.sheet.entry : null;
      } else {
         if (this.views.selected() == 0) {
            ConfigConfigName card = this.library.cardAt(mx, my);
            if (card != null) {
               return card.entry;
            }

            float[] thumb = this.bar.thumbRect();
            if (mx >= thumb[0] - 12.0F && mx <= thumb[0] + 300.0F && my >= thumb[1] - 12.0F && my <= thumb[1] + thumb[3] + 12.0F) {
               return ConfigMyConfig.active();
            }
         }

         return null;
      }
   }

   public void dev(String what, String value) {
      ConfigMyConfig.dry = true;
      float t = this.time;
      String[] a = value.split(";");
      List<ConfigConfigName> cards = this.grid().shown();
      ConfigConfigName card = null;

      try {
         int n = value.isEmpty() ? -1 : Integer.parseInt(a[0]);
         card = n >= 0 && n < cards.size() ? cards.get(n) : null;
      } catch (NumberFormatException var11) {
      }

      switch (what) {
         case "view":
            this.switchView(value.startsWith("d") ? 1 : 0);
            break;
         case "new":
            this.openNew(rect(this.newButton), !value.startsWith("c"));
            if (this.dialog instanceof ConfigSparkles dialog && a.length > 1) {
               dialog.dev(value.startsWith("c") ? 1 : 0, a[1]);
            }
            break;
         case "create":
         case "importadd":
            if (this.dialog != null) {
               this.dialog.submit();
            }
            break;
         case "make":
            this.create(a.length > 1 ? a[1] : "", !value.startsWith("c"));
            break;
         case "save":
         case "update":
            this.save(t);
            break;
         case "revert":
            this.revert(t);
            break;
         case "saveasnew":
            this.openNew(this.bar.saveButton(), false);
            break;
         case "open":
            if (card != null) {
               this.openSheet(card);
            }
            break;
         case "close":
            if (this.sheet != null) {
               this.sheet.close();
            }

            if (this.menu != null) {
               this.menu.close();
            }

            if (this.dialog != null) {
               this.dialog.close();
            }
            break;
         case "menu":
            if (card != null) {
               this.openMenu(card, card.x + card.w - 12.0F, card.y + 46.0F, t);
            }
            break;
         case "load":
            if (card != null) {
               this.load(card.entry, t);
            }
            break;
         case "copy":
            if (card != null) {
               this.copy(card.entry, t);
            }
            break;
         case "export":
            if (card != null) {
               this.openExport(card.entry, new float[]{card.x + card.w - 60.0F, card.y + 12.0F, 28.0F, 28.0F});
            }
            break;
         case "exportcopy":
            if (this.dialog instanceof ConfigBraces dialog) {
               dialog.copyCode();
            }
            break;
         case "sharecode":
            if (this.dialog instanceof ConfigBraces dialog) {
               dialog.askCode();
            }
            break;
         case "file":
            if (card != null) {
               this.export(card.entry, t);
            }
            break;
         case "publish":
            if (card != null) {
               this.toggleShare(card.entry, card.x + card.w - 60.0F, card.y + 26.0F, t);
            }
            break;
         case "import":
            this.openImport(rect(this.importButton));
            break;
         case "importtext":
         case "importcode":
            this.openImport(rect(this.importButton)).dev(value);
            break;
         case "importpaste":
            this.openImport(rect(this.importButton)).paste();
            break;
         case "importfile":
            this.openImport(rect(this.importButton)).file(Path.of(value));
            break;
         case "paste":
            if (value.equals("none")) {
               ConfigMyConfig.dryClipboard("");
            } else if (card != null) {
               ConfigMyConfig.dryClipboard(ConfigMyConfig.encode(card.entry));
            } else {
               ConfigMyConfig.dryClipboard(value);
            }

            this.quickPaste(760.0F, 300.0F, t);
            break;
         case "delete":
            if (card != null) {
               this.delete(card.entry, t);
            }
            break;
         case "undo":
            this.toasts.act(t);
            break;
         case "rename":
            if (card != null) {
               this.startRename(card);
            }
            break;
         case "duplicate":
            if (card != null) {
               this.duplicate(card.entry, t);
            }
            break;
         case "get":
            if (card != null) {
               this.get(card.entry, card.x + card.w - 40.0F, card.y + 194.0F - 30.0F, t);
            }
            break;
         case "like":
            if (card != null) {
               this.like(card.entry, card.x + card.w - 80.0F, card.y + 26.0F, t);
            }
            break;
         case "report":
            if (card != null) {
               this.report(card.entry, t);
            }
            break;
         case "photo":
            if (card != null && a.length > 1) {
               this.setPhoto(card.entry, Path.of(value.substring(value.indexOf(59) + 1)));
            }
            break;
         case "sheetphoto":
            if (this.sheet != null) {
               this.setPhoto(this.sheet.entry, Path.of(value));
            }
            break;
         case "choose":
            if (card != null) {
               this.choosePhoto(card.entry);
            }
            break;
         case "unphoto":
            if (card != null) {
               this.removePhoto(card.entry, t);
            }
            break;
         case "refresh":
            ConfigPurxiyConfigs.refresh(true);
            break;
         case "feature":
            this.discover.feature(Integer.parseInt(value), t);
            break;
         case "tag":
            this.discover.tag(value);
            break;
         case "sort":
            this.discover.sort(Integer.parseInt(value));
            break;
         case "search":
            this.query = value;
            this.library.scrollTo(0.0F);
            this.discover.grid.scrollTo(0.0F);
            break;
         case "scroll":
            this.grid().scrollTo(Float.parseFloat(value));
            break;
         case "sheetscroll":
            if (this.sheet != null) {
               this.sheet.scrollTo(Float.parseFloat(value));
            }
            break;
         case "drop":
            if (a.length >= 3 && a[0].matches("[0-9.]+") && a[1].matches("[0-9.]+")) {
               this.drop(List.of(Path.of(value.substring(a[0].length() + a[1].length() + 2))), Float.parseFloat(a[0]), Float.parseFloat(a[1]), t);
            } else {
               this.drop(List.of(Path.of(value)), 760.0F, 420.0F, t);
            }
            break;
         case "empty":
            ConfigMyConfig.clear();
            break;
         case "status":
            ConfigUnknown.checkStatus(true);
            ConfigHelper_L active = ConfigMyConfig.active();
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  "Configs: {} configs, in use {}, {} unsaved changes, server online {} (share codes {})",
                  new Object[]{ConfigMyConfig.mine().size(), active == null ? "none" : active.name, ConfigMyConfig.unsavedChanges(), ConfigUnknown.online(), ConfigUnknown.shareCodes()}
               );
            break;
         case "roundtrip":
            throw new IllegalArgumentException("Use the external configuration acceptance suite");
         case "stats":
            dev.purxiy.gfx.GfxPurxiyHUD.m stats = dev.purxiy.gfx.GfxPurxiyHUD.get().stats();
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER
               .info(
                  "Configs page: {} quads, {} batches, {} passes, {} ms on the CPU",
                  new Object[]{stats.quads, stats.batches, stats.passes, String.format(Locale.ROOT, "%.2f", stats.cpuMillis)}
               );
            break;
         default:
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Unknown configs dev action {}", what);
      }
   }

   private static float clamp01(float v) {
      return v < 0.0F ? 0.0F : Math.min(v, 1.0F);
   }

   private static float smooth(float t) {
      t = clamp01(t);
      return t * t * (3.0F - 2.0F * t);
   }
}
