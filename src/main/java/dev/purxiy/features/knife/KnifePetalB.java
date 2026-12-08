package dev.purxiy.features.knife;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1058;
import net.minecraft.class_10725;
import net.minecraft.class_11944;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3940;
import net.minecraft.class_4066;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_3940.class_11941;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import javax.annotation.Nullable;

public final class KnifePetalB extends class_3940 {
   private final KnifePetalB.l P;
   private final float F;
   private float k;
   private float j;
   private final Vector3f Q;
   private float c;
   private float S;
   private final float v;
   private static final String[] a;
   private static final String[] b;
   private static final long[] d;
   private static final Integer[] e;

   private KnifePetalB(short var1, class_638 var2, class_243 var3, Vector3f var4, KnifePetalB.l var5, class_1058 var6, short var7, int var8, float var9, int var10, int var11) {
      super(var2, var3.field_1352, var3.field_1351, var3.field_1350, var6);
      long var12 = (long)var1 << 48 | (long)var7 << 48 >>> 16 | (long)var11 << 32 >>> 32;
      ThreadLocalRandom var15 = ThreadLocalRandom.current();
      boolean var14 = false;
      this.P = var5;
      this.field_3852 = (double)var4.x;
      this.field_3869 = (double)var4.y;
      this.field_3850 = (double)var4.z;
      this.field_3862 = false;
      this.field_3844 = 0.0F;
      this.field_3847 = var10;
      this.F = var9;
      this.field_17867 = var9;
      KnifePetalB var10000 = this;
      float var10001 = var15.nextFloat();
      float var10002 = 6.283F;
      if (!var14) {
         this.k = var10001 * 6.283F;
         var10000 = this;
         var10001 = var15.nextFloat() - 0.5F;
         var10002 = var5 == KnifePetalB.l.B ? 0.5F : 0.12F;
      }

      label24: {
         var10000.j = var10001 * var10002;
         this.Q = new Vector3f(var15.nextFloat() - 0.5F, var15.nextFloat() - 0.5F, var15.nextFloat() - 0.5F).normalize();
         this.field_62637 = this.field_62638 = var15.nextFloat() * 6.283F;
         this.method_74305(
            (float)(var8 >> a(10660, 671045116056992570L ^ var12) & a(8583, 3089475835538862878L ^ var12)) / 255.0F,
            (float)(var8 >> a(1331, 7628106846970042287L ^ var12) & a(14162, 1557191825684129229L ^ var12)) / 255.0F,
            (float)(var8 & a(14162, 1557191825684129229L ^ var12)) / 255.0F
         );
         KnifePetalB.l var16 = var5;
         if (!var14) {
            if (var5 == KnifePetalB.l.B) {
               var10001 = 0.92F;
               break label24;
            }

            var16 = var5;
         }

         var10001 = var16 == KnifePetalB.l.Y ? 0.55F : 0.95F;
      }

      this.v = var10001;
      this.field_62636 = 0.0F;
   }

   protected class_11941 method_74255() {
      return class_11941.field_62641;
   }

