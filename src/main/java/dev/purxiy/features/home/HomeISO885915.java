package dev.purxiy.features.home;

import java.util.ArrayList;
import java.util.List;
import java.util.SplittableRandom;

final class HomeISO885915 {
   static final int w;
   static final int c;
   static final int L;
   static final int M;
   static final byte C = 0;
   static final byte Q = 1;
   static final byte S;
   static final byte e;
   static final byte N;
   static final byte I;
   static final byte J = 0;
   static final byte Y = 1;
   static final byte B;
   static final byte D;
   static final byte K;
   static final byte u;
   static final byte d;
   static final byte n;
   static final byte o;
   static final byte X;
   static final byte i;
   static final byte U;
   static final byte R;
   static final byte z;
   static final byte v;
   static final byte A;
   static final byte k;
   static final byte b;
   final long l;
   final HomeHelper_R F;
   final int[] m;
   final byte[] g;
   final byte[] W;
   final byte[] H;
   final List<int[]> O;
   final float x;
   final float y;
   final float E;
   final float j;
   final float s;
   private static final long[] a;
   private static final Integer[] f;
   private static final long[] h;
   private static final Long[] p;

   HomeISO885915(long var1) {
      super();

      long var3 = 89140285079685L;
      long var5 = var3 ^ 82734047882308L;
      long var10001 = var3 ^ 24772104473249L;
      int var7 = (int)((var3 ^ 24772104473249L) >>> 48);
      int var8 = (int)((var3 ^ 24772104473249L) << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      long var10 = var3 ^ 28312106581829L;

      this.m = new int[16384];
      this.g = new byte[16384];
      this.W = new byte[16384];
      this.H = new byte[16384];
      this.O = new ArrayList<>();
      this.l = var1;
      this.F = new HomeHelper_R(var1);
      float var12 = HomeHelper_R.unit(var1 * 7L + 1L) * (float) (Math.PI * 2);
      this.j = (float)Math.cos((double)var12) * 21.0F;
      this.s = (float)Math.sin((double)var12) * 21.0F;
      this.G(var10);
      this.R((char)var7, (char)var8, var9);
      this.J(var5);
      this.x = 0.5F;
      this.E = 0.5F;
      this.y = (float)(this.heightAt(0, 0) + 1) + 6.2F;
   }

   static int index(int var0, int var1) {
      return var0 + 64 + (var1 + 64) * 128;
   }

   static boolean inside(int var0, int var1) {
      return var0 >= -64 && var1 >= -64 && var0 < 64 && var1 < 64;
   }

   int heightAt(int var1, int var2) {
      long var3 = 10243914569362L;
      long var5 = var3 ^ 5123615783L;
      return this.m[index(y(var1, var5), y(var2, var5))];
   }

   boolean water(int var1, int var2) {
      return inside(var1, var2) && this.m[index(var1, var2)] < 63;
   }

   boolean solid(int var1, int var2, int var3) {
      return var2 <= this.heightAt(var1, var3);
   }

   int plantHeight(int var1, int var2) {
      if (!inside(var1, var2)) {
         return 0;
      } else {
         return switch (this.W[index(var1, var2)]) {
            case 0, 15 -> 0;
            default -> 1;
            case 2, 11, 12, 13 -> 2;
            case 14 -> this.caneHeight(var1, var2);
         };
      }
   }

   int caneHeight(int var1, int var2) {
      SplittableRandom var3 = new SplittableRandom(this.l ^ (long)var1 * 73428767L + (long)var2 * 912931L);
      var3.nextFloat();
      var3.nextFloat();
      return 1 + var3.nextInt(3);
   }

   private static int y(int var0, long var1) {
      short var10000 = 26535;
      long var10001 = 3908584553257446283L ^ var1;
      short var3 = 29918;
      long var10002 = 6216734091874416854L ^ var1;
      return Math.max(-64, Math.min(63, var0));
   }

   private void G(long var1) {
      HomeHelper_R var4 = this.F;
      float var5 = 10.5F + HomeHelper_R.unit(this.l * b(19629, 2018821567632353151L ^ var1) + b(31919, 8569176610493699964L ^ var1)) * 3.5F;
      short var10001 = 26535;
      long var10002 = 3908655037117869822L ^ var1;
      int var6 = -64;
      boolean var3 = false;

      short var20;
      label55:
      do {
         var10001 = 2704;
         var10002 = 6123826597696422848L ^ var1;
         if (var6 >= 64) {
            break;
         }

         var20 = 26535;
         long var24 = 3908655037117869822L ^ var1;
         int var7 = -64;

         while (true) {
            var10001 = 2704;
            var10002 = 6123826597696422848L ^ var1;
            if (var7 < 64) {
               float var8 = (float)Math.sqrt((double)(var7 * var7 + var6 * var6));
               var20 = ((var3) ? (short)1 : (short)0);
               float var9 = var4.fbm((float)var7 * 0.03F, (float)var6 * 0.03F, 4) * 3.0F;
               float var10 = Math.max(0.0F, var4.fbm((float)var7 * 0.016F + 40.0F, (float)var6 * 0.016F - 20.0F, 3) * 0.5F + 0.55F);
               float var11 = (float)Math.pow((double)var10, 1.6) * 21.0F * smooth(24.0F, 58.0F, var8);
               float var12 = 2.6F * (1.0F - smooth(3.0F, 15.0F, var8));
               float var13 = (float)var7 - this.j;
               float var14 = (float)var6 - this.s;
               float var15 = 1.0F + 0.28F * var4.noise((float)var7 * 0.09F + 7.0F, (float)var6 * 0.09F - 3.0F);
               if (var1 <= 0L) {
                  continue label55;
               }

               float var16 = (float)Math.sqrt((double)(var13 * var13 + var14 * var14)) / (var5 * var15);
               if (var3) {
                  break;
               }

               float var17 = (1.0F - smooth(0.7F, 1.15F, var16)) * 7.5F;
               boolean var21 = var3;
               float var18 = 64.0F + var9 + var11 + var12 - var17;
               float var19 = var8 - 57.0F;
               if (var1 > 0L) {
                  if (!var3) {
                     label42: {
                        float var22 = var19;
                        if (var1 >= 0L) {
                           if (!(var19 > 0.0F)) {
                              break label42;
                           }

                           var22 = Math.max(var18, 64.0F + var19 * 0.6F);
                        }

                        var18 = var22;
                     }

                     this.m[index(var7, var6)] = Math.round(var18);
                     var7++;
                  }

                  var21 = var3;
               }

               if (!var21) {
                  continue;
               }
            }

            if (var1 > 1L) {
               var6++;
            }
            break;
         }

         var20 = ((var3) ? (short)1 : (short)0);
      } while ((var20 == 0));
   }

   private void R(char param1, char param2, int param3) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 16
      // 00c: lushr
      // 00d: lor
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 32
      // 012: lshl
      // 013: bipush 32
      // 015: lushr
      // 016: lor
      // 017: lstore 4
      // 019: lload 4
      // 01b: dup2
      // 01c: ldc2_w 75517786677907
      // 01f: lxor
      // 020: lstore 6
      // 022: dup2
      // 023: ldc2_w 28480505298660
      // 026: lxor
      // 027: lstore 8
      // 029: pop2
      // 02a: aload 0
      // 02b: lload 8
      // 02d: invokevirtual dev/purxiy/features/home/y.z (J)V
      // 030: bipush 0
      // 031: aload 0
      // 032: getfield dev/purxiy/features/home/y.F Ldev/purxiy/features/home/r;
      // 035: astore 11
      // 037: istore 10
      // 039: sipush 26535
      // 03c: ldc2_w 3908660707155073818
      // 03f: lload 4
      // 041: lxor
      // 042: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 045: istore 12
      // 047: iload 12
      // 049: sipush 2704
      // 04c: ldc2_w 6123836526166685220
      // 04f: lload 4
      // 051: lxor
      // 052: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 055: if_icmpge 225
      // 058: iload 10
      // 05a: iload 1
      // 05b: iflt 239
      // 05e: ifne 237
      // 061: sipush 26535
      // 064: ldc2_w 3908660707155073818
      // 067: lload 4
      // 069: lxor
      // 06a: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 06d: istore 13
      // 06f: iload 13
      // 071: sipush 2704
      // 074: ldc2_w 6123836526166685220
      // 077: lload 4
      // 079: lxor
      // 07a: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 07d: if_icmpge 219
      // 080: iload 13
      // 082: iload 12
      // 084: invokestatic dev/purxiy/features/home/y.index (II)I
      // 087: istore 14
      // 089: aload 0
      // 08a: getfield dev/purxiy/features/home/y.m [I
      // 08d: iload 14
      // 08f: iaload
      // 090: iload 10
      // 092: ifne 049
      // 095: istore 15
      // 097: iload 1
      // 098: iload 15
      // 09a: aload 0
      // 09b: iload 13
      // 09d: bipush 1
      // 09e: iadd
      // 09f: iload 12
      // 0a1: invokevirtual dev/purxiy/features/home/y.heightAt (II)I
      // 0a4: isub
      // 0a5: invokestatic java/lang/Math.abs (I)I
      // 0a8: iload 15
      // 0aa: aload 0
      // 0ab: iload 13
      // 0ad: bipush 1
      // 0ae: isub
      // 0af: iload 12
      // 0b1: invokevirtual dev/purxiy/features/home/y.heightAt (II)I
      // 0b4: isub
      // 0b5: invokestatic java/lang/Math.abs (I)I
      // 0b8: invokestatic java/lang/Math.max (II)I
      // 0bb: iload 15
      // 0bd: aload 0
      // 0be: iload 13
      // 0c0: iload 12
      // 0c2: bipush 1
      // 0c3: iadd
      // 0c4: invokevirtual dev/purxiy/features/home/y.heightAt (II)I
      // 0c7: isub
      // 0c8: invokestatic java/lang/Math.abs (I)I
      // 0cb: iload 15
      // 0cd: aload 0
      // 0ce: iload 13
      // 0d0: iload 12
      // 0d2: bipush 1
      // 0d3: isub
      // 0d4: invokevirtual dev/purxiy/features/home/y.heightAt (II)I
      // 0d7: isub
      // 0d8: invokestatic java/lang/Math.abs (I)I
      // 0db: invokestatic java/lang/Math.max (II)I
      // 0de: invokestatic java/lang/Math.max (II)I
      // 0e1: istore 16
      // 0e3: iflt 237
      // 0e6: iload 15
      // 0e8: iload 10
      // 0ea: iload 2
      // 0eb: iflt 16b
      // 0ee: ifne 169
      // 0f1: sipush 1275
      // 0f4: ldc2_w 8442315278663596139
      // 0f7: lload 4
      // 0f9: lxor
      // 0fa: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 0fd: if_icmpge 167
      // 100: aload 11
      // 102: iload 13
      // 104: i2f
      // 105: ldc_w 0.2
      // 108: fmul
      // 109: ldc_w 50.0
      // 10c: fadd
      // 10d: iload 12
      // 10f: i2f
      // 110: ldc_w 0.2
      // 113: fmul
      // 114: invokevirtual dev/purxiy/features/home/r.noise (FF)F
      // 117: fstore 18
      // 119: iload 15
      // 11b: iload 10
      // 11d: iload 3
      // 11e: ifle 130
      // 121: ifne 142
      // 124: sipush 24419
      // 127: ldc2_w 6258584238741578715
      // 12a: lload 4
      // 12c: lxor
      // 12d: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 130: if_icmplt 137
      // 133: bipush 1
      // 134: goto 15c
      // 137: fload 18
      // 139: ldc_w 0.35
      // 13c: iload 10
      // 13e: ifne 14e
      // 141: fcmpl
      // 142: ifle 149
      // 145: bipush 3
      // 146: goto 15c
      // 149: fload 18
      // 14b: ldc_w -0.2
      // 14e: fcmpg
      // 14f: iload 10
      // 151: ifne 158
      // 154: ifge 15b
      // 157: bipush 2
      // 158: goto 15c
      // 15b: bipush 1
      // 15c: istore 17
      // 15e: iload 1
      // 15f: iflt 211
      // 162: iload 10
      // 164: ifeq 208
      // 167: iload 15
      // 169: iload 10
      // 16b: iload 2
      // 16c: ifle 182
      // 16f: ifne 1a7
      // 172: sipush 2704
      // 175: iload 2
      // 176: ifle 18e
      // 179: ldc2_w 6123836526166685220
      // 17c: lload 4
      // 17e: lxor
      // 17f: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 182: if_icmpgt 1a5
      // 185: aload 0
      // 186: getfield dev/purxiy/features/home/y.H [B
      // 189: iload 14
      // 18b: baload
      // 18c: iload 10
      // 18e: iload 3
      // 18f: ifle 1a9
      // 192: ifne 1a7
      // 195: bipush 2
      // 196: if_icmpgt 1a5
      // 199: bipush 1
      // 19a: istore 17
      // 19c: iload 2
      // 19d: iflt 211
      // 1a0: iload 10
      // 1a2: ifeq 208
      // 1a5: iload 16
      // 1a7: iload 10
      // 1a9: iload 3
      // 1aa: ifle 1b1
      // 1ad: ifne 1fa
      // 1b0: bipush 3
      // 1b1: iload 1
      // 1b2: iflt 1bc
      // 1b5: if_icmpge 1f9
      // 1b8: iload 15
      // 1ba: iload 10
      // 1bc: iload 3
      // 1bd: iflt 1d3
      // 1c0: ifne 206
      // 1c3: sipush 13589
      // 1c6: iload 1
      // 1c7: iflt 1f3
      // 1ca: ldc2_w 3479184852909197753
      // 1cd: lload 4
      // 1cf: lxor
      // 1d0: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 1d3: if_icmplt 205
      // 1d6: aload 11
      // 1d8: iload 13
      // 1da: i2f
      // 1db: ldc_w 0.15
      // 1de: fmul
      // 1df: iload 12
      // 1e1: i2f
      // 1e2: ldc_w 0.15
      // 1e5: fmul
      // 1e6: ldc_w 90.0
      // 1e9: fadd
      // 1ea: invokevirtual dev/purxiy/features/home/r.noise (FF)F
      // 1ed: ldc_w -0.2
      // 1f0: fcmpl
      // 1f1: iload 10
      // 1f3: ifne 206
      // 1f6: ifle 205
      // 1f9: bipush 4
      // 1fa: istore 17
      // 1fc: iload 1
      // 1fd: iflt 211
      // 200: iload 10
      // 202: ifeq 208
      // 205: bipush 0
      // 206: istore 17
      // 208: aload 0
      // 209: getfield dev/purxiy/features/home/y.g [B
      // 20c: iload 14
      // 20e: iload 17
      // 210: bastore
      // 211: iload 10
      // 213: iinc 13 1
      // 216: ifeq 06f
      // 219: iinc 12 1
      // 21c: iload 3
      // 21d: ifle 225
      // 220: iload 10
      // 222: ifeq 047
      // 225: sipush 26535
      // 228: ldc2_w 3908660707155073818
      // 22b: iload 1
      // 22c: iflt 255
      // 22f: lload 4
      // 231: lxor
      // 232: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 235: istore 12
      // 237: iload 12
      // 239: iload 2
      // 23a: ifle 258
      // 23d: sipush 2704
      // 240: ldc2_w 6123836526166685220
      // 243: lload 4
      // 245: lxor
      // 246: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 249: if_icmpge 29e
      // 24c: sipush 26535
      // 24f: ldc2_w 3908660707155073818
      // 252: lload 4
      // 254: lxor
      // 255: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 258: istore 13
      // 25a: iload 13
      // 25c: sipush 2704
      // 25f: ldc2_w 6123836526166685220
      // 262: lload 4
      // 264: lxor
      // 265: invokestatic dev/purxiy/features/home/y.a (IJ)I
      // 268: if_icmpge 292
      // 26b: aload 0
      // 26c: getfield dev/purxiy/features/home/y.W [B
      // 26f: iload 13
      // 271: iload 12
      // 273: invokestatic dev/purxiy/features/home/y.index (II)I
      // 276: aload 0
      // 277: iload 13
      // 279: lload 6
      // 27b: iload 12
      // 27d: invokevirtual dev/purxiy/features/home/y.I (IJI)B
      // 280: bastore
      // 281: iload 10
      // 283: iload 3
      // 284: iflt 29b
      // 287: ifne 299
      // 28a: iinc 13 1
      // 28d: iload 10
      // 28f: ifeq 25a
      // 292: iload 3
      // 293: iflt 281
      // 296: iinc 12 1
      // 299: iload 10
      // 29b: ifeq 237
      // 29e: iload 2
      // 29f: iflt 24c
      // 2a2: return
   }
   private void z(long var1) {
      byte var11 = 0;
      int[] var4 = new int[a(8609, 7913670278505702396L ^ var1)];
      int var5 = a(26535, 3908636101864580606L ^ var1);
      byte var3 = 0;

      label275: {
         int var10000;
         label274: {
            while (true) {
               if (var5 < a(2704, 6123810305964017856L ^ var1)) {
                  var10000 = var3;
                  if (var1 < 0L) {
                     break;
                  }

                  if (var3 != 0) {
                     var10000 = var5;
                     break;
                  }

                  int var6 = a(26535, 3908636101864580606L ^ var1);

                  label281: {
                     while (var6 < a(2704, 6123810305964017856L ^ var1)) {
                        var11 = var3;
                        if (var1 < 0L) {
                           break label281;
                        }

                        if (var3 != 0) {
                           var11 = var3;
                           break label281;
                        }

                        int var10001;
                        int var10002;
                        label283: {
                           var10001 = var6;
                           var10002 = var5;
                           if (var1 > 1L) {
                              if (var3 != 0) {
                                 break label283;
                              }

                              var10001 = index(var6, var5);
                              var10002 = this.m[index(var6, var5)];
                           }

                           if (var1 > 0L) {
                              if (var10002 < a(29918, 6216675689318774435L ^ var1)) {
                                 var10002 = 0;
                                 break label283;
                              }

                              var10002 = 2705;
                           }

                           var10002 = a(var10002, 1882361168761751766L ^ var1);
                        }

                        var4[var10001] = var10002;
                        var6++;
                        if (var3 != 0) {
                           break;
                        }
                     }

                     if (var1 > 1L) {
                        var5++;
                     }

                     var11 = var3;
                  }

                  if (var11 == 0) {
                     continue;
                  }
               }

               if (var1 < 1L) {
                  var10000 = a(26535, 3908636101864580606L ^ var1);
                  break label274;
               }

               var5 = a(26535, 3908636101864580606L ^ var1);
               var10000 = var5;
               break;
            }

            label241:
            for (; var1 >= 1L; var10000 = var5) {
               int var8;
               if (var10000 < a(2704, 6123810305964017856L ^ var1)) {
                  var10000 = var3;
                  if (var1 > 0L) {
                     if (var3 != 0) {
                        break label275;
                     }

                     var10000 = a(26535, 3908636101864580606L ^ var1);
                  }

                  var8 = var10000;
               } else {
                  if (var1 >= 0L) {
                     var10000 = a(29918, 6216675689318774435L ^ var1);
                     break;
                  }

                  var10000 = var3;
                  if (var1 > 0L) {
                     if (var3 != 0) {
                        break label275;
                     }

                     var10000 = a(26535, 3908636101864580606L ^ var1);
                  }

                  var8 = var10000;
               }

               while (true) {
                  while (true) {
                     if (var8 < a(2704, 6123810305964017856L ^ var1)) {
                        if (var1 > 1L) {
                           int var7 = index(var8, var5);
                           if (var3 == 0) {
                              var10000 = var8;
                              if (var1 >= 0L) {
                                 if (var3 == 0) {
                                    if (var8 > a(26535, 3908636101864580606L ^ var1)) {
                                       var4[var7] = Math.min(var4[var7], var4[var7 - 1] + 1);
                                    }

                                    var10000 = var5;
                                 }

                                 if (var10000 > a(26535, 3908636101864580606L ^ var1)) {
                                    var4[var7] = Math.min(var4[var7], var4[var7 - a(19440, 7571541920018680197L ^ var1)] + 1);
                                 }
                              } else if (var8 > var3) {
                                 var4[var7] = Math.min(var4[var7], var4[var7 - a(19440, 7571541920018680197L ^ var1)] + 1);
                              }

                              var8++;
                              if (var3 == 0) {
                                 continue;
                              }

                              if (var1 > 0L) {
                                 var5++;
                              }

                              if (var3 == 0) {
                                 continue label241;
                              }
                              break;
                           }

                           if (var3 == 0) {
                              continue label241;
                           }
                           break;
                        }

                        if (var8 == 0) {
                           continue label241;
                        }
                        break;
                     }

                     if (var1 > 0L) {
                        var5++;
                     }

                     if (var3 == 0) {
                        continue label241;
                     }
                     break;
                  }

                  if (var1 >= 0L) {
                     var10000 = a(29918, 6216675689318774435L ^ var1);
                     break label241;
                  }

                  var10000 = var3;
                  if (var1 > 0L) {
                     if (var3 != 0) {
                        break label275;
                     }

                     var10000 = a(26535, 3908636101864580606L ^ var1);
                  }

                  var8 = var10000;
               }
            }
         }

         var5 = var10000;
      }

      label158:
      while (true) {
         int var16 = var5;

         label155:
         while (true) {
            if (var16 < a(26535, 3908636101864580606L ^ var1) && var1 >= 0L) {
               var5 = 0;
               var16 = var5;
               break;
            }

            do {
               var16 = var3;
               if (var1 < 0L) {
                  break label155;
               }

               if (var3 != 0) {
                  var16 = var5;
                  break label155;
               }

               int var9 = a(29918, 6216675689318774435L ^ var1);

               while (var9 >= a(26535, 3908636101864580606L ^ var1)) {
                  var16 = var9;
                  if (var3 != 0) {
                     continue label155;
                  }

                  int var10 = index(var9, var5);
                  if (var1 <= 0L) {
                     var16 = var5;
                     break label155;
                  }

                  var16 = var9;
                  int var19 = var3;
                  if (var1 > 1L) {
                     if (var3 == 0) {
                        if (var9 < a(29918, 6216675689318774435L ^ var1)) {
                           var4[var10] = Math.min(var4[var10], var4[var10 + 1] + 1);
                        }

                        var16 = var5;
                     }

                     var19 = a(29918, 6216675689318774435L ^ var1);
                  }

                  if (var16 < var19) {
                     var4[var10] = Math.min(var4[var10], var4[var10 + a(6405, 4118678046467726150L ^ var1)] + 1);
                  }

                  var9--;
                  if (var3 != 0) {
                     break;
                  }
               }

               var5--;
               if (var1 <= 0L) {
                  var5 = 0;
                  var16 = var5;
                  break label155;
               }

               if (var3 == 0) {
                  continue label158;
               }
            } while (var1 < 0L);

            var5 = 0;
            var16 = var5;
            break;
         }

         while (true) {
            label122: {
               if (var1 >= 0L) {
                  if (var16 < var4.length) {
                     this.H[var5] = (byte)Math.min(a(12069, 7983417259698302305L ^ var1), var4[var5]);
                     var5++;
                     if (var3 == 0) {
                        break label122;
                     }
                  }
               } else if (var16 == 0) {
                  break label122;
               }

               do {
                  if (var1 > 1L) {
                     return;
                  }

                  var5++;
               } while (var3 != 0);
            }

            var16 = var5;
         }
      }
   }

