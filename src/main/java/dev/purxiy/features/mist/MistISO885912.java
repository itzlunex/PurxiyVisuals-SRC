package dev.purxiy.features.mist;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Comparator;
import net.minecraft.class_1923;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2902;
import net.minecraft.class_638;
import net.minecraft.class_2902.class_2903;
import javax.annotation.Nullable;

final class MistISO885912 {
   static final int S;
   static final int C;
   static final int q;
   private static final int E;
   private static final int o;
   private static final float O = 1440.0F;
   private static final float Q = 360.0F;
   private static final int Y;
   private static final int g;
   private static final int[] f;
   private final short[] j = new short[262144];
   private final short[] V = new short[262144];
   private final byte[] w = new byte[262144];
   static final byte c = 1;
   static final byte m;
   private final long[] t = new long[1024];
   private final long[] e = new long[1024];
   private static final long r;
   @Nullable
   private class_638 l;
   private int U = Integer.MIN_VALUE;
   private int x;
   private int A;
   private float p;
   private float R;
   private int B = Integer.MIN_VALUE;
   private int N;
   private final int[] z = new int[1024];
   private int h;
   private boolean a = true;
   private float T = 64.0F;
   private boolean i;
   private static final long[] b;
   private static final Integer[] d;
   private static final long[] k;
   private static final Long[] n;

   MistISO885912() {
      Arrays.fill(this.t, Long.MIN_VALUE);
   }

   int base() {
      return this.U;
   }

   float regionalGround() {
      return this.T;
   }

   boolean allDirty() {
      return this.a;
   }

   int dirtyCount() {
      return this.h;
   }

   int dirty(int var1) {
      return this.z[var1];
   }

   void uploaded() {
      this.a = false;
      this.h = 0;
   }

   void forget() {
      this.l = null;
      Arrays.fill(this.t, Long.MIN_VALUE);
      Arrays.fill(this.w, (byte)0);
      this.a = true;
      this.h = 0;
      this.i = false;
      this.B = Integer.MIN_VALUE;
   }

   void update(class_638 var1, double var2, double var4, double var6, float var8) {
      long var9 = 54684624355779L;
      long var11 = var9 ^ 30291096781508L;
      long var13 = var9 ^ 113732482601575L;
      long var15 = var9 ^ 59308543369108L;
      if (var1 != this.l) {
         this.forget();
         this.l = var1;
      }

      int var17 = this.i ? Math.round(this.T) : (int)Math.floor(var4);
      if (this.U == Integer.MIN_VALUE || Math.abs(var17 - (this.U + 100)) > 40) {
         this.U = var17 - 100;
         this.a = true;
      }

      int var18 = (int)Math.floor(var2) >> 4;
      int var19 = (int)Math.floor(var6) >> 4;
      if (var18 != this.B || var19 != this.N) {
         int var20 = 0;

         for (int var21 = 0; var21 < f.length && var20 < 40; var21++) {
            int var22 = var18 + unpackX(f[var21]);
            int var23 = var19 + unpackZ(f[var21]);
            int var24 = slot(var22, var23);
            long var25 = class_1923.method_8331(var22, var23);
            if (this.t[var24] != var25) {
               this.x(var1, var22, var23, var24, var25, true, var13);
               var20++;
            }
         }

         if (var20 < 40) {
            this.B = var18;
            this.N = var19;
         }
      }

      for (this.p = Math.min(this.p + var8 * 1440.0F, 96.0F); this.p >= 1.0F; this.p--) {
         this.x = (this.x + 1) % f.length;
         this.G(var1, var15, var18 + unpackX(f[this.x]), var19 + unpackZ(f[this.x]));
      }

      byte var27 = 49;

      for (this.R = Math.min(this.R + var8 * 360.0F, 96.0F); this.R >= 1.0F; this.R--) {
         this.A = (this.A + 1) % var27;
         this.G(var1, var15, var18 + unpackX(f[this.A]), var19 + unpackZ(f[this.A]));
      }

      this.n(var11, var2, var6);
   }

