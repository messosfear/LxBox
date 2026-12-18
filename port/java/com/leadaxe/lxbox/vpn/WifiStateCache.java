package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.TransportInfo;
import android.net.ConnectivityManager.NetworkCallback;
import android.net.NetworkRequest.Builder;
import android.net.wifi.WifiInfo;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.util.Log;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nWifiStateCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WifiStateCache.kt\ncom/leadaxe/lxbox/vpn/WifiStateCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
public final class WifiStateCache {
   @NotNull
   private static final WifiStateCache.Companion Companion = new WifiStateCache.Companion(null);
   @NotNull
   private final Context ctx;
   @Nullable
   private volatile WifiStateCache.WifiSnapshot latest;
   @Nullable
   private NetworkCallback callback;
   @Nullable
   private String registeredWith;
   @Deprecated
   @NotNull
   public static final String TAG = "WifiStateCache";

   public WifiStateCache(@NotNull Context ctx) {

super();
      Intrinsics.checkNotNullParameter(ctx, "ctx");

      this.ctx = ctx;
   }

   @Nullable
   public final WifiStateCache.WifiSnapshot getLatest() {
      return this.latest;
   }

   private final ConnectivityManager getCm() {
      Object var10000 = this.ctx.getSystemService("connectivity");
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.net.ConnectivityManager");
      return (ConnectivityManager)var10000;
   }

   public final synchronized boolean isRegistered() {
      return this.callback != null;
   }

   public final synchronized void ensureCurrent() {
      if (VERSION.SDK_INT >= 31) {
         String snap = WifiInfoReader.INSTANCE.permissionSnapshot(this.ctx);
         if (this.callback != null) {
            if (Intrinsics.areEqual(this.registeredWith, snap)) {
               return;
            }

            Log.d("WifiStateCache", "permissions changed (" + this.registeredWith + " -> " + snap + "), re-registering");
            this.stop();
         }

         this.start();
      }
   }

   public final synchronized void start() {
      if (VERSION.SDK_INT >= 31) {
         if (this.callback == null) {
            WifiInfoReader.Result reason = WifiInfoReader.INSTANCE.preflight(this.ctx);
            if (reason != null) {
               Log.d("WifiStateCache", "not started: preflight failed (" + reason + ")");
            } else {
               NetworkCallback cb = this.newCallback();

               try {
                  NetworkRequest req = new Builder().addTransportType(1).build();
                  this.getCm().registerNetworkCallback(req, cb);
               } catch (SecurityException var4) {
                  Log.w("WifiStateCache", "registerNetworkCallback denied: " + var4.getMessage());
                  return;
               } catch (RuntimeException var5) {
                  Log.w("WifiStateCache", "registerNetworkCallback failed: " + var5.getClass().getSimpleName() + ": " + var5.getMessage());
                  return;
               }

               this.callback = cb;
               this.registeredWith = WifiInfoReader.INSTANCE.permissionSnapshot(this.ctx);
               Log.d("WifiStateCache", "started (perms=" + this.registeredWith + ")");
            }
         }
      }
   }

   public final synchronized void stop() {
      this.latest = null;
      if (this.callback != null) {
         NetworkCallback cb = this.callback;
         this.callback = null;
         this.registeredWith = null;
         WifiStateCache var2 = this;

         Object $this$stop_u24lambda_u240_1;
         try {
            $this$stop_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_WifiStateCache$stop$1_1_113_0 = 0;
            $this$stop_u24lambda_u240_1.getCm().unregisterNetworkCallback(cb);
            $this$stop_u24lambda_u240_1 = (WifiStateCache)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            $this$stop_u24lambda_u240_1 = (WifiStateCache)KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$stop_u24lambda_u240_1);
         if (var10000 != null) {
            $this$stop_u24lambda_u240_1 = var10000;
            int $i$a$_onFailure_WifiStateCache$stop$2_3_114_0 = 0;
            Log.w("WifiStateCache", "unregister failed: " + ((Throwable)$this$stop_u24lambda_u240_1).getMessage());
         }

         Log.d("WifiStateCache", "stopped");
      }
   }

