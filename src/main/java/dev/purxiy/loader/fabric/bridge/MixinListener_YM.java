package dev.purxiy.loader.fabric.bridge;

import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_350;
import net.minecraft.class_437;
import net.minecraft.class_8021;

public final class MixinListener_YM {
   private static final MixinListener_Y1.x<MixinListener_YM.x> listeners = MixinListener_Y1.x.create();

   public static AutoCloseable install(MixinListener_YM.x handler) {
      if (listeners.subscribers() != 0) {
         throw new IllegalStateException("Visual contract already owned");
      } else {
         return listeners.subscribe(0, handler);
      }
   }

   public static boolean skins(class_437 s) {
      return listeners.invoke(handler -> handler.skins(s), false);
   }

   public static boolean active() {
      return listeners.invoke(handler -> handler.active(), false);
   }

   public static void begin(class_437 s, class_332 g, int mx, int my) {
      listeners.invoke(handler -> {
         handler.begin(s, g, mx, my);
         return null;
      }, null);
   }

   public static void end(class_437 s) {
      listeners.invoke(handler -> {
         handler.end(s);
         return null;
      }, null);
   }

   public static void widgetBegin(class_339 widget, class_332 g) {
      listeners.invoke(handler -> {
         handler.widgetBegin(widget, g);
         return null;
      }, null);
   }

   public static void widgetEnd(class_339 widget, class_332 g) {
      listeners.invoke(handler -> {
         handler.widgetEnd(widget, g);
         return null;
      }, null);
   }

   public static void scissor(class_332 g, int x0, int y0, int x1, int y1) {
      listeners.invoke(handler -> {
         handler.scissor(g, x0, y0, x1, y1);
         return null;
      }, null);
   }

   public static void unscissor() {
      listeners.invoke(handler -> {
         handler.unscissor();
         return null;
      }, null);
   }

   public static boolean sprite(class_2960 id, int x, int y, int w, int h, int color) {
      return listeners.invoke(handler -> handler.sprite(id, x, y, w, h, color), false);
   }

   public static boolean texture(class_2960 id, int x, int y, int w, int h) {
      return listeners.invoke(handler -> handler.texture(id, x, y, w, h), false);
   }

   public static boolean fill(class_332 g, int x0, int y0, int x1, int y1, int color) {
      return listeners.invoke(handler -> handler.fill(g, x0, y0, x1, y1, color), false);
   }

   public static boolean label(class_339 widget, class_2561 message, int padding) {
      return listeners.invoke(handler -> handler.label(widget, message, padding), false);
   }

   public static boolean link(class_339 widget, class_2561 message) {
      return listeners.invoke(handler -> handler.link(widget, message), false);
   }

   public static boolean title(class_339 widget, class_2561 message) {
      return listeners.invoke(handler -> handler.title(widget, message), false);
   }

   public static boolean sliderLabel(class_339 widget, class_2561 message) {
      return listeners.invoke(handler -> handler.sliderLabel(widget, message), false);
   }

   public static boolean tabLabel(class_339 widget, class_2561 message, boolean selected) {
      return listeners.invoke(handler -> handler.tabLabel(widget, message, selected), false);
   }

   public static void listRow(class_350<?> list, class_8021 entry, boolean selected, boolean hovered) {
      listeners.invoke(handler -> {
         handler.listRow(list, entry, selected, hovered);
         return null;
      }, null);
   }

   public static boolean hidesSelection(class_350<?> list) {
      return listeners.invoke(handler -> handler.hidesSelection(list), false);
   }

   public static boolean click() {
      return listeners.invoke(handler -> handler.click(), false);
   }

   public interface x {
      boolean skins(class_437 var1);

      boolean active();

      void begin(class_437 var1, class_332 var2, int var3, int var4);

      void end(class_437 var1);

      void widgetBegin(class_339 var1, class_332 var2);

      void widgetEnd(class_339 var1, class_332 var2);

      void scissor(class_332 var1, int var2, int var3, int var4, int var5);

      void unscissor();

      boolean sprite(class_2960 var1, int var2, int var3, int var4, int var5, int var6);

      boolean texture(class_2960 var1, int var2, int var3, int var4, int var5);

      boolean fill(class_332 var1, int var2, int var3, int var4, int var5, int var6);

      boolean label(class_339 var1, class_2561 var2, int var3);

      boolean link(class_339 var1, class_2561 var2);

      boolean title(class_339 var1, class_2561 var2);

      boolean sliderLabel(class_339 var1, class_2561 var2);

      boolean tabLabel(class_339 var1, class_2561 var2, boolean var3);

      void listRow(class_350<?> var1, class_8021 var2, boolean var3, boolean var4);

      boolean hidesSelection(class_350<?> var1);

      boolean click();
   }
}
