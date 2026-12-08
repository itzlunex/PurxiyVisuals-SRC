package dev.purxiy.loader.security;

import java.util.Arrays;
import java.util.Map;

public final class VerifiedModule implements AutoCloseable {
   private final ModuleSpec spec;
   private Map<String, byte[]> entries;

   public VerifiedModule(ModuleSpec var1, Map<String, byte[]> var2) {
      this.spec = var1;
      this.entries = var2;
   }

   public static VerifiedModule of(ModuleSpec var0, Map<String, byte[]> var1) {
      return new VerifiedModule(var0, var1);
   }

   public ModuleSpec spec() {
      return this.spec;
   }

   public static boolean safePath(String var0) {
      if (var0 == null || var0.isEmpty() || var0.length() > 512) {
         return false;
      } else if (var0.indexOf(92) >= 0 || var0.indexOf(0) >= 0 || var0.indexOf(58) >= 0) {
         return false;
      } else if (var0.charAt(0) == '/') {
         return false;
      } else {
         for (String var4 : var0.split("/", -1)) {
            if (var4.isEmpty() || var4.equals(".") || var4.equals("..")) {
               return false;
            }
         }

         return true;
      }
   }

   public Map<String, byte[]> transfer() {
      Map var1 = this.entries;
      this.entries = null;
      return var1;
   }

   @Override
   public void close() {
      Map var1 = this.entries;
      this.entries = null;
      wipe(var1);
   }

   public static void wipe(Map<String, byte[]> var0) {
      if (var0 != null) {
         for (byte[] var2 : var0.values()) {
            if (var2 != null) {
               Arrays.fill(var2, (byte)0);
            }
         }

         var0.clear();
      }
   }
}
