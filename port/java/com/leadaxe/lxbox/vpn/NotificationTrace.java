package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nNotificationTrace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationTrace.kt\ncom/leadaxe/lxbox/vpn/NotificationTrace\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public final class NotificationTrace {
   @NotNull
   public static final NotificationTrace INSTANCE = new NotificationTrace();
   @NotNull
   private static final String TAG = "NotificationTrace";
   @NotNull
   private static final String FILE = "notification_trace.json";
   @NotNull
   public static final String REASON_SCREEN_ON = "screen_on";
   @NotNull
   public static final String REASON_TICK = "tick";
   @NotNull
   public static final String REASON_DELETE = "delete";

   private NotificationTrace() {
   }

   private final File file(Context ctx) {
      return new File(ctx.getFilesDir(), "notification_trace.json");
   }

   public final synchronized void record(
      @NotNull Context ctx, @NotNull String reason, boolean wasPresent, @NotNull ServiceNotification.ChannelState channel, boolean shown
   ) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(reason, "reason");
      Intrinsics.checkNotNullParameter(channel, "channel");
      NotificationTrace var6 = this;

      Object $this$record_u24lambda_u240_1;
      try {
         $this$record_u24lambda_u240_1 = var6;
         int $i$a$_runCatching_NotificationTrace$record$1_1_35_0 = 0;
         File f_1 = $this$record_u24lambda_u240_1.file(ctx);

         JSONObject counters_1;
         try {
            int $i$a$_runCatching_NotificationTrace$record$1$root$1_2_37_1 = 0;
            counters_1 = (JSONObject)KotlinResult.ok(new JSONObject(FilesKt.readText(f_1, null)));
         } catch (Throwable var14) {
            counters_1 = (JSONObject)KotlinResult.ok(ResultKt.createFailure(var14));
         }

         JSONObject var20 = new JSONObject();
         JSONObject root_1 = KotlinResult.isFailure(counters_1) ? var20 : counters_1;
         JSONObject event_1 = new JSONObject()
            .put("at_ms", System.currentTimeMillis())
            .put("reason", reason)
            .put("was_present", wasPresent)
            .put("shown", shown)
            .put("notifications_enabled", channel.getAppEnabled())
            .put("channel_importance", channel.getImportance());
         root_1.put("last", event_1);
         if (!wasPresent) {
            root_1.put("last_missing", event_1);
         }

         JSONObject var10000 = root_1.optJSONObject("counters");
         if (var10000 == null) {
            var10000 = new JSONObject();
         }

         counters_1 = var10000;
         counters_1.put(reason, counters_1.optLong(reason) + 1L);
         if (!wasPresent) {
            String k_1 = reason + "_missing";
            counters_1.put(k_1, counters_1.optLong(k_1) + 1L);
         }

         root_1.put("counters", counters_1);
         if (!root_1.has("since_ms")) {
            root_1.put("since_ms", System.currentTimeMillis());
         }

         File tmp_1 = new File(f_1.getParentFile(), "notification_trace.json.tmp");
         String var10001 = root_1.toString();
         Intrinsics.checkNotNullExpressionValue(var10001, "toString(...)");
         FilesKt.writeText(tmp_1, var10001, null);
         if (!tmp_1.renameTo(f_1)) {
            var10001 = root_1.toString();
            Intrinsics.checkNotNullExpressionValue(var10001, "toString(...)");
            FilesKt.writeText(f_1, var10001, null);
         }

         $this$record_u24lambda_u240_1 = (NotificationTrace)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var15) {
         $this$record_u24lambda_u240_1 = (NotificationTrace)KotlinResult.ok(ResultKt.createFailure(var15));
      }

      Throwable var24 = KotlinResult.exceptionOrNull($this$record_u24lambda_u240_1);
      if (var24 != null) {
         Throwable var17 = var24;
         int $i$a$_onFailure_NotificationTrace$record$2_4_58_0 = 0;
         Log.w("NotificationTrace", "record failed: " + var17.getMessage());
      }
   }

   @NotNull
   public final Map<String, Object> snapshot(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      ServiceNotification.ChannelState channel = ServiceNotification.Companion.channelState(ctx);
      NotificationTrace var4 = this;

      Object $this$snapshot_u24lambda_u240_1;
      try {
         $this$snapshot_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_NotificationTrace$snapshot$trace$1_1_64_0 = 0;
         File var7 = $this$snapshot_u24lambda_u240_1.file(ctx);
         int $i$a$_takeIf_NotificationTrace$snapshot$trace$1$1_2_64_1 = 0;
         File var10000 = var7.exists() ? var7 : null;
         $this$snapshot_u24lambda_u240_1 = (NotificationTrace)KotlinResult.ok(
            var10000 != null ? FilesKt.readText(var10000, null) : null
         );
      } catch (Throwable var10) {
         $this$snapshot_u24lambda_u240_1 = (NotificationTrace)KotlinResult.ok(ResultKt.createFailure(var10));
      }

      String trace = (String)(KotlinResult.isFailure($this$snapshot_u24lambda_u240_1) ? null : $this$snapshot_u24lambda_u240_1);
      Pair[] var11 = new Pair[]{
         TuplesKt.to("now_present", ServiceNotification.Companion.isPresent()),
         TuplesKt.to("now_notifications_enabled", channel.getAppEnabled()),
         TuplesKt.to("now_channel_importance", channel.getImportance()),
         TuplesKt.to("trace", trace)
      };
      return MapsKt.mapOf(var11);
   }
}
