package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.ContentProviderClient;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.ParcelFileDescriptor.AutoCloseInputStream;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgClient.kt\ncom/leadaxe/lxbox/vpn/BgClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n1#2:433\n*E\n"})
public final class BgClient {
   @NotNull
   public static final BgClient INSTANCE = new BgClient();
   @NotNull
   private static final String TAG = "BgClient";
   private static final int DEAD_RETRIES = 10;
   private static final long DEAD_RETRY_PAUSE_MS = 50L;
   private static final long DEAD_RETRY_PAUSE_MAX_MS = 500L;
   @NotNull
   private static final Set<String> NO_REPLAY;
   private static volatile boolean closed;
   private static volatile long channelGen;
   @Nullable
   private static volatile Function1<? super String, Unit> journal;
   private static final ExecutorService lane = Executors.newSingleThreadExecutor((p0) -> BgClient.lane$lambda$0(p0));
   @NotNull
   private static final AtomicInteger longSeq = new AtomicInteger(0);
   private static final ExecutorService longPool = Executors.newCachedThreadPool((p0) -> BgClient.longPool$lambda$0(p0));
   @NotNull
   private static final Handler main = new Handler(Looper.getMainLooper());
   @NotNull
   private static final AtomicLong nextId = new AtomicLong(0L);
   @NotNull
   private static final ConcurrentHashMap<Long, BgClient.Pending> pending = new ConcurrentHashMap<>();
   @Nullable
   private static volatile BgClient.Reader reader;

   private BgClient() {
   }

   public final void shutDown() {
      closed = true;
   }

   @Nullable
   public final Function1<String, Unit> getJournal() {
      return journal;
   }

   public final void setJournal(@Nullable Function1<? super String, Unit> var1) {
      journal = var1;
   }

