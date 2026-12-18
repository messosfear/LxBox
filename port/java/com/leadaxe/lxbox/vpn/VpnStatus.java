package com.leadaxe.lxbox.vpn;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum VpnStatus {
   Stopped,
   Starting,
   Started,
   Stopping;

   // $VF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($values());

   @NotNull
   public final String getNativeName() {
      return this.name();
   }

   @NotNull
   public static EnumEntries<VpnStatus> getEntries() {
      return $ENTRIES;
   }

   // $VF: synthetic method
   private static final VpnStatus[] $values() {
      return new VpnStatus[]{Stopped, Starting, Started, Stopping};
   }
}