   public void method_3070() {
      this.field_3858 = this.field_3874;
      this.field_3838 = this.field_3854;
      this.field_3856 = this.field_3871;
      this.field_62638 = this.field_62637;
      this.S = this.c;
      if (this.field_3866++ >= this.field_3847) {
         this.method_3085();
      } else {
         float var1 = (float)this.field_3866;
         switch (this.P) {
            case B:
               this.field_3852 = this.field_3852 + Math.sin((double)(var1 * 0.31F + this.k)) * 0.0016F;
               this.field_3850 = this.field_3850 + Math.cos((double)(var1 * 0.27F + this.k * 1.3F)) * 0.0016F;
               this.field_3869 = this.field_3869 * 0.94F - 0.0011F;
               this.field_3852 *= 0.955F;
               this.field_3850 *= 0.955F;
               this.c = this.c + this.j;
               break;
            case A:
               this.field_3869 = this.field_3869 * 0.93F + 9.0E-4F;
               this.field_3852 = this.field_3852 * 0.95F + Math.sin((double)(var1 * 0.5F + this.k)) * 7.0E-4F;
               this.field_3850 = this.field_3850 * 0.95F + Math.cos((double)(var1 * 0.45F + this.k)) * 7.0E-4F;
               this.field_62637 = this.field_62637 + this.j;
               break;
            case Y:
               this.field_3869 = this.field_3869 * 0.9F + 6.0E-4F;
               this.field_3852 *= 0.94F;
               this.field_3850 *= 0.94F;
               this.field_62637 = this.field_62637 + this.j;
               break;
            case i:
               this.field_3852 *= 0.88F;
               this.field_3869 = this.field_3869 * 0.88F + 4.0E-4F;
               this.field_3850 *= 0.88F;
               this.field_62637 = this.field_62637 + this.j;
               break;
            case q:
               this.field_3869 -= 0.011F;
               this.field_3852 *= 0.86F;
               this.field_3869 *= 0.9F;
               this.field_3850 *= 0.86F;
         }

         this.method_3069(this.field_3852, this.field_3869, this.field_3850);
         float var2 = var1 / (float)this.field_3847;
         float var3 = Math.min(1.0F, var1 / (this.P == KnifePetalB.l.q ? 1.0F : 4.0F));
         float var4 = 1.0F - Math.max(0.0F, (var2 - 0.55F) / 0.45F);
         float var5 = this.P != KnifePetalB.l.A && this.P != KnifePetalB.l.i ? 1.0F : 0.75F + 0.25F * (float)Math.sin((double)(var1 * 1.7F + this.k));
         this.field_62636 = this.v * var3 * var4 * var4 * var5;

         this.field_17867 = this.F * switch (this.P) {
            case Y -> 0.6F + 0.9F * var2;
            case i -> 0.7F + 0.3F * (float)Math.sin((double)(var1 * 0.9F + this.k));
            case q -> 1.0F - 0.6F * var2;
            default -> 1.0F;
         };
      }
   }

   public void method_3074(class_11944 var1, class_4184 var2, float var3) {
      if (this.P == KnifePetalB.l.q) {
         Vector3f var6 = new Quaternionf(var2.method_23767())
            .conjugate()
            .transform(new Vector3f((float)this.field_3852, (float)this.field_3869, (float)this.field_3850));
         Quaternionf var7 = new Quaternionf(var2.method_23767()).rotateZ((float)Math.atan2((double)var6.y, (double)var6.x));
         this.method_60373(var1, var2, var7, var3);
      } else if (this.P != KnifePetalB.l.B) {
         super.method_3074(var1, var2, var3);
      } else {
         float var4 = class_3532.method_16439(var3, this.S, this.c);
         Quaternionf var5 = new Quaternionf(var2.method_23767())
            .rotateAxis(var4, this.Q)
            .rotateZ(class_3532.method_16439(var3, this.field_62638, this.field_62637));
         this.method_60373(var1, var2, var5, var3);
      }
   }

   protected int method_3068(float var1) {
      return this.P == KnifePetalB.l.B ? Math.max(super.method_3068(var1), 10485920) : 15728880;
   }

   @Nullable
   private static class_1058 C(int var0, int var1, String var2, byte var3) {
      long var4 = (long)var0 << 32 | (long)var1 << 40 >>> 32 | (long)var3 << 56 >>> 56;

      try {
         return class_310.method_1551()
            .method_72703()
            .method_73025(class_10725.field_56389)
            .method_4608(dev.purxiy.loader.fabric.bridge.RenderBridge.id(a(686020380 - 20265, -686020380 - -13493, (int)var4) + var2));
      } catch (RuntimeException var7) {
         return null;
      }
   }

   private static float p(long var0) {
      class_4066 var3 = (class_4066)class_310.method_1551().field_1690.method_42475().method_41753();
      boolean var2 = false;
      class_4066 var10000 = var3;
      if (!var2) {
         if (var3 == class_4066.field_18197) {
            return 1.0F;
         }

         var10000 = var3;
      }

      return var10000 == class_4066.field_18198 ? 0.45F : 0.0F;
   }

