package com.leadaxe.lxbox.appfunctions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IndexDirection {
   @NotNull
   private final String tag;
   @NotNull
   private final String name;
   private final boolean enabled;
   @NotNull
   private final List<String> exits;

   public IndexDirection(@NotNull String tag, @NotNull String name, boolean enabled, @NotNull List<String> exits) {

super();
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(exits, "exits");

      this.tag = tag;
      this.name = name;
      this.enabled = enabled;
      this.exits = exits;
   }

   @NotNull
   public final String getTag() {
      return this.tag;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   public final boolean getEnabled() {
      return this.enabled;
   }

   @NotNull
   public final List<String> getExits() {
      return this.exits;
   }

   @NotNull
   public final String component1() {
      return this.tag;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   public final boolean component3() {
      return this.enabled;
   }

   @NotNull
   public final List<String> component4() {
      return this.exits;
   }

   @NotNull
   public final IndexDirection copy(@NotNull String tag, @NotNull String name, boolean enabled, @NotNull List<String> exits) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(exits, "exits");
      return new IndexDirection(tag, name, enabled, exits);
   }

   // $VF: synthetic method
   public static IndexDirection copy$default(IndexDirection var0, String var1, String var2, boolean var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.tag;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.enabled;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.exits;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "IndexDirection(tag=" + this.tag + ", name=" + this.name + ", enabled=" + this.enabled + ", exits=" + this.exits + ")";
   }

   @Override
   public int hashCode() {
      int result = this.tag.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + Boolean.hashCode(this.enabled);
      return result * 31 + this.exits.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IndexDirection var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.tag, var2.tag)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else {
         return this.enabled != var2.enabled ? false : Intrinsics.areEqual(this.exits, var2.exits);
      }
   }
}
