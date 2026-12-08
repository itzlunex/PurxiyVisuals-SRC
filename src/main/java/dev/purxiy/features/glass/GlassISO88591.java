package dev.purxiy.features.glass;

import dev.purxiy.loader.fabric.mixin.ModelPartAccessor;
import dev.purxiy.loader.fabric.mixin.RenderTypeAccessor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1058;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_5611;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_12247.class_12337;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import javax.annotation.Nullable;

final class GlassISO88591 {
   static int E;
   static final int L = 1;
   static int p;
   static int B;
   private float[] H = new float[49152];
   private int[] K = new int[4096];
   private int[] k = new int[4096];
   private int m;
   private final List<GlassISO88591.s> C = new ArrayList<>();
   @Nullable
   private class_12337 b;
   private int X;
   private final Vector3f d = new Vector3f();
   private final Vector3f l = new Vector3f();
   private final float[] g = new float[8];
   private final float[] u = new float[12];
   private static String a;
   private static long[] c;
   private static Integer[] e;

   void reset() {
      this.m = 0;
      this.C.clear();
      this.b = null;
   }

   boolean isEmpty() {
      return this.m == 0;
   }

   List<GlassISO88591.s> runs() {
      long var1 = 57054666973045L;
      long var3 = var1 ^ 113123414940351L;
      this.p(var3);
      return this.C;
   }

   float[] data() {
      return this.H;
   }

   int[] lights() {
      return this.K;
   }

   int[] meta() {
      return this.k;
   }

   int vertices() {
      return this.m;
   }

   void quads(class_4665 var1, List<class_777> var2, class_1921 var3, int var4, int var5, int var6) {
      long var7 = 119064841026950L;
      long var9 = var7 ^ 137943632398000L;
      long var11 = var7 ^ 103762018208713L;
      if (!var2.isEmpty() && this.U(var11, var3)) {
         Matrix4f var13 = var1.method_23761();

         for (class_777 var15 : var2) {
            var1.method_56821(var15.comp_3723().method_68072(), this.l);

            for (int var16 = 0; var16 < 4; var16++) {
               Vector3fc var17 = var15.method_76648(var16);
               var13.transformPosition(var17.x(), var17.y(), var17.z(), this.d);
               this.u[var16 * 3] = this.d.x;
               this.u[var16 * 3 + 1] = this.d.y;
               this.u[var16 * 3 + 2] = this.d.z;
               long var18 = var15.method_76649(var16);
               this.g[var16 * 2] = class_5611.method_76641(var18);
               this.g[var16 * 2 + 1] = class_5611.method_76642(var18);
            }

            int var20 = var6 | 4;
            if (edgeStrip(this.g, var15.comp_3724())) {
               var20 |= 1;
            }

            this.Y(this.u, var9, this.g, this.l, var4, var5, var20);
         }
      }
   }

   static boolean edgeStrip(float[] var0, class_1058 var1) {
      int var2 = var1.method_45851().method_45807();
      int var3 = var1.method_45851().method_45815();
      float var4 = Math.abs(var1.method_4577() - var1.method_4594()) / (float)Math.max(1, var2);
      float var5 = Math.abs(var1.method_4575() - var1.method_4593()) / (float)Math.max(1, var3);
      return edgeStrip(var0, var4, var5);
   }

   static boolean edgeStrip(float[] var0, float var1, float var2) {
      float var3 = Math.min(Math.min(var0[0], var0[2]), Math.min(var0[4], var0[6]));
      float var4 = Math.max(Math.max(var0[0], var0[2]), Math.max(var0[4], var0[6]));
      float var5 = Math.min(Math.min(var0[1], var0[3]), Math.min(var0[5], var0[7]));
      float var6 = Math.max(Math.max(var0[1], var0[3]), Math.max(var0[5], var0[7]));
      return var4 - var3 < var1 * 1.5F || var6 - var5 < var2 * 1.5F;
   }

   void part(class_630 var1, class_4587 var2, class_1921 var3, @Nullable class_1058 var4, int var5, int var6, int var7, Set<class_630> var8) {
      long var9 = 6023474121718L;
      long var11 = var9 ^ 60943316319673L;
      long var13 = var9 ^ 54827609460357L;
      if (this.U(var11, var3)) {
         this.I(var1, var2, var13, var4, var5, var6, var7, var8);
      }
   }

