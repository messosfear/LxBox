package com.leadaxe.lxbox.vpn;

import android.util.Log;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.PProfServer;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.collections.ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nPProfClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PProfClient.kt\ncom/leadaxe/lxbox/vpn/PProfClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public final class PProfClient {
   @NotNull
   public static final PProfClient INSTANCE = new PProfClient();
   @NotNull
   private static final String TAG = "PProfClient";
   @NotNull
   private static final int[] PORT_CANDIDATES;
   private static final int CONNECT_TIMEOUT_MS = 2000;

   private PProfClient() {
   }

   @NotNull
   public final String goroutineDump() {
      return new String(this.fetch("goroutine?debug=2", 5000), Charsets.UTF_8);
   }

   @NotNull
   public final byte[] cpuProfile(int seconds, int headroomMs) {
      return this.fetch("profile?seconds=" + seconds, seconds * 1000 + headroomMs);
   }

   // $VF: synthetic method
   public static byte[] cpuProfile$default(PProfClient var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 5000;
      }

      return var0.cpuProfile(var1, var2);
   }

   @NotNull
   public final byte[] fetch(@NotNull String pathAndQuery, int readTimeoutMs) {
      Intrinsics.checkNotNullParameter(pathAndQuery, "pathAndQuery");
      return this.withServer((p0) -> PProfClient.fetch$lambda$0($pathAndQuery, $readTimeoutMs, p0));
   }

   private final <T> T withServer(Function1<? super Integer, ? extends T> block) {
      PProfServer server = null;
      int boundPort = -1;
      Throwable lastErr = null;
      int[] var5 = PORT_CANDIDATES;
      int var6 = 0;

      for (int t = var5.length; var6 < t; var6++) {
         int port = var5[var6];

         try {
            PProfServer s = Libbox.newPProfServer(port);
            s.start();
            server = s;
            boundPort = port;
            break;
         } catch (Throwable var17) {
            lastErr = var17;
            Log.d("PProfClient", "pprof start on :" + port + " failed: " + var17.getMessage());
         }
      }

      if (server == null) {
         throw new IllegalStateException("pprof server: no free port in " + ArraysKt.first(PORT_CANDIDATES) + ".." + ArraysKt.last(PORT_CANDIDATES), lastErr);
      } else {
         try {
            var5 = (int[])block.invoke(boundPort);
         } finally {
            try {
               server.close();
            } catch (Throwable var15) {
               Log.w("PProfClient", "pprof close failed", var15);
            }
         }

         return (T)var5;
      }
   }

   private final byte[] httpGet(String url, int readTimeoutMs) {
      Object var22 = null;
      URLConnection var10000 = new URL(url).openConnection();
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type java.net.HttpURLConnection");
      HttpURLConnection code = (HttpURLConnection)var10000;
      int $i$a$_apply_PProfClient$httpGet$conn$1_1_98_0 = 0;
      code.setRequestMethod("GET");
      code.setConnectTimeout(2000);
      code.setReadTimeout(readTimeoutMs);
      HttpURLConnection conn = code;

      try {
         int codex = conn.getResponseCode();
         if (codex != 200) {
            throw new IllegalStateException("pprof GET " + url + " → HTTP " + codex);
         }

         ByteArrayOutputStream out = new ByteArrayOutputStream();
         var var21 = conn.getInputStream();
         Throwable var7 = null;

         try {
            InputStream it_2 = var21;
            int $i$a$_use_PProfClient$httpGet$1_2_109_0 = 0;
            Intrinsics.checkNotNull(it_2);
            long var23 = ByteStreamsKt.copyTo(it_2, out, 0);
         } catch (Throwable var17) {
            var7 = var17;
            throw var17;
         } finally {
            CloseableKt.closeFinally(var21, var7);
         }

         byte[] var24 = out.toByteArray();
         Intrinsics.checkNotNullExpressionValue(var24, "toByteArray(...)");
         var22 = var24;
      } finally {
         code.disconnect();
      }

      return var22;
   }

   private static final byte[] fetch$lambda$0(String $pathAndQuery, int $readTimeoutMs, int port) {
      return INSTANCE.httpGet("http://127.0.0.1:" + port + "/debug/pprof/" + $pathAndQuery, $readTimeoutMs);
   }

   static {
      int[] var0 = new int[]{6060, 6061, 6062, 6063, 6064, 6065};
      PORT_CANDIDATES = var0;
   }
}
