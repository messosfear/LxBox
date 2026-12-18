package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.flutter.plugin.common.EventChannel.EventSink;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.CommandClientOptions;
import io.nekohasekai.libbox.Connection;
import io.nekohasekai.libbox.ConnectionEvents;
import io.nekohasekai.libbox.ConnectionIterator;
import io.nekohasekai.libbox.ConnectionTestAttr;
import io.nekohasekai.libbox.ConnectionTestAttrIterator;
import io.nekohasekai.libbox.ConnectionTestFinding;
import io.nekohasekai.libbox.ConnectionTestFindingIterator;
import io.nekohasekai.libbox.ConnectionTestHandler;
import io.nekohasekai.libbox.ConnectionTestRequest;
import io.nekohasekai.libbox.ConnectionTestResult;
import io.nekohasekai.libbox.ConnectionTestSession;
import io.nekohasekai.libbox.ConnectionTestStage;
import io.nekohasekai.libbox.Connections;
import io.nekohasekai.libbox.DnsAnswer;
import io.nekohasekai.libbox.DnsAnswerIterator;
import io.nekohasekai.libbox.DnsGroup;
import io.nekohasekai.libbox.DnsGroupAttempt;
import io.nekohasekai.libbox.DnsGroupAttemptIterator;
import io.nekohasekai.libbox.DnsGroupIterator;
import io.nekohasekai.libbox.DnsGroupMember;
import io.nekohasekai.libbox.DnsGroupMemberIterator;
import io.nekohasekai.libbox.DnsQuery;
import io.nekohasekai.libbox.EndpointToggleResult;
import io.nekohasekai.libbox.GetURLResult;
import io.nekohasekai.libbox.HTTPHeaders;
import io.nekohasekai.libbox.ImpairStatus;
import io.nekohasekai.libbox.Int32Iterator;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.OutboundGroup;
import io.nekohasekai.libbox.OutboundGroupItem;
import io.nekohasekai.libbox.OutboundGroupItemIterator;
import io.nekohasekai.libbox.OutboundGroupIterator;
import io.nekohasekai.libbox.PeerStatus;
import io.nekohasekai.libbox.PeerStatusIterator;
import io.nekohasekai.libbox.PoolSlot;
import io.nekohasekai.libbox.PoolSlotIterator;
import io.nekohasekai.libbox.PoolState;
import io.nekohasekai.libbox.ProcessInfo;
import io.nekohasekai.libbox.Rule;
import io.nekohasekai.libbox.RuleIterator;
import io.nekohasekai.libbox.StatusMessage;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.TaildropInbox;
import io.nekohasekai.libbox.TaildropInboxHandler;
import io.nekohasekai.libbox.TaildropInboxSubscription;
import io.nekohasekai.libbox.TailscaleEndpointStatus;
import io.nekohasekai.libbox.TailscaleEndpointStatusIterator;
import io.nekohasekai.libbox.TailscalePingHandler;
import io.nekohasekai.libbox.TailscalePingResult;
import io.nekohasekai.libbox.TailscalePingSession;
import io.nekohasekai.libbox.TailscaleStatusHandler;
import io.nekohasekai.libbox.TailscaleStatusSubscription;
import io.nekohasekai.libbox.TailscaleStatusUpdate;
import io.nekohasekai.libbox.URLTestOutboundResult;
import io.nekohasekai.libbox.WireGuardEndpointStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBoxCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1750:1\n1222#1,5:1752\n1227#1,10:1758\n1222#1,5:1768\n1227#1,10:1774\n1222#1,5:1784\n1227#1,10:1790\n1#2:1751\n1#2:1757\n1#2:1773\n1#2:1789\n*S KotlinDebug\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClient\n*L\n1209#1:1752,5\n1209#1:1758,10\n1212#1:1768,5\n1212#1:1774,10\n1215#1:1784,5\n1215#1:1790,10\n1209#1:1757\n1212#1:1773\n1215#1:1789\n*E\n"})
public final class BoxCommandClient {
   @NotNull
   public static final BoxCommandClient.Companion Companion = new BoxCommandClient.Companion(null);
   @NotNull
   private final Function1<String, Unit> logWarning;
   @NotNull
   private final SerialLane lane;
   @NotNull
   private final ReconnectBackoff statusBackoff;
   @NotNull
   private final Handler mainHandler;
   @NotNull
   private final AtomicReference<CommandClient> statusClient;
   @NotNull
   private final AtomicReference<CommandClient> screenClient;
   @NotNull
   private final AtomicReference<CommandClient> profilerClient;
   @NotNull
   private final AtomicReference<CommandClient> pingClient;
   @NotNull
   private final AtomicReference<CommandClient> testClient;
   @NotNull
   private final AtomicInteger statusGen;
   @NotNull
   private final AtomicInteger screenGen;
   @NotNull
   private final AtomicInteger profilerGen;
   private volatile boolean tunnelAlive;
   private volatile long statusIntervalNs;
   private volatile boolean statusPaused;
   @NotNull
   private final AtomicInteger screenRefs;
   private volatile boolean screenPaused;
   @NotNull
   private final AtomicReference<CommandClient> tailscaleClient;
   @NotNull
   private final AtomicReference<TailscaleStatusSubscription> tailscaleSub;
   @NotNull
   private final AtomicInteger tailscaleGen;
   @NotNull
   private final AtomicReference<CommandClient> taildropInboxClient;
   @NotNull
   private final AtomicReference<TaildropInboxSubscription> taildropInboxSub;
   @NotNull
   private final AtomicInteger taildropInboxGen;
   @NotNull
   private final SnapshotEmitter taildropInboxEmitter;
   @NotNull
   private final AtomicReference<CommandClient> tailscalePingClient;
   @NotNull
   private final AtomicReference<TailscalePingSession> tailscalePingSession;
   @NotNull
   private final AtomicInteger tailscalePingGen;
   @NotNull
   private final SnapshotEmitter tailscalePingEmitter;
   @NotNull
   private final AtomicReference<CommandClient> connTestClient;
   @NotNull
   private final AtomicReference<ConnectionTestSession> connTestSession;
   @NotNull
   private final AtomicInteger connTestGen;
   @NotNull
   private final EventEmitter connTestEmitter;
   @NotNull
   private final AtomicReference<Connections> screenAccumulator;
   @NotNull
   private final AtomicReference<Connections> profilerAccumulator;
   @NotNull
   private final SnapshotEmitter statusEmitter;
   @NotNull
   private final SnapshotEmitter outboundsEmitter;
   @NotNull
   private final SnapshotEmitter groupsEmitter;
   @NotNull
   private final SnapshotEmitter connectionsEmitter;
   @NotNull
   private final EventEmitter dnsQueriesEmitter;
   @NotNull
   private final SnapshotEmitter tailscaleEmitter;
   @NotNull
   private static final String TAG = "BoxCommandClient";
   private static final long STATUS_INTERVAL_FAST = 100000000L;
   private static final long STATUS_INTERVAL_NORMAL = 500000000L;
   private static final long RECONNECT_BACKOFF_START_MS = 500L;
   private static final long RECONNECT_BACKOFF_MAX_MS = 8000L;

   public BoxCommandClient(@NotNull Function1<? super String, Unit> logWarning) {

super();
      Intrinsics.checkNotNullParameter(logWarning, "logWarning");

      this.logWarning = logWarning;
      this.lane = CommandLane.INSTANCE.getLane();
      this.statusBackoff = new ReconnectBackoff(500L, 8000L);
      this.mainHandler = new Handler(Looper.getMainLooper());
      this.statusClient = new AtomicReference<>(null);
      this.screenClient = new AtomicReference<>(null);
      this.profilerClient = new AtomicReference<>(null);
      this.pingClient = new AtomicReference<>(null);
      this.testClient = new AtomicReference<>(null);
      this.statusGen = new AtomicInteger(0);
      this.screenGen = new AtomicInteger(0);
      this.profilerGen = new AtomicInteger(0);
      this.statusIntervalNs = 500000000L;
      this.screenRefs = new AtomicInteger(0);
      this.tailscaleClient = new AtomicReference<>(null);
      this.tailscaleSub = new AtomicReference<>(null);
      this.tailscaleGen = new AtomicInteger(0);
      this.taildropInboxClient = new AtomicReference<>(null);
      this.taildropInboxSub = new AtomicReference<>(null);
      this.taildropInboxGen = new AtomicInteger(0);
      this.taildropInboxEmitter = new SnapshotEmitter(this.mainHandler, BoxCommandClient::taildropInboxEmitter$lambda$0);
      this.tailscalePingClient = new AtomicReference<>(null);
      this.tailscalePingSession = new AtomicReference<>(null);
      this.tailscalePingGen = new AtomicInteger(0);
      this.tailscalePingEmitter = new SnapshotEmitter(this.mainHandler, BoxCommandClient::tailscalePingEmitter$lambda$0);
      this.connTestClient = new AtomicReference<>(null);
      this.connTestSession = new AtomicReference<>(null);
      this.connTestGen = new AtomicInteger(0);
      this.connTestEmitter = new EventEmitter(this.mainHandler, BoxCommandClient::connTestEmitter$lambda$0);
      this.screenAccumulator = new AtomicReference<>(null);
      this.profilerAccumulator = new AtomicReference<>(null);
      this.statusEmitter = new SnapshotEmitter(this.mainHandler, BoxCommandClient::statusEmitter$lambda$0);
      this.outboundsEmitter = new SnapshotEmitter(this.mainHandler, BoxCommandClient::outboundsEmitter$lambda$0);
      this.groupsEmitter = new SnapshotEmitter(this.mainHandler, BoxCommandClient::groupsEmitter$lambda$0);
      this.connectionsEmitter = new SnapshotEmitter(this.mainHandler, BoxCommandClient::connectionsEmitter$lambda$0);
      this.dnsQueriesEmitter = new EventEmitter(this.mainHandler, BoxCommandClient::dnsQueriesEmitter$lambda$0);
      this.tailscaleEmitter = new SnapshotEmitter(this.mainHandler, BoxCommandClient::tailscaleEmitter$lambda$0);
   }

   public final void startStatus() {
      this.tunnelAlive = true;
      this.statusPaused = false;
      this.statusBackoff.reset();
      this.lane.post("startStatus", () -> BoxCommandClient.startStatus$lambda$0(this));
   }

   public final void setStatusFast(boolean fast) {
      this.lane.post("setStatusFast", () -> BoxCommandClient.setStatusFast$lambda$0($fast, this));
   }

   public final void pauseStatus() {
      this.lane.post("pauseStatus", () -> BoxCommandClient.pauseStatus$lambda$0(this));
   }

   public final void resumeStatus() {
      this.lane.post("resumeStatus", () -> BoxCommandClient.resumeStatus$lambda$0(this));
   }

   public final void connectScreen() {
      this.lane.post("connectScreen", () -> BoxCommandClient.connectScreen$lambda$0(this));
   }

   public final void disconnectScreen() {
      this.lane.post("disconnectScreen", () -> BoxCommandClient.disconnectScreen$lambda$0(this));
   }

   public final void pauseScreen() {
      this.lane.post("pauseScreen", () -> BoxCommandClient.pauseScreen$lambda$0(this));
   }

   public final void resumeScreen() {
      this.lane.post("resumeScreen", () -> BoxCommandClient.resumeScreen$lambda$0(this));
   }

   public final void resyncForReopen() {
      this.lane.post("resyncForReopen", () -> BoxCommandClient.resyncForReopen$lambda$0(this));
   }

   public final void connectProfiler() {
      this.lane.post("connectProfiler", () -> BoxCommandClient.connectProfiler$lambda$0(this));
   }

   public final void disconnectProfiler() {
      this.lane.post("disconnectProfiler", () -> BoxCommandClient.disconnectProfiler$lambda$0(this));
   }

   public final void shutdownAll() {
      this.tunnelAlive = false;
      this.screenRefs.set(0);
      this.screenPaused = false;
      this.statusPaused = false;
      CommandClientSharedKt.disconnectClient(this.statusClient, "shutdownAll");
      CommandClientSharedKt.disconnectClient(this.screenClient, "shutdownAll");
      CommandClientSharedKt.disconnectClient(this.profilerClient, "shutdownAll");
      CommandClientSharedKt.disconnectClient(this.pingClient, "shutdownAll");
      CommandClientSharedKt.disconnectClient(this.testClient, "shutdownAll");
      this.stopTailscaleStatus();
      this.stopTailscalePing();
      this.stopTaildropInbox();
      this.stopConnectionTest();
      StunTestBridge.INSTANCE.stop();
      NetworkQualityBridge.INSTANCE.stop();
      this.screenAccumulator.set(null);
      this.profilerAccumulator.set(null);
   }

