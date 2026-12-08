package dev.purxiy.features.spotify;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.PointerByReference;
import java.util.Locale;
import javax.annotation.Nullable;

final class SpotifyRequestAsync {
   private static final String x;
   private static final Memory w;
   private static final long k;
   private static final long a;
   private static final long N;
   private static final long r;
   private static final int d;
   @Nullable
   private Pointer i;
   @Nullable
   private Pointer O;
   private String A = "";
   private boolean T = true;
   private long h;
   private long l;
   private long X;
   private int H;
   private String m = "";
   private String b = "";
   private String M = "";
   private long L;
   private boolean B;
   private int c;
   private long p = -1L;
   private long G = -1L;
   private SpotifyISO885916.g Y = SpotifyISO885916.g.V;
   @Nullable
   byte[] U;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] j;
   private static final long[] n;
   private static final Long[] o;

   boolean open() {
      return this.i != null;
   }

   void start() throws SpotifyRoInitialize.Inner_b {
      dev.purxiy.features.spotify.SpotifyRoInitialize.initThread();
      Pointer var3 = dev.purxiy.features.spotify.SpotifyRoInitialize.activationFactory("Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager", w);

      try {
         Pointer var4 = dev.purxiy.features.spotify.SpotifyRoInitialize.getRequired(var3, 6, "RequestAsync");
         Pointer var5 = dev.purxiy.features.spotify.SpotifyRoInitialize.awaitObject(var4, 5000L, "RequestAsync");
         if (var5 == null) {
            throw new SpotifyRoInitialize.Inner_b("RequestAsync returned null", -2147467259);
         }

         this.i = var5;
      } finally {
         dev.purxiy.features.spotify.SpotifyRoInitialize.release(var3);
      }
   }

   void close() {
      long var1 = 112424355241166L;
      long var3 = var1 ^ 82158299769730L;
      this.d(var3);
      dev.purxiy.features.spotify.SpotifyRoInitialize.release(this.i);
      this.i = null;
   }

   private void d(long var1) {
      dev.purxiy.features.spotify.SpotifyRoInitialize.release(this.O);
      this.O = null;
      this.A = "";
      this.m = this.b = this.M = "";
      this.p = b(23206, 3274780404096447841L ^ var1);
      this.H = 0;
      this.B = false;
   }

   @Nullable
   SpotifyISO885916 poll(boolean var1, boolean var2) throws SpotifyRoInitialize.Inner_b {
      long var3 = 101681144826223L;
      long var5 = var3 ^ 106180546463184L;
      long var7 = var3 ^ 136337954259504L;
      long var9 = var3 ^ 56857093147569L;
      Pointer var11 = this.i;
      if (var11 == null) {
         return null;
      } else {
         long var12 = System.nanoTime();
         if (var1 != this.T) {
            this.T = var1;
            this.h = 0L;
         }

         if (this.O == null || var2 || var12 - this.h > 1000000000L) {
            this.h = var12;
            this.B(var11, var5);
         }

         Pointer var14 = this.O;
         if (var14 == null) {
            return null;
         } else {
            Pointer var15 = dev.purxiy.features.spotify.SpotifyRoInitialize.getRequired(var14, 8, a(2089124730 - (char)-10722, 2089124730 - (char)-6359, (int)var3));

            long var16;
            long var18;
            long var20;
            long var22;
            try {
               var16 = dev.purxiy.features.spotify.SpotifyRoInitialize.getLong(var15, 6, a(2089124730 - (char)-10697, -2089124730 - -((char)-20924), (int)var3));
               var18 = dev.purxiy.features.spotify.SpotifyRoInitialize.getLong(var15, 7, a(2089124730 - (char)-10753, -2089124730 - -((char)-22164), (int)var3));
               var20 = dev.purxiy.features.spotify.SpotifyRoInitialize.getLong(var15, 10, a(2089124730 - (char)-10728, -2089124730 - -((char)-23661), (int)var3));
               var22 = dev.purxiy.features.spotify.SpotifyRoInitialize.getLong(var15, 11, a(2089124730 - (char)-10755, 2089124730 - (char)-30666, (int)var3));
            } finally {
               dev.purxiy.features.spotify.SpotifyRoInitialize.release(var15);
            }

            long var24 = dev.purxiy.features.spotify.SpotifyRoInitialize.preciseFileTime();
            long var26 = System.nanoTime();
            Pointer var28 = dev.purxiy.features.spotify.SpotifyRoInitialize.getRequired(var14, 9, a(2089124730 - (char)-10695, 2089124730 - (char)-30124, (int)var3));

            SpotifyISO885916.g var29;
            int var30;
            int var31;
            try {
               var29 = SpotifyISO885916.g.of(dev.purxiy.features.spotify.SpotifyRoInitialize.getInt(var28, 7, a(2089124730 - (char)-10743, 2089124730 - (char)-9360, (int)var3)));
               var30 = dev.purxiy.features.spotify.SpotifyRoInitialize.getReferenceInt(var28, 9, a(2089124730 - (char)-10701, -2089124730 - -((char)-31159), (int)var3), -1);
               var31 = dev.purxiy.features.spotify.SpotifyRoInitialize.getReferenceBoolean(var28, 11, a(2089124730 - (char)-10709, -2089124730 - -((char)-23145), (int)var3));
               if (var2 || var12 - this.l > 500000000L) {
                  this.l = var12;
                  this.H = o(var9, var28);
               }
            } finally {
               dev.purxiy.features.spotify.SpotifyRoInitialize.release(var28);
            }

            long var32 = var18 - var16;
            long var34 = (var20 - var16) / 10000L;
            if (var29 == SpotifyISO885916.g.t && var22 > 0L) {
               long var36 = var24 - var22;
               if (var36 > 0L && var36 < 36000000000L) {
                  var34 += var36 / 10000L;
               }
            }

            boolean var45 = var32 != this.p || var29 != this.Y || this.G > 3000L && var34 < 1500L;
            this.p = var32;
            this.Y = var29;
            this.G = var34;
            if (var2 || var45 || this.B || var12 - this.X > 250000000L) {
               this.X = var12;
               this.U(var7, var14);
            }

            long var37 = Math.max(0L, var32 / 10000L);
            return new SpotifyISO885916(this.A, this.L, this.m, this.b, this.M, var37, Math.max(0L, var34), var26, var29, var31, SpotifyISO885916.d.of(var30), this.H);
         }
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void B(Pointer var1, long var2) throws SpotifyRoInitialize.Inner_b {
      byte var35 = 0;
      String var36 = null;
      SpotifyRequestAsync var37 = null;
      byte var38 = 0;
      SpotifyRequestAsync var39 = null;
      long var9;
      byte var12;
      Pointer var13;
      String var14;
      Pointer var32;
      byte var40;
      label340: {
         label339: {
            long var4 = var2 ^ 32630316679559L;
            long var10001 = var2 ^ 131590677079902L;
            int var6 = (int)((var2 ^ 131590677079902L) >>> 48);
            int var7 = (int)((var2 ^ 131590677079902L) << 16 >>> 32);
            int var8 = (int)(var10001 << 48 >>> 48);
            var9 = var2 ^ 18070081010675L;
            var13 = null;
            var14 = "";
            var12 = 0;
            if (!this.T) {
               label336: {
                  label335: {
                     label344: {
                        var13 = dev.purxiy.features.spotify.SpotifyRoInitialize.getObject(
                           var1, a(27440, 1021827026633272466L ^ var2), a(1766168250 + 4588, 1766168250 + 20424, (int)var2)
                        );
                        var32 = var13;
                        if (var12 == 0) {
                           if (var13 != null) {
                              var32 = var13;
                              if (var12 != 0) {
                                 break label335;
                              }

                              if (I(var4, var13)) {
                                 break label344;
                              }
                           }

                           var32 = var1;
                           var40 = var12;
                           if (var2 < 0L) {
                              break label336;
                           }

                           if (var12 != 0) {
                              break label335;
                           }

                           var32 = s((short)var6, var7, var1, (char)var8);
                        }

                        Pointer var15 = var32;
                        if (var2 > 1L) {
                           if (var15 == null) {
                              break label344;
                           }

                           dev.purxiy.features.spotify.SpotifyRoInitialize.release(var13);
                        }

                        var13 = var15;
                     }

                     var32 = var13;
                  }

                  var40 = var12;
               }

               if (var2 <= 0L) {
                  break label340;
               }

               if (var40 != 0) {
                  break label339;
               }

               if (var32 != null) {
                  var14 = dev.purxiy.features.spotify.SpotifyRoInitialize.getString(
                     var13, a(27440, 1021827026633272466L ^ var2), a(1766168250 + 4586, -1766168250 + -2541, (int)var2)
                  );
               }
            }

            var32 = var13;
         }

         var40 = var12;
      }

      if (var2 > 1L) {
         if (var40 == 0) {
            label304:
            if (var32 == null) {
               Pointer var25 = dev.purxiy.features.spotify.SpotifyRoInitialize.getRequired(
                  var1, a(16348, 7036208204591396964L ^ var2), a(1766168250 + 4602, 1766168250 + 12824, (int)var2)
               );
               boolean var23 = false /* VF: Semaphore variable */;

               label348: {
                  try {
                     var23 = true;
                     int var16 = dev.purxiy.features.spotify.SpotifyRoInitialize.getInt(
                        var25, a(16348, 7036208204591396964L ^ var2), a(1766168250 + 4612, 1766168250 - 5288, (int)var2)
                     );
                     int var17 = 0;

                     while (true) {
                        if (var17 >= var16) {
                           var23 = false;
                           break;
                        }

                        var32 = var13;
                        var40 = var12;
                        if (var2 >= 0L) {
                           if (var12 != 0) {
                              var23 = false;
                              break label348;
                           }

                           var40 = var12;
                        }

                        if (var40 != 0) {
                           var23 = false;
                           break label348;
                        }

                        if (var13 != null) {
                           var23 = false;
                           break;
                        }

                        label292: {
                           label350: {
                              PointerByReference var18 = new PointerByReference();
                              dev.purxiy.features.spotify.SpotifyRoInitialize.check(
                                 dev.purxiy.features.spotify.SpotifyRoInitialize.call(var25, a(27440, 1021827026633272466L ^ var2), var17, var18),
                                 a(1766168250 + 4591, -1766168250 + -18503, (int)var2)
                              );
                              Pointer var19 = var18.getValue();
                              var32 = var19;
                              var40 = var12;
                              if (var2 > 1L) {
                                 if (var12 == 0) {
                                    if (var19 == null) {
                                       var35 = var12;
                                       if (var2 <= 0L) {
                                          break label292;
                                       }

                                       if (var12 == 0) {
                                          break label350;
                                       }
                                    }

                                    var32 = var19;
                                 }

                                 var40 = (byte)(a(27440, 1021827026633272466L ^ var2));
                              }

                              label351: {
                                 String var20 = dev.purxiy.features.spotify.SpotifyRoInitialize.getString(var32, var40, a(1766168250 + 4586, -1766168250 + -2541, (int)var2));
                                 var35 = var12;
                                 if (var2 >= 0L) {
                                    if (var12 == 0) {
                                       label276: {
                                          if (this.T) {
                                             var36 = var20;
                                             if (var12 != 0) {
                                                break label276;
                                             }

                                             if (!isSpotify(var20)) {
                                                break label351;
                                             }
                                          }

                                          var13 = var19;
                                          var36 = var20;
                                       }

                                       var14 = var36;
                                    }

                                    var35 = var12;
                                 }

                                 if (var2 < 1L) {
                                    break label292;
                                 }

                                 if (var35 == 0) {
                                    break label350;
                                 }
                              }

                              dev.purxiy.features.spotify.SpotifyRoInitialize.release(var19);
                           }

                           var17++;
                           var35 = var12;
                        }

                        if (var35 != 0) {
                           var23 = false;
                           break;
                        }
                     }
                  } finally {
                     if (var23) {
                        dev.purxiy.features.spotify.SpotifyRoInitialize.release(var25);
                     }
                  }

                  if (var2 < 0L) {
                     break label304;
                  }

                  var32 = var25;
               }

               dev.purxiy.features.spotify.SpotifyRoInitialize.release(var32);
            }

            var32 = var13;
         }

         var40 = var12;
      }

      label244: {
         label353: {
            if (var40 == 0) {
               label354: {
                  label355: {
                     if (var32 != null) {
                        var37 = this;
                        if (var12 != 0) {
                           break label354;
                        }

                        if (this.O != null) {
                           var38 = ((var14.equals(this.A)) ? (byte)1 : (byte)0);
                           if (var2 <= 1L) {
                              break label355;
                           }

                           if (var38 != 0) {
                              dev.purxiy.features.spotify.SpotifyRoInitialize.release(this.O);
                              this.O = var13;
                              return;
                           }
                        }
                     }

                     var39 = this;
                     if (var2 < 0L) {
                        break label244;
                     }

                     this.d(var9);
                     var38 = var12;
                     this.O = var13;
                  }

                  if (var38 != 0) {
                     break label353;
                  }

                  var37 = this;
               }

               var37.A = var14;
               var32 = var13;
            }

            if (var32 == null) {
               return;
            }

            this.X = 0L;
         }

         var39 = this;
      }

      var39.l = 0L;
   }

   static boolean isSpotify(String var0) {
      String var10000 = var0.toLowerCase(Locale.ROOT);
      return var10000.contains("spotify");
   }

   private static boolean I(long var0, Pointer var2) {
      boolean var3 = false;

      try {
         Pointer var4 = dev.purxiy.features.spotify.SpotifyRoInitialize.getRequired(
            var2, a(22806, 5551341975682408235L ^ var0), a(1059832020 - (char)-10302, -1059832020 - -((char)-6595), (int)var0)
         );

         boolean var5;
         try {
            var5 = SpotifyISO885916.g.of(
                  dev.purxiy.features.spotify.SpotifyRoInitialize.getInt(
                     var4, a(16348, 7036240791948540387L ^ var0), a(1059832020 - (char)-10312, 1059832020 - (char)-2907, (int)var0)
                  )
               )
               == SpotifyISO885916.g.t;
         } finally {
            dev.purxiy.features.spotify.SpotifyRoInitialize.release(var4);
         }

         return var5;
      } catch (SpotifyRoInitialize.Inner_b var10) {
         return false;
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Nullable
   private static Pointer s(short var0, int var1, Pointer var2, char var3) throws SpotifyRoInitialize.Inner_b {
      byte var42 = 0;
      Pointer var10000 = null;
      long var4 = (long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 116561150961369L;
      Pointer var9 = dev.purxiy.features.spotify.SpotifyRoInitialize.getRequired(
         var2, a(16348, 7036264994115936058L ^ var4), a(1054196010 - 12601, -1054196010 + -7787, (int)var4)
      );
      Pointer var10 = null;
      int var11 = 0;
      byte var12 = 0;
      byte var8 = 0;
      boolean var25 = false /* VF: Semaphore variable */;

      int var41;
      label341: {
         label347: {
            try {
               var25 = true;
               int var13 = dev.purxiy.features.spotify.SpotifyRoInitialize.getInt(
                  var9, a(16348, 7036264994115936058L ^ var4), a(1054196010 - 12647, 1054196010 + 11766, (int)var4)
               );
               int var14 = 0;

               while (var14 < var13) {
                  var41 = var11;
                  int var10001 = var8;
                  if (var1 > 0) {
                     if (var8 != 0) {
                        var25 = false;
                        break label341;
                     }

                     var10001 = var8;
                  }

                  if (var1 >= 0) {
                     if (var10001 != 0) {
                        var25 = false;
                        break label341;
                     }

                     var10001 = 3;
                  }

                  if (var11 >= var10001) {
                     break;
                  }

                  label327: {
                     label351: {
                        PointerByReference var15 = new PointerByReference();
                        dev.purxiy.features.spotify.SpotifyRoInitialize.check(
                           dev.purxiy.features.spotify.SpotifyRoInitialize.call(var9, a(27440, 1021813444729277388L ^ var4), var14, var15),
                           a(1054196010 - 12628, 1054196010 - 8992, (int)var4)
                        );
                        Pointer var16 = var15.getValue();
                        if (var16 == null) {
                           var42 = var8;
                           if (var3 <= 0) {
                              break label327;
                           }

                           if (var8 == 0) {
                              break label351;
                           }
                        }

                        byte var17 = 0;
                        boolean var28 = false /* VF: Semaphore variable */;

                        label319: {
                           try {
                              label309: {
                                 var28 = true;
                                 byte var18 = (byte)(isSpotify(
                                    dev.purxiy.features.spotify.SpotifyRoInitialize.getString(
                                       var16, a(27440, 1021813444729277388L ^ var4), a(1054196010 - 12629, 1054196010 + 1378, (int)var4)
                                    )
                                 ) ? 1 : 0);
                                 byte var19 = ((I(var6, var16)) ? (byte)1 : (byte)0);
                                 var41 = var19;
                                 var10001 = var8;
                                 if (var1 > 0) {
                                    if (var8 == 0) {
                                       if (var19 != 0) {
                                          var41 = var18;
                                          if (var8 == 0) {
                                             var41 = var18 != 0 ? 3 : 2;
                                          }
                                          break label309;
                                       }

                                       var41 = var18;
                                    }

                                    var10001 = var8;
                                 }

                                 if (var10001 == 0) {
                                    var41 = var41 != 0 ? 1 : 0;
                                 }
                              }

                              int var20 = var41;
                              var41 = var20;
                              var10001 = var8;
                              if (var0 >= 0) {
                                 if (var8 != 0) {
                                    var28 = false;
                                    break label319;
                                 }

                                 var10001 = var11;
                              }

                              if (var20 > var10001) {
                                 dev.purxiy.features.spotify.SpotifyRoInitialize.release(var10);
                                 var10 = var16;
                                 var11 = var20;
                                 var17 = 1;
                                 var28 = false;
                              } else {
                                 var28 = false;
                              }
                           } finally {
                              if (var28) {
                                 if (var17 == 0) {
                                    dev.purxiy.features.spotify.SpotifyRoInitialize.release(var16);
                                 }
                              }
                           }

                           var41 = var17;
                        }

                        if (var41 == 0) {
                           dev.purxiy.features.spotify.SpotifyRoInitialize.release(var16);
                        }
                     }

                     var14++;
                     var42 = var8;
                  }

                  if (var42 != 0) {
                     break;
                  }
               }

               if (var0 < 0) {
                  var25 = false;
                  return var10;
               }

               var12 = 1;
               if (var3 < 0) {
                  var25 = false;
                  break label347;
               }

               var25 = false;
            } finally {
               if (var25) {
                  label274: {
                     label354: {
                        if (var3 >= 0) {
                           var10000 = var9;
                           if (var8 != 0) {
                              break label354;
                           }

                           dev.purxiy.features.spotify.SpotifyRoInitialize.release(var9);
                        }

                        if (var12 != 0) {
                           break label274;
                        }

                        var10000 = var10;
                     }

                     dev.purxiy.features.spotify.SpotifyRoInitialize.release(var10000);
                  }
               }
            }

            if (var8 != 0) {
               return var9;
            }

            dev.purxiy.features.spotify.SpotifyRoInitialize.release(var9);
         }

         var41 = var12;
      }

      if (var41 == 0) {
         dev.purxiy.features.spotify.SpotifyRoInitialize.release(var10);
      }

      return var10;
   }

   private static int o(long var0, Pointer var2) throws SpotifyRoInitialize.Inner_b {
      Pointer var4 = dev.purxiy.features.spotify.SpotifyRoInitialize.getObject(var2, a(27440, 1021773270938591987L ^ var0), a(1850970540 + 5421, 1850970540 + 10286, (int)var0));
      boolean var3 = false;
      if (var4 == null) {
         return 0;
      } else {
         int var6;
         try {
            int var5 = 0;
            int var10001 = ((dev.purxiy.features.spotify.SpotifyRoInitialize.getBoolean(
               var4, a(27440, 1021773270938591987L ^ var0), a(1850970540 + 5398, 1850970540 + 7224, (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? 1 : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.spotify.SpotifyRoInitialize.getBoolean(
               var4, a(12864, 1961193802471340940L ^ var0), a(1850970540 + 5426, -1850970540 + -26884, (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? 2 : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.spotify.SpotifyRoInitialize.getBoolean(
               var4, a(18422, 5919878850831060530L ^ var0), a(1850970540 + 5451, 1850970540 + 22915, (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? 4 : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.spotify.SpotifyRoInitialize.getBoolean(var4, a(16267, 5533158940250666573L ^ var0), a(1850970540 + 5405, 1850970540 + 3286, (int)var0))) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(32441, 2890543492203493221L ^ var0) : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.spotify.SpotifyRoInitialize.getBoolean(
               var4, a(12450, 2900061657098516841L ^ var0), a(1850970540 + 5412, -1850970540 + -8146, (int)var0)
            )) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(30032, 7509324833991802002L ^ var0) : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.spotify.SpotifyRoInitialize.getBoolean(var4, a(15624, 7742044742123713737L ^ var0), a(1850970540 + 5453, 1850970540 - 769, (int)var0))) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(11933, 590532127910455122L ^ var0) : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.spotify.SpotifyRoInitialize.getBoolean(var4, a(25047, 65188088434665490L ^ var0), a(1850970540 + 5407, 1850970540 + 5753, (int)var0))) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(30936, 7792362661199229200L ^ var0) : 0;
            }

            var5 |= var10001;
            var10001 = ((dev.purxiy.features.spotify.SpotifyRoInitialize.getBoolean(var4, a(24924, 779407038748600466L ^ var0), a(1850970540 + 5397, 1850970540 + 8203, (int)var0))) ? 1 : 0);
            if (!var3) {
               var10001 = var10001 != 0 ? a(17191, 3662427448645683961L ^ var0) : 0;
            }

            var5 |= var10001;
            var6 = var5;
         } finally {
            dev.purxiy.features.spotify.SpotifyRoInitialize.release(var4);
         }

         return var6;
      }
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void U(long var1, Pointer var3) throws SpotifyRoInitialize.Inner_b {
      boolean var23 = false;
      int var25 = 0;
      SpotifyRequestAsync var26 = null;
      Pointer var9;
      Throwable var21;
      label301: {
         int var4 = (int)((var1 ^ 34930082831784L) >>> 48);
         long var5 = (var1 ^ 34930082831784L) << 16 >>> 16;
         Pointer var8 = dev.purxiy.features.spotify.SpotifyRoInitialize.getRequired(
            var3, a(16348, 7036233920480788356L ^ var1), a(-606985170 + -13493, 606985170 + 15573, (int)var1)
         );
         var9 = dev.purxiy.features.spotify.SpotifyRoInitialize.awaitObject(var8, b(25700, 7559549226177542069L ^ var1), a(-606985170 + -13525, 606985170 + 16679, (int)var1));
         byte var7 = 0;
         Pointer var10000 = var9;
         if (var7 == 0) {
            if (var9 == null) {
               return;
            }

            try {
               var10000 = var9;
            } catch (Throwable var20) {
               var21 = var20;
               boolean var10001 = false;
               break label301;
            }
         }

         try {
            String var10 = dev.purxiy.features.spotify.SpotifyRoInitialize.getString(
               var10000, a(27440, 1021852201893161842L ^ var1), a(-606985170 + -13545, 606985170 + 29902, (int)var1)
            );
            String var11 = dev.purxiy.features.spotify.SpotifyRoInitialize.getString(
               var9, a(9206, 1144636334417224631L ^ var1), a(-606985170 + -13529, 606985170 + 12094, (int)var1)
            );
            String var12 = dev.purxiy.features.spotify.SpotifyRoInitialize.getString(
               var9, a(2296, 6394961488520317094L ^ var1), a(-606985170 + -13502, 606985170 + 9578, (int)var1)
            );
            String var22 = var11;
            if (var7 == 0) {
               if (var11.isEmpty()) {
                  var11 = dev.purxiy.features.spotify.SpotifyRoInitialize.getString(
                     var9, a(20153, 5844075793959833343L ^ var1), a(-606985170 + -13536, 606985170 + 16282, (int)var1)
                  );
               }

               var22 = var10;
            }

            label240: {
               label289: {
                  label290: {
                     label291: {
                        SpotifyRequestAsync var28 = this;
                        if (var7 == 0) {
                           if (!var22.equals(this.m)) {
                              break label290;
                           }

                           var22 = var11;
                           if (var7 != 0) {
                              break label291;
                           }

                           var28 = this;
                        }

                        if (!var22.equals(var28.b)) {
                           break label290;
                        }

                        var22 = var12;
                     }

                     var23 = var22.equals(this.M);
                     if (var7 != 0) {
                        break label240;
                     }

                     if (var23) {
                        break label289;
                     }
                  }

                  this.m = var10;
                  this.b = var11;
                  this.M = var12;
                  this.L++;
                  this.U = null;
                  boolean var29 = var10.isEmpty();
                  if (var7 == 0) {
                     var29 = !var29;
                  }

                  this.B = var29;
                  this.c = 0;
               }

               var23 = this.B;
            }

            label272:
            if (var23) {
               int var31;
               label293: {
                  label268: {
                     label294: {
                        label295: {
                           byte[] var13 = O(var9, (short)var4, var5);
                           byte[] var24 = var13;
                           if (var7 == 0) {
                              if (var13 == null) {
                                 break label295;
                              }

                              var24 = var13;
                           }

                           var25 = var24.length;
                           var31 = var7;
                           if (var1 <= 1L) {
                              break label268;
                           }

                           if (var7 != 0) {
                              break label294;
                           }

                           if (var25 > 0) {
                              this.U = var13;
                              if (var1 <= 1L) {
                                 return;
                              }

                              this.B = false;
                              if (var7 == 0) {
                                 break label272;
                              }
                           }
                        }

                        var26 = this;
                        var31 = this.c;
                        if (var1 >= 1L) {
                           if (var7 != 0) {
                              break label293;
                           }

                           var31 = this.c + 1;
                        }

                        var25 = this.c = var31;
                     }

                     var31 = a(11300, 5513173711082859628L ^ var1);
                  }

                  if (var25 <= var31) {
                     break label272;
                  }

                  var26 = this;
                  var31 = ((0));
               }

               var26.B = ((var31) != 0);
            }
         } catch (Throwable var19) {
            var21 = var19;
            boolean var27 = false;
            break label301;
         }

         dev.purxiy.features.spotify.SpotifyRoInitialize.release(var9);
         return;
      }

      Throwable var14 = var21;
      dev.purxiy.features.spotify.SpotifyRoInitialize.release(var9);
      if (var14 instanceof RuntimeException) throw (RuntimeException) var14;
      if (var14 instanceof Error) throw (Error) var14;
      throw new RuntimeException(var14);
   }

   @Nullable
   private static byte[] O(Pointer param0, short param1, long param2) throws SpotifyRoInitialize.Inner_b {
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
      // 005: lload 2
      // 006: bipush 16
      // 008: lshl
      // 009: bipush 16
      // 00b: lushr
      // 00c: lor
      // 00d: lstore 4
      // 00f: bipush 0
      // 010: aload 0
      // 011: sipush 20173
      // 014: ldc2_w 5327123332111536937
      // 017: lload 4
      // 019: lxor
      // 01a: invokestatic dev/purxiy/features/spotify/i.a (IJ)I
      // 01d: ldc_w 284946180
      // 020: sipush 17360
      // 023: iadd
      // 024: ldc_w 284946180
      // 027: sipush 30285
      // 02a: iadd
      // 02b: lload 4
      // 02d: l2i
      // 02e: invokestatic dev/purxiy/features/spotify/i.a (III)Ljava/lang/String;
      // 031: invokestatic dev/purxiy/features/spotify/w.getObject (Lcom/sun/jna/Pointer;ILjava/lang/String;)Lcom/sun/jna/Pointer;
      // 034: astore 7
      // 036: istore 6
      // 038: aload 7
      // 03a: iload 6
      // 03c: ifne 069
      // 03f: ifnonnull 044
      // 042: aconst_null
      // 043: areturn
      // 044: aload 7
      // 046: sipush 8672
      // 049: ldc2_w 6179004118088711185
      // 04c: lload 4
      // 04e: lxor
      // 04f: invokestatic dev/purxiy/features/spotify/i.a (IJ)I
      // 052: ldc_w 284946180
      // 055: sipush 17358
      // 058: iadd
      // 059: ldc_w 284946180
      // 05c: sipush 5977
      // 05f: iadd
      // 060: lload 4
      // 062: l2i
      // 063: invokestatic dev/purxiy/features/spotify/i.a (III)Ljava/lang/String;
      // 066: invokestatic dev/purxiy/features/spotify/w.getRequired (Lcom/sun/jna/Pointer;ILjava/lang/String;)Lcom/sun/jna/Pointer;
      // 069: astore 8
      // 06b: aload 8
      // 06d: sipush 10663
      // 070: ldc2_w 7997436528374196189
      // 073: lload 4
      // 075: lxor
      // 076: invokestatic dev/purxiy/features/spotify/i.b (IJ)J
      // 079: ldc_w 284946180
      // 07c: sipush 17396
      // 07f: iadd
      // 080: ldc_w 284946180
      // 083: sipush 18032
      // 086: iadd
      // 087: lload 4
      // 089: l2i
      // 08a: invokestatic dev/purxiy/features/spotify/i.a (III)Ljava/lang/String;
      // 08d: invokestatic dev/purxiy/features/spotify/w.awaitObject (Lcom/sun/jna/Pointer;JLjava/lang/String;)Lcom/sun/jna/Pointer;
      // 090: astore 9
      // 092: aload 9
      // 094: iload 6
      // 096: ifne 0ac
      // 099: ifnonnull 0a7
      // 09c: aconst_null
      // 09d: astore 10
      // 09f: aload 7
      // 0a1: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 0a4: aload 10
      // 0a6: areturn
      // 0a7: aload 9
      // 0a9: invokestatic dev/purxiy/features/spotify/w.streamOver (Lcom/sun/jna/Pointer;)Lcom/sun/jna/Pointer;
      // 0ac: astore 10
      // 0ae: new java/io/ByteArrayOutputStream
      // 0b1: dup
      // 0b2: sipush 8466
      // 0b5: ldc2_w 7969736951335484641
      // 0b8: lload 4
      // 0ba: lxor
      // 0bb: invokestatic dev/purxiy/features/spotify/i.a (IJ)I
      // 0be: invokespecial java/io/ByteArrayOutputStream.<init> (I)V
      // 0c1: astore 11
      // 0c3: new com/sun/jna/Memory
      // 0c6: dup
      // 0c7: sipush 14948
      // 0ca: ldc2_w 2902061069844067356
      // 0cd: lload 4
      // 0cf: lxor
      // 0d0: invokestatic dev/purxiy/features/spotify/i.b (IJ)J
      // 0d3: invokespecial com/sun/jna/Memory.<init> (J)V
      // 0d6: astore 12
      // 0d8: new com/sun/jna/ptr/IntByReference
      // 0db: dup
      // 0dc: invokespecial com/sun/jna/ptr/IntByReference.<init> ()V
      // 0df: astore 13
      // 0e1: aload 11
      // 0e3: invokevirtual java/io/ByteArrayOutputStream.size ()I
      // 0e6: sipush 23202
      // 0e9: ldc2_w 1172230418716591937
      // 0ec: lload 4
      // 0ee: lxor
      // 0ef: invokestatic dev/purxiy/features/spotify/i.a (IJ)I
      // 0f2: if_icmpge 17b
      // 0f5: aload 10
      // 0f7: bipush 3
      // 0f8: bipush 3
      // 0f9: anewarray 4
      // 0fc: dup
      // 0fd: bipush 0
      // 0fe: aload 12
      // 100: aastore
      // 101: dup
      // 102: bipush 1
      // 103: aload 12
      // 105: invokevirtual com/sun/jna/Memory.size ()J
      // 108: l2i
      // 109: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10c: aastore
      // 10d: dup
      // 10e: bipush 2
      // 10f: aload 13
      // 111: aastore
      // 112: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 115: istore 14
      // 117: iload 14
      // 119: ldc_w 284946180
      // 11c: sipush 17399
      // 11f: iadd
      // 120: ldc_w -284946180
      // 123: sipush -30264
      // 126: i2c
      // 127: ineg
      // 128: iadd
      // 129: lload 4
      // 12b: l2i
      // 12c: invokestatic dev/purxiy/features/spotify/i.a (III)Ljava/lang/String;
      // 12f: invokestatic dev/purxiy/features/spotify/w.check (ILjava/lang/String;)V
      // 132: aload 13
      // 134: invokevirtual com/sun/jna/ptr/IntByReference.getValue ()I
      // 137: istore 15
      // 139: iload 15
      // 13b: iload 6
      // 13d: iload 1
      // 13e: iflt 15b
      // 141: ifne 159
      // 144: ifle 157
      // 147: aload 11
      // 149: aload 12
      // 14b: lconst_0
      // 14c: iload 15
      // 14e: invokevirtual com/sun/jna/Memory.getByteArray (JI)[B
      // 151: bipush 0
      // 152: iload 15
      // 154: invokevirtual java/io/ByteArrayOutputStream.write ([BII)V
      // 157: iload 14
      // 159: iload 6
      // 15b: lload 2
      // 15c: lconst_0
      // 15d: lcmp
      // 15e: ifle 165
      // 161: ifne 16a
      // 164: bipush 1
      // 165: if_icmpeq 17b
      // 168: iload 15
      // 16a: ifgt 176
      // 16d: iload 6
      // 16f: iload 1
      // 170: iflt 178
      // 173: ifeq 17b
      // 176: iload 6
      // 178: ifeq 0e1
      // 17b: aload 11
      // 17d: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 180: astore 14
      // 182: aload 10
      // 184: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 187: aload 9
      // 189: lload 2
      // 18a: lconst_0
      // 18b: lcmp
      // 18c: ifle 0f7
      // 18f: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 192: aload 7
      // 194: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 197: aload 14
      // 199: areturn
      // 19a: astore 16
      // 19c: aload 10
      // 19e: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 1a1: aload 16
      // 1a3: athrow
      // 1a4: astore 17
      // 1a6: aload 9
      // 1a8: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 1ab: aload 17
      // 1ad: athrow
      // 1ae: astore 18
      // 1b0: aload 7
      // 1b2: invokestatic dev/purxiy/features/spotify/w.release (Lcom/sun/jna/Pointer;)V
      // 1b5: aload 18
      // 1b7: athrow
      return null;
   }

   boolean send(SpotifyHelper_R param1) throws SpotifyRoInitialize.Inner_b {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:427)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processStatement(SwitchPatternMatchProcessor.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatchingRec(SwitchPatternMatchProcessor.java:40)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatchingRec(SwitchPatternMatchProcessor.java:35)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatchingRec(SwitchPatternMatchProcessor.java:35)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatchingRec(SwitchPatternMatchProcessor.java:35)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchPatternMatchProcessor.processPatternMatching(SwitchPatternMatchProcessor.java:21)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:318)
      //
      // Bytecode:
      // 000: ldc2_w 13945144359949
      // 003: lstore 2
      // 004: aload 0
      // 005: getfield dev/purxiy/features/spotify/i.O Lcom/sun/jna/Pointer;
      // 008: astore 4
      // 00a: aload 4
      // 00c: ifnonnull 011
      // 00f: bipush 0
      // 010: ireturn
      // 011: new com/sun/jna/ptr/PointerByReference
      // 014: dup
      // 015: invokespecial com/sun/jna/ptr/PointerByReference.<init> ()V
      // 018: astore 5
      // 01a: aload 1
      // 01b: dup
      // 01c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 01f: pop
      // 020: astore 8
      // 022: bipush 0
      // 023: istore 9
      // 025: aload 8
      // 027: bipush 0
      // 028: invokedynamic typeSwitch (Ljava/lang/Object;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ dev/purxiy/features/spotify/r$f, dev/purxiy/features/spotify/r$n, dev/purxiy/features/spotify/r$c, dev/purxiy/features/spotify/r$d, dev/purxiy/features/spotify/r$w, dev/purxiy/features/spotify/r$k, dev/purxiy/features/spotify/r$v, dev/purxiy/features/spotify/r$l ]
      // 02d: tableswitch 515 0 7 47 99 151 203 255 307 378 449
      // 05c: aload 8
      // 05e: checkcast dev/purxiy/features/spotify/r$f
      // 061: astore 10
      // 063: ldc_w -614456160
      // 066: sipush -3194
      // 069: iadd
      // 06a: ldc_w 614456160
      // 06d: sipush 16776
      // 070: isub
      // 071: lload 2
      // 072: l2i
      // 073: pop
      // 074: pop
      // 075: pop
      // 076: ldc_w "TryPlayAsync"
      // 079: astore 6
      // 07b: aload 4
      // 07d: bipush 10
      // 07f: bipush 1
      // 080: anewarray 4
      // 083: dup
      // 084: bipush 0
      // 085: aload 5
      // 087: aastore
      // 088: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 08b: istore 7
      // 08d: goto 232
      // 090: aload 8
      // 092: checkcast dev/purxiy/features/spotify/r$n
      // 095: astore 11
      // 097: ldc_w -614456160
      // 09a: sipush -3169
      // 09d: iadd
      // 09e: ldc_w 614456160
      // 0a1: sipush 11285
      // 0a4: isub
      // 0a5: lload 2
      // 0a6: l2i
      // 0a7: pop
      // 0a8: pop
      // 0a9: pop
      // 0aa: ldc_w "TryPauseAsync"
      // 0ad: astore 6
      // 0af: aload 4
      // 0b1: bipush 11
      // 0b3: bipush 1
      // 0b4: anewarray 4
      // 0b7: dup
      // 0b8: bipush 0
      // 0b9: aload 5
      // 0bb: aastore
      // 0bc: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 0bf: istore 7
      // 0c1: goto 232
      // 0c4: aload 8
      // 0c6: checkcast dev/purxiy/features/spotify/r$c
      // 0c9: astore 12
      // 0cb: ldc_w -614456160
      // 0ce: sipush -3176
      // 0d1: iadd
      // 0d2: ldc_w -614456160
      // 0d5: sipush -18878
      // 0d8: isub
      // 0d9: lload 2
      // 0da: l2i
      // 0db: pop
      // 0dc: pop
      // 0dd: pop
      // 0de: ldc_w "TryTogglePlayPauseAsync"
      // 0e1: astore 6
      // 0e3: aload 4
      // 0e5: bipush 20
      // 0e7: bipush 1
      // 0e8: anewarray 4
      // 0eb: dup
      // 0ec: bipush 0
      // 0ed: aload 5
      // 0ef: aastore
      // 0f0: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 0f3: istore 7
      // 0f5: goto 232
      // 0f8: aload 8
      // 0fa: checkcast dev/purxiy/features/spotify/r$d
      // 0fd: astore 13
      // 0ff: ldc_w -614456160
      // 102: sipush -3188
      // 105: iadd
      // 106: ldc_w 614456160
      // 109: sipush 7449
      // 10c: isub
      // 10d: lload 2
      // 10e: l2i
      // 10f: pop
      // 110: pop
      // 111: pop
      // 112: ldc_w "TrySkipNextAsync"
      // 115: astore 6
      // 117: aload 4
      // 119: bipush 16
      // 11b: bipush 1
      // 11c: anewarray 4
      // 11f: dup
      // 120: bipush 0
      // 121: aload 5
      // 123: aastore
      // 124: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 127: istore 7
      // 129: goto 232
      // 12c: aload 8
      // 12e: checkcast dev/purxiy/features/spotify/r$w
      // 131: astore 14
      // 133: ldc_w -614456160
      // 136: sipush -3224
      // 139: iadd
      // 13a: ldc_w 614456160
      // 13d: sipush 21904
      // 140: isub
      // 141: lload 2
      // 142: l2i
      // 143: pop
      // 144: pop
      // 145: pop
      // 146: ldc_w "TrySkipPreviousAsync"
      // 149: astore 6
      // 14b: aload 4
      // 14d: bipush 17
      // 14f: bipush 1
      // 150: anewarray 4
      // 153: dup
      // 154: bipush 0
      // 155: aload 5
      // 157: aastore
      // 158: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 15b: istore 7
      // 15d: goto 232
      // 160: aload 8
      // 162: checkcast dev/purxiy/features/spotify/r$k
      // 165: astore 15
      // 167: ldc_w -614456160
      // 16a: sipush -3216
      // 16d: iadd
      // 16e: ldc_w -614456160
      // 171: sipush -21683
      // 174: isub
      // 175: lload 2
      // 176: l2i
      // 177: pop
      // 178: pop
      // 179: pop
      // 17a: ldc_w "TryChangePlaybackPositionAsync"
      // 17d: astore 6
      // 17f: aload 4
      // 181: bipush 24
      // 183: bipush 2
      // 184: anewarray 4
      // 187: dup
      // 188: bipush 0
      // 189: lconst_0
      // 18a: aload 15
      // 18c: invokevirtual dev/purxiy/features/spotify/r$k.positionMs ()J
      // 18f: invokestatic java/lang/Math.max (JJ)J
      // 192: ldc2_w 10000
      // 195: lmul
      // 196: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 199: aastore
      // 19a: dup
      // 19b: bipush 1
      // 19c: aload 5
      // 19e: aastore
      // 19f: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 1a2: istore 7
      // 1a4: goto 232
      // 1a7: aload 8
      // 1a9: checkcast dev/purxiy/features/spotify/r$v
      // 1ac: astore 16
      // 1ae: ldc_w -614456160
      // 1b1: sipush -3223
      // 1b4: iadd
      // 1b5: ldc_w 614456160
      // 1b8: bipush 9
      // 1ba: isub
      // 1bb: lload 2
      // 1bc: l2i
      // 1bd: pop
      // 1be: pop
      // 1bf: pop
      // 1c0: ldc_w "TryChangeShuffleActiveAsync"
      // 1c3: astore 6
      // 1c5: aload 4
      // 1c7: bipush 23
      // 1c9: bipush 2
      // 1ca: anewarray 4
      // 1cd: dup
      // 1ce: bipush 0
      // 1cf: aload 16
      // 1d1: invokevirtual dev/purxiy/features/spotify/r$v.on ()Z
      // 1d4: ifeq 1db
      // 1d7: bipush 1
      // 1d8: goto 1dc
      // 1db: bipush 0
      // 1dc: i2b
      // 1dd: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 1e0: aastore
      // 1e1: dup
      // 1e2: bipush 1
      // 1e3: aload 5
      // 1e5: aastore
      // 1e6: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 1e9: istore 7
      // 1eb: goto 232
      // 1ee: aload 8
      // 1f0: checkcast dev/purxiy/features/spotify/r$l
      // 1f3: astore 17
      // 1f5: ldc_w -614456160
      // 1f8: sipush -3202
      // 1fb: iadd
      // 1fc: ldc_w -614456160
      // 1ff: sipush -8793
      // 202: iadd
      // 203: lload 2
      // 204: l2i
      // 205: pop
      // 206: pop
      // 207: pop
      // 208: ldc_w "TryChangeAutoRepeatModeAsync"
      // 20b: astore 6
      // 20d: aload 4
      // 20f: bipush 21
      // 211: bipush 2
      // 212: anewarray 4
      // 215: dup
      // 216: bipush 0
      // 217: aload 17
      // 219: invokevirtual dev/purxiy/features/spotify/r$l.mode ()Ldev/purxiy/features/spotify/k$d;
      // 21c: invokevirtual dev/purxiy/features/spotify/k$d.winrt ()I
      // 21f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 222: aastore
      // 223: dup
      // 224: bipush 1
      // 225: aload 5
      // 227: aastore
      // 228: invokestatic dev/purxiy/features/spotify/w.call (Lcom/sun/jna/Pointer;I[Ljava/lang/Object;)I
      // 22b: istore 7
      // 22d: goto 232
      // 230: bipush 0
      // 231: ireturn
      // 232: iload 7
      // 234: aload 6
      // 236: invokestatic dev/purxiy/features/spotify/w.check (ILjava/lang/String;)V
      // 239: aload 5
      // 23b: invokevirtual com/sun/jna/ptr/PointerByReference.getValue ()Lcom/sun/jna/Pointer;
      // 23e: astore 8
      // 240: aload 8
      // 242: ifnull 256
      // 245: aload 8
      // 247: ldc2_w 2000
      // 24a: aload 6
      // 24c: invokestatic dev/purxiy/features/spotify/w.awaitBoolean (Lcom/sun/jna/Pointer;JLjava/lang/String;)Z
      // 24f: ifeq 256
      // 252: bipush 1
      // 253: goto 257
      // 256: bipush 0
      // 257: ireturn
      return false;
   }
   static {
      long var19 = 43055839423853L;
      String[] var17 = new String[54];
      int var15 = 0;
      String var14 = "dm'O}ºe:\u001aì\u0097Ô\u009dá®\"ÖR\u0094×Î\u0003v°¿ô^\u0083\u0092ÝFC6\u000f»\u0014\fbÈ7lpa\u0086¶\u0001\u0088È\u0000²mZ-O\u009e\u001a\u001b\u0010'K\u008f\u001f}r\u0019\u001e\u0015v¦\u000bó;')Zpë\u0018ÀlL\u0089²ÂF\u0085m\u008d\u00995jÍf\u007f¬{} _\u0096ùyÝ¶è\u001c-³Ì¢Rq\u0092¬\\1½\u0016æÜå\u008dò,\u0006|åA\u0014\u0015äæ¬9\u009cô\u008b[¬ýþ\u00911\u0096\u0088î¥mçù\u0098\u0007\u009f\u000e\u0090\u001a\u009a\u008aÔùèQ:êX£l\tÈÆÄ\u0006Ê\\¤\u0014É÷)Aþ×\rÉ2\u009dè\u008f©AX3«ð~ù\u000e\u0017x<gà\u00148F6ª\u0013<ï\u0098\rù\n\u0012E\u0091¨Ñ$ ñ\u0010\u0005ñ\u0018\u001bý½ÚÄ\u0005\u001f\u000bZ±á7\\ÅòÉ^\u0089${ßÒ&1\b³-±Z\u0017 í¢\fÉ\u0089Ãn¯VË5}ÆÂ=\u000b!\u0004\u0011\u000eõM\u009eA7ì\u0003\u0006\u0010üñÞÿ-$fôc\u008côUjÁ\u001b\nÎ_85\u0098\u008f*qìDÊ9\u0015($ü^X±\u0086:Áb\u0099Ýî\f¡\u0015³\n\u0004/§%ëZ\u001a6\u0011\u001b\r½ÚÀ×\"±ã)ö\u001e\u0094\u0098/Î\u008e\u000e\\ª/ûÙË\u008b\u0014j6×U´¾\u000fa`ð`>fBíÖÇBq¯ÿì\u0007\u0003·\u0007\u0015)×\u009e\u001c\u0013M+Â\u0013Ôó,.¡maß\u001e\u0080=R¬¿Søvn\u0089ciÙ\u0082\u000f0¶^ûË3xå\u0005z*\u009a\u0002zý\u000bf\u0084)\u0010.^íJ~.ë\u000bT\u0005¿. I$Á`üé\u0019DØV~¹\u0091\u0082\u0099\u008bû:^¨ºàìg£c\u007fz²øó\u008e\u000e\u001b\u000f¶m±\\á1öº\u0092\u0091¬!\u001e°\u009d_Ø\u009d\u0097\"D\u0014½3Ä8-¬~]\u0084\u008a\u007f \u001a¿8É\u008c/\u001b\nÀ\r¬íKØ\u001aEÑ\f ®1Öe\u0014Ü\u009f9\u0017×}.\u008aJ\u0094P@£\u0016»Ô~\n\u0007\u0002\u0005¿J³u¡\u0011\u0002\u0093uìi\u0002\u001e\u0085\u0007ã\u0004«\fUiNéFÓ4G²l\u000fæÊ\u001a9×Ïµ\t$3/\u0084|ÃEH\u0098`ÇÇÝ 9\n\u0083w@¿\u0016ÎÔ\u0097\u0007ª\u0019pí¦\u0080²TfoÅ> \u0002ÉÖRô¤::{óß-¯ÁÍ´Wõ\u0010ý<bæH\u0019.y\u009ce h\u0003¶·Å\u001aY.bª7Hø\n\t\u000f¼½n\u0018\u001drAç5¥\u000b \u0099êT \r\u0096kÿi,-f\u0094VçÎÇ*\u000e\u0092Ô\u0087\u0016\u00973%Ün\u0007\u0081&Î×\tìiØ1êN\u0088\u009f¦\r\u0018Ï§WÈ^©¦.tS\u0085\u008d\u0010(ZL0ü\u0090s\u0084ã\u0081ÕNõCQË\u000f.·\u0018\u0097\u00077Ç¼¡Ù\u008anñÛ\u0083\nç=\u0019'(\u00ad6\u0083x\u0001\u000fs\u001a[Îµ$´77EÔ¦4HÖ\u00070\u001c\u009a\u009dðé¹\tì¥+(\u0014«\u008bZÆ\fðJW1\u0098Û\u0011ë\u0091\u0083U\r\u000f°W#gº\u0011U\u0091\u000b\u0091S<Ä\u001bÈ\r\u0085Kp\u0005¹Û\u009fséA\b+B\u000e].Xeë\u008d\u008f\u0081xc\u001b±%K\u000e\u0085\u0001\u0014\u008e¾egÁ÷\u008cd\u0002ÂT\f[©ì\u009dïÝÚ{D\u0091ïO\u0017¡ê}!Þ[¤\u0010ì],ØÛ\u009cÐ*ÊïM\u0081#ßÇ\u0014î¾\u007f3\u001fù7\u001ai\u00864\u0002/^*ÝL+A&";
      int var16 = "dm'O}ºe:\u001aì\u0097Ô\u009dá®\"ÖR\u0094×Î\u0003v°¿ô^\u0083\u0092ÝFC6\u000f»\u0014\fbÈ7lpa\u0086¶\u0001\u0088È\u0000²mZ-O\u009e\u001a\u001b\u0010'K\u008f\u001f}r\u0019\u001e\u0015v¦\u000bó;')Zpë\u0018ÀlL\u0089²ÂF\u0085m\u008d\u00995jÍf\u007f¬{} _\u0096ùyÝ¶è\u001c-³Ì¢Rq\u0092¬\\1½\u0016æÜå\u008dò,\u0006|åA\u0014\u0015äæ¬9\u009cô\u008b[¬ýþ\u00911\u0096\u0088î¥mçù\u0098\u0007\u009f\u000e\u0090\u001a\u009a\u008aÔùèQ:êX£l\tÈÆÄ\u0006Ê\\¤\u0014É÷)Aþ×\rÉ2\u009dè\u008f©AX3«ð~ù\u000e\u0017x<gà\u00148F6ª\u0013<ï\u0098\rù\n\u0012E\u0091¨Ñ$ ñ\u0010\u0005ñ\u0018\u001bý½ÚÄ\u0005\u001f\u000bZ±á7\\ÅòÉ^\u0089${ßÒ&1\b³-±Z\u0017 í¢\fÉ\u0089Ãn¯VË5}ÆÂ=\u000b!\u0004\u0011\u000eõM\u009eA7ì\u0003\u0006\u0010üñÞÿ-$fôc\u008côUjÁ\u001b\nÎ_85\u0098\u008f*qìDÊ9\u0015($ü^X±\u0086:Áb\u0099Ýî\f¡\u0015³\n\u0004/§%ëZ\u001a6\u0011\u001b\r½ÚÀ×\"±ã)ö\u001e\u0094\u0098/Î\u008e\u000e\\ª/ûÙË\u008b\u0014j6×U´¾\u000fa`ð`>fBíÖÇBq¯ÿì\u0007\u0003·\u0007\u0015)×\u009e\u001c\u0013M+Â\u0013Ôó,.¡maß\u001e\u0080=R¬¿Søvn\u0089ciÙ\u0082\u000f0¶^ûË3xå\u0005z*\u009a\u0002zý\u000bf\u0084)\u0010.^íJ~.ë\u000bT\u0005¿. I$Á`üé\u0019DØV~¹\u0091\u0082\u0099\u008bû:^¨ºàìg£c\u007fz²øó\u008e\u000e\u001b\u000f¶m±\\á1öº\u0092\u0091¬!\u001e°\u009d_Ø\u009d\u0097\"D\u0014½3Ä8-¬~]\u0084\u008a\u007f \u001a¿8É\u008c/\u001b\nÀ\r¬íKØ\u001aEÑ\f ®1Öe\u0014Ü\u009f9\u0017×}.\u008aJ\u0094P@£\u0016»Ô~\n\u0007\u0002\u0005¿J³u¡\u0011\u0002\u0093uìi\u0002\u001e\u0085\u0007ã\u0004«\fUiNéFÓ4G²l\u000fæÊ\u001a9×Ïµ\t$3/\u0084|ÃEH\u0098`ÇÇÝ 9\n\u0083w@¿\u0016ÎÔ\u0097\u0007ª\u0019pí¦\u0080²TfoÅ> \u0002ÉÖRô¤::{óß-¯ÁÍ´Wõ\u0010ý<bæH\u0019.y\u009ce h\u0003¶·Å\u001aY.bª7Hø\n\t\u000f¼½n\u0018\u001drAç5¥\u000b \u0099êT \r\u0096kÿi,-f\u0094VçÎÇ*\u000e\u0092Ô\u0087\u0016\u00973%Ün\u0007\u0081&Î×\tìiØ1êN\u0088\u009f¦\r\u0018Ï§WÈ^©¦.tS\u0085\u008d\u0010(ZL0ü\u0090s\u0084ã\u0081ÕNõCQË\u000f.·\u0018\u0097\u00077Ç¼¡Ù\u008anñÛ\u0083\nç=\u0019'(\u00ad6\u0083x\u0001\u000fs\u001a[Îµ$´77EÔ¦4HÖ\u00070\u001c\u009a\u009dðé¹\tì¥+(\u0014«\u008bZÆ\fðJW1\u0098Û\u0011ë\u0091\u0083U\r\u000f°W#gº\u0011U\u0091\u000b\u0091S<Ä\u001bÈ\r\u0085Kp\u0005¹Û\u009fséA\b+B\u000e].Xeë\u008d\u008f\u0081xc\u001b±%K\u000e\u0085\u0001\u0014\u008e¾egÁ÷\u008cd\u0002ÂT\f[©ì\u009dïÝÚ{D\u0091ïO\u0017¡ê}!Þ[¤\u0010ì],ØÛ\u009cÐ*ÊïM\u0081#ßÇ\u0014î¾\u007f3\u001fù7\u001ai\u00864\u0002/^*ÝL+A&"
         .length();
      char var13 = '\b';
      int var24 = -1;

      label88:
      while (true) {
         String var10000 = var14.substring(++var24, var24 + var13);
         int var10001 = -1;

         while (true) {
            char[] var50;
            label83: {
               char[] var32 = var10000.toCharArray();
               int var10003 = var32.length;
               int var18 = 0;
               var50 = var32;
               int _vf_len_1 = var10003;
               char[] var64;
               int var10004;
               if (var10003 <= 1) {
                  var64 = var32;
                  var10004 = var18;
               } else {
                  var50 = var32;
                  _vf_len_1 = var10003;
                  if (var10003 <= var18) {
                     break label83;
                  }

                  var64 = var32;
                  var10004 = var18;
               }

               while (true) {
                  var64[var10004] = (char)(var64[var10004] ^ switch (var18 % 7) {
                     case 0 -> 60;
                     case 1 -> 80;
                     case 2 -> 105;
                     case 3 -> 30;
                     case 4 -> 101;
                     case 5 -> 5;
                     default -> 54;
                  });
                  var18++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var64 = var50;
                  } else {
                     if (_vf_len_1 <= var18) {
                        break;
                     }

                     var64 = var50;
                     var10004 = var18;
                  }
               }
            }

            String var71 = new String(var50).intern();
            switch (var10001) {
               case 0:
                  var17[var15++] = var71;
                  if ((var24 += var13) >= var16) {
                     e = var17;
                     f = new String[54];
                     int var26 = -1207727755;
                     var10001 = 1207703858;
                     int var56 = (int)var19;
                     x = "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager";
                     long[] var10 = new long[24];
                     int var7 = 0;
                     String var8 = "\u007f×\u0083\u0019¦ÞÈÁégð´V\\\u00875\u008f\u008c¡q\u0095Ë¨¼IFu&\u008aPT8Ø\u0091\u0096Ø\u0094FVÊ\u008cSi¸Ný<ÛÖÖÙ\u009cÙÏÊF\u008c¥ìÓ+\u009c\u001eãGÛ°\u0089È½(Å\u0084\u0084k{©:Ùó\u0015¥ùø@ì\u0007³\u0085C\u0016\u0004çr!\u008dÉ\u0095;Å\u0081\u0018\u008dFM \u0019\u008eWI\u0093¡u*Á%W&ÛkfD}\u0015\u001e#Å\u008cÒ\u000e\u008e5à\\î\u009eÒG¦_âz¥Z\u008cK\u009apî\u0014«ñ°3¢x\u001aË\u0018Þ¯QïäÐj¿wÓ\u001fö\n\u0089YG{";
                     int var9 = "\u007f×\u0083\u0019¦ÞÈÁégð´V\\\u00875\u008f\u008c¡q\u0095Ë¨¼IFu&\u008aPT8Ø\u0091\u0096Ø\u0094FVÊ\u008cSi¸Ný<ÛÖÖÙ\u009cÙÏÊF\u008c¥ìÓ+\u009c\u001eãGÛ°\u0089È½(Å\u0084\u0084k{©:Ùó\u0015¥ùø@ì\u0007³\u0085C\u0016\u0004çr!\u008dÉ\u0095;Å\u0081\u0018\u008dFM \u0019\u008eWI\u0093¡u*Á%W&ÛkfD}\u0015\u001e#Å\u008cÒ\u000e\u008e5à\\î\u009eÒG¦_âz¥Z\u008cK\u009apî\u0014«ñ°3¢x\u001aË\u0018Þ¯QïäÐj¿wÓ\u001fö\n\u0089YG{"
                        .length();
                     int var6 = 0;

                     label62:
                     while (true) {
                        int var40 = var6;
                        var6 += 8;
                        byte[] var11 = var8.substring(var40, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var27 = var10;
                        var40 = var7++;
                        long var57 = ((long)var11[0] & 255L) << 56
                           | ((long)var11[1] & 255L) << 48
                           | ((long)var11[2] & 255L) << 40
                           | ((long)var11[3] & 255L) << 32
                           | ((long)var11[4] & 255L) << 24
                           | ((long)var11[5] & 255L) << 16
                           | ((long)var11[6] & 255L) << 8
                           | (long)var11[7] & 255L;
                        byte var72 = -1;

                        while (true) {
                           long var77 = var57 ^ var19;
                           switch (var72) {
                              case 0:
                                 var27[var40] = var77;
                                 if (var6 >= var9) {
                                    g = var10;
                                    j = new Integer[24];
                                    short var28 = 19871;
                                    d = 8388608;
                                    long[] var4 = new long[8];
                                    int var1 = 0;
                                    String var2 = "hèéUs¶T[(F.Cxu\u000f\u0086 q\u008d®ù+}Rnü\u0085OÓ\u0085\u0097ÿ.q\u008fK\u0092d¤ÎÒ\u008d¯=%ï\u0090¿";
                                    int var3 = "hèéUs¶T[(F.Cxu\u000f\u0086 q\u008d®ù+}Rnü\u0085OÓ\u0085\u0097ÿ.q\u008fK\u0092d¤ÎÒ\u008d¯=%ï\u0090¿".length();
                                    int var0 = 0;

                                    label52:
                                    while (true) {
                                       int var44 = var0;
                                       var0 += 8;
                                       byte[] var5 = var2.substring(var44, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                       long[] var29 = var4;
                                       var44 = var1++;
                                       long var59 = ((long)var5[0] & 255L) << 56
                                          | ((long)var5[1] & 255L) << 48
                                          | ((long)var5[2] & 255L) << 40
                                          | ((long)var5[3] & 255L) << 32
                                          | ((long)var5[4] & 255L) << 24
                                          | ((long)var5[5] & 255L) << 16
                                          | ((long)var5[6] & 255L) << 8
                                          | (long)var5[7] & 255L;
                                       byte var74 = -1;

                                       while (true) {
                                          var77 = var59 ^ var19;
                                          switch (var74) {
                                             case 0:
                                                var29[var44] = var77;
                                                if (var0 >= var3) {
                                                   n = var4;
                                                   o = new Long[8];
                                                   k = b(28579, var19 ^ 2337805464226191938L);
                                                   a = b(3767, var19 ^ 4925274777766181715L);
                                                   N = b(14995, var19 ^ 1237634668638277494L);
                                                   r = b(9129, var19 ^ 3346613553024079438L);
                                                   int var30 = -1207678980 + -((char)-16744);
                                                   var44 = 1207678980 + 18921;
                                                   int var61 = (int)var19;
                                                   w = dev.purxiy.features.spotify.SpotifyRoInitialize.guid("2050C4EE-11A0-57DE-AED7-C97C70338245");
                                                   break label88;
                                                }
                                                break;
                                             default:
                                                var29[var44] = var77;
                                                if (var0 < var3) {
                                                   continue label52;
                                                }

                                                var2 = "\u0011,ö,\u009c)êvDZ\u0017P\u0096kqS";
                                                var3 = "\u0011,ö,\u009c)êvDZ\u0017P\u0096kqS".length();
                                                var0 = 0;
                                          }

                                          int var46 = var0;
                                          var0 += 8;
                                          var5 = var2.substring(var46, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                                          var29 = var4;
                                          var44 = var1++;
                                          var59 = ((long)var5[0] & 255L) << 56
                                             | ((long)var5[1] & 255L) << 48
                                             | ((long)var5[2] & 255L) << 40
                                             | ((long)var5[3] & 255L) << 32
                                             | ((long)var5[4] & 255L) << 24
                                             | ((long)var5[5] & 255L) << 16
                                             | ((long)var5[6] & 255L) << 8
                                             | (long)var5[7] & 255L;
                                          var74 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var27[var40] = var77;
                                 if (var6 < var9) {
                                    continue label62;
                                 }

                                 var8 = "\u00891\u008a)ù\u001dÙ±©¤\u001a\u001b\\¥Ç\u008d";
                                 var9 = "\u00891\u008a)ù\u001dÙ±©¤\u001a\u001b\\¥Ç\u008d".length();
                                 var6 = 0;
                           }

                           int var42 = var6;
                           var6 += 8;
                           var11 = var8.substring(var42, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var27 = var10;
                           var40 = var7++;
                           var57 = ((long)var11[0] & 255L) << 56
                              | ((long)var11[1] & 255L) << 48
                              | ((long)var11[2] & 255L) << 40
                              | ((long)var11[3] & 255L) << 32
                              | ((long)var11[4] & 255L) << 24
                              | ((long)var11[5] & 255L) << 16
                              | ((long)var11[6] & 255L) << 8
                              | (long)var11[7] & 255L;
                           var72 = 0;
                        }
                     }
                  }

                  var13 = var14.charAt(var24);
                  break;
               default:
                  var17[var15++] = var71;
                  if ((var24 += var13) < var16) {
                     var13 = var14.charAt(var24);
                     continue label88;
                  }

                  var14 = "vÑû³¤\u0003/PÓkOÖ\u0094uBßªRH\u0013¤\rX_B\u00937\u009bBQ\u0082~Tôy";
                  var16 = "vÑû³¤\u0003/PÓkOÖ\u0094uBßªRH\u0013¤\rX_B\u00937\u009bBQ\u0082~Tôy".length();
                  var13 = 21;
                  var24 = -1;
            }

            var10000 = var14.substring(++var24, var24 + var13);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 9223) & 65535;
      if (f[var3] == null) {
         char[] var4 = e[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 186;
            case 1 -> 168;
            case 2 -> 160;
            case 3 -> 132;
            case 4 -> 152;
            case 5 -> 68;
            case 6 -> 156;
            case 7 -> 46;
            case 8 -> 210;
            case 9 -> 169;
            case 10 -> 143;
            case 11 -> 48;
            case 12 -> 235;
            case 13 -> 205;
            case 14 -> 8;
            case 15 -> 125;
            case 16 -> 20;
            case 17 -> 92;
            case 18 -> 23;
            case 19 -> 212;
            case 20 -> 10;
            case 21 -> 18;
            case 22 -> 88;
            case 23 -> 224;
            case 24 -> 191;
            case 25 -> 239;
            case 26 -> 81;
            case 27 -> 47;
            case 28 -> 149;
            case 29 -> 19;
            case 30 -> 118;
            case 31 -> 218;
            case 32 -> 206;
            case 33 -> 6;
            case 34 -> 183;
            case 35 -> 154;
            case 36 -> 74;
            case 37 -> 176;
            case 38 -> 254;
            case 39 -> 238;
            case 40 -> 116;
            case 41 -> 42;
            case 42 -> 216;
            case 43 -> 44;
            case 44 -> 226;
            case 45 -> 4;
            case 46 -> 3;
            case 47 -> 207;
            case 48 -> 121;
            case 49 -> 164;
            case 50 -> 9;
            case 51 -> 214;
            case 52 -> 45;
            case 53 -> 219;
            case 54 -> 127;
            case 55 -> 110;
            case 56 -> 53;
            case 57 -> 135;
            case 58 -> 130;
            case 59 -> 102;
            case 60 -> 107;
            case 61 -> 26;
            case 62 -> 196;
            case 63 -> 35;
            case 64 -> 39;
            case 65 -> 71;
            case 66 -> 36;
            case 67 -> 108;
            case 68 -> 11;
            case 69 -> 113;
            case 70 -> 73;
            case 71 -> 136;
            case 72 -> 28;
            case 73 -> 94;
            case 74 -> 49;
            case 75 -> 100;
            case 76 -> 78;
            case 77 -> 27;
            case 78 -> 166;
            case 79 -> 65;
            case 80 -> 247;
            case 81 -> 170;
            case 82 -> 129;
            case 83 -> 148;
            case 84 -> 187;
            case 85 -> 141;
            case 86 -> 70;
            case 87 -> 21;
            case 88 -> 233;
            case 89 -> 96;
            case 90 -> 24;
            case 91 -> 103;
            case 92 -> 38;
            case 93 -> 231;
            case 94 -> 177;
            case 95 -> 230;
            case 96 -> 13;
            case 97 -> 128;
            case 98 -> 37;
            case 99 -> 223;
            case 100 -> 22;
            case 101 -> 199;
            case 102 -> 157;
            case 103 -> 80;
            case 104 -> 91;
            case 105 -> 211;
            case 106 -> 204;
            case 107 -> 217;
            case 108 -> 144;
            case 109 -> 246;
            case 110 -> 41;
            case 111 -> 244;
            case 112 -> 17;
            case 113 -> 14;
            case 114 -> 215;
            case 115 -> 184;
            case 116 -> 158;
            case 117 -> 174;
            case 118 -> 122;
            case 119 -> 251;
            case 120 -> 56;
            case 121 -> 52;
            case 122 -> 76;
            case 123 -> 124;
            case 124 -> 60;
            case 125 -> 29;
            case 126 -> 192;
            case 127 -> 64;
            case 128 -> 12;
            case 129 -> 87;
            case 130 -> 75;
            case 131 -> 40;
            case 132 -> 109;
            case 133 -> 190;
            case 134 -> 2;
            case 135 -> 146;
            case 136 -> 140;
            case 137 -> 185;
            case 138 -> 220;
            case 139 -> 252;
            case 140 -> 134;
            case 141 -> 182;
            case 142 -> 194;
            case 143 -> 151;
            case 144 -> 97;
            case 145 -> 126;
            case 146 -> 63;
            case 147 -> 32;
            case 148 -> 225;
            case 149 -> 105;
            case 150 -> 106;
            case 151 -> 139;
            case 152 -> 213;
            case 153 -> 232;
            case 154 -> 111;
            case 155 -> 165;
            case 156 -> 131;
            case 157 -> 138;
            case 158 -> 227;
            case 159 -> 123;
            case 160 -> 178;
            case 161 -> 58;
            case 162 -> 50;
            case 163 -> 101;
            case 164 -> 15;
            case 165 -> 114;
            case 166 -> 90;
            case 167 -> 245;
            case 168 -> 33;
            case 169 -> 104;
            case 170 -> 197;
            case 171 -> 202;
            case 172 -> 43;
            case 173 -> 93;
            case 174 -> 25;
            case 175 -> 67;
            case 176 -> 209;
            case 177 -> 82;
            case 178 -> 159;
            case 179 -> 242;
            case 180 -> 171;
            case 181 -> 66;
            case 182 -> 229;
            case 183 -> 5;
            case 184 -> 59;
            case 185 -> 1;
            case 186 -> 31;
            case 187 -> 241;
            case 188 -> 172;
            case 189 -> 55;
            case 190 -> 173;
            case 191 -> 221;
            case 192 -> 208;
            case 193 -> 237;
            case 194 -> 86;
            case 195 -> 115;
            case 196 -> 195;
            case 197 -> 249;
            case 198 -> 240;
            case 199 -> 62;
            case 200 -> 72;
            case 201 -> 162;
            case 202 -> 57;
            case 203 -> 145;
            case 204 -> 61;
            case 205 -> 120;
            case 206 -> 153;
            case 207 -> 200;
            case 208 -> 34;
            case 209 -> 193;
            case 210 -> 236;
            case 211 -> 234;
            case 212 -> 133;
            case 213 -> 255;
            case 214 -> 248;
            case 215 -> 84;
            case 216 -> 0;
            case 217 -> 117;
            case 218 -> 243;
            case 219 -> 201;
            case 220 -> 198;
            case 221 -> 150;
            case 222 -> 54;
            case 223 -> 222;
            case 224 -> 51;
            case 225 -> 83;
            case 226 -> 98;
            case 227 -> 250;
            case 228 -> 89;
            case 229 -> 99;
            case 230 -> 180;
            case 231 -> 188;
            case 232 -> 30;
            case 233 -> 85;
            case 234 -> 77;
            case 235 -> 155;
            case 236 -> 69;
            case 237 -> 112;
            case 238 -> 142;
            case 239 -> 167;
            case 240 -> 175;
            case 241 -> 228;
            case 242 -> 163;
            case 243 -> 119;
            case 244 -> 181;
            case 245 -> 7;
            case 246 -> 16;
            case 247 -> 161;
            case 248 -> 137;
            case 249 -> 79;
            case 250 -> 95;
            case 251 -> 203;
            case 252 -> 147;
            case 253 -> 189;
            case 254 -> 253;
            default -> 179;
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

         f[var3] = new String(var4).intern();
      }

      return f[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19217;
      if (j[var3] == null) {
         j[var3] = (int)(g[var3] ^ var1);
      }

      return j[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 6286) & 32767;
      if (o[var3] == null) {
         o[var3] = n[var3] ^ var1;
      }

      return o[var3];
   }
}
