package dev.purxiy.features.mount;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.joml.Vector3f;

public final class MountVehicles {
   private static final Map<String, MountVehicles.w> f;
   private static boolean U;
   public static int z;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;

   private MountVehicles() {
   }

   private static void G(long var0) {
      long var10001 = var0 ^ 71547876967146L;
      int var2 = (int)((var0 ^ 71547876967146L) >>> 32);
      int var3 = (int)((var0 ^ 71547876967146L) << 32 >>> 48);
      int var4 = (int)(var10001 << 48 >>> 48);
      boolean var5 = false;
      if (!U) {
         U = true;

         try {
            int var15 = 1421847360 + 14820;
            int var17 = -1421847360 + -13763;
            int var20 = (int)var0;

            try (InputStream var6 = MountVehicles.class.getResourceAsStream("/assets/purxiy/garage/vehicles.json")) {
               if (var6 == null) {
                  var17 = 1421847360 + 14821;
                  var20 = 1421847360 + 17622;
                  throw new IllegalStateException("vehicles.json is missing");
               }

               JsonObject var7 = (JsonObject)new Gson().fromJson(new InputStreamReader(var6, StandardCharsets.UTF_8), JsonObject.class);
               int var16 = 1421847360 + 14791;
               var17 = -1421847360 - -1988;
               var20 = (int)var0;

               for (JsonElement var9 : var7.getAsJsonArray("vehicles")) {
                  MountVehicles.w var10 = s(var2, var9.getAsJsonObject(), (short)var3, (char)var4);
                  f.put(var10.name(), var10);
                  if (false) {
                     break;
                  }
               }
            }
         } catch (Exception var13) {
            int var14 = 1421847360 + 14842;
            dev.purxiy.loader.fabric.bridge.RenderBridge.LOGGER.error("Purxiy Garage could not read its catalogue", var13);
         }
      }
   }

   public static List<String> names() {
      long var0 = 54043631004792L;
      long var2 = var0 ^ 25028247826486L;
      G(var2);
      return List.copyOf(f.keySet());
   }

