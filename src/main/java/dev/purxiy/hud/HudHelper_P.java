package dev.purxiy.hud;

import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_408;
import net.minecraft.class_437;

public final class HudHelper_P {
   private static class_437 chat;

   private HudHelper_P() {
   }

   static AutoCloseable install(String id, HudElement module) {
      return HudHUDAlreadyOwned.install(module);
   }

   public static void syncScreen() {
      class_437 screen = class_310.method_1551().field_1755;
      boolean editing = screen instanceof class_408 && dev.purxiy.loader.fabric.bridge.RenderBridge.hudLook().chatEditor() && !MixinListener_YN.active();
      if (chat != null && (!editing || chat != screen)) {
         HudColumn.endChat();
         chat = null;
      }

      if (editing && chat == null) {
         chat = screen;
         HudColumn.beginChat(screen);
      }
   }

   public static boolean active() {
      syncScreen();
      return HudColumn.active();
   }

   public static HudHelper_P.b bounds(String id) {
      for (HudElement element : HudHUDAlreadyOwned.elements()) {
         if (element.id().equals(id)) {
            return element.editBounds();
         }
      }

      return null;
   }

   public static boolean press(double x, double y, int button) {
      syncScreen();
      dev.purxiy.gfx.GfxPurxiyHUD r = dev.purxiy.gfx.GfxPurxiyHUD.get();
      return HudColumn.mouseClicked(r.hudFromGui(x), r.hudFromGui(y), button);
   }

   public static void drag(double x, double y) {
      dev.purxiy.gfx.GfxPurxiyHUD r = dev.purxiy.gfx.GfxPurxiyHUD.get();
      HudColumn.mouseDragged(r.hudFromGui(x), r.hudFromGui(y));
   }

   public static boolean scroll(double x, double y, double amount) {
      syncScreen();
      dev.purxiy.gfx.GfxPurxiyHUD r = dev.purxiy.gfx.GfxPurxiyHUD.get();
      return HudColumn.mouseScrolled(r.hudFromGui(x), r.hudFromGui(y), amount);
   }

   public static void release() {
      HudColumn.mouseReleased(HudColumn.pointerX(), HudColumn.pointerY());
   }

   public static List<HudElement> elements() {
      return HudHUDAlreadyOwned.elements().stream().filter(elem -> !(elem instanceof HudColumn2)).toList();
   }

   public static record b(float x, float y, float width, float height) {
   }
}
