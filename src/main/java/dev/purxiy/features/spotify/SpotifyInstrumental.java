package dev.purxiy.features.spotify;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

final class SpotifyInstrumental<S> {
   static final float P = 64.0F;
   static final float w = 1.08F;
   static final dev.purxiy.gfx.font.FontResource T;
   static final long H;
   static final long L;
   static final long m;
   private static final long I;
   private static final long q;
   static final float V = 5.0F;
   static final float C = 0.42F;
   static final float r = 0.5F;
   static final float M = 1.1F;
   final List<SpotifyInstrumental.Inner_m<S>> X = new ArrayList<>();
   private float n;
   private String t = "";
   private List<SpotifyInstrumental.Inner_n> s = List.of();
   @Nullable
   private SpotifyHelper_GQ g;
   private float J = -1.0F;
   private int b = Integer.MIN_VALUE;
   private boolean Z;
   private float U;
   private static final String[] a;
   private static final String[] c;
   private static final long[] d;
   private static final Integer[] e;
   private static final long[] f;
   private static final Long[] h;

   float clock() {
      return this.n;
   }

   void update(@Nullable dev.purxiy.features.spotify.SpotifyHelper_A var1, boolean var2, float var3, int var4, boolean var5, float var6, SpotifyInstrumental.k<S> var7) {
      long var8 = 128612824308353L;
      long var10001 = var8 ^ 106980429140147L;
      int var10 = (int)((var8 ^ 106980429140147L) >>> 48);
      int var11 = (int)((var8 ^ 106980429140147L) << 16 >>> 32);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var8 ^ 31954628616416L;
      var10001 = var8 ^ 24740676476115L;
      int var15 = (int)((var8 ^ 24740676476115L) >>> 32);
      int var16 = (int)((var8 ^ 24740676476115L) << 32 >>> 48);
      int var17 = (int)(var10001 << 48 >>> 48);
      this.n += var3;
      dev.purxiy.features.spotify.SpotifyHelper_A.Inner_u var18 = var1 == null ? null : var1.track();
      if (var2 && var18 != null) {
         String var19 = var18.key() + "|" + var1.lyricsState() + "|" + var1.lyrics().kind();
         if (!var19.equals(this.t)) {
            this.t = var19;
            this.u((short)var10, var11, var12);
            this.b = Integer.MIN_VALUE;
            this.Z = false;
         }

         if (var1.lyrics().synced() && var1.lyricsState() == dev.purxiy.features.spotify.SpotifyHelper_A.Inner_f.h) {
            this.Q(var1, var15, var18, var4, (char)var16, var5, var6, var7, (short)var17);
         } else {
            this.u(var1, var13, var18, var6, var7);
         }
      } else {
         this.u((short)var10, var11, var12);
         this.b = Integer.MIN_VALUE;
         this.t = "";
      }

      SpotifyInstrumental.Inner_m var25 = this.front();
      if (var25 != null && !var7.keeps(var25, var3)) {
         this.X.remove(var25);
         if (var25.Z != null) {
            SpotifyInstrumental.Inner_m var20 = new SpotifyInstrumental.Inner_m(var25.t, var25.K);
            var20.Z = var25.Z;
            var20.q = var25.q;
            var20.U = true;
            var20.j = var25.j;
            var20.D = this.n;
            this.X.add(var20);
         }

         var25.Z = var7.place(var25, this.X);
         var25.q = this.n;
         this.X.add(var25);
      }

      float var26 = 1.0F - (float)Math.exp((double)(-7.0F * var3));
      float var21 = 1.1F * (float)Math.max(1, var4 - 1);

      for (int var22 = this.X.size() - 1; var22 >= 0; var22--) {
         SpotifyInstrumental.Inner_m var23 = this.X.get(var22);
         float var24 = var23.g == 0 ? 1.0F : 0.42F * (float)Math.pow(0.5, (double)(var23.g - 1));
         var23.j = var23.j + (var24 - var23.j) * var26;
         if (var23.g > 0 && !var23.leaving() && this.n - var23.d > var21) {
            var23.D = this.n;
         }

         if (var23.leaving() && this.n - var23.D > dev.purxiy.features.spotify.SpotifyISO88591.leaveTime(var23)) {
            this.X.remove(var22);
         }
      }
   }

   @Nullable
   SpotifyInstrumental.Inner_m<S> front() {
      for (int var1 = this.X.size() - 1; var1 >= 0; var1--) {
         SpotifyInstrumental.Inner_m var2 = this.X.get(var1);
         if (!var2.leaving()) {
            return var2.g == 0 ? var2 : null;
         }
      }

      return null;
   }

   void clear() {
      this.X.clear();
      this.b = Integer.MIN_VALUE;
      this.t = "";
   }

