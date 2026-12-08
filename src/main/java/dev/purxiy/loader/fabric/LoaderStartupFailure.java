package dev.purxiy.loader.fabric;

import dev.purxiy.loader.auth.AccessDeniedException;

final class LoaderStartupFailure extends IllegalStateException {
   LoaderStartupFailure(AccessDeniedException.Reason reason) {
      super("Purxiy startup blocked: " + reason.name() + ". " + switch (reason) {
         case LICENCE_REQUIRED -> "A valid Purxiy licence is required.";
         case DEVICE_CHANGED -> "Link this device again on purxiy.com.";
         case RELEASE_REJECTED -> "Download the approved client build.";
         case SECURITY_HOLD -> "Contact support about the temporary access restriction.";
         default -> "The client integrity check was rejected.";
      });
   }
}
