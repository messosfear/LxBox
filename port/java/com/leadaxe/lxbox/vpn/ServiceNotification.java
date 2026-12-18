package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat.BigTextStyle;
import androidx.core.app.NotificationCompat.Builder;
import androidx.core.app.NotificationCompat.Style;
import com.leadaxe.lxbox.R.string;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ServiceNotification {
   @NotNull
   public static final ServiceNotification.Companion Companion = new ServiceNotification.Companion(null);
   @NotNull
   private final Service service;
   private long shownWhen;
   @NotNull
   private static final String CHANNEL_ID = "boxvpn_vpn_channel";
   private static final int NOTIFICATION_ID = 1;
   private static final int ALERT_NOTIFICATION_ID = 2;
   @NotNull
   public static final String EXTRA_REASON = "com.leadaxe.lxbox.extra.NOTIFICATION_REASON";
   @NotNull
   public static final String REASON_DELETE = "delete";
   @NotNull
   public static final String EXTRA_OPENCONNECT_TAG = "openconnect_tag";

   public ServiceNotification(@NotNull Service service) {

super();
      Intrinsics.checkNotNullParameter(service, "service");

      this.service = service;
      Companion.createChannel((Context)this.service);
   }

   private final Notification buildNotification(String title, String text, long whenMs) {
      Intent openIntent = this.service.getPackageManager().getLaunchIntentForPackage(this.service.getPackageName());
      PendingIntent pendingIntent = openIntent != null ? PendingIntent.getActivity((Context)this.service, 0, openIntent, 201326592) : null;
      Builder var10000 = new Builder((Context)this.service, "boxvpn_vpn_channel")
         .setSmallIcon(17301551)
         .setContentTitle(title)
         .setContentText(text)
         .setPriority(-1)
         .setCategory("service")
         .setOngoing(true)
         .setOnlyAlertOnce(true)
         .setWhen(whenMs)
         .setDeleteIntent(this.broadcastPI("com.leadaxe.lxbox.ACTION_UPDATE_NOTIFICATION", 4, "delete"));
      Intrinsics.checkNotNullExpressionValue(var10000, "setDeleteIntent(...)");
      Builder builder = var10000;
      if (pendingIntent != null) {
         builder.setContentIntent(pendingIntent);
      }

      if (NotificationButtons.INSTANCE.enabled((Context)this.service, "stop")) {
         builder.addAction(
            0,
            L10n.INSTANCE.str((Context)this.service, string.notification_action_stop),
            broadcastPI$default(this, "com.leadaxe.lxbox.ACTION_STOP", 1, null, 4, null)
         );
      }

      if (NotificationButtons.INSTANCE.enabled((Context)this.service, "restart")) {
         builder.addAction(
            0,
            L10n.INSTANCE.str((Context)this.service, string.notification_action_reconnect),
            broadcastPI$default(this, "com.leadaxe.lxbox.ACTION_RECONNECT", 2, null, 4, null)
         );
      }

      if (TaildropClip.INSTANCE.getAvailable() && NotificationButtons.INSTANCE.enabled((Context)this.service, "send")) {
         builder.addAction(
            0,
            L10n.INSTANCE.str((Context)this.service, string.notification_action_send_clipboard),
            PendingIntent.getActivity((Context)this.service, 3, TaildropClipActivity.Companion.intent((Context)this.service), 201326592)
         );
      }

      Notification var8 = builder.build();
      Intrinsics.checkNotNullExpressionValue(var8, "build(...)");
      return var8;
   }

   private final PendingIntent broadcastPI(String action, int requestCode, String reason) {
      Intent var10000 = new Intent(action).setPackage(this.service.getPackageName());
      Intrinsics.checkNotNullExpressionValue(var10000, "setPackage(...)");
      Intent intent = var10000;
      if (reason != null) {
         intent.putExtra("com.leadaxe.lxbox.extra.NOTIFICATION_REASON", reason);
      }

      PendingIntent var5 = PendingIntent.getBroadcast((Context)this.service, requestCode, intent, 201326592);
      Intrinsics.checkNotNullExpressionValue(var5, "getBroadcast(...)");
      return var5;
   }

   // $VF: synthetic method
   static PendingIntent broadcastPI$default(ServiceNotification var0, String var1, int var2, String var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      return var0.broadcastPI(var1, var2, var3);
   }

   public final void show(@NotNull String title, @NotNull String text, boolean keepWhen) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(text, "text");
      if (!keepWhen || this.shownWhen == 0L) {
         this.shownWhen = System.currentTimeMillis();
      }

      Notification notification = this.buildNotification(title, text, this.shownWhen);
      if (VERSION.SDK_INT >= 34) {
         this.service.startForeground(1, notification, 1073741824);
      } else {
         this.service.startForeground(1, notification);
      }
   }

   // $VF: synthetic method
   public static void show$default(ServiceNotification var0, String var1, String var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      var0.show(var1, var2, var3);
   }

   public final void showAlert(@NotNull String title, @NotNull String text) {
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(text, "text");
      Companion.showAlert((Context)this.service, title, text);
   }

   public final void cancelAlert() {
      Companion.cancelAlert((Context)this.service);
   }

   public final void stop() {
      if (VERSION.SDK_INT >= 24) {
         this.service.stopForeground(1);
      } else {
         this.service.stopForeground(true);
      }
   }

      public static final class ChannelState {
      private final boolean appEnabled;
      private final int importance;

      public ChannelState(boolean appEnabled, int importance) {
         this.appEnabled = appEnabled;
         this.importance = importance;
      }

      public final boolean getAppEnabled() {
         return this.appEnabled;
      }

      public final int getImportance() {
         return this.importance;
      }

      public final boolean getCanShow() {
         return this.appEnabled && this.importance != 0;
      }

      public final boolean component1() {
         return this.appEnabled;
      }

      public final int component2() {
         return this.importance;
      }

      @NotNull
      public final ServiceNotification.ChannelState copy(boolean appEnabled, int importance) {
         return new ServiceNotification.ChannelState(appEnabled, importance);
      }

      // $VF: synthetic method
      public static ServiceNotification.ChannelState copy$default(ServiceNotification.ChannelState var0, boolean var1, int var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.appEnabled;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.importance;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      @Override
      public String toString() {
         return "ChannelState(appEnabled=" + this.appEnabled + ", importance=" + this.importance + ")";
      }

      @Override
      public int hashCode() {
         int result = Boolean.hashCode(this.appEnabled);
         return result * 31 + Integer.hashCode(this.importance);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ServiceNotification.ChannelState var2)) {
            return false;
         } else {
            return this.appEnabled != var2.appEnabled ? false : this.importance == var2.importance;
         }
      }
   }

      @SourceDebugExtension({"SMAP\nServiceNotification.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceNotification.kt\ncom/leadaxe/lxbox/vpn/ServiceNotification$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,308:1\n13213#2,2:309\n1#3:311\n*S KotlinDebug\n*F\n+ 1 ServiceNotification.kt\ncom/leadaxe/lxbox/vpn/ServiceNotification$Companion\n*L\n69#1:309,2\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      public final void createChannel(@NotNull Context ctx) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         if (VERSION.SDK_INT >= 26) {
            NotificationChannel var3 = new NotificationChannel("boxvpn_vpn_channel", L10n.INSTANCE.str(ctx, string.notification_channel_name), 2);
            int $i$a$_apply_ServiceNotification$Companion$createChannel$channel$1_1_40_0 = 0;
            var3.setDescription(L10n.INSTANCE.str(ctx, string.notification_channel_description));
            var3.setShowBadge(false);
            BoxApplication.Companion.getNotificationManager().createNotificationChannel(var3);
         }
      }

      public final boolean isStalePresent() {
         return this.isPresent();
      }

      public final boolean isPresent() {
         Object var15 = null;
         ServiceNotification.Companion var1 = this;

         Object $this$isPresent_u24lambda_u240_1;
         try {
            $this$isPresent_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_ServiceNotification$Companion$isPresent$1_1_68_0 = 0;
            StatusBarNotification[] var10000 = BoxApplication.Companion.getNotificationManager().getActiveNotifications();
            Intrinsics.checkNotNullExpressionValue(var10000, "getActiveNotifications(...)");
            Object[] $this$any_2 = var10000;
            int $i$f$any_2_69 = 0;
            int var6 = 0;

            label34: {
               for (int var7 = $this$any_2.length; var6 < var7; var6++) {
                  Object element_2 = $this$any_2[var6];
                  StatusBarNotification it_3 = (StatusBarNotification)element_2;
                  int $i$a$_any_ServiceNotification$Companion$isPresent$1$1_3_309_1 = 0;
                  if (it_3.getId() == 1) {
                     var15 = true;
                     break label34;
                  }
               }

               var15 = false;
            }

            $this$isPresent_u24lambda_u240_1 = (ServiceNotification.Companion)KotlinResult.ok(var15);
         } catch (Throwable var11) {
            $this$isPresent_u24lambda_u240_1 = (ServiceNotification.Companion)KotlinResult.ok(ResultKt.createFailure(var11));
         }

         Boolean var14 = false;
         return (Boolean)(KotlinResult.isFailure($this$isPresent_u24lambda_u240_1) ? var14 : $this$isPresent_u24lambda_u240_1);
      }

      @NotNull
      public final ServiceNotification.ChannelState channelState(@NotNull Context ctx) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Integer var10000 = (Integer)ctx.getSystemService("notification");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
         NotificationManager nm = (NotificationManager)var10000;
         ServiceNotification.Companion importance = this;

         Object $this$channelState_u24lambda_u240_1;
         try {
            $this$channelState_u24lambda_u240_1 = importance;
            int $i$a$_runCatching_ServiceNotification$Companion$channelState$appEnabled$1_1_74_0 = 0;
            $this$channelState_u24lambda_u240_1 = (ServiceNotification.Companion)KotlinResult.ok(nm.areNotificationsEnabled());
         } catch (Throwable var10) {
            $this$channelState_u24lambda_u240_1 = (ServiceNotification.Companion)KotlinResult.ok(ResultKt.createFailure(var10));
         }

         Boolean var14 = true;
         boolean appEnabled = (Boolean)(KotlinResult.isFailure($this$channelState_u24lambda_u240_1) ? var14 : $this$channelState_u24lambda_u240_1);
         int var19;
         if (VERSION.SDK_INT >= 26) {
            ServiceNotification.Companion var15 = this;

            Object $this$channelState_u24lambda_u241_2;
            try {
               $this$channelState_u24lambda_u241_2 = var15;
               int $i$a$_runCatching_ServiceNotification$Companion$channelState$importance$1_2_76_0 = 0;
               var10000 = nm.getNotificationChannel("boxvpn_vpn_channel");
               $this$channelState_u24lambda_u241_2 = (ServiceNotification.Companion)KotlinResult.ok(var10000 != null ? var10000.getImportance() : null);
            } catch (Throwable var9) {
               $this$channelState_u24lambda_u241_2 = (ServiceNotification.Companion)KotlinResult.ok(ResultKt.createFailure(var9));
            }

            var10000 = (Integer)(KotlinResult.isFailure($this$channelState_u24lambda_u241_2) ? null : $this$channelState_u24lambda_u241_2);
            var19 = var10000 != null ? var10000 : -1;
         } else {
            var19 = -1;
         }

         int importancex = var19;
         return new ServiceNotification.ChannelState(appEnabled, importancex);
      }

      public final void cancelServiceNotification() {
         ServiceNotification.Companion var1 = this;

         try {
            Companion $this$cancelServiceNotification_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_ServiceNotification$Companion$cancelServiceNotification$1_1_91_0 = 0;
            BoxApplication.Companion.getNotificationManager().cancel(1);
            $this$cancelServiceNotification_u24lambda_u240_1 = (ServiceNotification.Companion)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }
      }

      public final void showAlert(@NotNull Context ctx, @NotNull String title, @NotNull String text) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Intrinsics.checkNotNullParameter(title, "title");
         Intrinsics.checkNotNullParameter(text, "text");
         this.createChannel(ctx);
         Intent openIntent = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
         Builder var10000 = new Builder(ctx, "boxvpn_vpn_channel")
            .setSmallIcon(17301551)
            .setContentTitle(title)
            .setContentText(text)
            .setStyle((Style)new BigTextStyle().bigText(text))
            .setAutoCancel(true);
         Intrinsics.checkNotNullExpressionValue(var10000, "setAutoCancel(...)");
         Builder builder = var10000;
         if (openIntent != null) {
            builder.setContentIntent(PendingIntent.getActivity(ctx, 0, openIntent, 201326592));
         }

         ServiceNotification.Companion var6 = this;

         try {
            Companion $this$showAlert_u24lambda_u240_1 = var6;
            int $i$a$_runCatching_ServiceNotification$Companion$showAlert$1_1_115_0 = 0;
            var10000 = (Builder)ctx.getSystemService("notification");
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager)var10000).notify(2, builder.build());
            $this$showAlert_u24lambda_u240_1 = (ServiceNotification.Companion)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var9) {
            Object var7 = KotlinResult.ok(ResultKt.createFailure(var9));
         }
      }

      public final void cancelAlert(@NotNull Context ctx) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         ServiceNotification.Companion var2 = this;

         try {
            Companion $this$cancelAlert_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ServiceNotification$Companion$cancelAlert$1_1_127_0 = 0;
            Object var10000 = ctx.getSystemService("notification");
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager)var10000).cancel(2);
            $this$cancelAlert_u24lambda_u240_1 = (ServiceNotification.Companion)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      private final int signInId(String tag) {
         return 1000 + (tag.hashCode() & 32767);
      }

      public final void showSignIn(@NotNull Context ctx, @NotNull String tag) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Intrinsics.checkNotNullParameter(tag, "tag");
         ServiceNotification.Companion var3 = this;

         try {
            Companion $this$showSignIn_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_ServiceNotification$Companion$showSignIn$1_1_145_0 = 0;
            $this$showSignIn_u24lambda_u240_1.createChannel(ctx);
            Intent var6 = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
            Intent var10000;
            if (var6 != null) {
               int $i$a$_apply_ServiceNotification$Companion$showSignIn$1$openIntent$1_2_148_1 = 0;
               var6.putExtra("openconnect_tag", tag);
               var6.addFlags(536870912);
               var10000 = var6;
            } else {
               var10000 = null;
            }

            Intent openIntent_1 = var10000;
            String text_1 = L10n.INSTANCE.str(ctx, string.openconnect_sign_in_text);
            Builder var16 = new Builder(ctx, "boxvpn_vpn_channel").setSmallIcon(17301551);
            L10n var10001 = L10n.INSTANCE;
            int var10003 = string.openconnect_sign_in_title;
            Object[] var15 = new Object[]{tag};
            Builder var17 = var16.setContentTitle(var10001.str(ctx, var10003, var15))
               .setContentText(text_1)
               .setStyle((Style)new BigTextStyle().bigText(text_1))
               .setCategory("status")
               .setAutoCancel(true);
            Intrinsics.checkNotNullExpressionValue(var17, "setAutoCancel(...)");
            Builder builder_1 = var17;
            if (openIntent_1 != null) {
               builder_1.setContentIntent(PendingIntent.getActivity(ctx, $this$showSignIn_u24lambda_u240_1.signInId(tag), openIntent_1, 201326592));
            }

            var10000 = (Intent)ctx.getSystemService("notification");
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager)var10000).notify($this$showSignIn_u24lambda_u240_1.signInId(tag), builder_1.build());
            Object var13 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var11) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var11));
         }
      }

      public final void cancelSignIn(@NotNull Context ctx, @NotNull String tag) {
         Intrinsics.checkNotNullParameter(ctx, "ctx");
         Intrinsics.checkNotNullParameter(tag, "tag");
         ServiceNotification.Companion var3 = this;

         try {
            Companion $this$cancelSignIn_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_ServiceNotification$Companion$cancelSignIn$1_1_175_0 = 0;
            Object var10000 = ctx.getSystemService("notification");
            Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager)var10000).cancel($this$cancelSignIn_u24lambda_u240_1.signInId(tag));
            $this$cancelSignIn_u24lambda_u240_1 = (ServiceNotification.Companion)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
