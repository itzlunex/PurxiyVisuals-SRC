package dev.purxiy.features.nick;

import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedDeque;
import javax.annotation.Nullable;

final class NickISO885912 {
   private static final int g;
   private static final int o;
   private static final int j = 0;
   private static final int b = 1;
   private static final int r;
   private static final ConcurrentLinkedDeque<NickISO885912> h;
   int[] N = new int[64];
   int[] W = new int[64];
   Object[] V = new Object[64];
   private Object[] M = new Object[64];
   private int[] F = new int[64];
   private boolean z;
   int D;
   private final NickISO885914.l y = new NickISO885914.l();
   int[] A = new int[64];
   int[] q = new int[64];
   NickISO88591[] K = new NickISO88591[64];
   int U;

   static NickISO885912 acquire() {
      NickISO885912 var0 = h.poll();
      return var0 != null ? var0 : new NickISO885912();
   }

   void release() {
      Arrays.fill(this.V, 0, this.D, null);
      Arrays.fill(this.M, 0, this.D, null);
      Arrays.fill(this.K, 0, this.U, null);
      this.y.clear();
      this.D = 0;
      this.U = 0;
      this.z = false;
      if (this.N.length <= 4096 && this.A.length <= 4096) {
         ConcurrentLinkedDeque var1 = h;
         if (var1.size() < 8) {
            var1.push(this);
         }
      }
   }

   void add(int var1, int var2, @Nullable Object var3, @Nullable Object var4) {
      if (this.D == this.N.length) {
         int var5 = this.D * 2;
         this.N = Arrays.copyOf(this.N, var5);
         this.W = Arrays.copyOf(this.W, var5);
         this.V = Arrays.copyOf(this.V, var5);
         this.M = Arrays.copyOf(this.M, var5);
         this.F = Arrays.copyOf(this.F, var5);
      }

      this.N[this.D] = var2;
      this.W[this.D] = var1;
      this.V[this.D] = var3;
      this.M[this.D] = var4;
      this.F[this.D] = NickHelper_A.fold(var2);
      this.z |= var4 != null;
      this.D++;
   }

