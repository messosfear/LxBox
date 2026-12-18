package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.util.Log;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.CommandClientHandler;
import io.nekohasekai.libbox.CommandClientOptions;
import io.nekohasekai.libbox.CommandServer;
import io.nekohasekai.libbox.CommandServerHandler;
import io.nekohasekai.libbox.ConnectionEvents;
import io.nekohasekai.libbox.DnsQuery;
import io.nekohasekai.libbox.GetURLResult;
import io.nekohasekai.libbox.LogIterator;
import io.nekohasekai.libbox.Notification;
import io.nekohasekai.libbox.OutboundGroupItemIterator;
import io.nekohasekai.libbox.OutboundGroupIterator;
import io.nekohasekai.libbox.OverrideOptions;
import io.nekohasekai.libbox.StatusMessage;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.SystemProxyStatus;
import io.nekohasekai.libbox.URLTestOutboundResult;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nProbeSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProbeSession.kt\ncom/leadaxe/lxbox/vpn/ProbeSession\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CacheDbLockRetry.kt\ncom/leadaxe/lxbox/vpn/CacheDbLockRetry\n*L\n1#1,328:1\n1#2:329\n47#3,6:330\n*S KotlinDebug\n*F\n+ 1 ProbeSession.kt\ncom/leadaxe/lxbox/vpn/ProbeSession\n*L\n117#1:330,6\n*E\n"})
public final class ProbeSession implements CommandServerHandler {
   @NotNull
   public static final ProbeSession INSTANCE = new ProbeSession();
   @NotNull
   private static final String TAG = "ProbeSession";
   @NotNull
   private static final AtomicReference<ProbeSession.Session> session = new AtomicReference<>(null);
   @NotNull
   private static final AtomicLong nextRunId = new AtomicLong(0L);
   @NotNull
   public static final String STALE_RUN = "stale run";
   private static final long CLOSE_TIMEOUT_MS = 3000L;
   @Nullable
   private static CoroutineScope probeScope;
   private static boolean monitorOwned;

   private ProbeSession() {
   }

   public final boolean getActive() {
      return session.get() != null;
   }

