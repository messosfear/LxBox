package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.AppFunctionSerializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AppFunctionSerializable(
   isDescribedByKDoc = true
)
public final class UrlCheckReport {
   @NotNull
   private final String outcome;
   @NotNull
   private final String failedStage;
   @NotNull
   private final String error;
   private final int httpStatus;
   private final int elapsedMs;
   @NotNull
   private final RouteInfo route;
   @NotNull
   private final List<String> findings;
   @NotNull
   private final String advice;

   public UrlCheckReport(
      @NotNull String outcome,
      @NotNull String failedStage,
      @NotNull String error,
      int httpStatus,
      int elapsedMs,
      @NotNull RouteInfo route,
      @NotNull List<String> findings,
      @NotNull String advice
   ) {
      Intrinsics.checkNotNullParameter(outcome, "outcome");
      Intrinsics.checkNotNullParameter(failedStage, "failedStage");
      Intrinsics.checkNotNullParameter(error, "error");
      Intrinsics.checkNotNullParameter(route, "route");
      Intrinsics.checkNotNullParameter(findings, "findings");
      Intrinsics.checkNotNullParameter(advice, "advice");
      super();
      this.outcome = outcome;
      this.failedStage = failedStage;
      this.error = error;
      this.httpStatus = httpStatus;
      this.elapsedMs = elapsedMs;
      this.route = route;
      this.findings = findings;
      this.advice = advice;
   }

   @NotNull
   public final String getOutcome() {
      return this.outcome;
   }

   @NotNull
   public final String getFailedStage() {
      return this.failedStage;
   }

   @NotNull
   public final String getError() {
      return this.error;
   }

   public final int getHttpStatus() {
      return this.httpStatus;
   }

   public final int getElapsedMs() {
      return this.elapsedMs;
   }

   @NotNull
   public final RouteInfo getRoute() {
      return this.route;
   }

   @NotNull
   public final List<String> getFindings() {
      return this.findings;
   }

   @NotNull
   public final String getAdvice() {
      return this.advice;
   }

   @NotNull
   public final String component1() {
      return this.outcome;
   }

   @NotNull
   public final String component2() {
      return this.failedStage;
   }

   @NotNull
   public final String component3() {
      return this.error;
   }

   public final int component4() {
      return this.httpStatus;
   }

   public final int component5() {
      return this.elapsedMs;
   }

   @NotNull
   public final RouteInfo component6() {
      return this.route;
   }

   @NotNull
   public final List<String> component7() {
      return this.findings;
   }

   @NotNull
   public final String component8() {
      return this.advice;
   }

   @NotNull
   public final UrlCheckReport copy(
      @NotNull String outcome,
      @NotNull String failedStage,
      @NotNull String error,
      int httpStatus,
      int elapsedMs,
      @NotNull RouteInfo route,
      @NotNull List<String> findings,
      @NotNull String advice
   ) {
      Intrinsics.checkNotNullParameter(outcome, "outcome");
      Intrinsics.checkNotNullParameter(failedStage, "failedStage");
      Intrinsics.checkNotNullParameter(error, "error");
      Intrinsics.checkNotNullParameter(route, "route");
      Intrinsics.checkNotNullParameter(findings, "findings");
      Intrinsics.checkNotNullParameter(advice, "advice");
      return new UrlCheckReport(outcome, failedStage, error, httpStatus, elapsedMs, route, findings, advice);
   }

   // $VF: synthetic method
   public static UrlCheckReport copy$default(
      UrlCheckReport var0, String var1, String var2, String var3, int var4, int var5, RouteInfo var6, List var7, String var8, int var9, Object var10
   ) {
      if ((var9 & 1) != 0) {
         var1 = var0.outcome;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.failedStage;
      }

      if ((var9 & 4) != 0) {
         var3 = var0.error;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.httpStatus;
      }

      if ((var9 & 16) != 0) {
         var5 = var0.elapsedMs;
      }

      if ((var9 & 32) != 0) {
         var6 = var0.route;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.findings;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.advice;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @NotNull
   @Override
   public String toString() {
      return "UrlCheckReport(outcome="
         + this.outcome
         + ", failedStage="
         + this.failedStage
         + ", error="
         + this.error
         + ", httpStatus="
         + this.httpStatus
         + ", elapsedMs="
         + this.elapsedMs
         + ", route="
         + this.route
         + ", findings="
         + this.findings
         + ", advice="
         + this.advice
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.outcome.hashCode();
      result = result * 31 + this.failedStage.hashCode();
      result = result * 31 + this.error.hashCode();
      result = result * 31 + Integer.hashCode(this.httpStatus);
      result = result * 31 + Integer.hashCode(this.elapsedMs);
      result = result * 31 + this.route.hashCode();
      result = result * 31 + this.findings.hashCode();
      return result * 31 + this.advice.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UrlCheckReport var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.outcome, var2.outcome)) {
         return false;
      } else if (!Intrinsics.areEqual(this.failedStage, var2.failedStage)) {
         return false;
      } else if (!Intrinsics.areEqual(this.error, var2.error)) {
         return false;
      } else if (this.httpStatus != var2.httpStatus) {
         return false;
      } else if (this.elapsedMs != var2.elapsedMs) {
         return false;
      } else if (!Intrinsics.areEqual(this.route, var2.route)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.findings, var2.findings) ? false : Intrinsics.areEqual(this.advice, var2.advice);
      }
   }
}
