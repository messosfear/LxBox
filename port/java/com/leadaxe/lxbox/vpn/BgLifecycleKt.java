package com.leadaxe.lxbox.vpn;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class BgLifecycleKt {
   public static final boolean bgMayExit(@NotNull BgExitState s) {
      Intrinsics.checkNotNullParameter(s, "s");
      return s.getTunnelStopped()
         && !s.getServiceAlive()
         && !s.getUiAttached()
         && s.getNativeWindows() == 0
         && s.getHolds() == 0
         && s.getActiveCalls() == 0
         && !s.getTaildropBusy()
         && !s.getWatchdogPending()
         && !s.getProbeActive()
         && !s.getStartPending()
         && !s.getPendingReplies();
   }

   @NotNull
   public static final List<String> bgExitVeto(@NotNull BgExitState s) {
      Intrinsics.checkNotNullParameter(s, "s");
      List var1 = CollectionsKt.createListBuilder();
      int $i$a$_buildList_BgLifecycleKt$bgExitVeto$1_1_136_0 = 0;
      if (!s.getTunnelStopped()) {
         var1.add("tunnel-not-stopped");
      }

      if (s.getServiceAlive()) {
         var1.add("service-alive");
      }

      if (s.getStartPending()) {
         var1.add("start-pending");
      }

      if (s.getActiveCalls() > 0) {
         var1.add("calls=" + s.getActiveCalls());
      }

      if (s.getPendingReplies()) {
         var1.add("replies-unwritten");
      }

      if (s.getProbeActive()) {
         var1.add("probe");
      }

      if (s.getTaildropBusy()) {
         var1.add("taildrop");
      }

      if (s.getNativeWindows() > 0) {
         var1.add("native-windows=" + s.getNativeWindows());
      }

      if (s.getHolds() > 0) {
         var1.add("holds=" + s.getHolds());
      }

      if (s.getWatchdogPending()) {
         var1.add("vpn-desired");
      }

      return CollectionsKt.build(var1);
   }

   public static final boolean bgMayRecycle(@NotNull BgExitState s, boolean coreLoaded, long coreIdleMs) {
      Intrinsics.checkNotNullParameter(s, "s");
      return coreLoaded
         && s.getUiAttached()
         && coreIdleMs >= 30000L
         && bgMayExit(BgExitState.copy$default(s, false, false, false, 0, 0, 0, false, false, false, false, false, 2043, null));
   }
}
