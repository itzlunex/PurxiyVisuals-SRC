package dev.purxiy.loader.security;

import java.util.Arrays;

public final class ModuleEnvelope {
   private final byte[] manifest;
   private final byte[] signature;
   private final byte[] ciphertext;

   public ModuleEnvelope(byte[] var1, byte[] var2, byte[] var3) {
      this.manifest = copy(var1);
      this.signature = copy(var2);
      this.ciphertext = copy(var3);
   }

   public byte[] manifest() {
      return copy(this.manifest);
   }

   public byte[] signature() {
      return copy(this.signature);
   }

   public byte[] ciphertext() {
      return copy(this.ciphertext);
   }

   private static byte[] copy(byte[] var0) {
      return var0 == null ? new byte[0] : Arrays.copyOf(var0, var0.length);
   }
}
