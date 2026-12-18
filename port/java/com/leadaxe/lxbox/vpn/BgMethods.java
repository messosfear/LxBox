package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.net.VpnService;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.os.Debug.MemoryInfo;
import android.util.Log;
import com.leadaxe.lxbox.R.string;
import com.leadaxe.lxbox.appfunctions.AppFunctionsGate;
import com.leadaxe.lxbox.appfunctions.AssistantCore;
import com.leadaxe.lxbox.appfunctions.AssistantError;
import java.io.ByteArrayInputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.Job.DefaultImpls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

@SourceDebugExtension({"SMAP\nBgMethods.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BgMethods.kt\ncom/leadaxe/lxbox/vpn/BgMethods\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,576:1\n1586#2:577\n1661#2,3:578\n1642#2,10:581\n1915#2:591\n1916#2:593\n1652#2:594\n1#3:592\n1#3:595\n*S KotlinDebug\n*F\n+ 1 BgMethods.kt\ncom/leadaxe/lxbox/vpn/BgMethods\n*L\n227#1:577\n227#1:578,3\n271#1:581,10\n271#1:591\n271#1:593\n271#1:594\n271#1:592\n*E\n"})
public final class BgMethods {
   @NotNull
   public static final BgMethods INSTANCE = new BgMethods();
   @NotNull
   private static final String TAG = "BgMethods";
   private static final long QUIT_STOP_BUDGET_MS = 3000L;
   @NotNull
   private static final String LEGACY_TAILDROP_PREFS = "lxbox_taildrop";
   @NotNull
   private static final String LEGACY_NOTIFICATION_BUTTONS_PREFS = "lxbox_notification_buttons";
   @NotNull
   private static final Set<String> PPROF_PROFILES;
   @NotNull
   private static final CompletableJob windowJobs = SupervisorKt.SupervisorJob(null);
   @NotNull
   private static final CoroutineScope windowScope = CoroutineScopeKt.CoroutineScope(windowJobs.plus((CoroutineContext)Dispatchers.getDefault()));
   @NotNull
   private static final String NO_CLIENT = "no command client";

   private BgMethods() {
   }

