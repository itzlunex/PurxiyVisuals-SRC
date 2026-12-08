package dev.purxiy.features.targethud;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.purxiy.core.asset.AssetListener_U;
import dev.purxiy.hud.HudElement;
import dev.purxiy.hud.HudHelper_W;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.ModuleBridge;
import dev.purxiy.loader.fabric.mixin.LivingEntityAccessor;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.core.i18n.I18n;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.font.FontResource;
import dev.purxiy.gfx.font.FontMode2;
import dev.purxiy.gfx.font.FontInterRegular;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1044;
import net.minecraft.class_1068;
import net.minecraft.class_11890;
import net.minecraft.class_11901;
import net.minecraft.class_12137;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1569;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3988;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_9334;
import net.minecraft.class_9381;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import javax.annotation.Nullable;

public final class TargetHud extends HudElement {
   private static final float H = 180.0F;
   private static final float rp = 66.0F;
   public static final float A = 180.0F;
   public static final float rV = 66.0F;
   private static final float e = 7.0F;
   private static final float Z = 9.0F;
   private static final float P = 26.0F;
   private static final float q = 6.0F;
   private static final float rg = 41.0F;
   private static final float rf = 13.5F;
   private static final float rG = 27.0F;
   private static final float rq = 38.5F;
   private static final float y = 3.5F;
   private static final float r0 = 44.0F;
   private static final float rA = 1.5F;
   private static final float rj = 49.0F;
   private static final float G = 12.0F;
   private static final float rx = 4.0F;
   private static final float Y = 52.666668F;
   private static final float rJ = 11.0F;
   private static final float C = 0.45F;
   private static final float I = 0.26F;
   private static final float N = 3.4F;
   private static final float rc = 6.8F;
   private static final float s = 0.2F;
   private static final float rw = 0.1F;
   private static final float f = 7.0F;
   private static final float rR = 5.0F;
   private static final float E = 0.34F;
   private static final float J = 0.5F;
   private static final int i;
   private static final int o;
   private static final int k;
   private static final int rD;
   private static final float M = -1000.0F;
   private static final AssetListener_U V;
   private static final AssetListener_U g;
   private static final AssetListener_U r_;
   private static final class_1304[] r5;
   private static final UUID rW;
   @Nullable
   private static Int2ObjectOpenHashMap<class_6880<class_1291>> p;
   @Nullable
   private static Map<class_6880<class_1291>, String> rU;
   public final dev.purxiy.core.setting.ModeSetting a;
   private final dev.purxiy.core.setting.NumberSetting d;
   private final dev.purxiy.core.setting.NumberSetting rL;
   private final dev.purxiy.core.setting.ModeSetting S;
   private final dev.purxiy.core.setting.BooleanSetting h;
   private final dev.purxiy.core.setting.BooleanSetting rz;
   private final dev.purxiy.core.setting.ModeSetting R;
   private final dev.purxiy.core.setting.BooleanSetting[] j;
   private final dev.purxiy.core.setting.ModeSetting K;
   private final dev.purxiy.core.setting.BooleanSetting z;
   private final dev.purxiy.core.setting.ModeSetting n;
   @Nullable
   private TargetHud.Inner_o ry;
   @Nullable
   private TargetHud.Inner_o b;
   private float rt;
   private boolean u;
   private long B;
   private PvpMode x;
   @Nullable
   private PvpMode rS;
   private String T;
   private String rF;
   private float t;
   private float rX;
   private final dev.purxiy.core.asset.AssetHelper_O rO;
   private boolean X;
   private final Object2FloatOpenHashMap<UUID> O;
   private final TargetHud.Inner_g[] v;
   private final TargetHud.Inner_g[] c;
   @Nullable
   private class_1799[] L;
   @Nullable
   private class_1799[] rh;
   private final float[] W;
   private final float[] F;
   private int rE;
   private int rB;
   private float U;
   private float rn;
   private float r4;
   private float r;
   private float l;
   private float Q;
   private float w;
   private float m;
   private boolean r1;
   private final dev.purxiy.core.asset.AssetHelper_O D;
   private final dev.purxiy.core.asset.AssetHelper_O rs;
   public static int rK;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;

