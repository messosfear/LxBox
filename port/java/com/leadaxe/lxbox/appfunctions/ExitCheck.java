package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.AppFunctionSerializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AppFunctionSerializable(
   isDescribedByKDoc = true
)
public final class ExitCheck {
   @NotNull
   private final String outcome;
   @NotNull
   private final String country;
   @NotNull
   private final String ip;
   @NotNull
   private final String exit;
   @NotNull
   private final String error;

   public ExitCheck(@NotNull String outcome, @NotNull String country, @NotNull String ip, @NotNull String exit, @NotNull String error) {

super();
      Intrinsics.checkNotNullParameter(outcome, "outcome");
      Intrinsics.checkNotNullParameter(country, "country");
      Intrinsics.checkNotNullParameter(ip, "ip");
      Intrinsics.checkNotNullParameter(exit, "exit");
      Intrinsics.checkNotNullParameter(error, "error");

      this.outcome = outcome;
      this.country = country;
      this.ip = ip;
      this.exit = exit;
      this.error = error;
   }

   @NotNull
   public final String getOutcome() {
      return this.outcome;
   }

   @NotNull
   public final String getCountry() {
      return this.country;
   }

   @NotNull
   public final String getIp() {
      return this.ip;
   }

   @NotNull
   public final String getExit() {
      return this.exit;
   }

   @NotNull
   public final String getError() {
      return this.error;
   }

   @NotNull
   public final String component1() {
      return this.outcome;
   }

   @NotNull
   public final String component2() {
      return this.country;
   }

   @NotNull
   public final String component3() {
      return this.ip;
   }

   @NotNull
   public final String component4() {
      return this.exit;
   }

   @NotNull
   public final String component5() {
      return this.error;
   }

   @NotNull
   public final ExitCheck copy(@NotNull String outcome, @NotNull String country, @NotNull String ip, @NotNull String exit, @NotNull String error) {
      Intrinsics.checkNotNullParameter(outcome, "outcome");
      Intrinsics.checkNotNullParameter(country, "country");
      Intrinsics.checkNotNullParameter(ip, "ip");
      Intrinsics.checkNotNullParameter(exit, "exit");
      Intrinsics.checkNotNullParameter(error, "error");
      return new ExitCheck(outcome, country, ip, exit, error);
   }

   // $VF: synthetic method
   public static ExitCheck copy$default(ExitCheck var0, String var1, String var2, String var3, String var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.outcome;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.country;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.ip;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.exit;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.error;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExitCheck(outcome=" + this.outcome + ", country=" + this.country + ", ip=" + this.ip + ", exit=" + this.exit + ", error=" + this.error + ")";
   }

   @Override
   public int hashCode() {
      int result = this.outcome.hashCode();
      result = result * 31 + this.country.hashCode();
      result = result * 31 + this.ip.hashCode();
      result = result * 31 + this.exit.hashCode();
      return result * 31 + this.error.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExitCheck var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.outcome, var2.outcome)) {
         return false;
      } else if (!Intrinsics.areEqual(this.country, var2.country)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ip, var2.ip)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.exit, var2.exit) ? false : Intrinsics.areEqual(this.error, var2.error);
      }
   }
}
