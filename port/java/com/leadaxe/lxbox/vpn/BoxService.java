package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxContinuationImpl;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.BroadcastReceiver.PendingResult;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat.Builder;
import androidx.core.content.ContextCompat;
import com.leadaxe.lxbox.R.string;
import io.nekohasekai.libbox.CommandServer;
import io.nekohasekai.libbox.CommandServerHandler;
import io.nekohasekai.libbox.Notification;
import io.nekohasekai.libbox.OverrideOptions;
import io.nekohasekai.libbox.PlatformInterface;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.SystemProxyStatus;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.Job.DefaultImpls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nBoxService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxService.kt\ncom/leadaxe/lxbox/vpn/BoxService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CacheDbLockRetry.kt\ncom/leadaxe/lxbox/vpn/CacheDbLockRetry\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,1514:1\n1#2:1515\n47#3,6:1516\n777#4:1522\n873#4,2:1523\n1834#4,4:1526\n329#5:1525\n*S KotlinDebug\n*F\n+ 1 BoxService.kt\ncom/leadaxe/lxbox/vpn/BoxService\n*L\n776#1:1516,6\n822#1:1522\n822#1:1523,2\n1020#1:1526,4\n854#1:1525\n*E\n"})
public final class BoxService implements CommandServerHandler {
   @NotNull
   public static final BoxService.Companion Companion = new BoxService.Companion(null);
   @NotNull
   private final Service service;
   @NotNull
   private final PlatformInterface platformInterface;
   @NotNull
   private CoroutineScope serviceScope;
   @Nullable
   private Job watchdogJob;
   @NotNull
   private CoroutineScope forceStopScope;
   @NotNull
   private final AtomicReference<ParcelFileDescriptor> fileDescriptor;
   @NotNull
   private final AtomicReference<CommandServer> commandServer;
   private volatile boolean receiverRegistered;
   @NotNull
   private VpnStatus status;
   private volatile boolean destroyed;
   private volatile long lastPauseAt;
   private volatile long lastWakeAt;
   private volatile long lastResetNetworkAt;
   private volatile long lastReloadAt;
   @NotNull
   private final Lazy notification$delegate;
   @NotNull
   private final BroadcastReceiver receiver;
   @NotNull
   private final Handler mainHandler;
   @NotNull
   private final StartLedger ledger;
   @Nullable
   private volatile Job forceTeardown;
   @NotNull
   private final Regex ansiEscapeRe;
   @NotNull
   private final Regex traceDebugRe;
   @NotNull
   private static final String TAG = "BoxService";
   private static volatile boolean coreLogsVerbose;
   private static final long NOTIFICATION_SNAPSHOT_DELAY_MS = 3000L;
   private static final long FORCE_TEARDOWN_WAIT_MS = 6500L;
   @Nullable
   private static volatile BoxService current;
   @NotNull
   private static final Function1<String, Unit> laneWarningSink = (p0) -> BoxService.laneWarningSink$lambda$0(p0);
   @NotNull
   private static final ServiceCommandClient.Host commandClientHost = new ServiceCommandClient.Host() {
      @Override
      public void showSignIn(String tag) {
         Intrinsics.checkNotNullParameter(tag, "tag");
         ServiceNotification.Companion.showSignIn(BoxApplication.Companion.getApplication(), tag);
      }

      @Override
      public void cancelSignIn(String tag) {
         Intrinsics.checkNotNullParameter(tag, "tag");
         ServiceNotification.Companion.cancelSignIn(BoxApplication.Companion.getApplication(), tag);
      }
   };
   @NotNull
   private static final SerialLane powerLane = new SerialLane("lxbox-power", 0L, (p0) -> BoxService.powerLane$lambda$0(p0), () -> BoxService.powerLane$lambda$1(this.label, this.t), 2, null);