   private void I(class_630 var1, class_4587 var2, @Nullable long var3, class_1058 var5, int var6, int var7, int var8, Set var9) {
      int var31 = 0;
      long var10 = var3 ^ 41350059671109L;
      long var12 = var3 ^ 0L;
      boolean var14 = false;
      if (var1.field_3665 && !var9.contains(var1)) {
         ModelPartAccessor var15 = (ModelPartAccessor)(Object)var1;
         if (var3 > 0L) {
            var2.method_22903();
            var1.method_22703(var2);
         }

         if (!var1.field_38456) {
            class_4665 var16 = var2.method_23760();
            Matrix4f var17 = var16.method_23761();

            for (class_628 var19 : var15.purxiy$cubes()) {
               class_593[] var20 = var19.field_3649;
               int var21 = var20.length;

               label115:
               while (true) {
                  int var22 = 0;

                  int var32;
                  label111:
                  do {
                     var32 = var22;

                     label107:
                     while (true) {
                        int var10001 = var21;

                        class_618[] var24;
                        while (true) {
                           if (var32 >= var10001) {
                              break label111;
                           }

                           class_593 var23 = var20[var22];
                           var31 = 0;
                           var24 = var23.comp_3184();
                           if (var3 < 0L) {
                              break;
                           }

                           if (true) {
                              var32 = var24.length;
                              var10001 = 4;
                              if (var3 <= 0L) {
                                 continue;
                              }

                              if (var32 != 4) {
                                 var32 = 0;
                                 if (var3 <= 1L) {
                                    continue label111;
                                 }

                                 if (true) {
                                    break label107;
                                 }
                              }

                              var16.method_56821(var23.comp_3185(), this.l);
                           }

                           var31 = 0;
                           break;
                        }

                        int var25 = var31;

                        while (var25 < 4) {
                           class_618 var26 = var24[var25];
                           var17.transformPosition(var26.method_74250(), var26.method_74251(), var26.method_74252(), this.d);
                           this.u[var25 * 3] = this.d.x;
                           var32 = 0;
                           this.u[var25 * 3 + 1] = this.d.y;
                           this.u[var25 * 3 + 2] = this.d.z;
                           if (var3 <= 1L) {
                              continue label107;
                           }

                           float var27 = var26.comp_3187();
                           float var28 = var26.comp_3188();
                           if (var3 > 1L) {
                              if (true) {
                                 label86: {
                                    class_1058 var33 = var5;
                                    if (var3 > 1L) {
                                       if (var5 == null) {
                                          break label86;
                                       }

                                       var27 = var5.method_4580(var27);
                                       var33 = var5;
                                    }

                                    var28 = var33.method_4570(var28);
                                 }

                                 this.g[var25 * 2] = var27;
                                 this.g[var25 * 2 + 1] = var28;
                                 var25++;
                              }

                              var32 = 0;
                           }

                           if (var32 != 0) {
                              break;
                           }
                        }

                        if (var3 < 0L) {
                           continue label115;
                        }

                        this.Y(this.u, var10, this.g, this.l, var6, var7, var8);
                        break;
                     }

                     var22++;
                     var32 = 0;
                  } while ((var32 == 0));

                  if (var3 >= 1L) {
                     break;
                  }
               }
            }
         }

         Iterator var29 = var15.purxiy$children().values().iterator();

         while (true) {
            Object var34;
            if (var29.hasNext()) {
               var34 = var29.next();
            } else {
               var34 = var2;
               if (var3 >= 1L) {
                  var2.method_22909();
                  return;
               }
            }

            class_630 var30 = (class_630)var34;
            if (var3 > 0L) {
               this.I(var30, var2, var12, var5, var6, var7, var8, var9);
            }
         }
      }
   }

   private boolean U(long var1, class_1921 var3) {
      GlassISO88591 var8;
      int var10001;
      label34: {
         label37: {
            long var4 = var1 ^ 113324866909061L;
            class_12337 var7 = (class_12337)((RenderTypeAccessor)(Object)var3).purxiy$setup().method_75926().get(a);
            byte var6 = 0;
            class_12337 var10000 = var7;
            if (var6 == 0) {
               if (var7 == null) {
                  return false;
               }

               var8 = this;
               if (var6 != 0) {
                  break label37;
               }

               var10000 = this.b;
            }

            if (var10000 != null) {
               var8 = this;
               var10001 = var6;
               if (var1 <= 0L) {
                  break label34;
               }

               if (var6 != 0) {
                  break label37;
               }

               if (this.b.comp_5226() == var7.comp_5226()) {
                  return true;
               }
            }

            this.p(var4);
            this.b = var7;
            var8 = this;
         }

         var10001 = this.m;
      }

      var8.X = var10001;
      return true;
   }

