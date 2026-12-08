package dev.purxiy.loader.security;

import java.io.IOException;

public final class ModuleWire {
   private static int MAGIC;
   public static int MAX_BYTES;
   private static String[] a;
   private static String[] b;
   private static long[] c;
   private static Integer[] d;

   private ModuleWire() {
   }

   public static native byte[] encode(ModuleEnvelope var0) throws IOException;

   public static native ModuleEnvelope decode(byte[] var0) throws IOException;

   static {
   }
}
