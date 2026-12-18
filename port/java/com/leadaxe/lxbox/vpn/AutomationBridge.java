package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AutomationBridge {
   @NotNull
   public static final AutomationBridge INSTANCE = new AutomationBridge();
   @NotNull
   private static final String TAG = "VpnPlugin";
   @Nullable
   private static volatile MethodChannel bridgeChannel;
   @Nullable
   private static volatile Context appContext;
   @NotNull
   private static final Handler bridgeHandler = new Handler(Looper.getMainLooper());

   private AutomationBridge() {
   }

   @Nullable
   public final MethodChannel getBridgeChannel$app_debug() {
      return bridgeChannel;
   }

   public final void setBridgeChannel$app_debug(@Nullable MethodChannel var1) {
      bridgeChannel = var1;
   }

   @Nullable
   public final Context getAppContext$app_debug() {
      return appContext;
   }

   public final void setAppContext$app_debug(@Nullable Context var1) {
      appContext = var1;
   }

   public final void handleAutomationAction(@NotNull String name, @NotNull Map<String, ? extends Object> args) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(args, "args");
      MethodChannel channel = bridgeChannel;
      if (channel == null) {
         Log.w("VpnPlugin", "[automation] handleAutomationAction(" + name + ") — no Flutter engine, skip");
      } else {
         bridgeHandler.post(() -> AutomationBridge.handleAutomationAction$lambda$0($channel, 0, $args));
      }
   }

   public final void sendAutomationBroadcast(@NotNull String action, @NotNull Map<String, ? extends Object> extras) {
      Intrinsics.checkNotNullParameter(action, "action");
      Intrinsics.checkNotNullParameter(extras, "extras");
      if (appContext != null) {
         Context ctx = appContext;
         Intent intent = new Intent("com.leadaxe.lxbox.event." + action);

         for (Entry var6 : extras.entrySet()) {
            String k = (String)var6.getKey();
            Object v = var6.getValue();
            if (v != null) {
               if (v instanceof String) {
                  Intrinsics.checkNotNullExpressionValue(intent.putExtra(k, (String)v), "putExtra(...)");
               } else if (v instanceof Boolean) {
                  Intrinsics.checkNotNullExpressionValue(intent.putExtra(k, (Boolean)v), "putExtra(...)");
               } else if (v instanceof Integer) {
                  Intrinsics.checkNotNullExpressionValue(intent.putExtra(k, ((Number)v).intValue()), "putExtra(...)");
               } else if (v instanceof Long) {
                  Intrinsics.checkNotNullExpressionValue(intent.putExtra(k, ((Number)v).longValue()), "putExtra(...)");
               } else if (v instanceof Double) {
                  Intrinsics.checkNotNullExpressionValue(intent.putExtra(k, ((Number)v).doubleValue()), "putExtra(...)");
               } else {
                  Intrinsics.checkNotNullExpressionValue(intent.putExtra(k, v.toString()), "putExtra(...)");
               }
            }
         }

         ctx.sendBroadcast(intent);
         Log.d("VpnPlugin", "[automation] emit " + action + " (" + extras.size() + " extras)");
      }
   }

   private static final void handleAutomationAction$lambda$0(MethodChannel $channel, String $name, Map $args) {
      AutomationBridge var3 = INSTANCE;

      Object var4;
      try {
         int $i$a$_runCatching_AutomationBridge$handleAutomationAction$1$1_1_41_0 = 0;
         Pair[] var6 = new Pair[]{TuplesKt.to("name", $name), TuplesKt.to("args", $args)};
         $channel.invokeMethod("automationAction", MapsKt.mapOf(var6));
         var4 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var7) {
         var4 = KotlinResult.ok(ResultKt.createFailure(var7));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull(var4);
      if (var10000 != null) {
         var4 = var10000;
         int $i$a$_onFailure_AutomationBridge$handleAutomationAction$1$2_3_46_0 = 0;
         Log.e("VpnPlugin", "[automation] invokeMethod(automationAction) failed", (Throwable)var4);
      }
   }
}
