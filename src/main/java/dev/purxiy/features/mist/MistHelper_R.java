package dev.purxiy.features.mist;

import java.util.List;

public final class MistHelper_R {
   public static final MistHelper_R Q;
   public static final MistHelper_R r;
   public static final MistHelper_R J;
   public static final MistHelper_R y;
   static final List<MistHelper_R> l;
   public final String C;
   public final int N;
   public final int h;
   public final int I;
   public final int U;
   public final int p;
   public static boolean B;

   private MistHelper_R(String var1, int var2, int var3, int var4, int var5, int var6) {
      this.C = var1;
      this.N = var2;
      this.h = var3;
      this.I = var4;
      this.U = var5;
      this.p = var6;
   }

   public static String[] names() {
      return l.stream().map(var0 -> var0.C).toArray(String[]::new);
   }

   public static MistHelper_R byName(String var0) {
      for (MistHelper_R var2 : l) {
         if (var2.C.equals(var0)) {
            return var2;
         }
      }

      return Q;
   }

   static float channel(int var0, int var1) {
      return (float)(var0 >> 16 - 8 * var1 & 0xFF) / 255.0F;
   }
   static {
      String[] var0 = new String[4];
      int var4 = 0;
      String var3 = "Tk\u001f\u000b\u0016t\u0004Gq\u0018\u001b";
      int var5 = "Tk\u001f\u000b\u0016t\u0004Gq\u0018\u001b".length();
      char var2 = 6;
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
               int _vf_len_1 = var10003;
               char[] var30;
               int var10004;
               if (var10003 <= 1) {
                  var30 = var13;
                  var10004 = var6;
               } else {
                  var22 = var13;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label48;
                  }

                  var30 = var13;
                  var10004 = var6;
               }

               while (true) {
                  var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                     case 0 -> 21;
                     case 1 -> 30;
                     case 2 -> 107;
                     case 3 -> 126;
                     case 4 -> 123;
                     case 5 -> 26;
                     default -> 14;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var30 = var22;
                  } else {
                     if (_vf_len_1 <= var6) {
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
                     Q = new MistHelper_R(var0[0], 14077904, 16771272, 16759928, 922140, 16756832);
                     r = new MistHelper_R(var0[3], 13221350, 16510719, 16756944, 1183522, 16754376);
                     J = new MistHelper_R(var0[2], 13884130, 16776696, 16769206, 856861, 16761466);
                     y = new MistHelper_R(var0[1], 14468300, 16772582, 16755342, 1510936, 16752762);
                     l = List.of(Q, r, J, y);
                     break label53;
                  }

                  var2 = var3.charAt(var10);
                  break;
               default:
                  var0[var4++] = var37;
                  if ((var10 += var2) < var5) {
                     var2 = var3.charAt(var10);
                     continue label53;
                  }

                  var3 = "E{\n\f\u0017\u0005Yw\u0007\u001f\u0018";
                  var5 = "E{\n\f\u0017\u0005Yw\u0007\u001f\u0018".length();
                  var2 = 5;
                  var10 = -1;
            }

            var10000 = var3.substring(++var10, var10 + var2);
            var10001 = 0;
         }
      }
   }
}