   public TargetHud() {
      super("target_hud", "Target HUD", "Health and fight stats of whoever you aim at", "crosshair", 0.62, 0.56);
      this.j = new dev.purxiy.core.setting.BooleanSetting[PvpMode.values().length];
      this.B = -1L;
      this.x = PvpMode.s;
      this.T = "";
      this.rF = "";
      this.t = -1000.0F;
      this.rX = 1.0F;
      this.rO = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 40.0F);
      this.X = true;
      this.O = new Object2FloatOpenHashMap();
      this.v = new TargetHud.Inner_g[]{new TargetHud.Inner_g(), new TargetHud.Inner_g(), new TargetHud.Inner_g()};
      this.c = new TargetHud.Inner_g[]{new TargetHud.Inner_g(), new TargetHud.Inner_g(), new TargetHud.Inner_g()};
      this.W = new float[2];
      this.F = new float[4];
      this.rE = 1;
      this.rB = 1;
      this.U = 1.0F;
      this.rn = 1.0F;
      this.m = 1.0F;
      this.D = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 420.0F, 42.0F);
      this.rs = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      String[] var102 = new String[2];
      var102[0] = "Screen";
      var102[1] = "Beside target";
      this.a = this.mode("placement", "Placement", "On your screen, or in the world right beside whoever you fight", "Screen", var102);
      this.d = this.number("range", "Range", "How far away someone can be when you aim at them", 12.0, 3.0, 64.0, 1.0, dev.purxiy.core.setting.NumberSetting.a.unit(" blocks"));
      this.rL = this.number("hold", "Hold time", "How long it stays after you look away", 3.0, 0.0, 10.0, 0.5, dev.purxiy.core.setting.NumberSetting.a.unit("s"));
      String[] var106 = new String[2];
      var106[0] = "Players";
      var106[1] = "Players & mobs";
      this.S = this.mode("targets", "Targets", null, "Players", var106);
      this.h = this.bool("fights", "Lock on in fights", "Also show whoever you hit or who hits you", true);
      this.rz = this.bool("auto_detect", "Auto-detect PvP", "Recognise the mode from gear, items and the fight", true);
      this.R = this.mode("pvp", "PvP mode", "Which stats to show", PvpMode.U.R, PvpMode.labels());
      this.R.visibleWhen(() -> {
         boolean var3x = false;
         return !this.rz.enabled();
      });

      for (PvpMode var8 : PvpMode.values()) {
         if (var8 != PvpMode.s) {
            String var10 = var8.name().toLowerCase(Locale.ROOT);
            dev.purxiy.core.setting.BooleanSetting var9 = this.bool("detect_" + var10, var8.S, var8.C, true);
            var9.visibleWhen(this.rz::enabled);
            this.j[var8.ordinal()] = var9;
         }
      }

      String[] var111 = new String[3];
      var111[0] = "Hearts";
      var111[1] = "Points";
      var111[2] = "Percent";
      this.K = this.mode("health", "Health", null, "Hearts", var111);
      this.z = this.bool("damage_numbers", "Damage numbers", "Hits and heals float up from the health bar", true);
      String[] var115 = new String[3];
      var115[0] = "All";
      var115[1] = "Events";
      var115[2] = "Off";
      this.n = this.mode("sounds", "Sounds", "Lock-on, totem pops and eliminations", "All", var115);
      this.O.defaultReturnValue(-1000.0F);
      this.enabledByDefault();
   }

   public float range() {
      return this.d.floatValue();
   }

   public float holdSeconds() {
      return this.rL.floatValue();
   }

   public boolean includesMobs() {
      return !this.S.is("Players");
   }

   public boolean locksInFights() {
      return this.h.enabled();
   }

   public boolean detects(PvpMode var1) {
      dev.purxiy.core.setting.BooleanSetting var2 = this.j[var1.ordinal()];
      return var2 != null && var2.enabled();
   }

   public boolean beside() {
      return this.a.is("Beside target");
   }

   @Override
   protected void onDisable() {
      this.ry = null;
      this.b = null;
      this.rt = 0.0F;
      this.u = false;
      this.r1 = false;
   }

   @Override
   protected boolean hasContent(HudHelper_W var1) {
      long var2 = 47435793210286L;
      long var4 = var2 ^ 16263883476352L;
      this.i(var1, var4);
      return this.ry != null;
   }

   @Override
   protected boolean shown() {
      if (this.enabled()) {
         if (!this.beside()) {
            return true;
         }

         if (!"hud".equals(ModuleBridge.currentOwner()) || this.ry != null || dev.purxiy.features.targethud.TargethudSounds.target() != null) {
            return true;
         }
      }

      return false;
   }

   public void renderSample(dev.purxiy.gfx.GfxAlphaDepth var1, HudHelper_W var2) {
      this.render(var1, var2);
   }

   public float healthShown() {
      long var1 = 56992424996253L;
      long var3 = var1 ^ 46924606216400L;
      TargetHud.Inner_o var5 = this.ry;
      return var5 == null ? 1.0F : W(var5.E / var5.e, var3);
   }

   public float absorptionShown() {
      long var1 = 134325227844469L;
      long var3 = var1 ^ 109212130494008L;
      TargetHud.Inner_o var5 = this.ry;
      return var5 == null ? 0.0F : W(var5.o / var5.e, var3);
   }

   @Override
   protected void measure(HudHelper_W var1, float[] var2) {
      long var3 = 130692073799059L;
      long var5 = var3 ^ 91479142296509L;
      this.i(var1, var5);
      var2[0] = 180.0F;
      var2[1] = 66.0F;
   }

   private float e(long var1) {
      return this.u ? V.apply(this.rt) : 1.0F - g.apply(1.0F - this.rt);
   }

   private void e(long var1, boolean var3) {
      long var4 = var1 ^ 126938635809091L;
      boolean var6 = false;
      if (var3 != this.u) {
         float var7 = this.e(var4);
         this.u = var3;
         float var8 = 0.0F;
         float var9 = 1.0F;
         int var10 = 0;

         float var12;
         TargetHud var10000;
         while (true) {
            short var10001 = 16852;
            long var10002 = 7239237569797137044L ^ var1;
            if (var10 < 18) {
               var10000 = this;
               var12 = var8;
               if (var1 <= 1L) {
                  break;
               }

               label31: {
                  this.rt = (var8 + var9) / 2.0F;
                  var10000 = this;
                  if (var1 >= 0L) {
                     if (!(this.e(var4) < var7)) {
                        var9 = this.rt;
                        break label31;
                     }

                     var10000 = this;
                  }

                  var8 = var10000.rt;
                  if (var1 < 1L) {
                     continue;
                  }
               }

               var10++;
            } else if (var1 >= 1L) {
               var10000 = this;
               var12 = (var8 + var9) / 2.0F;
               break;
            }
         }

         var10000.rt = var12;
      }
   }

   private void i(HudHelper_W var1, long var2) {
      int var10000 = 0;
      boolean var43 = false;
      TargetHud var45 = null;
      boolean var54 = false;
      TargetHud var49 = null;
      TargetHud.Inner_o var57 = null;
      long var4 = var2 ^ 103147195070943L;
      long var6 = var2 ^ 50619380329255L;
      long var8 = var2 ^ 55118461325052L;
      long var10 = var2 ^ 72237528587100L;
      int var12 = (int)((var2 ^ 80658520169283L) >>> 48);
      long var13 = (var2 ^ 80658520169283L) << 16 >>> 16;
      long var15 = var2 ^ 100659875175343L;
      long var10001 = var2 ^ 46910045540273L;
      int var17 = (int)((var2 ^ 46910045540273L) >>> 32);
      int var18 = (int)((var2 ^ 46910045540273L) << 32 >>> 40);
      int var19 = (int)(var10001 << 56 >>> 56);
      long var20 = var2 ^ 102639388428838L;
      long var22 = var2 ^ 63681086859483L;
      boolean var26 = false;
      long var27 = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
      if (true) {
         if (var27 == this.B) {
            return;
         }

         this.B = var27;
      }

      float var29;
      float var30;
      float var31;
      class_1309 var32;
      TargetHud.Inner_o var33;
      TargetHud.Inner_o var42;
      label284: {
         label283: {
            label282: {
               var29 = var1.time;
               var30 = dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt);
               var31 = dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt);
               var32 = var1.live() ? dev.purxiy.features.targethud.TargethudSounds.target() : null;
               var33 = this.ry;
               if (var32 != null) {
                  label279: {
                     label278: {
                        float var34;
                        label291: {
                           var34 = dev.purxiy.features.targethud.TargethudSounds.acquiredAt();
                           var10000 = 0;
                           if (var2 > 1L) {
                              if (true) {
                                 label272: {
                                    var42 = var33;
                                    if (var2 > 1L) {
                                       if (var33 == null) {
                                          break label272;
                                       }

                                       var42 = var33;
                                    }

                                    if (var42.ek == var32) {
                                       break label291;
                                    }
                                 }

                                 TargetHud.Inner_o var25 = new TargetHud.Inner_o(var32, var34);
                                 this.A((char)var12, var25, var13, var29);
                              }

                              var10000 = 0;
                           }

                           if (var2 < 0L) {
                              break label279;
                           }

                           if (var10000 == 0) {
                              break label278;
                           }
                        }

                        label260:
                        if (var33.V != var34) {
                           label258:
                           if (this.u) {
                              float var58;
                              var10000 = (var58 = this.rt - 0.9F) == 0.0F ? 0 : (var58 < 0.0F ? -1 : 1);
                              if (var2 > 1L) {
                                 if (var10000 <= 0) {
                                    break label258;
                                 }

                                 var33.V = var34;
                                 var10000 = 0;
                              }

                              if (var2 <= 1L) {
                                 break label279;
                              }

                              if (var10000 == 0) {
                                 break label260;
                              }
                           }

                           TargetHud.Inner_o var38 = new TargetHud.Inner_o(var32, var34);
                           this.A((char)var12, var38, var13, var29);
                        }
                     }

                     var10000 = 0;
                  }

                  if (var2 <= 0L) {
                     break label282;
                  }

                  if (var10000 == 0) {
                     break label283;
                  }
               }

               var10000 = ((var1.editing) ? 1 : 0);
            }

            label241:
            if (var10000 != 0 && !this.beside()) {
               label294: {
                  var42 = var33;
                  boolean var52 = false;
                  if (var2 >= 1L) {
                     if (true) {
                        if (var33 == null) {
                           break label294;
                        }

                        var42 = var33;
                     }

                     var52 = false;
                  }

                  if (var52) {
                     break label284;
                  }

                  if (var42.k) {
                     break label241;
                  }
               }

               TargetHud.Inner_o var39 = new TargetHud.Inner_o(null, var29);
               this.A((char)var12, var39, var13, var29);
            }
         }

         var33 = this.ry;
         var42 = var33;
      }

      label225: {
         label309: {
            label222:
            if (var42 != null) {
               if (var32 != null) {
                  break label309;
               }

               var43 = var1.editing;
               boolean var53 = false;
               if (var2 >= 1L) {
                  if (true) {
                     if (!var1.editing) {
                        break label222;
                     }

                     var43 = this.beside();
                  }

                  var53 = false;
               }

               if (var53) {
                  break label225;
               }

               if (!var43) {
                  break label309;
               }
            }

            var43 = false;
            break label225;
         }

         var43 = true;
      }

      label206: {
         label205: {
            label310: {
               boolean var40 = var43;
               boolean var44 = false;
               if (var2 >= 0L) {
                  if (false) {
                     break label310;
                  }

                  var44 = var40;
               }

               if (!var44) {
                  var45 = this;
                  var54 = false;
                  if (var2 <= 1L) {
                     break label206;
                  }

                  if (false) {
                     break label205;
                  }

                  label194:
                  if (this.u) {
                     var42 = var33;
                     boolean var55 = false;
                     if (var2 >= 1L) {
                        if (true) {
                           if (var33 == null) {
                              break label194;
                           }

                           var42 = var33;
                        }

                        var55 = false;
                     }

                     if (var2 > 0L) {
                        if (!var55) {
                           if (var42.k) {
                              break label194;
                           }

                           var42 = var33;
                        }

                        var55 = false;
                     }

                     if (!var55) {
                        if (var42.t != -1000.0F) {
                           break label194;
                        }

                        var42 = var33;
                     }

                     if (var42.eM > 1.0F) {
                        this.b(dev.purxiy.features.targethud.TargethudMode.Y, 1.0F, var15, false);
                     }
                  }
               }

               this.e(var20, var40);
            }

            var45 = this;
         }

         var54 = this.u;
      }

      var45.rt = var54 ? Math.min(1.0F, this.rt + var30 / 0.45F) : Math.max(0.0F, this.rt - var30 / 0.26F);
      if (!this.u && this.rt <= 0.0F) {
         if (var33 != null && !var33.k) {
            this.O.put(var33.q, var29);
         }

         this.ry = null;
         this.b = null;
         this.X = true;
         this.r1 = false;
         this.rE = 1;
         this.rB = 1;
         this.U = 1.0F;
         this.rn = 1.0F;
      } else if (var33 != null) {
         PvpMode var35;
         label166: {
            label165: {
               label298: {
                  var35 = this.A(var8, var33, var29);
                  var42 = var33;
                  boolean var56 = false;
                  if (var2 > 1L) {
                     if (true) {
                        label159: {
                           boolean var48 = var33.k;
                           if (var2 >= 0L) {
                              if (!var33.k) {
                                 break label159;
                              }

                              var49 = this;
                              var57 = var33;
                              if (var2 <= 0L) {
                                 break label165;
                              }

                              this.x(var33, var4, var35, var29);
                              var48 = false;
                           }

                           if (!var48) {
                              break label298;
                           }
                        }

                        var42 = var33;
                     }

                     var56 = false;
                  }

                  if (var56) {
                     break label166;
                  }

                  if (var42.ek != null) {
                     this.F(var17, var33, var33.ek, var18, var1, var35, (byte)var19);
                  }
               }

               this.D(var35, var22, var33, var29);
               var49 = this;
               var57 = var33;
            }

            var49.z(var57, var29, var10, var30, var31);
            var42 = this.b;
         }

         label143: {
            TargetHud.Inner_o var36 = var42;
            var42 = var36;
            if (var2 > 1L) {
               if (var36 == null) {
                  break label143;
               }

               var42 = var36;
            }

            var42.A += var30;
            this.z(var36, var29, var10, var30, var31);
            if (var36.A > 0.2F) {
               this.b = null;
            }
         }

         float var37;
         label136: {
            var37 = p(A(var6, var35, var33));
            boolean var51 = this.X;
            if (var2 >= 0L) {
               if (!this.X) {
                  break label136;
               }

               this.rO.snap(var37);
               var51 = this.X = false;
            }

            if (!var51) {
               return;
            }
         }

         this.rO.target(var37).update(dev.purxiy.core.asset.AssetMode.TOGGLE.dt(var1.dt));
      }
   }

   private void A(char var1, TargetHud.Inner_o var2, long var3, float var5) {
      TargetHud var20 = null;
      TargetHud.Inner_o var21 = null;
      TargetHud var22 = null;
      long var6;
      long var8;
      long var10;
      byte var14;
      TargetHud.Inner_o var15;
      int var17;
      label105: {
         var6 = (long)var1 << 48 | var3 << 16 >>> 16;
         var8 = var6 ^ 72928832361333L;
         var10 = var6 ^ 20716546883820L;
         long var12 = var6 ^ 113736814911526L;
         var15 = this.ry;
         var14 = 0;
         label104:
         if (var15 != null) {
            TargetHud var10000 = this;
            if (var14 == 0) {
               if (!this.u) {
                  break label104;
               }

               var10000 = this;
            }

            float var23;
            var17 = (var23 = var10000.e(var12) - 0.05F) == 0.0F ? 0 : (var23 < 0.0F ? -1 : 1);
            if (var14 != 0) {
               break label105;
            }

            if (var17 > 0) {
               var17 = 1;
               break label105;
            }
         }

         var17 = 0;
      }

      int var16;
      label92: {
         var16 = var17;
         this.b = var16 != 0 ? var15 : null;
         TargetHud var18 = this;
         if (var14 == 0) {
            if (this.b == null) {
               break label92;
            }

            var18 = this;
         }

         var18.b.A = 0.0F;
      }

      var17 = var16;
      int var10001 = var14;
      if (var1 >= 0) {
         if (var14 == 0) {
            label82: {
               label81: {
                  if (var16 != 0) {
                     var20 = this;
                     if (var14 != 0) {
                        break label81;
                     }

                     if (this.r1) {
                        var21 = var2;
                        if (var14 != 0) {
                           break label82;
                        }

                        if (!var2.k) {
                           this.rn = 0.0F;
                           this.r4 = this.Q;
                           this.r = this.w;
                           this.l = this.m;
                        }
                     }
                  }

                  var20 = this;
               }

               var20.ry = var2;
               var21 = var2;
            }

            var17 = ((var21.k) ? 1 : 0);
         }

         var10001 = var14;
      }

      if (var1 >= 0) {
         if (var10001 == 0) {
            if (var17 != 0) {
               return;
            }

            float var24;
            var17 = (var24 = var5 - this.O.getFloat(var2.q) - 12.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
         }

         var10001 = var14;
      }

      label111: {
         if (var1 >= 0) {
            if (var10001 == 0) {
               if (var17 > 0) {
                  this.b(dev.purxiy.features.targethud.TargethudMode.i, 1.0F, var10, false);
               }

               var22 = this;
               if (var14 != 0) {
                  break label111;
               }

               var17 = this.O.size();
            }

            var10001 = a(28910, 5255263736030839503L ^ var6);
         }

         if (var17 > var10001) {
            this.O.object2FloatEntrySet().removeIf(var3x -> {
               boolean var4 = false;
               return var5 - var3x.getFloatValue() > 60.0F;
            });
         }

         var22 = this;
      }

      var22.O.put(var2.q, var5);
   }

   private PvpMode A(long var1, TargetHud.Inner_o var3, float var4) {
      boolean var5 = false;
      if (!this.rz.enabled()) {
         return PvpMode.byLabel(this.R.get());
      } else if (!var3.k) {
         return dev.purxiy.features.targethud.TargethudHelper_K.mode();
      } else {
         ArrayList var6 = new ArrayList();
         PvpMode[] var7 = PvpMode.values();
         int var8 = var7.length;
         int var9 = 0;

         Object var10000;
         while (true) {
            if (var9 < var8) {
               var10000 = var7;
               int var10001 = 0;
               if (var1 > 1L) {
                  if (false) {
                     break;
                  }

                  var10001 = var9;
               }

               PvpMode var10 = var7[var10001];
               boolean var11 = false;
               if (var1 > 1L) {
                  if (true) {
                     if (var1 >= 1L && this.detects(var10)) {
                        var6.add(var10);
                     }

                     var9++;
                  }

                  var11 = false;
               }

               if (!var11) {
                  continue;
               }
            }

            var10000 = var6;
            if (var1 >= 1L) {
               if (var6.isEmpty()) {
                  return PvpMode.s;
               }

               var10000 = var6.get((int)(var4 / 3.4F) % var6.size());
            }
            break;
         }

         return (PvpMode)var10000;
      }
   }

   private void D(PvpMode var1, long var2, TargetHud.Inner_o var4, float var5) {
      long var6 = var2 ^ 26265178424316L;
      long var8 = var2 ^ 87899271748298L;
      long var10 = var2 ^ 26114551288766L;
      boolean var12 = false;
      if (var1 != this.x) {
         label32: {
            boolean var13 = this.e(var10) > 0.3F && var4.eM > 0.35F;
            if (var13) {
               this.rS = this.x;
               this.T = A(var6, this.x, var4);
               this.rF = a(var8, this.x, var4);
               this.t = var5;
               if (var4.k) {
                  break label32;
               }

               if (!this.n.is("All")) {
                  break label32;
               }

               playSound(dev.purxiy.features.targethud.TargethudMode.b, 1.15F, 0.7F);
               if (true) {
                  break label32;
               }
            }

            this.rS = null;
         }

         this.x = var1;
      }

      this.rX = this.rS == null ? 1.0F : Math.min(1.0F, (var5 - this.t) * dev.purxiy.core.asset.AssetMode.MENU.speed() / 0.45F);
      if (this.rX >= 1.0F) {
         this.rS = null;
      }
   }

   private void b(dev.purxiy.features.targethud.TargethudMode var1, float var2, long var3, boolean var5) {
      boolean var6 = false;
      if (!this.n.is("Off")) {
         label18: {
            boolean var10000 = var5;
            if (true) {
               if (var5) {
                  break label18;
               }

               var10000 = this.n.is("All");
            }

            if (!var10000) {
               return;
            }
         }

         playSound(var1, var2);
      }
   }

   @Override
   protected boolean pin(HudHelper_W var1, float[] var2) {
      long var3 = 118631184461137L;
      long var5 = var3 ^ 9143286016662L;
      TargetHud.Inner_o var7 = this.ry;
      if (this.beside() && var7 != null && !var7.k) {
         float var8 = dev.purxiy.core.asset.AssetMode.MENU.dt(var1.dt);
         boolean var9 = !this.r1;
         boolean var10 = dev.purxiy.hud.HudHelper_Q.fresh() && this.a(var7, var5, var1, var2, var8, var9);
         if (var10) {
            if (this.rn < 1.0F) {
               this.rn = Math.min(1.0F, this.rn + var8 / 0.5F);
               float var11 = dev.purxiy.core.asset.AssetListener_U.STANDARD.apply(this.rn);
               var2[0] = class_3532.method_16439(var11, this.r4, var2[0]);
               var2[1] = class_3532.method_16439(var11, this.r, var2[1]);
               var2[2] = class_3532.method_16439(var11, this.l, var2[2]);
            }

            this.Q = var2[0];
            this.w = var2[1];
            this.m = var2[2];
            this.r1 = true;
         } else if (this.r1) {
            var2[0] = this.Q;
            var2[1] = this.w;
            var2[2] = this.m;
         } else {
            var2[0] = -720.0F;
            var2[1] = -264.0F;
            var2[2] = this.scale();
         }

         if (var9) {
            this.rs.snap(var10 ? 1.0F : 0.0F);
         } else {
            this.rs.target(var10 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
         }

         return true;
      } else {
         this.r1 = false;
         return false;
      }
   }

   private boolean a(TargetHud.Inner_o var1, long var2, HudHelper_W var4, float[] var5, float var6, boolean var7) {
      float var61 = 0.0F;
      float[] var74 = null;
      float var63 = 0.0F;
      TargetHud var68 = null;
      TargetHud var69 = null;
      float var79 = 0.0F;
      dev.purxiy.core.asset.AssetHelper_O var72 = null;
      long var8;
      byte var10;
      class_1309 var11;
      int var56 = 0;
      byte var10001;
      label338: {
         label337: {
            label341: {
               var8 = var2 ^ 61000111395886L;
               var11 = var1.ek;
               var10 = 0;
               class_1309 var10000 = var11;
               if (var10 == 0) {
                  if (var11 == null) {
                     break label341;
                  }

                  var10000 = var11;
               }

               var56 = ((var10000.method_31481()) ? 1 : 0);
               var10001 = var10;
               if (var2 <= 1L) {
                  break label338;
               }

               if (var10 != 0) {
                  break label337;
               }

               if ((var56 == 0)) {
                  float var12 = dev.purxiy.hud.HudHelper_Q.partialTick();
                  var1.Q = class_3532.method_16436((double)var12, var11.field_6038, var11.method_23317());
                  var1.x = class_3532.method_16436((double)var12, var11.field_5971, var11.method_23318());
                  var1.eT = class_3532.method_16436((double)var12, var11.field_5989, var11.method_23321());
                  var1.f = var11.method_17682() + (var11 instanceof class_11890 ? 0.1F : 0.0F);
                  var1.n = var11.method_17681() / 2.0F;
                  var1.X = true;
               }
            }

            var56 = ((var1.X) ? 1 : 0);
         }

         var10001 = var10;
      }

      if (var10001 == 0) {
         if ((var56) != 0) {
            float var48 = var4.width;
            float var13 = var4.height;
            float[] var14 = this.W;
            double var15 = var1.Q;
            double var17 = var1.eT;
            double var19 = var1.x + (double)var1.f;
            double var21 = var1.x + (double)var1.f * 0.55;
            dev.purxiy.hud.HudHelper_Q.across(var15, var17, var14);
            double var23 = (double)(var14[0] * (var1.n + 0.2F));
            double var25 = (double)(var14[1] * (var1.n + 0.2F));
            var56 = ((dev.purxiy.hud.HudHelper_Q.project(var15, var19, var17, var48, var13, var14)) ? 1 : 0);
            if (var10 == 0) {
               if ((var56) != 0) {
                  Object var49 = null;
                  float var27 = var14[1];
                  float var28 = -Float.MAX_VALUE;
                  float var29 = Float.MAX_VALUE;
                  int var30 = 0;

                  label313: {
                     while (true) {
                        if (var30 < 2) {
                           var56 = (var10);
                           if (var2 >= 0L) {
                              if (var10 != 0) {
                                 break;
                              }

                              var56 = (var30);
                           }

                           label305: {
                              byte var82;
                              label345: {
                                 double var31 = (var56 == 0) ? var19 : var21;
                                 double var59 = var15 + var23;
                                 double var73 = var31;
                                 double var10002 = var17 + var25;
                                 float var10003 = var48;
                                 if (var10 == 0) {
                                    boolean var60 = dev.purxiy.hud.HudHelper_Q.project(var59, var31, var10002, var48, var13, var14);
                                    if (var2 <= 1L) {
                                       return var60;
                                    }

                                    if (!var60) {
                                       return false;
                                    }

                                    var61 = var28;
                                    if (var2 < 1L) {
                                       break label305;
                                    }

                                    var74 = var14;
                                    var82 = 0;
                                    if (var10 != 0) {
                                       break label345;
                                    }

                                    var28 = Math.max(var28, var14[0]);
                                    var59 = var15 - var23;
                                    var73 = var31;
                                    var10002 = var17 - var25;
                                    var10003 = var48;
                                 }

                                 boolean var62 = dev.purxiy.hud.HudHelper_Q.project(var59, var73, var10002, var10003, var13, var14);
                                 if (var2 < 1L) {
                                    return var62;
                                 }

                                 if (!var62) {
                                    return false;
                                 }

                                 var61 = var29;
                                 var74 = var14;
                                 var82 = 0;
                              }

                              var61 = Math.min(var61, var74[var82]);
                           }

                           var29 = var61;
                           var30++;
                           if (var10 == 0) {
                              continue;
                           }
                        }

                        if (var2 >= 1L && dev.purxiy.hud.HudHelper_Q.project(var15, var1.x, var17, var48, var13, var14)) {
                           var63 = var14[1];
                           break label313;
                        }
                        break;
                     }

                     var63 = var13 * 2.0F;
                  }

                  float var32;
                  float var33;
                  float var35;
                  float var36;
                  float var37;
                  float var38;
                  float var50;
                  label277: {
                     label347: {
                        var49 = var63;
                        var50 = this.scale() * distanceScale(dev.purxiy.hud.HudHelper_Q.distance(var15, var21, var17), dev.purxiy.hud.HudHelper_Q.focal());
                        var32 = 180.0F * var50;
                        var33 = 66.0F * var50;
                        float var34 = 7.0F * var50;
                        var35 = var28 + var34;
                        var36 = var29 - var34 - var32;
                        var37 = var48 - 6.0F - (var35 + var32);
                        var38 = var36 - 6.0F;
                        float var64 = var28;
                        float var75 = 0.0F;
                        if (var10 == 0) {
                           if (!(var28 > 0.0F)) {
                              break label347;
                           }

                           var64 = var29;
                           var75 = var48;
                        }

                        float var86;
                        var56 = (((((var86 = var64 - var75) == 0.0F ? 0 : (var86 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                        if (var10 != 0) {
                           break label277;
                        }

                        if (var56 < 0) {
                           var56 = (1);
                           break label277;
                        }
                     }

                     var56 = (0);
                  }

                  int var39;
                  int var40;
                  label266: {
                     label265: {
                        label264: {
                           label263: {
                              label348: {
                                 var39 = (((var56 != 0)) ? 1 : 0);
                                 var40 = this.rE;
                                 var56 = (this.rE);
                                 byte var76 = var10;
                                 if (var2 > 1L) {
                                    if (var10 == 0) {
                                       if (this.rE > 0) {
                                          float var87;
                                          var56 = (((((var87 = var37 - 0.0F) == 0.0F ? 0 : (var87 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                                          if (var10 != 0) {
                                             break label265;
                                          }

                                          if (var56 >= 0) {
                                             break label264;
                                          }

                                          float var88;
                                          var56 = (((((var88 = var38 - var37) == 0.0F ? 0 : (var88 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                                          if (var10 != 0) {
                                             break label265;
                                          }

                                          if (var56 <= 0) {
                                             break label264;
                                          }
                                          break label348;
                                       }

                                       float var89;
                                       var56 = (((((var89 = var37 - 24.0F * var50) == 0.0F ? 0 : (var89 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                                    }

                                    var76 = var10;
                                 }

                                 if (var76 != 0) {
                                    break label263;
                                 }

                                 if (var56 < 0) {
                                    float var90;
                                    var56 = (((((var90 = var38 - 0.0F) == 0.0F ? 0 : (var90 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                                    if (var10 != 0) {
                                       break label265;
                                    }

                                    if (var56 >= 0) {
                                       break label264;
                                    }

                                    float var91;
                                    var56 = (((((var91 = var37 - var38) == 0.0F ? 0 : (var91 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                                    var10001 = var10;
                                    if (var2 < 0L) {
                                       break label266;
                                    }

                                    if (var10 != 0) {
                                       break label265;
                                    }

                                    if (var56 <= 0) {
                                       break label264;
                                    }
                                 }
                              }

                              var56 = (-this.rE);
                           }

                           var40 = (((var56 != 0)) ? 1 : 0);
                        }

                        var56 = ((var7) ? 1 : 0);
                     }

                     var10001 = var10;
                  }

                  label351: {
                     label352: {
                        label229: {
                           label353: {
                              if (var2 >= 0L) {
                                 if (var10001 == 0) {
                                    if ((var56) != 0) {
                                       var68 = this;
                                       if (var2 <= 1L) {
                                          break label229;
                                       }

                                       this.rE = var40;
                                       this.U = 1.0F;
                                       if (var10 == 0) {
                                          break label353;
                                       }
                                    }

                                    var56 = (var40);
                                 }

                                 var10001 = var10;
                              }

                              if (var2 > 0L) {
                                 if (var10001 != 0) {
                                    break label352;
                                 }

                                 var10001 = (byte)(this.rE);
                              }

                              if (var2 >= 1L) {
                                 if (var56 == var10001) {
                                    break label353;
                                 }

                                 var56 = (var39);
                                 var10001 = var10;
                              }

                              if (var10001 != 0) {
                                 break label352;
                              }

                              if ((var56) != 0) {
                                 label210: {
                                    float var83;
                                    label354: {
                                       var69 = this;
                                       var10001 = (byte)(var40);
                                       if (var2 > 0L) {
                                          this.rE = var40;
                                          var69 = this;
                                          var79 = this.U;
                                          if (var10 != 0) {
                                             break label210;
                                          }

                                          var83 = (byte)(1.0F);
                                          if (var2 <= 0L) {
                                             break label354;
                                          }

                                          float var92;
                                          var10001 = (byte)((var92 = this.U - 1.0F) == 0.0F ? 0 : (var92 < 0.0F ? -1 : 1));
                                       }

                                       if (var10001 >= 0) {
                                          var79 = 0.0F;
                                          break label210;
                                       }

                                       var79 = 1.0F;
                                       var83 = this.U;
                                    }

                                    var79 -= var83;
                                 }

                                 var69.U = var79;
                              }
                           }

                           var68 = this;
                        }

                        if (var10 != 0) {
                           break label351;
                        }

                        float var93;
                        var56 = (((((var93 = var68.U - 1.0F) == 0.0F ? 0 : (var93 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                     }

                     if (var56 < 0) {
                        this.U = Math.min(1.0F, this.U + var6 / 0.34F);
                     }

                     var68 = this;
                  }

                  label188: {
                     TargetHud var80 = this;
                     if (var10 == 0) {
                        float var94;
                        var10001 = (byte)((var94 = this.U - 0.5F) == 0.0F ? 0 : (var94 < 0.0F ? -1 : 1));
                        if (var2 <= 1L) {
                           break label188;
                        }

                        if (var10001 < 0) {
                           var10001 = (byte)(-this.rE);
                           break label188;
                        }

                        var80 = this;
                     }

                     var10001 = (byte)(var80.rE);
                  }

                  float var42;
                  float var53;
                  label179: {
                     label357: {
                        var68.rB = var10001;
                        var53 = this.rB > 0 ? var35 : var36;
                        var53 = Math.min(var53, Math.max(var48 - 6.0F - var32, var29 - var32 * 0.4F));
                        var53 = Math.max(var53, Math.min(6.0F, var28 - var32 * 0.6F));
                        short var84 = 20932;
                        long var85 = 5156543902537361755L ^ var2;
                        var53 += (float)(this.rB * 10) * var50 * (1.0F - this.M(var8));
                        var42 = 0.0F;
                        class_1309 var70 = var11;
                        if (var10 == 0) {
                           if (var11 == null) {
                              break label357;
                           }

                           var70 = var11;
                        }

                        var56 = ((dev.purxiy.loader.fabric.bridge.MixinListener_U.bounds(var70, this.F)) ? 1 : 0);
                        if (var10 != 0) {
                           break label179;
                        }

                        if ((var56) != 0) {
                           float var43 = this.F[0] * var48;
                           float var44 = this.F[1] * var13;
                           float var45 = this.F[2] * var48;
                           float var46 = this.F[3] * var13;
                           float var47 = 5.0F * var50;
                           float var95;
                           var56 = (((((var95 = var53 - (var45 + var47)) == 0.0F ? 0 : (var95 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                           if (var10 != 0) {
                              break label179;
                           }

                           if (var56 < 0) {
                              float var96;
                              var56 = (((((var96 = var53 + var32 - (var43 - var47)) == 0.0F ? 0 : (var96 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                              if (var10 != 0) {
                                 break label179;
                              }

                              if (var56 > 0) {
                                 float var97;
                                 var56 = (((((var97 = var27 - (var46 + var47)) == 0.0F ? 0 : (var97 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                                 if (var10 != 0) {
                                    break label179;
                                 }

                                 if (var56 < 0) {
                                    float var98;
                                    var56 = (((((var98 = var27 + var33 - (var44 - var47)) == 0.0F ? 0 : (var98 < 0.0F ? -1 : 1)) != 0)) ? 1 : 0);
                                    if (var10 != 0) {
                                       break label179;
                                    }

                                    if (var56 > 0) {
                                       var42 = var46 + var47 - var27;
                                    }
                                 }
                              }
                           }
                        }
                     }

                     var56 = ((var7) ? 1 : 0);
                  }

                  label157: {
                     label156: {
                        if ((var56) != 0) {
                           var72 = this.D;
                           if (var2 <= 1L) {
                              break label156;
                           }

                           this.D.snap(var42);
                           if (var10 == 0) {
                              break label157;
                           }
                        }

                        var72 = this.D.target(var42);
                     }

                     var72.update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var4.dt));
                  }

                  float var54 = var27 + Math.max(0.0F, this.D.value());
                  var54 = Math.max(var54, Math.min(6.0F, ((Number)var49).floatValue() - var33 * 0.6F));
                  var5[0] = var53;
                  var5[1] = var54;
                  var5[2] = var50;
                  return true;
               }

               var56 = 0;
            }

            return ((var56) != 0);
         }

         var56 = (0);
      }

      return ((var56) != 0);
   }

   private float M(long var1) {
      boolean var3 = false;
      return this.U >= 1.0F ? 1.0F : dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(Math.abs(1.0F - 2.0F * this.U));
   }

   static float distanceScale(float var0, float var1) {
      float var2 = var1 / 1.428148F * 4.5F / Math.max(0.5F, var0);
      return Math.max(0.6F, Math.min(1.0F, (float)Math.sqrt((double)var2)));
   }
   private void F(int var1, TargetHud.Inner_o var2, class_1309 var3, int var4, HudHelper_W var5, PvpMode var6, byte var7) {
      float var40 = 0.0F;
      String var34 = null;
      class_1309 var33 = null;
      TargetHud.Inner_o var28 = null;
      class_1309 var36 = null;
      float var37 = 0.0F;
      boolean var38 = false;
      TargetHud.Inner_o var29 = null;
      TargetHud.Inner_o var31 = null;
      long var8;
      long var10;
      long var12;
      long var14;
      boolean var16;
      class_746 var17;
      class_2960 var32;
      TargetHud.Inner_o var10000;
      label132: {
         var8 = (long)var1 << 32 | (long)var4 << 40 >>> 32 | (long)var7 << 56 >>> 56;
         var10 = var8 ^ 16033470049583L;
         var12 = var8 ^ 40977355832927L;
         var14 = var8 ^ 119498463427067L;
         var17 = var5.player;
         var16 = false;
         var2.ex = dev.purxiy.loader.fabric.bridge.MixinListener_F.plain(var3.method_5477().getString());
         var10000 = var2;
         class_1309 var10001 = var3;
         if (!var16) {
            var2.eb = var3 instanceof class_11890;
            var10000 = var2;
            if (!(var3 instanceof class_11901)) {
               var32 = null;
               break label132;
            }

            var10001 = var3;
         }

         class_11901 var18 = (class_11901)var10001;
         var32 = var18.method_52814().comp_1626().comp_3627();
      }

      label126: {
         label135: {
            var10000.e1 = var32;
            if (var1 > 0) {
               var10000 = var2;
               var33 = var3;
               if (var16) {
                  break label135;
               }

               var34 = p_str(var3, var10);
               if (var1 <= 0) {
                  break label126;
               }

               var2.eL = var34;
            }

            var10000 = var2;
            if (var2.eb) {
               var34 = a(-603708420 + -((char)-26917), 603708420 + 16687, (int)var8);
               break label126;
            }

            var33 = var3;
         }

         var34 = var33.method_5864().method_5897().getString().toUpperCase(Locale.ROOT);
      }

      var10000.J = var34;
      var2.E = Math.max(0.0F, var3.method_6032());
      var2.e = Math.max(1.0F, var3.method_6063());
      var2.o = Math.max(0.0F, var3.method_6067());
      Object var27 = var17;
      if (!var16) {
         if (var17 != null) {
            class_243 var23 = var17.method_5836(var5.partialTick);
            var2.e5 = (float)Math.sqrt(var3.method_5829().method_49271(var23));
            var2.S = var17.method_6032() + var17.method_6067();
         }

         var27 = var3;
      }

      double var24 = ((net.minecraft.class_1297)var27).method_23317() - var3.field_6014;
      double var20 = var3.method_23321() - var3.field_5969;
      var2.w = (float)Math.sqrt(var24 * var24 + var20 * var20) * 20.0F;
      double var41;
      int var35 = (var41 = var3.method_23318() - var3.field_6036 - -0.15) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
      if (!var16) {
         var35 = var35 < 0 ? 1 : 0;
      }

      label111: {
         label137: {
            var2.u = ((var35) != 0);
            if (var1 >= 0) {
               var28 = var2;
               var36 = var3;
               if (var16) {
                  break label137;
               }

               var2.eC = var3.method_6128();
            }

            var28 = var2;
            if (var6 != PvpMode.D) {
               var37 = 0.0F;
               break label111;
            }

            var36 = var3;
         }

         var37 = p(var36, var14);
      }

      var28.U = var37;
      var38 = var3.method_6047().method_57826(class_9334.field_54274);
      label101:
      if (!var16) {
         if (!var38) {
            var38 = var3.method_6079().method_57826(class_9334.field_54274);
            if (var16) {
               break label101;
            }

            if (!var38) {
               var38 = false;
               break label101;
            }
         }

         var38 = true;
      }

      var2.i = var38;
      var2.D = dev.purxiy.features.targethud.TargethudSounds.shield(var3) != null;
      var2.eV = var3.method_6039();
      int var22 = 0;

      label92:
      while (true) {
         if (var22 < r5.length) {
            var29 = var2;
         } else {
            var29 = var2;
            if (var1 > 0) {
               var2.c = var3.method_6096();
               var29 = var2;
               break;
            }
         }

         do {
            if (var16) {
               break label92;
            }

            var29.en[var22] = var3.method_6118(r5[var22]);
            var22++;
            if (!var16) {
               continue label92;
            }

            var29 = var2;
         } while (var1 <= 0);

         var2.c = var3.method_6096();
         var29 = var2;
         break;
      }

      label77: {
         label139: {
            var29.em = var3.method_6047();
            V(var12, var3, var2.e6);
            TargethudHelper_P var25 = dev.purxiy.features.targethud.TargethudSounds.stats(var3);
            var2.l = var25.s;
            var2.e9 = var25.q;
            var2.eO = var25.n;
            var2.Y = var25.w;
            var2.L = var25.U;
            TargetHud.Inner_o var30 = var2;
            int var39 = var25.C;
            if (var7 < 0) {
               var2.Z = var25.C;
               var2.eh = var25.J;
               var2.F = var25.M;
               var2.d = var25.F;
               var2.eA = var25.R;
               var2.ep = var25.z;
               var31 = var2;
               var40 = var25.l;
               if (var16) {
                  break label77;
               }

               var2.P = var25.l;
               var2.G = var25.B;
               var31 = var2;
               if (var4 < 0) {
                  break label139;
               }

               var2.g = var25.e;
               var2.s = var25.O;
               var2.W = var25.L;
               var30 = var2;
               var39 = var25.K;
            }

            var30.R = var39;
            System.arraycopy(var25.S, 0, var2.e2, 0, 4);
            if (!var2.a) {
               return;
            }

            var2.a = false;
            var2.b = var2.e9;
            var2.I = var2.s;
            var2.eo = var2.L;
            var31 = var2;
         }

         var40 = var2.P;
      }

      var31.p = var40;
   }

   private static float p(class_1309 var0, long var1) {
      boolean var3 = false;
      if (var0.method_24828()) {
         return 0.0F;
      } else {
         class_243 var4 = var0.method_73189();
         class_3965 var5 = var0.method_73183()
            .method_17742(new class_3959(var4, var4.method_1031(0.0, -64.0, 0.0), class_3960.field_17558, class_242.field_1347, var0));
         return var5.method_17783() == class_240.field_1333 ? 64.0F : (float)(var4.field_1351 - var5.method_17784().field_1351);
      }
   }

   private static void V(long var0, class_1309 var2, List var3) {
      int var13 = 0;
      long var4 = var0 ^ 113673149492317L;
      boolean var6 = false;
      var3.clear();
      Object var10000 = p;
      if (var0 >= 1L) {
         if (p == null) {
            Int2ObjectOpenHashMap var7 = new Int2ObjectOpenHashMap();
            class_7923.field_41174
               .method_42017()
               .forEach(var3x -> var7.putIfAbsent(((class_1291)var3x.comp_349()).method_5556() & a(12143, 368661785497033616L ^ var4), var3x));
            p = var7;
         }

         var10000 = var2.method_5841().method_12789(LivingEntityAccessor.purxiy$effectParticles());
      }

      for (class_2394 var8 : (List<class_2394>)var10000) {
         var13 = ((var8 instanceof class_9381) ? 1 : 0);
         label36:
         if (var0 > 1L) {
            if (var13 != 0) {
               class_9381 var9 = (class_9381)var8;
               var13 = Math.round(var9.method_58259() * 255.0F);
               if (var0 <= 1L) {
                  break label36;
               }

               int var10 = var13 << a(32674, 7037633527923255062L ^ var0)
                  | Math.round(var9.method_58263() * 255.0F) << a(30344, 4236316248441073162L ^ var0)
                  | Math.round(var9.method_58264() * 255.0F);
               class_6880 var11 = (class_6880)p.get(var10);
               if (var11 != null) {
                  var13 = ((var3.contains(var11)) ? 1 : 0);
                  if (var0 <= 0L) {
                     break label36;
                  }

                  if (var13 == 0) {
                     var3.add(var11);
                  }
               }
            }

            var13 = 0;
         }

         if (var13 != 0) {
            break;
         }
      }
   }

   private static String p_str(class_1309 var0, long var1) {
      boolean var3 = false;
      class_1309 var10000 = var0;
      boolean var10001 = false;
      if (var1 >= 0L) {
         if (true) {
            byte var4 = ((var0 instanceof class_11890) ? (byte)1 : (byte)0);
            if (var1 <= 1L) {
               return a(var4, -917883210 - -((char)-23130), (int)var1);
            }

            if (var4 != 0) {
               return a(-917883210 - -((char)-21982), -917883210 - -((char)-23130), (int)var1);
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (var1 > 0L) {
         if (!var10001) {
            byte var5 = ((var10000 instanceof class_1569) ? (byte)1 : (byte)0);
            if (var1 <= 0L) {
               return a(var5, 917883210 - 28708, (int)var1);
            }

            if (var5 != 0) {
               return a(-917883210 - -((char)-21988), 917883210 - 28708, (int)var1);
            }

            var10000 = var0;
         }

         var10001 = false;
      }

      if (!var10001) {
         byte var6 = ((var10000 instanceof class_1429) ? (byte)1 : (byte)0);
         if (var1 <= 1L) {
            return a(var6, -917883210 - -((char)-15914), (int)var1);
         }

         if (var6 != 0) {
            return a(-917883210 - -((char)-22011), -917883210 - -((char)-15914), (int)var1);
         }

         var10000 = var0;
      }

      int var7 = ((var10000 instanceof class_3988) ? 1 : 0);
      if (var1 >= 1L) {
         if (var7 != 0) {
            return a(-917883210 - -((char)-22179), 917883210 - 28611, (int)var1);
         }

         var7 = -917883210 - -((char)-21966);
      }

      return a(var7, 917883210 - 27115, (int)var1);
   }

   private void x(TargetHud.Inner_o var1, long var2, PvpMode var4, float var5) {
      int var32 = 0;
      int var34 = 0;
      TargetHud.Inner_o var23 = null;
      int var47 = 0;
      int var49 = 0;
      int var6;
      int var7;
      int var8;
      long var9;
      boolean var11;
      byte var18;
      label252: {
         label255: {
            long var10001 = var2 ^ 135924083196142L;
            var6 = (int)((var2 ^ 135924083196142L) >>> 32);
            var7 = (int)((var2 ^ 135924083196142L) << 32 >>> 48);
            var8 = (int)(var10001 << 48 >>> 48);
            var9 = var2 ^ 20337877544973L;
            var1.ex = "Stardust";
            var1.eb = true;
            var11 = false;
            int var25 = 393341070 - 11458;
            var1.J = "PLAYER";
            int var26 = 393341070 - 11507;
            var1.eL = "user";
            var1.e1 = class_1068.method_62620().comp_1626().comp_3627();
            var1.e = 20.0F;
            PvpMode var10000 = var4;
            if (!var11) {
               if (var4 == PvpMode.U) {
                  break label255;
               }

               var10000 = var4;
            }

            if (!var11) {
               if (var10000 == PvpMode.D) {
                  break label255;
               }

               var10000 = var4;
            }

            if (!var11) {
               if (var10000 == PvpMode.g) {
                  break label255;
               }

               var10000 = var4;
            }

            if (var10000 != PvpMode.a) {
               var18 = 0;
               break label252;
            }
         }

         var18 = 1;
      }

      byte var12;
      int var13;
      float var14;
      label233: {
         label256: {
            var12 = (byte)var18;
            var13 = (int)(var5 / 6.8F);
            var14 = var5 - (float)var13 * 6.8F;
            var18 = var12;
            if (!var11) {
               if (var12 == 0) {
                  break label256;
               }

               float var66;
               var18 = (byte)((var66 = var14 - 5.0F) == 0.0F ? 0 : (var66 < 0.0F ? -1 : 1));
            }

            if (var11) {
               break label233;
            }

            if (var18 >= 0) {
               var18 = 1;
               break label233;
            }
         }

         var18 = 0;
      }

      int var15;
      label257: {
         var15 = var18;
         float var20 = var14;
         if (!var11) {
            if (var14 < 1.2F) {
               var1.E = 16.0F;
               if (!var11) {
                  break label257;
               }
            }

            var20 = var14;
         }

         if (!var11) {
            if (var20 < 2.6F) {
               var1.E = 12.5F;
               if (!var11) {
                  break label257;
               }
            }

            var20 = var14;
         }

         float var27 = 3.8F;
         if (!var11) {
            if (var20 < 3.8F) {
               var1.E = 15.0F;
               if (!var11) {
                  break label257;
               }
            }

            var20 = var14;
            var27 = 5.0F;
         }

         if (var20 < var27) {
            var1.E = 8.5F;
            if (!var11) {
               break label257;
            }
         }

         var1.E = var15 != 0 ? 1.0F : 8.5F;
      }

      float var29;
      label199: {
         int var28 = var15;
         if (!var11) {
            if (var15 != 0) {
               var29 = 8.0F;
               break label199;
            }

            var28 = var12;
         }

         var29 = var28 != 0 ? 4.0F : 0.0F;
      }

      var1.o = var29;
      var1.e5 = 3.2F + 0.4F * (float)Math.sin((double)var5 * 0.9);
      var1.S = 17.0F;
      var1.w = 5.6F + 2.4F * (float)Math.sin((double)var5 * 0.7);
      TargetHud.Inner_o var21 = var1;
      int var30 = 2;
      int var53 = var13 % 4;
      if (!var11) {
         var30 = 2 + var53;
         var53 = var15 != 0 ? 1 : 0;
      }

      label258: {
         int var31 = var30 + var53;
         if (!var11) {
            var1.l = var31;
            var21 = var1;
            if (var12 == 0) {
               var29 = -1000.0F;
               break label258;
            }

            var31 = var15;
         }

         label186: {
            if (!var11) {
               if (var31 != 0) {
                  var32 = var13;
                  break label186;
               }

               var31 = var13;
            }

            var32 = var31 - 1;
         }

         var29 = (float)var32 * 6.8F + 5.0F;
      }

      var21.e9 = var29;
      var34 = var15;
      label180:
      if (!var11) {
         if (var15 != 0) {
            float var67;
            var34 = (var67 = var14 - 5.7F) == 0.0F ? 0 : (var67 < 0.0F ? -1 : 1);
            if (var11) {
               break label180;
            }

            if (var34 < 0) {
               var34 = 0;
               break label180;
            }
         }

         var34 = 1;
      }

      var1.i = ((var34) != 0);
      float var68;
      var18 = (byte)((var68 = var14 - 1.2F) == 0.0F ? 0 : (var68 < 0.0F ? -1 : 1));
      if (!var11) {
         var18 = (byte)(var18 >= 0 ? 1 : 0);
      }

      float var69;
      int var35 = (var69 = var14 - 3.8F) == 0.0F ? 0 : (var69 < 0.0F ? -1 : 1);
      if (!var11) {
         var35 = var35 >= 0 ? 1 : 0;
      }

      label169: {
         label168: {
            label259: {
               int var16 = var18 + var35;
               var23 = var1;
               short var36 = 10443;
               long var54 = 2506107737550436423L ^ var2;
               int var37 = 11 + var16;
               if (!var11) {
                  var1.eO = var37;
                  short var38 = 1382;
                  long var55 = 6480710249538295281L ^ var2;
                  var1.Y = 7;
                  var1.L = 2 + var16;
                  short var39 = 25912;
                  long var56 = 6348630803504559548L ^ var2;
                  var1.Z = 9 + var13 % 5;
                  short var40 = 11783;
                  long var57 = 953866983184776846L ^ var2;
                  var1.eh = 18;
                  short var41 = 2531;
                  long var58 = 3548395837359331689L ^ var2;
                  var1.F = 3;
                  short var42 = 23201;
                  long var59 = 5900382014692117040L ^ var2;
                  var1.d = 5;
                  short var43 = 12491;
                  long var60 = 7745510504538185827L ^ var2;
                  var1.eA = 4;
                  short var44 = 2235;
                  long var61 = 3146080754152282144L ^ var2;
                  var1.ep = 3;
                  var1.P = -1000.0F;
                  var23 = var1;
                  if (!(var14 > 1.0F)) {
                     break label168;
                  }

                  var29 = var14;
                  if (var11) {
                     break label259;
                  }

                  float var70;
                  var37 = (var70 = var14 - 3.6F) == 0.0F ? 0 : (var70 < 0.0F ? -1 : 1);
               }

               if (var37 >= 0) {
                  break label168;
               }

               var29 = var14;
            }

            if (!var11) {
               var29 = var29 < 2.6F ? 9.0F * dev.purxiy.core.asset.AssetListener_U.QUAD_OUT.apply((var14 - 1.0F) / 1.6F) : 9.0F * (1.0F - (var14 - 2.6F));
            }
            break label169;
         }

         var29 = 0.0F;
      }

      label155: {
         label261: {
            var23.U = var29;
            var29 = var14;
            if (!var11) {
               if (!(var14 >= 2.6F)) {
                  break label261;
               }

               var29 = var14;
            }

            float var71;
            var47 = (((var71 = var29 - 3.6F) == 0.0F ? 0 : (var71 < 0.0F ? -1 : 1)));
            if (var11) {
               break label155;
            }

            if (var47 < 0) {
               var47 = 1;
               break label155;
            }
         }

         var47 = 0;
      }

      label144: {
         label262: {
            var1.u = ((var47) != 0);
            var1.eC = false;
            var1.D = true;
            var29 = var14;
            float var62 = 0.6F;
            if (!var11) {
               if (!(var14 >= 0.6F)) {
                  break label262;
               }

               var29 = var14;
               var62 = 2.0F;
            }

            float var72;
            var49 = (((var72 = var29 - var62) == 0.0F ? 0 : (var72 < 0.0F ? -1 : 1)));
            if (var11) {
               break label144;
            }

            if (var49 < 0) {
               var49 = 1;
               break label144;
            }
         }

         var49 = 0;
      }

      var1.eV = ((var49) != 0);
      var1.G = (float)var13 * 6.8F + 2.0F;
      var1.g = var1.G + 5.0F;
      var1.s = -1000.0F;
      var1.e6.clear();
      var1.e6.add(class_1294.field_5904);
      var1.e6.add(class_1294.field_5910);
      var1.e6.add(class_1294.field_5918);
      class_1799[] var17 = var12 != 0 ? this.Z(var6, (short)var7, (char)var8) : this.f(var9);
      System.arraycopy(var17, 0, var1.en, 0, 4);
      short var50 = 15864;
      long var63 = 8682236087070993731L ^ var2;
      var1.c = 20;
      TargetHud.Inner_o var24 = var1;
      if (!var11) {
         var1.em = var17[4];
         if (!var1.a) {
            return;
         }

         var1.a = false;
         var1.b = var1.e9;
         var24 = var1;
      }

      var24.eo = var1.L;
   }

   private class_1799[] f(long var1) {
      long var10001 = var1 ^ 5020158643578L;
      int var3 = (int)((var1 ^ 5020158643578L) >>> 48);
      int var4 = (int)((var1 ^ 5020158643578L) << 16 >>> 32);
      int var5 = (int)(var10001 << 48 >>> 48);
      boolean var7 = false;
      if (this.L == null) {
         class_1792[] var6 = new class_1792[]{
            class_1802.field_8805, class_1802.field_8058, class_1802.field_8348, class_1802.field_8285, class_1802.field_8802
         };
         this.L = E((char)var3, var4, var5, var6);
      }

      return this.L;
   }

   private class_1799[] Z(int var1, short var2, char var3) {
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var10001 = var4 ^ 120331385748889L;
      int var6 = (int)((var4 ^ 120331385748889L) >>> 48);
      int var7 = (int)((var4 ^ 120331385748889L) << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      boolean var10 = false;
      if (this.rh == null) {
         class_1792[] var9 = new class_1792[]{
            class_1802.field_22027, class_1802.field_22028, class_1802.field_22029, class_1802.field_22030, class_1802.field_22022
         };
         this.rh = E((char)var6, var7, var8, var9);
      }

      return this.rh;
   }
   private static class_1799[] E(char var0, int var1, int var2, class_1792... var3) {
      float[] var7 = new float[]{0.12F, 0.38F, 0.22F, 0.71F, 0.1F};
      byte var6 = 0;
      class_1799[] var8 = new class_1799[var3.length];
      int var9 = 0;

      class_1799[] var10000;
      label28:
      while (true) {
         if (var9 < var3.length) {
            var10000 = var8;
            int var10001 = var6;
            if (var1 > 0) {
               if (var6 != 0) {
                  break;
               }

               var10001 = var9;
            }

            var8[var10001] = new class_1799(var3[var9]);
         } else if (var0 >= 0) {
            var10000 = var8;
            break;
         }

         do {
            var8[var9].method_7974((int)((float)var8[var9].method_7936() * var7[var9]));
            var9++;
            if (var6 == 0) {
               continue label28;
            }
         } while (var0 < 0);

         var10000 = var8;
         break;
      }

      return var10000;
   }

   private void z(TargetHud.Inner_o var1, float var2, long var3, float var5, float var6) {
      TargetHud.Inner_o var10000 = null;
      TargetHud.Inner_o var28 = null;
      byte var34 = 0;
      byte var36 = 0;
      boolean var5x = false;
      int var0 = 0;
      int var3x = 0;
      int var7;
      int var8;
      int var9;
      long var10;
      long var15;
      long var17;
      byte var21;
      float var23;
      float var25;
      float var33;
      byte var10002;
      label212: {
         label211: {
            label210: {
               long var10001 = var3 ^ 56382457250070L;
               var7 = (int)((var3 ^ 56382457250070L) >>> 48);
               var8 = (int)((var3 ^ 56382457250070L) << 16 >>> 48);
               var9 = (int)(var10001 << 32 >>> 32);
               var10 = var3 ^ 5778074607736L;
               int var12 = (int)((var3 ^ 24978297909745L) >>> 48);
               long var13 = (var3 ^ 24978297909745L) << 16 >>> 16;
               var15 = var3 ^ 28860706013427L;
               var17 = var3 ^ 62232437270822L;
               int var19 = (int)((var3 ^ 3870709710518L) >>> 32);
               int var20 = (int)((var3 ^ 3870709710518L) << 32 >>> 32);
               var1.eM += var5;
               float var22 = Math.min(1.0F, var1.E / var1.e);
               var21 = 0;
               var10000 = var1;
               label209:
               if (var21 == 0) {
                  label206:
                  if (var3 >= 1L) {
                     label204: {
                        label203:
                        if (!Float.isNaN(var1.H)) {
                           var23 = var1.E - var1.H;
                           var25 = var23;
                           byte var31 = var21;
                           if (var3 >= 1L) {
                              if (var21 == 0) {
                                 label197: {
                                    float var37;
                                    int var26 = (var37 = var23 - -0.05F) == 0.0F ? 0 : (var37 < 0.0F ? -1 : 1);
                                    if (var3 >= 0L) {
                                       if (var26 > 0) {
                                          break label197;
                                       }

                                       this.k((char)var12, var13, var1, -var23, var2);
                                       if (var3 < 1L) {
                                          break label206;
                                       }

                                       var26 = var21;
                                    }

                                    if (var26 == 0) {
                                       break label203;
                                    }
                                 }

                                 var25 = var23;
                              }

                              var31 = var21;
                           }

                           if (var31 != 0) {
                              break label210;
                           }

                           if (var25 >= 1.0F) {
                              var10000 = var1;
                              if (var21 != 0) {
                                 break label209;
                              }

                              var33 = var2;
                              if (var3 < 0L) {
                                 break label204;
                              }

                              var1.v = var2;
                              if (var23 >= 2.0F) {
                                 var25 = var1.eM;
                                 var33 = 0.4F;
                                 var10002 = var21;
                                 if (var3 <= 0L) {
                                    break label212;
                                 }

                                 if (var21 != 0) {
                                    break label211;
                                 }

                                 if (var1.eM > 0.4F) {
                                    this.s(var19, var1, var23, var20, var2);
                                 }
                              }
                           }
                        }

                        var10000 = var1;
                        var33 = var1.E;
                     }

                     var10000.H = var33;
                     var1.h.target(var22).update(var6);
                     var1.N.target(Math.min(1.0F, var1.o / var1.e)).update(var6);
                     var1.O.target(var1.w).update(var6);
                     var1.ed.target(var1.U).update(var6);
                  }

                  var10000 = var1;
               }

               var23 = var10000.h.value();
               var25 = var23;
            }

            var33 = var1.eU;
         }

         var10002 = var21;
      }

      label167: {
         label220: {
            label221: {
               label164: {
                  label222: {
                     if (var3 > 0L) {
                        if (var10002 == 0) {
                           label158: {
                              float var38;
                              int var27 = (var38 = var25 - var33) == 0.0F ? 0 : (var38 < 0.0F ? -1 : 1);
                              if (var3 >= 1L) {
                                 if (var27 < 0) {
                                    break label158;
                                 }

                                 var28 = var1;
                                 if (var3 < 1L) {
                                    break label164;
                                 }

                                 var1.eU = var23;
                                 var27 = var21;
                              }

                              if (var27 == 0) {
                                 break label222;
                              }
                           }

                           var25 = var2;
                           var33 = var1.C;
                        }

                        var10002 = var21;
                     }

                     if (var10002 != 0) {
                        break label221;
                     }

                     if (var25 >= var33) {
                        var1.eU = Math.max(var23, var1.eU - var5 * 0.85F);
                     }
                  }

                  var28 = var1;
               }

               if (var3 >= 1L) {
                  if (var21 != 0) {
                     break label220;
                  }

                  var28.m.update(var5);
                  var1.eq.update(var5);
                  var28 = var1;
               }

               var25 = var28.e9;
               var33 = var1.b;
            }

            if (var25 > var33) {
               var28 = var1;
               var34 = var21;
               if (var3 <= 0L) {
                  break label167;
               }

               if (var21 != 0) {
                  break label220;
               }

               var1.b = var1.e9;
               if (var2 - var1.e9 < 0.5F) {
                  this.b(var17, var1, var2);
               }
            }

            var28 = var1;
         }

         var34 = var21;
      }

      if (var34 == 0) {
         if (var28.L > var1.eo) {
            var1.eq.impulse(9.0F);
         }

         var1.eo = var1.L;
         var28 = var1;
      }

      label128: {
         var25 = var28.P;
         label127:
         if (var21 == 0) {
            label226: {
               TargetHud.Inner_o var35 = var1;
               if (var3 > 0L) {
                  if (!(var28.P > var1.p)) {
                     break label226;
                  }

                  var1.p = var1.P;
                  var25 = var2;
                  var35 = var1;
               }

               var25 -= var35.P;
               var36 = var21;
               if (var3 < 1L) {
                  break label128;
               }

               if (var21 != 0) {
                  break label127;
               }

               if (var25 < 0.5F) {
                  var1.B = var2;
               }
            }

            var25 = var1.s;
         }

         var36 = var21;
      }

      label113:
      if (var36 == 0) {
         label111:
         if (var25 > var1.I) {
            var1.I = var1.s;
            var25 = var1.t;
            if (var21 != 0) {
               break label113;
            }

            float var39;
            int var30 = (var39 = var1.t - -1000.0F) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
            if (var3 >= 0L) {
               if (var30 != 0) {
                  break label111;
               }

               var30 = ((var1.k) ? 1 : 0);
            }

            if (var21 == 0) {
               if (var30 != 0) {
                  break label111;
               }

               var25 = var2;
               if (var3 > 0L) {
                  if (var21 != 0) {
                     break label113;
                  }

                  var25 = var2 - var1.s;
               }

               float var40;
               var30 = (var40 = var25 - 1.0F) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
            }

            if (var30 < 0) {
               var1.t = var2;
               this.b(dev.purxiy.features.targethud.TargethudMode.N, 1.0F, var15, true);
            }
         }

         var25 = dev.purxiy.core.asset.AssetMode.MENU.speed();
      }

      float var24 = var25;
      var1.y.removeIf(_l_var5x -> {
         long var6x = (long)var0 << 48 | (long)var3x << 48 >>> 16 | (long)var9 << 32 >>> 32;
         boolean var8x = false;
         return (var2 - _l_var5x.bornAt()) * var24 > 1.05F;
      });
      var1.T.removeIf(var4 -> {
         return (var2 - var4.bornAt()) * var24 > var4.life();
      });
   }

   private void k(char var1, long var2, TargetHud.Inner_o var4, float var5, float var6) {
      long var7 = (long)var1 << 48 | var2 << 16 >>> 16;
      int var9 = (int)((var7 ^ 23306888810311L) >>> 32);
      int var10 = (int)((var7 ^ 23306888810311L) << 32 >>> 32);
      var4.ef = var6;
      var4.C = var6 + 0.35F / Math.max(0.01F, dev.purxiy.core.asset.AssetMode.MENU.speed());
      boolean var11 = false;
      var4.M = var6;
      float var10001 = Math.min(2.2F, 0.6F + var5 * 0.22F);
      int var10002 = ((ThreadLocalRandom.current().nextBoolean()) ? 1 : 0);
      if (!var11) {
         var10002 = var10002 != 0 ? 1 : -1;
      }

      var4.K = var10001 * (float)var10002;
      this.s(var9, var4, -var5, var10, var6);
   }

   private void s(int var1, TargetHud.Inner_o var2, float var3, int var4, float var5) {
      long var6 = (long)var1 << 32 | (long)var4 << 32 >>> 32;
      boolean var8 = false;
      if (this.z.enabled()) {
         float var10000;
         float var10001;
         label34: {
            TargetHud.Inner_f var9 = var2.y.isEmpty() ? null : var2.y.getLast();
            if (var9 != null) {
               var10000 = var5;
               if (var1 >= 0) {
                  var10001 = var9.bornAt();
                  if (var4 <= 0) {
                     break label34;
                  }

                  var10000 = var5 - var10001;
               }

               if (var10000 < 0.15F) {
                  var10000 = var9.amount();
                  if (var1 > 0) {
                     var10000 = Math.signum(var10000);
                  }

                  var10001 = var3;
                  if (var1 <= 0) {
                     break label34;
                  }

                  if (var10000 == Math.signum(var3)) {
                     var2.y.removeLast();
                     var3 += var9.amount();
                  }
               }
            }

            var10000 = var2.ea + 8.0F;
            var10001 = (float)(var2.y.size() % 3 * a(1382, 6480684653956073924L ^ var6));
         }

         float var10 = var10000 + var10001;
         var2.y.add(new TargetHud.Inner_f(var3, var5, var10));
      }
   }

   private void b(long var1, TargetHud.Inner_o var3, float var4) {
      int var23 = 0;
      long var5 = var1 ^ 65157528242923L;
      long var7 = var1 ^ 38097273252309L;
      var3.z = var4;
      var3.m.snap(0.0F).impulse(11.0F);
      boolean var9 = false;
      int var10000 = ((var3.k) ? 1 : 0);
      if (!var9) {
         if (!var3.k) {
            short var10003 = 30344;
            long var10004 = 4236231292683070878L ^ var1;
            this.b(dev.purxiy.features.targethud.TargethudMode.p, 1.0F + (float)Math.min(8, Math.max(0, var3.l - 1)) * 0.035F, var7, true);
         }

         var10000 = n(this.x, var5);
      }

      int var10 = var10000;
      float var11 = var10 < 0 ? 20.0F : 7.0F + (float)var10 * 56.666668F + 6.5F;
      float var12 = var10 < 0 ? 20.0F : 55.0F;
      var3.r = var11;
      var3.j = var12;
      ThreadLocalRandom var13 = ThreadLocalRandom.current();
      int var14 = 0;

      do {
         short var10001 = 20813;
         long var10002 = 6065320858009930339L ^ var1;
         if (var14 >= 14) {
            break;
         }

         double var15;
         float var17;
         label59: {
            label67: {
               var15 = (Math.PI * 2) * (double)var14 / 14.0 + var13.nextDouble(-0.2, 0.2);
               var17 = (float)var13.nextDouble(20.0, 42.0);
               var10000 = var14;
               if (var1 >= 1L) {
                  var23 = 3;
                  if (var9) {
                     break label67;
                  }

                  var10000 = var14 % 3;
               }

               if (var1 >= 1L) {
                  if (var10000 == 0) {
                     short var20 = 13035;
                     long var24 = 804865303400311294L ^ var1;
                     var10000 = -7670328;
                     break label59;
                  }

                  var10000 = var14;
               }

               if (var1 >= 0L) {
                  if (var9) {
                     break label59;
                  }

                  var10000 %= 3;
               }

               var23 = 1;
            }

            if (var10000 == var23) {
               short var21 = 7043;
               long var25 = 5194649739967217854L ^ var1;
               var10000 = -11654;
            } else {
               short var22 = 3482;
               long var26 = 5758097926231414405L ^ var1;
               var10000 = -2858;
            }
         }

         int var18 = var10000;
         var3.T
            .add(
               new TargetHud.Inner_s(
                  var11,
                  var12,
                  (float)Math.cos(var15) * var17,
                  (float)Math.sin(var15) * var17 - 10.0F,
                  var4,
                  (float)var13.nextDouble(0.5, 0.85),
                  var18,
                  (float)var13.nextDouble(0.7, 1.3)
               )
            );
         var14++;
      } while (!var9);
   }

   private static int n(PvpMode var0, long var1) {
      boolean var3 = false;

      return switch (var0) {
         case U, a -> 0;
         case D -> 1;
         case g -> 2;
         default -> -1;
      };
   }

   @Override
   protected void render(dev.purxiy.gfx.GfxAlphaDepth var1, HudHelper_W var2) {
      long var3 = 77887353914705L;
      long var5 = var3 ^ 105146258187245L;
      long var7 = var3 ^ 105202964443164L;
      long var9 = var3 ^ 10450511126866L;
      long var11 = var3 ^ 19894525744824L;
      long var13 = var3 ^ 109095045944191L;
      long var15 = var3 ^ 84739830048794L;
      long var10001 = var3 ^ 45444424398083L;
      int var17 = (int)((var3 ^ 45444424398083L) >>> 32);
      int var18 = (int)((var3 ^ 45444424398083L) << 32 >>> 48);
      int var19 = (int)(var10001 << 48 >>> 48);
      this.i(var2, var13);
      TargetHud.Inner_o var20 = this.ry;
      float var21 = this.e(var15);
      boolean var22 = this.pinned();
      float var23 = var22 ? this.rs.value() * this.M(var11) : 1.0F;
      if (var20 != null && !(var21 <= 0.004F) && !(var23 <= 0.004F)) {
         float var24 = var2.time;
         float var25 = this.u ? 0.86F + 0.14F * r_.apply(this.rt) : 0.93F + 0.07F * var21;
         float var26 = var22 ? (float)(-this.rB * 12) * (1.0F - var21) : 0.0F;
         var1.push();
         var1.translate(90.0F + m(var20, var5, var24) + var26, 33.0F + (var22 ? 0.0F : (1.0F - var21) * 6.0F));
         var1.scale(var25);
         var1.translate(-90.0F, -33.0F);
         var1.pushAlpha(var21 * var23);
         this.w(var9, var1, var20, var24);
         TargetHud.Inner_o var27 = this.b;
         float var28 = 1.0F;
         if (var27 != null) {
            float var29 = Math.min(1.0F, var27.A / 0.18F);
            var1.push();
            var1.translate(-8.0F * V.apply(var29), 0.0F);
            var1.pushAlpha(1.0F - var29);
            this.U(var17, var18, var1, var27, var24, (char)var19);
            var1.popAlpha();
            var1.pop();
            var28 = W((var20.eM - 0.06F) / 0.22F, var7);
         }

         var1.push();
         var1.translate(8.0F * (1.0F - V.apply(var28)), 0.0F);
         var1.pushAlpha(var28);
         this.U(var17, var18, var1, var20, var24, (char)var19);
         var1.popAlpha();
         var1.pop();
         var1.popAlpha();
         var1.pop();
      }
   }

   private static float m(TargetHud.Inner_o var0, long var1, float var3) {
      float var5 = (var3 - var0.M) * dev.purxiy.core.asset.AssetMode.MENU.speed();
      boolean var4 = false;
      float var10000 = var5;
      if (!var4) {
         label24:
         if (!(var5 < 0.0F)) {
            var10000 = var5;
            if (!var4) {
               float var10001 = 0.4F;
               if (var1 > 1L) {
                  if (var5 > 0.4F) {
                     break label24;
                  }

                  var10000 = var0.K * (float)Math.sin((double)(var5 * 58.0F));
                  var10001 = (float)Math.exp((double)(-var5 * 11.0F));
               }

               var10000 *= var10001;
            }

            return var10000;
         }

         var10000 = 0.0F;
      }

      return var10000;
   }

   private void w(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, TargetHud.Inner_o var4, float var5) {
      TargetHud.Inner_o var19 = null;
      long var6 = var1 ^ 94761110458702L;
      long var8 = var1 ^ 98337837299271L;
      this.panel(var3, 0.0F, 0.0F, 180.0F, 66.0F, 9.0F);
      boolean var10 = false;
      float var11 = 1.0F - W(var4.eM / 0.9F, var6);
      float var10000 = var11;
      if (!var10) {
         float var10001 = 0.0F;
         if (var1 >= 0L) {
            if (var11 > 0.0F) {
               var3.glow(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 16.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.22F * var11 * var11));
            }

            var10000 = var5;
            var10001 = var4.z;
         }

         var10000 = F(var10000, var8, var10001, 0.8F);
      }

      label70: {
         label74: {
            boolean var23;
            label68: {
               label75: {
                  float var12 = var10000;
                  var10000 = var12;
                  float var22 = 0.0F;
                  if (!var10) {
                     if (var12 > 0.0F) {
                        short var10007 = 7043;
                        long var10008 = 5194631662818640105L ^ var1;
                        var3.glow(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-11654, 0.3F * var12));
                        var10007 = 7043;
                        var10008 = 5194631662818640105L ^ var1;
                        var3.roundRectOutline(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-11654, 0.7F * var12));
                     }

                     var19 = var4;
                     var23 = var10;
                     if (var1 < 1L) {
                        break label68;
                     }

                     if (var10) {
                        break label75;
                     }

                     var10000 = var4.t;
                     var22 = -1000.0F;
                  }

                  if (var10000 != var22) {
                     float var13 = W((var5 - var4.t) / 0.3F, var6);
                     float var14 = 1.0F - 0.6F * W((var5 - var4.t - 0.6F) / 0.8F, var6);
                     var3.glow(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.26F * var13 * var14));
                     var3.roundRectOutline(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.55F * var13 * var14));
                     if (!var10) {
                        break label74;
                     }
                  }

                  var19 = var4;
               }

               var23 = var10;
            }

            if (var23) {
               break label70;
            }

            var10000 = var19.E;
            float var24 = var4.e;
            if (var1 >= 0L) {
               if (!(var19.E / var4.e <= 0.3F)) {
                  break label74;
               }

               var10000 = 0.5F;
               var24 = 0.5F * (float)Math.sin((double)(var5 * 6.0F));
            }

            float var15 = var10000 + var24;
            var3.roundRectOutline(0.0F, 0.0F, 180.0F, 66.0F, 9.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.18F + 0.2F * var15));
         }

         var19 = var4;
      }

      var10000 = var19.eM;
      if (!var10) {
         float var25 = 0.8F;
         if (var1 >= 1L) {
            if (!(var19.eM < 0.8F)) {
               return;
            }

            var10000 = var4.eM;
            var25 = 0.8F;
         }

         var10000 /= var25;
      }

      float var16 = var10000;
      float var17 = -30.0F + 240.0F * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(var16);
      var3.pushClip(0.0F, 0.0F, 180.0F, 66.0F, 9.0F);
      var3.push();
      var3.translate(var17, 33.0F);
      var3.rotate(0.38F);
      var3.glow(-7.0F, -66.0F, 14.0F, 132.0F, 7.0F, 18.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.08F * (float)Math.sin(Math.PI * (double)var16)));
      var3.pop();
      var3.popClip();
   }

   private void U(int var1, int var2, dev.purxiy.gfx.GfxAlphaDepth var3, TargetHud.Inner_o var4, float var5, char var6) {
      long var7 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long var9 = var7 ^ 69476905487068L;
      long var11 = var7 ^ 13035906126583L;
      long var13 = var7 ^ 110259570139044L;
      long var15 = var7 ^ 45660158779500L;
      long var17 = var7 ^ 118724740418237L;
      long var10001 = var7 ^ 84372152985535L;
      int var19 = (int)((var7 ^ 84372152985535L) >>> 56);
      int var20 = (int)((var7 ^ 84372152985535L) << 8 >>> 32);
      int var21 = (int)(var10001 << 40 >>> 40);
      var10001 = var7 ^ 113418576730105L;
      int var22 = (int)((var7 ^ 113418576730105L) >>> 48);
      int var23 = (int)((var7 ^ 113418576730105L) << 16 >>> 48);
      int var24 = (int)(var10001 << 32 >>> 32);
      long var25 = var7 ^ 63964408064727L;
      long var27 = var7 ^ 85586376279157L;
      this.F(var3, var4, var5, var9);
      this.J(var3, var4, var17, var5);
      this.e(var3, var4, var5, var11);
      this.j(var3, var25, var4, var5);
      this.b(var3, var4, (short)var22, (short)var23, var24, var5);
      this.S((byte)var19, var20, var3, var4, var5, var21);
      this.Y(var3, var15, var4, var5);
      this.X(var3, var4, var5, var27);
      this.T(var13, var3, var4, var5);
   }

   private void F(dev.purxiy.gfx.GfxAlphaDepth var1, TargetHud.Inner_o var2, float var3, long var4) {
      dev.purxiy.gfx.GfxAlphaDepth var23 = null;
      float var26 = 0.0F;
      long var6;
      long var8;
      boolean var12;
      float var13;
      float var14;
      float var15;
      float var16;
      label71: {
         var6 = var4 ^ 81136123596739L;
         var8 = var4 ^ 77608924260554L;
         long var10 = var4 ^ 95942544694329L;
         var13 = 7.0F;
         var12 = false;
         var14 = 7.0F;
         var15 = var13 + 13.0F;
         var16 = var14 + 13.0F;
         float var17 = 0.6F + 0.4F * dev.purxiy.core.asset.AssetListener_U.BACK_OUT.apply(W(var2.eM / 0.4F, var6));
         var1.push();
         dev.purxiy.gfx.GfxAlphaDepth var10000 = var1;
         float var10001 = var17;
         float var10002 = var15;
         float var10003 = var16;
         if (!var12) {
            var1.scaleAround(var17, var15, var16);
            var1.pushAlpha(W(var2.eM / 0.12F, var6));
            var10000 = var1;
            var10001 = var13;
            if (var4 >= 1L) {
               var1.shadow(var13, var14, 26.0F, 26.0F, 6.0F, 8.0F, 0.0F, 0.0F, 1.5F, a(29261, 4411508900739332007L ^ var4));
               if (p(var1, var2.e1, var10, var13, var14, 26.0F, 6.0F)) {
                  break label71;
               }

               var10000 = var1;
               var10001 = var13;
            }

            var10002 = var14;
            var10003 = 26.0F;
         }

         var10000.roundRectGradient(
            var10001,
            var10002,
            var10003,
            26.0F,
            6.0F,
            135.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.6F),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F)
         );
         var1.icon(var2.eL, var15, var16, 13.0F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      }

      float var18 = F(var3, var8, var2.ef, 0.35F);
      float var21 = var18;
      if (!var12) {
         float var24 = 0.0F;
         if (var4 > 0L) {
            if (var18 > 0.0F) {
               var1.roundRect(var13, var14, 26.0F, 26.0F, 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(21972, 1243867004465287203L ^ var4), 0.5F * var18));
            }

            var21 = var3;
            var24 = var2.z;
         }

         var21 = F(var21, var8, var24, 0.7F);
      }

      float var19 = var21;
      var21 = var19;
      boolean var25 = var12;
      if (var4 >= 1L) {
         if (!var12) {
            if (var19 > 0.0F) {
               var1.glow(var13, var14, 26.0F, 26.0F, 6.0F, 12.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(17532, 1717066190763295129L ^ var4), 0.55F * var19));
               var1.roundRect(var13, var14, 26.0F, 26.0F, 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(7043, 5194645005428186724L ^ var4), 0.45F * var19));
            }

            var21 = var2.t;
         }

         var25 = var12;
      }

      label60: {
         float var27;
         float var28;
         float var10004;
         label59: {
            label74: {
               if (!var25) {
                  if (var21 == -1000.0F) {
                     break label74;
                  }

                  var23 = var1;
                  if (var4 <= 0L) {
                     break label60;
                  }

                  var26 = var13;
                  var27 = var14;
                  var28 = 26.0F;
                  var10004 = 26.0F;
                  if (var12) {
                     break label59;
                  }

                  var1.roundRect(
                     var13,
                     var14,
                     26.0F,
                     26.0F,
                     6.0F,
                     dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(21708, 8248979461717463300L ^ var4)), 0.62F * W((var3 - var2.t) / 0.35F, var6))
                  );
                  var21 = dev.purxiy.core.asset.AssetListener_U.BACK_OUT.apply(W((var3 - var2.t - 0.08F) / 0.35F, var6));
               }

               float var20 = var21;
               if (var4 > 0L) {
                  if (!(var20 > 0.0F)) {
                     break label74;
                  }

                  var1.push();
                  var1.scaleAround(var20, var15, var16);
                  var1.icon(a(-277868400 + -8610, 277868400 + 14864, (int)var4), var15, var16, 14.56F, dev.purxiy.ui.theme.ThemePalette.PINK);
               }

               var1.pop();
            }

            var23 = var1;
            var26 = var13;
            var27 = var14;
            var28 = 26.0F;
            var10004 = 26.0F;
         }

         var23.roundRectOutline(var26, var27, var28, var10004, 6.0F, 1.0F, a(30669, 2517989819709993478L ^ var4));
         var1.popAlpha();
         var23 = var1;
      }

      var23.pop();
   }

   private static boolean p(dev.purxiy.gfx.GfxAlphaDepth var0, @Nullable class_2960 var1, long var2, float var4, float var5, float var6, float var7) {
      if (var1 == null) {
         return false;
      } else {
         try {
            class_1044 var8 = class_310.method_1551().method_1531().method_4619(var1);
            GpuTextureView var9 = var8.method_71659();
            class_12137 var10 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            var0.image(var9, var10, false, var4, var5, var6, var6, 0.125F, 0.125F, 0.25F, 0.25F, var7, -1);
            var0.image(var9, var10, false, var4, var5, var6, var6, 0.625F, 0.125F, 0.75F, 0.25F, var7, -1);
            return true;
         } catch (IllegalStateException var11) {
            return false;
         }
      }
   }

   private void J(dev.purxiy.gfx.GfxAlphaDepth var1, TargetHud.Inner_o var2, long var3, float var5) {
      float var9;
      float var11;
      float var10000;
      label23: {
         long var6 = var3 ^ 31887488470946L;
         var9 = V.apply(W(var2.eM / 0.5F, var6));
         float var10 = W((var2.eM - 0.55F) / 0.45F, var6);
         var11 = W(var2.eM / 0.12F, var6) * (1.0F - 0.55F * var10);
         boolean var8 = false;
         var10000 = var2.t;
         float var10001 = -1000.0F;
         if (!var8) {
            if (var2.t != -1000.0F) {
               var11 *= 1.0F - W((var5 - var2.t) / 0.3F, var6);
            }

            var10000 = var11;
            if (var8) {
               break label23;
            }

            var10001 = 0.01F;
         }

         if (var10000 <= var10001) {
            return;
         }

         var10000 = 9.0F - 6.5F * var9 + 0.5F * var10 * (float)Math.sin((double)(var5 * 2.4F));
      }

      float var12 = var10000;
      float var13 = 2.0F + 3.5F * var9;
      float var14 = 1.2F;
      float var15 = 7.0F - var12;
      float var16 = 7.0F - var12;
      float var17 = 33.0F + var12;
      float var18 = 33.0F + var12;
      int var19 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PURPLE, dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.5F), var11);
      var1.roundRect(var15, var16, var13, var14, var14 / 2.0F, var19);
      var1.roundRect(var15, var16, var14, var13, var14 / 2.0F, var19);
      var1.roundRect(var17 - var13, var16, var13, var14, var14 / 2.0F, var19);
      var1.roundRect(var17 - var14, var16, var14, var13, var14 / 2.0F, var19);
      var1.roundRect(var15, var18 - var14, var13, var14, var14 / 2.0F, var19);
      var1.roundRect(var15, var18 - var13, var14, var13, var14 / 2.0F, var19);
      var1.roundRect(var17 - var13, var18 - var14, var13, var14, var14 / 2.0F, var19);
      var1.roundRect(var17 - var14, var18 - var13, var14, var13, var14 / 2.0F, var19);
   }

   private void e(dev.purxiy.gfx.GfxAlphaDepth var1, TargetHud.Inner_o var2, float var3, long var4) {
      long var6 = var4 ^ 137583021201384L;
      long var10001 = var4 ^ 94149479225183L;
      int var8 = (int)((var4 ^ 94149479225183L) >>> 32);
      int var9 = (int)((var4 ^ 94149479225183L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      float var12 = this.I(var1, var2, var8, (char)var9, var10);
      float var13 = V.apply(W((var2.eM - 0.05F) / 0.3F, var6));
      boolean var11 = false;
      dev.purxiy.core.i18n.I18n.pause();
      String var14 = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var2.ex, 10.0F, 173.0F - var12 - 6.0F - 41.0F, 0.0F);
      var1.pushAlpha(var13);
      float var15 = this.text(
         var1,
         dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
         var14,
         41.0F + 6.0F * (1.0F - var13),
         13.5F,
         10.0F,
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      var1.popAlpha();
      dev.purxiy.core.i18n.I18n.resume();
      float var10000 = var2.t;
      if (!var11) {
         if (var2.t == -1000.0F) {
            return;
         }

         var10000 = dev.purxiy.core.asset.AssetListener_U.STANDARD.apply(W((var3 - var2.t - 0.12F) / 0.35F, var6));
      }

      float var16 = var10000;
      var1.roundRect(40.0F, 13.0F, (var15 + 2.0F) * var16, 1.1F, 0.55F, dev.purxiy.ui.theme.ThemePalette.PINK);
   }

   private float I(dev.purxiy.gfx.GfxAlphaDepth var1, TargetHud.Inner_o var2, int var3, char var4, int var5) {
      long var8;
      long var10;
      long var12;
      float var15;
      float var17;
      float var19;
      TargetHud var10000;
      label20: {
         long var6 = (long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48;
         var8 = var6 ^ 44536283316407L;
         var10 = var6 ^ 63900612610291L;
         var12 = var6 ^ 107807826235845L;
         var15 = this.rO.value();
         boolean var14 = false;
         float var16 = V.apply(W((var2.eM - 0.15F) / 0.3F, var8));
         var17 = 173.0F - var15 + 8.0F * (1.0F - var16);
         float var18 = 8.0F;
         var1.pushAlpha(var16);
         var1.roundRectGradient(
            var17,
            var18,
            var15,
            11.0F,
            5.5F,
            0.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.INDIGO, 0.34F),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.26F)
         );
         var1.roundRectOutlineGradient(
            var17,
            var18,
            var15,
            11.0F,
            5.5F,
            1.0F,
            0.0F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PURPLE, 0.6F),
            dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.3F)
         );
         var1.pushClip(var17, var18, var15, 11.0F, 5.5F);
         var19 = this.rX;
         if (var19 < 1.0F) {
            var10000 = this;
            if (var14) {
               break label20;
            }

            if (this.rS != null) {
               float var20 = W(var19 * 1.6F, var8);
               var1.pushAlpha(1.0F - var20);
               G(var1, this.rF, this.T, var17, 13.5F - 5.0F * V.apply(var20));
               var1.popAlpha();
            }
         }

         var10000 = this;
      }

      float var21 = var10000.rS == null ? 1.0F : V.apply(W((var19 - 0.25F) / 0.75F, var8));
      var1.pushAlpha(var21);
      G(var1, a(var12, this.x, var2), A(var10, this.x, var2), var17, 13.5F + 5.0F * (1.0F - var21));
      var1.popAlpha();
      var1.popClip();
      var1.popAlpha();
      return var15;
   }

   private static void G(dev.purxiy.gfx.GfxAlphaDepth var0, String var1, String var2, float var3, float var4) {
      var0.icon(var1, var3 + 5.0F + 3.25F, var4, 6.5F, dev.purxiy.ui.theme.ThemePalette.TEXT);
      var0.text(
         dev.purxiy.gfx.font.FontInterRegular.BOLD, var2, var3 + 5.0F + 6.5F + 3.0F, var4 + 0.2F, 6.0F, dev.purxiy.ui.theme.ThemePalette.TEXT, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.08F
      );
   }

   private static String A(long var0, PvpMode var2, TargetHud.Inner_o var3) {
      boolean var4 = false;
      return var2 == PvpMode.s ? dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.BOLD, var3.J, 6.0F, 64.0F, 0.08F) : var2.badge();
   }

   private static String a(long var0, PvpMode var2, TargetHud.Inner_o var3) {
      boolean var4 = false;
      return var2 == PvpMode.s ? var3.eL : var2.Z;
   }

   private static float p(String var0) {
      return 14.5F + dev.purxiy.gfx.font.FontInterRegular.BOLD.width(var0, 6.0F, 0.08F) + 6.0F;
   }

   private void j(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, TargetHud.Inner_o var4, float var5) {
      int var6 = (int)((var2 ^ 126895283061403L) >>> 32);
      int var7 = (int)((var2 ^ 126895283061403L) << 32 >>> 32);
      long var8 = var2 ^ 84484091604936L;
      long var10 = (var2 ^ 5063317127367L) >>> 16;
      int var12 = (int)((var2 ^ 5063317127367L) << 48 >>> 48);
      float var14 = V.apply(W((var4.eM - 0.1F) / 0.3F, var8));
      var1.pushAlpha(var14);
      byte var13 = 0;
      float var25;
      int var10000 = (var25 = var4.t - -1000.0F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
      if (var13 == 0) {
         var10000 = var10000 != 0 ? 1 : 0;
      }

      int var15;
      label81: {
         label85: {
            var15 = var10000;
            var10000 = var15;
            byte var10001 = var13;
            if (var2 > 0L) {
               if (var13 == 0) {
                  if (var15 != 0) {
                     break label85;
                  }

                  float var26;
                  var10000 = (var26 = var4.E / var4.e - 0.3F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
               }

               var10001 = var13;
            }

            if (var10001 != 0) {
               break label81;
            }

            if (var10000 <= 0) {
               var10000 = 1;
               break label81;
            }
         }

         var10000 = 0;
      }

      int var16 = var10000;
      float var17 = var16 != 0 ? (float)Math.pow(Math.max(0.0, Math.sin((double)var5 * 6.4)), 12.0) : 0.0F;
      float var18 = 45.5F;
      var1.push();
      var1.scaleAround(1.0F + 0.2F * var17, var18, 27.0F);
      String var10002 = a(1794610440 + (char)-18130, -1794610440 + -32743, (int)var2);
      int var10006 = var15;
      if (var13 == 0) {
         var10006 = var15 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT_3 : dev.purxiy.ui.theme.ThemePalette.PINK;
      }

      this.icon(var1, var10002, var18, 27.0F, 9.0F, var10006);
      var1.pop();
      float var19 = var15 != 0 ? 0.0F : var4.h.value() * var4.e;
      float var20 = 53.0F;
      FontResource var10003 = dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD;
      String var10004 = this.E(var19, var6, var4.e, var7);
      int var10008 = var16;
      if (var13 == 0) {
         var10008 = var16 != 0 ? dev.purxiy.ui.theme.ThemePalette.PINK : dev.purxiy.ui.theme.ThemePalette.TEXT;
      }

      label86: {
         var20 += this.text(var1, var10003, var10004, var20, 27.0F, 10.0F, var10008, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var10000 = var13;
         var4.ea = var20;
         float var21 = var4.N.value() * var4.e;
         if (var2 >= 1L) {
            if (var13 != 0) {
               return;
            }

            if (var2 <= 1L) {
               break label86;
            }

            float var27;
            var10000 = (var27 = var21 - 0.05F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
         }

         if (var10000 >= 0 && var15 == 0) {
            this.text(
               var1,
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               "+" + this.E(var21, var6, var4.e, var7),
               var20 + 3.0F,
               27.5F,
               8.0F,
               a(7043, 5194641588858027631L ^ var2),
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         this.text(
            var1,
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            f(var10, (short)var12, var4.e5),
            173.0F,
            27.5F,
            8.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.RIGHT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      var1.popAlpha();
   }

   private void b(dev.purxiy.gfx.GfxAlphaDepth var1, TargetHud.Inner_o var2, short var3, short var4, int var5, float var6) {
      int var26 = 0;
      byte var29 = 0;
      long var7 = (long)var3 << 48 | (long)var4 << 48 >>> 16 | (long)var5 << 32 >>> 32;
      long var9 = var7 ^ 19644952662758L;
      long var11 = var7 ^ 33546779702767L;
      float var14 = 7.0F;
      float var15 = 38.5F;
      float var16 = 166.0F;
      var1.pushAlpha(W((var2.eM - 0.08F) / 0.2F, var9));
      var1.roundRect(var14, var15, var16, 3.5F, 1.75F, a(14599, 4065970569609994748L ^ var7));
      float var17 = W(var2.h.value(), var9);
      float var18 = W(var2.eU, var9);
      byte var13 = 0;
      float var10000 = var18;
      float var10001 = var17 + 0.003F;
      if (var13 == 0) {
         if (var18 > var10001) {
            var1.roundRect(var14, var15, var16 * var18, 3.5F, 1.75F, dev.purxiy.ui.theme.ThemeUniforms.tint(a(11408, 1850024875117704296L ^ var7)));
         }

         var10000 = var2.t;
         var10001 = -1000.0F;
      }

      label124: {
         label128: {
            if (var13 == 0) {
               if (var10000 != var10001) {
                  break label128;
               }

               var10000 = var2.E / var2.e;
               var10001 = 0.3F;
            }

            float var34;
            var26 = (var34 = var10000 - var10001) == 0.0F ? 0 : (var34 < 0.0F ? -1 : 1);
            if (var13 != 0) {
               break label124;
            }

            if (var26 <= 0) {
               var26 = 1;
               break label124;
            }
         }

         var26 = ((false) ? 1 : 0);
      }

      label129: {
         float var21;
         label130: {
            label131: {
               label108: {
                  int var19 = var26;
                  float var20 = var19 != 0 ? 0.5F + 0.5F * (float)Math.sin((double)(var6 * 7.0F)) : 0.0F;
                  var10000 = var17;
                  if (var13 == 0) {
                     label105: {
                        label132: {
                           var10001 = 0.001F;
                           if (var4 > 0) {
                              if (!(var17 > 0.001F)) {
                                 break label132;
                              }

                              var10000 = 3.5F;
                              var10001 = var16 * var17;
                           }

                           var21 = Math.max(var10000, var10001);
                           float var22 = F(var6, var11, var2.v, 0.6F);
                           float var35;
                           int var28 = (var35 = var22 - 0.0F) == 0.0F ? 0 : (var35 < 0.0F ? -1 : 1);
                           if (var13 == 0) {
                              if (var28 > 0) {
                                 var1.glow(
                                    var14, var15, var21, 3.5F, 1.75F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(13035, 804773083504601601L ^ var7), 0.55F * var22)
                                 );
                              }

                              var28 = var19;
                           }

                           if (var28 != 0) {
                              var1.glow(var14, var15, var21, 3.5F, 1.75F, 8.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.25F + 0.25F * var20));
                           }

                           int var10007 = var19;
                           if (var13 == 0) {
                              var10007 = var19 != 0
                                 ? dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.PINK, a(20998, 3789822877576891104L ^ var7), var20)
                                 : dev.purxiy.ui.theme.ThemePalette.INDIGO;
                           }

                           int var10008 = var19;
                           if (var13 == 0) {
                              var10008 = var19 != 0 ? a(21532, 6424374140783660233L ^ var7) : dev.purxiy.ui.theme.ThemePalette.MAGENTA;
                           }

                           var1.roundRectGradient(var14, var15, var21, 3.5F, 1.75F, 0.0F, var10007, var10008);
                           var29 = var13;
                           if (var5 < 0) {
                              break label131;
                           }

                           var1.roundRectCorners(
                              var14,
                              var15,
                              var21,
                              3.5F,
                              1.75F,
                              a(5353, 7575576141286984710L ^ var7),
                              a(28113, 3937125027531666726L ^ var7),
                              a(4983, 8590282311482362771L ^ var7),
                              a(12143, 368725861480986534L ^ var7)
                           );
                           float var23 = var6 % 3.6F / 1.1F;
                           if (var13 != 0) {
                              break label108;
                           }

                           var10000 = var23;
                           if (var5 <= 0) {
                              break label105;
                           }

                           if (var23 < 1.0F) {
                              float var24 = var14 - 12.0F + (var21 + 24.0F) * dev.purxiy.core.asset.AssetListener_U.SINE_IN_OUT.apply(var23);
                              var1.pushClip(var14, var15, var21, 3.5F, 1.75F);
                              var1.glow(var24 - 5.0F, var15 - 1.0F, 10.0F, 5.5F, 2.0F, 6.0F, a(4039, 1440402294382155570L ^ var7));
                              var1.popClip();
                           }
                        }

                        var10000 = var2.N.value();
                     }

                     var10000 = W(var10000, var9);
                  }

                  var21 = var10000;
                  if (var13 != 0) {
                     return;
                  }
               }

               var10000 = var21;
               if (var5 <= 0) {
                  break label130;
               }

               float var36;
               var29 = (byte)((var36 = var21 - 0.003F) == 0.0F ? 0 : (var36 < 0.0F ? -1 : 1));
            }

            if (var29 <= 0) {
               break label129;
            }

            var10000 = var2.t;
         }

         if (var13 == 0) {
            var10001 = -1000.0F;
            if (var4 >= 0) {
               if (var10000 != -1000.0F) {
                  break label129;
               }

               var10000 = 1.4F;
               var10001 = var16 * var21;
            }

            var10000 = Math.max(var10000, var10001);
         }

         float var25 = var10000;
         var1.glow(var14, var15 - 0.5F, var25, 1.4F, 0.7F, 5.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(a(7043, 5194706504907899713L ^ var7), 0.45F));
         var1.roundRect(var14, var15 - 0.5F, var25, 1.4F, 0.7F, a(7043, 5194706504907899713L ^ var7));
      }

      var1.popAlpha();
   }

   private void S(byte var1, int var2, dev.purxiy.gfx.GfxAlphaDepth var3, TargetHud.Inner_o var4, float var5, int var6) {
      long var7 = (long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var6 << 40 >>> 40;
      long var9 = var7 ^ 64075805745824L;
      long var11 = var7 ^ 139161560427622L;
      long var13 = var7 ^ 58383808595369L;
      long var15 = var7 ^ 71712271484505L;
      boolean var18 = false;
      class_1799[] var19 = var4.en;
      int var20 = var19.length;
      int var21 = 0;
      boolean var17 = false;

      while (true) {
         if (var21 < var20) {
            class_1799 var22 = var19[var21];
            boolean var10000 = var17;
            if (var2 > 0) {
               if (var17) {
                  break;
               }

               var10000 = var18;
            }

            boolean var10001 = var22.method_7960();
            if (!var17) {
               var10001 = !var10001;
            }

            var18 = var10000 | var10001;
            var21++;
            if (!var17) {
               continue;
            }
         }

         if (var1 >= 0 && !var18) {
            return;
         }
         break;
      }

      float var26 = 2.0F;
      float var27 = (166.0F - var26 * 3.0F) / 4.0F;
      var3.pushAlpha(W((var4.eM - 0.14F) / 0.25F, var9));
      var21 = 0;

      while (true) {
         if (var21 < 4) {
            class_1799 var29 = var4.en[var21];
            if (var17) {
               break;
            }

            float var23;
            float var30;
            float var32;
            var23 = F(var5, var13, var4.e2[var21], 0.9F);
            var30 = 7.0F;
            var32 = (float)var21;
            label77:
            if (var6 >= 0) {
               float var10002 = var27 + var26;
               if (!var17) {
                  var30 = 7.0F + var32 * var10002;
                  var32 = var23;
                  if (var2 >= 0) {
                     if (!(var23 > 0.0F)) {
                        var32 = 0.0F;
                        break label77;
                     }

                     var32 = (float)Math.sin((double)(var5 * 60.0F)) * 1.2F;
                  }

                  var10002 = var23;
               }

               var32 *= var10002;
            }

            float var24 = var30 + var32;
            int var10006 = ((var29.method_7960()) ? 1 : 0);
            if (!var17) {
               var10006 = var10006 != 0 ? a(7408, 4374464699459400770L ^ var7) : a(9236, 4583178944967724217L ^ var7);
            }

            var3.roundRect(var24, 44.0F, var27, 1.5F, 0.75F, var10006);
            int var31 = ((var29.method_7960()) ? 1 : 0);
            if (!var17) {
               if (var31 == 0) {
                  float var25 = M(var11, var29);
                  float var10003 = Math.max(1.5F, var27 * var25);
                  var10006 = ((var29.method_7963()) ? 1 : 0);
                  if (!var17) {
                     var10006 = var10006 != 0 ? q(var15, var25) : dev.purxiy.ui.theme.ThemePalette.TEXT_3;
                  }

                  var3.roundRect(var24, 44.0F, var10003, 1.5F, 0.75F, var10006);
               }

               float var34;
               var31 = (var34 = var23 - 0.0F) == 0.0F ? 0 : (var34 < 0.0F ? -1 : 1);
            }

            if (var31 > 0) {
               var3.glow(var24, 44.0F, var27, 1.5F, 0.75F, 6.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.8F * var23));
            }

            var21++;
            if (!var17) {
               continue;
            }
         }

         if (var1 >= 0) {
            var3.popAlpha();
         }
         break;
      }
   }

   private void Y(dev.purxiy.gfx.GfxAlphaDepth var1, long var2, TargetHud.Inner_o var4, float var5) {
      long var6 = var2 ^ 104993530946931L;
      long var8 = var2 ^ 42294308027447L;
      long var10 = var2 ^ 82661829656045L;
      boolean var12 = false;
      float var13 = var4.t == -1000.0F ? 0.0F : dev.purxiy.core.asset.AssetListener_U.STANDARD.apply(W((var5 - var4.t - 0.15F) / 0.35F, var6));
      if (var13 < 1.0F) {
         var1.pushAlpha(1.0F - var13);
         float var14 = this.rX;
         if (var14 < 1.0F && this.rS != null) {
            float var15 = W(var14 * 1.6F, var6);
            var1.push();
            var1.translate(0.0F, -4.0F * V.apply(var15));
            var1.pushAlpha(1.0F - var15);
            this.r(var1, var4, this.rS, this.c, var5, var10, false);
            var1.popAlpha();
            var1.pop();
         }

         float var16 = this.rS == null ? 1.0F : V.apply(W((var14 - 0.25F) / 0.75F, var6));
         var1.push();
         var1.translate(0.0F, 4.0F * (1.0F - var16));
         var1.pushAlpha(var16);
         this.r(var1, var4, this.x, this.v, var5, var10, true);
         var1.popAlpha();
         var1.pop();
         var1.popAlpha();
      }

      if (var13 > 0.0F) {
         this.t(var1, var4, var8, var13);
      }
   }
   private void r(dev.purxiy.gfx.GfxAlphaDepth var1, TargetHud.Inner_o var2, PvpMode var3, TargetHud.Inner_g[] var4, float var5, long var6, boolean var8) {
      long var9 = var6 ^ 127798069099544L;
      long var11 = var6 ^ 22348910794910L;
      int var13 = (int)((var6 ^ 19832620151893L) >>> 32);
      long var14 = (var6 ^ 19832620151893L) << 32 >>> 32;
      this.L(var2, var3, var9, var4, var5);
      int var17 = 0;
      byte var16 = 0;

      while (true) {
         float var10000;
         if (var17 < var4.length) {
            var10000 = var8 ? V.apply(W((var2.eM - 0.2F - 0.06F * (float)var17) / 0.3F, var11)) : 1.0F;
         } else {
            if (var6 > 1L) {
               return;
            }

            var10000 = 1.0F;
         }

         while (true) {
            label70: {
               float var18 = var10000;
               int var19 = var16;
               if (var6 >= 0L) {
                  if (var16 != 0) {
                     var1.pop();
                     var17++;
                     if (var16 == 0) {
                        break;
                     }
                     break label70;
                  }

                  float var20;
                  var19 = (var20 = var18 - 0.01F) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
               }

               label72: {
                  if (var6 >= 1L) {
                     if (var19 > 0) {
                        break label72;
                     }

                     var19 = var16;
                  }

                  if (var6 <= 0L) {
                     if (var19 == 0) {
                        break;
                     }
                     break label70;
                  }

                  if (var19 == 0) {
                     var17++;
                     if (var16 == 0) {
                        break;
                     }
                     break label70;
                  }
               }

               var1.push();
               var1.translate(0.0F, 4.0F * (1.0F - var18));
               var1.pushAlpha(var18);
               this.W(var13, var1, var14, var4[var17], 7.0F + (float)var17 * 56.666668F, 49.0F);
               var1.popAlpha();
               var1.pop();
               var17++;
               if (var16 == 0) {
                  break;
               }
            }

            if (var6 > 1L) {
               return;
            }

            var10000 = 1.0F;
         }
      }
   }

   private void W(int var1, dev.purxiy.gfx.GfxAlphaDepth var2, long var3, TargetHud.Inner_g var5, float var6, float var7) {
      long var8 = (long)var1 << 32 | var3 << 32 >>> 32;
      long var10 = var8 ^ 40158885973476L;
      float var13 = 12.0F;
      float var14 = var7 + var13 / 2.0F;
      boolean var12 = false;
      var2.roundRect(
         var6, var7, 52.666668F, var13, 4.0F, dev.purxiy.gfx.GfxHelper_L.lerp(a(10476, 658321398087208511L ^ var8), dev.purxiy.gfx.GfxHelper_L.withAlpha(var5.B, 0.16F), var5.b)
      );
      var2.roundRectOutline(
         var6, var7, 52.666668F, var13, 4.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.lerp(a(12976, 5745036038052402267L ^ var8), dev.purxiy.gfx.GfxHelper_L.withAlpha(var5.B, 0.5F), var5.b)
      );
      float var15 = var6 + 6.5F;
      if (!var12) {
         if (var5.Z > 0.0F) {
            var2.glowCircle(var15, var14, 2.0F, 7.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var5.e, 0.45F * var5.Z));
         }

         var2.push();
         var2.scaleAround(1.0F + 0.35F * var5.Q, var15, var14);
         this.icon(var2, var5.r, var15, var14, 7.5F, var5.e);
         var2.pop();
      }

      float var10000 = var5.S;
      if (!var12) {
         float var10001 = 0.0F;
         if (var1 > 0) {
            if (var5.S >= 0.0F) {
               var2.ring(var15, var14, 5.4F, 1.0F, a(12621, 1353810988828809093L ^ var8));
               var2.arc(var15, var14, 5.4F, 1.0F, -90.0F, 360.0F * var5.S, var5.e);
            }

            var10000 = var6;
            var10001 = 12.0F;
         }

         var10000 += var10001;
      }

      float var16 = var10000;
      float var17 = var6 + 52.666668F - 3.0F - var16;
      if (!var12) {
         if (var5.Y == null) {
            float var18 = Math.max(7.0F, Math.min(8.5F, 8.5F * var17 / Math.max(1.0F, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD.width(var5.V, 8.5F))));
            String var19 = dev.purxiy.gfx.font.FontHelper_K.ellipsize(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var5.V, var18, var17, 0.0F);
            var2.push();
            var2.scaleAround(1.0F + 0.2F * var5.Q, var16, var14);
            float var20 = this.text(var2, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var19, var16, var14, var18, var5.u, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
            var2.pop();
            int var21 = ((var5.l.isEmpty()) ? 1 : 0);
            if (!var12) {
               if (var21 != 0) {
                  return;
               }

               var10000 = var20;
               float var24 = 2.5F;
               if (var3 >= 1L) {
                  var10000 = var20 + 2.5F;
                  if (var12) {
                     return;
                  }

                  var10000 += dev.purxiy.gfx.font.FontInterRegular.MEDIUM.width(var5.l, 6.5F);
                  var24 = var17;
               }

               float var25;
               var21 = (var25 = var10000 - var24) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
            }

            if (var21 <= 0) {
               this.text(
                  var2,
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  var5.l,
                  var16 + var20 + 2.5F,
                  var14 + 0.4F,
                  6.5F,
                  dev.purxiy.ui.theme.ThemePalette.TEXT_3,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
            }

            return;
         }

         this.r(var2, var5.Y, var16, var10, var14, var17);
      }
   }

   private void r(dev.purxiy.gfx.GfxAlphaDepth var1, List var2, float var3, long var4, float var6, float var7) {
      long var8 = var4 ^ 95105528506722L;
      boolean var10 = false;
      if (var2.isEmpty()) {
         this.text(
            var1,
            dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
            a(138016710 + 18526, 138016710 + 27757, (int)var4),
            var3,
            var6,
            8.5F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_3,
            dev.purxiy.gfx.font.FontMode2.LEFT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      } else {
         int var11 = (int)((var7 + 2.5F) / 10.5F);
         int var10000 = var2.size();
         if (var4 > 1L) {
            var10000 = var10000 > var11 ? var11 - 1 : var2.size();
         }

         int var12 = var10000;
         int var13 = 0;

         while (true) {
            if (var13 >= var12) {
               if (var4 >= 1L && var12 < var2.size()) {
                  this.text(
                     var1,
                     dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
                     "+" + (var2.size() - var12),
                     var3 + (float)var12 * 10.5F,
                     var6,
                     7.5F,
                     dev.purxiy.ui.theme.ThemePalette.TEXT_2,
                     dev.purxiy.gfx.font.FontMode2.LEFT,
                     dev.purxiy.gfx.font.FontMode.MIDDLE
                  );
               }
               break;
            }

            class_6880 var14 = (class_6880)var2.get(var13);
            if (var4 >= 1L) {
               this.icon(
                  var1,
                  e(var8, var14),
                  var3 + 4.0F + (float)var13 * 10.5F,
                  var6,
                  8.0F,
                  ((class_1291)var14.comp_349()).method_5556() | a(16746, 8741785222618360422L ^ var4)
               );
               if (false) {
                  break;
               }

               var13++;
            }
         }
      }
   }

   private void t(dev.purxiy.gfx.GfxAlphaDepth var1, TargetHud.Inner_o var2, long var3, float var5) {
      float var7 = 7.0F;
      float var8 = 49.0F;
      float var9 = 166.0F;
      float var10 = var8 + 6.0F;
      var1.pushAlpha(var5);
      boolean var6 = false;
      var1.push();
      var1.translate(0.0F, 4.0F * (1.0F - var5));
      var1.roundRectGradient(
         var7, var8, var9, 12.0F, 4.0F, 0.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.2F), dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.12F)
      );
      var1.roundRectOutline(var7, var8, var9, 12.0F, 4.0F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.PINK, 0.45F));
      this.icon(var1, a(-912902550 + -32255, 912902550 + 14345, (int)var3), var7 + 6.5F, var10, 7.5F, dev.purxiy.ui.theme.ThemePalette.PINK);
      var1.textGradient(
         dev.purxiy.gfx.font.FontInterRegular.BOLD,
         a(-912902550 + -32201, -912902550 + -14924, (int)var3),
         var7 + 12.0F,
         var10 + 0.2F,
         7.5F,
         dev.purxiy.ui.theme.ThemePalette.PINK,
         dev.purxiy.ui.theme.ThemePalette.MAGENTA,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE,
         0.12F
      );
      StringBuilder var11 = new StringBuilder();
      TargetHud.Inner_o var10000 = var2;
      if (!var6) {
         if (var2.W > 0) {
            var11.append(var2.W)
               .append((char)a(24933, 3620635496502129165L ^ var3))
               .append(
                  dev.purxiy.core.i18n.I18n.plural(
                     (double)var2.W, a(-912902550 + -32242, -912902550 + -28969, (int)var3), a(-912902550 + -32267, -912902550 + -30036, (int)var3)
                  )
               );
         }

         var10000 = var2;
      }

      int var12 = var10000.R;
      if (!var6) {
         if (var10000.R > 0) {
            String var13;
            label31: {
               int var10001 = ((var11.isEmpty()) ? 1 : 0);
               if (var3 > 1L) {
                  if (var10001 != 0) {
                     var13 = "";
                     break label31;
                  }

                  var10001 = -912902550 + -32254;
               }

               var13 = a(var10001, 912902550 + 23061, (int)var3);
            }

            var11.append(var13)
               .append(var2.R)
               .append((char)a(10140, 6464113481496114409L ^ var3))
               .append(
                  dev.purxiy.core.i18n.I18n.plural(
                     (double)var2.R, a(-912902550 + -32178, -912902550 + -((char)-30351), (int)var3), a(-912902550 + -32345, -912902550 + -24594, (int)var3)
                  )
               );
         }

         var12 = ((var11.isEmpty()) ? 1 : 0);
      }

      if (var12 == 0) {
         this.text(
            var1,
            dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
            var11.toString(),
            var7 + var9 - 5.0F,
            var10 + 0.3F,
            7.0F,
            dev.purxiy.ui.theme.ThemePalette.TEXT_2,
            dev.purxiy.gfx.font.FontMode2.RIGHT,
            dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      var1.pop();
      var1.popAlpha();
   }

   private void X(dev.purxiy.gfx.GfxAlphaDepth var1, TargetHud.Inner_o var2, float var3, long var4) {
      dev.purxiy.gfx.GfxAlphaDepth var23 = null;
      int var6 = (int)((var4 ^ 5028905036857L) >>> 32);
      int var7 = (int)((var4 ^ 5028905036857L) << 32 >>> 32);
      long var8 = var4 ^ 65066642211178L;
      float var11 = dev.purxiy.core.asset.AssetMode.MENU.speed();
      boolean var10 = false;

      for (TargetHud.Inner_f var13 : var2.y) {
         float var14;
         float var21;
         label59: {
            float var10001;
            label58: {
               var14 = (var3 - var13.bornAt()) * var11;
               var21 = var14;
               if (!var10) {
                  var10001 = 0.08F;
                  if (var4 <= 0L) {
                     break label58;
                  }

                  if (var14 < 0.08F) {
                     var21 = var14;
                     var10001 = 0.08F;
                     break label58;
                  }

                  var21 = 1.0F;
               }

               var21 -= W((var14 - 0.55F) / 0.45F, var8);
               break label59;
            }

            var21 /= var10001;
         }

         float var15 = var21;
         float var16 = 12.0F * dev.purxiy.core.asset.AssetListener_U.EXPO_OUT.apply(W(var14, var8));
         float var17 = 1.0F + 0.3F * (1.0F - W(var14 / 0.15F, var8));
         float var18 = 23.0F - var16;
         float var26;
         int var22 = (var26 = var13.amount() - 0.0F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
         if (!var10) {
            var22 = var22 > 0 ? 1 : 0;
         }

         FontResource var24;
         String var10002;
         float var10003;
         float var10004;
         float var10005;
         int var10006;
         label68: {
            int var19 = var22;
            String var20 = (var19 != 0 ? "+" : "−") + this.E(Math.abs(var13.amount()), var6, var2.e, var7);
            var1.push();
            var23 = var1;
            if (var4 >= 0L) {
               var1.scaleAround(var17, var13.x(), var18);
               var1.pushAlpha(var15);
               var23 = var1;
               var24 = dev.purxiy.gfx.font.FontInterRegular.BOLD;
               var10002 = var20;
               var10003 = var13.x();
               var10004 = var18;
               var10005 = 8.5F;
               var10006 = a(30171, 148775783780679307L ^ var4);
               if (var10) {
                  break label68;
               }

               var1.textGlow(var24, var20, var10003, var18, 8.5F, var10006, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.0F, 0.8F, 1.8F);
               var23 = var1;
            }

            var24 = dev.purxiy.gfx.font.FontInterRegular.BOLD;
            var10002 = var20;
            var10003 = var13.x();
            var10004 = var18;
            var10005 = 8.5F;
            var10006 = var19;
            if (var4 > 0L) {
               if (var19 != 0) {
                  var10006 = a(13035, 804748140218562957L ^ var4);
                  break label68;
               }

               var10006 = 20998;
            }

            var10006 = a(var10006, 3789793533023148396L ^ var4);
         }

         var23.text(var24, var10002, var10003, var10004, var10005, var10006, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var1.popAlpha();
         var1.pop();
         if (var10) {
            break;
         }
      }
   }

   private void T(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, TargetHud.Inner_o var4, float var5) {
      long var6;
      boolean var8;
      float var9;
      label46: {
         var6 = var1 ^ 20604788153019L;
         var9 = dev.purxiy.core.asset.AssetMode.MENU.speed();
         var8 = false;
         float var10 = (var5 - var4.z) * var9 / 0.5F;
         float var10000 = var10;
         if (!var8) {
            if (!(var10 >= 0.0F)) {
               break label46;
            }

            var10000 = var10;
         }

         if (!var8) {
            if (!(var10000 < 1.0F)) {
               break label46;
            }

            var10000 = dev.purxiy.core.asset.AssetListener_U.EXPO_OUT.apply(var10);
         }

         float var11 = var10000;
         var3.ring(
            var4.r,
            var4.j,
            3.0F + 16.0F * var11,
            1.6F * (1.0F - var10) + 0.3F,
            dev.purxiy.gfx.GfxHelper_L.withAlpha(a(7043, 5194705820340357916L ^ var1), 0.85F * (1.0F - var10))
         );
      }

      for (TargetHud.Inner_s var12 : var4.T) {
         boolean var19 = var8;
         float var13 = (var5 - var12.bornAt()) * var9;
         float var14 = W(var13 / var12.life(), var6);
         float var15 = var12.x() + var12.vx() * var13;
         float var16 = var12.y() + var12.vy() * var13 + 38.0F * var13 * var13;
         float var17 = var12.size() * (1.0F - 0.6F * var14);
         if (var1 >= 1L) {
            if (!var8) {
               if (var14 < 0.5F) {
                  var3.glowCircle(var15, var16, var17, 3.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(var12.color(), 0.5F * (1.0F - var14 * 2.0F)));
               }

               var3.circle(var15, var16, var17, dev.purxiy.gfx.GfxHelper_L.withAlpha(var12.color(), 1.0F - var14));
            }

            var19 = var8;
         }

         if (var19) {
            break;
         }
      }
   }

   private void L(TargetHud.Inner_o var1, PvpMode var2, long var3, TargetHud.Inner_g[] var5, float var6) {
      Object var44 = null;
      String var40 = null;
      boolean var10000 = false;
      TargetHud.Inner_g var34 = null;
      int var10002 = 0;
      TargetHud.Inner_g var35 = null;
      boolean var31 = false;
      TargetHud.Inner_g var36 = null;
      TargetHud.Inner_o var10003 = null;
      TargetHud.Inner_g[] var37 = null;
      int var41 = 0;
      long var16;
      long var28;
      TargetHud.Inner_g var32;
      int var38;
      int var42;
      int var45;
      label123: {
         label122: {
            long var22;
            label127: {
               label128: {
                  long var20;
                  long var26;
                  label119: {
                     int var9;
                     int var10;
                     int var11;
                     label129: {
                        label117: {
                           label116: {
                              long var12;
                              label130: {
                                 label131: {
                                    String var10002_s = null;
                                    label113: {
                                       label112: {
                                          label132: {
                                             long var24;
                                             label110: {
                                                label133: {
                                                   long var14;
                                                   label134: {
                                                      long var7 = var3 ^ 5571537326361L;
                                                      long var10001 = var3 ^ 121913169076647L;
                                                      var9 = (int)((var3 ^ 121913169076647L) >>> 32);
                                                      var10 = (int)((var3 ^ 121913169076647L) << 32 >>> 48);
                                                      var11 = (int)(var10001 << 48 >>> 48);
                                                      var12 = var3 ^ 21621563428969L;
                                                      var14 = var3 ^ 68162126412723L;
                                                      var16 = var3 ^ 120993988029603L;
                                                      long var18 = var3 ^ 14509420431150L;
                                                      var20 = var3 ^ 14345654997156L;
                                                      var22 = var3 ^ 42994735569187L;
                                                      var24 = var3 ^ 131879561372767L;
                                                      var26 = var3 ^ 57006009635366L;
                                                      var28 = var3 ^ 53752509924790L;
                                                      boolean var30 = false;
                                                      TargetHud.Inner_g var33;
                                                      switch (var2) {
                                                         case U:
                                                            this.k(var5[0], var9, var1, (char)var10, var6, (char)var11);
                                                            var10000 = false;
                                                            var33 = var5[1];
                                                            if (var3 < 1L) {
                                                               break;
                                                            }

                                                            P(var33, var1, var6, var7);
                                                            Z(var12, var5[2], var1);
                                                            if (true) {
                                                               return;
                                                            }
                                                         case X:
                                                            i(var5[0], var18, var1, var6);
                                                            var10000 = false;
                                                            var33 = var5[1];
                                                            break;
                                                         case a:
                                                            break label129;
                                                         case D:
                                                            break label110;
                                                         case g:
                                                            break label116;
                                                         case Y:
                                                            break label134;
                                                         case l:
                                                            break label112;
                                                         case j:
                                                            break label131;
                                                         case P:
                                                            break label128;
                                                         default:
                                                            break label122;
                                                      }

                                                      x(var33, var1, var22);
                                                      if (var3 <= 1L) {
                                                         break label133;
                                                      }

                                                      this.m(var5[2], var1, var28);
                                                      if (!var10000) {
                                                         return;
                                                      }
                                                   }

                                                   c(var5[0], var1, var6, var14);
                                                   var10000 = false;
                                                   if (var3 < 0L) {
                                                      break label132;
                                                   }

                                                   x(var5[1], var1, var22);
                                                   Z(var12, var5[2], var1);
                                                }

                                                if (!var10000) {
                                                   return;
                                                }
                                             }

                                             G(var5[0], var1, var24, var6);
                                             var10000 = false;
                                             this.k(var5[1], var9, var1, (char)var10, var6, (char)var11);
                                             var34 = var5[2];
                                             var10002_s = a(-622975710 + -24358, 622975710 + 12453, (int)var3);
                                             if (var3 <= 1L) {
                                                break label113;
                                             }

                                             u(
                                                var34,
                                                var10002_s,
                                                var1.d,
                                                a(-622975710 + -24377, -622975710 + -10826, (int)var3),
                                                var20,
                                                a(-622975710 + -24431, 622975710 + 12367, (int)var3)
                                             );
                                          }

                                          if (!var10000) {
                                             return;
                                          }
                                       }

                                       Y(var26, var5[0], var1, var6);
                                       var10000 = false;
                                       var34 = var5[1];
                                       var10002_s = a(-622975710 + -24510, 622975710 + 28123, (int)var3);
                                    }

                                    u(
                                       var34,
                                       var10002_s,
                                       var1.eA,
                                       a(-622975710 + -24363, -622975710 + -((char)-27347), (int)var3),
                                       var20,
                                       a(-622975710 + -24500, 622975710 + 29157, (int)var3)
                                    );
                                    var35 = var5[2];
                                    if (var3 < 0L) {
                                       break label130;
                                    }

                                    Z(var12, var35, var1);
                                    if (!var10000) {
                                       return;
                                    }
                                 }

                                 u(
                                    var5[0],
                                    a(-622975710 + -24391, 622975710 + 19845, (int)var3),
                                    var1.Z,
                                    a(-622975710 + -24454, -622975710 + -15228, (int)var3),
                                    var20,
                                    a(-622975710 + -24401, 622975710 + (char)-31395, (int)var3)
                                 );
                                 if (var3 <= 1L) {
                                    break label117;
                                 }

                                 var10000 = false;
                                 var5[1].set(a(-622975710 + -24483, -622975710 + -29831, (int)var3), "", "", dev.purxiy.ui.theme.ThemePalette.TEXT, accent()).Y = var1.e6;
                                 var35 = var5[2];
                              }

                              Z(var12, var35, var1);
                              if (!var10000) {
                                 return;
                              }
                           }

                           u(
                              var5[0],
                              a(-622975710 + -24366, 622975710 + (char)-30173, (int)var3),
                              var1.Z,
                              a(-622975710 + -24444, -622975710 + -20521, (int)var3),
                              var20,
                              a(-622975710 + -24417, 622975710 + 25473, (int)var3)
                           );
                        }

                        var31 = false;
                        var36 = var5[1];
                        var40 = a(-622975710 + -24517, -622975710 + -((char)-24028), (int)var3);
                        var10003 = var1;
                        if (var3 <= 0L) {
                           break label119;
                        }

                        u(
                           var36,
                           var40,
                           var1.eh,
                           a(-622975710 + -24448, 622975710 + 23687, (int)var3),
                           var20,
                           a(-622975710 + -24465, 622975710 + 13613, (int)var3)
                        );
                        this.k(var5[2], var9, var1, (char)var10, var6, (char)var11);
                        if (true) {
                           return;
                        }
                     }

                     this.k(var5[0], var9, var1, (char)var10, var6, (char)var11);
                     var31 = false;
                     var36 = var5[1];
                     var40 = a(-622975710 + -24395, -622975710 + -24756, (int)var3);
                     var10003 = var1;
                  }

                  u(
                     var36,
                     var40,
                     var10003.F,
                     a(-622975710 + -24518, -622975710 + -22510, (int)var3),
                     var20,
                     a(-622975710 + -24505, 622975710 + 13977, (int)var3)
                  );
                  var37 = var5;
                  var41 = 2;
                  if (var3 <= 1L) {
                     break label127;
                  }

                  Y(var26, var5[2], var1, var6);
                  if (!var31) {
                     return;
                  }
               }

               var32 = var5[0];
               var38 = -622975710 + -24406;
               var42 = 622975710;
               var45 = 17534;
               if (var3 < 1L) {
                  break label123;
               }

               var32.set(
                  a(var38, 622975710 + 17534, (int)var3),
                  String.format(Locale.ROOT, a(-622975710 + -24519, -622975710 + -((char)-30642), (int)var3), var1.O.value()),
                  a(-622975710 + -24423, 622975710 + (char)-26741, (int)var3),
                  dev.purxiy.ui.theme.ThemePalette.TEXT,
                  accent()
               );
               var31 = false;
               var37 = var5;
               var41 = 1;
            }

            x(var37[var41], var1, var22);
            this.m(var5[2], var1, var28);
            if (!var31) {
               return;
            }
         }

         var32 = var5[0];
         var38 = -622975710 + -24382;
         var42 = 622975710 + 29559;
         var45 = (int)var3;
      }

      String var39 = a(var38, var42, var45);
      var42 = var1.c;
      if (var3 >= 1L) {
         var32.set(var39, Integer.toString(var1.c), a(-622975710 + -24485, 622975710 + 25004, (int)var3), dev.purxiy.ui.theme.ThemePalette.TEXT, accent());
         var32 = var5[1];
         var39 = c(var16, var1.em);
         var42 = ((var1.em.method_7960()) ? 1 : 0);
      }

      label51: {
         if (var3 >= 0L) {
            if (var42 == 0) {
               var44 = var1.em.method_7964().getString();
               break label51;
            }

            var42 = -622975710 + -24378;
         }

         var44 = a(var42, 622975710 + 19257, (int)var3);
      }

      var32.set(var39, (String)var44, "", var1.em.method_7960() ? dev.purxiy.ui.theme.ThemePalette.TEXT_2 : dev.purxiy.ui.theme.ThemePalette.TEXT, accent());
      this.m(var5[2], var1, var28);
   }

   private void k(TargetHud.Inner_g var1, int var2, TargetHud.Inner_o var3, char var4, float var5, char var6) {
      long var7 = (long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long var9 = var7 ^ 2021164605992L;
      boolean var11 = false;
      var1.set(
         a(-973194750 - -((char)-5412), 973063680 + (char)-14904, (int)var7),
         Integer.toString(var3.l),
         dev.purxiy.core.i18n.I18n.plural(
            (double)var3.l,
            a(-973194750 - -((char)-5616), 973194750 - (char)-9904, (int)var7),
            a(-973194750 - -((char)-5631), 973194750 - (char)-4333, (int)var7)
         ),
         var3.l > 0 ? a(7043, 5194710163664999558L ^ var7) : dev.purxiy.ui.theme.ThemePalette.TEXT,
         a(7043, 5194710163664999558L ^ var7)
      );
      var1.Q = var3.m.value();
      var1.b = F(var5, var9, var3.z, 0.8F);
   }

   private static void P(TargetHud.Inner_g var0, TargetHud.Inner_o var1, float var2, long var3) {
      boolean var5 = false;
      if (var3 >= 0L) {
         TargetHud.Inner_g var10000;
         String var10001;
         String var10002;
         String var10003;
         int var10004;
         int var10005;
         if (var1.i) {
            var10000 = var0;
            var10001 = a(-480502620 - -((char)-2069), -480371550 + -((char)-15754), (int)var3);
            var10002 = a(-480502620 - -((char)-1991), -480502620 - -((char)-5342), (int)var3);
            var10003 = "";
            var10004 = dev.purxiy.ui.theme.ThemePalette.TEXT;
            var10005 = a(13035, 804829862863506808L ^ var3);
            if (var3 > 0L) {
               var0.set(var10001, var10002, "", var10004, var10005);
               return;
            }
         } else {
            var10000 = var0;
            var10001 = a(-480502620 - -((char)-2060), 480371550 + (char)-3540, (int)var3);
            var10002 = a(-480502620 - -((char)-2053), 480502620 - (char)-5225, (int)var3);
            var10003 = "";
            var10004 = dev.purxiy.ui.theme.ThemePalette.PINK;
            var10005 = dev.purxiy.ui.theme.ThemePalette.PINK;
         }

         var10000.set(var10001, var10002, var10003, var10004, var10005);
         var0.B = dev.purxiy.ui.theme.ThemePalette.PINK;
      }

      var0.b = 0.25F + 0.25F * (float)Math.sin((double)(var2 * 6.0F));
   }

   private static void Z(long var0, TargetHud.Inner_g var2, TargetHud.Inner_o var3) {
      class_1799 var15 = null;
      long var4 = var0 ^ 60564293892649L;
      long var6 = var0 ^ 9607744245782L;
      float var9 = 2.0F;
      class_1799[] var10 = var3.en;
      int var11 = var10.length;
      int var12 = 0;
      byte var8 = 0;

      while (true) {
         if (var12 < var11) {
            class_1799 var13 = var10[var12];
            byte var10000 = var8;
            if (var0 > 1L) {
               if (var8 == 0) {
                  label49: {
                     label63: {
                        var10000 = var8;
                        if (var0 >= 1L) {
                           if (var8 != 0) {
                              break;
                           }

                           var15 = var13;
                           if (var0 < 1L) {
                              break label63;
                           }

                           var10000 = ((var13.method_7960()) ? (byte)1 : (byte)0);
                        }

                        if (var10000 != 0) {
                           break label49;
                        }

                        var15 = var13;
                     }

                     if (var15.method_7963()) {
                        var9 = Math.min(var9, M(var4, var13));
                     }
                  }

                  var12++;
               }

               var10000 = var8;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         if (var0 >= 0L) {
            float var17;
            int var16 = (var17 = var9 - 1.0F) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
            if (var0 > 1L) {
               if (var16 <= 0) {
                  break;
               }

               var2.set(
                  a(-213513030 - -18742, 213513030 - 23653, (int)var0),
                  "—",
                  a(-213513030 - -18698, 213513030 - 17603, (int)var0),
                  dev.purxiy.ui.theme.ThemePalette.TEXT_2,
                  accent()
               );
               var16 = var8;
            }

            if (var16 == 0) {
               return;
            }
         }
         break;
      }

      var2.set(
         a(-213513030 - -18742, 213513030 - 23653, (int)var0),
         Math.round(var9 * 100.0F) + "%",
         a(-213513030 - -18698, 213513030 - 17603, (int)var0),
         q(var6, var9),
         accent()
      );
   }

   private static void i(TargetHud.Inner_g var0, long var1, TargetHud.Inner_o var3, float var4) {
      int var10000;
      label31: {
         boolean var5 = false;
         var10000 = var3.L;
         byte var10001 = 0;
         if (var1 >= 1L) {
            if (false) {
               break label31;
            }

            var10001 = 3;
         }

         var10000 = var3.L >= var10001 ? 1 : 0;
      }

      int var6 = var10000;
      TargetHud.Inner_g var7 = var0.set(
         a(-435938820 + -5943, 435938820 - 23684, (int)var1),
         Integer.toString(var3.L),
         a(-435938820 + -5912, 435938820 - 21320, (int)var1),
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         var6 != 0 ? a(32520, 743155310249301680L ^ var1) : accent()
      );
      if (var1 >= 1L) {
         var0.Q = var3.eq.value();
         var7 = var0;
      }

      var7.Z = var6 != 0 ? 0.6F + 0.4F * (float)Math.sin((double)(var4 * 9.0F)) : 0.0F;
   }

   private static void x(TargetHud.Inner_g var0, TargetHud.Inner_o var1, long var2) {
      var0.set(
         a(-1490265900 - -((char)-15484), -1490265900 - -((char)-7351), (int)var2),
         var1.eO + "–" + var1.Y,
         a(-1490265900 - -((char)-15411), -1490265900 - -((char)-20493), (int)var2),
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         accent()
      );
   }

   private void m(TargetHud.Inner_g var1, TargetHud.Inner_o var2, long var3) {
      Object var13 = null;
      TargetHud.Inner_g var12 = null;
      int var5 = (int)((var3 ^ 122271664589923L) >>> 32);
      int var6 = (int)((var3 ^ 122271664589923L) << 32 >>> 32);
      float var8 = var2.S - (var2.E + var2.o);
      byte var7 = 0;
      String var9 = (var8 >= 0.0F ? "+" : "−") + this.E(Math.abs(var8), var5, var2.e, var6);
      float var10000 = var8;
      float var10001 = 0.25F;
      if (var7 == 0) {
         label40: {
            float var14;
            int var10 = (var14 = var8 - 0.25F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
            if (var3 >= 0L) {
               if (var10 <= 0) {
                  break label40;
               }

               var1.set(
                  a(-509600160 + -((char)-8708), 509731230 - (char)-879, (int)var3),
                  var9,
                  a(-509600160 + -((char)-8664), 509600160 + (char)-13129, (int)var3),
                  a(13035, 804844216673458647L ^ var3),
                  a(13035, 804844216673458647L ^ var3)
               );
               var10 = var7;
            }

            if (var10 == 0) {
               return;
            }
         }

         var10000 = var8;
         var10001 = -0.25F;
      }

      int var10002;
      int var10003;
      label32: {
         label31: {
            float var15;
            int var11 = (var15 = var10000 - var10001) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
            if (var3 > 1L) {
               if (var11 >= 0) {
                  break label31;
               }

               var12 = var1;
               var13 = -509600160 + -((char)-8695);
               var10002 = 509600160 + (char)-21622;
               var10003 = (int)var3;
               if (var3 <= 1L) {
                  break label32;
               }

               var1.set(
                  a(((Integer)var13).intValue(), var10002, var10003),
                  var9,
                  a(-509600160 + -((char)-8823), -509600160 + -((char)-14198), (int)var3),
                  dev.purxiy.ui.theme.ThemePalette.PINK,
                  dev.purxiy.ui.theme.ThemePalette.PINK
               );
               var11 = var7;
            }

            if (var11 == 0) {
               return;
            }
         }

         var12 = var1;
         var13 = -509600160 + -((char)-8666);
         var10002 = -509600160 + -((char)-6185);
         var10003 = (int)var3;
      }

      var12.set(
         a(((Integer)var13).intValue(), var10002, var10003), a(-509600160 + -((char)-8808), -509600160 + -((char)-6666), (int)var3), "", dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT_2
      );
   }

   private static void c(TargetHud.Inner_g var0, TargetHud.Inner_o var1, float var2, long var3) {
      TargetHud.Inner_g var12 = null;
      long var5;
      byte var7;
      TargetHud.Inner_o var9;
      label71: {
         var5 = var3 ^ 102902973964085L;
         float var8 = var1.g - var2;
         var7 = 0;
         float var14;
         int var10000 = (var14 = var8 - 0.0F) == 0.0F ? 0 : (var14 < 0.0F ? -1 : 1);
         if ((var7 == 0)) {
            byte var10001;
            label64: {
               label63: {
                  label62:
                  if (var10000 > 0) {
                     var9 = var1;
                     var10001 = var7;
                     if (var3 < 0L) {
                        break label64;
                     }

                     if ((var7) != 0) {
                        break label63;
                     }

                     float var15;
                     int var10 = (var15 = var1.g - -1000.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
                     if (var3 >= 1L) {
                        if ((var10 == 0)) {
                           break label62;
                        }

                        var0.set(
                           a(-511041930 + -((char)-8088), 511041930 + (char)-24231, (int)var3),
                           String.format(Locale.ROOT, a(-511041930 + -((char)-8101), -511173000 - -((char)-2801), (int)var3), var8),
                           a(-511041930 + -((char)-8131), -511041930 + -((char)-23442), (int)var3),
                           dev.purxiy.ui.theme.ThemePalette.PINK,
                           dev.purxiy.ui.theme.ThemePalette.PINK
                        );
                        var10 = var7;
                        var0.S = W(var8 / Math.max(0.1F, var1.g - var1.G), var5);
                        var0.B = dev.purxiy.ui.theme.ThemePalette.PINK;
                        var0.b = 0.35F;
                     }

                     if ((var10 == 0)) {
                        return;
                     }
                  }

                  var9 = var1;
               }

               var10001 = var7;
            }

            if ((var10001) != 0) {
               break label71;
            }

            var10000 = ((var9.D) ? 1 : 0);
         }

         if (var10000 == 0) {
            var0.set(
               a(-511041930 + -((char)-8076), -511041930 + -((char)-1726), (int)var3),
               a(-511041930 + -((char)-8267), 511041930 + (char)-8052, (int)var3),
               a(-511041930 + -((char)-8191), 511041930 + (char)-6942, (int)var3),
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3
            );
            if ((var7 == 0)) {
               return;
            }
         }

         var9 = var1;
      }

      int var11 = ((var9.eV) ? 1 : 0);
      if ((var7 == 0)) {
         if (var9.eV) {
            var0.set(
               a(-511041930 + -((char)-8085), 511041930 + (char)-10428, (int)var3),
               a(-511041930 + -((char)-8297), 511173000 - (char)-6876, (int)var3),
               a(-511041930 + -((char)-8085), 511041930 + (char)-10428, (int)var3),
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               accent()
            );
            var0.Z = 0.6F;
            if ((var7 == 0)) {
               return;
            }
         }

         float var16;
         var11 = (var16 = var2 - var1.g - 0.8F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
      }

      String var13;
      int var10002;
      int var10003;
      label35: {
         if (var11 < 0) {
            var12 = var0;
            var13 = a(-511041930 + -((char)-8151), 511173000 - (char)-1674, (int)var3);
            var10002 = -511041930;
            var10003 = -8173;
            if (var3 < 0L) {
               break label35;
            }

            var0.set(
               var13,
               a(-511041930 + -((char)-8173), -511173000 - -((char)-3374), (int)var3),
               "",
               a(15702, 4465431701254809681L ^ var3),
               a(13035, 804856324185597906L ^ var3)
            );
            var0.B = a(13035, 804856324185597906L ^ var3);
            var0.b = 1.0F - W((var2 - var1.g) / 0.8F, var5);
            if ((var7 == 0)) {
               return;
            }
         }

         var12 = var0;
         var13 = a(-511041930 + -((char)-8085), 511041930 + (char)-10428, (int)var3);
         var10002 = -511041930 + -((char)-8291);
         var10003 = 511041930 + (char)-15779;
      }

      var12.set(
         var13,
         a(var10002, var10003, (int)var3),
         a(-511041930 + -((char)-8085), 511041930 + (char)-10428, (int)var3),
         dev.purxiy.ui.theme.ThemePalette.TEXT_2,
         dev.purxiy.ui.theme.ThemePalette.TEXT_2
      );
   }

   private static void G(TargetHud.Inner_g var0, TargetHud.Inner_o var1, long var2, float var4) {
      TargetHud.Inner_g var7 = null;
      float var6 = var1.ed.value();
      boolean var5 = false;
      float var10;
      int var10000 = (var10 = var6 - 0.3F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
      int var10001 = ((var5) ? 1 : 0);
      if (var2 >= 1L) {
         if (!var5) {
            if (var10000 < 0) {
               var0.set(
                  a(1085652810 - 23990, -1085652810 - -((char)-26450), (int)var2),
                  a(1085652810 - 24090, 1085652810 - (char)-16975, (int)var2),
                  "",
                  dev.purxiy.ui.theme.ThemePalette.TEXT_2,
                  accent()
               );
               if (!var5) {
                  return;
               }
            }

            var10000 = ((var1.u) ? 1 : 0);
         }

         var10001 = ((var5) ? 1 : 0);
      }

      label41: {
         label40: {
            if ((var10001 == 0)) {
               if (var10000 == 0) {
                  break label40;
               }

               float var11;
               var10000 = (var11 = var6 - 2.5F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
            }

            if (var10000 > 0) {
               var7 = var0;
               var10001 = 1085652810;
               if (var2 <= 0L) {
                  break label41;
               }

               var0.set(
                  a(1085652810 - 23957, -1085652810 - -30474, (int)var2),
                  String.format(Locale.ROOT, a(1085652810 - 23986, 1085652810 - (char)-27353, (int)var2), var6),
                  a(1085652810 - 24097, -1085652810 - -((char)-27786), (int)var2),
                  dev.purxiy.ui.theme.ThemePalette.PINK,
                  dev.purxiy.ui.theme.ThemePalette.PINK
               );
               var0.B = dev.purxiy.ui.theme.ThemePalette.PINK;
               var0.b = 0.3F + 0.3F * (float)Math.sin((double)(var4 * 12.0F));
               if (!var5) {
                  return;
               }
            }
         }

         var7 = var0;
         var10001 = ((var1.eC) ? 1 : 0);
      }

      String var9_s = null;
      label28: {
         if (var2 > 0L) {
            if (var10001 != 0) {
               var9_s = a(1085652810 - 23963, 1085652810 - 17958, (int)var2);
               break label28;
            }

            var10001 = 1085652810 - 23908;
         }

         var9_s = a(var10001, -1085652810 - -((char)-18447), (int)var2);
      }

      var7.set(
         var9_s,
         String.format(Locale.ROOT, a(1085652810 - 23986, 1085652810 - (char)-27353, (int)var2), var6),
         a(1085652810 - 23893, -1085652810 - -((char)-25872), (int)var2),
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         accent()
      );
   }

   private static void Y(long var0, TargetHud.Inner_g var2, TargetHud.Inner_o var3, float var4) {
      long var5 = var0 ^ 102182491443625L;
      var2.set(
         a(1680448470 - 1003, -1680448470 + -16620, (int)var0),
         Integer.toString(var3.ep),
         dev.purxiy.core.i18n.I18n.plural((double)var3.ep, a(1680448470 - 1174, -1680448470 + -23963, (int)var0), a(1680448470 - 1101, -1680448470 + -22696, (int)var0)),
         dev.purxiy.ui.theme.ThemePalette.TEXT,
         a(7043, 5194634330131638023L ^ var0)
      );
      var2.b = F(var4, var5, var3.B, 1.0F);
      var2.B = a(7043, 5194634330131638023L ^ var0);
   }

   private static void u(TargetHud.Inner_g var0, String var1, int var2, String var3, long var4, String var6) {
      boolean var7 = false;
      var0.set(var1, Integer.toString(var2), dev.purxiy.core.i18n.I18n.plural((double)var2, var6, var3), var2 > 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.ui.theme.ThemePalette.TEXT_2, accent());
   }

   private static String c(long var0, class_1799 var2) {
      boolean var3 = false;
      class_1799 var10000 = var2;
      boolean var10001 = false;
      if (var0 >= 0L) {
         if (true) {
            byte var4 = ((var2.method_7960()) ? (byte)1 : (byte)0);
            if (var0 < 1L) {
               return a(var4, 1049608560 - (char)-17087, (int)var0);
            }

            if (var4 != 0) {
               return a(-1049608560 - -((char)-21887), 1049608560 - (char)-17087, (int)var0);
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (var0 >= 0L) {
         if (!var10001) {
            byte var5 = ((var10000.method_31573(class_3489.field_42611)) ? (byte)1 : (byte)0);
            if (var0 < 0L) {
               return a(var5, 1049608560 - (char)-23476, (int)var0);
            }

            if (var5 != 0) {
               return a(-1049608560 - -((char)-21825), 1049608560 - (char)-23476, (int)var0);
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (var0 >= 0L) {
         if (!var10001) {
            byte var6 = ((var10000.method_31573(class_3489.field_42612)) ? (byte)1 : (byte)0);
            if (var0 < 0L) {
               return a(var6, 1049608560 - (char)-17819, (int)var0);
            }

            if (var6 != 0) {
               return a(-1049608560 - -((char)-21822), 1049608560 - (char)-17819, (int)var0);
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (var0 > 0L) {
         if (!var10001) {
            byte var7 = ((var10000.method_31574(class_1802.field_49814)) ? (byte)1 : (byte)0);
            if (var0 < 1L) {
               return a(var7, -1049608560 - -19544, (int)var0);
            }

            if (var7 != 0) {
               return a(-1049608560 - -((char)-21869), -1049608560 - -19544, (int)var0);
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (var0 >= 0L) {
         if (!var10001) {
            byte var8 = ((var10000.method_31573(class_3489.field_63257)) ? (byte)1 : (byte)0);
            if (var0 < 1L) {
               return a(var8, 1049608560 - (char)-30220, (int)var0);
            }

            if (var8 != 0) {
               return a(-1049608560 - -((char)-21864), 1049608560 - (char)-30220, (int)var0);
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (var0 >= 0L) {
         if (!var10001) {
            byte var9 = ((var10000.method_31574(class_1802.field_8102)) ? (byte)1 : (byte)0);
            if (var0 <= 0L) {
               return a(var9, 1049608560 - (char)-31220, (int)var0);
            }

            if (var9 != 0) {
               return a(-1049608560 - -((char)-21795), 1049608560 - (char)-31220, (int)var0);
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (var0 > 1L) {
         if (!var10001) {
            byte var20 = ((var10000.method_31574(class_1802.field_8399)) ? (byte)1 : (byte)0);
            if (var0 < 0L) {
               return a(var20, 1049608560 - (char)-31220, (int)var0);
            }

            if (var20 != 0) {
               return a(-1049608560 - -((char)-21795), 1049608560 - (char)-31220, (int)var0);
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (var0 > 0L) {
         if (!var10001) {
            byte var10 = ((var10000.method_57826(class_9334.field_56396)) ? (byte)1 : (byte)0);
            if (var0 <= 1L) {
               return a(var10, 1049608560 - 20882, (int)var0);
            }

            if (var10 != 0) {
               return a(-1049608560 - -((char)-21877), 1049608560 - 20882, (int)var0);
            }

            var10000 = var2;
         }

         var10001 = false;
      }

      if (!var10001) {
         byte var11 = ((var10000.method_57826(class_9334.field_54274)) ? (byte)1 : (byte)0);
         if (var0 <= 1L) {
            return a(var11, -1049608560 - -28895, (int)var0);
         }

         if (var11 != 0) {
            return a(-1049608560 - -((char)-21889), -1049608560 - -28895, (int)var0);
         }

         var10000 = var2;
      }

      int var12 = ((var10000.method_31574(class_1802.field_8301)) ? (byte)1 : (byte)0);
      if (var0 >= 0L) {
         label160:
         if (var12 == 0) {
            var10000 = var2;
            var10001 = false;
            if (var0 >= 1L) {
               if (true) {
                  byte var21 = ((var2.method_31574(class_1802.field_23141)) ? (byte)1 : (byte)0);
                  if (var0 <= 1L) {
                     return a(var21, 1049608560 - (char)-27817, (int)var0);
                  }

                  if (var21 != 0) {
                     break label160;
                  }

                  var10000 = var2;
               }

               var10001 = false;
            }

            if (var0 >= 0L) {
               if (!var10001) {
                  byte var14 = ((var10000.method_57826(class_9334.field_49651)) ? (byte)1 : (byte)0);
                  if (var0 <= 0L) {
                     return a(var14, 1049608560 - 30670, (int)var0);
                  }

                  if (var14 != 0) {
                     return a(-1049608560 - -((char)-21817), 1049608560 - 30670, (int)var0);
                  }

                  var10000 = var2;
               }

               var10001 = false;
            }

            if (var0 > 0L) {
               if (!var10001) {
                  byte var15 = ((var10000.method_31574(class_1802.field_8634)) ? (byte)1 : (byte)0);
                  if (var0 < 1L) {
                     return a(var15, 1049608560 - 31081, (int)var0);
                  }

                  if (var15 != 0) {
                     return a(-1049608560 - -((char)-21823), 1049608560 - 31081, (int)var0);
                  }

                  var10000 = var2;
               }

               var10001 = false;
            }

            if (!var10001) {
               byte var16 = ((var10000.method_57826(class_9334.field_50075)) ? (byte)1 : (byte)0);
               if (var0 <= 0L) {
                  return a(var16, 1049608560 - 31011, (int)var0);
               }

               if (var16 != 0) {
                  return a(-1049608560 - -((char)-21826), 1049608560 - 31011, (int)var0);
               }

               var10000 = var2;
            }

            int var17 = ((var10000.method_7909() instanceof class_1747) ? 1 : 0);
            if (var0 >= 0L) {
               if (var17 != 0) {
                  return a(-1049608560 - -((char)-21844), 1049608560 - 31110, (int)var0);
               }

               var17 = -1049608560 - -((char)-21696);
            }

            return a(var17, -1049608560 - -22789, (int)var0);
         }

         var12 = -1049608560 - -((char)-21782);
      }

      return a(var12, 1049608560 - (char)-27817, (int)var0);
   }

   private static String e(long var0, class_6880 var2) {
      boolean var3 = false;
      if (rU == null) {
         Entry[] var10000 = new Entry[a(1565, 7906532411539670138L ^ var0)];
         var10000[0] = Map.entry(class_1294.field_5904, a(1929612540 + (char)-9105, 1929612540 + (char)-26373, (int)var0));
         var10000[1] = Map.entry(class_1294.field_5910, a(1929612540 + (char)-9041, 1929612540 + (char)-32410, (int)var0));
         var10000[2] = Map.entry(class_1294.field_5918, a(1929612540 + (char)-9181, 1929612540 + (char)-31958, (int)var0));
         var10000[3] = Map.entry(class_1294.field_5924, a(1929612540 + (char)-9210, 1929612540 + (char)-7074, (int)var0));
         var10000[4] = Map.entry(class_1294.field_5907, a(1929612540 + (char)-9097, -1929612540 + -((char)-31922), (int)var0));
         var10000[5] = Map.entry(class_1294.field_5898, a(1929612540 + (char)-9182, -1929612540 + -((char)-32265), (int)var0));
         var10000[a(343, 5308914495714476800L ^ var0)] = Map.entry(class_1294.field_5914, a(1929612540 + (char)-9033, -1929612540 + -((char)-22928), (int)var0));
         var10000[a(473, 7422809593314329483L ^ var0)] = Map.entry(class_1294.field_5905, a(1929612540 + (char)-9046, -1929612540 + -((char)-23603), (int)var0));
         var10000[a(19264, 391076723827312916L ^ var0)] = Map.entry(
            class_1294.field_5909, a(1929612540 + (char)-9104, -1929612540 + -((char)-30943), (int)var0)
         );
         var10000[a(15829, 7814725273389301680L ^ var0)] = Map.entry(
            class_1294.field_5911, a(1929612540 + (char)-9093, -1929612540 + -((char)-11922), (int)var0)
         );
         var10000[a(6613, 738220301148380036L ^ var0)] = Map.entry(class_1294.field_5899, a(1929612540 + (char)-9161, -1929612540 + -((char)-28623), (int)var0));
         var10000[a(26667, 3921327401934662248L ^ var0)] = Map.entry(
            class_1294.field_5920, a(1929612540 + (char)-9114, -1929612540 + -((char)-23954), (int)var0)
         );
         var10000[a(16463, 5570385885655630344L ^ var0)] = Map.entry(
            class_1294.field_5913, a(1929612540 + (char)-9089, -1929612540 + -((char)-10625), (int)var0)
         );
         var10000[a(8429, 2933656836581712514L ^ var0)] = Map.entry(class_1294.field_5906, a(1929612540 + (char)-9169, -1929612540 + -((char)-8646), (int)var0));
         var10000[a(5739, 4156600864398529570L ^ var0)] = Map.entry(class_1294.field_5925, a(1929612540 + (char)-9209, 1929612540 + (char)-19020, (int)var0));
         var10000[a(16119, 4518029587542375597L ^ var0)] = Map.entry(class_1294.field_5923, a(1929612540 + (char)-9203, 1929612540 + (char)-5204, (int)var0));
         var10000[a(11340, 2850478874337635866L ^ var0)] = Map.entry(class_1294.field_5917, a(1929612540 + (char)-9127, -1929612540 + -32607, (int)var0));
         rU = Map.ofEntries(var10000);
      }

      return rU.getOrDefault(var2, a(1929612540 + (char)-9043, 1929612540 + (char)-21019, (int)var0));
   }

   private String E(float var1, int var2, float var3, int var4) {
      long var7;
      int var10000;
      long var5 = (long)var2 << 32 | (long)var4 << 32 >>> 32;
      var7 = var5 ^ 38338130002653L;
      String var10 = this.K.get();
      byte var11 = ((((((-1))))));
      boolean var9 = false;
      var10000 = var10.hashCode();
      label39:
      if (!var9) {
         label42: {
            switch (var10000) {
               case -1898886909:
                  var10000 = ((var10.equals(a(1992132930 - 32056, 1992132930 - 30984, (int)var5))) ? 1 : 0);
                  if (var9) {
                     break label39;
                  }

                  if (var10000 == 0) {
                     break label42;
                  }

                  var10000 = 0;
                  if (var4 > 0) {
                     break;
                  }

                  var11 = 0;
                  if (!var9) {
                     break label42;
                  }
               case 985725989:
                  var10000 = ((var10.equals(a(1992132930 - 32028, 1992132930 - 4525, (int)var5))) ? 1 : 0);
                  break;
               default:
                  break label42;
            }

            if (var9) {
               break label39;
            }

            if (var10000 != 0) {
               var11 = 1;
            }
         }

         var10000 = var11;
      }
      return switch (var10000) {
         case 0 -> b(var1, var7);
         case 1 -> Math.round(100.0F * var1 / var3) + "%";
         default -> b(var1 / 2.0F, var7);
      };
   }

   private static String b(float var0, long var1) {
      float var4 = (float)Math.round(var0 * 10.0F) / 10.0F;
      byte var3 = 0;
      int var10001 = var3;
      if (var1 >= 0L) {
         if (var3 != 0) {
            return Integer.toString((int)var4);
         }

         var10001 = (int)var4;
      }

      return var4 != (float)var10001 ? String.format(Locale.ROOT, a(1008976860 + 2803, 1008976860 - 15976, (int)var1), var4) : Integer.toString((int)var4);
   }

   private static String f(long var0, short var2, float var3) {
      long var4 = var0 << 16 | (long)var2 << 48 >>> 48;
      boolean var6 = false;
      return var3 >= 10.0F
         ? Math.round(var3) + a(-1883213760 + -8657, 1883213760 + 14440, (int)var4)
         : String.format(Locale.ROOT, a(-1883213760 + -8756, 1883213760 + 27257, (int)var4), var3);
   }

   private static float M(long var0, class_1799 var2) {
      return var2.method_7963() ? 1.0F - (float)var2.method_7919() / (float)var2.method_7936() : 1.0F;
   }

   private static int q(long var0, float var2) {
      boolean var3 = false;
      float var5;
      int var10000 = (var5 = var2 - 0.5F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
      int var10001 = 0;
      if (var0 > 0L) {
         if (true) {
            if (var10000 > 0) {
               return dev.purxiy.gfx.GfxHelper_L.lerp(a(7043, 5194661002604098910L ^ var0), a(13035, 804818841609608222L ^ var0), (var2 - 0.5F) * 2.0F);
            }

            var10000 = a(20998, 3789864229967133951L ^ var0);
         }

         var10001 = a(7043, 5194661002604098910L ^ var0);
      }

      return dev.purxiy.gfx.GfxHelper_L.lerp(var10000, var10001, var2 * 2.0F);
   }

   private static float F(float var0, long var1, float var3, float var4) {
      boolean var5 = false;
      float var10000 = var3;
      float var10001 = -1000.0F;
      if (var1 >= 0L) {
         if (var3 == -1000.0F) {
            return 0.0F;
         }

         var10000 = (var0 - var3) * dev.purxiy.core.asset.AssetMode.MENU.speed();
         var10001 = var4;
      }

      float var6 = var10000 / var10001;
      if (!(var6 < 0.0F)) {
         var10000 = var6;
         var10001 = 1.0F;
         if (var1 >= 0L) {
            if (var6 >= 1.0F) {
               return 0.0F;
            }

            var10000 = 1.0F;
            var10001 = var6;
         }

         return (var10000 - var10001) * (1.0F - var6);
      } else {
         return 0.0F;
      }
   }

   private static float W(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   @Override
   protected dev.purxiy.loader.fabric.FabricListener_C.p createPreview() {
      return new TargethudHelper_J(this);
   }

   @Override
   protected void opened(ModuleContext var1) {
      dev.purxiy.features.targethud.TargethudSounds.install(this);
      var1.own(dev.purxiy.loader.fabric.bridge.MixinListener_W.install(new dev.purxiy.loader.fabric.bridge.MixinListener_W.s() {
         @Override
         public class_1309 target() {
            return dev.purxiy.features.targethud.TargethudSounds.target();
         }

         @Override
         public float fightAt() {
            return dev.purxiy.features.targethud.TargethudSounds.fightAt();
         }
      }));
      var1.own(dev.purxiy.features.targethud.TargethudSounds::disposeOwnedState);
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onTick(dev.purxiy.features.targethud.TargethudSounds::tick));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onActualAttack((var0, var1x) -> dev.purxiy.features.targethud.TargethudSounds.onAttack(var1x)));
      var1.own(dev.purxiy.loader.fabric.module.ModuleListener_T.onSound(dev.purxiy.features.targethud.TargethudSounds::onSound));
      var1.own(MixinListener_Y1.ENTITY_LOAD.subscribe(0, dev.purxiy.features.targethud.TargethudSounds::onEntityLoad));
      var1.own(MixinListener_Y1.ENTITY_EVENT.subscribe(0, dev.purxiy.features.targethud.TargethudSounds::onEntityEvent));
      var1.own(MixinListener_Y1.DAMAGE.subscribe(0, (var0, var1x, var2, var3, var4) -> dev.purxiy.features.targethud.TargethudSounds.onDamage(var0, var1x, var2)));
   }

   static void playSound(dev.purxiy.features.targethud.TargethudMode var0) {
      dev.purxiy.loader.fabric.FabricListener_W.play(var0.name());
   }

   static void playSound(dev.purxiy.features.targethud.TargethudMode var0, float var1) {
      dev.purxiy.loader.fabric.FabricListener_W.play(var0.name(), var1, 1.0F);
   }

   static void playSound(dev.purxiy.features.targethud.TargethudMode var0, float var1, float var2) {
      dev.purxiy.loader.fabric.FabricListener_W.play(var0.name(), var1, var2);
   }
   static {
      long var13 = 129403021041015L;
      String[] var11 = new String[167];
      int var9 = 0;
      String var8 = "@éÆ®\u0010Ê¤\u0004ÁÜ\u00ad\u0002\u0006\\º¢\u0084\u009c×\fêÄK!ÐiÊ\u001b6ky^\u0006\u008a¸\u0013\u0015Ê\r\t\u0093ÉQ¬Xj;·Á\u00068;.´\rÑ\u0006Ô\u0091´g¸Ü\u0005z\u0019[°<\r\u0086ûyT\u0098Zj\u0011£«\rÁ\"\u0006Ñ\u007fg\u00056±\u0006\u008a\u008c(´¸V\u0003ã\u001e6\u0007\u0088r¸J£6\u007f\u0007\u0083\u000f:ò\u008fßP\n\u009bJl×LpY\u001eC=\u0005\u008b·.]O\u0005Mx¹]@\u0006(\u0013ï\rÑ\u0091,\u00816rÚæ2\u001aÿ\u0086´ê\u0089ðà\u008flÖ½\u001b+ñækÌ\u0096ªï\u0005¶/@ðS\u00173\u0014ÊBZ\u0094\u008bêm\u0082\u0007-Ó©Ô\u008e#5\nN\u00146\u008fPË(\u0081\u0081{\u0005ï²Tc3\rÁÅ0\u0012,uËâxGQæ&\u0006@ò\u0002\u000bnQ\u000bõ|¨6¬\u008bELÎâK\rV3Ñ\u007fÒ.\u008eÅ\u001bRð\u0082\u0001\u0002å]\r':\u0019¬\u001f¿yi. \u009b\u001a\u007f\u0007ßnRÉþFÔ0\u0096\u008d\u0086ª¾ð\u0013Î°è\u0083lý´Ii¬;£`ë\u001b·`\"\\å\u0099¿ði¬U¯ýk\u0092µ¦\u0007P]çI\u0010Ü\fs\u000eµ7ïÇD<.&q¢\u0018\u008eA<\u000bÕ%á©\b3ÌGº\u0013S\u0013ú!é\u009b\u0080¼\u001az°£\u0091?»°\u0010h,Æ\u0006\u0006¸þF\u008aia\u0007»ä]d¸\u0085w\u0003IH\u00ad\bÇ\u008f\u0090Ð´±.l\råÃ\u0015S\u0015ºÛ\r\u0095(Ë±ú\n¨½ÿ$7\u009bl\\Ãè\u0005Y6MÄ\u0001\u0005ö¨w W\n(/\u001a{\u0082å\u0080¬xk\u0003kÿ\u0001\u0003É\nQ\u0005\u008b8j\u0013è\u0004MøÚ\u0091\u000bÖ\u008a'ºØ}\u008111ºg\u00058iX\u0086\u0081\u0005\u007f-s6A\t\u000b\u0086.\u008f\u0095\u008dã\u009bÒ\tF\u008có\u0087\u0017êÁ³ü\u000b0R`H¤ø\u0002_Ý!\u0086\u0003&T\n\nâ2û\t\u001cI\u0088Æ®j\u0005ä¢\u009c\r\u00ad\u0005\u001aqs½9\u0005pËÆ'Þ\u0004Í\u0083kD\u0006¢üB&ñ\u0089\u0003(\u0007m\töJµ\u0090Î\bÒîå1\rä¸\u0083î|#âÊ\u0003]½Ôî\u0083\u0019¶}\u008fà»d©L+Yo\u008c1\u0002\u0084© B¢\u0015§\u008adCð8<ÍJM\u0015eA\b\u008ab´¹éÌ´\u009e\n\u0088\u0013\u0007ÛY6ûü\u001e\u0019\u000b¿e\u0091®\u009a$ÖÃ;Eø\u0006¤6ÖÄr7\u000eð\u001fÝv\u008d\u0006\u0006Ú\u001e÷ÃÊÄÿ\u0012¸\u009cJy\u0093`\u0082I)Sf>}t¾à:\u0084\u0006\u0017uô\u0017'¯\u0003\u008aYn\u0003ä\u0085ð\u0003\u009d5ß\rÉ}\"¶¬\u0017Aââ¶Ï\u001eæ\u0003 ª¦\u0006Ë\u0001Öµ´@\nyº9î\u009e\u0090\u0003(\u0001\u0083\fæÌ\u0081sê!ºx\u0091\u0004ué\u0006\u0099û?Ñ\\\u0083\u0004ø\u001evS\u0005û'=\u000e\u0084\u000bùÂ)á\u009cqC\u000b\u0003\bK\u0007ZèÒ\u0099ÙÈµ\u0005~Ð>§7\u0005Ìb\u0093\u009fT\u0005\rQs\u001e\u009b\u0005:zM\u009c\u008f\u0004f:\u001bª\u0004.\u0084®Ï\u0004Ò±6~\u0006\u0016_(ýÄÀ\u0004½\fßÉ\u0004l+Q³\u0004F$]\u001d\u0004\u0096Q\u000eü\u0007×\u007fÂ _ke\u0004f6 \u008e\u0004\u0094ãú4\u0003>æó\u0003õj\u0099\u000bG]þ\u0012f\u000f\u001cÜåð.+ðAI¦bH\u001a\u009dOQ\u0011¿gÕ\u0090N8µ\u0016 ³&\u00ad]\u0014l§Àë#SB¾\t\u008a\u0098{H_B\f\u0011`\u0014}\u0084Á\u008aü¿ýh,ç\u00164Ý~\u008f©ã±AÍ\u0007½~îîd\u0019*\u0003pºi\n»\u0006¹Sÿu\n¡¿S>gK\b\nÛ\u0082\u0097\u00162ç\u0090\u0007«[-g\u0001\u0003\u0013Õ4cÞBý\u009cáÄjùwGåEû9\u000f\u0000ÀÐ¥¦pz¤HI\u001f5ª\u0085ýàk·Réx\u0012{ÿp\f:\u0001X¾Ê]\u0089¼^\u009ftÀ\u0006è\u007f% £k\u0007\u0001JÞ\\ÓÖ6\u0005â4Ú)<\u000e¾\u001f0v0\u0006ÎÚ\u0097÷òÊâÿ\u0004\u000b\u0090êL\u00057\u001c*\u000b\u0004)7¼\u009e \u007f\u0005¿oj-\u001axU\u0013ãAÔxN¤ö\u008bâ^ô>ë\u008dbubá\u00986BjðõÃd»\u0005+\u008f/LÙ\u0003A÷O\t6ÈÄïøh\u007f¼_\rì%Iú-\u0003A+«æ\u0097aí\u0004\u0001wÝ»\u0006Ýli¹\u008b\u0010\u0006¼ÕÕ¦\u0012½\u0011\u0019Ëç)B¬\u001e\u008a\u0086y\r{\f¾\u0010§v\b\u001e\u0082\u0006\u001f\u001a\u008d¸\u009b\b\u008c\u009e\u008eM\u0010#Òh\u0006»\u0014\u001d\u001b\u00971%ó÷*å!\u0017·ºú×¶\u000f¿\u00ad6¹\u009aø¾½òÅY3×¼9)-áIl\u001a\n\fÐî\u0004\u000bf\u0012B\u0005m·ï\u001cÞ\t\u0088\tl\u001a4Á6+ô\bÎAÇ\u009dO\u0003\u0096O\u0004¸{ý\u0000\u000b\t¦7m_à;9\fNª\u0005\u001d¨Å\u0017\u0010\u0006\u0082$@Ö\u007fu\u0003\u001a\u00960\u0006\u0080Ùi\u001e\u0090\u0003\u0007ã\u0004%¡\u001dð\u0005\u000f\u0010\u009a}^éÍÌ\u0098ºèS£ :³\u0004}\u0086x=\u0006TrìR5#$\t}åÿ\u000fv\u001bÝo\u0004\u001f\u009fäxÈ00±f\u0088¬æ3=R~\n_ÑÊ}7\u001a\u0093u>\u0007^A´·iw\u0019\u0004\u007f9dy\u0007¸²Ù\u0094\f\u009cy\u0002\u000fy\u0006CBÊ¸$H\u0005\u001c?Þ\r\u0001\u0005Ä@å\n\f\nö÷\u0002(5«]\u0081Èí\u0006ëÆ,\u008d$\u0081\u0004\u0083#©1\u0007KD\u0083\u001b¸|±\tþ\u0097ääõ\u0086\u009d>w\u00038\u001e¥\u00065Ë?ýdD\u0006hX)\u0012¿\u0082\rÖSõòP\u0004EFÃeX\u0091ø\n¸eÑ\u009d\u0082ùmQ\u000eÒ\u0007\u0007÷þKhÙr\u0007½A©\u009d\u0082\u0003/\u00067Ú\u009bYÃ\u0084\t °]-\u0012'ò÷l\bú[eZ\u0014â\u0005N\u0007ç?¶ô\u001e\u001fb";
      int var10 = "@éÆ®\u0010Ê¤\u0004ÁÜ\u00ad\u0002\u0006\\º¢\u0084\u009c×\fêÄK!ÐiÊ\u001b6ky^\u0006\u008a¸\u0013\u0015Ê\r\t\u0093ÉQ¬Xj;·Á\u00068;.´\rÑ\u0006Ô\u0091´g¸Ü\u0005z\u0019[°<\r\u0086ûyT\u0098Zj\u0011£«\rÁ\"\u0006Ñ\u007fg\u00056±\u0006\u008a\u008c(´¸V\u0003ã\u001e6\u0007\u0088r¸J£6\u007f\u0007\u0083\u000f:ò\u008fßP\n\u009bJl×LpY\u001eC=\u0005\u008b·.]O\u0005Mx¹]@\u0006(\u0013ï\rÑ\u0091,\u00816rÚæ2\u001aÿ\u0086´ê\u0089ðà\u008flÖ½\u001b+ñækÌ\u0096ªï\u0005¶/@ðS\u00173\u0014ÊBZ\u0094\u008bêm\u0082\u0007-Ó©Ô\u008e#5\nN\u00146\u008fPË(\u0081\u0081{\u0005ï²Tc3\rÁÅ0\u0012,uËâxGQæ&\u0006@ò\u0002\u000bnQ\u000bõ|¨6¬\u008bELÎâK\rV3Ñ\u007fÒ.\u008eÅ\u001bRð\u0082\u0001\u0002å]\r':\u0019¬\u001f¿yi. \u009b\u001a\u007f\u0007ßnRÉþFÔ0\u0096\u008d\u0086ª¾ð\u0013Î°è\u0083lý´Ii¬;£`ë\u001b·`\"\\å\u0099¿ði¬U¯ýk\u0092µ¦\u0007P]çI\u0010Ü\fs\u000eµ7ïÇD<.&q¢\u0018\u008eA<\u000bÕ%á©\b3ÌGº\u0013S\u0013ú!é\u009b\u0080¼\u001az°£\u0091?»°\u0010h,Æ\u0006\u0006¸þF\u008aia\u0007»ä]d¸\u0085w\u0003IH\u00ad\bÇ\u008f\u0090Ð´±.l\råÃ\u0015S\u0015ºÛ\r\u0095(Ë±ú\n¨½ÿ$7\u009bl\\Ãè\u0005Y6MÄ\u0001\u0005ö¨w W\n(/\u001a{\u0082å\u0080¬xk\u0003kÿ\u0001\u0003É\nQ\u0005\u008b8j\u0013è\u0004MøÚ\u0091\u000bÖ\u008a'ºØ}\u008111ºg\u00058iX\u0086\u0081\u0005\u007f-s6A\t\u000b\u0086.\u008f\u0095\u008dã\u009bÒ\tF\u008có\u0087\u0017êÁ³ü\u000b0R`H¤ø\u0002_Ý!\u0086\u0003&T\n\nâ2û\t\u001cI\u0088Æ®j\u0005ä¢\u009c\r\u00ad\u0005\u001aqs½9\u0005pËÆ'Þ\u0004Í\u0083kD\u0006¢üB&ñ\u0089\u0003(\u0007m\töJµ\u0090Î\bÒîå1\rä¸\u0083î|#âÊ\u0003]½Ôî\u0083\u0019¶}\u008fà»d©L+Yo\u008c1\u0002\u0084© B¢\u0015§\u008adCð8<ÍJM\u0015eA\b\u008ab´¹éÌ´\u009e\n\u0088\u0013\u0007ÛY6ûü\u001e\u0019\u000b¿e\u0091®\u009a$ÖÃ;Eø\u0006¤6ÖÄr7\u000eð\u001fÝv\u008d\u0006\u0006Ú\u001e÷ÃÊÄÿ\u0012¸\u009cJy\u0093`\u0082I)Sf>}t¾à:\u0084\u0006\u0017uô\u0017'¯\u0003\u008aYn\u0003ä\u0085ð\u0003\u009d5ß\rÉ}\"¶¬\u0017Aââ¶Ï\u001eæ\u0003 ª¦\u0006Ë\u0001Öµ´@\nyº9î\u009e\u0090\u0003(\u0001\u0083\fæÌ\u0081sê!ºx\u0091\u0004ué\u0006\u0099û?Ñ\\\u0083\u0004ø\u001evS\u0005û'=\u000e\u0084\u000bùÂ)á\u009cqC\u000b\u0003\bK\u0007ZèÒ\u0099ÙÈµ\u0005~Ð>§7\u0005Ìb\u0093\u009fT\u0005\rQs\u001e\u009b\u0005:zM\u009c\u008f\u0004f:\u001bª\u0004.\u0084®Ï\u0004Ò±6~\u0006\u0016_(ýÄÀ\u0004½\fßÉ\u0004l+Q³\u0004F$]\u001d\u0004\u0096Q\u000eü\u0007×\u007fÂ _ke\u0004f6 \u008e\u0004\u0094ãú4\u0003>æó\u0003õj\u0099\u000bG]þ\u0012f\u000f\u001cÜåð.+ðAI¦bH\u001a\u009dOQ\u0011¿gÕ\u0090N8µ\u0016 ³&\u00ad]\u0014l§Àë#SB¾\t\u008a\u0098{H_B\f\u0011`\u0014}\u0084Á\u008aü¿ýh,ç\u00164Ý~\u008f©ã±AÍ\u0007½~îîd\u0019*\u0003pºi\n»\u0006¹Sÿu\n¡¿S>gK\b\nÛ\u0082\u0097\u00162ç\u0090\u0007«[-g\u0001\u0003\u0013Õ4cÞBý\u009cáÄjùwGåEû9\u000f\u0000ÀÐ¥¦pz¤HI\u001f5ª\u0085ýàk·Réx\u0012{ÿp\f:\u0001X¾Ê]\u0089¼^\u009ftÀ\u0006è\u007f% £k\u0007\u0001JÞ\\ÓÖ6\u0005â4Ú)<\u000e¾\u001f0v0\u0006ÎÚ\u0097÷òÊâÿ\u0004\u000b\u0090êL\u00057\u001c*\u000b\u0004)7¼\u009e \u007f\u0005¿oj-\u001axU\u0013ãAÔxN¤ö\u008bâ^ô>ë\u008dbubá\u00986BjðõÃd»\u0005+\u008f/LÙ\u0003A÷O\t6ÈÄïøh\u007f¼_\rì%Iú-\u0003A+«æ\u0097aí\u0004\u0001wÝ»\u0006Ýli¹\u008b\u0010\u0006¼ÕÕ¦\u0012½\u0011\u0019Ëç)B¬\u001e\u008a\u0086y\r{\f¾\u0010§v\b\u001e\u0082\u0006\u001f\u001a\u008d¸\u009b\b\u008c\u009e\u008eM\u0010#Òh\u0006»\u0014\u001d\u001b\u00971%ó÷*å!\u0017·ºú×¶\u000f¿\u00ad6¹\u009aø¾½òÅY3×¼9)-áIl\u001a\n\fÐî\u0004\u000bf\u0012B\u0005m·ï\u001cÞ\t\u0088\tl\u001a4Á6+ô\bÎAÇ\u009dO\u0003\u0096O\u0004¸{ý\u0000\u000b\t¦7m_à;9\fNª\u0005\u001d¨Å\u0017\u0010\u0006\u0082$@Ö\u007fu\u0003\u001a\u00960\u0006\u0080Ùi\u001e\u0090\u0003\u0007ã\u0004%¡\u001dð\u0005\u000f\u0010\u009a}^éÍÌ\u0098ºèS£ :³\u0004}\u0086x=\u0006TrìR5#$\t}åÿ\u000fv\u001bÝo\u0004\u001f\u009fäxÈ00±f\u0088¬æ3=R~\n_ÑÊ}7\u001a\u0093u>\u0007^A´·iw\u0019\u0004\u007f9dy\u0007¸²Ù\u0094\f\u009cy\u0002\u000fy\u0006CBÊ¸$H\u0005\u001c?Þ\r\u0001\u0005Ä@å\n\f\nö÷\u0002(5«]\u0081Èí\u0006ëÆ,\u008d$\u0081\u0004\u0083#©1\u0007KD\u0083\u001b¸|±\tþ\u0097ääõ\u0086\u009d>w\u00038\u001e¥\u00065Ë?ýdD\u0006hX)\u0012¿\u0082\rÖSõòP\u0004EFÃeX\u0091ø\n¸eÑ\u009d\u0082ùmQ\u000eÒ\u0007\u0007÷þKhÙr\u0007½A©\u009d\u0082\u0003/\u00067Ú\u009bYÃ\u0084\t °]-\u0012'ò÷l\bú[eZ\u0014â\u0005N\u0007ç?¶ô\u001e\u001fb"
         .length();
      char var7 = 7;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var43;
            label65: {
               char[] var26 = var10000.toCharArray();
               int var10003 = var26.length;
               int var12 = 0;
               var43 = var26;
               int _vf_len_1 = var10003;
               char[] var54;
               int var10004;
               if (var10003 <= 1) {
                  var54 = var26;
                  var10004 = var12;
               } else {
                  var43 = var26;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var54 = var26;
                  var10004 = var12;
               }

               while (true) {
                  var54[var10004] = (char)(var54[var10004] ^ switch (var12 % 7) {
                     case 0 -> 113;
                     case 1 -> 108;
                     case 2 -> 76;
                     case 3 -> 52;
                     case 4 -> 24;
                     case 5 -> 102;
                     default -> 31;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var54 = var43;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var54 = var43;
                     var10004 = var12;
                  }
               }
            }

            String var61 = new String(var43).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var61;
                  if ((var17 += var7) >= var10) {
                     ab = var11;
                     bb = new String[167];
                     long[] var4 = new long[59];
                     int var1 = 0;
                     String var2 = "?éµÏòT,¸húÀ\u009f;\u0012ÒU\u0097°N/&ðN°³\u008d(\u0019Â+l\u008bw\u001a\u0013êÚo´[\u0089ðq·®]ãù¨6\u0099\u0006Ù\u0005ÛpìÓÚ\u009f\u0094e\u009fÑñS¡É¬¨ª\u0000\u0083AMcØ\u009fÉ%{¢¸ Y»bsÊ\u001d\u001c¼\u009d¨ÿè,¶ÚÓ\u001e©e\u0015y\u009d\u008dªxÜùÜÌ,\u0015Ø\u0089³Ê\u0014gT½\u0015ÎÑTµRµ\u009eÛ#D×~_ìà,\u0090\u00990\u0005\"EnîKÆA'4¨è\u0019\u0089\u0084R\u0011Gîx\u0001&\u009a\u0012á?/->\t£sá$\u00adÇ4-h\u008c4ó\u008b\u0080\u0007\u009bË\u001cÕ8\u0098e\u0006æ\u0004õ1\u001a$B\u0017\"Gik\u0090\u008a\u0093©R\u001a#q\u0086)\u0083ÀyG\u008e}n,¼\u0001®\u000f»ù°Á\u0017\u001e5\u0001äß´úm6\fÌÈ\\ÐdÒÝ%=#û-=^l¯ìoUr.r\u000bJÝÇ\u0093¥¿QÕô¸\u0082øuw/\u0003å2ãs\u009a\u0012~\u00968¸kç!;7)\n\u0013\u008e©®\r\u0097àv24\u001a{mbÖìdª¥\u001dP\u0096Å\u0010C\u001fÎ§ øO`\u0080Ð^iM\u0005Â\u0003\u000e¤\u001c×õ\bá®b§pCÚ\u008eUÝ]ÃSc²û\u0099]Gø³¸{N\u0014cÈ[\u001cMv\u0084NOØò\u0085³eR/\u008c\u0019\nÊS\u009a1\"G\u0013\u0085·`óîÁ.éê\u0096,Aª\u0089\\WüI¦PÎ\u0003V\u008e«^\u009aè\u009fR²'\u008c\u001a\u0081Á\nöÕÓ+ì\u0081´\u0097\u0089\u0012fóN-¸$¡YiÇ3";
                     int var3 = "?éµÏòT,¸húÀ\u009f;\u0012ÒU\u0097°N/&ðN°³\u008d(\u0019Â+l\u008bw\u001a\u0013êÚo´[\u0089ðq·®]ãù¨6\u0099\u0006Ù\u0005ÛpìÓÚ\u009f\u0094e\u009fÑñS¡É¬¨ª\u0000\u0083AMcØ\u009fÉ%{¢¸ Y»bsÊ\u001d\u001c¼\u009d¨ÿè,¶ÚÓ\u001e©e\u0015y\u009d\u008dªxÜùÜÌ,\u0015Ø\u0089³Ê\u0014gT½\u0015ÎÑTµRµ\u009eÛ#D×~_ìà,\u0090\u00990\u0005\"EnîKÆA'4¨è\u0019\u0089\u0084R\u0011Gîx\u0001&\u009a\u0012á?/->\t£sá$\u00adÇ4-h\u008c4ó\u008b\u0080\u0007\u009bË\u001cÕ8\u0098e\u0006æ\u0004õ1\u001a$B\u0017\"Gik\u0090\u008a\u0093©R\u001a#q\u0086)\u0083ÀyG\u008e}n,¼\u0001®\u000f»ù°Á\u0017\u001e5\u0001äß´úm6\fÌÈ\\ÐdÒÝ%=#û-=^l¯ìoUr.r\u000bJÝÇ\u0093¥¿QÕô¸\u0082øuw/\u0003å2ãs\u009a\u0012~\u00968¸kç!;7)\n\u0013\u008e©®\r\u0097àv24\u001a{mbÖìdª¥\u001dP\u0096Å\u0010C\u001fÎ§ øO`\u0080Ð^iM\u0005Â\u0003\u000e¤\u001c×õ\bá®b§pCÚ\u008eUÝ]ÃSc²û\u0099]Gø³¸{N\u0014cÈ[\u001cMv\u0084NOØò\u0085³eR/\u008c\u0019\nÊS\u009a1\"G\u0013\u0085·`óîÁ.éê\u0096,Aª\u0089\\WüI¦PÎ\u0003V\u008e«^\u009aè\u009fR²'\u008c\u001a\u0081Á\nöÕÓ+ì\u0081´\u0097\u0089\u0012fóN-¸$¡YiÇ3"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var33 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var33, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var33 = var1++;
                        long var49 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var62 = -1;

                        while (true) {
                           long var65 = var49 ^ var13;
                           switch (var62) {
                              case 0:
                                 var19[var33] = var65;
                                 if (var0 >= var3) {
                                    cb = var4;
                                    db = new Integer[59];
                                    short var20 = 4160;
                                    o = -7670328;
                                    short var21 = 11122;
                                    i = -11654;
                                    short var22 = 9284;
                                    rD = -30116;
                                    short var23 = 28722;
                                    k = -41852;
                                    V = dev.purxiy.core.asset.AssetListener_U.EMPHASIZED;
                                    g = dev.purxiy.core.asset.AssetListener_U.ACCELERATE;
                                    r_ = dev.purxiy.core.asset.AssetListener_U.bezier(0.34F, 1.45F, 0.64F, 1.0F);
                                    r5 = new class_1304[]{class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166};
                                    int var24 = 48626970 - 29683;
                                    var33 = 48626970 - 4982;
                                    int var51 = (int)var13;
                                    rW = UUID.nameUUIDFromBytes("purxiy:target-sample".getBytes(StandardCharsets.UTF_8));
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var33] = var65;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "¯´ô\u0091\rd]±\u009e®5¢p,×Û";
                                 var3 = "¯´ô\u0091\rd]±\u009e®5¢p,×Û".length();
                                 var0 = 0;
                           }

                           int var35 = var0;
                           var0 += 8;
                           var5 = var2.substring(var35, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var33 = var1++;
                           var49 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var62 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var61;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "AhK\u0004\u0081Áâ\f";
                  var10 = "AhK\u0004\u0081Áâ\f".length();
                  var7 = 3;
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -27594) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 199;
            case 1 -> 191;
            case 2 -> 60;
            case 3 -> 27;
            case 4 -> 248;
            case 5 -> 207;
            case 6 -> 204;
            case 7 -> 141;
            case 8 -> 209;
            case 9 -> 50;
            case 10 -> 56;
            case 11 -> 21;
            case 12 -> 87;
            case 13 -> 39;
            case 14 -> 46;
            case 15 -> 115;
            case 16 -> 5;
            case 17 -> 62;
            case 18 -> 249;
            case 19 -> 82;
            case 20 -> 177;
            case 21 -> 145;
            case 22 -> 70;
            case 23 -> 184;
            case 24 -> 6;
            case 25 -> 48;
            case 26 -> 173;
            case 27 -> 255;
            case 28 -> 196;
            case 29 -> 181;
            case 30 -> 192;
            case 31 -> 120;
            case 32 -> 124;
            case 33 -> 93;
            case 34 -> 1;
            case 35 -> 128;
            case 36 -> 113;
            case 37 -> 10;
            case 38 -> 135;
            case 39 -> 37;
            case 40 -> 205;
            case 41 -> 81;
            case 42 -> 235;
            case 43 -> 35;
            case 44 -> 4;
            case 45 -> 194;
            case 46 -> 15;
            case 47 -> 158;
            case 48 -> 121;
            case 49 -> 188;
            case 50 -> 152;
            case 51 -> 202;
            case 52 -> 165;
            case 53 -> 146;
            case 54 -> 254;
            case 55 -> 183;
            case 56 -> 18;
            case 57 -> 94;
            case 58 -> 250;
            case 59 -> 215;
            case 60 -> 253;
            case 61 -> 77;
            case 62 -> 134;
            case 63 -> 98;
            case 64 -> 24;
            case 65 -> 49;
            case 66 -> 185;
            case 67 -> 213;
            case 68 -> 63;
            case 69 -> 198;
            case 70 -> 201;
            case 71 -> 219;
            case 72 -> 79;
            case 73 -> 171;
            case 74 -> 221;
            case 75 -> 214;
            case 76 -> 14;
            case 77 -> 162;
            case 78 -> 96;
            case 79 -> 85;
            case 80 -> 136;
            case 81 -> 19;
            case 82 -> 0;
            case 83 -> 168;
            case 84 -> 42;
            case 85 -> 7;
            case 86 -> 53;
            case 87 -> 126;
            case 88 -> 100;
            case 89 -> 107;
            case 90 -> 239;
            case 91 -> 244;
            case 92 -> 212;
            case 93 -> 172;
            case 94 -> 147;
            case 95 -> 159;
            case 96 -> 20;
            case 97 -> 218;
            case 98 -> 231;
            case 99 -> 59;
            case 100 -> 210;
            case 101 -> 190;
            case 102 -> 161;
            case 103 -> 208;
            case 104 -> 72;
            case 105 -> 75;
            case 106 -> 163;
            case 107 -> 237;
            case 108 -> 144;
            case 109 -> 252;
            case 110 -> 217;
            case 111 -> 246;
            case 112 -> 92;
            case 113 -> 114;
            case 114 -> 23;
            case 115 -> 51;
            case 116 -> 89;
            case 117 -> 106;
            case 118 -> 220;
            case 119 -> 31;
            case 120 -> 153;
            case 121 -> 55;
            case 122 -> 29;
            case 123 -> 206;
            case 124 -> 166;
            case 125 -> 203;
            case 126 -> 241;
            case 127 -> 105;
            case 128 -> 232;
            case 129 -> 140;
            case 130 -> 236;
            case 131 -> 33;
            case 132 -> 167;
            case 133 -> 67;
            case 134 -> 64;
            case 135 -> 69;
            case 136 -> 12;
            case 137 -> 102;
            case 138 -> 54;
            case 139 -> 25;
            case 140 -> 108;
            case 141 -> 22;
            case 142 -> 187;
            case 143 -> 133;
            case 144 -> 73;
            case 145 -> 175;
            case 146 -> 112;
            case 147 -> 251;
            case 148 -> 182;
            case 149 -> 99;
            case 150 -> 97;
            case 151 -> 143;
            case 152 -> 110;
            case 153 -> 197;
            case 154 -> 66;
            case 155 -> 130;
            case 156 -> 195;
            case 157 -> 36;
            case 158 -> 109;
            case 159 -> 123;
            case 160 -> 125;
            case 161 -> 131;
            case 162 -> 122;
            case 163 -> 180;
            case 164 -> 95;
            case 165 -> 8;
            case 166 -> 234;
            case 167 -> 157;
            case 168 -> 76;
            case 169 -> 88;
            case 170 -> 227;
            case 171 -> 32;
            case 172 -> 242;
            case 173 -> 80;
            case 174 -> 2;
            case 175 -> 189;
            case 176 -> 129;
            case 177 -> 119;
            case 178 -> 111;
            case 179 -> 47;
            case 180 -> 229;
            case 181 -> 247;
            case 182 -> 86;
            case 183 -> 238;
            case 184 -> 40;
            case 185 -> 26;
            case 186 -> 243;
            case 187 -> 151;
            case 188 -> 30;
            case 189 -> 200;
            case 190 -> 193;
            case 191 -> 132;
            case 192 -> 142;
            case 193 -> 41;
            case 194 -> 245;
            case 195 -> 228;
            case 196 -> 156;
            case 197 -> 78;
            case 198 -> 103;
            case 199 -> 68;
            case 200 -> 101;
            case 201 -> 139;
            case 202 -> 222;
            case 203 -> 43;
            case 204 -> 118;
            case 205 -> 104;
            case 206 -> 240;
            case 207 -> 3;
            case 208 -> 61;
            case 209 -> 34;
            case 210 -> 44;
            case 211 -> 116;
            case 212 -> 137;
            case 213 -> 58;
            case 214 -> 149;
            case 215 -> 127;
            case 216 -> 178;
            case 217 -> 179;
            case 218 -> 150;
            case 219 -> 225;
            case 220 -> 224;
            case 221 -> 28;
            case 222 -> 226;
            case 223 -> 169;
            case 224 -> 84;
            case 225 -> 45;
            case 226 -> 83;
            case 227 -> 148;
            case 228 -> 16;
            case 229 -> 216;
            case 230 -> 154;
            case 231 -> 90;
            case 232 -> 91;
            case 233 -> 71;
            case 234 -> 230;
            case 235 -> 13;
            case 236 -> 38;
            case 237 -> 211;
            case 238 -> 52;
            case 239 -> 174;
            case 240 -> 74;
            case 241 -> 11;
            case 242 -> 233;
            case 243 -> 117;
            case 244 -> 176;
            case 245 -> 160;
            case 246 -> 65;
            case 247 -> 57;
            case 248 -> 223;
            case 249 -> 17;
            case 250 -> 138;
            case 251 -> 9;
            case 252 -> 155;
            case 253 -> 186;
            case 254 -> 164;
            default -> 170;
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

         bb[var3] = new String(var4).intern();
      }

      return bb[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16205;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static record Inner_f(float J, float A, float y) {
      public float amount() {
         return this.J;
      }

      public float bornAt() {
         return this.A;
      }

      public float x() {
         return this.y;
      }
   }

   private static final class Inner_g {
      String r = "";
      String V = "";
      String l = "";
      int u;
      int e;
      int B;
      float Q;
      float Z;
      float b;
      float S = -1.0F;
      @Nullable
      List<class_6880<class_1291>> Y;

      TargetHud.Inner_g set(String var1, String var2, String var3, int var4, int var5) {
         this.r = var1;
         this.V = var2;
         this.l = var3;
         this.u = var4;
         this.e = var5;
         this.B = var5;
         this.Q = 0.0F;
         this.Z = 0.0F;
         this.b = 0.0F;
         this.S = -1.0F;
         this.Y = null;
         return this;
      }
   }

   private static final class Inner_o {
      @Nullable
      final class_1309 ek;
      final boolean k;
      final UUID q;
      float V;
      float eM;
      float A;
      boolean a;
      String ex;
      @Nullable
      class_2960 e1;
      String eL;
      String J;
      boolean eb;
      float E;
      float e;
      float o;
      float e5;
      float w;
      float U;
      float S;
      boolean u;
      boolean eC;
      boolean i;
      boolean D;
      boolean eV;
      final class_1799[] en;
      int c;
      class_1799 em;
      final List<class_6880<class_1291>> e6;
      int l;
      int eO;
      int Y;
      int L;
      int Z;
      int eh;
      int F;
      int d;
      int eA;
      int ep;
      int W;
      int R;
      float e9;
      float P;
      float G;
      float g;
      float s;
      final float[] e2;
      final dev.purxiy.core.asset.AssetHelper_O h;
      final dev.purxiy.core.asset.AssetHelper_O N;
      final dev.purxiy.core.asset.AssetHelper_O m;
      final dev.purxiy.core.asset.AssetHelper_O eq;
      final dev.purxiy.core.asset.AssetHelper_O O;
      final dev.purxiy.core.asset.AssetHelper_O ed;
      float eU;
      float C;
      float H;
      float ef;
      float v;
      float M;
      float K;
      float z;
      float B;
      float t;
      float b;
      float I;
      float p;
      int eo;
      float ea;
      float r;
      float j;
      double Q;
      double x;
      double eT;
      float f;
      float n;
      boolean X;
      final List<TargetHud.Inner_f> y;
      final List<TargetHud.Inner_s> T;
      private static final String[] ab;
      private static final String[] bb;

      Inner_o(@Nullable class_1309 var1, float var2) {
         super();

         long var3 = 36678195697177L;

         this.a = true;
         this.ex = "";
         int var10001 = 824954580 + (char)-11023;
         int var10002 = 824954580 + (char)-12373;
         int var10003 = (int)var3;
         this.eL = "user";
         var10001 = 824954580 + (char)-11024;
         var10002 = -824954580 + -((char)-13622);
         var10003 = (int)var3;
         this.J = "PLAYER";
         this.e = 20.0F;
         this.en = new class_1799[]{class_1799.field_8037, class_1799.field_8037, class_1799.field_8037, class_1799.field_8037};
         this.em = class_1799.field_8037;
         this.e6 = new ArrayList<>();
         this.e9 = -1000.0F;
         this.P = -1000.0F;
         this.G = -1000.0F;
         this.g = -1000.0F;
         this.s = -1000.0F;
         this.e2 = new float[]{-1000.0F, -1000.0F, -1000.0F, -1000.0F};
         this.h = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 170.0F, 26.0F);
         this.N = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 170.0F, 26.0F);
         this.m = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 320.0F, 14.0F);
         this.eq = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 320.0F, 14.0F);
         this.O = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
         this.ed = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
         this.C = -1000.0F;
         this.H = Float.NaN;
         this.ef = -1000.0F;
         this.v = -1000.0F;
         this.M = -1000.0F;
         this.z = -1000.0F;
         this.B = -1000.0F;
         this.t = -1000.0F;
         this.b = -1000.0F;
         this.I = -1000.0F;
         this.p = -1000.0F;
         this.ea = 71.0F;
         this.y = new ArrayList<>();
         this.T = new ArrayList<>();
         this.ek = var1;
         this.k = var1 == null;
         this.q = var1 == null ? TargetHud.rW : var1.method_5667();
         this.V = var2;
      }
      static {
         _vf_static: {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "½\b\u0012ß\u0006`¼\fº\u0006Ú";
         int var4 = "½\b\u0012ß\u0006`¼\fº\u0006Ú".length();
         char var1 = 4;
         int var0 = -1;

         while (true) {
            char[] var16;
            label38: {
               char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var16 = var10001;
               int var10 = var10003;
               char[] var23;
               int var10004;
               if (var10003 <= 1) {
                  var23 = var10001;
                  var10004 = var6;
               } else {
                  var16 = var10001;
                  var10 = var10003;
                  if (var10003 <= var6) {
                     break label38;
                  }

                  var23 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                     case 0 -> 42;
                     case 1 -> 63;
                     case 2 -> 94;
                     case 3 -> 86;
                     case 4 -> 96;
                     case 5 -> 103;
                     default -> 19;
                  });
                  var6++;
                  if (var10 == 0) {
                     var10004 = var10;
                     var23 = var16;
                  } else {
                     if (var10 <= var6) {
                        break;
                     }

                     var23 = var16;
                     var10004 = var6;
                  }
               }
            }

            String var30 = new String(var16).intern();
            byte var14 = -1;
            var5[var3++] = var30;
            if ((var0 += var1) >= var4) {
               ab = var5;
               bb = new String[2];
               break _vf_static;
            }

            var1 = var2.charAt(var0);
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ -2596) & 65535;
         if (bb[var3] == null) {
            char[] var4 = ab[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 254;
               case 1 -> 168;
               case 2 -> 149;
               case 3 -> 250;
               case 4 -> 70;
               case 5 -> 131;
               case 6 -> 38;
               case 7 -> 23;
               case 8 -> 59;
               case 9 -> 246;
               case 10 -> 217;
               case 11 -> 219;
               case 12 -> 182;
               case 13 -> 204;
               case 14 -> 108;
               case 15 -> 161;
               case 16 -> 82;
               case 17 -> 48;
               case 18 -> 116;
               case 19 -> 113;
               case 20 -> 33;
               case 21 -> 189;
               case 22 -> 102;
               case 23 -> 26;
               case 24 -> 252;
               case 25 -> 152;
               case 26 -> 147;
               case 27 -> 144;
               case 28 -> 34;
               case 29 -> 232;
               case 30 -> 65;
               case 31 -> 84;
               case 32 -> 74;
               case 33 -> 215;
               case 34 -> 5;
               case 35 -> 8;
               case 36 -> 181;
               case 37 -> 60;
               case 38 -> 169;
               case 39 -> 66;
               case 40 -> 57;
               case 41 -> 197;
               case 42 -> 145;
               case 43 -> 41;
               case 44 -> 31;
               case 45 -> 239;
               case 46 -> 46;
               case 47 -> 212;
               case 48 -> 52;
               case 49 -> 218;
               case 50 -> 81;
               case 51 -> 13;
               case 52 -> 202;
               case 53 -> 40;
               case 54 -> 2;
               case 55 -> 122;
               case 56 -> 203;
               case 57 -> 177;
               case 58 -> 244;
               case 59 -> 104;
               case 60 -> 245;
               case 61 -> 4;
               case 62 -> 175;
               case 63 -> 206;
               case 64 -> 226;
               case 65 -> 143;
               case 66 -> 45;
               case 67 -> 109;
               case 68 -> 56;
               case 69 -> 101;
               case 70 -> 243;
               case 71 -> 118;
               case 72 -> 88;
               case 73 -> 1;
               case 74 -> 97;
               case 75 -> 123;
               case 76 -> 105;
               case 77 -> 67;
               case 78 -> 19;
               case 79 -> 98;
               case 80 -> 141;
               case 81 -> 77;
               case 82 -> 210;
               case 83 -> 58;
               case 84 -> 15;
               case 85 -> 176;
               case 86 -> 47;
               case 87 -> 83;
               case 88 -> 233;
               case 89 -> 119;
               case 90 -> 73;
               case 91 -> 7;
               case 92 -> 187;
               case 93 -> 72;
               case 94 -> 39;
               case 95 -> 69;
               case 96 -> 91;
               case 97 -> 28;
               case 98 -> 14;
               case 99 -> 92;
               case 100 -> 64;
               case 101 -> 148;
               case 102 -> 68;
               case 103 -> 216;
               case 104 -> 163;
               case 105 -> 201;
               case 106 -> 138;
               case 107 -> 85;
               case 108 -> 162;
               case 109 -> 44;
               case 110 -> 247;
               case 111 -> 190;
               case 112 -> 6;
               case 113 -> 193;
               case 114 -> 172;
               case 115 -> 79;
               case 116 -> 140;
               case 117 -> 240;
               case 118 -> 150;
               case 119 -> 61;
               case 120 -> 224;
               case 121 -> 222;
               case 122 -> 86;
               case 123 -> 251;
               case 124 -> 35;
               case 125 -> 53;
               case 126 -> 127;
               case 127 -> 12;
               case 128 -> 121;
               case 129 -> 43;
               case 130 -> 22;
               case 131 -> 75;
               case 132 -> 235;
               case 133 -> 27;
               case 134 -> 55;
               case 135 -> 96;
               case 136 -> 186;
               case 137 -> 10;
               case 138 -> 183;
               case 139 -> 17;
               case 140 -> 18;
               case 141 -> 107;
               case 142 -> 160;
               case 143 -> 117;
               case 144 -> 62;
               case 145 -> 159;
               case 146 -> 87;
               case 147 -> 209;
               case 148 -> 11;
               case 149 -> 237;
               case 150 -> 173;
               case 151 -> 132;
               case 152 -> 50;
               case 153 -> 221;
               case 154 -> 120;
               case 155 -> 153;
               case 156 -> 207;
               case 157 -> 37;
               case 158 -> 20;
               case 159 -> 129;
               case 160 -> 255;
               case 161 -> 253;
               case 162 -> 139;
               case 163 -> 126;
               case 164 -> 51;
               case 165 -> 134;
               case 166 -> 24;
               case 167 -> 93;
               case 168 -> 194;
               case 169 -> 155;
               case 170 -> 142;
               case 171 -> 165;
               case 172 -> 156;
               case 173 -> 25;
               case 174 -> 230;
               case 175 -> 199;
               case 176 -> 29;
               case 177 -> 136;
               case 178 -> 184;
               case 179 -> 63;
               case 180 -> 49;
               case 181 -> 128;
               case 182 -> 3;
               case 183 -> 0;
               case 184 -> 200;
               case 185 -> 179;
               case 186 -> 30;
               case 187 -> 151;
               case 188 -> 248;
               case 189 -> 167;
               case 190 -> 133;
               case 191 -> 196;
               case 192 -> 146;
               case 193 -> 166;
               case 194 -> 106;
               case 195 -> 191;
               case 196 -> 71;
               case 197 -> 229;
               case 198 -> 198;
               case 199 -> 54;
               case 200 -> 158;
               case 201 -> 238;
               case 202 -> 90;
               case 203 -> 125;
               case 204 -> 227;
               case 205 -> 178;
               case 206 -> 130;
               case 207 -> 234;
               case 208 -> 103;
               case 209 -> 9;
               case 210 -> 111;
               case 211 -> 242;
               case 212 -> 170;
               case 213 -> 213;
               case 214 -> 110;
               case 215 -> 80;
               case 216 -> 99;
               case 217 -> 236;
               case 218 -> 36;
               case 219 -> 241;
               case 220 -> 228;
               case 221 -> 249;
               case 222 -> 205;
               case 223 -> 115;
               case 224 -> 21;
               case 225 -> 188;
               case 226 -> 220;
               case 227 -> 171;
               case 228 -> 135;
               case 229 -> 211;
               case 230 -> 89;
               case 231 -> 42;
               case 232 -> 208;
               case 233 -> 100;
               case 234 -> 185;
               case 235 -> 231;
               case 236 -> 76;
               case 237 -> 94;
               case 238 -> 214;
               case 239 -> 195;
               case 240 -> 174;
               case 241 -> 225;
               case 242 -> 32;
               case 243 -> 16;
               case 244 -> 180;
               case 245 -> 124;
               case 246 -> 223;
               case 247 -> 112;
               case 248 -> 114;
               case 249 -> 95;
               case 250 -> 78;
               case 251 -> 192;
               case 252 -> 164;
               case 253 -> 137;
               case 254 -> 154;
               default -> 157;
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

            bb[var3] = new String(var4).intern();
         }

         return bb[var3];
      }
   }

   private static record Inner_s(float b, float n, float f, float a, float l, float R, int k, float F) {
      public float x() {
         return this.b;
      }

      public float y() {
         return this.n;
      }

      public float vx() {
         return this.f;
      }

      public float vy() {
         return this.a;
      }

      public float bornAt() {
         return this.l;
      }

      public float life() {
         return this.R;
      }

      public int color() {
         return this.k;
      }

      public float size() {
         return this.F;
      }
   }
}
