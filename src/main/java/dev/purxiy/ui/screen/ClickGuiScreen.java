package dev.purxiy.ui.screen;

import dev.purxiy.core.asset.AssetHelper_O;
import dev.purxiy.core.module.ModuleCategory;
import dev.purxiy.core.module.ModuleRegistry;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.stats.StatsOverview;
import dev.purxiy.gfx.texture.TextureTexture;
import dev.purxiy.config.ConfigLibrary2;
import dev.purxiy.core.sound.SoundHelper_V;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.class_11876;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import javax.annotation.Nullable;

public final class ClickGuiScreen extends class_437 {
   @Nullable
   private static TextureTexture mark;
   @Nullable
   private static TextureTexture wordmark;
   @Nullable
   private final class_437 parent;
   private final UiCanvas frame = new UiCanvas();
   private final ScreenHelper_I backdrop = new ScreenHelper_I();
   private final ScreenHelper_A orbit;
   private final ScreenEditLayout grid = new ScreenEditLayout();
   private final ScreenSearch search = new ScreenSearch();
   private final StatsOverview profile = new StatsOverview();
   private final ConfigLibrary2 configs = new ConfigLibrary2();
   @Nullable
   private ScreenEnabled panel;
   private final AssetHelper_O menu = new AssetHelper_O(0.0F, 150.0F, 24.0F);
   private final AssetHelper_O view = new AssetHelper_O(0.0F, 140.0F, 23.5F);
   private final AssetHelper_O searchButtonHover = AssetHelper_O.smooth(0.0F);
   private final Object searchButtonKey = new Object();
   private ModuleCategory category;
   private boolean closing;
   private boolean pointerDown;
   private float wheel;
   @Nullable
   private Object lastHover;
   private float appliedScale = -1.0F;
   private final AssetHelper_O scale = AssetHelper_O.smooth(1.0F);
   @Nullable
   private SettingGroup pendingPanel;
   @Nullable
   private ModuleCategory pendingOpen;
   private float searchX;
   private float searchY;
   private float searchW;
   private float searchH;
   private boolean pendingStudio;
   private AutoCloseable rendererLease;
   private boolean studioPressed;
   private float devMouseX = Float.NaN;
   private float devMouseY = Float.NaN;
   private int lastButton;

   public ClickGuiScreen(@Nullable class_437 parent) {
      super(class_2561.method_43470("Purxiy"));
      this.parent = parent;
      if (mark == null) {
         mark = TextureTexture.load("textures/brand/mark.png");
         wordmark = TextureTexture.load("textures/brand/wordmark.png");
      }

      this.category = ModuleRegistry.shown(dev.purxiy.core.math.MathHelper_L.lastCategory) ? dev.purxiy.core.math.MathHelper_L.lastCategory : ModuleCategory.RENDER;
      this.orbit = new ScreenHelper_A(this.category, mark, wordmark);
      this.menu.target(1.0F);
   }

   public ClickGuiScreen(@Nullable class_437 parent, SettingGroup module) {
      this(parent);
      module = Objects.requireNonNull(ModuleRegistry.byId(module.id()));
      this.category = module.category();
      dev.purxiy.core.math.MathHelper_L.lastCategory = this.category;
      this.orbit.snapTo(this.category);
      this.view.snap(1.0F);
      this.grid.show(this.category, dev.purxiy.gfx.GfxPurxiyHUD.get().time(), 0, 0.0F);
      this.showProfile(this.category, 0, 0.0F);
      this.pendingPanel = module;
   }

   public static ClickGuiScreen studio(@Nullable class_437 parent, SettingGroup module) {
      ClickGuiScreen screen = new ClickGuiScreen(parent, module);
      screen.pendingStudio = true;
      return screen;
   }

