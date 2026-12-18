package com.leadaxe.lxbox.vpn;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ClipTargets {
   @Nullable
   private final Integer block;
   @NotNull
   private final List<ClipTarget> online;
   @NotNull
   private final List<ClipTarget> all;

   public ClipTargets(@Nullable Integer block, @NotNull List<ClipTarget> online, @NotNull List<ClipTarget> all) {

super();
      Intrinsics.checkNotNullParameter(online, "online");
      Intrinsics.checkNotNullParameter(all, "all");

      this.block = block;
      this.online = online;
      this.all = all;
   }

   @Nullable
   public final Integer getBlock() {
      return this.block;
   }

   @NotNull
   public final List<ClipTarget> getOnline() {
      return this.online;
   }

   @NotNull
   public final List<ClipTarget> getAll() {
      return this.all;
   }
}
