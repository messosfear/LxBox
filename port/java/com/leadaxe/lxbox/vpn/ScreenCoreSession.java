package com.leadaxe.lxbox.vpn;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nScreenCoreSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenCoreSession.kt\ncom/leadaxe/lxbox/vpn/ScreenCoreSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class ScreenCoreSession {
   @NotNull
   public static final ScreenCoreSession INSTANCE = new ScreenCoreSession();
   private static volatile long closingStart = -1L;
   @NotNull
   private static final ClientHolder<BoxCommandClient> holder = new ClientHolder<>(
      ScreenCoreSession::holder$lambda$0, ScreenCoreSession::holder$lambda$1, (p0) -> ScreenCoreSession.holder$lambda$2(p0)
   );

   private ScreenCoreSession() {
   }

   @Nullable
   public final BoxCommandClient getClient() {
      return holder.getClient();
   }

   @Nullable
   public final BoxCommandClient ensure() {
      return holder.ensure();
   }

   public final void closeForCoreStop() {
      closingStart = TunnelState.INSTANCE.getStartedElapsedMs();
      ClientHolder.close$default(holder, null, 1, null);
   }

   public final void closeOffThread() {
      holder.close((p0) -> ScreenCoreSession.closeOffThread$lambda$0(p0));
   }

   private static final Unit holder$lambda$1$0(String text) {
      Intrinsics.checkNotNullParameter(text, "text");
      BoxService.Companion.appLogWarning(text);
      return Unit.INSTANCE;
   }

   private static final boolean holder$lambda$0() {
      TunnelState.Snapshot s = TunnelState.INSTANCE.getSnapshot();
      return s.getStatus() == VpnStatus.Started && s.getStartedElapsedMs() != closingStart && UiPresence.INSTANCE.isAttached();
   }

   private static final BoxCommandClient holder$lambda$1() {
      BoxCommandClient var0 = new BoxCommandClient((p0) -> ScreenCoreSession.holder$lambda$1$0(p0));
      int $i$a$_also_ScreenCoreSession$holder$2$2_1_78_0 = 0;
      var0.startStatus();
      return var0;
   }

   private static final Unit holder$lambda$2(BoxCommandClient it) {
      Intrinsics.checkNotNullParameter(it, "it");
      it.shutdownAll();
      return Unit.INSTANCE;
   }

   private static final void closeOffThread$lambda$0$0(Function0 $tmp0) {
      $tmp0.invoke();
   }

   private static final Unit closeOffThread$lambda$0(Function0 task) {
      Intrinsics.checkNotNullParameter(task, "task");
      Thread var1 = new Thread((p0) -> ScreenCoreSession.closeOffThread$lambda$0$0(p0), "lxbox-cc-close");
      int $i$a$_apply_ScreenCoreSession$closeOffThread$1$1_1_97_0 = 0;
      var1.setDaemon(true);
      var1.start();
      return Unit.INSTANCE;
   }
}
