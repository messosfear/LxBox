package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.AppFunctionSerializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AppFunctionSerializable(
   isDescribedByKDoc = true
)
public final class ApiResponse {
   private final int status;
   @NotNull
   private final String body;

   public ApiResponse(int status, @NotNull String body) {

super();
      Intrinsics.checkNotNullParameter(body, "body");

      this.status = status;
      this.body = body;
   }

   public final int getStatus() {
      return this.status;
   }

   @NotNull
   public final String getBody() {
      return this.body;
   }

   public final int component1() {
      return this.status;
   }

   @NotNull
   public final String component2() {
      return this.body;
   }

   @NotNull
   public final ApiResponse copy(int status, @NotNull String body) {
      Intrinsics.checkNotNullParameter(body, "body");
      return new ApiResponse(status, body);
   }

   // $VF: synthetic method
   public static ApiResponse copy$default(ApiResponse var0, int var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.status;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.body;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "ApiResponse(status=" + this.status + ", body=" + this.body + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.status);
      return result * 31 + this.body.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ApiResponse var2)) {
         return false;
      } else {
         return this.status != var2.status ? false : Intrinsics.areEqual(this.body, var2.body);
      }
   }
}
