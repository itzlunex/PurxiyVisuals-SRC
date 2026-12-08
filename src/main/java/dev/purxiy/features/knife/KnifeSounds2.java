package dev.purxiy.features.knife;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

public final class KnifeSounds2 {
   public static final Set<String> Q;
   private static final Map<String, class_3414> b;
   private static final Map<String, Long> v;
   private static final String[] a;
   private static final String[] c;
   private static final long d;

   private KnifeSounds2() {
   }

   public static void play(KnifeDraw2.Inner_i var0) {
      play(var0.sound(), var0.volume(), var0.pitch());
   }

   public static void play(String var0, float var1, float var2) {
      long var3 = 105592135702444L;
      long var10001 = var3 ^ 62567339031592L;
      int var5 = (int)((var3 ^ 62567339031592L) >>> 32);
      int var6 = (int)((var3 ^ 62567339031592L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      if (KnifeSounds3.Z.H.enabled()) {
         P(var0, var1, var5, (short)var6, var2, var7);
      }
   }

   public static void attack(String var0, float var1, float var2) {
      long var3 = 19908592919369L;
      long var10001 = var3 ^ 82419770378445L;
      int var5 = (int)((var3 ^ 82419770378445L) >>> 32);
      int var6 = (int)((var3 ^ 82419770378445L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      int var8 = -1419488100 + -2460;
      if (!KnifeSounds3.Z.B.is("Sword")) {
         P(var0, var1, var5, (short)var6, var2, var7);
      }
   }

   private static void P(String var0, float var1, int var2, short var3, float var4, int var5) {
      KnifeModule var9 = KnifeSounds3.Z;
      boolean var8 = false;
      class_3414 var10 = b.get(var0);
      if (var10 != null) {
         long var11 = System.nanoTime();
         Long var13 = v.get(var0);
         if (!var8 && var2 > 0) {
            if (var13 != null && var11 - var13 < d) {
               return;
            }

            v.put(var0, var11);
         }

         float var14 = var1 * var9.w.get().floatValue();
         float var10000 = var14;
         if (!var8) {
            float var10001 = 0.001F;
            if (var2 > 0) {
               if (var14 <= 0.001F) {
                  return;
               }

               var10000 = 1.0F;
               var10001 = (float)ThreadLocalRandom.current().nextDouble(-0.035, 0.035);
            }

            var10000 += var10001;
         }

         float var15 = var10000;
         class_310.method_1551()
            .method_1483()
            .method_4873(
               new class_1109(
                  var10.comp_3319(),
                  class_3419.field_15248,
                  Math.min(1.0F, var14),
                  Math.clamp(var4 * var15, 0.5F, 2.0F),
                  class_1113.method_43221(),
                  false,
                  0,
                  class_1114.field_5478,
                  0.0,
                  0.0,
                  0.0,
                  true
               )
            );
      }
   }
   static {
      long var7 = 120262534679220L;
      String[] var5 = new String[17];
      int var3 = 0;
      String var2 = "áagt\t3\u0086\tã\t.\u0087C+\u0004%h\u0010V\u0005C<!}à\u0003òar\u0005x\u008ed*\u0082\u0005\"Û\u0005ùm\u0005¢:üyå\u0005ê\t\u001b\u001f\u0019\u0004ÎémÜ\u0005G »\u0096¹\u0006Zã\u0019©ê\t\u0005lcÄ\u008bS\u00060öÍÄ Ê\u0004oê\u0082n";
      int var4 = "áagt\t3\u0086\tã\t.\u0087C+\u0004%h\u0010V\u0005C<!}à\u0003òar\u0005x\u008ed*\u0082\u0005\"Û\u0005ùm\u0005¢:üyå\u0005ê\t\u001b\u001f\u0019\u0004ÎémÜ\u0005G »\u0096¹\u0006Zã\u0019©ê\t\u0005lcÄ\u008bS\u00060öÍÄ Ê\u0004oê\u0082n"
         .length();
      char var1 = 4;
      int var12 = -1;

      label65:
      while (true) {
         String var10000 = var2.substring(++var12, var12 + var1);
         int var10001 = -1;

         while (true) {
            char[] var26;
            label60: {
               char[] var16 = var10000.toCharArray();
               int var10003 = var16.length;
               int var6 = 0;
               var26 = var16;
               int _vf_len_1 = var10003;
               char[] var35;
               int var10004;
               if (var10003 <= 1) {
                  var35 = var16;
                  var10004 = var6;
               } else {
                  var26 = var16;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label60;
                  }

                  var35 = var16;
                  var10004 = var6;
               }

               while (true) {
                  var35[var10004] = (char)(var35[var10004] ^ switch (var6 % 7) {
                     case 0 -> 74;
                     case 1 -> 107;
                     case 2 -> 116;
                     case 3 -> 125;
                     case 4 -> 102;
                     case 5 -> 23;
                     default -> 17;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var35 = var26;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var35 = var26;
                     var10004 = var6;
                  }
               }
            }

            String var42 = new String(var26).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var42;
                  if ((var12 += var1) >= var4) {
                     a = var5;
                     c = new String[17];
                     long var32 = 120262569673844L ^ var7;
                     byte var23 = -1;
                     d = var32;
                     String[] var14 = new String[15];
                     int var43 = 844615080 - 27310;
                     int var59 = -844615080 - -((char)-24658);
                     int var75 = (int)var7;
                     var14[0] = "draw";
                     int var44 = 844615080 - 27309;
                     var59 = -844615080 - -((char)-15414);
                     var75 = (int)var7;
                     var14[1] = "swish";
                     int var45 = 844615080 - 27315;
                     var59 = -844615080 - -((char)-25042);
                     var75 = (int)var7;
                     var14[2] = "whoosh";
                     int var46 = 844615080 - 27319;
                     var59 = 844615080 - 22835;
                     var75 = (int)var7;
                     var14[3] = "toss";
                     int var47 = 844615080 - 27320;
                     var59 = -844615080 - -((char)-17669);
                     var75 = (int)var7;
                     var14[4] = "catch";
                     int var48 = 844615080 - 27311;
                     var59 = -844615080 - -28908;
                     var75 = (int)var7;
                     var14[5] = "ringcatch";
                     int var49 = 844615080 - 27313;
                     var59 = 844615080 - 20826;
                     var75 = (int)var7;
                     var14[6] = "click";
                     int var50 = 844615080 - 27314;
                     var59 = -844615080 - -((char)-29448);
                     var75 = (int)var7;
                     var14[7] = "ring";
                     int var51 = 844615080 - 27318;
                     var59 = -844615080 - -((char)-27766);
                     var75 = (int)var7;
                     var14[8] = "clack";
                     int var52 = 844615080 - 27305;
                     var59 = 844615080 - (char)-16391;
                     var75 = (int)var7;
                     var14[9] = "latch";
                     int var53 = 844615080 - 27328;
                     var59 = -844615080 - -((char)-25443);
                     var75 = (int)var7;
                     var14[10] = "tap";
                     int var54 = 844615080 - 27306;
                     var59 = -844615080 - -((char)-17281);
                     var75 = (int)var7;
                     var14[11] = "slash";
                     int var55 = 844615080 - 27316;
                     var59 = 844615080 - 21109;
                     var75 = (int)var7;
                     var14[12] = "swing";
                     int var56 = 844615080 - 27308;
                     var59 = 844615080 - 21524;
                     var75 = (int)var7;
                     var14[13] = "hit";
                     int var57 = 844615080 - 27312;
                     var59 = 844615080 - 29777;
                     var75 = (int)var7;
                     var14[14] = "crit";
                     Q = Set.of(var14);
                     b = new HashMap<>();
                     v = new HashMap<>();

                     for (String var10 : Q) {
                        int var58 = 844615080 - 27317;
                        var59 = 844615080 - (char)-31748;
                        var75 = (int)var7;
                        b.put(var10, class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("knife." + var10)));
                     }

                     break label65;
                  }

                  var1 = var2.charAt(var12);
                  break;
               default:
                  var5[var3++] = var42;
                  if ((var12 += var1) < var4) {
                     var1 = var2.charAt(var12);
                     continue label65;
                  }

                  var2 = "Q3qôé\u0003m\u001c\u001a";
                  var4 = "Q3qôé\u0003m\u001c\u001a".length();
                  var1 = 5;
                  var12 = -1;
            }

            var10000 = var2.substring(++var12, var12 + var1);
            var10001 = 0;
         }
      }
   }

}