   private final NetworkCallback newCallback() {
      return new NetworkCallback() {
         public void onCapabilitiesChanged(Network net, NetworkCapabilities caps) {
            Intrinsics.checkNotNullParameter(net, "net");
            Intrinsics.checkNotNullParameter(caps, "caps");
            TransportInfo prev = caps.getTransportInfo();
            WifiInfo var10000 = prev instanceof WifiInfo ? (WifiInfo)prev : null;
            if ((prev instanceof WifiInfo ? (WifiInfo)prev : null) != null) {
               WifiInfo info = var10000;
               WifiStateCache.WifiSnapshot snap = new WifiStateCache.WifiSnapshot(
                  WifiInfoReader.INSTANCE.normalizeSsid(info.getSSID()),
                  WifiInfoReader.INSTANCE.normalizeBssid(info.getBSSID()),
                  net,
                  SystemClock.elapsedRealtime()
               );
               WifiStateCache.WifiSnapshot prevx = WifiStateCache.this.getLatest();
               WifiStateCache.this.latest = snap;
               if (prevx == null
                  || !Intrinsics.areEqual(prevx.getSsid(), snap.getSsid())
                  || !Intrinsics.areEqual(prevx.getBssid(), snap.getBssid())
                  || !Intrinsics.areEqual(prevx.getNetwork(), snap.getNetwork())) {
                  Log.d("WifiStateCache", "update: ssid='" + snap.getSsid() + "' bssid='" + snap.getBssid() + "' net=" + net);
               }
            }
         }

         public void onLost(Network net) {
            Intrinsics.checkNotNullParameter(net, "net");
            WifiStateCache.WifiSnapshot var10000 = WifiStateCache.this.getLatest();
            if (Intrinsics.areEqual(var10000 != null ? var10000.getNetwork() : null, net)) {
               WifiStateCache.this.latest = null;
               Log.d("WifiStateCache", "lost: net=" + net);
            }
         }
      };
   }

      private static final class Companion {
      private Companion() {
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }

      public static final class WifiSnapshot {
      @NotNull
      private final String ssid;
      @NotNull
      private final String bssid;
      @NotNull
      private final Network network;
      private final long atMillis;

      public WifiSnapshot(@NotNull String ssid, @NotNull String bssid, @NotNull Network network, long atMillis) {

super();
         Intrinsics.checkNotNullParameter(ssid, "ssid");
         Intrinsics.checkNotNullParameter(bssid, "bssid");
         Intrinsics.checkNotNullParameter(network, "network");

         this.ssid = ssid;
         this.bssid = bssid;
         this.network = network;
         this.atMillis = atMillis;
      }

      @NotNull
      public final String getSsid() {
         return this.ssid;
      }

      @NotNull
      public final String getBssid() {
         return this.bssid;
      }

      @NotNull
      public final Network getNetwork() {
         return this.network;
      }

      public final long getAtMillis() {
         return this.atMillis;
      }

      @NotNull
      public final String component1() {
         return this.ssid;
      }

      @NotNull
      public final String component2() {
         return this.bssid;
      }

      @NotNull
      public final Network component3() {
         return this.network;
      }

      public final long component4() {
         return this.atMillis;
      }

      @NotNull
      public final WifiStateCache.WifiSnapshot copy(@NotNull String ssid, @NotNull String bssid, @NotNull Network network, long atMillis) {
         Intrinsics.checkNotNullParameter(ssid, "ssid");
         Intrinsics.checkNotNullParameter(bssid, "bssid");
         Intrinsics.checkNotNullParameter(network, "network");
         return new WifiStateCache.WifiSnapshot(ssid, bssid, network, atMillis);
      }

      // $VF: synthetic method
      public static WifiStateCache.WifiSnapshot copy$default(
         WifiStateCache.WifiSnapshot var0, String var1, String var2, Network var3, long var4, int var6, Object var7
      ) {
         if ((var6 & 1) != 0) {
            var1 = var0.ssid;
         }

         if ((var6 & 2) != 0) {
            var2 = var0.bssid;
         }

         if ((var6 & 4) != 0) {
            var3 = var0.network;
         }

         if ((var6 & 8) != 0) {
            var4 = var0.atMillis;
         }

         return var0.copy(var1, var2, var3, var4);
      }

      @NotNull
      @Override
      public String toString() {
         return "WifiSnapshot(ssid=" + this.ssid + ", bssid=" + this.bssid + ", network=" + this.network + ", atMillis=" + this.atMillis + ")";
      }

      @Override
      public int hashCode() {
         int result = this.ssid.hashCode();
         result = result * 31 + this.bssid.hashCode();
         result = result * 31 + this.network.hashCode();
         return result * 31 + Long.hashCode(this.atMillis);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof WifiStateCache.WifiSnapshot var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ssid, var2.ssid)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bssid, var2.bssid)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.network, var2.network) ? false : this.atMillis == var2.atMillis;
         }
      }
   }
}
