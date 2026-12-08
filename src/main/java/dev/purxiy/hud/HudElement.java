package dev.purxiy.hud;

import dev.purxiy.core.module.ModuleCategory;
import dev.purxiy.core.module.SettingGroup;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.api.ModuleEntrypoint;
import dev.purxiy.loader.fabric.FabricProfile;
import dev.purxiy.gfx.font.FontMode2;
import javax.annotation.Nullable;

public abstract class HudElement extends SettingGroup implements ModuleEntrypoint {
   public static final float MARGIN = 6.0F;
   protected static final float RADIUS = 7.0F;
   public final dev.purxiy.core.setting.NumberSetting size;
   public final dev.purxiy.core.setting.BooleanSetting background;
   public final dev.purxiy.core.setting.NumberSetting opacity;
   final dev.purxiy.core.setting.NumberSetting posX;
   final dev.purxiy.core.setting.NumberSetting posY;
   final dev.purxiy.core.setting.BooleanSetting placed;
   float x;
   float y;
   float width;
   float height;
   boolean laidOut;
   final float[] measure = new float[2];
   boolean pinned;
   float pinScale = 1.0F;
   final float[] pin = new float[3];
   @Nullable
   private final SettingGroup owner;
   final dev.purxiy.core.asset.AssetHelper_O presence = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
   final dev.purxiy.core.asset.AssetHelper_O renderX = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 42.0F);
   final dev.purxiy.core.asset.AssetHelper_O renderY = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 42.0F);
   final dev.purxiy.core.asset.AssetHelper_O renderScale = new dev.purxiy.core.asset.AssetHelper_O(1.0F, 420.0F, 42.0F);
   boolean positioned;
   float pinFlight = 1.0F;
   float pinFromX;
   float pinFromY;
   float pinFromScale;
   boolean wanted;
   @Nullable
   HudColumn2 group;
   @Nullable
   HudColumn2 dockedTo;
   int dockedSlot = -1;
   final dev.purxiy.core.asset.AssetHelper_O dockX = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 300.0F, 35.0F);
   final dev.purxiy.core.asset.AssetHelper_O dockY = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 300.0F, 35.0F);
   final dev.purxiy.core.asset.AssetHelper_O dockScale = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 300.0F, 35.0F);

   protected HudElement(String id, String name, String description, String icon, double defaultX, double defaultY) {
      this(id, name, description, icon, defaultX, defaultY, null, "", 0.6);
   }

   protected HudElement(
      String id, String name, String description, String icon, double defaultX, double defaultY, @Nullable SettingGroup owner, String prefix, double defaultOpacity
   ) {
      super(id, name, description, icon, ModuleCategory.HUD);
      this.owner = owner;
      SettingGroup settings = (SettingGroup)(owner != null ? owner : this);
      this.size = settings.number(prefix + "size", "Size", "Or scroll on it while the HUD editor is open", 1.0, 0.5, 2.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.background = settings.bool(prefix + "background", "Background", "A frosted panel behind the element", true);
      this.opacity = settings.number(prefix + "opacity", "Background opacity", null, defaultOpacity, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.opacity.visibleWhen(this.background::enabled);
      this.posX = settings.number(prefix + "x", "X", null, defaultX, 0.0, 1.0, 0.0, dev.purxiy.core.setting.NumberSetting.a.DECIMAL);
      this.posY = settings.number(prefix + "y", "Y", null, defaultY, 0.0, 1.0, 0.0, dev.purxiy.core.setting.NumberSetting.a.DECIMAL);
      this.placed = settings.bool(prefix + "placed", "Placed", null, false);
      this.posX.visibleWhen(() -> false);
      this.posY.visibleWhen(() -> false);
      this.placed.visibleWhen(() -> false);
   }

   protected abstract void measure(HudHelper_W var1, float[] var2);

   protected abstract void render(dev.purxiy.gfx.GfxAlphaDepth var1, HudHelper_W var2);

   protected void renderVanilla(HudHelper_R draw, HudHelper_W ctx) {
   }

   protected boolean hasContent(HudHelper_W ctx) {
      return true;
   }

   protected boolean shown() {
      return this.enabled();
   }

   protected boolean pin(HudHelper_W ctx, float[] out) {
      return false;
   }

   protected final boolean pinned() {
      return this.pinned;
   }

   final boolean arranged() {
      return this.laidOut && !this.pinned && this.group == null;
   }

   protected boolean mergeable() {
      return false;
   }

   protected float cornerRadius() {
      return 7.0F;
   }

   protected void renderMiniature(dev.purxiy.gfx.GfxAlphaDepth c, HudHelper_W ctx) {
      this.render(c, ctx);
   }

   @Nullable
   public final HudColumn2 group() {
      return this.group;
   }

   public final boolean onScreen() {
      return this.laidOut && this.presence.value() > 0.5F;
   }

   public final SettingGroup settingsModule() {
      return (SettingGroup)(this.owner != null ? this.owner : this);
   }

   protected boolean pointerDown(float x, float y, int button) {
      return false;
   }

   protected void pointerDrag(float x, float y) {
   }

   protected void pointerUp(float x, float y) {
   }

   protected boolean pointerScroll(float x, float y, double amount) {
      return false;
   }

   @Nullable
   protected String editorHint(float x, float y) {
      return null;
   }

   protected final float pointerX() {
      return HudColumn.active() ? this.localX(HudColumn.pointerX()) : Float.NaN;
   }

   protected final float pointerY() {
      return HudColumn.active() ? this.localY(HudColumn.pointerY()) : Float.NaN;
   }

   final float localX(float hudX) {
      return (hudX - this.renderX.value()) / Math.max(0.001F, this.renderScale.value());
   }

   final float localY(float hudY) {
      return (hudY - this.renderY.value()) / Math.max(0.001F, this.renderScale.value());
   }

   public final float scale() {
      return this.group != null ? this.group.size.floatValue() : this.size.floatValue();
   }

   protected final float contentWidth() {
      return this.width;
   }

   protected final float contentHeight() {
      return this.height;
   }

   public final float screenWidth() {
      return this.width * this.scale();
   }

   public final float screenHeight() {
      return this.height * this.scale();
   }

   final float renderWidth() {
      return this.width * this.renderScale.value();
   }

   final float renderHeight() {
      return this.height * this.renderScale.value();
   }

   public final float screenX() {
      return this.x;
   }

   public final float screenY() {
      return this.y;
   }

   protected final boolean rightSide(HudHelper_W ctx) {
      return this.x + this.screenWidth() / 2.0F > ctx.width / 2.0F;
   }

   protected final boolean bottomSide(HudHelper_W ctx) {
      return this.y + this.screenHeight() / 2.0F > ctx.height / 2.0F;
   }

   void moveTo(float x, float y, float screenW, float screenH) {
      float freeW = screenW - 12.0F - this.screenWidth();
      float freeH = screenH - 12.0F - this.screenHeight();
      this.posX.set(Double.valueOf(freeW > 0.0F ? (double)Math.max(0.0F, Math.min(1.0F, (x - 6.0F) / freeW)) : 0.5));
      this.posY.set(Double.valueOf(freeH > 0.0F ? (double)Math.max(0.0F, Math.min(1.0F, (y - 6.0F) / freeH)) : 0.5));
      this.x = 6.0F + (freeW > 0.0F ? this.posX.floatValue() * freeW : freeW / 2.0F);
      this.y = 6.0F + (freeH > 0.0F ? this.posY.floatValue() * freeH : freeH / 2.0F);
   }

   protected final void panel(dev.purxiy.gfx.GfxAlphaDepth c, float w, float h) {
      this.panel(c, 0.0F, 0.0F, w, h, 7.0F);
   }

   protected final void panel(dev.purxiy.gfx.GfxAlphaDepth c, float x, float y, float w, float h, float r) {
      if (this.group == null && this.background.enabled()) {
         float o = this.opacity.floatValue();
         if (!(o <= 0.01F)) {
            c.shadow(x, y, w, h, r, 10.0F, 0.0F, 0.0F, 2.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.22F * o));
            if (dev.purxiy.loader.fabric.bridge.RenderBridge.hudLook().glass()) {
               c.glass(x, y, w, h, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.tint(-16119788), 0.55F), o, 1.15F, 0.012F);
            } else {
               c.roundRect(x, y, w, h, r, dev.purxiy.gfx.GfxHelper_L.withAlpha(ThemeUniforms.tint(-16053995), 0.78F * o));
            }

            c.roundRectCorners(x, y, w, h, r, dev.purxiy.gfx.GfxHelper_L.fade(352321535, o), dev.purxiy.gfx.GfxHelper_L.fade(184549375, o), 16777215, 16777215);
            c.roundRectOutlineGradient(x, y, w, h, r, 1.0F, 90.0F, dev.purxiy.gfx.GfxHelper_L.fade(654311423, o), dev.purxiy.gfx.GfxHelper_L.fade(150994943, o));
         }
      }
   }

   protected final boolean needsShadow() {
      HudElement look = (HudElement)(this.group != null ? this.group : this);
      return !look.background.enabled() || look.opacity.floatValue() < 0.35F;
   }

   protected final float text(dev.purxiy.gfx.GfxAlphaDepth c, dev.purxiy.gfx.font.FontResource font, String text, float x, float y, float size, int color, FontMode2 align, dev.purxiy.gfx.font.FontMode anchor) {
      if (this.needsShadow()) {
         c.textGlow(
            font,
            text,
            x,
            y + size * 0.07F,
            size,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(-16777216, 0.75F * (float)dev.purxiy.gfx.GfxHelper_L.alpha(color) / 255.0F),
            align,
            anchor,
            0.0F,
            0.6F,
            1.6F
         );
      }

      return c.text(font, text, x, y, size, color, align, anchor);
   }

   protected final void icon(dev.purxiy.gfx.GfxAlphaDepth c, String icon, float cx, float cy, float size, int color) {
      if (this.needsShadow()) {
         c.softCircle(cx, cy, size * 0.35F, size * 0.9F, 1426063360);
      }

      c.icon(icon, cx, cy, size, color);
   }

   protected static int accent() {
      return ThemePalette.PURPLE;
   }

   void updatePresence(boolean visible, float dt) {
      this.presence.target(visible ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(dt));
   }

   protected HudElement(String id, String name, String description, String icon, double x, double y, dev.purxiy.loader.fabric.module.FeatureModule owner, String prefix, double opacity) {
      this(id, name, description, icon, x, y, (SettingGroup)owner, prefix, opacity);
   }

   @Override
   public final AutoCloseable start(ModuleContext context) throws Exception {
      for (dev.purxiy.core.setting.Setting<?> setting : this.settingsModule().settings()) {
         String value = context.settings().get(setting.id());
         if (value != null) {
            FabricProfile.loadValue(setting, value);
         }
      }

      context.own(dev.purxiy.loader.fabric.bridge.RenderBridge.acquire(this.id()));
      context.own(HudHUDAlreadyOwned.install(this));
      this.opened(context);
      this.setEnabled(true);
      context.own(dev.purxiy.loader.fabric.FabricListener_C.install(this, this.createPreview()));
      context.onHudLayout(ignored -> HudHUDAlreadyOwned.layout());
      context.onHud(ignored -> {
         HudHUDAlreadyOwned.renderLayer();
         context.metric("drawn", 1.0);
      });
      return () -> {
         this.setEnabled(false);

         try {
            this.closeContent();
         } finally {
            HudHUDAlreadyOwned.invalidate();
         }
      };
   }

   protected void opened(ModuleContext context) throws Exception {
   }

   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return null;
   }

   protected void closeContent() throws Exception {
   }

   protected final HudElement section(String title) {
      super.section(title);
      return this;
   }

   final String editId() {
      return this.settingsModule().id();
   }

   final HudHelper_P.b editBounds() {
      return this.arranged() && this.presence.value() > 0.01F
         ? new HudHelper_P.b(this.renderX.value(), this.renderY.value(), this.renderWidth(), this.renderHeight())
         : null;
   }

   final void editPosition(float x, float y) {
      this.moveTo(x, y, dev.purxiy.gfx.GfxPurxiyHUD.get().hudCanvas().width(), dev.purxiy.gfx.GfxPurxiyHUD.get().hudCanvas().height());
      this.placed.set(Boolean.valueOf(true));
      this.renderX.snap(this.x);
      this.renderY.snap(this.y);
   }
}
