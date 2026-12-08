package dev.purxiy.features.haze;

import java.util.List;
import javax.annotation.Nullable;

public final class HazeCustom {
   public static final HazeCustom x;
   public static final HazeCustom d;
   public static final HazeCustom t;
   public static final HazeCustom a;
   public static final HazeCustom k;
   public static final HazeCustom j;
   public static final HazeCustom Y;
   public static final String S;
   private static final String s;
   static final List<HazeCustom> U;
   @Nullable
   private static volatile HazeCustom i;
   private static volatile int g;
   public final String p;
   public final int R;
   public final int c;
   public final int r;
   public final float L;
   public final int E;
   public final int N;
   public final int n;
   public final String T;
   public static int G;
   private static final String[] b;
   private static final String[] e;
   private static final long[] f;
   private static final Integer[] h;

   private HazeCustom(String var1, int var2, int var3, int var4, float var5, int var6, int var7, int var8, String var9) {
      this.p = var1;
      this.R = var2;
      this.c = var3;
      this.r = var4;
      this.L = var5;
      this.E = var6;
      this.N = var7;
      this.n = var8;
      this.T = var9;
   }

   public static String[] names() {
      String[] var2 = new String[U.size() + 1];

      for (int var3 = 0; var3 < U.size(); var3++) {
         var2[var3] = U.get(var3).p;
      }

      int var10001 = U.size();
      var2[var10001] = "Custom";
      return var2;
   }

   public static HazeCustom byName(String var0, int var1) {

      for (HazeCustom var5 : U) {
         if (var5.p.equals(var0)) {
            return var5;
         }
      }

      return "Custom".equals(var0) ? from(var1) : x;
   }

   public static HazeCustom from(int var0) {
      long var1 = 51931452176569L;
      long var3 = var1 ^ 32326474043371L;
      HazeCustom var5 = i;
      if (var5 != null && g == (var0 & 16777215)) {
         return var5;
      } else {
         HazeCustom var6 = l(var3, var0 & 16777215);
         g = var0 & 16777215;
         i = var6;
         return var6;
      }
   }

   private static HazeCustom l(long var0, int var2) {
      float[] var3 = lch(var2);
      float var4 = Math.clamp(var3[0], 0.62F, 0.9F);
      float var5 = Math.min(var3[1], 0.16F);
      float var6 = var3[2];
      int var7 = fromLch(var4, var5, var6);
      int var8 = fromLch(Math.min(var4 + 0.03F, 0.92F), var5 * 0.85F, var6 + 28.0F);
      int var9 = fromLch(Math.min(var4 + 0.02F, 0.92F), var5 * 0.9F, var6 - 32.0F);
      int var10 = fromLch(0.95F, var5 * 0.25F, var6);
      int var10000 = fromLch(0.84F, var5 * 0.8F, var6);
      short var10001 = 4437;
      long var10002 = 6340108243336237689L ^ var0;
      int var11 = mix(var10000, 16756848, 0.5F);
      int var12 = fromLch(0.2F, var5 * 0.45F, var6);
      int var13 = 1547543490 - (char)-28746;
      return new HazeCustom("Custom", var7, var8, var9, 0.5F, var10, var11, var12, "Your own colour; the rest of the haze is drawn from it");
   }

   static float channel(int var0, int var1) {
      return (float)(var0 >> 16 - 8 * var1 & 0xFF) / 255.0F;
   }

   static int mix(int var0, int var1, float var2) {
      long var3 = 128629960391484L;
      long var5 = var3 ^ 56782222095086L;
      long var7 = var3 ^ 28461976167745L;
      float[] var9 = o(var0, var5);
      float[] var10 = o(var1, var5);
      return J(var9[0] + (var10[0] - var9[0]) * var2, var9[1] + (var10[1] - var9[1]) * var2, var7, var9[2] + (var10[2] - var9[2]) * var2);
   }

   static float[] lch(int var0) {
      long var1 = 6255589808865L;
      long var3 = var1 ^ 73564820640563L;
      float[] var5 = o(var0, var3);
      float var6 = (float)Math.toDegrees(Math.atan2((double)var5[2], (double)var5[1]));
      return new float[]{var5[0], (float)Math.hypot((double)var5[1], (double)var5[2]), var6 < 0.0F ? var6 + 360.0F : var6};
   }

