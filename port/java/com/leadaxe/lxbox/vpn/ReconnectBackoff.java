package com.leadaxe.lxbox.vpn;

import kotlin.ranges.RangesKt;

public final class ReconnectBackoff {
   private final long startMs;
   private final long maxMs;
   private long nextMs;
   private boolean failureReported;

   public ReconnectBackoff(long startMs, long maxMs) {
      this.startMs = startMs;
      this.maxMs = maxMs;
      this.nextMs = this.startMs;
   }

   public final synchronized long next() {
      long d = this.nextMs;
      this.nextMs = RangesKt.coerceAtMost(this.nextMs * 2, this.maxMs);
      return d;
   }

   public final synchronized boolean firstFailure() {
      if (this.failureReported) {
         return false;
      } else {
         this.failureReported = true;
         return true;
      }
   }

   public final synchronized void reset() {
      this.nextMs = this.startMs;
      this.failureReported = false;
   }
}
