package dev.purxiy.features.freelook;

import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y2;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5498;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import javax.annotation.Nullable;

public final class FreelookModule extends FeatureModule {
   public static final double e = 1.5;
   public static final double q = 12.0;
   private static final double r = 0.15;
   private static final float I = 90.0F;
   private static final float A = 0.45F;
   private static final float R = 0.42F;
   private static final double U = 0.3;
   private static final double Z = 1.12;
   private static final double b = 0.45;
   private static final double j = 1.2;
   private static final double X = 0.35;
   private static final double g = 9.0;
   private static final double O = 0.0625;
   public final ModeSetting l;
   public final BooleanSetting m;
   public final dev.purxiy.core.setting.NumberSetting J;
   public final dev.purxiy.core.setting.NumberSetting v;
   public final BooleanSetting f;
   private boolean t;
   private boolean L;
   @Nullable
   private class_5498 z;
   @Nullable
   private class_638 S;
   private float N;
   private float D;
   private float a;
   private float Q;
   private float H;
   private float Y;
   private float E;
   private long h;
   private float o;
   private float s;
   private double M;
   private double u;
   private double B;
   private double n;
   private boolean G;
   private int x;
   private double d;
   private long p;
   private double T;
   private int K;
   private long i;
   public static boolean k;
   private static final String[] c;
   private static final String[] w;
   private static final long y;