   private void G(class_638 var1, long var2, int var4, int var5) {
      long var6 = var2 ^ 90712671604211L;
      int var9 = slot(var4, var5);
      boolean var8 = false;
      long var10 = class_1923.method_8331(var4, var5);
      long var12;
      int var10006 = (var12 = this.t[var9] - var10) == 0L ? 0 : (var12 < 0L ? -1 : 1);
      if (!var8) {
         ;
      }

      this.x(var1, var4, var5, var9, var10, (var10006 != 0), var6);
   }
   private void x(class_638 var1, int var2, int var3, int var4, long var5, boolean var7, long var8) {
      MistISO885912 var47 = null;
      long[] var48 = null;
      long[] var36 = null;
      MistISO885912 var37 = null;
      byte var41 = 0;
      byte var43 = 0;
      long var10 = var8 ^ 75146606814868L;
      long var12 = var8 ^ 55142764208929L;
      class_2818 var15 = var1.method_2935().method_2857(var2, var3, class_2806.field_12803, false);
      byte var14 = 0;
      class_2818 var10000 = var15;
      if (var14 == 0) {
         if (var15 == null) {
            int var46 = ((var7) ? 1 : 0);
            if (var14 == 0) {
               label113: {
                  label112: {
                     if (!var7) {
                        var47 = this;
                        if (var14 != 0) {
                           break label113;
                        }

                        var48 = this.e;
                        if (var8 <= 1L) {
                           break label112;
                        }

                        if (this.e[var4] == 0L) {
                           return;
                        }
                     }

                     var48 = this.t;
                  }

                  var48[var4] = var5;
                  var47 = this;
               }

               var47.e[var4] = 0L;
               short var60 = 9233;
               long var74 = 8705512246789782507L ^ var8;
               int var49 = Math.floorMod(var2, 32);
               var60 = 28912;
               var74 = 1353014132919463687L ^ var8;
               var46 = var49 * 16;
            }

            int var32 = var46;
            int var62 = 24348;
            long var76 = 4239650971599683829L ^ var8;
            int var50 = Math.floorMod(var3, 32);
            var62 = (short)28912;
            var76 = 1353014132919463687L ^ var8;
            int var33 = var50 * 16;
            int var34 = 0;

            label101:
            while (true) {
               var62 = (short)28912;
               var76 = 1353014132919463687L ^ var8;
               if (var34 < 16) {
                  var62 = var33 + var34;
                  short var79 = 7190;
                  long var83 = 7260139697496261613L ^ var8;
                  var62 = var62 * 512 + var32;
                  int var80 = var33 + var34;
                  short var84 = 7190;
                  long var86 = 7260139697496261613L ^ var8;
                  int var81 = var80 * 512 + var32;
                  short var85 = 28912;
                  var86 = 1353014132919463687L ^ var8;
                  Arrays.fill(this.w, var62, var81 + 16, (byte)0);
               } else if (var8 >= 1L) {
                  this.F(var10, var4);
                  break;
               }

               do {
                  if (var8 > 0L) {
                     if (var14 != 0) {
                        return;
                     }

                     var34++;
                  }

                  if (var14 == 0) {
                     continue label101;
                  }
               } while (var8 < 1L);

               this.F(var10, var4);
               break;
            }

            return;
         }

         var10000 = var15;
      }

      class_2902 var16 = var10000.method_12032(class_2903.field_13203);
      int var35 = var14;
      class_2902 var17 = var15.method_12032(class_2903.field_13197);
      long var18 = o(var16.method_12598(), var12, var17.method_12598());
      if (var8 >= 1L) {
         if (var14 == 0) {
            int var10001;
            label205: {
               label204: {
                  label203: {
                     label202: {
                        label201: {
                           if (!var7) {
                              var36 = this.t;
                              var10001 = var14;
                              if (var8 <= 1L) {
                                 break label205;
                              }

                              if (var14 != 0) {
                                 break label204;
                              }

                              var10001 = var4;
                              if (var8 <= 1L) {
                                 break label202;
                              }

                              if (this.t[var4] == var5) {
                                 var37 = this;
                                 if (var14 != 0) {
                                    break label203;
                                 }

                                 var36 = this.e;
                                 if (var8 <= 1L) {
                                    break label201;
                                 }

                                 if (this.e[var4] == var18) {
                                    return;
                                 }
                              }
                           }

                           var36 = this.t;
                        }

                        var10001 = var4;
                     }

                     var36[var10001] = var5;
                     var37 = this;
                  }

                  var36 = var37.e;
               }

               var10001 = var4;
            }

            var36[var10001] = var18;
         }

         short var52 = 24348;
         long var10002 = 4239650971599683829L ^ var8;
         int var38 = Math.floorMod(var2, 32);
         var52 = 28912;
         var10002 = 1353014132919463687L ^ var8;
         var35 = var38 * 16;
      }

      int var20 = var35;
      int var54 = 24348;
      long var68 = 4239650971599683829L ^ var8;
      int var39 = Math.floorMod(var3, 32);
      var54 = (short)28912;
      var68 = 1353014132919463687L ^ var8;
      int var21 = var39 * 16;
      class_2826[] var22 = var15.method_12006();
      int var23 = var15.method_31607();
      int var24 = 0;

      while (true) {
         var54 = (short)28912;
         var68 = 1353014132919463687L ^ var8;
         if (var24 < 16) {
            byte var40 = var14;
            if (var8 >= 1L) {
               if (var14 != 0) {
                  break;
               }

               var40 = 0;
            }

            int var25 = var40;

            label174: {
               while (true) {
                  var54 = (short)28912;
                  var68 = 1353014132919463687L ^ var8;
                  if (var25 < 16) {
                     int var26 = var16.method_12603(var25, var24);
                     var41 = var14;
                     int var27 = var17.method_12603(var25, var24);
                     var54 = var21 + var24;
                     short var72 = 7190;
                     long var10003 = 7260139697496261613L ^ var8;
                     int var28 = var54 * 512 + var20 + var25;
                     if (var8 < 0L) {
                        break label174;
                     }

                     this.j[var28] = (short)var26;
                     this.V[var28] = (short)Math.max(var26, var27);
                     byte var29 = 1;
                     if (var14 != 0) {
                        break;
                     }

                     label168: {
                        label221: {
                           int var30 = var26 - 1 - var23 >> 4;
                           int var42 = var14;
                           if (var8 > 1L) {
                              if (var14 != 0) {
                                 break label221;
                              }

                              var42 = var26;
                           }

                           label222: {
                              if (var8 > 0L) {
                                 if (var42 <= var23) {
                                    break label222;
                                 }

                                 var42 = var30;
                              }

                              var54 = var14;
                              if (var8 >= 1L) {
                                 if (var14 == 0) {
                                    if (var42 < 0) {
                                       break label222;
                                    }

                                    var42 = var30;
                                 }

                                 var54 = var22.length;
                              }

                              label149:
                              if (var42 < var54) {
                                 class_2826 var31 = var22[var30];
                                 var43 = var14;
                                 if (var8 < 0L) {
                                    break label168;
                                 }

                                 if (var14 != 0) {
                                    break label221;
                                 }

                                 class_2826 var44 = var31;
                                 if (var8 >= 1L) {
                                    if (var31.method_38292()) {
                                       break label149;
                                    }

                                    var44 = var31;
                                 }

                                 int var73 = var26 - 1;
                                 short var82 = 16270;
                                 long var10004 = 575192362567377009L ^ var8;
                                 byte var45 = ((var44.method_12255(var25, var73 & 15, var24).method_15769()) ? (byte)1 : (byte)0);
                                 if (var14 == 0) {
                                    if (var45 != 0) {
                                       break label149;
                                    }

                                    var45 = (byte)(var29 | 2);
                                 }

                                 var29 = var45;
                              }
                           }

                           this.w[var28] = var29;
                           var25++;
                        }

                        var43 = var14;
                     }

                     if (var43 == 0) {
                        continue;
                     }
                  }

                  if (var8 > 0L) {
                     var24++;
                  }
                  break;
               }

               var41 = var14;
            }

            if (var41 == 0) {
               continue;
            }
         }

         if (var8 > 0L) {
            this.F(var10, var4);
         }
         break;
      }
   }