   @NotNull
   public final synchronized Map<String, Object> start(@NotNull String config) {
      Intrinsics.checkNotNullParameter(config, "config");
      if (!CoreSession.INSTANCE.isUp() && TunnelState.INSTANCE.getStatus() == VpnStatus.Stopped) {
         this.stopInternal("restart");
         Object cs = this;

         Object $this$start_u24lambda_u240_1;
         try {
            $this$start_u24lambda_u240_1 = (ProbeSession)cs;
            int $i$a$_runCatching_ProbeSession$start$1_1_101_0 = 0;
            BoxApplication.Companion.ensureLibbox();
            $this$start_u24lambda_u240_1 = (ProbeSession)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var18) {
            $this$start_u24lambda_u240_1 = (ProbeSession)KotlinResult.ok(ResultKt.createFailure(var18));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$start_u24lambda_u240_1);
         if (var10000 != null) {
            $this$start_u24lambda_u240_1 = var10000;
            int $i$a$_onFailure_ProbeSession$start$2_3_102_0 = 0;
            ProbeSession var42 = INSTANCE;
            String var43 = ((Throwable)$this$start_u24lambda_u240_1).getMessage();
            if (var43 == null) {
               var43 = "core runtime is not available";
            }

            return startResult$default(var42, var43, 0L, 2, null);
         } else {
            cs = null;
            $this$start_u24lambda_u240_1 = null;
            ProbeSession var25 = this;

            Object $this$start_u24lambda_u242_4;
            try {
               $this$start_u24lambda_u242_4 = var25;
               int $i$a$_runCatching_ProbeSession$start$3_4_105_0 = 0;
               final CoroutineScope scope_4 = CoroutineScopeKt.CoroutineScope(
                  SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getIO())
               );
               probeScope = scope_4;
               BuildersKt.runBlocking(null, (Function2)(new LxSuspendLambda2(null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           DefaultNetworkMonitor var10000x = DefaultNetworkMonitor.INSTANCE;
                           CoroutineScope var10001 = scope_4;
                           Function0 var10002 = () -> invokeSuspend$lambda$0();
                           Continuation var10003 = (Continuation)this;
                           this.label = 1;
                           if (var10000x.start(var10001, var10002, var10003) == var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation<Unit>)(Continuation<?>)this;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return this.invokeSuspend(Unit.INSTANCE);
                  }

                  private static final Unit invokeSuspend$lambda$0() {
                     return Unit.INSTANCE;
                  }
               }));
               monitorOwned = true;
               CommandServer server_4 = new CommandServer((CommandServerHandler)$this$start_u24lambda_u242_4, ProbeSession.ProbePlatform.INSTANCE);
               cs = server_4;
               server_4.start();
               CacheDbLockRetry var9 = CacheDbLockRetry.INSTANCE;
               String where_5 = "probe";
               int $i$f$startOrRetry_5_117 = 0;

               try {
                  int $i$a$_startOrRetry_ProbeSession$start$3$2_6_331_4 = 0;
                  server_4.startOrReloadService(config, new OverrideOptions());
                  Unit var38 = Unit.INSTANCE;
               } catch (Throwable var19) {
                  if (!var9.isLockTimeout(var19)) {
                     throw var19;
                  }

                  var9.onLockTimeout(where_5, var19);
                  int $i$a$_startOrRetry_ProbeSession$start$3$2_7_335_4 = 0;
                  server_4.startOrReloadService(config, new OverrideOptions());
                  Unit var13 = Unit.INSTANCE;
               }

               CommandClient client_4 = new CommandClient(ProbeSession.ProbeClientHandler.INSTANCE, new CommandClientOptions());
               $this$start_u24lambda_u240_1 = client_4;
               client_4.connect();
               long id_4 = nextRunId.incrementAndGet();
               session.set(new ProbeSession.Session(id_4, server_4, client_4));
               Log.d("ProbeSession", "probe session started (run=" + id_4 + ")");
               $this$start_u24lambda_u242_4 = (ProbeSession)KotlinResult.ok($this$start_u24lambda_u242_4.startResult("", id_4));
            } catch (Throwable var20) {
               $this$start_u24lambda_u242_4 = (ProbeSession)KotlinResult.ok(ResultKt.createFailure(var20));
            }

            var10000 = KotlinResult.exceptionOrNull($this$start_u24lambda_u242_4);
            if (var10000 == null) {
               var10000 = (Throwable)$this$start_u24lambda_u242_4;
            } else {
               $this$start_u24lambda_u242_4 = var10000;
               int $i$a$_getOrElse_ProbeSession$start$4_8_127_0 = 0;
               Log.e("ProbeSession", "probe start failed", (Throwable)$this$start_u24lambda_u242_4);
               if ($this$start_u24lambda_u240_1 != null) {
                  CommandClient c_9 = (CommandClient)$this$start_u24lambda_u240_1;
                  int $i$a$_let_ProbeSession$start$4$1_9_129_8 = 0;
                  ProbeSession var34 = INSTANCE;

                  Object var35;
                  try {
                     int $i$a$_runCatching_ProbeSession$start$4$1$1_10_129_9 = 0;
                     c_9.disconnect();
                     var35 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var17) {
                     var35 = KotlinResult.ok(ResultKt.createFailure(var17));
                  }

                  KotlinResult.box(var35);
               }

               if (cs != null) {
                  int $i$a$_let_ProbeSession$start$4$2_11_130_8 = 0;
                  INSTANCE.closeServerBounded((CommandServer)cs, "start failed");
               }

               INSTANCE.stopInternal("start failed");
               ProbeSession var41 = INSTANCE;
               String var10001 = ((Throwable)$this$start_u24lambda_u242_4).getMessage();
               if (var10001 == null) {
                  var10001 = "probe start failed";
               }

               var10000 = startResult$default(var41, var10001, 0L, 2, null);
            }

            return (Map<String, Object>)var10000;
         }
      } else {
         return startResult$default(this, "VPN is running — test uses the live tunnel instead", 0L, 2, null);
      }
   }

   private final Map<String, Object> startResult(String error, long runId) {
      Pair[] var4 = new Pair[]{TuplesKt.to("error", error), TuplesKt.to("runId", runId)};
      return MapsKt.mapOf(var4);
   }

   // $VF: synthetic method
   static Map startResult$default(ProbeSession var0, String var1, long var2, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = 0L;
      }

      return var0.startResult(var1, var2);
   }

   private final Pair<ProbeSession.Session, String> sessionFor(long runId) {
      ProbeSession.Session var10000 = session.get();
      if (var10000 == null) {
         return TuplesKt.to(null, "probe session not running");
      } else {
         ProbeSession.Session s = var10000;
         if (s.getRunId() != runId) {
            return TuplesKt.to(null, "stale run");
         } else {
            return s.getCancelled() ? TuplesKt.to(null, "probe run cancelled") : TuplesKt.to(s, "");
         }
      }
   }

   @NotNull
   public final Map<String, Object> urlTest(long runId, @NotNull String tag, @NotNull String link, int timeoutMs) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(link, "link");
      Pair var6 = this.sessionFor(runId);
      ProbeSession.Session s = (ProbeSession.Session)var6.component1();
      String why = (String)var6.component2();
      if (s == null) {
         Pair[] var15 = new Pair[]{TuplesKt.to("delay", 0), TuplesKt.to("error", why)};
         return MapsKt.mapOf(var15);
      } else {
         ProbeSession var9 = this;

         Object $this$urlTest_u24lambda_u240_1;
         try {
            $this$urlTest_u24lambda_u240_1 = var9;
            int $i$a$_runCatching_ProbeSession$urlTest$1_1_153_0 = 0;
            URLTestOutboundResult r_1 = s.getClient().urlTestOutbound(tag, link, timeoutMs);
            Pair[] var13 = new Pair[]{TuplesKt.to("delay", r_1.getDelay()), null};
            String var10003 = r_1.getError();
            if (var10003 == null) {
               var10003 = "";
            }

            var13[1] = TuplesKt.to("error", var10003);
            $this$urlTest_u24lambda_u240_1 = (ProbeSession)KotlinResult.ok(MapsKt.mapOf(var13));
         } catch (Throwable var14) {
            $this$urlTest_u24lambda_u240_1 = (ProbeSession)KotlinResult.ok(ResultKt.createFailure(var14));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$urlTest_u24lambda_u240_1);
         if (var10000 == null) {
            var10000 = (Throwable)$this$urlTest_u24lambda_u240_1;
         } else {
            $this$urlTest_u24lambda_u240_1 = var10000;
            int $i$a$_getOrElse_ProbeSession$urlTest$2_2_156_0 = 0;
            Pair[] var19 = new Pair[]{TuplesKt.to("delay", 0), null};
            String var21 = ((Throwable)$this$urlTest_u24lambda_u240_1).getMessage();
            if (var21 == null) {
               var21 = "urlTestOutbound failed";
            }

            var19[1] = TuplesKt.to("error", var21);
            var10000 = MapsKt.mapOf(var19);
         }

         return (Map<String, Object>)var10000;
      }
   }

   public final void cancel(long runId) {
      ProbeSession.Session var10000 = session.get();
      if (var10000 != null) {
         ProbeSession.Session s = var10000;
         if (s.getRunId() == runId) {
            s.setCancelled(true);
            s.disconnectClient();
            Log.d("ProbeSession", "probe run " + runId + " cancelled");
         }
      }
   }

   @NotNull
   public final Map<String, Object> getUrl(
      long runId,
      @NotNull String tag,
      @NotNull String link,
      int timeoutMs,
      int maxBytes,
      @NotNull String userAgent,
      @NotNull List<? extends List<String>> headers
   ) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(link, "link");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(headers, "headers");
      Pair var9 = this.sessionFor(runId);
      ProbeSession.Session s = (ProbeSession.Session)var9.component1();
      String why = (String)var9.component2();
      if (s == null) {
         return MapsKt.mapOf(TuplesKt.to("error", why));
      } else {
         ProbeSession var12 = this;

         Object $this$getUrl_u24lambda_u240_1;
         try {
            $this$getUrl_u24lambda_u240_1 = var12;
            int $i$a$_runCatching_ProbeSession$getUrl$1_1_191_0 = 0;
            GetURLResult r_1 = s.getClient().getURLViaOutbound(tag, link, timeoutMs, maxBytes, BoxCommandClientKt.userAgentHeaders(userAgent, headers));
            Intrinsics.checkNotNull(r_1);
            $this$getUrl_u24lambda_u240_1 = (ProbeSession)KotlinResult.ok(BoxCommandClientKt.getUrlResultMap(r_1));
         } catch (Throwable var16) {
            $this$getUrl_u24lambda_u240_1 = (ProbeSession)KotlinResult.ok(ResultKt.createFailure(var16));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$getUrl_u24lambda_u240_1);
         if (var10000 == null) {
            var10000 = (Throwable)$this$getUrl_u24lambda_u240_1;
         } else {
            $this$getUrl_u24lambda_u240_1 = var10000;
            int $i$a$_getOrElse_ProbeSession$getUrl$2_2_196_0 = 0;
            String var10001 = ((Throwable)$this$getUrl_u24lambda_u240_1).getMessage();
            if (var10001 == null) {
               var10001 = "getURLViaOutbound failed";
            }

            var10000 = MapsKt.mapOf(TuplesKt.to("error", var10001));
         }

         return (Map<String, Object>)var10000;
      }
   }

   // $VF: synthetic method
   public static Map getUrl$default(ProbeSession var0, long var1, String var3, String var4, int var5, int var6, String var7, List var8, int var9, Object var10) {
      if ((var9 & 64) != 0) {
         var8 = CollectionsKt.emptyList();
      }

      return var0.getUrl(var1, var3, var4, var5, var6, var7, var8);
   }

   @NotNull
   public final Map<String, Object> stunTest(long runId, @NotNull String server, @NotNull String tag, int timeoutMs) {
      Intrinsics.checkNotNullParameter(server, "server");
      Intrinsics.checkNotNullParameter(tag, "tag");
      Pair var6 = this.sessionFor(runId);
      ProbeSession.Session s = (ProbeSession.Session)var6.component1();
      String why = (String)var6.component2();
      return s == null ? MapsKt.mapOf(TuplesKt.to("error", why)) : StunTestBridge.INSTANCE.run(s.getClient(), server, tag, timeoutMs);
   }

   public final synchronized void stop(long runId) {
      ProbeSession.Session s = session.get();
      if (s != null && s.getRunId() != runId) {
         Log.d("ProbeSession", "probe stop ignored: run=" + runId + " is stale (live=" + s.getRunId() + ")");
      } else {
         this.stopInternal("run=" + runId);
      }
   }

   public final synchronized void stop() {
      this.stopInternal("forced");
   }

   private final void stopInternal(String reason) {
      ProbeSession.Session var10000 = session.getAndSet(null);
      if (var10000 != null) {
         ProbeSession.Session it_1 = var10000;
         int $i$a$_let_ProbeSession$stopInternal$1_1_226_0 = 0;
         it_1.disconnectClient();
         INSTANCE.closeServerBounded(it_1.getServer(), reason);
      }

      if (monitorOwned) {
         monitorOwned = false;
         if (ProbeSessionKt.probeMayStopMonitor(CoreSession.INSTANCE.isUp(), TunnelState.INSTANCE.getStatus())) {
            ProbeSession var2 = this;

            try {
               ProbeSession $this$stopInternal_u24lambda_u241_2 = var2;
               int $i$a$_runCatching_ProbeSession$stopInternal$2_2_241_0 = 0;
               BuildersKt.runBlocking(null, (Function2)(new LxSuspendLambda2(null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2x = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           DefaultNetworkMonitor var10000x = DefaultNetworkMonitor.INSTANCE;
                           Continuation var10001 = (Continuation)this;
                           this.label = 1;
                           if (var10000x.stop(var10001) == var2x) {
                              return var2x;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return Unit.INSTANCE;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation<Unit>)(Continuation<?>)this;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return this.invokeSuspend(Unit.INSTANCE);
                  }
               }));
               $this$stopInternal_u24lambda_u241_2 = (ProbeSession)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var6) {
               Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
            }
         }
      }

      if (probeScope != null) {
         CoroutineScopeKt.cancel(probeScope, null);
      }

      probeScope = null;
   }

   private final void closeServerBounded(CommandServer cs, String reason) {
      CountDownLatch done = new CountDownLatch(1);
      Thread var4 = new Thread((p0, p1) -> ProbeSession.closeServerBounded$lambda$0(p0, p1), "lxbox-probe-close");
      int $i$a$_apply_ProbeSession$closeServerBounded$2_1_260_0 = 0;
      var4.setDaemon(true);
      var4.start();
      if (done.await(3000L, TimeUnit.MILLISECONDS)) {
         Log.d("ProbeSession", "probe session stopped (" + reason + ")");
      } else {
         Log.w("ProbeSession", "probe close timed out after 3000ms (" + reason + "), session released");
      }
   }

   public void serviceReload() {
   }

   public void serviceStop() {
      new Thread(ProbeSession::serviceStop$lambda$0).start();
   }

   @NotNull
   public SystemProxyStatus getSystemProxyStatus() {
      return new SystemProxyStatus();
   }

   public void setSystemProxyEnabled(boolean isEnabled) {
   }

   public int connectSSHAgent() {
      throw new UnsupportedOperationException("SSH agent not supported");
   }

   public void triggerNativeCrash() {
   }

   public void writeDebugMessage(@NotNull String message) {
      Intrinsics.checkNotNullParameter(message, "message");
      ProbeSession var2 = this;

      try {
         ProbeSession $this$writeDebugMessage_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_ProbeSession$writeDebugMessage$1_1_290_0 = 0;
         $this$writeDebugMessage_u24lambda_u240_1 = (ProbeSession)KotlinResult.ok(Log.d("ProbeSession", "[core] " + message));
      } catch (Throwable var5) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
      }
   }

   private static final void closeServerBounded$lambda$0(CountDownLatch $done, CommandServer $cs) {
      ProbeSession var2 = INSTANCE;

      try {
         int $i$a$_runCatching_ProbeSession$closeServerBounded$1$1_1_257_0 = 0;
         $cs.close();
         Object var8 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         Object var3 = KotlinResult.ok(ResultKt.createFailure(var6));
      }

      var2 = INSTANCE;

      try {
         int $i$a$_runCatching_ProbeSession$closeServerBounded$1$2_2_258_0 = 0;
         $cs.closeService();
         Object var10 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         Object var9 = KotlinResult.ok(ResultKt.createFailure(var5));
      }

      $done.countDown();
   }

   private static final void serviceStop$lambda$0() {
      ProbeSession var0 = INSTANCE;

      try {
         int $i$a$_runCatching_ProbeSession$serviceStop$1$1_1_276_0 = 0;
         var0.stop();
         Object var4 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var3) {
         Object var1 = KotlinResult.ok(ResultKt.createFailure(var3));
      }
   }

      @SourceDebugExtension({"SMAP\nProbeSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProbeSession.kt\ncom/leadaxe/lxbox/vpn/ProbeSession$ProbeClientHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n1#2:329\n*E\n"})
   private static final class ProbeClientHandler implements CommandClientHandler {
      @NotNull
      public static final ProbeSession.ProbeClientHandler INSTANCE = new ProbeSession.ProbeClientHandler();

      public void connected() {
         ProbeSession.ProbeClientHandler var1 = this;

         try {
            ProbeClientHandler $this$connected_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$connected$1_1_302_0 = 0;
            $this$connected_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Log.d("ProbeSession", "client connected"));
         } catch (Throwable var4) {
            Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }
      }

      public void disconnected(@NotNull String message) {
         Intrinsics.checkNotNullParameter(message, "message");
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$disconnected_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$disconnected$1_1_304_0 = 0;
            $this$disconnected_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(
               Log.d("ProbeSession", "client disconnected: " + message)
            );
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public void clearLogs() {
         ProbeSession.ProbeClientHandler var1 = this;

         try {
            ProbeClientHandler $this$clearLogs_u24lambda_u240_1 = var1;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$clearLogs$1_1_306_0 = 0;
            $this$clearLogs_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }
      }

      public void setDefaultLogLevel(int level) {
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$setDefaultLogLevel_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$setDefaultLogLevel$1_1_307_0 = 0;
            $this$setDefaultLogLevel_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public void initializeClashMode(@Nullable StringIterator modeList, @Nullable String currentMode) {
         ProbeSession.ProbeClientHandler var3 = this;

         try {
            ProbeClientHandler $this$initializeClashMode_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$initializeClashMode$1_1_309_0 = 0;
            $this$initializeClashMode_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      public void updateClashMode(@Nullable String newMode) {
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$updateClashMode_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$updateClashMode$1_1_311_0 = 0;
            $this$updateClashMode_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public void writeLogs(@Nullable LogIterator messageList) {
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$writeLogs_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$writeLogs$1_1_312_0 = 0;
            $this$writeLogs_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public void writeStatus(@Nullable StatusMessage message) {
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$writeStatus_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$writeStatus$1_1_313_0 = 0;
            $this$writeStatus_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public void writeGroups(@Nullable OutboundGroupIterator groups) {
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$writeGroups_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$writeGroups$1_1_314_0 = 0;
            $this$writeGroups_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public void writeOutbounds(@Nullable OutboundGroupItemIterator outbounds) {
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$writeOutbounds_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$writeOutbounds$1_1_315_0 = 0;
            $this$writeOutbounds_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public void writeConnectionEvents(@Nullable ConnectionEvents message) {
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$writeConnectionEvents_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$writeConnectionEvents$1_1_316_0 = 0;
            $this$writeConnectionEvents_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }

      public void writeDNSQuery(@Nullable DnsQuery query) {
         ProbeSession.ProbeClientHandler var2 = this;

         try {
            ProbeClientHandler $this$writeDNSQuery_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ProbeSession$ProbeClientHandler$writeDNSQuery$1_1_318_0 = 0;
            $this$writeDNSQuery_u24lambda_u240_1 = (ProbeSession.ProbeClientHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }
   }

      private static final class ProbePlatform implements PlatformInterfaceWrapper {
      @NotNull
      public static final ProbeSession.ProbePlatform INSTANCE = new ProbeSession.ProbePlatform();

      public void sendNotification(@NotNull Notification notification) {
         Intrinsics.checkNotNullParameter(notification, "notification");
      }
   }

      @SourceDebugExtension({"SMAP\nProbeSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProbeSession.kt\ncom/leadaxe/lxbox/vpn/ProbeSession$Session\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n1#2:329\n*E\n"})
   private static final class Session {
      private final long runId;
      @NotNull
      private final CommandServer server;
      @NotNull
      private final CommandClient client;
      private volatile boolean cancelled;
      @NotNull
      private final AtomicBoolean clientClosed;

      public Session(long runId, @NotNull CommandServer server, @NotNull CommandClient client) {

super();
         Intrinsics.checkNotNullParameter(server, "server");
         Intrinsics.checkNotNullParameter(client, "client");

         this.runId = runId;
         this.server = server;
         this.client = client;
         this.clientClosed = new AtomicBoolean(false);
      }

      public final long getRunId() {
         return this.runId;
      }

      @NotNull
      public final CommandServer getServer() {
         return this.server;
      }

      @NotNull
      public final CommandClient getClient() {
         return this.client;
      }

      public final boolean getCancelled() {
         return this.cancelled;
      }

      public final void setCancelled(boolean var1) {
         this.cancelled = var1;
      }

      public final void disconnectClient() {
         if (this.clientClosed.compareAndSet(false, true)) {
            ProbeSession.Session var1 = this;

            try {
               Session $this$disconnectClient_u24lambda_u240_1 = var1;
               int $i$a$_runCatching_ProbeSession$Session$disconnectClient$1_1_58_0 = 0;
               $this$disconnectClient_u24lambda_u240_1.client.disconnect();
               $this$disconnectClient_u24lambda_u240_1 = (ProbeSession.Session)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var4) {
               Object var2 = KotlinResult.ok(ResultKt.createFailure(var4));
            }
         }
      }
   }
}
