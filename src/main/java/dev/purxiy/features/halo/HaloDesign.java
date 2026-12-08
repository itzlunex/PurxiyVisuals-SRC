package dev.purxiy.features.halo;

public enum HaloDesign {
   o("Seraph", "Celestial", "A ring of soft light, your colour glowing round it", -924417, 0.0F, 0.0F, 0.0F),
   v("Sigil", "Arcane", "Two rings of light, the outer one broken into arcs that turn slowly", -3561473, 0.0F, 0.0F, 0.0F),
   C("Crown", "Royal", "Spires of light rise from the ring, a wave of light running round", -7512, 0.0F, 0.0F, 2.6F),
   W("Stardust", "Cosmic", "A band of tiny stars drifting round your head, twinkling", -4597761, 0.0F, 0.8F, 0.8F),
   L("Eclipse", "Shadow", "A dark ring, light spilling round its edge", -6521857, 0.0F, 0.15F, 0.3F),
   m;

   public final String U;
   public final String A;
   public final String f;
   public final int g;
   public final float Q;
   public final float n;
   public final float b;
   public static int O;
   private static final long a;

   private HaloDesign() {
      this("", "", "", 0, 0.0F, 0.0F, 0.0F);
   }

   private HaloDesign(String var3, String var4, String var5, int var6, float var7, float var8, float var9) {
      this.U = var3;
      this.A = var4;
      this.f = var5;
      this.g = var6;
      this.Q = var7;
      this.n = var8;
      this.b = var9;
   }

   public static String[] labels() {
      HaloDesign[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].U;
      }

