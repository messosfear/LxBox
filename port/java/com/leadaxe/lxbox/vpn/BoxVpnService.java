package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.ProxyInfo;
import android.net.VpnService;
import android.net.VpnService.Builder;
import android.os.Binder;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.core.content.ContextCompat;
import io.nekohasekai.libbox.Notification;
import io.nekohasekai.libbox.RoutePrefix;
import io.nekohasekai.libbox.RoutePrefixIterator;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.TunOptions;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBoxVpnService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxVpnService.kt\ncom/leadaxe/lxbox/vpn/BoxVpnService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,593:1\n1#2:594\n*E\n"})
public final class BoxVpnService extends VpnService implements PlatformInterfaceWrapper {
   @NotNull
   public static final BoxVpnService.Companion Companion = new BoxVpnService.Companion(null);
   @NotNull
   private final BoxService service = new BoxService((Service)this, this);
   @JvmField
   public boolean systemProxyAvailable;
   @JvmField
   public boolean systemProxyEnabled;
   @NotNull
   private static final String TAG = "BoxVpnService";
   @NotNull
   public static final String ACTION_START = "com.leadaxe.lxbox.ACTION_START";
   @NotNull
   public static final String ACTION_STOP = "com.leadaxe.lxbox.ACTION_STOP";
   @NotNull
   public static final String ACTION_FORCE_STOP = "com.leadaxe.lxbox.ACTION_FORCE_STOP";
   @NotNull
   public static final String ACTION_RELOAD = "com.leadaxe.lxbox.ACTION_RELOAD";
   @NotNull
   public static final String ACTION_RESET_NETWORK = "com.leadaxe.lxbox.ACTION_RESET_NETWORK";
   @NotNull
   public static final String ACTION_RECONNECT = "com.leadaxe.lxbox.ACTION_RECONNECT";
   @NotNull
   public static final String ACTION_UPDATE_NOTIFICATION = "com.leadaxe.lxbox.ACTION_UPDATE_NOTIFICATION";
   @NotNull
   public static final String ACTION_CLEAR_STALE_NOTIFICATION = "com.leadaxe.lxbox.ACTION_CLEAR_STALE_NOTIFICATION";
   @NotNull
   public static final String BROADCAST_STATUS = "com.leadaxe.lxbox.BROADCAST_STATUS";
   @NotNull
   public static final String EXTRA_STATUS = "status";
   public static final long STOP_AWAIT_TIMEOUT_MS = 9000L;
   @NotNull
   public static final String EXTRA_REVOKED = "revoked";
   @NotNull
   public static final String EXTRA_CORE_ERROR = "core_error";
   @Nullable
   private static volatile BoxVpnService live;
   private static volatile boolean stopReceiverAlive;
   @Nullable
   private static volatile CompletableDeferred<Unit> stopCompleter;
   private static volatile boolean startPending;
   private static volatile boolean startCancelled;
   @NotNull
   private static final CoroutineScope reconnectScope = CoroutineScopeKt.CoroutineScope(
      SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getMain())
   );
   private static volatile boolean reconnecting;

   public void onCreate() {
      super.onCreate();
      live = this;
      BgLifecycle.INSTANCE.startSettled();
      this.service.onCreate();
   }

   public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
      return this.service.onStartCommand(intent, flags, startId);
   }

   @Nullable
   public IBinder onBind(@NotNull Intent intent) {
      Intrinsics.checkNotNullParameter(intent, "intent");
      IBinder var10000 = super.onBind(intent);
      if (var10000 == null) {
         var10000 = (IBinder)(new Binder());
      }

      return var10000;
   }

   public void onDestroy() {
      boolean current = live == this;
      if (current) {
         live = null;
      }

      this.service.onDestroy(current);
      if (current) {
         TunnelState.INSTANCE.setSessionAllowBypass$app_debug(false);
      }

      super.onDestroy();
      BgLifecycle var10000 = BgLifecycle.INSTANCE;
      Context var10001 = this.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
      BgLifecycle.check$default(var10000, var10001, 5000L, false, 4, null);
   }

   public void onTaskRemoved(@Nullable Intent rootIntent) {
      this.service.onTaskRemoved(rootIntent);
      super.onTaskRemoved(rootIntent);
   }

   public void onRevoke() {
      this.service.onRevoke();
      super.onRevoke();
   }

   @Override
   public void autoDetectInterfaceControl(int fd) {
      this.protect(fd);
   }

   private final void sortPerApp(String pkg, List<String> applied, List<String> missing) {
      try {
         this.getPackageManager().getApplicationInfo(pkg, 0);
         applied.add(pkg);
      } catch (NameNotFoundException var5) {
         missing.add(pkg);
      }
   }

   @Override
   public int openTun(@NotNull TunOptions options) {
      Intrinsics.checkNotNullParameter(options, "options");
      if (VpnService.prepare((Context)this) != null) {
         throw new IllegalStateException("android: missing vpn permission".toString());
      } else {
         Builder var10000 = new Builder(this).setSession("sing-box").setMtu(options.getMTU());
         Intrinsics.checkNotNullExpressionValue(var10000, "setMtu(...)");
         Builder builder = var10000;
         if (VERSION.SDK_INT >= 29) {
            builder.setMetered(false);
         }

         boolean allowBypass = BootReceiver.Companion.isAllowBypass((Context)this);
         TunnelState.INSTANCE.setSessionAllowBypass$app_debug(allowBypass);
         if (allowBypass) {
            builder.allowBypass();
         }

         RoutePrefixIterator inet4 = options.getInet4Address();

         while (inet4.hasNext()) {
            RoutePrefix a = inet4.next();
            builder.addAddress(a.address(), a.prefix());
         }

         RoutePrefixIterator inet6 = options.getInet6Address();

         while (inet6.hasNext()) {
            RoutePrefix a = inet6.next();
            builder.addAddress(a.address(), a.prefix());
         }

         if (options.getAutoRoute()) {
            StringIterator dnsServers = options.getDNSServerAddress();

            while (dnsServers.hasNext()) {
               String dns = dnsServers.next();
               Intrinsics.checkNotNull(dns);
               if (dns.length() > 0) {
                  builder.addDnsServer(dns);
               }
            }

            if (VERSION.SDK_INT >= 33) {
               RoutePrefixIterator r4 = options.getInet4RouteAddress();
               if (r4.hasNext()) {
                  while (r4.hasNext()) {
                     RoutePrefix var10001 = r4.next();
                     Intrinsics.checkNotNullExpressionValue(var10001, "next(...)");
                     builder.addRoute(ExtensionsKt.toIpPrefix(var10001));
                  }
               } else if (options.getInet4Address().hasNext()) {
                  builder.addRoute("0.0.0.0", 0);
               }

               RoutePrefixIterator r6 = options.getInet6RouteAddress();
               if (r6.hasNext()) {
                  while (r6.hasNext()) {
                     RoutePrefix var44 = r6.next();
                     Intrinsics.checkNotNullExpressionValue(var44, "next(...)");
                     builder.addRoute(ExtensionsKt.toIpPrefix(var44));
                  }
               } else if (options.getInet6Address().hasNext()) {
                  builder.addRoute("::", 0);
               }

               RoutePrefixIterator x4 = options.getInet4RouteExcludeAddress();

               while (x4.hasNext()) {
                  RoutePrefix var45 = x4.next();
                  Intrinsics.checkNotNullExpressionValue(var45, "next(...)");
                  builder.excludeRoute(ExtensionsKt.toIpPrefix(var45));
               }

               RoutePrefixIterator x6 = options.getInet6RouteExcludeAddress();

               while (x6.hasNext()) {
                  RoutePrefix var46 = x6.next();
                  Intrinsics.checkNotNullExpressionValue(var46, "next(...)");
                  builder.excludeRoute(ExtensionsKt.toIpPrefix(var46));
               }
            } else {
               RoutePrefixIterator r4x = options.getInet4RouteRange();
               if (r4x.hasNext()) {
                  while (r4x.hasNext()) {
                     RoutePrefix a = r4x.next();
                     builder.addRoute(a.address(), a.prefix());
                  }
               }

               RoutePrefixIterator r6 = options.getInet6RouteRange();
               if (r6.hasNext()) {
                  while (r6.hasNext()) {
                     RoutePrefix a = r6.next();
                     builder.addRoute(a.address(), a.prefix());
                  }
               }
            }

            boolean perAppDebug = BootReceiver.Companion.isCoreLogsVerbose((Context)this);
            List applied = perAppDebug ? new ArrayList() : null;
            List missing = perAppDebug ? new ArrayList() : null;
            String perAppMode = null;
            StringIterator incl = options.getIncludePackage();
            if (incl.hasNext()) {
               perAppMode = "allow";

               while (incl.hasNext()) {
                  String pkg = incl.next();

                  try {
                     builder.addAllowedApplication(pkg);
                     if (perAppDebug) {
                        Intrinsics.checkNotNull(pkg);
                        Intrinsics.checkNotNull(applied);
                        Intrinsics.checkNotNull(missing);
                        this.sortPerApp(pkg, applied, missing);
                     }
                  } catch (NameNotFoundException var18) {
                     if (missing != null) {
                        Intrinsics.checkNotNull(pkg);
                        missing.add(pkg);
                     }
                  }
               }
            }

            StringIterator excl = options.getExcludePackage();
            if (excl.hasNext()) {
               perAppMode = perAppMode == null ? "deny" : "allow+deny";

               while (excl.hasNext()) {
                  String pkg = excl.next();

                  try {
                     builder.addDisallowedApplication(pkg);
                     if (perAppDebug) {
                        Intrinsics.checkNotNull(pkg);
                        Intrinsics.checkNotNull(applied);
                        Intrinsics.checkNotNull(missing);
                        this.sortPerApp(pkg, applied, missing);
                     }
                  } catch (NameNotFoundException var17) {
                     if (missing != null) {
                        Intrinsics.checkNotNull(pkg);
                        missing.add(pkg);
                     }
                  }
               }
            }

            if (perAppDebug) {
               BoxVpnService.Companion var40 = Companion;
               Intrinsics.checkNotNull(applied);
               Intrinsics.checkNotNull(missing);
               String line = var40.perAppDebugLine(perAppMode, allowBypass, applied, missing);
               Log.i("BoxVpnService", line);
               this.service.writeDebugMessage(line);
            }
         }

         if (options.isHTTPProxyEnabled() && VERSION.SDK_INT >= 29) {
            this.systemProxyAvailable = true;
            this.systemProxyEnabled = true;
            String var47 = options.getHTTPProxyServer();
            int var10002 = options.getHTTPProxyServerPort();
            StringIterator var10003 = options.getHTTPProxyBypassDomain();
            Intrinsics.checkNotNullExpressionValue(var10003, "getHTTPProxyBypassDomain(...)");
            Builder var21 = builder.setHttpProxy(ProxyInfo.buildDirectProxy(var47, var10002, ExtensionsKt.toList(var10003)));
            Intrinsics.checkNotNull(var21);
         } else {
            this.systemProxyAvailable = false;
            this.systemProxyEnabled = false;
         }

         ParcelFileDescriptor var41 = builder.establish();
         if (var41 == null) {
            throw new IllegalStateException("android: the application is not prepared or is revoked".toString());
         } else {
            ParcelFileDescriptor pfd = var41;
            Log.w("BoxVpnService", "[fd §329] openTun fd=" + pfd.getFd() + " at=" + SystemClock.elapsedRealtime() + "ms");
            ParcelFileDescriptor var42 = this.service.getFileDescriptor().getAndSet(pfd);
            if (var42 != null) {
               ParcelFileDescriptor var31 = var42;

               Object var34;
               try {
                  int $i$a$_runCatching_BoxVpnService$openTun$3_1_576_0 = 0;
                  var31.close();
                  var34 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var16) {
                  var34 = KotlinResult.ok(ResultKt.createFailure(var16));
               }

               Throwable var43 = KotlinResult.exceptionOrNull(var34);
               if (var43 != null) {
                  var34 = var43;
                  int $i$a$_onFailure_BoxVpnService$openTun$4_3_577_0 = 0;
                  Log.w("BoxVpnService", "[fd §329] stale pfd close failed: " + ((Throwable)var34).getMessage());
               }

               KotlinResult.box(var34);
            }

            return pfd.getFd();
         }
      }
   }

   public boolean protect(int fd) {
      return super.protect(fd);
   }

   public void sendNotification(@NotNull Notification notification) {
      Intrinsics.checkNotNullParameter(notification, "notification");
      this.service.sendNotification(notification);
   }

   @Override
   public void cancelNotification(@NotNull String identifier, int typeID) {
      Intrinsics.checkNotNullParameter(identifier, "identifier");
      this.service.cancelNotification(identifier, typeID);
   }

   @JvmStatic
   @NotNull
   public static final String perAppDebugLine(@Nullable String mode, boolean allowBypass, @NotNull List<String> applied, @NotNull List<String> missing) {
      return Companion.perAppDebugLine(mode, allowBypass, applied, missing);
   }

      @SourceDebugExtension({"SMAP\nBoxVpnService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxVpnService.kt\ncom/leadaxe/lxbox/vpn/BoxVpnService$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,593:1\n1#2:594\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      public final void clearStaleNotification(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         if (TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped) {
            if (ServiceNotification.Companion.isStalePresent()) {
               Log.w("BoxVpnService", "[vpn §430] stale FGS notification from a dead service — bouncing service so AMS cancels it");
               Intent var3 = new Intent(context, BoxVpnService.class);
               int $i$a$_apply_BoxVpnService$Companion$clearStaleNotification$intent$1_1_61_0 = 0;
               var3.setAction("com.leadaxe.lxbox.ACTION_CLEAR_STALE_NOTIFICATION");
               Intent intent = var3;
               BoxVpnService.Companion var8 = this;

               Object $this$clearStaleNotification_u24lambda_u241_2;
               try {
                  $this$clearStaleNotification_u24lambda_u241_2 = var8;
                  $i$a$_apply_BoxVpnService$Companion$clearStaleNotification$intent$1_1_61_0 = 0;
                  ContextCompat.startForegroundService(context, intent);
                  $this$clearStaleNotification_u24lambda_u241_2 = (BoxVpnService.Companion)KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var7) {
                  $this$clearStaleNotification_u24lambda_u241_2 = (BoxVpnService.Companion)KotlinResult.ok(ResultKt.createFailure(var7));
               }

               Throwable var10000 = KotlinResult.exceptionOrNull($this$clearStaleNotification_u24lambda_u241_2);
               if (var10000 != null) {
                  $this$clearStaleNotification_u24lambda_u241_2 = var10000;
                  int $i$a$_onFailure_BoxVpnService$Companion$clearStaleNotification$2_4_63_0 = 0;
                  Log.w("BoxVpnService", "[vpn §430] bounce start failed: " + $this$clearStaleNotification_u24lambda_u241_2);
               }
            }
         }
      }

      @Nullable
      public final BoxVpnService getLive() {
         return BoxVpnService.live;
      }

      public final void setCurrentStatus$app_debug(@NotNull VpnStatus s, boolean revoked) {
         Intrinsics.checkNotNullParameter(s, "s");
         TunnelState.INSTANCE.setStatus$app_debug(s, revoked);
         BoxVpnService.Companion var3 = this;

         try {
            Companion $this$setCurrentStatus_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_BoxVpnService$Companion$setCurrentStatus$1_1_120_0 = 0;
            if (s != VpnStatus.Stopping) {
               NativeCache.INSTANCE.setTunnelRevoked(BoxApplication.Companion.getApplication(), TunnelState.INSTANCE.getRevoked());
            }

            $this$setCurrentStatus_u24lambda_u240_1 = (BoxVpnService.Companion)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var13) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var13));
         }

         var3 = this;

         try {
            Companion $this$setCurrentStatus_u24lambda_u241_2 = var3;
            int $i$a$_runCatching_BoxVpnService$Companion$setCurrentStatus$2_2_126_0 = 0;
            UiHold.INSTANCE.sync(BoxApplication.Companion.getApplication());
            $this$setCurrentStatus_u24lambda_u241_2 = (BoxVpnService.Companion)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var12) {
            Object var18 = KotlinResult.ok(ResultKt.createFailure(var12));
         }

         if (s == VpnStatus.Stopped) {
            var3 = this;

            try {
               Companion $this$setCurrentStatus_u24lambda_u242_3 = var3;
               int $i$a$_runCatching_BoxVpnService$Companion$setCurrentStatus$3_3_130_0 = 0;
               TaildropClip var7 = TaildropClip.INSTANCE;

               Object var8;
               try {
                  int $i$a$_runCatching_BoxVpnService$Companion$setCurrentStatus$3$1_4_131_3 = 0;
                  var8 = KotlinResult.ok(BoxApplication.Companion.getApplication());
               } catch (Throwable var10) {
                  var8 = KotlinResult.ok(ResultKt.createFailure(var10));
               }

               var7.onVpnStopped((Context)(KotlinResult.isFailure(var8) ? null : var8));
               $this$setCurrentStatus_u24lambda_u242_3 = (BoxVpnService.Companion)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var11) {
               Object var21 = KotlinResult.ok(ResultKt.createFailure(var11));
            }
         }
      }

      // $VF: synthetic method
      public static void setCurrentStatus$app_debug$default(BoxVpnService.Companion var0, VpnStatus var1, boolean var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.setCurrentStatus$app_debug(var1, var2);
      }

      public final boolean getStopReceiverAlive() {
         return BoxVpnService.stopReceiverAlive;
      }

      public final void setStopReceiverAlive$app_debug(boolean alive) {
         BoxVpnService.stopReceiverAlive = alive;
      }

      public final void completeStopIfWaiting$app_debug() {
         CompletableDeferred var10000 = BoxVpnService.stopCompleter;
         if (var10000 != null) {
            var10000.complete(Unit.INSTANCE);
         }

         BoxVpnService.stopCompleter = null;
      }

      @JvmStatic
      @NotNull
      public final String perAppDebugLine(@Nullable String mode, boolean allowBypass, @NotNull List<String> applied, @NotNull List<String> missing) {
         Intrinsics.checkNotNullParameter(applied, "applied");
         Intrinsics.checkNotNullParameter(missing, "missing");
         String var10000 = mode;
         if (mode == null) {
            var10000 = "off";
         }

         return "INFO per-app: mode="
            + var10000
            + " allow_bypass="
            + allowBypass
            + " applied="
            + applied.size()
            + " ["
            + CollectionsKt.joinToString(applied, ",", null, null, 0, null, null)
            + "] not_installed="
            + missing.size()
            + " ["
            + CollectionsKt.joinToString(missing, ",", null, null, 0, null, null)
            + "]";
      }

      public final boolean startArrived$app_debug() {
         BoxVpnService.startPending = false;
         boolean var1 = BoxVpnService.startCancelled;
         int $i$a$_also_BoxVpnService$Companion$startArrived$1_1_188_0 = 0;
         BoxVpnService.startCancelled = false;
         return var1;
      }

      private final boolean cancelPendingStart() {
         if (!BoxVpnService.startPending) {
            return false;
         } else {
            BgLifecycle.INSTANCE.journal("stop while a start is on its way in pid " + Process.myPid() + " — the start will be cancelled");
            BoxVpnService.startCancelled = true;
            return true;
         }
      }

      public final void start(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         Log.d("BoxVpnService", "[vpn] companion.start() → startForegroundService, current status=" + TunnelState.INSTANCE.getStatus().name());
         BoxVpnService.startPending = true;
         BoxVpnService.startCancelled = false;
         BgLifecycle.INSTANCE.journal("start accepted in pid " + Process.myPid() + " (status=" + TunnelState.INSTANCE.getStatus().name() + ")");
         BgLifecycle.INSTANCE.startRequested();
         Intent var3 = new Intent(context, BoxVpnService.class);
         int $i$a$_apply_BoxVpnService$Companion$start$intent$1_1_206_0 = 0;
         var3.setAction("com.leadaxe.lxbox.ACTION_START");
         ContextCompat.startForegroundService(context, var3);
      }

      public final void stop(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         Log.d("BoxVpnService", "[vpn] companion.stop() → sendBroadcast(ACTION_STOP), current status=" + TunnelState.INSTANCE.getStatus().name());
         AutomationRelay.INSTANCE.notifyStopRequested();
         if (TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped) {
            this.cancelPendingStart();
         }

         context.sendBroadcast(new Intent("com.leadaxe.lxbox.ACTION_STOP").setPackage(context.getPackageName()));
      }

      public final void forceStop(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         if (this.getStopReceiverAlive()) {
            Log.w("BoxVpnService", "[vpn] companion.forceStop() → sendBroadcast(ACTION_FORCE_STOP), current status=" + TunnelState.INSTANCE.getStatus().name());
            context.sendBroadcast(new Intent("com.leadaxe.lxbox.ACTION_FORCE_STOP").setPackage(context.getPackageName()));
         } else {
            Log.w(
               "BoxVpnService",
               "[vpn §663] companion.forceStop() → receiver gone, startService(ACTION_FORCE_STOP), current status=" + TunnelState.INSTANCE.getStatus().name()
            );
            BoxVpnService.Companion var2 = this;

            Object $this$forceStop_u24lambda_u240_1;
            try {
               $this$forceStop_u24lambda_u240_1 = var2;
               int $i$a$_runCatching_BoxVpnService$Companion$forceStop$1_1_244_0 = 0;
               Intent var5 = new Intent(context, BoxVpnService.class);
               int $i$a$_apply_BoxVpnService$Companion$forceStop$1$1_2_246_1 = 0;
               var5.setAction("com.leadaxe.lxbox.ACTION_FORCE_STOP");
               $this$forceStop_u24lambda_u240_1 = (BoxVpnService.Companion)KotlinResult.ok(context.startService(var5));
            } catch (Throwable var9) {
               $this$forceStop_u24lambda_u240_1 = (BoxVpnService.Companion)KotlinResult.ok(ResultKt.createFailure(var9));
            }

            Throwable var10000 = KotlinResult.exceptionOrNull($this$forceStop_u24lambda_u240_1);
            if (var10000 != null) {
               $this$forceStop_u24lambda_u240_1 = var10000;
               int $i$a$_onFailure_BoxVpnService$Companion$forceStop$2_4_248_0 = 0;
               Log.e("BoxVpnService", "[vpn §663] startService(ACTION_FORCE_STOP) failed", (Throwable)$this$forceStop_u24lambda_u240_1);
            }
         }
      }

      public final void reload(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         Log.d("BoxVpnService", "[vpn] companion.reload() current status=" + TunnelState.INSTANCE.getStatus().name());
         context.sendBroadcast(new Intent("com.leadaxe.lxbox.ACTION_RELOAD").setPackage(context.getPackageName()));
      }

      public final void resetNetwork(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         Log.d("BoxVpnService", "[vpn] companion.resetNetwork() current status=" + TunnelState.INSTANCE.getStatus().name());
         context.sendBroadcast(new Intent("com.leadaxe.lxbox.ACTION_RESET_NETWORK").setPackage(context.getPackageName()));
      }

      public final void deleteCacheDbFile$app_debug() {
         File f = new File(BoxApplication.Companion.getApplication().getFilesDir(), "cache.db");
         if (!f.exists()) {
            Log.i("BoxVpnService", "[dns] cache.db absent — nothing to clear");
         } else {
            BoxVpnService.Companion var3 = this;

            Object $this$deleteCacheDbFile_u24lambda_u240_1;
            try {
               $this$deleteCacheDbFile_u24lambda_u240_1 = var3;
               int $i$a$_runCatching_BoxVpnService$Companion$deleteCacheDbFile$ok$1_1_276_0 = 0;
               $this$deleteCacheDbFile_u24lambda_u240_1 = (BoxVpnService.Companion)KotlinResult.ok(f.delete());
            } catch (Throwable var6) {
               $this$deleteCacheDbFile_u24lambda_u240_1 = (BoxVpnService.Companion)KotlinResult.ok(ResultKt.createFailure(var6));
            }

            Boolean var9 = false;
            boolean ok = (Boolean)(KotlinResult.isFailure($this$deleteCacheDbFile_u24lambda_u240_1) ? var9 : $this$deleteCacheDbFile_u24lambda_u240_1);
            Log.i("BoxVpnService", "[dns] cache.db delete=" + ok + " (" + f.getAbsolutePath() + ")");
         }
      }

      public final void updateNotification(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         context.sendBroadcast(new Intent("com.leadaxe.lxbox.ACTION_UPDATE_NOTIFICATION").setPackage(context.getPackageName()));
      }

      @NotNull
      public final Deferred<Unit> stopAwait(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         Log.d("BoxVpnService", "[vpn] companion.stopAwait() current status=" + TunnelState.INSTANCE.getStatus().name());
         if (TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped) {
            this.cancelPendingStart();
            return (Deferred<Unit>)CompletableDeferredKt.CompletableDeferred(Unit.INSTANCE);
         } else if (!this.getStopReceiverAlive()) {
            Log.w("BoxVpnService", "[vpn §361] stopAwait: no live receiver (status=" + TunnelState.INSTANCE.getStatus().name() + ") — force Stopped");
            setCurrentStatus$app_debug$default(this, VpnStatus.Stopped, false, 2, null);
            BoxVpnService.Companion var6 = this;

            try {
               Companion $this$stopAwait_u24lambda_u240_1 = var6;
               int $i$a$_runCatching_BoxVpnService$Companion$stopAwait$1_1_306_0 = 0;
               BgEvents var10001 = BgEvents.INSTANCE;
               Intent var10002 = new Intent("com.leadaxe.lxbox.BROADCAST_STATUS").setPackage(context.getPackageName()).putExtra("status", "Stopped");
               Intrinsics.checkNotNullExpressionValue(var10002, "putExtra(...)");
               context.sendBroadcast(var10001.putWire(var10002, TunnelState.INSTANCE.wire()));
               $this$stopAwait_u24lambda_u240_1 = (BoxVpnService.Companion)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var5) {
               Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
            }

            this.completeStopIfWaiting$app_debug();
            return (Deferred<Unit>)CompletableDeferredKt.CompletableDeferred(Unit.INSTANCE);
         } else {
            CompletableDeferred completer = CompletableDeferredKt.CompletableDeferred(null);
            CompletableDeferred var10000 = BoxVpnService.stopCompleter;
            if (var10000 != null) {
               kotlinx.coroutines.Job.DefaultImpls.cancel((Job)var10000, null);
            }

            BoxVpnService.stopCompleter = completer;
            context.sendBroadcast(new Intent("com.leadaxe.lxbox.ACTION_STOP").setPackage(context.getPackageName()));
            return (Deferred<Unit>)completer;
         }
      }

      public final void reconnect(@NotNull final Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         Log.d("BoxVpnService", "[vpn] companion.reconnect() current status=" + TunnelState.INSTANCE.getStatus().name());
         if (BoxVpnService.reconnecting) {
            Log.w("BoxVpnService", "[vpn] reconnect already in progress — ignore");
         } else if (TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped) {
            this.start(context);
         } else {
            BoxVpnService.reconnecting = true;
            BuildersKt.launch(
               BoxVpnService.reconnectScope, null, null, (Function2)(new LxSuspendLambda2(null) {
                  int label;

                  // $VF: Handled exception range with multiple entry points by splitting it
                  // $VF: Duplicated exception handlers to handle obfuscated exceptions
                  public final Object invokeSuspend(Object $result) {
                     boolean var3;
                     label35: {
                        Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);

                              try {
                                 Function2 var10001 = (Function2)(new LxSuspendLambda2(null) {
                                    int label;

                                    public final Object invokeSuspend(Object $result) {
                                       Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       switch (this.label) {
                                          case 0:
                                             ResultKt.throwOnFailure($result);
                                             Deferred var10000 = BoxVpnService.Companion.stopAwait(context);
                                             Continuation var10001 = (Continuation)this;
                                             this.label = 1;
                                             if (var10000.await(var10001) == var2) {
                                                return var2;
                                             }
                                             break;
                                          case 1:
                                             ResultKt.throwOnFailure($result);
                                             break;
                                          default:
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }

                                       return Boxing.boxBoolean(true);
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                       return (Continuation<Unit>)(Continuation<?>)this;
                                    }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                                       return this.invokeSuspend(Unit.INSTANCE);
                                    }
                                 });
                                 Continuation var10002 = (Continuation)this;
                                 this.label = 1;
                                 var10000 = TimeoutKt.withTimeout(9000L, var10001, var10002);
                              } catch (Throwable var7) {
                                 Log.w("BoxVpnService", "[vpn] reconnect: stop phase failed/timeout: " + var7.getMessage());
                                 var3 = false;
                                 break label35;
                              }

                              if (var10000 == var5) {
                                 return var5;
                              }
                              break;
                           case 1:
                              try {
                                 ResultKt.throwOnFailure($result);
                                 var10000 = $result;
                                 break;
                              } catch (Throwable var8) {
                                 Log.w("BoxVpnService", "[vpn] reconnect: stop phase failed/timeout: " + var8.getMessage());
                                 var3 = false;
                                 break label35;
                              }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        try {
                           var3 = (Boolean)var10000;
                        } catch (Throwable var6) {
                           Log.w("BoxVpnService", "[vpn] reconnect: stop phase failed/timeout: " + var6.getMessage());
                           var3 = false;
                        }
                     }

                     if (var3) {
                        BoxVpnService.Companion.start(context);
                     } else {
                        Boxing.boxInt(Log.w("BoxVpnService", "[vpn] reconnect aborted — stop not confirmed"));
                     }

                     BoxVpnService.reconnecting = false;
                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation<Unit>)(Continuation<?>)this;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return this.invokeSuspend(Unit.INSTANCE);
                  }
               }));
         }
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
