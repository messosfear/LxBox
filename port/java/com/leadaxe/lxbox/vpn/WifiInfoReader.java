package com.leadaxe.lxbox.vpn;

import android.content.Context;
import android.location.LocationManager;
import android.net.wifi.WifiInfo;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WifiInfoReader {
   @NotNull
   public static final WifiInfoReader INSTANCE = new WifiInfoReader();
   @NotNull
   private static final String PLACEHOLDER_BSSID = "02:00:00:00:00:00";
   @NotNull
   private static final String UNKNOWN_SSID = "<unknown ssid>";
   @NotNull
   private static final String TAG = "WifiInfoReader";
   @NotNull
   public static final String PERM_NEARBY = "android.permission.NEARBY_WIFI_DEVICES";
   @NotNull
   public static final String PERM_FINE = "android.permission.ACCESS_FINE_LOCATION";
   @NotNull
   public static final String PERM_BACKGROUND = "android.permission.ACCESS_BACKGROUND_LOCATION";

   private WifiInfoReader() {
   }

   @NotNull
   public final WifiInfoReader.Result read(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      WifiInfoReader.Result blocked = this.preflight(ctx);
      if (blocked != null) {
         if (blocked instanceof WifiInfoReader.Result.PermissionMissing) {
            Log.w(
               "WifiInfoReader",
               "permission missing: "
                  + CollectionsKt.joinToString(
                     ((WifiInfoReader.Result.PermissionMissing)blocked).getMissing(), ",", null, null, 0, null, null)
            );
         } else {
            Log.w("WifiInfoReader", "location disabled: system location toggle is off");
         }

         if (VERSION.SDK_INT >= 31) {
            WifiStateCache var10000 = BoxApplication.Companion.getWifiStateCacheOrNull$app_debug();
            if (var10000 != null) {
               var10000.stop();
            }
         }

         return blocked;
      } else {
         boolean cacheUnknown = false;
         boolean cacheNoWifi = false;
         if (VERSION.SDK_INT >= 31) {
            WifiStateCache cache = BoxApplication.Companion.getWifiStateCacheOrNull$app_debug();
            if (cache != null) {
               cache.ensureCurrent();
               WifiStateCache.WifiSnapshot snap = cache.getLatest();
               if (snap != null && snap.getSsid().length() > 0) {
                  Log.d("WifiInfoReader", "ok: source=cache ssid='" + snap.getSsid() + "' bssid='" + snap.getBssid() + "'");
                  return new WifiInfoReader.Result.Success(snap.getSsid(), snap.getBssid());
               }

               if (snap != null) {
                  cacheUnknown = true;
                  Log.d("WifiInfoReader", "cache has unknown ssid, falling back: source=legacy");
               } else {
                  cacheNoWifi = true;
                  Log.d("WifiInfoReader", "cache empty (registered=" + cache.isRegistered() + "), falling back: source=legacy");
               }
            }
         }

         return this.readLegacy(cacheUnknown, cacheNoWifi);
      }
   }

   private final WifiInfoReader.Result readLegacy(boolean cacheUnknown, boolean cacheNoWifi) {
      WifiInfo rawSsid;
      try {
         rawSsid = BoxApplication.Companion.getWifiManager().getConnectionInfo();
      } catch (SecurityException var9) {
         Log.w("WifiInfoReader", "permission missing: SecurityException from connectionInfo: " + var9.getMessage());
         return new WifiInfoReader.Result.PermissionMissing(CollectionsKt.emptyList());
      } catch (RuntimeException var10) {
         String var10000 = var10.getMessage();
         if (var10000 == null) {
            var10000 = var10.getClass().getSimpleName();
         }

         String msg = var10000;
         Log.w("WifiInfoReader", "runtime error from connectionInfo: " + msg);
         Intrinsics.checkNotNull(msg);
         return new WifiInfoReader.Result.RuntimeError(msg);
      }

      if (rawSsid == null) {
         Log.w("WifiInfoReader", "no wifi: connectionInfo is null");
         return WifiInfoReader.Result.NoWifi.INSTANCE;
      } else {
         String rawSsidx = rawSsid.getSSID();
         String rawBssid = rawSsid.getBSSID();
         String ssid = this.normalizeSsid(rawSsidx);
         String bssid = this.normalizeBssid(rawBssid);
         if (cacheNoWifi && ssid.length() == 0 && rawBssid == null) {
            Log.w("WifiInfoReader", "no wifi: not connected (cache has no wifi network, connectionInfo bssid=null)");
            return WifiInfoReader.Result.NoWifi.INSTANCE;
         } else {
            if (ssid.length() != 0) {
               String var13;
               if (rawBssid != null) {
                  var13 = rawBssid.toLowerCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var13, "toLowerCase(...)");
               } else {
                  var13 = null;
               }

               if (!Intrinsics.areEqual(var13, "02:00:00:00:00:00")) {
                  Log.d("WifiInfoReader", "ok: source=legacy ssid='" + ssid + "' bssid='" + bssid + "'");
                  return new WifiInfoReader.Result.Success(ssid, bssid);
               }
            }

            String suffix = cacheUnknown ? " (cache also unknown)" : "";
            Log.w("WifiInfoReader", "unknown ssid: android returned ssid=" + rawSsidx + " bssid=" + rawBssid + suffix);
            return WifiInfoReader.Result.UnknownSsid.INSTANCE;
         }
      }
   }

   // $VF: synthetic method
   static WifiInfoReader.Result readLegacy$default(WifiInfoReader var0, boolean var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return var0.readLegacy(var1, var2);
   }

   @NotNull
   public final String normalizeSsid(@Nullable String raw) {
      if (raw != null && !Intrinsics.areEqual(raw, "<unknown ssid>")) {
         if (raw.length() >= 2 && StringsKt.startsWith(raw, "\"", false) && StringsKt.endsWith(raw, "\"", false)) {
            String var10000 = raw.substring(1, raw.length() - 1);
            Intrinsics.checkNotNullExpressionValue(var10000, "substring(...)");
            return var10000;
         } else {
            return raw;
         }
      } else {
         return "";
      }
   }

   @NotNull
   public final String normalizeBssid(@Nullable String raw) {
      if (raw != null) {
         String var10000 = raw.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
         if (var10000 != null) {
            String b = var10000;
            return Intrinsics.areEqual(b, "02:00:00:00:00:00") ? "" : b;
         }
      }

      return "";
   }

   @Nullable
   public final WifiInfoReader.Result preflight(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      List missing = this.missingPermissions(ctx);
      if (!missing.isEmpty()) {
         return new WifiInfoReader.Result.PermissionMissing(missing);
      } else {
         return !this.isLocationEnabled(ctx) ? WifiInfoReader.Result.LocationDisabled.INSTANCE : null;
      }
   }

   @NotNull
   public final String permissionSnapshot(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      boolean nearby = VERSION.SDK_INT < 33 || PermissionUtils.has$default(PermissionUtils.INSTANCE, ctx, "android.permission.NEARBY_WIFI_DEVICES", 0, 4, null);
      boolean fine = PermissionUtils.has$default(PermissionUtils.INSTANCE, ctx, "android.permission.ACCESS_FINE_LOCATION", 0, 4, null);
      boolean bg = VERSION.SDK_INT < 29
         || PermissionUtils.has$default(PermissionUtils.INSTANCE, ctx, "android.permission.ACCESS_BACKGROUND_LOCATION", 0, 4, null);
      return "nearby="
         + permissionSnapshot$bit(nearby)
         + " fine="
         + permissionSnapshot$bit(fine)
         + " bg="
         + permissionSnapshot$bit(bg)
         + " loc="
         + permissionSnapshot$bit(this.isLocationEnabled(ctx));
   }

   private final List<String> missingPermissions(Context ctx) {
      List missing = new ArrayList();
      if (VERSION.SDK_INT >= 33 && !PermissionUtils.has$default(PermissionUtils.INSTANCE, ctx, "android.permission.NEARBY_WIFI_DEVICES", 0, 4, null)) {
         missing.add("android.permission.NEARBY_WIFI_DEVICES");
      }

      if (!PermissionUtils.has$default(PermissionUtils.INSTANCE, ctx, "android.permission.ACCESS_FINE_LOCATION", 0, 4, null)) {
         missing.add("android.permission.ACCESS_FINE_LOCATION");
      }

      if (VERSION.SDK_INT >= 29 && !PermissionUtils.has$default(PermissionUtils.INSTANCE, ctx, "android.permission.ACCESS_BACKGROUND_LOCATION", 0, 4, null)) {
         missing.add("android.permission.ACCESS_BACKGROUND_LOCATION");
      }

      return missing;
   }

   private final boolean isLocationEnabled(Context ctx) {
      boolean lm;
      try {
         boolean var10000;
         if (VERSION.SDK_INT >= 28) {
            Object var3 = ctx.getSystemService("location");
            LocationManager lmx = var3 instanceof LocationManager ? (LocationManager)var3 : null;
            var10000 = lmx != null ? lmx.isLocationEnabled() : true;
         } else {
            var10000 = Secure.getInt(ctx.getContentResolver(), "location_mode") != 0;
         }

         lm = var10000;
      } catch (Exception var4) {
         lm = true;
      }

      return lm;
   }

   private static final char permissionSnapshot$bit(boolean v) {
      return (char)(v ? '1' : '0');
   }

      public sealed interface Result
      permits WifiInfoReader.Result.LocationDisabled,
      WifiInfoReader.Result.NoWifi,
      WifiInfoReader.Result.PermissionMissing,
      WifiInfoReader.Result.RuntimeError,
      WifiInfoReader.Result.Success,
      WifiInfoReader.Result.UnknownSsid {
            public static final class LocationDisabled implements WifiInfoReader.Result {
         @NotNull
         public static final WifiInfoReader.Result.LocationDisabled INSTANCE = new WifiInfoReader.Result.LocationDisabled();

         private LocationDisabled() {
         }
      }

            public static final class NoWifi implements WifiInfoReader.Result {
         @NotNull
         public static final WifiInfoReader.Result.NoWifi INSTANCE = new WifiInfoReader.Result.NoWifi();

         private NoWifi() {
         }
      }

            public static final class PermissionMissing implements WifiInfoReader.Result {
         @NotNull
         private final List<String> missing;

         public PermissionMissing(@NotNull List<String> missing) {

super();
            Intrinsics.checkNotNullParameter(missing, "missing");

            this.missing = missing;
         }

         @NotNull
         public final List<String> getMissing() {
            return this.missing;
         }

         @NotNull
         public final List<String> component1() {
            return this.missing;
         }

         @NotNull
         public final WifiInfoReader.Result.PermissionMissing copy(@NotNull List<String> missing) {
            Intrinsics.checkNotNullParameter(missing, "missing");
            return new WifiInfoReader.Result.PermissionMissing(missing);
         }

         // $VF: synthetic method
         public static WifiInfoReader.Result.PermissionMissing copy$default(WifiInfoReader.Result.PermissionMissing var0, List var1, int var2, Object var3) {
            if ((var2 & 1) != 0) {
               var1 = var0.missing;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "PermissionMissing(missing=" + this.missing + ")";
         }

         @Override
         public int hashCode() {
            return this.missing.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof WifiInfoReader.Result.PermissionMissing var2) ? false : Intrinsics.areEqual(this.missing, var2.missing);
            }
         }
      }

            public static final class RuntimeError implements WifiInfoReader.Result {
         @NotNull
         private final String message;

         public RuntimeError(@NotNull String message) {

super();
            Intrinsics.checkNotNullParameter(message, "message");

            this.message = message;
         }

         @NotNull
         public final String getMessage() {
            return this.message;
         }

         @NotNull
         public final String component1() {
            return this.message;
         }

         @NotNull
         public final WifiInfoReader.Result.RuntimeError copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new WifiInfoReader.Result.RuntimeError(message);
         }

         // $VF: synthetic method
         public static WifiInfoReader.Result.RuntimeError copy$default(WifiInfoReader.Result.RuntimeError var0, String var1, int var2, Object var3) {
            if ((var2 & 1) != 0) {
               var1 = var0.message;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "RuntimeError(message=" + this.message + ")";
         }

         @Override
         public int hashCode() {
            return this.message.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof WifiInfoReader.Result.RuntimeError var2) ? false : Intrinsics.areEqual(this.message, var2.message);
            }
         }
      }

            public static final class Success implements WifiInfoReader.Result {
         @NotNull
         private final String ssid;
         @NotNull
         private final String bssid;

         public Success(@NotNull String ssid, @NotNull String bssid) {

super();
            Intrinsics.checkNotNullParameter(ssid, "ssid");
            Intrinsics.checkNotNullParameter(bssid, "bssid");

            this.ssid = ssid;
            this.bssid = bssid;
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
         public final String component1() {
            return this.ssid;
         }

         @NotNull
         public final String component2() {
            return this.bssid;
         }

         @NotNull
         public final WifiInfoReader.Result.Success copy(@NotNull String ssid, @NotNull String bssid) {
            Intrinsics.checkNotNullParameter(ssid, "ssid");
            Intrinsics.checkNotNullParameter(bssid, "bssid");
            return new WifiInfoReader.Result.Success(ssid, bssid);
         }

         // $VF: synthetic method
         public static WifiInfoReader.Result.Success copy$default(WifiInfoReader.Result.Success var0, String var1, String var2, int var3, Object var4) {
            if ((var3 & 1) != 0) {
               var1 = var0.ssid;
            }

            if ((var3 & 2) != 0) {
               var2 = var0.bssid;
            }

            return var0.copy(var1, var2);
         }

         @NotNull
         @Override
         public String toString() {
            return "Success(ssid=" + this.ssid + ", bssid=" + this.bssid + ")";
         }

         @Override
         public int hashCode() {
            int result = this.ssid.hashCode();
            return result * 31 + this.bssid.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof WifiInfoReader.Result.Success var2)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.ssid, var2.ssid) ? false : Intrinsics.areEqual(this.bssid, var2.bssid);
            }
         }
      }

            public static final class UnknownSsid implements WifiInfoReader.Result {
         @NotNull
         public static final WifiInfoReader.Result.UnknownSsid INSTANCE = new WifiInfoReader.Result.UnknownSsid();

         private UnknownSsid() {
         }
      }
   }
}
