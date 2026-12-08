package dev.purxiy.features.sound;

import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_W;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_310;

public final class SoundPlays {
   private static final float d = 0.6F;
   private static int X;
   private static SoundModule u;
   private static ModuleContext R;
   private static int z;
   private static final String[] a;
   private static final String[] b;

   public static AutoCloseable install(SoundModule var0, ModuleContext var1) {
      u = var0;
      R = var1;
      return FabricListener_W.subscribeDetailed((var0x, var1x, var2) -> {
         try {
            play(SoundMode.valueOf(var0x), var1x, var2);
         } catch (IllegalArgumentException ignored) {
         }
      });
   }

   private SoundPlays() {
   }

   public static void play(SoundMode var0) {
      play(var0, 1.0F, 1.0F);
   }

   public static void play(SoundMode var0, float var1) {
      play(var0, var1, 1.0F);
   }

   public static void play(SoundMode var0, float var1, float var2) {
      long var3 = 102630088780261L;
      long var10001 = var3 ^ 68168217942168L;
      int var5 = (int)((var3 ^ 68168217942168L) >>> 48);
      int var6 = (int)((var3 ^ 68168217942168L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      SoundModule var8 = u;
      if (var8.F.enabled() && L(var8, var0.F, (char)var5, var6, (short)var7)) {
         long var9 = System.nanoTime();
         long var11 = var9 - var0.H;
         if (var11 >= var0.U) {
            var0.H = var9;
            if (var0 == SoundMode.e) {
               X = var11 < 220000000L ? Math.min(X + 1, 6) : 0;
               var2 *= 1.0F / (1.0F + (float)X * 0.35F);
            }

            float var13 = var0.w * var2 * (float)(var8.A.get() / 0.6F);
            if (!(var13 <= 0.001F)) {
               float var14 = var0.x > 0.0F ? (float)ThreadLocalRandom.current().nextDouble((double)(-var0.x), (double)var0.x) : 0.0F;
               float var15 = Math.max(0.5F, Math.min(2.0F, var1 * (1.0F + var14)));
               int var16 = 1845203460 + (char)-11134;
               R.metric("plays", (double)(++z));
               int var17 = 1845203460 + (char)-11133;
               R.metric("gain", (double)Math.min(1.0F, var13));
               int var18 = 1845203460 + (char)-11135;
               R.metric("pitch", (double)var15);
               class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var0.v, var15, Math.min(1.0F, var13)));
            }
         }
      }
   }

   private static boolean L(SoundModule var0, SoundMode.y var1, char var2, int var3, short var4) {

      return switch (var1) {
         case r -> var0.N.enabled();
         case X -> var0.Z.enabled();
         case c -> var0.J.enabled();
         case b -> true;
      };
   }
   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "\u009b\u009e7\u00ad\u0005ÇsA«3\u0005´Õ:Àð";
      int var4 = "\u009b\u009e7\u00ad\u0005ÇsA«3\u0005´Õ:Àð".length();
      char var1 = 4;
      int var0 = -1;

      while (true) {
         char[] var16;
         label38: {
            char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
            int var10003 = var10001.length;
            int var6 = 0;
            var16 = var10001;
            int var10 = var10003;
            char[] var23;
            int var10004;
            if (var10003 <= 1) {
               var23 = var10001;
               var10004 = var6;
            } else {
               var16 = var10001;
               var10 = var10003;
               if (var10003 <= var6) {
                  break label38;
               }

               var23 = var10001;
               var10004 = var6;
            }

            while (true) {
               var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                  case 0 -> 38;
                  case 1 -> 32;
                  case 2 -> 98;
                  case 3 -> 89;
                  case 4 -> 105;
                  case 5 -> 65;
                  default -> 31;
               });
               var6++;
               if (var10 == 0) {
                  var10004 = var10;
                  var23 = var16;
               } else {
                  if (var10 <= var6) {
                     break;
                  }

                  var23 = var16;
                  var10004 = var6;
               }
            }
         }

         String var30 = new String(var16).intern();
         byte var14 = -1;
         var5[var3++] = var30;
         if ((var0 += var1) >= var4) {
            a = var5;
            b = new String[3];
            break;
         }

         var1 = var2.charAt(var0);
      }
   }

}
