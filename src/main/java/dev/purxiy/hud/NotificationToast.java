package dev.purxiy.hud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class NotificationToast {
   public static final int MAX = 4;
   static final List<NotificationToast.p> TOASTS = new ArrayList<>();

   public static void clear() {
      TOASTS.clear();
   }

   private NotificationToast() {
   }

   public static void push(String title, String message, String icon, boolean positive) {
      push(title, message, icon, positive, 0.0F);
   }

   public static void push(String title, String message, String icon, boolean positive, float seconds) {
      float now = dev.purxiy.gfx.GfxPurxiyHUD.get().time();
      TOASTS.removeIf(toast -> toast.title().equals(title));
      TOASTS.addFirst(new NotificationToast.p(title, message, icon, positive, now, seconds));

      while (TOASTS.size() > 4) {
         TOASTS.removeLast();
      }
   }

   public static List<NotificationToast.p> toasts() {
      return Collections.unmodifiableList(TOASTS);
   }

   public static void prune(float now, float lifetime) {
      TOASTS.removeIf(toast -> now - toast.createdAt() > toast.lifetime(lifetime) + 0.6F);
   }

   public static record p(String title, String message, String icon, boolean positive, float createdAt, float life) {
      public p(String title, String message, String icon, boolean positive, float createdAt) {
         this(title, message, icon, positive, createdAt, 0.0F);
      }

      public float lifetime(float duration) {
         return Math.max(duration, this.life);
      }
   }
}
