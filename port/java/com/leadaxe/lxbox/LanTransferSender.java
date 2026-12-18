package com.leadaxe.lxbox;

import com.leadaxe.lxbox.support.KotlinResult;

import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.leadaxe.lxbox.vpn.BoxApplication;
import io.flutter.plugin.common.MethodChannel.Result;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nLanTransferSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanTransferSender.kt\ncom/leadaxe/lxbox/LanTransferSender\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1#2:150\n3938#3:151\n4474#3,2:152\n296#4:154\n1807#4,3:155\n297#4:158\n*S KotlinDebug\n*F\n+ 1 LanTransferSender.kt\ncom/leadaxe/lxbox/LanTransferSender\n*L\n62#1:151\n62#1:152,2\n69#1:154\n70#1:155,3\n69#1:158\n*E\n"})
public final class LanTransferSender {
   @NotNull
   public static final LanTransferSender INSTANCE = new LanTransferSender();
   @NotNull
   private static final String TAG = "LanTransfer";
   private static final int MAX_RESPONSE = 65536;
   @NotNull
   private static final Handler main = new Handler(Looper.getMainLooper());

   private LanTransferSender() {
   }

   public final void post(
      @NotNull String host,
      int port,
      @NotNull String path,
      @NotNull byte[] body,
      int connectTimeoutMs,
      int readTimeoutMs,
      @NotNull String userAgent,
      @NotNull Result result
   ) {
      Intrinsics.checkNotNullParameter(host, "host");
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(body, "body");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(result, "result");
      LanTransferSender network = this;

      Object $this$post_u24lambda_u240_1;
      try {
         $this$post_u24lambda_u240_1 = network;
         int $i$a$_runCatching_LanTransferSender$post$target$1_1_44_0 = 0;
         $this$post_u24lambda_u240_1 = (LanTransferSender)KotlinResult.ok(InetAddress.getByName(host));
      } catch (Throwable var14) {
         $this$post_u24lambda_u240_1 = (LanTransferSender)KotlinResult.ok(ResultKt.createFailure(var14));
      }

      InetAddress target = (InetAddress)(KotlinResult.isFailure($this$post_u24lambda_u240_1) ? null : $this$post_u24lambda_u240_1);
      Network var10000;
      if (target != null) {
         int $i$a$_let_LanTransferSender$post$network$1_2_45_0 = 0;
         var10000 = INSTANCE.pickNetwork(target);
      } else {
         var10000 = null;
      }

      Network networkx = var10000;
      if (networkx == null) {
         result.success(MapsKt.mapOf(TuplesKt.to("outcome", "no_network")));
      } else {
         new Thread((p0, p1, p2, p3, p4, p5, p6, p7, p8) -> LanTransferSender.post$lambda$2(p0, p1, p2, p3, p4, p5, p6, p7, p8), "lan-transfer").start();
      }
   }