   private final void note(String text) {
      Log.w("BgClient", text);
      BgClient var2 = this;

      try {
         BgClient $this$note_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_BgClient$note$1_1_67_0 = 0;
         Unit var10000;
         if (journal != null) {
            journal.invoke("WARN [ui] " + text);
            var10000 = Unit.INSTANCE;
         } else {
            var10000 = null;
         }

         $this$note_u24lambda_u240_1 = (BgClient)KotlinResult.ok(var10000);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   public final void onLane(@NotNull Function0<Unit> block) {
      Intrinsics.checkNotNullParameter(block, "block");
      lane.execute(() -> BgClient.onLane$lambda$0($block));
   }

   public final void onMain(@NotNull Function0<Unit> block) {
      Intrinsics.checkNotNullParameter(block, "block");
      main.post(() -> BgClient.onMain$lambda$0($tmp0));
   }

   @Nullable
   public final Object call(@NotNull Context ctx, @NotNull String method, @Nullable Map<String, ? extends Object> args) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(method, "method");
      Bundle extras = this.argsBundle(ctx, args);

      Bundle var6;
      try {
         var6 = this.raw(ctx, method, null, extras);
      } finally {
         BgControlProvider.Companion.dropFile(ctx, extras, "af");
      }

      return BgCodec.INSTANCE.decode(BgControlProvider.Companion.takeBytes(ctx, var6, "r", "rf", true));
   }

   // $VF: synthetic method
   public static Object call$default(BgClient var0, Context var1, String var2, Map var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      return var0.call(var1, var2, var3);
   }

   private final Bundle argsBundle(Context ctx, Map<String, ? extends Object> args) {
      Bundle extras = new Bundle();
      if (args != null) {
         BgControlProvider.Companion.putBytes(ctx, extras, "a", "af", BgCodec.INSTANCE.encode(args));
      }

      return extras;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final Bundle raw(Context ctx, String method, String arg, Bundle extras) {
      String what = Intrinsics.areEqual(method, "invokeAsync") ? method + ":" + arg : method;
      String name = Intrinsics.areEqual(method, "invokeAsync") ? arg : method;
      int attempt = 0;

      while (!closed) {
         String retry = null;

         Bundle code;
         try {
            ContentProviderClient var44 = ctx.getContentResolver().acquireUnstableContentProviderClient(BgControlProvider.Companion.uri(ctx));
            if (var44 == null) {
               throw new BgError("BG_CALL_FAILED", "no provider");
            }

            ContentProviderClient client = var44;
            boolean var23 = false /* VF: Semaphore variable */;

            Bundle var11;
            try {
               var23 = true;
               var11 = client.call(method, arg, extras);
               var23 = false;
            } finally {
               if (var23) {
                  try {
                     int $i$a$_runCatching_BgClient$raw$reply$1_2_153_0 = 0;
                     client.close();
                     Object var40 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var24) {
                     Object var14 = KotlinResult.ok(ResultKt.createFailure(var24));
                  }
               }
            }

            BgClient var12 = this;

            try {
               Object $this$raw_u24lambda_u240_1 = var12;
               int $i$a$_runCatching_BgClient$raw$reply$1_1_153_0 = 0;
               client.close();
               $this$raw_u24lambda_u240_1 = (BgClient)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var25) {
               Object var13 = KotlinResult.ok(ResultKt.createFailure(var25));
            }

            code = var11;
         } catch (DeadObjectException var28) {
            if (CollectionsKt.contains(NO_REPLAY, name)) {
               this.note("call " + what + " failed: the service process died and the call is not replayable");
               throw new BgError("BG_CALL_FAILED", "service process died during the call");
            }

            retry = "DeadObject";
            code = null;
         } catch (BgError var29) {
            throw var29;
         } catch (Throwable var30) {
            BgError var10000;
            String var10003 = var30.getMessage();
            if (var10003 == null) {
               var10003 = var30.getClass().getSimpleName();
            }

            var10000 = new BgError("BG_CALL_FAILED", var10003);
            throw var10000;
         }

         if (retry == null) {
            if (code == null) {
               throw new BgError("BG_CALL_FAILED", "no reply");
            }

            String var45 = code.getString("ec");
            if (var45 == null) {
               return code;
            }

            String codex = var45;
            if (!Intrinsics.areEqual(codex, "BG_EXITING")) {
               throw new BgError(codex, code.getString("em"));
            }

            retry = "BG_EXITING";
         }

         if (++attempt > 10) {
            this.note("call " + what + " failed: the service process is gone (10 replays)");
            throw new BgError("BG_CALL_FAILED", "service process is gone");
         }

         this.note("call " + what + " replayed after " + retry + " (attempt " + attempt + ")");
         BgClient var33 = this;

         try {
            Object $this$raw_u24lambda_u241_3 = var33;
            int $i$a$_runCatching_BgClient$raw$1_3_180_0 = 0;
            Thread.sleep(RangesKt.coerceAtMost(50L << RangesKt.coerceAtMost(attempt - 1, 4), 500L));
            $this$raw_u24lambda_u241_3 = (BgClient)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var27) {
            Object var34 = KotlinResult.ok(ResultKt.createFailure(var27));
         }
      }

      throw new BgError("BG_CALL_FAILED", "the app is quitting");
   }

   public final <T> T callOr(@NotNull Context ctx, @NotNull String method, @Nullable Map<String, ? extends Object> args, T fallback) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(method, "method");

      Object var5;
      try {
         var5 = this.call(ctx, method, args);
      } catch (Throwable var7) {
         Log.w("BgClient", "call(" + method + ") failed: " + var7.getMessage());
         var5 = fallback;
      }

      return (T)var5;
   }

   public final void callAsync(
      @NotNull Context ctx,
      @NotNull String method,
      @Nullable Map<String, ? extends Object> args,
      @NotNull Function1<? super Result<? extends Object>, Unit> done
   ) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(method, "method");
      Intrinsics.checkNotNullParameter(done, "done");
      this.onLane(() -> BgClient.callAsync$lambda$0($done, $ctx, $args, $method));
   }