   private void F(long var1, int var3) {
      boolean var4 = false;
      if (!this.a) {
         int var5 = 0;

         while (var5 < this.h) {
            int var10000 = this.z[var5];
            if (var1 > 0L) {
               if (var10000 == var3) {
                  return;
               }

               var5++;
               var10000 = 0;
            }

            if (var10000 != 0) {
               break;
            }
         }

         if (var1 >= 1L) {
            this.z[this.h++] = var3;
         }
      }
   }
   private void n(long var1, double var3, double var5) {
      byte var22 = 0;
      float var31 = 0.0F;
      int var10000 = 31015;
      int var8 = (int)Math.floor(var3);
      long var10001 = 7926931011896030839L ^ var1;
      int var9 = (int)Math.floor(var5);
      double var10 = 0.0;
      byte var7 = 0;
      int var12 = 0;
      byte var13 = -24;

      label79:
      while (true) {
         var10000 = var13;

         label76:
         while (true) {
            short var23 = 655;
            long var10002 = 1045298470357585345L ^ var1;
            if (var10000 > 24 && var1 > 1L) {
               break;
            }

            while (true) {
               int var18 = var7;
               if (var1 > 0L) {
                  if (var7 != 0) {
                     return;
                  }

                  var18 = (short)8382;
                  var10001 = 657858226085326827L ^ var1;
                  var18 = -24;
               }

               byte var14 = (byte)var18;

               label71:
               do {
                  var18 = var14;
                  short var25 = 2261;
                  var10002 = 4289255955354437519L ^ var1;
                  int var26 = 24;

                  do {
                     if (var18 > var26) {
                        break label71;
                     }

                     var18 = var9 + var13;
                     short var27 = 22248;
                     var10002 = 4541586031058917795L ^ var1;
                     var10000 = Math.floorMod(var18, 512);
                     if (var7 != 0) {
                        continue label76;
                     }

                     short var28 = 7190;
                     var10002 = 7260170291787322190L ^ var1;
                     var18 = var10000 * 512;
                     int var29 = var8 + var14;
                     short var35 = 7190;
                     long var10003 = 7260170291787322190L ^ var1;
                     var26 = Math.floorMod(var29, 512);
                  } while (var1 <= 0L);

                  int var15 = var18 + var26;
                  var22 = var7;
                  if (var1 > 0L) {
                     if (var7 == 0) {
                        if ((this.w[var15] & 1) != 0) {
                           var10 += (double)this.j[var15];
                           var12++;
                        }

                        var14 += 3;
                     }

                     var22 = var7;
                  }
               } while (var22 == 0);

               var13 += 3;
               if (var1 < 1L) {
                  break label76;
               }

               if (var7 == 0) {
                  continue label79;
               }

               if (var1 > 1L) {
                  break label76;
               }
            }
         }

         if (var12 > 0) {
            label42: {
               float var16 = (float)(var10 / (double)var12);
               MistISO885912 var30 = this;
               if (var7 == 0) {
                  if (!this.i) {
                     var31 = var16;
                     break label42;
                  }

                  var30 = this;
               }

               var31 = var30.T + (var16 - this.T) * 0.05F;
            }

            this.T = var31;
            this.i = true;
         }
         break;
      }
   }