   protected void method_25426() {
      if (this.rendererLease == null) {
         try {
            this.rendererLease = dev.purxiy.loader.fabric.bridge.RenderBridge.acquire("menu-screen");
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.OPEN);
         } catch (Exception var2) {
            throw new IllegalStateException(var2);
         }
      }
   }

   public boolean method_25421() {
      ScreenListener_T studio = this.panel != null ? this.panel.studio() : null;
      return dev.purxiy.loader.fabric.bridge.RenderBridge.interfaceLook().pause() && (studio == null || !studio.keepsWorldRunning());
   }

   public void method_25420(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      if (this.field_22787.field_1687 == null) {
         this.method_57728(graphics, partialTick);
      }
   }

   public void method_25432() {
      if (this.panel != null) {
         this.panel.closeStudio();
      }

      dev.purxiy.core.math.MathHelper_L.save();
      if (this.rendererLease != null) {
         try {
            this.rendererLease.close();
         } catch (Exception var2) {
         }

         this.rendererLease = null;
      }
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      dev.purxiy.gfx.GfxPurxiyHUD renderer = dev.purxiy.gfx.GfxPurxiyHUD.get();
      float dt = renderer.delta();
      if (this.appliedScale < 0.0F) {
         this.scale.snap(dev.purxiy.loader.fabric.bridge.RenderBridge.interfaceLook().scale());
      }

      if (!this.pointerDown) {
         this.scale.target(dev.purxiy.loader.fabric.bridge.RenderBridge.interfaceLook().scale());
      }

      this.appliedScale = this.scale.update(dev.purxiy.core.asset.AssetMode.MENU.dt(dt));
      renderer.setUserScale(this.appliedScale);
      dev.purxiy.gfx.GfxAlphaDepth c = renderer.canvas();
      float t = renderer.time();
      float mx = Float.isNaN(this.devMouseX) ? renderer.mouseX() : this.devMouseX;
      float my = Float.isNaN(this.devMouseY) ? renderer.mouseY() : this.devMouseY;
      UiCanvas f = this.frame;
      f.begin(c, t, dt, mx, my, this.pointerDown);
      float m = this.menu.update(dev.purxiy.core.asset.AssetMode.MENU.dt(dt));
      float v = this.view.update(dev.purxiy.core.asset.AssetMode.MENU.dt(dt));
      if (this.closing && m < 0.02F) {
         this.field_22787.method_1507(this.parent);
      } else {
         float open = clamp01(m);
         float vc = clamp01(v);
         if (this.pendingOpen != null && this.orbit.settled()) {
            this.openCategory(this.pendingOpen);
         }

         if (this.pendingPanel != null && vc > 0.9F) {
            ScreenChevronRight card = this.grid.card(this.pendingPanel);
            if (card != null && card.w > 0.0F) {
               this.openPanel(card);
               this.pendingPanel = null;
            } else if (card == null) {
               this.pendingPanel = null;
            }
         }

         if (this.pendingStudio && this.panel != null && this.panel.progress() > 0.85F) {
            this.pendingStudio = false;
            this.panel.openStudio();
         }

         float studio = this.panel != null ? this.panel.docked() : 0.0F;
         this.backdrop.render(f, open * (1.0F - studio));
         c.captureBackdrop();
         boolean overlay = this.panel != null || this.search.visible();
         boolean locked = !dev.purxiy.loader.fabric.FabricProfile.allowed();
         f.mask(overlay || this.closing || this.configs.modal() || locked);
         if (studio < 0.999F) {
            c.pushAlpha(1.0F - studio);
            this.orbit.render(f, open, vc, this.category);
            this.grid.render(f, vc, open, this.view.target() < 0.5F);
            this.profile.render(f, vc, open, this.view.target() < 0.5F);
            this.configs.render(f, vc, open, this.view.target() < 0.5F);
            this.searchButton(f, c, open);
            this.orbit.renderTooltips(f, open, this.category);
            c.popAlpha();
         }

         this.configs.renderOverlay(f, open, this.search.visible() || this.closing || locked);
         if (this.panel != null) {
            ScreenListener_T docked = this.panel.studio();
            if (docked != null || studio > 0.001F) {
               ScreenListener_T shown = this.panel.module.studio();
               if (shown != null) {
                  f.mask(this.search.active() || this.closing || locked || this.panel.contains(f.mouseX, f.mouseY));
                  shown.render(f, studio, shown.dock().right() ? this.panel.left() : this.panel.right());
                  if (docked != null && docked.consumeCloseRequest()) {
                     this.panel.closeStudio();
                  }
               }
            }

            f.mask(this.search.active() || this.closing || locked);
            this.panel.render(f);
            if (this.panel.finished()) {
               this.grid.hide(null);
               this.panel = null;
            }
         }

         f.mask(this.closing || locked);
         this.search.render(f);
         f.mask(this.closing);
         Object hover = f.hoverTarget();
         if (hover != null && hover != this.lastHover && !this.orbit.dragging()) {
            SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.HOVER);
         }

         this.lastHover = hover;
         switch (f.cursor()) {
            case HAND:
               graphics.method_74037(class_11876.field_62455);
               break;
            case TEXT:
               graphics.method_74037(class_11876.field_62453);
               break;
            case MOVE:
               graphics.method_74037(class_11876.field_62458);
         }
      }
   }

   private void searchButton(UiCanvas f, dev.purxiy.gfx.GfxAlphaDepth c, float open) {
      float w = c.width();
      String label = "SrcedByLunex";
      float tw = c.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, label, 12.5F);
      this.searchH = 36.0F;
      this.searchW = 38.0F + tw + 10.0F + 24.0F + 8.0F;
      float margin = Math.max(32.0F, Math.min(72.0F, w * 0.045F));
      this.searchX = w - margin - this.searchW;
      this.searchY = 40.0F - this.searchH / 2.0F;
      boolean hovered = f.hover(this.searchButtonKey, this.searchX, this.searchY, this.searchW, this.searchH, UiCanvas.e.HAND);
      float hv = this.searchButtonHover.target(hovered ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(f.dt));
      c.pushAlpha(open);
      c.roundRect(this.searchX, this.searchY, this.searchW, this.searchH, this.searchH / 2.0F, dev.purxiy.gfx.GfxHelper_L.lerp(285212671, 486539263, hv));
      c.roundRectOutline(this.searchX, this.searchY, this.searchW, this.searchH, this.searchH / 2.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(452984831, 872415231, hv));
      float cy = this.searchY + this.searchH / 2.0F;
      c.icon("search", this.searchX + 14.0F + 8.0F, cy, 15.0F, dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv));
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         label,
         this.searchX + 14.0F + 16.0F + 8.0F,
         cy,
         12.5F,
         dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, hv),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      dev.purxiy.ui.canvas.CanvasNone.keyCap(c, "/", this.searchX + this.searchW - 8.0F - 24.0F, cy, 10.0F, dev.purxiy.ui.theme.ThemePalette.TEXT_3);
      c.popAlpha();
   }

   private float now() {
      return dev.purxiy.gfx.GfxPurxiyHUD.get().time();
   }

   private boolean inCategory() {
      return this.view.target() > 0.5F;
   }

   private void openCategory(ModuleCategory category) {
      if (this.inCategory() || this.orbit.front() == category && this.orbit.settled()) {
         this.pendingOpen = null;
         this.category = category;
         dev.purxiy.core.math.MathHelper_L.lastCategory = category;
         this.orbit.focus(category);
         this.view.target(1.0F);
         this.grid.show(category, this.now(), 0, 0.2F);
         this.showProfile(category, 0, 0.2F);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.SELECT);
      } else {
         this.orbit.focus(category);
         this.pendingOpen = category;
      }
   }

   private void switchCategory(ModuleCategory category) {
      if (category != this.category) {
         int direction = Integer.signum(category.ordinal() - this.category.ordinal());
         this.category = category;
         dev.purxiy.core.math.MathHelper_L.lastCategory = category;
         this.orbit.focus(category);
         this.grid.show(category, this.now(), direction, 0.04F);
         this.showProfile(category, direction, 0.04F);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.TAB);
      }
   }

   private void backToOrbit() {
      if (this.inCategory()) {
         this.view.target(0.0F);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.COLLAPSE);
      }
   }

   private void openPanel(ScreenChevronRight card) {
      if (this.panel == null) {
         this.panel = new ScreenEnabled(card.module, card);
         this.grid.hide(card);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   private void showProfile(ModuleCategory category, int direction, float delay) {
      if (category == ModuleCategory.PROFILE) {
         this.profile.show(this.now(), direction, delay);
      } else {
         this.profile.hide(this.now(), direction);
      }

      if (category == ModuleCategory.CONFIGS) {
         this.configs.show(this.now(), direction, delay);
      } else {
         this.configs.hide(this.now(), direction);
      }
   }

   private void openProfileSettings() {
      if (this.panel == null) {
         float[] origin = this.profile.settingsOrigin();
         ScreenChevronRight card = new ScreenChevronRight(ModuleRegistry.PROFILE);
         card.x = origin[0];
         card.y = origin[1];
         card.w = origin[2];
         card.h = 112.0F;
         this.panel = new ScreenEnabled(ModuleRegistry.PROFILE, card);
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      }
   }

   private void openModule(SettingGroup module) {
      if (!this.inCategory() || this.category != module.category()) {
         if (this.inCategory()) {
            this.switchCategory(module.category());
         } else {
            this.openCategory(module.category());
         }
      }

      this.pendingPanel = module;
   }

   private void close() {
      if (!this.closing) {
         this.closing = true;
         this.menu.target(0.0F);
         this.search.hide();
         SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLOSE);
      }
   }

   private void handle(ScreenSearch.g result) {
      if (result.openSettings() != null) {
         this.openModule(result.openSettings());
      }
   }

   private float toCanvas(double gui) {
      return dev.purxiy.gfx.GfxPurxiyHUD.get().fromGui(gui);
   }

   public boolean creamyPreviewHovered() {
      return !this.closing
         && !this.search.active()
         && this.panel != null
         && this.panel.creamyPreviewAt(dev.purxiy.gfx.GfxPurxiyHUD.get().mouseX(), dev.purxiy.gfx.GfxPurxiyHUD.get().mouseY());
   }

   public boolean method_25402(class_11909 event, boolean doubleClick) {
      return this.pointerPressed(this.toCanvas(event.comp_4798()), this.toCanvas(event.comp_4799()), event.method_74245());
   }

   public boolean method_25406(class_11909 event) {
      this.lastButton = event.method_74245();
      return this.pointerReleased(this.toCanvas(event.comp_4798()), this.toCanvas(event.comp_4799()));
   }

   public boolean method_25403(class_11909 event, double dx, double dy) {
      float mx = this.toCanvas(event.comp_4798());
      float my = this.toCanvas(event.comp_4799());
      if (!dev.purxiy.loader.fabric.FabricProfile.allowed()) {
         return true;
      } else {
         this.orbit.mouseDrag(mx);
         if (this.panel == null) {
            this.profile.mouseDrag(mx, my);
            this.configs.mouseDrag(mx, my);
         }

         if (this.panel != null) {
            this.panel.mouseDrag(mx, my);
            ScreenListener_T studio = this.panel.studio();
            if (studio != null && this.studioPressed) {
               studio.mouseDrag(mx, my);
            }
         }

         return true;
      }
   }

   private boolean pointerPressed(float mx, float my, int button) {
      this.pointerDown = true;
      if (this.closing) {
         return true;
      } else if (!dev.purxiy.loader.fabric.FabricProfile.allowed()) {
         return true;
      } else if (this.search.active()) {
         this.handle(this.search.mouseDown(mx, my, button));
         return true;
      } else if (this.panel != null) {
         if (!this.panel.closing()) {
            ScreenListener_T studio = this.panel.studio();
            if (studio != null && !this.panel.contains(mx, my)) {
               this.studioPressed = studio.mouseDown(mx, my, button);
            } else {
               this.panel.mouseDown(mx, my, button);
            }
         }

         return true;
      } else if (this.inCategory() && this.category == ModuleCategory.CONFIGS && this.configs.modal()) {
         this.configs.mouseDown(mx, my, button, this.now());
         return true;
      } else if (mx >= this.searchX && mx <= this.searchX + this.searchW && my >= this.searchY && my <= this.searchY + this.searchH) {
         this.search.show(this.now());
         return true;
      } else {
         ScreenHelper_A.u hit = this.orbit.mouseDown(mx, my);
         if (this.inCategory()) {
            switch (hit) {
               case TAB:
                  this.switchCategory(this.orbit.hitCategory());
                  break;
               case HOME:
                  this.backToOrbit();
                  break;
               default:
                  if (this.category == ModuleCategory.CONFIGS) {
                     this.configs.mouseDown(mx, my, button, this.now());
                     return true;
                  }

                  if (this.category == ModuleCategory.PROFILE) {
                     StatsOverview.k page = this.profile.mouseDown(mx, my, button, this.now());
                     if (page == StatsOverview.k.SETTINGS) {
                        this.openProfileSettings();
                     }

                     if (page != StatsOverview.k.NONE) {
                        return true;
                     }
                  }

                  ScreenEditLayout.d action = this.grid.mouseDown(mx, my, button);
                  if (action == ScreenEditLayout.d.OPEN_PANEL && this.grid.target() != null) {
                     this.openPanel(this.grid.target());
                  } else if (action == ScreenEditLayout.d.EDIT_HUD) {
                     SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
                     this.field_22787.method_1507(new dev.purxiy.hud.HudEditorScreen(this));
                  }
            }
         } else {
            switch (hit) {
               case OPEN_FRONT:
                  this.openCategory(this.orbit.front());
                  break;
               case FOCUS:
                  this.orbit.focus(this.orbit.hitCategory());
                  SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLICK);
            }
         }

         return true;
      }
   }

   private boolean pointerReleased(float mx, float my) {
      this.pointerDown = false;
      this.orbit.mouseUp();
      if (!dev.purxiy.loader.fabric.FabricProfile.allowed()) {
         return true;
      } else {
         if (this.panel != null) {
            ScreenListener_T studio = this.panel.studio();
            if (studio != null && this.studioPressed) {
               studio.mouseUp(mx, my, this.lastButton);
            }

            this.studioPressed = false;
            this.panel.mouseUp();
         } else if (!this.closing) {
            this.grid.mouseUp(mx, my, this.now());
            this.configs.mouseUp(mx, my, this.now());
         }

         this.profile.mouseUp(mx, my, this.now());
         return true;
      }
   }

   public boolean method_25401(double x, double y, double scrollX, double scrollY) {
      if (!this.closing && !this.search.active() && dev.purxiy.loader.fabric.FabricProfile.allowed()) {
         if (this.panel == null) {
            if (this.inCategory()) {
               if (this.category == ModuleCategory.PROFILE) {
                  this.profile.scroll(scrollY);
               } else if (this.category == ModuleCategory.CONFIGS) {
                  this.configs.scroll(this.toCanvas(x), this.toCanvas(y), scrollY);
               } else {
                  this.grid.scroll(scrollY);
               }

               return true;
            } else {
               this.wheel += (float)scrollY;

               while (Math.abs(this.wheel) >= 1.0F) {
                  int step = this.wheel > 0.0F ? -1 : 1;
                  this.orbit.rotate(step);
                  this.wheel += (float)step;
               }

               return true;
            }
         } else {
            ScreenListener_T studio = this.panel.studio();
            float mx = this.toCanvas(x);
            float my = this.toCanvas(y);
            if (studio == null || this.panel.contains(mx, my) || !studio.scroll(mx, my, scrollY)) {
               this.panel.scroll(scrollY);
            }

            return true;
         }
      } else {
         return true;
      }
   }

   public boolean method_25404(class_11908 event) {
      int key = event.comp_4795();
      if (this.closing) {
         return true;
      } else if (!dev.purxiy.loader.fabric.FabricProfile.allowed()) {
         if (key == 256 || dev.purxiy.loader.fabric.FabricMenu.menuMatches(event)) {
            this.close();
         }

         return true;
      } else if (this.search.active()) {
         this.handle(this.search.keyPressed(key, event.method_74239(), event.method_74240(), this.now()));
         return true;
      } else if (this.panel == null) {
         if (this.inCategory() && this.category == ModuleCategory.CONFIGS && this.configs.keyPressed(key, event.method_74240(), event.method_74239(), this.now())) {
            return true;
         } else if (this.inCategory() && this.category == ModuleCategory.PROFILE && this.profile.keyPressed(key, event.method_74240(), event.method_74239(), this.now())) {
            return true;
         } else if (dev.purxiy.loader.fabric.FabricMenu.menuMatches(event)) {
            this.close();
            return true;
         } else {
            switch (key) {
               case 32:
               case 257:
               case 335:
                  if (!this.inCategory()) {
                     this.openCategory(this.orbit.front());
                  }
                  break;
               case 70:
                  if (event.method_74240()) {
                     this.search.show(this.now());
                  }
                  break;
               case 256:
                  if (this.inCategory()) {
                     this.backToOrbit();
                  } else {
                     this.close();
                  }
                  break;
               case 262:
                  if (this.inCategory()) {
                     this.switchCategory(ScreenHelper_A.next(this.category, 1));
                  } else {
                     this.orbit.rotate(1);
                  }
                  break;
               case 263:
                  if (this.inCategory()) {
                     this.switchCategory(ScreenHelper_A.next(this.category, -1));
                  } else {
                     this.orbit.rotate(-1);
                  }
            }

            return true;
         }
      } else {
         ScreenListener_T studio = this.panel.studio();
         if (studio == null || !studio.keyPressed(key)) {
            this.panel.keyPressed(key);
         }

         return true;
      }
   }

   public boolean method_25400(class_11905 event) {
      int cp = event.comp_4793();
      if (!dev.purxiy.loader.fabric.FabricProfile.allowed()) {
         return true;
      } else if (!this.closing && this.panel == null) {
         if (!this.search.active() && this.inCategory() && this.category == ModuleCategory.CONFIGS && this.configs.charTyped(cp, this.now())) {
            return true;
         } else if (!this.search.active() && this.inCategory() && this.category == ModuleCategory.PROFILE && this.profile.charTyped(cp, this.now())) {
            return true;
         } else {
            if (!this.search.active()) {
               if (Character.isWhitespace(cp) || Character.isISOControl(cp)) {
                  return true;
               }

               this.search.show(this.now());
               if (cp == 47) {
                  return true;
               }
            }

            this.handle(this.search.charTyped(cp, this.now()));
            return true;
         }
      } else {
         if (!this.closing && this.panel != null) {
            this.panel.charTyped(cp);
         }

         return true;
      }
   }

   public void method_29638(List<Path> paths) {
      if (!this.closing && this.panel == null && dev.purxiy.loader.fabric.FabricProfile.allowed()) {
         this.search.hide();
         if (!this.inCategory()) {
            this.openCategory(ModuleCategory.CONFIGS);
         } else if (this.category != ModuleCategory.CONFIGS) {
            this.switchCategory(ModuleCategory.CONFIGS);
         }

         dev.purxiy.gfx.GfxPurxiyHUD renderer = dev.purxiy.gfx.GfxPurxiyHUD.get();
         this.configs.drop(paths, renderer.mouseX(), renderer.mouseY(), this.now());
      }
   }

   public void devAction(String action, String argument) {
      switch (action) {
         case "rotate":
            this.orbit.rotate(Integer.parseInt(argument));
            break;
         case "open":
            this.openCategory(this.orbit.front());
            break;
         case "category":
            this.openCategory(ModuleCategory.valueOf(argument.toUpperCase(Locale.ROOT)));
            break;
         case "tab":
            this.switchCategory(ModuleCategory.valueOf(argument.toUpperCase(Locale.ROOT)));
            break;
         case "panel":
            SettingGroup mx = ModuleRegistry.byId(argument);
            if (mx != null) {
               this.openModule(mx);
            }
            break;
         case "back":
            this.backToOrbit();
            break;
         case "closepanel":
            if (this.panel != null) {
               this.panel.close();
            }
            break;
         case "toggle":
            SettingGroup m = ModuleRegistry.byId(argument);
            if (m != null) {
               m.toggle();
            }
            break;
         case "scroll":
            if (this.panel != null) {
               this.panel.scroll(Double.parseDouble(argument));
            }
            break;
         case "search":
            this.search.show(this.now());
            argument.codePoints().forEach(cp -> this.search.charTyped(cp, this.now()));
            break;
         case "move": {
            String[] xy = argument.split(";");
            this.devMouseX = Float.parseFloat(xy[0]);
            this.devMouseY = Float.parseFloat(xy[1]);
            break;
         }
         case "click": {
            String[] xy = argument.split(";");
            float x = Float.parseFloat(xy[0]);
            float y = Float.parseFloat(xy[1]);
            this.devMouseX = x;
            this.devMouseY = y;
            this.pointerPressed(x, y, 0);
            this.pointerReleased(x, y);
            break;
         }
         case "edithud":
            this.field_22787.method_1507(new dev.purxiy.hud.HudEditorScreen(this));
            break;
         case "close":
            this.close();
            break;
         default:
            throw new IllegalArgumentException("Unknown menu action");
      }
   }

   private static float clamp01(float v) {
      return v < 0.0F ? 0.0F : Math.min(v, 1.0F);
   }
}
