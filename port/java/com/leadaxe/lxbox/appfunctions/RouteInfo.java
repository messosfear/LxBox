package com.leadaxe.lxbox.appfunctions;

import androidx.appfunctions.AppFunctionSerializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AppFunctionSerializable(
   isDescribedByKDoc = true
)
public final class RouteInfo {
   @NotNull
   private final String direction;
   @NotNull
   private final String exit;
   private final boolean direct;
   private final boolean blocked;

   public RouteInfo(@NotNull String direction, @NotNull String exit, boolean direct, boolean blocked) {

super();
      Intrinsics.checkNotNullParameter(direction, "direction");
      Intrinsics.checkNotNullParameter(exit, "exit");

      this.direction = direction;
      this.exit = exit;
      this.direct = direct;
      this.blocked = blocked;
   }

   @NotNull
   public final String getDirection() {
      return this.direction;
   }

   @NotNull
   public final String getExit() {
      return this.exit;
   }

   public final boolean getDirect() {
      return this.direct;
   }

   public final boolean getBlocked() {
      return this.blocked;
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
      return this.direct;
   }

   public final boolean component4() {
      return this.blocked;
   }

   @NotNull
   public final RouteInfo copy(@NotNull String direction, @NotNull String exit, boolean direct, boolean blocked) {
      Intrinsics.checkNotNullParameter(direction, "direction");
      Intrinsics.checkNotNullParameter(exit, "exit");
      return new RouteInfo(direction, exit, direct, blocked);
   }

   // $VF: synthetic method
   public static RouteInfo copy$default(RouteInfo var0, String var1, String var2, boolean var3, boolean var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.direction;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.exit;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.direct;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.blocked;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "RouteInfo(direction=" + this.direction + ", exit=" + this.exit + ", direct=" + this.direct + ", blocked=" + this.blocked + ")";
   }

   @Override
   public int hashCode() {
      int result = this.direction.hashCode();
      result = result * 31 + this.exit.hashCode();
      result = result * 31 + Boolean.hashCode(this.direct);
      return result * 31 + Boolean.hashCode(this.blocked);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RouteInfo var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.direction, var2.direction)) {
         return false;
      } else if (!Intrinsics.areEqual(this.exit, var2.exit)) {
         return false;
      } else {
         return this.direct != var2.direct ? false : this.blocked == var2.blocked;
      }
   }
}
