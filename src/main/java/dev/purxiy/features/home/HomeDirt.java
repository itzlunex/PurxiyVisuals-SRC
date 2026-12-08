package dev.purxiy.features.home;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1058;
import net.minecraft.class_1059;
import net.minecraft.class_10725;
import net.minecraft.class_11697;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import javax.annotation.Nullable;

final class HomeDirt {
   static final String[] b;
   static final String[] Y;
   private final Map<String, float[]> j;
   private final Map<String, float[]> W;
   float[] s;
   final float[] p;
   final Object d;
   private static final String[] a;
   private static final String[] c;
   private static final long[] e;
   private static final Integer[] f;

   private HomeDirt(long var1, class_1059 var3, @Nullable class_1059 var4, class_1059 var5) {
      super();

            float[] var18 = null;
      float[] var20 = null;
long var10001 = var1 ^ 10861824947541L;
      int var6 = (int)((var1 ^ 10861824947541L) >>> 48);
      int var7 = (int)((var1 ^ 10861824947541L) << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);

      this.j = new HashMap<>();
      this.W = new HashMap<>();
      this.d = key(var3);
      String[] var10 = b;
      int var11 = var10.length;
      boolean var9 = false;
      int var12 = 0;

      String[] var10000;
      while (true) {
         if (var12 < var11) {
            var10000 = var10;
            if (var9) {
               break;
            }

            String var13 = var10[var12];
            this.j.put(var13, g(var3.method_4608(class_2960.method_60656("block/" + var13))));
            var12++;
            if (!var9) {
               continue;
            }
         }

         var10 = Y;
         var10000 = var10;
         break;
      }

      var11 = var10000.length;
      var12 = 0;

      while (true) {
         if (var12 < var11) {
            String var16 = var10[var12];
            this.W.put(var16, g(var4.method_4608(class_2960.method_60656(var16))));
            if (var9) {
               break;
            }

            var12++;
            if (!var9) {
               continue;
            }
         }

         label35: {
            class_1059 var17 = var5;
            if (!var9) {
               if (var5 == null) {
                  var18 = new float[4];
                  break label35;
               }

               var17 = var5;
            }

            var18 = g(var17.method_4608(class_2960.method_60656(a(581819730 + (char)-27082, 581819730 + (char)-31512, (int)var1))));
         }

         this.s = var18;
         break;
      }

      label29: {
         class_1059 var19 = var5;
         if (!var9) {
            if (var5 == null) {
               var20 = new float[4];
               break label29;
            }

            var19 = var5;
         }

         String var10002 = n((char)var6, (short)var7, var8);
         int var21 = (int)var1;
         var20 = g(var19.method_4608(class_2960.method_60656("moon/" + var10002)));
      }

      this.p = var20;
   }

   @Nullable
   static HomeDirt read() {
      long var0 = 128790131342812L;
      long var2 = var0 ^ 84844539871653L;

      try {
         class_11697 var4 = class_310.method_1551().method_72703();
         class_1059 var5 = var4.method_73025(class_10725.field_56382);
         class_1059 var6 = var4.method_73025(class_10725.field_56389);
         class_1059 var7 = null;

         try {
            var7 = var4.method_73025(class_10725.field_63647);
         } catch (RuntimeException var9) {
         }

         return new HomeDirt(var2, var5, var6, var7);
      } catch (RuntimeException var10) {
         return null;
      }
   }

   static Object key(class_1059 var0) {
      return var0.method_4608(class_2960.method_60656("block/grass_block_top"));
   }

   float[] block(String var1) {
      float[] var4 = this.j.get(var1);
      float[] var10000;
      if (var4 != null) {
         var10000 = var4;
      } else {
         var10000 = this.j.get("dirt");
      }

      return var10000;
   }

   float[] particle(String var1) {
      float[] var4 = this.W.get(var1);
      float[] var10000;
      if (var4 != null) {
         var10000 = var4;
      } else {
         var10000 = this.W.get("glint");
      }

      return var10000;
   }

   private static float[] g(class_1058 var0) {
      return new float[]{var0.method_4594(), var0.method_4593(), var0.method_4577(), var0.method_4575()};
   }