   public static MountVehicles.w get(String var0) {
      long var1 = 72063462171869L;
      long var3 = var1 ^ 112625881970835L;
      G(var3);
      MountVehicles.w var5 = f.get(var0);
      return var5 != null ? var5 : f.values().iterator().next();
   }
   private static MountVehicles.w s(int var0, JsonObject var1, short var2, char var3) {
      JsonObject var41 = null;
      ArrayList var44 = null;
      Object var46 = null;
      long var4 = (long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long var6 = var4 ^ 101904530330055L;
      long var8 = var4 ^ 44302234231433L;
      Vector3f var11 = M(var1, a(-579460470 + -((char)-17743), 579460470 + (char)-3870, (int)var4));
      Vector3f var12 = M(var1, a(-579460470 + -((char)-17747), -579591540 - -((char)-6120), (int)var4));
      JsonObject var13 = var1.getAsJsonObject(a(-579460470 + -((char)-17739), 579460470 + (char)-22372, (int)var4));
      MountVehicles.t[] var14 = new MountVehicles.t[4];
      String[] var15 = new String[]{
         a(-579460470 + -((char)-17724), 579591540 - (char)-8804, (int)var4),
         a(-579460470 + -((char)-17745), 579460470 + (char)-13824, (int)var4),
         a(-579460470 + -((char)-17744), -579460470 + -((char)-23925), (int)var4),
         a(-579460470 + -((char)-17738), 579460470 + (char)-7732, (int)var4)
      };
      byte var10 = 0;
      int var16 = 0;

      while (var16 < 4) {
         JsonObject var17 = var13.getAsJsonObject(var15[var16]);
         byte var10000 = var10;
         if (var2 < 0) {
            if (var10 == 0) {
               if (var17 != null) {
                  var14[var16] = new MountVehicles.t(
                     M(var17, "c"),
                     var17.get("r").getAsFloat(),
                     var17.get("w").getAsFloat(),
                     var17.has("a") ? M(var17, "a").normalize() : new Vector3f(1.0F, 0.0F, 0.0F)
                  );
               }

               var16++;
            }

            var10000 = var10;
         }

         if (var10000 != 0) {
            break;
         }
      }

      float var18;
      float var40;
      label218: {
         MountVehicles.t var29 = var14[0];
         MountVehicles.t var30 = var14[2];
         var18 = Math.abs(var29.center().z - var30.center().z);
         MountVehicles.t[] var39 = var14;
         byte var10001 = var10;
         if (var3 > 0) {
            if (var10 == 0) {
               if (var14[1] == null) {
                  var40 = 0.0F;
                  break label218;
               }

               var39 = var14;
            }

            var10001 = 0;
         }

         var40 = Math.abs(var39[var10001].center().x - var14[1].center().x);
      }

      float var19;
      MountVehicles.Inner_d var20;
      label210: {
         label230: {
            var19 = var40;
            var20 = null;
            var41 = var1;
            int var47 = var10;
            if (var3 >= 0) {
               if (var10 != 0) {
                  break label230;
               }

               var47 = -579460470 + -((char)-17767);
            }

            if (var3 > 0) {
               if (!var1.has(a(var47, 579460470 + (char)-17095, (int)var4))) {
                  break label210;
               }

               var41 = var1;
               var47 = -579460470 + -((char)-17754);
            }

            var41 = var41.getAsJsonObject(a(var47, 579460470 + (char)-16312, (int)var4));
         }

         JsonObject var21 = var41;
         var20 = new MountVehicles.Inner_d(
            M(var21, a(-579460470 + -((char)-17731), 579460470 + (char)-16680, (int)var4)),
            M(var21, a(-579460470 + -((char)-17746), 579591540 - (char)-5982, (int)var4)),
            M(var21, a(-579460470 + -((char)-17765), -579591540 - -((char)-6044), (int)var4))
         );
      }

      ArrayList var31 = new ArrayList();
      JsonObject var42 = var1;
      int var48 = var10;
      if (var2 <= 0) {
         label175:
         if (var10 == 0) {
            label232: {
               var48 = -579460470;
               int var10002 = -17769;
               if (var0 >= 0) {
                  if (!var1.has(a(-579460470 + -((char)-17769), 579460470 + (char)-4077, (int)var4))) {
                     break label232;
                  }

                  var42 = var1;
                  var48 = -579460470 + -((char)-17781);
                  var10002 = 579460470 + (char)-9601;
               }

               for (JsonElement var23 : var42.getAsJsonArray(a(var48, var10002, (int)var4))) {
                  var42 = var23.getAsJsonObject();
                  if (var10 != 0) {
                     break label175;
                  }

                  JsonObject var24 = var42;
                  var31.add(
                     new MountVehicles.g(
                        M(var24, "c"),
                        var24.get("w").getAsFloat(),
                        var24.get("h").getAsFloat(),
                        var24.get(a(-579460470 + -((char)-17759), -579460470 + -((char)-7423), (int)var4)).getAsFloat(),
                        var24.get(a(-579460470 + -((char)-17705), 579460470 + (char)-22953, (int)var4)).getAsFloat(),
                        var24.has(a(-579460470 + -((char)-17728), -579460470 + -((char)-11421), (int)var4))
                           && var24.get(a(-579460470 + -((char)-17777), 579460470 + (char)-11219, (int)var4)).getAsBoolean(),
                        var24.has(a(-579460470 + -((char)-17780), -579591540 - -((char)-843), (int)var4))
                           ? M(var24, a(-579460470 + -((char)-17780), -579591540 - -((char)-843), (int)var4))
                           : null,
                        var24.has(a(-579460470 + -((char)-17780), -579591540 - -((char)-843), (int)var4))
                           ? M(var24, a(-579460470 + -((char)-17749), 579460470 + (char)-18337, (int)var4))
                           : null,
                        var24.has(a(-579460470 + -((char)-17780), -579591540 - -((char)-843), (int)var4))
                           ? M(var24, a(-579460470 + -((char)-17756), -579460470 + -((char)-2320), (int)var4))
                           : null
                     )
                  );
                  if (var10 != 0) {
                     break;
                  }
               }
            }

            var42 = var1;
         }

         var48 = -579460470 + -((char)-17723);
      }

      List var32;
      List var33;
      ArrayList var34;
      label171: {
         label234: {
            var32 = t(var6, var42, a(var48, 579460470 + (char)-1926, (int)var4));
            var33 = t(var6, var1, a(-579460470 + -((char)-17730), 579591540 - (char)-5529, (int)var4));
            var34 = new ArrayList();
            JsonObject var43 = var1;
            var48 = var10;
            if (var0 >= 0) {
               if (var10 == 0) {
                  if (!var1.has(a(-579460470 + -((char)-17775), 579591540 - (char)-3618, (int)var4))) {
                     break label234;
                  }

                  var43 = var1;
               }

               var48 = -579460470 + -((char)-17750);
            }

            for (JsonElement var26 : var43.getAsJsonArray(a(var48, 579460470 + (char)-19787, (int)var4))) {
               JsonObject var27 = var26.getAsJsonObject();
               var44 = var34;
               if (var10 != 0) {
                  break label171;
               }

               var34.add(
                  new MountVehicles.q(
                     M(var27, "p"),
                     M(var27, "d"),
                     var27.has(a(-579460470 + -((char)-17751), 579460470 + (char)-15521, (int)var4))
                        ? Integer.parseInt(
                           var27.get(a(-579460470 + -((char)-17771), 579591540 - (char)-4285, (int)var4)).getAsString(), a(31376, 2724021495878377478L ^ var4)
                        )
                        : a(8937, 5542299549050910846L ^ var4)
                  )
               );
               if (var10 != 0) {
                  break;
               }
            }
         }

         var44 = new ArrayList();
      }

      ArrayList var35 = var44;
      Iterator var36 = var1.getAsJsonArray(a(-579460470 + -((char)-17753), 579460470 + (char)-1141, (int)var4)).iterator();

      label151:
      while (true) {
         Object var45;
         if (var36.hasNext()) {
            var45 = (JsonElement)var36.next();
         } else {
            var45 = var1;
            if (var2 < 0) {
               var46 = var1.get(a(-579460470 + -((char)-17748), -579460470 + -((char)-4183), (int)var4));
               break;
            }
         }

         do {
            Object var38 = var45;
            var46 = var38;
            if (var10 != 0) {
               break label151;
            }

            JsonObject var28 = ((com.google.gson.JsonElement)var38).getAsJsonObject();
            var35.add(
               new MountVehicles.m(
                  var28.get(a(-579460470 + -((char)-17768), -579460470 + -((char)-11707), (int)var4)).getAsString(),
                  a(18300, 475088035813023209L ^ var4)
                     | Integer.parseInt(
                        var28.get(a(-579460470 + -((char)-17771), 579591540 - (char)-4285, (int)var4)).getAsString(), a(31751, 8769629100644951699L ^ var4)
                     )
               )
            );
            if (var10 == 0) {
               continue label151;
            }

            var45 = var1;
         } while (var2 >= 0);

         var46 = var1.get(a(-579460470 + -((char)-17748), -579460470 + -((char)-4183), (int)var4));
         break;
      }

      String var37Key = ((com.google.gson.JsonElement)var46).getAsString().toUpperCase(Locale.ROOT);
      MountVehicles.k var37 = switch (var37Key) {
         case "CAR", "M" -> MountVehicles.k.M;
         case "BICYCLE", "BIKE", "B" -> MountVehicles.k.b;
         case "MOTORBIKE", "G" -> MountVehicles.k.g;
         case "QUAD", "Y" -> MountVehicles.k.Y;
         default -> MountVehicles.k.M;
      };
      return new MountVehicles.w(
         var1.get(a(-579460470 + -((char)-17727), -579460470 + -((char)-6500), (int)var4)).getAsString(),
         var1.get(a(-579460470 + -((char)-17772), -579460470 + -((char)-12787), (int)var4)).getAsString(),
         var1.get(a(-579460470 + -((char)-17761), 579460470 + (char)-17418, (int)var4)).getAsString(),
         var37,
         var11,
         var12,
         var14,
         var18,
         var19,
         M(var1, a(-579460470 + -((char)-17758), -579460470 + -((char)-7926), (int)var4)),
         M(var1, a(-579460470 + -((char)-17773), 579460470 + (char)-7903, (int)var4)),
         V(var1, var8, a(-579460470 + -((char)-17779), 579460470 + (char)-11757, (int)var4)),
         V(var1, var8, a(-579460470 + -((char)-17762), 579591540 - (char)-1965, (int)var4)),
         V(var1, var8, a(-579460470 + -((char)-17721), 579460470 + (char)-7584, (int)var4)),
         V(var1, var8, a(-579460470 + -((char)-17770), -579460470 + -((char)-2063), (int)var4)),
         var20,
         var31,
         var32,
         var34,
         var33,
         var1.get(a(-579460470 + -((char)-17735), -579460470 + -((char)-11523), (int)var4)).getAsString(),
         var35,
         var1.has(a(-579460470 + -((char)-17726), 579591540 - (char)-7571, (int)var4))
            ? var1.get(a(-579460470 + -((char)-17755), 579591540 - (char)-6577, (int)var4)).getAsFloat()
            : 32.0F,
         var1.has(a(-579460470 + -((char)-17740), 579460470 + (char)-20379, (int)var4))
            ? var1.get(a(-579460470 + -((char)-17764), 579460470 + (char)-6948, (int)var4)).getAsFloat()
            : 1.0F,
         var1.has(a(-579460470 + -((char)-17776), 579591540 - (char)-3700, (int)var4))
            ? var1.get(a(-579460470 + -((char)-17766), -579460470 + -((char)-15220), (int)var4)).getAsFloat()
            : -0.7F,
         var1.has(a(-579460470 + -((char)-17729), -579591540 - -((char)-6068), (int)var4))
            ? M(var1, a(-579460470 + -((char)-17720), -579460470 + -((char)-17749), (int)var4))
            : null,
         var1.has(a(-579460470 + -((char)-17718), 579460470 + (char)-15075, (int)var4))
            ? var1.get(a(-579460470 + -((char)-17760), 579460470 + (char)-6083, (int)var4)).getAsFloat()
            : 30.0F,
         var1.has(a(-579460470 + -((char)-17725), -579460470 + -((char)-9796), (int)var4))
            ? var1.get(a(-579460470 + -((char)-17752), -579460470 + -((char)-505), (int)var4)).getAsFloat()
            : 1.0F,
         var1.has(a(-579460470 + -((char)-17778), 579591540 - (char)-5584, (int)var4))
            ? var1.get(a(-579460470 + -((char)-17757), 579591540 - (char)-6991, (int)var4)).getAsFloat()
            : 0.18F,
         var1.has(a(-579460470 + -((char)-17722), -579591540 - -((char)-8117), (int)var4))
            ? M(var1, a(-579460470 + -((char)-17742), 579460470 + (char)-21379, (int)var4))
            : null,
         var1.has(a(-579460470 + -((char)-17737), -579460470 + -((char)-15087), (int)var4))
            ? M(var1, a(-579460470 + -((char)-17774), 579460470 + (char)-1707, (int)var4))
            : null,
         var1.has(a(-579460470 + -((char)-17719), -579460470 + -((char)-5294), (int)var4))
            ? var1.get(a(-579460470 + -((char)-17736), 579591540 - (char)-6253, (int)var4)).getAsString()
            : ""
      );
   }

   private static MountVehicles.e V(JsonObject var0, long var1, String var3) {
      boolean var4 = false;
      JsonObject var10000 = var0;
      String var10001 = var3;
      if (var1 > 1L) {
         if (!var0.has(var3)) {
            return null;
         }

         var10000 = var0;
         var10001 = var3;
      }

      JsonObject var5 = var10000.getAsJsonObject(var10001);
      return new MountVehicles.e(
         M(var5, "p"),
         M(var5, "a"),
         var5.has(a(932825190 + 31957, 932825190 + 23471, (int)var1))
            ? var5.get(a(932825190 + 31992, -932825190 + -((char)-27383), (int)var1)).getAsFloat()
            : 1.0F
      );
   }

   private static List t(long var0, JsonObject var2, String var3) {
      ArrayList var5 = new ArrayList();
      boolean var4 = false;
      JsonObject var10000 = var2;
      if (!var4) {
         if (!var2.has(var3)) {
            return var5;
         }

         var10000 = var2;
      }

      for (JsonElement var7 : var10000.getAsJsonArray(var3)) {
         if (var0 >= 0L) {
            if (var4) {
               return var5;
            }

            var5.add(K(var7.getAsJsonArray()));
         }

         if (var4) {
            break;
         }
      }

      return var5;
   }

   private static Vector3f M(JsonObject var0, String var1) {
      return K(var0.getAsJsonArray(var1));
   }

   private static Vector3f K(JsonArray var0) {
      return new Vector3f(var0.get(0).getAsFloat(), var0.get(1).getAsFloat(), var0.get(2).getAsFloat());
   }
   static {
      String[] var13 = new String[66];
      int var11 = 0;
      String var10 = "Øc\tK#o\u008e\u0004+ü\u000b¦\u0006\u008c`^wÃ\u0001\u0005'\f\u0019:W\u0003\u008dG½\u0004õÎÐà\u0005ª\u0004\u0096|\u0010\u0005¨ãÛ?\f\u0005\f\u0016\u000b\u0015á\u0005>Ã:Ã3\u0004ØM¿\u0015\u0006íÆÿ\u0085µô\u0007¥\u001c¦¤Ö\u00920\u0002\u0007¾\u0005T\u0092RÜ \u0003²ß§\u0006\u009f)D\u0017éz\u0005(ký]t\u0005 \u009cÇo:\u0004[\u0014Ï>\u0003Î\u0011(\u0002¨ú\u0004\u0014Èª½\u0006Ó\u0011µY¾Ä\u0004\u0012\u0013mR\tïi%£Nª\u0098÷\u0005\u0003ð±\u009f\u0004/A9\u0084\u00026=\u0006oÂ/a\u0006Ì\by9_\u0096¼²æ»\u0004[\u00ad\u0013M\u0006-\u0093ç/¶¡\u0006\u0086\u0088\u001aX²ß\u0006©Ï;\"Ó-*¤Û\u001cÉ\u0087\u007f\u008f\u0081iM\u0010£bÄ\u0099\u000eé>ÓNçýö½G§ýB\u00ad\u0014E¤#¢:P¶<åP\u0003ÿ\u0005Æ¶0ãÂ\u0006g\u0014.»&\u0097\u0006eÝðªê§\u0002×]\u0002\u0012z\u0002Í\u0090\u0002PÂ\u00066¦\u0084\u0089Úk\u0002\bU\u0004qßæÊ\u0002P\b\u0002§h\u00057§2\u00124\u0004ö¤\u009cÉ\u0006ì5Wï\u001b)\t®i\r£Kª8÷\u0011\u0005*\u0000½0|\u0002öÂ\u0007Õ\u0004»\u00876\u0086r\u0006\u0098¡Qi`w\u0004l\u0084ÏÍ\u0005FÊB\u008eÈ\u0002¯\u008a\u0004ÚÜs?\u0018q\u0013^Ó\u009c\u001aâ®f\u0002EY\u0093\u0092ÇØ<z\u009b´_\u009dE0#\u00039y\b\u0006 a®\u009cÊ\u008e«Ì`\u008dàºô*\u008dvj¬BT¹Ä\u0004\u008dÏö\u009f\u0017ó\u008a\u0002\u0094¡\u0005OSÚZ=";
      int var12 = "Øc\tK#o\u008e\u0004+ü\u000b¦\u0006\u008c`^wÃ\u0001\u0005'\f\u0019:W\u0003\u008dG½\u0004õÎÐà\u0005ª\u0004\u0096|\u0010\u0005¨ãÛ?\f\u0005\f\u0016\u000b\u0015á\u0005>Ã:Ã3\u0004ØM¿\u0015\u0006íÆÿ\u0085µô\u0007¥\u001c¦¤Ö\u00920\u0002\u0007¾\u0005T\u0092RÜ \u0003²ß§\u0006\u009f)D\u0017éz\u0005(ký]t\u0005 \u009cÇo:\u0004[\u0014Ï>\u0003Î\u0011(\u0002¨ú\u0004\u0014Èª½\u0006Ó\u0011µY¾Ä\u0004\u0012\u0013mR\tïi%£Nª\u0098÷\u0005\u0003ð±\u009f\u0004/A9\u0084\u00026=\u0006oÂ/a\u0006Ì\by9_\u0096¼²æ»\u0004[\u00ad\u0013M\u0006-\u0093ç/¶¡\u0006\u0086\u0088\u001aX²ß\u0006©Ï;\"Ó-*¤Û\u001cÉ\u0087\u007f\u008f\u0081iM\u0010£bÄ\u0099\u000eé>ÓNçýö½G§ýB\u00ad\u0014E¤#¢:P¶<åP\u0003ÿ\u0005Æ¶0ãÂ\u0006g\u0014.»&\u0097\u0006eÝðªê§\u0002×]\u0002\u0012z\u0002Í\u0090\u0002PÂ\u00066¦\u0084\u0089Úk\u0002\bU\u0004qßæÊ\u0002P\b\u0002§h\u00057§2\u00124\u0004ö¤\u009cÉ\u0006ì5Wï\u001b)\t®i\r£Kª8÷\u0011\u0005*\u0000½0|\u0002öÂ\u0007Õ\u0004»\u00876\u0086r\u0006\u0098¡Qi`w\u0004l\u0084ÏÍ\u0005FÊB\u008eÈ\u0002¯\u008a\u0004ÚÜs?\u0018q\u0013^Ó\u009c\u001aâ®f\u0002EY\u0093\u0092ÇØ<z\u009b´_\u009dE0#\u00039y\b\u0006 a®\u009cÊ\u008e«Ì`\u008dàºô*\u008dvj¬BT¹Ä\u0004\u008dÏö\u009f\u0017ó\u008a\u0002\u0094¡\u0005OSÚZ="
         .length();
      char var9 = 7;
      int var17 = -1;

      label70:
      while (true) {
         String var10000 = var10.substring(++var17, var17 + var9);
         int var10001 = -1;

         while (true) {
            char[] var33;
            label65: {
               char[] var21 = var10000.toCharArray();
               int var10003 = var21.length;
               int var14 = 0;
               var33 = var21;
               int _vf_len_1 = var10003;
               char[] var43;
               int var10004;
               if (var10003 <= 1) {
                  var43 = var21;
                  var10004 = var14;
               } else {
                  var33 = var21;
                  _vf_len_1 = var10003;
                  if (var10003 <= var14) {
                     break label65;
                  }

                  var43 = var21;
                  var10004 = var14;
               }

               while (true) {
                  var43[var10004] = (char)(var43[var10004] ^ switch (var14 % 7) {
                     case 0 -> 31;
                     case 1 -> 90;
                     case 2 -> 67;
                     case 3 -> 90;
                     case 4 -> 57;
                     case 5 -> 3;
                     default -> 60;
                  });
                  var14++;
                  if (_vf_len_1 == 0) {
                     var10004 = _vf_len_1;
                     var43 = var33;
                  } else {
                     if (_vf_len_1 <= var14) {
                        break;
                     }

                     var43 = var33;
                     var10004 = var14;
                  }
               }
            }

            String var50 = new String(var33).intern();
            switch (var10001) {
               case 0:
                  var13[var11++] = var50;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     b = new String[66];
                     long var0 = 28643113866329L;
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "v/Iw8\u000bl~Ë Î\u0083÷y×\u0014";
                     int var5 = "v/Iw8\u000bl~Ë Î\u0083÷y×\u0014".length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var28 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var19 = var6;
                        var28 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var51 = -1;

                        while (true) {
                           long var54 = var39 ^ var0;
                           switch (var51) {
                              case 0:
                                 var19[var28] = var54;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new Integer[4];
                                    f = new LinkedHashMap<>();
                                    break label70;
                                 }
                                 break;
                              default:
                                 var19[var28] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "N\u0098õÀ\u0015\u008ejë\u0098_á¦pÖÀc";
                                 var5 = "N\u0098õÀ\u0015\u008ejë\u0098_á¦pÖÀc".length();
                                 var2 = 0;
                           }

                           int var30 = var2;
                           var2 += 8;
                           var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var19 = var6;
                           var28 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var51 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var50;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label70;
                  }

                  var10 = "VV¶\u0005Ø®óàº";
                  var12 = "VV¶\u0005Ø®óàº".length();
                  var9 = 3;
                  var17 = -1;
            }

            var10000 = var10.substring(++var17, var17 + var9);
            var10001 = 0;
         }
      }
   }

