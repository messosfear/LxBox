package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgLifecycle.kt\ncom/leadaxe/lxbox/vpn/BgLifecycle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,419:1\n1#2:420\n*E\n"})
public final class BgLifecycle {
   @NotNull
   public static final BgLifecycle INSTANCE = new BgLifecycle();
   @NotNull
   private static final String TAG = "BgLifecycle";
   public static final long DELAY_IDLE_MS = 5000L;
   public static final long DELAY_UI_GONE_MS = 1500L;
   public static final long DELAY_START_MS = 15000L;
   private static final long START_GRACE_MS = 20000L;
   public static final long CORE_IDLE_MS = 30000L;
   private static final long DELAY_QUIT_MS = 150L;
   @NotNull
   private static final Handler main = new Handler(Looper.getMainLooper());
   @NotNull
   private static final Object gate = new Object();
   private static int activeCalls;
   private static volatile boolean dying;
   @NotNull
   private static final AtomicInteger nativeWindows = new AtomicInteger(0);
   @NotNull
   private static final AtomicInteger holds = new AtomicInteger(0);
   private static volatile boolean quitting;
   private static volatile long startPendingUntil;
   @Nullable
   private static Runnable pending;

   private BgLifecycle() {
   }

   public final boolean getDying() {
      return dying;
   }

   // $VF: Extended synchronized range to monitorexit
   public final void startRequested() {
      Object var1 = gate;
      synchronized (var1) {
         int $i$a$_synchronized_BgLifecycle$startRequested$1_1_230_0 = 0;
         startPendingUntil = SystemClock.elapsedRealtime() + 20000L;
         Unit var5 = Unit.INSTANCE;
      }
   }

   public final void startSettled() {
      startPendingUntil = 0L;
   }

   private final boolean getEnabled() {
      return ProcessRole.INSTANCE.getRole() == ProcessRole.Role.Bg;
   }