      return var1;
   }

   public static HaloDesign byLabel(String var0) {
      for (HaloDesign var4 : values()) {
         if (var4.U.equals(var0)) {
            return var4;
         }
      }

      return o;
   }
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var7 = 71080522007117L;
      long var9 = (var7 ^ 11964502412601L) >>> 16;
      int var11 = (int)((var7 ^ 11964502412601L) << 48 >>> 48);
      String[] var0 = new String[24];
      int var4 = 0;
      String var3 = "\u0015\"9MY_C\u0012\u0010\u0004,{~B!\u0014Kco7@/\u0000\u0003x%7X.\u0002Kc|cI4G\u0004bl7N4\b\u0000ig7E(\u0013\u0004,heO5G\u001fdhc\f2\u0012\u0019b)d@)\u0010\u0007u\u0007\u0003$'EYDi\u0006\u0000\u0006\u0007`lyC\u0007G\b~htG#\u0003Kdh{CjG\u0002xz7\\/\u0002\biz7H4\u000e\rx`yKf\u0006\u001bm{c\u0000f\u0013\u0003i)u^#\u0006\u0000\u007f)dX/\u000b\u0007,n{C1\u000e\u0005k\u0005\u00055$[G\u0006\u0005\b\u0018a`t\b\u00153*^MB\u007f\u0012\t\u0005\u0002\u0007izcE'\u000b8\u0007G\tmgs\f)\u0001Kx`yUf\u0014\u001fm{d\f\"\u0015\u0002j}~B!G\u0019c|yHf\u001e\u0004y{7D#\u0006\u000f )c[/\t\u0000``yK\u0006\u0015\u0002\u0019my\u007f\u0006\u0004\u0015\u0004gly*\u0007G\u000fm{|\f4\u000e\u0005k%7@/\u0000\u0003x)d\\/\u000b\u0007egp\f4\b\u001ebm7E2\u0014KimpIA\u0015\u0017\u0002~ld\f)\u0001K``pD2G\u0019ezr\f \u0015\u0004a)cD#G\u0019egp\u0000f\u0006K{haIf\b\r,e~K.\u0013K~|yB/\t\f,{xY(\u0003\u0006\u0007\u0015\bmgr\u0005\u0015\u000e\fee\u0005\u0015.,EE\u0005\u0014\b\u0012me\u0006\u0000&'@LY\u0005\u0005\u0015\u0004{g2\u0007G\u0019egp\f)\u0001K\u007ffqXf\u000b\u0002kac\u0000f\u001e\u0004y{7O)\u000b\u0004y{7K*\b\u001cegp\f4\b\u001ebm7E2\u0006\u0015\u000f\nhf`";
      int var5 = "\u0015\"9MY_C\u0012\u0010\u0004,{~B!\u0014Kco7@/\u0000\u0003x%7X.\u0002Kc|cI4G\u0004bl7N4\b\u0000ig7E(\u0013\u0004,heO5G\u001fdhc\f2\u0012\u0019b)d@)\u0010\u0007u\u0007\u0003$'EYDi\u0006\u0000\u0006\u0007`lyC\u0007G\b~htG#\u0003Kdh{CjG\u0002xz7\\/\u0002\biz7H4\u000e\rx`yKf\u0006\u001bm{c\u0000f\u0013\u0003i)u^#\u0006\u0000\u007f)dX/\u000b\u0007,n{C1\u000e\u0005k\u0005\u00055$[G\u0006\u0005\b\u0018a`t\b\u00153*^MB\u007f\u0012\t\u0005\u0002\u0007izcE'\u000b8\u0007G\tmgs\f)\u0001Kx`yUf\u0014\u001fm{d\f\"\u0015\u0002j}~B!G\u0019c|yHf\u001e\u0004y{7D#\u0006\u000f )c[/\t\u0000``yK\u0006\u0015\u0002\u0019my\u007f\u0006\u0004\u0015\u0004gly*\u0007G\u000fm{|\f4\u000e\u0005k%7@/\u0000\u0003x)d\\/\u000b\u0007egp\f4\b\u001ebm7E2\u0014KimpIA\u0015\u0017\u0002~ld\f)\u0001K``pD2G\u0019ezr\f \u0015\u0004a)cD#G\u0019egp\u0000f\u0006K{haIf\b\r,e~K.\u0013K~|yB/\t\f,{xY(\u0003\u0006\u0007\u0015\bmgr\u0005\u0015\u000e\fee\u0005\u0015.,EE\u0005\u0014\b\u0012me\u0006\u0000&'@LY\u0005\u0005\u0015\u0004{g2\u0007G\u0019egp\f)\u0001K\u007ffqXf\u000b\u0002kac\u0000f\u001e\u0004y{7O)\u000b\u0004y{7K*\b\u001cegp\f4\b\u001ebm7E2\u0006\u0015\u000f\nhf`"
         .length();
      char var2 = 6;
      int var13 = -1;

      label53:
      while (true) {
         String var10000 = var3.substring(++var13, var13 + var2);
         int var10001 = -1;

         while (true) {
            char[] var26;
            label48: {
               char[] var16 = var10000.toCharArray();
               int var10003 = var16.length;
               int var6 = 0;
               var26 = var16;
               int _vf_len_1 = var10003;
               char[] var35;
               int var10004;
               if (var10003 <= 1) {
                  var35 = var16;
                  var10004 = var6;
               } else {
                  var26 = var16;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label48;
                  }

                  var35 = var16;
                  var10004 = var6;
               }

               while (true) {
                  var35[var10004] = (char)(var35[var10004] ^ switch (var6 % 7) {
                     case 0 -> 70;
                     case 1 -> 103;
                     case 2 -> 107;
                     case 3 -> 12;
                     case 4 -> 9;
                     case 5 -> 23;
                     default -> 44;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var35 = var26;
                  } else {
                     if (_vf_len_1 <= var6) {
                        break;
                     }

                     var35 = var26;
                     var10004 = var6;
                  }
               }
            }

            String var42 = new String(var26).intern();
            switch (var10001) {
               case 0:
                  var0[var4++] = var42;
                  if ((var13 += var2) >= var5) {
                     long var32 = -4050357102814444981L ^ var7;
                     byte var23 = -1;
                     a = var32;






                     break label53;
                  }

                  var2 = var3.charAt(var13);
                  break;
               default:
                  var0[var4++] = var42;
                  if ((var13 += var2) < var5) {
                     var2 = var3.charAt(var13);
                     continue label53;
                  }

                  var3 = "\u0003\u0004\u0007eydI\b\u0015\u0013\n~mb_2";
                  var5 = "\u0003\u0004\u0007eydI\b\u0015\u0013\n~mb_2".length();
                  var2 = 7;
                  var13 = -1;
            }

            var10000 = var3.substring(++var13, var13 + var2);
            var10001 = 0;
         }
      }
   }
}
