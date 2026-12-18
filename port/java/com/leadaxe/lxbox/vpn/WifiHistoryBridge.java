package com.leadaxe.lxbox.vpn;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WifiHistoryBridge {
   @NotNull
   public static final WifiHistoryBridge INSTANCE = new WifiHistoryBridge();
   @NotNull
   private static final String TAG = "WifiHistoryBridge";
   @NotNull
   private static final String METHOD_ON_WIFI_SEEN = "onWifiSeen";
   @Nullable
   private static volatile MethodChannel channel;
   @NotNull
   private static final Handler handler = new Handler(Looper.getMainLooper());

   private WifiHistoryBridge() {
   }

   public final void attach(@NotNull MethodChannel ch) {
      Intrinsics.checkNotNullParameter(ch, "ch");
      channel = ch;
   }

   public final void detach() {
      channel = null;
   }

   public final void notifySeen(@NotNull String ssid, @NotNull String bssid) {
      Intrinsics.checkNotNullParameter(ssid, "ssid");
      Intrinsics.checkNotNullParameter(bssid, "bssid");
      if (channel == null) {
         WifiHistoryBridge $this$notifySeen_u24lambda_u240_1 = this;
         int $i$a$_run_WifiHistoryBridge$notifySeen$ch$1_1_168_0 = 0;
         Log.w("WifiHistoryBridge", "notifySeen but channel not attached, dropped");
      } else {
         MethodChannel ch = channel;
         handler.post(() -> WifiHistoryBridge.notifySeen$lambda$1($ch, 0, $bssid));
      }
   }

   private static final void notifySeen$lambda$1(MethodChannel $ch, String $ssid, String $bssid) {
      Pair[] var3 = new Pair[]{TuplesKt.to("ssid", $ssid), TuplesKt.to("bssid", $bssid)};
      $ch.invokeMethod("onWifiSeen", MapsKt.mapOf(var3));
   }
}