   private void Q(
      dev.purxiy.features.spotify.SpotifyHelper_A var1, int var2, dev.purxiy.features.spotify.SpotifyHelper_A.Inner_u var3, int var4, char var5, boolean var6, float var7, SpotifyInstrumental.k var8, short var9
   ) {
      byte var32 = 0;
      long var10 = (long)var2 << 32 | (long)var5 << 48 >>> 32 | (long)var9 << 48 >>> 48;
      long var10001 = var10 ^ 131718883413088L;
      int var12 = (int)((var10 ^ 131718883413088L) >>> 48);
      int var13 = (int)((var10 ^ 131718883413088L) << 16 >>> 32);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var10 ^ 37596591064731L;
      long var17 = var10 ^ 136355831741524L;
      var10001 = var10 ^ 117949078099230L;
      int var19 = (int)((var10 ^ 117949078099230L) >>> 32);
      int var20 = (int)((var10 ^ 117949078099230L) << 32 >>> 48);
      int var21 = (int)(var10001 << 48 >>> 48);
      this.d(var17, var1.lyrics(), var3.durationMs(), var7);
      byte var22 = 0;
      if (!this.s.isEmpty()) {
         double var23;
         long var33;
         label133: {
            var23 = var1.lyricsTime();
            boolean var10002 = var6;
            if (var22 == 0) {
               if (var6) {
                  var33 = b(9200, 907686043380073145L ^ var10);
                  break label133;
               }

               var10002 = var1.lyrics().wordTimed();
            }

            var33 = var10002 ? b(19200, 3800982820295518797L ^ var10) : b(10968, 1425938605564054424L ^ var10);
         }

         int var25;
         int var10000;
         label127: {
            var25 = this.h(var23 + (double)var33, var19, var20, (short)var21);
            var10000 = var25;
            label126:
            if (var22 == 0) {
               if (var25 >= 0) {
                  SpotifyInstrumental.Inner_n var26 = this.s.get(var25);
                  long var34;
                  var10000 = (var34 = var26.w - var26.s - b(13633, 6725227765953778702L ^ var10)) == 0L ? 0 : (var34 < 0L ? -1 : 1);
                  if (var22 != 0) {
                     break label126;
                  }

                  if (var10000 >= 0) {
                     double var35;
                     var10000 = (var35 = var23 - (double)(var26.s + b(26782, 6894684613496048085L ^ var10))) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
                     var32 = var22;
                     if (var9 < 0) {
                        break label127;
                     }

                     if (var22 != 0) {
                        break label126;
                     }

                     if (var10000 > 0) {
                        var25 = -1;
                     }
                  }
               }

               var10000 = var25;
            }

            var32 = var22;
         }

         if (var9 >= 0) {
            if (var32 == 0) {
               if (var10000 == this.b) {
                  return;
               }

               var10000 = this.b;
            }

            var32 = var22;
         }

         label112: {
            label111: {
               label138: {
                  if (var2 >= 0) {
                     if (var32 == 0) {
                        if (var10000 == a(29788, 8425457711397479990L ^ var10)) {
                           break label138;
                        }

                        var10000 = var25;
                     }

                     var32 = var22;
                  }

                  if (var2 >= 0) {
                     if (var32 != 0) {
                        break label112;
                     }

                     var32 = (byte)(this.b);
                  }

                  if (var9 >= 0) {
                     if (var10000 < var32) {
                        break label111;
                     }

                     var10000 = var25;
                     var32 = var22;
                  }

                  if (var2 > 0) {
                     if (var32 != 0) {
                        break label112;
                     }

                     var32 = (byte)(this.b + 2);
                  }

                  if (var10000 > var32) {
                     break label111;
                  }
               }

               var10000 = 0;
               break label112;
            }

            var10000 = 1;
         }

         SpotifyInstrumental.Inner_n var27;
         label86: {
            label85: {
               int var28 = var10000;
               var27 = var25 >= 0 ? this.s.get(var25) : null;
               byte var29 = var22;
               if (var2 > 0) {
                  if (var22 == 0) {
                     SpotifyInstrumental var30 = this;
                     if (var2 >= 0) {
                        this.b = var25;
                        if (var28 == 0 && var27 != null) {
                           break label85;
                        }

                        var30 = this;
                     }

                     var30.u((short)var12, var13, var14);
                  }

                  var29 = var22;
               }

               if (var29 == 0) {
                  break label86;
               }
            }

            this.V(var4, var15);
         }

         if (var27 != null) {
            this.M(var27, var8);
         }
      }
   }