   private static String a(int var0, int var1, int var2) {
      int var3 = (var0 ^ var2 ^ 31063) & 65535;
      if (b[var3] == null) {
         char[] var4 = a[var3].toCharArray();

         short var5 = switch (var4[0] & 0xFF) {
            case 0 -> 137;
            case 1 -> 172;
            case 2 -> 81;
            case 3 -> 238;
            case 4 -> 124;
            case 5 -> 123;
            case 6 -> 254;
            case 7 -> 231;
            case 8 -> 114;
            case 9 -> 247;
            case 10 -> 195;
            case 11 -> 2;
            case 12 -> 194;
            case 13 -> 103;
            case 14 -> 142;
            case 15 -> 200;
            case 16 -> 24;
            case 17 -> 96;
            case 18 -> 26;
            case 19 -> 141;
            case 20 -> 229;
            case 21 -> 129;
            case 22 -> 211;
            case 23 -> 14;
            case 24 -> 121;
            case 25 -> 5;
            case 26 -> 102;
            case 27 -> 157;
            case 28 -> 128;
            case 29 -> 206;
            case 30 -> 220;
            case 31 -> 36;
            case 32 -> 90;
            case 33 -> 249;
            case 34 -> 221;
            case 35 -> 182;
            case 36 -> 33;
            case 37 -> 25;
            case 38 -> 216;
            case 39 -> 65;
            case 40 -> 23;
            case 41 -> 9;
            case 42 -> 4;
            case 43 -> 214;
            case 44 -> 239;
            case 45 -> 146;
            case 46 -> 55;
            case 47 -> 251;
            case 48 -> 225;
            case 49 -> 150;
            case 50 -> 136;
            case 51 -> 69;
            case 52 -> 135;
            case 53 -> 35;
            case 54 -> 183;
            case 55 -> 226;
            case 56 -> 16;
            case 57 -> 207;
            case 58 -> 188;
            case 59 -> 119;
            case 60 -> 240;
            case 61 -> 252;
            case 62 -> 159;
            case 63 -> 21;
            case 64 -> 42;
            case 65 -> 184;
            case 66 -> 88;
            case 67 -> 97;
            case 68 -> 99;
            case 69 -> 118;
            case 70 -> 171;
            case 71 -> 224;
            case 72 -> 126;
            case 73 -> 58;
            case 74 -> 108;
            case 75 -> 245;
            case 76 -> 153;
            case 77 -> 158;
            case 78 -> 116;
            case 79 -> 217;
            case 80 -> 133;
            case 81 -> 56;
            case 82 -> 192;
            case 83 -> 11;
            case 84 -> 205;
            case 85 -> 149;
            case 86 -> 31;
            case 87 -> 13;
            case 88 -> 20;
            case 89 -> 83;
            case 90 -> 7;
            case 91 -> 61;
            case 92 -> 89;
            case 93 -> 185;
            case 94 -> 236;
            case 95 -> 180;
            case 96 -> 176;
            case 97 -> 48;
            case 98 -> 179;
            case 99 -> 125;
            case 100 -> 167;
            case 101 -> 174;
            case 102 -> 186;
            case 103 -> 95;
            case 104 -> 130;
            case 105 -> 49;
            case 106 -> 63;
            case 107 -> 166;
            case 108 -> 77;
            case 109 -> 0;
            case 110 -> 64;
            case 111 -> 62;
            case 112 -> 227;
            case 113 -> 107;
            case 114 -> 253;
            case 115 -> 104;
            case 116 -> 87;
            case 117 -> 37;
            case 118 -> 106;
            case 119 -> 197;
            case 120 -> 100;
            case 121 -> 241;
            case 122 -> 169;
            case 123 -> 19;
            case 124 -> 203;
            case 125 -> 53;
            case 126 -> 255;
            case 127 -> 156;
            case 128 -> 181;
            case 129 -> 59;
            case 130 -> 193;
            case 131 -> 101;
            case 132 -> 202;
            case 133 -> 219;
            case 134 -> 80;
            case 135 -> 147;
            case 136 -> 190;
            case 137 -> 51;
            case 138 -> 155;
            case 139 -> 235;
            case 140 -> 168;
            case 141 -> 66;
            case 142 -> 84;
            case 143 -> 198;
            case 144 -> 68;
            case 145 -> 79;
            case 146 -> 60;
            case 147 -> 43;
            case 148 -> 57;
            case 149 -> 54;
            case 150 -> 160;
            case 151 -> 127;
            case 152 -> 161;
            case 153 -> 75;
            case 154 -> 111;
            case 155 -> 93;
            case 156 -> 173;
            case 157 -> 210;
            case 158 -> 232;
            case 159 -> 3;
            case 160 -> 250;
            case 161 -> 209;
            case 162 -> 39;
            case 163 -> 50;
            case 164 -> 47;
            case 165 -> 67;
            case 166 -> 78;
            case 167 -> 73;
            case 168 -> 201;
            case 169 -> 144;
            case 170 -> 109;
            case 171 -> 189;
            case 172 -> 215;
            case 173 -> 1;
            case 174 -> 163;
            case 175 -> 213;
            case 176 -> 113;
            case 177 -> 117;
            case 178 -> 244;
            case 179 -> 162;
            case 180 -> 76;
            case 181 -> 191;
            case 182 -> 86;
            case 183 -> 105;
            case 184 -> 170;
            case 185 -> 132;
            case 186 -> 122;
            case 187 -> 230;
            case 188 -> 177;
            case 189 -> 164;
            case 190 -> 82;
            case 191 -> 40;
            case 192 -> 10;
            case 193 -> 145;
            case 194 -> 70;
            case 195 -> 94;
            case 196 -> 140;
            case 197 -> 242;
            case 198 -> 233;
            case 199 -> 131;
            case 200 -> 44;
            case 201 -> 52;
            case 202 -> 165;
            case 203 -> 204;
            case 204 -> 91;
            case 205 -> 234;
            case 206 -> 154;
            case 207 -> 32;
            case 208 -> 248;
            case 209 -> 196;
            case 210 -> 187;
            case 211 -> 138;
            case 212 -> 112;
            case 213 -> 28;
            case 214 -> 143;
            case 215 -> 228;
            case 216 -> 222;
            case 217 -> 17;
            case 218 -> 175;
            case 219 -> 45;
            case 220 -> 223;
            case 221 -> 243;
            case 222 -> 46;
            case 223 -> 8;
            case 224 -> 246;
            case 225 -> 212;
            case 226 -> 15;
            case 227 -> 92;
            case 228 -> 139;
            case 229 -> 134;
            case 230 -> 6;
            case 231 -> 72;
            case 232 -> 74;
            case 233 -> 237;
            case 234 -> 85;
            case 235 -> 71;
            case 236 -> 27;
            case 237 -> 18;
            case 238 -> 152;
            case 239 -> 151;
            case 240 -> 148;
            case 241 -> 34;
            case 242 -> 218;
            case 243 -> 12;
            case 244 -> 115;
            case 245 -> 22;
            case 246 -> 38;
            case 247 -> 29;
            case 248 -> 178;
            case 249 -> 110;
            case 250 -> 120;
            case 251 -> 98;
            case 252 -> 208;
            case 253 -> 41;
            case 254 -> 199;
            default -> 30;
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

         b[var3] = new String(var4).intern();
      }

      return b[var3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1072;
      if (d[var3] == null) {
         d[var3] = (int)(c[var3] ^ var1);
      }

      return d[var3];
   }

   public static record Inner_d(Vector3f n, Vector3f t, Vector3f c) {
      public float width() {
         return new Vector3f(this.t).sub(this.n).length();
      }

      public float height() {
         return new Vector3f(this.c).sub(this.n).length();
      }

      public Vector3f right() {
         return new Vector3f(this.t).sub(this.n).normalize();
      }

      public Vector3f down() {
         return new Vector3f(this.c).sub(this.n).normalize();
      }

      public Vector3f normal() {
         return this.down().cross(this.right(), new Vector3f()).normalize();
      }

      public Vector3f topLeft() {
         return this.n;
      }

      public Vector3f topRight() {
         return this.t;
      }

      public Vector3f bottomLeft() {
         return this.c;
      }
   }

   public static record e(Vector3f J, Vector3f B, float i) {
      public Vector3f pivot() {
         return this.J;
      }

      public Vector3f axis() {
         return this.B;
      }

      public float ratio() {
         return this.i;
      }
   }

   public static record g(Vector3f B, float G, float I, float L, float N, boolean H, Vector3f d, Vector3f a, Vector3f b) {
      public Vector3f center() {
         return this.B;
      }

      public float width() {
         return this.G;
      }

      public float height() {
         return this.I;
      }

      public float yaw() {
         return this.L;
      }

      public float fov() {
         return this.N;
      }

      public boolean inner() {
         return this.H;
      }

      public Vector3f tl() {
         return this.d;
      }

      public Vector3f tr() {
         return this.a;
      }

      public Vector3f bl() {
         return this.b;
      }
   }

   public static enum k {
      M(),
      b(),
      g(),
      Y;
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _vf_static: {
         String[] var0 = new String[4];
         int var4 = 0;
         String var3 = "=V!\u0007<^0|+\u00052";
         int var5 = "=V!\u0007<^0|+\u00052".length();
         char var2 = 3;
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
                  int _vf_len_2 = var10003;
                  char[] var30;
                  int var10004;
                  if (var10003 <= 1) {
                     var30 = var13;
                     var10004 = var6;
                  } else {
                     var22 = var13;
                     _vf_len_2 = var10003;
                     if (var10003 <= var6) {
                        break label48;
                     }

                     var30 = var13;
                     var10004 = var6;
                  }

                  while (true) {
                     var30[var10004] = (char)(var30[var10004] ^ switch (var6 % 7) {
                        case 0 -> 126;
                        case 1 -> 23;
                        case 2 -> 115;
                        case 3 -> 37;
                        case 4 -> 104;
                        case 5 -> 73;
                        default -> 119;
                     });
                     var6++;
                     if (_vf_len_2 == 0) {
                        var10004 = _vf_len_2;
                        var30 = var22;
                     } else {
                        if (_vf_len_2 <= var6) {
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




                        break _vf_static;
                     }

                     var2 = var3.charAt(var10);
                     break;
                  default:
                     var0[var4++] = var37;
                     if ((var10 += var2) < var5) {
                        var2 = var3.charAt(var10);
                        continue label53;
                     }

                     var3 = "3X'j:\u000b>5R\u0004/B2a";
                     var5 = "3X'j:\u000b>5R\u0004/B2a".length();
                     var2 = '\t';
                     var10 = -1;
               }

               var10000 = var3.substring(++var10, var10 + var2);
               var10001 = 0;
            }
         }
      
         }
      }
   }