   private final Network pickNetwork(InetAddress target) {
      Object element_4 = null;
      Object var31 = null;
      Object var33 = null;
      ConnectivityManager cm = BoxApplication.Companion.getConnectivity();
      Network[] var10000 = cm.getAllNetworks();
      Intrinsics.checkNotNullExpressionValue(var10000, "getAllNetworks(...)");
      Object[] $this$filter_1 = var10000;
      int $i$f$filter_1_62 = 0;
      Object[] var6 = $this$filter_1;
      var destination_2 = new ArrayList();
      int $i$f$filterTo_2_151 = 0;
      int var9 = 0;

      for (int var10 = $this$filter_1.length; var9 < var10; var9++) {
         Object element_2 = var6[var9];
         Network n_3 = (Network)element_2;
         int $i$a$_filter_LanTransferSender$pickNetwork$candidates$1_3_152_0 = 0;
         NetworkCapabilities var27 = cm.getNetworkCapabilities(n_3);
         boolean var28;
         if (var27 == null) {
            var28 = false;
         } else {
            NetworkCapabilities caps_3 = var27;
            var28 = !caps_3.hasTransport(4) && (caps_3.hasTransport(1) || caps_3.hasTransport(3));
         }

         if (var28) {
            destination_2.add(element_2);
         }
      }

      List candidates = (List)destination_2;
      if (candidates.isEmpty()) {
         return null;
      } else {
         Iterable $this$firstOrNull_4 = candidates;
         int $i$f$firstOrNull_4_69 = 0;
         Iterator var19 = $this$firstOrNull_4.iterator();

         while (true) {
            if (!var19.hasNext()) {
               var10000 = null;
               break;
            }

            label74: {
               element_4 = var19.next();
               Network n_5 = (Network)element_4;
               int $i$a$_firstOrNull_LanTransferSender$pickNetwork$1_5_154_0 = 0;
               LinkProperties var29 = cm.getLinkProperties(n_5);
               if (var29 != null) {
                  List var30 = var29.getLinkAddresses();
                  if (var30 != null) {
                     var $this$any_6 = var30;
                     int $i$f$any_6_70 = 0;
                     boolean var34;
                     if ($this$any_6 instanceof Collection && ((Collection)$this$any_6).isEmpty()) {
                        var34 = false;
                     } else {
                        Iterator var25 = $this$any_6.iterator();

                        while (true) {
                           if (!var25.hasNext()) {
                              var34 = false;
                              break;
                           }

                           label65: {
                              Object element_6 = var25.next();
                              LinkAddress la_7 = (LinkAddress)element_6;
                              int $i$a$_any_LanTransferSender$pickNetwork$1$1_7_156_5 = 0;
                              if (la_7.getAddress() instanceof Inet4Address) {
                                 LanTransferSender var32 = INSTANCE;
                                 InetAddress var10001 = la_7.getAddress();
                                 Intrinsics.checkNotNullExpressionValue(var10001, "getAddress(...)");
                                 if (var32.sameSubnet(var10001, target, la_7.getPrefixLength())) {
                                    var33 = true;
                                    break label65;
                                 }
                              }

                              var33 = false;
                           }

                           if ((Boolean)var33) {
                              var34 = true;
                              break;
                           }
                        }
                     }

                     var31 = var34;
                     break label74;
                  }
               }

               var31 = false;
            }

            if ((Boolean)var31) {
               var10000 = (Network[])element_4;
               break;
            }
         }

         Network var36 = (Network)var10000;
         if ((Network)var10000 == null) {
            var36 = (Network)CollectionsKt.first(candidates);
         }

         return var36;
      }
   }

   private final boolean sameSubnet(InetAddress a, InetAddress b, int prefix) {
      byte[] x = a.getAddress();
      byte[] y = b.getAddress();
      if (x.length != y.length) {
         return false;
      } else {
         int bits = prefix;
         int i = 0;

         for (int var8 = x.length; i < var8; i++) {
            if (bits <= 0) {
               return true;
            }

            int mask = bits >= 8 ? 255 : 255 << 8 - bits & 0xFF;
            if ((x[i] & mask) != (y[i] & mask)) {
               return false;
            }

            bits -= 8;
         }

         return true;
      }
   }

   private final Map<String, Object> send(
      Network network, String host, int port, String path, byte[] body, int connectTimeoutMs, int readTimeoutMs, String userAgent
   ) {
      var var9 = network.getSocketFactory().createSocket();
      Throwable var10 = null;

      Map var19;
      try {
         Socket socket_1 = var9;
         int $i$a$_use_LanTransferSender$send$1_1_100_0 = 0;
         socket_1.connect(new InetSocketAddress(host, port), connectTimeoutMs);
         socket_1.setSoTimeout(readTimeoutMs);
         String head_1 = "POST "
            + path
            + " HTTP/1.1\r\nHost: "
            + host
            + ":"
            + port
            + "\r\nContent-Type: application/json\r\n"
            + (StringsKt.isBlank(userAgent) ? "" : "User-Agent: " + userAgent + "\r\n")
            + "Content-Length: "
            + body.length
            + "\r\nConnection: close\r\n\r\n";
         OutputStream os_1 = socket_1.getOutputStream();
         byte[] var10001 = head_1.getBytes(Charsets.US_ASCII);
         Intrinsics.checkNotNullExpressionValue(var10001, "getBytes(...)");
         os_1.write(var10001);
         os_1.write(body);
         os_1.flush();
         ByteArrayOutputStream buf_1 = new ByteArrayOutputStream();
         byte[] chunk_1 = new byte[8192];
         InputStream input_1 = socket_1.getInputStream();

         while (buf_1.size() < 65536) {
            int n_1 = input_1.read(chunk_1);
            if (n_1 < 0) {
               break;
            }

            buf_1.write(chunk_1, 0, n_1);
         }

         LanTransferSender var10000 = INSTANCE;
         var10001 = buf_1.toByteArray();
         Intrinsics.checkNotNullExpressionValue(var10001, "toByteArray(...)");
         var19 = var10000.parseResponse(var10001);
      } catch (Throwable var22) {
         var10 = var22;
         throw var22;
      } finally {
         CloseableKt.closeFinally(var9, var10);
      }

      return var19;
   }