   private void u(dev.purxiy.features.spotify.SpotifyHelper_A var1, long var2, dev.purxiy.features.spotify.SpotifyHelper_A.Inner_u var4, float var5, SpotifyInstrumental.k var6) {
      long var10001 = var2 ^ 136736025063507L;
      int var7 = (int)((var2 ^ 136736025063507L) >>> 48);
      int var8 = (int)((var2 ^ 136736025063507L) << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var2 ^ 109741414104626L;
      boolean var12 = false;
      if (var1.lyricsState() == dev.purxiy.features.spotify.SpotifyHelper_A.Inner_f.h) {
         SpotifyInstrumental var10000 = this;
         short var14 = 0;
         if (var2 >= 0L) {
            if (true) {
               label37: {
                  boolean var13 = this.Z;
                  if (var2 >= 1L) {
                     if (this.Z) {
                        break label37;
                     }

                     this.Z = true;
                     var13 = false;
                     this.U = this.n;
                     this.u((short)var7, var8, var9);
                     this.M(this.k(var1, var4, var10, var5), var6);
                  }

                  if (!var13) {
                     return;
                  }
               }

               var10000 = this;
            }

            var14 = 0;
         }

         if (var2 >= 1L) {
            if (var14 == 0) {
               if (!(var10000.n - this.U > 5.0F)) {
                  return;
               }

               var10000 = this;
            }

            var14 = (short)var7;
         }

         var10000.u(var14, var8, var9);
      }
   }

   private void M(SpotifyInstrumental.Inner_n var1, SpotifyInstrumental.k<S> var2) {
      SpotifyInstrumental.Inner_m var3 = new SpotifyInstrumental.Inner_m(var1, this.n);
      var3.Z = var2.place(var3, this.X);
      this.X.add(var3);
   }

   private void V(int var1, long var2) {
      SpotifyInstrumental.Inner_m var8 = null;
      Iterator var5 = this.X.iterator();
      byte var4 = 0;

      label73:
      while (true) {
         int var10000 = ((var5.hasNext()) ? 1 : 0);

         while (var10000 != 0) {
            label66: {
               SpotifyInstrumental var10001;
               label65: {
                  label64: {
                     SpotifyInstrumental.Inner_m var6;
                     label76: {
                        label77: {
                           var6 = (SpotifyInstrumental.Inner_m)var5.next();
                           var10000 = var4;
                           if (var2 >= 0L) {
                              label58:
                              if (var4 == 0) {
                                 var8 = var6;
                                 if (var2 >= 1L) {
                                    if (var6.leaving()) {
                                       var10000 = var4;
                                       if (var2 <= 0L) {
                                          continue;
                                       }

                                       if (var4 == 0) {
                                          continue label73;
                                       }
                                    }

                                    var6.g++;
                                    if (var2 < 0L) {
                                       break label58;
                                    }

                                    var8 = var6;
                                 }

                                 var10001 = this;
                                 if (var4 != 0) {
                                    break label65;
                                 }

                                 var8.d = this.n;
                              }

                              var8 = var6;
                              if (var2 < 1L) {
                                 break label77;
                              }

                              var10000 = var6.g;
                           }

                           if (var10000 >= var1) {
                              break label76;
                           }

                           var8 = var6;
                        }

                        if (var4 != 0) {
                           break label64;
                        }

                        if (var8.t.k == SpotifyInstrumental.Inner_a.G) {
                           break label66;
                        }
                     }

                     var8 = var6;
                  }

                  var10001 = this;
               }

               var8.D = var10001.n;
            }

            if (var4 != 0) {
               break;
            }
            continue label73;
         }

         if (var2 >= 0L) {
            return;
         }
      }
   }

   private void u(short var1, int var2, int var3) {
      Iterator var7 = this.X.iterator();
      boolean var6 = false;

      while (var7.hasNext()) {
         boolean var9;
         label25: {
            label24: {
               SpotifyInstrumental.Inner_m var8 = (SpotifyInstrumental.Inner_m)var7.next();
               SpotifyInstrumental.Inner_m var10000 = var8;
               if (!var6) {
                  var9 = var8.leaving();
                  if (var3 < 0) {
                     break label25;
                  }

                  if (var9) {
                     break label24;
                  }

                  var10000 = var8;
               }

               var10000.D = this.n;
            }

            var9 = var6;
         }

         if (var9) {
            break;
         }
      }
   }

   private int h(double var1, int var3, int var4, short var5) {
      boolean var14 = false;
      int var9 = 0;
      boolean var8 = false;
      int var10 = this.s.size() - 1;
      int var11 = -1;

      int var10000;
      while (true) {
         if (var9 <= var10) {
            var10000 = var9;
            int var10001 = var10;
            if (var3 > 0) {
               var10000 = var9 + var10;
               if (var8) {
                  break;
               }

               var10001 = 1;
            }

            label33: {
               label32: {
                  int var12 = var10000 >>> var10001;
                  double var15;
                  var10000 = (var15 = (double)this.s.get(var12).B - var1) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                  if (!var8) {
                     if (var10000 <= 0) {
                        var11 = var12;
                        var14 = var8;
                        if (var5 >= 0) {
                           break label33;
                        }

                        var9 = var12 + 1;
                        if (!var8) {
                           break label32;
                        }
                     }

                     var10000 = var12 - 1;
                  }

                  var10 = var10000;
               }

               var14 = var8;
            }

            if (!var14) {
               continue;
            }
         }

         var10000 = var11;
         break;
      }

      return var10000;
   }
   private void d(long var1, SpotifyHelper_GQ var3, long var4, float var6) {
      long var25 = 0L;
      int var27 = 0;
      SpotifyInstrumental var10000;
      int var10001;
      label140: {
         label139: {
            boolean var7 = false;
            if (this.g == var3) {
               var10000 = this;
               var10001 = 0;
               if (var1 <= 1L) {
                  break label140;
               }

               if (false) {
                  break label139;
               }

               if (this.J == var6) {
                  return;
               }
            }

            this.g = var3;
            this.J = var6;
            var10000 = this;
         }

         var10001 = a(31281, 2388949299114300430L ^ var1);
      }

      var10000.b = var10001;
      List var8 = var3.lines();
      ArrayList var9 = new ArrayList();
      if (var8.isEmpty()) {
         this.s = var9;
      } else {
         label129: {
            long var24 = var4;
            short var28 = 0;
            if (var1 > 1L) {
               if (true) {
                  if (var4 > 0L) {
                     var25 = var4;
                     break label129;
                  }

                  var24 = ((SpotifyHelper_GQ.m)var8.getLast()).startMs();
               }

               var28 = 3647;
            }

            var25 = var24 + b(var28, 2029104000444699434L ^ var1);
         }

         long var10 = var25;
         SpotifySample var12 = SpotifySample.get();
         int var13 = 0;

         label121:
         while (true) {
            Object var26;
            if (var13 < var8.size()) {
               var26 = var8.get(var13);
            } else {
               var26 = this;
               if (var1 > 1L) {
                  this.s = var9;
                  return;
               }
            }

            do {
               label144: {
                  SpotifyHelper_GQ.m var14 = (SpotifyHelper_GQ.m)var26;
                  long var15 = var3.nextStart(var13, var10);
                  long var17;
                  String var19;
                  if (var14.isBreak()) {
                     if (var1 < 1L) {
                        if (true) {
                           continue label121;
                        }
                        break label144;
                     }

                     if (true) {
                        var13++;
                        if (true) {
                           continue label121;
                        }
                        break label144;
                     }

                     var17 = dev.purxiy.features.spotify.SpotifyISO885914.sungEnd(var3, var13, var10);
                     var19 = var12.shown(var14.text());
                  } else {
                     var17 = dev.purxiy.features.spotify.SpotifyISO885914.sungEnd(var3, var13, var10);
                     var19 = var12.shown(var14.text());
                  }

                  SpotifyHelper_GQ.m var20;
                  int var21;
                  label115:
                  while (true) {
                     var20 = var19.equals(var14.text()) ? var14 : new SpotifyHelper_GQ.m(var14.startMs(), var19, List.of(), var14.endMs());

                     for (var21 = var13 + 1; var21 < var8.size(); var21++) {
                        var27 = ((((SpotifyHelper_GQ.m)var8.get(var21)).isBreak()) ? 1 : 0);
                        if (var1 < 1L) {
                           if (var1 < 1L) {
                              if (var27 == 0) {
                                 continue label121;
                              }
                              break label144;
                           }

                           if (var27 == 0) {
                              var13++;
                              if (true) {
                                 continue label121;
                              }
                              break label144;
                           }

                           var17 = dev.purxiy.features.spotify.SpotifyISO885914.sungEnd(var3, var13, var10);
                           var19 = var12.shown(var14.text());
                           continue label115;
                        }

                        var10001 = 0;
                        if (var1 <= 1L) {
                           break label115;
                        }

                        if (false) {
                           var10001 = var8.size();
                           break label115;
                        }

                        if (var27 == 0) {
                           if (var1 >= 1L) {
                              var27 = var21;
                              var10001 = var8.size();
                              break label115;
                           }
                           continue label115;
                        }
                     }

                     if (var1 >= 1L) {
                        var27 = var21;
                        var10001 = var8.size();
                        break;
                     }
                  }

                  long var22 = var27 < var10001 ? ((SpotifyHelper_GQ.m)var8.get(var21)).startMs() : var10;
                  var9.add(layout(SpotifyInstrumental.Inner_a.G, var9.size(), var14.startMs(), var17, var22, var20, var19, var6 * 64.0F, null));
                  var13++;
                  if (true) {
                     continue label121;
                  }
               }

               var26 = this;
            } while (var1 <= 1L);

            this.s = var9;
            return;
         }
      }
   }

   private SpotifyInstrumental.Inner_n k(dev.purxiy.features.spotify.SpotifyHelper_A var1, dev.purxiy.features.spotify.SpotifyHelper_A.Inner_u var2, long var3, float var5) {
      boolean var6 = false;

      String var7 = switch (var1.lyrics().kind()) {
         case I -> {
            int var13 = -805031940 + -28277;
            int var15 = -805031940 + -((char)-24777);
            int var16 = (int)var3;
            yield "Instrumental";
         }
         case g -> {
            int var12 = -805031940 + -28278;
            yield "The lyrics of this song are not synced";
         }
         default -> a(-805031940 + -28279, 805031940 + 17987, (int)var3);
      };
      SpotifySample var8 = SpotifySample.get();
      String var9 = var8.shown(var2.title());
      String var10 = var8.shown(var2.artist());
      String var14;
      if (var10.isEmpty()) {
         var14 = var9;
      } else {
         int var17 = -805031940 + -28280;
         var14 = var9 + " · " + var10;
      }

      String var11 = var14;
      return layout(SpotifyInstrumental.Inner_a.M, -1, 0L, 0L, 0L, null, var11, var5 * 64.0F, dev.purxiy.core.i18n.I18n.tr(var7));
   }

   static SpotifyInstrumental.Inner_n layout(SpotifyInstrumental.Inner_a var0, int var1, long var2, long var4, long var6, @Nullable SpotifyHelper_GQ.m var8, String var9, float var10, @Nullable String var11) {
      long var12 = 97875336781616L;
      long var14 = var12 ^ 27021156736657L;
      int[] var16 = SpotifyHelper_L.spans(var9);
      int var17 = var16.length / 2;
      String[] var18 = new String[var17];
      float[] var19 = new float[var17];
      int[] var20 = new int[var17];

      for (int var21 = 0; var21 < var17; var21++) {
         var18[var21] = var9.substring(var16[var21 * 2], var16[var21 * 2 + 1]);
         var19[var21] = T.measure(var18[var21], 64.0F, 0.0F);
         var20[var21] = var16[var21 * 2];
      }

      float var32 = T.measure(" ", 64.0F, 0.0F);
      int var22 = w(var19, var32, var10, null, var14);
      float var23 = 0.0F;
      float var24 = var10;
      if (var22 > 1) {
         for (int var25 = 0; var25 < 14; var25++) {
            float var26 = (var23 + var24) / 2.0F;
            if (w(var19, var32, var26, null, var14) <= var22) {
               var24 = var26;
            } else {
               var23 = var26;
            }
         }
      }

      int[] var34 = new int[var17];
      var22 = Math.max(1, w(var19, var32, var24, var34, var14));
      String[] var35 = new String[var22];
      float[] var27 = new float[var22];
      float[] var28 = new float[var17];
      StringBuilder[] var29 = new StringBuilder[var22];

      for (int var30 = 0; var30 < var17; var30++) {
         int var31 = var34[var30];
         if (var29[var31] == null) {
            var29[var31] = new StringBuilder();
         } else {
            var29[var31].append(' ');
            var27[var31] += var32;
         }

         var28[var30] = var27[var31];
         var29[var31].append(var18[var30]);
         var27[var31] += var19[var30];
      }

      for (int var36 = 0; var36 < var22; var36++) {
         var35[var36] = var29[var36] == null ? "" : var29[var36].toString();
      }

      long[] var37 = var8 != null ? SpotifyHelper_L.appearAt(var8, var4, var20) : new long[var17];
      return new SpotifyInstrumental.Inner_n(var0, var1, var2, var4, var6, var8, var35, var27, var18, var34, var28, var19, var20, var37, var11);
   }
   private static int w(float[] var0, float var1, float var2, @Nullable int[] var3, long var4) {
      int var7 = 0;
      float var8 = -1.0F;
      byte var6 = 0;
      int var9 = 0;

      label140:
      while (true) {
         if (var9 < var0.length) {
            if (var6 != 0) {
               break;
            }
         } else {
            int var10000 = var0.length;
            if (var4 >= 0L) {
               if (var4 <= 0L) {
                  return var10000 + var6;
               }

               if (var6 != 0) {
                  return var10000 + 1;
               }

               if (var10000 == 0) {
                  return 0;
               }
               break;
            }

            if (var10000 != 0) {
               break;
            }
         }

         int var17;
         do {
            label136: {
               float var10 = var8;
               float var10001 = 0.0F;
               if (var6 == 0) {
                  label149: {
                     float var15;
                     var17 = (var15 = var8 - 0.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
                     if (var4 > 0L) {
                        if (var17 >= 0) {
                           var10 = var8;
                           break label149;
                        }

                        var10 = var0[var9];
                        if (var4 <= 0L) {
                           break label149;
                        }

                        var8 = var10;
                        var17 = var6;
                     }

                     if (var17 == 0) {
                        break label136;
                     }

                     var10 = var8;
                  }

                  if (var4 > 0L) {
                     if (var6 != 0) {
                        var8 = var10;
                        break label136;
                     }

                     var10 = var10 + var1 + var0[var9];
                     var10001 = var2;
                  } else {
                     var10001 = var2;
                  }
               }

               float var16;
               var17 = (var16 = var10 - var10001) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
               if (var4 > 1L) {
                  if (var17 <= 0) {
                     var8 += var1 + var0[var9];
                     if (var4 >= 1L) {
                        if (var6 != 0) {
                           var7++;
                           var8 = var0[var9];
                        }
                     } else {
                        var8 = var0[var9];
                     }
                  } else {
                     var7++;
                     var8 = var0[var9];
                  }
               } else if (var17 != 0) {
                  var7++;
                  var8 = var0[var9];
               }
            }

            if (var4 > 1L) {
               if (var6 == 0) {
                  if (var3 != null) {
                     var3[var9] = var7;
                     var9++;
                     if (var6 == 0) {
                        continue label140;
                     }
                  } else {
                     var9++;
                     if (var6 == 0) {
                        continue label140;
                     }
                  }
               } else {
                  var3[var9] = var7;
                  var9++;
                  if (var6 == 0) {
                     continue label140;
                  }
               }
            } else {
               var3[var6] = var7;
               var9++;
               if (var6 == 0) {
                  continue label140;
               }
            }

            var17 = var0.length;
            if (var4 >= 0L) {
               if (var4 <= 0L) {
                  return var17 + var6;
               }

               if (var6 != 0) {
                  return var17 + 1;
               }

               if (var17 == 0) {
                  return 0;
               }

               return var7 + 1;
            }
         } while (var17 == 0);

         return var7 + 1;
      }

      return var7 + 1;
   }
   static {
      String[] var19 = new String[4];
      int var17 = 0;
      String var16 = "a\u0016î\u001e9RH\u000fR«\u0003\u0087º\u0002\u0005`V(\u0017iùD¶\u0003\u0088\bp";
      int var18 = "a\u0016î\u001e9RH\u000fR«\u0003\u0087º\u0002\u0005`V(\u0017iùD¶\u0003\u0088\bp".length();
      char var15 = 23;
      int var23 = -1;

      label80:
      while (true) {
         String var10000 = var16.substring(++var23, var23 + var15);
         int var10001 = -1;

         while (true) {
            char[] var41;
            label75: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var20 = 0;
               var41 = var27;
               int _vf_len_1 = var10003;
               char[] var51;
               int var10004;
               if (var10003 <= 1) {
                  var51 = var27;
                  var10004 = var20;
               } else {
                  var41 = var27;
                  _vf_len_1 = var10003;
                  if (var10003 <= var20) {
                     break label75;
                  }

                  var51 = var27;
                  var10004 = var20;
               }

               while (true) {
                  var51[var10004] = (char)(var51[var10004] ^ switch (var20 % 7) {
                     case 0 -> 19;
                     case 1 -> 3;
                     case 2 -> 7;
                     case 3 -> 82;
                     case 4 -> 89;
                     case 5 -> 72;
                     default -> 123;
                  });
                  var20++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var51 = var41;
                  } else {
                     if (_vf_len_1 <= var20) {
                        break;
                     }

                     var51 = var41;
                     var10004 = var20;
                  }
               }
            }

            String var58 = new String(var41).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var58;
                  if ((var23 += var15) >= var18) {
                     a = var19;
                     c = new String[4];
                     long var6 = 48464670955793L;
                     long[] var12 = new long[2];
                     int var9 = 0;
                     String var10 = "òßä·è\u001cyuÿÆ«\u0001Å9÷\u0019";
                     int var11 = "òßä·è\u001cyuÿÆ«\u0001Å9÷\u0019".length();
                     int var8 = 0;

                     do {
                        int var34 = var8;
                        var8 += 8;
                        byte[] var13 = var10.substring(var34, var8).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var34 = var9++;
                        long var62 = (
                              ((long)var13[0] & 255L) << 56
                                 | ((long)var13[1] & 255L) << 48
                                 | ((long)var13[2] & 255L) << 40
                                 | ((long)var13[3] & 255L) << 32
                                 | ((long)var13[4] & 255L) << 24
                                 | ((long)var13[5] & 255L) << 16
                                 | ((long)var13[6] & 255L) << 8
                                 | (long)var13[7] & 255L
                           )
                           ^ var6;
                        byte var59 = -1;
                        var12[var34] = var62;
                     } while (var8 < var11);

                     d = var12;
                     e = new Integer[2];
                     long[] var4 = new long[10];
                     int var1 = 0;
                     String var2 = "\u001d^\u0091\u008a\u0015õr±\f\u0098ñÈÚÏ\u009fòK4?DÓdd'_®\u0099M48ßRn\nVâ\u009b\u00adeõ4¿\u0083Ñüãõ`?Cn×aiéÆ]T\u0081h\u001a´\u0092)";
                     int var3 = "\u001d^\u0091\u008a\u0015õr±\f\u0098ñÈÚÏ\u009fòK4?DÓdd'_®\u0099M48ßRn\nVâ\u009b\u00adeõ4¿\u0083Ñüãõ`?Cn×aiéÆ]T\u0081h\u001a´\u0092)"
                        .length();
                     int var0 = 0;

                     label49:
                     while (true) {
                        int var36 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var36, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var25 = var4;
                        var36 = var1++;
                        long var47 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var60 = -1;

                        while (true) {
                           long var64 = var47 ^ var6;
                           switch (var60) {
                              case 0:
                                 var25[var36] = var64;
                                 if (var0 >= var3) {
                                    f = var4;
                                    h = new Long[10];
                                    I = b(21982, var6 ^ 2116288897170631637L);
                                    m = b(21955, var6 ^ 4558609119160429518L);
                                    H = b(23444, var6 ^ 7929245625213609371L);
                                    q = b(21482, var6 ^ 5419025816470449635L);
                                    L = b(23444, var6 ^ 7929245625213609371L);
                                    T = dev.purxiy.gfx.font.FontInterRegular.BOLD;
                                    break label80;
                                 }
                                 break;
                              default:
                                 var25[var36] = var64;
                                 if (var0 < var3) {
                                    continue label49;
                                 }

                                 var2 = "\u0013É½ö5Ù\u0014µ\u001c(á8ËÍ/}";
                                 var3 = "\u0013É½ö5Ù\u0014µ\u001c(á8ËÍ/}".length();
                                 var0 = 0;
                           }

                           int var38 = var0;
                           var0 += 8;
                           var5 = var2.substring(var38, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var25 = var4;
                           var36 = var1++;
                           var47 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var60 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var19[var17++] = var58;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label80;
                  }

                  var16 = "\u0081tFk\u001eàÂ¸\u009aÏ£Ö&p%ÐÓ\u0006%\u0003\u0081Sbw\u0087®\u0002\u0011`Ô(GióD÷n&\"î\b`&¾TçÕß\u0095Q¼";
                  var18 = "\u0081tFk\u001eàÂ¸\u009aÏ£Ö&p%ÐÓ\u0006%\u0003\u0081Sbw\u0087®\u0002\u0011`Ô(GióD÷n&\"î\b`&¾TçÕß\u0095Q¼".length();
                  var15 = '\f';
                  var23 = -1;
            }

            var10000 = var16.substring(++var23, var23 + var15);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -31274) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 148;
            case 1 -> 99;
            case 2 -> 39;
            case 3 -> 215;
            case 4 -> 97;
            case 5 -> 211;
            case 6 -> 210;
            case 7 -> 234;
            case 8 -> 91;
            case 9 -> 107;
            case 10 -> 138;
            case 11 -> 52;
            case 12 -> 29;
            case 13 -> 140;
            case 14 -> 75;
            case 15 -> 158;
            case 16 -> 70;
            case 17 -> 44;
            case 18 -> 161;
            case 19 -> 98;
            case 20 -> 2;
            case 21 -> 11;
            case 22 -> 160;
            case 23 -> 128;
            case 24 -> 184;
            case 25 -> 82;
            case 26 -> 57;
            case 27 -> 143;
            case 28 -> 181;
            case 29 -> 93;
            case 30 -> 23;
            case 31 -> 178;
            case 32 -> 41;
            case 33 -> 244;
            case 34 -> 42;
            case 35 -> 233;
            case 36 -> 137;
            case 37 -> 116;
            case 38 -> 51;
            case 39 -> 239;
            case 40 -> 222;
            case 41 -> 102;
            case 42 -> 217;
            case 43 -> 96;
            case 44 -> 154;
            case 45 -> 212;
            case 46 -> 155;
            case 47 -> 15;
            case 48 -> 183;
            case 49 -> 185;
            case 50 -> 63;
            case 51 -> 21;
            case 52 -> 240;
            case 53 -> 127;
            case 54 -> 4;
            case 55 -> 125;
            case 56 -> 253;
            case 57 -> 142;
            case 58 -> 238;
            case 59 -> 45;
            case 60 -> 223;
            case 61 -> 83;
            case 62 -> 196;
            case 63 -> 0;
            case 64 -> 205;
            case 65 -> 199;
            case 66 -> 104;
            case 67 -> 114;
            case 68 -> 12;
            case 69 -> 236;
            case 70 -> 194;
            case 71 -> 188;
            case 72 -> 103;
            case 73 -> 120;
            case 74 -> 9;
            case 75 -> 6;
            case 76 -> 61;
            case 77 -> 132;
            case 78 -> 1;
            case 79 -> 213;
            case 80 -> 106;
            case 81 -> 76;
            case 82 -> 134;
            case 83 -> 153;
            case 84 -> 247;
            case 85 -> 123;
            case 86 -> 122;
            case 87 -> 252;
            case 88 -> 133;
            case 89 -> 165;
            case 90 -> 109;
            case 91 -> 68;
            case 92 -> 78;
            case 93 -> 136;
            case 94 -> 228;
            case 95 -> 197;
            case 96 -> 224;
            case 97 -> 203;
            case 98 -> 201;
            case 99 -> 67;
            case 100 -> 58;
            case 101 -> 156;
            case 102 -> 40;
            case 103 -> 124;
            case 104 -> 126;
            case 105 -> 174;
            case 106 -> 66;
            case 107 -> 121;
            case 108 -> 32;
            case 109 -> 230;
            case 110 -> 232;
            case 111 -> 245;
            case 112 -> 22;
            case 113 -> 60;
            case 114 -> 216;
            case 115 -> 112;
            case 116 -> 130;
            case 117 -> 55;
            case 118 -> 14;
            case 119 -> 3;
            case 120 -> 131;
            case 121 -> 193;
            case 122 -> 180;
            case 123 -> 225;
            case 124 -> 33;
            case 125 -> 25;
            case 126 -> 30;
            case 127 -> 254;
            case 128 -> 5;
            case 129 -> 251;
            case 130 -> 129;
            case 131 -> 17;
            case 132 -> 186;
            case 133 -> 190;
            case 134 -> 235;
            case 135 -> 151;
            case 136 -> 202;
            case 137 -> 38;
            case 138 -> 73;
            case 139 -> 172;
            case 140 -> 248;
            case 141 -> 37;
            case 142 -> 163;
            case 143 -> 43;
            case 144 -> 95;
            case 145 -> 150;
            case 146 -> 187;
            case 147 -> 162;
            case 148 -> 177;
            case 149 -> 192;
            case 150 -> 249;
            case 151 -> 59;
            case 152 -> 110;
            case 153 -> 220;
            case 154 -> 64;
            case 155 -> 229;
            case 156 -> 88;
            case 157 -> 89;
            case 158 -> 164;
            case 159 -> 100;
            case 160 -> 86;
            case 161 -> 135;
            case 162 -> 255;
            case 163 -> 170;
            case 164 -> 119;
            case 165 -> 145;
            case 166 -> 111;
            case 167 -> 62;
            case 168 -> 195;
            case 169 -> 237;
            case 170 -> 90;
            case 171 -> 81;
            case 172 -> 13;
            case 173 -> 146;
            case 174 -> 101;
            case 175 -> 231;
            case 176 -> 105;
            case 177 -> 221;
            case 178 -> 84;
            case 179 -> 147;
            case 180 -> 227;
            case 181 -> 7;
            case 182 -> 214;
            case 183 -> 200;
            case 184 -> 113;
            case 185 -> 179;
            case 186 -> 115;
            case 187 -> 53;
            case 188 -> 49;
            case 189 -> 198;
            case 190 -> 69;
            case 191 -> 176;
            case 192 -> 36;
            case 193 -> 208;
            case 194 -> 92;
            case 195 -> 171;
            case 196 -> 250;
            case 197 -> 26;
            case 198 -> 8;
            case 199 -> 241;
            case 200 -> 31;
            case 201 -> 219;
            case 202 -> 209;
            case 203 -> 65;
            case 204 -> 94;
            case 205 -> 85;
            case 206 -> 48;
            case 207 -> 79;
            case 208 -> 118;
            case 209 -> 242;
            case 210 -> 28;
            case 211 -> 56;
            case 212 -> 19;
            case 213 -> 173;
            case 214 -> 24;
            case 215 -> 34;
            case 216 -> 175;
            case 217 -> 191;
            case 218 -> 246;
            case 219 -> 168;
            case 220 -> 47;
            case 221 -> 18;
            case 222 -> 204;
            case 223 -> 16;
            case 224 -> 80;
            case 225 -> 149;
            case 226 -> 72;
            case 227 -> 169;
            case 228 -> 46;
            case 229 -> 77;
            case 230 -> 20;
            case 231 -> 159;
            case 232 -> 207;
            case 233 -> 50;
            case 234 -> 35;
            case 235 -> 167;
            case 236 -> 152;
            case 237 -> 157;
            case 238 -> 10;
            case 239 -> 243;
            case 240 -> 108;
            case 241 -> 87;
            case 242 -> 71;
            case 243 -> 226;
            case 244 -> 141;
            case 245 -> 27;
            case 246 -> 74;
            case 247 -> 218;
            case 248 -> 206;
            case 249 -> 166;
            case 250 -> 54;
            case 251 -> 117;
            case 252 -> 139;
            case 253 -> 189;
            case 254 -> 182;
            default -> 144;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5176;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 10010) & 32767;
      if (h[var3] == null) {
         h[var3] = f[var3] ^ var1;
      }

      return h[var3];
   }

   static enum Inner_a {
      G(),
      M;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[2];
         int var4 = 0;
         String var3 = " %\u001d\u0018\u0007!)\u0000\u000e\u0003\u0001k";
         int var5 = " %\u001d\u0018\u0007!)\u0000\u000e\u0003\u0001k".length();
         char var2 = 4;
         int var1 = -1;

         while (true) {
            char[] var18;
            label39: {
               char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var18 = var10001;
               int var12 = var10003;
               char[] var25;
               int var10004;
               if (var10003 <= 1) {
                  var25 = var10001;
                  var10004 = var6;
               } else {
                  var18 = var10001;
                  var12 = var10003;
                  if (var10003 <= var6) {
                     break label39;
                  }

                  var25 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var25[var10004] = (char)(var25[var10004] ^ switch (var6 % 7) {
                     case 0 -> 108;
                     case 1 -> 108;
                     case 2 -> 83;
                     case 3 -> 93;
                     case 4 -> 66;
                     case 5 -> 70;
                     default -> 46;
                  });
                  var6++;
                  if (var12 == 0) {
                     var10004 = var12;
                     var25 = var18;
                  } else {
                     if (var12 <= var6) {
                        break;
                     }

                     var25 = var18;
                     var10004 = var6;
                  }
               }
            }

            String var32 = new String(var18).intern();
            byte var16 = -1;
            var0[var4++] = var32;
            if ((var1 += var2) >= var5) {


               break _vf_static;
            }

            var2 = var3.charAt(var1);
         }
      
         }
      }
   }

