package dev.purxiy.loader.fabric.bridge;

import java.util.Locale;
import net.minecraft.class_2558;
import net.minecraft.class_2561;

public final class MixinListener_S {
   private static final MixinListener_Y1.x<MixinListener_S.p> commands = MixinListener_Y1.x.create();
   private static final MixinListener_Y1.x<MixinListener_S.q> stats = MixinListener_Y1.x.create();
   private static final MixinListener_Y1.x<MixinListener_S.p> chat = MixinListener_Y1.x.create();
   private static final MixinListener_Y1.x<MixinListener_S.k> clicks = MixinListener_Y1.x.create();

   private MixinListener_S() {
   }

   public static AutoCloseable command(MixinListener_S.p listener) {
      return commands.subscribe(0, listener);
   }

   public static AutoCloseable chat(MixinListener_S.p listener) {
      return chat.subscribe(0, listener);
   }

   public static AutoCloseable click(MixinListener_S.k listener) {
      return clicks.subscribe(0, listener);
   }

   public static boolean chat(String text) {
      boolean[] handled = new boolean[]{false};
      return chat.invoke(listener -> handled[0] || (handled[0] = listener.intercept(text)), false);
   }

   public static boolean click(class_2558 event) {
      boolean[] handled = new boolean[]{false};
      return clicks.invoke(listener -> handled[0] || (handled[0] = listener.intercept(event)), false);
   }

   public static AutoCloseable stats(MixinListener_S.q listener) {
      if (stats.subscribers() != 0) {
         throw new IllegalStateException("Local stats already owned");
      } else {
         return stats.subscribe(0, listener);
      }
   }

   public static boolean intercept(String text) {
      if (text != null && text.length() <= 32767) {
         boolean[] handled = new boolean[]{false};
         return commands.invoke(listener -> handled[0] || (handled[0] = listener.intercept(text)), false);
      } else {
         return false;
      }
   }

   public static String name(String command) {
      String text = command.strip();
      if (text.startsWith("/")) {
         text = text.substring(1);
      }

      int space = text.indexOf(32);
      return (space < 0 ? text : text.substring(0, space)).toLowerCase(Locale.ROOT);
   }

   public static boolean paysFromBalance() {
      return stats.invoke(MixinListener_S.q::paysFromBalance, false);
   }

   public static double balance() {
      return stats.invoke(MixinListener_S.q::balance, 0.0);
   }

   public static void pay(double amount) {
      if (Double.isFinite(amount) && !(amount <= 0.0)) {
         stats.invoke(handler -> {
            handler.pay(amount);
            return null;
         }, null);
      } else {
         throw new IllegalArgumentException("Invalid local payment");
      }
   }

   public static void beginSidebar() {
      stats.invoke(handler -> {
         handler.beginSidebar();
         return null;
      }, null);
   }

   public static class_2561 lineForWidth(class_2561 original) {
      return stats.invoke(handler -> handler.lineForWidth(original), original);
   }

   public static class_2561 lineForDraw(class_2561 original) {
      return stats.invoke(handler -> handler.lineForDraw(original), original);
   }

   @FunctionalInterface
   public interface k {
      boolean intercept(class_2558 var1);
   }

   @FunctionalInterface
   public interface p {
      boolean intercept(String var1);
   }

   public interface q {
      boolean paysFromBalance();

      double balance();

      void pay(double var1);

      void beginSidebar();

      class_2561 lineForWidth(class_2561 var1);

      class_2561 lineForDraw(class_2561 var1);
   }
}