   private void p(long var1) {
      boolean var3 = false;
      if (this.b != null && var1 > 1L && this.m > this.X) {
         this.C.add(new GlassISO88591.s(this.b, this.X, this.m - this.X));
      }

      this.b = null;
   }

   private void Y(float[] var1, long var2, float[] var4, Vector3f var5, int var6, int var7, int var8) {
      boolean var9;
      float var10;
      float var11;
      float var12;
      float var13;
      int var19;
      label34: {
         float var10000 = Math.min(var4[0], var4[2]);
         float var10001 = var4[4];
         short var10003 = 26362;
         long var10004 = 5834484129921788112L ^ var2;
         var10 = Math.min(var10000, Math.min(var10001, var4[6]));
         var10001 = Math.max(var4[0], var4[2]);
         float var10002 = var4[4];
         short var42 = 3600;
         long var10005 = 4608954112327843890L ^ var2;
         var11 = Math.max(var10001, Math.max(var10002, var4[6]));
         var10001 = Math.min(var4[1], var4[3]);
         var10002 = var4[5];
         short var43 = 26102;
         var10005 = 7390504477691997136L ^ var2;
         var12 = Math.min(var10001, Math.min(var10002, var4[7]));
         var9 = false;
         float var18 = Math.max(var4[1], var4[3]);
         var10001 = var4[5];
         var10003 = 23627;
         var10004 = 3147060043837067878L ^ var2;
         var13 = Math.max(var18, Math.max(var10001, var4[7]));
         var19 = this.m;
         int var23 = 4;
         if (var2 >= 0L) {
            var19 = this.m + 4;
            if (var9) {
               break label34;
            }

            var23 = this.k.length;
         }

         if (var2 >= 0L) {
            if (var19 > var23) {
               int var14 = this.k.length * 2;
               var10003 = 2013;
               var10004 = 3609662949837900286L ^ var2;
               this.H = Arrays.copyOf(this.H, var14 * 12);
               this.K = Arrays.copyOf(this.K, var14);
               this.k = Arrays.copyOf(this.k, var14);
            }

            short var24 = 17230;
            long var28 = 1212676788984171877L ^ var2;
            var19 = var7 & 0xFF;
            short var29 = 878;
            long var34 = 4727776232949091658L ^ var2;
            int var25 = var8 & 0xFF;
            short var30 = 6130;
            long var35 = 4079661869626759644L ^ var2;
            var23 = var25 << 8;
         }

         var19 |= var23;
      }

      int var17 = var19;
      int var15 = 0;

      while (var15 < 4) {
         short var26 = 29560;
         long var31 = 6777027058435259729L ^ var2;
         int var16 = this.m * 12;
         this.H[var16] = var1[var15 * 3];
         this.H[var16 + 1] = var1[var15 * 3 + 1];
         this.H[var16 + 2] = var1[var15 * 3 + 2];
         this.H[var16 + 3] = var4[var15 * 2];
         this.H[var16 + 4] = var4[var15 * 2 + 1];
         this.H[var16 + 5] = var5.x;
         short var36 = 3600;
         long var46 = 4608954112327843890L ^ var2;
         this.H[var16 + 6] = var5.y;
         var36 = 23627;
         var46 = 3147060043837067878L ^ var2;
         this.H[var16 + 7] = var5.z;
         var36 = 5871;
         var46 = 2375883971101202627L ^ var2;
         this.H[var16 + 8] = var10;
         var36 = 12666;
         var46 = 7081659788654002002L ^ var2;
         this.H[var16 + 9] = var12;
         var36 = 6937;
         var46 = 8593817353262339390L ^ var2;
         this.H[var16 + 10] = var11;
         var36 = 11722;
         var46 = 7679238168718124011L ^ var2;
         this.H[var16 + 11] = var13;
         this.K[this.m] = var6;
         this.k[this.m] = var17;
         this.m++;
         var15++;
         if (var9) {
            break;
         }
      }
   }
   static {
      _vf_static: {
      char[] var10001 = "sd\t\\\u00133y\u0010".toCharArray();
      int var10003 = var10001.length;
      int var8 = 0;
      char[] var46 = var10001;
      int var27 = var10003;
      char[] var56;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var56 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 32;
               break;
            case 1:
               var10006 = 5;
               break;
            case 2:
               var10006 = 100;
               break;
            case 3:
               var10006 = 44;
               break;
            case 4:
               var10006 = 127;
               break;
            case 5:
               var10006 = 86;
               break;
            default:
               var10006 = 11;
         }
      } else {
         var46 = var10001;
         var27 = var10003;
         if (var10003 <= var8) {
            String var66 = new String(var10001).intern();
            byte var38 = -1;
            a = var66;
            long var9 = 134117044760752L;
            long[] var14 = new long[16];
            int var11 = 0;
            String var12 = "BIx¤\u0005\u008d\u0002t\"Ï¿ãu\u0017\u008b²\u000e\u008bø\u0083fg¨fc³è¯¼Ev\u0094e\u000f\u0091£3½\u001e²jDG'\u0089´àQàéz\u0001b´ß\u0085¸\u009f½Ù \u0000\u00063ì%\" ¬´F\u001c6\\\u0098O¥ÓcPûRX2íIvÛçë¶ÎD\u0094´Ý\u0091±-nÆBZõàBz©\u0000¸\u0012R";
            int var13 = "BIx¤\u0005\u008d\u0002t\"Ï¿ãu\u0017\u008b²\u000e\u008bø\u0083fg¨fc³è¯¼Ev\u0094e\u000f\u0091£3½\u001e²jDG'\u0089´àQàéz\u0001b´ß\u0085¸\u009f½Ù \u0000\u00063ì%\" ¬´F\u001c6\\\u0098O¥ÓcPûRX2íIvÛçë¶ÎD\u0094´Ý\u0091±-nÆBZõàBz©\u0000¸\u0012R"
               .length();
            int var10 = 0;

            label71:
            while (true) {
               int var39 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var39, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var21 = var14;
               int var40 = var11++;
               long var52 = ((long)var16[0] & 255L) << 56
                  | ((long)var16[1] & 255L) << 48
                  | ((long)var16[2] & 255L) << 40
                  | ((long)var16[3] & 255L) << 32
                  | ((long)var16[4] & 255L) << 24
                  | ((long)var16[5] & 255L) << 16
                  | ((long)var16[6] & 255L) << 8
                  | (long)var16[7] & 255L;
               byte var67 = -1;

               while (true) {
                  long var72 = var52 ^ var9;
                  switch (var67) {
                     case 0:
                        var21[var40] = var72;
                        if (var10 >= var13) {
                           c = var14;
                           e = new Integer[16];
                           short var22 = 29502;
                           E = 12;
                           short var23 = 24408;
                           B = 4;
                           short var24 = 23076;
                           p = 2;
                           break label71;
                        }
                        break;
                     default:
                        var21[var40] = var72;
                        if (var10 < var13) {
                           continue label71;
                        }

                        var12 = "î½3\u000eaÌÙç®\u0015ª¤Ã\u007f\u0013M";
                        var13 = "î½3\u000eaÌÙç®\u0015ª¤Ã\u007f\u0013M".length();
                        var10 = 0;
                  }

                  int var41 = var10;
                  var10 += 8;
                  var16 = var12.substring(var41, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var21 = var14;
                  var40 = var11++;
                  var52 = ((long)var16[0] & 255L) << 56
                     | ((long)var16[1] & 255L) << 48
                     | ((long)var16[2] & 255L) << 40
                     | ((long)var16[3] & 255L) << 32
                     | ((long)var16[4] & 255L) << 24
                     | ((long)var16[5] & 255L) << 16
                     | ((long)var16[6] & 255L) << 8
                     | (long)var16[7] & 255L;
                  var67 = 0;
               }
            }
         }

         var56 = var10001;
         var10004 = var8;
         var10005 = var10001[var8];
         switch (var8 % 7) {
            case 0:
               var10006 = 32;
               break;
            case 1:
               var10006 = 5;
               break;
            case 2:
               var10006 = 100;
               break;
            case 3:
               var10006 = 44;
               break;
            case 4:
               var10006 = 127;
               break;
            case 5:
               var10006 = 86;
               break;
            default:
               var10006 = 11;
         }
      }

      while (true) {
         var56[var10004] = (char)(var10005 ^ var10006);
         var8++;
         if (var27 == 0) {
            var10004 = var27;
            var56 = var46;
            var10005 = var46[var27];
            switch (var8 % 7) {
               case 0:
                  var10006 = 32;
                  break;
               case 1:
                  var10006 = 5;
                  break;
               case 2:
                  var10006 = 100;
                  break;
               case 3:
                  var10006 = 44;
                  break;
               case 4:
                  var10006 = 127;
                  break;
               case 5:
                  var10006 = 86;
                  break;
               default:
                  var10006 = 11;
            }
         } else {
            if (var27 <= var8) {
               String var63 = new String(var46).intern();
               byte var31 = -1;
               a = var63;
               long var0 = 134117044760752L;
               long[] var6 = new long[16];
               int var3 = 0;
               String var4 = "BIx¤\u0005\u008d\u0002t\"Ï¿ãu\u0017\u008b²\u000e\u008bø\u0083fg¨fc³è¯¼Ev\u0094e\u000f\u0091£3½\u001e²jDG'\u0089´àQàéz\u0001b´ß\u0085¸\u009f½Ù \u0000\u00063ì%\" ¬´F\u001c6\\\u0098O¥ÓcPûRX2íIvÛçë¶ÎD\u0094´Ý\u0091±-nÆBZõàBz©\u0000¸\u0012R";
               int var5 = "BIx¤\u0005\u008d\u0002t\"Ï¿ãu\u0017\u008b²\u000e\u008bø\u0083fg¨fc³è¯¼Ev\u0094e\u000f\u0091£3½\u001e²jDG'\u0089´àQàéz\u0001b´ß\u0085¸\u009f½Ù \u0000\u00063ì%\" ¬´F\u001c6\\\u0098O¥ÓcPûRX2íIvÛçë¶ÎD\u0094´Ý\u0091±-nÆBZõàBz©\u0000¸\u0012R"
                  .length();
               int var2 = 0;

               label37:
               while (true) {
                  int var32 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  long[] var10000 = var6;
                  int var33 = var3++;
                  long var50 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  byte var64 = -1;

                  while (true) {
                     long var70 = var50 ^ var0;
                     switch (var64) {
                        case 0:
                           var10000[var33] = var70;
                           if (var2 >= var5) {
                              c = var6;
                              e = new Integer[16];
                              short var18 = 29502;
                              E = 12;
                              short var19 = 24408;
                              B = 4;
                              short var20 = 23076;
                              p = 2;
                              break _vf_static;
                           }
                           break;
                        default:
                           var10000[var33] = var70;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "î½3\u000eaÌÙç®\u0015ª¤Ã\u007f\u0013M";
                           var5 = "î½3\u000eaÌÙç®\u0015ª¤Ã\u007f\u0013M".length();
                           var2 = 0;
                     }

                     int var34 = var2;
                     var2 += 8;
                     var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                     var10000 = var6;
                     var33 = var3++;
                     var50 = ((long)var7[0] & 255L) << 56
                        | ((long)var7[1] & 255L) << 48
                        | ((long)var7[2] & 255L) << 40
                        | ((long)var7[3] & 255L) << 32
                        | ((long)var7[4] & 255L) << 24
                        | ((long)var7[5] & 255L) << 16
                        | ((long)var7[6] & 255L) << 8
                        | (long)var7[7] & 255L;
                     var64 = 0;
                  }
               }
            }

            var56 = var46;
            var10004 = var8;
            var10005 = var46[var8];
            switch (var8 % 7) {
               case 0:
                  var10006 = 32;
                  break;
               case 1:
                  var10006 = 5;
                  break;
               case 2:
                  var10006 = 100;
                  break;
               case 3:
                  var10006 = 44;
                  break;
               case 4:
                  var10006 = 127;
                  break;
               case 5:
                  var10006 = 86;
                  break;
               default:
                  var10006 = 11;
            }
         }
      }
      }
   }

   static record s(class_12337 Z, int q, int r) {
      public class_12337 texture() {
         return this.Z;
      }

      public int first() {
         return this.q;
      }

      public int count() {
         return this.r;
      }
   }
}
