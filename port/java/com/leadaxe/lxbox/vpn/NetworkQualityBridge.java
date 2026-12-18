package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.flutter.plugin.common.EventChannel.EventSink;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.NetworkQualityProgress;
import io.nekohasekai.libbox.NetworkQualityResult;
import io.nekohasekai.libbox.NetworkQualityTestHandler;
import io.nekohasekai.libbox.NetworkQualityTestSession;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNetworkQualityBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkQualityBridge.kt\ncom/leadaxe/lxbox/vpn/NetworkQualityBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class NetworkQualityBridge {
   @NotNull
   public static final NetworkQualityBridge INSTANCE = new NetworkQualityBridge();
   @NotNull
   private static final String TAG = "NetworkQualityBridge";
   private static final long SETUP_MARGIN_MS = 15000L;
   @NotNull
   private static final AtomicInteger gen = new AtomicInteger(0);
   @NotNull
   private static final AtomicReference<NetworkQualityBridge.Run> current = new AtomicReference<>(null);
   @NotNull
   private static final Lazy emitter$delegate = LazyKt.lazy(NetworkQualityBridge::emitter_delegate$lambda$0);

   private NetworkQualityBridge() {
   }

   private final EventEmitter getEmitter() {
      Lazy var1 = emitter$delegate;
      return (EventEmitter)var1.getValue();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @NotNull
   public final Map<String, Object> run(@NotNull CommandClient client, @NotNull String configUrl, @NotNull String tag, int maxRuntimeSeconds) {
      Intrinsics.checkNotNullParameter(client, "client");
      Intrinsics.checkNotNullParameter(configUrl, "configUrl");
      Intrinsics.checkNotNullParameter(tag, "tag");
      this.stop();
      NetworkQualityBridge.Run run = new NetworkQualityBridge.Run(gen.incrementAndGet());
      current.set(run);
      boolean var22 = false /* VF: Semaphore variable */;

      Map var33;
      label130: {
         Map var14;
         try {
            var22 = true;
            NetworkQualityBridge ms = this;

            Object $this$run_u24lambda_u240_1;
            try {
               $this$run_u24lambda_u240_1 = ms;
               int $i$a$_runCatching_NetworkQualityBridge$run$session$1_1_56_0 = 0;
               $this$run_u24lambda_u240_1 = (NetworkQualityBridge)KotlinResult.ok(
                  client.startNetworkQualityTest(configUrl, tag, false, maxRuntimeSeconds, false, new NetworkQualityBridge.Callback(run))
               );
            } catch (Throwable var25) {
               $this$run_u24lambda_u240_1 = (NetworkQualityBridge)KotlinResult.ok(ResultKt.createFailure(var25));
            }

            Throwable var38 = KotlinResult.exceptionOrNull($this$run_u24lambda_u240_1);
            if (var38 == null) {
               NetworkQualityTestSession session = (NetworkQualityTestSession)$this$run_u24lambda_u240_1;
               run.getSession().set(session);
               long msx = RangesKt.coerceAtLeast(maxRuntimeSeconds, 1) * 1000L + 15000L;
               if (!run.getDone().await(msx, TimeUnit.MILLISECONDS)) {
                  Pair[] var32 = new Pair[]{TuplesKt.to("error", "timeout"), TuplesKt.to("timeout", true)};
                  run.finish(MapsKt.mapOf(var32));
               }

               Map var40 = run.getResult().get();
               if (var40 == null) {
                  var40 = MapsKt.mapOf(TuplesKt.to("error", "cancelled"));
               }

               var33 = var40;
               var22 = false;
               break label130;
            }

            $this$run_u24lambda_u240_1 = var38;
            int $i$a$_getOrElse_NetworkQualityBridge$run$session$2_2_60_0 = 0;
            String var10001 = ((Throwable)$this$run_u24lambda_u240_1).getMessage();
            if (var10001 == null) {
               var10001 = "start network quality test failed";
            }

            var14 = MapsKt.mapOf(TuplesKt.to("error", var10001));
            var22 = false;
         } finally {
            if (var22) {
               NetworkQualityTestSession var10000 = run.getSession().getAndSet(null);
               if (var10000 != null) {
                  NetworkQualityTestSession var9 = var10000;

                  Object var10;
                  try {
                     int $i$a$_runCatching_NetworkQualityBridge$run$1_5_70_0 = 0;
                     var9.close();
                     var10 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var23) {
                     var10 = KotlinResult.ok(ResultKt.createFailure(var23));
                  }

                  KotlinResult.box(var10);
               }

               current.compareAndSet(run, null);
            }
         }

         NetworkQualityTestSession var39 = run.getSession().getAndSet(null);
         if (var39 != null) {
            NetworkQualityTestSession var15 = var39;
            boolean var17 = false;
            var15.close();
            Object var16 = KotlinResult.ok(Unit.INSTANCE);
            KotlinResult.box(var16);
         }

         current.compareAndSet(run, null);
         return var14;
      }

      NetworkQualityTestSession var41 = run.getSession().getAndSet(null);
      if (var41 != null) {
         NetworkQualityTestSession var34 = var41;

         Object var12;
         try {
            int $i$a$_runCatching_NetworkQualityBridge$run$1_3_70_0 = 0;
            var34.close();
            var12 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var24) {
            var12 = KotlinResult.ok(ResultKt.createFailure(var24));
         }

         KotlinResult.box(var12);
      }

      current.compareAndSet(run, null);
      return var33;
   }

   public final void stop() {
      NetworkQualityBridge.Run var10000 = current.getAndSet(null);
      if (var10000 != null) {
         NetworkQualityBridge.Run run = var10000;
         Pair[] var2 = new Pair[]{TuplesKt.to("error", "cancelled"), TuplesKt.to("cancelled", true)};
         run.finish(MapsKt.mapOf(var2));
         NetworkQualityTestSession var7 = run.getSession().getAndSet(null);
         if (var7 != null) {
            NetworkQualityTestSession var3 = var7;

            Object var4;
            try {
               int $i$a$_runCatching_NetworkQualityBridge$stop$1_1_79_0 = 0;
               var3.close();
               var4 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var6) {
               var4 = KotlinResult.ok(ResultKt.createFailure(var6));
            }

            KotlinResult.box(var4);
         }
      }
   }

   private static final EventSink emitter_delegate$lambda$0$0() {
      return StreamSinks.INSTANCE.getCcNetworkQualitySink();
   }

   private static final EventEmitter emitter_delegate$lambda$0() {
      return new EventEmitter(new Handler(Looper.getMainLooper()), NetworkQualityBridge::emitter_delegate$lambda$0$0);
   }

      private static final class Callback implements NetworkQualityTestHandler {
      @NotNull
      private final NetworkQualityBridge.Run run;

      public Callback(@NotNull NetworkQualityBridge.Run run) {

super();
         Intrinsics.checkNotNullParameter(run, "run");

         this.run = run;
      }

      public void onProgress(@Nullable NetworkQualityProgress p) {
         NetworkQualityBridge.Callback var2 = this;

         try {
            Callback $this$onProgress_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_NetworkQualityBridge$Callback$onProgress$1_1_85_0 = 0;
            if (p != null && NetworkQualityBridge.current.get() == $this$onProgress_u24lambda_u240_1.run) {
               EventEmitter var10000 = NetworkQualityBridge.INSTANCE.getEmitter();
               Pair[] var5 = new Pair[]{
                  TuplesKt.to("gen", $this$onProgress_u24lambda_u240_1.run.getGen()),
                  TuplesKt.to("phase", p.getPhase()),
                  TuplesKt.to("download_bps", p.getDownloadCapacity()),
                  TuplesKt.to("upload_bps", p.getUploadCapacity()),
                  TuplesKt.to("download_rpm", p.getDownloadRPM()),
                  TuplesKt.to("upload_rpm", p.getUploadRPM()),
                  TuplesKt.to("idle_latency_ms", p.getIdleLatencyMs()),
                  TuplesKt.to("elapsed_ms", p.getElapsedMs()),
                  TuplesKt.to("download_bps_accuracy", p.getDownloadCapacityAccuracy()),
                  TuplesKt.to("upload_bps_accuracy", p.getUploadCapacityAccuracy()),
                  TuplesKt.to("download_rpm_accuracy", p.getDownloadRPMAccuracy()),
                  TuplesKt.to("upload_rpm_accuracy", p.getUploadRPMAccuracy())
               };
               var10000.offer(MapsKt.mapOf(var5));
            }

            $this$onProgress_u24lambda_u240_1 = (NetworkQualityBridge.Callback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      public void onResult(@Nullable NetworkQualityResult r) {
         NetworkQualityBridge.Callback var2 = this;

         try {
            Callback $this$onResult_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_NetworkQualityBridge$Callback$onResult$1_1_105_0 = 0;
            if (r == null) {
               $this$onResult_u24lambda_u240_1.run.finish(MapsKt.mapOf(TuplesKt.to("error", "empty result")));
            } else {
               NetworkQualityBridge.Run var10000 = $this$onResult_u24lambda_u240_1.run;
               Pair[] var5 = new Pair[]{
                  TuplesKt.to("download_bps", r.getDownloadCapacity()),
                  TuplesKt.to("upload_bps", r.getUploadCapacity()),
                  TuplesKt.to("download_rpm", r.getDownloadRPM()),
                  TuplesKt.to("upload_rpm", r.getUploadRPM()),
                  TuplesKt.to("idle_latency_ms", r.getIdleLatencyMs()),
                  TuplesKt.to("download_bps_accuracy", r.getDownloadCapacityAccuracy()),
                  TuplesKt.to("upload_bps_accuracy", r.getUploadCapacityAccuracy()),
                  TuplesKt.to("download_rpm_accuracy", r.getDownloadRPMAccuracy()),
                  TuplesKt.to("upload_rpm_accuracy", r.getUploadRPMAccuracy())
               };
               var10000.finish(MapsKt.mapOf(var5));
            }

            Object var8 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      public void onError(@Nullable String message) {
         NetworkQualityBridge.Callback var2 = this;

         try {
            Callback $this$onError_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_NetworkQualityBridge$Callback$onError$1_1_125_0 = 0;
            Log.d("NetworkQualityBridge", "network quality test error: " + message);
            String var10002 = message;
            if (message == null) {
               var10002 = "network quality test failed";
            }

            $this$onError_u24lambda_u240_1.run.finish(MapsKt.mapOf(TuplesKt.to("error", var10002)));
            $this$onError_u24lambda_u240_1 = (NetworkQualityBridge.Callback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }
   }

      private static final class Run {
      private final int gen;
      @NotNull
      private final CountDownLatch done;
      @NotNull
      private final AtomicReference<Map<String, Object>> result;
      @NotNull
      private final AtomicReference<NetworkQualityTestSession> session;

      public Run(int gen) {
         this.gen = gen;
         this.done = new CountDownLatch(1);
         this.result = new AtomicReference<>(null);
         this.session = new AtomicReference<>(null);
      }

      public final int getGen() {
         return this.gen;
      }

      @NotNull
      public final CountDownLatch getDone() {
         return this.done;
      }

      @NotNull
      public final AtomicReference<Map<String, Object>> getResult() {
         return this.result;
      }

      @NotNull
      public final AtomicReference<NetworkQualityTestSession> getSession() {
         return this.session;
      }

      public final void finish(@NotNull Map<String, ? extends Object> r) {
         Intrinsics.checkNotNullParameter(r, "r");
         if (this.result.compareAndSet(null, r)) {
            this.done.countDown();
         }
      }
   }
}
