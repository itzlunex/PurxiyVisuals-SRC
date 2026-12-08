package dev.purxiy.features.skins3d;

import dev.purxiy.loader.fabric.ModuleBridge;
import java.io.IOException;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

final class Skins3dScreen extends class_437 {
   private final Skins3DModule w;
   private final Skins3dWardrobe u;
   private final dev.purxiy.ui.canvas.UiCanvas d;
   private float P;
   private float K;
   private float z;
   private boolean A;
   private String a;
   private static final String[] b;
   private static final String[] c;

   Skins3dScreen(Skins3DModule var1) {
      super(class_2561.method_43470("3D Skins Wardrobe"));
      this.d = new dev.purxiy.ui.canvas.UiCanvas();
      this.z = 1.0F;
      this.a = "";
      this.w = var1;
      this.u = new Skins3dWardrobe(var1);
   }

   protected void method_25426() {
      long var1 = 15072207276131L;
      long var3 = var1 ^ 119065487997L;
      this.method_37063(dev.purxiy.loader.fabric.FabricCLICK.builder(class_2561.method_43470("Settings"), var3x -> {
         long var4 = var3 ^ 67299329420465L;
         boolean var6x = false;
         if (this.L(var4)) {
            ModuleBridge.settings(this.w.id());
         }
      }).method_46434(this.field_22789 / 2 - 104, this.field_22790 - 26, 100, 20).method_46431());
      this.method_37063(
         dev.purxiy.loader.fabric.FabricCLICK.builder(class_2561.method_43470("Done"), var1x -> this.method_25419())
            .method_46434(this.field_22789 / 2 + 4, this.field_22790 - 26, 100, 20)
            .method_46431()
      );
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      dev.purxiy.gfx.GfxPurxiyHUD var5 = dev.purxiy.gfx.GfxPurxiyHUD.get();
      dev.purxiy.gfx.GfxAlphaDepth var6 = var5.menuCanvas();
      float var7 = 864.0F;
      this.z = Math.max(0.15F, Math.min((var6.width() - 24.0F) / var7, (var6.height() - var5.fromGui(34.0) - 18.0F) / 474.0F));
      this.P = (var6.width() - var7 * this.z) / 2.0F;
      this.K = 10.0F;
      this.d.begin(var6, var5.time(), var5.delta(), this.u((double)var2), this.j((double)var3), this.A);
      var6.push();

      try {
         var6.translate(this.P, this.K);
         var6.scale(this.z);
         this.u.render(this.d, 0.0F, 0.0F, var7, var3 < this.field_22790 - 32);
      } finally {
         var6.pop();
      }

      super.method_25394(var1, var2, var3, var4);
      if (!this.a.isEmpty()) {
         var1.method_25300(this.field_22793, this.a, this.field_22789 / 2, this.field_22790 - 39, -23626);
      }
   }

   private float u(double var1) {
      return (dev.purxiy.gfx.GfxPurxiyHUD.get().fromGui(var1) - this.P) / this.z;
   }

   private float j(double var1) {
      return (dev.purxiy.gfx.GfxPurxiyHUD.get().fromGui(var1) - this.K) / this.z;
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      if (super.method_25402(var1, var2)) {
         return true;
      } else {
         this.A = this.u.mouseDown(this.u(var1.comp_4798()), this.j(var1.comp_4799()), var1.method_74245());
         return this.A;
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (!this.A) {
         return super.method_25403(var1, var2, var4);
      } else {
         this.u.mouseDrag(this.u(var1.comp_4798()), this.j(var1.comp_4799()));
         return true;
      }
   }

   public boolean method_25406(class_11909 var1) {
      if (!this.A) {
         return super.method_25406(var1);
      } else {
         this.u.mouseUp();
         this.A = false;
         return true;
      }
   }

   private boolean L(long var1) {
      try {
         ModuleBridge.storeSettings(this.w.id(), this.w.values());
         return true;
      } catch (IllegalArgumentException | IOException var4) {
         this.a = "Could not save skin selection.";
         return false;
      }
   }

   public void method_25419() {
      long var1 = 36719781888287L;
      long var3 = var1 ^ 19786247786416L;
      if (this.L(var3)) {
         this.field_22787.method_1507(ModuleBridge.menu());
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25432() {
      this.u.mouseUp();
      this.A = false;
   }
   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "¦\u001aÀ\u008a\u0004\\ô5¨N»/Ð?w¼ëÄ¶0ô²\u000e°d\b&f\u001b\u0081\u0004J~¡\u000f";
      int var4 = "¦\u001aÀ\u008a\u0004\\ô5¨N»/Ð?w¼ëÄ¶0ô²\u000e°d\b&f\u001b\u0081\u0004J~¡\u000f".length();
      char var1 = 30;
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
                     case 0 -> 113;
                     case 1 -> 3;
                     case 2 -> 100;
                     case 3 -> 71;
                     case 4 -> 47;
                     case 5 -> 36;
                     default -> 23;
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
                     b = var5;
                     c = new String[4];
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

                  var2 = "[3lü½ÇfÝ\u0011\u0012\u0083}ÈC\u0085òr<Nå¥Y\bY¾\u0086";
                  var4 = "[3lü½ÇfÝ\u0011\u0012\u0083}ÈC\u0085òr<Nå¥Y\bY¾\u0086".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
