package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.os.Handler;
import android.util.Log;
import io.flutter.plugin.common.EventChannel.EventSink;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nCommandClientShared.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandClientShared.kt\ncom/leadaxe/lxbox/vpn/SnapshotEmitter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,427:1\n1#2:428\n*E\n"})
public final class SnapshotEmitter {
   @NotNull
   private final Handler mainHandler;
   @NotNull
   private final Function0<EventSink> sinkProvider;
   @NotNull
   private final LinkedBlockingQueue<Object> queue;
   @NotNull
   private final AtomicBoolean scheduled;
   @NotNull
   private final Runnable drainer;

   public SnapshotEmitter(@NotNull Handler mainHandler, @NotNull Function0<? extends EventSink> sinkProvider) {

super();
      Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
      Intrinsics.checkNotNullParameter(sinkProvider, "sinkProvider");

      this.mainHandler = mainHandler;
      this.sinkProvider = sinkProvider;
      this.queue = new LinkedBlockingQueue<>();
      this.scheduled = new AtomicBoolean(false);
      this.drainer = () -> SnapshotEmitter.drainer$lambda$0(this);
   }

   public final void offer(@NotNull Object snapshot) {
      Intrinsics.checkNotNullParameter(snapshot, "snapshot");
      this.queue.clear();
      this.queue.offer(snapshot);
      if (this.scheduled.compareAndSet(false, true)) {
         this.mainHandler.post(this.drainer);
      }
   }

   private static final void drainer$lambda$0(SnapshotEmitter this$0) {
      this$0.scheduled.set(false);
      EventSink var10000 = (EventSink)this$0.sinkProvider.invoke();
      if (var10000 == null) {
         int $i$a$_run_SnapshotEmitter$drainer$1$sink$1_1_389_0 = 0;
         this$0.queue.clear();
      } else {
         EventSink sink = var10000;
         var10000 = (EventSink)this$0.queue.poll();
         if (var10000 != null) {
            Object latest = var10000;
            this$0.queue.clear();

            Object var4;
            try {
               int $i$a$_runCatching_SnapshotEmitter$drainer$1$1_2_392_0 = 0;
               sink.success(latest);
               var4 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var7) {
               var4 = KotlinResult.ok(ResultKt.createFailure(var7));
            }

            Throwable var11 = KotlinResult.exceptionOrNull(var4);
            if (var11 != null) {
               var4 = var11;
               int $i$a$_onFailure_SnapshotEmitter$drainer$1$2_4_393_0 = 0;
               Log.w("BoxCommandClient", "emitter sink.success failed: " + ((Throwable)var4).getMessage());
            }
         }
      }
   }
}
