package dev.purxiy.loader.auth;

public final class AccessDeniedException extends SecurityException {
   private final AccessDeniedException.Reason reason;

   public AccessDeniedException(AccessDeniedException.Reason var1) {
      super("Purxiy access denied: " + var1.name());
      this.reason = var1;
   }

   public AccessDeniedException.Reason reason() {
      return this.reason;
   }

   public boolean terminal() {
      return this.reason.terminal();
   }

   public static AccessDeniedException response(int var0, byte[] var1) {
      return new AccessDeniedException(AccessDeniedException.Reason.ACCESS_REFUSED);
   }

   public static enum Reason {
      LINK_REQUIRED(false),
      LICENCE_REQUIRED(true),
      DEVICE_CHANGED(true),
      RELEASE_REJECTED(true),
      SECURITY_HOLD(true),
      SESSION_REQUIRED(false),
      ACCESS_REFUSED(true),
      INTEGRITY_REJECTED(true);

      private final boolean terminal;

      private Reason(boolean nullxx) {
         this.terminal = nullxx;
      }

      public boolean terminal() {
         return this.terminal;
      }
   }
}
