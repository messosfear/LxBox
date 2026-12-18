package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.URI;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nOpenConnectCallbackServer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenConnectCallbackServer.kt\ncom/leadaxe/lxbox/vpn/OpenConnectCallbackServer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
public final class OpenConnectCallbackServer {
   @NotNull
   public static final OpenConnectCallbackServer.Companion Companion = new OpenConnectCallbackServer.Companion(null);
   @NotNull
   private final String tag;
   @NotNull
   private final String challengeId;
   private final int port;
   @NotNull
   private final List<String> prefixes;
   @NotNull
   private final Function1<String, Unit> onUrl;
   @NotNull
   private final AtomicBoolean closed;
   @NotNull
   private final AtomicBoolean delivered;
   @Nullable
   private volatile ServerSocket socket;
   @NotNull
   private static final String TAG = "OpenConnectSso";
   private static final int READ_TIMEOUT_MS = 5000;
   @NotNull
   private static final String PAGE = "<!doctype html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><title>Sign-in complete</title></head><body style=\"font-family:sans-serif;text-align:center;margin-top:20vh\"><h2>Sign-in complete</h2><p>You can return to the app.</p></body></html>";

   public OpenConnectCallbackServer(
      @NotNull String tag, @NotNull String challengeId, int port, @NotNull List<String> prefixes, @NotNull Function1<? super String, Unit> onUrl
   ) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(challengeId, "challengeId");
      Intrinsics.checkNotNullParameter(prefixes, "prefixes");
      Intrinsics.checkNotNullParameter(onUrl, "onUrl");
      super();
      this.tag = tag;
      this.challengeId = challengeId;
      this.port = port;
      this.prefixes = prefixes;
      this.onUrl = onUrl;
      this.closed = new AtomicBoolean(false);
      this.delivered = new AtomicBoolean(false);
   }

   @NotNull
   public final String getTag() {
      return this.tag;
   }

   @NotNull
   public final String getChallengeId() {
      return this.challengeId;
   }

   @Nullable
   public final String start() {
      ServerSocket var6;
      try {
         var6 = new ServerSocket();
         int $i$a$_apply_OpenConnectCallbackServer$start$ss$1_1_70_0 = 0;
         var6.setReuseAddress(true);
         var6.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), this.port), 8);
         var6 = var6;
      } catch (Exception var5) {
         Log.w("OpenConnectSso", "listen on 127.0.0.1:" + this.port + " failed: " + var5.getClass().getSimpleName());
         String var10000 = var5.getMessage();
         if (var10000 == null) {
            var10000 = var5.getClass().getSimpleName();
         }

         return var10000;
      }

      this.socket = var6;
      Thread var7 = new Thread((p0) -> OpenConnectCallbackServer.start$lambda$1(this, p0), "oc-sso-" + this.port);
      int $i$a$_apply_OpenConnectCallbackServer$start$2_2_79_0 = 0;
      var7.setDaemon(true);
      var7.start();
      Log.i("OpenConnectSso", "callback listener on 127.0.0.1:" + this.port);
      return null;
   }

   private final void acceptLoop(ServerSocket ss) {
      while (!this.closed.get()) {
         Socket var3;
         try {
            var3 = ss.accept();
         } catch (SocketException var9) {
            break;
         } catch (Exception var10) {
            Log.w("OpenConnectSso", "accept failed: " + var10.getClass().getSimpleName());
            break;
         }

         Socket s = var3;
         OpenConnectCallbackServer var11 = this;

         Object $this$acceptLoop_u24lambda_u240_1;
         try {
            $this$acceptLoop_u24lambda_u240_1 = var11;
            int $i$a$_runCatching_OpenConnectCallbackServer$acceptLoop$1_1_94_0 = 0;
            Intrinsics.checkNotNull(s);
            $this$acceptLoop_u24lambda_u240_1.handle(s);
            $this$acceptLoop_u24lambda_u240_1 = (OpenConnectCallbackServer)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            $this$acceptLoop_u24lambda_u240_1 = (OpenConnectCallbackServer)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$acceptLoop_u24lambda_u240_1);
         if (var10000 != null) {
            Throwable var14 = var10000;
            int $i$a$_onFailure_OpenConnectCallbackServer$acceptLoop$2_3_95_0 = 0;
            Log.w("OpenConnectSso", "request failed: " + var14.getClass().getSimpleName());
         }

         OpenConnectCallbackServer var12 = this;

         try {
            $this$acceptLoop_u24lambda_u240_1 = var12;
            int $i$a$_runCatching_OpenConnectCallbackServer$acceptLoop$3_4_96_0 = 0;
            s.close();
            $this$acceptLoop_u24lambda_u240_1 = (OpenConnectCallbackServer)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var7) {
            $this$acceptLoop_u24lambda_u240_1 = (OpenConnectCallbackServer)KotlinResult.ok(ResultKt.createFailure(var7));
         }
      }
   }

   private final void handle(Socket s) {
      s.setSoTimeout(5000);
      BufferedReader reader = new BufferedReader(new InputStreamReader(s.getInputStream(), Charsets.ISO_8859_1));
      String var10000 = reader.readLine();
      if (var10000 != null) {
         String requestLine = var10000;

         String line;
         do {
            var10000 = reader.readLine();
            if (var10000 == null) {
               break;
            }

            line = var10000;
         } while (line.length() != 0);

         CharSequence var14 = requestLine;
         char[] uri = new char[]{' '};
         List parts = StringsKt.split(var14, uri, false, 0);
         String urix = parts.size() >= 2 ? (String)parts.get(1) : "";
         String full = StringsKt.startsWith(urix, "/", false) ? Companion.match(this.port, this.prefixes, urix) : null;
         OutputStream out = s.getOutputStream();
         if (full == null) {
            String var12 = "HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\nConnection: close\r\n\r\n";
            byte[] var16 = var12.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var16, "getBytes(...)");
            out.write(var16);
            out.flush();
         } else {
            byte[] var15 = "<!doctype html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><title>Sign-in complete</title></head><body style=\"font-family:sans-serif;text-align:center;margin-top:20vh\"><h2>Sign-in complete</h2><p>You can return to the app.</p></body></html>"
               .getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var15, "getBytes(...)");
            byte[] body = var15;
            String var9 = "HTTP/1.1 200 OK\r\nContent-Type: text/html; charset=utf-8\r\nCache-Control: no-store\r\nContent-Length: "
               + body.length
               + "\r\nConnection: close\r\n\r\n";
            byte[] var10001 = var9.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var10001, "getBytes(...)");
            out.write(var10001);
            out.write(body);
            out.flush();
            if (this.delivered.compareAndSet(false, true)) {
               Log.i("OpenConnectSso", "callback received on port " + this.port);
               this.onUrl.invoke(full);
            }
         }
      }
   }

   public final void close() {
      if (this.closed.compareAndSet(false, true)) {
         OpenConnectCallbackServer var1 = this;

         try {
            OpenConnectCallbackServer $this$close_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_OpenConnectCallbackServer$close$1_1_137_0 = 0;
            Unit var10000;
            if ($this$close_u24lambda_u240_1.socket != null) {
               $this$close_u24lambda_u240_1.socket.close();
               var10000 = Unit.INSTANCE;
            } else {
               var10000 = null;
            }

            $this$close_u24lambda_u240_1 = (OpenConnectCallbackServer)KotlinResult.ok(var10000);
         } catch (Throwable var4) {
            Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }

         this.socket = null;
         Log.i("OpenConnectSso", "callback listener on port " + this.port + " closed");
      }
   }

   private static final void start$lambda$1(OpenConnectCallbackServer this$0, ServerSocket $ss) {
      this$0.acceptLoop($ss);
   }

      @SourceDebugExtension({"SMAP\nOpenConnectCallbackServer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenConnectCallbackServer.kt\ncom/leadaxe/lxbox/vpn/OpenConnectCallbackServer$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
   public static final class Companion {
      private Companion() {
      }

      @Nullable
      public final String match(int port, @NotNull List<String> prefixes, @NotNull String requestUri) {
         Intrinsics.checkNotNullParameter(prefixes, "prefixes");
         Intrinsics.checkNotNullParameter(requestUri, "requestUri");
         String def = "http://127.0.0.1:" + port + requestUri;
         if (prefixes.isEmpty()) {
            return StringsKt.startsWith(requestUri, "/favicon.ico", false) ? null : def;
         } else {
            for (String raw : prefixes) {
               String p = StringsKt.trim(raw).toString();
               if (StringsKt.startsWith(def, p, false)) {
                  return def;
               }

               OpenConnectCallbackServer.Companion var10 = this;

               Object $this$match_u24lambda_u240_1;
               try {
                  $this$match_u24lambda_u240_1 = var10;
                  int $i$a$_runCatching_OpenConnectCallbackServer$Companion$match$host$1_1_52_0 = 0;
                  $this$match_u24lambda_u240_1 = (OpenConnectCallbackServer.Companion)KotlinResult.ok(new URI(p).getHost());
               } catch (Throwable var13) {
                  $this$match_u24lambda_u240_1 = (OpenConnectCallbackServer.Companion)KotlinResult.ok(ResultKt.createFailure(var13));
               }

               String var10000 = (String)(KotlinResult.isFailure($this$match_u24lambda_u240_1) ? null : $this$match_u24lambda_u240_1);
               if (var10000 == null) {
                  var10000 = StringsKt.substringBefore(
                     StringsKt.substringBefore$default(StringsKt.removePrefix(p, "http://"), ':', null, 2, null), '/', null);
               }

               String host = var10000;
               if (host.length() != 0) {
                  String full = "http://" + host + ":" + port + requestUri;
                  if (StringsKt.startsWith(full, p, false)) {
                     return full;
                  }
               }
            }

            return null;
         }
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
