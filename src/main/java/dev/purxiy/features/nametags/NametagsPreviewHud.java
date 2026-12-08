package dev.purxiy.features.nametags;

import dev.purxiy.core.asset.AssetMode;
import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.loader.api.ModuleContext;
import dev.purxiy.loader.fabric.mixin.NameTagNameInvoker;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y6;
import dev.purxiy.loader.fabric.module.ModuleListener_T;
import dev.purxiy.gfx.GfxPurxiyHUD;
import dev.purxiy.gfx.font.FontInterRegular;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_11901;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1311;
import net.minecraft.class_1531;
import net.minecraft.class_1542;
import net.minecraft.class_1569;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3988;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_898;
import net.minecraft.class_9064;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public final class NametagsPreviewHud {
   private static final RenderStateDataKey<class_1297> I;
   private static final float z = 0.3F;
   private static final float w = 0.55F;
   private static final float Z = 0.12F;
   private static final float l = 4.0F;
   private static final float F = 0.4F;
   private static final float b = 0.62F;
   private static final float P = 0.05F;
   private static final int C;
   private static final double k = 64.0;
   private static final double e = 0.9925;
   private static final int E;
   private static final Matrix4f A;
   private static final Vector4f y;
   private static float D;
   private static double U;
   private static double V;
   private static double G;
   private static float o;
   private static float x;
   private static float m;
   private static boolean p;
   private static final List<NametagsPreviewHud.Inner_p> H;
   private static final Int2ObjectOpenHashMap<NametagsPreviewHud.Inner_v> q;
   private static final List<NametagsPreviewHud.Inner_k> u;
   private static final List<NametagsPreviewHud.Inner_d> R;
   private static final List<NametagsPreviewHud.Inner_n> f;
   private static final List<NametagsPreviewHud.Inner_n> M;
   @Nullable
   private static class_638 i;
   private static long n;
   private static float W;
   private static int J;
   private static boolean K;
   private static double Y;
   private static double a;
   private static double t;
   private static double X;
   private static int r;
   private static int h;
   private static final Set<class_10017> B;
   static NameTagsModule c;
   private static ModuleContext v;
   private static int Q;
   private static int g;
   private static final String[] d;
   private static final String[] j;
   private static final long[] s;
   private static final Integer[] L;

   private NametagsPreviewHud() {
   }

   private static NameTagsModule w() {
      return c;
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      H.clear();
      p = w().enabled();
      if (p) {
         A.set(var2).mul(var1);
         D = Math.abs(var2.m11());
         class_243 var3 = var0.method_71156();
         U = var3.field_1352;
         V = var3.field_1351;
         G = var3.field_1350;
         Vector3fc var4 = var0.method_19335();
         o = var4.x();
         x = var4.y();
         m = var4.z();
      }
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      long var2 = 47149178079174L;
      long var10001 = var2 ^ 378347056569L;
      int var4 = (int)((var2 ^ 378347056569L) >>> 48);
      int var5 = (int)((var2 ^ 378347056569L) << 16 >>> 48);
      int var6 = (int)(var10001 << 32 >>> 32);
      boolean var7 = p && var1.field_53337 != null && U(var0, (short)var4, (char)var5, var6);
      if (var7 || var1.getData(I) != null) {
         B.add(var1);
         var1.setData(I, var7 ? var0 : null);
      }
   }

   private static boolean U(class_1297 var0, short var1, char var2, int var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32;
      NameTagsModule var7 = w();
      boolean var6 = false;
      class_1297 var10000 = var0;
      if (!var6) {
         boolean var8 = var0 instanceof class_11890;
         if (var3 > 0) {
            return var8;
         }

         if (var8) {
            return true;
         }

         var10000 = var0;
      }

      boolean var9 = var10000 instanceof class_1542;
      boolean var10001 = var6;
      if (var3 < 0) {
         if (!var6) {
            if (var9) {
               boolean var12 = var7.r.is(a(-784453950 - -((char)-2912), -784453950 - -((char)-10982), (int)var4));
               if (!var6) {
                  var12 = !var12;
               }

               return var12;
            }

            var9 = var7.n.enabled();
         }

         var10001 = var6;
      }

      if (!var10001) {
         if (!var9) {
            return false;
         }

         if (var6) {
            return var6 ? var0 instanceof class_1531 : !(var0 instanceof class_1531);
         }

         var9 = var0 instanceof class_1309;
      }

      if (!var9) {
         return false;
      } else {
         return var6 ? var0 instanceof class_1531 : !(var0 instanceof class_1531);
      }
   }

   public static boolean capture(class_10017 var0, class_4587 var1) {
      class_1297 var2 = (class_1297)var0.getData(I);
      if (var2 == null || !p) {
         return false;
      } else if (var2 instanceof class_1542) {
         return true;
      } else {
         class_243 var3 = var0.field_53338;
         class_2561 var4 = var0.field_53337;
         if (var3 != null && var4 != null) {
            class_10055 var5 = var0 instanceof class_10055 var6 ? var6 : null;
            float var8 = var5 != null && var5.field_62758 ? 0.25F : 0.0F;
            Vector3f var7 = var1.method_23760()
               .method_23761()
               .transformPosition((float)var3.field_1352, (float)var3.field_1351 + var8, (float)var3.field_1350, new Vector3f());
            H.add(
               new NametagsPreviewHud.Inner_p(
                  var2,
                  U + (double)var7.x,
                  V + (double)var7.y,
                  G + (double)var7.z,
                  var4,
                  var5 != null ? var5.field_53525 : null,
                  !var0.field_53334,
                  var5 != null ? var5.field_53520.comp_1626().comp_3627() : null
               )
            );
            return true;
         } else {
            return true;
         }
      }
   }

   public static boolean showOwn(class_1309 var0) {
      NameTagsModule var3 = w();
      if (var3.enabled() && var3.V.enabled()) {
         class_310 var4 = class_310.method_1551();
         if (var0 == var4.field_1724
            && var0 == var4.method_1560()
            && !var4.field_1690.method_31044().method_31034()
            && class_310.method_1498()
            && !var0.method_5767()) {
            if (!dev.purxiy.loader.fabric.module.ModuleListener_T.claimed("preview-hud")) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean bounds(class_1297 var0, float[] var1) {
      NametagsPreviewHud.Inner_v var2 = (NametagsPreviewHud.Inner_v)q.get(var0.method_5628());
      if (var2 != null && var2.d == var0 && dev.purxiy.gfx.GfxPurxiyHUD.get().frame() - var2.W <= 1L) {
         var1[0] = var2.f;
         var1[1] = var2.R;
         var1[2] = var2.T;
         var1[3] = var2.N;
         return true;
      } else {
         return false;
      }
   }

   public static void clear() {
      q.clear();
      u.clear();
      H.clear();
      R.clear();
   }

   public static void render() {
      long var0 = 122738940906443L;
      long var2 = var0 ^ 15766512258501L;
      long var4 = var0 ^ 123944882241067L;
      long var6 = var0 ^ 65974924911046L;
      boolean var8 = p;
      p = false;
      class_310 var9 = class_310.method_1551();
      class_638 var10 = var9.field_1687;
      if (var8 && var10 != null) {
         if (var10 != i) {
            clear();
            i = var10;
         }

         long var11 = System.nanoTime();
         float var13 = n == 0L ? 0.0F : Math.min(0.1F, (float)(var11 - n) / 1.0E9F);
         n = var11;
         W += var13;
         J = 48;
         NameTagsModule var14 = w();
         float var15 = var9.method_61966().method_60637(true);
         dev.purxiy.gfx.GfxAlphaDepth var16 = dev.purxiy.gfx.GfxPurxiyHUD.get().worldCanvas();
         J(var10, var14, var13, var15, var4);
         A(var10, var14, var2, var13, var15);
         H.clear();
         long var17 = System.nanoTime();
         if (!var9.field_1690.field_1842) {
            GfxPurxiyHUD var19 = dev.purxiy.gfx.GfxPurxiyHUD.get();
            var19.beginWorld();
            float var20 = var16.width();
            float var21 = var16.height();
            R.clear();
            ObjectIterator var22 = q.values().iterator();

            while (var22.hasNext()) {
               NametagsPreviewHud.Inner_v var23 = (NametagsPreviewHud.Inner_v)var22.next();
               var23.place(var20, var21, var14);
            }

            for (NametagsPreviewHud.Inner_k var29 : u) {
               var29.place(var20, var21, var14);
            }

            if (!R.isEmpty()) {
               R.sort(Comparator.<NametagsPreviewHud.Inner_d>comparingDouble(var0x -> (double)var0x.p).reversed());
               TagPainter.Look var27 = var14.look();
               float var30 = var14.C.floatValue();

               for (NametagsPreviewHud.Inner_d var25 : R) {
                  var25.draw(var16, var27, var30);
               }
            }

            long var28 = System.nanoTime();
            var19.flushWorld();
            if (!R.isEmpty()) {
               metric("drawn");
            }

            if (K) {
               q(var11, var17, var28, var6);
            }
         }
      } else {
         if (!q.isEmpty() || !u.isEmpty()) {
            clear();
         }
      }
   }

   private static void J(class_638 var0, NameTagsModule var1, float var2, float var3, long var4) {
      NametagsPreviewHud.Inner_v var18 = null;
      long var6 = var4 ^ 126192663530433L;
      long var8 = var4 ^ 95399897485681L;
      Iterator var11 = H.iterator();
      boolean var10 = false;

      label81:
      while (true) {
         boolean var10000 = var11.hasNext();

         while (var10000) {
            NametagsPreviewHud.Inner_p var12 = (NametagsPreviewHud.Inner_p)var11.next();
            if (var10) {
               break label81;
            }

            Object var16 = var12;
            if (!var10) {
               label87: {
                  var10000 = U(var6, var12.j, var1);
                  if (var4 >= 1L) {
                     if (var10000) {
                        break label87;
                     }

                     var10000 = var10;
                  }

                  if (var4 < 1L) {
                     continue;
                  }

                  if (!var10000) {
                     continue label81;
                  }
               }

               var16 = q.get(var12.j.method_5628());
            }

            label62: {
               NametagsPreviewHud.Inner_v var13;
               label61: {
                  var13 = (NametagsPreviewHud.Inner_v)var16;
                  if (!var10) {
                     NametagsPreviewHud.Inner_v var17 = var13;
                     if (var4 >= 1L) {
                        if (var13 != null) {
                           var18 = var13;
                           if (var10) {
                              break label62;
                           }

                           if (var13.d == var12.j) {
                              break label61;
                           }
                        }

                        var17 = new NametagsPreviewHud.Inner_v(var12.j);
                     }

                     var13 = var17;
                  }

                  q.put(var12.j.method_5628(), var13);
               }

               var18 = var13;
            }

            var18.submit(var12, var1, var3);
            if (!var10) {
               continue label81;
            }
            break;
         }

         if (var4 > 0L) {
            O(var0, var8, var1, var3);
         }
         break;
      }

      ObjectIterator var14 = q.int2ObjectEntrySet().fastIterator();

      while (var14.hasNext()) {
         NametagsPreviewHud.Inner_v var15 = (NametagsPreviewHud.Inner_v)((Entry)var14.next()).getValue();
         boolean var19 = var15.update(var0, var1, var2, var3);
         if (var4 >= 1L) {
            if (!var19) {
               var14.remove();
            }

            var19 = var10;
         }

         if (var19) {
            break;
         }
      }
   }

   private static void O(class_638 var0, long var1, NameTagsModule var3, float var4) {
      class_1297 var29 = null;
      short var39 = 0;
      NameTagNameInvoker var33 = null;
      class_11901 var35 = null;
      float var37 = 0.0F;
      long var10001 = var1 ^ 109292362075886L;
      int var5 = (int)((var1 ^ 109292362075886L) >>> 48);
      int var6 = (int)((var1 ^ 109292362075886L) << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      class_310 var9 = class_310.method_1551();
      byte var8 = 0;
      class_1297 var10 = var9.method_1560();
      class_898 var11 = var9.method_1561();
      double var12 = var3.I.get();
      double var14 = var12 * var12;
      Iterator var16 = var0.method_18112().iterator();

      while (true) {
         label209:
         while (true) {
            int var10000 = ((var16.hasNext()) ? 1 : 0);

            class_1297 var17;
            double var18;
            NametagsPreviewHud.Inner_v var20;
            byte var21;
            class_2561 var23;
            class_243 var24;
            while (true) {
               while (true) {
                  while (true) {
                     while (true) {
                        while (true) {
                           if (var10000 == 0) {
                              break label209;
                           }

                           var17 = (class_1297)var16.next();
                           var29 = var17;
                           var39 = var8;
                           if (var1 > 1L) {
                              if (var8 == 0) {
                                 if (var17 == var10) {
                                    continue label209;
                                 }

                                 var29 = var17;
                              }

                              var39 = var8;
                           }

                           if (var1 < 0L) {
                              break;
                           }

                           if (var39 == 0) {
                              var10000 = ((var29 instanceof class_1542) ? 1 : 0);
                              if (var1 < 0L) {
                                 continue;
                              }

                              if (var10000 != 0) {
                                 continue label209;
                              }

                              var29 = var17;
                           }

                           var39 = var8;
                           break;
                        }

                        if (var1 > 0L) {
                           if (var39 != 0) {
                              break;
                           }

                           var39 = (short)var5;
                        }

                        label220: {
                           var10000 = ((U(var29, var39, (char)var6, var7)) ? 1 : 0);
                           if (var1 > 1L) {
                              if (var10000 != 0) {
                                 break label220;
                              }

                              var10000 = var8;
                           }

                           if (var1 <= 0L) {
                              continue;
                           }

                           if (var10000 == 0) {
                              continue label209;
                           }
                        }

                        var29 = var17;
                        break;
                     }

                     label172: {
                        label171: {
                           var18 = var29.method_5649(U, V, G);
                           var20 = (NametagsPreviewHud.Inner_v)q.get(var17.method_5628());
                           NametagsPreviewHud.Inner_v var30 = var20;
                           if (var8 == 0) {
                              if (var20 == null) {
                                 break label171;
                              }

                              var30 = var20;
                           }

                           if (var30.d == var17) {
                              var10000 = (byte)1;
                              break label172;
                           }
                        }

                        var10000 = (byte)0;
                     }

                     var21 = (byte)(var10000);
                     double var41;
                     var10000 = (var41 = var18 - var14) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
                     byte var40 = var8;
                     if (var1 >= 1L) {
                        if (var8 == 0) {
                           if (var10000 > 0) {
                              continue label209;
                           }

                           var10000 = var21;
                        }

                        var40 = var8;
                     }

                     if (var40 == 0) {
                        if (var10000 == 0) {
                           break;
                        }

                        var10000 = ((var20.O) ? 1 : 0);
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var10000 = var8;
                     if (var1 > 1L) {
                        if (var8 == 0) {
                           continue label209;
                        }
                        break;
                     }
                  }

                  NameTagNameInvoker var22 = (NameTagNameInvoker)(Object)var11.method_3953(var17);
                  var33 = var22;
                  if (var8 != 0) {
                     break;
                  }

                  label221: {
                     var10000 = ((var22.purxiy$shouldShowName(var17, var18)) ? 1 : 0);
                     if (var1 >= 0L) {
                        if (var10000 != 0) {
                           break label221;
                        }

                        var10000 = var8;
                     }

                     if (var1 < 1L) {
                        continue;
                     }

                     if (var10000 == 0) {
                        continue label209;
                     }
                  }

                  var33 = var22;
                  break;
               }

               var23 = var33.purxiy$nameTag(var17);
               var24 = var17.method_56072().method_55675(class_9064.field_47745, 0, var17.method_61415(var4));
               if (var23 == null) {
                  continue label209;
               }

               if (var24 != null) {
                  break;
               }

               var10000 = var8;
               if (var1 > 1L) {
                  if (var8 == 0) {
                     continue label209;
                  }
                  break;
               }
            }

            label139: {
               class_1297 var34 = var17;
               if (var8 == 0) {
                  if (!(var17 instanceof class_11901)) {
                     var35 = null;
                     break label139;
                  }

                  var34 = var17;
               }

               class_11901 var26 = (class_11901)var34;
               var35 = var26;
            }

            class_11901 var25;
            class_2561 var28;
            label128: {
               label127: {
                  var25 = var35;
                  var28 = var25 != null && var18 < 100.0 ? var25.method_74193() : null;
                  class_11901 var36 = var25;
                  if (var8 == 0) {
                     if (var25 == null) {
                        break label127;
                     }

                     var36 = var25;
                  }

                  if (var36.method_74194()) {
                     var37 = 0.25F;
                     break label128;
                  }
               }

               var37 = 0.0F;
            }

            float var27;
            label119: {
               label222: {
                  var27 = var37;
                  byte var38 = var8;
                  if (var1 >= 0L) {
                     if (var8 != 0) {
                        break label222;
                     }

                     var38 = var21;
                  }

                  if (var38 != 0) {
                     break label119;
                  }

                  var20 = new NametagsPreviewHud.Inner_v(var17);
               }

               q.put(var17.method_5628(), var20);
            }

            var20.submit(
               new NametagsPreviewHud.Inner_p(
                  var17,
                  class_3532.method_16436((double)var4, var17.field_6038, var17.method_23317()) + var24.field_1352,
                  class_3532.method_16436((double)var4, var17.field_5971, var17.method_23318()) + var24.field_1351 + (double)var27,
                  class_3532.method_16436((double)var4, var17.field_5989, var17.method_23321()) + var24.field_1350,
                  MixinListener_Y6.name(var17, var23),
                  var28,
                  !var17.method_21751(),
                  var25 != null ? var25.method_52814().comp_1626().comp_3627() : null
               ),
               var3,
               var4
            );
            if (var8 != 0) {
               break;
            }
         }

         if (var1 > 0L) {
            return;
         }
      }
   }

   private static boolean U(long var0, class_1297 var2, NameTagsModule var3) {
      double var5 = var3.I.get();
      boolean var4 = false;
      double var7;
      int var10000 = (var7 = var2.method_5649(U, V, G) - var5 * var5) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
      if (!var4) {
         var10000 = var10000 <= 0 ? 1 : 0;
      }

      return var10000 != 0;
   }

   private static int U(long var0, NameTagsModule var2) {
      boolean var3 = false;
      int var10000 = dev.purxiy.loader.fabric.bridge.MixinListener_F.generation() * a(1826, 3673036625946573273L ^ var0);
      if (var0 > 0L) {
         var10000 *= a(29217, 4183276056124886235L ^ var0);
      }

      int var10001 = (var2.Q.enabled() ? 1 : 0) * a(29217, 4183276056124886235L ^ var0);
      if (var0 >= 1L) {
         var10000 += var10001;
         var10001 = ((var2.f.is(a(942000090 + (char)-11418, 942131160 - (char)-8856, (int)var0))) ? 1 : 0);
      }

      return var10000 + (var10001 != 0 ? 1 : 0);
   }

   private static float W(NameTagsModule var0, long var1) {
      int var10000;
      String var4 = var0.F.get();
      byte var5 = -1;
      boolean var3 = false;
      var10000 = var4.hashCode();
      label39:
      if (!var3) {
         label42: {
            switch (var10000) {
               case 2249058:
                  var10000 = ((var4.equals(a(339995580 - 29609, 339995580 - (char)-21409, (int)var1))) ? 1 : 0);
                  if (var3) {
                     break label39;
                  }

                  if (var10000 == 0) {
                     break label42;
                  }

                  var10000 = 0;
                  if (var1 <= 1L) {
                     break;
                  }

                  var5 = 0;
                  if (!var3) {
                     break label42;
                  }
               case 2576157:
                  var10000 = ((var4.equals(a(339995580 - 29613, 339995580 - (char)-16937, (int)var1))) ? 1 : 0);
                  break;
               default:
                  break label42;
            }

            if (var3) {
               break label39;
            }

            if (var10000 != 0) {
               var5 = 1;
            }
         }

         var10000 = var5;
      }
      return switch (var10000) {
         case 0 -> 0.0F;
         case 1 -> 1.0F;
         default -> 0.4F;
      };
   }
   private static void A(class_638 var0, NameTagsModule var1, long var2, float var4, float var5) {
      long var10001 = var2 ^ 125344920760878L;
      int var6 = (int)((var2 ^ 125344920760878L) >>> 32);
      int var7 = (int)((var2 ^ 125344920760878L) << 32 >>> 40);
      int var8 = (int)(var10001 << 56 >>> 56);
      Iterator var10 = u.iterator();
      boolean var9 = false;

      NametagsPreviewHud.Inner_k var10000;
      while (true) {
         if (var10.hasNext()) {
            var10000 = (NametagsPreviewHud.Inner_k)var10.next();
            if (var9) {
               break;
            }

            NametagsPreviewHud.Inner_k var11 = var10000;
            var11.Y = false;
            if (!var9) {
               continue;
            }
         }

         int var13 = -1884917670 + -((char)-24233);
         if (!var1.r.is("Off")) {
            n(var0, var1, var5, var6, var7, (byte)var8);
         }

         var10 = u.iterator();
         if (!var10.hasNext()) {
            return;
         }

         var10000 = (NametagsPreviewHud.Inner_k)var10.next();
         break;
      }

      while (true) {
         NametagsPreviewHud.Inner_k var12 = var10000;
         if (!var12.update(var0, var1, var4)) {
            var10.remove();
         }

         if (var9 || !var10.hasNext()) {
            return;
         }

         var10000 = (NametagsPreviewHud.Inner_k)var10.next();
      }
   }
   private static void n(class_638 var0, NameTagsModule var1, float var2, int var3, int var4, byte var5) {
      List<NametagsPreviewHud.Inner_n> var50 = null;
      NametagsPreviewHud.Inner_n var51 = null;
      byte var52 = 0;
      int var55 = 0;
      byte var57 = 0;
      long var6 = (long)var3 << 32 | (long)var4 << 40 >>> 32 | (long)var5 << 56 >>> 56;
      long var8 = var6 ^ 18658136957960L;
      int var10 = (int)((var6 ^ 87139320238029L) >>> 56);
      long var11 = (var6 ^ 87139320238029L) << 8 >>> 8;
      double var14 = var1.o.get();
      double var16 = var14 * var14;
      byte var13 = 0;
      M.addAll(f);
      f.clear();
      Iterator var18 = var0.method_18112().iterator();

      List var53;
      label271:
      while (true) {
         byte var10000 = ((var18.hasNext()) ? (byte)1 : (byte)0);

         while (true) {
            label266:
            if (var10000 != 0) {
               class_1297 var19 = (class_1297)var18.next();
               if (var13 != 0) {
                  break;
               }

               class_1297 var47 = var19;
               if (var13 == 0) {
                  var10000 = ((var19 instanceof class_1542) ? (byte)1 : (byte)0);
                  if (var4 <= 0) {
                     continue;
                  }

                  if (var10000 == 0) {
                     continue label271;
                  }

                  var47 = var19;
               }

               class_1542 var20 = (class_1542)var47;
               class_1542 var48 = var20;
               if (var13 == 0) {
                  var10000 = ((var20.method_31481()) ? (byte)1 : (byte)0);
                  if (var5 < 0) {
                     continue;
                  }

                  if (var10000 != 0) {
                     continue label271;
                  }

                  var48 = var20;
               }

               label279: {
                  var10000 = ((var48.method_6983().method_7960()) ? (byte)1 : (byte)0);
                  if (var4 >= 0) {
                     if (var10000 == 0) {
                        break label279;
                     }

                     var10000 = var13;
                  }

                  if (var4 < 0) {
                     continue;
                  }

                  if (var10000 == 0) {
                     continue label271;
                  }
               }

               double var21;
               double var23;
               double var25;
               double var33;
               label254: {
                  label280: {
                     var21 = class_3532.method_16436((double)var2, var20.field_6014, var20.method_23317());
                     var23 = class_3532.method_16436((double)var2, var20.field_6036, var20.method_23318());
                     var25 = class_3532.method_16436((double)var2, var20.field_5969, var20.method_23321());
                     double var27 = var21 - U;
                     double var29 = var23 - V;
                     double var31 = var25 - G;
                     var33 = var27 * var27 + var29 * var29 + var31 * var31;
                     double var59;
                     int var49 = (var59 = var33 - var16) == 0.0 ? 0 : (var59 < 0.0 ? -1 : 1);
                     if (var13 == 0) {
                        if (var49 > 0) {
                           var10000 = var13;
                           if (var4 <= 0) {
                              continue;
                           }

                           if (var13 == 0) {
                              continue label271;
                           }
                        }

                        var50 = M;
                        if (var13 != 0) {
                           break label280;
                        }

                        var49 = ((M.isEmpty()) ? 1 : 0);
                     }

                     if (var49 != 0) {
                        var51 = new NametagsPreviewHud.Inner_n();
                        break label254;
                     }

                     var51 = (NametagsPreviewHud.Inner_n)M.removeLast();
                     break label254;
                  }

                  var51 = (NametagsPreviewHud.Inner_n)(Object)var50;
               }

               NametagsPreviewHud.Inner_n var35 = var51;
               var35.W = var20.method_6983();
               var35.p = var21;
               var35.x = var23;
               var35.H = var25;
               var35.y = var33;
               var52 = ((f.add(var35)) ? (byte)1 : (byte)0);
               label243:
               if (var3 > 0) {
                  if (f.size() == a(21492, 7679076694895561572L ^ var6)) {
                     var52 = var13;
                     if (var4 < 0) {
                        break label243;
                     }

                     if (var13 == 0) {
                        break label266;
                     }
                  }

                  var52 = var13;
               }

               if (var52 == 0) {
                  continue label271;
               }
            }

            if (var4 >= 0) {
               var53 = f;
               if (var13 != 0) {
                  break label271;
               }

               if (f.isEmpty()) {
                  return;
               }

               f.sort(Comparator.comparingDouble(var0x -> var0x.y));
            }
            break;
         }

         var53 = f;
         break;
      }

      int var36 = var53.size();
      double[] var37 = new double[var36];
      double[] var38 = new double[var36];
      double[] var39 = new double[var36];
      int[] var22 = new int[var36];
      int var40 = 0;

      int var41;
      label210: {
         label283: {
            label284: {
               label207: {
                  while (true) {
                     if (var40 < var36) {
                        NametagsPreviewHud.Inner_n var24 = f.get(var40);
                        byte var54 = var13;
                        if (var5 > 0) {
                           var37[var40] = var24.p;
                           var38[var40] = var24.x;
                           var39[var40] = var24.H;
                           if (var13 != 0) {
                              break;
                           }

                           var40++;
                           var54 = var13;
                        }

                        if (var54 == 0) {
                           continue;
                        }
                     }

                     if (var5 > 0) {
                        var55 = ((var1.O.enabled()) ? 1 : 0);
                        if (var13 != 0) {
                           break label207;
                        }

                        if (var55 != 0) {
                           int var56 = dev.purxiy.features.nametags.NametagsHelper_W.cluster(var37, var38, var39, var36, 1.25, var22);
                           if (var5 < 0) {
                              var41 = var56;
                              break label283;
                           }

                           var40 = var56;
                           if (var13 == 0) {
                              break label284;
                           }
                        }
                     }
                     break;
                  }

                  var55 = 0;
               }

               var41 = var55;

               label188:
               while (true) {
                  if (var41 < var36) {
                     var22[var41] = var41;
                  } else if (var3 >= 0) {
                     break;
                  }

                  while (true) {
                     var57 = var13;
                     if (var4 < 0) {
                        break label210;
                     }

                     if (var13 != 0) {
                        break label283;
                     }

                     var41++;
                     if (var13 == 0) {
                        break;
                     }

                     if (var3 >= 0) {
                        break label188;
                     }
                  }
               }

               var40 = var36;
            }

            var41 = -1;
         }

         var57 = ((var1.r.is(a(-1394846940 + -5633, -1394846940 + -1646, (int)var6))) ? (byte)1 : (byte)0);
      }

      label166:
      if (var13 == 0) {
         if (var57 != 0) {
            var57 = (byte)(var40);
            if (var4 > 0) {
               if (var13 != 0) {
                  break label166;
               }

               var41 = C(var40, var22, var8, var36);
               var57 = (byte)(var41);
            }

            if (var57 < 0) {
               return;
            }
         }

         var57 = 0;
      }

      int var42 = var57;

      label156:
      while (true) {
         int var58 = var42;

         label154:
         while (true) {
            int var10001;
            if (var58 < var40) {
               var58 = var41;
               var10001 = var13;
            } else {
               if (var3 >= 0) {
                  return;
               }

               var58 = var41;
               var10001 = var13;
            }

            while (true) {
               label150:
               while (true) {
                  label148: {
                     if (var3 >= 0) {
                        if (var10001 == 0) {
                           if (var58 < 0) {
                              break label148;
                           }

                           var58 = var42;
                           var10001 = var41;
                        } else {
                           var10001 = var41;
                        }
                     }

                     if (var58 != var10001) {
                        if (var3 <= 0) {
                           if (var13 == 0) {
                              continue label156;
                           }
                           break;
                        }

                        if (var13 == 0) {
                           var42++;
                           if (var13 == 0) {
                              continue label156;
                           }
                           break;
                        }
                     }
                  }

                  double var26 = 0.0;
                  double var28 = 0.0;
                  double var30 = -Double.MAX_VALUE;
                  int var32 = 0;
                  int var45 = 0;

                  while (var45 < var36) {
                     var58 = var22[var45];
                     if (var13 != 0) {
                        continue label154;
                     }

                     var10001 = var42;
                     if (var5 < 0) {
                        continue label150;
                     }

                     if (var58 == var42) {
                        var26 += var37[var45];
                        var28 += var39[var45];
                        var30 = Math.max(var30, var38[var45]);
                        var32++;
                     }

                     var45++;
                     if (var13 != 0) {
                        break;
                     }
                  }

                  var26 /= (double)var32;
                  var28 /= (double)var32;
                  if (var4 <= 0) {
                     return;
                  }

                  NametagsPreviewHud.Inner_k var46 = N(var26, (byte)var10, var30, var28, var11);
                  var46.c = var26;
                  var46.X = var30 + 0.55F;
                  var46.T = var28;
                  var46.k = var30;
                  var46.Y = true;
                  var46.fill(var42, var22, var36, var1);
                  var42++;
                  if (var13 == 0) {
                     continue label156;
                  }
                  break;
               }

               if (var3 >= 0) {
                  return;
               }

               var58 = var41;
               var10001 = var13;
            }
         }
      }
   }
   private static int C(int var0, int[] var1, long var2, int var4) {
      Object var22 = null;
      byte var23 = 0;
      int var6 = -1;
      byte var5 = 0;
      double var7 = 0.9925;
      int var9 = 0;

      label110:
      while (true) {
         int var10000 = var9;

         while (true) {
            int var10;
            if (var10000 < var0) {
               if (var5 != 0) {
                  return 0;
               }

               var10 = 0;
            } else {
               if (var2 >= 0L) {
                  return var6;
               }

               if (var5 != 0) {
                  return 0;
               }

               var10 = 0;
            }

            label106:
            while (true) {
               if (var10 < var4) {
                  label96: {
                     label117: {
                        var22 = var1;
                        if (var2 > 0L) {
                           if (var5 != 0) {
                              break label117;
                           }

                           var10000 = var1[var10];
                           if (var5 != 0) {
                              break;
                           }
                        } else {
                           var10000 = var1[var5];
                           if (var5 != 0) {
                              break;
                           }
                        }

                        if (var2 < 1L) {
                           if (var9 != 0) {
                              return var10000;
                           }

                           var10 = var10000;
                           continue;
                        }

                        if (var10000 != var9) {
                           if (var5 == 0) {
                              var10++;
                              var23 = var5;
                              break label96;
                           }

                           var22 = f.get(var10);
                        } else {
                           var22 = f.get(var10);
                        }
                     }

                     NametagsPreviewHud.Inner_n var11 = (NametagsPreviewHud.Inner_n)(Object)var22;
                     var23 = var5;
                     if (var2 >= 1L) {
                        double var12 = var11.p - U;
                        double var14 = var11.x + 0.2 - V;
                        double var16 = var11.H - G;
                        double var18 = Math.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
                        if (var5 == 0) {
                           double var20 = (var12 * (double)o + var14 * (double)x + var16 * (double)m) / Math.max(1.0E-6, var18);
                           if (var2 >= 1L) {
                              if (var20 > var7) {
                                 var7 = var20;
                                 var6 = var9;
                              }
                           } else {
                              var6 = var9;
                           }

                           var10++;
                           var23 = var5;
                        } else {
                           var23 = var5;
                        }
                     }
                  }

                  if (var23 == 0) {
                     continue;
                  }
               }

               while (var2 <= 1L) {
                  if (var5 == 0) {
                     continue label106;
                  }
               }

               var9++;
               if (var5 == 0) {
                  continue label110;
               }

               if (var2 >= 0L) {
                  return var6;
               }

               if (var5 != 0) {
                  return 0;
               }

               var10 = 0;
            }
         }
      }
   }

   private static NametagsPreviewHud.Inner_k N(double var0, byte var2, double var3, double var5, long var7) {
      byte var27 = 0;
      NametagsPreviewHud.Inner_k var12 = null;
      double var13 = 2.25;
      byte var11 = 0;
      Iterator var15 = u.iterator();

      NametagsPreviewHud.Inner_k var25;
      label81:
      while (true) {
         byte var10000 = ((var15.hasNext()) ? (byte)1 : (byte)0);

         label86: {
            byte var10001;
            label77: {
               while (true) {
                  if (var10000 != 0) {
                     var25 = (NametagsPreviewHud.Inner_k)var15.next();
                     var10001 = var11;
                     if (var2 < 0) {
                        break label77;
                     }

                     if (var11 != 0) {
                        break;
                     }

                     NametagsPreviewHud.Inner_k var16 = var25;
                     var25 = var16;
                     if (var11 == 0) {
                        label90: {
                           var10000 = ((var16.Y) ? (byte)1 : (byte)0);
                           if (var2 >= 0) {
                              if (!var16.Y) {
                                 break label90;
                              }

                              var10000 = var11;
                           }

                           if (var7 <= 1L) {
                              continue;
                           }

                           if (var10000 == 0) {
                              continue label81;
                           }
                        }

                        var25 = var16;
                     }

                     label61: {
                        label60: {
                           label91: {
                              double var17 = var25.c - var0;
                              var27 = var11;
                              double var19 = var16.k - var3;
                              double var21 = var16.T - var5;
                              double var23 = var17 * var17 + var19 * var19 + var21 * var21;
                              if (var7 >= 1L) {
                                 if (var11 != 0) {
                                    break label91;
                                 }

                                 double var28;
                                 var27 = (byte)((var28 = var23 - var13) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1));
                              }

                              if (var7 <= 1L) {
                                 break label61;
                              }

                              if (var27 >= 0) {
                                 break label60;
                              }

                              var13 = var23;
                           }

                           var12 = var16;
                        }

                        var27 = var11;
                     }

                     if (var27 == 0) {
                        continue label81;
                     }
                  }

                  if (var7 < 1L) {
                     break label86;
                  }

                  var25 = var12;
                  break;
               }

               var10001 = var11;
            }

            if (var10001 != 0) {
               break;
            }

            if (var25 == null) {
               var12 = new NametagsPreviewHud.Inner_k();
               u.add(var12);
            }
         }

         var25 = var12;
         break;
      }

      return var25;
   }

   static String icon(class_1297 var0) {
      long var1 = 108293484945594L;
      class_1299 var3 = var0.method_5864();
      if (var3 == class_1299.field_6055) {
         int var13 = 179565900 - 19344;
         int var22 = 179565900 - 12872;
         int var31 = (int)var1;
         return "dog";
      } else if (var3 == class_1299.field_16281 || var3 == class_1299.field_6081) {
         int var12 = 179565900 - 19371;
         int var21 = 179565900 - 2825;
         int var30 = (int)var1;
         return "cat";
      } else if (var3 == class_1299.field_6104 || var3 == class_1299.field_6132 || var3 == class_1299.field_6108) {
         int var11 = 179565900 - 19355;
         int var20 = -179565900 - -26359;
         int var29 = (int)var1;
         return "bird";
      } else if (var3 == class_1299.field_6140) {
         int var10 = 179565900 - 19345;
         int var19 = -179565900 + -777;
         int var28 = (int)var1;
         return "rabbit";
      } else if (var3 == class_1299.field_6113) {
         int var9 = 179565900 - 19342;
         int var18 = -179565900 - -24787;
         int var27 = (int)var1;
         return "turtle";
      } else if (var3 == class_1299.field_20346
         || var3 == class_1299.field_6079
         || var3 == class_1299.field_6084
         || var3 == class_1299.field_6125
         || var3 == class_1299.field_6128) {
         int var8 = 179565900 - 19368;
         int var17 = 179565900 - 17347;
         int var26 = (int)var1;
         return "bug";
      } else if (var0 instanceof class_1569) {
         int var7 = 179565900 - 19351;
         int var16 = 179565900 - 16073;
         int var25 = (int)var1;
         return "skull";
      } else if (var0 instanceof class_3988) {
         int var6 = 179565900 - 19366;
         int var15 = -179565900 - -21468;
         int var24 = (int)var1;
         return "user-round";
      } else {
         class_1311 var4 = var3.method_5891();
         if (var4 != class_1311.field_6300 && var4 != class_1311.field_24460 && var4 != class_1311.field_30092 && var4 != class_1311.field_34447) {
            int var5 = 179565900 - 19367;
            int var14 = 179565900 - 1705;
            int var23 = (int)var1;
            return "paw-print";
         } else {
            return "fish";
         }
      }
   }

   static int rarity(class_1799 var0) {
      return switch (var0.method_7932()) {
         case field_8907 -> -8054;
         case field_8903 -> -8394766;
         case field_8904 -> -1595649;
         default -> dev.purxiy.ui.theme.ThemeUniforms.tint(-4607274);
      };
   }

   private static boolean y(double var0, double var2, long var4, double var6) {
      y.set((float)(var0 - U), (float)(var2 - V), (float)(var6 - G), 1.0F);
      boolean var8 = false;
      A.transform(y);
      float var9;
      int var10000 = (var9 = y.w - 0.05F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      if (!var8) {
         var10000 = var10000 > 0 ? 1 : 0;
      }

      return var10000 != 0;
   }

   private static float h(float var0) {
      return (y.x / y.w * 0.5F + 0.5F) * var0;
   }

   private static float W(float var0) {
      return (0.5F - y.y / y.w * 0.5F) * var0;
   }

   private static float D(double var0, double var2, double var4) {
      double var6 = var0 - U;
      double var8 = var2 - V;
      double var10 = var4 - G;
      return (float)Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
   }

   private static boolean E(int var0, double var1, double var3, short var5, int var6, double var7) {
      long var9 = (long)var0 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      boolean var11 = false;
      int var12 = 2 * Math.max(1, (int)Math.ceil((double)D(var1, var3, var7) / 64.0));
      if (true) {
         int var10000 = J;
         if (var5 > 0) {
            if (J < var12) {
               label34: {
                  var10000 = J;
                  int var10001 = 0;
                  if (var5 >= 0) {
                     if (false) {
                        break label34;
                     }

                     var10001 = a(17962, 4082258813132533513L ^ var9);
                  }

                  if (J < var10001) {
                     return false;
                  }

                  var10000 = J;
               }

               var12 = var10000;
            }

            var10000 = J - var12;
         }

         J = var10000;
      }

      return true;
   }

   private static boolean C(class_638 var0, double var1, int var3, double var4, int var6, double var7, int var9) {
      class_243 var13 = new class_243(U, V, G);
      class_243 var14 = new class_243(var1, var4, var7);
      boolean var12 = false;
      double var15;
      int var10000 = (var15 = var13.method_1025(var14) - 1.0E-4) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      if (!var12) {
         if (var10000 >= 0) {
            return var0.method_17742(new class_3959(var13, var14, class_3960.field_23142, class_242.field_1348, class_3726.method_16194())).method_17783()
               == class_240.field_1333;
         }

         var10000 = 1;
      }

      return var10000 != 0;
   }

   public static void setTiming(boolean var0) {
      K = var0;
      Y = 0.0;
      a = 0.0;
      t = 0.0;
      X = 0.0;
      r = 0;
      h = 0;
   }

   private static void q(long var0, long var2, long var4, long var6) {
      long var8 = System.nanoTime();
      Y += (double)(var8 - var0) / 1000000.0;
      a += (double)(var2 - var0) / 1000000.0;
      t += (double)(var4 - var2) / 1000000.0;
      X = Math.max(X, (double)(var2 - var0) / 1000000.0);
      h = h + R.size();
      int var10000 = ++r;
      long var10002 = 2251022675384693140L ^ var6;
      if (var10000 == 240) {
         GfxPurxiyHUD.m var10 = dev.purxiy.gfx.GfxPurxiyHUD.get().worldStats();
         Logger var11 = dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER;
         int var13 = 1726978320 + (char)-9960;
         short var14 = 13564;
         long var16 = 8000526194919535175L ^ var6;
         Object[] var15 = new Object[9];
         var15[0] = String.format(Locale.ROOT, "%.3f", Y / (double)r);
         var15[1] = String.format(Locale.ROOT, "%.3f", a / (double)r);
         var15[2] = String.format(Locale.ROOT, "%.3f", X);
         var15[3] = String.format(Locale.ROOT, "%.3f", t / (double)r);
         var15[4] = String.format(Locale.ROOT, "%.3f", (Y - a - t) / (double)r);
         var15[5] = h / r;
         short var10004 = 27485;
         long var10005 = 4036719904807071205L ^ var6;
         var15[6] = var10.quads;
         var10004 = 32603;
         var10005 = 6674628983239653867L ^ var6;
         var15[7] = var10.passes;
         var10004 = 26706;
         var10005 = 2735816946975551211L ^ var6;
         var15[8] = var10.captures;
         var11.info("Name tags: {} ms CPU per frame (update {}, slowest {}, draw {}, flush {}), {} tags, {} quads in {} passes, {} captures", var15);
         Y = 0.0;
         a = 0.0;
         t = 0.0;
         X = 0.0;
         r = 0;
         h = 0;
      }
   }

   private static void E(long var0) {
      Iterator var3 = B.iterator();
      boolean var2 = false;

      while (true) {
         if (var3.hasNext()) {
            class_10017 var4 = (class_10017)var3.next();
            boolean var10000 = var2;
            if (var0 > 0L) {
               var4.setData(I, null);
               if (var2) {
                  break;
               }

               var10000 = var2;
            }

            if (!var10000) {
               continue;
            }
         }

         if (var0 >= 0L) {
            B.clear();
         }
         break;
      }
   }

   public static void install(NameTagsModule var0, ModuleContext var1) {
      c = var0;
      v = var1;
   }

   public static void metric(String var0) {
      if (v != null) {
         v.metric(var0, var0.equals("drawn") ? (double)(++Q) : (double)(++g));
      }
   }

   public static void uninstall() {
      long var0 = 75369837009762L;
      long var2 = var0 ^ 113773239378309L;
      boolean var4 = false;
      clear();
      f.clear();
      M.clear();
      i = null;
      p = false;
      E(var2);
      c = null;
      v = null;
      n = 0L;
   }
   static {
      long var13 = 56068682552402L;
      String[] var11 = new String[24];
      int var9 = 0;
      String var8 = "àÛÒv\\\u0019oícÛkKÏÖ\"²Æ ÊÏ·Aì\u008d¥\u0093ip\":ÉÎÅmVªõÓCÈh?1;¤\u001dËå?(\u001f9K7Èi¦{ýàD\tÍª5×Ü¥Èò ¢l+> ô\fÜ\u0088\u0080\u0088*Z>\u001b»\u001c\bF;\u008dXTö\u0019\u008aYý!¼?\u000eÙ\u008aÐ\u0001¹\f\u007f 3»<\u001d\u0080qµ+Øµ\u008f\u0005Z\u0010-\u008e|\u000fÈ\u001e\u001b\u0086X\u000575ff\u0002=&0ô\u000bA\u0015=\u000eiÇ\\±æÅ;\tÕ\u000e>\u0006i \u0001ã\u0085\u0004\\(ÙÃ\u0004%v\u0018¥\u0004y\u0082w¤\u0006i%«íKù\u0005{ÞèvP\u0003{\u0012î\u0006-ïõ4\u0097\u0007\u0004hL±â\n\u0098ª·Zsø\u000f1\u0097x\u001fÌaX$=\u009e{38Y\u009dò\u0005ºy1[\\M:kMÉt$ø\u001a\u009eÏnr\u0003<¬I\nØ\u008d«8ÿ\u0092Z¶;g\t!Z#Íã\u0098)ì\u0089\u0003\u009fU´\u0004ÝØ\u0090Ü\u0004q\\ùA";
      int var10 = "àÛÒv\\\u0019oícÛkKÏÖ\"²Æ ÊÏ·Aì\u008d¥\u0093ip\":ÉÎÅmVªõÓCÈh?1;¤\u001dËå?(\u001f9K7Èi¦{ýàD\tÍª5×Ü¥Èò ¢l+> ô\fÜ\u0088\u0080\u0088*Z>\u001b»\u001c\bF;\u008dXTö\u0019\u008aYý!¼?\u000eÙ\u008aÐ\u0001¹\f\u007f 3»<\u001d\u0080qµ+Øµ\u008f\u0005Z\u0010-\u008e|\u000fÈ\u001e\u001b\u0086X\u000575ff\u0002=&0ô\u000bA\u0015=\u000eiÇ\\±æÅ;\tÕ\u000e>\u0006i \u0001ã\u0085\u0004\\(ÙÃ\u0004%v\u0018¥\u0004y\u0082w¤\u0006i%«íKù\u0005{ÞèvP\u0003{\u0012î\u0006-ïõ4\u0097\u0007\u0004hL±â\n\u0098ª·Zsø\u000f1\u0097x\u001fÌaX$=\u009e{38Y\u009dò\u0005ºy1[\\M:kMÉt$ø\u001a\u009eÏnr\u0003<¬I\nØ\u008d«8ÿ\u0092Z¶;g\t!Z#Íã\u0098)ì\u0089\u0003\u009fU´\u0004ÝØ\u0090Ü\u0004q\\ùA"
         .length();
      char var7 = 3;
      int var19 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var19, var19 + var7);
         int var10001 = -1;

         while (true) {
            char[] var39;
            label65: {
               char[] var25 = var10000.toCharArray();
               int var10003 = var25.length;
               int var12 = 0;
               var39 = var25;
               int _vf_len_1 = var10003;
               char[] var49;
               int var10004;
               if (var10003 <= 1) {
                  var49 = var25;
                  var10004 = var12;
               } else {
                  var39 = var25;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var49 = var25;
                  var10004 = var12;
               }

               while (true) {
                  var49[var10004] = (char)(var49[var10004] ^ switch (var12 % 7) {
                     case 0 -> 99;
                     case 1 -> 92;
                     case 2 -> 98;
                     case 3 -> 109;
                     case 4 -> 34;
                     case 5 -> 118;
                     default -> 6;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var49 = var39;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var49 = var39;
                     var10004 = var12;
                  }
               }
            }

            String var56 = new String(var39).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var56;
                  if ((var19 += var7) >= var10) {
                     d = var11;
                     j = new String[24];
                     long[] var4 = new long[11];
                     int var1 = 0;
                     String var2 = "0GF9\u0087ï>ÿ\u0083¶\"Æ\u0090\u0085L\u0011ÂÕt\u0097·!\u0093¼Êj\u0013î¶\u001f\u0010¼8\u009eb7qEÿÜ¡(dT\u0003v\nÞT(9|$É/ËV\u0091\u0004N§\u000f*\u0016ìÔYÁ{@Ï;";
                     int var3 = "0GF9\u0087ï>ÿ\u0083¶\"Æ\u0090\u0085L\u0011ÂÕt\u0097·!\u0093¼Êj\u0013î¶\u001f\u0010¼8\u009eb7qEÿÜ¡(dT\u0003v\nÞT(9|$É/ËV\u0091\u0004N§\u000f*\u0016ìÔYÁ{@Ï;"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var32 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var32 = var1++;
                        long var45 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var57 = -1;

                        while (true) {
                           long var60 = var45 ^ var13;
                           switch (var57) {
                              case 0:
                                 var21[var32] = var60;
                                 if (var0 >= var3) {
                                    s = var4;
                                    L = new Integer[11];
                                    short var22 = 10038;
                                    E = 256;
                                    short var23 = 22296;
                                    C = 48;
                                    I = RenderStateDataKey.create(dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> {
                                       int var10000x = 1910083110 - (char)-20256;
                                       int var10001x = -1910083110 - -((char)-19453);
                                       return "purxiy:name_tag";
                                    }));
                                    A = new Matrix4f();
                                    y = new Vector4f();
                                    D = 1.428148F;
                                    m = -1.0F;
                                    H = new ArrayList<>();
                                    q = new Int2ObjectOpenHashMap();
                                    u = new ArrayList<>();
                                    R = new ArrayList<>();
                                    f = new ArrayList<>();
                                    M = new ArrayList<>();
                                    B = Collections.newSetFromMap(new WeakHashMap<>());
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var32] = var60;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "Í£[\u009cÝ\u001eÞÚÐ»5XIa\u0007³";
                                 var3 = "Í£[\u009cÝ\u001eÞÚÐ»5XIa\u0007³".length();
                                 var0 = 0;
                           }

                           int var34 = var0;
                           var0 += 8;
                           var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var32 = var1++;
                           var45 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var57 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var19);
                  break;
               default:
                  var11[var9++] = var56;
                  if ((var19 += var7) < var10) {
                     var7 = var8.charAt(var19);
                     continue label70;
                  }

                  var8 = "½3Â\u0005\u0093·õ[ó";
                  var10 = "½3Â\u0005\u0093·õ[ó".length();
                  var7 = 3;
                  var19 = -1;
            }

            var10000 = var8.substring(++var19, var19 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 2317) & 65535;
      if (j[var3] == null) {
         char[] var4 = d[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 59;
            case 1 -> 183;
            case 2 -> 219;
            case 3 -> 197;
            case 4 -> 216;
            case 5 -> 85;
            case 6 -> 125;
            case 7 -> 178;
            case 8 -> 63;
            case 9 -> 175;
            case 10 -> 191;
            case 11 -> 69;
            case 12 -> 139;
            case 13 -> 233;
            case 14 -> 156;
            case 15 -> 160;
            case 16 -> 87;
            case 17 -> 25;
            case 18 -> 51;
            case 19 -> 3;
            case 20 -> 232;
            case 21 -> 155;
            case 22 -> 11;
            case 23 -> 176;
            case 24 -> 66;
            case 25 -> 189;
            case 26 -> 166;
            case 27 -> 84;
            case 28 -> 122;
            case 29 -> 238;
            case 30 -> 220;
            case 31 -> 36;
            case 32 -> 113;
            case 33 -> 110;
            case 34 -> 145;
            case 35 -> 112;
            case 36 -> 37;
            case 37 -> 109;
            case 38 -> 172;
            case 39 -> 17;
            case 40 -> 65;
            case 41 -> 50;
            case 42 -> 135;
            case 43 -> 91;
            case 44 -> 83;
            case 45 -> 198;
            case 46 -> 241;
            case 47 -> 246;
            case 48 -> 204;
            case 49 -> 82;
            case 50 -> 89;
            case 51 -> 96;
            case 52 -> 158;
            case 53 -> 12;
            case 54 -> 193;
            case 55 -> 49;
            case 56 -> 57;
            case 57 -> 239;
            case 58 -> 215;
            case 59 -> 58;
            case 60 -> 30;
            case 61 -> 242;
            case 62 -> 62;
            case 63 -> 180;
            case 64 -> 101;
            case 65 -> 28;
            case 66 -> 231;
            case 67 -> 200;
            case 68 -> 111;
            case 69 -> 214;
            case 70 -> 228;
            case 71 -> 54;
            case 72 -> 55;
            case 73 -> 234;
            case 74 -> 29;
            case 75 -> 116;
            case 76 -> 248;
            case 77 -> 68;
            case 78 -> 213;
            case 79 -> 124;
            case 80 -> 151;
            case 81 -> 14;
            case 82 -> 23;
            case 83 -> 41;
            case 84 -> 13;
            case 85 -> 9;
            case 86 -> 118;
            case 87 -> 39;
            case 88 -> 143;
            case 89 -> 196;
            case 90 -> 161;
            case 91 -> 42;
            case 92 -> 16;
            case 93 -> 171;
            case 94 -> 31;
            case 95 -> 147;
            case 96 -> 164;
            case 97 -> 140;
            case 98 -> 136;
            case 99 -> 105;
            case 100 -> 185;
            case 101 -> 74;
            case 102 -> 20;
            case 103 -> 184;
            case 104 -> 173;
            case 105 -> 148;
            case 106 -> 133;
            case 107 -> 170;
            case 108 -> 218;
            case 109 -> 72;
            case 110 -> 154;
            case 111 -> 252;
            case 112 -> 163;
            case 113 -> 104;
            case 114 -> 123;
            case 115 -> 236;
            case 116 -> 168;
            case 117 -> 94;
            case 118 -> 81;
            case 119 -> 0;
            case 120 -> 210;
            case 121 -> 15;
            case 122 -> 245;
            case 123 -> 21;
            case 124 -> 95;
            case 125 -> 202;
            case 126 -> 18;
            case 127 -> 205;
            case 128 -> 165;
            case 129 -> 244;
            case 130 -> 188;
            case 131 -> 19;
            case 132 -> 167;
            case 133 -> 88;
            case 134 -> 117;
            case 135 -> 93;
            case 136 -> 70;
            case 137 -> 127;
            case 138 -> 177;
            case 139 -> 76;
            case 140 -> 247;
            case 141 -> 254;
            case 142 -> 10;
            case 143 -> 182;
            case 144 -> 162;
            case 145 -> 174;
            case 146 -> 203;
            case 147 -> 46;
            case 148 -> 4;
            case 149 -> 26;
            case 150 -> 99;
            case 151 -> 52;
            case 152 -> 240;
            case 153 -> 208;
            case 154 -> 144;
            case 155 -> 235;
            case 156 -> 7;
            case 157 -> 192;
            case 158 -> 179;
            case 159 -> 79;
            case 160 -> 1;
            case 161 -> 201;
            case 162 -> 106;
            case 163 -> 249;
            case 164 -> 152;
            case 165 -> 53;
            case 166 -> 115;
            case 167 -> 2;
            case 168 -> 102;
            case 169 -> 67;
            case 170 -> 100;
            case 171 -> 186;
            case 172 -> 250;
            case 173 -> 5;
            case 174 -> 6;
            case 175 -> 251;
            case 176 -> 45;
            case 177 -> 47;
            case 178 -> 35;
            case 179 -> 38;
            case 180 -> 98;
            case 181 -> 130;
            case 182 -> 61;
            case 183 -> 226;
            case 184 -> 206;
            case 185 -> 43;
            case 186 -> 77;
            case 187 -> 92;
            case 188 -> 44;
            case 189 -> 255;
            case 190 -> 97;
            case 191 -> 153;
            case 192 -> 56;
            case 193 -> 209;
            case 194 -> 73;
            case 195 -> 225;
            case 196 -> 212;
            case 197 -> 138;
            case 198 -> 80;
            case 199 -> 34;
            case 200 -> 194;
            case 201 -> 48;
            case 202 -> 40;
            case 203 -> 169;
            case 204 -> 253;
            case 205 -> 157;
            case 206 -> 27;
            case 207 -> 86;
            case 208 -> 131;
            case 209 -> 90;
            case 210 -> 128;
            case 211 -> 221;
            case 212 -> 190;
            case 213 -> 75;
            case 214 -> 195;
            case 215 -> 108;
            case 216 -> 230;
            case 217 -> 114;
            case 218 -> 134;
            case 219 -> 146;
            case 220 -> 150;
            case 221 -> 224;
            case 222 -> 60;
            case 223 -> 211;
            case 224 -> 107;
            case 225 -> 217;
            case 226 -> 187;
            case 227 -> 181;
            case 228 -> 120;
            case 229 -> 71;
            case 230 -> 8;
            case 231 -> 207;
            case 232 -> 64;
            case 233 -> 119;
            case 234 -> 121;
            case 235 -> 142;
            case 236 -> 159;
            case 237 -> 227;
            case 238 -> 199;
            case 239 -> 33;
            case 240 -> 132;
            case 241 -> 137;
            case 242 -> 229;
            case 243 -> 78;
            case 244 -> 24;
            case 245 -> 243;
            case 246 -> 141;
            case 247 -> 32;
            case 248 -> 126;
            case 249 -> 103;
            case 250 -> 237;
            case 251 -> 223;
            case 252 -> 149;
            case 253 -> 22;
            case 254 -> 129;
            default -> 222;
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

         j[var3] = new String(var4).intern();
      }

      return j[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27831;
      if (L[var3] == null) {
         L[var3] = (int)(s[var3] ^ var1);
      }

      return L[var3];
   }

   private static final class Inner_b {
      final class_1799 m;
      int R;

      Inner_b(class_1799 var1) {
         this.m = var1;
      }
   }

   private static record Inner_d(@Nullable TagPainter.q Y, @Nullable TagPainter.o H, float j, float S, float E, float y, float q, float p) {
      void draw(dev.purxiy.gfx.GfxAlphaDepth var1, TagPainter.Look var2, float var3) {
         float var4 = this.y;
         var1.push();
         var1.translate(this.j, this.S + (1.0F - var4) * 4.0F * this.E);
         var1.scale(this.E * (0.9F + 0.1F * var4));
         var1.pushAlpha(this.q);
         if (this.Y != null) {
            TagPainter.draw(var1, this.Y, var2, var3);
         } else if (this.H != null) {
            TagPainter.draw(var1, this.H, var2, var3, dev.purxiy.features.nametags.NametagsPreviewHud.W);
         }

         var1.popAlpha();
         var1.pop();
      }

      @Nullable
      public TagPainter.q entity() {
         return this.Y;
      }

      @Nullable
      public TagPainter.o item() {
         return this.H;
      }

      public float x() {
         return this.j;
      }

      public float y() {
         return this.S;
      }

      public float scale() {
         return this.E;
      }

      public float presence() {
         return this.y;
      }

      public float alpha() {
         return this.q;
      }

      public float distance() {
         return this.p;
      }
   }

   private static final class Inner_k {
      final TagPainter.o K = new TagPainter.o();
      final dev.purxiy.core.asset.AssetHelper_O G = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 260.0F, 30.0F);
      final dev.purxiy.core.asset.AssetHelper_O J = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      final List<NametagsPreviewHud.Inner_b> g = new ArrayList<>();
      double c;
      double X;
      double T;
      double k;
      boolean Y;
      float h;
      boolean P;
      boolean S;
      int Q;
      int H;
      private static final String a;

      void fill(int var1, int[] var2, int var3, NameTagsModule var4) {
         long var5 = 107573803189823L;
         long var7 = var5 ^ 116983139210359L;
         this.g.clear();

         for (int var9 = 0; var9 < var3; var9++) {
            if (var2[var9] == var1) {
               class_1799 var10 = dev.purxiy.features.nametags.NametagsPreviewHud.f.get(var9).W;
               NametagsPreviewHud.Inner_b var11 = null;

               for (NametagsPreviewHud.Inner_b var13 : this.g) {
                  if (class_1799.method_31577(var13.m, var10)) {
                     var11 = var13;
                     break;
                  }
               }

               if (var11 == null) {
                  var11 = new NametagsPreviewHud.Inner_b(var10);
                  this.g.add(var11);
               }

               var11.R = var11.R + var10.method_7947();
            }
         }

         this.g
            .sort(
               Comparator.<NametagsPreviewHud.Inner_b>comparingInt(var0 -> var0.m.method_7932().ordinal())
                  .reversed()
                  .thenComparing(Comparator.<NametagsPreviewHud.Inner_b>comparingInt(var0 -> var0.R).reversed())
            );
         int var18 = 1;

         for (NametagsPreviewHud.Inner_b var22 : this.g) {
            var18 = var18 * 31 + class_1799.method_57355(var22.m);
            var18 = var18 * 31 + var22.R;
         }

         int var21 = dev.purxiy.features.nametags.NametagsPreviewHud.U(var7, var4);
         boolean var23 = false;

         for (TagPainter.o.c var26 : this.K.O) {
            var23 |= var26.r.B || var26.r.stale();
         }

         if (var18 != this.Q || var21 != this.H || this.K.O.isEmpty() || var23) {
            this.Q = var18;
            this.H = var21;
            this.K.O.clear();
            int var25 = this.g.size();
            int var27 = var25 <= 4 ? var25 : 3;
            boolean var14 = var4.f.is(a);

            for (int var15 = 0; var15 < var27; var15++) {
               NametagsPreviewHud.Inner_b var16 = this.g.get(var15);
               TagPainter.o.c var17 = new TagPainter.o.c();
               var17.r = dev.purxiy.features.nametags.NametagsISO885912.of(
                     var16.m.method_7964(), 8.0F, dev.purxiy.gfx.font.FontInterRegular.MEDIUM, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.ui.theme.ThemePalette.TEXT, var4.Q.enabled(), var14
                  )
                  .truncated(118.0F, dev.purxiy.gfx.font.FontInterRegular.MEDIUM);
               var17.M = var16.R > 1 ? "×" + dev.purxiy.features.nametags.NametagsHelper_W.count(var16.R) : "";
               var17.X = dev.purxiy.features.nametags.NametagsPreviewHud.rarity(var16.m);
               var17.t = var16.m.method_7958();
               this.K.O.add(var17);
            }

            this.K.B = var25 - var27;
         }
      }

      boolean update(class_638 var1, NameTagsModule var2, float var3) {
         long var4 = 110802895672413L;
         long var10001 = var4 ^ 1834947479313L;
         int var6 = (int)((var4 ^ 1834947479313L) >>> 32);
         int var7 = (int)((var4 ^ 1834947479313L) << 32 >>> 48);
         int var8 = (int)(var10001 << 48 >>> 48);
         long var9 = var4 ^ 52554754942295L;
         var10001 = var4 ^ 83723085369801L;
         int var11 = (int)((var4 ^ 83723085369801L) >>> 32);
         int var12 = (int)((var4 ^ 83723085369801L) << 32 >>> 48);
         int var13 = (int)(var10001 << 48 >>> 48);
         float var14 = this.G.target(this.Y ? 1.0F : 0.0F).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var3));
         if (!this.Y && var14 <= 0.002F) {
            return false;
         } else {
            float var15 = dev.purxiy.features.nametags.NametagsPreviewHud.W(var2, var9);
            boolean var16 = false;
            if (var15 >= 1.0F) {
               this.P = false;
            } else if (this.Y
               && (this.S || this.h == 0.0F)
               && dev.purxiy.features.nametags.NametagsPreviewHud.W >= this.h
               && dev.purxiy.features.nametags.NametagsPreviewHud.E(var11, this.c, this.X, (short)var12, var13, this.T)) {
               var16 = this.h == 0.0F;
               this.h = dev.purxiy.features.nametags.NametagsPreviewHud.W + 0.05F;
               this.P = !dev.purxiy.features.nametags.NametagsPreviewHud.C(var1, this.c, var6, this.k + 0.2, var7, this.T, var8)
                  && !dev.purxiy.features.nametags.NametagsPreviewHud.C(var1, this.c, var6, this.X, var7, this.T, var8);
            }

            float var17 = this.P ? var15 : 1.0F;
            if (var16) {
               this.J.snap(var17);
            }

            this.J.target(var17).update(var3);
            return true;
         }
      }

      void place(float var1, float var2, NameTagsModule var3) {
         long var4 = 92919367038375L;
         long var6 = var4 ^ 109504276849758L;
         this.S = false;
         if (!this.K.O.isEmpty() && dev.purxiy.features.nametags.NametagsPreviewHud.y(this.c, this.X, var6, this.T)) {
            float var8 = dev.purxiy.features.nametags.NametagsPreviewHud.h(var1);
            float var9 = dev.purxiy.features.nametags.NametagsPreviewHud.W(var2);
            this.S = var8 >= -80.0F && var8 <= var1 + 80.0F && var9 >= -60.0F && var9 <= var2 + 120.0F;
            float var10 = this.G.value();
            float var11 = var10 * this.J.value();
            if (this.S && !(var11 <= 0.004F)) {
               TagPainter.measure(this.K);
               float var12 = dev.purxiy.features.nametags.NametagsPreviewHud.D(this.c, this.X, this.T);
               float var13 = var3.N.floatValue() * dev.purxiy.features.nametags.NametagsHelper_W.scale(var12, dev.purxiy.features.nametags.NametagsPreviewHud.D, var3.t.floatValue());
               dev.purxiy.features.nametags.NametagsPreviewHud.R.add(new NametagsPreviewHud.Inner_d(null, this.K, var8, var9, var13, var10, var11, var12));
            }
         }
      }
      static {
         _vf_static: {
         char[] var10001 = "LGHA~\u001a9gZ".toCharArray();
         int var10003 = var10001.length;
         int var0 = 0;
         char[] var10 = var10001;
         int var3 = var10003;
         char[] var16;
         int var10004;
         if (var10003 <= 1) {
            var16 = var10001;
            var10004 = var0;
         } else {
            var10 = var10001;
            var3 = var10003;
            if (var10003 <= var0) {
               String var24 = new String(var10001).intern();
               byte var8 = -1;
               a = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 1;
               case 1 -> 46;
               case 2 -> 38;
               case 3 -> 36;
               case 4 -> 29;
               case 5 -> 104;
               default -> 88;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  a = var23;
                  break _vf_static;
               }

               var16 = var10;
               var10004 = var0;
            }
         }
      
         }
      }
   }

   private static final class Inner_n {
      class_1799 W = class_1799.field_8037;
      double p;
      double x;
      double H;
      double y;
   }

   private static record Inner_p(class_1297 j, double o, double R, double e, class_2561 x_, @Nullable class_2561 K, boolean w, @Nullable class_2960 i) {
      public class_1297 entity() {
         return this.j;
      }

      public double x() {
         return this.o;
      }

      public double y() {
         return this.R;
      }

      public double z() {
         return this.e;
      }

      public class_2561 name() {
         return this.x_;
      }

      @Nullable
      public class_2561 score() {
         return this.K;
      }

      public boolean seeThrough() {
         return this.w;
      }

      @Nullable
      public class_2960 skin() {
         return this.i;
      }
   }

   private static final class Inner_v {
      final class_1297 d;
      final TagPainter.q G = new TagPainter.q();
      final dev.purxiy.core.asset.AssetHelper_O b = new dev.purxiy.core.asset.AssetHelper_O(0.0F, 240.0F, 29.0F);
      final dev.purxiy.core.asset.AssetHelper_O H = dev.purxiy.core.asset.AssetHelper_O.smooth(1.0F);
      final dev.purxiy.core.asset.AssetHelper_O z = new dev.purxiy.core.asset.AssetHelper_O(1.0F, 200.0F, 28.0F);
      @Nullable
      class_2561 p;
      @Nullable
      class_2561 F;
      @Nullable
      class_2960 i;
      int o;
      boolean w = true;
      boolean O;
      float B;
      double Y;
      double u;
      double a;
      double h;
      double I;
      double A;
      float V;
      boolean x;
      float K = -1.0F;
      float U;
      float k;
      boolean y;
      float f;
      float R;
      float T;
      float N;
      long W = -4611686018427387904L;
      private static final String[] c;
      private static final String[] e;

      Inner_v(class_1297 var1) {
         this.d = var1;
      }

      void submit(NametagsPreviewHud.Inner_p var1, NameTagsModule var2, float var3) {
         long var4 = 43544920568759L;
         long var6 = var4 ^ 48557551985151L;
         this.O = true;
         this.B = dev.purxiy.features.nametags.NametagsPreviewHud.W;
         this.Y = var1.o;
         this.u = var1.R;
         this.a = var1.e;
         this.h = var1.o - class_3532.method_16436((double)var3, this.d.field_6014, this.d.method_23317());
         this.I = var1.R - class_3532.method_16436((double)var3, this.d.field_6036, this.d.method_23318());
         this.A = var1.e - class_3532.method_16436((double)var3, this.d.field_5969, this.d.method_23321());
         this.w = var1.w;
         class_2561 var8 = var2.s.enabled() ? var1.K : null;
         class_2960 var9 = var2.d.enabled() ? var1.i : null;
         int var10 = dev.purxiy.features.nametags.NametagsPreviewHud.U(var6, var2);
         dev.purxiy.features.nametags.NametagsISO885912 var11 = this.G.g;
         if (var11 == null || var11.B || var10 != this.o || !Objects.equals(var1.x_, this.p) || !Objects.equals(var8, this.F) || var11.stale()) {
            int var10001 = -1752799110 + -((char)-13037);
            int var10002 = 1752799110 + (char)-16534;
            int var10003 = (int)var4;
            boolean var12 = var2.f.is("Minecraft");
            this.G.g = dev.purxiy.features.nametags.NametagsISO885912.of(
               var1.x_, 9.0F, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.gfx.font.FontInterRegular.BOLD, dev.purxiy.ui.theme.ThemePalette.TEXT, var2.Q.enabled(), var12
            );
            this.G.m = var8 == null
               ? null
               : dev.purxiy.features.nametags.NametagsISO885912.of(
                  var8, 7.0F, dev.purxiy.gfx.font.FontInterRegular.MEDIUM, dev.purxiy.gfx.font.FontInterRegular.SEMIBOLD, dev.purxiy.ui.theme.ThemePalette.TEXT_2, var2.Q.enabled(), var12
               );
            this.p = var1.x_;
            this.F = var8;
            this.o = var10;
         }

         this.i = var9;
         this.G.r = var9;
         this.G.K = var9 == null && var2.d.enabled() && !(this.d instanceof class_11890) ? dev.purxiy.features.nametags.NametagsPreviewHud.icon(this.d) : null;
      }

      boolean update(class_638 var1, NameTagsModule var2, float var3, float var4) {
         long var7;
         long var9;
         int var11;
         int var12;
         int var13;
         long var14;
         long var16;
         int var18;
         int var19;
         int var20;
         boolean var21;
         boolean var10000;
         label102: {
            long var5 = 97908329221893L;
            var7 = var5 ^ 32617313814989L;
            var9 = var5 ^ 58079829389604L;
            long var10001 = var5 ^ 66389380897865L;
            var11 = (int)((var5 ^ 66389380897865L) >>> 32);
            var12 = (int)((var5 ^ 66389380897865L) << 32 >>> 48);
            var13 = (int)(var10001 << 48 >>> 48);
            var14 = var5 ^ 89222653064474L;
            var16 = var5 ^ 19817439198735L;
            var10001 = var5 ^ 125271526132369L;
            var18 = (int)((var5 ^ 125271526132369L) >>> 32);
            var19 = (int)((var5 ^ 125271526132369L) << 32 >>> 48);
            var20 = (int)(var10001 << 48 >>> 48);
            var21 = !this.d.method_31481() && this.d.method_73183() == var1;
            if (this.d instanceof class_1309 var23 && var23.method_29504()) {
               var10000 = true;
               break label102;
            }

            var10000 = false;
         }

         boolean var22 = var10000;
         if (!this.O && var21) {
            this.Y = class_3532.method_16436((double)var4, this.d.field_6014, this.d.method_23317()) + this.h;
            this.u = class_3532.method_16436((double)var4, this.d.field_6036, this.d.method_23318()) + this.I;
            this.a = class_3532.method_16436((double)var4, this.d.field_5969, this.d.method_23321()) + this.A;
         }

         float var28;
         if (!var22 && !this.b(var7) && dev.purxiy.features.nametags.NametagsPreviewHud.U(var9, this.d, var2)) {
            if (this.O || dev.purxiy.features.nametags.NametagsPreviewHud.W - this.B < 0.12F) {
               var28 = 1.0F;
            } else if (var21 && !this.y && dev.purxiy.features.nametags.NametagsPreviewHud.W - this.B < 4.0F) {
               var28 = this.b.target();
            } else {
               var28 = 0.0F;
            }
         } else {
            var28 = 0.0F;
         }

         float var29 = this.b.target(var28).update(dev.purxiy.core.asset.AssetMode.HOVER.dt(var3));
         if (var29 <= 0.002F && var28 == 0.0F) {
            return false;
         } else {
            float var25 = dev.purxiy.features.nametags.NametagsPreviewHud.W(var2, var16);
            boolean var26 = false;
            if (this.w && var25 >= 1.0F) {
               this.x = false;
            } else if (var28 > 0.0F
               && (this.y || this.V == 0.0F)
               && dev.purxiy.features.nametags.NametagsPreviewHud.W >= this.V
               && dev.purxiy.features.nametags.NametagsPreviewHud.E(var18, this.Y, this.u, (short)var19, var20, this.a)) {
               var26 = this.V == 0.0F;
               this.V = dev.purxiy.features.nametags.NametagsPreviewHud.W + 0.05F;
               this.x = !dev.purxiy.features.nametags.NametagsPreviewHud.C(var1, this.Y, var11, this.u - 0.25, var12, this.a, var13)
                  && !dev.purxiy.features.nametags.NametagsPreviewHud.C(var1, this.Y, var11, this.u + 0.3F, var12, this.a, var13);
            }

            float var27 = !this.x ? 1.0F : (this.w ? var25 : 0.0F);
            if (var26) {
               this.H.snap(var27);
            }

            this.H.target(var27).update(var3);
            this.s(var2, var14, var3);
            this.O = false;
            return true;
         }
      }

      private void s(NameTagsModule var1, long var2, float var4) {
         boolean var5 = false;
         TagPainter.q var6 = this.G;
         if (true) {
            int var10001 = -878300070 + -((char)-24180);
            int var10002 = -878300070 + -26123;
            int var10003 = (int)var2;
            if (!var1.w.is("Off") && this.d instanceof class_1309 var7) {
               float var12 = Math.max(1.0F, var7.method_6063());
               float var9 = class_3532.method_15363(Float.isNaN(var7.method_6032()) ? var12 : var7.method_6032(), 0.0F, var12);
               float var10 = Math.max(0.0F, var7.method_6067());
               if (this.K >= 0.0F && var9 < this.K - 0.01F) {
                  this.U = Math.max(this.U, Math.max(this.z.value(), this.K / var12));
                  this.k = dev.purxiy.features.nametags.NametagsPreviewHud.W + 0.4F;
                  var6.s = 1.0F;
               }

               if (this.K < 0.0F) {
                  this.z.snap(var9 / var12);
               }

               this.K = var9;
               float var11 = this.z.target(var9 / var12).update(var4);
               if (dev.purxiy.features.nametags.NametagsPreviewHud.W > this.k) {
                  this.U = Math.max(var11, this.U - var4 * 1.4F);
               }

               var6.s = Math.max(0.0F, var6.s - var4 / 0.5F);
               var10002 = -878300070 + -((char)-24179);
               var10003 = 878300070 + (char)-24321;
               int var10004 = (int)var2;
               var6.R = var1.w.is("Bar") ? 1 : 2;
               var6.u = var11;
               var6.P = this.U;
               var6.W = Math.min(1.0F, var10 / var12);
               var6.z = var9 + var10;
               var6.U = var10 > 0.0F;
               var6.o = var9 / var12 <= 0.3F;
               return;
            }

            var6.R = 0;
         }
      }

      private boolean b(long var1) {
         class_310 var4 = class_310.method_1551();
         boolean var3 = false;
         if (this.d == var4.method_1560()) {
            boolean var10000 = var4.field_1690.method_31044().method_31034();
            if (var3) {
               return var10000;
            }

            if (var10000) {
               return true;
            }
         }

         return false;
      }

      void place(float var1, float var2, NameTagsModule var3) {
         long var4 = 4817256549534L;
         long var6 = var4 ^ 71227109919318L;
         long var8 = var4 ^ 56573586382183L;
         this.y = false;
         if (this.b(var6)) {
            this.b.snap(0.0F);
         } else {
            float var10 = this.b.value();
            float var11 = var10 * this.H.value() * (this.w ? 1.0F : 0.62F);
            if (dev.purxiy.features.nametags.NametagsPreviewHud.y(this.Y, this.u + 0.3F, var8, this.a)) {
               float var12 = dev.purxiy.features.nametags.NametagsPreviewHud.h(var1);
               float var13 = dev.purxiy.features.nametags.NametagsPreviewHud.W(var2);
               this.y = var12 > -60.0F && var12 < var1 + 60.0F && var13 > -40.0F && var13 < var2 + 80.0F;
               if (this.y && !(var11 <= 0.004F) && this.G.g != null) {
                  TagPainter.measure(this.G);
                  float var14 = dev.purxiy.features.nametags.NametagsPreviewHud.D(this.Y, this.u, this.a);
                  float var15 = var3.N.floatValue() * dev.purxiy.features.nametags.NametagsHelper_W.scale(var14, dev.purxiy.features.nametags.NametagsPreviewHud.D, var3.t.floatValue());
                  dev.purxiy.features.nametags.NametagsPreviewHud.R.add(new NametagsPreviewHud.Inner_d(this.G, null, var12, var13, var15, var10, var11, var14));
                  float var16 = this.G.width() * var15 / 2.0F;
                  this.f = (var12 - var16) / var1;
                  this.T = (var12 + var16) / var1;
                  this.R = (var13 - TagPainter.height(this.G) * var15) / var2;
                  this.N = var13 / var2;
                  this.W = dev.purxiy.gfx.GfxPurxiyHUD.get().frame();
               }
            }
         }
      }
      static {
         _vf_static: {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "\u000f ä6Ö©Ó\u0012\\\u0003ý\u0015ð\u0003\u0081«Ç";
         int var4 = "\u000f ä6Ö©Ó\u0012\\\u0003ý\u0015ð\u0003\u0081«Ç".length();
         char var1 = '\t';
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
                     case 0 -> 86;
                     case 1 -> 123;
                     case 2 -> 69;
                     case 3 -> 108;
                     case 4 -> 34;
                     case 5 -> 89;
                     default -> 35;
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
               c = var5;
               e = new String[3];
               break _vf_static;
            }

            var1 = var2.charAt(var0);
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ 10448) & 65535;
         if (e[var3] == null) {
            char[] var4 = c[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 188;
               case 1 -> 41;
               case 2 -> 215;
               case 3 -> 87;
               case 4 -> 169;
               case 5 -> 30;
               case 6 -> 126;
               case 7 -> 225;
               case 8 -> 255;
               case 9 -> 247;
               case 10 -> 254;
               case 11 -> 183;
               case 12 -> 54;
               case 13 -> 109;
               case 14 -> 75;
               case 15 -> 50;
               case 16 -> 216;
               case 17 -> 64;
               case 18 -> 57;
               case 19 -> 124;
               case 20 -> 161;
               case 21 -> 68;
               case 22 -> 234;
               case 23 -> 252;
               case 24 -> 250;
               case 25 -> 244;
               case 26 -> 15;
               case 27 -> 145;
               case 28 -> 61;
               case 29 -> 167;
               case 30 -> 172;
               case 31 -> 237;
               case 32 -> 48;
               case 33 -> 71;
               case 34 -> 35;
               case 35 -> 74;
               case 36 -> 121;
               case 37 -> 4;
               case 38 -> 246;
               case 39 -> 7;
               case 40 -> 174;
               case 41 -> 233;
               case 42 -> 178;
               case 43 -> 119;
               case 44 -> 100;
               case 45 -> 105;
               case 46 -> 95;
               case 47 -> 196;
               case 48 -> 85;
               case 49 -> 226;
               case 50 -> 138;
               case 51 -> 208;
               case 52 -> 228;
               case 53 -> 80;
               case 54 -> 249;
               case 55 -> 60;
               case 56 -> 104;
               case 57 -> 120;
               case 58 -> 147;
               case 59 -> 151;
               case 60 -> 11;
               case 61 -> 102;
               case 62 -> 22;
               case 63 -> 36;
               case 64 -> 18;
               case 65 -> 197;
               case 66 -> 127;
               case 67 -> 192;
               case 68 -> 49;
               case 69 -> 177;
               case 70 -> 26;
               case 71 -> 251;
               case 72 -> 2;
               case 73 -> 219;
               case 74 -> 6;
               case 75 -> 150;
               case 76 -> 84;
               case 77 -> 93;
               case 78 -> 191;
               case 79 -> 190;
               case 80 -> 203;
               case 81 -> 33;
               case 82 -> 24;
               case 83 -> 38;
               case 84 -> 140;
               case 85 -> 171;
               case 86 -> 66;
               case 87 -> 175;
               case 88 -> 111;
               case 89 -> 51;
               case 90 -> 202;
               case 91 -> 168;
               case 92 -> 176;
               case 93 -> 236;
               case 94 -> 112;
               case 95 -> 86;
               case 96 -> 42;
               case 97 -> 106;
               case 98 -> 224;
               case 99 -> 156;
               case 100 -> 132;
               case 101 -> 92;
               case 102 -> 78;
               case 103 -> 97;
               case 104 -> 195;
               case 105 -> 55;
               case 106 -> 110;
               case 107 -> 131;
               case 108 -> 238;
               case 109 -> 218;
               case 110 -> 144;
               case 111 -> 27;
               case 112 -> 45;
               case 113 -> 135;
               case 114 -> 133;
               case 115 -> 43;
               case 116 -> 34;
               case 117 -> 179;
               case 118 -> 206;
               case 119 -> 81;
               case 120 -> 19;
               case 121 -> 205;
               case 122 -> 153;
               case 123 -> 214;
               case 124 -> 70;
               case 125 -> 8;
               case 126 -> 199;
               case 127 -> 47;
               case 128 -> 239;
               case 129 -> 209;
               case 130 -> 165;
               case 131 -> 235;
               case 132 -> 141;
               case 133 -> 137;
               case 134 -> 223;
               case 135 -> 227;
               case 136 -> 3;
               case 137 -> 101;
               case 138 -> 63;
               case 139 -> 154;
               case 140 -> 155;
               case 141 -> 113;
               case 142 -> 194;
               case 143 -> 182;
               case 144 -> 116;
               case 145 -> 83;
               case 146 -> 164;
               case 147 -> 242;
               case 148 -> 189;
               case 149 -> 91;
               case 150 -> 160;
               case 151 -> 248;
               case 152 -> 159;
               case 153 -> 193;
               case 154 -> 88;
               case 155 -> 107;
               case 156 -> 118;
               case 157 -> 211;
               case 158 -> 149;
               case 159 -> 79;
               case 160 -> 229;
               case 161 -> 210;
               case 162 -> 241;
               case 163 -> 187;
               case 164 -> 73;
               case 165 -> 117;
               case 166 -> 128;
               case 167 -> 90;
               case 168 -> 13;
               case 169 -> 77;
               case 170 -> 76;
               case 171 -> 108;
               case 172 -> 180;
               case 173 -> 10;
               case 174 -> 16;
               case 175 -> 103;
               case 176 -> 40;
               case 177 -> 123;
               case 178 -> 245;
               case 179 -> 25;
               case 180 -> 46;
               case 181 -> 173;
               case 182 -> 220;
               case 183 -> 240;
               case 184 -> 94;
               case 185 -> 31;
               case 186 -> 39;
               case 187 -> 5;
               case 188 -> 58;
               case 189 -> 143;
               case 190 -> 158;
               case 191 -> 181;
               case 192 -> 59;
               case 193 -> 0;
               case 194 -> 185;
               case 195 -> 69;
               case 196 -> 129;
               case 197 -> 134;
               case 198 -> 213;
               case 199 -> 152;
               case 200 -> 201;
               case 201 -> 222;
               case 202 -> 52;
               case 203 -> 212;
               case 204 -> 56;
               case 205 -> 23;
               case 206 -> 198;
               case 207 -> 17;
               case 208 -> 12;
               case 209 -> 9;
               case 210 -> 65;
               case 211 -> 96;
               case 212 -> 136;
               case 213 -> 184;
               case 214 -> 89;
               case 215 -> 37;
               case 216 -> 67;
               case 217 -> 122;
               case 218 -> 157;
               case 219 -> 148;
               case 220 -> 166;
               case 221 -> 114;
               case 222 -> 28;
               case 223 -> 14;
               case 224 -> 53;
               case 225 -> 130;
               case 226 -> 1;
               case 227 -> 72;
               case 228 -> 82;
               case 229 -> 170;
               case 230 -> 21;
               case 231 -> 200;
               case 232 -> 20;
               case 233 -> 29;
               case 234 -> 231;
               case 235 -> 204;
               case 236 -> 44;
               case 237 -> 98;
               case 238 -> 230;
               case 239 -> 162;
               case 240 -> 217;
               case 241 -> 253;
               case 242 -> 142;
               case 243 -> 146;
               case 244 -> 62;
               case 245 -> 115;
               case 246 -> 125;
               case 247 -> 221;
               case 248 -> 99;
               case 249 -> 232;
               case 250 -> 243;
               case 251 -> 139;
               case 252 -> 186;
               case 253 -> 32;
               case 254 -> 163;
               default -> 207;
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

            e[var3] = new String(var4).intern();
         }

         return e[var3];
      }
   }
}
