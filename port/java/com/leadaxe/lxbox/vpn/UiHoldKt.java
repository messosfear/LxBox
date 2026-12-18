package com.leadaxe.lxbox.vpn;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class UiHoldKt {
   public static final boolean uiHoldWanted(@NotNull VpnStatus status, boolean uiAttached, int pendingCalls) {
      Intrinsics.checkNotNullParameter(status, "status");
      return uiAttached && (status != VpnStatus.Stopped || pendingCalls > 0);
   }

   // $VF: synthetic method
   public static boolean uiHoldWanted$default(VpnStatus var0, boolean var1, int var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = 0;
      }

      return uiHoldWanted(var0, var1, var2);
   }
}