   private byte I(int var1, long var2, int var4) {
      byte[] var17 = null;
      HomeISO885915 var18 = null;
      float var19 = 0.0F;
      float var39 = 0.0F;
      byte var43 = 0;
      byte[] var25 = null;
      byte var5;
      int var7;
      float var9;
      short var34;
      int var10000;
      label452: {
         int var6 = index(var1, var4);
         var7 = this.m[var6];
         float var8 = (float)Math.sqrt((double)(var1 * var1 + var4 * var4));
         var5 = 0;
         var9 = HomeHelper_R.hash(this.l, var1, var7, var4, 1);
         var10000 = var7;
         int var10001 = var5;
         if (var2 >= 1L) {
            if (var5 == 0) {
               var34 = 29918;
               if (var2 <= 0L) {
                  break label452;
               }

               if (var7 < a(29918, 6216740808395664084L ^ var2)) {
                  var10000 = a(29918, 6216740808395664084L ^ var2);
                  var34 = var5;
                  break label452;
               }

               float var46;
               var10000 = (var46 = var8 - 6.5F) == 0.0F ? 0 : (var46 < 0.0F ? -1 : 1);
            }

            var10001 = var5;
         }

         if (var10001 == 0) {
            if (var10000 < 0) {
               float var32 = var8;
               float var44 = 3.5F;
               if (var5 == 0) {
                  if (!(var8 > 3.5F)) {
                     return 0;
                  }

                  var32 = var9;
                  var44 = 0.22F;
               }

               float var47;
               var10000 = (var47 = var32 - var44) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
               if (var5 != 0) {
                  return (byte)var10000;
               }

               if (var10000 < 0) {
                  return 1;
               }

               return 0;
            }

            var10000 = this.g[var6];
         }

         label445: {
            int var10 = var10000;
            var10000 = var10;
            var10001 = var5;
            if (var2 > 0L) {
               if (var5 == 0) {
                  var10001 = (byte)1;
                  if (var2 < 0L) {
                     break label445;
                  }

                  if (var10 == 1) {
                     var10000 = this.H[var6];
                     var10001 = var5;
                     break label445;
                  }

                  var10000 = var10;
               }

               var10001 = var5;
            }

            label391: {
               label358: {
                  label357: {
                     label392: {
                        if (var2 >= 0L) {
                           if (var10001 == 0) {
                              if (var10000 != 0) {
                                 return 0;
                              }

                              var17 = this.H;
                              var10001 = var6;
                              if (var5 != 0) {
                                 break label392;
                              }

                              var10000 = this.H[var6];
                           }

                           var10001 = (byte)3;
                        }

                        label394: {
                           if (var2 >= 0L) {
                              if (var10000 > var10001) {
                                 break label394;
                              }

                              float var48;
                              var10000 = (var48 = var9 - 0.965F) == 0.0F ? 0 : (var48 < 0.0F ? -1 : 1);
                              var10001 = var5;
                           }

                           if (var2 < 0L) {
                              break label358;
                           }

                           if (var10001 != 0) {
                              break label357;
                           }

                           if (var10000 > 0) {
                              return (byte)a(11558, 7998155114654364447L ^ var2);
                           }
                        }

                        var18 = this;
                        if (var5 != 0) {
                           break label391;
                        }

                        var17 = this.H;
                        var10001 = var6;
                     }

                     var10000 = var17[var10001];
                  }

                  var10001 = (byte)2;
               }

               label395: {
                  if (var2 >= 1L) {
                     if (var10000 > var10001) {
                        break label395;
                     }

                     float var49;
                     var10000 = (var49 = var9 - 0.93F) == 0.0F ? 0 : (var49 < 0.0F ? -1 : 1);
                     var10001 = var5;
                  }

                  if (var10001 != 0) {
                     return (byte)var10000;
                  }

                  if (var10000 > 0) {
                     return (byte)a(13365, 4520762188414544407L ^ var2);
                  }
               }

               var18 = this;
            }

            label446: {
               HomeHelper_R var11 = var18.F;
               float var12 = var11.fbm((float)var1 * 0.07F + 300.0F, (float)var4 * 0.07F - 120.0F, 2);
               var19 = var12;
               float var38 = 0.33F;
               byte var10002 = var5;
               if (var2 > 1L) {
                  if (var5 == 0) {
                     label315: {
                        if (var12 > 0.33F) {
                           var19 = var9;
                           if (var5 != 0) {
                              break label315;
                           }

                           var39 = 0.42F;
                           if (var2 < 0L) {
                              break label446;
                           }

                           if (var9 < 0.42F) {
                              var19 = var11.noise((float)var1 * 0.035F - 77.0F, (float)var4 * 0.035F + 51.0F) * 0.5F;
                              var39 = 0.5F;
                              break label446;
                           }
                        }

                        var19 = var9;
                     }

                     var38 = 0.3F;
                  }

                  var10002 = var5;
               }

               label299: {
                  label400: {
                     if (var10002 == 0) {
                        float var50;
                        var10000 = (var50 = var19 - var38) == 0.0F ? 0 : (var50 < 0.0F ? -1 : 1);
                        if (var2 < 1L) {
                           return (byte)var10000;
                        }

                        if (var10000 < 0) {
                           return 1;
                        }

                        var19 = var9;
                        var43 = var5;
                        if (var2 < 1L) {
                           break label299;
                        }

                        if (var5 != 0) {
                           break label400;
                        }

                        var38 = 0.335F;
                     }

                     float var51;
                     var10000 = (var51 = var19 - var38) == 0.0F ? 0 : (var51 < 0.0F ? -1 : 1);
                     if (var2 <= 0L) {
                        return (byte)var10000;
                     }

                     if (var10000 < 0) {
                        return 2;
                     }

                     var19 = var9;
                  }

                  var43 = var5;
               }

               if (var43 == 0) {
                  float var52;
                  var10000 = (var52 = var19 - 0.35F) == 0.0F ? 0 : (var52 < 0.0F ? -1 : 1);
                  if (var2 <= 1L) {
                     return (byte)var10000;
                  }

                  if (var10000 < 0) {
                     return (byte)a(9916, 7397130974084233392L ^ var2);
                  }

                  var19 = var9;
               }

               float var53;
               var10000 = (var53 = var19 - 0.37F) == 0.0F ? 0 : (var53 < 0.0F ? -1 : 1);
               if (var5 == 0) {
                  if (var10000 < 0) {
                     float var54;
                     var10000 = (var54 = var11.noise((float)var1 * 0.05F, (float)var4 * 0.05F) - 0.1F) == 0.0F ? 0 : (var54 < 0.0F ? -1 : 1);
                     if (var5 != 0) {
                        return (byte)var10000;
                     }

                     if (var10000 > 0) {
                        return 3;
                     }
                  }

                  var10000 = 0;
               }

               return (byte)var10000;
            }

            float var13 = var19 + var39;
            float var14 = HomeHelper_R.hash(this.l, var1, var7, var4, 2);
            float var20 = var14;
            float var40 = 0.06F;
            byte var45 = var5;
            if (var2 >= 0L) {
               if (var5 == 0) {
                  if (var14 < 0.06F) {
                     float var26 = var13;
                     float var42 = 0.33F;
                     if (var5 == 0) {
                        float var55;
                        var10000 = (var55 = var13 - 0.33F) == 0.0F ? 0 : (var55 < 0.0F ? -1 : 1);
                        if (var2 < 1L) {
                           return (byte)var10000;
                        }

                        if (var10000 < 0) {
                           return (byte)a(18352, 1609119447558166973L ^ var2);
                        }

                        var26 = var13;
                        var42 = 0.66F;
                     }

                     float var56;
                     var10000 = (var56 = var26 - var42) == 0.0F ? 0 : (var56 < 0.0F ? -1 : 1);
                     if (var5 == 0) {
                        var10000 = var10000 < 0 ? a(4372, 4889023196773469989L ^ var2) : a(12069, 7983359293622972694L ^ var2);
                     }

                     return (byte)var10000;
                  }

                  var20 = var13;
                  var40 = 0.2F;
               }

               var45 = var5;
            }

            label261: {
               label405: {
                  if (var2 > 0L) {
                     if (var45 == 0) {
                        float var57;
                        var10000 = (var57 = var20 - var40) == 0.0F ? 0 : (var57 < 0.0F ? -1 : 1);
                        if (var2 < 1L) {
                           break label405;
                        }

                        if (var10000 < 0) {
                           var10000 = 2;
                           break label405;
                        }

                        var20 = var13;
                        var40 = 0.4F;
                     }

                     var45 = var5;
                  }

                  label407: {
                     if (var2 >= 1L) {
                        if (var45 == 0) {
                           float var58;
                           var10000 = (var58 = var20 - var40) == 0.0F ? 0 : (var58 < 0.0F ? -1 : 1);
                           if (var2 < 1L) {
                              break label407;
                           }

                           if (var10000 < 0) {
                              var10000 = 2;
                              break label407;
                           }

                           var20 = var13;
                           var40 = 0.6F;
                        }

                        var45 = var5;
                     }

                     label409: {
                        if (var45 == 0) {
                           float var59;
                           var10000 = (var59 = var20 - var40) == 0.0F ? 0 : (var59 < 0.0F ? -1 : 1);
                           if (var2 <= 1L) {
                              break label409;
                           }

                           if (var10000 < 0) {
                              var10000 = 2;
                              break label409;
                           }

                           var20 = var13;
                           var40 = 0.8F;
                        }

                        float var60;
                        var10000 = (var60 = var20 - var40) == 0.0F ? 0 : (var60 < 0.0F ? -1 : 1);
                        if (var5 == 0) {
                           if (var10000 < 0) {
                              var25 = new byte[]{(byte)a(25885, 5187296608854194973L ^ var2), (byte)a(11113, 4775116528424482143L ^ var2)};
                              break label261;
                           }

                           var10000 = 2;
                        }

                        var25 = new byte[var10000];
                        var25[0] = 4;
                        var25[1] = 5;
                        break label261;
                     }

                     var25 = new byte[var10000];
                     var25[0] = (byte)a(25598, 7757318941404741082L ^ var2);
                     var25[1] = (byte)a(22007, 6763193875150081010L ^ var2);
                     break label261;
                  }

                  var25 = new byte[var10000];
                  var25[0] = 5;
                  var25[1] = (byte)a(19760, 2949843850530460428L ^ var2);
                  break label261;
               }

               var25 = new byte[var10000];
               var25[0] = 4;
               var25[1] = (byte)a(7019, 8786717296362669379L ^ var2);
            }

            byte[] var15 = var25;
            float var61;
            var10001 = (var61 = var14 - 0.55F) == 0.0F ? 0 : (var61 < 0.0F ? -1 : 1);
            if (var5 == 0) {
               var10001 = var10001 < 0 ? 0 : 1;
            }

            return var15[var10001];
         }

         if (var2 > 1L) {
            if (var10001 == 0) {
               if (var10000 != 1) {
                  return 0;
               }

               float var62;
               var10000 = (var62 = var9 - 0.2F) == 0.0F ? 0 : (var62 < 0.0F ? -1 : 1);
            }

            var10001 = var5;
         }

         if (var10001 != 0) {
            return (byte)var10000;
         }

         if (var10000 < 0) {
            return (byte)a(17786, 264997785363422020L ^ var2);
         }

         return 0;
      }

      if (var2 > 0L) {
         if (var34 == 0) {
            if (var10000 - var7 < 1) {
               return 0;
            }

            float var63;
            var10000 = (var63 = var9 - 0.03F) == 0.0F ? 0 : (var63 < 0.0F ? -1 : 1);
         }

         var34 = var5;
      }

      if (var34 != 0) {
         return (byte)var10000;
      } else {
         return (byte)(var10000 < 0 ? a(1918, 1845150966017218937L ^ var2) : 0);
      }
   }

