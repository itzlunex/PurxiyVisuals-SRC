package dev.purxiy.loader.net;

import java.io.ByteArrayOutputStream;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;

public final class BoundedBody implements BodySubscriber<byte[]> {
   private final int limit;
   private final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
   private final CompletableFuture<byte[]> body = new CompletableFuture<>();
   private Subscription subscription;
   private static String[] a;
   private static String[] b;

   private BoundedBody(int var1) {
      this.limit = var1;
   }

   public static native BodyHandler<byte[]> handler(int var0);

   @Override
   public native CompletionStage<byte[]> getBody();

   @Override
   public native void onSubscribe(Subscription var1);

   public native void onNext(List<ByteBuffer> var1);

   @Override
   public native void onError(Throwable var1);

   @Override
   public native void onComplete();

   static {
   }
}
