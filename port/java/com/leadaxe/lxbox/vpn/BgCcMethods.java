package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.content.Context;
import android.util.Log;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.StringBox;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBgCcMethods.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgCcMethods.kt\ncom/leadaxe/lxbox/vpn/BgCcMethods\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,396:1\n1#2:397\n296#3,2:398\n1586#3:400\n1661#3,3:401\n*S KotlinDebug\n*F\n+ 1 BgCcMethods.kt\ncom/leadaxe/lxbox/vpn/BgCcMethods\n*L\n372#1:398,2\n374#1:400\n374#1:401,3\n*E\n"})
public final class BgCcMethods {
   @NotNull
   public static final BgCcMethods INSTANCE = new BgCcMethods();
   @NotNull
   private static final String TAG = "BgCcMethods";
   @NotNull
   private static final Object NOT_HANDLED = new Object();
   @NotNull
   private static final String NO_CLIENT = "no command client";
   @NotNull
   private static final Object inspectLock = new Object();
   private static final ExecutorService ioPool = Executors.newCachedThreadPool((p0) -> BgCcMethods.ioPool$lambda$0(p0));

   private BgCcMethods() {
   }

   @NotNull
   public final Object getNOT_HANDLED() {
      return NOT_HANDLED;
   }

   private final void bg(Function0<Unit> block) {
      ioPool.execute(() -> BgCcMethods.bg$lambda$0(it));
   }

   private final BoxCommandClient ensure() {
      return ScreenCoreSession.INSTANCE.ensure();
   }

   private final BoxCommandClient current() {
      return ScreenCoreSession.INSTANCE.getClient();
   }

   private final Map<String, String> noClientError() {
      Pair[] var1 = new Pair[]{TuplesKt.to("error", "error"), TuplesKt.to("message", "no command client")};
      return MapsKt.mapOf(var1);
   }

   private final String impairResult(Map<String, String> r) {
      if (r == null) {
         return null;
      } else {
         String var10000 = (String)r.get("error");
         if (var10000 != null) {
            String it_1 = var10000;
            int $i$a$_let_BgCcMethods$impairResult$1_1_61_0 = 0;
            throw new BgError(it_1, (String)r.get("message"));
         } else {
            var10000 = (String)r.get("content");
            if (var10000 == null) {
               var10000 = "";
            }

            return var10000;
         }
      }
   }

   @Nullable
   public final Object handle(@NotNull Context ctx, @NotNull String method, @NotNull BgArgs a) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(method, "method");
      Intrinsics.checkNotNullParameter(a, "a");
      if (StringsKt.startsWith(method, "probe", false)
         || Intrinsics.areEqual(method, "formatConfig")
         || Intrinsics.areEqual(method, "checkConfig")
         || Intrinsics.areEqual(method, "inspectRuleSet")) {
         BoxApplication.Companion.noteCoreUse();
      }

