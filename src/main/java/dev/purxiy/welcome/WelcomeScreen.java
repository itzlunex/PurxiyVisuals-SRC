package dev.purxiy.welcome;

import dev.purxiy.core.math.MathHelper_L;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import dev.purxiy.gfx.texture.TextureTexture;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_11876;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import javax.annotation.Nullable;

public final class WelcomeScreen extends class_437 {
   private static final float COLUMN = 600.0F;
   private static final float NAV = 46.0F;
   @Nullable
   private static TextureTexture mark;
   @Nullable
   private static TextureTexture wordmark;
   @Nullable
   private final class_437 parent;
   private AutoCloseable rendererLease;
   private final boolean photoOnly;
   private final List<WelcomeContinue> steps = new ArrayList<>();
   @Nullable
   private final WelcomeEnglish language;
   private final UiCanvas frame = new UiCanvas();
   private final WelcomeHelper_Q backdrop = new WelcomeHelper_Q();
   private final dev.purxiy.core.asset.AssetHelper_O open = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 150.0F, 24.0F);
   private final dev.purxiy.core.asset.AssetHelper_O progress = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O chrome = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   private final dev.purxiy.core.asset.AssetHelper_O scale;
   private final dev.purxiy.core.asset.AssetHelper_O[] dots;
   private final WelcomeArrowLeft back = new WelcomeArrowLeft();
   private final WelcomeArrowLeft next = new WelcomeArrowLeft();
   private final WelcomeArrowLeft skip = new WelcomeArrowLeft();
   private int index;
   @Nullable
   private WelcomeContinue leaving;
   private int direction = 1;
   private float leftAt = -100.0F;
   private float languageAt = -100.0F;
   private boolean closing;
   @Nullable
   private Runnable after;
   private boolean pointerDown;
   private boolean started;
   @Nullable
   private Object lastHover;
   private float devMouseX = Float.NaN;
   private float devMouseY = Float.NaN;

   protected void method_25426() {
      if (this.rendererLease == null) {
         this.rendererLease = dev.purxiy.loader.fabric.bridge.RenderBridge.acquire("welcome");
      }
   }

   public WelcomeScreen(@Nullable class_437 parent) {
      this(parent, false);
   }

   private WelcomeScreen(@Nullable class_437 parent, boolean photoOnly) {
      super(class_2561.method_43470("Welcome to Purxiy"));
      this.parent = parent;
      this.photoOnly = photoOnly;
      if (photoOnly) {
         this.language = null;
         this.steps.add(new WelcomeOpenYourPhotoFolder(this, true));
      } else {
         this.language = new WelcomeEnglish(this);
         this.steps.add(new WelcomeWelcome(this));
         this.steps.add(this.language);
         this.steps.add(new WelcomeYourName(this));
         this.steps.add(new WelcomeOpenYourPhotoFolder(this, false));
         this.steps.add(new WelcomeSmall(this));
         this.steps.add(new WelcomeTheEssentials(this));
         this.steps.add(new WelcomePress(this, parent instanceof dev.purxiy.ui.screen.ClickGuiScreen));
      }

      this.dots = new dev.purxiy.core.asset.AssetHelper_O[Math.max(0, this.steps.size() - 2)];

      for (int i = 0; i < this.dots.length; i++) {
         this.dots[i] = dev.purxiy.core.asset.AssetHelper_O.snappy(0.0F);
      }

      this.open.target(1.0F);
      this.scale = dev.purxiy.core.asset.AssetHelper_O.smooth(dev.purxiy.core.module.ModuleRegistry.INTERFACE.scale.floatValue());
      if (mark == null) {
         mark = TextureTexture.load("textures/brand/mark.png");
         wordmark = TextureTexture.load("textures/brand/wordmark.png");
      }
   }

   public static WelcomeScreen photo(@Nullable class_437 parent) {
      return new WelcomeScreen(parent, true);
   }

   private WelcomeContinue current() {
      return this.steps.get(this.index);
   }

   public boolean method_25421() {
      return true;
   }

   public boolean method_25422() {
      return false;
   }

   public void method_25420(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      if (this.field_22787.field_1687 == null) {
         this.method_57728(graphics, partialTick);
      }
   }

   public void method_25432() {
      MathHelper_L.save();
      if (this.rendererLease != null) {
         try {
            this.rendererLease.close();
         } catch (Exception var2) {
         }

         this.rendererLease = null;
      }
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      GfxPurxiyHUD renderer = GfxPurxiyHUD.get();
      float dt = renderer.delta();
      renderer.setUserScale(this.scale.target(dev.purxiy.core.module.ModuleRegistry.INTERFACE.scale.floatValue()).update(dev.purxiy.core.asset.AssetMode.MENU.dt(dt)));
      GfxAlphaDepth c = renderer.canvas();
      float t = renderer.time();
      if (!this.started) {
         this.started = true;
         this.current().enter(t + 0.12F);
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.OPEN);
      }

      float mx = Float.isNaN(this.devMouseX) ? renderer.mouseX() : this.devMouseX;
      float my = Float.isNaN(this.devMouseY) ? renderer.mouseY() : this.devMouseY;
      UiCanvas f = this.frame;
      f.begin(c, t, dt, mx, my, this.pointerDown);
      float o = clamp01(this.open.update(dev.purxiy.core.asset.AssetMode.MENU.dt(dt)));
      if (this.closing && o < 0.02F) {
         Runnable action = this.after;
         this.after = null;
         if (action != null) {
            action.run();
         }
      } else {
         float target = this.photoOnly ? 0.6F : (float)this.index / (float)(this.steps.size() - 1);
         float p = this.progress.target(target).update(dev.purxiy.core.asset.AssetMode.MENU.dt(dt) * 0.45F);
         this.backdrop.render(f, o, p);
         c.captureBackdrop();
         f.mask(this.closing);
         c.pushAlpha(o);
         this.topBar(f, c, t);
         WelcomeContinue step = this.current();
         if (this.leaving != null) {
            float k = clamp01((t - this.leftAt) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.26F);
            if (k >= 1.0F) {
               this.leaving = null;
            } else {
               float e = dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(k);
               c.pushAlpha(1.0F - e);
               c.push();
               c.translate((float)(-this.direction * 44) * e, 0.0F);
               f.mask(true);
               this.drawStep(f, this.leaving, false);
               f.mask(this.closing);
               c.pop();
               c.popAlpha();
            }
         }

         float enter = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED.apply(clamp01((t - step.enteredAt) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.55F));
         c.push();
         c.translate(this.leaving == null && !(enter < 1.0F) ? 0.0F : (float)(this.direction * 44) * (1.0F - enter), 0.0F);
         this.drawStep(f, step, !this.closing && enter > 0.35F);
         c.pop();
         c.popAlpha();
         Object hover = f.hoverTarget();
         if (hover != null && hover != this.lastHover) {
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.HOVER);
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

   private void topBar(UiCanvas f, GfxAlphaDepth c, float t) {
      float w = c.width();
      float margin = margin(w);
      float y = 40.0F;
      float shown = this.chrome.target(this.current().full() ? 0.0F : 1.0F).update(dev.purxiy.core.asset.AssetMode.MENU.dt(f.dt));
      if (shown > 0.01F) {
         c.pushAlpha(shown);
         float mh = 24.0F;
         float mw = mh * mark.aspect();
         c.glowCircle(margin + mw / 2.0F, y, mh * 0.5F, mh * 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.16F));
         c.logo(mark, margin, y - mh / 2.0F, mw, mh, -1);
         float wh = 11.0F;
         float ww = wh * wordmark.aspect();
         c.image(wordmark, margin + mw + 12.0F, y - wh / 2.0F, ww, wh, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.9F));
         if (this.dots.length > 0) {
            float gap = 8.0F;
            float total = 0.0F;
            float[] widths = new float[this.dots.length];

            for (int i = 0; i < this.dots.length; i++) {
               widths[i] = 6.0F + 18.0F * this.dots[i].target(i + 1 == this.index ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(f.dt));
               total += widths[i] + (i > 0 ? gap : 0.0F);
            }

            float dx = w / 2.0F - total / 2.0F;

            for (int i = 0; i < this.dots.length; i++) {
               float a = this.dots[i].value();
               boolean done = i + 1 < this.index;
               int fill = done ? dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-3561729), 0.75F) : 788529151;
               c.roundRect(dx, y - 3.0F, widths[i], 6.0F, 3.0F, fill);
               if (a > 0.01F) {
                  c.pushAlpha(a);
                  c.glow(dx, y - 3.0F, widths[i], 6.0F, 3.0F, 10.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.4F));
                  c.roundRectGradient(dx, y - 3.0F, widths[i], 6.0F, 3.0F, 0.0F, ThemePalette.PURPLE, ThemePalette.PINK);
                  c.popAlpha();
               }

               dx += widths[i] + gap;
            }
         }

         c.popAlpha();
      }

      boolean last = this.index == this.steps.size() - 1 && !this.photoOnly;
      if (!last) {
         String label = this.photoOnly ? "Close" : "Skip setup";
         String icon = this.photoOnly ? "x" : null;
         float sw = WelcomeArrowLeft.width(c, label, icon, null, 34.0F);
         this.skip.render(f, w - margin - sw, y, 34.0F, label, icon, null, WelcomeArrowLeft.s.GHOST, true, !this.closing);
      }
   }

   private void drawStep(UiCanvas f, WelcomeContinue step, boolean interactive) {
      GfxAlphaDepth c = f.canvas;
      float w = c.width();
      float h = c.height();
      float t = f.time;
      if (step.full()) {
         step.render(f, 0.0F, 0.0F, w, interactive);
      } else {
         float margin = margin(w);
         float colW = Math.min(600.0F, w - margin * 2.0F);
         float colX = (w - colW) / 2.0F;
         float cx = w / 2.0F;
         float subW = Math.min(colW + 100.0F, w - margin * 2.0F);
         float subH = (float)(dev.purxiy.gfx.font.FontHelper_K.wrap(dev.purxiy.gfx.font.FontInterRegular.REGULAR, step.subtitle, 14.0F, subW, 0.0F).size() * 14) * 1.45F;
         float headerH = 76.0F + subH;
         float contentH = step.height(colW);
         float block = headerH + 34.0F + contentH + 40.0F + 46.0F;
         float top = Math.max(84.0F, (h - block) / 2.0F - 6.0F);
         top = Math.max(76.0F, Math.min(top, h * 0.86F - block));
         float swap = 0.25F + 0.75F * dev.purxiy.core.asset.AssetListener_U.SMOOTHSTEP.apply(clamp01((t - this.languageAt) / 0.4F));
         float e0 = step.in(t, 0);
         float e1 = step.in(t, 1);
         float e2 = step.in(t, 2);
         WelcomeHelper_T.eyebrow(c, step.eyebrow, cx, top + 6.0F + (1.0F - e0) * 8.0F, e0 * swap);
         c.pushAlpha(e1 * swap);
         c.text(dev.purxiy.gfx.font.FontInterRegular.BOLD, step.title(), cx, top + 42.0F + (1.0F - e1) * 10.0F, 30.0F, ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.CENTER, FontMode.MIDDLE, -0.012F);
         c.popAlpha();
         c.pushAlpha(e2 * swap);
         c.paragraph(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR, step.subtitle, cx - subW / 2.0F, top + 66.0F + (1.0F - e2) * 8.0F, 14.0F, subW, 1.45F, ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.CENTER
         );
         c.popAlpha();
         float contentY = top + headerH + 34.0F;
         step.render(f, colX, contentY, colW, interactive);
         float navY = contentY + contentH + 40.0F + 23.0F;
         float e = step.in(t, 6);
         c.pushAlpha(e);
         boolean live = interactive && e > 0.7F;
         if (this.index > 0 && !this.photoOnly) {
            this.back.render(f, colX, navY, 46.0F, "Back", "arrow-left", null, WelcomeArrowLeft.s.GHOST, true, live);
         }

         String label = step.nextLabel();
         float nw = WelcomeArrowLeft.width(c, label, null, "arrow-right", 46.0F);
         float nx = colX + colW - nw;
         this.next.render(f, nx, navY, 46.0F, label, null, "arrow-right", WelcomeArrowLeft.s.PRIMARY, step.ready(), live);
         float capW = Math.max(21.0F, c.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "Enter", 10.0F) + 12.0F);
         c.pushAlpha(0.8F);
         dev.purxiy.ui.canvas.CanvasNone.keyCap(c, "Enter", nx - 14.0F - capW, navY, 10.0F, ThemePalette.TEXT_3);
         c.popAlpha();
         c.popAlpha();
      }
   }

   private static float margin(float w) {
      return Math.max(32.0F, Math.min(72.0F, w * 0.045F));
   }

   boolean next() {
      if (this.closing) {
         return false;
      } else {
         WelcomeContinue step = this.current();
         if (!step.ready()) {
            dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
            return false;
         } else if (this.photoOnly) {
            this.leave();
            return true;
         } else if (this.index >= this.steps.size() - 1) {
            this.finish(false);
            return true;
         } else {
            this.go(this.index + 1, 1);
            return true;
         }
      }
   }

   private void back() {
      if (this.photoOnly) {
         this.leave();
      } else if (this.index > 0) {
         this.go(this.index - 1, -1);
      }
   }

   private void go(int to, int direction) {
      float t = GfxPurxiyHUD.get().time();
      WelcomeContinue from = this.current();
      from.leave();
      this.leaving = from;
      this.leftAt = t;
      this.direction = direction;
      this.index = Math.max(0, Math.min(this.steps.size() - 1, to));
      this.current().enter(t + 0.08F);
      dev.purxiy.core.sound.SoundHelper_V.play(direction > 0 ? dev.purxiy.core.sound.SoundMode.SELECT : dev.purxiy.core.sound.SoundMode.TAB);
   }

   void languageChanged() {
      this.languageAt = GfxPurxiyHUD.get().time();
   }

   void finish(boolean openMenu) {
      if (!this.closing) {
         this.current().leave();
         WelcomeController.markDone();
         MathHelper_L.save();
         String game = this.language != null ? this.language.gameLanguage() : null;
         class_310 mc = this.field_22787;
         class_437 back = this.parent;
         this.close(() -> {
            if (openMenu && !(back instanceof dev.purxiy.ui.screen.ClickGuiScreen)) {
               MathHelper_L.lastCategory = dev.purxiy.core.module.ModuleCategory.PROFILE;
               mc.method_1507(new dev.purxiy.ui.screen.ClickGuiScreen(back));
            } else {
               mc.method_1507(back);
            }

            if (game != null && mc.method_1526().method_4668(game) != null) {
               mc.field_1690.field_1883 = game;
               mc.method_1526().method_4667(game);
               mc.field_1690.method_1640();
               mc.method_1521();
            }
         });
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLOSE);
      }
   }

   private void leave() {
      dev.purxiy.core.image.ImageLoader.saveFrame();
      class_437 back = this.parent;
      class_310 mc = this.field_22787;
      this.close(() -> mc.method_1507(back));
      dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.CLOSE);
   }

   private void close(Runnable action) {
      this.closing = true;
      this.open.target(0.0F);
      this.after = action;
   }

   private float toCanvas(double gui) {
      return GfxPurxiyHUD.get().fromGui(gui);
   }

   public boolean method_25402(class_11909 event, boolean doubleClick) {
      return this.pointerPressed(this.toCanvas(event.comp_4798()), this.toCanvas(event.comp_4799()), event.method_74245());
   }

   public boolean method_25406(class_11909 event) {
      return this.pointerReleased(this.toCanvas(event.comp_4798()), this.toCanvas(event.comp_4799()));
   }

   public boolean method_25403(class_11909 event, double dx, double dy) {
      if (!this.closing) {
         this.current().mouseDrag(this.toCanvas(event.comp_4798()), this.toCanvas(event.comp_4799()));
      }

      return true;
   }

   public boolean method_25401(double x, double y, double scrollX, double scrollY) {
      if (!this.closing) {
         this.current().scroll(this.toCanvas(x), this.toCanvas(y), scrollY);
      }

      return true;
   }

   private boolean pointerPressed(float mx, float my, int button) {
      this.pointerDown = true;
      if (this.closing) {
         return true;
      } else {
         if (button == 0 && this.skip.hit(mx, my)) {
            if (this.photoOnly) {
               this.leave();
            } else {
               this.finish(false);
            }
         } else if (button == 0 && this.back.hit(mx, my)) {
            this.back();
         } else if (button == 0 && this.next.hit(mx, my)) {
            this.next();
         } else {
            this.current().mouseDown(mx, my, button);
         }

         return true;
      }
   }

   private boolean pointerReleased(float mx, float my) {
      this.pointerDown = false;
      this.current().mouseUp(mx, my);
      return true;
   }

   public boolean method_25404(class_11908 event) {
      int key = event.comp_4795();
      if (this.closing) {
         return true;
      } else {
         WelcomeContinue step = this.current();
         if (step.capturesKeys()) {
            step.keyPressed(key);
            return true;
         } else if (step.keyPressed(key)) {
            return true;
         } else {
            switch (key) {
               case 256:
                  this.back();
                  break;
               case 257:
               case 335:
                  this.next();
            }

            return true;
         }
      }
   }

   public boolean method_25400(class_11905 event) {
      if (!this.closing) {
         this.current().charTyped(event.comp_4793());
      }

      return true;
   }

   public void method_29638(List<Path> paths) {
      if (dev.purxiy.core.image.ImageLoader.importFiles(paths)) {
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.EXPAND);
      } else {
         dev.purxiy.core.sound.SoundHelper_V.play(dev.purxiy.core.sound.SoundMode.DENY);
      }
   }

   public void devAction(String action, String argument) {
      String[] a = argument.split(";");
      switch (action) {
         case "step":
            int to = Integer.parseInt(a[0]);
            if (to != this.index) {
               this.go(to, Integer.signum(to - this.index));
            }
            break;
         case "next":
            this.next();
            break;
         case "back":
            this.back();
            break;
         case "lang":
            if (this.language != null) {
               this.language.dev(a[0].startsWith("ru") ? 1 : 0, a.length > 1 && Boolean.parseBoolean(a[1]));
            }
            break;
         case "name":
            dev.purxiy.core.module.ModuleRegistry.PROFILE.name.set(argument);
            break;
         case "move":
            this.devMouseX = Float.parseFloat(a[0]);
            this.devMouseY = Float.parseFloat(a[1]);
            break;
         case "click":
            float x = Float.parseFloat(a[0]);
            float y = Float.parseFloat(a[1]);
            this.devMouseX = x;
            this.devMouseY = y;
            this.pointerPressed(x, y, 0);
            this.pointerReleased(x, y);
            break;
         case "drag":
            float x0 = Float.parseFloat(a[0]);
            float y0 = Float.parseFloat(a[1]);
            float x1 = Float.parseFloat(a[2]);
            float y1 = Float.parseFloat(a[3]);
            this.pointerPressed(x0, y0, 0);

            for (int i = 1; i <= 8; i++) {
               this.current().mouseDrag(x0 + (x1 - x0) * (float)i / 8.0F, y0 + (y1 - y0) * (float)i / 8.0F);
            }

            this.pointerReleased(x1, y1);
            break;
         case "scroll":
            this.current().scroll(Float.parseFloat(a[0]), Float.parseFloat(a[1]), Double.parseDouble(a[2]));
            break;
         case "key":
            this.current().keyPressed(Integer.parseInt(a[0]));
            break;
         case "import":
            dev.purxiy.core.image.ImageLoader.importFiles(List.of(Path.of(argument)));
            break;
         case "finish":
            this.finish(argument.equals("open"));
            break;
         default:
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Unknown welcome dev action {}", action);
      }
   }

   private static float clamp01(float v) {
      return v < 0.0F ? 0.0F : Math.min(v, 1.0F);
   }
}
