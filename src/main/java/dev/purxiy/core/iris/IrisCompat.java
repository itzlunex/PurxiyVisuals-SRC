package dev.purxiy.core.iris;

import dev.purxiy.loader.fabric.bridge.RenderBridge;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.fabricmc.loader.api.FabricLoader;
import javax.annotation.Nullable;

public final class IrisCompat {
   @Nullable
   private static final Object IRIS;
   @Nullable
   private static final MethodHandle IN_USE;

   private IrisCompat() {
   }

   public static boolean inUse() {
      if (IRIS != null && IN_USE != null) {
         try {
            return (boolean)IN_USE.invoke((Object)IRIS);
         } catch (Throwable var1) {
            return false;
         }
      } else {
         return false;
      }
   }

   static {
      Object api = null;
      MethodHandle inUse = null;
      if (FabricLoader.getInstance().isModLoaded("iris")) {
         try {
            Class<?> type = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
            api = type.getMethod("getInstance").invoke(null);
            inUse = MethodHandles.publicLookup().findVirtual(type, "isShaderPackInUse", MethodType.methodType(boolean.class));
         } catch (LinkageError | ReflectiveOperationException var3) {
            RenderBridge.LOGGER.warn("Purxiy could not ask Iris whether a shader pack is in use", var3);
            api = null;
            inUse = null;
         }
      }

      IRIS = api;
      IN_USE = inUse;
   }
}
