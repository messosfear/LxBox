package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nUiHold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiHold.kt\ncom/leadaxe/lxbox/vpn/UiHold\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class UiHold {
   @NotNull
   public static final UiHold INSTANCE = new UiHold();
   @NotNull
   private static final String TAG = "UiHold";
   @Nullable
   private static ServiceConnection connection;
   @NotNull
   private static final AtomicInteger calls = new AtomicInteger(0);

   private UiHold() {
   }

   public final void callStarted(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      calls.incrementAndGet();
      this.sync(ctx);
   }

   public final void callFinished(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      calls.decrementAndGet();
      this.sync(ctx);
   }

   public final void sync(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.apply(ctx, UiHoldKt.uiHoldWanted(TunnelState.INSTANCE.getStatus(), UiPresence.INSTANCE.isAttached(), calls.get()));
   }

   private final synchronized void apply(Context ctx, boolean wanted) {
      Context var10000 = ctx.getApplicationContext();
      if (var10000 == null) {
         var10000 = ctx;
      }

      final Context app = var10000;
      ServiceConnection current = connection;
      if (wanted != (current != null)) {
         if (!wanted) {
            connection = null;
            UiHold var13 = this;

            try {
               UiHold $this$apply_u24lambda_u240_1 = var13;
               int $i$a$_runCatching_UiHold$apply$1_1_74_0 = 0;
               Intrinsics.checkNotNull(current);
               app.unbindService(current);
               $this$apply_u24lambda_u240_1 = (UiHold)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var10) {
               Object var14 = KotlinResult.ok(ResultKt.createFailure(var10));
            }

            Log.i("UiHold", "window process released");
         } else {
            var conn = new ServiceConnection() {
               public void onServiceConnected(ComponentName name, IBinder service) {
               }

               public void onServiceDisconnected(ComponentName name) {
                  UiHold.INSTANCE.drop(app, this);
               }

               public void onBindingDied(ComponentName name) {
                  UiHold.INSTANCE.drop(app, this);
               }

               public void onNullBinding(ComponentName name) {
                  UiHold.INSTANCE.drop(app, this);
               }
            };
            UiHold var7 = this;

            Object $this$apply_u24lambda_u241_2;
            try {
               $this$apply_u24lambda_u241_2 = var7;
               int $i$a$_runCatching_UiHold$apply$ok$1_2_87_0 = 0;
               $this$apply_u24lambda_u241_2 = (UiHold)KotlinResult.ok(app.bindService(new Intent(app, UiKeepAliveService.class), conn, 1));
            } catch (Throwable var12) {
               $this$apply_u24lambda_u241_2 = (UiHold)KotlinResult.ok(ResultKt.createFailure(var12));
            }

            Boolean var21 = false;
            boolean ok = (Boolean)(KotlinResult.isFailure($this$apply_u24lambda_u241_2) ? var21 : $this$apply_u24lambda_u241_2);
            if (ok) {
               connection = conn;
               Log.i("UiHold", "window process held while the tunnel is up");
            } else {
               var7 = this;

               try {
                  $this$apply_u24lambda_u241_2 = var7;
                  int $i$a$_runCatching_UiHold$apply$2_3_95_0 = 0;
                  app.unbindService(conn);
                  $this$apply_u24lambda_u241_2 = (UiHold)KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var11) {
                  $this$apply_u24lambda_u241_2 = (UiHold)KotlinResult.ok(ResultKt.createFailure(var11));
               }

               Log.w("UiHold", "cannot hold the window process");
            }
         }
      }
   }

   private final synchronized void drop(Context app, ServiceConnection conn) {
      if (connection == conn) {
         connection = null;
         UiHold var3 = this;

         try {
            UiHold $this$drop_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_UiHold$drop$1_1_104_0 = 0;
            app.unbindService(conn);
            $this$drop_u24lambda_u240_1 = (UiHold)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Log.i("UiHold", "window process is gone — hold dropped");
      }
   }
}
