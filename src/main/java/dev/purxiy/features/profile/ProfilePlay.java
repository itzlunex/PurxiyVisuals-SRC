package dev.purxiy.features.profile;

import com.google.gson.JsonObject;

public final class ProfilePlay {
   public double A;
   public double j;
   public double B;
   public double u;
   public double J;
   public double y;
   public double d;
   public int E;
   public int t;
   public int n;
   public int k;
   public int Y;
   public int g;
   public int L;
   public static int q;
   private static final String[] a;
   private static final String[] b;

   public double distance() {
      return this.j + this.B + this.u + this.J + this.y + this.d;
   }

   public int blocks() {
      return this.E + this.t;
   }

   public int allKills() {
      return this.k + this.Y;
   }

   public boolean isEmpty() {
      return this.A <= 0.0 && this.distance() <= 0.0 && this.blocks() == 0 && this.n == 0 && this.allKills() == 0 && this.g == 0 && this.L == 0;
   }

   public void add(ProfilePlay var1) {
      this.A = this.A + var1.A;
      this.j = this.j + var1.j;
      this.B = this.B + var1.B;
      this.u = this.u + var1.u;
      this.J = this.J + var1.J;
      this.y = this.y + var1.y;
      this.d = this.d + var1.d;
      this.E = this.E + var1.E;
      this.t = this.t + var1.t;
      this.n = this.n + var1.n;
      this.k = this.k + var1.k;
      this.Y = this.Y + var1.Y;
      this.g = this.g + var1.g;
      this.L = this.L + var1.L;
   }

   public ProfilePlay copy() {
      ProfilePlay var1 = new ProfilePlay();
      var1.add(this);
      return var1;
   }