   void encode(int var1, ByteBuffer var2) {
      int var3 = var1 % 32 * 16;
      int var4 = var1 / 32 * 16;

      for (int var5 = 0; var5 < 16; var5++) {
         this.encodeRow((var4 + var5) * 512 + var3, 16, var2);
      }
   }

   void encodeRow(int var1, int var2, ByteBuffer var3) {
      for (int var4 = var1; var4 < var1 + var2; var4++) {
         byte var5 = this.w[var4];
         boolean var6 = (var5 & 1) != 0;
         var3.put((byte)(var6 ? relative(this.j[var4], this.U) : 0));
         var3.put((byte)(var6 ? relative(this.V[var4], this.U) : 0));
         var3.put((byte)((var5 & 2) != 0 ? 255 : 0));
         var3.put((byte)(var6 ? 255 : 0));
      }
   }

   static int relative(int var0, int var1) {
      return Math.clamp((long)(var0 - var1), 0, 255);
   }

   static int slot(int var0, int var1) {
      return Math.floorMod(var0, 32) + Math.floorMod(var1, 32) * 32;
   }

   private static long o(long[] var0, long var1, long[] var3) {
      long var5 = b(30177, 3328260473160708602L ^ var1);
      long[] var7 = var0;
      int var8 = var0.length;
      boolean var4 = false;
      int var9 = 0;

      long var10000;
      boolean var10001;
      label57: {
         while (true) {
            if (var9 < var8) {
               long var10 = var7[var9];
               var10000 = var5;
               var10001 = var4;
               if (var1 < 1L) {
                  break label57;
               }

               if (var4) {
                  break;
               }

               var5 = (var5 ^ var10) * b(3558, 455069444691184126L ^ var1);
               var9++;
               if (!var4) {
                  continue;
               }
            }

            var7 = var3;
            int var16 = var3.length;
            if (var1 < 1L) {
               return var16 == 0 ? 1L : var5;
            }

            var8 = var16;
            var9 = 0;

            while (var9 < var8) {
               long var15 = var7[var9];
               boolean var17 = var4;
               if (var1 >= 1L) {
                  var5 = (var5 ^ var15) * b(5618, 2618164798028173800L ^ var1);
                  if (var4) {
                     return var5;
                  }

                  var9++;
                  var17 = var4;
               }

               if (var17) {
                  break;
               }
            }

            if (var1 <= 0L) {
               return var5;
            }

            var10000 = var5;
            break;
         }

         var10001 = var4;
      }

      if (var10001) {
         return var10000;
      } else {
         long var18;
         return ((var18 = var10000 - 0L) == 0L ? 0 : (var18 < 0L ? -1 : 1)) == 0 ? 1L : var5;
      }
   }

