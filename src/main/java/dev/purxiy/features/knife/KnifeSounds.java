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
import javax.annotation.Nullable;

public final class KnifeSounds {
   public static final Set<String> f;
   private static final Map<String, class_3414> e;
   private static final Map<String, Long> I;
   private static final boolean n;
   private static final String[] a;
   private static final String[] b;

   private KnifeSounds() {
   }

   @Nullable
   static class_3414 of(KnifeListener_H var0, String var1) {
      class_3414 var2 = e.get(var0.sounds() + "_" + var1);
      return var2 != null ? var2 : e.get(var1);
   }

   public static void play(KnifeListener_H var0, String var1, float var2, float var3, boolean var4) {
      if (var0.soundOn(var4)) {
         class_3414 var7 = of(var0, var1);
         if (var7 != null) {
            long var8 = System.nanoTime();
            Long var10 = I.get(var1);
            if (var10 == null || var8 - var10 >= 35000000L) {
               I.put(var1, var8);
               float var11 = var2 * var0.volume();
               if (!(var11 <= 0.001F)) {
                  if (n) {
                     dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.info("Wield sound: {} {} {}", new Object[]{var7.comp_3319(), var11, var3});
                  }

                  float var12 = 1.0F + (float)ThreadLocalRandom.current().nextDouble(-0.035, 0.035);
                  class_310.method_1551()
                     .method_1483()
                     .method_4873(
                        new class_1109(
                           var7.comp_3319(),
                           class_3419.field_15248,
                           Math.min(1.0F, var11),
                           Math.clamp(var3 * var12, 0.5F, 2.0F),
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
         }
      }
   }
   static {
      long var7 = 60938353716059L;
      String[] var5 = new String[16];
      int var3 = 0;
      String var2 = "\u0094õÍV\u009d\u009b¦²\u008b¬0\n\u00158ýï\u009b¬qQ\u008cq\u0006jw¡«\u0095\\\nà¹\bå9½ºsõ5\u0015!Øì^<ì³Ô5ftY \u0082OOPÝ2ô°\u000b\b,\u0015W\u009aëÙ¼dmÍ\tDÿ\r|pïg\u0015\u0099\tïþ¢7p·\u0000):\u0012\u0083æl\u0012Ôª_vB\"\råõ\u0094ðU±\u0017\u0003v X\u0005uW\\\b·\tÐª\u000e\u0087ùñ®áï\nüì\u001a\u001e\u0092·>\u0080\u0006,\u0004\tïWØ";
      int var4 = "\u0094õÍV\u009d\u009b¦²\u008b¬0\n\u00158ýï\u009b¬qQ\u008cq\u0006jw¡«\u0095\\\nà¹\bå9½ºsõ5\u0015!Øì^<ì³Ô5ftY \u0082OOPÝ2ô°\u000b\b,\u0015W\u009aëÙ¼dmÍ\tDÿ\r|pïg\u0015\u0099\tïþ¢7p·\u0000):\u0012\u0083æl\u0012Ôª_vB\"\råõ\u0094ðU±\u0017\u0003v X\u0005uW\\\b·\tÐª\u000e\u0087ùñ®áï\nüì\u001a\u001e\u0092·>\u0080\u0006,\u0004\tïWØ"
         .length();
      char var1 = 11;
      int var12 = -1;

      label62:
      while (true) {
         String var10000 = var2.substring(++var12, var12 + var1);
         int var10001 = -1;

         while (true) {
            char[] var28;
            label57: {
               char[] var17 = var10000.toCharArray();
               int var10003 = var17.length;
               int var6 = 0;
               var28 = var17;
               int _vf_len_1 = var10003;
               char[] var38;
               int var10004;
               if (var10003 <= 1) {
                  var38 = var17;
                  var10004 = var6;
               } else {
                  var28 = var17;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label57;
                  }

                  var38 = var17;
                  var10004 = var6;
               }

               while (true) {
                  var38[var10004] = (char)(var38[var10004] ^ switch (var6 % 7) {
                     case 0 -> 74;
                     case 1 -> 66;
                     case 2 -> 89;
                     case 3 -> 37;
                     case 4 -> 39;
                     case 5 -> 66;
                     default -> 75;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var38 = var28;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var38 = var28;
                     var10004 = var6;
                  }
               }
            }

            String var45 = new String(var28).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var45;
                  if ((var12 += var1) >= var4) {
                     a = var5;
                     b = new String[16];
                     String[] var14 = new String[12];
                     int var46 = -1357754130 - -12108;
                     int var60 = -1357754130 - -((char)-28741);
                     int var73 = (int)var7;
                     var14[0] = "blade_draw";
                     int var47 = -1357754130 - -12109;
                     var60 = 1357754130 - (char)-22861;
                     var73 = (int)var7;
                     var14[1] = "blade_swish";
                     int var48 = -1357754130 - -12110;
                     var60 = -1357754130 - -((char)-30267);
                     var73 = (int)var7;
                     var14[2] = "blade_hit";
                     int var49 = -1357754130 - -12106;
                     var60 = 1357754130 - (char)-28657;
                     var73 = (int)var7;
                     var14[3] = "heavy_draw";
                     int var50 = -1357754130 - -12112;
                     var60 = -1357754130 - -((char)-31656);
                     var73 = (int)var7;
                     var14[4] = "heavy_swish";
                     int var51 = -1357754130 - -12098;
                     var60 = 1357754130 - 15662;
                     var73 = (int)var7;
                     var14[5] = "heavy_hit";
                     int var52 = -1357754130 - -12104;
                     var60 = -1357754130 - -22955;
                     var73 = (int)var7;
                     var14[6] = "crit";
                     int var53 = -1357754130 - -12102;
                     var60 = -1357754130 - -((char)-22277);
                     var73 = (int)var7;
                     var14[7] = "grip";
                     int var54 = -1357754130 - -12099;
                     var60 = -1357754130 - -23632;
                     var73 = (int)var7;
                     var14[8] = "glint";
                     int var55 = -1357754130 - -12103;
                     var60 = -1357754130 - -12749;
                     var73 = (int)var7;
                     var14[9] = "flick";
                     int var56 = -1357754130 - -12111;
                     var60 = -1357754130 - -24362;
                     var73 = (int)var7;
                     var14[10] = "tool_grab";
                     int var57 = -1357754130 - -12105;
                     var60 = -1357754130 - -24786;
                     var73 = (int)var7;
                     var14[11] = "tool_swish";
                     f = Set.of(var14);
                     e = new HashMap<>();
                     I = new HashMap<>();
                     int var15 = -1357754130 - -12100;
                     var10001 = -1357754130 - -23845;
                     int var34 = (int)var7;
                     var10001 = -1357754130 - -12101;
                     int var35 = 1357754130 - 24025;
                     int var58 = (int)var7;
                     n = "log".equals(System.getProperty("purxiy.wieldSounds"));

                     for (String var10 : f) {
                        int var59 = -1357754130 - -12107;
                        var60 = -1357754130 - -((char)-27741);
                        var73 = (int)var7;
                        e.put(var10, class_3414.method_47908(dev.purxiy.loader.fabric.bridge.RenderBridge.id("wield." + var10)));
                     }

                     break label62;
                  }

                  var1 = var2.charAt(var12);
                  break;
               default:
                  var5[var3++] = var45;
                  if ((var12 += var1) < var4) {
                     var1 = var2.charAt(var12);
                     continue label62;
                  }

                  var2 = "G\u001a;¬D\u0004É4Ë§";
                  var4 = "G\u001a;¬D\u0004É4Ë§".length();
                  var1 = 5;
                  var12 = -1;
            }

            var10000 = var2.substring(++var12, var12 + var1);
            var10001 = 0;
         }
      }
   }

}
