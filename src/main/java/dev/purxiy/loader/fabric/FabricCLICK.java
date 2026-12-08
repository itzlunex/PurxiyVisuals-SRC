package dev.purxiy.loader.fabric;

import net.minecraft.class_1144;
import net.minecraft.class_2561;
import net.minecraft.class_4185;
import net.minecraft.class_7919;
import net.minecraft.class_4185.class_12231;
import net.minecraft.class_4185.class_4241;
import net.minecraft.class_4185.class_7840;
import net.minecraft.class_4185.class_7841;

public final class FabricCLICK {
   private FabricCLICK() {
   }

   public static class_7840 builder(class_2561 label, class_4241 action) {
      return new FabricCLICK.v(label, action);
   }

   private static final class p extends class_12231 {
      p(int x, int y, int w, int h, class_2561 label, class_4241 action, class_7841 narration) {
         super(x, y, w, h, label, action, narration == null ? field_40754 : narration);
      }

      public void method_25354(class_1144 sounds) {
         if (FabricListener_W.active()) {
            FabricListener_W.play("CLICK");
         } else {
            super.method_25354(sounds);
         }
      }
   }

   private static final class v extends class_7840 {
      private final class_2561 label;
      private final class_4241 action;
      private int x;
      private int y;
      private int w = 150;
      private int h = 20;
      private class_7919 tip;
      private class_7841 narration;

      v(class_2561 label, class_4241 action) {
         super(label, action);
         this.label = label;
         this.action = action;
      }

      public class_7840 method_46433(int x, int y) {
         this.x = x;
         this.y = y;
         return this;
      }

      public class_7840 method_46432(int width) {
         this.w = width;
         return this;
      }

      public class_7840 method_46437(int width, int height) {
         this.w = width;
         this.h = height;
         return this;
      }

      public class_7840 method_46434(int x, int y, int width, int height) {
         this.x = x;
         this.y = y;
         this.w = width;
         this.h = height;
         return this;
      }

      public class_7840 method_46436(class_7919 value) {
         this.tip = value;
         return this;
      }

      public class_7840 method_46435(class_7841 value) {
         this.narration = value;
         return this;
      }

      public class_4185 method_46431() {
         FabricCLICK.p button = new FabricCLICK.p(this.x, this.y, this.w, this.h, this.label, this.action, this.narration);
         if (this.tip != null) {
            button.method_47400(this.tip);
         }

         return button;
      }
   }
}
