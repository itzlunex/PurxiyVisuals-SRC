package dev.purxiy.hud;

import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import javax.annotation.Nullable;

public final class HudEditorScreen extends class_437 {
   @Nullable
   private final class_437 parent;
   private AutoCloseable rendererLease;

   public HudEditorScreen(@Nullable class_437 parent) {
      super(class_2561.method_43470("HUD editor"));
      this.parent = parent;
   }

   protected void method_25426() {
      if (this.rendererLease == null) {
         try {
            this.rendererLease = dev.purxiy.loader.fabric.bridge.RenderBridge.acquire("hud-editor-screen");
         } catch (Exception var2) {
            throw new IllegalStateException(var2);
         }
      }

      HudColumn.beginScreen(this);
   }

   public void method_25432() {
      HudColumn.endScreen();
      if (this.rendererLease != null) {
         try {
            this.rendererLease.close();
         } catch (Exception var2) {
         }

         this.rendererLease = null;
      }
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      if (this.field_22787.field_1687 == null) {
         this.method_57728(graphics, partialTick);
      }
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float partialTick) {
      if (this.field_22787.field_1687 == null) {
         HudHUDAlreadyOwned.extract(graphics, this.field_22787.method_61966());
      }

      HudHUDAlreadyOwned.renderLayer();
      HudColumn.renderOverlay(graphics, this);
   }

   private static float hud(double gui) {
      return dev.purxiy.gfx.GfxPurxiyHUD.get().hudFromGui(gui);
   }

   public boolean method_25402(class_11909 event, boolean doubleClick) {
      return HudColumn.mouseClicked(hud(event.comp_4798()), hud(event.comp_4799()), event.method_74245());
   }

   public boolean method_25403(class_11909 event, double dx, double dy) {
      return HudColumn.mouseDragged(hud(event.comp_4798()), hud(event.comp_4799()));
   }

   public boolean method_25406(class_11909 event) {
      return HudColumn.mouseReleased(hud(event.comp_4798()), hud(event.comp_4799()));
   }

   public boolean method_25401(double x, double y, double horizontal, double vertical) {
      return HudColumn.mouseScrolled(hud(x), hud(y), vertical);
   }

   public boolean method_25404(class_11908 event) {
      return HudColumn.keyPressed(event.comp_4795()) || super.method_25404(event);
   }
}