      return this.dispatch(ctx, method, a);
   }

   // $VF: Extended synchronized range to monitorexit
   private final Object dispatch(Context ctx, String method, BgArgs a) {
      switch (method.hashCode()) {
         case -2106266459:
            if (method.equals("ccGetUrlViaOutbound")) {
               BoxCommandClient cc = this.ensure();
               return cc == null
                  ? MapsKt.mapOf(TuplesKt.to("error", "not connected"))
                  : cc.getUrlViaOutbound(
                     BgArgs.str$default(a, "tag", null, 2, null),
                     BgArgs.str$default(a, "link", null, 2, null),
                     a.intValue("timeoutMs", 0),
                     a.intValue("maxBytes", 0),
                     BgArgs.str$default(a, "userAgent", null, 2, null),
                     BoxCommandClientKt.headerPairsArg(a.get("headers"))
                  );
            }

            return NOT_HANDLED;
         case -1940377014:
            if (!method.equals("ccTaildropDelete")) {
               return NOT_HANDLED;
            }
            break;
         case -1906652646:
            if (method.equals("streamCancel")) {
               StreamSinks.INSTANCE.cancel(BgArgs.str$default(a, "stream", null, 2, null));
               return true;
            }

            return NOT_HANDLED;
         case -1882510806:
            if (method.equals("ccStopTailscalePing")) {
               BoxCommandClient var135 = this.current();
               if (var135 != null) {
                  BoxCommandClient cc_3 = var135;
                  int $i$a$_let_BgCcMethods$dispatch$5_3_139_0 = 0;
                  INSTANCE.bg(() -> BgCcMethods.dispatch$lambda$4$0($cc));
               } else {
                  var135 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case -1829195342:
            if (method.equals("ccStopConnectionTest")) {
               BoxCommandClient var133 = this.current();
               if (var133 != null) {
                  BoxCommandClient cc_4 = var133;
                  int $i$a$_let_BgCcMethods$dispatch$7_4_155_0 = 0;
                  INSTANCE.bg(() -> BgCcMethods.dispatch$lambda$6$0($cc));
               } else {
                  var133 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case -1778936704:
            if (method.equals("ccSetImpair")) {
               BoxCommandClient var138 = this.ensure();
               return this.impairResult(
                  var138 != null ? var138.setImpair(BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "entry", null, 2, null)) : null
               );
            }

            return NOT_HANDLED;
         case -1663278634:
            if (method.equals("ccGetTailscaleStatus")) {
               BoxCommandClient cc = this.ensure();

               Map var61;
               try {
                  var61 = cc != null ? cc.getTailscaleStatus(BgArgs.str$default(a, "tag", null, 2, null)) : null;
               } catch (UnsupportedOperationException var16) {
                  throw new BgError("unimplemented", null);
               } catch (Throwable var17) {
                  var61 = null;
               }

               return var61;
            }

            return NOT_HANDLED;
         case -1641436825:
            if (method.equals("streamListen")) {
               return StreamSinks.INSTANCE.listen(BgArgs.str$default(a, "stream", null, 2, null));
            }

            return NOT_HANDLED;
         case -1616970678:
            if (method.equals("ccGetGroups")) {
               BoxCommandClient var132 = this.ensure();
               return var132 != null ? var132.getGroups() : null;
            }

            return NOT_HANDLED;
         case -1581955413:
            if (method.equals("ccGetRunningConfig")) {
               BoxCommandClient var131 = this.ensure();
               return var131 != null ? var131.getRunningConfig() : null;
            }

            return NOT_HANDLED;
         case -1367017263:
            if (method.equals("probeUrlTest")) {
               return ProbeSession.INSTANCE
                  .urlTest(
                     a.longValue("runId", 0L), BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "link", null, 2, null), a.intValue("timeoutMs", 0)
                  );
            }

            return NOT_HANDLED;
         case -1362842575:
            if (method.equals("ccUrlTestOutbound")) {
               BoxCommandClient cc = this.ensure();
               Map var143;
               if (cc == null) {
                  Pair[] var60 = new Pair[]{TuplesKt.to("delay", 0), TuplesKt.to("error", "not connected")};
                  var143 = MapsKt.mapOf(var60);
               } else {
                  var143 = cc.urlTestOutbound(BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "link", null, 2, null), a.intValue("timeoutMs", 0));
               }

               return var143;
            }

            return NOT_HANDLED;
         case -1341676322:
            if (method.equals("ccUrlTestGroup")) {
               BoxCommandClient var130 = this.ensure();
               return var130 != null ? var130.urlTestGroup(BgArgs.str$default(a, "tag", null, 2, null)) : false;
            }

            return NOT_HANDLED;
         case -1259821342:
            if (!method.equals("ccTaildropMarkRead")) {
               return NOT_HANDLED;
            }
            break;
         case -1244798987:
            if (method.equals("ccScheduleImpair")) {
               BoxCommandClient var137 = this.ensure();
               return this.impairResult(
                  var137 != null
                     ? var137.scheduleImpair(
                        BgArgs.str$default(a, "tag", null, 2, null),
                        BgArgs.str$default(a, "entries", null, 2, null),
                        BgArgs.str$default(a, "start", null, 2, null),
                        BgArgs.str$default(a, "repeat", null, 2, null)
                     )
                     : null
               );
            }

            return NOT_HANDLED;
         case -1235701892:
            if (method.equals("ccGetWireGuardStatus")) {
               Map var129;
               label521: {
                  BoxCommandClient var128 = this.ensure();
                  if (var128 != null) {
                     var129 = var128.getWireGuardStatus(BgArgs.str$default(a, "tag", null, 2, null));
                     if (var129 != null) {
                        break label521;
                     }
                  }

                  var129 = this.noClientError();
               }

               Map r = var129;
               Object err = r.get("error");
               if (err != null) {
                  String var139 = err.toString();
                  Object var141 = r.get("message");
                  throw new BgError(var139, var141 != null ? var141.toString() : null);
               }

               return r;
            }

            return NOT_HANDLED;
         case -1124340782:
            if (method.equals("probeStop")) {
               BgCcMethods var36 = this;

               try {
                  BgCcMethods $this$dispatch_u24lambda_u2414_11 = var36;
                  int $i$a$_runCatching_BgCcMethods$dispatch$15_11_296_0 = 0;
                  ProbeSession.INSTANCE.stop(a.longValue("runId", 0L));
                  $this$dispatch_u24lambda_u2414_11 = (BgCcMethods)KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var14) {
                  Object var56 = KotlinResult.ok(ResultKt.createFailure(var14));
               }

               return null;
            }

            return NOT_HANDLED;
         case -1084304566:
            if (method.equals("ccStartTailscaleStatus")) {
               BoxCommandClient cc = this.ensure();
               if (cc != null) {
                  this.bg(() -> BgCcMethods.dispatch$lambda$1($cc));
               }

               return cc != null;
            }

            return NOT_HANDLED;
         case -1015514981:
            if (method.equals("ccResumeClients")) {
               BoxCommandClient var126 = this.ensure();
               if (var126 != null) {
                  BoxCommandClient var55 = var126;
                  int $i$a$_apply_BgCcMethods$dispatch$12_8_200_0 = 0;
                  var55.resumeStatus();
                  var55.resumeScreen();
               } else {
                  var126 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case -912003314:
            if (method.equals("ccStopStunTest")) {
               StunTestBridge.INSTANCE.stop();
               return true;
            }

            return NOT_HANDLED;
         case -857321412:
            if (method.equals("probeStunTest")) {
               return ProbeSession.INSTANCE
                  .stunTest(
                     a.longValue("runId", 0L), BgArgs.str$default(a, "server", null, 2, null), BgArgs.str$default(a, "tag", null, 2, null), a.intValue("timeoutMs", 0)
                  );
            }

            return NOT_HANDLED;
         case -815977814:
            if (method.equals("ccStopTailscaleStatus")) {
               BoxCommandClient var124 = this.current();
               if (var124 != null) {
                  BoxCommandClient cc_2 = var124;
                  int $i$a$_let_BgCcMethods$dispatch$3_2_102_0 = 0;
                  INSTANCE.bg(() -> BgCcMethods.dispatch$lambda$2$0($cc));
               } else {
                  var124 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case -727889149:
            if (method.equals("getCoreVersion")) {
               return this.coreVersion(ctx);
            }

            return NOT_HANDLED;
         case -653042061:
            if (method.equals("ccConnectProfiler")) {
               BoxCommandClient var122 = this.ensure();
               if (var122 != null) {
                  var122.connectProfiler();
               } else {
                  Object var123 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case -538451675:
            if (method.equals("ccStopTaildropInbox")) {
               BoxCommandClient var120 = this.current();
               if (var120 != null) {
                  BoxCommandClient cc_5 = var120;
                  int $i$a$_let_BgCcMethods$dispatch$9_5_166_0 = 0;
                  INSTANCE.bg(() -> BgCcMethods.dispatch$lambda$8$0($cc));
               } else {
                  var120 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case -515383278:
            if (method.equals("ccGetPool")) {
               BoxCommandClient var119 = this.ensure();
               return var119 != null ? var119.getPool(BgArgs.str$default(a, "tag", null, 2, null)) : null;
            }

            return NOT_HANDLED;
         case -508889841:
            if (method.equals("ccTailscaleLogin")) {
               BoxCommandClient cc = this.ensure();
               Map r = cc == null
                  ? this.noClientError()
                  : cc.tailscaleLogin(BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "auth_key", null, 2, null));
               if (r != null) {
                  BgError var118;
                  String var10002 = (String)r.get("error");
                  if (var10002 == null) {
                     var10002 = "error";
                  }

                  var118 = new BgError(var10002, (String)r.get("message"));
                  throw var118;
               }

               return null;
            }

            return NOT_HANDLED;
         case -494839150:
            if (method.equals("probeStart")) {
               return ProbeSession.INSTANCE.start(BgArgs.str$default(a, "config", null, 2, null));
            }

            return NOT_HANDLED;
         case -440479336:
            if (method.equals("ccSetTailscaleExitNode")) {
               BoxCommandClient cc = this.ensure();
               return cc == null
                  ? "no command client"
                  : cc.setTailscaleExitNode(BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "stable_id", null, 2, null));
            }

            return NOT_HANDLED;
         case -335547002:
            if (method.equals("ccGetImpairStatus")) {
               BoxCommandClient var10001 = this.ensure();
               return this.impairResult(var10001 != null ? var10001.getImpairStatus(BgArgs.str$default(a, "tag", null, 2, null)) : null);
            }

            return NOT_HANDLED;
         case -72124276:
            if (method.equals("ccSelectOutbound")) {
               BoxCommandClient var117 = this.ensure();
               return var117 != null
                  ? var117.selectOutbound(BgArgs.str$default(a, "group", null, 2, null), BgArgs.str$default(a, "tag", null, 2, null))
                  : false;
            }

            return NOT_HANDLED;
         case -36735726:
            if (method.equals("ccStartConnectionTest")) {
               BoxCommandClient cc = this.ensure();
               String link = BgArgs.str$default(a, "link", null, 2, null);
               String pkg = BgArgs.str$default(a, "package_name", null, 2, null);
               int depth = a.intValue("depth", 0);
               boolean fresh = a.bool("fresh", false);
               String ua = BgArgs.str$default(a, "user_agent", null, 2, null);
               int maxBytes = a.intValue("max_bytes", 0);
               List headers = BoxCommandClientKt.headerPairsArg(a.get("headers"));
               if (cc != null) {
                  this.bg(() -> BgCcMethods.dispatch$lambda$5($cc, (Map<String, ? extends Object>)null, (Function1<Object, Unit>)null, $depth, $fresh, $ua, $maxBytes, $headers));
               }

               return cc != null;
            }

            return NOT_HANDLED;
         case 58035574:
            if (method.equals("ccConnectScreen")) {
               BoxCommandClient var115 = this.ensure();
               if (var115 != null) {
                  var115.connectScreen();
               } else {
                  Object var116 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case 136295757:
            if (method.equals("ccGetOutbounds")) {
               BoxCommandClient var114 = this.ensure();
               return var114 != null ? var114.getOutbounds() : null;
            }

            return NOT_HANDLED;
         case 254463165:
            if (method.equals("ccCloseConnections")) {
               BoxCommandClient var113 = this.ensure();
               return var113 != null ? var113.closeConnections() : false;
            }

            return NOT_HANDLED;
         case 305819242:
            if (method.equals("checkConfig")) {
               Map var31;
               try {
                  BoxApplication.Companion.ensureLibbox();
                  Libbox.checkConfig(BgArgs.str$default(a, "config", null, 2, null));
                  var31 = MapsKt.mapOf(TuplesKt.to("ok", true));
               } catch (Throwable var20) {
                  Log.d("BgCcMethods", "checkConfig rejected: " + var20.getMessage());
                  Pair[] var65 = new Pair[]{TuplesKt.to("ok", false), null};
                  String var140 = var20.getMessage();
                  if (var140 == null) {
                     var140 = var20.toString();
                  }

                  var65[1] = TuplesKt.to("error", var140);
                  var31 = MapsKt.mapOf(var65);
               }

               return var31;
            }

            return NOT_HANDLED;
         case 392067786:
            if (method.equals("ccStartTailscalePing")) {
               BoxCommandClient cc = this.ensure();
               String tag = BgArgs.str$default(a, "tag", null, 2, null);
               String ip = BgArgs.str$default(a, "peer_ip", null, 2, null);
               if (cc != null) {
                  this.bg(() -> BgCcMethods.dispatch$lambda$3($cc, (Map<String, ? extends Object>)null, $ip));
               }

               return cc != null;
            }

            return NOT_HANDLED;
         case 562397814:
            if (method.equals("ccCloseConnection")) {
               BoxCommandClient var112 = this.ensure();
               return var112 != null ? var112.closeConnection(BgArgs.str$default(a, "id", null, 2, null)) : false;
            }

            return NOT_HANDLED;
         case 766619816:
            if (method.equals("ccDisconnectScreen")) {
               BoxCommandClient var110 = this.current();
               if (var110 != null) {
                  var110.disconnectScreen();
               } else {
                  Object var111 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case 859556038:
            if (method.equals("ccClearDnsCache")) {
               Map var109;
               label526: {
                  BoxCommandClient var108 = this.ensure();
                  if (var108 != null) {
                     var109 = var108.clearDnsCache();
                     if (var109 != null) {
                        break label526;
                     }
                  }

                  var109 = MapsKt.mapOf(TuplesKt.to("error", "not_running"));
               }

               Map r = var109;
               String var51 = (String)r.get("error");
               if (var51 != null) {
                  int $i$a$_let_BgCcMethods$dispatch$13_9_275_0 = 0;
                  throw new BgError(var51, (String)r.get("message"));
               }

               return true;
            }

            return NOT_HANDLED;
         case 864509765:
            if (method.equals("ccStopNetworkQualityTest")) {
               NetworkQualityBridge.INSTANCE.stop();
               return true;
            }

            return NOT_HANDLED;
         case 977618866:
            if (method.equals("ccPauseClients")) {
               BoxCommandClient var106 = this.current();
               if (var106 != null) {
                  BoxCommandClient var50 = var106;
                  int $i$a$_apply_BgCcMethods$dispatch$11_7_196_0 = 0;
                  var50.pauseStatus();
                  var50.pauseScreen();
               } else {
                  var106 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case 993746858:
            if (method.equals("ccSetEndpointEnabled")) {
               Map var105;
               label516: {
                  BoxCommandClient var104 = this.ensure();
                  if (var104 != null) {
                     var105 = var104.setEndpointEnabled(BgArgs.str$default(a, "tag", null, 2, null), a.bool("enabled", true));
                     if (var105 != null) {
                        break label516;
                     }
                  }

                  var105 = this.noClientError();
               }

               Map r = var105;
               String err = (String)r.get("error");
               if (err != null) {
                  throw new BgError(err, (String)r.get("message"));
               }

               String var142 = (String)r.get("state");
               if (var142 == null) {
                  var142 = "";
               }

               return var142;
            }

            return NOT_HANDLED;
         case 1088930323:
            if (method.equals("ccGetEffectiveConfig")) {
               BoxCommandClient var103 = this.ensure();
               return var103 != null ? var103.getEffectiveConfig() : null;
            }

            return NOT_HANDLED;
         case 1106305272:
            if (method.equals("ccResyncForReopen")) {
               BoxCommandClient var101 = this.ensure();
               if (var101 != null) {
                  BoxCommandClient var48 = var101;
                  int $i$a$_apply_BgCcMethods$dispatch$1_1_85_0 = 0;
                  var48.resyncForReopen();
                  var48.disconnectProfiler();
               } else {
                  var101 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case 1109390098:
            if (method.equals("inspectRuleSet")) {
               Object var47 = inspectLock;
               synchronized (var47) {
                  int $i$a$_synchronized_BgCcMethods$dispatch$16_12_329_0 = 0;

                  Map var8;
                  try {
                     BoxApplication.Companion.ensureLibbox();
                     StringBox var99 = Libbox.inspectRuleSet(BgArgs.str$default(a, "path", null, 2, null), a.intValue("limit", 100));
                     String json_12 = var99 != null ? var99.getValue() : null;
                     Map var100;
                     if (json_12 == null) {
                        Pair[] var9 = new Pair[]{TuplesKt.to("ok", false), TuplesKt.to("error", "empty answer")};
                        var100 = MapsKt.mapOf(var9);
                     } else {
                        Pair[] var82 = new Pair[]{TuplesKt.to("ok", true), TuplesKt.to("json", json_12)};
                        var100 = MapsKt.mapOf(var82);
                     }

                     var8 = var100;
                  } catch (Throwable var18) {
                     Log.d("BgCcMethods", "inspectRuleSet failed: " + var18.getMessage());
                     Pair[] var10 = new Pair[]{TuplesKt.to("ok", false), null};
                     String var10003 = var18.getMessage();
                     if (var10003 == null) {
                        var10003 = var18.toString();
                     }

                     var10[1] = TuplesKt.to("error", var10003);
                     var8 = MapsKt.mapOf(var10);
                  }

                  return var8;
               }
            }

            return NOT_HANDLED;
         case 1125049580:
            if (method.equals("ccStunTest")) {
               BoxCommandClient cc = this.ensure();
               return cc == null
                  ? MapsKt.mapOf(TuplesKt.to("error", "not connected"))
                  : cc.stunTest(BgArgs.str$default(a, "server", null, 2, null), BgArgs.str$default(a, "tag", null, 2, null), a.intValue("timeoutMs", 0));
            }

            return NOT_HANDLED;
         case 1194765641:
            if (method.equals("ccGetGroup")) {
               BoxCommandClient var98 = this.ensure();
               return var98 != null ? var98.getGroup(BgArgs.str$default(a, "tag", null, 2, null)) : null;
            }

            return NOT_HANDLED;
         case 1205010369:
            if (method.equals("ccGetRules")) {
               BoxCommandClient var97 = this.ensure();
               return var97 != null ? var97.getRules() : null;
            }

            return NOT_HANDLED;
         case 1211478728:
            if (method.equals("ccGetOutboundConfig")) {
               BoxCommandClient var96 = this.ensure();
               return var96 != null ? var96.getOutboundConfig(BgArgs.str$default(a, "tag", null, 2, null)) : null;
            }

            return NOT_HANDLED;
         case 1309283271:
            if (!method.equals("ccTaildropCancelReceiving")) {
               return NOT_HANDLED;
            }
            break;
         case 1364614730:
            if (method.equals("probeCancel")) {
               BgCcMethods var26 = this;

               try {
                  BgCcMethods $this$dispatch_u24lambda_u2413_10 = var26;
                  int $i$a$_runCatching_BgCcMethods$dispatch$14_10_295_0 = 0;
                  ProbeSession.INSTANCE.cancel(a.longValue("runId", 0L));
                  $this$dispatch_u24lambda_u2413_10 = (BgCcMethods)KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var15) {
                  Object var44 = KotlinResult.ok(ResultKt.createFailure(var15));
               }

               return null;
            }

            return NOT_HANDLED;
         case 1404290212:
            if (method.equals("ccTailscaleLogout")) {
               BoxCommandClient cc = this.ensure();
               return cc == null ? "no command client" : cc.tailscaleLogout(BgArgs.str$default(a, "tag", null, 2, null));
            }

            return NOT_HANDLED;
         case 1460818457:
            if (method.equals("formatConfig")) {
               String text = BgArgs.str$default(a, "config", null, 2, null);
               String var89;
               if (StringsKt.isBlank(text)) {
                  var89 = null;
               } else {
                  String var43;
                  try {
                     BoxApplication.Companion.ensureLibbox();
                     StringBox var95 = Libbox.formatConfig(text);
                     var43 = var95 != null ? var95.getValue() : null;
                  } catch (Throwable var13) {
                     Log.d("BgCcMethods", "formatConfig failed: " + var13.getMessage());
                     var43 = null;
                  }

                  var89 = var43;
               }

               return var89;
            }

            return NOT_HANDLED;
         case 1482991113:
            if (method.equals("probeGetUrl")) {
               return ProbeSession.INSTANCE
                  .getUrl(
                     a.longValue("runId", 0L),
                     BgArgs.str$default(a, "tag", null, 2, null),
                     BgArgs.str$default(a, "link", null, 2, null),
                     a.intValue("timeoutMs", 0),
                     a.intValue("maxBytes", 0),
                     BgArgs.str$default(a, "userAgent", null, 2, null),
                     BoxCommandClientKt.headerPairsArg(a.get("headers"))
                  );
            }

            return NOT_HANDLED;
         case 1501156273:
            if (method.equals("ccConnectionTestOnce")) {
               BoxCommandClient cc = this.ensure();
               return cc == null
                  ? MapsKt.mapOf(TuplesKt.to("error", "not connected"))
                  : cc.connectionTestOnce(
                     BgArgs.str$default(a, "link", null, 2, null),
                     BgArgs.str$default(a, "tag", null, 2, null),
                     BgArgs.str$default(a, "user_agent", null, 2, null),
                     a.intValue("max_bytes", 0),
                     BoxCommandClientKt.headerPairsArg(a.get("headers")),
                     a.intValue("timeoutMs", 0)
                  );
            }

            return NOT_HANDLED;
         case 1691581733:
            if (method.equals("ccDisconnectProfiler")) {
               BoxCommandClient var93 = this.current();
               if (var93 != null) {
                  var93.disconnectProfiler();
               } else {
                  Object var94 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case 1736126917:
            if (method.equals("ccStartTaildropInbox")) {
               BoxCommandClient cc = this.ensure();
               String tag = BgArgs.str$default(a, "tag", null, 2, null);
               if (cc != null) {
                  this.bg(() -> BgCcMethods.dispatch$lambda$7($cc, $tag));
               }

               return cc != null;
            }

            return NOT_HANDLED;
         case 1842812835:
            if (method.equals("ccNetworkQualityTest")) {
               BoxCommandClient cc = this.ensure();
               return cc == null
                  ? MapsKt.mapOf(TuplesKt.to("error", "not connected"))
                  : cc.networkQualityTest(
                     BgArgs.str$default(a, "configUrl", null, 2, null), BgArgs.str$default(a, "tag", null, 2, null), a.intValue("maxRuntimeSeconds", 20)
                  );
            }

            return NOT_HANDLED;
         case 1865763367:
            if (method.equals("ccGetDnsGroups")) {
               BoxCommandClient var92 = this.ensure();
               return var92 != null ? var92.getDnsGroups() : null;
            }

            return NOT_HANDLED;
         case 1936005360:
            if (method.equals("ccSetStatusFast")) {
               BoxCommandClient var90 = this.ensure();
               if (var90 != null) {
                  var90.setStatusFast(a.bool("fast", false));
               } else {
                  Object var91 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         case 1951410411:
            if (method.equals("ccTaildropInboxSnapshot")) {
               BoxCommandClient cc = this.ensure();
               String tag = BgArgs.str$default(a, "tag", null, 2, null);
               return cc != null && tag.length() != 0 ? this.taildropInboxWithHashes(cc, tag) : null;
            }

            return NOT_HANDLED;
         case 1971734412:
            if (method.equals("ccCancelPing")) {
               BoxCommandClient var10000 = this.current();
               if (var10000 != null) {
                  var10000.cancelPing();
               } else {
                  Object var88 = null;
               }

               return true;
            }

            return NOT_HANDLED;
         default:
            return NOT_HANDLED;
      }

      BoxCommandClient cc = this.ensure();
      String tag = BgArgs.str$default(a, "tag", null, 2, null);
      String name = BgArgs.str$default(a, "name", null, 2, null);
      if (cc != null) {
         String var144;
         if (Intrinsics.areEqual(method, "ccTaildropDelete")) {
            String var85 = cc.taildropDelete(tag, name);
            int $i$a$_also_BgCcMethods$dispatch$10_6_178_0 = 0;
            if (var85 == null) {
               Taildrop.INSTANCE.dismissReceived(ctx, tag, name);
            }

            var144 = var85;
         } else {
            var144 = Intrinsics.areEqual(method, "ccTaildropCancelReceiving")
               ? cc.taildropCancelReceiving(tag, BgArgs.str$default(a, "sender_id", null, 2, null), name)
               : cc.taildropMarkRead(tag);
         }

         return var144;
      } else {
         return "no command client";
      }
   }

   private final String coreVersion(Context ctx) {
      Object var12 = null;
      BgCcMethods var4 = this;

      Object $this$coreVersion_u24lambda_u240_1;
      try {
         $this$coreVersion_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_BgCcMethods$coreVersion$stamp$1_1_352_0 = 0;
         $this$coreVersion_u24lambda_u240_1 = (BgCcMethods)KotlinResult.ok(
            ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0).lastUpdateTime
         );
      } catch (Throwable var9) {
         $this$coreVersion_u24lambda_u240_1 = (BgCcMethods)KotlinResult.ok(ResultKt.createFailure(var9));
      }

      Long var14 = 0L;
      long stamp = ((Number)(KotlinResult.isFailure($this$coreVersion_u24lambda_u240_1) ? var14 : $this$coreVersion_u24lambda_u240_1)).longValue();
      if (!BoxApplication.Companion.getLibboxLoaded()) {
         String var11 = NativeCache.INSTANCE.coreVersion(ctx, stamp);
         if (var11 != null) {
            int $i$a$_let_BgCcMethods$coreVersion$1_2_356_0 = 0;
            return var11;
         }
      }

      try {
         BoxApplication.Companion.ensureLibbox();
         $this$coreVersion_u24lambda_u240_1 = Libbox.version();
         int $i$a$_also_BgCcMethods$coreVersion$2_3_360_0 = 0;
         NativeCache var10000 = NativeCache.INSTANCE;
         Intrinsics.checkNotNull($this$coreVersion_u24lambda_u240_1);
         var10000.setCoreVersion(ctx, stamp, $this$coreVersion_u24lambda_u240_1);
         Intrinsics.checkNotNull($this$coreVersion_u24lambda_u240_1);
         var12 = $this$coreVersion_u24lambda_u240_1;
      } catch (Throwable var8) {
         Log.e("BgCcMethods", "getCoreVersion failed", var8);
         var12 = "";
      }

      return (String)var12;
   }

   private final Map<String, Object> taildropInboxWithHashes(BoxCommandClient cc, String tag) {
      Map var10000 = cc.taildropInboxOnce(tag, 3000L);
      if (var10000 == null) {
         return null;
      } else {
         Map snap = var10000;
         Iterable $this$firstOrNull_1 = Taildrop.INSTANCE.taildropDirectories$app_debug(ConfigManager.INSTANCE.load());
         int $i$f$firstOrNull_1_372 = 0;
         Iterator var8 = $this$firstOrNull_1.iterator();

         while (true) {
            if (var8.hasNext()) {
               Object element_1 = var8.next();
               Pair it_2 = (Pair)element_1;
               int $i$a$_firstOrNull_BgCcMethods$taildropInboxWithHashes$dir$1_2_398_0 = 0;
               if (!Intrinsics.areEqual(it_2.getFirst(), tag)) {
                  continue;
               }

               var10000 = (Map)element_1;
               break;
            }

            var10000 = null;
            break;
         }

         String dir = (Pair)var10000 != null ? (String)((Pair)var10000).getSecond() : null;
         Object var19 = snap.get("files");
         List var26 = var19 instanceof List ? (List)var19 : null;
         if ((var19 instanceof List ? (List)var19 : null) == null) {
            var26 = CollectionsKt.emptyList();
         }

         var19 = var26;
         $i$f$firstOrNull_1_372 = 0;
         var destination_4 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)var19, 10));
         int $i$f$mapTo_4_400 = 0;

         for (Object item_4 : var19) {
            Map var13 = (Map)item_4;
            int $i$a$_map_BgCcMethods$taildropInboxWithHashes$files$1_5_402_0 = 0;
            Object var15 = var13.get("name");
            String var27 = var15 instanceof String ? (String)var15 : null;
            if ((var15 instanceof String ? (String)var15 : null) == null) {
               var27 = "";
            }

            String name_5 = var27;
            String hash_5 = dir != null && name_5.length() != 0 ? INSTANCE.sha256Hex(new File(dir, name_5)) : "";
            destination_4.add(MapsKt.plus(var13, TuplesKt.to("sha256", hash_5)));
         }

         List files = (List)destination_4;
         return MapsKt.plus(snap, TuplesKt.to("files", files));
      }
   }

   private final String sha256Hex(File f) {
      BgCcMethods var2 = this;

      Object $this$sha256Hex_u24lambda_u240_1;
      try {
         $this$sha256Hex_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_BgCcMethods$sha256Hex$1_1_382_0 = 0;
         if (!f.isFile()) {
            return "";
         }

         MessageDigest md_1 = MessageDigest.getInstance("SHA-256");
         var var6 = new FileInputStream(f);
         Throwable var7 = null;

         try {
            FileInputStream input_2 = var6;
            int $i$a$_use_BgCcMethods$sha256Hex$1$1_2_385_1 = 0;
            byte[] buf_2 = new byte[65536];

            while (true) {
               int n_2 = input_2.read(buf_2);
               if (n_2 < 0) {
                  Unit var21 = Unit.INSTANCE;
                  break;
               }

               md_1.update(buf_2, 0, n_2);
            }
         } catch (Throwable var15) {
            var7 = var15;
            throw var15;
         } finally {
            CloseableKt.closeFinally(var6, var7);
         }

         byte[] var10000 = md_1.digest();
         Intrinsics.checkNotNullExpressionValue(var10000, "digest(...)");
         $this$sha256Hex_u24lambda_u240_1 = (BgCcMethods)KotlinResult.ok(
            ArraysKt.joinToString(var10000, "", null, null, 0, null, (p0) -> BgCcMethods.sha256Hex$lambda$0$1(p0))
         );
      } catch (Throwable var17) {
         $this$sha256Hex_u24lambda_u240_1 = (BgCcMethods)KotlinResult.ok(ResultKt.createFailure(var17));
      }

      String var20 = "";
      return (String)(KotlinResult.isFailure($this$sha256Hex_u24lambda_u240_1) ? var20 : $this$sha256Hex_u24lambda_u240_1);
   }

   private static final Thread ioPool$lambda$0(Runnable r) {
      Thread var1 = new Thread(r, "lxbox-cc-io");
      int $i$a$_apply_BgCcMethods$ioPool$1$1_1_44_0 = 0;
      var1.setDaemon(true);
      return var1;
   }

   private static final void bg$lambda$0(Function0 $block) {
      try {
         Object var4 = KotlinResult.ok($block.invoke());
      } catch (Throwable var3) {
         Object var1 = KotlinResult.ok(ResultKt.createFailure(var3));
      }
   }

   private static final Unit dispatch$lambda$2$0(BoxCommandClient $cc) {
      $cc.stopTailscaleStatus();
      return Unit.INSTANCE;
   }

   private static final Unit dispatch$lambda$4$0(BoxCommandClient $cc) {
      $cc.stopTailscalePing();
      return Unit.INSTANCE;
   }

   private static final Unit dispatch$lambda$6$0(BoxCommandClient $cc) {
      $cc.stopConnectionTest();
      return Unit.INSTANCE;
   }

   private static final Unit dispatch$lambda$8$0(BoxCommandClient $cc) {
      $cc.stopTaildropInbox();
      return Unit.INSTANCE;
   }

   private static final Unit dispatch$lambda$1(BoxCommandClient $cc) {
      $cc.startTailscaleStatus();
      return Unit.INSTANCE;
   }

   private static final Unit dispatch$lambda$3(BoxCommandClient $cc, String $tag, String $ip) {
      $cc.startTailscalePing($tag, $ip);
      return Unit.INSTANCE;
   }

   private static final Unit dispatch$lambda$5(
      BoxCommandClient $cc, String $link, String $pkg, int $depth, boolean $fresh, String $ua, int $maxBytes, List $headers
   ) {
      $cc.startConnectionTest($link, $pkg, $depth, $fresh, $ua, $maxBytes, $headers);
      return Unit.INSTANCE;
   }

   private static final Unit dispatch$lambda$7(BoxCommandClient $cc, String $tag) {
      $cc.startTaildropInbox($tag);
      return Unit.INSTANCE;
   }

   private static final CharSequence sha256Hex$lambda$0$1(byte it) {
      String var1 = "%02x";
      Object[] var2 = new Object[]{it};
      String var10000 = String.format(var1, Arrays.copyOf(var2, var2.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "format(...)");
      return var10000;
   }
}
