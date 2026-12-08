package dev.purxiy.features.wings;

import dev.purxiy.gfx.GfxHelper_L;

public enum WingDesign {
   r("Seraph", "Celestial", "Soft white feathers, your colour blushing in their tips", -1186561, true, false, false),
   b("Nocturne", "Shadow", "Night-black feathers, their edges lit like starlight", -6521857, true, false, false),
   p("Lumen", "Light", "Wings of light, a slow glow running through them", -2900737, true, false, true),
   d("Phoenix", "Flame", "Feathers of fire, from gold to rose, embers in their tips", -25506, false, false, false),
   Z;

   public final String x;
   public final String z;
   public final String Q;
   public final int H;
   public final boolean h;
   public final boolean w;
   public final boolean e;
   private static final int n;
   private static final long[] a;
   private static final Integer[] c;

   private WingDesign() {
      this("", "", "", 0, false, false, false);
   }

   private WingDesign(String var3, String var4, String var5, int var6, boolean var7, boolean var8, boolean var9) {
      this.x = var3;
      this.z = var4;
      this.Q = var5;
      this.H = var6;
      this.h = var7;
      this.w = var8;
      this.e = var9;
   }

   public static String[] labels() {
      WingDesign[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].x;
      }

      return var1;
   }

   public static WingDesign byLabel(String var0) {
      for (WingDesign var4 : values()) {
         if (var4.x.equals(var0)) {
            return var4;
         }
      }

      return r;
   }

   int feather(int var1, float var2, float var3, float var4, float var5, int var6) {
      long var7 = 125235670896248L;
      long var10001 = var7 ^ 59360005148923L;
      int var9 = (int)((var7 ^ 59360005148923L) >>> 32);
      int var10 = (int)((var7 ^ 59360005148923L) << 32 >>> 56);
      int var11 = (int)(var10001 << 40 >>> 40);
      var10001 = var7 ^ 40648110148620L;
      int var12 = (int)((var7 ^ 40648110148620L) >>> 48);
      int var13 = (int)((var7 ^ 40648110148620L) << 16 >>> 32);
      int var14 = (int)(var10001 << 48 >>> 48);
      long var15 = var7 ^ 5816040583302L;
      boolean var17 = var1 <= 2;
      float var18 = var17
         ? 0.78F + 0.22F * X(0.0F, (short)var12, var13, 0.45F, var3, (char)var14)
         : 0.86F + 0.14F * X(0.0F, (short)var12, var13, 0.6F, var3, (char)var14);
      switch (this) {
         case r:
            int var26 = GfxHelper_L.lerp(var6, -1, 0.42F);

            float var29 = X(0.42F, (short)var12, var13, 1.0F, var3, (char)var14) * switch (var1) {
               case 0 -> 0.72F;
               case 1 -> 0.5F;
               case 2 -> 0.38F;
               case 3 -> 0.2F;
               default -> 0.08F;
            } * (0.55F + 0.45F * var2);
            int var31 = GfxHelper_L.lerp(-776, var26, var29);
            return K(var31, var18 * (0.97F + 0.03F * var4), var15);
         case b:
            int var25 = GfxHelper_L.lerp(-15922666, GfxHelper_L.lerp(var6, -16777216, 0.78F), 0.55F);
            int var28 = GfxHelper_L.lerp(-14016192, GfxHelper_L.lerp(var6, -16777216, 0.45F), 0.4F);
            float var30 = 0.5F + 0.5F * (float)Math.sin((double)(var2 * 6.5F + var3 * 2.2F - var5 * 0.7F + var4 * 2.0F));
            int var22 = GfxHelper_L.lerp(var25, var28, 0.25F + 0.45F * var3 * (0.6F + 0.4F * var30));
            return K(var22, var18, var15);
         case p:
            int var24 = GfxHelper_L.lerp(-1, var6, 0.18F);
            return GfxHelper_L.withAlpha(var24, 0.2F + 0.1F * X(0.0F, (short)var12, var13, 0.4F, var3, (char)var14));
         case d:
            float var23 = Math.min(1.0F, var3 * 0.75F + var2 * 0.35F);
            int var27 = var23 < 0.5F ? GfxHelper_L.lerp(-9846, -28088, var23 / 0.5F) : GfxHelper_L.lerp(-28088, -49300, (var23 - 0.5F) / 0.5F);
            if (!var17) {
               var27 = GfxHelper_L.lerp(var27, -6232, 0.35F * (1.0F - var2));
            }

            return K(var27, 0.88F + 0.12F * var18, var15);
         case Z:
            float var19 = var2 * 1.1F + var3 * 0.7F + var5 * 0.08F + var4;
            int var20 = Y(var9, (byte)var10, var11, var19);
            int var21 = GfxHelper_L.lerp(GfxHelper_L.lerp(var6, -1, 0.3F), var20, 0.45F);
            return GfxHelper_L.withAlpha(var21, 0.42F + 0.4F * var3);
         default:
            return -776;
      }
   }

   int light(int var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      long var8 = 3321562811090L;
      long var10001 = var8 ^ 78199463236689L;
      int var10 = (int)((var8 ^ 78199463236689L) >>> 32);
      int var11 = (int)((var8 ^ 78199463236689L) << 32 >>> 56);
      int var12 = (int)(var10001 << 40 >>> 40);
      var10001 = var8 ^ 94677438400678L;
      int var13 = (int)((var8 ^ 94677438400678L) >>> 48);
      int var14 = (int)((var8 ^ 94677438400678L) << 16 >>> 32);
      int var15 = (int)(var10001 << 48 >>> 48);
      float var16 = var5 / 3.4F % 1.0F * 1.6F - 0.3F;
      float var17 = var2 * 0.82F + var3 * 0.18F;
      float var18 = (float)Math.exp((double)(-(var17 - var16) * (var17 - var16) / 0.018F));
      switch (this) {
         case r:
            int var25 = GfxHelper_L.lerp(var6, -1, 0.55F);
            return GfxHelper_L.withAlpha(var25, var7 * (0.16F + 0.5F * var18) * (0.6F + 0.4F * var3));
         case b:
            float var24 = (float)Math.pow(Math.max(0.0, Math.sin((double)(var5 * (0.9F + var4 * 1.3F) + var4 * 40.0F))), 24.0)
               * X(0.6F, (short)var13, var14, 1.0F, var3, (char)var15);
            int var27 = GfxHelper_L.lerp(var6, -1, 0.2F + 0.55F * var24 + 0.2F * var18);
            return GfxHelper_L.withAlpha(var27, Math.min(1.0F, var7 * (0.75F + 0.5F * var18 + 0.8F * var24)));
         case p:
            int var23 = GfxHelper_L.lerp(GfxHelper_L.lerp(-1, var6, 0.1F + 0.38F * var3 * var3), -1, 0.35F * var18);
            float var26 = 0.88F + 0.12F * (float)Math.sin((double)(var5 * 1.6F - var2 * 3.0F));
            float var21 = var1 <= 2 ? 1.0F : 0.85F;
            return GfxHelper_L.withAlpha(var23, Math.min(1.0F, (0.3F + 0.75F * var7) * var21 * (0.82F * var26 + 0.3F * var18)));
         case d:
            float var22 = 0.75F
               + 0.25F * (float)Math.sin((double)(var5 * 9.0F + var4 * 31.0F + var3 * 4.0F)) * (float)Math.sin((double)(var5 * 5.3F + var4 * 17.0F));
            int var20 = GfxHelper_L.lerp(-19641, -42436, var3);
            return GfxHelper_L.withAlpha(var20, var7 * (0.3F + 0.5F * X(0.45F, (short)var13, var14, 1.0F, var3, (char)var15)) * var22 + var7 * 0.3F * var18);
         case Z:
            int var19 = GfxHelper_L.lerp(Y(var10, (byte)var11, var12, var2 * 1.1F + var5 * 0.08F + var4 + 0.3F), -1, 0.5F);
            return GfxHelper_L.withAlpha(var19, Math.min(1.0F, var7 * (0.75F + 0.5F * var18)));
         default:
            return 0;
      }
   }

   private static int Y(int var0, byte var1, int var2, float var3) {
      long var4 = (long)var0 << 32 | (long)var1 << 56 >>> 32 | (long)var2 << 40 >>> 40;
      long var6 = var4 ^ 124868890705327L;
      float var8 = (var3 % 1.0F + 1.0F) % 1.0F * 6.0F;
      float var9 = B(Math.abs(var8 - 3.0F) - 1.0F, var6);
      float var10 = B(2.0F - Math.abs(var8 - 2.0F), var6);
      float var11 = B(2.0F - Math.abs(var8 - 4.0F), var6);
      return GfxHelper_L.argb(1.0F, 0.55F + 0.45F * var9, 0.55F + 0.45F * var10, 0.55F + 0.45F * var11);
   }

   private static int K(int var0, float var1, long var2) {
      int var10001 = 6616;
      long var10002 = 2274238121488023601L ^ var2;
      int var10000 = var0 & 0xFF000000;
      short var10 = 10014;
      long var10003 = 4621127636796063477L ^ var2;
      var10001 = var0 >> 16;
      short var11 = 21627;
      var10003 = 8878859109485956501L ^ var2;
      var10001 = Math.round((float)(var10001 & 0xFF) * var1);
      short var12 = 6405;
      var10003 = 6656268158370611437L ^ var2;
      var10000 |= var10001 << 16;
      short var13 = 3098;
      var10003 = 4854939622822188534L ^ var2;
      var10001 = var0 >> 8;
      short var14 = 5542;
      var10003 = 1875721544256883785L ^ var2;
      var10001 = Math.round((float)(var10001 & 0xFF) * var1);
      short var15 = 6438;
      var10003 = 598792824275239115L ^ var2;
      var10000 |= var10001 << 8;
      short var16 = 5542;
      var10003 = 1875721544256883785L ^ var2;
      return var10000 | Math.round((float)(var0 & 0xFF) * var1);
   }

   private static float X(float var0, short var1, int var2, float var3, float var4, char var5) {
      long var6 = (long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var5 << 48 >>> 48;
      long var8 = var6 ^ 106196185932120L;
      float var10 = B((var4 - var0) / (var3 - var0), var8);
      return var10 * var10 * (3.0F - 2.0F * var10);
   }

   private static float B(float var0, long var1) {
      boolean var3 = false;
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var13 = 133400628879994L;
      String[] var6 = new String[20];
      int var10 = 0;
      String var9 = "\u0007!\u0012\u0014\u0004\u0005\u0007\u000124$.\u001f<\u0016\u001fJ}}*'\f\bJmx%3\fQ\u001erp?t\f\u0019\u0003w|.&_\u0018\u0004:t=1\r\bJy~';\n\u0003\u0005\r\u00156#3\b\u0005;\u001c\u0005\u001fh\u007f.0\u001c=\u0011\u0016\u0019:~-t\u0013\u0018\rregt\u001eQ\u0019v~<t\u0018\u001d\u0005m19!\u0011\u001f\u0003tvk \u0017\u0003\u0005ov#t\u000b\u0019\u000fw\u0005\u0007=\u0018\u0019\u001e\u0005\r5\u0016\u0003\u0013\u0007\u001b<\u0010\u0014\u0004si\b\u0005\u001b<%?H_\u000e4\u0005=\u0018\u0019\u001e7s'5\u001c\u001aJ|t* \u0017\u0014\u0018i=k \u0017\u0014\u0003h1.0\u0018\u0014\u0019:}\" _\u001d\u0003qtk'\u000b\u0010\u0018vx,<\u000b\u0007\u001b\u001c04$SI7\u0018;\u0019\u0005Jmy\" \u001aQ\f\u007fp?<\u001a\u0003\u0019612;\n\u0003Jy~';\n\u0003Jx}>'\u0017\u0018\u0004}1\":_\u0005\u0002\u007fx9t\u000b\u0018\u001ai\t\b1\u0013\u0014\u0019nx*8\u0006\u00181\r\u0010\u001ar9\r1\u001e\u0005\u0002\u007fc8t\u0010\u0017J|x91SQ\fh~&t\u0018\u001e\u0006~1?;_\u0003\u0005itgt\u001a\u001c\b\u007fc8t\u0016\u001fJny.=\rQ\u001esa8\u0006\u0018<\u001e\u0015\u0005m\u0006\u0018\u0011-0:R";
      int var11 = "\u0007!\u0012\u0014\u0004\u0005\u0007\u000124$.\u001f<\u0016\u001fJ}}*'\f\bJmx%3\fQ\u001erp?t\f\u0019\u0003w|.&_\u0018\u0004:t=1\r\bJy~';\n\u0003\u0005\r\u00156#3\b\u0005;\u001c\u0005\u001fh\u007f.0\u001c=\u0011\u0016\u0019:~-t\u0013\u0018\rregt\u001eQ\u0019v~<t\u0018\u001d\u0005m19!\u0011\u001f\u0003tvk \u0017\u0003\u0005ov#t\u000b\u0019\u000fw\u0005\u0007=\u0018\u0019\u001e\u0005\r5\u0016\u0003\u0013\u0007\u001b<\u0010\u0014\u0004si\b\u0005\u001b<%?H_\u000e4\u0005=\u0018\u0019\u001e7s'5\u001c\u001aJ|t* \u0017\u0014\u0018i=k \u0017\u0014\u0003h1.0\u0018\u0014\u0019:}\" _\u001d\u0003qtk'\u000b\u0010\u0018vx,<\u000b\u0007\u001b\u001c04$SI7\u0018;\u0019\u0005Jmy\" \u001aQ\f\u007fp?<\u001a\u0003\u0019612;\n\u0003Jy~';\n\u0003Jx}>'\u0017\u0018\u0004}1\":_\u0005\u0002\u007fx9t\u000b\u0018\u001ai\t\b1\u0013\u0014\u0019nx*8\u0006\u00181\r\u0010\u001ar9\r1\u001e\u0005\u0002\u007fc8t\u0010\u0017J|x91SQ\fh~&t\u0018\u001e\u0006~1?;_\u0003\u0005itgt\u001a\u001c\b\u007fc8t\u0016\u001fJny.=\rQ\u001esa8\u0006\u0018<\u001e\u0015\u0005m\u0006\u0018\u0011-0:R"
         .length();
      char var8 = 5;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var9.substring(++var17, var17 + var8);
         int var10001 = -1;

         while (true) {
            char[] var35;
            label65: {
               char[] var22 = var10000.toCharArray();
               int var10003 = var22.length;
               int var12 = 0;
               var35 = var22;
               int _vf_len_1 = var10003;
               char[] var45;
               int var10004;
               if (var10003 <= 1) {
                  var45 = var22;
                  var10004 = var12;
               } else {
                  var35 = var22;
                  _vf_len_1 = var10003;
                  if (var10003 <= var12) {
                     break label65;
                  }

                  var45 = var22;
                  var10004 = var12;
               }

               while (true) {
                  var45[var10004] = (char)(var45[var10004] ^ switch (var12 % 7) {
                     case 0 -> 75;
                     case 1 -> 84;
                     case 2 -> 127;
                     case 3 -> 113;
                     case 4 -> 106;
                     case 5 -> 26;
                     default -> 17;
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
                  var6[var10++] = var52;
                  if ((var17 += var8) >= var11) {
                     long[] var4 = new long[8];
                     int var1 = 0;
                     String var2 = "²ºùJ\u0002{Lÿ\u008bf\u00ad\u0084AEâa\t(sÍðÑ\\yQ&\u0006ê\u000fOÜµ\u0086Vj2\n\u001b\u0011îËû¼b#GP2";
                     int var3 = "²ºùJ\u0002{Lÿ\u008bf\u00ad\u0084AEâa\t(sÍðÑ\\yQ&\u0006ê\u000fOÜµ\u0086Vj2\n\u001b\u0011îËû¼b#GP2".length();
                     int var0 = 0;

                     label44:
                     while (true) {
                        int var29 = var0;
                        var0 += 8;
                        byte[] var5 = var2.substring(var29, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var4;
                        var29 = var1++;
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
                           long var56 = var41 ^ var13;
                           switch (var53) {
                              case 0:
                                 var19[var29] = var56;
                                 if (var0 >= var3) {
                                    a = var4;
                                    c = new Integer[8];
                                    short var20 = 30057;
                                    n = -776;





                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var29] = var56;
                                 if (var0 < var3) {
                                    continue label44;
                                 }

                                 var2 = "@\u0093\u0094R\u001dôÉzÏr\u0014÷åG\\G";
                                 var3 = "@\u0093\u0094R\u001dôÉzÏr\u0014÷åG\\G".length();
                                 var0 = 0;
                           }

                           int var31 = var0;
                           var0 += 8;
                           var5 = var2.substring(var31, var0).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var4;
                           var29 = var1++;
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

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var6[var10++] = var52;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label70;
                  }

                  var9 = "\r8\u001e\u001c\u000f\u0003\r5\u001a";
                  var11 = "\r8\u001e\u001c\u000f\u0003\r5\u001a".length();
                  var8 = 5;
                  var17 = -1;
            }

            var10000 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

}