   public static record m(String h, int S) {
      public String name() {
         return this.h;
      }

      public int color() {
         return this.S;
      }
   }

   public static record q(Vector3f W, Vector3f X, int k) {
      public Vector3f position() {
         return this.W;
      }

      public Vector3f direction() {
         return this.X;
      }

      public int color() {
         return this.k;
      }
   }

   public static record t(Vector3f t, float M, float O, Vector3f x) {
      public Vector3f center() {
         return this.t;
      }

      public float radius() {
         return this.M;
      }

      public float halfWidth() {
         return this.O;
      }

      public Vector3f axle() {
         return this.x;
      }
   }

   public static record w(
      String q,
      String z,
      String S,
      MountVehicles.k l,
      Vector3f y,
      Vector3f m,
      MountVehicles.t[] c,
      float n,
      float x,
      Vector3f j,
      Vector3f d,
      MountVehicles.e r,
      MountVehicles.e p,
      MountVehicles.e N,
      MountVehicles.e X,
      MountVehicles.Inner_d I,
      List<MountVehicles.g> P,
      List<Vector3f> O,
      List<MountVehicles.q> B,
      List<Vector3f> f,
      String H,
      List<MountVehicles.m> V,
      float T,
      float A,
      float G,
      Vector3f J,
      float C,
      float Q,
      float Z,
      Vector3f F,
      Vector3f i,
      String w
   ) {
      public static boolean t;

      public float halfWidth() {
         return Math.max(Math.abs(this.y.x), Math.abs(this.m.x));
      }

      public float halfLength() {
         return Math.max(Math.abs(this.y.z), Math.abs(this.m.z));
      }

      public float height() {
         return this.m.y;
      }

      public boolean bike() {
         return this.l == MountVehicles.k.b || this.l == MountVehicles.k.g;
      }

      public boolean hasEngine() {
         return this.l != MountVehicles.k.g;
      }

      public String id() {
         return this.q;
      }

      public String name() {
         return this.z;
      }

      public String line() {
         return this.S;
      }

      public MountVehicles.k kind() {
         return this.l;
      }

      public Vector3f lo() {
         return this.y;
      }

      public Vector3f hi() {
         return this.m;
      }

      public MountVehicles.t[] wheels() {
         return this.c;
      }

      public float wheelbase() {
         return this.n;
      }

      public float track() {
         return this.x;
      }

      public Vector3f seat() {
         return this.j;
      }

      public Vector3f eye() {
         return this.d;
      }

      public MountVehicles.e steer() {
         return this.r;
      }

      public MountVehicles.e fork() {
         return this.p;
      }

      public MountVehicles.e swing() {
         return this.N;
      }

      public MountVehicles.e crank() {
         return this.X;
      }

      public MountVehicles.Inner_d screen() {
         return this.I;
      }

      public List<MountVehicles.g> mirrors() {
         return this.P;
      }

      public List<Vector3f> exhausts() {
         return this.O;
      }

      public List<MountVehicles.q> headlights() {
         return this.B;
      }

      public List<Vector3f> tails() {
         return this.f;
      }

      public String engine() {
         return this.H;
      }

      public List<MountVehicles.m> paints() {
         return this.V;
      }

      public float turnAngle() {
         return this.T;
      }

      public float cameraScale() {
         return this.A;
      }

      public float reach() {
         return this.G;
      }

      public Vector3f grip() {
         return this.J;
      }

      public float steerVisual() {
         return this.C;
      }

      public float riderScale() {
         return this.Q;
      }

      public float rimRadius() {
         return this.Z;
      }

      public Vector3f gripLeft() {
         return this.F;
      }

      public Vector3f gripRight() {
         return this.i;
      }

      public String credit() {
         return this.w;
      }
   }
}
