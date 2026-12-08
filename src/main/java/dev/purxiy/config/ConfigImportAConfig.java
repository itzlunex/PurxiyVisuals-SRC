package dev.purxiy.config;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Consumer;
import net.minecraft.class_310;
import javax.annotation.Nullable;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

final class ConfigImportAConfig extends ConfigHelper_G {
   private static final float BOX = 56.0F;
   private static final float DIGIT_W = 44.0F;
   private static final float DIGIT_H = 50.0F;
   private static final float DIGIT_GAP = 8.0F;
   private static final float CARD = 62.0F;
   private final Consumer<ConfigImportAConfig.v> add;
   private final ConfigLike.c cancel = new ConfigLike.c();
   private final ConfigLike.c confirm = new ConfigLike.c();
   private final ConfigLike.c fromFile = new ConfigLike.c();
   private final ConfigLike.w clear = new ConfigLike.w();
   private final Object boxKey = new Object();
   private final dev.purxiy.core.asset.AssetHelper_O boxHover = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O shake = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 1400.0F, 14.0F);
   private final dev.purxiy.core.asset.AssetHelper_O readyShown = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final ConfigHelper_N.t look = new ConfigHelper_N.t();
   private final StringBuilder digits = new StringBuilder();
   private ConfigImportAConfig.PasteState pasted = ConfigImportAConfig.PasteState.NONE;
   private int pastedLength;
   private ConfigImportAConfig.m lookup = ConfigImportAConfig.m.IDLE;
   @Nullable
   private ConfigHelper_L ready;
   @Nullable
   private Path readyFile;
   private String readyFrom = "";
   private float boxX;
   private float boxY;
   private float boxW;
   private float typedAt = -10.0F;
   private float time;
   private boolean picking;

   ConfigImportAConfig(float[] origin, Consumer<ConfigImportAConfig.v> add) {
      super(origin);
      this.add = add;
      ConfigUnknown.checkStatus(false);
   }

   @Override
   float width() {
      return 480.0F;
   }

   @Override
   String title() {
      return "Import a config";
   }

   @Nullable
   @Override
   String subtitle() {
      return "Paste a config code someone shared with you, or type a 5-digit share code.";
   }

   @Override
   float bodyHeight(dev.purxiy.gfx.GfxAlphaDepth c, float w) {
      return 152.0F + (this.ready != null ? 84.0F : 0.0F);
   }

   @Override
   void body(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, boolean interactive) {
      this.time = f.time;
      this.pasteBox(f, c, x, y, w, interactive);
      float labelY = y + 56.0F + 26.0F;
      ConfigLike.label(c, "OR TYPE A SHARE CODE", x, labelY, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT);
      this.digits(c, x, labelY + 14.0F, f.time);
      float shown = this.readyShown.target(this.ready != null ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      if (this.ready != null && shown > 0.01F) {
         float top = labelY + 14.0F + 50.0F + 22.0F;
         c.pushAlpha(shown);
         c.push();
         c.translate(0.0F, (1.0F - shown) * 8.0F);
         this.card(f, c, this.ready, x, top, w, interactive);
         c.pop();
         c.popAlpha();
      } else {
         this.clear.shown = false;
      }
   }

   private void pasteBox(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, boolean interactive) {
      this.boxX = x;
      this.boxY = y;
      this.boxW = w;
      boolean hovered = interactive && f.hover(this.boxKey, x, y, w, 56.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
      float hv = this.boxHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      float sk = this.shake.update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
      c.push();
      c.translate(sk, 0.0F);
      float r = 16.0F;
      float cy = y + 28.0F;
      int tint = this.pasted == ConfigImportAConfig.PasteState.NOT_A_CONFIG ? -29785 : dev.purxiy.ui.theme.ThemePalette.MAGENTA;
      if (this.pasted == ConfigImportAConfig.PasteState.NONE) {
         c.roundRect(x, y, w, 56.0F, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.03F + 0.03F * hv));
         float march = dev.purxiy.core.asset.AssetMode.reduced() ? 0.0F : f.time * 8.0F * hv;
         ConfigLike.dashed(
            c,
            x + 0.5F,
            y + 0.5F,
            w - 1.0F,
            55.0F,
            r,
            6.0F,
            5.0F,
            1.2F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(-1, dev.purxiy.ui.theme.ThemePalette.PURPLE, hv), 0.22F + 0.22F * hv),
            march
         );
      } else {
         c.roundRect(x, y, w, 56.0F, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(tint, 0.08F + 0.04F * hv));
         c.roundRectOutline(x, y, w, 56.0F, r, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(tint, 0.45F + 0.2F * hv));
      }
      String icon = switch (this.pasted) {
         case NONE -> "clipboard-paste";
         case OK -> "check";
         case NOT_A_CONFIG -> "circle-alert";
      };
      float ix = x + 16.0F + 16.0F;
      c.circle(ix, cy, 16.0F, this.pasted == ConfigImportAConfig.PasteState.NONE ? dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.06F + 0.04F * hv) : dev.purxiy.gfx.GfxHelper_L.withAlpha(tint, 0.18F));
      c.icon(
         icon,
         ix,
         cy,
         15.0F,
         this.pasted == ConfigImportAConfig.PasteState.NONE
            ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv)
            : (this.pasted == ConfigImportAConfig.PasteState.OK ? dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297) : -29785)
      );

      String title = switch (this.pasted) {
         case NONE -> "Paste a config code";
         case OK -> "Config code pasted";
         case NOT_A_CONFIG -> "That isn't a Purxiy config code";
      };

      String line = switch (this.pasted) {
         case NONE -> "Click here or press Ctrl+V";
         case OK -> this.pastedLength + " letters  ·  click to paste another";
         case NOT_A_CONFIG -> "Copy one with Export in Purxiy, then paste it here";
      };
      float tx = ix + 16.0F + 14.0F;
      float tw = w - (tx - x) - 16.0F - 64.0F;
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, title, 13.0F, tw, 0.0F),
         tx,
         cy - 8.0F,
         13.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, line, 11.5F, tw, 0.0F),
         tx,
         cy + 10.0F,
         11.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      float kw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Ctrl V", 10.5F) + 12.0F;
      dev.purxiy.ui.canvas.CanvasNone.keyCap(
         c, "Ctrl V", x + w - 16.0F - Math.max(20.5F, kw), cy, 10.5F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT_2, hv)
      );
      c.pop();
   }

   private void digits(dev.purxiy.gfx.GfxAlphaDepth c, float x, float top, float time) {
      boolean available = ConfigUnknown.shareCodes() || ConfigUnknown.unknown();
      int n = this.digits.length();
      float cy = top + 25.0F;
      c.pushAlpha(!available && n <= 0 ? 0.55F : 1.0F);

      for (int i = 0; i < 5; i++) {
         float bx = x + (float)i * 52.0F;
         boolean next = i == n && this.lookup != ConfigImportAConfig.m.LOOKING;
         boolean filled = i < n;
         int line = this.lookup == ConfigImportAConfig.m.FOUND
            ? dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.6F)
            : (
               this.lookup != ConfigImportAConfig.m.MISSING && this.lookup != ConfigImportAConfig.m.OFFLINE
                  ? (next ? dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.6F) : (filled ? 822083583 : 486539263))
                  : dev.purxiy.gfx.GfxHelper_L.withAlpha(-29785, 0.55F)
            );
         c.roundRect(bx, top, 44.0F, 50.0F, 12.0F, filled ? 352321535 : 184549375);
         c.roundRectOutline(bx, top, 44.0F, 50.0F, 12.0F, 1.0F, line);
         if (filled) {
            c.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               String.valueOf(this.digits.charAt(i)),
               bx + 22.0F,
               cy,
               21.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         } else if (next) {
            float since = time - this.typedAt;
            float blink = !(since < 0.5F) && !dev.purxiy.core.asset.AssetMode.reduced() ? 0.5F + 0.5F * (float)Math.cos((double)((since - 0.5F) * 5.5F)) : 1.0F;
            c.roundRect(bx + 22.0F - 0.8F, cy - 10.0F, 1.6F, 20.0F, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, Math.max(0.0F, blink)));
         }
      }

      c.popAlpha();
      float sx = x + 220.0F + 32.0F + 18.0F;
      int color = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
      String say;
      switch (this.lookup) {
         case LOOKING:
            for (int ix = 0; ix < 3; ix++) {
               float phase = dev.purxiy.core.asset.AssetMode.reduced() ? 0.5F : (float)(0.5 + 0.5 * Math.sin((double)(time * 4.2F - (float)ix * 0.9F)));
               c.circle(sx + 4.0F + (float)(ix * 11), cy, 2.6F + 0.8F * phase, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297), 0.25F + 0.6F * phase));
            }

            c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Looking it up", sx + 36.0F, cy, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            return;
         case FOUND:
            say = "Found it";
            color = dev.purxiy.ui.theme.ThemeUniforms.tint(-1783297);
            break;
         case MISSING:
            say = "No config has this code";
            color = -29785;
            break;
         case OFFLINE:
            say = "Can't reach the Purxiy server";
            color = -29785;
            break;
         default:
            say = available ? "Made with Export → Share code" : "Comes with the Purxiy server";
      }

      if (this.lookup == ConfigImportAConfig.m.FOUND) {
         c.icon("check", sx + 6.0F, cy, 13.0F, color);
         sx += 18.0F;
      }

      float room = this.boxX + this.boxW - sx;
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, say, 11.5F, room, 0.0F),
         sx,
         cy,
         11.5F,
         color,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private void card(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, ConfigHelper_L e, float x, float y, float w, boolean interactive) {
      c.rect(x, y - 11.0F, w, 1.0F, 318767103);
      float top = y + 11.0F;
      c.roundRect(x, top, w, 62.0F, 16.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(e.accent(), 0.08F));
      c.roundRectOutline(x, top, w, 62.0F, 16.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(e.accent(), -1, 0.25F), 0.4F));
      float size = 46.0F;
      float tx = x + 8.0F;
      c.pushClip(tx, top + 8.0F, size, size, 12.0F);
      this.look.time = f.time;
      this.look.fill = true;
      this.look.hover = 0.4F;
      this.look.starScale = 0.7F;
      ConfigHelper_N.draw(c, e, tx, top + 8.0F, size, size, this.look);
      c.popClip();
      c.roundRectOutline(tx, top + 8.0F, size, size, 12.0F, 1.0F, 587202559);
      float nx = tx + size + 14.0F;
      float cy = top + 31.0F;
      float nw = w - (nx - x) - 46.0F;
      dev.purxiy.core.i18n.I18n.pause();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, e.name, 14.0F, nw, 0.0F),
         nx,
         cy - 9.0F,
         14.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      dev.purxiy.core.i18n.I18n.resume();
      String meta = dev.purxiy.core.i18n.I18n.tr(ConfigLike.modules(e.moduleCount())) + "  ·  " + dev.purxiy.core.i18n.I18n.tr("by") + " " + e.author + "  ·  " + this.readyFrom;
      dev.purxiy.core.i18n.I18n.pause();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.REGULAR, meta, 11.5F, nw, 0.0F),
         nx,
         cy + 10.0F,
         11.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      dev.purxiy.core.i18n.I18n.resume();
      this.clear.render(f, x + w - 12.0F - 13.0F, cy, 26.0F, "x", false, 0, 1.0F, interactive);
   }

   @Override
   void footer(dev.purxiy.ui.canvas.UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float left, float right, float cy, boolean interactive) {
      this.fromFile.render(f, left - 10.0F, cy, 34.0F, "file-up", "From a file", ConfigLike.i.TEXT, interactive && !this.picking);
      float aw = ConfigLike.c.width(c, "plus", "Add to library", 34.0F);
      if (this.ready != null) {
         this.confirm.render(f, right - aw, cy, 34.0F, "plus", "Add to library", ConfigLike.i.PRIMARY, interactive);
      } else {
         ConfigHelper_G.disabled(f, this.confirm, right - aw, cy, 34.0F, "plus", "Add to library");
      }

      float cw = ConfigLike.c.width(c, null, "Cancel", 34.0F);
      this.cancel.render(f, right - aw - 8.0F - cw, cy, 34.0F, null, "Cancel", ConfigLike.i.TEXT, interactive);
   }

   void paste() {
      String text = ConfigMyConfig.clipboard();
      String code = ConfigTags.code(text);
      if (code != null) {
         this.digits.setLength(0);
         this.digits.append(code);
         this.typedAt = this.time;
         this.lookUp();
      } else {
         ConfigHelper_L entry = ConfigMyConfig.read(text);
         if (entry == null) {
            this.pasted = ConfigImportAConfig.PasteState.NOT_A_CONFIG;
            this.shake.snap(0.0F).impulse(-260.0F);
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
            if (this.readyFile == null && this.lookup != ConfigImportAConfig.m.FOUND) {
               this.ready = null;
            }
         } else {
            this.pasted = ConfigImportAConfig.PasteState.OK;
            this.pastedLength = text.strip().length();
            this.offer(entry, null, dev.purxiy.core.i18n.I18n.tr("pasted"));
            this.digits.setLength(0);
            this.lookup = ConfigImportAConfig.m.IDLE;
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
         }
      }
   }

   private void offer(ConfigHelper_L entry, @Nullable Path file, String from) {
      this.ready = entry;
      this.readyFile = file;
      this.readyFrom = from;
      this.readyShown.snap(0.0F);
   }

   private void lookUp() {
      String code = this.digits.toString();
      this.lookup = ConfigImportAConfig.m.LOOKING;
      ConfigTags.fetch(code, (entry, problem) -> {
         if (!this.closing() && code.contentEquals(this.digits)) {
            if (entry == null) {
               this.lookup = "offline".equals(problem) ? ConfigImportAConfig.m.OFFLINE : ConfigImportAConfig.m.MISSING;
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
            } else {
               this.lookup = ConfigImportAConfig.m.FOUND;
               this.pasted = ConfigImportAConfig.PasteState.NONE;
               this.offer(entry, null, dev.purxiy.core.i18n.I18n.tr("share code") + " " + code);
               dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
            }
         }
      });
   }

   private void typeDigit(char digit) {
      if (this.digits.length() < 5 && this.lookup != ConfigImportAConfig.m.LOOKING) {
         this.digits.append(digit);
         this.typedAt = this.time;
         this.lookup = ConfigImportAConfig.m.IDLE;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TYPE);
         if (this.digits.length() == 5) {
            this.lookUp();
         }
      } else {
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      }
   }

   private void backspace() {
      if (!this.digits.isEmpty()) {
         this.digits.setLength(this.digits.length() - 1);
         this.typedAt = this.time;
         if (this.lookup == ConfigImportAConfig.m.FOUND && this.ready != null && this.readyFile == null && this.pasted == ConfigImportAConfig.PasteState.NONE) {
            this.ready = null;
         }

         this.lookup = ConfigImportAConfig.m.IDLE;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TYPE, 0.9F);
      }
   }

   private void chooseFile() {
      if (!this.picking) {
         this.picking = true;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
         Thread thread = new Thread(
            () -> {
               String picked = null;

               try {
                  MemoryStack stack = MemoryStack.stackPush();

                  try {
                     PointerBuffer filters = stack.mallocPointer(2);
                     filters.put(stack.UTF8("*.json"));
                     filters.put(stack.UTF8("*.txt"));
                     filters.flip();
                     Path folder = ConfigMyConfig.folder();
                     String start = Files.isDirectory(folder) ? folder + File.separator : "";
                     picked = TinyFileDialogs.tinyfd_openFileDialog(
                        dev.purxiy.core.i18n.I18n.tr("Import a config"), start, filters, dev.purxiy.core.i18n.I18n.tr("Purxiy configs (JSON)"), false
                     );
                  } catch (Throwable var7) {
                     if (stack != null) {
                        try {
                           stack.close();
                        } catch (Throwable var6) {
                           var7.addSuppressed(var6);
                        }
                     }

                     throw var7;
                  }

                  if (stack != null) {
                     stack.close();
                  }
               } catch (Throwable var8) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not open the file picker", var8);
               }

               String chosen = picked;
               class_310.method_1551().execute(() -> {
                  this.picking = false;
                  if (chosen != null && !chosen.isBlank() && !this.closing()) {
                     this.file(Path.of(chosen));
                  }
               });
            },
            "Purxiy Config Picker"
         );
         thread.setDaemon(true);
         thread.start();
      }
   }

   void file(Path path) {
      try {
         if (Files.size(path) > 8388608L) {
            throw new IllegalArgumentException("too large");
         }

         String text = Files.readString(path, StandardCharsets.UTF_8);
         ConfigHelper_L entry = ConfigMyConfig.read(text);
         if (entry != null) {
            this.offer(entry, path, path.getFileName().toString());
            this.pasted = ConfigImportAConfig.PasteState.NONE;
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
            return;
         }
      } catch (Exception var4) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Could not read config file {}: {}", path, var4.toString());
      }

      this.pasted = ConfigImportAConfig.PasteState.NOT_A_CONFIG;
      this.shake.snap(0.0F).impulse(-260.0F);
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
   }

   @Override
   boolean press(float mx, float my) {
      if (this.clear.hit(mx, my)) {
         this.clear.press();
         this.ready = null;
         this.readyFile = null;
         this.pasted = ConfigImportAConfig.PasteState.NONE;
         this.digits.setLength(0);
         this.lookup = ConfigImportAConfig.m.IDLE;
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TOGGLE_OFF);
         return true;
      } else if (mx >= this.boxX && mx <= this.boxX + this.boxW && my >= this.boxY && my <= this.boxY + 56.0F) {
         this.paste();
         return true;
      } else if (this.fromFile.hit(mx, my)) {
         this.fromFile.press();
         this.chooseFile();
         return true;
      } else if (this.cancel.hit(mx, my)) {
         this.close();
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
         return true;
      } else if (this.confirm.hit(mx, my)) {
         this.confirm.press();
         this.submit();
         return true;
      } else {
         return false;
      }
   }

   @Override
   void submit() {
      ConfigHelper_L entry = this.ready;
      if (entry != null && !this.closing()) {
         this.close();
         this.add.accept(new ConfigImportAConfig.v(entry, this.readyFile));
      } else {
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      }
   }

   @Override
   boolean key(int key, boolean control) {
      if (control && key == 86) {
         this.paste();
         return true;
      } else if (key == 259) {
         this.backspace();
         return true;
      } else {
         return false;
      }
   }

   @Override
   void typed(int codepoint) {
      if (codepoint >= 48 && codepoint <= 57) {
         this.typeDigit((char)codepoint);
      }
   }

   void dev(String value) {
      if (ConfigTags.code(value) != null) {
         this.digits.setLength(0);

         for (char ch : value.strip().toCharArray()) {
            this.typeDigit(ch);
         }
      } else {
         ConfigMyConfig.dryClipboard(value);
         this.paste();
      }
   }

   private static enum m {
      IDLE,
      LOOKING,
      FOUND,
      MISSING,
      OFFLINE;
   }

   static record v(ConfigHelper_L entry, @Nullable Path file) {
   }

   private static enum PasteState {
      NONE,
      OK,
      NOT_A_CONFIG;
   }
}
