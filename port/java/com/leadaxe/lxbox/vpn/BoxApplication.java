package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.util.Log;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.SetupOptions;
import java.io.File;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBoxApplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxApplication.kt\ncom/leadaxe/lxbox/vpn/BoxApplication\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,401:1\n1#2:402\n*E\n"})
public final class BoxApplication extends Application {
   @NotNull
   public static final BoxApplication.Companion Companion = new BoxApplication.Companion(null);
   @NotNull
   private static final String TAG = "BoxApplication";
   @NotNull
   private static final Set<Long> MEMORY_LIMIT_PRESETS_MB;
   public static volatile BoxApplication instance;
   @NotNull
   private static final Object libboxLock = new Object();
   @NotNull
   private static final String CORE_TEMP_DIR = "core-tmp";
   private static volatile long lastCoreUseAt;
   private static volatile boolean libboxLoaded;
   public static volatile WifiNetworkObserver wifiObserver;
   public static volatile WifiStateCache wifiStateCache;

   public void onCreate() {
      super.onCreate();
      this.initCommon();
      switch (ProcessRole.INSTANCE.getRole()) {
         case Bg:
            this.initServiceSide();
            break;
         case Ui:
            this.initUiSide();
            break;
         case Unnamed:
            Log.e("BoxApplication", "started in an unnamed process '" + ProcessRole.INSTANCE.getName() + "' — neither :ui nor :bg");
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   private final void initCommon() {
      Companion.setInstance$app_debug(this);
      Companion.setWifiStateCache$app_debug(new WifiStateCache((Context)this));
   }

   private final void initServiceSide() {
      BoxApplication var1 = this;

      try {
         BoxApplication $this$initServiceSide_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_BoxApplication$initServiceSide$1_1_77_0 = 0;
         if (NativeCache.INSTANCE.isTunnelRevoked((Context)$this$initServiceSide_u24lambda_u240_1)) {
            TunnelState.INSTANCE.restoreRevoked$app_debug();
         }

         $this$initServiceSide_u24lambda_u240_1 = (BoxApplication)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var8) {
         Object var2 = KotlinResult.ok(ResultKt.createFailure(var8));
      }

      var1 = this;

      Object $this$initServiceSide_u24lambda_u241_2;
      try {
         $this$initServiceSide_u24lambda_u241_2 = var1;
         int $i$a$_runCatching_BoxApplication$initServiceSide$2_2_79_0 = 0;
         QuickShortcuts.INSTANCE.refresh((Context)$this$initServiceSide_u24lambda_u241_2);
         $this$initServiceSide_u24lambda_u241_2 = (BoxApplication)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var7) {
         $this$initServiceSide_u24lambda_u241_2 = (BoxApplication)KotlinResult.ok(ResultKt.createFailure(var7));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull($this$initServiceSide_u24lambda_u241_2);
      if (var10000 != null) {
         $this$initServiceSide_u24lambda_u241_2 = var10000;
         int $i$a$_onFailure_BoxApplication$initServiceSide$3_4_80_0 = 0;
         Log.w("BoxApplication", "QuickShortcuts.refresh failed: " + ((Throwable)$this$initServiceSide_u24lambda_u241_2).getMessage());
      }

      this.sweepXferAsync();
      BuildersKt.launch(
         (CoroutineScope)GlobalScope.INSTANCE,
         (CoroutineContext)Dispatchers.getIO(),
         null,
         (Function2)(new LxSuspendLambda2(null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ExitMarks.INSTANCE.collectBgDeaths((Context)BoxApplication.this);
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
      Taildrop.INSTANCE.sweepInboxesAsync((Context)this);
      var1 = this;

      try {
         $this$initServiceSide_u24lambda_u241_2 = var1;
         int $i$a$_runCatching_BoxApplication$initServiceSide$5_5_97_0 = 0;
         TaildropClip.INSTANCE.syncOnProcessStart((Context)$this$initServiceSide_u24lambda_u241_2);
         $this$initServiceSide_u24lambda_u241_2 = (BoxApplication)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         $this$initServiceSide_u24lambda_u241_2 = (BoxApplication)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      var1 = this;

      try {
         $this$initServiceSide_u24lambda_u241_2 = var1;
         int $i$a$_runCatching_BoxApplication$initServiceSide$6_6_105_0 = 0;
         CrashRecovery var27 = CrashRecovery.INSTANCE;
         File var10001 = $this$initServiceSide_u24lambda_u241_2.getFilesDir();
         Intrinsics.checkNotNullExpressionValue(var10001, "getFilesDir(...)");
         $this$initServiceSide_u24lambda_u241_2 = (BoxApplication)KotlinResult.ok(var27.crashedOnPreviousLaunch(var10001));
      } catch (Throwable var5) {
         $this$initServiceSide_u24lambda_u241_2 = (BoxApplication)KotlinResult.ok(ResultKt.createFailure(var5));
      }

      Boolean var23 = false;
      if ((Boolean)(KotlinResult.isFailure($this$initServiceSide_u24lambda_u241_2) ? var23 : $this$initServiceSide_u24lambda_u241_2)) {
         BuildersKt.launch(
            (CoroutineScope)GlobalScope.INSTANCE,
            (CoroutineContext)Dispatchers.getIO(),
            null,
            (Function2)(new LxSuspendLambda2(null) {
               int label;
               // $VF: synthetic field
               private Object L$0;

               public final Object invokeSuspend(Object $result) {
                  CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);

                        Object var4;
                        try {
                           int $i$a$_runCatching_BoxApplication$initServiceSide$7$1_1_108_0 = 0;
                           BoxApplication.Companion.ensureLibbox();
                           var4 = KotlinResult.ok(Unit.INSTANCE);
                        } catch (Throwable var7) {
                           var4 = KotlinResult.ok(ResultKt.createFailure(var7));
                        }

                        Throwable var10000 = KotlinResult.exceptionOrNull(var4);
                        if (var10000 != null) {
                           var4 = var10000;
                           int $i$a$_onFailure_BoxApplication$initServiceSide$7$2_3_109_0 = 0;
                           Log.e("BoxApplication", "initializeLibbox failed", (Throwable)var4);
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

      BgLifecycle.INSTANCE.install(this);
   }

   private final void initUiSide() {
      Companion.setWifiObserver$app_debug(new WifiNetworkObserver((Context)this));
      this.sweepXferAsync();
      BuildersKt.launch(
         (CoroutineScope)GlobalScope.INSTANCE,
         (CoroutineContext)Dispatchers.getIO(),
         null,
         (Function2)(new LxSuspendLambda2(null) {
            int label;
            // $VF: synthetic field
            private Object L$0;

            public final Object invokeSuspend(Object $result) {
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     BoxApplication var4 = BoxApplication.this;

                     try {
                        int $i$a$_runCatching_BoxApplication$initUiSide$1$1_1_135_0 = 0;
                        Object var8 = KotlinResult.ok(BgClient.call$default(BgClient.INSTANCE, (Context)var4, "tunnelSnapshot", null, 4, null));
                     } catch (Throwable var7) {
                        Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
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

   private final void sweepXferAsync() {
      BuildersKt.launch(
         (CoroutineScope)GlobalScope.INSTANCE,
         (CoroutineContext)Dispatchers.getIO(),
         null,
         (Function2)(new LxSuspendLambda2(null) {
            int label;
            // $VF: synthetic field
            private Object L$0;

            public final Object invokeSuspend(Object $result) {
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     BoxApplication var4 = BoxApplication.this;

                     try {
                        int $i$a$_runCatching_BoxApplication$sweepXferAsync$1$1_1_141_0 = 0;
                        BgControlProvider.Companion.sweepXfer$default(BgControlProvider.Companion, (Context)var4, 0L, 2, null);
                        Object var8 = KotlinResult.ok(Unit.INSTANCE);
                     } catch (Throwable var7) {
                        Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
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

   private final SetupOptions baseSetupOptions() {
      File tempDir = this.getFilesDir();
      int $i$a$_also_BoxApplication$baseSetupOptions$baseDir$1_1_145_0 = 0;
      tempDir.mkdirs();
      File tempDirx = Companion.coreTempDir((Context)this);
      SetupOptions var3 = new SetupOptions();
      int $i$a$_apply_BoxApplication$baseSetupOptions$1_2_147_0 = 0;
      var3.setBasePath(tempDir.getPath());
      var3.setWorkingPath(tempDir.getPath());
      var3.setTempPath(tempDirx.getPath());
      int var6 = VERSION.SDK_INT;
      var3.setFixAndroidStack((24 <= var6 ? var6 < 26 : false) || VERSION.SDK_INT >= 28);
      var3.setLogMaxLines(3000L);
      return var3;
   }

   private final void initializeLibboxForCore(Context context) {
      L10n.INSTANCE.setLibboxLocale(L10n.INSTANCE.setting(context));
      File workingDir = context.getFilesDir();
      File tempDir = Companion.coreTempDir(context);
      SetupOptions var5 = this.baseSetupOptions();
      int $i$a$_apply_BoxApplication$initializeLibboxForCore$opts$1_1_179_0 = 0;
      var5.setDebug(BootReceiver.Companion.isCoreLogsEnabled(context));
      var5.setOomKillerEnabled(true);
      var5.setOomMemoryLimit(Companion.resolveMemoryLimitBytes(context));
      var5.setOomMemoryLimitHeap(true);
      var5.setCrashReportSource("lxbox");
      CrashRecovery var10000 = CrashRecovery.INSTANCE;
      Intrinsics.checkNotNull(workingDir);
      if (var10000.crashedOnPreviousLaunch(workingDir)) {
         CrashRecovery.INSTANCE.resetKernelCaches(tempDir);
      }

      Libbox.setup(var5);
      String[] knob = new String[]{"gso", "ecn"};

      for (String knobx : CollectionsKt.listOf(knob)) {
         if (NativeCache.INSTANCE.quicKnobDisabled(context, knobx)) {
            BoxApplication var13 = this;

            try {
               BoxApplication $this$initializeLibboxForCore_u24lambda_u241_2 = var13;
               int $i$a$_runCatching_BoxApplication$initializeLibboxForCore$1_2_217_0 = 0;
               Companion.applyQuicKnob(knobx, true);
               $this$initializeLibboxForCore_u24lambda_u241_2 = (BoxApplication)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var10) {
               Object var8 = KotlinResult.ok(ResultKt.createFailure(var10));
            }
         }
      }
   }

   static {
      Long[] var0 = new Long[]{200L, 384L, 512L, 768L};
      MEMORY_LIMIT_PRESETS_MB = SetsKt.setOf(var0);
   }

      @SourceDebugExtension({"SMAP\nBoxApplication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxApplication.kt\ncom/leadaxe/lxbox/vpn/BoxApplication$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,401:1\n1#2:402\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      public final long resolveMemoryLimitBytes(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         String value = BootReceiver.Companion.getMemoryLimit(context);
         Long var10000 = StringsKt.toLongOrNull(value);
         if (var10000 != null) {
            long mb_1 = var10000.longValue();
            int $i$a$_let_BoxApplication$Companion$resolveMemoryLimitBytes$1_1_246_0 = 0;
            if (BoxApplication.MEMORY_LIMIT_PRESETS_MB.contains(mb_1)) {
               return mb_1 * 1024 * 1024;
            }
         }

         return 0L;
      }

      @NotNull
      public final BoxApplication getInstance$app_debug() {
         if (BoxApplication.instance != null) {
            return BoxApplication.instance;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
         }
      }

      public final void setInstance$app_debug(@NotNull BoxApplication var1) {
         BoxApplication.instance = var1;
      }

      @NotNull
      public final File coreTempDir(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         File var2 = new File(context.getCacheDir(), "core-tmp");
         int $i$a$_also_BoxApplication$Companion$coreTempDir$1_1_267_0 = 0;
         var2.mkdirs();
         return var2;
      }

      public final void noteCoreUse() {
         BoxApplication.lastCoreUseAt = SystemClock.elapsedRealtime();
      }

      public final long coreIdleMs() {
         return SystemClock.elapsedRealtime() - BoxApplication.lastCoreUseAt;
      }

      public final boolean getLibboxLoaded() {
         return BoxApplication.libboxLoaded;
      }

      public final void ensureLibbox() {
         this.noteCoreUse();
         if (!this.getLibboxLoaded()) {
            Object var1 = BoxApplication.libboxLock;
            synchronized (var1) {
               int $i$a$_synchronized_BoxApplication$Companion$ensureLibbox$1_1_305_0 = 0;
               if (BoxApplication.Companion.getLibboxLoaded()) {
                  return;
               }

               BoxApplication app_1 = BoxApplication.Companion.getInstance$app_debug();
               if (ProcessRole.INSTANCE.getRole() == ProcessRole.Role.Ui) {
                  int $i$a$_check_BoxApplication$Companion$ensureLibbox$1$1_2_308_1 = 0;
                  String var7 = "the core is never loaded in :ui";
                  throw new IllegalStateException(var7.toString());
               }

               app_1.initializeLibboxForCore((Context)app_1);
               BoxApplication.libboxLoaded = true;
               Unit var6 = Unit.INSTANCE;
            }
         }
      }

      public final void applyQuicKnob(@NotNull String knob, boolean disabled) {
         Intrinsics.checkNotNullParameter(knob, "knob");
         if (Intrinsics.areEqual(knob, "gso")) {
            Libbox.setQuicGSODisabled(disabled);
         } else if (Intrinsics.areEqual(knob, "ecn")) {
            Libbox.setQuicECNDisabled(disabled);
         }
      }

      public final void reloadMemoryLimit(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
         final Context app = context.getApplicationContext();
         BuildersKt.launch(
            (CoroutineScope)GlobalScope.INSTANCE,
            (CoroutineContext)Dispatchers.getIO(),
            null,
            (Function2)(new LxSuspendLambda2(null) {
               int label;
               // $VF: synthetic field
               private Object L$0;

               // $VF: Extended synchronized range to monitorexit
               public final Object invokeSuspend(Object $result) {
                  CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Object var4 = BoxApplication.libboxLock;
                        synchronized (var4) {
                           int $i$a$_synchronized_BoxApplication$Companion$reloadMemoryLimit$1$1_1_334_0 = 0;
                           Unit var15 = Unit.INSTANCE;
                        }

                        if (!BoxApplication.Companion.getLibboxLoaded()) {
                           return Unit.INSTANCE;
                        }

                        var4 = app;

                        Object var16;
                        try {
                           int $i$a$_runCatching_BoxApplication$Companion$reloadMemoryLimit$1$2_2_336_0 = 0;
                           SetupOptions var7 = new SetupOptions();
                           int $i$a$_apply_BoxApplication$Companion$reloadMemoryLimit$1$2$opts$1_3_337_2 = 0;
                           var7.setOomKillerEnabled(true);
                           BoxApplication.Companion var10001 = BoxApplication.Companion;
                           Intrinsics.checkNotNull(var4);
                           var7.setOomMemoryLimit(var10001.resolveMemoryLimitBytes((Context)var4));
                           var7.setOomMemoryLimitHeap(true);
                           Libbox.reloadSetupOptions(var7);
                           var16 = KotlinResult.ok(Unit.INSTANCE);
                        } catch (Throwable var11) {
                           var16 = KotlinResult.ok(ResultKt.createFailure(var11));
                        }

                        Throwable var10000 = KotlinResult.exceptionOrNull(var16);
                        if (var10000 != null) {
                           var4 = var10000;
                           int $i$a$_onFailure_BoxApplication$Companion$reloadMemoryLimit$1$3_5_344_0 = 0;
                           Log.w("BoxApplication", "reloadSetupOptions failed: " + ((Throwable)var4).getMessage());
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

      @NotNull
      public final WifiNetworkObserver getWifiObserver$app_debug() {
         if (BoxApplication.wifiObserver != null) {
            return BoxApplication.wifiObserver;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("wifiObserver");
            return null;
         }
      }

      public final void setWifiObserver$app_debug(@NotNull WifiNetworkObserver var1) {
         BoxApplication.wifiObserver = var1;
      }

      @NotNull
      public final WifiStateCache getWifiStateCache$app_debug() {
         if (BoxApplication.wifiStateCache != null) {
            return BoxApplication.wifiStateCache;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("wifiStateCache");
            return null;
         }
      }

      public final void setWifiStateCache$app_debug(@NotNull WifiStateCache var1) {
         BoxApplication.wifiStateCache = var1;
      }

      @Nullable
      public final WifiStateCache getWifiStateCacheOrNull$app_debug() {
         return BoxApplication.wifiStateCache != null ? this.getWifiStateCache$app_debug() : null;
      }

      @NotNull
      public final Context getApplication() {
         return (Context)this.getInstance$app_debug();
      }

      @NotNull
      public final PowerManager getPowerManager() {
         Object var10000 = this.getInstance$app_debug().getSystemService("power");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.os.PowerManager");
         return (PowerManager)var10000;
      }

      @NotNull
      public final ConnectivityManager getConnectivity() {
         Object var10000 = this.getInstance$app_debug().getSystemService("connectivity");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.net.ConnectivityManager");
         return (ConnectivityManager)var10000;
      }

      public final PackageManager getPackageManager() {
         return this.getInstance$app_debug().getPackageManager();
      }

      @NotNull
      public final NotificationManager getNotificationManager() {
         Object var10000 = this.getInstance$app_debug().getSystemService("notification");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.NotificationManager");
         return (NotificationManager)var10000;
      }

      @NotNull
      public final WifiManager getWifiManager() {
         Object var10000 = this.getInstance$app_debug().getApplicationContext().getSystemService("wifi");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.net.wifi.WifiManager");
         return (WifiManager)var10000;
      }

      public final void initialize(@NotNull Context context) {
         Intrinsics.checkNotNullParameter(context, "context");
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
         int[] var0 = new int[ProcessRole.Role.values().length];

         try {
            var0[ProcessRole.Role.Bg.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[ProcessRole.Role.Ui.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[ProcessRole.Role.Unnamed.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
