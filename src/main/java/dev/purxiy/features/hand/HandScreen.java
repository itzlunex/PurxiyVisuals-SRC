package dev.purxiy.features.hand;

import dev.purxiy.core.setting.NumberSetting;
import dev.purxiy.core.setting.IntSetting;
import dev.purxiy.core.setting.Setting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.gfx.GfxAlphaDepth;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_357;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_3675.class_307;
import net.minecraft.class_4185.class_7840;

final class HandScreen extends class_437 {
   private final HandMovementModule E;
   private final HandHandStudio L;
   private final UiCanvas t = new UiCanvas();
   private final List<Runnable> p = new ArrayList<>();
   private List<Setting<?>> q = List.of();
   private List<Setting<?>> I = List.of();
   private IntSetting T;
   private int Y;
   private int r;
   private int U;
   private int s;
   private boolean f;
   private boolean M;
   private boolean C;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   HandScreen(HandMovementModule var1, HandHandStudio var2) {
      super(class_2561.method_43470(var2.title()));
      this.E = var1;
      this.L = var2;
   }

   protected void method_25426() {
      long var1 = 67018858666165L;
      long var3 = var1 ^ 120271951160165L;
      if (!this.M) {
         this.L.setOpen(true);
         this.M = true;
      }

      this.Y(var3);
   }

   private List<Setting<?>> K() {
      return this.E.settings().stream().filter(Setting::visible).toList();
   }