   public final void install(@NotNull final Application app) {
      Intrinsics.checkNotNullParameter(app, "app");
      if (this.getEnabled()) {
         app.registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            public void onActivityCreated(Activity a, Bundle b) {
               Intrinsics.checkNotNullParameter(a, "a");
               BgLifecycle.nativeWindows.incrementAndGet();
            }

            public void onActivityDestroyed(Activity a) {
               Intrinsics.checkNotNullParameter(a, "a");
               BgLifecycle.nativeWindows.decrementAndGet();
               BgLifecycle.check$default(BgLifecycle.INSTANCE, (Context)app, 5000L, false, 4, null);
            }

            public void onActivityStarted(Activity a) {
               Intrinsics.checkNotNullParameter(a, "a");
            }

            public void onActivityResumed(Activity a) {
               Intrinsics.checkNotNullParameter(a, "a");
            }

            public void onActivityPaused(Activity a) {
               Intrinsics.checkNotNullParameter(a, "a");
            }

            public void onActivityStopped(Activity a) {
               Intrinsics.checkNotNullParameter(a, "a");
            }

            public void onActivitySaveInstanceState(Activity a, Bundle b) {
               Intrinsics.checkNotNullParameter(a, "a");
               Intrinsics.checkNotNullParameter(b, "b");
            }
         });
         check$default(this, (Context)app, 15000L, false, 4, null);
      }
   }

   public final boolean enter() {
      Object var1 = gate;
      boolean var4;
      synchronized (var1) {
         int $i$a$_synchronized_BgLifecycle$enter$1_1_269_0 = 0;
         if (!dying) {
            activeCalls++;
            return true;
         }

         var4 = false;
      }

      return var4;
   }

   // $VF: Extended synchronized range to monitorexit
   public final void callStarted() {
      Object var1 = gate;
      synchronized (var1) {
         int $i$a$_synchronized_BgLifecycle$callStarted$1_1_278_0 = 0;
         int var3 = activeCalls++;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void callFinished(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Object var2 = gate;
      synchronized (var2) {
         int $i$a$_synchronized_BgLifecycle$callFinished$1_1_282_0 = 0;
         int var4 = activeCalls;
         activeCalls = var4 + -1;
      }

      if (!UiPresence.INSTANCE.isAttached()) {
         this.check(ctx, 15000L, true);
      } else if (BoxApplication.Companion.getLibboxLoaded() && TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped) {
         this.check(ctx, 31000L, true);
      }
   }

   public final void hold() {
      holds.incrementAndGet();
   }

   public final void release(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      holds.decrementAndGet();
      check$default(this, ctx, 5000L, false, 4, null);
   }

   public final void check(@NotNull Context ctx, long delayMs, boolean keepPending) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      if (this.getEnabled() && !quitting) {
         Context var10000 = ctx.getApplicationContext();
         if (var10000 == null) {
            var10000 = ctx;
         }

         Context app = var10000;
         synchronized (this) {
            int $i$a$_synchronized_BgLifecycle$check$1_1_313_0 = 0;
            if (!keepPending || pending == null) {
               if (pending != null) {
                  Runnable it_2 = pending;
                  int $i$a$_let_BgLifecycle$check$1$1_2_315_1 = 0;
                  main.removeCallbacks(it_2);
               }

               Runnable r_1 = (p0) -> BgLifecycle.check$lambda$0$1(p0);
               pending = r_1;
               boolean var13 = main.postDelayed(r_1, delayMs);
               return;
            }
         }
      }
   }

   // $VF: synthetic method
   public static void check$default(BgLifecycle var0, Context var1, long var2, boolean var4, int var5, Object var6) {
      if ((var5 & 4) != 0) {
         var4 = false;
      }

      var0.check(var1, var2, var4);
   }

   // $VF: Extended synchronized range to monitorexit
   public final void quit(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      if (this.getEnabled()) {
         quitting = true;
         Object var3 = gate;
         synchronized (var3) {
            int $i$a$_synchronized_BgLifecycle$quit$1_1_332_0 = 0;
            dying = true;
            Unit var7 = Unit.INSTANCE;
         }

         Context var10000 = ctx.getApplicationContext();
         if (var10000 == null) {
            var10000 = ctx;
         }

         Context app = var10000;
         main.postDelayed((p0) -> BgLifecycle.quit$lambda$1(p0), 150L);
      }
   }

   private final BgExitState state(Context app) {
      boolean var10000 = TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped;
      boolean var10001 = BoxVpnService.Companion.getLive() != null;
      boolean var10002 = UiPresence.INSTANCE.isAttached();
      int var10003 = nativeWindows.get();
      int var10004 = holds.get();
      int var10005 = activeCalls;
      boolean var10006 = Taildrop.INSTANCE.isBusy();
      BgLifecycle var2 = this;
      boolean var11 = var10006;
      int var10 = var10005;
      int var9 = var10004;
      int var8 = var10003;
      boolean var7 = var10002;
      boolean var6 = var10001;
      boolean var5 = var10000;

      Object $this$state_u24lambda_u240_1;
      try {
         $this$state_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_BgLifecycle$state$1_1_345_0 = 0;
         $this$state_u24lambda_u240_1 = (BgLifecycle)KotlinResult.ok(BootReceiver.Companion.isVpnDesired(app));
      } catch (Throwable var24) {
         $this$state_u24lambda_u240_1 = (BgLifecycle)KotlinResult.ok(ResultKt.createFailure(var24));
      }

      Boolean var27 = true;
      boolean var10007 = (Boolean)(KotlinResult.isFailure($this$state_u24lambda_u240_1) ? var27 : $this$state_u24lambda_u240_1);
      boolean var10008 = ProbeSession.INSTANCE.getActive();
      boolean var10009 = SystemClock.elapsedRealtime() < startPendingUntil;
      boolean var13 = BgEventPipe.INSTANCE.getHasPendingReplies();
      boolean var14 = var10009;
      boolean var15 = var10008;
      boolean var16 = var10007;
      return new BgExitState(var5, var6, var7, var8, var9, var10, var11, var16, var15, var14, var13);
   }

   // $VF: Extended synchronized range to monitorexit
   private final void exitIfIdle(Context app) {
      boolean coreLoaded = BoxApplication.Companion.getLibboxLoaded();
      long coreIdleMs = BoxApplication.Companion.coreIdleMs();
      Object reason = null;
      List veto = (List)gate;
      BgExitState var10000;
      synchronized (veto) {
         int $i$a$_synchronized_BgLifecycle$exitIfIdle$s$1_1_358_0 = 0;
         BgExitState st_1 = INSTANCE.state(app);
         reason = BgLifecycleKt.bgMayExit(st_1)
            ? "idle"
            : (BgLifecycleKt.bgMayRecycle(st_1, coreLoaded, coreIdleMs) ? "drop the core under the open window" : null);
         if (reason != null) {
            dying = true;
         }

         var10000 = st_1;
      }

      BgExitState s = var10000;
      if (reason != null) {
         this.exit(app, (String)reason);
      } else {
         Log.d("BgLifecycle", "stay: " + s + " coreLoaded=" + coreLoaded + " coreIdleMs=" + coreIdleMs);
         veto = BgLifecycleKt.bgExitVeto(s);
         if (!veto.isEmpty() && (!s.getUiAttached() || coreLoaded)) {
            this.journal("bg exit vetoed in pid " + Process.myPid() + ": " + CollectionsKt.joinToString(veto, ",", null, null, 0, null, null));
         }

         boolean coreNotIdleYet = coreLoaded && s.getUiAttached() && s.getTunnelStopped() && !s.getServiceAlive() && coreIdleMs < 30000L;
         if (s.getTaildropBusy() || s.getActiveCalls() > 0 || s.getProbeActive() || s.getStartPending() || s.getPendingReplies()) {
            check$default(this, app, 5000L, false, 4, null);
         } else if (coreNotIdleYet) {
            check$default(this, app, RangesKt.coerceAtLeast(30000L - coreIdleMs + 1000L, 5000L), false, 4, null);
         }
      }
   }

   public final void journal(@NotNull String text) {
      Intrinsics.checkNotNullParameter(text, "text");
      Log.w("BgLifecycle", text);
      BgEventPipe.INSTANCE.logLine("WARN [bg] " + text);
   }

   private final void exit(Context app, String reason) {
      this.journal("bg exit allowed in pid " + Process.myPid() + ": " + reason);
      BgEventPipe.INSTANCE.drain(200L);
      BgLifecycle var3 = this;

      try {
         BgLifecycle $this$exit_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_BgLifecycle$exit$1_1_412_0 = 0;
         BootReceiver.Companion.flushPrefs(app);
         $this$exit_u24lambda_u240_1 = (BgLifecycle)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
      }

      ExitMarks.INSTANCE.mark(app, ExitMarks.INSTANCE.bg(reason));
      Process.killProcess(Process.myPid());
   }

   // $VF: Extended synchronized range to monitorexit
   private static final void check$lambda$0$1(Context $app) {
      BgLifecycle var1 = INSTANCE;
      synchronized (var1) {
         int $i$a$_synchronized_BgLifecycle$check$1$r$1$1_1_317_0 = 0;
         pending = null;
         Unit var5 = Unit.INSTANCE;
      }

      INSTANCE.exitIfIdle($app);
   }

   private static final void quit$lambda$1(Context $app) {
      INSTANCE.exit($app, "quitApp");
   }
}
