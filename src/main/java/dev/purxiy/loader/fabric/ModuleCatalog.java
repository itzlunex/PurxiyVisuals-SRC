package dev.purxiy.loader.fabric;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.purxiy.loader.auth.AccessDeniedException;
import dev.purxiy.loader.auth.IntegritySession;
import dev.purxiy.loader.auth.ServerAccount;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import net.minecraft.class_128;
import net.minecraft.class_156;
import net.minecraft.class_310;
import org.slf4j.LoggerFactory;

final class ModuleCatalog {
   static String status = "Deze build is nog niet beschikbaar.";
   static ServerAccount account;
   static IntegritySession admission;
   static boolean authorized;
   static JsonArray catalog = new JsonArray();
   private static final Map<String, CompletableFuture<Void>> requests = new HashMap<>();
   private static final ArrayDeque<JsonObject> startupQueue = new ArrayDeque<>();
   private static final Set<String> queuedStartup = new HashSet<>();
   private static String code;
   private static long nextPoll;
   private static long expires;
   private static boolean busy;
   private static AccessDeniedException pendingDenial;
   private static AccessDeniedException.Reason rejectedReason;
   private static boolean startupLoaded;

   static boolean menuAllowed() {
      return pendingDenial == null && rejectedReason == null;
   }

   static AccessDeniedException.Reason rejectionReason() {
      return rejectedReason;
   }

   static boolean requested(String id) {
      return queuedStartup.contains(id) || LoaderHost.active != null && LoaderHost.active.modules.isRequested(id);
   }

   static void denied(AccessDeniedException denial) {
      if (rejectedReason == null && pendingDenial == null) {
         if (denial.reason() == AccessDeniedException.Reason.LINK_REQUIRED) {
            status = "Koppel je account op de website om de client te gebruiken.";
         } else {
            status = "Toegang geweigerd. Controleer je account of probeer opnieuw.";
         }
      }
   }

   private static AccessDeniedException accessFailure(Throwable failure) {
      while ((failure instanceof CompletionException || failure instanceof ExecutionException) && failure.getCause() != null) {
         failure = failure.getCause();
      }

      return failure instanceof AccessDeniedException access ? access : null;
   }

   static void authorize() {
      if (account != null && admission != null && !busy && menuAllowed()) {
         busy = true;
         status = "Je licentie en client worden gecontroleerd…";
         CompletableFuture.runAsync(() -> {
            try {
               admission.session();
            } catch (Exception var1) {
               throw new CompletionException(var1);
            }
         }, account.worker).whenComplete((ignored, failure) -> class_310.method_1551().execute(() -> {
               busy = false;
               if (menuAllowed()) {
                  if (failure != null) {
                     AccessDeniedException access = accessFailure(failure);
                     if (access != null) {
                        denied(access);
                     } else {
                        status = "Licentiecontrole niet bereikbaar. Probeer opnieuw; modules blijven gesloten.";
                     }
                  } else {
                     authorized = true;
                     status = "Licentie geldig. Je kunt je modules gebruiken.";
                     if (!startupLoaded) {
                        startupLoaded = true;
                        ArrayList<JsonElement> ordered = new ArrayList<>(catalog.asList());
                        List<String> priority = List.of("sound", "interface", "motion", "keybinds", "profile", "main_menu");
                        ordered.sort(Comparator.comparingInt(valuex -> {
                           int index = priority.indexOf(valuex.getAsJsonObject().get("id").getAsString());
                           return index < 0 ? priority.size() : index;
                        }));

                        for (JsonElement value : ordered) {
                           JsonObject entry = value.getAsJsonObject();
                           if (ModulePrefs.enabled(entry) && queuedStartup.add(entry.get("id").getAsString())) {
                              startupQueue.addLast(entry);
                           }
                        }
                     }
                  }
               }
            }));
      }
   }

   static void link() {
      if (account != null && !busy && menuAllowed()) {
         if (account.worker.isShutdown()) {
            status = "Herstart de client om opnieuw te verbinden.";
         } else {
            busy = true;
            status = "Accountkoppeling voorbereiden…";
            CompletableFuture.<JsonObject>supplyAsync(() -> {
               try {
                  return account.call("POST", "/api/client/link", account.machine());
               } catch (Exception var1) {
                  throw new CompletionException(var1);
               }
            }, account.worker).whenComplete((reply, failure) -> class_310.method_1551().execute(() -> {
                  busy = false;
                  if (menuAllowed()) {
                     if (failure != null) {
                        status = "Koppelen is niet gelukt. Probeer het opnieuw.";
                     } else {
                        code = reply.get("code").getAsString();
                        expires = reply.get("expiresAt").getAsLong();
                        nextPoll = 0L;
                        if (!code.matches("[A-Z2-9]{4}-[A-Z2-9]{4}")) {
                           code = null;
                           status = "Koppelen is niet gelukt.";
                        } else {
                           status = "Bevestig code " + code + " op de website.";
                           class_156.method_668().method_670(account.origin.resolve("/link/?code=" + code).toString());
                        }
                     }
                  }
               }));
         }
      }
   }

