package dev.purxiy.loader.fabric;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.URI;

public final class FabricInterface {
   private static final URI OFFLINE_ORIGIN = URI.create("https://127.0.0.1:1");

   private FabricInterface() {
   }

   public static boolean authorized() {
      return ModuleCatalog.authorized && ModuleCatalog.menuAllowed();
   }

   public static boolean ready() {
      return authorized() && FabricListener_W.active() && LoaderHost.moduleActive("interface") && LoaderHost.moduleActive("profile");
   }

   public static URI origin() {
      return ModuleCatalog.account != null ? ModuleCatalog.account.origin : OFFLINE_ORIGIN;
   }

   public static String token() throws IOException {
      if (ModuleCatalog.account != null) {
         try {
            return ModuleCatalog.account.token();
         } catch (RuntimeException var1) {
            return "";
         }
      } else {
         return "";
      }
   }

   public static JsonObject machine() {
      if (ModuleCatalog.account != null) {
         try {
            return ModuleCatalog.account.machine();
         } catch (RuntimeException var1) {
         }
      }

      JsonObject var0 = new JsonObject();
      var0.addProperty("hwid", "offline");
      var0.addProperty("name", "Offline");
      var0.addProperty("os", System.getProperty("os.name", "Windows"));
      var0.addProperty("arch", System.getProperty("os.arch", "amd64"));
      var0.addProperty("offline", true);
      return var0;
   }
}
