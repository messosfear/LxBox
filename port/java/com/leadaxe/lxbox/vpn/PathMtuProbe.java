package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructPollfd;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nPathMtuProbe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathMtuProbe.kt\ncom/leadaxe/lxbox/vpn/PathMtuProbe\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1401#2,2:252\n1401#2,2:255\n1#3:254\n*S KotlinDebug\n*F\n+ 1 PathMtuProbe.kt\ncom/leadaxe/lxbox/vpn/PathMtuProbe\n*L\n93#1:252,2\n134#1:255,2\n*E\n"})
public final class PathMtuProbe {
   @NotNull
   public static final PathMtuProbe INSTANCE = new PathMtuProbe();
   @NotNull
   public static final String CHANNEL = "com.leadaxe.lxbox/path_mtu";
   private static final int IP_MTU_DISCOVER = 10;
   private static final int IP_PMTUDISC_DO = 2;
   private static final int IP_PMTUDISC_PROBE = 3;
   private static final int IPV6_MTU_DISCOVER = 23;
   private static final int IPV6_PMTUDISC_DO = 2;
   private static final int IPV6_PMTUDISC_PROBE = 3;
   private static final int IPV6_DONTFRAG = 62;
   private static final int ICMP_ECHO_REQUEST = 8;
   private static final int ICMP_ECHO_REPLY = 0;
   private static final int ICMPV6_ECHO_REQUEST = 128;
   private static final int ICMPV6_ECHO_REPLY = 129;
   private static final int HDR_V4 = 28;
   private static final int HDR_V6 = 48;

   private PathMtuProbe() {
   }

