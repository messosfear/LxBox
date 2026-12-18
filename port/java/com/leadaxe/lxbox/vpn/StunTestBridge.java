package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.flutter.plugin.common.EventChannel.EventSink;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.ConnectionTestAttr;
import io.nekohasekai.libbox.ConnectionTestAttrIterator;
import io.nekohasekai.libbox.ConnectionTestStage;
import io.nekohasekai.libbox.STUNTestProgress;
import io.nekohasekai.libbox.STUNTestSession;
import io.nekohasekai.libbox.STUNTestStagesHandler;
import io.nekohasekai.libbox.STUNTestStagesResult;
import java.util.ArrayList;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nStunTestBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StunTestBridge.kt\ncom/leadaxe/lxbox/vpn/StunTestBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
public final class StunTestBridge {
   @NotNull
   public static final StunTestBridge INSTANCE = new StunTestBridge();
   @NotNull
   private static final String TAG = "StunTestBridge";
   @NotNull
   private static final AtomicInteger gen = new AtomicInteger(0);
   @NotNull
   private static final AtomicReference<StunTestBridge.Run> current = new AtomicReference<>(null);
   @NotNull
   private static final Lazy emitter$delegate = LazyKt.lazy(StunTestBridge::emitter_delegate$lambda$0);

   private StunTestBridge() {
   }