   private static int[] Z(long var0) {
      int[] var12 = null;
      long var2 = var0 ^ 112799285112688L;
      short var10000 = 26561;
      long var10001 = 7669692913908020218L ^ var0;
      byte var4 = 16;
      var10000 = 15023;
      var10001 = 8763052048377294466L ^ var0;
      Integer[] var5 = new Integer[1024];
      int var6 = 0;
      int var7 = -var4;

      while (true) {
         if (var7 < var4) {
            if (var0 < 0L) {
               break;
            }

            int var8 = -var4;

            label41: {
               while (var8 < var4) {
                  if (var0 < 1L) {
                     break label41;
                  }

                  var5[var6++] = P(var8, var7, var2);
                  var8++;
                  if (var0 < 0L) {
                     break;
                  }
               }

               var7++;
            }

            if (var0 >= 0L) {
               continue;
            }
         }

         Arrays.sort(var5, Comparator.comparingInt(var0x -> {
            int var1 = unpackX(var0x);
            int var2x = unpackZ(var0x);
            return var1 * var1 + var2x * var2x;
         }));
         break;
      }

      int[] var9 = new int[var5.length];
      int var10 = 0;

      while (true) {
         if (var10 < var5.length) {
            var12 = var9;
            if (var0 <= 0L) {
               break;
            }

            var9[var10] = var5[var10];
            var10++;
            if (var0 > 0L) {
               continue;
            }
         }

         var12 = var9;
         break;
      }

      // hoisted var12
      return var12;
   }

   private static int P(int var0, int var1, long var2) {
      short var10001 = 247;
      long var10002 = 6772985881924533181L ^ var2;
      int var10000 = var0 + 128;
      var10001 = 26092;
      var10002 = 647730477884808864L ^ var2;
      var10000 <<= 8;
      short var7 = 5700;
      long var10003 = 7326587263021575444L ^ var2;
      return var10000 | var1 + 128;
   }

   static int unpackX(int var0) {
      return (var0 >> 8) - 128;
   }

   static int unpackZ(int var0) {
      return (var0 & 0xFF) - 128;
   }

