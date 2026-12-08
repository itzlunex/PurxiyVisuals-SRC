package dev.purxiy.features.halo;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import net.fabricmc.loader.api.FabricLoader;
import javax.annotation.Nullable;

final class HaloDrawFailures {
   @Nullable
   private static final Object g;
   @Nullable
   private static final MethodHandle m;
   private static final String[] a;
   private static final String[] b;

   private HaloDrawFailures() {
   }

   static boolean drawing() {
      if (g != null && m != null) {
         try {
            return (boolean)m.invoke((Object)g);
         } catch (Throwable var3) {
            HaloDrawn.metric("draw_failures");
            return false;
         }
      } else {
         return false;
      }
   }
   static {
      long var7 = 39892103239736L;
      String[] var5 = new String[6];
      int var3 = 0;
      String var2 = "\r«u)§o\u0098:ë+ùÀÅ66ò³ê8æÚýÉ\u0098À·lÉÒ7¥jøÞ\u009b\u0080üDÇ÷'\u000b\f©}½£ë\u00989®ä\u0094\u000elF e\t\u008càJé!å[4\u0081#¸º\u009d§;Øó@\u0090 y\u001e²àø×6tðtÍæû¥8\u009di\u009cFÓ\u009c\"\u008d\u009c\b\u0015Í&ò«3m\u0019#Zk\u007f\u0086¹1\"Ý\u0086~3Sá";
      int var4 = "\r«u)§o\u0098:ë+ùÀÅ66ò³ê8æÚýÉ\u0098À·lÉÒ7¥jøÞ\u009b\u0080üDÇ÷'\u000b\f©}½£ë\u00989®ä\u0094\u000elF e\t\u008càJé!å[4\u0081#¸º\u009d§;Øó@\u0090 y\u001e²àø×6tðtÍæû¥8\u009di\u009cFÓ\u009c\"\u008d\u009c\b\u0015Í&ò«3m\u0019#Zk\u007f\u0086¹1\"Ý\u0086~3Sá"
         .length();
      char var1 = '\r';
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
                     case 0 -> 115;
                     case 1 -> 27;
                     case 2 -> 51;
                     case 3 -> 116;
                     case 4 -> 125;
                     case 5 -> 59;
                     default -> 22;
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
                     b = new String[6];
                     Object var9 = null;
                     MethodHandle var10 = null;
                     FabricLoader var16 = FabricLoader.getInstance();
                     var10001 = 446948700 + (char)-11291;
                     int var39 = -446948700 + -((char)-19605);
                     int var54 = (int)var7;
                     if (var16.isModLoaded("iris")) {
                        try {
                           int var17 = 446948700 + (char)-11285;
                           var10001 = -447079770 - -((char)-2645);
                           int var41 = (int)var7;
                           Class var11 = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
                           var10001 = 446948700 + (char)-11292;
                           int var42 = 447079770 - (char)-3652;
                           int var56 = (int)var7;
                           var9 = var11.getMethod("getInstance").invoke(null);
                           Lookup var18 = MethodHandles.publicLookup();
                           int var43 = 446948700 + (char)-11286;
                           int var57 = 446948700 + (char)-9347;
                           int var58 = (int)var7;
                           var10 = var18.findVirtual(var11, "isRenderingShadowPass", MethodType.methodType(boolean.class));
                        } catch (LinkageError | ReflectiveOperationException var12) {
                           var10001 = 446948700 + (char)-11288;
                           int var40 = 446948700 + (char)-25008;
                           int var55 = (int)var7;
                           dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn("Purxiy could not ask Iris whether it draws its shadows", var12);
                           var9 = null;
                           var10 = null;
                        }
                     }

                     g = var9;
                     m = var10;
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

                  var2 = "E4ØÞ\u000b\u0086)r²ÁðVv\u0087½!";
                  var4 = "E4ØÞ\u000b\u0086)r²ÁðVv\u0087½!".length();
                  var1 = 4;
                  var14 = -1;
            }

            var10000 = var2.substring(++var14, var14 + var1);
            var10001 = 0;
         }
      }
   }

}
