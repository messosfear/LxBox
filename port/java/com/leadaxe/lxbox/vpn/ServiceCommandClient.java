package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.KotlinResult;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import io.flutter.plugin.common.EventChannel.EventSink;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.CommandClientOptions;
import io.nekohasekai.libbox.GetURLResult;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.OpenConnectAuthChallenge;
import io.nekohasekai.libbox.OpenConnectAuthForm;
import io.nekohasekai.libbox.OpenConnectAuthFormChoice;
import io.nekohasekai.libbox.OpenConnectAuthFormChoiceIterator;
import io.nekohasekai.libbox.OpenConnectAuthFormField;
import io.nekohasekai.libbox.OpenConnectAuthFormFieldIterator;
import io.nekohasekai.libbox.OpenConnectBrowserRequest;
import io.nekohasekai.libbox.OpenConnectBrowserResult;
import io.nekohasekai.libbox.OpenConnectEndpointStatus;
import io.nekohasekai.libbox.OpenConnectEndpointStatusIterator;
import io.nekohasekai.libbox.OpenConnectFormValues;
import io.nekohasekai.libbox.OpenConnectStatusHandler;
import io.nekohasekai.libbox.OpenConnectStatusSubscription;
import io.nekohasekai.libbox.OpenConnectStatusUpdate;
import io.nekohasekai.libbox.OpenConnectTunnelInfo;
import io.nekohasekai.libbox.OutboundGroupItem;
import io.nekohasekai.libbox.OutboundGroupItemIterator;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.TailscaleEndpointStatus;
import io.nekohasekai.libbox.TailscaleEndpointStatusIterator;
import io.nekohasekai.libbox.TailscaleStatusHandler;
import io.nekohasekai.libbox.TailscaleStatusSubscription;
import io.nekohasekai.libbox.TailscaleStatusUpdate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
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
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nServiceCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceCommandClient.kt\ncom/leadaxe/lxbox/vpn/ServiceCommandClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,513:1\n1#2:514\n1807#3,3:515\n777#3:518\n873#3,2:519\n296#3,2:521\n*S KotlinDebug\n*F\n+ 1 ServiceCommandClient.kt\ncom/leadaxe/lxbox/vpn/ServiceCommandClient\n*L\n243#1:515,3\n492#1:518\n492#1:519,2\n496#1:521,2\n*E\n"})
public final class ServiceCommandClient implements OpenConnectControl {
   @NotNull
   private static final ServiceCommandClient.Companion Companion = new ServiceCommandClient.Companion(null);
   @NotNull
   private final ServiceCommandClient.Host host;
   @NotNull
   private final AtomicReference<CommandClient> unaryClient;
   @NotNull
   private final AtomicReference<CommandClient> openConnectClient;
   @NotNull
   private final AtomicReference<OpenConnectStatusSubscription> openConnectSub;
   @NotNull
   private final AtomicInteger openConnectGen;
   @NotNull
   private final SnapshotEmitter openConnectEmitter;
   @NotNull
   private volatile List<? extends Map<String, ? extends Object>> openConnectEndpoints;
   @Nullable
   private volatile Map<String, ? extends Object> openConnectCallbackState;
   @NotNull
   private final AtomicReference<OpenConnectCallbackServer> openConnectCallback;
   @NotNull
   private final ConcurrentHashMap<String, String> openConnectNotified;
   @NotNull
   private static final String TAG = "BoxCommandClient";

   public ServiceCommandClient(@NotNull ServiceCommandClient.Host host) {

super();
      Intrinsics.checkNotNullParameter(host, "host");

      this.host = host;
      this.unaryClient = new AtomicReference<>(null);
      this.openConnectClient = new AtomicReference<>(null);
      this.openConnectSub = new AtomicReference<>(null);
      this.openConnectGen = new AtomicInteger(0);
      this.openConnectEmitter = new SnapshotEmitter(new Handler(Looper.getMainLooper()), ServiceCommandClient::openConnectEmitter$lambda$0);
      this.openConnectEndpoints = CollectionsKt.emptyList();
      this.openConnectCallback = new AtomicReference<>(null);
      this.openConnectNotified = new ConcurrentHashMap<>();
   }

   private final CommandClient ensurePingClient() {
      return CommandClientSharedKt.ensureUnaryClient(this.unaryClient);
   }

   public final void shutdownAll() {
      CommandClientSharedKt.disconnectClient(this.unaryClient, "shutdownAll");
      this.stopOpenConnectStatus();
   }

   @Nullable
   public final CommandClient newCallClient() {
      return CommandClientSharedKt.newCommandCallClient();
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
   public final Map<String, Object> taildropInboxOnce(@NotNull String tag, long timeoutMs) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      return CommandClientSharedKt.taildropInboxOnceCall(tag, timeoutMs);
   }

