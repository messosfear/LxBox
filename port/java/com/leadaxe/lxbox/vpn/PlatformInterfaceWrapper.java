package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build.VERSION;
import android.system.OsConstants;
import android.util.Log;
import io.nekohasekai.libbox.BridgeOptions;
import io.nekohasekai.libbox.BridgeSession;
import io.nekohasekai.libbox.ConnectionOwner;
import io.nekohasekai.libbox.InterfaceUpdateListener;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.LocalDNSTransport;
import io.nekohasekai.libbox.NeighborUpdateListener;
import io.nekohasekai.libbox.NetworkInterfaceIterator;
import io.nekohasekai.libbox.PlatformInterface;
import io.nekohasekai.libbox.PlatformUser;
import io.nekohasekai.libbox.ShellSession;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.TunOptions;
import io.nekohasekai.libbox.WIFIState;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nPlatformInterfaceWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformInterfaceWrapper.kt\ncom/leadaxe/lxbox/vpn/PlatformInterfaceWrapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,300:1\n1#2:301\n1#2:313\n1642#3,10:302\n1915#3:312\n1916#3:314\n1652#3:315\n1586#3:316\n1661#3,3:317\n*S KotlinDebug\n*F\n+ 1 PlatformInterfaceWrapper.kt\ncom/leadaxe/lxbox/vpn/PlatformInterfaceWrapper\n*L\n120#1:313\n120#1:302,10\n120#1:312\n120#1:314\n120#1:315\n129#1:316\n129#1:317,3\n*E\n"})
public interface PlatformInterfaceWrapper extends PlatformInterface {
   @Nullable
   default LocalDNSTransport localDNSTransport() {
      return LocalResolver.INSTANCE;
   }

   default boolean usePlatformAutoDetectInterfaceControl() {
      return true;
   }

   default void autoDetectInterfaceControl(int fd) {
   }

   default int openTun(@NotNull TunOptions options) {
      Intrinsics.checkNotNullParameter(options, "options");
      throw new IllegalStateException("invalid argument".toString());
   }

   @NotNull
   default ConnectionOwner findConnectionOwner(
      int ipProtocol, @NotNull String sourceAddress, int sourcePort, @NotNull String destinationAddress, int destinationPort
   ) {
      Intrinsics.checkNotNullParameter(sourceAddress, "sourceAddress");
      Intrinsics.checkNotNullParameter(destinationAddress, "destinationAddress");

      int packages;
      try {
         packages = VERSION.SDK_INT >= 29
            ? BoxApplication.Companion
               .getConnectivity()
               .getConnectionOwnerUid(ipProtocol, new InetSocketAddress(sourceAddress, sourcePort), new InetSocketAddress(destinationAddress, destinationPort))
            : Libbox.findConnectionOwner(ipProtocol, sourceAddress, sourcePort, destinationAddress, destinationPort).getUserId();
      } catch (Exception var11) {
         Log.w("PIW", "findConnectionOwner: getConnectionOwnerUid failed: " + var11.getMessage());
         packages = -1;
      }

      int uid = packages;
      if (packages == -1) {
         ConnectionOwner var14 = new ConnectionOwner();
         int $i$a$_apply_PlatformInterfaceWrapper$findConnectionOwner$1_1_65_0 = 0;
         var14.setUserId(-1);
         return var14;
      } else {
         List var8;
         try {
            List var16;
            label36: {
               String[] var10000 = BoxApplication.Companion.getPackageManager().getPackagesForUid(uid);
               if (var10000 != null) {
                  var16 = ArraysKt.toList(var10000);
                  if (var16 != null) {
                     break label36;
                  }
               }

               var16 = CollectionsKt.emptyList();
            }

            var8 = var16;
         } catch (Exception var12) {
            Log.w("PIW", "findConnectionOwner: getPackagesForUid failed: " + var12.getMessage());
            var8 = CollectionsKt.emptyList();
         }

         ConnectionOwner var15 = new ConnectionOwner();
         int $i$a$_apply_PlatformInterfaceWrapper$findConnectionOwner$2_2_77_0 = 0;
         var15.setUserId(packages);
         String var10001 = (String)CollectionsKt.firstOrNull(var8);
         if (var10001 == null) {
            var10001 = "";
         }

         var15.setUserName(var10001);
         var15.setAndroidPackageNames(new PlatformInterfaceWrapper.StringArray(var8.iterator()));
         return var15;
      }
   }

