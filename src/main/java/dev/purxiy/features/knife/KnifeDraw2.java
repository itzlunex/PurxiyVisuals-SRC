package dev.purxiy.features.knife;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class KnifeDraw2 {
   public static final int i;
   public static final int t = 0;
   public static final int A = 1;
   public static final int D;
   static final int L;
   private static final int w;
   private static final float U = 0.05F;
   private static final float c = 0.14F;
   public static final KnifeDraw2.Inner_a M;
   private static final int v = 0;
   private static final int q;
   private static final int k;
   private static final int B;
   private static final int O;
   private static final int Z;
   private static final int r;
   static final String[] y;
   private static List<List<KnifeDraw2.z>> P;
   private static List<List<KnifeDraw2.z>> u;
   private static List<List<KnifeDraw2.z>> f;
   private static KnifeDraw2.z[] H;
   private static final List<String> n;
   private static final String[] p;
   private static final int[] I;
   private static final String[][] Y;
   private static final String[][] b;
   private static final int m = 0;
   private static final int g;
   private static final int C;
   private static final int R;
   private static final int x;
   private static final int s;
   private static final int[][] e;
   static float V;
   static float W;
   static float G;
   private static final float h = 0.12F;
   private static final String[] a;
   private static final String[] d;
   private static final long[] j;
   private static final Integer[] l;

   private KnifeDraw2() {
   }

   public static List<KnifeDraw2.z> inspects(int var0) {
      return P.get(var0);
   }

   public static List<KnifeDraw2.z> fidgets(int var0) {
      return u.get(var0);
   }

   public static List<KnifeDraw2.z> walks(int var0) {
      return f.get(var0);
   }

   public static KnifeDraw2.z draw(int var0) {
      return H[var0];
   }

   public static KnifeDraw2.z inspect(int var0) {
      return P.get(var0).getFirst();
   }

   public static List<KnifeDraw2.z> all() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < y.length; var1++) {
         var0.add(H[var1]);
         var0.addAll(P.get(var1));
         var0.addAll(f.get(var1));
         var0.addAll(u.get(var1));
      }

      return var0;
   }

   public static float ease(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   public static void load(String var0) {
      long var1 = 42084472905600L;
      long var3 = var1 ^ 103131916678430L;
      long var5 = var1 ^ 33397624052943L;
      List var7 = H(var0, var3);
      ArrayList var8 = new ArrayList();
      ArrayList var9 = new ArrayList();
      ArrayList var10 = new ArrayList();
      KnifeDraw2.z[] var11 = new KnifeDraw2.z[y.length];

      for (int var12 = 0; var12 < y.length; var12++) {
         var8.add(new ArrayList());
         var9.add(new ArrayList());
         var10.add(new ArrayList());
      }

      for (KnifeDraw2.Inner_s var13 : (List<Inner_s>)var7) {
         for (int var14 = 0; var14 < y.length; var14++) {
            if (var13.U == var14 || var13.U < 0) {
               KnifeDraw2.Inner_s var15 = var13.U < 0 ? var13.forKnife(var14) : var13;
               KnifeDraw2.z var16 = d(var5, var15);
               String var17 = var15.v;
               switch (var17) {
                  case "draw":
                     if (var11[var14] != null) {
                        String var25 = y[var14];
                        int var29 = -1911655950 - -28622;
                        throw new IllegalArgumentException("Two draws for " + var25);
                     }

                     var11[var14] = var16;
                     break;
                  case "inspect":
                     ((List)var8.get(var14)).add(var16);
                     break;
                  case "walk":
                     ((List)var10.get(var14)).add(var16);
                     break;
                  default:
                     ((List)var9.get(var14)).add(var16);
               }
            }
         }
      }

      for (int var20 = 0; var20 < y.length; var20++) {
         if (var11[var20] == null || ((List)var8.get(var20)).isEmpty()) {
            String var26 = y[var20];
            int var30 = -1911655950 - -28678;
            int var31 = 1911655950 - 32575;
            int var32 = (int)var1;
            throw new IllegalArgumentException("Missing a draw or an inspect for " + var26);
         }

         var8.set(var20, List.copyOf((Collection)var8.get(var20)));
         var9.set(var20, List.copyOf((Collection)var9.get(var20)));
         var10.set(var20, List.copyOf((Collection)var10.get(var20)));
      }

      P = List.copyOf(var8);
      u = List.copyOf(var9);
      f = List.copyOf(var10);
      H = var11;
   }

   private static List H(String var0, long var1) {
      long var3 = var1 ^ 37444099852450L;
      long var5 = var1 ^ 31948515716201L;
      long var7 = var1 ^ 78673372993868L;
      long var9 = var1 ^ 128535307132697L;
      ArrayList var11 = new ArrayList();
      KnifeDraw2.Inner_s var12 = null;
      int var13 = -1;
      String var14 = null;
      int var15 = 0;
      HashMap var16 = new HashMap();
      HashMap var17 = new HashMap();
      StringBuilder var18 = new StringBuilder();
      String[] var19 = var0.split("\n");
      int var20 = var19.length;
      int var21 = 0;

      while (var21 < var20) {
         String[] var25;
         label132: {
            String var22 = var19[var21];
            var15++;
            long var10002 = 7440121938872446380L ^ var1;
            int var23 = var22.indexOf(35);
            String var24 = (var23 >= 0 ? var22.substring(0, var23) : var22).strip();
            if (!var24.isEmpty()) {
               if (var24.startsWith("[")) {
                  if (!var24.endsWith("]")) {
                     int var75 = -884198220 - -((char)-24509);
                     int var82 = 884198220 - (char)-23505;
                     int var87 = (int)var1;
                     var82 = -884198220 - -((char)-24531);
                     var87 = 884198220 - (char)-13907;
                     int var89 = (int)var1;
                     throw new IllegalArgumentException("A knife trick header needs its ] on line " + var15 + ": " + var24);
                  }

                  var12 = new KnifeDraw2.Inner_s(var24.substring(1, var24.length() - 1).trim());
                  var12.z.append((CharSequence)var18);
                  var11.add(var12);
                  var17 = new HashMap(var16);
                  var13 = -1;
                  var14 = null;
               } else {
                  int var49 = -884198220 - -22452;
                  var25 = var24.split("\\s+");
                  String var26 = var25[0].toLowerCase(Locale.ROOT);
                  int var50 = -884198220 - -((char)-29710);
                  if (var26.equals("pose")) {
                     int var31 = var25.length > 3 ? List.of(p).indexOf(var25[1].toLowerCase(Locale.ROOT)) : -1;
                     if (var31 < 0 || var25.length != I[var31] + 3) {
                        int var74 = -884198220 - -30947;
                        int var81 = (int)var1;
                        throw new IllegalArgumentException("A pose is: pose <track> <name> and a value per channel, on line " + var15);
                     }

                     float[] var33 = new float[I[var31]];
                     int var29 = 0;

                     while (var29 < var33.length) {
                        var33[var29] = Float.parseFloat(var25[var29 + 3]);
                        var29++;
                        if (var1 < 0L) {
                           break;
                        }
                     }

                     String var34 = p[var31] + "@" + var25[2].toLowerCase(Locale.ROOT);
                     var16.put(var34, var33);
                     if (var1 < 1L) {
                        continue;
                     }

                     var17.put(var34, var33);
                     StringBuilder var37 = var18.append(var24);
                     short var47 = 23390;
                     var10002 = 4084935686284787177L ^ var1;
                     var37.append('\n');
                     if (var12 != null) {
                        var37 = var12.z.append(var24);
                        var47 = 30016;
                        var10002 = 2521044030125020099L ^ var1;
                        var37.append('\n');
                     }
                  } else {
                     label131: {
                        if (var12 == null) {
                           int var73 = -884198220 - -((char)-24515);
                           int var79 = 884198220 - 27815;
                           int var85 = (int)var1;
                           var79 = -884198220 - -((char)-24549);
                           var85 = 884198220 - 20135;
                           throw new IllegalArgumentException("A knife key before any trick on line " + var15 + ": " + var24);
                        }

                        StringBuilder var10000 = var12.z.append(var24);
                        int var41 = 30016;
                        var10002 = 2521044030125020099L ^ var1;
                        var10000.append('\n');
                        byte var27 = 0;
                        if (Character.isLetter(var26.charAt(0))) {
                           int var28 = List.of(p).indexOf(var26);
                           var41 = -884198220 - -((char)-24544);
                           int var52 = 884198220 - 23586;
                           if (var26.equals("spring")) {
                              t(var12, var3, var25);
                              break label131;
                           }

                           if (var28 >= 0) {
                              var13 = var28;
                              var14 = null;
                           } else {
                              int var35 = -884198220 - -((char)-24505);
                              var41 = 884198220 - (char)-23641;
                              int var53 = (int)var1;
                              var41 = -884198220 - -((char)-24607);
                              int var54 = 884198220 - 32005;
                              int var55 = -884198220 - -((char)-24523);
                              if (!List.of("hold", "sound", "kick").contains(var26)) {
                                 break label132;
                              }

                              var13 = -1;
                              var14 = var26;
                              if (var1 <= 0L) {
                                 break label132;
                              }
                           }

                           var27 = 1;
                           if (var25.length == 1) {
                              break label131;
                           }
                        }

                        String[] var32 = Arrays.copyOfRange(var25, var27, var25.length);

                        try {
                           if (var13 >= 0) {
                              var12.N[var13].add(i(var32, var13, var17, var12, var15, var7), var12, var15);
                           } else {
                              int var36 = -884198220 - -((char)-24511);
                              var41 = -884198220 - -((char)-18476);
                              int var56 = (int)var1;
                              if ("hold".equals(var14)) {
                                 var12.F.add(F(var32, var12, var9, var15));
                              } else if (a(-884198220 - -((char)-24609), 884198220 - 29600, (int)var1).equals(var14)) {
                                 var12.t
                                    .add(
                                       new KnifeDraw2.Inner_i(
                                          Float.parseFloat(var32[0]),
                                          var32[1].toLowerCase(Locale.ROOT),
                                          var32.length > 2 ? Float.parseFloat(var32[2]) : 1.0F,
                                          var32.length > 3 ? Float.parseFloat(var32[3]) : 1.0F
                                       )
                                    );
                              } else {
                                 if (!a(-884198220 - -((char)-24519), -884198220 - -20229, (int)var1).equals(var14)) {
                                    int var57 = -884198220 - -((char)-24524);
                                    int var70 = (int)var1;
                                    throw var12.error("Knife keys outside a track on line " + var15);
                                 }

                                 var12.L.add(C(var32, var12, var15, var5));
                              }
                           }
                        } catch (ArrayIndexOutOfBoundsException | NumberFormatException var30) {
                           int var68 = -884198220 - -((char)-15752);
                           var68 = -884198220 - -((char)-24549);
                           throw var12.error("Unreadable knife key on line " + var15 + ": " + var24);
                        }
                     }
                  }
               }
            }

            var21++;
            continue;
         }

         String var46 = var25[0];
         int var66 = -884198220 - -((char)-24541);
         int var71 = -884198220 - -((char)-16902);
         int var77 = (int)var1;
         var71 = -884198220 - -((char)-24598);
         var77 = 884198220 - (char)-29398;
         int var84 = (int)var1;
         throw var12.error("Unknown knife track '" + var46 + "' on line " + var15);
      }

      return var11;
   }

   private static String[] i(String[] var0, int var1, Map var2, KnifeDraw2.Inner_s var3, int var4, long var5) {
      if (var0.length >= 2 && (var0[1].startsWith("@") || var0[1].equals("="))) {
         float[] var7;
         if (var0[1].equals("=")) {
            List var8 = var3.N[var1].o;
            if (var8.isEmpty()) {
               throw var3.error("A key like the one before it needs one before it, on line " + var4);
            }

            var7 = Arrays.copyOfRange((float[])var8.getLast(), 1, I[var1] + 1);
         } else {
            String var14 = var0[1].substring(1).toLowerCase(Locale.ROOT);
            float[] var9 = (float[])var2.get(p[var1] + "@" + var14);
            if (var9 == null) {
               String var10000 = p[var1];
               int var22 = 1497343680 + 17915;
               int var26 = (int)var5;
               if (var10000.equals("off")) {
                  var22 = 1497343680 - 6377;
                  var26 = -1497343680 + -14155;
                  int var32 = (int)var5;
                  if (var2.containsKey("hand@" + var14)) {
                     var22 = 1497343680 - 6455;
                     var26 = -1497343680 + -5353;
                     var32 = (int)var5;
                     var9 = Arrays.copyOf((float[])var2.get("hand@" + var14), I[var1]);
                     var9[I[var1] - 1] = 1.0F;
                  }
               }
            }

            if (var9 == null) {
               String var20 = p[var1];
               String var12 = var0[1];
               String var13 = var20;
               int var21 = 1497343680 - 6448;
               int var25 = -1497343680 + -13070;
               int var30 = (int)var5;
               var30 = 1497343680 - 6415;
               int var36 = 1497343680 - 2287;
               int var38 = (int)var5;
               var38 = 1497343680 - 6410;
               int var40 = -1497343680 + -18601;
               throw var3.error("Unknown " + var13 + " pose '" + var12 + "' on line " + var4);
            }

            var7 = (float[])var9.clone();
         }

         for (int var15 = 2; var15 < var0.length; var15++) {
            String[] var17 = var0[var15].split("=");
            int var10 = var17.length == 2 ? List.of(b[var1]).indexOf(var17[0].toLowerCase(Locale.ROOT)) : -1;
            if (var10 < 0) {
               String var19 = var0[var15];
               int var29 = 1497343680 - 6374;
               int var34 = 1497343680 - 233;
               var34 = 1497343680 - 6410;
               throw var3.error("Unknown override '" + var19 + "' on line " + var4);
            }

            var7[var10] = Float.parseFloat(var17[1]);
         }

         String[] var16 = new String[var7.length + 1];
         var16[0] = var0[0];
         int var18 = 0;

         while (var18 < var7.length) {
            var16[var18 + 1] = Float.toString(var7[var18]);
            var18++;
            if (var5 < 1L) {
               break;
            }
         }

         return var16;
      } else {
         return var0;
      }
   }

   private static void t(KnifeDraw2.Inner_s var0, long var1, String[] var3) {
      int var4 = List.of("hand", "knife", "off").indexOf(var3[1].toLowerCase(Locale.ROOT));
      if (var4 >= 0 && var3.length >= 4) {
         var0.M[var4 * 2] = Float.parseFloat(var3[2]);
         var0.M[var4 * 2 + 1] = Float.parseFloat(var3[3]);
      } else {
         throw var0.error("A spring is: spring hand|knife|off hz damping");
      }
   }

   private static KnifeDraw2.Inner_m F(String[] var0, KnifeDraw2.Inner_s var1, long var2, int var4) {
      int var10000 = 1042137570 + (char)-30212;
      float var5 = Float.parseFloat(var0[0]);
      int var6 = List.of("main", "off", "air").indexOf(var0[1].toLowerCase(Locale.ROOT));
      if (var6 < 0) {
         throw var1.error("A hold is main, off or air, on line " + var4);
      } else {
         float var7 = 0.0F;
         float var8 = 20.0F;
         int var9 = 2;
         if (var6 == 2) {
            var7 = var0.length > 2 ? Float.parseFloat(var0[2]) : 1.0F;
            if (var0.length > 3) {
               var10000 = 1042137570 + (char)-30241;
               var10000 = "xyz".indexOf(var0[3].toLowerCase(Locale.ROOT));
            } else {
               var10000 = 2;
            }

            var9 = var10000;
            if (var9 < 0) {
               throw var1.error("A toss turns about the knife's x, y or z, on line " + var4);
            }

            var8 = var0.length > 4 ? Float.parseFloat(var0[4]) : var8;
         }

         return new KnifeDraw2.Inner_m(var5, var6, var7, var9, var8);
      }
   }

   private static KnifeDraw2.Inner_l C(String[] var0, KnifeDraw2.Inner_s var1, int var2, long var3) {
      int var5 = List.of("hand", "knife", "off").indexOf(var0[1].toLowerCase(Locale.ROOT));
      if (var5 < 0) {
         throw var1.error("A kick pushes the hand, the knife or the off hand, on line " + var2);
      } else {
         int var6 = List.of(Y[var5]).indexOf(var0[2].toLowerCase(Locale.ROOT));
         if (var6 < 0) {
            String var8 = var0[2];
            throw var1.error("Unknown channel '" + var8 + "' for a kick on line " + var2);
         } else {
            return new KnifeDraw2.Inner_l(Float.parseFloat(var0[0]), var5, var6, Float.parseFloat(var0[3]));
         }
      }
   }

   private static KnifeDraw2.z d(long var0, KnifeDraw2.Inner_s var2) {
      long var10001 = var0 ^ 87180963981794L;
      int var3 = (int)((var0 ^ 87180963981794L) >>> 32);
      int var4 = (int)((var0 ^ 87180963981794L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      long var6 = var0 ^ 124918422549527L;
      long var8 = var0 ^ 74675212400238L;
      long var10 = var0 ^ 131141164063260L;
      long var12 = var0 ^ 45972412429798L;
      long var14 = var0 ^ 34898975551013L;
      long var16 = var0 ^ 132087752719704L;
      long var18 = var0 ^ 21184519577045L;
      float var20 = var2.duration();
      if (var20 < 0.2F) {
         int var65 = 1938394230 + (char)-3909;
         int var75 = -1938394230 + -((char)-4991);
         int var89 = (int)var0;
         throw var2.error("A knife trick lasts a moment at least");
      } else {
         ArrayList var21 = new ArrayList<>(var2.F);
         var21.sort(Comparator.comparingDouble(KnifeDraw2.Inner_m::time));
         if (var21.isEmpty() || ((KnifeDraw2.Inner_m)var21.getFirst()).F > 0.0F) {
            var21.addFirst(new KnifeDraw2.Inner_m(0.0F, 0, 0.0F, 2, 0.0F));
         }

         var2.S = var21;

         for (int var22 = 0; var22 < var21.size(); var22++) {
            KnifeDraw2.Inner_m var23 = (KnifeDraw2.Inner_m)var21.get(var22);
            if (var23.y == 2) {
               if (var22 == 0 || var22 + 1 >= var21.size() || ((KnifeDraw2.Inner_m)var21.get(var22 + 1)).y == 2) {
                  int var61 = 1938394230 + (char)-3868;
                  int var67 = 1938394230 + (char)-21998;
                  int var77 = (int)var0;
                  throw var2.error("A tossed knife is thrown from a hand and caught by one");
               }

               if (((KnifeDraw2.Inner_m)var21.get(var22 + 1)).F - var23.F < 0.12F) {
                  int var60 = 1938394230 + (char)-3881;
                  int var66 = -1938394230 + -((char)-28204);
                  int var76 = (int)var0;
                  throw var2.error("A toss lasts a moment at least");
               }
            }

            if (var23.y == 1 && !var2.i) {
               int var59 = 1938394230 + (char)-3912;
               throw var2.error("A trick where your other hand holds the knife is marked | twohand");
            }
         }

         int var41 = (int)Math.ceil((double)(var20 * 240.0F)) + 1;
         float[][] var42 = L(var2, var41, var20, var8, List.of());
         KnifeDraw2.Inner_y[] var24 = O(var2, var3, (short)var4, var21, var42, var41, var5);
         ArrayList var25 = new ArrayList();

         for (KnifeDraw2.Inner_y var29 : var24) {
            var29.knock(var42, var25);
            if (var0 <= 1L) {
               break;
            }
         }

         var42 = L(var2, var41, var20, var8, var25);
         short var62 = 27296;
         long var68 = 5817192255238350316L ^ var0;
         float[] var45 = new float[var41 * 25];
         Matrix4f[] var46 = new Matrix4f[var41];
         Matrix4f[] var47 = new Matrix4f[var41];
         Matrix4f[] var48 = new Matrix4f[var41];
         R(var2, var21, var42, var6, var41, var46, var47, var48);
         var24 = O(var2, var3, (short)var4, var21, var42, var41, var5);

         for (KnifeDraw2.Inner_y var33 : var24) {
            var33.fly(var2, var42, var48);
            if (var0 <= 1L) {
               break;
            }
         }

         Quaternionf var49 = new Quaternionf();
         Vector3f var50 = new Vector3f();
         int var51 = 0;

         while (var51 < var41) {
            short var63 = 27296;
            var68 = 5817192255238350316L ^ var0;
            int var54 = var51 * 25;
            P(var45, var54 + 0, var10, var46[var51], var50, var49);
            short var10004 = 29967;
            long var10005 = 6364683103604062806L ^ var0;
            P(var45, var54 + 7, var10, var47[var51], var50, var49);
            long var103;
            int var10000 = (var103 = var0 - 0L) == 0L ? 0 : (var103 < 0L ? -1 : 1);
            short var78 = 17100;
            long var90 = 7426819344980413844L ^ var0;
            P(var45, var54 + 15, var10, var48[var51], var50, var49);
            var78 = 31938;
            long var91 = 6828688884251308935L ^ var0;
            int var70 = var54 + 14;
            float[] var80 = var42[var51];
            var10004 = 14990;
            var10005 = 4291969025806562755L ^ var0;
            var45[var70] = Math.clamp(var80[20], 0.0F, 1.0F);
            var78 = 13787;
            long var93 = 2026001523851688627L ^ var0;
            int var71 = var54 + 22;
            float[] var82 = var42[var51];
            var10004 = 24602;
            var10005 = 3017930566901280633L ^ var0;
            var45[var71] = var82[12];
            var78 = 13787;
            long var95 = 2026001523851688627L ^ var0;
            int var72 = var54 + 22 + 1;
            float[] var84 = var42[var51];
            var10004 = 3437;
            var10005 = 942850680275255851L ^ var0;
            var45[var72] = var84[13];
            var78 = 29524;
            long var97 = 8807485733218958343L ^ var0;
            var45[var54 + 24] = (float)a(var21, var16, (float)var51 / 240.0F);
            var51++;
            if (var10000 <= 0) {
               break;
            }
         }

         int[] var57 = new int[]{0, 0, 0};
         short var86 = 18974;
         long var98 = 612244942387873111L ^ var0;
         var57[1] = 7;
         var86 = 17100;
         var98 = 7426819344980413844L ^ var0;
         var57[2] = 15;
         int[] var52 = var57;
         int var55 = var52.length;

         for (int var34 = 0; var34 < var55; var34++) {
            int var35 = var52[var34];
            int var36 = 1;

            while (var36 < var41) {
               int var58 = var36 - 1;
               short var64 = 27296;
               var68 = 5817192255238350316L ^ var0;
               int var37 = var58 * 25 + var35 + 3;
               short var74 = 27296;
               long var88 = 5817192255238350316L ^ var0;
               int var38 = var36 * 25 + var35 + 3;
               float var39 = var45[var37] * var45[var38]
                  + var45[var37 + 1] * var45[var38 + 1]
                  + var45[var37 + 2] * var45[var38 + 2]
                  + var45[var37 + 3] * var45[var38 + 3];
               if (var0 >= 1L) {
                  if (var39 < 0.0F) {
                     for (int var40 = 0; var40 < 4; var40++) {
                        var45[var38 + var40] = -var45[var38 + var40];
                     }
                  }

                  var36++;
               }
            }
         }

         ArrayList var53 = new ArrayList<>(var2.t);
         E(var14, var2, var21, var42, var48, var24, var41, var53);
         var53.sort(Comparator.comparingDouble(KnifeDraw2.Inner_i::time));
         float[] var56 = U(var2, var21, var45, var41, var20, var12);
         return new KnifeDraw2.z(var2.U, var2.v, var2.P, var18, var2.i, var2.X, var2.J, var56[0], var56[1], var20, var45, (KnifeDraw2.Inner_i[])var53.toArray(new KnifeDraw2.Inner_i[0]), var2.z.toString());
      }
   }
   private static float[] U(KnifeDraw2.Inner_s var0, List var1, float[] var2, int var3, float var4, long var5) {
      float var33 = 0.0F;
      KnifeDraw2.Inner_w var7 = new KnifeDraw2.Inner_w().rest(Math.max(0, var0.U));
      Vector3f var8 = var7.N.getTranslation(new Vector3f());
      Quaternionf var9 = var7.N.getNormalizedRotation(new Quaternionf());
      Matrix4f var10 = new Matrix4f(var7.N).invertAffine().mul(var7.r);
      Vector3f var11 = var10.getTranslation(new Vector3f());
      Quaternionf var12 = var10.getNormalizedRotation(new Quaternionf());
      float[] var13 = new float[var3];
      float var14 = 1.0E-6F;
      Matrix4f var15 = new Matrix4f();
      Matrix4f var16 = new Matrix4f();
      int var17 = 0;

      int var10000;
      while (true) {
         if (var17 < var3) {
            var10000 = var17;
            if (var5 < 1L) {
               break;
            }

            short var10001 = 24368;
            long var10002 = 8502580008767612298L ^ var5;
            int var18 = var17 * 25;
            float var37 = var2[var18 + 0];
            float var10003 = var2[var18 + 0 + 1];
            float var10004 = var2[var18 + 0 + 2];
            float var10007 = var2[var18 + 0 + 3];
            float var10008 = var2[var18 + 0 + 4];
            float var10009 = var2[var18 + 0 + 5];
            int var10011 = var18 + 0;
            int var10012 = 4220;
            long var10013 = 236628468021275340L ^ var5;
            var15.translationRotate(var37, var10003, var10004, new Quaternionf(var10007, var10008, var10009, var2[var10011 + 6]));
            short var10005 = 15880;
            long var10006 = 6311169349266015419L ^ var5;
            var10003 = var2[var18 + 15];
            short var41 = 17100;
            long var42 = 7426846005070493810L ^ var5;
            var10004 = var2[var18 + 15 + 1];
            short var43 = 17100;
            long var44 = 7426846005070493810L ^ var5;
            float var40 = var2[var18 + 15 + 2];
            short var10010 = 17100;
            long var48 = 7426846005070493810L ^ var5;
            var10008 = var2[var18 + 15 + 3];
            short var49 = 17100;
            long var50 = 7426846005070493810L ^ var5;
            var10009 = var2[var18 + 15 + 4];
            var10012 = (short)17100;
            var10013 = 7426846005070493810L ^ var5;
            float var47 = var2[var18 + 15 + 5];
            short var54 = 17100;
            long var10014 = 7426846005070493810L ^ var5;
            var10012 = var18 + 15;
            short var55 = 4220;
            var10014 = 236628468021275340L ^ var5;
            var16.translationRotate(var10003, var10004, var40, new Quaternionf(var10008, var10009, var47, var2[var10012 + 6]));
            long var57;
            var10000 = (var57 = var5 - 1L) == 0L ? 0 : (var57 < 0L ? -1 : 1);
            Matrix4f var19 = new Matrix4f(var15).invertAffine().mul(var16);
            var13[var17] = var15.getTranslation(new Vector3f()).distance(var8)
               + 0.05F * N(var15.getNormalizedRotation(new Quaternionf()), var9)
               + var19.getTranslation(new Vector3f()).distance(var11)
               + 0.03F * N(var19.getNormalizedRotation(new Quaternionf()), var12);
            var14 = Math.max(var14, var13[var17]);
            var17++;
            if (var10000 >= 0) {
               continue;
            }
         }

         var17 = 0;
         var10000 = var3 - 1;
         break;
      }

      int var26 = var10000;

      float var36;
      label102: {
         label101:
         while (true) {
            if (var17 < var3 - 1) {
               float var31 = var13[var17];
               if (var5 > 1L) {
                  float var58;
                  var10000 = (var58 = var31 - 0.25F * var14) == 0.0F ? 0 : (var58 < 0.0F ? -1 : 1);
                  if (var5 > 1L) {
                     if (var10000 < 0) {
                        var17++;
                        if (var5 >= 0L) {
                           continue;
                        }
                     }

                     var10000 = var26;
                  }
               } else {
                  if (!(var31 < 0.25F * var14)) {
                     break;
                  }

                  var26--;
                  if (var5 < 1L) {
                     break;
                  }

                  var10000 = var26;
               }
            } else {
               var10000 = var26;
            }

            while (true) {
               if (var10000 <= 0) {
                  break label101;
               }

               var33 = var13[var26];
               var36 = 0.4F;
               if (var5 < 1L || var5 < 1L) {
                  break label102;
               }

               if (!(var33 < 0.4F * var14)) {
                  break label101;
               }

               var26--;
               if (var5 < 1L) {
                  break label101;
               }

               var10000 = var26;
            }
         }

         var33 = (float)var17;
         var36 = 240.0F;
      }

      float var27 = var33 / var36;
      float var20 = (float)var26 / 240.0F;
      int[] var21 = new int[]{1, 2};
      int var22 = var21.length;
      int var23 = 0;

      while (var23 < var22) {
         int var24 = var21[var23];
         float[] var25 = var0.N[var24].still();
         if (var5 > 1L) {
            if (var25 != null) {
               var27 = Math.min(var27, var25[0]);
               var20 = Math.max(var20, var25[1] + (var24 == 2 ? 0.06F : 0.02F));
            }

            var23++;
         }

         if (var5 < 1L) {
            break;
         }
      }

      Iterator var28 = var1.iterator();

      while (true) {
         if (var28.hasNext()) {
            label56: {
               KnifeDraw2.Inner_m var29 = (KnifeDraw2.Inner_m)var28.next();
               if (var5 >= 1L) {
                  float var59;
                  var10000 = (var59 = var29.F - 0.0F) == 0.0F ? 0 : (var59 < 0.0F ? -1 : 1);
                  if (var5 <= 0L) {
                     break;
                  }

                  if (var10000 <= 0) {
                     break label56;
                  }

                  var27 = Math.min(var27, var29.F - 0.03F);
               }

               var20 = Math.max(var20, var29.F + 0.08F);
            }

            if (var5 > 1L) {
               continue;
            }
         }

         var10000 = 2;
         break;
      }

      float[] var35 = new float[var10000];
      var35[0] = Math.max(0.0F, var27);
      var35[1] = Math.min(Math.max(var20, var27 + 0.2F), var4);
      return var35;
   }

   static float decay(float var0, float var1, float var2, float var3) {
      if (var0 < 0.0F) {
         return -decay(-var0, -var1, var2, var3);
      } else if (!(var0 < 1.0E-6F) && !(var3 >= var2)) {
         float var4 = Math.min(var1, 0.0F);
         float var5 = var4 < 0.0F ? Math.min(var2, -5.0F * var0 / var4) : var2;
         if (var3 >= var5) {
            return 0.0F;
         } else {
            float var6 = var5 * var5;
            float var7 = var6 * var5;
            float var8 = var7 * var5;
            float var9 = var8 * var5;
            float var10 = (-8.0F * var4 * var5 - 20.0F * var0) / var6;
            float var11 = -(var10 * var6 + 6.0F * var4 * var5 + 12.0F * var0) / (2.0F * var9);
            float var12 = (3.0F * var10 * var6 + 16.0F * var4 * var5 + 30.0F * var0) / (2.0F * var8);
            float var13 = -(3.0F * var10 * var6 + 12.0F * var4 * var5 + 20.0F * var0) / (2.0F * var7);
            return ((((var11 * var3 + var12) * var3 + var13) * var3 + var10 * 0.5F) * var3 + var4) * var3 + var0;
         }
      } else {
         return 0.0F;
      }
   }

   private static void P(float[] var0, int var1, long var2, Matrix4f var4, Vector3f var5, Quaternionf var6) {
      var4.getTranslation(var5);
      var4.getNormalizedRotation(var6);
      var0[var1] = var5.x;
      var0[var1 + 1] = var5.y;
      var0[var1 + 2] = var5.z;
      var0[var1 + 3] = var6.x;
      var0[var1 + 4] = var6.y;
      var0[var1 + 5] = var6.z;
      short var10002 = 4220;
      long var10003 = 236706010953614646L ^ var2;
      var0[var1 + 6] = var6.w;
   }

   private static int a(List var0, long var1, float var3) {
      int var4 = 0;
      Iterator var5 = var0.iterator();

      int var7;
      while (true) {
         if (var5.hasNext()) {
            label22: {
               KnifeDraw2.Inner_m var6 = (KnifeDraw2.Inner_m)var5.next();
               KnifeDraw2.Inner_m var10000 = var6;
               if (var1 >= 1L) {
                  float var8;
                  var7 = (var8 = var6.F - (var3 + 1.0E-6F)) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
                  if (var1 <= 0L) {
                     break;
                  }

                  if (var7 > 0) {
                     break label22;
                  }

                  var10000 = var6;
               }

               var4 = var10000.y;
            }

            if (var1 >= 0L) {
               continue;
            }
         }

         var7 = var4;
         break;
      }

      return var7;
   }

   private static void A(int var0, short var1, KnifeDraw2.Inner_s var2, float var3, short var4, float[] var5) {
      long var6 = (long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      var2.N[0].eval(var3, var5, 0);
      var2.N[1].eval(var3, var5, a(4220, 236582665709467289L ^ var6));
      var2.N[2].eval(var3, var5, a(24747, 99206471871645274L ^ var6));
      var2.N[3].eval(var3, var5, a(16095, 8707298981966387247L ^ var6));
      var2.N[4].eval(var3, var5, a(31938, 6828696644859288116L ^ var6));
   }
   private static float[][] L(KnifeDraw2.Inner_s var0, int var1, float var2, long var3, List var5) {
      float var40 = 0.0F;
      long var10001 = var3 ^ 75719020011485L;
      int var6 = (int)((var3 ^ 75719020011485L) >>> 32);
      int var7 = (int)((var3 ^ 75719020011485L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var3 ^ 65733368630070L;
      short var44 = 607;
      long var10002 = 119847553776581503L ^ var3;
      float[][] var11 = new float[var1][23];
      float var12 = 0.0010416667F;
      int var10000 = 31193;
      var10001 = 4269069006250311913L ^ var3;
      float[] var13 = new float[23];
      var10000 = (short)31193;
      var10001 = 4269069006250311913L ^ var3;
      float[] var14 = new float[23];
      var10000 = (short)31193;
      var10001 = 4269069006250311913L ^ var3;
      float[] var15 = new float[23];
      var10000 = (short)31193;
      var10001 = 4269069006250311913L ^ var3;
      float[] var16 = new float[23];
      var10000 = (short)31193;
      var10001 = 4269069006250311913L ^ var3;
      float[] var17 = new float[23];
      ArrayList var18 = new ArrayList<>(var0.L);
      var18.addAll(var5);
      var18.sort(Comparator.comparingDouble(KnifeDraw2.Inner_l::time));
      int var19 = 0;
      float var20 = 0.0F;
      int var21 = 0;

      while (var21 < var1) {
         float var22 = (float)var21 / 240.0F;

         label142:
         while (true) {
            float var39 = var20;
            float var50 = var22 - 1.0E-7F;

            label139:
            while (var39 < var50) {
               var40 = var12;
               if (var3 < 1L) {
                  break label142;
               }

               float var23;
               label136: {
                  var23 = Math.min(var12, var22 - var20);
                  A(var6, (short)var7, var0, var20 - var12, (short)var8, var13);
                  int var24;
                  int var25;
                  if (var3 >= 1L) {
                     A(var6, (short)var7, var0, var20, (short)var8, var14);
                     A(var6, (short)var7, var0, var20 + var12, (short)var8, var15);
                     var24 = a(var0.S, var9, var20) == 2 ? 1 : 0;
                     var25 = 0;
                     if (var25 >= e.length) {
                        break label136;
                     }
                  } else {
                     var24 = var6;
                     var25 = 0;
                     if (var25 >= e.length) {
                        break label136;
                     }
                  }

                  while (true) {
                     float var26 = (float)((Math.PI * 2) * (double)var0.M[var25 * 2]);
                     if (var3 >= 0L) {
                        float var27 = var0.M[var25 * 2 + 1];
                        int var28 = e[var25][0];

                        while (true) {
                           if (var28 >= e[var25][1]) {
                              var25++;
                              break;
                           }

                           if (var3 < 0L) {
                              break;
                           }

                           label129: {
                              label128: {
                                 var10000 = var25;
                                 if (var3 >= 1L) {
                                    if (var25 != 1) {
                                       break label128;
                                    }

                                    var10000 = var24;
                                 }

                                 if (var10000 != 0) {
                                    float var29 = (float)Math.exp((double)(-var23 / 0.025F));
                                    var17[var28] *= var29;
                                    var16[var28] *= var29;
                                    if (var3 >= 0L) {
                                       break label129;
                                    }
                                 }
                              }

                              float var34 = (var15[var28] - 2.0F * var14[var28] + var13[var28]) / (var12 * var12);
                              var17[var28] += (-var26 * var26 * var16[var28] - 2.0F * var27 * var26 * var17[var28] - var34) * var23;
                              var16[var28] += var17[var28] * var23;
                           }

                           var28++;
                           if (var3 <= 0L) {
                              var25++;
                              break;
                           }
                        }

                        if (var3 <= 1L || var25 >= e.length) {
                           break;
                        }
                     } else {
                        var24 = a(var0.S, var9, var20) == 2 ? 1 : 0;
                        var25 = 0;
                        if (var25 >= e.length) {
                           break;
                        }
                     }
                  }
               }

               var20 += var23;

               while (var19 < var18.size()) {
                  Object var42 = var18;
                  if (var3 > 0L) {
                     var39 = ((KnifeDraw2.Inner_l)var18.get(var19)).V;
                     var50 = var20;
                     if (var3 < 0L) {
                        continue label139;
                     }

                     if (!(var39 <= var20)) {
                        break;
                     }

                     var42 = var18.get(var19++);
                  }

                  KnifeDraw2.Inner_l var33 = (KnifeDraw2.Inner_l)var42;
                  var17[e[var33.C][0] + var33.u] = var17[e[var33.C][0] + var33.u] + var33.a;
                  if (var3 < 0L) {
                     break;
                  }
               }

               if (var3 >= 1L) {
                  continue label142;
               }
               break;
            }

            A(var6, (short)var7, var0, var22, (short)var8, var14);
            var40 = Math.clamp((var2 - var22) / 0.14F, 0.0F, 1.0F);
            break;
         }

         float var30 = var40;
         var30 = var30 * var30 * (3.0F - 2.0F * var30);
         int var32 = 0;

         while (true) {
            short var52 = 31193;
            var10002 = 4269069006250311913L ^ var3;
            if (var32 < 23) {
               if (var3 < 0L) {
                  break;
               }

               float[] var43 = var11[var21];
               float var54 = var14[var32];
               short var10004 = 11301;
               long var10005 = 2766100001478038828L ^ var3;
               var43[var32] = var54 + (var32 < 20 ? var16[var32] * var30 : 0.0F);
               var32++;
               if (var3 >= 1L) {
                  continue;
               }
            }

            var21++;
            break;
         }

         if (var3 < 0L) {
            break;
         }
      }

      return var11;
   }

   private static void R(KnifeDraw2.Inner_s var0, List var1, float[][] var2, long var3, int var5, Matrix4f[] var6, Matrix4f[] var7, Matrix4f[] var8) {
      int var26 = 0;
      long var10001 = var3 ^ 140682177087175L;
      int var9 = (int)((var3 ^ 140682177087175L) >>> 32);
      int var10 = (int)((var3 ^ 140682177087175L) << 32 >>> 56);
      int var11 = (int)(var10001 << 40 >>> 40);
      long var12 = var3 ^ 10714964543823L;
      long var14 = var3 ^ 71070111015245L;
      int var19 = 0;

      while (var19 < var5) {
         float[] var20 = (float[])var2[var19].clone();
         int var21 = a(var1, var12, (float)var19 / 240.0F);
         if (var21 != 2) {
            label33: {
               int var25 = var21;
               if (var3 > 1L) {
                  if (var21 == 0) {
                     var26 = 0;
                     break label33;
                  }

                  var25 = 22397;
               }

               var26 = a(var25, 6100556175604067387L ^ var3);
            }

            float var16 = y(var1, var9, (byte)var10, (float)var19 / 240.0F, var11);
            int var17 = var26;
            K(var14, var20, var17, var16);
         }

         Matrix4f var33;
         label27: {
            short var10002 = 30316;
            long var10003 = 2726944621606374715L ^ var3;
            KnifeDraw2.Inner_a var22 = KnifeDraw2.Inner_a.of(var20, 0, 6);
            short var27 = 31938;
            long var29 = 6828602455312730000L ^ var3;
            short var30 = 4220;
            var10003 = 236707285355424573L ^ var3;
            KnifeDraw2.Inner_a var23 = KnifeDraw2.Inner_a.of(var20, 14, 6);
            var6[var19] = dev.purxiy.features.knife.KnifeSignature2.hand(var22, new Matrix4f());
            short var28 = 14990;
            long var31 = 4292021197612138964L ^ var3;
            Matrix4f var24 = dev.purxiy.features.knife.KnifeSignature2.away(var20[20], new Matrix4f()).mul(dev.purxiy.features.knife.KnifeSignature2.hand(var23, new Matrix4f()));
            var7[var19] = dev.purxiy.features.knife.KnifeSignature2.mirror(var24, new Matrix4f());
            int var32 = var21;
            if (var3 >= 0L) {
               if (var21 == 1) {
                  var33 = dev.purxiy.features.knife.KnifeSignature2.mirror(dev.purxiy.features.knife.KnifeSignature2.knife(var0.U, var23, 1.0F, var24, new Matrix4f()), new Matrix4f());
                  break label27;
               }

               var32 = var0.U;
            }

            var33 = dev.purxiy.features.knife.KnifeSignature2.knife(var32, var22, 1.0F, var6[var19], new Matrix4f());
         }

         var8[var19] = var33;
         var19++;
         if (var3 < 0L) {
            break;
         }
      }
   }

   private static void K(long var0, float[] var2, int var3, float var4) {
      float var5;
      float var6;
      float var10000;
      short var10001 = 16000;
      long var10002 = 5351800280631076030L ^ var0;
      var5 = var2[21] * var4;
      var10001 = 15850;
      var10002 = 8495477398752716775L ^ var0;
      var6 = var2[22] * var4;
      var10000 = var5;
      label17:
      if (var0 >= 0L) {
         if (var5 == 0.0F) {
            var10000 = var6;
            if (var0 <= 1L) {
               break label17;
            }

            if (var6 == 0.0F) {
               return;
            }
         }

         var10001 = 14393;
         var10002 = 1353769405162021412L ^ var0;
         var10000 = var2[9];
         short var19 = 30016;
         long var10003 = 2521169837740601160L ^ var0;
         var10000 += var2[10];
         short var20 = 21048;
         var10003 = 8494671580336326667L ^ var0;
         var10000 += var2[11];
      }

      double var7 = Math.toRadians((double)var10000);
      double var9 = var7 + Math.toRadians((double)V);
      double var11 = var9 + Math.toRadians((double)W);
      var2[var3] += var5 * (float)Math.sin(var9);
      var2[var3 + 1] = var2[var3 + 1] + var5 * (float)Math.cos(var9);
      var2[var3 + 4] = var2[var3 + 4] + var6 * (float)Math.sin(var11);
      var2[var3 + 3] = var2[var3 + 3] + var6 * 0.5F * (float)Math.cos(var11);
   }

   private static KnifeDraw2.Inner_y[] O(KnifeDraw2.Inner_s var0, int var1, short var2, List var3, float[][] var4, int var5, int var6) {
      ArrayList var9 = new ArrayList();
      int var10 = 0;

      while (var10 < var3.size()) {
         label21: {
            KnifeDraw2.Inner_m var11 = (KnifeDraw2.Inner_m)var3.get(var10);
            KnifeDraw2.Inner_m var10000 = var11;
            if (var6 >= 0) {
               if (var11.y != 2 && var2 > 0) {
                  break label21;
               }

               var10000 = (KnifeDraw2.Inner_m)var3.get(var10 - 1);
            }

            KnifeDraw2.Inner_m var12 = var10000;
            KnifeDraw2.Inner_m var13 = (KnifeDraw2.Inner_m)var3.get(var10 + 1);
            int var14 = Math.round(var11.F * 240.0F);
            int var15 = Math.min(var5 - 1, Math.round(var13.F * 240.0F));
            KnifeDraw2.Inner_y var16 = new KnifeDraw2.Inner_y(var12.y, var13.y, var14, var15, var11.G, var11.A, var11.T);
            var16.plan(var0, var4);
            var9.add(var16);
         }

         var10++;
         if (var1 < 0) {
            break;
         }
      }

      return (KnifeDraw2.Inner_y[])var9.toArray(new KnifeDraw2.Inner_y[0]);
   }

   private static float y(List var0, int var1, byte var2, float var3, int var4) {
      float var12 = 0.0F;
      float var7 = 1.0F;
      int var8 = 0;

      while (var8 < var0.size()) {
         label51: {
            int var10000 = ((KnifeDraw2.Inner_m)var0.get(var8)).y;
            if (var1 >= 0) {
               if (var10000 != 2) {
                  break label51;
               }

               var10000 = var8 + 1;
            }

            if (var10000 < var0.size() || var4 < 0) {
               label33: {
                  float var9 = ((KnifeDraw2.Inner_m)var0.get(var8)).F;
                  float var10 = ((KnifeDraw2.Inner_m)var0.get(var8 + 1)).F;
                  var12 = var3;
                  float var10001 = var9;
                  if (var4 > 0) {
                     if (var3 < var9) {
                        var12 = var9 - var3;
                        break label33;
                     }

                     var12 = var3;
                     if (var1 <= 0) {
                        break label33;
                     }

                     var10001 = var10;
                  }

                  var12 = var12 > var10001 ? var3 - var10 : 0.0F;
               }

               float var11 = var12;
               var7 = Math.min(var7, k(var11 / 0.12F));
            }
         }

         var8++;
         if (var1 <= 0) {
            break;
         }
      }

      return var7;
   }

   private static Matrix4f t(KnifeDraw2.Inner_s var0, long var1, float[][] var3, int var4, int var5) {
      long var10001 = var1 ^ 133588495603036L;
      int var6 = (int)((var1 ^ 133588495603036L) >>> 32);
      int var7 = (int)((var1 ^ 133588495603036L) << 32 >>> 56);
      int var8 = (int)(var10001 << 40 >>> 40);
      long var9 = var1 ^ 77168438293206L;
      float[] var14 = (float[])var3[var4].clone();
      int var18 = var5 == 0 ? 0 : a(31938, 6828608552545031179L ^ var1);
      float var11 = y(var0.S, var6, (byte)var7, (float)var4 / 240.0F, var8);
      int var12 = var18;
      K(var9, var14, var12, var11);
      if (var5 == 1) {
         KnifeDraw2.Inner_a var17 = KnifeDraw2.Inner_a.of(var14, a(31938, 6828608552545031179L ^ var1), a(4220, 236705654867884198L ^ var1));
         Matrix4f var16 = dev.purxiy.features.knife.KnifeSignature2.away(var14[a(14990, 4292022831341687375L ^ var1)], new Matrix4f())
            .mul(dev.purxiy.features.knife.KnifeSignature2.hand(var17, new Matrix4f()));
         return dev.purxiy.features.knife.KnifeSignature2.mirror(dev.purxiy.features.knife.KnifeSignature2.knife(var0.U, var17, 1.0F, var16, new Matrix4f()), new Matrix4f());
      } else {
         KnifeDraw2.Inner_a var15 = KnifeDraw2.Inner_a.of(var14, 0, a(4220, 236705654867884198L ^ var1));
         return dev.purxiy.features.knife.KnifeSignature2.knife(var0.U, var15, 1.0F, dev.purxiy.features.knife.KnifeSignature2.hand(var15, new Matrix4f()), new Matrix4f());
      }
   }

   private static void E(long var0, KnifeDraw2.Inner_s var2, List var3, float[][] var4, Matrix4f[] var5, KnifeDraw2.Inner_y[] var6, int var7, List var8) {
      long var10001 = var0 ^ 91808438349962L;
      int var9 = (int)((var0 ^ 91808438349962L) >>> 48);
      int var10 = (int)((var0 ^ 91808438349962L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      float var12 = dev.purxiy.features.knife.KnifeSignature2.length(var2.U);
      Vector3f var13 = new Vector3f();
      Vector3f var14 = new Vector3f();
      Vector3f var15 = new Vector3f();
      Vector3f var16 = new Vector3f();
      double var17 = 0.0;
      double var19 = t(var4[0], (short)var9, var10, var11);

      for (int var21 = 0; var21 < var7; var21++) {
         float var22 = (float)var21 / 240.0F;
         var5[var21].transformPosition(var13.set(0.0F, var12, 0.0F));
         var5[var21].transformPosition(var15.set(0.0F, var12 * 0.55F, 0.0F));
         if (var21 == 0) {
            var14.set(var13);
            var16.set(var15);
            if (var0 >= 1L) {
               continue;
            }
         }

         float var23 = Math.max(var13.distance(var14), var15.distance(var16) * 1.6F) * 240.0F;
         var14.set(var13);
         var16.set(var15);
         double var24 = t(var4[var21], (short)var9, var10, var11);
         double var26 = Math.abs(var24 - var19);
         var19 = var24;

         for (KnifeDraw2.Inner_y var31 : var6) {
            if (var21 > var31.M && var21 <= var31.O) {
               var26 = Math.abs(Math.toDegrees((double)var31.P)) / (double)(var31.O - var31.M);
            }
         }

         double var32 = var17;
         var17 += var26;
         if (Math.floor((var17 + 180.0) / 360.0) > Math.floor((var32 + 180.0) / 360.0) && var23 > 1.4F) {
            float var33 = Math.clamp(var23 / 6.5F, 0.25F, 1.0F);
            float var34 = 0.9F + 0.2F * Math.clamp(var23 / 9.0F, 0.0F, 1.0F);
            var8.add(new KnifeDraw2.Inner_i(var22, "swish", var33, var34));
         }
      }
   }

   private static double t(float[] var0, short var1, int var2, int var3) {
      long var4 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48;
      return (double)(var0[a(27889, 5985155592220753174L ^ var4)] + var0[a(30016, 2521034347581973693L ^ var4)] + var0[a(26516, 5599615942128612986L ^ var4)]);
   }

   static Vector3f axis(int var0) {
      return new Vector3f(var0 == 0 ? 1.0F : 0.0F, var0 == 1 ? 1.0F : 0.0F, var0 == 2 ? 1.0F : 0.0F);
   }

   static Matrix4f blend(Matrix4f var0, Matrix4f var1, float var2, Matrix4f var3) {
      Vector3f var4 = var0.getTranslation(new Vector3f());
      Vector3f var5 = var1.getTranslation(new Vector3f());
      Quaternionf var6 = var0.getNormalizedRotation(new Quaternionf());
      Quaternionf var7 = var1.getNormalizedRotation(new Quaternionf());
      return var3.translationRotate(var4.lerp(var5, var2), var6.slerp(var7, var2));
   }

   private static float N(Quaternionf var0, Quaternionf var1) {
      float var2 = (float)Math.sqrt((double)(Y(var0.x - var1.x) + Y(var0.y - var1.y) + Y(var0.z - var1.z) + Y(var0.w - var1.w)));
      float var3 = (float)Math.sqrt((double)(Y(var0.x + var1.x) + Y(var0.y + var1.y) + Y(var0.z + var1.z) + Y(var0.w + var1.w)));
      return (float)(4.0 * Math.asin((double)Math.min(1.0F, Math.min(var2, var3) / 2.0F)));
   }

   private static float Y(float var0) {
      return var0 * var0;
   }

   private static float k(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float o(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static String W(long var0, KnifeDraw2.z var2) {
      boolean var3 = false;
      String var7;
      if (!var2.O && !var2.V) {
         var7 = "";
      } else {
         var7 = var2.O ? a(-632937030 - -((char)-6074), -632937030 - -((char)-1688), (int)var0) : "";
         String var4 = var2.V ? a(-632937030 - -((char)-6002), 632805960 + (char)-20930, (int)var0) : "";
         String var5 = var7;
         int var6 = -632937030 - -((char)-5999);
         var7 = " |" + var5 + var4;
      }

      return var7;
   }

   static float[][] keys(KnifeDraw2.z var0, String var1, int var2) {
      long var3 = 125615362938050L;
      long var5 = var3 ^ 10676489354844L;
      long var7 = var3 ^ 124029013927105L;
      String var10000 = y[var0.w];
      String var10001 = var0.Q;
      String var10002 = var0.j;
      String var10003 = W(var7, var0);
      String var11 = var0.x;
      String var12 = var10003;
      String var13 = var10002;
      String var14 = var10001;
      String var15 = var10000;
      Iterator var9 = H("[" + var15 + " " + var14 + " " + var13 + var12 + "]\n" + var11, var5).iterator();
      if (var9.hasNext()) {
         KnifeDraw2.Inner_s var10 = (KnifeDraw2.Inner_s)var9.next();
         return var10.N[List.of(p).indexOf(var1)].keys(var2);
      } else {
         return new float[][]{new float[0], new float[0]};
      }
   }

   static float[] curve(KnifeDraw2.z var0, String var1, float var2) {
      long var3 = 65699263947418L;
      long var5 = var3 ^ 70686672865284L;
      long var7 = var3 ^ 62887297880729L;
      String var10000 = y[var0.w];
      String var10001 = var0.Q;
      String var10002 = var0.j;
      String var10003 = W(var7, var0);
      String var13 = var0.x;
      String var14 = var10003;
      String var15 = var10002;
      String var16 = var10001;
      String var17 = var10000;
      Iterator var9 = H("[" + var17 + " " + var16 + " " + var15 + var14 + "]\n" + var13, var5).iterator();
      if (var9.hasNext()) {
         KnifeDraw2.Inner_s var10 = (KnifeDraw2.Inner_s)var9.next();
         int var11 = List.of(p).indexOf(var1);
         float[] var12 = new float[I[var11]];
         var10.N[var11].eval(var2, var12, 0);
         return var12;
      } else {
         return new float[0];
      }
   }

   static String packaged() {
      long var0 = 43718544386472L;

      try {
         int var8 = -72219570 + -((char)-11238);
         int var10 = (int)var0;

         String var3;
         try (InputStream var2 = KnifeDraw2.class.getResourceAsStream("/assets/purxiy/knife/tricks.txt")) {
            if (var2 == null) {
               var8 = 72219570 + (char)-9183;
               var10 = -72219570 + -((char)-22417);
               int var12 = (int)var0;
               throw new IllegalStateException("The knife tricks are missing: assets/purxiy/knife/tricks.txt");
            }

            var3 = new String(var2.readAllBytes(), StandardCharsets.UTF_8);
         }

         return var3;
      } catch (IOException var7) {
         throw new IllegalStateException("The knife tricks could not be read", var7);
      }
   }

   public static void warmUp() {
   }
   static {
      long var13 = 50294399351060L;
      String[] var11 = new String[84];
      int var9 = 0;
      String var8 = "\u0088äA\u0004Ó\u0092®æ\u0004\u0098\u008cÇ%\u0004Øp\u0089h\bÝ«rG\u0007\u0002µ\f\u0011[?¢Õ\u001dPöFÝÙ*\u0010X}1\u0085½\u000e\u009e<?Á!P\u0014´\u007frk%\u008b¿\"\u0003q\u0086\u0094Ræ\u009cìqJl? \u0001Þ\u009f r\u007f\n¸\u000b\u0015º\u0016 ^5\u007fk\tÓ\\é\u0005Jø{%n\u0003\u0096sk\u0005|\u00adA 8\u0002//\u0006B\u0006z(=\u0018\u0006wAû«Ín\u0002Cü\u0015>û\u000eM\u0088CD$\u0083\u0093à\u0097\u0003Á(\u00adÃ\u0015~³W\u0005ËÐ¥¯µ\u0004â³m`\u0005é\u0012j\u009aÿ\u0004´\u008f>(\u0007,ï®M×ëÕ\u0004ø}·v;0óYÌn\u0088[\u0092ù\u0002s\u0018FSTåH\u0006\u0088»£«8à%p\u0005ò÷×ÌÀ\u0098¬\f6àÓ¯Å\u008e§fÓ\u001bG\u0006ÝPÁ\u0001£\u0095öC*\u0012§\u009c\u0002`1$\u007f\u000b³Õ_b\u00938æ>S¢ýÎ\"\u0099ß\u008e?e\u009b\u000f\u0012áð#HÁ:±¸\u0006zq×X\u0007\u0095mØ\u0081C\u0013l-\u000b\u0088&º\u008b~\u009a\u0019\u0013\u009cÊÍZ\u000eêm\u0017\u0000á½f\u0007\u0004\u0094 1·ðÆüSÆß\u0002Èw\u0084ö>»|óÓ\u00ad\u0004@Ëb=ø\u008aÆÕ\u008d.\u0092\u0007\u007f\u0095[ \u0095¼\u001d~\u0006)\u0013×\u0019ÀIü^Böü¹õ \u0084xWiPÙ\f\u0006\u008fºí¤tõ{%§ÚÍ´bî\u007fT\u0010ºoæuª\u0005\u001d¸\u008a\u0002]\u0005ià{Ê¬\u0005=J\u0095s³\u0004Ø\u001dï\u007f\u0003ªu7\u0006\u009dÈ Å©y\n\u0014ësÈìèigÏ2\u00041¶rÏ\b\u0013¿¦1\u0092\u0081Î¦\u00075\u0084°bÑOm\u0004G\u0095Á]A\u009c¦Ó}ÉÎ¯\u0003Gqë\u0019ï\u0086¸Xi\u0004öí7¢º\u001eA·SD¶È\u000b\u00adHm\"\u0090î\u0003½\u0005+Sÿl\u0083øðvÃKþ\u0086\u0006©\u009ceòk\u0084Á%÷þ\u00005\u0007¯±\u009f\u001a«`q%\fâÞé\u0094Æ\n§ è\u0084Ô\u009abî)X=71\u0015çâ\u0083õÃßî!w3³\u0089\u0005\u0007t \u001dwÇ>Áº«Â\nºWihYÛ\u001b\u0099´n÷\u008c®]\\T»çÆd®\u0005Cí?eU\u0007\u0098üEIG\u009aÃ\u0004\u0098yG6\u0003\b\u0081 )çj£ø;äÿã\u0081w\\\u0091\u009a¤È\u0016@\u0090\u0000¶Pq\u0088µC,\u009eHvýI\u0000\r§R£Fd¸\u008dª#\u0014\u0083\u0094J\u0093ýi\u000b\u0091\u0086»\u0082\u0018\u001f^³ï¨\u0015\u0083\u001f¼vQn,ÜU$Ë\u0016Ëmf\u0097\u0004\nÓyª\tÆXß[DÝ\u009e\u001eÃ\u0004\u009a+\u0005³\u0004\u008aq\u00016\u00043a^ü\u0004j\u0093|d\u0004þ\u0097Òã%^¯\u0094@Ýó#\u0001\u001a+/\u001aôÕ\u0001<ïA³Ì³h\u0095\u001bà¤\u008c\u0090çJñÛ\u0088\u0004(Ïÿ\u0002^D\u001f\u009d\nW\u0080²GUÈ\u0004ûsü\u0005(>û>ï\"âx\u0014tL.\u0086\u0087Alx^\u0004 Î\u0096¿\u0002M%<Þ)=\u009f%\u0087rÀ¬Ï×\u008fW\u00170]}(Ù\u0013\u009e3]\u0088cE!2H.Hm\u0017ë22PvJâÔ°a¾L\u008cÆj@=vB¢7E#uÎ`¨!\u008e>\u001b\u000f7¬|ã¦%\u0002Ò÷¨f ÇY\u0085_dÔ\u0005ð\u008cF²Ì\u008cÆ\u0087ÿr\u0005µEx½\u001f\u0003¾\u0017n\u0004#ôi\u008f\u0003\u0095QÎ\u0005eíúk\u009c\u001e\b\u0096Af\u0081\u0003´ä\u0010SÄ$|A~ËÙ+üõ\u009bÈ+\u0014÷4\u0081¿\u007f\r\bC?f\u008d\u001dl\u0011Q\nh\u0001ü\u0095\u001dCW\u0012\b\u009c\b°h?Þ\u0096ÊÂö\u0006\u0094|4\u0090äg\u0015\u000b{\u0099ÛËç\u009d\rV±P9\u001b÷Ü\u009f\tA\u008e7ë\u0003«\u0003\t\u0005@Ñ=)8\u0002+\u009d\u0005k,X\u0096\u0094\u0012\u0003=©\u0095|XÚGTç\u0092\u0016×.W'\u007fõ\u0002±\u001b\u0004¸}Ay2\u0093Ö2nï\u0002yÜ½Ný¦\u0002\u0011óÃxqÔ\u009eo¹kÈØVàRd32ünö¤/nî\u0090»$Û·ò\tnL|\u0011ù";
      int var10 = "\u0088äA\u0004Ó\u0092®æ\u0004\u0098\u008cÇ%\u0004Øp\u0089h\bÝ«rG\u0007\u0002µ\f\u0011[?¢Õ\u001dPöFÝÙ*\u0010X}1\u0085½\u000e\u009e<?Á!P\u0014´\u007frk%\u008b¿\"\u0003q\u0086\u0094Ræ\u009cìqJl? \u0001Þ\u009f r\u007f\n¸\u000b\u0015º\u0016 ^5\u007fk\tÓ\\é\u0005Jø{%n\u0003\u0096sk\u0005|\u00adA 8\u0002//\u0006B\u0006z(=\u0018\u0006wAû«Ín\u0002Cü\u0015>û\u000eM\u0088CD$\u0083\u0093à\u0097\u0003Á(\u00adÃ\u0015~³W\u0005ËÐ¥¯µ\u0004â³m`\u0005é\u0012j\u009aÿ\u0004´\u008f>(\u0007,ï®M×ëÕ\u0004ø}·v;0óYÌn\u0088[\u0092ù\u0002s\u0018FSTåH\u0006\u0088»£«8à%p\u0005ò÷×ÌÀ\u0098¬\f6àÓ¯Å\u008e§fÓ\u001bG\u0006ÝPÁ\u0001£\u0095öC*\u0012§\u009c\u0002`1$\u007f\u000b³Õ_b\u00938æ>S¢ýÎ\"\u0099ß\u008e?e\u009b\u000f\u0012áð#HÁ:±¸\u0006zq×X\u0007\u0095mØ\u0081C\u0013l-\u000b\u0088&º\u008b~\u009a\u0019\u0013\u009cÊÍZ\u000eêm\u0017\u0000á½f\u0007\u0004\u0094 1·ðÆüSÆß\u0002Èw\u0084ö>»|óÓ\u00ad\u0004@Ëb=ø\u008aÆÕ\u008d.\u0092\u0007\u007f\u0095[ \u0095¼\u001d~\u0006)\u0013×\u0019ÀIü^Böü¹õ \u0084xWiPÙ\f\u0006\u008fºí¤tõ{%§ÚÍ´bî\u007fT\u0010ºoæuª\u0005\u001d¸\u008a\u0002]\u0005ià{Ê¬\u0005=J\u0095s³\u0004Ø\u001dï\u007f\u0003ªu7\u0006\u009dÈ Å©y\n\u0014ësÈìèigÏ2\u00041¶rÏ\b\u0013¿¦1\u0092\u0081Î¦\u00075\u0084°bÑOm\u0004G\u0095Á]A\u009c¦Ó}ÉÎ¯\u0003Gqë\u0019ï\u0086¸Xi\u0004öí7¢º\u001eA·SD¶È\u000b\u00adHm\"\u0090î\u0003½\u0005+Sÿl\u0083øðvÃKþ\u0086\u0006©\u009ceòk\u0084Á%÷þ\u00005\u0007¯±\u009f\u001a«`q%\fâÞé\u0094Æ\n§ è\u0084Ô\u009abî)X=71\u0015çâ\u0083õÃßî!w3³\u0089\u0005\u0007t \u001dwÇ>Áº«Â\nºWihYÛ\u001b\u0099´n÷\u008c®]\\T»çÆd®\u0005Cí?eU\u0007\u0098üEIG\u009aÃ\u0004\u0098yG6\u0003\b\u0081 )çj£ø;äÿã\u0081w\\\u0091\u009a¤È\u0016@\u0090\u0000¶Pq\u0088µC,\u009eHvýI\u0000\r§R£Fd¸\u008dª#\u0014\u0083\u0094J\u0093ýi\u000b\u0091\u0086»\u0082\u0018\u001f^³ï¨\u0015\u0083\u001f¼vQn,ÜU$Ë\u0016Ëmf\u0097\u0004\nÓyª\tÆXß[DÝ\u009e\u001eÃ\u0004\u009a+\u0005³\u0004\u008aq\u00016\u00043a^ü\u0004j\u0093|d\u0004þ\u0097Òã%^¯\u0094@Ýó#\u0001\u001a+/\u001aôÕ\u0001<ïA³Ì³h\u0095\u001bà¤\u008c\u0090çJñÛ\u0088\u0004(Ïÿ\u0002^D\u001f\u009d\nW\u0080²GUÈ\u0004ûsü\u0005(>û>ï\"âx\u0014tL.\u0086\u0087Alx^\u0004 Î\u0096¿\u0002M%<Þ)=\u009f%\u0087rÀ¬Ï×\u008fW\u00170]}(Ù\u0013\u009e3]\u0088cE!2H.Hm\u0017ë22PvJâÔ°a¾L\u008cÆj@=vB¢7E#uÎ`¨!\u008e>\u001b\u000f7¬|ã¦%\u0002Ò÷¨f ÇY\u0085_dÔ\u0005ð\u008cF²Ì\u008cÆ\u0087ÿr\u0005µEx½\u001f\u0003¾\u0017n\u0004#ôi\u008f\u0003\u0095QÎ\u0005eíúk\u009c\u001e\b\u0096Af\u0081\u0003´ä\u0010SÄ$|A~ËÙ+üõ\u009bÈ+\u0014÷4\u0081¿\u007f\r\bC?f\u008d\u001dl\u0011Q\nh\u0001ü\u0095\u001dCW\u0012\b\u009c\b°h?Þ\u0096ÊÂö\u0006\u0094|4\u0090äg\u0015\u000b{\u0099ÛËç\u009d\rV±P9\u001b÷Ü\u009f\tA\u008e7ë\u0003«\u0003\t\u0005@Ñ=)8\u0002+\u009d\u0005k,X\u0096\u0094\u0012\u0003=©\u0095|XÚGTç\u0092\u0016×.W'\u007fõ\u0002±\u001b\u0004¸}Ay2\u0093Ö2nï\u0002yÜ½Ný¦\u0002\u0011óÃxqÔ\u009eo¹kÈØVàRd32ünö¤/nî\u0090»$Û·ò\tnL|\u0011ù"
         .length();
      char var7 = 3;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var70;
            label65: {
               char[] var41 = var10000.toCharArray();
               int var10003 = var41.length;
               int var12 = 0;
               var70 = var41;
               int _vf_len_1 = var10003;
               char[] var83;
               int var10004;
               if (var10003 <= 1) {
                  var83 = var41;
                  var10004 = var12;
               } else {
                  var70 = var41;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var83 = var41;
                  var10004 = var12;
               }

               while (true) {
                  var83[var10004] = (char)(var83[var10004] ^ switch (var12 % 7) {
                     case 0 -> 123;
                     case 1 -> 109;
                     case 2 -> 50;
                     case 3 -> 82;
                     case 4 -> 102;
                     case 5 -> 116;
                     default -> 117;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var83 = var70;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var83 = var70;
                     var10004 = var12;
                  }
               }
            }

            String var90 = new String(var70).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var90;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     d = new String[84];
                     long[] var4 = new long[42];
                     int var1 = 0;
                     String var2 = "\u000eÌ\t´ÃuÃq\u008f·)[9$Ò\u0085\u001f\u000ebOËØÕ¾-\u0017\u009fS\r¶\u008bÒ\u0097êW*¯µ\u009d\u000bfâ©R[1ÉÒZìÿ6¢N8}\u0010×½Ë\f¶\u008d,HË\u009cVÛÖÙë\u0017j\u001e\u009fbËÿ\u000b\rÙ^¥\u0092÷·Äæ©»¦\u0010\u0015\u0088z\u009f5à6kæ_®\u001c\bîr²i\u000f\u008c\u009afIoÛË·]7\u0091ÍÖE\u0092\u008e¢!\u009c ]<\u0097~\u0005\u0007«¤\u000fµEby®N\u0007Bî:ÀC\nØ)\u0099\\\u0092ÆD\u008a*\u0087×þ\u0090D\u0018¢ùE\u0081e^\u008b\t\u0097¶\u0089\u009a-,%w: \u0087¹\u001cÌ\bð7\u0001Ô\u008d\u0004ÊwÀT\rÙïÊ\u0004À\n\u0089'fh\u00867æ=¶·#À\tTQ,ÍÑ\r§\u0081åj.\u0080¹|\u009fì\u008c¯¿R¬éáJèÌËT©ÐÃ\bq\u0083¡Ã\u0014ÔØ±\u0019\u008dïÅ{\u0094v\u001e¶y\u008e\u009f4X¢Ö¸\u0083¢XtÄS\u0004µU.U\u00100Tñ\u0016\u000bªÖ\u0087\u00012Ö\u008aª+\u008e¢ñõÇÐnió\u0002\u008bÉ\f\u0088\u0099\r";
                     int var3 = "\u000eÌ\t´ÃuÃq\u008f·)[9$Ò\u0085\u001f\u000ebOËØÕ¾-\u0017\u009fS\r¶\u008bÒ\u0097êW*¯µ\u009d\u000bfâ©R[1ÉÒZìÿ6¢N8}\u0010×½Ë\f¶\u008d,HË\u009cVÛÖÙë\u0017j\u001e\u009fbËÿ\u000b\rÙ^¥\u0092÷·Äæ©»¦\u0010\u0015\u0088z\u009f5à6kæ_®\u001c\bîr²i\u000f\u008c\u009afIoÛË·]7\u0091ÍÖE\u0092\u008e¢!\u009c ]<\u0097~\u0005\u0007«¤\u000fµEby®N\u0007Bî:ÀC\nØ)\u0099\\\u0092ÆD\u008a*\u0087×þ\u0090D\u0018¢ùE\u0081e^\u008b\t\u0097¶\u0089\u009a-,%w: \u0087¹\u001cÌ\bð7\u0001Ô\u008d\u0004ÊwÀT\rÙïÊ\u0004À\n\u0089'fh\u00867æ=¶·#À\tTQ,ÍÑ\r§\u0081åj.\u0080¹|\u009fì\u008c¯¿R¬éáJèÌËT©ÐÃ\bq\u0083¡Ã\u0014ÔØ±\u0019\u008dïÅ{\u0094v\u001e¶y\u008e\u009f4X¢Ö¸\u0083¢XtÄS\u0004µU.U\u00100Tñ\u0016\u000bªÖ\u0087\u00012Ö\u008aª+\u008e¢ñõÇÐnió\u0002\u008bÉ\f\u0088\u0099\r"
                        .length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var48 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var48, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var48 = var1++;
                        long var76 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var91 = -1;

                        while (true) {
                           long var114 = var76 ^ var13;
                           switch (var91) {
                              case 0:
                                 var19[var48] = var114;
                                 if (var0 >= var3) {
                                    j = var4;
                                    l = new Integer[42];
                                    short var20 = 15741;
                                    s = 23;
                                    short var21 = 19524;
                                    L = 240;
                                    short var22 = 15288;
                                    k = 14;
                                    short var23 = 21304;
                                    w = 4;
                                    short var24 = 14547;
                                    q = 7;
                                    short var25 = 15288;
                                    C = 14;
                                    short var26 = 6847;
                                    g = 6;
                                    short var27 = 15288;
                                    i = 14;
                                    short var28 = 28949;
                                    D = 2;
                                    short var29 = 10242;
                                    O = 22;
                                    short var30 = 7949;
                                    Z = 24;
                                    short var31 = 14000;
                                    x = 21;
                                    short var32 = 705;
                                    R = 20;
                                    short var33 = 25635;
                                    B = 15;
                                    short var34 = 13954;
                                    r = 25;
                                    M = new KnifeDraw2.Inner_a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
                                    String[] var35 = new String[5];
                                    int var93 = 332262450 + (char)-25885;
                                    int var115 = 332262450 + (char)-8077;
                                    int var127 = (int)var13;
                                    var35[0] = "karambit";
                                    int var94 = 332262450 + (char)-25810;
                                    int var116 = 332262450 + (char)-8493;
                                    var127 = (int)var13;
                                    var35[1] = "butterfly";
                                    int var95 = 332262450 + (char)-25877;
                                    int var117 = -332262450 + -((char)-16515);
                                    var127 = (int)var13;
                                    var35[2] = "m9";
                                    int var96 = 332262450 + (char)-25788;
                                    int var118 = -332262450 + -((char)-20612);
                                    var127 = (int)var13;
                                    var35[3] = "tactical";
                                    int var97 = 332262450 + (char)-25836;
                                    int var119 = 332262450 + (char)-19178;
                                    var127 = (int)var13;
                                    var35[4] = "crystal";
                                    y = var35;
                                    int var36 = 332262450 + (char)-25826;
                                    var48 = 332262450 + (char)-17708;
                                    int var78 = (int)var13;
                                    var48 = 332262450 + (char)-25831;
                                    int var79 = 332262450 + (char)-8853;
                                    int var98 = (int)var13;
                                    int var80 = 332262450 + (char)-25835;
                                    int var99 = -332262450 + -((char)-3393);
                                    int var120 = (int)var13;
                                    int var100 = 332262450 + (char)-25791;
                                    int var121 = -332262450 + -((char)-4729);
                                    var127 = (int)var13;
                                    n = List.of("draw", "inspect", "walk", "fidget");
                                    String[] var37 = new String[5];
                                    int var101 = 332262450 + (char)-25809;
                                    int var122 = -332262450 + -((char)-25705);
                                    var127 = (int)var13;
                                    var37[0] = "hand";
                                    int var102 = 332262450 + (char)-25816;
                                    int var123 = 332262450 + (char)-15039;
                                    var127 = (int)var13;
                                    var37[1] = "knife";
                                    int var103 = 332262450 + (char)-25780;
                                    int var124 = 332262450 + (char)-10800;
                                    var127 = (int)var13;
                                    var37[2] = "handles";
                                    int var104 = 332262450 + (char)-25790;
                                    int var125 = 332262450 + (char)-17979;
                                    var127 = (int)var13;
                                    var37[3] = "spin";
                                    int var105 = 332262450 + (char)-25888;
                                    int var126 = 332262450 + (char)-17064;
                                    var127 = (int)var13;
                                    var37[4] = "off";
                                    p = var37;
                                    I = new int[]{6, 6, 2, 2, 7};
                                    String[][] var38 = new String[3][];
                                    String[] var106 = new String[]{"x", "y", "z", null, null, null};
                                    int var138 = 332262450 + (char)-25797;
                                    var106[3] = "twist";
                                    var138 = 332262450 + (char)-25806;
                                    var106[4] = "cock";
                                    var138 = 332262450 + (char)-25801;
                                    var106[5] = "flex";
                                    var38[0] = var106;
                                    String[] var107 = new String[]{"x", "y", "z", null, null, null, null, null};
                                    var138 = 332262450 + (char)-25785;
                                    var107[3] = "pitch";
                                    var138 = 332262450 + (char)-25890;
                                    var107[4] = "yaw";
                                    var138 = 332262450 + (char)-25887;
                                    var107[5] = "roll";
                                    var107[6] = "a";
                                    var107[7] = "b";
                                    var38[1] = var107;
                                    String[] var108 = new String[]{"x", "y", "z", null, null, null};
                                    var138 = 332262450 + (char)-25818;
                                    var108[3] = "twist";
                                    var138 = 332262450 + (char)-25839;
                                    var108[4] = "cock";
                                    var138 = 332262450 + (char)-25825;
                                    var108[5] = "flex";
                                    var38[2] = var108;
                                    Y = var38;
                                    String[][] var39 = new String[5][];
                                    String[] var109 = new String[]{"x", "y", "z", null, null, null};
                                    var138 = 332262450 + (char)-25818;
                                    var109[3] = "twist";
                                    var138 = 332262450 + (char)-25839;
                                    var109[4] = "cock";
                                    var138 = 332262450 + (char)-25825;
                                    var109[5] = "flex";
                                    var39[0] = var109;
                                    String[] var110 = new String[]{"x", "y", "z", null, null, null};
                                    var138 = 332262450 + (char)-25842;
                                    var110[3] = "pitch";
                                    var138 = 332262450 + (char)-25882;
                                    var110[4] = "yaw";
                                    var138 = 332262450 + (char)-25805;
                                    var110[5] = "roll";
                                    var39[1] = var110;
                                    var39[2] = new String[]{"a", "b"};
                                    String[] var111 = new String[2];
                                    var138 = 332262450 + (char)-25840;
                                    var111[0] = "drive";
                                    var138 = 332262450 + (char)-25880;
                                    var111[1] = "wobble";
                                    var39[3] = var111;
                                    String[] var112 = new String[]{"x", "y", "z", null, null, null, null};
                                    var138 = 332262450 + (char)-25818;
                                    var112[3] = "twist";
                                    var138 = 332262450 + (char)-25839;
                                    var112[4] = "cock";
                                    var138 = 332262450 + (char)-25825;
                                    var112[5] = "flex";
                                    var138 = 332262450 + (char)-25817;
                                    var112[6] = "in";
                                    var39[4] = var112;
                                    b = var39;
                                    e = new int[][]{{0, 6}, {6, 14}, {14, 20}};
                                    V = 90.0F;
                                    W = 0.0F;
                                    G = 0.22F;
                                    load(packaged());
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var48] = var114;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "ù*$É·Ð\u0080þ\u001a\u0010nÔWBg\u0001";
                                 var3 = "ù*$É·Ð\u0080þ\u001a\u0010nÔWBg\u0001".length();
                                 var0 = 0;
                           }

                           int var50 = var0;
                           var0 += 8;
                           var5 = var2.substring(var50, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var48 = var1++;
                           var76 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var91 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var90;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "¤\\Ë5&qG\u0096¡®íHÏ/I\u0080>\bd\u0094t/ë`e02ï×ªælQ\t[¦ân F{9<<=d'â5s£y)ÀV.\u001e\u00856k²-â\f\u0093@þ\"\u0001ñoÅuÇÍò\"\u00176Ó9ò\u0096\u00187k\u009aÉ2Å½½Ì\u0005Eà|©\u0086\u0088â¡åCð·e×\u00047äS[";
                  var10 = "¤\\Ë5&qG\u0096¡®íHÏ/I\u0080>\bd\u0094t/ë`e02ï×ªælQ\t[¦ân F{9<<=d'â5s£y)ÀV.\u001e\u00856k²-â\f\u0093@þ\"\u0001ñoÅuÇÍò\"\u00176Ó9ò\u0096\u00187k\u009aÉ2Å½½Ì\u0005Eà|©\u0086\u0088â¡åCð·e×\u00047äS["
                     .length();
                  var7 = ':';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 15942) & 65535;
      if (d[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 147;
            case 1 -> 51;
            case 2 -> 129;
            case 3 -> 46;
            case 4 -> 185;
            case 5 -> 251;
            case 6 -> 222;
            case 7 -> 207;
            case 8 -> 110;
            case 9 -> 14;
            case 10 -> 8;
            case 11 -> 254;
            case 12 -> 89;
            case 13 -> 200;
            case 14 -> 155;
            case 15 -> 22;
            case 16 -> 118;
            case 17 -> 229;
            case 18 -> 11;
            case 19 -> 136;
            case 20 -> 224;
            case 21 -> 120;
            case 22 -> 194;
            case 23 -> 220;
            case 24 -> 238;
            case 25 -> 64;
            case 26 -> 92;
            case 27 -> 26;
            case 28 -> 161;
            case 29 -> 175;
            case 30 -> 177;
            case 31 -> 105;
            case 32 -> 255;
            case 33 -> 236;
            case 34 -> 138;
            case 35 -> 248;
            case 36 -> 201;
            case 37 -> 226;
            case 38 -> 72;
            case 39 -> 55;
            case 40 -> 66;
            case 41 -> 171;
            case 42 -> 61;
            case 43 -> 102;
            case 44 -> 71;
            case 45 -> 168;
            case 46 -> 57;
            case 47 -> 41;
            case 48 -> 208;
            case 49 -> 13;
            case 50 -> 119;
            case 51 -> 90;
            case 52 -> 193;
            case 53 -> 156;
            case 54 -> 74;
            case 55 -> 52;
            case 56 -> 9;
            case 57 -> 106;
            case 58 -> 184;
            case 59 -> 234;
            case 60 -> 148;
            case 61 -> 49;
            case 62 -> 0;
            case 63 -> 174;
            case 64 -> 206;
            case 65 -> 225;
            case 66 -> 45;
            case 67 -> 160;
            case 68 -> 62;
            case 69 -> 32;
            case 70 -> 37;
            case 71 -> 230;
            case 72 -> 4;
            case 73 -> 12;
            case 74 -> 25;
            case 75 -> 197;
            case 76 -> 172;
            case 77 -> 20;
            case 78 -> 149;
            case 79 -> 70;
            case 80 -> 36;
            case 81 -> 97;
            case 82 -> 187;
            case 83 -> 131;
            case 84 -> 76;
            case 85 -> 53;
            case 86 -> 181;
            case 87 -> 40;
            case 88 -> 84;
            case 89 -> 112;
            case 90 -> 241;
            case 91 -> 165;
            case 92 -> 133;
            case 93 -> 219;
            case 94 -> 29;
            case 95 -> 1;
            case 96 -> 240;
            case 97 -> 243;
            case 98 -> 96;
            case 99 -> 6;
            case 100 -> 31;
            case 101 -> 18;
            case 102 -> 178;
            case 103 -> 59;
            case 104 -> 42;
            case 105 -> 54;
            case 106 -> 186;
            case 107 -> 195;
            case 108 -> 28;
            case 109 -> 75;
            case 110 -> 33;
            case 111 -> 253;
            case 112 -> 130;
            case 113 -> 205;
            case 114 -> 252;
            case 115 -> 199;
            case 116 -> 212;
            case 117 -> 137;
            case 118 -> 27;
            case 119 -> 5;
            case 120 -> 216;
            case 121 -> 88;
            case 122 -> 196;
            case 123 -> 68;
            case 124 -> 249;
            case 125 -> 10;
            case 126 -> 142;
            case 127 -> 210;
            case 128 -> 152;
            case 129 -> 117;
            case 130 -> 7;
            case 131 -> 39;
            case 132 -> 91;
            case 133 -> 15;
            case 134 -> 23;
            case 135 -> 80;
            case 136 -> 99;
            case 137 -> 170;
            case 138 -> 145;
            case 139 -> 109;
            case 140 -> 141;
            case 141 -> 113;
            case 142 -> 73;
            case 143 -> 140;
            case 144 -> 98;
            case 145 -> 111;
            case 146 -> 44;
            case 147 -> 48;
            case 148 -> 192;
            case 149 -> 221;
            case 150 -> 100;
            case 151 -> 228;
            case 152 -> 95;
            case 153 -> 223;
            case 154 -> 232;
            case 155 -> 153;
            case 156 -> 166;
            case 157 -> 150;
            case 158 -> 227;
            case 159 -> 135;
            case 160 -> 198;
            case 161 -> 103;
            case 162 -> 246;
            case 163 -> 164;
            case 164 -> 114;
            case 165 -> 134;
            case 166 -> 237;
            case 167 -> 235;
            case 168 -> 124;
            case 169 -> 86;
            case 170 -> 180;
            case 171 -> 125;
            case 172 -> 179;
            case 173 -> 239;
            case 174 -> 214;
            case 175 -> 242;
            case 176 -> 24;
            case 177 -> 143;
            case 178 -> 128;
            case 179 -> 115;
            case 180 -> 132;
            case 181 -> 43;
            case 182 -> 67;
            case 183 -> 69;
            case 184 -> 108;
            case 185 -> 209;
            case 186 -> 87;
            case 187 -> 169;
            case 188 -> 116;
            case 189 -> 50;
            case 190 -> 247;
            case 191 -> 176;
            case 192 -> 85;
            case 193 -> 47;
            case 194 -> 21;
            case 195 -> 101;
            case 196 -> 82;
            case 197 -> 244;
            case 198 -> 218;
            case 199 -> 204;
            case 200 -> 38;
            case 201 -> 65;
            case 202 -> 158;
            case 203 -> 17;
            case 204 -> 146;
            case 205 -> 81;
            case 206 -> 79;
            case 207 -> 123;
            case 208 -> 126;
            case 209 -> 215;
            case 210 -> 233;
            case 211 -> 122;
            case 212 -> 157;
            case 213 -> 173;
            case 214 -> 245;
            case 215 -> 104;
            case 216 -> 189;
            case 217 -> 202;
            case 218 -> 19;
            case 219 -> 83;
            case 220 -> 217;
            case 221 -> 94;
            case 222 -> 35;
            case 223 -> 63;
            case 224 -> 58;
            case 225 -> 154;
            case 226 -> 188;
            case 227 -> 139;
            case 228 -> 182;
            case 229 -> 16;
            case 230 -> 211;
            case 231 -> 60;
            case 232 -> 162;
            case 233 -> 250;
            case 234 -> 163;
            case 235 -> 144;
            case 236 -> 127;
            case 237 -> 231;
            case 238 -> 2;
            case 239 -> 121;
            case 240 -> 30;
            case 241 -> 183;
            case 242 -> 159;
            case 243 -> 56;
            case 244 -> 213;
            case 245 -> 151;
            case 246 -> 77;
            case 247 -> 167;
            case 248 -> 34;
            case 249 -> 78;
            case 250 -> 203;
            case 251 -> 191;
            case 252 -> 190;
            case 253 -> 107;
            case 254 -> 3;
            default -> 93;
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

         d[var3] = new String(var4).intern();
      }

      return d[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3087;
      if (l[var3] == null) {
         l[var3] = (int)(j[var3] ^ var1);
      }

      return l[var3];
   }

   public static record Inner_a(float M, float o, float X, float d, float q, float r, float v, float K, float p, float T, float F, float c, float L, float S) {
      static KnifeDraw2.Inner_a of(float[] var0, int var1, int var2) {
         return new KnifeDraw2.Inner_a(
            var0[var1],
            var0[var1 + 1],
            var0[var1 + 2],
            var0[var1 + 3],
            var0[var1 + 4],
            var0[var1 + 5],
            var0[var2],
            var0[var2 + 1],
            var0[var2 + 2],
            var0[var2 + 3],
            var0[var2 + 4],
            var0[var2 + 5],
            var0[var2 + 6],
            var0[var2 + 7]
         );
      }

      public float hx() {
         return this.M;
      }

      public float hy() {
         return this.o;
      }

      public float hz() {
         return this.X;
      }

      public float twist() {
         return this.d;
      }

      public float cock() {
         return this.q;
      }

      public float flex() {
         return this.r;
      }

      public float kx() {
         return this.v;
      }

      public float ky() {
         return this.K;
      }

      public float kz() {
         return this.p;
      }

      public float pitch() {
         return this.T;
      }

      public float yaw() {
         return this.F;
      }

      public float roll() {
         return this.c;
      }

      public float handleA() {
         return this.L;
      }

      public float handleB() {
         return this.S;
      }
   }

   public static final class Inner_d {
      public final float T;
      private final KnifeDraw2.Inner_x c;
      private final KnifeDraw2.Inner_x N;
      private final KnifeDraw2.Inner_x k;
      private final float Y;
      private final float z;
      private final float Z;
      private final float P;
      private final float G;
      private final float D;

      public static KnifeDraw2.Inner_d of(KnifeDraw2.z var0, float var1, KnifeDraw2.Inner_d var2, float var3, KnifeDraw2.z var4, float var5) {
         float var6 = 0.008333334F;
         KnifeDraw2.Inner_w var7 = var0.at(var1, new KnifeDraw2.Inner_w());
         KnifeDraw2.Inner_w var8 = var0.at(var1 - var6, new KnifeDraw2.Inner_w());
         if (var2 != null) {
            var2.apply(var7, var3);
            var2.apply(var8, var3 - var6);
         }

         return new KnifeDraw2.Inner_d(var7, var8, var4.at(var5, new KnifeDraw2.Inner_w()), var4.at(var5 + var6, new KnifeDraw2.Inner_w()), var6);
      }

      private Inner_d(KnifeDraw2.Inner_w var1, KnifeDraw2.Inner_w var2, KnifeDraw2.Inner_w var3, KnifeDraw2.Inner_w var4, float var5) {
         this.c = new KnifeDraw2.Inner_x(var1.N, var2.N, var3.N, var4.N, var5);
         this.N = new KnifeDraw2.Inner_x(W(var1), W(var2), W(var3), W(var4), var5);
         this.k = new KnifeDraw2.Inner_x(var1.G, var2.G, var3.G, var4.G, var5);
         this.Y = var1.t - var3.t;
         this.z = (var1.t - var2.t - (var4.t - var3.t)) / var5;
         this.Z = var1.c - KnifeDraw2.Inner_w.nearest(var1.c, var3.c);
         this.P = (var1.c - var2.c - (var4.c - var3.c)) / var5;
         this.G = var1.S - KnifeDraw2.Inner_w.nearest(var1.S, var3.S);
         this.D = (var1.S - var2.S - (var4.S - var3.S)) / var5;
         float var6 = this.c.B + this.N.B * 0.5F + (this.c.N + this.N.N * 0.5F) * 0.06F;
         this.T = Math.clamp(0.1F + var6 * 0.45F, 0.12F, 0.24F);
      }

      public KnifeDraw2.Inner_w apply(KnifeDraw2.Inner_w var1, float var2) {
         var2 = Math.max(0.0F, var2);
         if (var2 >= this.T) {
            return var1;
         } else {
            Matrix4f var3 = W(var1);
            this.c.apply(var1.N, var2, this.T);
            this.N.apply(var3, var2, this.T);
            var1.r.set(var1.N).mul(var3);
            this.k.apply(var1.G, var2, this.T);
            var1.t = Math.clamp(var1.t + dev.purxiy.features.knife.KnifeDraw2.decay(this.Y, this.z, this.T, var2), 0.0F, 1.0F);
            var1.c = var1.c + dev.purxiy.features.knife.KnifeDraw2.decay(this.Z, this.P, this.T, var2);
            var1.S = var1.S + dev.purxiy.features.knife.KnifeDraw2.decay(this.G, this.D, this.T, var2);
            return var1;
         }
      }

      private static Matrix4f W(KnifeDraw2.Inner_w var0) {
         return new Matrix4f(var0.N).invertAffine().mul(var0.r);
      }
   }

   public static record Inner_i(float e, String N, float C, float n) {
      public float time() {
         return this.e;
      }

      public String sound() {
         return this.N;
      }

      public float volume() {
         return this.C;
      }

      public float pitch() {
         return this.n;
      }
   }

   private static record Inner_l(float V, int C, int u, float a) {
      public float time() {
         return this.V;
      }

      public int part() {
         return this.C;
      }

      public int channel() {
         return this.u;
      }

      public float amount() {
         return this.a;
      }
   }

   private static record Inner_m(float F, int y, float G, int A, float T) {
      public float time() {
         return this.F;
      }

      public int who() {
         return this.y;
      }

      public float turns() {
         return this.G;
      }

      public int axis() {
         return this.A;
      }

      public float gravity() {
         return this.T;
      }
   }

   private static final class Inner_r {
      final int Y;
      final List<float[]> o = new ArrayList<>();
      float[] p;
      float[][] G;
      float[][] H;
      private static final String[] a;
      private static final String[] b;

      Inner_r(int var1) {
         this.Y = var1;
      }

      void add(String[] var1, KnifeDraw2.Inner_s var2, int var3) {
         long var4 = 40319496749570L;
         if (var1.length != this.Y + 1) {
            int var8 = -1656200520 + -12929;
            int var9 = -1656200520 - -4242;
            var9 = -1656200520 + -12931;
            throw var2.error("A key of this track needs a time and " + this.Y + " values on line " + var3);
         } else {
            float[] var6 = new float[var1.length];

            for (int var7 = 0; var7 < var1.length; var7++) {
               var6[var7] = Float.parseFloat(var1[var7]);
            }

            if (!this.o.isEmpty() && var6[0] <= this.o.getLast()[0]) {
               int var10002 = -1656200520 + -12930;
               int var10003 = 1656200520 - 7295;
               int var10004 = (int)var4;
               throw var2.error("Knife keys must move forward in time on line " + var3);
            } else {
               this.o.add(var6);
               this.p = null;
            }
         }
      }

      float end() {
         return this.o.isEmpty() ? 0.0F : this.o.getLast()[0];
      }

      float[] still() {
         long var1 = 47651863240951L;
         long var3 = var1 ^ 57378352536777L;
         if (this.o.size() < 2) {
            return null;
         } else {
            int var5 = 0;
            int var6 = this.o.size() - 1;

            while (var5 + 1 < this.o.size() && q(this.o.get(var5 + 1), var3, this.o.getFirst())) {
               var5++;
            }

            while (var6 > 0 && q(this.o.get(var6 - 1), var3, this.o.getLast())) {
               var6--;
            }

            return new float[]{this.o.get(var5)[0], this.o.get(var6)[0]};
         }
      }

      private static boolean q(float[] var0, long var1, float[] var3) {
         int var4 = 1;

         int var10000;
         while (true) {
            if (var4 < var0.length) {
               float var5;
               var10000 = (var5 = Math.abs(var0[var4] - var3[var4]) - 1.0E-4F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
               if (var1 < 0L) {
                  break;
               }

               if (var1 <= 0L) {
                  return var10000 != 0;
               }

               if (var10000 > 0) {
                  return false;
               }

               var4++;
               if (var1 >= 1L) {
                  continue;
               }
            }

            var10000 = 1;
            break;
         }

         return var10000 != 0;
      }
      private void h(long var1) {
         long var10001 = var1 ^ 101280759505367L;
         int var3 = (int)((var1 ^ 101280759505367L) >>> 32);
         int var4 = (int)((var1 ^ 101280759505367L) << 32 >>> 48);
         int var5 = (int)(var10001 << 48 >>> 48);
         int var6 = this.o.size();
         this.p = new float[var6];
         this.G = new float[this.Y][var6];
         this.H = new float[this.Y][var6];
         int var7 = 0;

         float[] var10000;
         while (true) {
            if (var7 < var6) {
               var10000 = this.p;
               if (var1 < 1L) {
                  break;
               }

               int var9 = var7;
               float[] var10002 = this.o.get(var7);
               int var10003 = 0;

               label34:
               while (true) {
                  var10000[var9] = var10002[var10003];
                  int var8 = 0;

                  while (true) {
                     if (var8 >= this.Y) {
                        break label34;
                     }

                     var10000 = this.G[var8];
                     var9 = var7;
                     var10002 = this.o.get(var7);
                     var10003 = var8 + 1;
                     if (var1 < 1L) {
                        break;
                     }

                     var10000[var7] = var10002[var10003];
                     var8++;
                     if (var1 <= 1L) {
                        break label34;
                     }
                  }
               }

               var7++;
               if (var1 > 0L) {
                  continue;
               }

               var7 = 0;
            } else {
               var7 = 0;
            }

            if (var7 >= this.Y) {
               return;
            }

            var10000 = this.p;
            break;
         }

         while (true) {
            S(var10000, var3, this.G[var7], this.H[var7], var4, var5);
            if (var1 < 0L || ++var7 >= this.Y) {
               return;
            }

            var10000 = this.p;
         }
      }

      void eval(float var1, float[] var2, int var3) {
         long var4 = 85133808404701L;
         long var6 = var4 ^ 119804545114532L;
         int var8 = this.o.size();
         if (var8 == 0) {
            for (int var22 = 0; var22 < this.Y; var22++) {
               var2[var3 + var22] = 0.0F;
            }
         } else {
            if (this.p == null) {
               this.h(var6);
            }

            if (var8 != 1 && !(var1 <= this.p[0]) && !(var1 >= this.p[var8 - 1])) {
               int var21 = 0;

               while (var21 < var8 - 2 && var1 > this.p[var21 + 1]) {
                  var21++;
               }

               float var23 = this.p[var21 + 1] - this.p[var21];
               float var11 = (var1 - this.p[var21]) / var23;
               float var12 = var11 * var11;
               float var13 = var12 * var11;
               float var14 = 2.0F * var13 - 3.0F * var12 + 1.0F;
               float var15 = var13 - 2.0F * var12 + var11;
               float var16 = -2.0F * var13 + 3.0F * var12;
               float var17 = var13 - var12;

               for (int var18 = 0; var18 < this.Y; var18++) {
                  float[] var19 = this.G[var18];
                  float[] var20 = this.H[var18];
                  var2[var3 + var18] = var14 * var19[var21] + var15 * var23 * var20[var21] + var16 * var19[var21 + 1] + var17 * var23 * var20[var21 + 1];
               }
            } else {
               int var9 = var8 != 1 && !(var1 <= this.p[0]) ? var8 - 1 : 0;

               for (int var10 = 0; var10 < this.Y; var10++) {
                  var2[var3 + var10] = this.G[var10][var9];
               }
            }
         }
      }

      float[][] keys(int var1) {
         long var2 = 20564214564455L;
         long var4 = var2 ^ 56247219285790L;
         if (this.p == null && !this.o.isEmpty()) {
            this.h(var4);
         }

         return this.o.isEmpty() ? new float[][]{new float[0], new float[0]} : new float[][]{this.p, this.G[var1]};
      }

      private static void S(float[] var0, int var1, float[] var2, float[] var3, int var4, int var5) {
         long var6 = (long)var1 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48;
         int var8 = var0.length;
         int var9 = 1;

         float[] var10000;
         int var10001;
         while (true) {
            if (var9 < var8 - 1) {
               var10000 = var0;
               var10001 = var9;
               if (var4 <= 0) {
                  break;
               }

               label28: {
                  float var10 = var0[var9] - var0[var9 - 1];
                  float var11 = var0[var9 + 1] - var0[var9];
                  float var12 = (var2[var9] - var2[var9 - 1]) / var10;
                  float var13 = (var2[var9 + 1] - var2[var9]) / var11;
                  float var16 = var12 * var13;
                  if (var1 >= 0) {
                     if (var16 <= 0.0F) {
                        var3[var9] = 0.0F;
                        if (var1 >= 0) {
                           break label28;
                        }
                     }

                     var16 = 2.0F * var11 + var10;
                  }

                  float var14 = var16;
                  float var15 = var11 + 2.0F * var10;
                  var3[var9] = (var14 + var15) / (var14 / var12 + var15 / var13);
               }

               var9++;
               if (var4 > 0) {
                  continue;
               }
            }

            if (var8 <= 0) {
               return;
            }

            var10000 = var3;
            var10001 = 0;
            break;
         }

         var10000[var10001] = var3[var8 - 1] = 0.0F;
      }
      static {
         _vf_static: {
         String[] var5 = new String[3];
         int var3 = 0;
         String var2 = "´÷Jí;µÌ2{FqVÙ<\u0094\u0091×?Ñ)À¢\u009e';!ú² []\u0018FJ\u0010¦Á-\u008aÛÄì´ö¦YëOY\u0094\u009b³\u001a\u000b\nxú\tUH¡\u000f\u0093±x\u008dÕp.8\u001f«æ\u0092|*\u0097êÜ\u0082Ò1\u0007\u0010³lí\u000b\u0088\u0004+¯Wa\u001aîïÀ\u001aÛ";
         int var4 = "´÷Jí;µÌ2{FqVÙ<\u0094\u0091×?Ñ)À¢\u009e';!ú² []\u0018FJ\u0010¦Á-\u008aÛÄì´ö¦YëOY\u0094\u009b³\u001a\u000b\nxú\tUH¡\u000f\u0093±x\u008dÕp.8\u001f«æ\u0092|*\u0097êÜ\u0082Ò1\u0007\u0010³lí\u000b\u0088\u0004+¯Wa\u001aîïÀ\u001aÛ"
            .length();
         char var1 = '%';
         int var0 = -1;

         while (true) {
            char[] var16;
            label38: {
               char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
               int var10003 = var10001.length;
               int var6 = 0;
               var16 = var10001;
               int var10 = var10003;
               char[] var23;
               int var10004;
               if (var10003 <= 1) {
                  var23 = var10001;
                  var10004 = var6;
               } else {
                  var16 = var10001;
                  var10 = var10003;
                  if (var10003 <= var6) {
                     break label38;
                  }

                  var23 = var10001;
                  var10004 = var6;
               }

               while (true) {
                  var23[var10004] = (char)(var23[var10004] ^ switch (var6 % 7) {
                     case 0 -> 38;
                     case 1 -> 43;
                     case 2 -> 26;
                     case 3 -> 55;
                     case 4 -> 78;
                     case 5 -> 7;
                     default -> 91;
                  });
                  var6++;
                  if (var10 == 0) {
                     var10004 = var10;
                     var23 = var16;
                  } else {
                     if (var10 <= var6) {
                        break;
                     }

                     var23 = var16;
                     var10004 = var6;
                  }
               }
            }

            String var30 = new String(var16).intern();
            byte var14 = -1;
            var5[var3++] = var30;
            if ((var0 += var1) >= var4) {
               a = var5;
               b = new String[3];
               break _vf_static;
            }

            var1 = var2.charAt(var0);
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ 12853) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 247;
               case 1 -> 207;
               case 2 -> 48;
               case 3 -> 125;
               case 4 -> 180;
               case 5 -> 94;
               case 6 -> 226;
               case 7 -> 10;
               case 8 -> 75;
               case 9 -> 169;
               case 10 -> 204;
               case 11 -> 158;
               case 12 -> 65;
               case 13 -> 178;
               case 14 -> 177;
               case 15 -> 98;
               case 16 -> 109;
               case 17 -> 128;
               case 18 -> 60;
               case 19 -> 164;
               case 20 -> 35;
               case 21 -> 17;
               case 22 -> 142;
               case 23 -> 203;
               case 24 -> 199;
               case 25 -> 25;
               case 26 -> 200;
               case 27 -> 186;
               case 28 -> 57;
               case 29 -> 6;
               case 30 -> 55;
               case 31 -> 82;
               case 32 -> 63;
               case 33 -> 74;
               case 34 -> 20;
               case 35 -> 161;
               case 36 -> 152;
               case 37 -> 137;
               case 38 -> 122;
               case 39 -> 245;
               case 40 -> 90;
               case 41 -> 96;
               case 42 -> 184;
               case 43 -> 44;
               case 44 -> 224;
               case 45 -> 49;
               case 46 -> 80;
               case 47 -> 171;
               case 48 -> 76;
               case 49 -> 8;
               case 50 -> 108;
               case 51 -> 46;
               case 52 -> 40;
               case 53 -> 54;
               case 54 -> 165;
               case 55 -> 255;
               case 56 -> 3;
               case 57 -> 225;
               case 58 -> 248;
               case 59 -> 227;
               case 60 -> 151;
               case 61 -> 37;
               case 62 -> 66;
               case 63 -> 157;
               case 64 -> 213;
               case 65 -> 83;
               case 66 -> 61;
               case 67 -> 67;
               case 68 -> 32;
               case 69 -> 141;
               case 70 -> 230;
               case 71 -> 148;
               case 72 -> 105;
               case 73 -> 212;
               case 74 -> 167;
               case 75 -> 71;
               case 76 -> 92;
               case 77 -> 28;
               case 78 -> 214;
               case 79 -> 50;
               case 80 -> 2;
               case 81 -> 51;
               case 82 -> 182;
               case 83 -> 85;
               case 84 -> 124;
               case 85 -> 21;
               case 86 -> 0;
               case 87 -> 251;
               case 88 -> 146;
               case 89 -> 23;
               case 90 -> 194;
               case 91 -> 22;
               case 92 -> 140;
               case 93 -> 160;
               case 94 -> 143;
               case 95 -> 78;
               case 96 -> 14;
               case 97 -> 97;
               case 98 -> 15;
               case 99 -> 81;
               case 100 -> 93;
               case 101 -> 115;
               case 102 -> 145;
               case 103 -> 45;
               case 104 -> 9;
               case 105 -> 12;
               case 106 -> 168;
               case 107 -> 27;
               case 108 -> 7;
               case 109 -> 136;
               case 110 -> 99;
               case 111 -> 107;
               case 112 -> 58;
               case 113 -> 242;
               case 114 -> 249;
               case 115 -> 42;
               case 116 -> 189;
               case 117 -> 166;
               case 118 -> 206;
               case 119 -> 210;
               case 120 -> 70;
               case 121 -> 154;
               case 122 -> 221;
               case 123 -> 240;
               case 124 -> 159;
               case 125 -> 73;
               case 126 -> 34;
               case 127 -> 132;
               case 128 -> 102;
               case 129 -> 30;
               case 130 -> 119;
               case 131 -> 246;
               case 132 -> 252;
               case 133 -> 135;
               case 134 -> 110;
               case 135 -> 100;
               case 136 -> 4;
               case 137 -> 181;
               case 138 -> 163;
               case 139 -> 91;
               case 140 -> 130;
               case 141 -> 79;
               case 142 -> 29;
               case 143 -> 11;
               case 144 -> 195;
               case 145 -> 112;
               case 146 -> 117;
               case 147 -> 173;
               case 148 -> 183;
               case 149 -> 116;
               case 150 -> 26;
               case 151 -> 185;
               case 152 -> 62;
               case 153 -> 232;
               case 154 -> 87;
               case 155 -> 176;
               case 156 -> 216;
               case 157 -> 147;
               case 158 -> 238;
               case 159 -> 253;
               case 160 -> 72;
               case 161 -> 86;
               case 162 -> 193;
               case 163 -> 211;
               case 164 -> 215;
               case 165 -> 101;
               case 166 -> 111;
               case 167 -> 131;
               case 168 -> 196;
               case 169 -> 222;
               case 170 -> 84;
               case 171 -> 192;
               case 172 -> 228;
               case 173 -> 149;
               case 174 -> 121;
               case 175 -> 5;
               case 176 -> 89;
               case 177 -> 198;
               case 178 -> 38;
               case 179 -> 59;
               case 180 -> 188;
               case 181 -> 47;
               case 182 -> 69;
               case 183 -> 43;
               case 184 -> 114;
               case 185 -> 155;
               case 186 -> 113;
               case 187 -> 202;
               case 188 -> 223;
               case 189 -> 53;
               case 190 -> 139;
               case 191 -> 31;
               case 192 -> 244;
               case 193 -> 162;
               case 194 -> 239;
               case 195 -> 106;
               case 196 -> 156;
               case 197 -> 236;
               case 198 -> 170;
               case 199 -> 104;
               case 200 -> 217;
               case 201 -> 56;
               case 202 -> 1;
               case 203 -> 201;
               case 204 -> 235;
               case 205 -> 64;
               case 206 -> 41;
               case 207 -> 77;
               case 208 -> 36;
               case 209 -> 39;
               case 210 -> 219;
               case 211 -> 191;
               case 212 -> 144;
               case 213 -> 233;
               case 214 -> 19;
               case 215 -> 250;
               case 216 -> 127;
               case 217 -> 218;
               case 218 -> 220;
               case 219 -> 175;
               case 220 -> 237;
               case 221 -> 88;
               case 222 -> 129;
               case 223 -> 120;
               case 224 -> 13;
               case 225 -> 229;
               case 226 -> 174;
               case 227 -> 138;
               case 228 -> 197;
               case 229 -> 118;
               case 230 -> 190;
               case 231 -> 16;
               case 232 -> 150;
               case 233 -> 209;
               case 234 -> 172;
               case 235 -> 126;
               case 236 -> 241;
               case 237 -> 231;
               case 238 -> 208;
               case 239 -> 24;
               case 240 -> 153;
               case 241 -> 103;
               case 242 -> 95;
               case 243 -> 179;
               case 244 -> 123;
               case 245 -> 133;
               case 246 -> 205;
               case 247 -> 234;
               case 248 -> 187;
               case 249 -> 134;
               case 250 -> 68;
               case 251 -> 243;
               case 252 -> 254;
               case 253 -> 18;
               case 254 -> 52;
               default -> 33;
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
   }

   private static final class Inner_s {
      final String D;
      final String v;
      final String P;
      final int U;
      final boolean i;
      final boolean X;
      final boolean J;
      final KnifeDraw2.Inner_r[] N;
      final List<KnifeDraw2.Inner_m> F;
      final List<KnifeDraw2.Inner_i> t;
      final List<KnifeDraw2.Inner_l> L;
      List<KnifeDraw2.Inner_m> S = List.of();
      final float[] M;
      final StringBuilder z;
      private static final String[] a;
      private static final String[] b;

      Inner_s(String var1) {
         super();
         long var2;
         label46: {
            var2 = 51209426901566L;
            this.S = List.of();
            this.D = var1;
            int var10001 = 531882060 - (char)-16416;
            int var10002 = 531882060 - (char)-17208;
            int var10003 = (int)var2;
            String[] var4 = var1.split("\\|");
            String var10000 = var4[0].trim();
            var10001 = 531882060 - (char)-16415;
            var10002 = -531882060 - -((char)-23200);
            var10003 = (int)var2;
            String[] var5 = var10000.split("\\s+");
            String var6 = var5[0].toLowerCase(Locale.ROOT);
            var10002 = 531882060 - (char)-16417;
            var10003 = -531882060 - -((char)-27427);
            int var10004 = (int)var2;
            this.U = var6.equals("all") ? -1 : List.of(dev.purxiy.features.knife.KnifeDraw2.y).indexOf(var6);
            if (this.U < 0) {
               var10001 = 531882060 - (char)-16404;
               var10002 = -531882060 - -((char)-16254);
               var10003 = (int)var2;
               if (!var6.equals("all")) {
                  break label46;
               }
            }

            if (var5.length >= 2) {
               this.v = var5[1].toLowerCase(Locale.ROOT);
               if (!dev.purxiy.features.knife.KnifeDraw2.n.contains(this.v)) {
                  var10003 = 531882060 - (char)-16414;
                  var10004 = -531882060 - -((char)-26616);
                  int var32 = (int)var2;
                  throw new IllegalArgumentException("A trick is a draw, an inspect, a walk or a fidget: [" + var1 + "]");
               }

               if (this.U < 0) {
                  var10001 = 531882060 - (char)-16412;
                  var10002 = 531882060 - (char)-26288;
                  var10003 = (int)var2;
                  if (this.v.equals("draw")) {
                     var10003 = 531882060 - (char)-16413;
                     var10004 = -531882060 - -((char)-26102);
                     throw new IllegalArgumentException("Every knife has a draw of its own: [" + var1 + "]");
                  }
               }

               this.P = var5.length > 2
                  ? String.join(" ", List.of(var5).subList(2, var5.length))
                  : this.v.substring(0, 1).toUpperCase(Locale.ROOT) + this.v.substring(1);
               String var7 = var4.length > 1 ? var4[1].toLowerCase(Locale.ROOT) : "";
               var10002 = 531882060 - (char)-16419;
               var10003 = 531882060 - (char)-31797;
               var10004 = (int)var2;
               this.i = var7.contains("twohand");
               var10002 = 531882060 - (char)-16407;
               var10003 = -531882060 - -32599;
               var10004 = (int)var2;
               this.X = var7.contains("slash");
               this.J = false;
               this.N = new KnifeDraw2.Inner_r[dev.purxiy.features.knife.KnifeDraw2.p.length];

               for (int var8 = 0; var8 < dev.purxiy.features.knife.KnifeDraw2.p.length; var8++) {
                  this.N[var8] = new KnifeDraw2.Inner_r(dev.purxiy.features.knife.KnifeDraw2.I[var8]);
               }

               this.F = new ArrayList<>();
               this.t = new ArrayList<>();
               this.L = new ArrayList<>();
               this.M = new float[]{4.2F, 0.62F, 7.0F, 0.45F, 4.2F, 0.62F};
               this.z = new StringBuilder();
               return;
            }
         }

         int var26 = 531882060 - (char)-16418;
         int var31 = -531882060 - -((char)-12868);
         int var33 = (int)var2;
         throw new IllegalArgumentException("Unknown knife trick: [" + var1 + "]");
      }

      private Inner_s(KnifeDraw2.Inner_s var1, int var2) {
         super();
         this.D = var1.D;
         this.v = var1.v;
         this.P = var1.P;
         this.U = var2;
         this.i = var1.i;
         this.X = var1.X;
         this.J = true;
         this.N = var1.N;
         this.F = var1.F;
         this.t = var1.t;
         this.L = var1.L;
         this.M = var1.M;
         this.z = var1.z;
      }

      KnifeDraw2.Inner_s forKnife(int var1) {
         return new KnifeDraw2.Inner_s(this, var1);
      }

      float duration() {
         float var1 = 0.0F;

         for (KnifeDraw2.Inner_r var5 : this.N) {
            var1 = Math.max(var1, var5.end());
         }

         for (KnifeDraw2.Inner_m var9 : this.F) {
            var1 = Math.max(var1, var9.F);
         }

         for (KnifeDraw2.Inner_i var10 : this.t) {
            var1 = Math.max(var1, var10.e);
         }

         for (KnifeDraw2.Inner_l var11 : this.L) {
            var1 = Math.max(var1, var11.V);
         }

         return var1;
      }

      IllegalArgumentException error(String var1) {
         long var2 = 13427576034188L;
         int var10004 = 1508222490 + (char)-15431;
         return new IllegalArgumentException(var1 + " in [" + this.D + "]");
      }
      static {
         _vf_static: {
         String[] var5 = new String[11];
         int var3 = 0;
         String var2 = "½[¶^1ö\u0002ÃC4¶[V7\u008bç\u0084\u0007î\u0097Mî¨¢¨¡÷}\u009e\u0019(\u008f¾sM\u001f\u0004^êËé\u0003\u0007\u00ad\u00954W3~Ï\u000b\u0087W\u0088éÏ¦Òñj?¨%\u008bJ\u0098\u001a)åætX×\u000f\u0010®QâyGsJ$\u0001\u0012!Á`kK©XA§ÎPo¥\u0003SgÂ\u0002AÚ\u0007\u007fËówÊÄi\u0016Mù´\r¨Tàd¸O\u0087{ðüô¥\u0084\u0014è\u0096\"£\u0005\u0012\u0083\u0081ë\u009f";
         int var4 = "½[¶^1ö\u0002ÃC4¶[V7\u008bç\u0084\u0007î\u0097Mî¨¢¨¡÷}\u009e\u0019(\u008f¾sM\u001f\u0004^êËé\u0003\u0007\u00ad\u00954W3~Ï\u000b\u0087W\u0088éÏ¦Òñj?¨%\u008bJ\u0098\u001a)åætX×\u000f\u0010®QâyGsJ$\u0001\u0012!Á`kK©XA§ÎPo¥\u0003SgÂ\u0002AÚ\u0007\u007fËówÊÄi\u0016Mù´\r¨Tàd¸O\u0087{ðüô¥\u0084\u0014è\u0096\"£\u0005\u0012\u0083\u0081ë\u009f"
            .length();
         char var1 = '$';
         int var8 = -1;

         label52:
         while (true) {
            String var10000 = var2.substring(++var8, var8 + var1);
            int var10001 = -1;

            while (true) {
               char[] var20;
               label47: {
                  char[] var11 = var10000.toCharArray();
                  int var10003 = var11.length;
                  int var6 = 0;
                  var20 = var11;
                  int _vf_len_2 = var10003;
                  char[] var28;
                  int var10004;
                  if (var10003 <= 1) {
                     var28 = var11;
                     var10004 = var6;
                  } else {
                     var20 = var11;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label47;
                     }

                     var28 = var11;
                     var10004 = var6;
                  }

                  while (true) {
                     var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                        case 0 -> 31;
                        case 1 -> 39;
                        case 2 -> 106;
                        case 3 -> 27;
                        case 4 -> 26;
                        case 5 -> 66;
                        default -> 90;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var28 = var20;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var28 = var20;
                        var10004 = var6;
                     }
                  }
               }

               String var35 = new String(var20).intern();
               switch (var10001) {
                  case 0:
                     var5[var3++] = var35;
                     if ((var8 += var1) >= var4) {
                        a = var5;
                        b = new String[11];
                        break _vf_static;
                     }

                     var1 = var2.charAt(var8);
                     break;
                  default:
                     var5[var3++] = var35;
                     if ((var8 += var1) < var4) {
                        var1 = var2.charAt(var8);
                        continue label52;
                     }

                     var2 = "\u009b\u009cÛ\u0005\u0018\u008fö\u009c¬";
                     var4 = "\u009b\u009cÛ\u0005\u0018\u008fö\u009c¬".length();
                     var1 = 3;
                     var8 = -1;
               }

               var10000 = var2.substring(++var8, var8 + var1);
               var10001 = 0;
            }
         }
      
         }
      }

      private static String a(int var0, int var1, int var2) {
         int var3 = (var0 ^ var2 ^ 14935) & 65535;
         if (b[var3] == null) {
            char[] var4 = a[var3].toCharArray();

            short var5 = switch (var4[0] & 0xFF) {
               case 0 -> 114;
               case 1 -> 206;
               case 2 -> 228;
               case 3 -> 90;
               case 4 -> 133;
               case 5 -> 38;
               case 6 -> 7;
               case 7 -> 193;
               case 8 -> 234;
               case 9 -> 33;
               case 10 -> 115;
               case 11 -> 185;
               case 12 -> 82;
               case 13 -> 77;
               case 14 -> 6;
               case 15 -> 14;
               case 16 -> 93;
               case 17 -> 170;
               case 18 -> 117;
               case 19 -> 19;
               case 20 -> 120;
               case 21 -> 154;
               case 22 -> 237;
               case 23 -> 247;
               case 24 -> 230;
               case 25 -> 236;
               case 26 -> 148;
               case 27 -> 177;
               case 28 -> 5;
               case 29 -> 200;
               case 30 -> 124;
               case 31 -> 134;
               case 32 -> 224;
               case 33 -> 54;
               case 34 -> 229;
               case 35 -> 158;
               case 36 -> 0;
               case 37 -> 217;
               case 38 -> 246;
               case 39 -> 162;
               case 40 -> 96;
               case 41 -> 197;
               case 42 -> 34;
               case 43 -> 175;
               case 44 -> 123;
               case 45 -> 72;
               case 46 -> 203;
               case 47 -> 239;
               case 48 -> 89;
               case 49 -> 161;
               case 50 -> 1;
               case 51 -> 145;
               case 52 -> 227;
               case 53 -> 79;
               case 54 -> 169;
               case 55 -> 255;
               case 56 -> 103;
               case 57 -> 23;
               case 58 -> 41;
               case 59 -> 8;
               case 60 -> 139;
               case 61 -> 46;
               case 62 -> 187;
               case 63 -> 78;
               case 64 -> 10;
               case 65 -> 157;
               case 66 -> 131;
               case 67 -> 251;
               case 68 -> 47;
               case 69 -> 28;
               case 70 -> 42;
               case 71 -> 132;
               case 72 -> 121;
               case 73 -> 13;
               case 74 -> 69;
               case 75 -> 44;
               case 76 -> 130;
               case 77 -> 165;
               case 78 -> 30;
               case 79 -> 245;
               case 80 -> 102;
               case 81 -> 86;
               case 82 -> 71;
               case 83 -> 70;
               case 84 -> 179;
               case 85 -> 95;
               case 86 -> 40;
               case 87 -> 4;
               case 88 -> 136;
               case 89 -> 85;
               case 90 -> 190;
               case 91 -> 63;
               case 92 -> 155;
               case 93 -> 188;
               case 94 -> 184;
               case 95 -> 137;
               case 96 -> 171;
               case 97 -> 122;
               case 98 -> 226;
               case 99 -> 118;
               case 100 -> 135;
               case 101 -> 186;
               case 102 -> 138;
               case 103 -> 168;
               case 104 -> 104;
               case 105 -> 126;
               case 106 -> 198;
               case 107 -> 180;
               case 108 -> 111;
               case 109 -> 225;
               case 110 -> 45;
               case 111 -> 58;
               case 112 -> 213;
               case 113 -> 207;
               case 114 -> 166;
               case 115 -> 156;
               case 116 -> 173;
               case 117 -> 57;
               case 118 -> 73;
               case 119 -> 116;
               case 120 -> 2;
               case 121 -> 64;
               case 122 -> 146;
               case 123 -> 21;
               case 124 -> 189;
               case 125 -> 210;
               case 126 -> 223;
               case 127 -> 53;
               case 128 -> 9;
               case 129 -> 83;
               case 130 -> 199;
               case 131 -> 243;
               case 132 -> 35;
               case 133 -> 183;
               case 134 -> 66;
               case 135 -> 208;
               case 136 -> 20;
               case 137 -> 60;
               case 138 -> 141;
               case 139 -> 248;
               case 140 -> 143;
               case 141 -> 231;
               case 142 -> 61;
               case 143 -> 216;
               case 144 -> 232;
               case 145 -> 80;
               case 146 -> 202;
               case 147 -> 240;
               case 148 -> 68;
               case 149 -> 205;
               case 150 -> 92;
               case 151 -> 209;
               case 152 -> 178;
               case 153 -> 128;
               case 154 -> 242;
               case 155 -> 233;
               case 156 -> 195;
               case 157 -> 222;
               case 158 -> 212;
               case 159 -> 25;
               case 160 -> 181;
               case 161 -> 241;
               case 162 -> 153;
               case 163 -> 167;
               case 164 -> 176;
               case 165 -> 56;
               case 166 -> 88;
               case 167 -> 98;
               case 168 -> 74;
               case 169 -> 125;
               case 170 -> 52;
               case 171 -> 163;
               case 172 -> 254;
               case 173 -> 100;
               case 174 -> 3;
               case 175 -> 221;
               case 176 -> 39;
               case 177 -> 43;
               case 178 -> 26;
               case 179 -> 215;
               case 180 -> 253;
               case 181 -> 191;
               case 182 -> 84;
               case 183 -> 15;
               case 184 -> 67;
               case 185 -> 12;
               case 186 -> 108;
               case 187 -> 94;
               case 188 -> 112;
               case 189 -> 127;
               case 190 -> 101;
               case 191 -> 75;
               case 192 -> 214;
               case 193 -> 49;
               case 194 -> 59;
               case 195 -> 151;
               case 196 -> 48;
               case 197 -> 106;
               case 198 -> 219;
               case 199 -> 204;
               case 200 -> 87;
               case 201 -> 97;
               case 202 -> 105;
               case 203 -> 244;
               case 204 -> 99;
               case 205 -> 91;
               case 206 -> 55;
               case 207 -> 27;
               case 208 -> 24;
               case 209 -> 159;
               case 210 -> 32;
               case 211 -> 109;
               case 212 -> 62;
               case 213 -> 11;
               case 214 -> 152;
               case 215 -> 249;
               case 216 -> 144;
               case 217 -> 81;
               case 218 -> 36;
               case 219 -> 76;
               case 220 -> 51;
               case 221 -> 160;
               case 222 -> 129;
               case 223 -> 150;
               case 224 -> 164;
               case 225 -> 140;
               case 226 -> 194;
               case 227 -> 149;
               case 228 -> 220;
               case 229 -> 17;
               case 230 -> 211;
               case 231 -> 142;
               case 232 -> 192;
               case 233 -> 201;
               case 234 -> 235;
               case 235 -> 119;
               case 236 -> 252;
               case 237 -> 172;
               case 238 -> 31;
               case 239 -> 16;
               case 240 -> 107;
               case 241 -> 37;
               case 242 -> 113;
               case 243 -> 18;
               case 244 -> 29;
               case 245 -> 110;
               case 246 -> 250;
               case 247 -> 22;
               case 248 -> 50;
               case 249 -> 238;
               case 250 -> 218;
               case 251 -> 196;
               case 252 -> 174;
               case 253 -> 147;
               case 254 -> 65;
               default -> 182;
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
   }

   public static final class Inner_w {
      public final Matrix4f N = new Matrix4f();
      public final Matrix4f G = new Matrix4f();
      public final Matrix4f r = new Matrix4f();
      public float t;
      public float c;
      public float S;
      public int U;

      public KnifeDraw2.Inner_w set(KnifeDraw2.Inner_w var1) {
         this.N.set(var1.N);
         this.G.set(var1.G);
         this.r.set(var1.r);
         this.t = var1.t;
         this.c = var1.c;
         this.S = var1.S;
         this.U = var1.U;
         return this;
      }

      public KnifeDraw2.Inner_w rest(int var1) {
         dev.purxiy.features.knife.KnifeSignature2.hand(dev.purxiy.features.knife.KnifeDraw2.M, this.N);
         dev.purxiy.features.knife.KnifeSignature2.mirror(
            dev.purxiy.features.knife.KnifeSignature2.away(0.0F, new Matrix4f()).mul(dev.purxiy.features.knife.KnifeSignature2.hand(dev.purxiy.features.knife.KnifeDraw2.M, new Matrix4f())), this.G
         );
         dev.purxiy.features.knife.KnifeSignature2.knife(var1, dev.purxiy.features.knife.KnifeDraw2.M, 1.0F, this.N, this.r);
         this.t = this.c = this.S = 0.0F;
         this.U = 0;
         return this;
      }

      public KnifeDraw2.Inner_w toward(KnifeDraw2.Inner_w var1, float var2, KnifeDraw2.Inner_w var3) {
         dev.purxiy.features.knife.KnifeDraw2.blend(this.N, var1.N, var2, var3.N);
         dev.purxiy.features.knife.KnifeDraw2.blend(this.G, var1.G, var2, var3.G);
         dev.purxiy.features.knife.KnifeDraw2.blend(this.r, var1.r, var2, var3.r);
         var3.t = this.t + (var1.t - this.t) * var2;
         var3.c = this.c + (nearest(this.c, var1.c) - this.c) * var2;
         var3.S = this.S + (nearest(this.S, var1.S) - this.S) * var2;
         var3.U = var2 < 1.0F ? this.U : var1.U;
         return var3;
      }

      public boolean resting(KnifeDraw2.Inner_w var1, float var2, float var3) {
         long var4 = 33086831935733L;
         long var6 = var4 ^ 113167646319714L;
         return X(this.N, var6, var1.N, var2, var3)
            && X(this.r, var6, var1.r, var2, var3)
            && this.t <= 1.0E-4F
            && Math.abs(Math.IEEEremainder((double)(this.c - var1.c), 360.0)) <= (double)var3
            && Math.abs(Math.IEEEremainder((double)(this.S - var1.S), 360.0)) <= (double)var3;
      }

      static float nearest(float var0, float var1) {
         return var1 + 360.0F * (float)Math.round((var0 - var1) / 360.0F);
      }

      private static boolean X(Matrix4f var0, long var1, Matrix4f var3, float var4, float var5) {
         Vector3f var7 = var0.getTranslation(new Vector3f());
         Vector3f var8 = var3.getTranslation(new Vector3f());
         boolean var6 = false;
         Quaternionf var9 = var0.getNormalizedRotation(new Quaternionf());
         Quaternionf var10 = var3.getNormalizedRotation(new Quaternionf());
         float var10000 = var7.distance(var8);
         if (!var6) {
            if (!(var10000 <= var4)) {
               return false;
            }

            var10000 = dev.purxiy.features.knife.KnifeDraw2.N(var9, var10);
         }

         double var12;
         int var11 = (var12 = Math.toDegrees((double)var10000) - (double)var5) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
         if (var6) {
            return var11 != 0;
         } else {
            return (var11 <= 0 );
         }
      }
   }

   private static final class Inner_x {
      final Vector3f Q;
      final Vector3f h;
      final float B;
      final float p;
      final float N;
      final float I;

      Inner_x(Matrix4f var1, Matrix4f var2, Matrix4f var3, Matrix4f var4, float var5) {
         super();

         long var6 = 46549471523921L;
         long var8 = var6 ^ 86598442622181L;

         this.Q = new Vector3f();
         this.h = new Vector3f(1.0F, 0.0F, 0.0F);
         Vector3f var10 = var1.getTranslation(new Vector3f());
         Vector3f var11 = var3.getTranslation(new Vector3f());
         Vector3f var12 = new Vector3f(var10).sub(var11);
         Vector3f var13 = new Vector3f(var10)
            .sub(var2.getTranslation(new Vector3f()))
            .sub(new Vector3f(var4.getTranslation(new Vector3f())).sub(var11))
            .div(var5);
         this.B = var12.length();
         if (this.B > 1.0E-6F) {
            this.Q.set(var12).div(this.B);
         }

         this.p = this.B > 1.0E-6F ? var13.dot(this.Q) : 0.0F;
         Quaternionf var14 = var1.getNormalizedRotation(new Quaternionf());
         Quaternionf var15 = var3.getNormalizedRotation(new Quaternionf());
         Quaternionf var16 = new Quaternionf(var14).mul(new Quaternionf(var15).conjugate());
         if (var16.w < 0.0F) {
            var16.set(-var16.x, -var16.y, -var16.z, -var16.w);
         }

         float var17 = (float)Math.sqrt((double)(var16.x * var16.x + var16.y * var16.y + var16.z * var16.z));
         this.N = (float)(2.0 * Math.atan2((double)var17, (double)var16.w));
         if (var17 > 1.0E-6F) {
            this.h.set(var16.x / var17, var16.y / var17, var16.z / var17);
         }

         Vector3f var18 = a(var2.getNormalizedRotation(new Quaternionf()), var14, var5, var8);
         Vector3f var19 = a(var15, var4.getNormalizedRotation(new Quaternionf()), var5, var8);
         this.I = this.N > 1.0E-6F ? var18.sub(var19).dot(this.h) : 0.0F;
      }

      void apply(Matrix4f var1, float var2, float var3) {
         float var4 = dev.purxiy.features.knife.KnifeDraw2.decay(this.B, this.p, var3, var2);
         float var5 = dev.purxiy.features.knife.KnifeDraw2.decay(this.N, this.I, var3, var2);
         if (var4 != 0.0F || var5 != 0.0F) {
            Vector3f var6 = var1.getTranslation(new Vector3f()).fma(var4, this.Q);
            Quaternionf var7 = new Quaternionf().rotationAxis(var5, this.h).mul(var1.getNormalizedRotation(new Quaternionf()));
            var1.translationRotate(var6.x, var6.y, var6.z, var7);
         }
      }

      private static Vector3f a(Quaternionf var0, Quaternionf var1, float var2, long var3) {
         Quaternionf var6 = new Quaternionf(var1).mul(new Quaternionf(var0).conjugate());
         boolean var5 = false;
         Quaternionf var10000 = var6;
         if (!var5) {
            if (var6.w < 0.0F) {
               var6.set(-var6.x, -var6.y, -var6.z, -var6.w);
            }

            var10000 = var6;
         }

         float var7 = (float)Math.sqrt((double)(var10000.x * var6.x + var6.y * var6.y + var6.z * var6.z));
         float var9 = var7;
         if (!var5) {
            if (var7 < 1.0E-7F) {
               return new Vector3f();
            }

            var9 = (float)(2.0 * Math.atan2((double)var7, (double)var6.w));
         }

         float var8 = var9;
         return new Vector3f(var6.x, var6.y, var6.z).mul(var8 / var7 / var2);
      }
   }

   private static final class Inner_y {
      final int i;
      final int K;
      final int M;
      final int O;
      final int Y;
      final float r;
      final float U;
      final float g;
      Vector3f C;
      Vector3f d;
      Vector3f k;
      Vector3f S;
      Quaternionf D;
      Quaternionf V;
      float P;
      float B = 1.0F;
      float T = 1.0F;
      private static final long[] a;
      private static final Integer[] b;

      Inner_y(int var1, int var2, int var3, int var4, float var5, int var6, float var7) {
         this.i = var1;
         this.K = var2;
         this.M = var3;
         this.O = var4;
         this.r = var5;
         this.Y = var6;
         this.U = var7;
         this.g = (float)(var4 - var3) / 240.0F;
      }

      void plan(KnifeDraw2.Inner_s var1, float[][] var2) {
         long var3 = 46559938802630L;
         long var5 = var3 ^ 111399922013957L;
         float[] var7 = var2[this.M];
         Vector3f var8 = dev.purxiy.features.knife.KnifeSignature2.centre(var1.U, var7[12], var7[13]);
         this.plan(dev.purxiy.features.knife.KnifeDraw2.t(var1, var5, var2, this.M, this.i), dev.purxiy.features.knife.KnifeDraw2.t(var1, var5, var2, this.O, this.K), var8);
         if (this.P != 0.0F) {
            float var9 = this.P / this.g;
            Matrix4f var10 = dev.purxiy.features.knife.KnifeDraw2.t(var1, var5, var2, Math.max(0, this.M - 1), this.i);
            Matrix4f var11 = dev.purxiy.features.knife.KnifeDraw2.t(var1, var5, var2, this.M, this.i);
            Matrix4f var12 = dev.purxiy.features.knife.KnifeDraw2.t(var1, var5, var2, this.O, this.K);
            Matrix4f var13 = dev.purxiy.features.knife.KnifeDraw2.t(var1, var5, var2, Math.min(var2.length - 1, this.O + 1), this.K);
            this.B = Math.clamp(this.B(var10, var11) / var9, 0.0F, 1.6F);
            this.T = Math.clamp(this.B(var12, var13) / var9, 0.0F, 1.6F);
         }
      }

      private float B(Matrix4f var1, Matrix4f var2) {
         Quaternionf var3 = var1.getNormalizedRotation(new Quaternionf());
         Quaternionf var4 = var2.getNormalizedRotation(new Quaternionf());
         Quaternionf var5 = var3.conjugate().mul(var4);
         Vector3f var6 = dev.purxiy.features.knife.KnifeDraw2.axis(this.Y);
         float var7 = var5.x * var6.x + var5.y * var6.y + var5.z * var6.z;
         return (float)(2.0 * Math.atan2((double)var7, (double)var5.w) * 240.0);
      }

      private float z(float var1) {
         float var2 = var1 * var1;
         float var3 = var2 * var1;
         return (var3 - 2.0F * var2 + var1) * this.B + -2.0F * var3 + 3.0F * var2 + (var3 - var2) * this.T;
      }

      void plan(Matrix4f var1, Matrix4f var2, Vector3f var3) {
         this.C = var3;
         this.d = var1.transformPosition(new Vector3f(var3));
         this.k = var2.transformPosition(new Vector3f(var3));
         float var4 = this.g;
         this.S = new Vector3f(this.k).sub(this.d).add(0.0F, 0.5F * this.U * var4 * var4, 0.0F).div(var4);
         this.D = var1.getNormalizedRotation(new Quaternionf());
         Quaternionf var5 = var2.getNormalizedRotation(new Quaternionf());
         Quaternionf var6 = new Quaternionf(this.D).conjugate().mul(var5);
         Vector3f var7 = dev.purxiy.features.knife.KnifeDraw2.axis(this.Y);
         float var8 = var6.x * var7.x + var6.y * var7.y + var6.z * var7.z;
         float var9 = (float)(2.0 * Math.atan2((double)var8, (double)var6.w));
         var9 = (float)Math.IEEEremainder((double)var9, Math.PI * 2);
         float var10 = (float)((Math.PI * 2) * (double)Math.round((double)this.r - (double)var9 / (Math.PI * 2)));
         this.P = var9 + var10;
         this.V = new Quaternionf().rotationAxis(-var9, var7).mul(var6);
      }

      Matrix4f at(float var1, Matrix4f var2) {
         float var3 = var1 / this.g;
         float var4 = this.z(var3);
         Vector3f var5 = new Vector3f(this.S).mul(var1).add(this.d).sub(0.0F, 0.5F * this.U * var1 * var1, 0.0F);
         Quaternionf var6 = new Quaternionf(this.D)
            .rotateAxis(this.P * var4, dev.purxiy.features.knife.KnifeDraw2.axis(this.Y))
            .mul(new Quaternionf().slerp(this.V, var4));
         return var2.translationRotate(var5.x, var5.y, var5.z, var6).translate(-this.C.x, -this.C.y, -this.C.z);
      }

      void fly(KnifeDraw2.Inner_s var1, float[][] var2, Matrix4f[] var3) {
         long var4 = 116120539141404L;
         long var6 = var4 ^ 136497005168819L;
         long var8 = var4 ^ 42424330613215L;
         this.plan(var1, var2);
         int var10 = Math.max(1, Math.min(Math.round(12.0F), (this.O - this.M) / 4));
         Matrix4f var11 = new Matrix4f();
         var3[this.M].set(dev.purxiy.features.knife.KnifeDraw2.t(var1, var8, var2, this.M, this.i));
         var3[this.O].set(dev.purxiy.features.knife.KnifeDraw2.t(var1, var8, var2, this.O, this.K));

         for (int var12 = this.M + 1; var12 < this.O; var12++) {
            this.at((float)(var12 - this.M) / 240.0F, var11);
            int var13 = var12 - this.M;
            int var14 = this.O - var12;
            if (var13 < var10) {
               dev.purxiy.features.knife.KnifeDraw2.blend(
                  dev.purxiy.features.knife.KnifeDraw2.t(var1, var8, n(var2, var12, this.M, var6, -1), var12, this.i),
                  var11,
                  dev.purxiy.features.knife.KnifeDraw2.k((float)var13 / (float)var10),
                  var3[var12]
               );
            } else if (var14 < var10) {
               dev.purxiy.features.knife.KnifeDraw2.blend(
                  dev.purxiy.features.knife.KnifeDraw2.t(var1, var8, n(var2, var12, this.O, var6, 1), var12, this.K),
                  var11,
                  dev.purxiy.features.knife.KnifeDraw2.k((float)var14 / (float)var10),
                  var3[var12]
               );
            } else {
               var3[var12].set(var11);
            }
         }
      }

      private static float[][] n(float[][] var0, int var1, int var2, long var3, int var5) {
         short var10000 = 30134;
         float[][] var6 = (float[][])var0.clone();
         long var10001 = 8393499323697194856L ^ var3;
         float[] var7 = (float[])var0[var1].clone();
         int var8 = Math.clamp((long)(var2 + var5), 0, var0.length - 1);
         float var9 = (float)(var1 - var2) * (float)var5;
         int var10 = 6;

         while (true) {
            short var11 = 27487;
            long var10002 = 8446522946328852864L ^ var3;
            if (var10 < 14) {
               if (var3 <= 0L) {
                  break;
               }

               var7[var10] = var0[var2][var10] + (var0[var8][var10] - var0[var2][var10]) * var9;
               var10++;
               if (var3 > 0L) {
                  continue;
               }
            }

            var6[var1] = var7;
            break;
         }

         return var6;
      }

      void knock(float[][] var1, List<KnifeDraw2.Inner_l> var2) {
         if (!(dev.purxiy.features.knife.KnifeDraw2.G <= 0.0F) && this.S != null) {
            Vector3f var3 = new Vector3f(this.S).sub(0.0F, this.U * this.g, 0.0F);
            int var4 = this.K == 0 ? 0 : 14;
            int var5 = Math.min(this.O, var1.length - 1);
            int var6 = Math.max(0, var5 - 1);
            Vector3f var7 = new Vector3f(
                  var1[var5][var4] - var1[var6][var4], var1[var5][var4 + 1] - var1[var6][var4 + 1], var1[var5][var4 + 2] - var1[var6][var4 + 2]
               )
               .mul(240.0F);
            if (this.K == 1) {
               var3.x = -var3.x;
            }

            Vector3f var8 = var3.sub(var7).mul(dev.purxiy.features.knife.KnifeDraw2.G);
            float var9 = (float)this.O / 240.0F;
            int var10 = this.K == 0 ? 0 : 2;

            for (int var11 = 0; var11 < 3; var11++) {
               var2.add(new KnifeDraw2.Inner_l(var9, var10, var11, var8.get(var11)));
            }
         }
      }

      static {
         long var0 = 130260782901038L;
         long[] var6 = new long[2];
         int var3 = 0;
         String var4 = "Û\u0018\u009d1|?\u009dïÿÆ}®LQ\u0083\u000f";
         int var5 = "Û\u0018\u009d1|?\u009dïÿÆ}®LQ\u0083\u000f".length();
         int var2 = 0;

         do {
            int var10001 = var2;
            var2 += 8;
            byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10001 = var3++;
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
               ^ var0;
            byte var10003 = -1;
            var6[var10001] = var10004;
         } while (var2 < var5);

         a = var6;
         b = new Integer[2];
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 3953;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }

   public static final class z {
      public final int w;
      public final String Q;
      public final String j;
      public final boolean O;
      public final boolean V;
      public final boolean G;
      public final float P;
      public final float N;
      final float m;
      final int K;
      final float[] t;
      final KnifeDraw2.Inner_i[] p;
      final String x;
      private static final long[] a;
      private static final Integer[] b;

      private z(
         int var1,
         String var2,
         String var3,
         long var4,
         boolean var6,
         boolean var7,
         boolean var8,
         float var9,
         float var10,
         float var11,
         float[] var12,
         KnifeDraw2.Inner_i[] var13,
         String var14
      ) {
         this.w = var1;
         this.Q = var2;
         this.j = var3;
         this.O = var6;
         this.V = var7;
         this.G = var8;
         this.P = var9;
         this.N = var10;
         this.m = var11;
         this.K = var12.length / a(5481, 2601188475136035146L ^ var4);
         this.t = var12;
         this.p = var13;
         this.x = var14;
      }

      public float duration() {
         return this.m;
      }

      public List<KnifeDraw2.Inner_i> events() {
         return List.of(this.p);
      }

      public KnifeDraw2.Inner_w at(float var1, KnifeDraw2.Inner_w var2) {
         long var3 = 138053446677153L;
         long var5 = var3 ^ 66199721875406L;
         float var7 = Math.clamp(var1, 0.0F, this.m) * 240.0F;
         int var8 = Math.min((int)var7, this.K - 2);
         float var9 = Math.clamp(var7 - (float)var8, 0.0F, 1.0F);
         int var10 = var8 * 25;
         int var11 = var10 + 25;
         this.f(var10, var11, var9, 0, var5, var2.N);
         this.f(var10, var11, var9, 7, var5, var2.G);
         this.f(var10, var11, var9, 15, var5, var2.r);
         var2.t = dev.purxiy.features.knife.KnifeDraw2.o(this.t[var10 + 14], this.t[var11 + 14], var9);
         var2.c = dev.purxiy.features.knife.KnifeDraw2.o(this.t[var10 + 22], this.t[var11 + 22], var9);
         var2.S = dev.purxiy.features.knife.KnifeDraw2.o(this.t[var10 + 22 + 1], this.t[var11 + 22 + 1], var9);
         var2.U = (int)this.t[(var9 < 0.5F ? var10 : var11) + 24];
         return var2;
      }

      private void f(int var1, int var2, float var3, int var4, long var5, Matrix4f var7) {
         float[] var8 = this.t;
         float var10002 = var8[var1 + var4 + 3];
         float var10003 = var8[var1 + var4 + 4];
         float var10004 = var8[var1 + var4 + 5];
         int var10006 = var1 + var4;
         short var10007 = 29014;
         long var10008 = 3283346747934201473L ^ var5;
         Quaternionf var9 = new Quaternionf(var10002, var10003, var10004, var8[var10006 + 6]);
         var10002 = var8[var2 + var4 + 3];
         var10003 = var8[var2 + var4 + 4];
         var10004 = var8[var2 + var4 + 5];
         var10006 = var2 + var4;
         var10007 = 10578;
         var10008 = 7520442239122280071L ^ var5;
         Quaternionf var10 = new Quaternionf(var10002, var10003, var10004, var8[var10006 + 6]);
         var9.nlerp(var10, var3);
         var7.translationRotate(
            dev.purxiy.features.knife.KnifeDraw2.o(var8[var1 + var4], var8[var2 + var4], var3),
            dev.purxiy.features.knife.KnifeDraw2.o(var8[var1 + var4 + 1], var8[var2 + var4 + 1], var3),
            dev.purxiy.features.knife.KnifeDraw2.o(var8[var1 + var4 + 2], var8[var2 + var4 + 2], var3),
            var9
         );
      }

      @Override
      public String toString() {
         return dev.purxiy.features.knife.KnifeDraw2.y[this.w] + " " + this.Q + " " + this.j;
      }

      static {
         long var0 = 110930827447299L;
         long[] var6 = new long[3];
         int var3 = 0;
         String var4 = "\u0089¿C+ñÓÿëÈÇ»Ââ\u008b\u009bÊ\u008er\u009dú@d§í";
         int var5 = "\u0089¿C+ñÓÿëÈÇ»Ââ\u008b\u009bÊ\u008er\u009dú@d§í".length();
         int var2 = 0;

         do {
            int var10001 = var2;
            var2 += 8;
            byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10001 = var3++;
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
               ^ var0;
            byte var10003 = -1;
            var6[var10001] = var10004;
         } while (var2 < var5);

         a = var6;
         b = new Integer[3];
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 696;
         if (b[var3] == null) {
            b[var3] = (int)(a[var3] ^ var1);
         }

         return b[var3];
      }
   }
}