   @Nullable
   public final Map<String, Pair<String, String>> taildropInboxSnapshot(@NotNull String tag, long timeoutMs) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Map var10000 = this.taildropInboxOnce(tag, timeoutMs);
      if (var10000 == null) {
         return null;
      } else {
         Map inbox = var10000;
         HashMap m = new HashMap();
         var10000 = (Map)inbox.get("files");
         Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");

         for (Map f : (List)var10000) {
            Object var10 = f.get("name");
            String var15 = var10 instanceof String ? (String)var10 : null;
            if ((var10 instanceof String ? (String)var10 : null) != null) {
               String name = var15;
               Map var9 = m;
               Object var11 = f.get("sender_id");
               String var16 = var11 instanceof String ? (String)var11 : null;
               if ((var11 instanceof String ? (String)var11 : null) == null) {
                  var16 = "";
               }

               var11 = f.get("sender_name");
               String var10001 = var11 instanceof String ? (String)var11 : null;
               if ((var11 instanceof String ? (String)var11 : null) == null) {
                  var10001 = "";
               }

               var10 = TuplesKt.to(var16, var10001);
               var9.put(name, var10);
            }
         }

         return m;
      }
   }

   @Nullable
   public final List<Map<String, Object>> tailscaleSnapshot(long timeoutMs) {
      CommandClient var10000 = this.newCallClient();
      if (var10000 == null) {
         return null;
      } else {
         CommandClient client = var10000;
         final CountDownLatch latch = new CountDownLatch(1);
         final AtomicReference out = new AtomicReference(null);
         TailscaleStatusSubscription sub = null;

         try {
            sub = client.subscribeTailscaleStatus(new TailscaleStatusHandler() {
               public void onStatusUpdate(TailscaleStatusUpdate update) {
                  var var2 = this;
                  CountDownLatch var3 = latch;
                  AtomicReference var4 = out;

                  try {
                     ServiceCommandClient $this$onStatusUpdate_u24lambda_u240_1 = (ServiceCommandClient)var2;
                     int $i$a$_runCatching_ServiceCommandClient$tailscaleSnapshot$1$onStatusUpdate$1_1_131_0 = 0;
                     if (update != null && var3.getCount() != 0L) {
                        ArrayList list_1 = new ArrayList();
                        TailscaleEndpointStatusIterator iter_1 = update.endpoints();

                        while (iter_1 != null && iter_1.hasNext()) {
                           TailscaleEndpointStatus var10000x = iter_1.next();
                           if (var10000x != null) {
                              TailscaleEndpointStatus e_1 = var10000x;
                              list_1.add(CommandClientSharedKt.tailscaleEndpointMap(e_1));
                           }
                        }

                        var4.set(list_1);
                        var3.countDown();
                     }

                     $this$onStatusUpdate_u24lambda_u240_1 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var10) {
                     Object var5 = KotlinResult.ok(ResultKt.createFailure(var10));
                  }
               }

               public void onError(String message) {
                  var var2 = this;
                  CountDownLatch var3 = latch;

                  try {
                     ServiceCommandClient $this$onError_u24lambda_u241_1 = (ServiceCommandClient)var2;
                     int $i$a$_runCatching_ServiceCommandClient$tailscaleSnapshot$1$onError$1_1_145_0 = 0;
                     var3.countDown();
                     $this$onError_u24lambda_u241_1 = KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var6) {
                     Object var4 = KotlinResult.ok(ResultKt.createFailure(var6));
                  }
               }
            });
            latch.await(timeoutMs, TimeUnit.MILLISECONDS);
         } catch (Exception var22) {
            Log.w("BoxCommandClient", "tailscaleSnapshot failed: " + var22.getClass().getSimpleName());
         } finally {
            if (sub != null) {
               TailscaleStatusSubscription var9 = sub;

               Object var10;
               try {
                  int $i$a$_runCatching_ServiceCommandClient$tailscaleSnapshot$2_5_152_0 = 0;
                  var9.close();
                  var10 = KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var21) {
                  var10 = KotlinResult.ok(ResultKt.createFailure(var21));
               }

               KotlinResult.box(var10);
            }

            CommandClient var8 = client;

            try {
               int $i$a$_runCatching_ServiceCommandClient$tailscaleSnapshot$3_6_153_0 = 0;
               var8.disconnect();
               Object var25 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var20) {
               Object var24 = KotlinResult.ok(ResultKt.createFailure(var20));
            }
         }

         return (List<Map<String, Object>>)out.get();
      }
   }

   @Nullable
   public final List<Map<String, Object>> groups() {
      return CommandClientSharedKt.getGroupsVia(this.ensurePingClient());
   }

   @Nullable
   public final Map<String, Object> group(@NotNull String tag) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      return CommandClientSharedKt.getGroupVia(this.ensurePingClient(), tag);
   }

   @Nullable
   public final Map<String, String> endpointStates() {
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return null;
      } else {
         CommandClient client = var10000;
         ServiceCommandClient var2 = this;

         Object $this$endpointStates_u24lambda_u240_1;
         try {
            $this$endpointStates_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ServiceCommandClient$endpointStates$1_1_173_0 = 0;
            HashMap out_1 = new HashMap();
            OutboundGroupItemIterator it_1 = client.getOutbounds();

            while (it_1.hasNext()) {
               OutboundGroupItem var15 = it_1.next();
               if (var15 != null) {
                  OutboundGroupItem item_1 = var15;
                  String var16 = item_1.getTag();
                  if (var16 != null) {
                     String tag_1 = var16;
                     Map var9 = out_1;
                     String var17 = item_1.getEndpointState();
                     if (var17 == null) {
                        var17 = "";
                     }

                     String var10 = var17;
                     var9.put(tag_1, var10);
                  }
               }
            }

            $this$endpointStates_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(out_1);
         } catch (Throwable var11) {
            $this$endpointStates_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var11));
         }

         Throwable var18 = KotlinResult.exceptionOrNull($this$endpointStates_u24lambda_u240_1);
         if (var18 == null) {
            var10000 = (CommandClient)$this$endpointStates_u24lambda_u240_1;
         } else {
            $this$endpointStates_u24lambda_u240_1 = var18;
            int $i$a$_getOrElse_ServiceCommandClient$endpointStates$2_2_182_0 = 0;
            Log.d("BoxCommandClient", "endpointStates unavailable: " + ((Throwable)$this$endpointStates_u24lambda_u240_1).getMessage());
            var10000 = null;
         }

         return (Map<String, String>)var10000;
      }
   }

   @Nullable
   public final String selectOutbound(@NotNull String group, @NotNull String tag) {
      Intrinsics.checkNotNullParameter(group, "group");
      Intrinsics.checkNotNullParameter(tag, "tag");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return "no command client";
      } else {
         CommandClient client = var10000;
         ServiceCommandClient var4 = this;

         Object $this$selectOutbound_u24lambda_u240_1;
         try {
            $this$selectOutbound_u24lambda_u240_1 = var4;
            int $i$a$_runCatching_ServiceCommandClient$selectOutbound$1_1_191_0 = 0;
            client.selectOutbound(group, tag);
            $this$selectOutbound_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(null);
         } catch (Throwable var7) {
            $this$selectOutbound_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var7));
         }

         Throwable var11 = KotlinResult.exceptionOrNull($this$selectOutbound_u24lambda_u240_1);
         if (var11 == null) {
            var10000 = (CommandClient)$this$selectOutbound_u24lambda_u240_1;
         } else {
            $this$selectOutbound_u24lambda_u240_1 = var11;
            int $i$a$_getOrElse_ServiceCommandClient$selectOutbound$2_2_192_0 = 0;
            Log.w("BoxCommandClient", "selectOutbound failed: " + ((Throwable)$this$selectOutbound_u24lambda_u240_1).getMessage());
            var10000 = ((Throwable)$this$selectOutbound_u24lambda_u240_1).getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   @NotNull
   public final Map<String, Object> getUrlViaOutbound(@NotNull String tag, @NotNull String link, int timeoutMs, int maxBytes, @NotNull String userAgent) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(link, "link");
      Intrinsics.checkNotNullParameter(userAgent, "userAgent");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return MapsKt.mapOf(TuplesKt.to("error", "command client not connected"));
      } else {
         CommandClient client = var10000;
         ServiceCommandClient var7 = this;

         Object $this$getUrlViaOutbound_u24lambda_u240_1;
         try {
            $this$getUrlViaOutbound_u24lambda_u240_1 = var7;
            int $i$a$_runCatching_ServiceCommandClient$getUrlViaOutbound$1_1_201_0 = 0;
            GetURLResult r_1 = client.getURLViaOutbound(tag, link, timeoutMs, maxBytes, BoxCommandClientKt.userAgentHeaders$default(userAgent, null, 2, null));
            Pair[] var11 = new Pair[]{TuplesKt.to("status", r_1.status()), null, null};
            String var10003 = r_1.content();
            if (var10003 == null) {
               var10003 = "";
            }

            var11[1] = TuplesKt.to("content", var10003);
            var11[2] = TuplesKt.to("error", "");
            $this$getUrlViaOutbound_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(MapsKt.mapOf(var11));
         } catch (Throwable var12) {
            $this$getUrlViaOutbound_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var12));
         }

         Throwable var16 = KotlinResult.exceptionOrNull($this$getUrlViaOutbound_u24lambda_u240_1);
         if (var16 == null) {
            var10000 = (CommandClient)$this$getUrlViaOutbound_u24lambda_u240_1;
         } else {
            $this$getUrlViaOutbound_u24lambda_u240_1 = var16;
            int $i$a$_getOrElse_ServiceCommandClient$getUrlViaOutbound$2_2_208_0 = 0;
            String var10001 = ((Throwable)$this$getUrlViaOutbound_u24lambda_u240_1).getMessage();
            if (var10001 == null) {
               var10001 = "getURLViaOutbound failed";
            }

            var10000 = MapsKt.mapOf(TuplesKt.to("error", var10001));
         }

         return (Map<String, Object>)var10000;
      }
   }

   public final void syncOpenConnectStatus(@NotNull String configJson) {
      Intrinsics.checkNotNullParameter(configJson, "configJson");
      if (this.hasOpenConnectEndpoint(configJson)) {
         this.startOpenConnectStatus();
      } else {
         this.stopOpenConnectStatus();
      }
   }

   private final boolean hasOpenConnectEndpoint(String configJson) {
      ServiceCommandClient var2 = this;

      Object $this$hasOpenConnectEndpoint_u24lambda_u240_1;
      try {
         $this$hasOpenConnectEndpoint_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_ServiceCommandClient$hasOpenConnectEndpoint$1_1_241_0 = 0;
         JSONArray var10000 = new JSONObject(configJson).optJSONArray("endpoints");
         boolean var17;
         if (var10000 == null) {
            var17 = false;
         } else {
            JSONArray arr_1 = var10000;
            Iterable $this$any_2 = (Iterable)RangesKt.until(0, arr_1.length());
            int $i$f$any_2_243 = 0;
            if ($this$any_2 instanceof Collection && ((Collection)$this$any_2).isEmpty()) {
               var17 = false;
            } else {
               label60: {
                  Iterator var8 = $this$any_2.iterator();

                  while (var8.hasNext()) {
                     int element_2 = ((IntIterator)var8).nextInt();
                     int $i$a$_any_ServiceCommandClient$hasOpenConnectEndpoint$1$1_3_516_1 = 0;
                     JSONObject var16 = arr_1.optJSONObject(element_2);
                     if (Intrinsics.areEqual(var16 != null ? var16.optString("type") : null, "openconnect")) {
                        var17 = true;
                        break label60;
                     }
                  }

                  var17 = false;
               }
            }
         }

         $this$hasOpenConnectEndpoint_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(var17);
      } catch (Throwable var12) {
         $this$hasOpenConnectEndpoint_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var12));
      }

      Boolean var15 = false;
      return (Boolean)(KotlinResult.isFailure($this$hasOpenConnectEndpoint_u24lambda_u240_1) ? var15 : $this$hasOpenConnectEndpoint_u24lambda_u240_1);
   }

   public final void startOpenConnectStatus() {
      this.stopOpenConnectStatus();
      int gen = this.openConnectGen.incrementAndGet();
      ServiceCommandClient var2 = this;

      Object $this$startOpenConnectStatus_u24lambda_u240_1;
      try {
         $this$startOpenConnectStatus_u24lambda_u240_1 = var2;
         int $i$a$_runCatching_ServiceCommandClient$startOpenConnectStatus$1_1_249_0 = 0;
         CommandClient client_1 = new CommandClient(new CcPingHandler(), new CommandClientOptions());
         client_1.connect();
         CommandClient var10000 = $this$startOpenConnectStatus_u24lambda_u240_1.openConnectClient.getAndSet(client_1);
         if (var10000 != null) {
            CommandClient var6 = var10000;

            Object var7;
            try {
               int $i$a$_runCatching_ServiceCommandClient$startOpenConnectStatus$1$1_2_252_1 = 0;
               var6.disconnect();
               var7 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var12) {
               var7 = KotlinResult.ok(ResultKt.createFailure(var12));
            }

            KotlinResult.box(var7);
         }

         OpenConnectStatusSubscription sub_1 = client_1.subscribeOpenConnectStatus($this$startOpenConnectStatus_u24lambda_u240_1.new OpenConnectHandler(gen));
         OpenConnectStatusSubscription var19 = $this$startOpenConnectStatus_u24lambda_u240_1.openConnectSub.getAndSet(sub_1);
         if (var19 != null) {
            OpenConnectStatusSubscription var17 = var19;

            Object var18;
            try {
               int $i$a$_runCatching_ServiceCommandClient$startOpenConnectStatus$1$2_3_254_1 = 0;
               var17.close();
               var18 = KotlinResult.ok(Unit.INSTANCE);
            } catch (Throwable var11) {
               var18 = KotlinResult.ok(ResultKt.createFailure(var11));
            }

            KotlinResult.box(var18);
         }

         $this$startOpenConnectStatus_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(
            Log.i("BoxCommandClient", "openconnect status subscribed (gen=" + gen + ")")
         );
      } catch (Throwable var13) {
         $this$startOpenConnectStatus_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var13));
      }

      Throwable var20 = KotlinResult.exceptionOrNull($this$startOpenConnectStatus_u24lambda_u240_1);
      if (var20 != null) {
         $this$startOpenConnectStatus_u24lambda_u240_1 = var20;
         int $i$a$_onFailure_ServiceCommandClient$startOpenConnectStatus$2_5_256_0 = 0;
         Log.w("BoxCommandClient", "startOpenConnectStatus failed (gen=" + gen + "): " + ((Throwable)$this$startOpenConnectStatus_u24lambda_u240_1).getMessage());
      }
   }

   public final void stopOpenConnectStatus() {
      this.openConnectGen.incrementAndGet();
      OpenConnectStatusSubscription var10000 = this.openConnectSub.getAndSet(null);
      boolean var13;
      if (var10000 != null) {
         OpenConnectStatusSubscription sub_1 = var10000;
         int $i$a$_let_ServiceCommandClient$stopOpenConnectStatus$hadSub$1_1_261_0 = 0;
         OpenConnectStatusSubscription var6 = sub_1;

         Object var7;
         try {
            int $i$a$_runCatching_ServiceCommandClient$stopOpenConnectStatus$hadSub$1$1_2_262_1 = 0;
            var6.close();
            var7 = KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var10) {
            var7 = KotlinResult.ok(ResultKt.createFailure(var10));
         }

         Throwable var12 = KotlinResult.exceptionOrNull(var7);
         if (var12 != null) {
            var7 = var12;
            int $i$a$_onFailure_ServiceCommandClient$stopOpenConnectStatus$hadSub$1$2_3_263_1 = 0;
            Log.w("BoxCommandClient", "openconnect sub close failed: " + ((Throwable)var7).getMessage());
         }

         var13 = true;
      } else {
         var13 = false;
      }

      boolean hadSub = var13;
      CommandClientSharedKt.disconnectClient(this.openConnectClient, "stopOpenConnectStatus");
      OpenConnectControl.stopOpenConnectCallback$default(this, false, 1, null);
      Set var14 = this.openConnectNotified.keySet();
      Intrinsics.checkNotNullExpressionValue(var14, "<get-keys>(...)");

      for (Object var15 : CollectionsKt.toList(var14)) {
         Intrinsics.checkNotNullExpressionValue(var15, "next(...)");
         String tag = (String)var15;
         this.host.cancelSignIn(tag);
      }

      this.openConnectNotified.clear();
      if (hadSub || !this.openConnectEndpoints.isEmpty()) {
         this.openConnectEndpoints = CollectionsKt.emptyList();
         this.emitOpenConnect();
      }
   }

   @NotNull
   @Override
   public Map<String, Object> openConnectSnapshot() {
      HashMap m = new HashMap();
      m.put("endpoints", this.openConnectEndpoints);
      if (this.openConnectCallbackState != null) {
         Map it_1 = this.openConnectCallbackState;
         int $i$a$_let_ServiceCommandClient$openConnectSnapshot$1_1_282_0 = 0;
         m.put("callback", it_1);
      }

      return m;
   }

   private final void emitOpenConnect() {
      this.openConnectEmitter.offer(this.openConnectSnapshot());
   }

   private final String pendingChallengeId(Map<String, ? extends Object> e) {
      Object var3 = e.get("challenge");
      Object var2 = (var3 instanceof Map ? (Map)var3 : null) != null ? (var3 instanceof Map ? (Map)var3 : null).get("id") : null;
      String var10000 = var2 instanceof String ? (String)var2 : null;
      if ((var2 instanceof String ? (String)var2 : null) == null) {
         var10000 = "";
      }

      return var10000;
   }

   private final void syncOpenConnectSideEffects(List<? extends Map<String, ? extends Object>> endpoints) {
      HashMap pending = new HashMap();

      for (Map e : endpoints) {
         Object var7 = e.get("tag");
         String var10000 = var7 instanceof String ? (String)var7 : null;
         if ((var7 instanceof String ? (String)var7 : null) != null) {
            String tag = var10000;
            String id = this.pendingChallengeId(e);
            if (tag.length() > 0 && id.length() > 0) {
               pending.put(tag, id);
            }
         }
      }

      for (Entry var10 : pending.entrySet()) {
         String tag = (String)var10.getKey();
         String id = (String)var10.getValue();
         if (!Intrinsics.areEqual(this.openConnectNotified.get(tag), id)) {
            this.openConnectNotified.put(tag, id);
            this.host.showSignIn(tag);
         }
      }

      Set var16 = this.openConnectNotified.keySet();
      Intrinsics.checkNotNullExpressionValue(var16, "<get-keys>(...)");

      for (Object var16 : CollectionsKt.toList(var16)) {
         Intrinsics.checkNotNullExpressionValue(var16, "next(...)");
         String tag = (String)var16;
         if (!pending.containsKey(tag)) {
            this.openConnectNotified.remove(tag);
            this.host.cancelSignIn(tag);
         }
      }

      OpenConnectCallbackServer var18 = this.openConnectCallback.get();
      if (var18 != null) {
         OpenConnectCallbackServer cb_1 = var18;
         int $i$a$_let_ServiceCommandClient$syncOpenConnectSideEffects$1_1_336_0 = 0;
         if (!Intrinsics.areEqual(pending.get(cb_1.getTag()), cb_1.getChallengeId())) {
            OpenConnectControl.stopOpenConnectCallback$default(this, false, 1, null);
         }
      }
   }

   private final ArrayList<String> stringList(StringIterator iter) {
      ArrayList out = new ArrayList();

      while (iter != null && iter.hasNext()) {
         String var10000 = iter.next();
         if (var10000 != null) {
            String it_1 = var10000;
            int $i$a$_let_ServiceCommandClient$stringList$1_1_343_0 = 0;
            out.add(it_1);
         }
      }

      return out;
   }

   private final HashMap<String, Object> openConnectEndpointMap(OpenConnectEndpointStatus e) {
      HashMap m = new HashMap();
      Map var3 = m;
      String var4 = "tag";
      String var10000 = e.getEndpointTag();
      if (var10000 == null) {
         var10000 = "";
      }

      String var5 = var10000;
      var3.put(var4, var5);
      var3 = m;
      var4 = "state";
      var10000 = e.getState();
      if (var10000 == null) {
         var10000 = "";
      }

      var5 = var10000;
      var3.put(var4, var5);
      var3 = m;
      var4 = "state_text";
      var10000 = e.getStateText();
      if (var10000 == null) {
         var10000 = "";
      }

      var5 = var10000;
      var3.put(var4, var5);
      var3 = m;
      var4 = "error";
      var10000 = e.getError();
      if (var10000 == null) {
         var10000 = "";
      }

      var5 = var10000;
      var3.put(var4, var5);
      OpenConnectAuthChallenge var55 = e.getAuthChallenge();
      if (var55 != null) {
         OpenConnectAuthChallenge ch_1 = var55;
         int $i$a$_let_ServiceCommandClient$openConnectEndpointMap$1_1_355_0 = 0;
         HashMap c_1 = new HashMap();
         Map var8 = c_1;
         String var9 = "id";
         var10000 = ch_1.getID();
         if (var10000 == null) {
            var10000 = "";
         }

         String var10 = var10000;
         var8.put(var9, var10);
         var8 = c_1;
         var9 = "banner";
         var10000 = ch_1.getBanner();
         if (var10000 == null) {
            var10000 = "";
         }

         var10 = var10000;
         var8.put(var9, var10);
         var8 = c_1;
         var9 = "message";
         var10000 = ch_1.getMessage();
         if (var10000 == null) {
            var10000 = "";
         }

         var10 = var10000;
         var8.put(var9, var10);
         var8 = c_1;
         var9 = "error";
         var10000 = ch_1.getError();
         if (var10000 == null) {
            var10000 = "";
         }

         var10 = var10000;
         var8.put(var9, var10);
         OpenConnectAuthForm var60 = ch_1.getForm();
         if (var60 != null) {
            OpenConnectAuthForm form_2 = var60;
            int $i$a$_let_ServiceCommandClient$openConnectEndpointMap$1$1_2_361_1 = 0;
            ArrayList fields_2 = new ArrayList();
            OpenConnectAuthFormFieldIterator fi_2 = form_2.fields();

            while (fi_2 != null && fi_2.hasNext()) {
               OpenConnectAuthFormField var61 = fi_2.next();
               if (var61 != null) {
                  OpenConnectAuthFormField f_2 = var61;
                  ArrayList options_2 = new ArrayList();
                  OpenConnectAuthFormChoiceIterator oi_2 = f_2.options();

                  while (oi_2 != null && oi_2.hasNext()) {
                     OpenConnectAuthFormChoice var62 = oi_2.next();
                     if (var62 != null) {
                        OpenConnectAuthFormChoice o_2 = var62;
                        Pair[] var18 = new Pair[2];
                        String var10004 = o_2.getValue();
                        if (var10004 == null) {
                           var10004 = "";
                        }

                        var18[0] = TuplesKt.to("value", var10004);
                        var10004 = o_2.getLabel();
                        if (var10004 == null) {
                           var10004 = "";
                        }

                        var18[1] = TuplesKt.to("label", var10004);
                        options_2.add(MapsKt.mapOf(var18));
                     }
                  }

                  Pair[] var51 = new Pair[6];
                  String var70 = f_2.getSubmissionKey();
                  if (var70 == null) {
                     var70 = "";
                  }

                  var51[0] = TuplesKt.to("submission_key", var70);
                  var70 = f_2.getName();
                  if (var70 == null) {
                     var70 = "";
                  }

                  var51[1] = TuplesKt.to("name", var70);
                  var70 = f_2.getLabel();
                  if (var70 == null) {
                     var70 = "";
                  }

                  var51[2] = TuplesKt.to("label", var70);
                  var70 = f_2.getKind();
                  if (var70 == null) {
                     var70 = "";
                  }

                  var51[3] = TuplesKt.to("kind", var70);
                  var70 = f_2.getValue();
                  if (var70 == null) {
                     var70 = "";
                  }

                  var51[4] = TuplesKt.to("value", var70);
                  var51[5] = TuplesKt.to("options", options_2);
                  fields_2.add(MapsKt.mapOf(var51));
               }
            }

            c_1.put("form", fields_2);
         }

         OpenConnectBrowserRequest var63 = ch_1.getBrowser();
         if (var63 != null) {
            OpenConnectBrowserRequest b_3 = var63;
            int $i$a$_let_ServiceCommandClient$openConnectEndpointMap$1$2_3_383_1 = 0;
            Map var47 = c_1;
            String var48 = "browser";
            Pair[] var49 = new Pair[5];
            String var10003 = b_3.getURL();
            if (var10003 == null) {
               var10003 = "";
            }

            var49[0] = TuplesKt.to("url", var10003);
            var10003 = b_3.getFinalURL();
            if (var10003 == null) {
               var10003 = "";
            }

            var49[1] = TuplesKt.to("final_url", var10003);
            var49[2] = TuplesKt.to("callback_url_prefixes", this.stringList(b_3.callbackURLPrefixes()));
            var49[3] = TuplesKt.to("cookie_names", this.stringList(b_3.cookieNames()));
            var49[4] = TuplesKt.to("header_names", this.stringList(b_3.headerNames()));
            Map var50 = MapsKt.mapOf(var49);
            var47.put(var48, var50);
         }

         m.put("challenge", c_1);
      }

      OpenConnectTunnelInfo var64 = e.getTunnelInfo();
      if (var64 != null) {
         OpenConnectTunnelInfo t_4 = var64;
         int $i$a$_let_ServiceCommandClient$openConnectEndpointMap$2_4_394_0 = 0;
         Map var31 = m;
         String var35 = "tunnel";
         Pair[] var39 = new Pair[8];
         String var66 = t_4.getServer();
         if (var66 == null) {
            var66 = "";
         }

         var39[0] = TuplesKt.to("server", var66);
         var66 = t_4.getFlavor();
         if (var66 == null) {
            var66 = "";
         }

         var39[1] = TuplesKt.to("flavor", var66);
         var66 = t_4.getTransport();
         if (var66 == null) {
            var66 = "";
         }

         var39[2] = TuplesKt.to("transport", var66);
         var39[3] = TuplesKt.to("mtu", t_4.getMTU());
         var39[4] = TuplesKt.to("connected_since", t_4.getConnectedSince());
         var39[5] = TuplesKt.to("ipv4", this.stringList(t_4.iPv4()));
         var39[6] = TuplesKt.to("ipv6", this.stringList(t_4.iPv6()));
         var39[7] = TuplesKt.to("dns", this.stringList(t_4.dns()));
         Map var40 = MapsKt.mapOf(var39);
         var31.put(var35, var40);
      }

      return m;
   }

   @Nullable
   @Override
   public String submitOpenConnectForm(@NotNull String tag, @NotNull String challengeId, @NotNull List<Pair<String, String>> values) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(challengeId, "challengeId");
      Intrinsics.checkNotNullParameter(values, "values");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return "no command client";
      } else {
         CommandClient client = var10000;
         ServiceCommandClient var5 = this;

         Object $this$submitOpenConnectForm_u24lambda_u240_1;
         try {
            $this$submitOpenConnectForm_u24lambda_u240_1 = var5;
            int $i$a$_runCatching_ServiceCommandClient$submitOpenConnectForm$1_1_413_0 = 0;
            OpenConnectFormValues fv_1 = Libbox.newOpenConnectFormValues();

            for (Pair var10 : values) {
               String k_1 = (String)var10.component1();
               String v_1 = (String)var10.component2();
               fv_1.add(k_1, v_1);
            }

            client.submitOpenConnectAuthResponse(tag, challengeId, Libbox.newOpenConnectAuthFormResponse(fv_1));
            $this$submitOpenConnectForm_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(null);
         } catch (Throwable var13) {
            $this$submitOpenConnectForm_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var13));
         }

         Throwable var17 = KotlinResult.exceptionOrNull($this$submitOpenConnectForm_u24lambda_u240_1);
         if (var17 == null) {
            var10000 = (CommandClient)$this$submitOpenConnectForm_u24lambda_u240_1;
         } else {
            $this$submitOpenConnectForm_u24lambda_u240_1 = var17;
            int $i$a$_getOrElse_ServiceCommandClient$submitOpenConnectForm$2_2_418_0 = 0;
            Log.w("BoxCommandClient", "submitOpenConnectForm failed");
            var10000 = ((Throwable)$this$submitOpenConnectForm_u24lambda_u240_1).getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   @Nullable
   public final String submitOpenConnectBrowser(@NotNull String tag, @NotNull String challengeId, @NotNull String finalUrl) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(challengeId, "challengeId");
      Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return "no command client";
      } else {
         CommandClient client = var10000;
         ServiceCommandClient var5 = this;

         Object $this$submitOpenConnectBrowser_u24lambda_u240_1;
         try {
            $this$submitOpenConnectBrowser_u24lambda_u240_1 = var5;
            int $i$a$_runCatching_ServiceCommandClient$submitOpenConnectBrowser$1_1_424_0 = 0;
            OpenConnectBrowserResult r_1 = Libbox.newOpenConnectBrowserResult(finalUrl);
            client.submitOpenConnectAuthResponse(tag, challengeId, Libbox.newOpenConnectBrowserAuthResponse(r_1));
            $this$submitOpenConnectBrowser_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(null);
         } catch (Throwable var9) {
            $this$submitOpenConnectBrowser_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var13 = KotlinResult.exceptionOrNull($this$submitOpenConnectBrowser_u24lambda_u240_1);
         if (var13 == null) {
            var10000 = (CommandClient)$this$submitOpenConnectBrowser_u24lambda_u240_1;
         } else {
            $this$submitOpenConnectBrowser_u24lambda_u240_1 = var13;
            int $i$a$_getOrElse_ServiceCommandClient$submitOpenConnectBrowser$2_2_428_0 = 0;
            Log.w("BoxCommandClient", "submitOpenConnectBrowser failed");
            var10000 = ((Throwable)$this$submitOpenConnectBrowser_u24lambda_u240_1).getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   @Nullable
   @Override
   public String cancelOpenConnectChallenge(@NotNull String tag, @NotNull String challengeId) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(challengeId, "challengeId");
      CommandClient var10000 = this.ensurePingClient();
      if (var10000 == null) {
         return "no command client";
      } else {
         CommandClient client = var10000;
         ServiceCommandClient var4 = this;

         Object $this$cancelOpenConnectChallenge_u24lambda_u240_1;
         try {
            $this$cancelOpenConnectChallenge_u24lambda_u240_1 = var4;
            int $i$a$_runCatching_ServiceCommandClient$cancelOpenConnectChallenge$1_1_434_0 = 0;
            client.cancelOpenConnectAuthChallenge(tag, challengeId);
            $this$cancelOpenConnectChallenge_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(null);
         } catch (Throwable var7) {
            $this$cancelOpenConnectChallenge_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var7));
         }

         Throwable var11 = KotlinResult.exceptionOrNull($this$cancelOpenConnectChallenge_u24lambda_u240_1);
         if (var11 == null) {
            var10000 = (CommandClient)$this$cancelOpenConnectChallenge_u24lambda_u240_1;
         } else {
            $this$cancelOpenConnectChallenge_u24lambda_u240_1 = var11;
            int $i$a$_getOrElse_ServiceCommandClient$cancelOpenConnectChallenge$2_2_435_0 = 0;
            Log.w("BoxCommandClient", "cancelOpenConnectChallenge failed");
            var10000 = ((Throwable)$this$cancelOpenConnectChallenge_u24lambda_u240_1).getMessage();
            if (var10000 == null) {
               var10000 = "failed";
            }
         }

         return (String)var10000;
      }
   }

   @Nullable
   @Override
   public String startOpenConnectCallback(@NotNull String tag, @NotNull String challengeId, int port, @NotNull List<String> prefixes) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(challengeId, "challengeId");
      Intrinsics.checkNotNullParameter(prefixes, "prefixes");
      OpenConnectCallbackServer var10000 = this.openConnectCallback.get();
      if (var10000 != null) {
         OpenConnectCallbackServer cur_1 = var10000;
         int $i$a$_let_ServiceCommandClient$startOpenConnectCallback$1_1_442_0 = 0;
         if (Intrinsics.areEqual(cur_1.getTag(), tag) && Intrinsics.areEqual(cur_1.getChallengeId(), challengeId)) {
            return null;
         }
      }

      OpenConnectControl.stopOpenConnectCallback$default(this, false, 1, null);
      OpenConnectCallbackServer server = new OpenConnectCallbackServer(
         tag, challengeId, port, prefixes, (p0, p1, p2, p3) -> ServiceCommandClient.startOpenConnectCallback$lambda$1(p0, p1, p2, p3)
      );
      String err = server.start();
      if (err != null) {
         return err;
      } else {
         this.openConnectCallback.set(server);
         this.setCallbackState(tag, challengeId, "listening", "");
         return null;
      }
   }

   @Override
   public void stopOpenConnectCallback(boolean keepState) {
      OpenConnectCallbackServer var10000 = this.openConnectCallback.getAndSet(null);
      if (var10000 != null) {
         var10000.close();
      }

      if (!keepState && this.openConnectCallbackState != null) {
         this.openConnectCallbackState = null;
         this.emitOpenConnect();
      }
   }

   private final void setCallbackState(String tag, String challengeId, String state, String error) {
      Pair[] var5 = new Pair[]{TuplesKt.to("tag", tag), TuplesKt.to("challenge_id", challengeId), TuplesKt.to("state", state), TuplesKt.to("error", error)};
      this.openConnectCallbackState = MapsKt.mapOf(var5);
      this.emitOpenConnect();
   }

   @Nullable
   public final String selectedNodeLabel(@NotNull String configRaw) {
      Intrinsics.checkNotNullParameter(configRaw, "configRaw");
      List var10000 = CommandClientSharedKt.getGroupsVia(this.ensurePingClient());
      if (var10000 == null) {
         return null;
      } else {
         List groups = var10000;
         Iterable $this$filter_1 = groups;
         int $i$f$filter_1_492 = 0;
         var destination_2 = new ArrayList();
         int $i$f$filterTo_2_518 = 0;

         for (Object element_2 : $this$filter_1) {
            Map it_3 = (Map)element_2;
            int $i$a$_filter_ServiceCommandClient$selectedNodeLabel$selectors$1_3_519_0 = 0;
            Object var13 = it_3.get("tag");
            if (!Intrinsics.areEqual(var13 instanceof String ? (String)var13 : null, "GLOBAL")) {
               destination_2.add(element_2);
            }
         }

         List selectors = (List)destination_2;
         if (selectors.isEmpty()) {
            return null;
         } else {
            String finalTag = this.routeFinalTag(configRaw);
            Iterable $this$firstOrNull_4 = selectors;
            $i$f$filterTo_2_518 = 0;
            Iterator var21 = $this$firstOrNull_4.iterator();

            while (true) {
               if (var21.hasNext()) {
                  Object element_4 = var21.next();
                  Map it_5 = (Map)element_4;
                  int $i$a$_firstOrNull_ServiceCommandClient$selectedNodeLabel$group$1_5_521_0 = 0;
                  Object var25 = it_5.get("tag");
                  if (!Intrinsics.areEqual(var25 instanceof String ? (String)var25 : null, finalTag)) {
                     continue;
                  }

                  var10000 = (List)element_4;
                  break;
               }

               var10000 = null;
               break;
            }

            Map var27 = (Map)var10000;
            if ((Map)var10000 == null) {
               var27 = (Map)CollectionsKt.first(selectors);
            }

            Map group = var27;
            Object var19 = group.get("tag");
            String var28 = var19 instanceof String ? (String)var19 : null;
            if ((var19 instanceof String ? (String)var19 : null) == null) {
               return null;
            } else {
               String groupTag = var28;
               Object var20 = group.get("selected");
               String var29 = var20 instanceof String ? (String)var20 : null;
               if ((var20 instanceof String ? (String)var20 : null) == null) {
                  var29 = "";
               }

               String node = var29;
               return node.length() > 0 ? groupTag + ": " + node : groupTag;
            }
         }
      }
   }

   private final String routeFinalTag(String configRaw) {
      ServiceCommandClient var2 = this;

      Object $this$routeFinalTag_u24lambda_u240_1;
      try {
         String var10000;
         label31: {
            $this$routeFinalTag_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ServiceCommandClient$routeFinalTag$1_1_506_0 = 0;
            JSONObject var5 = new JSONObject(configRaw).optJSONObject("route");
            if (var5 != null) {
               String var6 = var5.optString("final");
               if (var6 != null) {
                  int $i$a$_takeIf_ServiceCommandClient$routeFinalTag$1$1_2_510_1 = 0;
                  var10000 = var6.length() > 0 ? var6 : null;
                  break label31;
               }
            }

            var10000 = null;
         }

         $this$routeFinalTag_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(var10000);
      } catch (Throwable var10) {
         $this$routeFinalTag_u24lambda_u240_1 = (ServiceCommandClient)KotlinResult.ok(ResultKt.createFailure(var10));
      }

      return (String)(KotlinResult.isFailure($this$routeFinalTag_u24lambda_u240_1) ? null : $this$routeFinalTag_u24lambda_u240_1);
   }

   private static final EventSink openConnectEmitter$lambda$0() {
      return StreamSinks.INSTANCE.getCcOpenConnectSink();
   }

   private static final Unit startOpenConnectCallback$lambda$1(ServiceCommandClient this$0, String $tag, String $challengeId, String url) {
      Intrinsics.checkNotNullParameter(url, "url");
      this$0.setCallbackState($tag, $challengeId, "submitting", "");
      String err = this$0.submitOpenConnectBrowser($tag, $challengeId, url);
      if (err == null) {
         this$0.setCallbackState($tag, $challengeId, "submitted", "");
         this$0.stopOpenConnectCallback(true);
      } else {
         this$0.setCallbackState($tag, $challengeId, "failed", err);
      }

      return Unit.INSTANCE;
   }

      private static final class Companion {
      private Companion() {
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }

      public interface Host {
      void showSignIn(@NotNull String var1);

      void cancelSignIn(@NotNull String var1);
   }

      @SourceDebugExtension({"SMAP\nServiceCommandClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceCommandClient.kt\ncom/leadaxe/lxbox/vpn/ServiceCommandClient$OpenConnectHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,513:1\n1#2:514\n*E\n"})
   private final class OpenConnectHandler implements OpenConnectStatusHandler {
      private final int gen;

      public OpenConnectHandler(int gen) {
         this.gen = gen;
      }

      public void onStatusUpdate(@Nullable OpenConnectStatusUpdate update) {
         ServiceCommandClient.OpenConnectHandler var2 = this;
         ServiceCommandClient var3 = ServiceCommandClient.this;

         Object $this$onStatusUpdate_u24lambda_u240_1;
         try {
            $this$onStatusUpdate_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ServiceCommandClient$OpenConnectHandler$onStatusUpdate$1_1_291_0 = 0;
            if ($this$onStatusUpdate_u24lambda_u240_1.gen == var3.openConnectGen.get() && update != null) {
               ArrayList out_1 = new ArrayList();
               OpenConnectEndpointStatusIterator var10000 = update.endpoints();
               if (var10000 != null) {
                  OpenConnectEndpointStatusIterator iter_1 = var10000;

                  while (iter_1.hasNext()) {
                     OpenConnectEndpointStatus var13 = iter_1.next();
                     if (var13 != null) {
                        OpenConnectEndpointStatus e_1 = var13;
                        out_1.add(var3.openConnectEndpointMap(e_1));
                     }
                  }

                  var3.openConnectEndpoints = out_1;
                  var3.syncOpenConnectSideEffects(out_1);
                  var3.emitOpenConnect();
               }
            }

            $this$onStatusUpdate_u24lambda_u240_1 = (ServiceCommandClient.OpenConnectHandler)KotlinResult.ok(Unit.INSTANCE);
         } catch (Throwable var9) {
            $this$onStatusUpdate_u24lambda_u240_1 = (ServiceCommandClient.OpenConnectHandler)KotlinResult.ok(ResultKt.createFailure(var9));
         }

         Throwable var14 = KotlinResult.exceptionOrNull($this$onStatusUpdate_u24lambda_u240_1);
         if (var14 != null) {
            Throwable var10 = var14;
            int $i$a$_onFailure_ServiceCommandClient$OpenConnectHandler$onStatusUpdate$2_3_302_0 = 0;
            Log.w("BoxCommandClient", "openconnect onStatusUpdate failed: " + var10.getClass().getSimpleName());
         }
      }

      public void onError(@Nullable String message) {
         ServiceCommandClient.OpenConnectHandler var2 = this;

         try {
            OpenConnectHandler $this$onError_u24lambda_u240_1 = var2;
            int $i$a$_runCatching_ServiceCommandClient$OpenConnectHandler$onError$1_1_306_0 = 0;
            $this$onError_u24lambda_u240_1 = (ServiceCommandClient.OpenConnectHandler)KotlinResult.ok(
               Log.w("BoxCommandClient", "openconnect status stream error (gen=" + $this$onError_u24lambda_u240_1.gen + "): " + message)
            );
         } catch (Throwable var5) {
            Object var3 = KotlinResult.ok(ResultKt.createFailure(var5));
         }
      }
   }
}
