package dev.uwuclient.ee;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodySubscriber;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;

public final class s implements BodySubscriber<byte[]> {
   private final int limit;
   private final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
   private final CompletableFuture<byte[]> body = new CompletableFuture<>();
   private Subscription subscription;

   private s(int var1) {
      this.limit = var1;
   }

   public static BodyHandler<byte[]> handler(int var0) {
      if (var0 < 1) {
         throw new IllegalArgumentException("Body limit");
      } else {
         return var1 -> new s(var0);
      }
   }

   @Override
   public CompletionStage<byte[]> getBody() {
      return this.body;
   }

   @Override
   public void onSubscribe(Subscription var1) {
      this.subscription = var1;
      var1.request(1L);
   }

   public void onNext(List<ByteBuffer> var1) {
      for (ByteBuffer var3 : var1) {
         if (var3.remaining() > this.limit - this.bytes.size()) {
            this.subscription.cancel();
            this.body.completeExceptionally(new IOException("HTTP response limit"));
            return;
         }

         byte[] var4 = new byte[var3.remaining()];
         var3.get(var4);
         this.bytes.writeBytes(var4);
      }

      this.subscription.request(1L);
   }

   @Override
   public void onError(Throwable var1) {
      this.body.completeExceptionally(var1);
   }

   @Override
   public void onComplete() {
      this.body.complete(this.bytes.toByteArray());
   }
}
