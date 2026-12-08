package dev.purxiy.features.sky;

import java.util.Arrays;

public enum SkyMode {
   X("Galaxy", 0, 0, null),
   a("Aether", 2106411, 5068643, new SkyISO88591.x(12831186, 0.0F, 0.0F, 1.0F, 1.0F, 0.15F, 0.04F)),
   A("Nocturne", 2167601, 4533852, new SkyISO88591.x(8412316, 0.6F, 0.6F, 1.6F, 0.15F, 0.08F, 0.05F)),
   V("Amethyst", 2167352, 5652599, new SkyISO88591.x(12885759, 0.55F, 0.6F, 1.4F, 0.1F, 0.1F, 0.05F)),
   I("Opaline", 2174525, 5202286, new SkyISO88591.x(7686804, 0.3F, 0.6F, 1.5F, 0.1F, 0.08F, 0.05F)),
   H("Rain", 3161677, 8951458, new SkyISO88591.x(4016729, 0.0F, 0.0F, 3.6F, 0.25F, 0.06F, 0.04F)),
   t("Snow", 9149355, 14476778, new SkyISO88591.x(12899042, 0.0F, 0.0F, 2.0F, 0.2F, 0.06F, 0.03F)),
   Y;

   public final String K;
   final int Z;
   final int C;
   final SkyISO88591.x j;
   public static boolean n;
   private static final long[] b;
   private static final Integer[] c;

   private SkyMode() {
      this("", 0, 0, null);
   }

   private SkyMode(String var3, int var4, int var5, SkyISO88591.x var6) {
      this.K = var3;
      this.Z = var4;
      this.C = var5;
      this.j = var6;
   }

   static String[] names() {
      return Arrays.stream(values()).map(var0 -> var0.K).toArray(String[]::new);
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 7497393411051L;
      String[] var6 = new String[16];
      int var10 = 0;
      String var9 = "h\u0007H4\f\u0006\u0004{\u0003U2\bh/y\b!-e]\u0006n\u0003P=\u0011\r\u0004o+n\u0019\u0004{#u\u0012\u0007f\u0012]0\u0000\u001aS\bh\u000fY(\u0001\rE}\bg-\u007f\b<&xL\u0007f2}\u0010 :s\u0004z\fS+\u0006h'h\u0014,&\u0004o\u000bN9\bg\r_(\u001c\u0006Xl";
      int var11 = "h\u0007H4\f\u0006\u0004{\u0003U2\bh/y\b!-e]\u0006n\u0003P=\u0011\r\u0004o+n\u0019\u0004{#u\u0012\u0007f\u0012]0\u0000\u001aS\bh\u000fY(\u0001\rE}\bg-\u007f\b<&xL\u0007f2}\u0010 :s\u0004z\fS+\u0006h'h\u0014,&\u0004o\u000bN9\bg\r_(\u001c\u0006Xl"
         .length();
      char var8 = 6;
      int var18 = -1;

      label61:
      while (true) {
         String var10000 = var9.substring(++var18, var18 + var8);
         int var10001 = -1;

         while (true) {
            char[] var32;
            label56: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var12 = 0;
               var32 = var21;
               int _vf_len_1 = var10003;
               char[] var40;
               int var10004;
               if (var10003 <= 1) {
                  var40 = var21;
                  var10004 = var12;
               } else {
                  var32 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label56;
                  }

                  var40 = var21;
                  var10004 = var12;
               }

               while (true) {
                  var40[var10004] = (char)(var40[var10004] ^ switch (var12 % 7) {
                     case 0 -> 41;
                     case 1 -> 66;
                     case 2 -> 28;
                     case 3 -> 124;
                     case 4 -> 73;
                     case 5 -> 84;
                     default -> 22;
                  });
                  var12++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var40 = var32;
                  } else {
                     if (_vf_len_1 <= var12) {
                        break;
                     }

                     var40 = var32;
                     var10004 = var12;
                  }
               }
            }

            String var47 = new String(var32).intern();
            switch (var10001) {
               case 0:
                  var6[var10++] = var47;
                  if ((var18 += var8) >= var11) {
                     long[] var4 = new long[3];
                     int var1 = 0;
                     String var2 = "9´\\\\\u0088eä\u0006E\u0005\u0092\u0083Û8×Q]ñMè²e\u0007t";
                     int var3 = "9´\\\\\u0088eä\u0006E\u0005\u0092\u0083Û8×Q]ñMè²e\u0007t".length();
                     int var0 = 0;

                     do {
                        int var28 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var28, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var28 = var1++;
                        long var49 = (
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
                        byte var48 = -1;
                        var4[var28] = var49;
                     } while (var0 < var3);

                     b = var4;
                     c = new Integer[3];








                     break label61;
                  }

                  var8 = var9.charAt(var18);
                  break;
               default:
                  var6[var10++] = var47;
                  if ((var18 += var8) < var11) {
                     var8 = var9.charAt(var18);
                     continue label61;
                  }

                  var9 = "n#p\u001d1-\u0004z,s\u000b";
                  var11 = "n#p\u001d1-\u0004z,s\u000b".length();
                  var8 = 6;
                  var18 = -1;
            }

            var10000 = var9.substring(++var18, var18 + var8);
            var10001 = 0;
         }
      }
   }

}
