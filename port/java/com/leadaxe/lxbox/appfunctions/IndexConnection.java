package com.leadaxe.lxbox.appfunctions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IndexConnection {
   @NotNull
   private final String id;
   @NotNull
   private final String name;
   @NotNull
   private final String type;
   private final boolean enabled;

   public IndexConnection(@NotNull String id, @NotNull String name, @NotNull String type, boolean enabled) {

super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(type, "type");

      this.id = id;
      this.name = name;
      this.type = type;
      this.enabled = enabled;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getType() {
      return this.type;
   }

   public final boolean getEnabled() {
      return this.enabled;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.type;
   }

   public final boolean component4() {
      return this.enabled;
   }

   @NotNull
   public final IndexConnection copy(@NotNull String id, @NotNull String name, @NotNull String type, boolean enabled) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(type, "type");
      return new IndexConnection(id, name, type, enabled);
   }

   // $VF: synthetic method
   public static IndexConnection copy$default(IndexConnection var0, String var1, String var2, String var3, boolean var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.type;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.enabled;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "IndexConnection(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", enabled=" + this.enabled + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.type.hashCode();
      return result * 31 + Boolean.hashCode(this.enabled);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IndexConnection var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.type, var2.type) ? false : this.enabled == var2.enabled;
      }
   }
}