   static void tick() {
      if (pendingDenial != null && rejectedReason == null) {
         AccessDeniedException denial = pendingDenial;
         pendingDenial = null;
         rejectedReason = denial.reason();
         authorized = false;
         code = null;
         requests.clear();
         startupQueue.clear();
         queuedStartup.clear();
         if (LoaderHost.active != null) {
            try {
               LoaderHost.active.close();
            } catch (Exception var2) {
            }
         }

         if (account != null) {
            account.close();
         }
         status = switch (denial.reason()) {
            case LICENCE_REQUIRED -> "Geen geldige licentie. Open je account op purxiy.com.";
            case DEVICE_CHANGED -> "Dit apparaat is niet meer gekoppeld. Koppel het opnieuw op de website.";
            case RELEASE_REJECTED -> "Deze clientversie is niet goedgekeurd. Download de actuele loader.";
            case SECURITY_HOLD -> "Toegang tijdelijk geblokkeerd. Neem contact op via de website.";
            default -> "Clientcontrole geweigerd. Herstel de originele loader en herstart.";
         };
         class_128 report = class_128.method_560(new LoaderStartupFailure(rejectedReason), "Purxiy loader authorization");
         class_310.method_1551().method_1494(report);
         LoggerFactory.getLogger("PurxiyLoader").error("PURXIY STARTUP ABORTED: {}; module host detached; fatal crash requested", rejectedReason);
      }

      if (rejectedReason == null) {
         if (authorized && class_310.method_1551().method_18506() == null && LoaderHost.active != null && requests.size() < 4 && !startupQueue.isEmpty()) {
            JsonObject entry = startupQueue.removeFirst();
            String id = entry.get("id").getAsString();
            queuedStartup.remove(id);
            if (!LoaderHost.active.modules.isRequested(id)) {
               enable(entry);
            }
         }

         if (code != null && !busy && System.currentTimeMillis() >= nextPoll) {
            if (System.currentTimeMillis() >= expires) {
               code = null;
               status = "De koppelcode is verlopen.";
            } else {
               String requested = code;
               busy = true;
               nextPoll = System.currentTimeMillis() + 3000L;
               CompletableFuture.<JsonObject>supplyAsync(() -> {
                  try {
                     return account.call("GET", "/api/client/link/" + requested, null);
                  } catch (Exception var2x) {
                     throw new CompletionException(var2x);
                  }
               }, account.worker).whenComplete((reply, failure) -> class_310.method_1551().execute(() -> {
                     busy = false;
                     if (menuAllowed() && requested.equals(code)) {
                        if (failure != null) {
                           status = "Verbinding onderbroken. We proberen het opnieuw.";
                        } else {
                           if ("linked".equals(reply.get("state").getAsString())) {
                              code = null;
                              authorize();
                           } else if ("cancelled".equals(reply.get("state").getAsString())) {
                              code = null;
                              status = "Accountkoppeling geannuleerd.";
                           }
                        }
                     }
                  }));
            }
         }
      }
   }

   static void toggle(JsonObject entry) {
      if (LoaderHost.active != null && menuAllowed()) {
         if (!authorized) {
            authorize();
         } else if (ModulePrefs.toggleable(entry)) {
            String id = entry.get("id").getAsString();
            if (queuedStartup.remove(id)) {
               startupQueue.removeIf(queued -> queued.get("id").getAsString().equals(id));
               status = "Module uitgezet.";
               remember(entry, false);
            } else if (LoaderHost.active.modules.isRequested(id)) {
               requests.remove(id);
               LoaderHost.active.modules.disable(id);
               status = "Module uitgezet.";
               remember(entry, false);
               notify(entry, false);
            } else {
               enable(entry);
               remember(entry, true);
            }
         }
      }
   }

   static void reconfigure(JsonObject entry) {
      LoaderHost hooks = LoaderHost.active;
      if (authorized && menuAllowed() && hooks != null && hooks.modules.isRequested(entry.get("id").getAsString())) {
         enable(entry);
      }
   }

   static boolean canLoad() {
      return requests.size() < 4;
   }

   private static void enable(JsonObject entry) {
      String id = entry.get("id").getAsString();
      Map<String, String> settings = FabricSettingDefinitions.read(entry);
      status = "Module laden…";
      CompletableFuture<Void> request = LoaderHost.active.modules.enable(id, entry.get("build").getAsString(), settings);
      requests.put(id, request);
      request.whenComplete((ignored, failure) -> class_310.method_1551().execute(() -> {
            if (requests.remove(id, request)) {
               if (failure != null) {
                  AccessDeniedException access = accessFailure(failure);
                  if (access != null) {
                     denied(access);
                  } else {
                     status = "Laden is niet gelukt. Controleer je account en verbinding.";
                  }
               } else {
                  status = "Module ingeschakeld.";
                  notify(entry, true);
               }
            }
         }));
   }

   private static void notify(JsonObject entry, boolean enabled) {
      if (LoaderHost.active != null && LoaderHost.active.runtime.isActive("notifications")) {
         dev.purxiy.hud.NotificationToast.push(FabricScreen5.name(entry), enabled ? "Enabled" : "Disabled", "bell", enabled);
      }
   }

   private static void remember(JsonObject entry, boolean enabled) {
      try {
         ModulePrefs.enabled(entry, enabled);
      } catch (IOException var3) {
         status = "Module gewijzigd, maar je keuze kon niet worden opgeslagen.";
      }
   }
}
