package dev.purxiy.loader.fabric.module;

import dev.purxiy.loader.api.HudLayer;
import dev.purxiy.loader.fabric.LoaderHost;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.DoubleUnaryOperator;
import java.util.function.IntUnaryOperator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_636;
import net.minecraft.class_6880;
import net.minecraft.class_746;

public final class ModuleListener_T {
   private static int dispatchDepth;
   private static long sequence;
   private static final List<ModuleListener_T.p<?>> channels = new ArrayList<>();
   private static final ModuleListener_T.p<ModuleListener_T.b> keys = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.d> keyInterceptors = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.y> buttonInterceptors = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.h> buttons = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.s> damage = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.l> extraction = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Consumer<class_310>> ticks = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Consumer<class_310>> clientTickStart = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Consumer<class_310>> inputPhase = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Predicate<class_746>> sustain = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.c> scroll = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<DoubleUnaryOperator> fov = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<DoubleUnaryOperator> mouse = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<BooleanSupplier> hand = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Consumer<class_310>> attacks = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Consumer<class_310>> disconnect = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<IntUnaryOperator> repeat = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<UnaryOperator<class_10185>> input = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.x> sprint = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Consumer<class_746>> playerTick = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.w> clicks = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Predicate<class_310>> attackClicks = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Consumer<class_310>> startAttacks = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.z> actualAttacks = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.n> sounds = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<Runnable> afterWorld = new ModuleListener_T.p<>();
   private static final ModuleListener_T.p<ModuleListener_T.g> claims = new ModuleListener_T.p<>();

   private ModuleListener_T() {
   }

