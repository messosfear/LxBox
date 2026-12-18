package com.leadaxe.lxbox.vpn;

import android.util.Log;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class AutomationRelay {
   @NotNull
   public static final AutomationRelay INSTANCE = new AutomationRelay();
   @NotNull
   private static final String TAG = "VpnPlugin";

   private AutomationRelay() {
   }

   public final void handleAutomationAction(@NotNull String name, @NotNull Map<String, ? extends Object> args) {
      boolean var5;
      label19: {
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(args, "args");
         if (UiPresence.INSTANCE.isAttached()) {
            BgEventPipe var10000 = BgEventPipe.INSTANCE;
            Pair[] var4 = new Pair[]{TuplesKt.to("name", name), TuplesKt.to("args", args)};
            if (var10000.reliable("!automation", MapsKt.mapOf(var4))) {
               var5 = true;
               break label19;
            }
         }

         var5 = false;
      }

      boolean sent = var5;
      if (!sent) {
         Log.w("VpnPlugin", "[automation] handleAutomationAction(" + name + ") — no Flutter engine, skip");
      } else if (!UiHoldKt.uiHoldWanted$default(TunnelState.INSTANCE.getStatus(), true, 0, 4, null)) {
         Log.w("VpnPlugin", "[automation] " + name + " sent while the tunnel is stopped — it runs when the window is awake");
      }
   }

   public final void notifyStopRequested() {
      this.handleAutomationAction("vpn-stop-requested", MapsKt.emptyMap());
   }
}
