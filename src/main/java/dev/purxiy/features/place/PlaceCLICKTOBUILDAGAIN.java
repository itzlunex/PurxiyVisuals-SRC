package dev.purxiy.features.place;

import dev.purxiy.ui.theme.ThemeUniforms;
import dev.purxiy.ui.theme.ThemePalette;
import dev.purxiy.ui.canvas.UiCanvas;
import dev.purxiy.loader.fabric.FabricListener_W;
import dev.purxiy.gfx.GfxHelper_L;
import dev.purxiy.gfx.GfxAlphaDepth;
import dev.purxiy.gfx.font.FontInterRegular;

public final class PlaceCLICKTOBUILDAGAIN {
   public static final float g = 214.0F;
   private static final float L = 51.0F;
   private static final float b = 8.0F;
   private static final int K;
   private static final int[][] G;
   private static final float I = 0.45F;
   private static final float Q = 1.1F;
   private final PlaceAnimationModule C;
   private final Object A = new Object();
   private final PlaceMotion.w T = new PlaceMotion.w();
   private final float[] d = new float[8];
   private final float[] k = new float[8];
   private float W;
   private float u;
   private float w;
   private float z;
   private boolean R;
   private static final String[] a;
   private static final String[] c;
   private static final long[] e;
   private static final Integer[] f;

   public PlaceCLICKTOBUILDAGAIN(PlaceAnimationModule var1) {
      this.C = var1;
   }

   public void render(UiCanvas var1, float var2, float var3, float var4, boolean var5) {
      long var6 = 55825075141245L;
      long var8 = (var6 ^ 95651405642267L) >>> 16;
      int var10 = (int)((var6 ^ 95651405642267L) << 48 >>> 48);
      long var11 = var6 ^ 60487680247896L;
      this.u = var2;
      this.w = var3;
      this.z = var4;
      this.R = var5;
      GfxAlphaDepth var13 = var1.canvas;
      var13.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "Build, and every block grows into place", var2, var3 + 10.0F, 13.5F, ThemePalette.TEXT);
      var13.text(dev.purxiy.gfx.font.FontInterRegular.REGULAR, "Each one springs to its size as you place it", var2, var3 + 30.0F, 11.5F, ThemePalette.TEXT_2);
      float var14 = var3 + 51.0F;
      float var15 = 155.0F;
      boolean var16 = var5 && var1.hover(this.A, var2, var14, var4, var15, UiCanvas.e.HAND);
      this.W = this.W + var1.dt;
      float var17 = this.k(var11);
      if (this.W > var17) {
         this.W -= var17;
      }

