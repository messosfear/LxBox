package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.util.Log;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgLifecycle.kt\ncom/leadaxe/lxbox/vpn/UiPresence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,419:1\n1#2:420\n*E\n"})
public final class UiPresence {
   @NotNull
   public static final UiPresence INSTANCE = new UiPresence();
   @NotNull
   private static final String TAG = "UiPresence";
   private static volatile boolean isAttached;
   @Nullable
   private static IBinder token;
   @Nullable
   private static DeathRecipient recipient;

   private UiPresence() {
   }

   public final boolean isAttached() {
      return isAttached;
   }

   public final synchronized void attached(@NotNull Context ctx, @Nullable IBinder newToken) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.unlink();
      isAttached = true;
      ScreenCoreSession.INSTANCE.ensure();
      UiHold.INSTANCE.sync(ctx);
      if (newToken != null) {
         DeathRecipient r = (p0, p1) -> UiPresence.attached$lambda$0(p0, p1);
         UiPresence var4 = this;

         Object $this$attached_u24lambda_u241_1;
         try {
            $this$attached_u24lambda_u241_1 = var4;
            int $i$a$_runCatching_UiPresence$attached$1_1_44_0 = 0;
            newToken.linkToDeath(r, 0);
            $this$attached_u24lambda_u241_1 = (UiPresence)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            $this$attached_u24lambda_u241_1 = (UiPresence)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         if (KotlinResult.exceptionOrNull($this$attached_u24lambda_u241_1) != null) {
            int $i$a$_onFailure_UiPresence$attached$2_3_45_0 = 0;
            INSTANCE.left(ctx);
         } else {
            token = newToken;
            recipient = r;
         }
      }
   }

   public final synchronized void detached(@NotNull Context ctx) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      this.unlink();
      this.left(ctx);
   }

   private final synchronized void gone(Context ctx, IBinder dead) {
      if (token == dead) {
         token = null;
         recipient = null;
         this.left(ctx);
      }
   }

   private final void unlink() {
      IBinder t = token;
      DeathRecipient r = recipient;
      if (t != null && r != null) {
         UiPresence var3 = this;

         try {
            UiPresence $this$unlink_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_UiPresence$unlink$1_1_72_0 = 0;
            $this$unlink_u24lambda_u240_1 = (UiPresence)KotlinResult.ok(t.unlinkToDeath(r, 0));
         } catch (Throwable var6) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      token = null;
      recipient = null;
   }

   private final void left(Context ctx) {
      isAttached = false;
      UiHold.INSTANCE.sync(ctx);
      StreamSinks.INSTANCE.cancelAll();
      BgMethods.INSTANCE.cancelWindowJobs();
      BgEventPipe.INSTANCE.close();
      ScreenCoreSession.INSTANCE.closeOffThread();
      if (ProbeSession.INSTANCE.getActive()) {
         Thread var2 = new Thread(UiPresence::left$lambda$0, "lxbox-probe-stop");
         int $i$a$_apply_UiPresence$left$2_1_92_0 = 0;
         var2.setDaemon(true);
         var2.start();
      }

      BgLifecycle.check$default(BgLifecycle.INSTANCE, ctx, 1500L, false, 4, null);
   }

   private static final void attached$lambda$0(Context $ctx, IBinder $newToken) {
      Log.w("UiPresence", "ui process died");
      INSTANCE.gone($ctx, $newToken);
   }

   private static final void left$lambda$0() {
      UiPresence var0 = INSTANCE;

      try {
         int $i$a$_runCatching_UiPresence$left$1$1_1_91_0 = 0;
         ProbeSession.INSTANCE.stop();
         Object var4 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var3) {
         Object var1 = KotlinResult.ok(ResultKt.createFailure(var3));
      }
   }
}
