package dev.purxiy.features.profile;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

public final class ProfileStart {
   static final int J;
   static final int V;
   public final long X;
   public final String I;
   public final List<ProfileStart.u> l = new ArrayList<>();
   public final List<ProfileStart.d> w = new ArrayList<>();
   private int K;
   private static final String[] a;
   private static final String[] b;

   public ProfileStart(long var1, String var3) {
      this.X = var1;
      this.I = var3;
   }

   void add(String var1, float var2, float var3, int var4, boolean var5) {
      long var6 = 71907888080459L;
      long var8 = var6 ^ 131009165928069L;
      ProfileStart.u var10 = this.l.isEmpty() ? null : this.l.getLast();
      if (var10 == null || var5 || !var10.d.equals(var1)) {
         if (var10 != null && var10.size() < 2) {
            this.K = this.K - this.l.removeLast().size();
         }

         var10 = new ProfileStart.u(var1);
         this.l.add(var10);
      }

      var10.add(var2, var3, var4);
      this.K++;
      if (this.K > 6000) {
         for (ProfileStart.u var12 : this.l) {
            var12.halve();
         }

         this.K = this.j(var8);
      }

      while (this.l.size() > 400) {
         this.K = this.K - this.l.removeFirst().size();
      }
   }

   void mark(String var1, String var2, float var3, float var4, int var5) {
      if (this.w.size() < 256) {
         this.w.add(new ProfileStart.d(var1, var2, var3, var4, var5));
      }
   }

   public int points() {
      return this.K;
   }

