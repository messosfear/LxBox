package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Collection;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BootReceiver extends BroadcastReceiver {
   @NotNull
   public static final BootReceiver.Companion Companion = new BootReceiver.Companion(null);
   @NotNull
   private static final String TAG = "BootReceiver";
   @NotNull
   private static final String PREF_NAME = "boxvpn_boot";
   @NotNull
   private static final String KEY_AUTO_START = "auto_start_vpn";
   @NotNull
   private static final String KEY_KEEP_ON_EXIT = "keep_vpn_on_exit";
   @NotNull
   private static final String KEY_BACKGROUND_MODE = "background_mode";
   @NotNull
   private static final String KEY_CORE_LOGS = "core_logs_enabled";
   @NotNull
   private static final String KEY_CORE_LOGS_VERBOSE = "core_logs_verbose";
   @NotNull
   private static final String KEY_ALLOW_BYPASS = "allow_bypass";
   @NotNull
   private static final String KEY_AUTO_REDIRECT = "auto_redirect";
   @NotNull
   private static final String KEY_HAS_TUN = "has_tun";
   @NotNull
   private static final String KEY_MEMORY_LIMIT = "memory_limit";
   @NotNull
   public static final String MEMORY_LIMIT_AUTO = "auto";
   @NotNull
   public static final String MEMORY_LIMIT_OFF = "off";
   @NotNull
   private static final String KEY_APP_LANGUAGE = "app_language";
   @NotNull
   private static final String KEY_TAILDROP_COMMANDS_OFF_TAGS = "taildrop_commands_off_tags";
   @NotNull
   private static final String KEY_TAILDROP_AUTOSAVE_OFF_TAGS = "taildrop_autosave_off_tags";
   @NotNull
   private static final String KEY_NOTIFICATION_STOP = "notification_stop";
   @NotNull
   private static final String KEY_NOTIFICATION_RESTART = "notification_restart";
   @NotNull
   private static final String KEY_NOTIFICATION_SEND = "notification_send";
   @NotNull
   private static final String KEY_APPFUNCTIONS_ENABLED = "appfunctions_enabled";
   public static final long STICKY_RESTART_WINDOW_MS = 300000L;
   public static final int STICKY_RESTART_LIMIT = 3;
   @NotNull
   public static final String BG_MODE_NEVER = "never";
   @NotNull
   public static final String BG_MODE_LAZY = "lazy";
   @NotNull
   public static final String BG_MODE_ALWAYS = "always";

   public void onReceive(@NotNull Context context, @NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(context, "context");
      Intrinsics.checkNotNullParameter(intent, "intent");
      if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
         if (Companion.isEnabled(context)) {
            Log.d("BootReceiver", "Boot completed — auto-starting VPN");
            BoxApplication.Companion.initialize(context);
            BoxVpnService.Companion.start(context);
         }
      }
   }

      @SourceDebugExtension({"SMAP\nBootReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BootReceiver.kt\ncom/leadaxe/lxbox/vpn/BootReceiver$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,350:1\n1#2:351\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      public final void setAppLanguage(@NotNull Context context, @NotNull String value) {
         Intrinsics.checkNotNullParameter(context, "context");
         Intrinsics.checkNotNullParameter(value, "value");
         this.prefs$app_debug(context).edit().putString("app_language", value).apply();
      }

      @NotNull
      public final String getAppLanguage(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         String var10000 = this.prefs$app_debug(context).getString("app_language", "system");
         if (var10000 == null) {
            var10000 = "system";
         }

         return var10000;
      }

      public final SharedPreferences prefs$app_debug(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return context.getSharedPreferences("boxvpn_boot", 0);
      }

      public final void flushPrefs(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         BootReceiver.Companion var2 = this;

         try {
            Companion $this$flushPrefs_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BootReceiver$Companion$flushPrefs$1_1_120_0 = 0;
            $this$flushPrefs_u24lambda_u240_1 = (BootReceiver.Companion)KotlinResult.ok(
               $this$flushPrefs_u24lambda_u240_1.prefs$app_debug(context).edit().commit()
            );
         } catch (Throwable var7) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var7));
         }

         var2 = this;

         try {
            Companion $this$flushPrefs_u24lambda_u241_2 = var2;
            int $i$a$_runCatching_BootReceiver$Companion$flushPrefs$2_2_121_0 = 0;
            NativeCache.INSTANCE.flush(context);
            $this$flushPrefs_u24lambda_u241_2 = (BootReceiver.Companion)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var12 = KotlinResult.ok(ResultKt.createFailure(var6));
         }

         var2 = this;

         try {
            Companion $this$flushPrefs_u24lambda_u242_3 = var2;
            int $i$a$_runCatching_BootReceiver$Companion$flushPrefs$3_3_122_0 = 0;
            $this$flushPrefs_u24lambda_u242_3 = (BootReceiver.Companion)KotlinResult.ok(AutomationCache.INSTANCE.prefs(context).edit().commit());
         } catch (Throwable var5) {
            Object var15 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public final void setLastPushedLocale(@NotNull Context context, @NotNull String value) {
         Intrinsics.checkNotNullParameter(context, "context");
         Intrinsics.checkNotNullParameter(value, "value");
         NativeCache.INSTANCE.setLastPushedLocale(context, value);
      }

      @Nullable
      public final String getLastPushedLocale(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return NativeCache.INSTANCE.lastPushedLocale(context);
      }

      public final void setShortcutRelabelPending(@NotNull Context context, boolean pending) {
         Intrinsics.checkNotNullParameter(context, "context");
         NativeCache.INSTANCE.setShortcutRelabelPending(context, pending);
      }

      public final int noteStickyRestart(@NotNull Context context, long now) {
         Intrinsics.checkNotNullParameter(context, "context");
         long windowStart = NativeCache.INSTANCE.stickyRestartWindowStart(context);
         boolean inWindow = windowStart > 0L && now - windowStart < 300000L;
         int count = inWindow ? NativeCache.INSTANCE.stickyRestartCount(context) + 1 : 1;
         NativeCache.INSTANCE.setStickyRestarts(context, count, inWindow ? windowStart : now);
         return count;
      }

      // $VF: synthetic method
      public static int noteStickyRestart$default(BootReceiver.Companion var0, Context var1, long var2, int var4, Object var5) {
         if ((var4 & 2) != 0) {
            var2 = System.currentTimeMillis();
         }

         return var0.noteStickyRestart(var1, var2);
      }

      public final void setVpnDesired(@NotNull Context context, boolean desired) {
         Intrinsics.checkNotNullParameter(context, "context");
         NativeCache.INSTANCE.setVpnDesired(context, desired);
      }

      public final boolean isVpnDesired(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return NativeCache.INSTANCE.isVpnDesired(context);
      }

      public final void resetStickyRestarts(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         NativeCache.INSTANCE.resetStickyRestarts(context);
      }

      public final boolean isShortcutRelabelPending(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return NativeCache.INSTANCE.isShortcutRelabelPending(context);
      }

      public final boolean setTaildropTags(@NotNull Context context, @NotNull Collection<String> commandsOff, @NotNull Collection<String> autosaveOff) {
         Intrinsics.checkNotNullParameter(context, "context");
         Intrinsics.checkNotNullParameter(commandsOff, "commandsOff");
         Intrinsics.checkNotNullParameter(autosaveOff, "autosaveOff");
         Set before = this.taildropAutosaveOffTags(context);
         Set newAutosaveOff = CollectionsKt.toSet(autosaveOff);
         this.prefs$app_debug(context)
            .edit()
            .putStringSet("taildrop_commands_off_tags", CollectionsKt.toSet(commandsOff))
            .putStringSet("taildrop_autosave_off_tags", newAutosaveOff)
            .apply();
         return !newAutosaveOff.containsAll(before);
      }

      @NotNull
      public final Set<String> taildropCommandsOffTags(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         Set var2 = this.prefs$app_debug(context).getStringSet("taildrop_commands_off_tags", null);
         if (var2 != null) {
            Set var3 = CollectionsKt.toSet(var2);
            if (var3 != null) {
               return var3;
            }
         }

         return SetsKt.emptySet();
      }

      @NotNull
      public final Set<String> taildropAutosaveOffTags(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         Set var2 = this.prefs$app_debug(context).getStringSet("taildrop_autosave_off_tags", null);
         if (var2 != null) {
            Set var3 = CollectionsKt.toSet(var2);
            if (var3 != null) {
               return var3;
            }
         }

         return SetsKt.emptySet();
      }

      public final void setAppFunctionsEnabled(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("appfunctions_enabled", enabled).apply();
      }

      public final boolean isAppFunctionsEnabled(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("appfunctions_enabled", false);
      }

      public final void setNotificationStop(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("notification_stop", enabled).apply();
      }

      public final boolean isNotificationStop(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("notification_stop", true);
      }

      public final void setNotificationRestart(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("notification_restart", enabled).apply();
      }

      public final boolean isNotificationRestart(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("notification_restart", true);
      }

      public final void setNotificationSend(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("notification_send", enabled).apply();
      }

      public final boolean isNotificationSend(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("notification_send", true);
      }

      public final void setMemoryLimit(@NotNull Context context, @NotNull String value) {
         Intrinsics.checkNotNullParameter(context, "context");
         Intrinsics.checkNotNullParameter(value, "value");
         this.prefs$app_debug(context).edit().putString("memory_limit", value).apply();
      }

      @NotNull
      public final String getMemoryLimit(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         String var10000 = this.prefs$app_debug(context).getString("memory_limit", "auto");
         if (var10000 == null) {
            var10000 = "auto";
         }

         return var10000;
      }

      public final void setBackgroundMode(@NotNull Context context, @NotNull String mode) {
         Intrinsics.checkNotNullParameter(context, "context");
         Intrinsics.checkNotNullParameter(mode, "mode");
         this.prefs$app_debug(context).edit().putString("background_mode", mode).apply();
      }

      @NotNull
      public final String getBackgroundMode(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         String var10000 = this.prefs$app_debug(context).getString("background_mode", "never");
         if (var10000 == null) {
            var10000 = "never";
         }

         return var10000;
      }

      public final void setEnabled(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("auto_start_vpn", enabled).apply();
      }

      public final boolean isEnabled(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("auto_start_vpn", false);
      }

      public final void setKeepOnExit(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("keep_vpn_on_exit", enabled).apply();
      }

      public final boolean isKeepOnExit(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("keep_vpn_on_exit", true);
      }

      public final void setCoreLogsEnabled(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("core_logs_enabled", enabled).apply();
      }

      public final boolean isCoreLogsEnabled(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("core_logs_enabled", false);
      }

      public final void setCoreLogsVerbose(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("core_logs_verbose", enabled).apply();
      }

      public final boolean isCoreLogsVerbose(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("core_logs_verbose", false);
      }

      public final void setAllowBypass(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("allow_bypass", enabled).apply();
      }

      public final boolean isAllowBypass(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("allow_bypass", false);
      }

      public final void setAutoRedirect(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("auto_redirect", enabled).apply();
      }

      public final boolean isAutoRedirect(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("auto_redirect", false);
      }

      public final void setHasTun(@NotNull Context context, boolean enabled) {
         Intrinsics.checkNotNullParameter(context, "context");
         this.prefs$app_debug(context).edit().putBoolean("has_tun", enabled).apply();
      }

      public final boolean hasTun(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         return this.prefs$app_debug(context).getBoolean("has_tun", true);
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
