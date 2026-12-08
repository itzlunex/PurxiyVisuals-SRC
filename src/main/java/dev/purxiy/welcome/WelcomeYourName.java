package dev.purxiy.welcome;

import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.bridge.MixinListener_F;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontMode;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class WelcomeYourName extends WelcomeContinue {
   private static final float CARD_W = 420.0F;
   private static final float CARD_H = 104.0F;
   private final dev.purxiy.ui.widget.WidgetListener_T field;
   private String lastName = "";
   private float editedAt = -100.0F;

   WelcomeYourName(WelcomeScreen screen) {
      super(screen, "Your name", "What should we call you?", "Your profile shows this name and Purxiy greets you with it. Your Minecraft name stays the same.");
      this.field = new dev.purxiy.ui.widget.WidgetListener_T(new dev.purxiy.ui.widget.WidgetListener_T.z() {
         @Override
         public String get() {
            return dev.purxiy.core.module.ModuleRegistry.PROFILE.name.get();
         }

         @Override
         public void set(String value) {
            dev.purxiy.core.module.ModuleRegistry.PROFILE.name.set(value);
         }

         @Override
         public int maxLength() {
            return dev.purxiy.core.module.ModuleRegistry.PROFILE.name.maxLength();
         }

         @Nullable
         @Override
         public String placeholder() {
            return "Type your name…";
         }
      }).onSubmit(screen::next);
   }

   static String minecraftName() {
      return MixinListener_F.plain(class_310.method_1551().method_1548().method_1676());
   }

   @Override
   void enter(float time) {
      super.enter(time);
      this.field.focus();
   }

   @Override
   void leave() {
      this.field.blur();
      dev.purxiy.core.module.ModuleRegistry.PROFILE.name.set(dev.purxiy.core.module.ModuleRegistry.PROFILE.name.get().trim());
   }

   @Override
   float height(float w) {
      return 192.0F;
   }

   @Override
   void render(UiCanvas f, float x, float y, float w, boolean interactive) {
      GfxAlphaDepth c = f.canvas;
      float t = f.time;
      float cw = Math.min(w, 420.0F);
      float cx = x + (w - cw) / 2.0F;
      String typed = dev.purxiy.core.module.ModuleRegistry.PROFILE.name.get().trim();
      if (!typed.equals(this.lastName)) {
         this.lastName = typed;
         this.editedAt = t;
      }

      String shown = typed.isEmpty() ? minecraftName() : typed;
      float a = this.in(t, 3);
      c.push();
      c.translate(0.0F, (1.0F - a) * 14.0F);
      c.pushAlpha(a);
      dev.purxiy.ui.canvas.CanvasNone.surface(c, cx, y, cw, 104.0F, 22.0F, 0.35F, 0.35F);
      float av = 64.0F;
      float ax = cx + 22.0F + av / 2.0F;
      float ay = y + 52.0F;
      c.glowCircle(ax, ay, av / 2.0F, 22.0F, GfxHelper_L.withAlpha(ThemePalette.VIOLET, 0.28F));
      dev.purxiy.core.image.ImageLoader.drawOrInitial(c, ax, ay, av, shown);
      c.arc(ax, ay, av / 2.0F + 3.5F, 1.4F, -90.0F, 360.0F, GfxHelper_L.withAlpha(ThemePalette.PURPLE, 0.9F), GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.5F), false);
      float tx = ax + av / 2.0F + 20.0F;
      float room = cx + cw - 22.0F - tx;
      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, "PURXIY ID", tx, y + 28.0F, 9.5F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, 0.12F);
      dev.purxiy.core.i18n.I18n.pause();
      String name = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, shown, 22.0F, room, 0.0F);
      float glow = Math.max(0.0F, 1.0F - (t - this.editedAt) / 0.5F);
      if (glow > 0.01F && !typed.isEmpty()) {
         c.textGlow(
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, name, tx, y + 53.0F, 22.0F, GfxHelper_L.withAlpha(ThemePalette.MAGENTA, 0.45F * glow), dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, -0.01F, 2.0F, 6.0F
         );
      }

      c.text(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, name, tx, y + 53.0F, 22.0F, typed.isEmpty() ? ThemePalette.TEXT_2 : ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE, -0.01F);
      dev.purxiy.core.i18n.I18n.resume();
      float mw = c.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Minecraft", tx, y + 79.0F, 11.5F, ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, FontMode.MIDDLE);
      dev.purxiy.core.i18n.I18n.pause();
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         "  ·  " + dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, minecraftName(), 11.5F, Math.max(20.0F, room - mw - 20.0F), 0.0F),
         tx + mw,
         y + 79.0F,
         11.5F,
         ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         FontMode.MIDDLE
      );
      dev.purxiy.core.i18n.I18n.resume();
      c.popAlpha();
      c.pop();
      float b = this.in(t, 4);
      c.pushAlpha(b);
      float fy = y + 104.0F + 22.0F + 16.0F + (1.0F - b) * 10.0F;
      this.field.render(f, cx, fy, cw, interactive && b > 0.8F);
      c.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         "Leave it empty to use your Minecraft name.",
         x + w / 2.0F,
         fy + 16.0F + 18.0F,
         11.5F,
         ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.CENTER,
         FontMode.MIDDLE
      );
      c.popAlpha();
   }

   @Override
   boolean mouseDown(float mx, float my, int button) {
      return this.field.mouseDown(mx, my);
   }

   @Override
   void mouseDrag(float mx, float my) {
      this.field.mouseDrag(mx, my);
   }

   @Override
   void mouseUp(float mx, float my) {
      this.field.mouseUp();
   }

   @Override
   boolean keyPressed(int key) {
      return this.field.keyPressed(key);
   }

   @Override
   boolean charTyped(int codepoint) {
      if (!this.field.focused() && !Character.isISOControl(codepoint) && !Character.isWhitespace(codepoint)) {
         this.field.focus();
      }

      return this.field.charTyped(codepoint);
   }

   @Override
   boolean capturesKeys() {
      return this.field.focused();
   }
}