   public FreelookModule() {
      super("freelook", "Freelook", "Look around without turning", "scan-eye");
      this.M = 4.0;
      this.u = 4.0;
      this.G = true;
      this.x = -1;
      this.setKey(342);
      this.enabledByDefault();
      String[] var52 = new String[2];
      var52[0] = "Hold";
      var52[1] = "Toggle";
      this.l = this.mode("activation", "Activation", "Hold the key or click to toggle", "Hold", var52);
      this.m = this.bool("animation", "Animation", "Glide from close to far and back. Off, it jumps at once", true);
      this.J = this.number("animation_speed", "Animation speed", "How fast the camera glides out and back", 1.0, 0.25, 3.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.MULTIPLIER);
      this.J.visibleWhen(this.m::enabled);
      this.v = this.number("distance", "Distance", "How far away it floats. Scroll to change it", 4.0, 1.5, 12.0, 0.1, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      this.f = this.bool("through_walls", "Through walls", "See yourself through the wall behind you", false);
   }

   @Override
   public boolean keybindToggles() {
      return false;
   }

   @Override
   protected void onDisable() {
      long var1 = 139613134365837L;
      long var3 = var1 ^ 675150503766L;
      this.G(var3, class_310.method_1551());
   }

   public boolean active() {
      return this.z != null;
   }

   public boolean engaged() {
      return this.L;
   }

   public void onKey(int var1, int var2) {
      long var3 = 99417144606692L;
      long var5 = var3 ^ 44378236167416L;
      long var7 = var3 ^ 39968039596875L;
      long var10001 = var3 ^ 109910661989877L;
      int var9 = (int)((var3 ^ 109910661989877L) >>> 32);
      int var10 = (int)((var3 ^ 109910661989877L) << 32 >>> 48);
      int var11 = (int)(var10001 << 48 >>> 48);
      if (var1 != -1 && var1 == this.key()) {
         class_310 var12 = class_310.method_1551();
         int var14 = 1536664680 - (char)-20039;
         boolean var13 = this.l.is("Toggle");
         if (var2 == 0) {
            this.t = false;
            if (!var13) {
               this.s(var7);
            }
         } else if (var2 == 1 && !this.t) {
            this.t = true;
            if (var12.field_1755 != null || var12.method_18506() != null) {
               return;
            }

            if (var13 && this.L) {
               this.s(var7);
            } else if (this.I(var5, var12)) {
               this.V(var9, var10, var11, var12);
            }
         }
      }
   }

   public void turn(double var1, double var3) {
      this.N += (float)(var1 * 0.15);
      this.D = class_3532.method_15363(this.D + (float)(var3 * 0.15), -90.0F, 90.0F);
   }

   public boolean onScroll(double var1, double var3) {
      double var5 = var3 == 0.0 ? -var1 : var3;
      if (this.L && Double.isFinite(var5) && var5 != 0.0) {
         this.M = class_3532.method_15350(this.M * Math.pow(1.12, -class_3532.method_15350(var5, -10.0, 10.0)), 1.5, 12.0);
         this.v.set(Double.valueOf(this.M));
         this.i = System.nanoTime();
         return true;
      } else {
         return false;
      }
   }

   public float sinceScroll() {
      return this.i == 0L ? Float.MAX_VALUE : (float)(System.nanoTime() - this.i) / 1.0E9F;
   }

   public double wantedDistance() {
      return this.M;
   }

   private boolean I(long var1, class_310 var3) {
      class_746 var5 = var3.field_1724;
      boolean var4 = false;
      if (this.enabled() && var3.field_1687 != null) {
         Object var10000 = var5;
         if (!var4) {
            if (var5 == null) {
               return false;
            }

            var10000 = var5;
         }

         if (!var4) {
            if (!((net.minecraft.class_1297)var10000).method_5805()) {
               return false;
            }

            var10000 = var5;
         }

         label70: {
            if (!var4) {
               if (((net.minecraft.class_1309)var10000).method_6113()) {
                  return false;
               }

               var10000 = var3;
               if (var4) {
                  break label70;
               }

               var10000 = var3.method_1560();
            }

            if (var10000 != var5) {
               return false;
            }

            var10000 = var3;
         }

         if (!var4) {
            if (!((net.minecraft.class_310)var10000).method_1569()) {
               return false;
            }

            var10000 = var3;
         }

         boolean var7 = ((class_310)var10000).field_1729.method_1613();
         if (!var4) {
            if (!var7) {
               return false;
            }

            int var8 = -963233430 - -7383;
            var7 = dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("freecam-detached");
         }

         if (var4) {
            return var7;
         }

         if (!var7) {
            return true;
         }
      }

      return false;
   }

   private void V(int var1, int var2, int var3, class_310 var4) {
      long var5 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var7 = var5 ^ 72305270424763L;
      long var9 = var5 ^ 45052290420532L;
      class_746 var12 = var4.field_1724;
      boolean var11 = false;
      if (var12 != null) {
         label47: {
            FreelookModule var10000 = this;
            if (!var11) {
               if (!this.active()) {
                  this.z = var4.field_1690.method_31044();
                  int var13 = this.z == class_5498.field_26666 ? 1 : 0;
                  var10000 = this;
                  float var10001 = var12.method_36454();
                  int var10002 = var13;
                  if (!var11) {
                     var10002 = var13 != 0 ? (int)y : 0;
                  }

                  var10001 += (float)var10002;
                  if (!var11) {
                     this.N = var10001;
                     var10000 = this;
                     var10001 = var13 != 0 ? -var12.method_36455() : var12.method_36455();
                  }

                  var10000.D = var10001;
                  this.M = this.u = this.v.get();
                  this.B = 0.0;
                  this.s = 0.0F;
                  this.E = 1.0F;
                  this.G = true;
                  this.d = 0.0;
                  this.S = var4.field_1687;
                  boolean var15 = this.z.method_31034();
                  if (var1 >= 0) {
                     if (var15) {
                        var4.field_1690.method_31043(class_5498.field_26665);
                     }

                     var15 = var11;
                  }

                  if (!var15) {
                     break label47;
                  }
               }

               var10000 = this;
            }

            var10000.M = this.v.get();
         }

         this.L = true;
         this.W(var7, 1.0F, this.B(0.45F, var9) * (1.0F - this.s));
      }
   }

   private void s(long var1) {
      long var3 = var1 ^ 7068321837573L;
      long var5 = var1 ^ 122418731301258L;
      boolean var7 = false;
      if (this.L) {
         this.L = false;
         this.W(var3, 0.0F, this.B(0.42F, var5) * Math.max(0.35F, this.s));
      }
   }

   private float B(float var1, long var2) {
      return this.m.enabled() ? var1 / this.J.floatValue() : 0.0F;
   }

   private void W(long var1, float var3, float var4) {
      float var7;
      FreelookModule var10000;
      label24: {
         label26: {
            this.a = this.s;
            boolean var5 = false;
            var10000 = this;
            var7 = var3;
            if (var1 > 0L) {
               this.Q = var3;
               var10000 = this;
               var7 = this.E;
               if (var5) {
                  break label26;
               }

               this.H = this.E;
               var10000 = this;
               var7 = var3;
               if (var1 < 0L) {
                  break label24;
               }

               this.Y = var3;
               this.h = System.nanoTime();
               var10000 = this;
               var7 = var4;
            }

            if (var7 <= 0.0F) {
               var7 = 0.0F;
               break label24;
            }

            var7 = 0.05F;
         }

         var7 = Math.max(var7, var4);
      }

      var10000.o = var7;
   }

   private void j(long var1, class_310 var3) {
      boolean var4 = false;
      if (var1 > 0L) {
         if (this.z != null && var3.field_1690.method_31044() != this.z) {
            var3.field_1690.method_31043(this.z);
         }

         this.z = null;
         this.L = false;
         this.s = this.E = 0.0F;
         this.d = 0.0;
      }
   }

   private void G(long var1, class_310 var3) {
      long var4 = var1 ^ 4734846952136L;
      boolean var6 = false;
      if (this.active()) {
         this.j(var4, var3);
      }
   }

   private void i(long var1, class_310 var3) {
      long var4 = var1 ^ 86312011985027L;
      long var6 = var1 ^ 107268402327301L;
      boolean var8 = false;
      if (this.active()) {
         while (var3.field_1690.field_1824.method_1436()) {
         }

         if (this.L) {
            label53: {
               boolean var9 = this.l.is(a(-2020837260 + -((char)-30957), 2020837260 + (char)-6290, (int)var1))
                  || var3.method_1569() && class_3675.method_15987(var3.method_22683(), this.key());
               boolean var10000 = false;
               if (var1 > 0L) {
                  if (false) {
                     break label53;
                  }

                  var10000 = var9;
               }

               if (var10000 && this.b(var6, var3)) {
                  return;
               }

               this.t = false;
            }

            this.s(var4);
         }
      }
   }

   private boolean b(long var1, class_310 var3) {
      class_746 var5 = var3.field_1724;
      boolean var4 = false;
      if (this.enabled()) {
         Object var10000 = var5;
         boolean var10001 = var4;
         if (var1 > 1L) {
            if (!var4) {
               if (var5 == null) {
                  return false;
               }

               var10000 = var5;
            }

            var10001 = var4;
         }

         if (var1 >= 0L) {
            if (!var10001) {
               if (!((net.minecraft.class_1297)var10000).method_5805()) {
                  return false;
               }

               var10000 = var5;
            }

            var10001 = var4;
         }

         if (!var10001) {
            if (((net.minecraft.class_1309)var10000).method_6113()) {
               return false;
            }

            var10000 = var3.method_1560();
         }

         if (var10000 == var5) {
            return true;
         }
      }

      return false;
   }

   public void frame() {
      long var1 = 92473605305653L;
      long var3 = var1 ^ 46719399726830L;
      long var5 = var1 ^ 50800334695462L;
      class_310 var7 = class_310.method_1551();
      long var8 = System.nanoTime();
      this.T = this.p == 0L ? 0.0 : class_3532.method_15350((double)(var8 - this.p) / 1.0E9, 0.0, 0.1);
      this.p = var8;
      this.K++;
      if (this.active()) {
         if (var7.field_1687 != null && var7.field_1687 == this.S && var7.field_1724 != null && var7.method_1560() == var7.field_1724) {
            if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("freecam-detached")) {
               float var10 = this.o <= 0.0F ? 1.0F : Math.min(1.0F, (float)(var8 - this.h) / 1.0E9F / this.o);
               float var11 = this.Q > this.a ? dev.purxiy.core.asset.AssetListener_U.CUBIC_OUT.apply(var10) : dev.purxiy.core.asset.AssetListener_U.CUBIC_IN_OUT.apply(var10);
               this.s = class_3532.method_16439(var11, this.a, this.Q);
               this.E = class_3532.method_16439(var11, this.H, this.Y);
               double var12 = this.m.enabled() ? 6.64 * this.J.get() / 0.3 : 1000000.0;
               double var14 = this.u - this.M;
               double var16 = this.B + var12 * var14;
               double var18 = Math.exp(-var12 * this.T);
               this.u = this.M + (var14 + var16 * this.T) * var18;
               this.B = (this.B - var12 * var16 * this.T) * var18;
               if (!this.L && var10 >= 1.0F) {
                  this.j(var5, var7);
               }

               return;
            }
         }

         this.G(var3, var7);
      }
   }

