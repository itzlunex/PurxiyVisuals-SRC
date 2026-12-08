package dev.purxiy.features.profile;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import javax.annotation.Nullable;

public final class ProfileVersion {
   static final int G = 1;
   static int C;
   public String T = "";
   @Nullable
   public LocalDate D;
   public final ProfilePlay E = new ProfilePlay();
   public boolean w;
   public int q;
   public final TreeMap<LocalDate, ProfilePlay> c = new TreeMap<>();
   public final Map<String, ProfileVersion.b> b = new LinkedHashMap<>();
   public final List<ProfileVersion.Inner_q> a = new ArrayList<>();
   public double H;
   @Nullable
   public ProfileStart n;
   public static boolean F;
   private static String[] d;
   private static String[] e;

   public ProfilePlay day(LocalDate var1) {
      return this.c.computeIfAbsent(var1, var0 -> new ProfilePlay());
   }

   public ProfileVersion.b place(String var1, String var2) {
      ProfileVersion.b var3 = this.b.computeIfAbsent(var1, var1x -> new ProfileVersion.b(var2));
      var3.i = var2;
      return var3;
   }

   void addSession(ProfileVersion.Inner_q var1) {
      this.a.add(var1);

      while (this.a.size() > 160) {
         this.a.removeFirst();
      }
   }

   JsonObject save() {
      boolean var4 = false;
      long var1 = 128985359406502L;
      long var5 = var1 ^ 32443618822762L;
      JsonObject var7 = new JsonObject();
      var7.addProperty("version", 1);
      var7.addProperty("name", this.T);
      if (this.D != null) {
         var7.addProperty("since", this.D.toString());
      }

      JsonObject var8 = this.E.save();
      var8.addProperty("done", this.w);
      var8.addProperty("worlds", this.q);
      var7.add("baseline", var8);
      JsonObject var9 = new JsonObject();
      this.c.forEach((var3x, _l_var4) -> {
         if (!_l_var4.isEmpty()) {
            var9.add(var3x.toString(), _l_var4.save());
         }
      });
      var7.add("days", var9);
      JsonObject var10 = new JsonObject();
      this.b.forEach((var3x, _l_var4) -> {
         JsonObject var5x = new JsonObject();
         int var10001x = 1625792280 - (char)-28709;
         int var10002x = 1625792280 - (char)-31489;
         int var10003x = (int)var5;
         var5x.addProperty("name", _l_var4.i);
         var10001x = 1625792280 - (char)-28697;
         var10002x = 1625792280 - 18584;
         var10003x = (int)var5;
         var5x.addProperty("play", Math.round(_l_var4.v));
         var10001x = 1625792280 - (char)-28684;
         var10002x = 1625792280 - 10475;
         var10003x = (int)var5;
         var5x.addProperty("last", _l_var4.d);
         var10.add(var3x, var5x);
      });
      var7.add("places", var10);
      JsonArray var11 = new JsonArray();

      for (ProfileVersion.Inner_q var13 : this.a) {
         JsonObject var14 = var13.Q.save();
         var14.addProperty("start", var13.A);
         var14.addProperty("place", var13.O);
         var11.add(var14);
      }

      var7.add("sessions", var11);
      JsonObject var15 = new JsonObject();
      var15.addProperty("top_speed", (double)Math.round(this.H * 100.0) / 100.0);
      var7.add("records", var15);
      if (this.n != null) {
         var7.add("journey", this.n.save());
      }

      return var7;
   }

