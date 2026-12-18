package com.leadaxe.lxbox.vpn;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoreSession {
   @NotNull
   public static final CoreSession INSTANCE = new CoreSession();
   @Nullable
   private static volatile ServiceCommandClient client;

   private CoreSession() {
   }

   @Nullable
   public final ServiceCommandClient getClient() {
      return client;
   }

   public final boolean isUp() {
      return client != null;
   }

   public final void open$app_debug(@NotNull ServiceCommandClient cc) {
      Intrinsics.checkNotNullParameter(cc, "cc");
      client = cc;
   }

   public final void close$app_debug() {
      client = null;
   }
}
