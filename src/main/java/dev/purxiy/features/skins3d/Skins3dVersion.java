package dev.purxiy.features.skins3d;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import javax.annotation.Nullable;

final class Skins3dVersion {
   private static final Gson G;
   private final Path e;
   private final Map<String, Skins3dVersion.r> F = new LinkedHashMap<>();
   private static final String[] a;
   private static final String[] b;

   Skins3dVersion(Path var1) {
      this.e = var1;
   }

   void load() throws IOException {
      long var1 = 110774157287438L;
      if (Files.exists(this.e)) {
         try {
            JsonObject var3 = JsonParser.parseString(Files.readString(this.e, StandardCharsets.UTF_8)).getAsJsonObject();
            int var11 = 1639161420 + (char)-19366;
            int var15 = (int)var1;
            if (var3.get("version").getAsInt() != 1) {
               var11 = 1639161420 + (char)-20440;
               var15 = 1639161420 + 29358;
               int var19 = (int)var1;
               throw new IOException("Unsupported mask store version");
            } else {
               LinkedHashMap var4 = new LinkedHashMap();
               var11 = 1639161420 + (char)-13341;
               var15 = (int)var1;

               for (Entry var6 : var3.getAsJsonObject("worlds").entrySet()) {
                  String var10000 = (String)var6.getKey();
                  var11 = -1639161420 + -((char)-17222);
                  var15 = (int)var1;
                  if (var10000.matches("[0-9a-f]{64}")) {
                     Skins3dVersion.r var7 = (Skins3dVersion.r)G.fromJson((JsonElement)var6.getValue(), Skins3dVersion.r.class);
                     if (var7 != null && var7.valid()) {
                        if (var7.r != null) {
                           var7.r.snapshot();
                        }

                        var4.put((String)var6.getKey(), var7);
                     }
                  }
               }

               this.F.clear();
               this.F.putAll(var4);
            }
         } catch (RuntimeException var8) {
            throw new IOException("Invalid mask store", var8);
         }
      }
   }

   Skins3dVersion.r world(String var1) {
      return this.F.computeIfAbsent(var1, var0 -> new Skins3dVersion.r());
   }

   void save() throws IOException {
      JsonObject var3 = new JsonObject();
      var3.addProperty("version", 1);
      var3.add("worlds", G.toJsonTree(this.F));
      Files.createDirectories(this.e.getParent());
      Path var10000 = this.e;
      String var8 = String.valueOf(this.e.getFileName());
      Path var4 = var10000.resolveSibling(var8 + ".tmp");
      Files.writeString(var4, G.toJson(var3), StandardCharsets.UTF_8);

      try {
         Files.move(var4, this.e, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (AtomicMoveNotSupportedException var6) {
         Files.move(var4, this.e, StandardCopyOption.REPLACE_EXISTING);
      }
   }
   static {
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "iO\u007fw:4@@\u009a\u0087âA\u00068õ£Á\u0010C\u0007dÒ\tqHµ\u000f\u0012Úo\u0002¾¨\u001a¼4Q\u008c\b\u008bÕ(ù4øð\u0006oEI×M\u0081\u0004þ¾\u0016Ì";
      int var4 = "iO\u007fw:4@@\u009a\u0087âA\u00068õ£Á\u0010C\u0007dÒ\tqHµ\u000f\u0012Úo\u0002¾¨\u001a¼4Q\u008c\b\u008bÕ(ù4øð\u0006oEI×M\u0081\u0004þ¾\u0016Ì"
         .length();
      char var1 = '\f';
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
                     case 0 -> 123;
                     case 1 -> 38;
                     case 2 -> 32;
                     case 3 -> 85;
                     case 4 -> 56;
                     case 5 -> 67;
                     default -> 43;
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
                     b = new String[8];
                     G = new GsonBuilder().setPrettyPrinting().create();
                     break label52;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label52;
                  }

                  var2 = "Ã[ý@Ö\u0093Ü\u001e\u008b)²b\u0007\u000eÝÞ\u000eÍÎlµä\u0016ù°Ûzàëè\"í\u0094KÁ\u0010Yk";
                  var4 = "Ã[ý@Ö\u0093Ü\u001e\u008b)²b\u0007\u000eÝÞ\u000eÍÎlµä\u0016ù°Ûzàëè\"í\u0094KÁ\u0010Yk".length();
                  var1 = 7;
                  var8 = -1;
            }

            var10000 = var2.substring(++var8, var8 + var1);
            var10001 = 0;
         }
      }
   }

   static final class r {
      String A;
      @Nullable
      Skins3dHelper_T2 r;
      private static final String[] a;
      private static final String[] b;

      r() {
         super();

         long var1 = 64074862770688L;

         int var10001 = 1754371950 - (char)-10830;
         int var10002 = 1754371950 - (char)-13385;
         int var10003 = (int)var1;
         this.A = "minecraft:overworld";
      }

      boolean valid() {
         long var1 = 46591739405711L;
         if (this.A != null) {
            int var10001 = 65797140 + 25118;
            int var10002 = 65797140 + 6325;
            int var10003 = (int)var1;
            if (this.A.matches("[a-z0-9_.-]+:[a-z0-9/._-]+") && (this.r == null || this.r.valid())) {
               return true;
            }
         }

         return false;
      }
      static {
         _vf_static: {
         String[] var5 = new String[2];
         int var3 = 0;
         String var2 = "í©ÿ+\nÆ{G´\u0094<¬x\u000btÐ\u0089Ë\\\u001a]ÚZSÆj\u0083_¢\u009eÝEoé4Â]ß\u0086ì#h\u0013'´r";
         int var4 = "í©ÿ+\nÆ{G´\u0094<¬x\u000btÐ\u0089Ë\\\u001a]ÚZSÆj\u0083_¢\u009eÝEoé4Â]ß\u0086ì#h\u0013'´r".length();
         char var1 = 19;
         int var0 = -1;

         while (true) {
            char[] var16;
            label38: {
               char[] var10001 = var2.substring(++var0, var0 + var1).toCharArray();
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
                     case 0 -> 46;
                     case 1 -> 40;
                     case 2 -> 41;
                     case 3 -> 58;
                     case 4 -> 16;
                     case 5 -> 95;
                     default -> 86;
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
            var5[var3++] = var30;
            if ((var0 += var1) >= var4) {
               a = var5;
               b = new String[2];
               break _vf_static;
            }

            var1 = var2.charAt(var0);
         }
      
         }
      }

   }
}
