package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxContinuationImpl;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nStopTrace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StopTrace.kt\ncom/leadaxe/lxbox/vpn/StopTrace\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
public final class StopTrace {
   @NotNull
   public static final StopTrace.Companion Companion = new StopTrace.Companion(null);
   @NotNull
   private final String path;
   @NotNull
   private final File filesDir;
   @NotNull
   private final Function2<String, Boolean, Unit> emit;
   private final long t0;
   private final List<String> lines;
   @NotNull
   private final AtomicBoolean stuckFired;
   public static final long STUCK_AFTER_MS = 5000L;
   @NotNull
   public static final String DUMP_FILE_NAME = "stop_stuck_goroutines.txt";
   private static final int DUMP_FILE_MAX_CHARS = 1048576;
   private static final int SUMMARY_MAX_GOROUTINES = 8;
   private static final int SUMMARY_MAX_LINES = 30;
   private static final int SUMMARY_MAX_CHARS = 24576;
   @NotNull
   private static final Regex BLOCKED_HEADER_RE = new Regex("^goroutine \\d+ \\[(semacquire|sync\\.(Mutex|RWMutex|WaitGroup|Cond))");
   @NotNull
   private static final List<String> TEARDOWN_MARKERS;

   public StopTrace(@NotNull String path, @NotNull File filesDir, @NotNull Function2<? super String, ? super Boolean, Unit> emit) {

super();
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(filesDir, "filesDir");
      Intrinsics.checkNotNullParameter(emit, "emit");

      this.path = path;
      this.filesDir = filesDir;
      this.emit = emit;
      this.t0 = SystemClock.elapsedRealtime();
      this.lines = Collections.synchronizedList(new ArrayList<>());
      this.stuckFired = new AtomicBoolean(false);
   }

   public final void mark(@NotNull String text, boolean warn) {
      Intrinsics.checkNotNullParameter(text, "text");
      long now = SystemClock.elapsedRealtime();
      String line = "[stop] " + this.path + " +" + (now - this.t0) + "ms at=" + now + "ms " + text;
      this.lines.add(line);
      this.emit.invoke(line, warn);
   }

   // $VF: synthetic method
   public static void mark$default(StopTrace var0, String var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      var0.mark(var1, var2);
   }

   @Nullable
   public final Object step(@NotNull String name, long timeoutMs, @NotNull Function0<Unit> block, @NotNull Continuation<? super Boolean> $completion) {
      LxContinuationImpl $continuation;
      label44: {

         $continuation = new LxContinuationImpl($completion) {
            // $VF: synthetic field

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = $result;
               this.label |= Integer.MIN_VALUE;
               return StopTrace.this.step(null, 0L, null, (Continuation<? super Boolean>)this);
            }
         };
      }

      long started;
      final CompletableDeferred done;
      Result r;
      label38: {
         Object var10000;
         label48: {
            Object $result = $continuation.result;
            Object var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            long stuckAfter;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  mark$default(this, name + " begin", false, 2, null);
                  started = SystemClock.elapsedRealtime();
                  done = CompletableDeferredKt.CompletableDeferred(null);
                  Thread var20 = new Thread((p0, p1) -> StopTrace.step$lambda$0(p0, p1), "lxbox-stop-" + name);
                  int $i$a$_apply_StopTrace$step$3_1_47_0 = 0;
                  var20.setDaemon(true);
                  var20.start();
                  stuckAfter = Math.min(5000L, timeoutMs);
                  Function2 var10001 = (Function2)(new LxSuspendLambda2(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000 = done;
                              Continuation var10001 = (Continuation)this;
                              this.label = 1;
                              var10000 = (CompletableDeferred)var10000.await(var10001);
                              if (var10000 == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000 = (CompletableDeferred)$result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return var10000;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Result<Unit>> p2) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  });
                  $continuation.L$0 = name;
                  $continuation.L$1 = SpillingKt.nullOutSpilledVariable(block);
                  $continuation.L$2 = done;
                  $continuation.J$0 = timeoutMs;
                  $continuation.J$1 = started;
                  $continuation.J$2 = stuckAfter;
                  $continuation.label = 1;
                  var10000 = TimeoutKt.withTimeoutOrNull(stuckAfter, var10001, $continuation);
                  if (var10000 == var16) {
                     return var16;
                  }
                  break;
               case 1:
                  stuckAfter = $continuation.J$2;
                  started = $continuation.J$1;
                  timeoutMs = $continuation.J$0;
                  done = (CompletableDeferred)$continuation.L$2;
                  block = (Function0)$continuation.L$1;
                  name = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               case 2:
                  stuckAfter = $continuation.J$2;
                  started = $continuation.J$1;
                  timeoutMs = $continuation.J$0;
                  r = (Result)$continuation.L$3;
                  done = (CompletableDeferred)$continuation.L$2;
                  block = (Function0)$continuation.L$1;
                  name = (String)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break label48;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            r = (Result)var10000;
            if (r != null) {
               break label38;
            }

            this.onStuck(name, SystemClock.elapsedRealtime() - started);
            long var24 = timeoutMs - stuckAfter;
            Function2 var26 = (Function2)(new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = done;
                        Continuation var10001 = (Continuation)this;
                        this.label = 1;
                        var10000 = (CompletableDeferred)var10000.await(var10001);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (CompletableDeferred)$result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Result<Unit>> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            });
            $continuation.L$0 = name;
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable(block);
            $continuation.L$2 = done;
            $continuation.L$3 = SpillingKt.nullOutSpilledVariable(r);
            $continuation.J$0 = timeoutMs;
            $continuation.J$1 = started;
            $continuation.J$2 = stuckAfter;
            $continuation.label = 2;
            var10000 = TimeoutKt.withTimeoutOrNull(var24, var26, $continuation);
            if (var10000 == var16) {
               return var16;
            }
         }

