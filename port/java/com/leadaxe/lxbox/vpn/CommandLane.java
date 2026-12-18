package com.leadaxe.lxbox.vpn;

import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CommandLane {
   @NotNull
   public static final CommandLane INSTANCE = new CommandLane();
   @NotNull
   private static final SerialLane lane = new SerialLane("lxbox-cc", 0L, (p0) -> CommandLane.lane$lambda$0(p0), (p0, p1) -> CommandLane.lane$lambda$1(p0, p1), 2, null);
   @Nullable
   private static volatile Function1<? super String, Unit> warningSink;

   private CommandLane() {
   }

   @NotNull
   public final SerialLane getLane() {
      return lane;
   }

   @Nullable
   public final Function1<String, Unit> getWarningSink() {
      return warningSink;
   }

   public final void setWarningSink(@Nullable Function1<? super String, Unit> var1) {
      warningSink = var1;
   }

   private static final Unit lane$lambda$0(String msg) {
      Intrinsics.checkNotNullParameter(msg, "msg");
      Log.e("BoxCommandClient", "[cc §732] " + msg);
      if (warningSink != null) {
         warningSink.invoke("[cc §732] " + msg);
      }

      return Unit.INSTANCE;
   }

   private static final Unit lane$lambda$1(String label, Throwable t) {
      Intrinsics.checkNotNullParameter(label, "label");
      Intrinsics.checkNotNullParameter(t, "t");
      Log.w("BoxCommandClient", "[cc §732] " + label + " failed: " + t.getMessage());
      return Unit.INSTANCE;
   }
}