   JsonObject save() {
      long var1 = 33316742583536L;
      long var3 = var1 ^ 46528592295209L;
      long var10001 = var1 ^ 98948911714018L;
      int var5 = (int)((var1 ^ 98948911714018L) >>> 32);
      int var6 = (int)((var1 ^ 98948911714018L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      JsonObject var8 = new JsonObject();
      int var9 = -681301860 - -23908;
      W(var8, "play", var3, this.A);
      int var10 = -681301860 - -23929;
      W(var8, "foot", var3, this.j);
      int var11 = -681301860 - -23909;
      W(var8, "sprint", var3, this.B);
      int var12 = -681301860 - -23915;
      W(var8, "swim", var3, this.u);
      int var13 = -681301860 - -23917;
      W(var8, "glide", var3, this.J);
      int var14 = -681301860 - -23918;
      W(var8, "ride", var3, this.y);
      int var15 = -681301860 - -23928;
      W(var8, "fly", var3, this.d);
      short var22 = (short)var6;
      char var35 = (char)var7;
      y(var8, var5, var22, var35, "broken", this.E);
      var22 = (short)var6;
      var35 = (char)var7;
      y(var8, var5, var22, var35, "placed", this.t);
      var22 = (short)var6;
      var35 = (char)var7;
      y(var8, var5, var22, var35, "hits", this.n);
      var22 = (short)var6;
      var35 = (char)var7;
      y(var8, var5, var22, var35, "kills", this.k);
      var22 = (short)var6;
      var35 = (char)var7;
      y(var8, var5, var22, var35, "mob_kills", this.Y);
      var22 = (short)var6;
      var35 = (char)var7;
      y(var8, var5, var22, var35, "deaths", this.g);
      var22 = (short)var6;
      var35 = (char)var7;
      y(var8, var5, var22, var35, "chat", this.L);
      return var8;
   }

   static ProfilePlay load(JsonObject var0) {
      ProfilePlay var3 = new ProfilePlay();
      var3.A = num(var0, "play");
      var3.j = num(var0, "foot");
      var3.B = num(var0, "sprint");
      var3.u = num(var0, "swim");
      var3.J = num(var0, "glide");
      var3.y = num(var0, "ride");
      var3.d = num(var0, "fly");
      var3.E = (int)num(var0, "broken");
      var3.t = (int)num(var0, "placed");
      var3.n = (int)num(var0, "hits");
      var3.k = (int)num(var0, "kills");
      var3.Y = (int)num(var0, "mob_kills");
      var3.g = (int)num(var0, "deaths");
      var3.L = (int)num(var0, "chat");
      return var3;
   }

   private static void W(JsonObject var0, String var1, long var2, double var4) {
      if (var4 > 0.0) {
         var0.addProperty(var1, (double)Math.round(var4 * 10.0) / 10.0);
      }
   }

   private static void y(JsonObject var0, int var1, short var2, char var3, String var4, int var5) {
      if (var5 > 0) {
         var0.addProperty(var4, var5);
      }
   }

   static double num(JsonObject var0, String var1) {
      try {
         return var0.has(var1) ? Math.max(0.0, var0.get(var1).getAsDouble()) : 0.0;
      } catch (RuntimeException var3) {
         return 0.0;
      }
   }
   static {
      String[] var5 = new String[28];
      int var3 = 0;
      String var2 = "\u009d·ã2\u0004\u0003ÜOy\u0006ð§\u001eP\u001c\u000e\u0006ßÊ¥(¤\u0002\u0006|¢¡°^J\u0004\"À]Ê\u0005êúþ)Æ\u0006\nC\u0089&,!\u0004ê>hÀ\u0006\u009a\u0098\rb±K\u0006\u0087!8j\u001a¨\t\u0014\u000eaïQL\u0011\n9\u0005PA!ó\u008e\u0004\u0091\u0080bÔ\u0006Ë\u009eW7\u0080º\u0004mâó7\u0004\u001d[ý\u0000\u0005ä¬?ãþ\u0005$\u009e¯\b_\u0004Ì\u0090\u0080À\u0003\u009cÞ\u0001\u0004\u0081½´²\t\u009b1\u0090\bo°Ö\u0095Á\u0004ö÷ëù\u0006\u0098§\u0013P½\u000e\u0004q#\u0001\u0086";
      int var4 = "\u009d·ã2\u0004\u0003ÜOy\u0006ð§\u001eP\u001c\u000e\u0006ßÊ¥(¤\u0002\u0006|¢¡°^J\u0004\"À]Ê\u0005êúþ)Æ\u0006\nC\u0089&,!\u0004ê>hÀ\u0006\u009a\u0098\rb±K\u0006\u0087!8j\u001a¨\t\u0014\u000eaïQL\u0011\n9\u0005PA!ó\u008e\u0004\u0091\u0080bÔ\u0006Ë\u009eW7\u0080º\u0004mâó7\u0004\u001d[ý\u0000\u0005ä¬?ãþ\u0005$\u009e¯\b_\u0004Ì\u0090\u0080À\u0003\u009cÞ\u0001\u0004\u0081½´²\t\u009b1\u0090\bo°Ö\u0095Á\u0004ö÷ëù\u0006\u0098§\u0013P½\u000e\u0004q#\u0001\u0086"
         .length();
      char var1 = 4;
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
               int _vf_len_1 = var10003;
               char[] var28;
               int var10004;
               if (var10003 <= 1) {
                  var28 = var11;
                  var10004 = var6;
               } else {
                  var20 = var11;
                  _vf_len_1 = var10003;
                  if (var10003 <= var6) {
                     break label47;
                  }

                  var28 = var11;
                  var10004 = var6;
               }

               while (true) {
                  var28[var10004] = (char)(var28[var10004] ^ switch (var6 % 7) {
                     case 0 -> 74;
                     case 1 -> 71;
                     case 2 -> 8;
                     case 3 -> 27;
                     case 4 -> 57;
                     case 5 -> 15;
                     default -> 118;
                  });
                  var6++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var28 = var20;
                  } else {
                     if (_vf_len_1 <= var6) {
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
                     b = new String[28];
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  if (var3 >= var5.length) {
                     a = var5;
                     b = new String[28];
                     break label52;
                  }
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "\"\u007fÀê\u0003â\u0091Î";
                  var4 = "\"\u007fÀê\u0003â\u0091Î".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

}
