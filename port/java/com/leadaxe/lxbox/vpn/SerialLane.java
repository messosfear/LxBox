package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nSerialLane.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialLane.kt\ncom/leadaxe/lxbox/vpn/SerialLane\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public final class SerialLane {
   @NotNull
   private final String name;
   private final long slowMs;
   @NotNull
   private final Function1<String, Unit> onSlow;
   @NotNull
   private final Function2<String, Throwable, Unit> onError;
   @NotNull
   private final ScheduledThreadPoolExecutor exec;
   @NotNull
   private final ScheduledThreadPoolExecutor watch;

   public SerialLane(
      @NotNull String name, long slowMs, @NotNull Function1<? super String, Unit> onSlow, @NotNull Function2<? super String, ? super Throwable, Unit> onError
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(onSlow, "onSlow");
      Intrinsics.checkNotNullParameter(onError, "onError");
      super();
      this.name = name;
      this.slowMs = slowMs;
      this.onSlow = onSlow;
      this.onError = onError;
      this.exec = new ScheduledThreadPoolExecutor(1, () -> SerialLane.exec$lambda$0(this, (Runnable)null));
      this.watch = new ScheduledThreadPoolExecutor(1, () -> SerialLane.watch$lambda$0(this, (Runnable)null));
   }

   // $VF: synthetic method
   public SerialLane(String var1, long var2, Function1 var4, Function2 var5, int var6, DefaultConstructorMarker var7) {

      if ((var6 & 2) != 0) {
this(var1, var2, var4, var5);
         var2 = 3000L;
      }

      if ((var6 & 4) != 0) {
         var4 = (p0) -> SerialLane._init_$lambda$0(p0);
      }

      if ((var6 & 8) != 0) {
         var5 = (p0) -> SerialLane._init_$lambda$1(p0);
      }

   }

   public final void post(@NotNull String label, @NotNull Function0<Unit> block) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(block, "block");
      this.exec.execute(this.wrap(label, block));
   }

   public final void postDelayed(@NotNull String label, long delayMs, @NotNull Function0<Unit> block) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(block, "block");
      this.exec.schedule(this.wrap(label, block), delayMs, TimeUnit.MILLISECONDS);
   }

   private final Runnable wrap(String label, Function0<Unit> block) {
      return (p0, p1, p2) -> SerialLane.wrap$lambda$0(p0, p1, p2);
   }

   private static final Unit _init_$lambda$0(String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return Unit.INSTANCE;
   }

   private static final Unit _init_$lambda$1(String var0, Throwable var1) {
      Intrinsics.checkNotNullParameter(var0, "<unused var>");
      Intrinsics.checkNotNullParameter(var1, "<unused var>");
      return Unit.INSTANCE;
   }

   private static final Thread exec$lambda$0(SerialLane this$0, Runnable r) {
      Thread var2 = new Thread(r, this$0.name);
      int $i$a$_apply_SerialLane$exec$1$1_1_27_0 = 0;
      var2.setDaemon(true);
      return var2;
   }

   private static final Thread watch$lambda$0(SerialLane this$0, Runnable r) {
      Thread var2 = new Thread(r, this$0.name + "-watch");
      int $i$a$_apply_SerialLane$watch$1$1_1_30_0 = 0;
      var2.setDaemon(true);
      return var2;
   }

   private static final void wrap$lambda$0$0(SerialLane this$0, String $label) {
      SerialLane var2 = this$0;

      try {
         int $i$a$_runCatching_SerialLane$wrap$1$alarm$1$1_1_44_0 = 0;
         var2.onSlow.invoke(var2.name + ": " + $label + " still running after " + var2.slowMs + "ms");
         Object var6 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   private static final void wrap$lambda$0(SerialLane this$0, Function0 $block, String $label) {
      long t0 = System.nanoTime();
      ScheduledFuture alarm = this$0.watch.schedule(() -> SerialLane.wrap$lambda$0$0(this$0, $label), this$0.slowMs, TimeUnit.MILLISECONDS);

      try {
         $block.invoke();
      } catch (Throwable var20) {
         Throwable t = var20;
         SerialLane var22 = this$0;

         try {
            int $i$a$_runCatching_SerialLane$wrap$1$1_2_51_0 = 0;
            var22.onError.invoke($label, t);
            Object var23 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var19) {
            Object var8 = KotlinResult.ok(ResultKt.createFailure(var19));
         }
      } finally {
         alarm.cancel(false);
         long ms = (System.nanoTime() - t0) / 1000000;
         if (ms >= this$0.slowMs) {
            SerialLane var9 = this$0;

            try {
               int $i$a$_runCatching_SerialLane$wrap$1$2_4_55_0 = 0;
               var9.onSlow.invoke(var9.name + ": " + $label + " returned after " + ms + "ms");
               Object var25 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var18) {
               Object var10 = KotlinResult.ok(ResultKt.createFailure(var18));
            }
         }
      }
   }
}