   public final void attach(@NotNull Context ctx, @NotNull MethodChannel channel) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(channel, "channel");
      Context app = ctx.getApplicationContext();
      channel.setMethodCallHandler((p0, p1, p2) -> PathMtuProbe.attach$lambda$0(p0, p1, p2));
   }

   @NotNull
   public final Map<String, Object> network() {
      try {
         Network var5 = this.physicalNetwork();
         if (var5 == null) {
            throw new BgError("no_network", "no physical network");
         } else {
            Network net = var5;
            return this.describe(net);
         }
      } catch (BgError var3) {
         throw var3;
      } catch (Throwable var4) {
         BgError var10000;
         String var10003 = var4.getMessage();
         if (var10003 == null) {
            var10003 = var4.toString();
         }

         var10000 = new BgError("error", var10003);
         throw var10000;
      }
   }

   @Nullable
   public final String resolve(@NotNull String host) {
      Intrinsics.checkNotNullParameter(host, "host");

      try {
         Network var14 = this.physicalNetwork();
         if (var14 == null) {
            throw new BgError("no_network", "no physical network");
         } else {
            Network net = var14;
            InetAddress[] all = net.getAllByName(host);
            Intrinsics.checkNotNull(all);
            Object[] $this$firstOrNull_1 = all;
            int $i$f$firstOrNull_1_93 = 0;
            int var7 = 0;
            int var8 = all.length;

            while (true) {
               if (var7 >= var8) {
                  var14 = null;
                  break;
               }

               Object element_1 = $this$firstOrNull_1[var7];
               int $i$a$_firstOrNull_PathMtuProbe$resolve$pick$1_2_252_0 = 0;
               if (element_1 instanceof Inet4Address) {
                  var14 = (Network)element_1;
                  break;
               }

               var7++;
            }

            if (var14 == null) {
               var14 = (InetAddress)ArraysKt.firstOrNull(all);
               if (var14 == null) {
                  throw new BgError("resolve", "no address for " + host);
               }
            }

            InetAddress pick = (InetAddress)var14;
            return pick.getHostAddress();
         }
      } catch (BgError var12) {
         throw var12;
      } catch (Throwable var13) {
         BgError var10000;
         String var10003 = var13.getMessage();
         if (var10003 == null) {
            var10003 = var13.toString();
         }

         var10000 = new BgError("resolve", var10003);
         throw var10000;
      }
   }

   @NotNull
   public final Map<String, Object> probeCall(@NotNull String ip, int size, int timeoutMs, int seq) {
      Intrinsics.checkNotNullParameter(ip, "ip");

      Map net;
      try {
         Network var10000 = this.physicalNetwork();
         if (var10000 == null) {
            throw new BgError("no_network", "no physical network");
         }

         Network netx = var10000;
         net = this.probe(netx, ip, size, timeoutMs, seq);
      } catch (BgError var8) {
         throw var8;
      } catch (Throwable var9) {
         Pair[] var7 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("rtt_ms", 0), null};
         String var10003 = var9.getMessage();
         if (var10003 == null) {
            var10003 = var9.toString();
         }

         var7[2] = TuplesKt.to("error", var10003);
         net = MapsKt.mapOf(var7);
      }

      return net;
   }

   private final ConnectivityManager getConnectivity() {
      return BoxApplication.Companion.getConnectivity();
   }

   private final boolean isPhysical(Network net) {
      NetworkCapabilities var10000 = this.getConnectivity().getNetworkCapabilities(net);
      if (var10000 == null) {
         return false;
      } else {
         NetworkCapabilities caps = var10000;
         return caps.hasCapability(12) && !caps.hasTransport(4);
      }
   }

   private final Network physicalNetwork() {
      if (BoxVpnService.Companion.getLive() != null) {
         Network var10000 = DefaultNetworkMonitor.INSTANCE.getDefaultNetwork();
         if (var10000 != null) {
            Network it_1 = var10000;
            int $i$a$_let_PathMtuProbe$physicalNetwork$1_1_127_0 = 0;
            if (INSTANCE.isPhysical(it_1)) {
               return it_1;
            }
         }
      }

      if (VERSION.SDK_INT >= 23) {
         Network var13 = this.getConnectivity().getActiveNetwork();
         if (var13 != null) {
            Network it_2 = var13;
            int $i$a$_let_PathMtuProbe$physicalNetwork$2_2_130_0 = 0;
            if (INSTANCE.isPhysical(it_2)) {
               return it_2;
            }
         }
      }

      Network var14 = this.getConnectivity().getAllNetworks();
      Intrinsics.checkNotNullExpressionValue(var14, "getAllNetworks(...)");
      Network[] all = var14;
      Object[] $this$firstOrNull_3 = all;
      int $i$f$firstOrNull_3_134 = 0;
      int var12 = 0;
      int var5 = all.length;

      while (true) {
         if (var12 >= var5) {
            var14 = null;
            break;
         }

         Object element_3 = $this$firstOrNull_3[var12];
         int $i$a$_firstOrNull_PathMtuProbe$physicalNetwork$3_4_255_0 = 0;
         PathMtuProbe var15 = INSTANCE;
         Intrinsics.checkNotNull(element_3);
         if (var15.isPhysical((Network)element_3)) {
            var14 = (Network)element_3;
            break;
         }

         var12++;
      }

      return var14;
   }

   private final Map<String, Object> describe(Network net) {
      LinkProperties lp = this.getConnectivity().getLinkProperties(net);
      String var10000 = lp != null ? lp.getInterfaceName() : null;
      if (var10000 == null) {
         var10000 = "";
      }

      String iface = var10000;
      NetworkCapabilities caps = this.getConnectivity().getNetworkCapabilities(net);
      String transport = caps == null
         ? "other"
         : (caps.hasTransport(1) ? "wifi" : (caps.hasTransport(0) ? "cellular" : (caps.hasTransport(3) ? "ethernet" : "other")));
      int mtu = 0;
      if (VERSION.SDK_INT >= 29 && lp != null) {
         mtu = lp.getMtu();
      }

      if (mtu <= 0 && iface.length() > 0) {
         PathMtuProbe var7 = this;

         Object $this$describe_u24lambda_u240_1;
         try {
            $this$describe_u24lambda_u240_1 = var7;
            int $i$a$_runCatching_PathMtuProbe$describe$1_1_154_0 = 0;
            NetworkInterface var15 = NetworkInterface.getByName(iface);
            $this$describe_u24lambda_u240_1 = (PathMtuProbe)KotlinResult.ok(var15 != null ? var15.getMTU() : 0);
         } catch (Throwable var10) {
            $this$describe_u24lambda_u240_1 = (PathMtuProbe)KotlinResult.ok(ResultKt.createFailure(var10));
         }

         Integer var14 = 0;
         mtu = ((Number)(KotlinResult.isFailure($this$describe_u24lambda_u240_1) ? var14 : $this$describe_u24lambda_u240_1)).intValue();
      }

      Pair[] var12 = new Pair[]{TuplesKt.to("iface", iface), TuplesKt.to("transport", transport), TuplesKt.to("mtu", Math.max(mtu, 0))};
      return MapsKt.mapOf(var12);
   }

   private final Map<String, Object> outcome(String status, long rttMs, String error) {
      Pair[] var5 = new Pair[]{TuplesKt.to("status", status), TuplesKt.to("rtt_ms", (int)rttMs), TuplesKt.to("error", error)};
      return MapsKt.mapOf(var5);
   }

   // $VF: synthetic method
   static Map outcome$default(PathMtuProbe var0, String var1, long var2, String var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = 0L;
      }

      if ((var5 & 4) != 0) {
         var4 = "";
      }

      return var0.outcome(var1, var2, var4);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final Map<String, Object> probe(Network net, String ip, int size, int timeoutMs, int seq) {
      Object var111 = null;
      InetAddress addr = InetAddress.getByName(ip);
      boolean v6 = addr instanceof Inet6Address;
      int payload = size - (v6 ? 48 : 28);
      if (payload < 8) {
         return outcome$default(this, "error", 0L, "size too small", 2, null);
      } else {
         FileDescriptor var10000;
         if (v6) {
            FileDescriptor vpn = Os.socket(OsConstants.AF_INET6, OsConstants.SOCK_DGRAM, OsConstants.IPPROTO_ICMPV6);
            Intrinsics.checkNotNull(vpn);
            var10000 = vpn;
         } else {
            FileDescriptor var85 = Os.socket(OsConstants.AF_INET, OsConstants.SOCK_DGRAM, OsConstants.IPPROTO_ICMP);
            Intrinsics.checkNotNull(var85);
            var10000 = var85;
         }

         FileDescriptor fd = var10000;
         boolean var48 = false /* VF: Semaphore variable */;

         Map want;
         label561: {
            Map replySeq;
            label562: {
               Map var104;
               label563: {
                  label564: {
                     Map var110;
                     label565: {
                        Map var112;
                        label566: {
                           Map var126;
                           try {
                              var48 = true;
                              BoxVpnService var86 = BoxVpnService.Companion.getLive();
                              if (var86 != null) {
                                 PathMtuProbe packet = this;

                                 try {
                                    Object $this$probe_u24lambda_u240_1 = packet;
                                    int $i$a$_runCatching_PathMtuProbe$probe$1_1_177_0 = 0;
                                    var var14 = (Closeable & ParcelFileDescriptor)ParcelFileDescriptor.dup(fd);
                                    Throwable buf = null;

                                    boolean var101;
                                    try {
                                       ParcelFileDescriptor it_2 = (ParcelFileDescriptor)var14;
                                       int $i$a$_use_PathMtuProbe$probe$1$1_2_178_1 = 0;
                                       var101 = var86.protect(it_2.getFd());
                                    } catch (Throwable var78) {
                                       buf = var78;
                                       throw var78;
                                    } finally {
                                       CloseableKt.closeFinally(var14, buf);
                                    }

                                    $this$probe_u24lambda_u240_1 = (PathMtuProbe)KotlinResult.ok(var101);
                                 } catch (Throwable var80) {
                                    Object var90 = KotlinResult.ok(ResultKt.createFailure(var80));
                                 }
                              }

                              net.bindSocket(fd);
                              if (v6) {
                                 try {
                                    Os.setsockoptInt(fd, OsConstants.IPPROTO_IPV6, 23, 3);
                                 } catch (ErrnoException var77) {
                                    Os.setsockoptInt(fd, OsConstants.IPPROTO_IPV6, 23, 2);
                                 }

                                 PathMtuProbe var87 = this;

                                 Object $this$probe_u24lambda_u241_3;
                                 try {
                                    $this$probe_u24lambda_u241_3 = var87;
                                    int $i$a$_runCatching_PathMtuProbe$probe$3_3_188_0 = 0;
                                    Os.setsockoptInt(fd, OsConstants.IPPROTO_IPV6, 62, 1);
                                    $this$probe_u24lambda_u241_3 = (PathMtuProbe)KotlinResult.ok(Unit.INSTANCE);
                                 } catch (Throwable var76) {
                                    $this$probe_u24lambda_u241_3 = (PathMtuProbe)KotlinResult.ok(ResultKt.createFailure(var76));
                                 }

                                 KotlinResult.box($this$probe_u24lambda_u241_3);
                              } else {
                                 try {
                                    Os.setsockoptInt(fd, OsConstants.IPPROTO_IP, 10, 3);
                                 } catch (ErrnoException var75) {
                                    Os.setsockoptInt(fd, OsConstants.IPPROTO_IP, 10, 2);
                                 }
                              }

                              byte[] packet = new byte[payload];
                              packet[0] = (byte)(v6 ? 128 : 8);
                              int seq16 = seq & 65535;
                              packet[6] = (byte)(seq16 >> 8);
                              packet[7] = (byte)(seq16 & 0xFF);

                              for (int i = 8; i < payload; i++) {
                                 packet[i] = (byte)(i & 0xFF);
                              }

                              long started = SystemClock.elapsedRealtime();

                              try {
                                 Os.sendto(fd, packet, 0, packet.length, 0, addr, 0);
                              } catch (ErrnoException var81) {
                                 if (var81.errno != OsConstants.EMSGSIZE) {
                                    String var10003 = var81.getMessage();
                                    if (var10003 == null) {
                                       var10003 = "sendto";
                                    }

                                    var104 = outcome$default(this, "error", 0L, var10003, 2, null);
                                    var48 = false;
                                    break label563;
                                 }

                                 var104 = outcome$default(this, "too_big", 0L, null, 6, null);
                                 var48 = false;
                                 break label564;
                              }

                              byte[] buf = new byte[Math.max(payload, 2048)];
                              long deadline = started + timeoutMs;

                              while (true) {
                                 int type;
                                 while (true) {
                                    while (true) {
                                       long left = deadline - SystemClock.elapsedRealtime();
                                       if (left <= 0L) {
                                          var110 = outcome$default(this, "timeout", 0L, null, 6, null);
                                          var48 = false;
                                          break label565;
                                       }

                                       StructPollfd pfd = new StructPollfd();
                                       pfd.fd = fd;
                                       pfd.events = (short)OsConstants.POLLIN;

                                       try {
                                          StructPollfd[] got = new StructPollfd[]{pfd};
                                          var111 = Os.poll(got, (int)left);
                                          break;
                                       } catch (ErrnoException var82) {
                                          if (var82.errno != OsConstants.EINTR) {
                                             String var141 = var82.getMessage();
                                             if (var141 == null) {
                                                var141 = "poll";
                                             }

                                             replySeq = outcome$default(this, "error", 0L, var141, 2, null);
                                             var48 = false;
                                             break label562;
                                          }
                                       }
                                    }

                                    if (var111 <= 0) {
                                       var112 = outcome$default(this, "timeout", 0L, null, 6, null);
                                       var48 = false;
                                       break label566;
                                    }

                                    try {
                                       type = Os.recvfrom(fd, buf, 0, buf.length, 0, null);
                                       break;
                                    } catch (ErrnoException var83) {
                                       if (var83.errno != OsConstants.EAGAIN && var83.errno != OsConstants.EINTR) {
                                          String var142 = var83.getMessage();
                                          if (var142 == null) {
                                             var142 = "recv";
                                          }

                                          want = outcome$default(this, "timeout", 0L, var142, 2, null);
                                          var48 = false;
                                          break label561;
                                       }
                                    }
                                 }

                                 if (type >= 8) {
                                    type = buf[0] & 255;
                                    int replySeqx = (buf[6] & 255) << 8 | buf[7] & 255;
                                    int wantx = v6 ? 129 : 0;
                                    if (type == wantx && replySeqx == seq16) {
                                       var126 = outcome$default(this, "ok", SystemClock.elapsedRealtime() - started, null, 4, null);
                                       var48 = false;
                                       break;
                                    }
                                 }
                              }
                           } finally {
                              if (var48) {
                                 try {
                                    int $i$a$_runCatching_PathMtuProbe$probe$5_12_247_0 = 0;
                                    Os.close(fd);
                                    Object var89 = KotlinResult.ok(Unit.INSTANCE);
                                 } catch (Throwable var67) {
                                    Object var12 = KotlinResult.ok(ResultKt.createFailure(var67));
                                 }
                              }
                           }

                           PathMtuProbe var129 = this;

                           try {
                              Object $this$probe_u24lambda_u242_10 = var129;
                              int $i$a$_runCatching_PathMtuProbe$probe$5_10_247_0 = 0;
                              Os.close(fd);
                              $this$probe_u24lambda_u242_10 = (PathMtuProbe)KotlinResult.ok(Unit.INSTANCE);
                           } catch (Throwable var74) {
                              Object var130 = KotlinResult.ok(ResultKt.createFailure(var74));
                           }

                           return var126;
                        }

                        PathMtuProbe var117 = this;

                        try {
                           Object $this$probe_u24lambda_u242_8 = var117;
                           int $i$a$_runCatching_PathMtuProbe$probe$5_8_247_0 = 0;
                           Os.close(fd);
                           Object var122 = KotlinResult.ok(Unit.INSTANCE);
                        } catch (Throwable var73) {
                           Object var120 = KotlinResult.ok(ResultKt.createFailure(var73));
                        }

                        return var112;
                     }

                     PathMtuProbe n = this;

                     try {
                        Object $this$probe_u24lambda_u242_6 = n;
                        int $i$a$_runCatching_PathMtuProbe$probe$5_6_247_0 = 0;
                        Os.close(fd);
                        $this$probe_u24lambda_u242_6 = (PathMtuProbe)KotlinResult.ok(Unit.INSTANCE);
                     } catch (Throwable var72) {
                        Object var113 = KotlinResult.ok(ResultKt.createFailure(var72));
                     }

                     return var110;
                  }

                  try {
                     int $i$a$_runCatching_PathMtuProbe$probe$5_4_247_0 = 0;
                     Os.close(fd);
                     Object var105 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var71) {
                     Object var19 = KotlinResult.ok(ResultKt.createFailure(var71));
                  }

                  return var104;
               }

               try {
                  int $i$a$_runCatching_PathMtuProbe$probe$5_5_247_0 = 0;
                  Os.close(fd);
                  Object var107 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var70) {
                  Object var106 = KotlinResult.ok(ResultKt.createFailure(var70));
               }

               return var104;
            }

            try {
               int $i$a$_runCatching_PathMtuProbe$probe$5_7_247_0 = 0;
               Os.close(fd);
               Object var125 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var69) {
               Object var26 = KotlinResult.ok(ResultKt.createFailure(var69));
            }

            return replySeq;
         }

         try {
            int $i$a$_runCatching_PathMtuProbe$probe$5_9_247_0 = 0;
            Os.close(fd);
            Object var128 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var68) {
            Object var127 = KotlinResult.ok(ResultKt.createFailure(var68));
         }

         return want;
      }
   }

   private static final void attach$lambda$0(Context $app, MethodCall call, io.flutter.plugin.common.MethodChannel.Result result) {
      String var10000;
      label29: {
         Intrinsics.checkNotNullParameter(call, "call");
         Intrinsics.checkNotNullParameter(result, "result");
         String var4 = call.method;
         if (var4 != null) {
            switch (var4.hashCode()) {
               case 106940336:
                  if (var4.equals("probe")) {
                     var10000 = "pathMtuProbe";
                     break label29;
                  }
                  break;
               case 1097368044:
                  if (var4.equals("resolve")) {
                     var10000 = "pathMtuResolve";
                     break label29;
                  }
                  break;
               case 1843485230:
                  if (var4.equals("network")) {
                     var10000 = "pathMtuNetwork";
                     break label29;
                  }
            }
         }

         var10000 = null;
      }

      String method = var10000;
      if (method == null) {
         result.notImplemented();
      } else {
         BgClient var5 = BgClient.INSTANCE;
         Intrinsics.checkNotNull($app);
         var5.forward($app, method, call.arguments, result, true);
      }
   }
}
