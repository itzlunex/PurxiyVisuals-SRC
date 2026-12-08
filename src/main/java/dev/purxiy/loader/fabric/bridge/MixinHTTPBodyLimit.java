package dev.purxiy.loader.fabric.bridge;

import java.io.IOException;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.BodySubscribers;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;

public final class MixinHTTPBodyLimit implements BodySubscriber<byte[]> {
   private final BodySubscriber<byte[]> delegate = BodySubscribers.ofByteArray();
   private final int limit;
   private Subscription subscription;
   private long received;
   private boolean terminal;

   private MixinHTTPBodyLimit(int limit) {
      if (limit >= 1 && limit <= 8388608) {
         this.limit = limit;
      } else {
         throw new IllegalArgumentException("HTTP body limit");
      }
   }

   public static BodyHandler<byte[]> handler(int limit) {
      return info -> new MixinHTTPBodyLimit(limit);
   }

   @Override
   public CompletionStage<byte[]> getBody() {
      return this.delegate.getBody();
   }

   @Override
   public void onSubscribe(Subscription subscription) {
      if (this.subscription != null) {
         subscription.cancel();
      } else {
         this.subscription = subscription;
         this.delegate.onSubscribe(subscription);
      }
   }

   public void onNext(List<ByteBuffer> buffers) {
      if (!this.terminal) {
         for (ByteBuffer buffer : buffers) {
            this.received = this.received + (long)buffer.remaining();
         }

         if (this.received > (long)this.limit) {
            this.terminal = true;
            this.subscription.cancel();
            this.delegate.onError(new IOException("HTTP body size limit"));
         } else {
            this.delegate.onNext(buffers);
         }
      }
   }

   @Override
   public void onError(Throwable failure) {
      if (!this.terminal) {
         this.terminal = true;
         this.delegate.onError(failure);
      }
   }

   @Override
   public void onComplete() {
      if (!this.terminal) {
         this.terminal = true;
         this.delegate.onComplete();
      }
   }
}