   static int fromLch(float var0, float var1, float var2) {
      long var3 = 120540260001955L;
      long var5 = var3 ^ 44753871532027L;
      long var7 = var3 ^ 821840508638L;
      float var9 = (float)Math.cos(Math.toRadians((double)var2));
      float var10 = (float)Math.sin(Math.toRadians((double)var2));
      float var11 = 0.0F;
      float var12 = var1;
      if (!w(var0, var1 * var9, var5, var1 * var10)) {
         for (int var13 = 0; var13 < 14; var13++) {
            float var14 = (var11 + var12) * 0.5F;
            if (w(var0, var14 * var9, var5, var14 * var10)) {
               var11 = var14;
            } else {
               var12 = var14;
            }
         }

         var1 = var11;
      }

      return J(var0, var1 * var9, var7, var1 * var10);
   }

   private static boolean w(float var0, float var1, long var2, float var4) {
      float[] var6 = k(var0, var1, var4);
      float[] var7 = var6;
      int var8 = var6.length;
      boolean var5 = false;
      int var9 = 0;

      while (true) {
         if (var9 < var8) {
            float var10 = var7[var9];
            float var11;
            int var10000 = (var11 = var10 - -1.0E-4F) == 0.0F ? 0 : (var11 < 0.0F ? -1 : 1);
            boolean var10001 = var5;
            if (var2 >= 0L) {
               if (var5) {
                  return var10000 != 0;
               }

               var10001 = var5;
            }

            if (var10001) {
               return var10000 != 0;
            }

            if (var10000 < 0) {
               break;
            }

            float var12;
            var10000 = (var12 = var10 - 1.0001F) == 0.0F ? 0 : (var12 < 0.0F ? -1 : 1);
            if (var5) {
               return var10000 != 0;
            }

            if (var10000 > 0) {
               break;
            }

            var9++;
            if (!var5) {
               continue;
            }
         }

         return true;
      }

      return false;
   }

   private static float P(int var0, long var1) {
      float var4 = (float)var0 / 255.0F;
      boolean var3 = false;
      float var10000 = var4;
      if (!var3) {
         float var10001 = 0.04045F;
         if (var1 >= 1L) {
            if (var4 <= 0.04045F) {
               return var4 / 12.92F;
            }

            var10000 = var4 + 0.055F;
            var10001 = 1.055F;
         }

         var10000 /= var10001;
      }

      return (float)Math.pow((double)var10000, 2.4F);
   }

   private static int G(float var0, long var1) {
      float var6;
      label18: {
         float var4 = Math.clamp(var0, 0.0F, 1.0F);
         boolean var3 = false;
         var6 = var4;
         if (!var3) {
            float var10001 = 0.0031308F;
            if (var1 > 0L) {
               if (var4 <= 0.0031308F) {
                  var6 = var4 * 12.92F;
                  break label18;
               }

               var6 = 1.055F;
               var10001 = (float)Math.pow((double)var4, 0.41666666F);
            }

            var6 *= var10001;
         }

         var6 -= 0.055F;
      }

      float var5 = var6;
      return Math.round(Math.clamp(var5, 0.0F, 1.0F) * 255.0F);
   }

   private static float[] o(int var0, long var1) {
      long var3 = var1 ^ 118782791385436L;
      short var10001 = 10796;
      long var10002 = 7477582456262104963L ^ var1;
      int var10000 = var0 >> 16;
      var10001 = 9935;
      var10002 = 2989135808444996449L ^ var1;
      float var5 = P(var10000 & 0xFF, var3);
      var10001 = 28010;
      var10002 = 4475930986991636674L ^ var1;
      var10000 = var0 >> 8;
      var10001 = 7676;
      var10002 = 9001010040393441366L ^ var1;
      float var6 = P(var10000 & 0xFF, var3);
      var10001 = 7676;
      var10002 = 9001010040393441366L ^ var1;
      float var7 = P(var0 & 0xFF, var3);
      float var8 = (float)Math.cbrt((double)(0.41222146F * var5 + 0.53633255F * var6 + 0.051445995F * var7));
      float var9 = (float)Math.cbrt((double)(0.2119035F * var5 + 0.6806995F * var6 + 0.10739696F * var7));
      float var10 = (float)Math.cbrt((double)(0.08830246F * var5 + 0.28171885F * var6 + 0.6299787F * var7));
      return new float[]{
         0.21045426F * var8 + 0.7936178F * var9 - 0.004072047F * var10,
         1.9779985F * var8 - 2.4285922F * var9 + 0.4505937F * var10,
         0.025904037F * var8 + 0.78277177F * var9 - 0.80867577F * var10
      };
   }