   private void Y(long var1) {
      int var37 = 0;
      boolean var4x = false;
      int var1x = 0;
      int var2 = 0;
      int var3x = 0;
      int var3;
      int var4;
      int var5;
      int var6;
      int var7;
      int var8;
      int var9;
      int var10;
      int var11;
      int var12;
      int var13;
      int var14;
      long var15;
      long var17;
      boolean var19;
      int var47;
      HandScreen var10000;
      label74: {
         long var10001 = var1 ^ 13983934603577L;
         var3 = (int)((var1 ^ 13983934603577L) >>> 48);
         var4 = (int)((var1 ^ 13983934603577L) << 16 >>> 48);
         var5 = (int)(var10001 << 32 >>> 32);
         long var42 = var1 ^ 102750575225057L;
         var6 = (int)((var1 ^ 102750575225057L) >>> 48);
         var7 = (int)((var1 ^ 102750575225057L) << 16 >>> 32);
         var8 = (int)(var42 << 48 >>> 48);
         long var43 = var1 ^ 9955389184162L;
         var9 = (int)((var1 ^ 9955389184162L) >>> 48);
         var10 = (int)((var1 ^ 9955389184162L) << 16 >>> 48);
         var11 = (int)(var43 << 32 >>> 32);
         long var44 = var1 ^ 124983603530718L;
         var12 = (int)((var1 ^ 124983603530718L) >>> 32);
         var13 = (int)((var1 ^ 124983603530718L) << 32 >>> 48);
         var14 = (int)(var44 << 48 >>> 48);
         var15 = var1 ^ 5442125058913L;
         var17 = var1 ^ 113934489171400L;
         this.method_37067();
         this.p.clear();
         this.T = null;
         this.q = this.K();
         this.f = this.L.dock().right();
         var19 = false;
         var10000 = this;
         int var45 = 9671;
         long var10002 = 4283790769076231255L ^ var1;
         var45 = 200;
         short var62 = 4079;
         long var10003 = 7999848116442429052L ^ var1;
         int var63 = Math.max(84, this.field_22789 / 3);
         if (!var19) {
            this.U = Math.min(200, var63);
            var10000 = this;
            if (!this.f) {
               var47 = a(22065, 340688819129364388L ^ var1);
               break label74;
            }

            var45 = this.field_22789 - this.U;
            short var64 = 10841;
            var10003 = 8884117531506234315L ^ var1;
            var63 = 8;
         }

         var47 = var45 - var63;
      }

      var10000.r = var47;
      int var48 = 20651;
      long var65 = 1935527083277429041L ^ var1;
      int var78 = 20073;
      long var10004 = 1155428632818006001L ^ var1;
      int var66 = this.field_22790 - 61;
      var78 = (short)7363;
      var10004 = 8038521132494054743L ^ var1;
      int var20 = Math.max(1, Math.min(11, var66 / 22));
      short var35 = 7949;
      int var21 = Math.max(0, (this.q.size() - 1) / var20);
      long var49 = 7663372252511823506L ^ var1;
      this.Y = Math.clamp((long)this.Y, 0, var21);
      this.I = this.q.subList(this.Y * var20, Math.min(this.q.size(), (this.Y + 1) * var20));
      var48 = this.U / 2;
      short var67 = 3949;
      long var80 = 3490705355400509178L ^ var1;
      int var22 = Math.max(38, var48 - 6);
      int var23 = this.r + this.U - var22 - 5;
      int var24 = 0;

      Object var25;
      label77: {
         while (true) {
            if (var24 < this.I.size()) {
               var25 = this.I.get(var24);
               short var36 = 24428;
               long var51 = 5792008372872455915L ^ var1;
               short var52 = 22635;
               var65 = 6095642791202791922L ^ var1;
               int var26 = 29 + 22 * var24;
               Objects.requireNonNull(var25);
               var37 = 0;
               if (var19) {
                  break;
               }

               label61: {
                  label60: {
                     label59: {
                        label58: {
                           Object var38 = var25;
                           if (!var19) {
                              switch (var25) {
                                 case dev.purxiy.core.setting.NumberSetting var92:
                                    var38 = var25;
                                    break;
                                 case dev.purxiy.core.setting.BooleanSetting var93:
                                    break label58;
                                 case dev.purxiy.core.setting.ModeSetting var94:
                                    break label59;
                                 case dev.purxiy.core.setting.IntSetting var95:
                                    break label60;
                                 default:
                                    break label77;
                              }
                           }

                           NumberSetting var29 = (NumberSetting)var38;
                           HandScreen.g var30 = new HandScreen.g(var23, var26, var22, var29);
                           this.method_37063(var30);
                           this.p.add(var30::refresh);
                           if (!var19) {
                              break label61;
                           }
                        }

                        dev.purxiy.core.setting.BooleanSetting var34 = (dev.purxiy.core.setting.BooleanSetting)var25;
                        this.c(
                           var23,
                           var26,
                           var22,
                           () -> {
                              long var4k = (long)var1x << 48 | (long)var2 << 48 >>> 16 | (long)var11 << 32 >>> 32;
                              return class_2561.method_43470(
                                 var34.enabled()
                                    ? a(516022590 - (char)-5325, 516022590 - (char)-7602, (int)var4k)
                                    : a(516022590 - (char)-5323, 515891520 + (char)-18749, (int)var4k)
                              );
                           },
                           (char)var3,
                           (char)var4,
                           var5,
                           var34::toggle
                        );
                        if (!var19) {
                           break label61;
                        }
                     }

                     ModeSetting var31 = (ModeSetting)var25;
                     this.c(
                        var23,
                        var26,
                        var22,
                        () -> class_2561.method_43470(this.field_22793.method_27523(var31.get(), var22 - a(16755, 3669808754052623236L ^ var15))),
                        (char)var3,
                        (char)var4,
                        var5,
                        () -> var31.select(var31.index() + 1)
                     );
                     if (!var19) {
                        break label61;
                     }
                  }

                  IntSetting var32 = (IntSetting)var25;
                  this.c(var23, var26, var22, () -> {
                     boolean _l_var4x = false;
                     IntSetting var10000x = this.T;
                     if (var17 > 1L) {
                        if (this.T == var32) {
                           return class_2561.method_43470(a(-2056357230 + -7986, -2056357230 + -16507, (int)var17));
                        }

                        var10000x = var32;
                     }

                     int var5x = var10000x.get();
                     if (var17 >= 1L) {
                        if (var5x >= 0) {
                           return class_307.field_1668.method_1447(var32.get()).method_27445();
                        }

                        var5x = -2056357230 + -7979;
                     }

                     return class_2561.method_43470(a(var5x, -2056357230 + -28239, (int)var17));
                  }, (char)var3, (char)var4, var5, () -> this.T = var32);
                  if (var19) {
                     break label77;
                  }
               }

               var24++;
               if (!var19) {
                  continue;
               }
            }

            short var39 = 3484;
            long var53 = 213882133855204359L ^ var1;
            short var54 = 22635;
            var65 = 6095642791202791922L ^ var1;
            var24 = 29 + 22 * this.I.size();
            var54 = 27851;
            var65 = 1643025600016291159L ^ var1;
            var37 = (this.U - 14) / 2;
            break;
         }

         int var33 = var37;
         var48 = -173012400 + -((char)-25680);
         int var72 = 173012400 + (char)-22341;
         var78 = (int)var1;
         class_7840 var57 = dev.purxiy.loader.fabric.FabricCLICK.builder(class_2561.method_43470("Previous"), _l_var4x -> {
            long var5x = (long)var1x << 48 | (long)var7 << 32 >>> 16 | (long)var3x << 48 >>> 48;
            long var7x = var5x ^ 94774343501180L;
            this.T(var7x, -1);
         });
         int var73 = this.r + 5;
         short var89 = 25361;
         long var10006 = 1568893358520375959L ^ var1;
         class_4185 var40 = (class_4185)this.method_37063(var57.method_46434(var73, var24, var33, 20).method_46431());
         var48 = this.Y;
         if (!var19) {
            var48 = ((this.Y > 0 ? 1 : 0));
         }

         var40.field_22763 = ((var48) != 0);
         var48 = -173012400 + -((char)-25694);
         int var74 = -173012400 + -((char)-24410);
         var78 = (int)var1;
         class_7840 var60 = dev.purxiy.loader.fabric.FabricCLICK.builder(class_2561.method_43470("Next"), _l_var4x -> {
            long var5x = (long)var12 << 32 | (long)var2 << 48 >>> 32 | (long)var3x << 48 >>> 48;
            long var7x = var5x ^ 135158994298435L;
            this.T(var7x, 1);
         });
         short var84 = 16321;
         var10004 = 6491704429473613404L ^ var1;
         int var75 = this.r + 9 + var33;
         var89 = 25361;
         var10006 = 1568893358520375959L ^ var1;
         class_4185 var41 = (class_4185)this.method_37063(var60.method_46434(var75, var24, var33, 20).method_46431());
         var48 = this.Y;
         if (!var19) {
            var48 = ((this.Y < var21 ? 1 : 0));
         }

         var41.field_22763 = ((var48) != 0);
         short var76 = 32625;
         long var85 = 1735858331555890912L ^ var1;
         this.s = var24 + 25;
         return;
      }

      String var69 = ((Setting)var25).id();
      var78 = -173012400 + -((char)-25693);
      int var87 = -173012400 + -((char)-272);
      throw new IllegalStateException("Unsupported Hand Studio setting: " + var69);
   }