   public BoxService(@NotNull Service service, @NotNull PlatformInterface platformInterface) {

super();
      Intrinsics.checkNotNullParameter(service, "service");
      Intrinsics.checkNotNullParameter(platformInterface, "platformInterface");

      this.service = service;
      this.platformInterface = platformInterface;
      this.serviceScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getIO()));
      this.forceStopScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getIO()));
      this.fileDescriptor = new AtomicReference<>(null);
      this.commandServer = new AtomicReference<>(null);
      this.status = VpnStatus.Stopped;
      this.notification$delegate = LazyKt.lazy(() -> BoxService.notification_delegate$lambda$0(this));
      this.receiver = new BroadcastReceiver() {
         private final void offloadFromMain(final String action, final Function0<Unit> block) {
            final PendingResult pending = this.goAsync();
            BuildersKt.launch(
               BoxService.this.serviceScope, null, null, (Function2)(new LxSuspendLambda2(null) {
                  int label;
                  // $VF: synthetic field
                  private Object L$0;

                  public final Object invokeSuspend(Object $result) {
                     CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);

                           try {
                              block.invoke();
                           } catch (Throwable var15) {
                              Log.e("BoxService", action + " failed", var15);
                           } finally {
                              PendingResult var5 = pending;

                              Object var6;
                              try {
                                 int $i$a$_runCatching_BoxService$receiver$1$offloadFromMain$1$1_7_210_0 = 0;
                                 var5.finish();
                                 var6 = KotlinResult.ok(Unit.INSTANCE);
                              } catch (Throwable var14) {
                                 var6 = KotlinResult.ok(ResultKt.createFailure(var14));
                              }

                              String var17 = action;
                              Throwable var10000 = KotlinResult.exceptionOrNull(var6);
                              if (var10000 != null) {
                                 var6 = var10000;
                                 int $i$a$_onFailure_BoxService$receiver$1$offloadFromMain$1$2_9_211_0 = 0;
                                 Log.e("BoxService", var17 + ": finish() failed", (Throwable)var6);
                              }
                           }

                           return Unit.INSTANCE;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
                  }
               }));
         }

         public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Log.d(
               "BoxService",
               "[vpn] service.receiver.onReceive action="
                  + intent.getAction()
                  + " status="
                  + BoxService.this.status.name()
                  + " registered="
                  + BoxService.this.receiverRegistered
            );
            String var3 = intent.getAction();
            if (var3 != null) {
               switch (var3.hashCode()) {
                  case -2128145023:
                     if (var3.equals("android.intent.action.SCREEN_OFF")) {
                        Log.d("BoxService", "[vpn] SCREEN_OFF → pause");
                        BoxService.this.lastPauseAt = SystemClock.elapsedRealtime();
                        BoxService.powerLane.post("pause(SCREEN_OFF)", () -> onReceive$lambda$6(BoxService.this));
                     }
                     break;
                  case -1763706448:
                     if (var3.equals("com.leadaxe.lxbox.ACTION_UPDATE_NOTIFICATION")) {
                        if (Intrinsics.areEqual(intent.getStringExtra("com.leadaxe.lxbox.extra.NOTIFICATION_REASON"), "delete")) {
                           BoxService.this.reshowNotification("delete");
                        } else if (BoxService.this.status == VpnStatus.Started) {
                           var var15 = this;
                           BoxService var17 = BoxService.this;

                           Object $this$onReceive_u24lambda_u244_4;
                           try {
                              $this$onReceive_u24lambda_u244_4 = var15;
                              int $i$a$_runCatching_BoxService$receiver$1$onReceive$5_4_259_0 = 0;
                              ServiceNotification var26 = var17.getNotification();
                              String var28 = ConfigManager.INSTANCE.getNotificationTitle();
                              CharSequence var8 = ConfigManager.INSTANCE.getNotificationText();
                              Object var10002;
                              if (var8.length() == 0) {
                                 String var9 = var28;
                                 ServiceNotification var10 = var26;
                                 int $i$a$_ifEmpty_BoxService$receiver$1$onReceive$5$1_5_262_4 = 0;
                                 String var12 = L10n.INSTANCE.str((Context)var17.service, string.status_connected);
                                 var26 = var10;
                                 var28 = var9;
                                 var10002 = var12;
                              } else {
                                 var10002 = var8;
                              }

                              ServiceNotification.show$default(var26, var28, (String)var10002, false, 4, null);
                              $this$onReceive_u24lambda_u244_4 = KotlinResult.ok(Unit.INSTANCE);
                           } catch (Throwable var13) {
                              $this$onReceive_u24lambda_u244_4 = KotlinResult.ok(ResultKt.createFailure(var13));
                           }

                           Throwable var27 = KotlinResult.exceptionOrNull($this$onReceive_u24lambda_u244_4);
                           if (var27 != null) {
                              Throwable var18 = var27;
                              int $i$a$_onFailure_BoxService$receiver$1$onReceive$6_7_266_0 = 0;
                              Log.e("BoxService", "ACTION_UPDATE_NOTIFICATION failed", var18);
                           }
                        }
                     }
                     break;
                  case -1454123155:
                     if (var3.equals("android.intent.action.SCREEN_ON")) {
                        if (Intrinsics.areEqual(BootReceiver.Companion.getBackgroundMode((Context)BoxService.this.service), "always")) {
                           Log.d("BoxService", "[vpn] SCREEN_ON → wake");
                           BoxService.this.lastWakeAt = SystemClock.elapsedRealtime();
                           BoxService.powerLane.post("wake(SCREEN_ON)", () -> onReceive$lambda$7(BoxService.this));
                        }

                        Log.d("BoxService", "[vpn] SCREEN_ON → rebindStaleEndpoints");
                        BoxService.powerLane.post("rebindStaleEndpoints", () -> onReceive$lambda$8(BoxService.this));
                        BoxService.this.reshowNotification("screen_on");
                     }
                     break;
                  case -364683514:
                     if (var3.equals("com.leadaxe.lxbox.ACTION_RECONNECT")) {
                        Log.d("BoxService", "[vpn] receiver: ACTION_RECONNECT → BoxVpnService.reconnect()");
                        var var4 = this;
                        BoxService var5 = BoxService.this;

                        Object $this$onReceive_u24lambda_u240_1;
                        try {
                           $this$onReceive_u24lambda_u240_1 = var4;
                           int $i$a$_runCatching_BoxService$receiver$1$onReceive$1_1_225_0 = 0;
                           BoxVpnService.Companion var10000 = BoxVpnService.Companion;
                           Context var10001 = var5.service.getApplicationContext();
                           Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
                           var10000.reconnect(var10001);
                           $this$onReceive_u24lambda_u240_1 = KotlinResult.ok(Unit.INSTANCE);
                        } catch (Throwable var14) {
                           $this$onReceive_u24lambda_u240_1 = KotlinResult.ok(ResultKt.createFailure(var14));
                        }

                        Throwable var25 = KotlinResult.exceptionOrNull($this$onReceive_u24lambda_u240_1);
                        if (var25 != null) {
                           Throwable var16 = var25;
                           int $i$a$_onFailure_BoxService$receiver$1$onReceive$2_3_226_0 = 0;
                           Log.e("BoxService", "ACTION_RECONNECT failed", var16);
                        }
                     }
                     break;
                  case -194713901:
                     if (var3.equals("com.leadaxe.lxbox.ACTION_STOP")) {
                        BoxService.this.doStop();
                     }
                     break;
                  case 870701415:
                     if (var3.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED") && VERSION.SDK_INT >= 23) {
                        BoxService.this.onIdleModeChanged();
                     }
                     break;
                  case 1113912071:
                     if (var3.equals("com.leadaxe.lxbox.ACTION_FORCE_STOP")) {
                        BoxService.this.doForceStop();
                     }
                     break;
                  case 1316374349:
                     if (var3.equals("com.leadaxe.lxbox.ACTION_RESET_NETWORK")) {
                        Log.d("BoxService", "[vpn] receiver: ACTION_RESET_NETWORK → cs.resetNetwork() (off-main)");
                        this.offloadFromMain("ACTION_RESET_NETWORK", () -> onReceive$lambda$3(BoxService.this));
                     }
                     break;
                  case 1815931946:
                     if (var3.equals("com.leadaxe.lxbox.ACTION_RELOAD")) {
                        Log.d("BoxService", "[vpn] receiver: ACTION_RELOAD → serviceReload() (off-main)");
                        this.offloadFromMain("ACTION_RELOAD", () -> onReceive$lambda$2(BoxService.this));
                     }
               }
            }
         }

         private static final Unit onReceive$lambda$2(BoxService this$0) {
            this$0.serviceReload();
            return Unit.INSTANCE;
         }

         private static final Unit onReceive$lambda$3(BoxService this$0) {
            this$0.lastResetNetworkAt = SystemClock.elapsedRealtime();
            CommandServer var10000 = this$0.commandServer.get();
            if (var10000 != null) {
               var10000.resetNetwork();
            }

            return Unit.INSTANCE;
         }

         private static final Unit onReceive$lambda$6(BoxService this$0) {
            CommandServer var10000 = this$0.commandServer.get();
            if (var10000 != null) {
               var10000.pause();
            }

            return Unit.INSTANCE;
         }

         private static final Unit onReceive$lambda$7(BoxService this$0) {
            CommandServer var10000 = this$0.commandServer.get();
            if (var10000 != null) {
               var10000.wake();
            }

            return Unit.INSTANCE;
         }

         private static final Unit onReceive$lambda$8(BoxService this$0) {
            CommandServer var10000 = this$0.commandServer.get();
            if (var10000 != null) {
               var10000.rebindStaleEndpoints();
            }

            return Unit.INSTANCE;
         }
      };
      this.mainHandler = new Handler(Looper.getMainLooper());
      this.ledger = new StartLedger();
      this.ansiEscapeRe = new Regex("\\u001B\\[[0-9;]*[A-Za-z]|\\u001B");
      this.traceDebugRe = new Regex("\\b(TRACE|DEBUG)\\b");
   }

   private final void resetScope() {
      CoroutineScopeKt.cancel(this.serviceScope, null);
      this.serviceScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getIO()));
      CoroutineScopeKt.cancel(this.forceStopScope, null);
      this.forceStopScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getIO()));
   }

   @NotNull
   public final AtomicReference<ParcelFileDescriptor> getFileDescriptor() {
      return this.fileDescriptor;
   }

   private final void setReceiverRegistered(boolean value) {
      this.receiverRegistered = value;
      BoxVpnService.Companion.setStopReceiverAlive$app_debug(value);
   }

   private final ServiceNotification getNotification() {
      Lazy var1 = this.notification$delegate;
      return (ServiceNotification)var1.getValue();
   }

   private final void reshowNotification(String reason) {
      this.mainHandler.post(() -> BoxService.reshowNotification$lambda$0(this, $reason));
   }

   public final void onCreate() {
      BoxApplication.Companion var10000 = BoxApplication.Companion;
      Context var10001 = this.service.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
      var10000.initialize(var10001);
   }

   public final int onStartCommand(@Nullable Intent intent, int flags, int startId) {
      this.ledger.delivered(startId);
      Log.d(
         "BoxService",
         "[vpn] onStartCommand action="
            + (intent != null ? intent.getAction() : null)
            + " status="
            + this.status.name()
            + " startId="
            + startId
            + " receiverRegistered="
            + this.receiverRegistered
      );
      if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.leadaxe.lxbox.ACTION_CLEAR_STALE_NOTIFICATION")) {
         if (this.status != VpnStatus.Stopped) {
            BoxService var20 = this;

            try {
               BoxService $this$onStartCommand_u24lambda_u240_1 = var20;
               int $i$a$_runCatching_BoxService$onStartCommand$1_1_407_0 = 0;
               switch ($this$onStartCommand_u24lambda_u240_1.status) {
                  case Started:
                     ServiceNotification var30 = $this$onStartCommand_u24lambda_u240_1.getNotification();
                     String var31 = ConfigManager.INSTANCE.getNotificationTitle();
                     CharSequence var7 = ConfigManager.INSTANCE.getNotificationText();
                     Object var10002;
                     if (var7.length() == 0) {
                        String var29 = var31;
                        ServiceNotification var9 = var30;
                        int $i$a$_ifEmpty_BoxService$onStartCommand$1$1_2_411_1 = 0;
                        String var11 = L10n.INSTANCE.str((Context)$this$onStartCommand_u24lambda_u240_1.service, string.status_connected);
                        var30 = var9;
                        var31 = var29;
                        var10002 = var11;
                     } else {
                        var10002 = var7;
                     }

                     ServiceNotification.show$default(var30, var31, (String)var10002, false, 4, null);
                     break;
                  case Stopping:
                     ServiceNotification.show$default(
                        $this$onStartCommand_u24lambda_u240_1.getNotification(),
                        ConfigManager.INSTANCE.getNotificationTitle(),
                        L10n.INSTANCE.str((Context)$this$onStartCommand_u24lambda_u240_1.service, string.notification_status_starting),
                        false,
                        4,
                        null
                     );
                     $this$onStartCommand_u24lambda_u240_1.getNotification().stop();
                     break;
                  default:
                     ServiceNotification.show$default(
                        $this$onStartCommand_u24lambda_u240_1.getNotification(),
                        ConfigManager.INSTANCE.getNotificationTitle(),
                        L10n.INSTANCE.str((Context)$this$onStartCommand_u24lambda_u240_1.service, string.notification_status_starting),
                        false,
                        4,
                        null
                     );
               }

               Object var26 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var15) {
               Object var24 = KotlinResult.ok(ResultKt.createFailure(var15));
            }

            return 1;
         } else {
            BoxService var19 = this;

            try {
               BoxService $this$onStartCommand_u24lambda_u241_3 = var19;
               int $i$a$_runCatching_BoxService$onStartCommand$2_3_431_0 = 0;
               ServiceNotification.show$default(
                  $this$onStartCommand_u24lambda_u241_3.getNotification(),
                  ConfigManager.INSTANCE.getNotificationTitle(),
                  L10n.INSTANCE.str((Context)$this$onStartCommand_u24lambda_u241_3.service, string.notification_status_starting),
                  false,
                  4,
                  null
               );
               $this$onStartCommand_u24lambda_u241_3 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var16) {
               Object var21 = KotlinResult.ok(ResultKt.createFailure(var16));
            }

            this.getNotification().stop();
            this.service.stopSelf(startId);
            Log.w("BoxService", "[vpn §430] bounce done — foreground shown and removed, stopSelf(" + startId + ")");
            return 2;
         }
      } else if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.leadaxe.lxbox.ACTION_FORCE_STOP")) {
         if (this.status == VpnStatus.Stopped) {
            Log.d("BoxService", "[vpn §663] ACTION_FORCE_STOP via startService — already Stopped, stopSelf(" + startId + ")");
            this.service.stopSelf(startId);
         } else {
            this.doForceStop();
         }

         return 2;
      } else {
         if (intent == null) {
            int n = BootReceiver.Companion.noteStickyRestart(BootReceiver.Companion, (Context)this.service, 0L);
            Log.w("BoxService", "[vpn §428] sticky restart #" + n + " (limit=3 per 300s)");
            if (n >= 3) {
               this.getNotification()
                  .showAlert(
                     L10n.INSTANCE.str((Context)this.service, string.sticky_restart_storm_title),
                     L10n.INSTANCE.str((Context)this.service, string.sticky_restart_storm_text)
                  );
               this.service.stopSelf(this.ledger.stopToken());
               return 2;
            }
         } else {
            this.getNotification().cancelAlert();
         }

         try {
            ServiceNotification.show$default(
               this.getNotification(),
               ConfigManager.INSTANCE.getNotificationTitle(),
               L10n.INSTANCE.str((Context)this.service, string.notification_status_starting),
               false,
               4,
               null
            );
         } catch (Throwable var17) {
            Log.e("BoxService", "[vpn §428] startForeground failed — stopSelf", var17);
            this.service.stopSelf(this.ledger.stopToken());
            return 2;
         }

         if (intent != null && BoxVpnService.Companion.startArrived$app_debug() && this.status == VpnStatus.Stopped) {
            BgLifecycle.INSTANCE.journal("start cancelled in pid " + Process.myPid() + ": a Stop came before the service existed");
            this.getNotification().stop();
            this.service.stopSelf(this.ledger.stopToken());
            return 2;
         } else if (this.status != VpnStatus.Stopped) {
            Log.w("BoxService", "[vpn] onStartCommand GUARD — status=" + this.status.name() + " != Stopped, silent return");
            if (intent != null) {
               BgLifecycle.INSTANCE.journal("start ignored in pid " + Process.myPid() + ": service status is " + this.status.name());
            }

            return 1;
         } else {
            if (intent != null) {
               BgLifecycle.INSTANCE.journal("start reached the service in pid " + Process.myPid());
            }

            BgLifecycle.INSTANCE.startSettled();
            this.ledger.begin();
            final Job previousTeardown = this.forceTeardown;
            this.resetScope();
            setStatus$default(this, VpnStatus.Starting, null, false, null, 14, null);
            coreLogsVerbose = BootReceiver.Companion.isCoreLogsVerbose((Context)this.service);
            if (!this.receiverRegistered) {
               String mode = BootReceiver.Companion.getBackgroundMode((Context)this.service);
               Log.d("BoxService", "[vpn] registerReceiver from onStartCommand mode=" + mode);
               Context var10000 = (Context)this.service;
               BroadcastReceiver var10001 = this.receiver;
               IntentFilter var6 = new IntentFilter();
               BroadcastReceiver var13 = var10001;
               Context var12 = var10000;
               int $i$a$_apply_BoxService$onStartCommand$3_4_526_0 = 0;
               var6.addAction("com.leadaxe.lxbox.ACTION_STOP");
               var6.addAction("com.leadaxe.lxbox.ACTION_FORCE_STOP");
               var6.addAction("com.leadaxe.lxbox.ACTION_RECONNECT");
               var6.addAction("com.leadaxe.lxbox.ACTION_RELOAD");
               var6.addAction("com.leadaxe.lxbox.ACTION_RESET_NETWORK");
               var6.addAction("com.leadaxe.lxbox.ACTION_UPDATE_NOTIFICATION");
               var6.addAction("android.intent.action.SCREEN_ON");
               if (Intrinsics.areEqual(mode, "lazy")) {
                  if (VERSION.SDK_INT >= 23) {
                     var6.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
                  }
               } else if (Intrinsics.areEqual(mode, "always")) {
                  var6.addAction("android.intent.action.SCREEN_OFF");
               }

               Unit var14 = Unit.INSTANCE;
               ContextCompat.registerReceiver(var12, var13, var6, 4);
               this.setReceiverRegistered(true);
            }

            BuildersKt.launch(this.serviceScope, null, null, (Function2)(new LxSuspendLambda2(null) {
               Object L$0;
               int I$0;
               int label;

               // $VF: Handled exception range with multiple entry points by splitting it
               // $VF: Duplicated exception handlers to handle obfuscated exceptions
               public final Object invokeSuspend(Object $result) {
                  Object var5;
                  Throwable t;
                  BoxService var10000;
                  String var10001;
                  label95: {
                     label94: {
                        label109: {
                           label91: {
                              label90: {
                                 var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);

                                       try {
                                          if (previousTeardown == null) {
                                             break label90;
                                          }

                                          final Job job_1 = previousTeardown;
                                          int $i$a$_let_BoxService$onStartCommand$4$1_1_559_0 = 0;
                                          if (!job_1.isActive()) {
                                             break label91;
                                          }

                                          Log.w("BoxService", "[vpn] start waits for the force-stop teardown of the previous tunnel");
                                          Function2 var26 = (Function2)(new LxSuspendLambda2(null) {
                                             int label;

                                             public final Object invokeSuspend(Object $result) {
                                                Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                   case 0:
                                                      ResultKt.throwOnFailure($result);
                                                      Job var10000 = job_1;
                                                      Continuation var10001 = (Continuation)this;
                                                      this.label = 1;
                                                      if (var10000.join(var10001) == var2) {
                                                         return var2;
                                                      }
                                                      break;
                                                   case 1:
                                                      ResultKt.throwOnFailure($result);
                                                      break;
                                                   default:
                                                      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }

                                                return Unit.INSTANCE;
                                             }

                                             public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                return (Continuation<Unit>)(Continuation<?>)this;
                                             }

                                             public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                                return this.invokeSuspend(Unit.INSTANCE);
                                             }
                                          });
                                          this.L$0 = SpillingKt.nullOutSpilledVariable(job_1);
                                          this.I$0 = $i$a$_let_BoxService$onStartCommand$4$1_1_559_0;
                                          this.label = 1;
                                          var10000 = (BoxService)TimeoutKt.withTimeoutOrNull(6500L, var26, this);
                                       } catch (CancellationException var18x) {
                                          Log.d("BoxService", "[vpn] start coroutine cancelled: " + var18x.getMessage());
                                          throw var18x;
                                       } catch (Throwable var19) {
                                          t = var19;
                                          Log.e("BoxService", "Start failed", var19);
                                          var10000 = BoxService.this;
                                          var10001 = var19.getMessage();
                                          if (var10001 != null) {
                                             break label95;
                                          }
                                          break label94;
                                       }

                                       if (var10000 == var5) {
                                          return var5;
                                       }
                                       break;
                                    case 1:
                                       int $i$a$_let_BoxService$onStartCommand$4$1_1_559_0 = this.I$0;
                                       Job job_1 = (Job)this.L$0;

                                       try {
                                          ResultKt.throwOnFailure($result);
                                          break;
                                       } catch (CancellationException var14) {
                                          Log.d("BoxService", "[vpn] start coroutine cancelled: " + var14.getMessage());
                                          throw var14;
                                       } catch (Throwable var15) {
                                          t = var15;
                                          Log.e("BoxService", "Start failed", var15);
                                          var10000 = BoxService.this;
                                          var10001 = var15.getMessage();
                                          if (var10001 != null) {
                                             break label95;
                                          }
                                          break label94;
                                       }
                                    case 2:
                                       try {
                                          ResultKt.throwOnFailure($result);
                                          break label109;
                                       } catch (CancellationException var16) {
                                          Log.d("BoxService", "[vpn] start coroutine cancelled: " + var16.getMessage());
                                          throw var16;
                                       } catch (Throwable var17) {
                                          t = var17;
                                          Log.e("BoxService", "Start failed", var17);
                                          var10000 = BoxService.this;
                                          var10001 = var17.getMessage();
                                          if (var10001 != null) {
                                             break label95;
                                          }
                                          break label94;
                                       }
                                    case 3:
                                       t = (Throwable)this.L$0;
                                       ResultKt.throwOnFailure($result);
                                       return Unit.INSTANCE;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 try {
                                    break label91;
                                 } catch (CancellationException var12) {
                                    Log.d("BoxService", "[vpn] start coroutine cancelled: " + var12.getMessage());
                                    throw var12;
                                 } catch (Throwable var13) {
                                    t = var13;
                                    Log.e("BoxService", "Start failed", var13);
                                    var10000 = BoxService.this;
                                    var10001 = var13.getMessage();
                                    if (var10001 != null) {
                                       break label95;
                                    }
                                    break label94;
                                 }
                              }

                              try {
                                 ;
                              } catch (CancellationException var10) {
                                 Log.d("BoxService", "[vpn] start coroutine cancelled: " + var10.getMessage());
                                 throw var10;
                              } catch (Throwable var11) {
                                 t = var11;
                                 Log.e("BoxService", "Start failed", var11);
                                 var10000 = BoxService.this;
                                 var10001 = var11.getMessage();
                                 if (var10001 != null) {
                                    break label95;
                                 }
                                 break label94;
                              }
                           }

                           try {
                              BoxApplication.Companion.ensureLibbox();
                              BoxService.this.startCommandServer();
                              var10000 = BoxService.this;
                              Continuation var27 = (Continuation)this;
                              this.L$0 = null;
                              this.label = 2;
                              var10000 = (BoxService)var10000.startSingbox(var27);
                           } catch (CancellationException var8) {
                              Log.d("BoxService", "[vpn] start coroutine cancelled: " + var8.getMessage());
                              throw var8;
                           } catch (Throwable var9) {
                              t = var9;
                              Log.e("BoxService", "Start failed", var9);
                              var10000 = BoxService.this;
                              var10001 = var9.getMessage();
                              if (var10001 != null) {
                                 break label95;
                              }
                              break label94;
                           }

                           if (var10000 == var5) {
                              return var5;
                           }
                        }

                        try {
                           return Unit.INSTANCE;
                        } catch (CancellationException var6) {
                           Log.d("BoxService", "[vpn] start coroutine cancelled: " + var6.getMessage());
                           throw var6;
                        } catch (Throwable var7) {
                           t = var7;
                           Log.e("BoxService", "Start failed", var7);
                           var10000 = BoxService.this;
                           var10001 = var7.getMessage();
                           if (var10001 != null) {
                              break label95;
                           }
                        }
                     }

                     var10001 = L10n.INSTANCE.str((Context)BoxService.this.service, string.stop_alert_unknown_error);
                  }

                  Continuation var10003 = (Continuation)this;
                  this.L$0 = SpillingKt.nullOutSpilledVariable(t);
                  this.label = 3;
                  return BoxService.stopAndAlert$default(var10000, var10001, null, var10003, 2, null) == var5 ? var5 : Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }));
            return 1;
         }
      }
   }

   public final void onDestroy(boolean current) {
      Log.d("BoxService", "[vpn] onDestroy status=" + this.status.name() + " receiverRegistered=" + this.receiverRegistered + " current=" + current);
      this.destroyed = true;
      CoroutineScopeKt.cancel(this.serviceScope, null);
      if (this.receiverRegistered) {
         BoxService var2 = this;

         try {
            BoxService $this$onDestroy_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxService$onDestroy$1_1_594_0 = 0;
            $this$onDestroy_u24lambda_u240_1.service.unregisterReceiver($this$onDestroy_u24lambda_u240_1.receiver);
            $this$onDestroy_u24lambda_u240_1 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var7) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var7));
         }

         this.setReceiverRegistered(false);
      }

      if (current && TunnelState.INSTANCE.getStatus() != VpnStatus.Stopped) {
         BoxVpnService.Companion.setCurrentStatus$app_debug(BoxVpnService.Companion, VpnStatus.Stopped, false);
         BoxService var8 = this;

         Object $this$onDestroy_u24lambda_u241_2;
         try {
            $this$onDestroy_u24lambda_u241_2 = var8;
            int $i$a$_runCatching_BoxService$onDestroy$2_2_599_0 = 0;
            LxBoxTileService.Companion var10000 = LxBoxTileService.Companion;
            Context var10001 = $this$onDestroy_u24lambda_u241_2.service.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
            var10000.refreshTile(var10001);
            $this$onDestroy_u24lambda_u241_2 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            $this$onDestroy_u24lambda_u241_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var15 = KotlinResult.exceptionOrNull($this$onDestroy_u24lambda_u241_2);
         if (var15 != null) {
            $this$onDestroy_u24lambda_u241_2 = var15;
            int $i$a$_onFailure_BoxService$onDestroy$3_4_600_0 = 0;
            Log.w("BoxService", "refreshTile in onDestroy failed: " + ((Throwable)$this$onDestroy_u24lambda_u241_2).getMessage());
         }
      }
   }

   // $VF: synthetic method
   public static void onDestroy$default(BoxService var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.onDestroy(var1);
   }

   public final void onTaskRemoved(@Nullable Intent rootIntent) {
      if (!BootReceiver.Companion.isKeepOnExit((Context)this.service)) {
         Log.d("BoxService", "App removed from recents — stopping VPN");
         this.doStop();
      }
   }

   public final void onRevoke() {
      Log.d("BoxService", "onRevoke — VPN taken by another app");
      this.closeFileDescriptor("onRevoke");
      closeCommandServerAtomic$default(this, "revoke", null, 2, null);
      if (this.receiverRegistered) {
         BoxService var1 = this;

         try {
            BoxService $this$onRevoke_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_BoxService$onRevoke$1_1_618_0 = 0;
            $this$onRevoke_u24lambda_u240_1.service.unregisterReceiver($this$onRevoke_u24lambda_u240_1.receiver);
            $this$onRevoke_u24lambda_u240_1 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }

         this.setReceiverRegistered(false);
      }

      this.getNotification().stop();
      setStatus$default(
         this, VpnStatus.Stopped, "Another VPN app took the system VPN slot (e.g. an always-on VPN). Start again to reconnect.", true, null, 8, null
      );
      CoroutineScopeKt.cancel(this.serviceScope, null);
      this.service.stopSelf(this.ledger.stopToken());
   }

   private final void closeFileDescriptor(String reason) {
      ParcelFileDescriptor pfd = this.fileDescriptor.getAndSet(null);
      Integer var10000;
      if (pfd != null) {
         ParcelFileDescriptor var4 = pfd;

         Object var5;
         try {
            int $i$a$_runCatching_BoxService$closeFileDescriptor$fd$1_1_657_0 = 0;
            var5 = KotlinResult.ok(var4.getFd());
         } catch (Throwable var9) {
            var5 = KotlinResult.ok(ResultKt.createFailure(var9));
         }

         var10000 = (Integer)(KotlinResult.isFailure(var5) ? null : var5);
      } else {
         var10000 = null;
      }

      Integer fd = var10000;
      Object var10002 = fd;
      if (fd == null) {
         var10002 = "already-closed";
      }

      Log.w("BoxService", "[fd §329] close(" + reason + ") fd=" + var10002 + " at=" + SystemClock.elapsedRealtime() + "ms");
      if (pfd != null) {
         ParcelFileDescriptor var10 = pfd;

         Object var12;
         try {
            int $i$a$_runCatching_BoxService$closeFileDescriptor$1_2_660_0 = 0;
            var10.close();
            var12 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            var12 = KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var15 = KotlinResult.exceptionOrNull(var12);
         if (var15 != null) {
            var12 = var15;
            int $i$a$_onFailure_BoxService$closeFileDescriptor$2_4_661_0 = 0;
            Log.w("BoxService", "closeFileDescriptor(" + reason + "): close failed: " + ((Throwable)var12).getMessage());
         }

         KotlinResult.box(var12);
      }
   }

   private final void closeCommandServerAtomic(String reason, StopTrace trace) {
      ScreenCoreSession.INSTANCE.closeForCoreStop();
      BoxService cs = this;

      Object $this$closeCommandServerAtomic_u24lambda_u240_1;
      try {
         $this$closeCommandServerAtomic_u24lambda_u240_1 = cs;
         int $i$a$_runCatching_BoxService$closeCommandServerAtomic$1_1_674_0 = 0;
         ServiceCommandClient var10000 = CoreSession.INSTANCE.getClient();
         Unit var32;
         if (var10000 != null) {
            var10000.shutdownAll();
            var32 = Unit.INSTANCE;
         } else {
            var32 = null;
         }

         $this$closeCommandServerAtomic_u24lambda_u240_1 = (BoxService)KotlinResult.ok(var32);
      } catch (Throwable var14) {
         $this$closeCommandServerAtomic_u24lambda_u240_1 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var14));
      }

      Throwable var33 = KotlinResult.exceptionOrNull($this$closeCommandServerAtomic_u24lambda_u240_1);
      if (var33 != null) {
         $this$closeCommandServerAtomic_u24lambda_u240_1 = var33;
         int $i$a$_onFailure_BoxService$closeCommandServerAtomic$2_3_675_0 = 0;
         Log.w(
            "BoxService",
            "closeCommandServerAtomic(" + reason + "): commandClient shutdown failed: " + ((Throwable)$this$closeCommandServerAtomic_u24lambda_u240_1).getMessage()
         );
      }

      CoreSession.INSTANCE.close$app_debug();
      if (current == this) {
         current = null;
         CommandLane.INSTANCE.setWarningSink(null);
      }

      CommandServer var34 = this.commandServer.getAndSet(null);
      if (var34 != null) {
         CommandServer csx = var34;
         $this$closeCommandServerAtomic_u24lambda_u240_1 = this;

         Object $this$closeCommandServerAtomic_u24lambda_u242_4;
         try {
            $this$closeCommandServerAtomic_u24lambda_u242_4 = $this$closeCommandServerAtomic_u24lambda_u240_1;
            int $i$a$_runCatching_BoxService$closeCommandServerAtomic$3_4_706_0 = 0;
            csx.close();
            $this$closeCommandServerAtomic_u24lambda_u242_4 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var13) {
            $this$closeCommandServerAtomic_u24lambda_u242_4 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var13));
         }

         var33 = KotlinResult.exceptionOrNull($this$closeCommandServerAtomic_u24lambda_u242_4);
         if (var33 != null) {
            $this$closeCommandServerAtomic_u24lambda_u242_4 = var33;
            int $i$a$_onFailure_BoxService$closeCommandServerAtomic$4_6_707_0 = 0;
            Log.w("BoxService", "closeCommandServerAtomic(" + reason + "): close failed: " + ((Throwable)$this$closeCommandServerAtomic_u24lambda_u242_4).getMessage());
         }

         Log.w("BoxService", "[fd §330] listener closed(" + reason + ") at=" + SystemClock.elapsedRealtime() + "ms");
         if (trace != null) {
            StopTrace.mark$default(trace, "closeCommandServer: listener closed, closeService begin", false, 2, null);
         }

         $this$closeCommandServerAtomic_u24lambda_u240_1 = this;

         try {
            $this$closeCommandServerAtomic_u24lambda_u242_4 = $this$closeCommandServerAtomic_u24lambda_u240_1;
            int $i$a$_runCatching_BoxService$closeCommandServerAtomic$5_7_711_0 = 0;
            csx.closeService();
            $this$closeCommandServerAtomic_u24lambda_u242_4 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var12) {
            $this$closeCommandServerAtomic_u24lambda_u242_4 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var12));
         }

         var33 = KotlinResult.exceptionOrNull($this$closeCommandServerAtomic_u24lambda_u242_4);
         if (var33 != null) {
            $this$closeCommandServerAtomic_u24lambda_u242_4 = var33;
            Throwable it_9 = (Throwable)$this$closeCommandServerAtomic_u24lambda_u242_4;
            int $i$a$_onFailure_BoxService$closeCommandServerAtomic$6_9_711_0 = 0;
            Log.e("BoxService", "closeCommandServerAtomic(" + reason + "): closeService failed", (Throwable)$this$closeCommandServerAtomic_u24lambda_u242_4);
            BoxService var8 = this;

            try {
               BoxService $this$closeCommandServerAtomic_u24lambda_u245_u240_10 = var8;
               int $i$a$_runCatching_BoxService$closeCommandServerAtomic$6$1_10_713_9 = 0;
               csx.setError("android: " + reason + " close service: " + it_9.getMessage());
               $this$closeCommandServerAtomic_u24lambda_u245_u240_10 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var11) {
               Object var9 = KotlinResult.ok(ResultKt.createFailure(var11));
            }
         }
      }
   }

   // $VF: synthetic method
   static void closeCommandServerAtomic$default(BoxService var0, String var1, StopTrace var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.closeCommandServerAtomic(var1, var2);
   }

   private final Object startSingbox(Continuation<? super Unit> $completion) {
      LxContinuationImpl $continuation;
      label265: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return BoxService.this.startSingbox((Continuation<? super Unit>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var17 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      String config;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);

            try {
               BoxApplication.Companion.ensureLibbox();
            } catch (Throwable var24) {
               L10n var10001 = L10n.INSTANCE;
               Context var10002 = (Context)this.service;
               int var10003 = string.stop_alert_libbox_init_failed;
               Object[] var36 = new Object[1];
               String var10006 = var24.getMessage();
               if (var10006 == null) {
                  var10006 = "";
               }

               var36[0] = var10006;
               String var102 = var10001.str(var10002, var10003, var36);
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(var24);
               $continuation.label = 1;
               if (stopAndAlert$default(this, var102, null, $continuation, 2, null) == var17) {
                  return var17;
               }

               return Unit.INSTANCE;
            }

            config = ConfigManager.INSTANCE.load();
            if (StringsKt.isBlank(config) || Intrinsics.areEqual(config, "{}")) {
               String var111 = L10n.INSTANCE.str((Context)this.service, string.stop_alert_empty_config);
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(config);
               $continuation.label = 2;
               if (stopAndAlert$default(this, var111, null, $continuation, 2, null) == var17) {
                  return var17;
               }

               return Unit.INSTANCE;
            }

            if (ConfigFile.INSTANCE.isFromOtherVersion((Context)this.service)) {
               ConfigFile.INSTANCE.markStartAfterRebuild((Context)this.service);
               String var110 = L10n.INSTANCE.str((Context)this.service, string.stop_alert_config_from_other_version);
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(config);
               $continuation.label = 3;
               if (stopAndAlert$default(this, var110, null, $continuation, 2, null) == var17) {
                  return var17;
               }

               return Unit.INSTANCE;
            }

            DefaultNetworkMonitor var10000 = DefaultNetworkMonitor.INSTANCE;
            CoroutineScope var103 = this.serviceScope;
            Function0 var112 = () -> BoxService.startSingbox$lambda$0(this);
            $continuation.L$0 = config;
            $continuation.label = 4;
            if (var10000.start(var103, var112, $continuation) == var17) {
               return var17;
            }
            break;
         case 1: {
            Throwable t = (Throwable)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         }
         case 2:
            config = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 3:
            config = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 4:
            config = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         case 5:
            int $i$a$_run_BoxService$startSingbox$cs$1_1_758_0 = $continuation.I$0;
            Object $this$startSingbox_u24lambda_u241_1 = (BoxService)$continuation.L$1;
            config = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 6: {
            String core = (String)$continuation.L$3;
            Throwable t = (Throwable)$continuation.L$2;
            CommandServer cs = (CommandServer)$continuation.L$1;
            config = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         }
         case 7: {
            List missing = (List)$continuation.L$3;
            List needed = (List)$continuation.L$2;
            CommandServer cs = (CommandServer)$continuation.L$1;
            config = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         }
         case 8: {
            CommandServer cs = (CommandServer)$continuation.L$1;
            config = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      CommandServer var94 = this.commandServer.get();
      if (var94 == null) {
         BoxService $this$startSingbox_u24lambda_u241_1 = this;
         int $i$a$_run_BoxService$startSingbox$cs$1_1_758_0 = 0;
         String var109 = L10n.INSTANCE.str((Context)$this$startSingbox_u24lambda_u241_1.service, string.stop_alert_no_command_server);
         $continuation.L$0 = SpillingKt.nullOutSpilledVariable(config);
         $continuation.L$1 = SpillingKt.nullOutSpilledVariable($this$startSingbox_u24lambda_u241_1);
         $continuation.I$0 = $i$a$_run_BoxService$startSingbox$cs$1_1_758_0;
         $continuation.label = 5;
         return stopAndAlert$default($this$startSingbox_u24lambda_u241_1, var109, null, $continuation, 2, null) == var17 ? var17 : Unit.INSTANCE;
      } else {
         CommandServer cs = var94;
         BoxService var39 = this;

         Object $this$startSingbox_u24lambda_u242_2;
         try {
            $this$startSingbox_u24lambda_u242_2 = var39;
            int $i$a$_runCatching_BoxService$startSingbox$3_2_766_0 = 0;
            Taildrop var95 = Taildrop.INSTANCE;
            File var104 = $this$startSingbox_u24lambda_u242_2.service.getFilesDir();
            Intrinsics.checkNotNullExpressionValue(var104, "getFilesDir(...)");
            var95.migrateLegacyInbox(var104, config);
            $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var23) {
            $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var23));
         }

         Throwable var96 = KotlinResult.exceptionOrNull($this$startSingbox_u24lambda_u242_2);
         if (var96 != null) {
            $this$startSingbox_u24lambda_u242_2 = var96;
            int $i$a$_onFailure_BoxService$startSingbox$4_4_767_0 = 0;
            Log.w("BoxService", "taildrop legacy migration failed: " + $this$startSingbox_u24lambda_u242_2.getClass().getSimpleName());
         }

         var39 = this;

         try {
            $this$startSingbox_u24lambda_u242_2 = var39;
            int $i$a$_runCatching_BoxService$startSingbox$5_5_770_0 = 0;
            Taildrop.INSTANCE.sweepInboxesBeforeCoreStart((Context)$this$startSingbox_u24lambda_u242_2.service);
            $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var22) {
            $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var22));
         }

         Throwable var97 = KotlinResult.exceptionOrNull($this$startSingbox_u24lambda_u242_2);
         if (var97 != null) {
            $this$startSingbox_u24lambda_u242_2 = var97;
            int $i$a$_onFailure_BoxService$startSingbox$6_7_771_0 = 0;
            Log.w("BoxService", "taildrop inbox sweep failed: " + $this$startSingbox_u24lambda_u242_2.getClass().getSimpleName());
         }

         try {
            CacheDbLockRetry var41 = CacheDbLockRetry.INSTANCE;
            $this$startSingbox_u24lambda_u242_2 = "vpn";
            int $i$f$startOrRetry_8_776 = 0;

            try {
               int $i$a$_startOrRetry_BoxService$startSingbox$7_9_1517_0 = 0;
               cs.startOrReloadService(config, this.buildOverrideOptions(config));
               Unit var93 = Unit.INSTANCE;
            } catch (Throwable var25) {
               if (!var41.isLockTimeout(var25)) {
                  throw var25;
               }

               var41.onLockTimeout($this$startSingbox_u24lambda_u242_2, var25);
               int $i$a$_startOrRetry_BoxService$startSingbox$7_10_1521_0 = 0;
               cs.startOrReloadService(config, this.buildOverrideOptions(config));
               Unit var8 = Unit.INSTANCE;
            }
         } catch (Throwable var26) {
            String var98 = var26.getMessage();
            if (var98 == null) {
               var98 = "";
            }

            $this$startSingbox_u24lambda_u242_2 = var98;
            L10n var105 = L10n.INSTANCE;
            Context var113 = (Context)this.service;
            int var114 = string.stop_alert_start_failed;
            Object[] var76 = new Object[]{$this$startSingbox_u24lambda_u242_2};
            String var106 = var105.str(var113, var114, var76);
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(config);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(cs);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable(var26);
            $continuation.L$3 = SpillingKt.nullOutSpilledVariable($this$startSingbox_u24lambda_u242_2);
            $continuation.label = 6;
            if (this.stopAndAlert(var106, (String)$this$startSingbox_u24lambda_u242_2, $continuation) == var17) {
               return var17;
            }

            return Unit.INSTANCE;
         }

         var39 = this;

         try {
            $this$startSingbox_u24lambda_u242_2 = var39;
            int $i$a$_runCatching_BoxService$startSingbox$8_11_806_0 = 0;
            $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(Boxing.boxBoolean(cs.needWIFIState()));
         } catch (Throwable var21) {
            $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var21));
         }

         $this$startSingbox_u24lambda_u242_2 = Boxing.boxBoolean(false);
         if ((Boolean)(KotlinResult.isFailure($this$startSingbox_u24lambda_u242_2) ? $this$startSingbox_u24lambda_u242_2 : $this$startSingbox_u24lambda_u242_2)) {
            List needed = new ArrayList();
            if (VERSION.SDK_INT < 29) {
               $this$startSingbox_u24lambda_u242_2 = needed;
               $this$startSingbox_u24lambda_u242_2.add("android.permission.ACCESS_FINE_LOCATION");
            } else {
               $this$startSingbox_u24lambda_u242_2 = needed;
               $this$startSingbox_u24lambda_u242_2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }

            if (VERSION.SDK_INT >= 33) {
               $this$startSingbox_u24lambda_u242_2 = needed;
               $this$startSingbox_u24lambda_u242_2.add("android.permission.NEARBY_WIFI_DEVICES");
            }

            Iterable $this$filter_12 = needed;
            int $i$f$filter_12_822 = 0;
            var destination_13 = new ArrayList();
            int $i$f$filterTo_13_1522 = 0;

            for (Object element_13 : $this$filter_12) {
               String it_14 = (String)element_13;
               int $i$a$_filter_BoxService$startSingbox$missing$1_14_1523_0 = 0;
               if (this.service.checkSelfPermission(it_14) != 0) {
                  destination_13.add(element_13);
               }
            }

            List missing = (List)destination_13;
            if (!missing.isEmpty()) {
               Log.e("BoxService", "[vpn] config requires WIFI state but missing: " + missing);
               String var108 = "alert:permission_location:" + CollectionsKt.joinToString(missing, ",", null, null, 0, null, null);
               $continuation.L$0 = SpillingKt.nullOutSpilledVariable(config);
               $continuation.L$1 = SpillingKt.nullOutSpilledVariable(cs);
               $continuation.L$2 = SpillingKt.nullOutSpilledVariable(needed);
               $continuation.L$3 = SpillingKt.nullOutSpilledVariable(missing);
               $continuation.label = 7;
               if (stopAndAlert$default(this, var108, null, $continuation, 2, null) == var17) {
                  return var17;
               }

               return Unit.INSTANCE;
            }

            Log.d("BoxService", "[vpn] sing-box uses WIFI state, all permissions granted: " + needed);
         }

         int $i$f$currentCoroutineContext_15_854 = 0;
         if (!JobKt.isActive($continuation.getContext())) {
            Log.w("BoxService", "[vpn §361] start cancelled while blocked — skip setStatus(Started)");
            return Unit.INSTANCE;
         } else if (this.status != VpnStatus.Starting) {
            Log.w("BoxService", "[vpn §387] status=" + this.status.name() + " after start returned — skip setStatus(Started)");
            return Unit.INSTANCE;
         } else {
            setStatus$default(this, VpnStatus.Started, null, false, null, 14, null);
            this.getNotification().cancelAlert();
            var39 = this;

            try {
               BoxService $this$startSingbox_u24lambda_u249_16 = var39;
               int $i$a$_runCatching_BoxService$startSingbox$9_16_878_0 = 0;
               $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(
                  Boxing.boxBoolean(TaildropClip.INSTANCE.onConfig((Context)$this$startSingbox_u24lambda_u249_16.service, config))
               );
            } catch (Throwable var20) {
               $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var20));
            }

            Throwable var99 = KotlinResult.exceptionOrNull($this$startSingbox_u24lambda_u242_2);
            if (var99 != null) {
               Throwable var67 = var99;
               int $i$a$_onFailure_BoxService$startSingbox$10_18_879_0 = 0;
               Log.w("BoxService", "taildrop clip surfaces failed: " + var67.getClass().getSimpleName());
            }

            var39 = this;

            try {
               BoxService $this$startSingbox_u24lambda_u2411_19 = var39;
               int $i$a$_runCatching_BoxService$startSingbox$11_19_887_0 = 0;
               ServiceCommandClient cc_19 = new ServiceCommandClient(commandClientHost);
               CoreSession.INSTANCE.open$app_debug(cc_19);
               current = $this$startSingbox_u24lambda_u2411_19;
               CommandLane.INSTANCE.setWarningSink(laneWarningSink);
               cc_19.syncOpenConnectStatus(ConfigManager.INSTANCE.load());
               $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var19) {
               $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var19));
            }

            Throwable var100 = KotlinResult.exceptionOrNull($this$startSingbox_u24lambda_u242_2);
            if (var100 != null) {
               Throwable var70 = var100;
               int $i$a$_onFailure_BoxService$startSingbox$12_21_895_0 = 0;
               Log.w("BoxService", "ServiceCommandClient start failed: " + var70.getMessage());
            }

            var39 = this;

            try {
               BoxService $this$startSingbox_u24lambda_u2413_22 = var39;
               int $i$a$_runCatching_BoxService$startSingbox$13_22_898_0 = 0;
               $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(ScreenCoreSession.INSTANCE.ensure());
            } catch (Throwable var18) {
               $this$startSingbox_u24lambda_u242_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var18));
            }

            BuildersKt.launch(
               this.serviceScope,
               null,
               null,
               (Function2)(
                  new LxSuspendLambda2(null) {
                     Object L$0;
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              Continuation var10001 = (Continuation)this;
                              this.label = 1;
                              if (DelayKt.delay(3000L, var10001) == var4) {
                                 return var4;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           case 2:
                              String label = (String)this.L$0;
                              ResultKt.throwOnFailure($result);
                              return Unit.INSTANCE;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        if (BoxService.this.status != VpnStatus.Started) {
                           return Unit.INSTANCE;
                        } else if (ConfigManager.INSTANCE.getNotificationText().length() > 0) {
                           return Unit.INSTANCE;
                        } else {
                           ServiceCommandClient var10000 = CoreSession.INSTANCE.getClient();
                           final String label = var10000 != null ? var10000.selectedNodeLabel(ConfigManager.INSTANCE.load()) : null;
                           CharSequence var3 = label;
                           if (var3 == null || var3.length() == 0) {
                              return Unit.INSTANCE;
                           } else {
                              ConfigManager.INSTANCE.setNotificationText(label);
                              CoroutineContext var6 = (CoroutineContext)Dispatchers.getMain();
                              Function2 var7 = (Function2)(
                                 new LxSuspendLambda2(null) {
                                    int label;

                                    public final Object invokeSuspend(Object $result) {
                                       IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       switch (this.label) {
                                          case 0:
                                             ResultKt.throwOnFailure($result);
                                             if (BoxService.this.status == VpnStatus.Started) {
                                                ServiceNotification.show$default(
                                                   BoxService.this.getNotification(), ConfigManager.INSTANCE.getNotificationTitle(), (String)label, false, 4, null
                                                );
                                             }

                                             return Unit.INSTANCE;
                                          default:
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                       return (Continuation<Unit>)(Continuation<?>)this;
                                    }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                       return this.invokeSuspend(Unit.INSTANCE);
                                    }
                                 }
                              );
                              Continuation var10002 = (Continuation)this;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(label);
                              this.label = 2;
                              return BuildersKt.withContext(var6, var7, var10002) == var4 ? var4 : Unit.INSTANCE;
                           }
                        }
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  }
               ));
            CoroutineContext var101 = (CoroutineContext)Dispatchers.getMain();
            Function2 var107 = (Function2)(new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        ServiceNotification var10000 = BoxService.this.getNotification();
                        String var10001 = ConfigManager.INSTANCE.getNotificationTitle();
                        CharSequence var2 = ConfigManager.INSTANCE.getNotificationText();
                        BoxService var3 = BoxService.this;
                        Object var10002;
                        if (var2.length() == 0) {
                           String var6 = var10001;
                           ServiceNotification var5 = var10000;
                           int $i$a$_ifEmpty_BoxService$startSingbox$15$1_1_925_0 = 0;
                           String var7 = L10n.INSTANCE.str((Context)var3.service, string.status_connected);
                           var10000 = var5;
                           var10001 = var6;
                           var10002 = var7;
                        } else {
                           var10002 = var2;
                        }

                        ServiceNotification.show$default(var10000, var10001, (String)var10002, false, 4, null);
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable(config);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(cs);
            $continuation.label = 8;
            return BuildersKt.withContext(var101, var107, $continuation) == var17 ? var17 : Unit.INSTANCE;
         }
      }
   }

   private final void startCommandServer() {
      BoxService cs = this;

      try {
         BoxService $this$startCommandServer_u24lambda_u240_1 = cs;
         int $i$a$_runCatching_BoxService$startCommandServer$1_1_941_0 = 0;
         ProbeSession.INSTANCE.stop();
         $this$startCommandServer_u24lambda_u240_1 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var4) {
         Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
      }

      CommandServer csx = new CommandServer(this, this.platformInterface);
      csx.start();
      this.commandServer.set(csx);
   }

   private final void doStop() {
      Log.d("BoxService", "[vpn] doStop ENTER status=" + this.status.name() + " receiverRegistered=" + this.receiverRegistered);
      if (this.status != VpnStatus.Stopped && this.status != VpnStatus.Stopping) {
         setStatus$default(this, VpnStatus.Stopping, null, false, null, 14, null);
         if (this.receiverRegistered) {
            Log.d("BoxService", "[vpn] unregisterReceiver from doStop");
            BoxService trace = this;

            try {
               BoxService $this$doStop_u24lambda_u240_1 = trace;
               int $i$a$_runCatching_BoxService$doStop$1_1_957_0 = 0;
               $this$doStop_u24lambda_u240_1.service.unregisterReceiver($this$doStop_u24lambda_u240_1.receiver);
               $this$doStop_u24lambda_u240_1 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var4) {
               Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
            }

            this.setReceiverRegistered(false);
         }

         this.getNotification().stop();
         final StopTrace trace = this.newStopTrace("doStop");
         BuildersKt.launch(
            this.forceStopScope,
            null,
            null,
            (Function2)(
               new LxSuspendLambda2(null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2;
                     label34: {
                        label33: {
                           var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 StopTrace.mark$default(trace, BoxService.this.stopSnapshot(), false, 2, null);
                                 StopTrace var10000 = trace;
                                 Function0 var10003 = () -> invokeSuspend$lambda$0(BoxService.this);
                                 Continuation var10004 = (Continuation)this;
                                 this.label = 1;
                                 if (var10000.step("closeFileDescriptor", 3000L, var10003, var10004) == var2) {
                                    return var2;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 break;
                              case 2:
                                 ResultKt.throwOnFailure($result);
                                 break label33;
                              case 3:
                                 ResultKt.throwOnFailure($result);
                                 break label34;
                              case 4:
                                 ResultKt.throwOnFailure($result);
                                 return Unit.INSTANCE;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           StopTrace var3 = trace;
                           Function0 var6 = () -> invokeSuspend$lambda$1();
                           Continuation var8 = (Continuation)this;
                           this.label = 2;
                           if (var3.step("DefaultNetworkMonitor.stop", 3000L, var6, var8) == var2) {
                              return var2;
                           }
                        }

                        StopTrace var4 = trace;
                        Function0 var7 = () -> invokeSuspend$lambda$2(BoxService.this, trace);
                        Continuation var9 = (Continuation)this;
                        this.label = 3;
                        if (var4.step("closeCommandServer", 20000L, var7, var9) == var2) {
                           return var2;
                        }
                     }

                     CoroutineContext var5x = (CoroutineContext)Dispatchers.getMain();
                     Function2 var10001 = (Function2)(
                        new LxSuspendLambda2(null) {
                           int label;

                           public final Object invokeSuspend(Object $result) {
                              IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    if (!BoxService.this.destroyed && BoxService.this.status == VpnStatus.Stopping) {
                                       StopTrace.mark$default(
                                          trace, "cleanup done → stopSelf(" + BoxService.this.ledger.stopToken() + ") + setStatus(Stopped)", false, 2, null
                                       );
                                       BoxService.this.service.stopSelf(BoxService.this.ledger.stopToken());
                                       BoxService.setStatus$default(BoxService.this, VpnStatus.Stopped, null, false, null, 14, null);
                                       return Unit.INSTANCE;
                                    }

                                    StopTrace.mark$default(
                                       trace,
                                       "finish skipped: destroyed=" + BoxService.this.destroyed + " status=" + BoxService.this.status.name(),
                                       false,
                                       2,
                                       null
                                    );
                                    return Unit.INSTANCE;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }

                           public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                              return (Continuation<Unit>)(Continuation<?>)this;
                           }

                           public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                              return this.invokeSuspend(Unit.INSTANCE);
                           }
                        }
                     );
                     Continuation var10002 = (Continuation)this;
                     this.label = 4;
                     return BuildersKt.withContext(var5x, var10001, var10002) == var2 ? var2 : Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation<Unit>)(Continuation<?>)this;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return this.invokeSuspend(Unit.INSTANCE);
                  }

                  private static final Unit invokeSuspend$lambda$0(BoxService this$0) {
                     this$0.closeFileDescriptor("doStop");
                     return Unit.INSTANCE;
                  }

                  private static final Unit invokeSuspend$lambda$1() {
                     BuildersKt.runBlocking$default(null, (Function2)(new LxSuspendLambda2(null) {
                        int label;

                        public final Object invokeSuspend(Object $result) {
                           Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 DefaultNetworkMonitor var10000 = DefaultNetworkMonitor.INSTANCE;
                                 Continuation var10001 = (Continuation)this;
                                 this.label = 1;
                                 if (var10000.stop(var10001) == var2) {
                                    return var2;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           return Unit.INSTANCE;
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                           return (Continuation<Unit>)(Continuation<?>)this;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                           return this.invokeSuspend(Unit.INSTANCE);
                        }
                     }), 1, null);
                     return Unit.INSTANCE;
                  }

                  private static final Unit invokeSuspend$lambda$2(BoxService this$0, StopTrace $trace) {
                     this$0.closeCommandServerAtomic("doStop", $trace);
                     return Unit.INSTANCE;
                  }
               }
            ));
      } else {
         Log.w("BoxService", "[vpn] doStop GUARD — already " + this.status.name() + ", return without action");
      }
   }

   private final StopTrace newStopTrace(String path) {
      File var10003 = this.service.getFilesDir();
      Intrinsics.checkNotNullExpressionValue(var10003, "getFilesDir(...)");
      return new StopTrace(path, var10003, (p0, p1) -> BoxService.newStopTrace$lambda$0(this, p0, p1));
   }

   private final String stopSnapshot() {
      long now = SystemClock.elapsedRealtime();
      int wg = 0;
      wg = -1;
      int total = 0;
      total = -1;
      BoxService idle = this;

      try {
         BoxService $this$stopSnapshot_u24lambda_u240_1 = idle;
         int $i$a$_runCatching_BoxService$stopSnapshot$1_1_1016_0 = 0;
         JSONArray eps_1 = new JSONObject(ConfigManager.INSTANCE.load()).optJSONArray("endpoints");
         total = eps_1 != null ? eps_1.length() : 0;
         Iterable $this$count_2 = (Iterable)RangesKt.until(0, total);
         int $i$f$count_2_1020 = 0;
         int var29;
         if ($this$count_2 instanceof Collection && ((Collection)$this$count_2).isEmpty()) {
            var29 = 0;
         } else {
            int count_2 = 0;
            Iterator var12 = $this$count_2.iterator();

            while (var12.hasNext()) {
               int element_2 = ((IntIterator)var12).nextInt();
               int $i$a$_count_BoxService$stopSnapshot$1$1_3_1528_1 = 0;
               Intrinsics.checkNotNull(eps_1);
               JSONObject var10000 = eps_1.optJSONObject(element_2);
               if (Intrinsics.areEqual(var10000 != null ? var10000.optString("type") : null, "wireguard")) {
                  if (++count_2 < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            var29 = count_2;
         }

         wg = var29;
         $this$stopSnapshot_u24lambda_u240_1 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var17) {
         Object var6 = KotlinResult.ok(ResultKt.createFailure(var17));
      }

      String var30;
      if (VERSION.SDK_INT >= 23) {
         BoxService var23 = this;

         Object $this$stopSnapshot_u24lambda_u241_4;
         try {
            $this$stopSnapshot_u24lambda_u241_4 = var23;
            int $i$a$_runCatching_BoxService$stopSnapshot$idle$1_4_1023_0 = 0;
            $this$stopSnapshot_u24lambda_u241_4 = (BoxService)KotlinResult.ok(
               String.valueOf(BoxApplication.Companion.getPowerManager().isDeviceIdleMode())
            );
         } catch (Throwable var16) {
            $this$stopSnapshot_u24lambda_u241_4 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var16));
         }

         String var27 = "?";
         var30 = (String)(KotlinResult.isFailure($this$stopSnapshot_u24lambda_u241_4) ? var27 : $this$stopSnapshot_u24lambda_u241_4);
      } else {
         var30 = "n/a";
      }

      String idlex = var30;
      return "snapshot status="
         + this.status.name()
         + " wg_endpoints="
         + wg
         + " endpoints="
         + total
         + " since: pause="
         + stopSnapshot$ago(now, this.lastPauseAt)
         + " wake="
         + stopSnapshot$ago(now, this.lastWakeAt)
         + " reset_network="
         + stopSnapshot$ago(now, this.lastResetNetworkAt)
         + " reload="
         + stopSnapshot$ago(now, this.lastReloadAt)
         + " device_idle="
         + idlex;
   }

   private final void doForceStop() {
      Log.w("BoxService", "[vpn] doForceStop ENTER status=" + this.status.name() + " receiverRegistered=" + this.receiverRegistered);
      if (this.status == VpnStatus.Stopped) {
         Log.d("BoxService", "[vpn] doForceStop — already Stopped, no-op");
      } else {
         if (this.receiverRegistered) {
            BoxService trace = this;

            try {
               BoxService $this$doForceStop_u24lambda_u240_1 = trace;
               int $i$a$_runCatching_BoxService$doForceStop$1_1_1062_0 = 0;
               $this$doForceStop_u24lambda_u240_1.service.unregisterReceiver($this$doForceStop_u24lambda_u240_1.receiver);
               $this$doForceStop_u24lambda_u240_1 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var4) {
               Object gen = KotlinResult.ok(ResultKt.createFailure(var4));
            }

            this.setReceiverRegistered(false);
         }

         this.getNotification().stop();
         setStatus$default(this, VpnStatus.Stopped, null, false, null, 14, null);
         Log.w("BoxService", "[vpn] doForceStop — UI/notification stopped, teardown+stopSelf on forceStopScope");
         final StopTrace trace = this.newStopTrace("doForceStop");
         final int gen = this.ledger.getGeneration();
         this.forceTeardown = BuildersKt.launch(
            this.forceStopScope, null, null, (Function2)(new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2;
                  label34: {
                     label33: {
                        var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              StopTrace.mark$default(trace, BoxService.this.stopSnapshot(), false, 2, null);
                              StopTrace var10000 = trace;
                              Function0 var10003 = () -> invokeSuspend$lambda$0(BoxService.this);
                              Continuation var10004 = (Continuation)this;
                              this.label = 1;
                              if (var10000.step("closeFileDescriptor", 2000L, var10003, var10004) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           case 2:
                              ResultKt.throwOnFailure($result);
                              break label33;
                           case 3:
                              ResultKt.throwOnFailure($result);
                              break label34;
                           case 4:
                              ResultKt.throwOnFailure($result);
                              return Unit.INSTANCE;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        StopTrace var3 = trace;
                        Function0 var6 = () -> invokeSuspend$lambda$1();
                        Continuation var8x = (Continuation)this;
                        this.label = 2;
                        if (var3.step("DefaultNetworkMonitor.stop", 2000L, var6, var8x) == var2) {
                           return var2;
                        }
                     }

                     StopTrace var4 = trace;
                     Function0 var7 = () -> invokeSuspend$lambda$2(BoxService.this, trace);
                     Continuation var9 = (Continuation)this;
                     this.label = 3;
                     if (var4.step("closeCommandServer", 2000L, var7, var9) == var2) {
                        return var2;
                     }
                  }

                  CoroutineContext var5x = (CoroutineContext)Dispatchers.getMain();
                  Function2 var10001 = (Function2)(new LxSuspendLambda2(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              if (BoxService.this.destroyed) {
                                 StopTrace.mark$default(trace, "finish skipped: destroyed", false, 2, null);
                                 return Unit.INSTANCE;
                              } else {
                                 if (!BoxService.this.ledger.owns(gen)) {
                                    StopTrace.mark$default(trace, "teardown done — a newer start owns the service, not stopping", false, 2, null);
                                    return Unit.INSTANCE;
                                 }

                                 StopTrace.mark$default(trace, "teardown done → stopSelf(" + BoxService.this.ledger.stopToken() + ")", false, 2, null);
                                 BoxService.this.service.stopSelf(BoxService.this.ledger.stopToken());
                                 return Unit.INSTANCE;
                              }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  });
                  Continuation var10002 = (Continuation)this;
                  this.label = 4;
                  return BuildersKt.withContext(var5x, var10001, var10002) == var2 ? var2 : Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }

               private static final Unit invokeSuspend$lambda$0(BoxService this$0) {
                  this$0.closeFileDescriptor("doForceStop");
                  return Unit.INSTANCE;
               }

               private static final Unit invokeSuspend$lambda$1() {
                  BuildersKt.runBlocking$default(null, (Function2)(new LxSuspendLambda2(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              DefaultNetworkMonitor var10000 = DefaultNetworkMonitor.INSTANCE;
                              Continuation var10001 = (Continuation)this;
                              this.label = 1;
                              if (var10000.stop(var10001) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  }), 1, null);
                  return Unit.INSTANCE;
               }

               private static final Unit invokeSuspend$lambda$2(BoxService this$0, StopTrace $trace) {
                  this$0.closeCommandServerAtomic("doForceStop", $trace);
                  return Unit.INSTANCE;
               }
            }));
      }
   }

   private final Object stopAndAlert(final String message, final String coreError, Continuation<? super Unit> $completion) {
      LxContinuationImpl $continuation;
      label27: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return BoxService.this.stopAndAlert(null, null, (Continuation<? super Unit>)this);
            }
         };
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Log.e("BoxService", "stopAndAlert: " + message);
            this.closeFileDescriptor("stopAndAlert");
            DefaultNetworkMonitor var10000 = DefaultNetworkMonitor.INSTANCE;
            $continuation.L$0 = message;
            $continuation.L$1 = coreError;
            $continuation.label = 1;
            if (var10000.stop($continuation) == var6) {
               return var6;
            }
            break;
         case 1:
            coreError = (String)$continuation.L$1;
            message = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         case 2:
            coreError = (String)$continuation.L$1;
            message = (String)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      closeCommandServerAtomic$default(this, "stopAndAlert: " + message, null, 2, null);
      CoroutineContext var9 = (CoroutineContext)Dispatchers.getMain();
      Function2 var10001 = (Function2)(new LxSuspendLambda2(null) {
         int label;
         // $VF: synthetic field
         private Object L$0;

         public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$withContext = (CoroutineScope)this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  if (!StringsKt.startsWith(message, "alert:", false)) {
                     BoxService.this.getNotification().showAlert(L10n.INSTANCE.str((Context)BoxService.this.service, string.notification_error_title), message);
                  }

                  if (BoxService.this.receiverRegistered) {
                     BoxService var4 = BoxService.this;

                     try {
                        int $i$a$_runCatching_BoxService$stopAndAlert$2$1_1_1131_0 = 0;
                        var4.service.unregisterReceiver(var4.receiver);
                        Object var8 = KotlinResult.ok(Unit.INSTANCE);
                     } catch (Throwable var7) {
                        Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
                     }

                     BoxService.this.setReceiverRegistered(false);
                  }

                  BoxService.this.getNotification().stop();
                  BoxService.this.service.stopSelf(BoxService.this.ledger.stopToken());
                  BoxService.setStatus$default(BoxService.this, VpnStatus.Stopped, message, false, coreError, 4, null);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
            this.L$0 = value;
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            this.L$0 = p1;
                  return this.invokeSuspend(Unit.INSTANCE);
         }
      });
      $continuation.L$0 = SpillingKt.nullOutSpilledVariable(message);
      $continuation.L$1 = SpillingKt.nullOutSpilledVariable(coreError);
      $continuation.label = 2;
      return BuildersKt.withContext(var9, var10001, $continuation) == var6 ? var6 : Unit.INSTANCE;
   }

   // $VF: synthetic method
   static Object stopAndAlert$default(BoxService var0, String var1, String var2, Continuation var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      return var0.stopAndAlert(var1, var2, var3);
   }

   private final void setStatus(VpnStatus newStatus, String error, boolean revoked, String coreError) {
      if (this.status == newStatus && error == null) {
         Log.d("BoxService", "[vpn] setStatus(" + newStatus.name() + ") — same status, dedup (no broadcast)");
      } else {
         Log.d("BoxService", "[vpn] setStatus(" + newStatus.name() + ")" + (error != null ? " error=" + error : "") + " — sendBroadcast");
         this.status = newStatus;
         BoxVpnService.Companion.setCurrentStatus$app_debug(newStatus, revoked);
         Context appCtx = this.service.getApplicationContext();
         switch (newStatus) {
            case Started:
               BootReceiver.Companion var24 = BootReceiver.Companion;
               Intrinsics.checkNotNull(appCtx);
               var24.resetStickyRestarts(appCtx);
               BootReceiver.Companion.setVpnDesired(appCtx, true);
               if (this.watchdogJob != null) {
                  DefaultImpls.cancel(this.watchdogJob, null);
               }

               this.watchdogJob = VpnWatchdog.INSTANCE.startTicker(appCtx, this.serviceScope, () -> BoxService.setStatus$lambda$0(this), () -> BoxService.setStatus$lambda$1(this));
            case Stopping:
            default:
               break;
            case Stopped:
               BgLifecycle.INSTANCE.startSettled();
               BootReceiver.Companion var10000 = BootReceiver.Companion;
               Intrinsics.checkNotNull(appCtx);
               var10000.setVpnDesired(appCtx, false);
               if (this.watchdogJob != null) {
                  DefaultImpls.cancel(this.watchdogJob, null);
               }

               this.watchdogJob = null;
               VpnWatchdog.INSTANCE.disarm(appCtx);
         }

         if (newStatus == VpnStatus.Stopped) {
            BoxVpnService.Companion.completeStopIfWaiting$app_debug();
         }

         Service var25 = this.service;
         Intent var6 = new Intent("com.leadaxe.lxbox.BROADCAST_STATUS");
         Service var10 = var25;
         int $i$a$_apply_BoxService$setStatus$3_1_1199_0 = 0;
         var6.setPackage(this.service.getPackageName());
         var6.putExtra("status", newStatus.name());
         if (error != null) {
            var6.putExtra("error", error);
         }

         if (revoked) {
            var6.putExtra("revoked", true);
         }

         CharSequence var9 = coreError;
         if (var9 != null && var9.length() != 0) {
            var6.putExtra("core_error", coreError);
         }

         BgEvents.INSTANCE.putWire(var6, TunnelState.INSTANCE.wire());
         var10.sendBroadcast(var6);
         BoxService var13 = this;

         Object $this$setStatus_u24lambda_u243_2;
         try {
            $this$setStatus_u24lambda_u243_2 = var13;
            $i$a$_apply_BoxService$setStatus$3_1_1199_0 = 0;
            LxBoxTileService.Companion var26 = LxBoxTileService.Companion;
            Context var10001 = $this$setStatus_u24lambda_u243_2.service.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
            var26.refreshTile(var10001);
            $this$setStatus_u24lambda_u243_2 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var12) {
            $this$setStatus_u24lambda_u243_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var12));
         }

         Throwable var27 = KotlinResult.exceptionOrNull($this$setStatus_u24lambda_u243_2);
         if (var27 != null) {
            $this$setStatus_u24lambda_u243_2 = var27;
            int $i$a$_onFailure_BoxService$setStatus$5_4_1214_0 = 0;
            Log.w("BoxService", "refreshTile failed: " + ((Throwable)$this$setStatus_u24lambda_u243_2).getMessage());
         }

         BoxService var14 = this;

         try {
            $this$setStatus_u24lambda_u243_2 = var14;
            $i$a$_apply_BoxService$setStatus$3_1_1199_0 = 0;
            QuickShortcuts var28 = QuickShortcuts.INSTANCE;
            Context var30 = $this$setStatus_u24lambda_u243_2.service.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(var30, "getApplicationContext(...)");
            var28.refresh(var30);
            $this$setStatus_u24lambda_u243_2 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var11) {
            $this$setStatus_u24lambda_u243_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var11));
         }

         Throwable var29 = KotlinResult.exceptionOrNull($this$setStatus_u24lambda_u243_2);
         if (var29 != null) {
            $this$setStatus_u24lambda_u243_2 = var29;
            int $i$a$_onFailure_BoxService$setStatus$7_7_1216_0 = 0;
            Log.w("BoxService", "QuickShortcuts.refresh failed: " + ((Throwable)$this$setStatus_u24lambda_u243_2).getMessage());
         }
      }
   }

   // $VF: synthetic method
   static void setStatus$default(BoxService var0, VpnStatus var1, String var2, boolean var3, String var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = false;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      var0.setStatus(var1, var2, var3, var4);
   }

   @RequiresApi(23)
   private final void onIdleModeChanged() {
      if (this.commandServer.get() != null) {
         if (BoxApplication.Companion.getPowerManager().isDeviceIdleMode()) {
            this.lastPauseAt = SystemClock.elapsedRealtime();
            powerLane.post("pause(idle)", () -> BoxService.onIdleModeChanged$lambda$0(this));
         } else {
            this.lastWakeAt = SystemClock.elapsedRealtime();
            powerLane.post("wake(idle)", () -> BoxService.onIdleModeChanged$lambda$1(this));
         }
      }
   }

   public void serviceReload() {
      this.lastReloadAt = SystemClock.elapsedRealtime();
      BoxService var1 = this;

      final Object $this$serviceReload_u24lambda_u240_1;
      try {
         $this$serviceReload_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_BoxService$serviceReload$1_1_1246_0 = 0;
         CommandServer var10000 = $this$serviceReload_u24lambda_u240_1.commandServer.get();
         if (var10000 == null) {
            int $i$a$_run_BoxService$serviceReload$1$cs$1_2_1247_1 = 0;
            Log.w("BoxService", "serviceReload: commandServer == null, treating as fresh start");
            $this$serviceReload_u24lambda_u240_1.getNotification().stop();
            setStatus$default((BoxService)$this$serviceReload_u24lambda_u240_1, VpnStatus.Starting, null, false, null, 14, null);
            BuildersKt.launch(
               $this$serviceReload_u24lambda_u240_1.serviceScope,
               null,
               null,
               (Function2)(new LxSuspendLambda2(null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2x = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           BoxService var10000x = (BoxService)$this$serviceReload_u24lambda_u240_1;
                           Continuation var10001 = (Continuation)this;
                           this.label = 1;
                           if (var10000x.startSingbox(var10001) == var2x) {
                              return var2x;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation<Unit>)(Continuation<?>)this;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return this.invokeSuspend(Unit.INSTANCE);
                  }
               }));
         } else {
            CommandServer cs_1 = var10000;
            String config_1 = ConfigManager.INSTANCE.load();
            if (!StringsKt.isBlank(config_1) && !Intrinsics.areEqual(config_1, "{}")) {
               BoxService var8 = (BoxService)$this$serviceReload_u24lambda_u240_1;

               Unit it_4;
               try {
                  int $i$a$_runCatching_BoxService$serviceReload$1$1_3_1259_1 = 0;
                  cs_1.startOrReloadService(config_1, var8.buildOverrideOptions(config_1));
                  it_4 = (Unit)KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var16) {
                  it_4 = (Unit)KotlinResult.ok(ResultKt.createFailure(var16));
               }

               if (KotlinResult.isSuccess(it_4)) {
                  it_4 = it_4;
                  int $i$a$_onSuccess_BoxService$serviceReload$1$2_4_1260_1 = 0;

                  try {
                     int $i$a$_runCatching_BoxService$serviceReload$1$2$1_5_1263_4 = 0;
                     ServiceCommandClient var35 = CoreSession.INSTANCE.getClient();
                     Unit var36;
                     if (var35 != null) {
                        var35.syncOpenConnectStatus(config_1);
                        var36 = Unit.INSTANCE;
                     } else {
                        var36 = null;
                     }

                     Object var28 = KotlinResult.ok(var36);
                  } catch (Throwable var15) {
                     Object var10 = KotlinResult.ok(ResultKt.createFailure(var15));
                  }

                  final BoxService var9 = (BoxService)$this$serviceReload_u24lambda_u240_1;

                  Object var29;
                  try {
                     int $i$a$_runCatching_BoxService$serviceReload$1$2$2_6_1266_4 = 0;
                     if (TaildropClip.INSTANCE.onConfig((Context)var9.service, config_1) && var9.status == VpnStatus.Started) {
                        BuildersKt.launch(
                           var9.serviceScope,
                           (CoroutineContext)Dispatchers.getMain(),
                           null,
                           (Function2)(new LxSuspendLambda2(null) {
                              int label;

                              public final Object invokeSuspend(Object $result) {
                                 IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);
                                       if (var9.status == VpnStatus.Started) {
                                          ServiceNotification var10000 = var9.getNotification();
                                          String var10001 = ConfigManager.INSTANCE.getNotificationTitle();
                                          CharSequence var2 = ConfigManager.INSTANCE.getNotificationText();
                                          BoxService var3 = var9;
                                          Object var10002;
                                          if (var2.length() == 0) {
                                             String var6 = var10001;
                                             ServiceNotification var5 = var10000;
                                             int $i$a$_ifEmpty_BoxService$serviceReload$1$2$2$1$1_1_1272_0 = 0;
                                             String var7 = L10n.INSTANCE.str((Context)var3.service, string.status_connected);
                                             var10000 = var5;
                                             var10001 = var6;
                                             var10002 = var7;
                                          } else {
                                             var10002 = var2;
                                          }

                                          ServiceNotification.show$default(var10000, var10001, (String)var10002, false, 4, null);
                                       }

                                       return Unit.INSTANCE;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }
                              }

                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 return (Continuation<Unit>)(Continuation<?>)this;
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                 return this.invokeSuspend(Unit.INSTANCE);
                              }
                           }));
                     }

                     var29 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var14) {
                     var29 = KotlinResult.ok(ResultKt.createFailure(var14));
                  }

                  Throwable var37 = KotlinResult.exceptionOrNull(var29);
                  if (var37 != null) {
                     var29 = var37;
                     int $i$a$_onFailure_BoxService$serviceReload$1$2$3_7_1279_4 = 0;
                     Log.w("BoxService", "taildrop clip surfaces failed: " + var29.getClass().getSimpleName());
                  }
               }

               Throwable var38 = KotlinResult.exceptionOrNull(it_4);
               if (var38 != null) {
                  it_4 = (Unit)var38;
                  Throwable it_8 = (Throwable)it_4;
                  int $i$a$_onFailure_BoxService$serviceReload$1$3_8_1281_1 = 0;
                  Log.e("BoxService", "serviceReload failed", (Throwable)it_4);

                  try {
                     int $i$a$_runCatching_BoxService$serviceReload$1$3$1_9_1283_9 = 0;
                     cs_1.setError("android: reload: " + it_8.getMessage());
                     Object var33 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var13) {
                     Object var32 = KotlinResult.ok(ResultKt.createFailure(var13));
                  }
               }
            } else {
               Log.e("BoxService", "serviceReload: empty config");
            }
         }

         $this$serviceReload_u24lambda_u240_1 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var17) {
         $this$serviceReload_u24lambda_u240_1 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var17));
      }

      Throwable var39 = KotlinResult.exceptionOrNull($this$serviceReload_u24lambda_u240_1);
      if (var39 != null) {
         $this$serviceReload_u24lambda_u240_1 = var39;
         int $i$a$_onFailure_BoxService$serviceReload$2_11_1285_0 = 0;
         Log.e("BoxService", "serviceReload: unexpected error (swallowed)", (Throwable)$this$serviceReload_u24lambda_u240_1);
      }
   }

   public void serviceStop() {
      this.doStop();
   }

   private final OverrideOptions buildOverrideOptions(String config) {
      OverrideOptions options = new OverrideOptions();
      options.setAutoRedirect(BootReceiver.Companion.isAutoRedirect((Context)this.service));
      BoxService var4 = this;

      Object $this$buildOverrideOptions_u24lambda_u240_1;
      try {
         $this$buildOverrideOptions_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_BoxService$buildOverrideOptions$isAllowMode$1_1_1315_0 = 0;
         JSONArray var10000 = new JSONObject(config).optJSONArray("inbounds");
         boolean var16;
         if (var10000 == null) {
            var16 = false;
         } else {
            JSONArray inbounds_1 = var10000;
            int i_1 = 0;
            int var9 = inbounds_1.length();

            while (true) {
               if (i_1 >= var9) {
                  var16 = false;
                  break;
               }

               JSONObject var15 = inbounds_1.optJSONObject(i_1);
               if (var15 != null) {
                  JSONObject inb_1 = var15;
                  if (Intrinsics.areEqual(inb_1.optString("type"), "tun")) {
                     var16 = inb_1.has("include_package");
                     break;
                  }
               }

               i_1++;
            }
         }

         $this$buildOverrideOptions_u24lambda_u240_1 = (BoxService)KotlinResult.ok(var16);
      } catch (Throwable var11) {
         $this$buildOverrideOptions_u24lambda_u240_1 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var11));
      }

      Boolean var14 = false;
      boolean isAllowMode = (Boolean)(KotlinResult.isFailure($this$buildOverrideOptions_u24lambda_u240_1) ? var14 : $this$buildOverrideOptions_u24lambda_u240_1);
      if (isAllowMode) {
         String var10002 = this.service.getPackageName();
         Intrinsics.checkNotNullExpressionValue(var10002, "getPackageName(...)");
         options.setIncludePackage(this.singleStringIterator(var10002));
         Log.d("BoxService", "[vpn] override: +self (" + this.service.getPackageName() + ") — allow-mode");
      }

      return options;
   }

   private final StringIterator singleStringIterator(final String value) {
      return new StringIterator() {
         private boolean consumed;

         public int len() {
            return 1;
         }

         public boolean hasNext() {
            return !this.consumed;
         }

         public String next() {
            if (this.consumed) {
               return "";
            } else {
               this.consumed = true;
               return value;
            }
         }
      };
   }

   @NotNull
   public SystemProxyStatus getSystemProxyStatus() {
      BoxService var1 = this;

      Object $this$getSystemProxyStatus_u24lambda_u240_1;
      try {
         $this$getSystemProxyStatus_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_BoxService$getSystemProxyStatus$1_1_1357_0 = 0;
         SystemProxyStatus var4 = new SystemProxyStatus();
         int $i$a$_apply_BoxService$getSystemProxyStatus$1$1_2_1358_1 = 0;
         if ($this$getSystemProxyStatus_u24lambda_u240_1.service instanceof BoxVpnService) {
            var4.setAvailable(((BoxVpnService)$this$getSystemProxyStatus_u24lambda_u240_1.service).systemProxyAvailable);
            var4.setEnabled(((BoxVpnService)$this$getSystemProxyStatus_u24lambda_u240_1.service).systemProxyEnabled);
         }

         $this$getSystemProxyStatus_u24lambda_u240_1 = (BoxService)KotlinResult.ok(var4);
      } catch (Throwable var7) {
         $this$getSystemProxyStatus_u24lambda_u240_1 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var7));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull($this$getSystemProxyStatus_u24lambda_u240_1);
      if (var10000 == null) {
         var10000 = (Throwable)$this$getSystemProxyStatus_u24lambda_u240_1;
      } else {
         $this$getSystemProxyStatus_u24lambda_u240_1 = var10000;
         int $i$a$_getOrElse_BoxService$getSystemProxyStatus$2_3_1364_0 = 0;
         Log.e("BoxService", "getSystemProxyStatus failed (fail-safe empty)", (Throwable)$this$getSystemProxyStatus_u24lambda_u240_1);
         var10000 = new SystemProxyStatus();
      }

      return (SystemProxyStatus)var10000;
   }

   public void setSystemProxyEnabled(boolean isEnabled) {
      this.serviceReload();
   }

   public int connectSSHAgent() {
      throw new UnsupportedOperationException("SSH agent not supported on Android");
   }

   public void triggerNativeCrash() {
   }

   public void writeDebugMessage(@NotNull String message) {
      Intrinsics.checkNotNullParameter(message, "message");
      if (BgEventPipe.INSTANCE.getLogActive()) {
         String plain = this.ansiEscapeRe.replace(message, "");
         if (coreLogsVerbose || !this.traceDebugRe.containsMatchIn(plain)) {
            BgEventPipe.INSTANCE.logLine(plain);
         }
      }
   }

   private final void appLogLine(String text) {
      BgEventPipe.INSTANCE.logLine(text);
   }

   public final void sendNotification(@NotNull Notification notification) {
      Intrinsics.checkNotNullParameter(notification, "notification");
      Context context = this.service.getApplicationContext();
      if (Taildrop.INSTANCE.isCoreNotification(notification.getIdentifier())) {
         Intrinsics.checkNotNull(context);
         this.sendTaildropNotification(context, notification);
      } else {
         L10n var10000 = (L10n)context.getSystemService("notification");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
         NotificationManager nm = (NotificationManager)var10000;
         CharSequence channelName = notification.getIdentifier();
         if (StringsKt.isBlank(channelName)) {
            int $i$a$_ifBlank_BoxService$sendNotification$channelId$1_1_1425_0 = 0;
            var10000 = "lxbox-core";
         } else {
            var10000 = (L10n)channelName;
         }

         String channelId = (String)var10000;
         CharSequence var17 = notification.getTypeName();
         if (StringsKt.isBlank(var17)) {
            int $i$a$_ifBlank_BoxService$sendNotification$channelName$1_2_1426_0 = 0;
            var10000 = L10n.INSTANCE;
            Intrinsics.checkNotNull(context);
            var10000 = var10000.str(context, string.core_channel_fallback_name);
         } else {
            var10000 = (L10n)var17;
         }

         String channelNamex = (String)var10000;
         if (VERSION.SDK_INT >= 26) {
            NotificationChannel channel = new NotificationChannel(channelId, channelNamex, 4);
            nm.createNotificationChannel(channel);
         }

         String var31 = notification.getOpenURL();
         Intrinsics.checkNotNullExpressionValue(var31, "getOpenURL(...)");
         PendingIntent var32;
         if (!StringsKt.isBlank(var31)) {
            BoxService var20 = this;

            Object $this$sendNotification_u24lambda_u242_3;
            try {
               $this$sendNotification_u24lambda_u242_3 = var20;
               int $i$a$_runCatching_BoxService$sendNotification$pendingIntent$1_3_1440_0 = 0;
               Intent var10 = new Intent("android.intent.action.VIEW", Uri.parse(notification.getOpenURL()));
               int $i$a$_apply_BoxService$sendNotification$pendingIntent$1$intent$1_4_1441_3 = 0;
               var10.addFlags(268435456);
               $this$sendNotification_u24lambda_u242_3 = (BoxService)KotlinResult.ok(
                  PendingIntent.getActivity(context, notification.getTypeID(), var10, 201326592)
               );
            } catch (Throwable var15) {
               $this$sendNotification_u24lambda_u242_3 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var15));
            }

            var32 = (PendingIntent)(KotlinResult.isFailure($this$sendNotification_u24lambda_u242_3) ? null : $this$sendNotification_u24lambda_u242_3);
         } else {
            var32 = null;
         }

         PendingIntent pendingIntent = var32;
         Builder var33 = new Builder(context, channelId)
            .setSmallIcon(17301551)
            .setContentTitle(notification.getTitle())
            .setContentText(notification.getBody())
            .setPriority(1)
            .setAutoCancel(true);
         Intrinsics.checkNotNullExpressionValue(var33, "setAutoCancel(...)");
         Builder builder = var33;
         String var34 = notification.getSubtitle();
         Intrinsics.checkNotNullExpressionValue(var34, "getSubtitle(...)");
         if (!StringsKt.isBlank(var34)) {
            builder.setSubText(notification.getSubtitle());
         }

         if (pendingIntent != null) {
            builder.setContentIntent(pendingIntent);
         }

         BoxService var23 = this;

         Object $this$sendNotification_u24lambda_u243_5;
         try {
            $this$sendNotification_u24lambda_u243_5 = var23;
            int $i$a$_runCatching_BoxService$sendNotification$1_5_1466_0 = 0;
            nm.notify(notification.getTypeID(), builder.build());
            $this$sendNotification_u24lambda_u243_5 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var14) {
            $this$sendNotification_u24lambda_u243_5 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var14));
         }

         Throwable var35 = KotlinResult.exceptionOrNull($this$sendNotification_u24lambda_u243_5);
         if (var35 != null) {
            $this$sendNotification_u24lambda_u243_5 = var35;
            int $i$a$_onFailure_BoxService$sendNotification$2_7_1468_0 = 0;
            Log.e("BoxService", "sendNotification.notify failed", (Throwable)$this$sendNotification_u24lambda_u243_5);
         }

         Log.d("BoxService", "Notification: " + notification.getTitle() + " → " + notification.getOpenURL());
         CommandServer var36 = this.commandServer.get();
         if (var36 != null) {
            var36.writeMessage(0, "platform notification: " + notification.getTitle() + " (" + notification.getOpenURL() + ")");
         }
      }
   }

   public final void cancelNotification(@NotNull String identifier, int typeID) {
      Intrinsics.checkNotNullParameter(identifier, "identifier");
      Context context = this.service.getApplicationContext();
      Object var10000 = context.getSystemService("notification");
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
      NotificationManager nm = (NotificationManager)var10000;
      if (Taildrop.INSTANCE.isCoreNotification(identifier)) {
         BoxService var11 = this;

         try {
            BoxService $this$cancelNotification_u24lambda_u240_1 = var11;
            int $i$a$_runCatching_BoxService$cancelNotification$1_1_1489_0 = 0;
            nm.cancel(Taildrop.INSTANCE.coreNotificationId(identifier));
            $this$cancelNotification_u24lambda_u240_1 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var9) {
            Object var14 = KotlinResult.ok(ResultKt.createFailure(var9));
         }
      } else {
         BoxService var5 = this;

         Object $this$cancelNotification_u24lambda_u241_2;
         try {
            $this$cancelNotification_u24lambda_u241_2 = var5;
            int $i$a$_runCatching_BoxService$cancelNotification$2_2_1492_0 = 0;
            nm.cancel(typeID);
            $this$cancelNotification_u24lambda_u241_2 = (BoxService)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var10) {
            $this$cancelNotification_u24lambda_u241_2 = (BoxService)KotlinResult.ok(ResultKt.createFailure(var10));
         }

         var10000 = KotlinResult.exceptionOrNull($this$cancelNotification_u24lambda_u241_2);
         if (var10000 != null) {
            $this$cancelNotification_u24lambda_u241_2 = (BoxService)var10000;
            int $i$a$_onFailure_BoxService$cancelNotification$3_4_1494_0 = 0;
            Log.e("BoxService", "cancelNotification failed", (Throwable)$this$cancelNotification_u24lambda_u241_2);
         }

         Log.d("BoxService", "Notification cancelled: " + identifier + "/" + typeID);
      }
   }

   private final void sendTaildropNotification(Context context, Notification notification) {
      Taildrop var10000 = Taildrop.INSTANCE;
      String var10002 = notification.getIdentifier();
      Intrinsics.checkNotNullExpressionValue(var10002, "getIdentifier(...)");
      String var10003 = notification.getOpenURL();
      Taildrop.NoteText var10004;
      String var10006 = notification.getTitle();
      if (var10006 == null) {
         var10006 = "";
      }

      String var10007 = notification.getBody();
      if (var10007 == null) {
         var10007 = "";
      }

      String var10008 = notification.getSubtitle();
      if (var10008 == null) {
         var10008 = "";
      }

      var10004 = new Taildrop.NoteText(var10006, var10007, var10008);
      var10000.onCoreNotification(context, var10002, var10003, var10004);
   }

   private static final ServiceNotification notification_delegate$lambda$0(BoxService this$0) {
      return new ServiceNotification(this$0.service);
   }

   private static final void reshowNotification$lambda$0(BoxService this$0, String $reason) {
      if (this$0.status == VpnStatus.Started) {
         BoxService var2 = this$0;

         Object var3;
         try {
            int $i$a$_runCatching_BoxService$reshowNotification$1$1_1_319_0 = 0;
            boolean wasPresent_1 = ServiceNotification.Companion.isPresent();
            ServiceNotification.ChannelState channel_1 = ServiceNotification.Companion.channelState((Context)var2.service);
            boolean isTick_1 = Intrinsics.areEqual($reason, "tick");
            if (!isTick_1 || !wasPresent_1) {
               boolean shown_1 = !isTick_1 || channel_1.getCanShow();
               if (shown_1) {
                  ServiceNotification var10000 = var2.getNotification();
                  String var10001 = ConfigManager.INSTANCE.getNotificationTitle();
                  CharSequence var9 = ConfigManager.INSTANCE.getNotificationText();
                  Object var10002;
                  if (var9.length() == 0) {
                     String var10 = var10001;
                     ServiceNotification var11 = var10000;
                     int $i$a$_ifEmpty_BoxService$reshowNotification$1$1$1_2_328_1 = 0;
                     String var13 = L10n.INSTANCE.str((Context)var2.service, string.status_connected);
                     var10000 = var11;
                     var10001 = var10;
                     var10002 = var13;
                  } else {
                     var10002 = var9;
                  }

                  var10000.show(var10001, (String)var10002, !Intrinsics.areEqual($reason, "delete"));
               }

               Log.d("BoxService", "[vpn §223] reshow reason=" + $reason + " wasPresent=" + wasPresent_1 + " shown=" + shown_1);
               NotificationTrace.INSTANCE.record((Context)var2.service, $reason, wasPresent_1, channel_1, shown_1);
            }

            var3 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var14) {
            var3 = KotlinResult.ok(ResultKt.createFailure(var14));
         }

         Throwable var17 = KotlinResult.exceptionOrNull(var3);
         if (var17 != null) {
            var3 = var17;
            int $i$a$_onFailure_BoxService$reshowNotification$1$2_4_336_0 = 0;
            Log.e("BoxService", "reshowNotification(" + $reason + ") failed", (Throwable)var3);
         }
      }
   }

   private static final Unit startSingbox$lambda$0(BoxService this$0) {
      Log.d("BoxService", "[vpn] interface switch → resetNetwork()");
      this$0.lastResetNetworkAt = SystemClock.elapsedRealtime();
      BoxService var1 = this$0;

      Object var2;
      try {
         int $i$a$_runCatching_BoxService$startSingbox$2$1_1_751_0 = 0;
         CommandServer var10000 = var1.commandServer.get();
         Unit var7;
         if (var10000 != null) {
            var10000.resetNetwork();
            var7 = Unit.INSTANCE;
         } else {
            var7 = null;
         }

         var2 = KotlinResult.ok(var7);
      } catch (Throwable var5) {
         var2 = KotlinResult.ok(ResultKt.createFailure(var5));
      }

      Throwable var8 = KotlinResult.exceptionOrNull(var2);
      if (var8 != null) {
         var2 = var8;
         int $i$a$_onFailure_BoxService$startSingbox$2$2_3_752_0 = 0;
         Log.e("BoxService", "auto resetNetwork failed", (Throwable)var2);
      }

      return Unit.INSTANCE;
   }

   private static final Unit newStopTrace$lambda$0(BoxService this$0, String line, boolean warn) {
      Intrinsics.checkNotNullParameter(line, "line");
      if (warn) {
         Log.e("BoxService", line);
      } else {
         Log.i("BoxService", line);
      }

      this$0.appLogLine((warn ? "WARN" : "INFO") + " " + line);
      return Unit.INSTANCE;
   }

   private static final String stopSnapshot$ago(long now, long t) {
      return t == 0L ? "never" : (now - t) / 1000 + "s";
   }

   private static final boolean setStatus$lambda$0(BoxService this$0) {
      return this$0.status == VpnStatus.Started;
   }

   private static final Unit setStatus$lambda$1(BoxService this$0) {
      this$0.reshowNotification("tick");
      return Unit.INSTANCE;
   }

   private static final Unit onIdleModeChanged$lambda$0(BoxService this$0) {
      CommandServer var10000 = this$0.commandServer.get();
      if (var10000 != null) {
         var10000.pause();
      }

      return Unit.INSTANCE;
   }

   private static final Unit onIdleModeChanged$lambda$1(BoxService this$0) {
      CommandServer var10000 = this$0.commandServer.get();
      if (var10000 != null) {
         var10000.wake();
      }

      return Unit.INSTANCE;
   }

   private static final Unit laneWarningSink$lambda$0(String text) {
      Intrinsics.checkNotNullParameter(text, "text");
      Companion.appLogWarning(text);
      return Unit.INSTANCE;
   }

   private static final Unit powerLane$lambda$0(String msg) {
      Intrinsics.checkNotNullParameter(msg, "msg");
      Log.e("BoxService", "[power §732] " + msg);
      Companion.appLogWarning("[power §732] " + msg);
      return Unit.INSTANCE;
   }

   private static final Unit powerLane$lambda$1(String label, Throwable t) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(t, "t");
      Log.e("BoxService", "[power §732] " + label + " failed", t);
      return Unit.INSTANCE;
   }

   public static final boolean getCoreLogsVerbose() {
      return Companion.getCoreLogsVerbose();
   }

   public static final void setCoreLogsVerbose(boolean var0) {
      Companion.setCoreLogsVerbose(var0);
   }

      public static final class Companion {
      private Companion() {
      }

      public final boolean getCoreLogsVerbose() {
         return BoxService.coreLogsVerbose;
      }

      public final void setCoreLogsVerbose(boolean var1) {
         BoxService.coreLogsVerbose = var1;
      }

      /** @deprecated */
      // $VF: synthetic method
      @JvmStatic
      public static void getCoreLogsVerbose$annotations() {
      }

      public final void appLogWarning(@NotNull String text) {
         Intrinsics.checkNotNullParameter(text, "text");
         BoxService var10000 = BoxService.current;
         if (var10000 != null) {
            var10000.appLogLine("WARN " + text);
         }
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }

   // $VF: synthetic class
      public static final class WhenMappings {
      // $VF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[VpnStatus.values().length];

         try {
            var0[VpnStatus.Started.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[VpnStatus.Stopping.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[VpnStatus.Stopped.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
