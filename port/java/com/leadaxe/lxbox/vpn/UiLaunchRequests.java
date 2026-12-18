package com.leadaxe.lxbox.vpn;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class UiLaunchRequests {
   @NotNull
   public static final UiLaunchRequests INSTANCE = new UiLaunchRequests();
   @Nullable
   private static volatile String openConnectOpenRequest;
   @Nullable
   private static volatile String taildropOpenRequest;

   private UiLaunchRequests() {
   }

   @Nullable
   public final String getOpenConnectOpenRequest() {
      return openConnectOpenRequest;
   }

   public final void setOpenConnectOpenRequest(@Nullable String var1) {
      openConnectOpenRequest = var1;
   }

   @Nullable
   public final String getTaildropOpenRequest() {
      return taildropOpenRequest;
   }

   public final void setTaildropOpenRequest(@Nullable String var1) {
      taildropOpenRequest = var1;
   }
}
