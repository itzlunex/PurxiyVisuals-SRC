package dev.purxiy.features.knife;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class KnifeClip {
   private static final Map<String, KnifeClip.h> R;
   private static final String L;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private KnifeClip() {
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void T(float[] var0, float[][] var1, boolean[] var2, long var3, int var5, float[][] var6) {
      int var8 = var0.length;
      byte var7 = 0;
      int var9 = 0;

      while (true) {
         label107:
         if (var9 < var8) {
            label111: {
               int var10000 = var9;
               int var10001 = var7;
               if (var3 >= 0L) {
                  if (var7 == 0) {
                     if (var9 == 0) {
                        break label111;
                     }

                     var10000 = var9;
                     var10001 = var7;
                  } else {
                     var10001 = var7;
                  }
               }

               label113: {
                  if (var3 >= 0L) {
                     if (var10001 != 0) {
                        break label113;
                     }

                     var10001 = var8 - 1;
                  }

                  if (var10000 == var10001) {
                     break label111;
                  }

                  var10000 = ((var2[var9]) ? 1 : 0);
               }

               if (var10000 == 0) {
                  break label107;
               }
            }

            var6[var9][var5] = 0.0F;
            if (var3 >= 1L) {
               if (var7 == 0) {
                  var9++;
                  if (var7 == 0) {
                     continue;
                  }

                  if (var3 > 0L) {
                     return;
                  }
               }
            } else {
               if (var7 == 0) {
                  continue;
               }

               if (var3 > 0L) {
                  return;
               }
            }
         } else if (var3 > 0L) {
            return;
         }

         while (true) {
            label117: {
               float var12;
               float var13;
               float var16;
               label83: {
                  float var10 = var0[var9] - var0[var9 - 1];
                  float var11 = var0[var9 + 1] - var0[var9];
                  var12 = (var1[var9][var5] - var1[var9 - 1][var5]) / var10;
                  var13 = (var1[var9 + 1][var5] - var1[var9][var5]) / var11;
                  var16 = var12;
                  float var17 = var13;
                  if (var3 > 1L) {
                     var16 = var12 * var13;
                     if (var7 != 0) {
                        break label83;
                     }

                     var17 = 0.0F;
                  }

                  if (var3 >= 1L) {
                     if (var16 <= var17) {
                        var6[var9][var5] = 0.0F;
                        if (var3 < 1L) {
                           if (var7 == 0) {
                              break;
                           }

                           if (var3 > 0L) {
                              return;
                           }
                           continue;
                        }

                        if (var7 == 0) {
                           var9++;
                           break label117;
                        }

                        var16 = (var12 * var11 + var13 * var10) / (var10 + var11);
                     } else {
                        var16 = (var12 * var11 + var13 * var10) / (var10 + var11);
                     }
                  } else {
                     var16 /= var17;
                  }
               }

               float var14 = var16;
               float var15 = 3.0F * Math.min(Math.abs(var12), Math.abs(var13));
               var6[var9][var5] = Math.copySign(Math.min(Math.abs(var14), var15), var14);
               var9++;
            }

            if (var7 == 0) {
               break;
            }

            if (var3 > 0L) {
               return;
            }
         }
      }
   }

   public static synchronized KnifeClip.h sheet(String var0) {
      long var1 = 33534988711942L;
      int var3 = (int)((var1 ^ 119466745508075L) >>> 56);
      long var4 = (var1 ^ 119466745508075L) << 8 >>> 8;
      KnifeClip.h var6 = R.get(var0);
      if (var6 == null) {
         var6 = n((byte)var3, var0, var4);
         R.put(var0, var6);
      }

      return var6;
   }

   public static synchronized void clear() {
      R.clear();
   }
   private static KnifeClip.h n(byte var0, String var1, long var2) {
      Path var19 = null;
      Throwable var21 = null;
      long var4 = (long)var0 << 56 | var2 << 8 >>> 8;
      String var7 = null;
      byte var6 = 0;

      try {
         label123: {
            String var10000 = L;
            if (var6 == 0) {
               if (L == null) {
                  break label123;
               }

               var10000 = L;
            }

            label124: {
               Path var8 = Path.of(var10000, var1 + a(2113634820 - 24306, 2113634820 - 10318, (int)var4));
               var19 = var8;
               byte var10001 = var6;
               if (var2 >= 0L) {
                  if (var6 != 0) {
                     break label124;
                  }

                  var10001 = 0;
               }

               if (!Files.exists(var8)) {
                  break label123;
               }

               var19 = var8;
            }

            var7 = Files.readString(var19, StandardCharsets.UTF_8);
         }

         label104:
         if (var7 == null) {
            InputStream var17 = KnifeClip.class
               .getResourceAsStream(a(2113634820 - 24307, -2113634820 - -9193, (int)var4) + var1 + a(2113634820 - 24297, 2113634820 - 5044, (int)var4));

            InputStream var22;
            byte var27;
            label101: {
               label100: {
                  try {
                     var22 = var17;
                     var27 = var6;
                     if (var0 < 0) {
                        break label101;
                     }

                     if (var6 != 0) {
                        break label100;
                     }

                     if (var17 != null) {
                        var7 = new String(var17.readAllBytes(), StandardCharsets.UTF_8);
                     }
                  } catch (Throwable var15) {
                     if (var6 == 0) {
                        label81: {
                           var22 = var17;
                           if (var2 >= 0L) {
                              if (var17 == null) {
                                 throw var15;
                              }

                              try {
                                 var22 = var17;
                              } catch (Throwable var14) {
                                 var21 = var14;
                                 boolean var25 = false;
                                 break label81;
                              }
                           }

                           try {
                              var22.close();
                              throw var15;
                           } catch (Throwable var13) {
                              var21 = var13;
                              boolean var26 = false;
                           }
                        }

                        Throwable var10 = var21;
                        var15.addSuppressed(var10);
                     }

                     throw var15;
                  }

                  var22 = var17;
               }

               var27 = var6;
            }

            if (var27 == 0) {
               if (var22 == null) {
                  break label104;
               }

               var22 = var17;
            }

            var22.close();
         }
      } catch (IOException var16) {
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a(2113634820 - 24293, 2113634820 - 31038, (int)var4), var1, var16);
      }

      KnifeClip.h var18 = new KnifeClip.h(var1);
      if (var6 == 0) {
         RuntimeException var24;
         label66: {
            String var23 = var7;
            if (var0 >= 0) {
               if (var7 == null) {
                  dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.warn(a(2113634820 - 24265, 2113634820 - 26928, (int)var4), var1);
                  return var18;
               }

               try {
                  var23 = var7;
               } catch (RuntimeException var12) {
                  var24 = var12;
                  boolean var28 = false;
                  break label66;
               }
            }

            try {
               parse(var23, var18);
               return var18;
            } catch (RuntimeException var11) {
               var24 = var11;
               boolean var29 = false;
            }
         }

         RuntimeException var9 = var24;
         dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error(a(2113634820 - 24303, 2113634820 - 2436, (int)var4), var1, var9.getMessage());
      }

      return var18;
   }

   static void parse(String var0, KnifeClip.h var1) {
      long var2 = 59197084748316L;
      int var4 = (int)((var2 ^ 8912354557851L) >>> 56);
      long var5 = (var2 ^ 8912354557851L) << 8 >>> 8;
      String var7 = null;
      String var8 = null;
      float var9 = 0.0F;
      float var10 = -1.0F;
      float var11 = -1.0F;
      float var12 = -1.0F;
      float var13 = -1.0F;
      float var14 = -1.0F;
      ArrayList var15 = new ArrayList();
      ArrayList var16 = new ArrayList();
      ArrayList var17 = new ArrayList();
      ArrayList var18 = new ArrayList();
      ArrayList<KnifeClip.f> var19 = new ArrayList<>();
      String[] var20 = var0.split("\n");

      for (int var21 = 0; var21 <= var20.length; var21++) {
         String var10000;
         if (var21 < var20.length) {
            var10000 = var20[var21];
         } else {
            int var59 = -449439030 + -((char)-1833);
            var10000 = "end";
         }

         String var22 = var10000;
         int var23 = var22.indexOf(35);
         if (var23 >= 0) {
            var22 = var22.substring(0, var23);
         }

         var22 = var22.trim();
         if (!var22.isEmpty()) {
            int var70 = -449439030 + -((char)-1837);
            int var90 = 449439030 + (char)-1358;
            String[] var24 = var22.split("\\s+");
            String var25 = var24[0].toLowerCase(Locale.ROOT);
            boolean var26 = Character.isDigit(var25.charAt(0)) || var25.charAt(0) == '.';
            if (!var26 && var7 != null) {
               if (var15.isEmpty()) {
                  int var153 = 449439030 + (char)-12772;
                  int var168 = (int)var2;
                  var153 = -449439030 + -((char)-1791);
                  var168 = 449570100 - (char)-2019;
                  int var180 = (int)var2;
                  throw new IllegalArgumentException("clip " + var7 + " has no keys");
               }

               float[] var27 = new float[var15.size()];
               boolean[] var28 = new boolean[var15.size()];
               boolean[] var29 = new boolean[var15.size()];

               for (int var30 = 0; var30 < var27.length; var30++) {
                  var27[var30] = (Float)var15.get(var30);
                  var28[var30] = (Boolean)var17.get(var30);
                  var29[var30] = (Boolean)var18.get(var30);
               }

               var19.sort((var0x, var1x) -> Float.compare(var0x.time(), var1x.time()));
               float var45 = Math.max(var9, var27[var27.length - 1]);
               var1.a
                  .put(
                     var7,
                     new KnifeClip.u(
                        var7,
                        var8,
                        var45,
                        var10,
                        var11,
                        var12,
                        Math.max(0.0F, var13),
                        var14 < 0.0F ? var45 : var14,
                        var10 >= 0.0F ? var10 + 0.07F : var45,
                        1.0F,
                        var27,
                        (float[][])var16.toArray(new float[0][]),
                        var28,
                        var29,
                        var19
                     )
                  );
               var7 = null;
            }

            if (var26) {
               int var60 = -449439030 + -((char)-1816);
               var70 = 449439030 + (char)-6585;
               var90 = (int)var2;
               var10000 = "key";
            } else {
               var10000 = var25;
            }

            String var38 = var10000;
            switch (var38) {
               case "end":
                  break;
               case "grips":
                  var1.k = Float.parseFloat(var24[1]);
                  var1.b = Float.parseFloat(var24[2]);
                  break;
               case "scale":
                  var1.M = Float.parseFloat(var24[1]);
                  break;
               case "set":
                  var1.q.put(var24[1], Float.parseFloat(var24[2]));
                  break;
               case "pose":
                  float[] var44 = new float[8];
                  var44[6] = 1.0F;

                  int var48;
                  for (var48 = 0; 2 + var48 < var24.length && var48 < 6 && O(var24[2 + var48]); var48++) {
                     var44[var48] = Float.parseFloat(var24[2 + var48]);
                  }

                  float[] var50 = null;
                  float[] var54 = null;

                  for (int var56 = 2 + var48; var56 < var24.length; var56++) {
                     var10000 = var24[var56];
                     var70 = -449439030 + -((char)-1822);
                     var90 = -449439030 + -((char)-6693);
                     if (var10000.startsWith("aim=")) {
                        var50 = C(var24[var56].substring(4));
                     } else {
                        var10000 = var24[var56];
                        var70 = -449439030 + -((char)-1782);
                        var90 = -449439030 + -((char)-11796);
                        if (var10000.startsWith("edge=")) {
                           var54 = C(var24[var56].substring(5));
                        } else {
                           var10000 = var24[var56];
                           byte var139 = (byte)var4;
                           int var178 = var21 + 1;
                           int var184 = -449439030 + -((char)-1788);
                           int var185 = -449439030 + -((char)-19472);
                           int var186 = (int)var2;
                           a(var10000, var44, null, var139, var5, 0.0F, "line " + var178);
                        }
                     }
                  }

                  if (var50 != null) {
                     aimed(var44, var50, var54, null);
                  } else if (var48 != 6) {
                     var90 = var21 + 1;
                     int var151 = 449439030 + (char)-22430;
                     int var166 = (int)var2;
                     var151 = -449439030 + -((char)-1827);
                     var166 = 449439030 + (char)-12851;
                     int var179 = (int)var2;
                     throw new IllegalArgumentException("line " + var90 + ": a pose is a position and its angles, or a position and aim= edge=");
                  }

                  var1.T.put(var24[1], var44);
                  break;
               case "clip":
                  var7 = var24[1];
                  var9 = Float.parseFloat(var24[2]);
                  var14 = -1.0F;
                  var13 = -1.0F;
                  var12 = -1.0F;
                  var11 = -1.0F;
                  var10 = -1.0F;
                  var8 = null;
                  var15.clear();
                  var16.clear();
                  var17.clear();
                  var18.clear();
                  var19.clear();

                  for (int var41 = 3; var41 < var24.length; var41++) {
                     String var47 = var24[var41];
                     switch (var47) {
                        case "hit":
                           var10 = Float.parseFloat(var24[++var41]);
                           break;
                        case "arc":
                           var11 = Float.parseFloat(var24[++var41]);
                           var12 = Float.parseFloat(var24[++var41]);
                           break;
                        case "flow":
                           var13 = Float.parseFloat(var24[++var41]);
                           var14 = Float.parseFloat(var24[++var41]);
                           break;
                        default:
                           var10000 = var24[var41];
                           var70 = -449439030 + -((char)-1790);
                           var90 = 449439030 + (char)-22298;
                           if (!var10000.startsWith("label=")) {
                              var90 = var21 + 1;
                              String var136 = var24[var41];
                              int var150 = -449439030 + -((char)-1844);
                              int var164 = 449439030 + (char)-22430;
                              int var176 = (int)var2;
                              var164 = -449439030 + -((char)-1832);
                              var176 = -449439030 + -((char)-2241);
                              int var183 = (int)var2;
                              throw new IllegalArgumentException("line " + var90 + ": unknown clip option " + var136);
                           }

                           var8 = var24[var41].substring(6).replace('_', ' ');
                     }
                  }
                  break;
               case "key":
                  if (var7 == null) {
                     var90 = var21 + 1;
                     int var148 = 449439030 + (char)-22430;
                     int var162 = (int)var2;
                     var148 = -449439030 + -((char)-1783);
                     var162 = 449439030 + (char)-18231;
                     int var175 = (int)var2;
                     throw new IllegalArgumentException("line " + var90 + ": a key outside a clip");
                  }

                  float var40 = Float.parseFloat(var24[0]);
                  float[] var46 = new float[8];
                  int var31;
                  if (var24[1].startsWith("@")) {
                     var10000 = var24[1].substring(1);
                     var70 = -449439030 + -((char)-1823);
                     var90 = 449439030 + (char)-12444;
                     String[] var51 = var10000.split("\\+", 2);
                     float[] var33 = var1.T.get(var51[0]);
                     if (var33 == null) {
                        var90 = var21 + 1;
                        String var130 = var51[0];
                        int var147 = -449439030 + -((char)-1844);
                        int var160 = 449439030 + (char)-22430;
                        int var173 = (int)var2;
                        var160 = -449439030 + -((char)-1826);
                        var173 = -449439030 + -((char)-22423);
                        int var182 = (int)var2;
                        throw new IllegalArgumentException("line " + var90 + ": no pose " + var130);
                     }

                     System.arraycopy(var33, 0, var46, 0, 8);
                     if (var51.length > 1) {
                        String[] var34 = var51[1].split(",");

                        for (int var35 = 0; var35 < var34.length && var35 < 6; var35++) {
                           var46[var35] += Float.parseFloat(var34[var35]);
                        }
                     }

                     var31 = 2;
                  } else {
                     int var32;
                     for (var32 = 0; 1 + var32 < var24.length && var32 < 6 && O(var24[1 + var32]); var32++) {
                        var46[var32] = Float.parseFloat(var24[1 + var32]);
                     }

                     if (var32 != 3 && var32 != 6) {
                        var90 = var21 + 1;
                        int var142 = 449439030 + (char)-22430;
                        int var156 = (int)var2;
                        var142 = -449439030 + -((char)-1820);
                        var156 = 449439030 + (char)-5734;
                        int var171 = (int)var2;
                        throw new IllegalArgumentException("line " + var90 + ": a key is a position and its angles, or a position and aim= edge=");
                     }

                     if (var32 == 3 && !var16.isEmpty()) {
                        System.arraycopy(var16.getLast(), 3, var46, 3, 3);
                     }

                     var46[6] = var16.isEmpty() ? 1.0F : ((float[])var16.getLast())[6];
                     var46[7] = var16.isEmpty() ? 0.0F : ((float[])var16.getLast())[7];
                     var31 = 1 + var32;
                  }

                  if (var24[1].startsWith("@") && !var16.isEmpty()) {
                     float[] var52 = (float[])var16.getLast();
                     var46[6] = var52[6];
                     var46[7] = var52[7];
                     var46[3] = nearest(var52[3], var46[3]);
                     var46[5] = nearest(var52[5], var46[5]);
                  }

                  boolean var53 = false;
                  boolean var55 = false;
                  float[] var57 = null;
                  float[] var58 = null;

                  for (int var36 = var31; var36 < var24.length; var36++) {
                     var10000 = var24[var36];
                     var70 = -449439030 + -((char)-1845);
                     var90 = -449439030 + -((char)-20230);
                     if (var10000.equals("short")) {
                        var55 = true;
                     } else {
                        var10000 = var24[var36];
                        var70 = -449439030 + -((char)-1842);
                        var90 = -449570100 - -((char)-3219);
                        if (var10000.startsWith("aim=")) {
                           var57 = C(var24[var36].substring(4));
                        } else {
                           var10000 = var24[var36];
                           var70 = -449439030 + -((char)-1819);
                           var90 = 449439030 + (char)-5398;
                           if (var10000.startsWith("edge=")) {
                              var58 = C(var24[var36].substring(5));
                           } else {
                              String var83 = var24[var36];
                              byte var144 = (byte)var4;
                              int var181 = var21 + 1;
                              var53 |= a(var83, var46, var19, var144, var5, var40, "line " + var181);
                           }
                        }
                     }
                  }

                  if (var57 != null) {
                     aimed(var46, var57, var58, var16.isEmpty() ? null : (float[])var16.getLast());
                  }

                  if (!var15.isEmpty() && var40 <= (Float)var15.getLast()) {
                     var90 = var21 + 1;
                     int var145 = 449439030 + (char)-22430;
                     int var158 = (int)var2;
                     var145 = -449439030 + -((char)-1786);
                     var158 = -449439030 + -((char)-18378);
                     int var172 = (int)var2;
                     throw new IllegalArgumentException("line " + var90 + ": keys must move on in time");
                  }

                  var18.add(var55 && !var16.isEmpty());
                  var15.add(var40);
                  var16.add(var46);
                  var17.add(var53);
                  break;
               default:
                  var90 = var21 + 1;
                  String var123 = var24[0];
                  throw new IllegalArgumentException("line " + var90 + ": unknown line " + var123);
            }
         }
      }
   }

   private static boolean O(String var0) {
      try {
         Float.parseFloat(var0);
         return true;
      } catch (NumberFormatException var2) {
         return false;
      }
   }

   private static float[] C(String var0) {
      String[] var1 = var0.split(",");
      return new float[]{Float.parseFloat(var1[0]), Float.parseFloat(var1[1]), Float.parseFloat(var1[2])};
   }

   static void aimed(float[] var0, float[] var1, @Nullable float[] var2, @Nullable float[] var3) {
      Vector3f var4 = new Vector3f(var1[0], var1[1], var1[2]).normalize();
      float var5 = (float)Math.toDegrees(Math.asin((double)Math.clamp(-var4.z, -1.0F, 1.0F)));
      float var6 = (float)Math.toDegrees(Math.atan2((double)(-var4.x), (double)var4.y));
      float var7 = var3 != null ? var3[5] : var0[5];
      if (var2 != null) {
         Quaternionf var8 = KnifeISO885912.rotation(var6, var5, 0.0F, new Quaternionf()).invert();
         Vector3f var9 = var8.transform(new Vector3f(var2[0], var2[1], var2[2]));
         var7 = (float)Math.toDegrees(Math.atan2((double)(-var9.z), (double)var9.x));
      }

      if (var3 != null) {
         var6 = nearest(var3[3], var6);
         var7 = nearest(var3[5], var7);
      }

      var0[3] = var6;
      var0[4] = var5;
      var0[5] = var7;
   }

   static float nearest(float var0, float var1) {
      return var1 + 360.0F * (float)Math.round((var0 - var1) / 360.0F);
   }

   private static boolean a(String var0, float[] var1, @Nullable List var2, byte var3, @Nullable long var4, float var6, String var7) {
      boolean var18 = false;
      float var23 = 0.0F;
      float var25 = 0.0F;
      long var8 = (long)var3 << 56 | var4 << 8 >>> 8;
      boolean var10 = false;
      byte var10000 = ((var0.equals(a(-191886480 + -((char)-4848), -191886480 + -((char)-9035), (int)var8))) ? (byte)1 : (byte)0);
      if (var3 >= 0) {
         if ((var10000 == 0)) {
            String[] var11 = var0.split("=", 2);
            String[] var17 = var11;
            byte var10001 = 0;
            if (var4 >= 1L) {
               if (true) {
                  if (var11.length < 2) {
                     throw new IllegalArgumentException(var7 + a(-191886480 + -((char)-4874), -192017550 - -((char)-1104), (int)var8) + var0);
                  }

                  var17 = var11;
               }

               var10001 = 0;
            }

            byte var13;
            label128: {
               label124: {
                  label125: {
                     String var12 = var17[var10001];
                     var13 = -1;
                     boolean var19;
                     switch (var12.hashCode()) {
                        case 3282:
                           var10000 = ((var12.equals(a(-191886480 + -((char)-4846), -191886480 + -((char)-9142), (int)var8))) ? (byte)1 : (byte)0);
                           break label124;
                        case 3317767:
                           if (!var12.equals(a(-191886480 + -((char)-4839), -191886480 + -((char)-13320), (int)var8))) {
                              break label128;
                           }

                           var19 = false;
                           if (var3 >= 0) {
                              var13 = 0;
                              break label128;
                           }
                           break;
                        case 109526449:
                           var19 = var12.equals(a(-191886480 + -((char)-4844), 191886480 + (char)-13820, (int)var8));
                           break;
                        case 109627663:
                           var18 = var12.equals(a(-191886480 + -((char)-4832), 191886480 + (char)-3043, (int)var8));
                           break label125;
                        default:
                           break label128;
                     }

                     if (!var19) {
                        break label128;
                     }

                     var18 = true;
                     if (var4 > 0L) {
                        var13 = 1;
                        break label128;
                     }
                  }

                  if (!var18) {
                     break label128;
                  }

                  var10000 = 2;
                  if (var4 > 0L) {
                     var13 = 2;
                     break label128;
                  }
               }

               if (var10000 != 0) {
                  var13 = 3;
               }
            }

            switch (var13) {
               case 0:
                  var1[a(31080, 7633114687308295642L ^ var8)] = Float.parseFloat(var11[1]);
                  if (var3 < 0) {
                     return false;
                  }

                  if (true) {
                     break;
                  }
               case 1:
                  var1[a(15389, 3997157749789141166L ^ var8)] = Float.parseFloat(var11[1]);
                  if (var4 < 0L) {
                     return false;
                  }

                  if (true) {
                     break;
                  }
               case 2:
               case 3:
                  if (var2 == null) {
                     throw new IllegalArgumentException(
                        var7
                           + a(-191886480 + -((char)-4841), -191886480 + -((char)-28828), (int)var8)
                           + var11[0]
                           + a(-191886480 + -((char)-4859), -191886480 + -((char)-17780), (int)var8)
                     );
                  }

                  String[] var14;
                  label84: {
                     var14 = var11[1].split("/");
                     String[] var22 = var14;
                     var10001 = 0;
                     if (var4 >= 0L) {
                        if (true) {
                           if (var14.length <= 1) {
                              var23 = 1.0F;
                              break label84;
                           }

                           var22 = var14;
                        }

                        var10001 = 1;
                     }

                     var23 = Float.parseFloat(var22[var10001]);
                  }

                  float var15;
                  label76: {
                     var15 = var23;
                     String[] var24 = var14;
                     var10001 = 0;
                     if (var3 >= 0) {
                        if (true) {
                           if (var14.length <= 2) {
                              var25 = 1.0F;
                              break label76;
                           }

                           var24 = var14;
                        }

                        var10001 = 2;
                     }

                     var25 = Float.parseFloat(var24[var10001]);
                  }

                  float var16 = var25;
                  if (var3 < 0) {
                     return false;
                  }

                  var2.add(new KnifeClip.f(var6, var11[0], var14[0], var15, var16));
                  if (true) {
                     break;
                  }

                  throw new IllegalArgumentException(var7 + a(-191886480 + -((char)-4863), -191886480 + -((char)-17146), (int)var8) + var0);
               default:
                  throw new IllegalArgumentException(var7 + a(-191886480 + -((char)-4863), -191886480 + -((char)-17146), (int)var8) + var0);
            }

            return false;
         }

         var10000 = 1;
      }

      return var10000 != 0;
   }
   static {
      long var13 = 31568258119973L;
      String[] var11 = new String[47];
      int var9 = 0;
      String var8 = "\u0099Â\u008aÙ\"lì\fU>\u0019oHñ6ºe\u0014\u008f\u0011-\u0011ð\u0013\u0016\u0097y\u0001T Ã\u00ad\u000bê©Xô\u0084<\u0003ïõ\u0082\u0004¦\u0092Gc I\f\u0092{ë\b[ð\u0083âçú\u0003Öx\u0007\u000fâ\u0003ñ%\u000e~\u00971®ÿ¯XÓ\r\u009c\u0005*yë\u001dÀB\u001a|_4Æùµ\u0082,\u0007^\u0097ñÝ!\u0013Ï´ß=ÃQ\u001f`u\u0084\u0011ÒA%TQ«Û\u0089½q\u008aW\fvÎ\u009eA\u0098\u009aó\u0004AA§\u008a\u0089\u0010&\u0093\u0019\u009a\u0003\u0095\u008bs#\u0094L$\u000f\u0093YzÞô(å\u0085õ\tÎghßÚ\u0004^÷ë8\u0002¢Y\u0004Â\u0005Ë\u0091\u0004ÃÃu \n¿Ôän\u0014\u0001Ûy9\u0012Cl¨\u0091®\u0004 \u009f§kT\u0085åòª7»ë#\u001fwd\u0090\u008bÐ\u00848-\u0094¡\u0000îÃ\u009clN7þ\u0003]\u00adÃ\u0005q\u0001\u0013ÔdO÷\u0090Î8ÄÎìâJp\u0004\u0091òì³\u0089}¼¦!Ra\u0014}6PR\u00158\u00000Jeö\u0095çþÜ\u0091\u0017y\u0082/\u001d¦\u0080GÃ'\u0091\u009c\u008d%\u0005@ÉêÊa\u0011¿\u008b¶\u008c{ \u0098\u0080\u001dyWþ7É\u0094Ýí\u0005p\u001ar\u009fm\u0016K³a\u0083\u0097\u0083\u0089ðx§p·Vuú\u001a\u000b\n}ê\u0097«\u0003µ\u0012\u001b\u0011=å¯INÚ²Û\u001fÂ\u0090\u0007Úå\u009a3ñ\u0005Ó\u0097\u001cÜì\u0003«~\u001c\u0003ä\u009e`\u0003\u0004ó\u0091\u0003Æk§\u0004èS{D\u0004V\u0084¸¥\u0004 =$a\u0003 ß*\u0005þ\fP\u001f\u0082\u0005\u0099\u0001A\u0088Õ\u0005\u0099ì\u009d¯\u000e\u00164\u0006\u009a{~\u0010¢¿È¦Pw§\u0085\u0081Ý\u0098\u00006v²\u000b\u0002¾\u0012\u0012ÑÏ6å\u0098\u008ckäJ`ÞªWÇâ]á®\u001b¶8Àùl»éSÉÙ)\r\u008cøs]ö²\u009fÊ+G¤?f{Ó\u0002W2\u0005{´à\b\u0094\u0005 ÃpB$\u0006\u0013æáKu£\fy\u0099j\u009a+\u001e<\u0014ËÃ¹É\u0015FhoG«*O¼\u008d\fBòvñs\u0007%\u0087\r\u0089ê\u0005Æc°?¢\u0004õ\u00059¢";
      int var10 = "\u0099Â\u008aÙ\"lì\fU>\u0019oHñ6ºe\u0014\u008f\u0011-\u0011ð\u0013\u0016\u0097y\u0001T Ã\u00ad\u000bê©Xô\u0084<\u0003ïõ\u0082\u0004¦\u0092Gc I\f\u0092{ë\b[ð\u0083âçú\u0003Öx\u0007\u000fâ\u0003ñ%\u000e~\u00971®ÿ¯XÓ\r\u009c\u0005*yë\u001dÀB\u001a|_4Æùµ\u0082,\u0007^\u0097ñÝ!\u0013Ï´ß=ÃQ\u001f`u\u0084\u0011ÒA%TQ«Û\u0089½q\u008aW\fvÎ\u009eA\u0098\u009aó\u0004AA§\u008a\u0089\u0010&\u0093\u0019\u009a\u0003\u0095\u008bs#\u0094L$\u000f\u0093YzÞô(å\u0085õ\tÎghßÚ\u0004^÷ë8\u0002¢Y\u0004Â\u0005Ë\u0091\u0004ÃÃu \n¿Ôän\u0014\u0001Ûy9\u0012Cl¨\u0091®\u0004 \u009f§kT\u0085åòª7»ë#\u001fwd\u0090\u008bÐ\u00848-\u0094¡\u0000îÃ\u009clN7þ\u0003]\u00adÃ\u0005q\u0001\u0013ÔdO÷\u0090Î8ÄÎìâJp\u0004\u0091òì³\u0089}¼¦!Ra\u0014}6PR\u00158\u00000Jeö\u0095çþÜ\u0091\u0017y\u0082/\u001d¦\u0080GÃ'\u0091\u009c\u008d%\u0005@ÉêÊa\u0011¿\u008b¶\u008c{ \u0098\u0080\u001dyWþ7É\u0094Ýí\u0005p\u001ar\u009fm\u0016K³a\u0083\u0097\u0083\u0089ðx§p·Vuú\u001a\u000b\n}ê\u0097«\u0003µ\u0012\u001b\u0011=å¯INÚ²Û\u001fÂ\u0090\u0007Úå\u009a3ñ\u0005Ó\u0097\u001cÜì\u0003«~\u001c\u0003ä\u009e`\u0003\u0004ó\u0091\u0003Æk§\u0004èS{D\u0004V\u0084¸¥\u0004 =$a\u0003 ß*\u0005þ\fP\u001f\u0082\u0005\u0099\u0001A\u0088Õ\u0005\u0099ì\u009d¯\u000e\u00164\u0006\u009a{~\u0010¢¿È¦Pw§\u0085\u0081Ý\u0098\u00006v²\u000b\u0002¾\u0012\u0012ÑÏ6å\u0098\u008ckäJ`ÞªWÇâ]á®\u001b¶8Àùl»éSÉÙ)\r\u008cøs]ö²\u009fÊ+G¤?f{Ó\u0002W2\u0005{´à\b\u0094\u0005 ÃpB$\u0006\u0013æáKu£\fy\u0099j\u009a+\u001e<\u0014ËÃ¹É\u0015FhoG«*O¼\u008d\fBòvñs\u0007%\u0087\r\u0089ê\u0005Æc°?¢\u0004õ\u00059¢"
         .length();
      char var7 = 21;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var8.substring(++var16, var16 + var7);
         int var10001 = -1;

         while (true) {
            char[] var32;
            label56: {
               char[] var20 = var10000.toCharArray();
               int var10003 = var20.length;
               int var12 = 0;
               var32 = var20;
               int _vf_len_1 = var10003;
               char[] var41;
               int var10004;
               if (var10003 <= 1) {
                  var41 = var20;
                  var10004 = var12;
               } else {
                  var32 = var20;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var41 = var20;
                  var10004 = var12;
               }

               while (true) {
                  var41[var10004] = (char)(var41[var10004] ^ switch (var12 % 7) {
                     case 0 -> 90;
                     case 1 -> 110;
                     case 2 -> 75;
                     case 3 -> 114;
                     case 4 -> 98;
                     case 5 -> 112;
                     default -> 94;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var41 = var32;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var41 = var32;
                     var10004 = var12;
                  }
               }
            }

            String var48 = new String(var32).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var48;
                  if ((var16 += var7) >= var10) {
                     a = var11;
                     b = new String[47];
                     long[] var4 = new long[2];
                     int var1 = 0;
                     String var2 = "\u0086¬\u0081\u0014Q!d\u000b¾ \u008e\u0010@\u0093!~";
                     int var3 = "\u0086¬\u0081\u0014Q!d\u000b¾ \u008e\u0010@\u0093!~".length();
                     int var0 = 0;

                     do {
                        int var27 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var27, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var27 = var1++;
                        long var50 = (
                              ((long)var5[0] & 255L) << 56
                                 | ((long)var5[1] & 255L) << 48
                                 | ((long)var5[2] & 255L) << 40
                                 | ((long)var5[3] & 255L) << 32
                                 | ((long)var5[4] & 255L) << 24
                                 | ((long)var5[5] & 255L) << 16
                                 | ((long)var5[6] & 255L) << 8
                                 | (long)var5[7] & 255L
                           )
                           ^ var13;
                        byte var49 = -1;
                        var4[var27] = var50;
                     } while (var0 < var3);

                     c = var4;
                     d = new Integer[2];
                     R = new HashMap<>();
                     int var18 = 248508720 - 7734;
                     var10001 = 248508720 - 23229;
                     int var38 = (int)var13;
                     L = System.getProperty("purxiy.wieldSheets");
                     break label61;
                  }

                  var7 = var8.charAt(var16);
                  break;
               default:
                  var11[var9++] = var48;
                  if ((var16 += var7) < var10) {
                     var7 = var8.charAt(var16);
                     continue label61;
                  }

                  var8 = "©6ðï\u0003yd\u0082";
                  var10 = "©6ðï\u0003yd\u0082".length();
                  var7 = 4;
                  var16 = -1;
            }

            var10000 = var8.substring(++var16, var16 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 27644) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 236;
            case 1 -> 56;
            case 2 -> 148;
            case 3 -> 120;
            case 4 -> 142;
            case 5 -> 212;
            case 6 -> 31;
            case 7 -> 239;
            case 8 -> 224;
            case 9 -> 45;
            case 10 -> 255;
            case 11 -> 237;
            case 12 -> 189;
            case 13 -> 54;
            case 14 -> 116;
            case 15 -> 114;
            case 16 -> 217;
            case 17 -> 108;
            case 18 -> 205;
            case 19 -> 38;
            case 20 -> 111;
            case 21 -> 36;
            case 22 -> 221;
            case 23 -> 83;
            case 24 -> 225;
            case 25 -> 69;
            case 26 -> 65;
            case 27 -> 57;
            case 28 -> 231;
            case 29 -> 152;
            case 30 -> 171;
            case 31 -> 34;
            case 32 -> 30;
            case 33 -> 121;
            case 34 -> 37;
            case 35 -> 8;
            case 36 -> 141;
            case 37 -> 153;
            case 38 -> 40;
            case 39 -> 193;
            case 40 -> 184;
            case 41 -> 103;
            case 42 -> 201;
            case 43 -> 98;
            case 44 -> 160;
            case 45 -> 187;
            case 46 -> 149;
            case 47 -> 155;
            case 48 -> 46;
            case 49 -> 170;
            case 50 -> 0;
            case 51 -> 78;
            case 52 -> 93;
            case 53 -> 167;
            case 54 -> 19;
            case 55 -> 222;
            case 56 -> 2;
            case 57 -> 139;
            case 58 -> 70;
            case 59 -> 109;
            case 60 -> 52;
            case 61 -> 140;
            case 62 -> 15;
            case 63 -> 162;
            case 64 -> 82;
            case 65 -> 250;
            case 66 -> 215;
            case 67 -> 99;
            case 68 -> 254;
            case 69 -> 101;
            case 70 -> 197;
            case 71 -> 80;
            case 72 -> 124;
            case 73 -> 219;
            case 74 -> 112;
            case 75 -> 63;
            case 76 -> 14;
            case 77 -> 129;
            case 78 -> 200;
            case 79 -> 138;
            case 80 -> 122;
            case 81 -> 206;
            case 82 -> 235;
            case 83 -> 29;
            case 84 -> 228;
            case 85 -> 23;
            case 86 -> 3;
            case 87 -> 77;
            case 88 -> 58;
            case 89 -> 61;
            case 90 -> 32;
            case 91 -> 24;
            case 92 -> 136;
            case 93 -> 104;
            case 94 -> 207;
            case 95 -> 195;
            case 96 -> 182;
            case 97 -> 174;
            case 98 -> 92;
            case 99 -> 95;
            case 100 -> 240;
            case 101 -> 89;
            case 102 -> 71;
            case 103 -> 144;
            case 104 -> 135;
            case 105 -> 196;
            case 106 -> 128;
            case 107 -> 16;
            case 108 -> 73;
            case 109 -> 51;
            case 110 -> 143;
            case 111 -> 96;
            case 112 -> 39;
            case 113 -> 118;
            case 114 -> 164;
            case 115 -> 115;
            case 116 -> 132;
            case 117 -> 74;
            case 118 -> 243;
            case 119 -> 75;
            case 120 -> 106;
            case 121 -> 86;
            case 122 -> 10;
            case 123 -> 127;
            case 124 -> 81;
            case 125 -> 232;
            case 126 -> 125;
            case 127 -> 191;
            case 128 -> 68;
            case 129 -> 220;
            case 130 -> 234;
            case 131 -> 176;
            case 132 -> 163;
            case 133 -> 199;
            case 134 -> 161;
            case 135 -> 43;
            case 136 -> 246;
            case 137 -> 100;
            case 138 -> 62;
            case 139 -> 91;
            case 140 -> 185;
            case 141 -> 48;
            case 142 -> 33;
            case 143 -> 88;
            case 144 -> 251;
            case 145 -> 9;
            case 146 -> 26;
            case 147 -> 194;
            case 148 -> 22;
            case 149 -> 42;
            case 150 -> 252;
            case 151 -> 169;
            case 152 -> 7;
            case 153 -> 227;
            case 154 -> 242;
            case 155 -> 175;
            case 156 -> 59;
            case 157 -> 151;
            case 158 -> 177;
            case 159 -> 208;
            case 160 -> 247;
            case 161 -> 49;
            case 162 -> 17;
            case 163 -> 253;
            case 164 -> 188;
            case 165 -> 50;
            case 166 -> 181;
            case 167 -> 230;
            case 168 -> 192;
            case 169 -> 210;
            case 170 -> 21;
            case 171 -> 76;
            case 172 -> 183;
            case 173 -> 233;
            case 174 -> 146;
            case 175 -> 60;
            case 176 -> 145;
            case 177 -> 53;
            case 178 -> 94;
            case 179 -> 90;
            case 180 -> 190;
            case 181 -> 131;
            case 182 -> 113;
            case 183 -> 214;
            case 184 -> 172;
            case 185 -> 79;
            case 186 -> 6;
            case 187 -> 117;
            case 188 -> 147;
            case 189 -> 198;
            case 190 -> 18;
            case 191 -> 84;
            case 192 -> 11;
            case 193 -> 223;
            case 194 -> 87;
            case 195 -> 28;
            case 196 -> 55;
            case 197 -> 102;
            case 198 -> 13;
            case 199 -> 12;
            case 200 -> 47;
            case 201 -> 241;
            case 202 -> 229;
            case 203 -> 244;
            case 204 -> 154;
            case 205 -> 1;
            case 206 -> 157;
            case 207 -> 110;
            case 208 -> 202;
            case 209 -> 27;
            case 210 -> 213;
            case 211 -> 4;
            case 212 -> 123;
            case 213 -> 97;
            case 214 -> 66;
            case 215 -> 166;
            case 216 -> 134;
            case 217 -> 5;
            case 218 -> 107;
            case 219 -> 238;
            case 220 -> 20;
            case 221 -> 203;
            case 222 -> 211;
            case 223 -> 209;
            case 224 -> 44;
            case 225 -> 72;
            case 226 -> 168;
            case 227 -> 150;
            case 228 -> 173;
            case 229 -> 158;
            case 230 -> 35;
            case 231 -> 156;
            case 232 -> 25;
            case 233 -> 249;
            case 234 -> 165;
            case 235 -> 85;
            case 236 -> 178;
            case 237 -> 179;
            case 238 -> 218;
            case 239 -> 130;
            case 240 -> 133;
            case 241 -> 64;
            case 242 -> 245;
            case 243 -> 119;
            case 244 -> 126;
            case 245 -> 180;
            case 246 -> 216;
            case 247 -> 41;
            case 248 -> 226;
            case 249 -> 248;
            case 250 -> 105;
            case 251 -> 159;
            case 252 -> 137;
            case 253 -> 186;
            case 254 -> 204;
            default -> 67;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24884;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static record f(float Z, String J, String k, float L, float j) {
      public float time() {
         return this.Z;
      }

      public String kind() {
         return this.J;
      }

      public String name() {
         return this.k;
      }

      public float volume() {
         return this.L;
      }

      public float pitch() {
         return this.j;
      }
   }

   public static final class h {
      public final String z;
      public final Map<String, float[]> T = new HashMap<>();
      public final Map<String, KnifeClip.u> a = new HashMap<>();
      public final Map<String, Float> q = new HashMap<>();
      public float k = 0.07F;
      public float b = 0.22F;
      public float M = 1.0F;
      private static final String c;

      h(String var1) {
         this.z = var1;
      }

      @Nullable
      public KnifeClip.u clip(String var1) {
         return this.a.get(var1);
      }

      public float number(String var1, float var2) {
         Float var3 = this.q.get(var1);
         return var3 != null ? var3 : var2;
      }

      public KnifeISO885912 pose(String var1, KnifeISO885912 var2) {
         long var3 = 123643228741593L;
         float[] var5 = this.T.get(var1);
         if (var5 == null) {
            var5 = this.T.get(c);
         }

         return var5 == null ? var2.set(new KnifeISO885912()) : var2.set(var5);
      }

      public boolean has(String var1) {
         return this.T.containsKey(var1);
      }
      static {
         _vf_static: {
         char[] var10001 = "\".nq\u001e".toCharArray();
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
               c = var24;
               break _vf_static;
            }

            var16 = var10001;
            var10004 = var0;
         }

         while (true) {
            var16[var10004] = (char)(var16[var10004] ^ switch (var0 % 7) {
               case 0 -> 80;
               case 1 -> 75;
               case 2 -> 15;
               case 3 -> 21;
               case 4 -> 103;
               case 5 -> 125;
               default -> 50;
            });
            var0++;
            if (var3 == 0) {
               var10004 = var3;
               var16 = var10;
            } else {
               if (var3 <= var0) {
                  String var23 = new String(var10).intern();
                  byte var7 = -1;
                  c = var23;
                  break _vf_static;
               }

               var16 = var10;
               var10004 = var0;
            }
         }
      
         }
      }
   }

   public static final class u {
      public final String o;
      public final float E;
      public final float T;
      public final float R;
      public final float v;
      @Nullable
      public final String N;
      public final float J;
      public final float t;
      public final float y;
      public final float g;
      final float[] e;
      final float[][] h;
      final float[][] n;
      final boolean[] W;
      public final List<KnifeClip.f> U;

      u(
         String var1,
         @Nullable String var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float[] var7,
         float[][] var8,
         boolean[] var9,
         boolean[] var10,
         List<KnifeClip.f> var11
      ) {
         this(var1, var2, var3, var4, var5, var6, 0.0F, var3, var4 >= 0.0F ? var4 + 0.07F : var3, 1.0F, var7, var8, var9, var10, var11);
      }

      u(
         String var1,
         @Nullable String var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float[] var11,
         float[][] var12,
         boolean[] var13,
         boolean[] var14,
         List<KnifeClip.f> var15
      ) {
         super();

         long var16 = 54718636289761L;
         long var18 = var16 ^ 30422011118586L;

         this.N = var2;
         this.W = var14;
         this.o = var1;
         this.E = var3;
         this.T = var4;
         this.R = var5;
         this.v = var6;
         this.J = Math.clamp(var7, 0.0F, var3);
         this.t = Math.clamp(var8, this.J, var3);
         this.y = Math.min(var9, var3);
         this.g = var10;
         this.e = var11;
         this.h = var12;
         this.U = List.copyOf(var15);
         this.n = new float[var11.length][8];

         for (int var20 = 0; var20 < 8; var20++) {
            KnifeClip.T(var11, var12, var13, var18, var20, this.n);
         }
      }

      public KnifeISO885912 at(float var1, KnifeISO885912 var2) {
         int var3 = this.e.length;
         if (var3 == 1 || var1 <= this.e[0]) {
            return var2.set(this.h[0]);
         } else if (var1 >= this.e[var3 - 1]) {
            return var2.set(this.h[var3 - 1]);
         } else {
            int var4 = 0;
            int var5 = var3 - 1;

            while (var5 - var4 > 1) {
               int var6 = var4 + var5 >>> 1;
               if (var1 >= this.e[var6]) {
                  var4 = var6;
               } else {
                  var5 = var6;
               }
            }

            int var19 = var4;
            float var7 = this.e[var4 + 1] - this.e[var4];
            float var8 = (var1 - this.e[var4]) / var7;
            float var9 = var8 * var8;
            float var10 = var9 * var8;
            float var11 = 2.0F * var10 - 3.0F * var9 + 1.0F;
            float var12 = var10 - 2.0F * var9 + var8;
            float var13 = -2.0F * var10 + 3.0F * var9;
            float var14 = var10 - var9;

            for (int var15 = 0; var15 < 8; var15++) {
               var2.R[var15] = var11 * this.h[var19][var15]
                  + var12 * var7 * this.n[var19][var15]
                  + var13 * this.h[var19 + 1][var15]
                  + var14 * var7 * this.n[var19 + 1][var15];
            }

            if (this.W[var19 + 1]) {
               float[] var20 = this.h[var19];
               float[] var16 = this.h[var19 + 1];
               Quaternionf var17 = KnifeISO885912.rotation(var20[3], var20[4], var20[5], new Quaternionf());
               Quaternionf var18 = KnifeISO885912.rotation(var16[3], var16[4], var16[5], new Quaternionf());
               KnifeISO885912.angles(var17.slerp(var18, var13), var2.R[3], var2.R[5], var2.R);
            }

            return var2;
         }
      }

      public KnifeISO885912 first(KnifeISO885912 var1) {
         return var1.set(this.h[0]);
      }

      public KnifeISO885912 last(KnifeISO885912 var1) {
         return var1.set(this.h[this.h.length - 1]);
      }

      public int keys() {
         return this.e.length;
      }
   }
}
