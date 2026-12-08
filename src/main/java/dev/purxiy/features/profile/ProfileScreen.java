package dev.purxiy.features.profile;

import dev.purxiy.loader.fabric.ModuleBridge;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

final class ProfileScreen extends class_437 {
   private final ProfileModule C;
   private static final String[] a;
   private static final String[] b;

   ProfileScreen(ProfileModule var1) {
      super(class_2561.method_43470("Profile"));
      this.C = var1;
   }

   protected void method_25426() {
      this.method_37063(
         dev.purxiy.loader.fabric.FabricCLICK.builder(class_2561.method_43470("Settings"), var1x -> ModuleBridge.settings(this.C.id()))
            .method_46434(this.field_22789 / 2 - 105, this.field_22790 - 29, 100, 20)
            .method_46431()
      );
      this.method_37063(
         dev.purxiy.loader.fabric.FabricCLICK.builder(class_2561.method_43470("Done"), var1x -> this.method_25419())
            .method_46434(this.field_22789 / 2 + 5, this.field_22790 - 29, 100, 20)
            .method_46431()
      );
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      super.method_25394(var1, var2, var3, var4);
      ProfilePlay var7 = ProfileHelper_O.lifetime(ProfileKill.data());
      var1.method_25300(this.field_22793, this.C.displayName(), this.field_22789 / 2, 24, -1385217);
      String[] var10000 = new String[6];
      String var10003 = ProfileHelper_N.duration(var7.A);
      var10000[0] = "Play time: " + var10003;
      var10003 = ProfileHelper_N.distance(var7.j + var7.B + var7.u + var7.J + var7.y + var7.d);
      var10000[1] = "Distance: " + var10003;
      var10000[2] = "Blocks placed: " + var7.t;
      var10000[3] = "Blocks broken: " + var7.E;
      var10000[4] = "Kills: " + var7.k;
      var10000[5] = "Deaths: " + var7.g;
      String[] var8 = var10000;

      for (int var9 = 0; var9 < var8.length; var9++) {
         var1.method_25300(this.field_22793, var8[var9], this.field_22789 / 2, 48 + var9 * 15, -1976338);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {
      this.field_22787.method_1507(ModuleBridge.menu());
   }
   static {
      String[] var5 = new String[9];
      int var3 = 0;
      String var2 = "B\t\u0080\u0093i\u0094àl\nð\\$´\u0012p\u0082æ·°\b£§\\FD39u\u0007¶à\u001d;ÛÎ¨\u000f\u001dÖCWkä¥Í0}^¢ÑI\u0097\u000bïhC\u009aï\u0003^Ù8Dá\u0007ÛôËËxÍÀ";
      int var4 = "B\t\u0080\u0093i\u0094àl\nð\\$´\u0012p\u0082æ·°\b£§\\FD39u\u0007¶à\u001d;ÛÎ¨\u000f\u001dÖCWkä¥Í0}^¢ÑI\u0097\u000bïhC\u009aï\u0003^Ù8Dá\u0007ÛôËËxÍÀ"
         .length();
      char var1 = '\b';
      int var8 = -1;

      label52:
      while (true) {
         String var10000 = var2.substring(++var8, var8 + var1);
         int var10001 = -1;

         while (true) {
            char[] var20;
            label47: {
               char[] var11 = var10000.toCharArray();
               int var10003 = var11.length;
               int var6 = 0;
               var20 = var11;
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 69;
                     case 1 -> 50;
                     case 2 -> 45;
                     case 3 -> 73;
                     case 4 -> 79;
                     case 5 -> 91;
                     default -> 7;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var28 = var20;
                     var10004 = var6;
                  }
               }
            }

            String var35 = new String(var20).intern();
            switch (var10001) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     b = new String[9];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "ýÃ\u0098\u0090\u000féQÝ§¸úß\u001ca\u0019¡á-!C";
                  var4 = "ýÃ\u0098\u0090\u000féQÝ§¸úß\u001ca\u0019¡á-!C".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