   private int j(long var1) {
      int var4 = 0;
      Iterator var5 = this.l.iterator();
      byte var3 = 0;

      int var10000;
      while (true) {
         if (var5.hasNext()) {
            ProfileStart.u var6 = (ProfileStart.u)var5.next();
            var10000 = var4;
            if (var1 > 1L) {
               if (var3 != 0) {
                  break;
               }

               var4 += var6.size();
               var10000 = var3;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = var4;
         break;
      }

      return var10000;
   }

   public double length() {
      double var1 = 0.0;

      for (ProfileStart.u var4 : this.l) {
         var1 += var4.length();
      }

      return var1;
   }

   public int duration() {
      int var1 = 0;

      for (ProfileStart.u var3 : this.l) {
         if (var3.size() > 0) {
            var1 = Math.max(var1, var3.c.getInt(var3.size() - 1));
         }
      }

      return var1;
   }

   @Nullable
   public String mainDimension() {
      HashMap<String, double[]> var1 = new HashMap<>(4);

      for (ProfileStart.u var3 : this.l) {
         var1.computeIfAbsent(var3.d, var0 -> new double[1])[0] += var3.length() + 0.001 * (double)var3.size();
      }

      String var9 = null;
      double var10 = -1.0;

      for (ProfileStart.u var6 : this.l) {
         double var7 = ((double[])var1.get(var6.d))[0];
         if (var7 > var10) {
            var10 = var7;
            var9 = var6.d;
         }
      }

      return var9;
   }

   JsonObject save() {
      JsonObject var3 = new JsonObject();
      var3.addProperty("start", this.X);
      var3.addProperty("place", this.I);
      JsonArray var4 = new JsonArray();

      for (ProfileStart.u var6 : this.l) {
         if (var6.size() != 0) {
            JsonObject var7 = new JsonObject();
            var7.addProperty("dim", var6.d);
            JsonArray var8 = new JsonArray();

            for (int var9 = 0; var9 < var6.size(); var9++) {
               var8.add((double)Math.round(var6.D.getFloat(var9) * 10.0F) / 10.0);
               var8.add((double)Math.round(var6.j.getFloat(var9) * 10.0F) / 10.0);
               var8.add(var6.c.getInt(var9));
            }

            var7.add("p", var8);
            var4.add(var7);
         }
      }

      var3.add("segments", var4);
      JsonArray var10 = new JsonArray();

      for (ProfileStart.d var12 : this.w) {
         JsonObject var13 = new JsonObject();
         var13.addProperty("type", var12.type());
         var13.addProperty("dim", var12.dimension());
         var13.addProperty("x", (double)Math.round(var12.x() * 10.0F) / 10.0);
         var13.addProperty("z", (double)Math.round(var12.z() * 10.0F) / 10.0);
         var13.addProperty("t", var12.time());
         var10.add(var13);
      }

      var3.add("marks", var10);
      return var3;
   }

   @Nullable
   static ProfileStart load(JsonObject var0) {
      long var1 = 133307285253519L;
      long var3 = var1 ^ 87405462695233L;

      try {
         ProfileStart var10000 = null;
         long var10002 = var0.get("start").getAsLong();
         String var24;
         if (var0.has("place")) {
            var24 = var0.get("place").getAsString();
         } else {
            var24 = "";
         }

         var10000 = new ProfileStart(var10002, var24);
         ProfileStart var5 = var10000;
         int var20 = -90307230 + -8799;
         if (var0.has("segments")) {
            int var21 = -90307230 + -22339;

            for (JsonElement var7 : var0.getAsJsonArray("segments")) {
               JsonObject var8 = var7.getAsJsonObject();
               ProfileStart.u var9 = new ProfileStart.u(var8.get("dim").getAsString());
               JsonArray var10 = var8.getAsJsonArray("p");

               for (int var11 = 0; var11 + 2 < var10.size(); var11 += 3) {
                  var9.add(var10.get(var11).getAsFloat(), var10.get(var11 + 1).getAsFloat(), var10.get(var11 + 2).getAsInt());
               }

               if (var9.size() > 0) {
                  var5.l.add(var9);
               }
            }

            var5.K = var5.j(var3);
         }

         int var22 = 90307230 + 7899;
         if (var0.has("marks")) {
            int var23 = 90307230 + 2385;

            for (JsonElement var14 : var0.getAsJsonArray("marks")) {
               JsonObject var15 = var14.getAsJsonObject();
               List var16 = var5.w;
               String var30 = var15.get("type").getAsString();
               var16.add(new ProfileStart.d(var30, var15.get("dim").getAsString(), var15.get("x").getAsFloat(), var15.get("z").getAsFloat(), var15.get("t").getAsInt()));
            }
         }

         return var5;
      } catch (RuntimeException var12) {
         return null;
      }
   }
   static {
      String[] var13 = new String[32];
      int var11 = 0;
      String var10 = "mÌ¡\u00040\u009c\u0005~\u0005&_R·,\b¹ÌÄã8µö\u009d\u0003¸¬\u001b\bBJ»3×¯\u000bÞ\u0005p9ûq\b\u0005V-ñ]?\u0005a\u008e\u0017)ã\u0005¿S\u0002<7";
      int var12 = "mÌ¡\u00040\u009c\u0005~\u0005&_R·,\b¹ÌÄã8µö\u009d\u0003¸¬\u001b\bBJ»3×¯\u000bÞ\u0005p9ûq\b\u0005V-ñ]?\u0005a\u008e\u0017)ã\u0005¿S\u0002<7"
         .length();
      char var9 = 3;
      int var16 = -1;

      label61:
      while (true) {
         String var10000 = var10.substring(++var16, var16 + var9);
         int var10001 = -1;

         while (true) {
            char[] var30;
            label56: {
               char[] var19 = var10000.toCharArray();
               int var10003 = var19.length;
               int var14 = 0;
               var30 = var19;
               int _vf_len_1 = var10003;
               char[] var38;
               int var10004;
               if (var10003 <= 1) {
                  var38 = var19;
                  var10004 = var14;
               } else {
                  var30 = var19;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label56;
                  }

                  var38 = var19;
                  var10004 = var14;
               }

               while (true) {
                  var38[var10004] = (char)(var38[var10004] ^ switch (var14 % 7) {
                     case 0 -> 87;
                     case 1 -> 118;
                     case 2 -> 99;
                     case 3 -> 16;
                     case 4 -> 34;
                     case 5 -> 101;
                     default -> 8;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var38 = var30;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var38 = var30;
                     var10004 = var14;
                  }
               }
            }

            String var45 = new String(var30).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var45;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     b = new String[32];
                     long var1 = 118022752359810L;
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "Â\u008fÛ«P:Ô\u0012lUÑêP:Âò";
                     int var6 = "Â\u008fÛ«P:Ô\u0012lUÑêP:Âò".length();
                     int var3 = 0;

                     do {
                        int var26 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var26, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var26 = var4++;
                        long var47 = (
                              ((long)var7[0] & 255L) << 56
                                 | ((long)var7[1] & 255L) << 48
                                 | ((long)var7[2] & 255L) << 40
                                 | ((long)var7[3] & 255L) << 32
                                 | ((long)var7[4] & 255L) << 24
                                 | ((long)var7[5] & 255L) << 16
                                 | ((long)var7[6] & 255L) << 8
                                 | (long)var7[7] & 255L
                           )
                           ^ var1;
                        byte var46 = -1;
                        var0[var26] = var47;
                     } while (var3 < var6);

                     J = 0;
                     V = 0;
                     break label61;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  if (var11 >= var13.length) {
                     a = var13;
                     b = new String[32];
                     J = 0;
                     V = 0;
                     break label61;
                  }
                  var13[var11++] = var45;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label61;
                  }

                  var10 = "ÄÉ\u009bÔ\u0005,@\u0013T\u0004";
                  var12 = "ÄÉ\u009bÔ\u0005,@\u0013T\u0004".length();
                  var9 = 4;
                  var16 = -1;
            }

            var10000 = var10.substring(++var16, var16 + var9);
            var10001 = 0;
         }
      }
   }

