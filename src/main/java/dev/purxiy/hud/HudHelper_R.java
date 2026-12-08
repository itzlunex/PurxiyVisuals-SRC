package dev.purxiy.hud;

import net.minecraft.class_10799;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_9848;
import org.joml.Matrix3x2fStack;

public final class HudHelper_R {
   private class_332 graphics;
   private float originX;
   private float originY;
   private float scale;

   void begin(class_332 graphics, float originX, float originY, float scale) {
      this.graphics = graphics;
      this.originX = originX;
      this.originY = originY;
      this.scale = scale;
   }

   void end() {
      this.graphics = null;
   }

   public void item(class_1799 stack, float x, float y, float size) {
      if (!stack.method_7960()) {
         Matrix3x2fStack pose = this.graphics.method_51448();
         pose.pushMatrix();
         pose.translate(this.originX + x * this.scale, this.originY + y * this.scale);
         pose.scale(size * this.scale / 16.0F);
         this.graphics.method_51427(stack, 0, 0);
         pose.popMatrix();
      }
   }

   public void sprite(class_2960 sprite, float x, float y, float size, float alpha) {
      Matrix3x2fStack pose = this.graphics.method_51448();
      pose.pushMatrix();
      pose.translate(this.originX + x * this.scale, this.originY + y * this.scale);
      pose.scale(size * this.scale / 18.0F);
      this.graphics.method_52707(class_10799.field_56883, sprite, 0, 0, 18, 18, class_9848.method_61317(Math.max(0.0F, Math.min(1.0F, alpha))));
      pose.popMatrix();
   }
}