   default void startDefaultInterfaceMonitor(@NotNull InterfaceUpdateListener listener) {
      Intrinsics.checkNotNullParameter(listener, "listener");
      DefaultNetworkMonitor.INSTANCE.setListener(listener);
   }

   default void closeDefaultInterfaceMonitor(@NotNull InterfaceUpdateListener listener) {
      Intrinsics.checkNotNullParameter(listener, "listener");
      DefaultNetworkMonitor.INSTANCE.setListener(null);
   }

   @NotNull
   default NetworkInterfaceIterator getInterfaces() {
      PlatformInterfaceWrapper var1 = this;

      Object $this$getInterfaces_u24lambda_u240_1;
      try {
         $this$getInterfaces_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_PlatformInterfaceWrapper$getInterfaces$1_1_103_0 = 0;
         $this$getInterfaces_u24lambda_u240_1 = (PlatformInterfaceWrapper)KotlinResult.ok($this$getInterfaces_u24lambda_u240_1.buildInterfaces());
      } catch (Throwable var4) {
         $this$getInterfaces_u24lambda_u240_1 = (PlatformInterfaceWrapper)KotlinResult.ok(ResultKt.createFailure(var4));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull($this$getInterfaces_u24lambda_u240_1);
      if (var10000 == null) {
         var10000 = (Throwable)$this$getInterfaces_u24lambda_u240_1;
      } else {
         $this$getInterfaces_u24lambda_u240_1 = var10000;
         int $i$a$_getOrElse_PlatformInterfaceWrapper$getInterfaces$2_2_104_0 = 0;
         Log.w("PIW", "getInterfaces failed, returning empty: " + ((Throwable)$this$getInterfaces_u24lambda_u240_1).getMessage());
         var10000 = this.emptyInterfaceIterator();
      }

      return (NetworkInterfaceIterator)var10000;
   }

   private NetworkInterfaceIterator buildInterfaces() {
      Object $result = null;
      Network[] var10000 = BoxApplication.Companion.getConnectivity().getAllNetworks();
      Intrinsics.checkNotNullExpressionValue(var10000, "getAllNetworks(...)");
      Network[] networks = var10000;
      Enumeration var49 = NetworkInterface.getNetworkInterfaces();
      Intrinsics.checkNotNullExpressionValue(var49, "getNetworkInterfaces(...)");
      ArrayList var50 = Collections.list(var49);
      Intrinsics.checkNotNullExpressionValue(var50, "list(...)");
      List sysInterfaces = var50;
      List result = new ArrayList();
      int var4 = 0;

      for (int var5 = networks.length; var4 < var5; var4++) {
         Network network = networks[var4];
         LinkProperties var51 = BoxApplication.Companion.getConnectivity().getLinkProperties(network);
         if (var51 != null) {
            LinkProperties lp = var51;
            NetworkCapabilities var52 = BoxApplication.Companion.getConnectivity().getNetworkCapabilities(network);
            if (var52 != null) {
               NetworkCapabilities caps = var52;
               Iterable var12 = sysInterfaces;
               Iterator var13 = var12.iterator();

               while (true) {
                  if (var13.hasNext()) {
                     Object var14 = var13.next();
                     NetworkInterface it_2 = (NetworkInterface)var14;
                     int $i$a$_find_PlatformInterfaceWrapper$buildInterfaces$ni$1_2_117_0 = 0;
                     if (!Intrinsics.areEqual(it_2.getName(), lp.getInterfaceName())) {
                        continue;
                     }

                     var10000 = (Network[])var14;
                     break;
                  }

                  var10000 = null;
                  break;
               }

               NetworkInterface var54 = (NetworkInterface)var10000;
               if ((NetworkInterface)var10000 != null) {
                  NetworkInterface ni = var54;
                  io.nekohasekai.libbox.NetworkInterface var11 = new io.nekohasekai.libbox.NetworkInterface();
                  int $i$a$_apply_PlatformInterfaceWrapper$buildInterfaces$box$1_3_118_0 = 0;
                  var11.setName(lp.getInterfaceName());
                  List var10001 = lp.getDnsServers();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getDnsServers(...)");
                  Iterable var37 = var10001;
                  int $i$f$mapNotNull_4_120 = 0;
                  var destination_5 = new ArrayList();
                  int $i$f$mapNotNullTo_5_302 = 0;
                  int $i$f$forEach_6_311 = 0;

                  for (Object element_6 : var37) {
                     int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_7_312_5 = 0;
                     InetAddress it_8 = (InetAddress)element_6;
                     int $i$a$_mapNotNull_PlatformInterfaceWrapper$buildInterfaces$box$1$1_8_311_3 = 0;
                     String var55 = it_8.getHostAddress();
                     if (var55 != null) {
                        Object it_7 = var55;
                        int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_9_313_7 = 0;
                        destination_5.add(it_7);
                     }
                  }

                  Iterator var33 = ((List)destination_5).iterator();
                  var11.setDNSServer(new PlatformInterfaceWrapper.StringArray(var33));
                  var11.setType(caps.hasTransport(1) ? 0 : (caps.hasTransport(0) ? 1 : (caps.hasTransport(3) ? 2 : 3)));
                  var11.setIndex(ni.getIndex());
                  io.nekohasekai.libbox.NetworkInterface var38 = var11;

                  try {
                     int $i$a$_runCatching_PlatformInterfaceWrapper$buildInterfaces$box$1$2_10_128_3 = 0;
                     var38.setMTU(ni.getMTU());
                     Object var42 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var35) {
                     Object var41 = KotlinResult.ok(ResultKt.createFailure(var35));
                  }

                  var10001 = ni.getInterfaceAddresses();
                  Intrinsics.checkNotNullExpressionValue(var10001, "getInterfaceAddresses(...)");
                  var37 = var10001;
                  $i$f$mapNotNull_4_120 = 0;
                  destination_5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var37, 10));
                  $i$f$mapNotNullTo_5_302 = 0;

                  for (Object item_12 : var37) {
                     InterfaceAddress var47 = (InterfaceAddress)item_12;
                     int $i$a$_map_PlatformInterfaceWrapper$buildInterfaces$box$1$3_13_318_3 = 0;
                     Intrinsics.checkNotNull(var47);
                     destination_5.add(PlatformInterfaceWrapperKt.access$toPrefix(var47));
                  }

                  Iterator var34 = ((List)destination_5).iterator();
                  var11.setAddresses(new PlatformInterfaceWrapper.StringArray(var34));
                  int flags_3 = 0;
                  if (caps.hasCapability(12)) {
                     flags_3 = OsConstants.IFF_UP | OsConstants.IFF_RUNNING;
                  }

                  if (ni.isLoopback()) {
                     flags_3 |= OsConstants.IFF_LOOPBACK;
                  }

                  if (ni.isPointToPoint()) {
                     flags_3 |= OsConstants.IFF_POINTOPOINT;
                  }

                  if (ni.supportsMulticast()) {
                     flags_3 |= OsConstants.IFF_MULTICAST;
                  }

                  var11.setFlags(flags_3);
                  var11.setMetered(!caps.hasCapability(11));
                  result.add(var11);
               }
            }
         }
      }

