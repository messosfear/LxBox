package com.leadaxe.lxbox.vpn;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ProbeSessionKt {
   public static final boolean probeMayStopMonitor(boolean vpnClientAlive, @NotNull VpnStatus vpnStatus) {
      Intrinsics.checkNotNullParameter(vpnStatus, "vpnStatus");
      return !vpnClientAlive && vpnStatus == VpnStatus.Stopped;
   }
}
