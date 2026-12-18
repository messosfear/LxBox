package com.leadaxe.lxbox.appfunctions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ExitFilterResult {
   @NotNull
   private final List<String> exits;
   private final int total;
   private final boolean truncated;

   public ExitFilterResult(@NotNull List<String> exits, int total, boolean truncated) {

super();
      Intrinsics.checkNotNullParameter(exits, "exits");

      this.exits = exits;
      this.total = total;
      this.truncated = truncated;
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
   public final List<String> component1() {
      return this.exits;
   }

   public final int component2() {
      return this.total;
   }

   public final boolean component3() {
      return this.truncated;
   }

   @NotNull
   public final ExitFilterResult copy(@NotNull List<String> exits, int total, boolean truncated) {
      Intrinsics.checkNotNullParameter(exits, "exits");
      return new ExitFilterResult(exits, total, truncated);
   }

   // $VF: synthetic method
   public static ExitFilterResult copy$default(ExitFilterResult var0, List var1, int var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.exits;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.total;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.truncated;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExitFilterResult(exits=" + this.exits + ", total=" + this.total + ", truncated=" + this.truncated + ")";
   }

   @Override
   public int hashCode() {
      int result = this.exits.hashCode();
      result = result * 31 + Integer.hashCode(this.total);
      return result * 31 + Boolean.hashCode(this.truncated);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExitFilterResult var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.exits, var2.exits)) {
         return false;
      } else {
         return this.total != var2.total ? false : this.truncated == var2.truncated;
      }
   }
}
