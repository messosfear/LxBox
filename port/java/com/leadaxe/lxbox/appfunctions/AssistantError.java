package com.leadaxe.lxbox.appfunctions;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class AssistantError extends Exception {
   @NotNull
   public static final AssistantError.Companion Companion = new AssistantError.Companion(null);
   @NotNull
   private final String code;
   @NotNull
   public static final String VPN_OFF = "vpn_off";
   @NotNull
   public static final String NOT_FOUND = "not_found";
   @NotNull
   public static final String BUSY = "busy";
   @NotNull
   public static final String INVALID_ARGUMENT = "invalid_argument";
   @NotNull
   public static final String CORE_ERROR = "core_error";
   @NotNull
   public static final String APP_NOT_OPEN = "app_not_open";

   public AssistantError(@NotNull String code, @NotNull String message) {

super(message);
      Intrinsics.checkNotNullParameter(code, "code");
      Intrinsics.checkNotNullParameter(message, "message");

      this.code = code;
   }

   @NotNull
   public final String getCode() {
      return this.code;
   }

      public static final class Companion {
      private Companion() {
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
