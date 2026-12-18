package com.leadaxe.lxbox.appfunctions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ParsedIndex {
   @NotNull
   private final String routeFinal;
   @NotNull
   private final List<IndexDirection> directions;
   @NotNull
   private final List<IndexConnection> connections;
   @NotNull
   private final List<IndexAppRule> appRules;

   public ParsedIndex(
      @NotNull String routeFinal, @NotNull List<IndexDirection> directions, @NotNull List<IndexConnection> connections, @NotNull List<IndexAppRule> appRules
   ) {
      Intrinsics.checkNotNullParameter(routeFinal, "routeFinal");
      Intrinsics.checkNotNullParameter(directions, "directions");
      Intrinsics.checkNotNullParameter(connections, "connections");
      Intrinsics.checkNotNullParameter(appRules, "appRules");
      super();
      this.routeFinal = routeFinal;
      this.directions = directions;
      this.connections = connections;
      this.appRules = appRules;
   }

   @NotNull
   public final String getRouteFinal() {
      return this.routeFinal;
   }

   @NotNull
   public final List<IndexDirection> getDirections() {
      return this.directions;
   }

   @NotNull
   public final List<IndexConnection> getConnections() {
      return this.connections;
   }

   @NotNull
   public final List<IndexAppRule> getAppRules() {
      return this.appRules;
   }

   @NotNull
   public final String component1() {
      return this.routeFinal;
   }

   @NotNull
   public final List<IndexDirection> component2() {
      return this.directions;
   }

   @NotNull
   public final List<IndexConnection> component3() {
      return this.connections;
   }

   @NotNull
   public final List<IndexAppRule> component4() {
      return this.appRules;
   }

   @NotNull
   public final ParsedIndex copy(
      @NotNull String routeFinal, @NotNull List<IndexDirection> directions, @NotNull List<IndexConnection> connections, @NotNull List<IndexAppRule> appRules
   ) {
      Intrinsics.checkNotNullParameter(routeFinal, "routeFinal");
      Intrinsics.checkNotNullParameter(directions, "directions");
      Intrinsics.checkNotNullParameter(connections, "connections");
      Intrinsics.checkNotNullParameter(appRules, "appRules");
      return new ParsedIndex(routeFinal, directions, connections, appRules);
   }

   // $VF: synthetic method
   public static ParsedIndex copy$default(ParsedIndex var0, String var1, List var2, List var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.routeFinal;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.directions;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.connections;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.appRules;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "ParsedIndex(routeFinal="
         + this.routeFinal
         + ", directions="
         + this.directions
         + ", connections="
         + this.connections
         + ", appRules="
         + this.appRules
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.routeFinal.hashCode();
      result = result * 31 + this.directions.hashCode();
      result = result * 31 + this.connections.hashCode();
      return result * 31 + this.appRules.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ParsedIndex var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.routeFinal, var2.routeFinal)) {
         return false;
      } else if (!Intrinsics.areEqual(this.directions, var2.directions)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.connections, var2.connections) ? false : Intrinsics.areEqual(this.appRules, var2.appRules);
      }
   }
}
