package com.leadaxe.lxbox.vpn;

import com.leadaxe.lxbox.support.LxSuspendLambda1;
import com.leadaxe.lxbox.support.LxSuspendLambda2;

import com.leadaxe.lxbox.support.KotlinResult;

import android.app.Activity;
import android.app.StatusBarManager;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.net.VpnService;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.util.Base64;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.core.app.NotificationManagerCompat;
import com.leadaxe.lxbox.R.string;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.FlutterPlugin.FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.EventChannel.EventSink;
import io.flutter.plugin.common.EventChannel.StreamHandler;
import io.flutter.plugin.common.MethodChannel.MethodCallHandler;
import io.flutter.plugin.common.MethodChannel.Result;
import io.flutter.plugin.common.PluginRegistry.ActivityResultListener;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nVpnPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VpnPlugin.kt\ncom/leadaxe/lxbox/vpn/VpnPlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,1174:1\n1#2:1175\n1205#3,2:1176\n1282#3,4:1178\n1586#3:1188\n1661#3,3:1189\n437#4:1182\n513#4,5:1183\n*S KotlinDebug\n*F\n+ 1 VpnPlugin.kt\ncom/leadaxe/lxbox/vpn/VpnPlugin\n*L\n361#1:1176,2\n361#1:1178,4\n1149#1:1188\n1149#1:1189,3\n769#1:1182\n769#1:1183,5\n*E\n"})
public final class VpnPlugin implements FlutterPlugin, MethodCallHandler, ActivityAware, ActivityResultListener {
   @NotNull
   public static final VpnPlugin.Companion Companion = new VpnPlugin.Companion(null);
   private MethodChannel methodChannel;
   private EventChannel statusEventChannel;
   @Nullable
   private Pair<Triple<String, String, String>, ? extends Result> pendingTaildropPick;
   @Nullable
   private Triple<String, String, ? extends Result> pendingTaildropSave;
   private Context context;
   @Nullable
   private Activity activity;
   @Nullable
   private EventSink statusSink;
   @Nullable
   private Result pendingVpnResult;
   @NotNull
   private final Handler mainHandler = new Handler(Looper.getMainLooper());
   @NotNull
   private final CoroutineScope pluginScope = CoroutineScopeKt.CoroutineScope(
      SupervisorKt.SupervisorJob(null).plus((CoroutineContext)Dispatchers.getMain())
   );
   @NotNull
   private final CoroutineDispatcher appIconDispatcher = Dispatchers.getIO().limitedParallelism(4);
   @NotNull
   private final BroadcastReceiver statusReceiver = new BroadcastReceiver() {
      public void onReceive(Context ctx, Intent intent) {
         if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "com.leadaxe.lxbox.BROADCAST_STATUS")) {
            String var10000 = intent.getStringExtra("status");
            if (var10000 != null) {
               String name = var10000;
               String error = intent.getStringExtra("error");
               boolean revoked = intent.getBooleanExtra("revoked", false);
               String coreError = intent.getStringExtra("core_error");
               Log.d(
                  "VpnPlugin",
                  "[vpn] plugin.statusReceiver.onReceive name="
                     + name
                     + (error != null ? " error=" + error : "")
                     + (revoked ? " revoked=true" : "")
                     + " sink="
                     + (VpnPlugin.this.statusSink != null)
               );
               TunnelState.Wire var11 = BgEvents.INSTANCE.wireOf(intent);
               if (var11 != null) {
                  TunnelState.Wire var7 = var11;
                  VpnPlugin var8 = VpnPlugin.this;
                  int $i$a$_let_VpnPlugin$statusReceiver$1$onReceive$1_1_133_0 = 0;
                  var8.applyTunnelWire(var7);
               }

               VpnPlugin.this.mainHandler.post(() -> onReceive$lambda$1(name, error, revoked, coreError, VpnPlugin.this, VpnPlugin.this));
            }
         }
      }

      private static final void onReceive$lambda$1(String $name, String $error, boolean $revoked, String $coreError, Object this$0, VpnPlugin this$1) {
         Pair[] var7 = new Pair[]{TuplesKt.to("status", $name)};
         Map event = MapsKt.mutableMapOf(var7);
         if ($error != null) {
            event.put("error", $error);
         }

         if ($revoked) {
            event.put("revoked", true);
         }

         CharSequence var12 = $coreError;
         if (var12 != null && var12.length() != 0) {
            event.put("core_error", $coreError);
         }

         Object var8;
         try {
            int $i$a$_runCatching_VpnPlugin$statusReceiver$1$onReceive$2$1_1_146_0 = 0;
            EventSink var10000 = this$1.statusSink;
            Unit var14;
            if (var10000 != null) {
               var10000.success(event);
               var14 = Unit.INSTANCE;
            } else {
               var14 = null;
            }

            var8 = KotlinResult.ok(var14);
         } catch (Throwable var11) {
            var8 = KotlinResult.ok(ResultKt.createFailure(var11));
         }

         Throwable var15 = KotlinResult.exceptionOrNull(var8);
         if (var15 != null) {
            var8 = var15;
            int $i$a$_onFailure_VpnPlugin$statusReceiver$1$onReceive$2$2_3_147_0 = 0;
            Log.w("VpnPlugin", "[vpn] statusSink.success failed: " + var8);
         }
      }
   };
   private boolean attached;
   @Nullable
   private Long bgEpoch;
   private boolean attaching;
   private boolean reattachNeeded;
   private int attachFailures;
   @NotNull
   private final LinkedHashMap<String, Map<String, Object>> notificationLabels = new LinkedHashMap<>();
   @NotNull
   private final HashSet<String> listening = new HashSet<>();
   @NotNull
   private final ArrayList<EventChannel> streamChannels = new ArrayList<>();
   @Nullable
   private BinaryMessenger messenger;
   @NotNull
   private static final String TAG = "VpnPlugin";
   @NotNull
   private static final String METHOD_CHANNEL = "com.leadaxe.lxbox/methods";
   @NotNull
   private static final String STATUS_CHANNEL = "com.leadaxe.lxbox/status_events";
   @NotNull
   private static final String CORE_LOG_CHANNEL = "lxbox/coreLog";
   @NotNull
   private static final String CC_STATUS_CHANNEL = "lxbox/cc/status";
   @NotNull
   private static final String CC_OUTBOUNDS_CHANNEL = "lxbox/cc/outbounds";
   @NotNull
   private static final String CC_GROUPS_CHANNEL = "lxbox/cc/groups";
   @NotNull
   private static final String CC_CONNECTIONS_CHANNEL = "lxbox/cc/connections";
   @NotNull
   private static final String CC_DNS_CHANNEL = "lxbox/cc/dns";
   @NotNull
   private static final String CC_TAILSCALE_CHANNEL = "lxbox/cc/tailscale";
   @NotNull
   private static final String CC_TAILSCALE_PING_CHANNEL = "lxbox/cc/tailscale_ping";
   @NotNull
   private static final String CC_CONNECTION_TEST_CHANNEL = "lxbox/cc/connection_test";
   @NotNull
   private static final String CC_STUN_TEST_CHANNEL = "lxbox/cc/stun_test";
   @NotNull
   private static final String CC_NETWORK_QUALITY_CHANNEL = "lxbox/cc/network_quality";
   @NotNull
   private static final String CC_OPENCONNECT_CHANNEL = "lxbox/cc/openconnect";
   @NotNull
   private static final String CC_TAILDROP_INBOX_CHANNEL = "lxbox/cc/taildrop_inbox";
   @NotNull
   private static final List<String> STREAM_CHANNELS;
   private static final int TAILDROP_PICK_CODE = 25;
   private static final int TAILDROP_SAVE_CODE = 26;
   private static final int VPN_REQUEST_CODE = 24;
   @NotNull
   private static final Set<String> REVERSE_METHODS = SetsKt.setOf("assistantCall");
   private static final int ATTACH_RETRIES = 6;
   private static final long ATTACH_RETRY_MS = 500L;
   private static final long ATTACH_RETRY_MAX_MS = 8000L;
   @NotNull
   private static final Set<String> SCREEN_CLIENT_METHODS;
   @NotNull
   private static final Binder uiToken = new Binder();
   @Nullable
   private static VpnPlugin owner;

   /** @deprecated */
   // $VF: synthetic method
   private static void getAppIconDispatcher$annotations() {
   }

   public void onAttachedToEngine(@NotNull FlutterPluginBinding binding) {
      Intrinsics.checkNotNullParameter(binding, "binding");
      Log.d("VpnPlugin", "onAttachedToEngine");
      Context var10001 = binding.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var10001, "getApplicationContext(...)");
      this.context = var10001;
      this.attached = true;
      if (owner != null) {
         VpnPlugin it_1 = owner;
         int $i$a$_let_VpnPlugin$onAttachedToEngine$1_1_191_0 = 0;
         Log.i("VpnPlugin", "[vpn] engine attached while the previous one is still attached — it is superseded");
      }

      owner = this;
      var10001 = this.context;
      if (this.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      BoxApplication.Companion.initialize(var10001);
      this.methodChannel = new MethodChannel(binding.getBinaryMessenger(), "com.leadaxe.lxbox/methods");
      MethodChannel var10000 = this.methodChannel;
      if (this.methodChannel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
         var10000 = null;
      }

      var10000.setMethodCallHandler(this);
      MethodChannel var18 = this.methodChannel;
      if (this.methodChannel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
         var18 = null;
      }

      AutomationBridge.INSTANCE.setBridgeChannel$app_debug(var18);
      var10001 = this.context;
      if (this.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      AutomationBridge.INSTANCE.setAppContext$app_debug(var10001);
      this.statusEventChannel = new EventChannel(binding.getBinaryMessenger(), "com.leadaxe.lxbox/status_events");
      EventChannel var14 = this.statusEventChannel;
      if (this.statusEventChannel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("statusEventChannel");
         var14 = null;
      }

      var14.setStreamHandler(new StreamHandler() {
         public void onListen(Object args, EventSink sink) {
            Log.d("VpnPlugin", "[vpn] statusEventChannel.onListen — sink installed");
            VpnPlugin.this.statusSink = sink;
         }

         public void onCancel(Object args) {
            Log.d("VpnPlugin", "[vpn] statusEventChannel.onCancel — sink cleared");
            VpnPlugin.this.statusSink = null;
         }
      });
      this.messenger = binding.getBinaryMessenger();
      BgClient.INSTANCE.setJournal((p0) -> VpnPlugin.onAttachedToEngine$lambda$1(this, p0));

      for (final String name : STREAM_CHANNELS) {
         EventChannel channel = new EventChannel(binding.getBinaryMessenger(), name);
         channel.setStreamHandler(new StreamHandler() {
            public void onListen(Object args, EventSink sink) {
               VpnPlugin.this.streamListen(name);
            }

            public void onCancel(Object args) {
               VpnPlugin.this.streamCancel(name);
            }
         });
         this.streamChannels.add(channel);
      }

      Log.d("VpnPlugin", "[vpn] onAttachedToEngine: registerReceiver(statusReceiver)");
      VpnPlugin var7 = this;

      Object $this$onAttachedToEngine_u24lambda_u242_2;
      try {
         $this$onAttachedToEngine_u24lambda_u242_2 = var7;
         int $i$a$_runCatching_VpnPlugin$onAttachedToEngine$5_2_239_0 = 0;
         Context var15 = $this$onAttachedToEngine_u24lambda_u242_2.context;
         if ($this$onAttachedToEngine_u24lambda_u242_2.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var15 = null;
         }

         $this$onAttachedToEngine_u24lambda_u242_2 = (VpnPlugin)KotlinResult.ok(
            var15.registerReceiver($this$onAttachedToEngine_u24lambda_u242_2.statusReceiver, new IntentFilter("com.leadaxe.lxbox.BROADCAST_STATUS"), 4)
         );
      } catch (Throwable var6) {
         $this$onAttachedToEngine_u24lambda_u242_2 = (VpnPlugin)KotlinResult.ok(ResultKt.createFailure(var6));
      }

      Throwable var16 = KotlinResult.exceptionOrNull($this$onAttachedToEngine_u24lambda_u242_2);
      if (var16 != null) {
         Throwable var10 = var16;
         int $i$a$_onFailure_VpnPlugin$onAttachedToEngine$6_4_245_0 = 0;
         Log.e("VpnPlugin", "[vpn] registerReceiver(statusReceiver) failed: " + var10);
      }

      this.attachToBg();
   }

   private final void streamListen(String name) {
      this.listening.add(name);
      if (owner == this) {
         Context var10000 = this.context;
         if (this.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10000 = null;
         }

         Context ctx = var10000;
         BgClient.INSTANCE.onLane(() -> VpnPlugin.streamListen$lambda$0($ctx, $name));
      }
   }

   private final void streamCancel(String name) {
      this.listening.remove(name);
      if (owner == this) {
         Context var10000 = this.context;
         if (this.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10000 = null;
         }

         Context ctx = var10000;
         BgClient.INSTANCE.onLane(() -> VpnPlugin.streamCancel$lambda$0($ctx, $name));
      }
   }

   private final void attachToBg() {
      if (owner == this) {
         if (this.attaching) {
            this.reattachNeeded = true;
         } else {
            this.attaching = true;
            this.reattachNeeded = false;
            Context var10000 = this.context;
            if (this.context == null) {
               Intrinsics.throwUninitializedPropertyAccessException("context");
               var10000 = null;
            }

            Context ctx = var10000;
            List streams = CollectionsKt.toList(this.listening);
            Map labels = MapsKt.toMap(this.notificationLabels);
            BgClient.INSTANCE.onLane(() -> VpnPlugin.attachToBg$lambda$0($ctx, $streams, $labels, this));
         }
      }
   }

   private final void attachFinished(boolean connected, TunnelState.Wire wire) {
      this.attaching = false;
      if (this.attached) {
         boolean ok = connected && wire != null;
         if (wire != null) {
            Long seen = this.bgEpoch;
            if (seen != null && seen > wire.getEpoch()) {
               this.reattachNeeded = true;
            }

            this.applyTunnelWire(wire);
         }

         if (this.reattachNeeded) {
            this.attachToBg();
         } else if (!ok) {
            int var6 = this.attachFailures++;
            if (this.attachFailures > 6) {
               Log.e("VpnPlugin", "[bg] cannot attach to the service process — giving up after 6 retries");
               return;
            }

            long delay = RangesKt.coerceAtMost(500L << this.attachFailures - 1, 8000L);
            Log.w("VpnPlugin", "[bg] attach failed (connected=" + connected + ") — retry " + this.attachFailures + " in " + delay + "ms");
            this.mainHandler.postDelayed(() -> VpnPlugin.attachFinished$lambda$0(this), delay);
         } else {
            this.attachFailures = 0;
         }
      }
   }

   private final void onBgLost() {
      if (this.attached && owner == this) {
         Log.i("VpnPlugin", "[bg] event channel ended — re-attaching to the service process");
         this.attachToBg();
      }
   }

   private final void onFrame(String stream, byte[] payload) {
      if (Intrinsics.areEqual(stream, "!call")) {
         this.reverseCall(payload);
      } else if (!Intrinsics.areEqual(stream, "!automation")) {
         if (this.listening.contains(stream)) {
            if (this.messenger != null) {
               BinaryMessenger out = this.messenger;
               VpnPlugin var22 = this;

               try {
                  VpnPlugin $this$onFrame_u24lambda_u242_5 = var22;
                  int $i$a$_runCatching_VpnPlugin$onFrame$1_5_369_0 = 0;
                  ByteBuffer var32 = ByteBuffer.allocateDirect(payload.length);
                  int $i$a$_apply_VpnPlugin$onFrame$1$1_6_370_5 = 0;
                  var32.put(payload);
                  Unit var35 = Unit.INSTANCE;
                  out.send(stream, var32);
                  $this$onFrame_u24lambda_u242_5 = (VpnPlugin)KotlinResult.ok(Unit.INSTANCE);
               } catch (Throwable var20) {
                  Object var23 = KotlinResult.ok(ResultKt.createFailure(var20));
               }
            }
         }
      } else {
         VpnPlugin var5 = this;

         Object $this$onFrame_u24lambda_u240_1;
         try {
            $this$onFrame_u24lambda_u240_1 = var5;
            int $i$a$_runCatching_VpnPlugin$onFrame$m$1_1_358_0 = 0;
            Object var8 = BgCodec.INSTANCE.decode(payload);
            $this$onFrame_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(var8 instanceof Map ? (Map)var8 : null);
         } catch (Throwable var19) {
            $this$onFrame_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(ResultKt.createFailure(var19));
         }

         Map var10000 = (Map)(KotlinResult.isFailure($this$onFrame_u24lambda_u240_1) ? null : $this$onFrame_u24lambda_u240_1);
         if (var10000 != null) {
            Map m = var10000;
            $this$onFrame_u24lambda_u240_1 = (VpnPlugin)m.get("name");
            String var37 = $this$onFrame_u24lambda_u240_1 instanceof String ? (String)$this$onFrame_u24lambda_u240_1 : null;
            if (($this$onFrame_u24lambda_u240_1 instanceof String ? (String)$this$onFrame_u24lambda_u240_1 : null) != null) {
               String name = var37;
               $this$onFrame_u24lambda_u240_1 = (VpnPlugin)m.get("args");
               var10000 = $this$onFrame_u24lambda_u240_1 instanceof Map ? (Map)$this$onFrame_u24lambda_u240_1 : null;
               if (($this$onFrame_u24lambda_u240_1 instanceof Map ? (Map)$this$onFrame_u24lambda_u240_1 : null) == null) {
                  var10000 = MapsKt.emptyMap();
               }

               $this$onFrame_u24lambda_u240_1 = var10000.entrySet();
               int $i$f$associate_2_361 = 0;
               int capacity_2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$onFrame_u24lambda_u240_1, 10)), 16);
               Map destination_3 = new LinkedHashMap(capacity_2);
               int $i$f$associateTo_3_1177 = 0;

               for (Object element_3 : $this$onFrame_u24lambda_u240_1) {
                  Entry var15 = (Entry)element_3;
                  int $i$a$_associate_VpnPlugin$onFrame$args$1_4_1179_0 = 0;
                  Object k_4 = var15.getKey();
                  Object v_4 = var15.getValue();
                  Pair var36 = TuplesKt.to(String.valueOf(k_4), v_4);
                  destination_3.put(var36.getFirst(), var36.getSecond());
               }

               AutomationBridge.INSTANCE.handleAutomationAction(name, destination_3);
            }
         }
      }
   }

   private final void reverseCall(byte[] payload) {
      VpnPlugin var4 = this;

      Object $this$reverseCall_u24lambda_u240_1;
      try {
         $this$reverseCall_u24lambda_u240_1 = var4;
         int $i$a$_runCatching_VpnPlugin$reverseCall$m$1_1_379_0 = 0;
         Object var7 = BgCodec.INSTANCE.decode(payload);
         $this$reverseCall_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(var7 instanceof Map ? (Map)var7 : null);
      } catch (Throwable var12) {
         $this$reverseCall_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(ResultKt.createFailure(var12));
      }

      Map var10000 = (Map)(KotlinResult.isFailure($this$reverseCall_u24lambda_u240_1) ? null : $this$reverseCall_u24lambda_u240_1);
      if (var10000 != null) {
         Map m = var10000;
         final Context ctx = (Context)m.get("id");
         Number var21 = (Number)ctx instanceof Number ? (Number)ctx : null;
         if (((Number)ctx instanceof Number ? (Number)ctx : null) != null) {
            final long id = var21.longValue();
            Object var17 = m.get("method");
            String var22 = var17 instanceof String ? (String)var17 : null;
            if ((var17 instanceof String ? (String)var17 : null) != null) {
               $this$reverseCall_u24lambda_u240_1 = var22;
               Context var23 = this.context;
               if (this.context == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("context");
                  var23 = null;
               }

               ctx = var23;
               BgClient.INSTANCE.onLane(() -> VpnPlugin.reverseCall$lambda$2($ctx, $id));
               if (!REVERSE_METHODS.contains($this$reverseCall_u24lambda_u240_1)) {
                  reverseCall$reply$default(ctx, id, "missing", null, null, null, 56, null);
               } else {
                  var17 = this;

                  Object $this$reverseCall_u24lambda_u243_2;
                  try {
                     $this$reverseCall_u24lambda_u243_2 = (VpnPlugin)var17;
                     int $i$a$_runCatching_VpnPlugin$reverseCall$2_2_397_0 = 0;
                     MethodChannel var24 = $this$reverseCall_u24lambda_u243_2.methodChannel;
                     if ($this$reverseCall_u24lambda_u243_2.methodChannel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
                        var24 = null;
                     }

                     var24.invokeMethod((String)$this$reverseCall_u24lambda_u240_1, m.get("args"), new Result() {
                        public void success(Object result) {
                           VpnPlugin.reverseCall$reply$default(ctx, id, "ok", result, null, null, 48, null);
                        }

                        public void error(String errorCode, String errorMessage, Object errorDetails) {
                           Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                           VpnPlugin.reverseCall$reply$default(ctx, id, "error", null, errorCode, errorMessage, 8, null);
                        }

                        public void notImplemented() {
                           VpnPlugin.reverseCall$reply$default(ctx, id, "missing", null, null, null, 56, null);
                        }
                     });
                     $this$reverseCall_u24lambda_u243_2 = (VpnPlugin)KotlinResult.ok(Unit.INSTANCE);
                  } catch (Throwable var11) {
                     $this$reverseCall_u24lambda_u243_2 = (VpnPlugin)KotlinResult.ok(ResultKt.createFailure(var11));
                  }

                  Throwable var25 = KotlinResult.exceptionOrNull($this$reverseCall_u24lambda_u243_2);
                  if (var25 != null) {
                     Throwable var20 = var25;
                     int $i$a$_onFailure_VpnPlugin$reverseCall$3_4_404_0 = 0;
                     Log.w("VpnPlugin", "[bg] reverse call " + $this$reverseCall_u24lambda_u240_1 + " failed: " + var20.getClass().getSimpleName());
                     reverseCall$reply$default(ctx, id, "missing", null, null, null, 56, null);
                  }
               }
            }
         }
      }
   }

   private final TunnelState.Wire fetchTunnelWire() {
      VpnPlugin var1 = this;

      Object $this$fetchTunnelWire_u24lambda_u240_1;
      try {
         $this$fetchTunnelWire_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_VpnPlugin$fetchTunnelWire$1_1_411_0 = 0;
         Context var10001 = $this$fetchTunnelWire_u24lambda_u240_1.context;
         if ($this$fetchTunnelWire_u24lambda_u240_1.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10001 = null;
         }

         Object var4 = BgClient.call$default(BgClient.INSTANCE, var10001, "tunnelSnapshot", null, 4, null);
         Map var10000 = var4 instanceof Map ? (Map)var4 : null;
         TunnelState.Wire var9;
         if ((var4 instanceof Map ? (Map)var4 : null) != null) {
            Map it_2 = var10000;
            int $i$a$_let_VpnPlugin$fetchTunnelWire$1$1_2_412_1 = 0;
            var9 = BgEvents.INSTANCE.wireOf(it_2);
         } else {
            var9 = null;
         }

         $this$fetchTunnelWire_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(var9);
      } catch (Throwable var7) {
         $this$fetchTunnelWire_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(ResultKt.createFailure(var7));
      }

      return (TunnelState.Wire)(KotlinResult.isFailure($this$fetchTunnelWire_u24lambda_u240_1) ? null : $this$fetchTunnelWire_u24lambda_u240_1);
   }

   private final void applyTunnelWire(TunnelState.Wire w) {
      boolean accepted = TunnelState.INSTANCE.acceptMirror$app_debug(w);
      Long prev = this.bgEpoch;
      if (prev == null || w.getEpoch() > prev) {
         this.bgEpoch = w.getEpoch();
      }

      if (accepted && prev != null && w.getEpoch() > prev && !this.attaching) {
         Log.i("VpnPlugin", "[bg] service process restarted — re-attaching");
         this.attachToBg();
      }
   }

   private final void toBg(MethodCall call, Result result, boolean long_) {
      BgClient var10000 = BgClient.INSTANCE;
      Context var10001 = this.context;
      if (this.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      String var10002 = call.method;
      Intrinsics.checkNotNullExpressionValue(call.method, "method");
      var10000.forward(var10001, var10002, call.arguments, result, long_);
   }

   // $VF: synthetic method
   static void toBg$default(VpnPlugin var0, MethodCall var1, Result var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      var0.toBg(var1, var2, var3);
   }

   private final String mimeOfName(String name) {
      String var3 = StringsKt.substringAfterLast(name, '.', "");
      Locale var10000 = Locale.ROOT;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      String var4 = var3.toLowerCase(var10000);
      Intrinsics.checkNotNullExpressionValue(var4, "toLowerCase(...)");
      String ext = var4;
      String var5 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext);
      if (var5 == null) {
         var5 = "application/octet-stream";
      }

      return var5;
   }

   public void onDetachedFromEngine(@NotNull FlutterPluginBinding binding) {
      Intrinsics.checkNotNullParameter(binding, "binding");
      boolean owned = owner == this;
      Log.d("VpnPlugin", "[vpn] onDetachedFromEngine: unregisterReceiver(statusReceiver) owner=" + owned);
      this.attached = false;
      this.attaching = false;
      MethodChannel var10000 = this.methodChannel;
      if (this.methodChannel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
         var10000 = null;
      }

      var10000.setMethodCallHandler(null);
      EventChannel var12 = this.statusEventChannel;
      if (this.statusEventChannel == null) {
         Intrinsics.throwUninitializedPropertyAccessException("statusEventChannel");
         var12 = null;
      }

      var12.setStreamHandler(null);
      Iterator var13 = this.streamChannels.iterator();
      Intrinsics.checkNotNullExpressionValue(var13, "iterator(...)");
      Iterator ctx = var13;

      while (ctx.hasNext()) {
         Object var14 = ctx.next();
         Intrinsics.checkNotNullExpressionValue(var14, "next(...)");
         EventChannel channel = (EventChannel)var14;
         channel.setStreamHandler(null);
      }

      this.streamChannels.clear();
      this.listening.clear();
      this.messenger = null;
      this.statusSink = null;
      VpnPlugin var7 = this;

      try {
         VpnPlugin $this$onDetachedFromEngine_u24lambda_u240_1 = var7;
         int $i$a$_runCatching_VpnPlugin$onDetachedFromEngine$1_1_452_0 = 0;
         Context var15 = $this$onDetachedFromEngine_u24lambda_u240_1.context;
         if ($this$onDetachedFromEngine_u24lambda_u240_1.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var15 = null;
         }

         var15.unregisterReceiver($this$onDetachedFromEngine_u24lambda_u240_1.statusReceiver);
         Object var11 = KotlinResult.ok(Unit.INSTANCE);
      } catch (Throwable var6) {
         Object var9 = KotlinResult.ok(ResultKt.createFailure(var6));
      }

      CoroutineScopeKt.cancel(this.pluginScope, null);
      if (owned) {
         owner = null;
         BgClient.INSTANCE.setJournal(null);
         AutomationBridge.INSTANCE.setBridgeChannel$app_debug(null);
         AutomationBridge.INSTANCE.setAppContext$app_debug(null);
         BgClient.INSTANCE.disconnect();
         Context var16 = this.context;
         if (this.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var16 = null;
         }

         Context ctxx = var16;
         BgClient.INSTANCE.onLane(() -> VpnPlugin.onDetachedFromEngine$lambda$1($ctx));
      }
   }

   public void onMethodCall(@NotNull MethodCall call, @NotNull final Result result) {
      Object var101 = null;
      Object var68 = null;
      Object var70 = null;
      Object var99 = null;
      Intrinsics.checkNotNullParameter(call, "call");
      Intrinsics.checkNotNullParameter(result, "result");
      Log.d("VpnPlugin", "onMethodCall: " + call.method);
      if (owner != this && SCREEN_CLIENT_METHODS.contains(call.method)) {
         Log.i("VpnPlugin", "[vpn] " + call.method + " from a superseded engine — ignored");
         result.success(true);
      } else {
         if (Intrinsics.areEqual(call.method, "setNotificationTitle") || Intrinsics.areEqual(call.method, "setNotificationText")) {
            Map var3 = this.notificationLabels;
            String tag = call.method;
            Object peerId = call.arguments;
            peerId = peerId instanceof Map ? (Map)peerId : null;
            var3.put(tag, peerId);
         }

         label805: {
            label806: {
               String var20 = call.method;
               if (var20 != null) {
                  switch (var20.hashCode()) {
                     case -2106266459:
                        if (var20.equals("ccGetUrlViaOutbound")) {
                           break label806;
                        }
                        break;
                     case -2092487236:
                        if (var20.equals("deleteLegacyPrefs")) {
                           break label805;
                        }
                        break;
                     case -2023879581:
                        if (var20.equals("ccStartOpenConnectCallback")) {
                           break label806;
                        }
                        break;
                     case -1991412963:
                        if (var20.equals("ccCancelOpenConnectChallenge")) {
                           break label806;
                        }
                        break;
                     case -1988170738:
                        if (var20.equals("openAppDetailsSettings")) {
                           result.success(openSystemSettings$default(this, "android.settings.APPLICATION_DETAILS_SETTINGS", true, null, 4, null));
                           return;
                        }
                        break;
                     case -1940377014:
                        if (var20.equals("ccTaildropDelete")) {
                           break label806;
                        }
                        break;
                     case -1913642710:
                        if (var20.equals("showToast")) {
                           String var100 = (String)call.argument("msg");
                           if (var100 == null) {
                              var100 = "";
                           }

                           String msg;
                           label556: {
                              msg = var100;
                              String var46 = (String)call.argument("duration");
                              if (var46 != null) {
                                 switch (var46.hashCode()) {
                                    case 3327612:
                                       if (var46.equals("long")) {
                                          var101 = 1;
                                          break label556;
                                       }
                                 }
                              }

                              var101 = 0;
                           }

                           int duration = (Integer)var101;
                           this.mainHandler.post(() -> VpnPlugin.onMethodCall$lambda$8(this));
                           result.success(true);
                           return;
                        }
                        break;
                     case -1896347160:
                        if (var20.equals("setAutomationEnabled")) {
                           break label805;
                        }
                        break;
                     case -1884344942:
                        if (var20.equals("stopVPN")) {
                           break label806;
                        }
                        break;
                     case -1882510806:
                        if (var20.equals("ccStopTailscalePing")) {
                           break label805;
                        }
                        break;
                     case -1880925233:
                        if (var20.equals("setAllowBypass")) {
                           break label805;
                        }
                        break;
                     case -1829195342:
                        if (var20.equals("ccStopConnectionTest")) {
                           break label805;
                        }
                        break;
                     case -1778936704:
                        if (var20.equals("ccSetImpair")) {
                           break label806;
                        }
                        break;
                     case -1776003832:
                        if (var20.equals("assistantCheckExit")) {
                           break label806;
                        }
                        break;
                     case -1663278634:
                        if (var20.equals("ccGetTailscaleStatus")) {
                           break label806;
                        }
                        break;
                     case -1616970678:
                        if (var20.equals("ccGetGroups")) {
                           break label806;
                        }
                        break;
                     case -1581955413:
                        if (var20.equals("ccGetRunningConfig")) {
                           break label806;
                        }
                        break;
                     case -1492011024:
                        if (var20.equals("isForeignVpnActive")) {
                           break label805;
                        }
                        break;
                     case -1411228779:
                        if (var20.equals("setNotificationSend")) {
                           break label805;
                        }
                        break;
                     case -1411214321:
                        if (var20.equals("setNotificationStop")) {
                           break label805;
                        }
                        break;
                     case -1411198662:
                        if (var20.equals("setNotificationText")) {
                           break label805;
                        }
                        break;
                     case -1378145241:
                        if (var20.equals("forceStopVPN")) {
                           break label805;
                        }
                        break;
                     case -1367017263:
                        if (var20.equals("probeUrlTest")) {
                           break label806;
                        }
                        break;
                     case -1362842575:
                        if (var20.equals("ccUrlTestOutbound")) {
                           break label806;
                        }
                        break;
                     case -1349178677:
                        if (var20.equals("startVpnHeadless")) {
                           break label805;
                        }
                        break;
                     case -1341676322:
                        if (var20.equals("ccUrlTestGroup")) {
                           break label806;
                        }
                        break;
                     case -1259821342:
                        if (var20.equals("ccTaildropMarkRead")) {
                           break label806;
                        }
                        break;
                     case -1244798987:
                        if (var20.equals("ccScheduleImpair")) {
                           break label806;
                        }
                        break;
                     case -1235701892:
                        if (var20.equals("ccGetWireGuardStatus")) {
                           break label806;
                        }
                        break;
                     case -1194714370:
                        if (var20.equals("getBgExitJournal")) {
                           Context var104 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var104 = null;
                           }

                           result.success(ExitMarks.INSTANCE.readBgJournal(var104));
                           return;
                        }
                        break;
                     case -1134003842:
                        if (var20.equals("getCoreLogsVerbose")) {
                           break label805;
                        }
                        break;
                     case -1124340782:
                        if (var20.equals("probeStop")) {
                           break label806;
                        }
                        break;
                     case -1105371727:
                        if (var20.equals("setAutoStart")) {
                           break label805;
                        }
                        break;
                     case -1084304566:
                        if (var20.equals("ccStartTailscaleStatus")) {
                           break label805;
                        }
                        break;
                     case -1028244628:
                        if (var20.equals("ccTakeOpenConnectOpenRequest")) {
                           String tag = UiLaunchRequests.INSTANCE.getOpenConnectOpenRequest();
                           UiLaunchRequests.INSTANCE.setOpenConnectOpenRequest(null);
                           result.success(tag);
                           return;
                        }
                        break;
                     case -1015514981:
                        if (var20.equals("ccResumeClients")) {
                           break label805;
                        }
                        break;
                     case -1011068552:
                        if (var20.equals("setMemoryLimit")) {
                           break label805;
                        }
                        break;
                     case -1002086491:
                        if (var20.equals("setAppFunctionsEnabled")) {
                           break label805;
                        }
                        break;
                     case -912003314:
                        if (var20.equals("ccStopStunTest")) {
                           break label805;
                        }
                        break;
                     case -887015073:
                        if (var20.equals("ccTaildropPickAndSend")) {
                           String var94 = (String)call.argument("tag");
                           if (var94 == null) {
                              var94 = "";
                           }

                           String tag = var94;
                           var94 = (String)call.argument("peer_id");
                           if (var94 == null) {
                              var94 = "";
                           }

                           String peerId = var94;
                           var94 = (String)call.argument("peer_name");
                           if (var94 == null) {
                              var94 = "";
                           }

                           String peerName = var94;
                           Activity act = this.activity;
                           if (act == null) {
                              Pair[] var55 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", "no activity")};
                              result.success(MapsKt.mapOf(var55));
                           } else {
                              label543: {
                                 if (this.pendingTaildropPick != null) {
                                    Result var97 = (Result)this.pendingTaildropPick.getSecond();
                                    if (var97 != null) {
                                       var97.success(MapsKt.mapOf(TuplesKt.to("status", "cancelled")));
                                       break label543;
                                    }
                                 }

                                 var94 = null;
                              }

                              this.pendingTaildropPick = TuplesKt.to(new Triple(tag, peerId, peerName), result);
                              Intent var59 = new Intent("android.intent.action.OPEN_DOCUMENT");
                              int $i$a$_apply_VpnPlugin$onMethodCall$open$1_9_826_0 = 0;
                              var59.addCategory("android.intent.category.OPENABLE");
                              var59.setType("*/*");
                              var59.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                              Intent open = var59;
                              VpnPlugin var63 = this;

                              try {
                                 VpnPlugin $this$onMethodCall_u24lambda_u2413_10 = var63;
                                 int $i$a$_runCatching_VpnPlugin$onMethodCall$started$1_10_831_0 = 0;
                                 act.startActivityForResult(open, 25);
                                 var68 = KotlinResult.ok(Unit.INSTANCE);
                              } catch (Throwable var18) {
                                 var68 = KotlinResult.ok(ResultKt.createFailure(var18));
                              }

                              label537: {
                                 if (!KotlinResult.isSuccess(var68)) {
                                    var63 = this;

                                    try {
                                       VpnPlugin $this$onMethodCall_u24lambda_u2414_11 = var63;
                                       int $i$a$_runCatching_VpnPlugin$onMethodCall$started$2_11_832_0 = 0;
                                       Intent var75 = new Intent("android.intent.action.GET_CONTENT");
                                       int $i$a$_apply_VpnPlugin$onMethodCall$started$2$get$1_12_834_11 = 0;
                                       var75.addCategory("android.intent.category.OPENABLE");
                                       var75.setType("*/*");
                                       var75.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                       act.startActivityForResult(var75, 25);
                                       var70 = KotlinResult.ok(Unit.INSTANCE);
                                    } catch (Throwable var17) {
                                       var70 = KotlinResult.ok(ResultKt.createFailure(var17));
                                    }

                                    if (!KotlinResult.isSuccess(var70)) {
                                       var99 = false;
                                       break label537;
                                    }
                                 }

                                 var99 = true;
                              }

                              boolean started = (Boolean)var99;
                              if (!started) {
                                 this.pendingTaildropPick = null;
                                 Pair[] var65 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", "no file picker")};
                                 result.success(MapsKt.mapOf(var65));
                                 return;
                              }
                           }

                           return;
                        }
                        break;
                     case -857321412:
                        if (var20.equals("probeStunTest")) {
                           break label806;
                        }
                        break;
                     case -815977814:
                        if (var20.equals("ccStopTailscaleStatus")) {
                           break label805;
                        }
                        break;
                     case -813522974:
                        if (var20.equals("taildropBuildServiceFile")) {
                           break label805;
                        }
                        break;
                     case -797370389:
                        if (var20.equals("setNotificationTitle")) {
                           break label805;
                        }
                        break;
                     case -781886561:
                        if (var20.equals("ccTakeTaildropOpenRequest")) {
                           String tag = UiLaunchRequests.INSTANCE.getTaildropOpenRequest();
                           UiLaunchRequests.INSTANCE.setTaildropOpenRequest(null);
                           result.success(tag);
                           return;
                        }
                        break;
                     case -727889149:
                        if (var20.equals("getCoreVersion")) {
                           break label806;
                        }
                        break;
                     case -677135506:
                        if (var20.equals("getNotificationRestart")) {
                           break label805;
                        }
                        break;
                     case -653042061:
                        if (var20.equals("ccConnectProfiler")) {
                           break label805;
                        }
                        break;
                     case -538451675:
                        if (var20.equals("ccStopTaildropInbox")) {
                           break label805;
                        }
                        break;
                     case -533039170:
                        if (var20.equals("getCurrentSessionAllowBypass")) {
                           break label805;
                        }
                        break;
                     case -515383278:
                        if (var20.equals("ccGetPool")) {
                           break label806;
                        }
                        break;
                     case -508889841:
                        if (var20.equals("ccTailscaleLogin")) {
                           break label806;
                        }
                        break;
                     case -494839150:
                        if (var20.equals("probeStart")) {
                           break label806;
                        }
                        break;
                     case -458329677:
                        if (var20.equals("openBatteryOptimizationSettings")) {
                           result.success(
                              this.openSystemSettings(
                                 "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", true, "android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"
                              )
                           );
                           return;
                        }
                        break;
                     case -440479336:
                        if (var20.equals("ccSetTailscaleExitNode")) {
                           break label806;
                        }
                        break;
                     case -335718984:
                        if (var20.equals("assistantSelectExit")) {
                           break label806;
                        }
                        break;
                     case -335547002:
                        if (var20.equals("ccGetImpairStatus")) {
                           break label806;
                        }
                        break;
                     case -304732884:
                        if (var20.equals("getTunnelUptimeMs")) {
                           break label805;
                        }
                        break;
                     case -213970190:
                        if (var20.equals("setCoreLogsVerbose")) {
                           break label805;
                        }
                        break;
                     case -195704631:
                        if (var20.equals("assistantFindApps")) {
                           break label806;
                        }
                        break;
                     case -195584942:
                        if (var20.equals("setAutomationActiveState")) {
                           break label805;
                        }
                        break;
                     case -187060816:
                        if (var20.equals("getNotificationState")) {
                           Context var103 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var103 = null;
                           }

                           result.success(NotificationTrace.INSTANCE.snapshot(var103));
                           return;
                        }
                        break;
                     case -109189029:
                        if (var20.equals("getAllowBypass")) {
                           break label805;
                        }
                        break;
                     case -72124276:
                        if (var20.equals("ccSelectOutbound")) {
                           break label806;
                        }
                        break;
                     case -36735726:
                        if (var20.equals("ccStartConnectionTest")) {
                           break label805;
                        }
                        break;
                     case 28363046:
                        if (var20.equals("getApplicationExitInfo")) {
                           result.success(this.readApplicationExitInfo());
                           return;
                        }
                        break;
                     case 58035574:
                        if (var20.equals("ccConnectScreen")) {
                           break label805;
                        }
                        break;
                     case 132499081:
                        if (var20.equals("getNotificationSend")) {
                           break label805;
                        }
                        break;
                     case 132513539:
                        if (var20.equals("getNotificationStop")) {
                           break label805;
                        }
                        break;
                     case 136295757:
                        if (var20.equals("ccGetOutbounds")) {
                           break label806;
                        }
                        break;
                     case 195096819:
                        if (var20.equals("setBackgroundMode")) {
                           break label805;
                        }
                        break;
                     case 242576900:
                        if (var20.equals("getAppIcon")) {
                           String var93 = (String)call.argument("packageName");
                           if (var93 == null) {
                              var93 = "";
                           }

                           final String pkg = var93;
                           BuildersKt.launch(
                              this.pluginScope, null, null, (Function2)(new LxSuspendLambda2(null) {
                                 int label;

                                 public final Object invokeSuspend(Object $result) {
                                    Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    Object var10000;
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure($result);
                                          var10000 = (CoroutineContext)VpnPlugin.this.appIconDispatcher;
                                          Function2 var10001 = (Function2)(new LxSuspendLambda2(null) {
                                             int label;

                                             public final Object invokeSuspend(Object $result) {
                                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                   case 0:
                                                      ResultKt.throwOnFailure($result);
                                                      return VpnPlugin.this.encodeAppIcon(pkg);
                                                   default:
                                                      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                             }

                                             public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                return (Continuation<Unit>)(Continuation<?>)this;
                                             }

                                             public final Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                                                return this.invokeSuspend(Unit.INSTANCE);
                                             }
                                          });
                                          Continuation var10002 = (Continuation)this;
                                          this.label = 1;
                                          var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, var10002);
                                          if (var10000 == var3) {
                                             return var3;
                                          }
                                          break;
                                       case 1:
                                          ResultKt.throwOnFailure($result);
                                          var10000 = $result;
                                          break;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    String icon = (String)var10000;
                                    result.success(icon);
                                    return Unit.INSTANCE;
                                 }

                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation<Unit>)(Continuation<?>)this;
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                    return this.invokeSuspend(Unit.INSTANCE);
                                 }
                              }));
                           return;
                        }
                        break;
                     case 242587193:
                        if (var20.equals("getAppInfo")) {
                           String var91 = (String)call.argument("packageName");
                           if (var91 == null) {
                              var91 = "";
                           }

                           final String pkg = var91;
                           Context var92 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var92 = null;
                           }

                           final PackageManager pm = var92.getPackageManager();
                           BuildersKt.launch(
                              this.pluginScope,
                              null,
                              null,
                              (Function2)(
                                 new LxSuspendLambda2(null) {
                                    int label;

                                    public final Object invokeSuspend(Object $result) {
                                       Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                       Object var10000;
                                       switch (this.label) {
                                          case 0:
                                             ResultKt.throwOnFailure($result);
                                             var10000 = (CoroutineContext)Dispatchers.getIO();
                                             Function2 var10001 = (Function2)(
                                                new Function2<CoroutineScope, Continuation<? super kotlin.Result<? extends Map<String, ? extends Object>>>, Object>(
                                                   null
                                                ) {
                                                   int label;

                                                   public final Object invokeSuspend(Object $result) {
                                                      IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                      switch (this.label) {
                                                         case 0:
                                                            ResultKt.throwOnFailure($result);

                                                            ApplicationInfo info;
                                                            try {
                                                               boolean isSystem;
                                                               Pair[] var4;
                                                               String var8;
                                                               label25: {
                                                                  ApplicationInfo var10000 = pm.getApplicationInfo(pkg, 0);
                                                                  Intrinsics.checkNotNullExpressionValue(var10000, "getApplicationInfo(...)");
                                                                  info = var10000;
                                                                  isSystem = (info.flags & 1) != 0;
                                                                  var4 = new Pair[4];
                                                                  var4[0] = TuplesKt.to("packageName", pkg);
                                                                  CharSequence var10003 = pm.getApplicationLabel(info);
                                                                  if (var10003 != null) {
                                                                     var8 = var10003.toString();
                                                                     if (var8 != null) {
                                                                        break label25;
                                                                     }
                                                                  }

                                                                  var8 = pkg;
                                                               }

                                                               var4[1] = TuplesKt.to("appName", var8);
                                                               var4[2] = TuplesKt.to("isSystemApp", Boxing.boxBoolean(isSystem));
                                                               var4[3] = TuplesKt.to("uid", Boxing.boxInt(info.uid));
                                                               info = (ApplicationInfo)KotlinResult.ok(MapsKt.mapOf(var4));
                                                            } catch (NameNotFoundException var5) {
                                                               info = (ApplicationInfo)KotlinResult.ok(
                                                                  MapsKt.mapOf(TuplesKt.to("notFound", Boxing.boxBoolean(true)))
                                                               );
                                                            } catch (Throwable var6) {
                                                               info = (ApplicationInfo)KotlinResult.ok(ResultKt.createFailure(var6));
                                                            }

                                                            return KotlinResult.box(info);
                                                         default:
                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                      }
                                                   }

                                                   public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                      Object impl = null;
                                                      return (Continuation<Unit>)(Continuation<?>)this;
                                                   }

                                                   public final Object invoke(
                                                      CoroutineScope p1, Continuation<? super kotlin.Result<? extends Map<String, ? extends Object>>> p2
                                                   ) {
                                                      return this.invokeSuspend(Unit.INSTANCE);
                                                   }
                                                }
                                             );
                                             Continuation var10002 = (Continuation)this;
                                             this.label = 1;
                                             var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, var10002);
                                             if (var10000 == var8) {
                                                return var8;
                                             }
                                             break;
                                          case 1:
                                             ResultKt.throwOnFailure($result);
                                             var10000 = $result;
                                             break;
                                          default:
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                       }

                                       Object reply = ((kotlin.Result)var10000).unbox-impl();
                                       Result var4 = result;
                                       Result var5 = result;
                                       var10000 = KotlinResult.exceptionOrNull(reply);
                                       if (var10000 == null) {
                                          Map it_1 = (Map)reply;
                                          int $i$a$_fold_VpnPlugin$onMethodCall$9$1_1_694_0 = 0;
                                          var4.success(it_1);
                                       } else {
                                          Throwable it_2 = (Throwable)var10000;
                                          int $i$a$_fold_VpnPlugin$onMethodCall$9$2_2_694_0 = 0;
                                          var5.error("APP_INFO_ERROR", it_2.getMessage(), null);
                                       }

                                       return Unit.INSTANCE;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                       return (Continuation<Unit>)(Continuation<?>)this;
                                    }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                       return this.invokeSuspend(Unit.INSTANCE);
                                    }
                                 }
                              ));
                           return;
                        }
                        break;
                     case 254463165:
                        if (var20.equals("ccCloseConnections")) {
                           break label806;
                        }
                        break;
                     case 256954389:
                        if (var20.equals("setHasTun")) {
                           break label805;
                        }
                        break;
                     case 304685001:
                        if (var20.equals("taildropServiceStats")) {
                           break label805;
                        }
                        break;
                     case 305819242:
                        if (var20.equals("checkConfig")) {
                           break label806;
                        }
                        break;
                     case 341222968:
                        if (var20.equals("getConfig")) {
                           BgClient.INSTANCE.onLane(() -> VpnPlugin.onMethodCall$lambda$1(this));
                           return;
                        }
                        break;
                     case 375437467:
                        if (var20.equals("reloadVPN")) {
                           break label805;
                        }
                        break;
                     case 392067786:
                        if (var20.equals("ccStartTailscalePing")) {
                           break label805;
                        }
                        break;
                     case 412905296:
                        if (var20.equals("getVpnStatus")) {
                           BgClient.INSTANCE.onLane(() -> VpnPlugin.onMethodCall$lambda$4(this, $result));
                           return;
                        }
                        break;
                     case 457367448:
                        if (var20.equals("openNotificationSettings")) {
                           result.success(this.openNotificationSettings());
                           return;
                        }
                        break;
                     case 544802924:
                        if (var20.equals("ccSubmitOpenConnectForm")) {
                           break label806;
                        }
                        break;
                     case 552112324:
                        if (var20.equals("ccTaildropSendBytes")) {
                           break label806;
                        }
                        break;
                     case 562397814:
                        if (var20.equals("ccCloseConnection")) {
                           break label806;
                        }
                        break;
                     case 585909389:
                        if (var20.equals("openVpnSettings")) {
                           result.success(openSystemSettings$default(this, "android.settings.VPN_SETTINGS", false, null, 4, null));
                           return;
                        }
                        break;
                     case 597178746:
                        if (var20.equals("setTaildropTags")) {
                           break label805;
                        }
                        break;
                     case 607149855:
                        if (var20.equals("saveConfig")) {
                           String var90 = (String)call.argument("config");
                           if (var90 == null) {
                              var90 = "";
                           }

                           String config = var90;
                           BgClient.INSTANCE.onLane(() -> VpnPlugin.onMethodCall$lambda$0(this));
                           return;
                        }
                        break;
                     case 635992802:
                        if (var20.equals("setNotificationRestart")) {
                           break label805;
                        }
                        break;
                     case 658803026:
                        if (var20.equals("quitApp")) {
                           result.success(true);
                           long quitStartedAt = SystemClock.elapsedRealtime();
                           Context var89 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var89 = null;
                           }

                           Context ctx = var89;
                           BgClient.INSTANCE.onLane(() -> VpnPlugin.onMethodCall$lambda$5(this));
                           return;
                        }
                        break;
                     case 676506913:
                        if (var20.equals("getAutoRedirect")) {
                           break label805;
                        }
                        break;
                     case 731384284:
                        if (var20.equals("ccTaildropSave")) {
                           String var84 = (String)call.argument("tag");
                           if (var84 == null) {
                              var84 = "";
                           }

                           String tagx = var84;
                           var84 = (String)call.argument("name");
                           if (var84 == null) {
                              var84 = "";
                           }

                           String name = var84;
                           if (VERSION.SDK_INT >= 29) {
                              this.taildropSave(tagx, name, null, result);
                              return;
                           } else if (Intrinsics.areEqual(call.argument("downloads_only"), true)) {
                              Pair[] var42 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", "needs Android 10 or later")};
                              result.success(MapsKt.mapOf(var42));
                              return;
                           } else {
                              Activity act = this.activity;
                              if (act == null) {
                                 Pair[] var48 = new Pair[]{TuplesKt.to("status", "error"), TuplesKt.to("error", "no activity")};
                                 result.success(MapsKt.mapOf(var48));
                              } else {
                                 label523: {
                                    if (this.pendingTaildropSave != null) {
                                       Result var86 = (Result)this.pendingTaildropSave.getThird();
                                       if (var86 != null) {
                                          var86.success(MapsKt.mapOf(TuplesKt.to("status", "cancelled")));
                                          break label523;
                                       }
                                    }

                                    var84 = null;
                                 }

                                 this.pendingTaildropSave = new Triple(tagx, name, result);
                                 Intent var51 = new Intent("android.intent.action.CREATE_DOCUMENT");
                                 int $i$a$_apply_VpnPlugin$onMethodCall$intent$1_5_803_0 = 0;
                                 var51.addCategory("android.intent.category.OPENABLE");
                                 var51.setType(this.mimeOfName(name));
                                 var51.putExtra("android.intent.extra.TITLE", name);
                                 Intent intent = var51;
                                 VpnPlugin var52 = this;

                                 Object $this$onMethodCall_u24lambda_u2410_6;
                                 try {
                                    $this$onMethodCall_u24lambda_u2410_6 = var52;
                                    $i$a$_apply_VpnPlugin$onMethodCall$intent$1_5_803_0 = 0;
                                    act.startActivityForResult(intent, 26);
                                    $this$onMethodCall_u24lambda_u2410_6 = (VpnPlugin)KotlinResult.ok(Unit.INSTANCE);
                                 } catch (Throwable var19) {
                                    $this$onMethodCall_u24lambda_u2410_6 = (VpnPlugin)KotlinResult.ok(ResultKt.createFailure(var19));
                                 }

                                 Throwable var88 = KotlinResult.exceptionOrNull($this$onMethodCall_u24lambda_u2410_6);
                                 if (var88 != null) {
                                    $this$onMethodCall_u24lambda_u2410_6 = var88;
                                    int $i$a$_onFailure_VpnPlugin$onMethodCall$12_8_809_0 = 0;
                                    this.pendingTaildropSave = null;
                                    Pair[] var72 = new Pair[]{TuplesKt.to("status", "error"), null};
                                    String var10004 = ((Throwable)$this$onMethodCall_u24lambda_u2410_6).getMessage();
                                    if (var10004 == null) {
                                       var10004 = "no file picker";
                                    }

                                    var72[1] = TuplesKt.to("error", var10004);
                                    result.success(MapsKt.mapOf(var72));
                                 }

                                 KotlinResult.box($this$onMethodCall_u24lambda_u2410_6);
                              }

                              return;
                           }
                        }
                        break;
                     case 760667652:
                        if (var20.equals("getMemoryLimit")) {
                           break label805;
                        }
                        break;
                     case 766619816:
                        if (var20.equals("ccDisconnectScreen")) {
                           break label805;
                        }
                        break;
                     case 859556038:
                        if (var20.equals("ccClearDnsCache")) {
                           break label806;
                        }
                        break;
                     case 864509765:
                        if (var20.equals("ccStopNetworkQualityTest")) {
                           break label805;
                        }
                        break;
                     case 865791352:
                        if (var20.equals("getLogcatTail")) {
                           Integer var81 = (Integer)call.argument("count");
                           int count = RangesKt.coerceIn(var81 != null ? var81 : 1000, 50, 5000);
                           String var82 = (String)call.argument("level");
                           if (var82 == null) {
                              var82 = "E";
                           }

                           String peerName = var82;
                           int $i$f$filter_1_769 = 0;
                           CharSequence open = peerName;
                           var destination_2 = new StringBuilder();
                           int $i$f$filterTo_2_1182 = 0;
                           int index_2 = 0;

                           for (int var12 = open.length(); index_2 < var12; index_2++) {
                              char element_2 = open.charAt(index_2);
                              int $i$a$_filter_VpnPlugin$onMethodCall$level$1_3_1185_0 = 0;
                              if (Character.isLetter(element_2)) {
                                 destination_2.append(element_2);
                              }
                           }

                           CharSequence var41 = ((StringBuilder)destination_2).toString();
                           if (var41.length() == 0) {
                              $i$f$filter_1_769 = 0;
                              var81 = "E";
                           } else {
                              var81 = (Integer)var41;
                           }

                           String level = (String)var81;
                           result.success(this.readLogcatTail(count, level));
                           return;
                        }
                        break;
                     case 872842201:
                        if (var20.equals("assistantListExits")) {
                           break label806;
                        }
                        break;
                     case 891942317:
                        if (var20.equals("areNotificationsEnabled")) {
                           Context var102 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var102 = null;
                           }

                           result.success(NotificationManagerCompat.from(var102).areNotificationsEnabled());
                           return;
                        }
                        break;
                     case 897682296:
                        if (var20.equals("getKeepOnExit")) {
                           break label805;
                        }
                        break;
                     case 921973846:
                        if (var20.equals("setQuicKnob")) {
                           break label805;
                        }
                        break;
                     case 933344195:
                        if (var20.equals("ccStopOpenConnectCallback")) {
                           break label805;
                        }
                        break;
                     case 977618866:
                        if (var20.equals("ccPauseClients")) {
                           break label805;
                        }
                        break;
                     case 993746858:
                        if (var20.equals("ccSetEndpointEnabled")) {
                           break label806;
                        }
                        break;
                     case 1014171255:
                        if (var20.equals("assistantOverview")) {
                           break label806;
                        }
                        break;
                     case 1017281239:
                        if (var20.equals("setAppLanguage")) {
                           break label805;
                        }
                        break;
                     case 1088930323:
                        if (var20.equals("ccGetEffectiveConfig")) {
                           break label806;
                        }
                        break;
                     case 1106305272:
                        if (var20.equals("ccResyncForReopen")) {
                           break label805;
                        }
                        break;
                     case 1109390098:
                        if (var20.equals("inspectRuleSet")) {
                           break label806;
                        }
                        break;
                     case 1125049580:
                        if (var20.equals("ccStunTest")) {
                           break label806;
                        }
                        break;
                     case 1135249639:
                        if (var20.equals("getBackgroundMode")) {
                           break label805;
                        }
                        break;
                     case 1194765641:
                        if (var20.equals("ccGetGroup")) {
                           break label806;
                        }
                        break;
                     case 1200261949:
                        if (var20.equals("getCoreLogsEnabled")) {
                           break label805;
                        }
                        break;
                     case 1205010369:
                        if (var20.equals("ccGetRules")) {
                           break label806;
                        }
                        break;
                     case 1211478728:
                        if (var20.equals("ccGetOutboundConfig")) {
                           break label806;
                        }
                        break;
                     case 1218404002:
                        if (var20.equals("taildropClipState")) {
                           break label805;
                        }
                        break;
                     case 1218843040:
                        if (var20.equals("pprofProfile")) {
                           break label806;
                        }
                        break;
                     case 1249250783:
                        if (var20.equals("resetNetwork")) {
                           break label805;
                        }
                        break;
                     case 1290239328:
                        if (var20.equals("requestAddTile")) {
                           this.requestAddQuickSettingsTile(result);
                           return;
                        }
                        break;
                     case 1309283271:
                        if (var20.equals("ccTaildropCancelReceiving")) {
                           break label806;
                        }
                        break;
                     case 1316787506:
                        if (var20.equals("startVPN")) {
                           this.startVpn(result);
                           return;
                        }
                        break;
                     case 1343252492:
                        if (var20.equals("getFilesDir")) {
                           Context var10001 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var10001 = null;
                           }

                           result.success(var10001.getFilesDir().getPath());
                           return;
                        }
                        break;
                     case 1364614730:
                        if (var20.equals("probeCancel")) {
                           break label806;
                        }
                        break;
                     case 1404290212:
                        if (var20.equals("ccTailscaleLogout")) {
                           break label806;
                        }
                        break;
                     case 1460818457:
                        if (var20.equals("formatConfig")) {
                           break label806;
                        }
                        break;
                     case 1468461806:
                        if (var20.equals("getAppLanguageState")) {
                           break label805;
                        }
                        break;
                     case 1482991113:
                        if (var20.equals("probeGetUrl")) {
                           break label806;
                        }
                        break;
                     case 1501156273:
                        if (var20.equals("ccConnectionTestOnce")) {
                           break label806;
                        }
                        break;
                     case 1508656924:
                        if (var20.equals("ccGetOpenConnectStatus")) {
                           break label805;
                        }
                        break;
                     case 1587259437:
                        if (var20.equals("setAutoRedirect")) {
                           break label805;
                        }
                        break;
                     case 1639746982:
                        if (var20.equals("assistantAppRoute")) {
                           break label806;
                        }
                        break;
                     case 1640602941:
                        if (var20.equals("getAutoStart")) {
                           break label805;
                        }
                        break;
                     case 1671813508:
                        if (var20.equals("setKeepOnExit")) {
                           break label805;
                        }
                        break;
                     case 1687020869:
                        if (var20.equals("getMemoryInfo")) {
                           break label806;
                        }
                        break;
                     case 1691581733:
                        if (var20.equals("ccDisconnectProfiler")) {
                           break label805;
                        }
                        break;
                     case 1719679170:
                        if (var20.equals("sendAutomationBroadcast")) {
                           String var79 = (String)call.argument("action");
                           if (var79 == null) {
                              var79 = "";
                           }

                           String action = var79;
                           Map var80 = (Map)call.argument("extras");
                           if (var80 == null) {
                              var80 = MapsKt.emptyMap();
                           }

                           Map extras = var80;
                           if (action.length() > 0) {
                              AutomationBridge.INSTANCE.sendAutomationBroadcast(action, extras);
                           }

                           result.success(true);
                           return;
                        }
                        break;
                     case 1730249118:
                        if (var20.equals("isConfigFromOtherVersion")) {
                           BgClient.INSTANCE.onLane(() -> VpnPlugin.onMethodCall$lambda$2(this, $result));
                           return;
                        }
                        break;
                     case 1736126917:
                        if (var20.equals("ccStartTaildropInbox")) {
                           break label805;
                        }
                        break;
                     case 1817412186:
                        if (var20.equals("takeStartAfterRebuild")) {
                           BgClient.INSTANCE.onLane(() -> VpnPlugin.onMethodCall$lambda$3(this, $result));
                           return;
                        }
                        break;
                     case 1842812835:
                        if (var20.equals("ccNetworkQualityTest")) {
                           break label806;
                        }
                        break;
                     case 1865763367:
                        if (var20.equals("ccGetDnsGroups")) {
                           break label806;
                        }
                        break;
                     case 1936005360:
                        if (var20.equals("ccSetStatusFast")) {
                           break label805;
                        }
                        break;
                     case 1951410411:
                        if (var20.equals("ccTaildropInboxSnapshot")) {
                           break label806;
                        }
                        break;
                     case 1971734412:
                        if (var20.equals("ccCancelPing")) {
                           break label805;
                        }
                        break;
                     case 2004739414:
                        if (var20.equals("getInstalledApps")) {
                           Context var78 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var78 = null;
                           }

                           final PackageManager pm = var78.getPackageManager();
                           BuildersKt.launch(
                              this.pluginScope,
                              null,
                              null,
                              (Function2)(
                                 new LxSuspendLambda2(null) {
                                    int label;

                                    // $VF: Handled exception range with multiple entry points by splitting it
                                    // $VF: Duplicated exception handlers to handle obfuscated exceptions
                                    public final Object invokeSuspend(Object $result) {
                                       List var3;
                                       label35: {
                                          Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                          Object var10000;
                                          switch (this.label) {
                                             case 0:
                                                ResultKt.throwOnFailure($result);

                                                try {
                                                   var10000 = (CoroutineContext)Dispatchers.getIO();
                                                   Function2 var10001 = (Function2)(
                                                      new Function2<CoroutineScope, Continuation<? super List<? extends Map<String, ? extends Object>>>, Object>(
                                                         null
                                                      ) {
                                                         int label;

                                                         public final Object invokeSuspend(Object $result) {
                                                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            switch (this.label) {
                                                               case 0:
                                                                  ResultKt.throwOnFailure($result);
                                                                  List var10000 = pm.getInstalledApplications(0);
                                                                  Intrinsics.checkNotNullExpressionValue(var10000, "getInstalledApplications(...)");
                                                                  Iterable var2 = var10000;
                                                                  PackageManager var3 = pm;
                                                                  int $i$f$map_1_632 = 0;
                                                                  var destination_2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
                                                                  int $i$f$mapTo_2_1175 = 0;

                                                                  for (Object item_2 : var2) {
                                                                     ApplicationInfo var10;
                                                                     boolean isSystem_3;
                                                                     Pair[] var13;
                                                                     String var15;
                                                                     label24: {
                                                                        var10 = (ApplicationInfo)item_2;
                                                                        int $i$a$_map_VpnPlugin$onMethodCall$7$apps$1$1_3_1177_0 = 0;
                                                                        isSystem_3 = (var10.flags & 1) != 0;
                                                                        var13 = new Pair[4];
                                                                        var13[0] = TuplesKt.to("packageName", var10.packageName);
                                                                        CharSequence var10003 = var3.getApplicationLabel(var10);
                                                                        if (var10003 != null) {
                                                                           var15 = var10003.toString();
                                                                           if (var15 != null) {
                                                                              break label24;
                                                                           }
                                                                        }

                                                                        var15 = var10.packageName;
                                                                     }

                                                                     var13[1] = TuplesKt.to("appName", var15);
                                                                     var13[2] = TuplesKt.to("isSystemApp", Boxing.boxBoolean(isSystem_3));
                                                                     var13[3] = TuplesKt.to("uid", Boxing.boxInt(var10.uid));
                                                                     destination_2.add(MapsKt.mapOf(var13));
                                                                  }

                                                                  return (List)destination_2;
                                                               default:
                                                                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                            }
                                                         }

                                                         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                                            return (Continuation<Unit>)(Continuation<?>)this;
                                                         }

                                                         public final Object invoke(
                                                            CoroutineScope p1, Continuation<? super List<? extends Map<String, ? extends Object>>> p2
                                                         ) {
                                                            return this.invokeSuspend(Unit.INSTANCE);
                                                         }
                                                      }
                                                   );
                                                   Continuation var10002 = (Continuation)this;
                                                   this.label = 1;
                                                   var10000 = BuildersKt.withContext((CoroutineContext)var10000, var10001, var10002);
                                                } catch (Throwable var7) {
                                                   Log.w("VpnPlugin", "getInstalledApps failed", var7);
                                                   var3 = null;
                                                   break label35;
                                                }

                                                if (var10000 == var5) {
                                                   return var5;
                                                }
                                                break;
                                             case 1:
                                                try {
                                                   ResultKt.throwOnFailure($result);
                                                   var10000 = $result;
                                                   break;
                                                } catch (Throwable var8) {
                                                   Log.w("VpnPlugin", "getInstalledApps failed", var8);
                                                   var3 = null;
                                                   break label35;
                                                }
                                             default:
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }

                                          try {
                                             var3 = (List)var10000;
                                          } catch (Throwable var6) {
                                             Log.w("VpnPlugin", "getInstalledApps failed", var6);
                                             var3 = null;
                                          }
                                       }

                                       if (var3 != null) {
                                          result.success(var3);
                                       } else {
                                          result.error("INSTALLED_APPS_ERROR", "getInstalledApps failed", null);
                                       }

                                       return Unit.INSTANCE;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                       return (Continuation<Unit>)(Continuation<?>)this;
                                    }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                       return this.invokeSuspend(Unit.INSTANCE);
                                    }
                                 }
                              ));
                           return;
                        }
                        break;
                     case 2020934725:
                        if (var20.equals("assistantCheckUrl")) {
                           break label806;
                        }
                        break;
                     case 2079768210:
                        if (var20.equals("isIgnoringBatteryOptimizations")) {
                           Context var10000 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var10000 = null;
                           }

                           Object var77 = var10000.getSystemService("power");
                           Intrinsics.checkNotNull(var77, "null cannot be cast to non-null type android.os.PowerManager");
                           PowerManager pm = (PowerManager)var77;
                           Context var10002 = this.context;
                           if (this.context == null) {
                              Intrinsics.throwUninitializedPropertyAccessException("context");
                              var10002 = null;
                           }

                           result.success(pm.isIgnoringBatteryOptimizations(var10002.getPackageName()));
                           return;
                        }
                        break;
                     case 2120295601:
                        if (var20.equals("setCoreLogsEnabled")) {
                           break label805;
                        }
                  }
               }

               result.notImplemented();
               return;
            }

            this.toBg(call, result, true);
            return;
         }

         toBg$default(this, call, result, false, 4, null);
      }
   }

   private final List<Map<String, Object>> readApplicationExitInfo() {
      VpnPlugin var1 = this;

      Object $this$readApplicationExitInfo_u24lambda_u240_1;
      try {
         $this$readApplicationExitInfo_u24lambda_u240_1 = var1;
         int $i$a$_runCatching_VpnPlugin$readApplicationExitInfo$1_1_866_0 = 0;
         Context var10001 = $this$readApplicationExitInfo_u24lambda_u240_1.context;
         if ($this$readApplicationExitInfo_u24lambda_u240_1.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10001 = null;
         }

         $this$readApplicationExitInfo_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(ExitMarks.INSTANCE.readExitInfo(var10001));
      } catch (Throwable var4) {
         $this$readApplicationExitInfo_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(ResultKt.createFailure(var4));
      }

      List var7 = CollectionsKt.emptyList();
      return (List<Map<String, Object>>)(
         KotlinResult.isFailure($this$readApplicationExitInfo_u24lambda_u240_1) ? var7 : $this$readApplicationExitInfo_u24lambda_u240_1
      );
   }

   private final String readLogcatTail(int count, String level) {
      VpnPlugin var3 = this;

      Object $this$readLogcatTail_u24lambda_u240_1;
      try {
         $this$readLogcatTail_u24lambda_u240_1 = var3;
         int $i$a$_runCatching_VpnPlugin$readLogcatTail$1_1_872_0 = 0;
         String[] var6 = new String[]{"logcat", "-d", "-t", String.valueOf(count), "*:" + level};
         Process proc_1 = new ProcessBuilder(var6).redirectErrorStream(true).start();
         InputStream var10000 = proc_1.getInputStream();
         Intrinsics.checkNotNullExpressionValue(var10000, "getInputStream(...)");
         InputStream var8 = var10000;
         Charset var9 = Charsets.UTF_8;
         Reader var10 = new InputStreamReader(var8, var9);
         short var11 = 8192;
         String out_1 = TextStreamsKt.readText(var10 instanceof BufferedReader ? (BufferedReader)var10 : new BufferedReader(var10, var11));
         proc_1.waitFor(2L, TimeUnit.SECONDS);
         $this$readLogcatTail_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(out_1);
      } catch (Throwable var12) {
         $this$readLogcatTail_u24lambda_u240_1 = (VpnPlugin)KotlinResult.ok(ResultKt.createFailure(var12));
      }

      Throwable var17 = KotlinResult.exceptionOrNull($this$readLogcatTail_u24lambda_u240_1);
      if (var17 == null) {
         var17 = (Throwable)$this$readLogcatTail_u24lambda_u240_1;
      } else {
         $this$readLogcatTail_u24lambda_u240_1 = var17;
         int $i$a$_getOrElse_VpnPlugin$readLogcatTail$2_2_879_0 = 0;
         Log.w("VpnPlugin", "logcat tail failed: " + ((Throwable)$this$readLogcatTail_u24lambda_u240_1).getMessage());
         var17 = "";
      }

      return (String)var17;
   }

   private final boolean openSystemSettings(String primaryAction, boolean primaryWithPackage, String fallbackAction) {
      Activity act = this.activity;
      Context var10000;
      if (act != null) {
         var10000 = (Context)act;
      } else {
         var10000 = this.context;
         if (this.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10000 = null;
         }
      }

      Context launchCtx = var10000;
      boolean useNewTask = act == null;
      return openSystemSettings$tryLaunch(launchCtx, this, useNewTask, primaryAction, primaryWithPackage)
         ? true
         : fallbackAction != null && openSystemSettings$tryLaunch(launchCtx, this, useNewTask, fallbackAction, openSystemSettings$needsPackage(fallbackAction));
   }

   // $VF: synthetic method
   static boolean openSystemSettings$default(VpnPlugin var0, String var1, boolean var2, String var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      return var0.openSystemSettings(var1, var2, var3);
   }

   private final boolean openNotificationSettings() {
      Object var9 = null;
      Activity act = this.activity;
      Context var10000;
      if (act != null) {
         var10000 = (Context)act;
      } else {
         var10000 = this.context;
         if (this.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10000 = null;
         }
      }

      Context launchCtx = var10000;
      boolean useNewTask = act == null;
      Intent var5 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
      int $i$a$_apply_VpnPlugin$openNotificationSettings$intent$1_1_934_0 = 0;
      Context var10002 = this.context;
      if (this.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10002 = null;
      }

      var5.putExtra("android.provider.extra.APP_PACKAGE", var10002.getPackageName());
      if (useNewTask) {
         var5.addFlags(268435456);
      }

      Intent intent = var5;

      try {
         launchCtx.startActivity(intent);
         var9 = true;
      } catch (Exception var8) {
         var9 = openSystemSettings$default(this, "android.settings.APPLICATION_DETAILS_SETTINGS", true, null, 4, null);
      }

      return (Boolean)var9;
   }

   private final void requestAddQuickSettingsTile(Result result) {
      if (VERSION.SDK_INT < 33) {
         result.success("unsupported");
      } else {
         Activity act = this.activity;
         if (act == null) {
            result.success("no_activity");
         } else {
            try {
               StatusBarManager sbm = (StatusBarManager)act.getSystemService(StatusBarManager.class);
               if (sbm == null) {
                  result.success("error: status_bar_unavailable");
                  return;
               }

               ComponentName var10000;
               Context var10002 = this.context;
               if (this.context == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("context");
                  var10002 = null;
               }

               var10000 = new ComponentName(var10002, LxBoxTileService.class);
               ComponentName component = var10000;
               Context var8 = this.context;
               if (this.context == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("context");
                  var8 = null;
               }

               Icon var9 = Icon.createWithResource(var8, 17301551);
               Intrinsics.checkNotNullExpressionValue(var9, "createWithResource(...)");
               Icon icon = var9;
               AtomicBoolean replied = new AtomicBoolean(false);
               var10002 = this.context;
               if (this.context == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("context");
                  var10002 = null;
               }

               sbm.requestAddTileService(
                  component,
                  var10002.getString(string.app_name),
                  icon,
                  (p0) -> VpnPlugin.requestAddQuickSettingsTile$lambda$0(this, p0),
                  (p0, p1, p2, p3) -> VpnPlugin.requestAddQuickSettingsTile$lambda$1(p0, p1, p2, p3)
               );
            } catch (Exception var7) {
               Log.e("VpnPlugin", "requestAddTile failed", var7);
               result.success("error: " + var7.getMessage());
            }
         }
      }
   }

   private final String encodeAppIcon(String pkg) {
      String var2;
      try {
         Context var10000 = this.context;
         if (this.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10000 = null;
         }

         PackageManager pm = var10000.getPackageManager();
         Drawable var12 = pm.getApplicationIcon(pkg);
         Intrinsics.checkNotNullExpressionValue(var12, "getApplicationIcon(...)");
         Drawable drawable = var12;
         Bitmap var14;
         if (drawable instanceof BitmapDrawable) {
            Bitmap src = ((BitmapDrawable)drawable).getBitmap();
            var14 = src.getWidth() <= 96 && src.getHeight() <= 96 ? src : Bitmap.createScaledBitmap(src, 96, 96, true);
         } else {
            Bitmap var13 = Bitmap.createBitmap(48, 48, Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(var13, "createBitmap(...)");
            Bitmap bmp = var13;
            Canvas canvas = new Canvas(bmp);
            drawable.setBounds(0, 0, 48, 48);
            drawable.draw(canvas);
            var14 = bmp;
         }

         Bitmap bitmap = var14;
         ByteArrayOutputStream stream = new ByteArrayOutputStream();
         bitmap.compress(CompressFormat.PNG, 80, stream);
         var2 = Base64.encodeToString(stream.toByteArray(), 2);
         Intrinsics.checkNotNull(var2);
         var2 = var2;
      } catch (Throwable var8) {
         var2 = "";
      }

      return var2;
   }

   private final void startVpn(Result result) {
      if (this.activity == null) {
         result.error("NO_ACTIVITY", "No activity", null);
      } else {
         BgClient.INSTANCE.onLane(() -> VpnPlugin.startVpn$lambda$0(this, $result));
      }
   }

   private final boolean startService() {
      Context var10001 = this.context;
      if (this.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      return BgClient.INSTANCE.callOr(var10001, "startVpnService", null, false);
   }

   public void onAttachedToActivity(@NotNull ActivityPluginBinding binding) {
      Intrinsics.checkNotNullParameter(binding, "binding");
      this.activity = binding.getActivity();
      binding.addActivityResultListener(this);
   }

   public void onDetachedFromActivityForConfigChanges() {
      this.activity = null;
   }

   public void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
      Intrinsics.checkNotNullParameter(binding, "binding");
      this.activity = binding.getActivity();
      binding.addActivityResultListener(this);
   }

   public void onDetachedFromActivity() {
      this.activity = null;
   }

   private final void taildropSave(String tag, String name, Uri target, Result result) {
      BgClient var10000 = BgClient.INSTANCE;
      Context var10001 = this.context;
      if (this.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      Pair[] var5 = new Pair[]{TuplesKt.to("tag", tag), TuplesKt.to("name", name), TuplesKt.to("target", target != null ? target.toString() : null)};
      var10000.forward(var10001, "taildropSave", MapsKt.mapOf(var5), result, true);
   }

   private final void onTaildropResult(int requestCode, int resultCode, Intent data) {
      if (requestCode == 26) {
         if (this.pendingTaildropSave != null) {
            Triple p = this.pendingTaildropSave;
            this.pendingTaildropSave = null;
            Uri uri = data != null ? data.getData() : null;
            if (resultCode == -1 && uri != null) {
               this.taildropSave((String)p.getFirst(), (String)p.getSecond(), uri, (Result)p.getThird());
            } else {
               ((Result)p.getThird()).success(MapsKt.mapOf(TuplesKt.to("status", "cancelled")));
            }
         }
      } else if (this.pendingTaildropPick != null) {
         Pair p = this.pendingTaildropPick;
         this.pendingTaildropPick = null;
         Result result = (Result)p.getSecond();
         ArrayList uris = new ArrayList();
         if (resultCode == -1 && data != null) {
            ClipData clip = data.getClipData();
            if (clip != null) {
               int i = 0;

               for (int peerId = clip.getItemCount(); i < peerId; i++) {
                  Uri var10000 = clip.getItemAt(i).getUri();
                  if (var10000 != null) {
                     Uri it_1 = var10000;
                     int $i$a$_let_VpnPlugin$onTaildropResult$1_1_1133_0 = 0;
                     uris.add(it_1);
                  }
               }
            } else {
               Uri var37 = data.getData();
               if (var37 != null) {
                  Uri it_2 = var37;
                  int $i$a$_let_VpnPlugin$onTaildropResult$2_2_1135_0 = 0;
                  uris.add(it_2);
               }
            }
         }

         if (uris.isEmpty()) {
            result.success(MapsKt.mapOf(TuplesKt.to("status", "cancelled")));
         } else {
            Triple var30 = (Triple)p.getFirst();
            String tag = (String)var30.component1();
            String peerIdx = (String)var30.component2();
            String peerName = (String)var30.component3();
            BgClient var38 = BgClient.INSTANCE;
            Context var10001 = this.context;
            if (this.context == null) {
               Intrinsics.throwUninitializedPropertyAccessException("context");
               var10001 = null;
            }

            Pair[] var34 = new Pair[]{TuplesKt.to("tag", tag), TuplesKt.to("peer_id", peerIdx), TuplesKt.to("peer_name", peerName), null};
            Iterable var35 = uris;
            String var26 = "uris";
            byte var25 = 3;
            String var23 = "taildropSendUris";
            Context var22 = var10001;
            BgClient var21 = var38;
            int $i$f$map_3_1149 = 0;
            var destination_4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var35, 10));
            int $i$f$mapTo_4_1188 = 0;

            for (Object item_4 : var35) {
               Uri var19 = (Uri)item_4;
               int $i$a$_map_VpnPlugin$onTaildropResult$3_5_1190_0 = 0;
               destination_4.add(var19.toString());
            }

            List var27 = (List)destination_4;
            var34[var25] = TuplesKt.to(var26, var27);
            var21.forward(var22, var23, MapsKt.mapOf(var34), result, true);
         }
      }
   }

   public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
      switch (requestCode) {
         case 25:
         case 26:
            this.onTaildropResult(requestCode, resultCode, data);
            return true;
         default:
            if (requestCode != 24) {
               return false;
            } else {
               Result r = this.pendingVpnResult;
               this.pendingVpnResult = null;
               if (resultCode == -1) {
                  BgClient.INSTANCE.onLane(() -> VpnPlugin.onActivityResult$lambda$0(this, $r));
               } else if (r != null) {
                  r.success(false);
               }

               return true;
            }
      }
   }

   private static final void onAttachedToEngine$lambda$1$0(VpnPlugin this$0, byte[] $payload) {
      this$0.onFrame("lxbox/coreLog", $payload);
   }

   private static final Unit onAttachedToEngine$lambda$1(VpnPlugin this$0, String line) {
      Intrinsics.checkNotNullParameter(line, "line");
      byte[] payload = BgCodec.INSTANCE.encodeEventEnvelope(CollectionsKt.listOf(line));
      this$0.mainHandler.post(() -> VpnPlugin.onAttachedToEngine$lambda$1$0(this$0, $payload));
      return Unit.INSTANCE;
   }

   private static final Unit streamListen$lambda$0(Context $ctx, String $name) {
      BgClient.INSTANCE.callOr($ctx, "streamListen", MapsKt.mapOf(TuplesKt.to("stream", $name)), false);
      return Unit.INSTANCE;
   }

   private static final Unit streamCancel$lambda$0(Context $ctx, String $name) {
      BgClient.INSTANCE.callOr($ctx, "streamCancel", MapsKt.mapOf(TuplesKt.to("stream", $name)), false);
      return Unit.INSTANCE;
   }

   private static final Unit attachToBg$lambda$0$0(VpnPlugin this$0, String stream, byte[] payload) {
      Intrinsics.checkNotNullParameter(stream, "stream");
      Intrinsics.checkNotNullParameter(payload, "payload");
      this$0.onFrame(stream, payload);
      return Unit.INSTANCE;
   }

   private static final Unit attachToBg$lambda$0$1(VpnPlugin this$0) {
      this$0.onBgLost();
      return Unit.INSTANCE;
   }

   private static final Unit attachToBg$lambda$0$2(VpnPlugin this$0, boolean $connected, ObjectRef $wire) {
      this$0.attachFinished($connected, (TunnelState.Wire)$wire.element);
      return Unit.INSTANCE;
   }

   private static final Unit attachToBg$lambda$0(Context $ctx, List $streams, Map $labels, VpnPlugin this$0) {
boolean connected = BgClient.INSTANCE.connect($ctx, (IBinder)uiToken, (p0, p1) -> VpnPlugin.attachToBg$lambda$0$0(this$0, p0, p1), () -> VpnPlugin.attachToBg$lambda$0$1(this$0));
      ObjectRef wire = new ObjectRef();
      if (connected) {
         for (String name : (String)$streams) {
            BgClient.INSTANCE.callOr($ctx, "streamListen", MapsKt.mapOf(TuplesKt.to("stream", name)), false);
         }

         for (Entry var11 : $labels.entrySet()) {
            String method = (String)var11.getKey();
            Map args = (Map)var11.getValue();
            BgClient.INSTANCE.callOr($ctx, method, args, true);
         }

         wire.element = this$0.fetchTunnelWire();
      }

      BgClient.INSTANCE.onMain(() -> VpnPlugin.attachToBg$lambda$0$2(this$0, $connected, $wire));
      return Unit.INSTANCE;
   }

   private static final void attachFinished$lambda$0(VpnPlugin this$0) {
      if (this$0.attached && !this$0.attaching && owner == this$0) {
         this$0.attachToBg();
      }
   }

   private static final Unit reverseCall$reply$lambda$1(Context $ctx, long $id, String $kind, Object $value, String $code, String $message) {
      BgClient var10000 = BgClient.INSTANCE;
      Pair[] var7 = new Pair[]{
         TuplesKt.to("id", $id), TuplesKt.to("kind", $kind), TuplesKt.to("value", $value), TuplesKt.to("code", $code), TuplesKt.to("message", $message)
      };
      var10000.callOr($ctx, "uiCallReply", MapsKt.mapOf(var7), false);
      return Unit.INSTANCE;
   }

   private static final void reverseCall$reply(Context ctx, long id, String kind, Object value, String code, String message) {
      BgClient.INSTANCE.onLane(() -> VpnPlugin.reverseCall$reply$lambda$1($ctx, $id, $kind, $value, $code, $message));
   }

   // $VF: synthetic method
   static void reverseCall$reply$default(Context var0, long var1, String var3, Object var4, String var5, String var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = null;
      }

      if ((var7 & 16) != 0) {
         var5 = null;
      }

      if ((var7 & 32) != 0) {
         var6 = null;
      }

      reverseCall$reply(var0, var1, var3, var4, var5, var6);
   }

   private static final Unit reverseCall$lambda$2(Context $ctx, long $id) {
      BgClient.INSTANCE.callOr($ctx, "uiCallAck", MapsKt.mapOf(TuplesKt.to("id", $id)), false);
      return Unit.INSTANCE;
   }

   private static final Unit onDetachedFromEngine$lambda$1(Context $ctx) {
      BgClient.INSTANCE.callOr($ctx, "uiDetached", null, true);
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$0$0(Result $result, boolean $ok) {
      $result.success($ok);
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$1$0(Result $result, String $text) {
      $result.success($text);
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$2$0(Result $result, boolean $stale) {
      $result.success($stale);
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$3$0(Result $result, boolean $pending) {
      $result.success($pending);
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$4$0(TunnelState.Wire $wire, VpnPlugin this$0, Result $result) {
      if ($wire != null) {
         this$0.applyTunnelWire($wire);
      }

      TunnelState.Snapshot var10000;
      label14: {
         if ($wire != null) {
            var10000 = $wire.getSnapshot();
            if (var10000 != null) {
               break label14;
            }
         }

         var10000 = TunnelState.INSTANCE.getSnapshot();
      }

      TunnelState.Snapshot st = var10000;
      Pair[] var4 = new Pair[]{TuplesKt.to("status", st.getStatus().name()), TuplesKt.to("revoked", st.getRevoked())};
      $result.success(MapsKt.mapOf(var4));
      return Unit.INSTANCE;
   }

   private static final void onMethodCall$lambda$5$2(VpnPlugin this$0) {
      if (this$0.activity != null) {
         this$0.activity.finishAffinity();
      }
   }

   private static final void onMethodCall$lambda$5$3(Context $ctx) {
      ExitMarks.INSTANCE.mark($ctx, "self:ui-quit");
      android.os.Process.killProcess(android.os.Process.myPid());
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }

   private static final Unit onMethodCall$lambda$0(VpnPlugin this$0, String $config, Result $result) {
      Context var10001 = this$0.context;
      if (this$0.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      boolean ok = ConfigFile.INSTANCE.write(var10001, $config) != null;
      if (ok) {
         var10001 = this$0.context;
         if (this$0.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10001 = null;
         }

         BgClient.INSTANCE.callOr(var10001, "configSaved", null, true);
      }

      BgClient.INSTANCE.onMain(() -> VpnPlugin.onMethodCall$lambda$0$0($result, $ok));
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$1(VpnPlugin this$0, Result $result) {
      Context var10001 = this$0.context;
      if (this$0.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      String var10000 = ConfigFile.INSTANCE.read(var10001);
      if (var10000 == null) {
         var10000 = "{}";
      }

      String text = var10000;
      BgClient.INSTANCE.onMain(() -> VpnPlugin.onMethodCall$lambda$1$0($result, $text));
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$2(VpnPlugin this$0, Result $result) {
      Context var10001 = this$0.context;
      if (this$0.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      boolean stale = ConfigFile.INSTANCE.isFromOtherVersion(var10001);
      BgClient.INSTANCE.onMain(() -> VpnPlugin.onMethodCall$lambda$2$0($result, $stale));
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$3(VpnPlugin this$0, Result $result) {
      Context var10001 = this$0.context;
      if (this$0.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      boolean pending = ConfigFile.INSTANCE.takeStartAfterRebuild(var10001);
      BgClient.INSTANCE.onMain(() -> VpnPlugin.onMethodCall$lambda$3$0($result, $pending));
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$4(VpnPlugin this$0, Result $result) {
      TunnelState.Wire wire = this$0.fetchTunnelWire();
      BgClient.INSTANCE.onMain(() -> VpnPlugin.onMethodCall$lambda$4$0($wire, this$0, $result));
      return Unit.INSTANCE;
   }

   private static final Unit onMethodCall$lambda$5(VpnPlugin this$0, Context $ctx, long $quitStartedAt) {
      Object var6;
      try {
         int $i$a$_runCatching_VpnPlugin$onMethodCall$6$prepared$1_1_604_0 = 0;
         var6 = KotlinResult.ok(BgClient.call$default(BgClient.INSTANCE, $ctx, "quitPrepare", null, 4, null));
      } catch (Throwable var9) {
         var6 = KotlinResult.ok(ResultKt.createFailure(var9));
      }

      Throwable var10000 = KotlinResult.exceptionOrNull(var6);
      if (var10000 != null) {
         var6 = var10000;
         int $i$a$_onFailure_VpnPlugin$onMethodCall$6$prepared$2_3_605_0 = 0;
         Log.e("VpnPlugin", "[vpn] quitApp: the service side did not confirm — not quitting: " + ((Throwable)var6).getMessage());
      }

      boolean prepared = KotlinResult.isSuccess(var6);
      if (!prepared) {
         return Unit.INSTANCE;
      } else {
         this$0.mainHandler.post(() -> VpnPlugin.onMethodCall$lambda$5$2(this));
         BgClient.INSTANCE.callOr($ctx, "quitApp", null, false);
         BgClient.INSTANCE.shutDown();
         long elapsed = SystemClock.elapsedRealtime() - $quitStartedAt;
         this$0.mainHandler.postDelayed((p0) -> VpnPlugin.onMethodCall$lambda$5$3(p0), RangesKt.coerceAtLeast(250L - elapsed, 0L));
         return Unit.INSTANCE;
      }
   }

   private static final void onMethodCall$lambda$8(VpnPlugin this$0, String $msg, int $duration) {
      Context var10000 = this$0.context;
      if (this$0.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10000 = null;
      }

      Toast.makeText(var10000, $msg, $duration).show();
   }

   private static final boolean openSystemSettings$needsPackage(String action) {
      String[] var1 = new String[]{"android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "android.settings.APPLICATION_DETAILS_SETTINGS"};
      return SetsKt.setOf(var1).contains(action);
   }

   private static final boolean openSystemSettings$tryLaunch(Context launchCtx, VpnPlugin this$0, boolean useNewTask, String action, boolean withPackage) {
      Object var10 = null;
      Intent var6 = new Intent(action);
      int $i$a$_apply_VpnPlugin$openSystemSettings$tryLaunch$intent$1_1_904_0 = 0;
      if (withPackage) {
         Context var10001 = this$0.context;
         if (this$0.context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            var10001 = null;
         }

         var6.setData(Uri.parse("package:" + var10001.getPackageName()));
      }

      if (useNewTask) {
         var6.addFlags(268435456);
      }

      Intent intent = var6;

      try {
         launchCtx.startActivity(intent);
         Log.d("VpnPlugin", "openSystemSettings launched: " + action);
         var10 = true;
      } catch (Exception var9) {
         Log.e("VpnPlugin", "openSystemSettings failed for " + action + ": " + var9.getMessage(), var9);
         var10 = false;
      }

      return (Boolean)var10;
   }

   private static final void requestAddQuickSettingsTile$lambda$1$0(Result $result, String $mapped) {
      $result.success($mapped);
   }

   private static final void requestAddQuickSettingsTile$lambda$0(VpnPlugin this$0, Runnable runnable) {
      this$0.mainHandler.post(runnable);
   }

   private static final void requestAddQuickSettingsTile$lambda$1(AtomicBoolean $replied, VpnPlugin this$0, Result $result, Integer code) {
      if ($replied.compareAndSet(false, true)) {
         byte var6 = 2;
         String var10000;
         if (code != null && code == var6) {
            var10000 = "added";
         } else {
            var6 = 1;
            var10000 = code != null && code == var6 ? "already" : (code != null && code == 0 ? "dismissed" : "error: result=" + code);
         }

         String mapped = var10000;
         this$0.mainHandler.post(() -> VpnPlugin.requestAddQuickSettingsTile$lambda$1$0($result, $mapped));
      }
   }

   private static final Unit startVpn$lambda$0$1$0$0(Result $result, boolean $ok) {
      $result.success($ok);
      return Unit.INSTANCE;
   }

   private static final Unit startVpn$lambda$0$1$0(VpnPlugin this$0, Result $result) {
      boolean ok = this$0.startService();
      BgClient.INSTANCE.onMain(() -> VpnPlugin.startVpn$lambda$0$1$0$0($result, $ok));
      return Unit.INSTANCE;
   }

   private static final Unit startVpn$lambda$0$0(Result $result, boolean $ok) {
      $result.success($ok);
      return Unit.INSTANCE;
   }

   private static final Unit startVpn$lambda$0$1(VpnPlugin this$0, Result $result) {
      Activity act = this$0.activity;
      if (act == null) {
         $result.error("NO_ACTIVITY", "No activity", null);
         return Unit.INSTANCE;
      } else {
         Intent intent = VpnService.prepare((Context)act);
         if (intent != null) {
            this$0.pendingVpnResult = $result;
            act.startActivityForResult(intent, 24);
         } else {
            BgClient.INSTANCE.onLane(() -> VpnPlugin.startVpn$lambda$0$1$0(this$0, $result));
         }

         return Unit.INSTANCE;
      }
   }

   private static final Unit startVpn$lambda$0(VpnPlugin this$0, Result $result) {
      Context var10001 = this$0.context;
      if (this$0.context == null) {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         var10001 = null;
      }

      boolean hasTun = BgClient.INSTANCE.callOr(var10001, "getHasTun", null, true);
      if (!hasTun) {
         boolean ok = this$0.startService();
         BgClient.INSTANCE.onMain(() -> VpnPlugin.startVpn$lambda$0$0($result, $ok));
         return Unit.INSTANCE;
      } else {
         BgClient.INSTANCE.onMain(() -> VpnPlugin.startVpn$lambda$0$1(this$0, $result));
         return Unit.INSTANCE;
      }
   }

   private static final Unit onActivityResult$lambda$0$0(Result $r, boolean $ok) {
      if ($r != null) {
         $r.success($ok);
      }

      return Unit.INSTANCE;
   }

   private static final Unit onActivityResult$lambda$0(VpnPlugin this$0, Result $r) {
      boolean ok = this$0.startService();
      BgClient.INSTANCE.onMain(() -> VpnPlugin.onActivityResult$lambda$0$0($r, $ok));
      return Unit.INSTANCE;
   }

   static {
      String[] var0 = new String[]{
         "lxbox/coreLog",
         "lxbox/cc/status",
         "lxbox/cc/outbounds",
         "lxbox/cc/groups",
         "lxbox/cc/connections",
         "lxbox/cc/dns",
         "lxbox/cc/tailscale",
         "lxbox/cc/tailscale_ping",
         "lxbox/cc/connection_test",
         "lxbox/cc/openconnect",
         "lxbox/cc/taildrop_inbox",
         "lxbox/cc/stun_test",
         "lxbox/cc/network_quality"
      };
      STREAM_CHANNELS = CollectionsKt.listOf(var0);
      var0 = new String[]{
         "ccConnectScreen",
         "ccDisconnectScreen",
         "ccConnectProfiler",
         "ccDisconnectProfiler",
         "ccPauseClients",
         "ccResumeClients",
         "ccResyncForReopen",
         "ccSetStatusFast"
      };
      SCREEN_CLIENT_METHODS = SetsKt.setOf(var0);
   }

      public static final class Companion {
      private Companion() {
      }

      // $VF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {

this();

      }
   }
}