   private final Map<String, Object> parseResponse(byte[] raw) {
      String text = new String(raw, Charsets.UTF_8);
      String statusLine = StringsKt.substringBefore(text, "\r\n", null);
      CharSequence var10000 = statusLine;
      char[] var6 = new char[]{' '};
      String var9 = (String)CollectionsKt.getOrNull(StringsKt.split(var10000, var6, false, 0), 1);
      if (var9 != null) {
         Integer var10 = StringsKt.toIntOrNull(var9);
         if (var10 != null) {
            int status = var10;
            String body = StringsKt.substringAfter(text, "\r\n\r\n", "");
            Pair[] var8 = new Pair[]{TuplesKt.to("outcome", "response"), TuplesKt.to("status", status), TuplesKt.to("body", body)};
            return MapsKt.mapOf(var8);
         }
      }

      Pair[] var7 = new Pair[]{TuplesKt.to("outcome", "unreachable"), TuplesKt.to("detail", "bad response")};
      return MapsKt.mapOf(var7);
   }

   private final Map<String, Object> failure(Throwable e) {
      Log.i("LanTransfer", "send failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
      if (e instanceof ConnectException) {
         String var10000 = e.getMessage();
         if (var10000 != null ? StringsKt.contains(var10000, "ECONNREFUSED", false) : false) {
            return MapsKt.mapOf(TuplesKt.to("outcome", "refused"));
         }
      }

      Map var5;
      if (e instanceof SocketTimeoutException) {
         Pair[] var2 = new Pair[]{TuplesKt.to("outcome", "unreachable"), TuplesKt.to("detail", "timeout")};
         var5 = MapsKt.mapOf(var2);
      } else if (e instanceof IOException) {
         Pair[] var3 = new Pair[]{TuplesKt.to("outcome", "unreachable"), null};
         String var10003 = e.getMessage();
         if (var10003 == null) {
            var10003 = e.getClass().getSimpleName();
         }

         var3[1] = TuplesKt.to("detail", var10003);
         var5 = MapsKt.mapOf(var3);
      } else {
         Pair[] var4 = new Pair[]{TuplesKt.to("outcome", "unreachable"), TuplesKt.to("detail", e.getClass().getSimpleName())};
         var5 = MapsKt.mapOf(var4);
      }

      return var5;
   }

   private static final void post$lambda$2$2(Result $result, Map $out) {
      $result.success($out);
   }

   private static final void post$lambda$2(
      Network $network, String $host, int $port, String $path, byte[] $body, int $connectTimeoutMs, int $readTimeoutMs, String $userAgent, Result $result
   ) {
      LanTransferSender var10 = INSTANCE;

      Throwable e_2;
      try {
         int $i$a$_runCatching_LanTransferSender$post$1$out$1_1_51_0 = 0;
         e_2 = (Throwable)KotlinResult.ok(var10.send($network, $host, $port, $path, $body, $connectTimeoutMs, $readTimeoutMs, $userAgent));
      } catch (Throwable var13) {
         e_2 = (Throwable)KotlinResult.ok(ResultKt.createFailure(var13));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull(e_2);
      if (var10000 == null) {
         var10000 = e_2;
      } else {
         e_2 = var10000;
         int $i$a$_getOrElse_LanTransferSender$post$1$out$2_2_53_0 = 0;
         var10000 = INSTANCE.failure(e_2);
      }

      Map out = (Map)var10000;
      main.post(() -> LanTransferSender.post$lambda$2$2($result, $out));
   }
}