   private void c(int var1, int var2, int var3, Supplier var4, char var5, char var6, int var7, Runnable var8) {
      long var9 = (long)var5 << 48 | (long)var6 << 48 >>> 16 | (long)var7 << 32 >>> 32;
      class_4185 var11 = dev.purxiy.loader.fabric.FabricCLICK.builder((class_2561)var4.get(), var1x -> var8.run())
         .method_46434(var1, var2, var3, a(9512, 6704534851986439567L ^ var9))
         .method_46431();
      this.method_37063(var11);
      this.p.add(() -> var11.method_25355((class_2561)var4.get()));
   }

   private void T(long var1, int var3) {
      long var4 = var1 ^ 12374415076765L;
      this.Y += var3;
      this.Y(var4);
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      long var5 = 59910763715934L;
      long var10001 = var5 ^ 114006520305416L;
      int var7 = (int)((var5 ^ 114006520305416L) >>> 32);
      int var8 = (int)((var5 ^ 114006520305416L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var5 ^ 114263215924878L;
      if (this.f != this.L.dock().right() || !this.q.equals(this.K())) {
         this.Y(var10);
      }

      this.p.forEach(Runnable::run);
      dev.purxiy.gfx.GfxPurxiyHUD var12 = dev.purxiy.gfx.GfxPurxiyHUD.get();
      GfxAlphaDepth var13 = var12.menuCanvas();
      boolean var14 = this.C(var7, (short)var8, (short)var9, (double)var2, (double)var3);
      this.t.begin(var13, var12.time(), var12.delta(), var12.fromGui(var14 ? -100.0 : (double)var2), var12.fromGui(var14 ? -100.0 : (double)var3), this.C);
      this.L.render(this.t, 1.0F, var12.fromGui(this.f ? (double)this.r : (double)(this.r + this.U)));
      var1.method_25294(this.r, 8, this.r + this.U, this.s, -535292893);
      var1.method_25303(this.field_22793, "Hand Movement", this.r + 5, 16, -1385217);

      for (int var15 = 0; var15 < this.I.size(); var15++) {
         var1.method_25303(this.field_22793, this.field_22793.method_27523(this.I.get(var15).name(), this.U / 2 - 8), this.r + 5, 35 + 22 * var15, -1976338);
      }

      super.method_25394(var1, var2, var3, var4);
      if (this.L.consumeCloseRequest()) {
         this.method_25419();
      }
   }

   private boolean C(int var1, short var2, short var3, double var4, double var6) {
      boolean var10 = false;
      if (var4 >= (double)this.r && var4 < (double)(this.r + this.U)) {
         double var10000 = var6;
         int var10001 = 0;
         if (var1 >= 0) {
            if (true) {
               if (!(var6 >= 8.0)) {
                  return false;
               }

               var10000 = var6;
            }

            var10001 = this.s;
         }

         if (var10000 < (double)var10001) {
            return true;
         }
      }

      return false;
   }

   private float o(double var1) {
      return dev.purxiy.gfx.GfxPurxiyHUD.get().fromGui(var1);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      long var3 = 64803371587558L;
      long var10001 = var3 ^ 117909940510128L;
      int var5 = (int)((var3 ^ 117909940510128L) >>> 32);
      int var6 = (int)((var3 ^ 117909940510128L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      if (this.C(var5, (short)var6, (short)var7, var1.comp_4798(), var1.comp_4799())) {
         super.method_25402(var1, var2);
         return true;
      } else {
         this.C = var1.method_74245() == 0;
         return this.L.mouseDown(this.o(var1.comp_4798()), this.o(var1.comp_4799()), var1.method_74245()) || super.method_25402(var1, var2);
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (super.method_25403(var1, var2, var4)) {
         return true;
      } else {
         this.L.mouseDrag(this.o(var1.comp_4798()), this.o(var1.comp_4799()));
         return this.C;
      }
   }

   public boolean method_25406(class_11909 var1) {
      super.method_25406(var1);
      this.L.mouseUp(this.o(var1.comp_4798()), this.o(var1.comp_4799()), var1.method_74245());
      this.C = false;
      return true;
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      long var9 = 6377789150208L;
      long var10001 = var9 ^ 92366630575702L;
      int var11 = (int)((var9 ^ 92366630575702L) >>> 32);
      int var12 = (int)((var9 ^ 92366630575702L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      return this.C(var11, (short)var12, (short)var13, var1, var3) || this.L.scroll(this.o(var1), this.o(var3), var7);
   }

   public boolean method_25404(class_11908 var1) {
      if (this.T != null) {
         if (var1.comp_4795() == 259 || var1.comp_4795() == 261) {
            this.T.set(Integer.valueOf(-1));
         } else if (var1.comp_4795() >= 32 && var1.comp_4795() <= 348 && var1.comp_4795() != 256) {
            this.T.set(Integer.valueOf(var1.comp_4795()));
         }

         this.T = null;
         return true;
      } else {
         return this.L.keyPressed(var1.comp_4795()) || super.method_25404(var1);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25419() {

      try {
         ModuleBridge.storeSettings(this.E.id(), this.E.values());
      } catch (IllegalArgumentException | IOException var4) {
         if (this.field_22787.field_1724 != null) {
            this.field_22787.field_1724.method_7353(class_2561.method_43470("Hand Studio settings could not be saved."), false);
         }

         return;
      }

      this.field_22787.method_1507(ModuleBridge.menu());
   }

   public void method_25432() {
      if (this.M) {
         this.M = false;
         this.C = false;
         this.L.setOpen(false);
      }
   }

   static void play(HandMode var0) {
      dev.purxiy.loader.fabric.FabricListener_W.play(var0.name());
   }

   static void play(HandMode var0, float var1) {
      dev.purxiy.loader.fabric.FabricListener_W.play(var0.name(), var1, 1.0F);
   }

   static void play(HandMode var0, float var1, float var2) {
      dev.purxiy.loader.fabric.FabricListener_W.play(var0.name(), var1, var2);
   }
   static {
      String[] var13 = new String[9];
      int var11 = 0;
      String var10 = "\\\u0099Ñ®}\u009b&ÿò\u0002í\u00ad\r\u00181IÝWm^òeîÒ\u008e\u0094\u0003Ðÿ¿(«ù?Ä\u0099P\u009c\u008bD¦ÝM9\u0017\u0083\u0016\u0086\u0084\u000e3\u0095Õ°¥*ö÷§xjÈ\u0007¥\u009dñ;\u001c*\u008d_!%ÒM^9\u0013É£\u0086H\u009c\u001d@\u0019êC»\u0001Ú\u001f:\u009c\u0089\u0092\u0012îX\u009fU.ì\u008eË\u0004dÛ\u0016\u0014";
      int var12 = "\\\u0099Ñ®}\u009b&ÿò\u0002í\u00ad\r\u00181IÝWm^òeîÒ\u008e\u0094\u0003Ðÿ¿(«ù?Ä\u0099P\u009c\u008bD¦ÝM9\u0017\u0083\u0016\u0086\u0084\u000e3\u0095Õ°¥*ö÷§xjÈ\u0007¥\u009dñ;\u001c*\u008d_!%ÒM^9\u0013É£\u0086H\u009c\u001d@\u0019êC»\u0001Ú\u001f:\u009c\u0089\u0092\u0012îX\u009fU.ì\u008eË\u0004dÛ\u0016\u0014"
         .length();
      char var9 = '\t';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 75;
                     case 1 -> 71;
                     case 2 -> 12;
                     case 3 -> 58;
                     case 4 -> 124;
                     case 5 -> 52;
                     default -> 112;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[9];
                     long var0 = 134538118634525L;
                     long[] var6 = new long[18];
                     int var3 = 0;
                     String var4 = ".\u0094!Ã0hß\"gÜ\u0004VÙY\u00111&\u0083Û1 \u00ad\u0002\u008céà+\u0084fMHa`\u0091éQEU´\u000e.\u00841ßxÊ\u0091åX\u0001)\u009fg\u0088»R=³L=Í á4¡C\u0092Lrþ»oÅ_Ìöqç\u0001y³¹óy\u0090²r\u0094\u008aÊ\u0094\u0007Ôð¡\u0098p\u00874âö\u008cN÷o\në)\u0089W\u0093×,k\u009f\u009c+\u0004Ð\u0001\u0089n\bVâ:F)";
                     int var5 = ".\u0094!Ã0hß\"gÜ\u0004VÙY\u00111&\u0083Û1 \u00ad\u0002\u008céà+\u0084fMHa`\u0091éQEU´\u000e.\u00841ßxÊ\u0091åX\u0001)\u009fg\u0088»R=³L=Í á4¡C\u0092Lrþ»oÅ_Ìöqç\u0001y³¹óy\u0090²r\u0094\u008aÊ\u0094\u0007Ôð¡\u0098p\u00874âö\u008cN÷o\në)\u0089W\u0093×,k\u009f\u009c+\u0004Ð\u0001\u0089n\bVâ:F)"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new Integer[18];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "þ*ýv\u0010yýNiµ\u00049ìLÁ;";
                                 var5 = "þ*ýv\u0010yýNiµ\u00049ìLÁ;".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "iwÕð\u001c\u0081Ã\b}¥õ,ã!²\u0018";
                  var12 = "iwÕð\u001c\u0081Ã\b}¥õ,ã!²\u0018".length();
                  var9 = 7;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 5496) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 131;
            case 1 -> 205;
            case 2 -> 246;
            case 3 -> 186;
            case 4 -> 58;
            case 5 -> 154;
            case 6 -> 3;
            case 7 -> 242;
            case 8 -> 147;
            case 9 -> 122;
            case 10 -> 223;
            case 11 -> 185;
            case 12 -> 180;
            case 13 -> 134;
            case 14 -> 84;
            case 15 -> 159;
            case 16 -> 38;
            case 17 -> 23;
            case 18 -> 45;
            case 19 -> 143;
            case 20 -> 254;
            case 21 -> 211;
            case 22 -> 176;
            case 23 -> 200;
            case 24 -> 80;
            case 25 -> 68;
            case 26 -> 203;
            case 27 -> 111;
            case 28 -> 95;
            case 29 -> 164;
            case 30 -> 206;
            case 31 -> 108;
            case 32 -> 227;
            case 33 -> 146;
            case 34 -> 228;
            case 35 -> 199;
            case 36 -> 40;
            case 37 -> 194;
            case 38 -> 78;
            case 39 -> 192;
            case 40 -> 141;
            case 41 -> 136;
            case 42 -> 124;
            case 43 -> 145;
            case 44 -> 129;
            case 45 -> 196;
            case 46 -> 48;
            case 47 -> 25;
            case 48 -> 101;
            case 49 -> 24;
            case 50 -> 56;
            case 51 -> 70;
            case 52 -> 244;
            case 53 -> 215;
            case 54 -> 85;
            case 55 -> 69;
            case 56 -> 127;
            case 57 -> 218;
            case 58 -> 172;
            case 59 -> 183;
            case 60 -> 86;
            case 61 -> 250;
            case 62 -> 11;
            case 63 -> 5;
            case 64 -> 135;
            case 65 -> 65;
            case 66 -> 234;
            case 67 -> 252;
            case 68 -> 123;
            case 69 -> 64;
            case 70 -> 39;
            case 71 -> 212;
            case 72 -> 140;
            case 73 -> 46;
            case 74 -> 177;
            case 75 -> 128;
            case 76 -> 138;
            case 77 -> 102;
            case 78 -> 126;
            case 79 -> 52;
            case 80 -> 115;
            case 81 -> 15;
            case 82 -> 241;
            case 83 -> 20;
            case 84 -> 62;
            case 85 -> 49;
            case 86 -> 96;
            case 87 -> 219;
            case 88 -> 148;
            case 89 -> 204;
            case 90 -> 221;
            case 91 -> 182;
            case 92 -> 174;
            case 93 -> 30;
            case 94 -> 168;
            case 95 -> 195;
            case 96 -> 21;
            case 97 -> 37;
            case 98 -> 167;
            case 99 -> 243;
            case 100 -> 144;
            case 101 -> 132;
            case 102 -> 73;
            case 103 -> 207;
            case 104 -> 237;
            case 105 -> 253;
            case 106 -> 9;
            case 107 -> 119;
            case 108 -> 33;
            case 109 -> 150;
            case 110 -> 117;
            case 111 -> 225;
            case 112 -> 188;
            case 113 -> 51;
            case 114 -> 130;
            case 115 -> 232;
            case 116 -> 142;
            case 117 -> 81;
            case 118 -> 17;
            case 119 -> 18;
            case 120 -> 12;
            case 121 -> 0;
            case 122 -> 222;
            case 123 -> 248;
            case 124 -> 6;
            case 125 -> 47;
            case 126 -> 44;
            case 127 -> 87;
            case 128 -> 67;
            case 129 -> 201;
            case 130 -> 22;
            case 131 -> 106;
            case 132 -> 171;
            case 133 -> 35;
            case 134 -> 109;
            case 135 -> 83;
            case 136 -> 162;
            case 137 -> 163;
            case 138 -> 197;
            case 139 -> 137;
            case 140 -> 42;
            case 141 -> 255;
            case 142 -> 97;
            case 143 -> 184;
            case 144 -> 43;
            case 145 -> 245;
            case 146 -> 82;
            case 147 -> 226;
            case 148 -> 165;
            case 149 -> 210;
            case 150 -> 247;
            case 151 -> 16;
            case 152 -> 190;
            case 153 -> 220;
            case 154 -> 116;
            case 155 -> 157;
            case 156 -> 32;
            case 157 -> 55;
            case 158 -> 158;
            case 159 -> 239;
            case 160 -> 90;
            case 161 -> 74;
            case 162 -> 103;
            case 163 -> 249;
            case 164 -> 13;
            case 165 -> 233;
            case 166 -> 153;
            case 167 -> 161;
            case 168 -> 105;
            case 169 -> 149;
            case 170 -> 191;
            case 171 -> 26;
            case 172 -> 2;
            case 173 -> 34;
            case 174 -> 93;
            case 175 -> 152;
            case 176 -> 88;
            case 177 -> 19;
            case 178 -> 240;
            case 179 -> 79;
            case 180 -> 66;
            case 181 -> 251;
            case 182 -> 41;
            case 183 -> 139;
            case 184 -> 7;
            case 185 -> 181;
            case 186 -> 178;
            case 187 -> 173;
            case 188 -> 209;
            case 189 -> 100;
            case 190 -> 77;
            case 191 -> 14;
            case 192 -> 71;
            case 193 -> 235;
            case 194 -> 54;
            case 195 -> 224;
            case 196 -> 63;
            case 197 -> 214;
            case 198 -> 238;
            case 199 -> 1;
            case 200 -> 230;
            case 201 -> 60;
            case 202 -> 61;
            case 203 -> 76;
            case 204 -> 151;
            case 205 -> 72;
            case 206 -> 187;
            case 207 -> 107;
            case 208 -> 236;
            case 209 -> 59;
            case 210 -> 189;
            case 211 -> 75;
            case 212 -> 99;
            case 213 -> 112;
            case 214 -> 89;
            case 215 -> 92;
            case 216 -> 94;
            case 217 -> 53;
            case 218 -> 98;
            case 219 -> 193;
            case 220 -> 50;
            case 221 -> 231;
            case 222 -> 133;
            case 223 -> 121;
            case 224 -> 202;
            case 225 -> 216;
            case 226 -> 114;
            case 227 -> 169;
            case 228 -> 208;
            case 229 -> 175;
            case 230 -> 118;
            case 231 -> 27;
            case 232 -> 104;
            case 233 -> 28;
            case 234 -> 217;
            case 235 -> 160;
            case 236 -> 4;
            case 237 -> 113;
            case 238 -> 120;
            case 239 -> 57;
            case 240 -> 31;
            case 241 -> 155;
            case 242 -> 156;
            case 243 -> 198;
            case 244 -> 213;
            case 245 -> 29;
            case 246 -> 110;
            case 247 -> 8;
            case 248 -> 36;
            case 249 -> 125;
            case 250 -> 179;
            case 251 -> 166;
            case 252 -> 91;
            case 253 -> 10;
            case 254 -> 170;
            default -> 229;
         };
         int var10;
         int var6 = ((var10 = var1 ^ var2) & 0xFF) - var5;
         if (var6 < 0) {
            var6 += 256;
         }

         int var7 = ((var10 & 65535) >>> 8) - var5;
         if (var7 < 0) {
            var7 += 256;
         }

         for (int var8 = 0; var8 < var4.length; var8++) {
            int var9 = var8 % 2;
            char var10002 = var4[var8];
            if (var9 == 0) {
               var4[var8] = (char)(var10002 ^ var6);
               var6 = ((var6 >>> 3 | var6 << 5) ^ var4[var8]) & 0xFF;
            } else {
               var4[var8] = (char)(var10002 ^ var7);
               var7 = ((var7 >>> 3 | var7 << 5) ^ var4[var8]) & 0xFF;
            }
         }

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 582;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static final class g extends class_357 {
      private final NumberSetting N;

      g(int var1, int var2, int var3, NumberSetting var4) {
         super(var1, var2, var3, 20, class_2561.method_43473(), var4.normalized());
         this.N = var4;
         this.method_25346();
      }

      void refresh() {
         this.field_22753 = this.N.normalized();
         this.method_25346();
      }

      protected void method_25346() {
         this.method_25355(class_2561.method_43470(this.N.display()));
      }

      protected void method_25344() {
         this.N.setNormalized(this.field_22753);
      }
   }
}