   public FreelookModule.View view(class_243 var1, class_243 var2, float var3, float var4) {
      class_5498 var5 = this.z;
      boolean var6 = var5 == null || var5.method_31034();
      double var7 = (double)class_3532.method_15363(this.s, 0.0F, 1.0F);
      float var9 = var3 + class_3532.method_15393(this.N - var3) * this.E;
      float var10 = var4 + (this.D - var4) * this.E;
      double var11 = var6 ? 0.0 : var2.method_1022(var1);
      double var13 = var11 + (this.u - var11) * var7;
      class_243 var15 = class_243.field_1353;
      if (!var6) {
         class_243 var16 = var1.method_1020(class_243.method_1030(var4, var3).method_1021(var11));
         var15 = var2.method_1020(var16).method_1021(1.0 - var7);
      }

      return new FreelookModule.View(var9, var10, var13, var15);
   }

   public double afterWalls(double var1, double var3) {
      if (this.x == this.K) {
         return Math.min(this.d, var3);
      } else {
         this.x = this.K;
         if (!this.G && !(var3 < this.n)) {
            this.n = this.n + (var3 - this.n) * (1.0 - Math.exp(-9.0 * this.T));
         } else {
            this.n = var3;
         }

         this.G = this.n >= var1 - 0.001;
         this.d = Math.max(0.0, this.n);
         return this.d;
      }
   }