      return new NetworkInterfaceIterator(result) {
         private final Iterator<io.nekohasekai.libbox.NetworkInterface> iter;

         {
            this.iter = $result.iterator();
         }

         public final Iterator<io.nekohasekai.libbox.NetworkInterface> getIter() {
            return this.iter;
         }

         public boolean hasNext() {
            return this.iter.hasNext();
         }

         public io.nekohasekai.libbox.NetworkInterface next() {
            return this.iter.next();
         }
      };
   }

   private NetworkInterfaceIterator emptyInterfaceIterator() {
      return new NetworkInterfaceIterator() {
         public boolean hasNext() {
            return false;
         }

         public io.nekohasekai.libbox.NetworkInterface next() {
            return new io.nekohasekai.libbox.NetworkInterface();
         }
      };
   }

   default boolean underNetworkExtension() {
      return false;
   }

   default boolean includeAllNetworks() {
      return false;
   }

   default void clearDNSCache() {
   }

   @Nullable
   default WIFIState readWIFIState() {
      WifiInfoReader.Result r = WifiInfoReader.INSTANCE.read(BoxApplication.Companion.getApplication());
      WIFIState state = r instanceof WifiInfoReader.Result.Success
         ? new WIFIState(((WifiInfoReader.Result.Success)r).getSsid(), ((WifiInfoReader.Result.Success)r).getBssid())
         : (r instanceof WifiInfoReader.Result.UnknownSsid ? new WIFIState("", "") : null);
      if (state == null) {
         Log.w("PIW", "readWIFIState: null (permission missing / location off / no wifi / runtime error)");
      } else {
         String var10000 = state.getSSID();
         Intrinsics.checkNotNullExpressionValue(var10000, "getSSID(...)");
         if (var10000.length() == 0) {
            Log.w("PIW", "readWIFIState: <unknown ssid> — see WifiInfoReader log for the reason");
         } else {
            Log.d("PIW", "readWIFIState: ssid='" + state.getSSID() + "' bssid='" + state.getBSSID() + "'");
         }
      }

      return state;
   }

   default void registerMyInterface(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
   }

   default boolean usePlatformShell() {
      return false;
   }

   default void checkPlatformShell() {
   }

   @NotNull
   default PlatformUser lookupUser(@NotNull String username) {
      Intrinsics.checkNotNullParameter(username, "username");
      return new PlatformUser();
   }

   @NotNull
   default String lookupSFTPServer() {
      return "";
   }

   @NotNull
   default String readSystemSSHHostKey() {
      return "";
   }

   @NotNull
   default String tailscaleHostname() {
      return "";
   }

   @NotNull
   default ShellSession openShellSession(
      @NotNull PlatformUser user, @NotNull String command, @NotNull StringIterator env, @NotNull String termType, int width, int height
   ) {
      Intrinsics.checkNotNullParameter(user, "user");
      Intrinsics.checkNotNullParameter(command, "command");
      Intrinsics.checkNotNullParameter(env, "env");
      Intrinsics.checkNotNullParameter(termType, "termType");
      throw new UnsupportedOperationException("shell not supported on Android");
   }

   default void startNeighborMonitor(@NotNull NeighborUpdateListener listener) {
      Intrinsics.checkNotNullParameter(listener, "listener");
   }

   default void closeNeighborMonitor(@NotNull NeighborUpdateListener listener) {
      Intrinsics.checkNotNullParameter(listener, "listener");
   }

   default boolean usePlatformBridge() {
      return false;
   }

   default void cancelNotification(@NotNull String identifier, int typeID) {
      Intrinsics.checkNotNullParameter(identifier, "identifier");
   }

   @NotNull
   default BridgeSession createBridge(@NotNull BridgeOptions options) {
      Intrinsics.checkNotNullParameter(options, "options");
      throw new UnsupportedOperationException("platform bridge not used on Android");
   }

      public static final class DefaultImpls {
      @Deprecated
      @Nullable
      public static LocalDNSTransport localDNSTransport(@NotNull PlatformInterfaceWrapper $this) {
         return $this.localDNSTransport();
      }

      @Deprecated
      public static boolean usePlatformAutoDetectInterfaceControl(@NotNull PlatformInterfaceWrapper $this) {
         return $this.usePlatformAutoDetectInterfaceControl();
      }

      @Deprecated
      public static void autoDetectInterfaceControl(@NotNull PlatformInterfaceWrapper $this, int fd) {
         $this.autoDetectInterfaceControl(fd);
      }

      @Deprecated
      public static int openTun(@NotNull PlatformInterfaceWrapper $this, @NotNull TunOptions options) {
         Intrinsics.checkNotNullParameter(options, "options");
         return $this.openTun(options);
      }

      @Deprecated
      @NotNull
      public static ConnectionOwner findConnectionOwner(
         @NotNull PlatformInterfaceWrapper $this,
         int ipProtocol,
         @NotNull String sourceAddress,
         int sourcePort,
         @NotNull String destinationAddress,
         int destinationPort
      ) {
         Intrinsics.checkNotNullParameter(sourceAddress, "sourceAddress");
         Intrinsics.checkNotNullParameter(destinationAddress, "destinationAddress");
         return $this.findConnectionOwner(ipProtocol, sourceAddress, sourcePort, destinationAddress, destinationPort);
      }

      @Deprecated
      public static void startDefaultInterfaceMonitor(@NotNull PlatformInterfaceWrapper $this, @NotNull InterfaceUpdateListener listener) {
         Intrinsics.checkNotNullParameter(listener, "listener");
         $this.startDefaultInterfaceMonitor(listener);
      }

      @Deprecated
      public static void closeDefaultInterfaceMonitor(@NotNull PlatformInterfaceWrapper $this, @NotNull InterfaceUpdateListener listener) {
         Intrinsics.checkNotNullParameter(listener, "listener");
         $this.closeDefaultInterfaceMonitor(listener);
      }

      @Deprecated
      @NotNull
      public static NetworkInterfaceIterator getInterfaces(@NotNull PlatformInterfaceWrapper $this) {
         return $this.getInterfaces();
      }

      @Deprecated
      public static boolean underNetworkExtension(@NotNull PlatformInterfaceWrapper $this) {
         return $this.underNetworkExtension();
      }

      @Deprecated
      public static boolean includeAllNetworks(@NotNull PlatformInterfaceWrapper $this) {
         return $this.includeAllNetworks();
      }

      @Deprecated
      public static void clearDNSCache(@NotNull PlatformInterfaceWrapper $this) {
         $this.clearDNSCache();
      }

      @Deprecated
      @Nullable
      public static WIFIState readWIFIState(@NotNull PlatformInterfaceWrapper $this) {
         return $this.readWIFIState();
      }

      @Deprecated
      public static void registerMyInterface(@NotNull PlatformInterfaceWrapper $this, @NotNull String name) {
         Intrinsics.checkNotNullParameter(name, "name");
         $this.registerMyInterface(name);
      }

      @Deprecated
      public static boolean usePlatformShell(@NotNull PlatformInterfaceWrapper $this) {
         return $this.usePlatformShell();
      }

      @Deprecated
      public static void checkPlatformShell(@NotNull PlatformInterfaceWrapper $this) {
         $this.checkPlatformShell();
      }

      @Deprecated
      @NotNull
      public static PlatformUser lookupUser(@NotNull PlatformInterfaceWrapper $this, @NotNull String username) {
         Intrinsics.checkNotNullParameter(username, "username");
         return $this.lookupUser(username);
      }

      @Deprecated
      @NotNull
      public static String lookupSFTPServer(@NotNull PlatformInterfaceWrapper $this) {
         return $this.lookupSFTPServer();
      }

      @Deprecated
      @NotNull
      public static String readSystemSSHHostKey(@NotNull PlatformInterfaceWrapper $this) {
         return $this.readSystemSSHHostKey();
      }

      @Deprecated
      @NotNull
      public static String tailscaleHostname(@NotNull PlatformInterfaceWrapper $this) {
         return $this.tailscaleHostname();
      }

      @Deprecated
      @NotNull
      public static ShellSession openShellSession(
         @NotNull PlatformInterfaceWrapper $this,
         @NotNull PlatformUser user,
         @NotNull String command,
         @NotNull StringIterator env,
         @NotNull String termType,
         int width,
         int height
      ) {
         Intrinsics.checkNotNullParameter(user, "user");
         Intrinsics.checkNotNullParameter(command, "command");
         Intrinsics.checkNotNullParameter(env, "env");
         Intrinsics.checkNotNullParameter(termType, "termType");
         return $this.openShellSession(user, command, env, termType, width, height);
      }

      @Deprecated
      public static void startNeighborMonitor(@NotNull PlatformInterfaceWrapper $this, @NotNull NeighborUpdateListener listener) {
         Intrinsics.checkNotNullParameter(listener, "listener");
         $this.startNeighborMonitor(listener);
      }

      @Deprecated
      public static void closeNeighborMonitor(@NotNull PlatformInterfaceWrapper $this, @NotNull NeighborUpdateListener listener) {
         Intrinsics.checkNotNullParameter(listener, "listener");
         $this.closeNeighborMonitor(listener);
      }

      @Deprecated
      public static boolean usePlatformBridge(@NotNull PlatformInterfaceWrapper $this) {
         return $this.usePlatformBridge();
      }

      @Deprecated
      public static void cancelNotification(@NotNull PlatformInterfaceWrapper $this, @NotNull String identifier, int typeID) {
         Intrinsics.checkNotNullParameter(identifier, "identifier");
         $this.cancelNotification(identifier, typeID);
      }

      @Deprecated
      @NotNull
      public static BridgeSession createBridge(@NotNull PlatformInterfaceWrapper $this, @NotNull BridgeOptions options) {
         Intrinsics.checkNotNullParameter(options, "options");
         return $this.createBridge(options);
      }
   }

      private static final class StringArray implements StringIterator {
      @NotNull
      private final Iterator<String> iter;

      public StringArray(@NotNull Iterator<String> iter) {

super();
         Intrinsics.checkNotNullParameter(iter, "iter");

         this.iter = iter;
      }

      public boolean hasNext() {
         return this.iter.hasNext();
      }

      @NotNull
      public String next() {
         return this.iter.hasNext() ? this.iter.next() : "";
      }

      public int len() {
         return 0;
      }
   }
}
