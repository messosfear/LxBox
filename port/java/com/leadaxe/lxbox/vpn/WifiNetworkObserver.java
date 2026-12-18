package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.ConnectivityManager.NetworkCallback;
import android.net.NetworkRequest.Builder;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nWifiNetworkObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WifiNetworkObserver.kt\ncom/leadaxe/lxbox/vpn/WifiNetworkObserver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
public final class WifiNetworkObserver {
   @NotNull
   public static final WifiNetworkObserver.Companion Companion = new WifiNetworkObserver.Companion(null);
   @NotNull
   private final Context ctx;
   @NotNull
   private final ConnectivityManager cm;
   @NotNull
   private final Handler handler;
   @Nullable
   private String pendingSsid;
   @NotNull
   private String pendingBssid;
   @Nullable
   private Runnable pendingTimer;
   private boolean registered;
   @NotNull
   private final NetworkCallback callback;
   @NotNull
   private static final String TAG = "WifiNetObserver";
   public static final long STICKINESS_THRESHOLD_MS = 300000L;

   public WifiNetworkObserver(@NotNull Context ctx) {

super();
      Intrinsics.checkNotNullParameter(ctx, "ctx");

      this.ctx = ctx;
      Object var10001 = this.ctx.getSystemService("connectivity");
      Intrinsics.checkNotNull(var10001, "null cannot be cast to non-null type android.net.ConnectivityManager");
      this.cm = (ConnectivityManager)var10001;
      this.handler = new Handler(Looper.getMainLooper());
      this.pendingBssid = "";
      this.callback = new NetworkCallback() {
         public void onCapabilitiesChanged(Network net, NetworkCapabilities caps) {
            Intrinsics.checkNotNullParameter(net, "net");
            Intrinsics.checkNotNullParameter(caps, "caps");
            if (caps.hasTransport(1)) {
               Pair var10000 = WifiNetworkObserver.this.readWifi();
               if (var10000 != null) {
                  Pair state = var10000;
                  if (((CharSequence)state.getFirst()).length() != 0) {
                     WifiNetworkObserver.this.handlePending((String)state.getFirst(), (String)state.getSecond());
                  }
               }
            }
         }

         public void onLost(Network net) {
            Intrinsics.checkNotNullParameter(net, "net");
            WifiNetworkObserver.this.cancelPending();
         }
      };
   }

   public final synchronized void start() {
      if (!this.registered) {
         try {
            NetworkRequest req = new Builder().addTransportType(1).build();
            this.cm.registerNetworkCallback(req, this.callback);
            this.registered = true;
            Log.d("WifiNetObserver", "started");
         } catch (SecurityException var3) {
            Log.w("WifiNetObserver", "registerNetworkCallback denied: " + var3.getMessage());
         } catch (RuntimeException var4) {
            Log.w("WifiNetObserver", "registerNetworkCallback failed: " + var4.getMessage());
         }
      }
   }

   public final synchronized void stop() {
      this.cancelPending();
      if (this.registered) {
         WifiNetworkObserver var1 = this;

         Object $this$stop_u24lambda_u240_1;
         try {
            $this$stop_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_WifiNetworkObserver$stop$1_1_88_0 = 0;
            $this$stop_u24lambda_u240_1.cm.unregisterNetworkCallback($this$stop_u24lambda_u240_1.callback);
            $this$stop_u24lambda_u240_1 = (WifiNetworkObserver)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            $this$stop_u24lambda_u240_1 = (WifiNetworkObserver)KotlinResult.ok(ResultKt.createFailure(var5));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$stop_u24lambda_u240_1);
         if (var10000 != null) {
            $this$stop_u24lambda_u240_1 = var10000;
            int $i$a$_onFailure_WifiNetworkObserver$stop$2_3_89_0 = 0;
            Log.w("WifiNetObserver", "unregister failed: " + ((Throwable)$this$stop_u24lambda_u240_1).getMessage());
         }

         this.registered = false;
         Log.d("WifiNetObserver", "stopped");
      }
   }

   private final Pair<String, String> readWifi() {
      WifiInfoReader.Result r = WifiInfoReader.INSTANCE.read(this.ctx);
      return r instanceof WifiInfoReader.Result.Success
         ? TuplesKt.to(((WifiInfoReader.Result.Success)r).getSsid(), ((WifiInfoReader.Result.Success)r).getBssid())
         : (r instanceof WifiInfoReader.Result.UnknownSsid ? TuplesKt.to("", "") : null);
   }

   private final void handlePending(String ssid, String bssid) {
      if (!Intrinsics.areEqual(this.pendingSsid, ssid) || !Intrinsics.areEqual(this.pendingBssid, bssid)) {
         this.cancelPending();
         this.pendingSsid = ssid;
         this.pendingBssid = bssid;
         Runnable task = () -> WifiNetworkObserver.handlePending$lambda$0(this);
         this.pendingTimer = task;
         this.handler.postDelayed(task, 300000L);
      }
   }

   private final void cancelPending() {
      if (this.pendingTimer != null) {
         Runnable var1 = this.pendingTimer;
         Handler var2 = this.handler;
         int $i$a$_let_WifiNetworkObserver$cancelPending$1_1_128_0 = 0;
         var2.removeCallbacks(var1);
      }

      this.pendingTimer = null;
      this.pendingSsid = null;
      this.pendingBssid = "";
   }

   private static final void handlePending$lambda$0(WifiNetworkObserver this$0) {
      String s = this$0.pendingSsid;
      String b = this$0.pendingBssid;
      this$0.pendingSsid = null;
      this$0.pendingTimer = null;
      if (s != null && s.length() > 0) {
         WifiHistoryBridge.INSTANCE.notifySeen(s, b);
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
