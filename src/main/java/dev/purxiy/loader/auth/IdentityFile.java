package dev.purxiy.loader.auth;

import java.io.IOException;
import java.nio.file.Path;

public final class IdentityFile {
   private static String[] a;
   private static String[] b;
   private static long[] c;
   private static Integer[] d;

   private IdentityFile() {
   }

   public static native String readOrCreate(Path var0) throws IOException;

   private static native void restrict(Path var0) throws IOException;

   static {
   }
}
