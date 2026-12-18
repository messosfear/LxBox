package com.leadaxe.lxbox.vpn;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClipTarget {
   @NotNull
   private final String tag;
   @NotNull
   private final String peerId;
   @NotNull
   private final String name;
   private final boolean online;

   public ClipTarget(@NotNull String tag, @NotNull String peerId, @NotNull String name, boolean online) {

super();
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      Intrinsics.checkNotNullParameter(name, "name");

      this.tag = tag;
      this.peerId = peerId;
      this.name = name;
      this.online = online;
   }

   @NotNull
   public final String getTag() {
      return this.tag;
   }

   @NotNull
   public final String getPeerId() {
      return this.peerId;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   public final boolean getOnline() {
      return this.online;
   }

   @NotNull
   public final String component1() {
      return this.tag;
   }

   @NotNull
   public final String component2() {
      return this.peerId;
   }

   @NotNull
   public final String component3() {
      return this.name;
   }

   public final boolean component4() {
      return this.online;
   }

   @NotNull
   public final ClipTarget copy(@NotNull String tag, @NotNull String peerId, @NotNull String name, boolean online) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerId, "peerId");
      Intrinsics.checkNotNullParameter(name, "name");
      return new ClipTarget(tag, peerId, name, online);
   }

   // $VF: synthetic method
   public static ClipTarget copy$default(ClipTarget var0, String var1, String var2, String var3, boolean var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.tag;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.peerId;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.name;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.online;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "ClipTarget(tag=" + this.tag + ", peerId=" + this.peerId + ", name=" + this.name + ", online=" + this.online + ")";
   }

   @Override
   public int hashCode() {
      int result = this.tag.hashCode();
      result = result * 31 + this.peerId.hashCode();
      result = result * 31 + this.name.hashCode();
      return result * 31 + Boolean.hashCode(this.online);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ClipTarget var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.tag, var2.tag)) {
         return false;
      } else if (!Intrinsics.areEqual(this.peerId, var2.peerId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.name, var2.name) ? false : this.online == var2.online;
      }
   }
}
