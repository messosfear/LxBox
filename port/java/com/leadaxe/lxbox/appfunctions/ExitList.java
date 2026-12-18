package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.AppFunctionSerializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AppFunctionSerializable(
   isDescribedByKDoc = true
)
public final class ExitList {
   @NotNull
   private final String direction;
   @NotNull
   private final List<String> exits;
   private final int total;
   private final boolean truncated;

   public ExitList(@NotNull String direction, @NotNull List<String> exits, int total, boolean truncated) {

super();
      Intrinsics.checkNotNullParameter(direction, "direction");
      Intrinsics.checkNotNullParameter(exits, "exits");

      this.direction = direction;
      this.exits = exits;
      this.total = total;
      this.truncated = truncated;
   }

   @NotNull
   public final String getDirection() {
      return this.direction;
   }

   @NotNull
   public final List<String> getExits() {
      return this.exits;
   }

   public final int getTotal() {
      return this.total;
   }

   public final boolean getTruncated() {
      return this.truncated;
   }

   @NotNull
   public final String component1() {
      return this.direction;
   }

   @NotNull
   public final List<String> component2() {
      return this.exits;
   }

   public final int component3() {
      return this.total;
   }

   public final boolean component4() {
      return this.truncated;
   }

   @NotNull
   public final ExitList copy(@NotNull String direction, @NotNull List<String> exits, int total, boolean truncated) {
      Intrinsics.checkNotNullParameter(direction, "direction");
      Intrinsics.checkNotNullParameter(exits, "exits");
      return new ExitList(direction, exits, total, truncated);
   }

   // $VF: synthetic method
   public static ExitList copy$default(ExitList var0, String var1, List var2, int var3, boolean var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.direction;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.exits;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.total;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.truncated;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExitList(direction=" + this.direction + ", exits=" + this.exits + ", total=" + this.total + ", truncated=" + this.truncated + ")";
   }

   @Override
   public int hashCode() {
      int result = this.direction.hashCode();
      result = result * 31 + this.exits.hashCode();
      result = result * 31 + Integer.hashCode(this.total);
      return result * 31 + Boolean.hashCode(this.truncated);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExitList var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.direction, var2.direction)) {
         return false;
      } else if (!Intrinsics.areEqual(this.exits, var2.exits)) {
         return false;
      } else {
         return this.total != var2.total ? false : this.truncated == var2.truncated;
      }
   }
}
