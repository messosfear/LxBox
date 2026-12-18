package com.leadaxe.lxbox.automation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import android.util.Log;
import com.leadaxe.lxbox.MainActivity;
import com.leadaxe.lxbox.vpn.AutomationRelay;
import com.leadaxe.lxbox.vpn.BootReceiver;
import com.leadaxe.lxbox.vpn.BoxVpnService;
import com.leadaxe.lxbox.vpn.TunnelState;
import com.leadaxe.lxbox.vpn.VpnStatus;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class LocaleSettingReceiver extends BroadcastReceiver {
   @NotNull
   public static final LocaleSettingReceiver.Companion Companion = new LocaleSettingReceiver.Companion(null);
   @NotNull
   private static final String TAG = "LocaleSetting";

   public void onReceive(@NotNull Context context, @NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(intent, "intent");

      try {
         if (!Intrinsics.areEqual(intent.getAction(), "com.twofortyfouram.locale.intent.action.FIRE_SETTING")) {
            return;
         }

         Pair parsed = LocaleApi.INSTANCE.parseSetting(intent.getBundleExtra("com.twofortyfouram.locale.intent.extra.BUNDLE"));
         if (parsed == null) {
            Log.w("LocaleSetting", "FIRE_SETTING — invalid/missing bundle, ignored");
            return;
         }

         String cmd = (String)parsed.component1();
         Map args = (Map)parsed.component2();
         Log.d("LocaleSetting", "fire cmd=" + cmd + " args=" + args);
         switch (cmd.hashCode()) {
            case -2130444023:
               if (cmd.equals("start-vpn")) {
                  BoxVpnService.Companion.start(context);
                  return;
               }
               break;
            case -853594373:
               if (cmd.equals("toggle-vpn")) {
                  this.handleToggle(context);
                  return;
               }
               break;
            case 1713665193:
               if (cmd.equals("stop-vpn")) {
                  BoxVpnService.Companion.stop(context);
                  return;
               }
         }

         AutomationRelay.INSTANCE.handleAutomationAction(cmd, args);
      } catch (Throwable var8) {
         Log.e("LocaleSetting", "onReceive failed", var8);
      }
   }

   private final void handleToggle(Context context) {
      if (TunnelState.INSTANCE.getStatus() == VpnStatus.Started) {
         BoxVpnService.Companion.stop(context);
      } else {
         if (BootReceiver.Companion.hasTun(context) && VpnService.prepare(context.getApplicationContext()) != null) {
            Intent var3 = new Intent(context, MainActivity.class);
            int $i$a$_apply_LocaleSettingReceiver$handleToggle$launch$1_1_70_0 = 0;
            var3.putExtra("action", "toggle");
            var3.addFlags(268435456);
            context.startActivity(var3);
         } else {
            BoxVpnService.Companion.start(context);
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