      var13.roundRectGradient(var2, var14, var4, var15, 12.0F, 90.0F, dev.purxiy.ui.theme.ThemeUniforms.tint(-15396828), dev.purxiy.ui.theme.ThemeUniforms.tint(-16317171));
      var13.pushClip(var2, var14, var4, var15, 12.0F);
      this.p(var13, var2 + var4 * 0.5F, var14 + var15 * 0.6F, var4, var8, (char)var10, var15);
      var13.popClip();
      var13.roundRectOutline(var2, var14, var4, var15, 12.0F, 1.0F, var16 ? dev.purxiy.ui.theme.ThemeUniforms.tint(1086692853) : dev.purxiy.ui.theme.ThemeUniforms.tint(633708021));
      var13.text(dev.purxiy.gfx.font.FontInterRegular.MEDIUM, "CLICK TO BUILD AGAIN", var2 + 14.0F, var14 + 12.0F, 8.5F, var16 ? ThemePalette.TEXT_2 : ThemePalette.TEXT_3);
   }

   private float u() {
      return Math.clamp(this.C.l.floatValue() * 0.55F, 0.16F, 0.45F);
   }

   private float w(int var1) {
      return 0.45F + (float)var1 * this.u();
   }

   private float a() {
      return this.w(G.length - 1) + this.C.l.floatValue() + 1.1F;
   }

   private float K(int var1) {
      return this.a() + (float)(G.length - 1 - var1) * this.u() * 0.7F;
   }

   private float k(long var1) {
      boolean var3 = false;
      return this.C.L.enabled() ? this.K(0) + this.C.l.floatValue() * 0.8F + 0.5F : this.a() + 0.45F;
   }

   private void p(GfxAlphaDepth var1, float var2, float var3, float var4, long var5, char var7, float var8) {
      long var9 = var5 << 16 | (long)var7 << 48 >>> 48;
      long var11 = var9 ^ 29805623055183L;
      long var13 = var9 ^ 119587008946923L;
      PlaceCustom var16 = dev.purxiy.features.place.PlaceCustom.resolve(this.C.D.get(), this.C.q.argb());
      float var17 = Math.clamp(var4 / 15.0F, 18.0F, 30.0F);
      float var18 = var17 * 0.5F;
      boolean var15 = false;
      float var19 = var17 * 1.12F;
      float var20 = this.C.L.enabled() ? 1.0F : 1.0F - Math.clamp((this.W - this.a()) / 0.35F, 0.0F, 1.0F);
      this.B(var1, var2, var3, var4, var13, var8, var17, var18);
      int var21 = a(24158, 537438518379754730L ^ var9);

      while (var21 <= a(3909, 2833329576987780594L ^ var9)) {
         int var22 = 0;

         int var10000;
         label81: {
            while (true) {
               if (var22 < 3) {
                  var10000 = ((var15) ? 1 : 0);
                  if (var7 <= 0) {
                     break label81;
                  }

                  if (var15) {
                     break;
                  }

                  int var23 = 0;

                  label75: {
                     while (true) {
                        if (var23 < G.length) {
                           var10000 = ((var15) ? 1 : 0);
                           if (var5 <= 0L) {
                              break label75;
                           }

                           if (var15) {
                              break;
                           }

                           int[] var24 = G[var23];
                           var10000 = ((var15) ? 1 : 0);
                           if (var5 >= 0L) {
                              if (!var15) {
                                 label65: {
                                    var10000 = var24[0];
                                    int var10001 = var24[2];
                                    if (var7 >= 0) {
                                       if (var10000 + var10001 != var21) {
                                          break label65;
                                       }

                                       var10000 = var24[1];
                                       var10001 = var22;
                                    }

                                    if (var10000 == var10001) {
                                       this.x(var1, var23, var2, var11, var3, var17, var18, var19, var16, var20);
                                    }
                                 }

                                 var23++;
                              }

                              var10000 = ((var15) ? 1 : 0);
                           }

                           if ((var10000 == 0)) {
                              continue;
                           }
                        }

                        if (var5 >= 0L) {
                           var22++;
                        }
                        break;
                     }

                     var10000 = ((var15) ? 1 : 0);
                  }

                  if ((var10000 == 0)) {
                     continue;
                  }
               }

               if (var7 > 0) {
                  var21++;
               }
               break;
            }

            var10000 = ((var15) ? 1 : 0);
         }

         if ((var10000) != 0) {
            break;
         }
      }
   }
   private void B(GfxAlphaDepth var1, float var2, float var3, float var4, long var5, float var7, float var8, float var9) {
      int var11 = a(3325, 7455024241665655973L ^ var5);
      byte var10 = 0;

      label45:
      while (true) {
         while (var11 <= 3 || var5 <= 1L) {
            label41:
            while (true) {
               int var12 = a(5252, 6014396147788602563L ^ var5);

               while (var12 <= 3) {
                  float var13 = var2 + (float)(var12 - var11) * var8;
                  float var14 = var3 + (float)(var12 + var11) * var9;
                  float var15 = (var13 - var2) / (var4 * 0.5F);
                  float var16 = (var14 - var3) / (var7 * 0.55F);
                  float var17 = Math.clamp(1.2F - (float)Math.sqrt((double)(var15 * var15 + var16 * var16)), 0.0F, 1.0F);
                  int var22 = var12 * a(18914, 9206102259550814628L ^ var5);
                  int var10001 = var11;
                  int var10002 = a(10505, 552129959346954569L ^ var5);

                  int var19;
                  do {
                     var22 += var10001 * var10002;
                     if (var10 != 0) {
                        continue label41;
                     }

                     float var18 = (float)(var22 & a(6905, 4313304632905814707L ^ var5)) / 7.0F;
                     var22 = var10;
                     var19 = GfxHelper_L.lerp(
                        dev.purxiy.ui.theme.ThemeUniforms.tint(a(28032, 6238237523739256273L ^ var5)),
                        GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(a(31887, 8223802341031032011L ^ var5)), dev.purxiy.ui.theme.ThemeUniforms.tint(a(16978, 7062036808123779612L ^ var5)), var18),
                        var17
                     );
                     var10001 = var19;
                     var10002 = 24833;
                  } while (var5 < 1L);

                  int var20 = GfxHelper_L.lerp(var19, dev.purxiy.ui.theme.ThemeUniforms.tint(a(24833, 2249071324992678221L ^ var5)), 0.16F * var17);
                  var1.triangle(var13, var14 - var9, var13 + var8, var14, var13, var14 + var9, var20, var19, var19);
                  var1.triangle(var13, var14 - var9, var13, var14 + var9, var13 - var8, var14, var20, var19, var19);
                  int var21 = GfxHelper_L.withAlpha(-1, 0.06F * var17);
                  var1.line(var13 - var8, var14, var13, var14 - var9, 0.8F, var21);
                  var1.line(var13, var14 - var9, var13 + var8, var14, 0.8F, var21);
                  var12++;
                  if (var10 != 0) {
                     break;
                  }
               }

               if (var5 <= 1L) {
                  return;
               }

               var11++;
               if (var10 == 0) {
                  continue label45;
               }

               if (var5 > 1L) {
                  break;
               }
            }

            return;
         }

         return;
      }
   }

   private void x(GfxAlphaDepth param1, int param2, float param3, long param4, float param6, float param7, float param8, float param9, PlaceCustom param10, float param11) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:142 from source 124_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:72)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:52)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:40)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:292)
      //
      // Bytecode:
      // 000: lload 4
      // 002: dup2
      // 003: ldc2_w 47905424032283
      // 006: lxor
      // 007: lstore 12
      // 009: dup2
      // 00a: ldc2_w 124720386880103
      // 00d: lxor
      // 00e: lstore 14
      // 010: dup2
      // 011: ldc2_w 132299895082696
      // 014: lxor
      // 015: lstore 16
      // 017: pop2
      // 018: bipush 0
      // 019: aload 0
      // 01a: getfield dev/purxiy/features/place/v.C Ldev/purxiy/features/place/PlaceAnimationModule;
      // 01d: getfield dev/purxiy/features/place/PlaceAnimationModule.l Ldev/purxiy/d/d/e;
      // 020: invokevirtual dev/purxiy/d/d/e.floatValue ()F
      // 023: fstore 19
      // 025: aload 0
      // 026: getfield dev/purxiy/features/place/v.W F
      // 029: aload 0
      // 02a: iload 2
      // 02b: invokevirtual dev/purxiy/features/place/v.w (I)F
      // 02e: fsub
      // 02f: fstore 20
      // 031: istore 18
      // 033: fload 20
      // 035: fconst_0
      // 036: iload 18
      // 038: ifne 042
      // 03b: fcmpg
      // 03c: iflt 04b
      // 03f: fload 11
      // 041: fconst_0
      // 042: fcmpg
      // 043: iload 18
      // 045: ifne 05b
      // 048: ifgt 04c
      // 04b: return
      // 04c: aload 0
      // 04d: iload 18
      // 04f: ifne 05f
      // 052: getfield dev/purxiy/features/place/v.C Ldev/purxiy/features/place/PlaceAnimationModule;
      // 055: getfield dev/purxiy/features/place/PlaceAnimationModule.L Ldev/purxiy/d/d/q;
      // 058: invokevirtual dev/purxiy/d/d/q.enabled ()Z
      // 05b: ifeq 074
      // 05e: aload 0
      // 05f: getfield dev/purxiy/features/place/v.W F
      // 062: aload 0
      // 063: iload 2
      // 064: invokevirtual dev/purxiy/features/place/v.K (I)F
      // 067: fcmpl
      // 068: iload 18
      // 06a: ifne 071
      // 06d: iflt 074
      // 070: bipush 1
      // 071: goto 075
      // 074: bipush 0
      // 075: istore 21
      // 077: aload 0
      // 078: getfield dev/purxiy/features/place/v.C Ldev/purxiy/features/place/PlaceAnimationModule;
      // 07b: invokevirtual dev/purxiy/features/place/PlaceAnimationModule.motionStyle ()Ldev/purxiy/features/place/PlaceMotion$Style;
      // 07e: astore 22
      // 080: iload 21
      // 082: ifeq 0c8
      // 085: aload 0
      // 086: getfield dev/purxiy/features/place/v.W F
      // 089: aload 0
      // 08a: iload 2
      // 08b: invokevirtual dev/purxiy/features/place/v.K (I)F
      // 08e: fsub
      // 08f: fload 19
      // 091: ldc 0.8
      // 093: fmul
      // 094: fdiv
      // 095: fstore 23
      // 097: iload 18
      // 099: lload 4
      // 09b: lconst_1
      // 09c: lcmp
      // 09d: iflt 0be
      // 0a0: ifne 0bc
      // 0a3: fload 23
      // 0a5: lload 4
      // 0a7: lconst_1
      // 0a8: lcmp
      // 0a9: ifle 0b4
      // 0ac: fconst_1
      // 0ad: fcmpl
      // 0ae: iflt 0b2
      // 0b1: return
      // 0b2: fload 23
      // 0b4: aload 0
      // 0b5: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 0b8: invokestatic dev/purxiy/features/place/PlaceMotion.broken (FLdev/purxiy/features/place/PlaceMotion$w;)Ldev/purxiy/features/place/PlaceMotion$w;
      // 0bb: pop
      // 0bc: iload 18
      // 0be: lload 4
      // 0c0: lconst_1
      // 0c1: lcmp
      // 0c2: ifle 0e3
      // 0c5: ifeq 0e1
      // 0c8: aload 22
      // 0ca: fload 20
      // 0cc: fload 19
      // 0ce: fdiv
      // 0cf: aload 0
      // 0d0: getfield dev/purxiy/features/place/v.C Ldev/purxiy/features/place/PlaceAnimationModule;
      // 0d3: getfield dev/purxiy/features/place/PlaceAnimationModule.J Ldev/purxiy/d/d/e;
      // 0d6: invokevirtual dev/purxiy/d/d/e.floatValue ()F
      // 0d9: aload 0
      // 0da: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 0dd: invokestatic dev/purxiy/features/place/PlaceMotion.placed (Ldev/purxiy/features/place/PlaceMotion$Style;FFLdev/purxiy/features/place/PlaceMotion$w;)Ldev/purxiy/features/place/PlaceMotion$w;
      // 0e0: pop
      // 0e1: iload 21
      // 0e3: iload 18
      // 0e5: lload 4
      // 0e7: lconst_0
      // 0e8: lcmp
      // 0e9: iflt 0f9
      // 0ec: ifne 0f7
      // 0ef: ifne 103
      // 0f2: aload 22
      // 0f4: invokevirtual dev/purxiy/features/place/PlaceMotion$Style.fromFace ()Z
      // 0f7: iload 18
      // 0f9: ifne 100
      // 0fc: ifeq 103
      // 0ff: bipush 1
      // 100: goto 104
      // 103: bipush 0
      // 104: istore 23
      // 106: getstatic dev/purxiy/features/place/v.G [[I
      // 109: iload 2
      // 10a: aaload
      // 10b: astore 24
      // 10d: iload 23
      // 10f: ifeq 116
      // 112: fconst_0
      // 113: goto 118
      // 116: ldc 0.5
      // 118: fstore 25
      // 11a: aload 0
      // 11b: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 11e: getfield dev/purxiy/features/place/PlaceMotion$w.h F
      // 121: f2d
      // 122: invokestatic java/lang/Math.cos (D)D
      // 125: d2f
      // 126: fstore 26
      // 128: aload 0
      // 129: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 12c: getfield dev/purxiy/features/place/PlaceMotion$w.h F
      // 12f: f2d
      // 130: invokestatic java/lang/Math.sin (D)D
      // 133: d2f
      // 134: fstore 27
      // 136: bipush 0
      // 137: istore 28
      // 139: iload 28
      // 13b: sipush 4781
      // 13e: ldc2_w 4370956762449963858
      // 141: lload 4
      // 143: lxor
      // 144: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 147: if_icmpge 21e
      // 14a: iload 28
      // 14c: bipush 1
      // 14d: iand
      // 14e: ifne 155
      // 151: fconst_0
      // 152: goto 156
      // 155: fconst_1
      // 156: ldc 0.5
      // 158: fsub
      // 159: fstore 29
      // 15b: iload 28
      // 15d: bipush 2
      // 15e: iand
      // 15f: ifne 166
      // 162: fconst_0
      // 163: goto 167
      // 166: fconst_1
      // 167: fload 25
      // 169: fsub
      // 16a: fstore 30
      // 16c: iload 28
      // 16e: bipush 4
      // 16f: iand
      // 170: ifne 177
      // 173: fconst_0
      // 174: goto 178
      // 177: fconst_1
      // 178: ldc 0.5
      // 17a: fsub
      // 17b: fstore 31
      // 17d: iload 18
      // 17f: fload 29
      // 181: aload 0
      // 182: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 185: getfield dev/purxiy/features/place/PlaceMotion$w.t F
      // 188: fmul
      // 189: fstore 29
      // 18b: fload 31
      // 18d: aload 0
      // 18e: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 191: getfield dev/purxiy/features/place/PlaceMotion$w.t F
      // 194: fmul
      // 195: fstore 31
      // 197: fload 30
      // 199: aload 0
      // 19a: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 19d: getfield dev/purxiy/features/place/PlaceMotion$w.Z F
      // 1a0: fmul
      // 1a1: fstore 30
      // 1a3: fload 29
      // 1a5: fload 26
      // 1a7: fmul
      // 1a8: fload 31
      // 1aa: fload 27
      // 1ac: fmul
      // 1ad: fadd
      // 1ae: fstore 32
      // 1b0: fload 29
      // 1b2: fneg
      // 1b3: fload 27
      // 1b5: fmul
      // 1b6: fload 31
      // 1b8: fload 26
      // 1ba: fmul
      // 1bb: fadd
      // 1bc: fstore 33
      // 1be: aload 24
      // 1c0: bipush 0
      // 1c1: iaload
      // 1c2: i2f
      // 1c3: ldc 0.5
      // 1c5: fadd
      // 1c6: fload 32
      // 1c8: fadd
      // 1c9: fstore 34
      // 1cb: aload 24
      // 1cd: bipush 1
      // 1ce: iaload
      // 1cf: i2f
      // 1d0: fload 25
      // 1d2: fadd
      // 1d3: fload 30
      // 1d5: fadd
      // 1d6: aload 0
      // 1d7: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 1da: getfield dev/purxiy/features/place/PlaceMotion$w.u F
      // 1dd: fadd
      // 1de: fstore 35
      // 1e0: aload 24
      // 1e2: bipush 2
      // 1e3: iaload
      // 1e4: i2f
      // 1e5: ldc 0.5
      // 1e7: fadd
      // 1e8: fload 33
      // 1ea: fadd
      // 1eb: fstore 36
      // 1ed: aload 0
      // 1ee: getfield dev/purxiy/features/place/v.d [F
      // 1f1: iload 28
      // 1f3: fload 3
      // 1f4: fload 34
      // 1f6: fload 36
      // 1f8: fsub
      // 1f9: fload 7
      // 1fb: fmul
      // 1fc: fadd
      // 1fd: fastore
      // 1fe: aload 0
      // 1ff: getfield dev/purxiy/features/place/v.k [F
      // 202: iload 28
      // 204: fload 6
      // 206: fload 34
      // 208: fload 36
      // 20a: fadd
      // 20b: fconst_1
      // 20c: fsub
      // 20d: fload 8
      // 20f: fmul
      // 210: fadd
      // 211: fload 35
      // 213: fload 9
      // 215: fmul
      // 216: fsub
      // 217: fastore
      // 218: iinc 28 1
      // 21b: ifeq 139
      // 21e: lload 4
      // 220: lconst_1
      // 221: lcmp
      // 222: iflt 155
      // 225: aload 0
      // 226: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 229: getfield dev/purxiy/features/place/PlaceMotion$w.t F
      // 22c: fconst_0
      // 22d: invokestatic java/lang/Math.max (FF)F
      // 230: fstore 28
      // 232: aload 0
      // 233: getfield dev/purxiy/features/place/v.C Ldev/purxiy/features/place/PlaceAnimationModule;
      // 236: getfield dev/purxiy/features/place/PlaceAnimationModule.v Ldev/purxiy/d/d/e;
      // 239: invokevirtual dev/purxiy/d/d/e.floatValue ()F
      // 23c: aload 0
      // 23d: getfield dev/purxiy/features/place/v.T Ldev/purxiy/features/place/PlaceMotion$w;
      // 240: getfield dev/purxiy/features/place/PlaceMotion$w.W F
      // 243: fmul
      // 244: fstore 29
      // 246: aload 10
      // 248: getfield dev/purxiy/features/place/f.V I
      // 24b: lload 12
      // 24d: invokestatic dev/purxiy/features/place/v.C (IJ)I
      // 250: bipush -1
      // 251: ldc 0.45
      // 253: invokestatic dev/purxiy/x/l.lerp (IIF)I
      // 256: istore 30
      // 258: fload 3
      // 259: aload 24
      // 25b: bipush 0
      // 25c: iaload
      // 25d: aload 24
      // 25f: bipush 2
      // 260: iaload
      // 261: isub
      // 262: i2f
      // 263: fload 7
      // 265: fmul
      // 266: fadd
      // 267: fstore 31
      // 269: fload 6
      // 26b: aload 24
      // 26d: bipush 0
      // 26e: iaload
      // 26f: aload 24
      // 271: bipush 2
      // 272: iaload
      // 273: iadd
      // 274: i2f
      // 275: fload 8
      // 277: fmul
      // 278: fadd
      // 279: aload 24
      // 27b: bipush 1
      // 27c: iaload
      // 27d: i2f
      // 27e: fload 9
      // 280: fmul
      // 281: fsub
      // 282: fstore 32
      // 284: aload 1
      // 285: fload 31
      // 287: fload 32
      // 289: fload 7
      // 28b: ldc_w 0.75
      // 28e: fmul
      // 28f: fload 28
      // 291: fmul
      // 292: fload 7
      // 294: ldc 0.5
      // 296: fmul
      // 297: sipush 8134
      // 29a: ldc2_w 3432964636526110240
      // 29d: lload 4
      // 29f: lxor
      // 2a0: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 2a3: ldc_w 0.35
      // 2a6: fload 11
      // 2a8: fmul
      // 2a9: fload 28
      // 2ab: fconst_1
      // 2ac: invokestatic java/lang/Math.min (FF)F
      // 2af: fmul
      // 2b0: invokestatic dev/purxiy/x/l.withAlpha (IF)I
      // 2b3: invokevirtual dev/purxiy/x/p.softCircle (FFFFI)V
      // 2b6: fload 29
      // 2b8: lload 4
      // 2ba: lconst_0
      // 2bb: lcmp
      // 2bc: iflt 375
      // 2bf: ldc_w 0.01
      // 2c2: iload 18
      // 2c4: ifne 374
      // 2c7: fcmpl
      // 2c8: lload 4
      // 2ca: lconst_1
      // 2cb: lcmp
      // 2cc: ifle 370
      // 2cf: ifle 355
      // 2d2: fconst_0
      // 2d3: fstore 33
      // 2d5: fconst_0
      // 2d6: fstore 34
      // 2d8: bipush 0
      // 2d9: istore 35
      // 2db: iload 35
      // 2dd: sipush 4781
      // 2e0: ldc2_w 4370956762449963858
      // 2e3: lload 4
      // 2e5: lxor
      // 2e6: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 2e9: if_icmpge 31e
      // 2ec: fload 33
      // 2ee: aload 0
      // 2ef: getfield dev/purxiy/features/place/v.d [F
      // 2f2: iload 35
      // 2f4: faload
      // 2f5: ldc 8.0
      // 2f7: fdiv
      // 2f8: fadd
      // 2f9: fstore 33
      // 2fb: fload 34
      // 2fd: lload 4
      // 2ff: lconst_0
      // 300: lcmp
      // 301: iflt 314
      // 304: aload 0
      // 305: getfield dev/purxiy/features/place/v.k [F
      // 308: iload 35
      // 30a: faload
      // 30b: iload 18
      // 30d: ifne 374
      // 310: ldc 8.0
      // 312: fdiv
      // 313: fadd
      // 314: fstore 34
      // 316: iload 18
      // 318: iinc 35 1
      // 31b: ifeq 2db
      // 31e: lload 4
      // 320: lconst_0
      // 321: lcmp
      // 322: ifle 2fb
      // 325: aload 1
      // 326: fload 33
      // 328: fload 34
      // 32a: fload 7
      // 32c: ldc_w 0.9
      // 32f: ldc 0.6
      // 331: fload 28
      // 333: fmul
      // 334: fadd
      // 335: fmul
      // 336: fload 7
      // 338: ldc_w 0.9
      // 33b: fmul
      // 33c: aload 10
      // 33e: getfield dev/purxiy/features/place/f.V I
      // 341: lload 12
      // 343: invokestatic dev/purxiy/features/place/v.C (IJ)I
      // 346: ldc_w 0.42
      // 349: fload 29
      // 34b: fmul
      // 34c: fload 11
      // 34e: fmul
      // 34f: invokestatic dev/purxiy/x/l.withAlpha (IF)I
      // 352: invokevirtual dev/purxiy/x/p.softCircle (FFFFI)V
      // 355: iload 2
      // 356: sipush 19106
      // 359: ldc2_w 3677692801355166531
      // 35c: lload 4
      // 35e: lxor
      // 35f: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 362: imul
      // 363: sipush 6763
      // 366: ldc2_w 9041252249821111172
      // 369: lload 4
      // 36b: lxor
      // 36c: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 36f: iand
      // 370: i2f
      // 371: ldc_w 7.0
      // 374: fdiv
      // 375: fstore 33
      // 377: sipush 27681
      // 37a: ldc2_w 1353957425511372251
      // 37d: lload 4
      // 37f: lxor
      // 380: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 383: invokestatic dev/purxiy/l/g.tint (I)I
      // 386: sipush 20931
      // 389: ldc2_w 5621102219978188855
      // 38c: lload 4
      // 38e: lxor
      // 38f: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 392: invokestatic dev/purxiy/l/g.tint (I)I
      // 395: fload 33
      // 397: invokestatic dev/purxiy/x/l.lerp (IIF)I
      // 39a: istore 34
      // 39c: aload 0
      // 39d: iload 34
      // 39f: sipush 22305
      // 3a2: ldc2_w 5863729274928213700
      // 3a5: lload 4
      // 3a7: lxor
      // 3a8: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 3ab: invokestatic dev/purxiy/l/g.tint (I)I
      // 3ae: ldc_w 0.35
      // 3b1: invokestatic dev/purxiy/x/l.lerp (IIF)I
      // 3b4: iload 30
      // 3b6: fload 29
      // 3b8: lload 14
      // 3ba: fload 11
      // 3bc: invokevirtual dev/purxiy/features/place/v.l (IIFJF)I
      // 3bf: istore 35
      // 3c1: aload 0
      // 3c2: lload 16
      // 3c4: aload 1
      // 3c5: bipush 1
      // 3c6: bipush 5
      // 3c7: bipush 3
      // 3c8: sipush 6763
      // 3cb: ldc2_w 9041252249821111172
      // 3ce: lload 4
      // 3d0: lxor
      // 3d1: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 3d4: fload 26
      // 3d6: fload 27
      // 3d8: fneg
      // 3d9: iload 34
      // 3db: iload 30
      // 3dd: fload 29
      // 3df: fload 11
      // 3e1: invokevirtual dev/purxiy/features/place/v.I (JLdev/purxiy/x/p;IIIIFFIIFF)V
      // 3e4: aload 0
      // 3e5: lload 16
      // 3e7: aload 1
      // 3e8: bipush 4
      // 3e9: bipush 5
      // 3ea: sipush 30979
      // 3ed: ldc2_w 8537082913070186734
      // 3f0: lload 4
      // 3f2: lxor
      // 3f3: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 3f6: sipush 6763
      // 3f9: ldc2_w 9041252249821111172
      // 3fc: lload 4
      // 3fe: lxor
      // 3ff: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 402: fload 27
      // 404: fload 26
      // 406: iload 34
      // 408: iload 30
      // 40a: fload 29
      // 40c: fload 11
      // 40e: invokevirtual dev/purxiy/features/place/v.I (JLdev/purxiy/x/p;IIIIFFIIFF)V
      // 411: aload 0
      // 412: lload 16
      // 414: aload 1
      // 415: bipush 0
      // 416: bipush 4
      // 417: bipush 2
      // 418: sipush 3909
      // 41b: ldc2_w 2833354769763268285
      // 41e: lload 4
      // 420: lxor
      // 421: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 424: fload 26
      // 426: fneg
      // 427: fload 27
      // 429: iload 34
      // 42b: iload 30
      // 42d: fload 29
      // 42f: fload 11
      // 431: invokevirtual dev/purxiy/features/place/v.I (JLdev/purxiy/x/p;IIIIFFIIFF)V
      // 434: aload 0
      // 435: lload 16
      // 437: aload 1
      // 438: bipush 0
      // 439: bipush 1
      // 43a: bipush 2
      // 43b: bipush 3
      // 43c: fload 27
      // 43e: fneg
      // 43f: fload 26
      // 441: fneg
      // 442: iload 34
      // 444: iload 30
      // 446: fload 29
      // 448: fload 11
      // 44a: invokevirtual dev/purxiy/features/place/v.I (JLdev/purxiy/x/p;IIIIFFIIFF)V
      // 44d: iload 35
      // 44f: bipush -1
      // 450: ldc_w 0.08
      // 453: fload 11
      // 455: fmul
      // 456: invokestatic dev/purxiy/x/l.lerp (IIF)I
      // 459: istore 36
      // 45b: aload 1
      // 45c: aload 0
      // 45d: getfield dev/purxiy/features/place/v.d [F
      // 460: bipush 2
      // 461: faload
      // 462: aload 0
      // 463: getfield dev/purxiy/features/place/v.k [F
      // 466: bipush 2
      // 467: faload
      // 468: aload 0
      // 469: getfield dev/purxiy/features/place/v.d [F
      // 46c: bipush 3
      // 46d: faload
      // 46e: aload 0
      // 46f: getfield dev/purxiy/features/place/v.k [F
      // 472: bipush 3
      // 473: faload
      // 474: aload 0
      // 475: getfield dev/purxiy/features/place/v.d [F
      // 478: sipush 6763
      // 47b: ldc2_w 9041252249821111172
      // 47e: lload 4
      // 480: lxor
      // 481: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 484: faload
      // 485: aload 0
      // 486: getfield dev/purxiy/features/place/v.k [F
      // 489: sipush 6763
      // 48c: ldc2_w 9041252249821111172
      // 48f: lload 4
      // 491: lxor
      // 492: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 495: faload
      // 496: iload 36
      // 498: iload 35
      // 49a: iload 35
      // 49c: invokevirtual dev/purxiy/x/p.triangle (FFFFFFIII)V
      // 49f: aload 1
      // 4a0: aload 0
      // 4a1: getfield dev/purxiy/features/place/v.d [F
      // 4a4: bipush 2
      // 4a5: faload
      // 4a6: aload 0
      // 4a7: getfield dev/purxiy/features/place/v.k [F
      // 4aa: bipush 2
      // 4ab: faload
      // 4ac: aload 0
      // 4ad: getfield dev/purxiy/features/place/v.d [F
      // 4b0: sipush 6763
      // 4b3: ldc2_w 9041252249821111172
      // 4b6: lload 4
      // 4b8: lxor
      // 4b9: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 4bc: faload
      // 4bd: aload 0
      // 4be: getfield dev/purxiy/features/place/v.k [F
      // 4c1: sipush 6763
      // 4c4: ldc2_w 9041252249821111172
      // 4c7: lload 4
      // 4c9: lxor
      // 4ca: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 4cd: faload
      // 4ce: aload 0
      // 4cf: getfield dev/purxiy/features/place/v.d [F
      // 4d2: sipush 3909
      // 4d5: ldc2_w 2833354769763268285
      // 4d8: lload 4
      // 4da: lxor
      // 4db: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 4de: faload
      // 4df: aload 0
      // 4e0: getfield dev/purxiy/features/place/v.k [F
      // 4e3: sipush 3909
      // 4e6: ldc2_w 2833354769763268285
      // 4e9: lload 4
      // 4eb: lxor
      // 4ec: invokestatic dev/purxiy/features/place/v.a (IJ)I
      // 4ef: faload
      // 4f0: iload 36
      // 4f2: iload 35
      // 4f4: iload 35
      // 4f6: invokevirtual dev/purxiy/x/p.triangle (FFFFFFIII)V
      // 4f9: return
   }

   private void I(long var1, GfxAlphaDepth var3, int var4, int var5, int var6, int var7, float var8, float var9, int var10, int var11, float var12, float var13) {
      long var14 = var1 ^ 10160854219951L;
      boolean var16 = false;
      float var10000 = var8 + var9;
      if (var1 >= 0L) {
         if (var10000 <= 0.02F) {
            return;
         }

         var10000 = 0.5F + 0.22F * var8;
      }

      float var17 = var10000 - 0.04F * var9;
      int var18 = GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(a(24901, 5344298638445745776L ^ var1)), var10, Math.clamp(var17, 0.0F, 1.0F) * 1.25F);
      int var19 = this.l(var18, var11, var12, var14, var13);
      int var20 = this.l(GfxHelper_L.lerp(var18, -1, 0.06F), var11, var12, var14, var13);
      var3.triangle(this.d[var4], this.k[var4], this.d[var5], this.k[var5], this.d[var7], this.k[var7], var19, var19, var20);
      var3.triangle(this.d[var4], this.k[var4], this.d[var7], this.k[var7], this.d[var6], this.k[var6], var19, var20, var20);
   }

   private int l(int var1, int var2, float var3, long var4, float var6) {
      int var7 = GfxHelper_L.lerp(var1, var2, Math.clamp(var3 * 0.8F, 0.0F, 1.0F));
      return GfxHelper_L.lerp(dev.purxiy.ui.theme.ThemeUniforms.tint(a(26112, 6153537941982883230L ^ var4)), var7, var6);
   }

   private static int C(int var0, long var1) {
      float var3 = (float)(var0 >> a(6788, 7699603199438922081L ^ var1) & a(15724, 2102941490239145630L ^ var1)) / 255.0F;
      float var4 = (float)(var0 >> a(9249, 919281754112991185L ^ var1) & a(21441, 8293421048282736701L ^ var1)) / 255.0F;
      float var5 = (float)(var0 & a(21441, 8293421048282736701L ^ var1)) / 255.0F;
      float var6 = 0.299F * var3 + 0.587F * var4 + 0.114F * var5;
      return GfxHelper_L.argb(1.0F, l(var6 + (var3 - var6) * 1.45F), l(var6 + (var4 - var6) * 1.45F), l(var6 + (var5 - var6) * 1.45F));
   }

   private static float l(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.R && var3 == 0 && !(var1 < this.u) && !(var1 >= this.u + this.z) && !(var2 < this.w + 51.0F) && !(var2 >= this.w + 214.0F - 8.0F)) {
         this.W = 0.0F;
         dev.purxiy.loader.fabric.FabricListener_W.play("CLICK");
         return true;
      } else {
         return false;
      }
   }
   static {
      String[] var13 = new String[4];
      int var11 = 0;
      String var10 = "?¬äÍ\u0089Öü&\u009dA\u001cUT5ø×\u001d\f{Â'*ÙGRöã\u00ad#\u0003,=6\u0091Ñov\u0090$d¡µJeI$ó«4[\u000e@/ú[\u0016´!uÒ";
      int var12 = "?¬äÍ\u0089Öü&\u009dA\u001cUT5ø×\u001d\f{Â'*ÙGRöã\u00ad#\u0003,=6\u0091Ñov\u0090$d¡µJeI$ó«4[\u000e@/ú[\u0016´!uÒ".length();
      char var9 = 20;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var35;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var14 = 0;
               var35 = var22;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var22;
                  var10004 = var14;
               } else {
                  var35 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var45 = var22;
                  var10004 = var14;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var14 % 7) {
                     case 0 -> 91;
                     case 1 -> 118;
                     case 2 -> 10;
                     case 3 -> 16;
                     case 4 -> 127;
                     case 5 -> 102;
                     default -> 84;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var45 = var35;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var45 = var35;
                     var10004 = var14;
                  }
               }
            }

            String var52 = new String(var35).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     c = new String[4];
                     long var0 = 129653476593363L;
                     long[] var6 = new long[26];
                     int var3 = 0;
                     String var4 = "e0\u000f)*©]\u0012¯\u0013¨ÓÖ,\n\u0080:¶8Sz{¾y½híÎaô¾ê'!k+ÝØ\u0099\u0080¡Ç°ÛR`ýzjê$\u0088â\u009d\u00008ìYî±àHÇ\u0000úýL½\rk\u0098\u008a\nPs]E(\u008d\u0080¯¿@c£Y÷#4ñVó°¯»Ú\u0093\u0015\u0011\u0007 ûn\u009cmÆ l2\u009dB¢\u0088)O\u0097-\u0004O`³V\u001dµ7ãí³Õ§f\u009càVÏZoyú3Î\u0006×\u0006\u008dç×ÊÛY¶ ¯$\u008f\u009f®þ¾\u0090Ý={£;©G\u000eú\u00192\u008c\u0007W«A\u0012j\u001e\u001bÇý\u0085¥åL\u008eÞ\u009aãóY";
                     int var5 = "e0\u000f)*©]\u0012¯\u0013¨ÓÖ,\n\u0080:¶8Sz{¾y½híÎaô¾ê'!k+ÝØ\u0099\u0080¡Ç°ÛR`ýzjê$\u0088â\u009d\u00008ìYî±àHÇ\u0000úýL½\rk\u0098\u008a\nPs]E(\u008d\u0080¯¿@c£Y÷#4ñVó°¯»Ú\u0093\u0015\u0011\u0007 ûn\u009cmÆ l2\u009dB¢\u0088)O\u0097-\u0004O`³V\u001dµ7ãí³Õ§f\u009càVÏZoyú3Î\u0006×\u0006\u008dç×ÊÛY¶ ¯$\u008f\u009f®þ¾\u0090Ý={£;©G\u000eú\u00192\u008c\u0007W«A\u0012j\u001e\u001bÇý\u0085¥åL\u008eÞ\u009aãóY"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var29 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var56 = var41 ^ var0;
                           switch (var53) {
                              case 0:
                                 var19[var29] = var56;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[26];
                                    short var20 = 11925;
                                    K = 3;
                                    G = new int[][]{{0, 0, -1}, {1, 0, -1}, {-1, 0, 0}, {0, 0, 0}, {0, 1, -1}, {1, 0, 0}, {0, 1, 0}};
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var56;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u008d±yj\u0080gÁ\u009b;\u00adR+\u00ad\u009d¿A";
                                 var5 = "\u008d±yj\u0080gÁ\u009b;\u00adR+\u00ad\u009d¿A".length();
                                 var2 = 0;
                           }

                           int var31 = var2;
                           var2 += 8;
                           var7 = var4.substring(var31, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var29 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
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

                  var10 = "(@êóL\u0010xrp\u0095\u0084ãã\u0095È\u009eÓd\u000f2±\u0081ý\u008b\u000f\u0002âÚÞ\u000fíRçed\u0099Û\u001aºÿ\u001bkTÁ\u0005*îF\u0085Ý";
                  var12 = "(@êóL\u0010xrp\u0095\u0084ãã\u0095È\u009eÓd\u000f2±\u0081ý\u008b\u000f\u0002âÚÞ\u000fíRçed\u0099Û\u001aºÿ\u001bkTÁ\u0005*îF\u0085Ý"
                     .length();
                  var9 = ',';
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -23206) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 66;
            case 1 -> 2;
            case 2 -> 39;
            case 3 -> 138;
            case 4 -> 26;
            case 5 -> 129;
            case 6 -> 146;
            case 7 -> 96;
            case 8 -> 17;
            case 9 -> 76;
            case 10 -> 31;
            case 11 -> 158;
            case 12 -> 187;
            case 13 -> 122;
            case 14 -> 61;
            case 15 -> 163;
            case 16 -> 189;
            case 17 -> 203;
            case 18 -> 238;
            case 19 -> 231;
            case 20 -> 7;
            case 21 -> 34;
            case 22 -> 201;
            case 23 -> 30;
            case 24 -> 58;
            case 25 -> 155;
            case 26 -> 4;
            case 27 -> 84;
            case 28 -> 242;
            case 29 -> 113;
            case 30 -> 25;
            case 31 -> 202;
            case 32 -> 131;
            case 33 -> 207;
            case 34 -> 214;
            case 35 -> 198;
            case 36 -> 147;
            case 37 -> 121;
            case 38 -> 204;
            case 39 -> 117;
            case 40 -> 221;
            case 41 -> 86;
            case 42 -> 171;
            case 43 -> 195;
            case 44 -> 225;
            case 45 -> 228;
            case 46 -> 185;
            case 47 -> 15;
            case 48 -> 116;
            case 49 -> 109;
            case 50 -> 3;
            case 51 -> 230;
            case 52 -> 159;
            case 53 -> 51;
            case 54 -> 166;
            case 55 -> 183;
            case 56 -> 93;
            case 57 -> 5;
            case 58 -> 134;
            case 59 -> 11;
            case 60 -> 19;
            case 61 -> 74;
            case 62 -> 190;
            case 63 -> 119;
            case 64 -> 191;
            case 65 -> 72;
            case 66 -> 252;
            case 67 -> 16;
            case 68 -> 125;
            case 69 -> 243;
            case 70 -> 239;
            case 71 -> 54;
            case 72 -> 180;
            case 73 -> 200;
            case 74 -> 193;
            case 75 -> 216;
            case 76 -> 103;
            case 77 -> 64;
            case 78 -> 60;
            case 79 -> 251;
            case 80 -> 156;
            case 81 -> 69;
            case 82 -> 27;
            case 83 -> 6;
            case 84 -> 81;
            case 85 -> 115;
            case 86 -> 8;
            case 87 -> 196;
            case 88 -> 24;
            case 89 -> 154;
            case 90 -> 229;
            case 91 -> 139;
            case 92 -> 169;
            case 93 -> 50;
            case 94 -> 118;
            case 95 -> 182;
            case 96 -> 235;
            case 97 -> 254;
            case 98 -> 150;
            case 99 -> 136;
            case 100 -> 217;
            case 101 -> 112;
            case 102 -> 20;
            case 103 -> 68;
            case 104 -> 215;
            case 105 -> 142;
            case 106 -> 41;
            case 107 -> 70;
            case 108 -> 253;
            case 109 -> 165;
            case 110 -> 23;
            case 111 -> 172;
            case 112 -> 89;
            case 113 -> 127;
            case 114 -> 79;
            case 115 -> 42;
            case 116 -> 108;
            case 117 -> 157;
            case 118 -> 179;
            case 119 -> 52;
            case 120 -> 101;
            case 121 -> 59;
            case 122 -> 104;
            case 123 -> 92;
            case 124 -> 98;
            case 125 -> 151;
            case 126 -> 208;
            case 127 -> 249;
            case 128 -> 75;
            case 129 -> 148;
            case 130 -> 132;
            case 131 -> 44;
            case 132 -> 192;
            case 133 -> 232;
            case 134 -> 184;
            case 135 -> 213;
            case 136 -> 246;
            case 137 -> 212;
            case 138 -> 33;
            case 139 -> 149;
            case 140 -> 227;
            case 141 -> 49;
            case 142 -> 153;
            case 143 -> 233;
            case 144 -> 162;
            case 145 -> 12;
            case 146 -> 197;
            case 147 -> 87;
            case 148 -> 237;
            case 149 -> 174;
            case 150 -> 18;
            case 151 -> 114;
            case 152 -> 56;
            case 153 -> 80;
            case 154 -> 167;
            case 155 -> 82;
            case 156 -> 164;
            case 157 -> 194;
            case 158 -> 241;
            case 159 -> 143;
            case 160 -> 63;
            case 161 -> 53;
            case 162 -> 43;
            case 163 -> 126;
            case 164 -> 67;
            case 165 -> 186;
            case 166 -> 152;
            case 167 -> 173;
            case 168 -> 199;
            case 169 -> 83;
            case 170 -> 46;
            case 171 -> 245;
            case 172 -> 244;
            case 173 -> 22;
            case 174 -> 107;
            case 175 -> 100;
            case 176 -> 181;
            case 177 -> 145;
            case 178 -> 21;
            case 179 -> 88;
            case 180 -> 211;
            case 181 -> 40;
            case 182 -> 168;
            case 183 -> 161;
            case 184 -> 130;
            case 185 -> 255;
            case 186 -> 1;
            case 187 -> 226;
            case 188 -> 28;
            case 189 -> 218;
            case 190 -> 57;
            case 191 -> 141;
            case 192 -> 234;
            case 193 -> 206;
            case 194 -> 55;
            case 195 -> 220;
            case 196 -> 29;
            case 197 -> 210;
            case 198 -> 133;
            case 199 -> 124;
            case 200 -> 250;
            case 201 -> 128;
            case 202 -> 91;
            case 203 -> 73;
            case 204 -> 177;
            case 205 -> 0;
            case 206 -> 36;
            case 207 -> 224;
            case 208 -> 137;
            case 209 -> 248;
            case 210 -> 45;
            case 211 -> 102;
            case 212 -> 35;
            case 213 -> 99;
            case 214 -> 62;
            case 215 -> 37;
            case 216 -> 9;
            case 217 -> 38;
            case 218 -> 188;
            case 219 -> 175;
            case 220 -> 176;
            case 221 -> 90;
            case 222 -> 111;
            case 223 -> 209;
            case 224 -> 94;
            case 225 -> 78;
            case 226 -> 14;
            case 227 -> 97;
            case 228 -> 32;
            case 229 -> 85;
            case 230 -> 47;
            case 231 -> 135;
            case 232 -> 123;
            case 233 -> 178;
            case 234 -> 10;
            case 235 -> 140;
            case 236 -> 13;
            case 237 -> 160;
            case 238 -> 48;
            case 239 -> 120;
            case 240 -> 170;
            case 241 -> 77;
            case 242 -> 219;
            case 243 -> 95;
            case 244 -> 106;
            case 245 -> 105;
            case 246 -> 223;
            case 247 -> 236;
            case 248 -> 205;
            case 249 -> 71;
            case 250 -> 110;
            case 251 -> 247;
            case 252 -> 144;
            case 253 -> 222;
            case 254 -> 65;
            default -> 240;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10948;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }
}
