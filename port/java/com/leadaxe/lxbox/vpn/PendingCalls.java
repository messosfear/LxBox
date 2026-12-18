package com.leadaxe.lxbox.vpn;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import org.jetbrains.annotations.NotNull;

public final class PendingCalls<T> {
   @NotNull
   private final AtomicLong next = new AtomicLong(0L);
   @NotNull
   private final ConcurrentHashMap<Long, PendingCalls.Entry<T>> entries = new ConcurrentHashMap<>();

   public final int getSize() {
      return this.entries.size();
   }

   @NotNull
   public final Pair<Long, PendingCalls.Entry<T>> open() {
      long id = this.next.incrementAndGet();
      PendingCalls.Entry e = new PendingCalls.Entry();
      this.entries.put(id, e);
      return TuplesKt.to(id, e);
   }

   public final boolean ack(long id) {
      PendingCalls.Entry var10000 = this.entries.get(id);
      if (var10000 == null) {
         return false;
      } else {
         PendingCalls.Entry e = var10000;
         e.getAcked().complete(Unit.INSTANCE);
         return true;
      }
   }

   public final boolean complete(long id, T value) {
      PendingCalls.Entry var10000 = this.entries.remove(id);
      if (var10000 == null) {
         return false;
      } else {
         PendingCalls.Entry e = var10000;
         e.getAcked().complete(Unit.INSTANCE);
         return e.getResult().complete(value);
      }
   }

   public final void close(long id) {
      this.entries.remove(id);
   }

      public static final class Entry<T> {
      @NotNull
      private final CompletableDeferred<Unit> acked = CompletableDeferredKt.CompletableDeferred(null);
      @NotNull
      private final CompletableDeferred<T> result = CompletableDeferredKt.CompletableDeferred(null);

      @NotNull
      public final CompletableDeferred<Unit> getAcked() {
         return this.acked;
      }

      @NotNull
      public final CompletableDeferred<T> getResult() {
         return this.result;
      }
   }
}
