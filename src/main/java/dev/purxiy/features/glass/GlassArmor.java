package dev.purxiy.features.glass;

import dev.purxiy.loader.fabric.mixin.GlassRenderTypeAccessor;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11515;
import net.minecraft.class_11659;
import net.minecraft.class_11785;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_1920;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_10017.class_10018;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_11659.class_11947;
import net.minecraft.class_11683.class_11792;
import net.minecraft.class_327.class_6415;
import org.joml.Quaternionf;
import javax.annotation.Nullable;

final class GlassArmor implements class_11659 {
   private static final float g = 0.55F;
   private final class_11659 K;
   private final class_11785 R;
   private final GlassISO88591 S;
   private final int n;
   private final boolean L;
   private final boolean u;
   private final boolean t;
   private final Set<class_630> B;
   private static final class_11659 U;
   private static final String[] a;
   private static final String[] b;

   GlassArmor(class_11659 var1, class_11785 var2, GlassISO88591 var3, int var4, boolean var5, boolean var6, boolean var7, Set<class_630> var8) {
      this.K = var1;
      this.R = var2;
      this.S = var3;
      this.n = var4;
      this.L = var5;
      this.u = var6;
      this.t = var7;
      this.B = var8;
   }

   static GlassArmor into(GlassISO88591 var0, int var1) {
      return new GlassArmor(U, U, var0, var1, true, true, true, Set.of());
   }

   public class_11785 method_73529(int var1) {
      return new GlassArmor(this.K, this.K.method_73529(var1), this.S, this.n, this.L, this.u, this.t, this.B);
   }

   private boolean r(class_1921 var1, long var2) {
      boolean var4 = false;
      boolean var10000 = GlassMirrorCapture.inItem();
      boolean var10001 = false;
      if (var2 > 0L) {
         if (true) {
            if (var10000) {
               return this.u;
            }

            var10000 = armour(var1);
         }

         var10001 = false;
      }

      if (var2 >= 0L) {
         if (!var10001) {
            if (!var10000) {
               return this.L;
            }

            var10000 = this.L;
         }

         var10001 = false;
      }

      if (!var10001) {
         var10000 = var10000 && this.t;
      }

      return var10000;
   }

   static boolean armour(class_1921 var0) {
      return armour(((GlassRenderTypeAccessor)(Object)var0).purxiy$name());
   }

   static boolean armour(String var0) {
      return var0.startsWith("armor");
   }

   static boolean surface(class_1921 var0) {
      return surface(((GlassRenderTypeAccessor)(Object)var0).purxiy$name());
   }