   public final void forward(
      @NotNull Context ctx, @NotNull String method, @Nullable Object arguments, @NotNull io.flutter.plugin.common.MethodChannel.Result result, boolean long_
   ) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(method, "method");
      Intrinsics.checkNotNullParameter(result, "result");
      Map args = arguments instanceof Map ? (Map)arguments : null;
      if (long_) {
         this.callAsync(ctx, method, args, (p0) -> BgClient.forward$lambda$0($result, p0));
      } else {
         this.onLane(() -> BgClient.forward$lambda$1($ctx, $method, $args, $result));
      }
   }

   // $VF: synthetic method
   public static void forward$default(
      BgClient var0, Context var1, String var2, Object var3, io.flutter.plugin.common.MethodChannel.Result var4, boolean var5, int var6, Object var7
   ) {
      if ((var6 & 16) != 0) {
         var5 = false;
      }

      var0.forward(var1, var2, var3, var4, var5);
   }

   public final void answer(@NotNull io.flutter.plugin.common.MethodChannel.Result result, @NotNull Object reply) {
      Object var20 = null;
      Object var29 = null;
      Intrinsics.checkNotNullParameter(result, "result");
      Throwable var10000 = KotlinResult.exceptionOrNull(reply);
      if (var10000 == null) {
         Object it_1 = reply;
         int $i$a$_fold_BgClient$answer$1_1_296_0 = 0;
         BgClient var6 = INSTANCE;

         try {
            int $i$a$_runCatching_BgClient$answer$1$1_2_297_1 = 0;
            result.success(it_1);
            Object var15 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var11) {
            Object var7 = KotlinResult.ok(ResultKt.createFailure(var11));
         }
      } else {
         Throwable e_3;
         label35: {
            e_3 = var10000;
            int $i$a$_fold_BgClient$answer$2_3_296_0 = 0;
            BgError var19 = e_3 instanceof BgError ? (BgError)e_3 : null;
            if ((e_3 instanceof BgError ? (BgError)e_3 : null) != null) {
               var20 = var19.getCode();
               if (var20 != null) {
                  break label35;
               }
            }

            var20 = "BG_CALL_FAILED";
         }

         String code_3 = (String)var20;
         BgClient var16 = INSTANCE;

         try {
            int $i$a$_runCatching_BgClient$answer$2$1_4_300_3 = 0;
            result.error(code_3, e_3.getMessage(), null);
            Object var18 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var10) {
            Object var17 = KotlinResult.ok(ResultKt.createFailure(var10));
         }
      }
   }

   public final boolean connect(
      @NotNull Context ctx, @NotNull IBinder token, @NotNull Function2<? super String, byte[], Unit> onFrame, @NotNull Function0<Unit> onLost
   ) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(token, "token");
      Intrinsics.checkNotNullParameter(onFrame, "onFrame");
      Intrinsics.checkNotNullParameter(onLost, "onLost");
      this.disconnect();
      BgClient ok = this;

      Object $this$connect_u24lambda_u240_1;
      try {
         $this$connect_u24lambda_u240_1 = ok;
         int $i$a$_runCatching_BgClient$connect$pipe$1_1_348_0 = 0;
         $this$connect_u24lambda_u240_1 = (BgClient)KotlinResult.ok(ParcelFileDescriptor.createPipe());
      } catch (Throwable var21) {
         $this$connect_u24lambda_u240_1 = (BgClient)KotlinResult.ok(ResultKt.createFailure(var21));
      }

      ParcelFileDescriptor[] var10000 = (ParcelFileDescriptor[])(KotlinResult.isFailure($this$connect_u24lambda_u240_1) ? null : $this$connect_u24lambda_u240_1);
      if (var10000 == null) {
         return false;
      } else {
         ParcelFileDescriptor[] pipe = var10000;
         ParcelFileDescriptor var10002 = pipe[0];
         Intrinsics.checkNotNullExpressionValue(pipe[0], "get(...)");
         BgClient.Reader r = new BgClient.Reader(var10002, onFrame, onLost);
         reader = r;
         Thread var22 = new Thread((p0) -> BgClient.connect$lambda$1(p0), "lxbox-event-read");
         int $i$a$_apply_BgClient$connect$2_2_351_0 = 0;
         var22.setDaemon(true);
         var22.start();
         $this$connect_u24lambda_u240_1 = this;

         try {
            Object $this$connect_u24lambda_u243_3 = $this$connect_u24lambda_u240_1;
            int $i$a$_runCatching_BgClient$connect$ok$1_3_352_0 = 0;
            Bundle var11 = new Bundle();
            Object var13 = null;
            String var14 = "uiAttached";
            int $i$a$_apply_BgClient$connect$ok$1$1_4_355_3 = 0;
            var11.putBinder("token", token);
            var11.putParcelable("pfd", (Parcelable)pipe[1]);
            Unit var18 = Unit.INSTANCE;
            this.var29 = KotlinResult.ok($this$connect_u24lambda_u243_3.raw(ctx, var14, (String)var13, var11));
         } catch (Throwable var20) {
            this.var29 = KotlinResult.ok(ResultKt.createFailure(var20));
         }

         Throwable var37 = KotlinResult.exceptionOrNull(this.var29);
         if (var37 != null) {
            Throwable var31 = var37;
            int $i$a$_onFailure_BgClient$connect$ok$2_6_360_0 = 0;
            Log.w("BgClient", "uiAttached failed: " + var31.getMessage());
         }

         boolean okx = KotlinResult.isSuccess(this.var29);
         $this$connect_u24lambda_u240_1 = this;

         try {
            Object $this$connect_u24lambda_u245_7 = $this$connect_u24lambda_u240_1;
            int $i$a$_runCatching_BgClient$connect$3_7_363_0 = 0;
            pipe[1].close();
            Object var34 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var19) {
            Object var32 = KotlinResult.ok(ResultKt.createFailure(var19));
         }

         return okx;
      }
   }

   public final void disconnect() {
      if (reader != null) {
         reader.stop();
      }

      reader = null;
      int var1 = channelGen++;
      this.failDispatched("window detached");
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void read(BgClient.Reader r) {
      boolean var11 = false /* VF: Semaphore variable */;

      label118: {
         try {
            var11 = true;

            while (!r.getStopped()) {
               Pair var17 = EventFrames.INSTANCE.read(r.getInput());
               String stream = (String)var17.component1();
               byte[] payload = (byte[])var17.component2();
               if (Intrinsics.areEqual(stream, "!reply")) {
                  this.reply(payload);
               } else {
                  CountDownLatch done = new CountDownLatch(1);
                  main.post(() -> BgClient.read$lambda$0($r, 0, (@NotNull String)null, $done));
                  done.await();
               }
            }

            var11 = false;
            break label118;
         } catch (Throwable var15) {
            var11 = false;
         } finally {
            if (var11) {
               try {
                  int $i$a$_runCatching_BgClient$read$3_3_398_0 = 0;
                  r.getInput().close();
                  Object var26 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var12) {
                  Object var4 = KotlinResult.ok(ResultKt.createFailure(var12));
               }

               if (reader == r) {
                  reader = null;
                  int var3 = channelGen++;
                  this.failDispatched("service process is gone");
                  if (!r.getStopped()) {
                     main.post(() -> BgClient.read$lambda$2($r));
                  }
               }
            }
         }

         try {
            int $i$a$_runCatching_BgClient$read$3_2_398_0 = 0;
            r.getInput().close();
            Object var21 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var13) {
            Object var20 = KotlinResult.ok(ResultKt.createFailure(var13));
         }

         if (reader == r) {
            reader = null;
            int var2 = channelGen++;
            this.failDispatched("service process is gone");
            if (!r.getStopped()) {
               main.post(() -> BgClient.read$lambda$2($r));
               return;
            }
         }

         return;
      }

      BgClient var18 = this;

      try {
         Object $this$read_u24lambda_u241_1 = var18;
         int $i$a$_runCatching_BgClient$read$3_1_398_0 = 0;
         r.getInput().close();
         $this$read_u24lambda_u241_1 = (BgClient)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var14) {
         Object var23 = KotlinResult.ok(ResultKt.createFailure(var14));
      }

      if (reader == r) {
         reader = null;
         int var19 = channelGen++;
         this.failDispatched("service process is gone");
         if (!r.getStopped()) {
            main.post(() -> BgClient.read$lambda$2($r));
         }
      }
   }

   private final void reply(byte[] payload) {
      BgClient var4 = this;

      Object $this$reply_u24lambda_u240_1;
      try {
         $this$reply_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_BgClient$reply$m$1_1_412_0 = 0;
         Object result = BgCodec.INSTANCE.decode(payload);
         $this$reply_u24lambda_u240_1 = (BgClient)KotlinResult.ok(result instanceof Map ? (Map)result : null);
      } catch (Throwable var9) {
         $this$reply_u24lambda_u240_1 = (BgClient)KotlinResult.ok(ResultKt.createFailure(var9));
      }

      Map var10000 = (Map)(KotlinResult.isFailure($this$reply_u24lambda_u240_1) ? null : $this$reply_u24lambda_u240_1);
      if (var10000 != null) {
         Map m = var10000;
         String code = (String)m.get("id");
         Number var16 = (Number)code instanceof Number ? (Number)code : null;
         if (((Number)code instanceof Number ? (Number)code : null) != null) {
            long id = var16.longValue();
            BgClient.Pending var17 = pending.remove(id);
            if (var17 != null) {
               Function1 var18 = var17.getDone();
               if (var18 != null) {
                  $this$reply_u24lambda_u240_1 = var18;
                  Object result = m.get("ec");
                  code = result instanceof String ? (String)result : null;
                  if (code != null) {
                     Object var8 = m.get("em");
                     var10000 = (Map)KotlinResult.ok(ResultKt.createFailure(new BgError(code, var8 instanceof String ? (String)var8 : null)));
                  } else {
                     var10000 = (Map)KotlinResult.ok(m.get("r"));
                  }

                  result = var10000;
                  main.post(() -> BgClient.reply$lambda$1($done, $result));
                  return;
               }
            }
         }
      }
   }

   private final void failDispatched(String why) {
      Set var10000 = pending.entrySet();
      Intrinsics.checkNotNullExpressionValue(var10000, "<get-entries>(...)");

      for (Object var10000 : CollectionsKt.toList(var10000)) {
         Intrinsics.checkNotNullExpressionValue(var10000, "next(...)");
         Entry var3 = (Entry)var10000;
         var10000 = (Set)var3.getKey();
         Intrinsics.checkNotNullExpressionValue(var10000, "component1(...)");
         Long id = (Long)var10000;
         var10000 = (Set)var3.getValue();
         Intrinsics.checkNotNullExpressionValue(var10000, "component2(...)");
         BgClient.Pending entry = (BgClient.Pending)var10000;
         if (entry.getDispatched() && pending.remove(id) != null) {
            main.post(() -> BgClient.failDispatched$lambda$0($entry, $why));
         }
      }
   }

   private static final Thread lane$lambda$0(Runnable r) {
      Thread var1 = new Thread(r, "lxbox-bg-lane");
      int $i$a$_apply_BgClient$lane$1$1_1_71_0 = 0;
      var1.setDaemon(true);
      return var1;
   }

   private static final Thread longPool$lambda$0(Runnable r) {
      Thread var1 = new Thread(r, "lxbox-bg-long-" + longSeq.incrementAndGet());
      int $i$a$_apply_BgClient$longPool$1$1_1_75_0 = 0;
      var1.setDaemon(true);
      return var1;
   }

   private static final void onLane$lambda$0(Function0 $block) {
      Object var1;
      try {
         var1 = KotlinResult.ok($block.invoke());
      } catch (Throwable var5) {
         var1 = KotlinResult.ok(ResultKt.createFailure(var5));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull(var1);
      if (var10000 != null) {
         Throwable var2 = var10000;
         int $i$a$_onFailure_BgClient$onLane$1$1_2_80_0 = 0;
         Log.w("BgClient", "lane task failed: " + var2);
      }
   }

   private static final void onMain$lambda$0(Function0 $tmp0) {
      $tmp0.invoke();
   }

   private static final void callAsync$lambda$0$2$1(Function1 $done, Object $reply) {
      $done.invoke(KotlinResult.box($reply));
   }

   private static final void callAsync$lambda$0$1(Function1 $done) {
      $done.invoke(KotlinResult.box(KotlinResult.ok(ResultKt.createFailure(new BgError("BG_CALL_FAILED", "service process is gone")))));
   }

   private static final void callAsync$lambda$0$2(Context $ctx, String $method, Map $args, Function1 $done) {
      BgClient var5 = INSTANCE;

      Object var6;
      try {
         int $i$a$_runCatching_BgClient$callAsync$1$2$reply$1_1_252_0 = 0;
         var6 = KotlinResult.ok(var5.call($ctx, $method, $args));
      } catch (Throwable var8) {
         var6 = KotlinResult.ok(ResultKt.createFailure(var8));
      }

      main.post(() -> BgClient.callAsync$lambda$0$2$1($done, $reply));
   }

   private static final void callAsync$lambda$0$3(Function1 $done, BgError $e) {
      $done.invoke(KotlinResult.box(KotlinResult.ok(ResultKt.createFailure($e))));
   }

   private static final void callAsync$lambda$0$4(Function1 $done, Throwable $t) {
      BgError var10001;
      String var10004 = $t.getMessage();
      if (var10004 == null) {
         var10004 = $t.getClass().getSimpleName();
      }

      var10001 = new BgError("BG_CALL_FAILED", var10004);
      $done.invoke(KotlinResult.box(KotlinResult.ok(ResultKt.createFailure(var10001))));
   }

   private static final Unit callAsync$lambda$0(Function1 $done, Context $ctx, Map $args, String $method) {
      long id = nextId.incrementAndGet();
      BgClient.Pending entry = new BgClient.Pending($done);
      pending.put(id, entry);
      Bundle extras = null;

      Unit var10;
      try {
         Bundle t = INSTANCE.argsBundle($ctx, $args);
         int $i$a$_apply_BgClient$callAsync$1$packed$1_1_232_0 = 0;
         t.putLong("id", id);
         extras = t;
         long gen = channelGen;
         INSTANCE.raw($ctx, "invokeAsync", $method, t);
         entry.setDispatched(true);
         if (channelGen != gen && pending.remove(id) != null) {
            main.post(() -> BgClient.callAsync$lambda$0$1($done));
         }

         return Unit.INSTANCE;
      } catch (BgError var15) {
         if (pending.remove(id) != null) {
            if (Intrinsics.areEqual(var15.getCode(), "BG_NO_PIPE")) {
               longPool.execute(() -> BgClient.callAsync$lambda$0$2($ctx, $method, $args, $done));
            } else {
               main.post(() -> BgClient.callAsync$lambda$0$3($done, $e));
            }

            return Unit.INSTANCE;
         }

         return Unit.INSTANCE;
      } catch (Throwable var16) {
         if (pending.remove(id) != null) {
            Log.w("BgClient", "async " + $method + " not sent: " + var16);
            main.post(() -> BgClient.callAsync$lambda$0$4($done, $t));
            return Unit.INSTANCE;
         }

         var10 = Unit.INSTANCE;
      } finally {
         BgControlProvider.Companion.dropFile($ctx, extras, "af");
      }

      return var10;
   }

   private static final void forward$lambda$1$1(io.flutter.plugin.common.MethodChannel.Result $result, Object $reply) {
      INSTANCE.answer($result, $reply);
   }

   private static final Unit forward$lambda$0(io.flutter.plugin.common.MethodChannel.Result $result, Result it) {
      INSTANCE.answer($result, it);
      return Unit.INSTANCE;
   }

   private static final Unit forward$lambda$1(Context $ctx, String $method, Map $args, io.flutter.plugin.common.MethodChannel.Result $result) {
      BgClient var5 = INSTANCE;

      Object var6;
      try {
         int $i$a$_runCatching_BgClient$forward$2$reply$1_1_289_0 = 0;
         var6 = KotlinResult.ok(var5.call($ctx, $method, $args));
      } catch (Throwable var8) {
         var6 = KotlinResult.ok(ResultKt.createFailure(var8));
      }

      main.post(() -> BgClient.forward$lambda$1$1($result, $reply));
      return Unit.INSTANCE;
   }

   private static final void connect$lambda$1(BgClient.Reader $r) {
      INSTANCE.read($r);
   }

   private static final void read$lambda$0(BgClient.Reader $r, String $stream, byte[] $payload, CountDownLatch $done) {
      try {
         if (!$r.getStopped()) {
            $r.getOnFrame().invoke($stream, $payload);
         }
      } catch (Throwable var7) {
         Log.w("BgClient", "frame(" + $stream + ") failed: " + var7.getMessage());
      } finally {
         $done.countDown();
      }
   }

   private static final void read$lambda$2(BgClient.Reader $r) {
      if (!$r.getStopped()) {
         $r.getOnLost().invoke();
      }
   }

   private static final void reply$lambda$1(Function1 $done, Object $result) {
      $done.invoke(KotlinResult.box($result));
   }

   private static final void failDispatched$lambda$0(BgClient.Pending $entry, String $why) {
      $entry.getDone().invoke(KotlinResult.box(KotlinResult.ok(ResultKt.createFailure(new BgError("BG_CALL_FAILED", $why)))));
   }

   static {
      String[] var0 = new String[]{"taildropSave", "taildropSendUris", "ccTaildropSendBytes"};
      NO_REPLAY = SetsKt.setOf(var0);
   }

      private static final class Pending {
      @NotNull
      private final Function1<Result<? extends Object>, Unit> done;
      private volatile boolean dispatched;

      public Pending(@NotNull Function1<? super Result<? extends Object>, Unit> done) {

super();
         Intrinsics.checkNotNullParameter(done, "done");

         this.done = done;
      }

      @NotNull
      public final Function1<Result<? extends Object>, Unit> getDone() {
         return this.done;
      }

      public final boolean getDispatched() {
         return this.dispatched;
      }

      public final void setDispatched(boolean var1) {
         this.dispatched = var1;
      }
   }

      @SourceDebugExtension({"SMAP\nBgClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgClient.kt\ncom/leadaxe/lxbox/vpn/BgClient$Reader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n1#2:433\n*E\n"})
   private static final class Reader {
      @NotNull
      private final Function2<String, byte[], Unit> onFrame;
      @NotNull
      private final Function0<Unit> onLost;
      @NotNull
      private final DataInputStream input;
      private volatile boolean stopped;

      public Reader(@NotNull ParcelFileDescriptor readEnd, @NotNull Function2<? super String, byte[], Unit> onFrame, @NotNull Function0<Unit> onLost) {

super();
         Intrinsics.checkNotNullParameter(readEnd, "readEnd");
         Intrinsics.checkNotNullParameter(onFrame, "onFrame");
         Intrinsics.checkNotNullParameter(onLost, "onLost");

         this.onFrame = onFrame;
         this.onLost = onLost;
         InputStream var4 = (InputStream)(new AutoCloseInputStream(readEnd));
         int var5 = 65536;
         this.input = new DataInputStream(var4 instanceof BufferedInputStream ? (BufferedInputStream)var4 : new BufferedInputStream(var4, var5));
      }

      @NotNull
      public final Function2<String, byte[], Unit> getOnFrame() {
         return this.onFrame;
      }

      @NotNull
      public final Function0<Unit> getOnLost() {
         return this.onLost;
      }

      @NotNull
      public final DataInputStream getInput() {
         return this.input;
      }

      public final boolean getStopped() {
         return this.stopped;
      }

      public final void setStopped(boolean var1) {
         this.stopped = var1;
      }

      public final void stop() {
         this.stopped = true;
         BgClient.Reader var1 = this;

         try {
            Reader $this$stop_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_BgClient$Reader$stop$1_1_321_0 = 0;
            $this$stop_u24lambda_u240_1.input.close();
            $this$stop_u24lambda_u240_1 = (BgClient.Reader)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }
      }
   }
}
