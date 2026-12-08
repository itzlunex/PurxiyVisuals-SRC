package dev.purxiy.features.knife;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1060;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class KnifeHelper_K {
   private static final class_2960 G;
   private static final Map<KnifeCamos.Camo, class_2960> j;
   private static final Map<KnifeCamos.Camo, class_2960> a;

   private KnifeHelper_K() {
   }

   public static class_2960 atlas(KnifeCamos.Camo var0) {
      return var0 == null ? G : j.get(var0);
   }

   public static class_2960 swatch(KnifeCamos.Camo var0) {
      return a.get(var0);
   }

   static void release() {
      class_1060 var0 = class_310.method_1551().method_1531();

      for (class_2960 var2 : j.values()) {
         var0.method_4615(var2);
      }

      for (class_2960 var4 : a.values()) {
         var0.method_4615(var4);
      }

      var0.method_4615(G);
      j.clear();
      a.clear();
   }
   static {
      _vf_static: {
      char[] var10001 = "\u0003\u0004|2\tei\u0004No(\u0015qiX\u0016l/\br\"\u0007\u000fc".toCharArray();
      int var10003 = var10001.length;
      int var1 = 0;
      char[] var20 = var10001;
      int var13 = var10003;
      char[] var26;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var26 = var10001;
         var10004 = var1;
         var10005 = var10001[var1];
         switch (var1 % 7) {
            case 0:
               var10006 = 119;
               break;
            case 1:
               var10006 = 97;
               break;
            case 2:
               var10006 = 4;
               break;
            case 3:
               var10006 = 70;
               break;
            case 4:
               var10006 = 124;
               break;
            case 5:
               var10006 = 23;
               break;
            default:
               var10006 = 12;
         }
      } else {
         var20 = var10001;
         var13 = var10003;
         if (var10003 <= var1) {
            String var34 = new String(var10001).intern();
            byte var18 = -1;
            String var7 = var34;
            G = dev.purxiy.loader.fabric.bridge.RenderBridge.id(var7);
            j = new HashMap<>();
            a = new HashMap<>();

            for (int var8 = 0; var8 < 5; var8++) {
               for (KnifeCamos.Camo var10 : KnifeCamos.forModel(var8)) {
                  j.put(var10, dev.purxiy.loader.fabric.bridge.RenderBridge.id(var10.texture()));
                  a.put(var10, dev.purxiy.loader.fabric.bridge.RenderBridge.id(var10.swatch()));
               }
            }

            break _vf_static;
         }

         var26 = var10001;
         var10004 = var1;
         var10005 = var10001[var1];
         switch (var1 % 7) {
            case 0:
               var10006 = 119;
               break;
            case 1:
               var10006 = 97;
               break;
            case 2:
               var10006 = 4;
               break;
            case 3:
               var10006 = 70;
               break;
            case 4:
               var10006 = 124;
               break;
            case 5:
               var10006 = 23;
               break;
            default:
               var10006 = 12;
         }
      }

      while (true) {
         var26[var10004] = (char)(var10005 ^ var10006);
         var1++;
         if (var13 == 0) {
            var10004 = var13;
            var26 = var20;
            var10005 = var20[var13];
            switch (var1 % 7) {
               case 0:
                  var10006 = 119;
                  break;
               case 1:
                  var10006 = 97;
                  break;
               case 2:
                  var10006 = 4;
                  break;
               case 3:
                  var10006 = 70;
                  break;
               case 4:
                  var10006 = 124;
                  break;
               case 5:
                  var10006 = 23;
                  break;
               default:
                  var10006 = 12;
            }
         } else {
            if (var13 <= var1) {
               String var33 = new String(var20).intern();
               byte var17 = -1;
               String var0 = var33;
               G = dev.purxiy.loader.fabric.bridge.RenderBridge.id(var0);
               j = new HashMap<>();
               a = new HashMap<>();

               for (int var4 = 0; var4 < 5; var4++) {
                  for (KnifeCamos.Camo var6 : KnifeCamos.forModel(var4)) {
                     j.put(var6, dev.purxiy.loader.fabric.bridge.RenderBridge.id(var6.texture()));
                     a.put(var6, dev.purxiy.loader.fabric.bridge.RenderBridge.id(var6.swatch()));
                  }
               }

               break _vf_static;
            }

            var26 = var20;
            var10004 = var1;
            var10005 = var20[var1];
            switch (var1 % 7) {
               case 0:
                  var10006 = 119;
                  break;
               case 1:
                  var10006 = 97;
                  break;
               case 2:
                  var10006 = 4;
                  break;
               case 3:
                  var10006 = 70;
                  break;
               case 4:
                  var10006 = 124;
                  break;
               case 5:
                  var10006 = 23;
                  break;
               default:
                  var10006 = 12;
            }
         }
      }
   
      }
   }
}