   private static float[] k(float var0, float var1, float var2) {
      float var3 = var0 + 0.39633778F * var1 + 0.21580376F * var2;
      float var4 = var0 - 0.105561346F * var1 - 0.06385417F * var2;
      float var5 = var0 - 0.08948418F * var1 - 1.2914855F * var2;
      var3 = var3 * var3 * var3;
      var4 = var4 * var4 * var4;
      var5 = var5 * var5 * var5;
      return new float[]{
         4.0767417F * var3 - 3.3077116F * var4 + 0.23096994F * var5,
         -1.268438F * var3 + 2.6097574F * var4 - 0.34131938F * var5,
         -0.0041960864F * var3 - 0.7034186F * var4 + 1.7076147F * var5
      };
   }

   private static int J(float var0, float var1, long var2, float var4) {
      long var5 = var2 ^ 36511735228801L;
      float[] var7 = k(var0, var1, var4);
      int var10000 = G(var7[0], var5);
      int var10001 = 24681;
      long var10002 = 9114636887263382123L ^ var2;
      var10000 <<= 16;
      var10001 = G(var7[1], var5);
      short var10 = 15142;
      long var10003 = 2938474362410127648L ^ var2;
      return var10000 | var10001 << 8 | G(var7[2], var5);
   }
   static {
      long var13 = 6076425347080L;
      String[] var11 = new String[19];
      int var9 = 0;
      String var8 = "i^\u0012:\u0001_\u0005\u0007Ñ.Av(\u009dº\u0090ç\u0081ÿF\u0012\u001f¦&¯bM\u0086\u001b\u008f\u00037\u0082\u0012Ej\u0080²\u001cÝï\u0095s\u0099¯GÞ\u0098*\u0018w\u0090ü\u0004¢Ç¹\u0096\u0006n\u000b±\u008bI\u001d6m³ÍØsÇ\u0006W\u009eMÆûºÐä\u001dçÕ\u0081ªN\u00ado\u009d\u000e¿Û\u008e\u009aèxÜ{µ\u0011êí/C\u0083\u00832e(\u0080x\u0098E~.y\u0000Øa1/Å\bÖ¿\u008f\u0013ÿR°ó²\u0018ö\n\u0010¥ÄÈ\u0007\r $5[ÍÔAMìM<Ô\u0080«\u001aw\u0097\u001bÃ©éSõ\u0007°;\u0006K\u0004ÛEw\u00116Lréà÷À\u0096·\u008cQ\u0084xò í\u0013Æ\u0014¥\u0092Êªÿ}\u001c£\u0099\rÒ\u0098qÒZt5Òi(Óc\u0091.'«È\b\u0091K_ï]8\\f\u0006¹û\u0007\u0089\u0017×7\u0082Nha¶) vÜ&ã0¾°±s<Yó|(\u0091±y\u0088s©\u001f_\u0087\u0014ï¬Ø\u008bw\u0097ß-\u0090\u001aê\u0094\u0099v\u0092³UG êÀ¨%Ê-\u007f\u0000G~Åá×@\n04L«)|ëk¨\nð'ùb¸×kÿw\u009a¡0TfuAH}\u0087¨\u00936\u009f%Ùà(ºÀ\u0018åg=´Á\u0092-_xÝûµ\u0015ô~Îo<ã\u008d75Ó-n®q Ã\býx^2á\b\")¼\"Ä5*N(¨«\u009e\u0094a\u008c\\ñÂ¢È.q\u0018¬x¹Üåÿ®óúpM c\u008ed!\u0000<\u001aS\u0006\u009c\u0099¬ÂÖ@\u0006<-¸TT\u0092\u0005â¹ø\u0007\u0089";
      int var10 = "i^\u0012:\u0001_\u0005\u0007Ñ.Av(\u009dº\u0090ç\u0081ÿF\u0012\u001f¦&¯bM\u0086\u001b\u008f\u00037\u0082\u0012Ej\u0080²\u001cÝï\u0095s\u0099¯GÞ\u0098*\u0018w\u0090ü\u0004¢Ç¹\u0096\u0006n\u000b±\u008bI\u001d6m³ÍØsÇ\u0006W\u009eMÆûºÐä\u001dçÕ\u0081ªN\u00ado\u009d\u000e¿Û\u008e\u009aèxÜ{µ\u0011êí/C\u0083\u00832e(\u0080x\u0098E~.y\u0000Øa1/Å\bÖ¿\u008f\u0013ÿR°ó²\u0018ö\n\u0010¥ÄÈ\u0007\r $5[ÍÔAMìM<Ô\u0080«\u001aw\u0097\u001bÃ©éSõ\u0007°;\u0006K\u0004ÛEw\u00116Lréà÷À\u0096·\u008cQ\u0084xò í\u0013Æ\u0014¥\u0092Êªÿ}\u001c£\u0099\rÒ\u0098qÒZt5Òi(Óc\u0091.'«È\b\u0091K_ï]8\\f\u0006¹û\u0007\u0089\u0017×7\u0082Nha¶) vÜ&ã0¾°±s<Yó|(\u0091±y\u0088s©\u001f_\u0087\u0014ï¬Ø\u008bw\u0097ß-\u0090\u001aê\u0094\u0099v\u0092³UG êÀ¨%Ê-\u007f\u0000G~Åá×@\n04L«)|ëk¨\nð'ùb¸×kÿw\u009a¡0TfuAH}\u0087¨\u00936\u009f%Ùà(ºÀ\u0018åg=´Á\u0092-_xÝûµ\u0015ô~Îo<ã\u008d75Ó-n®q Ã\býx^2á\b\")¼\"Ä5*N(¨«\u009e\u0094a\u008c\\ñÂ¢È.q\u0018¬x¹Üåÿ®óúpM c\u008ed!\u0000<\u001aS\u0006\u009c\u0099¬ÂÖ@\u0006<-¸TT\u0092\u0005â¹ø\u0007\u0089"
         .length();
      char var7 = 6;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var37;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var12 = 0;
               var37 = var23;
               int _vf_len_1 = var10003;
               char[] var56;
               int var10004;
               if (var10003 <= 1) {
                  var56 = var23;
                  var10004 = var12;
               } else {
                  var37 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var56 = var23;
                  var10004 = var12;
               }

               while (true) {
                  var56[var10004] = (char)(var56[var10004] ^ switch (var12 % 7) {
                     case 0 -> 107;
                     case 1 -> 65;
                     case 2 -> 10;
                     case 3 -> 118;
                     case 4 -> 112;
                     case 5 -> 65;
                     default -> 53;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var56 = var37;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var56 = var37;
                     var10004 = var12;
                  }
               }
            }

            String var63 = new String(var37).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var63;
                  if ((var17 += var7) >= var10) {
                     b = var11;
                     e = new String[19];
                     int var19 = 953369425;
                     var10001 = 953363622;
                     int var43 = (int)var13;
                     s = "Your own colour; the rest of the haze is drawn from it";
                     int var20 = 953369433;
                     var10001 = 953366904;
                     int var44 = (int)var13;
                     S = "Custom";
                     long[] var4 = new long[7];
                     int var1 = 0;
                     String var2 = "ô§\u0000\u008fE\u0084õSìq\u0092tËÏ4\u000eg\u008d\u009fH£ÚòDÿÜo]Ø+~Ig\u001f\r\u008b:Õ¹\u0010";
                     int var3 = "ô§\u0000\u008fE\u0084õSìq\u0092tËÏ4\u000eg\u008d\u009fH£ÚòDÿÜo]Ø+~Ig\u001f\r\u008b:Õ¹\u0010".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var32 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var21 = var4;
                        var32 = var1++;
                        long var45 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var64 = -1;

                        while (true) {
                           long var74 = var45 ^ var13;
                           switch (var64) {
                              case 0:
                                 var21[var32] = var74;
                                 if (var0 >= var3) {
                                    f = var4;
                                    h = new Integer[7];
                                    int var47 = 953403180 - (char)-31794;
                                    int var66 = -953403180 - -25061;
                                    int var75 = (int)var13;
                                    x = new HazeCustom(
                                       "Rose",
                                       16753612,
                                       13808895,
                                       16761768,
                                       0.55F,
                                       16771312,
                                       16757390,
                                       2757936,
                                       "Soft pink, lilac far away and peach drifting through it"
                                    );
                                    int var48 = 953403180 - (char)-31788;
                                    int var67 = -953403180 - -((char)-30291);
                                    int var76 = (int)var13;
                                    d = new HazeCustom(
                                       "Lilac", 14066423, 12760575, 16758494, 0.55F, 16116991, 16758482, 1774901, "Purxiy's own lilac, with a blush of pink"
                                    );
                                    int var49 = 953403180 - (char)-31775;
                                    int var68 = 953403180 - (char)-29263;
                                    int var77 = (int)var13;
                                    t = new HazeCustom(
                                       "Peach",
                                       16760474,
                                       16766662,
                                       16752824,
                                       0.5F,
                                       16773854,
                                       16753766,
                                       2824212,
                                       "Warm apricot and cream, like a summer evening"
                                    );
                                    int var50 = 953403180 - (char)-31780;
                                    int var69 = -953403180 - -((char)-30649);
                                    int var78 = (int)var13;
                                    a = new HazeCustom(
                                       "Sunset", 16752318, 16762250, 16748166, 0.45F, 16770744, 16751196, 2888226, "Pink around you, gold towards the horizon"
                                    );
                                    int var51 = 953403180 - (char)-31790;
                                    int var70 = 953403180 - 18866;
                                    int var79 = (int)var13;
                                    k = new HazeCustom(
                                       "Mint", 10154196, 10673407, 13828030, 0.5F, 15794168, 16771256, 861218, "Cool mint and aqua, fresh as the morning"
                                    );
                                    int var52 = 953403180 - (char)-31773;
                                    int var71 = -953403180 - -((char)-31122);
                                    int var80 = (int)var13;
                                    j = new HazeCustom(
                                       "Ocean", 8830975, 9033721, 9235183, 0.5F, 15660287, 16765620, 988722, "Soft sky blue, turning to aqua in the distance"
                                    );
                                    int var53 = 953403180 - (char)-31793;
                                    int var72 = 953403180 - 24681;
                                    int var81 = (int)var13;
                                    Y = new HazeCustom(
                                       "Aurora",
                                       8843980,
                                       12096255,
                                       16750290,
                                       0.9F,
                                       15920383,
                                       16762068,
                                       924716,
                                       "Mint, violet and pink drifting through each other"
                                    );
                                    U = List.of(x, d, t, a, k, j, Y);
                                    break label70;
                                 }
                                 break;
                              default:
                                 var21[var32] = var74;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "¾Ä\u0099ÿÀÂï]Ý\u009b\u0085¼¡yIs";
                                 var3 = "¾Ä\u0099ÿÀÂï]Ý\u009b\u0085¼¡yIs".length();
                                 var0 = 0;
                           }

                           int var34 = var0;
                           var0 += 8;
                           var5 = var2.substring(var34, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var21 = var4;
                           var32 = var1++;
                           var45 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var64 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var63;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "S]R\u0003ñfJë\u0088.\u0007¯ë9×\u001dÌu\u001dtUîÎEÌCõ\u0006Å\u0019$YÿÀ\u0013\u0017\u001aÀ°d\u0002\u0087\u007f\u0083¦è\u0005}Hóýj";
                  var10 = "S]R\u0003ñfJë\u0088.\u0007¯ë9×\u001dÌu\u001dtUîÎEÌCõ\u0006Å\u0019$YÿÀ\u0013\u0017\u001aÀ°d\u0002\u0087\u007f\u0083¦è\u0005}Hóýj"
                     .length();
                  var7 = '.';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

}