   private static void owner() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Game hooks require owner thread");
      }
   }

   public static int subscribers() {
      owner();
      return channels.stream().mapToInt(channel -> channel.listeners.size()).sum();
   }

   public static AutoCloseable onKey(ModuleListener_T.b callback) {
      return keys.add(0, callback);
   }

   public static AutoCloseable interceptKey(int priority, ModuleListener_T.d callback) {
      return keyInterceptors.add(priority, callback);
   }

   public static AutoCloseable interceptMouse(int priority, ModuleListener_T.y callback) {
      return buttonInterceptors.add(priority, callback);
   }

   public static AutoCloseable onMouseButton(ModuleListener_T.h callback) {
      return buttons.add(0, callback);
   }

   public static AutoCloseable onDamage(ModuleListener_T.s callback) {
      return damage.add(0, callback);
   }

   public static AutoCloseable onHudExtraction(ModuleListener_T.l callback) {
      return extraction.add(0, callback);
   }

   public static AutoCloseable onTick(Consumer<class_310> callback) {
      return ticks.add(0, callback);
   }

   public static AutoCloseable onClientTickStart(int priority, Consumer<class_310> callback) {
      return clientTickStart.add(priority, callback);
   }

   public static AutoCloseable onInputPhase(int priority, Consumer<class_310> callback) {
      return inputPhase.add(priority, callback);
   }

   public static AutoCloseable onSustainUse(Predicate<class_746> callback) {
      return sustain.add(0, callback);
   }

   public static AutoCloseable onScroll(int priority, ModuleListener_T.c callback) {
      return scroll.add(priority, callback);
   }

   public static AutoCloseable onFov(int priority, DoubleUnaryOperator callback) {
      return fov.add(priority, callback);
   }

   public static AutoCloseable onMouseScale(int priority, DoubleUnaryOperator callback) {
      return mouse.add(priority, callback);
   }

   public static AutoCloseable onHideHand(BooleanSupplier callback) {
      return hand.add(0, callback);
   }

   public static AutoCloseable beforeAttack(Consumer<class_310> callback) {
      return attacks.add(0, callback);
   }

   public static AutoCloseable onDisconnect(Consumer<class_310> callback) {
      return disconnect.add(0, callback);
   }

   public static AutoCloseable repeatUse(IntUnaryOperator callback) {
      return repeat.add(0, callback);
   }

   public static AutoCloseable onInput(int priority, UnaryOperator<class_10185> callback) {
      return input.add(priority, callback);
   }

   public static AutoCloseable onSprint(ModuleListener_T.x callback) {
      return sprint.add(0, callback);
   }

   public static AutoCloseable beforePlayerTick(Consumer<class_746> callback) {
      return playerTick.add(0, callback);
   }

   public static AutoCloseable onContainerClick(ModuleListener_T.w callback) {
      return clicks.add(0, callback);
   }

   public static AutoCloseable onAttackClick(int priority, Predicate<class_310> callback) {
      return attackClicks.add(priority, callback);
   }

   public static AutoCloseable onStartAttack(Consumer<class_310> callback) {
      return startAttacks.add(0, callback);
   }

   public static AutoCloseable onActualAttack(ModuleListener_T.z callback) {
      return actualAttacks.add(0, callback);
   }

   public static AutoCloseable onSound(ModuleListener_T.n callback) {
      return sounds.add(0, callback);
   }

   public static AutoCloseable onAfterWorld(Runnable callback) {
      return afterWorld.add(0, callback);
   }

   public static AutoCloseable claim(String name, BooleanSupplier active) {
      if (name != null && name.matches("[a-z][a-z0-9_-]{0,63}")) {
         return claims.add(0, new ModuleListener_T.g(name, Objects.requireNonNull(active)));
      } else {
         throw new IllegalArgumentException("Invalid input claim");
      }
   }

   public static boolean claimed(String name) {
      owner();

      for (ModuleListener_T.f<ModuleListener_T.g> row : claims.listeners) {
         if (row.callback().name().equals(name) && row.callback().active().getAsBoolean()) {
            return true;
         }
      }

      return false;
   }

   private static <T> T dispatch(Supplier<T> work, T fallback) {
      owner();
      dispatchDepth++;

      Object var3;
      try {
         return work.get();
      } catch (LinkageError | AssertionError | Exception var7) {
         if (dispatchDepth > 1) {
            throw var7;
         }

         dispatchDepth--;
         LoaderHost.callbackFailed(var7);
         dispatchDepth++;
         var3 = fallback;
      } finally {
         dispatchDepth--;
      }

      return (T)var3;
   }

   public static void key(int key, int scancode, int action) {
      dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.b> row : keys.listeners) {
            row.callback().key(key, scancode, action);
         }

         return null;
      }, null);
   }

   public static boolean interceptKey(int key, int scancode, int action) {
      return dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.d> row : keyInterceptors.listeners) {
            if (row.callback().key(key, scancode, action)) {
               return true;
            }
         }

         return false;
      }, false);
   }

   public static boolean interceptMouse(int button, int action) {
      return dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.y> row : buttonInterceptors.listeners) {
            if (row.callback().button(button, action)) {
               return true;
            }
         }

         return false;
      }, false);
   }

   public static void mouseButton(int button, int action) {
      dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.h> row : buttons.listeners) {
            row.callback().button(button, action);
         }

         return null;
      }, null);
   }

   public static void damage(class_1297 victim, int cause) {
      dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.s> row : damage.listeners) {
            row.callback().damage(victim, cause);
         }

         return null;
      }, null);
   }

   public static boolean extractHud(HudLayer layer) {
      return dispatch(() -> {
         boolean hidden = false;

         for (ModuleListener_T.f<ModuleListener_T.l> row : extraction.listeners) {
            hidden |= row.callback().extracted(layer);
         }

         return hidden;
      }, false);
   }

   public static void tick(class_310 client) {
      dispatch(() -> {
         for (ModuleListener_T.f<Consumer<class_310>> row : ticks.listeners) {
            row.callback().accept(client);
         }

         return null;
      }, null);
   }

   public static void clientTickStart(class_310 client) {
      dispatch(() -> {
         for (ModuleListener_T.f<Consumer<class_310>> row : clientTickStart.listeners) {
            row.callback().accept(client);
         }

         return null;
      }, null);
   }

   public static void inputPhase(class_310 client) {
      dispatch(() -> {
         for (ModuleListener_T.f<Consumer<class_310>> row : inputPhase.listeners) {
            row.callback().accept(client);
         }

         return null;
      }, null);
   }

   public static boolean sustainUse(class_746 player) {
      return dispatch(() -> {
         for (ModuleListener_T.f<Predicate<class_746>> row : sustain.listeners) {
            if (row.callback().test(player)) {
               return true;
            }
         }

         return false;
      }, false);
   }

   public static boolean scroll(double x, double y) {
      return Double.isFinite(x) && Double.isFinite(y) ? dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.c> row : scroll.listeners) {
            if (row.callback().scroll(x, y)) {
               return true;
            }
         }

         return false;
      }, false) : false;
   }

   public static double fov(double vanilla) {
      return dispatch(() -> {
         double result = vanilla;

         for (ModuleListener_T.f<DoubleUnaryOperator> row : fov.listeners) {
            result = row.callback().applyAsDouble(result);
         }

         if (Double.isFinite(result) && !(result < 0.0) && (result != 0.0 || vanilla == 0.0) && !(result >= 180.0)) {
            return result;
         } else {
            throw new IllegalStateException("Invalid FOV");
         }
      }, vanilla);
   }

   public static double mouse(double vanilla) {
      return dispatch(() -> {
         double result = vanilla;

         for (ModuleListener_T.f<DoubleUnaryOperator> row : mouse.listeners) {
            result = row.callback().applyAsDouble(result);
         }

         if (!Double.isFinite(result)) {
            throw new IllegalStateException("Invalid mouse output");
         } else {
            return result;
         }
      }, vanilla);
   }

   public static boolean hideHand(boolean vanilla) {
      return dispatch(() -> {
         if (vanilla) {
            return true;
         } else {
            for (ModuleListener_T.f<BooleanSupplier> row : hand.listeners) {
               if (row.callback().getAsBoolean()) {
                  return true;
               }
            }

            return false;
         }
      }, vanilla);
   }

   public static void beforeAttack(class_310 client) {
      dispatch(() -> {
         for (ModuleListener_T.f<Consumer<class_310>> row : attacks.listeners) {
            row.callback().accept(client);
         }

         return null;
      }, null);
   }

   public static void disconnected(class_310 client) {
      dispatch(() -> {
         for (ModuleListener_T.f<Consumer<class_310>> row : disconnect.listeners) {
            row.callback().accept(client);
         }

         return null;
      }, null);
      dev.purxiy.loader.fabric.module.ModuleResource.disconnected();
      ModuleShieldHistoryWindow.disconnected();
   }

   public static int repeatUse(int vanilla) {
      return dispatch(() -> {
         int value = vanilla;

         for (ModuleListener_T.f<IntUnaryOperator> row : repeat.listeners) {
            int next = row.callback().applyAsInt(value);
            if (next < 1 || next > value) {
               throw new IllegalStateException("Invalid use interval");
            }

            value = next;
         }

         return value;
      }, vanilla);
   }

   public static class_10185 input(class_10185 vanilla) {
      return dispatch(() -> {
         class_10185 value = vanilla;

         for (ModuleListener_T.f<UnaryOperator<class_10185>> row : input.listeners) {
            value = Objects.requireNonNull(row.callback().apply(value));
         }

         return value;
      }, vanilla);
   }

   public static boolean sprint(class_1309 entity, boolean vanilla) {
      return !class_310.method_1551().method_18854() ? vanilla : dispatch(() -> {
         boolean value = vanilla;

         for (ModuleListener_T.f<ModuleListener_T.x> row : sprint.listeners) {
            value = row.callback().sprint(entity, value);
         }

         return value;
      }, vanilla);
   }

   public static void playerTick(class_746 player) {
      dispatch(() -> {
         for (ModuleListener_T.f<Consumer<class_746>> row : playerTick.listeners) {
            row.callback().accept(player);
         }

         return null;
      }, null);
   }

   public static boolean click(class_636 mode, int menu, int slot, int button, class_1713 type, class_1657 player) {
      return dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.w> row : clicks.listeners) {
            if (row.callback().click(mode, menu, slot, button, type, player)) {
               return true;
            }
         }

         return false;
      }, false);
   }

   public static boolean allowAttackClick(class_310 client) {
      return dispatch(() -> {
         for (ModuleListener_T.f<Predicate<class_310>> row : attackClicks.listeners) {
            if (!row.callback().test(client)) {
               return false;
            }
         }

         return true;
      }, true);
   }

   public static void startAttack(class_310 client) {
      dispatch(() -> {
         for (ModuleListener_T.f<Consumer<class_310>> row : startAttacks.listeners) {
            row.callback().accept(client);
         }

         return null;
      }, null);
   }

   public static void actualAttack(class_1657 player, class_1297 target) {
      dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.z> row : actualAttacks.listeners) {
            row.callback().attack(player, target);
         }

         return null;
      }, null);
   }

   public static void sound(class_6880<class_3414> sound, double x, double y, double z) {
      dispatch(() -> {
         for (ModuleListener_T.f<ModuleListener_T.n> row : sounds.listeners) {
            row.callback().sound(sound, x, y, z);
         }

         return null;
      }, null);
   }

   public static void afterWorld() {
      dispatch(() -> {
         for (ModuleListener_T.f<Runnable> row : afterWorld.listeners) {
            row.callback().run();
         }

         return null;
      }, null);
   }

   @FunctionalInterface
   public interface b {
      void key(int var1, int var2, int var3);
   }

   @FunctionalInterface
   public interface c {
      boolean scroll(double var1, double var3);
   }

   @FunctionalInterface
   public interface d {
      boolean key(int var1, int var2, int var3);
   }

   private static record f<T>(int priority, long sequence, T callback) {
   }

   private static record g(String name, BooleanSupplier active) {
   }

   @FunctionalInterface
   public interface h {
      void button(int var1, int var2);
   }

   @FunctionalInterface
   public interface l {
      boolean extracted(HudLayer var1);
   }

   @FunctionalInterface
   public interface n {
      void sound(class_6880<class_3414> var1, double var2, double var4, double var6);
   }

   private static final class p<T> {
      private List<ModuleListener_T.f<T>> listeners = List.of();

      p() {
         ModuleListener_T.channels.add(this);
      }

      AutoCloseable add(int priority, T callback) {
         ModuleListener_T.owner();
         if (ModuleListener_T.dispatchDepth != 0) {
            throw new IllegalStateException("Hook mutation during dispatch");
         } else if (this.listeners.size() >= 128) {
            throw new IllegalStateException("Game hook limit");
         } else {
            ModuleListener_T.f<T> listener = new ModuleListener_T.f<>(priority, ++ModuleListener_T.sequence, Objects.requireNonNull(callback));
            ArrayList<ModuleListener_T.f<T>> next = new ArrayList<>(this.listeners);
            next.add(listener);
            next.sort(Comparator.<ModuleListener_T.f<T>>comparingInt(ModuleListener_T.f::priority).thenComparingLong(ModuleListener_T.f::sequence));
            this.listeners = List.copyOf(next);
            long identity = listener.sequence();
            return () -> {
               ModuleListener_T.owner();
               if (ModuleListener_T.dispatchDepth != 0) {
                  throw new IllegalStateException("Hook mutation during dispatch");
               } else {
                  this.listeners = this.listeners.stream().filter(row -> row.sequence() != identity).toList();
               }
            };
         }
      }
   }

   @FunctionalInterface
   public interface s {
      void damage(class_1297 var1, int var2);
   }

   @FunctionalInterface
   public interface w {
      boolean click(class_636 var1, int var2, int var3, int var4, class_1713 var5, class_1657 var6);
   }

   @FunctionalInterface
   public interface x {
      boolean sprint(class_1309 var1, boolean var2);
   }

   @FunctionalInterface
   public interface y {
      boolean button(int var1, int var2);
   }

   @FunctionalInterface
   public interface z {
      void attack(class_1657 var1, class_1297 var2);
   }
}
