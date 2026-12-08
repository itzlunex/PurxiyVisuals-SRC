package dev.purxiy.loader.fabric.module;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class ModuleShieldHistoryWindow {
   private static class_1657 attackedPlayer;
   private static class_746 clickedPlayer;
   private static class_746 holdingPlayer;
   private static int attackTick;
   private static int clickTick;
   private static class_1297 attackedTarget;
   private static class_1297 brokenShield;
   private static class_1657 brokenPlayer;
   private static int brokenUntil;
   private static boolean down;
   private static boolean beganOnBlock;

   private ModuleShieldHistoryWindow() {
   }

   private static void owner() {
      if (!class_310.method_1551().method_18854()) {
         throw new IllegalStateException("Gameplay history requires the owner thread");
      }
   }

   public static void attacked(class_1657 player) {
      attacked(player, null);
   }

   public static void attacked(class_1657 player, class_1297 target) {
      owner();
      attackedPlayer = player;
      attackedTarget = target;
      attackTick = player.field_6012;
   }

   public static boolean attackedThisTick(class_1657 player) {
      owner();
      return attackedPlayer == player && attackTick == player.field_6012;
   }

   public static int ticksSinceAttack(class_1657 player) {
      owner();
      return attackedPlayer == player ? player.field_6012 - attackTick : Integer.MAX_VALUE;
   }

   public static boolean recentlyHit(class_1657 player, class_1297 target, int window) {
      owner();
      int since = ticksSinceAttack(player);
      return attackedTarget == target && since >= 0 && since <= window;
   }

   public static void shieldBroken(class_1657 player, class_1297 target, int ticks) {
      owner();
      if (ticks >= 0 && ticks <= 1200) {
         brokenPlayer = ticks == 0 ? null : player;
         brokenShield = ticks == 0 ? null : target;
         brokenUntil = player.field_6012 + ticks;
      } else {
         throw new IllegalArgumentException("Shield history window");
      }
   }

   public static boolean shieldStillDown(class_1657 player, class_1297 target) {
      owner();
      return brokenPlayer == player && brokenShield == target && brokenUntil - player.field_6012 > 0;
   }

   public static void clicked(class_746 player) {
      owner();
      clickedPlayer = player;
      clickTick = player.field_6012;
   }

   public static boolean clickedThisTick(class_746 player) {
      owner();
      return clickedPlayer == player && clickTick == player.field_6012;
   }

   public static void observe(class_310 client) {
      owner();
      if (attackedPlayer != client.field_1724 || attackedPlayer != null && client.field_1724.field_6012 - attackTick > 4) {
         attackedPlayer = null;
         attackedTarget = null;
      }

      if (clickedPlayer != client.field_1724) {
         clickedPlayer = null;
      }

      if (brokenPlayer != client.field_1724 || brokenPlayer != null && brokenUntil - client.field_1724.field_6012 <= 0) {
         brokenPlayer = null;
         brokenShield = null;
      }

      if (client.field_1724 != holdingPlayer) {
         holdingPlayer = client.field_1724;
         down = false;
         beganOnBlock = false;
      }
   }

   public static void input(class_310 client) {
      observe(client);
      if (client.field_1724 != null && client.field_1755 == null && client.method_18506() == null && !client.method_1493()) {
         boolean pressed = client.field_1690.field_1886.method_1434();
         if (pressed && !down) {
            boolean var10000;
            label24: {
               if (client.field_1765 instanceof class_3965 hit && hit.method_17783() == class_240.field_1332) {
                  var10000 = true;
                  break label24;
               }

               var10000 = false;
            }

            beganOnBlock = var10000;
         }

         if (!pressed) {
            beganOnBlock = false;
         }

         down = pressed;
      } else {
         down = false;
         beganOnBlock = false;
      }
   }

   public static boolean attackBeganOnBlock() {
      owner();
      return down && beganOnBlock;
   }

   public static void disconnected() {
      owner();
      attackedPlayer = null;
      attackedTarget = null;
      clickedPlayer = null;
      holdingPlayer = null;
      brokenPlayer = null;
      brokenShield = null;
      down = false;
      beganOnBlock = false;
   }
}
