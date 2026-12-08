package dev.purxiy.features.bokeh;

public enum BokehMode {
   O("Round", "Soft round discs, the classic creamy look."),
   e("Oval", "Tall ovals, as a cinema lens draws them."),
   C("Blades", "Six softly curved blades, like a stopped-down aperture."),
   p("Star", "Every light becomes a little Purxiy star."),
   o;

   public final String V;
   public final String r;
   public static boolean y;

   private BokehMode() {
      this("", "");
   }

   private BokehMode(String var3, String var4) {
      this.V = var3;
      this.r = var4;
   }

   public static String[] names() {
      BokehMode[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].V;
      }

      return var1;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String[] var0 = new String[15];
      int var4 = 0;
      String var3 = "su5\u007f\u0004[7Tp4\u007f\u0014A#Vy)\u007f\u0015X0Dy>sWX8Kym>WG%Ol=:\u0013\u00195Ok#\u007f\u0016D4Rh8-\u0012\u001a\u0006bp,;\u0012G(ej(-\u000e\u0014=I{%+WV4Cs :\u0004\u00140\u0000o\"9\u0003\u0014=Ih93\u0012\u00149E}?+Y\u0004oJ\f\u0013)ej(-\u000e\u0014=I{%+WV4Cs :\u0004\u00140\u0000p$+\u0003X4\u0000L8-\u000f](\u0000o9>\u0005\u001a\u0004oj,3\u0005hy,-\u0003\u0005rs81\u0013\u0004sh,-\u0005hY\f\r#*ss++WF>Ur)\u007f\u0013]\"Coa\u007f\u0003\\4\u0000\u007f!>\u0004G8C<.-\u0012U<Y<!0\u0018_\u007f\u0004sH\f\r\u0006bP\f\u001b2g";
      int var5 = "su5\u007f\u0004[7Tp4\u007f\u0014A#Vy)\u007f\u0015X0Dy>sWX8Kym>WG%Ol=:\u0013\u00195Ok#\u007f\u0016D4Rh8-\u0012\u001a\u0006bp,;\u0012G(ej(-\u000e\u0014=I{%+WV4Cs :\u0004\u00140\u0000o\"9\u0003\u0014=Ih93\u0012\u00149E}?+Y\u0004oJ\f\u0013)ej(-\u000e\u0014=I{%+WV4Cs :\u0004\u00140\u0000p$+\u0003X4\u0000L8-\u000f](\u0000o9>\u0005\u001a\u0004oj,3\u0005hy,-\u0003\u0005rs81\u0013\u0004sh,-\u0005hY\f\r#*ss++WF>Ur)\u007f\u0013]\"Coa\u007f\u0003\\4\u0000\u007f!>\u0004G8C<.-\u0012U<Y<!0\u0018_\u007f\u0004sH\f\r\u0006bP\f\u001b2g"
         .length();
      char var2 = '7';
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
                     case 0 -> 32;
                     case 1 -> 28;
                     case 2 -> 77;
                     case 3 -> 95;
                     case 4 -> 119;
                     case 5 -> 52;
                     default -> 81;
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





                     break label53;
                  }

                  var2 = var3.charAt(var10);
                  break;
               default:
                  if (var4 >= var0.length) {
                     break label53;
                  }
                  var0[var4++] = var37;
                  if ((var10 += var2) < var5) {
                     var2 = var3.charAt(var10);
                     continue label53;
                  }

                  var3 = "rS\u0018\u00113(t}!3W['Ap>sWU\"\u0000}m<\u001eZ4M}m3\u0012Z\"\u0000x?>\u0000GqTt(2Y";
                  var5 = "rS\u0018\u00113(t}!3W['Ap>sWU\"\u0000}m<\u001eZ4M}m3\u0012Z\"\u0000x?>\u0000GqTt(2Y".length();
                  var2 = 5;
                  var10 = -1;
            }

            var10000 = var3.substring(++var10, var10 + var2);
            var10001 = 0;
         }
      }
   }
}
