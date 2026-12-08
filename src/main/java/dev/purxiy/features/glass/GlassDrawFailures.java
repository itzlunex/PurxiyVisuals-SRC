package dev.purxiy.features.glass;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import net.fabricmc.loader.api.FabricLoader;
import javax.annotation.Nullable;

final class GlassDrawFailures {
   @Nullable
   private static final Object H;
   @Nullable
   private static final MethodHandle b;
   private static final String[] a;
   private static final String[] c;

   private GlassDrawFailures() {
   }

   static boolean drawing() {
      if (H != null && b != null) {
         try {
            return (boolean)b.invoke((Object)H);
         } catch (Throwable var3) {
            GlassMirrorCapture.metric("draw_failures");
            return false;
         }
      } else {
         return false;
      }
   }
   static {
      long var7 = 6542066077157L;
      String[] var5 = new String[6];
      int var3 = 0;
      String var2 = "Ý&wãØtÍ\u008f\u001ay?\u009f¡»®V\u0090Gªd{#êbPôÙ¢\u0006\u0080ô¿½¶:\\f\u009ab\u0095!X^ìSce\u001eÒE¾2\u0004VÅ\u0002¨\r\u008dúâK\u000e3\u0004>¢,\u0098{ù6\u0092ì a\u0001\u0087T^Âké\u0092YÄûL\u0007M÷*Ó\u0091/áõ\u0018q_IùRÿ\u001d³æ½»ó~·!Ø\u0006lJåÓw&\tÆÙ\u0018\u008a";
      int var4 = "Ý&wãØtÍ\u008f\u001ay?\u009f¡»®V\u0090Gªd{#êbPôÙ¢\u0006\u0080ô¿½¶:\\f\u009ab\u0095!X^ìSce\u001eÒE¾2\u0004VÅ\u0002¨\r\u008dúâK\u000e3\u0004>¢,\u0098{ù6\u0092ì a\u0001\u0087T^Âké\u0092YÄûL\u0007M÷*Ó\u0091/áõ\u0018q_IùRÿ\u001d³æ½»ó~·!Ø\u0006lJåÓw&\tÆÙ\u0018\u008a"
         .length();
      char var1 = 21;
      int var14 = -1;

      label62:
      while (true) {
         String var10000 = var2.substring(++var14, var14 + var1);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label57: {
               char[] var20 = var10000.toCharArray();
               int var10003 = var20.length;
               int var6 = 0;
               var33 = var20;
               int _vf_len_1 = var10003;
               char[] var46;
               int var10004;
               if (var10003 <= 1) {
                  var46 = var20;
                  var10004 = var6;
               } else {
                  var33 = var20;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label57;
                  }

                  var46 = var20;
                  var10004 = var6;
               }

               while (true) {
                  var46[var10004] = (char)(var46[var10004] ^ switch (var6 % 7) {
                     case 0 -> 86;
                     case 1 -> 8;
                     case 2 -> 16;
                     case 3 -> 94;
                     case 4 -> 66;
                     case 5 -> 110;
                     default -> 88;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var46 = var33;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var46 = var33;
                     var10004 = var6;
                  }
               }
            }

            String var53 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var53;
                  if ((var14 += var1) >= var4) {
                     a = var5;
                     c = new String[6];
                     Object var9 = null;
                     MethodHandle var10 = null;
                     FabricLoader var16 = FabricLoader.getInstance();
                     var10001 = -830852730 + -32169;
                     int var39 = -830852730 + -14840;
                     int var54 = (int)var7;
                     if (var16.isModLoaded("iris")) {
                        try {
                           int var17 = -830852730 + -32174;
                           var10001 = 830852730 + (char)-22876;
                           int var41 = (int)var7;
                           Class var11 = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
                           var10001 = -830852730 + -32170;
                           int var42 = -830852730 + -((char)-29760);
                           int var56 = (int)var7;
                           var9 = var11.getMethod("getInstance").invoke(null);
                           Lookup var18 = MethodHandles.publicLookup();
                           int var43 = -830852730 + -32173;
                           int var57 = -830852730 + -22410;
                           int var58 = (int)var7;
                           var10 = var18.findVirtual(var11, "isRenderingShadowPass", MethodType.methodType(boolean.class));
                        } catch (LinkageError | ReflectiveOperationException var12) {
                           var10001 = -830852730 + -32172;
                           int var40 = -830852730 + -23307;
                           int var55 = (int)var7;
                           RenderBridge.LOGGER.warn("Purxiy could not ask Iris whether it draws its shadows", var12);
                           var9 = null;
                           var10 = null;
                        }
                     }

                     H = var9;
                     b = var10;
                     break label62;
                  }

                  var1 = var2.charAt(var14);
                  break;
               default:
                  var5[var3++] = var53;
                  if ((var14 += var1) < var4) {
                     var1 = var2.charAt(var14);
                     continue label62;
                  }

                  var2 = "\"\u0016³Ò\u000b5¤\u0083K¤ßS\u001cýw&";
                  var4 = "\"\u0016³Ò\u000b5¤\u0083K¤ßS\u001cýw&".length();
                  var1 = 4;
                  var14 = -1;
            }

            var10000 = var2.substring(++var14, var14 + var1);
            var10001 = 0;
         }
      }
   }

}