         r = (Result)var10000;
      }

      long took = SystemClock.elapsedRealtime() - started;
      boolean var25;
      if (r == null) {
         this.mark(name + " TIMEOUT after " + took + "ms, abandoned (thread still blocked)", true);
         done.invokeOnCompletion((p0, p1, p2, p3) -> StopTrace.step$lambda$2(p0, p1, p2, p3));
         var25 = false;
      } else if (KotlinResult.isFailure(r)) {
         this.mark(name + " failed in " + took + "ms: " + KotlinResult.exceptionOrNull(r), true);
         var25 = false;
      } else {
         mark$default(this, name + " done in " + took + "ms", false, 2, null);
         var25 = true;
      }

      return Boxing.boxBoolean(var25);
   }

   // $VF: Extended synchronized range to monitorexit
   private final void onStuck(String step, long elapsedMs) {
      if (this.stuckFired.compareAndSet(false, true)) {
         this.mark("stuck at " + step + " after " + elapsedMs + "ms", true);
         List var10000 = this.lines;
         Intrinsics.checkNotNullExpressionValue(this.lines, "lines");
         List var6 = var10000;
         String var13;
         synchronized (var6) {
            int $i$a$_synchronized_StopTrace$onStuck$traceSoFar$1_1_86_0 = 0;
            var10000 = this.lines;
            Intrinsics.checkNotNullExpressionValue(this.lines, "lines");
            String var10 = CollectionsKt.joinToString(var10000, "\n", null, null, 0, null, null);
            var13 = var10;
         }

         String traceSoFar = var13;
         this.emit.invoke("[stop] " + this.path + " trace so far:\n" + traceSoFar, true);
         Thread var5 = new Thread((p0) -> StopTrace.onStuck$lambda$1(this, p0), "lxbox-stop-dump");
         int $i$a$_apply_StopTrace$onStuck$2_2_96_0 = 0;
         var5.setDaemon(true);
         var5.start();
      }
   }

   private final void writeDumpFile(String trace, String dump) {
      String body = trace + "\n\n" + dump;
      String var5;
      if (body.length() > 1048576) {
         var5 = body.substring(0, 1048576);
         Intrinsics.checkNotNullExpressionValue(var5, "substring(...)");
         var5 = var5 + "\n…(truncated)";
      } else {
         var5 = body;
      }

      String capped = var5;
      FilesKt.writeText(new File(this.filesDir, "stop_stuck_goroutines.txt"), capped, null);
   }

   private static final void step$lambda$0(CompletableDeferred $done, Function0 $block) {
      Object var2;
      try {
         var2 = KotlinResult.ok($block.invoke());
      } catch (Throwable var5) {
         var2 = KotlinResult.ok(ResultKt.createFailure(var5));
      }

      $done.complete(KotlinResult.box(var2));
   }

   private static final Unit step$lambda$2(StopTrace this$0, String $name, long $started, Throwable it) {
      this$0.mark($name + " returned late after " + (SystemClock.elapsedRealtime() - $started) + "ms", true);
      return Unit.INSTANCE;
   }

   private static final void onStuck$lambda$1(StopTrace this$0, String $traceSoFar) {
      String dump_2;
      try {
         int $i$a$_runCatching_StopTrace$onStuck$1$1_1_89_0 = 0;
         dump_2 = (String)KotlinResult.ok(PProfClient.INSTANCE.goroutineDump());
      } catch (Throwable var10) {
         dump_2 = (String)KotlinResult.ok(ResultKt.createFailure(var10));
      }

      if (KotlinResult.isSuccess(dump_2)) {
         dump_2 = dump_2;
         int $i$a$_onSuccess_StopTrace$onStuck$1$2_2_90_0 = 0;
         StopTrace var5 = this$0;

         Object var6;
         try {
            int $i$a$_runCatching_StopTrace$onStuck$1$2$1_3_91_2 = 0;
            var5.writeDumpFile($traceSoFar, dump_2);
            var6 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var9) {
            var6 = KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull(var6);
         if (var10000 != null) {
            var6 = var10000;
            int $i$a$_onFailure_StopTrace$onStuck$1$2$2_4_92_2 = 0;
            this$0.emit.invoke("[stop] " + this$0.path + " goroutine dump file write failed: " + var6, true);
         }

         this$0.emit.invoke(Companion.summarizeGoroutines$app_debug(dump_2), true);
      }

      Throwable var16 = KotlinResult.exceptionOrNull(dump_2);
      if (var16 != null) {
         dump_2 = (String)var16;
         int $i$a$_onFailure_StopTrace$onStuck$1$3_6_95_0 = 0;
         this$0.emit.invoke("[stop] " + this$0.path + " goroutine dump failed: " + dump_2, true);
      }
   }

   static {
      String[] var0 = new String[]{"CloseService", "Endpoint).Close", "closeBindLocked"};
      TEARDOWN_MARKERS = CollectionsKt.listOf(var0);
   }

      @SourceDebugExtension({"SMAP\nStopTrace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StopTrace.kt\ncom/leadaxe/lxbox/vpn/StopTrace$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n1586#2:154\n1661#2,3:155\n777#2:158\n873#2,2:159\n777#2:161\n873#2:162\n1807#2,3:163\n874#2:166\n*S KotlinDebug\n*F\n+ 1 StopTrace.kt\ncom/leadaxe/lxbox/vpn/StopTrace$Companion\n*L\n130#1:154\n130#1:155,3\n131#1:158\n131#1:159,2\n132#1:161\n132#1:162\n134#1:163,3\n132#1:166\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String summarizeGoroutines$app_debug(@NotNull String dump) {
         Intrinsics.checkNotNullParameter(dump, "dump");
         CharSequence picked = dump;
         Regex sb = new Regex("\n\\s*\n");
         int $i$f$filter_7_132 = 0;
         Iterable var20 = sb.split(picked, $i$f$filter_7_132);
         int $i$f$map_1_130 = 0;
         var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var20, 10));
         int $i$f$mapTo_2_154 = 0;

         for (Object item_2 : var20) {
            String var10 = (String)item_2;
            int $i$a$_map_StopTrace$Companion$summarizeGoroutines$blocks$1_3_156_0 = 0;
            destination_2.add(StringsKt.trim(var10).toString());
         }

         var var21 = (Iterable & List)destination_2;
         int $i$f$filter_4_131 = 0;
         destination_2 = new ArrayList();
         $i$f$mapTo_2_154 = 0;

         for (Object element_5 : var21) {
            String it_6 = (String)element_5;
            int $i$a$_filter_StopTrace$Companion$summarizeGoroutines$blocks$2_6_159_0 = 0;
            if (StringsKt.startsWith(it_6, "goroutine ", false)) {
               destination_2.add(element_5);
            }
         }

         List blocks = (List)destination_2;
         Iterable $this$filter_7 = blocks;
         $i$f$filter_7_132 = 0;
         var destination_8 = new ArrayList();
         int $i$f$filterTo_8_161 = 0;

         for (Object element_8 : $this$filter_7) {
            boolean var42;
            label68: {
               String b_9 = (String)element_8;
               int $i$a$_filter_StopTrace$Companion$summarizeGoroutines$picked$1_9_162_0 = 0;
               if (!StopTrace.BLOCKED_HEADER_RE.containsMatchIn((CharSequence)SequencesKt.first(StringsKt.lineSequence(b_9)))) {
                  var $this$any_10 = StopTrace.TEARDOWN_MARKERS;
                  int $i$f$any_10_134 = 0;
                  if ($this$any_10 instanceof Collection && ((Collection)$this$any_10).isEmpty()) {
                     var42 = false;
                  } else {
                     Iterator var15 = $this$any_10.iterator();

                     while (true) {
                        if (!var15.hasNext()) {
                           var42 = false;
                           break;
                        }

                        Object element_10 = var15.next();
                        String it_11 = (String)element_10;
                        int $i$a$_any_StopTrace$Companion$summarizeGoroutines$picked$1$1_11_164_9 = 0;
                        if (StringsKt.contains(b_9, it_11, false)) {
                           var42 = true;
                           break;
                        }
                     }
                  }

                  if (!var42) {
                     var42 = false;
                     break label68;
                  }
               }

               var42 = true;
            }

            if (var42) {
               destination_8.add(element_8);
            }
         }

         List pickedx = (List)destination_8;
         StringBuilder sbx = new StringBuilder("[stop] goroutines: total=" + blocks.size() + " blocked_or_teardown=" + pickedx.size());

         for (String b : CollectionsKt.take(pickedx, 8)) {
            List ls = StringsKt.lines(b);
            sbx.append("\n\n").append(CollectionsKt.joinToString(CollectionsKt.take(ls, 30), "\n", null, null, 0, null, null));
            if (ls.size() > 30) {
               sbx.append("\n…(+" + (ls.size() - 30) + " lines)");
            }

            if (sbx.length() > 24576) {
               break;
            }
         }

         if (pickedx.size() > 8) {
            sbx.append("\n\n…(+" + (pickedx.size() - 8) + " more)");
         }

         sbx.append("\n\nfull dump: stop_stuck_goroutines.txt");
         String var43;
         if (sbx.length() > 28672) {
            var43 = sbx.substring(0, 24576) + "\n…(truncated)";
         } else {
            var43 = sbx.toString();
            Intrinsics.checkNotNullExpressionValue(var43, "toString(...)");
         }

         return var43;
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
