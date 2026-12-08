package dev.purxiy.loader.security;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.time.Clock;
import java.util.Objects;
import javax.crypto.SecretKey;

public final class ModuleVerifier {
   private final PublicKey trustedKey;
   private final Clock clock;

   public ModuleVerifier(PublicKey var1, Clock var2) {
      this.trustedKey = var1;
      this.clock = Objects.requireNonNull(var2, "clock");
   }

   public VerifiedModule verify(ModuleEnvelope var1, SecretKey var2, String var3, String var4) {
      throw new UnsupportedOperationException("Envelope verification is disabled in the offline build");
   }

   public static byte[] hash(byte[] var0) throws GeneralSecurityException {
      return MessageDigest.getInstance("SHA-256").digest(var0);
   }

   public PublicKey trustedKey() {
      return this.trustedKey;
   }

   public Clock clock() {
      return this.clock;
   }
}
