package com.leadaxe.lxbox.vpn;

import java.net.Inet6Address;
import java.net.InterfaceAddress;

public final class PlatformInterfaceWrapperKt {
   private static final String toPrefix(InterfaceAddress $this$toPrefix) {
      return $this$toPrefix.getAddress() instanceof Inet6Address
         ? Inet6Address.getByAddress($this$toPrefix.getAddress().getAddress()).getHostAddress() + "/" + $this$toPrefix.getNetworkPrefixLength()
         : $this$toPrefix.getAddress().getHostAddress() + "/" + $this$toPrefix.getNetworkPrefixLength();
   }

   // $VF: synthetic method
   public static final String access$toPrefix(InterfaceAddress $receiver) {
      return toPrefix($receiver);
   }
}