   private static String n(char var0, short var1, int var2) {
      long var3 = (long)var0 << 48 | (long)var1 << 48 >>> 16 | (long)var2 << 32 >>> 32;
      double var5 = (double)System.currentTimeMillis() / 8.64E7 - 10962.76;
      double var7 = (var5 % 29.530588 + 29.530588) % 29.530588 / 29.530588;
      String[] var10000 = new String[a(12570, 5871484013837879799L ^ var3)];
      var10000[0] = a(-711316890 + -25563, -711316890 + -22229, (int)var3);
      var10000[1] = a(-711316890 + -25561, 711316890 + (char)-32337, (int)var3);
      var10000[2] = a(-711316890 + -25459, -711316890 + -18849, (int)var3);
      var10000[3] = a(-711316890 + -25510, -711316890 + -14722, (int)var3);
      var10000[4] = a(-711316890 + -25451, 711316890 + 22925, (int)var3);
      var10000[5] = a(-711316890 + -25570, -711316890 + -((char)-31431), (int)var3);
      var10000[a(21539, 4747732789490183375L ^ var3)] = a(-711316890 + -25548, 711316890 + (char)-29504, (int)var3);
      var10000[a(23244, 296144016181027363L ^ var3)] = a(-711316890 + -25468, -711316890 + -17207, (int)var3);
      String[] var9 = var10000;
      int var10 = (int)Math.floor(var7 * 8.0 + 0.5) % a(10587, 192885142521811381L ^ var3);
      return var10 == 0 ? a(-711316890 + -25569, 711316890 + 29364, (int)var3) : var9[var10];
   }
   static {
      long var13 = 31566760265351L;
      String[] var11 = new String[90];
      int var9 = 0;
      String var8 = "ÂÍZºG?1F\u009bøè\núVÉ7\u0005\u009a:¹â7\u000eF\u0081µ\u0000n5T0\u0087Ó£u\u001c{\b9\u000e¦Ç\t\u000e\u001dÝ\u000b\u0098t£\u001b\u0096vKS\u007fçÿ\b\u0097¥s²³ J\u0006\b«\u0090ô\u0014CtT\u0091\u0006Ø\bp¿zÖ\u0007ÜcðÒjr\u0097\t\u0082áÑ:ç±À-ß\u0004©µ°?\u0006ªÆ>f³ä\bÖm[«¶\u0083ên\u0011ì¹à\u0007ÄÕ\u0001,-Pö\u0013¶g\\;÷\u0006ÉJR÷>Õ\u000e?ÆííÂ-û5à¤+³\u008dØ\u0007o\u0089\u0086\u008f¤ÙO\u0004:\u0097tD\u0003\tª¹\nÀK\u009csªcZµÒÛ\u0006Øâ±Ï¹j\u0015í\u0012\u008eríX1ÉP\u0013F·9©\u0082×\bÜ\u0013C\u001c\f¸Û$K¸\u007f\u009b-\u0005\u008fì$\u0010X»\n)\u0019Ô\u0003>c®\u0094ãTþ\u008f¼\u0004Rg;Í\t8\u000f\u0086ç\r\n\u009dZu\b¤$\u0015\u0082\u007f¦ÓÍ\u0006óÃ\u0015ÆÖñ\u0007¼ã\u0095\u007f¾\u0087\u000e\u000b~\u001eÉú×zêók\u0003T\u0006ÃT\u00134\u0016«\u0005èÃ\u0014æÔ\u0006¢\u0082\u009eÉ!£\u0006fð§ \u0080>\t \u0093þÄB×5]n\u000eäÃ\u001d~~9ó~éI\rX\u009dw\u00073}U\u009f\u0096å^\u000f õ\b\u008bªáö¨Z\u0094\u0015^iõì\ft è0ù§\rS¹w³\u001f\t\u0016x¯7UÑUÈÂ\u000eh \u008c\u0002L¶µ\u0090/\u007f)vM\u001b\u000båÜG¥rqÀXòvq\u000b²ÔZ\u0085\u0081\nÂè\u009bÈ_\nP\u0082\bS\r\b~Â¥x\tûY\u0019\u001fÇBÜïS\bßOzï\u0092\u000bnr\bVe¬\u0080M\u0085#Ö\u0018\u0088\b\u0010_Z\u001akçn\u00955\u0084`\u0012\t!}\u0093\u000b&ô\u001d\u0081Ð\rú¼Û\u008dB¼GN{¢Á\u001a@\u0006\u007fI\u0084\u0097äÒ\b8D\u0086\u008e\r'\u009dþ\n.ÖDÜUm\u0096ëK\u0010\t\u0013SOÌ1¦¢\u0007ú\r+ûÒIhÊ[þ¯é\u001b\u0080Z\u000b\u0015àqJö\u0099*\u0097\\\u009d5\u0006è]\u001cðÍy\u0005\u008bOxwY\u000b@t\u0091\u0088¢Á\u0096\u0082zô`\u0006¨'~Z»d\u0015G0B\u0095Ç!Æàp¸!3èá ü\u0006ÞÔ³O\rLýº\u0099yÂûå\u0003þHà2\u0005mI4¬\u0007\r\u0017¢F¢ìL\u0003¨\u0091¼2*\u007f\u000e.\u0086AÊ\u0011T-L2\u000fv\u0090òn\u0005ùýÚ\\:\bùy¾)\nÓ}a\u000fSò`ksýÍ+=äùPô4_\u000eBNÌÓ w\u001b7ú\u008b\u0093è\u001aÈ\bÙ\u0003\u0004ç\u0012\u0094²\u0002\u0004æ\u0087\u00adÑ\rg¡[\u0002Y£bÝcqjÇÝ\u0004:?ñE\u0005\u0094\nÖ¼\u0011\fÊ\n£÷é±V\u0091Ò/Þ\u0014\u000f\u008e\u0087ÛÅ\u0004(#\u0091à³Bº\u0083i±\u000er\u0087RÅá(\u009f\u0095l°º1¿\u0088\u0004TH\u00121\r\u0017Tc\u008c±g\nªÒ>ô\u0089æ\f¹\u007f\u0080Ù\"Ø\u0012¶\u0080\u0082)ý\bïl|\u008bR\u0087ví\u0010AÙ\u008cÍµ¡(\u0015ô\u000b\u0088Üø2ö\u0093\n\u0003\"ñï¡\\4\"¥\u0087\u000f#¶e\u0088ôà¾¸Ô~bù\u008d»G\bm\u0088,\u0017X\u00147\u009a\u0006\u008an:s3B\rßb\u0083J6\u0099\u0000\u008e|\u0093§MÏ\u000baXGµ\u009cÃ\u0011\u0091PF\u0093\u000bÐ¤\u0018\u0097\u0010\u00940ÏS\u009dX";
      int var10 = "ÂÍZºG?1F\u009bøè\núVÉ7\u0005\u009a:¹â7\u000eF\u0081µ\u0000n5T0\u0087Ó£u\u001c{\b9\u000e¦Ç\t\u000e\u001dÝ\u000b\u0098t£\u001b\u0096vKS\u007fçÿ\b\u0097¥s²³ J\u0006\b«\u0090ô\u0014CtT\u0091\u0006Ø\bp¿zÖ\u0007ÜcðÒjr\u0097\t\u0082áÑ:ç±À-ß\u0004©µ°?\u0006ªÆ>f³ä\bÖm[«¶\u0083ên\u0011ì¹à\u0007ÄÕ\u0001,-Pö\u0013¶g\\;÷\u0006ÉJR÷>Õ\u000e?ÆííÂ-û5à¤+³\u008dØ\u0007o\u0089\u0086\u008f¤ÙO\u0004:\u0097tD\u0003\tª¹\nÀK\u009csªcZµÒÛ\u0006Øâ±Ï¹j\u0015í\u0012\u008eríX1ÉP\u0013F·9©\u0082×\bÜ\u0013C\u001c\f¸Û$K¸\u007f\u009b-\u0005\u008fì$\u0010X»\n)\u0019Ô\u0003>c®\u0094ãTþ\u008f¼\u0004Rg;Í\t8\u000f\u0086ç\r\n\u009dZu\b¤$\u0015\u0082\u007f¦ÓÍ\u0006óÃ\u0015ÆÖñ\u0007¼ã\u0095\u007f¾\u0087\u000e\u000b~\u001eÉú×zêók\u0003T\u0006ÃT\u00134\u0016«\u0005èÃ\u0014æÔ\u0006¢\u0082\u009eÉ!£\u0006fð§ \u0080>\t \u0093þÄB×5]n\u000eäÃ\u001d~~9ó~éI\rX\u009dw\u00073}U\u009f\u0096å^\u000f õ\b\u008bªáö¨Z\u0094\u0015^iõì\ft è0ù§\rS¹w³\u001f\t\u0016x¯7UÑUÈÂ\u000eh \u008c\u0002L¶µ\u0090/\u007f)vM\u001b\u000båÜG¥rqÀXòvq\u000b²ÔZ\u0085\u0081\nÂè\u009bÈ_\nP\u0082\bS\r\b~Â¥x\tûY\u0019\u001fÇBÜïS\bßOzï\u0092\u000bnr\bVe¬\u0080M\u0085#Ö\u0018\u0088\b\u0010_Z\u001akçn\u00955\u0084`\u0012\t!}\u0093\u000b&ô\u001d\u0081Ð\rú¼Û\u008dB¼GN{¢Á\u001a@\u0006\u007fI\u0084\u0097äÒ\b8D\u0086\u008e\r'\u009dþ\n.ÖDÜUm\u0096ëK\u0010\t\u0013SOÌ1¦¢\u0007ú\r+ûÒIhÊ[þ¯é\u001b\u0080Z\u000b\u0015àqJö\u0099*\u0097\\\u009d5\u0006è]\u001cðÍy\u0005\u008bOxwY\u000b@t\u0091\u0088¢Á\u0096\u0082zô`\u0006¨'~Z»d\u0015G0B\u0095Ç!Æàp¸!3èá ü\u0006ÞÔ³O\rLýº\u0099yÂûå\u0003þHà2\u0005mI4¬\u0007\r\u0017¢F¢ìL\u0003¨\u0091¼2*\u007f\u000e.\u0086AÊ\u0011T-L2\u000fv\u0090òn\u0005ùýÚ\\:\bùy¾)\nÓ}a\u000fSò`ksýÍ+=äùPô4_\u000eBNÌÓ w\u001b7ú\u008b\u0093è\u001aÈ\bÙ\u0003\u0004ç\u0012\u0094²\u0002\u0004æ\u0087\u00adÑ\rg¡[\u0002Y£bÝcqjÇÝ\u0004:?ñE\u0005\u0094\nÖ¼\u0011\fÊ\n£÷é±V\u0091Ò/Þ\u0014\u000f\u008e\u0087ÛÅ\u0004(#\u0091à³Bº\u0083i±\u000er\u0087RÅá(\u009f\u0095l°º1¿\u0088\u0004TH\u00121\r\u0017Tc\u008c±g\nªÒ>ô\u0089æ\f¹\u007f\u0080Ù\"Ø\u0012¶\u0080\u0082)ý\bïl|\u008bR\u0087ví\u0010AÙ\u008cÍµ¡(\u0015ô\u000b\u0088Üø2ö\u0093\n\u0003\"ñï¡\\4\"¥\u0087\u000f#¶e\u0088ôà¾¸Ô~bù\u008d»G\bm\u0088,\u0017X\u00147\u009a\u0006\u008an:s3B\rßb\u0083J6\u0099\u0000\u008e|\u0093§MÏ\u000baXGµ\u009cÃ\u0011\u0091PF\u0093\u000bÐ¤\u0018\u0097\u0010\u00940ÏS\u009dX"
         .length();
      char var7 = 11;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var8.substring(++var17, var17 + var7);
         int var10001 = -1;

         while (true) {
            char[] var35;
            label65: {
               char[] var23 = var10000.toCharArray();
               int var10003 = var23.length;
               int var12 = 0;
               var35 = var23;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var23;
                  var10004 = var12;
               } else {
                  var35 = var23;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var45 = var23;
                  var10004 = var12;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var12 % 7) {
                     case 0 -> 94;
                     case 1 -> 32;
                     case 2 -> 32;
                     case 3 -> 21;
                     case 4 -> 98;
                     case 5 -> 17;
                     default -> 19;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var45 = var35;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var45 = var35;
                     var10004 = var12;
                  }
               }
            }