   private final EventEmitter getEmitter() {
      Lazy var1 = emitter$delegate;
      return (EventEmitter)var1.getValue();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @NotNull
   public final Map<String, Object> run(@NotNull CommandClient client, @NotNull String server, @NotNull String tag, int timeoutMs) {
      Intrinsics.checkNotNullParameter(client, "client");
      Intrinsics.checkNotNullParameter(server, "server");
      Intrinsics.checkNotNullParameter(tag, "tag");
      this.stop();
      StunTestBridge.Run run = new StunTestBridge.Run(gen.incrementAndGet());
      current.set(run);
      boolean var22 = false /* VF: Semaphore variable */;

      Map var33;
      label137: {
         Map var14;
         try {
            var22 = true;
            StunTestBridge ms = this;

            Object $this$run_u24lambda_u240_1;
            try {
               $this$run_u24lambda_u240_1 = ms;
               int $i$a$_runCatching_StunTestBridge$run$session$1_1_57_0 = 0;
               $this$run_u24lambda_u240_1 = (StunTestBridge)KotlinResult.ok(
                  client.startSTUNTestWithStages(server, tag, new StunTestBridge.Callback(run))
               );
            } catch (Throwable var25) {
               $this$run_u24lambda_u240_1 = (StunTestBridge)KotlinResult.ok(ResultKt.createFailure(var25));
            }

            Throwable var38 = KotlinResult.exceptionOrNull($this$run_u24lambda_u240_1);
            if (var38 == null) {
               STUNTestSession session = (STUNTestSession)$this$run_u24lambda_u240_1;
               run.getSession().set(session);
               long msx = timeoutMs > 0 ? timeoutMs : 30000L;
               if (!run.getDone().await(msx, TimeUnit.MILLISECONDS)) {
                  STUNTestProgress var10002 = run.getLast().get();
                  Pair[] var32 = new Pair[]{TuplesKt.to("error", "timeout"), TuplesKt.to("timeout", true)};
                  run.finish(this.partialOr(var10002, MapsKt.mapOf(var32)));
               }

               Map var40 = run.getResult().get();
               if (var40 == null) {
                  var40 = MapsKt.mapOf(TuplesKt.to("error", "cancelled"));
               }

               var33 = var40;
               var22 = false;
               break label137;
            }

            $this$run_u24lambda_u240_1 = var38;
            int $i$a$_getOrElse_StunTestBridge$run$session$2_2_59_0 = 0;
            String var10001 = ((Throwable)$this$run_u24lambda_u240_1).getMessage();
            if (var10001 == null) {
               var10001 = "start stun test failed";
            }

            var14 = MapsKt.mapOf(TuplesKt.to("error", var10001));
            var22 = false;
         } finally {
            if (var22) {
               STUNTestSession var10000 = run.getSession().getAndSet(null);
               if (var10000 != null) {
                  STUNTestSession var9 = var10000;

                  Object var10;
                  try {
                     int $i$a$_runCatching_StunTestBridge$run$1_5_69_0 = 0;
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

         STUNTestSession var39 = run.getSession().getAndSet(null);
         if (var39 != null) {
            STUNTestSession var15 = var39;
            boolean var17 = false;
            var15.close();
            Object var16 = KotlinResult.ok(Unit.INSTANCE);
            KotlinResult.box(var16);
         }

         current.compareAndSet(run, null);
         return var14;
      }

      STUNTestSession var41 = run.getSession().getAndSet(null);
      if (var41 != null) {
         STUNTestSession var34 = var41;

         Object var12;
         try {
            int $i$a$_runCatching_StunTestBridge$run$1_3_69_0 = 0;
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

   private final Map<String, Object> partialOr(STUNTestProgress p, Map<String, ? extends Object> failure) {
      String var10000;
      label22: {
         if (p != null) {
            var10000 = p.getExternalAddr();
            if (var10000 != null) {
               break label22;
            }
         }

         var10000 = "";
      }

      String addr = var10000;
      if (p != null && addr.length() != 0) {
         Pair[] var4 = new Pair[]{
            TuplesKt.to("external_addr", addr),
            TuplesKt.to("latency_ms", p.getLatencyMs()),
            TuplesKt.to("nat_mapping", p.getNATMapping()),
            TuplesKt.to("nat_filtering", 0),
            TuplesKt.to("nat_type_supported", true),
            TuplesKt.to("partial", true)
         };
         return MapsKt.mapOf(var4);
      } else {
         return failure;
      }
   }

   public final void stop() {
      StunTestBridge.Run var10000 = current.getAndSet(null);
      if (var10000 != null) {
         StunTestBridge.Run run = var10000;
         Pair[] var2 = new Pair[]{TuplesKt.to("error", "cancelled"), TuplesKt.to("cancelled", true)};
         run.finish(MapsKt.mapOf(var2));
         STUNTestSession var7 = run.getSession().getAndSet(null);
         if (var7 != null) {
            STUNTestSession var3 = var7;

            Object var4;
            try {
               int $i$a$_runCatching_StunTestBridge$stop$1_1_95_0 = 0;
               var3.close();
               var4 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var6) {
               var4 = KotlinResult.ok(ResultKt.createFailure(var6));
            }

            KotlinResult.box(var4);
         }
      }
   }

   private final ArrayList<Map<String, String>> attrs(ConnectionTestAttrIterator iter) {
      ArrayList out = new ArrayList();

      while (iter != null && iter.hasNext()) {
         ConnectionTestAttr var10000 = iter.next();
         if (var10000 != null) {
            ConnectionTestAttr a = var10000;
            Pair[] var4 = new Pair[2];
            String var10004 = a.key();
            if (var10004 == null) {
               var10004 = "";
            }

            var4[0] = TuplesKt.to("key", var10004);
            var10004 = a.value();
            if (var10004 == null) {
               var10004 = "";
            }

            var4[1] = TuplesKt.to("value", var10004);
            out.add(MapsKt.mapOf(var4));
         }
      }

      return out;
   }

   private static final EventSink emitter_delegate$lambda$0$0() {
      return StreamSinks.INSTANCE.getCcStunTestSink();
   }

   private static final EventEmitter emitter_delegate$lambda$0() {
      return new EventEmitter(new Handler(Looper.getMainLooper()), StunTestBridge::emitter_delegate$lambda$0$0);
   }

      private static final class Callback implements STUNTestStagesHandler {
      @NotNull
      private final StunTestBridge.Run run;

      public Callback(@NotNull StunTestBridge.Run run) {

super();
         Intrinsics.checkNotNullParameter(run, "run");

         this.run = run;
      }

      public void onProgress(@Nullable STUNTestProgress p) {
         StunTestBridge.Callback var2 = this;

         try {
            Callback $this$onProgress_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_StunTestBridge$Callback$onProgress$1_1_110_0 = 0;
            if (p != null && StunTestBridge.current.get() == $this$onProgress_u24lambda_u240_1.run) {
               $this$onProgress_u24lambda_u240_1.run.getLast().set(p);
               EventEmitter var10000 = StunTestBridge.INSTANCE.getEmitter();
               Pair[] var5 = new Pair[]{
                  TuplesKt.to("gen", $this$onProgress_u24lambda_u240_1.run.getGen()), TuplesKt.to("phase", p.getPhase()), null, null, null
               };
               String var10004 = p.getExternalAddr();
               if (var10004 == null) {
                  var10004 = "";
               }

               var5[2] = TuplesKt.to("external_addr", var10004);
               var5[3] = TuplesKt.to("latency_ms", p.getLatencyMs());
               var5[4] = TuplesKt.to("nat_mapping", p.getNATMapping());
               var10000.offer(MapsKt.mapOf(var5));
            }

            $this$onProgress_u24lambda_u240_1 = (StunTestBridge.Callback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      public void onStage(@Nullable ConnectionTestStage stage) {
         StunTestBridge.Callback var2 = this;

         try {
            Callback $this$onStage_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_StunTestBridge$Callback$onStage$1_1_124_0 = 0;
            if (stage != null && StunTestBridge.current.get() == $this$onStage_u24lambda_u240_1.run) {
               EventEmitter var10000 = StunTestBridge.INSTANCE.getEmitter();
               Pair[] var5 = new Pair[11];
               var5[0] = TuplesKt.to("gen", $this$onStage_u24lambda_u240_1.run.getGen());
               var5[1] = TuplesKt.to("event", "stage");
               var5[2] = TuplesKt.to("id", stage.id());
               var5[3] = TuplesKt.to("parent", stage.parent());
               String var10004 = stage.kind();
               if (var10004 == null) {
                  var10004 = "";
               }

               var5[4] = TuplesKt.to("kind", var10004);
               var10004 = stage.subject();
               if (var10004 == null) {
                  var10004 = "";
               }

               var5[5] = TuplesKt.to("subject", var10004);
               var5[6] = TuplesKt.to("start_ms", stage.startMs());
               var5[7] = TuplesKt.to("duration_ms", stage.durationMs());
               var5[8] = TuplesKt.to("result", stage.result());
               var10004 = stage.errorMessage();
               if (var10004 == null) {
                  var10004 = "";
               }

               var5[9] = TuplesKt.to("error", var10004);
               var5[10] = TuplesKt.to("attrs", StunTestBridge.INSTANCE.attrs(stage.attrs()));
               var10000.offer(MapsKt.mapOf(var5));
            }

            $this$onStage_u24lambda_u240_1 = (StunTestBridge.Callback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      public void onResult(@Nullable STUNTestStagesResult r) {
         StunTestBridge.Callback var2 = this;

         try {
            Callback $this$onResult_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_StunTestBridge$Callback$onResult$1_1_143_0 = 0;
            if (r == null) {
               $this$onResult_u24lambda_u240_1.run.finish(MapsKt.mapOf(TuplesKt.to("error", "empty result")));
            } else {
               Pair[] var5 = new Pair[]{
                  TuplesKt.to("routed", r.getRouted()), TuplesKt.to("root_cause", r.getRootCause()), TuplesKt.to("stages_truncated", r.getStagesTruncated())
               };
               Map routing_1 = MapsKt.mapOf(var5);
               String var10000 = r.getError();
               if (var10000 == null) {
                  var10000 = "";
               }

               String error_1 = var10000;
               if (error_1.length() > 0) {
                  $this$onResult_u24lambda_u240_1.run.finish(MapsKt.plus(routing_1, TuplesKt.to("error", error_1)));
               } else {
                  StunTestBridge.Run var12 = $this$onResult_u24lambda_u240_1.run;
                  Pair[] var7 = new Pair[5];
                  String var10005 = r.getExternalAddr();
                  if (var10005 == null) {
                     var10005 = "";
                  }

                  var7[0] = TuplesKt.to("external_addr", var10005);
                  var7[1] = TuplesKt.to("latency_ms", r.getLatencyMs());
                  var7[2] = TuplesKt.to("nat_mapping", r.getNATMapping());
                  var7[3] = TuplesKt.to("nat_filtering", r.getNATFiltering());
                  var7[4] = TuplesKt.to("nat_type_supported", r.getNATTypeSupported());
                  var12.finish(MapsKt.plus(routing_1, MapsKt.mapOf(var7)));
               }
            }

            Object var10 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var8));
         }
      }

      public void onError(@Nullable String message) {
         StunTestBridge.Callback var2 = this;

         try {
            Callback $this$onError_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_StunTestBridge$Callback$onError$1_1_170_0 = 0;
            Log.d("StunTestBridge", "stun test error: " + message);
            StunTestBridge.Run var10000 = $this$onError_u24lambda_u240_1.run;
            StunTestBridge var10001 = StunTestBridge.INSTANCE;
            STUNTestProgress var10002 = $this$onError_u24lambda_u240_1.run.getLast().get();
            String var10004 = message;
            if (message == null) {
               var10004 = "stun test failed";
            }

            var10000.finish(var10001.partialOr(var10002, MapsKt.mapOf(TuplesKt.to("error", var10004))));
            Object var7 = KotlinResult.ok(Unit.INSTANCE);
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
      private final AtomicReference<STUNTestSession> session;
      @NotNull
      private final AtomicReference<STUNTestProgress> last;

      public Run(int gen) {
         this.gen = gen;
         this.done = new CountDownLatch(1);
         this.result = new AtomicReference<>(null);
         this.session = new AtomicReference<>(null);
         this.last = new AtomicReference<>(null);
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
      public final AtomicReference<STUNTestSession> getSession() {
         return this.session;
      }

      @NotNull
      public final AtomicReference<STUNTestProgress> getLast() {
         return this.last;
      }

      public final void finish(@NotNull Map<String, ? extends Object> r) {
         Intrinsics.checkNotNullParameter(r, "r");
         if (this.result.compareAndSet(null, r)) {
            this.done.countDown();
         }
      }
   }
}