   @Nullable
   public final Object handle(@NotNull final Context ctx, @NotNull String method, @Nullable Map<?, ?> raw) {
      Intrinsics.checkNotNullParameter(ctx, "ctx");
      Intrinsics.checkNotNullParameter(method, "method");
      final BgArgs a = new BgArgs(raw);
      Object cc = BgCcMethods.INSTANCE.handle(ctx, method, a);
      if (cc != BgCcMethods.INSTANCE.getNOT_HANDLED()) {
         return cc;
      } else {
         Object var10000;
         switch (method.hashCode()) {
            case -2092487236:
               if (!method.equals("deleteLegacyPrefs")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BgMethods var41 = this;

               Object $this$handle_u24lambda_u242_3;
               try {
                  $this$handle_u24lambda_u242_3 = var41;
                  int $i$a$_runCatching_BgMethods$handle$3_3_199_0 = 0;
                  ctx.deleteSharedPreferences("lxbox_taildrop");
                  ctx.deleteSharedPreferences("lxbox_notification_buttons");
                  $this$handle_u24lambda_u242_3 = (BgMethods)KotlinResult.ok(true);
               } catch (Throwable var27) {
                  $this$handle_u24lambda_u242_3 = (BgMethods)KotlinResult.ok(ResultKt.createFailure(var27));
               }

               Boolean var53 = false;
               var10000 = (BgError)(KotlinResult.isFailure($this$handle_u24lambda_u242_3) ? var53 : $this$handle_u24lambda_u242_3);
               break;
            case -2023879581:
               if (!method.equals("ccStartOpenConnectCallback")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               OpenConnectControl ccx = this.openConnect();
               var10000 = ccx == null
                  ? "no command client"
                  : ccx.startOpenConnectCallback(
                     BgArgs.str$default(a, "tag", null, 2, null),
                     BgArgs.str$default(a, "challenge_id", null, 2, null),
                     a.intValue("port", 8020),
                     a.strings("prefixes")
                  );
               break;
            case -1991412963:
               if (!method.equals("ccCancelOpenConnectChallenge")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               OpenConnectControl ccx = this.openConnect();
               var10000 = ccx == null
                  ? "no command client"
                  : ccx.cancelOpenConnectChallenge(BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "challenge_id", null, 2, null));
               break;
            case -1940113060:
               if (!method.equals("taildropSave")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = this.taildropSave(ctx, BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "name", null, 2, null), a.get("target"));
               break;
            case -1896347160:
               if (!method.equals("setAutomationEnabled")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               LxBoxIntentReceiver.Companion.setEnabled(ctx, a.bool("enabled", false));
               var10000 = true;
               break;
            case -1884344942:
               if (!method.equals("stopVPN")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = this.stopVpn(ctx);
               break;
            case -1880925233:
               if (!method.equals("setAllowBypass")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setAllowBypass(ctx, a.bool("enabled", false));
               var10000 = true;
               break;
            case -1864623176:
               if (!method.equals("quitPrepare")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setVpnDesired(ctx, false);
               VpnWatchdog.INSTANCE.disarm(ctx);
               var10000 = true;
               break;
            case -1776003832:
               if (!method.equals("assistantCheckExit")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = (BgError)this.assistant(
                  (Function1<? super Continuation<Object>, ? extends Object>)(new LxSuspendLambda1(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000 = AssistantCore.INSTANCE;
                              Context var10001 = ctx;
                              String var10002 = BgArgs.str$default(a, "direction", null, 2, null);
                              Continuation var10003 = (Continuation)this;
                              this.label = 1;
                              var10000 = (AssistantCore)var10000.checkExit(var10001, var10002, var10003);
                              if (var10000 == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000 = (AssistantCore)$result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return var10000;
                     }

                     public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(Continuation<Object> p1) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  })
               );
               break;
            case -1749321655:
               if (!method.equals("stopVpnNative")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BoxVpnService.Companion.stop(ctx);
               var10000 = true;
               break;
            case -1515658676:
               if (!method.equals("tunnelSnapshot")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BgEvents.INSTANCE.wireToMap(TunnelState.INSTANCE.wire());
               break;
            case -1492011024:
               if (!method.equals("isForeignVpnActive")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = this.isForeignVpnActive();
               break;
            case -1411228779:
               if (!method.equals("setNotificationSend")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setNotificationSend(ctx, a.bool("enabled", true));
               BoxVpnService.Companion.updateNotification(ctx);
               var10000 = true;
               break;
            case -1411214321:
               if (!method.equals("setNotificationStop")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setNotificationStop(ctx, a.bool("enabled", true));
               BoxVpnService.Companion.updateNotification(ctx);
               var10000 = true;
               break;
            case -1411198662:
               if (!method.equals("setNotificationText")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               String text = BgArgs.str$default(a, "text", null, 2, null);
               boolean changed = !Intrinsics.areEqual(text, ConfigManager.INSTANCE.getNotificationText());
               ConfigManager.INSTANCE.setNotificationText(text);
               if (changed) {
                  BoxVpnService.Companion.updateNotification(ctx);
               }

               var10000 = true;
               break;
            case -1378145241:
               if (!method.equals("forceStopVPN")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BoxVpnService.Companion.forceStop(ctx);
               var10000 = true;
               break;
            case -1349178677:
               if (!method.equals("startVpnHeadless")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               boolean needConsent = BootReceiver.Companion.hasTun(ctx) && VpnService.prepare(ctx) != null;
               if (needConsent) {
                  Pair[] var48 = new Pair[]{TuplesKt.to("started", false), TuplesKt.to("needs_consent", true)};
                  var10000 = MapsKt.mapOf(var48);
               } else {
                  BoxVpnService.Companion.start(ctx);
                  Pair[] var49 = new Pair[]{TuplesKt.to("started", true), TuplesKt.to("needs_consent", false)};
                  var10000 = MapsKt.mapOf(var49);
               }
               break;
            case -1212208602:
               if (!method.equals("uiDetached")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               UiPresence.INSTANCE.detached(ctx);
               var10000 = true;
               break;
            case -1195008025:
               if (!method.equals("pathMtuProbe")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = PathMtuProbe.INSTANCE
                  .probeCall(BgArgs.str$default(a, "ip", null, 2, null), a.intValue("size", 0), a.intValue("timeoutMs", 1000), a.intValue("seq", 0));
               break;
            case -1134003842:
               if (!method.equals("getCoreLogsVerbose")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isCoreLogsVerbose(ctx);
               break;
            case -1105371727:
               if (!method.equals("setAutoStart")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setEnabled(ctx, a.bool("enabled", false));
               var10000 = true;
               break;
            case -1011068552:
               if (!method.equals("setMemoryLimit")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setMemoryLimit(ctx, a.str("value", "auto"));
               BoxApplication.Companion.reloadMemoryLimit(ctx);
               var10000 = null;
               break;
            case -1002086491:
               if (!method.equals("setAppFunctionsEnabled")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               AppFunctionsGate.INSTANCE.setEnabled(ctx, a.bool("enabled", false));
               var10000 = true;
               break;
            case -813522974:
               if (!method.equals("taildropBuildServiceFile")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               List var84 = a.get("commands");
               if (var84 == null) {
                  var84 = CollectionsKt.emptyList();
               }

               List commands = var84;
               TaildropServiceFiles.Spec spec = TaildropServiceFiles.INSTANCE.spec(ctx);
               if (spec == null) {
                  var10000 = MapsKt.mapOf(TuplesKt.to("error", "no_registry"));
               } else {
                  TaildropServiceFiles.Built b = TaildropServiceFiles.INSTANCE
                     .build$app_debug(spec, new JSONArray(commands), System.currentTimeMillis(), new SecureRandom());
                  if (b instanceof TaildropServiceFiles.Built.Ok) {
                     Pair[] var61 = new Pair[]{
                        TuplesKt.to("name", ((TaildropServiceFiles.Built.Ok)b).getName()), TuplesKt.to("bytes", ((TaildropServiceFiles.Built.Ok)b).getBytes())
                     };
                     var10000 = MapsKt.mapOf(var61);
                  } else if (b instanceof TaildropServiceFiles.Built.TooLarge) {
                     Pair[] var62 = new Pair[]{
                        TuplesKt.to("error", "too_large"),
                        TuplesKt.to("size", ((TaildropServiceFiles.Built.TooLarge)b).getSize()),
                        TuplesKt.to("max_bytes", ((TaildropServiceFiles.Built.TooLarge)b).getMaxBytes())
                     };
                     var10000 = MapsKt.mapOf(var62);
                  } else {
                     if (!Intrinsics.areEqual(b, TaildropServiceFiles.Built.Unsupported.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                     }

                     var10000 = MapsKt.mapOf(TuplesKt.to("error", "unsupported_format"));
                  }
               }
               break;
            case -797370389:
               if (!method.equals("setNotificationTitle")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               String var83 = a.get("title");
               if (var83 == null) {
                  var83 = ctx.getString(string.app_name);
                  Intrinsics.checkNotNullExpressionValue(var83, "getString(...)");
               }

               String title = var83;
               boolean changed = !Intrinsics.areEqual(title, ConfigManager.INSTANCE.getNotificationTitle());
               ConfigManager.INSTANCE.setNotificationTitle(title);
               if (changed) {
                  BoxVpnService.Companion.updateNotification(ctx);
               }

               var10000 = true;
               break;
            case -677135506:
               if (!method.equals("getNotificationRestart")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isNotificationRestart(ctx);
               break;
            case -533039170:
               if (!method.equals("getCurrentSessionAllowBypass")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = TunnelState.INSTANCE.getSessionAllowBypass();
               break;
            case -494027753:
               if (!method.equals("uiCallAck")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               UiCalls.INSTANCE.onAck(a.longValue("id", 0L));
               var10000 = true;
               break;
            case -335718984:
               if (!method.equals("assistantSelectExit")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = (BgError)this.assistant(
                  (Function1<? super Continuation<Object>, ? extends Object>)(new LxSuspendLambda1(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000x;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000x = AssistantCore.INSTANCE;
                              Context var10001 = ctx;
                              String var10002 = BgArgs.str$default(a, "direction", null, 2, null);
                              String var10003 = BgArgs.str$default(a, "exit", null, 2, null);
                              Continuation var10004 = (Continuation)this;
                              this.label = 1;
                              var10000x = (AssistantCore)var10000x.selectExit(var10001, var10002, var10003, var10004);
                              if (var10000x == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000x = (AssistantCore)$result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return var10000x;
                     }

                     public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(Continuation<Object> p1) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  })
               );
               break;
            case -323708786:
               if (!method.equals("taildropSendUris")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               Iterable $this$map_4 = a.strings("uris");
               int $i$f$map_4_227 = 0;
               var destination_5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map_4, 10));
               int $i$f$mapTo_5_577 = 0;

               for (Object item_5 : $this$map_4) {
                  String var68 = (String)item_5;
                  int $i$a$_map_BgMethods$handle$uris$1_6_579_0 = 0;
                  destination_5.add(Uri.parse(var68));
               }

               List uris = (List)destination_5;
               List items = Taildrop.INSTANCE.openUris(ctx, uris);
               if (items.isEmpty()) {
                  Pair[] var55 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", "cant_read")};
                  var10000 = MapsKt.mapOf(var55);
               } else if (Taildrop.send$default(
                  Taildrop.INSTANCE,
                  ctx,
                  BgArgs.str$default(a, "tag", null, 2, null),
                  BgArgs.str$default(a, "peer_id", null, 2, null),
                  BgArgs.str$default(a, "peer_name", null, 2, null),
                  items,
                  false,
                  null,
                  96,
                  null
               )) {
                  Pair[] var56 = new Pair[]{TuplesKt.to("status", "started"), TuplesKt.to("count", items.size())};
                  var10000 = MapsKt.mapOf(var56);
               } else {
                  Pair[] var57 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", "vpn_off")};
                  var10000 = MapsKt.mapOf(var57);
               }
               break;
            case -304732884:
               if (!method.equals("getTunnelUptimeMs")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               long started = TunnelState.INSTANCE.getStartedElapsedMs();
               var10000 = started > 0L ? SystemClock.elapsedRealtime() - started : 0L;
               break;
            case -239523741:
               if (!method.equals("pathMtuResolve")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = PathMtuProbe.INSTANCE.resolve(StringsKt.trim(BgArgs.str$default(a, "host", null, 2, null)).toString());
               break;
            case -213970190:
               if (!method.equals("setCoreLogsVerbose")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               boolean enabled = a.bool("enabled", false);
               BootReceiver.Companion.setCoreLogsVerbose(ctx, enabled);
               BoxService.Companion.setCoreLogsVerbose(enabled);
               var10000 = true;
               break;
            case -195704631:
               if (!method.equals("assistantFindApps")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = (BgError)this.assistant(
                  (Function1<? super Continuation<Object>, ? extends Object>)(new LxSuspendLambda1(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000 = AssistantCore.INSTANCE;
                              Context var10001 = ctx;
                              String var10002 = BgArgs.str$default(a, "query", null, 2, null);
                              Continuation var10003 = (Continuation)this;
                              this.label = 1;
                              var10000 = (AssistantCore)var10000.findApps(var10001, var10002, var10003);
                              if (var10000 == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000 = (AssistantCore)$result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return var10000;
                     }

                     public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(Continuation<Object> p1) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  })
               );
               break;
            case -195584942:
               if (!method.equals("setAutomationActiveState")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               Editor edit = AutomationCache.INSTANCE.prefs(ctx).edit().putString("active_node", a.get("node")).putString("active_group", a.get("group"));
               List var79 = a.get("nodes");
               if (var79 != null) {
                  List it_1 = var79;
                  int $i$a$_let_BgMethods$handle$1_1_190_0 = 0;
                  edit.putString("all_nodes", new JSONArray(it_1).toString());
               } else {
                  var10000 = null;
               }

               List var81 = a.get("groups");
               if (var81 != null) {
                  List it_2 = var81;
                  int $i$a$_let_BgMethods$handle$2_2_193_0 = 0;
                  edit.putString("all_groups", new JSONArray(it_2).toString());
               } else {
                  var10000 = null;
               }

               edit.apply();
               var10000 = true;
               break;
            case -109189029:
               if (!method.equals("getAllowBypass")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isAllowBypass(ctx);
               break;
            case 5878885:
               if (!method.equals("configSaved")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               ConfigManager.INSTANCE.invalidate();
               var10000 = true;
               break;
            case 132499081:
               if (!method.equals("getNotificationSend")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isNotificationSend(ctx);
               break;
            case 132513539:
               if (!method.equals("getNotificationStop")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isNotificationStop(ctx);
               break;
            case 195096819:
               if (!method.equals("setBackgroundMode")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setBackgroundMode(ctx, a.str("mode", "never"));
               var10000 = null;
               break;
            case 196266419:
               if (!method.equals("retryShortcutRelabel")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               QuickShortcuts.INSTANCE.retryPendingRelabel(ctx);
               var10000 = true;
               break;
            case 256954389:
               if (!method.equals("setHasTun")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setHasTun(ctx, a.bool("enabled", true));
               var10000 = true;
               break;
            case 304685001:
               if (!method.equals("taildropServiceStats")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = TaildropServiceFiles.INSTANCE.stats();
               break;
            case 375437467:
               if (!method.equals("reloadVPN")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BoxVpnService.Companion.reload(ctx);
               var10000 = true;
               break;
            case 471571465:
               if (!method.equals("getHasTun")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.hasTun(ctx);
               break;
            case 506593445:
               if (!method.equals("pathMtuNetwork")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = PathMtuProbe.INSTANCE.network();
               break;
            case 544802924:
               if (!method.equals("ccSubmitOpenConnectForm")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = (List)a.get("values");
               if (var10000 == null) {
                  var10000 = CollectionsKt.emptyList();
               }

               Iterable $this$mapNotNull_7 = (Iterable)var10000;
               int $i$f$mapNotNull_7_271 = 0;
               var destination_8 = new ArrayList();
               int $i$f$mapNotNullTo_8_581 = 0;
               int $i$f$forEach_9_590 = 0;

               for (Object element_9 : $this$mapNotNull_7) {
                  int $i$a$_forEach_CollectionsKt___CollectionsKt$mapNotNullTo$1_10_591_8 = 0;
                  int $i$a$_mapNotNull_BgMethods$handle$values$1_12_590_0 = 0;
                  var10000 = element_9 instanceof Map ? (Map)element_9 : null;
                  if ((element_9 instanceof Map ? (Map)element_9 : null) == null) {
                     var10000 = null;
                  } else {
                     Map m_12 = (Map)var10000;
                     Object var22 = m_12.get("key");
                     var10000 = var22 instanceof String ? (String)var22 : null;
                     if ((var22 instanceof String ? (String)var22 : null) == null) {
                        var10000 = null;
                     } else {
                        String k_12 = (String)var10000;
                        var22 = m_12.get("value");
                        String var10001 = var22 instanceof String ? (String)var22 : null;
                        if ((var22 instanceof String ? (String)var22 : null) == null) {
                           var10001 = "";
                        }

                        var10000 = TuplesKt.to(k_12, var10001);
                     }
                  }

                  if (var10000 != null) {
                     Object it_10 = var10000;
                     int $i$a$_let_CollectionsKt___CollectionsKt$mapNotNullTo$1$1_11_592_10 = 0;
                     destination_8.add(it_10);
                  }
               }

               List values = (List)destination_8;
               OpenConnectControl ccx = this.openConnect();
               var10000 = ccx == null
                  ? "no command client"
                  : ccx.submitOpenConnectForm(BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "challenge_id", null, 2, null), values);
               break;
            case 552112324:
               if (!method.equals("ccTaildropSendBytes")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = this.taildropSendBytes(ctx, a);
               break;
            case 597178746:
               if (!method.equals("setTaildropTags")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               boolean enabled = BootReceiver.Companion.setTaildropTags(ctx, a.strings("commands_off"), a.strings("autosave_off"));
               if (enabled && Taildrop.INSTANCE.autoSaveSupported()) {
                  Taildrop.INSTANCE.sweepInboxesAsync(ctx);
               }

               var10000 = true;
               break;
            case 635992802:
               if (!method.equals("setNotificationRestart")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setNotificationRestart(ctx, a.bool("enabled", true));
               BoxVpnService.Companion.updateNotification(ctx);
               var10000 = true;
               break;
            case 658803026:
               if (!method.equals("quitApp")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = this.quitApp(ctx);
               break;
            case 676506913:
               if (!method.equals("getAutoRedirect")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isAutoRedirect(ctx);
               break;
            case 695554135:
               if (!method.equals("clearStaleNotification")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BoxVpnService.Companion.clearStaleNotification(ctx);
               var10000 = true;
               break;
            case 760667652:
               if (!method.equals("getMemoryLimit")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.getMemoryLimit(ctx);
               break;
            case 773066060:
               if (!method.equals("taildropDismissReceived")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               Taildrop.INSTANCE.dismissReceived(ctx, BgArgs.str$default(a, "tag", null, 2, null), BgArgs.str$default(a, "name", null, 2, null));
               var10000 = true;
               break;
            case 872842201:
               if (!method.equals("assistantListExits")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = (BgError)this.assistant(
                  (Function1<? super Continuation<Object>, ? extends Object>)(new LxSuspendLambda1(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000 = AssistantCore.INSTANCE;
                              Context var10001 = ctx;
                              String var10002 = BgArgs.str$default(a, "direction", null, 2, null);
                              String var10003 = a.get("query");
                              Continuation var10004 = (Continuation)this;
                              this.label = 1;
                              var10000 = (AssistantCore)var10000.listExits(var10001, var10002, var10003, var10004);
                              if (var10000 == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000 = (AssistantCore)$result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return var10000;
                     }

                     public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(Continuation<Object> p1) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  })
               );
               break;
            case 897682296:
               if (!method.equals("getKeepOnExit")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isKeepOnExit(ctx);
               break;
            case 921973846:
               if (!method.equals("setQuicKnob")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = this.setQuicKnob(ctx, a.get("knob"), a.bool("disabled", false));
               break;
            case 933344195:
               if (!method.equals("ccStopOpenConnectCallback")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               OpenConnectControl var73 = this.openConnect();
               if (var73 != null) {
                  OpenConnectControl.stopOpenConnectCallback$default(var73, false, 1, null);
               } else {
                  var10000 = null;
               }

               var10000 = true;
               break;
            case 963978292:
               if (!method.equals("l10nString")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = L10n.INSTANCE.str(ctx, a.intValue("id", 0));
               break;
            case 1014171255:
               if (!method.equals("assistantOverview")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = (BgError)this.assistant(
                  (Function1<? super Continuation<Object>, ? extends Object>)(new LxSuspendLambda1(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000 = AssistantCore.INSTANCE;
                              Context var10001 = ctx;
                              String var10002 = BgArgs.str$default(a, "index", null, 2, null);
                              Continuation var10003 = (Continuation)this;
                              this.label = 1;
                              var10000 = (AssistantCore)var10000.overview(var10001, var10002, var10003);
                              if (var10000 == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000 = (AssistantCore)$result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return var10000;
                     }

                     public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(Continuation<Object> p1) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  })
               );
               break;
            case 1017281239:
               if (!method.equals("setAppLanguage")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               L10n.INSTANCE.applySetting(ctx, a.str("tag", "system"));
               var10000 = true;
               break;
            case 1135249639:
               if (!method.equals("getBackgroundMode")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.getBackgroundMode(ctx);
               break;
            case 1200261949:
               if (!method.equals("getCoreLogsEnabled")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isCoreLogsEnabled(ctx);
               break;
            case 1218404002:
               if (!method.equals("taildropClipState")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = TaildropClip.INSTANCE.state(ctx);
               break;
            case 1218843040:
               if (!method.equals("pprofProfile")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = this.pprofProfile(a.str("pathAndQuery", "goroutine?debug=2"));
               break;
            case 1249250783:
               if (!method.equals("resetNetwork")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BoxVpnService.Companion.resetNetwork(ctx);
               var10000 = true;
               break;
            case 1468461806:
               if (!method.equals("getAppLanguageState")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = L10n.INSTANCE.appLanguageState(ctx);
               break;
            case 1508656924:
               if (!method.equals("ccGetOpenConnectStatus")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               OpenConnectControl var72 = this.openConnect();
               var10000 = var72 != null ? var72.openConnectSnapshot() : null;
               break;
            case 1587259437:
               if (!method.equals("setAutoRedirect")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setAutoRedirect(ctx, a.bool("enabled", false));
               var10000 = true;
               break;
            case 1639746982:
               if (!method.equals("assistantAppRoute")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = (BgError)this.assistant(
                  (Function1<? super Continuation<Object>, ? extends Object>)(new LxSuspendLambda1(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000 = AssistantCore.INSTANCE;
                              Context var10001 = ctx;
                              String var10002 = BgArgs.str$default(a, "index", null, 2, null);
                              String var10003 = BgArgs.str$default(a, "app", null, 2, null);
                              Continuation var10004 = (Continuation)this;
                              this.label = 1;
                              var10000 = (AssistantCore)var10000.appRoute(var10001, var10002, var10003, var10004);
                              if (var10000 == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000 = (AssistantCore)$result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return var10000;
                     }

                     public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(Continuation<Object> p1) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  })
               );
               break;
            case 1640602941:
               if (!method.equals("getAutoStart")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = BootReceiver.Companion.isEnabled(ctx);
               break;
            case 1671813508:
               if (!method.equals("setKeepOnExit")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BootReceiver.Companion.setKeepOnExit(ctx, a.bool("enabled", false));
               var10000 = true;
               break;
            case 1687020869:
               if (!method.equals("getMemoryInfo")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               Map ccx;
               try {
                  ccx = this.collectProcessMemoryInfo(ctx);
               } catch (Throwable var28) {
                  Log.e("BgMethods", "getMemoryInfo failed", var28);
                  String var10003 = var28.getMessage();
                  if (var10003 == null) {
                     var10003 = var28.getClass().getSimpleName();
                  }

                  var10000 = new BgError("MEMINFO_FAILED", var10003);
                  throw var10000;
               }

               var10000 = ccx;
               break;
            case 1699506467:
               if (!method.equals("startVpnService")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               BoxVpnService.Companion.start(ctx);
               var10000 = true;
               break;
            case 1996466936:
               if (!method.equals("uiCallReply")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               UiCalls.INSTANCE.onReply(a.longValue("id", 0L), BgArgs.str$default(a, "kind", null, 2, null), a.get("value"), a.get("code"), a.get("message"));
               var10000 = true;
               break;
            case 2020934725:
               if (!method.equals("assistantCheckUrl")) {
                  throw new BgError("BG_UNKNOWN_METHOD", method);
               }

               var10000 = (BgError)this.assistant(
                  (Function1<? super Continuation<Object>, ? extends Object>)(new LxSuspendLambda1(null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000 = AssistantCore.INSTANCE;
                              Context var10001 = ctx;
                              String var10002 = BgArgs.str$default(a, "url", null, 2, null);
                              String var10003 = a.get("app");
                              Continuation var10004 = (Continuation)this;
                              this.label = 1;
                              var10000 = (AssistantCore)var10000.checkUrl(var10001, var10002, var10003, var10004);
                              if (var10000 == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              var10000 = (AssistantCore)$result;
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return var10000;
                     }

                     public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation<Unit>)(Continuation<?>)this;
                     }

                     public final Object invoke(Continuation<Object> p1) {
                        return this.invokeSuspend(Unit.INSTANCE);
                     }
                  })
               );
               break;
            case 2120295601:
               if (method.equals("setCoreLogsEnabled")) {
                  BootReceiver.Companion.setCoreLogsEnabled(ctx, a.bool("enabled", false));
                  var10000 = true;
                  break;
               }

               throw new BgError("BG_UNKNOWN_METHOD", method);
            default:
               throw new BgError("BG_UNKNOWN_METHOD", method);
         }

         return var10000;
      }
   }

   public final void cancelWindowJobs() {
      for (Job job : SequencesKt.toList(windowJobs.getChildren())) {
         DefaultImpls.cancel(job, null);
      }
   }

   private final Object assistant(final Function1<? super Continuation<Object>, ? extends Object> op) {
      Object var2;
      try {
         var2 = BuildersKt.runBlocking(
            null,
            (Function2)(
               new LxSuspendLambda2(null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2x = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     Object var10000;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           var10000 = BuildersKt.async$default(
                              BgMethods.windowScope, null, null, (Function2)(new LxSuspendLambda2(null) {
                                 int label;

                                 public final Object invokeSuspend(Object $result) {
                                    Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    Object var10000;
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure($result);
                                          var10000 = op;
                                          this.label = 1;
                                          var10000 = (Function1)var10000.invoke(this);
                                          if (var10000 == var2) {
                                             return var2;
                                          }
                                          break;
                                       case 1:
                                          ResultKt.throwOnFailure($result);
                                          var10000 = (Function1)$result;
                                          break;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    return var10000;
                                 }

                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation<Unit>)(Continuation<?>)this;
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<Object> p2) {
                                    return this.invokeSuspend(Unit.INSTANCE);
                                 }
                              }), 3, null
                           );
                           Continuation var10001 = (Continuation)this;
                           this.label = 1;
                           var10000 = (Deferred)var10000.await(var10001);
                           if (var10000 == var2x) {
                              return var2x;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure($result);
                           var10000 = (Deferred)$result;
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return var10000;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (Continuation<Unit>)(Continuation<?>)this;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<Object> p2) {
                     return this.invokeSuspend(Unit.INSTANCE);
                  }
               }
            ));
      } catch (AssistantError var5) {
         Pair[] var8 = new Pair[]{TuplesKt.to("code", var5.getCode()), null};
         String var10004 = var5.getMessage();
         if (var10004 == null) {
            var10004 = "";
         }

         var8[1] = TuplesKt.to("message", var10004);
         var2 = MapsKt.mapOf(TuplesKt.to("error", MapsKt.mapOf(var8)));
      } catch (CancellationException var6) {
         throw new BgError("BG_CALL_FAILED", "cancelled: the window is gone");
      } catch (Throwable var7) {
         Log.w("BgMethods", "assistant call failed: " + var7.getClass().getSimpleName());
         Pair[] var4 = new Pair[]{TuplesKt.to("code", "core_error"), TuplesKt.to("message", "Internal error.")};
         var2 = MapsKt.mapOf(TuplesKt.to("error", MapsKt.mapOf(var4)));
      }

      return var2;
   }

   private final OpenConnectControl openConnect() {
      return CoreSession.INSTANCE.getClient();
   }

   private final boolean stopVpn(final Context ctx) {
      boolean done;
      try {
         Unit donex = (Unit)BuildersKt.runBlocking(null, (Function2)(new LxSuspendLambda2(null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Function2 var10001 = (Function2)(new LxSuspendLambda2(null) {
                        int label;

                        public final Object invokeSuspend(Object $result) {
                           Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 Deferred var10000 = BoxVpnService.Companion.stopAwait(ctx);
                                 Continuation var10001 = (Continuation)this;
                                 this.label = 1;
                                 if (var10000.await(var10001) == var2) {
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
                     });
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     var10000 = TimeoutKt.withTimeoutOrNull(9000L, var10001, var10002);
                     if (var10000 == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return var10000;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation<Unit>)(Continuation<?>)this;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return this.invokeSuspend(Unit.INSTANCE);
            }
         }));
         if (donex == null) {
            Log.w("BgMethods", "[vpn] stopVPN: 9000ms timeout — native did not report Stopped");
         }

         done = donex != null;
      } catch (Exception var4) {
         Log.e("BgMethods", "[vpn] stopVPN: exception " + var4);
         done = false;
      }

      return done;
   }

   private final boolean quitApp(final Context ctx) {
      BootReceiver.Companion.setVpnDesired(ctx, false);
      VpnWatchdog.INSTANCE.disarm(ctx);
      BgMethods var3 = this;

      Object $this$quitApp_u24lambda_u240_1;
      try {
         $this$quitApp_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_BgMethods$quitApp$stopped$1_1_399_0 = 0;
         $this$quitApp_u24lambda_u240_1 = (BgMethods)KotlinResult.ok(
            (Unit)BuildersKt.runBlocking(null, (Function2)(new LxSuspendLambda2(null) {
               int label;

               public final Object invokeSuspend(Object $result) {
                  Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        Function2 var10001 = (Function2)(new LxSuspendLambda2(null) {
                           int label;

                           public final Object invokeSuspend(Object $result) {
                              Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    Deferred var10000 = BoxVpnService.Companion.stopAwait(ctx);
                                    Continuation var10001 = (Continuation)this;
                                    this.label = 1;
                                    if (var10000.await(var10001) == var2) {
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
                        });
                        Continuation var10002 = (Continuation)this;
                        this.label = 1;
                        var10000 = TimeoutKt.withTimeoutOrNull(3000L, var10001, var10002);
                        if (var10000 == var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = $result;
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  return var10000;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation<Unit>)(Continuation<?>)this;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return this.invokeSuspend(Unit.INSTANCE);
               }
            }))
         );
      } catch (Throwable var6) {
         $this$quitApp_u24lambda_u240_1 = (BgMethods)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Unit stopped = (Unit)(KotlinResult.isFailure($this$quitApp_u24lambda_u240_1) ? null : $this$quitApp_u24lambda_u240_1);
      if (stopped == null) {
         Log.w("BgMethods", "[vpn §639] quitApp: Stopped not reported in 3000ms");
      }

      ServiceNotification.Companion.cancelServiceNotification();
      BgLifecycle.INSTANCE.quit(ctx);
      return stopped != null;
   }

   private final boolean isForeignVpnActive() {
      if (TunnelState.INSTANCE.getStatus() != VpnStatus.Stopped) {
         return false;
      } else {
         ConnectivityManager cm = BoxApplication.Companion.getConnectivity();

         boolean n;
         try {
            Network var10000 = cm.getActiveNetwork();
            if (var10000 == null) {
               return false;
            }

            Network nx = var10000;
            NetworkCapabilities var6 = cm.getNetworkCapabilities(nx);
            if (var6 == null) {
               return false;
            }

            NetworkCapabilities caps = var6;
            if (!caps.hasTransport(4)) {
               return false;
            }

            if (VERSION.SDK_INT >= 30 && caps.getOwnerUid() == Process.myUid()) {
               Log.d("BgMethods", "[vpn §361] skipping our own orphaned VPN network (uid=" + caps.getOwnerUid() + ")");
               return false;
            }

            n = true;
         } catch (Throwable var4) {
            Log.w("BgMethods", "isForeignVpnActive: " + var4);
            n = false;
         }

         return n;
      }
   }

   private final boolean setQuicKnob(Context ctx, String knob, boolean disabled) {
      if (!Intrinsics.areEqual(knob, "gso") && !Intrinsics.areEqual(knob, "ecn")) {
         return false;
      } else {
         NativeCache.INSTANCE.setQuicKnobDisabled(ctx, knob, disabled);
         if (!BoxApplication.Companion.getLibboxLoaded()) {
            return true;
         } else {
            boolean var4;
            try {
               BoxApplication.Companion.applyQuicKnob(knob, disabled);
               var4 = true;
            } catch (Throwable var6) {
               Log.e("BgMethods", "setQuicKnob(" + knob + ") failed", var6);
               var4 = false;
            }

            return var4;
         }
      }
   }

   private final byte[] pprofProfile(String pathAndQuery) {
      String name = StringsKt.substringBefore(pathAndQuery, '?', null);

      try {
         if (!PPROF_PROFILES.contains(name)) {
            throw new IllegalArgumentException("unknown pprof profile: " + name);
         } else {
            int var10;
            label37:
            if (Intrinsics.areEqual(name, "profile")) {
               MatchResult t = Regex.find(new Regex("seconds=(\\d+)"), pathAndQuery, 0);
               if (t != null) {
                  List var5 = t.getGroupValues();
                  if (var5 != null) {
                     String var6 = (String)var5.get(1);
                     if (var6 != null) {
                        Integer var7 = StringsKt.toIntOrNull(var6);
                        if (var7 != null) {
                           var10 = RangesKt.coerceIn(var7, 1, 60);
                           break label37;
                        }
                     }
                  }
               }

               var10 = 10;
            } else {
               var10 = 0;
            }

            int secs = var10;
            int readTimeout = Intrinsics.areEqual(name, "profile") ? secs * 1000 + 5000 : 5000;
            BoxApplication.Companion.ensureLibbox();
            return PProfClient.INSTANCE.fetch(pathAndQuery, readTimeout);
         }
      } catch (Throwable var8) {
         Log.e("BgMethods", "pprofProfile(" + pathAndQuery + ") failed", var8);
         BgError var10000;
         String var10003 = var8.getMessage();
         if (var10003 == null) {
            var10003 = var8.getClass().getSimpleName();
         }

         var10000 = new BgError("PPROF_FAILED", var10003);
         throw var10000;
      }
   }

   private final Map<String, Object> taildropSave(Context ctx, String tag, String name, String target) {
      Uri var10000;
      if (target != null) {
         int $i$a$_let_BgMethods$taildropSave$uri$1_1_484_0 = 0;
         var10000 = Uri.parse(target);
      } else {
         var10000 = null;
      }

      Uri uri = var10000;
      BgMethods err = this;

      Object $this$taildropSave_u24lambda_u241_2;
      try {
         $this$taildropSave_u24lambda_u241_2 = err;
         int $i$a$_runCatching_BgMethods$taildropSave$1_2_485_0 = 0;
         $this$taildropSave_u24lambda_u241_2 = (BgMethods)KotlinResult.ok(
            uri == null ? Taildrop.INSTANCE.saveToDownloads(ctx, tag, name) : TuplesKt.to(Taildrop.INSTANCE.save(ctx, tag, name, uri), null)
         );
      } catch (Throwable var10) {
         $this$taildropSave_u24lambda_u241_2 = (BgMethods)KotlinResult.ok(ResultKt.createFailure(var10));
      }

      Throwable var19 = KotlinResult.exceptionOrNull($this$taildropSave_u24lambda_u241_2);
      if (var19 == null) {
         var10000 = (Uri)$this$taildropSave_u24lambda_u241_2;
      } else {
         $this$taildropSave_u24lambda_u241_2 = var19;
         int $i$a$_getOrElse_BgMethods$taildropSave$2_3_488_0 = 0;
         String var21 = ((Throwable)$this$taildropSave_u24lambda_u241_2).getMessage();
         if (var21 == null) {
            var21 = "failed";
         }

         var10000 = TuplesKt.to(var21, null);
      }

      Pair var6 = (Pair)var10000;
      String errx = (String)var6.component1();
      String savedName = (String)var6.component2();
      if (errx == null) {
         Taildrop.INSTANCE.dismissReceived(ctx, tag, name);
      }

      Map var22;
      if (errx == null) {
         Pair[] var17 = new Pair[]{TuplesKt.to("status", "saved"), TuplesKt.to("where", uri == null ? "downloads" : "document"), null};
         String var10003 = savedName;
         if (savedName == null) {
            var10003 = "";
         }

         var17[2] = TuplesKt.to("name", var10003);
         var22 = MapsKt.mapOf(var17);
      } else {
         Pair[] var18 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", errx)};
         var22 = MapsKt.mapOf(var18);
      }

      return var22;
   }

   private final Map<String, Object> taildropSendBytes(Context ctx, BgArgs a) {
      String tag = BgArgs.str$default(a, "tag", null, 2, null);
      String peerId = BgArgs.str$default(a, "peer_id", null, 2, null);
      String peerName = BgArgs.str$default(a, "peer_name", null, 2, null);
      String text = a.get("text");
      String name = BgArgs.str$default(a, "name", null, 2, null);
      long waitMs = a.longValue("wait_ms", 60000L);
      byte[] bytes = a.get("bytes");
      Taildrop.Item item = text != null
         ? Taildrop.noteItem$default(Taildrop.INSTANCE, text, null, 2, null)
         : (bytes != null && name.length() > 0 ? new Taildrop.Item(name, bytes.length, new ByteArrayInputStream(bytes)) : null);
      if (item != null && tag.length() != 0 && peerId.length() != 0) {
         CountDownLatch latch = new CountDownLatch(1);
         AtomicReference outcome = new AtomicReference(null);
         boolean started = Taildrop.send$default(
            Taildrop.INSTANCE, ctx, tag, peerId, peerName, CollectionsKt.listOf(item), false, (p0, p1, p2, p3) -> BgMethods.taildropSendBytes$lambda$0(p0, p1, p2, p3), 32, null
         );
         Map var10000;
         if (!started) {
            Pair[] var15 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", "vpn_off"), TuplesKt.to("name", item.getName())};
            var10000 = MapsKt.mapOf(var15);
         } else if (!latch.await(waitMs, TimeUnit.MILLISECONDS)) {
            Pair[] var20 = new Pair[]{TuplesKt.to("status", "in_progress"), TuplesKt.to("name", item.getName())};
            var10000 = MapsKt.mapOf(var20);
         } else {
            Pair var21 = (Pair)outcome.get();
            String status = (String)var21.component1();
            String err = (String)var21.component2();
            Pair[] var18 = new Pair[]{TuplesKt.to("status", status), null, null};
            String var10003 = err;
            if (err == null) {
               var10003 = "";
            }

            var18[1] = TuplesKt.to("error", var10003);
            var18[2] = TuplesKt.to("name", item.getName());
            var10000 = MapsKt.mapOf(var18);
         }

         return var10000;
      } else {
         Pair[] latch = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", "bad arguments")};
         return MapsKt.mapOf(latch);
      }
   }

   private final Map<String, Object> collectProcessMemoryInfo(Context context) {
      MemoryInfo fromAm = (MemoryInfo)context.getSystemService("activity");
      ActivityManager am = (ActivityManager)fromAm instanceof ActivityManager ? (ActivityManager)fromAm : null;
      BgMethods mi = this;

      Object $this$collectProcessMemoryInfo_u24lambda_u240_1;
      try {
         MemoryInfo var10000;
         label37: {
            $this$collectProcessMemoryInfo_u24lambda_u240_1 = mi;
            int $i$a$_runCatching_BgMethods$collectProcessMemoryInfo$fromAm$1_1_542_0 = 0;
            if (am != null) {
               int[] var7 = new int[]{Process.myPid()};
               MemoryInfo[] var8 = am.getProcessMemoryInfo(var7);
               if (var8 != null) {
                  var10000 = (MemoryInfo)ArraysKt.firstOrNull(var8);
                  break label37;
               }
            }

            var10000 = null;
         }

         $this$collectProcessMemoryInfo_u24lambda_u240_1 = (BgMethods)KotlinResult.ok(var10000);
      } catch (Throwable var9) {
         $this$collectProcessMemoryInfo_u24lambda_u240_1 = (BgMethods)KotlinResult.ok(ResultKt.createFailure(var9));
      }

      fromAm = (MemoryInfo)(KotlinResult.isFailure($this$collectProcessMemoryInfo_u24lambda_u240_1) ? null : $this$collectProcessMemoryInfo_u24lambda_u240_1);
      MemoryInfo var16;
      if (fromAm != null && fromAm.getTotalPss() > 0) {
         var16 = fromAm;
      } else {
         $this$collectProcessMemoryInfo_u24lambda_u240_1 = new MemoryInfo();
         int $i$a$_also_BgMethods$collectProcessMemoryInfo$mi$1_2_549_0 = 0;
         Debug.getMemoryInfo((MemoryInfo)$this$collectProcessMemoryInfo_u24lambda_u240_1);
         var16 = (MemoryInfo)$this$collectProcessMemoryInfo_u24lambda_u240_1;
      }

      MemoryInfo mix = var16;
      $this$collectProcessMemoryInfo_u24lambda_u240_1 = new Pair[]{
         TuplesKt.to("totalPss", collectProcessMemoryInfo$kb(mix, "summary.total-pss", mix.getTotalPss())),
         TuplesKt.to("totalSwap", collectProcessMemoryInfo$kb$default(mix, "summary.total-swap", 0, 4, null)),
         TuplesKt.to("javaHeap", collectProcessMemoryInfo$kb(mix, "summary.java-heap", mix.dalvikPss)),
         TuplesKt.to("nativeHeap", collectProcessMemoryInfo$kb(mix, "summary.native-heap", mix.nativePss)),
         TuplesKt.to("code", collectProcessMemoryInfo$kb$default(mix, "summary.code", 0, 4, null)),
         TuplesKt.to("stack", collectProcessMemoryInfo$kb$default(mix, "summary.stack", 0, 4, null)),
         TuplesKt.to("graphics", collectProcessMemoryInfo$kb$default(mix, "summary.graphics", 0, 4, null)),
         TuplesKt.to("privateOther", collectProcessMemoryInfo$kb(mix, "summary.private-other", mix.otherPss)),
         TuplesKt.to("system", collectProcessMemoryInfo$kb$default(mix, "summary.system", 0, 4, null)),
         TuplesKt.to("nativeHeapAllocated", Debug.getNativeHeapAllocatedSize()),
         TuplesKt.to("nativeHeapSize", Debug.getNativeHeapSize())
      };
      return MapsKt.hashMapOf($this$collectProcessMemoryInfo_u24lambda_u240_1);
   }

   private static final void taildropSendBytes$lambda$0(AtomicReference $outcome, CountDownLatch $latch, String status, String err) {
      Intrinsics.checkNotNullParameter(status, "status");
      $outcome.set(TuplesKt.to(status, err));
      $latch.countDown();
   }

   private static final long collectProcessMemoryInfo$kb(MemoryInfo mi, String statName, int fallbackKb) {
      long var8;
      label17: {
         String var10000 = mi.getMemoryStat(statName);
         if (var10000 != null) {
            Long var7 = StringsKt.toLongOrNull(var10000);
            if (var7 != null) {
               var8 = var7;
               break label17;
            }
         }

         var8 = 0L;
      }

      long parsed = var8;
      long value = parsed > 0L ? parsed : fallbackKb;
      return value * 1024L;
   }

   // $VF: synthetic method
   static long collectProcessMemoryInfo$kb$default(MemoryInfo var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = 0;
      }

      return collectProcessMemoryInfo$kb(var0, var1, var2);
   }

   static {
      String[] var0 = new String[]{"goroutine", "profile", "heap", "allocs", "block", "mutex", "threadcreate"};
      PPROF_PROFILES = SetsKt.setOf(var0);
   }
}