   static {
      long var12 = 102400927944935L;
      long var14 = var12 ^ 64762765363347L;
      long[] var10 = new long[22];
      int var7 = 0;
      String var8 = "Çªõ\u0093\u0000ÂTwþl\u008b\u0082\u0091\u001f\u0081R£P\nÑó°Â®£H\u008a¨úýx\u0088X\u008fãû\nVb\u0011;ð):é¬\u0081¼\u0098kË©;\u0012c=×\u0002ñ\u0018à2\u0094AcG=ó\u0015ý@Ù\u0011}Ù¨Ü\u0083Jw¤\rï=\u00ad\u008bÚ\u007fj5_V\u0017+\u0011\u0012\fRî\u0013#\u0084ærsI¹\u0003\u001dÆÃÞXT\u009b1Kõ¬T\u009fÆîT(þ\u0083ãÚ\u008bÉù®\u009c\u0003\u0096ß\u0000êB3G\u0088CóxªN\u0004N»y\u0018sQù¸\u0016ÜÞ";
      int var9 = "Çªõ\u0093\u0000ÂTwþl\u008b\u0082\u0091\u001f\u0081R£P\nÑó°Â®£H\u008a¨úýx\u0088X\u008fãû\nVb\u0011;ð):é¬\u0081¼\u0098kË©;\u0012c=×\u0002ñ\u0018à2\u0094AcG=ó\u0015ý@Ù\u0011}Ù¨Ü\u0083Jw¤\rï=\u00ad\u008bÚ\u007fj5_V\u0017+\u0011\u0012\fRî\u0013#\u0084ærsI¹\u0003\u001dÆÃÞXT\u009b1Kõ¬T\u009fÆîT(þ\u0083ãÚ\u008bÉù®\u009c\u0003\u0096ß\u0000êB3G\u0088CóxªN\u0004N»y\u0018sQù¸\u0016ÜÞ"
         .length();
      int var6 = 0;

      label38:
      while (true) {
         int var10001 = var6;
         var6 += 8;
         byte[] var11 = var8.substring(var10001, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var10;
         var10001 = var7++;
         long var10002 = ((long)var11[0] & 255L) << 56
            | ((long)var11[1] & 255L) << 48
            | ((long)var11[2] & 255L) << 40
            | ((long)var11[3] & 255L) << 32
            | ((long)var11[4] & 255L) << 24
            | ((long)var11[5] & 255L) << 16
            | ((long)var11[6] & 255L) << 8
            | (long)var11[7] & 255L;
         byte var10003 = -1;

         while (true) {
            long var46 = var10002 ^ var12;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var46;
                  if (var6 >= var9) {
                     b = var10;
                     d = new Integer[22];
                     short var18 = 18584;
                     q = 100;
                     short var19 = 14532;
                     S = 512;
                     short var20 = 19851;
                     o = 40;
                     short var21 = 8043;
                     m = 2;
                     short var22 = 23808;
                     g = 3;
                     short var23 = 24009;
                     C = 32;
                     short var24 = 19851;
                     E = 40;
                     short var25 = 7179;
                     Y = 96;
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "°÷µ\u0010 ÖXc\u0006P\u0083÷afh/";
                     int var3 = "°÷µ\u0010 ÖXc\u0006P\u0083÷afh/".length();
                     int var0 = 0;

                     label28:
                     while (true) {
                        int var37 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var37, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var10000 = var4;
                        var37 = var1++;
                        var10002 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        var10003 = -1;

                        while (true) {
                           var46 = var10002 ^ var12;
                           switch (var10003) {
                              case 0:
                                 var10000[var37] = var46;
                                 if (var0 >= var3) {
                                    k = var4;
                                    n = new Long[4];
                                    r = b(15384, var12 ^ 3528487913943095395L);
                                    f = Z(var14);
                                    break label38;
                                 }
                                 break;
                              default:
                                 var10000[var37] = var46;
                                 if (var0 < var3) {
                                    continue label28;
                                 }

                                 var2 = "åÂþhe\u00002½$U¯ËÊsp9";
                                 var3 = "åÂþhe\u00002½$U¯ËÊsp9".length();
                                 var0 = 0;
                           }

                           int var39 = var0;
                           var0 += 8;
                           var5 = var2.substring(var39, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var4;
                           var37 = var1++;
                           var10002 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var10003 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var10001] = var46;
                  if (var6 < var9) {
                     continue label38;
                  }

                  var8 = "bÃ\u0019\u0015H\u008f^9xy¶0ôJ¹K";
                  var9 = "bÃ\u0019\u0015H\u008f^9xy¶0ôJ¹K".length();
                  var6 = 0;
            }

            int var28 = var6;
            var6 += 8;
            var11 = var8.substring(var28, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var10;
            var10001 = var7++;
            var10002 = ((long)var11[0] & 255L) << 56
               | ((long)var11[1] & 255L) << 48
               | ((long)var11[2] & 255L) << 40
               | ((long)var11[3] & 255L) << 32
               | ((long)var11[4] & 255L) << 24
               | ((long)var11[5] & 255L) << 16
               | ((long)var11[6] & 255L) << 8
               | (long)var11[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 13468) & 32767;
      if (n[var3] == null) {
         n[var3] = k[var3] ^ var1;
      }

      return n[var3];
   }
}