   boolean run(NickISO885914 var1) {
      long var2 = 3805978262154L;
      long var10001 = var2 ^ 64442663788247L;
      int var4 = (int)((var2 ^ 64442663788247L) >>> 32);
      int var5 = (int)((var2 ^ 64442663788247L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      if (this.D < var1.minLength()) {
         return false;
      } else {
         var1.find(this.N, this.F, this.z ? this.M : null, this.D, this.y);
         boolean var7 = false;

         for (int var8 = 0; var8 < this.y.o; var8++) {
            var7 |= this.y.I[var8].alias() != null;
         }

         if (var7) {
            this.y(var4, (short)var5, (short)var6);
         }

         return var7;
      }
   }
   private void y(int var1, short var2, short var3) {
      NickISO885912 var17 = null;
      long var4 = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 84866274169086L;
      long var8 = var4 ^ 44136604822538L;
      this.U = 0;
      int var11 = 0;
      int var12 = 0;
      byte var10 = 0;

      label117:
      while (true) {
         int var10000 = var12;

         while (true) {
            label113:
            if (var10000 < this.D) {
               var10000 = var11;
               int var10001 = var10;
               if (var3 >= 0) {
                  if (var10 == 0) {
                     if (var11 >= this.y.o) {
                        var17 = this;
                        break label113;
                     }

                     var17 = this;
                     if (var3 <= 0) {
                        this.w(var10, var12, var6, null);
                        var12++;
                        if (var10 == 0) {
                           break;
                        }

                        if (var3 > 0) {
                           return;
                        }

                        var17 = this;
                        break label113;
                     }

                     if (var10 != 0) {
                        break label113;
                     }

                     var10000 = this.y.p[var11];
                     var10001 = var12;
                  } else {
                     var10001 = var12;
                  }
               }

               if (var10000 == var10001) {
                  label78: {
                     label130: {
                        int var13 = this.y.P[var11];
                        NickISO885914.v var14 = this.y.I[var11++];
                        if (var14.alias() != null) {
                           this.X(var14, var8, var14.alias(), var12, var13);
                        } else {
                           int var15 = var12;

                           label75:
                           while (true) {
                              if (var15 < var13) {
                                 this.w(this.N[var15], var15, var6, null);
                                 var10000 = var10;
                                 if (var3 <= 0) {
                                    break label78;
                                 }

                                 if (var10 != 0) {
                                    break label130;
                                 }

                                 var15++;
                                 if (var10 == 0) {
                                    continue;
                                 }
                              }

                              while (var1 <= 0) {
                                 var10000 = var10;
                                 if (var3 <= 0) {
                                    break label78;
                                 }

                                 if (var10 != 0) {
                                    break label130;
                                 }

                                 var15++;
                                 if (var10 == 0) {
                                    continue label75;
                                 }
                              }

                              if (var2 <= 0) {
                                 var12 = var10;
                                 break label130;
                              }

                              if (var10 != 0) {
                                 this.X(var14, var8, var14.alias(), var12, var13);
                              }
                              break;
                           }
                        }

                        var12 = var13;
                     }

                     var10000 = var10;
                  }

                  if (var3 <= 0) {
                     continue;
                  }

                  if (var10000 == 0) {
                     break;
                  }
               }

               var17 = this;
            } else {
               if (var3 > 0) {
                  return;
               }

               var17 = this;
            }

            while (true) {
               var17.w(this.N[var12], var12, var6, null);
               var12++;
               if (var10 == 0) {
                  continue label117;
               }

               if (var3 > 0) {
                  return;
               }

               var17 = this;
            }
         }
      }
   }

   private void X(NickISO885914.v var1, long var2, NickISO885913 var4, int var5, int var6) {
      long var7 = var2 ^ 58718119084286L;
      long var9 = var2 ^ 6762258370219L;
      long var11 = var2 ^ 111098498317556L;
      int var14 = this.T(var7, var5, var6);
      byte var13 = 0;
      int var10000 = var14;
      if (var13 == 0) {
         var10000 = var14 == 1 ? 0 : this.o(var1, var5, var6, var9);
      }

      int var15 = var10000;
      int var16 = var4.length();
      int var17 = var6 - var5;
      int var18 = 0;

      while (var18 < var16) {
         label53: {
            int var19;
            label61: {
               var19 = var4.y[var18];
               var10000 = var15;
               byte var10001 = var13;
               if (var2 > 0L) {
                  if (var13 == 0) {
                     if (var15 == 1) {
                        var19 = Character.toUpperCase(var19);
                        if (var2 <= 1L) {
                           break label53;
                        }

                        if (var13 == 0) {
                           break label61;
                        }
                     }

                     var10000 = var15;
                  }

                  var10001 = var13;
               }

               label62: {
                  if (var2 > 1L) {
                     if (var10001 != 0) {
                        break label62;
                     }

                     var10001 = 2;
                  }

                  if (var10000 != var10001) {
                     break label61;
                  }

                  var10000 = Character.toLowerCase(var19);
               }

               var19 = var10000;
            }

            this.w(NickHelper_A.restyle(var19, var14), var5 + (int)((long)var18 * (long)var17 / (long)var16), var11, var4.paint(var18));
         }

         var18++;
         if (var13 != 0) {
            break;
         }
      }
   }
   private int T(long var1, int var3, int var4) {
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = var3;
      byte var5 = 0;

      int var10;
      int var10001;
      label122:
      while (true) {
         label120:
         if (var9 < var4) {
            NickISO885912 var10000 = this;
            if (var5 == 0) {
               var10 = this.N[var9];
               var10001 = var5;
               if (var1 < 0L) {
                  break;
               }

               if (var5 != 0) {
                  var10001 = var8;
                  break;
               }

               byte var11 = ((NickHelper_A.ignorable(var10)) ? (byte)1 : (byte)0);
               if (var1 >= 1L) {
                  if (var11 != 0) {
                     var11 = var5;
                     if (var1 > 1L) {
                        if (var5 == 0) {
                           var9++;
                           if (var5 == 0) {
                              continue;
                           }
                           break label120;
                        }

                        var8++;
                        var11 = var5;
                     }
                  } else {
                     var8++;
                     var11 = var5;
                  }
               }

               if (var1 < 1L) {
                  if (var11 == 0) {
                     continue;
                  }
                  break label120;
               }

               if (var11 != 0) {
                  if (var5 == 0) {
                     continue;
                  }
                  break label120;
               }

               var10000 = this;
            }

            label81: {
               label80: {
                  var10 = var10000.N[var9];
                  if (var1 >= 0L) {
                     switch (NickHelper_A.variant(var10)) {
                        case 1:
                           var6++;
                           if (var1 <= 0L) {
                              break label81;
                           }

                           var10 = var5;
                           break;
                        case 2:
                           break label80;
                        default:
                           break label81;
                     }
                  }

                  if (var10 == 0) {
                     break label81;
                  }
               }

               var7++;
            }

            var9++;
            if (var5 == 0) {
               continue;
            }
         }

         while (var1 < 1L) {
            var9++;
            if (var5 == 0) {
               continue label122;
            }
         }

         if (var1 <= 0L) {
            return var6 > var5 ? 2 : 0;
         }

         if (var5 != 0) {
            return var6 > var8 ? 2 : 0;
         }

         var10 = var6 * 2;
         var10001 = var8;
         break;
      }

      if (var1 > 0L) {
         if (var10 > var10001) {
            return 1;
         }

         var10 = var7;
         var10001 = var5;
      }

      if (var1 >= 1L) {
         if (var10001 != 0) {
            return var10;
         }

         var10001 = 2;
      }

      return var10 * var10001 > var8 ? 2 : 0;
   }

   private int o(NickISO885914.v var1, int var2, int var3, long var4) {
      byte var7 = 0;
      byte var8 = 0;
      boolean var6 = false;
      int var9 = var2;

      byte var11;
      boolean var10001;
      label81: {
         label80: {
            while (true) {
               if (var9 < var3) {
                  int var10 = NickHelper_A.plain(this.N[var9]);
                  boolean var10000 = var6;
                  if (var4 >= 1L) {
                     var7 |= (Character.isUpperCase(var10) ? 1 : 0);
                     if (var6) {
                        break;
                     }

                     var8 |= (Character.isLowerCase(var10) ? 1 : 0);
                     var10000 = var6;
                     var9++;
                  }

                  if (!var10000) {
                     continue;
                  }
               }

               if (var4 > 0L) {
                  var11 = var7;
                  if (var6) {
                     break label80;
                  }

                  if (var7 != 0) {
                     var11 = var8;
                     if (var6) {
                        break label80;
                     }

                     if (var8 == 0) {
                        var11 = ((var1.hasLower()) ? (byte)1 : (byte)0);
                        var10001 = var6;
                        if (var4 <= 1L) {
                           break label81;
                        }

                        if (var6) {
                           break label80;
                        }

                        if (var11 != 0) {
                           return 1;
                        }
                     }
                  }
               }
               break;
            }

            var11 = var8;
         }

         var10001 = var6;
      }

      if (var4 >= 1L) {
         if (!var10001) {
            if (var11 == 0) {
               return 0;
            }

            var11 = var7;
         }

         var10001 = var6;
      }

      if (var4 >= 1L) {
         if (!var10001) {
            if (var11 != 0) {
               return 0;
            }

            var11 = ((var1.hasUpper()) ? (byte)1 : (byte)0);
         }

         var10001 = var6;
      }

      if (var10001) {
         return var11;
      } else {
         return var11 != 0 ? 2 : 0;
      }
   }

   private void w(int var1, int var2, @Nullable long var3, NickISO88591 var5) {
      boolean var6 = false;
      if (var3 > 0L) {
         label15: {
            int var10000 = this.U;
            if (var3 > 1L) {
               if (this.U != this.A.length) {
                  break label15;
               }

               var10000 = this.U * 2;
            }

            int var7 = var10000;
            this.A = Arrays.copyOf(this.A, var7);
            this.q = Arrays.copyOf(this.q, var7);
            this.K = Arrays.copyOf(this.K, var7);
         }

         this.A[this.U] = var1;
         this.q[this.U] = var2;
         this.K[this.U] = var5;
         this.U++;
      }
   }

   String output() {
      return new String(this.A, 0, this.U);
   }

   String input() {
      return new String(this.N, 0, this.D);
   }

   static {
      long var1 = 10577949980598L;
      long[] var0 = new long[3];
      int var4 = 0;
      String var5 = "\u000bÂÃ@Þów´\u0013U´¿Þówö¦T\u0002\u0093Þóg¶";
      int var6 = "\u000bÂÃ@Þów´\u0013U´¿Þówö¦T\u0002\u0093Þóg¶".length();
      int var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var10001, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var4++;
         long var10004 = (
               ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L
            )
            ^ var1;
         byte var10003 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      r = (int)var0[0];
      g = (int)var0[1];
      o = (int)var0[2];
      h = new ConcurrentLinkedDeque<>();
   }
}
