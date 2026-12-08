package dev.purxiy.features.creamykeys;

import dev.purxiy.core.setting.BooleanSetting;
import dev.purxiy.core.setting.ModeSetting;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.FabricListener_C;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.module.FeatureModule;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_310;
import net.minecraft.class_3414;

public final class CreamyKeysModule extends FeatureModule {
   private ModuleContext U;
   private int l;
   public final ModeSetting C;
   public final BooleanSetting o;
   public final BooleanSetting i;
   public final BooleanSetting S;
   public final dev.purxiy.core.setting.NumberSetting Z;
   public final dev.purxiy.core.setting.NumberSetting m;
   public final dev.purxiy.core.setting.NumberSetting X;
   public final dev.purxiy.core.setting.NumberSetting F;
   public final dev.purxiy.core.setting.NumberSetting n;
   public final dev.purxiy.core.setting.NumberSetting t;
   private final Map<Integer, CreamyKeysModule.Inner_b> T;
   private final Map<Integer, CreamyKeysModule.Inner_b> P;
   private final Map<Integer, Integer> N;
   private final Map<Integer, Integer> k;
   private final List<CreamyKeysModule.r> b;
   private final Map<Integer, Long> e;
   private final Map<Integer, Long> v;
   private final long[] A;
   private final boolean[] O;
   private long w;
   private int J;
   private long Y;
   private double g;
   private long y;
   public static int G;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] f;
   private static final long h;

   public CreamyKeysModule() {
      super("creamy_keys", "Creamy Keys", "Your keyboard, with a sound of its own", "keyboard");
      this.T = new HashMap<>();
      this.P = new HashMap<>();
      this.N = new HashMap<>();
      this.k = new HashMap<>();
      this.b = new ArrayList<>();
      this.e = new HashMap<>();
      this.v = new HashMap<>();
      this.A = new long[3];
      this.O = new boolean[3];
      this.C = this.mode(
         "style",
         "Sound style",
         "Click a key to select and listen",
         "Creamy",
         Arrays.stream(CreamyKeySounds.Style.values()).map(var0 -> var0.F).toArray(String[]::new)
      );
      this.section("Keyboard");
      this.o = this.bool("keyboard", "Keyboard sounds", "Hear each press and release", true);
      this.Z = this.number("keyboard_volume", "Keyboard volume", null, 0.7, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.m = this.number("release_volume", "Release volume", "Relative to the key press", 0.85, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.section("Mouse");
      this.i = this.bool("mouse", "Mouse clicks", "Distinct left, right and middle clicks", true);
      this.X = this.number("mouse_volume", "Click volume", null, 0.65, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.S = this.bool("scroll", "Scroll wheel", "A soft notch in either direction", true);
      this.F = this.number("scroll_volume", "Scroll volume", null, 0.5, 0.0, 1.0, 0.05, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.section("Tuning");
      this.n = this.number("pitch", "Pitch", "Deep to bright", 1.0, 0.88, 1.12, 0.01, dev.purxiy.core.setting.NumberSetting.a.PERCENT);
      this.t = this.number(
         "variation", "Natural variation", "Alternate recorded takes with subtle touch variation", 0.02, 0.0, 0.08, 0.01, dev.purxiy.core.setting.NumberSetting.a.PERCENT
      );
      this.Z.visibleWhen(this.o::enabled);
      this.m.visibleWhen(this.o::enabled);
      this.X.visibleWhen(this.i::enabled);
      this.F.visibleWhen(this.S::enabled);
   }

   public CreamyKeySounds.Style style() {
      return CreamyKeySounds.Style.fromLabel(this.C.get());
   }

   public void onKeyboardInput(int var1, int var2, int var3) {
      long var4 = 78982541466826L;
      long var6 = var4 ^ 136362947274299L;
      long var8 = var4 ^ 83622238518307L;
      long var10 = var4 ^ 51601681997147L;
      long var12 = var4 ^ 128155998401413L;
      long var10001 = var4 ^ 139463092993805L;
      int var14 = (int)((var4 ^ 139463092993805L) >>> 48);
      int var15 = (int)((var4 ^ 139463092993805L) << 16 >>> 48);
      int var16 = (int)(var10001 << 32 >>> 32);
      long var17 = var4 ^ 120103916935551L;
      int var19 = var1 == -1 ? -var2 - 2 : var1;
      long var20 = System.nanoTime();
      if (var3 == 0) {
         this.e.remove(var19);
      } else if (var3 == 1 && this.e.putIfAbsent(var19, var20) == null) {
         this.v.put(var19, var20);
      }

      if (!class_310.method_1551().method_1569()) {
         this.T.clear();
      } else if (var3 == 0) {
         CreamyKeysModule.Inner_b var26 = this.T.remove(var19);
         if (var26 != null) {
            this.W(var26.release(), var26.pitch(), var26.gain() * this.Z.floatValue() * this.m.floatValue(), var10, 0);
         }
      } else if (!this.T(var8)) {
         this.T.clear();
      } else if (var3 == 1 && !this.T.containsKey(var19)) {
         CreamyKeySounds.Style var22 = this.style();
         int var23 = this.A(var19, var6);
         float var24 = this.Z(var17, o(var19, var12), true);
         float var25 = this.M((short)var14, (short)var15, var16);
         this.T.put(var19, new CreamyKeysModule.Inner_b(var22.release(var23), var24, var25));
         this.W(var22.press(var23), var24, var25 * this.Z.floatValue(), var10, 0);
      }
   }

   public void onMouseInput(int var1, int var2) {
      long var3 = 11341255058654L;
      long var5 = var3 ^ 133161369831693L;
      long var7 = var3 ^ 109313003988303L;
      long var10001 = var3 ^ 56428642731801L;
      int var9 = (int)((var3 ^ 56428642731801L) >>> 48);
      int var10 = (int)((var3 ^ 56428642731801L) << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      long var12 = var3 ^ 36003744538987L;
      if (var1 >= 0 && var1 < 3) {
         if (var2 == 1 && !this.O[var1]) {
            this.A[var1] = System.nanoTime();
         }

         this.O[var1] = var2 == 1 || var2 != 0 && this.O[var1];
      }

      if (!this.enabled() || !this.i.enabled() || !class_310.method_1551().method_1569()) {
         this.P.clear();
      } else if (var2 == 0) {
         CreamyKeysModule.Inner_b var17 = this.P.remove(var1);
         if (var17 != null) {
            this.W(var17.release(), var17.pitch(), var17.gain() * this.X.floatValue(), var7, 0);
         }
      } else if (var2 == 1 && !this.P.containsKey(var1)) {
         int var14 = this.j(var1, var5);
         float var15 = this.Z(var12, 1.0F, true);
         float var16 = this.M((short)var9, (short)var10, var11);
         this.P.put(var1, new CreamyKeysModule.Inner_b(CreamyKeySounds.mouseRelease(var1, var14), var15, var16));
         this.W(CreamyKeySounds.mousePress(var1, var14), var15, var16 * this.X.floatValue(), var7, 0);
      }
   }

   public void onMouseScroll(double var1) {
      long var3 = 68581371491981L;
      long var5 = var3 ^ 96087645239068L;
      long var7 = var3 ^ 22752745812792L;
      if (Double.isFinite(var1) && var1 != 0.0) {
         this.w = System.nanoTime();
         this.J = var1 > 0.0 ? 1 : -1;
      }

      if (!this.enabled() || !this.S.enabled() || !class_310.method_1551().method_1569()) {
         this.g = 0.0;
         this.y = 0L;
      } else if (Double.isFinite(var1) && var1 != 0.0) {
         this.g += var1;
         if (!(Math.abs(this.g) < 1.0)) {
            boolean var9 = this.g > 0.0;
            this.g %= 1.0;
            long var10 = System.nanoTime();
            if (var10 - this.y >= 9000000L) {
               this.y = var10;
               this.W(var9 ? CreamyKeySounds.L : CreamyKeySounds.S, this.Z(var7, 1.0F, false), this.F.floatValue(), var5, 0);
            }
         }
      }
   }

   public void preview(CreamyKeySounds.Style var1, int var2) {
      long var3 = 70390915254074L;
      long var5 = var3 ^ 136158485183947L;
      long var7 = var3 ^ 45349834114731L;
      long var9 = var3 ^ 126847630092405L;
      long var10001 = var3 ^ 133074984756477L;
      int var11 = (int)((var3 ^ 133074984756477L) >>> 48);
      int var12 = (int)((var3 ^ 133074984756477L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
      long var14 = var3 ^ 117559569547919L;
      int var16 = this.A(var2, var5);
      float var17 = this.Z(var14, o(var2, var9), true);
      float var18 = this.M((short)var11, (short)var12, var13);
      this.W(var1.press(var16), var17, var18 * this.Z.floatValue(), var7, 0);
      this.W(var1.release(var16), var17, var18 * this.Z.floatValue() * this.m.floatValue(), var7, 3);
   }

   public void previewMouse(int var1) {
      long var2 = 134890182339492L;
      long var4 = var2 ^ 10866438817399L;
      long var6 = var2 ^ 21532497275445L;
      long var10001 = var2 ^ 74407475726435L;
      int var8 = (int)((var2 ^ 74407475726435L) >>> 48);
      int var9 = (int)((var2 ^ 74407475726435L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      long var11 = var2 ^ 88239037427217L;
      int var13 = this.j(var1, var4);
      float var14 = this.Z(var11, 1.0F, true);
      float var15 = this.M((short)var8, (short)var9, var10);
      this.W(CreamyKeySounds.mousePress(var1, var13), var14, var15 * this.X.floatValue(), var6, 0);
      this.W(CreamyKeySounds.mouseRelease(var1, var13), var14, var15 * this.X.floatValue(), var6, 2);
   }

   public boolean keyDown(int var1) {
      return this.T.containsKey(var1);
   }

   public void audition() {
      this.Y = System.nanoTime() + 250000000L;
   }

   private boolean T(long var1) {
      boolean var3 = false;
      int var10000 = ((this.enabled()) ? 1 : 0);
      boolean var10001 = false;
      if (var1 > 1L) {
         if (true) {
            if (var10000 != 0 && this.o.enabled()) {
               return true;
            }

            long var4;
            var10000 = (var4 = System.nanoTime() - this.Y) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         }

         var10001 = false;
      }

      if (var10001) {
         return var10000 != 0;
      } else {
         return (((var10000 >= 0 ? 0 : 1)) != 0);
      }
   }

   public boolean physicallyDown(int var1) {
      return this.e.containsKey(var1);
   }

   public long lastPress(int var1) {
      return this.v.getOrDefault(var1, 0L);
   }

   public boolean buttonDown(int var1) {
      return var1 >= 0 && var1 < 3 && this.O[var1];
   }

   public long lastClick(int var1) {
      return var1 >= 0 && var1 < 3 ? this.A[var1] : 0L;
   }

   public long lastScroll() {
      return this.w;
   }

   public int scrollDirection() {
      return this.J;
   }

   public void tick() {
      long var1 = 127724557543763L;
      long var3 = (var1 ^ 62089198785673L) >>> 32;
      int var5 = (int)((var1 ^ 62089198785673L) << 32 >>> 32);
      long var6 = var1 ^ 140679227378106L;
      long var8 = System.nanoTime();
      this.b.removeIf(var6x -> {
         long var7 = var3 << 32 | (long)var5 << 32 >>> 32;
         long var9 = var7 ^ 41135216917579L;
         boolean var11 = false;
         if (var8 < var6x.due()) {
            return false;
         } else {
            this.W(var6x.sound(), var6x.pitch(), var6x.volume(), var9, 0);
            return true;
         }
      });
      boolean var10 = class_310.method_1551().method_1569();
      if (!var10) {
         this.e.clear();
         Arrays.fill(this.O, false);
      }

      if (!var10 || !this.T(var6) && var8 > this.Y + 2000000000L) {
         this.T.clear();
      }

      if (!this.enabled() || !var10 || !this.i.enabled()) {
         this.P.clear();
      }

      if (!this.enabled() || !var10 || !this.S.enabled()) {
         this.g = 0.0;
         this.y = 0L;
      }
   }

   @Override
   protected void onDisable() {
      this.b.clear();
      this.e.clear();
      this.v.clear();
      this.Y = 0L;
      Arrays.fill(this.O, false);
      this.T.clear();
      this.P.clear();
      this.N.clear();
      this.k.clear();
      this.g = 0.0;
      this.y = 0L;
   }

   private void W(class_3414 var1, float var2, float var3, long var4, int var6) {
      boolean var7 = false;
      if (!(var3 <= 0.001F)) {
         if (true) {
            if (var6 <= 0) {
               this.U.metric("plays", (double)(++this.l));
               this.U.metric("gain", (double)Math.min(var3, 1.0F));
               this.U.metric("pitch", (double)var2);
               class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var1, var2, Math.min(var3, 1.0F)));
            } else {
               this.b.add(new CreamyKeysModule.r(var1, var2, var3, System.nanoTime() + (long)var6 * h));
            }
         }
      }
   }

   private float Z(long var1, float var3, boolean var4) {
      boolean var5 = false;
      float var6 = var4 ? this.t.floatValue() * 0.15F : 0.0F;
      float var7 = var6 > 0.0F ? ThreadLocalRandom.current().nextFloat(-var6, var6) : 0.0F;
      return Math.clamp(this.n.floatValue() * var3 * (1.0F + var7), 0.5F, 2.0F);
   }

   private static int r(int var0, long var1) {
      boolean var3 = false;
      int var10000 = var0;
      short var10001 = 0;
      if (var1 >= 0L) {
         if (true) {
            var10001 = 25364;
            long var10002 = 7457344355093637539L ^ var1;
            if (var0 == 32) {
               short var8 = 21500;
               long var22 = 8527936428577970508L ^ var1;
               return 12;
            }

            var10000 = var0;
         }

         var10001 = 0;
      }

      label147: {
         label128: {
            label129: {
               if (var1 >= 0L) {
                  if (var10001 != 0) {
                     return var10000;
                  }

                  var10001 = 22478;
                  if (var1 <= 1L) {
                     break label129;
                  }

                  long var23 = 5408886774961495414L ^ var1;
                  var10001 = 257;
               }

               if (var10000 == var10001) {
                  break label128;
               }

               var10000 = var0;
               var10001 = 0;
            }

            if (var1 < 0L) {
               break label147;
            }

            if (var10001 == 0) {
               var10001 = 16164;
               long var24 = 1594075315484538266L ^ var1;
               if (var10000 == 335) {
                  break label128;
               }

               var10000 = var0;
            }

            var10001 = 0;
            break label147;
         }

         short var4 = 4035;
         long var12 = 7151031848085390704L ^ var1;
         return 13;
      }

      label99: {
         label98: {
            label132: {
               label133: {
                  if (var1 >= 0L) {
                     if (var10001 != 0) {
                        break label98;
                     }

                     var10001 = 8772;
                     if (var1 < 0L) {
                        break label133;
                     }

                     long var25 = 1997789555190573296L ^ var1;
                     var10001 = 65;
                  }

                  if (var10000 < var10001) {
                     break label132;
                  }

                  var10000 = var0;
                  var10001 = 0;
               }

               if (var1 <= 1L) {
                  break label99;
               }

               if (var10001 != 0) {
                  break label98;
               }

               if (var1 < 1L) {
                  return var10000 % a(24490, 6085877983471785233L ^ var1);
               }

               long var27 = 6085877983471785233L ^ var1;
               if (var10000 <= 90) {
                  var10001 = 15225;
                  var27 = 5304559667060945347L ^ var1;
                  return (var0 - 65) % a(24720, 6902138975990934061L ^ var1);
               }
            }

            var10000 = var0;
         }

         var10001 = 0;
      }

      if (var1 >= 0L) {
         if (var10001 != 0) {
            return var10000;
         }

         long var29 = 2020159756445111959L ^ var1;
         if (var1 <= 1L) {
            return Math.floorMod(var10000, a(23598, var29));
         }

         var10001 = 48;
      }

      if (var10000 >= var10001) {
         short var17 = 0;
         if (var1 > 0L) {
            if (false) {
               return var0;
            }

            long var33 = 569012381656300649L ^ var1;
            if (var1 < 0L) {
               return Math.floorMod(var0, a(14038, var33));
            }

            var17 = 57;
         }

         if (var0 <= var17) {
            int var5 = 3598;
            long var19 = 8350820001219904699L ^ var1;
            var5 = 26 + var0;
            var17 = 18213;
            long var31 = 3583551246049725843L ^ var1;
            var5 -= 48;
            var17 = 24720;
            var31 = 6902138975990934061L ^ var1;
            return var5 % 12;
         }
      }

      var10001 = 7842;
      long var30 = 3691977793293095955L ^ var1;
      return Math.floorMod(var0 * 17, a(24720, 6902138975990934061L ^ var1));
   }

   private static float o(int var0, long var1) {
      short var10002 = 6629;
      long var10003 = 8959869951288188931L ^ var1;
      int var10001 = var0 * 13;
      var10002 = 21182;
      var10003 = 8491339760158763862L ^ var1;
      return 0.997F + (float)Math.floorMod(var10001, 7) * 0.001F;
   }

   private int A(int var1, long var2) {
      long var4 = var2 ^ 92909669934820L;
      int var7 = r(var1, var4);
      byte var6 = 0;
      float var20;
      int var10000 = (var20 = this.t.floatValue() - 0.001F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
      if (var6 == 0) {
         if (var10000 > 0) {
            short var10001 = var6;
            if (var2 > 1L) {
               if (var6 != 0) {
                  return var7;
               }

               var10001 = 24720;
               long var10002 = 6902054863539932361L ^ var2;
               var10001 = 12;
            }

            if (var7 < var10001) {
               label42: {
                  Integer var8 = this.N.get(var1);
                  Integer var10 = var8;
                  if (var6 == 0) {
                     if (var8 == null) {
                        var10000 = var7;
                        break label42;
                     }

                     var10 = var8;
                  }

                  int var11 = var10;
                  short var15 = ((ThreadLocalRandom.current().nextBoolean()) ? (short)1 : (short)0);
                  if (var6 == 0) {
                     if (var15 != 0) {
                        var15 = 4;
                     } else {
                        var15 = 24974;
                        long var18 = 3704269827188460992L ^ var2;
                        var15 = 8;
                     }
                  }

                  var11 += var15;
                  var15 = 24720;
                  long var19 = 6902054863539932361L ^ var2;
                  var10000 = var11 % 12;
               }

               int var9 = var10000;
               this.N.put(var1, var9);
               return var9;
            }
         }

         var10000 = var7;
      }

      return var10000;
   }

   private int j(int var1, long var2) {
      boolean var4 = false;
      if (!(this.t.floatValue() <= 0.001F)) {
         byte var10001 = 0;
         if (var2 >= 0L) {
            if (false) {
               return var1;
            }

            var10001 = 2;
         }

         if (var1 != var10001) {
            Integer var5 = this.k.get(var1);
            int var6 = var5 == null ? 0 : (var5 + ThreadLocalRandom.current().nextInt(1, 3)) % 3;
            this.k.put(var1, var6);
            return var6;
         }
      }

      return 0;
   }

   private float M(short var1, short var2, int var3) {
      float var7 = this.t.floatValue() * 1.5F;
      boolean var6 = false;
      float var10000 = var7;
      if (!var6) {
         if (var7 <= 0.0F) {
            return 1.0F;
         }

         var10000 = 1.0F;
      }

      return var10000 + ThreadLocalRandom.current().nextFloat(-var7, var7);
   }

   @Override
   protected void attach(ModuleContext var1) throws Exception {
      this.U = var1;
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onKey(this::onKeyboardInput));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onMouseButton((var3, var4x) -> {
         boolean var5 = false;
         if (var4x != 1 || !(class_310.method_1551().field_1755 instanceof CreamykeysScreen var6) || !var6.previewHovered()) {
            this.onMouseInput(var3, var4x);
         }
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onScroll(0, (var1x, var3) -> {
         this.onMouseScroll(var3);
         return false;
      }));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(var1x -> this.tick()));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onDisconnect(var1x -> this.onDisable()));
      var1.own(ModuleBridge.register(this.id(), this.getClass().getClassLoader(), () -> new CreamykeysScreen(this)));
   }

   @Override
   protected FabricListener_C.p createPreview() {
      return new CreamykeysHelper_Z(this);
   }
   static {
      String[] var13 = new String[38];
      int var11 = 0;
      String var10 = "×½t\u008e\u009eÎ`&Gtn\u0095¬PÝ4\u007f¢(Æó\\ Iµ.A´/4Î\u008cbîd/?\u0080\u000f·N$«VrÈçåî>^c\u0086<\b\u009cDAêúZ]â\u0005#\u008bç\u009f\u0085\u000b´eu8á{QÒ\u001b¬\u0010\b8ýñÝì¼\u009f>\fÎ\u0015Á\u009am&õ\f8\u008aáÆ\u000e\u001e»\u001a\u0012(°ßÔ¤È\u0089\u0005õì\u000e \u0098$c\u0086.i\u009f-,+5\u0001«\u0005\u000eq,q]\bh\u0012û \u00ad\u0003·É\u0005Ï&^*²\u0004\u0097Ä\u0099r\r7W\u0000C»Î;Î\\\u0084µ÷@\u000bO\u0092,wÑ%Stî\u0091'\u0006>\u0013þ\u0019ùH\u0011g¶\u0096'±\u0016\u0094/å)¿êâ\u009fø\u0086¼\t±Æu5\u0018ÞÕÎp\f'Ó/1!A¦ãà\u0002Y\u0015\u0019 lùìAñV\u009f²ÇÔÉ$\u0087\u009bUX\"\u009få'j\u001f\u008b\u0090\u0005p\b29\u0013 \nc\u008a'\u0095\u0083'ô\"VòÈ4 Ü\u0005S\u0018-Éê\u0096&\u0011$JHö\u001b\u000e\u0092\u009c\u0005%±¼\u000eÂ\u000e-ÉX\\`yÖ\u0092\u0085\u0090\u00ad\u000eq\u008d\u0005b[Ï\u0085\u0080\u000b\u0013´¥\u0002û<m\u001a\f\u0091ò\u0006,CBü\u0007ã\u0005×\u008clÀX\fm<o.Vcùz\u0093:»\t\u000f\u008e\u009b'\u00116%Ä\r\u001b¶qé\u0091C\f @=\u009b%ã\u001a\u0004W+´MïÎ\u0003\u0013ä-\u0018óg\u0013{k¾é¦Ty·©êÖ\u000f%Év[\u001cl\u0081$Ì\u0093\u001bMÜ×¥\u001béç\u0094\u008e\u0014À52cà°¡E\u0089\u0092ì§\u001e6\b®Àe=åöÜ&íº\u008b®î\t\bvÎÑQVß¾¡ìð\u000fÙV\u008cÑ;\u009a-= ñ´Z\u0092C\u0013hö\u000f\u0011\u0014\u0006Àªþüd9\f\u008cq\u00ad\u0016àÈQB\u001e6\u0086\u0093";
      int var12 = "×½t\u008e\u009eÎ`&Gtn\u0095¬PÝ4\u007f¢(Æó\\ Iµ.A´/4Î\u008cbîd/?\u0080\u000f·N$«VrÈçåî>^c\u0086<\b\u009cDAêúZ]â\u0005#\u008bç\u009f\u0085\u000b´eu8á{QÒ\u001b¬\u0010\b8ýñÝì¼\u009f>\fÎ\u0015Á\u009am&õ\f8\u008aáÆ\u000e\u001e»\u001a\u0012(°ßÔ¤È\u0089\u0005õì\u000e \u0098$c\u0086.i\u009f-,+5\u0001«\u0005\u000eq,q]\bh\u0012û \u00ad\u0003·É\u0005Ï&^*²\u0004\u0097Ä\u0099r\r7W\u0000C»Î;Î\\\u0084µ÷@\u000bO\u0092,wÑ%Stî\u0091'\u0006>\u0013þ\u0019ùH\u0011g¶\u0096'±\u0016\u0094/å)¿êâ\u009fø\u0086¼\t±Æu5\u0018ÞÕÎp\f'Ó/1!A¦ãà\u0002Y\u0015\u0019 lùìAñV\u009f²ÇÔÉ$\u0087\u009bUX\"\u009få'j\u001f\u008b\u0090\u0005p\b29\u0013 \nc\u008a'\u0095\u0083'ô\"VòÈ4 Ü\u0005S\u0018-Éê\u0096&\u0011$JHö\u001b\u000e\u0092\u009c\u0005%±¼\u000eÂ\u000e-ÉX\\`yÖ\u0092\u0085\u0090\u00ad\u000eq\u008d\u0005b[Ï\u0085\u0080\u000b\u0013´¥\u0002û<m\u001a\f\u0091ò\u0006,CBü\u0007ã\u0005×\u008clÀX\fm<o.Vcùz\u0093:»\t\u000f\u008e\u009b'\u00116%Ä\r\u001b¶qé\u0091C\f @=\u009b%ã\u001a\u0004W+´MïÎ\u0003\u0013ä-\u0018óg\u0013{k¾é¦Ty·©êÖ\u000f%Év[\u001cl\u0081$Ì\u0093\u001bMÜ×¥\u001béç\u0094\u008e\u0014À52cà°¡E\u0089\u0092ì§\u001e6\b®Àe=åöÜ&íº\u008b®î\t\bvÎÑQVß¾¡ìð\u000fÙV\u008cÑ;\u009a-= ñ´Z\u0092C\u0013hö\u000f\u0011\u0014\u0006Àªþüd9\f\u008cq\u00ad\u0016àÈQB\u001e6\u0086\u0093"
         .length();
      char var9 = '&';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var34;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var34 = var21;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var21;
                  var10004 = var14;
               } else {
                  var34 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var45 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var14 % 7) {
                     case 0 -> 45;
                     case 1 -> 7;
                     case 2 -> 44;
                     case 3 -> 41;
                     case 4 -> 110;
                     case 5 -> 109;
                     default -> 63;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var45 = var34;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var45 = var34;
                     var10004 = var14;
                  }
               }
            }

            String var52 = new String(var34).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     c = new String[38];
                     long var0 = 42330139504085L;
                     long[] var6 = new long[17];
                     int var3 = 0;
                     String var4 = "\u0090¨Äù\u0095a@BNÅ\u0081\u0013\u0017]¤\u008b\u0094òË9C\u008a-·Ô´\u0002}`\u001a'gö\u0085e\u00ad¼ÅÅ\u0015ç\u0002ÃØ\u0011\u0005M\u0090B-`}:Fb\u0094\u0002C\u001bâ^8\u001báE¥\u0089½=\u0015)Ë°\u000el\u008eúËô½f¨(X´é¨\u0080ðDd²÷´åÂ¸1æ\u0089/Z¼c\rx4ç%w\u0098CÐ\u0082ÔÂ\u0005wÙq";
                     int var5 = "\u0090¨Äù\u0095a@BNÅ\u0081\u0013\u0017]¤\u008b\u0094òË9C\u008a-·Ô´\u0002}`\u001a'gö\u0085e\u00ad¼ÅÅ\u0015ç\u0002ÃØ\u0011\u0005M\u0090B-`}:Fb\u0094\u0002C\u001bâ^8\u001báE¥\u0089½=\u0015)Ë°\u000el\u008eúËô½f¨(X´é¨\u0080ðDd²÷´åÂ¸1æ\u0089/Z¼c\rx4ç%w\u0098CÐ\u0082ÔÂ\u0005wÙq"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var56 = var40 ^ var0;
                           switch (var53) {
                              case 0:
                                 var19[var28] = var56;
                                 if (var2 >= var5) {
                                    d = var6;
                                    f = new Integer[17];
                                    long var42 = 42330159013205L ^ var0;
                                    byte var31 = -1;
                                    h = var42;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var56;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "¨§\u0098Øë\u0099õazØ^\u0016\u0016r\u001aì";
                                 var5 = "¨§\u0098Øë\u0099õazØ^\u0016\u0016r\u001aì".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var52;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "nÜ\u000f2Zàx\u000b¤<ªà£4\u0089é¥p×áUkb>>mÐùç9,b\u0087\u0098G\u0002 ¼$\u0016\u0081Ý\u009c\u0081\f¨\u0015ò\u0012Ac\u001cîçt½!Dè\u008bÒd\u0098(f¦";
                  var12 = "nÜ\u000f2Zàx\u000b¤<ªà£4\u0089é¥p×áUkb>>mÐùç9,b\u0087\u0098G\u0002 ¼$\u0016\u0081Ý\u009c\u0081\f¨\u0015ò\u0012Ac\u001cîçt½!Dè\u008bÒd\u0098(f¦"
                     .length();
                  var9 = '\r';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 11917) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 3;
            case 1 -> 150;
            case 2 -> 138;
            case 3 -> 237;
            case 4 -> 205;
            case 5 -> 107;
            case 6 -> 169;
            case 7 -> 242;
            case 8 -> 130;
            case 9 -> 54;
            case 10 -> 234;
            case 11 -> 154;
            case 12 -> 62;
            case 13 -> 98;
            case 14 -> 251;
            case 15 -> 173;
            case 16 -> 27;
            case 17 -> 18;
            case 18 -> 44;
            case 19 -> 167;
            case 20 -> 161;
            case 21 -> 249;
            case 22 -> 131;
            case 23 -> 192;
            case 24 -> 137;
            case 25 -> 87;
            case 26 -> 10;
            case 27 -> 78;
            case 28 -> 113;
            case 29 -> 72;
            case 30 -> 182;
            case 31 -> 135;
            case 32 -> 115;
            case 33 -> 0;
            case 34 -> 68;
            case 35 -> 162;
            case 36 -> 134;
            case 37 -> 56;
            case 38 -> 16;
            case 39 -> 85;
            case 40 -> 116;
            case 41 -> 141;
            case 42 -> 163;
            case 43 -> 65;
            case 44 -> 216;
            case 45 -> 254;
            case 46 -> 136;
            case 47 -> 227;
            case 48 -> 58;
            case 49 -> 66;
            case 50 -> 88;
            case 51 -> 23;
            case 52 -> 158;
            case 53 -> 114;
            case 54 -> 238;
            case 55 -> 215;
            case 56 -> 149;
            case 57 -> 89;
            case 58 -> 128;
            case 59 -> 170;
            case 60 -> 97;
            case 61 -> 178;
            case 62 -> 213;
            case 63 -> 92;
            case 64 -> 75;
            case 65 -> 35;
            case 66 -> 155;
            case 67 -> 50;
            case 68 -> 144;
            case 69 -> 67;
            case 70 -> 79;
            case 71 -> 247;
            case 72 -> 94;
            case 73 -> 31;
            case 74 -> 96;
            case 75 -> 143;
            case 76 -> 9;
            case 77 -> 189;
            case 78 -> 125;
            case 79 -> 127;
            case 80 -> 235;
            case 81 -> 120;
            case 82 -> 248;
            case 83 -> 209;
            case 84 -> 15;
            case 85 -> 212;
            case 86 -> 181;
            case 87 -> 108;
            case 88 -> 157;
            case 89 -> 126;
            case 90 -> 232;
            case 91 -> 201;
            case 92 -> 246;
            case 93 -> 185;
            case 94 -> 132;
            case 95 -> 82;
            case 96 -> 151;
            case 97 -> 165;
            case 98 -> 73;
            case 99 -> 159;
            case 100 -> 233;
            case 101 -> 148;
            case 102 -> 26;
            case 103 -> 28;
            case 104 -> 91;
            case 105 -> 104;
            case 106 -> 90;
            case 107 -> 52;
            case 108 -> 22;
            case 109 -> 95;
            case 110 -> 123;
            case 111 -> 153;
            case 112 -> 176;
            case 113 -> 202;
            case 114 -> 119;
            case 115 -> 184;
            case 116 -> 228;
            case 117 -> 231;
            case 118 -> 70;
            case 119 -> 253;
            case 120 -> 2;
            case 121 -> 195;
            case 122 -> 42;
            case 123 -> 250;
            case 124 -> 230;
            case 125 -> 41;
            case 126 -> 199;
            case 127 -> 39;
            case 128 -> 112;
            case 129 -> 100;
            case 130 -> 218;
            case 131 -> 221;
            case 132 -> 49;
            case 133 -> 177;
            case 134 -> 117;
            case 135 -> 220;
            case 136 -> 63;
            case 137 -> 197;
            case 138 -> 25;
            case 139 -> 57;
            case 140 -> 145;
            case 141 -> 147;
            case 142 -> 48;
            case 143 -> 191;
            case 144 -> 171;
            case 145 -> 74;
            case 146 -> 6;
            case 147 -> 24;
            case 148 -> 243;
            case 149 -> 118;
            case 150 -> 21;
            case 151 -> 11;
            case 152 -> 99;
            case 153 -> 200;
            case 154 -> 168;
            case 155 -> 139;
            case 156 -> 80;
            case 157 -> 156;
            case 158 -> 244;
            case 159 -> 180;
            case 160 -> 8;
            case 161 -> 84;
            case 162 -> 30;
            case 163 -> 229;
            case 164 -> 1;
            case 165 -> 93;
            case 166 -> 198;
            case 167 -> 53;
            case 168 -> 224;
            case 169 -> 109;
            case 170 -> 172;
            case 171 -> 194;
            case 172 -> 71;
            case 173 -> 14;
            case 174 -> 32;
            case 175 -> 81;
            case 176 -> 214;
            case 177 -> 236;
            case 178 -> 186;
            case 179 -> 219;
            case 180 -> 152;
            case 181 -> 252;
            case 182 -> 223;
            case 183 -> 140;
            case 184 -> 47;
            case 185 -> 203;
            case 186 -> 240;
            case 187 -> 102;
            case 188 -> 226;
            case 189 -> 187;
            case 190 -> 133;
            case 191 -> 13;
            case 192 -> 146;
            case 193 -> 208;
            case 194 -> 121;
            case 195 -> 17;
            case 196 -> 206;
            case 197 -> 7;
            case 198 -> 124;
            case 199 -> 164;
            case 200 -> 111;
            case 201 -> 33;
            case 202 -> 46;
            case 203 -> 51;
            case 204 -> 19;
            case 205 -> 174;
            case 206 -> 239;
            case 207 -> 110;
            case 208 -> 86;
            case 209 -> 225;
            case 210 -> 69;
            case 211 -> 61;
            case 212 -> 5;
            case 213 -> 193;
            case 214 -> 166;
            case 215 -> 45;
            case 216 -> 196;
            case 217 -> 122;
            case 218 -> 4;
            case 219 -> 76;
            case 220 -> 217;
            case 221 -> 241;
            case 222 -> 142;
            case 223 -> 83;
            case 224 -> 38;
            case 225 -> 255;
            case 226 -> 183;
            case 227 -> 211;
            case 228 -> 106;
            case 229 -> 210;
            case 230 -> 55;
            case 231 -> 20;
            case 232 -> 188;
            case 233 -> 36;
            case 234 -> 59;
            case 235 -> 34;
            case 236 -> 222;
            case 237 -> 12;
            case 238 -> 160;
            case 239 -> 175;
            case 240 -> 129;
            case 241 -> 204;
            case 242 -> 77;
            case 243 -> 179;
            case 244 -> 105;
            case 245 -> 37;
            case 246 -> 29;
            case 247 -> 207;
            case 248 -> 64;
            case 249 -> 40;
            case 250 -> 190;
            case 251 -> 43;
            case 252 -> 60;
            case 253 -> 245;
            case 254 -> 101;
            default -> 103;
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

         c[var3] = new String(var4).intern();
      }

      return c[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22191;
      if (f[var3] == null) {
         f[var3] = (int)(d[var3] ^ var1);
      }

      return f[var3];
   }

   private static record Inner_b(class_3414 m, float h, float c) {
      public class_3414 release() {
         return this.m;
      }

      public float pitch() {
         return this.h;
      }

      public float gain() {
         return this.c;
      }
   }

   private static record r(class_3414 g, float n, float D, long k) {
      public class_3414 sound() {
         return this.g;
      }

      public float pitch() {
         return this.n;
      }

      public float volume() {
         return this.D;
      }

      public long due() {
         return this.k;
      }
   }
}
