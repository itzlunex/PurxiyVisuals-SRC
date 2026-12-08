package dev.purxiy.hud;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class HudWatermark {
   private static final List<String> ORDER = List.of(
      "watermark",
      "active_modules",
      "fps",
      "coordinates",
      "keystrokes",
      "direction",
      "armor_status",
      "potion_effects",
      "notifications",
      "cps",
      "speed",
      "ping",
      "clock",
      "memory",
      "session_time",
      "server_info",
      "freecam_speed",
      "radar",
      "region_map",
      "staff_list",
      "target_hud"
   );
   private static final Map<String, HudWatermark.h> boxes = new HashMap<>();
   private static long laidOutFrame = Long.MIN_VALUE;

   private HudWatermark() {
   }

   static void measure(String id, long frame, float x, float y, float width, float height, float canvasHeight, boolean placed) {
      boxes.put(id, new HudWatermark.h(id, frame, x, y, width, height, canvasHeight, placed));
      laidOutFrame = Long.MIN_VALUE;
   }

   static void position(String id, long frame, float[] result) {
      if (laidOutFrame != frame) {
         layout(frame);
      }

      HudWatermark.h box = boxes.get(id);
      if (box != null && box.frame == frame) {
         result[0] = box.x;
         result[1] = box.y;
      } else {
         throw new IllegalStateException("HUD was not measured before rendering");
      }
   }

   private static void layout(long frame) {
      List<HudWatermark.h> ordered = boxes.values().stream().filter(box -> box.frame == frame).sorted(Comparator.<HudWatermark.h>comparingInt(box -> {
         int index = ORDER.indexOf(box.id);
         return index < 0 ? ORDER.size() : index;
      }).thenComparing(box -> box.id)).toList();

      for (HudWatermark.h box : ordered) {
         box.x = box.baseX;
         box.y = box.baseY;
      }

      if (!dev.purxiy.loader.fabric.bridge.RenderBridge.hudLook().noOverlap()) {
         laidOutFrame = frame;
      } else {
         for (int i = 0; i < ordered.size(); i++) {
            HudWatermark.h element = ordered.get(i);
            if (!element.placed) {
               boolean up = element.y + element.height / 2.0F > element.canvasHeight / 2.0F;

               for (int pass = 0; pass < ordered.size(); pass++) {
                  boolean moved = false;

                  for (int j = 0; j < ordered.size(); j++) {
                     HudWatermark.h other = ordered.get(j);
                     if (i != j
                        && (j < i || other.placed)
                        && element.x < other.x + other.width + 3.0F
                        && element.x + element.width + 3.0F > other.x
                        && element.y < other.y + other.height + 3.0F
                        && element.y + element.height + 3.0F > other.y) {
                        element.y = up ? other.y - element.height - 3.0F : other.y + other.height + 3.0F;
                        moved = true;
                     }
                  }

                  if (!moved) {
                     break;
                  }
               }

               element.y = Math.max(6.0F, Math.min(element.canvasHeight - 6.0F - element.height, element.y));
            }
         }

         laidOutFrame = frame;
      }
   }

   static void remove(String id) {
      boxes.remove(id);
      laidOutFrame = Long.MIN_VALUE;
   }

   private static final class h {
      final String id;
      final long frame;
      final float baseX;
      final float baseY;
      final float width;
      final float height;
      final float canvasHeight;
      final boolean placed;
      float x;
      float y;

      h(String id, long frame, float x, float y, float width, float height, float canvasHeight, boolean placed) {
         this.id = id;
         this.frame = frame;
         this.baseX = x;
         this.baseY = y;
         this.width = width;
         this.height = height;
         this.canvasHeight = canvasHeight;
         this.placed = placed;
      }
   }
}
