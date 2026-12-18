package com.leadaxe.lxbox.vpn;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.VpnService;
import android.util.Log;
import com.leadaxe.lxbox.MainActivity;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class LxBoxIntentReceiver extends BroadcastReceiver {
   @NotNull
   public static final LxBoxIntentReceiver.Companion Companion = new LxBoxIntentReceiver.Companion(null);
   @NotNull
   private static final String TAG = "LxBoxIntent";
   @NotNull
   public static final String ACTION_START_VPN = "com.leadaxe.lxbox.START_VPN";
   @NotNull
   public static final String ACTION_STOP_VPN = "com.leadaxe.lxbox.STOP_VPN";
   @NotNull
   public static final String ACTION_TOGGLE_VPN = "com.leadaxe.lxbox.TOGGLE_VPN";
   @NotNull
   public static final String ACTION_SWITCH_NODE = "com.leadaxe.lxbox.SWITCH_NODE";
   @NotNull
   public static final String ACTION_SET_GROUP = "com.leadaxe.lxbox.SET_GROUP";
   @NotNull
   public static final String ACTION_REBUILD_CONFIG = "com.leadaxe.lxbox.REBUILD_CONFIG";
   @NotNull
   public static final String ACTION_REFRESH_SUBS = "com.leadaxe.lxbox.REFRESH_SUBS";
   @NotNull
   public static final String ACTION_RESET_NETWORK = "com.leadaxe.lxbox.RESET_NETWORK";
   @NotNull
   public static final String ACTION_URLTEST_GROUP = "com.leadaxe.lxbox.URLTEST_GROUP";
   @NotNull
   public static final String ACTION_URLTEST_ALL = "com.leadaxe.lxbox.URLTEST_ALL";
   @NotNull
   public static final String EXTRA_TAG = "tag";
   @NotNull
   public static final String EXTRA_GROUP = "group";
   @NotNull
   public static final String EXTRA_FORCE = "force";

   public void onReceive(@NotNull Context context, @NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(intent, "intent");

      try {
         this.dispatch(context, intent);
      } catch (Throwable var4) {
         Log.e("LxBoxIntent", "onReceive failed for " + intent.getAction(), var4);
      }
   }

   private final void dispatch(Context context, Intent intent) {
      String var10000 = intent.getAction();
      if (var10000 != null) {
         String action = var10000;
         var10000 = intent.getPackage();
         if (var10000 == null) {
            var10000 = "<unknown>";
         }

         String callerPkg = var10000;
         Log.d("LxBoxIntent", "received " + action + " from " + callerPkg);
         switch (action.hashCode()) {
            case -1463663103:
               if (action.equals("com.leadaxe.lxbox.TOGGLE_VPN")) {
                  this.handleToggle(context);
                  return;
               }
               break;
            case -1307703029:
               if (action.equals("com.leadaxe.lxbox.URLTEST_ALL")) {
                  this.forward(context, "urltest-all", MapsKt.emptyMap());
                  return;
               }
               break;
            case -953610102:
               if (action.equals("com.leadaxe.lxbox.SET_GROUP")) {
                  String group = intent.getStringExtra("group");
                  CharSequence var12 = group;
                  if (var12 == null || var12.length() == 0) {
                     Log.w("LxBoxIntent", "SET_GROUP missing extra 'group'");
                     return;
                  }

                  this.forward(context, "set-group", MapsKt.mapOf(TuplesKt.to("group", group)));
                  return;
               }
               break;
            case -623738945:
               if (action.equals("com.leadaxe.lxbox.START_VPN")) {
                  BoxVpnService.Companion.start(context);
                  return;
               }
               break;
            case -229787697:
               if (action.equals("com.leadaxe.lxbox.REFRESH_SUBS")) {
                  boolean force = intent.getBooleanExtra("force", false);
                  this.forward(context, "refresh-subs", MapsKt.mapOf(TuplesKt.to("force", force)));
                  return;
               }
               break;
            case 350765717:
               if (action.equals("com.leadaxe.lxbox.SWITCH_NODE")) {
                  String tag = intent.getStringExtra("tag");
                  CharSequence var11 = tag;
                  if (var11 == null || var11.length() == 0) {
                     Log.w("LxBoxIntent", "SWITCH_NODE missing extra 'tag'");
                     return;
                  }

                  this.forward(context, "switch-node", MapsKt.mapOf(TuplesKt.to("tag", tag)));
                  return;
               }
               break;
            case 519227238:
               if (action.equals("com.leadaxe.lxbox.RESET_NETWORK")) {
                  this.forward(context, "reset-network", MapsKt.emptyMap());
                  return;
               }
               break;
            case 1036763294:
               if (action.equals("com.leadaxe.lxbox.REBUILD_CONFIG")) {
                  this.forward(context, "rebuild-config", MapsKt.emptyMap());
                  return;
               }
               break;
            case 1071895983:
               if (action.equals("com.leadaxe.lxbox.STOP_VPN")) {
                  BoxVpnService.Companion.stop(context);
                  return;
               }
               break;
            case 1728532329:
               if (action.equals("com.leadaxe.lxbox.URLTEST_GROUP")) {
                  String group = intent.getStringExtra("group");
                  CharSequence var7 = group;
                  if (var7 == null || var7.length() == 0) {
                     Log.w("LxBoxIntent", "URLTEST_GROUP missing extra 'group'");
                     return;
                  }

                  this.forward(context, "urltest-group", MapsKt.mapOf(TuplesKt.to("group", group)));
                  return;
               }
         }

         Log.w("LxBoxIntent", "unknown action " + action);
      }
   }

   private final void handleToggle(Context context) {
      if (TunnelState.INSTANCE.getStatus() == VpnStatus.Started) {
         BoxVpnService.Companion.stop(context);
      } else {
         if (BootReceiver.Companion.hasTun(context) && VpnService.prepare(context.getApplicationContext()) != null) {
            Intent var3 = new Intent(context, MainActivity.class);
            int $i$a$_apply_LxBoxIntentReceiver$handleToggle$launch$1_1_142_0 = 0;
            var3.putExtra("action", "toggle");
            var3.addFlags(268435456);
            context.startActivity(var3);
         } else {
            BoxVpnService.Companion.start(context);
         }
      }
   }

   private final void forward(Context context, String name, Map<String, ? extends Object> args) {
      AutomationRelay.INSTANCE.handleAutomationAction(name, args);
   }

      public static final class Companion {
      private Companion() {
      }

      public final void setEnabled(@NotNull Context ctx, boolean enabled) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         PackageManager pm = ctx.getPackageManager();
         int state = enabled ? 1 : 2;
         ComponentName[] var6 = new ComponentName[]{
            new ComponentName(ctx, LxBoxIntentReceiver.class),
            new ComponentName(ctx, "com.leadaxe.lxbox.automation.LocaleSettingReceiver"),
            new ComponentName(ctx, "com.leadaxe.lxbox.automation.LocaleConditionReceiver")
         };

         for (ComponentName c : CollectionsKt.listOf(var6)) {
            pm.setComponentEnabledSetting(c, state, 1);
         }

         Log.d("LxBoxIntent", "automation receivers " + (enabled ? "enabled" : "disabled") + " (raw + Locale)");
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
