package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.AppFunctionSerializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AppFunctionSerializable(
   isDescribedByKDoc = true
)
public final class AppMatch {
   @NotNull
   private final String packageName;
   @NotNull
   private final String label;

   public AppMatch(@NotNull String packageName, @NotNull String label) {

super();
      Intrinsics.checkNotNullParameter(packageName, "packageName");
      Intrinsics.checkNotNullParameter(label, "label");

      this.packageName = packageName;
      this.label = label;
   }

   @NotNull
   public final String getPackageName() {
      return this.packageName;
   }

   @NotNull
   public final String getLabel() {
      return this.label;
   }

   @NotNull
   public final String component1() {
      return this.packageName;
   }

   @NotNull
   public final String component2() {
      return this.label;
   }

   @NotNull
   public final AppMatch copy(@NotNull String packageName, @NotNull String label) {
      Intrinsics.checkNotNullParameter(packageName, "packageName");
      Intrinsics.checkNotNullParameter(label, "label");
      return new AppMatch(packageName, label);
   }

   // $VF: synthetic method
   public static AppMatch copy$default(AppMatch var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.packageName;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.label;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "AppMatch(packageName=" + this.packageName + ", label=" + this.label + ")";
   }

   @Override
   public int hashCode() {
      int result = this.packageName.hashCode();
      return result * 31 + this.label.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AppMatch var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.packageName, var2.packageName) ? false : Intrinsics.areEqual(this.label, var2.label);
      }
   }
}
