package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.AppFunctionSerializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AppFunctionSerializable(
   isDescribedByKDoc = true
)
public final class ExitSelection {
   @NotNull
   private final String direction;
   @NotNull
   private final String exit;
   private final boolean changed;

   public ExitSelection(@NotNull String direction, @NotNull String exit, boolean changed) {

super();
      Intrinsics.checkNotNullParameter(direction, "direction");
      Intrinsics.checkNotNullParameter(exit, "exit");

      this.direction = direction;
      this.exit = exit;
      this.changed = changed;
   }

   @NotNull
   public final String getDirection() {
      return this.direction;
   }

   @NotNull
   public final String getExit() {
      return this.exit;
   }

   public final boolean getChanged() {
      return this.changed;
   }

   @NotNull
   public final String component1() {
      return this.direction;
   }

   @NotNull
   public final String component2() {
      return this.exit;
   }

   public final boolean component3() {
      return this.changed;
   }

   @NotNull
   public final ExitSelection copy(@NotNull String direction, @NotNull String exit, boolean changed) {
      Intrinsics.checkNotNullParameter(direction, "direction");
      Intrinsics.checkNotNullParameter(exit, "exit");
      return new ExitSelection(direction, exit, changed);
   }

   // $VF: synthetic method
   public static ExitSelection copy$default(ExitSelection var0, String var1, String var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.direction;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.exit;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.changed;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExitSelection(direction=" + this.direction + ", exit=" + this.exit + ", changed=" + this.changed + ")";
   }

   @Override
   public int hashCode() {
      int result = this.direction.hashCode();
      result = result * 31 + this.exit.hashCode();
      return result * 31 + Boolean.hashCode(this.changed);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExitSelection var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.direction, var2.direction)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.exit, var2.exit) ? false : this.changed == var2.changed;
      }
   }
}