   private static boolean G(int var0, long var1) {
      long var3 = (long)var0 << 32 | var1 << 32 >>> 32;
      long var5 = var3 ^ 57605205018688L;
      float var8 = p(var5);
      boolean var7 = false;
      float var9;
      int var10000 = (var9 = var8 - 1.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      if (!var7) {
         if (var10000 < 0) {
            float var10;
            var10000 = (var10 = ThreadLocalRandom.current().nextFloat() - var8) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
            if (var7) {
               return var10000 != 0;
            }

            if (var10000 >= 0) {
               return false;
            }
         }

         var10000 = 1;
      }

      return var10000 != 0;
   }

   static void shed(class_638 var0, KnifePipeline3.r var1, class_243 var2, Vector3f var3, int var4, int var5) {
      long var6 = 17994856664911L;
      long var10001 = var6 ^ 130064865186441L;
      int var8 = (int)((var6 ^ 130064865186441L) >>> 32);
      int var9 = (int)((var6 ^ 130064865186441L) << 32 >>> 40);
      int var10 = (int)(var10001 << 56 >>> 56);
      int var11 = (int)((var6 ^ 136890085710621L) >>> 32);
      long var12 = (var6 ^ 136890085710621L) << 32 >>> 32;
      var10001 = var6 ^ 52728296041201L;
      int var14 = (int)((var6 ^ 52728296041201L) >>> 48);
      int var15 = (int)((var6 ^ 52728296041201L) << 16 >>> 48);
      int var16 = (int)(var10001 << 32 >>> 32);
      long var17 = var6 ^ 47268299376066L;
      if (G(var11, var12)) {
         ThreadLocalRandom var19 = ThreadLocalRandom.current();

         KnifePetalB.l var20 = switch (var1) {
            case H -> KnifePetalB.l.B;
            case X -> KnifePetalB.l.A;
            case g -> KnifePetalB.l.Y;
            default -> KnifePetalB.l.i;
         };
         String var27;
         switch (var20) {
            case B:
               if (var19.nextInt(3) == 0) {
                  int var30 = 1056293130 + 5233;
                  int var39 = -1056293130 + -7529;
                  int var43 = (int)var6;
                  var27 = "petal_b";
               } else {
                  int var31 = 1056293130 + 5234;
                  int var40 = 1056293130 + 13825;
                  int var44 = (int)var6;
                  var27 = "petal";
               }
               break;
            case A:
               int var29 = 1056293130 + 5235;
               int var38 = -1056293130 + -2168;
               int var42 = (int)var6;
               var27 = "ember";
               break;
            case Y:
               int var28 = 1056293130 + 5237;
               int var37 = 1056293130 + 1147;
               int var41 = (int)var6;
               var27 = "wisp";
               break;
            default:
               int var26 = 1056293130 + 5236;
               int var36 = 1056293130 - 10315;
               var27 = "sparkle";
         }

         String var21 = var27;
         class_1058 var22 = C(var8, var9, var21, (byte)var10);
         if (var22 != null) {
            int var23 = switch (var20) {
               case B -> L(-11290, var4, 0.35F + var19.nextFloat() * 0.25F, var17);
               case A -> L(var4, -1, var19.nextFloat() * 0.4F, var17);
               case Y -> L(var5, var4, var19.nextFloat() * 0.6F, var17);
               default -> L(var4, -1, 0.5F, var17);
            };

            float var24 = switch (var20) {
               case B -> 0.036F + var19.nextFloat() * 0.02F;
               case A -> 0.012F + var19.nextFloat() * 0.012F;
               case Y -> 0.05F + var19.nextFloat() * 0.04F;
               default -> 0.018F + var19.nextFloat() * 0.012F;
            };

            int var25 = switch (var20) {
               case B -> 40 + var19.nextInt(30);
               case A -> 22 + var19.nextInt(22);
               case Y -> 26 + var19.nextInt(18);
               default -> 18 + var19.nextInt(14);
            };
            class_310.method_1551().field_1713.method_3058(new KnifePetalB((short)var14, var0, var2, var3, var20, var22, (short)var15, var23, var24, var25, var16));
         }
      }
   }

   static void spark(class_638 var0, class_243 var1, Vector3f var2, int var3, boolean var4) {
      long var5 = 63096862223104L;
      long var10001 = var5 ^ 104952711313094L;
      int var7 = (int)((var5 ^ 104952711313094L) >>> 32);
      int var8 = (int)((var5 ^ 104952711313094L) << 32 >>> 40);
      int var9 = (int)(var10001 << 56 >>> 56);
      int var10 = (int)((var5 ^ 94279228440402L) >>> 32);
      long var11 = (var5 ^ 94279228440402L) << 32 >>> 32;
      var10001 = var5 ^ 7472712502974L;
      int var13 = (int)((var5 ^ 7472712502974L) >>> 48);
      int var14 = (int)((var5 ^ 7472712502974L) << 16 >>> 48);
      int var15 = (int)(var10001 << 32 >>> 32);
      long var16 = var5 ^ 4134463119757L;
      if (G(var10, var11)) {
         class_1058 var18 = C(var7, var8, "streak", (byte)var9);
         if (var18 != null) {
            ThreadLocalRandom var19 = ThreadLocalRandom.current();
            int var20 = L(var3, -1, 0.35F + var19.nextFloat() * 0.4F, var16);
            float var21 = (var4 ? 0.07F : 0.055F) + var19.nextFloat() * 0.03F;
            class_310.method_1551()
               .field_1713
               .method_3058(new KnifePetalB((short)var13, var0, var1, var2, KnifePetalB.l.q, var18, (short)var14, var20, var21, 7 + var19.nextInt(8), var15));
         }
      }
   }

   private static int L(int var0, int var1, float var2, long var3) {
      int var10001 = 21414;
      long var10002 = 6560786185200496143L ^ var3;
      int var10000 = var0 >> 16;
      var10001 = (short)14162;
      var10002 = 1557195155346295550L ^ var3;
      int var5 = var10000 & 0xFF;
      var10001 = (short)13622;
      var10002 = 5837364845413042334L ^ var3;
      var10000 = var0 >> 8;
      var10001 = (short)14162;
      var10002 = 1557195155346295550L ^ var3;
      int var6 = var10000 & 0xFF;
      var10001 = (short)14162;
      var10002 = 1557195155346295550L ^ var3;
      int var7 = var0 & 0xFF;
      var10001 = (short)21414;
      var10002 = 6560786185200496143L ^ var3;
      var10000 = var1 >> 16;
      var10001 = (short)14162;
      var10002 = 1557195155346295550L ^ var3;
      int var8 = var10000 & 0xFF;
      var10001 = (short)13622;
      var10002 = 5837364845413042334L ^ var3;
      var10000 = var1 >> 8;
      var10001 = (short)14162;
      var10002 = 1557195155346295550L ^ var3;
      int var9 = var10000 & 0xFF;
      var10001 = (short)14162;
      var10002 = 1557195155346295550L ^ var3;
      int var10 = var1 & 0xFF;
      int var14 = 5932;
      long var25 = 3728004444110236295L ^ var3;
      var10001 = Math.round((float)var5 + (float)(var8 - var5) * var2);
      short var37 = 21414;
      long var10003 = 6560786185200496143L ^ var3;
      var14 = 0xFF000000 | var10001 << 16;
      var10001 = Math.round((float)var6 + (float)(var9 - var6) * var2);
      short var38 = 13622;
      var10003 = 5837364845413042334L ^ var3;
      return var14 | var10001 << 8 | Math.round((float)var7 + (float)(var10 - var7) * var2);
   }
   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "k\u0007T;E\u000f?\u0004×ÿU\u001c\u0005Ü³Ô\tå\u0005¥\u0093Z\u0000þ\u0006V\u001fs\u001c*\u0005";
      int var12 = "k\u0007T;E\u000f?\u0004×ÿU\u001c\u0005Ü³Ô\tå\u0005¥\u0093Z\u0000þ\u0006V\u001fs\u001c*\u0005".length();
      char var9 = 7;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 67;
                     case 1 -> 117;
                     case 2 -> 45;
                     case 3 -> 121;
                     case 4 -> 76;
                     case 5 -> 23;
                     default -> 125;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[7];
                     long var0 = 28754386266750L;
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "L+\u000e\u009fÅëNì\u001d\u009a\u000b[\u0096ó¨eU2k·\u001e\u0085\u008atóîÄN³Ø<!\u008dc)Y®|4ê";
                     int var5 = "L+\u000e\u009fÅëNì\u001d\u009a\u000b[\u0096ó¨eU2k·\u001e\u0085\u008atóîÄN³Ø<!\u008dc)Y®|4ê".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    d = var6;
                                    e = new Integer[7];
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "©Þ$ºõ¡*ò\u0000\u0006Ýöîõ\u0098g";
                                 var5 = "©Þ$ºõ¡*ò\u0000\u0006Ýöîõ\u0098g".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "\u0004³Ï\t\u0086\u000b§\u0006ÎQóbÊÖ";
                  var12 = "\u0004³Ï\t\u0086\u000b§\u0006ÎQóbÊÖ".length();
                  var9 = 7;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ -9679) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 160;
            case 1 -> 234;
            case 2 -> 3;
            case 3 -> 56;
            case 4 -> 146;
            case 5 -> 33;
            case 6 -> 235;
            case 7 -> 232;
            case 8 -> 5;
            case 9 -> 27;
            case 10 -> 151;
            case 11 -> 229;
            case 12 -> 12;
            case 13 -> 135;
            case 14 -> 87;
            case 15 -> 131;
            case 16 -> 40;
            case 17 -> 144;
            case 18 -> 254;
            case 19 -> 225;
            case 20 -> 158;
            case 21 -> 253;
            case 22 -> 111;
            case 23 -> 143;
            case 24 -> 109;
            case 25 -> 168;
            case 26 -> 199;
            case 27 -> 218;
            case 28 -> 35;
            case 29 -> 71;
            case 30 -> 31;
            case 31 -> 57;
            case 32 -> 36;
            case 33 -> 30;
            case 34 -> 105;
            case 35 -> 13;
            case 36 -> 99;
            case 37 -> 122;
            case 38 -> 244;
            case 39 -> 55;
            case 40 -> 149;
            case 41 -> 59;
            case 42 -> 37;
            case 43 -> 62;
            case 44 -> 52;
            case 45 -> 120;
            case 46 -> 98;
            case 47 -> 172;
            case 48 -> 64;
            case 49 -> 32;
            case 50 -> 24;
            case 51 -> 10;
            case 52 -> 1;
            case 53 -> 102;
            case 54 -> 47;
            case 55 -> 165;
            case 56 -> 169;
            case 57 -> 163;
            case 58 -> 190;
            case 59 -> 23;
            case 60 -> 181;
            case 61 -> 191;
            case 62 -> 80;
            case 63 -> 124;
            case 64 -> 76;
            case 65 -> 11;
            case 66 -> 241;
            case 67 -> 21;
            case 68 -> 246;
            case 69 -> 210;
            case 70 -> 206;
            case 71 -> 139;
            case 72 -> 106;
            case 73 -> 107;
            case 74 -> 83;
            case 75 -> 209;
            case 76 -> 118;
            case 77 -> 187;
            case 78 -> 18;
            case 79 -> 207;
            case 80 -> 171;
            case 81 -> 127;
            case 82 -> 15;
            case 83 -> 20;
            case 84 -> 103;
            case 85 -> 213;
            case 86 -> 148;
            case 87 -> 67;
            case 88 -> 236;
            case 89 -> 201;
            case 90 -> 200;
            case 91 -> 65;
            case 92 -> 185;
            case 93 -> 44;
            case 94 -> 164;
            case 95 -> 9;
            case 96 -> 104;
            case 97 -> 188;
            case 98 -> 221;
            case 99 -> 184;
            case 100 -> 0;
            case 101 -> 92;
            case 102 -> 224;
            case 103 -> 159;
            case 104 -> 197;
            case 105 -> 155;
            case 106 -> 193;
            case 107 -> 125;
            case 108 -> 228;
            case 109 -> 130;
            case 110 -> 255;
            case 111 -> 196;
            case 112 -> 43;
            case 113 -> 42;
            case 114 -> 45;
            case 115 -> 150;
            case 116 -> 132;
            case 117 -> 61;
            case 118 -> 156;
            case 119 -> 189;
            case 120 -> 51;
            case 121 -> 126;
            case 122 -> 179;
            case 123 -> 175;
            case 124 -> 251;
            case 125 -> 215;
            case 126 -> 167;
            case 127 -> 54;
            case 128 -> 72;
            case 129 -> 17;
            case 130 -> 152;
            case 131 -> 227;
            case 132 -> 58;
            case 133 -> 239;
            case 134 -> 134;
            case 135 -> 91;
            case 136 -> 70;
            case 137 -> 195;
            case 138 -> 16;
            case 139 -> 154;
            case 140 -> 250;
            case 141 -> 214;
            case 142 -> 25;
            case 143 -> 240;
            case 144 -> 7;
            case 145 -> 173;
            case 146 -> 63;
            case 147 -> 233;
            case 148 -> 231;
            case 149 -> 29;
            case 150 -> 223;
            case 151 -> 205;
            case 152 -> 96;
            case 153 -> 34;
            case 154 -> 89;
            case 155 -> 79;
            case 156 -> 245;
            case 157 -> 202;
            case 158 -> 66;
            case 159 -> 85;
            case 160 -> 113;
            case 161 -> 242;
            case 162 -> 108;
            case 163 -> 192;
            case 164 -> 170;
            case 165 -> 68;
            case 166 -> 110;
            case 167 -> 93;
            case 168 -> 84;
            case 169 -> 216;
            case 170 -> 95;
            case 171 -> 77;
            case 172 -> 97;
            case 173 -> 78;
            case 174 -> 81;
            case 175 -> 249;
            case 176 -> 123;
            case 177 -> 186;
            case 178 -> 140;
            case 179 -> 248;
            case 180 -> 222;
            case 181 -> 138;
            case 182 -> 128;
            case 183 -> 177;
            case 184 -> 166;
            case 185 -> 6;
            case 186 -> 141;
            case 187 -> 162;
            case 188 -> 220;
            case 189 -> 157;
            case 190 -> 69;
            case 191 -> 90;
            case 192 -> 74;
            case 193 -> 48;
            case 194 -> 49;
            case 195 -> 208;
            case 196 -> 14;
            case 197 -> 19;
            case 198 -> 252;
            case 199 -> 145;
            case 200 -> 237;
            case 201 -> 101;
            case 202 -> 230;
            case 203 -> 247;
            case 204 -> 2;
            case 205 -> 142;
            case 206 -> 28;
            case 207 -> 219;
            case 208 -> 73;
            case 209 -> 133;
            case 210 -> 119;
            case 211 -> 38;
            case 212 -> 60;
            case 213 -> 183;
            case 214 -> 147;
            case 215 -> 117;
            case 216 -> 114;
            case 217 -> 212;
            case 218 -> 75;
            case 219 -> 161;
            case 220 -> 198;
            case 221 -> 182;
            case 222 -> 94;
            case 223 -> 238;
            case 224 -> 194;
            case 225 -> 204;
            case 226 -> 176;
            case 227 -> 243;
            case 228 -> 137;
            case 229 -> 8;
            case 230 -> 174;
            case 231 -> 112;
            case 232 -> 226;
            case 233 -> 211;
            case 234 -> 100;
            case 235 -> 217;
            case 236 -> 4;
            case 237 -> 115;
            case 238 -> 180;
            case 239 -> 136;
            case 240 -> 26;
            case 241 -> 86;
            case 242 -> 53;
            case 243 -> 82;
            case 244 -> 116;
            case 245 -> 41;
            case 246 -> 88;
            case 247 -> 129;
            case 248 -> 153;
            case 249 -> 46;
            case 250 -> 121;
            case 251 -> 22;
            case 252 -> 39;
            case 253 -> 203;
            case 254 -> 50;
            default -> 178;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14116;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   static enum l {
      B(),
      A(),
      Y(),
      i(),
      q;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[5];
         int var4 = 0;
         String var3 = "u \u00169\u0000\u0004q9\u0004;\u0007u \u00169\u0000K\u001d";
         int var5 = "u \u00169\u0000\u0004q9\u0004;\u0007u \u00169\u0000K\u001d".length();
         char var2 = 5;
         int var10 = -1;

         label53:
         while (true) {
            String var10000 = var3.substring(++var10, var10 + var2);
            int var10001 = -1;

            while (true) {
               char[] var22;
               label48: {
                  char[] var13 = var10000.toCharArray();
                  int var10003 = var13.length;
                  int var6 = 0;
                  var22 = var13;
                  int _vf_len_2 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 38;
                        case 1 -> 112;
                        case 2 -> 87;
                        case 3 -> 107;
                        case 4 -> 75;
                        case 5 -> 7;
                        default -> 88;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var30 = var22;
                     } else {
                        if (_vf_len_2 <= var6) {
                           break;
                        }

                        var30 = var22;
                        var10004 = var6;
                     }
                  }
               }

               String var37 = new String(var22).intern();
               switch (var10001) {
                  case 0:
                     var0[var4++] = var37;
                     if ((var10 += var2) >= var5) {





                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "v5\u0003*\u0007\u0005c=\u0015.\u0019";
                     var5 = "v5\u0003*\u0007\u0005c=\u0015.\u0019".length();
                     var2 = 5;
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }
}
