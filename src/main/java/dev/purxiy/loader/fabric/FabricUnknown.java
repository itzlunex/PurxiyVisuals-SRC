package dev.purxiy.loader.fabric;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

final class FabricUnknown {
   private static final Pattern TYPE = Pattern.compile("[A-Za-z0-9_.$/]{1,240}");
   private static final Pattern METHOD = Pattern.compile("[A-Za-z0-9_$<>]{1,120}");

   private FabricUnknown() {
   }

   static List<FabricUnknown.v> capture(Throwable failure) {
      ArrayList<FabricUnknown.v> result = new ArrayList<>();

      for (int depth = 0; failure != null && depth < 3; depth++) {
         ArrayList<String> frames = new ArrayList<>();

         for (StackTraceElement frame : failure.getStackTrace()) {
            if (frames.size() == 16) {
               break;
            }

            frames.add(safe(TYPE, frame.getClassName()) + "." + safe(METHOD, frame.getMethodName()) + ":" + frame.getLineNumber());
         }

         result.add(new FabricUnknown.v(safe(TYPE, failure.getClass().getName()), List.copyOf(frames)));
         Throwable next = failure.getCause();
         if (next == failure) {
            break;
         }

         failure = next;
      }

      return List.copyOf(result);
   }

   private static String safe(Pattern pattern, String value) {
      return value != null && pattern.matcher(value).matches() ? value : "unknown";
   }

   static record v(String type, List<String> frames) {
   }
}