   private final void connectStatus() {
      if (!this.statusPaused) {
         if (this.tunnelAlive) {
            int gen = this.statusGen.incrementAndGet();
            BoxCommandClient var2 = this;

            Object $this$connectStatus_u24lambda_u240_1;
            try {
               $this$connectStatus_u24lambda_u240_1 = var2;
               int $i$a$_runCatching_BoxCommandClient$connectStatus$1_1_328_0 = 0;
               CommandClientOptions var5 = new CommandClientOptions();
               int $i$a$_apply_BoxCommandClient$connectStatus$1$options$1_2_329_1 = 0;
               var5.addCommand(1);
               var5.setStatusInterval($this$connectStatus_u24lambda_u240_1.statusIntervalNs);
               CommandClient client_1 = new CommandClient($this$connectStatus_u24lambda_u240_1.new StatusHandler(gen), var5);
               client_1.connect();
               if (!$this$connectStatus_u24lambda_u240_1.tunnelAlive) {
                  CommandClient var18 = client_1;

                  try {
                     int $i$a$_runCatching_BoxCommandClient$connectStatus$1$1_3_336_1 = 0;
                     var18.disconnect();
                     Object var21 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var11) {
                     Object var20 = KotlinResult.ok(ResultKt.createFailure(var11));
                  }

                  return;
               }

               CommandClient var10000 = $this$connectStatus_u24lambda_u240_1.statusClient.getAndSet(client_1);
               if (var10000 != null) {
                  CommandClient var19 = var10000;

                  Object var9;
                  try {
                     int $i$a$_runCatching_BoxCommandClient$connectStatus$1$2_4_339_1 = 0;
                     var19.disconnect();
                     var9 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var12) {
                     var9 = KotlinResult.ok(ResultKt.createFailure(var12));
                  }

                  KotlinResult.box(var9);
               }

               $this$connectStatus_u24lambda_u240_1.statusBackoff.reset();
               $this$connectStatus_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var13) {
               $this$connectStatus_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var13));
            }

            Throwable var23 = KotlinResult.exceptionOrNull($this$connectStatus_u24lambda_u240_1);
            if (var23 != null) {
               $this$connectStatus_u24lambda_u240_1 = var23;
               int $i$a$_onFailure_BoxCommandClient$connectStatus$2_6_341_0 = 0;
               Log.w("BoxCommandClient", "connectStatus failed (gen=" + gen + "): " + ((Throwable)$this$connectStatus_u24lambda_u240_1).getMessage());
               long delayMs_6 = this.statusBackoff.next();
               if (this.statusBackoff.firstFailure()) {
                  this.logWarning.invoke("[cc §732] status client cannot connect: " + ((Throwable)$this$connectStatus_u24lambda_u240_1).getMessage());
               }

               this.scheduleReconnect(delayMs_6, () -> BoxCommandClient.connectStatus$lambda$1$0(this));
            }
         }
      }
   }

   private final void connectScreenClient() {
      if (this.tunnelAlive) {
         int gen = this.screenGen.incrementAndGet();
         this.ensureAccumulator(this.screenAccumulator);
         BoxCommandClient var2 = this;

         Object $this$connectScreenClient_u24lambda_u240_1;
         try {
            $this$connectScreenClient_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$connectScreenClient$1_1_357_0 = 0;
            CommandClientOptions var5 = new CommandClientOptions();
            int $i$a$_apply_BoxCommandClient$connectScreenClient$1$options$1_2_358_1 = 0;
            var5.addCommand(5);
            var5.addCommand(2);
            var5.addCommand(4);
            CommandClient client_1 = new CommandClient($this$connectScreenClient_u24lambda_u240_1.new ScreenHandler(gen), var5);
            client_1.connect();
            if (!$this$connectScreenClient_u24lambda_u240_1.tunnelAlive) {
               CommandClient var6 = client_1;

               try {
                  int $i$a$_runCatching_BoxCommandClient$connectScreenClient$1$1_3_366_1 = 0;
                  var6.disconnect();
                  Object var20 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var11) {
                  Object var19 = KotlinResult.ok(ResultKt.createFailure(var11));
               }

               return;
            }

            CommandClient var10000 = $this$connectScreenClient_u24lambda_u240_1.screenClient.getAndSet(client_1);
            Result var22;
            if (var10000 != null) {
               CommandClient var18 = var10000;

               Object var9;
               try {
                  int $i$a$_runCatching_BoxCommandClient$connectScreenClient$1$2_4_369_1 = 0;
                  var18.disconnect();
                  var9 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var12) {
                  var9 = KotlinResult.ok(ResultKt.createFailure(var12));
               }

               var22 = KotlinResult.box(var9);
            } else {
               var22 = null;
            }

            $this$connectScreenClient_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(var22);
         } catch (Throwable var13) {
            $this$connectScreenClient_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var13));
         }

         Throwable var23 = KotlinResult.exceptionOrNull($this$connectScreenClient_u24lambda_u240_1);
         if (var23 != null) {
            $this$connectScreenClient_u24lambda_u240_1 = var23;
            int $i$a$_onFailure_BoxCommandClient$connectScreenClient$2_6_370_0 = 0;
            Log.w("BoxCommandClient", "connectScreen failed (gen=" + gen + "): " + ((Throwable)$this$connectScreenClient_u24lambda_u240_1).getMessage());
         }
      }
   }

   private final void connectProfilerClient() {
      if (this.tunnelAlive) {
         int gen = this.profilerGen.incrementAndGet();
         this.ensureAccumulator(this.profilerAccumulator);
         BoxCommandClient var2 = this;

         Object $this$connectProfilerClient_u24lambda_u240_1;
         try {
            $this$connectProfilerClient_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$connectProfilerClient$1_1_377_0 = 0;
            CommandClientOptions var5 = new CommandClientOptions();
            int $i$a$_apply_BoxCommandClient$connectProfilerClient$1$options$1_2_383_1 = 0;
            var5.addCommand(4);
            var5.addCommand(6);
            var5.setDNSIncludeAnswers(true);
            CommandClient client_1 = new CommandClient($this$connectProfilerClient_u24lambda_u240_1.new ProfilerHandler(gen), var5);
            client_1.connect();
            if (!$this$connectProfilerClient_u24lambda_u240_1.tunnelAlive) {
               CommandClient var6 = client_1;

               try {
                  int $i$a$_runCatching_BoxCommandClient$connectProfilerClient$1$1_3_391_1 = 0;
                  var6.disconnect();
                  Object var20 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var11) {
                  Object var19 = KotlinResult.ok(ResultKt.createFailure(var11));
               }

               return;
            }

            CommandClient var10000 = $this$connectProfilerClient_u24lambda_u240_1.profilerClient.getAndSet(client_1);
            Result var22;
            if (var10000 != null) {
               CommandClient var18 = var10000;

               Object var9;
               try {
                  int $i$a$_runCatching_BoxCommandClient$connectProfilerClient$1$2_4_394_1 = 0;
                  var18.disconnect();
                  var9 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var12) {
                  var9 = KotlinResult.ok(ResultKt.createFailure(var12));
               }

               var22 = KotlinResult.box(var9);
            } else {
               var22 = null;
            }

            $this$connectProfilerClient_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(var22);
         } catch (Throwable var13) {
            $this$connectProfilerClient_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var13));
         }

         Throwable var23 = KotlinResult.exceptionOrNull($this$connectProfilerClient_u24lambda_u240_1);
         if (var23 != null) {
            $this$connectProfilerClient_u24lambda_u240_1 = var23;
            int $i$a$_onFailure_BoxCommandClient$connectProfilerClient$2_6_395_0 = 0;
            Log.w("BoxCommandClient", "connectProfiler failed (gen=" + gen + "): " + ((Throwable)$this$connectProfilerClient_u24lambda_u240_1).getMessage());
         }
      }
   }

   private final void scheduleReconnect(long delayMs, Function0<Unit> action) {
      long capped = RangesKt.coerceAtMost(delayMs, 8000L);
      this.lane.postDelayed("reconnect", capped, action);
   }

   public final void startTailscaleStatus() {
      this.stopTailscaleStatus();
      int gen = this.tailscaleGen.incrementAndGet();
      BoxCommandClient var2 = this;

      Object $this$startTailscaleStatus_u24lambda_u240_1;
      try {
         $this$startTailscaleStatus_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_BoxCommandClient$startTailscaleStatus$1_1_421_0 = 0;
         CommandClient client_1 = new CommandClient(new CcPingHandler(), new CommandClientOptions());
         client_1.connect();
         CommandClient var10000 = $this$startTailscaleStatus_u24lambda_u240_1.tailscaleClient.getAndSet(client_1);
         if (var10000 != null) {
            CommandClient var6 = var10000;

            Object var7;
            try {
               int $i$a$_runCatching_BoxCommandClient$startTailscaleStatus$1$1_2_424_1 = 0;
               var6.disconnect();
               var7 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var12) {
               var7 = KotlinResult.ok(ResultKt.createFailure(var12));
            }

            KotlinResult.box(var7);
         }

         TailscaleStatusSubscription sub_1 = client_1.subscribeTailscaleStatus($this$startTailscaleStatus_u24lambda_u240_1.new TailscaleHandler(gen));
         TailscaleStatusSubscription var19 = $this$startTailscaleStatus_u24lambda_u240_1.tailscaleSub.getAndSet(sub_1);
         Result var20;
         if (var19 != null) {
            TailscaleStatusSubscription var17 = var19;

            Object var18;
            try {
               int $i$a$_runCatching_BoxCommandClient$startTailscaleStatus$1$2_3_426_1 = 0;
               var17.close();
               var18 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var11) {
               var18 = KotlinResult.ok(ResultKt.createFailure(var11));
            }

            var20 = KotlinResult.box(var18);
         } else {
            var20 = null;
         }

         $this$startTailscaleStatus_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(var20);
      } catch (Throwable var13) {
         $this$startTailscaleStatus_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var13));
      }

      Throwable var21 = KotlinResult.exceptionOrNull($this$startTailscaleStatus_u24lambda_u240_1);
      if (var21 != null) {
         $this$startTailscaleStatus_u24lambda_u240_1 = var21;
         int $i$a$_onFailure_BoxCommandClient$startTailscaleStatus$2_5_427_0 = 0;
         Log.w("BoxCommandClient", "startTailscaleStatus failed (gen=" + gen + "): " + ((Throwable)$this$startTailscaleStatus_u24lambda_u240_1).getMessage());
      }
   }

   public final void stopTailscaleStatus() {
      this.tailscaleGen.incrementAndGet();
      TailscaleStatusSubscription var10000 = this.tailscaleSub.getAndSet(null);
      if (var10000 != null) {
         TailscaleStatusSubscription var1 = var10000;

         Object var2;
         try {
            int $i$a$_runCatching_BoxCommandClient$stopTailscaleStatus$1_1_432_0 = 0;
            var1.close();
            var2 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var5) {
            var2 = KotlinResult.ok(ResultKt.createFailure(var5));
         }

         Throwable var8 = KotlinResult.exceptionOrNull(var2);
         if (var8 != null) {
            var2 = var8;
            int $i$a$_onFailure_BoxCommandClient$stopTailscaleStatus$2_3_433_0 = 0;
            Log.w("BoxCommandClient", "tailscale sub close failed: " + ((Throwable)var2).getMessage());
         }

         KotlinResult.box(var2);
      }

      CommandClientSharedKt.disconnectClient(this.tailscaleClient, "stopTailscaleStatus");
   }

   @Nullable
   public final Map<String, Object> getTailscaleStatus(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return null;
      } else {
         CommandClient client = var10000;

         TailscaleEndpointStatus var5;
         try {
            var5 = client.getTailscaleStatus(tag);
         } catch (LinkageError var11) {
            throw new UnsupportedOperationException("getTailscaleStatus");
         } catch (Exception var12) {
            String var15 = var12.getMessage();
            if (var15 == null) {
               var15 = "";
            }

            if (StringsKt.contains(var15, "unimplemented", true)) {
               throw new UnsupportedOperationException("getTailscaleStatus");
            }

            return null;
         }

         if (var5 == null) {
            return null;
         } else {
            TailscaleEndpointStatus e = var5;
            BoxCommandClient var4 = this;

            try {
               BoxCommandClient $this$getTailscaleStatus_u24lambda_u240_1 = var4;
               int $i$a$_runCatching_BoxCommandClient$getTailscaleStatus$1_1_475_0 = 0;
               HashMap var7 = CommandClientSharedKt.tailscaleEndpointMap(e);
               int $i$a$_also_BoxCommandClient$getTailscaleStatus$1$1_2_476_1 = 0;
               var10000 = (CommandClient)var7.get("tag");
               Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type kotlin.String");
               if (((String)var10000).length() == 0) {
                  var7.put("tag", tag);
               }

               var5 = (TailscaleEndpointStatus)KotlinResult.ok(var7);
            } catch (Throwable var10) {
               var5 = (TailscaleEndpointStatus)KotlinResult.ok(ResultKt.createFailure(var10));
            }

            return (Map<String, Object>)(KotlinResult.isFailure(var5) ? null : var5);
         }
      }
   }

   @Nullable
   public final String setTailscaleExitNode(@NotNull String tag, @NotNull String stableID) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(stableID, "stableID");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return "no command client";
      } else {
         CommandClient client = var10000;
         BoxCommandClient var4 = this;

         Object $this$setTailscaleExitNode_u24lambda_u240_1;
         try {
            $this$setTailscaleExitNode_u24lambda_u240_1 = var4;
            int $i$a$_runCatching_BoxCommandClient$setTailscaleExitNode$1_1_484_0 = 0;
            client.setTailscaleExitNode(tag, stableID);
            $this$setTailscaleExitNode_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(null);
         } catch (Throwable var7) {
            $this$setTailscaleExitNode_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var7));
         }

         Throwable var11 = KotlinResult.exceptionOrNull($this$setTailscaleExitNode_u24lambda_u240_1);
         if (var11 == null) {
            var10000 = (CommandClient)$this$setTailscaleExitNode_u24lambda_u240_1;
         } else {
            $this$setTailscaleExitNode_u24lambda_u240_1 = var11;
            int $i$a$_getOrElse_BoxCommandClient$setTailscaleExitNode$2_2_485_0 = 0;
            Log.w("BoxCommandClient", "setTailscaleExitNode failed");
            var10000 = ((Throwable)$this$setTailscaleExitNode_u24lambda_u240_1).getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   @Nullable
   public final String tailscaleLogout(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return "no command client";
      } else {
         CommandClient client = var10000;
         BoxCommandClient var3 = this;

         Object $this$tailscaleLogout_u24lambda_u240_1;
         try {
            $this$tailscaleLogout_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_BoxCommandClient$tailscaleLogout$1_1_491_0 = 0;
            client.tailscaleLogout(tag);
            $this$tailscaleLogout_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(null);
         } catch (Throwable var6) {
            $this$tailscaleLogout_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var10 = KotlinResult.exceptionOrNull($this$tailscaleLogout_u24lambda_u240_1);
         if (var10 == null) {
            var10000 = (CommandClient)$this$tailscaleLogout_u24lambda_u240_1;
         } else {
            $this$tailscaleLogout_u24lambda_u240_1 = var10;
            int $i$a$_getOrElse_BoxCommandClient$tailscaleLogout$2_2_492_0 = 0;
            Log.w("BoxCommandClient", "tailscaleLogout failed");
            var10000 = ((Throwable)$this$tailscaleLogout_u24lambda_u240_1).getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   @Nullable
   public final Map<String, String> tailscaleLogin(@NotNull String tag, @NotNull String authKey) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(authKey, "authKey");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         BoxCommandClient $this$tailscaleLogin_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$tailscaleLogin$client$1_1_501_0 = 0;
         Log.w("BoxCommandClient", "tailscaleLogin: no command client (paused/down)");
         Pair[] var15 = new Pair[]{TuplesKt.to("error", "error"), TuplesKt.to("message", "no command client")};
         return MapsKt.mapOf(var15);
      } else {
         CommandClient client = var10000;
         BoxCommandClient var4 = this;

         Object $this$tailscaleLogin_u24lambda_u241_2;
         try {
            $this$tailscaleLogin_u24lambda_u241_2 = var4;
            int $i$a$_runCatching_BoxCommandClient$tailscaleLogin$1_2_505_0 = 0;
            client.tailscaleLogin(tag, authKey);
            $this$tailscaleLogin_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(null);
         } catch (Throwable var9) {
            $this$tailscaleLogin_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var16 = KotlinResult.exceptionOrNull($this$tailscaleLogin_u24lambda_u241_2);
         if (var16 == null) {
            var10000 = (CommandClient)$this$tailscaleLogin_u24lambda_u241_2;
         } else {
            $this$tailscaleLogin_u24lambda_u241_2 = var16;
            int $i$a$_getOrElse_BoxCommandClient$tailscaleLogin$2_3_506_0 = 0;
            String var18 = ((Throwable)$this$tailscaleLogin_u24lambda_u241_2).getMessage();
            if (var18 == null) {
               var18 = $this$tailscaleLogin_u24lambda_u241_2.toString();
            }

            String msg_3 = var18;
            Log.w("BoxCommandClient", "tailscaleLogin(" + tag + ") failed: " + msg_3);
            Pair[] var8 = new Pair[]{TuplesKt.to("error", this.endpointToggleErrorCode(msg_3)), TuplesKt.to("message", msg_3)};
            var10000 = MapsKt.mapOf(var8);
         }

         return (Map<String, String>)var10000;
      }
   }

   public final void startTaildropInbox(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      this.stopTaildropInbox();
      int gen = this.taildropInboxGen.incrementAndGet();
      BoxCommandClient var3 = this;

      Object $this$startTaildropInbox_u24lambda_u240_1;
      try {
         $this$startTaildropInbox_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_BoxCommandClient$startTaildropInbox$1_1_527_0 = 0;
         CommandClient client_1 = new CommandClient(new CcPingHandler(), new CommandClientOptions());
         client_1.connect();
         CommandClient var10000 = $this$startTaildropInbox_u24lambda_u240_1.taildropInboxClient.getAndSet(client_1);
         if (var10000 != null) {
            CommandClient var7 = var10000;

            Object var8;
            try {
               int $i$a$_runCatching_BoxCommandClient$startTaildropInbox$1$1_2_530_1 = 0;
               var7.disconnect();
               var8 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var13) {
               var8 = KotlinResult.ok(ResultKt.createFailure(var13));
            }

            KotlinResult.box(var8);
         }

         TaildropInboxSubscription sub_1 = client_1.subscribeTaildropInbox(tag, $this$startTaildropInbox_u24lambda_u240_1.new TaildropInboxCallback(gen, tag));
         TaildropInboxSubscription var20 = $this$startTaildropInbox_u24lambda_u240_1.taildropInboxSub.getAndSet(sub_1);
         Result var21;
         if (var20 != null) {
            TaildropInboxSubscription var18 = var20;

            Object var19;
            try {
               int $i$a$_runCatching_BoxCommandClient$startTaildropInbox$1$2_3_532_1 = 0;
               var18.close();
               var19 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var12) {
               var19 = KotlinResult.ok(ResultKt.createFailure(var12));
            }

            var21 = KotlinResult.box(var19);
         } else {
            var21 = null;
         }

         $this$startTaildropInbox_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(var21);
      } catch (Throwable var14) {
         $this$startTaildropInbox_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var14));
      }

      Throwable var22 = KotlinResult.exceptionOrNull($this$startTaildropInbox_u24lambda_u240_1);
      if (var22 != null) {
         $this$startTaildropInbox_u24lambda_u240_1 = var22;
         int $i$a$_onFailure_BoxCommandClient$startTaildropInbox$2_5_533_0 = 0;
         Log.w("BoxCommandClient", "startTaildropInbox failed (gen=" + gen + "): " + $this$startTaildropInbox_u24lambda_u240_1.getClass().getSimpleName());
      }
   }

   public final void stopTaildropInbox() {
      this.taildropInboxGen.incrementAndGet();
      TaildropInboxSubscription var10000 = this.taildropInboxSub.getAndSet(null);
      if (var10000 != null) {
         TaildropInboxSubscription var1 = var10000;

         Object var2;
         try {
            int $i$a$_runCatching_BoxCommandClient$stopTaildropInbox$1_1_538_0 = 0;
            var1.close();
            var2 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }

         KotlinResult.box(var2);
      }

      CommandClientSharedKt.disconnectClient(this.taildropInboxClient, "stopTaildropInbox");
   }

   @Nullable
   public final Map<String, Object> taildropInboxOnce(@NotNull String tag, long timeoutMs) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      return CommandClientSharedKt.taildropInboxOnceCall(tag, timeoutMs);
   }

   @Nullable
   public final String taildropDelete(@NotNull String tag, @NotNull String name) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(name, "name");
      return CommandClientSharedKt.taildropDeleteVia(this.ensurePingClient(), tag, name);
   }

   @Nullable
   public final String taildropCancelReceiving(@NotNull String tag, @NotNull String senderID, @NotNull String name) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(senderID, "senderID");
      Intrinsics.checkNotNullParameter(name, "name");
      return CommandClientSharedKt.taildropCancelReceivingVia(this.ensurePingClient(), tag, senderID, name);
   }

   @Nullable
   public final String taildropMarkRead(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return "no command client";
      } else {
         CommandClient client = var10000;
         BoxCommandClient var3 = this;

         Object $this$taildropMarkRead_u24lambda_u240_1;
         try {
            $this$taildropMarkRead_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_BoxCommandClient$taildropMarkRead$1_1_576_0 = 0;
            client.markTaildropInboxRead(tag);
            $this$taildropMarkRead_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(null);
         } catch (Throwable var6) {
            $this$taildropMarkRead_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var10 = KotlinResult.exceptionOrNull($this$taildropMarkRead_u24lambda_u240_1);
         if (var10 == null) {
            var10000 = (CommandClient)$this$taildropMarkRead_u24lambda_u240_1;
         } else {
            $this$taildropMarkRead_u24lambda_u240_1 = var10;
            int $i$a$_getOrElse_BoxCommandClient$taildropMarkRead$2_2_577_0 = 0;
            Log.w("BoxCommandClient", "markTaildropInboxRead failed");
            var10000 = ((Throwable)$this$taildropMarkRead_u24lambda_u240_1).getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   public final void startTailscalePing(@NotNull String tag, @NotNull String peerIP) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(peerIP, "peerIP");
      this.stopTailscalePing();
      int gen = this.tailscalePingGen.incrementAndGet();
      BoxCommandClient var4 = this;

      Object $this$startTailscalePing_u24lambda_u240_1;
      try {
         $this$startTailscalePing_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_BoxCommandClient$startTailscalePing$1_1_590_0 = 0;
         CommandClient client_1 = new CommandClient(new CcPingHandler(), new CommandClientOptions());
         client_1.connect();
         CommandClient var10000 = $this$startTailscalePing_u24lambda_u240_1.tailscalePingClient.getAndSet(client_1);
         if (var10000 != null) {
            CommandClient var8 = var10000;

            Object var9;
            try {
               int $i$a$_runCatching_BoxCommandClient$startTailscalePing$1$1_2_593_1 = 0;
               var8.disconnect();
               var9 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var14) {
               var9 = KotlinResult.ok(ResultKt.createFailure(var14));
            }

            KotlinResult.box(var9);
         }

         TailscalePingSession session_1 = client_1.startTailscalePing(tag, peerIP, $this$startTailscalePing_u24lambda_u240_1.new TailscalePingCallback(gen));
         TailscalePingSession var21 = $this$startTailscalePing_u24lambda_u240_1.tailscalePingSession.getAndSet(session_1);
         Result var22;
         if (var21 != null) {
            TailscalePingSession var19 = var21;

            Object var20;
            try {
               int $i$a$_runCatching_BoxCommandClient$startTailscalePing$1$2_3_595_1 = 0;
               var19.close();
               var20 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var13) {
               var20 = KotlinResult.ok(ResultKt.createFailure(var13));
            }

            var22 = KotlinResult.box(var20);
         } else {
            var22 = null;
         }

         $this$startTailscalePing_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(var22);
      } catch (Throwable var15) {
         $this$startTailscalePing_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var15));
      }

      Throwable var23 = KotlinResult.exceptionOrNull($this$startTailscalePing_u24lambda_u240_1);
      if (var23 != null) {
         $this$startTailscalePing_u24lambda_u240_1 = var23;
         int $i$a$_onFailure_BoxCommandClient$startTailscalePing$2_5_596_0 = 0;
         Log.w("BoxCommandClient", "startTailscalePing failed (gen=" + gen + ")");
         SnapshotEmitter var24 = this.tailscalePingEmitter;
         String var10002 = ((Throwable)$this$startTailscalePing_u24lambda_u240_1).getMessage();
         if (var10002 == null) {
            var10002 = "failed";
         }

         var24.offer(MapsKt.mapOf(TuplesKt.to("error", var10002)));
      }
   }

   public final void stopTailscalePing() {
      this.tailscalePingGen.incrementAndGet();
      TailscalePingSession var10000 = this.tailscalePingSession.getAndSet(null);
      if (var10000 != null) {
         TailscalePingSession var1 = var10000;

         Object var2;
         try {
            int $i$a$_runCatching_BoxCommandClient$stopTailscalePing$1_1_604_0 = 0;
            var1.close();
            var2 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }

         KotlinResult.box(var2);
      }

      CommandClientSharedKt.disconnectClient(this.tailscalePingClient, "stopTailscalePing");
   }

   public final void startConnectionTest(
      @NotNull String link,
      @NotNull String packageName,
      int depth,
      boolean fresh,
      @NotNull String userAgent,
      int maxBytes,
      @NotNull List<? extends List<String>> headers
   ) {
      Intrinsics.checkNotNullParameter(link, "link");
      Intrinsics.checkNotNullParameter(packageName, "packageName");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(headers, "headers");
      this.stopConnectionTest();
      int gen = this.connTestGen.incrementAndGet();
      BoxCommandClient var9 = this;

      Object $this$startConnectionTest_u24lambda_u240_1;
      try {
         $this$startConnectionTest_u24lambda_u240_1 = var9;
         int $i$a$_runCatching_BoxCommandClient$startConnectionTest$1_1_650_0 = 0;
         CommandClient client_1 = new CommandClient(new CcPingHandler(), new CommandClientOptions());
         client_1.connect();
         CommandClient var10000 = $this$startConnectionTest_u24lambda_u240_1.connTestClient.getAndSet(client_1);
         if (var10000 != null) {
            CommandClient var13 = var10000;

            Object var14;
            try {
               int $i$a$_runCatching_BoxCommandClient$startConnectionTest$1$1_2_653_1 = 0;
               var13.disconnect();
               var14 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var20) {
               var14 = KotlinResult.ok(ResultKt.createFailure(var20));
            }

            KotlinResult.box(var14);
         }

         ConnectionTestRequest var25 = Libbox.newConnectionTestRequest();
         int $i$a$_apply_BoxCommandClient$startConnectionTest$1$request$1_3_654_1 = 0;
         var25.setLink(link);
         var25.setPackageName(ConnTestInbound.INSTANCE.packageFor(packageName));
         var25.setInbound(ConnTestInbound.INSTANCE.current(BoxApplication.Companion.getApplication()));
         var25.setAppDNS(true);
         var25.setDepth(depth);
         var25.setFresh(fresh);
         HTTPHeaders var32 = BoxCommandClientKt.userAgentHeaders(userAgent, headers);
         if (var32 != null) {
            HTTPHeaders it_4 = var32;
            int $i$a$_let_BoxCommandClient$startConnectionTest$1$request$1$1_4_665_3 = 0;
            var25.setHeaders(it_4);
         }

         if (maxBytes > 0) {
            var25.setMaxBytes(maxBytes);
         }

         ConnectionTestSession session_1 = client_1.startConnectionTest(var25, $this$startConnectionTest_u24lambda_u240_1.new ConnectionTestCallback(gen));
         ConnectionTestSession var33 = $this$startConnectionTest_u24lambda_u240_1.connTestSession.getAndSet(session_1);
         Result var34;
         if (var33 != null) {
            ConnectionTestSession var29 = var33;

            Object var30;
            try {
               int $i$a$_runCatching_BoxCommandClient$startConnectionTest$1$2_5_669_1 = 0;
               var29.cancel();
               var30 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var19) {
               var30 = KotlinResult.ok(ResultKt.createFailure(var19));
            }

            var34 = KotlinResult.box(var30);
         } else {
            var34 = null;
         }

         $this$startConnectionTest_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(var34);
      } catch (Throwable var21) {
         $this$startConnectionTest_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var21));
      }

      Throwable var35 = KotlinResult.exceptionOrNull($this$startConnectionTest_u24lambda_u240_1);
      if (var35 != null) {
         $this$startConnectionTest_u24lambda_u240_1 = var35;
         int $i$a$_onFailure_BoxCommandClient$startConnectionTest$2_7_670_0 = 0;
         Log.w("BoxCommandClient", "startConnectionTest failed (gen=" + gen + "): " + ((Throwable)$this$startConnectionTest_u24lambda_u240_1).getMessage());
         EventEmitter var36 = this.connTestEmitter;
         Pair[] var27 = new Pair[]{TuplesKt.to("event", "error"), null};
         String var10004 = ((Throwable)$this$startConnectionTest_u24lambda_u240_1).getMessage();
         if (var10004 == null) {
            var10004 = "failed";
         }

         var27[1] = TuplesKt.to("message", var10004);
         var36.offer(MapsKt.mapOf(var27));
      }
   }

   // $VF: synthetic method
   public static void startConnectionTest$default(
      BoxCommandClient var0, String var1, String var2, int var3, boolean var4, String var5, int var6, List var7, int var8, Object var9
   ) {
      if ((var8 & 16) != 0) {
         var5 = "";
      }

      if ((var8 & 32) != 0) {
         var6 = 0;
      }

      if ((var8 & 64) != 0) {
         var7 = CollectionsKt.emptyList();
      }

      var0.startConnectionTest(var1, var2, var3, var4, var5, var6, var7);
   }

   public final void stopConnectionTest() {
      this.connTestGen.incrementAndGet();
      ConnectionTestSession var10000 = this.connTestSession.getAndSet(null);
      if (var10000 != null) {
         ConnectionTestSession var1 = var10000;

         Object var2;
         try {
            int $i$a$_runCatching_BoxCommandClient$stopConnectionTest$1_1_678_0 = 0;
            var1.cancel();
            var2 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var4) {
            var2 = KotlinResult.ok(ResultKt.createFailure(var4));
         }

         KotlinResult.box(var2);
      }

      CommandClientSharedKt.disconnectClient(this.connTestClient, "stopConnectionTest");
   }

   private final Map<String, Object> connTestStageMap(ConnectionTestStage stage) {
      Pair[] var2 = new Pair[10];
      var2[0] = TuplesKt.to("event", "stage");
      var2[1] = TuplesKt.to("id", stage.id());
      var2[2] = TuplesKt.to("parent", stage.parent());
      String var10003 = stage.kind();
      if (var10003 == null) {
         var10003 = "";
      }

      var2[3] = TuplesKt.to("kind", var10003);
      var10003 = stage.subject();
      if (var10003 == null) {
         var10003 = "";
      }

      var2[4] = TuplesKt.to("subject", var10003);
      var2[5] = TuplesKt.to("start_ms", stage.startMs());
      var2[6] = TuplesKt.to("duration_ms", stage.durationMs());
      var2[7] = TuplesKt.to("result", stage.result());
      var10003 = stage.errorMessage();
      if (var10003 == null) {
         var10003 = "";
      }

      var2[8] = TuplesKt.to("error", var10003);
      var2[9] = TuplesKt.to("attrs", this.connTestAttrs(stage.attrs()));
      return MapsKt.mapOf(var2);
   }

   private final Map<String, Object> connTestResultMap(ConnectionTestResult result) {
      ArrayList findings = new ArrayList();
      ConnectionTestFindingIterator it = result.findings();

      while (it != null && it.hasNext()) {
         ConnectionTestFinding var10000 = it.next();
         if (var10000 != null) {
            ConnectionTestFinding f = var10000;
            ArrayList stages = new ArrayList();
            Int32Iterator si = f.stages();

            while (si != null && si.hasNext()) {
               stages.add(si.next());
            }

            Pair[] var7 = new Pair[4];
            String var10004 = f.code();
            if (var10004 == null) {
               var10004 = "";
            }

            var7[0] = TuplesKt.to("code", var10004);
            var7[1] = TuplesKt.to("level", f.level());
            var7[2] = TuplesKt.to("stages", stages);
            var7[3] = TuplesKt.to("attrs", this.connTestAttrs(f.attrs()));
            findings.add(MapsKt.mapOf(var7));
         }
      }

      Pair[] var8 = new Pair[13];
      var8[0] = TuplesKt.to("event", "result");
      String var10003 = result.errorMessage();
      if (var10003 == null) {
         var10003 = "";
      }

      var8[1] = TuplesKt.to("error", var10003);
      var8[2] = TuplesKt.to("root_cause", result.rootCause());
      var8[3] = TuplesKt.to("findings", findings);
      var8[4] = TuplesKt.to("http_status", result.httpStatus());
      var10003 = result.contentType();
      if (var10003 == null) {
         var10003 = "";
      }

      var8[5] = TuplesKt.to("content_type", var10003);
      byte[] var10 = result.body();
      var8[6] = TuplesKt.to("body_bytes", var10 != null ? var10.length : 0);
      byte[] var11 = result.body();
      if (var11 == null) {
         var11 = new byte[0];
      }

      var8[7] = TuplesKt.to("body", var11);
      var8[8] = TuplesKt.to("headers", BoxCommandClientKt.httpHeaderPairs(result.headers()));
      var8[9] = TuplesKt.to("headers_truncated", result.headersTruncated());
      var8[10] = TuplesKt.to("truncated", result.truncated());
      var8[11] = TuplesKt.to("elapsed_ms", result.elapsedMs());
      var8[12] = TuplesKt.to("stages_truncated", result.stagesTruncated());
      return MapsKt.mapOf(var8);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @NotNull
   public final Map<String, Object> connectionTestOnce(
      @NotNull String link, @NotNull String outboundTag, @NotNull String userAgent, int maxBytes, @NotNull List<? extends List<String>> headers, int timeoutMs
   ) {
      Intrinsics.checkNotNullParameter(link, "link");
      Intrinsics.checkNotNullParameter(outboundTag, "outboundTag");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(headers, "headers");
      CommandClient var10000 = this.ensureTestClient();
      if (var10000 == null) {
         return MapsKt.mapOf(TuplesKt.to("error", "command client not connected"));
      } else {
         CommandClient client = var10000;
         final CountDownLatch done = new CountDownLatch(1);
         final ConcurrentLinkedQueue stages = new ConcurrentLinkedQueue();
         final AtomicReference out = new AtomicReference(null);
         var handler = new ConnectionTestHandler() {
            public void onStage(ConnectionTestStage stage) {
               var var2 = this;
               ConcurrentLinkedQueue var3 = stages;
               BoxCommandClient var4 = BoxCommandClient.this;

               try {
                  Object $this$onStage_u24lambda_u240_1 = var2;
                  int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$handler$1$onStage$1_1_749_0 = 0;
                  if (stage != null) {
                     var3.add(var4.connTestStageMap(stage));
                  }

                  $this$onStage_u24lambda_u240_1 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var7) {
                  Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
               }
            }

            public void onResult(ConnectionTestResult result) {
               var var2 = this;
               AtomicReference var3 = out;
               BoxCommandClient var4 = BoxCommandClient.this;

               try {
                  Object $this$onResult_u24lambda_u241_1 = var2;
                  int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$handler$1$onResult$1_1_753_0 = 0;
                  if (result != null) {
                     var3.compareAndSet(null, var4.connTestResultMap(result));
                  }

                  $this$onResult_u24lambda_u241_1 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var7) {
                  Object var5 = KotlinResult.ok(ResultKt.createFailure(var7));
               }

               done.countDown();
            }

            public void onError(String message) {
               var var2 = this;
               AtomicReference var3 = out;

               try {
                  Object $this$onError_u24lambda_u242_1 = var2;
                  int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$handler$1$onError$1_1_760_0 = 0;
                  Pair[] var6 = new Pair[]{TuplesKt.to("event", "error"), null};
                  String var10005 = message;
                  if (message == null) {
                     var10005 = "failed";
                  }

                  var6[1] = TuplesKt.to("message", var10005);
                  $this$onError_u24lambda_u242_1 = KotlinResult.ok(var3.compareAndSet(null, MapsKt.mapOf(var6)));
               } catch (Throwable var7) {
                  Object var4 = KotlinResult.ok(ResultKt.createFailure(var7));
               }

               done.countDown();
            }
         };
         BoxCommandClient ms = this;

         Object $this$connectionTestOnce_u24lambda_u240_1;
         try {
            $this$connectionTestOnce_u24lambda_u240_1 = ms;
            int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$session$1_1_766_0 = 0;
            ConnectionTestRequest var16 = Libbox.newConnectionTestRequest();
            int $i$a$_apply_BoxCommandClient$connectionTestOnce$session$1$request$1_2_767_1 = 0;
            var16.setLink(link);
            var16.setOutboundTag(outboundTag);
            var16.setDepth(0);
            HTTPHeaders var74 = BoxCommandClientKt.userAgentHeaders(userAgent, headers);
            if (var74 != null) {
               HTTPHeaders it_3 = var74;
               int $i$a$_let_BoxCommandClient$connectionTestOnce$session$1$request$1$1_3_771_2 = 0;
               var16.setHeaders(it_3);
            }

            if (maxBytes > 0) {
               var16.setMaxBytes(maxBytes);
            }

            $this$connectionTestOnce_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(client.startConnectionTest(var16, handler));
         } catch (Throwable var35) {
            $this$connectionTestOnce_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var35));
         }

         Throwable var75 = KotlinResult.exceptionOrNull($this$connectionTestOnce_u24lambda_u240_1);
         if (var75 == null) {
            ConnectionTestSession session = (ConnectionTestSession)$this$connectionTestOnce_u24lambda_u240_1;
            boolean var29 = false /* VF: Semaphore variable */;

            Map r;
            label189: {
               Map var51;
               label190: {
                  Map var47;
                  label191: {
                     try {
                        var29 = true;
                        long msx = timeoutMs > 0 ? timeoutMs : 30000L;
                        if (!done.await(msx, TimeUnit.MILLISECONDS)) {
                           r = MapsKt.mapOf(TuplesKt.to("error", "timeout"));
                           var29 = false;
                           break label189;
                        }

                        Map var76 = (Map)out.get();
                        if (var76 == null) {
                           var51 = MapsKt.mapOf(TuplesKt.to("error", "no result"));
                           var29 = false;
                           break label190;
                        }

                        r = var76;
                        if (Intrinsics.areEqual(r.get("event"), "error")) {
                           Object var77 = r.get("message");
                           if (var77 == null) {
                              var77 = "failed";
                           }

                           var47 = MapsKt.mapOf(TuplesKt.to("error", var77));
                           var29 = false;
                           break label191;
                        }

                        Pair[] var45 = new Pair[]{TuplesKt.to("stages", new ArrayList(stages)), TuplesKt.to("result", r)};
                        var47 = MapsKt.mapOf(var45);
                        var29 = false;
                     } finally {
                        if (var29) {
                           try {
                              int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$1_10_785_0 = 0;
                              session.cancel();
                              Object var44 = KotlinResult.ok(Unit.INSTANCE);
                           } catch (Throwable var30) {
                              Object var43 = KotlinResult.ok(ResultKt.createFailure(var30));
                           }
                        }
                     }

                     BoxCommandClient var49 = this;

                     try {
                        Object $this$connectionTestOnce_u24lambda_u242_8 = var49;
                        int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$1_8_785_0 = 0;
                        session.cancel();
                        $this$connectionTestOnce_u24lambda_u242_8 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
                     } catch (Throwable var34) {
                        Object var55 = KotlinResult.ok(ResultKt.createFailure(var34));
                     }

                     return var47;
                  }

                  BoxCommandClient var50 = this;

                  try {
                     Object $this$connectionTestOnce_u24lambda_u242_7 = var50;
                     int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$1_7_785_0 = 0;
                     session.cancel();
                     $this$connectionTestOnce_u24lambda_u242_7 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var33) {
                     Object var58 = KotlinResult.ok(ResultKt.createFailure(var33));
                  }

                  return var47;
               }

               BoxCommandClient var61 = this;

               try {
                  Object $this$connectionTestOnce_u24lambda_u242_6 = var61;
                  int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$1_6_785_0 = 0;
                  session.cancel();
                  $this$connectionTestOnce_u24lambda_u242_6 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var32) {
                  Object var65 = KotlinResult.ok(ResultKt.createFailure(var32));
               }

               return var51;
            }

            BoxCommandClient var48 = this;

            try {
               Object $this$connectionTestOnce_u24lambda_u242_5 = var48;
               int $i$a$_runCatching_BoxCommandClient$connectionTestOnce$1_5_785_0 = 0;
               session.cancel();
               $this$connectionTestOnce_u24lambda_u242_5 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var31) {
               Object var52 = KotlinResult.ok(ResultKt.createFailure(var31));
            }

            return r;
         } else {
            $this$connectionTestOnce_u24lambda_u240_1 = var75;
            int $i$a$_getOrElse_BoxCommandClient$connectionTestOnce$session$2_4_775_0 = 0;
            String var10001 = ((Throwable)$this$connectionTestOnce_u24lambda_u240_1).getMessage();
            if (var10001 == null) {
               var10001 = "start connection test failed";
            }

            return MapsKt.mapOf(TuplesKt.to("error", var10001));
         }
      }
   }

   private final ArrayList<Map<String, String>> connTestAttrs(ConnectionTestAttrIterator iter) {
      ArrayList out = new ArrayList();

      while (iter != null && iter.hasNext()) {
         ConnectionTestAttr var10000 = iter.next();
         if (var10000 != null) {
            ConnectionTestAttr a = var10000;
            Pair[] var4 = new Pair[2];
            String var10004 = a.key();
            if (var10004 == null) {
               var10004 = "";
            }

            var4[0] = TuplesKt.to("key", var10004);
            var10004 = a.value();
            if (var10004 == null) {
               var10004 = "";
            }

            var4[1] = TuplesKt.to("value", var10004);
            out.add(MapsKt.mapOf(var4));
         }
      }

      return out;
   }

   @NotNull
   public final Map<String, Object> urlTestOutbound(@NotNull String tag, @NotNull String link, int timeoutMs) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(link, "link");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Pair[] var13 = new Pair[]{TuplesKt.to("delay", 0), TuplesKt.to("error", "command client not connected")};
         return MapsKt.mapOf(var13);
      } else {
         CommandClient client = var10000;
         BoxCommandClient var5 = this;

         Object $this$urlTestOutbound_u24lambda_u240_1;
         try {
            $this$urlTestOutbound_u24lambda_u240_1 = var5;
            int $i$a$_runCatching_BoxCommandClient$urlTestOutbound$1_1_834_0 = 0;
            URLTestOutboundResult var16 = client.urlTestOutbound(tag, link, timeoutMs);
            Intrinsics.checkNotNullExpressionValue(var16, "urlTestOutbound(...)");
            URLTestOutboundResult r_1 = var16;
            Pair[] var9 = new Pair[]{TuplesKt.to("delay", r_1.getDelay()), TuplesKt.to("error", r_1.getError())};
            $this$urlTestOutbound_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(MapsKt.mapOf(var9));
         } catch (Throwable var10) {
            $this$urlTestOutbound_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var10));
         }

         Throwable var17 = KotlinResult.exceptionOrNull($this$urlTestOutbound_u24lambda_u240_1);
         if (var17 == null) {
            var10000 = (CommandClient)$this$urlTestOutbound_u24lambda_u240_1;
         } else {
            $this$urlTestOutbound_u24lambda_u240_1 = var17;
            int $i$a$_getOrElse_BoxCommandClient$urlTestOutbound$2_2_837_0 = 0;
            Pair[] var15 = new Pair[]{TuplesKt.to("delay", 0), null};
            String var10003 = ((Throwable)$this$urlTestOutbound_u24lambda_u240_1).getMessage();
            if (var10003 == null) {
               var10003 = "urlTestOutbound failed";
            }

            var15[1] = TuplesKt.to("error", var10003);
            var10000 = MapsKt.mapOf(var15);
         }

         return (Map<String, Object>)var10000;
      }
   }

   @NotNull
   public final Map<String, Object> getUrlViaOutbound(
      @NotNull String tag, @NotNull String link, int timeoutMs, int maxBytes, @NotNull String userAgent, @NotNull List<? extends List<String>> headers
   ) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(link, "link");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      Intrinsics.checkNotNullParameter(headers, "headers");
      CommandClient var10000 = this.ensureTestClient();
      if (var10000 == null) {
         return MapsKt.mapOf(TuplesKt.to("error", "command client not connected"));
      } else {
         CommandClient client = var10000;
         BoxCommandClient var8 = this;

         Object $this$getUrlViaOutbound_u24lambda_u240_1;
         try {
            $this$getUrlViaOutbound_u24lambda_u240_1 = var8;
            int $i$a$_runCatching_BoxCommandClient$getUrlViaOutbound$1_1_862_0 = 0;
            GetURLResult var16 = client.getURLViaOutbound(tag, link, timeoutMs, maxBytes, BoxCommandClientKt.userAgentHeaders(userAgent, headers));
            Intrinsics.checkNotNullExpressionValue(var16, "getURLViaOutbound(...)");
            GetURLResult r_1 = var16;
            $this$getUrlViaOutbound_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(BoxCommandClientKt.getUrlResultMap(r_1));
         } catch (Throwable var12) {
            $this$getUrlViaOutbound_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var12));
         }

         Throwable var17 = KotlinResult.exceptionOrNull($this$getUrlViaOutbound_u24lambda_u240_1);
         if (var17 == null) {
            var10000 = (CommandClient)$this$getUrlViaOutbound_u24lambda_u240_1;
         } else {
            $this$getUrlViaOutbound_u24lambda_u240_1 = var17;
            int $i$a$_getOrElse_BoxCommandClient$getUrlViaOutbound$2_2_867_0 = 0;
            String var10001 = ((Throwable)$this$getUrlViaOutbound_u24lambda_u240_1).getMessage();
            if (var10001 == null) {
               var10001 = "getURLViaOutbound failed";
            }

            var10000 = MapsKt.mapOf(TuplesKt.to("error", var10001));
         }

         return (Map<String, Object>)var10000;
      }
   }

   // $VF: synthetic method
   public static Map getUrlViaOutbound$default(
      BoxCommandClient var0, String var1, String var2, int var3, int var4, String var5, List var6, int var7, Object var8
   ) {
      if ((var7 & 32) != 0) {
         var6 = CollectionsKt.emptyList();
      }

      return var0.getUrlViaOutbound(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   public final Map<String, Object> stunTest(@NotNull String server, @NotNull String tag, int timeoutMs) {
      Intrinsics.checkNotNullParameter(server, "server");
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensureTestClient();
      if (var10000 == null) {
         return MapsKt.mapOf(TuplesKt.to("error", "command client not connected"));
      } else {
         CommandClient client = var10000;
         return StunTestBridge.INSTANCE.run(client, server, tag, timeoutMs);
      }
   }

   @NotNull
   public final Map<String, Object> networkQualityTest(@NotNull String configUrl, @NotNull String tag, int maxRuntimeSeconds) {
      Intrinsics.checkNotNullParameter(configUrl, "configUrl");
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensureTestClient();
      if (var10000 == null) {
         return MapsKt.mapOf(TuplesKt.to("error", "command client not connected"));
      } else {
         CommandClient client = var10000;
         return NetworkQualityBridge.INSTANCE.run(client, configUrl, tag, maxRuntimeSeconds);
      }
   }

   public final boolean urlTestGroup(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$urlTestGroup_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$urlTestGroup$client$1_1_894_0 = 0;
         Log.w("BoxCommandClient", "urlTestGroup: no command client (paused/down)");
         return false;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var3 = this;

         Object $this$urlTestGroup_u24lambda_u241_2;
         try {
            $this$urlTestGroup_u24lambda_u241_2 = var3;
            int $i$a$_runCatching_BoxCommandClient$urlTestGroup$1_2_898_0 = 0;
            client.urlTest(tag);
            $this$urlTestGroup_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(true);
         } catch (Throwable var7) {
            $this$urlTestGroup_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var7));
         }

         Throwable var12 = KotlinResult.exceptionOrNull($this$urlTestGroup_u24lambda_u241_2);
         if (var12 == null) {
            var10000 = (CommandClient)$this$urlTestGroup_u24lambda_u241_2;
         } else {
            $this$urlTestGroup_u24lambda_u241_2 = var12;
            int $i$a$_getOrElse_BoxCommandClient$urlTestGroup$2_3_899_0 = 0;
            Log.w("BoxCommandClient", "urlTestGroup failed: " + ((Throwable)$this$urlTestGroup_u24lambda_u241_2).getMessage());
            var10000 = false;
         }

         return (Boolean)var10000;
      }
   }

   private final CommandClient ensurePingClient() {
      return CommandClientSharedKt.ensureUnaryClient(this.pingClient);
   }

   private final CommandClient ensureTestClient() {
      return CommandClientSharedKt.ensureUnaryClient(this.testClient);
   }

   public final void cancelPing() {
      Thread var1 = new Thread(() -> BoxCommandClient.cancelPing$lambda$0(this), "lxbox-cc-cancel");
      int $i$a$_apply_BoxCommandClient$cancelPing$2_1_925_0 = 0;
      var1.setDaemon(true);
      var1.start();
   }

   @Nullable
   public final List<Map<String, Object>> getRules() {
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$getRules_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$getRules$client$1_1_934_0 = 0;
         Log.w("BoxCommandClient", "getRules: no command client (paused/down)");
         return null;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var2 = this;

         Object $this$getRules_u24lambda_u241_2;
         try {
            $this$getRules_u24lambda_u241_2 = var2;
            int $i$a$_runCatching_BoxCommandClient$getRules$1_2_938_0 = 0;
            ArrayList out_2 = new ArrayList();
            RuleIterator var15 = client.getRules();
            Intrinsics.checkNotNullExpressionValue(var15, "getRules(...)");
            RuleIterator it_2 = var15;

            while (it_2.hasNext()) {
               Rule r_2 = it_2.next();
               Pair[] var8 = new Pair[]{
                  TuplesKt.to("type", r_2.getType()),
                  TuplesKt.to("payload", r_2.getPayload()),
                  TuplesKt.to("action", r_2.getAction()),
                  TuplesKt.to("isDNS", r_2.getIsDNS()),
                  TuplesKt.to("index", r_2.getIndex()),
                  TuplesKt.to("matchCount", r_2.getMatchCount()),
                  TuplesKt.to("upload", r_2.getUpload()),
                  TuplesKt.to("download", r_2.getDownload())
               };
               out_2.add(MapsKt.mapOf(var8));
            }

            $this$getRules_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(out_2);
         } catch (Throwable var9) {
            $this$getRules_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var16 = KotlinResult.exceptionOrNull($this$getRules_u24lambda_u241_2);
         if (var16 == null) {
            var10000 = (CommandClient)$this$getRules_u24lambda_u241_2;
         } else {
            $this$getRules_u24lambda_u241_2 = var16;
            int $i$a$_getOrElse_BoxCommandClient$getRules$2_3_957_0 = 0;
            Log.w("BoxCommandClient", "getRules RPC failed: " + ((Throwable)$this$getRules_u24lambda_u241_2).getMessage());
            var10000 = null;
         }

         return (List<Map<String, Object>>)var10000;
      }
   }

   @Nullable
   public final List<Map<String, Object>> getGroups() {
      return CommandClientSharedKt.getGroupsVia(this.ensurePingClient());
   }

   @Nullable
   public final Map<String, Object> getGroup(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      return CommandClientSharedKt.getGroupVia(this.ensurePingClient(), tag);
   }

   @Nullable
   public final List<Map<String, Object>> getOutbounds() {
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$getOutbounds_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$getOutbounds$client$1_1_986_0 = 0;
         Log.w("BoxCommandClient", "getOutbounds: no command client (paused/down)");
         return null;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var2 = this;

         Object $this$getOutbounds_u24lambda_u241_2;
         try {
            $this$getOutbounds_u24lambda_u241_2 = var2;
            int $i$a$_runCatching_BoxCommandClient$getOutbounds$1_2_990_0 = 0;
            ArrayList out_2 = new ArrayList();
            OutboundGroupItemIterator it_2 = client.getOutbounds();

            while (it_2.hasNext()) {
               OutboundGroupItem item_2 = it_2.next();
               Pair[] var8 = new Pair[]{
                  TuplesKt.to("tag", item_2.getTag()),
                  TuplesKt.to("type", item_2.getType()),
                  TuplesKt.to("urlTestDelay", item_2.getURLTestDelay()),
                  TuplesKt.to("urlTestTime", item_2.getURLTestTime()),
                  TuplesKt.to("endpointState", item_2.getEndpointState()),
                  TuplesKt.to("idleSinceSeconds", item_2.getIdleSinceSeconds())
               };
               out_2.add(MapsKt.mapOf(var8));
            }

            $this$getOutbounds_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(out_2);
         } catch (Throwable var9) {
            $this$getOutbounds_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var15 = KotlinResult.exceptionOrNull($this$getOutbounds_u24lambda_u241_2);
         if (var15 == null) {
            var10000 = (CommandClient)$this$getOutbounds_u24lambda_u241_2;
         } else {
            $this$getOutbounds_u24lambda_u241_2 = var15;
            int $i$a$_getOrElse_BoxCommandClient$getOutbounds$2_3_1005_0 = 0;
            Log.d("BoxCommandClient", "getOutbounds unavailable: " + ((Throwable)$this$getOutbounds_u24lambda_u241_2).getMessage());
            var10000 = null;
         }

         return (List<Map<String, Object>>)var10000;
      }
   }

   @Nullable
   public final List<Map<String, Object>> getDnsGroups() {
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$getDnsGroups_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$getDnsGroups$client$1_1_1028_0 = 0;
         Log.w("BoxCommandClient", "getDnsGroups: no command client (paused/down)");
         return null;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var2 = this;

         Object $this$getDnsGroups_u24lambda_u241_2;
         try {
            $this$getDnsGroups_u24lambda_u241_2 = var2;
            int $i$a$_runCatching_BoxCommandClient$getDnsGroups$1_2_1032_0 = 0;
            ArrayList out_2 = new ArrayList();
            DnsGroupIterator it_2 = client.getDNSGroups();

            while (it_2.hasNext()) {
               DnsGroup g_2 = it_2.next();
               ArrayList members_2 = new ArrayList();
               DnsGroupMemberIterator mi_2 = g_2.members();

               while (mi_2.hasNext()) {
                  DnsGroupMember m_2 = mi_2.next();
                  Pair[] var11 = new Pair[]{
                     TuplesKt.to("tag", m_2.getTag()),
                     TuplesKt.to("serverType", m_2.getServerType()),
                     TuplesKt.to("clean", m_2.getClean()),
                     TuplesKt.to("liveErrors", m_2.getLiveErrors()),
                     TuplesKt.to("lastErrorAgeMs", m_2.getLastErrorAgeMs()),
                     TuplesKt.to("liveWins", m_2.getLiveWins()),
                     TuplesKt.to("current", m_2.getCurrent()),
                     TuplesKt.to("lastRttMs", m_2.getLastRTTMs())
                  };
                  members_2.add(MapsKt.mapOf(var11));
               }

               Pair[] var18 = new Pair[]{
                  TuplesKt.to("tag", g_2.getTag()),
                  TuplesKt.to("mode", g_2.getMode()),
                  TuplesKt.to("current", g_2.getCurrent()),
                  TuplesKt.to("members", members_2)
               };
               out_2.add(MapsKt.mapOf(var18));
            }

            $this$getDnsGroups_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(out_2);
         } catch (Throwable var12) {
            $this$getDnsGroups_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var12));
         }

         Throwable var19 = KotlinResult.exceptionOrNull($this$getDnsGroups_u24lambda_u241_2);
         if (var19 == null) {
            var10000 = (CommandClient)$this$getDnsGroups_u24lambda_u241_2;
         } else {
            $this$getDnsGroups_u24lambda_u241_2 = var19;
            int $i$a$_getOrElse_BoxCommandClient$getDnsGroups$2_3_1061_0 = 0;
            Log.d("BoxCommandClient", "getDnsGroups unavailable: " + ((Throwable)$this$getDnsGroups_u24lambda_u241_2).getMessage());
            var10000 = null;
         }

         return (List<Map<String, Object>>)var10000;
      }
   }

   @Nullable
   public final String getRunningConfig() {
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$getRunningConfig_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$getRunningConfig$client$1_1_1083_0 = 0;
         Log.w("BoxCommandClient", "getRunningConfig: no command client (paused/down)");
         return null;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var2 = this;

         Object $this$getRunningConfig_u24lambda_u241_2;
         try {
            $this$getRunningConfig_u24lambda_u241_2 = var2;
            int $i$a$_runCatching_BoxCommandClient$getRunningConfig$1_2_1087_0 = 0;
            String var5 = client.getRunningConfig().content();
            int $i$a$_takeIf_BoxCommandClient$getRunningConfig$1$1_3_1088_2 = 0;
            Intrinsics.checkNotNull(var5);
            $this$getRunningConfig_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(var5.length() > 0 ? var5 : null);
         } catch (Throwable var8) {
            $this$getRunningConfig_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var14 = KotlinResult.exceptionOrNull($this$getRunningConfig_u24lambda_u241_2);
         if (var14 == null) {
            var10000 = (CommandClient)$this$getRunningConfig_u24lambda_u241_2;
         } else {
            $this$getRunningConfig_u24lambda_u241_2 = var14;
            int $i$a$_getOrElse_BoxCommandClient$getRunningConfig$2_4_1089_0 = 0;
            Log.d("BoxCommandClient", "getRunningConfig unavailable: " + ((Throwable)$this$getRunningConfig_u24lambda_u241_2).getMessage());
            var10000 = null;
         }

         return (String)var10000;
      }
   }

   @Nullable
   public final String getEffectiveConfig() {
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$getEffectiveConfig_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$getEffectiveConfig$client$1_1_1101_0 = 0;
         Log.w("BoxCommandClient", "getEffectiveConfig: no command client (paused/down)");
         return null;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var2 = this;

         Object $this$getEffectiveConfig_u24lambda_u241_2;
         try {
            $this$getEffectiveConfig_u24lambda_u241_2 = var2;
            int $i$a$_runCatching_BoxCommandClient$getEffectiveConfig$1_2_1105_0 = 0;
            String var5 = client.getEffectiveConfig().content();
            int $i$a$_takeIf_BoxCommandClient$getEffectiveConfig$1$1_3_1106_2 = 0;
            Intrinsics.checkNotNull(var5);
            $this$getEffectiveConfig_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(var5.length() > 0 ? var5 : null);
         } catch (Throwable var8) {
            $this$getEffectiveConfig_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var14 = KotlinResult.exceptionOrNull($this$getEffectiveConfig_u24lambda_u241_2);
         if (var14 == null) {
            var10000 = (CommandClient)$this$getEffectiveConfig_u24lambda_u241_2;
         } else {
            $this$getEffectiveConfig_u24lambda_u241_2 = var14;
            int $i$a$_getOrElse_BoxCommandClient$getEffectiveConfig$2_4_1107_0 = 0;
            Log.d("BoxCommandClient", "getEffectiveConfig unavailable: " + ((Throwable)$this$getEffectiveConfig_u24lambda_u241_2).getMessage());
            var10000 = null;
         }

         return (String)var10000;
      }
   }

   @Nullable
   public final String getOutboundConfig(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$getOutboundConfig_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$getOutboundConfig$client$1_1_1117_0 = 0;
         Log.w("BoxCommandClient", "getOutboundConfig: no command client (paused/down)");
         return null;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var3 = this;

         Object $this$getOutboundConfig_u24lambda_u241_2;
         try {
            $this$getOutboundConfig_u24lambda_u241_2 = var3;
            int $i$a$_runCatching_BoxCommandClient$getOutboundConfig$1_2_1121_0 = 0;
            String var6 = client.getOutboundConfig(tag).content();
            int $i$a$_takeIf_BoxCommandClient$getOutboundConfig$1$1_3_1122_2 = 0;
            Intrinsics.checkNotNull(var6);
            $this$getOutboundConfig_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(var6.length() > 0 ? var6 : null);
         } catch (Throwable var9) {
            $this$getOutboundConfig_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var15 = KotlinResult.exceptionOrNull($this$getOutboundConfig_u24lambda_u241_2);
         if (var15 == null) {
            var10000 = (CommandClient)$this$getOutboundConfig_u24lambda_u241_2;
         } else {
            $this$getOutboundConfig_u24lambda_u241_2 = var15;
            int $i$a$_getOrElse_BoxCommandClient$getOutboundConfig$2_4_1123_0 = 0;
            Log.d("BoxCommandClient", "getOutboundConfig(" + tag + ") unavailable: " + ((Throwable)$this$getOutboundConfig_u24lambda_u241_2).getMessage());
            var10000 = null;
         }

         return (String)var10000;
      }
   }

   @Nullable
   public final Map<String, Object> getPool(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$getPool_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$getPool$client$1_1_1134_0 = 0;
         Log.w("BoxCommandClient", "getPool: no command client (paused/down)");
         return null;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var3 = this;

         Object $this$getPool_u24lambda_u241_2;
         try {
            $this$getPool_u24lambda_u241_2 = var3;
            int $i$a$_runCatching_BoxCommandClient$getPool$1_2_1138_0 = 0;
            PoolState state_2 = client.getPoolState(tag);
            ArrayList slots_2 = new ArrayList();
            PoolSlotIterator var18 = state_2.slots();
            Intrinsics.checkNotNullExpressionValue(var18, "slots(...)");
            PoolSlotIterator it_2 = var18;

            while (it_2.hasNext()) {
               PoolSlot s_2 = it_2.next();
               Pair[] var10 = new Pair[]{
                  TuplesKt.to("slot", s_2.getSlot()),
                  TuplesKt.to("tag", s_2.getTag()),
                  TuplesKt.to("delay", s_2.getDelay()),
                  TuplesKt.to("quarantined", s_2.getQuarantined()),
                  TuplesKt.to("connections", s_2.getConnections()),
                  TuplesKt.to("confirmedFailures", s_2.getConfirmedFailures())
               };
               slots_2.add(MapsKt.mapOf(var10));
            }

            Pair[] var17 = new Pair[]{
               TuplesKt.to("slots", slots_2),
               TuplesKt.to("shiftedKeys", state_2.getShiftedKeys()),
               TuplesKt.to("markedKeys", state_2.getMarkedKeys()),
               TuplesKt.to("frozen", state_2.getFrozen()),
               TuplesKt.to("frozenSeconds", state_2.getFrozenSeconds())
            };
            $this$getPool_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(MapsKt.mapOf(var17));
         } catch (Throwable var11) {
            $this$getPool_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var11));
         }

         Throwable var19 = KotlinResult.exceptionOrNull($this$getPool_u24lambda_u241_2);
         if (var19 == null) {
            var10000 = (CommandClient)$this$getPool_u24lambda_u241_2;
         } else {
            $this$getPool_u24lambda_u241_2 = var19;
            int $i$a$_getOrElse_BoxCommandClient$getPool$2_3_1160_0 = 0;
            Log.w("BoxCommandClient", "getPool RPC failed: " + ((Throwable)$this$getPool_u24lambda_u241_2).getMessage());
            var10000 = null;
         }

         return (Map<String, Object>)var10000;
      }
   }

   public final boolean selectOutbound(@NotNull String group, @NotNull String tag) {
      Intrinsics.checkNotNullParameter(group, "group");
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$selectOutbound_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$selectOutbound$client$1_1_1171_0 = 0;
         Log.w("BoxCommandClient", "selectOutbound: no command client (paused/down)");
         return false;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var4 = this;

         Object $this$selectOutbound_u24lambda_u241_2;
         try {
            $this$selectOutbound_u24lambda_u241_2 = var4;
            int $i$a$_runCatching_BoxCommandClient$selectOutbound$1_2_1175_0 = 0;
            client.selectOutbound(group, tag);
            $this$selectOutbound_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(true);
         } catch (Throwable var8) {
            $this$selectOutbound_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var13 = KotlinResult.exceptionOrNull($this$selectOutbound_u24lambda_u241_2);
         if (var13 == null) {
            var10000 = (CommandClient)$this$selectOutbound_u24lambda_u241_2;
         } else {
            $this$selectOutbound_u24lambda_u241_2 = var13;
            int $i$a$_getOrElse_BoxCommandClient$selectOutbound$2_3_1176_0 = 0;
            Log.w("BoxCommandClient", "selectOutbound failed: " + ((Throwable)$this$selectOutbound_u24lambda_u241_2).getMessage());
            var10000 = false;
         }

         return (Boolean)var10000;
      }
   }

   @NotNull
   public final Map<String, String> setEndpointEnabled(@NotNull String tag, boolean enabled) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$setEndpointEnabled_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$setEndpointEnabled$client$1_1_1186_0 = 0;
         Log.w("BoxCommandClient", "setEndpointEnabled: no command client (paused/down)");
         Pair[] var16 = new Pair[]{TuplesKt.to("error", "error"), TuplesKt.to("message", "no command client")};
         return MapsKt.mapOf(var16);
      } else {
         CommandClient client = var10000;
         BoxCommandClient var4 = this;

         Object $this$setEndpointEnabled_u24lambda_u241_2;
         try {
            String var10001;
            label28: {
               $this$setEndpointEnabled_u24lambda_u241_2 = var4;
               int $i$a$_runCatching_BoxCommandClient$setEndpointEnabled$1_2_1190_0 = 0;
               EndpointToggleResult r_2 = client.setEndpointEnabled(tag, enabled);
               if (r_2 != null) {
                  var10001 = r_2.getState();
                  if (var10001 != null) {
                     break label28;
                  }
               }

               var10001 = "";
            }

            $this$setEndpointEnabled_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(MapsKt.mapOf(TuplesKt.to("state", var10001)));
         } catch (Throwable var9) {
            $this$setEndpointEnabled_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var17 = KotlinResult.exceptionOrNull($this$setEndpointEnabled_u24lambda_u241_2);
         if (var17 == null) {
            var10000 = (CommandClient)$this$setEndpointEnabled_u24lambda_u241_2;
         } else {
            $this$setEndpointEnabled_u24lambda_u241_2 = var17;
            int $i$a$_getOrElse_BoxCommandClient$setEndpointEnabled$2_3_1193_0 = 0;
            String var19 = ((Throwable)$this$setEndpointEnabled_u24lambda_u241_2).getMessage();
            if (var19 == null) {
               var19 = $this$setEndpointEnabled_u24lambda_u241_2.toString();
            }

            String msg_3 = var19;
            Log.w("BoxCommandClient", "setEndpointEnabled(" + tag + ", " + enabled + ") failed: " + msg_3);
            Pair[] var8 = new Pair[]{TuplesKt.to("error", this.endpointToggleErrorCode(msg_3)), TuplesKt.to("message", msg_3)};
            var10000 = MapsKt.mapOf(var8);
         }

         return (Map<String, String>)var10000;
      }
   }

   @Nullable
   public final Map<String, String> getImpairStatus(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      String var3 = "getImpairStatus";
      int $i$f$impairCall_1_1209 = 0;
      CommandClient var10000 = this.ensurePingClient();
      Map var21;
      if (var10000 == null) {
         Object $this$impairCall_u24lambda_u240_2 = this;
         int $i$a$_run_BoxCommandClient$impairCall$client$1_2_1752_1 = 0;
         Log.w("BoxCommandClient", var3 + ": no command client (paused/down)");
         var21 = null;
      } else {
         CommandClient client_1 = var10000;
         BoxCommandClient var9 = this;

         Object $this$impairCall_u24lambda_u241_3;
         try {
            String var14;
            String var25;
            label40: {
               $this$impairCall_u24lambda_u241_3 = var9;
               int $i$a$_runCatching_BoxCommandClient$impairCall$1_3_1756_1 = 0;
               var14 = "content";
               int $i$a$_impairCall_BoxCommandClient$getImpairStatus$1_5_1756_0 = 0;
               ImpairStatus var10001 = client_1.getImpairStatus(tag);
               if (var10001 != null) {
                  var25 = var10001.getContent();
                  if (var25 != null) {
                     break label40;
                  }
               }

               var25 = "";
            }

            $this$impairCall_u24lambda_u241_3 = (BoxCommandClient)KotlinResult.ok(MapsKt.mapOf(TuplesKt.to(var14, var25)));
         } catch (Throwable var15) {
            $this$impairCall_u24lambda_u241_3 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var15));
         }

         Throwable var22 = KotlinResult.exceptionOrNull($this$impairCall_u24lambda_u241_3);
         if (var22 == null) {
            var10000 = (CommandClient)$this$impairCall_u24lambda_u241_3;
         } else {
            $this$impairCall_u24lambda_u241_3 = var22;
            int $i$a$_getOrElse_BoxCommandClient$impairCall$2_4_1758_1 = 0;
            String var23 = ((Throwable)$this$impairCall_u24lambda_u241_3).getMessage();
            if (var23 == null) {
               var23 = $this$impairCall_u24lambda_u241_3.toString();
            }

            String msg_4 = var23;
            Log.w("BoxCommandClient", var3 + "(" + tag + ") failed: " + msg_4);
            String code_4 = !($this$impairCall_u24lambda_u241_3 instanceof LinkageError) && !new Regex("code = Unimplemented").containsMatchIn(msg_4)
               ? this.endpointToggleErrorCode(msg_4)
               : "unimplemented";
            Pair[] var11 = new Pair[]{TuplesKt.to("error", code_4), TuplesKt.to("message", msg_4)};
            var10000 = MapsKt.mapOf(var11);
         }

         var21 = (Map)var10000;
      }

      return var21;
   }

   @Nullable
   public final Map<String, String> setImpair(@NotNull String tag, @NotNull String entry) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(entry, "entry");
      String var4 = "setImpair";
      int $i$f$impairCall_1_1212 = 0;
      CommandClient var10000 = this.ensurePingClient();
      Map var23;
      if (var10000 == null) {
         Object $this$impairCall_u24lambda_u240_2 = this;
         int $i$a$_run_BoxCommandClient$impairCall$client$1_2_1768_1 = 0;
         Log.w("BoxCommandClient", var4 + ": no command client (paused/down)");
         var23 = null;
      } else {
         CommandClient client_1 = var10000;
         BoxCommandClient var10 = this;

         Object $this$impairCall_u24lambda_u241_3;
         try {
            String var16;
            String var27;
            label40: {
               $this$impairCall_u24lambda_u241_3 = var10;
               int $i$a$_runCatching_BoxCommandClient$impairCall$1_3_1772_1 = 0;
               var16 = "content";
               int $i$a$_impairCall_BoxCommandClient$setImpair$1_5_1772_0 = 0;
               ImpairStatus var10001 = client_1.setImpair(tag, entry);
               if (var10001 != null) {
                  var27 = var10001.getContent();
                  if (var27 != null) {
                     break label40;
                  }
               }

               var27 = "";
            }

            $this$impairCall_u24lambda_u241_3 = (BoxCommandClient)KotlinResult.ok(MapsKt.mapOf(TuplesKt.to(var16, var27)));
         } catch (Throwable var17) {
            $this$impairCall_u24lambda_u241_3 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var17));
         }

         Throwable var24 = KotlinResult.exceptionOrNull($this$impairCall_u24lambda_u241_3);
         if (var24 == null) {
            var10000 = (CommandClient)$this$impairCall_u24lambda_u241_3;
         } else {
            $this$impairCall_u24lambda_u241_3 = var24;
            int $i$a$_getOrElse_BoxCommandClient$impairCall$2_4_1774_1 = 0;
            String var25 = ((Throwable)$this$impairCall_u24lambda_u241_3).getMessage();
            if (var25 == null) {
               var25 = $this$impairCall_u24lambda_u241_3.toString();
            }

            String msg_4 = var25;
            Log.w("BoxCommandClient", var4 + "(" + tag + ") failed: " + msg_4);
            String code_4 = !($this$impairCall_u24lambda_u241_3 instanceof LinkageError) && !new Regex("code = Unimplemented").containsMatchIn(msg_4)
               ? this.endpointToggleErrorCode(msg_4)
               : "unimplemented";
            Pair[] var15 = new Pair[]{TuplesKt.to("error", code_4), TuplesKt.to("message", msg_4)};
            var10000 = MapsKt.mapOf(var15);
         }

         var23 = (Map)var10000;
      }

      return var23;
   }

   @Nullable
   public final Map<String, String> scheduleImpair(@NotNull String tag, @NotNull String entries, @NotNull String start, @NotNull String repeat) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(entries, "entries");
      Intrinsics.checkNotNullParameter(start, "start");
      Intrinsics.checkNotNullParameter(repeat, "repeat");
      String var6 = "scheduleImpair";
      int $i$f$impairCall_1_1215 = 0;
      CommandClient var10000 = this.ensurePingClient();
      Map var25;
      if (var10000 == null) {
         Object $this$impairCall_u24lambda_u240_2 = this;
         int $i$a$_run_BoxCommandClient$impairCall$client$1_2_1784_1 = 0;
         Log.w("BoxCommandClient", var6 + ": no command client (paused/down)");
         var25 = null;
      } else {
         CommandClient client_1 = var10000;
         BoxCommandClient var12 = this;

         Object $this$impairCall_u24lambda_u241_3;
         try {
            String var18;
            String var29;
            label40: {
               $this$impairCall_u24lambda_u241_3 = var12;
               int $i$a$_runCatching_BoxCommandClient$impairCall$1_3_1788_1 = 0;
               var18 = "content";
               int $i$a$_impairCall_BoxCommandClient$scheduleImpair$1_5_1788_0 = 0;
               ImpairStatus var10001 = client_1.scheduleImpair(tag, entries, start, repeat);
               if (var10001 != null) {
                  var29 = var10001.getContent();
                  if (var29 != null) {
                     break label40;
                  }
               }

               var29 = "";
            }

            $this$impairCall_u24lambda_u241_3 = (BoxCommandClient)KotlinResult.ok(MapsKt.mapOf(TuplesKt.to(var18, var29)));
         } catch (Throwable var19) {
            $this$impairCall_u24lambda_u241_3 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var19));
         }

         Throwable var26 = KotlinResult.exceptionOrNull($this$impairCall_u24lambda_u241_3);
         if (var26 == null) {
            var10000 = (CommandClient)$this$impairCall_u24lambda_u241_3;
         } else {
            $this$impairCall_u24lambda_u241_3 = var26;
            int $i$a$_getOrElse_BoxCommandClient$impairCall$2_4_1790_1 = 0;
            String var27 = ((Throwable)$this$impairCall_u24lambda_u241_3).getMessage();
            if (var27 == null) {
               var27 = $this$impairCall_u24lambda_u241_3.toString();
            }

            String msg_4 = var27;
            Log.w("BoxCommandClient", var6 + "(" + tag + ") failed: " + msg_4);
            String code_4 = !($this$impairCall_u24lambda_u241_3 instanceof LinkageError) && !new Regex("code = Unimplemented").containsMatchIn(msg_4)
               ? this.endpointToggleErrorCode(msg_4)
               : "unimplemented";
            Pair[] var17 = new Pair[]{TuplesKt.to("error", code_4), TuplesKt.to("message", msg_4)};
            var10000 = MapsKt.mapOf(var17);
         }

         var25 = (Map)var10000;
      }

      return var25;
   }

   private final Map<String, String> impairCall(String name, String tag, Function1<? super CommandClient, ImpairStatus> call) {
      int $i$f$impairCall = 0;
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$impairCall_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$impairCall$client$1_1_1222_0 = 0;
         Log.w("BoxCommandClient", name + ": no command client (paused/down)");
         return null;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var6 = this;

         Object $this$impairCall_u24lambda_u241_2;
         try {
            String var21;
            label37: {
               $this$impairCall_u24lambda_u241_2 = var6;
               int $i$a$_runCatching_BoxCommandClient$impairCall$1_2_1226_0 = 0;
               ImpairStatus var10001 = (ImpairStatus)call.invoke(client);
               if (var10001 != null) {
                  var21 = var10001.getContent();
                  if (var21 != null) {
                     break label37;
                  }
               }

               var21 = "";
            }

            $this$impairCall_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(MapsKt.mapOf(TuplesKt.to("content", var21)));
         } catch (Throwable var12) {
            $this$impairCall_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var12));
         }

         Throwable var18 = KotlinResult.exceptionOrNull($this$impairCall_u24lambda_u241_2);
         if (var18 == null) {
            var10000 = (CommandClient)$this$impairCall_u24lambda_u241_2;
         } else {
            $this$impairCall_u24lambda_u241_2 = var18;
            int $i$a$_getOrElse_BoxCommandClient$impairCall$2_3_1227_0 = 0;
            String var20 = ((Throwable)$this$impairCall_u24lambda_u241_2).getMessage();
            if (var20 == null) {
               var20 = $this$impairCall_u24lambda_u241_2.toString();
            }

            String msg_3 = var20;
            Log.w("BoxCommandClient", name + "(" + tag + ") failed: " + msg_3);
            String code_3 = !($this$impairCall_u24lambda_u241_2 instanceof LinkageError) && !new Regex("code = Unimplemented").containsMatchIn(msg_3)
               ? this.endpointToggleErrorCode(msg_3)
               : "unimplemented";
            Pair[] var11 = new Pair[]{TuplesKt.to("error", code_3), TuplesKt.to("message", msg_3)};
            var10000 = MapsKt.mapOf(var11);
         }

         return (Map<String, String>)var10000;
      }
   }

   private final String endpointToggleErrorCode(String message) {
      String var4;
      label37: {
         MatchResult var10000 = Regex.find(new Regex("code = (\\w+)"), message, 0);
         if (var10000 != null) {
            List var3 = var10000.getGroupValues();
            if (var3 != null) {
               var4 = (String)var3.get(1);
               break label37;
            }
         }

         var4 = null;
      }

      String var2 = var4;
      if (var2 != null) {
         switch (var2.hashCode()) {
            case -397200683:
               if (var2.equals("FailedPrecondition")) {
                  return "failed_precondition";
               }
               break;
            case 436372916:
               if (var2.equals("InvalidArgument")) {
                  return "invalid_argument";
               }
               break;
            case 1002405936:
               if (var2.equals("Unavailable")) {
                  return "unavailable";
               }
               break;
            case 1617964175:
               if (var2.equals("NotFound")) {
                  return "not_found";
               }
         }
      }

      return "error";
   }

   private final String wgStatusErrorCode(String message) {
      return new Regex("code = Unimplemented\\b").containsMatchIn(message) ? "unimplemented" : this.endpointToggleErrorCode(message);
   }

   @NotNull
   public final Map<String, Object> getWireGuardStatus(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Pair[] var14 = new Pair[]{TuplesKt.to("error", "error"), TuplesKt.to("message", "no command client")};
         return MapsKt.mapOf(var14);
      } else {
         CommandClient client = var10000;
         BoxCommandClient var3 = this;

         Object $this$getWireGuardStatus_u24lambda_u240_1;
         try {
            $this$getWireGuardStatus_u24lambda_u240_1 = var3;
            int $i$a$_runCatching_BoxCommandClient$getWireGuardStatus$1_1_1264_0 = 0;
            WireGuardEndpointStatus var21 = client.getWireGuardStatus(tag);
            Map var23;
            if (var21 == null) {
               Pair[] var16 = new Pair[]{TuplesKt.to("error", "error"), TuplesKt.to("message", "empty status")};
               var23 = MapsKt.mapOf(var16);
            } else {
               WireGuardEndpointStatus st_1 = var21;
               ArrayList peers_1 = new ArrayList();
               PeerStatusIterator pi_1 = st_1.peers();

               while (pi_1 != null && pi_1.hasNext()) {
                  PeerStatus var22 = pi_1.next();
                  if (var22 != null) {
                     PeerStatus p_1 = var22;
                     Pair[] var10 = new Pair[7];
                     String var10004 = p_1.getPublicKey();
                     if (var10004 == null) {
                        var10004 = "";
                     }

                     var10[0] = TuplesKt.to("public_key", var10004);
                     var10004 = p_1.getEndpoint();
                     if (var10004 == null) {
                        var10004 = "";
                     }

                     var10[1] = TuplesKt.to("endpoint", var10004);
                     var10[2] = TuplesKt.to("last_handshake_unix", p_1.getLastHandshakeUnix());
                     var10[3] = TuplesKt.to("rx_bytes", p_1.getRxBytes());
                     var10[4] = TuplesKt.to("tx_bytes", p_1.getTxBytes());
                     var10[5] = TuplesKt.to("session_rx_bytes", p_1.getSessionRxBytes());
                     var10[6] = TuplesKt.to("session_tx_bytes", p_1.getSessionTxBytes());
                     peers_1.add(MapsKt.mapOf(var10));
                  }
               }

               Pair[] var20 = new Pair[3];
               String var10003 = st_1.getEndpointState();
               if (var10003 == null) {
                  var10003 = "";
               }

               var20[0] = TuplesKt.to("endpoint_state", var10003);
               var20[1] = TuplesKt.to("idle_since_seconds", st_1.getIdleSinceSeconds());
               var20[2] = TuplesKt.to("peers", peers_1);
               var23 = MapsKt.mapOf(var20);
            }

            $this$getWireGuardStatus_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(var23);
         } catch (Throwable var11) {
            $this$getWireGuardStatus_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var11));
         }

         Throwable var24 = KotlinResult.exceptionOrNull($this$getWireGuardStatus_u24lambda_u240_1);
         if (var24 == null) {
            var10000 = (CommandClient)$this$getWireGuardStatus_u24lambda_u240_1;
         } else {
            $this$getWireGuardStatus_u24lambda_u240_1 = var24;
            int $i$a$_getOrElse_BoxCommandClient$getWireGuardStatus$2_2_1286_0 = 0;
            String var26 = ((Throwable)$this$getWireGuardStatus_u24lambda_u240_1).getMessage();
            if (var26 == null) {
               var26 = $this$getWireGuardStatus_u24lambda_u240_1.toString();
            }

            String msg_2 = var26;
            String code_2 = this.wgStatusErrorCode(msg_2);
            Log.w("BoxCommandClient", "getWireGuardStatus failed: " + code_2);
            Pair[] var19 = new Pair[]{TuplesKt.to("error", code_2), TuplesKt.to("message", msg_2)};
            var10000 = MapsKt.mapOf(var19);
         }

         return (Map<String, Object>)var10000;
      }
   }

   @NotNull
   public final Map<String, String> clearDnsCache() {
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$clearDnsCache_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$clearDnsCache$client$1_1_1301_0 = 0;
         Log.w("BoxCommandClient", "clearDnsCache: no command client (paused/down)");
         Pair[] var14 = new Pair[]{TuplesKt.to("error", "not_running"), TuplesKt.to("message", "no command client")};
         return MapsKt.mapOf(var14);
      } else {
         CommandClient client = var10000;
         BoxCommandClient var2 = this;

         Object $this$clearDnsCache_u24lambda_u241_2;
         try {
            $this$clearDnsCache_u24lambda_u241_2 = var2;
            int $i$a$_runCatching_BoxCommandClient$clearDnsCache$1_2_1305_0 = 0;
            client.clearDNSCache();
            Log.i("BoxCommandClient", "[dns] clearDNSCache ok");
            $this$clearDnsCache_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(MapsKt.emptyMap());
         } catch (Throwable var8) {
            $this$clearDnsCache_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var15 = KotlinResult.exceptionOrNull($this$clearDnsCache_u24lambda_u241_2);
         if (var15 == null) {
            var10000 = (CommandClient)$this$clearDnsCache_u24lambda_u241_2;
         } else {
            $this$clearDnsCache_u24lambda_u241_2 = var15;
            int $i$a$_getOrElse_BoxCommandClient$clearDnsCache$2_3_1309_0 = 0;
            String var17 = ((Throwable)$this$clearDnsCache_u24lambda_u241_2).getMessage();
            if (var17 == null) {
               var17 = $this$clearDnsCache_u24lambda_u241_2.toString();
            }

            String msg_3 = var17;
            String code_3 = $this$clearDnsCache_u24lambda_u241_2 instanceof LinkageError ? "unimplemented" : this.wgStatusErrorCode(msg_3);
            Log.w("BoxCommandClient", "clearDnsCache failed: " + code_3 + " (" + msg_3 + ")");
            Pair[] var7 = new Pair[]{TuplesKt.to("error", code_3), TuplesKt.to("message", msg_3)};
            var10000 = MapsKt.mapOf(var7);
         }

         return (Map<String, String>)var10000;
      }
   }

   public final boolean closeConnection(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$closeConnection_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$closeConnection$client$1_1_1318_0 = 0;
         Log.w("BoxCommandClient", "closeConnection: no command client (paused/down)");
         return false;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var3 = this;

         Object $this$closeConnection_u24lambda_u241_2;
         try {
            $this$closeConnection_u24lambda_u241_2 = var3;
            int $i$a$_runCatching_BoxCommandClient$closeConnection$1_2_1322_0 = 0;
            client.closeConnection(id);
            $this$closeConnection_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(true);
         } catch (Throwable var7) {
            $this$closeConnection_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var7));
         }

         Throwable var12 = KotlinResult.exceptionOrNull($this$closeConnection_u24lambda_u241_2);
         if (var12 == null) {
            var10000 = (CommandClient)$this$closeConnection_u24lambda_u241_2;
         } else {
            $this$closeConnection_u24lambda_u241_2 = var12;
            int $i$a$_getOrElse_BoxCommandClient$closeConnection$2_3_1323_0 = 0;
            Log.w("BoxCommandClient", "closeConnection failed: " + ((Throwable)$this$closeConnection_u24lambda_u241_2).getMessage());
            var10000 = false;
         }

         return (Boolean)var10000;
      }
   }

   public final boolean closeConnections() {
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         Object $this$closeConnections_u24lambda_u240_1 = this;
         int $i$a$_run_BoxCommandClient$closeConnections$client$1_1_1327_0 = 0;
         Log.w("BoxCommandClient", "closeConnections: no command client (paused/down)");
         return false;
      } else {
         CommandClient client = var10000;
         BoxCommandClient var2 = this;

         Object $this$closeConnections_u24lambda_u241_2;
         try {
            $this$closeConnections_u24lambda_u241_2 = var2;
            int $i$a$_runCatching_BoxCommandClient$closeConnections$1_2_1331_0 = 0;
            client.closeConnections();
            $this$closeConnections_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(true);
         } catch (Throwable var6) {
            $this$closeConnections_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var11 = KotlinResult.exceptionOrNull($this$closeConnections_u24lambda_u241_2);
         if (var11 == null) {
            var10000 = (CommandClient)$this$closeConnections_u24lambda_u241_2;
         } else {
            $this$closeConnections_u24lambda_u241_2 = var11;
            int $i$a$_getOrElse_BoxCommandClient$closeConnections$2_3_1332_0 = 0;
            Log.w("BoxCommandClient", "closeConnections failed: " + ((Throwable)$this$closeConnections_u24lambda_u241_2).getMessage());
            var10000 = false;
         }

         return (Boolean)var10000;
      }
   }

   private final void ensureAccumulator(AtomicReference<Connections> ref) {
      if (ref.get() == null) {
         BoxCommandClient var2 = this;

         Object $this$ensureAccumulator_u24lambda_u240_1;
         try {
            $this$ensureAccumulator_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$ensureAccumulator$1_1_1353_0 = 0;
            $this$ensureAccumulator_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ref.compareAndSet(null, new Connections()));
         } catch (Throwable var6) {
            $this$ensureAccumulator_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$ensureAccumulator_u24lambda_u240_1);
         if (var10000 != null) {
            $this$ensureAccumulator_u24lambda_u240_1 = var10000;
            int $i$a$_onFailure_BoxCommandClient$ensureAccumulator$2_3_1354_0 = 0;
            Log.w("BoxCommandClient", "ensureAccumulator failed: " + ((Throwable)$this$ensureAccumulator_u24lambda_u240_1).getMessage());
         }
      }
   }

   private final void applyConnectionEvents(ConnectionEvents message, AtomicInteger genRef, int gen, AtomicReference<Connections> accRef) {
      BoxCommandClient var5 = this;

      Object $this$applyConnectionEvents_u24lambda_u240_1;
      try {
         $this$applyConnectionEvents_u24lambda_u240_1 = var5;
         int $i$a$_runCatching_BoxCommandClient$applyConnectionEvents$1_1_1569_0 = 0;
         if (gen != genRef.get()) {
            return;
         }

         if (message == null) {
            return;
         }

         Connections var10000 = (Connections)accRef.get();
         if (var10000 == null) {
            int $i$a$_run_BoxCommandClient$applyConnectionEvents$1$acc$1_2_1572_1 = 0;
            $this$applyConnectionEvents_u24lambda_u240_1.ensureAccumulator(accRef);
            var10000 = (Connections)accRef.get();
            if (var10000 == null) {
               return;
            }
         }

         Connections acc_1 = var10000;
         acc_1.applyEvents(message);
         acc_1.filterState(0);
         if (StreamSinks.INSTANCE.getCcConnectionsSink() == null) {
            return;
         }

         $this$applyConnectionEvents_u24lambda_u240_1.connectionsEmitter.offer($this$applyConnectionEvents_u24lambda_u240_1.serializeConnections(acc_1));
         $this$applyConnectionEvents_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var12) {
         $this$applyConnectionEvents_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var12));
      }

      Throwable var15 = KotlinResult.exceptionOrNull($this$applyConnectionEvents_u24lambda_u240_1);
      if (var15 != null) {
         Throwable var14 = var15;
         int $i$a$_onFailure_BoxCommandClient$applyConnectionEvents$2_4_1595_0 = 0;
         Log.w("BoxCommandClient", "applyConnectionEvents failed: " + var14.getMessage());
      }
   }

   private final List<Map<String, Object>> serializeConnections(Connections acc) {
      ArrayList list = new ArrayList();
      ConnectionIterator it = acc.iterator();

      while (it.hasNext()) {
         Connection c = it.next();
         Object pkg = null;
         pkg = "";
         Object processPath = null;
         processPath = "";
         BoxCommandClient chains = this;

         try {
            Object $this$serializeConnections_u24lambda_u240_1 = chains;
            int $i$a$_runCatching_BoxCommandClient$serializeConnections$1_1_1609_0 = 0;
            ProcessInfo pi_1 = c.getProcessInfo();
            if (pi_1 != null) {
               String var10000 = pi_1.getProcessPath();
               if (var10000 == null) {
                  var10000 = "";
               }

               processPath = var10000;
               StringIterator pkgIt_1 = pi_1.packageNames();
               if (pkgIt_1 != null && pkgIt_1.hasNext()) {
                  var10000 = pkgIt_1.next();
                  if (var10000 == null) {
                     var10000 = "";
                  }

                  pkg = var10000;
               }
            }

            $this$serializeConnections_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var15) {
            Object detours = KotlinResult.ok(ResultKt.createFailure(var15));
         }

         ArrayList chainsx = new ArrayList();
         BoxCommandClient var23 = this;

         try {
            Object $this$serializeConnections_u24lambda_u241_2 = var23;
            int $i$a$_runCatching_BoxCommandClient$serializeConnections$2_2_1620_0 = 0;
            StringIterator chainIt_2 = c.chain();

            while (chainIt_2 != null && chainIt_2.hasNext()) {
               String var39 = chainIt_2.next();
               if (var39 != null) {
                  String it_3 = var39;
                  int $i$a$_let_BoxCommandClient$serializeConnections$2$1_3_1623_2 = 0;
                  chainsx.add(it_3);
               }
            }

            $this$serializeConnections_u24lambda_u241_2 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var17) {
            Object var25 = KotlinResult.ok(ResultKt.createFailure(var17));
         }

         ArrayList detours = new ArrayList();
         BoxCommandClient var28 = this;

         try {
            Object $this$serializeConnections_u24lambda_u242_4 = var28;
            int $i$a$_runCatching_BoxCommandClient$serializeConnections$3_4_1629_0 = 0;
            StringIterator detourIt_4 = c.detour();

            while (detourIt_4 != null && detourIt_4.hasNext()) {
               String var40 = detourIt_4.next();
               if (var40 != null) {
                  String it_5 = var40;
                  int $i$a$_let_BoxCommandClient$serializeConnections$3$1_5_1632_4 = 0;
                  detours.add(it_5);
               }
            }

            $this$serializeConnections_u24lambda_u242_4 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var16) {
            Object var31 = KotlinResult.ok(ResultKt.createFailure(var16));
         }

         Pair[] var29 = new Pair[]{
            TuplesKt.to("id", c.getID()),
            TuplesKt.to("network", c.getNetwork()),
            TuplesKt.to("domain", c.getDomain()),
            TuplesKt.to("destination", c.getDestination()),
            TuplesKt.to("source", c.getSource()),
            TuplesKt.to("inbound", c.getInbound()),
            TuplesKt.to("inboundType", c.getInboundType()),
            TuplesKt.to("rule", c.getRule()),
            TuplesKt.to("uplink", c.getUplinkTotal()),
            TuplesKt.to("downlink", c.getDownlinkTotal()),
            TuplesKt.to("uplinkDelta", c.getUplink()),
            TuplesKt.to("downlinkDelta", c.getDownlink()),
            TuplesKt.to("outbound", c.getOutbound()),
            TuplesKt.to("outboundType", c.getOutboundType()),
            TuplesKt.to("protocol", c.getProtocol()),
            TuplesKt.to("chains", chainsx),
            TuplesKt.to("detours", detours),
            TuplesKt.to("packageName", pkg),
            TuplesKt.to("processPath", processPath),
            TuplesKt.to("createdAt", c.getCreatedAt()),
            TuplesKt.to("closedAt", c.getClosedAt())
         };
         list.add(MapsKt.mapOf(var29));
      }

      return list;
   }

   public final void reEmitScreenConnections() {
      BoxCommandClient var1 = this;

      Object $this$reEmitScreenConnections_u24lambda_u240_1;
      try {
         $this$reEmitScreenConnections_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_BoxCommandClient$reEmitScreenConnections$1_1_1672_0 = 0;
         Connections var10000 = $this$reEmitScreenConnections_u24lambda_u240_1.screenAccumulator.get();
         if (var10000 == null) {
            return;
         }

         Connections acc_1 = var10000;
         $this$reEmitScreenConnections_u24lambda_u240_1.connectionsEmitter.offer($this$reEmitScreenConnections_u24lambda_u240_1.serializeConnections(acc_1));
         $this$reEmitScreenConnections_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var5) {
         $this$reEmitScreenConnections_u24lambda_u240_1 = (BoxCommandClient)KotlinResult.ok(ResultKt.createFailure(var5));
      }

      Throwable var9 = KotlinResult.exceptionOrNull($this$reEmitScreenConnections_u24lambda_u240_1);
      if (var9 != null) {
         $this$reEmitScreenConnections_u24lambda_u240_1 = var9;
         int $i$a$_onFailure_BoxCommandClient$reEmitScreenConnections$2_3_1675_0 = 0;
         Log.w("BoxCommandClient", "reEmitScreenConnections failed: " + ((Throwable)$this$reEmitScreenConnections_u24lambda_u240_1).getMessage());
      }
   }

   private static final Unit startStatus$lambda$0(BoxCommandClient this$0) {
      this$0.connectStatus();
      return Unit.INSTANCE;
   }

   private static final Unit setStatusFast$lambda$0(boolean $fast, BoxCommandClient this$0) {
      long want = $fast ? 100000000L : 500000000L;
      if (this$0.statusIntervalNs != want) {
         this$0.statusIntervalNs = want;
         if (this$0.tunnelAlive && !this$0.statusPaused) {
            this$0.connectStatus();
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit pauseStatus$lambda$0(BoxCommandClient this$0) {
      if (!this$0.statusPaused) {
         this$0.statusPaused = true;
         CommandClientSharedKt.disconnectClient(this$0.statusClient, "pauseStatus");
      }

      return Unit.INSTANCE;
   }

   private static final Unit resumeStatus$lambda$0(BoxCommandClient this$0) {
      if (this$0.statusPaused) {
         this$0.statusPaused = false;
         if (this$0.tunnelAlive) {
            this$0.connectStatus();
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit connectScreen$lambda$0(BoxCommandClient this$0) {
      boolean wasZero = this$0.screenRefs.getAndIncrement() == 0;
      if (wasZero && !this$0.screenPaused) {
         this$0.connectScreenClient();
      }

      return Unit.INSTANCE;
   }

   private static final int disconnectScreen$lambda$0$0(int it) {
      return it > 0 ? it - 1 : 0;
   }

   private static final Unit disconnectScreen$lambda$0(BoxCommandClient this$0) {
      int n = this$0.screenRefs.updateAndGet((p0) -> BoxCommandClient.disconnectScreen$lambda$0$0(p0));
      if (n == 0) {
         CommandClientSharedKt.disconnectClient(this$0.screenClient, "disconnectScreen");
      }

      return Unit.INSTANCE;
   }

   private static final Unit pauseScreen$lambda$0(BoxCommandClient this$0) {
      if (!this$0.screenPaused) {
         this$0.screenPaused = true;
         CommandClientSharedKt.disconnectClient(this$0.screenClient, "pauseScreen");
      }

      return Unit.INSTANCE;
   }

   private static final Unit resumeScreen$lambda$0(BoxCommandClient this$0) {
      if (this$0.screenPaused) {
         this$0.screenPaused = false;
         if (this$0.tunnelAlive && this$0.screenRefs.get() > 0) {
            this$0.connectScreenClient();
         }
      }

      return Unit.INSTANCE;
   }

   private static final Unit resyncForReopen$lambda$0(BoxCommandClient this$0) {
      this$0.screenRefs.set(0);
      this$0.screenPaused = false;
      CommandClientSharedKt.disconnectClient(this$0.screenClient, "resyncForReopen");
      CommandClientSharedKt.disconnectClient(this$0.pingClient, "resyncForReopen");
      this$0.statusPaused = false;
      this$0.statusIntervalNs = 500000000L;
      if (this$0.tunnelAlive) {
         this$0.connectStatus();
      }

      return Unit.INSTANCE;
   }

   private static final Unit connectProfiler$lambda$0(BoxCommandClient this$0) {
      this$0.connectProfilerClient();
      return Unit.INSTANCE;
   }

   private static final Unit disconnectProfiler$lambda$0(BoxCommandClient this$0) {
      CommandClientSharedKt.disconnectClient(this$0.profilerClient, "disconnectProfiler");
      return Unit.INSTANCE;
   }

   private static final Unit connectStatus$lambda$1$0(BoxCommandClient this$0) {
      if (this$0.tunnelAlive && !this$0.statusPaused) {
         this$0.connectStatus();
      }

      return Unit.INSTANCE;
   }

   private static final EventSink taildropInboxEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcTaildropInboxSink();
   }

   private static final EventSink tailscalePingEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcTailscalePingSink();
   }

   private static final EventSink connTestEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcConnectionTestSink();
   }

   private static final void cancelPing$lambda$0(BoxCommandClient this$0) {
      CommandClientSharedKt.disconnectClient(this$0.pingClient, "cancelPing");
   }

   private static final EventSink statusEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcStatusSink();
   }

   private static final EventSink outboundsEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcOutboundsSink();
   }

   private static final EventSink groupsEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcGroupsSink();
   }

   private static final EventSink connectionsEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcConnectionsSink();
   }

   private static final EventSink dnsQueriesEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcDnsQueriesSink();
   }

   private static final EventSink tailscaleEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcTailscaleSink();
   }

      public static final class Companion {
      private Companion() {
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }

      private final class ConnectionTestCallback implements ConnectionTestHandler {
      private final int gen;

      public ConnectionTestCallback(int gen) {
         this.gen = gen;
      }

      public void onStage(@Nullable ConnectionTestStage stage) {
         BoxCommandClient.ConnectionTestCallback var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         try {
            ConnectionTestCallback $this$onStage_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$ConnectionTestCallback$onStage$1_1_801_0 = 0;
            if ($this$onStage_u24lambda_u240_1.gen == var3.connTestGen.get() && stage != null) {
               var3.connTestEmitter.offer(var3.connTestStageMap(stage));
            }

            $this$onStage_u24lambda_u240_1 = (BoxCommandClient.ConnectionTestCallback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      public void onResult(@Nullable ConnectionTestResult result) {
         BoxCommandClient.ConnectionTestCallback var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         try {
            ConnectionTestCallback $this$onResult_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$ConnectionTestCallback$onResult$1_1_808_0 = 0;
            if ($this$onResult_u24lambda_u240_1.gen == var3.connTestGen.get() && result != null) {
               var3.connTestEmitter.offer(var3.connTestResultMap(result));
            }

            $this$onResult_u24lambda_u240_1 = (BoxCommandClient.ConnectionTestCallback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      public void onError(@Nullable String message) {
         BoxCommandClient.ConnectionTestCallback var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         try {
            ConnectionTestCallback $this$onError_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$ConnectionTestCallback$onError$1_1_815_0 = 0;
            if ($this$onError_u24lambda_u240_1.gen == var3.connTestGen.get()) {
               EventEmitter var10000 = var3.connTestEmitter;
               Pair[] var6 = new Pair[]{TuplesKt.to("event", "error"), null};
               String var10004 = message;
               if (message == null) {
                  var10004 = "failed";
               }

               var6[1] = TuplesKt.to("message", var10004);
               var10000.offer(MapsKt.mapOf(var6));
            }

            $this$onError_u24lambda_u240_1 = (BoxCommandClient.ConnectionTestCallback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var7) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var7));
         }
      }
   }

      @SourceDebugExtension({"SMAP\nBoxCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClient$ProfilerHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1750:1\n1#2:1751\n*E\n"})
   private final class ProfilerHandler extends CcBaseHandler {
      public ProfilerHandler(int gen) {

super(gen);

      }

      @Override
      public void writeConnectionEvents(@Nullable ConnectionEvents message) {
         BoxCommandClient.this.applyConnectionEvents(message, BoxCommandClient.this.profilerGen, this.getGen(), BoxCommandClient.this.profilerAccumulator);
      }

      @Override
      public void writeDNSQuery(@Nullable DnsQuery query) {
         BoxCommandClient.ProfilerHandler var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         Object $this$writeDNSQuery_u24lambda_u240_1;
         try {
            $this$writeDNSQuery_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$ProfilerHandler$writeDNSQuery$1_1_1445_0 = 0;
            if (query == null) {
               return;
            }

            DnsQuery q_1 = query;
            if (StreamSinks.INSTANCE.getCcDnsQueriesSink() == null) {
               return;
            }

            Object pkg_1 = null;
            pkg_1 = "";
            Object processPath_1 = null;
            processPath_1 = "";

            try {
               int $i$a$_runCatching_BoxCommandClient$ProfilerHandler$writeDNSQuery$1$1_2_1451_1 = 0;
               ProcessInfo pi_2 = q_1.getProcessInfo();
               if (pi_2 != null) {
                  String var10000 = pi_2.getProcessPath();
                  if (var10000 == null) {
                     var10000 = "";
                  }

                  processPath_1 = var10000;
                  StringIterator pkgIt_2 = pi_2.packageNames();
                  if (pkgIt_2 != null && pkgIt_2.hasNext()) {
                     var10000 = pkgIt_2.next();
                     if (var10000 == null) {
                        var10000 = "";
                     }

                     pkg_1 = var10000;
                  }
               }

               Object var34 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var23) {
               Object var10 = KotlinResult.ok(ResultKt.createFailure(var23));
            }

            ArrayList answers_1 = new ArrayList();

            try {
               int $i$a$_runCatching_BoxCommandClient$ProfilerHandler$writeDNSQuery$1$2_3_1462_1 = 0;
               DnsAnswerIterator it_3 = q_1.answers();

               while (it_3 != null && it_3.hasNext()) {
                  DnsAnswer var67 = it_3.next();
                  if (var67 != null) {
                     DnsAnswer a_3 = var67;
                     Pair[] var15 = new Pair[]{
                        TuplesKt.to("name", a_3.getName()),
                        TuplesKt.to("type", a_3.getType()),
                        TuplesKt.to("rdata", a_3.getRData()),
                        TuplesKt.to("ttl", a_3.getTTL())
                     };
                     answers_1.add(MapsKt.mapOf(var15));
                  }
               }

               Object var38 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var27) {
               Object var37 = KotlinResult.ok(ResultKt.createFailure(var27));
            }

            Object dnsServer_1 = null;
            dnsServer_1 = "";
            Object dnsServerType_1 = null;
            dnsServerType_1 = "";

            try {
               int $i$a$_runCatching_BoxCommandClient$ProfilerHandler$writeDNSQuery$1$3_4_1478_1 = 0;
               String var68 = q_1.getDNSServer();
               if (var68 == null) {
                  var68 = "";
               }

               dnsServer_1 = var68;
               var68 = q_1.getDNSServerType();
               if (var68 == null) {
                  var68 = "";
               }

               dnsServerType_1 = var68;
               Object var45 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var22) {
               Object var44 = KotlinResult.ok(ResultKt.createFailure(var22));
            }

            ArrayList outbound_1 = new ArrayList();

            try {
               int $i$a$_runCatching_BoxCommandClient$ProfilerHandler$writeDNSQuery$1$4_5_1486_1 = 0;
               StringIterator it_5 = q_1.outbound();

               while (it_5 != null && it_5.hasNext()) {
                  String var70 = it_5.next();
                  if (var70 != null) {
                     String s_5 = var70;
                     if (s_5.length() > 0) {
                        outbound_1.add(s_5);
                     }
                  }
               }

               Object var49 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var26) {
               Object var48 = KotlinResult.ok(ResultKt.createFailure(var26));
            }

            ArrayList groupPath_1 = new ArrayList();

            try {
               int $i$a$_runCatching_BoxCommandClient$ProfilerHandler$writeDNSQuery$1$5_6_1498_1 = 0;
               StringIterator it_6 = q_1.groupPath();

               while (it_6 != null && it_6.hasNext()) {
                  String var71 = it_6.next();
                  if (var71 != null) {
                     String s_6 = var71;
                     if (s_6.length() > 0) {
                        groupPath_1.add(s_6);
                     }
                  }
               }

               Object var53 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var25) {
               Object var52 = KotlinResult.ok(ResultKt.createFailure(var25));
            }

            ArrayList attempts_1 = new ArrayList();

            try {
               int $i$a$_runCatching_BoxCommandClient$ProfilerHandler$writeDNSQuery$1$6_7_1506_1 = 0;
               DnsGroupAttemptIterator it_7 = q_1.attempts();

               while (it_7 != null && it_7.hasNext()) {
                  DnsGroupAttempt var72 = it_7.next();
                  if (var72 != null) {
                     DnsGroupAttempt a_7 = var72;
                     Pair[] var20 = new Pair[]{
                        TuplesKt.to("server", a_7.getServer()),
                        TuplesKt.to("serverType", a_7.getServerType()),
                        TuplesKt.to("outcome", a_7.getOutcome()),
                        TuplesKt.to("rttMs", a_7.getRTTMs())
                     };
                     attempts_1.add(MapsKt.mapOf(var20));
                  }
               }

               Object var57 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var24) {
               Object var56 = KotlinResult.ok(ResultKt.createFailure(var24));
            }

            boolean fanned_1 = false;
            boolean survival_1 = false;

            try {
               int $i$a$_runCatching_BoxCommandClient$ProfilerHandler$writeDNSQuery$1$7_8_1521_1 = 0;
               fanned_1 = q_1.getFanned();
               survival_1 = q_1.getSurvival();
               Object var64 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var21) {
               Object var63 = KotlinResult.ok(ResultKt.createFailure(var21));
            }

            EventEmitter var73 = var3.dnsQueriesEmitter;
            Pair[] var61 = new Pair[]{
               TuplesKt.to("domain", query.getDomain()),
               TuplesKt.to("queryType", query.getQueryType()),
               TuplesKt.to("rcode", query.getRcode()),
               TuplesKt.to("ttl", query.getTTL()),
               TuplesKt.to("source", query.getSource()),
               TuplesKt.to("failed", query.getFailed()),
               TuplesKt.to("error", query.getError()),
               TuplesKt.to("packageName", pkg_1),
               TuplesKt.to("processPath", processPath_1),
               TuplesKt.to("dnsServer", dnsServer_1),
               TuplesKt.to("dnsServerType", dnsServerType_1),
               TuplesKt.to("outbound", outbound_1),
               TuplesKt.to("answers", answers_1),
               TuplesKt.to("groupPath", groupPath_1),
               TuplesKt.to("attempts", attempts_1),
               TuplesKt.to("fanned", fanned_1),
               TuplesKt.to("survival", survival_1)
            };
            var73.offer(MapsKt.mapOf(var61));
            $this$writeDNSQuery_u24lambda_u240_1 = (BoxCommandClient.ProfilerHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var28) {
            $this$writeDNSQuery_u24lambda_u240_1 = (BoxCommandClient.ProfilerHandler)KotlinResult.ok(ResultKt.createFailure(var28));
         }

         Throwable var74 = KotlinResult.exceptionOrNull($this$writeDNSQuery_u24lambda_u240_1);
         if (var74 != null) {
            Throwable var29 = var74;
            int $i$a$_onFailure_BoxCommandClient$ProfilerHandler$writeDNSQuery$2_10_1548_0 = 0;
            Log.w("BoxCommandClient", "writeDNSQuery failed: " + var29.getMessage());
         }
      }
   }

      @SourceDebugExtension({"SMAP\nBoxCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClient$ScreenHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1750:1\n1#2:1751\n*E\n"})
   private final class ScreenHandler extends CcBaseHandler {
      public ScreenHandler(int gen) {

super(gen);

      }

      @Override
      public void writeOutbounds(@Nullable OutboundGroupItemIterator outbounds) {
         BoxCommandClient.ScreenHandler var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         Object $this$writeOutbounds_u24lambda_u240_1;
         try {
            $this$writeOutbounds_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$ScreenHandler$writeOutbounds$1_1_1400_0 = 0;
            if ($this$writeOutbounds_u24lambda_u240_1.getGen() != var3.screenGen.get()) {
               return;
            }

            if (outbounds == null) {
               return;
            }

            OutboundGroupItemIterator it_1 = outbounds;
            if (StreamSinks.INSTANCE.getCcOutboundsSink() == null) {
               return;
            }

            ArrayList list_1 = new ArrayList();

            while (it_1.hasNext()) {
               OutboundGroupItem item_1 = it_1.next();
               Pair[] var9 = new Pair[]{
                  TuplesKt.to("tag", item_1.getTag()),
                  TuplesKt.to("type", item_1.getType()),
                  TuplesKt.to("urlTestDelay", item_1.getURLTestDelay()),
                  TuplesKt.to("urlTestTime", item_1.getURLTestTime())
               };
               list_1.add(MapsKt.mapOf(var9));
            }

            var3.outboundsEmitter.offer(list_1);
            $this$writeOutbounds_u24lambda_u240_1 = (BoxCommandClient.ScreenHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var10) {
            $this$writeOutbounds_u24lambda_u240_1 = (BoxCommandClient.ScreenHandler)KotlinResult.ok(ResultKt.createFailure(var10));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$writeOutbounds_u24lambda_u240_1);
         if (var10000 != null) {
            Throwable var11 = var10000;
            int $i$a$_onFailure_BoxCommandClient$ScreenHandler$writeOutbounds$2_3_1415_0 = 0;
            Log.w("BoxCommandClient", "writeOutbounds failed: " + var11.getMessage());
         }
      }

      @Override
      public void writeGroups(@Nullable OutboundGroupIterator groups) {
         BoxCommandClient.ScreenHandler var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         Object $this$writeGroups_u24lambda_u240_1;
         try {
            $this$writeGroups_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$ScreenHandler$writeGroups$1_1_1419_0 = 0;
            if ($this$writeGroups_u24lambda_u240_1.getGen() != var3.screenGen.get()) {
               return;
            }

            if (groups == null) {
               return;
            }

            OutboundGroupIterator it_1 = groups;
            if (StreamSinks.INSTANCE.getCcGroupsSink() == null) {
               return;
            }

            ArrayList list_1 = new ArrayList();

            while (it_1.hasNext()) {
               OutboundGroup var10001 = it_1.next();
               Intrinsics.checkNotNullExpressionValue(var10001, "next(...)");
               list_1.add(CommandClientSharedKt.serializeGroup(var10001));
            }

            var3.groupsEmitter.offer(list_1);
            $this$writeGroups_u24lambda_u240_1 = (BoxCommandClient.ScreenHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            $this$writeGroups_u24lambda_u240_1 = (BoxCommandClient.ScreenHandler)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$writeGroups_u24lambda_u240_1);
         if (var10000 != null) {
            Throwable var9 = var10000;
            int $i$a$_onFailure_BoxCommandClient$ScreenHandler$writeGroups$2_3_1426_0 = 0;
            Log.w("BoxCommandClient", "writeGroups failed: " + var9.getMessage());
         }
      }

      @Override
      public void writeConnectionEvents(@Nullable ConnectionEvents message) {
         BoxCommandClient.this.applyConnectionEvents(message, BoxCommandClient.this.screenGen, this.getGen(), BoxCommandClient.this.screenAccumulator);
      }
   }

      @SourceDebugExtension({"SMAP\nBoxCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClient$StatusHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1750:1\n1#2:1751\n*E\n"})
   private final class StatusHandler extends CcBaseHandler {
      public StatusHandler(int gen) {

super(gen);

      }

      @Override
      public void disconnected(@NotNull String message) {
         Intrinsics.checkNotNullParameter(message, "message");
         BoxCommandClient.StatusHandler var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         try {
            StatusHandler $this$disconnected_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$StatusHandler$disconnected$1_1_1365_0 = 0;
            Log.d("BoxCommandClient", "status disconnected gen=" + $this$disconnected_u24lambda_u240_1.getGen() + ": " + message);
            if ($this$disconnected_u24lambda_u240_1.getGen() == var3.statusGen.get() && var3.tunnelAlive) {
               var3.scheduleReconnect(var3.statusBackoff.next(), () -> BoxCommandClient.StatusHandler.disconnected$lambda$0$0(this));
            }

            $this$disconnected_u24lambda_u240_1 = (BoxCommandClient.StatusHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }

      @Override
      public void writeStatus(@Nullable StatusMessage message) {
         BoxCommandClient.StatusHandler var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         Object $this$writeStatus_u24lambda_u240_1;
         try {
            $this$writeStatus_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$StatusHandler$writeStatus$1_1_1376_0 = 0;
            if ($this$writeStatus_u24lambda_u240_1.getGen() != var3.statusGen.get()) {
               return;
            }

            if (message == null) {
               return;
            }

            if (StreamSinks.INSTANCE.getCcStatusSink() == null) {
               return;
            }

            HashMap snap_1 = new HashMap(10);
            snap_1.put("uplink", message.getUplink());
            snap_1.put("downlink", message.getDownlink());
            snap_1.put("uplinkTotal", message.getUplinkTotal());
            snap_1.put("downlinkTotal", message.getDownlinkTotal());
            snap_1.put("memory", message.getMemory());
            snap_1.put("memoryRuntime", message.getMemoryRuntime());
            snap_1.put("goroutines", message.getGoroutines());
            snap_1.put("connectionsIn", message.getConnectionsIn());
            snap_1.put("connectionsOut", message.getConnectionsOut());
            var3.statusEmitter.offer(snap_1);
            $this$writeStatus_u24lambda_u240_1 = (BoxCommandClient.StatusHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var8) {
            $this$writeStatus_u24lambda_u240_1 = (BoxCommandClient.StatusHandler)KotlinResult.ok(ResultKt.createFailure(var8));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$writeStatus_u24lambda_u240_1);
         if (var10000 != null) {
            Throwable var9 = var10000;
            int $i$a$_onFailure_BoxCommandClient$StatusHandler$writeStatus$2_3_1393_0 = 0;
            Log.w("BoxCommandClient", "writeStatus failed: " + var9.getMessage());
         }
      }

      private static final Unit disconnected$lambda$0$0(BoxCommandClient this$0) {
         if (this$0.tunnelAlive) {
            this$0.connectStatus();
         }

         return Unit.INSTANCE;
      }
   }

      @SourceDebugExtension({"SMAP\nBoxCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClient$TaildropInboxCallback\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1750:1\n1#2:1751\n*E\n"})
   private final class TaildropInboxCallback implements TaildropInboxHandler {
      private final int gen;
      @NotNull
      private final String tag;

      public TaildropInboxCallback(int gen, @NotNull String tag) {

super();
         Intrinsics.checkNotNullParameter(tag, "tag");

         this.gen = gen;
         this.tag = tag;
      }

      public void onInboxUpdate(@Nullable TaildropInbox inbox) {
         BoxCommandClient.TaildropInboxCallback var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         Object $this$onInboxUpdate_u24lambda_u240_1;
         try {
            $this$onInboxUpdate_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$TaildropInboxCallback$onInboxUpdate$1_1_548_0 = 0;
            if ($this$onInboxUpdate_u24lambda_u240_1.gen == var3.taildropInboxGen.get() && inbox != null) {
               var3.taildropInboxEmitter.offer(CommandClientSharedKt.taildropInboxMap(inbox, $this$onInboxUpdate_u24lambda_u240_1.tag));
            }

            $this$onInboxUpdate_u24lambda_u240_1 = (BoxCommandClient.TaildropInboxCallback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            $this$onInboxUpdate_u24lambda_u240_1 = (BoxCommandClient.TaildropInboxCallback)KotlinResult.ok(ResultKt.createFailure(var6));
         }

         Throwable var10000 = KotlinResult.exceptionOrNull($this$onInboxUpdate_u24lambda_u240_1);
         if (var10000 != null) {
            Throwable var7 = var10000;
            int $i$a$_onFailure_BoxCommandClient$TaildropInboxCallback$onInboxUpdate$2_3_551_0 = 0;
            Log.w("BoxCommandClient", "taildrop onInboxUpdate failed: " + var7.getClass().getSimpleName());
         }
      }

      public void onError(@Nullable String message) {
         BoxCommandClient.TaildropInboxCallback var2 = this;

         try {
            TaildropInboxCallback $this$onError_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$TaildropInboxCallback$onError$1_1_555_0 = 0;
            $this$onError_u24lambda_u240_1 = (BoxCommandClient.TaildropInboxCallback)KotlinResult.ok(
               Log.w("BoxCommandClient", "taildrop inbox stream error (gen=" + $this$onError_u24lambda_u240_1.gen + ")")
            );
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }
   }

      @SourceDebugExtension({"SMAP\nBoxCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxCommandClient.kt\ncom/leadaxe/lxbox/vpn/BoxCommandClient$TailscaleHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1750:1\n1#2:1751\n*E\n"})
   private final class TailscaleHandler implements TailscaleStatusHandler {
      private final int gen;

      public TailscaleHandler(int gen) {
         this.gen = gen;
      }

      public void onStatusUpdate(@Nullable TailscaleStatusUpdate update) {
         BoxCommandClient.TailscaleHandler var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         Object $this$onStatusUpdate_u24lambda_u240_1;
         try {
            $this$onStatusUpdate_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$TailscaleHandler$onStatusUpdate$1_1_440_0 = 0;
            if ($this$onStatusUpdate_u24lambda_u240_1.gen == var3.tailscaleGen.get() && update != null) {
               ArrayList out_1 = new ArrayList();
               TailscaleEndpointStatusIterator var10000 = update.endpoints();
               if (var10000 != null) {
                  TailscaleEndpointStatusIterator iter_1 = var10000;

                  while (iter_1.hasNext()) {
                     TailscaleEndpointStatus var13 = iter_1.next();
                     if (var13 != null) {
                        TailscaleEndpointStatus e_1 = var13;
                        out_1.add(CommandClientSharedKt.tailscaleEndpointMap(e_1));
                     }
                  }

                  var3.tailscaleEmitter.offer(out_1);
               }
            }

            $this$onStatusUpdate_u24lambda_u240_1 = (BoxCommandClient.TailscaleHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var9) {
            $this$onStatusUpdate_u24lambda_u240_1 = (BoxCommandClient.TailscaleHandler)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var14 = KotlinResult.exceptionOrNull($this$onStatusUpdate_u24lambda_u240_1);
         if (var14 != null) {
            Throwable var10 = var14;
            int $i$a$_onFailure_BoxCommandClient$TailscaleHandler$onStatusUpdate$2_3_449_0 = 0;
            Log.w("BoxCommandClient", "tailscale onStatusUpdate failed: " + var10.getClass().getSimpleName());
         }
      }

      public void onError(@Nullable String message) {
         BoxCommandClient.TailscaleHandler var2 = this;

         try {
            TailscaleHandler $this$onError_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$TailscaleHandler$onError$1_1_453_0 = 0;
            $this$onError_u24lambda_u240_1 = (BoxCommandClient.TailscaleHandler)KotlinResult.ok(
               Log.w("BoxCommandClient", "tailscale status stream error (gen=" + $this$onError_u24lambda_u240_1.gen + "): " + message)
            );
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }
   }

      private final class TailscalePingCallback implements TailscalePingHandler {
      private final int gen;

      public TailscalePingCallback(int gen) {
         this.gen = gen;
      }

      public void onPingResult(@Nullable TailscalePingResult result) {
         BoxCommandClient.TailscalePingCallback var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         try {
            TailscalePingCallback $this$onPingResult_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$TailscalePingCallback$onPingResult$1_1_611_0 = 0;
            if ($this$onPingResult_u24lambda_u240_1.gen == var3.tailscalePingGen.get() && result != null) {
               SnapshotEmitter var10000 = var3.tailscalePingEmitter;
               Pair[] var6 = new Pair[]{TuplesKt.to("latency_ms", result.getLatencyMs()), TuplesKt.to("is_direct", result.getIsDirect()), null, null, null};
               String var10004 = result.getEndpoint();
               if (var10004 == null) {
                  var10004 = "";
               }

               var6[2] = TuplesKt.to("endpoint", var10004);
               var10004 = result.getDERPRegionCode();
               if (var10004 == null) {
                  var10004 = "";
               }

               var6[3] = TuplesKt.to("derp_region_code", var10004);
               var10004 = result.getError();
               if (var10004 == null) {
                  var10004 = "";
               }

               var6[4] = TuplesKt.to("error", var10004);
               var10000.offer(MapsKt.mapOf(var6));
            }

            $this$onPingResult_u24lambda_u240_1 = (BoxCommandClient.TailscalePingCallback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var7) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var7));
         }
      }

      public void onError(@Nullable String message) {
         BoxCommandClient.TailscalePingCallback var2 = this;
         BoxCommandClient var3 = BoxCommandClient.this;

         try {
            TailscalePingCallback $this$onError_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_BoxCommandClient$TailscalePingCallback$onError$1_1_624_0 = 0;
            if ($this$onError_u24lambda_u240_1.gen == var3.tailscalePingGen.get()) {
               SnapshotEmitter var10000 = var3.tailscalePingEmitter;
               String var10002 = message;
               if (message == null) {
                  var10002 = "failed";
               }

               var10000.offer(MapsKt.mapOf(TuplesKt.to("error", var10002)));
            }

            $this$onError_u24lambda_u240_1 = (BoxCommandClient.TailscalePingCallback)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var6) {
            Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
         }
      }
   }
}
