package dev.purxiy.features.knife;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class KnifeInspect {
   private static final float J = 272.0F;
   private static final float U = 26.0F;
   private static final float Z = 6.0F;
   private static final float sy = 288.0F;
   private static final float x = 12.0F;
   private static final float sm = 18.0F;
   private static final float w = 92.0F;
   private static final float V = 15.0F;
   private static final float N = 22.0F;
   private static final float sq = 126.0F;
   private static final float I = 16.0F;
   private static final float sS = 240.0F;
   private static final float sD = 256.0F;
   private static final float O = 316.0F;
   private static final int e;
   private static final int S;
   public static final float sF;
   private static final int j;
   private static final String[] sp;
   private static final String[] A;
   private static final String[] m;
   private static final String[] s4;
   private static final String[] C;
   private static final int[][] B;
   private static final Matrix4f a;
   private static final String[][] si;
   private final KnifeModule b;
   private static final int d;
   private static final int f;
   private final dev.purxiy.core.asset.AssetHelper_O[] z = new dev.purxiy.core.asset.AssetHelper_O[46 + dev.purxiy.features.knife.KnifeISO88591.B.length];
   private final dev.purxiy.core.asset.AssetHelper_O sQ = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
   private final dev.purxiy.features.knife.KnifeHelper_V[] E = new dev.purxiy.features.knife.KnifeHelper_V[5];
   private final dev.purxiy.features.knife.KnifeHelper_V[] sV = new dev.purxiy.features.knife.KnifeHelper_V[dev.purxiy.features.knife.KnifeISO88591.B.length];
   private final String[] y = new String[5];
   private final String[] u = new String[dev.purxiy.features.knife.KnifeISO88591.B.length];
   private float T;
   private float L;
   private float h;
   private float k = -0.42F;
   private float n;
   private float Y;
   private float R;
   private float W;
   private float M = Float.NaN;
   private int F = 2;
   private int c = 2;
   private float o = -1.0F;
   private float r;
   private float se;
   @Nullable
   private Object v;
   private boolean D;
   private boolean i;
   private int q;
   private int t;
   private int sG;
   private int p;
   private int s;
   @Nullable
   private dev.purxiy.features.knife.KnifeHelper_V Q;
   private String sx;
   private final List<KnifeInspect.Inner_v> g;
   private int P;
   private final float[] sb;
   private final float[] l;
   private final float[] X;
   private final int[] K;
   private int sL;
   private final KnifeDraw2.Inner_w sz;
   private final KnifeDraw2.Inner_w G;
   private final KnifeISO885912 sC;
   private final KnifeISO885912 H;
   private static final String[] ab;
   private static final String[] bb;
   private static final long[] cb;
   private static final Integer[] db;

   public KnifeInspect(KnifeModule var1) {
      this.r = sF - 316.0F - 14.0F;
      this.se = sF;
      this.q = -1;
      this.sG = -1;
      this.p = -1;
      this.s = -1;
      this.sx = "";
      this.g = new ArrayList<>();
      this.sb = new float[32];
      this.l = new float[32];
      this.X = new float[32];
      this.K = new int[32];
      this.sz = new KnifeDraw2.Inner_w();
      this.G = new KnifeDraw2.Inner_w();
      this.sC = new KnifeISO885912();
      this.H = new KnifeISO885912();
      this.b = var1;

      for (int var2 = 0; var2 < this.z.length; var2++) {
         this.z[var2] = dev.purxiy.core.asset.AssetHelper_O.smooth(0.0F);
      }
   }

   private int W(long var1) {
      int var4 = dev.purxiy.features.knife.KnifeISO88591.index(this.b.z.get());
      boolean var3 = false;
      int var10000 = var4;
      if (!var3) {
         var10000 = var4 >= 0 ? 5 + var4 : KnifeModels.index(this.b.U.get());
      }

      return var10000;
   }

   public void render(dev.purxiy.ui.canvas.UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      boolean var3x = false;
      long var4x = 0L;
      int var1x = 0;
      long var6 = 124393316066684L;
      long var8 = var6 ^ 123049718472815L;
      long var10 = var6 ^ 88865190803303L;
      long var12 = var6 ^ 82424011887473L;
      long var10001 = var6 ^ 27336515957931L;
      int var14 = (int)((var6 ^ 27336515957931L) >>> 32);
      int var15 = (int)((var6 ^ 27336515957931L) << 32 >>> 48);
      int var16 = (int)(var10001 << 48 >>> 48);
      long var17 = var6 ^ 103785006480936L;
      long var19 = var6 ^ 67451471092851L;
      long var21 = var6 ^ 129484849550930L;
      long var23 = var6 ^ 74544152734725L;
      long var27 = var6 ^ 110736977654179L;
      int var29 = (int)((var6 ^ 137599965391585L) >>> 56);
      long var30 = (var6 ^ 137599965391585L) << 8 >>> 8;
      long var32 = var6 ^ 132823201514655L;
      long var34 = var6 ^ 8319018803451L;
      long var36 = var6 ^ 139796496934852L;
      this.T = var2;
      this.L = var3;
      this.h = var4;
      this.D = var5 && !var1.masked();
      float var38 = Math.min(var1.dt, 0.1F);
      int var39 = this.W(var21);
      if (var39 != this.p) {
         this.p = var39;
         this.g.clear();
         if (var39 < 5) {
            dev.purxiy.features.knife.KnifeDraw2.inspects(var39).forEach(_l_var3x -> {
               long _l_var4x = (var19 ^ 17590041399622L) >>> 16;
               int var6x = (int)((var19 ^ 17590041399622L) << 48 >>> 48);
               this.g.add(new KnifeInspect.Inner_v(_l_var3x.j, X(_l_var4x, _l_var3x, (char)var6x), _l_var3x, null));
            });
            this.P = this.g.size();
            D(var39, var14, var15, var16).forEach(_l_var4x -> {
               long var5x = (long)var1x << 56 | var30 << 8 >>> 8;
               long var7 = (var5x ^ 87420735121364L) >>> 16;
               int var9 = (int)((var5x ^ 87420735121364L) << 48 >>> 48);
               this.g.add(new KnifeInspect.Inner_v(_l_var4x.j, X(var7, _l_var4x, (char)var9), _l_var4x, null));
            });
         } else {
            this.g.addAll(u(var39 - 5, var8));
            this.P = (int)this.g.stream().filter(var2x -> {
               if (var2x.z != null) {
                  int var10001x = -1902349980 + -((char)-20475);
                  if (var2x.z.o.startsWith("inspect")) {
                     return true;
                  }
               }

               return false;
            }).count();
         }

         this.y(this.h(var36));
      }

      this.R += var38;
      this.Y = Math.max(0.0F, this.Y - var38);
      this.v(var38, var23);
      if (!Float.isNaN(this.M) && !this.i) {
         this.k = this.k + (this.M - this.k) * (1.0F - (float)Math.exp((double)(-var38 * 4.5F)));
         if (Math.abs(this.M - this.k) < 0.002F) {
            this.M = Float.NaN;
         }
      }

      if (!this.i && this.Y == 0.0F && this.q < 0 && Float.isNaN(this.M)) {
         this.k += var38 * 0.16F;
      }

      dev.purxiy.gfx.GfxAlphaDepth var40 = var1.canvas;
      int var41 = var39 < 5 ? var39 : KnifeModels.index(this.b.U.get());
      KnifeInspect.Inner_n var42 = this.z(var34, var41);
      this.x(var1, var40, var39, var42, var32);
      this.z(var1, var40, var10);
      this.T(var1, var40, var39, var27);
      this.b(var1, var40, var39, var12);
      this.k(var1, var17, var40, var39);
   }

   private int h(long var1) {
      int var4 = 0;
      boolean var3 = false;

      while (true) {
         if (var4 < this.g.size()) {
            KnifeInspect.Inner_v var5 = this.g.get(var4);
            if (var3) {
               break;
            }

            KnifeInspect.Inner_v var10000 = var5;
            if (!var3) {
               if (var5.a != null) {
                  byte var6 = ((var5.a.Q.equals("draw")) ? (byte)1 : (byte)0);
                  if (var3) {
                     return var6;
                  }

                  if (var6 != 0) {
                     return var4;
                  }
               }

               var10000 = var5;
            }

            label64: {
               if (!var3) {
                  if (var10000.z == null) {
                     break label64;
                  }

                  var10000 = var5;
               }

               int var9 = ((((((-2078376990 - -((char)-8960)))))));
               int var10 = 2078376990 - (char)-7579;
               int var11 = (int)var1;
               byte var12 = ((var10000.z.o.equals("draw")) ? (byte)1 : (byte)0);
               if (var3) {
                  return var12;
               }

               if (var12 != 0) {
                  return var4;
               }
            }

            var4++;
            if (!var3) {
               continue;
            }
         }

         byte var8 = ((this.g.isEmpty()) ? (byte)1 : (byte)0);
         if (var3) {
            return var8;
         }

         if (var8 != 0) {
            return -1;
         }
         break;
      }

      return 0;
   }

   private static String X(long var0, KnifeDraw2.z var2, char var3) {
      long var4 = var0 << 16 | (long)var3 << 48 >>> 48;
      boolean var6 = false;
      int var10000 = ((var2.O) ? 1 : 0);
      if (var0 >= 0L) {
         if (!var2.O) {
            var10000 = ((var2.V) ? 1 : 0);
            if (var0 >= 1L) {
               if (!var2.V) {
                  int var10001 = 0;
                  if (var3 >= 0) {
                     if (false) {
                        return var2.Q;
                     }

                     var10001 = 675796920 - (char)-23131;
                  }

                  var10000 = ((var2.Q.equals(a(var10001, -675796920 - -((char)-23808), (int)var4))) ? 1 : 0);
                  if (var3 > 0) {
                     if (var10000 != 0) {
                        return a(675796920 - (char)-23232, -675796920 - -27532, (int)var4);
                     }

                     var10000 = 675796920 - (char)-23160;
                  }

                  return a(var10000, -675796920 - -27469, (int)var4);
               }

               var10000 = 675796920 - (char)-23114;
            }

            return a(var10000, 675796920 - (char)-29137, (int)var4);
         }

         var10000 = 675796920 - (char)-23172;
      }

      return a(var10000, 675796920 - (char)-21048, (int)var4);
   }

   private static List<KnifeInspect.Inner_v> u(int var0, long var1) {
      long var3 = var1 ^ 115858084599552L;
      KnifeClip.h var6 = dev.purxiy.features.knife.KnifeClip.sheet(q(var0, var3));
      ArrayList var7 = new ArrayList();
      boolean var5 = false;
      KnifeClip.u var8 = var6.clip("inspect");
      if (var8 != null) {
         var7.add(new KnifeInspect.Inner_v("Inspect", "eye", null, var8));
      }

      int var9 = 2;

      do {
         int var20 = (int)var1;
         if (var6.clip("inspect" + var9) == null) {
            break;
         }

         var20 = -765973080 + -((char)-12721);
         int var24 = -766104150 - -((char)-8664);
         int var26 = (int)var1;
         String var18 = "Inspect " + var9;
         var20 = -765973080 + -((char)-12752);
         var24 = 766104150 - (char)-10390;
         var26 = (int)var1;
         var7.add(new KnifeInspect.Inner_v(var18, "eye", null, var6.clip("inspect" + var9)));
         var9++;
      } while (!var5);

      String[][] var14 = si;
      int var10 = var14.length;
      int var11 = 0;

      while (var11 < var10) {
         String[] var12 = var14[var11];
         KnifeClip.u var13 = var6.clip(var12[0]);
         if (!var5) {
            if (var13 != null) {
               var7.add(new KnifeInspect.Inner_v(var13.N != null ? var13.N : var12[1], var12[2], null, var13));
            }

            var11++;
         }

         if (var5) {
            break;
         }
      }

      return var7;
   }

   private static String q(int var0, long var1) {
      String[] var10000 = new String[3];
      var10000[0] = "katana";
      var10000[1] = "greatsword";
      var10000[2] = "scythe";
      return var10000[var0];
   }

   private KnifeInspect.Inner_n z(long var1, int var3) {
      boolean var4 = false;
      if (this.sG >= 0) {
         KnifeInspect.Inner_n var10000;
         if (this.sG < m.length) {
            String var10002 = m[this.sG];
            var10000 = new KnifeInspect.Inner_n(var10002, "Original");
         } else {
            var10000 = new KnifeInspect.Inner_n(this.b.F.get(), KnifeCamos.forModel(var3).get(this.sG - m.length).name());
         }

         return var10000;
      } else {
         return new KnifeInspect.Inner_n(this.b.F.get(), this.b.camoSetting().get());
      }
   }

   private void y(int var1) {
      this.q = var1;
      this.W = 0.0F;
      this.t = 0;
      float var2 = -0.42F;
      this.M = var2 + (float) (Math.PI * 2) * (float)Math.round((double)(this.k - var2) / (Math.PI * 2));
   }

   private void v(float var1, long var2) {
      boolean var4 = false;
      if (var2 > 0L) {
         if (this.q >= 0 && this.q < this.g.size()) {
            float var12;
            float var10001;
            label70: {
               KnifeInspect.Inner_v var5;
               label78: {
                  var5 = this.g.get(this.q);
                  float var6 = this.W;
                  this.W = this.W + var1 * this.b.C.get().floatValue();
                  if (var5.a != null) {
                     List var7 = var5.a.events();

                     while (this.t < var7.size() && ((KnifeDraw2.Inner_i)var7.get(this.t)).time() <= this.W) {
                        KnifeDraw2.Inner_i var8 = (KnifeDraw2.Inner_i)var7.get(this.t++);
                        if (this.D && var8.time() >= var6 - 0.05F) {
                           KnifeSounds2.play(var8);
                        }
                     }

                     if (true) {
                        break label78;
                     }
                  }

                  KnifeInspect.Inner_v var10000 = var5;
                  if (true) {
                     if (var5.z == null) {
                        break label78;
                     }

                     var10000 = var5;
                  }

                  List var10 = var10000.z.U;

                  while (this.t < var10.size()) {
                     var12 = ((KnifeClip.f)var10.get(this.t)).time();
                     var10001 = this.W;
                     if (false) {
                        break label70;
                     }

                     if (!(var12 <= this.W)) {
                        break;
                     }

                     KnifeClip.f var11 = (KnifeClip.f)var10.get(this.t++);
                     if (this.D && var11.time() >= var6 - 0.05F) {
                        String var13 = var11.kind();
                        int var14 = 1160493780 - 26506;
                        if (var13.equals("sound")) {
                           KnifeListener_H var9 = dev.purxiy.features.knife.KnifeKatana.stageBlade(this.p - 5);
                           if (var9 != null) {
                              dev.purxiy.features.knife.KnifeSounds.play(var9, var11.name(), var11.volume(), var11.pitch(), false);
                           }
                        }
                     }
                  }
               }

               this.sQ.target(0.8F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(var1));
               var12 = this.W;
               var10001 = var5.duration();
            }

            if (var12 >= var10001) {
               this.q = -1;
            }

            return;
         }

         this.q = -1;
         this.sQ.target(1.0F).update(dev.purxiy.core.asset.AssetMode.PANEL.dt(var1));
      }
   }

   private dev.purxiy.features.knife.KnifeHelper_V P(int var1, long var2, KnifeInspect.Inner_n var4) {
      KnifeInspect var22 = null;
      List<KnifeInspect.Inner_v> var24 = null;
      long var5 = var2 ^ 138618353513258L;
      int var8 = (int)(this.R * 60.0F);
      byte var7 = 0;
      int var10000 = var1;
      if (var7 == 0) {
         var10000 = var1 >= 5 ? 1 : 0;
      }

      int var9;
      String var10;
      var9 = var10000;
      var10 = var9 != 0 ? this.b.F.get() : var4.E;
      var10000 = var9;
      label136:
      if (var7 == 0) {
         if (var9 != 0) {
            var10000 = this.sG;
            if (var7 != 0) {
               break label136;
            }

            if (this.sG >= 0) {
               var10000 = this.sG;
               int var10001 = var7;
               if (var2 >= 1L) {
                  if (var7 != 0) {
                     break label136;
                  }

                  var10001 = m.length;
               }

               if (this.sG < var10001) {
                  var10 = m[this.sG];
               }
            }
         }

         var10000 = var1;
      }

      label121: {
         String var11 = var10000 + var10 + var4.z + ":" + this.q;
         if (var7 == 0) {
            KnifeInspect var18 = this;
            if (var2 >= 0L) {
               if (this.Q != null) {
                  var10000 = ((var11.equals(this.sx)) ? 1 : 0);
                  if (var7 != 0) {
                     break label121;
                  }

                  if (var10000 != 0) {
                     if (var7 != 0) {
                        return this.Q;
                     }

                     var10000 = this.q;
                     if (var2 >= 1L) {
                        if (this.q < 0) {
                           return this.Q;
                        }

                        var10000 = var8;
                     }

                     int var25 = var7;
                     if (var2 > 1L) {
                        if (var7 != 0) {
                           break label121;
                        }

                        var25 = this.s;
                     }

                     if (var10000 == var25) {
                        return this.Q;
                     }
                  }
               }

               var18 = this;
            }

            if (var2 > 1L) {
               if (var7 != 0) {
                  return var18.Q;
               }

               var18.sx = var11;
               var18 = this;
            }

            var18.s = var8;
         }

         var10000 = var9;
      }

      if (var10000 == 0) {
         KnifeModels.Model var12;
         Matrix4f var13;
         float var14;
         float var15;
         label152: {
            var12 = var4.geometry(var1);
            var10000 = var7;
            var13 = new Matrix4f(a);
            var14 = 0.0F;
            var15 = 0.0F;
            if (var2 >= 0L) {
               if (var7 != 0) {
                  return this.Q;
               }

               var22 = this;
               if (var2 <= 0L) {
                  break label152;
               }

               var10000 = this.q;
            }

            label72:
            if (var10000 >= 0) {
               int var26;
               label148: {
                  Object var23 = this;
                  if (var2 > 0L) {
                     if (var7 != 0) {
                        return this.Q;
                     }

                     var24 = this.g;
                     var26 = this.q;
                     if (var2 <= 0L) {
                        break label148;
                     }

                     var23 = this.g.get(this.q);
                  }

                  if (((KnifeInspect.Inner_v)var23).a == null) {
                     break label72;
                  }

                  var24 = this.g;
                  var26 = this.q;
               }

               KnifeDraw2.z var16 = ((KnifeInspect.Inner_v)var24.get(var26)).a;
               var16.at(this.W, this.sz);
               var13.mul(dev.purxiy.features.knife.KnifeSignature2.onStage(var1, this.sz, var16.V, new Matrix4f()));
               var14 = this.sz.c;
               var15 = this.sz.S;
            }

            var22 = this;
         }

         var22.Q = var12.posed(var13, var14, var15);
         return this.Q;
      } else {
         this.Q = this.P(var5, var1 - 5, var10);
         return this.Q;
      }
   }

   private dev.purxiy.features.knife.KnifeHelper_V P(long var1, int var3, String var4) {
      long var5 = var1 ^ 95831265187269L;
      long var7 = var1 ^ 82452977064742L;
      long var9 = var1 ^ 52562640373717L;
      Matrix4f var12 = W(var3, var5);
      boolean var11 = false;
      int var10000 = this.q;
      if (!var11) {
         if (this.q >= 0 && this.g.get(this.q).z != null) {
            KnifeClip.h var13 = dev.purxiy.features.knife.KnifeClip.sheet(q(var3, var7));
            KnifeClip.u var14 = this.g.get(this.q).z;
            var14.at(this.W, this.sC);
            var13.pose("ready", this.H);
            Quaternionf var15 = this.H.rotation(new Quaternionf());
            Quaternionf var16 = this.sC.rotation(new Quaternionf());
            Quaternionf var17 = new Quaternionf(var15).conjugate().mul(var16);
            Vector3f var18 = var15.conjugate(new Quaternionf()).transform(this.sC.position(new Vector3f()).sub(this.H.position(new Vector3f())));
            var18.mul(0.5F / Math.max(0.5F, var13.M));
            Vector3f var19 = y(var3, var9);
            Matrix4f var20 = new Matrix4f().translate(var18).translate(var19).rotate(var17).translate(-var19.x, -var19.y, -var19.z);
            var12.mul(var20);
         }

         var10000 = var3;
      }

      return dev.purxiy.features.knife.KnifeISO88591.get(var10000, var4).posed(var12, 0.0F, 0.0F);
   }

   private static Matrix4f W(int var0, long var1) {
      Vector3f var6;
      float var8;
      label22: {
         long var3 = var1 ^ 132930395902480L;
         var6 = y(var0, var3);
         boolean var5 = false;
         int var10000 = var0;
         if (!var5) {
            if (var0 == 2) {
               var8 = 0.56F;
               break label22;
            }

            var10000 = var0;
         }

         var8 = var10000 == 1 ? 0.64F : 0.72F;
      }

      float var7 = var8;
      return new Matrix4f().rotateZ(var0 == 2 ? -0.55F : -0.9F).scale(var7).translate(-var6.x, -var6.y, -var6.z);
   }

   private static Vector3f y(int var0, long var1) {
      return switch (var0) {
         case 1 -> new Vector3f(0.0F, 0.29F, 0.0F);
         case 2 -> new Vector3f(-0.3F, -0.22F, 0.0F);
         default -> new Vector3f(0.0F, 0.22F, 0.0F);
      };
   }

   private void x(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, int var3, KnifeInspect.Inner_n var4, long var5) {
      dev.purxiy.gfx.GfxAlphaDepth var34 = null;
      float var39 = 0.0F;
      boolean var35 = false;
      float var37 = 0.0F;
      long var7 = var5 ^ 82002524380156L;
      int var9 = (int)((var5 ^ 65987083683445L) >>> 48);
      long var10 = (var5 ^ 65987083683445L) << 16 >>> 16;
      float var13 = this.T;
      float var14 = this.L;
      float var15 = this.h;
      float var16 = 272.0F;
      boolean var12 = false;
      float var17 = var13 + var15 * 0.54F;
      float var18 = var14 + var16 * 0.74F;
      int var10000 = var3;
      if (!var12) {
         var10000 = var3 >= 5 ? 1 : 0;
      }

      int var19 = var10000;
      var10000 = var19;
      if (!var12) {
         var10000 = var19 != 0 ? 0 : var3;
      }

      int var20 = var10000;
      int var10007 = 16949;
      long var10008 = 8071539336095333240L ^ var5;
      var10007 = dev.purxiy.ui.theme.ThemeUniforms.tint(-14805452);
      short var78 = 8716;
      long var10009 = 1444211416215264094L ^ var5;
      var2.roundRectGradient(var13, var14, var15, var16, 16.0F, 90.0F, var10007, dev.purxiy.ui.theme.ThemeUniforms.tint(-16316915));
      short var32 = 32337;
      var2.pushClip(var13 + 1.0F, var14 + 1.0F, var15 - 2.0F, var16 - 2.0F, 15.0F);
      long var10001 = 8897303362426390294L ^ var5;
      int var21 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1647873), 0.0F);
      int var22 = 0;

      label111: {
         label115: {
            label109: {
               float var10002;
               float var10003;
               while (true) {
                  if (var22 < 4) {
                     var32 = 8157;
                     var10001 = 8837539482166470283L ^ var5;
                     int var23 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-1647873), 0.015F);
                     float var24 = var15 * (0.025F + (float)var22 * 0.01F);
                     float var25 = var15 * (0.17F + (float)var22 * 0.035F);
                     if (var5 <= 1L) {
                        break label109;
                     }

                     var34 = var2;
                     var39 = var17 - var24;
                     var10002 = var14;
                     var10003 = var17 + var24;
                     if (var12) {
                        break;
                     }

                     var2.triangle(var39, var14, var10003, var14, var17 + var25, var18, var23, var23, var21);
                     var2.triangle(var17 - var24, var14, var17 + var25, var18, var17 - var25, var18, var23, var21, var21);
                     var22++;
                     if (!var12) {
                        continue;
                     }
                  }

                  var2.glowCircle(var17, var14 - 6.0F, var15 * 0.045F, 46.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.07F));
                  var10003 = var14 + var16 * 0.46F;
                  float var10004 = var15 * 0.19F;
                  short var10006 = 25078;
                  long var75 = 8106439649351751870L ^ var5;
                  var2.glowCircle(var17, var10003, var10004, 170.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.1F));
                  var10003 = var18 - 30.0F;
                  float var10005 = var16 - (var18 - 30.0F - var14);
                  short var82 = 17576;
                  long var10010 = 2919054169051692539L ^ var5;
                  var2.roundRectGradient(var13, var10003, var15, var10005, 0.0F, 90.0F, 0, 1778384896);
                  var2.push();
                  var2.translate(var17, var18 + 4.0F);
                  if (var12) {
                     break label115;
                  }

                  var2.scale(1.0F, 0.2F);
                  var10003 = var15 * 0.22F;
                  short var61 = 25078;
                  long var67 = 8106439649351751870L ^ var5;
                  var2.softCircle(0.0F, 0.0F, var10003, 70.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.1F));
                  var10003 = var15 * 0.1F;
                  short var62 = 17333;
                  long var68 = 1298632025586760428L ^ var5;
                  var2.softCircle(0.0F, 0.0F, var10003, 34.0F, 1073741824);
                  var34 = var2;
                  var39 = 0.0F;
                  var10002 = 0.0F;
                  var10003 = var15 * 0.19F;
                  break;
               }

               short var63 = 25078;
               long var69 = 8106439649351751870L ^ var5;
               var34.ring(var39, var10002, var10003, 1.2F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.12F));
               var2.pop();
            }

            if (var19 != 0) {
               var22 = var3 - 5;
               int var50 = var22 + 1;
               int var56 = dev.purxiy.features.knife.KnifeISO88591.B.length;
               int var64 = 590077140 - 8516;
               int var70 = -590077140 - -21685;
               var10007 = (int)var5;
               var70 = 590077140 - 8523;
               var10007 = -590077140 - -21631;
               int var79 = (int)var5;
               var2.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  "PURXIY BLADES  ·  0" + var50 + " / 0" + var56,
                  var13 + 20.0F,
                  var14 + 22.0F,
                  8.4F,
                  dev.purxiy.ui.theme.ThemePalette.TEXT_3,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE,
                  0.1F
               );
               var2.text(
                  dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
                  dev.purxiy.features.knife.KnifeISO88591.B[var22],
                  var13 + 19.0F,
                  var14 + 48.0F,
                  24.0F,
                  dev.purxiy.ui.theme.ThemePalette.TEXT,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
               var2.text(
                  dev.purxiy.gfx.font.FontInterRegular.REGULAR,
                  dev.purxiy.features.knife.KnifeISO88591.C[var22],
                  var13 + 20.0F,
                  var14 + 72.0F,
                  11.5F,
                  dev.purxiy.ui.theme.ThemePalette.TEXT_2,
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
               if (!var12) {
                  break label111;
               }
            }

            int var41 = var20 + 1;
            int var51 = 590077140 - 8451;
            int var57 = 590077140 - 17365;
            int var65 = (int)var5;
            var57 = 590077140 - 8503;
            var65 = -590077140 + -6007;
            int var72 = (int)var5;
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               "PURXIY KNIVES  ·  0" + var41 + " / 05",
               var13 + 20.0F,
               var14 + 22.0F,
               8.4F,
               dev.purxiy.ui.theme.ThemePalette.TEXT_3,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE,
               0.1F
            );
            var2.text(
               dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD,
               KnifeModels.u[var20],
               var13 + 19.0F,
               var14 + 48.0F,
               24.0F,
               dev.purxiy.ui.theme.ThemePalette.TEXT,
               dev.purxiy.gfx.font.FontMode2.LEFT,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
         }

         var2.text(
            dev.purxiy.gfx.font.FontInterRegular.REGULAR, sp[var20], var13 + 20.0F, var14 + 72.0F, 11.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
         );
      }

      label89: {
         label118: {
            dev.purxiy.features.knife.KnifeHelper_V var27 = this.P(var3, var7, var4);
            float var28 = Math.min(var15 * 0.8F, 430.0F) * this.sQ.value();
            dev.purxiy.features.knife.KnifePipeline.draw(
               var2,
               0,
               var27,
               dev.purxiy.features.knife.KnifeHelper_K.atlas(var19 != 0 ? null : var4.camo(var20)),
               var17,
               var14 + var16 * 0.45F,
               var28,
               this.k,
               0.3F,
               0.1F,
               var15 - 8.0F,
               var16 - 8.0F
            );
            var35 = this.D;
            if (!var12) {
               if (!this.D) {
                  break label118;
               }

               short var42 = 7475;
               long var52 = 7849416289330537592L ^ var5;
               var35 = var1.hover(this.z[13], var13 + 5.0F, var14 + 84.0F, var15 - 10.0F, var16 - 100.0F, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
            }

            if (var12) {
               break label89;
            }

            if (var35) {
               var35 = ((1) != 0);
               break label89;
            }
         }

         var35 = ((0) != 0);
      }

      byte var29;
      label78: {
         label77: {
            var29 = ((var35) ? (byte)1 : (byte)0);
            KnifeInspect var36 = this;
            if (!var12) {
               this.Z(var2, (short)var9, var13 + var15 - 18.0F, var10, var14 + 24.0F);
               if (var29 != 0) {
                  break label77;
               }

               var36 = this;
            }

            if (!var36.i) {
               var37 = 0.75F;
               break label78;
            }
         }

         var37 = 1.0F;
      }

      float var30 = var37;
      int var40 = 590077140 - 8472;
      int var43 = 590077140 - 5323;
      int var53 = (int)var5;
      var2.icon("rotate-3d", var13 + 26.0F, var14 + var16 - 20.0F, 11.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, var30));
      String var45;
      if (this.i) {
         var43 = 590077140 - 8439;
         var53 = 590077140 + 6939;
         int var59 = (int)var5;
         var45 = "Turning";
      } else {
         var45 = a(590077140 - 8532, 590077140 - 21705, (int)var5);
      }

      float var60;
      int var73;
      var var55 = var13 + 38.0F;
      var60 = var14 + var16 - 20.0F;
      var73 = var29;
      label68:
      if (!var12) {
         if (var29 == 0) {
            var73 = ((this.i) ? 1 : 0);
            if (var12) {
               break label68;
            }

            if (!this.i) {
               var73 = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
               break label68;
            }
         }

         var73 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
      }

      var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var45, var55, var60, 9.5F, var73, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      var2.popClip();
      short var80 = 25078;
      var10009 = 8106439649351751870L ^ var5;
      int var81 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.3F);
      short var84 = 25078;
      long var85 = 8106439649351751870L ^ var5;
      var2.roundRectOutlineGradient(var13, var14, var15, var16, 16.0F, 1.0F, 90.0F, var81, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.07F));
   }

   private void Z(dev.purxiy.gfx.GfxAlphaDepth var1, short var2, float var3, long var4, float var6) {
      long var7 = (long)var2 << 48 | var4 << 16 >>> 16;
      String var9 = dev.purxiy.features.knife.KnifeNone.keyName(this.b.h.key());
      float var10 = var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, a(-209318790 + -((char)-28978), -209318790 + -((char)-7181), (int)var7), 9.5F);
      var1.text(
         dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
         a(-209318790 + -((char)-29057), -209318790 + -((char)-13540), (int)var7),
         var3 - var10,
         var6,
         9.5F,
         dev.purxiy.ui.theme.ThemePalette.TEXT_3,
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      float var11 = Math.max(18.5F, var1.textWidth(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var9, 8.5F) + 12.0F);
      dev.purxiy.features.knife.KnifeNone.keyCap(var1, var9, var3 - var10 - 6.0F - var11, var6, 8.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2);
   }

   private void z(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, long var3) {
      long var5 = var3 ^ 93813082370509L;
      long var7 = var3 ^ 35852171279681L;
      this.Y(var2, var7);
      boolean var9 = false;
      this.sL = 0;
      float var10 = this.L + 288.0F;
      var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "INSPECT", this.T, var10, 8.4F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.1F);
      float var11 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "INSPECT", 8.4F) + 5.8799996F;
      dev.purxiy.gfx.font.FontResource var10001 = dev.purxiy.gfx.font.FontInterRegular.REGULAR;
      String var20 = dev.purxiy.features.knife.KnifeNone.keyName(this.b.h.key());
      var2.text(
         var10001,
         "press " + var20 + ", again to keep going",
         this.T + var11 + 10.0F,
         var10,
         8.5F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.8F),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      this.I(var1, var2, 0, this.P, var5, var10 + 12.0F, this.F);
      float var12 = var10 + 12.0F + i(this.F) + 18.0F;
      int var10000 = this.p;
      if (!var9) {
         var10000 = this.p >= 5 ? 1 : 0;
      }

      int var13 = var10000;
      String var17;
      if (var13 != 0) {
         var10000 = -424404660 - -12081;
         int var18 = -424404660 - -14803;
         var17 = "MOVES";
      } else {
         var17 = a(-424404660 - -12064, 424404660 - 22167, (int)var3);
      }

      String var14 = var17;
      var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var14, this.T, var12, 8.4F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.1F);
      float var15 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var14, 8.4F) + 0.84F * (float)var14.length();
      String var23;
      if (var13 != 0) {
         var23 = "as you draw it, attack and stand still";
      } else {
         var23 = a(-424404660 - -12014, 424404660 - 17213, (int)var3);
      }

      var2.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         var23,
         this.T + var15 + 10.0F,
         var12,
         8.5F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.8F),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      this.I(var1, var2, this.P, this.g.size(), var5, var12 + 12.0F, this.c);
   }

   public float height() {
      return this.se;
   }

   private static float i(int var0) {
      return (float)var0 * 26.0F + (float)(var0 - 1) * 6.0F;
   }
   private void Y(dev.purxiy.gfx.GfxAlphaDepth var1, long var2) {
      KnifeInspect var21 = null;
      boolean var2x = false;
      long var8 = var2 ^ 34773381540425L;
      long var10001 = var2 ^ 114990075690637L;
      int var10 = (int)((var2 ^ 114990075690637L) >>> 32);
      int var11 = (int)((var2 ^ 114990075690637L) << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var2 ^ 135087824366173L;
      boolean var15 = false;
      dev.purxiy.core.i18n.I18n.m var16 = dev.purxiy.core.i18n.I18n.current();
      if (true) {
         KnifeInspect var10000 = this;
         if (var2 > 0L) {
            if (this.h == this.o && var16 == this.v) {
               return;
            }

            this.o = this.h;
            this.v = var16;
            var10000 = this;
         }

         var10000.F = this.c = 1;
      }

      int var17 = 0;

      KnifeInspect var20;
      label57:
      while (true) {
         if (var17 < KnifeModels.u.length) {
            var20 = this;
            var21 = this;
            if (var2 <= 1L) {
               break;
            }

            this.F = Math.max(this.F, this.h(var13, var1, dev.purxiy.features.knife.KnifeDraw2.inspects(var17).stream().map(var0 -> var0.j).toList(), 2));
            this.c = Math.max(this.c, this.h(var13, var1, D(var17, var10, var11, var12).stream().map(var0 -> var0.j).toList(), 3));
            var17++;
            if (true) {
               continue;
            }
         }

         while (var2 < 0L) {
            this.c = Math.max(this.c, this.h(var13, var1, D(var17, var10, var11, var12).stream().map(var0 -> var0.j).toList(), 3));
            var17++;
            if (true) {
               continue label57;
            }
         }

         var17 = 0;

         while (var17 < dev.purxiy.features.knife.KnifeISO88591.B.length) {
            List<KnifeInspect.Inner_v> var18 = u(var17, var8);
            if (var2 >= 0L) {
               this.F = Math.max(this.F, this.h(var13, var1, var18.stream().filter(_l_var2x -> {
                  int var10001x = 873188340 + (char)-13145;
                  return _l_var2x.n.equals("eye");
               }).map(KnifeInspect.Inner_v::label).toList(), 2));
            }

            this.c = Math.max(this.c, this.h(var13, var1, var18.stream().filter(_l_var2x -> {
               boolean var3 = false;
               int var10001x = 1327083750 + 29645;
               return !_l_var2x.n.equals("eye");
            }).map(KnifeInspect.Inner_v::label).toList(), 3));
            var17++;
            if (false) {
               break;
            }
         }

         this.r = 300.0F + i(this.F) + 18.0F + 12.0F + i(this.c) + 16.0F;
         if (var2 < 0L) {
            return;
         }

         var20 = this;
         var21 = this;
         break;
      }

      var20.se = var21.r + 316.0F + 14.0F;
   }

   private static List<KnifeDraw2.z> D(int var0, int var1, int var2, int var3) {
      boolean var3x = false;
      int var2x = 0;
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var10001 = var4 ^ 104058016699956L;
      int var6 = (int)((var4 ^ 104058016699956L) >>> 32);
      int var7 = (int)((var4 ^ 104058016699956L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      ArrayList var9 = new ArrayList();
      var9.add(dev.purxiy.features.knife.KnifeDraw2.draw(var0));
      dev.purxiy.features.knife.KnifeDraw2.walks(var0).stream().filter(_l_var3x -> {
         long var4x = (long)var6 << 32 | (long)var7 << 48 >>> 32 | (long)var2x << 48 >>> 48;
         boolean var6x = false;
         return !_l_var3x.G;
      }).forEach(var9::add);
      dev.purxiy.features.knife.KnifeDraw2.walks(var0).stream().filter(var0x -> var0x.G).forEach(var9::add);
      var9.addAll(dev.purxiy.features.knife.KnifeDraw2.fidgets(var0));
      return var9;
   }

   private int h(long var1, dev.purxiy.gfx.GfxAlphaDepth var3, List var4, int var5) {
      float var7 = 0.0F;
      int var8 = 1;
      boolean var6 = false;
      Iterator var9 = var4.iterator();

      int var12;
      while (true) {
         label31:
         if (var9.hasNext()) {
            String var10 = (String)var9.next();
            float var11 = var3.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var10, 9.5F) + 34.0F;
            if (var1 >= 0L) {
               float var10000 = var7;
               float var10001 = var11;
               if (!var6) {
                  float var13;
                  var12 = (var13 = var7 + var11 - (this.h + 0.5F)) == 0.0F ? 0 : (var13 < 0.0F ? -1 : 1);
                  if (var6) {
                     break;
                  }

                  if (var12 > 0) {
                     if (var8 == var5) {
                        break label31;
                     }

                     var8++;
                     var7 = 0.0F;
                  }

                  var10000 = var7;
                  var10001 = var11 + 6.0F;
               }

               var7 = var10000 + var10001;
            }

            if (!var6) {
               continue;
            }
         }

         var12 = var8;
         break;
      }

      return var12;
   }
   private void I(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, int var3, int var4, long var5, float var7, int var8) {
      float var26 = 0.0F;
      long var9 = var5 ^ 121598815713654L;
      long var11 = var5 ^ 83746185192522L;
      float var14 = this.T;
      float var15 = var7;
      int var16 = 1;
      int var17 = var3;
      byte var13 = 0;

      while (true) {
         Object var10000;
         if (var17 < var4) {
            var10000 = this;
            if (var13 == 0) {
               short var10001 = 27075;
               long var10002 = 328993982287614638L ^ var5;
               if (this.sL < 32) {
                  var10000 = this.g.get(var17);
               } else {
                  if (var5 >= 1L) {
                     return;
                  }

                  var10000 = this.g.get(var17);
               }
            }
         } else {
            if (var5 >= 1L) {
               return;
            }

            var10000 = this.g.get(var17);
         }

         while (true) {
            KnifeInspect.Inner_v var18 = (KnifeInspect.Inner_v)var10000;
            String var19 = var18.I;
            int var25 = this.q;
            if (var5 >= 1L) {
               if (var13 == 0) {
                  var25 = this.q == var17 ? 1 : 0;
               }
            } else {
               var25 = this.q == var13 ? 1 : 0;
            }

            label130: {
               int var20;
               String var21;
               float var22;
               label131: {
                  var20 = var25;
                  var21 = var5 > 0L ? (var20 != 0 ? a(1774687800 - 7330, 1774687800 - 31459, (int)var5) : var18.n) : a(var20, 1774687800 - 31459, (int)var5);
                  var22 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var19, 9.5F) + 34.0F;
                  var26 = var14;
                  if (var5 > 1L) {
                     if (var13 != 0) {
                        break label131;
                     }

                     var26 = var14 + var22;
                  }

                  float var39;
                  int var27 = (var39 = var26 - (this.T + this.h + 0.5F)) == 0.0F ? 0 : (var39 < 0.0F ? -1 : 1);
                  if (var5 > 1L) {
                     if (var27 <= 0) {
                        short var31 = 26106;
                        long var34 = 1743508977878146715L ^ var5;
                        var26 = this.G(var1, var11, 14 + this.sL, var14, var15, var22, 26.0F);
                        break label131;
                     }

                     var27 = var16;
                  }

                  if (var27 == var8) {
                     break label130;
                  }

                  var16++;
                  var14 = this.T;
                  var15 += 32.0F;
                  short var30 = 26106;
                  long var10003 = 1743508977878146715L ^ var5;
                  var26 = this.G(var1, var11, 14 + this.sL, var14, var15, var22, 26.0F);
               }

               float var23;
               label132: {
                  var23 = var26;
                  if (var5 > 0L) {
                     var10000 = var2;
                     if (var13 != 0) {
                        break label132;
                     }

                     E(var2, var14, var15, var22, var9, 26.0F, var23, (var20 != 0));
                  }

                  if (var20 != 0) {
                     float var24 = Math.clamp(this.W / var18.duration(), 0.0F, 1.0F);
                     float var29 = var14 + 8.0F;
                     float var32 = var15 + 26.0F - 3.5F;
                     float var35 = (var22 - 16.0F) * var24;
                     short var10006 = 25078;
                     long var10007 = 8106381077698583179L ^ var5;
                     var2.roundRect(var29, var32, var35, 1.6F, 0.8F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.85F));
                  }

                  var10000 = var2;
               }

               float var33 = var14 + 15.0F;
               float var36 = var15 + 13.0F;
               int var10005;
               if (var13 == 0) {
                  if (var20 != 0) {
                     var10005 = dev.purxiy.ui.theme.ThemePalette.TEXT;
                  } else {
                     short var37 = 25078;
                     long var38 = 8106381077698583179L ^ var5;
                     var10005 = dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985);
                  }
               } else {
                  var10005 = dev.purxiy.ui.theme.ThemeUniforms.tint(var20);
               }

               var2.icon(var21, var33, var36, 10.0F, var10005);
               var2.text(
                  dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
                  var19,
                  var14 + 26.0F,
                  var15 + 13.0F,
                  9.5F,
                  var5 >= 0L
                     ? (
                        var13 == 0
                           ? (var20 != 0 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.ui.theme.ThemePalette.TEXT, var23))
                           : dev.purxiy.gfx.GfxHelper_L.lerp(var20, dev.purxiy.ui.theme.ThemePalette.TEXT, var23)
                     )
                     : dev.purxiy.gfx.GfxHelper_L.lerp(var20, var13, var23),
                  dev.purxiy.gfx.font.FontMode2.LEFT,
                  dev.purxiy.gfx.font.FontMode.MIDDLE
               );
               this.sb[this.sL] = var14;
               this.l[this.sL] = var15;
               this.X[this.sL] = var22;
               this.K[this.sL] = var17;
               this.sL++;
               var14 += var22 + 6.0F;
               var17++;
               if (var13 == 0) {
                  break;
               }
            }

            if (var5 >= 1L) {
               return;
            }

            var10000 = this.g.get(var17);
         }
      }
   }

   private void T(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, int var3, long var4) {
      long var6 = var4 ^ 68174594106908L;
      long var8 = var4 ^ 28199699097874L;
      long var10 = (var4 ^ 34272670017094L) >>> 16;
      int var12 = (int)((var4 ^ 34272670017094L) << 48 >>> 48);
      long var13 = var4 ^ 49599875879747L;
      float var16 = (this.h - 32.0F) / 5.0F;
      int var17 = 0;
      byte var15 = 0;

      while (var17 < KnifeModels.u.length) {
         float var18;
         float var19;
         int var10000;
         label63: {
            var18 = this.T + (float)var17 * (var16 + 8.0F);
            var19 = this.L + this.r;
            var10000 = var3;
            int var10001 = var15;
            if (var4 > 0L) {
               if (var15 != 0) {
                  break label63;
               }

               var10001 = var17;
            }

            var10000 = var3 == var10001 ? 1 : 0;
         }

         int var20;
         String var25;
         float var27;
         float var30;
         int var32;
         float var10004;
         label56: {
            var20 = var10000;
            float var21 = this.G(var1, var13, var17, var18, var19, var16, 92.0F);
            m(var2, var18, var19, var16, 92.0F, var10, (short)var12, 12.0F, (var20 != 0), var21);
            var2.pushClip(var18 + 1.0F, var19 + 1.0F, var16 - 2.0F, 90.0F, 11.0F);
            float var24 = var18 + var16 / 2.0F;
            float var10002 = var19 + 32.0F;
            var27 = var16 * 0.3F;
            short var10005 = 25078;
            long var10006 = 8106417288284548482L ^ var4;
            var2.glowCircle(var24, var10002, var27, 40.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var20 != 0 ? 0.1F : 0.04F + var21 * 0.04F));
            dev.purxiy.features.knife.KnifeHelper_V var22 = this.n(var8, var17);
            dev.purxiy.features.knife.KnifePipeline.draw(
               var2,
               1 + var17,
               var22,
               dev.purxiy.features.knife.KnifeHelper_K.atlas(KnifeCamos.find(var17, this.b.camoSetting(var17).get())),
               var18 + var16 / 2.0F,
               var19 + 31.0F - var21 * 1.5F,
               Math.min(var16 * 1.02F, 104.0F),
               -0.42F + var21 * 0.25F,
               0.22F,
               0.1F,
               var16 - 4.0F,
               60.0F
            );
            var2.popClip();
            var25 = KnifeModels.u[var17];
            var27 = var18 + 11.0F;
            var10004 = var19 + 92.0F - 26.0F;
            var30 = var16 - 18.0F;
            var32 = var20;
            int var10008 = var15;
            if (var4 >= 0L) {
               if (var15 == 0) {
                  if (var20 != 0) {
                     var32 = dev.purxiy.ui.theme.ThemePalette.TEXT;
                     break label56;
                  }

                  var32 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
               }

               var10008 = dev.purxiy.ui.theme.ThemePalette.TEXT;
            }

            var32 = dev.purxiy.gfx.GfxHelper_L.lerp(var32, var10008, var21);
         }

         var2.textEllipsized(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var25, var27, var10004, 11.0F, var30, var32, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         var25 = A[var17];
         var27 = var18 + 11.0F;
         var10004 = var19 + 92.0F - 12.0F;
         var30 = var16 - 18.0F;
         var32 = var20;
         if (var15 == 0) {
            if (var20 != 0) {
               short var34 = 25078;
               long var10009 = 8106417288284548482L ^ var4;
               var32 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.6F);
            } else {
               var32 = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
            }
         }

         var2.textEllipsized(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var25, var27, var10004, 7.2F, var30, var32, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         byte var23 = var15;
         if (var4 > 1L) {
            if (var15 == 0) {
               if (var20 != 0) {
                  H(var2, var18 + var16 - 14.0F, var19 + 14.0F, var6);
               }

               var17++;
            }

            var23 = var15;
         }

         if (var23 != 0) {
            break;
         }
      }
   }

   private void b(dev.purxiy.ui.canvas.UiCanvas var1, dev.purxiy.gfx.GfxAlphaDepth var2, int var3, long var4) {
      long var6 = var4 ^ 17871387395278L;
      long var8 = var4 ^ 109914442422311L;
      long var10 = (var4 ^ 54338208007316L) >>> 16;
      int var12 = (int)((var4 ^ 54338208007316L) << 48 >>> 48);
      long var13 = var4 ^ 3695773217169L;
      float var16 = this.L + this.r + 92.0F + 18.0F;
      int var10002 = -1184479590 + -6761;
      var2.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "TWO-HANDED", this.T, var16, 8.4F, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE, 0.1F);
      float var17 = var2.textWidth(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "TWO-HANDED", 8.4F) + 8.4F;
      var2.text(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR,
         "held in both hands, with slash arcs and moves of its own",
         this.T + var17 + 10.0F,
         var16,
         8.5F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.TEXT_3, 0.8F),
         dev.purxiy.gfx.font.FontMode2.LEFT,
         dev.purxiy.gfx.font.FontMode.MIDDLE
      );
      int var18 = dev.purxiy.features.knife.KnifeISO88591.B.length;
      var10002 = var18 - 1;
      short var34 = 11774;
      long var41 = 448050900269892421L ^ var4;
      float var19 = (this.h - (float)(var10002 * 8)) / (float)var18;
      float var20 = this.L + this.r + 92.0F + 22.0F + 12.0F - 4.0F;
      boolean var15 = false;
      int var21 = 0;

      while (var21 < var18) {
         float var42 = 0.0F;
         float var37 = 0.0F;
         String var30 = null;
         float var22 = this.T + (float)var21 * (var19 + 8.0F);
         int var10000 = var3;
         if (!var15) {
            var10000 = var3 == 5 + var21 ? 1 : 0;
         }

         int var23;
         float var46;
         int var48;
         label46: {
            var23 = var10000;
            short var27 = 23511;
            long var35 = 5181035665585862005L ^ var4;
            float var24 = this.G(var1, var13, 46 + var21, var22, var20, var19, 92.0F);
            m(var2, var22, var20, var19, 92.0F, var10, (short)var12, 12.0F, (var23 != 0), var24);
            var2.pushClip(var22 + 1.0F, var20 + 1.0F, var19 - 2.0F, 90.0F, 11.0F);
            float var10001 = var22 + var19 / 2.0F;
            float var28 = var20 + 32.0F;
            float var36 = var19 * 0.3F;
            short var45 = 25078;
            long var10006 = 8106454946042171216L ^ var4;
            var2.glowCircle(var10001, var28, var36, 40.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var23 != 0 ? 0.1F : 0.04F + var24 * 0.04F));
            short var25 = 7468;
            long var29 = 4146952173009548173L ^ var4;
            dev.purxiy.features.knife.KnifePipeline.draw(
               var2,
               6 + var21,
               this.C(var21, var8),
               dev.purxiy.features.knife.KnifeHelper_K.atlas(null),
               var22 + var19 / 2.0F,
               var20 + 31.0F - var24 * 1.5F,
               Math.min(var19 * 1.02F, 150.0F),
               -0.42F + var24 * 0.25F,
               0.22F,
               0.1F,
               var19 - 4.0F,
               60.0F
            );
            var2.popClip();
            var30 = dev.purxiy.features.knife.KnifeISO88591.B[var21];
            var37 = var22 + 11.0F;
            var42 = var20 + 92.0F - 26.0F;
            var46 = var19 - 18.0F;
            var48 = var23;
            if (!var15) {
               if (var23 != 0) {
                  var48 = dev.purxiy.ui.theme.ThemePalette.TEXT;
                  break label46;
               }

               var48 = dev.purxiy.ui.theme.ThemePalette.TEXT_2;
            }

            var48 = dev.purxiy.gfx.GfxHelper_L.lerp(var48, dev.purxiy.ui.theme.ThemePalette.TEXT, var24);
         }

         var2.textEllipsized(dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, var30, var37, var42, 11.0F, var46, var48, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         String var31 = dev.purxiy.features.knife.KnifeISO88591.k[var21];
         float var38 = var22 + 11.0F;
         float var43 = var20 + 92.0F - 12.0F;
         var46 = var19 - 18.0F;
         var48 = var23;
         if (!var15) {
            if (var23 != 0) {
               short var10008 = 25078;
               long var10009 = 8106454946042171216L ^ var4;
               var48 = dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), 0.6F);
            } else {
               var48 = dev.purxiy.ui.theme.ThemePalette.TEXT_3;
            }
         }

         var2.textEllipsized(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var31, var38, var43, 7.2F, var46, var48, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
         if (!var15) {
            if (var23 != 0) {
               H(var2, var22 + var19 - 14.0F, var20 + 14.0F, var6);
            }

            var21++;
         }

         if (var15) {
            break;
         }
      }
   }

   private dev.purxiy.features.knife.KnifeHelper_V n(long var1, int var3) {
      String var5 = this.b.F.get();
      String var6 = this.b.camoSetting(var3).get();
      boolean var4 = false;
      String var7 = var5 + ":" + var6;
      if (!var4) {
         KnifeInspect var10000 = this;
         if (var1 > 1L) {
            if (this.E[var3] != null && var7.equals(this.y[var3])) {
               return this.E[var3];
            }

            var10000 = this;
         }

         var10000.E[var3] = KnifeModels.get(var3, var5, var6).posed(a, 0.0F, 0.0F);
      }

      this.y[var3] = var7;
      return this.E[var3];
   }

   private dev.purxiy.features.knife.KnifeHelper_V C(int var1, long var2) {
      long var4 = var2 ^ 55399565570778L;
      String var7 = this.b.F.get();
      boolean var6 = false;
      KnifeInspect var10000 = this;
      if (!var6) {
         if (this.sV[var1] != null && var7.equals(this.u[var1])) {
            return this.sV[var1];
         }

         var10000 = this;
      }

      var10000.sV[var1] = dev.purxiy.features.knife.KnifeISO88591.get(var1, var7).posed(new Matrix4f().scale(var1 == 2 ? 0.72F : 1.0F).mul(W(var1, var4)), 0.0F, 0.0F);
      this.u[var1] = var7;
      return this.sV[var1];
   }

   private static int D(int var0, char var1, short var2, int var3) {
      boolean var6 = false;
      return var0 >= 5 ? m.length : m.length + 4;
   }

   private void k(dev.purxiy.ui.canvas.UiCanvas var1, long var2, dev.purxiy.gfx.GfxAlphaDepth var4, int var5) {
      long var10001 = var2 ^ 53368031145943L;
      int var6 = (int)((var2 ^ 53368031145943L) >>> 48);
      int var7 = (int)((var2 ^ 53368031145943L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      long var9 = var2 ^ 64285924452984L;
      long var11 = var2 ^ 26177770970312L;
      boolean var13 = false;
      boolean var14 = var5 >= 5;
      int var15 = var14 ? 0 : var5;
      KnifeCamos.Camo var16 = var14 ? null : this.b.camo();
      int var17 = var16 == null ? List.of(m).indexOf(this.b.F.get()) : m.length + KnifeCamos.forModel(var15).indexOf(var16);
      int var18 = this.sG >= 0 ? this.sG : var17;
      float var19 = this.L + this.r;
      String var36;
      if (var14) {
         var36 = "Blade finish";
      } else {
         var36 = KnifeCamos.game(var15);
         int var41 = 954451740 + (char)-17851;
         int var46 = 954451740 + (char)-17238;
         var46 = 954451740 + (char)-17946;
         var36 = "Finish  ·  " + var36 + " camos";
      }

      var4.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, var36, this.T, var19 + 240.0F, 10.5F, dev.purxiy.ui.theme.ThemePalette.TEXT_2, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      dev.purxiy.gfx.font.FontResource var34 = dev.purxiy.gfx.font.FontInterRegular.MEDIUM;
      var36 = var18 >= 0 ? this.O(var15, var9, var18) : a(954451740 + (char)-17939, -954582810 - -((char)-7260), (int)var2);
      float var42 = this.T + this.h;
      float var48 = var19 + 240.0F;
      int var56;
      if (this.sG >= 0 && this.sG != var17) {
         var56 = dev.purxiy.ui.theme.ThemePalette.TEXT;
      } else {
         short var55 = 26231;
         long var10007 = 4550284528251495818L ^ var2;
         var56 = dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985);
      }

      var4.text(var34, var36, var42, var48, 10.5F, var56, dev.purxiy.gfx.font.FontMode2.RIGHT, dev.purxiy.gfx.font.FontMode.MIDDLE);
      int var20 = D(var5, (char)var6, (short)var7, var8);
      float var21 = this.h / (float)var20;
      int var22 = -1;
      int var23 = 0;

      while (true) {
         if (var23 < var20) {
            float var24 = this.T + var21 * ((float)var23 + 0.5F);
            float var25 = var19 + 256.0F + 15.0F;
            if (false) {
               break;
            }

            float var26 = this.G(var1, var11, 5 + var23, var24 - var21 / 2.0F + 2.0F, var25 - 15.0F - 4.0F, var21 - 4.0F, 54.0F);
            if (this.D && var1.hoverTarget() == this.z[5 + var23]) {
               var22 = var23;
            }

            float var27;
            int var10000;
            label106: {
               label122: {
                  var27 = 15.0F * (1.0F + 0.06F * var26);
                  if (var23 != var17) {
                     float var60;
                     var10000 = (var60 = var26 - 0.01F) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1);
                     if (false) {
                        break label106;
                     }

                     if (var10000 <= 0) {
                        break label122;
                     }
                  }

                  var42 = var27 + 4.5F;
                  var48 = var23 == var17 ? 1.6F : 1.2F;
                  short var53 = 25078;
                  long var57 = 8106476307070575113L ^ var2;
                  var4.ring(var24, var25, var42, var48, dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985), var23 == var17 ? 0.9F : 0.45F * var26));
               }

               float var35 = var24 - var27;
               float var39 = var25 - var27;
               var42 = var27 * 2.0F;
               var48 = var27 * 2.0F;
               short var10010 = 25424;
               long var10011 = 1494751266937168035L ^ var2;
               var4.shadow(var35, var39, var42, var48, var27, 10.0F, 0.0F, 0.0F, 3.0F, 1879048192);
               var10000 = var23;
            }

            label97: {
               if (var10000 < m.length) {
                  int[] var28 = B[var23];
                  float var40 = var24 - var27;
                  var42 = var25 - var27;
                  var48 = var27 * 2.0F;
                  float var54 = var27 * 2.0F;
                  int var10008 = var28[1];
                  int var10009 = var28[0];
                  short var58 = 6103;
                  long var59 = 3057384971214918697L ^ var2;
                  var4.roundRectGradient(var40, var42, var48, var54, var27, 120.0F, var10008, dev.purxiy.gfx.GfxHelper_L.lerp(var10009, -16777216, 0.3F));
                  if (true) {
                     break label97;
                  }
               }

               KnifeCamos.Camo var31 = KnifeCamos.forModel(var15).get(var23 - m.length);
               GpuTextureView var29 = class_310.method_1551().method_1531().method_4619(dev.purxiy.features.knife.KnifeHelper_K.swatch(var31)).method_71659();
               var4.image(
                  var29,
                  RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                  false,
                  var24 - var27,
                  var25 - var27,
                  var27 * 2.0F,
                  var27 * 2.0F,
                  0.3125F,
                  0.0F,
                  0.6875F,
                  1.0F,
                  var27,
                  -1
               );
            }

            var4.softCircle(var24 - var27 * 0.32F, var25 - var27 * 0.42F, var27 * 0.28F, var27 * 0.5F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.3F));
            var4.ring(var24, var25, var27 - 0.5F, 1.0F, dev.purxiy.gfx.GfxHelper_L.withAlpha(-1, 0.12F));
            var4.textEllipsized(
               dev.purxiy.gfx.font.FontInterRegular.MEDIUM,
               this.O(var15, var9, var23),
               var24,
               var25 + 15.0F + 15.0F,
               9.0F,
               var21 - 6.0F,
               var23 == var17 ? dev.purxiy.ui.theme.ThemePalette.TEXT : dev.purxiy.gfx.GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.ui.theme.ThemePalette.TEXT_2, var26),
               dev.purxiy.gfx.font.FontMode2.CENTER,
               dev.purxiy.gfx.font.FontMode.MIDDLE
            );
            var23++;
            if (true) {
               continue;
            }
         }

         this.sG = var22;
         break;
      }

      String var32;
      if (var18 < 0) {
         var32 = "";
      } else {
         label86: {
            int var33 = var18;
            if (true) {
               if (var18 < m.length) {
                  var32 = C[var18];
                  break label86;
               }

               var33 = var15;
            }

            var32 = KnifeCamos.forModel(var33).get(var18 - m.length).detail();
         }
      }

      String var30 = var32;
      var4.textEllipsized(
         dev.purxiy.gfx.font.FontInterRegular.REGULAR, var30, this.T, var19 + 316.0F, 8.5F, this.h, dev.purxiy.ui.theme.ThemePalette.TEXT_3, dev.purxiy.gfx.font.FontMode2.LEFT, dev.purxiy.gfx.font.FontMode.MIDDLE
      );
   }

   private String O(int var1, long var2, int var4) {
      boolean var5 = false;
      int var10001 = 0;
      if (var2 >= 1L) {
         if (false) {
            return KnifeCamos.forModel(var4).get(var4 - m.length).name();
         }

         var10001 = m.length;
      }

      return var4 < var10001 ? s4[var4] : KnifeCamos.forModel(var1).get(var4 - m.length).name();
   }

   private float G(dev.purxiy.ui.canvas.UiCanvas var1, long var2, int var4, float var5, float var6, float var7, float var8) {
      boolean var10000;
      label31: {
         label34: {
            boolean var9 = false;
            var10000 = this.D;
            boolean var10001 = false;
            if (var2 >= 1L) {
               if (true) {
                  if (!this.D) {
                     break label34;
                  }

                  var10000 = var1.hover(this.z[var4], var5, var6, var7, var8, dev.purxiy.ui.canvas.UiCanvas.e.HAND);
               }

               var10001 = false;
            }

            if (var10001) {
               break label31;
            }

            if (var10000) {
               var10000 = true;
               break label31;
            }
         }

         var10000 = false;
      }

      boolean var10 = var10000;
      return this.z[var4].target(var10 ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var1.dt));
   }

   private static void m(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, float var4, long var5, short var7, float var8, boolean var9, float var10) {
      long var11 = var5 << 16 | (long)var7 << 48 >>> 48;
      var0.roundRectGradient(
         var1,
         var2,
         var3,
         var4,
         var8,
         90.0F,
         dev.purxiy.gfx.GfxHelper_L.lerp(
            dev.purxiy.ui.theme.ThemeUniforms.tint(a(17023, 8489137768176085061L ^ var11)),
            dev.purxiy.ui.theme.ThemeUniforms.tint(a(25078, 8106436144697920452L ^ var11)),
            (var9 ? 0.1F : 0.02F) + var10 * 0.04F
         ),
         dev.purxiy.gfx.GfxHelper_L.lerp(
            dev.purxiy.ui.theme.ThemeUniforms.tint(a(9463, 6984733590053457628L ^ var11)),
            dev.purxiy.ui.theme.ThemeUniforms.tint(a(25078, 8106436144697920452L ^ var11)),
            (var9 ? 0.06F : 0.01F) + var10 * 0.02F
         )
      );
      var0.roundRectOutline(
         var1,
         var2,
         var3,
         var4,
         var8,
         var9 ? 1.3F : 1.0F,
         dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemeUniforms.tint(a(25078, 8106436144697920452L ^ var11)), var9 ? 0.7F : 0.12F + var10 * 0.2F)
      );
   }

   private static void H(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, long var3) {
      short var10004 = 25078;
      long var10005 = 8106472267656973214L ^ var3;
      var0.circle(var1, var2, 6.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-4222985));
      var0.icon("check", var1, var2, 8.5F, dev.purxiy.ui.theme.ThemePalette.BG_1);
   }

   private static void E(dev.purxiy.gfx.GfxAlphaDepth var0, float var1, float var2, float var3, long var4, float var6, float var7, boolean var8) {
      int var11;
      label33: {
         boolean var9 = false;
         var11 = ((var8) ? 1 : 0);
         int var10007 = 0;
         if (var4 >= 1L) {
            if (true) {
               if (var8) {
                  var11 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.VIOLET, 0.26F);
                  break label33;
               }

               short var10 = 9404;
               long var12 = 4917278431580874425L ^ var4;
               var11 = 385875967;
            }

            short var13 = 7491;
            long var10008 = 5104407314061418309L ^ var4;
            var10007 = 587202559;
         }

         var11 = dev.purxiy.gfx.GfxHelper_L.lerp(var11, var10007, var7);
      }

      int var16;
      label25: {
         var0.roundRect(var1, var2, var3, var6, 8.0F, var11);
         var16 = ((var8) ? 1 : 0);
         int var17 = 0;
         if (var4 >= 1L) {
            if (true) {
               if (var8) {
                  var16 = dev.purxiy.gfx.GfxHelper_L.withAlpha(dev.purxiy.ui.theme.ThemePalette.MAGENTA, 0.45F + 0.15F * var7);
                  break label25;
               }

               short var15 = 11513;
               long var18 = 4940217942465572596L ^ var4;
               var16 = 486539263;
            }

            short var19 = 2227;
            long var10009 = 3547100832808159921L ^ var4;
            var17 = 956301311;
         }

         var16 = dev.purxiy.gfx.GfxHelper_L.lerp(var16, var17, var7);
      }

      var0.roundRectOutline(var1, var2, var3, var6, 8.0F, 1.0F, var16);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      long var4 = 83729766451131L;
      long var6 = var4 ^ 79990609687701L;
      long var10001 = var4 ^ 92263068627768L;
      int var8 = (int)((var4 ^ 92263068627768L) >>> 48);
      int var9 = (int)((var4 ^ 92263068627768L) << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      if (this.D && var3 == 0 && !(var1 < this.T) && !(var1 >= this.T + this.h)) {
         float var11 = var1 - this.T;
         float var12 = var2 - this.L;

         for (int var13 = 0; var13 < this.sL; var13++) {
            if (var1 >= this.sb[var13] && var1 < this.sb[var13] + this.X[var13] && var2 >= this.l[var13] && var2 < this.l[var13] + 26.0F) {
               int var14 = this.K[var13];
               if (this.q == var14) {
                  this.q = -1;
               } else {
                  this.y(var14);
               }

               int var29 = -621009660 - -((char)-17810);
               dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
               return true;
            }
         }

         if (var12 >= this.r && var12 < this.r + 92.0F) {
            float var17 = (this.h - 32.0F) / 5.0F;
            int var19 = (int)(var11 / (var17 + 8.0F));
            if (var19 < 5 && var11 - (float)var19 * (var17 + 8.0F) < var17) {
               if (!this.b.U.is(KnifeModels.u[var19]) || this.b.great()) {
                  this.b.U.set(KnifeModels.u[var19]);
                  int var34 = 621009660 - (char)-17132;
                  int var40 = 621009660 - (char)-27132;
                  int var42 = (int)var4;
                  this.b.z.set("Knife");
                  this.Y = 3.0F;
               }

               int var28 = 621009660 - (char)-17050;
               int var35 = 621009660 - (char)-24620;
               int var41 = (int)var4;
               dev.purxiy.loader.fabric.FabricListener_W.play("SELECT");
               return true;
            }
         }

         float var18 = this.r + 92.0F + 22.0F + 12.0F - 4.0F;
         if (var12 >= var18 && var12 < var18 + 92.0F) {
            int var20 = dev.purxiy.features.knife.KnifeISO88591.B.length;
            float var15 = (this.h - (float)((var20 - 1) * 8)) / (float)var20;
            int var16 = (int)(var11 / (var15 + 8.0F));
            if (var16 < var20 && var11 - (float)var16 * (var15 + 8.0F) < var15) {
               if (!this.b.z.is(dev.purxiy.features.knife.KnifeISO88591.B[var16])) {
                  this.b.z.set(dev.purxiy.features.knife.KnifeISO88591.B[var16]);
                  this.Y = 3.0F;
               }

               int var27 = 621009660 - (char)-17133;
               int var33 = 621009660 - (char)-21491;
               int var39 = (int)var4;
               dev.purxiy.loader.fabric.FabricListener_W.play("SELECT");
               return true;
            }
         }

         float var21 = this.r + 256.0F;
         if (var12 >= var21 - 4.0F && var12 < var21 + 30.0F + 22.0F) {
            int var22 = D(this.W(var6), (char)var8, (short)var9, var10);
            int var23 = (int)(var11 / (this.h / (float)var22));
            if (var23 >= 0 && var23 < m.length) {
               this.b.F.set(m[var23]);
               dev.purxiy.core.setting.ModeSetting var25 = this.b.camoSetting();
               int var31 = 621009660 - (char)-17119;
               int var37 = 621009660 - (char)-28076;
               var25.set("Original");
               int var26 = 621009660 - (char)-17127;
               int var32 = -621009660 - -((char)-22555);
               var37 = (int)var4;
               dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
               return true;
            }

            if (var23 >= m.length && var23 < var22) {
               this.b.camoSetting().select(var23 - m.length + 1);
               int var24 = 621009660 - (char)-17127;
               int var30 = -621009660 - -((char)-22555);
               int var36 = (int)var4;
               dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
               return true;
            }
         }

         if (var12 >= 84.0F && var12 < 266.0F) {
            this.i = true;
            this.M = Float.NaN;
            this.n = var1;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.i) {
         this.k = this.k + (var1 - this.n) * 0.012F;
         this.n = var1;
         this.Y = 6.0F;
      }
   }

   public void mouseUp() {
      this.i = false;
   }
   static {
      long var13 = 35195217572735L;
      String[] var11 = new String[91];
      int var9 = 0;
      String var8 = "KõÜwó®«%)ÀLô\u0015\u0001´ÛÏSÀ\u00943Y\u001eë.ç{\n\u009ak\u0002\u008bw\u008f\n·=Î\u0094SÌZbÿé\u0007°Â\u0016\u0095ºp3\u0013\u0080\u008a+ì0L\u009bö\u0007¦{ü+\u008f3~Q´:\u0003.¥³\nåÈä.ë=#\u0000)H\f\u001a×\u001beO¿\u009bõ« ¿<\bR«¶4ÿ¸\u0007\u0097\u0005«\u008bB\u0091]+É}<^\u0011<\u0087É\u0005\u0091êN\u0019±\u0085¼Î`ñ\rä¸Ç\u007fÎ\u0014K\u0085üàÐ\u0011# ©÷î$JÀ<H0\u0004÷àå\u008b\u001a-\u001aå{\u0080S\u001aÌ\u00859®BiÞ<+\u001b¹ï\bO²¾ö\u009aû\u001d\u0097â\u0087¦UU\u001at\u0015Ò}\u007fþÛ\u0003c2\u0011\u0007¾\u001cY\u0011Z\u009a¡ÙQÖ\u0004¹±\u001b´\b8+8Ë¢!\u009fI\u0006¦¸\u0095!\"Ó\u0005\u0018ä\u0082e\u009b Qòø\u000bí\u0087ø÷LH»ÅEöã£&?V\u0083N¥<öÀMá\fû-PÛ!V\u0081\u0092¨p¤»w¬4\u0014Ò!\u0018Îö|\u0089fÆË\u0081(r-Î´í\u0080á\u008d«M\f\u008e\u0004OÁ\u0080\u001c\u0086\u0016: Õ¥\u0006f\u0017\u009b\u0083I4\bLµoë\u0090\u008bF\u0014\b\u0083\u0001\u008ca¸\u0012ïÂ\u0003#®û\u0004£\u0010X\u0080\u0007\u008f1ÑïF;¨\u0018\u0086öQæ¡¥jhU_×¤\u007f¥\u000fnZ3 A\u0092ô\u0019\u008c\u0003Û|ä\u0004N(þå\b\u001f\u0002\u0005\u001dÝUïÏ\u0007k;\r[\u0099S=\u0007¾\u009fùÆU}_\u0006ÜùíG\u009b\u0080&1`xr@¶w&¤~Å¦\u0093YUíQ÷\u0017¾¦¾ç\u0083¬]Íí¦Ýs\u0088éQ°\u0011\u009c9\u0005¥ä\u0015 -\u0005;å\u001fcÆ\u0006\u0092ª\u0014ç\u0000\u009e\u0007\u000bÿî\u0017Ë\"7\u0006ic\u0096f\u0099¸\t}\u0018Ôú\u0010¬\b ñ\bO@;\u0086\u0093¹àT\u0006½§ÜAíd\b\nk\u000e{ãäÂA,|¢Of\n\u0082u\u0084ø\u0081Âß\u0018\u00075\u0015\u000eè½YÏ\u008dpÎ\u008fÌGÙïÃX\u0093¶Õ[\u0098ùlºÌ \u0004å\u0011\u0004Á\u000e\u0082\u0090\u0004\u0093XìZ\u0005Q:{Û@\u001bí9è\u0019\u008bÓßÐd\u0082\u0005P\u001a°GT7?$´½¶W®c\u0086\u0096\t\t L4g\u008a\t\u0096\u0083\u0004iTÝv\u0006\u001bÄ6fgI\u0007ê¤Y]Wm\u008a\u0005$\u0006êwm\u0006\u008bK>áæÈ\u0005\u0001þ\u0018û¹\u0005¯J¤Õ»\u0005òé\u0007!F\u0007½4·K\u008e«µ\u0004\u0002Ý\u0013´\u0006î°\u009cçqh\bÿPßÃ\u0087¾\u0090·\u0007\t>%\u000eØ\u0007{\u0006ª\u008dÊ»\u0012\u0003\u0006óZ?º\u0005Ã\n'HF\u0083\"b\u0096.\f~\u000bU\u000byVû=\u009f\u00ad|\u0082ô\bDáý\u0006-4\u000f(\u0005\u0092\u0014\tt\u009a\u0013\u008dV\u008aw\u0004?\u001d\u0091Õjql:\u009d\u0011<\u0015ü²\bb¤\u0003\u0082BÛö¦\u0004\u0004¢÷[\u0006\u008e¦\u009e\\ò|\u0007\u0016\u0082]ÿúé¡\fª¨Ë,_»Õ÷ËO2\u0096\n\u001a·á|Ö\u009d\bÑß\u0081\u0004\f\u008c;À\u0007}g\u008f%\u008dbÑ\u0004ºT§v8M¢\u0093ã·&aïñ\u0085~^Î\u001bÓt`DÌn\u009aÏ¢æ\u0094Î\u0001xý6±Ødî\u001e½£ÎG^¶]/P\u001dùÕ¦ÅXô\u000f^\u0097CÃ\u0005-oÊhø\"Ò]ªW\u009d©\u008aeØ·\u009f\u001b³îA^¾8S\u0096\u009e\u001ePµû\u0092¸.\u001f÷º\u0085î»\u0005é\u007fR\t÷\u0006\u001f~¬G´\u001d\u0004É[l9\u0006ès5;\u0018\u0081!&B\u009a6\u001c>ü7Õ\\ëî\u001fÞé2(\u009df\"8\u0088\u0080rvÞ<\u0085Sü-\u0013\u0089\n\"Ë\u0099>\u008a\"\u0001y×ú\u0005\u0085\u0099Bb¾";
      int var10 = "KõÜwó®«%)ÀLô\u0015\u0001´ÛÏSÀ\u00943Y\u001eë.ç{\n\u009ak\u0002\u008bw\u008f\n·=Î\u0094SÌZbÿé\u0007°Â\u0016\u0095ºp3\u0013\u0080\u008a+ì0L\u009bö\u0007¦{ü+\u008f3~Q´:\u0003.¥³\nåÈä.ë=#\u0000)H\f\u001a×\u001beO¿\u009bõ« ¿<\bR«¶4ÿ¸\u0007\u0097\u0005«\u008bB\u0091]+É}<^\u0011<\u0087É\u0005\u0091êN\u0019±\u0085¼Î`ñ\rä¸Ç\u007fÎ\u0014K\u0085üàÐ\u0011# ©÷î$JÀ<H0\u0004÷àå\u008b\u001a-\u001aå{\u0080S\u001aÌ\u00859®BiÞ<+\u001b¹ï\bO²¾ö\u009aû\u001d\u0097â\u0087¦UU\u001at\u0015Ò}\u007fþÛ\u0003c2\u0011\u0007¾\u001cY\u0011Z\u009a¡ÙQÖ\u0004¹±\u001b´\b8+8Ë¢!\u009fI\u0006¦¸\u0095!\"Ó\u0005\u0018ä\u0082e\u009b Qòø\u000bí\u0087ø÷LH»ÅEöã£&?V\u0083N¥<öÀMá\fû-PÛ!V\u0081\u0092¨p¤»w¬4\u0014Ò!\u0018Îö|\u0089fÆË\u0081(r-Î´í\u0080á\u008d«M\f\u008e\u0004OÁ\u0080\u001c\u0086\u0016: Õ¥\u0006f\u0017\u009b\u0083I4\bLµoë\u0090\u008bF\u0014\b\u0083\u0001\u008ca¸\u0012ïÂ\u0003#®û\u0004£\u0010X\u0080\u0007\u008f1ÑïF;¨\u0018\u0086öQæ¡¥jhU_×¤\u007f¥\u000fnZ3 A\u0092ô\u0019\u008c\u0003Û|ä\u0004N(þå\b\u001f\u0002\u0005\u001dÝUïÏ\u0007k;\r[\u0099S=\u0007¾\u009fùÆU}_\u0006ÜùíG\u009b\u0080&1`xr@¶w&¤~Å¦\u0093YUíQ÷\u0017¾¦¾ç\u0083¬]Íí¦Ýs\u0088éQ°\u0011\u009c9\u0005¥ä\u0015 -\u0005;å\u001fcÆ\u0006\u0092ª\u0014ç\u0000\u009e\u0007\u000bÿî\u0017Ë\"7\u0006ic\u0096f\u0099¸\t}\u0018Ôú\u0010¬\b ñ\bO@;\u0086\u0093¹àT\u0006½§ÜAíd\b\nk\u000e{ãäÂA,|¢Of\n\u0082u\u0084ø\u0081Âß\u0018\u00075\u0015\u000eè½YÏ\u008dpÎ\u008fÌGÙïÃX\u0093¶Õ[\u0098ùlºÌ \u0004å\u0011\u0004Á\u000e\u0082\u0090\u0004\u0093XìZ\u0005Q:{Û@\u001bí9è\u0019\u008bÓßÐd\u0082\u0005P\u001a°GT7?$´½¶W®c\u0086\u0096\t\t L4g\u008a\t\u0096\u0083\u0004iTÝv\u0006\u001bÄ6fgI\u0007ê¤Y]Wm\u008a\u0005$\u0006êwm\u0006\u008bK>áæÈ\u0005\u0001þ\u0018û¹\u0005¯J¤Õ»\u0005òé\u0007!F\u0007½4·K\u008e«µ\u0004\u0002Ý\u0013´\u0006î°\u009cçqh\bÿPßÃ\u0087¾\u0090·\u0007\t>%\u000eØ\u0007{\u0006ª\u008dÊ»\u0012\u0003\u0006óZ?º\u0005Ã\n'HF\u0083\"b\u0096.\f~\u000bU\u000byVû=\u009f\u00ad|\u0082ô\bDáý\u0006-4\u000f(\u0005\u0092\u0014\tt\u009a\u0013\u008dV\u008aw\u0004?\u001d\u0091Õjql:\u009d\u0011<\u0015ü²\bb¤\u0003\u0082BÛö¦\u0004\u0004¢÷[\u0006\u008e¦\u009e\\ò|\u0007\u0016\u0082]ÿúé¡\fª¨Ë,_»Õ÷ËO2\u0096\n\u001a·á|Ö\u009d\bÑß\u0081\u0004\f\u008c;À\u0007}g\u008f%\u008dbÑ\u0004ºT§v8M¢\u0093ã·&aïñ\u0085~^Î\u001bÓt`DÌn\u009aÏ¢æ\u0094Î\u0001xý6±Ødî\u001e½£ÎG^¶]/P\u001dùÕ¦ÅXô\u000f^\u0097CÃ\u0005-oÊhø\"Ò]ªW\u009d©\u008aeØ·\u009f\u001b³îA^¾8S\u0096\u009e\u001ePµû\u0092¸.\u001f÷º\u0085î»\u0005é\u007fR\t÷\u0006\u001f~¬G´\u001d\u0004É[l9\u0006ès5;\u0018\u0081!&B\u009a6\u001c>ü7Õ\\ëî\u001fÞé2(\u009df\"8\u0088\u0080rvÞ<\u0085Sü-\u0013\u0089\n\"Ë\u0099>\u008a\"\u0001y×ú\u0005\u0085\u0099Bb¾"
         .length();
      char var7 = '\f';
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var49;
            label65: {
               char[] var32 = var10000.toCharArray();
               int var10003 = var32.length;
               int var12 = 0;
               var49 = var32;
               int _vf_len_1 = var10003;
               char[] var59;
               int var10004;
               if (var10003 <= 1) {
                  var59 = var32;
                  var10004 = var12;
               } else {
                  var49 = var32;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var59 = var32;
                  var10004 = var12;
               }

               while (true) {
                  var59[var10004] = (char)(var59[var10004] ^ switch (var12 % 7) {
                     case 0 -> 65;
                     case 1 -> 58;
                     case 2 -> 27;
                     case 3 -> 93;
                     case 4 -> 103;
                     case 5 -> 112;
                     default -> 49;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var59 = var49;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var59 = var49;
                     var10004 = var12;
                  }
               }
            }

            String var66 = new String(var49).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var66;
                  if ((var17 += var7) >= var10) {
                     ab = var11;
                     bb = new String[91];
                     long[] var4 = new long[27];
                     int var1 = 0;
                     String var2 = "£\u0013ÙbÄ\u0085\u001c\u0091DÝúô\u0007\u0015»\u0085$¯\u001aÜD±pÁß·TÓ\u0007MHJ/\u0011\bµ»\t\u0089eîå\"j¤1\b\u0088\u0082]z\u009c\r\u0012Ou|V§â¨\u0091°\u0099üW\u008d\u0014\u0000\u0089ü\u0002\u0081ü6ëéÛ\u0085ÕSâ\u0087|©\u0012öé\rY\u0097M;¶\u0082V\u0004/\u0086-C7?Ð\u0014\u0011\u0096Û\u000f6°)l`¯Öd-öù\u0001Ü_\u0010·+8Ôë/r\u0088#\u0092D/Z\u001eÞ&#ÁOd\u0001Ê â:Ö/gØÏ\u009eP9°ÏÏ=ùx}¿\bÆ?è\u000b¶÷\u0099i\u008e<»Ú\u0007q\tÛ\u0001Ü\u0081\u001a\n\u000bVG®è5ØÜ<y¯¨p";
                     int var3 = "£\u0013ÙbÄ\u0085\u001c\u0091DÝúô\u0007\u0015»\u0085$¯\u001aÜD±pÁß·TÓ\u0007MHJ/\u0011\bµ»\t\u0089eîå\"j¤1\b\u0088\u0082]z\u009c\r\u0012Ou|V§â¨\u0091°\u0099üW\u008d\u0014\u0000\u0089ü\u0002\u0081ü6ëéÛ\u0085ÕSâ\u0087|©\u0012öé\rY\u0097M;¶\u0082V\u0004/\u0086-C7?Ð\u0014\u0011\u0096Û\u000f6°)l`¯Öd-öù\u0001Ü_\u0010·+8Ôë/r\u0088#\u0092D/Z\u001eÞ&#ÁOd\u0001Ê â:Ö/gØÏ\u009eP9°ÏÏ=ùx}¿\bÆ?è\u000b¶÷\u0099i\u008e<»Ú\u0007q\tÛ\u0001Ü\u0081\u001a\n\u000bVG®è5ØÜ<y¯¨p"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var39 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var39, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var39 = var1++;
                        long var55 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var67 = -1;

                        while (true) {
                           long var100 = var55 ^ var13;
                           switch (var67) {
                              case 0:
                                 var19[var39] = var100;
                                 if (var0 >= var3) {
                                    cb = var4;
                                    db = new Integer[27];
                                    short var20 = 9111;
                                    S = 3;
                                    short var21 = 27191;
                                    d = 32;
                                    short var22 = 11103;
                                    j = -4222985;
                                    short var23 = 26439;
                                    f = 46;
                                    short var24 = 6940;
                                    e = 2;
                                    sF = 312.0F + i(2) + i(3) + 18.0F + 16.0F + 316.0F + 14.0F;
                                    String[] var25 = new String[5];
                                    int var69 = 2039449200 - 7517;
                                    int var101 = -2039449200 - -24543;
                                    int var123 = (int)var13;
                                    var25[0] = "Talon  ·  Counter-Strike";
                                    int var70 = 2039449200 - 7480;
                                    int var102 = 2039449200 - 24915;
                                    var123 = (int)var13;
                                    var25[1] = "Balisong  ·  Counter-Strike";
                                    int var71 = 2039449200 - 7532;
                                    int var103 = 2039449200 - 3938;
                                    var123 = (int)var13;
                                    var25[2] = "Bayonet  ·  Counter-Strike";
                                    int var72 = 2039449200 - 7531;
                                    int var104 = -2039449200 - -24551;
                                    var123 = (int)var13;
                                    var25[3] = "Combat knife  ·  Call of Duty";
                                    int var73 = 2039449200 - 7510;
                                    int var105 = 2039449200 - 15430;
                                    var123 = (int)var13;
                                    var25[4] = "Frost blade  ·  Murder Mystery 2";
                                    sp = var25;
                                    String[] var26 = new String[5];
                                    int var74 = 2039449200 - 7493;
                                    int var106 = -2039449200 - -16019;
                                    var123 = (int)var13;
                                    var26[0] = "TALON";
                                    int var75 = 2039449200 - 7461;
                                    int var107 = 2039449200 - 7737;
                                    var123 = (int)var13;
                                    var26[1] = "BALISONG";
                                    int var76 = 2039449200 - 7513;
                                    int var108 = -2039449200 - -26292;
                                    var123 = (int)var13;
                                    var26[2] = "BAYONET";
                                    int var77 = 2039449200 - 7477;
                                    int var109 = -2039449200 - -((char)-32385);
                                    var123 = (int)var13;
                                    var26[3] = "COMBAT";
                                    int var78 = 2039449200 - 7456;
                                    int var110 = 2039449200 - 12584;
                                    var123 = (int)var13;
                                    var26[4] = "FROST";
                                    A = var26;
                                    String[] var27 = new String[4];
                                    int var79 = 2039449200 - 7479;
                                    int var111 = 2039449200 - 12864;
                                    var123 = (int)var13;
                                    var27[0] = "Signature";
                                    int var80 = 2039449200 - 7514;
                                    int var112 = -2039449200 - -22550;
                                    var123 = (int)var13;
                                    var27[1] = "Obsidian";
                                    int var81 = 2039449200 - 7490;
                                    int var113 = -2039449200 - -2836;
                                    var123 = (int)var13;
                                    var27[2] = "Doppler";
                                    int var82 = 2039449200 - 7466;
                                    int var114 = 2039449200 - 23943;
                                    var123 = (int)var13;
                                    var27[3] = "Gold";
                                    m = var27;
                                    String[] var28 = new String[4];
                                    int var83 = 2039449200 - 7448;
                                    int var115 = -2039449200 - -7789;
                                    var123 = (int)var13;
                                    var28[0] = "Steel";
                                    int var84 = 2039449200 - 7506;
                                    int var116 = 2039449200 - 14596;
                                    var123 = (int)var13;
                                    var28[1] = "Obsidian";
                                    int var85 = 2039449200 - 7529;
                                    int var117 = 2039449200 - 3640;
                                    var123 = (int)var13;
                                    var28[2] = "Amethyst";
                                    int var86 = 2039449200 - 7478;
                                    int var118 = -2039449200 - -13604;
                                    var123 = (int)var13;
                                    var28[3] = "Gold";
                                    s4 = var28;
                                    String[] var29 = new String[4];
                                    int var87 = 2039449200 - 7534;
                                    int var119 = -2039449200 - -25874;
                                    var123 = (int)var13;
                                    var29[0] = "Polished steel with bright, sharpened edges";
                                    int var88 = 2039449200 - 7509;
                                    int var120 = 2039449200 - 30290;
                                    var123 = (int)var13;
                                    var29[1] = "Blackened steel with silver edges";
                                    int var89 = 2039449200 - 7500;
                                    int var121 = -2039449200 - -27743;
                                    var123 = (int)var13;
                                    var29[2] = "Violet anodised steel that glows at the edge";
                                    int var90 = 2039449200 - 7447;
                                    int var122 = 2039449200 - 15222;
                                    var123 = (int)var13;
                                    var29[3] = "Gold-plated steel and warm accents";
                                    C = var29;
                                    B = new int[][]{{-6508865, -2036235}, {-13354164, -7035204}, {-8230966, -4086278}, {-2708905, -7520}};
                                    a = new Matrix4f().translate(0.0F, 0.1F, 0.0F).rotateZ(-0.65F).translate(0.0F, -0.1F, 0.0F);
                                    String[][] var30 = new String[8][];
                                    String[] var91 = new String[3];
                                    int var145 = 2039449200 - 7468;
                                    var91[0] = "draw";
                                    var145 = 2039449200 - 7498;
                                    var91[1] = "Draw";
                                    var145 = 2039449200 - 7501;
                                    var91[2] = "sparkles";
                                    var30[0] = var91;
                                    String[] var92 = new String[3];
                                    var145 = 2039449200 - 7472;
                                    var92[0] = "slash1";
                                    var145 = 2039449200 - 7470;
                                    var92[1] = "Diagonal cut";
                                    var145 = 2039449200 - 7464;
                                    var92[2] = "swords";
                                    var30[1] = var92;
                                    String[] var93 = new String[3];
                                    var145 = 2039449200 - 7474;
                                    var93[0] = "slash2";
                                    var145 = 2039449200 - 7522;
                                    var93[1] = "Rising cut";
                                    var145 = 2039449200 - 7484;
                                    var93[2] = "swords";
                                    var30[2] = var93;
                                    String[] var94 = new String[3];
                                    var145 = 2039449200 - 7445;
                                    var94[0] = "slash3";
                                    var145 = 2039449200 - 7446;
                                    var94[1] = "Sweep";
                                    var145 = 2039449200 - 7484;
                                    var94[2] = "swords";
                                    var30[3] = var94;
                                    String[] var95 = new String[3];
                                    var145 = 2039449200 - 7444;
                                    var95[0] = "crit";
                                    var145 = 2039449200 - 7455;
                                    var95[1] = "Critical";
                                    var145 = 2039449200 - 7523;
                                    var95[2] = "zap";
                                    var30[4] = var95;
                                    String[] var96 = new String[3];
                                    var145 = 2039449200 - 7489;
                                    var96[0] = "thrust";
                                    var145 = 2039449200 - 7481;
                                    var96[1] = "Thrust";
                                    var145 = 2039449200 - 7484;
                                    var96[2] = "swords";
                                    var30[5] = var96;
                                    String[] var97 = new String[3];
                                    var145 = 2039449200 - 7485;
                                    var97[0] = "chop";
                                    var145 = 2039449200 - 7457;
                                    var97[1] = "Chop";
                                    var145 = 2039449200 - 7496;
                                    var97[2] = "pickaxe";
                                    var30[6] = var97;
                                    String[] var98 = new String[3];
                                    var145 = 2039449200 - 7533;
                                    var98[0] = "idle";
                                    var145 = 2039449200 - 7503;
                                    var98[1] = "Flourish";
                                    var145 = 2039449200 - 7519;
                                    var98[2] = "play";
                                    var30[7] = var98;
                                    si = var30;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var39] = var100;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "Ò\u0095þ¬·6\u0082'õ-0\\§\r\u008c®";
                                 var3 = "Ò\u0095þ¬·6\u0082'õ-0\\§\r\u008c®".length();
                                 var0 = 0;
                           }

                           int var41 = var0;
                           var0 += 8;
                           var5 = var2.substring(var41, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var39 = var1++;
                           var55 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var67 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var66;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "æÑ\u00adh\u009cOkÅ\u0006|èÉ¯»\u0097";
                  var10 = "æÑ\u00adh\u009cOkÅ\u0006|èÉ¯»\u0097".length();
                  var7 = '\b';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -25993) & 65535;
      if (bb[var3] == null) {
         char[] var4 = ab[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 95;
            case 1 -> 246;
            case 2 -> 187;
            case 3 -> 76;
            case 4 -> 184;
            case 5 -> 1;
            case 6 -> 144;
            case 7 -> 131;
            case 8 -> 49;
            case 9 -> 214;
            case 10 -> 193;
            case 11 -> 110;
            case 12 -> 204;
            case 13 -> 209;
            case 14 -> 108;
            case 15 -> 25;
            case 16 -> 255;
            case 17 -> 45;
            case 18 -> 142;
            case 19 -> 47;
            case 20 -> 64;
            case 21 -> 173;
            case 22 -> 189;
            case 23 -> 12;
            case 24 -> 233;
            case 25 -> 129;
            case 26 -> 34;
            case 27 -> 247;
            case 28 -> 36;
            case 29 -> 43;
            case 30 -> 26;
            case 31 -> 162;
            case 32 -> 242;
            case 33 -> 126;
            case 34 -> 21;
            case 35 -> 77;
            case 36 -> 89;
            case 37 -> 41;
            case 38 -> 50;
            case 39 -> 20;
            case 40 -> 92;
            case 41 -> 117;
            case 42 -> 211;
            case 43 -> 220;
            case 44 -> 186;
            case 45 -> 239;
            case 46 -> 75;
            case 47 -> 54;
            case 48 -> 11;
            case 49 -> 73;
            case 50 -> 234;
            case 51 -> 44;
            case 52 -> 237;
            case 53 -> 10;
            case 54 -> 56;
            case 55 -> 192;
            case 56 -> 143;
            case 57 -> 107;
            case 58 -> 244;
            case 59 -> 232;
            case 60 -> 156;
            case 61 -> 37;
            case 62 -> 201;
            case 63 -> 40;
            case 64 -> 83;
            case 65 -> 171;
            case 66 -> 161;
            case 67 -> 165;
            case 68 -> 145;
            case 69 -> 119;
            case 70 -> 7;
            case 71 -> 99;
            case 72 -> 52;
            case 73 -> 241;
            case 74 -> 205;
            case 75 -> 106;
            case 76 -> 229;
            case 77 -> 14;
            case 78 -> 190;
            case 79 -> 178;
            case 80 -> 82;
            case 81 -> 195;
            case 82 -> 57;
            case 83 -> 71;
            case 84 -> 206;
            case 85 -> 248;
            case 86 -> 157;
            case 87 -> 9;
            case 88 -> 127;
            case 89 -> 240;
            case 90 -> 87;
            case 91 -> 137;
            case 92 -> 198;
            case 93 -> 58;
            case 94 -> 200;
            case 95 -> 146;
            case 96 -> 253;
            case 97 -> 133;
            case 98 -> 120;
            case 99 -> 158;
            case 100 -> 160;
            case 101 -> 3;
            case 102 -> 62;
            case 103 -> 102;
            case 104 -> 22;
            case 105 -> 121;
            case 106 -> 16;
            case 107 -> 30;
            case 108 -> 67;
            case 109 -> 105;
            case 110 -> 6;
            case 111 -> 85;
            case 112 -> 191;
            case 113 -> 216;
            case 114 -> 251;
            case 115 -> 91;
            case 116 -> 147;
            case 117 -> 66;
            case 118 -> 217;
            case 119 -> 231;
            case 120 -> 135;
            case 121 -> 15;
            case 122 -> 18;
            case 123 -> 17;
            case 124 -> 236;
            case 125 -> 19;
            case 126 -> 109;
            case 127 -> 164;
            case 128 -> 29;
            case 129 -> 103;
            case 130 -> 169;
            case 131 -> 97;
            case 132 -> 101;
            case 133 -> 39;
            case 134 -> 179;
            case 135 -> 69;
            case 136 -> 5;
            case 137 -> 132;
            case 138 -> 13;
            case 139 -> 223;
            case 140 -> 151;
            case 141 -> 63;
            case 142 -> 130;
            case 143 -> 96;
            case 144 -> 227;
            case 145 -> 167;
            case 146 -> 153;
            case 147 -> 177;
            case 148 -> 79;
            case 149 -> 124;
            case 150 -> 55;
            case 151 -> 182;
            case 152 -> 203;
            case 153 -> 38;
            case 154 -> 0;
            case 155 -> 46;
            case 156 -> 74;
            case 157 -> 70;
            case 158 -> 170;
            case 159 -> 68;
            case 160 -> 94;
            case 161 -> 222;
            case 162 -> 197;
            case 163 -> 215;
            case 164 -> 59;
            case 165 -> 148;
            case 166 -> 78;
            case 167 -> 208;
            case 168 -> 150;
            case 169 -> 81;
            case 170 -> 100;
            case 171 -> 235;
            case 172 -> 116;
            case 173 -> 174;
            case 174 -> 118;
            case 175 -> 228;
            case 176 -> 122;
            case 177 -> 252;
            case 178 -> 224;
            case 179 -> 53;
            case 180 -> 33;
            case 181 -> 32;
            case 182 -> 225;
            case 183 -> 230;
            case 184 -> 199;
            case 185 -> 112;
            case 186 -> 60;
            case 187 -> 245;
            case 188 -> 136;
            case 189 -> 139;
            case 190 -> 202;
            case 191 -> 176;
            case 192 -> 238;
            case 193 -> 113;
            case 194 -> 134;
            case 195 -> 249;
            case 196 -> 181;
            case 197 -> 42;
            case 198 -> 154;
            case 199 -> 125;
            case 200 -> 88;
            case 201 -> 219;
            case 202 -> 104;
            case 203 -> 185;
            case 204 -> 128;
            case 205 -> 35;
            case 206 -> 65;
            case 207 -> 93;
            case 208 -> 80;
            case 209 -> 111;
            case 210 -> 4;
            case 211 -> 212;
            case 212 -> 180;
            case 213 -> 168;
            case 214 -> 115;
            case 215 -> 51;
            case 216 -> 221;
            case 217 -> 155;
            case 218 -> 90;
            case 219 -> 2;
            case 220 -> 196;
            case 221 -> 138;
            case 222 -> 159;
            case 223 -> 149;
            case 224 -> 163;
            case 225 -> 254;
            case 226 -> 183;
            case 227 -> 175;
            case 228 -> 172;
            case 229 -> 207;
            case 230 -> 24;
            case 231 -> 213;
            case 232 -> 114;
            case 233 -> 8;
            case 234 -> 140;
            case 235 -> 188;
            case 236 -> 226;
            case 237 -> 23;
            case 238 -> 28;
            case 239 -> 48;
            case 240 -> 166;
            case 241 -> 123;
            case 242 -> 61;
            case 243 -> 98;
            case 244 -> 86;
            case 245 -> 243;
            case 246 -> 27;
            case 247 -> 152;
            case 248 -> 84;
            case 249 -> 72;
            case 250 -> 194;
            case 251 -> 218;
            case 252 -> 31;
            case 253 -> 141;
            case 254 -> 210;
            default -> 250;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6306;
      if (db[var3] == null) {
         db[var3] = (int)(cb[var3] ^ var1);
      }

      return db[var3];
   }

   private static record Inner_n(String E, String z) {
      KnifeModels.Model geometry(int var1) {
         return KnifeModels.get(var1, this.E, this.z);
      }

      @Nullable
      KnifeCamos.Camo camo(int var1) {
         return KnifeCamos.find(var1, this.z);
      }

      public String finish() {
         return this.E;
      }

      public String camo() {
         return this.z;
      }
   }

   private static record Inner_v(String I, String n, @Nullable KnifeDraw2.z a, @Nullable KnifeClip.u z) {
      float duration() {
         return this.a != null ? this.a.duration() : (this.z != null ? this.z.E : 0.0F);
      }

      public String label() {
         return this.I;
      }

      public String icon() {
         return this.n;
      }

      @Nullable
      public KnifeDraw2.z trick() {
         return this.a;
      }

      @Nullable
      public KnifeClip.u clip() {
         return this.z;
      }
   }
}
