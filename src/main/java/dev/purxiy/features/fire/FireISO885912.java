package dev.purxiy.features.fire;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1058;
import net.minecraft.class_1079;
import net.minecraft.class_1080;
import net.minecraft.class_1088;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_7771;
import javax.annotation.Nullable;

final class FireISO885912 {
   static final FireISO885912 Q;
   static final FireISO885912 j;
   private static final class_2960[] f;
   private static final int r;
   private final class_2960 q;
   private final boolean b;
   private final FireISO885912.Inner_g[] B = new FireISO885912.Inner_g[2];
   @Nullable
   private class_1043 h;
   private int F = 1;
   private int T = 1;
   @Nullable
   private class_1058 K;
   private int e = -1;
   private int o = -1;
   private int i = -1;
   @Nullable
   private class_1058 v;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] g;

   private FireISO885912(class_2960 var1, boolean var2) {
      this.q = var1;
      this.b = var2;
   }

   class_2960 id() {
      return this.q;
   }

   boolean ensure(FireCustom var1) {
      long var2 = 81995955168412L;
      long var4 = var2 ^ 93125995461268L;
      class_310 var6 = class_310.method_1551();
      class_1058 var7 = var6.method_72703().method_73030(class_1088.field_5397);
      boolean var8 = !this.b || var1.F == this.e && var1.c == this.o && var1.g == this.i;
      if (this.h != null && var7 == this.K && var8) {
         return true;
      } else if (var7 == this.v) {
         return false;
      } else {
         try {
            this.J(var4, var6, var1);
            this.K = var7;
            this.e = var1.F;
            this.o = var1.c;
            this.i = var1.g;
            return true;
         } catch (Exception var10) {
            this.v = var7;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy could not read the fire textures", var10);
            return false;
         }
      }
   }

   @Nullable
   class_1043 texture() {
      return this.h;
   }

   int sprite(int var1, long var2, float[] var4) {
      FireISO885912.Inner_g var5 = this.B[var1];
      var4[0] = (float)var5.s / (float)this.F;
      var4[1] = (float)(var5.s + var5.U) / (float)this.F;
      var4[2] = (float)var5.v / (float)this.T;
      var4[3] = (float)var5.G;
      return var5.C[(int)Math.floorMod(var2, (long)var5.C.length)];
   }

   void frame(int var1, long var2, float[] var4) {
      FireISO885912.Inner_g var5 = this.B[var1];
      int var6 = var5.C[(int)Math.floorMod(var2, (long)var5.C.length)];
      var4[0] = (float)var5.s / (float)this.F;
      var4[1] = (float)(var6 * var5.v) / (float)this.T;
      var4[2] = (float)(var5.s + var5.U) / (float)this.F;
      var4[3] = (float)((var6 + 1) * var5.v) / (float)this.T;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void J(long var1, class_310 var3, FireCustom var4) throws Exception {
      byte var44 = 0;
      Throwable var46 = null;
      FireISO885912 var51 = null;
      FireISO885912 var53 = null;
      long var5 = var1 ^ 42949199365427L;
      long var7 = var1 ^ 50775365197278L;
      long var9 = var1 ^ 71162347894058L;
      class_1011[] var12 = new class_1011[2];
      byte var11 = 0;
      boolean var28 = false /* VF: Semaphore variable */;

      class_1011[] var50;
      label376: {
         try {
            var28 = true;
            int var13 = 0;

            label354: {
               FireISO885912.Inner_g[] var57;
               int var49 = 0;
               label353: {
                  while (true) {
                     if (var13 < 2) {
                        class_3298 var14 = var3.method_1478().getResourceOrThrow(f[var13]);
                        var44 = var11;
                        if (var1 < 0L) {
                           break label354;
                        }

                        if (var11 != 0) {
                           break;
                        }

                        InputStream var15 = var14.method_14482();

                        label383: {
                           try {
                              var12[var13] = class_1011.method_4309(var15);
                              if (var11 != 0) {
                                 break label383;
                              }
                           } catch (Throwable var31) {
                              if (var11 == 0) {
                                 label278: {
                                    InputStream var45 = var15;
                                    if (var1 > 0L) {
                                       if (var15 == null) {
                                          throw var31;
                                       }

                                       try {
                                          var45 = var15;
                                       } catch (Throwable var30) {
                                          var46 = var30;
                                          boolean var10001 = false;
                                          break label278;
                                       }
                                    }

                                    try {
                                       var45.close();
                                       throw var31;
                                    } catch (Throwable var29) {
                                       var46 = var29;
                                       boolean var56 = false;
                                    }
                                 }

                                 Throwable var17 = var46;
                                 var31.addSuppressed(var17);
                              }

                              throw var31;
                           }

                           InputStream var47 = var15;
                           if (var1 > 0L) {
                              if (var15 == null) {
                                 break label383;
                              }

                              var47 = var15;
                           }

                           var47.close();
                        }

                        FireISO885912.Inner_g[] var48 = this.B;
                        class_1011 var10002 = var12[var13];
                        Optional var10003 = var14.method_14481().method_43041(class_1079.field_55537);
                        int var10004 = var13;
                        if (var11 == 0) {
                           var10004 = var13 == 0 ? 0 : this.B[0].U;
                        }

                        var48[var13] = M(var10002, var5, var10003, var10004);
                        var13++;
                        if (var11 == 0) {
                           continue;
                        }
                     }

                     var49 = this.B[0].U;
                     var57 = this.B;
                     if (var1 < 1L) {
                        break label353;
                     }

                     var13 = this.B[0].U + this.B[1].U;
                     break;
                  }

                  var49 = this.B[0].v * this.B[0].G;
                  var57 = this.B;
               }

               var44 = (byte)Math.max(var49, var57[1].v * this.B[1].G);
            }

            int var34 = var44;
            class_1011 var36 = new class_1011(var13, var34, true);
            float[] var16 = this.b ? ramp(colours(var4)) : null;
            float[] var39 = new float[3];
            int var18 = 0;

            label372:
            while (true) {
               if (var18 < 2) {
                  var50 = var12;
                  int var58 = var11;
                  if (var1 >= 0L) {
                     if (var11 != 0) {
                        var28 = false;
                        break label376;
                     }

                     var58 = var18;
                  }

                  k(var12[var58], var9, this.B[var18], var36, var16, var39);
                  var18++;
                  if (var11 == 0) {
                     continue;
                  }
               }

               while (var1 <= 1L) {
                  var18++;
                  if (var11 == 0) {
                     continue label372;
                  }
               }

               label327: {
                  label326: {
                     var51 = this;
                     label325:
                     if (var11 == 0) {
                        if (this.h != null) {
                           var51 = this;
                           if (var11 != 0) {
                              break label325;
                           }

                           label321:
                           if (this.F == var13) {
                              var51 = this;
                              if (var11 != 0) {
                                 break label325;
                              }

                              int var52 = this.T;
                              if (var1 >= 1L) {
                                 if (this.T != var34) {
                                    break label321;
                                 }

                                 var53 = this;
                                 if (var1 < 0L) {
                                    break label327;
                                 }

                                 this.h.method_4526(var36);
                                 var52 = var11;
                                 this.h.method_4524();
                              }

                              if (var52 == 0) {
                                 break label326;
                              }
                           }
                        }

                        var51 = this;
                     }

                     var51.h = new class_1043(
                        dev.purxiy.loader.fabric.bridge.RenderBridge.label(() -> a(1313059260 + 1203, -1313059260 + -9104, (int)var7) + this.q.method_12832()), var36
                     );
                     var3.method_1531().method_4616(this.q, this.h);
                  }

                  this.F = var13;
                  var53 = this;
               }

               var53.T = var34;
               var28 = false;
               break;
            }
         } finally {
            if (var28) {
               class_1011[] var20 = var12;
               int var21 = var12.length;
               int var22 = 0;

               while (var22 < var21) {
                  class_1011 var23 = var20[var22];
                  byte var10000 = var11;
                  if (var1 > 0L) {
                     if (var11 == 0) {
                        label260: {
                           class_1011 var43 = var23;
                           if (var1 >= 1L) {
                              if (var23 == null) {
                                 break label260;
                              }

                              var43 = var23;
                           }

                           var43.close();
                        }

                        var22++;
                     }

                     var10000 = var11;
                  }

                  if (var10000 != 0) {
                     break;
                  }
               }
            }
         }

         var50 = var12;
      }

      class_1011[] var33 = var50;
      int var35 = var33.length;
      int var37 = 0;

      while (true) {
         if (var37 < var35) {
            class_1011 var38 = var33[var37];
            byte var54 = var11;
            if (var1 > 1L) {
               if (var11 != 0) {
                  break;
               }

               var54 = var11;
            }

            if (var1 > 0L) {
               if (var54 == 0) {
                  label295: {
                     class_1011 var55 = var38;
                     if (var1 >= 1L) {
                        if (var38 == null) {
                           break label295;
                        }

                        var55 = var38;
                     }

                     var55.close();
                  }

                  var37++;
               }

               var54 = var11;
            }

            if (var54 == 0) {
               continue;
            }
         }

         if (var1 >= 1L) {
         }
         break;
      }
   }

   private static FireISO885912.Inner_g M(class_1011 var0, long var1, Optional<class_1079> var3, int var4) {
      int var20 = 0;
      byte var21 = 0;
      byte var23 = 0;
      class_7771 var6;
      int var8;
      ArrayList<Integer> var9;
      ArrayList var19;
      int var25;
      label147: {
         byte var5;
         label151: {
            label152: {
               var6 = var3.<class_7771>map(var1x -> var1x.method_24143(var0.method_4307(), var0.method_4323()))
                  .orElse(new class_7771(var0.method_4307(), var0.method_4307()));
               int var7 = Math.max(1, var0.method_4307() / var6.comp_1049());
               var5 = 0;
               var8 = Math.max(1, var7 * (var0.method_4323() / var6.comp_1050()));
               var9 = new ArrayList<>();
               int var10 = var3.<Integer>map(class_1079::comp_3456).orElse(1);
               List var11 = var3.<List>flatMap(class_1079::comp_3453).orElse(List.of());
               List var10000 = var11;
               if (var5 == 0) {
                  label153: {
                     byte var18 = ((var11.isEmpty()) ? (byte)1 : (byte)0);
                     if (var1 >= 0L) {
                        if (var18 == 0) {
                           break label153;
                        }

                        var18 = 0;
                     }

                     int var12 = var18;

                     while (var12 < var8) {
                        var19 = var9;
                        if (var5 != 0) {
                           break label151;
                        }

                        label155: {
                           var20 = var9.size();
                           var25 = var5;
                           if (var1 >= 0L) {
                              if (var5 != 0) {
                                 break label155;
                              }

                              var25 = (short)19940;
                              long var10002 = 1092680002947923347L ^ var1;
                              var25 = (short)512;
                           }

                           if (var20 >= var25) {
                              break;
                           }

                           var20 = 0;
                        }

                        int var13 = var20;

                        label130: {
                           while (true) {
                              if (var13 < var10) {
                                 var21 = var5;
                                 if (var1 < 0L) {
                                    break label130;
                                 }

                                 if (var5 != 0) {
                                    break;
                                 }

                                 var9.add(var12);
                                 var13++;
                                 if (var5 == 0) {
                                    continue;
                                 }
                              }

                              if (var1 > 0L) {
                                 var12++;
                              }
                              break;
                           }

                           var21 = var5;
                        }

                        if (var21 != 0) {
                           break;
                        }
                     }

                     if (var1 <= 1L) {
                        return new FireISO885912.Inner_g(var4, var6.comp_1049(), var6.comp_1050(), var8, var9.stream().mapToInt(Integer::intValue).toArray());
                     }

                     if (var5 == 0) {
                        break label152;
                     }
                  }

                  var10000 = var11;
               }

               for (class_1080 var17 : (List<class_1080>)var10000) {
                  int var22 = var5;
                  if (var1 > 0L) {
                     if (var5 != 0) {
                        return new FireISO885912.Inner_g(var4, var6.comp_1049(), var6.comp_1050(), var8, var9.stream().mapToInt(Integer::intValue).toArray());
                     }

                     var22 = var17.method_4691(var10);
                  }

                  int var14 = var22;
                  int var15 = 0;

                  label158: {
                     while (var15 < var14) {
                        var19 = var9;
                        var25 = var5;
                        if (var1 < 1L) {
                           break label147;
                        }

                        if (var5 != 0) {
                           break label151;
                        }

                        var25 = var5;
                        if (var1 > 0L) {
                           if (var5 == 0) {
                              var23 = (byte)(var9.size());
                              if (var1 <= 0L) {
                                 break label158;
                              }

                              short var27 = 23778;
                              long var28 = 5336792389047757981L ^ var1;
                              if (var23 >= 512) {
                                 break;
                              }

                              var19 = var9;
                           }

                           var25 = Math.min(var17.comp_3451(), var8 - 1);
                        }

                        var19.add(var25);
                        var15++;
                        if (var5 != 0) {
                           break;
                        }
                     }

                     if (var1 < 0L) {
                        return new FireISO885912.Inner_g(var4, var6.comp_1049(), var6.comp_1050(), var8, var9.stream().mapToInt(Integer::intValue).toArray());
                     }

                     var23 = var5;
                  }

                  if (var23 != 0) {
                     break;
                  }
               }
            }

            if (var1 <= 0L) {
               return new FireISO885912.Inner_g(var4, var6.comp_1049(), var6.comp_1050(), var8, var9.stream().mapToInt(Integer::intValue).toArray());
            }

            var19 = var9;
         }

         var25 = var5;
      }

      if (var1 >= 0L) {
         if (var25 == 0) {
            if (!var19.isEmpty()) {
               return new FireISO885912.Inner_g(var4, var6.comp_1049(), var6.comp_1050(), var8, var9.stream().mapToInt(Integer::intValue).toArray());
            }

            var19 = var9;
         }

         var25 = 0;
      }

      var19.add(var25);
      return new FireISO885912.Inner_g(var4, var6.comp_1049(), var6.comp_1050(), var8, var9.stream().mapToInt(Integer::intValue).toArray());
   }

   private static void k(class_1011 var0, long var1, FireISO885912.Inner_g var3, @Nullable class_1011 var4, float[] var5, float[] var6) {
      long var7 = var1 ^ 41650480854840L;
      int var10 = Math.max(1, var0.method_4307() / var3.U);
      boolean var9 = false;
      int var11 = 0;

      while (var11 < var3.G) {
         int var12 = var11 % var10 * var3.U;
         int var13 = var11 / var10 * var3.v;
         int var14 = 0;

         int var10000;
         label65: {
            while (true) {
               if (var14 < var3.v) {
                  var10000 = ((var9) ? 1 : 0);
                  if (var1 < 0L) {
                     break label65;
                  }

                  if (var9) {
                     break;
                  }

                  int var15 = 0;

                  label59: {
                     while (true) {
                        if (var15 < var3.U) {
                           var10000 = ((var9) ? 1 : 0);
                           if (var1 <= 0L) {
                              break label59;
                           }

                           if (var9) {
                              break;
                           }

                           int var16 = var0.method_61940(var12 + var15, var13 + var14);
                           short var10001 = 2236;
                           long var10002 = 6585911610953255128L ^ var1;
                           int var17 = var16 >>> 24;
                           var10000 = var17;
                           if (!var9) {
                              var10000 = var17 == 0 ? 0 : (var5 == null ? var16 : d(var7, var16, var17, var5, var6));
                           }

                           int var18 = var10000;
                           var4.method_61941(var3.s + var15, var11 * var3.v + var14, var18);
                           var15++;
                           if (!var9) {
                              continue;
                           }
                        }

                        if (var1 > 0L) {
                           var14++;
                        }
                        break;
                     }

                     var10000 = ((var9) ? 1 : 0);
                  }

                  if ((var10000 == 0)) {
                     continue;
                  }
               }

               if (var1 >= 0L) {
                  var11++;
               }
               break;
            }

            var10000 = ((var9) ? 1 : 0);
         }

         if ((var10000) != 0) {
            break;
         }
      }
   }

   private static int d(long var0, int var2, int var3, float[] var4, float[] var5) {
      long var6 = var0 ^ 73099737632104L;
      int var10001 = 3223;
      long var10002 = 9169877479464467395L ^ var0;
      int var10000 = var2 >> 8;
      var10001 = (short)27492;
      var10002 = 3674918959670893629L ^ var0;
      float var8 = (float)(var10000 & 0xFF) / 255.0F;
      var10001 = (short)14707;
      var10002 = 1463877941194608164L ^ var0;
      float var9 = (float)(var2 & 0xFF) / 255.0F;
      float var10 = (float)Math.pow((double)Math.clamp(((var8 + 0.5F * var9) / 1.5F - 0.16F) / 0.5F, 0.0F, 1.0F), 0.75);
      o(var4, var10, var5, var6);
      var10001 = (short)27261;
      var10002 = 95305642823327015L ^ var0;
      var10000 = var3 << 24;
      var10001 = channel(var5[0]);
      short var21 = 16193;
      long var10003 = 8414300894764976153L ^ var0;
      var10000 |= var10001 << 16;
      var10001 = channel(var5[1]);
      short var22 = 18601;
      var10003 = 4447325107392331764L ^ var0;
      return var10000 | var10001 << 8 | channel(var5[2]);
   }

   static float[] colours(FireCustom var0) {
      long var1 = 72801480495885L;
      long var3 = var1 ^ 100286693325786L;
      float[] var5 = new float[9];
      a(var0.F, var5, 0, var3);
      a(var0.c, var5, 3, var3);
      a(var0.g, var5, 6, var3);
      return var5;
   }

   static float[] ramp(float[] var0) {
      long var1 = 87394874544536L;
      long var3 = var1 ^ 49472664698931L;
      float[] var5 = new float[12];

      for (int var6 = 0; var6 < 3; var6++) {
         var5[var6] = var0[3 + var6] + (var0[6 + var6] - var0[3 + var6]) * 0.45F;
         var5[3 + var6] = var0[3 + var6];
         var5[6 + var6] = var0[var6];
         var5[9 + var6] = var0[var6] + (1.0F - var0[var6]) * 0.7F;
      }

      Y(var3, var5, 0.35F);
      return var5;
   }

   private static void o(float[] param0, float param1, float[] param2, long param3) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:26 from source 23_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 5
      // 03: fload 1
      // 04: ldc_w 0.3
      // 07: fcmpg
      // 08: lload 3
      // 09: lconst_0
      // 0a: lcmp
      // 0b: ifle 12
      // 0e: ifge 25
      // 11: bipush 0
      // 12: istore 6
      // 14: bipush 0
      // 15: fload 1
      // 16: ldc_w 0.3
      // 19: fdiv
      // 1a: fstore 7
      // 1c: lload 3
      // 1d: lconst_0
      // 1e: lcmp
      // 1f: iflt 70
      // 22: ifeq 5f
      // 25: fload 1
      // 26: ldc_w 0.62
      // 29: fcmpg
      // 2a: ifge 45
      // 2d: bipush 3
      // 2e: istore 6
      // 30: bipush 0
      // 31: fload 1
      // 32: ldc_w 0.3
      // 35: fsub
      // 36: ldc_w 0.32
      // 39: fdiv
      // 3a: fstore 7
      // 3c: lload 3
      // 3d: lconst_0
      // 3e: lcmp
      // 3f: ifle 70
      // 42: ifeq 5f
      // 45: sipush 4297
      // 48: ldc2_w 6109093043036678910
      // 4b: lload 3
      // 4c: lxor
      // 4d: pop2
      // 4e: pop
      // 4f: ldc_w 6
      // 52: istore 6
      // 54: fload 1
      // 55: ldc_w 0.62
      // 58: fsub
      // 59: ldc_w 0.38
      // 5c: fdiv
      // 5d: fstore 7
      // 5f: fload 7
      // 61: fload 7
      // 63: fmul
      // 64: ldc_w 3.0
      // 67: fconst_2
      // 68: fload 7
      // 6a: fmul
      // 6b: fsub
      // 6c: fmul
      // 6d: fstore 7
      // 6f: bipush 0
      // 70: istore 8
      // 72: iload 8
      // 74: bipush 3
      // 75: if_icmpge 9f
      // 78: aload 2
      // 79: iload 8
      // 7b: aload 0
      // 7c: iload 6
      // 7e: iload 8
      // 80: iadd
      // 81: faload
      // 82: aload 0
      // 83: iload 6
      // 85: bipush 3
      // 86: iadd
      // 87: iload 8
      // 89: iadd
      // 8a: faload
      // 8b: aload 0
      // 8c: iload 6
      // 8e: iload 8
      // 90: iadd
      // 91: faload
      // 92: fsub
      // 93: fload 7
      // 95: fmul
      // 96: fadd
      // 97: fastore
      // 98: bipush 0
      // 99: iinc 8 1
      // 9c: ifeq 72
      // 9f: lload 3
      // a0: lconst_1
      // a1: lcmp
      // a2: iflt 98
      // a5: return
   }

   private static void Y(long param0, float[] param2, float param3) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: ldc_w 0.2126
      // 04: aload 2
      // 05: bipush 0
      // 06: faload
      // 07: fmul
      // 08: ldc_w 0.7152
      // 0b: aload 2
      // 0c: bipush 1
      // 0d: faload
      // 0e: fmul
      // 0f: fadd
      // 10: ldc_w 0.0722
      // 13: aload 2
      // 14: bipush 2
      // 15: faload
      // 16: fmul
      // 17: fadd
      // 18: fstore 5
      // 1a: istore 4
      // 1c: bipush 0
      // 1d: istore 6
      // 1f: iload 6
      // 21: bipush 3
      // 22: if_icmpge 4f
      // 25: aload 2
      // 26: iload 6
      // 28: fconst_0
      // 29: fload 5
      // 2b: aload 2
      // 2c: iload 6
      // 2e: faload
      // 2f: fload 5
      // 31: fsub
      // 32: fconst_1
      // 33: ldc_w 0.6
      // 36: fload 3
      // 37: fmul
      // 38: fadd
      // 39: fmul
      // 3a: fadd
      // 3b: fconst_1
      // 3c: ldc_w 0.38
      // 3f: fload 3
      // 40: fmul
      // 41: fsub
      // 42: fmul
      // 43: invokestatic java/lang/Math.max (FF)F
      // 46: fastore
      // 47: iload 4
      // 49: iinc 6 1
      // 4c: ifeq 1f
      // 4f: lload 0
      // 50: lconst_1
      // 51: lcmp
      // 52: iflt 47
      // 55: return
   }

   private static void a(int var0, float[] var1, int var2, long var3) {
      short var10003 = 28201;
      long var10004 = 5425878361322352049L ^ var3;
      int var10002 = var0 >> 16;
      var10003 = 14707;
      var10004 = 1463915345000217321L ^ var3;
      var1[var2] = (float)(var10002 & 0xFF) / 255.0F;
      int var10001 = var2 + 1;
      var10003 = 18601;
      var10004 = 4447428756757269305L ^ var3;
      var10002 = var0 >> 8;
      var10003 = 14707;
      var10004 = 1463915345000217321L ^ var3;
      var1[var10001] = (float)(var10002 & 0xFF) / 255.0F;
      var10001 = var2 + 2;
      var10003 = 14707;
      var10004 = 1463915345000217321L ^ var3;
      var1[var10001] = (float)(var0 & 0xFF) / 255.0F;
   }

   static int channel(float var0) {
      return Math.clamp((long)Math.round(var0 * 255.0F), 0, 255);
   }

   static void release() {
      for (FireISO885912 var3 : new FireISO885912[]{Q, j}) {
         if (var3.h != null) {
            class_310.method_1551().method_1531().method_4615(var3.q);
            var3.h = null;
         }

         var3.K = null;
         var3.v = null;
      }
   }
   static {
      long var13 = 4476618734474L;
      String[] var11 = new String[6];
      int var9 = 0;
      String var8 = "\u001d|xc9ûW\f\u000e;ê\t]\u0007j/~Ù¨Ø\u0019\rÿÐ\r{°Å@I\u0084À²\u0003«Y\u0002{×-\u0000I\u0083Y\u0006}\u0004ùØ\u0014u";
      int var10 = "\u001d|xc9ûW\f\u000e;ê\t]\u0007j/~Ù¨Ø\u0019\rÿÐ\r{°Å@I\u0084À²\u0003«Y\u0002{×-\u0000I\u0083Y\u0006}\u0004ùØ\u0014u".length();
      char var7 = 7;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var36;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var12 = 0;
               var36 = var23;
               int _vf_len_1 = var10003;
               char[] var48;
               int var10004;
               if (var10003 <= 1) {
                  var48 = var23;
                  var10004 = var12;
               } else {
                  var36 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var48 = var23;
                  var10004 = var12;
               }

               while (true) {
                  var48[var10004] = (char)(var48[var10004] ^ switch (var12 % 7) {
                     case 0 -> 31;
                     case 1 -> 16;
                     case 2 -> 16;
                     case 3 -> 77;
                     case 4 -> 97;
                     case 5 -> 48;
                     default -> 56;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var48 = var36;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var48 = var36;
                     var10004 = var12;
                  }
               }
            }

            String var55 = new String(var36).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var55;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     c = new String[6];
                     long[] var4 = new long[12];
                     int var1 = 0;
                     String var2 = "¯$[¼ûÂXl\u008a,¤\u0082_é\u0018h\u009d2@\u00870î\u0000\u0000e\u00adÙhë\u0095N,lë\u00ad`p\u0081ûRo@Pâ\u0088¾/\u0099ËtÖ\u0017z\u0011\u0080J²\u0092Ø,\u0098\u009aú¯ä@A£°\u0085~ü\u0093O×/t\\\u009c[";
                     int var3 = "¯$[¼ûÂXl\u008a,¤\u0082_é\u0018h\u009d2@\u00870î\u0000\u0000e\u00adÙhë\u0095N,lë\u00ad`p\u0081ûRo@Pâ\u0088¾/\u0099ËtÖ\u0017z\u0011\u0080J²\u0092Ø,\u0098\u009aú¯ä@A£°\u0085~ü\u0093O×/t\\\u009c["
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var30 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var30 = var1++;
                        long var42 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var56 = -1;

                        while (true) {
                           long var63 = var42 ^ var13;
                           switch (var56) {
                              case 0:
                                 var19[var30] = var63;
                                 if (var0 >= var3) {
                                    d = var4;
                                    g = new Integer[12];
                                    short var20 = 4737;
                                    r = 512;
                                    int var44 = -1262728380 + -((char)-748);
                                    int var58 = -1262859450 - -((char)-19190);
                                    int var64 = (int)var13;
                                    Q = new FireISO885912(dev.purxiy.loader.fabric.bridge.RenderBridge.id("fire"), true);
                                    int var45 = -1262728380 + -((char)-750);
                                    int var59 = 1262728380 + (char)-1724;
                                    int var65 = (int)var13;
                                    j = new FireISO885912(dev.purxiy.loader.fabric.bridge.RenderBridge.id("fire_vanilla"), false);
                                    class_2960[] var21 = new class_2960[2];
                                    int var60 = -1262728380 + -((char)-754);
                                    int var66 = -1262859450 - -((char)-6202);
                                    int var68 = (int)var13;
                                    var21[0] = class_2960.method_60656("textures/block/fire_0.png");
                                    int var61 = -1262728380 + -((char)-749);
                                    int var67 = 1262859450 - (char)-987;
                                    var68 = (int)var13;
                                    var21[1] = class_2960.method_60656("textures/block/fire_1.png");
                                    f = var21;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var63;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u009báîÛöf©KFFÌ\u009drD_\"";
                                 var3 = "\u009báîÛöf©KFFÌ\u009drD_\"".length();
                                 var0 = 0;
                           }

                           int var32 = var0;
                           var0 += 8;
                           var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var30 = var1++;
                           var42 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var56 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var55;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u008aÉ\u008aÕg-\u009c\u0089Ï¸XËSë8½VpèÊ¤-\u001f\u001a3ePõË\u0088\u0096ãðg·÷i³-\u0019\u001dÍÒK;xÍYH§àÖ\u0007'Ù\u0093kå/F\bKP\u001f\\";
                  var10 = "\u008aÉ\u008aÕg-\u009c\u0089Ï¸XËSë8½VpèÊ¤-\u001f\u001a3ePõË\u0088\u0096ãðg·÷i³-\u0019\u001dÍÒK;xÍYH§àÖ\u0007'Ù\u0093kå/F\bKP\u001f\\"
                     .length();
                  var7 = '\'';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -19015) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 200;
            case 1 -> 181;
            case 2 -> 16;
            case 3 -> 173;
            case 4 -> 4;
            case 5 -> 119;
            case 6 -> 121;
            case 7 -> 247;
            case 8 -> 54;
            case 9 -> 252;
            case 10 -> 61;
            case 11 -> 28;
            case 12 -> 253;
            case 13 -> 155;
            case 14 -> 122;
            case 15 -> 230;
            case 16 -> 72;
            case 17 -> 19;
            case 18 -> 185;
            case 19 -> 221;
            case 20 -> 254;
            case 21 -> 76;
            case 22 -> 179;
            case 23 -> 48;
            case 24 -> 47;
            case 25 -> 88;
            case 26 -> 156;
            case 27 -> 126;
            case 28 -> 238;
            case 29 -> 22;
            case 30 -> 138;
            case 31 -> 139;
            case 32 -> 246;
            case 33 -> 135;
            case 34 -> 174;
            case 35 -> 99;
            case 36 -> 144;
            case 37 -> 177;
            case 38 -> 237;
            case 39 -> 147;
            case 40 -> 108;
            case 41 -> 206;
            case 42 -> 233;
            case 43 -> 66;
            case 44 -> 207;
            case 45 -> 157;
            case 46 -> 42;
            case 47 -> 164;
            case 48 -> 232;
            case 49 -> 38;
            case 50 -> 31;
            case 51 -> 199;
            case 52 -> 94;
            case 53 -> 249;
            case 54 -> 176;
            case 55 -> 83;
            case 56 -> 131;
            case 57 -> 201;
            case 58 -> 193;
            case 59 -> 73;
            case 60 -> 198;
            case 61 -> 36;
            case 62 -> 15;
            case 63 -> 49;
            case 64 -> 27;
            case 65 -> 58;
            case 66 -> 0;
            case 67 -> 220;
            case 68 -> 74;
            case 69 -> 56;
            case 70 -> 194;
            case 71 -> 214;
            case 72 -> 161;
            case 73 -> 186;
            case 74 -> 78;
            case 75 -> 183;
            case 76 -> 150;
            case 77 -> 203;
            case 78 -> 39;
            case 79 -> 229;
            case 80 -> 23;
            case 81 -> 95;
            case 82 -> 3;
            case 83 -> 219;
            case 84 -> 34;
            case 85 -> 236;
            case 86 -> 17;
            case 87 -> 79;
            case 88 -> 32;
            case 89 -> 171;
            case 90 -> 231;
            case 91 -> 152;
            case 92 -> 46;
            case 93 -> 93;
            case 94 -> 242;
            case 95 -> 7;
            case 96 -> 124;
            case 97 -> 180;
            case 98 -> 26;
            case 99 -> 102;
            case 100 -> 86;
            case 101 -> 218;
            case 102 -> 134;
            case 103 -> 245;
            case 104 -> 113;
            case 105 -> 5;
            case 106 -> 168;
            case 107 -> 82;
            case 108 -> 40;
            case 109 -> 145;
            case 110 -> 14;
            case 111 -> 10;
            case 112 -> 224;
            case 113 -> 51;
            case 114 -> 129;
            case 115 -> 125;
            case 116 -> 137;
            case 117 -> 234;
            case 118 -> 228;
            case 119 -> 133;
            case 120 -> 96;
            case 121 -> 89;
            case 122 -> 130;
            case 123 -> 41;
            case 124 -> 211;
            case 125 -> 80;
            case 126 -> 182;
            case 127 -> 196;
            case 128 -> 8;
            case 129 -> 97;
            case 130 -> 55;
            case 131 -> 223;
            case 132 -> 195;
            case 133 -> 240;
            case 134 -> 225;
            case 135 -> 162;
            case 136 -> 251;
            case 137 -> 202;
            case 138 -> 84;
            case 139 -> 165;
            case 140 -> 107;
            case 141 -> 132;
            case 142 -> 112;
            case 143 -> 63;
            case 144 -> 71;
            case 145 -> 148;
            case 146 -> 167;
            case 147 -> 50;
            case 148 -> 65;
            case 149 -> 35;
            case 150 -> 143;
            case 151 -> 68;
            case 152 -> 12;
            case 153 -> 9;
            case 154 -> 117;
            case 155 -> 116;
            case 156 -> 64;
            case 157 -> 21;
            case 158 -> 244;
            case 159 -> 43;
            case 160 -> 53;
            case 161 -> 217;
            case 162 -> 33;
            case 163 -> 210;
            case 164 -> 248;
            case 165 -> 52;
            case 166 -> 98;
            case 167 -> 141;
            case 168 -> 13;
            case 169 -> 235;
            case 170 -> 159;
            case 171 -> 109;
            case 172 -> 91;
            case 173 -> 127;
            case 174 -> 69;
            case 175 -> 44;
            case 176 -> 25;
            case 177 -> 151;
            case 178 -> 169;
            case 179 -> 115;
            case 180 -> 81;
            case 181 -> 216;
            case 182 -> 160;
            case 183 -> 110;
            case 184 -> 239;
            case 185 -> 30;
            case 186 -> 163;
            case 187 -> 188;
            case 188 -> 104;
            case 189 -> 101;
            case 190 -> 184;
            case 191 -> 67;
            case 192 -> 205;
            case 193 -> 24;
            case 194 -> 1;
            case 195 -> 222;
            case 196 -> 158;
            case 197 -> 142;
            case 198 -> 255;
            case 199 -> 103;
            case 200 -> 106;
            case 201 -> 215;
            case 202 -> 170;
            case 203 -> 204;
            case 204 -> 29;
            case 205 -> 212;
            case 206 -> 241;
            case 207 -> 11;
            case 208 -> 227;
            case 209 -> 37;
            case 210 -> 59;
            case 211 -> 172;
            case 212 -> 189;
            case 213 -> 208;
            case 214 -> 140;
            case 215 -> 226;
            case 216 -> 45;
            case 217 -> 87;
            case 218 -> 2;
            case 219 -> 192;
            case 220 -> 60;
            case 221 -> 6;
            case 222 -> 105;
            case 223 -> 111;
            case 224 -> 128;
            case 225 -> 178;
            case 226 -> 70;
            case 227 -> 120;
            case 228 -> 20;
            case 229 -> 166;
            case 230 -> 90;
            case 231 -> 175;
            case 232 -> 114;
            case 233 -> 197;
            case 234 -> 250;
            case 235 -> 149;
            case 236 -> 153;
            case 237 -> 85;
            case 238 -> 191;
            case 239 -> 18;
            case 240 -> 187;
            case 241 -> 213;
            case 242 -> 62;
            case 243 -> 209;
            case 244 -> 100;
            case 245 -> 146;
            case 246 -> 75;
            case 247 -> 190;
            case 248 -> 243;
            case 249 -> 92;
            case 250 -> 57;
            case 251 -> 123;
            case 252 -> 77;
            case 253 -> 136;
            case 254 -> 118;
            default -> 154;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27463;
      if (g[var3] == null) {
         g[var3] = (int)(d[var3] ^ var1);
      }

      return g[var3];
   }

   private static record Inner_g(int s, int U, int v, int G, int[] C) {
      public int x() {
         return this.s;
      }

      public int width() {
         return this.U;
      }

      public int height() {
         return this.v;
      }

      public int frames() {
         return this.G;
      }

      public int[] ticks() {
         return this.C;
      }
   }
}