   static boolean surface(String var0) {
      if (var0.contains("outline")) {
         return var0.contains("no_outline");
      } else {
         if (!var0.contains("glint")) {
            if (!var0.contains("eyes")) {
               if (!var0.contains("energy")) {
                  if (!var0.contains("emissive")) {
                     if (!var0.contains("shadow")) {
                        if (!var0.contains("lines")) {
                           if (!var0.startsWith("text")) {
                              if (!var0.contains("leash")) {
                                 if (!var0.contains("crumbling")) {
                                    if (!var0.contains("beacon")) {
                                       if (!var0.contains("lightning")) {
                                          if (!var0.contains("portal")) {
                                             if (!var0.contains("gateway")) {
                                                if (!var0.contains("breeze")) {
                                                   if (!var0.contains("dragon")) {
                                                      if (!var0.contains("water_mask")) {
                                                         if (!var0.contains("debug")) {
                                                            if (!var0.contains("weather")) {
                                                               return true;
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return false;
      }
   }

   public <S> void method_73490(
      class_3879<? super S> var1,
      S var2,
      class_4587 var3,
      class_1921 var4,
      int var5,
      int var6,
      int var7,
      @Nullable class_1058 var8,
      int var9,
      @Nullable class_11792 var10
   ) {
      long var11 = 50912758006408L;
      long var13 = var11 ^ 121394494693903L;
      long var15 = var11 ^ 82775695120825L;
      if (!this.r(var4, var15)) {
         this.R.method_73490(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      } else {
         if (surface(var4)) {
            try {
               var1.method_2819(var2);
               this.S.part(var1.method_63512(), var3, var4, var8, var5, this.n, this.r(false, var13), this.B);
            } catch (RuntimeException var18) {
               GlassMirrorCapture.fail(var18);
            }
         }
      }
   }

   public void method_73494(
      class_630 var1,
      class_4587 var2,
      class_1921 var3,
      int var4,
      int var5,
      @Nullable class_1058 var6,
      boolean var7,
      boolean var8,
      int var9,
      @Nullable class_11792 var10,
      int var11
   ) {
      long var12 = 83742371680517L;
      long var14 = var12 ^ 13261201338754L;
      long var16 = var12 ^ 45283743189556L;
      if (!this.r(var3, var16)) {
         this.R.method_73494(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      } else {
         if (surface(var3)) {
            try {
               this.S.part(var1, var2, var3, var6, var4, this.n, this.r(var8, var14), this.B);
            } catch (RuntimeException var19) {
               GlassMirrorCapture.fail(var19);
            }
         }
      }
   }

   public void method_73480(class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9) {
      long var10 = 11720295149907L;
      long var12 = var10 ^ 81976151740884L;
      long var14 = var10 ^ 122794779814498L;
      if (!this.r(var8, var14)) {
         this.R.method_73480(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      } else {
         if (surface(var8)) {
            try {
               this.S.quads(var1.method_23760(), var7, var8, var3, this.n, this.r(var9 != class_10445.field_55341, var12));
            } catch (RuntimeException var17) {
               GlassMirrorCapture.fail(var17);
            }
         }
      }
   }

   private int r(boolean var1, long var2) {
      boolean var4 = false;
      int var5 = var1 ? 2 : 0;
      return GlassMirrorCapture.inItem() ? var5 | 4 : var5;
   }

   public void method_73484(class_4587 var1, class_1921 var2, class_1087 var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      this.R.method_73484(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public void submitBlockStateModel(
      class_4587 var1,
      Function<class_11515, class_1921> var2,
      class_1087 var3,
      float var4,
      float var5,
      float var6,
      int var7,
      int var8,
      int var9,
      class_1920 var10,
      class_2338 var11,
      class_2680 var12
   ) {
      this.R.submitBlockStateModel(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public void method_73481(class_4587 var1, class_2680 var2, int var3, int var4, int var5) {
      this.R.method_73481(var1, var2, var3, var4, var5);
   }

   public void submitBlock(class_4587 var1, class_2680 var2, int var3, int var4, int var5, class_1920 var6, class_2338 var7) {
      this.R.submitBlock(var1, var2, var3, var4, var5, var6, var7);
   }

   public void method_73485(class_4587 var1, class_11791 var2) {
      this.R.method_73485(var1, var2);
   }

   public void method_73483(class_4587 var1, class_1921 var2, class_11660 var3) {
      this.R.method_73483(var1, var2, var3);
   }

   public void method_73479(class_4587 var1, float var2, List<class_11680> var3) {
      if (this.L) {
         ArrayList var4 = new ArrayList(var3.size());

         for (class_11680 var6 : var3) {
            var4.add(new class_11680(var6.comp_4546(), var6.comp_4547(), var6.comp_4548(), var6.comp_4549(), var6.comp_4550() * 0.55F));
         }

         var3 = var4;
      }

      this.R.method_73479(var1, var2, (List)var3);
   }

   public void method_73482(class_4587 var1, @Nullable class_243 var2, int var3, class_2561 var4, boolean var5, int var6, double var7, class_12075 var9) {
      this.R.method_73482(var1, var2, var3, var4, var5, var6, var7, var9);
   }

   public void method_73478(class_4587 var1, float var2, float var3, class_5481 var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      this.R.method_73478(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public void method_73488(class_4587 var1, class_10017 var2, Quaternionf var3) {
      this.R.method_73488(var1, var2, var3);
   }

   public void method_73486(class_4587 var1, class_10018 var2) {
      this.R.method_73486(var1, var2);
   }

   public void method_74315(class_11947 var1) {
      this.R.method_74315(var1);
   }
   static {
      String[] var5 = new String[21];
      int var3 = 0;
      String var2 = "\u009bV´M~¿\n\u0088M²]\u0014ÎV¦\u0098¼\t¾\u0010\u001fòÖ¦Ì³[\t<»³ú\u0005\u0000b%\u008e\u0007\u009dò\u000b58Ú£\n¥«\u0006DË\u008dK\u0088\u0007~\u0005Laç£\u0084\u0004×)6D\u0006î9Ø¢b\u000b\u0005\u0097ñ6^E\u0006ô÷¬#}\b\b\u008bG\u009f\u0087\u000ew/e\u0005Áÿö\u00991\u0006\u0080Ïòô:(\u0004\u001a.¡<\u0006\u0098ÆQò½;\u0007ã\rÊÀ¶tD\u0006\u0004#\u0081\u0012ØÐ\u0005w\u0096//ÿ";
      int var4 = "\u009bV´M~¿\n\u0088M²]\u0014ÎV¦\u0098¼\t¾\u0010\u001fòÖ¦Ì³[\t<»³ú\u0005\u0000b%\u008e\u0007\u009dò\u000b58Ú£\n¥«\u0006DË\u008dK\u0088\u0007~\u0005Laç£\u0084\u0004×)6D\u0006î9Ø¢b\u000b\u0005\u0097ñ6^E\u0006ô÷¬#}\b\b\u008bG\u009f\u0087\u000ew/e\u0005Áÿö\u00991\u0006\u0080Ïòô:(\u0004\u001a.¡<\u0006\u0098ÆQò½;\u0007ã\rÊÀ¶tD\u0006\u0004#\u0081\u0012ØÐ\u0005w\u0096//ÿ"
         .length();
      char var1 = 6;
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
                     case 0 -> 1;
                     case 1 -> 77;
                     case 2 -> 110;
                     case 3 -> 117;
                     case 4 -> 7;
                     case 5 -> 93;
                     default -> 101;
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
                     b = new String[21];
                     U = new class_11659() {
                        public class_11785 method_73529(int var1) {
                           return this;
                        }

                        public <S> void method_73490(
                           class_3879<? super S> var1,
                           S var2,
                           class_4587 var3,
                           class_1921 var4,
                           int var5,
                           int var6,
                           int var7,
                           @Nullable class_1058 var8,
                           int var9,
                           @Nullable class_11792 var10
                        ) {
                        }

                        public void method_73494(
                           class_630 var1,
                           class_4587 var2,
                           class_1921 var3,
                           int var4,
                           int var5,
                           @Nullable class_1058 var6,
                           boolean var7,
                           boolean var8,
                           int var9,
                           @Nullable class_11792 var10,
                           int var11
                        ) {
                        }

                        public void method_73480(
                           class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9
                        ) {
                        }

                        public void method_73484(
                           class_4587 var1, class_1921 var2, class_1087 var3, float var4, float var5, float var6, int var7, int var8, int var9
                        ) {
                        }

                        public void submitBlockStateModel(
                           class_4587 var1,
                           Function<class_11515, class_1921> var2,
                           class_1087 var3,
                           float var4,
                           float var5,
                           float var6,
                           int var7,
                           int var8,
                           int var9,
                           class_1920 var10,
                           class_2338 var11,
                           class_2680 var12
                        ) {
                        }

                        public void method_73481(class_4587 var1, class_2680 var2, int var3, int var4, int var5) {
                        }

                        public void submitBlock(class_4587 var1, class_2680 var2, int var3, int var4, int var5, class_1920 var6, class_2338 var7) {
                        }

                        public void method_73485(class_4587 var1, class_11791 var2) {
                        }

                        public void method_73483(class_4587 var1, class_1921 var2, class_11660 var3) {
                        }

                        public void method_73479(class_4587 var1, float var2, List<class_11680> var3) {
                        }

                        public void method_73482(
                           class_4587 var1, @Nullable class_243 var2, int var3, class_2561 var4, boolean var5, int var6, double var7, class_12075 var9
                        ) {
                        }

                        public void method_73478(
                           class_4587 var1, float var2, float var3, class_5481 var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10
                        ) {
                        }

                        public void method_73488(class_4587 var1, class_10017 var2, Quaternionf var3) {
                        }

                        public void method_73486(class_4587 var1, class_10018 var2) {
                        }

                        public void method_74315(class_11947 var1) {
                        }
                     };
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

                  var2 = "·hGù¯d\u0090\u0005¿¿[¤\u0091";
                  var4 = "·hGù¯d\u0090\u0005¿¿[¤\u0091".length();
                  var1 = 7;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
