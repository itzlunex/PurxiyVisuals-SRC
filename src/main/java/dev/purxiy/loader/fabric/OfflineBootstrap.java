package dev.purxiy.loader.fabric;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.purxiy.loader.fabric.bridge.MixinListener_Y1;
import dev.purxiy.loader.fabric.bridge.MixinListener_YK;
import dev.purxiy.loader.security.ModuleVerifier;
import dev.purxiy.offline.OfflineModuleSource;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeEntities;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AfterKeyPress;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AllowKeyPress;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_433;
import net.minecraft.class_442;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class OfflineBootstrap implements ClientModInitializer {
   public void onInitializeClient() {
      Exception var2x = null;
      ScreenEvents.AFTER_INIT.register((AfterInit)(var0, var1x, _l_var2x, var3x) -> {
         if (var1x instanceof class_442 || var1x instanceof class_433) {
            ScreenKeyboardEvents.afterKeyPress(var1x).register((AfterKeyPress)(var1xx, var2xx) -> {
               if (FabricMenu.menuMatches(var2xx) && ModuleCatalog.authorized && ModuleCatalog.menuAllowed() && var0.method_18506() == null) {
                  var0.method_1507(new dev.purxiy.ui.screen.ClickGuiScreen(var1xx));
               }
            });
            ScreenKeyboardEvents.allowKeyPress(var1x).register((AllowKeyPress)(var0x, var1xx) -> dev.purxiy.loader.fabric.bridge.MixinListener_L.allowKey(var1xx.comp_4795()));
         }
      });
      ClientEntityEvents.ENTITY_LOAD.register((Load)(var0, var1x) -> MixinListener_Y1.entityLoaded(var0));
      WorldRenderEvents.BEFORE_ENTITIES.register((BeforeEntities)var0 -> MixinListener_Y1.keepDepth(false));
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> {
         MixinListener_Y1.keepDepth(true);
         MixinListener_YK.world(var0);
         dev.purxiy.loader.fabric.bridge.MixinListener_M.render(var0);
      });
      class_11900 var1 = class_11900.method_74698(class_2960.method_60655("purxiy_loader", "main"));
      FabricPurxiyLoader.init();
      class_304 var2 = KeyBindingHelper.registerKeyBinding(new class_304("key.purxiy_loader.menu", class_307.field_1668, 344, var1));
      FabricMenu.menu(var2);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1x -> {
         while (var2.method_1436()) {
            if (ModuleCatalog.authorized && ModuleCatalog.menuAllowed() && var1x.method_18506() == null) {
               var1x.method_1507(ModuleBridge.menu());
            }
         }

         if (LoaderHost.active != null) {
            LoaderHost.active.modules.pump();
         }
         ModuleCatalog.tick();
         ModuleBridge.tickChanges();
         if (var1x.field_1755 instanceof dev.purxiy.ui.screen.ClickGuiScreen && GLFW.glfwGetMouseButton(var1x.method_22683().method_4490(), 0) != 1) {
            FabricProfile.flush();
         }

         FabricRoles.tick();
         FabricHelper_F.tick(var1x);
         dev.purxiy.hud.HudHelper_C.tick(var1x);
         dev.purxiy.loader.fabric.module.ModuleListener_T.tick(var1x);
      });
      HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, class_2960.method_60655("purxiy_loader", "modules"), (var0, var1x) -> LoaderHost.hud(var0));
      FabricHelper_I.install();
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1x) -> dev.purxiy.loader.fabric.module.ModuleListener_T.disconnected(var1x));

      try {
         JsonObject var3;
         try (InputStream var4 = OfflineBootstrap.class.getResourceAsStream("/purxiy-loader.json")) {
            if (var4 == null) {
               throw new IllegalStateException("purxiy-loader.json missing");
            }

            var3 = JsonParser.parseReader(new InputStreamReader(var4, StandardCharsets.UTF_8)).getAsJsonObject();
         }

         LoaderHost.active = new LoaderHost(new ModuleVerifier(null, Clock.systemUTC()), new OfflineModuleSource());
         JsonArray var11 = var3.getAsJsonArray("modules");
         ModuleCatalog.catalog = var11;
         ModuleCatalog.authorized = true;
         ModuleCatalog.status = "Offline build: all " + var11.size() + " modules are bundled locally.";
         queueStartupModules();
         dev.purxiy.welcome.WelcomeController.init();
         ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
            if (LoaderHost.active != null) {
               try {
                  LoaderHost.active.close();
               } catch (Exception var2e) {
               }
            }
         });
      } catch (Throwable var10) {
         System.out.println("[purxiy-offline] bootstrap failed: " + var10);
         var10.printStackTrace(System.out);
         if (LoaderHost.active != null) {
            try {
               LoaderHost.active.close();
            } catch (Exception var7) {
            }
         }

         throw new IllegalStateException("Purxiy offline bootstrap failed", var10);
      }
   }

   private static void queueStartupModules() throws ReflectiveOperationException {
      Field var0 = ModuleCatalog.class.getDeclaredField("startupQueue");
      var0.setAccessible(true);
      ArrayDeque var1 = (ArrayDeque)var0.get(null);
      Field var2 = ModuleCatalog.class.getDeclaredField("queuedStartup");
      var2.setAccessible(true);
      Set var3 = (Set)var2.get(null);
      Field var4 = ModuleCatalog.class.getDeclaredField("startupLoaded");
      var4.setAccessible(true);
      List var5 = List.of("sound", "interface", "motion", "keybinds", "profile", "main_menu");
      ArrayList<JsonElement> var6 = new ArrayList<>(ModuleCatalog.catalog.asList());
      var6.sort(Comparator.comparingInt(var1x -> {
         int var2x = var5.indexOf(var1x.getAsJsonObject().get("id").getAsString());
         return var2x < 0 ? var5.size() : var2x;
      }));

      for (JsonElement var8 : (List<JsonElement>)var6) {
         JsonObject var9 = var8.getAsJsonObject();
         String var10 = var9.get("id").getAsString();
         if (ModulePrefs.enabled(var9) && var3.add(var10)) {
            var1.addLast(var9);
         }
      }

      var4.setBoolean(null, true);
   }
}
