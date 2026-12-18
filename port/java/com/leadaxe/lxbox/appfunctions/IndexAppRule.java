package com.leadaxe.lxbox.appfunctions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IndexAppRule {
   @NotNull
   private final String name;
   @NotNull
   private final List<String> packages;
   @NotNull
   private final List<String> packageRegexes;
   @NotNull
   private final String outbound;
   private final boolean conditional;

   public IndexAppRule(
      @NotNull String name, @NotNull List<String> packages, @NotNull List<String> packageRegexes, @NotNull String outbound, boolean conditional
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(packages, "packages");
      Intrinsics.checkNotNullParameter(packageRegexes, "packageRegexes");
      Intrinsics.checkNotNullParameter(outbound, "outbound");
      super();
      this.name = name;
      this.packages = packages;
      this.packageRegexes = packageRegexes;
      this.outbound = outbound;
      this.conditional = conditional;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final List<String> getPackages() {
      return this.packages;
   }

   @NotNull
   public final List<String> getPackageRegexes() {
      return this.packageRegexes;
   }

   @NotNull
   public final String getOutbound() {
      return this.outbound;
   }

   public final boolean getConditional() {
      return this.conditional;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final List<String> component2() {
      return this.packages;
   }

   @NotNull
   public final List<String> component3() {
      return this.packageRegexes;
   }

   @NotNull
   public final String component4() {
      return this.outbound;
   }

   public final boolean component5() {
      return this.conditional;
   }

   @NotNull
   public final IndexAppRule copy(
      @NotNull String name, @NotNull List<String> packages, @NotNull List<String> packageRegexes, @NotNull String outbound, boolean conditional
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(packages, "packages");
      Intrinsics.checkNotNullParameter(packageRegexes, "packageRegexes");
      Intrinsics.checkNotNullParameter(outbound, "outbound");
      return new IndexAppRule(name, packages, packageRegexes, outbound, conditional);
   }

   // $VF: synthetic method
   public static IndexAppRule copy$default(IndexAppRule var0, String var1, List var2, List var3, String var4, boolean var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.packages;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.packageRegexes;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.outbound;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.conditional;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "IndexAppRule(name="
         + this.name
         + ", packages="
         + this.packages
         + ", packageRegexes="
         + this.packageRegexes
         + ", outbound="
         + this.outbound
         + ", conditional="
         + this.conditional
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name.hashCode();
      result = result * 31 + this.packages.hashCode();
      result = result * 31 + this.packageRegexes.hashCode();
      result = result * 31 + this.outbound.hashCode();
      return result * 31 + Boolean.hashCode(this.conditional);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IndexAppRule var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.packages, var2.packages)) {
         return false;
      } else if (!Intrinsics.areEqual(this.packageRegexes, var2.packageRegexes)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.outbound, var2.outbound) ? false : this.conditional == var2.conditional;
      }
   }
}
