package dev.purxiy.hud;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class HudHelper_C {
   private static final long SECOND = 1000000000L;
   private static final LongArrayFIFOQueue[] CLICKS = new LongArrayFIFOQueue[]{new LongArrayFIFOQueue(), new LongArrayFIFOQueue()};
   public static final float[] FRAME_TIMES = new float[96];
   private static int frameIndex;
   private static float fps = 60.0F;
   private static float fpsTimer;
   private static int fpsFrames;
   private static float fpsAccumulated;
   private static double lastX;
   private static double lastZ;
   private static double lastY;
   private static boolean hasLast;
   private static float speed;
   private static float verticalSpeed;
   private static long sessionStart;
   private static boolean inWorld;

   private HudHelper_C() {
   }

   public static void onClick(int button) {
      if (button >= 0 && button < CLICKS.length) {
         CLICKS[button].enqueue(System.nanoTime());
      }
   }

   public static int cps(int button) {
      LongArrayFIFOQueue queue = CLICKS[button];
      long cutoff = System.nanoTime() - 1000000000L;

      while (!queue.isEmpty() && queue.firstLong() < cutoff) {
         queue.dequeueLong();
      }

      return queue.size();
   }

   public static void frame(float dt) {
      FRAME_TIMES[frameIndex] = dt;
      frameIndex = (frameIndex + 1) % FRAME_TIMES.length;
      fpsTimer += dt;
      fpsFrames++;
      fpsAccumulated += dt;
      if (fpsTimer >= 0.25F) {
         fps = (float)fpsFrames / Math.max(1.0E-4F, fpsAccumulated);
         fpsTimer = 0.0F;
         fpsFrames = 0;
         fpsAccumulated = 0.0F;
      }
   }

   public static int fps() {
      return Math.round(fps);
   }

   public static float frameTime(int age) {
      return FRAME_TIMES[Math.floorMod(frameIndex - 1 - age, FRAME_TIMES.length)];
   }

   public static void tick(class_310 mc) {
      class_746 player = mc.field_1724;
      boolean world = player != null && mc.field_1687 != null;
      if (world && !inWorld) {
         sessionStart = System.currentTimeMillis();
         hasLast = false;
      }

      inWorld = world;
      if (!world) {
         hasLast = false;
         speed = 0.0F;
      } else {
         double x = player.method_23317();
         double y = player.method_23318();
         double z = player.method_23321();
         if (hasLast) {
            double dx = x - lastX;
            double dz = z - lastZ;
            float instant = (float)Math.sqrt(dx * dx + dz * dz) * 20.0F;
            speed = speed + (instant - speed) * 0.5F;
            verticalSpeed = verticalSpeed + ((float)(y - lastY) * 20.0F - verticalSpeed) * 0.5F;
         }

         lastX = x;
         lastY = y;
         lastZ = z;
         hasLast = true;
      }
   }

   public static float speed() {
      return speed;
   }

   public static float verticalSpeed() {
      return verticalSpeed;
   }

   public static long sessionMillis() {
      return inWorld ? System.currentTimeMillis() - sessionStart : 0L;
   }
}