   public static double clearance(class_1937 var0, class_1297 var1, class_243 var2, Vector3fc var3, double var4) {
      double var6 = var4;

      for (int var8 = 0; var8 < 8; var8++) {
         class_243 var9 = var2.method_1031((double)((var8 & 1) * 2 - 1) * 0.1, (double)((var8 >> 1 & 1) * 2 - 1) * 0.1, (double)((var8 >> 2 & 1) * 2 - 1) * 0.1);
         class_243 var10 = var9.method_1031((double)(-var3.x()) * var4, (double)(-var3.y()) * var4, (double)(-var3.z()) * var4);
         class_3965 var11 = var0.method_17742(new class_3959(var9, var10, class_3960.field_23142, class_242.field_1348, var1));
         if (var11.method_17783() != class_240.field_1333) {
            var6 = Math.min(var6, var11.method_17784().method_1022(var2));
         }
      }

      return var6;
   }

   public static double throughFirstWall(class_1937 var0, class_1297 var1, class_243 var2, Vector3fc var3, double var4) {
      class_243 var6 = new class_243((double)(-var3.x()), (double)(-var3.y()), (double)(-var3.z()));
      class_3965 var7 = var0.method_17742(new class_3959(var2, var2.method_1019(var6.method_1021(var4)), class_3960.field_23142, class_242.field_1348, var1));
      if (var7.method_17783() == class_240.field_1333) {
         return var4;
      } else {
         double var8 = var7.method_17784().method_1022(var2);
         class_2339 var10 = new class_2339();
         double var11 = var8;

         for (double var13 = var8 + 0.0625; var13 < var4; var13 += 0.0625) {
            class_243 var15 = var2.method_1019(var6.method_1021(var13));
            var10.method_10103(class_3532.method_15357(var15.field_1352), class_3532.method_15357(var15.field_1351), class_3532.method_15357(var15.field_1350));
            class_265 var16 = var0.method_8320(var10).method_26202(var0, var10, class_3726.method_16194());
            if (var16.method_1110() || !var16.method_1107().method_996(var10).method_1014(1.0E-4).method_1006(var15)) {
               return var11;
            }

            var11 = var13;
         }

         return var4;
      }
   }

   public boolean hidesBody() {
      long var1 = 66514344484672L;
      long var3 = var1 ^ 40573021721543L;
      return !this.I(var3) ? false : this.d < 0.45 || this.s < 0.999F && this.d < 1.2;
   }

   public float handsDown() {
      long var1 = 2096550932350L;
      long var3 = var1 ^ 27969150018553L;
      if (this.active() && this.I(var3)) {
         double var5 = Math.max(this.d / 1.2, (double)this.s / 0.35);
         return (float)class_3532.method_15350(var5, 0.0, 1.0);
      } else {
         return 1.0F;
      }
   }

   public boolean inHead() {
      return this.active() && this.handsDown() < 1.0F;
   }

   private boolean I(long var1) {
      boolean var3 = false;
      return this.z == null || this.z.method_31034();
   }

   public boolean passesWalls() {
      return this.active() && this.f.enabled();
   }

