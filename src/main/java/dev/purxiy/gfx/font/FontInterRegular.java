package dev.purxiy.gfx.font;

import java.io.IOException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class FontInterRegular {
   public static final String PRELOAD = " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~áàâäãåçéèêëíìîïñóòôöõúùûüýÿÁÀÂÄÃÅÇÉÈÊËÍÌÎÏÑÓÒÔÖÕÚÙÛÜÝ€£¥©®°±×÷·•–—…‘’“”«»→←↑↓";
   public static final FontTexture ATLAS = new FontTexture();
   private static final ExecutorService WORKERS = Executors.newFixedThreadPool(2, new FontInterRegular.o());
   public static FontResource REGULAR;
   public static FontResource MEDIUM;
   public static FontResource SEMIBOLD;
   public static FontResource BOLD;
   public static FontResource ICONS;
   private static boolean loaded;

   private FontInterRegular() {
   }

   public static void load() {
      if (!loaded) {
         loaded = true;

         try {
            REGULAR = font("Inter Regular", "inter-regular.ttf");
            MEDIUM = font("Inter Medium", "inter-medium.ttf");
            SEMIBOLD = font("Inter SemiBold", "inter-semibold.ttf");
            BOLD = font("Inter Bold", "inter-bold.ttf");
            ICONS = font("Lucide", "lucide.ttf");
         } catch (IOException var4) {
            throw new IllegalStateException("Purxiy: failed to load fonts", var4);
         }

         for (FontResource font : new FontResource[]{MEDIUM, SEMIBOLD, REGULAR, BOLD}) {
            font.preload(
               " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~áàâäãåçéèêëíìîïñóòôöõúùûüýÿÁÀÂÄÃÅÇÉÈÊËÍÌÎÏÑÓÒÔÖÕÚÙÛÜÝ€£¥©®°±×÷·•–—…‘’“”«»→←↑↓"
            );
         }

         FontHelper_J.load();
      }
   }

   private static FontResource font(String name, String file) throws IOException {
      return new FontResource(name, "assets/purxiy/fonts/" + file, ATLAS, WORKERS);
   }

   private static final class o implements ThreadFactory {
      private final AtomicInteger counter = new AtomicInteger();

      @Override
      public Thread newThread(Runnable runnable) {
         String name = "Purxiy Glyph Worker #" + this.counter.incrementAndGet();
         Thread thread = AccessController.doPrivileged((PrivilegedAction<Thread>)(() -> new Thread(null, runnable, name, 0L, false)));
         thread.setContextClassLoader(FontInterRegular.class.getClassLoader());
         thread.setDaemon(true);
         thread.setPriority(4);
         return thread;
      }
   }
}
