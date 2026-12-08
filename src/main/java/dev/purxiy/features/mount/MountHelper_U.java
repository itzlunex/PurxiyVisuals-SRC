package dev.purxiy.features.mount;

import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

final class MountHelper_U {
   private static ExecutorService t;
   private static final Set<CompletableFuture<?>> w;
   private static volatile boolean v;
   private static final String a;

   static <T> CompletableFuture<T> submit(Supplier<T> var0) {
      long var1 = 64408167585894L;
      long var3 = var1 ^ 59341869346590L;
      CompletableFuture var5 = new CompletableFuture();
      if (v) {
         var5.cancel(false);
         return var5;
      } else {
         w.add(var5);

         try {
            t.execute(() -> {
               boolean var4 = false;
               if (var3 > 1L) {
                  boolean var10 = false /* VF: Semaphore variable */;

                  label106: {
                     label107: {
                        try {
                           var10 = true;
                           if (v) {
                              var5.cancel(false);
                              var10 = false;
                              break label106;
                           }

                           Object var5x = var0.get();
                           boolean var10000 = v;
                           boolean var10001 = false;
                           if (var3 > 0L) {
                              if (true) {
                                 if (!v && var5.complete(var5x)) {
                                    var10 = false;
                                    break label107;
                                 }

                                 var10000 = var5x instanceof MountCouldNotLoadVehicle;
                              }

                              var10001 = false;
                           }

                           if (var10001) {
                              var10 = false;
                              return;
                           }

                           if (var10000) {
                              MountCouldNotLoadVehicle var6 = (MountCouldNotLoadVehicle)var5x;
                              var6.releaseCpu();
                              var10 = false;
                           } else {
                              var10 = false;
                           }
                           break label107;
                        } catch (Throwable var11) {
                           var5.completeExceptionally(var11);
                           var10 = false;
                        } finally {
                           if (var10) {
                              w.remove(var5);
                           }
                        }

                        w.remove(var5);
                        return;
                     }

                     w.remove(var5);
                     return;
                  }

                  w.remove(var5);
               }
            });
         } catch (RejectedExecutionException var7) {
            w.remove(var5);
            var5.completeExceptionally(var7);
         }

         return var5;
      }
   }

   static synchronized void open() {
      v = false;
      if (t == null || t.isShutdown()) {
         t = new ThreadPoolExecutor(3, 3, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(32), var2 -> dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var2, a));
      }
   }

   static synchronized void close() {
      boolean var1 = false;
      v = true;
      t.shutdownNow();

      for (CompletableFuture _f_var1 : w) {
         if (_f_var1.isDone() && !_f_var1.isCompletedExceptionally() && !_f_var1.isCancelled() && _f_var1.getNow(null) instanceof MountCouldNotLoadVehicle var3) {
            var3.releaseCpu();
         }

         _f_var1.cancel(false);
      }

      w.clear();
   }
   static {
      _vf_static: {
      char[] var10001 = "1\u00136p\u0010\u0004.&\u00076i\u001e\u0018".toCharArray();
      int var10003 = var10001.length;
      int var0 = 0;
      char[] var14 = var10001;
      int var7 = var10003;
      char[] var20;
      int var10004;
      char var10005;
      byte var10006;
      if (var10003 <= 1) {
         var20 = var10001;
         var10004 = var0;
         var10005 = var10001[var0];
         switch (var0 % 7) {
            case 0:
               var10006 = 97;
               break;
            case 1:
               var10006 = 102;
               break;
            case 2:
               var10006 = 68;
               break;
            case 3:
               var10006 = 8;
               break;
            case 4:
               var10006 = 121;
               break;
            case 5:
               var10006 = 125;
               break;
            default:
               var10006 = 14;
         }
      } else {
         var14 = var10001;
         var7 = var10003;
         if (var10003 <= var0) {
            String var28 = new String(var10001).intern();
            byte var12 = -1;
            a = var28;
            t = new ThreadPoolExecutor(3, 3, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(32), var2 -> dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var2, a));
            w = ConcurrentHashMap.newKeySet();
            break _vf_static;
         }

         var20 = var10001;
         var10004 = var0;
         var10005 = var10001[var0];
         switch (var0 % 7) {
            case 0:
               var10006 = 97;
               break;
            case 1:
               var10006 = 102;
               break;
            case 2:
               var10006 = 68;
               break;
            case 3:
               var10006 = 8;
               break;
            case 4:
               var10006 = 121;
               break;
            case 5:
               var10006 = 125;
               break;
            default:
               var10006 = 14;
         }
      }

      while (true) {
         var20[var10004] = (char)(var10005 ^ var10006);
         var0++;
         if (var7 == 0) {
            var10004 = var7;
            var20 = var14;
            var10005 = var14[var7];
            switch (var0 % 7) {
               case 0:
                  var10006 = 97;
                  break;
               case 1:
                  var10006 = 102;
                  break;
               case 2:
                  var10006 = 68;
                  break;
               case 3:
                  var10006 = 8;
                  break;
               case 4:
                  var10006 = 121;
                  break;
               case 5:
                  var10006 = 125;
                  break;
               default:
                  var10006 = 14;
            }
         } else {
            if (var7 <= var0) {
               String var27 = new String(var14).intern();
               byte var11 = -1;
               a = var27;
               t = new ThreadPoolExecutor(3, 3, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(32), var2 -> dev.purxiy.loader.fabric.bridge.RenderBridge.visualWorker(var2, a));
               w = ConcurrentHashMap.newKeySet();
               break _vf_static;
            }

            var20 = var14;
            var10004 = var0;
            var10005 = var14[var0];
            switch (var0 % 7) {
               case 0:
                  var10006 = 97;
                  break;
               case 1:
                  var10006 = 102;
                  break;
               case 2:
                  var10006 = 68;
                  break;
               case 3:
                  var10006 = 8;
                  break;
               case 4:
                  var10006 = 121;
                  break;
               case 5:
                  var10006 = 125;
                  break;
               default:
                  var10006 = 14;
            }
         }
      }
   
      }
   }
}