   @Override
   protected void attach(ModuleContext var1) {
      int var1x = 0;
      double var3 = 0.0;
      int var4x = 0;
      long var2 = 21473297835081L;
      long var4 = var2 ^ 120811542716306L;
      long var6 = var2 ^ 38711140128869L;
      long var10001 = var2 ^ 85032704855200L;
      int var8 = (int)((var2 ^ 85032704855200L) >>> 48);
      int var9 = (int)((var2 ^ 85032704855200L) << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onKey((_l_var1x, var2x, _l_var3) -> this.onKey(_l_var1x, _l_var3)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onScroll(200, this::onScroll));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onClientTickStart(0, c -> this.i(2L, c)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onDisconnect(c -> this.G(2L, c)));
      var1.onFrame(var5 -> {
         long var7 = (long)var8 << 48 | (long)var9 << 32 >>> 16 | (long)var10 << 48 >>> 48;
         this.frame();
         var1.metric(a(-1671404640 - -16907, -1671404640 - -10167, (int)var7), this.active() ? 1.0 : 0.0);
      });
      var1.own(
         MixinListener_Y2.install(
            new MixinListener_Y2.u() {
               @Override
               public boolean active() {
                  return FreelookModule.this.active();
               }

               @Override
               public boolean turn(double var1, double var3) {
                  if (!FreelookModule.this.engaged()) {
                     return false;
                  } else {
                     FreelookModule.this.turn(var1, var3);
                     return true;
                  }
               }

               @Override
               public boolean inHead() {
                  return FreelookModule.this.inHead();
               }

               @Override
               public boolean passesWalls() {
                  return FreelookModule.this.passesWalls();
               }

               @Override
               public float handsDown() {
                  return FreelookModule.this.handsDown();
               }

               @Override
               public MixinListener_Y2.k position(class_1937 var1, class_1297 var2, class_243 var3, class_243 var4, float var5, float var6, Vector3fc var7) {
                  if (this.active() && var2 == class_310.method_1551().field_1724) {
                     FreelookModule.View var8 = FreelookModule.this.view(var3, var4, var5, var6);
                     float var9 = (float)Math.toRadians((double)var8.yaw());
                     float var10 = (float)Math.toRadians((double)var8.pitch());
                     Vector3f var11 = new Vector3f(
                        -((float)Math.sin((double)var9)) * (float)Math.cos((double)var10),
                        -((float)Math.sin((double)var10)),
                        (float)Math.cos((double)var9) * (float)Math.cos((double)var10)
                     );
                     double var12 = FreelookModule.this.f.enabled()
                        ? FreelookModule.throughFirstWall(var1, var2, var3, var11, var8.distance())
                        : FreelookModule.clearance(var1, var2, var3, var11, var8.distance());
                     double var14 = FreelookModule.this.afterWalls(var8.distance(), var12);
                     class_243 var16 = var8.offset();
                     return new MixinListener_Y2.k(
                        var8.yaw(),
                        var8.pitch(),
                        new class_243(
                           var3.field_1352 - (double)var11.x() * var14 + var16.field_1352,
                           var3.field_1351 - (double)var11.y() * var14 + var16.field_1351,
                           var3.field_1350 - (double)var11.z() * var14 + var16.field_1350
                        ),
                        FreelookModule.this.hidesBody()
                     );
                  } else {
                     return null;
                  }
               }
            }
         )
      );
   }
   static {
      String[] var7 = new String[27];
      int var5 = 0;
      String var4 = "¹\u001dï\u0084Gá\rò(oÝ?½\tÜ\u0015ËA¯\b\u0087ñA\tÎ\u0095\u00adQc\n\u001e±r7E\u0014\u001a*\u0091\u0019Ë\u0010''k´± Áhq\u009d\u0096ý`\u009fOê\u0099ä\u008eI>÷þõ\r\fS¦1&\u0081÷ôÌkSSì*Woß\u001b\u001a\u0004QÒ\u000f.&\u0095'dÄþhn¤0£ê9\u0095\n\u0083î\u0019\u0096\\c\u0011-,û\u001bûà¡Øeè¬ZGÓz\nDZ\u0000üá¢9;ÿSì«åK\u000b\u0006QSg!\u0093\u0091\u0006J.\u0084\r\u0084Û(\u0081\u000f\u0018%@{}ú\u009crÏ\u0012¬Ê¼Jé-+\u0082\u0098$Äoð Ï·½¬@ù½\u000bê$EaÎü\n^\u0019\u0086h¯¼oÖã\u0084\b\u001d\u008e\u0018¥U\u0086r\\\u0004U]ó`\b?\u0006ï\u008cnÃj±\u0006±qûæk¦\u001f¾÷\u008e5ã®f/\u00123.ê¸2$\u007f¯\u008a`Gu¢Gk\u001fh<Æ\u0007¤z\u0007QC\u0016\u0004³ý\\\r\u0018]ÿ\u008cEàM\u00ad \u0014ÜP\u009d+«¬7\u001aê\u0092ÓZ¼l\u0096\u009e+ºP¨âpj\u001aí\u0018òJËý¦\u0089áD\u00890\u0089H\u0086 %{£ZK½\\\u000fÿ\u008a\u008b²§v\u0086>a\u0011Ñ\u0085Öý\u0012\u0004áge'\u0010\u0087cK\u00180?2âyÅ\u009eãÞ\u000fÔ{'iyo áÅ³äÐf{ ¾è÷ä¢\u0003\u000fè\u009d0Ê÷U\u0096×öÎ³VÀs¥»[©R>\bón\u0091Ð½\u001aÏà\u0010A|\u0093û+CQm\u00154\u0013ÝoÈâ\u0083";
      int var6 = "¹\u001dï\u0084Gá\rò(oÝ?½\tÜ\u0015ËA¯\b\u0087ñA\tÎ\u0095\u00adQc\n\u001e±r7E\u0014\u001a*\u0091\u0019Ë\u0010''k´± Áhq\u009d\u0096ý`\u009fOê\u0099ä\u008eI>÷þõ\r\fS¦1&\u0081÷ôÌkSSì*Woß\u001b\u001a\u0004QÒ\u000f.&\u0095'dÄþhn¤0£ê9\u0095\n\u0083î\u0019\u0096\\c\u0011-,û\u001bûà¡Øeè¬ZGÓz\nDZ\u0000üá¢9;ÿSì«åK\u000b\u0006QSg!\u0093\u0091\u0006J.\u0084\r\u0084Û(\u0081\u000f\u0018%@{}ú\u009crÏ\u0012¬Ê¼Jé-+\u0082\u0098$Äoð Ï·½¬@ù½\u000bê$EaÎü\n^\u0019\u0086h¯¼oÖã\u0084\b\u001d\u008e\u0018¥U\u0086r\\\u0004U]ó`\b?\u0006ï\u008cnÃj±\u0006±qûæk¦\u001f¾÷\u008e5ã®f/\u00123.ê¸2$\u007f¯\u008a`Gu¢Gk\u001fh<Æ\u0007¤z\u0007QC\u0016\u0004³ý\\\r\u0018]ÿ\u008cEàM\u00ad \u0014ÜP\u009d+«¬7\u001aê\u0092ÓZ¼l\u0096\u009e+ºP¨âpj\u001aí\u0018òJËý¦\u0089áD\u00890\u0089H\u0086 %{£ZK½\\\u000fÿ\u008a\u008b²§v\u0086>a\u0011Ñ\u0085Öý\u0012\u0004áge'\u0010\u0087cK\u00180?2âyÅ\u009eãÞ\u000fÔ{'iyo áÅ³äÐf{ ¾è÷ä¢\u0003\u000fè\u009d0Ê÷U\u0096×öÎ³VÀs¥»[©R>\bón\u0091Ð½\u001aÏà\u0010A|\u0093û+CQm\u00154\u0013ÝoÈâ\u0083"
         .length();
      char var3 = '\r';
      int var10 = -1;

      label52:
      while (true) {
         String var10000 = var4.substring(++var10, var10 + var3);
         int var10001 = -1;

         while (true) {
            char[] var23;
            label47: {
               char[] var13 = var10000.toCharArray();
               int var10003 = var13.length;
               int var8 = 0;
               var23 = var13;
               int _vf_len_1 = var10003;
               char[] var32;
               int var10004;
               if (var10003 <= 1) {
                  var32 = var13;
                  var10004 = var8;
               } else {
                  var23 = var13;
                  _vf_len_1 = var10003;
                  if (var10003 <= var8) {
                     break label47;
                  }

                  var32 = var13;
                  var10004 = var8;
               }

               while (true) {
                  var32[var10004] = (char)(var32[var10004] ^ switch (var8 % 7) {
                     case 0 -> 75;
                     case 1 -> 16;
                     case 2 -> 29;
                     case 3 -> 47;
                     case 4 -> 80;
                     case 5 -> 113;
                     default -> 92;
                  });
                  var8++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var32 = var23;
                  } else {
                     if (_vf_len_1 <= var8) {
                        break;
                     }

                     var32 = var23;
                     var10004 = var8;
                  }
               }
            }

            String var39 = new String(var23).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     break label52;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  if (var5 >= var7.length) {
                     break label52;
                  }
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label52;
                  }

                  var4 = "+Iú]\t\u0099ù¿\b\u008d×zçÀü`<";
                  var6 = "+Iú]\t\u0099ù¿\b\u008d×zçÀü`<".length();
                  var3 = '\b';
                  var10 = -1;
            }

            var10000 = var4.substring(++var10, var10 + var3);
            var10001 = 0;
         }
      }

                     c = var7;
                     w = new String[27];
                     long var0 = 95316967011174L;
                     long var29 = 2545042776206455762L ^ var0;
                     byte var20 = -1;
                     y = var29;
                     
                     }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 19781) & 65535;
      if (var3 < 0 || var3 >= w.length) {
         return "";
      }
      if (w[var3] == null) {
         char[] var4 = c[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 22;
            case 1 -> 129;
            case 2 -> 38;
            case 3 -> 228;
            case 4 -> 204;
            case 5 -> 93;
            case 6 -> 215;
            case 7 -> 238;
            case 8 -> 230;
            case 9 -> 224;
            case 10 -> 209;
            case 11 -> 68;
            case 12 -> 7;
            case 13 -> 183;
            case 14 -> 105;
            case 15 -> 222;
            case 16 -> 210;
            case 17 -> 134;
            case 18 -> 243;
            case 19 -> 173;
            case 20 -> 199;
            case 21 -> 24;
            case 22 -> 170;
            case 23 -> 0;
            case 24 -> 174;
            case 25 -> 95;
            case 26 -> 67;
            case 27 -> 202;
            case 28 -> 9;
            case 29 -> 55;
            case 30 -> 237;
            case 31 -> 197;
            case 32 -> 14;
            case 33 -> 144;
            case 34 -> 196;
            case 35 -> 25;
            case 36 -> 177;
            case 37 -> 71;
            case 38 -> 23;
            case 39 -> 161;
            case 40 -> 42;
            case 41 -> 1;
            case 42 -> 206;
            case 43 -> 189;
            case 44 -> 159;
            case 45 -> 117;
            case 46 -> 81;
            case 47 -> 69;
            case 48 -> 122;
            case 49 -> 119;
            case 50 -> 128;
            case 51 -> 29;
            case 52 -> 255;
            case 53 -> 79;
            case 54 -> 195;
            case 55 -> 88;
            case 56 -> 185;
            case 57 -> 103;
            case 58 -> 146;
            case 59 -> 198;
            case 60 -> 164;
            case 61 -> 2;
            case 62 -> 171;
            case 63 -> 17;
            case 64 -> 99;
            case 65 -> 150;
            case 66 -> 194;
            case 67 -> 124;
            case 68 -> 229;
            case 69 -> 78;
            case 70 -> 49;
            case 71 -> 15;
            case 72 -> 163;
            case 73 -> 158;
            case 74 -> 5;
            case 75 -> 176;
            case 76 -> 116;
            case 77 -> 92;
            case 78 -> 125;
            case 79 -> 143;
            case 80 -> 90;
            case 81 -> 86;
            case 82 -> 148;
            case 83 -> 241;
            case 84 -> 190;
            case 85 -> 43;
            case 86 -> 98;
            case 87 -> 162;
            case 88 -> 106;
            case 89 -> 108;
            case 90 -> 175;
            case 91 -> 168;
            case 92 -> 135;
            case 93 -> 201;
            case 94 -> 72;
            case 95 -> 64;
            case 96 -> 28;
            case 97 -> 216;
            case 98 -> 245;
            case 99 -> 57;
            case 100 -> 167;
            case 101 -> 232;
            case 102 -> 46;
            case 103 -> 41;
            case 104 -> 50;
            case 105 -> 242;
            case 106 -> 152;
            case 107 -> 138;
            case 108 -> 111;
            case 109 -> 141;
            case 110 -> 251;
            case 111 -> 34;
            case 112 -> 27;
            case 113 -> 85;
            case 114 -> 54;
            case 115 -> 59;
            case 116 -> 236;
            case 117 -> 203;
            case 118 -> 132;
            case 119 -> 32;
            case 120 -> 180;
            case 121 -> 246;
            case 122 -> 240;
            case 123 -> 155;
            case 124 -> 70;
            case 125 -> 149;
            case 126 -> 120;
            case 127 -> 100;
            case 128 -> 4;
            case 129 -> 166;
            case 130 -> 142;
            case 131 -> 16;
            case 132 -> 36;
            case 133 -> 211;
            case 134 -> 21;
            case 135 -> 56;
            case 136 -> 187;
            case 137 -> 62;
            case 138 -> 136;
            case 139 -> 113;
            case 140 -> 39;
            case 141 -> 6;
            case 142 -> 239;
            case 143 -> 26;
            case 144 -> 182;
            case 145 -> 217;
            case 146 -> 8;
            case 147 -> 207;
            case 148 -> 89;
            case 149 -> 118;
            case 150 -> 51;
            case 151 -> 137;
            case 152 -> 96;
            case 153 -> 109;
            case 154 -> 74;
            case 155 -> 31;
            case 156 -> 193;
            case 157 -> 126;
            case 158 -> 53;
            case 159 -> 130;
            case 160 -> 165;
            case 161 -> 102;
            case 162 -> 226;
            case 163 -> 252;
            case 164 -> 91;
            case 165 -> 19;
            case 166 -> 35;
            case 167 -> 220;
            case 168 -> 3;
            case 169 -> 75;
            case 170 -> 33;
            case 171 -> 80;
            case 172 -> 110;
            case 173 -> 73;
            case 174 -> 11;
            case 175 -> 151;
            case 176 -> 172;
            case 177 -> 84;
            case 178 -> 127;
            case 179 -> 205;
            case 180 -> 179;
            case 181 -> 208;
            case 182 -> 37;
            case 183 -> 101;
            case 184 -> 121;
            case 185 -> 169;
            case 186 -> 60;
            case 187 -> 178;
            case 188 -> 186;
            case 189 -> 218;
            case 190 -> 123;
            case 191 -> 223;
            case 192 -> 184;
            case 193 -> 76;
            case 194 -> 10;
            case 195 -> 115;
            case 196 -> 97;
            case 197 -> 61;
            case 198 -> 114;
            case 199 -> 44;
            case 200 -> 235;
            case 201 -> 83;
            case 202 -> 233;
            case 203 -> 181;
            case 204 -> 227;
            case 205 -> 12;
            case 206 -> 213;
            case 207 -> 219;
            case 208 -> 200;
            case 209 -> 77;
            case 210 -> 13;
            case 211 -> 107;
            case 212 -> 231;
            case 213 -> 214;
            case 214 -> 94;
            case 215 -> 253;
            case 216 -> 247;
            case 217 -> 191;
            case 218 -> 157;
            case 219 -> 45;
            case 220 -> 52;
            case 221 -> 250;
            case 222 -> 248;
            case 223 -> 112;
            case 224 -> 254;
            case 225 -> 30;
            case 226 -> 188;
            case 227 -> 87;
            case 228 -> 82;
            case 229 -> 48;
            case 230 -> 58;
            case 231 -> 140;
            case 232 -> 66;
            case 233 -> 65;
            case 234 -> 212;
            case 235 -> 156;
            case 236 -> 153;
            case 237 -> 249;
            case 238 -> 63;
            case 239 -> 192;
            case 240 -> 139;
            case 241 -> 18;
            case 242 -> 234;
            case 243 -> 104;
            case 244 -> 225;
            case 245 -> 47;
            case 246 -> 131;
            case 247 -> 244;
            case 248 -> 221;
            case 249 -> 133;
            case 250 -> 40;
            case 251 -> 160;
            case 252 -> 154;
            case 253 -> 20;
            case 254 -> 147;
            default -> 145;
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

         w[var3] = new String(var4).intern();
      }

      return w[var3];
   }

   public static record View(float i, float s, double z, class_243 x) {
      public static int f;

      public float yaw() {
         return this.i;
      }

      public float pitch() {
         return this.s;
      }

      public double distance() {
         return this.z;
      }

      public class_243 offset() {
         return this.x;
      }
   }
}
