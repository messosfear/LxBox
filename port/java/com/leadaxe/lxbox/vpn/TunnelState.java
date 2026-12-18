package com.leadaxe.lxbox.vpn;

import android.os.SystemClock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TunnelState {
   @NotNull
   public static final TunnelState INSTANCE = new TunnelState();
   @NotNull
   private static volatile TunnelState.Snapshot state = new TunnelState.Snapshot(null, false, 0L, false, 15, null);
   @NotNull
   private static volatile Function0<Long> clock = TunnelState::clock$lambda$0;
   private static long seq;
   @NotNull
   private static final Lazy epoch$delegate = LazyKt.lazy(TunnelState::epoch_delegate$lambda$0);
   private static long mirrorEpoch = Long.MIN_VALUE;
   private static long mirrorSeq = Long.MIN_VALUE;

   private TunnelState() {
   }

   @NotNull
   public final Function0<Long> getClock$app_debug() {
      return clock;
   }

   public final void setClock$app_debug(@NotNull Function0<Long> var1) {
      clock = var1;
   }

   @NotNull
   public final TunnelState.Snapshot getSnapshot() {
      return state;
   }

   @NotNull
   public final VpnStatus getStatus() {
      return state.getStatus();
   }

   public final boolean getRevoked() {
      return state.getRevoked();
   }

   public final long getStartedElapsedMs() {
      return state.getStartedElapsedMs();
   }

   public final boolean getSessionAllowBypass() {
      return state.getSessionAllowBypass();
   }

   public final synchronized void setStatus$app_debug(@NotNull VpnStatus s, boolean revoked) {
      Intrinsics.checkNotNullParameter(s, "s");
      TunnelState.Snapshot cur = state;

      boolean newRevoked = switch (s) {
         case Starting, Started -> false;
         default -> revoked;
      };

      long newStarted = switch (s) {
         case Started -> cur.getStartedElapsedMs() == 0L ? ((Number)clock.invoke()).longValue() : cur.getStartedElapsedMs();
         case Stopped -> 0L;
         default -> cur.getStartedElapsedMs();
      };
      state = TunnelState.Snapshot.copy(cur, s, newRevoked, newStarted, false);
      int var7 = seq++;
   }

   // $VF: synthetic method
   public static void setStatus$app_debug$default(TunnelState var0, VpnStatus var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      var0.setStatus$app_debug(var1, var2);
   }

   public final synchronized void restoreRevoked$app_debug() {
      if (state.getStatus() == VpnStatus.Stopped && !state.getRevoked()) {
         state = TunnelState.Snapshot.copy(state, null, true, 0L, false);
         int var1 = seq++;
      }
   }

   public final synchronized void setSessionAllowBypass$app_debug(boolean v) {
      state = TunnelState.Snapshot.copy(state, null, false, 0L, v);
      int var2 = seq++;
   }

   private final long getEpoch() {
      Lazy var1 = epoch$delegate;
      return ((Number)var1.getValue()).longValue();
   }

   @NotNull
   public final synchronized TunnelState.Wire wire() {
      return new TunnelState.Wire(this.getEpoch(), seq, state);
   }

   public final synchronized boolean acceptMirror$app_debug(@NotNull TunnelState.Wire w) {
      Intrinsics.checkNotNullParameter(w, "w");
      boolean newer = w.getEpoch() > mirrorEpoch || w.getEpoch() == mirrorEpoch && w.getSeq() > mirrorSeq;
      if (!newer) {
         return false;
      } else {
         mirrorEpoch = w.getEpoch();
         mirrorSeq = w.getSeq();
         state = w.getSnapshot();
         return true;
      }
   }

   public final synchronized void resetForTest$app_debug() {
      state = new TunnelState.Snapshot(null, false, 0L, false, 15, null);
      seq = 0L;
      mirrorEpoch = Long.MIN_VALUE;
      mirrorSeq = Long.MIN_VALUE;
   }

   private static final long clock$lambda$0() {
      return SystemClock.elapsedRealtime();
   }

   private static final long epoch_delegate$lambda$0() {
      return ((Number)clock.invoke()).longValue();
   }

      public static final class Snapshot {
      @NotNull
      private final VpnStatus status;
      private final boolean revoked;
      private final long startedElapsedMs;
      private final boolean sessionAllowBypass;

      public Snapshot(@NotNull VpnStatus status, boolean revoked, long startedElapsedMs, boolean sessionAllowBypass) {

super();
         Intrinsics.checkNotNullParameter(status, "status");

         this.status = status;
         this.revoked = revoked;
         this.startedElapsedMs = startedElapsedMs;
         this.sessionAllowBypass = sessionAllowBypass;
      }

      // $VF: synthetic method
      public Snapshot(VpnStatus var1, boolean var2, long var3, boolean var5, int var6, DefaultConstructorMarker var7) {

         if ((var6 & 1) != 0) {
this(var1, var2, var3, var5);
            var1 = VpnStatus.Stopped;
         }

         if ((var6 & 2) != 0) {
            var2 = false;
         }

         if ((var6 & 4) != 0) {
            var3 = 0L;
         }

         if ((var6 & 8) != 0) {
            var5 = false;
         }

      }

      @NotNull
      public final VpnStatus getStatus() {
         return this.status;
      }

      public final boolean getRevoked() {
         return this.revoked;
      }

      public final long getStartedElapsedMs() {
         return this.startedElapsedMs;
      }

      public final boolean getSessionAllowBypass() {
         return this.sessionAllowBypass;
      }

      @NotNull
      public final VpnStatus component1() {
         return this.status;
      }

      public final boolean component2() {
         return this.revoked;
      }

      public final long component3() {
         return this.startedElapsedMs;
      }

      public final boolean component4() {
         return this.sessionAllowBypass;
      }

      @NotNull
      public final TunnelState.Snapshot copy(@NotNull VpnStatus status, boolean revoked, long startedElapsedMs, boolean sessionAllowBypass) {
         Intrinsics.checkNotNullParameter(status, "status");
         return new TunnelState.Snapshot(status, revoked, startedElapsedMs, sessionAllowBypass);
      }

      // $VF: synthetic method
      public static TunnelState.Snapshot copy$default(TunnelState.Snapshot var0, VpnStatus var1, boolean var2, long var3, boolean var5, int var6, Object var7) {
         if ((var6 & 1) != 0) {
            var1 = var0.status;
         }

         if ((var6 & 2) != 0) {
            var2 = var0.revoked;
         }

         if ((var6 & 4) != 0) {
            var3 = var0.startedElapsedMs;
         }

         if ((var6 & 8) != 0) {
            var5 = var0.sessionAllowBypass;
         }

         return var0.copy(var1, var2, var3, var5);
      }

      @NotNull
      @Override
      public String toString() {
         return "Snapshot(status="
            + this.status
            + ", revoked="
            + this.revoked
            + ", startedElapsedMs="
            + this.startedElapsedMs
            + ", sessionAllowBypass="
            + this.sessionAllowBypass
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.status.hashCode();
         result = result * 31 + Boolean.hashCode(this.revoked);
         result = result * 31 + Long.hashCode(this.startedElapsedMs);
         return result * 31 + Boolean.hashCode(this.sessionAllowBypass);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof TunnelState.Snapshot var2)) {
            return false;
         } else if (this.status != var2.status) {
            return false;
         } else if (this.revoked != var2.revoked) {
            return false;
         } else {
            return this.startedElapsedMs != var2.startedElapsedMs ? false : this.sessionAllowBypass == var2.sessionAllowBypass;
         }
      }

      public Snapshot() {

this(null, false, 0L, false, 15, null);

      }
   }

   // $VF: synthetic class
      public static final class WhenMappings {
      // $VF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[VpnStatus.values().length];

         try {
            var0[VpnStatus.Starting.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[VpnStatus.Started.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[VpnStatus.Stopped.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }

      public static final class Wire {
      private final long epoch;
      private final long seq;
      @NotNull
      private final TunnelState.Snapshot snapshot;

      public Wire(long epoch, long seq, @NotNull TunnelState.Snapshot snapshot) {

super();
         Intrinsics.checkNotNullParameter(snapshot, "snapshot");

         this.epoch = epoch;
         this.seq = seq;
         this.snapshot = snapshot;
      }

      public final long getEpoch() {
         return this.epoch;
      }

      public final long getSeq() {
         return this.seq;
      }

      @NotNull
      public final TunnelState.Snapshot getSnapshot() {
         return this.snapshot;
      }

      public final long component1() {
         return this.epoch;
      }

      public final long component2() {
         return this.seq;
      }

      @NotNull
      public final TunnelState.Snapshot component3() {
         return this.snapshot;
      }

      @NotNull
      public final TunnelState.Wire copy(long epoch, long seq, @NotNull TunnelState.Snapshot snapshot) {
         Intrinsics.checkNotNullParameter(snapshot, "snapshot");
         return new TunnelState.Wire(epoch, seq, snapshot);
      }

      // $VF: synthetic method
      public static TunnelState.Wire copy$default(TunnelState.Wire var0, long var1, long var3, TunnelState.Snapshot var5, int var6, Object var7) {
         if ((var6 & 1) != 0) {
            var1 = var0.epoch;
         }

         if ((var6 & 2) != 0) {
            var3 = var0.seq;
         }

         if ((var6 & 4) != 0) {
            var5 = var0.snapshot;
         }

         return var0.copy(var1, var3, var5);
      }

      @NotNull
      @Override
      public String toString() {
         return "Wire(epoch=" + this.epoch + ", seq=" + this.seq + ", snapshot=" + this.snapshot + ")";
      }

      @Override
      public int hashCode() {
         int result = Long.hashCode(this.epoch);
         result = result * 31 + Long.hashCode(this.seq);
         return result * 31 + this.snapshot.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof TunnelState.Wire var2)) {
            return false;
         } else if (this.epoch != var2.epoch) {
            return false;
         } else {
            return this.seq != var2.seq ? false : Intrinsics.areEqual(this.snapshot, var2.snapshot);
         }
      }
   }
}