   static ProfileVersion load(JsonObject var0) {
      boolean var21 = false;
      long var1 = 66396250864205L;
      long var3 = var1 ^ 136590402961242L;
      long var5 = var1 ^ 72118983716438L;
      ProfileVersion var7 = new ProfileVersion();
      var7.T = t(var0, var5, "name", "");
      var7.D = N(t(var0, var5, "since", ""), var3);
      if (var0.has("baseline")) {
         if (var0.get("baseline").isJsonObject()) {
            JsonObject var8;
            label77: {
               var8 = var0.getAsJsonObject("baseline");
               var7.E.add(ProfilePlay.load(var8));
               if (var8.has("done")) {
                  if (var8.get("done").getAsBoolean()) {
                     var21 = true;
                     break label77;
                  }
               }

               var21 = false;
            }

            var7.w = var21;
            var7.q = (int)ProfilePlay.num(var8, "worlds");
         }
      }

      if (var0.has("days")) {
         if (var0.get("days").isJsonObject()) {

            for (Entry var9 : var0.getAsJsonObject("days").entrySet()) {
               LocalDate var10 = N((String)var9.getKey(), var3);
               if (var10 != null && ((JsonElement)var9.getValue()).isJsonObject()) {
                  var7.c.put(var10, ProfilePlay.load(((JsonElement)var9.getValue()).getAsJsonObject()));
               }
            }
         }
      }

      if (var0.has("places")) {
         if (var0.get("places").isJsonObject()) {

            for (Entry var15 : var0.getAsJsonObject("places").entrySet()) {
               if (((JsonElement)var15.getValue()).isJsonObject()) {
                  JsonObject var17 = ((JsonElement)var15.getValue()).getAsJsonObject();
                  ProfileVersion.b var11 = new ProfileVersion.b(t(var17, var5, "name", (String)var15.getKey()));
                  var11.v = ProfilePlay.num(var17, "play");
                  var11.d = (long)ProfilePlay.num(var17, "last");
                  var7.b.put((String)var15.getKey(), var11);
               }
            }
         }
      }

      if (var0.has("sessions")) {
         if (var0.get("sessions").isJsonArray()) {

            for (JsonElement var16 : var0.getAsJsonArray("sessions")) {
               if (var16.isJsonObject()) {
                  JsonObject var18 = var16.getAsJsonObject();
                  int var99 = (int)var1;
                  long var77 = (long)ProfilePlay.num(var18, "start");
                  var99 = 351398670 + 16284;
                  var7.addSession(new ProfileVersion.Inner_q(var77, t(var18, var5, "place", ""), ProfilePlay.load(var18)));
               }
            }
         }
      }

      if (var0.has("records")) {
         if (var0.get("records").isJsonObject()) {
            JsonObject var33 = var0.getAsJsonObject("records");
            var7.H = ProfilePlay.num(var33, "top_speed");
         }
      }

      if (var0.has("journey")) {
         if (var0.get("journey").isJsonObject()) {
            var7.n = ProfileStart.load(var0.getAsJsonObject("journey"));
         }
      }

      return var7;
   }

   private static String t(JsonObject var0, long var1, String var3, String var4) {
      boolean var5 = false;

      try {
         JsonObject var10000 = var0;
         String var10001 = var3;
         if (var1 > 0L) {
            if (!var0.has(var3)) {
               return var4;
            }

            var10000 = var0;
            var10001 = var3;
         }

         return var10000.get(var10001).getAsString();
      } catch (RuntimeException var7) {
         return var4;
      }
   }