   interface k<S> {
      S place(SpotifyInstrumental.Inner_m<S> var1, List<SpotifyInstrumental.Inner_m<S>> var2);

      boolean keeps(SpotifyInstrumental.Inner_m<S> var1, float var2);
   }

   static final class Inner_m<S> {
      final SpotifyInstrumental.Inner_n t;
      @Nullable
      S Z;
      final float K;
      float q = Float.NaN;
      float D = Float.NaN;
      boolean U;
      int g;
      float j = 1.0F;
      float d;
      boolean C;

      Inner_m(SpotifyInstrumental.Inner_n var1, float var2) {
         this.t = var1;
         this.K = var2;
      }

      boolean leaving() {
         return !Float.isNaN(this.D);
      }
   }

   static final class Inner_n {
      final SpotifyInstrumental.Inner_a k;
      final int x;
      final long B;
      final long s;
      final long w;
      @Nullable
      final SpotifyHelper_GQ.m h;
      final String[] U;
      final float[] i;
      final String[] o;
      final int[] Q;
      final float[] E;
      final float[] W;
      final int[] A;
      final long[] F;
      final long j;
      @Nullable
      final String l;
      final float c;
      final float C;

      Inner_n(
         SpotifyInstrumental.Inner_a var1,
         int var2,
         long var3,
         long var5,
         long var7,
         @Nullable SpotifyHelper_GQ.m var9,
         String[] var10,
         float[] var11,
         String[] var12,
         int[] var13,
         float[] var14,
         float[] var15,
         int[] var16,
         long[] var17,
         @Nullable String var18
      ) {
         this.j = var9 != null && var9.wordTimed() ? 110L : 110L;
         this.k = var1;
         this.x = var2;
         this.B = var3;
         this.s = var5;
         this.w = var7;
         this.h = var9;
         this.U = var10;
         this.i = var11;
         this.o = var12;
         this.Q = var13;
         this.E = var14;
         this.W = var15;
         this.A = var16;
         this.F = var17;
         this.l = var18;
         float var19 = 0.0F;

         for (float var23 : var11) {
            var19 = Math.max(var19, var23);
         }

         this.c = Math.max(var19, var18 != null ? SpotifyInstrumental.T.measure(var18, 29.44F, 0.0F) : 0.0F) / 64.0F;
         this.C = (float)var10.length * 1.08F + (var18 != null ? 0.62F : 0.0F);
      }
   }
}
