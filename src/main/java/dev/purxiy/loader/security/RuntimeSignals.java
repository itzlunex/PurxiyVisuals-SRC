package dev.purxiy.loader.security;

import java.util.List;

public final class RuntimeSignals {
   private static String[] a;
   private static String[] b;
   private static long c;

   private RuntimeSignals() {
   }

   public static native List<String> inspect(List<String> var0, boolean var1);

   public static native boolean deniesSession(List<String> var0);

   static {
   }
}
