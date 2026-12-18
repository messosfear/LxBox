package com.leadaxe.lxbox.appfunctions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppRouteResult {
   @NotNull
   private final String target;
   @NotNull
   private final String targetName;
   @NotNull
   private final String ruleName;
   private final boolean conditional;

   public AppRouteResult(@NotNull String target, @NotNull String targetName, @NotNull String ruleName, boolean conditional) {

super();
      Intrinsics.checkNotNullParameter(target, "target");
      Intrinsics.checkNotNullParameter(targetName, "targetName");
      Intrinsics.checkNotNullParameter(ruleName, "ruleName");

      this.target = target;
      this.targetName = targetName;
      this.ruleName = ruleName;
      this.conditional = conditional;
   }

   @NotNull
   public final String getTarget() {
      return this.target;
   }

   @NotNull
   public final String getTargetName() {
      return this.targetName;
   }

   @NotNull
   public final String getRuleName() {
      return this.ruleName;
   }

   public final boolean getConditional() {
      return this.conditional;
   }

   @NotNull
   public final String component1() {
      return this.target;
   }

   @NotNull
   public final String component2() {
      return this.targetName;
   }

   @NotNull
   public final String component3() {
      return this.ruleName;
   }

   public final boolean component4() {
      return this.conditional;
   }

   @NotNull
   public final AppRouteResult copy(@NotNull String target, @NotNull String targetName, @NotNull String ruleName, boolean conditional) {
      Intrinsics.checkNotNullParameter(target, "target");
      Intrinsics.checkNotNullParameter(targetName, "targetName");
      Intrinsics.checkNotNullParameter(ruleName, "ruleName");
      return new AppRouteResult(target, targetName, ruleName, conditional);
   }

   // $VF: synthetic method
   public static AppRouteResult copy$default(AppRouteResult var0, String var1, String var2, String var3, boolean var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.target;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.targetName;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.ruleName;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.conditional;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "AppRouteResult(target="
         + this.target
         + ", targetName="
         + this.targetName
         + ", ruleName="
         + this.ruleName
         + ", conditional="
         + this.conditional
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.target.hashCode();
      result = result * 31 + this.targetName.hashCode();
      result = result * 31 + this.ruleName.hashCode();
      return result * 31 + Boolean.hashCode(this.conditional);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AppRouteResult var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.target, var2.target)) {
         return false;
      } else if (!Intrinsics.areEqual(this.targetName, var2.targetName)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.ruleName, var2.ruleName) ? false : this.conditional == var2.conditional;
      }
   }
}