            String var52 = new String(var35).intern();
            switch (var10001) {
               case 0:
                  var11[var9++] = var52;
                  if ((var17 += var7) >= var10) {
                     a = var11;
                     c = new String[90];
                     long[] var4 = new long[4];
                     int var1 = 0;
                     String var2 = "ü\u008d\u008a!E \u0086TÛ ªo&\u0018ãb";
                     int var3 = "ü\u008d\u008a!E \u0086TÛ ªo&\u0018ãb".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var30 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var30, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var30 = var1++;
                        long var41 = ((long)var5[0] & 255L) << 56
                           | ((long)var5[1] & 255L) << 48
                           | ((long)var5[2] & 255L) << 40
                           | ((long)var5[3] & 255L) << 32
                           | ((long)var5[4] & 255L) << 24
                           | ((long)var5[5] & 255L) << 16
                           | ((long)var5[6] & 255L) << 8
                           | (long)var5[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var131 = var41 ^ var13;
                           switch (var53) {
                              case 0:
                                 var19[var30] = var131;
                                 if (var0 >= var3) {
                                    e = var4;
                                    f = new Integer[4];
                                    String[] var20 = new String[49];
                                    int var55 = -1249359240 + -322;
                                    int var132 = -1249359240 - -11899;
                                    int var207 = (int)var13;
                                    var20[0] = "grass_block_top";
                                    int var56 = -1249359240 + -261;
                                    int var133 = -1249359240 - -3481;
                                    var207 = (int)var13;
                                    var20[1] = "grass_block_side";
                                    int var57 = -1249359240 + -301;
                                    int var134 = 1249359240 + 17931;
                                    var207 = (int)var13;
                                    var20[2] = "grass_block_side_overlay";
                                    int var58 = -1249359240 + -343;
                                    int var135 = 1249359240 + 1026;
                                    var207 = (int)var13;
                                    var20[3] = "dirt";
                                    int var59 = -1249359240 + -287;
                                    int var136 = 1249359240 + 268;
                                    var207 = (int)var13;
                                    var20[4] = "stone";
                                    int var60 = -1249359240 + -336;
                                    int var137 = 1249359240 - 422;
                                    var207 = (int)var13;
                                    var20[5] = "sand";
                                    int var61 = -1249359240 + -293;
                                    int var138 = -1249359240 - -5623;
                                    var207 = (int)var13;
                                    var20[6] = "gravel";
                                    int var62 = -1249359240 + -266;
                                    int var139 = -1249359240 - -6351;
                                    var207 = (int)var13;
                                    var20[7] = "clay";
                                    int var63 = -1249359240 + -255;
                                    int var140 = -1249359240 - -13116;
                                    var207 = (int)var13;
                                    var20[8] = "water_still";
                                    int var64 = -1249359240 + -256;
                                    int var141 = -1249359240 - -7718;
                                    var207 = (int)var13;
                                    var20[9] = "oak_log";
                                    int var65 = -1249359240 + -276;
                                    int var142 = -1249359240 + -13882;
                                    var207 = (int)var13;
                                    var20[10] = "oak_log_top";
                                    int var66 = -1249359240 + -297;
                                    int var143 = -1249359240 + -9458;
                                    var207 = (int)var13;
                                    var20[11] = "oak_leaves";
                                    int var67 = -1249359240 + -325;
                                    int var144 = 1249359240 - 7212;
                                    var207 = (int)var13;
                                    var20[12] = "oak_sapling";
                                    int var68 = -1249359240 + -316;
                                    int var145 = -1249359240 - -7402;
                                    var207 = (int)var13;
                                    var20[13] = "birch_log";
                                    int var69 = -1249359240 + -295;
                                    int var146 = 1249359240 + 330;
                                    var207 = (int)var13;
                                    var20[14] = "birch_log_top";
                                    int var70 = -1249359240 + -334;
                                    int var147 = 1249359240 + 10986;
                                    var207 = (int)var13;
                                    var20[15] = "birch_leaves";
                                    int var71 = -1249359240 + -342;
                                    int var148 = 1249359240 + 12811;
                                    var207 = (int)var13;
                                    var20[16] = "birch_sapling";
                                    int var72 = -1249359240 + -289;
                                    int var149 = 1249359240 + 14865;
                                    var207 = (int)var13;
                                    var20[17] = "cherry_log";
                                    int var73 = -1249359240 + -300;
                                    int var150 = 1249359240 - 8528;
                                    var207 = (int)var13;
                                    var20[18] = "cherry_log_top";
                                    int var74 = -1249359240 + -335;
                                    int var151 = -1249359240 - -3105;
                                    var207 = (int)var13;
                                    var20[19] = "cherry_leaves";
                                    int var75 = -1249359240 + -305;
                                    int var152 = -1249359240 + -5940;
                                    var207 = (int)var13;
                                    var20[20] = "cherry_sapling";
                                    int var76 = -1249359240 + -257;
                                    int var153 = 1249359240 + 14450;
                                    var207 = (int)var13;
                                    var20[21] = "spruce_log";
                                    int var77 = -1249359240 + -337;
                                    int var154 = 1249359240 + 14582;
                                    var207 = (int)var13;
                                    var20[22] = "spruce_log_top";
                                    int var78 = -1249359240 + -292;
                                    int var155 = 1249359240 + 10619;
                                    var207 = (int)var13;
                                    var20[23] = "spruce_leaves";
                                    int var79 = -1249359240 + -285;
                                    int var156 = 1249359240 - 3583;
                                    var207 = (int)var13;
                                    var20[24] = "spruce_sapling";
                                    int var80 = -1249359240 + -283;
                                    int var157 = 1249359240 + 27;
                                    var207 = (int)var13;
                                    var20[25] = "short_grass";
                                    int var81 = -1249359240 + -271;
                                    int var158 = -1249359240 + -15080;
                                    var207 = (int)var13;
                                    var20[26] = "tall_grass_bottom";
                                    int var82 = -1249359240 + -274;
                                    int var159 = 1249359240 + 6973;
                                    var207 = (int)var13;
                                    var20[27] = "tall_grass_top";
                                    int var83 = -1249359240 + -259;
                                    int var160 = 1249359240 - 1255;
                                    var207 = (int)var13;
                                    var20[28] = "fern";
                                    int var84 = -1249359240 + -340;
                                    int var161 = -1249359240 - -9055;
                                    var207 = (int)var13;
                                    var20[29] = "poppy";
                                    int var85 = -1249359240 + -309;
                                    int var162 = 1249359240 - 4920;
                                    var207 = (int)var13;
                                    var20[30] = "dandelion";
                                    int var86 = -1249359240 + -275;
                                    int var163 = 1249359240 - 13461;
                                    var207 = (int)var13;
                                    var20[31] = "cornflower";
                                    int var87 = -1249359240 + -294;
                                    int var164 = 1249359240 + 351;
                                    var207 = (int)var13;
                                    var20[32] = "azure_bluet";
                                    int var88 = -1249359240 + -298;
                                    int var165 = 1249359240 + 12424;
                                    var207 = (int)var13;
                                    var20[33] = "oxeye_daisy";
                                    int var89 = -1249359240 + -308;
                                    int var166 = 1249359240 + 18309;
                                    var207 = (int)var13;
                                    var20[34] = "allium";
                                    int var90 = -1249359240 + -280;
                                    int var167 = -1249359240 + -15174;
                                    var207 = (int)var13;
                                    var20[35] = "blue_orchid";
                                    int var91 = -1249359240 + -310;
                                    int var168 = 1249359240 + 1493;
                                    var207 = (int)var13;
                                    var20[36] = "lilac_bottom";
                                    int var92 = -1249359240 + -304;
                                    int var169 = 1249359240 + 2864;
                                    var207 = (int)var13;
                                    var20[37] = "lilac_top";
                                    int var93 = -1249359240 + -324;
                                    int var170 = -1249359240 + -3490;
                                    var207 = (int)var13;
                                    var20[38] = "rose_bush_bottom";
                                    int var94 = -1249359240 + -286;
                                    int var171 = 1249359240 - 3552;
                                    var207 = (int)var13;
                                    var20[39] = "rose_bush_top";
                                    int var95 = -1249359240 + -331;
                                    int var172 = 1249359240 - 10659;
                                    var207 = (int)var13;
                                    var20[40] = "peony_bottom";
                                    int var96 = -1249359240 + -306;
                                    int var173 = 1249359240 - 8957;
                                    var207 = (int)var13;
                                    var20[41] = "peony_top";
                                    int var97 = -1249359240 + -323;
                                    int var174 = 1249359240 + 3380;
                                    var207 = (int)var13;
                                    var20[42] = "sugar_cane";
                                    int var98 = -1249359240 + -302;
                                    int var175 = 1249359240 - 1761;
                                    var207 = (int)var13;
                                    var20[43] = "lily_pad";
                                    int var99 = -1249359240 + -262;
                                    int var176 = -1249359240 - -9496;
                                    var207 = (int)var13;
                                    var20[44] = "firefly_bush";
                                    int var100 = -1249359240 + -263;
                                    int var177 = 1249359240 - 6070;
                                    var207 = (int)var13;
                                    var20[45] = "firefly_bush_emissive";
                                    int var101 = -1249359240 + -341;
                                    int var178 = 1249359240 + 4901;
                                    var207 = (int)var13;
                                    var20[46] = "bush";
                                    int var102 = -1249359240 + -299;
                                    int var179 = -1249359240 - -5731;
                                    var207 = (int)var13;
                                    var20[47] = "pink_petals";
                                    int var103 = -1249359240 + -326;
                                    int var180 = 1249359240 - 10242;
                                    var207 = (int)var13;
                                    var20[48] = "leaf_litter";
                                    b = var20;
                                    String[] var21 = new String[26];
                                    int var104 = -1249359240 + -253;
                                    int var181 = 1249359240 + 10983;
                                    var207 = (int)var13;
                                    var21[0] = "glint";
                                    int var105 = -1249359240 + -312;
                                    int var182 = -1249359240 + -13770;
                                    var207 = (int)var13;
                                    var21[1] = "firefly";
                                    int var106 = -1249359240 + -290;
                                    int var183 = 1249359240 + 6270;
                                    var207 = (int)var13;
                                    var21[2] = "cherry_0";
                                    int var107 = -1249359240 + -339;
                                    int var184 = 1249359240 + 14130;
                                    var207 = (int)var13;
                                    var21[3] = "cherry_1";
                                    int var108 = -1249359240 + -321;
                                    int var185 = 1249359240 + 8220;
                                    var207 = (int)var13;
                                    var21[4] = "cherry_2";
                                    int var109 = -1249359240 + -250;
                                    int var186 = -1249359240 - -9836;
                                    var207 = (int)var13;
                                    var21[5] = "cherry_3";
                                    int var110 = -1249359240 + -272;
                                    int var187 = 1249359240 + 17019;
                                    var207 = (int)var13;
                                    var21[6] = "cherry_4";
                                    int var111 = -1249359240 + -278;
                                    int var188 = -1249359240 + -1585;
                                    var207 = (int)var13;
                                    var21[7] = "cherry_5";
                                    int var112 = -1249359240 + -273;
                                    int var189 = 1249359240 - 11645;
                                    var207 = (int)var13;
                                    var21[8] = "cherry_6";
                                    int var113 = -1249359240 + -333;
                                    int var190 = -1249359240 + -4302;
                                    var207 = (int)var13;
                                    var21[9] = "cherry_7";
                                    int var114 = -1249359240 + -279;
                                    int var191 = -1249359240 - -4568;
                                    var207 = (int)var13;
                                    var21[10] = "cherry_8";
                                    int var115 = -1249359240 + -303;
                                    int var192 = 1249359240 + 6492;
                                    var207 = (int)var13;
                                    var21[11] = "cherry_9";
                                    int var116 = -1249359240 + -251;
                                    int var193 = 1249359240 - 12418;
                                    var207 = (int)var13;
                                    var21[12] = "cherry_10";
                                    int var117 = -1249359240 + -267;
                                    int var194 = 1249359240 + 2962;
                                    var207 = (int)var13;
                                    var21[13] = "cherry_11";
                                    int var118 = -1249359240 + -249;
                                    int var195 = -1249359240 + -15735;
                                    var207 = (int)var13;
                                    var21[14] = "leaf_0";
                                    int var119 = -1249359240 + -265;
                                    int var196 = -1249359240 + -11393;
                                    var207 = (int)var13;
                                    var21[15] = "leaf_1";
                                    int var120 = -1249359240 + -270;
                                    int var197 = 1249359240 - 2857;
                                    var207 = (int)var13;
                                    var21[16] = "leaf_2";
                                    int var121 = -1249359240 + -307;
                                    int var198 = 1249359240 + 10536;
                                    var207 = (int)var13;
                                    var21[17] = "leaf_3";
                                    int var122 = -1249359240 + -254;
                                    int var199 = 1249359240 + 9073;
                                    var207 = (int)var13;
                                    var21[18] = "leaf_4";
                                    int var123 = -1249359240 + -328;
                                    int var200 = 1249359240 - 6810;
                                    var207 = (int)var13;
                                    var21[19] = "leaf_5";
                                    int var124 = -1249359240 + -282;
                                    int var201 = 1249359240 - 9730;
                                    var207 = (int)var13;
                                    var21[20] = "leaf_6";
                                    int var125 = -1249359240 + -315;
                                    int var202 = 1249359240 + 8357;
                                    var207 = (int)var13;
                                    var21[21] = "leaf_7";
                                    int var126 = -1249359240 + -277;
                                    int var203 = -1249359240 + -17438;
                                    var207 = (int)var13;
                                    var21[22] = "leaf_8";
                                    int var127 = -1249359240 + -291;
                                    int var204 = -1249359240 - -5222;
                                    var207 = (int)var13;
                                    var21[23] = "leaf_9";
                                    int var128 = -1249359240 + -260;
                                    int var205 = 1249359240 + 5649;
                                    var207 = (int)var13;
                                    var21[24] = "leaf_10";
                                    int var129 = -1249359240 + -268;
                                    int var206 = 1249359240 + 3136;
                                    var207 = (int)var13;
                                    var21[25] = "leaf_11";
                                    Y = var21;
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var30] = var131;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "\u009c\u0006ú\u0018\u0086Âm\u008fø9iy\u0082g\u001e\u0016";
                                 var3 = "\u009c\u0006ú\u0018\u0086Âm\u008fø9iy\u0082g\u001e\u0016".length();
                                 var0 = 0;
                           }

                           int var32 = var0;
                           var0 += 8;
                           var5 = var2.substring(var32, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var30 = var1++;
                           var41 = ((long)var5[0] & 255L) << 56
                              | ((long)var5[1] & 255L) << 48
                              | ((long)var5[2] & 255L) << 40
                              | ((long)var5[3] & 255L) << 32
                              | ((long)var5[4] & 255L) << 24
                              | ((long)var5[5] & 255L) << 16
                              | ((long)var5[6] & 255L) << 8
                              | (long)var5[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var7 = var8.charAt(var17);
                  break;
               default:
                  var11[var9++] = var52;
                  if ((var17 += var7) < var10) {
                     var7 = var8.charAt(var17);
                     continue label70;
                  }

                  var8 = "\u009f\u0096Däº\u007f\u0001Hä\u0006sb\u0005òÔp";
                  var10 = "\u009f\u0096Däº\u007f\u0001Hä\u0006sb\u0005òÔp".length();
                  var7 = '\t';
                  var17 = -1;
            }

            var10000 = var8.substring(++var17, var17 + var7);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 4067) & 65535;
      if (c[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 101;
            case 1 -> 0;
            case 2 -> 19;
            case 3 -> 78;
            case 4 -> 70;
            case 5 -> 86;
            case 6 -> 53;
            case 7 -> 120;
            case 8 -> 188;
            case 9 -> 28;
            case 10 -> 236;
            case 11 -> 146;
            case 12 -> 147;
            case 13 -> 235;
            case 14 -> 160;
            case 15 -> 150;
            case 16 -> 253;
            case 17 -> 137;
            case 18 -> 117;
            case 19 -> 56;
            case 20 -> 133;
            case 21 -> 213;
            case 22 -> 247;
            case 23 -> 152;
            case 24 -> 214;
            case 25 -> 65;
            case 26 -> 186;
            case 27 -> 92;
            case 28 -> 138;
            case 29 -> 255;
            case 30 -> 183;
            case 31 -> 228;
            case 32 -> 220;
            case 33 -> 12;
            case 34 -> 64;
            case 35 -> 199;
            case 36 -> 88;
            case 37 -> 8;
            case 38 -> 63;
            case 39 -> 167;
            case 40 -> 170;
            case 41 -> 230;
            case 42 -> 148;
            case 43 -> 116;
            case 44 -> 166;
            case 45 -> 105;
            case 46 -> 72;
            case 47 -> 158;
            case 48 -> 159;
            case 49 -> 193;
            case 50 -> 57;
            case 51 -> 211;
            case 52 -> 35;
            case 53 -> 100;
            case 54 -> 106;
            case 55 -> 68;
            case 56 -> 227;
            case 57 -> 185;
            case 58 -> 96;
            case 59 -> 189;
            case 60 -> 82;
            case 61 -> 169;
            case 62 -> 179;
            case 63 -> 174;
            case 64 -> 104;
            case 65 -> 32;
            case 66 -> 226;
            case 67 -> 15;
            case 68 -> 165;
            case 69 -> 25;
            case 70 -> 33;
            case 71 -> 119;
            case 72 -> 171;
            case 73 -> 244;
            case 74 -> 207;
            case 75 -> 54;
            case 76 -> 27;
            case 77 -> 224;
            case 78 -> 1;
            case 79 -> 7;
            case 80 -> 242;
            case 81 -> 6;
            case 82 -> 80;
            case 83 -> 142;
            case 84 -> 206;
            case 85 -> 5;
            case 86 -> 95;
            case 87 -> 31;
            case 88 -> 225;
            case 89 -> 251;
            case 90 -> 94;
            case 91 -> 2;
            case 92 -> 39;
            case 93 -> 13;
            case 94 -> 110;
            case 95 -> 157;
            case 96 -> 16;
            case 97 -> 178;
            case 98 -> 241;
            case 99 -> 149;
            case 100 -> 36;
            case 101 -> 155;
            case 102 -> 124;
            case 103 -> 136;
            case 104 -> 109;
            case 105 -> 164;
            case 106 -> 22;
            case 107 -> 84;
            case 108 -> 231;
            case 109 -> 30;
            case 110 -> 73;
            case 111 -> 201;
            case 112 -> 11;
            case 113 -> 21;
            case 114 -> 69;
            case 115 -> 74;
            case 116 -> 210;
            case 117 -> 62;
            case 118 -> 85;
            case 119 -> 75;
            case 120 -> 93;
            case 121 -> 215;
            case 122 -> 51;
            case 123 -> 58;
            case 124 -> 40;
            case 125 -> 90;
            case 126 -> 254;
            case 127 -> 9;
            case 128 -> 192;
            case 129 -> 129;
            case 130 -> 97;
            case 131 -> 246;
            case 132 -> 245;
            case 133 -> 108;
            case 134 -> 243;
            case 135 -> 212;
            case 136 -> 153;
            case 137 -> 24;
            case 138 -> 46;
            case 139 -> 107;
            case 140 -> 55;
            case 141 -> 113;
            case 142 -> 250;
            case 143 -> 3;
            case 144 -> 38;
            case 145 -> 200;
            case 146 -> 127;
            case 147 -> 14;
            case 148 -> 126;
            case 149 -> 48;
            case 150 -> 37;
            case 151 -> 221;
            case 152 -> 240;
            case 153 -> 249;
            case 154 -> 67;
            case 155 -> 209;
            case 156 -> 198;
            case 157 -> 141;
            case 158 -> 144;
            case 159 -> 115;
            case 160 -> 175;
            case 161 -> 218;
            case 162 -> 229;
            case 163 -> 233;
            case 164 -> 173;
            case 165 -> 118;
            case 166 -> 204;
            case 167 -> 121;
            case 168 -> 114;
            case 169 -> 156;
            case 170 -> 205;
            case 171 -> 239;
            case 172 -> 180;
            case 173 -> 197;
            case 174 -> 131;
            case 175 -> 135;
            case 176 -> 102;
            case 177 -> 91;
            case 178 -> 81;
            case 179 -> 128;
            case 180 -> 223;
            case 181 -> 29;
            case 182 -> 23;
            case 183 -> 219;
            case 184 -> 49;
            case 185 -> 139;
            case 186 -> 234;
            case 187 -> 145;
            case 188 -> 47;
            case 189 -> 184;
            case 190 -> 34;
            case 191 -> 61;
            case 192 -> 248;
            case 193 -> 66;
            case 194 -> 176;
            case 195 -> 195;
            case 196 -> 181;
            case 197 -> 191;
            case 198 -> 17;
            case 199 -> 238;
            case 200 -> 143;
            case 201 -> 45;
            case 202 -> 203;
            case 203 -> 182;
            case 204 -> 217;
            case 205 -> 132;
            case 206 -> 154;
            case 207 -> 208;
            case 208 -> 187;
            case 209 -> 41;
            case 210 -> 134;
            case 211 -> 162;
            case 212 -> 177;
            case 213 -> 79;
            case 214 -> 99;
            case 215 -> 163;
            case 216 -> 98;
            case 217 -> 190;
            case 218 -> 4;
            case 219 -> 194;
            case 220 -> 222;
            case 221 -> 43;
            case 222 -> 52;
            case 223 -> 71;
            case 224 -> 130;
            case 225 -> 172;
            case 226 -> 140;
            case 227 -> 10;
            case 228 -> 87;
            case 229 -> 125;
            case 230 -> 151;
            case 231 -> 112;
            case 232 -> 60;
            case 233 -> 111;
            case 234 -> 168;
            case 235 -> 123;
            case 236 -> 20;
            case 237 -> 252;
            case 238 -> 161;
            case 239 -> 232;
            case 240 -> 83;
            case 241 -> 77;
            case 242 -> 18;
            case 243 -> 26;
            case 244 -> 216;
            case 245 -> 42;
            case 246 -> 103;
            case 247 -> 44;
            case 248 -> 196;
            case 249 -> 76;
            case 250 -> 202;
            case 251 -> 89;
            case 252 -> 237;
            case 253 -> 50;
            case 254 -> 122;
            default -> 59;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29121;
      if (f[var3] == null) {
         f[var3] = (int)(e[var3] ^ var1);
      }

      return f[var3];
   }
}
