package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Log;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nVpnWatchdog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VpnWatchdog.kt\ncom/leadaxe/lxbox/vpn/VpnWatchdog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class VpnWatchdog {
   @NotNull
   public static final VpnWatchdog INSTANCE = new VpnWatchdog();
   @NotNull
   private static final String TAG = "VpnWatchdog";
   public static final long INTERVAL_MS = 120000L;
   public static final long PERIOD_MS = 60000L;
   private static final int REQUEST_CODE = 428;

   private VpnWatchdog() {
   }

   private final PendingIntent pendingIntent(Context ctx) {
      PendingIntent var10000 = PendingIntent.getBroadcast(ctx, 428, new Intent(ctx, VpnWatchdogReceiver.class), 201326592);
      Intrinsics.checkNotNullExpressionValue(var10000, "getBroadcast(...)");
      return var10000;
   }

   public final void arm(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Object var10000 = ctx.getSystemService("alarm");
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.AlarmManager");
      AlarmManager am = (AlarmManager)var10000;
      VpnWatchdog var3 = this;

      Object $this$arm_u24lambda_u240_1;
      try {
         $this$arm_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_VpnWatchdog$arm$1_1_67_0 = 0;
         am.set(3, SystemClock.elapsedRealtime() + 120000L, $this$arm_u24lambda_u240_1.pendingIntent(ctx));
         $this$arm_u24lambda_u240_1 = (VpnWatchdog)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var7) {
         $this$arm_u24lambda_u240_1 = (VpnWatchdog)KotlinResult.ok(ResultKt.createFailure(var7));
      }

      var10000 = KotlinResult.exceptionOrNull($this$arm_u24lambda_u240_1);
      if (var10000 != null) {
         $this$arm_u24lambda_u240_1 = (VpnWatchdog)var10000;
         int $i$a$_onFailure_VpnWatchdog$arm$2_3_73_0 = 0;
         Log.w("VpnWatchdog", "arm failed: " + $this$arm_u24lambda_u240_1);
      }
   }

   public final void disarm(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Object var10000 = ctx.getSystemService("alarm");
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type android.app.AlarmManager");
      AlarmManager am = (AlarmManager)var10000;
      VpnWatchdog var3 = this;

      Object $this$disarm_u24lambda_u240_1;
      try {
         $this$disarm_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_VpnWatchdog$disarm$1_1_78_0 = 0;
         am.cancel($this$disarm_u24lambda_u240_1.pendingIntent(ctx));
         $this$disarm_u24lambda_u240_1 = (VpnWatchdog)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var7) {
         $this$disarm_u24lambda_u240_1 = (VpnWatchdog)KotlinResult.ok(ResultKt.createFailure(var7));
      }

      var10000 = KotlinResult.exceptionOrNull($this$disarm_u24lambda_u240_1);
      if (var10000 != null) {
         $this$disarm_u24lambda_u240_1 = (VpnWatchdog)var10000;
         int $i$a$_onFailure_VpnWatchdog$disarm$2_3_79_0 = 0;
         Log.w("VpnWatchdog", "disarm failed: " + $this$disarm_u24lambda_u240_1);
      }
   }

   @NotNull
   public final Job startTicker(
      @NotNull final Context ctx, @NotNull CoroutineScope scope, @NotNull final Function0<Boolean> isStarted, @NotNull final Function0<Unit> onTick
   ) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(scope, "scope");
      Intrinsics.checkNotNullParameter(isStarted, "isStarted");
      Intrinsics.checkNotNullParameter(onTick, "onTick");
      this.arm(ctx);
      return BuildersKt.launch(scope, null, null, (Function2)(new LxSuspendLambda2(null) {
         int label;
         // $VF: synthetic field
         private Object L$0;

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch = (CoroutineScope)this.L$0;
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  if (!CoroutineScopeKt.isActive($this$launch)) {
                     return Unit.INSTANCE;
                  }

                  Continuation var10001 = (Continuation)this;
                  this.L$0 = $this$launch;
                  this.label = 1;
                  if (DelayKt.delay(60000L, var10001) == var7) {
                     return var7;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Continuation var10;
            do {
               if ((Boolean)isStarted.invoke()) {
                  VpnWatchdog.INSTANCE.arm(ctx);
                  Function0 var4 = onTick;

                  try {
                     int $i$a$_runCatching_VpnWatchdog$startTicker$2$1_1_100_0 = 0;
                     var4.invoke();
                     Object var9 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var8) {
                     Object var5 = KotlinResult.ok(ResultKt.createFailure(var8));
                  }
               }

               if (!CoroutineScopeKt.isActive($this$launch)) {
                  return Unit.INSTANCE;
               }

               var10 = (Continuation)this;
               this.L$0 = $this$launch;
               this.label = 1;
            } while (DelayKt.delay(60000L, var10) != var7);

            return var7;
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

   // $VF: synthetic method
   public static Job startTicker$default(VpnWatchdog var0, Context var1, CoroutineScope var2, Function0 var3, Function0 var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = VpnWatchdog::startTicker$lambda$0;
      }

      return var0.startTicker(var1, var2, var3, var4);
   }

   private static final Unit startTicker$lambda$0() {
      return Unit.INSTANCE;
   }
}
