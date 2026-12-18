package com.leadaxe.lxbox.vpn;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BgExitState {
   private final boolean tunnelStopped;
   private final boolean serviceAlive;
   private final boolean uiAttached;
   private final int nativeWindows;
   private final int holds;
   private final int activeCalls;
   private final boolean taildropBusy;
   private final boolean watchdogPending;
   private final boolean probeActive;
   private final boolean startPending;
   private final boolean pendingReplies;

   public BgExitState(
      boolean tunnelStopped,
      boolean serviceAlive,
      boolean uiAttached,
      int nativeWindows,
      int holds,
      int activeCalls,
      boolean taildropBusy,
      boolean watchdogPending,
      boolean probeActive,
      boolean startPending,
      boolean pendingReplies
   ) {
      this.tunnelStopped = tunnelStopped;
      this.serviceAlive = serviceAlive;
      this.uiAttached = uiAttached;
      this.nativeWindows = nativeWindows;
      this.holds = holds;
      this.activeCalls = activeCalls;
      this.taildropBusy = taildropBusy;
      this.watchdogPending = watchdogPending;
      this.probeActive = probeActive;
      this.startPending = startPending;
      this.pendingReplies = pendingReplies;
   }

   public final boolean getTunnelStopped() {
      return this.tunnelStopped;
   }

   public final boolean getServiceAlive() {
      return this.serviceAlive;
   }

   public final boolean getUiAttached() {
      return this.uiAttached;
   }

   public final int getNativeWindows() {
      return this.nativeWindows;
   }

   public final int getHolds() {
      return this.holds;
   }

   public final int getActiveCalls() {
      return this.activeCalls;
   }

   public final boolean getTaildropBusy() {
      return this.taildropBusy;
   }

   public final boolean getWatchdogPending() {
      return this.watchdogPending;
   }

   public final boolean getProbeActive() {
      return this.probeActive;
   }

   public final boolean getStartPending() {
      return this.startPending;
   }

   public final boolean getPendingReplies() {
      return this.pendingReplies;
   }

   public final boolean component1() {
      return this.tunnelStopped;
   }

   public final boolean component2() {
      return this.serviceAlive;
   }

   public final boolean component3() {
      return this.uiAttached;
   }

   public final int component4() {
      return this.nativeWindows;
   }

   public final int component5() {
      return this.holds;
   }

   public final int component6() {
      return this.activeCalls;
   }

   public final boolean component7() {
      return this.taildropBusy;
   }

   public final boolean component8() {
      return this.watchdogPending;
   }

   public final boolean component9() {
      return this.probeActive;
   }

   public final boolean component10() {
      return this.startPending;
   }

   public final boolean component11() {
      return this.pendingReplies;
   }

   @NotNull
   public final BgExitState copy(
      boolean tunnelStopped,
      boolean serviceAlive,
      boolean uiAttached,
      int nativeWindows,
      int holds,
      int activeCalls,
      boolean taildropBusy,
      boolean watchdogPending,
      boolean probeActive,
      boolean startPending,
      boolean pendingReplies
   ) {
      return new BgExitState(
         tunnelStopped, serviceAlive, uiAttached, nativeWindows, holds, activeCalls, taildropBusy, watchdogPending, probeActive, startPending, pendingReplies
      );
   }

   // $VF: synthetic method
   public static BgExitState copy$default(
      BgExitState var0,
      boolean var1,
      boolean var2,
      boolean var3,
      int var4,
      int var5,
      int var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      int var12,
      Object var13
   ) {
      if ((var12 & 1) != 0) {
         var1 = var0.tunnelStopped;
      }

      if ((var12 & 2) != 0) {
         var2 = var0.serviceAlive;
      }

      if ((var12 & 4) != 0) {
         var3 = var0.uiAttached;
      }

      if ((var12 & 8) != 0) {
         var4 = var0.nativeWindows;
      }

      if ((var12 & 16) != 0) {
         var5 = var0.holds;
      }

      if ((var12 & 32) != 0) {
         var6 = var0.activeCalls;
      }

      if ((var12 & 64) != 0) {
         var7 = var0.taildropBusy;
      }

      if ((var12 & 128) != 0) {
         var8 = var0.watchdogPending;
      }

      if ((var12 & 256) != 0) {
         var9 = var0.probeActive;
      }

      if ((var12 & 512) != 0) {
         var10 = var0.startPending;
      }

      if ((var12 & 1024) != 0) {
         var11 = var0.pendingReplies;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @NotNull
   @Override
   public String toString() {
      return "BgExitState(tunnelStopped="
         + this.tunnelStopped
         + ", serviceAlive="
         + this.serviceAlive
         + ", uiAttached="
         + this.uiAttached
         + ", nativeWindows="
         + this.nativeWindows
         + ", holds="
         + this.holds
         + ", activeCalls="
         + this.activeCalls
         + ", taildropBusy="
         + this.taildropBusy
         + ", watchdogPending="
         + this.watchdogPending
         + ", probeActive="
         + this.probeActive
         + ", startPending="
         + this.startPending
         + ", pendingReplies="
         + this.pendingReplies
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Boolean.hashCode(this.tunnelStopped);
      result = result * 31 + Boolean.hashCode(this.serviceAlive);
      result = result * 31 + Boolean.hashCode(this.uiAttached);
      result = result * 31 + Integer.hashCode(this.nativeWindows);
      result = result * 31 + Integer.hashCode(this.holds);
      result = result * 31 + Integer.hashCode(this.activeCalls);
      result = result * 31 + Boolean.hashCode(this.taildropBusy);
      result = result * 31 + Boolean.hashCode(this.watchdogPending);
      result = result * 31 + Boolean.hashCode(this.probeActive);
      result = result * 31 + Boolean.hashCode(this.startPending);
      return result * 31 + Boolean.hashCode(this.pendingReplies);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BgExitState var2)) {
         return false;
      } else if (this.tunnelStopped != var2.tunnelStopped) {
         return false;
      } else if (this.serviceAlive != var2.serviceAlive) {
         return false;
      } else if (this.uiAttached != var2.uiAttached) {
         return false;
      } else if (this.nativeWindows != var2.nativeWindows) {
         return false;
      } else if (this.holds != var2.holds) {
         return false;
      } else if (this.activeCalls != var2.activeCalls) {
         return false;
      } else if (this.taildropBusy != var2.taildropBusy) {
         return false;
      } else if (this.watchdogPending != var2.watchdogPending) {
         return false;
      } else if (this.probeActive != var2.probeActive) {
         return false;
      } else {
         return this.startPending != var2.startPending ? false : this.pendingReplies == var2.pendingReplies;
      }
   }
}
