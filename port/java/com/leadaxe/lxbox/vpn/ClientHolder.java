package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nScreenCoreSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenCoreSession.kt\ncom/leadaxe/lxbox/vpn/ClientHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class ClientHolder<T> {
   @NotNull
   private final Function0<Boolean> started;
   @NotNull
   private final Function0<T> create;
   @NotNull
   private final Function1<T, Unit> shutdown;
   @Nullable
   private volatile T client;

   public ClientHolder(@NotNull Function0<Boolean> started, @NotNull Function0<? extends T> create, @NotNull Function1<? super T, Unit> shutdown) {

super();
      Intrinsics.checkNotNullParameter(started, "started");
      Intrinsics.checkNotNullParameter(create, "create");
      Intrinsics.checkNotNullParameter(shutdown, "shutdown");

      this.started = started;
      this.create = create;
      this.shutdown = shutdown;
   }

   @Nullable
   public final T getClient() {
      return this.client;
   }

   @Nullable
   public final T ensure() {
      Object var1 = this.client;
      if (var1 != null) {
         int $i$a$_let_ClientHolder$ensure$1_1_21_0 = 0;
         return (T)var1;
      } else if (!(Boolean)this.started.invoke()) {
         return null;
      } else {
         Object var8;
         synchronized (this) {
            int $i$a$_synchronized_ClientHolder$ensure$2_2_23_0 = 0;
            if (this.client != null) {
               Object it_3 = this.client;
               int $i$a$_let_ClientHolder$ensure$2$1_3_24_2 = 0;
               return (T)it_3;
            }

            if ((Boolean)this.started.invoke()) {
               Object var5 = this.create.invoke();
               int $i$a$_also_ClientHolder$ensure$2$2_4_26_2 = 0;
               this.client = (T)var5;
               return (T)var5;
            }

            var8 = null;
         }

         return (T)var8;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void close(@NotNull Function1<? super Function0<Unit>, Unit> run) {
      Intrinsics.checkNotNullParameter(run, "run");
      Object var10000;
      synchronized (this) {
         int $i$a$_synchronized_ClientHolder$close$c$1_1_35_0 = 0;
         Object var5 = this.client;
         int $i$a$_also_ClientHolder$close$c$1$1_2_35_1 = 0;
         this.client = null;
         var10000 = var5;
      }

      if (var10000 != null) {
         Object c = var10000;
         run.invoke((p0) -> ClientHolder.close$lambda$2(this, p0));
      }
   }

   // $VF: synthetic method
   public static void close$default(ClientHolder var0, Function1 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = () -> ClientHolder.close$lambda$0((Function0)null);
      }

      var0.close(var1);
   }

   private static final Unit close$lambda$0(Function0 it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit close$lambda$2(ClientHolder this$0, Object $c) {
      ClientHolder var2 = this$0;

      try {
         int $i$a$_runCatching_ClientHolder$close$2$1_1_36_0 = 0;
         var2.shutdown.invoke($c);
         Object var6 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }

      return Unit.INSTANCE;
   }
}
