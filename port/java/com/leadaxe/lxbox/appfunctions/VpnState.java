package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.AppFunctionSerializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AppFunctionSerializable(
   isDescribedByKDoc = true
)
public final class VpnState {
   @NotNull
   private final String status;

   public VpnState(@NotNull String status) {

super();
      Intrinsics.checkNotNullParameter(status, "status");

      this.status = status;
   }

   @NotNull
   public final String getStatus() {
      return this.status;
   }

   @NotNull
   public final String component1() {
      return this.status;
   }

   @NotNull
   public final VpnState copy(@NotNull String status) {
      Intrinsics.checkNotNullParameter(status, "status");
      return new VpnState(status);
   }

   // $VF: synthetic method
   public static VpnState copy$default(VpnState var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.status;
      }

      return var0.copy(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "VpnState(status=" + this.status + ")";
   }

   @Override
   public int hashCode() {
      return this.status.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof VpnState var2) ? false : Intrinsics.areEqual(this.status, var2.status);
      }
   }
}