   private void J(long var1) {
      int var25 = 0;
      int var27 = 0;
      short var10000 = 5187;
      ArrayList var4 = new ArrayList();
      byte var3 = 0;
      long var10001 = 5272404697566121534L ^ var1;
      byte var5 = 5;
      int var6 = -64;

      while (true) {
         short var22 = 844;
         long var10002 = 5970694246933043469L ^ var1;
         if (var6 < 64) {
            int var16 = var3;
            if (var1 > 0L) {
               if (var3 != 0) {
                  break;
               }

               var16 = (short)26535;
               var10001 = 3908569828582325759L ^ var1;
               var16 = -64;
            }

            int var7 = var16;

            label151: {
               label150: {
                  while (true) {
                     short var24 = 2704;
                     var10002 = 6123876626943840449L ^ var1;
                     if (var7 < 64) {
                        var16 = var7;
                        if (var1 < 0L) {
                           break label151;
                        }

                        short var10005 = 7405;
                        long var10006 = 5039907065383454397L ^ var1;
                        var25 = (int)(HomeHelper_R.hash(this.l, var7, 0, var6, 11) * (float)var5);
                        if (var3 != 0) {
                           break;
                        }

                        label144: {
                           label143: {
                              label142: {
                                 label141: {
                                    label163: {
                                       int var8 = var7 + var25;
                                       var10005 = 21564;
                                       var10006 = 1429988758696185447L ^ var1;
                                       int var9 = var6 + (int)(HomeHelper_R.hash(this.l, var7, 0, var6, 12) * (float)var5);
                                       var16 = var8;
                                       if (var1 > 1L) {
                                          int var26 = var9;
                                          if (var3 == 0) {
                                             var16 = ((inside(var8, var9)) ? 1 : 0);
                                             if (var1 >= 1L) {
                                                if (var16 == 0) {
                                                   var16 = var3;
                                                   if (var1 < 1L) {
                                                      break label141;
                                                   }

                                                   if (var3 == 0) {
                                                      break label163;
                                                   }
                                                }

                                                var16 = var8;
                                             }

                                             if (var1 > 0L) {
                                                var27 = var8;
                                                if (var3 != 0) {
                                                   break label142;
                                                }

                                                var16 *= var8;
                                             }

                                             var26 = var9 * var9;
                                          }

                                          var16 += var26;
                                       }

                                       float var10 = (float)Math.sqrt((double)var16);
                                       var16 = index(var8, var9);
                                       if (var1 < 1L) {
                                          break label141;
                                       }

                                       int var11 = var16;
                                       if (!(var10 < 7.5F)) {
                                          float var32;
                                          var16 = (var32 = var10 - 58.0F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                                          if (var3 != 0) {
                                             break label143;
                                          }

                                          if (var16 <= 0) {
                                             var16 = this.g[var11];
                                             if (var1 < 0L) {
                                                break label144;
                                             }

                                             if (var3 != 0) {
                                                break label143;
                                             }

                                             label124:
                                             if (var16 == 0) {
                                                HomeISO885915 var21 = this;
                                                if (var3 == 0) {
                                                   label167: {
                                                      var16 = this.H[var11];
                                                      if (var1 > 0L) {
                                                         if (var16 >= 3) {
                                                            break label167;
                                                         }

                                                         var16 = var3;
                                                      }

                                                      if (var1 <= 1L) {
                                                         break label141;
                                                      }

                                                      if (var16 == 0) {
                                                         break label124;
                                                      }
                                                   }

                                                   var21 = this;
                                                }

                                                int var12 = var21.m[var11];
                                                int var13 = Math.max(
                                                   Math.max(Math.abs(var12 - this.heightAt(var8 + 1, var9)), Math.abs(var12 - this.heightAt(var8 - 1, var9))),
                                                   Math.max(Math.abs(var12 - this.heightAt(var8, var9 + 1)), Math.abs(var12 - this.heightAt(var8, var9 - 1)))
                                                );
                                                byte var28 = var3;
                                                if (var1 > 0L) {
                                                   if (var3 != 0) {
                                                      break label124;
                                                   }

                                                   var28 = 1;
                                                }

                                                if (var13 > var28) {
                                                   var16 = var3;
                                                   if (var1 <= 1L) {
                                                      break label141;
                                                   }

                                                   if (var3 == 0) {
                                                      break label124;
                                                   }
                                                }

                                                var4.add(new int[]{var8, var9});
                                             }
                                          }
                                       }
                                    }

                                    var16 = var7;
                                 }

                                 var27 = var5;
                              }

                              var16 += var27;
                           }

                           var7 = var16;
                           var16 = var3;
                        }

                        if (var16 == 0) {
                           continue;
                        }
                     }

                     if (var1 < 0L) {
                        break label150;
                     }

                     var16 = var6;
                     var25 = var5;
                     break;
                  }

                  var6 = var16 + var25;
               }

               var16 = var3;
            }

            if (var16 == 0) {
               continue;
            }
         }

         if (var1 > 1L) {
            var4.sort((java.util.Comparator<int[]>)(var0, var1x) -> Integer.compare(var0[0] * var0[0] + var0[1] * var0[1], var1x[0] * var1x[0] + var1x[1] * var1x[1]));
         }
         break;
      }

      for (int[] var15 : (List<int[]>)var4) {
         this.W[index(var15[0], var15[1])] = 0;
         this.O.add(var15);
         if (var3 != 0) {
            break;
         }
      }
   }

   static float smooth(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, (var2 - var0) / (var1 - var0)));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static {
      long var6 = 4048738852825L;
      long[] var12 = new long[47];
      int var9 = 0;
      String var10 = "É:rª$\u0098\u0014ÛßÂÂTå|ò%u\u0018\u0000u#Ó6\u001bÀÐï81_\bå\u008ck\u00adÌ#È½s\u008e\u001dn\u009dT8é\u0015\u009f \u000f-Äm\u0002\u0094\u008e\u001a\u0005ü2¡q'ÈÑÑÖôXN±×â9&@\u007fèÜgÀ\u001fzÛX\u0081úã\u0083³ïpqÝs\r3å3ëÞ¨\u0005\u0016\u0095dÀuÐ\n½wöó±\u008ceã\u0099bXð½Ä\u0002u®]\u001ajÅ1tÄa °ñðû3\u0000p-`P\u0084\u0091Æ\u0004\u0094ï&(Èð \u0096p\u0006\fÚõà\f\u008clXð{\u00927»¤eg±L\u008c9M\\\u0014Sj\u0081B¼Ü¬$G½\u0016lìUxFò9fG)±ã¬ûc«¹\u0088³FtÝ(²\u0002E\u0001\u009b\u008cñY'ç²ßûàªYVT%Qðß\u0085Ñ\u0002W«ÂjU\nF\u0080N\u0087ÐÂ9\fÂB8¥ö»\u0018Á¢»&clkæIRÅÛ\u0090S\u0082æOðÊy\u008b\u001f\u009d\u0085ª¥\u0092xâæ.ØÇ\u000f>¡±RÏÏ\u009dæ&æn1ã\u0002ö\nd¡Æèýà\u008a-Õ°\u0004?\u000e½C4\u0094ý\u0011Q\fu\u0004_³¡ÊGm©\u0000\u0006'x\u001a\b\"\u001c\u008aÕøoIm¼\u009a";
      int var11 = "É:rª$\u0098\u0014ÛßÂÂTå|ò%u\u0018\u0000u#Ó6\u001bÀÐï81_\bå\u008ck\u00adÌ#È½s\u008e\u001dn\u009dT8é\u0015\u009f \u000f-Äm\u0002\u0094\u008e\u001a\u0005ü2¡q'ÈÑÑÖôXN±×â9&@\u007fèÜgÀ\u001fzÛX\u0081úã\u0083³ïpqÝs\r3å3ëÞ¨\u0005\u0016\u0095dÀuÐ\n½wöó±\u008ceã\u0099bXð½Ä\u0002u®]\u001ajÅ1tÄa °ñðû3\u0000p-`P\u0084\u0091Æ\u0004\u0094ï&(Èð \u0096p\u0006\fÚõà\f\u008clXð{\u00927»¤eg±L\u008c9M\\\u0014Sj\u0081B¼Ü¬$G½\u0016lìUxFò9fG)±ã¬ûc«¹\u0088³FtÝ(²\u0002E\u0001\u009b\u008cñY'ç²ßûàªYVT%Qðß\u0085Ñ\u0002W«ÂjU\nF\u0080N\u0087ÐÂ9\fÂB8¥ö»\u0018Á¢»&clkæIRÅÛ\u0090S\u0082æOðÊy\u008b\u001f\u009d\u0085ª¥\u0092xâæ.ØÇ\u000f>¡±RÏÏ\u009dæ&æn1ã\u0002ö\nd¡Æèýà\u008a-Õ°\u0004?\u000e½C4\u0094ý\u0011Q\fu\u0004_³¡ÊGm©\u0000\u0006'x\u001a\b\"\u001c\u008aÕøoIm¼\u009a"
         .length();
      int var8 = 0;

      label29:
      while (true) {
         int var10001 = var8;
         var8 += 8;
         byte[] var13 = var10.substring(var10001, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var12;
         var10001 = var9++;
         long var10002 = ((long)var13[0] & 255L) << 56
            | ((long)var13[1] & 255L) << 48
            | ((long)var13[2] & 255L) << 40
            | ((long)var13[3] & 255L) << 32
            | ((long)var13[4] & 255L) << 24
            | ((long)var13[5] & 255L) << 16
            | ((long)var13[6] & 255L) << 8
            | (long)var13[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var70 = var10002 ^ var6;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var70;
                  if (var8 >= var11) {
                     a = var12;
                     f = new Integer[47];
                     short var15 = 16706;
                     R = 12;
                     short var16 = 32220;
                     w = 64;
                     short var17 = 25910;
                     X = 9;
                     short var18 = 26808;
                     A = 15;
                     short var19 = 29394;
                     B = 2;
                     short var20 = 21103;
                     k = 16;
                     short var21 = 5253;
                     I = 5;
                     short var22 = 2787;
                     c = 128;
                     short var23 = 409;
                     U = 11;
                     short var24 = 10237;
                     e = 3;
                     short var25 = 26582;
                     N = 4;
                     short var26 = 26582;
                     K = 4;
                     short var27 = 5253;
                     u = 5;
                     short var28 = 657;
                     b = 17;
                     short var29 = 32220;
                     M = 64;
                     short var30 = 28111;
                     v = 14;
                     byte var31 = 81;
                     d = 6;
                     short var32 = 29394;
                     S = 2;
                     short var33 = 10237;
                     D = 3;
                     short var34 = 20979;
                     i = 10;
                     short var35 = 26913;
                     n = 7;
                     short var36 = 32553;
                     z = 13;
                     short var37 = 27626;
                     L = 63;
                     short var38 = 4787;
                     o = 8;
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "\u001c\u0004\u0000\u0086Ò2\u0087avë\u009fº\u001f½7g";
                     int var3 = "\u001c\u0004\u0000\u0086Ò2\u0087avë\u009fº\u001f½7g".length();
                     int var0 = 0;

                     do {
                        int var65 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var65, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var65 = var1++;
                        var70 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var6;
                        var10003 = -1;
                        var4[var65] = var70;
                     } while (var0 < var3);

                     h = var4;
                     p = new Long[2];
                     break label29;
                  }
                  break;
               default:
                  var10000[var10001] = var70;
                  if (var8 < var11) {
                     continue label29;
                  }

                  var10 = "bQúI \u00198\u0093<U\u0098W\\jn\u0018";
                  var11 = "bQúI \u00198\u0093<U\u0098W\\jn\u0018".length();
                  var8 = 0;
            }

            int var40 = var8;
            var8 += 8;
            var13 = var10.substring(var40, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var12;
            var10001 = var9++;
            var10002 = ((long)var13[0] & 255L) << 56
               | ((long)var13[1] & 255L) << 48
               | ((long)var13[2] & 255L) << 40
               | ((long)var13[3] & 255L) << 32
               | ((long)var13[4] & 255L) << 24
               | ((long)var13[5] & 255L) << 16
               | ((long)var13[6] & 255L) << 8
               | (long)var13[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30366;
      if (f[var3] == null) {
         f[var3] = (int)(a[var3] ^ var1);
      }

      return f[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 21522) & 32767;
      if (p[var3] == null) {
         p[var3] = h[var3] ^ var1;
      }

      return p[var3];
   }
}
