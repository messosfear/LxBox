package com.leadaxe.lxbox.vpn;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BgError extends Exception {
   @NotNull
   private final String code;

   public BgError(@NotNull String code, @Nullable String message) {

super(message);
      Intrinsics.checkNotNullParameter(code, "code");

      this.code = code;
   }

   @NotNull
   public final String getCode() {
      return this.code;
   }
}
