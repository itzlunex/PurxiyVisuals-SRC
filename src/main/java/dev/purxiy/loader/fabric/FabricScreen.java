package dev.purxiy.loader.fabric;

import dev.purxiy.loader.fabric.bridge.MixinListener_YN;
import java.io.IOException;
import java.util.function.Supplier;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class FabricScreen extends class_437 {
   private final dev.purxiy.loader.fabric.module.FeatureModule module;
   private final FabricScreen.x wardrobe;
   private final Supplier<class_437> preview;
   private final dev.purxiy.ui.canvas.UiCanvas frame = new dev.purxiy.ui.canvas.UiCanvas();
   private float left;
   private float top;
   private float scale = 1.0F;
   private boolean dragging;
   private String error = "";

   protected FabricScreen(dev.purxiy.loader.fabric.module.FeatureModule module, FabricScreen.x wardrobe, Supplier<class_437> preview) {
      super(class_2561.method_43470(module.name()));
      this.module = module;
      this.wardrobe = wardrobe;
      this.preview = preview;
   }

   protected void method_25426() {
      int count = this.preview == null ? 2 : 3;
      int left = this.field_22789 / 2 - count * 52;
      this.method_37063(FabricCLICK.builder(class_2561.method_43470("Settings"), button -> {
         if (this.save()) {
            ModuleBridge.settings(this.module.id());
         }
      }).method_46434(left, this.field_22790 - 26, 100, 20).method_46431());
      if (this.preview != null) {
         this.method_37063(FabricCLICK.builder(class_2561.method_43470("Live preview"), button -> {
            if (this.save()) {
               MixinListener_YN.resetAll();
               this.field_22787.method_1507(this.preview.get());
            }
         }).method_46434(left + 104, this.field_22790 - 26, 100, 20).method_46431());
      }

      this.method_37063(
         FabricCLICK.builder(class_2561.method_43470("Done"), button -> this.method_25419())
            .method_46434(left + 104 * (count - 1), this.field_22790 - 26, 100, 20)
            .method_46431()
      );
   }

   public void method_25394(class_332 graphics, int mouseX, int mouseY, float delta) {
      dev.purxiy.gfx.GfxPurxiyHUD renderer = dev.purxiy.gfx.GfxPurxiyHUD.get();
      dev.purxiy.gfx.GfxAlphaDepth canvas = renderer.menuCanvas();
      float contentWidth = 864.0F;
      this.scale = Math.max(
         0.1F, Math.min((canvas.width() - 24.0F) / contentWidth, (canvas.height() - renderer.fromGui(35.0) - 18.0F) / this.wardrobe.height())
      );
      this.left = (canvas.width() - contentWidth * this.scale) / 2.0F;
      this.top = 10.0F;
      this.frame.begin(canvas, renderer.time(), renderer.delta(), this.pointerX((double)mouseX), this.pointerY((double)mouseY), this.dragging);
      canvas.push();

      try {
         canvas.translate(this.left, this.top);
         canvas.scale(this.scale);
         this.wardrobe.render(this.frame, contentWidth);
      } finally {
         canvas.pop();
      }

      super.method_25394(graphics, mouseX, mouseY, delta);
      if (!this.error.isEmpty()) {
         graphics.method_25300(this.field_22793, this.error, this.field_22789 / 2, this.field_22790 - 39, -23626);
      }
   }

   private float pointerX(double x) {
      return (dev.purxiy.gfx.GfxPurxiyHUD.get().fromGui(x) - this.left) / this.scale;
   }

   private float pointerY(double y) {
      return (dev.purxiy.gfx.GfxPurxiyHUD.get().fromGui(y) - this.top) / this.scale;
   }

   public boolean method_25402(class_11909 event, boolean repeated) {
      if (super.method_25402(event, repeated)) {
         return true;
      } else {
         this.dragging = this.wardrobe.mouseDown(this.pointerX(event.comp_4798()), this.pointerY(event.comp_4799()), event.method_74245());
         return this.dragging;
      }
   }

   public boolean method_25403(class_11909 event, double dx, double dy) {
      if (!this.dragging) {
         return super.method_25403(event, dx, dy);
      } else {
         this.wardrobe.mouseDrag(this.pointerX(event.comp_4798()), this.pointerY(event.comp_4799()));
         return true;
      }
   }

   public boolean method_25406(class_11909 event) {
      if (!this.dragging) {
         return super.method_25406(event);
      } else {
         this.wardrobe.mouseUp();
         this.dragging = false;
         return true;
      }
   }

   private boolean save() {
      try {
         ModuleBridge.storeSettings(this.module.id(), this.module.values());
         return true;
      } catch (IllegalArgumentException | IOException var2) {
         this.error = "Could not save cosmetic selection.";
         return false;
      }
   }

   public void method_25419() {
      if (this.save()) {
         this.field_22787.method_1507(ModuleBridge.menu());
      }
   }

   public void method_25432() {
      this.wardrobe.mouseUp();
      this.dragging = false;
   }

   public boolean method_25421() {
      return false;
   }

   public interface x {
      float height();

      void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2);

      boolean mouseDown(float var1, float var2, int var3);

      default void mouseDrag(float x, float y) {
      }

      default void mouseUp() {
      }
   }
}
