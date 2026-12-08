package dev.purxiy.features.home;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SplittableRandom;
import javax.annotation.Nullable;

final class HomeBirch2 {
   static final byte p = 0;
   static final byte w = 1;
   static final byte s;
   static final byte k;
   static final byte o;
   static final byte J;
   static final byte i;
   static final byte U;
   final long D;
   final String O;
   final List<HomeBirch2.v> m;
   final Map<Long, HomeBirch2.Inner_p> M;
   final List<HomeBirch2.Inner_p> f;
   float j;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   HomeBirch2(HomeISO885915 var1, long var2, String var4) {
      super();

      long var5 = 9138222714574L;
      long var7 = var5 ^ 93686933026404L;
      long var10001 = var5 ^ 96739867403171L;
      int var9 = (int)((var5 ^ 96739867403171L) >>> 48);
      int var10 = (int)((var5 ^ 96739867403171L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      long var12 = var5 ^ 81683108150455L;

      this.m = new ArrayList<>();
      this.M = new HashMap<>();
      this.f = new ArrayList<>();
      this.D = var2;
      this.O = var4;
      SplittableRandom var14 = new SplittableRandom(var2);
      dev.purxiy.features.home.HomeHelper_R var15 = new dev.purxiy.features.home.HomeHelper_R(var2 ^ 25214903917L);
      float var16 = var14.nextFloat();

      for (int[] var18 : var1.O) {
         int var19 = var18[0];
         int var20 = var18[1];
         float var21 = (float)Math.sqrt((double)(var19 * var19 + var20 * var20));
         float var22 = var15.fbm((float)var19 * 0.045F, (float)var20 * 0.045F, 2) * 0.5F + 0.5F;
         if (!(var21 < 17.0F)) {
            float var23 = var21 < 24.0F ? 0.16F : 0.06F + 0.6F * HomeISO885915.smooth(0.38F, 0.68F, var22);
            if (!(var14.nextFloat() > var23)) {
               int var24 = var1.heightAt(var19, var20);
               HomeBirch2.x var25 = this.b(var1, var14, var19, var20, var24, var16, var12);
               float var26 = 0.12F + var21 * 0.017F + var14.nextFloat() * 0.38F;
               HomeBirch2.v var27 = new HomeBirch2.v(var19, var24 + 1, var20, var25, var26);
               this.q(var1, var7, var27, new SplittableRandom(var14.nextLong()));
               if (!var27.p.isEmpty()) {
                  this.m.add(var27);
               }
            }
         }
      }

      for (HomeBirch2.v var31 : this.m) {
         this.U((char)var9, var10, (short)var11, var1, var31, new SplittableRandom(var2 ^ (long)var31.C * 341873128712L + (long)var31.w * 132897987541L));
      }

      for (HomeBirch2.v var32 : this.m) {
         for (HomeBirch2.Inner_p var35 : var32.p) {
            this.j = Math.max(this.j, var35.d);
         }
      }

      for (HomeBirch2.Inner_p var33 : this.f) {
         this.j = Math.max(this.j, var33.d);
      }
   }

   @Nullable
   HomeBirch2.v plant(HomeISO885915 var1, int var2, int var3, float var4) {
      long var5 = 39539652671248L;
      long var7 = var5 ^ 139142212849594L;
      long var10001 = var5 ^ 136638530968189L;
      int var9 = (int)((var5 ^ 136638530968189L) >>> 48);
      int var10 = (int)((var5 ^ 136638530968189L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      long var12 = var5 ^ 107700445922665L;
      if (HomeISO885915.inside(var2, var3) && var1.g[HomeISO885915.index(var2, var3)] == 0) {
         for (HomeBirch2.v var15 : this.m) {
            int var16 = var15.C - var2;
            int var17 = var15.w - var3;
            if (var16 * var16 + var17 * var17 < 9) {
               return null;
            }
         }

         SplittableRandom var19 = new SplittableRandom(this.D ^ (long)var2 * -7046029254386353131L + (long)var3 * -4417276706812531889L + (long)this.m.size());
         int var20 = var1.heightAt(var2, var3);
         HomeBirch2.v var21 = new HomeBirch2.v(var2, var20 + 1, var3, this.b(var1, var19, var2, var3, var20, 0.37F, var12), var4);
         this.q(var1, var7, var21, new SplittableRandom(var19.nextLong()));
         if (var21.p.isEmpty()) {
            return null;
         } else {
            this.m.add(var21);
            this.U((char)var9, var10, (short)var11, var1, var21, new SplittableRandom(var19.nextLong()));

            for (HomeBirch2.Inner_p var18 : var21.p) {
               this.j = Math.max(this.j, var18.d);
            }

            return var21;
         }
      } else {
         return null;
      }
   }

   private HomeBirch2.x b(HomeISO885915 var1, SplittableRandom var2, int var3, int var4, int var5, float var6, long var7) {
      float var15 = 0.0F;
      boolean var9;
      float var10;
      int var10000;
      var10 = var2.nextFloat();
      var9 = false;
      String var11 = this.O;
      byte var12 = -1;
      var10000 = var11.hashCode();
      label129:
      if (!var9) {
         switch (var10000) {
            case 79033:
               var10000 = ((var11.equals("Oak")) ? 1 : 0);
               if (var9) {
                  break label129;
               }

               if (var10000 == 0) {
                  break;
               }

               var12 = 0;
               if (!var9) {
                  break;
               }
            case 64193168:
               int var21 = -64879650 + -23525;
               int var26 = -64879650 + -32247;
               int var30 = (int)var7;
               var10000 = ((var11.equals("Birch")) ? 1 : 0);
               if (var9) {
                  break label129;
               }

               if (var10000 == 0) {
                  break;
               }

               var12 = 1;
               if (!var9) {
                  break;
               }
            case 2017321401:
               int var22 = -64879650 + -23526;
               int var27 = 64879650 + 10687;
               int var31 = (int)var7;
               var10000 = ((var11.equals("Cherry")) ? 1 : 0);
               if (var9) {
                  break label129;
               }

               if (var10000 == 0) {
                  break;
               }

               var12 = 2;
               if (!var9) {
                  break;
               }
            case -1811801630:
               int var23 = -64879650 + -23524;
               int var28 = 64879650 + 30549;
               int var32 = (int)var7;
               var10000 = ((var11.equals("Spruce")) ? 1 : 0);
               if (var9) {
                  break label129;
               }

               if (var10000 != 0) {
                  var12 = 3;
               }
         }

         var10000 = var12;
      }

      if (!var9) {
         switch (var10000) {
            case 0:
               return var10 < 0.16F ? HomeBirch2.x.w : HomeBirch2.x.E;
            case 1:
               float var19 = var10;
               if (!var9) {
                  if (var10 < 0.1F) {
                     return HomeBirch2.x.E;
                  }

                  var19 = var10;
               }

               return var19 < 0.3F ? HomeBirch2.x.p : HomeBirch2.x.t;
            case 2:
               return HomeBirch2.x.j;
            case 3:
               return var10 < 0.08F ? HomeBirch2.x.t : HomeBirch2.x.I;
            default:
               var10000 = var5;
         }
      }

      float var25;
      label104: {
         if (!var9) {
            short var24 = 16132;
            long var29 = 3141448410051251773L ^ var7;
            if (var10000 >= 73) {
               var15 = var10;
               var25 = 0.8F;
               if (var9) {
                  break label104;
               }

               if (var10 < 0.8F) {
                  return HomeBirch2.x.I;
               }
            }

            var10000 = var4;
         }

         var15 = (float)(Math.atan2((double)var10000, (double)var3) / (Math.PI * 2)) + 0.5F + var6;
         var25 = var1.F.noise((float)var3 * 0.04F, (float)var4 * 0.04F + 200.0F) * 0.08F;
      }

      float var13 = var15 + var25;
      int var14 = Math.floorMod((int)Math.floor((double)(var13 * 4.0F)), 4);
      var10000 = var14;
      if (!var9) {
         switch (var14) {
            case 0:
               return var10 < 0.18F ? HomeBirch2.x.w : HomeBirch2.x.E;
            case 1:
               return var10 < 0.25F ? HomeBirch2.x.p : HomeBirch2.x.t;
            case 2:
               return var10 < 0.85F ? HomeBirch2.x.j : HomeBirch2.x.t;
         }

         if (var9) {
            return var10 < 0.6F ? HomeBirch2.x.w : HomeBirch2.x.t;
         }

         float var33;
         var10000 = (var33 = var10 - 0.45F) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1);
      }

      if (var10000 < 0) {
         return HomeBirch2.x.E;
      } else {
         return var10 < 0.6F ? HomeBirch2.x.w : HomeBirch2.x.t;
      }
   }

   private void q(HomeISO885915 var1, long var2, HomeBirch2.v var4, SplittableRandom var5) {
      boolean var52 = false;
      HomeBirch2.Inner_p var56 = null;
      HomeBirch2.v var61 = null;
      HomeBirch2.r var17;
      label264: {
         int var13;
         int var51;
         int var64;
         HomeBirch2.r var10002;
         SplittableRandom var10003;
         int var10004;
         label287: {
            int var6;
            int var7;
            int var8;
            label288: {
               label259: {
                  int var11;
                  int var12;
                  label258: {
                     label268: {
                        label269: {
                           long var10001 = var2 ^ 93686291170444L;
                           var6 = (int)((var2 ^ 93686291170444L) >>> 48);
                           var7 = (int)((var2 ^ 93686291170444L) << 16 >>> 48);
                           var8 = (int)(var10001 << 32 >>> 32);
                           long var9 = var2 ^ 8698563622792L;
                           long var63 = var2 ^ 31249702486631L;
                           var11 = (int)((var2 ^ 31249702486631L) >>> 32);
                           var12 = (int)((var2 ^ 31249702486631L) << 32 >>> 40);
                           var13 = (int)(var63 << 56 >>> 56);
                           long var14 = var2 ^ 109579775494643L;
                           boolean var16 = false;
                           var17 = new HomeBirch2.r();
                           if (true) {
                              var51 = var4.x.ordinal();
                              if (var2 > 1L) {
                                 switch (var51) {
                                    case 0:
                                       var51 = var11;
                                       break;
                                    case 1:
                                       r(var17, var5, var9);
                                       if (var2 < 0L) {
                                          break label264;
                                       }

                                       var51 = 0;
                                       break label259;
                                    case 2:
                                       break label269;
                                    case 3:
                                       break label258;
                                    case 4:
                                       M(var17, var5, var14);
                                       break label264;
                                    case 5:
                                       break label288;
                                    default:
                                       break label264;
                                 }
                              }

                              Q(var51, var12, var17, var5, 4 + var5.nextInt(3), (byte)var13);
                           }

                           var52 = false;
                           if (var2 < 1L) {
                              break label268;
                           }

                           if (true) {
                              break label264;
                           }
                        }

                        var51 = var11;
                        var64 = var12;
                        var10002 = var17;
                        var10003 = var5;
                        var10004 = 5 + var5.nextInt(3);
                        if (var2 < 1L) {
                           break label287;
                        }

                        Q(var11, var12, var17, var5, var10004, (byte)var13);
                        var52 = false;
                     }

                     if (!var52) {
                        break label264;
                     }
                  }

                  var51 = var11;
                  if (var2 >= 0L) {
                     var64 = var12;
                     var10002 = var17;
                     var10003 = var5;
                     short var71 = 16269;
                     long var10005 = 8180184540900967529L ^ var2;
                     var10004 = 8 + var5.nextInt(3);
                     break label287;
                  }
               }

               if (var51 == 0) {
                  break label264;
               }
            }

            E((char)var6, (short)var7, var17, var8, var5);
            break label264;
         }

         Q(var51, var64, var10002, var10003, var10004, (byte)var13);
      }

      HomeBirch2.Inner_p var18 = new HomeBirch2.Inner_p(var4.C, var4.d, var4.w, (byte)4, var4);
      var18.d = var4.H;
      var4.p.add(var18);
      float var19 = var4.H + 0.42F;
      float var20 = var19;
      Iterator var21 = var17.O.iterator();

      while (true) {
         label223:
         while (true) {
            int var53 = ((var21.hasNext()) ? 1 : 0);

            int[] var22;
            int var23;
            int var24;
            int var25;
            long var26;
            HomeBirch2.Inner_p var28;
            int var68;
            while (true) {
               while (true) {
                  if (var53 == 0) {
                     break label223;
                  }

                  label273: {
                     var22 = (int[])var21.next();
                     var23 = var4.C + var22[0];
                     var24 = var4.d + var22[1];
                     var25 = var4.w + var22[2];
                     var53 = var24;
                     var68 = 0;
                     if (var2 >= 0L) {
                        if (false) {
                           break label273;
                        }

                        var68 = var1.heightAt(var23, var25);
                     }

                     if (var24 <= var68) {
                        int[] var55 = var22;
                        byte var66 = 0;
                        if (var2 > 0L) {
                           if (true) {
                              var53 = var22[0];
                              if (var2 <= 1L) {
                                 continue;
                              }

                              if (var53 != 0) {
                                 continue label223;
                              }

                              var55 = var22;
                           }

                           var66 = 2;
                        }

                        var53 = var55[var66];
                        var68 = 0;
                        if (var2 <= 0L) {
                           break;
                        }

                        if (false) {
                           break label273;
                        }

                        if (var53 != 0) {
                           var53 = 0;
                           if (var2 < 0L) {
                              continue;
                           }

                           if (true) {
                              continue label223;
                           }
                        }
                     }

                     var53 = var23;
                  }

                  var68 = var24;
                  break;
               }

               label217: {
                  var26 = pack(var53, var68, var25);
                  var28 = this.M.get(var26);
                  label216:
                  if (var28 != null) {
                     var56 = var28;
                     var68 = 0;
                     if (var2 <= 0L) {
                        break;
                     }

                     if (false) {
                        break label217;
                     }

                     var53 = ((var28.log()) ? 1 : 0);
                     if (var2 >= 1L) {
                        if (var53 == 0) {
                           break label216;
                        }

                        var53 = 0;
                     }

                     if (var2 <= 0L) {
                        continue;
                     }

                     if (var53 == 0) {
                        continue label223;
                     }
                  }

                  var56 = var28;
               }

               var68 = 0;
               break;
            }

            if ((var68 == 0)) {
               if (var56 != null) {
                  var28.j.p.remove(var28);
               }

               var56 = new HomeBirch2.Inner_p(var23, var24, var25, (byte)var22[3], var4);
            }

            HomeBirch2.Inner_p var29 = var56;
            var29.d = var19 + (float)var22[4] * 0.068F;
            var20 = Math.max(var20, var29.d);
            var4.p.add(var29);
            this.M.put(var26, var29);
            if (false) {
               break;
            }
         }

         if (var2 > 0L) {
            float var39 = var20;
            float var40 = 0.0F;
            float var41 = 0.0F;
            float var42 = 0.0F;
            int var43 = 0;
            Iterator var44 = var17.K.iterator();

            label166:
            while (true) {
               int var57 = ((var44.hasNext()) ? 1 : 0);

               float var70;
               label279: {
                  label162: {
                     label161:
                     while (true) {
                        if ((var57) != 0) {
                           int[] var27 = (int[])var44.next();
                           var57 = 0;

                           int var30;
                           long var31;
                           float var33;
                           int var47;
                           int var49;
                           label156:
                           while (true) {
                              if (var2 <= 1L) {
                                 break label162;
                              }

                              if (var57 != 0) {
                                 break label161;
                              }

                              var47 = var4.C + var27[0];
                              var49 = var4.d + var27[1];
                              var30 = var4.w + var27[2];
                              var57 = var49;
                              int var69 = 0;
                              if (var2 >= 0L) {
                                 if (true) {
                                    if (var49 <= var1.heightAt(var47, var30)) {
                                       continue label166;
                                    }

                                    var57 = var47;
                                 }

                                 var69 = var49;
                              }

                              label147: {
                                 var31 = pack(var57, var69, var30);
                                 boolean var60 = this.M.containsKey(var31);
                                 if (var2 > 0L) {
                                    if (!var60) {
                                       break label147;
                                    }

                                    var60 = false;
                                 }

                                 if (!var60) {
                                    continue label166;
                                 }
                              }

                              var33 = Float.MAX_VALUE;
                              Iterator var34 = var17.D.iterator();

                              while (true) {
                                 if (!var34.hasNext()) {
                                    break label156;
                                 }

                                 int[] var35 = (int[])var34.next();
                                 float var36 = (float)(var27[0] - var35[0]);
                                 var57 = 0;
                                 float var37 = (float)(var27[1] - var35[1]);
                                 float var38 = (float)(var27[2] - var35[2]);
                                 var33 = Math.min(var33, var36 * var36 + var37 * var37 * 1.6F + var38 * var38);
                                 if (var2 < 1L) {
                                    break;
                                 }

                                 if (false) {
                                    break label156;
                                 }
                              }
                           }

                           HomeBirch2.Inner_p var50 = new HomeBirch2.Inner_p(var47, var49, var30, (byte)3, var4);
                           var57 = 0;
                           var50.d = var20 + 0.02F + (float)Math.sqrt((double)var33) * 0.058F + var5.nextFloat() * 0.07F;
                           var39 = Math.max(var39, var50.d);
                           var4.p.add(var50);
                           if (var2 < 0L) {
                              continue;
                           }

                           this.M.put(var31, var50);
                           var40 += (float)var47;
                           var41 += (float)var49;
                           var42 += (float)var30;
                           var43++;
                           if (true) {
                              continue label166;
                           }
                        }

                        var61 = var4;
                        var70 = var39;
                        if (var2 <= 0L) {
                           break label279;
                        }

                        var4.T = var39;
                        break;
                     }

                     var57 = var43;
                  }

                  if (var57 <= 0) {
                     break;
                  }

                  var4.q = var40 / (float)var43 + 0.5F;
                  var4.W = var41 / (float)var43 + 0.5F;
                  var61 = var4;
                  var70 = var42 / (float)var43;
               }

               var61.G = var70 + 0.5F;
               float var45 = 0.0F;

               for (HomeBirch2.Inner_p var48 : var4.p) {
                  byte var62 = 0;
                  if (var2 >= 1L) {
                     if (false) {
                        return;
                     }

                     var62 = var48.R;
                  }

                  if (var2 >= 0L) {
                     if (var62 == 3) {
                        var45 = Math.max(var45, Math.abs((float)var48.v + 0.5F - var4.q) + Math.abs((float)var48.X + 0.5F - var4.G));
                     }

                     var62 = 0;
                  }

                  if (var62 != 0) {
                     break;
                  }
               }

               if (var2 >= 0L) {
                  var4.h = Math.max(1.5F, var45 * 0.7F);
               }
               break;
            }

            return;
         }
      }
   }
   private void U(char var1, int var2, short var3, HomeISO885915 var4, HomeBirch2.v var5, SplittableRandom var6) {
      int var10;
      float var11;
      float var12;
      int var10000;
      label149: {
         long var7 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
         boolean var9 = false;
         switch (var5.x) {
            case j:
               var10 = 5;
               var10000 = 0;
               var11 = 4.2F;
               var12 = 0.5F;
               if (var1 < 0) {
                  break label149;
               }

               if (true) {
                  break;
               }
            case I:
               var10 = a(1856, 3200238754771741039L ^ var7);
               var10000 = 0;
               var11 = 3.0F;
               var12 = 0.22F;
               if (var3 <= 0) {
                  break label149;
               }

               if (true) {
                  break;
               }
            default:
               var10 = a(14595, 3662382483436771107L ^ var7);
               var11 = 3.0F;
               var12 = 0.24F;
         }

         var10000 = (int)Math.ceil((double)var11);
      }

      int var13 = var10000;

      label138:
      for (int var14 = -var13; var14 <= var13 || var3 < 0; var14++) {
         int var15 = -var13;

         label135:
         while (true) {
            var10000 = var15;
            int var10001 = var13;

            while (true) {
               label131:
               if (var10000 <= var10001) {
                  label153: {
                     var10000 = var15;
                     var10001 = var15;
                     if (var2 >= 0) {
                        var10000 = var15 * var15;
                        var10001 = var14 * var14;
                        if (var2 < 0) {
                           continue;
                        }

                        float var23 = (float)(var10000 + var10001);
                        if (var2 >= 0) {
                           if (var23 > var11 * var11) {
                              break label153;
                           }

                           float var32;
                           var10000 = (var32 = var6.nextFloat() - var12) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                           var10001 = 0;
                        } else {
                           float var33;
                           var10000 = (var33 = var23 - var11) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1);
                           var10001 = 0;
                        }
                     }

                     if (var10001 == 0) {
                        if (var10000 > 0) {
                           var10000 = 0;
                           if (var1 >= 0) {
                              if (true) {
                                 break label153;
                              }

                              var10000 = var5.C;
                           }
                        } else {
                           var10000 = var5.C;
                        }

                        var10000 += var15;
                     }

                     int var16;
                     int var17;
                     label113: {
                        var16 = var10000;
                        var17 = var5.w + var14;
                        var10000 = var16;
                        if (var2 > 0) {
                           var10001 = var17;
                           if (var1 < 0) {
                              break label113;
                           }

                           var10000 = ((HomeISO885915.inside(var16, var17)) ? 1 : 0);
                        }

                        if (var10000 == 0) {
                           var10000 = 0;
                           if (var1 >= 0) {
                              if (true) {
                                 break label153;
                              }

                              var10000 = var16;
                              var10001 = var17;
                           } else {
                              var10001 = var17;
                           }
                        } else {
                           var10000 = var16;
                           var10001 = var17;
                        }
                     }

                     int var18 = HomeISO885915.index(var10000, var10001);
                     if (var2 <= 0) {
                        if (true) {
                           break;
                        }

                        if (var3 >= 0) {
                           continue label138;
                        }
                        break label131;
                     }

                     if (false) {
                        break label131;
                     }

                     int var19 = var4.m[var18];
                     byte[] var26 = var4.g;
                     var10001 = var18;
                     if (var3 >= 0) {
                        if (var4.g[var18] != 0) {
                           break label153;
                        }

                        var26 = var4.W;
                        var10001 = var18;
                     }

                     var10000 = var26[var10001];
                     byte var31 = 0;
                     if (var3 > 0) {
                        if (true) {
                           if (var10000 != 0) {
                              break label153;
                           }

                           var10000 = Math.abs(var19 + 1 - var5.d);
                           var31 = 2;
                        } else {
                           var31 = 2;
                        }
                     }

                     if (var10000 <= var31 && !this.M.containsKey(pack(var16, var19 + 1, var17))) {
                        HomeBirch2.Inner_p var20 = new HomeBirch2.Inner_p(var16, var19 + 1, var17, (byte)var10, var5);
                        var20.d = var5.T * 0.82F + var6.nextFloat() * 0.45F + (float)Math.sqrt((double)(var15 * var15 + var14 * var14)) * 0.05F;
                        this.f.add(var20);
                        this.M.put(pack(var16, var19 + 1, var17), var20);
                     }
                  }

                  var15++;
               } else if (var3 >= 0) {
                  continue label138;
               }

               while (true) {
                  if (true) {
                     continue label135;
                  }

                  if (var3 >= 0) {
                     continue label138;
                  }
               }
            }
         }
      }
   }
   private static void Q(int var0, int var1, HomeBirch2.r var2, SplittableRandom var3, int var4, byte var5) {
      int var17 = 0;
      byte var18 = 0;
      int var19 = 0;
      byte var21 = 0;
      int var9 = 0;
      byte var8 = 0;

      HomeBirch2.r var10000;
      byte var10001;
      int var10002;
      byte var10003;
      label168:
      while (true) {
         if (var9 < var4) {
            var10000 = var2;
            var10001 = 0;
            var10002 = var9;
         } else {
            var10000 = var2;
            var10001 = 0;
            var10002 = var4;
            if (var1 >= 0) {
               var10002 = var4 - 1;
               var10003 = 0;
               break;
            }
         }

         do {
            var10003 = 0;
            byte var10004 = var8;
            if (var1 >= 0) {
               if (var8 != 0) {
                  break label168;
               }

               var10004 = 0;
            }

            var10000.log(var10001, var10002, 0, var10004, var9);
            var9++;
            if (var8 == 0) {
               continue label168;
            }

            var10000 = var2;
            var10001 = 0;
            var10002 = var4;
         } while (var1 < 0);

         var10002 = var4 - 1;
         var10003 = 0;
         break;
      }

      var10000.crown(var10001, var10002, var10003);
      var9 = var4 - 3;

      label151:
      while (true) {
         int var16 = var9;
         var10001 = (byte)(var4);

         label149:
         while (var16 <= var10001) {
            int var10;
            label146: {
               var10 = var9 - var4;
               var17 = var10;
               byte var23 = var8;
               if (var1 > 0) {
                  if (var8 != 0) {
                     break label146;
                  }

                  var23 = -1;
               }

               var17 = var10 >= var23 ? 1 : 2;
            }

            int var11 = var17;
            int var12 = -var11;

            label139:
            while (true) {
               var16 = var12;

               label136: {
                  label135:
                  while (var16 <= var11 || var5 >= 0) {
                     var18 = var8;
                     if (var0 < 0) {
                        break label139;
                     }

                     if (var8 != 0) {
                        break label136;
                     }

                     int var13 = -var11;

                     while (var13 <= var11) {
                        var16 = var12;
                        if (var8 != 0) {
                           continue label135;
                        }

                        var10001 = var8;
                        if (var1 < 0) {
                           continue label149;
                        }

                        label127: {
                           if (var5 < 0) {
                              if (var8 == 0) {
                                 var19 = Math.abs(var12);
                                 if (var5 < 0) {
                                    if (var19 != var11) {
                                       var19 = 0;
                                       break label127;
                                    }

                                    var19 = var13;
                                 }

                                 if (var8 != 0) {
                                    break label127;
                                 }

                                 var16 = Math.abs(var19);
                                 var10001 = (byte)(var11);
                              } else {
                                 var10001 = (byte)(var11);
                              }
                           }

                           var19 = var16 == var10001 ? 1 : 0;
                        }

                        label116: {
                           label115: {
                              label178: {
                                 int var14 = var19;
                                 int var20 = var14;
                                 byte var24 = var8;
                                 if (var0 > 0) {
                                    if (var8 == 0) {
                                       if (var14 == 0) {
                                          break label178;
                                       }

                                       var20 = var10;
                                       var24 = var8;
                                    } else {
                                       var24 = var8;
                                    }
                                 }

                                 if (var24 == 0) {
                                    if (var20 == 0) {
                                       break label115;
                                    }

                                    float var25;
                                    var20 = (var25 = var3.nextFloat() - 0.5F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
                                 }

                                 if (var20 < 0) {
                                    var21 = var8;
                                    if (var0 < 0) {
                                       break label116;
                                    }

                                    if (var8 == 0) {
                                       break label115;
                                    }
                                 }
                              }

                              var2.leaf(var12, var9, var13);
                           }

                           var13++;
                           var21 = var8;
                        }

                        if (var21 != 0) {
                           break;
                        }
                     }

                     var12++;
                     if (var0 < 0) {
                        break;
                     }

                     if (var8 == 0) {
                        continue label139;
                     }

                     if (var5 < 0) {
                        break;
                     }
                  }

                  var9++;
               }

               var18 = var8;
               break;
            }

            if (var18 != 0) {
               return;
            }
            continue label151;
         }

         return;
      }
   }
   private static void r(HomeBirch2.r var0, SplittableRandom var1, long var2) {
      int var17 = 0;
      int var18 = 0;
      short var10001 = 1856;
      long var10002 = 3200244116078365472L ^ var2;
      int var5 = 7 + var1.nextInt(4);
      byte var4 = 0;
      int var6 = 0;

      HomeBirch2.r var10000;
      byte var10003;
      label45:
      while (true) {
         if (var6 < var5) {
            var10000 = var0;
            var17 = 0;
            var18 = var6;
            var10003 = 0;
            byte var10004 = var4;
            if (var2 > 1L) {
               if (var4 != 0) {
                  break;
               }

               var10004 = 0;
            }

            var0.log(0, var6, 0, var10004, var6);
            var6++;
            if (var4 == 0) {
               continue;
            }
         }

         do {
            var0.blob(var1, 0, var5, 0, 2.7F, 1.9F);
            var10000 = var0;
            var17 = 0;
            if (var2 >= 0L) {
               var18 = var5;
               var10003 = 0;
               break label45;
            }

            var18 = var6;
            var10003 = 0;
            byte var19 = var4;
            if (var2 > 1L) {
               if (var4 != 0) {
                  break label45;
               }

               var19 = 0;
            }

            var0.log(0, var6, 0, var19, var6);
            var6++;
         } while (var4 == 0);
      }

      var10000.crown(var17, var18, var10003);
      var6 = 2 + var1.nextInt(3);
      float var7 = var1.nextFloat() * (float) (Math.PI * 2);
      int var8 = 0;

      while (var8 < var6) {
         float var9 = var7 + (float)var8 * (float) (Math.PI * 2) / (float)var6 + (var1.nextFloat() - 0.5F) * 0.8F;
         int var10 = (int)((float)var5 * 0.45F) + var1.nextInt(Math.max(1, var5 / 3));
         float var11 = 2.6F + var1.nextFloat() * 1.8F;
         float var12 = 1.4F + var1.nextFloat() * 1.6F;
         int var13 = Math.round((float)Math.cos((double)var9) * var11);
         int var14 = Math.round((float)Math.sin((double)var9) * var11);
         int var15 = Math.round((float)var10 + var12);
         var0.branch(0, var10, 0, var13, var15, var14, var10);
         var0.blob(var1, var13, var15, var14, 2.2F, 1.5F);
         var0.crown(var13, var15, var14);
         var8++;
         if (var4 != 0) {
            break;
         }
      }
   }

   private static void E(char param0, short param1, HomeBirch2.r param2, int param3, SplittableRandom param4) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 0
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: iload 1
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
      // 017: lstore 5
      // 019: bipush 0
      // 01a: sipush 24577
      // 01d: ldc2_w 6401046096480935796
      // 020: lload 5
      // 022: lxor
      // 023: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 026: aload 4
      // 028: bipush 4
      // 029: invokevirtual java/util/SplittableRandom.nextInt (I)I
      // 02c: iadd
      // 02d: istore 8
      // 02f: bipush 0
      // 030: istore 9
      // 032: istore 7
      // 034: iload 9
      // 036: iload 8
      // 038: if_icmpge 057
      // 03b: aload 2
      // 03c: iload 7
      // 03e: iload 3
      // 03f: ifge 05d
      // 042: ifne 05c
      // 045: bipush 0
      // 046: iload 9
      // 048: bipush 0
      // 049: bipush 0
      // 04a: iload 9
      // 04c: invokevirtual dev/purxiy/features/home/g$r.log (IIIBI)V
      // 04f: iload 7
      // 051: iinc 9 1
      // 054: ifeq 034
      // 057: iload 0
      // 058: iflt 063
      // 05b: aload 2
      // 05c: bipush 0
      // 05d: iload 8
      // 05f: bipush 0
      // 060: invokevirtual dev/purxiy/features/home/g$r.crown (III)V
      // 063: sipush 3731
      // 066: ldc2_w 5388174362588836336
      // 069: lload 5
      // 06b: lxor
      // 06c: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 06f: newarray 10
      // 071: dup
      // 072: bipush 0
      // 073: bipush 0
      // 074: iastore
      // 075: dup
      // 076: bipush 1
      // 077: bipush 1
      // 078: iastore
      // 079: dup
      // 07a: bipush 2
      // 07b: bipush 1
      // 07c: iastore
      // 07d: dup
      // 07e: bipush 3
      // 07f: bipush 2
      // 080: iastore
      // 081: dup
      // 082: bipush 4
      // 083: bipush 1
      // 084: iastore
      // 085: dup
      // 086: bipush 5
      // 087: bipush 2
      // 088: iastore
      // 089: dup
      // 08a: sipush 27656
      // 08d: ldc2_w 2029475978854470506
      // 090: lload 5
      // 092: lxor
      // 093: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 096: bipush 3
      // 097: iastore
      // 098: dup
      // 099: sipush 1856
      // 09c: ldc2_w 3200335082417223716
      // 09f: lload 5
      // 0a1: lxor
      // 0a2: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 0a5: bipush 2
      // 0a6: iastore
      // 0a7: dup
      // 0a8: sipush 12875
      // 0ab: ldc2_w 8842743192549346623
      // 0ae: lload 5
      // 0b0: lxor
      // 0b1: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 0b4: bipush 3
      // 0b5: iastore
      // 0b6: dup
      // 0b7: sipush 1742
      // 0ba: ldc2_w 5988684479654558123
      // 0bd: lload 5
      // 0bf: lxor
      // 0c0: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 0c3: bipush 2
      // 0c4: iastore
      // 0c5: dup
      // 0c6: sipush 2780
      // 0c9: ldc2_w 8381143257567655350
      // 0cc: lload 5
      // 0ce: lxor
      // 0cf: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 0d2: bipush 3
      // 0d3: iastore
      // 0d4: dup
      // 0d5: sipush 28697
      // 0d8: ldc2_w 5008400999418793845
      // 0db: lload 5
      // 0dd: lxor
      // 0de: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 0e1: bipush 3
      // 0e2: iastore
      // 0e3: astore 9
      // 0e5: bipush 2
      // 0e6: aload 4
      // 0e8: bipush 2
      // 0e9: invokevirtual java/util/SplittableRandom.nextInt (I)I
      // 0ec: iadd
      // 0ed: istore 10
      // 0ef: iload 8
      // 0f1: istore 11
      // 0f3: bipush 0
      // 0f4: istore 12
      // 0f6: iload 11
      // 0f8: iload 10
      // 0fa: if_icmplt 216
      // 0fd: iload 12
      // 0ff: iload 7
      // 101: iload 1
      // 102: iflt 10b
      // 105: ifne 113
      // 108: aload 9
      // 10a: arraylength
      // 10b: if_icmpge 216
      // 10e: aload 9
      // 110: iload 12
      // 112: iaload
      // 113: istore 13
      // 115: iload 13
      // 117: ineg
      // 118: istore 14
      // 11a: iload 14
      // 11c: iload 13
      // 11e: if_icmpgt 207
      // 121: iload 7
      // 123: iload 3
      // 124: ifgt 213
      // 127: ifne 211
      // 12a: iload 13
      // 12c: ineg
      // 12d: istore 15
      // 12f: iload 15
      // 131: iload 13
      // 133: if_icmpgt 1fb
      // 136: iload 14
      // 138: iload 14
      // 13a: iload 7
      // 13c: ifne 11e
      // 13f: imul
      // 140: iload 15
      // 142: iload 15
      // 144: imul
      // 145: iload 3
      // 146: ifgt 0fa
      // 149: iadd
      // 14a: istore 16
      // 14c: iload 7
      // 14e: iload 0
      // 14f: iflt 1f8
      // 152: ifne 1f6
      // 155: iload 16
      // 157: iload 1
      // 158: iflt 16f
      // 15b: i2f
      // 15c: iload 13
      // 15e: iload 13
      // 160: imul
      // 161: i2f
      // 162: iload 13
      // 164: i2f
      // 165: ldc 0.5
      // 167: fmul
      // 168: fadd
      // 169: fcmpl
      // 16a: ifgt 1f3
      // 16d: iload 13
      // 16f: iload 7
      // 171: iload 3
      // 172: ifge 179
      // 175: ifne 1b1
      // 178: bipush 2
      // 179: iload 3
      // 17a: ifgt 187
      // 17d: if_icmplt 1af
      // 180: iload 14
      // 182: invokestatic java/lang/Math.abs (I)I
      // 185: iload 7
      // 187: iload 3
      // 188: ifgt 190
      // 18b: ifne 1b1
      // 18e: iload 13
      // 190: iload 0
      // 191: iflt 19e
      // 194: if_icmpne 1af
      // 197: iload 15
      // 199: invokestatic java/lang/Math.abs (I)I
      // 19c: iload 7
      // 19e: iload 0
      // 19f: iflt 1b3
      // 1a2: ifne 1b1
      // 1a5: iload 13
      // 1a7: if_icmpne 1af
      // 1aa: iload 7
      // 1ac: ifeq 1f3
      // 1af: iload 13
      // 1b1: iload 7
      // 1b3: iload 1
      // 1b4: ifle 1c2
      // 1b7: ifne 1c0
      // 1ba: bipush 3
      // 1bb: if_icmpne 1e9
      // 1be: iload 16
      // 1c0: iload 7
      // 1c2: iload 3
      // 1c3: ifgt 1d5
      // 1c6: ifne 1e1
      // 1c9: sipush 29415
      // 1cc: ldc2_w 4003281269176438151
      // 1cf: lload 5
      // 1d1: lxor
      // 1d2: invokestatic dev/purxiy/features/home/g.a (IJ)I
      // 1d5: if_icmplt 1e9
      // 1d8: aload 4
      // 1da: invokevirtual java/util/SplittableRandom.nextFloat ()F
      // 1dd: ldc_w 0.35
      // 1e0: fcmpg
      // 1e1: ifge 1e9
      // 1e4: iload 7
      // 1e6: ifeq 1f3
      // 1e9: aload 2
      // 1ea: iload 14
      // 1ec: iload 11
      // 1ee: iload 15
      // 1f0: invokevirtual dev/purxiy/features/home/g$r.leaf (III)V
      // 1f3: iinc 15 1
      // 1f6: iload 7
      // 1f8: ifeq 12f
      // 1fb: iinc 14 1
      // 1fe: iload 1
      // 1ff: iflt 20e
      // 202: iload 7
      // 204: ifeq 11a
      // 207: iload 1
      // 208: iflt 121
      // 20b: iinc 11 -1
      // 20e: iinc 12 1
      // 211: iload 7
      // 213: ifeq 0f6
      // 216: iload 3
      // 217: ifgt 10e
      // 21a: aload 2
      // 21b: bipush 0
      // 21c: iload 8
      // 21e: bipush 1
      // 21f: iadd
      // 220: bipush 0
      // 221: invokevirtual dev/purxiy/features/home/g$r.leaf (III)V
      // 224: return
   }

   private static void M(HomeBirch2.r param0, SplittableRandom param1, long param2) {
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: bipush 2
      // 002: aload 1
      // 003: bipush 2
      // 004: invokevirtual java/util/SplittableRandom.nextInt (I)I
      // 007: iadd
      // 008: istore 5
      // 00a: istore 4
      // 00c: bipush 0
      // 00d: istore 6
      // 00f: iload 6
      // 011: iload 5
      // 013: if_icmpge 034
      // 016: iload 4
      // 018: lload 2
      // 019: lconst_1
      // 01a: lcmp
      // 01b: iflt 031
      // 01e: ifne 04e
      // 021: aload 0
      // 022: bipush 0
      // 023: iload 6
      // 025: bipush 0
      // 026: bipush 0
      // 027: iload 6
      // 029: invokevirtual dev/purxiy/features/home/g$r.log (IIIBI)V
      // 02c: iload 4
      // 02e: iinc 6 1
      // 031: ifeq 00f
      // 034: aload 1
      // 035: invokevirtual java/util/SplittableRandom.nextFloat ()F
      // 038: ldc_w 0.35
      // 03b: lload 2
      // 03c: lconst_0
      // 03d: lcmp
      // 03e: ifle 058
      // 041: fcmpg
      // 042: iload 4
      // 044: ifne 04b
      // 047: ifge 04e
      // 04a: bipush 3
      // 04b: goto 04f
      // 04e: bipush 2
      // 04f: istore 6
      // 051: aload 1
      // 052: invokevirtual java/util/SplittableRandom.nextFloat ()F
      // 055: ldc_w 6.2831855
      // 058: fmul
      // 059: fstore 7
      // 05b: bipush 0
      // 05c: istore 8
      // 05e: iload 8
      // 060: iload 6
      // 062: if_icmpge 244
      // 065: fload 7
      // 067: iload 8
      // 069: i2f
      // 06a: ldc_w 6.2831855
      // 06d: fmul
      // 06e: iload 6
      // 070: i2f
      // 071: fdiv
      // 072: fadd
      // 073: aload 1
      // 074: invokevirtual java/util/SplittableRandom.nextFloat ()F
      // 077: ldc 0.5
      // 079: fsub
      // 07a: ldc 0.6
      // 07c: fmul
      // 07d: fadd
      // 07e: fstore 9
      // 080: bipush 3
      // 081: aload 1
      // 082: bipush 2
      // 083: invokevirtual java/util/SplittableRandom.nextInt (I)I
      // 086: iadd
      // 087: istore 10
      // 089: fload 9
      // 08b: f2d
      // 08c: invokestatic java/lang/Math.cos (D)D
      // 08f: d2f
      // 090: iload 10
      // 092: i2f
      // 093: fmul
      // 094: ldc_w 0.95
      // 097: fmul
      // 098: invokestatic java/lang/Math.round (F)I
      // 09b: istore 11
      // 09d: fload 9
      // 09f: f2d
      // 0a0: invokestatic java/lang/Math.sin (D)D
      // 0a3: d2f
      // 0a4: iload 10
      // 0a6: i2f
      // 0a7: fmul
      // 0a8: ldc_w 0.95
      // 0ab: fmul
      // 0ac: invokestatic java/lang/Math.round (F)I
      // 0af: istore 12
      // 0b1: iload 5
      // 0b3: bipush 1
      // 0b4: isub
      // 0b5: iload 10
      // 0b7: i2f
      // 0b8: ldc_w 0.9
      // 0bb: fmul
      // 0bc: invokestatic java/lang/Math.round (F)I
      // 0bf: iadd
      // 0c0: istore 13
      // 0c2: aload 0
      // 0c3: bipush 0
      // 0c4: iload 5
      // 0c6: bipush 1
      // 0c7: isub
      // 0c8: bipush 0
      // 0c9: iload 11
      // 0cb: iload 13
      // 0cd: iload 12
      // 0cf: iload 5
      // 0d1: bipush 1
      // 0d2: isub
      // 0d3: invokevirtual dev/purxiy/features/home/g$r.branch (IIIIIII)V
      // 0d6: iload 13
      // 0d8: bipush 1
      // 0d9: iadd
      // 0da: istore 14
      // 0dc: aload 0
      // 0dd: iload 11
      // 0df: iload 14
      // 0e1: iload 12
      // 0e3: invokevirtual dev/purxiy/features/home/g$r.crown (III)V
      // 0e6: bipush 4
      // 0e7: newarray 6
      // 0e9: dup
      // 0ea: bipush 0
      // 0eb: ldc_w 3.0
      // 0ee: fastore
      // 0ef: dup
      // 0f0: bipush 1
      // 0f1: ldc_w 3.8
      // 0f4: fastore
      // 0f5: dup
      // 0f6: bipush 2
      // 0f7: ldc_w 3.5
      // 0fa: fastore
      // 0fb: dup
      // 0fc: bipush 3
      // 0fd: ldc_w 2.2
      // 100: fastore
      // 101: astore 15
      // 103: bipush 0
      // 104: istore 16
      // 106: iload 16
      // 108: aload 15
      // 10a: arraylength
      // 10b: if_icmpge 236
      // 10e: iload 16
      // 110: bipush 1
      // 111: isub
      // 112: istore 17
      // 114: aload 15
      // 116: iload 4
      // 118: ifne 101
      // 11b: iload 16
      // 11d: lload 2
      // 11e: lconst_1
      // 11f: lcmp
      // 120: iflt 118
      // 123: faload
      // 124: aload 1
      // 125: invokevirtual java/util/SplittableRandom.nextFloat ()F
      // 128: ldc 0.3
      // 12a: fmul
      // 12b: fsub
      // 12c: fstore 18
      // 12e: fload 18
      // 130: f2d
      // 131: invokestatic java/lang/Math.ceil (D)D
      // 134: d2i
      // 135: istore 19
      // 137: iload 19
      // 139: ineg
      // 13a: istore 20
      // 13c: iload 20
      // 13e: iload 19
      // 140: if_icmpgt 228
      // 143: iload 19
      // 145: iload 4
      // 147: ifne 108
      // 14a: ineg
      // 14b: lload 2
      // 14c: lconst_0
      // 14d: lcmp
      // 14e: ifle 112
      // 151: istore 21
      // 153: iload 21
      // 155: iload 19
      // 157: if_icmpgt 21a
      // 15a: iload 20
      // 15c: iload 20
      // 15e: iload 4
      // 160: ifne 140
      // 163: imul
      // 164: iload 21
      // 166: iload 21
      // 168: lload 2
      // 169: lconst_0
      // 16a: lcmp
      // 16b: iflt 160
      // 16e: imul
      // 16f: iadd
      // 170: i2d
      // 171: invokestatic java/lang/Math.sqrt (D)D
      // 174: d2f
      // 175: fstore 22
      // 177: fload 22
      // 179: fload 18
      // 17b: fcmpl
      // 17c: iload 4
      // 17e: lload 2
      // 17f: lconst_1
      // 180: lcmp
      // 181: ifle 199
      // 184: ifne 197
      // 187: ifle 195
      // 18a: iload 4
      // 18c: lload 2
      // 18d: lconst_0
      // 18e: lcmp
      // 18f: iflt 217
      // 192: ifeq 212
      // 195: iload 17
      // 197: iload 4
      // 199: ifne 1e0
      // 19c: ifge 1d2
      // 19f: fload 22
      // 1a1: iload 4
      // 1a3: ifne 1ba
      // 1a6: fload 18
      // 1a8: ldc_w 1.3
      // 1ab: fsub
      // 1ac: fcmpg
      // 1ad: lload 2
      // 1ae: lconst_1
      // 1af: lcmp
      // 1b0: ifle 217
      // 1b3: iflt 212
      // 1b6: aload 1
      // 1b7: invokevirtual java/util/SplittableRandom.nextFloat ()F
      // 1ba: ldc_w 0.55
      // 1bd: fcmpg
      // 1be: lload 2
      // 1bf: lconst_1
      // 1c0: lcmp
      // 1c1: iflt 1c9
      // 1c4: ifge 1ff
      // 1c7: iload 4
      // 1c9: lload 2
      // 1ca: lconst_0
      // 1cb: lcmp
      // 1cc: iflt 217
      // 1cf: ifeq 212
      // 1d2: fload 22
      // 1d4: iload 4
      // 1d6: ifne 1e7
      // 1d9: fload 18
      // 1db: ldc_w 0.8
      // 1de: fsub
      // 1df: fcmpl
      // 1e0: ifle 1ff
      // 1e3: aload 1
      // 1e4: invokevirtual java/util/SplittableRandom.nextFloat ()F
      // 1e7: ldc_w 0.35
      // 1ea: fcmpg
      // 1eb: lload 2
      // 1ec: lconst_1
      // 1ed: lcmp
      // 1ee: iflt 1f6
      // 1f1: ifge 1ff
      // 1f4: iload 4
      // 1f6: lload 2
      // 1f7: lconst_1
      // 1f8: lcmp
      // 1f9: ifle 217
      // 1fc: ifeq 212
      // 1ff: aload 0
      // 200: iload 11
      // 202: iload 20
      // 204: iadd
      // 205: iload 14
      // 207: iload 17
      // 209: iadd
      // 20a: iload 12
      // 20c: iload 21
      // 20e: iadd
      // 20f: invokevirtual dev/purxiy/features/home/g$r.leaf (III)V
      // 212: iinc 21 1
      // 215: iload 4
      // 217: ifeq 153
      // 21a: lload 2
      // 21b: lconst_1
      // 21c: lcmp
      // 21d: ifle 231
      // 220: iinc 20 1
      // 223: iload 4
      // 225: ifeq 13c
      // 228: lload 2
      // 229: lconst_0
      // 22a: lcmp
      // 22b: ifle 143
      // 22e: iinc 16 1
      // 231: iload 4
      // 233: ifeq 106
      // 236: iinc 8 1
      // 239: lload 2
      // 23a: lconst_0
      // 23b: lcmp
      // 23c: iflt 10e
      // 23f: iload 4
      // 241: ifeq 05e
      // 244: return
   }

   static long pack(int var0, int var1, int var2) {
      return (long)(var0 & 67108863) << 38 | (long)(var2 & 67108863) << 12 | (long)(var1 & 4095);
   }
   static {
      String[] var13 = new String[4];
      int var11 = 0;
      String var10 = "û \u0089O¨\u0084\u0003\u0093\u0010\u0002";
      int var12 = "û \u0089O¨\u0084\u0003\u0093\u0010\u0002".length();
      char var9 = 6;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var45;
            label65: {
               char[] var27 = var10000.toCharArray();
               int var10003 = var27.length;
               int var14 = 0;
               var45 = var27;
               int _vf_len_1 = var10003;
               char[] var55;
               int var10004;
               if (var10003 <= 1) {
                  var55 = var27;
                  var10004 = var14;
               } else {
                  var45 = var27;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var55 = var27;
                  var10004 = var14;
               }

               while (true) {
                  var55[var10004] = (char)(var55[var10004] ^ switch (var14 % 7) {
                     case 0 -> 69;
                     case 1 -> 48;
                     case 2 -> 21;
                     case 3 -> 70;
                     case 4 -> 100;
                     case 5 -> 27;
                     default -> 30;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var55 = var45;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var55 = var45;
                     var10004 = var14;
                  }
               }
            }

            String var62 = new String(var45).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var62;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[4];
                     long var0 = 138516408502217L;
                     long[] var6 = new long[18];
                     int var3 = 0;
                     String var4 = "¹¹²3j\"ÃÌ³\u0005m8F$BMfýqÝp ûÄãªb\u001aô\u008et1º0Zöî¬¶a{\u001c(çs\b|¥\u0080;æó _(\u0083Úr?~ºiJ\u0013\u0085gø\u001a\u0010\u0081´\u0091YÚXJ´×{Øúú¡ÄM{\u00adÚmþ\u009eöï\u0081¾ãùåP@\u0098\u0000{\u0002»®EP]±«k\u0014î^;yjÎS¡\fR\"\u0098eý\u0081";
                     int var5 = "¹¹²3j\"ÃÌ³\u0005m8F$BMfýqÝp ûÄãªb\u001aô\u008et1º0Zöî¬¶a{\u001c(çs\b|¥\u0080;æó _(\u0083Úr?~ºiJ\u0013\u0085gø\u001a\u0010\u0081´\u0091YÚXJ´×{Øúú¡ÄM{\u00adÚmþ\u009eöï\u0081¾ãùåP@\u0098\u0000{\u0002»®EP]±«k\u0014î^;yjÎS¡\fR\"\u0098eý\u0081"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var34 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var34 = var3++;
                        long var51 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var66 = var51 ^ var0;
                           switch (var63) {
                              case 0:
                                 var19[var34] = var66;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new Integer[18];
                                    short var20 = 26969;
                                    s = 2;
                                    short var21 = 31328;
                                    k = 3;
                                    short var22 = 16221;
                                    U = 7;
                                    short var23 = 14382;
                                    J = 5;
                                    short var24 = 28651;
                                    i = 6;
                                    short var25 = 12477;
                                    o = 4;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var34] = var66;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "2»}û`xvØ\u0006\u000e¥,ü5¤\u009c";
                                 var5 = "2»}û`xvØ\u0006\u000e¥,ü5¤\u009c".length();
                                 var2 = 0;
                           }

                           int var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var34 = var3++;
                           var51 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var62;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "V×9\u00adZ#\u0005\u0083\u0004µç$";
                  var12 = "V×9\u00adZ#\u0005\u0083\u0004µç$".length();
                  var9 = 6;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 21891) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 28;
            case 1 -> 101;
            case 2 -> 50;
            case 3 -> 9;
            case 4 -> 123;
            case 5 -> 111;
            case 6 -> 114;
            case 7 -> 4;
            case 8 -> 93;
            case 9 -> 74;
            case 10 -> 224;
            case 11 -> 213;
            case 12 -> 32;
            case 13 -> 138;
            case 14 -> 141;
            case 15 -> 198;
            case 16 -> 247;
            case 17 -> 136;
            case 18 -> 76;
            case 19 -> 72;
            case 20 -> 235;
            case 21 -> 177;
            case 22 -> 154;
            case 23 -> 171;
            case 24 -> 14;
            case 25 -> 8;
            case 26 -> 86;
            case 27 -> 66;
            case 28 -> 115;
            case 29 -> 252;
            case 30 -> 172;
            case 31 -> 39;
            case 32 -> 158;
            case 33 -> 132;
            case 34 -> 200;
            case 35 -> 40;
            case 36 -> 49;
            case 37 -> 103;
            case 38 -> 211;
            case 39 -> 206;
            case 40 -> 62;
            case 41 -> 245;
            case 42 -> 164;
            case 43 -> 188;
            case 44 -> 64;
            case 45 -> 174;
            case 46 -> 119;
            case 47 -> 58;
            case 48 -> 6;
            case 49 -> 192;
            case 50 -> 65;
            case 51 -> 195;
            case 52 -> 95;
            case 53 -> 56;
            case 54 -> 239;
            case 55 -> 222;
            case 56 -> 53;
            case 57 -> 70;
            case 58 -> 185;
            case 59 -> 201;
            case 60 -> 137;
            case 61 -> 216;
            case 62 -> 162;
            case 63 -> 180;
            case 64 -> 219;
            case 65 -> 1;
            case 66 -> 42;
            case 67 -> 176;
            case 68 -> 118;
            case 69 -> 35;
            case 70 -> 225;
            case 71 -> 38;
            case 72 -> 102;
            case 73 -> 80;
            case 74 -> 112;
            case 75 -> 144;
            case 76 -> 147;
            case 77 -> 128;
            case 78 -> 202;
            case 79 -> 234;
            case 80 -> 240;
            case 81 -> 19;
            case 82 -> 215;
            case 83 -> 90;
            case 84 -> 31;
            case 85 -> 15;
            case 86 -> 92;
            case 87 -> 223;
            case 88 -> 71;
            case 89 -> 193;
            case 90 -> 231;
            case 91 -> 184;
            case 92 -> 133;
            case 93 -> 106;
            case 94 -> 77;
            case 95 -> 204;
            case 96 -> 250;
            case 97 -> 105;
            case 98 -> 251;
            case 99 -> 43;
            case 100 -> 21;
            case 101 -> 139;
            case 102 -> 131;
            case 103 -> 246;
            case 104 -> 11;
            case 105 -> 117;
            case 106 -> 0;
            case 107 -> 27;
            case 108 -> 122;
            case 109 -> 22;
            case 110 -> 140;
            case 111 -> 143;
            case 112 -> 47;
            case 113 -> 83;
            case 114 -> 126;
            case 115 -> 135;
            case 116 -> 17;
            case 117 -> 91;
            case 118 -> 230;
            case 119 -> 48;
            case 120 -> 173;
            case 121 -> 233;
            case 122 -> 36;
            case 123 -> 25;
            case 124 -> 187;
            case 125 -> 190;
            case 126 -> 169;
            case 127 -> 167;
            case 128 -> 212;
            case 129 -> 241;
            case 130 -> 107;
            case 131 -> 12;
            case 132 -> 209;
            case 133 -> 96;
            case 134 -> 54;
            case 135 -> 113;
            case 136 -> 94;
            case 137 -> 44;
            case 138 -> 191;
            case 139 -> 218;
            case 140 -> 183;
            case 141 -> 232;
            case 142 -> 84;
            case 143 -> 23;
            case 144 -> 125;
            case 145 -> 151;
            case 146 -> 150;
            case 147 -> 73;
            case 148 -> 88;
            case 149 -> 69;
            case 150 -> 127;
            case 151 -> 79;
            case 152 -> 179;
            case 153 -> 160;
            case 154 -> 78;
            case 155 -> 18;
            case 156 -> 181;
            case 157 -> 16;
            case 158 -> 182;
            case 159 -> 194;
            case 160 -> 29;
            case 161 -> 34;
            case 162 -> 130;
            case 163 -> 153;
            case 164 -> 237;
            case 165 -> 75;
            case 166 -> 226;
            case 167 -> 165;
            case 168 -> 163;
            case 169 -> 159;
            case 170 -> 210;
            case 171 -> 67;
            case 172 -> 109;
            case 173 -> 214;
            case 174 -> 255;
            case 175 -> 186;
            case 176 -> 253;
            case 177 -> 207;
            case 178 -> 221;
            case 179 -> 82;
            case 180 -> 51;
            case 181 -> 161;
            case 182 -> 10;
            case 183 -> 157;
            case 184 -> 2;
            case 185 -> 145;
            case 186 -> 243;
            case 187 -> 24;
            case 188 -> 227;
            case 189 -> 148;
            case 190 -> 33;
            case 191 -> 203;
            case 192 -> 99;
            case 193 -> 81;
            case 194 -> 129;
            case 195 -> 166;
            case 196 -> 7;
            case 197 -> 244;
            case 198 -> 26;
            case 199 -> 108;
            case 200 -> 41;
            case 201 -> 124;
            case 202 -> 57;
            case 203 -> 3;
            case 204 -> 196;
            case 205 -> 249;
            case 206 -> 146;
            case 207 -> 208;
            case 208 -> 61;
            case 209 -> 110;
            case 210 -> 189;
            case 211 -> 97;
            case 212 -> 59;
            case 213 -> 60;
            case 214 -> 242;
            case 215 -> 63;
            case 216 -> 229;
            case 217 -> 104;
            case 218 -> 155;
            case 219 -> 120;
            case 220 -> 134;
            case 221 -> 220;
            case 222 -> 85;
            case 223 -> 170;
            case 224 -> 217;
            case 225 -> 178;
            case 226 -> 199;
            case 227 -> 236;
            case 228 -> 248;
            case 229 -> 20;
            case 230 -> 87;
            case 231 -> 156;
            case 232 -> 5;
            case 233 -> 13;
            case 234 -> 142;
            case 235 -> 168;
            case 236 -> 37;
            case 237 -> 100;
            case 238 -> 89;
            case 239 -> 45;
            case 240 -> 30;
            case 241 -> 149;
            case 242 -> 55;
            case 243 -> 228;
            case 244 -> 98;
            case 245 -> 175;
            case 246 -> 205;
            case 247 -> 46;
            case 248 -> 254;
            case 249 -> 68;
            case 250 -> 52;
            case 251 -> 238;
            case 252 -> 116;
            case 253 -> 152;
            case 254 -> 197;
            default -> 121;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17218;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   static final class Inner_p {
      final int v;
      final int P;
      final int X;
      final byte R;
      final HomeBirch2.v j;
      float d;

      Inner_p(int var1, int var2, int var3, byte var4, HomeBirch2.v var5) {
         this.v = var1;
         this.P = var2;
         this.X = var3;
         this.R = var4;
         this.j = var5;
      }

      boolean log() {
         return this.R <= 2;
      }
   }

   private static final class r {
      final List<int[]> O = new ArrayList<>();
      final List<int[]> K = new ArrayList<>();
      final List<int[]> D = new ArrayList<>();

      void log(int var1, int var2, int var3, byte var4, int var5) {
         this.O.add(new int[]{var1, var2, var3, var4, var5});
      }

      void leaf(int var1, int var2, int var3) {
         this.K.add(new int[]{var1, var2, var3});
      }

      void crown(int var1, int var2, int var3) {
         this.D.add(new int[]{var1, var2, var3});
      }

      void branch(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         int var8 = var4 - var1;
         int var9 = var5 - var2;
         int var10 = var6 - var3;
         int var11 = Math.max(Math.abs(var8), Math.max(Math.abs(var9), Math.abs(var10)));
         int var12 = var1;
         int var13 = var2;
         int var14 = var3;

         for (int var15 = 1; var15 <= var11; var15++) {
            int var16 = Math.round((float)var1 + (float)var8 * (float)var15 / (float)var11);
            int var17 = Math.round((float)var2 + (float)var9 * (float)var15 / (float)var11);
            int var18 = Math.round((float)var3 + (float)var10 * (float)var15 / (float)var11);
            int var19 = Math.abs(var16 - var12);
            int var20 = Math.abs(var17 - var13);
            int var21 = Math.abs(var18 - var14);
            int var22 = var20 >= var19 && var20 >= var21 ? 0 : (var19 >= var21 ? 1 : 2);
            this.log(var16, var17, var18, (byte)var22, var7 + var15);
            var12 = var16;
            var13 = var17;
            var14 = var18;
         }
      }

      void blob(SplittableRandom var1, int var2, int var3, int var4, float var5, float var6) {
         int var7 = (int)Math.ceil((double)var5);
         int var8 = (int)Math.ceil((double)var6);

         for (int var9 = -var8; var9 <= var8; var9++) {
            for (int var10 = -var7; var10 <= var7; var10++) {
               for (int var11 = -var7; var11 <= var7; var11++) {
                  float var12 = (float)(var10 * var10 + var11 * var11) / (var5 * var5) + (float)(var9 * var9) / (var6 * var6);
                  if (!(var12 > 1.0F) && (!(var12 > 0.68F) || !(var1.nextFloat() < 0.38F))) {
                     this.leaf(var2 + var10, var3 + var9, var4 + var11);
                  }
               }
            }
         }
      }
   }

   static final class v {
      final int C;
      final int d;
      final int w;
      final HomeBirch2.x x;
      final float H;
      final List<HomeBirch2.Inner_p> p = new ArrayList<>();
      final List<int[]> Z = new ArrayList<>();
      float T;
      float q;
      float W;
      float G;
      float h;

      v(int var1, int var2, int var3, HomeBirch2.x var4, float var5) {
         this.C = var1;
         this.d = var2;
         this.w = var3;
         this.x = var4;
         this.H = var5;
      }

      boolean cherry() {
         return this.x == HomeBirch2.x.j;
      }
   }

   static enum x {
      E(),
      w(),
      t(),
      p(),
      j(),
      I;

      private static final long a;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         long var7 = 27997248059318L;
         String[] var0 = new String[6];
         int var4 = 0;
         String var3 = "t\u0005+f\n?\u0003h\u00142\ta\u00147p\u0010%\u0000f\u001e\u0005e\u001c+p\u0001";
         int var5 = "t\u0005+f\n?\u0003h\u00142\ta\u00147p\u0010%\u0000f\u001e\u0005e\u001c+p\u0001".length();
         char var2 = 6;
         int var12 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var12, var12 + var2);
            int var10001 = -1;

            while (true) {
               char[] var25;
               label48: {
                  char[] var15 = var10000.toCharArray();
                  int var10003 = var15.length;
                  int var6 = 0;
                  var25 = var15;
                  int _vf_len_2 = var10003;
                  char[] var34;
                  int var10004;
                  if (var10003 <= 1) {
                     var34 = var15;
                     var10004 = var6;
                  } else {
                     var25 = var15;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var34 = var15;
                     var10004 = var6;
                  }

                  while (true) {
                     var34[var10004] = (char)(var34[var10004] ^ switch (var6 % 7) {
                        case 0 -> 39;
                        case 1 -> 85;
                        case 2 -> 121;
                        case 3 -> 51;
                        case 4 -> 73;
                        case 5 -> 122;
                        default -> 79;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var34 = var25;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var34 = var25;
                        var10004 = var6;
                     }
                  }
               }

               String var41 = new String(var25).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var41;
                     if ((var12 += var2) >= var5) {
                        long var31 = -9063162564287498320L ^ var7;
                        byte var22 = -1;
                        a = var31;






                        break _vf_static;
                     }

                     var2 = var3.charAt(var12);
                     break;
                  default:
                     var0[var4++] = var41;
                     if ((var12 += var2) < var5) {
                        var2 = var3.charAt(var12);
                        continue label53;
                     }

                     var3 = "d\u001d<a\u001b#\ns\u00145\u007f\u00168\u0006u\u00161";
                     var5 = "d\u001d<a\u001b#\ns\u00145\u007f\u00168\u0006u\u00161".length();
                     var2 = 6;
                     var12 = -1;
               }

               var10000 = var3.substring(++var12, var12 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }
}