   @Nullable
   private static LocalDate N(String var0, long var1) {
      boolean var3 = false;

      try {
         return var0.isEmpty() ? null : LocalDate.parse(var0);
      } catch (DateTimeParseException var5) {
         return null;
      }
   }
   static {
      String[] var9 = new String[31];
      int var7 = 0;
      String var6 = "ú¡N¿¸mÈb\t»Õ±Ä;fO9ô\u0004\u0003\u0018ªG\u0004V±\u0017«\u0004Gàj\u0097\u0004´ÒHÀ\u0006j%\u001e\u0085ëö\u0004\u000bÂãÓ\b0Û$bð\u0004d\u009f\u0007s«}pÒÒE\u0006¦§s¹6\u009f\u0004\u0089üb¤\u0004\u009aÛ\u0099?\u00079*¡\\aÃV\u0005õ\u009f\u0081wö\u0005>Ò÷qÇ\u0007ô\u0010\u0080Q¥I>\u0005\u008c\u000eÂàp\u0004\u0004\u0086Óë\u0007\u0005å¾ïb\u009eÆ\t:ç\u0081\u0082=®\u008f ì\u0004\u0091FïU\u0006\u008b\u0084\"±lp\u0005'\u0005Ô\u008b£\u0005Nùö»\u0018\u0006=Ñ\u0000wXF\bF0Ù\u008dJ+\u0096ª\u0007Î)Ê $Ø\u009b\u0005\f\u0098Ò2r";
      int var8 = "ú¡N¿¸mÈb\t»Õ±Ä;fO9ô\u0004\u0003\u0018ªG\u0004V±\u0017«\u0004Gàj\u0097\u0004´ÒHÀ\u0006j%\u001e\u0085ëö\u0004\u000bÂãÓ\b0Û$bð\u0004d\u009f\u0007s«}pÒÒE\u0006¦§s¹6\u009f\u0004\u0089üb¤\u0004\u009aÛ\u0099?\u00079*¡\\aÃV\u0005õ\u009f\u0081wö\u0005>Ò÷qÇ\u0007ô\u0010\u0080Q¥I>\u0005\u008c\u000eÂàp\u0004\u0004\u0086Óë\u0007\u0005å¾ïb\u009eÆ\t:ç\u0081\u0082=®\u008f ì\u0004\u0091FïU\u0006\u008b\u0084\"±lp\u0005'\u0005Ô\u008b£\u0005Nùö»\u0018\u0006=Ñ\u0000wXF\bF0Ù\u008dJ+\u0096ª\u0007Î)Ê $Ø\u009b\u0005\f\u0098Ò2r"
         .length();
      char var5 = '\b';
      int var12 = -1;

      label52:
      while (true) {
         String var10000 = var6.substring(++var12, var12 + var5);
         int var10001 = -1;

         while (true) {
            char[] var25;
            label47: {
               char[] var15 = var10000.toCharArray();
               int var10003 = var15.length;
               int var10 = 0;
               var25 = var15;
               int _vf_len_1 = var10003;
               char[] var34;
               int var10004;
               if (var10003 <= 1) {
                  var34 = var15;
                  var10004 = var10;
               } else {
                  var25 = var15;
                  _vf_len_1 = var10003;
                  if (var10003 <= var10) {
                     break label47;
                  }

                  var34 = var15;
                  var10004 = var10;
               }

               while (true) {
                  var34[var10004] = (char)(var34[var10004] ^ switch (var10 % 7) {
                     case 0 -> 40;
                     case 1 -> 30;
                     case 2 -> 73;
                     case 3 -> 96;
                     case 4 -> 41;
                     case 5 -> 54;
                     default -> 117;
                  });
                  var10++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var34 = var25;
                  } else {
                     if (_vf_len_1 <= var10) {
                        break;
                     }

                     var34 = var25;
                     var10004 = var10;
                  }
               }
            }

            String var41 = new String(var25).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var41;
                  if ((var12 += var5) >= var8) {
                     d = var9;
                     e = new String[31];
                     long var2 = 104934644990979L;
                     long var31 = 554201263957165219L ^ var2;
                     byte var22 = -1;
                     long var0 = var31;
                     C = (int)var0;
                     break label52;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  if (var7 >= var9.length) {
                     break label52;
                  }
                  var9[var7++] = var41;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label52;
                  }

                  var6 = "ÝÞ\u0099ÂG\u0010\u0092\u001d\u0004K(·\u009f";
                  var8 = "ÝÞ\u0099ÂG\u0010\u0092\u001d\u0004K(·\u009f".length();
                  var5 = '\b';
                  var12 = -1;
            }

            var10000 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   public static final class b {
      public String i;
      public double v;
      public long d;

      b(String var1) {
         this.i = var1;
      }
   }

   public static final class Inner_q {
      public final long A;
      public final String O;
      public final ProfilePlay Q;

      public Inner_q(long var1, String var3, ProfilePlay var4) {
         this.A = var1;
         this.O = var3;
         this.Q = var4;
      }
   }
}