   public static record d(String g, String h, float v, float F, int y) {
      public static final String H;
      public static final String O;

      public String type() {
         return this.g;
      }

      public String dimension() {
         return this.h;
      }

      public float x() {
         return this.v;
      }

      public float z() {
         return this.F;
      }

      public int time() {
         return this.y;
      }
      static {
         _vf_static: {
         String[] var0 = new String[2];
         int var4 = 0;
         String var3 = "\u0002\u0001;+\u0004\u0004\r\r63";
         int var5 = "\u0002\u0001;+\u0004\u0004\r\r63".length();
         char var2 = 5;
         int var1 = -1;

         while (true) {
            char[] var16;
            label38: {
               char[] var10001 = var3.substring(++var1, var1 + var2).toCharArray();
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
                     case 0 -> 102;
                     case 1 -> 100;
                     case 2 -> 90;
                     case 3 -> 95;
                     case 4 -> 108;
                     case 5 -> 17;
                     default -> 110;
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
            var0[var4++] = var30;
            if ((var1 += var2) >= var5) {
               H = var0[0];
               O = var0[1];
               break _vf_static;
            }

            var2 = var3.charAt(var1);
         }
      
         }
      }
   }

   public static final class u {
      public final String d;
      public final FloatArrayList D = new FloatArrayList();
      public final FloatArrayList j = new FloatArrayList();
      public final IntArrayList c = new IntArrayList();
      private double W;

      u(String var1) {
         this.d = var1;
      }

      public int size() {
         return this.D.size();
      }

      void add(float var1, float var2, int var3) {
         int var4 = this.D.size();
         if (var4 > 0) {
            double var5 = (double)(var1 - this.D.getFloat(var4 - 1));
            double var7 = (double)(var2 - this.j.getFloat(var4 - 1));
            this.W = this.W + Math.sqrt(var5 * var5 + var7 * var7);
         }

         this.D.add(var1);
         this.j.add(var2);
         this.c.add(var3);
      }

      void halve() {
         long var1 = 48510943370650L;
         long var3 = var1 ^ 85604412968898L;
         int var5 = this.size();
         int var6 = 0;

         for (int var7 = 0; var7 < var5; var7++) {
            if (var7 % 2 == 0 || var7 == var5 - 1) {
               this.D.set(var6, this.D.getFloat(var7));
               this.j.set(var6, this.j.getFloat(var7));
               this.c.set(var6, this.c.getInt(var7));
               var6++;
            }
         }

         this.D.size(var6);
         this.j.size(var6);
         this.c.size(var6);
         this.W = this.f(var3);
      }

      public double length() {
         return this.W;
      }

      private double f(long var1) {
         double var4 = 0.0;
         int var6 = 1;
         boolean var3 = false;

         double var10000;
         while (true) {
            if (var6 < this.size()) {
               var10000 = (double)(this.D.getFloat(var6) - this.D.getFloat(var6 - 1));
               if (var3) {
                  break;
               }

               double var7 = var10000;
               double var9 = (double)(this.j.getFloat(var6) - this.j.getFloat(var6 - 1));
               var4 += Math.sqrt(var7 * var7 + var9 * var9);
               var6++;
               if (!var3) {
                  continue;
               }
            }

            var10000 = var4;
            break;
         }

         return var10000;
      }
   }
}
