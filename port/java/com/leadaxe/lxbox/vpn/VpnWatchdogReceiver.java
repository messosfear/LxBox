package com.leadaxe.lxbox.vpn;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.leadaxe.lxbox.R.string;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VpnWatchdogReceiver extends BroadcastReceiver {
   @NotNull
   public static final VpnWatchdogReceiver.Companion Companion = new VpnWatchdogReceiver.Companion(null);
   @NotNull
   private static final String TAG = "VpnWatchdog";

   public void onReceive(@NotNull Context context, @Nullable Intent intent) {
      Intrinsics.checkNotNullParameter(context, "context");
      Context ctx = context.getApplicationContext();
      BootReceiver.Companion var10000 = BootReceiver.Companion;
      Intrinsics.checkNotNull(ctx);
      if (!var10000.isVpnDesired(ctx)) {
         Log.d("VpnWatchdog", "[vpn §428] alarm fired, VPN not desired — ignore");
      } else {
         VpnStatus status = TunnelState.INSTANCE.getStatus();
         if (status != VpnStatus.Stopped) {
            Log.d("VpnWatchdog", "[vpn §428] alarm fired, service alive (status=" + status.name() + ") — re-arm");
            VpnWatchdog.INSTANCE.arm(ctx);
         } else {
            int n = BootReceiver.Companion.noteStickyRestart(BootReceiver.Companion, ctx, 0L);
            Log.w("VpnWatchdog", "[vpn §428] alarm fired, VPN desired but service dead — restart #" + n);
            if (n >= 3) {
               BootReceiver.Companion.setVpnDesired(ctx, false);
               ServiceNotification.Companion
                  .showAlert(ctx, L10n.INSTANCE.str(ctx, string.sticky_restart_storm_title), L10n.INSTANCE.str(ctx, string.sticky_restart_storm_text));
            } else {
               BoxVpnService.Companion.start(ctx);
            }
         }
      }
   }

      public static final class Companion {
      private Companion() {
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
